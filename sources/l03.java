// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l03 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new l03());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        yaa yaaVar = (yaa) view;
        yaaVar.w = (t8d) d3fVar.H;
        yaaVar.f();
        yaaVar.setDivider(z);
        yaaVar.c(d3fVar.e, false);
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.K(d3fVar2);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        yaa yaaVar = new yaa(context, wieVar);
        yaaVar.setBackground(null);
        return yaaVar;
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.L(d3fVar2);
    }
}
