// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        y21 y21Var;
        Drawable[] drawableArr = PhotoViewer.e9;
        u31 u31Var = u31.x;
        if (u31Var == null || (y21Var = u31Var.e) == null) {
            return;
        }
        y21Var.updatePosition();
    }
}
