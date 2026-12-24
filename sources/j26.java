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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class j26 implements h26 {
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
    public final aj4 d;
    public String e;
    public int f;
    public dl3 g;
    public z11 h;

    public j26(aj4 aj4Var) {
        ArrayList arrayList = (ArrayList) aj4Var.b;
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
        this.d = aj4Var;
    }

    public static void b(char c, el3 el3Var, HashMap hashMap) {
        if (((el3) hashMap.put(Character.valueOf(c), el3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        y9b y9bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            el3 el3Var = (el3) it.next();
            char e = el3Var.e();
            char b = el3Var.b();
            if (e == b) {
                el3 el3Var2 = (el3) hashMap.get(Character.valueOf(e));
                if (el3Var2 == null || el3Var2.e() != el3Var2.b()) {
                    b(e, el3Var, hashMap);
                } else {
                    if (el3Var2 instanceof y9b) {
                        y9bVar = (y9b) el3Var2;
                    } else {
                        y9b y9bVar2 = new y9b(e);
                        y9bVar2.f(el3Var2);
                        y9bVar = y9bVar2;
                    }
                    y9bVar.f(el3Var);
                    hashMap.put(Character.valueOf(e), y9bVar);
                }
            } else {
                b(e, el3Var, hashMap);
                b(b, el3Var, hashMap);
            }
        }
    }

    public static void e(a5c a5cVar, a5c a5cVar2, int i2) {
        if (a5cVar == null || a5cVar2 == null || a5cVar == a5cVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(a5cVar.g);
        lw6 lw6Var = (lw6) a5cVar.f;
        lw6 lw6Var2 = (lw6) a5cVar2.f;
        while (lw6Var != lw6Var2) {
            sb.append(((a5c) lw6Var).g);
            lw6 lw6Var3 = (lw6) lw6Var.f;
            lw6Var.g();
            lw6Var = lw6Var3;
        }
        a5cVar.g = sb.toString();
    }

    public static void f(lw6 lw6Var, lw6 lw6Var2) {
        a5c a5cVar = null;
        a5c a5cVar2 = null;
        int i2 = 0;
        while (lw6Var != null) {
            if (lw6Var instanceof a5c) {
                a5cVar2 = (a5c) lw6Var;
                if (a5cVar == null) {
                    a5cVar = a5cVar2;
                }
                i2 = a5cVar2.g.length() + i2;
            } else {
                e(a5cVar, a5cVar2, i2);
                a5cVar = null;
                a5cVar2 = null;
                i2 = 0;
            }
            if (lw6Var == lw6Var2) {
                break;
            } else {
                lw6Var = (lw6) lw6Var.f;
            }
        }
        e(a5cVar, a5cVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [a5c] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [a5c] */
    /* JADX WARN: Type inference failed for: r2v55, types: [q94] */
    /* JADX WARN: Type inference failed for: r2v60, types: [a5c] */
    /* JADX WARN: Type inference failed for: r2v61, types: [lw6, py5] */
    /* JADX WARN: Type inference failed for: r2v87, types: [py5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [py5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [oo2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [a32] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // h26
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, lw6 lw6Var) {
        int i2;
        q94 q94Var;
        lw6 lw6Var2;
        ?? a5cVar;
        a5c a5cVar2;
        byte b;
        py5 py5Var;
        String d;
        lw6 lw6Var3;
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
        a5c a5cVar3 = null;
        this.g = null;
        this.h = null;
        lw6 lw6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (lw6Var4 instanceof a5c) {
                        a5c a5cVar4 = (a5c) lw6Var4;
                        if (a5cVar4.g.endsWith(" ")) {
                            String str4 = a5cVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                a5cVar4.g = ax2.n(end, 0, str4);
                            }
                            q94Var = end >= 2 ? new q94((byte) 1) : new q94((byte) 2);
                            lw6Var2 = q94Var;
                        }
                    }
                    i2 = 0;
                    q94Var = new q94((byte) 2);
                    lw6Var2 = q94Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            a5cVar2 = new a5c(ou5.a(d2));
                            lw6Var2 = a5cVar2;
                        }
                        lw6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case j38.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    a5c a5cVar5 = new a5c("[");
                                    z11 z11Var = this.h;
                                    z11 z11Var2 = new z11(a5cVar5, i5, z11Var, this.g, false);
                                    if (z11Var != null) {
                                        z11Var.d = true;
                                    }
                                    this.h = z11Var2;
                                    lw6Var2 = a5cVar5;
                                    break;
                                case j38.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        a5cVar = new q94((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                a5c a5cVar6 = new a5c(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                lw6Var2 = a5cVar6;
                                                break;
                                            }
                                        }
                                        a5cVar = new a5c("\\");
                                    }
                                    lw6Var2 = a5cVar;
                                    break;
                                case j38.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    z11 z11Var3 = this.h;
                                    if (z11Var3 == null) {
                                        lw6Var3 = new a5c("]");
                                        break;
                                    } else {
                                        a5c a5cVar7 = (a5c) z11Var3.e;
                                        boolean z2 = z11Var3.a;
                                        if (!z11Var3.c) {
                                            this.h = (z11) z11Var3.f;
                                            lw6Var3 = new a5c("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = bhf.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = wb4.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = bhf.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = wb4.a(substring2);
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
                                                            int b2 = bhf.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !z11Var3.d ? this.e.substring(z11Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = wb4.a;
                                                            oj6 oj6Var = (oj6) ((Map) this.d.c).get(wb4.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (oj6Var != null) {
                                                                str2 = oj6Var.h;
                                                                str3 = oj6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (z11) this.h.f;
                                                        a5cVar = new a5c("]");
                                                    } else {
                                                        a5cVar = z2 ? new py5(str2, str3, (byte) 0) : new py5(str2, str3, (byte) 1);
                                                        lw6 lw6Var5 = (lw6) a5cVar7.f;
                                                        while (lw6Var5 != null) {
                                                            lw6 lw6Var6 = (lw6) lw6Var5.f;
                                                            a5cVar.b(lw6Var5);
                                                            lw6Var5 = lw6Var6;
                                                        }
                                                        h((dl3) z11Var3.g);
                                                        lw6 lw6Var7 = (lw6) a5cVar.c;
                                                        lw6 lw6Var8 = (lw6) a5cVar.d;
                                                        if (lw6Var7 != lw6Var8) {
                                                            f(lw6Var7, lw6Var8);
                                                        }
                                                        a5cVar7.g();
                                                        z11 z11Var4 = (z11) this.h.f;
                                                        this.h = z11Var4;
                                                        if (!z2) {
                                                            while (z11Var4 != null) {
                                                                if (!z11Var4.a) {
                                                                    z11Var4.c = false;
                                                                }
                                                                z11Var4 = (z11) z11Var4.f;
                                                            }
                                                        }
                                                    }
                                                    lw6Var2 = a5cVar;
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
                                            lw6Var2 = a5cVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        el3 el3Var = (el3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < el3Var.c()) {
                                            this.f = i15;
                                            r9 = a5cVar3;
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
                                                int i20 = (i17 == 0 || g != el3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != el3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new a32(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            a5c a5cVar8 = new a5c(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            dl3 dl3Var = this.g;
                                            dl3 dl3Var2 = new dl3(a5cVar8, g, z3, z4, dl3Var);
                                            this.g = dl3Var2;
                                            dl3Var2.g = i22;
                                            dl3Var2.h = i22;
                                            if (dl3Var != null) {
                                                dl3Var.f = dl3Var2;
                                            }
                                            lw6Var2 = a5cVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        lw6Var2 = a5cVar3;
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
                                            lw6Var2 = new a5c(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        lw6Var2 = a5cVar3;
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
                                        a5cVar2 = new a5c(d3);
                                        lw6Var2 = a5cVar2;
                                    }
                                } while (!d.equals(d3));
                                oo2 oo2Var = new oo2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (ckf.b(' ', replace, 0, length2) != length2) {
                                        replace = ax2.n(1, 1, replace);
                                    }
                                }
                                oo2Var.h = replace;
                                lw6Var3 = oo2Var;
                            }
                            lw6Var2 = null;
                        }
                        lw6Var2 = lw6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String n2 = ax2.n(1, 1, d4);
                            py5Var = new py5("mailto:".concat(n2), null, (byte) 1);
                            py5Var.b(new a5c(n2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String n3 = ax2.n(1, 1, d5);
                                py5Var = new py5(n3, null, (byte) 1);
                                py5Var.b(new a5c(n3));
                            } else {
                                lw6Var2 = null;
                                if (lw6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? oo2Var2 = new oo2(b);
                                        oo2Var2.h = d6;
                                        a5cVar2 = oo2Var2;
                                        lw6Var2 = a5cVar2;
                                    }
                                    lw6Var2 = null;
                                }
                            }
                        }
                        lw6Var2 = py5Var;
                        if (lw6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        a5c a5cVar9 = new a5c("![");
                        z11 z11Var5 = this.h;
                        z11 z11Var6 = new z11(a5cVar9, i28, z11Var5, this.g, true);
                        if (z11Var5 != null) {
                            z11Var5.d = true;
                        }
                        this.h = z11Var6;
                        lw6Var2 = a5cVar9;
                        i2 = 0;
                    } else {
                        a5cVar = new a5c("!");
                        lw6Var2 = a5cVar;
                        i2 = 0;
                    }
                }
                if (lw6Var2 != null) {
                    lw6Var4 = lw6Var2;
                    if (lw6Var4 != null) {
                        h(null);
                        lw6 lw6Var9 = (lw6) lw6Var.c;
                        lw6 lw6Var10 = (lw6) lw6Var.d;
                        if (lw6Var9 == lw6Var10) {
                            return;
                        }
                        f(lw6Var9, lw6Var10);
                        return;
                    }
                    lw6Var.b(lw6Var4);
                    i4 = i2;
                    a5cVar3 = null;
                } else {
                    this.f++;
                    a5cVar3 = new a5c(String.valueOf(g));
                }
            }
            lw6Var4 = a5cVar3;
            if (lw6Var4 != null) {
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

    public final void h(dl3 dl3Var) {
        boolean z;
        lw6 lw6Var;
        HashMap hashMap = new HashMap();
        dl3 dl3Var2 = this.g;
        while (dl3Var2 != null) {
            dl3 dl3Var3 = dl3Var2.e;
            if (dl3Var3 == dl3Var) {
                break;
            } else {
                dl3Var2 = dl3Var3;
            }
        }
        while (dl3Var2 != null) {
            a5c a5cVar = dl3Var2.a;
            char c = dl3Var2.b;
            el3 el3Var = (el3) this.c.get(Character.valueOf(c));
            if (!dl3Var2.d || el3Var == null) {
                dl3Var2 = dl3Var2.f;
            } else {
                char e = el3Var.e();
                dl3 dl3Var4 = dl3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    dl3Var4 = dl3Var4.e;
                    if (dl3Var4 == null || dl3Var4 == dl3Var || dl3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (dl3Var4.c && dl3Var4.b == e) {
                        i2 = el3Var.d(dl3Var4, dl3Var2);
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
                    a5c a5cVar2 = dl3Var4.a;
                    dl3Var4.g -= i2;
                    dl3Var2.g -= i2;
                    a5cVar2.g = ax2.n(i2, 0, a5cVar2.g);
                    a5cVar.g = ax2.n(i2, 0, a5cVar.g);
                    dl3 dl3Var5 = dl3Var2.e;
                    while (dl3Var5 != null && dl3Var5 != dl3Var4) {
                        dl3 dl3Var6 = dl3Var5.e;
                        i(dl3Var5);
                        dl3Var5 = dl3Var6;
                    }
                    if (a5cVar2 != a5cVar && (lw6Var = (lw6) a5cVar2.f) != a5cVar) {
                        f(lw6Var, (lw6) a5cVar.e);
                    }
                    el3Var.a(a5cVar2, a5cVar, i2);
                    if (dl3Var4.g == 0) {
                        dl3Var4.a.g();
                        i(dl3Var4);
                    }
                    if (dl3Var2.g == 0) {
                        dl3 dl3Var7 = dl3Var2.f;
                        a5cVar.g();
                        i(dl3Var2);
                        dl3Var2 = dl3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), dl3Var2.e);
                        if (!dl3Var2.c) {
                            i(dl3Var2);
                        }
                    }
                    dl3Var2 = dl3Var2.f;
                }
            }
        }
        while (true) {
            dl3 dl3Var8 = this.g;
            if (dl3Var8 == null || dl3Var8 == dl3Var) {
                return;
            } else {
                i(dl3Var8);
            }
        }
    }

    public final void i(dl3 dl3Var) {
        dl3 dl3Var2 = dl3Var.e;
        if (dl3Var2 != null) {
            dl3Var2.f = dl3Var.f;
        }
        dl3 dl3Var3 = dl3Var.f;
        if (dl3Var3 == null) {
            this.g = dl3Var2;
        } else {
            dl3Var3.e = dl3Var2;
        }
    }
}
