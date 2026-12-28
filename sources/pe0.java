// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class pe0 implements f7a {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public pe0(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        h7a h7aVar = j2 == 0 ? h7a.c : new h7a(0L, j2);
        this.c = new e7a(h7aVar, h7aVar);
    }

    @Override // f7a
    public final boolean d() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // f7a
    public final boolean e() {
        byte b = this.a;
        return false;
    }

    @Override // f7a
    public final e7a f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                re0 re0Var = (re0) obj;
                e7a b2 = re0Var.i[0].b(j);
                while (true) {
                    oj2[] oj2VarArr = re0Var.i;
                    if (i >= oj2VarArr.length) {
                        return b2;
                    }
                    e7a b3 = oj2VarArr[i].b(j);
                    if (b3.a.b < b2.a.b) {
                        b2 = b3;
                    }
                    i++;
                }
            case 1:
                yo4 yo4Var = (yo4) obj;
                yo4Var.k.getClass();
                jf4 jf4Var = yo4Var.k;
                long[] jArr = (long[]) jf4Var.b;
                long[] jArr2 = (long[]) jf4Var.c;
                int f = t7f.f(jArr, t7f.k((yo4Var.e * j) / 1000000, 0L, yo4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = yo4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                h7a h7aVar = new h7a(j4, j3 + j5);
                if (j4 == j || f == jArr.length - 1) {
                    return new e7a(h7aVar, h7aVar);
                }
                int i3 = f + 1;
                return new e7a(h7aVar, new h7a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (e7a) obj;
        }
    }

    @Override // f7a
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((yo4) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pe0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ pe0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
