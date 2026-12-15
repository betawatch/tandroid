// default package

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class hsd {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(th3[] th3VarArr, byte[] bArr) {
        int i = 0;
        for (th3 th3Var : th3VarArr) {
            i += ((((th3Var.g << 1) + 7) & (-8)) / 8) + b(bArr, th3Var.a, th3Var.b).getBytes(StandardCharsets.UTF_8).length + 16 + (th3Var.e << 1) + th3Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, jsd.c)) {
            for (th3 th3Var2 : th3VarArr) {
                j(byteArrayOutputStream, th3Var2, b(bArr, th3Var2.a, th3Var2.b));
                l(byteArrayOutputStream, th3Var2);
                int[] iArr = th3Var2.h;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    ove.f(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                k(byteArrayOutputStream, th3Var2);
            }
        } else {
            for (th3 th3Var3 : th3VarArr) {
                j(byteArrayOutputStream, th3Var3, b(bArr, th3Var3.a, th3Var3.b));
            }
            for (th3 th3Var4 : th3VarArr) {
                l(byteArrayOutputStream, th3Var4);
                int[] iArr2 = th3Var4.h;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    ove.f(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                k(byteArrayOutputStream, th3Var4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static String b(byte[] bArr, String str, String str2) {
        byte[] bArr2 = jsd.e;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = jsd.d;
        String str3 = (equals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return o40.l(new StringBuilder(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int[] c(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) ove.d(2, byteArrayInputStream);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static th3[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, th3[] th3VarArr) {
        byte[] bArr3 = jsd.f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, jsd.g)) {
                vrb.b("Unsupported meta version");
                return null;
            }
            int d = (int) ove.d(2, fileInputStream);
            byte[] c = ove.c(fileInputStream, (int) ove.d(4, fileInputStream), (int) ove.d(4, fileInputStream));
            if (fileInputStream.read() > 0) {
                vrb.b("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
            try {
                th3[] f = f(byteArrayInputStream, bArr2, d, th3VarArr);
                byteArrayInputStream.close();
                return f;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(jsd.a, bArr2)) {
            vrb.b("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            vrb.b("Unsupported meta version");
            return null;
        }
        int d2 = (int) ove.d(1, fileInputStream);
        byte[] c2 = ove.c(fileInputStream, (int) ove.d(4, fileInputStream), (int) ove.d(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            vrb.b("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(c2);
        try {
            th3[] e = e(byteArrayInputStream2, d2, th3VarArr);
            byteArrayInputStream2.close();
            return e;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static th3[] e(ByteArrayInputStream byteArrayInputStream, int i, th3[] th3VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new th3[0];
        }
        if (i != th3VarArr.length) {
            vrb.b("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int d = (int) ove.d(2, byteArrayInputStream);
            iArr[i2] = (int) ove.d(2, byteArrayInputStream);
            strArr[i2] = new String(ove.b(d, byteArrayInputStream), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            th3 th3Var = th3VarArr[i3];
            if (!th3Var.b.equals(strArr[i3])) {
                vrb.b("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            th3Var.e = i4;
            th3Var.h = c(byteArrayInputStream, i4);
        }
        return th3VarArr;
    }

    public static th3[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, th3[] th3VarArr) {
        th3 th3Var;
        if (byteArrayInputStream.available() == 0) {
            return new th3[0];
        }
        if (i != th3VarArr.length) {
            vrb.b("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            ove.d(2, byteArrayInputStream);
            String str = new String(ove.b((int) ove.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
            long d = ove.d(4, byteArrayInputStream);
            int d2 = (int) ove.d(2, byteArrayInputStream);
            if (th3VarArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                for (int i3 = 0; i3 < th3VarArr.length; i3++) {
                    if (th3VarArr[i3].b.equals(substring)) {
                        th3Var = th3VarArr[i3];
                        break;
                    }
                }
            }
            th3Var = null;
            if (th3Var == null) {
                vrb.b("Missing profile key: ".concat(str));
                return null;
            }
            th3Var.d = d;
            int[] c = c(byteArrayInputStream, d2);
            if (Arrays.equals(bArr, jsd.e)) {
                th3Var.e = d2;
                th3Var.h = c;
            }
        }
        return th3VarArr;
    }

    public static th3[] g(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, jsd.b)) {
            vrb.b("Unsupported version");
            return null;
        }
        int d = (int) ove.d(1, fileInputStream);
        byte[] c = ove.c(fileInputStream, (int) ove.d(4, fileInputStream), (int) ove.d(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            vrb.b("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
        try {
            th3[] h = h(byteArrayInputStream, str, d);
            byteArrayInputStream.close();
            return h;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static th3[] h(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new th3[0];
        }
        th3[] th3VarArr = new th3[i];
        for (int i3 = 0; i3 < i; i3++) {
            int d = (int) ove.d(2, byteArrayInputStream);
            int d2 = (int) ove.d(2, byteArrayInputStream);
            th3VarArr[i3] = new th3(str, new String(ove.b(d, byteArrayInputStream), StandardCharsets.UTF_8), ove.d(4, byteArrayInputStream), d2, (int) ove.d(4, byteArrayInputStream), (int) ove.d(4, byteArrayInputStream), new int[d2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            th3 th3Var = th3VarArr[i4];
            int available = byteArrayInputStream.available();
            int i5 = th3Var.f;
            int i6 = th3Var.g;
            TreeMap treeMap = th3Var.i;
            int i7 = available - i5;
            int i8 = i2;
            while (byteArrayInputStream.available() > i7) {
                i8 += (int) ove.d(2, byteArrayInputStream);
                treeMap.put(Integer.valueOf(i8), 1);
                int d3 = (int) ove.d(2, byteArrayInputStream);
                while (d3 > 0) {
                    ove.d(2, byteArrayInputStream);
                    int d4 = (int) ove.d(1, byteArrayInputStream);
                    if (d4 != 6 && d4 != 7) {
                        while (d4 > 0) {
                            ove.d(1, byteArrayInputStream);
                            int i9 = i2;
                            int i10 = i4;
                            for (int d5 = (int) ove.d(1, byteArrayInputStream); d5 > 0; d5--) {
                                ove.d(2, byteArrayInputStream);
                            }
                            d4--;
                            i2 = i9;
                            i4 = i10;
                        }
                    }
                    d3--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i11 = i2;
            int i12 = i4;
            if (byteArrayInputStream.available() != i7) {
                vrb.b("Read too much data during profile line parse");
                return null;
            }
            th3Var.h = c(byteArrayInputStream, th3Var.e);
            BitSet valueOf = BitSet.valueOf(ove.b((((i6 << 1) + 7) & (-8)) / 8, byteArrayInputStream));
            for (int i13 = i11; i13 < i6; i13++) {
                int i14 = valueOf.get(i13) ? 2 : i11;
                if (valueOf.get(i13 + i6)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (num == null) {
                        num = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(num.intValue() | i14));
                }
            }
            i4 = i12 + 1;
            i2 = i11;
        }
        return th3VarArr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, th3[] th3VarArr) {
        int i;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = jsd.a;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = jsd.b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] a2 = a(th3VarArr, bArr3);
                ove.e(byteArrayOutputStream, th3VarArr.length, 1);
                ove.e(byteArrayOutputStream, a2.length, 4);
                byte[] a3 = ove.a(a2);
                ove.e(byteArrayOutputStream, a3.length, 4);
                byteArrayOutputStream.write(a3);
                return true;
            }
            byte[] bArr4 = jsd.d;
            if (Arrays.equals(bArr, bArr4)) {
                ove.e(byteArrayOutputStream, th3VarArr.length, 1);
                for (th3 th3Var : th3VarArr) {
                    int size = th3Var.i.size() << 2;
                    String b2 = b(bArr4, th3Var.a, th3Var.b);
                    Charset charset = StandardCharsets.UTF_8;
                    ove.f(byteArrayOutputStream, b2.getBytes(charset).length);
                    ove.f(byteArrayOutputStream, th3Var.h.length);
                    ove.e(byteArrayOutputStream, size, 4);
                    ove.e(byteArrayOutputStream, th3Var.c, 4);
                    byteArrayOutputStream.write(b2.getBytes(charset));
                    Iterator it = th3Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        ove.f(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        ove.f(byteArrayOutputStream, 0);
                    }
                    for (int i3 : th3Var.h) {
                        ove.f(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr5 = jsd.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] a4 = a(th3VarArr, bArr5);
                ove.e(byteArrayOutputStream, th3VarArr.length, 1);
                ove.e(byteArrayOutputStream, a4.length, 4);
                byte[] a5 = ove.a(a4);
                ove.e(byteArrayOutputStream, a5.length, 4);
                byteArrayOutputStream.write(a5);
                return true;
            }
            byte[] bArr6 = jsd.e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            ove.f(byteArrayOutputStream, th3VarArr.length);
            for (th3 th3Var2 : th3VarArr) {
                String str = th3Var2.a;
                TreeMap treeMap = th3Var2.i;
                String b3 = b(bArr6, str, th3Var2.b);
                Charset charset2 = StandardCharsets.UTF_8;
                ove.f(byteArrayOutputStream, b3.getBytes(charset2).length);
                ove.f(byteArrayOutputStream, treeMap.size());
                ove.f(byteArrayOutputStream, th3Var2.h.length);
                ove.e(byteArrayOutputStream, th3Var2.c, 4);
                byteArrayOutputStream.write(b3.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    ove.f(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : th3Var2.h) {
                    ove.f(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            ove.f(byteArrayOutputStream2, th3VarArr.length);
            int i5 = 2;
            for (th3 th3Var3 : th3VarArr) {
                ove.e(byteArrayOutputStream2, th3Var3.c, 4);
                ove.e(byteArrayOutputStream2, th3Var3.d, 4);
                ove.e(byteArrayOutputStream2, th3Var3.g, 4);
                String b4 = b(bArr2, th3Var3.a, th3Var3.b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = b4.getBytes(charset3).length;
                ove.f(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(b4.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            ned nedVar = new ned(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(nedVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < th3VarArr.length) {
                try {
                    th3 th3Var4 = th3VarArr[i6];
                    ove.f(byteArrayOutputStream3, i6);
                    ove.f(byteArrayOutputStream3, th3Var4.e);
                    i7 = i7 + 4 + (th3Var4.e << 1);
                    int[] iArr = th3Var4.h;
                    int length3 = iArr.length;
                    int i8 = i2;
                    while (i2 < length3) {
                        int i9 = iArr[i2];
                        ove.f(byteArrayOutputStream3, i9 - i8);
                        i2++;
                        i8 = i9;
                    }
                    i6++;
                    i2 = 0;
                } finally {
                }
            }
            int i10 = 2;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            ned nedVar2 = new ned(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(nedVar2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i11 = 0;
            int i12 = 0;
            while (i11 < th3VarArr.length) {
                try {
                    th3 th3Var5 = th3VarArr[i11];
                    Iterator it3 = th3Var5.i.entrySet().iterator();
                    int i13 = 0;
                    while (it3.hasNext()) {
                        i13 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        k(byteArrayOutputStream4, th3Var5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            l(byteArrayOutputStream4, th3Var5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            ove.f(byteArrayOutputStream3, i11);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i12 + 6;
                            ArrayList arrayList4 = arrayList3;
                            ove.e(byteArrayOutputStream3, length4, 4);
                            ove.f(byteArrayOutputStream3, i13);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i12 = i14 + length4;
                            i11++;
                            arrayList3 = arrayList4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            ned nedVar3 = new ned(4, true, byteArray5);
            byteArrayOutputStream3.close();
            arrayList2.add(nedVar3);
            long size2 = 12 + (arrayList2.size() << 4);
            ove.e(byteArrayOutputStream, arrayList2.size(), 4);
            int i15 = 0;
            while (i15 < arrayList2.size()) {
                ned nedVar4 = (ned) arrayList2.get(i15);
                int i16 = nedVar4.a;
                byte[] bArr7 = nedVar4.b;
                if (i16 == 1) {
                    i = 0;
                } else if (i16 == i10) {
                    i = 1;
                } else if (i16 == 3) {
                    i = 2;
                } else if (i16 == 4) {
                    i = 3;
                } else {
                    if (i16 != 5) {
                        throw null;
                    }
                    i = 4;
                }
                ove.e(byteArrayOutputStream, i, 4);
                ove.e(byteArrayOutputStream, size2, 4);
                if (nedVar4.c) {
                    long length5 = bArr7.length;
                    byte[] a6 = ove.a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(a6);
                    ove.e(byteArrayOutputStream, a6.length, 4);
                    ove.e(byteArrayOutputStream, length5, 4);
                    length = a6.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    ove.e(byteArrayOutputStream, bArr7.length, 4);
                    ove.e(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i15++;
                arrayList5 = arrayList;
                i10 = 2;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i17));
            }
            return true;
        } finally {
            try {
                byteArrayOutputStream2.close();
                throw th;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, th3 th3Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        ove.f(byteArrayOutputStream, str.getBytes(charset).length);
        ove.f(byteArrayOutputStream, th3Var.e);
        ove.e(byteArrayOutputStream, th3Var.f, 4);
        ove.e(byteArrayOutputStream, th3Var.c, 4);
        ove.e(byteArrayOutputStream, th3Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, th3 th3Var) {
        byte[] bArr = new byte[(((th3Var.g << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : th3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + th3Var.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (i2 % 8)));
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, th3 th3Var) {
        int i = 0;
        for (Map.Entry entry : th3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                ove.f(byteArrayOutputStream, intValue - i);
                ove.f(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }
}
