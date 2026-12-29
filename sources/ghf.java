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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ghf extends View {
    public static final Object v0 = new Object();
    public float H;
    public boolean I;
    public boolean J;
    public String K;
    public long L;
    public fqe M;
    public final Paint N;
    public final gqe O;
    public final sve P;
    public final zff Q;
    public boolean R;
    public ParcelFileDescriptor S;
    public MediaMetadataRetriever T;
    public fhf U;
    public final ArrayList V;
    public dhf W;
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
    public final sn s0;
    private Path t0;
    public boolean u0;
    public float w;
    public float x;
    public float y;

    public ghf(Context context) {
        super(context);
        this.e = 1.0f;
        this.s = 0.5f;
        this.N = new Paint(3);
        this.O = new gqe(this, new tlb((Object) this, (byte) 29));
        this.P = new sve(this);
        this.Q = new zff(this, (byte) 4);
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
        this.s0 = new sn(0.0f, this, 0L, 200L, i63.j);
        this.t0 = new Path();
        paint.setColor(-1);
        paint2.setColor(-256);
        paint3.setColor(637534208);
        paint4.setColor(1291845632);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint6.setColor(-16777216);
        arrayList.add(rect);
    }

    private fqe getDetailFrames() {
        String str;
        int i;
        int i2;
        fqe fqeVar = this.M;
        if (fqeVar != null || (str = this.K) == null || (i = this.b0) <= 0 || (i2 = this.c0) <= 0) {
            return fqeVar;
        }
        fqe fqeVar2 = new fqe(this, str, this.L, i, i2, false);
        this.M = fqeVar2;
        return fqeVar2;
    }

    public static float j() {
        return nm.O(12.0f) + nm.M(10.0f);
    }

    public final void a() {
        ArrayList arrayList;
        Bitmap bitmap;
        nm.r(this.Q);
        gqe gqeVar = this.O;
        int i = 0;
        gqeVar.d = false;
        if (gqeVar.j) {
            gqeVar.j = false;
            gqeVar.a.removeCallbacks(gqeVar.r);
        }
        gqeVar.c.f(true, 0.0f);
        this.P.b();
        fqe fqeVar = this.M;
        if (fqeVar != null) {
            fqeVar.g();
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
                ug4.g(e, true);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = this.T;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                    this.T = null;
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
        while (true) {
            int size = this.V.size();
            arrayList = this.V;
            if (i >= size) {
                break;
            }
            ehf ehfVar = (ehf) arrayList.get(i);
            if (ehfVar != null && (bitmap = ehfVar.a) != null) {
                bitmap.recycle();
            }
            i++;
        }
        arrayList.clear();
        dhf dhfVar = this.W;
        if (dhfVar != null) {
            dhfVar.cancel(true);
            this.W = null;
        }
    }

    public final boolean b(float f) {
        float f2 = f - this.w;
        gqe gqeVar = this.O;
        if (gqeVar.d) {
            float j = j();
            f2 = Utilities.i(f2, k() + j, j);
        }
        float k = k();
        float j2 = k <= 0.0f ? 0.0f : (((f2 - j()) / k) - (gqeVar.f * gqeVar.c.c)) / gqeVar.a();
        if (this.r) {
            float i = Utilities.i(j2, this.e, this.d);
            this.s = i;
            this.I = i != j2;
            fhf fhfVar = this.U;
            if (fhfVar != null) {
                ((l01) fhfVar).m(i);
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
            fhf fhfVar2 = this.U;
            if (fhfVar2 != null) {
                ((l01) fhfVar2).n(f5);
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
        fhf fhfVar3 = this.U;
        if (fhfVar3 != null) {
            l01 l01Var = (l01) fhfVar3;
            PhotoViewer photoViewer = (PhotoViewer) l01Var.e;
            yff yffVar = photoViewer.J2;
            if (yffVar != null) {
                if (yffVar.c0()) {
                    photoViewer.K2 = false;
                    photoViewer.J2.f0();
                    photoViewer.i0.invalidate();
                }
                l01Var.s(1);
                l01Var.q(f10);
                photoViewer.t3.h(false, 0.0f);
                photoViewer.g8.setProgress(f10);
                photoViewer.R2();
            }
        }
        invalidate();
        return true;
    }

    public abstract void c(Canvas canvas, RectF rectF);

    public final void d(float f, float f2, Canvas canvas, Paint paint) {
        float M = nm.M(2.0f);
        float M2 = nm.M(46.0f) + M;
        float f3 = (1.0f - f2) * ((M2 - M) / 2.0f);
        float f4 = M + f3;
        float f5 = M2 - f3;
        Paint paint2 = this.o0;
        paint2.setAlpha((int) (38.0f * f2));
        paint.setAlpha((int) (f2 * 255.0f));
        float h = h(f);
        float O = h - nm.O(1.5f);
        float O2 = nm.O(1.5f) + h;
        RectF rectF = this.g0;
        rectF.set(O, f4, O2, f5);
        rectF.inset(-nm.O(0.66f), -nm.O(0.66f));
        canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint2);
        rectF.set(h - nm.O(1.5f), f4, nm.O(1.5f) + h, f5);
        canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
    }

    public final long e() {
        return (long) ((this.h ? this.d : this.n ? this.e : this.s) * this.a);
    }

    public final void f() {
        if (this.I) {
            boolean z = this.h;
            gqe gqeVar = this.O;
            if (z) {
                gqeVar.b(this.d);
            } else if (this.n) {
                gqeVar.b(this.e);
            } else if (this.r) {
                gqeVar.b(this.s);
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
        gqe gqeVar = this.O;
        return oq1.g(gqeVar.f, gqeVar.c.c, gqeVar.a() * f, k, j);
    }

    public final void i(int i) {
        int i2;
        if (this.T == null) {
            return;
        }
        if (i == 0) {
            this.c0 = nm.M(38.0f);
            this.d0 = Math.max(1, (int) Math.ceil((getMeasuredWidth() - nm.M(32.0f)) / (this.c0 * Utilities.i((this.b == 0 || (i2 = this.c) == 0) ? 1.0f : r1 / i2, 1.3333334f, 0.5625f))));
            this.b0 = (int) Math.ceil((getMeasuredWidth() - nm.M(32.0f)) / this.d0);
            this.a0 = this.a / this.d0;
        }
        dhf dhfVar = new dhf(this);
        this.W = dhfVar;
        dhfVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Integer.valueOf(i), null, null);
    }

    public final float k() {
        return getMeasuredWidth() - (j() * 2.0f);
    }

    public final int l(float f) {
        float h = h(this.d);
        float h2 = h(this.e);
        float M = nm.M(16.0f);
        boolean z = h - M <= f && f <= Math.min(h + M, h2);
        boolean z2 = h2 - M <= f && f <= M + h2;
        return z ? (!z2 || Math.abs(f - h) <= Math.abs(f - h2)) ? 0 : 1 : z2 ? 1 : -1;
    }

    public final void m() {
        float f;
        float h;
        gqe gqeVar = this.O;
        boolean z = gqeVar.d;
        sve sveVar = this.P;
        if (!z && !this.J) {
            sveVar.b();
            return;
        }
        if (this.h) {
            f = this.d;
            h = h(f) - nm.O(5.0f);
        } else if (this.n) {
            f = this.e;
            h = h(f) + nm.O(5.0f);
        } else if (!this.r) {
            sveVar.b();
            return;
        } else {
            f = this.s;
            h = h(f);
        }
        this.P.i(h, nm.M(2.0f), (long) (f * this.a), (!gqeVar.d || this.r) ? -1L : (long) ((this.e - this.d) * this.a));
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
        fqe fqeVar;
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
        gqe gqeVar = this.O;
        sn snVar = gqeVar.c;
        sn snVar2 = gqeVar.c;
        snVar.e(gqeVar.d);
        float O = nm.O(12.0f);
        float measuredWidth = getMeasuredWidth() - (O * 2.0f);
        float h = h(this.d);
        float h2 = h(this.e);
        float M = nm.M(6.0f);
        float M2 = nm.M(38.0f) + M;
        ArrayList arrayList2 = this.V;
        if (arrayList2.isEmpty() && this.W == null) {
            RectF rectF = nm.P;
            rectF.set(O, M, measuredWidth + O, M2);
            canvas.save();
            this.t0.rewind();
            this.t0.addRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.t0);
            c(canvas, rectF);
            canvas.restore();
            i(0);
            f5 = h;
            f = 6.0f;
            f2 = 0.0f;
            f6 = h2;
        } else {
            float f11 = 1.0f - snVar2.c;
            float f12 = O * f11;
            f = 6.0f;
            float measuredWidth2 = getMeasuredWidth() - f12;
            float O2 = f11 * nm.O(6.0f);
            canvas.save();
            f2 = 0.0f;
            this.t0.rewind();
            RectF rectF2 = nm.P;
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
                    if (((ehf) arrayList2.get(i)).a == null) {
                        this.u0 = true;
                        break;
                    }
                    i++;
                }
            }
            if (this.u0) {
                RectF rectF3 = nm.P;
                rectF3.set(f12, M, nm.M(4.0f) + measuredWidth2, M2);
                c(canvas, rectF3);
            }
            float a = gqeVar.a();
            float f14 = this.b0 * a;
            float j = j();
            float k = k();
            if (a > 1.0f) {
                f3 = O;
                fqeVar = getDetailFrames();
            } else {
                f3 = O;
                fqeVar = null;
            }
            int i2 = (int) gqeVar.e;
            if (fqeVar != null) {
                float f15 = this.a0 / i2;
                f4 = f14;
                if (fqeVar.l != 0 || fqeVar.m != f15) {
                    fqeVar.a();
                    fqeVar.l = 0L;
                    fqeVar.m = f15;
                }
            } else {
                f4 = f14;
            }
            int i3 = -1;
            float f16 = Float.MAX_VALUE;
            int i4 = 0;
            int i5 = 0;
            while (i4 < arrayList2.size()) {
                ehf ehfVar = (ehf) arrayList2.get(i4);
                float f17 = f16;
                Bitmap bitmap = ehfVar.a;
                int i6 = i4;
                if (bitmap == null) {
                    f7 = measuredWidth2;
                    arrayList = arrayList2;
                } else {
                    f7 = measuredWidth2;
                    arrayList = arrayList2;
                    float g = oq1.g(gqeVar.f, snVar2.c, (((f3 + (this.b0 * i6)) - j) / k) * gqeVar.a(), k, j);
                    if (g < f7) {
                        float f18 = g + f4;
                        if (f18 > f12) {
                            float M3 = nm.M(6.0f);
                            f8 = f12;
                            float f19 = ehfVar.b;
                            if (f19 != f13) {
                                float f20 = f19 + 0.045714285f;
                                ehfVar.b = f20;
                                if (f20 > f13) {
                                    ehfVar.b = f13;
                                } else {
                                    invalidate();
                                }
                                int interpolation = (int) (i63.h.getInterpolation(ehfVar.b) * 255.0f);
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
                                    float d = fqeVar == null ? 0.0f : fqeVar.d(i3);
                                    if (d < 1.0f) {
                                        canvas.drawBitmap(bitmap, max, M3, paint);
                                    }
                                    if (d > 0.0f) {
                                        Paint paint2 = this.N;
                                        paint2.setAlpha((int) (d * 255.0f));
                                        eqe eqeVar = (eqe) fqeVar.g.get(i3);
                                        canvas.drawBitmap(eqeVar == null ? null : eqeVar.a, max, M3, paint2);
                                    } else if (fqeVar != null && gqeVar.d && fqeVar.h(i3)) {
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
            if (fqeVar != null) {
                fqeVar.i = Math.max(fqeVar.i, (i5 / 2) + i5);
                if (i3 >= 0) {
                    fqeVar.f(i3);
                    float M4 = nm.M(46.0f);
                    Paint paint3 = this.p0;
                    canvas.drawRect(f23, M, h, M4, paint3);
                    f5 = h;
                    canvas.drawRect(h2, M, f22, M2, paint3);
                    f6 = h2;
                    canvas.restore();
                }
            }
            fqe fqeVar2 = this.M;
            if (fqeVar2 != null && snVar2.c <= 0.0f) {
                fqeVar2.g();
            }
            float M42 = nm.M(46.0f);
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
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ex7.d4, 31);
            float O3 = f5 - nm.O(10.0f);
            float O4 = nm.O(10.0f) + f6;
            RectF rectF4 = this.g0;
            rectF4.set(O3, M, O4, M2);
            paint4.setAlpha(ex7.d4);
            canvas2.drawRoundRect(rectF4, nm.O(f), nm.O(f), paint4);
            rectF4.set(f5, nm.O(2.0f) + M, f6, M2 - nm.O(2.0f));
            canvas2.drawRect(rectF4, this.q0);
            canvas2.restore();
            float M5 = nm.M(2.0f);
            float M6 = nm.M(10.0f);
            float O5 = f5 - ((nm.O(10.0f) - M5) / 2.0f);
            float f24 = (((M2 - M) - M6) / 2.0f) + M;
            float f25 = M6 + f24;
            rectF4.set(O5, f24, O5 - M5, f25);
            float O6 = nm.O(f);
            float O7 = nm.O(f);
            Paint paint5 = this.r0;
            canvas2.drawRoundRect(rectF4, O6, O7, paint5);
            float O8 = ((nm.O(10.0f) - M5) / 2.0f) + f6;
            rectF4.set(O8, f24, M5 + O8, f25);
            canvas2.drawRoundRect(rectF4, nm.O(f), nm.O(f), paint5);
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
            fqe fqeVar = this.M;
            if (fqeVar != null) {
                fqeVar.g();
                this.M = null;
            }
            int i3 = 0;
            while (true) {
                arrayList = this.V;
                if (i3 >= arrayList.size()) {
                    break;
                }
                ehf ehfVar = (ehf) arrayList.get(i3);
                if (ehfVar != null && (bitmap = ehfVar.a) != null) {
                    bitmap.recycle();
                }
                i3++;
            }
            arrayList.clear();
            dhf dhfVar = this.W;
            if (dhfVar != null) {
                dhfVar.cancel(true);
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
            zff zffVar = this.Q;
            sve sveVar = this.P;
            gqe gqeVar = this.O;
            if (action == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (this.T != null) {
                    gqeVar.d = false;
                    if (gqeVar.j) {
                        gqeVar.j = false;
                        gqeVar.a.removeCallbacks(gqeVar.r);
                    }
                    gqeVar.c.f(true, 0.0f);
                    float h = h(this.d);
                    float h2 = h(this.s);
                    float h3 = h(this.e);
                    int M = nm.M(16.0f);
                    int M2 = nm.M(8.0f);
                    boolean z = y >= 0.0f && y <= ((float) getMeasuredHeight());
                    if (h3 != h) {
                        float f = M2;
                        if (h2 - f <= x && x <= f + h2 && z) {
                            fhf fhfVar = this.U;
                            if (fhfVar != null) {
                                ((l01) fhfVar).c(2);
                            }
                            this.r = true;
                            this.w = x - h2;
                            this.y = x;
                            this.x = x;
                            this.H = this.s;
                            sveVar.c();
                            this.J = false;
                            nm.r(zffVar);
                            if (this.r || l(x) != -1) {
                                nm.i3(zffVar, ViewConfiguration.getLongPressTimeout());
                            }
                            invalidate();
                            return true;
                        }
                    }
                    float f2 = M;
                    if (h - f2 <= x && x <= Math.min(h + f2, h3) && z) {
                        fhf fhfVar2 = this.U;
                        if (fhfVar2 != null) {
                            ((l01) fhfVar2).c(0);
                        }
                        this.h = true;
                        this.w = x - h;
                    } else if (h3 - f2 <= x && x <= f2 + h3 && z) {
                        fhf fhfVar3 = this.U;
                        if (fhfVar3 != null) {
                            ((l01) fhfVar3).c(1);
                        }
                        this.n = true;
                        this.w = x - h3;
                    } else if (h <= x && x <= h3 && z) {
                        fhf fhfVar4 = this.U;
                        if (fhfVar4 != null) {
                            ((l01) fhfVar4).c(2);
                        }
                        this.r = true;
                        float k = k();
                        float j = k <= 0.0f ? 0.0f : (((x - j()) / k) - (gqeVar.f * gqeVar.c.c)) / gqeVar.a();
                        this.s = j;
                        fhf fhfVar5 = this.U;
                        if (fhfVar5 != null) {
                            ((l01) fhfVar5).m(j);
                        }
                        this.w = 0.0f;
                    }
                    this.y = x;
                    this.x = x;
                    this.H = this.s;
                    sveVar.c();
                    this.J = false;
                    nm.r(zffVar);
                    if (this.r) {
                    }
                    nm.i3(zffVar, ViewConfiguration.getLongPressTimeout());
                    invalidate();
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                nm.r(zffVar);
                if (!gqeVar.d && this.J && ((this.h || this.n) && !mk7.g1().getBoolean("timelinePrecisionTipShown", false))) {
                    gqe.c();
                    sveVar.j(h(this.h ? this.d : this.e), nm.M(2.0f), fj6.M0(2131743551, null));
                }
                View view = gqeVar.a;
                if (gqeVar.d) {
                    gqeVar.d = false;
                    if (gqeVar.j) {
                        gqeVar.j = false;
                        view.removeCallbacks(gqeVar.r);
                    }
                    view.invalidate();
                }
                sveVar.b();
                this.J = false;
                if (this.h) {
                    fhf fhfVar6 = this.U;
                    if (fhfVar6 != null) {
                        ((l01) fhfVar6).d(0);
                    }
                    this.h = false;
                    return true;
                }
                if (this.n) {
                    fhf fhfVar7 = this.U;
                    if (fhfVar7 != null) {
                        ((l01) fhfVar7).d(1);
                    }
                    this.n = false;
                    return true;
                }
                if (this.r) {
                    fhf fhfVar8 = this.U;
                    if (fhfVar8 != null) {
                        ((l01) fhfVar8).d(2);
                    }
                    this.r = false;
                }
            } else if (motionEvent.getAction() == 2) {
                boolean z2 = x != this.y;
                this.y = x;
                if (!gqeVar.d && Math.abs(x - this.x) > nm.e) {
                    nm.r(zffVar);
                    this.J = true;
                }
                if (gqeVar.d) {
                    gqeVar.f(x, j(), k());
                }
                if (b(x)) {
                    f();
                    gqeVar.d(e(), z2);
                    m();
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public void setDelegate(fhf fhfVar) {
        this.U = fhfVar;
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
        fhf fhfVar = this.U;
        if (fhfVar != null) {
            ((l01) fhfVar).c(1);
        }
        fhf fhfVar2 = this.U;
        if (fhfVar2 != null) {
            ((l01) fhfVar2).n(this.e);
        }
        fhf fhfVar3 = this.U;
        if (fhfVar3 != null) {
            ((l01) fhfVar3).d(1);
        }
        invalidate();
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.P.h(viewGroup);
    }
}
