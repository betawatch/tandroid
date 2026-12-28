// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class fu9 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new fu9());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((hu9) view).d((nm0) d3fVar.H, (eu9) d3fVar.I, d3fVar.s);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        hu9 hu9Var = new hu9(context, wieVar);
        hu9Var.setBackground(new uo9(aje.u0(aje.X5, wieVar)));
        return hu9Var;
    }

    @Override // c3f
    public final boolean f() {
        return false;
    }
}
