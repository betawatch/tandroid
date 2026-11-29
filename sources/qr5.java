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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qr5 implements or5 {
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
    public final do4 d;
    public String e;
    public int f;
    public xf3 g;
    public a01 h;

    public qr5(do4 do4Var) {
        ArrayList arrayList = (ArrayList) do4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new my((byte) 0), new my((byte) 1)), hashMap);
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
        this.d = do4Var;
    }

    public static void b(char c, yf3 yf3Var, HashMap hashMap) {
        if (((yf3) hashMap.put(Character.valueOf(c), yf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        ita itaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            yf3 yf3Var = (yf3) it.next();
            char e = yf3Var.e();
            char b = yf3Var.b();
            if (e == b) {
                yf3 yf3Var2 = (yf3) hashMap.get(Character.valueOf(e));
                if (yf3Var2 == null || yf3Var2.e() != yf3Var2.b()) {
                    b(e, yf3Var, hashMap);
                } else {
                    if (yf3Var2 instanceof ita) {
                        itaVar = (ita) yf3Var2;
                    } else {
                        ita itaVar2 = new ita(e);
                        itaVar2.f(yf3Var2);
                        itaVar = itaVar2;
                    }
                    itaVar.f(yf3Var);
                    hashMap.put(Character.valueOf(e), itaVar);
                }
            } else {
                b(e, yf3Var, hashMap);
                b(b, yf3Var, hashMap);
            }
        }
    }

    public static void e(rnb rnbVar, rnb rnbVar2, int i2) {
        if (rnbVar == null || rnbVar2 == null || rnbVar == rnbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(rnbVar.g);
        yk6 yk6Var = (yk6) rnbVar.f;
        yk6 yk6Var2 = (yk6) rnbVar2.f;
        while (yk6Var != yk6Var2) {
            sb.append(((rnb) yk6Var).g);
            yk6 yk6Var3 = (yk6) yk6Var.f;
            yk6Var.g();
            yk6Var = yk6Var3;
        }
        rnbVar.g = sb.toString();
    }

    public static void f(yk6 yk6Var, yk6 yk6Var2) {
        rnb rnbVar = null;
        rnb rnbVar2 = null;
        int i2 = 0;
        while (yk6Var != null) {
            if (yk6Var instanceof rnb) {
                rnbVar2 = (rnb) yk6Var;
                if (rnbVar == null) {
                    rnbVar = rnbVar2;
                }
                i2 = rnbVar2.g.length() + i2;
            } else {
                e(rnbVar, rnbVar2, i2);
                rnbVar = null;
                rnbVar2 = null;
                i2 = 0;
            }
            if (yk6Var == yk6Var2) {
                break;
            } else {
                yk6Var = (yk6) yk6Var.f;
            }
        }
        e(rnbVar, rnbVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [rnb] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [rnb] */
    /* JADX WARN: Type inference failed for: r2v55, types: [u34] */
    /* JADX WARN: Type inference failed for: r2v60, types: [rnb] */
    /* JADX WARN: Type inference failed for: r2v61, types: [yk6, yn5] */
    /* JADX WARN: Type inference failed for: r2v87, types: [yn5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [yn5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [fl2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [t02] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // or5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, yk6 yk6Var) {
        int i2;
        u34 u34Var;
        yk6 yk6Var2;
        ?? rnbVar;
        rnb rnbVar2;
        byte b;
        yn5 yn5Var;
        String d;
        yk6 yk6Var3;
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
        rnb rnbVar3 = null;
        this.g = null;
        this.h = null;
        yk6 yk6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (yk6Var4 instanceof rnb) {
                        rnb rnbVar4 = (rnb) yk6Var4;
                        if (rnbVar4.g.endsWith(" ")) {
                            String str4 = rnbVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                rnbVar4.g = ht2.n(end, 0, str4);
                            }
                            u34Var = end >= 2 ? new u34((byte) 1) : new u34((byte) 2);
                            yk6Var2 = u34Var;
                        }
                    }
                    i2 = 0;
                    u34Var = new u34((byte) 2);
                    yk6Var2 = u34Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            rnbVar2 = new rnb(xj5.a(d2));
                            yk6Var2 = rnbVar2;
                        }
                        yk6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case op7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    rnb rnbVar5 = new rnb("[");
                                    a01 a01Var = this.h;
                                    a01 a01Var2 = new a01(rnbVar5, i5, a01Var, this.g, false);
                                    if (a01Var != null) {
                                        a01Var.d = true;
                                    }
                                    this.h = a01Var2;
                                    yk6Var2 = rnbVar5;
                                    break;
                                case op7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        rnbVar = new u34((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                rnb rnbVar6 = new rnb(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                yk6Var2 = rnbVar6;
                                                break;
                                            }
                                        }
                                        rnbVar = new rnb("\\");
                                    }
                                    yk6Var2 = rnbVar;
                                    break;
                                case op7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    a01 a01Var3 = this.h;
                                    if (a01Var3 == null) {
                                        yk6Var3 = new rnb("]");
                                        break;
                                    } else {
                                        rnb rnbVar7 = (rnb) a01Var3.e;
                                        boolean z2 = a01Var3.a;
                                        if (!a01Var3.c) {
                                            this.h = (a01) a01Var3.f;
                                            yk6Var3 = new rnb("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = xve.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = z54.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = xve.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = z54.a(substring2);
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
                                                            int b2 = xve.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !a01Var3.d ? this.e.substring(a01Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = z54.a;
                                                            g86 g86Var = (g86) ((Map) this.d.c).get(z54.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (g86Var != null) {
                                                                str2 = g86Var.h;
                                                                str3 = g86Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (a01) this.h.f;
                                                        rnbVar = new rnb("]");
                                                    } else {
                                                        rnbVar = z2 ? new yn5(str2, str3, (byte) 0) : new yn5(str2, str3, (byte) 1);
                                                        yk6 yk6Var5 = (yk6) rnbVar7.f;
                                                        while (yk6Var5 != null) {
                                                            yk6 yk6Var6 = (yk6) yk6Var5.f;
                                                            rnbVar.b(yk6Var5);
                                                            yk6Var5 = yk6Var6;
                                                        }
                                                        h((xf3) a01Var3.g);
                                                        yk6 yk6Var7 = (yk6) rnbVar.c;
                                                        yk6 yk6Var8 = (yk6) rnbVar.d;
                                                        if (yk6Var7 != yk6Var8) {
                                                            f(yk6Var7, yk6Var8);
                                                        }
                                                        rnbVar7.g();
                                                        a01 a01Var4 = (a01) this.h.f;
                                                        this.h = a01Var4;
                                                        if (!z2) {
                                                            while (a01Var4 != null) {
                                                                if (!a01Var4.a) {
                                                                    a01Var4.c = false;
                                                                }
                                                                a01Var4 = (a01) a01Var4.f;
                                                            }
                                                        }
                                                    }
                                                    yk6Var2 = rnbVar;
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
                                            yk6Var2 = rnbVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        yf3 yf3Var = (yf3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < yf3Var.c()) {
                                            this.f = i15;
                                            r9 = rnbVar3;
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
                                                int i20 = (i17 == 0 || g != yf3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != yf3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new t02(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            rnb rnbVar8 = new rnb(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            xf3 xf3Var = this.g;
                                            xf3 xf3Var2 = new xf3(rnbVar8, g, z3, z4, xf3Var);
                                            this.g = xf3Var2;
                                            xf3Var2.g = i22;
                                            xf3Var2.h = i22;
                                            if (xf3Var != null) {
                                                xf3Var.f = xf3Var2;
                                            }
                                            yk6Var2 = rnbVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        yk6Var2 = rnbVar3;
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
                                            yk6Var2 = new rnb(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        yk6Var2 = rnbVar3;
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
                                        rnbVar2 = new rnb(d3);
                                        yk6Var2 = rnbVar2;
                                    }
                                } while (!d.equals(d3));
                                fl2 fl2Var = new fl2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (qye.b(' ', replace, 0, length2) != length2) {
                                        replace = ht2.n(1, 1, replace);
                                    }
                                }
                                fl2Var.h = replace;
                                yk6Var3 = fl2Var;
                            }
                            yk6Var2 = null;
                        }
                        yk6Var2 = yk6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String n2 = ht2.n(1, 1, d4);
                            yn5Var = new yn5("mailto:".concat(n2), null, (byte) 1);
                            yn5Var.b(new rnb(n2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String n3 = ht2.n(1, 1, d5);
                                yn5Var = new yn5(n3, null, (byte) 1);
                                yn5Var.b(new rnb(n3));
                            } else {
                                yk6Var2 = null;
                                if (yk6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? fl2Var2 = new fl2(b);
                                        fl2Var2.h = d6;
                                        rnbVar2 = fl2Var2;
                                        yk6Var2 = rnbVar2;
                                    }
                                    yk6Var2 = null;
                                }
                            }
                        }
                        yk6Var2 = yn5Var;
                        if (yk6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        rnb rnbVar9 = new rnb("![");
                        a01 a01Var5 = this.h;
                        a01 a01Var6 = new a01(rnbVar9, i28, a01Var5, this.g, true);
                        if (a01Var5 != null) {
                            a01Var5.d = true;
                        }
                        this.h = a01Var6;
                        yk6Var2 = rnbVar9;
                        i2 = 0;
                    } else {
                        rnbVar = new rnb("!");
                        yk6Var2 = rnbVar;
                        i2 = 0;
                    }
                }
                if (yk6Var2 != null) {
                    yk6Var4 = yk6Var2;
                    if (yk6Var4 != null) {
                        h(null);
                        yk6 yk6Var9 = (yk6) yk6Var.c;
                        yk6 yk6Var10 = (yk6) yk6Var.d;
                        if (yk6Var9 == yk6Var10) {
                            return;
                        }
                        f(yk6Var9, yk6Var10);
                        return;
                    }
                    yk6Var.b(yk6Var4);
                    i4 = i2;
                    rnbVar3 = null;
                } else {
                    this.f++;
                    rnbVar3 = new rnb(String.valueOf(g));
                }
            }
            yk6Var4 = rnbVar3;
            if (yk6Var4 != null) {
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

    public final void h(xf3 xf3Var) {
        boolean z;
        yk6 yk6Var;
        HashMap hashMap = new HashMap();
        xf3 xf3Var2 = this.g;
        while (xf3Var2 != null) {
            xf3 xf3Var3 = xf3Var2.e;
            if (xf3Var3 == xf3Var) {
                break;
            } else {
                xf3Var2 = xf3Var3;
            }
        }
        while (xf3Var2 != null) {
            rnb rnbVar = xf3Var2.a;
            char c = xf3Var2.b;
            yf3 yf3Var = (yf3) this.c.get(Character.valueOf(c));
            if (!xf3Var2.d || yf3Var == null) {
                xf3Var2 = xf3Var2.f;
            } else {
                char e = yf3Var.e();
                xf3 xf3Var4 = xf3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    xf3Var4 = xf3Var4.e;
                    if (xf3Var4 == null || xf3Var4 == xf3Var || xf3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (xf3Var4.c && xf3Var4.b == e) {
                        i2 = yf3Var.d(xf3Var4, xf3Var2);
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
                    rnb rnbVar2 = xf3Var4.a;
                    xf3Var4.g -= i2;
                    xf3Var2.g -= i2;
                    rnbVar2.g = ht2.n(i2, 0, rnbVar2.g);
                    rnbVar.g = ht2.n(i2, 0, rnbVar.g);
                    xf3 xf3Var5 = xf3Var2.e;
                    while (xf3Var5 != null && xf3Var5 != xf3Var4) {
                        xf3 xf3Var6 = xf3Var5.e;
                        i(xf3Var5);
                        xf3Var5 = xf3Var6;
                    }
                    if (rnbVar2 != rnbVar && (yk6Var = (yk6) rnbVar2.f) != rnbVar) {
                        f(yk6Var, (yk6) rnbVar.e);
                    }
                    yf3Var.a(rnbVar2, rnbVar, i2);
                    if (xf3Var4.g == 0) {
                        xf3Var4.a.g();
                        i(xf3Var4);
                    }
                    if (xf3Var2.g == 0) {
                        xf3 xf3Var7 = xf3Var2.f;
                        rnbVar.g();
                        i(xf3Var2);
                        xf3Var2 = xf3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), xf3Var2.e);
                        if (!xf3Var2.c) {
                            i(xf3Var2);
                        }
                    }
                    xf3Var2 = xf3Var2.f;
                }
            }
        }
        while (true) {
            xf3 xf3Var8 = this.g;
            if (xf3Var8 == null || xf3Var8 == xf3Var) {
                return;
            } else {
                i(xf3Var8);
            }
        }
    }

    public final void i(xf3 xf3Var) {
        xf3 xf3Var2 = xf3Var.e;
        if (xf3Var2 != null) {
            xf3Var2.f = xf3Var.f;
        }
        xf3 xf3Var3 = xf3Var.f;
        if (xf3Var3 == null) {
            this.g = xf3Var2;
        } else {
            xf3Var3.e = xf3Var2;
        }
    }
}
