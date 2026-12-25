// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lj9 extends FrameLayout {
    public final yi9 a;
    public final yi9 b;
    public final k3a c;
    public nk8 d;
    public kj9 e;
    public int f;

    public lj9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        yi9 yi9Var = new yi9(activity);
        this.a = yi9Var;
        yi9 yi9Var2 = new yi9(activity);
        this.b = yi9Var2;
        yi9Var.f(R.raw.star_stroke, 37, 37, null);
        yi9Var2.f(R.raw.star_fill, 37, 37, null);
        yi9Var2.setAlpha(0.0f);
        addView(yi9Var, eff.c(37.0f, 37));
        addView(yi9Var2, eff.c(37.0f, 37));
        k3a g0 = d7c.g0(cn.M(37.0f), 0, mr2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        kj9 kj9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            kj9 kj9Var2 = this.e;
            if (kj9Var2 != null) {
                lj9[] lj9VarArr = (lj9[]) ((hr0) ((dc8) kj9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    lj9 lj9Var = lj9VarArr[b];
                    yi9 yi9Var = lj9Var.a;
                    yi9 yi9Var2 = lj9Var.b;
                    yi9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    yi9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < lj9VarArr.length; i++) {
                    lj9 lj9Var2 = lj9VarArr[i];
                    yi9 yi9Var3 = lj9Var2.a;
                    yi9 yi9Var4 = lj9Var2.b;
                    yi9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    yi9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            kj9 kj9Var3 = this.e;
            if (kj9Var3 != null) {
                lj9[] lj9VarArr2 = (lj9[]) ((hr0) ((dc8) kj9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    lj9 lj9Var3 = lj9VarArr2[i2];
                    yi9 yi9Var5 = lj9Var3.a;
                    yi9 yi9Var6 = lj9Var3.b;
                    yi9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    yi9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                nk8 nk8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                hr0 hr0Var = (hr0) nk8Var.b;
                Activity activity = (Activity) nk8Var.c;
                if (i5 >= 4) {
                    yi9 yi9Var7 = new yi9(activity);
                    int M = cn.M(133.0f);
                    yi9Var7.f(R.raw.rate, v28.Q1, v28.Q1, null);
                    int[] iArr2 = new int[2];
                    hr0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    hr0Var.addView(yi9Var7, eff.c(133.0f, v28.Q1));
                    float f = M / 2.0f;
                    yi9Var7.setTranslationX((width - i6) - f);
                    yi9Var7.setTranslationY((height - i7) - f);
                    yi9Var7.setOnAnimationEndListener(new jj9(hr0Var, yi9Var7, b));
                    yi9Var7.d();
                }
                q5d q5dVar = (q5d) hr0Var.e;
                if (q5dVar != null) {
                    q5dVar.b.P = i5;
                }
            }
        } else if (action == 3 && (kj9Var = this.e) != null) {
            for (lj9 lj9Var4 : (lj9[]) ((hr0) ((dc8) kj9Var).b).d) {
                yi9 yi9Var8 = lj9Var4.a;
                yi9 yi9Var9 = lj9Var4.b;
                yi9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                yi9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        k3a k3aVar = this.c;
        if (k3aVar != null) {
            k3aVar.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        k3a k3aVar = this.c;
        if (k3aVar != null) {
            k3aVar.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        k3a k3aVar = this.c;
        k3aVar.setBounds(0, 0, width, height);
        k3aVar.draw(canvas);
    }

    public void setAllStarsProvider(kj9 kj9Var) {
        this.e = kj9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
