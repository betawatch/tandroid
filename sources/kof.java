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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class kof {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(gl3[] gl3VarArr, byte[] bArr) {
        int i = 0;
        for (gl3 gl3Var : gl3VarArr) {
            i += ((((gl3Var.g << 1) + 7) & (-8)) / 8) + b(bArr, gl3Var.a, gl3Var.b).getBytes(StandardCharsets.UTF_8).length + 16 + (gl3Var.e << 1) + gl3Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, rof.c)) {
            for (gl3 gl3Var2 : gl3VarArr) {
                j(byteArrayOutputStream, gl3Var2, b(bArr, gl3Var2.a, gl3Var2.b));
                l(byteArrayOutputStream, gl3Var2);
                int[] iArr = gl3Var2.h;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    hsg.f(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                k(byteArrayOutputStream, gl3Var2);
            }
        } else {
            for (gl3 gl3Var3 : gl3VarArr) {
                j(byteArrayOutputStream, gl3Var3, b(bArr, gl3Var3.a, gl3Var3.b));
            }
            for (gl3 gl3Var4 : gl3VarArr) {
                l(byteArrayOutputStream, gl3Var4);
                int[] iArr2 = gl3Var4.h;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    hsg.f(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                k(byteArrayOutputStream, gl3Var4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static String b(byte[] bArr, String str, String str2) {
        byte[] bArr2 = rof.e;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = rof.d;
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
                return w50.k(new StringBuilder(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int[] c(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) hsg.d(2, byteArrayInputStream);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static gl3[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, gl3[] gl3VarArr) {
        byte[] bArr3 = rof.f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, rof.g)) {
                dld.b("Unsupported meta version");
                return null;
            }
            int d = (int) hsg.d(2, fileInputStream);
            byte[] c = hsg.c(fileInputStream, (int) hsg.d(4, fileInputStream), (int) hsg.d(4, fileInputStream));
            if (fileInputStream.read() > 0) {
                dld.b("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
            try {
                gl3[] f = f(byteArrayInputStream, bArr2, d, gl3VarArr);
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
        if (Arrays.equals(rof.a, bArr2)) {
            dld.b("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            dld.b("Unsupported meta version");
            return null;
        }
        int d2 = (int) hsg.d(1, fileInputStream);
        byte[] c2 = hsg.c(fileInputStream, (int) hsg.d(4, fileInputStream), (int) hsg.d(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            dld.b("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(c2);
        try {
            gl3[] e = e(byteArrayInputStream2, d2, gl3VarArr);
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

    public static gl3[] e(ByteArrayInputStream byteArrayInputStream, int i, gl3[] gl3VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new gl3[0];
        }
        if (i != gl3VarArr.length) {
            dld.b("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int d = (int) hsg.d(2, byteArrayInputStream);
            iArr[i2] = (int) hsg.d(2, byteArrayInputStream);
            strArr[i2] = new String(hsg.b(d, byteArrayInputStream), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            gl3 gl3Var = gl3VarArr[i3];
            if (!gl3Var.b.equals(strArr[i3])) {
                dld.b("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            gl3Var.e = i4;
            gl3Var.h = c(byteArrayInputStream, i4);
        }
        return gl3VarArr;
    }

    public static gl3[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, gl3[] gl3VarArr) {
        gl3 gl3Var;
        if (byteArrayInputStream.available() == 0) {
            return new gl3[0];
        }
        if (i != gl3VarArr.length) {
            dld.b("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            hsg.d(2, byteArrayInputStream);
            String str = new String(hsg.b((int) hsg.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
            long d = hsg.d(4, byteArrayInputStream);
            int d2 = (int) hsg.d(2, byteArrayInputStream);
            if (gl3VarArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                for (int i3 = 0; i3 < gl3VarArr.length; i3++) {
                    if (gl3VarArr[i3].b.equals(substring)) {
                        gl3Var = gl3VarArr[i3];
                        break;
                    }
                }
            }
            gl3Var = null;
            if (gl3Var == null) {
                dld.b("Missing profile key: ".concat(str));
                return null;
            }
            gl3Var.d = d;
            int[] c = c(byteArrayInputStream, d2);
            if (Arrays.equals(bArr, rof.e)) {
                gl3Var.e = d2;
                gl3Var.h = c;
            }
        }
        return gl3VarArr;
    }

    public static gl3[] g(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, rof.b)) {
            dld.b("Unsupported version");
            return null;
        }
        int d = (int) hsg.d(1, fileInputStream);
        byte[] c = hsg.c(fileInputStream, (int) hsg.d(4, fileInputStream), (int) hsg.d(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            dld.b("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
        try {
            gl3[] h = h(byteArrayInputStream, str, d);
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

    public static gl3[] h(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new gl3[0];
        }
        gl3[] gl3VarArr = new gl3[i];
        for (int i3 = 0; i3 < i; i3++) {
            int d = (int) hsg.d(2, byteArrayInputStream);
            int d2 = (int) hsg.d(2, byteArrayInputStream);
            gl3VarArr[i3] = new gl3(str, new String(hsg.b(d, byteArrayInputStream), StandardCharsets.UTF_8), hsg.d(4, byteArrayInputStream), d2, (int) hsg.d(4, byteArrayInputStream), (int) hsg.d(4, byteArrayInputStream), new int[d2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            gl3 gl3Var = gl3VarArr[i4];
            int available = byteArrayInputStream.available();
            int i5 = gl3Var.f;
            int i6 = gl3Var.g;
            TreeMap treeMap = gl3Var.i;
            int i7 = available - i5;
            int i8 = i2;
            while (byteArrayInputStream.available() > i7) {
                i8 += (int) hsg.d(2, byteArrayInputStream);
                treeMap.put(Integer.valueOf(i8), 1);
                int d3 = (int) hsg.d(2, byteArrayInputStream);
                while (d3 > 0) {
                    hsg.d(2, byteArrayInputStream);
                    int d4 = (int) hsg.d(1, byteArrayInputStream);
                    if (d4 != 6 && d4 != 7) {
                        while (d4 > 0) {
                            hsg.d(1, byteArrayInputStream);
                            int i9 = i2;
                            int i10 = i4;
                            for (int d5 = (int) hsg.d(1, byteArrayInputStream); d5 > 0; d5--) {
                                hsg.d(2, byteArrayInputStream);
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
                dld.b("Read too much data during profile line parse");
                return null;
            }
            gl3Var.h = c(byteArrayInputStream, gl3Var.e);
            BitSet valueOf = BitSet.valueOf(hsg.b((((i6 << 1) + 7) & (-8)) / 8, byteArrayInputStream));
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
        return gl3VarArr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, gl3[] gl3VarArr) {
        int i;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = rof.a;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = rof.b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] a2 = a(gl3VarArr, bArr3);
                hsg.e(byteArrayOutputStream, gl3VarArr.length, 1);
                hsg.e(byteArrayOutputStream, a2.length, 4);
                byte[] a3 = hsg.a(a2);
                hsg.e(byteArrayOutputStream, a3.length, 4);
                byteArrayOutputStream.write(a3);
                return true;
            }
            byte[] bArr4 = rof.d;
            if (Arrays.equals(bArr, bArr4)) {
                hsg.e(byteArrayOutputStream, gl3VarArr.length, 1);
                for (gl3 gl3Var : gl3VarArr) {
                    int size = gl3Var.i.size() << 2;
                    String b2 = b(bArr4, gl3Var.a, gl3Var.b);
                    Charset charset = StandardCharsets.UTF_8;
                    hsg.f(byteArrayOutputStream, b2.getBytes(charset).length);
                    hsg.f(byteArrayOutputStream, gl3Var.h.length);
                    hsg.e(byteArrayOutputStream, size, 4);
                    hsg.e(byteArrayOutputStream, gl3Var.c, 4);
                    byteArrayOutputStream.write(b2.getBytes(charset));
                    Iterator it = gl3Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        hsg.f(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        hsg.f(byteArrayOutputStream, 0);
                    }
                    for (int i3 : gl3Var.h) {
                        hsg.f(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr5 = rof.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] a4 = a(gl3VarArr, bArr5);
                hsg.e(byteArrayOutputStream, gl3VarArr.length, 1);
                hsg.e(byteArrayOutputStream, a4.length, 4);
                byte[] a5 = hsg.a(a4);
                hsg.e(byteArrayOutputStream, a5.length, 4);
                byteArrayOutputStream.write(a5);
                return true;
            }
            byte[] bArr6 = rof.e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            hsg.f(byteArrayOutputStream, gl3VarArr.length);
            for (gl3 gl3Var2 : gl3VarArr) {
                String str = gl3Var2.a;
                TreeMap treeMap = gl3Var2.i;
                String b3 = b(bArr6, str, gl3Var2.b);
                Charset charset2 = StandardCharsets.UTF_8;
                hsg.f(byteArrayOutputStream, b3.getBytes(charset2).length);
                hsg.f(byteArrayOutputStream, treeMap.size());
                hsg.f(byteArrayOutputStream, gl3Var2.h.length);
                hsg.e(byteArrayOutputStream, gl3Var2.c, 4);
                byteArrayOutputStream.write(b3.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    hsg.f(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : gl3Var2.h) {
                    hsg.f(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            hsg.f(byteArrayOutputStream2, gl3VarArr.length);
            int i5 = 2;
            for (gl3 gl3Var3 : gl3VarArr) {
                hsg.e(byteArrayOutputStream2, gl3Var3.c, 4);
                hsg.e(byteArrayOutputStream2, gl3Var3.d, 4);
                hsg.e(byteArrayOutputStream2, gl3Var3.g, 4);
                String b4 = b(bArr2, gl3Var3.a, gl3Var3.b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = b4.getBytes(charset3).length;
                hsg.f(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(b4.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            saf safVar = new saf(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(safVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < gl3VarArr.length) {
                try {
                    gl3 gl3Var4 = gl3VarArr[i6];
                    hsg.f(byteArrayOutputStream3, i6);
                    hsg.f(byteArrayOutputStream3, gl3Var4.e);
                    i7 = i7 + 4 + (gl3Var4.e << 1);
                    int[] iArr = gl3Var4.h;
                    int length3 = iArr.length;
                    int i8 = i2;
                    while (i2 < length3) {
                        int i9 = iArr[i2];
                        hsg.f(byteArrayOutputStream3, i9 - i8);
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
            saf safVar2 = new saf(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(safVar2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i11 = 0;
            int i12 = 0;
            while (i11 < gl3VarArr.length) {
                try {
                    gl3 gl3Var5 = gl3VarArr[i11];
                    Iterator it3 = gl3Var5.i.entrySet().iterator();
                    int i13 = 0;
                    while (it3.hasNext()) {
                        i13 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        k(byteArrayOutputStream4, gl3Var5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            l(byteArrayOutputStream4, gl3Var5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            hsg.f(byteArrayOutputStream3, i11);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i12 + 6;
                            ArrayList arrayList4 = arrayList3;
                            hsg.e(byteArrayOutputStream3, length4, 4);
                            hsg.f(byteArrayOutputStream3, i13);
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
            saf safVar3 = new saf(4, true, byteArray5);
            byteArrayOutputStream3.close();
            arrayList2.add(safVar3);
            long size2 = 12 + (arrayList2.size() << 4);
            hsg.e(byteArrayOutputStream, arrayList2.size(), 4);
            int i15 = 0;
            while (i15 < arrayList2.size()) {
                saf safVar4 = (saf) arrayList2.get(i15);
                int i16 = safVar4.a;
                byte[] bArr7 = safVar4.b;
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
                hsg.e(byteArrayOutputStream, i, 4);
                hsg.e(byteArrayOutputStream, size2, 4);
                if (safVar4.c) {
                    long length5 = bArr7.length;
                    byte[] a6 = hsg.a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(a6);
                    hsg.e(byteArrayOutputStream, a6.length, 4);
                    hsg.e(byteArrayOutputStream, length5, 4);
                    length = a6.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    hsg.e(byteArrayOutputStream, bArr7.length, 4);
                    hsg.e(byteArrayOutputStream, 0L, 4);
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

    public static void j(ByteArrayOutputStream byteArrayOutputStream, gl3 gl3Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        hsg.f(byteArrayOutputStream, str.getBytes(charset).length);
        hsg.f(byteArrayOutputStream, gl3Var.e);
        hsg.e(byteArrayOutputStream, gl3Var.f, 4);
        hsg.e(byteArrayOutputStream, gl3Var.c, 4);
        hsg.e(byteArrayOutputStream, gl3Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, gl3 gl3Var) {
        byte[] bArr = new byte[(((gl3Var.g << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : gl3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + gl3Var.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (i2 % 8)));
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, gl3 gl3Var) {
        int i = 0;
        for (Map.Entry entry : gl3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                hsg.f(byteArrayOutputStream, intValue - i);
                hsg.f(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }
}
