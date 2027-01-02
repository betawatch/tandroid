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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class jpf extends View {
    public static final Object v0 = new Object();
    public float H;
    public boolean I;
    public boolean J;
    public String K;
    public long L;
    public fze M;
    public final Paint N;
    public final hze O;
    public final s4f P;
    public final fpf Q;
    public boolean R;
    public ParcelFileDescriptor S;
    public MediaMetadataRetriever T;
    public ipf U;
    public final ArrayList V;
    public gpf W;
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
    public final un s0;
    private Path t0;
    public boolean u0;
    public float w;
    public float x;
    public float y;

    public jpf(Context context) {
        super(context);
        this.e = 1.0f;
        this.s = 0.5f;
        this.N = new Paint(3);
        this.O = new hze(this, new epf(this, (byte) 0));
        this.P = new s4f(this);
        this.Q = new fpf(this, (byte) 0);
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
        this.s0 = new un(0.0f, this, 0L, 200L, q33.j);
        this.t0 = new Path();
        paint.setColor(-1);
        paint2.setColor(-256);
        paint3.setColor(637534208);
        paint4.setColor(1291845632);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint6.setColor(-16777216);
        arrayList.add(rect);
    }

    private fze getDetailFrames() {
        String str;
        int i;
        int i2;
        fze fzeVar = this.M;
        if (fzeVar != null || (str = this.K) == null || (i = this.b0) <= 0 || (i2 = this.c0) <= 0) {
            return fzeVar;
        }
        fze fzeVar2 = new fze(this, str, this.L, i, i2, false);
        this.M = fzeVar2;
        return fzeVar2;
    }

    public static float j() {
        return pm.O(12.0f) + pm.M(10.0f);
    }

    public final void a() {
        ArrayList arrayList;
        Bitmap bitmap;
        pm.r(this.Q);
        hze hzeVar = this.O;
        int i = 0;
        hzeVar.d = false;
        if (hzeVar.j) {
            hzeVar.j = false;
            hzeVar.a.removeCallbacks(hzeVar.r);
        }
        hzeVar.c.f(true, 0.0f);
        this.P.b();
        fze fzeVar = this.M;
        if (fzeVar != null) {
            fzeVar.g();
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
                xc4.g(e, true);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = this.T;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                    this.T = null;
                }
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
        }
        while (true) {
            int size = this.V.size();
            arrayList = this.V;
            if (i >= size) {
                break;
            }
            hpf hpfVar = (hpf) arrayList.get(i);
            if (hpfVar != null && (bitmap = hpfVar.a) != null) {
                bitmap.recycle();
            }
            i++;
        }
        arrayList.clear();
        gpf gpfVar = this.W;
        if (gpfVar != null) {
            gpfVar.cancel(true);
            this.W = null;
        }
    }

    public final boolean b(float f) {
        float f2 = f - this.w;
        hze hzeVar = this.O;
        if (hzeVar.d) {
            float j = j();
            f2 = Utilities.i(f2, k() + j, j);
        }
        float k = k();
        float j2 = k <= 0.0f ? 0.0f : (((f2 - j()) / k) - (hzeVar.f * hzeVar.c.c)) / hzeVar.a();
        if (this.r) {
            float i = Utilities.i(j2, this.e, this.d);
            this.s = i;
            this.I = i != j2;
            ipf ipfVar = this.U;
            if (ipfVar != null) {
                ((vz0) ipfVar).m(i);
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
            ipf ipfVar2 = this.U;
            if (ipfVar2 != null) {
                ((vz0) ipfVar2).n(f5);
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
        ipf ipfVar3 = this.U;
        if (ipfVar3 != null) {
            vz0 vz0Var = (vz0) ipfVar3;
            PhotoViewer photoViewer = (PhotoViewer) vz0Var.e;
            aof aofVar = photoViewer.J2;
            if (aofVar != null) {
                if (aofVar.c0()) {
                    photoViewer.K2 = false;
                    photoViewer.J2.f0();
                    photoViewer.i0.invalidate();
                }
                vz0Var.s(1);
                vz0Var.q(f10);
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
        float M = pm.M(2.0f);
        float M2 = pm.M(46.0f) + M;
        float f3 = (1.0f - f2) * ((M2 - M) / 2.0f);
        float f4 = M + f3;
        float f5 = M2 - f3;
        Paint paint2 = this.o0;
        paint2.setAlpha((int) (38.0f * f2));
        paint.setAlpha((int) (f2 * 255.0f));
        float h = h(f);
        float O = h - pm.O(1.5f);
        float O2 = pm.O(1.5f) + h;
        RectF rectF = this.g0;
        rectF.set(O, f4, O2, f5);
        rectF.inset(-pm.O(0.66f), -pm.O(0.66f));
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint2);
        rectF.set(h - pm.O(1.5f), f4, pm.O(1.5f) + h, f5);
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
    }

    public final long e() {
        return (long) ((this.h ? this.d : this.n ? this.e : this.s) * this.a);
    }

    public final void f() {
        if (this.I) {
            boolean z = this.h;
            hze hzeVar = this.O;
            if (z) {
                hzeVar.b(this.d);
            } else if (this.n) {
                hzeVar.b(this.e);
            } else if (this.r) {
                hzeVar.b(this.s);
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
        hze hzeVar = this.O;
        return op1.g(hzeVar.f, hzeVar.c.c, hzeVar.a() * f, k, j);
    }

    public final void i(int i) {
        int i2;
        if (this.T == null) {
            return;
        }
        if (i == 0) {
            this.c0 = pm.M(38.0f);
            this.d0 = Math.max(1, (int) Math.ceil((getMeasuredWidth() - pm.M(32.0f)) / (this.c0 * Utilities.i((this.b == 0 || (i2 = this.c) == 0) ? 1.0f : r1 / i2, 1.3333334f, 0.5625f))));
            this.b0 = (int) Math.ceil((getMeasuredWidth() - pm.M(32.0f)) / this.d0);
            this.a0 = this.a / this.d0;
        }
        gpf gpfVar = new gpf(this);
        this.W = gpfVar;
        gpfVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Integer.valueOf(i), null, null);
    }

    public final float k() {
        return getMeasuredWidth() - (j() * 2.0f);
    }

    public final int l(float f) {
        float h = h(this.d);
        float h2 = h(this.e);
        float M = pm.M(16.0f);
        boolean z = h - M <= f && f <= Math.min(h + M, h2);
        boolean z2 = h2 - M <= f && f <= M + h2;
        return z ? (!z2 || Math.abs(f - h) <= Math.abs(f - h2)) ? 0 : 1 : z2 ? 1 : -1;
    }

    public final void m() {
        float f;
        float h;
        hze hzeVar = this.O;
        boolean z = hzeVar.d;
        s4f s4fVar = this.P;
        if (!z && !this.J) {
            s4fVar.b();
            return;
        }
        if (this.h) {
            f = this.d;
            h = h(f) - pm.O(5.0f);
        } else if (this.n) {
            f = this.e;
            h = h(f) + pm.O(5.0f);
        } else if (!this.r) {
            s4fVar.b();
            return;
        } else {
            f = this.s;
            h = h(f);
        }
        this.P.i(h, pm.M(2.0f), (long) (f * this.a), (!hzeVar.d || this.r) ? -1L : (long) ((this.e - this.d) * this.a));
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
        fze fzeVar;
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
        hze hzeVar = this.O;
        un unVar = hzeVar.c;
        un unVar2 = hzeVar.c;
        unVar.e(hzeVar.d);
        float O = pm.O(12.0f);
        float measuredWidth = getMeasuredWidth() - (O * 2.0f);
        float h = h(this.d);
        float h2 = h(this.e);
        float M = pm.M(6.0f);
        float M2 = pm.M(38.0f) + M;
        ArrayList arrayList2 = this.V;
        if (arrayList2.isEmpty() && this.W == null) {
            RectF rectF = pm.P;
            rectF.set(O, M, measuredWidth + O, M2);
            canvas.save();
            this.t0.rewind();
            this.t0.addRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.t0);
            c(canvas, rectF);
            canvas.restore();
            i(0);
            f5 = h;
            f = 6.0f;
            f2 = 0.0f;
            f6 = h2;
        } else {
            float f11 = 1.0f - unVar2.c;
            float f12 = O * f11;
            f = 6.0f;
            float measuredWidth2 = getMeasuredWidth() - f12;
            float O2 = f11 * pm.O(6.0f);
            canvas.save();
            f2 = 0.0f;
            this.t0.rewind();
            RectF rectF2 = pm.P;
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
                    if (((hpf) arrayList2.get(i)).a == null) {
                        this.u0 = true;
                        break;
                    }
                    i++;
                }
            }
            if (this.u0) {
                RectF rectF3 = pm.P;
                rectF3.set(f12, M, pm.M(4.0f) + measuredWidth2, M2);
                c(canvas, rectF3);
            }
            float a = hzeVar.a();
            float f14 = this.b0 * a;
            float j = j();
            float k = k();
            if (a > 1.0f) {
                f3 = O;
                fzeVar = getDetailFrames();
            } else {
                f3 = O;
                fzeVar = null;
            }
            int i2 = (int) hzeVar.e;
            if (fzeVar != null) {
                float f15 = this.a0 / i2;
                f4 = f14;
                if (fzeVar.l != 0 || fzeVar.m != f15) {
                    fzeVar.a();
                    fzeVar.l = 0L;
                    fzeVar.m = f15;
                }
            } else {
                f4 = f14;
            }
            int i3 = -1;
            float f16 = Float.MAX_VALUE;
            int i4 = 0;
            int i5 = 0;
            while (i4 < arrayList2.size()) {
                hpf hpfVar = (hpf) arrayList2.get(i4);
                float f17 = f16;
                Bitmap bitmap = hpfVar.a;
                int i6 = i4;
                if (bitmap == null) {
                    f7 = measuredWidth2;
                    arrayList = arrayList2;
                } else {
                    f7 = measuredWidth2;
                    arrayList = arrayList2;
                    float g = op1.g(hzeVar.f, unVar2.c, (((f3 + (this.b0 * i6)) - j) / k) * hzeVar.a(), k, j);
                    if (g < f7) {
                        float f18 = g + f4;
                        if (f18 > f12) {
                            float M3 = pm.M(6.0f);
                            f8 = f12;
                            float f19 = hpfVar.b;
                            if (f19 != f13) {
                                float f20 = f19 + 0.045714285f;
                                hpfVar.b = f20;
                                if (f20 > f13) {
                                    hpfVar.b = f13;
                                } else {
                                    invalidate();
                                }
                                int interpolation = (int) (q33.h.getInterpolation(hpfVar.b) * 255.0f);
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
                                    float d = fzeVar == null ? 0.0f : fzeVar.d(i3);
                                    if (d < 1.0f) {
                                        canvas.drawBitmap(bitmap, max, M3, paint);
                                    }
                                    if (d > 0.0f) {
                                        Paint paint2 = this.N;
                                        paint2.setAlpha((int) (d * 255.0f));
                                        eze ezeVar = (eze) fzeVar.g.get(i3);
                                        canvas.drawBitmap(ezeVar == null ? null : ezeVar.a, max, M3, paint2);
                                    } else if (fzeVar != null && hzeVar.d && fzeVar.h(i3)) {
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
            if (fzeVar != null) {
                fzeVar.i = Math.max(fzeVar.i, (i5 / 2) + i5);
                if (i3 >= 0) {
                    fzeVar.f(i3);
                    float M4 = pm.M(46.0f);
                    Paint paint3 = this.p0;
                    canvas.drawRect(f23, M, h, M4, paint3);
                    f5 = h;
                    canvas.drawRect(h2, M, f22, M2, paint3);
                    f6 = h2;
                    canvas.restore();
                }
            }
            fze fzeVar2 = this.M;
            if (fzeVar2 != null && unVar2.c <= 0.0f) {
                fzeVar2.g();
            }
            float M42 = pm.M(46.0f);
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
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
            float O3 = f5 - pm.O(10.0f);
            float O4 = pm.O(10.0f) + f6;
            RectF rectF4 = this.g0;
            rectF4.set(O3, M, O4, M2);
            paint4.setAlpha(jq7.d4);
            canvas2.drawRoundRect(rectF4, pm.O(f), pm.O(f), paint4);
            rectF4.set(f5, pm.O(2.0f) + M, f6, M2 - pm.O(2.0f));
            canvas2.drawRect(rectF4, this.q0);
            canvas2.restore();
            float M5 = pm.M(2.0f);
            float M6 = pm.M(10.0f);
            float O5 = f5 - ((pm.O(10.0f) - M5) / 2.0f);
            float f24 = (((M2 - M) - M6) / 2.0f) + M;
            float f25 = M6 + f24;
            rectF4.set(O5, f24, O5 - M5, f25);
            float O6 = pm.O(f);
            float O7 = pm.O(f);
            Paint paint5 = this.r0;
            canvas2.drawRoundRect(rectF4, O6, O7, paint5);
            float O8 = ((pm.O(10.0f) - M5) / 2.0f) + f6;
            rectF4.set(O8, f24, M5 + O8, f25);
            canvas2.drawRoundRect(rectF4, pm.O(f), pm.O(f), paint5);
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
            fze fzeVar = this.M;
            if (fzeVar != null) {
                fzeVar.g();
                this.M = null;
            }
            int i3 = 0;
            while (true) {
                arrayList = this.V;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hpf hpfVar = (hpf) arrayList.get(i3);
                if (hpfVar != null && (bitmap = hpfVar.a) != null) {
                    bitmap.recycle();
                }
                i3++;
            }
            arrayList.clear();
            gpf gpfVar = this.W;
            if (gpfVar != null) {
                gpfVar.cancel(true);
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
            fpf fpfVar = this.Q;
            s4f s4fVar = this.P;
            hze hzeVar = this.O;
            if (action == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (this.T != null) {
                    hzeVar.d = false;
                    if (hzeVar.j) {
                        hzeVar.j = false;
                        hzeVar.a.removeCallbacks(hzeVar.r);
                    }
                    hzeVar.c.f(true, 0.0f);
                    float h = h(this.d);
                    float h2 = h(this.s);
                    float h3 = h(this.e);
                    int M = pm.M(16.0f);
                    int M2 = pm.M(8.0f);
                    boolean z = y >= 0.0f && y <= ((float) getMeasuredHeight());
                    if (h3 != h) {
                        float f = M2;
                        if (h2 - f <= x && x <= f + h2 && z) {
                            ipf ipfVar = this.U;
                            if (ipfVar != null) {
                                ((vz0) ipfVar).c(2);
                            }
                            this.r = true;
                            this.w = x - h2;
                            this.y = x;
                            this.x = x;
                            this.H = this.s;
                            s4fVar.c();
                            this.J = false;
                            pm.r(fpfVar);
                            if (this.r || l(x) != -1) {
                                pm.i3(fpfVar, ViewConfiguration.getLongPressTimeout());
                            }
                            invalidate();
                            return true;
                        }
                    }
                    float f2 = M;
                    if (h - f2 <= x && x <= Math.min(h + f2, h3) && z) {
                        ipf ipfVar2 = this.U;
                        if (ipfVar2 != null) {
                            ((vz0) ipfVar2).c(0);
                        }
                        this.h = true;
                        this.w = x - h;
                    } else if (h3 - f2 <= x && x <= f2 + h3 && z) {
                        ipf ipfVar3 = this.U;
                        if (ipfVar3 != null) {
                            ((vz0) ipfVar3).c(1);
                        }
                        this.n = true;
                        this.w = x - h3;
                    } else if (h <= x && x <= h3 && z) {
                        ipf ipfVar4 = this.U;
                        if (ipfVar4 != null) {
                            ((vz0) ipfVar4).c(2);
                        }
                        this.r = true;
                        float k = k();
                        float j = k <= 0.0f ? 0.0f : (((x - j()) / k) - (hzeVar.f * hzeVar.c.c)) / hzeVar.a();
                        this.s = j;
                        ipf ipfVar5 = this.U;
                        if (ipfVar5 != null) {
                            ((vz0) ipfVar5).m(j);
                        }
                        this.w = 0.0f;
                    }
                    this.y = x;
                    this.x = x;
                    this.H = this.s;
                    s4fVar.c();
                    this.J = false;
                    pm.r(fpfVar);
                    if (this.r) {
                    }
                    pm.i3(fpfVar, ViewConfiguration.getLongPressTimeout());
                    invalidate();
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                pm.r(fpfVar);
                if (!hzeVar.d && this.J && ((this.h || this.n) && !rd7.g1().getBoolean("timelinePrecisionTipShown", false))) {
                    hze.c();
                    s4fVar.j(h(this.h ? this.d : this.e), pm.M(2.0f), md6.M0(2131743487, null));
                }
                View view = hzeVar.a;
                if (hzeVar.d) {
                    hzeVar.d = false;
                    if (hzeVar.j) {
                        hzeVar.j = false;
                        view.removeCallbacks(hzeVar.r);
                    }
                    view.invalidate();
                }
                s4fVar.b();
                this.J = false;
                if (this.h) {
                    ipf ipfVar6 = this.U;
                    if (ipfVar6 != null) {
                        ((vz0) ipfVar6).d(0);
                    }
                    this.h = false;
                    return true;
                }
                if (this.n) {
                    ipf ipfVar7 = this.U;
                    if (ipfVar7 != null) {
                        ((vz0) ipfVar7).d(1);
                    }
                    this.n = false;
                    return true;
                }
                if (this.r) {
                    ipf ipfVar8 = this.U;
                    if (ipfVar8 != null) {
                        ((vz0) ipfVar8).d(2);
                    }
                    this.r = false;
                }
            } else if (motionEvent.getAction() == 2) {
                boolean z2 = x != this.y;
                this.y = x;
                if (!hzeVar.d && Math.abs(x - this.x) > pm.e) {
                    pm.r(fpfVar);
                    this.J = true;
                }
                if (hzeVar.d) {
                    hzeVar.f(x, j(), k());
                }
                if (b(x)) {
                    f();
                    hzeVar.d(e(), z2);
                    m();
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public void setDelegate(ipf ipfVar) {
        this.U = ipfVar;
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
        ipf ipfVar = this.U;
        if (ipfVar != null) {
            ((vz0) ipfVar).c(1);
        }
        ipf ipfVar2 = this.U;
        if (ipfVar2 != null) {
            ((vz0) ipfVar2).n(this.e);
        }
        ipf ipfVar3 = this.U;
        if (ipfVar3 != null) {
            ((vz0) ipfVar3).d(1);
        }
        invalidate();
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.P.h(viewGroup);
    }
}
