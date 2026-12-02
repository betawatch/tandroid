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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class us5 implements ss5 {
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
    public final zo4 d;
    public String e;
    public int f;
    public uf3 g;
    public mz0 h;

    public us5(zo4 zo4Var) {
        ArrayList arrayList = (ArrayList) zo4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new kx((byte) 0), new kx((byte) 1)), hashMap);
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
        this.d = zo4Var;
    }

    public static void b(char c, vf3 vf3Var, HashMap hashMap) {
        if (((vf3) hashMap.put(Character.valueOf(c), vf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        mva mvaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vf3 vf3Var = (vf3) it.next();
            char e = vf3Var.e();
            char b = vf3Var.b();
            if (e == b) {
                vf3 vf3Var2 = (vf3) hashMap.get(Character.valueOf(e));
                if (vf3Var2 == null || vf3Var2.e() != vf3Var2.b()) {
                    b(e, vf3Var, hashMap);
                } else {
                    if (vf3Var2 instanceof mva) {
                        mvaVar = (mva) vf3Var2;
                    } else {
                        mva mvaVar2 = new mva(e);
                        mvaVar2.f(vf3Var2);
                        mvaVar = mvaVar2;
                    }
                    mvaVar.f(vf3Var);
                    hashMap.put(Character.valueOf(e), mvaVar);
                }
            } else {
                b(e, vf3Var, hashMap);
                b(b, vf3Var, hashMap);
            }
        }
    }

    public static void e(vpb vpbVar, vpb vpbVar2, int i2) {
        if (vpbVar == null || vpbVar2 == null || vpbVar == vpbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(vpbVar.g);
        em6 em6Var = (em6) vpbVar.f;
        em6 em6Var2 = (em6) vpbVar2.f;
        while (em6Var != em6Var2) {
            sb.append(((vpb) em6Var).g);
            em6 em6Var3 = (em6) em6Var.f;
            em6Var.g();
            em6Var = em6Var3;
        }
        vpbVar.g = sb.toString();
    }

    public static void f(em6 em6Var, em6 em6Var2) {
        vpb vpbVar = null;
        vpb vpbVar2 = null;
        int i2 = 0;
        while (em6Var != null) {
            if (em6Var instanceof vpb) {
                vpbVar2 = (vpb) em6Var;
                if (vpbVar == null) {
                    vpbVar = vpbVar2;
                }
                i2 = vpbVar2.g.length() + i2;
            } else {
                e(vpbVar, vpbVar2, i2);
                vpbVar = null;
                vpbVar2 = null;
                i2 = 0;
            }
            if (em6Var == em6Var2) {
                break;
            } else {
                em6Var = (em6) em6Var.f;
            }
        }
        e(vpbVar, vpbVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [vpb] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [vpb] */
    /* JADX WARN: Type inference failed for: r2v55, types: [x34] */
    /* JADX WARN: Type inference failed for: r2v60, types: [vpb] */
    /* JADX WARN: Type inference failed for: r2v61, types: [dp5, em6] */
    /* JADX WARN: Type inference failed for: r2v87, types: [dp5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [dp5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [al2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [i02] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // ss5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, em6 em6Var) {
        int i2;
        x34 x34Var;
        em6 em6Var2;
        ?? vpbVar;
        vpb vpbVar2;
        byte b;
        dp5 dp5Var;
        String d;
        em6 em6Var3;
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
        vpb vpbVar3 = null;
        this.g = null;
        this.h = null;
        em6 em6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (em6Var4 instanceof vpb) {
                        vpb vpbVar4 = (vpb) em6Var4;
                        if (vpbVar4.g.endsWith(" ")) {
                            String str4 = vpbVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                vpbVar4.g = et2.m(end, 0, str4);
                            }
                            x34Var = end >= 2 ? new x34((byte) 1) : new x34((byte) 2);
                            em6Var2 = x34Var;
                        }
                    }
                    i2 = 0;
                    x34Var = new x34((byte) 2);
                    em6Var2 = x34Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            vpbVar2 = new vpb(dl5.a(d2));
                            em6Var2 = vpbVar2;
                        }
                        em6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case or7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    vpb vpbVar5 = new vpb("[");
                                    mz0 mz0Var = this.h;
                                    mz0 mz0Var2 = new mz0(vpbVar5, i5, mz0Var, this.g, false);
                                    if (mz0Var != null) {
                                        mz0Var.d = true;
                                    }
                                    this.h = mz0Var2;
                                    em6Var2 = vpbVar5;
                                    break;
                                case or7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        vpbVar = new x34((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                vpb vpbVar6 = new vpb(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                em6Var2 = vpbVar6;
                                                break;
                                            }
                                        }
                                        vpbVar = new vpb("\\");
                                    }
                                    em6Var2 = vpbVar;
                                    break;
                                case or7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    mz0 mz0Var3 = this.h;
                                    if (mz0Var3 == null) {
                                        em6Var3 = new vpb("]");
                                        break;
                                    } else {
                                        vpb vpbVar7 = (vpb) mz0Var3.e;
                                        boolean z2 = mz0Var3.a;
                                        if (!mz0Var3.c) {
                                            this.h = (mz0) mz0Var3.f;
                                            em6Var3 = new vpb("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = jye.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = b64.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = jye.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = b64.a(substring2);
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
                                                            int b2 = jye.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !mz0Var3.d ? this.e.substring(mz0Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = b64.a;
                                                            m96 m96Var = (m96) ((Map) this.d.c).get(b64.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (m96Var != null) {
                                                                str2 = m96Var.h;
                                                                str3 = m96Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (mz0) this.h.f;
                                                        vpbVar = new vpb("]");
                                                    } else {
                                                        vpbVar = z2 ? new dp5(str2, str3, (byte) 0) : new dp5(str2, str3, (byte) 1);
                                                        em6 em6Var5 = (em6) vpbVar7.f;
                                                        while (em6Var5 != null) {
                                                            em6 em6Var6 = (em6) em6Var5.f;
                                                            vpbVar.b(em6Var5);
                                                            em6Var5 = em6Var6;
                                                        }
                                                        h((uf3) mz0Var3.g);
                                                        em6 em6Var7 = (em6) vpbVar.c;
                                                        em6 em6Var8 = (em6) vpbVar.d;
                                                        if (em6Var7 != em6Var8) {
                                                            f(em6Var7, em6Var8);
                                                        }
                                                        vpbVar7.g();
                                                        mz0 mz0Var4 = (mz0) this.h.f;
                                                        this.h = mz0Var4;
                                                        if (!z2) {
                                                            while (mz0Var4 != null) {
                                                                if (!mz0Var4.a) {
                                                                    mz0Var4.c = false;
                                                                }
                                                                mz0Var4 = (mz0) mz0Var4.f;
                                                            }
                                                        }
                                                    }
                                                    em6Var2 = vpbVar;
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
                                            em6Var2 = vpbVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        vf3 vf3Var = (vf3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < vf3Var.c()) {
                                            this.f = i15;
                                            r9 = vpbVar3;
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
                                                int i20 = (i17 == 0 || g != vf3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != vf3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new i02(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            vpb vpbVar8 = new vpb(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            uf3 uf3Var = this.g;
                                            uf3 uf3Var2 = new uf3(vpbVar8, g, z3, z4, uf3Var);
                                            this.g = uf3Var2;
                                            uf3Var2.g = i22;
                                            uf3Var2.h = i22;
                                            if (uf3Var != null) {
                                                uf3Var.f = uf3Var2;
                                            }
                                            em6Var2 = vpbVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        em6Var2 = vpbVar3;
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
                                            em6Var2 = new vpb(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        em6Var2 = vpbVar3;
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
                                        vpbVar2 = new vpb(d3);
                                        em6Var2 = vpbVar2;
                                    }
                                } while (!d.equals(d3));
                                al2 al2Var = new al2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (c1f.b(' ', replace, 0, length2) != length2) {
                                        replace = et2.m(1, 1, replace);
                                    }
                                }
                                al2Var.h = replace;
                                em6Var3 = al2Var;
                            }
                            em6Var2 = null;
                        }
                        em6Var2 = em6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String m2 = et2.m(1, 1, d4);
                            dp5Var = new dp5("mailto:".concat(m2), null, (byte) 1);
                            dp5Var.b(new vpb(m2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String m3 = et2.m(1, 1, d5);
                                dp5Var = new dp5(m3, null, (byte) 1);
                                dp5Var.b(new vpb(m3));
                            } else {
                                em6Var2 = null;
                                if (em6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? al2Var2 = new al2(b);
                                        al2Var2.h = d6;
                                        vpbVar2 = al2Var2;
                                        em6Var2 = vpbVar2;
                                    }
                                    em6Var2 = null;
                                }
                            }
                        }
                        em6Var2 = dp5Var;
                        if (em6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        vpb vpbVar9 = new vpb("![");
                        mz0 mz0Var5 = this.h;
                        mz0 mz0Var6 = new mz0(vpbVar9, i28, mz0Var5, this.g, true);
                        if (mz0Var5 != null) {
                            mz0Var5.d = true;
                        }
                        this.h = mz0Var6;
                        em6Var2 = vpbVar9;
                        i2 = 0;
                    } else {
                        vpbVar = new vpb("!");
                        em6Var2 = vpbVar;
                        i2 = 0;
                    }
                }
                if (em6Var2 != null) {
                    em6Var4 = em6Var2;
                    if (em6Var4 != null) {
                        h(null);
                        em6 em6Var9 = (em6) em6Var.c;
                        em6 em6Var10 = (em6) em6Var.d;
                        if (em6Var9 == em6Var10) {
                            return;
                        }
                        f(em6Var9, em6Var10);
                        return;
                    }
                    em6Var.b(em6Var4);
                    i4 = i2;
                    vpbVar3 = null;
                } else {
                    this.f++;
                    vpbVar3 = new vpb(String.valueOf(g));
                }
            }
            em6Var4 = vpbVar3;
            if (em6Var4 != null) {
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

    public final void h(uf3 uf3Var) {
        boolean z;
        em6 em6Var;
        HashMap hashMap = new HashMap();
        uf3 uf3Var2 = this.g;
        while (uf3Var2 != null) {
            uf3 uf3Var3 = uf3Var2.e;
            if (uf3Var3 == uf3Var) {
                break;
            } else {
                uf3Var2 = uf3Var3;
            }
        }
        while (uf3Var2 != null) {
            vpb vpbVar = uf3Var2.a;
            char c = uf3Var2.b;
            vf3 vf3Var = (vf3) this.c.get(Character.valueOf(c));
            if (!uf3Var2.d || vf3Var == null) {
                uf3Var2 = uf3Var2.f;
            } else {
                char e = vf3Var.e();
                uf3 uf3Var4 = uf3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    uf3Var4 = uf3Var4.e;
                    if (uf3Var4 == null || uf3Var4 == uf3Var || uf3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (uf3Var4.c && uf3Var4.b == e) {
                        i2 = vf3Var.d(uf3Var4, uf3Var2);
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
                    vpb vpbVar2 = uf3Var4.a;
                    uf3Var4.g -= i2;
                    uf3Var2.g -= i2;
                    vpbVar2.g = et2.m(i2, 0, vpbVar2.g);
                    vpbVar.g = et2.m(i2, 0, vpbVar.g);
                    uf3 uf3Var5 = uf3Var2.e;
                    while (uf3Var5 != null && uf3Var5 != uf3Var4) {
                        uf3 uf3Var6 = uf3Var5.e;
                        i(uf3Var5);
                        uf3Var5 = uf3Var6;
                    }
                    if (vpbVar2 != vpbVar && (em6Var = (em6) vpbVar2.f) != vpbVar) {
                        f(em6Var, (em6) vpbVar.e);
                    }
                    vf3Var.a(vpbVar2, vpbVar, i2);
                    if (uf3Var4.g == 0) {
                        uf3Var4.a.g();
                        i(uf3Var4);
                    }
                    if (uf3Var2.g == 0) {
                        uf3 uf3Var7 = uf3Var2.f;
                        vpbVar.g();
                        i(uf3Var2);
                        uf3Var2 = uf3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), uf3Var2.e);
                        if (!uf3Var2.c) {
                            i(uf3Var2);
                        }
                    }
                    uf3Var2 = uf3Var2.f;
                }
            }
        }
        while (true) {
            uf3 uf3Var8 = this.g;
            if (uf3Var8 == null || uf3Var8 == uf3Var) {
                return;
            } else {
                i(uf3Var8);
            }
        }
    }

    public final void i(uf3 uf3Var) {
        uf3 uf3Var2 = uf3Var.e;
        if (uf3Var2 != null) {
            uf3Var2.f = uf3Var.f;
        }
        uf3 uf3Var3 = uf3Var.f;
        if (uf3Var3 == null) {
            this.g = uf3Var2;
        } else {
            uf3Var3.e = uf3Var2;
        }
    }
}
