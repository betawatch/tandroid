// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ou6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pu6 b;

    public /* synthetic */ ou6(pu6 pu6Var, byte b) {
        this.a = b;
        this.b = pu6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pu6 pu6Var = this.b;
        switch (b) {
            case 0:
                if (cn.E1()) {
                    pu6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (pu6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) pu6Var.getParent()).removeView(pu6Var);
                }
                pu6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                pu6 pu6Var = this.b;
                pu6Var.c.setVisibility(8);
                int measuredWidth = (int) (pu6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (pu6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(d7c.v0(null, d7c.X5, false));
                pu6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / v28.f2));
                pu6Var.d.setBackground(new BitmapDrawable(pu6Var.getContext().getResources(), createBitmap));
                pu6Var.d.setAlpha(0.0f);
                pu6Var.d.setVisibility(0);
                pu6Var.b.addView(pu6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
