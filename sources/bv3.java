// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bv3 {
    public static final LinkedHashSet p = new LinkedHashSet(Arrays.asList(jm0.class, sq5.class, bi4.class, it5.class, s5c.class, zi6.class, r06.class));
    public static final Map q;
    public String a;
    public boolean d;
    public boolean h;
    public final ArrayList i;
    public final b16 j;
    public final ArrayList k;
    public final yu3 l;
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
        hashMap.put(jm0.class, new km0((byte) 0));
        hashMap.put(sq5.class, new km0((byte) 2));
        hashMap.put(bi4.class, new km0((byte) 1));
        hashMap.put(it5.class, new km0((byte) 3));
        hashMap.put(s5c.class, new km0((byte) 8));
        hashMap.put(zi6.class, new km0((byte) 6));
        hashMap.put(r06.class, new km0((byte) 4));
        q = DesugarCollections.unmodifiableMap(hashMap);
    }

    public bv3(ArrayList arrayList, b16 b16Var, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.o = linkedHashSet;
        this.i = arrayList;
        this.j = b16Var;
        this.k = arrayList2;
        yu3 yu3Var = new yu3((byte) 0);
        this.l = yu3Var;
        arrayList3.add(yu3Var);
        linkedHashSet.add(yu3Var);
    }

    public final void a(x1 x1Var) {
        while (!h().b(x1Var.e())) {
            e(h());
        }
        h().e().b(x1Var.e());
        this.n.add(x1Var);
        this.o.add(x1Var);
    }

    public final void b(gd8 gd8Var) {
        gi6 gi6Var = gd8Var.b;
        gi6Var.a();
        ArrayList arrayList = gi6Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fi6 fi6Var = (fi6) obj;
            fd8 fd8Var = gd8Var.a;
            fi6Var.g();
            bv6 bv6Var = (bv6) fd8Var.e;
            fi6Var.e = bv6Var;
            if (bv6Var != null) {
                bv6Var.f = fi6Var;
            }
            fi6Var.f = fd8Var;
            fd8Var.e = fi6Var;
            bv6 bv6Var2 = (bv6) fd8Var.b;
            fi6Var.b = bv6Var2;
            if (((bv6) fi6Var.e) == null) {
                bv6Var2.c = fi6Var;
            }
            String str = fi6Var.g;
            LinkedHashMap linkedHashMap = this.m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, fi6Var);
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
            nk4.v(1, this.n);
        }
        if (x1Var instanceof gd8) {
            b((gd8) x1Var);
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
        return (x1) y40.g(1, this.n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x0223, code lost:
    
        if (r8 == 0) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x070a, code lost:
    
        r23 = r6;
        r24 = r7;
        k(r25.e);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:229:0x02a1. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0635  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(String str) {
        x1 x1Var;
        boolean z;
        int i;
        nm0 nm0Var;
        int i2;
        char charAt;
        int i3;
        ci4 ci4Var;
        nm0 nm0Var2;
        char c;
        tq5 tq5Var;
        int i4;
        StringBuilder v;
        int i5;
        int i6;
        int i7;
        int i8;
        aj6 aj6Var;
        char charAt2;
        aj6 aj6Var2;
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
            fo2 h = x1Var2.h(this);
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
        boolean z2 = (x1Var3.e() instanceof fd8) || x1Var3.f();
        while (true) {
            if (z2) {
                g();
                if (!this.h) {
                    int i19 = 4;
                    if (this.g >= 4 || !Character.isLetter(Character.codePointAt(this.a, this.e))) {
                        ha5 ha5Var = new ha5(x1Var3);
                        ArrayList arrayList3 = this.i;
                        int size = arrayList3.size();
                        int i20 = i14;
                        while (true) {
                            if (i20 < size) {
                                Object obj = arrayList3.get(i20);
                                i20++;
                                i = i14;
                                char c2 = '\t';
                                char c3 = ' ';
                                switch (((km0) obj).a) {
                                    case 0:
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        int i21 = this.e;
                                        String str3 = this.a;
                                        i2 = 4;
                                        if (this.g >= 4 || i21 >= str3.length() || str3.charAt(i21) != '>') {
                                            nm0Var = null;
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
                                            x1VarArr[i] = new lm0();
                                            nm0Var = new nm0(x1VarArr);
                                            nm0Var.c = i23;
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
                                                        ci4Var = new ci4(c, i28, i25);
                                                        if (ci4Var != null) {
                                                            x1[] x1VarArr2 = new x1[1];
                                                            x1VarArr2[i] = ci4Var;
                                                            nm0Var2 = new nm0(x1VarArr2);
                                                            nm0Var2.b = i3 + ci4Var.a.h;
                                                            nm0Var = nm0Var2;
                                                            i2 = 4;
                                                            break;
                                                        }
                                                    }
                                                    ci4Var = null;
                                                    if (ci4Var != null) {
                                                    }
                                                } else {
                                                    i30 = 3;
                                                }
                                            }
                                            if (i29 >= i30 && i28 == 0) {
                                                ci4Var = new ci4('~', i29, i25);
                                                if (ci4Var != null) {
                                                }
                                            }
                                            ci4Var = null;
                                            if (ci4Var != null) {
                                            }
                                        }
                                        nm0Var = null;
                                        i2 = 4;
                                    case 2:
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            String str6 = this.a;
                                            int i32 = this.e;
                                            int b = phf.b('#', str6, i32, str6.length()) - i32;
                                            if (b != 0 && b <= 6) {
                                                int i33 = i32 + b;
                                                if (i33 >= str6.length()) {
                                                    tq5Var = new tq5(b, "");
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
                                                        tq5Var = i5 != i34 ? new tq5(b, str6.subSequence(i33, i5 + 1).toString()) : new tq5(b, str6.subSequence(i33, length4 + 1).toString());
                                                    }
                                                }
                                                if (tq5Var == null) {
                                                    x1[] x1VarArr3 = new x1[1];
                                                    x1VarArr3[i] = tq5Var;
                                                    nm0Var2 = new nm0(x1VarArr3);
                                                    nm0Var2.b = str6.length();
                                                } else {
                                                    char charAt10 = str6.charAt(i32);
                                                    if (charAt10 != '-') {
                                                        if (charAt10 == '=') {
                                                            if (phf.c(phf.b('=', str6, i32 + 1, str6.length()), str6.length(), str6) >= str6.length()) {
                                                                i4 = 1;
                                                                if (i4 > 0 && (v = ha5Var.v()) != null) {
                                                                    x1[] x1VarArr4 = new x1[1];
                                                                    x1VarArr4[i] = new tq5(i4, v.toString());
                                                                    nm0Var2 = new nm0(x1VarArr4);
                                                                    nm0Var2.b = str6.length();
                                                                    nm0Var2.a = true;
                                                                }
                                                            }
                                                        }
                                                        i4 = i;
                                                        if (i4 > 0) {
                                                            x1[] x1VarArr42 = new x1[1];
                                                            x1VarArr42[i] = new tq5(i4, v.toString());
                                                            nm0Var2 = new nm0(x1VarArr42);
                                                            nm0Var2.b = str6.length();
                                                            nm0Var2.a = true;
                                                        }
                                                    }
                                                    if (phf.c(phf.b('-', str6, i32 + 1, str6.length()), str6.length(), str6) >= str6.length()) {
                                                        i4 = 2;
                                                        if (i4 > 0) {
                                                        }
                                                    }
                                                    i4 = i;
                                                    if (i4 > 0) {
                                                    }
                                                }
                                                nm0Var = nm0Var2;
                                                i2 = 4;
                                                break;
                                            }
                                            tq5Var = null;
                                            if (tq5Var == null) {
                                            }
                                            nm0Var = nm0Var2;
                                            i2 = 4;
                                        }
                                        nm0Var = null;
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
                                                if (i39 != 7 || !(((x1) ha5Var.a).e() instanceof fd8)) {
                                                    Pattern[] patternArr = jt5.e[i39];
                                                    Pattern pattern = patternArr[i];
                                                    Pattern pattern2 = patternArr[1];
                                                    if (pattern.matcher(str7.subSequence(i38, str7.length())).find()) {
                                                        x1[] x1VarArr5 = new x1[1];
                                                        x1VarArr5[i] = new jt5(pattern2);
                                                        nm0Var = new nm0(x1VarArr5);
                                                        nm0Var.b = this.b;
                                                        i2 = 4;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        nm0Var = null;
                                        i2 = 4;
                                        break;
                                    case 4:
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        int i40 = 4;
                                        if (this.g >= 4) {
                                            if (!this.h && !(h().e() instanceof fd8)) {
                                                x1[] x1VarArr6 = new x1[1];
                                                x1VarArr6[i] = new tq5();
                                                nm0Var = new nm0(x1VarArr6);
                                                i40 = 4;
                                                nm0Var.c = this.c + 4;
                                                i2 = i40;
                                                break;
                                            } else {
                                                i40 = 4;
                                            }
                                        }
                                        nm0Var = null;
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
                                            if (i6 >= 2 && phf.b(' ', str8, i41 + i6, length5) == length5) {
                                                p66 p66Var = new p66(i6);
                                                x1[] x1VarArr7 = new x1[1];
                                                x1VarArr7[i] = p66Var;
                                                nm0Var = new nm0(x1VarArr7);
                                                nm0Var.b = length5 + 1;
                                                i2 = 4;
                                                break;
                                            }
                                        }
                                        nm0Var = null;
                                        i2 = 4;
                                        break;
                                    case 6:
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        x1 x1Var4 = (x1) ha5Var.a;
                                        int i43 = this.g;
                                        if (i43 < 4) {
                                            int i44 = this.e;
                                            int i45 = this.c + i43;
                                            int i46 = ha5Var.v() != null ? 1 : i;
                                            String str9 = this.a;
                                            char charAt11 = str9.charAt(i44);
                                            if (charAt11 == '*' || charAt11 == '+' || charAt11 == '-') {
                                                i7 = i46;
                                                i8 = i45;
                                                int i47 = i44 + 1;
                                                if (i47 >= str9.length() || (charAt2 = str9.charAt(i47)) == '\t' || charAt2 == ' ') {
                                                    h31 h31Var = new h31();
                                                    h31Var.g = charAt11;
                                                    aj6Var = new aj6(h31Var, i47);
                                                    if (aj6Var != null) {
                                                        zi6 zi6Var = aj6Var.a;
                                                        int i48 = aj6Var.b;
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
                                                        if (i7 == 0 || ((!(zi6Var instanceof e98) || ((e98) zi6Var).g == 1) && i9 != 0)) {
                                                            if (i9 == 0 || i50 - i49 > 4) {
                                                                i50 = i49 + 1;
                                                            }
                                                            aj6Var2 = new aj6(zi6Var, i50);
                                                            if (aj6Var2 != null) {
                                                                zi6 zi6Var2 = aj6Var2.a;
                                                                int i52 = aj6Var2.b;
                                                                hj6 hj6Var = new hj6(i52 - this.c);
                                                                if (x1Var4 instanceof bj6) {
                                                                    zi6 zi6Var3 = ((bj6) x1Var4).a;
                                                                    if ((((zi6Var3 instanceof h31) && (zi6Var2 instanceof h31)) ? Character.valueOf(((h31) zi6Var3).g).equals(Character.valueOf(((h31) zi6Var2).g)) : ((zi6Var3 instanceof e98) && (zi6Var2 instanceof e98)) ? Character.valueOf(((e98) zi6Var3).h).equals(Character.valueOf(((e98) zi6Var2).h)) : i) != 0) {
                                                                        x1[] x1VarArr8 = new x1[1];
                                                                        x1VarArr8[i] = hj6Var;
                                                                        nm0 nm0Var3 = new nm0(x1VarArr8);
                                                                        nm0Var3.c = i52;
                                                                        nm0Var = nm0Var3;
                                                                        i2 = 4;
                                                                        break;
                                                                    }
                                                                }
                                                                bj6 bj6Var = new bj6(zi6Var2);
                                                                x1[] x1VarArr9 = new x1[2];
                                                                x1VarArr9[i] = bj6Var;
                                                                x1VarArr9[1] = hj6Var;
                                                                nm0Var = new nm0(x1VarArr9);
                                                                nm0Var.c = i52;
                                                                i2 = 4;
                                                            }
                                                        }
                                                    }
                                                    aj6Var2 = null;
                                                    if (aj6Var2 != null) {
                                                    }
                                                }
                                                aj6Var = null;
                                                if (aj6Var != null) {
                                                }
                                                aj6Var2 = null;
                                                if (aj6Var2 != null) {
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
                                                                case v18.n0 /* 51 */:
                                                                case v18.o0 /* 52 */:
                                                                case v18.p0 /* 53 */:
                                                                case v18.q0 /* 54 */:
                                                                case v18.r0 /* 55 */:
                                                                case '8':
                                                                case v18.t0 /* 57 */:
                                                                    i54++;
                                                                    if (i54 > 9) {
                                                                        break;
                                                                    } else {
                                                                        i53++;
                                                                        i46 = i7;
                                                                        i45 = i8;
                                                                    }
                                                            }
                                                            if (aj6Var != null) {
                                                            }
                                                            aj6Var2 = null;
                                                            if (aj6Var2 != null) {
                                                            }
                                                        }
                                                    } else {
                                                        i8 = i45;
                                                    }
                                                }
                                                if (i54 >= 1 && ((i10 = i53 + 1) >= str9.length() || (charAt4 = str9.charAt(i10)) == '\t' || charAt4 == ' ')) {
                                                    String charSequence = str9.subSequence(i44, i53).toString();
                                                    e98 e98Var = new e98();
                                                    e98Var.g = Integer.parseInt(charSequence);
                                                    e98Var.h = charAt3;
                                                    aj6Var = new aj6(e98Var, i10);
                                                    if (aj6Var != null) {
                                                    }
                                                    aj6Var2 = null;
                                                    if (aj6Var2 != null) {
                                                    }
                                                }
                                                aj6Var = null;
                                                if (aj6Var != null) {
                                                }
                                                aj6Var2 = null;
                                                if (aj6Var2 != null) {
                                                }
                                            }
                                        }
                                        nm0Var = null;
                                        i2 = 4;
                                        break;
                                    case 7:
                                        String str10 = this.a;
                                        StringBuilder v2 = ha5Var.v();
                                        if (v2 != null && v2.toString().contains("|") && !v2.toString().contains("\n")) {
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
                                                                    arrayList4.add(i11 != 0 ? i12 != 0 ? q0c.b : q0c.a : i12 != 0 ? q0c.c : null);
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
                                                ArrayList i59 = k0c.i(v2);
                                                if (arrayList4.size() >= i59.size()) {
                                                    k0c k0cVar = new k0c(arrayList4, i59);
                                                    x1[] x1VarArr10 = new x1[1];
                                                    x1VarArr10[i] = k0cVar;
                                                    nm0 nm0Var4 = new nm0(x1VarArr10);
                                                    nm0Var4.b = this.b;
                                                    nm0Var4.a = true;
                                                    nm0Var = nm0Var4;
                                                    i2 = 4;
                                                    break;
                                                }
                                            }
                                        } else {
                                            x1Var = x1Var3;
                                            z = isEmpty;
                                        }
                                        nm0Var = null;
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
                                                        x1VarArr11[i] = new yu3((byte) 1);
                                                        nm0Var = new nm0(x1VarArr11);
                                                        nm0Var.b = str11.length();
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
                                                    c3 = ' ';
                                                    c2 = '\t';
                                                }
                                            }
                                        }
                                        nm0Var = null;
                                        x1Var = x1Var3;
                                        z = isEmpty;
                                        i2 = 4;
                                        break;
                                }
                                if (nm0Var == null) {
                                    i19 = i2;
                                    i14 = i;
                                    x1Var3 = x1Var;
                                    isEmpty = z;
                                }
                            } else {
                                i = i14;
                                x1Var = x1Var3;
                                z = isEmpty;
                                nm0Var = null;
                            }
                        }
                        if (nm0Var == null) {
                            k(this.e);
                        } else {
                            if (z) {
                                isEmpty = z;
                            } else {
                                f(arrayList2);
                                isEmpty = true;
                            }
                            int i67 = nm0Var.b;
                            if (i67 != -1) {
                                k(i67);
                            } else {
                                int i68 = nm0Var.c;
                                if (i68 != -1) {
                                    j(i68);
                                }
                            }
                            if (nm0Var.a) {
                                x1 h2 = h();
                                nk4.v(1, arrayList);
                                this.o.remove(h2);
                                if (h2 instanceof gd8) {
                                    b((gd8) h2);
                                }
                                h2.e().g();
                            }
                            x1[] x1VarArr12 = (x1[]) nm0Var.d;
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
            a(new gd8());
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
