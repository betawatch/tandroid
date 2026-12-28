// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class kn2 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new kn2());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        view.requestLayout();
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        ln2 ln2Var = new ln2(context, wieVar, (byte) 0);
        ln2Var.setIsSingleCell(true);
        ln2Var.setViewType(35);
        return ln2Var;
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.d == d3fVar2.d;
    }

    @Override // c3f
    public final boolean f() {
        return false;
    }
}
