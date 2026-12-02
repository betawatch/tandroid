// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
