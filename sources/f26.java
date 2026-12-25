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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class f26 implements d26 {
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
    public final yi4 d;
    public String e;
    public int f;
    public bl3 g;
    public x11 h;

    public f26(yi4 yi4Var) {
        ArrayList arrayList = (ArrayList) yi4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new oz((byte) 0), new oz((byte) 1)), hashMap);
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
        this.d = yi4Var;
    }

    public static void b(char c, cl3 cl3Var, HashMap hashMap) {
        if (((cl3) hashMap.put(Character.valueOf(c), cl3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        z8b z8bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cl3 cl3Var = (cl3) it.next();
            char e = cl3Var.e();
            char b = cl3Var.b();
            if (e == b) {
                cl3 cl3Var2 = (cl3) hashMap.get(Character.valueOf(e));
                if (cl3Var2 == null || cl3Var2.e() != cl3Var2.b()) {
                    b(e, cl3Var, hashMap);
                } else {
                    if (cl3Var2 instanceof z8b) {
                        z8bVar = (z8b) cl3Var2;
                    } else {
                        z8b z8bVar2 = new z8b(e);
                        z8bVar2.f(cl3Var2);
                        z8bVar = z8bVar2;
                    }
                    z8bVar.f(cl3Var);
                    hashMap.put(Character.valueOf(e), z8bVar);
                }
            } else {
                b(e, cl3Var, hashMap);
                b(b, cl3Var, hashMap);
            }
        }
    }

    public static void e(u3c u3cVar, u3c u3cVar2, int i2) {
        if (u3cVar == null || u3cVar2 == null || u3cVar == u3cVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(u3cVar.g);
        iw6 iw6Var = (iw6) u3cVar.f;
        iw6 iw6Var2 = (iw6) u3cVar2.f;
        while (iw6Var != iw6Var2) {
            sb.append(((u3c) iw6Var).g);
            iw6 iw6Var3 = (iw6) iw6Var.f;
            iw6Var.g();
            iw6Var = iw6Var3;
        }
        u3cVar.g = sb.toString();
    }

    public static void f(iw6 iw6Var, iw6 iw6Var2) {
        u3c u3cVar = null;
        u3c u3cVar2 = null;
        int i2 = 0;
        while (iw6Var != null) {
            if (iw6Var instanceof u3c) {
                u3cVar2 = (u3c) iw6Var;
                if (u3cVar == null) {
                    u3cVar = u3cVar2;
                }
                i2 = u3cVar2.g.length() + i2;
            } else {
                e(u3cVar, u3cVar2, i2);
                u3cVar = null;
                u3cVar2 = null;
                i2 = 0;
            }
            if (iw6Var == iw6Var2) {
                break;
            } else {
                iw6Var = (iw6) iw6Var.f;
            }
        }
        e(u3cVar, u3cVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [u3c] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [u3c] */
    /* JADX WARN: Type inference failed for: r2v55, types: [o94] */
    /* JADX WARN: Type inference failed for: r2v60, types: [u3c] */
    /* JADX WARN: Type inference failed for: r2v61, types: [iw6, ly5] */
    /* JADX WARN: Type inference failed for: r2v87, types: [ly5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [ly5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [mo2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [y22] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // d26
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, iw6 iw6Var) {
        int i2;
        o94 o94Var;
        iw6 iw6Var2;
        ?? u3cVar;
        u3c u3cVar2;
        byte b;
        ly5 ly5Var;
        String d;
        iw6 iw6Var3;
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
        u3c u3cVar3 = null;
        this.g = null;
        this.h = null;
        iw6 iw6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (iw6Var4 instanceof u3c) {
                        u3c u3cVar4 = (u3c) iw6Var4;
                        if (u3cVar4.g.endsWith(" ")) {
                            String str4 = u3cVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                u3cVar4.g = yw2.n(end, 0, str4);
                            }
                            o94Var = end >= 2 ? new o94((byte) 1) : new o94((byte) 2);
                            iw6Var2 = o94Var;
                        }
                    }
                    i2 = 0;
                    o94Var = new o94((byte) 2);
                    iw6Var2 = o94Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            u3cVar2 = new u3c(ku5.a(d2));
                            iw6Var2 = u3cVar2;
                        }
                        iw6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case v28.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    u3c u3cVar5 = new u3c("[");
                                    x11 x11Var = this.h;
                                    x11 x11Var2 = new x11(u3cVar5, i5, x11Var, this.g, false);
                                    if (x11Var != null) {
                                        x11Var.d = true;
                                    }
                                    this.h = x11Var2;
                                    iw6Var2 = u3cVar5;
                                    break;
                                case v28.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        u3cVar = new o94((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                u3c u3cVar6 = new u3c(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                iw6Var2 = u3cVar6;
                                                break;
                                            }
                                        }
                                        u3cVar = new u3c("\\");
                                    }
                                    iw6Var2 = u3cVar;
                                    break;
                                case v28.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    x11 x11Var3 = this.h;
                                    if (x11Var3 == null) {
                                        iw6Var3 = new u3c("]");
                                        break;
                                    } else {
                                        u3c u3cVar7 = (u3c) x11Var3.e;
                                        boolean z2 = x11Var3.a;
                                        if (!x11Var3.c) {
                                            this.h = (x11) x11Var3.f;
                                            iw6Var3 = new u3c("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = tff.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = ub4.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = tff.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = ub4.a(substring2);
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
                                                            int b2 = tff.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !x11Var3.d ? this.e.substring(x11Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = ub4.a;
                                                            mj6 mj6Var = (mj6) ((Map) this.d.c).get(ub4.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (mj6Var != null) {
                                                                str2 = mj6Var.h;
                                                                str3 = mj6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (x11) this.h.f;
                                                        u3cVar = new u3c("]");
                                                    } else {
                                                        u3cVar = z2 ? new ly5(str2, str3, (byte) 0) : new ly5(str2, str3, (byte) 1);
                                                        iw6 iw6Var5 = (iw6) u3cVar7.f;
                                                        while (iw6Var5 != null) {
                                                            iw6 iw6Var6 = (iw6) iw6Var5.f;
                                                            u3cVar.b(iw6Var5);
                                                            iw6Var5 = iw6Var6;
                                                        }
                                                        h((bl3) x11Var3.g);
                                                        iw6 iw6Var7 = (iw6) u3cVar.c;
                                                        iw6 iw6Var8 = (iw6) u3cVar.d;
                                                        if (iw6Var7 != iw6Var8) {
                                                            f(iw6Var7, iw6Var8);
                                                        }
                                                        u3cVar7.g();
                                                        x11 x11Var4 = (x11) this.h.f;
                                                        this.h = x11Var4;
                                                        if (!z2) {
                                                            while (x11Var4 != null) {
                                                                if (!x11Var4.a) {
                                                                    x11Var4.c = false;
                                                                }
                                                                x11Var4 = (x11) x11Var4.f;
                                                            }
                                                        }
                                                    }
                                                    iw6Var2 = u3cVar;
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
                                            iw6Var2 = u3cVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        cl3 cl3Var = (cl3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < cl3Var.c()) {
                                            this.f = i15;
                                            r9 = u3cVar3;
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
                                                int i20 = (i17 == 0 || g != cl3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != cl3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new y22(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            u3c u3cVar8 = new u3c(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            bl3 bl3Var = this.g;
                                            bl3 bl3Var2 = new bl3(u3cVar8, g, z3, z4, bl3Var);
                                            this.g = bl3Var2;
                                            bl3Var2.g = i22;
                                            bl3Var2.h = i22;
                                            if (bl3Var != null) {
                                                bl3Var.f = bl3Var2;
                                            }
                                            iw6Var2 = u3cVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        iw6Var2 = u3cVar3;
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
                                            iw6Var2 = new u3c(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        iw6Var2 = u3cVar3;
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
                                        u3cVar2 = new u3c(d3);
                                        iw6Var2 = u3cVar2;
                                    }
                                } while (!d.equals(d3));
                                mo2 mo2Var = new mo2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (uif.b(' ', replace, 0, length2) != length2) {
                                        replace = yw2.n(1, 1, replace);
                                    }
                                }
                                mo2Var.h = replace;
                                iw6Var3 = mo2Var;
                            }
                            iw6Var2 = null;
                        }
                        iw6Var2 = iw6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String n2 = yw2.n(1, 1, d4);
                            ly5Var = new ly5("mailto:".concat(n2), null, (byte) 1);
                            ly5Var.b(new u3c(n2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String n3 = yw2.n(1, 1, d5);
                                ly5Var = new ly5(n3, null, (byte) 1);
                                ly5Var.b(new u3c(n3));
                            } else {
                                iw6Var2 = null;
                                if (iw6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? mo2Var2 = new mo2(b);
                                        mo2Var2.h = d6;
                                        u3cVar2 = mo2Var2;
                                        iw6Var2 = u3cVar2;
                                    }
                                    iw6Var2 = null;
                                }
                            }
                        }
                        iw6Var2 = ly5Var;
                        if (iw6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        u3c u3cVar9 = new u3c("![");
                        x11 x11Var5 = this.h;
                        x11 x11Var6 = new x11(u3cVar9, i28, x11Var5, this.g, true);
                        if (x11Var5 != null) {
                            x11Var5.d = true;
                        }
                        this.h = x11Var6;
                        iw6Var2 = u3cVar9;
                        i2 = 0;
                    } else {
                        u3cVar = new u3c("!");
                        iw6Var2 = u3cVar;
                        i2 = 0;
                    }
                }
                if (iw6Var2 != null) {
                    iw6Var4 = iw6Var2;
                    if (iw6Var4 != null) {
                        h(null);
                        iw6 iw6Var9 = (iw6) iw6Var.c;
                        iw6 iw6Var10 = (iw6) iw6Var.d;
                        if (iw6Var9 == iw6Var10) {
                            return;
                        }
                        f(iw6Var9, iw6Var10);
                        return;
                    }
                    iw6Var.b(iw6Var4);
                    i4 = i2;
                    u3cVar3 = null;
                } else {
                    this.f++;
                    u3cVar3 = new u3c(String.valueOf(g));
                }
            }
            iw6Var4 = u3cVar3;
            if (iw6Var4 != null) {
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

    public final void h(bl3 bl3Var) {
        boolean z;
        iw6 iw6Var;
        HashMap hashMap = new HashMap();
        bl3 bl3Var2 = this.g;
        while (bl3Var2 != null) {
            bl3 bl3Var3 = bl3Var2.e;
            if (bl3Var3 == bl3Var) {
                break;
            } else {
                bl3Var2 = bl3Var3;
            }
        }
        while (bl3Var2 != null) {
            u3c u3cVar = bl3Var2.a;
            char c = bl3Var2.b;
            cl3 cl3Var = (cl3) this.c.get(Character.valueOf(c));
            if (!bl3Var2.d || cl3Var == null) {
                bl3Var2 = bl3Var2.f;
            } else {
                char e = cl3Var.e();
                bl3 bl3Var4 = bl3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    bl3Var4 = bl3Var4.e;
                    if (bl3Var4 == null || bl3Var4 == bl3Var || bl3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (bl3Var4.c && bl3Var4.b == e) {
                        i2 = cl3Var.d(bl3Var4, bl3Var2);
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
                    u3c u3cVar2 = bl3Var4.a;
                    bl3Var4.g -= i2;
                    bl3Var2.g -= i2;
                    u3cVar2.g = yw2.n(i2, 0, u3cVar2.g);
                    u3cVar.g = yw2.n(i2, 0, u3cVar.g);
                    bl3 bl3Var5 = bl3Var2.e;
                    while (bl3Var5 != null && bl3Var5 != bl3Var4) {
                        bl3 bl3Var6 = bl3Var5.e;
                        i(bl3Var5);
                        bl3Var5 = bl3Var6;
                    }
                    if (u3cVar2 != u3cVar && (iw6Var = (iw6) u3cVar2.f) != u3cVar) {
                        f(iw6Var, (iw6) u3cVar.e);
                    }
                    cl3Var.a(u3cVar2, u3cVar, i2);
                    if (bl3Var4.g == 0) {
                        bl3Var4.a.g();
                        i(bl3Var4);
                    }
                    if (bl3Var2.g == 0) {
                        bl3 bl3Var7 = bl3Var2.f;
                        u3cVar.g();
                        i(bl3Var2);
                        bl3Var2 = bl3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), bl3Var2.e);
                        if (!bl3Var2.c) {
                            i(bl3Var2);
                        }
                    }
                    bl3Var2 = bl3Var2.f;
                }
            }
        }
        while (true) {
            bl3 bl3Var8 = this.g;
            if (bl3Var8 == null || bl3Var8 == bl3Var) {
                return;
            } else {
                i(bl3Var8);
            }
        }
    }

    public final void i(bl3 bl3Var) {
        bl3 bl3Var2 = bl3Var.e;
        if (bl3Var2 != null) {
            bl3Var2.f = bl3Var.f;
        }
        bl3 bl3Var3 = bl3Var.f;
        if (bl3Var3 == null) {
            this.g = bl3Var2;
        } else {
            bl3Var3.e = bl3Var2;
        }
    }
}
