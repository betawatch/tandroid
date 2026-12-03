// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        x21 x21Var;
        Drawable[] drawableArr = PhotoViewer.e9;
        t31 t31Var = t31.x;
        if (t31Var == null || (x21Var = t31Var.e) == null) {
            return;
        }
        x21Var.updatePosition();
    }
}
