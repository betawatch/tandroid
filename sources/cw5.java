// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cw5 extends lqb {
    public final /* synthetic */ dw5 E;
    public final mv3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw5(dw5 dw5Var, Context context) {
        super(context);
        this.E = dw5Var;
        this.x = new mv3(this, (byte) 18);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        mv3 mv3Var = this.x;
        gl.r(mv3Var);
        if (this.y) {
            gl.e3(mv3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.x);
    }
}
