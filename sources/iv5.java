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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class iv5 implements gv5 {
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
    public final kt4 d;
    public String e;
    public int f;
    public yg3 g;
    public j01 h;

    public iv5(kt4 kt4Var) {
        ArrayList arrayList = (ArrayList) kt4Var.b;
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
        this.d = kt4Var;
    }

    public static void b(char c, zg3 zg3Var, HashMap hashMap) {
        if (((zg3) hashMap.put(Character.valueOf(c), zg3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        xya xyaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zg3 zg3Var = (zg3) it.next();
            char e = zg3Var.e();
            char b = zg3Var.b();
            if (e == b) {
                zg3 zg3Var2 = (zg3) hashMap.get(Character.valueOf(e));
                if (zg3Var2 == null || zg3Var2.e() != zg3Var2.b()) {
                    b(e, zg3Var, hashMap);
                } else {
                    if (zg3Var2 instanceof xya) {
                        xyaVar = (xya) zg3Var2;
                    } else {
                        xya xyaVar2 = new xya(e);
                        xyaVar2.f(zg3Var2);
                        xyaVar = xyaVar2;
                    }
                    xyaVar.f(zg3Var);
                    hashMap.put(Character.valueOf(e), xyaVar);
                }
            } else {
                b(e, zg3Var, hashMap);
                b(b, zg3Var, hashMap);
            }
        }
    }

    public static void e(etb etbVar, etb etbVar2, int i2) {
        if (etbVar == null || etbVar2 == null || etbVar == etbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(etbVar.g);
        vo6 vo6Var = (vo6) etbVar.f;
        vo6 vo6Var2 = (vo6) etbVar2.f;
        while (vo6Var != vo6Var2) {
            sb.append(((etb) vo6Var).g);
            vo6 vo6Var3 = (vo6) vo6Var.f;
            vo6Var.g();
            vo6Var = vo6Var3;
        }
        etbVar.g = sb.toString();
    }

    public static void f(vo6 vo6Var, vo6 vo6Var2) {
        etb etbVar = null;
        etb etbVar2 = null;
        int i2 = 0;
        while (vo6Var != null) {
            if (vo6Var instanceof etb) {
                etbVar2 = (etb) vo6Var;
                if (etbVar == null) {
                    etbVar = etbVar2;
                }
                i2 = etbVar2.g.length() + i2;
            } else {
                e(etbVar, etbVar2, i2);
                etbVar = null;
                etbVar2 = null;
                i2 = 0;
            }
            if (vo6Var == vo6Var2) {
                break;
            } else {
                vo6Var = (vo6) vo6Var.f;
            }
        }
        e(etbVar, etbVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [etb] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [etb] */
    /* JADX WARN: Type inference failed for: r2v55, types: [b54] */
    /* JADX WARN: Type inference failed for: r2v60, types: [etb] */
    /* JADX WARN: Type inference failed for: r2v61, types: [rr5, vo6] */
    /* JADX WARN: Type inference failed for: r2v87, types: [rr5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [rr5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [wl2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [e12] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // gv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, vo6 vo6Var) {
        int i2;
        b54 b54Var;
        vo6 vo6Var2;
        ?? etbVar;
        etb etbVar2;
        byte b;
        rr5 rr5Var;
        String d;
        vo6 vo6Var3;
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
        etb etbVar3 = null;
        this.g = null;
        this.h = null;
        vo6 vo6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (vo6Var4 instanceof etb) {
                        etb etbVar4 = (etb) vo6Var4;
                        if (etbVar4.g.endsWith(" ")) {
                            String str4 = etbVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                etbVar4.g = lu2.m(end, 0, str4);
                            }
                            b54Var = end >= 2 ? new b54((byte) 1) : new b54((byte) 2);
                            vo6Var2 = b54Var;
                        }
                    }
                    i2 = 0;
                    b54Var = new b54((byte) 2);
                    vo6Var2 = b54Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            etbVar2 = new etb(qn5.a(d2));
                            vo6Var2 = etbVar2;
                        }
                        vo6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case dv7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    etb etbVar5 = new etb("[");
                                    j01 j01Var = this.h;
                                    j01 j01Var2 = new j01(etbVar5, i5, j01Var, this.g, false);
                                    if (j01Var != null) {
                                        j01Var.d = true;
                                    }
                                    this.h = j01Var2;
                                    vo6Var2 = etbVar5;
                                    break;
                                case dv7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        etbVar = new b54((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                etb etbVar6 = new etb(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                vo6Var2 = etbVar6;
                                                break;
                                            }
                                        }
                                        etbVar = new etb("\\");
                                    }
                                    vo6Var2 = etbVar;
                                    break;
                                case dv7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    j01 j01Var3 = this.h;
                                    if (j01Var3 == null) {
                                        vo6Var3 = new etb("]");
                                        break;
                                    } else {
                                        etb etbVar7 = (etb) j01Var3.e;
                                        boolean z2 = j01Var3.a;
                                        if (!j01Var3.c) {
                                            this.h = (j01) j01Var3.f;
                                            vo6Var3 = new etb("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = y1f.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = e74.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = y1f.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = e74.a(substring2);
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
                                                            int b2 = y1f.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !j01Var3.d ? this.e.substring(j01Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = e74.a;
                                                            bc6 bc6Var = (bc6) ((Map) this.d.c).get(e74.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (bc6Var != null) {
                                                                str2 = bc6Var.h;
                                                                str3 = bc6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (j01) this.h.f;
                                                        etbVar = new etb("]");
                                                    } else {
                                                        etbVar = z2 ? new rr5(str2, str3, (byte) 0) : new rr5(str2, str3, (byte) 1);
                                                        vo6 vo6Var5 = (vo6) etbVar7.f;
                                                        while (vo6Var5 != null) {
                                                            vo6 vo6Var6 = (vo6) vo6Var5.f;
                                                            etbVar.b(vo6Var5);
                                                            vo6Var5 = vo6Var6;
                                                        }
                                                        h((yg3) j01Var3.g);
                                                        vo6 vo6Var7 = (vo6) etbVar.c;
                                                        vo6 vo6Var8 = (vo6) etbVar.d;
                                                        if (vo6Var7 != vo6Var8) {
                                                            f(vo6Var7, vo6Var8);
                                                        }
                                                        etbVar7.g();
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
                                                    vo6Var2 = etbVar;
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
                                            vo6Var2 = etbVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        zg3 zg3Var = (zg3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < zg3Var.c()) {
                                            this.f = i15;
                                            r9 = etbVar3;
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
                                                int i20 = (i17 == 0 || g != zg3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != zg3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new e12(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            etb etbVar8 = new etb(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            yg3 yg3Var = this.g;
                                            yg3 yg3Var2 = new yg3(etbVar8, g, z3, z4, yg3Var);
                                            this.g = yg3Var2;
                                            yg3Var2.g = i22;
                                            yg3Var2.h = i22;
                                            if (yg3Var != null) {
                                                yg3Var.f = yg3Var2;
                                            }
                                            vo6Var2 = etbVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        vo6Var2 = etbVar3;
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
                                            vo6Var2 = new etb(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        vo6Var2 = etbVar3;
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
                                        etbVar2 = new etb(d3);
                                        vo6Var2 = etbVar2;
                                    }
                                } while (!d.equals(d3));
                                wl2 wl2Var = new wl2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (w4f.b(' ', replace, 0, length2) != length2) {
                                        replace = lu2.m(1, 1, replace);
                                    }
                                }
                                wl2Var.h = replace;
                                vo6Var3 = wl2Var;
                            }
                            vo6Var2 = null;
                        }
                        vo6Var2 = vo6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String m2 = lu2.m(1, 1, d4);
                            rr5Var = new rr5("mailto:".concat(m2), null, (byte) 1);
                            rr5Var.b(new etb(m2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String m3 = lu2.m(1, 1, d5);
                                rr5Var = new rr5(m3, null, (byte) 1);
                                rr5Var.b(new etb(m3));
                            } else {
                                vo6Var2 = null;
                                if (vo6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? wl2Var2 = new wl2(b);
                                        wl2Var2.h = d6;
                                        etbVar2 = wl2Var2;
                                        vo6Var2 = etbVar2;
                                    }
                                    vo6Var2 = null;
                                }
                            }
                        }
                        vo6Var2 = rr5Var;
                        if (vo6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        etb etbVar9 = new etb("![");
                        j01 j01Var5 = this.h;
                        j01 j01Var6 = new j01(etbVar9, i28, j01Var5, this.g, true);
                        if (j01Var5 != null) {
                            j01Var5.d = true;
                        }
                        this.h = j01Var6;
                        vo6Var2 = etbVar9;
                        i2 = 0;
                    } else {
                        etbVar = new etb("!");
                        vo6Var2 = etbVar;
                        i2 = 0;
                    }
                }
                if (vo6Var2 != null) {
                    vo6Var4 = vo6Var2;
                    if (vo6Var4 != null) {
                        h(null);
                        vo6 vo6Var9 = (vo6) vo6Var.c;
                        vo6 vo6Var10 = (vo6) vo6Var.d;
                        if (vo6Var9 == vo6Var10) {
                            return;
                        }
                        f(vo6Var9, vo6Var10);
                        return;
                    }
                    vo6Var.b(vo6Var4);
                    i4 = i2;
                    etbVar3 = null;
                } else {
                    this.f++;
                    etbVar3 = new etb(String.valueOf(g));
                }
            }
            vo6Var4 = etbVar3;
            if (vo6Var4 != null) {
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

    public final void h(yg3 yg3Var) {
        boolean z;
        vo6 vo6Var;
        HashMap hashMap = new HashMap();
        yg3 yg3Var2 = this.g;
        while (yg3Var2 != null) {
            yg3 yg3Var3 = yg3Var2.e;
            if (yg3Var3 == yg3Var) {
                break;
            } else {
                yg3Var2 = yg3Var3;
            }
        }
        while (yg3Var2 != null) {
            etb etbVar = yg3Var2.a;
            char c = yg3Var2.b;
            zg3 zg3Var = (zg3) this.c.get(Character.valueOf(c));
            if (!yg3Var2.d || zg3Var == null) {
                yg3Var2 = yg3Var2.f;
            } else {
                char e = zg3Var.e();
                yg3 yg3Var4 = yg3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    yg3Var4 = yg3Var4.e;
                    if (yg3Var4 == null || yg3Var4 == yg3Var || yg3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (yg3Var4.c && yg3Var4.b == e) {
                        i2 = zg3Var.d(yg3Var4, yg3Var2);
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
                    etb etbVar2 = yg3Var4.a;
                    yg3Var4.g -= i2;
                    yg3Var2.g -= i2;
                    etbVar2.g = lu2.m(i2, 0, etbVar2.g);
                    etbVar.g = lu2.m(i2, 0, etbVar.g);
                    yg3 yg3Var5 = yg3Var2.e;
                    while (yg3Var5 != null && yg3Var5 != yg3Var4) {
                        yg3 yg3Var6 = yg3Var5.e;
                        i(yg3Var5);
                        yg3Var5 = yg3Var6;
                    }
                    if (etbVar2 != etbVar && (vo6Var = (vo6) etbVar2.f) != etbVar) {
                        f(vo6Var, (vo6) etbVar.e);
                    }
                    zg3Var.a(etbVar2, etbVar, i2);
                    if (yg3Var4.g == 0) {
                        yg3Var4.a.g();
                        i(yg3Var4);
                    }
                    if (yg3Var2.g == 0) {
                        yg3 yg3Var7 = yg3Var2.f;
                        etbVar.g();
                        i(yg3Var2);
                        yg3Var2 = yg3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), yg3Var2.e);
                        if (!yg3Var2.c) {
                            i(yg3Var2);
                        }
                    }
                    yg3Var2 = yg3Var2.f;
                }
            }
        }
        while (true) {
            yg3 yg3Var8 = this.g;
            if (yg3Var8 == null || yg3Var8 == yg3Var) {
                return;
            } else {
                i(yg3Var8);
            }
        }
    }

    public final void i(yg3 yg3Var) {
        yg3 yg3Var2 = yg3Var.e;
        if (yg3Var2 != null) {
            yg3Var2.f = yg3Var.f;
        }
        yg3 yg3Var3 = yg3Var.f;
        if (yg3Var3 == null) {
            this.g = yg3Var2;
        } else {
            yg3Var3.e = yg3Var2;
        }
    }
}
