// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class od0 implements s5a {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public od0(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        u5a u5aVar = j2 == 0 ? u5a.c : new u5a(0L, j2);
        this.c = new r5a(u5aVar, u5aVar);
    }

    @Override // s5a
    public final boolean c() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // s5a
    public final boolean d() {
        byte b = this.a;
        return false;
    }

    @Override // s5a
    public final r5a e(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                qd0 qd0Var = (qd0) obj;
                r5a b2 = qd0Var.i[0].b(j);
                while (true) {
                    jj2[] jj2VarArr = qd0Var.i;
                    if (i >= jj2VarArr.length) {
                        return b2;
                    }
                    r5a b3 = jj2VarArr[i].b(j);
                    if (b3.a.b < b2.a.b) {
                        b2 = b3;
                    }
                    i++;
                }
            case 1:
                in4 in4Var = (in4) obj;
                in4Var.k.getClass();
                y17 y17Var = in4Var.k;
                long[] jArr = (long[]) y17Var.b;
                long[] jArr2 = (long[]) y17Var.c;
                int f = wjc.f(jArr, wjc.j((in4Var.e * j) / 1000000, 0L, in4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = in4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                u5a u5aVar = new u5a(j4, j3 + j5);
                if (j4 == j || f == jArr.length - 1) {
                    return new r5a(u5aVar, u5aVar);
                }
                int i3 = f + 1;
                return new r5a(u5aVar, new u5a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (r5a) obj;
        }
    }

    @Override // s5a
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((in4) this.c).b();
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
