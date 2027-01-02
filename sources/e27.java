// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e27 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ int f;
    public final /* synthetic */ KeyEvent.Callback g;

    public /* synthetic */ e27(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
        this.a = b;
        this.g = callback;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.f;
        float f = this.e;
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.b;
        KeyEvent.Callback callback = this.g;
        switch (b) {
            case 0:
                j27 j27Var = (j27) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j27Var.y = floatValue;
                float A = vd4.A(1.0f, f4, floatValue, f4);
                i27 i27Var = j27Var.H;
                i27Var.setScaleX(A);
                i27Var.setScaleY(A);
                i27Var.setTranslationX((1.0f - j27Var.y) * f3);
                i27Var.setTranslationY((1.0f - j27Var.y) * f2);
                int i2 = (int) ((1.0f - j27Var.y) * f);
                j27Var.h.N(i2, i2);
                float a = s3i.a((j27Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                j27Var.c.setAlpha((int) (a * 255.0f));
                j27Var.d.setAlpha(a);
                j27Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = j27Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - j27Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = j27Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (j27Var.y * 255.0f));
                }
                j27Var.n.setAlpha(a);
                break;
            default:
                a3g a3gVar = (a3g) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q33 q33Var = q33.h;
                float interpolation = q33Var.getInterpolation(floatValue2);
                float interpolation2 = q33Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                a3gVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                a3gVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = a3gVar.e;
                frameLayout.getLayoutParams().width = Math.round(((a3gVar.H - i) * interpolation) + i);
                frameLayout.requestLayout();
                break;
        }
    }
}
