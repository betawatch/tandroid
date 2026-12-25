// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class dsf {
    public static int a(int i, byte[] bArr, int i2, int i3, d2e d2eVar) {
        if ((i >>> 3) == 0) {
            throw new ece("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return e(bArr, i2, d2eVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return d(bArr, i2, d2eVar) + d2eVar.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new ece("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = d(bArr, i2, d2eVar);
            i6 = d2eVar.a;
            if (i6 == i5) {
                break;
            }
            i2 = a(i6, bArr, i2, i3, d2eVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw ece.b();
        }
        return i2;
    }

    public static int b(int i, byte[] bArr, int i2, int i3, kpe kpeVar, d2e d2eVar) {
        if ((i >>> 3) == 0) {
            throw new ece("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int e = e(bArr, i2, d2eVar);
            kpeVar.a(i, Long.valueOf(d2eVar.b));
            return e;
        }
        if (i4 == 1) {
            kpeVar.a(i, Long.valueOf(h(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int d = d(bArr, i2, d2eVar);
            int i5 = d2eVar.a;
            kpeVar.a(i, i5 == 0 ? m4e.c : m4e.g(d, i5, bArr));
            return d + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new ece("Protocol message contained an invalid tag (zero).");
            }
            kpeVar.a(i, Integer.valueOf(f(i2, bArr)));
            return i2 + 4;
        }
        kpe b = kpe.b();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int d2 = d(bArr, i2, d2eVar);
            int i8 = d2eVar.a;
            if (i8 == i6) {
                i7 = i8;
                i2 = d2;
                break;
            }
            i2 = b(i8, bArr, d2, i3, b, d2eVar);
            i7 = i8;
        }
        if (i2 > i3 || i7 != i6) {
            throw ece.b();
        }
        kpeVar.a(i, b);
        return i2;
    }

    public static int c(int i, byte[] bArr, int i2, d2e d2eVar) {
        int i3;
        int i4 = i & v28.K1;
        int i5 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            i3 = b << 7;
        } else {
            int i6 = i4 | ((b & Byte.MAX_VALUE) << 7);
            int i7 = i2 + 2;
            byte b2 = bArr[i5];
            if (b2 >= 0) {
                d2eVar.a = i6 | (b2 << 14);
                return i7;
            }
            i4 = i6 | ((b2 & Byte.MAX_VALUE) << 14);
            i5 = i2 + 3;
            byte b3 = bArr[i7];
            if (b3 >= 0) {
                i3 = b3 << 21;
            } else {
                int i8 = i4 | ((b3 & Byte.MAX_VALUE) << 21);
                int i9 = i2 + 4;
                byte b4 = bArr[i5];
                if (b4 >= 0) {
                    d2eVar.a = i8 | (b4 << 28);
                    return i9;
                }
                int i10 = i8 | ((b4 & Byte.MAX_VALUE) << 28);
                while (true) {
                    int i11 = i9 + 1;
                    if (bArr[i9] >= 0) {
                        d2eVar.a = i10;
                        return i11;
                    }
                    i9 = i11;
                }
            }
        }
        d2eVar.a = i4 | i3;
        return i5;
    }

    public static int d(byte[] bArr, int i, d2e d2eVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return c(b, bArr, i2, d2eVar);
        }
        d2eVar.a = b;
        return i2;
    }

    public static int e(byte[] bArr, int i, d2e d2eVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            d2eVar.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & Byte.MAX_VALUE) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        d2eVar.b = j2;
        return i3;
    }

    public static int f(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static int g(byte[] bArr, int i, d2e d2eVar) {
        int d = d(bArr, i, d2eVar);
        int i2 = d2eVar.a;
        if (i2 == 0) {
            d2eVar.c = "";
            return d;
        }
        int i3 = d + i2;
        if (!sre.a.b(bArr, d, i3)) {
            throw new ece("Protocol message had invalid UTF-8.");
        }
        d2eVar.c = new String(bArr, d, i2, nae.a);
        return i3;
    }

    public static long h(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static int i(byte[] bArr, int i, d2e d2eVar) {
        int d = d(bArr, i, d2eVar);
        int i2 = d2eVar.a;
        if (i2 == 0) {
            d2eVar.c = m4e.c;
            return d;
        }
        d2eVar.c = m4e.g(d, i2, bArr);
        return d + i2;
    }
}
