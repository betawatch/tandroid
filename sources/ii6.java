// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ii6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji6 b;

    public /* synthetic */ ii6(ji6 ji6Var, byte b) {
        this.a = b;
        this.b = ji6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ji6 ji6Var = this.b;
        switch (b) {
            case 0:
                if (gl.B1()) {
                    ji6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (ji6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ji6Var.getParent()).removeView(ji6Var);
                }
                ji6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ji6 ji6Var = this.b;
                ji6Var.c.setVisibility(8);
                int measuredWidth = (int) (ji6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (ji6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(pqb.w0(null, pqb.d6, false));
                ji6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / ep7.f2));
                ji6Var.d.setBackground(new BitmapDrawable(ji6Var.getContext().getResources(), createBitmap));
                ji6Var.d.setAlpha(0.0f);
                ji6Var.d.setVisibility(0);
                ji6Var.b.addView(ji6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
