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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nw5 implements lw5 {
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
    public final ey3 d;
    public String e;
    public int f;
    public ai3 g;
    public s01 h;

    public nw5(ey3 ey3Var) {
        ArrayList arrayList = (ArrayList) ey3Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new xy((byte) 0), new xy((byte) 1)), hashMap);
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
        this.d = ey3Var;
    }

    public static void b(char c, bi3 bi3Var, HashMap hashMap) {
        if (((bi3) hashMap.put(Character.valueOf(c), bi3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        k0b k0bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bi3 bi3Var = (bi3) it.next();
            char e = bi3Var.e();
            char b = bi3Var.b();
            if (e == b) {
                bi3 bi3Var2 = (bi3) hashMap.get(Character.valueOf(e));
                if (bi3Var2 == null || bi3Var2.e() != bi3Var2.b()) {
                    b(e, bi3Var, hashMap);
                } else {
                    if (bi3Var2 instanceof k0b) {
                        k0bVar = (k0b) bi3Var2;
                    } else {
                        k0b k0bVar2 = new k0b(e);
                        k0bVar2.f(bi3Var2);
                        k0bVar = k0bVar2;
                    }
                    k0bVar.f(bi3Var);
                    hashMap.put(Character.valueOf(e), k0bVar);
                }
            } else {
                b(e, bi3Var, hashMap);
                b(b, bi3Var, hashMap);
            }
        }
    }

    public static void e(nie nieVar, nie nieVar2, int i2) {
        if (nieVar == null || nieVar2 == null || nieVar == nieVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(nieVar.g);
        rq6 rq6Var = (rq6) nieVar.f;
        rq6 rq6Var2 = (rq6) nieVar2.f;
        while (rq6Var != rq6Var2) {
            sb.append(((nie) rq6Var).g);
            rq6 rq6Var3 = (rq6) rq6Var.f;
            rq6Var.g();
            rq6Var = rq6Var3;
        }
        nieVar.g = sb.toString();
    }

    public static void f(rq6 rq6Var, rq6 rq6Var2) {
        nie nieVar = null;
        nie nieVar2 = null;
        int i2 = 0;
        while (rq6Var != null) {
            if (rq6Var instanceof nie) {
                nieVar2 = (nie) rq6Var;
                if (nieVar == null) {
                    nieVar = nieVar2;
                }
                i2 = nieVar2.g.length() + i2;
            } else {
                e(nieVar, nieVar2, i2);
                nieVar = null;
                nieVar2 = null;
                i2 = 0;
            }
            if (rq6Var == rq6Var2) {
                break;
            } else {
                rq6Var = (rq6) rq6Var.f;
            }
        }
        e(nieVar, nieVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [nie] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [nie] */
    /* JADX WARN: Type inference failed for: r2v55, types: [v54] */
    /* JADX WARN: Type inference failed for: r2v60, types: [nie] */
    /* JADX WARN: Type inference failed for: r2v61, types: [rq6, ts5] */
    /* JADX WARN: Type inference failed for: r2v87, types: [ts5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [ts5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [sl2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [z02] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // lw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, rq6 rq6Var) {
        int i2;
        v54 v54Var;
        rq6 rq6Var2;
        ?? nieVar;
        nie nieVar2;
        byte b;
        ts5 ts5Var;
        String d;
        rq6 rq6Var3;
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
        nie nieVar3 = null;
        this.g = null;
        this.h = null;
        rq6 rq6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (rq6Var4 instanceof nie) {
                        nie nieVar4 = (nie) rq6Var4;
                        if (nieVar4.g.endsWith(" ")) {
                            String str4 = nieVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                nieVar4.g = eu2.n(end, 0, str4);
                            }
                            v54Var = end >= 2 ? new v54((byte) 1) : new v54((byte) 2);
                            rq6Var2 = v54Var;
                        }
                    }
                    i2 = 0;
                    v54Var = new v54((byte) 2);
                    rq6Var2 = v54Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            nieVar2 = new nie(so5.a(d2));
                            rq6Var2 = nieVar2;
                        }
                        rq6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case ex7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    nie nieVar5 = new nie("[");
                                    s01 s01Var = this.h;
                                    s01 s01Var2 = new s01(nieVar5, i5, s01Var, this.g, false);
                                    if (s01Var != null) {
                                        s01Var.d = true;
                                    }
                                    this.h = s01Var2;
                                    rq6Var2 = nieVar5;
                                    break;
                                case ex7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        nieVar = new v54((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                nie nieVar6 = new nie(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                rq6Var2 = nieVar6;
                                                break;
                                            }
                                        }
                                        nieVar = new nie("\\");
                                    }
                                    rq6Var2 = nieVar;
                                    break;
                                case ex7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    s01 s01Var3 = this.h;
                                    if (s01Var3 == null) {
                                        rq6Var3 = new nie("]");
                                        break;
                                    } else {
                                        nie nieVar7 = (nie) s01Var3.e;
                                        boolean z2 = s01Var3.a;
                                        if (!s01Var3.c) {
                                            this.h = (s01) s01Var3.f;
                                            rq6Var3 = new nie("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = ruh.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = b84.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = ruh.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = b84.a(substring2);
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
                                                            int b2 = ruh.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !s01Var3.d ? this.e.substring(s01Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = b84.a;
                                                            hd6 hd6Var = (hd6) ((Map) this.d.c).get(b84.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (hd6Var != null) {
                                                                str2 = hd6Var.h;
                                                                str3 = hd6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (s01) this.h.f;
                                                        nieVar = new nie("]");
                                                    } else {
                                                        nieVar = z2 ? new ts5(str2, str3, (byte) 0) : new ts5(str2, str3, (byte) 1);
                                                        rq6 rq6Var5 = (rq6) nieVar7.f;
                                                        while (rq6Var5 != null) {
                                                            rq6 rq6Var6 = (rq6) rq6Var5.f;
                                                            nieVar.b(rq6Var5);
                                                            rq6Var5 = rq6Var6;
                                                        }
                                                        h((ai3) s01Var3.g);
                                                        rq6 rq6Var7 = (rq6) nieVar.c;
                                                        rq6 rq6Var8 = (rq6) nieVar.d;
                                                        if (rq6Var7 != rq6Var8) {
                                                            f(rq6Var7, rq6Var8);
                                                        }
                                                        nieVar7.g();
                                                        s01 s01Var4 = (s01) this.h.f;
                                                        this.h = s01Var4;
                                                        if (!z2) {
                                                            while (s01Var4 != null) {
                                                                if (!s01Var4.a) {
                                                                    s01Var4.c = false;
                                                                }
                                                                s01Var4 = (s01) s01Var4.f;
                                                            }
                                                        }
                                                    }
                                                    rq6Var2 = nieVar;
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
                                            rq6Var2 = nieVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        bi3 bi3Var = (bi3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < bi3Var.c()) {
                                            this.f = i15;
                                            r9 = nieVar3;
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
                                                int i20 = (i17 == 0 || g != bi3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != bi3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new z02(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            nie nieVar8 = new nie(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            ai3 ai3Var = this.g;
                                            ai3 ai3Var2 = new ai3(nieVar8, g, z3, z4, ai3Var);
                                            this.g = ai3Var2;
                                            ai3Var2.g = i22;
                                            ai3Var2.h = i22;
                                            if (ai3Var != null) {
                                                ai3Var.f = ai3Var2;
                                            }
                                            rq6Var2 = nieVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        rq6Var2 = nieVar3;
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
                                            rq6Var2 = new nie(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        rq6Var2 = nieVar3;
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
                                        nieVar2 = new nie(d3);
                                        rq6Var2 = nieVar2;
                                    }
                                } while (!d.equals(d3));
                                sl2 sl2Var = new sl2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (cyh.b(' ', replace, 0, length2) != length2) {
                                        replace = eu2.n(1, 1, replace);
                                    }
                                }
                                sl2Var.h = replace;
                                rq6Var3 = sl2Var;
                            }
                            rq6Var2 = null;
                        }
                        rq6Var2 = rq6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String n2 = eu2.n(1, 1, d4);
                            ts5Var = new ts5("mailto:".concat(n2), null, (byte) 1);
                            ts5Var.b(new nie(n2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String n3 = eu2.n(1, 1, d5);
                                ts5Var = new ts5(n3, null, (byte) 1);
                                ts5Var.b(new nie(n3));
                            } else {
                                rq6Var2 = null;
                                if (rq6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? sl2Var2 = new sl2(b);
                                        sl2Var2.h = d6;
                                        nieVar2 = sl2Var2;
                                        rq6Var2 = nieVar2;
                                    }
                                    rq6Var2 = null;
                                }
                            }
                        }
                        rq6Var2 = ts5Var;
                        if (rq6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        nie nieVar9 = new nie("![");
                        s01 s01Var5 = this.h;
                        s01 s01Var6 = new s01(nieVar9, i28, s01Var5, this.g, true);
                        if (s01Var5 != null) {
                            s01Var5.d = true;
                        }
                        this.h = s01Var6;
                        rq6Var2 = nieVar9;
                        i2 = 0;
                    } else {
                        nieVar = new nie("!");
                        rq6Var2 = nieVar;
                        i2 = 0;
                    }
                }
                if (rq6Var2 != null) {
                    rq6Var4 = rq6Var2;
                    if (rq6Var4 != null) {
                        h(null);
                        rq6 rq6Var9 = (rq6) rq6Var.c;
                        rq6 rq6Var10 = (rq6) rq6Var.d;
                        if (rq6Var9 == rq6Var10) {
                            return;
                        }
                        f(rq6Var9, rq6Var10);
                        return;
                    }
                    rq6Var.b(rq6Var4);
                    i4 = i2;
                    nieVar3 = null;
                } else {
                    this.f++;
                    nieVar3 = new nie(String.valueOf(g));
                }
            }
            rq6Var4 = nieVar3;
            if (rq6Var4 != null) {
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

    public final void h(ai3 ai3Var) {
        boolean z;
        rq6 rq6Var;
        HashMap hashMap = new HashMap();
        ai3 ai3Var2 = this.g;
        while (ai3Var2 != null) {
            ai3 ai3Var3 = ai3Var2.e;
            if (ai3Var3 == ai3Var) {
                break;
            } else {
                ai3Var2 = ai3Var3;
            }
        }
        while (ai3Var2 != null) {
            nie nieVar = ai3Var2.a;
            char c = ai3Var2.b;
            bi3 bi3Var = (bi3) this.c.get(Character.valueOf(c));
            if (!ai3Var2.d || bi3Var == null) {
                ai3Var2 = ai3Var2.f;
            } else {
                char e = bi3Var.e();
                ai3 ai3Var4 = ai3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    ai3Var4 = ai3Var4.e;
                    if (ai3Var4 == null || ai3Var4 == ai3Var || ai3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (ai3Var4.c && ai3Var4.b == e) {
                        i2 = bi3Var.d(ai3Var4, ai3Var2);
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
                    nie nieVar2 = ai3Var4.a;
                    ai3Var4.g -= i2;
                    ai3Var2.g -= i2;
                    nieVar2.g = eu2.n(i2, 0, nieVar2.g);
                    nieVar.g = eu2.n(i2, 0, nieVar.g);
                    ai3 ai3Var5 = ai3Var2.e;
                    while (ai3Var5 != null && ai3Var5 != ai3Var4) {
                        ai3 ai3Var6 = ai3Var5.e;
                        i(ai3Var5);
                        ai3Var5 = ai3Var6;
                    }
                    if (nieVar2 != nieVar && (rq6Var = (rq6) nieVar2.f) != nieVar) {
                        f(rq6Var, (rq6) nieVar.e);
                    }
                    bi3Var.a(nieVar2, nieVar, i2);
                    if (ai3Var4.g == 0) {
                        ai3Var4.a.g();
                        i(ai3Var4);
                    }
                    if (ai3Var2.g == 0) {
                        ai3 ai3Var7 = ai3Var2.f;
                        nieVar.g();
                        i(ai3Var2);
                        ai3Var2 = ai3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), ai3Var2.e);
                        if (!ai3Var2.c) {
                            i(ai3Var2);
                        }
                    }
                    ai3Var2 = ai3Var2.f;
                }
            }
        }
        while (true) {
            ai3 ai3Var8 = this.g;
            if (ai3Var8 == null || ai3Var8 == ai3Var) {
                return;
            } else {
                i(ai3Var8);
            }
        }
    }

    public final void i(ai3 ai3Var) {
        ai3 ai3Var2 = ai3Var.e;
        if (ai3Var2 != null) {
            ai3Var2.f = ai3Var.f;
        }
        ai3 ai3Var3 = ai3Var.f;
        if (ai3Var3 == null) {
            this.g = ai3Var2;
        } else {
            ai3Var3.e = ai3Var2;
        }
    }
}
