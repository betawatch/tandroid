// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nz5 extends qvb {
    public final /* synthetic */ oz5 E;
    public final ex3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz5(oz5 oz5Var, Context context) {
        super(context);
        this.E = oz5Var;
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
