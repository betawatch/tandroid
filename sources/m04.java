// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m04 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ d24 c;

    public /* synthetic */ m04(d24 d24Var, boolean z, byte b) {
        this.a = b;
        this.c = d24Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d24 d24Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    d24Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    d24Var.H.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
