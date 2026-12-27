// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        u41 u41Var;
        Drawable[] drawableArr = PhotoViewer.i9;
        q51 q51Var = q51.x;
        if (q51Var == null || (u41Var = q51Var.e) == null) {
            return;
        }
        u41Var.updatePosition();
    }
}
