// default package

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ky6 implements x16 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final si4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public cw6 e;
    public String f;
    public int g;
    public uk3 h;
    public s11 i;

    public ky6(si4 si4Var, ArrayList arrayList, ArrayList arrayList2) {
        t8b t8bVar;
        this.a = si4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            a26 a26Var = (a26) obj;
            char c = a26Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(a26Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            vk3 vk3Var = (vk3) obj2;
            char e = vk3Var.e();
            char b = vk3Var.b();
            if (e == b) {
                vk3 vk3Var2 = (vk3) hashMap2.get(Character.valueOf(e));
                if (vk3Var2 == null || vk3Var2.e() != vk3Var2.b()) {
                    b(e, vk3Var, hashMap2);
                } else {
                    if (vk3Var2 instanceof t8b) {
                        t8bVar = (t8b) vk3Var2;
                    } else {
                        t8b t8bVar2 = new t8b(e);
                        t8bVar2.f(vk3Var2);
                        t8bVar = t8bVar2;
                    }
                    t8bVar.f(vk3Var);
                    hashMap2.put(Character.valueOf(e), t8bVar);
                }
            } else {
                b(e, vk3Var, hashMap2);
                b(b, vk3Var, hashMap2);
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

    public static void b(char c, vk3 vk3Var, HashMap hashMap) {
        if (((vk3) hashMap.put(Character.valueOf(c), vk3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override // x16
    public final void a(String str, cw6 cw6Var) {
        cw6 wmdVar;
        boolean z;
        boolean z2;
        s22 s22Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = cw6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                wmdVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    wmdVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        a26 a26Var = (a26) it.next();
                        a26Var.a = this;
                        a26Var.b = this.e;
                        a26Var.c = this.f;
                        a26Var.d = this.g;
                        cw6 b = a26Var.b();
                        this.g = a26Var.d;
                        if (b != null) {
                            wmdVar = b;
                            break;
                        } else {
                            this.g = i;
                            wmdVar = b;
                        }
                    }
                } else {
                    vk3 vk3Var = (vk3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (vk3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < vk3Var.c()) {
                            this.g = i2;
                            s22Var = null;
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
                                boolean z5 = z3 && d == vk3Var.e();
                                z = z4 && d == vk3Var.b();
                                z2 = z5;
                            }
                            this.g = i2;
                            s22Var = new s22(i3, z2, z);
                        }
                        if (s22Var != null) {
                            int i4 = s22Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            wmd wmdVar2 = new wmd(this.f.substring(i2, i5));
                            boolean z6 = s22Var.c;
                            boolean z7 = s22Var.b;
                            uk3 uk3Var = this.h;
                            uk3 uk3Var2 = new uk3(wmdVar2, d, z6, z7, uk3Var);
                            this.h = uk3Var2;
                            uk3Var2.g = i4;
                            uk3Var2.h = i4;
                            if (uk3Var != null) {
                                uk3Var.f = uk3Var2;
                            }
                            wmdVar = wmdVar2;
                        }
                        wmdVar = null;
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
                            wmdVar = new wmd(this.f.substring(i2, i7));
                        }
                        wmdVar = null;
                    }
                }
                if (wmdVar == null) {
                    this.g++;
                    wmdVar = new wmd(String.valueOf(d));
                }
            }
            if (wmdVar == null) {
                break;
            } else {
                cw6Var.b(wmdVar);
            }
        }
        e(null);
        cw6 cw6Var2 = (cw6) cw6Var.c;
        cw6 cw6Var3 = (cw6) cw6Var.d;
        if (cw6Var2 == cw6Var3) {
            return;
        }
        wvg.b(cw6Var2, cw6Var3);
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

    public final void e(uk3 uk3Var) {
        boolean z;
        cw6 cw6Var;
        HashMap hashMap = new HashMap();
        uk3 uk3Var2 = this.h;
        while (uk3Var2 != null) {
            uk3 uk3Var3 = uk3Var2.e;
            if (uk3Var3 == uk3Var) {
                break;
            } else {
                uk3Var2 = uk3Var3;
            }
        }
        while (uk3Var2 != null) {
            wmd wmdVar = uk3Var2.a;
            char c = uk3Var2.b;
            vk3 vk3Var = (vk3) this.d.get(Character.valueOf(c));
            if (!uk3Var2.d || vk3Var == null) {
                uk3Var2 = uk3Var2.f;
            } else {
                char e = vk3Var.e();
                uk3 uk3Var4 = uk3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    uk3Var4 = uk3Var4.e;
                    if (uk3Var4 == null || uk3Var4 == uk3Var || uk3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (uk3Var4.c && uk3Var4.b == e) {
                        i = vk3Var.d(uk3Var4, uk3Var2);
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
                    wmd wmdVar2 = uk3Var4.a;
                    uk3Var4.g -= i;
                    uk3Var2.g -= i;
                    wmdVar2.g = rw2.n(i, 0, wmdVar2.g);
                    wmdVar.g = rw2.n(i, 0, wmdVar.g);
                    uk3 uk3Var5 = uk3Var2.e;
                    while (uk3Var5 != null && uk3Var5 != uk3Var4) {
                        uk3 uk3Var6 = uk3Var5.e;
                        f(uk3Var5);
                        uk3Var5 = uk3Var6;
                    }
                    if (wmdVar2 != wmdVar && (cw6Var = (cw6) wmdVar2.f) != wmdVar) {
                        wvg.b(cw6Var, (cw6) wmdVar.e);
                    }
                    vk3Var.a(wmdVar2, wmdVar, i);
                    if (uk3Var4.g == 0) {
                        uk3Var4.a.g();
                        f(uk3Var4);
                    }
                    if (uk3Var2.g == 0) {
                        uk3 uk3Var7 = uk3Var2.f;
                        wmdVar.g();
                        f(uk3Var2);
                        uk3Var2 = uk3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), uk3Var2.e);
                        if (!uk3Var2.c) {
                            f(uk3Var2);
                        }
                    }
                    uk3Var2 = uk3Var2.f;
                }
            }
        }
        while (true) {
            uk3 uk3Var8 = this.h;
            if (uk3Var8 == null || uk3Var8 == uk3Var) {
                return;
            } else {
                f(uk3Var8);
            }
        }
    }

    public final void f(uk3 uk3Var) {
        uk3 uk3Var2 = uk3Var.e;
        if (uk3Var2 != null) {
            uk3Var2.f = uk3Var.f;
        }
        uk3 uk3Var3 = uk3Var.f;
        if (uk3Var3 == null) {
            this.h = uk3Var2;
        } else {
            uk3Var3.e = uk3Var2;
        }
    }
}
