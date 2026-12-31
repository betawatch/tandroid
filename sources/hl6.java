// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hl6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ il6 b;

    public /* synthetic */ hl6(il6 il6Var, byte b) {
        this.a = b;
        this.b = il6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        il6 il6Var = this.b;
        switch (b) {
            case 0:
                if (pm.E1()) {
                    il6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (il6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) il6Var.getParent()).removeView(il6Var);
                }
                il6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                il6 il6Var = this.b;
                il6Var.c.setVisibility(8);
                int measuredWidth = (int) (il6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (il6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(ave.v0(null, ave.X5, false));
                il6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / ws7.f2));
                il6Var.d.setBackground(new BitmapDrawable(il6Var.getContext().getResources(), createBitmap));
                il6Var.d.setAlpha(0.0f);
                il6Var.d.setVisibility(0);
                il6Var.b.addView(il6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
