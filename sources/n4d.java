// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class n4d implements s5a {
    public final xu9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public n4d(xu9 xu9Var, int i, long j, long j2) {
        this.a = xu9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / xu9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // s5a
    public final boolean c() {
        return true;
    }

    @Override // s5a
    public final boolean d() {
        return false;
    }

    @Override // s5a
    public final r5a e(long j) {
        xu9 xu9Var = this.a;
        long j2 = this.d - 1;
        long j3 = wjc.j((xu9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = xu9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        u5a u5aVar = new u5a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new r5a(u5aVar, u5aVar);
        }
        long j5 = j3 + 1;
        return new r5a(u5aVar, new u5a(i(j5), (i * j5) + j4));
    }

    @Override // s5a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = wjc.a;
        return wjc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
