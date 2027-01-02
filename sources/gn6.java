// default package

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gn6 implements dr5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final cu3 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public wk6 e;
    public String f;
    public int g;
    public ff3 h;
    public c01 i;

    public gn6(cu3 cu3Var, ArrayList arrayList, ArrayList arrayList2) {
        xoa xoaVar;
        this.a = cu3Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            gr5 gr5Var = (gr5) obj;
            char c = gr5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(gr5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            gf3 gf3Var = (gf3) obj2;
            char e = gf3Var.e();
            char b = gf3Var.b();
            if (e == b) {
                gf3 gf3Var2 = (gf3) hashMap2.get(Character.valueOf(e));
                if (gf3Var2 == null || gf3Var2.e() != gf3Var2.b()) {
                    b(e, gf3Var, hashMap2);
                } else {
                    if (gf3Var2 instanceof xoa) {
                        xoaVar = (xoa) gf3Var2;
                    } else {
                        xoa xoaVar2 = new xoa(e);
                        xoaVar2.f(gf3Var2);
                        xoaVar = xoaVar2;
                    }
                    xoaVar.f(gf3Var);
                    hashMap2.put(Character.valueOf(e), xoaVar);
                }
            } else {
                b(e, gf3Var, hashMap2);
                b(b, gf3Var, hashMap2);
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

    public static void b(char c, gf3 gf3Var, HashMap hashMap) {
        if (((gf3) hashMap.put(Character.valueOf(c), gf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override // dr5
    public final void a(String str, wk6 wk6Var) {
        wk6 ureVar;
        boolean z;
        boolean z2;
        iz1 iz1Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = wk6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                ureVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    ureVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        gr5 gr5Var = (gr5) it.next();
                        gr5Var.a = this;
                        gr5Var.b = this.e;
                        gr5Var.c = this.f;
                        gr5Var.d = this.g;
                        wk6 b = gr5Var.b();
                        this.g = gr5Var.d;
                        if (b != null) {
                            ureVar = b;
                            break;
                        } else {
                            this.g = i;
                            ureVar = b;
                        }
                    }
                } else {
                    gf3 gf3Var = (gf3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (gf3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < gf3Var.c()) {
                            this.g = i2;
                            iz1Var = null;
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
                                boolean z5 = z3 && d == gf3Var.e();
                                z = z4 && d == gf3Var.b();
                                z2 = z5;
                            }
                            this.g = i2;
                            iz1Var = new iz1(i3, z2, z);
                        }
                        if (iz1Var != null) {
                            int i4 = iz1Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            ure ureVar2 = new ure(this.f.substring(i2, i5));
                            boolean z6 = iz1Var.c;
                            boolean z7 = iz1Var.b;
                            ff3 ff3Var = this.h;
                            ff3 ff3Var2 = new ff3(ureVar2, d, z6, z7, ff3Var);
                            this.h = ff3Var2;
                            ff3Var2.g = i4;
                            ff3Var2.h = i4;
                            if (ff3Var != null) {
                                ff3Var.f = ff3Var2;
                            }
                            ureVar = ureVar2;
                        }
                        ureVar = null;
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
                            ureVar = new ure(this.f.substring(i2, i7));
                        }
                        ureVar = null;
                    }
                }
                if (ureVar == null) {
                    this.g++;
                    ureVar = new ure(String.valueOf(d));
                }
            }
            if (ureVar == null) {
                break;
            } else {
                wk6Var.b(ureVar);
            }
        }
        e(null);
        wk6 wk6Var2 = (wk6) wk6Var.c;
        wk6 wk6Var3 = (wk6) wk6Var.d;
        if (wk6Var2 == wk6Var3) {
            return;
        }
        a1i.b(wk6Var2, wk6Var3);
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

    public final void e(ff3 ff3Var) {
        boolean z;
        wk6 wk6Var;
        HashMap hashMap = new HashMap();
        ff3 ff3Var2 = this.h;
        while (ff3Var2 != null) {
            ff3 ff3Var3 = ff3Var2.e;
            if (ff3Var3 == ff3Var) {
                break;
            } else {
                ff3Var2 = ff3Var3;
            }
        }
        while (ff3Var2 != null) {
            ure ureVar = ff3Var2.a;
            char c = ff3Var2.b;
            gf3 gf3Var = (gf3) this.d.get(Character.valueOf(c));
            if (!ff3Var2.d || gf3Var == null) {
                ff3Var2 = ff3Var2.f;
            } else {
                char e = gf3Var.e();
                ff3 ff3Var4 = ff3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    ff3Var4 = ff3Var4.e;
                    if (ff3Var4 == null || ff3Var4 == ff3Var || ff3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (ff3Var4.c && ff3Var4.b == e) {
                        i = gf3Var.d(ff3Var4, ff3Var2);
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
                    ure ureVar2 = ff3Var4.a;
                    ff3Var4.g -= i;
                    ff3Var2.g -= i;
                    ureVar2.g = sr2.n(i, 0, ureVar2.g);
                    ureVar.g = sr2.n(i, 0, ureVar.g);
                    ff3 ff3Var5 = ff3Var2.e;
                    while (ff3Var5 != null && ff3Var5 != ff3Var4) {
                        ff3 ff3Var6 = ff3Var5.e;
                        f(ff3Var5);
                        ff3Var5 = ff3Var6;
                    }
                    if (ureVar2 != ureVar && (wk6Var = (wk6) ureVar2.f) != ureVar) {
                        a1i.b(wk6Var, (wk6) ureVar.e);
                    }
                    gf3Var.a(ureVar2, ureVar, i);
                    if (ff3Var4.g == 0) {
                        ff3Var4.a.g();
                        f(ff3Var4);
                    }
                    if (ff3Var2.g == 0) {
                        ff3 ff3Var7 = ff3Var2.f;
                        ureVar.g();
                        f(ff3Var2);
                        ff3Var2 = ff3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), ff3Var2.e);
                        if (!ff3Var2.c) {
                            f(ff3Var2);
                        }
                    }
                    ff3Var2 = ff3Var2.f;
                }
            }
        }
        while (true) {
            ff3 ff3Var8 = this.h;
            if (ff3Var8 == null || ff3Var8 == ff3Var) {
                return;
            } else {
                f(ff3Var8);
            }
        }
    }

    public final void f(ff3 ff3Var) {
        ff3 ff3Var2 = ff3Var.e;
        if (ff3Var2 != null) {
            ff3Var2.f = ff3Var.f;
        }
        ff3 ff3Var3 = ff3Var.f;
        if (ff3Var3 == null) {
            this.h = ff3Var2;
        } else {
            ff3Var3.e = ff3Var2;
        }
    }
}
