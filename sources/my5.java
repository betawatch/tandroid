// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class my5 extends rtb {
    public final /* synthetic */ ny5 E;
    public final ow3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my5(ny5 ny5Var, Context context) {
        super(context);
        this.E = ny5Var;
        this.x = new ow3(this, (byte) 18);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow3 ow3Var = this.x;
        am.r(ow3Var);
        if (this.y) {
            am.g3(ow3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        am.r(this.x);
    }
}
