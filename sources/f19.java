// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class f19 {
    public final /* synthetic */ byte a;
    public final rwb b;
    public final i18 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public f19(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new rwb(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new i18();
                break;
            default:
                this.b = new rwb(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new i18();
                break;
        }
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static long c(i18 i18Var) {
        int i = i18Var.b;
        if (i18Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        i18Var.k(0, 9, bArr);
        i18Var.N(i);
        byte b = bArr[0];
        if ((b & 196) != 68) {
            return -9223372036854775807L;
        }
        byte b2 = bArr[2];
        if ((b2 & 4) != 4) {
            return -9223372036854775807L;
        }
        byte b3 = bArr[4];
        if ((b3 & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return -9223372036854775807L;
        }
        long j = b;
        long j2 = b2;
        return (((56 & j) >> 3) << 30) | ((j & 3) << 28) | ((bArr[1] & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((j2 & 3) << 13) | ((bArr[3] & 255) << 5) | ((b3 & 248) >> 3);
    }

    public final void a(ob3 ob3Var) {
        byte b = this.a;
        i18 i18Var = this.c;
        switch (b) {
            case 0:
                byte[] bArr = egc.b;
                i18Var.L(bArr.length, bArr);
                this.d = true;
                ob3Var.f = 0;
                break;
            default:
                byte[] bArr2 = egc.b;
                i18Var.L(bArr2.length, bArr2);
                this.d = true;
                ob3Var.f = 0;
                break;
        }
    }
}
