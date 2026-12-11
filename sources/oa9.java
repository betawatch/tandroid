// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oa9 extends FrameLayout {
    public final ca9 a;
    public final ca9 b;
    public final pg0 c;
    public ld8 d;
    public na9 e;
    public int f;

    public oa9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        ca9 ca9Var = new ca9(activity);
        this.a = ca9Var;
        ca9 ca9Var2 = new ca9(activity);
        this.b = ca9Var2;
        ca9Var.f(R.raw.star_stroke, 37, 37, null);
        ca9Var2.f(R.raw.star_fill, 37, 37, null);
        ca9Var2.setAlpha(0.0f);
        addView(ca9Var, b1f.c(37.0f, 37));
        addView(ca9Var2, b1f.c(37.0f, 37));
        pg0 h0 = jwb.h0(am.M(37.0f), 0, vo2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        na9 na9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            na9 na9Var2 = this.e;
            if (na9Var2 != null) {
                oa9[] oa9VarArr = (oa9[]) ((sp0) ((e68) na9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    oa9 oa9Var = oa9VarArr[b];
                    ca9 ca9Var = oa9Var.a;
                    ca9 ca9Var2 = oa9Var.b;
                    ca9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    ca9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < oa9VarArr.length; i++) {
                    oa9 oa9Var2 = oa9VarArr[i];
                    ca9 ca9Var3 = oa9Var2.a;
                    ca9 ca9Var4 = oa9Var2.b;
                    ca9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    ca9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            na9 na9Var3 = this.e;
            if (na9Var3 != null) {
                oa9[] oa9VarArr2 = (oa9[]) ((sp0) ((e68) na9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    oa9 oa9Var3 = oa9VarArr2[i2];
                    ca9 ca9Var5 = oa9Var3.a;
                    ca9 ca9Var6 = oa9Var3.b;
                    ca9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    ca9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                ld8 ld8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                sp0 sp0Var = (sp0) ld8Var.b;
                Activity activity = (Activity) ld8Var.c;
                if (i5 >= 4) {
                    ca9 ca9Var7 = new ca9(activity);
                    int M = am.M(133.0f);
                    ca9Var7.f(R.raw.rate, ru7.Q1, ru7.Q1, null);
                    int[] iArr2 = new int[2];
                    sp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    sp0Var.addView(ca9Var7, b1f.c(133.0f, ru7.Q1));
                    float f = M / 2.0f;
                    ca9Var7.setTranslationX((width - i6) - f);
                    ca9Var7.setTranslationY((height - i7) - f);
                    ca9Var7.setOnAnimationEndListener(new ma9(sp0Var, ca9Var7, b));
                    ca9Var7.d();
                }
                fsc fscVar = (fsc) sp0Var.e;
                if (fscVar != null) {
                    fscVar.b.M = i5;
                }
            }
        } else if (action == 3 && (na9Var = this.e) != null) {
            for (oa9 oa9Var4 : (oa9[]) ((sp0) ((e68) na9Var).b).d) {
                ca9 ca9Var8 = oa9Var4.a;
                ca9 ca9Var9 = oa9Var4.b;
                ca9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                ca9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        pg0 pg0Var = this.c;
        if (pg0Var != null) {
            pg0Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        pg0 pg0Var = this.c;
        if (pg0Var != null) {
            pg0Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        pg0 pg0Var = this.c;
        pg0Var.setBounds(0, 0, width, height);
        pg0Var.draw(canvas);
    }

    public void setAllStarsProvider(na9 na9Var) {
        this.e = na9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
