// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sm4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm4 b;

    public /* synthetic */ sm4(wm4 wm4Var, byte b) {
        this.a = b;
        this.b = wm4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                jq7.f(yhf.w0).d(new sh4(this, (byte) 9));
                break;
            default:
                jq7.f(yhf.w0).d(new sh4(this, (byte) 10));
                break;
        }
    }
}
