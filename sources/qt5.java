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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qt5 implements ot5 {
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
    public final up4 d;
    public String e;
    public int f;
    public og3 g;
    public zz0 h;

    public qt5(up4 up4Var) {
        ArrayList arrayList = (ArrayList) up4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new yx((byte) 0), new yx((byte) 1)), hashMap);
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
        this.d = up4Var;
    }

    public static void b(char c, pg3 pg3Var, HashMap hashMap) {
        if (((pg3) hashMap.put(Character.valueOf(c), pg3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        fwa fwaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pg3 pg3Var = (pg3) it.next();
            char e = pg3Var.e();
            char b = pg3Var.b();
            if (e == b) {
                pg3 pg3Var2 = (pg3) hashMap.get(Character.valueOf(e));
                if (pg3Var2 == null || pg3Var2.e() != pg3Var2.b()) {
                    b(e, pg3Var, hashMap);
                } else {
                    if (pg3Var2 instanceof fwa) {
                        fwaVar = (fwa) pg3Var2;
                    } else {
                        fwa fwaVar2 = new fwa(e);
                        fwaVar2.f(pg3Var2);
                        fwaVar = fwaVar2;
                    }
                    fwaVar.f(pg3Var);
                    hashMap.put(Character.valueOf(e), fwaVar);
                }
            } else {
                b(e, pg3Var, hashMap);
                b(b, pg3Var, hashMap);
            }
        }
    }

    public static void e(oqb oqbVar, oqb oqbVar2, int i2) {
        if (oqbVar == null || oqbVar2 == null || oqbVar == oqbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(oqbVar.g);
        zm6 zm6Var = (zm6) oqbVar.f;
        zm6 zm6Var2 = (zm6) oqbVar2.f;
        while (zm6Var != zm6Var2) {
            sb.append(((oqb) zm6Var).g);
            zm6 zm6Var3 = (zm6) zm6Var.f;
            zm6Var.g();
            zm6Var = zm6Var3;
        }
        oqbVar.g = sb.toString();
    }

    public static void f(zm6 zm6Var, zm6 zm6Var2) {
        oqb oqbVar = null;
        oqb oqbVar2 = null;
        int i2 = 0;
        while (zm6Var != null) {
            if (zm6Var instanceof oqb) {
                oqbVar2 = (oqb) zm6Var;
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
            if (zm6Var == zm6Var2) {
                break;
            } else {
                zm6Var = (zm6) zm6Var.f;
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
    /* JADX WARN: Type inference failed for: r2v55, types: [t44] */
    /* JADX WARN: Type inference failed for: r2v60, types: [oqb] */
    /* JADX WARN: Type inference failed for: r2v61, types: [zm6, zp5] */
    /* JADX WARN: Type inference failed for: r2v87, types: [zp5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [zp5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [ol2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [w02] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // ot5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, zm6 zm6Var) {
        int i2;
        t44 t44Var;
        zm6 zm6Var2;
        ?? oqbVar;
        oqb oqbVar2;
        byte b;
        zp5 zp5Var;
        String d;
        zm6 zm6Var3;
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
        zm6 zm6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (zm6Var4 instanceof oqb) {
                        oqb oqbVar4 = (oqb) zm6Var4;
                        if (oqbVar4.g.endsWith(" ")) {
                            String str4 = oqbVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                oqbVar4.g = zt2.m(end, 0, str4);
                            }
                            t44Var = end >= 2 ? new t44((byte) 1) : new t44((byte) 2);
                            zm6Var2 = t44Var;
                        }
                    }
                    i2 = 0;
                    t44Var = new t44((byte) 2);
                    zm6Var2 = t44Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            oqbVar2 = new oqb(zl5.a(d2));
                            zm6Var2 = oqbVar2;
                        }
                        zm6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case es7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    oqb oqbVar5 = new oqb("[");
                                    zz0 zz0Var = this.h;
                                    zz0 zz0Var2 = new zz0(oqbVar5, i5, zz0Var, this.g, false);
                                    if (zz0Var != null) {
                                        zz0Var.d = true;
                                    }
                                    this.h = zz0Var2;
                                    zm6Var2 = oqbVar5;
                                    break;
                                case es7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        oqbVar = new t44((byte) 1);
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
                                                zm6Var2 = oqbVar6;
                                                break;
                                            }
                                        }
                                        oqbVar = new oqb("\\");
                                    }
                                    zm6Var2 = oqbVar;
                                    break;
                                case es7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    zz0 zz0Var3 = this.h;
                                    if (zz0Var3 == null) {
                                        zm6Var3 = new oqb("]");
                                        break;
                                    } else {
                                        oqb oqbVar7 = (oqb) zz0Var3.e;
                                        boolean z2 = zz0Var3.a;
                                        if (!zz0Var3.c) {
                                            this.h = (zz0) zz0Var3.f;
                                            zm6Var3 = new oqb("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = gze.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = x64.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = gze.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = x64.a(substring2);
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
                                                            int b2 = gze.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !zz0Var3.d ? this.e.substring(zz0Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = x64.a;
                                                            ha6 ha6Var = (ha6) ((Map) this.d.c).get(x64.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (ha6Var != null) {
                                                                str2 = ha6Var.h;
                                                                str3 = ha6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (zz0) this.h.f;
                                                        oqbVar = new oqb("]");
                                                    } else {
                                                        oqbVar = z2 ? new zp5(str2, str3, (byte) 0) : new zp5(str2, str3, (byte) 1);
                                                        zm6 zm6Var5 = (zm6) oqbVar7.f;
                                                        while (zm6Var5 != null) {
                                                            zm6 zm6Var6 = (zm6) zm6Var5.f;
                                                            oqbVar.b(zm6Var5);
                                                            zm6Var5 = zm6Var6;
                                                        }
                                                        h((og3) zz0Var3.g);
                                                        zm6 zm6Var7 = (zm6) oqbVar.c;
                                                        zm6 zm6Var8 = (zm6) oqbVar.d;
                                                        if (zm6Var7 != zm6Var8) {
                                                            f(zm6Var7, zm6Var8);
                                                        }
                                                        oqbVar7.g();
                                                        zz0 zz0Var4 = (zz0) this.h.f;
                                                        this.h = zz0Var4;
                                                        if (!z2) {
                                                            while (zz0Var4 != null) {
                                                                if (!zz0Var4.a) {
                                                                    zz0Var4.c = false;
                                                                }
                                                                zz0Var4 = (zz0) zz0Var4.f;
                                                            }
                                                        }
                                                    }
                                                    zm6Var2 = oqbVar;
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
                                            zm6Var2 = oqbVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        pg3 pg3Var = (pg3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < pg3Var.c()) {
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
                                                int i20 = (i17 == 0 || g != pg3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != pg3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new w02(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            oqb oqbVar8 = new oqb(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            og3 og3Var = this.g;
                                            og3 og3Var2 = new og3(oqbVar8, g, z3, z4, og3Var);
                                            this.g = og3Var2;
                                            og3Var2.g = i22;
                                            og3Var2.h = i22;
                                            if (og3Var != null) {
                                                og3Var.f = og3Var2;
                                            }
                                            zm6Var2 = oqbVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        zm6Var2 = oqbVar3;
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
                                            zm6Var2 = new oqb(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        zm6Var2 = oqbVar3;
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
                                        zm6Var2 = oqbVar2;
                                    }
                                } while (!d.equals(d3));
                                ol2 ol2Var = new ol2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (z1f.b(' ', replace, 0, length2) != length2) {
                                        replace = zt2.m(1, 1, replace);
                                    }
                                }
                                ol2Var.h = replace;
                                zm6Var3 = ol2Var;
                            }
                            zm6Var2 = null;
                        }
                        zm6Var2 = zm6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String m2 = zt2.m(1, 1, d4);
                            zp5Var = new zp5("mailto:".concat(m2), null, (byte) 1);
                            zp5Var.b(new oqb(m2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String m3 = zt2.m(1, 1, d5);
                                zp5Var = new zp5(m3, null, (byte) 1);
                                zp5Var.b(new oqb(m3));
                            } else {
                                zm6Var2 = null;
                                if (zm6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? ol2Var2 = new ol2(b);
                                        ol2Var2.h = d6;
                                        oqbVar2 = ol2Var2;
                                        zm6Var2 = oqbVar2;
                                    }
                                    zm6Var2 = null;
                                }
                            }
                        }
                        zm6Var2 = zp5Var;
                        if (zm6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        oqb oqbVar9 = new oqb("![");
                        zz0 zz0Var5 = this.h;
                        zz0 zz0Var6 = new zz0(oqbVar9, i28, zz0Var5, this.g, true);
                        if (zz0Var5 != null) {
                            zz0Var5.d = true;
                        }
                        this.h = zz0Var6;
                        zm6Var2 = oqbVar9;
                        i2 = 0;
                    } else {
                        oqbVar = new oqb("!");
                        zm6Var2 = oqbVar;
                        i2 = 0;
                    }
                }
                if (zm6Var2 != null) {
                    zm6Var4 = zm6Var2;
                    if (zm6Var4 != null) {
                        h(null);
                        zm6 zm6Var9 = (zm6) zm6Var.c;
                        zm6 zm6Var10 = (zm6) zm6Var.d;
                        if (zm6Var9 == zm6Var10) {
                            return;
                        }
                        f(zm6Var9, zm6Var10);
                        return;
                    }
                    zm6Var.b(zm6Var4);
                    i4 = i2;
                    oqbVar3 = null;
                } else {
                    this.f++;
                    oqbVar3 = new oqb(String.valueOf(g));
                }
            }
            zm6Var4 = oqbVar3;
            if (zm6Var4 != null) {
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

    public final void h(og3 og3Var) {
        boolean z;
        zm6 zm6Var;
        HashMap hashMap = new HashMap();
        og3 og3Var2 = this.g;
        while (og3Var2 != null) {
            og3 og3Var3 = og3Var2.e;
            if (og3Var3 == og3Var) {
                break;
            } else {
                og3Var2 = og3Var3;
            }
        }
        while (og3Var2 != null) {
            oqb oqbVar = og3Var2.a;
            char c = og3Var2.b;
            pg3 pg3Var = (pg3) this.c.get(Character.valueOf(c));
            if (!og3Var2.d || pg3Var == null) {
                og3Var2 = og3Var2.f;
            } else {
                char e = pg3Var.e();
                og3 og3Var4 = og3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    og3Var4 = og3Var4.e;
                    if (og3Var4 == null || og3Var4 == og3Var || og3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (og3Var4.c && og3Var4.b == e) {
                        i2 = pg3Var.d(og3Var4, og3Var2);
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
                    oqb oqbVar2 = og3Var4.a;
                    og3Var4.g -= i2;
                    og3Var2.g -= i2;
                    oqbVar2.g = zt2.m(i2, 0, oqbVar2.g);
                    oqbVar.g = zt2.m(i2, 0, oqbVar.g);
                    og3 og3Var5 = og3Var2.e;
                    while (og3Var5 != null && og3Var5 != og3Var4) {
                        og3 og3Var6 = og3Var5.e;
                        i(og3Var5);
                        og3Var5 = og3Var6;
                    }
                    if (oqbVar2 != oqbVar && (zm6Var = (zm6) oqbVar2.f) != oqbVar) {
                        f(zm6Var, (zm6) oqbVar.e);
                    }
                    pg3Var.a(oqbVar2, oqbVar, i2);
                    if (og3Var4.g == 0) {
                        og3Var4.a.g();
                        i(og3Var4);
                    }
                    if (og3Var2.g == 0) {
                        og3 og3Var7 = og3Var2.f;
                        oqbVar.g();
                        i(og3Var2);
                        og3Var2 = og3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), og3Var2.e);
                        if (!og3Var2.c) {
                            i(og3Var2);
                        }
                    }
                    og3Var2 = og3Var2.f;
                }
            }
        }
        while (true) {
            og3 og3Var8 = this.g;
            if (og3Var8 == null || og3Var8 == og3Var) {
                return;
            } else {
                i(og3Var8);
            }
        }
    }

    public final void i(og3 og3Var) {
        og3 og3Var2 = og3Var.e;
        if (og3Var2 != null) {
            og3Var2.f = og3Var.f;
        }
        og3 og3Var3 = og3Var.f;
        if (og3Var3 == null) {
            this.g = og3Var2;
        } else {
            og3Var3.e = og3Var2;
        }
    }
}
