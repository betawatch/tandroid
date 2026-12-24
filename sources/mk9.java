// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mk9 extends FrameLayout {
    public final yj9 a;
    public final yj9 b;
    public final l4a c;
    public ol8 d;
    public lk9 e;
    public int f;

    public mk9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        yj9 yj9Var = new yj9(activity);
        this.a = yj9Var;
        yj9 yj9Var2 = new yj9(activity);
        this.b = yj9Var2;
        yj9Var.f(R.raw.star_stroke, 37, 37, null);
        yj9Var2.f(R.raw.star_fill, 37, 37, null);
        yj9Var2.setAlpha(0.0f);
        addView(yj9Var, mgf.c(37.0f, 37));
        addView(yj9Var2, mgf.c(37.0f, 37));
        l4a g0 = l8c.g0(cn.M(37.0f), 0, or2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        lk9 lk9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            lk9 lk9Var2 = this.e;
            if (lk9Var2 != null) {
                mk9[] mk9VarArr = (mk9[]) ((ir0) ((jk9) lk9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    mk9 mk9Var = mk9VarArr[b];
                    yj9 yj9Var = mk9Var.a;
                    yj9 yj9Var2 = mk9Var.b;
                    yj9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    yj9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < mk9VarArr.length; i++) {
                    mk9 mk9Var2 = mk9VarArr[i];
                    yj9 yj9Var3 = mk9Var2.a;
                    yj9 yj9Var4 = mk9Var2.b;
                    yj9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    yj9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            lk9 lk9Var3 = this.e;
            if (lk9Var3 != null) {
                mk9[] mk9VarArr2 = (mk9[]) ((ir0) ((jk9) lk9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    mk9 mk9Var3 = mk9VarArr2[i2];
                    yj9 yj9Var5 = mk9Var3.a;
                    yj9 yj9Var6 = mk9Var3.b;
                    yj9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    yj9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                ol8 ol8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                ir0 ir0Var = (ir0) ol8Var.b;
                Activity activity = (Activity) ol8Var.c;
                if (i5 >= 4) {
                    yj9 yj9Var7 = new yj9(activity);
                    int M = cn.M(133.0f);
                    yj9Var7.f(R.raw.rate, j38.Q1, j38.Q1, null);
                    int[] iArr2 = new int[2];
                    ir0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    ir0Var.addView(yj9Var7, mgf.c(133.0f, j38.Q1));
                    float f = M / 2.0f;
                    yj9Var7.setTranslationX((width - i6) - f);
                    yj9Var7.setTranslationY((height - i7) - f);
                    yj9Var7.setOnAnimationEndListener(new kk9(ir0Var, yj9Var7, b));
                    yj9Var7.d();
                }
                b7d b7dVar = (b7d) ir0Var.e;
                if (b7dVar != null) {
                    b7dVar.b.P = i5;
                }
            }
        } else if (action == 3 && (lk9Var = this.e) != null) {
            for (mk9 mk9Var4 : (mk9[]) ((ir0) ((jk9) lk9Var).b).d) {
                yj9 yj9Var8 = mk9Var4.a;
                yj9 yj9Var9 = mk9Var4.b;
                yj9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                yj9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        l4a l4aVar = this.c;
        if (l4aVar != null) {
            l4aVar.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        l4a l4aVar = this.c;
        if (l4aVar != null) {
            l4aVar.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        l4a l4aVar = this.c;
        l4aVar.setBounds(0, 0, width, height);
        l4aVar.draw(canvas);
    }

    public void setAllStarsProvider(lk9 lk9Var) {
        this.e = lk9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
