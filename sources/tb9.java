// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tb9 extends FrameLayout {
    public final hb9 a;
    public final hb9 b;
    public final xv9 c;
    public qe8 d;
    public sb9 e;
    public int f;

    public tb9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        hb9 hb9Var = new hb9(activity);
        this.a = hb9Var;
        hb9 hb9Var2 = new hb9(activity);
        this.b = hb9Var2;
        hb9Var.f(R.raw.star_stroke, 37, 37, null);
        hb9Var2.f(R.raw.star_fill, 37, 37, null);
        hb9Var2.setAlpha(0.0f);
        addView(hb9Var, j3f.c(37.0f, 37));
        addView(hb9Var2, j3f.c(37.0f, 37));
        xv9 f0 = eyb.f0(bm.M(37.0f), 0, hp2.o(-1, 76));
        this.c = f0;
        f0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sb9 sb9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            sb9 sb9Var2 = this.e;
            if (sb9Var2 != null) {
                tb9[] tb9VarArr = (tb9[]) ((sp0) ((y78) sb9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    tb9 tb9Var = tb9VarArr[b];
                    hb9 hb9Var = tb9Var.a;
                    hb9 hb9Var2 = tb9Var.b;
                    hb9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    hb9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < tb9VarArr.length; i++) {
                    tb9 tb9Var2 = tb9VarArr[i];
                    hb9 hb9Var3 = tb9Var2.a;
                    hb9 hb9Var4 = tb9Var2.b;
                    hb9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    hb9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            sb9 sb9Var3 = this.e;
            if (sb9Var3 != null) {
                tb9[] tb9VarArr2 = (tb9[]) ((sp0) ((y78) sb9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    tb9 tb9Var3 = tb9VarArr2[i2];
                    hb9 hb9Var5 = tb9Var3.a;
                    hb9 hb9Var6 = tb9Var3.b;
                    hb9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    hb9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                qe8 qe8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                sp0 sp0Var = (sp0) qe8Var.b;
                Activity activity = (Activity) qe8Var.c;
                if (i5 >= 4) {
                    hb9 hb9Var7 = new hb9(activity);
                    int M = bm.M(133.0f);
                    hb9Var7.f(R.raw.rate, sv7.Q1, sv7.Q1, null);
                    int[] iArr2 = new int[2];
                    sp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    sp0Var.addView(hb9Var7, j3f.c(133.0f, sv7.Q1));
                    float f = M / 2.0f;
                    hb9Var7.setTranslationX((width - i6) - f);
                    hb9Var7.setTranslationY((height - i7) - f);
                    hb9Var7.setOnAnimationEndListener(new rb9(sp0Var, hb9Var7, b));
                    hb9Var7.d();
                }
                iuc iucVar = (iuc) sp0Var.e;
                if (iucVar != null) {
                    iucVar.b.M = i5;
                }
            }
        } else if (action == 3 && (sb9Var = this.e) != null) {
            for (tb9 tb9Var4 : (tb9[]) ((sp0) ((y78) sb9Var).b).d) {
                hb9 hb9Var8 = tb9Var4.a;
                hb9 hb9Var9 = tb9Var4.b;
                hb9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                hb9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        xv9 xv9Var = this.c;
        if (xv9Var != null) {
            xv9Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        xv9 xv9Var = this.c;
        if (xv9Var != null) {
            xv9Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        xv9 xv9Var = this.c;
        xv9Var.setBounds(0, 0, width, height);
        xv9Var.draw(canvas);
    }

    public void setAllStarsProvider(sb9 sb9Var) {
        this.e = sb9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
