// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s99 extends FrameLayout {
    public final g99 a;
    public final g99 b;
    public final kg0 c;
    public bf8 d;
    public r99 e;
    public int f;

    public s99(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        g99 g99Var = new g99(activity);
        this.a = g99Var;
        g99 g99Var2 = new g99(activity);
        this.b = g99Var2;
        g99Var.f(R.raw.star_stroke, 37, 37, null);
        g99Var2.f(R.raw.star_fill, 37, 37, null);
        g99Var2.setAlpha(0.0f);
        addView(g99Var, n0f.c(37.0f, 37));
        addView(g99Var2, n0f.c(37.0f, 37));
        kg0 h0 = svb.h0(ul.M(37.0f), 0, qo2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        r99 r99Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            r99 r99Var2 = this.e;
            if (r99Var2 != null) {
                s99[] s99VarArr = (s99[]) ((mp0) ((z58) r99Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    s99 s99Var = s99VarArr[b];
                    g99 g99Var = s99Var.a;
                    g99 g99Var2 = s99Var.b;
                    g99Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    g99Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < s99VarArr.length; i++) {
                    s99 s99Var2 = s99VarArr[i];
                    g99 g99Var3 = s99Var2.a;
                    g99 g99Var4 = s99Var2.b;
                    g99Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    g99Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            r99 r99Var3 = this.e;
            if (r99Var3 != null) {
                s99[] s99VarArr2 = (s99[]) ((mp0) ((z58) r99Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    s99 s99Var3 = s99VarArr2[i2];
                    g99 g99Var5 = s99Var3.a;
                    g99 g99Var6 = s99Var3.b;
                    g99Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    g99Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                bf8 bf8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                mp0 mp0Var = (mp0) bf8Var.b;
                Activity activity = (Activity) bf8Var.c;
                if (i5 >= 4) {
                    g99 g99Var7 = new g99(activity);
                    int M = ul.M(133.0f);
                    g99Var7.f(R.raw.rate, yt7.Q1, yt7.Q1, null);
                    int[] iArr2 = new int[2];
                    mp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    mp0Var.addView(g99Var7, n0f.c(133.0f, yt7.Q1));
                    float f = M / 2.0f;
                    g99Var7.setTranslationX((width - i6) - f);
                    g99Var7.setTranslationY((height - i7) - f);
                    g99Var7.setOnAnimationEndListener(new q99(mp0Var, g99Var7, b));
                    g99Var7.d();
                }
                wrc wrcVar = (wrc) mp0Var.e;
                if (wrcVar != null) {
                    wrcVar.b.M = i5;
                }
            }
        } else if (action == 3 && (r99Var = this.e) != null) {
            for (s99 s99Var4 : (s99[]) ((mp0) ((z58) r99Var).b).d) {
                g99 g99Var8 = s99Var4.a;
                g99 g99Var9 = s99Var4.b;
                g99Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                g99Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        kg0 kg0Var = this.c;
        if (kg0Var != null) {
            kg0Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        kg0 kg0Var = this.c;
        if (kg0Var != null) {
            kg0Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        kg0 kg0Var = this.c;
        kg0Var.setBounds(0, 0, width, height);
        kg0Var.draw(canvas);
    }

    public void setAllStarsProvider(r99 r99Var) {
        this.e = r99Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
