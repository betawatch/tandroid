// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q32 extends ub6 {
    public final /* synthetic */ r32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q32(r32 r32Var, Context context) {
        super(context);
        this.r = r32Var;
    }

    @Override // ub6
    public final int k(int i, View view) {
        return g59.f(7.0f, ((t32) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override // ub6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
