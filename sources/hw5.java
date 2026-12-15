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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hw5 implements fw5 {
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
    public final yt4 d;
    public String e;
    public int f;
    public jh3 g;
    public j01 h;

    public hw5(yt4 yt4Var) {
        ArrayList arrayList = (ArrayList) yt4Var.b;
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
        this.d = yt4Var;
    }

    public static void b(char c, kh3 kh3Var, HashMap hashMap) {
        if (((kh3) hashMap.put(Character.valueOf(c), kh3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        h0b h0bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kh3 kh3Var = (kh3) it.next();
            char e = kh3Var.e();
            char b = kh3Var.b();
            if (e == b) {
                kh3 kh3Var2 = (kh3) hashMap.get(Character.valueOf(e));
                if (kh3Var2 == null || kh3Var2.e() != kh3Var2.b()) {
                    b(e, kh3Var, hashMap);
                } else {
                    if (kh3Var2 instanceof h0b) {
                        h0bVar = (h0b) kh3Var2;
                    } else {
                        h0b h0bVar2 = new h0b(e);
                        h0bVar2.f(kh3Var2);
                        h0bVar = h0bVar2;
                    }
                    h0bVar.f(kh3Var);
                    hashMap.put(Character.valueOf(e), h0bVar);
                }
            } else {
                b(e, kh3Var, hashMap);
                b(b, kh3Var, hashMap);
            }
        }
    }

    public static void e(yub yubVar, yub yubVar2, int i2) {
        if (yubVar == null || yubVar2 == null || yubVar == yubVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(yubVar.g);
        up6 up6Var = (up6) yubVar.f;
        up6 up6Var2 = (up6) yubVar2.f;
        while (up6Var != up6Var2) {
            sb.append(((yub) up6Var).g);
            up6 up6Var3 = (up6) up6Var.f;
            up6Var.g();
            up6Var = up6Var3;
        }
        yubVar.g = sb.toString();
    }

    public static void f(up6 up6Var, up6 up6Var2) {
        yub yubVar = null;
        yub yubVar2 = null;
        int i2 = 0;
        while (up6Var != null) {
            if (up6Var instanceof yub) {
                yubVar2 = (yub) up6Var;
                if (yubVar == null) {
                    yubVar = yubVar2;
                }
                i2 = yubVar2.g.length() + i2;
            } else {
                e(yubVar, yubVar2, i2);
                yubVar = null;
                yubVar2 = null;
                i2 = 0;
            }
            if (up6Var == up6Var2) {
                break;
            } else {
                up6Var = (up6) up6Var.f;
            }
        }
        e(yubVar, yubVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [yub] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [yub] */
    /* JADX WARN: Type inference failed for: r2v55, types: [q54] */
    /* JADX WARN: Type inference failed for: r2v60, types: [yub] */
    /* JADX WARN: Type inference failed for: r2v61, types: [qs5, up6] */
    /* JADX WARN: Type inference failed for: r2v87, types: [qs5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [qs5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [im2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [b12] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // fw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, up6 up6Var) {
        int i2;
        q54 q54Var;
        up6 up6Var2;
        ?? yubVar;
        yub yubVar2;
        byte b;
        qs5 qs5Var;
        String d;
        up6 up6Var3;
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
        yub yubVar3 = null;
        this.g = null;
        this.h = null;
        up6 up6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (up6Var4 instanceof yub) {
                        yub yubVar4 = (yub) up6Var4;
                        if (yubVar4.g.endsWith(" ")) {
                            String str4 = yubVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                yubVar4.g = zu2.l(end, 0, str4);
                            }
                            q54Var = end >= 2 ? new q54((byte) 1) : new q54((byte) 2);
                            up6Var2 = q54Var;
                        }
                    }
                    i2 = 0;
                    q54Var = new q54((byte) 2);
                    up6Var2 = q54Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            yubVar2 = new yub(po5.a(d2));
                            up6Var2 = yubVar2;
                        }
                        up6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case uv7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    yub yubVar5 = new yub("[");
                                    j01 j01Var = this.h;
                                    j01 j01Var2 = new j01(yubVar5, i5, j01Var, this.g, false);
                                    if (j01Var != null) {
                                        j01Var.d = true;
                                    }
                                    this.h = j01Var2;
                                    up6Var2 = yubVar5;
                                    break;
                                case uv7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        yubVar = new q54((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                yub yubVar6 = new yub(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                up6Var2 = yubVar6;
                                                break;
                                            }
                                        }
                                        yubVar = new yub("\\");
                                    }
                                    up6Var2 = yubVar;
                                    break;
                                case uv7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    j01 j01Var3 = this.h;
                                    if (j01Var3 == null) {
                                        up6Var3 = new yub("]");
                                        break;
                                    } else {
                                        yub yubVar7 = (yub) j01Var3.e;
                                        boolean z2 = j01Var3.a;
                                        if (!j01Var3.c) {
                                            this.h = (j01) j01Var3.f;
                                            up6Var3 = new yub("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = x3f.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = u74.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = x3f.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = u74.a(substring2);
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
                                                            int b2 = x3f.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !j01Var3.d ? this.e.substring(j01Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = u74.a;
                                                            bd6 bd6Var = (bd6) ((Map) this.d.c).get(u74.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (bd6Var != null) {
                                                                str2 = bd6Var.h;
                                                                str3 = bd6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (j01) this.h.f;
                                                        yubVar = new yub("]");
                                                    } else {
                                                        yubVar = z2 ? new qs5(str2, str3, (byte) 0) : new qs5(str2, str3, (byte) 1);
                                                        up6 up6Var5 = (up6) yubVar7.f;
                                                        while (up6Var5 != null) {
                                                            up6 up6Var6 = (up6) up6Var5.f;
                                                            yubVar.b(up6Var5);
                                                            up6Var5 = up6Var6;
                                                        }
                                                        h((jh3) j01Var3.g);
                                                        up6 up6Var7 = (up6) yubVar.c;
                                                        up6 up6Var8 = (up6) yubVar.d;
                                                        if (up6Var7 != up6Var8) {
                                                            f(up6Var7, up6Var8);
                                                        }
                                                        yubVar7.g();
                                                        j01 j01Var4 = (j01) this.h.f;
                                                        this.h = j01Var4;
                                                        if (!z2) {
                                                            while (j01Var4 != null) {
                                                                if (!j01Var4.a) {
                                                                    j01Var4.c = false;
                                                                }
                                                                j01Var4 = (j01) j01Var4.f;
                                                            }
                                                        }
                                                    }
                                                    up6Var2 = yubVar;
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
                                            up6Var2 = yubVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        kh3 kh3Var = (kh3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < kh3Var.c()) {
                                            this.f = i15;
                                            r9 = yubVar3;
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
                                                int i20 = (i17 == 0 || g != kh3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != kh3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new b12(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            yub yubVar8 = new yub(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            jh3 jh3Var = this.g;
                                            jh3 jh3Var2 = new jh3(yubVar8, g, z3, z4, jh3Var);
                                            this.g = jh3Var2;
                                            jh3Var2.g = i22;
                                            jh3Var2.h = i22;
                                            if (jh3Var != null) {
                                                jh3Var.f = jh3Var2;
                                            }
                                            up6Var2 = yubVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        up6Var2 = yubVar3;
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
                                            up6Var2 = new yub(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        up6Var2 = yubVar3;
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
                                        yubVar2 = new yub(d3);
                                        up6Var2 = yubVar2;
                                    }
                                } while (!d.equals(d3));
                                im2 im2Var = new im2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (v6f.b(' ', replace, 0, length2) != length2) {
                                        replace = zu2.l(1, 1, replace);
                                    }
                                }
                                im2Var.h = replace;
                                up6Var3 = im2Var;
                            }
                            up6Var2 = null;
                        }
                        up6Var2 = up6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String l2 = zu2.l(1, 1, d4);
                            qs5Var = new qs5("mailto:".concat(l2), null, (byte) 1);
                            qs5Var.b(new yub(l2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String l3 = zu2.l(1, 1, d5);
                                qs5Var = new qs5(l3, null, (byte) 1);
                                qs5Var.b(new yub(l3));
                            } else {
                                up6Var2 = null;
                                if (up6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? im2Var2 = new im2(b);
                                        im2Var2.h = d6;
                                        yubVar2 = im2Var2;
                                        up6Var2 = yubVar2;
                                    }
                                    up6Var2 = null;
                                }
                            }
                        }
                        up6Var2 = qs5Var;
                        if (up6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        yub yubVar9 = new yub("![");
                        j01 j01Var5 = this.h;
                        j01 j01Var6 = new j01(yubVar9, i28, j01Var5, this.g, true);
                        if (j01Var5 != null) {
                            j01Var5.d = true;
                        }
                        this.h = j01Var6;
                        up6Var2 = yubVar9;
                        i2 = 0;
                    } else {
                        yubVar = new yub("!");
                        up6Var2 = yubVar;
                        i2 = 0;
                    }
                }
                if (up6Var2 != null) {
                    up6Var4 = up6Var2;
                    if (up6Var4 != null) {
                        h(null);
                        up6 up6Var9 = (up6) up6Var.c;
                        up6 up6Var10 = (up6) up6Var.d;
                        if (up6Var9 == up6Var10) {
                            return;
                        }
                        f(up6Var9, up6Var10);
                        return;
                    }
                    up6Var.b(up6Var4);
                    i4 = i2;
                    yubVar3 = null;
                } else {
                    this.f++;
                    yubVar3 = new yub(String.valueOf(g));
                }
            }
            up6Var4 = yubVar3;
            if (up6Var4 != null) {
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

    public final void h(jh3 jh3Var) {
        boolean z;
        up6 up6Var;
        HashMap hashMap = new HashMap();
        jh3 jh3Var2 = this.g;
        while (jh3Var2 != null) {
            jh3 jh3Var3 = jh3Var2.e;
            if (jh3Var3 == jh3Var) {
                break;
            } else {
                jh3Var2 = jh3Var3;
            }
        }
        while (jh3Var2 != null) {
            yub yubVar = jh3Var2.a;
            char c = jh3Var2.b;
            kh3 kh3Var = (kh3) this.c.get(Character.valueOf(c));
            if (!jh3Var2.d || kh3Var == null) {
                jh3Var2 = jh3Var2.f;
            } else {
                char e = kh3Var.e();
                jh3 jh3Var4 = jh3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    jh3Var4 = jh3Var4.e;
                    if (jh3Var4 == null || jh3Var4 == jh3Var || jh3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (jh3Var4.c && jh3Var4.b == e) {
                        i2 = kh3Var.d(jh3Var4, jh3Var2);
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
                    yub yubVar2 = jh3Var4.a;
                    jh3Var4.g -= i2;
                    jh3Var2.g -= i2;
                    yubVar2.g = zu2.l(i2, 0, yubVar2.g);
                    yubVar.g = zu2.l(i2, 0, yubVar.g);
                    jh3 jh3Var5 = jh3Var2.e;
                    while (jh3Var5 != null && jh3Var5 != jh3Var4) {
                        jh3 jh3Var6 = jh3Var5.e;
                        i(jh3Var5);
                        jh3Var5 = jh3Var6;
                    }
                    if (yubVar2 != yubVar && (up6Var = (up6) yubVar2.f) != yubVar) {
                        f(up6Var, (up6) yubVar.e);
                    }
                    kh3Var.a(yubVar2, yubVar, i2);
                    if (jh3Var4.g == 0) {
                        jh3Var4.a.g();
                        i(jh3Var4);
                    }
                    if (jh3Var2.g == 0) {
                        jh3 jh3Var7 = jh3Var2.f;
                        yubVar.g();
                        i(jh3Var2);
                        jh3Var2 = jh3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), jh3Var2.e);
                        if (!jh3Var2.c) {
                            i(jh3Var2);
                        }
                    }
                    jh3Var2 = jh3Var2.f;
                }
            }
        }
        while (true) {
            jh3 jh3Var8 = this.g;
            if (jh3Var8 == null || jh3Var8 == jh3Var) {
                return;
            } else {
                i(jh3Var8);
            }
        }
    }

    public final void i(jh3 jh3Var) {
        jh3 jh3Var2 = jh3Var.e;
        if (jh3Var2 != null) {
            jh3Var2.f = jh3Var.f;
        }
        jh3 jh3Var3 = jh3Var.f;
        if (jh3Var3 == null) {
            this.g = jh3Var2;
        } else {
            jh3Var3.e = jh3Var2;
        }
    }
}
