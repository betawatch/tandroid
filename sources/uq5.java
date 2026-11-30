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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class uq5 implements sq5 {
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
    public final rn4 d;
    public String e;
    public int f;
    public xe3 g;
    public bz0 h;

    public uq5(rn4 rn4Var) {
        ArrayList arrayList = (ArrayList) rn4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new lx((byte) 0), new lx((byte) 1)), hashMap);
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
        this.d = rn4Var;
    }

    public static void b(char c, ye3 ye3Var, HashMap hashMap) {
        if (((ye3) hashMap.put(Character.valueOf(c), ye3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        zsa zsaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ye3 ye3Var = (ye3) it.next();
            char e = ye3Var.e();
            char b = ye3Var.b();
            if (e == b) {
                ye3 ye3Var2 = (ye3) hashMap.get(Character.valueOf(e));
                if (ye3Var2 == null || ye3Var2.e() != ye3Var2.b()) {
                    b(e, ye3Var, hashMap);
                } else {
                    if (ye3Var2 instanceof zsa) {
                        zsaVar = (zsa) ye3Var2;
                    } else {
                        zsa zsaVar2 = new zsa(e);
                        zsaVar2.f(ye3Var2);
                        zsaVar = zsaVar2;
                    }
                    zsaVar.f(ye3Var);
                    hashMap.put(Character.valueOf(e), zsaVar);
                }
            } else {
                b(e, ye3Var, hashMap);
                b(b, ye3Var, hashMap);
            }
        }
    }

    public static void e(fnb fnbVar, fnb fnbVar2, int i2) {
        if (fnbVar == null || fnbVar2 == null || fnbVar == fnbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(fnbVar.g);
        dk6 dk6Var = (dk6) fnbVar.f;
        dk6 dk6Var2 = (dk6) fnbVar2.f;
        while (dk6Var != dk6Var2) {
            sb.append(((fnb) dk6Var).g);
            dk6 dk6Var3 = (dk6) dk6Var.f;
            dk6Var.g();
            dk6Var = dk6Var3;
        }
        fnbVar.g = sb.toString();
    }

    public static void f(dk6 dk6Var, dk6 dk6Var2) {
        fnb fnbVar = null;
        fnb fnbVar2 = null;
        int i2 = 0;
        while (dk6Var != null) {
            if (dk6Var instanceof fnb) {
                fnbVar2 = (fnb) dk6Var;
                if (fnbVar == null) {
                    fnbVar = fnbVar2;
                }
                i2 = fnbVar2.g.length() + i2;
            } else {
                e(fnbVar, fnbVar2, i2);
                fnbVar = null;
                fnbVar2 = null;
                i2 = 0;
            }
            if (dk6Var == dk6Var2) {
                break;
            } else {
                dk6Var = (dk6) dk6Var.f;
            }
        }
        e(fnbVar, fnbVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [fnb] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [fnb] */
    /* JADX WARN: Type inference failed for: r2v55, types: [y24] */
    /* JADX WARN: Type inference failed for: r2v60, types: [fnb] */
    /* JADX WARN: Type inference failed for: r2v61, types: [dk6, dn5] */
    /* JADX WARN: Type inference failed for: r2v87, types: [dn5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [dn5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [gk2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [xz1] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // sq5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, dk6 dk6Var) {
        int i2;
        y24 y24Var;
        dk6 dk6Var2;
        ?? fnbVar;
        fnb fnbVar2;
        byte b;
        dn5 dn5Var;
        String d;
        dk6 dk6Var3;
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
        fnb fnbVar3 = null;
        this.g = null;
        this.h = null;
        dk6 dk6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (dk6Var4 instanceof fnb) {
                        fnb fnbVar4 = (fnb) dk6Var4;
                        if (fnbVar4.g.endsWith(" ")) {
                            String str4 = fnbVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                fnbVar4.g = ks2.n(end, 0, str4);
                            }
                            y24Var = end >= 2 ? new y24((byte) 1) : new y24((byte) 2);
                            dk6Var2 = y24Var;
                        }
                    }
                    i2 = 0;
                    y24Var = new y24((byte) 2);
                    dk6Var2 = y24Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            fnbVar2 = new fnb(cj5.a(d2));
                            dk6Var2 = fnbVar2;
                        }
                        dk6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case ep7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    fnb fnbVar5 = new fnb("[");
                                    bz0 bz0Var = this.h;
                                    bz0 bz0Var2 = new bz0(fnbVar5, i5, bz0Var, this.g, false);
                                    if (bz0Var != null) {
                                        bz0Var.d = true;
                                    }
                                    this.h = bz0Var2;
                                    dk6Var2 = fnbVar5;
                                    break;
                                case ep7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        fnbVar = new y24((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                fnb fnbVar6 = new fnb(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                dk6Var2 = fnbVar6;
                                                break;
                                            }
                                        }
                                        fnbVar = new fnb("\\");
                                    }
                                    dk6Var2 = fnbVar;
                                    break;
                                case ep7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    bz0 bz0Var3 = this.h;
                                    if (bz0Var3 == null) {
                                        dk6Var3 = new fnb("]");
                                        break;
                                    } else {
                                        fnb fnbVar7 = (fnb) bz0Var3.e;
                                        boolean z2 = bz0Var3.a;
                                        if (!bz0Var3.c) {
                                            this.h = (bz0) bz0Var3.f;
                                            dk6Var3 = new fnb("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = hve.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = d54.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = hve.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = d54.a(substring2);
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
                                                            int b2 = hve.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !bz0Var3.d ? this.e.substring(bz0Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = d54.a;
                                                            l76 l76Var = (l76) ((Map) this.d.c).get(d54.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (l76Var != null) {
                                                                str2 = l76Var.h;
                                                                str3 = l76Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (bz0) this.h.f;
                                                        fnbVar = new fnb("]");
                                                    } else {
                                                        fnbVar = z2 ? new dn5(str2, str3, (byte) 0) : new dn5(str2, str3, (byte) 1);
                                                        dk6 dk6Var5 = (dk6) fnbVar7.f;
                                                        while (dk6Var5 != null) {
                                                            dk6 dk6Var6 = (dk6) dk6Var5.f;
                                                            fnbVar.b(dk6Var5);
                                                            dk6Var5 = dk6Var6;
                                                        }
                                                        h((xe3) bz0Var3.g);
                                                        dk6 dk6Var7 = (dk6) fnbVar.c;
                                                        dk6 dk6Var8 = (dk6) fnbVar.d;
                                                        if (dk6Var7 != dk6Var8) {
                                                            f(dk6Var7, dk6Var8);
                                                        }
                                                        fnbVar7.g();
                                                        bz0 bz0Var4 = (bz0) this.h.f;
                                                        this.h = bz0Var4;
                                                        if (!z2) {
                                                            while (bz0Var4 != null) {
                                                                if (!bz0Var4.a) {
                                                                    bz0Var4.c = false;
                                                                }
                                                                bz0Var4 = (bz0) bz0Var4.f;
                                                            }
                                                        }
                                                    }
                                                    dk6Var2 = fnbVar;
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
                                            dk6Var2 = fnbVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        ye3 ye3Var = (ye3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < ye3Var.c()) {
                                            this.f = i15;
                                            r9 = fnbVar3;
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
                                                int i20 = (i17 == 0 || g != ye3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != ye3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new xz1(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            fnb fnbVar8 = new fnb(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            xe3 xe3Var = this.g;
                                            xe3 xe3Var2 = new xe3(fnbVar8, g, z3, z4, xe3Var);
                                            this.g = xe3Var2;
                                            xe3Var2.g = i22;
                                            xe3Var2.h = i22;
                                            if (xe3Var != null) {
                                                xe3Var.f = xe3Var2;
                                            }
                                            dk6Var2 = fnbVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        dk6Var2 = fnbVar3;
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
                                            dk6Var2 = new fnb(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        dk6Var2 = fnbVar3;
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
                                        fnbVar2 = new fnb(d3);
                                        dk6Var2 = fnbVar2;
                                    }
                                } while (!d.equals(d3));
                                gk2 gk2Var = new gk2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (eye.b(' ', replace, 0, length2) != length2) {
                                        replace = ks2.n(1, 1, replace);
                                    }
                                }
                                gk2Var.h = replace;
                                dk6Var3 = gk2Var;
                            }
                            dk6Var2 = null;
                        }
                        dk6Var2 = dk6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String n2 = ks2.n(1, 1, d4);
                            dn5Var = new dn5("mailto:".concat(n2), null, (byte) 1);
                            dn5Var.b(new fnb(n2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String n3 = ks2.n(1, 1, d5);
                                dn5Var = new dn5(n3, null, (byte) 1);
                                dn5Var.b(new fnb(n3));
                            } else {
                                dk6Var2 = null;
                                if (dk6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? gk2Var2 = new gk2(b);
                                        gk2Var2.h = d6;
                                        fnbVar2 = gk2Var2;
                                        dk6Var2 = fnbVar2;
                                    }
                                    dk6Var2 = null;
                                }
                            }
                        }
                        dk6Var2 = dn5Var;
                        if (dk6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        fnb fnbVar9 = new fnb("![");
                        bz0 bz0Var5 = this.h;
                        bz0 bz0Var6 = new bz0(fnbVar9, i28, bz0Var5, this.g, true);
                        if (bz0Var5 != null) {
                            bz0Var5.d = true;
                        }
                        this.h = bz0Var6;
                        dk6Var2 = fnbVar9;
                        i2 = 0;
                    } else {
                        fnbVar = new fnb("!");
                        dk6Var2 = fnbVar;
                        i2 = 0;
                    }
                }
                if (dk6Var2 != null) {
                    dk6Var4 = dk6Var2;
                    if (dk6Var4 != null) {
                        h(null);
                        dk6 dk6Var9 = (dk6) dk6Var.c;
                        dk6 dk6Var10 = (dk6) dk6Var.d;
                        if (dk6Var9 == dk6Var10) {
                            return;
                        }
                        f(dk6Var9, dk6Var10);
                        return;
                    }
                    dk6Var.b(dk6Var4);
                    i4 = i2;
                    fnbVar3 = null;
                } else {
                    this.f++;
                    fnbVar3 = new fnb(String.valueOf(g));
                }
            }
            dk6Var4 = fnbVar3;
            if (dk6Var4 != null) {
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

    public final void h(xe3 xe3Var) {
        boolean z;
        dk6 dk6Var;
        HashMap hashMap = new HashMap();
        xe3 xe3Var2 = this.g;
        while (xe3Var2 != null) {
            xe3 xe3Var3 = xe3Var2.e;
            if (xe3Var3 == xe3Var) {
                break;
            } else {
                xe3Var2 = xe3Var3;
            }
        }
        while (xe3Var2 != null) {
            fnb fnbVar = xe3Var2.a;
            char c = xe3Var2.b;
            ye3 ye3Var = (ye3) this.c.get(Character.valueOf(c));
            if (!xe3Var2.d || ye3Var == null) {
                xe3Var2 = xe3Var2.f;
            } else {
                char e = ye3Var.e();
                xe3 xe3Var4 = xe3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    xe3Var4 = xe3Var4.e;
                    if (xe3Var4 == null || xe3Var4 == xe3Var || xe3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (xe3Var4.c && xe3Var4.b == e) {
                        i2 = ye3Var.d(xe3Var4, xe3Var2);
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
                    fnb fnbVar2 = xe3Var4.a;
                    xe3Var4.g -= i2;
                    xe3Var2.g -= i2;
                    fnbVar2.g = ks2.n(i2, 0, fnbVar2.g);
                    fnbVar.g = ks2.n(i2, 0, fnbVar.g);
                    xe3 xe3Var5 = xe3Var2.e;
                    while (xe3Var5 != null && xe3Var5 != xe3Var4) {
                        xe3 xe3Var6 = xe3Var5.e;
                        i(xe3Var5);
                        xe3Var5 = xe3Var6;
                    }
                    if (fnbVar2 != fnbVar && (dk6Var = (dk6) fnbVar2.f) != fnbVar) {
                        f(dk6Var, (dk6) fnbVar.e);
                    }
                    ye3Var.a(fnbVar2, fnbVar, i2);
                    if (xe3Var4.g == 0) {
                        xe3Var4.a.g();
                        i(xe3Var4);
                    }
                    if (xe3Var2.g == 0) {
                        xe3 xe3Var7 = xe3Var2.f;
                        fnbVar.g();
                        i(xe3Var2);
                        xe3Var2 = xe3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), xe3Var2.e);
                        if (!xe3Var2.c) {
                            i(xe3Var2);
                        }
                    }
                    xe3Var2 = xe3Var2.f;
                }
            }
        }
        while (true) {
            xe3 xe3Var8 = this.g;
            if (xe3Var8 == null || xe3Var8 == xe3Var) {
                return;
            } else {
                i(xe3Var8);
            }
        }
    }

    public final void i(xe3 xe3Var) {
        xe3 xe3Var2 = xe3Var.e;
        if (xe3Var2 != null) {
            xe3Var2.f = xe3Var.f;
        }
        xe3 xe3Var3 = xe3Var.f;
        if (xe3Var3 == null) {
            this.g = xe3Var2;
        } else {
            xe3Var3.e = xe3Var2;
        }
    }
}
