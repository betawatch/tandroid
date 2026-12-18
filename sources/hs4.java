// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class hs4 {
    public final Activity a;
    public final ds4 b;
    public final ds4 c;
    public final WindowManager e;
    public final View f;
    public final WindowManager.LayoutParams g;
    public ValueAnimator i;
    public int j;
    public int k;
    public int l;
    public float m;
    public int n;
    public RadialGradient r;
    public final Paint s;
    public final ArrayList d = new ArrayList();
    public float h = 0.0f;
    public float o = 0.75f;
    public float p = 1.0f;
    public final Matrix q = new Matrix();

    public hs4(Activity activity, WindowManager windowManager, View view, WindowManager.LayoutParams layoutParams) {
        Paint paint = new Paint(1);
        this.s = paint;
        this.a = activity;
        this.e = windowManager;
        this.f = view;
        this.g = layoutParams;
        this.b = new ds4(this, activity, (byte) 0);
        this.c = new ds4(this, activity, (byte) 1);
        paint.setAlpha(0);
    }

    public static int f(float f) {
        return f < 0.5f ? lq2.f(Utilities.i(f / 0.5f, 1.0f, 0.0f), -7544833, -1) : lq2.f(Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f), -1, -70004);
    }

    public final void a(gs4 gs4Var) {
        gs4Var.setInvert(this.h);
        this.d.add(gs4Var);
    }

    public final void b(Canvas canvas, boolean z) {
        if (this.r != null) {
            g();
            this.r.setLocalMatrix(this.q);
            Paint paint = this.s;
            if (z) {
                canvas.drawRect(0.0f, 0.0f, this.j, this.k, paint);
                return;
            }
            RectF rectF = cm.P;
            ds4 ds4Var = this.c;
            rectF.set(0.0f, 0.0f, ds4Var.getMeasuredWidth(), ds4Var.getMeasuredHeight());
            canvas.drawRoundRect(rectF, cm.M(12.0f) - 2, cm.M(12.0f) - 2, paint);
        }
    }

    public final void c(qsb qsbVar) {
        h(this.p);
        e(1.0f, 320L, qsbVar);
    }

    public final void d() {
        h(-1.0f);
        e(0.0f, 240L, null);
    }

    public final void e(float f, long j, Runnable runnable) {
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.i = null;
        }
        if (j <= 0) {
            this.h = f;
            i();
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h, f);
        this.i = ofFloat;
        ofFloat.addUpdateListener(new kg4((Object) this, (byte) 8));
        this.i.addListener(new es4(this, f, runnable, (byte) 0));
        this.i.setDuration(j);
        this.i.setInterpolator(i83.i);
        this.i.start();
    }

    public final void g() {
        RadialGradient radialGradient;
        int i = this.l;
        int i2 = this.n;
        ds4 ds4Var = this.b;
        if (i == i2 && this.j == ds4Var.getMeasuredWidth() && this.k == ds4Var.getMeasuredHeight() && Math.abs(this.m - this.h) <= 0.005f) {
            return;
        }
        this.l = this.n;
        this.j = ds4Var.getMeasuredWidth();
        int measuredHeight = ds4Var.getMeasuredHeight();
        this.k = measuredHeight;
        this.m = this.h;
        if (this.j <= 0 || measuredHeight <= 0) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            float f = this.j * 0.5f;
            float f2 = this.k * 0.4f;
            float min = (2.0f - this.h) * (Math.min(r1, r11) / 2.0f) * 1.35f;
            ColorSpace.Named named = ColorSpace.Named.EXTENDED_SRGB;
            long[] jArr = {Color.valueOf(Color.red(this.n) / 255.0f, Color.green(this.n) / 255.0f, Color.blue(this.n) / 255.0f, 0.0f, ColorSpace.get(named)).pack(), Color.valueOf(Color.red(this.n) / 255.0f, Color.green(this.n) / 255.0f, Color.blue(this.n) / 255.0f, 1.0f, ColorSpace.get(named)).pack()};
            float[] fArr = {cm.U1(0.9f, 0.22f, this.h), 1.0f};
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            radialGradient = bx1.b(f, f2, min, jArr, fArr);
            this.r = radialGradient;
        } else {
            RadialGradient radialGradient2 = new RadialGradient(this.j * 0.5f, this.k * 0.4f, (2.0f - this.h) * (Math.min(r1, r11) / 2.0f) * 1.35f, new int[]{lq2.o(this.n, 0), this.n}, new float[]{cm.U1(0.9f, 0.22f, this.h), 1.0f}, Shader.TileMode.CLAMP);
            this.r = radialGradient2;
            radialGradient = radialGradient2;
        }
        this.s.setShader(radialGradient);
        ds4Var.invalidate();
        this.c.invalidate();
    }

    public final void h(float f) {
        Window window;
        WindowManager.LayoutParams layoutParams;
        View view = this.f;
        if (view != null && (layoutParams = this.g) != null) {
            layoutParams.screenBrightness = f;
            WindowManager windowManager = this.e;
            if (windowManager != null) {
                windowManager.updateViewLayout(view, layoutParams);
                return;
            }
            return;
        }
        Activity X = cm.X(this.a);
        if (X == null) {
            X = LaunchActivity.L1;
        }
        if (X == null || X.isFinishing() || (window = X.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = f;
        window.setAttributes(attributes);
    }

    public final void i() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                this.s.setAlpha((int) (this.p * 255.0f * this.h));
                this.b.invalidate();
                this.c.invalidate();
                return;
            }
            ((gs4) arrayList.get(i)).setInvert(this.h);
            ((gs4) arrayList.get(i)).invalidate();
            i++;
        }
    }
}
