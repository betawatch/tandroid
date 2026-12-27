// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class if0 implements bga {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public if0(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        dga dgaVar = j2 == 0 ? dga.c : new dga(0L, j2);
        this.c = new aga(dgaVar, dgaVar);
    }

    @Override // bga
    public final boolean c() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // bga
    public final boolean d() {
        byte b = this.a;
        return false;
    }

    @Override // bga
    public final aga e(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                kf0 kf0Var = (kf0) obj;
                aga b2 = kf0Var.i[0].b(j);
                while (true) {
                    bm2[] bm2VarArr = kf0Var.i;
                    if (i >= bm2VarArr.length) {
                        return b2;
                    }
                    aga b3 = bm2VarArr[i].b(j);
                    if (b3.a.b < b2.a.b) {
                        b2 = b3;
                    }
                    i++;
                }
            case 1:
                us4 us4Var = (us4) obj;
                us4Var.k.getClass();
                ts4 ts4Var = us4Var.k;
                long[] jArr = (long[]) ts4Var.b;
                long[] jArr2 = (long[]) ts4Var.c;
                int f = ufe.f(jArr, ufe.k((us4Var.e * j) / 1000000, 0L, us4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = us4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                dga dgaVar = new dga(j4, j3 + j5);
                if (j4 == j || f == jArr.length - 1) {
                    return new aga(dgaVar, dgaVar);
                }
                int i3 = f + 1;
                return new aga(dgaVar, new dga((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (aga) obj;
        }
    }

    @Override // bga
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((us4) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public if0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ if0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
