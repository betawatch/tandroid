package org.telegram.utils.code.highlight;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class PrismaHighlighter implements AutoCloseable {
    public long a;
    public final String[] b;
    public final d39 c;

    public PrismaHighlighter(byte[] bArr) {
        if (bArr == null) {
            pod.j("grammars");
            throw null;
        }
        long nativeCreate = nativeCreate(bArr);
        this.a = nativeCreate;
        if (nativeCreate == 0) {
            qac.g("Native highlighter was not created");
            throw null;
        }
        try {
            String[] nativeGetTokenNames = nativeGetTokenNames(nativeCreate);
            this.b = nativeGetTokenNames;
            if (nativeGetTokenNames == null || nativeGetTokenNames.length == 0 || !"".equals(nativeGetTokenNames[0])) {
                throw new IllegalStateException("Invalid native token name table");
            }
            this.c = new d39(nativeGetTokenNames);
        } catch (Error | RuntimeException e) {
            close();
            throw e;
        }
    }

    public static boolean b(int i, String str) {
        return i > 0 && i < str.length() && Character.isHighSurrogate(str.charAt(i + (-1))) && Character.isLowSurrogate(str.charAt(i));
    }

    public static void e(int i, String str, int[] iArr) {
        if (iArr == null || iArr.length % 5 != 0) {
            qac.g("Invalid native token array");
            return;
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < iArr.length) {
            int i4 = iArr[i2];
            int i5 = iArr[i2 + 1];
            int i6 = iArr[i2 + 2];
            int i7 = iArr[i2 + 3];
            int i8 = iArr[i2 + 4];
            if (i4 < i3 || i5 <= i4 || i5 > str.length() || i6 < 0 || i6 >= i || i7 < 0 || i7 >= i || i8 < -1 || i8 >= i2 / 5 || b(i4, str) || b(i5, str)) {
                qac.g("Invalid native token range");
                return;
            }
            if (i8 >= 0) {
                int i9 = i8 * 5;
                if (i4 < iArr[i9] || i5 > iArr[i9 + 1]) {
                    qac.g("Native token is outside its parent");
                    return;
                }
            }
            i2 += 5;
            i3 = i4;
        }
    }

    private static native long nativeCreate(byte[] bArr);

    private static native void nativeDestroy(long j);

    private static native String[] nativeGetLanguages(long j);

    private static native String[] nativeGetTokenNames(long j);

    private static native int[] nativeHighlight(long j, String str, String str2);

    public final synchronized String[] a() {
        long j;
        j = this.a;
        if (j == 0) {
            throw new IllegalStateException("Highlighter is closed");
        }
        return nativeGetLanguages(j);
    }

    @Override // java.lang.AutoCloseable
    public final synchronized void close() {
        long j = this.a;
        if (j != 0) {
            nativeDestroy(j);
            this.a = 0L;
        }
    }

    public final synchronized lf6 d(String str, String str2) {
        int[] nativeHighlight;
        long j = this.a;
        if (j == 0) {
            throw new IllegalStateException("Highlighter is closed");
        }
        if (str == null) {
            throw new NullPointerException("text");
        }
        nativeHighlight = nativeHighlight(j, str, str2);
        e(this.b.length, str, nativeHighlight);
        return new lf6(nativeHighlight, this.c);
    }
}
