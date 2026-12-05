// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j99 extends FrameLayout {
    public final x89 a;
    public final x89 b;
    public final fg0 c;
    public ue8 d;
    public i99 e;
    public int f;

    public j99(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        x89 x89Var = new x89(activity);
        this.a = x89Var;
        x89 x89Var2 = new x89(activity);
        this.b = x89Var2;
        x89Var.f(R.raw.star_stroke, 37, 37, null);
        x89Var2.f(R.raw.star_fill, 37, 37, null);
        x89Var2.setAlpha(0.0f);
        addView(x89Var, j0f.c(37.0f, 37));
        addView(x89Var2, j0f.c(37.0f, 37));
        fg0 h0 = lvb.h0(pl.M(37.0f), 0, mo2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        i99 i99Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            i99 i99Var2 = this.e;
            if (i99Var2 != null) {
                j99[] j99VarArr = (j99[]) ((hp0) ((r58) i99Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    j99 j99Var = j99VarArr[b];
                    x89 x89Var = j99Var.a;
                    x89 x89Var2 = j99Var.b;
                    x89Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    x89Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < j99VarArr.length; i++) {
                    j99 j99Var2 = j99VarArr[i];
                    x89 x89Var3 = j99Var2.a;
                    x89 x89Var4 = j99Var2.b;
                    x89Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    x89Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            i99 i99Var3 = this.e;
            if (i99Var3 != null) {
                j99[] j99VarArr2 = (j99[]) ((hp0) ((r58) i99Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    j99 j99Var3 = j99VarArr2[i2];
                    x89 x89Var5 = j99Var3.a;
                    x89 x89Var6 = j99Var3.b;
                    x89Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    x89Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                ue8 ue8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                hp0 hp0Var = (hp0) ue8Var.b;
                Activity activity = (Activity) ue8Var.c;
                if (i5 >= 4) {
                    x89 x89Var7 = new x89(activity);
                    int M = pl.M(133.0f);
                    x89Var7.f(R.raw.rate, rt7.Q1, rt7.Q1, null);
                    int[] iArr2 = new int[2];
                    hp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    hp0Var.addView(x89Var7, j0f.c(133.0f, rt7.Q1));
                    float f = M / 2.0f;
                    x89Var7.setTranslationX((width - i6) - f);
                    x89Var7.setTranslationY((height - i7) - f);
                    x89Var7.setOnAnimationEndListener(new h99(hp0Var, x89Var7, b));
                    x89Var7.d();
                }
                orc orcVar = (orc) hp0Var.e;
                if (orcVar != null) {
                    orcVar.b.M = i5;
                }
            }
        } else if (action == 3 && (i99Var = this.e) != null) {
            for (j99 j99Var4 : (j99[]) ((hp0) ((r58) i99Var).b).d) {
                x89 x89Var8 = j99Var4.a;
                x89 x89Var9 = j99Var4.b;
                x89Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                x89Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        fg0 fg0Var = this.c;
        if (fg0Var != null) {
            fg0Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        fg0 fg0Var = this.c;
        if (fg0Var != null) {
            fg0Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        fg0 fg0Var = this.c;
        fg0Var.setBounds(0, 0, width, height);
        fg0Var.draw(canvas);
    }

    public void setAllStarsProvider(i99 i99Var) {
        this.e = i99Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
