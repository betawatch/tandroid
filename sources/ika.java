// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ika extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new ika());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        Object obj = d3fVar.H;
        if (obj instanceof r09) {
            r09 r09Var = (r09) obj;
            ((kka) view).b(d3fVar.m, r09Var.d, r09Var.e, z);
        } else if (obj instanceof ui7) {
            ((kka) view).a(d3fVar.m, ((ui7) obj).b, true, z);
        }
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new kka(context);
    }
}
