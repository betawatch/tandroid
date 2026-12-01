// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g79 extends FrameLayout {
    public final u69 a;
    public final u69 b;
    public final rf0 c;
    public vc8 d;
    public f79 e;
    public int f;

    public g79(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        u69 u69Var = new u69(activity);
        this.a = u69Var;
        u69 u69Var2 = new u69(activity);
        this.b = u69Var2;
        u69Var.f(R.raw.star_stroke, 37, 37, null);
        u69Var2.f(R.raw.star_fill, 37, 37, null);
        u69Var2.setAlpha(0.0f);
        addView(u69Var, uxe.c(37.0f, 37));
        addView(u69Var2, uxe.c(37.0f, 37));
        rf0 h0 = ctb.h0(gl.M(37.0f), 0, yn2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        f79 f79Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            f79 f79Var2 = this.e;
            if (f79Var2 != null) {
                g79[] g79VarArr = (g79[]) ((uo0) ((d38) f79Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    g79 g79Var = g79VarArr[b];
                    u69 u69Var = g79Var.a;
                    u69 u69Var2 = g79Var.b;
                    u69Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    u69Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < g79VarArr.length; i++) {
                    g79 g79Var2 = g79VarArr[i];
                    u69 u69Var3 = g79Var2.a;
                    u69 u69Var4 = g79Var2.b;
                    u69Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    u69Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            f79 f79Var3 = this.e;
            if (f79Var3 != null) {
                g79[] g79VarArr2 = (g79[]) ((uo0) ((d38) f79Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    g79 g79Var3 = g79VarArr2[i2];
                    u69 u69Var5 = g79Var3.a;
                    u69 u69Var6 = g79Var3.b;
                    u69Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    u69Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                vc8 vc8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                uo0 uo0Var = (uo0) vc8Var.b;
                Activity activity = (Activity) vc8Var.c;
                if (i5 >= 4) {
                    u69 u69Var7 = new u69(activity);
                    int M = gl.M(133.0f);
                    u69Var7.f(R.raw.rate, nr7.Q1, nr7.Q1, null);
                    int[] iArr2 = new int[2];
                    uo0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    uo0Var.addView(u69Var7, uxe.c(133.0f, nr7.Q1));
                    float f = M / 2.0f;
                    u69Var7.setTranslationX((width - i6) - f);
                    u69Var7.setTranslationY((height - i7) - f);
                    u69Var7.setOnAnimationEndListener(new e79(uo0Var, u69Var7, b));
                    u69Var7.d();
                }
                bpc bpcVar = (bpc) uo0Var.e;
                if (bpcVar != null) {
                    bpcVar.b.M = i5;
                }
            }
        } else if (action == 3 && (f79Var = this.e) != null) {
            for (g79 g79Var4 : (g79[]) ((uo0) ((d38) f79Var).b).d) {
                u69 u69Var8 = g79Var4.a;
                u69 u69Var9 = g79Var4.b;
                u69Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                u69Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        rf0 rf0Var = this.c;
        if (rf0Var != null) {
            rf0Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        rf0 rf0Var = this.c;
        if (rf0Var != null) {
            rf0Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        rf0 rf0Var = this.c;
        rf0Var.setBounds(0, 0, width, height);
        rf0Var.draw(canvas);
    }

    public void setAllStarsProvider(f79 f79Var) {
        this.e = f79Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
