// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf8 implements ValueAnimator.AnimatorUpdateListener {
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
