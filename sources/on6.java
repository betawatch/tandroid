// default package

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class on6 implements wr5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final wn4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public hl6 e;
    public String f;
    public int g;
    public af3 h;
    public bz0 i;

    public on6(wn4 wn4Var, ArrayList arrayList, ArrayList arrayList2) {
        iua iuaVar;
        this.a = wn4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zr5 zr5Var = (zr5) obj;
            char c = zr5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(zr5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            bf3 bf3Var = (bf3) obj2;
            char e = bf3Var.e();
            char b = bf3Var.b();
            if (e == b) {
                bf3 bf3Var2 = (bf3) hashMap2.get(Character.valueOf(e));
                if (bf3Var2 == null || bf3Var2.e() != bf3Var2.b()) {
                    b(e, bf3Var, hashMap2);
                } else {
                    if (bf3Var2 instanceof iua) {
                        iuaVar = (iua) bf3Var2;
                    } else {
                        iua iuaVar2 = new iua(e);
                        iuaVar2.f(bf3Var2);
                        iuaVar = iuaVar2;
                    }
                    iuaVar.f(bf3Var);
                    hashMap2.put(Character.valueOf(e), iuaVar);
                }
            } else {
                b(e, bf3Var, hashMap2);
                b(b, bf3Var, hashMap2);
            }
        }
        this.d = hashMap2;
        Set keySet = this.c.keySet();
        Set keySet2 = hashMap2.keySet();
        BitSet bitSet = new BitSet();
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            bitSet.set(((Character) it.next()).charValue());
        }
        Iterator it2 = keySet2.iterator();
        while (it2.hasNext()) {
            bitSet.set(((Character) it2.next()).charValue());
        }
        this.b = bitSet;
    }

    public static void b(char c, bf3 bf3Var, HashMap hashMap) {
        if (((bf3) hashMap.put(Character.valueOf(c), bf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override // wr5
    public final void a(String str, hl6 hl6Var) {
        hl6 nobVar;
        boolean z;
        boolean z2;
        xz1 xz1Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = hl6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                nobVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    nobVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        zr5 zr5Var = (zr5) it.next();
                        zr5Var.a = this;
                        zr5Var.b = this.e;
                        zr5Var.c = this.f;
                        zr5Var.d = this.g;
                        hl6 b = zr5Var.b();
                        this.g = zr5Var.d;
                        if (b != null) {
                            nobVar = b;
                            break;
                        } else {
                            this.g = i;
                            nobVar = b;
                        }
                    }
                } else {
                    bf3 bf3Var = (bf3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (bf3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < bf3Var.c()) {
                            this.g = i2;
                            xz1Var = null;
                        } else {
                            String substring = i2 == 0 ? "\n" : this.f.substring(i2 - 1, i2);
                            char d2 = d();
                            String valueOf = d2 != 0 ? String.valueOf(d2) : "\n";
                            Pattern pattern = j;
                            boolean matches = pattern.matcher(substring).matches();
                            Pattern pattern2 = l;
                            boolean matches2 = pattern2.matcher(substring).matches();
                            boolean matches3 = pattern.matcher(valueOf).matches();
                            boolean matches4 = pattern2.matcher(valueOf).matches();
                            boolean z3 = !matches4 && (!matches3 || matches2 || matches);
                            boolean z4 = !matches2 && (!matches || matches4 || matches3);
                            if (d == '_') {
                                z2 = z3 && (!z4 || matches);
                                z = z4 && (!z3 || matches3);
                            } else {
                                boolean z5 = z3 && d == bf3Var.e();
                                z = z4 && d == bf3Var.b();
                                z2 = z5;
                            }
                            this.g = i2;
                            xz1Var = new xz1(i3, z2, z);
                        }
                        if (xz1Var != null) {
                            int i4 = xz1Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            nob nobVar2 = new nob(this.f.substring(i2, i5));
                            boolean z6 = xz1Var.c;
                            boolean z7 = xz1Var.b;
                            af3 af3Var = this.h;
                            af3 af3Var2 = new af3(nobVar2, d, z6, z7, af3Var);
                            this.h = af3Var2;
                            af3Var2.g = i4;
                            af3Var2.h = i4;
                            if (af3Var != null) {
                                af3Var.f = af3Var2;
                            }
                            nobVar = nobVar2;
                        }
                        nobVar = null;
                    } else {
                        int length = this.f.length();
                        while (true) {
                            int i6 = this.g;
                            if (i6 == length) {
                                break;
                            }
                            if (this.b.get(this.f.charAt(i6))) {
                                break;
                            } else {
                                this.g++;
                            }
                        }
                        int i7 = this.g;
                        if (i2 != i7) {
                            nobVar = new nob(this.f.substring(i2, i7));
                        }
                        nobVar = null;
                    }
                }
                if (nobVar == null) {
                    this.g++;
                    nobVar = new nob(String.valueOf(d));
                }
            }
            if (nobVar == null) {
                break;
            } else {
                hl6Var.b(nobVar);
            }
        }
        e(null);
        hl6 hl6Var2 = (hl6) hl6Var.c;
        hl6 hl6Var3 = (hl6) hl6Var.d;
        if (hl6Var2 == hl6Var3) {
            return;
        }
        kue.b(hl6Var2, hl6Var3);
    }

    public final String c(Pattern pattern) {
        if (this.g >= this.f.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.f);
        matcher.region(this.g, this.f.length());
        if (!matcher.find()) {
            return null;
        }
        this.g = matcher.end();
        return matcher.group();
    }

    public final char d() {
        if (this.g < this.f.length()) {
            return this.f.charAt(this.g);
        }
        return (char) 0;
    }

    public final void e(af3 af3Var) {
        boolean z;
        hl6 hl6Var;
        HashMap hashMap = new HashMap();
        af3 af3Var2 = this.h;
        while (af3Var2 != null) {
            af3 af3Var3 = af3Var2.e;
            if (af3Var3 == af3Var) {
                break;
            } else {
                af3Var2 = af3Var3;
            }
        }
        while (af3Var2 != null) {
            nob nobVar = af3Var2.a;
            char c = af3Var2.b;
            bf3 bf3Var = (bf3) this.d.get(Character.valueOf(c));
            if (!af3Var2.d || bf3Var == null) {
                af3Var2 = af3Var2.f;
            } else {
                char e = bf3Var.e();
                af3 af3Var4 = af3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    af3Var4 = af3Var4.e;
                    if (af3Var4 == null || af3Var4 == af3Var || af3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (af3Var4.c && af3Var4.b == e) {
                        i = bf3Var.d(af3Var4, af3Var2);
                        z2 = true;
                        if (i > 0) {
                            z = true;
                            break;
                        }
                    }
                }
                z = z2;
                z2 = false;
                if (z2) {
                    nob nobVar2 = af3Var4.a;
                    af3Var4.g -= i;
                    af3Var2.g -= i;
                    nobVar2.g = ls2.m(i, 0, nobVar2.g);
                    nobVar.g = ls2.m(i, 0, nobVar.g);
                    af3 af3Var5 = af3Var2.e;
                    while (af3Var5 != null && af3Var5 != af3Var4) {
                        af3 af3Var6 = af3Var5.e;
                        f(af3Var5);
                        af3Var5 = af3Var6;
                    }
                    if (nobVar2 != nobVar && (hl6Var = (hl6) nobVar2.f) != nobVar) {
                        kue.b(hl6Var, (hl6) nobVar.e);
                    }
                    bf3Var.a(nobVar2, nobVar, i);
                    if (af3Var4.g == 0) {
                        af3Var4.a.g();
                        f(af3Var4);
                    }
                    if (af3Var2.g == 0) {
                        af3 af3Var7 = af3Var2.f;
                        nobVar.g();
                        f(af3Var2);
                        af3Var2 = af3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), af3Var2.e);
                        if (!af3Var2.c) {
                            f(af3Var2);
                        }
                    }
                    af3Var2 = af3Var2.f;
                }
            }
        }
        while (true) {
            af3 af3Var8 = this.h;
            if (af3Var8 == null || af3Var8 == af3Var) {
                return;
            } else {
                f(af3Var8);
            }
        }
    }

    public final void f(af3 af3Var) {
        af3 af3Var2 = af3Var.e;
        if (af3Var2 != null) {
            af3Var2.f = af3Var.f;
        }
        af3 af3Var3 = af3Var.f;
        if (af3Var3 == null) {
            this.h = af3Var2;
        } else {
            af3Var3.e = af3Var2;
        }
    }
}
