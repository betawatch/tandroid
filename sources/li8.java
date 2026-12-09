// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li8 implements ValueAnimator.AnimatorUpdateListener {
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
