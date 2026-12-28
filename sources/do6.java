// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class do6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo6 b;

    public /* synthetic */ do6(eo6 eo6Var, byte b) {
        this.a = b;
        this.b = eo6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eo6 eo6Var = this.b;
        switch (b) {
            case 0:
                if (nm.E1()) {
                    eo6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (eo6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) eo6Var.getParent()).removeView(eo6Var);
                }
                eo6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                eo6 eo6Var = this.b;
                eo6Var.c.setVisibility(8);
                int measuredWidth = (int) (eo6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (eo6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(aje.v0(null, aje.X5, false));
                eo6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / yv7.f2));
                eo6Var.d.setBackground(new BitmapDrawable(eo6Var.getContext().getResources(), createBitmap));
                eo6Var.d.setAlpha(0.0f);
                eo6Var.d.setVisibility(0);
                eo6Var.b.addView(eo6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
