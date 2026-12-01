// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf8 implements ValueAnimator.AnimatorUpdateListener {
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
