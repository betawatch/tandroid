// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class nii {
    public static zbi a;

    public static int a(int i, byte[] bArr, int i2, int i3, fog fogVar) {
        if ((i >>> 3) == 0) {
            throw new cyg("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return f(bArr, i2, fogVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return d(bArr, i2, fogVar) + fogVar.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new cyg("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = d(bArr, i2, fogVar);
            i6 = fogVar.a;
            if (i6 == i5) {
                break;
            }
            i2 = a(i6, bArr, i2, i3, fogVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw cyg.b();
        }
        return i2;
    }

    public static int b(int i, byte[] bArr, int i2, int i3, ibh ibhVar, fog fogVar) {
        if ((i >>> 3) == 0) {
            throw new cyg("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int f = f(bArr, i2, fogVar);
            ibhVar.a(i, Long.valueOf(fogVar.b));
            return f;
        }
        if (i4 == 1) {
            ibhVar.a(i, Long.valueOf(j(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int d = d(bArr, i2, fogVar);
            int i5 = fogVar.a;
            ibhVar.a(i, i5 == 0 ? mqg.c : mqg.g(d, i5, bArr));
            return d + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new cyg("Protocol message contained an invalid tag (zero).");
            }
            ibhVar.a(i, Integer.valueOf(h(i2, bArr)));
            return i2 + 4;
        }
        ibh b = ibh.b();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int d2 = d(bArr, i2, fogVar);
            int i8 = fogVar.a;
            if (i8 == i6) {
                i7 = i8;
                i2 = d2;
                break;
            }
            i2 = b(i8, bArr, d2, i3, b, fogVar);
            i7 = i8;
        }
        if (i2 > i3 || i7 != i6) {
            throw cyg.b();
        }
        ibhVar.a(i, b);
        return i2;
    }

    public static int c(int i, byte[] bArr, int i2, fog fogVar) {
        int i3;
        int i4 = i & jq7.K1;
        int i5 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            i3 = b << 7;
        } else {
            int i6 = i4 | ((b & Byte.MAX_VALUE) << 7);
            int i7 = i2 + 2;
            byte b2 = bArr[i5];
            if (b2 >= 0) {
                fogVar.a = i6 | (b2 << 14);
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
                    fogVar.a = i8 | (b4 << 28);
                    return i9;
                }
                int i10 = i8 | ((b4 & Byte.MAX_VALUE) << 28);
                while (true) {
                    int i11 = i9 + 1;
                    if (bArr[i9] >= 0) {
                        fogVar.a = i10;
                        return i11;
                    }
                    i9 = i11;
                }
            }
        }
        fogVar.a = i4 | i3;
        return i5;
    }

    public static int d(byte[] bArr, int i, fog fogVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return c(b, bArr, i2, fogVar);
        }
        fogVar.a = b;
        return i2;
    }

    public static synchronized bhi e(igi igiVar) {
        bhi bhiVar;
        synchronized (nii.class) {
            zbi zbiVar = a;
            if (zbiVar == null) {
                zbiVar = new zbi((byte) 2);
                a = zbiVar;
            }
            bhiVar = (bhi) zbiVar.d(igiVar);
        }
        return bhiVar;
    }

    public static int f(byte[] bArr, int i, fog fogVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            fogVar.b = j;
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
        fogVar.b = j2;
        return i3;
    }

    public static synchronized bhi g() {
        bhi e;
        synchronized (nii.class) {
            e = e(new igi());
        }
        return e;
    }

    public static int h(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static int i(byte[] bArr, int i, fog fogVar) {
        int d = d(bArr, i, fogVar);
        int i2 = fogVar.a;
        if (i2 == 0) {
            fogVar.c = "";
            return d;
        }
        int i3 = d + i2;
        if (!qdh.a.b(bArr, d, i3)) {
            throw new cyg("Protocol message had invalid UTF-8.");
        }
        fogVar.c = new String(bArr, d, i2, mwg.a);
        return i3;
    }

    public static long j(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static int k(byte[] bArr, int i, fog fogVar) {
        int d = d(bArr, i, fogVar);
        int i2 = fogVar.a;
        if (i2 == 0) {
            fogVar.c = mqg.c;
            return d;
        }
        fogVar.c = mqg.g(d, i2, bArr);
        return d + i2;
    }
}
