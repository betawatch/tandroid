// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nq8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        y41 y41Var;
        Drawable[] drawableArr = PhotoViewer.i9;
        u51 u51Var = u51.x;
        if (u51Var == null || (y41Var = u51Var.e) == null) {
            return;
        }
        y41Var.updatePosition();
    }
}
