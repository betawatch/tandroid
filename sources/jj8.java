// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj8 implements ValueAnimator.AnimatorUpdateListener {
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
