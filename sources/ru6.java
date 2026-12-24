// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ru6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su6 b;

    public /* synthetic */ ru6(su6 su6Var, byte b) {
        this.a = b;
        this.b = su6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        su6 su6Var = this.b;
        switch (b) {
            case 0:
                if (cn.E1()) {
                    su6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (su6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) su6Var.getParent()).removeView(su6Var);
                }
                su6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                su6 su6Var = this.b;
                su6Var.c.setVisibility(8);
                int measuredWidth = (int) (su6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (su6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(l8c.v0(null, l8c.X5, false));
                su6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / j38.f2));
                su6Var.d.setBackground(new BitmapDrawable(su6Var.getContext().getResources(), createBitmap));
                su6Var.d.setAlpha(0.0f);
                su6Var.d.setVisibility(0);
                su6Var.b.addView(su6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
