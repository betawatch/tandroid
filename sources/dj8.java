// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj8 implements ValueAnimator.AnimatorUpdateListener {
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
