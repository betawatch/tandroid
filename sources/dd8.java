// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        c31 c31Var;
        Drawable[] drawableArr = PhotoViewer.m9;
        w31 w31Var = w31.x;
        if (w31Var == null || (c31Var = w31Var.e) == null) {
            return;
        }
        c31Var.updatePosition();
    }
}
