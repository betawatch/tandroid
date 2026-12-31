// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q79 extends FrameLayout {
    public final d79 a;
    public final d79 b;
    public final rq9 c;
    public ga8 d;
    public p79 e;
    public int f;

    public q79(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        d79 d79Var = new d79(activity);
        this.a = d79Var;
        d79 d79Var2 = new d79(activity);
        this.b = d79Var2;
        d79Var.f(R.raw.star_stroke, 37, 37, null);
        d79Var2.f(R.raw.star_fill, 37, 37, null);
        d79Var2.setAlpha(0.0f);
        addView(d79Var, g2i.c(37.0f, 37));
        addView(d79Var2, g2i.c(37.0f, 37));
        rq9 g0 = ave.g0(pm.M(37.0f), 0, en2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        p79 p79Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            p79 p79Var2 = this.e;
            if (p79Var2 != null) {
                q79[] q79VarArr = (q79[]) ((xp0) ((s09) p79Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    q79 q79Var = q79VarArr[b];
                    d79 d79Var = q79Var.a;
                    d79 d79Var2 = q79Var.b;
                    d79Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    d79Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < q79VarArr.length; i++) {
                    q79 q79Var2 = q79VarArr[i];
                    d79 d79Var3 = q79Var2.a;
                    d79 d79Var4 = q79Var2.b;
                    d79Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    d79Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            p79 p79Var3 = this.e;
            if (p79Var3 != null) {
                q79[] q79VarArr2 = (q79[]) ((xp0) ((s09) p79Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    q79 q79Var3 = q79VarArr2[i2];
                    d79 d79Var5 = q79Var3.a;
                    d79 d79Var6 = q79Var3.b;
                    d79Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    d79Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                ga8 ga8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                xp0 xp0Var = (xp0) ga8Var.c;
                Activity activity = (Activity) ga8Var.b;
                if (i5 >= 4) {
                    d79 d79Var7 = new d79(activity);
                    int M = pm.M(133.0f);
                    d79Var7.f(R.raw.rate, ws7.Q1, ws7.Q1, null);
                    int[] iArr2 = new int[2];
                    xp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    xp0Var.addView(d79Var7, g2i.c(133.0f, ws7.Q1));
                    float f = M / 2.0f;
                    d79Var7.setTranslationX((width - i6) - f);
                    d79Var7.setTranslationY((height - i7) - f);
                    d79Var7.setOnAnimationEndListener(new o79(xp0Var, d79Var7, b));
                    d79Var7.d();
                }
                ysf ysfVar = (ysf) xp0Var.e;
                if (ysfVar != null) {
                    ysfVar.b.P = i5;
                }
            }
        } else if (action == 3 && (p79Var = this.e) != null) {
            for (q79 q79Var4 : (q79[]) ((xp0) ((s09) p79Var).b).d) {
                d79 d79Var8 = q79Var4.a;
                d79 d79Var9 = q79Var4.b;
                d79Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                d79Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        rq9 rq9Var = this.c;
        if (rq9Var != null) {
            rq9Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        rq9 rq9Var = this.c;
        if (rq9Var != null) {
            rq9Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        rq9 rq9Var = this.c;
        rq9Var.setBounds(0, 0, width, height);
        rq9Var.draw(canvas);
    }

    public void setAllStarsProvider(p79 p79Var) {
        this.e = p79Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
