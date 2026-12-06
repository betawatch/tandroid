// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        d31 d31Var;
        Drawable[] drawableArr = PhotoViewer.e9;
        z31 z31Var = z31.x;
        if (z31Var == null || (d31Var = z31Var.e) == null) {
            return;
        }
        d31Var.updatePosition();
    }
}
