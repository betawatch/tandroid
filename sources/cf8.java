// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        l21 l21Var;
        Drawable[] drawableArr = PhotoViewer.e9;
        h31 h31Var = h31.x;
        if (h31Var == null || (l21Var = h31Var.e) == null) {
            return;
        }
        l21Var.updatePosition();
    }
}
