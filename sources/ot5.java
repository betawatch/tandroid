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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ot5 implements mt5 {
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
    public final sp4 d;
    public String e;
    public int f;
    public ng3 g;
    public yz0 h;

    public ot5(sp4 sp4Var) {
        ArrayList arrayList = (ArrayList) sp4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new xx((byte) 0), new xx((byte) 1)), hashMap);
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
        this.d = sp4Var;
    }

    public static void b(char c, og3 og3Var, HashMap hashMap) {
        if (((og3) hashMap.put(Character.valueOf(c), og3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        ewa ewaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            og3 og3Var = (og3) it.next();
            char e = og3Var.e();
            char b = og3Var.b();
            if (e == b) {
                og3 og3Var2 = (og3) hashMap.get(Character.valueOf(e));
                if (og3Var2 == null || og3Var2.e() != og3Var2.b()) {
                    b(e, og3Var, hashMap);
                } else {
                    if (og3Var2 instanceof ewa) {
                        ewaVar = (ewa) og3Var2;
                    } else {
                        ewa ewaVar2 = new ewa(e);
                        ewaVar2.f(og3Var2);
                        ewaVar = ewaVar2;
                    }
                    ewaVar.f(og3Var);
                    hashMap.put(Character.valueOf(e), ewaVar);
                }
            } else {
                b(e, og3Var, hashMap);
                b(b, og3Var, hashMap);
            }
        }
    }

    public static void e(nqb nqbVar, nqb nqbVar2, int i2) {
        if (nqbVar == null || nqbVar2 == null || nqbVar == nqbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(nqbVar.g);
        xm6 xm6Var = (xm6) nqbVar.f;
        xm6 xm6Var2 = (xm6) nqbVar2.f;
        while (xm6Var != xm6Var2) {
            sb.append(((nqb) xm6Var).g);
            xm6 xm6Var3 = (xm6) xm6Var.f;
            xm6Var.g();
            xm6Var = xm6Var3;
        }
        nqbVar.g = sb.toString();
    }

    public static void f(xm6 xm6Var, xm6 xm6Var2) {
        nqb nqbVar = null;
        nqb nqbVar2 = null;
        int i2 = 0;
        while (xm6Var != null) {
            if (xm6Var instanceof nqb) {
                nqbVar2 = (nqb) xm6Var;
                if (nqbVar == null) {
                    nqbVar = nqbVar2;
                }
                i2 = nqbVar2.g.length() + i2;
            } else {
                e(nqbVar, nqbVar2, i2);
                nqbVar = null;
                nqbVar2 = null;
                i2 = 0;
            }
            if (xm6Var == xm6Var2) {
                break;
            } else {
                xm6Var = (xm6) xm6Var.f;
            }
        }
        e(nqbVar, nqbVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [nqb] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [nqb] */
    /* JADX WARN: Type inference failed for: r2v55, types: [s44] */
    /* JADX WARN: Type inference failed for: r2v60, types: [nqb] */
    /* JADX WARN: Type inference failed for: r2v61, types: [xm6, xp5] */
    /* JADX WARN: Type inference failed for: r2v87, types: [xp5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [xp5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [nl2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [v02] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // mt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, xm6 xm6Var) {
        int i2;
        s44 s44Var;
        xm6 xm6Var2;
        ?? nqbVar;
        nqb nqbVar2;
        byte b;
        xp5 xp5Var;
        String d;
        xm6 xm6Var3;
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
        nqb nqbVar3 = null;
        this.g = null;
        this.h = null;
        xm6 xm6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (xm6Var4 instanceof nqb) {
                        nqb nqbVar4 = (nqb) xm6Var4;
                        if (nqbVar4.g.endsWith(" ")) {
                            String str4 = nqbVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                nqbVar4.g = wt2.n(end, 0, str4);
                            }
                            s44Var = end >= 2 ? new s44((byte) 1) : new s44((byte) 2);
                            xm6Var2 = s44Var;
                        }
                    }
                    i2 = 0;
                    s44Var = new s44((byte) 2);
                    xm6Var2 = s44Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            nqbVar2 = new nqb(xl5.a(d2));
                            xm6Var2 = nqbVar2;
                        }
                        xm6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case ds7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    nqb nqbVar5 = new nqb("[");
                                    yz0 yz0Var = this.h;
                                    yz0 yz0Var2 = new yz0(nqbVar5, i5, yz0Var, this.g, false);
                                    if (yz0Var != null) {
                                        yz0Var.d = true;
                                    }
                                    this.h = yz0Var2;
                                    xm6Var2 = nqbVar5;
                                    break;
                                case ds7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        nqbVar = new s44((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                nqb nqbVar6 = new nqb(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                xm6Var2 = nqbVar6;
                                                break;
                                            }
                                        }
                                        nqbVar = new nqb("\\");
                                    }
                                    xm6Var2 = nqbVar;
                                    break;
                                case ds7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    yz0 yz0Var3 = this.h;
                                    if (yz0Var3 == null) {
                                        xm6Var3 = new nqb("]");
                                        break;
                                    } else {
                                        nqb nqbVar7 = (nqb) yz0Var3.e;
                                        boolean z2 = yz0Var3.a;
                                        if (!yz0Var3.c) {
                                            this.h = (yz0) yz0Var3.f;
                                            xm6Var3 = new nqb("]");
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
                                                    str2 = w64.a(substring);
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
                                                            str3 = w64.a(substring2);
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
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !yz0Var3.d ? this.e.substring(yz0Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = w64.a;
                                                            fa6 fa6Var = (fa6) ((Map) this.d.c).get(w64.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (fa6Var != null) {
                                                                str2 = fa6Var.h;
                                                                str3 = fa6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (yz0) this.h.f;
                                                        nqbVar = new nqb("]");
                                                    } else {
                                                        nqbVar = z2 ? new xp5(str2, str3, (byte) 0) : new xp5(str2, str3, (byte) 1);
                                                        xm6 xm6Var5 = (xm6) nqbVar7.f;
                                                        while (xm6Var5 != null) {
                                                            xm6 xm6Var6 = (xm6) xm6Var5.f;
                                                            nqbVar.b(xm6Var5);
                                                            xm6Var5 = xm6Var6;
                                                        }
                                                        h((ng3) yz0Var3.g);
                                                        xm6 xm6Var7 = (xm6) nqbVar.c;
                                                        xm6 xm6Var8 = (xm6) nqbVar.d;
                                                        if (xm6Var7 != xm6Var8) {
                                                            f(xm6Var7, xm6Var8);
                                                        }
                                                        nqbVar7.g();
                                                        yz0 yz0Var4 = (yz0) this.h.f;
                                                        this.h = yz0Var4;
                                                        if (!z2) {
                                                            while (yz0Var4 != null) {
                                                                if (!yz0Var4.a) {
                                                                    yz0Var4.c = false;
                                                                }
                                                                yz0Var4 = (yz0) yz0Var4.f;
                                                            }
                                                        }
                                                    }
                                                    xm6Var2 = nqbVar;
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
                                            xm6Var2 = nqbVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        og3 og3Var = (og3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < og3Var.c()) {
                                            this.f = i15;
                                            r9 = nqbVar3;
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
                                                int i20 = (i17 == 0 || g != og3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != og3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new v02(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            nqb nqbVar8 = new nqb(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            ng3 ng3Var = this.g;
                                            ng3 ng3Var2 = new ng3(nqbVar8, g, z3, z4, ng3Var);
                                            this.g = ng3Var2;
                                            ng3Var2.g = i22;
                                            ng3Var2.h = i22;
                                            if (ng3Var != null) {
                                                ng3Var.f = ng3Var2;
                                            }
                                            xm6Var2 = nqbVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        xm6Var2 = nqbVar3;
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
                                            xm6Var2 = new nqb(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        xm6Var2 = nqbVar3;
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
                                        nqbVar2 = new nqb(d3);
                                        xm6Var2 = nqbVar2;
                                    }
                                } while (!d.equals(d3));
                                nl2 nl2Var = new nl2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (z1f.b(' ', replace, 0, length2) != length2) {
                                        replace = wt2.n(1, 1, replace);
                                    }
                                }
                                nl2Var.h = replace;
                                xm6Var3 = nl2Var;
                            }
                            xm6Var2 = null;
                        }
                        xm6Var2 = xm6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String n2 = wt2.n(1, 1, d4);
                            xp5Var = new xp5("mailto:".concat(n2), null, (byte) 1);
                            xp5Var.b(new nqb(n2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String n3 = wt2.n(1, 1, d5);
                                xp5Var = new xp5(n3, null, (byte) 1);
                                xp5Var.b(new nqb(n3));
                            } else {
                                xm6Var2 = null;
                                if (xm6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? nl2Var2 = new nl2(b);
                                        nl2Var2.h = d6;
                                        nqbVar2 = nl2Var2;
                                        xm6Var2 = nqbVar2;
                                    }
                                    xm6Var2 = null;
                                }
                            }
                        }
                        xm6Var2 = xp5Var;
                        if (xm6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        nqb nqbVar9 = new nqb("![");
                        yz0 yz0Var5 = this.h;
                        yz0 yz0Var6 = new yz0(nqbVar9, i28, yz0Var5, this.g, true);
                        if (yz0Var5 != null) {
                            yz0Var5.d = true;
                        }
                        this.h = yz0Var6;
                        xm6Var2 = nqbVar9;
                        i2 = 0;
                    } else {
                        nqbVar = new nqb("!");
                        xm6Var2 = nqbVar;
                        i2 = 0;
                    }
                }
                if (xm6Var2 != null) {
                    xm6Var4 = xm6Var2;
                    if (xm6Var4 != null) {
                        h(null);
                        xm6 xm6Var9 = (xm6) xm6Var.c;
                        xm6 xm6Var10 = (xm6) xm6Var.d;
                        if (xm6Var9 == xm6Var10) {
                            return;
                        }
                        f(xm6Var9, xm6Var10);
                        return;
                    }
                    xm6Var.b(xm6Var4);
                    i4 = i2;
                    nqbVar3 = null;
                } else {
                    this.f++;
                    nqbVar3 = new nqb(String.valueOf(g));
                }
            }
            xm6Var4 = nqbVar3;
            if (xm6Var4 != null) {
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

    public final void h(ng3 ng3Var) {
        boolean z;
        xm6 xm6Var;
        HashMap hashMap = new HashMap();
        ng3 ng3Var2 = this.g;
        while (ng3Var2 != null) {
            ng3 ng3Var3 = ng3Var2.e;
            if (ng3Var3 == ng3Var) {
                break;
            } else {
                ng3Var2 = ng3Var3;
            }
        }
        while (ng3Var2 != null) {
            nqb nqbVar = ng3Var2.a;
            char c = ng3Var2.b;
            og3 og3Var = (og3) this.c.get(Character.valueOf(c));
            if (!ng3Var2.d || og3Var == null) {
                ng3Var2 = ng3Var2.f;
            } else {
                char e = og3Var.e();
                ng3 ng3Var4 = ng3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    ng3Var4 = ng3Var4.e;
                    if (ng3Var4 == null || ng3Var4 == ng3Var || ng3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (ng3Var4.c && ng3Var4.b == e) {
                        i2 = og3Var.d(ng3Var4, ng3Var2);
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
                    nqb nqbVar2 = ng3Var4.a;
                    ng3Var4.g -= i2;
                    ng3Var2.g -= i2;
                    nqbVar2.g = wt2.n(i2, 0, nqbVar2.g);
                    nqbVar.g = wt2.n(i2, 0, nqbVar.g);
                    ng3 ng3Var5 = ng3Var2.e;
                    while (ng3Var5 != null && ng3Var5 != ng3Var4) {
                        ng3 ng3Var6 = ng3Var5.e;
                        i(ng3Var5);
                        ng3Var5 = ng3Var6;
                    }
                    if (nqbVar2 != nqbVar && (xm6Var = (xm6) nqbVar2.f) != nqbVar) {
                        f(xm6Var, (xm6) nqbVar.e);
                    }
                    og3Var.a(nqbVar2, nqbVar, i2);
                    if (ng3Var4.g == 0) {
                        ng3Var4.a.g();
                        i(ng3Var4);
                    }
                    if (ng3Var2.g == 0) {
                        ng3 ng3Var7 = ng3Var2.f;
                        nqbVar.g();
                        i(ng3Var2);
                        ng3Var2 = ng3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), ng3Var2.e);
                        if (!ng3Var2.c) {
                            i(ng3Var2);
                        }
                    }
                    ng3Var2 = ng3Var2.f;
                }
            }
        }
        while (true) {
            ng3 ng3Var8 = this.g;
            if (ng3Var8 == null || ng3Var8 == ng3Var) {
                return;
            } else {
                i(ng3Var8);
            }
        }
    }

    public final void i(ng3 ng3Var) {
        ng3 ng3Var2 = ng3Var.e;
        if (ng3Var2 != null) {
            ng3Var2.f = ng3Var.f;
        }
        ng3 ng3Var3 = ng3Var.f;
        if (ng3Var3 == null) {
            this.g = ng3Var2;
        } else {
            ng3Var3.e = ng3Var2;
        }
    }
}
