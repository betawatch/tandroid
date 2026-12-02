// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class eu4 extends View {
    public View E;
    public cu4 F;
    public final AtomicBoolean G;
    public final AtomicBoolean H;
    public final Handler I;
    public final fw3 J;
    public int a;
    public long b;
    public int c;
    public bu4 d;
    public final AtomicInteger e;
    public int f;
    public final Paint h;
    public final Paint n;
    public WindowManager r;
    public WindowManager.LayoutParams s;
    public Window w;
    public HandlerThread x;
    public au4 y;

    public eu4(LaunchActivity launchActivity) {
        super(launchActivity.getApplicationContext());
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.e = new AtomicInteger(0);
        this.f = 0;
        Paint paint = new Paint(1);
        this.h = paint;
        Paint paint2 = new Paint(1);
        this.n = paint2;
        this.G = new AtomicBoolean(false);
        this.H = new AtomicBoolean(false);
        this.I = new Handler(Looper.getMainLooper());
        this.J = new fw3(this, (byte) 11);
        paint.setColor(-1342177280);
        paint2.setColor(-1);
        paint2.setTextSize(ol.M(9.0f));
        paint2.setFakeBoldText(true);
        paint2.setTypeface(ol.o1("fonts/rmono.ttf"));
        setWillNotDraw(false);
    }

    public static eu4 a(LaunchActivity launchActivity, a66 a66Var) {
        eu4 eu4Var = new eu4(launchActivity);
        eu4Var.setObservedView(a66Var);
        eu4Var.r = (WindowManager) launchActivity.getSystemService("window");
        eu4Var.w = launchActivity.getWindow();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2, 792, -3);
        eu4Var.s = layoutParams;
        layoutParams.gravity = 8388627;
        int M = ol.M(12.0f);
        WindowManager.LayoutParams layoutParams2 = eu4Var.s;
        layoutParams2.x = M;
        layoutParams2.y = M;
        layoutParams2.width = ol.M(260.0f);
        eu4Var.r.addView(eu4Var, eu4Var.s);
        eu4Var.H.set(true);
        if (eu4Var.G.getAndSet(true)) {
            return eu4Var;
        }
        HandlerThread handlerThread = new HandlerThread("FrameMetrics");
        eu4Var.x = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(eu4Var.x.getLooper());
        au4 au4Var = new au4();
        eu4Var.y = au4Var;
        eu4Var.w.addOnFrameMetricsAvailableListener(au4Var, handler);
        byte b = 0;
        eu4Var.d = new bu4(eu4Var, b);
        Choreographer.getInstance().postFrameCallback(eu4Var.d);
        View view = eu4Var.E;
        if (view != null) {
            eu4Var.F = new cu4(eu4Var, b);
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnDrawListener(eu4Var.F);
            }
        }
        eu4Var.I.post(eu4Var.J);
        return eu4Var;
    }

    public static void c(FrameMetrics frameMetrics) {
        for (du4 du4Var : du4.values()) {
            if (Build.VERSION.SDK_INT >= du4Var.c) {
                long metric = frameMetrics.getMetric(du4Var.a);
                du4Var.d = metric;
                if (metric >= 0) {
                    double d = metric / 1000000.0d;
                    double d2 = du4Var.e;
                    if (d2 != 0.0d) {
                        d = ((d - d2) * 0.05d) + d2;
                    }
                    du4Var.e = d;
                }
            } else {
                du4Var.d = Long.MIN_VALUE;
            }
        }
    }

    public final void b() {
        au4 au4Var;
        this.G.set(false);
        this.I.removeCallbacks(this.J);
        Window window = this.w;
        if (window != null && (au4Var = this.y) != null) {
            window.removeOnFrameMetricsAvailableListener(au4Var);
        }
        if (this.d != null) {
            Choreographer.getInstance().removeFrameCallback(this.d);
            this.d = null;
        }
        View view = this.E;
        if (view != null && this.F != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnDrawListener(this.F);
            }
            this.F = null;
        }
        HandlerThread handlerThread = this.x;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        if (this.r != null && this.H.getAndSet(false)) {
            try {
                this.r.removeViewImmediate(this);
            } catch (Throwable unused) {
            }
        }
        this.r = null;
        this.s = null;
        this.w = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String format;
        double d;
        eu4 eu4Var = this;
        float M = ol.M(8.0f);
        float M2 = ol.M(11.0f);
        canvas.drawRoundRect(0.0f, 0.0f, eu4Var.getWidth() > 0 ? eu4Var.getWidth() : ol.M(260.0f), ((du4.values().length + 9) * M2) + (2.0f * M), ol.M(10.0f), ol.M(10.0f), eu4Var.h);
        float f = M + M2;
        du4[] values = du4.values();
        int length = values.length;
        double d2 = 0.0d;
        double d3 = 0.0d;
        double d4 = 0.0d;
        double d5 = 0.0d;
        float f2 = M2;
        long j = 0;
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            float f3 = f2;
            Paint paint = eu4Var.n;
            if (i >= length) {
                long j5 = j4;
                long max = Math.max(j, Math.max(j2, j3));
                double d6 = d4;
                long j6 = j3;
                double d7 = d5;
                long j7 = j2;
                double d8 = d3;
                double max2 = Math.max(d8, Math.max(d7, d6));
                float f4 = f + f3;
                Locale locale = Locale.US;
                canvas.drawText(String.format(locale, "%-16s : %5.2f / %5.2f ms", "ui", Double.valueOf(j / 1000000.0d), Double.valueOf(d8)), M, f4, paint);
                float f5 = f4 + f3;
                canvas.drawText(String.format(locale, "%-16s : %5.2f / %5.2f ms", "rt", Double.valueOf(j7 / 1000000.0d), Double.valueOf(d7)), M, f5, paint);
                float f6 = f5 + f3;
                canvas.drawText(String.format(locale, "%-16s : %5.2f / %5.2f ms", "gpu", Double.valueOf(j6 / 1000000.0d), Double.valueOf(d6)), M, f6, paint);
                float f7 = f6 + f3;
                canvas.drawText(String.format(locale, "%-16s : %5.2f / %5.2f ms", "other", Double.valueOf(j5 / 1000000.0d), Double.valueOf(d2)), M, f7, paint);
                float f8 = f7 + f3;
                canvas.drawText(String.format(locale, "%-16s : %5.2f / %5.2f ms", "frame", Double.valueOf(max / 1000000.0d), Double.valueOf(max2)), M, f8, paint);
                float f9 = f8 + f3 + f3;
                canvas.drawText(String.format(locale, "%-16s : %d /s", "vsync", Integer.valueOf(this.c)), M, f9, paint);
                canvas.drawText(String.format(locale, "%-16s : %d /s", this.E != null ? "onDraw" : "onDraw (none)", Integer.valueOf(this.f)), M, f9 + f3, paint);
                return;
            }
            int i2 = length;
            du4 du4Var = values[i];
            int i3 = i;
            boolean z = Build.VERSION.SDK_INT >= du4Var.c;
            String str = du4Var.b;
            long j8 = j4;
            if (z) {
                long j9 = du4Var.d;
                if (j9 >= 0) {
                    format = String.format(Locale.US, "%-16s : %5.2f / %5.2f ms", str, Double.valueOf(j9 / 1000000.0d), Double.valueOf(du4Var.e));
                    switch (du4Var.ordinal()) {
                        case 0:
                        case 7:
                            j4 = j8 + du4Var.d;
                            d2 += du4Var.e;
                            break;
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                            j += du4Var.d;
                            d3 += du4Var.e;
                            j4 = j8;
                            break;
                        case 5:
                            long j10 = du4Var.d;
                            j += j10;
                            d = du4Var.e;
                            d3 += d;
                            j2 += j10;
                            d5 += d;
                            j4 = j8;
                            break;
                        case 6:
                            j2 += du4Var.d;
                            d = du4Var.e;
                            d5 += d;
                            j4 = j8;
                            break;
                        case 8:
                            j3 += du4Var.d;
                            d4 += du4Var.e;
                            j4 = j8;
                            break;
                        default:
                            j4 = j8;
                            break;
                    }
                    canvas.drawText(format, M, f, paint);
                    f += f3;
                    i = i3 + 1;
                    eu4Var = this;
                    f2 = f3;
                    length = i2;
                }
            }
            format = String.format(Locale.US, "%-16s : n/a", str);
            j4 = j8;
            canvas.drawText(format, M, f, paint);
            f += f3;
            i = i3 + 1;
            eu4Var = this;
            f2 = f3;
            length = i2;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(ol.M(210.0f), ((du4.values().length + 9) * ol.M(11.0f)) + (ol.M(8.0f) << 1));
    }

    public void setObservedView(View view) {
        View view2;
        View view3 = this.E;
        if (view3 != null && this.F != null) {
            ViewTreeObserver viewTreeObserver = view3.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnDrawListener(this.F);
            }
            this.F = null;
        }
        this.E = view;
        if (!this.G.get() || (view2 = this.E) == null) {
            return;
        }
        this.F = new cu4(this, (byte) 0);
        ViewTreeObserver viewTreeObserver2 = view2.getViewTreeObserver();
        if (viewTreeObserver2.isAlive()) {
            viewTreeObserver2.addOnDrawListener(this.F);
        }
    }
}
