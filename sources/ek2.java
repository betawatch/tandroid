// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ek2 implements ocg {
    static {
        Pattern.compile("[0-9]+");
    }

    public static int a(int i, CharSequence charSequence) {
        char charAt;
        int length = charSequence.length();
        if (i < length) {
            char charAt2 = charSequence.charAt(i);
            if (charAt2 == 241) {
                return 4;
            }
            if (charAt2 >= '0' && charAt2 <= '9') {
                int i2 = i + 1;
                return (i2 >= length || (charAt = charSequence.charAt(i2)) < '0' || charAt > '9') ? 2 : 3;
            }
        }
        return 1;
    }

    public static boolean[] b(int i, ArrayList arrayList) {
        int i2 = i % ws7.n1;
        if (i2 < 0) {
            qf6.j("Unable to compute a valid input checksum");
            return null;
        }
        int[][] iArr = x93.a;
        arrayList.add(iArr[i2]);
        arrayList.add(iArr[106]);
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            for (int i5 : (int[]) obj) {
                i3 += i5;
            }
        }
        boolean[] zArr = new boolean[i3];
        int size2 = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size2) {
            Object obj2 = arrayList.get(i7);
            i7++;
            boolean z = true;
            int i8 = 0;
            int i9 = i6;
            for (int i10 : (int[]) obj2) {
                int i11 = 0;
                while (i11 < i10) {
                    zArr[i9] = z;
                    i11++;
                    i9++;
                }
                i8 += i10;
                z = !z;
            }
            i6 += i8;
        }
        return zArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0242, code lost:
    
        if (r10 == 101) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x025f, code lost:
    
        if (r12 <= 244) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0289, code lost:
    
        if (a(r5 + 3, r29) == 3) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x02a8, code lost:
    
        r9 = 99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x029a, code lost:
    
        if (r9 == 2) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x02a6, code lost:
    
        if (r12 == 3) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00fd, code lost:
    
        return r18;
     */
    @Override // ocg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final il0 x(String str, ug0 ug0Var, EnumMap enumMap) {
        int i;
        int i2;
        int i3;
        boolean[] b;
        int i4;
        int i5;
        int i6;
        int a;
        int i7;
        int i8;
        char c;
        il0 il0Var = null;
        if (str.isEmpty()) {
            qf6.j("Found empty contents");
            return null;
        }
        Set singleton = Collections.singleton(ug0.b);
        if (singleton != null && !singleton.contains(ug0Var)) {
            zw1.f("Can only encode ", singleton, ", but got ", ug0Var);
            return null;
        }
        q44 q44Var = q44.c;
        if (enumMap.containsKey(q44Var)) {
            i = Integer.parseInt(enumMap.get(q44Var).toString());
            if (i < 0) {
                qf6.j(loa.k(i, "Negative margin is not allowed: "));
                return null;
            }
        } else {
            i = 10;
        }
        q44 q44Var2 = q44.y;
        int i9 = 0;
        int i10 = 2;
        if (enumMap.containsKey(q44Var2)) {
            String obj = enumMap.get(q44Var2).toString();
            obj.getClass();
            switch (obj.hashCode()) {
                case 65:
                    if (obj.equals("A")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case ws7.C0 /* 66 */:
                    if (obj.equals("B")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case ws7.D0 /* 67 */:
                    if (obj.equals("C")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    i2 = 101;
                    break;
                case 1:
                    i2 = 100;
                    break;
                case 2:
                    i2 = 99;
                    break;
                default:
                    qf6.j("Unsupported code set hint: ".concat(obj));
                    return null;
            }
        } else {
            i2 = -1;
        }
        int length = str.length();
        int i11 = 0;
        while (true) {
            char c2 = ' ';
            if (i11 >= length) {
                il0 il0Var2 = il0Var;
                q44 q44Var3 = q44.H;
                if (enumMap.containsKey(q44Var3) && Boolean.parseBoolean(enumMap.get(q44Var3).toString())) {
                    uh2 uh2Var = new uh2((byte) 20, false);
                    int length2 = str.length();
                    Class cls = Integer.TYPE;
                    uh2Var.b = (int[][]) Array.newInstance((Class<?>) cls, 4, length2);
                    uh2Var.c = (int[][]) Array.newInstance((Class<?>) cls, 4, length2);
                    for (int i12 = length2 - 1; i12 >= 0; i12--) {
                        uh2Var.W(1, i12, str);
                        uh2Var.W(2, i12, str);
                        uh2Var.W(3, i12, str);
                    }
                    if (length2 > 0) {
                        uh2Var.W(4, 0, str);
                    }
                    ArrayList arrayList = new ArrayList();
                    int[] iArr = {0};
                    int[] iArr2 = {1};
                    i3 = 0;
                    int i13 = 4;
                    while (i9 < length2) {
                        int i14 = ((int[][]) uh2Var.c)[qp8.F(i13)][i9];
                        char c3 = c2;
                        int F = qp8.F(i14);
                        if (F == 0) {
                            uh2.e(arrayList, i9 == 0 ? 103 : 101, iArr, iArr2, i9);
                            i7 = 1;
                        } else if (F == 1) {
                            uh2.e(arrayList, i9 == 0 ? 104 : 100, iArr, iArr2, i9);
                            i7 = 2;
                        } else if (F != 2) {
                            if (F == 3) {
                                uh2.e(arrayList, 98, iArr, iArr2, i9);
                            }
                            i7 = i13;
                        } else {
                            uh2.e(arrayList, i9 == 0 ? 105 : 99, iArr, iArr2, i9);
                            i7 = 3;
                        }
                        if (i7 != 3) {
                            switch (str.charAt(i9)) {
                                case 241:
                                    i8 = 102;
                                    break;
                                case ws7.Q3 /* 242 */:
                                    i8 = 97;
                                    break;
                                case ws7.R3 /* 243 */:
                                    i8 = 96;
                                    break;
                                case ws7.S3 /* 244 */:
                                    if ((i7 != 1 || i14 == 4) && (i7 != 2 || i14 != 4)) {
                                        i8 = 100;
                                        break;
                                    } else {
                                        i8 = 101;
                                        break;
                                    }
                                default:
                                    i8 = str.charAt(i9) - ' ';
                                    break;
                            }
                            if (((i7 == 1 && i14 != 4) || (i7 == 2 && i14 == 4)) && i8 < 0) {
                                i8 += 96;
                            }
                            uh2.e(arrayList, i8, iArr, iArr2, i9);
                        } else if (str.charAt(i9) == 241) {
                            uh2.e(arrayList, ws7.m1, iArr, iArr2, i9);
                        } else {
                            uh2.e(arrayList, Integer.parseInt(str.substring(i9, i9 + 2)), iArr, iArr2, i9);
                            int i15 = i9 + 1;
                            if (i15 < length2) {
                                i9 = i15;
                            }
                        }
                        i9++;
                        i13 = i7;
                        c2 = c3;
                    }
                    uh2Var.b = il0Var2;
                    uh2Var.c = il0Var2;
                    b = b(iArr[0], arrayList);
                } else {
                    i3 = 0;
                    char c4 = ' ';
                    int length3 = str.length();
                    ArrayList arrayList2 = new ArrayList();
                    int i16 = 1;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i17 < length3) {
                        if (i2 == -1) {
                            int a2 = a(i17, str);
                            int i20 = 101;
                            if (a2 != i10) {
                                if (a2 == 1) {
                                    if (i17 < str.length()) {
                                        char charAt = str.charAt(i17);
                                        if (charAt >= c4) {
                                            if (i19 == 101) {
                                                if (charAt >= '`') {
                                                    if (charAt >= 241) {
                                                    }
                                                }
                                            }
                                        }
                                        i4 = 101;
                                    }
                                    i4 = 100;
                                } else {
                                    if (i19 != 101 || a2 != 4) {
                                        i20 = 99;
                                        if (i19 != 99) {
                                            if (i19 == 100) {
                                                if (a2 != 4 && (a = a(i17 + 2, str)) != 1 && a != 2) {
                                                    if (a != 4) {
                                                        int i21 = 3;
                                                        int i22 = i17 + 4;
                                                        while (true) {
                                                            int a3 = a(i22, str);
                                                            if (a3 == i21) {
                                                                i22 += 2;
                                                                i21 = 3;
                                                            }
                                                        }
                                                    }
                                                }
                                                i4 = 100;
                                            } else if (a2 == 4) {
                                                a2 = a(i17 + 1, str);
                                            }
                                        }
                                        i4 = i20;
                                    }
                                    i4 = 101;
                                }
                            }
                        } else {
                            i4 = i2;
                        }
                        if (i4 == i19) {
                            switch (str.charAt(i17)) {
                                case 241:
                                    c4 = ' ';
                                    i6 = ws7.m1;
                                    break;
                                case ws7.Q3 /* 242 */:
                                    c4 = ' ';
                                    i6 = 97;
                                    break;
                                case ws7.R3 /* 243 */:
                                    c4 = ' ';
                                    i6 = 96;
                                    break;
                                case ws7.S3 /* 244 */:
                                    c4 = ' ';
                                    if (i19 == 101) {
                                        i6 = 101;
                                        break;
                                    } else {
                                        i6 = 100;
                                        break;
                                    }
                                default:
                                    if (i19 != 100) {
                                        if (i19 != 101) {
                                            int i23 = i17 + 1;
                                            if (i23 == length3) {
                                                qf6.j("Bad number of characters for digit only encoding.");
                                                return null;
                                            }
                                            char charAt2 = str.charAt(i23);
                                            if (charAt2 < '0' || charAt2 > '9') {
                                                qf6.j(loa.k(charAt2, "Bad character in input for forced code set C: ASCII value="));
                                                return null;
                                            }
                                            i6 = Integer.parseInt(str.substring(i17, i17 + 2));
                                            i17 = i23;
                                        } else {
                                            char charAt3 = str.charAt(i17);
                                            int i24 = charAt3 - ' ';
                                            i6 = i24 < 0 ? charAt3 + '@' : i24;
                                        }
                                        c4 = ' ';
                                        break;
                                    } else {
                                        c4 = ' ';
                                        i6 = str.charAt(i17) - ' ';
                                        break;
                                    }
                                    break;
                            }
                            i17++;
                            i5 = i19;
                        } else {
                            c4 = ' ';
                            i5 = i4;
                            i6 = i19 == 0 ? i4 != 100 ? i4 != 101 ? 105 : 103 : 104 : i4;
                        }
                        arrayList2.add(x93.a[i6]);
                        i18 = ((i6 * i16) + i18) % ws7.n1;
                        if (i17 != 0) {
                            i16 = (i16 + 1) % ws7.n1;
                        }
                        i19 = i5;
                        i10 = 2;
                    }
                    b = b(i18, arrayList2);
                }
                int length4 = b.length;
                if (i < 0 || length4 + i > 2147483647L) {
                    qf6.j(loa.k(i, "Invalid margin: "));
                    return null;
                }
                int i25 = i + length4;
                int i26 = i3;
                int max = Math.max(i26, i25);
                int i27 = max / i25;
                int i28 = (max - (length4 * i27)) / 2;
                il0 il0Var3 = new il0(max, 1);
                int i29 = i26;
                while (i29 < length4) {
                    if (b[i29]) {
                        il0Var3.e(i28, i26, i27, 1);
                    }
                    i29++;
                    i28 += i27;
                }
                return il0Var3;
            }
            char charAt4 = str.charAt(i11);
            il0 il0Var4 = il0Var;
            switch (charAt4) {
                case 241:
                case ws7.Q3 /* 242 */:
                case ws7.R3 /* 243 */:
                case ws7.S3 /* 244 */:
                    break;
                default:
                    if (charAt4 > 127) {
                        qf6.j(loa.k(charAt4, "Bad character in input: ASCII value="));
                        return il0Var4;
                    }
                    break;
            }
            switch (i2) {
                case ws7.j1 /* 99 */:
                    if (charAt4 >= '0' && ((charAt4 <= '9' || charAt4 > 127) && charAt4 != 242 && charAt4 != 243 && charAt4 != 244)) {
                        break;
                    }
                    break;
                case ws7.k1 /* 100 */:
                    if (charAt4 < ' ') {
                        qf6.j(loa.k(charAt4, "Bad character in input for forced code set B: ASCII value="));
                        return il0Var4;
                    }
                    break;
                case 101:
                    if (charAt4 > '_' && charAt4 <= 127) {
                        qf6.j(loa.k(charAt4, "Bad character in input for forced code set A: ASCII value="));
                        return il0Var4;
                    }
                    break;
            }
            i11++;
            il0Var = il0Var4;
        }
    }
}
