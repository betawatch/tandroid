// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e69 extends FrameLayout {
    public final s59 a;
    public final s59 b;
    public final hf0 c;
    public rb8 d;
    public d69 e;
    public int f;

    public e69(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        s59 s59Var = new s59(activity);
        this.a = s59Var;
        s59 s59Var2 = new s59(activity);
        this.b = s59Var2;
        s59Var.f(R.raw.star_stroke, 37, 37, null);
        s59Var2.f(R.raw.star_fill, 37, 37, null);
        s59Var2.setAlpha(0.0f);
        addView(s59Var, rwe.c(37.0f, 37));
        addView(s59Var2, rwe.c(37.0f, 37));
        hf0 h0 = xrb.h0(hl.M(37.0f), 0, fn2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        d69 d69Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            d69 d69Var2 = this.e;
            if (d69Var2 != null) {
                e69[] e69VarArr = (e69[]) ((jo0) ((o28) d69Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    e69 e69Var = e69VarArr[b];
                    s59 s59Var = e69Var.a;
                    s59 s59Var2 = e69Var.b;
                    s59Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    s59Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < e69VarArr.length; i++) {
                    e69 e69Var2 = e69VarArr[i];
                    s59 s59Var3 = e69Var2.a;
                    s59 s59Var4 = e69Var2.b;
                    s59Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    s59Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            d69 d69Var3 = this.e;
            if (d69Var3 != null) {
                e69[] e69VarArr2 = (e69[]) ((jo0) ((o28) d69Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    e69 e69Var3 = e69VarArr2[i2];
                    s59 s59Var5 = e69Var3.a;
                    s59 s59Var6 = e69Var3.b;
                    s59Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    s59Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                rb8 rb8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                jo0 jo0Var = (jo0) rb8Var.b;
                Activity activity = (Activity) rb8Var.c;
                if (i5 >= 4) {
                    s59 s59Var7 = new s59(activity);
                    int M = hl.M(133.0f);
                    s59Var7.f(R.raw.rate, lq7.Q1, lq7.Q1, null);
                    int[] iArr2 = new int[2];
                    jo0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    jo0Var.addView(s59Var7, rwe.c(133.0f, lq7.Q1));
                    float f = M / 2.0f;
                    s59Var7.setTranslationX((width - i6) - f);
                    s59Var7.setTranslationY((height - i7) - f);
                    s59Var7.setOnAnimationEndListener(new c69(jo0Var, s59Var7, b));
                    s59Var7.d();
                }
                xnc xncVar = (xnc) jo0Var.e;
                if (xncVar != null) {
                    xncVar.b.M = i5;
                }
            }
        } else if (action == 3 && (d69Var = this.e) != null) {
            for (e69 e69Var4 : (e69[]) ((jo0) ((o28) d69Var).b).d) {
                s59 s59Var8 = e69Var4.a;
                s59 s59Var9 = e69Var4.b;
                s59Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                s59Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        hf0 hf0Var = this.c;
        if (hf0Var != null) {
            hf0Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        hf0 hf0Var = this.c;
        if (hf0Var != null) {
            hf0Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        hf0 hf0Var = this.c;
        hf0Var.setBounds(0, 0, width, height);
        hf0Var.draw(canvas);
    }

    public void setAllStarsProvider(d69 d69Var) {
        this.e = d69Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
