// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
