// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class jk6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk6 b;

    public /* synthetic */ jk6(kk6 kk6Var, byte b) {
        this.a = b;
        this.b = kk6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kk6 kk6Var = this.b;
        switch (b) {
            case 0:
                if (gl.B1()) {
                    kk6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (kk6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kk6Var.getParent()).removeView(kk6Var);
                }
                kk6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                kk6 kk6Var = this.b;
                kk6Var.c.setVisibility(8);
                int measuredWidth = (int) (kk6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (kk6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(etb.w0(null, etb.d6, false));
                kk6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / or7.f2));
                kk6Var.d.setBackground(new BitmapDrawable(kk6Var.getContext().getResources(), createBitmap));
                kk6Var.d.setAlpha(0.0f);
                kk6Var.d.setVisibility(0);
                kk6Var.b.addView(kk6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
