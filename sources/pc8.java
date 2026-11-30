// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a21 a21Var;
        Drawable[] drawableArr = PhotoViewer.d9;
        w21 w21Var = w21.x;
        if (w21Var == null || (a21Var = w21Var.e) == null) {
            return;
        }
        a21Var.updatePosition();
    }
}
