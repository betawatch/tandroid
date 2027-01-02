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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fr5 implements dr5 {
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
    public final cu3 d;
    public String e;
    public int f;
    public ff3 g;
    public c01 h;

    public fr5(cu3 cu3Var) {
        ArrayList arrayList = (ArrayList) cu3Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new sy((byte) 0), new sy((byte) 1)), hashMap);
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
        this.d = cu3Var;
    }

    public static void b(char c, gf3 gf3Var, HashMap hashMap) {
        if (((gf3) hashMap.put(Character.valueOf(c), gf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        woa woaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gf3 gf3Var = (gf3) it.next();
            char e = gf3Var.e();
            char b = gf3Var.b();
            if (e == b) {
                gf3 gf3Var2 = (gf3) hashMap.get(Character.valueOf(e));
                if (gf3Var2 == null || gf3Var2.e() != gf3Var2.b()) {
                    b(e, gf3Var, hashMap);
                } else {
                    if (gf3Var2 instanceof woa) {
                        woaVar = (woa) gf3Var2;
                    } else {
                        woa woaVar2 = new woa(e);
                        woaVar2.f(gf3Var2);
                        woaVar = woaVar2;
                    }
                    woaVar.f(gf3Var);
                    hashMap.put(Character.valueOf(e), woaVar);
                }
            } else {
                b(e, gf3Var, hashMap);
                b(b, gf3Var, hashMap);
            }
        }
    }

    public static void e(ure ureVar, ure ureVar2, int i2) {
        if (ureVar == null || ureVar2 == null || ureVar == ureVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(ureVar.g);
        wk6 wk6Var = (wk6) ureVar.f;
        wk6 wk6Var2 = (wk6) ureVar2.f;
        while (wk6Var != wk6Var2) {
            sb.append(((ure) wk6Var).g);
            wk6 wk6Var3 = (wk6) wk6Var.f;
            wk6Var.g();
            wk6Var = wk6Var3;
        }
        ureVar.g = sb.toString();
    }

    public static void f(wk6 wk6Var, wk6 wk6Var2) {
        ure ureVar = null;
        ure ureVar2 = null;
        int i2 = 0;
        while (wk6Var != null) {
            if (wk6Var instanceof ure) {
                ureVar2 = (ure) wk6Var;
                if (ureVar == null) {
                    ureVar = ureVar2;
                }
                i2 = ureVar2.g.length() + i2;
            } else {
                e(ureVar, ureVar2, i2);
                ureVar = null;
                ureVar2 = null;
                i2 = 0;
            }
            if (wk6Var == wk6Var2) {
                break;
            } else {
                wk6Var = (wk6) wk6Var.f;
            }
        }
        e(ureVar, ureVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [ure] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [ure] */
    /* JADX WARN: Type inference failed for: r2v55, types: [e24] */
    /* JADX WARN: Type inference failed for: r2v60, types: [ure] */
    /* JADX WARN: Type inference failed for: r2v61, types: [on5, wk6] */
    /* JADX WARN: Type inference failed for: r2v87, types: [on5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [on5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [jj2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [iz1] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // dr5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, wk6 wk6Var) {
        int i2;
        e24 e24Var;
        wk6 wk6Var2;
        ?? ureVar;
        ure ureVar2;
        byte b;
        on5 on5Var;
        String d;
        wk6 wk6Var3;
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
        ure ureVar3 = null;
        this.g = null;
        this.h = null;
        wk6 wk6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (wk6Var4 instanceof ure) {
                        ure ureVar4 = (ure) wk6Var4;
                        if (ureVar4.g.endsWith(" ")) {
                            String str4 = ureVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                ureVar4.g = sr2.n(end, 0, str4);
                            }
                            e24Var = end >= 2 ? new e24((byte) 1) : new e24((byte) 2);
                            wk6Var2 = e24Var;
                        }
                    }
                    i2 = 0;
                    e24Var = new e24((byte) 2);
                    wk6Var2 = e24Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            ureVar2 = new ure(qj5.a(d2));
                            wk6Var2 = ureVar2;
                        }
                        wk6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case jq7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    ure ureVar5 = new ure("[");
                                    c01 c01Var = this.h;
                                    c01 c01Var2 = new c01(ureVar5, i5, c01Var, this.g, false);
                                    if (c01Var != null) {
                                        c01Var.c = true;
                                    }
                                    this.h = c01Var2;
                                    wk6Var2 = ureVar5;
                                    break;
                                case jq7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        ureVar = new e24((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                ure ureVar6 = new ure(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                wk6Var2 = ureVar6;
                                                break;
                                            }
                                        }
                                        ureVar = new ure("\\");
                                    }
                                    wk6Var2 = ureVar;
                                    break;
                                case jq7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    c01 c01Var3 = this.h;
                                    if (c01Var3 == null) {
                                        wk6Var3 = new ure("]");
                                        break;
                                    } else {
                                        ure ureVar7 = (ure) c01Var3.e;
                                        boolean z2 = c01Var3.a;
                                        if (!c01Var3.b) {
                                            this.h = (c01) c01Var3.f;
                                            wk6Var3 = new ure("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = v2i.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = j44.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = v2i.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = j44.a(substring2);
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
                                                            int b2 = v2i.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !c01Var3.c ? this.e.substring(c01Var3.d, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = j44.a;
                                                            q76 q76Var = (q76) ((Map) this.d.c).get(j44.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (q76Var != null) {
                                                                str2 = q76Var.h;
                                                                str3 = q76Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (c01) this.h.f;
                                                        ureVar = new ure("]");
                                                    } else {
                                                        ureVar = z2 ? new on5(str2, str3, (byte) 0) : new on5(str2, str3, (byte) 1);
                                                        wk6 wk6Var5 = (wk6) ureVar7.f;
                                                        while (wk6Var5 != null) {
                                                            wk6 wk6Var6 = (wk6) wk6Var5.f;
                                                            ureVar.b(wk6Var5);
                                                            wk6Var5 = wk6Var6;
                                                        }
                                                        h((ff3) c01Var3.g);
                                                        wk6 wk6Var7 = (wk6) ureVar.c;
                                                        wk6 wk6Var8 = (wk6) ureVar.d;
                                                        if (wk6Var7 != wk6Var8) {
                                                            f(wk6Var7, wk6Var8);
                                                        }
                                                        ureVar7.g();
                                                        c01 c01Var4 = (c01) this.h.f;
                                                        this.h = c01Var4;
                                                        if (!z2) {
                                                            while (c01Var4 != null) {
                                                                if (!c01Var4.a) {
                                                                    c01Var4.b = false;
                                                                }
                                                                c01Var4 = (c01) c01Var4.f;
                                                            }
                                                        }
                                                    }
                                                    wk6Var2 = ureVar;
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
                                            wk6Var2 = ureVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        gf3 gf3Var = (gf3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < gf3Var.c()) {
                                            this.f = i15;
                                            r9 = ureVar3;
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
                                                int i20 = (i17 == 0 || g != gf3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != gf3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new iz1(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            ure ureVar8 = new ure(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            ff3 ff3Var = this.g;
                                            ff3 ff3Var2 = new ff3(ureVar8, g, z3, z4, ff3Var);
                                            this.g = ff3Var2;
                                            ff3Var2.g = i22;
                                            ff3Var2.h = i22;
                                            if (ff3Var != null) {
                                                ff3Var.f = ff3Var2;
                                            }
                                            wk6Var2 = ureVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        wk6Var2 = ureVar3;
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
                                            wk6Var2 = new ure(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        wk6Var2 = ureVar3;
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
                                        ureVar2 = new ure(d3);
                                        wk6Var2 = ureVar2;
                                    }
                                } while (!d.equals(d3));
                                jj2 jj2Var = new jj2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (l6i.b(' ', replace, 0, length2) != length2) {
                                        replace = sr2.n(1, 1, replace);
                                    }
                                }
                                jj2Var.h = replace;
                                wk6Var3 = jj2Var;
                            }
                            wk6Var2 = null;
                        }
                        wk6Var2 = wk6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String n2 = sr2.n(1, 1, d4);
                            on5Var = new on5("mailto:".concat(n2), null, (byte) 1);
                            on5Var.b(new ure(n2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String n3 = sr2.n(1, 1, d5);
                                on5Var = new on5(n3, null, (byte) 1);
                                on5Var.b(new ure(n3));
                            } else {
                                wk6Var2 = null;
                                if (wk6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? jj2Var2 = new jj2(b);
                                        jj2Var2.h = d6;
                                        ureVar2 = jj2Var2;
                                        wk6Var2 = ureVar2;
                                    }
                                    wk6Var2 = null;
                                }
                            }
                        }
                        wk6Var2 = on5Var;
                        if (wk6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        ure ureVar9 = new ure("![");
                        c01 c01Var5 = this.h;
                        c01 c01Var6 = new c01(ureVar9, i28, c01Var5, this.g, true);
                        if (c01Var5 != null) {
                            c01Var5.c = true;
                        }
                        this.h = c01Var6;
                        wk6Var2 = ureVar9;
                        i2 = 0;
                    } else {
                        ureVar = new ure("!");
                        wk6Var2 = ureVar;
                        i2 = 0;
                    }
                }
                if (wk6Var2 != null) {
                    wk6Var4 = wk6Var2;
                    if (wk6Var4 != null) {
                        h(null);
                        wk6 wk6Var9 = (wk6) wk6Var.c;
                        wk6 wk6Var10 = (wk6) wk6Var.d;
                        if (wk6Var9 == wk6Var10) {
                            return;
                        }
                        f(wk6Var9, wk6Var10);
                        return;
                    }
                    wk6Var.b(wk6Var4);
                    i4 = i2;
                    ureVar3 = null;
                } else {
                    this.f++;
                    ureVar3 = new ure(String.valueOf(g));
                }
            }
            wk6Var4 = ureVar3;
            if (wk6Var4 != null) {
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

    public final void h(ff3 ff3Var) {
        boolean z;
        wk6 wk6Var;
        HashMap hashMap = new HashMap();
        ff3 ff3Var2 = this.g;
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
            gf3 gf3Var = (gf3) this.c.get(Character.valueOf(c));
            if (!ff3Var2.d || gf3Var == null) {
                ff3Var2 = ff3Var2.f;
            } else {
                char e = gf3Var.e();
                ff3 ff3Var4 = ff3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    ff3Var4 = ff3Var4.e;
                    if (ff3Var4 == null || ff3Var4 == ff3Var || ff3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (ff3Var4.c && ff3Var4.b == e) {
                        i2 = gf3Var.d(ff3Var4, ff3Var2);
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
                    ure ureVar2 = ff3Var4.a;
                    ff3Var4.g -= i2;
                    ff3Var2.g -= i2;
                    ureVar2.g = sr2.n(i2, 0, ureVar2.g);
                    ureVar.g = sr2.n(i2, 0, ureVar.g);
                    ff3 ff3Var5 = ff3Var2.e;
                    while (ff3Var5 != null && ff3Var5 != ff3Var4) {
                        ff3 ff3Var6 = ff3Var5.e;
                        i(ff3Var5);
                        ff3Var5 = ff3Var6;
                    }
                    if (ureVar2 != ureVar && (wk6Var = (wk6) ureVar2.f) != ureVar) {
                        f(wk6Var, (wk6) ureVar.e);
                    }
                    gf3Var.a(ureVar2, ureVar, i2);
                    if (ff3Var4.g == 0) {
                        ff3Var4.a.g();
                        i(ff3Var4);
                    }
                    if (ff3Var2.g == 0) {
                        ff3 ff3Var7 = ff3Var2.f;
                        ureVar.g();
                        i(ff3Var2);
                        ff3Var2 = ff3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), ff3Var2.e);
                        if (!ff3Var2.c) {
                            i(ff3Var2);
                        }
                    }
                    ff3Var2 = ff3Var2.f;
                }
            }
        }
        while (true) {
            ff3 ff3Var8 = this.g;
            if (ff3Var8 == null || ff3Var8 == ff3Var) {
                return;
            } else {
                i(ff3Var8);
            }
        }
    }

    public final void i(ff3 ff3Var) {
        ff3 ff3Var2 = ff3Var.e;
        if (ff3Var2 != null) {
            ff3Var2.f = ff3Var.f;
        }
        ff3 ff3Var3 = ff3Var.f;
        if (ff3Var3 == null) {
            this.g = ff3Var2;
        } else {
            ff3Var3.e = ff3Var2;
        }
    }
}
