// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class er9 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new er9());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((fr9) view).g((nm0) d3fVar.H, (sp9) d3fVar.I);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new fr9(context, wieVar);
    }

    @Override // c3f
    public final boolean f() {
        return false;
    }
}
