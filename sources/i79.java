// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class i79 extends FrameLayout {
    public final w69 a;
    public final w69 b;
    public final rf0 c;
    public wc8 d;
    public h79 e;
    public int f;

    public i79(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        w69 w69Var = new w69(activity);
        this.a = w69Var;
        w69 w69Var2 = new w69(activity);
        this.b = w69Var2;
        w69Var.f(R.raw.star_stroke, 37, 37, null);
        w69Var2.f(R.raw.star_fill, 37, 37, null);
        w69Var2.setAlpha(0.0f);
        addView(w69Var, vxe.c(37.0f, 37));
        addView(w69Var2, vxe.c(37.0f, 37));
        rf0 h0 = etb.h0(gl.M(37.0f), 0, yn2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        h79 h79Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            h79 h79Var2 = this.e;
            if (h79Var2 != null) {
                i79[] i79VarArr = (i79[]) ((uo0) ((s38) h79Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    i79 i79Var = i79VarArr[b];
                    w69 w69Var = i79Var.a;
                    w69 w69Var2 = i79Var.b;
                    w69Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    w69Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < i79VarArr.length; i++) {
                    i79 i79Var2 = i79VarArr[i];
                    w69 w69Var3 = i79Var2.a;
                    w69 w69Var4 = i79Var2.b;
                    w69Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    w69Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            h79 h79Var3 = this.e;
            if (h79Var3 != null) {
                i79[] i79VarArr2 = (i79[]) ((uo0) ((s38) h79Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    i79 i79Var3 = i79VarArr2[i2];
                    w69 w69Var5 = i79Var3.a;
                    w69 w69Var6 = i79Var3.b;
                    w69Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    w69Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                wc8 wc8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                uo0 uo0Var = (uo0) wc8Var.b;
                Activity activity = (Activity) wc8Var.c;
                if (i5 >= 4) {
                    w69 w69Var7 = new w69(activity);
                    int M = gl.M(133.0f);
                    w69Var7.f(R.raw.rate, or7.Q1, or7.Q1, null);
                    int[] iArr2 = new int[2];
                    uo0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    uo0Var.addView(w69Var7, vxe.c(133.0f, or7.Q1));
                    float f = M / 2.0f;
                    w69Var7.setTranslationX((width - i6) - f);
                    w69Var7.setTranslationY((height - i7) - f);
                    w69Var7.setOnAnimationEndListener(new g79(uo0Var, w69Var7, b));
                    w69Var7.d();
                }
                epc epcVar = (epc) uo0Var.e;
                if (epcVar != null) {
                    epcVar.b.M = i5;
                }
            }
        } else if (action == 3 && (h79Var = this.e) != null) {
            for (i79 i79Var4 : (i79[]) ((uo0) ((s38) h79Var).b).d) {
                w69 w69Var8 = i79Var4.a;
                w69 w69Var9 = i79Var4.b;
                w69Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                w69Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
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

    public void setAllStarsProvider(h79 h79Var) {
        this.e = h79Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
