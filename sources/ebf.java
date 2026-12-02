// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class ebf {
    public static int a(int i, byte[] bArr, int i2, int i3, emd emdVar) {
        if ((i >>> 3) == 0) {
            throw new fwd("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return e(bArr, i2, emdVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return d(bArr, i2, emdVar) + emdVar.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new fwd("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = d(bArr, i2, emdVar);
            i6 = emdVar.a;
            if (i6 == i5) {
                break;
            }
            i2 = a(i6, bArr, i2, i3, emdVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw fwd.b();
        }
        return i2;
    }

    public static int b(int i, byte[] bArr, int i2, int i3, m9e m9eVar, emd emdVar) {
        if ((i >>> 3) == 0) {
            throw new fwd("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int e = e(bArr, i2, emdVar);
            m9eVar.a(i, Long.valueOf(emdVar.b));
            return e;
        }
        if (i4 == 1) {
            m9eVar.a(i, Long.valueOf(h(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int d = d(bArr, i2, emdVar);
            int i5 = emdVar.a;
            m9eVar.a(i, i5 == 0 ? pod.c : pod.i(d, i5, bArr));
            return d + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new fwd("Protocol message contained an invalid tag (zero).");
            }
            m9eVar.a(i, Integer.valueOf(f(i2, bArr)));
            return i2 + 4;
        }
        m9e b = m9e.b();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int d2 = d(bArr, i2, emdVar);
            int i8 = emdVar.a;
            if (i8 == i6) {
                i7 = i8;
                i2 = d2;
                break;
            }
            i2 = b(i8, bArr, d2, i3, b, emdVar);
            i7 = i8;
        }
        if (i2 > i3 || i7 != i6) {
            throw fwd.b();
        }
        m9eVar.a(i, b);
        return i2;
    }

    public static int c(int i, byte[] bArr, int i2, emd emdVar) {
        int i3;
        int i4 = i & es7.K1;
        int i5 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            i3 = b << 7;
        } else {
            int i6 = i4 | ((b & Byte.MAX_VALUE) << 7);
            int i7 = i2 + 2;
            byte b2 = bArr[i5];
            if (b2 >= 0) {
                emdVar.a = i6 | (b2 << 14);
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
                    emdVar.a = i8 | (b4 << 28);
                    return i9;
                }
                int i10 = i8 | ((b4 & Byte.MAX_VALUE) << 28);
                while (true) {
                    int i11 = i9 + 1;
                    if (bArr[i9] >= 0) {
                        emdVar.a = i10;
                        return i11;
                    }
                    i9 = i11;
                }
            }
        }
        emdVar.a = i4 | i3;
        return i5;
    }

    public static int d(byte[] bArr, int i, emd emdVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return c(b, bArr, i2, emdVar);
        }
        emdVar.a = b;
        return i2;
    }

    public static int e(byte[] bArr, int i, emd emdVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            emdVar.b = j;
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
        emdVar.b = j2;
        return i3;
    }

    public static int f(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static int g(byte[] bArr, int i, emd emdVar) {
        int d = d(bArr, i, emdVar);
        int i2 = emdVar.a;
        if (i2 == 0) {
            emdVar.c = "";
            return d;
        }
        int i3 = d + i2;
        if (!ube.a.b(bArr, d, i3)) {
            throw new fwd("Protocol message had invalid UTF-8.");
        }
        emdVar.c = new String(bArr, d, i2, oud.a);
        return i3;
    }

    public static long h(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static int i(byte[] bArr, int i, emd emdVar) {
        int d = d(bArr, i, emdVar);
        int i2 = emdVar.a;
        if (i2 == 0) {
            emdVar.c = pod.c;
            return d;
        }
        emdVar.c = pod.i(d, i2, bArr);
        return d + i2;
    }
}
