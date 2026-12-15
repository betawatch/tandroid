// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        i31 i31Var;
        Drawable[] drawableArr = PhotoViewer.f9;
        e41 e41Var = e41.x;
        if (e41Var == null || (i31Var = e41Var.e) == null) {
            return;
        }
        i31Var.updatePosition();
    }
}
