// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class baf {
    public static int a(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i2;
        int i3;
        int a = caf.a(obj);
        int i4 = a & i;
        int b = b(i4, obj3);
        if (b != 0) {
            int i5 = ~i;
            int i6 = a & i5;
            int i7 = -1;
            while (true) {
                i2 = b - 1;
                i3 = iArr[i2];
                if ((i3 & i5) != i6 || !pef.a(obj, objArr[i2]) || (objArr2 != null && !pef.a(obj2, objArr2[i2]))) {
                    int i8 = i3 & i;
                    if (i8 == 0) {
                        break;
                    }
                    i7 = i2;
                    b = i8;
                }
            }
            int i9 = i3 & i;
            if (i7 == -1) {
                d(i4, i9, obj3);
                return i2;
            }
            iArr[i7] = (iArr[i7] & i5) | (i9 & i);
            return i2;
        }
        return -1;
    }

    public static int b(int i, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i] & 255 : obj instanceof short[] ? (char) ((short[]) obj)[i] : ((int[]) obj)[i];
    }

    public static Object c(int i) {
        if (i >= 2 && i <= 1073741824 && Integer.highestOneBit(i) == i) {
            return i <= 256 ? new byte[i] : i <= 65536 ? new short[i] : new int[i];
        }
        te6.i(nm9.j(i, "must be power of 2 between 2^1 and 2^30: "));
        return null;
    }

    public static void d(int i, int i2, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }
}
