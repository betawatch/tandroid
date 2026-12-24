// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rd9 extends FrameLayout {
    public final fd9 a;
    public final fd9 b;
    public final tx9 c;
    public if8 d;
    public qd9 e;
    public int f;

    public rd9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        fd9 fd9Var = new fd9(activity);
        this.a = fd9Var;
        fd9 fd9Var2 = new fd9(activity);
        this.b = fd9Var2;
        fd9Var.f(R.raw.star_stroke, 37, 37, null);
        fd9Var2.f(R.raw.star_fill, 37, 37, null);
        fd9Var2.setAlpha(0.0f);
        addView(fd9Var, o6f.c(37.0f, 37));
        addView(fd9Var2, o6f.c(37.0f, 37));
        tx9 g0 = p0c.g0(bm.M(37.0f), 0, fp2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qd9 qd9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            qd9 qd9Var2 = this.e;
            if (qd9Var2 != null) {
                rd9[] rd9VarArr = (rd9[]) ((qp0) ((e78) qd9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    rd9 rd9Var = rd9VarArr[b];
                    fd9 fd9Var = rd9Var.a;
                    fd9 fd9Var2 = rd9Var.b;
                    fd9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    fd9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < rd9VarArr.length; i++) {
                    rd9 rd9Var2 = rd9VarArr[i];
                    fd9 fd9Var3 = rd9Var2.a;
                    fd9 fd9Var4 = rd9Var2.b;
                    fd9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    fd9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            qd9 qd9Var3 = this.e;
            if (qd9Var3 != null) {
                rd9[] rd9VarArr2 = (rd9[]) ((qp0) ((e78) qd9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    rd9 rd9Var3 = rd9VarArr2[i2];
                    fd9 fd9Var5 = rd9Var3.a;
                    fd9 fd9Var6 = rd9Var3.b;
                    fd9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    fd9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                if8 if8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                qp0 qp0Var = (qp0) if8Var.b;
                Activity activity = (Activity) if8Var.c;
                if (i5 >= 4) {
                    fd9 fd9Var7 = new fd9(activity);
                    int M = bm.M(133.0f);
                    fd9Var7.f(R.raw.rate, xw7.Q1, xw7.Q1, null);
                    int[] iArr2 = new int[2];
                    qp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    qp0Var.addView(fd9Var7, o6f.c(133.0f, xw7.Q1));
                    float f = M / 2.0f;
                    fd9Var7.setTranslationX((width - i6) - f);
                    fd9Var7.setTranslationY((height - i7) - f);
                    fd9Var7.setOnAnimationEndListener(new pd9(qp0Var, fd9Var7, b));
                    fd9Var7.d();
                }
                qxc qxcVar = (qxc) qp0Var.e;
                if (qxcVar != null) {
                    qxcVar.b.M = i5;
                }
            }
        } else if (action == 3 && (qd9Var = this.e) != null) {
            for (rd9 rd9Var4 : (rd9[]) ((qp0) ((e78) qd9Var).b).d) {
                fd9 fd9Var8 = rd9Var4.a;
                fd9 fd9Var9 = rd9Var4.b;
                fd9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                fd9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        tx9 tx9Var = this.c;
        if (tx9Var != null) {
            tx9Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        tx9 tx9Var = this.c;
        if (tx9Var != null) {
            tx9Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        tx9 tx9Var = this.c;
        tx9Var.setBounds(0, 0, width, height);
        tx9Var.draw(canvas);
    }

    public void setAllStarsProvider(qd9 qd9Var) {
        this.e = qd9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
