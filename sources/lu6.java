// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lu6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu6 b;

    public /* synthetic */ lu6(mu6 mu6Var, byte b) {
        this.a = b;
        this.b = mu6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mu6 mu6Var = this.b;
        switch (b) {
            case 0:
                if (an.E1()) {
                    mu6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (mu6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) mu6Var.getParent()).removeView(mu6Var);
                }
                mu6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                mu6 mu6Var = this.b;
                mu6Var.c.setVisibility(8);
                int measuredWidth = (int) (mu6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (mu6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(ord.v0(null, ord.X5, false));
                mu6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / e38.f2));
                mu6Var.d.setBackground(new BitmapDrawable(mu6Var.getContext().getResources(), createBitmap));
                mu6Var.d.setAlpha(0.0f);
                mu6Var.d.setVisibility(0);
                mu6Var.b.addView(mu6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
