// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mo7(ya4 ya4Var, s67 s67Var, boolean z) {
        this.c = ya4Var;
        this.d = s67Var;
        this.b = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                ya4 ya4Var = (ya4) frameLayout;
                if (ya4Var.getMessage() == ((s67) obj)) {
                    ya4Var.o(z, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                }
                break;
            default:
                ((hg8) frameLayout).i(z, (uu2) obj, valueAnimator);
                break;
        }
    }

    public /* synthetic */ mo7(hg8 hg8Var, boolean z, uu2 uu2Var) {
        this.c = hg8Var;
        this.b = z;
        this.d = uu2Var;
    }
}
