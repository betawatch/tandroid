// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class or3 {
    public static final LinkedHashSet p = new LinkedHashSet(Arrays.asList(hl0.class, jj5.class, hd4.class, am5.class, gtb.class, bb6.class, ft5.class));
    public static final Map q;
    public String a;
    public boolean d;
    public boolean h;
    public final ArrayList i;
    public final pt5 j;
    public final ArrayList k;
    public final lr3 l;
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
        hashMap.put(hl0.class, new il0((byte) 0));
        hashMap.put(jj5.class, new il0((byte) 2));
        hashMap.put(hd4.class, new il0((byte) 1));
        hashMap.put(am5.class, new il0((byte) 3));
        hashMap.put(gtb.class, new il0((byte) 8));
        hashMap.put(bb6.class, new il0((byte) 6));
        hashMap.put(ft5.class, new il0((byte) 4));
        q = DesugarCollections.unmodifiableMap(hashMap);
    }

    public or3(ArrayList arrayList, pt5 pt5Var, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.o = linkedHashSet;
        this.i = arrayList;
        this.j = pt5Var;
        this.k = arrayList2;
        lr3 lr3Var = new lr3((byte) 0);
        this.l = lr3Var;
        arrayList3.add(lr3Var);
        linkedHashSet.add(lr3Var);
    }

    public final void a(y1 y1Var) {
        while (!h().b(y1Var.e())) {
            e(h());
        }
        h().e().b(y1Var.e());
        this.n.add(y1Var);
        this.o.add(y1Var);
    }

    public final void b(a38 a38Var) {
        ia6 ia6Var = a38Var.b;
        ia6Var.a();
        ArrayList arrayList = ia6Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ha6 ha6Var = (ha6) obj;
            z28 z28Var = a38Var.a;
            ha6Var.g();
            zm6 zm6Var = (zm6) z28Var.e;
            ha6Var.e = zm6Var;
            if (zm6Var != null) {
                zm6Var.f = ha6Var;
            }
            ha6Var.f = z28Var;
            z28Var.e = ha6Var;
            zm6 zm6Var2 = (zm6) z28Var.b;
            ha6Var.b = zm6Var2;
            if (((zm6) ha6Var.e) == null) {
                zm6Var2.c = ha6Var;
            }
            String str = ha6Var.g;
            LinkedHashMap linkedHashMap = this.m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, ha6Var);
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

    public final void e(y1 y1Var) {
        if (h() == y1Var) {
            en4.v(1, this.n);
        }
        if (y1Var instanceof a38) {
            b((a38) y1Var);
        }
        y1Var.d();
    }

    public final void f(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e((y1) arrayList.get(size));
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

    public final y1 h() {
        return (y1) a10.g(1, this.n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x0225, code lost:
    
        if (r8 == 0) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x070c, code lost:
    
        r23 = r6;
        r24 = r7;
        k(r25.e);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:229:0x02a3. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0637  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(String str) {
        y1 y1Var;
        boolean z;
        int i;
        ll0 ll0Var;
        int i2;
        char charAt;
        int i3;
        id4 id4Var;
        ll0 ll0Var2;
        char c;
        kj5 kj5Var;
        int i4;
        StringBuilder E;
        int i5;
        int i6;
        int i7;
        int i8;
        cb6 cb6Var;
        char charAt2;
        cb6 cb6Var2;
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
        for (y1 y1Var2 : arrayList.subList(1, arrayList.size())) {
            g();
            im2 h = y1Var2.h(this);
            if (h == null) {
                break;
            }
            if (h.c) {
                e(y1Var2);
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
        y1 y1Var3 = (y1) arrayList.get(i16 - 1);
        boolean isEmpty = arrayList2.isEmpty();
        boolean z2 = (y1Var3.e() instanceof z28) || y1Var3.f();
        while (true) {
            if (z2) {
                g();
                if (!this.h) {
                    int i19 = 4;
                    if (this.g >= 4 || !Character.isLetter(Character.codePointAt(this.a, this.e))) {
                        ls9 ls9Var = new ls9((Object) y1Var3, (byte) 29);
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
                                switch (((il0) obj).a) {
                                    case 0:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        int i21 = this.e;
                                        String str3 = this.a;
                                        i2 = 4;
                                        if (this.g >= 4 || i21 >= str3.length() || str3.charAt(i21) != '>') {
                                            ll0Var = null;
                                            break;
                                        } else {
                                            int i22 = this.c + this.g;
                                            int i23 = i22 + 1;
                                            String str4 = this.a;
                                            int i24 = i21 + 1;
                                            if (i24 < str4.length() && ((charAt = str4.charAt(i24)) == '\t' || charAt == ' ')) {
                                                i23 = i22 + 2;
                                            }
                                            y1[] y1VarArr = new y1[1];
                                            y1VarArr[i] = new jl0();
                                            ll0Var = new ll0(y1VarArr);
                                            ll0Var.c = i23;
                                            break;
                                        }
                                        break;
                                    case 1:
                                        y1Var = y1Var3;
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
                                                        id4Var = new id4(c, i28, i25);
                                                        if (id4Var != null) {
                                                            y1[] y1VarArr2 = new y1[1];
                                                            y1VarArr2[i] = id4Var;
                                                            ll0Var2 = new ll0(y1VarArr2);
                                                            ll0Var2.b = i3 + id4Var.a.h;
                                                            ll0Var = ll0Var2;
                                                            i2 = 4;
                                                            break;
                                                        }
                                                    }
                                                    id4Var = null;
                                                    if (id4Var != null) {
                                                    }
                                                } else {
                                                    i30 = 3;
                                                }
                                            }
                                            if (i29 >= i30 && i28 == 0) {
                                                id4Var = new id4('~', i29, i25);
                                                if (id4Var != null) {
                                                }
                                            }
                                            id4Var = null;
                                            if (id4Var != null) {
                                            }
                                        }
                                        ll0Var = null;
                                        i2 = 4;
                                    case 2:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            String str6 = this.a;
                                            int i32 = this.e;
                                            int b = z1f.b('#', str6, i32, str6.length()) - i32;
                                            if (b != 0 && b <= 6) {
                                                int i33 = i32 + b;
                                                if (i33 >= str6.length()) {
                                                    kj5Var = new kj5(b, "");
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
                                                        kj5Var = i5 != i34 ? new kj5(b, str6.subSequence(i33, i5 + 1).toString()) : new kj5(b, str6.subSequence(i33, length4 + 1).toString());
                                                    }
                                                }
                                                if (kj5Var == null) {
                                                    y1[] y1VarArr3 = new y1[1];
                                                    y1VarArr3[i] = kj5Var;
                                                    ll0Var2 = new ll0(y1VarArr3);
                                                    ll0Var2.b = str6.length();
                                                } else {
                                                    char charAt10 = str6.charAt(i32);
                                                    if (charAt10 != '-') {
                                                        if (charAt10 == '=') {
                                                            if (z1f.c(z1f.b('=', str6, i32 + 1, str6.length()), str6.length(), str6) >= str6.length()) {
                                                                i4 = 1;
                                                                if (i4 > 0 && (E = ls9Var.E()) != null) {
                                                                    y1[] y1VarArr4 = new y1[1];
                                                                    y1VarArr4[i] = new kj5(i4, E.toString());
                                                                    ll0Var2 = new ll0(y1VarArr4);
                                                                    ll0Var2.b = str6.length();
                                                                    ll0Var2.a = true;
                                                                }
                                                            }
                                                        }
                                                        i4 = i;
                                                        if (i4 > 0) {
                                                            y1[] y1VarArr42 = new y1[1];
                                                            y1VarArr42[i] = new kj5(i4, E.toString());
                                                            ll0Var2 = new ll0(y1VarArr42);
                                                            ll0Var2.b = str6.length();
                                                            ll0Var2.a = true;
                                                        }
                                                    }
                                                    if (z1f.c(z1f.b('-', str6, i32 + 1, str6.length()), str6.length(), str6) >= str6.length()) {
                                                        i4 = 2;
                                                        if (i4 > 0) {
                                                        }
                                                    }
                                                    i4 = i;
                                                    if (i4 > 0) {
                                                    }
                                                }
                                                ll0Var = ll0Var2;
                                                i2 = 4;
                                                break;
                                            }
                                            kj5Var = null;
                                            if (kj5Var == null) {
                                            }
                                            ll0Var = ll0Var2;
                                            i2 = 4;
                                        }
                                        ll0Var = null;
                                        i2 = 4;
                                        break;
                                    case 3:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        int i37 = i19;
                                        int i38 = this.e;
                                        String str7 = this.a;
                                        if (this.g < i37 && str7.charAt(i38) == '<') {
                                            for (int i39 = 1; i39 <= 7; i39++) {
                                                if (i39 != 7 || !(((y1) ls9Var.b).e() instanceof z28)) {
                                                    Pattern[] patternArr = bm5.e[i39];
                                                    Pattern pattern = patternArr[i];
                                                    Pattern pattern2 = patternArr[1];
                                                    if (pattern.matcher(str7.subSequence(i38, str7.length())).find()) {
                                                        y1[] y1VarArr5 = new y1[1];
                                                        y1VarArr5[i] = new bm5(pattern2);
                                                        ll0Var = new ll0(y1VarArr5);
                                                        ll0Var.b = this.b;
                                                        i2 = 4;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        ll0Var = null;
                                        i2 = 4;
                                        break;
                                    case 4:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        int i40 = 4;
                                        if (this.g >= 4) {
                                            if (!this.h && !(h().e() instanceof z28)) {
                                                y1[] y1VarArr6 = new y1[1];
                                                y1VarArr6[i] = new kj5();
                                                ll0Var = new ll0(y1VarArr6);
                                                i40 = 4;
                                                ll0Var.c = this.c + 4;
                                                i2 = i40;
                                                break;
                                            } else {
                                                i40 = 4;
                                            }
                                        }
                                        ll0Var = null;
                                        i2 = i40;
                                        break;
                                    case 5:
                                        y1Var = y1Var3;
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
                                            if (i6 >= 2 && z1f.b(' ', str8, i41 + i6, length5) == length5) {
                                                sy5 sy5Var = new sy5(i6);
                                                y1[] y1VarArr7 = new y1[1];
                                                y1VarArr7[i] = sy5Var;
                                                ll0Var = new ll0(y1VarArr7);
                                                ll0Var.b = length5 + 1;
                                                i2 = 4;
                                                break;
                                            }
                                        }
                                        ll0Var = null;
                                        i2 = 4;
                                        break;
                                    case 6:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        y1 y1Var4 = (y1) ls9Var.b;
                                        int i43 = this.g;
                                        if (i43 < 4) {
                                            int i44 = this.e;
                                            int i45 = this.c + i43;
                                            int i46 = ls9Var.E() != null ? 1 : i;
                                            String str9 = this.a;
                                            char charAt11 = str9.charAt(i44);
                                            if (charAt11 == '*' || charAt11 == '+' || charAt11 == '-') {
                                                i7 = i46;
                                                i8 = i45;
                                                int i47 = i44 + 1;
                                                if (i47 >= str9.length() || (charAt2 = str9.charAt(i47)) == '\t' || charAt2 == ' ') {
                                                    f21 f21Var = new f21();
                                                    f21Var.g = charAt11;
                                                    cb6Var = new cb6(f21Var, i47);
                                                    if (cb6Var != null) {
                                                        bb6 bb6Var = cb6Var.a;
                                                        int i48 = cb6Var.b;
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
                                                        if (i7 == 0 || ((!(bb6Var instanceof bz7) || ((bz7) bb6Var).g == 1) && i9 != 0)) {
                                                            if (i9 == 0 || i50 - i49 > 4) {
                                                                i50 = i49 + 1;
                                                            }
                                                            cb6Var2 = new cb6(bb6Var, i50);
                                                            if (cb6Var2 != null) {
                                                                bb6 bb6Var2 = cb6Var2.a;
                                                                int i52 = cb6Var2.b;
                                                                jb6 jb6Var = new jb6(i52 - this.c);
                                                                if (y1Var4 instanceof db6) {
                                                                    bb6 bb6Var3 = ((db6) y1Var4).a;
                                                                    if ((((bb6Var3 instanceof f21) && (bb6Var2 instanceof f21)) ? Character.valueOf(((f21) bb6Var3).g).equals(Character.valueOf(((f21) bb6Var2).g)) : ((bb6Var3 instanceof bz7) && (bb6Var2 instanceof bz7)) ? Character.valueOf(((bz7) bb6Var3).h).equals(Character.valueOf(((bz7) bb6Var2).h)) : i) != 0) {
                                                                        y1[] y1VarArr8 = new y1[1];
                                                                        y1VarArr8[i] = jb6Var;
                                                                        ll0 ll0Var3 = new ll0(y1VarArr8);
                                                                        ll0Var3.c = i52;
                                                                        ll0Var = ll0Var3;
                                                                        i2 = 4;
                                                                        break;
                                                                    }
                                                                }
                                                                db6 db6Var = new db6(bb6Var2);
                                                                y1[] y1VarArr9 = new y1[2];
                                                                y1VarArr9[i] = db6Var;
                                                                y1VarArr9[1] = jb6Var;
                                                                ll0Var = new ll0(y1VarArr9);
                                                                ll0Var.c = i52;
                                                                i2 = 4;
                                                            }
                                                        }
                                                    }
                                                    cb6Var2 = null;
                                                    if (cb6Var2 != null) {
                                                    }
                                                }
                                                cb6Var = null;
                                                if (cb6Var != null) {
                                                }
                                                cb6Var2 = null;
                                                if (cb6Var2 != null) {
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
                                                                case es7.n0 /* 51 */:
                                                                case es7.o0 /* 52 */:
                                                                case es7.p0 /* 53 */:
                                                                case es7.q0 /* 54 */:
                                                                case es7.r0 /* 55 */:
                                                                case '8':
                                                                case es7.t0 /* 57 */:
                                                                    i54++;
                                                                    if (i54 > 9) {
                                                                        break;
                                                                    } else {
                                                                        i53++;
                                                                        i46 = i7;
                                                                        i45 = i8;
                                                                    }
                                                            }
                                                            if (cb6Var != null) {
                                                            }
                                                            cb6Var2 = null;
                                                            if (cb6Var2 != null) {
                                                            }
                                                        }
                                                    } else {
                                                        i8 = i45;
                                                    }
                                                }
                                                if (i54 >= 1 && ((i10 = i53 + 1) >= str9.length() || (charAt4 = str9.charAt(i10)) == '\t' || charAt4 == ' ')) {
                                                    String charSequence = str9.subSequence(i44, i53).toString();
                                                    bz7 bz7Var = new bz7();
                                                    bz7Var.g = Integer.parseInt(charSequence);
                                                    bz7Var.h = charAt3;
                                                    cb6Var = new cb6(bz7Var, i10);
                                                    if (cb6Var != null) {
                                                    }
                                                    cb6Var2 = null;
                                                    if (cb6Var2 != null) {
                                                    }
                                                }
                                                cb6Var = null;
                                                if (cb6Var != null) {
                                                }
                                                cb6Var2 = null;
                                                if (cb6Var2 != null) {
                                                }
                                            }
                                        }
                                        ll0Var = null;
                                        i2 = 4;
                                        break;
                                    case 7:
                                        String str10 = this.a;
                                        StringBuilder E2 = ls9Var.E();
                                        if (E2 != null && E2.toString().contains("|") && !E2.toString().contains("\n")) {
                                            CharSequence subSequence = str10.subSequence(this.b, str10.length());
                                            ArrayList arrayList4 = new ArrayList();
                                            int i55 = i;
                                            int i56 = i55;
                                            int i57 = i56;
                                            while (true) {
                                                if (i56 >= subSequence.length()) {
                                                    y1Var = y1Var3;
                                                    z = isEmpty;
                                                    break;
                                                } else {
                                                    char charAt13 = subSequence.charAt(i56);
                                                    y1Var = y1Var3;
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
                                                                    arrayList4.add(i11 != 0 ? i12 != 0 ? dob.b : dob.a : i12 != 0 ? dob.c : null);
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
                                                    y1Var3 = y1Var;
                                                    isEmpty = z;
                                                }
                                            }
                                            arrayList4 = null;
                                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                                ArrayList i59 = xnb.i(E2);
                                                if (arrayList4.size() >= i59.size()) {
                                                    xnb xnbVar = new xnb(arrayList4, i59);
                                                    y1[] y1VarArr10 = new y1[1];
                                                    y1VarArr10[i] = xnbVar;
                                                    ll0 ll0Var4 = new ll0(y1VarArr10);
                                                    ll0Var4.b = this.b;
                                                    ll0Var4.a = true;
                                                    ll0Var = ll0Var4;
                                                    i2 = 4;
                                                    break;
                                                }
                                            }
                                        } else {
                                            y1Var = y1Var3;
                                            z = isEmpty;
                                        }
                                        ll0Var = null;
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
                                                        y1[] y1VarArr11 = new y1[1];
                                                        y1VarArr11[i] = new lr3((byte) 1);
                                                        ll0Var = new ll0(y1VarArr11);
                                                        ll0Var.b = str11.length();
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
                                        ll0Var = null;
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        i2 = 4;
                                        break;
                                }
                                if (ll0Var == null) {
                                    i19 = i2;
                                    i14 = i;
                                    y1Var3 = y1Var;
                                    isEmpty = z;
                                }
                            } else {
                                i = i14;
                                y1Var = y1Var3;
                                z = isEmpty;
                                ll0Var = null;
                            }
                        }
                        if (ll0Var == null) {
                            k(this.e);
                        } else {
                            if (z) {
                                isEmpty = z;
                            } else {
                                f(arrayList2);
                                isEmpty = true;
                            }
                            int i67 = ll0Var.b;
                            if (i67 != -1) {
                                k(i67);
                            } else {
                                int i68 = ll0Var.c;
                                if (i68 != -1) {
                                    j(i68);
                                }
                            }
                            if (ll0Var.a) {
                                y1 h2 = h();
                                en4.v(1, arrayList);
                                this.o.remove(h2);
                                if (h2 instanceof a38) {
                                    b((a38) h2);
                                }
                                h2.e().g();
                            }
                            y1[] y1VarArr12 = (y1[]) ll0Var.d;
                            int length9 = y1VarArr12.length;
                            y1Var3 = y1Var;
                            for (int i69 = i; i69 < length9; i69++) {
                                y1Var3 = y1VarArr12[i69];
                                a(y1Var3);
                                z2 = y1Var3.f();
                            }
                            i14 = i;
                        }
                    }
                }
            } else {
                y1Var = y1Var3;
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
        if (!y1Var.f()) {
            c();
        } else {
            if (this.h) {
                return;
            }
            a(new a38());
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
