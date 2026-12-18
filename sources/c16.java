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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c16 implements a16 {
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
    public final bb4 d;
    public String e;
    public int f;
    public yj3 g;
    public z01 h;

    public c16(bb4 bb4Var) {
        ArrayList arrayList = (ArrayList) bb4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new oy((byte) 0), new oy((byte) 1)), hashMap);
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
        this.d = bb4Var;
    }

    public static void b(char c, zj3 zj3Var, HashMap hashMap) {
        if (((zj3) hashMap.put(Character.valueOf(c), zj3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        b8b b8bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zj3 zj3Var = (zj3) it.next();
            char e = zj3Var.e();
            char b = zj3Var.b();
            if (e == b) {
                zj3 zj3Var2 = (zj3) hashMap.get(Character.valueOf(e));
                if (zj3Var2 == null || zj3Var2.e() != zj3Var2.b()) {
                    b(e, zj3Var, hashMap);
                } else {
                    if (zj3Var2 instanceof b8b) {
                        b8bVar = (b8b) zj3Var2;
                    } else {
                        b8b b8bVar2 = new b8b(e);
                        b8bVar2.f(zj3Var2);
                        b8bVar = b8bVar2;
                    }
                    b8bVar.f(zj3Var);
                    hashMap.put(Character.valueOf(e), b8bVar);
                }
            } else {
                b(e, zj3Var, hashMap);
                b(b, zj3Var, hashMap);
            }
        }
    }

    public static void e(z2c z2cVar, z2c z2cVar2, int i2) {
        if (z2cVar == null || z2cVar2 == null || z2cVar == z2cVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(z2cVar.g);
        bv6 bv6Var = (bv6) z2cVar.f;
        bv6 bv6Var2 = (bv6) z2cVar2.f;
        while (bv6Var != bv6Var2) {
            sb.append(((z2c) bv6Var).g);
            bv6 bv6Var3 = (bv6) bv6Var.f;
            bv6Var.g();
            bv6Var = bv6Var3;
        }
        z2cVar.g = sb.toString();
    }

    public static void f(bv6 bv6Var, bv6 bv6Var2) {
        z2c z2cVar = null;
        z2c z2cVar2 = null;
        int i2 = 0;
        while (bv6Var != null) {
            if (bv6Var instanceof z2c) {
                z2cVar2 = (z2c) bv6Var;
                if (z2cVar == null) {
                    z2cVar = z2cVar2;
                }
                i2 = z2cVar2.g.length() + i2;
            } else {
                e(z2cVar, z2cVar2, i2);
                z2cVar = null;
                z2cVar2 = null;
                i2 = 0;
            }
            if (bv6Var == bv6Var2) {
                break;
            } else {
                bv6Var = (bv6) bv6Var.f;
            }
        }
        e(z2cVar, z2cVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [z2c] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [z2c] */
    /* JADX WARN: Type inference failed for: r2v55, types: [j84] */
    /* JADX WARN: Type inference failed for: r2v60, types: [z2c] */
    /* JADX WARN: Type inference failed for: r2v61, types: [bv6, ix5] */
    /* JADX WARN: Type inference failed for: r2v87, types: [ix5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [ix5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [ln2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [d22] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // a16
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, bv6 bv6Var) {
        int i2;
        j84 j84Var;
        bv6 bv6Var2;
        ?? z2cVar;
        z2c z2cVar2;
        byte b;
        ix5 ix5Var;
        String d;
        bv6 bv6Var3;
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
        z2c z2cVar3 = null;
        this.g = null;
        this.h = null;
        bv6 bv6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (bv6Var4 instanceof z2c) {
                        z2c z2cVar4 = (z2c) bv6Var4;
                        if (z2cVar4.g.endsWith(" ")) {
                            String str4 = z2cVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                z2cVar4.g = xv2.n(end, 0, str4);
                            }
                            j84Var = end >= 2 ? new j84((byte) 1) : new j84((byte) 2);
                            bv6Var2 = j84Var;
                        }
                    }
                    i2 = 0;
                    j84Var = new j84((byte) 2);
                    bv6Var2 = j84Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            z2cVar2 = new z2c(ht5.a(d2));
                            bv6Var2 = z2cVar2;
                        }
                        bv6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case v18.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    z2c z2cVar5 = new z2c("[");
                                    z01 z01Var = this.h;
                                    z01 z01Var2 = new z01(z2cVar5, i5, z01Var, this.g, false);
                                    if (z01Var != null) {
                                        z01Var.d = true;
                                    }
                                    this.h = z01Var2;
                                    bv6Var2 = z2cVar5;
                                    break;
                                case v18.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        z2cVar = new j84((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                z2c z2cVar6 = new z2c(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                bv6Var2 = z2cVar6;
                                                break;
                                            }
                                        }
                                        z2cVar = new z2c("\\");
                                    }
                                    bv6Var2 = z2cVar;
                                    break;
                                case v18.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    z01 z01Var3 = this.h;
                                    if (z01Var3 == null) {
                                        bv6Var3 = new z2c("]");
                                        break;
                                    } else {
                                        z2c z2cVar7 = (z2c) z01Var3.e;
                                        boolean z2 = z01Var3.a;
                                        if (!z01Var3.c) {
                                            this.h = (z01) z01Var3.f;
                                            bv6Var3 = new z2c("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = oef.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = pa4.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = oef.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = pa4.a(substring2);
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
                                                            int b2 = oef.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !z01Var3.d ? this.e.substring(z01Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = pa4.a;
                                                            fi6 fi6Var = (fi6) ((Map) this.d.c).get(pa4.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (fi6Var != null) {
                                                                str2 = fi6Var.h;
                                                                str3 = fi6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (z01) this.h.f;
                                                        z2cVar = new z2c("]");
                                                    } else {
                                                        z2cVar = z2 ? new ix5(str2, str3, (byte) 0) : new ix5(str2, str3, (byte) 1);
                                                        bv6 bv6Var5 = (bv6) z2cVar7.f;
                                                        while (bv6Var5 != null) {
                                                            bv6 bv6Var6 = (bv6) bv6Var5.f;
                                                            z2cVar.b(bv6Var5);
                                                            bv6Var5 = bv6Var6;
                                                        }
                                                        h((yj3) z01Var3.g);
                                                        bv6 bv6Var7 = (bv6) z2cVar.c;
                                                        bv6 bv6Var8 = (bv6) z2cVar.d;
                                                        if (bv6Var7 != bv6Var8) {
                                                            f(bv6Var7, bv6Var8);
                                                        }
                                                        z2cVar7.g();
                                                        z01 z01Var4 = (z01) this.h.f;
                                                        this.h = z01Var4;
                                                        if (!z2) {
                                                            while (z01Var4 != null) {
                                                                if (!z01Var4.a) {
                                                                    z01Var4.c = false;
                                                                }
                                                                z01Var4 = (z01) z01Var4.f;
                                                            }
                                                        }
                                                    }
                                                    bv6Var2 = z2cVar;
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
                                            bv6Var2 = z2cVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        zj3 zj3Var = (zj3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < zj3Var.c()) {
                                            this.f = i15;
                                            r9 = z2cVar3;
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
                                                int i20 = (i17 == 0 || g != zj3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != zj3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new d22(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            z2c z2cVar8 = new z2c(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            yj3 yj3Var = this.g;
                                            yj3 yj3Var2 = new yj3(z2cVar8, g, z3, z4, yj3Var);
                                            this.g = yj3Var2;
                                            yj3Var2.g = i22;
                                            yj3Var2.h = i22;
                                            if (yj3Var != null) {
                                                yj3Var.f = yj3Var2;
                                            }
                                            bv6Var2 = z2cVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        bv6Var2 = z2cVar3;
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
                                            bv6Var2 = new z2c(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        bv6Var2 = z2cVar3;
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
                                        z2cVar2 = new z2c(d3);
                                        bv6Var2 = z2cVar2;
                                    }
                                } while (!d.equals(d3));
                                ln2 ln2Var = new ln2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (phf.b(' ', replace, 0, length2) != length2) {
                                        replace = xv2.n(1, 1, replace);
                                    }
                                }
                                ln2Var.h = replace;
                                bv6Var3 = ln2Var;
                            }
                            bv6Var2 = null;
                        }
                        bv6Var2 = bv6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String n2 = xv2.n(1, 1, d4);
                            ix5Var = new ix5("mailto:".concat(n2), null, (byte) 1);
                            ix5Var.b(new z2c(n2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String n3 = xv2.n(1, 1, d5);
                                ix5Var = new ix5(n3, null, (byte) 1);
                                ix5Var.b(new z2c(n3));
                            } else {
                                bv6Var2 = null;
                                if (bv6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? ln2Var2 = new ln2(b);
                                        ln2Var2.h = d6;
                                        z2cVar2 = ln2Var2;
                                        bv6Var2 = z2cVar2;
                                    }
                                    bv6Var2 = null;
                                }
                            }
                        }
                        bv6Var2 = ix5Var;
                        if (bv6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        z2c z2cVar9 = new z2c("![");
                        z01 z01Var5 = this.h;
                        z01 z01Var6 = new z01(z2cVar9, i28, z01Var5, this.g, true);
                        if (z01Var5 != null) {
                            z01Var5.d = true;
                        }
                        this.h = z01Var6;
                        bv6Var2 = z2cVar9;
                        i2 = 0;
                    } else {
                        z2cVar = new z2c("!");
                        bv6Var2 = z2cVar;
                        i2 = 0;
                    }
                }
                if (bv6Var2 != null) {
                    bv6Var4 = bv6Var2;
                    if (bv6Var4 != null) {
                        h(null);
                        bv6 bv6Var9 = (bv6) bv6Var.c;
                        bv6 bv6Var10 = (bv6) bv6Var.d;
                        if (bv6Var9 == bv6Var10) {
                            return;
                        }
                        f(bv6Var9, bv6Var10);
                        return;
                    }
                    bv6Var.b(bv6Var4);
                    i4 = i2;
                    z2cVar3 = null;
                } else {
                    this.f++;
                    z2cVar3 = new z2c(String.valueOf(g));
                }
            }
            bv6Var4 = z2cVar3;
            if (bv6Var4 != null) {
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

    public final void h(yj3 yj3Var) {
        boolean z;
        bv6 bv6Var;
        HashMap hashMap = new HashMap();
        yj3 yj3Var2 = this.g;
        while (yj3Var2 != null) {
            yj3 yj3Var3 = yj3Var2.e;
            if (yj3Var3 == yj3Var) {
                break;
            } else {
                yj3Var2 = yj3Var3;
            }
        }
        while (yj3Var2 != null) {
            z2c z2cVar = yj3Var2.a;
            char c = yj3Var2.b;
            zj3 zj3Var = (zj3) this.c.get(Character.valueOf(c));
            if (!yj3Var2.d || zj3Var == null) {
                yj3Var2 = yj3Var2.f;
            } else {
                char e = zj3Var.e();
                yj3 yj3Var4 = yj3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    yj3Var4 = yj3Var4.e;
                    if (yj3Var4 == null || yj3Var4 == yj3Var || yj3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (yj3Var4.c && yj3Var4.b == e) {
                        i2 = zj3Var.d(yj3Var4, yj3Var2);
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
                    z2c z2cVar2 = yj3Var4.a;
                    yj3Var4.g -= i2;
                    yj3Var2.g -= i2;
                    z2cVar2.g = xv2.n(i2, 0, z2cVar2.g);
                    z2cVar.g = xv2.n(i2, 0, z2cVar.g);
                    yj3 yj3Var5 = yj3Var2.e;
                    while (yj3Var5 != null && yj3Var5 != yj3Var4) {
                        yj3 yj3Var6 = yj3Var5.e;
                        i(yj3Var5);
                        yj3Var5 = yj3Var6;
                    }
                    if (z2cVar2 != z2cVar && (bv6Var = (bv6) z2cVar2.f) != z2cVar) {
                        f(bv6Var, (bv6) z2cVar.e);
                    }
                    zj3Var.a(z2cVar2, z2cVar, i2);
                    if (yj3Var4.g == 0) {
                        yj3Var4.a.g();
                        i(yj3Var4);
                    }
                    if (yj3Var2.g == 0) {
                        yj3 yj3Var7 = yj3Var2.f;
                        z2cVar.g();
                        i(yj3Var2);
                        yj3Var2 = yj3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), yj3Var2.e);
                        if (!yj3Var2.c) {
                            i(yj3Var2);
                        }
                    }
                    yj3Var2 = yj3Var2.f;
                }
            }
        }
        while (true) {
            yj3 yj3Var8 = this.g;
            if (yj3Var8 == null || yj3Var8 == yj3Var) {
                return;
            } else {
                i(yj3Var8);
            }
        }
    }

    public final void i(yj3 yj3Var) {
        yj3 yj3Var2 = yj3Var.e;
        if (yj3Var2 != null) {
            yj3Var2.f = yj3Var.f;
        }
        yj3 yj3Var3 = yj3Var.f;
        if (yj3Var3 == null) {
            this.g = yj3Var2;
        } else {
            yj3Var3.e = yj3Var2;
        }
    }
}
