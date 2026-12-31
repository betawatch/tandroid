// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class rl2 extends FrameLayout implements vx5 {
    public final ol2 A0;
    public final int H;
    public final LinearGradient I;
    public final Matrix J;
    public final nn0 K;
    public final ol2 L;
    public final un M;
    public final un[] N;
    public final un O;
    public final float[] P;
    public final float[] Q;
    public Object R;
    public Object S;
    public final RectF T;
    private final Path U;
    public Drawable V;
    public boolean W;
    public final FrameLayout a;
    public Runnable a0;
    public final j63 b;
    public boolean b0;
    public final m39 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public il2 f;
    public float f0;
    public float g0;
    public final ArrayList h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public ql2 k0;
    public ql2 l0;
    public ol2 m0;
    public final ArrayList n;
    public ql2 n0;
    public boolean o0;
    public Runnable p0;
    public Runnable q0;
    public ql2 r;
    public boolean r0;
    public ql2 s;
    public long s0;
    public boolean t0;
    public boolean u0;
    public oze v0;
    public final Paint w;
    public ur8 w0;
    private final Path x;
    public boolean x0;
    public final float[] y;
    public long y0;
    public boolean z0;

    public rl2(Activity activity, nn0 nn0Var, FrameLayout frameLayout, j63 j63Var) {
        super(activity);
        this.c = new m39(new ol2(this, (byte) 1));
        this.f = new il2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.L = new ol2(this, (byte) 2);
        t43 t43Var = t43.h;
        this.M = new un(this, 0L, 320L, t43Var);
        this.N = new un[]{new un(this, 0L, 320L, t43Var), new un(this, 0L, 320L, t43Var), new un(this, 0L, 320L, t43Var), new un(this, 0L, 320L, t43Var), new un(this, 0L, 320L, t43Var)};
        this.O = new un(this, 0L, 320L, t43Var);
        this.P = new float[5];
        this.Q = new float[5];
        this.T = new RectF();
        this.U = new Path();
        this.W = true;
        this.u0 = true;
        this.x0 = true;
        this.A0 = new ol2(this, (byte) 3);
        this.K = nn0Var;
        this.a = frameLayout;
        this.b = j63Var;
        setBackgroundColor(-14737633);
        ql2 ql2Var = new ql2(this);
        ql2Var.b((hl2) this.f.e.get(0), false);
        ql2Var.m = true;
        if (this.o0) {
            ql2Var.c.H();
        }
        arrayList.add(ql2Var);
        this.r = ql2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(pm.M(8.0f));
        int M = pm.M(300.0f);
        this.H = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        paint.setShader(linearGradient);
        setWillNotDraw(false);
    }

    public static void e(Canvas canvas, Drawable drawable, RectF rectF, float f) {
        if (drawable == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float max = Math.max(rectF.width() / intrinsicWidth, rectF.height() / intrinsicHeight);
        canvas.save();
        canvas.translate(rectF.centerX(), rectF.centerY());
        canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
        canvas.scale(max, max);
        canvas.translate((-intrinsicWidth) / 2.0f, (-intrinsicHeight) / 2.0f);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        if (f > 0.0f) {
            canvas.drawColor(ave.q1(drawable.getAlpha() * f, -16777216));
        }
        canvas.restore();
    }

    public final boolean a() {
        if (this.k0 == null) {
            return false;
        }
        this.k0 = null;
        this.i0 = false;
        invalidate();
        ol2 ol2Var = this.m0;
        if (ol2Var == null) {
            return true;
        }
        pm.r(ol2Var);
        this.m0 = null;
        return true;
    }

    public final void b() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ql2) obj).a(null);
        }
        q();
    }

    @Override // vx5
    public final void c(RectF rectF) {
        ql2 ql2Var = this.n0;
        if (ql2Var == null) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            return;
        }
        hl2 hl2Var = ql2Var.h;
        il2 il2Var = hl2Var.a;
        int i = hl2Var.b;
        int i2 = hl2Var.c;
        float f = il2Var.c;
        float f2 = this.N[i2].f(false, il2Var.d[i2]);
        rectF.set((getMeasuredWidth() / f2) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / f2) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
    }

    @Override // vx5
    public final void d(Canvas canvas, float f) {
        ql2 ql2Var = this.n0;
        if (ql2Var != null) {
            hl2 hl2Var = ql2Var.h;
            il2 il2Var = hl2Var.a;
            int i = hl2Var.b;
            int i2 = hl2Var.c;
            float f2 = il2Var.c;
            float f3 = this.N[i2].f(false, il2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / f3) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / f3) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.T;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            f(canvas, rectF, this.n0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        double d;
        float[] fArr;
        float[] fArr2;
        float f;
        ArrayList arrayList;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        nn0 nn0Var;
        ql2 ql2Var;
        int i;
        if (this.R == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            canvas2 = canvas;
        } else {
            RenderNode h = jn0.h(this.R);
            h.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = h.beginRecording();
        }
        super.dispatchDraw(canvas2);
        boolean i2 = i();
        un unVar = this.M;
        un[] unVarArr = this.N;
        float f5 = 0.0f;
        if (!i2 && !this.j0 && !this.i0) {
            float f6 = unVar.c;
            il2 il2Var = this.f;
            if (f6 == il2Var.c && unVarArr[0].c == il2Var.d[0]) {
                m39 m39Var = this.c;
                if (!m39Var.b && m39Var.d.c <= 0.0f) {
                    setCameraNeedsBlur(false);
                    h(canvas);
                    return;
                }
            }
        }
        if (this.r0) {
            setCameraNeedsBlur(false);
        }
        canvas2.drawColor(-14737633);
        float e = this.O.e(this.i0);
        float f7 = unVar.f(false, this.f.c);
        int i3 = 0;
        while (true) {
            double d2 = i3;
            d = f7;
            double ceil = Math.ceil(d);
            fArr = this.Q;
            fArr2 = this.P;
            if (d2 >= ceil) {
                break;
            }
            fArr2[i3] = getMeasuredWidth();
            fArr[i3] = 0.0f;
            i3++;
        }
        int i4 = this.f.c;
        while (true) {
            f = 1.0f;
            if (i4 >= unVarArr.length) {
                break;
            }
            unVarArr[i4].f(false, 1.0f);
            i4++;
        }
        int i5 = 0;
        boolean z = false;
        float f8 = 0.0f;
        while (true) {
            arrayList = this.h;
            f2 = f;
            int size = arrayList.size();
            f3 = f5;
            rectF = this.T;
            if (i5 >= size) {
                break;
            }
            ql2 ql2Var2 = (ql2) arrayList.get(i5);
            hl2 hl2Var = ql2Var2.h;
            int i6 = hl2Var.c;
            float f9 = e;
            int i7 = hl2Var.b;
            float f10 = f7;
            un[] unVarArr2 = unVarArr;
            float f11 = unVarArr[i6].f(false, hl2Var.a.d[i6]);
            if (this.j0 || this.i0) {
                i = i6;
                pm.Z1(ql2Var2.l, ql2Var2.j, ql2Var2.k, rectF);
            } else {
                i = i6;
                rectF.set((getMeasuredWidth() / f11) * i7, (getMeasuredHeight() / f10) * i6, (getMeasuredWidth() / f11) * (i7 + 1), (getMeasuredHeight() / f10) * (i + 1));
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f8 = Math.max(f8, rectF.bottom);
            if (f9 <= f3 || ql2Var2 != this.l0) {
                if (this.r0 && ql2Var2.d != null) {
                    z = true;
                }
                f(canvas2, rectF, ql2Var2);
            }
            i5++;
            f = f2;
            f5 = f3;
            e = f9;
            f7 = f10;
            unVarArr = unVarArr2;
        }
        float f12 = e;
        float f13 = f7;
        un[] unVarArr3 = unVarArr;
        int i8 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i8 >= arrayList2.size()) {
                break;
            }
            ql2 ql2Var3 = (ql2) arrayList2.get(i8);
            hl2 hl2Var2 = ql2Var3.h;
            int i9 = hl2Var2.c;
            int i10 = hl2Var2.b;
            int i11 = i8;
            float f14 = unVarArr3[i9].f(false, i9 >= this.f.d.length ? f2 : r13[i9]);
            rectF.set((getMeasuredWidth() / f14) * i10, (getMeasuredHeight() / f13) * i9, (getMeasuredWidth() / f14) * (i10 + 1), (i9 + 1) * (getMeasuredHeight() / f13));
            fArr2[i9] = Math.min(fArr2[i9], rectF.left);
            fArr[i9] = Math.max(fArr[i9], rectF.right);
            f8 = Math.max(f8, rectF.bottom);
            if (this.r0 && ql2Var3.d != null) {
                z = true;
            }
            f(canvas2, rectF, ql2Var3);
            i8 = i11 + 1;
        }
        if (this.i0) {
            f4 = f3;
        } else {
            int i12 = 0;
            while (i12 < Math.ceil(d)) {
                if (fArr2[i12] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f13) * i12, fArr2[i12], (getMeasuredHeight() / f13) * (i12 + 1));
                    f(canvas2, rectF, null);
                }
                if (fArr[i12] < getMeasuredWidth()) {
                    rectF.set(fArr[i12], (getMeasuredHeight() / f13) * i12, getMeasuredWidth(), (getMeasuredHeight() / f13) * (i12 + 1));
                    f(canvas2, rectF, null);
                }
                i12++;
                f3 = 0.0f;
            }
            if (f8 < getMeasuredHeight()) {
                f4 = 0.0f;
                rectF.set(0.0f, f8, getMeasuredWidth(), getMeasuredHeight());
                f(canvas2, rectF, null);
            } else {
                f4 = 0.0f;
            }
        }
        if (f12 > f4 && (ql2Var = this.l0) != null) {
            hl2 hl2Var3 = ql2Var.h;
            int i13 = hl2Var3.c;
            int i14 = hl2Var3.b;
            float f15 = unVarArr3[i13].f(false, this.f.d[i13]);
            if (this.i0) {
                pm.Z1(ql2Var.l, ql2Var.j, ql2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / f15) * i14, (getMeasuredHeight() / f13) * i13, (getMeasuredWidth() / f15) * (i14 + 1), (getMeasuredHeight() / f13) * (i13 + 1));
            }
            canvas2.save();
            canvas2.translate(pm.V1(this.e0, this.g0, ql2Var.l) * f12, pm.V1(this.f0, this.h0, ql2Var.l) * f12);
            f(canvas2, rectF, ql2Var);
            canvas2.restore();
        }
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            ql2 ql2Var4 = (ql2) arrayList.get(i15);
            hl2 hl2Var4 = ql2Var4.h;
            float f16 = ql2Var4.b.f(false, 0.0f);
            if (f16 > 0.0f) {
                int i16 = hl2Var4.c;
                int i17 = hl2Var4.c;
                int i18 = hl2Var4.b;
                float f17 = unVarArr3[i16].f(false, hl2Var4.a.d[i16]);
                if (this.j0 || this.i0) {
                    pm.Z1(ql2Var4.l, ql2Var4.j, ql2Var4.k, rectF);
                } else {
                    rectF.set((getMeasuredWidth() / f17) * i18, (getMeasuredHeight() / f13) * i17, (getMeasuredWidth() / f17) * (i18 + 1), (getMeasuredHeight() / f13) * (i17 + 1));
                }
                RectF rectF2 = pm.P;
                rectF2.set(rectF);
                rectF2.inset(pm.M(4.0f), pm.M(4.0f));
                Matrix matrix = this.J;
                matrix.reset();
                float f18 = rectF.left;
                int i19 = this.H;
                matrix.postTranslate(pm.V1(((float) Math.sqrt((i19 * i19) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - f16) + f18, 0.0f);
                matrix.postRotate(-25.0f);
                this.I.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(ws7.d4);
                this.x.rewind();
                hl2 hl2Var5 = ql2Var4.h;
                float M = (hl2Var5.b == 0 && hl2Var5.c == 0) ? pm.M(8.0f) : 0.0f;
                float[] fArr3 = this.y;
                fArr3[1] = M;
                fArr3[0] = M;
                hl2 hl2Var6 = ql2Var4.h;
                float M2 = (hl2Var6.b == hl2Var6.a.b + (-1) && hl2Var6.c == 0) ? pm.M(8.0f) : 0.0f;
                fArr3[2] = M2;
                fArr3[1] = M2;
                hl2 hl2Var7 = ql2Var4.h;
                int i20 = hl2Var7.b;
                il2 il2Var2 = hl2Var7.a;
                float M3 = (i20 == il2Var2.b + (-1) && hl2Var7.c == il2Var2.c + (-1)) ? pm.M(8.0f) : 0.0f;
                fArr3[4] = M3;
                fArr3[3] = M3;
                hl2 hl2Var8 = ql2Var4.h;
                float M4 = (hl2Var8.b == 0 && hl2Var8.c == hl2Var8.a.c + (-1)) ? pm.M(8.0f) : 0.0f;
                fArr3[6] = M4;
                fArr3[5] = M4;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                canvas2.drawPath(this.x, paint);
            }
        }
        if (z && (nn0Var = this.K) != null) {
            nn0Var.d();
        }
        h(canvas);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0239, code lost:
    
        if (a() != false) goto L83;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ArrayList arrayList;
        un[] unVarArr;
        RectF rectF;
        boolean z;
        ql2 ql2Var;
        ol2 ol2Var;
        if (!i() || this.r0) {
            a();
            return false;
        }
        boolean z2 = true;
        if (motionEvent.getPointerCount() > 1) {
            a();
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        un unVar = this.M;
        float f = unVar.c;
        int i = 0;
        while (true) {
            arrayList = this.h;
            int size = arrayList.size();
            unVarArr = this.N;
            rectF = this.T;
            if (i >= size) {
                z = z2;
                ql2Var = null;
                break;
            }
            ql2Var = (ql2) arrayList.get(i);
            hl2 hl2Var = ql2Var.h;
            int i2 = hl2Var.c;
            int i3 = hl2Var.b;
            float f2 = unVarArr[i2].c;
            z = z2;
            rectF.set((getMeasuredWidth() / f2) * i3, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / f2) * (i3 + 1), (getMeasuredHeight() / f) * (i2 + 1));
            if (rectF.contains(x, y)) {
                break;
            }
            i++;
            z2 = z;
        }
        if (motionEvent.getAction() == 0) {
            this.c0 = motionEvent.getX();
            this.d0 = motionEvent.getY();
            byte b = 0;
            this.i0 = false;
            this.g0 = 0.0f;
            this.e0 = 0.0f;
            this.h0 = 0.0f;
            this.f0 = 0.0f;
            this.k0 = ql2Var;
            if (ql2Var != null) {
                ol2 ol2Var2 = new ol2(this, b);
                this.m0 = ol2Var2;
                pm.i3(ol2Var2, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 2) {
            if (n3i.a(motionEvent.getX(), motionEvent.getY(), this.c0, this.d0) > pm.e * 1.2f && (ol2Var = this.m0) != null) {
                pm.r(ol2Var);
                this.m0 = null;
            }
            if (!this.i0 && getFilledProgress() >= 1.0f && this.k0 != null && ql2Var != null && n3i.a(motionEvent.getX(), motionEvent.getY(), this.c0, this.d0) > pm.e * 1.2f) {
                this.i0 = z;
                this.l0 = this.k0;
                this.g0 = 0.0f;
                this.e0 = 0.0f;
                this.h0 = 0.0f;
                this.f0 = 0.0f;
                invalidate();
                ol2 ol2Var3 = this.m0;
                if (ol2Var3 != null) {
                    pm.r(ol2Var3);
                    this.m0 = null;
                }
            } else if (this.i0 && this.l0 != null) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float f3 = unVar.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    hl2 hl2Var2 = ((ql2) arrayList.get(i4)).h;
                    int i5 = hl2Var2.c;
                    int i6 = hl2Var2.b;
                    float f4 = unVarArr[i5].c;
                    rectF.set((getMeasuredWidth() / f4) * i6, (getMeasuredHeight() / f3) * i5, (getMeasuredWidth() / f4) * (i6 + 1), (getMeasuredHeight() / f3) * (i5 + 1));
                    if (rectF.contains(x2, y2)) {
                        break;
                    }
                    i4++;
                }
                int indexOf = arrayList.indexOf(this.l0);
                if (i4 >= 0 && indexOf >= 0 && i4 != indexOf) {
                    Collections.swap(arrayList, indexOf, i4);
                    o(this.f);
                    this.j0 = true;
                    invalidate();
                    float f5 = this.f.c;
                    hl2 hl2Var3 = this.l0.h;
                    int i7 = hl2Var3.c;
                    int i8 = hl2Var3.b;
                    float f6 = unVarArr[i7].c;
                    rectF.set((getMeasuredWidth() / f6) * i8, (getMeasuredHeight() / f5) * i7, (getMeasuredWidth() / f6) * (i8 + 1), (getMeasuredHeight() / f5) * (i7 + 1));
                    this.e0 = this.g0;
                    this.f0 = this.h0;
                    this.c0 = rectF.centerX();
                    this.d0 = rectF.centerY();
                }
                this.g0 = motionEvent.getX() - this.c0;
                this.h0 = motionEvent.getY() - this.d0;
                invalidate();
            } else if (this.k0 != ql2Var) {
                this.k0 = null;
                ol2 ol2Var4 = this.m0;
                if (ol2Var4 != null) {
                    pm.r(ol2Var4);
                    this.m0 = null;
                    return true;
                }
            }
        } else {
            boolean z3 = z;
            if (motionEvent.getAction() == z3) {
                if (this.k0 != null) {
                    this.k0 = null;
                    this.i0 = false;
                    invalidate();
                    ol2 ol2Var5 = this.m0;
                    if (ol2Var5 == null) {
                        return z3;
                    }
                    pm.r(ol2Var5);
                    this.m0 = null;
                    return z3;
                }
            } else if (motionEvent.getAction() == 3) {
            }
        }
        return this.k0 != null || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d && pm.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0094, code lost:
    
        if (r10.m == false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas, RectF rectF, ql2 ql2Var) {
        boolean z;
        ImageView imageView;
        CameraView cameraView;
        if (pm.n0 && ql2Var == this.n0) {
            return;
        }
        if (ql2Var == this.l0) {
            un unVar = this.O;
            if (unVar.c > 0.0f) {
                canvas.save();
                this.U.rewind();
                RectF rectF2 = pm.P;
                rectF2.set(rectF);
                rectF2.inset(pm.M(10.0f) * unVar.c, pm.M(10.0f) * unVar.c);
                float M = pm.M(12.0f) * unVar.c;
                this.U.addRoundRect(rectF2, M, M, Path.Direction.CW);
                canvas.clipPath(this.U);
                z = true;
                if (ql2Var != null) {
                    ImageReceiver imageReceiver = ql2Var.c;
                    if (ql2Var.n != null) {
                        TextureView textureView = ql2Var.e;
                        if (textureView == null || !ql2Var.f) {
                            imageReceiver.g0(rectF.left, rectF.top, rectF.width(), rectF.height());
                            if (!imageReceiver.g(canvas)) {
                                CameraView cameraView2 = this.d;
                                if (cameraView2 == null && this.W) {
                                    e(canvas, this.V, rectF, 0.0f);
                                } else {
                                    g(0.0f, canvas, rectF, cameraView2);
                                }
                            }
                        } else {
                            g(0.0f, canvas, rectF, textureView);
                        }
                        if (z) {
                            return;
                        }
                        canvas.restore();
                        return;
                    }
                }
                if (!pm.n0) {
                    setCameraNeedsBlur(!this.r0);
                    if (this.e == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
                        g(0.75f, canvas, rectF, this.d);
                    } else {
                        RenderNode h = jn0.h(this.e);
                        float max = Math.max(rectF.width() / h.getWidth(), rectF.height() / h.getHeight());
                        canvas.save();
                        canvas.translate(rectF.left, rectF.top);
                        canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                        canvas.scale(max, max);
                        canvas.drawRenderNode(h);
                        canvas.drawColor(1677721600);
                        canvas.restore();
                    }
                    CameraView cameraView3 = this.d;
                    if (cameraView3 != null && (imageView = cameraView3.blurredStubView) != null && imageView.getVisibility() == 0 && this.d.blurredStubView.getAlpha() > 0.0f) {
                        g(0.4f, canvas, rectF, this.d.blurredStubView);
                    }
                    if (z) {
                    }
                }
                cameraView = this.d;
                if (cameraView == null || !this.W) {
                    g((ql2Var == null && ql2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
                } else {
                    e(canvas, this.V, rectF, (ql2Var == null || !ql2Var.m) ? 0.4f : 0.0f);
                }
                if (z) {
                }
            }
        }
        z = false;
        if (ql2Var != null) {
        }
        if (!pm.n0) {
        }
        cameraView = this.d;
        if (cameraView == null) {
        }
        g((ql2Var == null && ql2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
        if (z) {
        }
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        m39 m39Var;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (pm.n0) {
                TextureView textureView = view instanceof TextureView ? (TextureView) view : view instanceof CameraView ? ((CameraView) view).getTextureView() : null;
                if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                    canvas.scale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
            } else {
                view.draw(canvas);
            }
            if (f > 0.0f) {
                canvas.drawColor(ave.q1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view != this.d || (m39Var = this.c) == null) {
                return;
            }
            m39Var.a(canvas, rectF);
        }
    }

    public Object getBlurRenderNode() {
        Shader.TileMode tileMode;
        if (this.R == null && Build.VERSION.SDK_INT >= 31) {
            this.R = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.S = renderNode;
            float M = pm.M(32.0f);
            float M2 = pm.M(32.0f);
            tileMode = Shader.TileMode.DECAL;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(M, M2, tileMode));
        }
        return this.S;
    }

    public ArrayList<bbb> getContent() {
        ArrayList<bbb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            bbb bbbVar = ((ql2) obj).n;
            if (bbbVar != null) {
                arrayList.add(bbbVar);
            }
        }
        return arrayList;
    }

    public ql2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        ql2 mainPart;
        bbb bbbVar;
        if (!this.r0 || (mainPart = getMainPart()) == null || (bbbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((long) ((bbbVar.W - bbbVar.V) * bbbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return i2;
            }
            if (((ql2) arrayList.get(i)).n != null) {
                i2++;
            }
            i++;
        }
    }

    public float getFilledProgress() {
        return getFilledCount() / getTotalCount();
    }

    public il2 getLayout() {
        return this.f;
    }

    public ql2 getMainPart() {
        ql2 ql2Var = null;
        if (!this.r0) {
            return null;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ql2 ql2Var2 = (ql2) obj;
            bbb bbbVar = ql2Var2.n;
            if (bbbVar != null && bbbVar.K) {
                long j2 = bbbVar.h0;
                bx bxVar = ql2Var2.d;
                if (bxVar != null && bxVar.getDuration() > 0) {
                    j2 = ql2Var2.d.getDuration();
                }
                if (j2 > j) {
                    ql2Var = ql2Var2;
                    j = j2;
                }
            }
        }
        return ql2Var;
    }

    public ql2 getNext() {
        return this.s;
    }

    public ArrayList<Integer> getOrder() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.h;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            i = zo6.h(((ql2) arrayList2.get(i)).a, i, 1, arrayList);
        }
    }

    public long getPosition() {
        if (!this.r0) {
            return 0L;
        }
        if (!this.u0) {
            return this.y0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.s0;
        if (j > getDuration()) {
            this.s0 = currentTimeMillis - (j % getDuration());
        }
        return j;
    }

    public long getPositionWithOffset() {
        long j = 0;
        if (!this.r0) {
            return 0L;
        }
        getPosition();
        ql2 mainPart = getMainPart();
        if (mainPart != null) {
            bbb bbbVar = mainPart.n;
            j = bbbVar.X + ((long) (bbbVar.V * bbbVar.h0));
        }
        return getPosition() + j;
    }

    public int getTotalCount() {
        return this.h.size();
    }

    public final void h(Canvas canvas) {
        if (this.R == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        RenderNode h = jn0.h(this.R);
        h.endRecording();
        canvas.drawRenderNode(h);
        Object obj = this.S;
        if (obj != null) {
            RenderNode h2 = jn0.h(obj);
            h2.setPosition(0, 0, getWidth(), getHeight());
            h2.beginRecording().drawRenderNode(h);
            h2.endRecording();
        }
    }

    public final boolean i() {
        return this.f.e.size() > 1;
    }

    public final void j(RectF rectF, hl2 hl2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = pm.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        int[] iArr = hl2Var.a.d;
        int i = hl2Var.c;
        float f = measuredWidth / iArr[i];
        float f2 = measuredHeight / r1.c;
        rectF.set(hl2Var.b * f, i * f2, f * (r6 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, hl2 hl2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = pm.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, hl2Var);
        float f = rectF.left;
        boolean z = f <= 0.0f;
        float f2 = rectF.top;
        boolean z2 = f2 <= 0.0f;
        float f3 = measuredWidth;
        boolean z3 = rectF.right >= f3;
        float f4 = measuredHeight;
        boolean z4 = rectF.bottom >= f4;
        if (z && z3 && !z2 && !z4) {
            rectF.offset(0.0f, f4 - f2);
            return;
        }
        if (z2 && z4 && !z && !z3) {
            rectF.offset(0.0f, f3 - f);
            return;
        }
        if (z3 && !z) {
            rectF.offset(rectF.width(), 0.0f);
        }
        if (!z4 || z2) {
            return;
        }
        rectF.offset(0.0f, rectF.height());
    }

    public final boolean l(bbb bbbVar) {
        if (bbbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                bbb bbbVar2 = ((ql2) obj).n;
                if (bbbVar2 != null && bbbVar2.K && bbbVar2.P > 0.0f) {
                    bbbVar.P = 0.0f;
                    break;
                }
            }
        }
        ql2 ql2Var = this.r;
        if (ql2Var != null) {
            ql2Var.a(bbbVar);
        }
        q();
        requestLayout();
        return this.r == null;
    }

    public final void m(long j, boolean z) {
        if (this.r0) {
            long k = Utilities.k(j, getDuration(), 0L);
            if (!this.u0) {
                this.y0 = k;
            }
            this.s0 = System.currentTimeMillis() - k;
            this.t0 = z;
            if (this.r0) {
                ol2 ol2Var = this.A0;
                pm.r(ol2Var);
                ol2Var.run();
            }
        }
    }

    public final void n(bbb bbbVar) {
        if (bbbVar == null || bbbVar.T == null) {
            b();
            return;
        }
        o(bbbVar.S);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            ((ql2) arrayList.get(i)).a((bbb) bbbVar.T.get(i));
            i++;
        }
    }

    public final void o(il2 il2Var) {
        if (il2Var == null) {
            il2Var = new il2(".");
        }
        ArrayList arrayList = il2Var.e;
        this.f = il2Var;
        ol2 ol2Var = this.L;
        pm.r(ol2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i >= Math.max(size, arrayList2.size())) {
                q();
                invalidate();
                pm.i3(ol2Var, 360L);
                return;
            }
            hl2 hl2Var = i < arrayList.size() ? (hl2) arrayList.get(i) : null;
            ql2 ql2Var = i < arrayList2.size() ? (ql2) arrayList2.get(i) : null;
            if (ql2Var == null && hl2Var != null) {
                ql2 ql2Var2 = new ql2(this);
                if (this.o0) {
                    ql2Var2.c.H();
                }
                ql2Var2.b(hl2Var, true);
                arrayList2.add(ql2Var2);
            } else if (hl2Var != null) {
                ql2Var.b(hl2Var, true);
            } else if (ql2Var != null) {
                this.n.add(ql2Var);
                arrayList2.remove(ql2Var);
                ql2Var.b(null, true);
                i--;
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                this.o0 = true;
                return;
            } else {
                ((ql2) arrayList.get(i)).c.H();
                i++;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                this.o0 = false;
                pm.r(this.A0);
                return;
            } else {
                ((ql2) arrayList.get(i)).c.J();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ql2 ql2Var;
        bbb bbbVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else {
                int i6 = 0;
                while (true) {
                    ArrayList arrayList = this.h;
                    if (i6 >= arrayList.size()) {
                        ql2Var = null;
                        break;
                    } else {
                        if (childAt == ((ql2) arrayList.get(i6)).e) {
                            ql2Var = (ql2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    }
                }
                if (ql2Var == null || (bbbVar = ql2Var.n) == null || (i3 = bbbVar.k0) <= 0 || (i4 = bbbVar.l0) <= 0) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                } else {
                    if (bbbVar.Q % 90 == 1) {
                        i4 = i3;
                        i3 = i4;
                    }
                    float f = i3;
                    float f2 = i4;
                    float min = Math.min(1.0f, Math.max(f / size, f2 / size2));
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (f * min), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (f2 * min), TLObject.FLAG_30));
                }
            }
        }
    }

    public final void p() {
        CameraView cameraView = this.d;
        boolean z = cameraView != null && this.b0;
        if (z == (this.e != null)) {
            return;
        }
        if (z) {
            this.e = cameraView.getBlurRenderNode();
        } else {
            this.e = null;
        }
    }

    public final void q() {
        ArrayList arrayList;
        this.r = null;
        this.s = null;
        int i = 0;
        while (true) {
            arrayList = this.h;
            if (i >= arrayList.size()) {
                break;
            }
            ql2 ql2Var = (ql2) arrayList.get(i);
            if (ql2Var.n == null) {
                if (this.r != null) {
                    this.s = ql2Var;
                    break;
                }
                this.r = ql2Var;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ql2 ql2Var2 = (ql2) arrayList.get(i2);
            ql2Var2.m = ql2Var2 == this.r;
        }
    }

    public void setCameraNeedsBlur(boolean z) {
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        p();
    }

    public void setCameraThumb(Drawable drawable) {
        this.V = drawable;
        invalidate();
    }

    public void setCameraThumbVisible(boolean z) {
        this.W = z;
        invalidate();
    }

    public void setCameraView(CameraView cameraView) {
        CameraView cameraView2 = this.d;
        byte b = 1;
        if (cameraView2 != cameraView && cameraView2 != null) {
            cameraView2.unlistenDraw(new ol2(this, b));
            pm.F2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, g2i.e(-1, -1, ws7.D1));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new ol2(this, b));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new ol2(this, b));
        }
        p();
        invalidate();
    }

    public void setCancelGestures(Runnable runnable) {
        this.p0 = runnable;
    }

    public void setMuted(boolean z) {
        if (this.z0 == z) {
            return;
        }
        this.z0 = z;
    }

    public void setOnCameraThumbClick(Runnable runnable) {
        this.a0 = runnable;
    }

    public void setPlaying(boolean z) {
        boolean z2 = this.x0;
        this.x0 = true;
        if (this.u0 != z) {
            this.u0 = z;
            if (!z) {
                this.y0 = getPosition();
            } else if (z2) {
                m(this.y0, false);
            } else {
                this.t0 = false;
            }
            if (this.r0) {
                ol2 ol2Var = this.A0;
                pm.r(ol2Var);
                ol2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                nn0 nn0Var = this.K;
                if (nn0Var != null) {
                    nn0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((ql2) arrayList.get(i2)).a = i2;
                }
            }
            this.t0 = false;
            this.y0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ql2 ql2Var = (ql2) obj;
                bx bxVar = ql2Var.d;
                if (bxVar != null) {
                    bxVar.setAudioEnabled(z, true);
                    if (!z || this.u0) {
                        ql2Var.d.play();
                    } else {
                        ql2Var.d.pause();
                    }
                }
            }
            ol2 ol2Var = this.A0;
            pm.r(ol2Var);
            if (z) {
                this.s0 = System.currentTimeMillis();
                pm.i3(ol2Var, (long) (1000.0f / pm.r));
            }
        }
    }

    public void setPreviewView(ur8 ur8Var) {
        this.w0 = ur8Var;
    }

    public void setResetState(Runnable runnable) {
        this.q0 = runnable;
    }

    @Override // vx5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        of4.a(this, z);
    }

    public void setTimelineView(oze ozeVar) {
        this.v0 = ozeVar;
    }
}
