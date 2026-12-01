// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kk6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lk6 b;

    public /* synthetic */ kk6(lk6 lk6Var, byte b) {
        this.a = b;
        this.b = lk6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lk6 lk6Var = this.b;
        switch (b) {
            case 0:
                if (gl.B1()) {
                    lk6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (lk6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) lk6Var.getParent()).removeView(lk6Var);
                }
                lk6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                lk6 lk6Var = this.b;
                lk6Var.c.setVisibility(8);
                int measuredWidth = (int) (lk6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (lk6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(ctb.w0(null, ctb.d6, false));
                lk6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / nr7.f2));
                lk6Var.d.setBackground(new BitmapDrawable(lk6Var.getContext().getResources(), createBitmap));
                lk6Var.d.setAlpha(0.0f);
                lk6Var.d.setVisibility(0);
                lk6Var.b.addView(lk6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
