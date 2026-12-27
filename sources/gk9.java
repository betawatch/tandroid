// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gk9 extends FrameLayout {
    public final tj9 a;
    public final tj9 b;
    public final e4a c;
    public il8 d;
    public fk9 e;
    public int f;

    public gk9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        tj9 tj9Var = new tj9(activity);
        this.a = tj9Var;
        tj9 tj9Var2 = new tj9(activity);
        this.b = tj9Var2;
        tj9Var.f(R.raw.star_stroke, 37, 37, null);
        tj9Var2.f(R.raw.star_fill, 37, 37, null);
        tj9Var2.setAlpha(0.0f);
        addView(tj9Var, tzg.c(37.0f, 37));
        addView(tj9Var2, tzg.c(37.0f, 37));
        e4a g0 = ord.g0(an.M(37.0f), 0, gr2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        fk9 fk9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            fk9 fk9Var2 = this.e;
            if (fk9Var2 != null) {
                gk9[] gk9VarArr = (gk9[]) ((dr0) ((ui9) fk9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    gk9 gk9Var = gk9VarArr[b];
                    tj9 tj9Var = gk9Var.a;
                    tj9 tj9Var2 = gk9Var.b;
                    tj9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    tj9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < gk9VarArr.length; i++) {
                    gk9 gk9Var2 = gk9VarArr[i];
                    tj9 tj9Var3 = gk9Var2.a;
                    tj9 tj9Var4 = gk9Var2.b;
                    tj9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    tj9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            fk9 fk9Var3 = this.e;
            if (fk9Var3 != null) {
                gk9[] gk9VarArr2 = (gk9[]) ((dr0) ((ui9) fk9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    gk9 gk9Var3 = gk9VarArr2[i2];
                    tj9 tj9Var5 = gk9Var3.a;
                    tj9 tj9Var6 = gk9Var3.b;
                    tj9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    tj9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                il8 il8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                dr0 dr0Var = (dr0) il8Var.c;
                Activity activity = (Activity) il8Var.b;
                if (i5 >= 4) {
                    tj9 tj9Var7 = new tj9(activity);
                    int M = an.M(133.0f);
                    tj9Var7.f(R.raw.rate, e38.Q1, e38.Q1, null);
                    int[] iArr2 = new int[2];
                    dr0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    dr0Var.addView(tj9Var7, tzg.c(133.0f, e38.Q1));
                    float f = M / 2.0f;
                    tj9Var7.setTranslationX((width - i6) - f);
                    tj9Var7.setTranslationY((height - i7) - f);
                    tj9Var7.setOnAnimationEndListener(new ek9(dr0Var, tj9Var7, b));
                    tj9Var7.d();
                }
                iqe iqeVar = (iqe) dr0Var.e;
                if (iqeVar != null) {
                    iqeVar.b.P = i5;
                }
            }
        } else if (action == 3 && (fk9Var = this.e) != null) {
            for (gk9 gk9Var4 : (gk9[]) ((dr0) ((ui9) fk9Var).b).d) {
                tj9 tj9Var8 = gk9Var4.a;
                tj9 tj9Var9 = gk9Var4.b;
                tj9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                tj9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e4a e4aVar = this.c;
        if (e4aVar != null) {
            e4aVar.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        e4a e4aVar = this.c;
        if (e4aVar != null) {
            e4aVar.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        e4a e4aVar = this.c;
        e4aVar.setBounds(0, 0, width, height);
        e4aVar.draw(canvas);
    }

    public void setAllStarsProvider(fk9 fk9Var) {
        this.e = fk9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
