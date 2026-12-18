// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ri9 extends FrameLayout {
    public final ei9 a;
    public final ei9 b;
    public final w2a c;
    public kk8 d;
    public qi9 e;
    public int f;

    public ri9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        ei9 ei9Var = new ei9(activity);
        this.a = ei9Var;
        ei9 ei9Var2 = new ei9(activity);
        this.b = ei9Var2;
        ei9Var.f(R.raw.star_stroke, 37, 37, null);
        ei9Var2.f(R.raw.star_fill, 37, 37, null);
        ei9Var2.setAlpha(0.0f);
        addView(ei9Var, zdf.c(37.0f, 37));
        addView(ei9Var2, zdf.c(37.0f, 37));
        w2a f0 = j6c.f0(cm.M(37.0f), 0, lq2.o(-1, 76));
        this.c = f0;
        f0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qi9 qi9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            qi9 qi9Var2 = this.e;
            if (qi9Var2 != null) {
                ri9[] ri9VarArr = (ri9[]) ((iq0) ((td8) qi9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    ri9 ri9Var = ri9VarArr[b];
                    ei9 ei9Var = ri9Var.a;
                    ei9 ei9Var2 = ri9Var.b;
                    ei9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    ei9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < ri9VarArr.length; i++) {
                    ri9 ri9Var2 = ri9VarArr[i];
                    ei9 ei9Var3 = ri9Var2.a;
                    ei9 ei9Var4 = ri9Var2.b;
                    ei9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    ei9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            qi9 qi9Var3 = this.e;
            if (qi9Var3 != null) {
                ri9[] ri9VarArr2 = (ri9[]) ((iq0) ((td8) qi9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    ri9 ri9Var3 = ri9VarArr2[i2];
                    ei9 ei9Var5 = ri9Var3.a;
                    ei9 ei9Var6 = ri9Var3.b;
                    ei9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    ei9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                kk8 kk8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                iq0 iq0Var = (iq0) kk8Var.b;
                Activity activity = (Activity) kk8Var.c;
                if (i5 >= 4) {
                    ei9 ei9Var7 = new ei9(activity);
                    int M = cm.M(133.0f);
                    ei9Var7.f(R.raw.rate, v18.Q1, v18.Q1, null);
                    int[] iArr2 = new int[2];
                    iq0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    iq0Var.addView(ei9Var7, zdf.c(133.0f, v18.Q1));
                    float f = M / 2.0f;
                    ei9Var7.setTranslationX((width - i6) - f);
                    ei9Var7.setTranslationY((height - i7) - f);
                    ei9Var7.setOnAnimationEndListener(new pi9(iq0Var, ei9Var7, b));
                    ei9Var7.d();
                }
                s4d s4dVar = (s4d) iq0Var.e;
                if (s4dVar != null) {
                    s4dVar.b.P = i5;
                }
            }
        } else if (action == 3 && (qi9Var = this.e) != null) {
            for (ri9 ri9Var4 : (ri9[]) ((iq0) ((td8) qi9Var).b).d) {
                ei9 ei9Var8 = ri9Var4.a;
                ei9 ei9Var9 = ri9Var4.b;
                ei9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                ei9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        w2a w2aVar = this.c;
        if (w2aVar != null) {
            w2aVar.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        w2a w2aVar = this.c;
        if (w2aVar != null) {
            w2aVar.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        w2a w2aVar = this.c;
        w2aVar.setBounds(0, 0, width, height);
        w2aVar.draw(canvas);
    }

    public void setAllStarsProvider(qi9 qi9Var) {
        this.e = qi9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
