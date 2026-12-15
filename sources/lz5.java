// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lz5 extends ovb {
    public final /* synthetic */ mz5 E;
    public final ex3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz5(mz5 mz5Var, Context context) {
        super(context);
        this.E = mz5Var;
        this.x = new ex3(this, (byte) 18);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex3 ex3Var = this.x;
        bm.r(ex3Var);
        if (this.y) {
            bm.g3(ex3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.x);
    }
}
