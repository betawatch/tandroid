// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class a89 extends FrameLayout {
    public final o79 a;
    public final o79 b;
    public final eg0 c;
    public md8 d;
    public z79 e;
    public int f;

    public a89(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        o79 o79Var = new o79(activity);
        this.a = o79Var;
        o79 o79Var2 = new o79(activity);
        this.b = o79Var2;
        o79Var.f(R.raw.star_stroke, 37, 37, null);
        o79Var2.f(R.raw.star_fill, 37, 37, null);
        o79Var2.setAlpha(0.0f);
        addView(o79Var, tye.c(37.0f, 37));
        addView(o79Var2, tye.c(37.0f, 37));
        eg0 h0 = xtb.h0(ol.M(37.0f), 0, lo2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        z79 z79Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            z79 z79Var2 = this.e;
            if (z79Var2 != null) {
                a89[] a89VarArr = (a89[]) ((gp0) ((i48) z79Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    a89 a89Var = a89VarArr[b];
                    o79 o79Var = a89Var.a;
                    o79 o79Var2 = a89Var.b;
                    o79Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    o79Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < a89VarArr.length; i++) {
                    a89 a89Var2 = a89VarArr[i];
                    o79 o79Var3 = a89Var2.a;
                    o79 o79Var4 = a89Var2.b;
                    o79Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    o79Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            z79 z79Var3 = this.e;
            if (z79Var3 != null) {
                a89[] a89VarArr2 = (a89[]) ((gp0) ((i48) z79Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    a89 a89Var3 = a89VarArr2[i2];
                    o79 o79Var5 = a89Var3.a;
                    o79 o79Var6 = a89Var3.b;
                    o79Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    o79Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                md8 md8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                gp0 gp0Var = (gp0) md8Var.b;
                Activity activity = (Activity) md8Var.c;
                if (i5 >= 4) {
                    o79 o79Var7 = new o79(activity);
                    int M = ol.M(133.0f);
                    o79Var7.f(R.raw.rate, es7.Q1, es7.Q1, null);
                    int[] iArr2 = new int[2];
                    gp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    gp0Var.addView(o79Var7, tye.c(133.0f, es7.Q1));
                    float f = M / 2.0f;
                    o79Var7.setTranslationX((width - i6) - f);
                    o79Var7.setTranslationY((height - i7) - f);
                    o79Var7.setOnAnimationEndListener(new y79(gp0Var, o79Var7, b));
                    o79Var7.d();
                }
                zpc zpcVar = (zpc) gp0Var.e;
                if (zpcVar != null) {
                    zpcVar.b.M = i5;
                }
            }
        } else if (action == 3 && (z79Var = this.e) != null) {
            for (a89 a89Var4 : (a89[]) ((gp0) ((i48) z79Var).b).d) {
                o79 o79Var8 = a89Var4.a;
                o79 o79Var9 = a89Var4.b;
                o79Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                o79Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        eg0 eg0Var = this.c;
        if (eg0Var != null) {
            eg0Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        eg0 eg0Var = this.c;
        if (eg0Var != null) {
            eg0Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        eg0 eg0Var = this.c;
        eg0Var.setBounds(0, 0, width, height);
        eg0Var.draw(canvas);
    }

    public void setAllStarsProvider(z79 z79Var) {
        this.e = z79Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
