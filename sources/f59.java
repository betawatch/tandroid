// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f59 extends FrameLayout {
    public final t49 a;
    public final t49 b;
    public final hg0 c;
    public va8 d;
    public e59 e;
    public int f;

    public f59(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        t49 t49Var = new t49(activity);
        this.a = t49Var;
        t49 t49Var2 = new t49(activity);
        this.b = t49Var2;
        t49Var.f(R.raw.star_stroke, 37, 37, null);
        t49Var2.f(R.raw.star_fill, 37, 37, null);
        t49Var2.setAlpha(0.0f);
        addView(t49Var, dve.c(37.0f, 37));
        addView(t49Var2, dve.c(37.0f, 37));
        hg0 h0 = brb.h0(hm.L(37.0f), 0, co2.p(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e59 e59Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            e59 e59Var2 = this.e;
            if (e59Var2 != null) {
                f59[] f59VarArr = (f59[]) ((jp0) ((ez7) e59Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    f59 f59Var = f59VarArr[b];
                    t49 t49Var = f59Var.a;
                    t49 t49Var2 = f59Var.b;
                    t49Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    t49Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < f59VarArr.length; i++) {
                    f59 f59Var2 = f59VarArr[i];
                    t49 t49Var3 = f59Var2.a;
                    t49 t49Var4 = f59Var2.b;
                    t49Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    t49Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            e59 e59Var3 = this.e;
            if (e59Var3 != null) {
                f59[] f59VarArr2 = (f59[]) ((jp0) ((ez7) e59Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    f59 f59Var3 = f59VarArr2[i2];
                    t49 t49Var5 = f59Var3.a;
                    t49 t49Var6 = f59Var3.b;
                    t49Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    t49Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                va8 va8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                jp0 jp0Var = (jp0) va8Var.b;
                Activity activity = (Activity) va8Var.c;
                if (i5 >= 4) {
                    t49 t49Var7 = new t49(activity);
                    int L = hm.L(133.0f);
                    t49Var7.f(R.raw.rate, op7.Q1, op7.Q1, null);
                    int[] iArr2 = new int[2];
                    jp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    jp0Var.addView(t49Var7, dve.c(133.0f, op7.Q1));
                    float f = L / 2.0f;
                    t49Var7.setTranslationX((width - i6) - f);
                    t49Var7.setTranslationY((height - i7) - f);
                    t49Var7.setOnAnimationEndListener(new d59(jp0Var, t49Var7, b));
                    t49Var7.d();
                }
                zmc zmcVar = (zmc) jp0Var.e;
                if (zmcVar != null) {
                    zmcVar.b.M = i5;
                }
            }
        } else if (action == 3 && (e59Var = this.e) != null) {
            for (f59 f59Var4 : (f59[]) ((jp0) ((ez7) e59Var).b).d) {
                t49 t49Var8 = f59Var4.a;
                t49 t49Var9 = f59Var4.b;
                t49Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                t49Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        hg0 hg0Var = this.c;
        if (hg0Var != null) {
            hg0Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        hg0 hg0Var = this.c;
        if (hg0Var != null) {
            hg0Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        hg0 hg0Var = this.c;
        hg0Var.setBounds(0, 0, width, height);
        hg0Var.draw(canvas);
    }

    public void setAllStarsProvider(e59 e59Var) {
        this.e = e59Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
