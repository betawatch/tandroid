// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qe3 implements k95 {
    public final re3 a;
    public final rq2 b;

    public qe3(re3 re3Var, rq2 rq2Var) {
        this.a = re3Var;
        this.b = rq2Var;
    }

    @Override // k95
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // k95
    public final r95 f(Context context, boolean z) {
        return new se3(context, this.a, this.b);
    }

    @Override // u14
    public final long g(long j) {
        return j;
    }
}
