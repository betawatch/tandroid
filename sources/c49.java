// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c49 extends FrameLayout {
    public final p39 a;
    public final p39 b;
    public final km9 c;
    public n78 d;
    public b49 e;
    public int f;

    public c49(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        p39 p39Var = new p39(activity);
        this.a = p39Var;
        p39 p39Var2 = new p39(activity);
        this.b = p39Var2;
        p39Var.f(R.raw.star_stroke, 37, 37, null);
        p39Var2.f(R.raw.star_fill, 37, 37, null);
        p39Var2.setAlpha(0.0f);
        addView(p39Var, f2i.c(37.0f, 37));
        addView(p39Var2, f2i.c(37.0f, 37));
        km9 g0 = eve.g0(pm.M(37.0f), 0, im2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        b49 b49Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            b49 b49Var2 = this.e;
            if (b49Var2 != null) {
                c49[] c49VarArr = (c49[]) ((up0) ((jx8) b49Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    c49 c49Var = c49VarArr[b];
                    p39 p39Var = c49Var.a;
                    p39 p39Var2 = c49Var.b;
                    p39Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    p39Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < c49VarArr.length; i++) {
                    c49 c49Var2 = c49VarArr[i];
                    p39 p39Var3 = c49Var2.a;
                    p39 p39Var4 = c49Var2.b;
                    p39Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    p39Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            b49 b49Var3 = this.e;
            if (b49Var3 != null) {
                c49[] c49VarArr2 = (c49[]) ((up0) ((jx8) b49Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    c49 c49Var3 = c49VarArr2[i2];
                    p39 p39Var5 = c49Var3.a;
                    p39 p39Var6 = c49Var3.b;
                    p39Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    p39Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                n78 n78Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                up0 up0Var = (up0) n78Var.c;
                Activity activity = (Activity) n78Var.b;
                if (i5 >= 4) {
                    p39 p39Var7 = new p39(activity);
                    int M = pm.M(133.0f);
                    p39Var7.f(R.raw.rate, jq7.Q1, jq7.Q1, null);
                    int[] iArr2 = new int[2];
                    up0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    up0Var.addView(p39Var7, f2i.c(133.0f, jq7.Q1));
                    float f = M / 2.0f;
                    p39Var7.setTranslationX((width - i6) - f);
                    p39Var7.setTranslationY((height - i7) - f);
                    p39Var7.setOnAnimationEndListener(new a49(up0Var, p39Var7, b));
                    p39Var7.d();
                }
                wsf wsfVar = (wsf) up0Var.e;
                if (wsfVar != null) {
                    wsfVar.b.P = i5;
                }
            }
        } else if (action == 3 && (b49Var = this.e) != null) {
            for (c49 c49Var4 : (c49[]) ((up0) ((jx8) b49Var).b).d) {
                p39 p39Var8 = c49Var4.a;
                p39 p39Var9 = c49Var4.b;
                p39Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                p39Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        km9 km9Var = this.c;
        if (km9Var != null) {
            km9Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        km9 km9Var = this.c;
        if (km9Var != null) {
            km9Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        km9 km9Var = this.c;
        km9Var.setBounds(0, 0, width, height);
        km9Var.draw(canvas);
    }

    public void setAllStarsProvider(b49 b49Var) {
        this.e = b49Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
