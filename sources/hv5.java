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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hv5 implements fv5 {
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
    public final it4 d;
    public String e;
    public int f;
    public xg3 g;
    public j01 h;

    public hv5(it4 it4Var) {
        ArrayList arrayList = (ArrayList) it4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new iy((byte) 0), new iy((byte) 1)), hashMap);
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
        this.d = it4Var;
    }

    public static void b(char c, yg3 yg3Var, HashMap hashMap) {
        if (((yg3) hashMap.put(Character.valueOf(c), yg3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        rya ryaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            yg3 yg3Var = (yg3) it.next();
            char e = yg3Var.e();
            char b = yg3Var.b();
            if (e == b) {
                yg3 yg3Var2 = (yg3) hashMap.get(Character.valueOf(e));
                if (yg3Var2 == null || yg3Var2.e() != yg3Var2.b()) {
                    b(e, yg3Var, hashMap);
                } else {
                    if (yg3Var2 instanceof rya) {
                        ryaVar = (rya) yg3Var2;
                    } else {
                        rya ryaVar2 = new rya(e);
                        ryaVar2.f(yg3Var2);
                        ryaVar = ryaVar2;
                    }
                    ryaVar.f(yg3Var);
                    hashMap.put(Character.valueOf(e), ryaVar);
                }
            } else {
                b(e, yg3Var, hashMap);
                b(b, yg3Var, hashMap);
            }
        }
    }

    public static void e(zsb zsbVar, zsb zsbVar2, int i2) {
        if (zsbVar == null || zsbVar2 == null || zsbVar == zsbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(zsbVar.g);
        uo6 uo6Var = (uo6) zsbVar.f;
        uo6 uo6Var2 = (uo6) zsbVar2.f;
        while (uo6Var != uo6Var2) {
            sb.append(((zsb) uo6Var).g);
            uo6 uo6Var3 = (uo6) uo6Var.f;
            uo6Var.g();
            uo6Var = uo6Var3;
        }
        zsbVar.g = sb.toString();
    }

    public static void f(uo6 uo6Var, uo6 uo6Var2) {
        zsb zsbVar = null;
        zsb zsbVar2 = null;
        int i2 = 0;
        while (uo6Var != null) {
            if (uo6Var instanceof zsb) {
                zsbVar2 = (zsb) uo6Var;
                if (zsbVar == null) {
                    zsbVar = zsbVar2;
                }
                i2 = zsbVar2.g.length() + i2;
            } else {
                e(zsbVar, zsbVar2, i2);
                zsbVar = null;
                zsbVar2 = null;
                i2 = 0;
            }
            if (uo6Var == uo6Var2) {
                break;
            } else {
                uo6Var = (uo6) uo6Var.f;
            }
        }
        e(zsbVar, zsbVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [zsb] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [zsb] */
    /* JADX WARN: Type inference failed for: r2v55, types: [z44] */
    /* JADX WARN: Type inference failed for: r2v60, types: [zsb] */
    /* JADX WARN: Type inference failed for: r2v61, types: [qr5, uo6] */
    /* JADX WARN: Type inference failed for: r2v87, types: [qr5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [qr5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [wl2] */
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
    @Override // fv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, uo6 uo6Var) {
        int i2;
        z44 z44Var;
        uo6 uo6Var2;
        ?? zsbVar;
        zsb zsbVar2;
        byte b;
        qr5 qr5Var;
        String d;
        uo6 uo6Var3;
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
        zsb zsbVar3 = null;
        this.g = null;
        this.h = null;
        uo6 uo6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (uo6Var4 instanceof zsb) {
                        zsb zsbVar4 = (zsb) uo6Var4;
                        if (zsbVar4.g.endsWith(" ")) {
                            String str4 = zsbVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                zsbVar4.g = ku2.m(end, 0, str4);
                            }
                            z44Var = end >= 2 ? new z44((byte) 1) : new z44((byte) 2);
                            uo6Var2 = z44Var;
                        }
                    }
                    i2 = 0;
                    z44Var = new z44((byte) 2);
                    uo6Var2 = z44Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            zsbVar2 = new zsb(pn5.a(d2));
                            uo6Var2 = zsbVar2;
                        }
                        uo6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case ru7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    zsb zsbVar5 = new zsb("[");
                                    j01 j01Var = this.h;
                                    j01 j01Var2 = new j01(zsbVar5, i5, j01Var, this.g, false);
                                    if (j01Var != null) {
                                        j01Var.d = true;
                                    }
                                    this.h = j01Var2;
                                    uo6Var2 = zsbVar5;
                                    break;
                                case ru7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        zsbVar = new z44((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                zsb zsbVar6 = new zsb(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                uo6Var2 = zsbVar6;
                                                break;
                                            }
                                        }
                                        zsbVar = new zsb("\\");
                                    }
                                    uo6Var2 = zsbVar;
                                    break;
                                case ru7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    j01 j01Var3 = this.h;
                                    if (j01Var3 == null) {
                                        uo6Var3 = new zsb("]");
                                        break;
                                    } else {
                                        zsb zsbVar7 = (zsb) j01Var3.e;
                                        boolean z2 = j01Var3.a;
                                        if (!j01Var3.c) {
                                            this.h = (j01) j01Var3.f;
                                            uo6Var3 = new zsb("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = p1f.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = d74.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = p1f.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = d74.a(substring2);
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
                                                            int b2 = p1f.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !j01Var3.d ? this.e.substring(j01Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = d74.a;
                                                            ac6 ac6Var = (ac6) ((Map) this.d.c).get(d74.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (ac6Var != null) {
                                                                str2 = ac6Var.h;
                                                                str3 = ac6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (j01) this.h.f;
                                                        zsbVar = new zsb("]");
                                                    } else {
                                                        zsbVar = z2 ? new qr5(str2, str3, (byte) 0) : new qr5(str2, str3, (byte) 1);
                                                        uo6 uo6Var5 = (uo6) zsbVar7.f;
                                                        while (uo6Var5 != null) {
                                                            uo6 uo6Var6 = (uo6) uo6Var5.f;
                                                            zsbVar.b(uo6Var5);
                                                            uo6Var5 = uo6Var6;
                                                        }
                                                        h((xg3) j01Var3.g);
                                                        uo6 uo6Var7 = (uo6) zsbVar.c;
                                                        uo6 uo6Var8 = (uo6) zsbVar.d;
                                                        if (uo6Var7 != uo6Var8) {
                                                            f(uo6Var7, uo6Var8);
                                                        }
                                                        zsbVar7.g();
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
                                                    uo6Var2 = zsbVar;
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
                                            uo6Var2 = zsbVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        yg3 yg3Var = (yg3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < yg3Var.c()) {
                                            this.f = i15;
                                            r9 = zsbVar3;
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
                                                int i20 = (i17 == 0 || g != yg3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != yg3Var.b()) ? i4 : 1;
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
                                            zsb zsbVar8 = new zsb(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            xg3 xg3Var = this.g;
                                            xg3 xg3Var2 = new xg3(zsbVar8, g, z3, z4, xg3Var);
                                            this.g = xg3Var2;
                                            xg3Var2.g = i22;
                                            xg3Var2.h = i22;
                                            if (xg3Var != null) {
                                                xg3Var.f = xg3Var2;
                                            }
                                            uo6Var2 = zsbVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        uo6Var2 = zsbVar3;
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
                                            uo6Var2 = new zsb(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        uo6Var2 = zsbVar3;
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
                                        zsbVar2 = new zsb(d3);
                                        uo6Var2 = zsbVar2;
                                    }
                                } while (!d.equals(d3));
                                wl2 wl2Var = new wl2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (n4f.b(' ', replace, 0, length2) != length2) {
                                        replace = ku2.m(1, 1, replace);
                                    }
                                }
                                wl2Var.h = replace;
                                uo6Var3 = wl2Var;
                            }
                            uo6Var2 = null;
                        }
                        uo6Var2 = uo6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String m2 = ku2.m(1, 1, d4);
                            qr5Var = new qr5("mailto:".concat(m2), null, (byte) 1);
                            qr5Var.b(new zsb(m2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String m3 = ku2.m(1, 1, d5);
                                qr5Var = new qr5(m3, null, (byte) 1);
                                qr5Var.b(new zsb(m3));
                            } else {
                                uo6Var2 = null;
                                if (uo6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? wl2Var2 = new wl2(b);
                                        wl2Var2.h = d6;
                                        zsbVar2 = wl2Var2;
                                        uo6Var2 = zsbVar2;
                                    }
                                    uo6Var2 = null;
                                }
                            }
                        }
                        uo6Var2 = qr5Var;
                        if (uo6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        zsb zsbVar9 = new zsb("![");
                        j01 j01Var5 = this.h;
                        j01 j01Var6 = new j01(zsbVar9, i28, j01Var5, this.g, true);
                        if (j01Var5 != null) {
                            j01Var5.d = true;
                        }
                        this.h = j01Var6;
                        uo6Var2 = zsbVar9;
                        i2 = 0;
                    } else {
                        zsbVar = new zsb("!");
                        uo6Var2 = zsbVar;
                        i2 = 0;
                    }
                }
                if (uo6Var2 != null) {
                    uo6Var4 = uo6Var2;
                    if (uo6Var4 != null) {
                        h(null);
                        uo6 uo6Var9 = (uo6) uo6Var.c;
                        uo6 uo6Var10 = (uo6) uo6Var.d;
                        if (uo6Var9 == uo6Var10) {
                            return;
                        }
                        f(uo6Var9, uo6Var10);
                        return;
                    }
                    uo6Var.b(uo6Var4);
                    i4 = i2;
                    zsbVar3 = null;
                } else {
                    this.f++;
                    zsbVar3 = new zsb(String.valueOf(g));
                }
            }
            uo6Var4 = zsbVar3;
            if (uo6Var4 != null) {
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

    public final void h(xg3 xg3Var) {
        boolean z;
        uo6 uo6Var;
        HashMap hashMap = new HashMap();
        xg3 xg3Var2 = this.g;
        while (xg3Var2 != null) {
            xg3 xg3Var3 = xg3Var2.e;
            if (xg3Var3 == xg3Var) {
                break;
            } else {
                xg3Var2 = xg3Var3;
            }
        }
        while (xg3Var2 != null) {
            zsb zsbVar = xg3Var2.a;
            char c = xg3Var2.b;
            yg3 yg3Var = (yg3) this.c.get(Character.valueOf(c));
            if (!xg3Var2.d || yg3Var == null) {
                xg3Var2 = xg3Var2.f;
            } else {
                char e = yg3Var.e();
                xg3 xg3Var4 = xg3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    xg3Var4 = xg3Var4.e;
                    if (xg3Var4 == null || xg3Var4 == xg3Var || xg3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (xg3Var4.c && xg3Var4.b == e) {
                        i2 = yg3Var.d(xg3Var4, xg3Var2);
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
                    zsb zsbVar2 = xg3Var4.a;
                    xg3Var4.g -= i2;
                    xg3Var2.g -= i2;
                    zsbVar2.g = ku2.m(i2, 0, zsbVar2.g);
                    zsbVar.g = ku2.m(i2, 0, zsbVar.g);
                    xg3 xg3Var5 = xg3Var2.e;
                    while (xg3Var5 != null && xg3Var5 != xg3Var4) {
                        xg3 xg3Var6 = xg3Var5.e;
                        i(xg3Var5);
                        xg3Var5 = xg3Var6;
                    }
                    if (zsbVar2 != zsbVar && (uo6Var = (uo6) zsbVar2.f) != zsbVar) {
                        f(uo6Var, (uo6) zsbVar.e);
                    }
                    yg3Var.a(zsbVar2, zsbVar, i2);
                    if (xg3Var4.g == 0) {
                        xg3Var4.a.g();
                        i(xg3Var4);
                    }
                    if (xg3Var2.g == 0) {
                        xg3 xg3Var7 = xg3Var2.f;
                        zsbVar.g();
                        i(xg3Var2);
                        xg3Var2 = xg3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), xg3Var2.e);
                        if (!xg3Var2.c) {
                            i(xg3Var2);
                        }
                    }
                    xg3Var2 = xg3Var2.f;
                }
            }
        }
        while (true) {
            xg3 xg3Var8 = this.g;
            if (xg3Var8 == null || xg3Var8 == xg3Var) {
                return;
            } else {
                i(xg3Var8);
            }
        }
    }

    public final void i(xg3 xg3Var) {
        xg3 xg3Var2 = xg3Var.e;
        if (xg3Var2 != null) {
            xg3Var2.f = xg3Var.f;
        }
        xg3 xg3Var3 = xg3Var.f;
        if (xg3Var3 == null) {
            this.g = xg3Var2;
        } else {
            xg3Var3.e = xg3Var2;
        }
    }
}
