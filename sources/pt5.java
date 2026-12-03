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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pt5 implements nt5 {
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
    public final tp4 d;
    public String e;
    public int f;
    public ng3 g;
    public yz0 h;

    public pt5(tp4 tp4Var) {
        ArrayList arrayList = (ArrayList) tp4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new xx((byte) 0), new xx((byte) 1)), hashMap);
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
        this.d = tp4Var;
    }

    public static void b(char c, og3 og3Var, HashMap hashMap) {
        if (((og3) hashMap.put(Character.valueOf(c), og3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        fwa fwaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            og3 og3Var = (og3) it.next();
            char e = og3Var.e();
            char b = og3Var.b();
            if (e == b) {
                og3 og3Var2 = (og3) hashMap.get(Character.valueOf(e));
                if (og3Var2 == null || og3Var2.e() != og3Var2.b()) {
                    b(e, og3Var, hashMap);
                } else {
                    if (og3Var2 instanceof fwa) {
                        fwaVar = (fwa) og3Var2;
                    } else {
                        fwa fwaVar2 = new fwa(e);
                        fwaVar2.f(og3Var2);
                        fwaVar = fwaVar2;
                    }
                    fwaVar.f(og3Var);
                    hashMap.put(Character.valueOf(e), fwaVar);
                }
            } else {
                b(e, og3Var, hashMap);
                b(b, og3Var, hashMap);
            }
        }
    }

    public static void e(oqb oqbVar, oqb oqbVar2, int i2) {
        if (oqbVar == null || oqbVar2 == null || oqbVar == oqbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(oqbVar.g);
        ym6 ym6Var = (ym6) oqbVar.f;
        ym6 ym6Var2 = (ym6) oqbVar2.f;
        while (ym6Var != ym6Var2) {
            sb.append(((oqb) ym6Var).g);
            ym6 ym6Var3 = (ym6) ym6Var.f;
            ym6Var.g();
            ym6Var = ym6Var3;
        }
        oqbVar.g = sb.toString();
    }

    public static void f(ym6 ym6Var, ym6 ym6Var2) {
        oqb oqbVar = null;
        oqb oqbVar2 = null;
        int i2 = 0;
        while (ym6Var != null) {
            if (ym6Var instanceof oqb) {
                oqbVar2 = (oqb) ym6Var;
                if (oqbVar == null) {
                    oqbVar = oqbVar2;
                }
                i2 = oqbVar2.g.length() + i2;
            } else {
                e(oqbVar, oqbVar2, i2);
                oqbVar = null;
                oqbVar2 = null;
                i2 = 0;
            }
            if (ym6Var == ym6Var2) {
                break;
            } else {
                ym6Var = (ym6) ym6Var.f;
            }
        }
        e(oqbVar, oqbVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [oqb] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [oqb] */
    /* JADX WARN: Type inference failed for: r2v55, types: [s44] */
    /* JADX WARN: Type inference failed for: r2v60, types: [oqb] */
    /* JADX WARN: Type inference failed for: r2v61, types: [ym6, yp5] */
    /* JADX WARN: Type inference failed for: r2v87, types: [yp5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [yp5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [nl2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [v02] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // nt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, ym6 ym6Var) {
        int i2;
        s44 s44Var;
        ym6 ym6Var2;
        ?? oqbVar;
        oqb oqbVar2;
        byte b;
        yp5 yp5Var;
        String d;
        ym6 ym6Var3;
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
        oqb oqbVar3 = null;
        this.g = null;
        this.h = null;
        ym6 ym6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (ym6Var4 instanceof oqb) {
                        oqb oqbVar4 = (oqb) ym6Var4;
                        if (oqbVar4.g.endsWith(" ")) {
                            String str4 = oqbVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                oqbVar4.g = wt2.n(end, 0, str4);
                            }
                            s44Var = end >= 2 ? new s44((byte) 1) : new s44((byte) 2);
                            ym6Var2 = s44Var;
                        }
                    }
                    i2 = 0;
                    s44Var = new s44((byte) 2);
                    ym6Var2 = s44Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            oqbVar2 = new oqb(yl5.a(d2));
                            ym6Var2 = oqbVar2;
                        }
                        ym6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case es7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    oqb oqbVar5 = new oqb("[");
                                    yz0 yz0Var = this.h;
                                    yz0 yz0Var2 = new yz0(oqbVar5, i5, yz0Var, this.g, false);
                                    if (yz0Var != null) {
                                        yz0Var.d = true;
                                    }
                                    this.h = yz0Var2;
                                    ym6Var2 = oqbVar5;
                                    break;
                                case es7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        oqbVar = new s44((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                oqb oqbVar6 = new oqb(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                ym6Var2 = oqbVar6;
                                                break;
                                            }
                                        }
                                        oqbVar = new oqb("\\");
                                    }
                                    ym6Var2 = oqbVar;
                                    break;
                                case es7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    yz0 yz0Var3 = this.h;
                                    if (yz0Var3 == null) {
                                        ym6Var3 = new oqb("]");
                                        break;
                                    } else {
                                        oqb oqbVar7 = (oqb) yz0Var3.e;
                                        boolean z2 = yz0Var3.a;
                                        if (!yz0Var3.c) {
                                            this.h = (yz0) yz0Var3.f;
                                            ym6Var3 = new oqb("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = hze.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = w64.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = hze.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = w64.a(substring2);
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
                                                            int b2 = hze.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !yz0Var3.d ? this.e.substring(yz0Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = w64.a;
                                                            ga6 ga6Var = (ga6) ((Map) this.d.c).get(w64.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (ga6Var != null) {
                                                                str2 = ga6Var.h;
                                                                str3 = ga6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (yz0) this.h.f;
                                                        oqbVar = new oqb("]");
                                                    } else {
                                                        oqbVar = z2 ? new yp5(str2, str3, (byte) 0) : new yp5(str2, str3, (byte) 1);
                                                        ym6 ym6Var5 = (ym6) oqbVar7.f;
                                                        while (ym6Var5 != null) {
                                                            ym6 ym6Var6 = (ym6) ym6Var5.f;
                                                            oqbVar.b(ym6Var5);
                                                            ym6Var5 = ym6Var6;
                                                        }
                                                        h((ng3) yz0Var3.g);
                                                        ym6 ym6Var7 = (ym6) oqbVar.c;
                                                        ym6 ym6Var8 = (ym6) oqbVar.d;
                                                        if (ym6Var7 != ym6Var8) {
                                                            f(ym6Var7, ym6Var8);
                                                        }
                                                        oqbVar7.g();
                                                        yz0 yz0Var4 = (yz0) this.h.f;
                                                        this.h = yz0Var4;
                                                        if (!z2) {
                                                            while (yz0Var4 != null) {
                                                                if (!yz0Var4.a) {
                                                                    yz0Var4.c = false;
                                                                }
                                                                yz0Var4 = (yz0) yz0Var4.f;
                                                            }
                                                        }
                                                    }
                                                    ym6Var2 = oqbVar;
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
                                            ym6Var2 = oqbVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        og3 og3Var = (og3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < og3Var.c()) {
                                            this.f = i15;
                                            r9 = oqbVar3;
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
                                                int i20 = (i17 == 0 || g != og3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != og3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new v02(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            oqb oqbVar8 = new oqb(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            ng3 ng3Var = this.g;
                                            ng3 ng3Var2 = new ng3(oqbVar8, g, z3, z4, ng3Var);
                                            this.g = ng3Var2;
                                            ng3Var2.g = i22;
                                            ng3Var2.h = i22;
                                            if (ng3Var != null) {
                                                ng3Var.f = ng3Var2;
                                            }
                                            ym6Var2 = oqbVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        ym6Var2 = oqbVar3;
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
                                            ym6Var2 = new oqb(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        ym6Var2 = oqbVar3;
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
                                        oqbVar2 = new oqb(d3);
                                        ym6Var2 = oqbVar2;
                                    }
                                } while (!d.equals(d3));
                                nl2 nl2Var = new nl2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (a2f.b(' ', replace, 0, length2) != length2) {
                                        replace = wt2.n(1, 1, replace);
                                    }
                                }
                                nl2Var.h = replace;
                                ym6Var3 = nl2Var;
                            }
                            ym6Var2 = null;
                        }
                        ym6Var2 = ym6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String n2 = wt2.n(1, 1, d4);
                            yp5Var = new yp5("mailto:".concat(n2), null, (byte) 1);
                            yp5Var.b(new oqb(n2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String n3 = wt2.n(1, 1, d5);
                                yp5Var = new yp5(n3, null, (byte) 1);
                                yp5Var.b(new oqb(n3));
                            } else {
                                ym6Var2 = null;
                                if (ym6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? nl2Var2 = new nl2(b);
                                        nl2Var2.h = d6;
                                        oqbVar2 = nl2Var2;
                                        ym6Var2 = oqbVar2;
                                    }
                                    ym6Var2 = null;
                                }
                            }
                        }
                        ym6Var2 = yp5Var;
                        if (ym6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        oqb oqbVar9 = new oqb("![");
                        yz0 yz0Var5 = this.h;
                        yz0 yz0Var6 = new yz0(oqbVar9, i28, yz0Var5, this.g, true);
                        if (yz0Var5 != null) {
                            yz0Var5.d = true;
                        }
                        this.h = yz0Var6;
                        ym6Var2 = oqbVar9;
                        i2 = 0;
                    } else {
                        oqbVar = new oqb("!");
                        ym6Var2 = oqbVar;
                        i2 = 0;
                    }
                }
                if (ym6Var2 != null) {
                    ym6Var4 = ym6Var2;
                    if (ym6Var4 != null) {
                        h(null);
                        ym6 ym6Var9 = (ym6) ym6Var.c;
                        ym6 ym6Var10 = (ym6) ym6Var.d;
                        if (ym6Var9 == ym6Var10) {
                            return;
                        }
                        f(ym6Var9, ym6Var10);
                        return;
                    }
                    ym6Var.b(ym6Var4);
                    i4 = i2;
                    oqbVar3 = null;
                } else {
                    this.f++;
                    oqbVar3 = new oqb(String.valueOf(g));
                }
            }
            ym6Var4 = oqbVar3;
            if (ym6Var4 != null) {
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

    public final void h(ng3 ng3Var) {
        boolean z;
        ym6 ym6Var;
        HashMap hashMap = new HashMap();
        ng3 ng3Var2 = this.g;
        while (ng3Var2 != null) {
            ng3 ng3Var3 = ng3Var2.e;
            if (ng3Var3 == ng3Var) {
                break;
            } else {
                ng3Var2 = ng3Var3;
            }
        }
        while (ng3Var2 != null) {
            oqb oqbVar = ng3Var2.a;
            char c = ng3Var2.b;
            og3 og3Var = (og3) this.c.get(Character.valueOf(c));
            if (!ng3Var2.d || og3Var == null) {
                ng3Var2 = ng3Var2.f;
            } else {
                char e = og3Var.e();
                ng3 ng3Var4 = ng3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    ng3Var4 = ng3Var4.e;
                    if (ng3Var4 == null || ng3Var4 == ng3Var || ng3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (ng3Var4.c && ng3Var4.b == e) {
                        i2 = og3Var.d(ng3Var4, ng3Var2);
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
                    oqb oqbVar2 = ng3Var4.a;
                    ng3Var4.g -= i2;
                    ng3Var2.g -= i2;
                    oqbVar2.g = wt2.n(i2, 0, oqbVar2.g);
                    oqbVar.g = wt2.n(i2, 0, oqbVar.g);
                    ng3 ng3Var5 = ng3Var2.e;
                    while (ng3Var5 != null && ng3Var5 != ng3Var4) {
                        ng3 ng3Var6 = ng3Var5.e;
                        i(ng3Var5);
                        ng3Var5 = ng3Var6;
                    }
                    if (oqbVar2 != oqbVar && (ym6Var = (ym6) oqbVar2.f) != oqbVar) {
                        f(ym6Var, (ym6) oqbVar.e);
                    }
                    og3Var.a(oqbVar2, oqbVar, i2);
                    if (ng3Var4.g == 0) {
                        ng3Var4.a.g();
                        i(ng3Var4);
                    }
                    if (ng3Var2.g == 0) {
                        ng3 ng3Var7 = ng3Var2.f;
                        oqbVar.g();
                        i(ng3Var2);
                        ng3Var2 = ng3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), ng3Var2.e);
                        if (!ng3Var2.c) {
                            i(ng3Var2);
                        }
                    }
                    ng3Var2 = ng3Var2.f;
                }
            }
        }
        while (true) {
            ng3 ng3Var8 = this.g;
            if (ng3Var8 == null || ng3Var8 == ng3Var) {
                return;
            } else {
                i(ng3Var8);
            }
        }
    }

    public final void i(ng3 ng3Var) {
        ng3 ng3Var2 = ng3Var.e;
        if (ng3Var2 != null) {
            ng3Var2.f = ng3Var.f;
        }
        ng3 ng3Var3 = ng3Var.f;
        if (ng3Var3 == null) {
            this.g = ng3Var2;
        } else {
            ng3Var3.e = ng3Var2;
        }
    }
}
