// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pb9 extends FrameLayout {
    public final db9 a;
    public final db9 b;
    public final tv9 c;
    public me8 d;
    public ob9 e;
    public int f;

    public pb9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        db9 db9Var = new db9(activity);
        this.a = db9Var;
        db9 db9Var2 = new db9(activity);
        this.b = db9Var2;
        db9Var.f(R.raw.star_stroke, 37, 37, null);
        db9Var2.f(R.raw.star_fill, 37, 37, null);
        db9Var2.setAlpha(0.0f);
        addView(db9Var, x2f.c(37.0f, 37));
        addView(db9Var2, x2f.c(37.0f, 37));
        tv9 f0 = vxb.f0(bm.M(37.0f), 0, hp2.o(-1, 76));
        this.c = f0;
        f0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ob9 ob9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            ob9 ob9Var2 = this.e;
            if (ob9Var2 != null) {
                pb9[] pb9VarArr = (pb9[]) ((sp0) ((u78) ob9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    pb9 pb9Var = pb9VarArr[b];
                    db9 db9Var = pb9Var.a;
                    db9 db9Var2 = pb9Var.b;
                    db9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    db9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < pb9VarArr.length; i++) {
                    pb9 pb9Var2 = pb9VarArr[i];
                    db9 db9Var3 = pb9Var2.a;
                    db9 db9Var4 = pb9Var2.b;
                    db9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    db9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            ob9 ob9Var3 = this.e;
            if (ob9Var3 != null) {
                pb9[] pb9VarArr2 = (pb9[]) ((sp0) ((u78) ob9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    pb9 pb9Var3 = pb9VarArr2[i2];
                    db9 db9Var5 = pb9Var3.a;
                    db9 db9Var6 = pb9Var3.b;
                    db9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    db9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                me8 me8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                sp0 sp0Var = (sp0) me8Var.b;
                Activity activity = (Activity) me8Var.c;
                if (i5 >= 4) {
                    db9 db9Var7 = new db9(activity);
                    int M = bm.M(133.0f);
                    db9Var7.f(R.raw.rate, ov7.Q1, ov7.Q1, null);
                    int[] iArr2 = new int[2];
                    sp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    sp0Var.addView(db9Var7, x2f.c(133.0f, ov7.Q1));
                    float f = M / 2.0f;
                    db9Var7.setTranslationX((width - i6) - f);
                    db9Var7.setTranslationY((height - i7) - f);
                    db9Var7.setOnAnimationEndListener(new nb9(sp0Var, db9Var7, b));
                    db9Var7.d();
                }
                ytc ytcVar = (ytc) sp0Var.e;
                if (ytcVar != null) {
                    ytcVar.b.M = i5;
                }
            }
        } else if (action == 3 && (ob9Var = this.e) != null) {
            for (pb9 pb9Var4 : (pb9[]) ((sp0) ((u78) ob9Var).b).d) {
                db9 db9Var8 = pb9Var4.a;
                db9 db9Var9 = pb9Var4.b;
                db9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                db9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        tv9 tv9Var = this.c;
        if (tv9Var != null) {
            tv9Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        tv9 tv9Var = this.c;
        if (tv9Var != null) {
            tv9Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        tv9 tv9Var = this.c;
        tv9Var.setBounds(0, 0, width, height);
        tv9Var.draw(canvas);
    }

    public void setAllStarsProvider(ob9 ob9Var) {
        this.e = ob9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
