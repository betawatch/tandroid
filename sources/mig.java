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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class mig {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(ki3[] ki3VarArr, byte[] bArr) {
        int i = 0;
        for (ki3 ki3Var : ki3VarArr) {
            i += ((((ki3Var.g << 1) + 7) & (-8)) / 8) + b(bArr, ki3Var.a, ki3Var.b).getBytes(StandardCharsets.UTF_8).length + 16 + (ki3Var.e << 1) + ki3Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, rig.c)) {
            for (ki3 ki3Var2 : ki3VarArr) {
                j(byteArrayOutputStream, ki3Var2, b(bArr, ki3Var2.a, ki3Var2.b));
                l(byteArrayOutputStream, ki3Var2);
                int[] iArr = ki3Var2.h;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    xmh.f(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                k(byteArrayOutputStream, ki3Var2);
            }
        } else {
            for (ki3 ki3Var3 : ki3VarArr) {
                j(byteArrayOutputStream, ki3Var3, b(bArr, ki3Var3.a, ki3Var3.b));
            }
            for (ki3 ki3Var4 : ki3VarArr) {
                l(byteArrayOutputStream, ki3Var4);
                int[] iArr2 = ki3Var4.h;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    xmh.f(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                k(byteArrayOutputStream, ki3Var4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static String b(byte[] bArr, String str, String str2) {
        byte[] bArr2 = rig.e;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = rig.d;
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
                return h50.k(new StringBuilder(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int[] c(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) xmh.d(2, byteArrayInputStream);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static ki3[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, ki3[] ki3VarArr) {
        byte[] bArr3 = rig.f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, rig.g)) {
                rfe.b("Unsupported meta version");
                return null;
            }
            int d = (int) xmh.d(2, fileInputStream);
            byte[] c = xmh.c(fileInputStream, (int) xmh.d(4, fileInputStream), (int) xmh.d(4, fileInputStream));
            if (fileInputStream.read() > 0) {
                rfe.b("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
            try {
                ki3[] f = f(byteArrayInputStream, bArr2, d, ki3VarArr);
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
        if (Arrays.equals(rig.a, bArr2)) {
            rfe.b("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            rfe.b("Unsupported meta version");
            return null;
        }
        int d2 = (int) xmh.d(1, fileInputStream);
        byte[] c2 = xmh.c(fileInputStream, (int) xmh.d(4, fileInputStream), (int) xmh.d(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            rfe.b("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(c2);
        try {
            ki3[] e = e(byteArrayInputStream2, d2, ki3VarArr);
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

    public static ki3[] e(ByteArrayInputStream byteArrayInputStream, int i, ki3[] ki3VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new ki3[0];
        }
        if (i != ki3VarArr.length) {
            rfe.b("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int d = (int) xmh.d(2, byteArrayInputStream);
            iArr[i2] = (int) xmh.d(2, byteArrayInputStream);
            strArr[i2] = new String(xmh.b(d, byteArrayInputStream), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            ki3 ki3Var = ki3VarArr[i3];
            if (!ki3Var.b.equals(strArr[i3])) {
                rfe.b("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            ki3Var.e = i4;
            ki3Var.h = c(byteArrayInputStream, i4);
        }
        return ki3VarArr;
    }

    public static ki3[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, ki3[] ki3VarArr) {
        ki3 ki3Var;
        if (byteArrayInputStream.available() == 0) {
            return new ki3[0];
        }
        if (i != ki3VarArr.length) {
            rfe.b("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            xmh.d(2, byteArrayInputStream);
            String str = new String(xmh.b((int) xmh.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
            long d = xmh.d(4, byteArrayInputStream);
            int d2 = (int) xmh.d(2, byteArrayInputStream);
            if (ki3VarArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                for (int i3 = 0; i3 < ki3VarArr.length; i3++) {
                    if (ki3VarArr[i3].b.equals(substring)) {
                        ki3Var = ki3VarArr[i3];
                        break;
                    }
                }
            }
            ki3Var = null;
            if (ki3Var == null) {
                rfe.b("Missing profile key: ".concat(str));
                return null;
            }
            ki3Var.d = d;
            int[] c = c(byteArrayInputStream, d2);
            if (Arrays.equals(bArr, rig.e)) {
                ki3Var.e = d2;
                ki3Var.h = c;
            }
        }
        return ki3VarArr;
    }

    public static ki3[] g(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, rig.b)) {
            rfe.b("Unsupported version");
            return null;
        }
        int d = (int) xmh.d(1, fileInputStream);
        byte[] c = xmh.c(fileInputStream, (int) xmh.d(4, fileInputStream), (int) xmh.d(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            rfe.b("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
        try {
            ki3[] h = h(byteArrayInputStream, str, d);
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

    public static ki3[] h(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new ki3[0];
        }
        ki3[] ki3VarArr = new ki3[i];
        for (int i3 = 0; i3 < i; i3++) {
            int d = (int) xmh.d(2, byteArrayInputStream);
            int d2 = (int) xmh.d(2, byteArrayInputStream);
            ki3VarArr[i3] = new ki3(str, new String(xmh.b(d, byteArrayInputStream), StandardCharsets.UTF_8), xmh.d(4, byteArrayInputStream), d2, (int) xmh.d(4, byteArrayInputStream), (int) xmh.d(4, byteArrayInputStream), new int[d2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            ki3 ki3Var = ki3VarArr[i4];
            int available = byteArrayInputStream.available();
            int i5 = ki3Var.f;
            int i6 = ki3Var.g;
            TreeMap treeMap = ki3Var.i;
            int i7 = available - i5;
            int i8 = i2;
            while (byteArrayInputStream.available() > i7) {
                i8 += (int) xmh.d(2, byteArrayInputStream);
                treeMap.put(Integer.valueOf(i8), 1);
                int d3 = (int) xmh.d(2, byteArrayInputStream);
                while (d3 > 0) {
                    xmh.d(2, byteArrayInputStream);
                    int d4 = (int) xmh.d(1, byteArrayInputStream);
                    if (d4 != 6 && d4 != 7) {
                        while (d4 > 0) {
                            xmh.d(1, byteArrayInputStream);
                            int i9 = i2;
                            int i10 = i4;
                            for (int d5 = (int) xmh.d(1, byteArrayInputStream); d5 > 0; d5--) {
                                xmh.d(2, byteArrayInputStream);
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
                rfe.b("Read too much data during profile line parse");
                return null;
            }
            ki3Var.h = c(byteArrayInputStream, ki3Var.e);
            BitSet valueOf = BitSet.valueOf(xmh.b((((i6 << 1) + 7) & (-8)) / 8, byteArrayInputStream));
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
        return ki3VarArr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, ki3[] ki3VarArr) {
        int i;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = rig.a;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = rig.b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] a2 = a(ki3VarArr, bArr3);
                xmh.e(byteArrayOutputStream, ki3VarArr.length, 1);
                xmh.e(byteArrayOutputStream, a2.length, 4);
                byte[] a3 = xmh.a(a2);
                xmh.e(byteArrayOutputStream, a3.length, 4);
                byteArrayOutputStream.write(a3);
                return true;
            }
            byte[] bArr4 = rig.d;
            if (Arrays.equals(bArr, bArr4)) {
                xmh.e(byteArrayOutputStream, ki3VarArr.length, 1);
                for (ki3 ki3Var : ki3VarArr) {
                    int size = ki3Var.i.size() << 2;
                    String b2 = b(bArr4, ki3Var.a, ki3Var.b);
                    Charset charset = StandardCharsets.UTF_8;
                    xmh.f(byteArrayOutputStream, b2.getBytes(charset).length);
                    xmh.f(byteArrayOutputStream, ki3Var.h.length);
                    xmh.e(byteArrayOutputStream, size, 4);
                    xmh.e(byteArrayOutputStream, ki3Var.c, 4);
                    byteArrayOutputStream.write(b2.getBytes(charset));
                    Iterator it = ki3Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        xmh.f(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        xmh.f(byteArrayOutputStream, 0);
                    }
                    for (int i3 : ki3Var.h) {
                        xmh.f(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr5 = rig.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] a4 = a(ki3VarArr, bArr5);
                xmh.e(byteArrayOutputStream, ki3VarArr.length, 1);
                xmh.e(byteArrayOutputStream, a4.length, 4);
                byte[] a5 = xmh.a(a4);
                xmh.e(byteArrayOutputStream, a5.length, 4);
                byteArrayOutputStream.write(a5);
                return true;
            }
            byte[] bArr6 = rig.e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            xmh.f(byteArrayOutputStream, ki3VarArr.length);
            for (ki3 ki3Var2 : ki3VarArr) {
                String str = ki3Var2.a;
                TreeMap treeMap = ki3Var2.i;
                String b3 = b(bArr6, str, ki3Var2.b);
                Charset charset2 = StandardCharsets.UTF_8;
                xmh.f(byteArrayOutputStream, b3.getBytes(charset2).length);
                xmh.f(byteArrayOutputStream, treeMap.size());
                xmh.f(byteArrayOutputStream, ki3Var2.h.length);
                xmh.e(byteArrayOutputStream, ki3Var2.c, 4);
                byteArrayOutputStream.write(b3.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    xmh.f(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : ki3Var2.h) {
                    xmh.f(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            xmh.f(byteArrayOutputStream2, ki3VarArr.length);
            int i5 = 2;
            for (ki3 ki3Var3 : ki3VarArr) {
                xmh.e(byteArrayOutputStream2, ki3Var3.c, 4);
                xmh.e(byteArrayOutputStream2, ki3Var3.d, 4);
                xmh.e(byteArrayOutputStream2, ki3Var3.g, 4);
                String b4 = b(bArr2, ki3Var3.a, ki3Var3.b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = b4.getBytes(charset3).length;
                xmh.f(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(b4.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            x4g x4gVar = new x4g(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(x4gVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < ki3VarArr.length) {
                try {
                    ki3 ki3Var4 = ki3VarArr[i6];
                    xmh.f(byteArrayOutputStream3, i6);
                    xmh.f(byteArrayOutputStream3, ki3Var4.e);
                    i7 = i7 + 4 + (ki3Var4.e << 1);
                    int[] iArr = ki3Var4.h;
                    int length3 = iArr.length;
                    int i8 = i2;
                    while (i2 < length3) {
                        int i9 = iArr[i2];
                        xmh.f(byteArrayOutputStream3, i9 - i8);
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
            x4g x4gVar2 = new x4g(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(x4gVar2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i11 = 0;
            int i12 = 0;
            while (i11 < ki3VarArr.length) {
                try {
                    ki3 ki3Var5 = ki3VarArr[i11];
                    Iterator it3 = ki3Var5.i.entrySet().iterator();
                    int i13 = 0;
                    while (it3.hasNext()) {
                        i13 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        k(byteArrayOutputStream4, ki3Var5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            l(byteArrayOutputStream4, ki3Var5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            xmh.f(byteArrayOutputStream3, i11);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i12 + 6;
                            ArrayList arrayList4 = arrayList3;
                            xmh.e(byteArrayOutputStream3, length4, 4);
                            xmh.f(byteArrayOutputStream3, i13);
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
            x4g x4gVar3 = new x4g(4, true, byteArray5);
            byteArrayOutputStream3.close();
            arrayList2.add(x4gVar3);
            long size2 = 12 + (arrayList2.size() << 4);
            xmh.e(byteArrayOutputStream, arrayList2.size(), 4);
            int i15 = 0;
            while (i15 < arrayList2.size()) {
                x4g x4gVar4 = (x4g) arrayList2.get(i15);
                int i16 = x4gVar4.a;
                byte[] bArr7 = x4gVar4.b;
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
                xmh.e(byteArrayOutputStream, i, 4);
                xmh.e(byteArrayOutputStream, size2, 4);
                if (x4gVar4.c) {
                    long length5 = bArr7.length;
                    byte[] a6 = xmh.a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(a6);
                    xmh.e(byteArrayOutputStream, a6.length, 4);
                    xmh.e(byteArrayOutputStream, length5, 4);
                    length = a6.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    xmh.e(byteArrayOutputStream, bArr7.length, 4);
                    xmh.e(byteArrayOutputStream, 0L, 4);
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

    public static void j(ByteArrayOutputStream byteArrayOutputStream, ki3 ki3Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        xmh.f(byteArrayOutputStream, str.getBytes(charset).length);
        xmh.f(byteArrayOutputStream, ki3Var.e);
        xmh.e(byteArrayOutputStream, ki3Var.f, 4);
        xmh.e(byteArrayOutputStream, ki3Var.c, 4);
        xmh.e(byteArrayOutputStream, ki3Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, ki3 ki3Var) {
        byte[] bArr = new byte[(((ki3Var.g << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : ki3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + ki3Var.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (i2 % 8)));
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, ki3 ki3Var) {
        int i = 0;
        for (Map.Entry entry : ki3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                xmh.f(byteArrayOutputStream, intValue - i);
                xmh.f(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }
}
