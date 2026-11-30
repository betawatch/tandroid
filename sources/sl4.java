// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class sl4 {
    public final Context a;
    public final ol4 b;
    public final ol4 c;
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

    public sl4(Context context, WindowManager windowManager, View view, WindowManager.LayoutParams layoutParams) {
        Paint paint = new Paint(1);
        this.s = paint;
        this.a = context;
        this.e = windowManager;
        this.f = view;
        this.g = layoutParams;
        this.b = new ol4(this, context, (byte) 0);
        this.c = new ol4(this, context, (byte) 1);
        paint.setAlpha(0);
    }

    public static int f(float f) {
        return f < 0.5f ? fn2.f(Utilities.i(f / 0.5f, 1.0f, 0.0f), -7544833, -1) : fn2.f(Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f), -1, -70004);
    }

    public final void a(rl4 rl4Var) {
        rl4Var.setInvert(this.h);
        this.d.add(rl4Var);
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
            RectF rectF = hl.P;
            ol4 ol4Var = this.c;
            rectF.set(0.0f, 0.0f, ol4Var.getMeasuredWidth(), ol4Var.getMeasuredHeight());
            canvas.drawRoundRect(rectF, hl.M(12.0f) - 2, hl.M(12.0f) - 2, paint);
        }
    }

    public final void c(peb pebVar) {
        h(this.p);
        e(1.0f, 320L, pebVar);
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
        ofFloat.addUpdateListener(new gi4((Object) this, (byte) 1));
        this.i.addListener(new pl4(this, f, runnable, (byte) 0));
        this.i.setDuration(j);
        this.i.setInterpolator(v43.i);
        this.i.start();
    }

    public final void g() {
        RadialGradient radialGradient;
        int i = this.l;
        int i2 = this.n;
        ol4 ol4Var = this.b;
        if (i == i2 && this.j == ol4Var.getMeasuredWidth() && this.k == ol4Var.getMeasuredHeight() && Math.abs(this.m - this.h) <= 0.005f) {
            return;
        }
        this.l = this.n;
        this.j = ol4Var.getMeasuredWidth();
        int measuredHeight = ol4Var.getMeasuredHeight();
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
            float[] fArr = {hl.S1(0.9f, 0.22f, this.h), 1.0f};
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            radialGradient = xk1.b(f, f2, min, jArr, fArr);
            this.r = radialGradient;
        } else {
            RadialGradient radialGradient2 = new RadialGradient(this.j * 0.5f, this.k * 0.4f, (2.0f - this.h) * (Math.min(r1, r11) / 2.0f) * 1.35f, new int[]{fn2.o(this.n, 0), this.n}, new float[]{hl.S1(0.9f, 0.22f, this.h), 1.0f}, Shader.TileMode.CLAMP);
            this.r = radialGradient2;
            radialGradient = radialGradient2;
        }
        this.s.setShader(radialGradient);
        ol4Var.invalidate();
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
        Activity X = hl.X(this.a);
        if (X == null) {
            X = LaunchActivity.H1;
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
            ((rl4) arrayList.get(i)).setInvert(this.h);
            ((rl4) arrayList.get(i)).invalidate();
            i++;
        }
    }
}
