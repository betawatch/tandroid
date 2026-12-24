// default package

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dt6 implements pw5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final xq4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public jq6 e;
    public String f;
    public int g;
    public gh3 h;
    public g01 i;

    public dt6(xq4 xq4Var, ArrayList arrayList, ArrayList arrayList2) {
        e2b e2bVar;
        this.a = xq4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            sw5 sw5Var = (sw5) obj;
            char c = sw5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(sw5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            hh3 hh3Var = (hh3) obj2;
            char e = hh3Var.e();
            char b = hh3Var.b();
            if (e == b) {
                hh3 hh3Var2 = (hh3) hashMap2.get(Character.valueOf(e));
                if (hh3Var2 == null || hh3Var2.e() != hh3Var2.b()) {
                    b(e, hh3Var, hashMap2);
                } else {
                    if (hh3Var2 instanceof e2b) {
                        e2bVar = (e2b) hh3Var2;
                    } else {
                        e2b e2bVar2 = new e2b(e);
                        e2bVar2.f(hh3Var2);
                        e2bVar = e2bVar2;
                    }
                    e2bVar.f(hh3Var);
                    hashMap2.put(Character.valueOf(e), e2bVar);
                }
            } else {
                b(e, hh3Var, hashMap2);
                b(b, hh3Var, hashMap2);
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

    public static void b(char c, hh3 hh3Var, HashMap hashMap) {
        if (((hh3) hashMap.put(Character.valueOf(c), hh3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override // pw5
    public final void a(String str, jq6 jq6Var) {
        jq6 exbVar;
        boolean z;
        boolean z2;
        u02 u02Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = jq6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                exbVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    exbVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        sw5 sw5Var = (sw5) it.next();
                        sw5Var.a = this;
                        sw5Var.b = this.e;
                        sw5Var.c = this.f;
                        sw5Var.d = this.g;
                        jq6 b = sw5Var.b();
                        this.g = sw5Var.d;
                        if (b != null) {
                            exbVar = b;
                            break;
                        } else {
                            this.g = i;
                            exbVar = b;
                        }
                    }
                } else {
                    hh3 hh3Var = (hh3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (hh3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < hh3Var.c()) {
                            this.g = i2;
                            u02Var = null;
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
                                boolean z5 = z3 && d == hh3Var.e();
                                z = z4 && d == hh3Var.b();
                                z2 = z5;
                            }
                            this.g = i2;
                            u02Var = new u02(i3, z2, z);
                        }
                        if (u02Var != null) {
                            int i4 = u02Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            exb exbVar2 = new exb(this.f.substring(i2, i5));
                            boolean z6 = u02Var.c;
                            boolean z7 = u02Var.b;
                            gh3 gh3Var = this.h;
                            gh3 gh3Var2 = new gh3(exbVar2, d, z6, z7, gh3Var);
                            this.h = gh3Var2;
                            gh3Var2.g = i4;
                            gh3Var2.h = i4;
                            if (gh3Var != null) {
                                gh3Var.f = gh3Var2;
                            }
                            exbVar = exbVar2;
                        }
                        exbVar = null;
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
                            exbVar = new exb(this.f.substring(i2, i7));
                        }
                        exbVar = null;
                    }
                }
                if (exbVar == null) {
                    this.g++;
                    exbVar = new exb(String.valueOf(d));
                }
            }
            if (exbVar == null) {
                break;
            } else {
                jq6Var.b(exbVar);
            }
        }
        e(null);
        jq6 jq6Var2 = (jq6) jq6Var.c;
        jq6 jq6Var3 = (jq6) jq6Var.d;
        if (jq6Var2 == jq6Var3) {
            return;
        }
        i4f.b(jq6Var2, jq6Var3);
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

    public final void e(gh3 gh3Var) {
        boolean z;
        jq6 jq6Var;
        HashMap hashMap = new HashMap();
        gh3 gh3Var2 = this.h;
        while (gh3Var2 != null) {
            gh3 gh3Var3 = gh3Var2.e;
            if (gh3Var3 == gh3Var) {
                break;
            } else {
                gh3Var2 = gh3Var3;
            }
        }
        while (gh3Var2 != null) {
            exb exbVar = gh3Var2.a;
            char c = gh3Var2.b;
            hh3 hh3Var = (hh3) this.d.get(Character.valueOf(c));
            if (!gh3Var2.d || hh3Var == null) {
                gh3Var2 = gh3Var2.f;
            } else {
                char e = hh3Var.e();
                gh3 gh3Var4 = gh3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    gh3Var4 = gh3Var4.e;
                    if (gh3Var4 == null || gh3Var4 == gh3Var || gh3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (gh3Var4.c && gh3Var4.b == e) {
                        i = hh3Var.d(gh3Var4, gh3Var2);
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
                    exb exbVar2 = gh3Var4.a;
                    gh3Var4.g -= i;
                    gh3Var2.g -= i;
                    exbVar2.g = xu2.l(i, 0, exbVar2.g);
                    exbVar.g = xu2.l(i, 0, exbVar.g);
                    gh3 gh3Var5 = gh3Var2.e;
                    while (gh3Var5 != null && gh3Var5 != gh3Var4) {
                        gh3 gh3Var6 = gh3Var5.e;
                        f(gh3Var5);
                        gh3Var5 = gh3Var6;
                    }
                    if (exbVar2 != exbVar && (jq6Var = (jq6) exbVar2.f) != exbVar) {
                        i4f.b(jq6Var, (jq6) exbVar.e);
                    }
                    hh3Var.a(exbVar2, exbVar, i);
                    if (gh3Var4.g == 0) {
                        gh3Var4.a.g();
                        f(gh3Var4);
                    }
                    if (gh3Var2.g == 0) {
                        gh3 gh3Var7 = gh3Var2.f;
                        exbVar.g();
                        f(gh3Var2);
                        gh3Var2 = gh3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), gh3Var2.e);
                        if (!gh3Var2.c) {
                            f(gh3Var2);
                        }
                    }
                    gh3Var2 = gh3Var2.f;
                }
            }
        }
        while (true) {
            gh3 gh3Var8 = this.h;
            if (gh3Var8 == null || gh3Var8 == gh3Var) {
                return;
            } else {
                f(gh3Var8);
            }
        }
    }

    public final void f(gh3 gh3Var) {
        gh3 gh3Var2 = gh3Var.e;
        if (gh3Var2 != null) {
            gh3Var2.f = gh3Var.f;
        }
        gh3 gh3Var3 = gh3Var.f;
        if (gh3Var3 == null) {
            this.h = gh3Var2;
        } else {
            gh3Var3.e = gh3Var2;
        }
    }
}
