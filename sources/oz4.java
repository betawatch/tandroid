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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oz4 extends View {
    public View H;
    public mz4 I;
    public final AtomicBoolean J;
    public final AtomicBoolean K;
    public final Handler L;
    public final rz3 M;
    public int a;
    public long b;
    public int c;
    public g12 d;
    public final AtomicInteger e;
    public int f;
    public final Paint h;
    public final Paint n;
    public WindowManager r;
    public WindowManager.LayoutParams s;
    public Window w;
    public HandlerThread x;
    public lz4 y;

    public oz4(LaunchActivity launchActivity) {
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
        this.J = new AtomicBoolean(false);
        this.K = new AtomicBoolean(false);
        this.L = new Handler(Looper.getMainLooper());
        this.M = new rz3(this, (byte) 11);
        paint.setColor(-1342177280);
        paint2.setColor(-1);
        paint2.setTextSize(cm.M(9.0f));
        paint2.setFakeBoldText(true);
        paint2.setTypeface(cm.q1("fonts/rmono.ttf"));
        setWillNotDraw(false);
    }

    public static oz4 a(LaunchActivity launchActivity, la6 la6Var) {
        oz4 oz4Var = new oz4(launchActivity);
        oz4Var.setObservedView(la6Var);
        oz4Var.r = (WindowManager) launchActivity.getSystemService("window");
        oz4Var.w = launchActivity.getWindow();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2, 792, -3);
        oz4Var.s = layoutParams;
        layoutParams.gravity = 8388627;
        int M = cm.M(12.0f);
        WindowManager.LayoutParams layoutParams2 = oz4Var.s;
        layoutParams2.x = M;
        layoutParams2.y = M;
        layoutParams2.width = cm.M(260.0f);
        oz4Var.r.addView(oz4Var, oz4Var.s);
        byte b = 1;
        oz4Var.K.set(true);
        if (oz4Var.J.getAndSet(true)) {
            return oz4Var;
        }
        HandlerThread handlerThread = new HandlerThread("FrameMetrics");
        oz4Var.x = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(oz4Var.x.getLooper());
        lz4 lz4Var = new lz4();
        oz4Var.y = lz4Var;
        oz4Var.w.addOnFrameMetricsAvailableListener(lz4Var, handler);
        oz4Var.d = new g12(oz4Var, b);
        Choreographer.getInstance().postFrameCallback(oz4Var.d);
        View view = oz4Var.H;
        if (view != null) {
            oz4Var.I = new mz4(oz4Var, (byte) 0);
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnDrawListener(oz4Var.I);
            }
        }
        oz4Var.L.post(oz4Var.M);
        return oz4Var;
    }

    public static void c(FrameMetrics frameMetrics) {
        for (nz4 nz4Var : nz4.values()) {
            if (Build.VERSION.SDK_INT >= nz4Var.c) {
                long metric = frameMetrics.getMetric(nz4Var.a);
                nz4Var.d = metric;
                if (metric >= 0) {
                    double d = metric / 1000000.0d;
                    double d2 = nz4Var.e;
                    if (d2 != 0.0d) {
                        d = ((d - d2) * 0.05d) + d2;
                    }
                    nz4Var.e = d;
                }
            } else {
                nz4Var.d = Long.MIN_VALUE;
            }
        }
    }

    public final void b() {
        lz4 lz4Var;
        this.J.set(false);
        this.L.removeCallbacks(this.M);
        Window window = this.w;
        if (window != null && (lz4Var = this.y) != null) {
            window.removeOnFrameMetricsAvailableListener(lz4Var);
        }
        if (this.d != null) {
            Choreographer.getInstance().removeFrameCallback(this.d);
            this.d = null;
        }
        View view = this.H;
        if (view != null && this.I != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnDrawListener(this.I);
            }
            this.I = null;
        }
        HandlerThread handlerThread = this.x;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        if (this.r != null && this.K.getAndSet(false)) {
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
        oz4 oz4Var = this;
        float M = cm.M(8.0f);
        float M2 = cm.M(11.0f);
        canvas.drawRoundRect(0.0f, 0.0f, oz4Var.getWidth() > 0 ? oz4Var.getWidth() : cm.M(260.0f), ((nz4.values().length + 9) * M2) + (2.0f * M), cm.M(10.0f), cm.M(10.0f), oz4Var.h);
        float f = M + M2;
        nz4[] values = nz4.values();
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
            Paint paint = oz4Var.n;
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
                canvas.drawText(String.format(locale, "%-16s : %d /s", this.H != null ? "onDraw" : "onDraw (none)", Integer.valueOf(this.f)), M, f9 + f3, paint);
                return;
            }
            int i2 = length;
            nz4 nz4Var = values[i];
            int i3 = i;
            boolean z = Build.VERSION.SDK_INT >= nz4Var.c;
            String str = nz4Var.b;
            long j8 = j4;
            if (z) {
                long j9 = nz4Var.d;
                if (j9 >= 0) {
                    format = String.format(Locale.US, "%-16s : %5.2f / %5.2f ms", str, Double.valueOf(j9 / 1000000.0d), Double.valueOf(nz4Var.e));
                    switch (nz4Var.ordinal()) {
                        case 0:
                        case 7:
                            j4 = j8 + nz4Var.d;
                            d2 += nz4Var.e;
                            break;
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                            j += nz4Var.d;
                            d3 += nz4Var.e;
                            j4 = j8;
                            break;
                        case 5:
                            long j10 = nz4Var.d;
                            j += j10;
                            d = nz4Var.e;
                            d3 += d;
                            j2 += j10;
                            d5 += d;
                            j4 = j8;
                            break;
                        case 6:
                            j2 += nz4Var.d;
                            d = nz4Var.e;
                            d5 += d;
                            j4 = j8;
                            break;
                        case 8:
                            j3 += nz4Var.d;
                            d4 += nz4Var.e;
                            j4 = j8;
                            break;
                        default:
                            j4 = j8;
                            break;
                    }
                    canvas.drawText(format, M, f, paint);
                    f += f3;
                    i = i3 + 1;
                    oz4Var = this;
                    f2 = f3;
                    length = i2;
                }
            }
            format = String.format(Locale.US, "%-16s : n/a", str);
            j4 = j8;
            canvas.drawText(format, M, f, paint);
            f += f3;
            i = i3 + 1;
            oz4Var = this;
            f2 = f3;
            length = i2;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cm.M(210.0f), ((nz4.values().length + 9) * cm.M(11.0f)) + (cm.M(8.0f) << 1));
    }

    public void setObservedView(View view) {
        View view2;
        View view3 = this.H;
        if (view3 != null && this.I != null) {
            ViewTreeObserver viewTreeObserver = view3.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnDrawListener(this.I);
            }
            this.I = null;
        }
        this.H = view;
        if (!this.J.get() || (view2 = this.H) == null) {
            return;
        }
        this.I = new mz4(this, (byte) 0);
        ViewTreeObserver viewTreeObserver2 = view2.getViewTreeObserver();
        if (viewTreeObserver2.isAlive()) {
            viewTreeObserver2.addOnDrawListener(this.I);
        }
    }
}
