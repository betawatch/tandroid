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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class rw5 implements pw5 {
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
    public final xq4 d;
    public String e;
    public int f;
    public gh3 g;
    public g01 h;

    public rw5(xq4 xq4Var) {
        ArrayList arrayList = (ArrayList) xq4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new jy((byte) 0), new jy((byte) 1)), hashMap);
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
        this.d = xq4Var;
    }

    public static void b(char c, hh3 hh3Var, HashMap hashMap) {
        if (((hh3) hashMap.put(Character.valueOf(c), hh3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        d2b d2bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hh3 hh3Var = (hh3) it.next();
            char e = hh3Var.e();
            char b = hh3Var.b();
            if (e == b) {
                hh3 hh3Var2 = (hh3) hashMap.get(Character.valueOf(e));
                if (hh3Var2 == null || hh3Var2.e() != hh3Var2.b()) {
                    b(e, hh3Var, hashMap);
                } else {
                    if (hh3Var2 instanceof d2b) {
                        d2bVar = (d2b) hh3Var2;
                    } else {
                        d2b d2bVar2 = new d2b(e);
                        d2bVar2.f(hh3Var2);
                        d2bVar = d2bVar2;
                    }
                    d2bVar.f(hh3Var);
                    hashMap.put(Character.valueOf(e), d2bVar);
                }
            } else {
                b(e, hh3Var, hashMap);
                b(b, hh3Var, hashMap);
            }
        }
    }

    public static void e(exb exbVar, exb exbVar2, int i2) {
        if (exbVar == null || exbVar2 == null || exbVar == exbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(exbVar.g);
        jq6 jq6Var = (jq6) exbVar.f;
        jq6 jq6Var2 = (jq6) exbVar2.f;
        while (jq6Var != jq6Var2) {
            sb.append(((exb) jq6Var).g);
            jq6 jq6Var3 = (jq6) jq6Var.f;
            jq6Var.g();
            jq6Var = jq6Var3;
        }
        exbVar.g = sb.toString();
    }

    public static void f(jq6 jq6Var, jq6 jq6Var2) {
        exb exbVar = null;
        exb exbVar2 = null;
        int i2 = 0;
        while (jq6Var != null) {
            if (jq6Var instanceof exb) {
                exbVar2 = (exb) jq6Var;
                if (exbVar == null) {
                    exbVar = exbVar2;
                }
                i2 = exbVar2.g.length() + i2;
            } else {
                e(exbVar, exbVar2, i2);
                exbVar = null;
                exbVar2 = null;
                i2 = 0;
            }
            if (jq6Var == jq6Var2) {
                break;
            } else {
                jq6Var = (jq6) jq6Var.f;
            }
        }
        e(exbVar, exbVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [exb] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [exb] */
    /* JADX WARN: Type inference failed for: r2v55, types: [o54] */
    /* JADX WARN: Type inference failed for: r2v60, types: [exb] */
    /* JADX WARN: Type inference failed for: r2v61, types: [bt5, jq6] */
    /* JADX WARN: Type inference failed for: r2v87, types: [bt5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [bt5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [im2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [u02] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // pw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, jq6 jq6Var) {
        int i2;
        o54 o54Var;
        jq6 jq6Var2;
        ?? exbVar;
        exb exbVar2;
        byte b;
        bt5 bt5Var;
        String d;
        jq6 jq6Var3;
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
        exb exbVar3 = null;
        this.g = null;
        this.h = null;
        jq6 jq6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (jq6Var4 instanceof exb) {
                        exb exbVar4 = (exb) jq6Var4;
                        if (exbVar4.g.endsWith(" ")) {
                            String str4 = exbVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                exbVar4.g = xu2.l(end, 0, str4);
                            }
                            o54Var = end >= 2 ? new o54((byte) 1) : new o54((byte) 2);
                            jq6Var2 = o54Var;
                        }
                    }
                    i2 = 0;
                    o54Var = new o54((byte) 2);
                    jq6Var2 = o54Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            exbVar2 = new exb(ap5.a(d2));
                            jq6Var2 = exbVar2;
                        }
                        jq6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case xw7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    exb exbVar5 = new exb("[");
                                    g01 g01Var = this.h;
                                    g01 g01Var2 = new g01(exbVar5, i5, g01Var, this.g, false);
                                    if (g01Var != null) {
                                        g01Var.d = true;
                                    }
                                    this.h = g01Var2;
                                    jq6Var2 = exbVar5;
                                    break;
                                case xw7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        exbVar = new o54((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                exb exbVar6 = new exb(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                jq6Var2 = exbVar6;
                                                break;
                                            }
                                        }
                                        exbVar = new exb("\\");
                                    }
                                    jq6Var2 = exbVar;
                                    break;
                                case xw7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    g01 g01Var3 = this.h;
                                    if (g01Var3 == null) {
                                        jq6Var3 = new exb("]");
                                        break;
                                    } else {
                                        exb exbVar7 = (exb) g01Var3.e;
                                        boolean z2 = g01Var3.a;
                                        if (!g01Var3.c) {
                                            this.h = (g01) g01Var3.f;
                                            jq6Var3 = new exb("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = b7f.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = r74.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = b7f.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = r74.a(substring2);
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
                                                            int b2 = b7f.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !g01Var3.d ? this.e.substring(g01Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = r74.a;
                                                            nd6 nd6Var = (nd6) ((Map) this.d.c).get(r74.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (nd6Var != null) {
                                                                str2 = nd6Var.h;
                                                                str3 = nd6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (g01) this.h.f;
                                                        exbVar = new exb("]");
                                                    } else {
                                                        exbVar = z2 ? new bt5(str2, str3, (byte) 0) : new bt5(str2, str3, (byte) 1);
                                                        jq6 jq6Var5 = (jq6) exbVar7.f;
                                                        while (jq6Var5 != null) {
                                                            jq6 jq6Var6 = (jq6) jq6Var5.f;
                                                            exbVar.b(jq6Var5);
                                                            jq6Var5 = jq6Var6;
                                                        }
                                                        h((gh3) g01Var3.g);
                                                        jq6 jq6Var7 = (jq6) exbVar.c;
                                                        jq6 jq6Var8 = (jq6) exbVar.d;
                                                        if (jq6Var7 != jq6Var8) {
                                                            f(jq6Var7, jq6Var8);
                                                        }
                                                        exbVar7.g();
                                                        g01 g01Var4 = (g01) this.h.f;
                                                        this.h = g01Var4;
                                                        if (!z2) {
                                                            while (g01Var4 != null) {
                                                                if (!g01Var4.a) {
                                                                    g01Var4.c = false;
                                                                }
                                                                g01Var4 = (g01) g01Var4.f;
                                                            }
                                                        }
                                                    }
                                                    jq6Var2 = exbVar;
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
                                            jq6Var2 = exbVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        hh3 hh3Var = (hh3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < hh3Var.c()) {
                                            this.f = i15;
                                            r9 = exbVar3;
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
                                                int i20 = (i17 == 0 || g != hh3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != hh3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new u02(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            exb exbVar8 = new exb(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            gh3 gh3Var = this.g;
                                            gh3 gh3Var2 = new gh3(exbVar8, g, z3, z4, gh3Var);
                                            this.g = gh3Var2;
                                            gh3Var2.g = i22;
                                            gh3Var2.h = i22;
                                            if (gh3Var != null) {
                                                gh3Var.f = gh3Var2;
                                            }
                                            jq6Var2 = exbVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        jq6Var2 = exbVar3;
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
                                            jq6Var2 = new exb(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        jq6Var2 = exbVar3;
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
                                        exbVar2 = new exb(d3);
                                        jq6Var2 = exbVar2;
                                    }
                                } while (!d.equals(d3));
                                im2 im2Var = new im2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (z9f.b(' ', replace, 0, length2) != length2) {
                                        replace = xu2.l(1, 1, replace);
                                    }
                                }
                                im2Var.h = replace;
                                jq6Var3 = im2Var;
                            }
                            jq6Var2 = null;
                        }
                        jq6Var2 = jq6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String l2 = xu2.l(1, 1, d4);
                            bt5Var = new bt5("mailto:".concat(l2), null, (byte) 1);
                            bt5Var.b(new exb(l2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String l3 = xu2.l(1, 1, d5);
                                bt5Var = new bt5(l3, null, (byte) 1);
                                bt5Var.b(new exb(l3));
                            } else {
                                jq6Var2 = null;
                                if (jq6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? im2Var2 = new im2(b);
                                        im2Var2.h = d6;
                                        exbVar2 = im2Var2;
                                        jq6Var2 = exbVar2;
                                    }
                                    jq6Var2 = null;
                                }
                            }
                        }
                        jq6Var2 = bt5Var;
                        if (jq6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        exb exbVar9 = new exb("![");
                        g01 g01Var5 = this.h;
                        g01 g01Var6 = new g01(exbVar9, i28, g01Var5, this.g, true);
                        if (g01Var5 != null) {
                            g01Var5.d = true;
                        }
                        this.h = g01Var6;
                        jq6Var2 = exbVar9;
                        i2 = 0;
                    } else {
                        exbVar = new exb("!");
                        jq6Var2 = exbVar;
                        i2 = 0;
                    }
                }
                if (jq6Var2 != null) {
                    jq6Var4 = jq6Var2;
                    if (jq6Var4 != null) {
                        h(null);
                        jq6 jq6Var9 = (jq6) jq6Var.c;
                        jq6 jq6Var10 = (jq6) jq6Var.d;
                        if (jq6Var9 == jq6Var10) {
                            return;
                        }
                        f(jq6Var9, jq6Var10);
                        return;
                    }
                    jq6Var.b(jq6Var4);
                    i4 = i2;
                    exbVar3 = null;
                } else {
                    this.f++;
                    exbVar3 = new exb(String.valueOf(g));
                }
            }
            jq6Var4 = exbVar3;
            if (jq6Var4 != null) {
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

    public final void h(gh3 gh3Var) {
        boolean z;
        jq6 jq6Var;
        HashMap hashMap = new HashMap();
        gh3 gh3Var2 = this.g;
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
            hh3 hh3Var = (hh3) this.c.get(Character.valueOf(c));
            if (!gh3Var2.d || hh3Var == null) {
                gh3Var2 = gh3Var2.f;
            } else {
                char e = hh3Var.e();
                gh3 gh3Var4 = gh3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    gh3Var4 = gh3Var4.e;
                    if (gh3Var4 == null || gh3Var4 == gh3Var || gh3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (gh3Var4.c && gh3Var4.b == e) {
                        i2 = hh3Var.d(gh3Var4, gh3Var2);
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
                    exb exbVar2 = gh3Var4.a;
                    gh3Var4.g -= i2;
                    gh3Var2.g -= i2;
                    exbVar2.g = xu2.l(i2, 0, exbVar2.g);
                    exbVar.g = xu2.l(i2, 0, exbVar.g);
                    gh3 gh3Var5 = gh3Var2.e;
                    while (gh3Var5 != null && gh3Var5 != gh3Var4) {
                        gh3 gh3Var6 = gh3Var5.e;
                        i(gh3Var5);
                        gh3Var5 = gh3Var6;
                    }
                    if (exbVar2 != exbVar && (jq6Var = (jq6) exbVar2.f) != exbVar) {
                        f(jq6Var, (jq6) exbVar.e);
                    }
                    hh3Var.a(exbVar2, exbVar, i2);
                    if (gh3Var4.g == 0) {
                        gh3Var4.a.g();
                        i(gh3Var4);
                    }
                    if (gh3Var2.g == 0) {
                        gh3 gh3Var7 = gh3Var2.f;
                        exbVar.g();
                        i(gh3Var2);
                        gh3Var2 = gh3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), gh3Var2.e);
                        if (!gh3Var2.c) {
                            i(gh3Var2);
                        }
                    }
                    gh3Var2 = gh3Var2.f;
                }
            }
        }
        while (true) {
            gh3 gh3Var8 = this.g;
            if (gh3Var8 == null || gh3Var8 == gh3Var) {
                return;
            } else {
                i(gh3Var8);
            }
        }
    }

    public final void i(gh3 gh3Var) {
        gh3 gh3Var2 = gh3Var.e;
        if (gh3Var2 != null) {
            gh3Var2.f = gh3Var.f;
        }
        gh3 gh3Var3 = gh3Var.f;
        if (gh3Var3 == null) {
            this.g = gh3Var2;
        } else {
            gh3Var3.e = gh3Var2;
        }
    }
}
