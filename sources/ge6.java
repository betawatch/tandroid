// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ge6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ he6 c;

    public /* synthetic */ ge6(he6 he6Var, float f, byte b) {
        this.a = b;
        this.c = he6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        he6 he6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = he6Var.f;
                int x0 = nwb.x0(null, nwb.y6, false);
                int x02 = nwb.x0(null, nwb.n6, false);
                he6Var.s = f;
                textView.setTextColor(vo2.f(f, x0, x02));
                break;
            default:
                TextView textView2 = he6Var.d;
                int x03 = nwb.x0(null, nwb.y6, false);
                int x04 = nwb.x0(null, nwb.n6, false);
                he6Var.x = f;
                textView2.setTextColor(vo2.f(f, x03, x04));
                break;
        }
    }
}
