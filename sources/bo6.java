// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bo6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co6 b;

    public /* synthetic */ bo6(co6 co6Var, byte b) {
        this.a = b;
        this.b = co6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        co6 co6Var = this.b;
        switch (b) {
            case 0:
                if (bm.D1()) {
                    co6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (co6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) co6Var.getParent()).removeView(co6Var);
                }
                co6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                co6 co6Var = this.b;
                co6Var.c.setVisibility(8);
                int measuredWidth = (int) (co6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (co6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(gyb.v0(null, gyb.X5, false));
                co6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / uv7.f2));
                co6Var.d.setBackground(new BitmapDrawable(co6Var.getContext().getResources(), createBitmap));
                co6Var.d.setAlpha(0.0f);
                co6Var.d.setVisibility(0);
                co6Var.b.addView(co6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
