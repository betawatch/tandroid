// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oy5 extends wtb {
    public final /* synthetic */ py5 E;
    public final qw3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy5(py5 py5Var, Context context) {
        super(context);
        this.E = py5Var;
        this.x = new qw3(this, (byte) 18);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qw3 qw3Var = this.x;
        bm.r(qw3Var);
        if (this.y) {
            bm.g3(qw3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.x);
    }
}
