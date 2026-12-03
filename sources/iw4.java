// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class iw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm0 b;

    public /* synthetic */ iw4(zm0 zm0Var, byte b) {
        this.a = b;
        this.b = zm0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zm0 zm0Var = this.b;
        switch (b) {
            case 0:
                ((sw4) zm0Var.c).invalidate();
                break;
            default:
                ((sw4) zm0Var.c).invalidate();
                break;
        }
    }
}
