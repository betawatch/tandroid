// default package

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ht6 implements lw5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final ey3 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public rq6 e;
    public String f;
    public int g;
    public ai3 h;
    public s01 i;

    public ht6(ey3 ey3Var, ArrayList arrayList, ArrayList arrayList2) {
        l0b l0bVar;
        this.a = ey3Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ow5 ow5Var = (ow5) obj;
            char c = ow5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(ow5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            bi3 bi3Var = (bi3) obj2;
            char e = bi3Var.e();
            char b = bi3Var.b();
            if (e == b) {
                bi3 bi3Var2 = (bi3) hashMap2.get(Character.valueOf(e));
                if (bi3Var2 == null || bi3Var2.e() != bi3Var2.b()) {
                    b(e, bi3Var, hashMap2);
                } else {
                    if (bi3Var2 instanceof l0b) {
                        l0bVar = (l0b) bi3Var2;
                    } else {
                        l0b l0bVar2 = new l0b(e);
                        l0bVar2.f(bi3Var2);
                        l0bVar = l0bVar2;
                    }
                    l0bVar.f(bi3Var);
                    hashMap2.put(Character.valueOf(e), l0bVar);
                }
            } else {
                b(e, bi3Var, hashMap2);
                b(b, bi3Var, hashMap2);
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

    public static void b(char c, bi3 bi3Var, HashMap hashMap) {
        if (((bi3) hashMap.put(Character.valueOf(c), bi3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override // lw5
    public final void a(String str, rq6 rq6Var) {
        rq6 nieVar;
        boolean z;
        boolean z2;
        z02 z02Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = rq6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                nieVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    nieVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ow5 ow5Var = (ow5) it.next();
                        ow5Var.a = this;
                        ow5Var.b = this.e;
                        ow5Var.c = this.f;
                        ow5Var.d = this.g;
                        rq6 b = ow5Var.b();
                        this.g = ow5Var.d;
                        if (b != null) {
                            nieVar = b;
                            break;
                        } else {
                            this.g = i;
                            nieVar = b;
                        }
                    }
                } else {
                    bi3 bi3Var = (bi3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (bi3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < bi3Var.c()) {
                            this.g = i2;
                            z02Var = null;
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
                                boolean z5 = z3 && d == bi3Var.e();
                                z = z4 && d == bi3Var.b();
                                z2 = z5;
                            }
                            this.g = i2;
                            z02Var = new z02(i3, z2, z);
                        }
                        if (z02Var != null) {
                            int i4 = z02Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            nie nieVar2 = new nie(this.f.substring(i2, i5));
                            boolean z6 = z02Var.c;
                            boolean z7 = z02Var.b;
                            ai3 ai3Var = this.h;
                            ai3 ai3Var2 = new ai3(nieVar2, d, z6, z7, ai3Var);
                            this.h = ai3Var2;
                            ai3Var2.g = i4;
                            ai3Var2.h = i4;
                            if (ai3Var != null) {
                                ai3Var.f = ai3Var2;
                            }
                            nieVar = nieVar2;
                        }
                        nieVar = null;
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
                            nieVar = new nie(this.f.substring(i2, i7));
                        }
                        nieVar = null;
                    }
                }
                if (nieVar == null) {
                    this.g++;
                    nieVar = new nie(String.valueOf(d));
                }
            }
            if (nieVar == null) {
                break;
            } else {
                rq6Var.b(nieVar);
            }
        }
        e(null);
        rq6 rq6Var2 = (rq6) rq6Var.c;
        rq6 rq6Var3 = (rq6) rq6Var.d;
        if (rq6Var2 == rq6Var3) {
            return;
        }
        xrh.b(rq6Var2, rq6Var3);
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

    public final void e(ai3 ai3Var) {
        boolean z;
        rq6 rq6Var;
        HashMap hashMap = new HashMap();
        ai3 ai3Var2 = this.h;
        while (ai3Var2 != null) {
            ai3 ai3Var3 = ai3Var2.e;
            if (ai3Var3 == ai3Var) {
                break;
            } else {
                ai3Var2 = ai3Var3;
            }
        }
        while (ai3Var2 != null) {
            nie nieVar = ai3Var2.a;
            char c = ai3Var2.b;
            bi3 bi3Var = (bi3) this.d.get(Character.valueOf(c));
            if (!ai3Var2.d || bi3Var == null) {
                ai3Var2 = ai3Var2.f;
            } else {
                char e = bi3Var.e();
                ai3 ai3Var4 = ai3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    ai3Var4 = ai3Var4.e;
                    if (ai3Var4 == null || ai3Var4 == ai3Var || ai3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (ai3Var4.c && ai3Var4.b == e) {
                        i = bi3Var.d(ai3Var4, ai3Var2);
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
                    nie nieVar2 = ai3Var4.a;
                    ai3Var4.g -= i;
                    ai3Var2.g -= i;
                    nieVar2.g = eu2.n(i, 0, nieVar2.g);
                    nieVar.g = eu2.n(i, 0, nieVar.g);
                    ai3 ai3Var5 = ai3Var2.e;
                    while (ai3Var5 != null && ai3Var5 != ai3Var4) {
                        ai3 ai3Var6 = ai3Var5.e;
                        f(ai3Var5);
                        ai3Var5 = ai3Var6;
                    }
                    if (nieVar2 != nieVar && (rq6Var = (rq6) nieVar2.f) != nieVar) {
                        xrh.b(rq6Var, (rq6) nieVar.e);
                    }
                    bi3Var.a(nieVar2, nieVar, i);
                    if (ai3Var4.g == 0) {
                        ai3Var4.a.g();
                        f(ai3Var4);
                    }
                    if (ai3Var2.g == 0) {
                        ai3 ai3Var7 = ai3Var2.f;
                        nieVar.g();
                        f(ai3Var2);
                        ai3Var2 = ai3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), ai3Var2.e);
                        if (!ai3Var2.c) {
                            f(ai3Var2);
                        }
                    }
                    ai3Var2 = ai3Var2.f;
                }
            }
        }
        while (true) {
            ai3 ai3Var8 = this.h;
            if (ai3Var8 == null || ai3Var8 == ai3Var) {
                return;
            } else {
                f(ai3Var8);
            }
        }
    }

    public final void f(ai3 ai3Var) {
        ai3 ai3Var2 = ai3Var.e;
        if (ai3Var2 != null) {
            ai3Var2.f = ai3Var.f;
        }
        ai3 ai3Var3 = ai3Var.f;
        if (ai3Var3 == null) {
            this.h = ai3Var2;
        } else {
            ai3Var3.e = ai3Var2;
        }
    }
}
