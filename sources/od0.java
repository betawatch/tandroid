// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class od0 implements k4a {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public od0(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        m4a m4aVar = j2 == 0 ? m4a.c : new m4a(0L, j2);
        this.c = new j4a(m4aVar, m4aVar);
    }

    @Override // k4a
    public final boolean c() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // k4a
    public final boolean d() {
        byte b = this.a;
        return false;
    }

    @Override // k4a
    public final j4a e(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                qd0 qd0Var = (qd0) obj;
                j4a b2 = qd0Var.i[0].b(j);
                while (true) {
                    kj2[] kj2VarArr = qd0Var.i;
                    if (i >= kj2VarArr.length) {
                        return b2;
                    }
                    j4a b3 = kj2VarArr[i].b(j);
                    if (b3.a.b < b2.a.b) {
                        b2 = b3;
                    }
                    i++;
                }
            case 1:
                zm4 zm4Var = (zm4) obj;
                zm4Var.k.getClass();
                o17 o17Var = zm4Var.k;
                long[] jArr = (long[]) o17Var.b;
                long[] jArr2 = (long[]) o17Var.c;
                int f = hic.f(jArr, hic.j((zm4Var.e * j) / 1000000, 0L, zm4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = zm4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                m4a m4aVar = new m4a(j4, j3 + j5);
                if (j4 == j || f == jArr.length - 1) {
                    return new j4a(m4aVar, m4aVar);
                }
                int i3 = f + 1;
                return new j4a(m4aVar, new m4a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (j4a) obj;
        }
    }

    @Override // k4a
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((zm4) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public od0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ od0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
