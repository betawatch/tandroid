// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class a39 {
    public final /* synthetic */ byte a;
    public final syb b;
    public final d38 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public a39(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new syb(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new d38();
                break;
            default:
                this.b = new syb(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new d38();
                break;
        }
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static long c(d38 d38Var) {
        int i = d38Var.b;
        if (d38Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        d38Var.k(0, 9, bArr);
        d38Var.N(i);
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

    public final void a(bd3 bd3Var) {
        byte b = this.a;
        d38 d38Var = this.c;
        switch (b) {
            case 0:
                byte[] bArr = hic.b;
                d38Var.L(bArr.length, bArr);
                this.d = true;
                bd3Var.f = 0;
                break;
            default:
                byte[] bArr2 = hic.b;
                d38Var.L(bArr2.length, bArr2);
                this.d = true;
                bd3Var.f = 0;
                break;
        }
    }
}
