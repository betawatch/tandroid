// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ee9 {
    public final /* synthetic */ byte a;
    public final lvd b;
    public final td8 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public ee9(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new lvd(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new td8();
                break;
            default:
                this.b = new lvd(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new td8();
                break;
        }
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static long c(td8 td8Var) {
        int i = td8Var.b;
        if (td8Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        td8Var.k(0, 9, bArr);
        td8Var.N(i);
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

    public final void a(og3 og3Var) {
        byte b = this.a;
        td8 td8Var = this.c;
        switch (b) {
            case 0:
                byte[] bArr = ufe.b;
                td8Var.L(bArr.length, bArr);
                this.d = true;
                og3Var.f = 0;
                break;
            default:
                byte[] bArr2 = ufe.b;
                td8Var.L(bArr2.length, bArr2);
                this.d = true;
                og3Var.f = 0;
                break;
        }
    }
}
