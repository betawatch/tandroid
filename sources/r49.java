// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class r49 {
    public final /* synthetic */ byte a;
    public final o0c b;
    public final r48 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public r49(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new o0c(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new r48();
                break;
            default:
                this.b = new o0c(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new r48();
                break;
        }
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static long c(r48 r48Var) {
        int i = r48Var.b;
        if (r48Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        r48Var.k(0, 9, bArr);
        r48Var.N(i);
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

    public final void a(hd3 hd3Var) {
        byte b = this.a;
        r48 r48Var = this.c;
        switch (b) {
            case 0:
                byte[] bArr = dkc.b;
                r48Var.L(bArr.length, bArr);
                this.d = true;
                hd3Var.f = 0;
                break;
            default:
                byte[] bArr2 = dkc.b;
                r48Var.L(bArr2.length, bArr2);
                this.d = true;
                hd3Var.f = 0;
                break;
        }
    }
}
