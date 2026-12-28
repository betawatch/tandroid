// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a06 extends jge {
    public final /* synthetic */ b06 H;
    public final qu3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a06(b06 b06Var, Context context) {
        super(context);
        this.H = b06Var;
        this.x = new qu3(this, (byte) 21);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qu3 qu3Var = this.x;
        nm.r(qu3Var);
        if (this.y) {
            nm.i3(qu3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm.r(this.x);
    }
}
