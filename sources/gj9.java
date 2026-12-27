// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gj9 extends FrameLayout {
    public final ti9 a;
    public final ti9 b;
    public final f3a c;
    public hk8 d;
    public fj9 e;
    public int f;

    public gj9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        ti9 ti9Var = new ti9(activity);
        this.a = ti9Var;
        ti9 ti9Var2 = new ti9(activity);
        this.b = ti9Var2;
        ti9Var.f(R.raw.star_stroke, 37, 37, null);
        ti9Var2.f(R.raw.star_fill, 37, 37, null);
        ti9Var2.setAlpha(0.0f);
        addView(ti9Var, hyg.c(37.0f, 37));
        addView(ti9Var2, hyg.c(37.0f, 37));
        f3a g0 = fqd.g0(an.M(37.0f), 0, fr2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        fj9 fj9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            fj9 fj9Var2 = this.e;
            if (fj9Var2 != null) {
                gj9[] gj9VarArr = (gj9[]) ((dr0) ((yb8) fj9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    gj9 gj9Var = gj9VarArr[b];
                    ti9 ti9Var = gj9Var.a;
                    ti9 ti9Var2 = gj9Var.b;
                    ti9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    ti9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < gj9VarArr.length; i++) {
                    gj9 gj9Var2 = gj9VarArr[i];
                    ti9 ti9Var3 = gj9Var2.a;
                    ti9 ti9Var4 = gj9Var2.b;
                    ti9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    ti9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            fj9 fj9Var3 = this.e;
            if (fj9Var3 != null) {
                gj9[] gj9VarArr2 = (gj9[]) ((dr0) ((yb8) fj9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    gj9 gj9Var3 = gj9VarArr2[i2];
                    ti9 ti9Var5 = gj9Var3.a;
                    ti9 ti9Var6 = gj9Var3.b;
                    ti9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    ti9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                hk8 hk8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                dr0 dr0Var = (dr0) hk8Var.c;
                Activity activity = (Activity) hk8Var.b;
                if (i5 >= 4) {
                    ti9 ti9Var7 = new ti9(activity);
                    int M = an.M(133.0f);
                    ti9Var7.f(R.raw.rate, q28.Q1, q28.Q1, null);
                    int[] iArr2 = new int[2];
                    dr0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    dr0Var.addView(ti9Var7, hyg.c(133.0f, q28.Q1));
                    float f = M / 2.0f;
                    ti9Var7.setTranslationX((width - i6) - f);
                    ti9Var7.setTranslationY((height - i7) - f);
                    ti9Var7.setOnAnimationEndListener(new ej9(dr0Var, ti9Var7, b));
                    ti9Var7.d();
                }
                toe toeVar = (toe) dr0Var.e;
                if (toeVar != null) {
                    toeVar.b.P = i5;
                }
            }
        } else if (action == 3 && (fj9Var = this.e) != null) {
            for (gj9 gj9Var4 : (gj9[]) ((dr0) ((yb8) fj9Var).b).d) {
                ti9 ti9Var8 = gj9Var4.a;
                ti9 ti9Var9 = gj9Var4.b;
                ti9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                ti9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        f3a f3aVar = this.c;
        if (f3aVar != null) {
            f3aVar.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        f3a f3aVar = this.c;
        if (f3aVar != null) {
            f3aVar.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        f3a f3aVar = this.c;
        f3aVar.setBounds(0, 0, width, height);
        f3aVar.draw(canvas);
    }

    public void setAllStarsProvider(fj9 fj9Var) {
        this.e = fj9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
