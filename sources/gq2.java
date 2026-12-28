// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gq2 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new gq2());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        long j = d3fVar.C;
        ((hq2) view).a((int) j, (int) (j >>> 32), d3fVar.k, d3fVar.m, d3fVar.o, d3fVar.r);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new hq2(wieVar, context, false);
    }
}
