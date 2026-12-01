// default package

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mo6 implements ts5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final ap4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public fm6 e;
    public String f;
    public int g;
    public uf3 h;
    public mz0 i;

    public mo6(ap4 ap4Var, ArrayList arrayList, ArrayList arrayList2) {
        mva mvaVar;
        this.a = ap4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ws5 ws5Var = (ws5) obj;
            char c = ws5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(ws5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            vf3 vf3Var = (vf3) obj2;
            char e = vf3Var.e();
            char b = vf3Var.b();
            if (e == b) {
                vf3 vf3Var2 = (vf3) hashMap2.get(Character.valueOf(e));
                if (vf3Var2 == null || vf3Var2.e() != vf3Var2.b()) {
                    b(e, vf3Var, hashMap2);
                } else {
                    if (vf3Var2 instanceof mva) {
                        mvaVar = (mva) vf3Var2;
                    } else {
                        mva mvaVar2 = new mva(e);
                        mvaVar2.f(vf3Var2);
                        mvaVar = mvaVar2;
                    }
                    mvaVar.f(vf3Var);
                    hashMap2.put(Character.valueOf(e), mvaVar);
                }
            } else {
                b(e, vf3Var, hashMap2);
                b(b, vf3Var, hashMap2);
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

    public static void b(char c, vf3 vf3Var, HashMap hashMap) {
        if (((vf3) hashMap.put(Character.valueOf(c), vf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override // ts5
    public final void a(String str, fm6 fm6Var) {
        fm6 tpbVar;
        boolean z;
        boolean z2;
        i02 i02Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = fm6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                tpbVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    tpbVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ws5 ws5Var = (ws5) it.next();
                        ws5Var.a = this;
                        ws5Var.b = this.e;
                        ws5Var.c = this.f;
                        ws5Var.d = this.g;
                        fm6 b = ws5Var.b();
                        this.g = ws5Var.d;
                        if (b != null) {
                            tpbVar = b;
                            break;
                        } else {
                            this.g = i;
                            tpbVar = b;
                        }
                    }
                } else {
                    vf3 vf3Var = (vf3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (vf3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < vf3Var.c()) {
                            this.g = i2;
                            i02Var = null;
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
                                boolean z5 = z3 && d == vf3Var.e();
                                z = z4 && d == vf3Var.b();
                                z2 = z5;
                            }
                            this.g = i2;
                            i02Var = new i02(i3, z2, z);
                        }
                        if (i02Var != null) {
                            int i4 = i02Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            tpb tpbVar2 = new tpb(this.f.substring(i2, i5));
                            boolean z6 = i02Var.c;
                            boolean z7 = i02Var.b;
                            uf3 uf3Var = this.h;
                            uf3 uf3Var2 = new uf3(tpbVar2, d, z6, z7, uf3Var);
                            this.h = uf3Var2;
                            uf3Var2.g = i4;
                            uf3Var2.h = i4;
                            if (uf3Var != null) {
                                uf3Var.f = uf3Var2;
                            }
                            tpbVar = tpbVar2;
                        }
                        tpbVar = null;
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
                            tpbVar = new tpb(this.f.substring(i2, i7));
                        }
                        tpbVar = null;
                    }
                }
                if (tpbVar == null) {
                    this.g++;
                    tpbVar = new tpb(String.valueOf(d));
                }
            }
            if (tpbVar == null) {
                break;
            } else {
                fm6Var.b(tpbVar);
            }
        }
        e(null);
        fm6 fm6Var2 = (fm6) fm6Var.c;
        fm6 fm6Var3 = (fm6) fm6Var.d;
        if (fm6Var2 == fm6Var3) {
            return;
        }
        pve.b(fm6Var2, fm6Var3);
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

    public final void e(uf3 uf3Var) {
        boolean z;
        fm6 fm6Var;
        HashMap hashMap = new HashMap();
        uf3 uf3Var2 = this.h;
        while (uf3Var2 != null) {
            uf3 uf3Var3 = uf3Var2.e;
            if (uf3Var3 == uf3Var) {
                break;
            } else {
                uf3Var2 = uf3Var3;
            }
        }
        while (uf3Var2 != null) {
            tpb tpbVar = uf3Var2.a;
            char c = uf3Var2.b;
            vf3 vf3Var = (vf3) this.d.get(Character.valueOf(c));
            if (!uf3Var2.d || vf3Var == null) {
                uf3Var2 = uf3Var2.f;
            } else {
                char e = vf3Var.e();
                uf3 uf3Var4 = uf3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    uf3Var4 = uf3Var4.e;
                    if (uf3Var4 == null || uf3Var4 == uf3Var || uf3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (uf3Var4.c && uf3Var4.b == e) {
                        i = vf3Var.d(uf3Var4, uf3Var2);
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
                    tpb tpbVar2 = uf3Var4.a;
                    uf3Var4.g -= i;
                    uf3Var2.g -= i;
                    tpbVar2.g = et2.m(i, 0, tpbVar2.g);
                    tpbVar.g = et2.m(i, 0, tpbVar.g);
                    uf3 uf3Var5 = uf3Var2.e;
                    while (uf3Var5 != null && uf3Var5 != uf3Var4) {
                        uf3 uf3Var6 = uf3Var5.e;
                        f(uf3Var5);
                        uf3Var5 = uf3Var6;
                    }
                    if (tpbVar2 != tpbVar && (fm6Var = (fm6) tpbVar2.f) != tpbVar) {
                        pve.b(fm6Var, (fm6) tpbVar.e);
                    }
                    vf3Var.a(tpbVar2, tpbVar, i);
                    if (uf3Var4.g == 0) {
                        uf3Var4.a.g();
                        f(uf3Var4);
                    }
                    if (uf3Var2.g == 0) {
                        uf3 uf3Var7 = uf3Var2.f;
                        tpbVar.g();
                        f(uf3Var2);
                        uf3Var2 = uf3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), uf3Var2.e);
                        if (!uf3Var2.c) {
                            f(uf3Var2);
                        }
                    }
                    uf3Var2 = uf3Var2.f;
                }
            }
        }
        while (true) {
            uf3 uf3Var8 = this.h;
            if (uf3Var8 == null || uf3Var8 == uf3Var) {
                return;
            } else {
                f(uf3Var8);
            }
        }
    }

    public final void f(uf3 uf3Var) {
        uf3 uf3Var2 = uf3Var.e;
        if (uf3Var2 != null) {
            uf3Var2.f = uf3Var.f;
        }
        uf3 uf3Var3 = uf3Var.f;
        if (uf3Var3 == null) {
            this.h = uf3Var2;
        } else {
            uf3Var3.e = uf3Var2;
        }
    }
}
