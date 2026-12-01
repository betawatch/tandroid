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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class qlc extends View {
    public static final Object g0 = new Object();
    public MediaMetadataRetriever E;
    public plc F;
    public final ArrayList G;
    public nlc H;
    public long I;
    public int J;
    public int K;
    public int L;
    public float M;
    public float N;
    public final RectF O;
    public int P;
    public int Q;
    public final Paint R;
    public final ArrayList S;
    public final Rect T;
    public final Paint U;
    public final Paint V;
    public final Paint W;
    public long a;
    public final Paint a0;
    public int b;
    public final Paint b0;
    public int c;
    public final Paint c0;
    public float d;
    public final lm d0;
    public float e;
    private Path e0;
    public float f;
    public boolean f0;
    public boolean h;
    public boolean n;
    public boolean r;
    public float s;
    public float w;
    public boolean x;
    public ParcelFileDescriptor y;

    public qlc(Context context) {
        super(context);
        this.e = 1.0f;
        this.s = 0.5f;
        this.G = new ArrayList();
        this.M = 1.0f;
        this.N = 0.0f;
        this.O = new RectF();
        this.Q = 0;
        this.R = new Paint(3);
        ArrayList arrayList = new ArrayList();
        this.S = arrayList;
        Rect rect = new Rect();
        this.T = rect;
        Paint paint = new Paint(1);
        this.U = paint;
        Paint paint2 = new Paint(1);
        this.V = paint2;
        Paint paint3 = new Paint(1);
        this.W = paint3;
        Paint paint4 = new Paint(1);
        this.a0 = paint4;
        Paint paint5 = new Paint(1);
        this.b0 = paint5;
        Paint paint6 = new Paint(1);
        this.c0 = paint6;
        this.d0 = new lm(0.0f, this, 0L, 200L, q53.j);
        this.e0 = new Path();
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
        synchronized (g0) {
            try {
                ParcelFileDescriptor parcelFileDescriptor = this.y;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                    this.y = null;
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = this.E;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                    this.E = null;
                }
            } catch (Exception e2) {
                ae4.g(e2, true);
            }
        }
        int i = 0;
        while (true) {
            int size = this.G.size();
            arrayList = this.G;
            if (i >= size) {
                break;
            }
            olc olcVar = (olc) arrayList.get(i);
            if (olcVar != null && (bitmap = olcVar.a) != null) {
                bitmap.recycle();
            }
            i++;
        }
        arrayList.clear();
        nlc nlcVar = this.H;
        if (nlcVar != null) {
            nlcVar.cancel(true);
            this.H = null;
        }
    }

    public abstract void b(Canvas canvas, RectF rectF);

    public final void c(float f, float f2, Canvas canvas, Paint paint) {
        float O = gl.O(12.0f);
        float M = gl.M(2.0f);
        float M2 = gl.M(46.0f) + M;
        float f3 = (1.0f - f2) * ((M2 - M) / 2.0f);
        float f4 = M + f3;
        float f5 = M2 - f3;
        Paint paint2 = this.W;
        paint2.setAlpha((int) (38.0f * f2));
        paint.setAlpha((int) (f2 * 255.0f));
        float measuredWidth = (((getMeasuredWidth() - (O * 2.0f)) - gl.M(20.0f)) * f) + O + gl.M(10.0f);
        float O2 = measuredWidth - gl.O(1.5f);
        float O3 = gl.O(1.5f) + measuredWidth;
        RectF rectF = this.O;
        rectF.set(O2, f4, O3, f5);
        rectF.inset(-gl.O(0.66f), -gl.O(0.66f));
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint2);
        rectF.set(measuredWidth - gl.O(1.5f), f4, gl.O(1.5f) + measuredWidth, f5);
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
    }

    public final void d(int i) {
        int i2;
        if (this.E == null) {
            return;
        }
        if (i == 0) {
            this.K = gl.M(38.0f);
            this.L = Math.max(1, (int) Math.ceil((getMeasuredWidth() - gl.M(32.0f)) / (this.K * Utilities.i((this.b == 0 || (i2 = this.c) == 0) ? 1.0f : r1 / i2, 1.3333334f, 0.5625f))));
            this.J = (int) Math.ceil((getMeasuredWidth() - gl.M(32.0f)) / this.L);
            this.I = this.a / this.L;
        }
        nlc nlcVar = new nlc(this);
        this.H = nlcVar;
        nlcVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Integer.valueOf(i), null, null);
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
        float O = gl.O(12.0f);
        float measuredWidth = getMeasuredWidth() - (O * 2.0f);
        float M = gl.M(10.0f) + O + ((int) ((measuredWidth - gl.M(20.0f)) * this.d));
        float M2 = gl.M(10.0f) + O + ((int) ((measuredWidth - gl.M(20.0f)) * this.e));
        float M3 = gl.M(6.0f);
        float M4 = M3 + gl.M(38.0f);
        ArrayList arrayList = this.G;
        if (arrayList.isEmpty() && this.H == null) {
            RectF rectF = gl.P;
            rectF.set(O, M3, measuredWidth + O, M4);
            canvas.save();
            this.e0.rewind();
            this.e0.addRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.e0);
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
            this.e0.rewind();
            RectF rectF2 = gl.P;
            float f7 = O + measuredWidth;
            rectF2.set(O, M3, f7, M4);
            f = 2.0f;
            f2 = 10.0f;
            f3 = 6.0f;
            this.e0.addRoundRect(rectF2, gl.M(6.0f), gl.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.e0);
            boolean z = arrayList.size() < this.L;
            this.f0 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((olc) arrayList.get(i)).a == null) {
                        this.f0 = true;
                        break;
                    }
                    i++;
                }
            }
            if (this.f0) {
                RectF rectF3 = gl.P;
                rectF3.set(O, M3, gl.M(4.0f) + f7, M4);
                b(canvas, rectF3);
            }
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                olc olcVar = (olc) arrayList.get(i3);
                Bitmap bitmap = olcVar.a;
                if (bitmap != null) {
                    float f8 = (this.J * i2) + O;
                    float M5 = gl.M(6.0f);
                    float f9 = olcVar.b;
                    if (f9 != 1.0f) {
                        float f10 = f9 + 0.045714285f;
                        olcVar.b = f10;
                        if (f10 > 1.0f) {
                            olcVar.b = 1.0f;
                        } else {
                            invalidate();
                        }
                        int interpolation = (int) (q53.h.getInterpolation(olcVar.b) * 255.0f);
                        Paint paint = this.R;
                        paint.setAlpha(interpolation);
                        canvas.drawBitmap(bitmap, f8, M5, paint);
                    } else {
                        canvas.drawBitmap(bitmap, f8, M5, (Paint) null);
                    }
                }
                i2++;
            }
            float M6 = gl.M(46.0f);
            Paint paint2 = this.a0;
            canvas.drawRect(O, M3, M, M6, paint2);
            f4 = M;
            canvas.drawRect(M2, M3, f7, M4, paint2);
            f5 = M2;
            f6 = M3;
            canvas.restore();
        }
        boolean z2 = this.x;
        Paint paint3 = this.U;
        if (z2) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), nr7.d4, 31);
            float O2 = f4 - gl.O(f2);
            float O3 = gl.O(f2) + f5;
            RectF rectF4 = this.O;
            rectF4.set(O2, f6, O3, M4);
            paint3.setAlpha(nr7.d4);
            canvas2.drawRoundRect(rectF4, gl.O(f3), gl.O(f3), paint3);
            rectF4.set(f4, gl.O(f) + f6, f5, M4 - gl.O(f));
            canvas2.drawRect(rectF4, this.b0);
            canvas2.restore();
            float M7 = gl.M(f);
            float M8 = gl.M(f2);
            float O4 = f4 - ((gl.O(f2) - M7) / f);
            float f11 = (((M4 - f6) - M8) / f) + f6;
            float f12 = M8 + f11;
            rectF4.set(O4, f11, O4 - M7, f12);
            float O5 = gl.O(f3);
            float O6 = gl.O(f3);
            Paint paint4 = this.c0;
            canvas2.drawRoundRect(rectF4, O5, O6, paint4);
            float O7 = ((gl.O(f2) - M7) / f) + f5;
            rectF4.set(O7, f11, M7 + O7, f12);
            canvas2.drawRoundRect(rectF4, gl.O(f3), gl.O(f3), paint4);
        }
        float e = this.d0.e(false, 0.0f);
        if (e > 0.0f) {
            c(this.e, e, canvas2, paint3);
        }
        c(this.s, 1.0f - e, canvas2, paint3);
        if (this.x) {
            c(this.f, 1.0f, canvas2, this.V);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 29) {
            this.T.set(i, 0, i3, getMeasuredHeight());
            setSystemGestureExclusionRects(this.S);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        Bitmap bitmap;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.P != size) {
            int i3 = 0;
            while (true) {
                arrayList = this.G;
                if (i3 >= arrayList.size()) {
                    break;
                }
                olc olcVar = (olc) arrayList.get(i3);
                if (olcVar != null && (bitmap = olcVar.a) != null) {
                    bitmap.recycle();
                }
                i3++;
            }
            arrayList.clear();
            nlc nlcVar = this.H;
            if (nlcVar != null) {
                nlcVar.cancel(true);
                this.H = null;
            }
            invalidate();
            this.P = size;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x016d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        plc plcVar;
        if (motionEvent != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int measuredWidth = getMeasuredWidth() - gl.M(44.0f);
            float f = measuredWidth;
            int M = gl.M(22.0f) + ((int) (this.d * f));
            int M2 = gl.M(22.0f) + ((int) (this.s * f));
            int M3 = gl.M(22.0f) + ((int) (this.e * f));
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (this.E != null) {
                    int M4 = gl.M(16.0f);
                    int M5 = gl.M(8.0f);
                    if (M3 != M && M2 - M5 <= x && x <= M5 + M2 && y >= 0.0f && y <= getMeasuredHeight()) {
                        plc plcVar2 = this.F;
                        if (plcVar2 != null) {
                            ((hz0) plcVar2).b(2);
                        }
                        this.r = true;
                        this.w = (int) (x - M2);
                        invalidate();
                        return true;
                    }
                    if (M - M4 <= x && x <= Math.min(M + M4, M3) && y >= 0.0f && y <= getMeasuredHeight()) {
                        plc plcVar3 = this.F;
                        if (plcVar3 != null) {
                            ((hz0) plcVar3).b(0);
                        }
                        this.h = true;
                        this.w = (int) (x - M);
                        invalidate();
                        return true;
                    }
                    if (M3 - M4 <= x && x <= M4 + M3 && y >= 0.0f && y <= getMeasuredHeight()) {
                        plc plcVar4 = this.F;
                        if (plcVar4 != null) {
                            ((hz0) plcVar4).b(1);
                        }
                        this.n = true;
                        this.w = (int) (x - M3);
                        invalidate();
                        return true;
                    }
                    if (M <= x && x <= M3 && y >= 0.0f && y <= getMeasuredHeight()) {
                        plc plcVar5 = this.F;
                        if (plcVar5 != null) {
                            ((hz0) plcVar5).b(2);
                        }
                        this.r = true;
                        float M6 = (x - gl.M(16.0f)) / f;
                        this.s = M6;
                        plc plcVar6 = this.F;
                        if (plcVar6 != null) {
                            hz0 hz0Var = (hz0) plcVar6;
                            PhotoViewer photoViewer = (PhotoViewer) hz0Var.d;
                            if (photoViewer.G2 != null) {
                                if (photoViewer.d2 == 1) {
                                    hz0Var.g(0);
                                }
                                hz0Var.f(M6);
                            }
                        }
                        this.w = 0.0f;
                        invalidate();
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (this.h) {
                    plc plcVar7 = this.F;
                    if (plcVar7 != null) {
                        ((hz0) plcVar7).c(0);
                    }
                    this.h = false;
                    return true;
                }
                if (this.n) {
                    plc plcVar8 = this.F;
                    if (plcVar8 != null) {
                        ((hz0) plcVar8).c(1);
                    }
                    this.n = false;
                    return true;
                }
                if (this.r) {
                    plc plcVar9 = this.F;
                    if (plcVar9 != null) {
                        ((hz0) plcVar9).c(2);
                    }
                    this.r = false;
                }
            } else if (motionEvent.getAction() == 2) {
                if (this.r) {
                    float M7 = (((int) (x - this.w)) - gl.M(16.0f)) / f;
                    this.s = M7;
                    float f2 = this.d;
                    if (M7 >= f2) {
                        f2 = this.e;
                        if (M7 > f2) {
                            this.s = f2;
                        }
                        plcVar = this.F;
                        if (plcVar != null) {
                            hz0 hz0Var2 = (hz0) plcVar;
                            PhotoViewer photoViewer2 = (PhotoViewer) hz0Var2.d;
                            if (photoViewer2.G2 != null) {
                                if (photoViewer2.d2 == 1) {
                                    hz0Var2.g(0);
                                }
                                hz0Var2.f(M7);
                            }
                        }
                        invalidate();
                        return true;
                    }
                    this.s = f2;
                    M7 = f2;
                    plcVar = this.F;
                    if (plcVar != null) {
                    }
                    invalidate();
                    return true;
                }
                if (this.h) {
                    int i = (int) (x - this.w);
                    if (i < gl.M(16.0f)) {
                        M3 = gl.M(16.0f);
                    } else if (i <= M3) {
                        M3 = i;
                    }
                    float M8 = (M3 - gl.M(16.0f)) / f;
                    this.d = M8;
                    float f3 = this.e;
                    float f4 = f3 - M8;
                    float f5 = this.M;
                    if (f4 > f5) {
                        f3 = M8 + f5;
                        this.e = f3;
                    } else {
                        float f6 = this.N;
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
                    plc plcVar10 = this.F;
                    if (plcVar10 != null) {
                        hz0 hz0Var3 = (hz0) plcVar10;
                        PhotoViewer photoViewer3 = (PhotoViewer) hz0Var3.d;
                        okc okcVar = photoViewer3.G2;
                        if (okcVar != null) {
                            if (okcVar.c0()) {
                                photoViewer3.H2 = false;
                                photoViewer3.G2.f0();
                                photoViewer3.f0.invalidate();
                            }
                            hz0Var3.g(1);
                            hz0Var3.f(M8);
                            photoViewer3.q3.h(false, 0.0f);
                            photoViewer3.Y7.setProgress(M8);
                            photoViewer3.P2();
                        }
                    }
                    invalidate();
                    return true;
                }
                if (this.n) {
                    int i2 = (int) (x - this.w);
                    if (i2 >= M) {
                        M = i2 > gl.M(16.0f) + measuredWidth ? gl.M(16.0f) + measuredWidth : i2;
                    }
                    float M9 = (M - gl.M(16.0f)) / f;
                    this.e = M9;
                    float f8 = this.d;
                    float f9 = M9 - f8;
                    float f10 = this.M;
                    if (f9 > f10) {
                        f8 = M9 - f10;
                        this.d = f8;
                    } else {
                        float f11 = this.N;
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
                    plc plcVar11 = this.F;
                    if (plcVar11 != null) {
                        ((hz0) plcVar11).e(M9);
                    }
                    invalidate();
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public void setDelegate(plc plcVar) {
        this.F = plcVar;
    }

    public void setMaxProgressDiff(float f) {
        this.M = f;
        float f2 = this.e;
        float f3 = this.d;
        if (f2 - f3 > f) {
            this.e = f3 + f;
            invalidate();
        }
    }

    public void setMinProgressDiff(float f) {
        this.N = f;
    }

    public void setMode(int i) {
        if (this.Q == i) {
            return;
        }
        this.Q = i;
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
            this.d0.e(true, 1.0f);
        }
        this.s = f;
        invalidate();
    }

    public void setRightProgress(float f) {
        this.e = f;
        plc plcVar = this.F;
        if (plcVar != null) {
            ((hz0) plcVar).b(1);
        }
        plc plcVar2 = this.F;
        if (plcVar2 != null) {
            ((hz0) plcVar2).e(this.e);
        }
        plc plcVar3 = this.F;
        if (plcVar3 != null) {
            ((hz0) plcVar3).c(1);
        }
        invalidate();
    }
}
