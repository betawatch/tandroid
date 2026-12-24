// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nr8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a51 a51Var;
        Drawable[] drawableArr = PhotoViewer.i9;
        w51 w51Var = w51.x;
        if (w51Var == null || (a51Var = w51Var.e) == null) {
            return;
        }
        a51Var.updatePosition();
    }
}
