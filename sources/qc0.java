// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class qc0 implements k1a {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public qc0(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        m1a m1aVar = j2 == 0 ? m1a.c : new m1a(0L, j2);
        this.c = new j1a(m1aVar, m1aVar);
    }

    @Override // k1a
    public final boolean c() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // k1a
    public final boolean d() {
        byte b = this.a;
        return false;
    }

    @Override // k1a
    public final j1a e(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                sc0 sc0Var = (sc0) obj;
                j1a b2 = sc0Var.i[0].b(j);
                while (true) {
                    ci2[] ci2VarArr = sc0Var.i;
                    if (i >= ci2VarArr.length) {
                        return b2;
                    }
                    j1a b3 = ci2VarArr[i].b(j);
                    if (b3.a.b < b2.a.b) {
                        b2 = b3;
                    }
                    i++;
                }
            case 1:
                cl4 cl4Var = (cl4) obj;
                cl4Var.k.getClass();
                th2 th2Var = cl4Var.k;
                long[] jArr = (long[]) th2Var.b;
                long[] jArr2 = (long[]) th2Var.c;
                int f = xec.f(jArr, xec.j((cl4Var.e * j) / 1000000, 0L, cl4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = cl4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                m1a m1aVar = new m1a(j4, j3 + j5);
                if (j4 == j || f == jArr.length - 1) {
                    return new j1a(m1aVar, m1aVar);
                }
                int i3 = f + 1;
                return new j1a(m1aVar, new m1a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (j1a) obj;
        }
    }

    @Override // k1a
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((cl4) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public qc0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ qc0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
