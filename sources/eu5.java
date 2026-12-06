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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class eu5 implements cu5 {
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
    public final et4 d;
    public String e;
    public int f;
    public tg3 g;
    public e01 h;

    public eu5(et4 et4Var) {
        ArrayList arrayList = (ArrayList) et4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new ey((byte) 0), new ey((byte) 1)), hashMap);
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
        this.d = et4Var;
    }

    public static void b(char c, ug3 ug3Var, HashMap hashMap) {
        if (((ug3) hashMap.put(Character.valueOf(c), ug3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        bya byaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ug3 ug3Var = (ug3) it.next();
            char e = ug3Var.e();
            char b = ug3Var.b();
            if (e == b) {
                ug3 ug3Var2 = (ug3) hashMap.get(Character.valueOf(e));
                if (ug3Var2 == null || ug3Var2.e() != ug3Var2.b()) {
                    b(e, ug3Var, hashMap);
                } else {
                    if (ug3Var2 instanceof bya) {
                        byaVar = (bya) ug3Var2;
                    } else {
                        bya byaVar2 = new bya(e);
                        byaVar2.f(ug3Var2);
                        byaVar = byaVar2;
                    }
                    byaVar.f(ug3Var);
                    hashMap.put(Character.valueOf(e), byaVar);
                }
            } else {
                b(e, ug3Var, hashMap);
                b(b, ug3Var, hashMap);
            }
        }
    }

    public static void e(isb isbVar, isb isbVar2, int i2) {
        if (isbVar == null || isbVar2 == null || isbVar == isbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(isbVar.g);
        pn6 pn6Var = (pn6) isbVar.f;
        pn6 pn6Var2 = (pn6) isbVar2.f;
        while (pn6Var != pn6Var2) {
            sb.append(((isb) pn6Var).g);
            pn6 pn6Var3 = (pn6) pn6Var.f;
            pn6Var.g();
            pn6Var = pn6Var3;
        }
        isbVar.g = sb.toString();
    }

    public static void f(pn6 pn6Var, pn6 pn6Var2) {
        isb isbVar = null;
        isb isbVar2 = null;
        int i2 = 0;
        while (pn6Var != null) {
            if (pn6Var instanceof isb) {
                isbVar2 = (isb) pn6Var;
                if (isbVar == null) {
                    isbVar = isbVar2;
                }
                i2 = isbVar2.g.length() + i2;
            } else {
                e(isbVar, isbVar2, i2);
                isbVar = null;
                isbVar2 = null;
                i2 = 0;
            }
            if (pn6Var == pn6Var2) {
                break;
            } else {
                pn6Var = (pn6) pn6Var.f;
            }
        }
        e(isbVar, isbVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [isb] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [isb] */
    /* JADX WARN: Type inference failed for: r2v55, types: [x44] */
    /* JADX WARN: Type inference failed for: r2v60, types: [isb] */
    /* JADX WARN: Type inference failed for: r2v61, types: [nq5, pn6] */
    /* JADX WARN: Type inference failed for: r2v87, types: [nq5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [nq5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [sl2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [a12] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // cu5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, pn6 pn6Var) {
        int i2;
        x44 x44Var;
        pn6 pn6Var2;
        ?? isbVar;
        isb isbVar2;
        byte b;
        nq5 nq5Var;
        String d;
        pn6 pn6Var3;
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
        isb isbVar3 = null;
        this.g = null;
        this.h = null;
        pn6 pn6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (pn6Var4 instanceof isb) {
                        isb isbVar4 = (isb) pn6Var4;
                        if (isbVar4.g.endsWith(" ")) {
                            String str4 = isbVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                isbVar4.g = gu2.m(end, 0, str4);
                            }
                            x44Var = end >= 2 ? new x44((byte) 1) : new x44((byte) 2);
                            pn6Var2 = x44Var;
                        }
                    }
                    i2 = 0;
                    x44Var = new x44((byte) 2);
                    pn6Var2 = x44Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            isbVar2 = new isb(mm5.a(d2));
                            pn6Var2 = isbVar2;
                        }
                        pn6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case yt7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    isb isbVar5 = new isb("[");
                                    e01 e01Var = this.h;
                                    e01 e01Var2 = new e01(isbVar5, i5, e01Var, this.g, false);
                                    if (e01Var != null) {
                                        e01Var.d = true;
                                    }
                                    this.h = e01Var2;
                                    pn6Var2 = isbVar5;
                                    break;
                                case yt7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        isbVar = new x44((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                isb isbVar6 = new isb(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                pn6Var2 = isbVar6;
                                                break;
                                            }
                                        }
                                        isbVar = new isb("\\");
                                    }
                                    pn6Var2 = isbVar;
                                    break;
                                case yt7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    e01 e01Var3 = this.h;
                                    if (e01Var3 == null) {
                                        pn6Var3 = new isb("]");
                                        break;
                                    } else {
                                        isb isbVar7 = (isb) e01Var3.e;
                                        boolean z2 = e01Var3.a;
                                        if (!e01Var3.c) {
                                            this.h = (e01) e01Var3.f;
                                            pn6Var3 = new isb("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = b1f.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = a74.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = b1f.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = a74.a(substring2);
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
                                                            int b2 = b1f.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !e01Var3.d ? this.e.substring(e01Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = a74.a;
                                                            wa6 wa6Var = (wa6) ((Map) this.d.c).get(a74.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (wa6Var != null) {
                                                                str2 = wa6Var.h;
                                                                str3 = wa6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (e01) this.h.f;
                                                        isbVar = new isb("]");
                                                    } else {
                                                        isbVar = z2 ? new nq5(str2, str3, (byte) 0) : new nq5(str2, str3, (byte) 1);
                                                        pn6 pn6Var5 = (pn6) isbVar7.f;
                                                        while (pn6Var5 != null) {
                                                            pn6 pn6Var6 = (pn6) pn6Var5.f;
                                                            isbVar.b(pn6Var5);
                                                            pn6Var5 = pn6Var6;
                                                        }
                                                        h((tg3) e01Var3.g);
                                                        pn6 pn6Var7 = (pn6) isbVar.c;
                                                        pn6 pn6Var8 = (pn6) isbVar.d;
                                                        if (pn6Var7 != pn6Var8) {
                                                            f(pn6Var7, pn6Var8);
                                                        }
                                                        isbVar7.g();
                                                        e01 e01Var4 = (e01) this.h.f;
                                                        this.h = e01Var4;
                                                        if (!z2) {
                                                            while (e01Var4 != null) {
                                                                if (!e01Var4.a) {
                                                                    e01Var4.c = false;
                                                                }
                                                                e01Var4 = (e01) e01Var4.f;
                                                            }
                                                        }
                                                    }
                                                    pn6Var2 = isbVar;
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
                                            pn6Var2 = isbVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        ug3 ug3Var = (ug3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < ug3Var.c()) {
                                            this.f = i15;
                                            r9 = isbVar3;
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
                                                int i20 = (i17 == 0 || g != ug3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != ug3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new a12(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            isb isbVar8 = new isb(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            tg3 tg3Var = this.g;
                                            tg3 tg3Var2 = new tg3(isbVar8, g, z3, z4, tg3Var);
                                            this.g = tg3Var2;
                                            tg3Var2.g = i22;
                                            tg3Var2.h = i22;
                                            if (tg3Var != null) {
                                                tg3Var.f = tg3Var2;
                                            }
                                            pn6Var2 = isbVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        pn6Var2 = isbVar3;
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
                                            pn6Var2 = new isb(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        pn6Var2 = isbVar3;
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
                                        isbVar2 = new isb(d3);
                                        pn6Var2 = isbVar2;
                                    }
                                } while (!d.equals(d3));
                                sl2 sl2Var = new sl2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (z3f.b(' ', replace, 0, length2) != length2) {
                                        replace = gu2.m(1, 1, replace);
                                    }
                                }
                                sl2Var.h = replace;
                                pn6Var3 = sl2Var;
                            }
                            pn6Var2 = null;
                        }
                        pn6Var2 = pn6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String m2 = gu2.m(1, 1, d4);
                            nq5Var = new nq5("mailto:".concat(m2), null, (byte) 1);
                            nq5Var.b(new isb(m2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String m3 = gu2.m(1, 1, d5);
                                nq5Var = new nq5(m3, null, (byte) 1);
                                nq5Var.b(new isb(m3));
                            } else {
                                pn6Var2 = null;
                                if (pn6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? sl2Var2 = new sl2(b);
                                        sl2Var2.h = d6;
                                        isbVar2 = sl2Var2;
                                        pn6Var2 = isbVar2;
                                    }
                                    pn6Var2 = null;
                                }
                            }
                        }
                        pn6Var2 = nq5Var;
                        if (pn6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        isb isbVar9 = new isb("![");
                        e01 e01Var5 = this.h;
                        e01 e01Var6 = new e01(isbVar9, i28, e01Var5, this.g, true);
                        if (e01Var5 != null) {
                            e01Var5.d = true;
                        }
                        this.h = e01Var6;
                        pn6Var2 = isbVar9;
                        i2 = 0;
                    } else {
                        isbVar = new isb("!");
                        pn6Var2 = isbVar;
                        i2 = 0;
                    }
                }
                if (pn6Var2 != null) {
                    pn6Var4 = pn6Var2;
                    if (pn6Var4 != null) {
                        h(null);
                        pn6 pn6Var9 = (pn6) pn6Var.c;
                        pn6 pn6Var10 = (pn6) pn6Var.d;
                        if (pn6Var9 == pn6Var10) {
                            return;
                        }
                        f(pn6Var9, pn6Var10);
                        return;
                    }
                    pn6Var.b(pn6Var4);
                    i4 = i2;
                    isbVar3 = null;
                } else {
                    this.f++;
                    isbVar3 = new isb(String.valueOf(g));
                }
            }
            pn6Var4 = isbVar3;
            if (pn6Var4 != null) {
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

    public final void h(tg3 tg3Var) {
        boolean z;
        pn6 pn6Var;
        HashMap hashMap = new HashMap();
        tg3 tg3Var2 = this.g;
        while (tg3Var2 != null) {
            tg3 tg3Var3 = tg3Var2.e;
            if (tg3Var3 == tg3Var) {
                break;
            } else {
                tg3Var2 = tg3Var3;
            }
        }
        while (tg3Var2 != null) {
            isb isbVar = tg3Var2.a;
            char c = tg3Var2.b;
            ug3 ug3Var = (ug3) this.c.get(Character.valueOf(c));
            if (!tg3Var2.d || ug3Var == null) {
                tg3Var2 = tg3Var2.f;
            } else {
                char e = ug3Var.e();
                tg3 tg3Var4 = tg3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    tg3Var4 = tg3Var4.e;
                    if (tg3Var4 == null || tg3Var4 == tg3Var || tg3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (tg3Var4.c && tg3Var4.b == e) {
                        i2 = ug3Var.d(tg3Var4, tg3Var2);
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
                    isb isbVar2 = tg3Var4.a;
                    tg3Var4.g -= i2;
                    tg3Var2.g -= i2;
                    isbVar2.g = gu2.m(i2, 0, isbVar2.g);
                    isbVar.g = gu2.m(i2, 0, isbVar.g);
                    tg3 tg3Var5 = tg3Var2.e;
                    while (tg3Var5 != null && tg3Var5 != tg3Var4) {
                        tg3 tg3Var6 = tg3Var5.e;
                        i(tg3Var5);
                        tg3Var5 = tg3Var6;
                    }
                    if (isbVar2 != isbVar && (pn6Var = (pn6) isbVar2.f) != isbVar) {
                        f(pn6Var, (pn6) isbVar.e);
                    }
                    ug3Var.a(isbVar2, isbVar, i2);
                    if (tg3Var4.g == 0) {
                        tg3Var4.a.g();
                        i(tg3Var4);
                    }
                    if (tg3Var2.g == 0) {
                        tg3 tg3Var7 = tg3Var2.f;
                        isbVar.g();
                        i(tg3Var2);
                        tg3Var2 = tg3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), tg3Var2.e);
                        if (!tg3Var2.c) {
                            i(tg3Var2);
                        }
                    }
                    tg3Var2 = tg3Var2.f;
                }
            }
        }
        while (true) {
            tg3 tg3Var8 = this.g;
            if (tg3Var8 == null || tg3Var8 == tg3Var) {
                return;
            } else {
                i(tg3Var8);
            }
        }
    }

    public final void i(tg3 tg3Var) {
        tg3 tg3Var2 = tg3Var.e;
        if (tg3Var2 != null) {
            tg3Var2.f = tg3Var.f;
        }
        tg3 tg3Var3 = tg3Var.f;
        if (tg3Var3 == null) {
            this.g = tg3Var2;
        } else {
            tg3Var3.e = tg3Var2;
        }
    }
}
