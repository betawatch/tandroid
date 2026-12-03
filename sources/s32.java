// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s32 extends v86 {
    public final /* synthetic */ xr0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s32(xr0 xr0Var, Context context) {
        super(context);
        this.r = xr0Var;
    }

    @Override // v86
    public final int k(int i, View view) {
        return cn9.f(7.0f, ((u32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // v86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
