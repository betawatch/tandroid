// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class md5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd5 b;

    public /* synthetic */ md5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                rd5Var.b.setVisibility(8);
                rd5Var.F = false;
                rd5Var.G = 0.0f;
                break;
            default:
                rd5Var.e.setVisibility(8);
                break;
        }
    }
}
