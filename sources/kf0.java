// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class kf0 implements iga {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public kf0(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        kga kgaVar = j2 == 0 ? kga.c : new kga(0L, j2);
        this.c = new hga(kgaVar, kgaVar);
    }

    @Override // iga
    public final boolean c() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // iga
    public final boolean e() {
        byte b = this.a;
        return false;
    }

    @Override // iga
    public final hga f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                mf0 mf0Var = (mf0) obj;
                hga b2 = mf0Var.i[0].b(j);
                while (true) {
                    im2[] im2VarArr = mf0Var.i;
                    if (i >= im2VarArr.length) {
                        return b2;
                    }
                    hga b3 = im2VarArr[i].b(j);
                    if (b3.a.b < b2.a.b) {
                        b2 = b3;
                    }
                    i++;
                }
            case 1:
                bt4 bt4Var = (bt4) obj;
                bt4Var.k.getClass();
                at4 at4Var = bt4Var.k;
                long[] jArr = (long[]) at4Var.b;
                long[] jArr2 = (long[]) at4Var.c;
                int f = swc.f(jArr, swc.k((bt4Var.e * j) / 1000000, 0L, bt4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = bt4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                kga kgaVar = new kga(j4, j3 + j5);
                if (j4 == j || f == jArr.length - 1) {
                    return new hga(kgaVar, kgaVar);
                }
                int i3 = f + 1;
                return new hga(kgaVar, new kga((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (hga) obj;
        }
    }

    @Override // iga
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((bt4) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kf0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ kf0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
