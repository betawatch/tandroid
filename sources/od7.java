// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class od7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ int f;
    public final /* synthetic */ KeyEvent.Callback g;

    public /* synthetic */ od7(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                td7 td7Var = (td7) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                td7Var.y = floatValue;
                float z = jl4.z(1.0f, f4, floatValue, f4);
                sd7 sd7Var = td7Var.H;
                sd7Var.setScaleX(z);
                sd7Var.setScaleY(z);
                sd7Var.setTranslationX((1.0f - td7Var.y) * f3);
                sd7Var.setTranslationY((1.0f - td7Var.y) * f2);
                int i2 = (int) ((1.0f - td7Var.y) * f);
                td7Var.h.N(i2, i2);
                float a = lzg.a((td7Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                td7Var.c.setAlpha((int) (a * 255.0f));
                td7Var.d.setAlpha(a);
                td7Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = td7Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - td7Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = td7Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (td7Var.y * 255.0f));
                }
                td7Var.n.setAlpha(a);
                break;
            default:
                mze mzeVar = (mze) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c93 c93Var = c93.h;
                float interpolation = c93Var.getInterpolation(floatValue2);
                float interpolation2 = c93Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                mzeVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                mzeVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = mzeVar.e;
                frameLayout.getLayoutParams().width = Math.round(((mzeVar.H - i) * interpolation) + i);
                frameLayout.requestLayout();
                break;
        }
    }
}
