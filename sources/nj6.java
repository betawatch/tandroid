// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nj6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj6 b;

    public /* synthetic */ nj6(oj6 oj6Var, byte b) {
        this.a = b;
        this.b = oj6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oj6 oj6Var = this.b;
        switch (b) {
            case 0:
                if (hl.B1()) {
                    oj6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (oj6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) oj6Var.getParent()).removeView(oj6Var);
                }
                oj6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                oj6 oj6Var = this.b;
                oj6Var.c.setVisibility(8);
                int measuredWidth = (int) (oj6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (oj6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(xrb.w0(null, xrb.d6, false));
                oj6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / lq7.f2));
                oj6Var.d.setBackground(new BitmapDrawable(oj6Var.getContext().getResources(), createBitmap));
                oj6Var.d.setAlpha(0.0f);
                oj6Var.d.setVisibility(0);
                oj6Var.b.addView(oj6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
