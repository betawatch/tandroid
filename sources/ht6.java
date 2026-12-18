// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ht6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it6 b;

    public /* synthetic */ ht6(it6 it6Var, byte b) {
        this.a = b;
        this.b = it6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        it6 it6Var = this.b;
        switch (b) {
            case 0:
                if (cm.D1()) {
                    it6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (it6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) it6Var.getParent()).removeView(it6Var);
                }
                it6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                it6 it6Var = this.b;
                it6Var.c.setVisibility(8);
                int measuredWidth = (int) (it6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (it6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(j6c.v0(null, j6c.X5, false));
                it6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / v18.f2));
                it6Var.d.setBackground(new BitmapDrawable(it6Var.getContext().getResources(), createBitmap));
                it6Var.d.setAlpha(0.0f);
                it6Var.d.setVisibility(0);
                it6Var.b.addView(it6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
