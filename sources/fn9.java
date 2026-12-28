// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class fn9 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new fn9());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        gn9 gn9Var = (gn9) view;
        nm0 nm0Var = (nm0) d3fVar.H;
        en9 en9Var = (en9) d3fVar.I;
        gn9Var.a = nm0Var;
        gn9Var.I = en9Var;
        gn9Var.c(nm0Var);
        gn9Var.i();
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        gn9 gn9Var = new gn9(i, wieVar, context);
        gn9Var.setBackground(new uo9(aje.u0(aje.X5, wieVar)));
        return gn9Var;
    }

    @Override // c3f
    public final boolean f() {
        return false;
    }
}
