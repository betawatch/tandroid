// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k64 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new k64());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        l64 l64Var = (l64) view;
        l64Var.n = (d8f) d3fVar.H;
        l64Var.r = d3fVar;
        l64Var.b(d3fVar.A, false);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new l64(context, wieVar);
    }
}
