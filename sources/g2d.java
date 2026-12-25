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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class g2d extends View {
    public static final Object v0 = new Object();
    public float H;
    public boolean I;
    public boolean J;
    public String K;
    public long L;
    public nbc M;
    public final Paint N;
    public final obc O;
    public final ehc P;
    public final ulc Q;
    public boolean R;
    public ParcelFileDescriptor S;
    public MediaMetadataRetriever T;
    public f2d U;
    public final ArrayList V;
    public d2d W;
    public long a;
    public long a0;
    public int b;
    public int b0;
    public int c;
    public int c0;
    public float d;
    public int d0;
    public float e;
    public float e0;
    public float f;
    public float f0;
    public final RectF g0;
    public boolean h;
    public int h0;
    public int i0;
    public final Paint j0;
    public final ArrayList k0;
    public final Rect l0;
    public final Paint m0;
    public boolean n;
    public final Paint n0;
    public final Paint o0;
    public final Paint p0;
    public final Paint q0;
    public boolean r;
    public final Paint r0;
    public float s;
    public final io s0;
    private Path t0;
    public boolean u0;
    public float w;
    public float x;
    public float y;

    public g2d(Context context) {
        super(context);
        this.e = 1.0f;
        this.s = 0.5f;
        this.N = new Paint(3);
        this.O = new obc(this, new p0c((Object) this, (byte) 24));
        this.P = new ehc(this);
        this.Q = new ulc(this, (byte) 25);
        this.V = new ArrayList();
        this.e0 = 1.0f;
        this.f0 = 0.0f;
        this.g0 = new RectF();
        this.i0 = 0;
        this.j0 = new Paint(3);
        ArrayList arrayList = new ArrayList();
        this.k0 = arrayList;
        Rect rect = new Rect();
        this.l0 = rect;
        Paint paint = new Paint(1);
        this.m0 = paint;
        Paint paint2 = new Paint(1);
        this.n0 = paint2;
        Paint paint3 = new Paint(1);
        this.o0 = paint3;
        Paint paint4 = new Paint(1);
        this.p0 = paint4;
        Paint paint5 = new Paint(1);
        this.q0 = paint5;
        Paint paint6 = new Paint(1);
        this.r0 = paint6;
        this.s0 = new io(0.0f, this, 0L, 200L, k93.j);
        this.t0 = new Path();
        paint.setColor(-1);
        paint2.setColor(-256);
        paint3.setColor(637534208);
        paint4.setColor(1291845632);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint6.setColor(-16777216);
        arrayList.add(rect);
    }

    private nbc getDetailFrames() {
        String str;
        int i;
        int i2;
        nbc nbcVar = this.M;
        if (nbcVar != null || (str = this.K) == null || (i = this.b0) <= 0 || (i2 = this.c0) <= 0) {
            return nbcVar;
        }
        nbc nbcVar2 = new nbc(this, str, this.L, i, i2, false);
        this.M = nbcVar2;
        return nbcVar2;
    }

    public static float j() {
        return cn.O(12.0f) + cn.M(10.0f);
    }

    public final void a() {
        ArrayList arrayList;
        Bitmap bitmap;
        cn.r(this.Q);
        obc obcVar = this.O;
        int i = 0;
        obcVar.d = false;
        if (obcVar.j) {
            obcVar.j = false;
            obcVar.a.removeCallbacks(obcVar.r);
        }
        obcVar.c.f(true, 0.0f);
        this.P.b();
        nbc nbcVar = this.M;
        if (nbcVar != null) {
            nbcVar.g();
            this.M = null;
        }
        synchronized (v0) {
            try {
                ParcelFileDescriptor parcelFileDescriptor = this.S;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                    this.S = null;
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = this.T;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                    this.T = null;
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
        while (true) {
            int size = this.V.size();
            arrayList = this.V;
            if (i >= size) {
                break;
            }
            e2d e2dVar = (e2d) arrayList.get(i);
            if (e2dVar != null && (bitmap = e2dVar.a) != null) {
                bitmap.recycle();
            }
            i++;
        }
        arrayList.clear();
        d2d d2dVar = this.W;
        if (d2dVar != null) {
            d2dVar.cancel(true);
            this.W = null;
        }
    }

    public final boolean b(float f) {
        float f2 = f - this.w;
        obc obcVar = this.O;
        if (obcVar.d) {
            float j = j();
            f2 = Utilities.i(f2, k() + j, j);
        }
        float k = k();
        float j2 = k <= 0.0f ? 0.0f : (((f2 - j()) / k) - (obcVar.f * obcVar.c.c)) / obcVar.a();
        if (this.r) {
            float i = Utilities.i(j2, this.e, this.d);
            this.s = i;
            this.I = i != j2;
            f2d f2dVar = this.U;
            if (f2dVar != null) {
                ((r11) f2dVar).e(i);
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
            float f4 = this.e0;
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
            this.I = f5 != j2;
            float f6 = this.d;
            float f7 = this.s;
            if (f6 > f7) {
                this.s = f6;
            } else if (f5 < f7) {
                this.s = f5;
            }
            f2d f2dVar2 = this.U;
            if (f2dVar2 != null) {
                ((r11) f2dVar2).f(f5);
            }
            invalidate();
            return true;
        }
        float i3 = Utilities.i(j2, this.e, 0.0f);
        this.d = i3;
        float f8 = this.e - i3;
        float f9 = this.e0;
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
        this.I = f10 != j2;
        float f11 = this.s;
        if (f10 > f11) {
            this.s = f10;
        } else {
            float f12 = this.e;
            if (f12 < f11) {
                this.s = f12;
            }
        }
        f2d f2dVar3 = this.U;
        if (f2dVar3 != null) {
            r11 r11Var = (r11) f2dVar3;
            PhotoViewer photoViewer = (PhotoViewer) r11Var.d;
            a1d a1dVar = photoViewer.J2;
            if (a1dVar != null) {
                if (a1dVar.c0()) {
                    photoViewer.K2 = false;
                    photoViewer.J2.f0();
                    photoViewer.i0.invalidate();
                }
                r11Var.i(1);
                r11Var.g(f10);
                photoViewer.t3.h(false, 0.0f);
                photoViewer.c8.setProgress(f10);
                photoViewer.Q2();
            }
        }
        invalidate();
        return true;
    }

    public abstract void c(Canvas canvas, RectF rectF);

    public final void d(float f, float f2, Canvas canvas, Paint paint) {
        float M = cn.M(2.0f);
        float M2 = cn.M(46.0f) + M;
        float f3 = (1.0f - f2) * ((M2 - M) / 2.0f);
        float f4 = M + f3;
        float f5 = M2 - f3;
        Paint paint2 = this.o0;
        paint2.setAlpha((int) (38.0f * f2));
        paint.setAlpha((int) (f2 * 255.0f));
        float h = h(f);
        float O = h - cn.O(1.5f);
        float O2 = cn.O(1.5f) + h;
        RectF rectF = this.g0;
        rectF.set(O, f4, O2, f5);
        rectF.inset(-cn.O(0.66f), -cn.O(0.66f));
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint2);
        rectF.set(h - cn.O(1.5f), f4, cn.O(1.5f) + h, f5);
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
    }

    public final long e() {
        return (long) ((this.h ? this.d : this.n ? this.e : this.s) * this.a);
    }

    public final void f() {
        if (this.I) {
            boolean z = this.h;
            obc obcVar = this.O;
            if (z) {
                obcVar.b(this.d);
            } else if (this.n) {
                obcVar.b(this.e);
            } else if (this.r) {
                obcVar.b(this.s);
            }
        }
    }

    public final float g() {
        long j = this.a;
        float f = this.f0;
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
        obc obcVar = this.O;
        return bs1.g(obcVar.f, obcVar.c.c, obcVar.a() * f, k, j);
    }

    public final void i(int i) {
        int i2;
        if (this.T == null) {
            return;
        }
        if (i == 0) {
            this.c0 = cn.M(38.0f);
            this.d0 = Math.max(1, (int) Math.ceil((getMeasuredWidth() - cn.M(32.0f)) / (this.c0 * Utilities.i((this.b == 0 || (i2 = this.c) == 0) ? 1.0f : r1 / i2, 1.3333334f, 0.5625f))));
            this.b0 = (int) Math.ceil((getMeasuredWidth() - cn.M(32.0f)) / this.d0);
            this.a0 = this.a / this.d0;
        }
        d2d d2dVar = new d2d(this);
        this.W = d2dVar;
        d2dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Integer.valueOf(i), null, null);
    }

    public final float k() {
        return getMeasuredWidth() - (j() * 2.0f);
    }

    public final int l(float f) {
        float h = h(this.d);
        float h2 = h(this.e);
        float M = cn.M(16.0f);
        boolean z = h - M <= f && f <= Math.min(h + M, h2);
        boolean z2 = h2 - M <= f && f <= M + h2;
        return z ? (!z2 || Math.abs(f - h) <= Math.abs(f - h2)) ? 0 : 1 : z2 ? 1 : -1;
    }

    public final void m() {
        float f;
        float h;
        obc obcVar = this.O;
        boolean z = obcVar.d;
        ehc ehcVar = this.P;
        if (!z && !this.J) {
            ehcVar.b();
            return;
        }
        if (this.h) {
            f = this.d;
            h = h(f) - cn.O(5.0f);
        } else if (this.n) {
            f = this.e;
            h = h(f) + cn.O(5.0f);
        } else if (!this.r) {
            ehcVar.b();
            return;
        } else {
            f = this.s;
            h = h(f);
        }
        this.P.i(h, cn.M(2.0f), (long) (f * this.a), (!obcVar.d || this.r) ? -1L : (long) ((this.e - this.d) * this.a));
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
        nbc nbcVar;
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
        obc obcVar = this.O;
        io ioVar = obcVar.c;
        io ioVar2 = obcVar.c;
        ioVar.e(obcVar.d);
        float O = cn.O(12.0f);
        float measuredWidth = getMeasuredWidth() - (O * 2.0f);
        float h = h(this.d);
        float h2 = h(this.e);
        float M = cn.M(6.0f);
        float M2 = cn.M(38.0f) + M;
        ArrayList arrayList2 = this.V;
        if (arrayList2.isEmpty() && this.W == null) {
            RectF rectF = cn.P;
            rectF.set(O, M, measuredWidth + O, M2);
            canvas.save();
            this.t0.rewind();
            this.t0.addRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.t0);
            c(canvas, rectF);
            canvas.restore();
            i(0);
            f5 = h;
            f = 6.0f;
            f2 = 0.0f;
            f6 = h2;
        } else {
            float f11 = 1.0f - ioVar2.c;
            float f12 = O * f11;
            f = 6.0f;
            float measuredWidth2 = getMeasuredWidth() - f12;
            float O2 = f11 * cn.O(6.0f);
            canvas.save();
            f2 = 0.0f;
            this.t0.rewind();
            RectF rectF2 = cn.P;
            rectF2.set(f12, M, measuredWidth2, M2);
            float f13 = 1.0f;
            this.t0.addRoundRect(rectF2, O2, O2, Path.Direction.CW);
            canvas.clipPath(this.t0);
            boolean z = arrayList2.size() < this.d0;
            this.u0 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    if (i >= arrayList2.size()) {
                        break;
                    }
                    if (((e2d) arrayList2.get(i)).a == null) {
                        this.u0 = true;
                        break;
                    }
                    i++;
                }
            }
            if (this.u0) {
                RectF rectF3 = cn.P;
                rectF3.set(f12, M, cn.M(4.0f) + measuredWidth2, M2);
                c(canvas, rectF3);
            }
            float a = obcVar.a();
            float f14 = this.b0 * a;
            float j = j();
            float k = k();
            if (a > 1.0f) {
                f3 = O;
                nbcVar = getDetailFrames();
            } else {
                f3 = O;
                nbcVar = null;
            }
            int i2 = (int) obcVar.e;
            if (nbcVar != null) {
                float f15 = this.a0 / i2;
                f4 = f14;
                if (nbcVar.l != 0 || nbcVar.m != f15) {
                    nbcVar.a();
                    nbcVar.l = 0L;
                    nbcVar.m = f15;
                }
            } else {
                f4 = f14;
            }
            int i3 = -1;
            float f16 = Float.MAX_VALUE;
            int i4 = 0;
            int i5 = 0;
            while (i4 < arrayList2.size()) {
                e2d e2dVar = (e2d) arrayList2.get(i4);
                float f17 = f16;
                Bitmap bitmap = e2dVar.a;
                int i6 = i4;
                if (bitmap == null) {
                    f7 = measuredWidth2;
                    arrayList = arrayList2;
                } else {
                    f7 = measuredWidth2;
                    arrayList = arrayList2;
                    float g = bs1.g(obcVar.f, ioVar2.c, (((f3 + (this.b0 * i6)) - j) / k) * obcVar.a(), k, j);
                    if (g < f7) {
                        float f18 = g + f4;
                        if (f18 > f12) {
                            float M3 = cn.M(6.0f);
                            f8 = f12;
                            float f19 = e2dVar.b;
                            if (f19 != f13) {
                                float f20 = f19 + 0.045714285f;
                                e2dVar.b = f20;
                                if (f20 > f13) {
                                    e2dVar.b = f13;
                                } else {
                                    invalidate();
                                }
                                int interpolation = (int) (k93.h.getInterpolation(e2dVar.b) * 255.0f);
                                paint = this.j0;
                                paint.setAlpha(interpolation);
                            } else {
                                paint = null;
                            }
                            if (a <= 1.0f) {
                                canvas.drawBitmap(bitmap, g, M3, paint);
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
                                float max = Math.max(g, (((float) Math.floor((f8 - g) / this.b0)) * this.b0) + g);
                                while (max < f18 && max < f7) {
                                    boolean z2 = ((float) this.b0) + max > f18;
                                    if (z2) {
                                        canvas.save();
                                        canvas.clipRect(max, M, f18, M2);
                                    }
                                    int i7 = i3;
                                    float f21 = g;
                                    i3 = Math.min(i2 - 1, (int) ((Math.round((max - g) / this.b0) * i2) / a)) + (i6 * i2);
                                    i5++;
                                    float d = nbcVar == null ? 0.0f : nbcVar.d(i3);
                                    if (d < 1.0f) {
                                        canvas.drawBitmap(bitmap, max, M3, paint);
                                    }
                                    if (d > 0.0f) {
                                        Paint paint2 = this.N;
                                        paint2.setAlpha((int) (d * 255.0f));
                                        mbc mbcVar = (mbc) nbcVar.g.get(i3);
                                        canvas.drawBitmap(mbcVar == null ? null : mbcVar.a, max, M3, paint2);
                                    } else if (nbcVar != null && obcVar.d && nbcVar.h(i3)) {
                                        float abs = Math.abs(((this.b0 / 2.0f) + max) - this.y);
                                        if (abs < f17) {
                                            f17 = abs;
                                            if (!z2) {
                                                canvas.restore();
                                            }
                                            max += this.b0;
                                            g = f21;
                                        }
                                    }
                                    i3 = i7;
                                    if (!z2) {
                                    }
                                    max += this.b0;
                                    g = f21;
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
            if (nbcVar != null) {
                nbcVar.i = Math.max(nbcVar.i, (i5 / 2) + i5);
                if (i3 >= 0) {
                    nbcVar.f(i3);
                    float M4 = cn.M(46.0f);
                    Paint paint3 = this.p0;
                    canvas.drawRect(f23, M, h, M4, paint3);
                    f5 = h;
                    canvas.drawRect(h2, M, f22, M2, paint3);
                    f6 = h2;
                    canvas.restore();
                }
            }
            nbc nbcVar2 = this.M;
            if (nbcVar2 != null && ioVar2.c <= 0.0f) {
                nbcVar2.g();
            }
            float M42 = cn.M(46.0f);
            Paint paint32 = this.p0;
            canvas.drawRect(f23, M, h, M42, paint32);
            f5 = h;
            canvas.drawRect(h2, M, f22, M2, paint32);
            f6 = h2;
            canvas.restore();
        }
        boolean z3 = this.R;
        Paint paint4 = this.m0;
        if (z3) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v28.d4, 31);
            float O3 = f5 - cn.O(10.0f);
            float O4 = cn.O(10.0f) + f6;
            RectF rectF4 = this.g0;
            rectF4.set(O3, M, O4, M2);
            paint4.setAlpha(v28.d4);
            canvas2.drawRoundRect(rectF4, cn.O(f), cn.O(f), paint4);
            rectF4.set(f5, cn.O(2.0f) + M, f6, M2 - cn.O(2.0f));
            canvas2.drawRect(rectF4, this.q0);
            canvas2.restore();
            float M5 = cn.M(2.0f);
            float M6 = cn.M(10.0f);
            float O5 = f5 - ((cn.O(10.0f) - M5) / 2.0f);
            float f24 = (((M2 - M) - M6) / 2.0f) + M;
            float f25 = M6 + f24;
            rectF4.set(O5, f24, O5 - M5, f25);
            float O6 = cn.O(f);
            float O7 = cn.O(f);
            Paint paint5 = this.r0;
            canvas2.drawRoundRect(rectF4, O6, O7, paint5);
            float O8 = ((cn.O(10.0f) - M5) / 2.0f) + f6;
            rectF4.set(O8, f24, M5 + O8, f25);
            canvas2.drawRoundRect(rectF4, cn.O(f), cn.O(f), paint5);
        }
        float f26 = f2;
        float f27 = this.s0.f(false, f26);
        if (f27 > f26) {
            d(this.e, f27, canvas2, paint4);
        }
        d(this.s, 1.0f - f27, canvas2, paint4);
        if (this.R) {
            d(this.f, 1.0f, canvas2, this.n0);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 29) {
            this.l0.set(i, 0, i3, getMeasuredHeight());
            setSystemGestureExclusionRects(this.k0);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        Bitmap bitmap;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.h0 != size) {
            nbc nbcVar = this.M;
            if (nbcVar != null) {
                nbcVar.g();
                this.M = null;
            }
            int i3 = 0;
            while (true) {
                arrayList = this.V;
                if (i3 >= arrayList.size()) {
                    break;
                }
                e2d e2dVar = (e2d) arrayList.get(i3);
                if (e2dVar != null && (bitmap = e2dVar.a) != null) {
                    bitmap.recycle();
                }
                i3++;
            }
            arrayList.clear();
            d2d d2dVar = this.W;
            if (d2dVar != null) {
                d2dVar.cancel(true);
                this.W = null;
            }
            invalidate();
            this.h0 = size;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            ulc ulcVar = this.Q;
            ehc ehcVar = this.P;
            obc obcVar = this.O;
            if (action == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (this.T != null) {
                    obcVar.d = false;
                    if (obcVar.j) {
                        obcVar.j = false;
                        obcVar.a.removeCallbacks(obcVar.r);
                    }
                    obcVar.c.f(true, 0.0f);
                    float h = h(this.d);
                    float h2 = h(this.s);
                    float h3 = h(this.e);
                    int M = cn.M(16.0f);
                    int M2 = cn.M(8.0f);
                    boolean z = y >= 0.0f && y <= ((float) getMeasuredHeight());
                    if (h3 != h) {
                        float f = M2;
                        if (h2 - f <= x && x <= f + h2 && z) {
                            f2d f2dVar = this.U;
                            if (f2dVar != null) {
                                ((r11) f2dVar).b(2);
                            }
                            this.r = true;
                            this.w = x - h2;
                            this.y = x;
                            this.x = x;
                            this.H = this.s;
                            ehcVar.c();
                            this.J = false;
                            cn.r(ulcVar);
                            if (this.r || l(x) != -1) {
                                cn.h3(ulcVar, ViewConfiguration.getLongPressTimeout());
                            }
                            invalidate();
                            return true;
                        }
                    }
                    float f2 = M;
                    if (h - f2 <= x && x <= Math.min(h + f2, h3) && z) {
                        f2d f2dVar2 = this.U;
                        if (f2dVar2 != null) {
                            ((r11) f2dVar2).b(0);
                        }
                        this.h = true;
                        this.w = x - h;
                    } else if (h3 - f2 <= x && x <= f2 + h3 && z) {
                        f2d f2dVar3 = this.U;
                        if (f2dVar3 != null) {
                            ((r11) f2dVar3).b(1);
                        }
                        this.n = true;
                        this.w = x - h3;
                    } else if (h <= x && x <= h3 && z) {
                        f2d f2dVar4 = this.U;
                        if (f2dVar4 != null) {
                            ((r11) f2dVar4).b(2);
                        }
                        this.r = true;
                        float k = k();
                        float j = k <= 0.0f ? 0.0f : (((x - j()) / k) - (obcVar.f * obcVar.c.c)) / obcVar.a();
                        this.s = j;
                        f2d f2dVar5 = this.U;
                        if (f2dVar5 != null) {
                            ((r11) f2dVar5).e(j);
                        }
                        this.w = 0.0f;
                    }
                    this.y = x;
                    this.x = x;
                    this.H = this.s;
                    ehcVar.c();
                    this.J = false;
                    cn.r(ulcVar);
                    if (this.r) {
                    }
                    cn.h3(ulcVar, ViewConfiguration.getLongPressTimeout());
                    invalidate();
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                cn.r(ulcVar);
                if (!obcVar.d && this.J && ((this.h || this.n) && !cq7.g1().getBoolean("timelinePrecisionTipShown", false))) {
                    obc.c();
                    ehcVar.j(h(this.h ? this.d : this.e), cn.M(2.0f), uo6.M0(2131743585, null));
                }
                View view = obcVar.a;
                if (obcVar.d) {
                    obcVar.d = false;
                    if (obcVar.j) {
                        obcVar.j = false;
                        view.removeCallbacks(obcVar.r);
                    }
                    view.invalidate();
                }
                ehcVar.b();
                this.J = false;
                if (this.h) {
                    f2d f2dVar6 = this.U;
                    if (f2dVar6 != null) {
                        ((r11) f2dVar6).c(0);
                    }
                    this.h = false;
                    return true;
                }
                if (this.n) {
                    f2d f2dVar7 = this.U;
                    if (f2dVar7 != null) {
                        ((r11) f2dVar7).c(1);
                    }
                    this.n = false;
                    return true;
                }
                if (this.r) {
                    f2d f2dVar8 = this.U;
                    if (f2dVar8 != null) {
                        ((r11) f2dVar8).c(2);
                    }
                    this.r = false;
                }
            } else if (motionEvent.getAction() == 2) {
                boolean z2 = x != this.y;
                this.y = x;
                if (!obcVar.d && Math.abs(x - this.x) > cn.e) {
                    cn.r(ulcVar);
                    this.J = true;
                }
                if (obcVar.d) {
                    obcVar.f(x, j(), k());
                }
                if (b(x)) {
                    f();
                    obcVar.d(e(), z2);
                    m();
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public void setDelegate(f2d f2dVar) {
        this.U = f2dVar;
    }

    public void setMaxProgressDiff(float f) {
        this.e0 = f;
        float f2 = this.e;
        float f3 = this.d;
        if (f2 - f3 > f) {
            this.e = f3 + f;
            invalidate();
        }
    }

    public void setMinProgressDiff(float f) {
        this.f0 = f;
    }

    public void setMode(int i) {
        if (this.i0 == i) {
            return;
        }
        this.i0 = i;
        invalidate();
    }

    public void setProgress(float f) {
        if (this.R && (f <= 0.0f || f >= 1.0f)) {
            f = this.f;
        }
        long j = this.a;
        float f2 = j != 0 ? 240.0f / j : 0.0f;
        float f3 = this.s;
        if (f < f3 && f <= this.d + f2 && f3 + f2 >= this.e) {
            this.s0.f(true, 1.0f);
        }
        this.s = f;
        invalidate();
    }

    public void setRightProgress(float f) {
        this.e = f;
        f2d f2dVar = this.U;
        if (f2dVar != null) {
            ((r11) f2dVar).b(1);
        }
        f2d f2dVar2 = this.U;
        if (f2dVar2 != null) {
            ((r11) f2dVar2).f(this.e);
        }
        f2d f2dVar3 = this.U;
        if (f2dVar3 != null) {
            ((r11) f2dVar3).c(1);
        }
        invalidate();
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.P.h(viewGroup);
    }
}
