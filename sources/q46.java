// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q46 extends r3c {
    public final /* synthetic */ r46 H;
    public final rz3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q46(r46 r46Var, Context context) {
        super(context);
        this.H = r46Var;
        this.x = new rz3(this, (byte) 18);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rz3 rz3Var = this.x;
        cm.r(rz3Var);
        if (this.y) {
            cm.g3(rz3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm.r(this.x);
    }
}
