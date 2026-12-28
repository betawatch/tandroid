// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nb3 implements e55 {
    public final ob3 a;
    public final wn2 b;

    public nb3(ob3 ob3Var, wn2 wn2Var) {
        this.a = ob3Var;
        this.b = wn2Var;
    }

    @Override // e55
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // e55
    public final l55 f(Context context, boolean z) {
        return new pb3(context, this.a, this.b);
    }

    @Override // py3
    public final long g(long j) {
        return j;
    }
}
