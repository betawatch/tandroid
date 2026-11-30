// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ok7 {
    public int a;
    public String b;
    public int c;
    public int d;
    public byte e;
    public int f;
    public int g;

    public final boolean a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return false;
        }
        this.a = i2;
        this.b = ekd.a[3 - i3];
        int i6 = ekd.b[i5];
        this.d = i6;
        if (i2 == 2) {
            i6 /= 2;
            this.d = i6;
        } else if (i2 == 0) {
            i6 /= 4;
            this.d = i6;
        }
        int i7 = (i >>> 9) & 1;
        int i8 = 1152;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    vd8.d();
                    return false;
                }
                i8 = 384;
            }
        } else if (i2 != 3) {
            i8 = 576;
        }
        this.g = i8;
        if (i3 == 3) {
            int i9 = i2 == 3 ? ekd.c[i4 - 1] : ekd.d[i4 - 1];
            this.f = i9;
            this.c = uv6.z(i9, 12, i6, i7) << 2;
        } else {
            int i10 = lq7.Z1;
            if (i2 == 3) {
                int i11 = i3 == 2 ? ekd.e[i4 - 1] : ekd.f[i4 - 1];
                this.f = i11;
                this.c = uv6.z(i11, lq7.Z1, i6, i7);
            } else {
                int i12 = ekd.g[i4 - 1];
                this.f = i12;
                if (i3 == 1) {
                    i10 = 72;
                }
                this.c = uv6.z(i10, i12, i6, i7);
            }
        }
        this.e = ((i >> 6) & 3) == 3 ? (byte) 1 : (byte) 2;
        return true;
    }
}
