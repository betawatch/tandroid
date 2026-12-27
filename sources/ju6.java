// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ju6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku6 b;

    public /* synthetic */ ju6(ku6 ku6Var, byte b) {
        this.a = b;
        this.b = ku6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ku6 ku6Var = this.b;
        switch (b) {
            case 0:
                if (an.E1()) {
                    ku6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (ku6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ku6Var.getParent()).removeView(ku6Var);
                }
                ku6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ku6 ku6Var = this.b;
                ku6Var.c.setVisibility(8);
                int measuredWidth = (int) (ku6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (ku6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(fqd.v0(null, fqd.X5, false));
                ku6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / q28.f2));
                ku6Var.d.setBackground(new BitmapDrawable(ku6Var.getContext().getResources(), createBitmap));
                ku6Var.d.setAlpha(0.0f);
                ku6Var.d.setVisibility(0);
                ku6Var.b.addView(ku6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
