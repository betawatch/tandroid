// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaMetadataRetriever;
import android.os.AsyncTask;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class h1d extends View {
    public static final Object j0 = new Object();
    public MediaMetadataRetriever H;
    public g1d I;
    public final ArrayList J;
    public e1d K;
    public long L;
    public int M;
    public int N;
    public int O;
    public float P;
    public float Q;
    public final RectF R;
    public int S;
    public int T;
    public final Paint U;
    public final ArrayList V;
    public final Rect W;
    public long a;
    public final Paint a0;
    public int b;
    public final Paint b0;
    public int c;
    public final Paint c0;
    public float d;
    public final Paint d0;
    public float e;
    public final Paint e0;
    public float f;
    public final Paint f0;
    public final hn g0;
    public boolean h;
    private Path h0;
    public boolean i0;
    public boolean n;
    public boolean r;
    public float s;
    public float w;
    public boolean x;
    public ParcelFileDescriptor y;

    public h1d(Context context) {
        super(context);
        this.e = 1.0f;
        this.s = 0.5f;
        this.J = new ArrayList();
        this.P = 1.0f;
        this.Q = 0.0f;
        this.R = new RectF();
        this.T = 0;
        this.U = new Paint(3);
        ArrayList arrayList = new ArrayList();
        this.V = arrayList;
        Rect rect = new Rect();
        this.W = rect;
        Paint paint = new Paint(1);
        this.a0 = paint;
        Paint paint2 = new Paint(1);
        this.b0 = paint2;
        Paint paint3 = new Paint(1);
        this.c0 = paint3;
        Paint paint4 = new Paint(1);
        this.d0 = paint4;
        Paint paint5 = new Paint(1);
        this.e0 = paint5;
        Paint paint6 = new Paint(1);
        this.f0 = paint6;
        this.g0 = new hn(0.0f, this, 0L, 200L, i83.j);
        this.h0 = new Path();
        paint.setColor(-1);
        paint2.setColor(-256);
        paint3.setColor(637534208);
        paint4.setColor(1291845632);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint6.setColor(-16777216);
        arrayList.add(rect);
    }

    public final void a() {
        ArrayList arrayList;
        Bitmap bitmap;
        synchronized (j0) {
            try {
                ParcelFileDescriptor parcelFileDescriptor = this.y;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                    this.y = null;
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = this.H;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                    this.H = null;
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
        int i = 0;
        while (true) {
            int size = this.J.size();
            arrayList = this.J;
            if (i >= size) {
                break;
            }
            f1d f1dVar = (f1d) arrayList.get(i);
            if (f1dVar != null && (bitmap = f1dVar.a) != null) {
                bitmap.recycle();
            }
            i++;
        }
        arrayList.clear();
        e1d e1dVar = this.K;
        if (e1dVar != null) {
            e1dVar.cancel(true);
            this.K = null;
        }
    }

    public abstract void b(Canvas canvas, RectF rectF);

    public final void c(float f, float f2, Canvas canvas, Paint paint) {
        float O = cm.O(12.0f);
        float M = cm.M(2.0f);
        float M2 = cm.M(46.0f) + M;
        float f3 = (1.0f - f2) * ((M2 - M) / 2.0f);
        float f4 = M + f3;
        float f5 = M2 - f3;
        Paint paint2 = this.c0;
        paint2.setAlpha((int) (38.0f * f2));
        paint.setAlpha((int) (f2 * 255.0f));
        float measuredWidth = (((getMeasuredWidth() - (O * 2.0f)) - cm.M(20.0f)) * f) + O + cm.M(10.0f);
        float O2 = measuredWidth - cm.O(1.5f);
        float O3 = cm.O(1.5f) + measuredWidth;
        RectF rectF = this.R;
        rectF.set(O2, f4, O3, f5);
        rectF.inset(-cm.O(0.66f), -cm.O(0.66f));
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint2);
        rectF.set(measuredWidth - cm.O(1.5f), f4, cm.O(1.5f) + measuredWidth, f5);
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
    }

    public final void d(int i) {
        int i2;
        if (this.H == null) {
            return;
        }
        if (i == 0) {
            this.N = cm.M(38.0f);
            this.O = Math.max(1, (int) Math.ceil((getMeasuredWidth() - cm.M(32.0f)) / (this.N * Utilities.i((this.b == 0 || (i2 = this.c) == 0) ? 1.0f : r1 / i2, 1.3333334f, 0.5625f))));
            this.M = (int) Math.ceil((getMeasuredWidth() - cm.M(32.0f)) / this.O);
            this.L = this.a / this.O;
        }
        e1d e1dVar = new e1d(this);
        this.K = e1dVar;
        e1dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Integer.valueOf(i), null, null);
    }

    public float getLeftProgress() {
        return this.d;
    }

    public long getLength() {
        return Math.max(1L, this.a);
    }

    public float getProgress() {
        return this.s;
    }

    public float getRightProgress() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        Canvas canvas2;
        float O = cm.O(12.0f);
        float measuredWidth = getMeasuredWidth() - (O * 2.0f);
        float M = cm.M(10.0f) + O + ((int) ((measuredWidth - cm.M(20.0f)) * this.d));
        float M2 = cm.M(10.0f) + O + ((int) ((measuredWidth - cm.M(20.0f)) * this.e));
        float M3 = cm.M(6.0f);
        float M4 = M3 + cm.M(38.0f);
        ArrayList arrayList = this.J;
        if (arrayList.isEmpty() && this.K == null) {
            RectF rectF = cm.P;
            rectF.set(O, M3, measuredWidth + O, M4);
            canvas.save();
            this.h0.rewind();
            this.h0.addRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.h0);
            b(canvas, rectF);
            canvas.restore();
            d(0);
            f = 2.0f;
            f2 = 10.0f;
            f3 = 6.0f;
            f4 = M;
            f6 = M3;
            f5 = M2;
        } else {
            canvas.save();
            this.h0.rewind();
            RectF rectF2 = cm.P;
            float f7 = O + measuredWidth;
            rectF2.set(O, M3, f7, M4);
            f = 2.0f;
            f2 = 10.0f;
            f3 = 6.0f;
            this.h0.addRoundRect(rectF2, cm.M(6.0f), cm.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.h0);
            boolean z = arrayList.size() < this.O;
            this.i0 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((f1d) arrayList.get(i)).a == null) {
                        this.i0 = true;
                        break;
                    }
                    i++;
                }
            }
            if (this.i0) {
                RectF rectF3 = cm.P;
                rectF3.set(O, M3, cm.M(4.0f) + f7, M4);
                b(canvas, rectF3);
            }
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                f1d f1dVar = (f1d) arrayList.get(i3);
                Bitmap bitmap = f1dVar.a;
                if (bitmap != null) {
                    float f8 = (this.M * i2) + O;
                    float M5 = cm.M(6.0f);
                    float f9 = f1dVar.b;
                    if (f9 != 1.0f) {
                        float f10 = f9 + 0.045714285f;
                        f1dVar.b = f10;
                        if (f10 > 1.0f) {
                            f1dVar.b = 1.0f;
                        } else {
                            invalidate();
                        }
                        int interpolation = (int) (i83.h.getInterpolation(f1dVar.b) * 255.0f);
                        Paint paint = this.U;
                        paint.setAlpha(interpolation);
                        canvas.drawBitmap(bitmap, f8, M5, paint);
                    } else {
                        canvas.drawBitmap(bitmap, f8, M5, (Paint) null);
                    }
                }
                i2++;
            }
            float M6 = cm.M(46.0f);
            Paint paint2 = this.d0;
            canvas.drawRect(O, M3, M, M6, paint2);
            f4 = M;
            canvas.drawRect(M2, M3, f7, M4, paint2);
            f5 = M2;
            f6 = M3;
            canvas.restore();
        }
        boolean z2 = this.x;
        Paint paint3 = this.a0;
        if (z2) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v18.d4, 31);
            float O2 = f4 - cm.O(f2);
            float O3 = cm.O(f2) + f5;
            RectF rectF4 = this.R;
            rectF4.set(O2, f6, O3, M4);
            paint3.setAlpha(v18.d4);
            canvas2.drawRoundRect(rectF4, cm.O(f3), cm.O(f3), paint3);
            rectF4.set(f4, cm.O(f) + f6, f5, M4 - cm.O(f));
            canvas2.drawRect(rectF4, this.e0);
            canvas2.restore();
            float M7 = cm.M(f);
            float M8 = cm.M(f2);
            float O4 = f4 - ((cm.O(f2) - M7) / f);
            float f11 = (((M4 - f6) - M8) / f) + f6;
            float f12 = M8 + f11;
            rectF4.set(O4, f11, O4 - M7, f12);
            float O5 = cm.O(f3);
            float O6 = cm.O(f3);
            Paint paint4 = this.f0;
            canvas2.drawRoundRect(rectF4, O5, O6, paint4);
            float O7 = ((cm.O(f2) - M7) / f) + f5;
            rectF4.set(O7, f11, M7 + O7, f12);
            canvas2.drawRoundRect(rectF4, cm.O(f3), cm.O(f3), paint4);
        }
        float e = this.g0.e(false, 0.0f);
        if (e > 0.0f) {
            c(this.e, e, canvas2, paint3);
        }
        c(this.s, 1.0f - e, canvas2, paint3);
        if (this.x) {
            c(this.f, 1.0f, canvas2, this.b0);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 29) {
            this.W.set(i, 0, i3, getMeasuredHeight());
            setSystemGestureExclusionRects(this.V);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        Bitmap bitmap;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.S != size) {
            int i3 = 0;
            while (true) {
                arrayList = this.J;
                if (i3 >= arrayList.size()) {
                    break;
                }
                f1d f1dVar = (f1d) arrayList.get(i3);
                if (f1dVar != null && (bitmap = f1dVar.a) != null) {
                    bitmap.recycle();
                }
                i3++;
            }
            arrayList.clear();
            e1d e1dVar = this.K;
            if (e1dVar != null) {
                e1dVar.cancel(true);
                this.K = null;
            }
            invalidate();
            this.S = size;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x016d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        g1d g1dVar;
        if (motionEvent != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int measuredWidth = getMeasuredWidth() - cm.M(44.0f);
            float f = measuredWidth;
            int M = cm.M(22.0f) + ((int) (this.d * f));
            int M2 = cm.M(22.0f) + ((int) (this.s * f));
            int M3 = cm.M(22.0f) + ((int) (this.e * f));
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (this.H != null) {
                    int M4 = cm.M(16.0f);
                    int M5 = cm.M(8.0f);
                    if (M3 != M && M2 - M5 <= x && x <= M5 + M2 && y >= 0.0f && y <= getMeasuredHeight()) {
                        g1d g1dVar2 = this.I;
                        if (g1dVar2 != null) {
                            ((s01) g1dVar2).b(2);
                        }
                        this.r = true;
                        this.w = (int) (x - M2);
                        invalidate();
                        return true;
                    }
                    if (M - M4 <= x && x <= Math.min(M + M4, M3) && y >= 0.0f && y <= getMeasuredHeight()) {
                        g1d g1dVar3 = this.I;
                        if (g1dVar3 != null) {
                            ((s01) g1dVar3).b(0);
                        }
                        this.h = true;
                        this.w = (int) (x - M);
                        invalidate();
                        return true;
                    }
                    if (M3 - M4 <= x && x <= M4 + M3 && y >= 0.0f && y <= getMeasuredHeight()) {
                        g1d g1dVar4 = this.I;
                        if (g1dVar4 != null) {
                            ((s01) g1dVar4).b(1);
                        }
                        this.n = true;
                        this.w = (int) (x - M3);
                        invalidate();
                        return true;
                    }
                    if (M <= x && x <= M3 && y >= 0.0f && y <= getMeasuredHeight()) {
                        g1d g1dVar5 = this.I;
                        if (g1dVar5 != null) {
                            ((s01) g1dVar5).b(2);
                        }
                        this.r = true;
                        float M6 = (x - cm.M(16.0f)) / f;
                        this.s = M6;
                        g1d g1dVar6 = this.I;
                        if (g1dVar6 != null) {
                            s01 s01Var = (s01) g1dVar6;
                            PhotoViewer photoViewer = (PhotoViewer) s01Var.d;
                            if (photoViewer.J2 != null) {
                                if (photoViewer.g2 == 1) {
                                    s01Var.h(0);
                                }
                                s01Var.f(M6);
                            }
                        }
                        this.w = 0.0f;
                        invalidate();
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (this.h) {
                    g1d g1dVar7 = this.I;
                    if (g1dVar7 != null) {
                        ((s01) g1dVar7).c(0);
                    }
                    this.h = false;
                    return true;
                }
                if (this.n) {
                    g1d g1dVar8 = this.I;
                    if (g1dVar8 != null) {
                        ((s01) g1dVar8).c(1);
                    }
                    this.n = false;
                    return true;
                }
                if (this.r) {
                    g1d g1dVar9 = this.I;
                    if (g1dVar9 != null) {
                        ((s01) g1dVar9).c(2);
                    }
                    this.r = false;
                }
            } else if (motionEvent.getAction() == 2) {
                if (this.r) {
                    float M7 = (((int) (x - this.w)) - cm.M(16.0f)) / f;
                    this.s = M7;
                    float f2 = this.d;
                    if (M7 >= f2) {
                        f2 = this.e;
                        if (M7 > f2) {
                            this.s = f2;
                        }
                        g1dVar = this.I;
                        if (g1dVar != null) {
                            s01 s01Var2 = (s01) g1dVar;
                            PhotoViewer photoViewer2 = (PhotoViewer) s01Var2.d;
                            if (photoViewer2.J2 != null) {
                                if (photoViewer2.g2 == 1) {
                                    s01Var2.h(0);
                                }
                                s01Var2.f(M7);
                            }
                        }
                        invalidate();
                        return true;
                    }
                    this.s = f2;
                    M7 = f2;
                    g1dVar = this.I;
                    if (g1dVar != null) {
                    }
                    invalidate();
                    return true;
                }
                if (this.h) {
                    int i = (int) (x - this.w);
                    if (i < cm.M(16.0f)) {
                        M3 = cm.M(16.0f);
                    } else if (i <= M3) {
                        M3 = i;
                    }
                    float M8 = (M3 - cm.M(16.0f)) / f;
                    this.d = M8;
                    float f3 = this.e;
                    float f4 = f3 - M8;
                    float f5 = this.P;
                    if (f4 > f5) {
                        f3 = M8 + f5;
                        this.e = f3;
                    } else {
                        float f6 = this.Q;
                        if (f6 != 0.0f && f4 < f6) {
                            M8 = f3 - f6;
                            this.d = M8;
                            if (M8 < 0.0f) {
                                this.d = 0.0f;
                                M8 = 0.0f;
                            }
                        }
                    }
                    float f7 = this.s;
                    if (M8 > f7) {
                        this.s = M8;
                    } else if (f3 < f7) {
                        this.s = f3;
                    }
                    g1d g1dVar10 = this.I;
                    if (g1dVar10 != null) {
                        s01 s01Var3 = (s01) g1dVar10;
                        PhotoViewer photoViewer3 = (PhotoViewer) s01Var3.d;
                        b0d b0dVar = photoViewer3.J2;
                        if (b0dVar != null) {
                            if (b0dVar.c0()) {
                                photoViewer3.K2 = false;
                                photoViewer3.J2.f0();
                                photoViewer3.i0.invalidate();
                            }
                            s01Var3.h(1);
                            s01Var3.f(M8);
                            photoViewer3.t3.h(false, 0.0f);
                            photoViewer3.c8.setProgress(M8);
                            photoViewer3.P2();
                        }
                    }
                    invalidate();
                    return true;
                }
                if (this.n) {
                    int i2 = (int) (x - this.w);
                    if (i2 >= M) {
                        M = i2 > cm.M(16.0f) + measuredWidth ? cm.M(16.0f) + measuredWidth : i2;
                    }
                    float M9 = (M - cm.M(16.0f)) / f;
                    this.e = M9;
                    float f8 = this.d;
                    float f9 = M9 - f8;
                    float f10 = this.P;
                    if (f9 > f10) {
                        f8 = M9 - f10;
                        this.d = f8;
                    } else {
                        float f11 = this.Q;
                        if (f11 != 0.0f && f9 < f11) {
                            M9 = f8 + f11;
                            this.e = M9;
                            if (M9 > 1.0f) {
                                this.e = 1.0f;
                                M9 = 1.0f;
                            }
                        }
                    }
                    float f12 = this.s;
                    if (f8 > f12) {
                        this.s = f8;
                    } else if (M9 < f12) {
                        this.s = M9;
                    }
                    g1d g1dVar11 = this.I;
                    if (g1dVar11 != null) {
                        ((s01) g1dVar11).e(M9);
                    }
                    invalidate();
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public void setDelegate(g1d g1dVar) {
        this.I = g1dVar;
    }

    public void setMaxProgressDiff(float f) {
        this.P = f;
        float f2 = this.e;
        float f3 = this.d;
        if (f2 - f3 > f) {
            this.e = f3 + f;
            invalidate();
        }
    }

    public void setMinProgressDiff(float f) {
        this.Q = f;
    }

    public void setMode(int i) {
        if (this.T == i) {
            return;
        }
        this.T = i;
        invalidate();
    }

    public void setProgress(float f) {
        if (this.x && (f <= 0.0f || f >= 1.0f)) {
            f = this.f;
        }
        long j = this.a;
        float f2 = j != 0 ? 240.0f / j : 0.0f;
        float f3 = this.s;
        if (f < f3 && f <= this.d + f2 && f3 + f2 >= this.e) {
            this.g0.e(true, 1.0f);
        }
        this.s = f;
        invalidate();
    }

    public void setRightProgress(float f) {
        this.e = f;
        g1d g1dVar = this.I;
        if (g1dVar != null) {
            ((s01) g1dVar).b(1);
        }
        g1d g1dVar2 = this.I;
        if (g1dVar2 != null) {
            ((s01) g1dVar2).e(this.e);
        }
        g1d g1dVar3 = this.I;
        if (g1dVar3 != null) {
            ((s01) g1dVar3).c(1);
        }
        invalidate();
    }
}
