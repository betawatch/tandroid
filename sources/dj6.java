// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dj6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej6 b;

    public /* synthetic */ dj6(ej6 ej6Var, byte b) {
        this.a = b;
        this.b = ej6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                if (pm.E1()) {
                    ej6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (ej6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ej6Var.getParent()).removeView(ej6Var);
                }
                ej6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ej6 ej6Var = this.b;
                ej6Var.c.setVisibility(8);
                int measuredWidth = (int) (ej6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (ej6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(eve.v0(null, eve.X5, false));
                ej6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / jq7.f2));
                ej6Var.d.setBackground(new BitmapDrawable(ej6Var.getContext().getResources(), createBitmap));
                ej6Var.d.setAlpha(0.0f);
                ej6Var.d.setVisibility(0);
                ej6Var.b.addView(ej6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
