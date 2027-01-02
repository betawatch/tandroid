// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewConfiguration;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ah0 extends ViewGroup {
    public boolean a;
    public yg0 b;
    public int c;
    public o1 d;

    public ah0(Context context) {
        super(context);
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        setWillNotDraw(false);
        setFocusable(true);
        setHapticFeedbackEnabled(true);
    }

    public static float p(Drawable drawable, float f, float f2, float f3) {
        float intrinsicWidth = (drawable.getIntrinsicWidth() * f3) / drawable.getIntrinsicHeight();
        int i = (int) f;
        int i2 = (int) f2;
        drawable.setBounds(i, i2, ((int) intrinsicWidth) + i, ((int) f3) + i2);
        return intrinsicWidth;
    }

    public static void q(int i, int i2, Drawable drawable) {
        drawable.setBounds(i, i2, drawable.getIntrinsicWidth() + i, drawable.getIntrinsicHeight() + i2);
    }

    public static void r(Drawable drawable, float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        drawable.setBounds(i, i2, drawable.getIntrinsicWidth() + i, drawable.getIntrinsicHeight() + i2);
    }

    public int getBoundsLeft() {
        return 0;
    }

    public int getBoundsRight() {
        return getWidth();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void m() {
        this.a = false;
        yg0 yg0Var = this.b;
        if (yg0Var != null) {
            removeCallbacks(yg0Var);
        }
        o1 o1Var = this.d;
        if (o1Var != null) {
            removeCallbacks(o1Var);
        }
    }

    public boolean n() {
        return true;
    }

    public final void s() {
        if (this.a) {
            return;
        }
        this.a = true;
        o1 o1Var = this.d;
        if (o1Var == null) {
            o1Var = new o1(this, (byte) 9);
            this.d = o1Var;
        }
        postDelayed(o1Var, ViewConfiguration.getTapTimeout());
    }
}
