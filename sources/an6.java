// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class an6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn6 b;

    public /* synthetic */ an6(bn6 bn6Var, byte b) {
        this.a = b;
        this.b = bn6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bn6 bn6Var = this.b;
        switch (b) {
            case 0:
                if (am.D1()) {
                    bn6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (bn6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) bn6Var.getParent()).removeView(bn6Var);
                }
                bn6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                bn6 bn6Var = this.b;
                bn6Var.c.setVisibility(8);
                int measuredWidth = (int) (bn6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (bn6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(jwb.x0(null, jwb.d6, false));
                bn6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / ru7.f2));
                bn6Var.d.setBackground(new BitmapDrawable(bn6Var.getContext().getResources(), createBitmap));
                bn6Var.d.setAlpha(0.0f);
                bn6Var.d.setVisibility(0);
                bn6Var.b.addView(bn6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
