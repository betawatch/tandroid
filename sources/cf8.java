// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        l21 l21Var;
        Drawable[] drawableArr = PhotoViewer.e9;
        h31 h31Var = h31.x;
        if (h31Var == null || (l21Var = h31Var.e) == null) {
            return;
        }
        l21Var.updatePosition();
    }
}
