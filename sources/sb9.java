// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sb9 extends FrameLayout {
    public final gb9 a;
    public final gb9 b;
    public final wv9 c;
    public pe8 d;
    public rb9 e;
    public int f;

    public sb9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        gb9 gb9Var = new gb9(activity);
        this.a = gb9Var;
        gb9 gb9Var2 = new gb9(activity);
        this.b = gb9Var2;
        gb9Var.f(R.raw.star_stroke, 37, 37, null);
        gb9Var2.f(R.raw.star_fill, 37, 37, null);
        gb9Var2.setAlpha(0.0f);
        addView(gb9Var, h3f.c(37.0f, 37));
        addView(gb9Var2, h3f.c(37.0f, 37));
        wv9 f0 = cyb.f0(bm.M(37.0f), 0, hp2.o(-1, 76));
        this.c = f0;
        f0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        rb9 rb9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            rb9 rb9Var2 = this.e;
            if (rb9Var2 != null) {
                sb9[] sb9VarArr = (sb9[]) ((sp0) ((x78) rb9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    sb9 sb9Var = sb9VarArr[b];
                    gb9 gb9Var = sb9Var.a;
                    gb9 gb9Var2 = sb9Var.b;
                    gb9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    gb9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < sb9VarArr.length; i++) {
                    sb9 sb9Var2 = sb9VarArr[i];
                    gb9 gb9Var3 = sb9Var2.a;
                    gb9 gb9Var4 = sb9Var2.b;
                    gb9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    gb9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            rb9 rb9Var3 = this.e;
            if (rb9Var3 != null) {
                sb9[] sb9VarArr2 = (sb9[]) ((sp0) ((x78) rb9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    sb9 sb9Var3 = sb9VarArr2[i2];
                    gb9 gb9Var5 = sb9Var3.a;
                    gb9 gb9Var6 = sb9Var3.b;
                    gb9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    gb9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                pe8 pe8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                sp0 sp0Var = (sp0) pe8Var.b;
                Activity activity = (Activity) pe8Var.c;
                if (i5 >= 4) {
                    gb9 gb9Var7 = new gb9(activity);
                    int M = bm.M(133.0f);
                    gb9Var7.f(R.raw.rate, rv7.Q1, rv7.Q1, null);
                    int[] iArr2 = new int[2];
                    sp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    sp0Var.addView(gb9Var7, h3f.c(133.0f, rv7.Q1));
                    float f = M / 2.0f;
                    gb9Var7.setTranslationX((width - i6) - f);
                    gb9Var7.setTranslationY((height - i7) - f);
                    gb9Var7.setOnAnimationEndListener(new qb9(sp0Var, gb9Var7, b));
                    gb9Var7.d();
                }
                guc gucVar = (guc) sp0Var.e;
                if (gucVar != null) {
                    gucVar.b.M = i5;
                }
            }
        } else if (action == 3 && (rb9Var = this.e) != null) {
            for (sb9 sb9Var4 : (sb9[]) ((sp0) ((x78) rb9Var).b).d) {
                gb9 gb9Var8 = sb9Var4.a;
                gb9 gb9Var9 = sb9Var4.b;
                gb9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                gb9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        wv9 wv9Var = this.c;
        if (wv9Var != null) {
            wv9Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        wv9 wv9Var = this.c;
        if (wv9Var != null) {
            wv9Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        wv9 wv9Var = this.c;
        wv9Var.setBounds(0, 0, width, height);
        wv9Var.draw(canvas);
    }

    public void setAllStarsProvider(rb9 rb9Var) {
        this.e = rb9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
