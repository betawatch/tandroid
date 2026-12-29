// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        t31 t31Var;
        Drawable[] drawableArr = PhotoViewer.m9;
        o41 o41Var = o41.x;
        if (o41Var == null || (t31Var = o41Var.e) == null) {
            return;
        }
        t31Var.updatePosition();
    }
}
