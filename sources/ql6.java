// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ql6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl6 b;

    public /* synthetic */ ql6(rl6 rl6Var, byte b) {
        this.a = b;
        this.b = rl6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rl6 rl6Var = this.b;
        switch (b) {
            case 0:
                if (pl.C1()) {
                    rl6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (rl6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) rl6Var.getParent()).removeView(rl6Var);
                }
                rl6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                rl6 rl6Var = this.b;
                rl6Var.c.setVisibility(8);
                int measuredWidth = (int) (rl6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (rl6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(lvb.w0(null, lvb.d6, false));
                rl6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / rt7.f2));
                rl6Var.d.setBackground(new BitmapDrawable(rl6Var.getContext().getResources(), createBitmap));
                rl6Var.d.setAlpha(0.0f);
                rl6Var.d.setVisibility(0);
                rl6Var.b.addView(rl6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
