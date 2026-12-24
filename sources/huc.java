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
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class huc extends View {
    public static final Object s0 = new Object();
    public float E;
    public boolean F;
    public boolean G;
    public String H;
    public long I;
    public a5c J;
    public final Paint K;
    public final b5c L;
    public final qac M;
    public final hsc N;
    public boolean O;
    public ParcelFileDescriptor P;
    public MediaMetadataRetriever Q;
    public guc R;
    public final ArrayList S;
    public euc T;
    public long U;
    public int V;
    public int W;
    public long a;
    public int a0;
    public int b;
    public float b0;
    public int c;
    public float c0;
    public float d;
    public final RectF d0;
    public float e;
    public int e0;
    public float f;
    public int f0;
    public final Paint g0;
    public boolean h;
    public final ArrayList h0;
    public final Rect i0;
    public final Paint j0;
    public final Paint k0;
    public final Paint l0;
    public final Paint m0;
    public boolean n;
    public final Paint n0;
    public final Paint o0;
    public final gn p0;
    private Path q0;
    public boolean r;
    public boolean r0;
    public float s;
    public float w;
    public float x;
    public float y;

    public huc(Context context) {
        super(context);
        this.e = 1.0f;
        this.s = 0.5f;
        this.K = new Paint(3);
        this.L = new b5c(this, new ztb(this, (byte) 20));
        this.M = new qac(this);
        this.N = new hsc(this, (byte) 8);
        this.S = new ArrayList();
        this.b0 = 1.0f;
        this.c0 = 0.0f;
        this.d0 = new RectF();
        this.f0 = 0;
        this.g0 = new Paint(3);
        ArrayList arrayList = new ArrayList();
        this.h0 = arrayList;
        Rect rect = new Rect();
        this.i0 = rect;
        Paint paint = new Paint(1);
        this.j0 = paint;
        Paint paint2 = new Paint(1);
        this.k0 = paint2;
        Paint paint3 = new Paint(1);
        this.l0 = paint3;
        Paint paint4 = new Paint(1);
        this.m0 = paint4;
        Paint paint5 = new Paint(1);
        this.n0 = paint5;
        Paint paint6 = new Paint(1);
        this.o0 = paint6;
        this.p0 = new gn(0.0f, this, 0L, 200L, a73.j);
        this.q0 = new Path();
        paint.setColor(-1);
        paint2.setColor(-256);
        paint3.setColor(637534208);
        paint4.setColor(1291845632);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint6.setColor(-16777216);
        arrayList.add(rect);
    }

    private a5c getDetailFrames() {
        String str;
        int i;
        int i2;
        a5c a5cVar = this.J;
        if (a5cVar != null || (str = this.H) == null || (i = this.V) <= 0 || (i2 = this.W) <= 0) {
            return a5cVar;
        }
        a5c a5cVar2 = new a5c(this, str, this.I, i, i2, false);
        this.J = a5cVar2;
        return a5cVar2;
    }

    public static float j() {
        return bm.O(12.0f) + bm.M(10.0f);
    }

    public final void a() {
        ArrayList arrayList;
        Bitmap bitmap;
        bm.r(this.N);
        b5c b5cVar = this.L;
        int i = 0;
        b5cVar.d = false;
        if (b5cVar.j) {
            b5cVar.j = false;
            b5cVar.a.removeCallbacks(b5cVar.r);
        }
        b5cVar.c.f(true, 0.0f);
        this.M.b();
        a5c a5cVar = this.J;
        if (a5cVar != null) {
            a5cVar.g();
            this.J = null;
        }
        synchronized (s0) {
            try {
                ParcelFileDescriptor parcelFileDescriptor = this.P;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                    this.P = null;
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = this.Q;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                    this.Q = null;
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        while (true) {
            int size = this.S.size();
            arrayList = this.S;
            if (i >= size) {
                break;
            }
            fuc fucVar = (fuc) arrayList.get(i);
            if (fucVar != null && (bitmap = fucVar.a) != null) {
                bitmap.recycle();
            }
            i++;
        }
        arrayList.clear();
        euc eucVar = this.T;
        if (eucVar != null) {
            eucVar.cancel(true);
            this.T = null;
        }
    }

    public final boolean b(float f) {
        float f2 = f - this.w;
        b5c b5cVar = this.L;
        if (b5cVar.d) {
            float j = j();
            f2 = Utilities.i(f2, k() + j, j);
        }
        float k = k();
        float j2 = k <= 0.0f ? 0.0f : (((f2 - j()) / k) - (b5cVar.f * b5cVar.c.c)) / b5cVar.a();
        if (this.r) {
            float i = Utilities.i(j2, this.e, this.d);
            this.s = i;
            this.F = i != j2;
            guc gucVar = this.R;
            if (gucVar != null) {
                ((a01) gucVar).e(i);
            }
            invalidate();
            return true;
        }
        if (!this.h) {
            if (!this.n) {
                return false;
            }
            float i2 = Utilities.i(j2, 1.0f, this.d);
            this.e = i2;
            float f3 = i2 - this.d;
            float f4 = this.b0;
            if (f3 > f4) {
                this.d = i2 - f4;
            } else if (f3 < g()) {
                float g = g() + this.d;
                this.e = g;
                if (g > 1.0f) {
                    this.e = 1.0f;
                }
            }
            float f5 = this.e;
            this.F = f5 != j2;
            float f6 = this.d;
            float f7 = this.s;
            if (f6 > f7) {
                this.s = f6;
            } else if (f5 < f7) {
                this.s = f5;
            }
            guc gucVar2 = this.R;
            if (gucVar2 != null) {
                ((a01) gucVar2).f(f5);
            }
            invalidate();
            return true;
        }
        float i3 = Utilities.i(j2, this.e, 0.0f);
        this.d = i3;
        float f8 = this.e - i3;
        float f9 = this.b0;
        if (f8 > f9) {
            this.e = i3 + f9;
        } else if (f8 < g()) {
            float g2 = this.e - g();
            this.d = g2;
            if (g2 < 0.0f) {
                this.d = 0.0f;
            }
        }
        float f10 = this.d;
        this.F = f10 != j2;
        float f11 = this.s;
        if (f10 > f11) {
            this.s = f10;
        } else {
            float f12 = this.e;
            if (f12 < f11) {
                this.s = f12;
            }
        }
        guc gucVar3 = this.R;
        if (gucVar3 != null) {
            a01 a01Var = (a01) gucVar3;
            PhotoViewer photoViewer = (PhotoViewer) a01Var.d;
            ctc ctcVar = photoViewer.G2;
            if (ctcVar != null) {
                if (ctcVar.c0()) {
                    photoViewer.H2 = false;
                    photoViewer.G2.f0();
                    photoViewer.f0.invalidate();
                }
                a01Var.h(1);
                a01Var.g(f10);
                photoViewer.q3.h(false, 0.0f);
                photoViewer.Z7.setProgress(f10);
                photoViewer.Q2();
            }
        }
        invalidate();
        return true;
    }

    public abstract void c(Canvas canvas, RectF rectF);

    public final void d(float f, float f2, Canvas canvas, Paint paint) {
        float M = bm.M(2.0f);
        float M2 = bm.M(46.0f) + M;
        float f3 = (1.0f - f2) * ((M2 - M) / 2.0f);
        float f4 = M + f3;
        float f5 = M2 - f3;
        Paint paint2 = this.l0;
        paint2.setAlpha((int) (38.0f * f2));
        paint.setAlpha((int) (f2 * 255.0f));
        float h = h(f);
        float O = h - bm.O(1.5f);
        float O2 = bm.O(1.5f) + h;
        RectF rectF = this.d0;
        rectF.set(O, f4, O2, f5);
        rectF.inset(-bm.O(0.66f), -bm.O(0.66f));
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint2);
        rectF.set(h - bm.O(1.5f), f4, bm.O(1.5f) + h, f5);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
    }

    public final long e() {
        return (long) ((this.h ? this.d : this.n ? this.e : this.s) * this.a);
    }

    public final void f() {
        if (this.F) {
            boolean z = this.h;
            b5c b5cVar = this.L;
            if (z) {
                b5cVar.b(this.d);
            } else if (this.n) {
                b5cVar.b(this.e);
            } else if (this.r) {
                b5cVar.b(this.s);
            }
        }
    }

    public final float g() {
        long j = this.a;
        float f = this.c0;
        if (j > 0) {
            f = Math.max(f, 1000.0f / j);
        }
        return Math.min(f, 1.0f);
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

    public final float h(float f) {
        float j = j();
        float k = k();
        b5c b5cVar = this.L;
        return xr1.j(b5cVar.f, b5cVar.c.c, b5cVar.a() * f, k, j);
    }

    public final void i(int i) {
        int i2;
        if (this.Q == null) {
            return;
        }
        if (i == 0) {
            this.W = bm.M(38.0f);
            this.a0 = Math.max(1, (int) Math.ceil((getMeasuredWidth() - bm.M(32.0f)) / (this.W * Utilities.i((this.b == 0 || (i2 = this.c) == 0) ? 1.0f : r1 / i2, 1.3333334f, 0.5625f))));
            this.V = (int) Math.ceil((getMeasuredWidth() - bm.M(32.0f)) / this.a0);
            this.U = this.a / this.a0;
        }
        euc eucVar = new euc(this);
        this.T = eucVar;
        eucVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Integer.valueOf(i), null, null);
    }

    public final float k() {
        return getMeasuredWidth() - (j() * 2.0f);
    }

    public final int l(float f) {
        float h = h(this.d);
        float h2 = h(this.e);
        float M = bm.M(16.0f);
        boolean z = h - M <= f && f <= Math.min(h + M, h2);
        boolean z2 = h2 - M <= f && f <= M + h2;
        return z ? (!z2 || Math.abs(f - h) <= Math.abs(f - h2)) ? 0 : 1 : z2 ? 1 : -1;
    }

    public final void m() {
        float f;
        float h;
        b5c b5cVar = this.L;
        boolean z = b5cVar.d;
        qac qacVar = this.M;
        if (!z && !this.G) {
            qacVar.b();
            return;
        }
        if (this.h) {
            f = this.d;
            h = h(f) - bm.O(5.0f);
        } else if (this.n) {
            f = this.e;
            h = h(f) + bm.O(5.0f);
        } else if (!this.r) {
            qacVar.b();
            return;
        } else {
            f = this.s;
            h = h(f);
        }
        this.M.i(h, bm.M(2.0f), (long) (f * this.a), (!b5cVar.d || this.r) ? -1L : (long) ((this.e - this.d) * this.a));
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x027e A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        a5c a5cVar;
        float f4;
        float f5;
        float f6;
        float f7;
        ArrayList arrayList;
        float f8;
        Paint paint;
        float f9;
        float f10;
        Canvas canvas2;
        b5c b5cVar = this.L;
        gn gnVar = b5cVar.c;
        gn gnVar2 = b5cVar.c;
        gnVar.e(b5cVar.d);
        float O = bm.O(12.0f);
        float measuredWidth = getMeasuredWidth() - (O * 2.0f);
        float h = h(this.d);
        float h2 = h(this.e);
        float M = bm.M(6.0f);
        float M2 = bm.M(38.0f) + M;
        ArrayList arrayList2 = this.S;
        if (arrayList2.isEmpty() && this.T == null) {
            RectF rectF = bm.P;
            rectF.set(O, M, measuredWidth + O, M2);
            canvas.save();
            this.q0.rewind();
            this.q0.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.q0);
            c(canvas, rectF);
            canvas.restore();
            i(0);
            f5 = h;
            f = 6.0f;
            f2 = 0.0f;
            f6 = h2;
        } else {
            float f11 = 1.0f - gnVar2.c;
            float f12 = O * f11;
            f = 6.0f;
            float measuredWidth2 = getMeasuredWidth() - f12;
            float O2 = f11 * bm.O(6.0f);
            canvas.save();
            f2 = 0.0f;
            this.q0.rewind();
            RectF rectF2 = bm.P;
            rectF2.set(f12, M, measuredWidth2, M2);
            float f13 = 1.0f;
            this.q0.addRoundRect(rectF2, O2, O2, Path.Direction.CW);
            canvas.clipPath(this.q0);
            boolean z = arrayList2.size() < this.a0;
            this.r0 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    if (i >= arrayList2.size()) {
                        break;
                    }
                    if (((fuc) arrayList2.get(i)).a == null) {
                        this.r0 = true;
                        break;
                    }
                    i++;
                }
            }
            if (this.r0) {
                RectF rectF3 = bm.P;
                rectF3.set(f12, M, bm.M(4.0f) + measuredWidth2, M2);
                c(canvas, rectF3);
            }
            float a = b5cVar.a();
            float f14 = this.V * a;
            float j = j();
            float k = k();
            if (a > 1.0f) {
                f3 = O;
                a5cVar = getDetailFrames();
            } else {
                f3 = O;
                a5cVar = null;
            }
            int i2 = (int) b5cVar.e;
            if (a5cVar != null) {
                float f15 = this.U / i2;
                f4 = f14;
                if (a5cVar.l != 0 || a5cVar.m != f15) {
                    a5cVar.a();
                    a5cVar.l = 0L;
                    a5cVar.m = f15;
                }
            } else {
                f4 = f14;
            }
            int i3 = -1;
            float f16 = Float.MAX_VALUE;
            int i4 = 0;
            int i5 = 0;
            while (i4 < arrayList2.size()) {
                fuc fucVar = (fuc) arrayList2.get(i4);
                float f17 = f16;
                Bitmap bitmap = fucVar.a;
                int i6 = i4;
                if (bitmap == null) {
                    f7 = measuredWidth2;
                    arrayList = arrayList2;
                } else {
                    f7 = measuredWidth2;
                    arrayList = arrayList2;
                    float j2 = xr1.j(b5cVar.f, gnVar2.c, (((f3 + (this.V * i6)) - j) / k) * b5cVar.a(), k, j);
                    if (j2 < f7) {
                        float f18 = j2 + f4;
                        if (f18 > f12) {
                            float M3 = bm.M(6.0f);
                            f8 = f12;
                            float f19 = fucVar.b;
                            if (f19 != f13) {
                                float f20 = f19 + 0.045714285f;
                                fucVar.b = f20;
                                if (f20 > f13) {
                                    fucVar.b = f13;
                                } else {
                                    invalidate();
                                }
                                int interpolation = (int) (a73.h.getInterpolation(fucVar.b) * 255.0f);
                                paint = this.g0;
                                paint.setAlpha(interpolation);
                            } else {
                                paint = null;
                            }
                            if (a <= 1.0f) {
                                canvas.drawBitmap(bitmap, j2, M3, paint);
                                f9 = k;
                                f10 = j;
                                f16 = f17;
                                i4 = i6 + 1;
                                measuredWidth2 = f7;
                                arrayList2 = arrayList;
                                f12 = f8;
                                j = f10;
                                k = f9;
                                f13 = 1.0f;
                            } else {
                                f9 = k;
                                f10 = j;
                                float max = Math.max(j2, (((float) Math.floor((f8 - j2) / this.V)) * this.V) + j2);
                                while (max < f18 && max < f7) {
                                    boolean z2 = ((float) this.V) + max > f18;
                                    if (z2) {
                                        canvas.save();
                                        canvas.clipRect(max, M, f18, M2);
                                    }
                                    int i7 = i3;
                                    float f21 = j2;
                                    i3 = Math.min(i2 - 1, (int) ((Math.round((max - j2) / this.V) * i2) / a)) + (i6 * i2);
                                    i5++;
                                    float d = a5cVar == null ? 0.0f : a5cVar.d(i3);
                                    if (d < 1.0f) {
                                        canvas.drawBitmap(bitmap, max, M3, paint);
                                    }
                                    if (d > 0.0f) {
                                        Paint paint2 = this.K;
                                        paint2.setAlpha((int) (d * 255.0f));
                                        z4c z4cVar = (z4c) a5cVar.g.get(i3);
                                        canvas.drawBitmap(z4cVar == null ? null : z4cVar.a, max, M3, paint2);
                                    } else if (a5cVar != null && b5cVar.d && a5cVar.h(i3)) {
                                        float abs = Math.abs(((this.V / 2.0f) + max) - this.y);
                                        if (abs < f17) {
                                            f17 = abs;
                                            if (!z2) {
                                                canvas.restore();
                                            }
                                            max += this.V;
                                            j2 = f21;
                                        }
                                    }
                                    i3 = i7;
                                    if (!z2) {
                                    }
                                    max += this.V;
                                    j2 = f21;
                                }
                                i3 = i3;
                                f16 = f17;
                                i4 = i6 + 1;
                                measuredWidth2 = f7;
                                arrayList2 = arrayList;
                                f12 = f8;
                                j = f10;
                                k = f9;
                                f13 = 1.0f;
                            }
                        }
                    }
                }
                f8 = f12;
                f9 = k;
                f10 = j;
                f16 = f17;
                i4 = i6 + 1;
                measuredWidth2 = f7;
                arrayList2 = arrayList;
                f12 = f8;
                j = f10;
                k = f9;
                f13 = 1.0f;
            }
            float f22 = measuredWidth2;
            float f23 = f12;
            if (a5cVar != null) {
                a5cVar.i = Math.max(a5cVar.i, (i5 / 2) + i5);
                if (i3 >= 0) {
                    a5cVar.f(i3);
                    float M4 = bm.M(46.0f);
                    Paint paint3 = this.m0;
                    canvas.drawRect(f23, M, h, M4, paint3);
                    f5 = h;
                    canvas.drawRect(h2, M, f22, M2, paint3);
                    f6 = h2;
                    canvas.restore();
                }
            }
            a5c a5cVar2 = this.J;
            if (a5cVar2 != null && gnVar2.c <= 0.0f) {
                a5cVar2.g();
            }
            float M42 = bm.M(46.0f);
            Paint paint32 = this.m0;
            canvas.drawRect(f23, M, h, M42, paint32);
            f5 = h;
            canvas.drawRect(h2, M, f22, M2, paint32);
            f6 = h2;
            canvas.restore();
        }
        boolean z3 = this.O;
        Paint paint4 = this.j0;
        if (z3) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), xw7.d4, 31);
            float O3 = f5 - bm.O(10.0f);
            float O4 = bm.O(10.0f) + f6;
            RectF rectF4 = this.d0;
            rectF4.set(O3, M, O4, M2);
            paint4.setAlpha(xw7.d4);
            canvas2.drawRoundRect(rectF4, bm.O(f), bm.O(f), paint4);
            rectF4.set(f5, bm.O(2.0f) + M, f6, M2 - bm.O(2.0f));
            canvas2.drawRect(rectF4, this.n0);
            canvas2.restore();
            float M5 = bm.M(2.0f);
            float M6 = bm.M(10.0f);
            float O5 = f5 - ((bm.O(10.0f) - M5) / 2.0f);
            float f24 = (((M2 - M) - M6) / 2.0f) + M;
            float f25 = M6 + f24;
            rectF4.set(O5, f24, O5 - M5, f25);
            float O6 = bm.O(f);
            float O7 = bm.O(f);
            Paint paint5 = this.o0;
            canvas2.drawRoundRect(rectF4, O6, O7, paint5);
            float O8 = ((bm.O(10.0f) - M5) / 2.0f) + f6;
            rectF4.set(O8, f24, M5 + O8, f25);
            canvas2.drawRoundRect(rectF4, bm.O(f), bm.O(f), paint5);
        }
        float f26 = f2;
        float f27 = this.p0.f(false, f26);
        if (f27 > f26) {
            d(this.e, f27, canvas2, paint4);
        }
        d(this.s, 1.0f - f27, canvas2, paint4);
        if (this.O) {
            d(this.f, 1.0f, canvas2, this.k0);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 29) {
            this.i0.set(i, 0, i3, getMeasuredHeight());
            setSystemGestureExclusionRects(this.h0);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        Bitmap bitmap;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.e0 != size) {
            a5c a5cVar = this.J;
            if (a5cVar != null) {
                a5cVar.g();
                this.J = null;
            }
            int i3 = 0;
            while (true) {
                arrayList = this.S;
                if (i3 >= arrayList.size()) {
                    break;
                }
                fuc fucVar = (fuc) arrayList.get(i3);
                if (fucVar != null && (bitmap = fucVar.a) != null) {
                    bitmap.recycle();
                }
                i3++;
            }
            arrayList.clear();
            euc eucVar = this.T;
            if (eucVar != null) {
                eucVar.cancel(true);
                this.T = null;
            }
            invalidate();
            this.e0 = size;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            hsc hscVar = this.N;
            qac qacVar = this.M;
            b5c b5cVar = this.L;
            if (action == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (this.Q != null) {
                    b5cVar.d = false;
                    if (b5cVar.j) {
                        b5cVar.j = false;
                        b5cVar.a.removeCallbacks(b5cVar.r);
                    }
                    b5cVar.c.f(true, 0.0f);
                    float h = h(this.d);
                    float h2 = h(this.s);
                    float h3 = h(this.e);
                    int M = bm.M(16.0f);
                    int M2 = bm.M(8.0f);
                    boolean z = y >= 0.0f && y <= ((float) getMeasuredHeight());
                    if (h3 != h) {
                        float f = M2;
                        if (h2 - f <= x && x <= f + h2 && z) {
                            guc gucVar = this.R;
                            if (gucVar != null) {
                                ((a01) gucVar).b(2);
                            }
                            this.r = true;
                            this.w = x - h2;
                            this.y = x;
                            this.x = x;
                            this.E = this.s;
                            qacVar.c();
                            this.G = false;
                            bm.r(hscVar);
                            if (this.r || l(x) != -1) {
                                bm.h3(hscVar, ViewConfiguration.getLongPressTimeout());
                            }
                            invalidate();
                            return true;
                        }
                    }
                    float f2 = M;
                    if (h - f2 <= x && x <= Math.min(h + f2, h3) && z) {
                        guc gucVar2 = this.R;
                        if (gucVar2 != null) {
                            ((a01) gucVar2).b(0);
                        }
                        this.h = true;
                        this.w = x - h;
                    } else if (h3 - f2 <= x && x <= f2 + h3 && z) {
                        guc gucVar3 = this.R;
                        if (gucVar3 != null) {
                            ((a01) gucVar3).b(1);
                        }
                        this.n = true;
                        this.w = x - h3;
                    } else if (h <= x && x <= h3 && z) {
                        guc gucVar4 = this.R;
                        if (gucVar4 != null) {
                            ((a01) gucVar4).b(2);
                        }
                        this.r = true;
                        float k = k();
                        float j = k <= 0.0f ? 0.0f : (((x - j()) / k) - (b5cVar.f * b5cVar.c.c)) / b5cVar.a();
                        this.s = j;
                        guc gucVar5 = this.R;
                        if (gucVar5 != null) {
                            ((a01) gucVar5).e(j);
                        }
                        this.w = 0.0f;
                    }
                    this.y = x;
                    this.x = x;
                    this.E = this.s;
                    qacVar.c();
                    this.G = false;
                    bm.r(hscVar);
                    if (this.r) {
                    }
                    bm.h3(hscVar, ViewConfiguration.getLongPressTimeout());
                    invalidate();
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                bm.r(hscVar);
                if (!b5cVar.d && this.G && ((this.h || this.n) && !pk7.e1().getBoolean("timelinePrecisionTipShown", false))) {
                    b5c.c();
                    qacVar.j(h(this.h ? this.d : this.e), bm.M(2.0f), wi6.M0(2131743613, null));
                }
                View view = b5cVar.a;
                if (b5cVar.d) {
                    b5cVar.d = false;
                    if (b5cVar.j) {
                        b5cVar.j = false;
                        view.removeCallbacks(b5cVar.r);
                    }
                    view.invalidate();
                }
                qacVar.b();
                this.G = false;
                if (this.h) {
                    guc gucVar6 = this.R;
                    if (gucVar6 != null) {
                        ((a01) gucVar6).c(0);
                    }
                    this.h = false;
                    return true;
                }
                if (this.n) {
                    guc gucVar7 = this.R;
                    if (gucVar7 != null) {
                        ((a01) gucVar7).c(1);
                    }
                    this.n = false;
                    return true;
                }
                if (this.r) {
                    guc gucVar8 = this.R;
                    if (gucVar8 != null) {
                        ((a01) gucVar8).c(2);
                    }
                    this.r = false;
                }
            } else if (motionEvent.getAction() == 2) {
                boolean z2 = x != this.y;
                this.y = x;
                if (!b5cVar.d && Math.abs(x - this.x) > bm.e) {
                    bm.r(hscVar);
                    this.G = true;
                }
                if (b5cVar.d) {
                    b5cVar.f(x, j(), k());
                }
                if (b(x)) {
                    f();
                    b5cVar.d(e(), z2);
                    m();
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public void setDelegate(guc gucVar) {
        this.R = gucVar;
    }

    public void setMaxProgressDiff(float f) {
        this.b0 = f;
        float f2 = this.e;
        float f3 = this.d;
        if (f2 - f3 > f) {
            this.e = f3 + f;
            invalidate();
        }
    }

    public void setMinProgressDiff(float f) {
        this.c0 = f;
    }

    public void setMode(int i) {
        if (this.f0 == i) {
            return;
        }
        this.f0 = i;
        invalidate();
    }

    public void setProgress(float f) {
        if (this.O && (f <= 0.0f || f >= 1.0f)) {
            f = this.f;
        }
        long j = this.a;
        float f2 = j != 0 ? 240.0f / j : 0.0f;
        float f3 = this.s;
        if (f < f3 && f <= this.d + f2 && f3 + f2 >= this.e) {
            this.p0.f(true, 1.0f);
        }
        this.s = f;
        invalidate();
    }

    public void setRightProgress(float f) {
        this.e = f;
        guc gucVar = this.R;
        if (gucVar != null) {
            ((a01) gucVar).b(1);
        }
        guc gucVar2 = this.R;
        if (gucVar2 != null) {
            ((a01) gucVar2).f(this.e);
        }
        guc gucVar3 = this.R;
        if (gucVar3 != null) {
            ((a01) gucVar3).c(1);
        }
        invalidate();
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.M.h(viewGroup);
    }
}
