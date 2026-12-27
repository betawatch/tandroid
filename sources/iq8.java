// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        t41 t41Var;
        Drawable[] drawableArr = PhotoViewer.i9;
        p51 p51Var = p51.x;
        if (p51Var == null || (t41Var = p51Var.e) == null) {
            return;
        }
        t41Var.updatePosition();
    }
}
