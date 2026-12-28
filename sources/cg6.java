// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class cg6 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new cg6());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((dg6) view).set((ig6) d3fVar.H);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        dg6 dg6Var = new dg6(i, context, false);
        dg6Var.setLayoutParams(new wf9(-2, -2));
        return dg6Var;
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.H == d3fVar2.H;
    }
}
