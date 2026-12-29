// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ob3 implements f55 {
    public final pb3 a;
    public final xn2 b;

    public ob3(pb3 pb3Var, xn2 xn2Var) {
        this.a = pb3Var;
        this.b = xn2Var;
    }

    @Override // f55
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // f55
    public final m55 f(Context context, boolean z) {
        return new qb3(context, this.a, this.b);
    }

    @Override // qy3
    public final long g(long j) {
        return j;
    }
}
