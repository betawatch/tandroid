// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bt3 {
    public static final LinkedHashSet p = new LinkedHashSet(Arrays.asList(km0.class, bm5.class, ff4.class, ro5.class, kie.class, xd6.class, aw5.class));
    public static final Map q;
    public String a;
    public boolean d;
    public boolean h;
    public final ArrayList i;
    public final kw5 j;
    public final ArrayList k;
    public final ys3 l;
    public final ArrayList n;
    public final LinkedHashSet o;
    public int b = 0;
    public int c = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public final LinkedHashMap m = new LinkedHashMap();

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(km0.class, new lm0((byte) 0));
        hashMap.put(bm5.class, new lm0((byte) 2));
        hashMap.put(ff4.class, new lm0((byte) 1));
        hashMap.put(ro5.class, new lm0((byte) 3));
        hashMap.put(kie.class, new lm0((byte) 8));
        hashMap.put(xd6.class, new lm0((byte) 6));
        hashMap.put(aw5.class, new lm0((byte) 4));
        q = DesugarCollections.unmodifiableMap(hashMap);
    }

    public bt3(ArrayList arrayList, kw5 kw5Var, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.o = linkedHashSet;
        this.i = arrayList;
        this.j = kw5Var;
        this.k = arrayList2;
        ys3 ys3Var = new ys3((byte) 0);
        this.l = ys3Var;
        arrayList3.add(ys3Var);
        linkedHashSet.add(ys3Var);
    }

    public final void a(x1 x1Var) {
        while (!h().b(x1Var.e())) {
            e(h());
        }
        h().e().b(x1Var.e());
        this.n.add(x1Var);
        this.o.add(x1Var);
    }

    public final void b(w68 w68Var) {
        ed6 ed6Var = w68Var.b;
        ed6Var.a();
        ArrayList arrayList = ed6Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dd6 dd6Var = (dd6) obj;
            v68 v68Var = w68Var.a;
            dd6Var.g();
            wp6 wp6Var = (wp6) v68Var.e;
            dd6Var.e = wp6Var;
            if (wp6Var != null) {
                wp6Var.f = dd6Var;
            }
            dd6Var.f = v68Var;
            v68Var.e = dd6Var;
            wp6 wp6Var2 = (wp6) v68Var.b;
            dd6Var.b = wp6Var2;
            if (((wp6) dd6Var.e) == null) {
                wp6Var2.c = dd6Var;
            }
            String str = dd6Var.g;
            LinkedHashMap linkedHashMap = this.m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, dd6Var);
            }
        }
    }

    public final void c() {
        CharSequence subSequence;
        if (this.d) {
            int i = this.b + 1;
            String str = this.a;
            CharSequence subSequence2 = str.subSequence(i, str.length());
            int i2 = 4 - (this.c % 4);
            StringBuilder sb = new StringBuilder(subSequence2.length() + i2);
            for (int i3 = 0; i3 < i2; i3++) {
                sb.append(' ');
            }
            sb.append(subSequence2);
            subSequence = sb.toString();
        } else {
            String str2 = this.a;
            subSequence = str2.subSequence(this.b, str2.length());
        }
        h().a(subSequence);
    }

    public final void d() {
        char charAt = this.a.charAt(this.b);
        int i = this.b + 1;
        if (charAt != '\t') {
            this.b = i;
            this.c++;
        } else {
            this.b = i;
            int i2 = this.c;
            this.c = (4 - (i2 % 4)) + i2;
        }
    }

    public final void e(x1 x1Var) {
        if (h() == x1Var) {
            rh4.v(1, this.n);
        }
        if (x1Var instanceof w68) {
            b((w68) x1Var);
        }
        x1Var.d();
    }

    public final void f(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e((x1) arrayList.get(size));
        }
    }

    public final void g() {
        int i = this.b;
        int i2 = this.c;
        this.h = true;
        int length = this.a.length();
        while (true) {
            if (i >= length) {
                break;
            }
            char charAt = this.a.charAt(i);
            if (charAt == '\t') {
                i++;
                i2 += 4 - (i2 % 4);
            } else if (charAt != ' ') {
                this.h = false;
                break;
            } else {
                i++;
                i2++;
            }
        }
        this.e = i;
        this.f = i2;
        this.g = i2 - this.c;
    }

    public final x1 h() {
        return (x1) h50.g(1, this.n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x0226, code lost:
    
        if (r8 == 0) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x070d, code lost:
    
        r22 = r6;
        r23 = r7;
        k(r25.e);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:229:0x02a4. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0638  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(String str) {
        x1 x1Var;
        boolean z;
        int i;
        om0 om0Var;
        int i2;
        char charAt;
        int i3;
        gf4 gf4Var;
        om0 om0Var2;
        char c;
        cm5 cm5Var;
        int i4;
        StringBuilder u;
        om0 om0Var3;
        int i5;
        int i6;
        int i7;
        int i8;
        yd6 yd6Var;
        char charAt2;
        yd6 yd6Var2;
        int i9;
        char charAt3;
        int i10;
        char charAt4;
        int i11;
        int i12;
        int i13;
        String str2 = str;
        int length = str2.length();
        int i14 = 0;
        StringBuilder sb = null;
        for (int i15 = 0; i15 < length; i15++) {
            char charAt5 = str2.charAt(i15);
            if (charAt5 == 0) {
                if (sb == null) {
                    sb = new StringBuilder(length);
                    sb.append((CharSequence) str2, 0, i15);
                }
                sb.append((char) 65533);
            } else if (sb != null) {
                sb.append(charAt5);
            }
        }
        if (sb != null) {
            str2 = sb.toString();
        }
        this.a = str2;
        this.b = 0;
        this.c = 0;
        this.d = false;
        ArrayList arrayList = this.n;
        int i16 = 1;
        for (x1 x1Var2 : arrayList.subList(1, arrayList.size())) {
            g();
            km2 h = x1Var2.h(this);
            if (h == null) {
                break;
            }
            if (h.c) {
                e(x1Var2);
                return;
            }
            int i17 = h.a;
            if (i17 != -1) {
                k(i17);
            } else {
                int i18 = h.b;
                if (i18 != -1) {
                    j(i18);
                }
            }
            i16++;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.subList(i16, arrayList.size()));
        x1 x1Var3 = (x1) arrayList.get(i16 - 1);
        boolean isEmpty = arrayList2.isEmpty();
        boolean z2 = (x1Var3.e() instanceof v68) || x1Var3.f();
        while (true) {
            if (z2) {
                g();
                if (!this.h) {
                    int i19 = 4;
                    if (this.g >= 4 || !Character.isLetter(Character.codePointAt(this.a, this.e))) {
                        ae3 ae3Var = new ae3((Object) x1Var3, (byte) 3);
                        ArrayList arrayList3 = this.i;
                        int size = arrayList3.size();
                        int i20 = i14;
                        while (true) {
                            if (i20 < size) {
                                Object obj = arrayList3.get(i20);
                                i20++;
                                byte b = ((lm0) obj).a;
                                i = i14;
                                char c2 = '\t';
                                char c3 = ' ';
                                switch (b) {
                                    case 0:
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        int i21 = this.e;
                                        String str3 = this.a;
                                        i2 = 4;
                                        if (this.g >= 4 || i21 >= str3.length() || str3.charAt(i21) != '>') {
                                            om0Var = null;
                                            break;
                                        } else {
                                            int i22 = this.c + this.g;
                                            int i23 = i22 + 1;
                                            String str4 = this.a;
                                            int i24 = i21 + 1;
                                            if (i24 < str4.length() && ((charAt = str4.charAt(i24)) == '\t' || charAt == ' ')) {
                                                i23 = i22 + 2;
                                            }
                                            x1[] x1VarArr = new x1[1];
                                            x1VarArr[i] = new mm0();
                                            om0Var = new om0(x1VarArr);
                                            om0Var.c = i23;
                                            break;
                                        }
                                        break;
                                    case 1:
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        int i25 = this.g;
                                        if (i25 < 4) {
                                            int i26 = this.e;
                                            String str5 = this.a;
                                            int length2 = str5.length();
                                            int i27 = i26;
                                            int i28 = i;
                                            int i29 = i28;
                                            while (true) {
                                                i3 = i26;
                                                if (i27 < length2) {
                                                    char charAt6 = str5.charAt(i27);
                                                    if (charAt6 == '`') {
                                                        i28++;
                                                    } else if (charAt6 == '~') {
                                                        i29++;
                                                    }
                                                    i27++;
                                                    i26 = i3;
                                                }
                                            }
                                            int i30 = 3;
                                            if (i28 >= 3) {
                                                if (i29 == 0) {
                                                    int i31 = i3 + i28;
                                                    int length3 = str5.length();
                                                    while (true) {
                                                        if (i31 < length3) {
                                                            c = '`';
                                                            if (str5.charAt(i31) != '`') {
                                                                i31++;
                                                            }
                                                        } else {
                                                            c = '`';
                                                            i31 = -1;
                                                        }
                                                    }
                                                    if (i31 == -1) {
                                                        gf4Var = new gf4(c, i28, i25);
                                                        if (gf4Var != null) {
                                                            x1[] x1VarArr2 = new x1[1];
                                                            x1VarArr2[i] = gf4Var;
                                                            om0Var2 = new om0(x1VarArr2);
                                                            om0Var2.b = i3 + gf4Var.a.h;
                                                            om0Var = om0Var2;
                                                            i2 = 4;
                                                            break;
                                                        }
                                                    }
                                                    gf4Var = null;
                                                    if (gf4Var != null) {
                                                    }
                                                } else {
                                                    i30 = 3;
                                                }
                                            }
                                            if (i29 >= i30 && i28 == 0) {
                                                gf4Var = new gf4('~', i29, i25);
                                                if (gf4Var != null) {
                                                }
                                            }
                                            gf4Var = null;
                                            if (gf4Var != null) {
                                            }
                                        }
                                        om0Var = null;
                                        i2 = 4;
                                    case 2:
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            String str6 = this.a;
                                            int i32 = this.e;
                                            int b2 = juh.b('#', str6, i32, str6.length()) - i32;
                                            if (b2 != 0 && b2 <= 6) {
                                                int i33 = i32 + b2;
                                                if (i33 >= str6.length()) {
                                                    cm5Var = new cm5(b2, "");
                                                } else {
                                                    char charAt7 = str6.charAt(i33);
                                                    char c4 = ' ';
                                                    char c5 = '\t';
                                                    if (charAt7 == ' ' || charAt7 == '\t') {
                                                        int length4 = str6.length() - 1;
                                                        while (true) {
                                                            if (length4 < i33) {
                                                                length4 = i33 - 1;
                                                            } else {
                                                                char charAt8 = str6.charAt(length4);
                                                                if (charAt8 == c5 || charAt8 == c4) {
                                                                    length4--;
                                                                    c5 = '\t';
                                                                    c4 = ' ';
                                                                }
                                                            }
                                                        }
                                                        int i34 = length4;
                                                        while (true) {
                                                            if (i34 < i33) {
                                                                i34 = i33 - 1;
                                                            } else if (str6.charAt(i34) == '#') {
                                                                i34--;
                                                            }
                                                        }
                                                        int i35 = i34;
                                                        while (true) {
                                                            if (i35 >= i33) {
                                                                char charAt9 = str6.charAt(i35);
                                                                int i36 = i35;
                                                                if (charAt9 == '\t' || charAt9 == ' ') {
                                                                    i35 = i36 - 1;
                                                                } else {
                                                                    i5 = i36;
                                                                }
                                                            } else {
                                                                i5 = i33 - 1;
                                                            }
                                                        }
                                                        cm5Var = i5 != i34 ? new cm5(b2, str6.subSequence(i33, i5 + 1).toString()) : new cm5(b2, str6.subSequence(i33, length4 + 1).toString());
                                                    }
                                                }
                                                if (cm5Var == null) {
                                                    x1[] x1VarArr3 = new x1[1];
                                                    x1VarArr3[i] = cm5Var;
                                                    om0Var3 = new om0(x1VarArr3);
                                                    om0Var3.b = str6.length();
                                                } else {
                                                    char charAt10 = str6.charAt(i32);
                                                    if (charAt10 != '-') {
                                                        if (charAt10 == '=') {
                                                            if (juh.c(juh.b('=', str6, i32 + 1, str6.length()), str6.length(), str6) >= str6.length()) {
                                                                i4 = 1;
                                                                if (i4 > 0 && (u = ae3Var.u()) != null) {
                                                                    x1[] x1VarArr4 = new x1[1];
                                                                    x1VarArr4[i] = new cm5(i4, u.toString());
                                                                    om0Var3 = new om0(x1VarArr4);
                                                                    om0Var3.b = str6.length();
                                                                    om0Var3.a = true;
                                                                }
                                                            }
                                                        }
                                                        i4 = i;
                                                        if (i4 > 0) {
                                                            x1[] x1VarArr42 = new x1[1];
                                                            x1VarArr42[i] = new cm5(i4, u.toString());
                                                            om0Var3 = new om0(x1VarArr42);
                                                            om0Var3.b = str6.length();
                                                            om0Var3.a = true;
                                                        }
                                                    }
                                                    if (juh.c(juh.b('-', str6, i32 + 1, str6.length()), str6.length(), str6) >= str6.length()) {
                                                        i4 = 2;
                                                        if (i4 > 0) {
                                                        }
                                                    }
                                                    i4 = i;
                                                    if (i4 > 0) {
                                                    }
                                                }
                                                om0Var = om0Var3;
                                                i2 = 4;
                                                break;
                                            }
                                            cm5Var = null;
                                            if (cm5Var == null) {
                                            }
                                            om0Var = om0Var3;
                                            i2 = 4;
                                        }
                                        om0Var = null;
                                        i2 = 4;
                                        break;
                                    case 3:
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        int i37 = i19;
                                        int i38 = this.e;
                                        String str7 = this.a;
                                        if (this.g < i37 && str7.charAt(i38) == '<') {
                                            for (int i39 = 1; i39 <= 7; i39++) {
                                                if (i39 != 7 || !(((x1) ae3Var.b).e() instanceof v68)) {
                                                    Pattern[] patternArr = so5.e[i39];
                                                    Pattern pattern = patternArr[i];
                                                    Pattern pattern2 = patternArr[1];
                                                    if (pattern.matcher(str7.subSequence(i38, str7.length())).find()) {
                                                        x1[] x1VarArr5 = new x1[1];
                                                        x1VarArr5[i] = new so5(pattern2);
                                                        om0Var = new om0(x1VarArr5);
                                                        om0Var.b = this.b;
                                                        i2 = 4;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        om0Var = null;
                                        i2 = 4;
                                        break;
                                    case 4:
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        int i40 = 4;
                                        if (this.g >= 4) {
                                            if (!this.h && !(h().e() instanceof v68)) {
                                                x1[] x1VarArr6 = new x1[1];
                                                x1VarArr6[i] = new cm5();
                                                om0Var = new om0(x1VarArr6);
                                                i40 = 4;
                                                om0Var.c = this.c + 4;
                                                i2 = i40;
                                                break;
                                            } else {
                                                i40 = 4;
                                            }
                                        }
                                        om0Var = null;
                                        i2 = i40;
                                        break;
                                    case 5:
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            int i41 = this.e;
                                            String str8 = this.a;
                                            int length5 = str8.length();
                                            int i42 = i41;
                                            while (true) {
                                                if (i42 >= length5) {
                                                    i6 = length5 - i41;
                                                } else if ('$' != str8.charAt(i42)) {
                                                    i6 = i42 - i41;
                                                } else {
                                                    i42++;
                                                }
                                            }
                                            if (i6 >= 2 && juh.b(' ', str8, i41 + i6, length5) == length5) {
                                                x16 x16Var = new x16(i6);
                                                x1[] x1VarArr7 = new x1[1];
                                                x1VarArr7[i] = x16Var;
                                                om0Var = new om0(x1VarArr7);
                                                om0Var.b = length5 + 1;
                                                i2 = 4;
                                                break;
                                            }
                                        }
                                        om0Var = null;
                                        i2 = 4;
                                        break;
                                    case 6:
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        x1 x1Var4 = (x1) ae3Var.b;
                                        int i43 = this.g;
                                        if (i43 < 4) {
                                            int i44 = this.e;
                                            int i45 = this.c + i43;
                                            int i46 = ae3Var.u() != null ? 1 : i;
                                            String str9 = this.a;
                                            char charAt11 = str9.charAt(i44);
                                            if (charAt11 == '*' || charAt11 == '+' || charAt11 == '-') {
                                                i7 = i46;
                                                i8 = i45;
                                                int i47 = i44 + 1;
                                                if (i47 >= str9.length() || (charAt2 = str9.charAt(i47)) == '\t' || charAt2 == ' ') {
                                                    z21 z21Var = new z21();
                                                    z21Var.g = charAt11;
                                                    yd6Var = new yd6(z21Var, i47);
                                                    if (yd6Var != null) {
                                                        xd6 xd6Var = yd6Var.a;
                                                        int i48 = yd6Var.b;
                                                        int i49 = (i48 - i44) + i8;
                                                        int length6 = str9.length();
                                                        int i50 = i49;
                                                        while (true) {
                                                            if (i48 < length6) {
                                                                char charAt12 = str9.charAt(i48);
                                                                int i51 = i48;
                                                                if (charAt12 == '\t') {
                                                                    i50 = (4 - (i50 % 4)) + i50;
                                                                } else if (charAt12 == ' ') {
                                                                    i50++;
                                                                } else {
                                                                    i9 = 1;
                                                                }
                                                                i48 = i51 + 1;
                                                            } else {
                                                                i9 = i;
                                                            }
                                                        }
                                                        if (i7 == 0 || ((!(xd6Var instanceof y28) || ((y28) xd6Var).g == 1) && i9 != 0)) {
                                                            if (i9 == 0 || i50 - i49 > 4) {
                                                                i50 = i49 + 1;
                                                            }
                                                            yd6Var2 = new yd6(xd6Var, i50);
                                                            if (yd6Var2 != null) {
                                                                xd6 xd6Var2 = yd6Var2.a;
                                                                int i52 = yd6Var2.b;
                                                                fe6 fe6Var = new fe6(i52 - this.c);
                                                                if (x1Var4 instanceof zd6) {
                                                                    xd6 xd6Var3 = ((zd6) x1Var4).a;
                                                                    if ((((xd6Var3 instanceof z21) && (xd6Var2 instanceof z21)) ? Character.valueOf(((z21) xd6Var3).g).equals(Character.valueOf(((z21) xd6Var2).g)) : ((xd6Var3 instanceof y28) && (xd6Var2 instanceof y28)) ? Character.valueOf(((y28) xd6Var3).h).equals(Character.valueOf(((y28) xd6Var2).h)) : i) != 0) {
                                                                        x1[] x1VarArr8 = new x1[1];
                                                                        x1VarArr8[i] = fe6Var;
                                                                        om0Var2 = new om0(x1VarArr8);
                                                                        om0Var2.c = i52;
                                                                        om0Var = om0Var2;
                                                                        i2 = 4;
                                                                        break;
                                                                    }
                                                                }
                                                                zd6 zd6Var = new zd6(xd6Var2);
                                                                x1[] x1VarArr9 = new x1[2];
                                                                x1VarArr9[i] = zd6Var;
                                                                x1VarArr9[1] = fe6Var;
                                                                om0Var = new om0(x1VarArr9);
                                                                om0Var.c = i52;
                                                                i2 = 4;
                                                            }
                                                        }
                                                    }
                                                    yd6Var2 = null;
                                                    if (yd6Var2 != null) {
                                                    }
                                                }
                                                yd6Var = null;
                                                if (yd6Var != null) {
                                                }
                                                yd6Var2 = null;
                                                if (yd6Var2 != null) {
                                                }
                                            } else {
                                                int length7 = str9.length();
                                                int i53 = i44;
                                                int i54 = i;
                                                while (true) {
                                                    i7 = i46;
                                                    if (i53 < length7) {
                                                        charAt3 = str9.charAt(i53);
                                                        i8 = i45;
                                                        if (charAt3 != ')' && charAt3 != '.') {
                                                            switch (charAt3) {
                                                                case '0':
                                                                case '1':
                                                                case '2':
                                                                case yv7.n0 /* 51 */:
                                                                case yv7.o0 /* 52 */:
                                                                case yv7.p0 /* 53 */:
                                                                case yv7.q0 /* 54 */:
                                                                case yv7.r0 /* 55 */:
                                                                case '8':
                                                                case yv7.t0 /* 57 */:
                                                                    i54++;
                                                                    if (i54 > 9) {
                                                                        break;
                                                                    } else {
                                                                        i53++;
                                                                        i46 = i7;
                                                                        i45 = i8;
                                                                    }
                                                            }
                                                            if (yd6Var != null) {
                                                            }
                                                            yd6Var2 = null;
                                                            if (yd6Var2 != null) {
                                                            }
                                                        }
                                                    } else {
                                                        i8 = i45;
                                                    }
                                                }
                                                if (i54 >= 1 && ((i10 = i53 + 1) >= str9.length() || (charAt4 = str9.charAt(i10)) == '\t' || charAt4 == ' ')) {
                                                    String charSequence = str9.subSequence(i44, i53).toString();
                                                    y28 y28Var = new y28();
                                                    y28Var.g = Integer.parseInt(charSequence);
                                                    y28Var.h = charAt3;
                                                    yd6Var = new yd6(y28Var, i10);
                                                    if (yd6Var != null) {
                                                    }
                                                    yd6Var2 = null;
                                                    if (yd6Var2 != null) {
                                                    }
                                                }
                                                yd6Var = null;
                                                if (yd6Var != null) {
                                                }
                                                yd6Var2 = null;
                                                if (yd6Var2 != null) {
                                                }
                                            }
                                        }
                                        om0Var = null;
                                        i2 = 4;
                                        break;
                                    case 7:
                                        String str10 = this.a;
                                        StringBuilder u2 = ae3Var.u();
                                        if (u2 != null && u2.toString().contains("|") && !u2.toString().contains("\n")) {
                                            CharSequence subSequence = str10.subSequence(this.b, str10.length());
                                            ArrayList arrayList4 = new ArrayList();
                                            int i55 = i;
                                            int i56 = i55;
                                            int i57 = i56;
                                            while (true) {
                                                if (i56 >= subSequence.length()) {
                                                    x1Var = x1Var3;
                                                    z = isEmpty;
                                                    break;
                                                } else {
                                                    char charAt13 = subSequence.charAt(i56);
                                                    x1Var = x1Var3;
                                                    if (charAt13 == '\t' || charAt13 == ' ') {
                                                        z = isEmpty;
                                                        i56++;
                                                    } else {
                                                        z = isEmpty;
                                                        if (charAt13 == '-' || charAt13 == ':') {
                                                            if (i57 != 0 || arrayList4.isEmpty()) {
                                                                if (charAt13 == ':') {
                                                                    i56++;
                                                                    i11 = 1;
                                                                } else {
                                                                    i11 = i;
                                                                }
                                                                int i58 = i;
                                                                while (i56 < subSequence.length() && subSequence.charAt(i56) == '-') {
                                                                    i56++;
                                                                    i58 = 1;
                                                                }
                                                                if (i58 != 0) {
                                                                    if (i56 >= subSequence.length() || subSequence.charAt(i56) != ':') {
                                                                        i12 = i;
                                                                    } else {
                                                                        i56++;
                                                                        i12 = 1;
                                                                    }
                                                                    arrayList4.add(i11 != 0 ? i12 != 0 ? ode.b : ode.a : i12 != 0 ? ode.c : null);
                                                                    i57 = i;
                                                                }
                                                            }
                                                        } else if (charAt13 == '|') {
                                                            i56++;
                                                            i57++;
                                                            if (i57 <= 1) {
                                                                i55 = 1;
                                                            }
                                                        }
                                                    }
                                                    x1Var3 = x1Var;
                                                    isEmpty = z;
                                                }
                                            }
                                            arrayList4 = null;
                                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                                ArrayList i59 = ide.i(u2);
                                                if (arrayList4.size() >= i59.size()) {
                                                    ide ideVar = new ide(arrayList4, i59);
                                                    x1[] x1VarArr10 = new x1[1];
                                                    x1VarArr10[i] = ideVar;
                                                    om0 om0Var4 = new om0(x1VarArr10);
                                                    om0Var4.b = this.b;
                                                    om0Var4.a = true;
                                                    om0Var = om0Var4;
                                                    i2 = 4;
                                                    break;
                                                }
                                            }
                                        } else {
                                            x1Var = x1Var3;
                                            z = isEmpty;
                                        }
                                        om0Var = null;
                                        i2 = 4;
                                        break;
                                    default:
                                        if (this.g < i19) {
                                            int i60 = this.e;
                                            String str11 = this.a;
                                            int length8 = str11.length();
                                            int i61 = i;
                                            int i62 = i61;
                                            int i63 = i62;
                                            while (true) {
                                                if (i60 >= length8) {
                                                    int i64 = i61;
                                                    int i65 = i62;
                                                    int i66 = i63;
                                                    if ((i64 >= 3 && i65 == 0 && i66 == 0) || ((i65 >= 3 && i64 == 0 && i66 == 0) || (i66 >= 3 && i64 == 0 && i65 == 0))) {
                                                        x1[] x1VarArr11 = new x1[1];
                                                        x1VarArr11[i] = new ys3((byte) 1);
                                                        om0Var = new om0(x1VarArr11);
                                                        om0Var.b = str11.length();
                                                    }
                                                } else {
                                                    char charAt14 = str11.charAt(i60);
                                                    if (charAt14 == c2 || charAt14 == c3) {
                                                        i13 = i61;
                                                        i62 = i62;
                                                        i63 = i63;
                                                    } else if (charAt14 != '*') {
                                                        if (charAt14 == '-') {
                                                            i61++;
                                                        } else if (charAt14 == '_') {
                                                            i62++;
                                                        }
                                                        i13 = i61;
                                                    } else {
                                                        i13 = i61;
                                                        i63++;
                                                    }
                                                    i60++;
                                                    i61 = i13;
                                                    c2 = '\t';
                                                    c3 = ' ';
                                                }
                                            }
                                        }
                                        om0Var = null;
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        i2 = 4;
                                        break;
                                }
                                if (om0Var == null) {
                                    i19 = i2;
                                    i14 = i;
                                    x1Var3 = x1Var;
                                    isEmpty = z;
                                }
                            } else {
                                i = i14;
                                x1Var = x1Var3;
                                z = isEmpty;
                                om0Var = null;
                            }
                        }
                        if (om0Var == null) {
                            k(this.e);
                        } else {
                            if (z) {
                                isEmpty = z;
                            } else {
                                f(arrayList2);
                                isEmpty = true;
                            }
                            int i67 = om0Var.b;
                            if (i67 != -1) {
                                k(i67);
                            } else {
                                int i68 = om0Var.c;
                                if (i68 != -1) {
                                    j(i68);
                                }
                            }
                            if (om0Var.a) {
                                x1 h2 = h();
                                rh4.v(1, arrayList);
                                this.o.remove(h2);
                                if (h2 instanceof w68) {
                                    b((w68) h2);
                                }
                                h2.e().g();
                            }
                            x1[] x1VarArr12 = (x1[]) om0Var.d;
                            int length9 = x1VarArr12.length;
                            x1Var3 = x1Var;
                            for (int i69 = i; i69 < length9; i69++) {
                                x1Var3 = x1VarArr12[i69];
                                a(x1Var3);
                                z2 = x1Var3.f();
                            }
                            i14 = i;
                        }
                    }
                }
            } else {
                x1Var = x1Var3;
                z = isEmpty;
            }
        }
        if (!z && !this.h && h().c()) {
            c();
            return;
        }
        if (!z) {
            f(arrayList2);
        }
        if (!x1Var.f()) {
            c();
        } else {
            if (this.h) {
                return;
            }
            a(new w68());
            c();
        }
    }

    public final void j(int i) {
        int i2;
        int i3 = this.f;
        if (i >= i3) {
            this.b = this.e;
            this.c = i3;
        }
        int length = this.a.length();
        while (true) {
            i2 = this.c;
            if (i2 >= i || this.b == length) {
                break;
            } else {
                d();
            }
        }
        if (i2 <= i) {
            this.d = false;
            return;
        }
        this.b--;
        this.c = i;
        this.d = true;
    }

    public final void k(int i) {
        int i2 = this.e;
        if (i >= i2) {
            this.b = i2;
            this.c = this.f;
        }
        int length = this.a.length();
        while (true) {
            int i3 = this.b;
            if (i3 >= i || i3 == length) {
                break;
            } else {
                d();
            }
        }
        this.d = false;
    }
}
