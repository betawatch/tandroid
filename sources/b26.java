// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class b26 implements z16 {
    public static final Pattern i = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern j = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);
    public static final Pattern k = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern l = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);
    public static final Pattern m = Pattern.compile("`+");
    public static final Pattern n = Pattern.compile("^`+");
    public static final Pattern o = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");
    public static final Pattern p = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");
    public static final Pattern q = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern r = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern s = Pattern.compile("\\s+");
    public static final Pattern t = Pattern.compile(" *$");
    public final BitSet a;
    public final BitSet b;
    public final HashMap c;
    public final ti4 d;
    public String e;
    public int f;
    public vk3 g;
    public t11 h;

    public b26(ti4 ti4Var) {
        ArrayList arrayList = (ArrayList) ti4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new mz((byte) 0), new mz((byte) 1)), hashMap);
        c(arrayList, hashMap);
        this.c = hashMap;
        Set keySet = hashMap.keySet();
        BitSet bitSet = new BitSet();
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            bitSet.set(((Character) it.next()).charValue());
        }
        this.b = bitSet;
        BitSet bitSet2 = new BitSet();
        bitSet2.or(bitSet);
        bitSet2.set(10);
        bitSet2.set(96);
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(92);
        bitSet2.set(33);
        bitSet2.set(60);
        bitSet2.set(38);
        this.a = bitSet2;
        this.d = ti4Var;
    }

    public static void b(char c, wk3 wk3Var, HashMap hashMap) {
        if (((wk3) hashMap.put(Character.valueOf(c), wk3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        r9b r9bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wk3 wk3Var = (wk3) it.next();
            char e = wk3Var.e();
            char b = wk3Var.b();
            if (e == b) {
                wk3 wk3Var2 = (wk3) hashMap.get(Character.valueOf(e));
                if (wk3Var2 == null || wk3Var2.e() != wk3Var2.b()) {
                    b(e, wk3Var, hashMap);
                } else {
                    if (wk3Var2 instanceof r9b) {
                        r9bVar = (r9b) wk3Var2;
                    } else {
                        r9b r9bVar2 = new r9b(e);
                        r9bVar2.f(wk3Var2);
                        r9bVar = r9bVar2;
                    }
                    r9bVar.f(wk3Var);
                    hashMap.put(Character.valueOf(e), r9bVar);
                }
            } else {
                b(e, wk3Var, hashMap);
                b(b, wk3Var, hashMap);
            }
        }
    }

    public static void e(fod fodVar, fod fodVar2, int i2) {
        if (fodVar == null || fodVar2 == null || fodVar == fodVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(fodVar.g);
        ew6 ew6Var = (ew6) fodVar.f;
        ew6 ew6Var2 = (ew6) fodVar2.f;
        while (ew6Var != ew6Var2) {
            sb.append(((fod) ew6Var).g);
            ew6 ew6Var3 = (ew6) ew6Var.f;
            ew6Var.g();
            ew6Var = ew6Var3;
        }
        fodVar.g = sb.toString();
    }

    public static void f(ew6 ew6Var, ew6 ew6Var2) {
        fod fodVar = null;
        fod fodVar2 = null;
        int i2 = 0;
        while (ew6Var != null) {
            if (ew6Var instanceof fod) {
                fodVar2 = (fod) ew6Var;
                if (fodVar == null) {
                    fodVar = fodVar2;
                }
                i2 = fodVar2.g.length() + i2;
            } else {
                e(fodVar, fodVar2, i2);
                fodVar = null;
                fodVar2 = null;
                i2 = 0;
            }
            if (ew6Var == ew6Var2) {
                break;
            } else {
                ew6Var = (ew6) ew6Var.f;
            }
        }
        e(fodVar, fodVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [fod] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [fod] */
    /* JADX WARN: Type inference failed for: r2v55, types: [k94] */
    /* JADX WARN: Type inference failed for: r2v60, types: [fod] */
    /* JADX WARN: Type inference failed for: r2v61, types: [ew6, gy5] */
    /* JADX WARN: Type inference failed for: r2v87, types: [gy5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [gy5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [go2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [t22] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // z16
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, ew6 ew6Var) {
        int i2;
        k94 k94Var;
        ew6 ew6Var2;
        ?? fodVar;
        fod fodVar2;
        byte b;
        gy5 gy5Var;
        String d;
        ew6 ew6Var3;
        int i3;
        boolean z;
        String str2;
        String str3;
        ?? r4;
        ?? r8;
        ?? r9;
        this.e = str.trim();
        int i4 = 0;
        this.f = 0;
        fod fodVar3 = null;
        this.g = null;
        this.h = null;
        ew6 ew6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (ew6Var4 instanceof fod) {
                        fod fodVar4 = (fod) ew6Var4;
                        if (fodVar4.g.endsWith(" ")) {
                            String str4 = fodVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                fodVar4.g = sw2.n(end, 0, str4);
                            }
                            k94Var = end >= 2 ? new k94((byte) 1) : new k94((byte) 2);
                            ew6Var2 = k94Var;
                        }
                    }
                    i2 = 0;
                    k94Var = new k94((byte) 2);
                    ew6Var2 = k94Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            fodVar2 = new fod(fu5.a(d2));
                            ew6Var2 = fodVar2;
                        }
                        ew6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case e38.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    fod fodVar5 = new fod("[");
                                    t11 t11Var = this.h;
                                    t11 t11Var2 = new t11(fodVar5, i5, t11Var, this.g, false);
                                    if (t11Var != null) {
                                        t11Var.d = true;
                                    }
                                    this.h = t11Var2;
                                    ew6Var2 = fodVar5;
                                    break;
                                case e38.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        fodVar = new k94((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                fod fodVar6 = new fod(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                ew6Var2 = fodVar6;
                                                break;
                                            }
                                        }
                                        fodVar = new fod("\\");
                                    }
                                    ew6Var2 = fodVar;
                                    break;
                                case e38.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    t11 t11Var3 = this.h;
                                    if (t11Var3 == null) {
                                        ew6Var3 = new fod("]");
                                        break;
                                    } else {
                                        fod fodVar7 = (fod) t11Var3.e;
                                        boolean z2 = t11Var3.a;
                                        if (!t11Var3.c) {
                                            this.h = (t11) t11Var3.f;
                                            ew6Var3 = new fod("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = i0h.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = qb4.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = i0h.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = qb4.a(substring2);
                                                        }
                                                        d(pattern);
                                                    } else {
                                                        str3 = null;
                                                    }
                                                    if (g() == ')') {
                                                        this.f++;
                                                        z = true;
                                                    } else {
                                                        this.f = i8;
                                                        z = false;
                                                    }
                                                    if (!z) {
                                                        int i11 = this.f;
                                                        if (i11 < this.e.length() && this.e.charAt(this.f) == '[') {
                                                            int i12 = this.f + 1;
                                                            int b2 = i0h.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !t11Var3.d ? this.e.substring(t11Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = qb4.a;
                                                            ij6 ij6Var = (ij6) ((Map) this.d.c).get(qb4.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (ij6Var != null) {
                                                                str2 = ij6Var.h;
                                                                str3 = ij6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (t11) this.h.f;
                                                        fodVar = new fod("]");
                                                    } else {
                                                        fodVar = z2 ? new gy5(str2, str3, (byte) 0) : new gy5(str2, str3, (byte) 1);
                                                        ew6 ew6Var5 = (ew6) fodVar7.f;
                                                        while (ew6Var5 != null) {
                                                            ew6 ew6Var6 = (ew6) ew6Var5.f;
                                                            fodVar.b(ew6Var5);
                                                            ew6Var5 = ew6Var6;
                                                        }
                                                        h((vk3) t11Var3.g);
                                                        ew6 ew6Var7 = (ew6) fodVar.c;
                                                        ew6 ew6Var8 = (ew6) fodVar.d;
                                                        if (ew6Var7 != ew6Var8) {
                                                            f(ew6Var7, ew6Var8);
                                                        }
                                                        fodVar7.g();
                                                        t11 t11Var4 = (t11) this.h.f;
                                                        this.h = t11Var4;
                                                        if (!z2) {
                                                            while (t11Var4 != null) {
                                                                if (!t11Var4.a) {
                                                                    t11Var4.c = false;
                                                                }
                                                                t11Var4 = (t11) t11Var4.f;
                                                            }
                                                        }
                                                    }
                                                    ew6Var2 = fodVar;
                                                    break;
                                                } else {
                                                    z = false;
                                                }
                                            } else {
                                                i3 = 1;
                                                z = false;
                                                str2 = null;
                                            }
                                            str3 = null;
                                            if (!z) {
                                            }
                                            if (z) {
                                            }
                                            ew6Var2 = fodVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        wk3 wk3Var = (wk3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < wk3Var.c()) {
                                            this.f = i15;
                                            r9 = fodVar3;
                                        } else {
                                            String substring4 = i15 == 0 ? "\n" : this.e.substring(i15 - 1, i15);
                                            char g3 = g();
                                            String valueOf = g3 != 0 ? String.valueOf(g3) : "\n";
                                            Pattern pattern3 = i;
                                            boolean matches = pattern3.matcher(substring4).matches();
                                            Pattern pattern4 = r;
                                            boolean matches2 = pattern4.matcher(substring4).matches();
                                            boolean matches3 = pattern3.matcher(valueOf).matches();
                                            boolean matches4 = pattern4.matcher(valueOf).matches();
                                            int i17 = (matches4 || !(!matches3 || matches2 || matches)) ? i4 : 1;
                                            int i18 = (matches2 || !(!matches || matches4 || matches3)) ? i4 : 1;
                                            if (g == '_') {
                                                int i19 = (i17 == 0 || !(i18 == 0 || matches)) ? i4 : 1;
                                                if (i18 == 0 || !(i17 == 0 || matches3)) {
                                                    r8 = i4;
                                                    r4 = i19;
                                                } else {
                                                    r8 = 1;
                                                    r4 = i19;
                                                }
                                            } else {
                                                int i20 = (i17 == 0 || g != wk3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != wk3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new t22(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            fod fodVar8 = new fod(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            vk3 vk3Var = this.g;
                                            vk3 vk3Var2 = new vk3(fodVar8, g, z3, z4, vk3Var);
                                            this.g = vk3Var2;
                                            vk3Var2.g = i22;
                                            vk3Var2.h = i22;
                                            if (vk3Var != null) {
                                                vk3Var.f = vk3Var2;
                                            }
                                            ew6Var2 = fodVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        ew6Var2 = fodVar3;
                                        i2 = i4;
                                    } else {
                                        int i24 = this.f;
                                        int length = this.e.length();
                                        while (true) {
                                            int i25 = this.f;
                                            if (i25 != length) {
                                                if (!this.a.get(this.e.charAt(i25))) {
                                                    this.f++;
                                                }
                                            }
                                        }
                                        int i26 = this.f;
                                        if (i24 != i26) {
                                            ew6Var2 = new fod(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        ew6Var2 = fodVar3;
                                        i2 = i4;
                                    }
                                    break;
                            }
                        } else {
                            String d3 = d(n);
                            if (d3 != null) {
                                int i27 = this.f;
                                do {
                                    d = d(m);
                                    if (d == null) {
                                        this.f = i27;
                                        fodVar2 = new fod(d3);
                                        ew6Var2 = fodVar2;
                                    }
                                } while (!d.equals(d3));
                                go2 go2Var = new go2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (j3h.b(' ', replace, 0, length2) != length2) {
                                        replace = sw2.n(1, 1, replace);
                                    }
                                }
                                go2Var.h = replace;
                                ew6Var3 = go2Var;
                            }
                            ew6Var2 = null;
                        }
                        ew6Var2 = ew6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String n2 = sw2.n(1, 1, d4);
                            gy5Var = new gy5("mailto:".concat(n2), null, (byte) 1);
                            gy5Var.b(new fod(n2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String n3 = sw2.n(1, 1, d5);
                                gy5Var = new gy5(n3, null, (byte) 1);
                                gy5Var.b(new fod(n3));
                            } else {
                                ew6Var2 = null;
                                if (ew6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? go2Var2 = new go2(b);
                                        go2Var2.h = d6;
                                        fodVar2 = go2Var2;
                                        ew6Var2 = fodVar2;
                                    }
                                    ew6Var2 = null;
                                }
                            }
                        }
                        ew6Var2 = gy5Var;
                        if (ew6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        fod fodVar9 = new fod("![");
                        t11 t11Var5 = this.h;
                        t11 t11Var6 = new t11(fodVar9, i28, t11Var5, this.g, true);
                        if (t11Var5 != null) {
                            t11Var5.d = true;
                        }
                        this.h = t11Var6;
                        ew6Var2 = fodVar9;
                        i2 = 0;
                    } else {
                        fodVar = new fod("!");
                        ew6Var2 = fodVar;
                        i2 = 0;
                    }
                }
                if (ew6Var2 != null) {
                    ew6Var4 = ew6Var2;
                    if (ew6Var4 != null) {
                        h(null);
                        ew6 ew6Var9 = (ew6) ew6Var.c;
                        ew6 ew6Var10 = (ew6) ew6Var.d;
                        if (ew6Var9 == ew6Var10) {
                            return;
                        }
                        f(ew6Var9, ew6Var10);
                        return;
                    }
                    ew6Var.b(ew6Var4);
                    i4 = i2;
                    fodVar3 = null;
                } else {
                    this.f++;
                    fodVar3 = new fod(String.valueOf(g));
                }
            }
            ew6Var4 = fodVar3;
            if (ew6Var4 != null) {
            }
        }
    }

    public final String d(Pattern pattern) {
        if (this.f >= this.e.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.e);
        matcher.region(this.f, this.e.length());
        if (!matcher.find()) {
            return null;
        }
        this.f = matcher.end();
        return matcher.group();
    }

    public final char g() {
        if (this.f < this.e.length()) {
            return this.e.charAt(this.f);
        }
        return (char) 0;
    }

    public final void h(vk3 vk3Var) {
        boolean z;
        ew6 ew6Var;
        HashMap hashMap = new HashMap();
        vk3 vk3Var2 = this.g;
        while (vk3Var2 != null) {
            vk3 vk3Var3 = vk3Var2.e;
            if (vk3Var3 == vk3Var) {
                break;
            } else {
                vk3Var2 = vk3Var3;
            }
        }
        while (vk3Var2 != null) {
            fod fodVar = vk3Var2.a;
            char c = vk3Var2.b;
            wk3 wk3Var = (wk3) this.c.get(Character.valueOf(c));
            if (!vk3Var2.d || wk3Var == null) {
                vk3Var2 = vk3Var2.f;
            } else {
                char e = wk3Var.e();
                vk3 vk3Var4 = vk3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    vk3Var4 = vk3Var4.e;
                    if (vk3Var4 == null || vk3Var4 == vk3Var || vk3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (vk3Var4.c && vk3Var4.b == e) {
                        i2 = wk3Var.d(vk3Var4, vk3Var2);
                        z2 = true;
                        if (i2 > 0) {
                            z = true;
                            break;
                        }
                    }
                }
                z = z2;
                z2 = false;
                if (z2) {
                    fod fodVar2 = vk3Var4.a;
                    vk3Var4.g -= i2;
                    vk3Var2.g -= i2;
                    fodVar2.g = sw2.n(i2, 0, fodVar2.g);
                    fodVar.g = sw2.n(i2, 0, fodVar.g);
                    vk3 vk3Var5 = vk3Var2.e;
                    while (vk3Var5 != null && vk3Var5 != vk3Var4) {
                        vk3 vk3Var6 = vk3Var5.e;
                        i(vk3Var5);
                        vk3Var5 = vk3Var6;
                    }
                    if (fodVar2 != fodVar && (ew6Var = (ew6) fodVar2.f) != fodVar) {
                        f(ew6Var, (ew6) fodVar.e);
                    }
                    wk3Var.a(fodVar2, fodVar, i2);
                    if (vk3Var4.g == 0) {
                        vk3Var4.a.g();
                        i(vk3Var4);
                    }
                    if (vk3Var2.g == 0) {
                        vk3 vk3Var7 = vk3Var2.f;
                        fodVar.g();
                        i(vk3Var2);
                        vk3Var2 = vk3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), vk3Var2.e);
                        if (!vk3Var2.c) {
                            i(vk3Var2);
                        }
                    }
                    vk3Var2 = vk3Var2.f;
                }
            }
        }
        while (true) {
            vk3 vk3Var8 = this.g;
            if (vk3Var8 == null || vk3Var8 == vk3Var) {
                return;
            } else {
                i(vk3Var8);
            }
        }
    }

    public final void i(vk3 vk3Var) {
        vk3 vk3Var2 = vk3Var.e;
        if (vk3Var2 != null) {
            vk3Var2.f = vk3Var.f;
        }
        vk3 vk3Var3 = vk3Var.f;
        if (vk3Var3 == null) {
            this.g = vk3Var2;
        } else {
            vk3Var3.e = vk3Var2;
        }
    }
}
