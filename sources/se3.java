// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class se3 implements m95 {
    public final te3 a;
    public final tq2 b;

    public se3(te3 te3Var, tq2 tq2Var) {
        this.a = te3Var;
        this.b = tq2Var;
    }

    @Override // m95
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // m95
    public final t95 f(Context context, boolean z) {
        return new ue3(context, this.a, this.b);
    }

    @Override // w14
    public final long g(long j) {
        return j;
    }
}
