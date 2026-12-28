// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fb9 extends FrameLayout {
    public final sa9 a;
    public final sa9 b;
    public final wu9 c;
    public ed8 d;
    public eb9 e;
    public int f;

    public fb9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        sa9 sa9Var = new sa9(activity);
        this.a = sa9Var;
        sa9 sa9Var2 = new sa9(activity);
        this.b = sa9Var2;
        sa9Var.f(R.raw.star_stroke, 37, 37, null);
        sa9Var2.f(R.raw.star_fill, 37, 37, null);
        sa9Var2.setAlpha(0.0f);
        addView(sa9Var, nqh.c(37.0f, 37));
        addView(sa9Var2, nqh.c(37.0f, 37));
        wu9 g0 = aje.g0(nm.M(37.0f), 0, ro2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        eb9 eb9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            eb9 eb9Var2 = this.e;
            if (eb9Var2 != null) {
                fb9[] fb9VarArr = (fb9[]) ((fq0) ((e58) eb9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    fb9 fb9Var = fb9VarArr[b];
                    sa9 sa9Var = fb9Var.a;
                    sa9 sa9Var2 = fb9Var.b;
                    sa9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    sa9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < fb9VarArr.length; i++) {
                    fb9 fb9Var2 = fb9VarArr[i];
                    sa9 sa9Var3 = fb9Var2.a;
                    sa9 sa9Var4 = fb9Var2.b;
                    sa9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    sa9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            eb9 eb9Var3 = this.e;
            if (eb9Var3 != null) {
                fb9[] fb9VarArr2 = (fb9[]) ((fq0) ((e58) eb9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    fb9 fb9Var3 = fb9VarArr2[i2];
                    sa9 sa9Var5 = fb9Var3.a;
                    sa9 sa9Var6 = fb9Var3.b;
                    sa9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    sa9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                ed8 ed8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                fq0 fq0Var = (fq0) ed8Var.c;
                Activity activity = (Activity) ed8Var.b;
                if (i5 >= 4) {
                    sa9 sa9Var7 = new sa9(activity);
                    int M = nm.M(133.0f);
                    sa9Var7.f(R.raw.rate, yv7.Q1, yv7.Q1, null);
                    int[] iArr2 = new int[2];
                    fq0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    fq0Var.addView(sa9Var7, nqh.c(133.0f, yv7.Q1));
                    float f = M / 2.0f;
                    sa9Var7.setTranslationX((width - i6) - f);
                    sa9Var7.setTranslationY((height - i7) - f);
                    sa9Var7.setOnAnimationEndListener(new db9(fq0Var, sa9Var7, b));
                    sa9Var7.d();
                }
                wgf wgfVar = (wgf) fq0Var.e;
                if (wgfVar != null) {
                    wgfVar.b.P = i5;
                }
            }
        } else if (action == 3 && (eb9Var = this.e) != null) {
            for (fb9 fb9Var4 : (fb9[]) ((fq0) ((e58) eb9Var).b).d) {
                sa9 sa9Var8 = fb9Var4.a;
                sa9 sa9Var9 = fb9Var4.b;
                sa9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                sa9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        wu9 wu9Var = this.c;
        if (wu9Var != null) {
            wu9Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        wu9 wu9Var = this.c;
        if (wu9Var != null) {
            wu9Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        wu9 wu9Var = this.c;
        wu9Var.setBounds(0, 0, width, height);
        wu9Var.draw(canvas);
    }

    public void setAllStarsProvider(eb9 eb9Var) {
        this.e = eb9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
