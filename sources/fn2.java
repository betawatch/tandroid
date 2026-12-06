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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class fn2 extends FrameLayout implements ry5 {
    public final int E;
    public final LinearGradient F;
    public final Matrix G;
    public final wm0 H;
    public final bn2 I;
    public final zm J;
    public final zm[] K;
    public final zm L;
    public final float[] M;
    public final float[] N;
    public Object O;
    public Object P;
    public final RectF Q;
    private final Path R;
    public Drawable S;
    public boolean T;
    public Runnable U;
    public boolean V;
    public float W;
    public final FrameLayout a;
    public float a0;
    public final b83 b;
    public float b0;
    public final q59 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public vm2 f;
    public boolean f0;
    public boolean g0;
    public final ArrayList h;
    public en2 h0;
    public en2 i0;
    public bn2 j0;
    public en2 k0;
    public boolean l0;
    public Runnable m0;
    public final ArrayList n;
    public Runnable n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public en2 r;
    public boolean r0;
    public en2 s;
    public e0c s0;
    public jt8 t0;
    public boolean u0;
    public long v0;
    public final Paint w;
    public boolean w0;
    private final Path x;
    public final bn2 x0;
    public final float[] y;

    public fn2(Activity activity, wm0 wm0Var, FrameLayout frameLayout, b83 b83Var) {
        super(activity);
        this.c = new q59(new bn2(this, (byte) 1));
        this.f = new vm2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.I = new bn2(this, (byte) 2);
        n63 n63Var = n63.h;
        this.J = new zm(this, 0L, 320L, n63Var);
        this.K = new zm[]{new zm(this, 0L, 320L, n63Var), new zm(this, 0L, 320L, n63Var), new zm(this, 0L, 320L, n63Var), new zm(this, 0L, 320L, n63Var), new zm(this, 0L, 320L, n63Var)};
        this.L = new zm(this, 0L, 320L, n63Var);
        this.M = new float[5];
        this.N = new float[5];
        this.Q = new RectF();
        this.R = new Path();
        this.T = true;
        this.r0 = true;
        this.u0 = true;
        this.x0 = new bn2(this, (byte) 3);
        this.H = wm0Var;
        this.a = frameLayout;
        this.b = b83Var;
        setBackgroundColor(-14737633);
        en2 en2Var = new en2(this);
        en2Var.b((um2) this.f.e.get(0), false);
        en2Var.m = true;
        if (this.l0) {
            en2Var.c.I();
        }
        arrayList.add(en2Var);
        this.r = en2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(ul.M(8.0f));
        int M = ul.M(300.0f);
        this.E = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
        paint.setShader(linearGradient);
        setWillNotDraw(false);
    }

    public static void c(Canvas canvas, Drawable drawable, RectF rectF, float f) {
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
            canvas.drawColor(svb.r1(drawable.getAlpha() * f, -16777216));
        }
        canvas.restore();
    }

    public final boolean a() {
        if (this.h0 == null) {
            return false;
        }
        this.h0 = null;
        this.f0 = false;
        invalidate();
        bn2 bn2Var = this.j0;
        if (bn2Var == null) {
            return true;
        }
        ul.r(bn2Var);
        this.j0 = null;
        return true;
    }

    public final void b() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((en2) obj).a(null);
        }
        q();
    }

    @Override // ry5
    public final void d(RectF rectF) {
        en2 en2Var = this.k0;
        if (en2Var == null) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            return;
        }
        um2 um2Var = en2Var.h;
        vm2 vm2Var = um2Var.a;
        int i = um2Var.b;
        int i2 = um2Var.c;
        float f = vm2Var.c;
        float e = this.K[i2].e(false, vm2Var.d[i2]);
        rectF.set((getMeasuredWidth() / e) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / e) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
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
        wm0 wm0Var;
        en2 en2Var;
        int i;
        if (this.O == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            canvas2 = canvas;
        } else {
            RenderNode f5 = un0.f(this.O);
            f5.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = f5.beginRecording();
        }
        super.dispatchDraw(canvas2);
        boolean i2 = i();
        zm zmVar = this.J;
        zm[] zmVarArr = this.K;
        float f6 = 0.0f;
        if (!i2 && !this.g0 && !this.f0) {
            float f7 = zmVar.c;
            vm2 vm2Var = this.f;
            if (f7 == vm2Var.c && zmVarArr[0].c == vm2Var.d[0]) {
                q59 q59Var = this.c;
                if (!q59Var.b && q59Var.d.c <= 0.0f) {
                    setCameraNeedsBlur(false);
                    h(canvas);
                    return;
                }
            }
        }
        if (this.o0) {
            setCameraNeedsBlur(false);
        }
        canvas2.drawColor(-14737633);
        float d2 = this.L.d(this.f0);
        float e = zmVar.e(false, this.f.c);
        int i3 = 0;
        while (true) {
            double d3 = i3;
            d = e;
            double ceil = Math.ceil(d);
            fArr = this.N;
            fArr2 = this.M;
            if (d3 >= ceil) {
                break;
            }
            fArr2[i3] = getMeasuredWidth();
            fArr[i3] = 0.0f;
            i3++;
        }
        int i4 = this.f.c;
        while (true) {
            f = 1.0f;
            if (i4 >= zmVarArr.length) {
                break;
            }
            zmVarArr[i4].e(false, 1.0f);
            i4++;
        }
        int i5 = 0;
        boolean z = false;
        float f8 = 0.0f;
        while (true) {
            arrayList = this.h;
            f2 = f;
            int size = arrayList.size();
            f3 = f6;
            rectF = this.Q;
            if (i5 >= size) {
                break;
            }
            en2 en2Var2 = (en2) arrayList.get(i5);
            um2 um2Var = en2Var2.h;
            int i6 = um2Var.c;
            float f9 = d2;
            int i7 = um2Var.b;
            float f10 = e;
            zm[] zmVarArr2 = zmVarArr;
            float e2 = zmVarArr[i6].e(false, um2Var.a.d[i6]);
            if (this.g0 || this.f0) {
                i = i6;
                ul.X1(en2Var2.l, en2Var2.j, en2Var2.k, rectF);
            } else {
                i = i6;
                rectF.set((getMeasuredWidth() / e2) * i7, (getMeasuredHeight() / f10) * i6, (getMeasuredWidth() / e2) * (i7 + 1), (getMeasuredHeight() / f10) * (i + 1));
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f8 = Math.max(f8, rectF.bottom);
            if (f9 <= f3 || en2Var2 != this.i0) {
                if (this.o0 && en2Var2.d != null) {
                    z = true;
                }
                f(canvas2, rectF, en2Var2);
            }
            i5++;
            f = f2;
            f6 = f3;
            d2 = f9;
            e = f10;
            zmVarArr = zmVarArr2;
        }
        float f11 = d2;
        float f12 = e;
        zm[] zmVarArr3 = zmVarArr;
        int i8 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i8 >= arrayList2.size()) {
                break;
            }
            en2 en2Var3 = (en2) arrayList2.get(i8);
            um2 um2Var2 = en2Var3.h;
            int i9 = um2Var2.c;
            int i10 = um2Var2.b;
            int i11 = i8;
            float e3 = zmVarArr3[i9].e(false, i9 >= this.f.d.length ? f2 : r13[i9]);
            rectF.set((getMeasuredWidth() / e3) * i10, (getMeasuredHeight() / f12) * i9, (getMeasuredWidth() / e3) * (i10 + 1), (i9 + 1) * (getMeasuredHeight() / f12));
            fArr2[i9] = Math.min(fArr2[i9], rectF.left);
            fArr[i9] = Math.max(fArr[i9], rectF.right);
            f8 = Math.max(f8, rectF.bottom);
            if (this.o0 && en2Var3.d != null) {
                z = true;
            }
            f(canvas2, rectF, en2Var3);
            i8 = i11 + 1;
        }
        if (this.f0) {
            f4 = f3;
        } else {
            int i12 = 0;
            while (i12 < Math.ceil(d)) {
                if (fArr2[i12] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f12) * i12, fArr2[i12], (getMeasuredHeight() / f12) * (i12 + 1));
                    f(canvas2, rectF, null);
                }
                if (fArr[i12] < getMeasuredWidth()) {
                    rectF.set(fArr[i12], (getMeasuredHeight() / f12) * i12, getMeasuredWidth(), (getMeasuredHeight() / f12) * (i12 + 1));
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
        if (f11 > f4 && (en2Var = this.i0) != null) {
            um2 um2Var3 = en2Var.h;
            int i13 = um2Var3.c;
            int i14 = um2Var3.b;
            float e4 = zmVarArr3[i13].e(false, this.f.d[i13]);
            if (this.f0) {
                ul.X1(en2Var.l, en2Var.j, en2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / e4) * i14, (getMeasuredHeight() / f12) * i13, (getMeasuredWidth() / e4) * (i14 + 1), (getMeasuredHeight() / f12) * (i13 + 1));
            }
            canvas2.save();
            canvas2.translate(ul.T1(this.b0, this.d0, en2Var.l) * f11, ul.T1(this.c0, this.e0, en2Var.l) * f11);
            f(canvas2, rectF, en2Var);
            canvas2.restore();
        }
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            en2 en2Var4 = (en2) arrayList.get(i15);
            um2 um2Var4 = en2Var4.h;
            float e5 = en2Var4.b.e(false, 0.0f);
            if (e5 > 0.0f) {
                int i16 = um2Var4.c;
                int i17 = um2Var4.c;
                int i18 = um2Var4.b;
                float e6 = zmVarArr3[i16].e(false, um2Var4.a.d[i16]);
                if (this.g0 || this.f0) {
                    ul.X1(en2Var4.l, en2Var4.j, en2Var4.k, rectF);
                } else {
                    rectF.set((getMeasuredWidth() / e6) * i18, (getMeasuredHeight() / f12) * i17, (getMeasuredWidth() / e6) * (i18 + 1), (getMeasuredHeight() / f12) * (i17 + 1));
                }
                RectF rectF2 = ul.P;
                rectF2.set(rectF);
                rectF2.inset(ul.M(4.0f), ul.M(4.0f));
                Matrix matrix = this.G;
                matrix.reset();
                float f13 = rectF.left;
                int i19 = this.E;
                matrix.postTranslate(ul.T1(((float) Math.sqrt((i19 * i19) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - e5) + f13, 0.0f);
                matrix.postRotate(-25.0f);
                this.F.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(yt7.d4);
                this.x.rewind();
                um2 um2Var5 = en2Var4.h;
                float M = (um2Var5.b == 0 && um2Var5.c == 0) ? ul.M(8.0f) : 0.0f;
                float[] fArr3 = this.y;
                fArr3[1] = M;
                fArr3[0] = M;
                um2 um2Var6 = en2Var4.h;
                float M2 = (um2Var6.b == um2Var6.a.b + (-1) && um2Var6.c == 0) ? ul.M(8.0f) : 0.0f;
                fArr3[2] = M2;
                fArr3[1] = M2;
                um2 um2Var7 = en2Var4.h;
                int i20 = um2Var7.b;
                vm2 vm2Var2 = um2Var7.a;
                float M3 = (i20 == vm2Var2.b + (-1) && um2Var7.c == vm2Var2.c + (-1)) ? ul.M(8.0f) : 0.0f;
                fArr3[4] = M3;
                fArr3[3] = M3;
                um2 um2Var8 = en2Var4.h;
                float M4 = (um2Var8.b == 0 && um2Var8.c == um2Var8.a.c + (-1)) ? ul.M(8.0f) : 0.0f;
                fArr3[6] = M4;
                fArr3[5] = M4;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                canvas2.drawPath(this.x, paint);
            }
        }
        if (z && (wm0Var = this.H) != null) {
            wm0Var.d();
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
        zm[] zmVarArr;
        RectF rectF;
        boolean z;
        en2 en2Var;
        bn2 bn2Var;
        if (!i() || this.o0) {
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
        zm zmVar = this.J;
        float f = zmVar.c;
        int i = 0;
        while (true) {
            arrayList = this.h;
            int size = arrayList.size();
            zmVarArr = this.K;
            rectF = this.Q;
            if (i >= size) {
                z = z2;
                en2Var = null;
                break;
            }
            en2Var = (en2) arrayList.get(i);
            um2 um2Var = en2Var.h;
            int i2 = um2Var.c;
            int i3 = um2Var.b;
            float f2 = zmVarArr[i2].c;
            z = z2;
            rectF.set((getMeasuredWidth() / f2) * i3, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / f2) * (i3 + 1), (getMeasuredHeight() / f) * (i2 + 1));
            if (rectF.contains(x, y)) {
                break;
            }
            i++;
            z2 = z;
        }
        if (motionEvent.getAction() == 0) {
            this.W = motionEvent.getX();
            this.a0 = motionEvent.getY();
            byte b = 0;
            this.f0 = false;
            this.d0 = 0.0f;
            this.b0 = 0.0f;
            this.e0 = 0.0f;
            this.c0 = 0.0f;
            this.h0 = en2Var;
            if (en2Var != null) {
                bn2 bn2Var2 = new bn2(this, b);
                this.j0 = bn2Var2;
                ul.f3(bn2Var2, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 2) {
            if (s1f.a(motionEvent.getX(), motionEvent.getY(), this.W, this.a0) > ul.e * 1.2f && (bn2Var = this.j0) != null) {
                ul.r(bn2Var);
                this.j0 = null;
            }
            if (!this.f0 && getFilledProgress() >= 1.0f && this.h0 != null && en2Var != null && s1f.a(motionEvent.getX(), motionEvent.getY(), this.W, this.a0) > ul.e * 1.2f) {
                this.f0 = z;
                this.i0 = this.h0;
                this.d0 = 0.0f;
                this.b0 = 0.0f;
                this.e0 = 0.0f;
                this.c0 = 0.0f;
                invalidate();
                bn2 bn2Var3 = this.j0;
                if (bn2Var3 != null) {
                    ul.r(bn2Var3);
                    this.j0 = null;
                }
            } else if (this.f0 && this.i0 != null) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float f3 = zmVar.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    um2 um2Var2 = ((en2) arrayList.get(i4)).h;
                    int i5 = um2Var2.c;
                    int i6 = um2Var2.b;
                    float f4 = zmVarArr[i5].c;
                    rectF.set((getMeasuredWidth() / f4) * i6, (getMeasuredHeight() / f3) * i5, (getMeasuredWidth() / f4) * (i6 + 1), (getMeasuredHeight() / f3) * (i5 + 1));
                    if (rectF.contains(x2, y2)) {
                        break;
                    }
                    i4++;
                }
                int indexOf = arrayList.indexOf(this.i0);
                if (i4 >= 0 && indexOf >= 0 && i4 != indexOf) {
                    Collections.swap(arrayList, indexOf, i4);
                    o(this.f);
                    this.g0 = true;
                    invalidate();
                    float f5 = this.f.c;
                    um2 um2Var3 = this.i0.h;
                    int i7 = um2Var3.c;
                    int i8 = um2Var3.b;
                    float f6 = zmVarArr[i7].c;
                    rectF.set((getMeasuredWidth() / f6) * i8, (getMeasuredHeight() / f5) * i7, (getMeasuredWidth() / f6) * (i8 + 1), (getMeasuredHeight() / f5) * (i7 + 1));
                    this.b0 = this.d0;
                    this.c0 = this.e0;
                    this.W = rectF.centerX();
                    this.a0 = rectF.centerY();
                }
                this.d0 = motionEvent.getX() - this.W;
                this.e0 = motionEvent.getY() - this.a0;
                invalidate();
            } else if (this.h0 != en2Var) {
                this.h0 = null;
                bn2 bn2Var4 = this.j0;
                if (bn2Var4 != null) {
                    ul.r(bn2Var4);
                    this.j0 = null;
                    return true;
                }
            }
        } else {
            boolean z3 = z;
            if (motionEvent.getAction() == z3) {
                if (this.h0 != null) {
                    this.h0 = null;
                    this.f0 = false;
                    invalidate();
                    bn2 bn2Var5 = this.j0;
                    if (bn2Var5 == null) {
                        return z3;
                    }
                    ul.r(bn2Var5);
                    this.j0 = null;
                    return z3;
                }
            } else if (motionEvent.getAction() == 3) {
            }
        }
        return this.h0 != null || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d && ul.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // ry5
    public final void e(Canvas canvas, float f) {
        en2 en2Var = this.k0;
        if (en2Var != null) {
            um2 um2Var = en2Var.h;
            vm2 vm2Var = um2Var.a;
            int i = um2Var.b;
            int i2 = um2Var.c;
            float f2 = vm2Var.c;
            float e = this.K[i2].e(false, vm2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / e) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / e) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.Q;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            f(canvas, rectF, this.k0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r10.m == false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas, RectF rectF, en2 en2Var) {
        boolean z;
        ImageView imageView;
        CameraView cameraView;
        if (ul.n0 && en2Var == this.k0) {
            return;
        }
        if (en2Var == this.i0) {
            zm zmVar = this.L;
            if (zmVar.c > 0.0f) {
                canvas.save();
                this.R.rewind();
                RectF rectF2 = ul.P;
                rectF2.set(rectF);
                rectF2.inset(ul.M(10.0f) * zmVar.c, ul.M(10.0f) * zmVar.c);
                float M = ul.M(12.0f) * zmVar.c;
                this.R.addRoundRect(rectF2, M, M, Path.Direction.CW);
                canvas.clipPath(this.R);
                z = true;
                if (en2Var != null) {
                    ImageReceiver imageReceiver = en2Var.c;
                    if (en2Var.n != null) {
                        TextureView textureView = en2Var.e;
                        if (textureView == null || !en2Var.f) {
                            imageReceiver.i0(rectF.left, rectF.top, rectF.width(), rectF.height());
                            if (!imageReceiver.h(canvas, null)) {
                                CameraView cameraView2 = this.d;
                                if (cameraView2 == null && this.T) {
                                    c(canvas, this.S, rectF, 0.0f);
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
                if (!ul.n0) {
                    setCameraNeedsBlur(!this.o0);
                    if (this.e == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
                        g(0.75f, canvas, rectF, this.d);
                    } else {
                        RenderNode f = un0.f(this.e);
                        float max = Math.max(rectF.width() / f.getWidth(), rectF.height() / f.getHeight());
                        canvas.save();
                        canvas.translate(rectF.left, rectF.top);
                        canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                        canvas.scale(max, max);
                        canvas.drawRenderNode(f);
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
                if (cameraView == null || !this.T) {
                    g((en2Var == null && en2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
                } else {
                    c(canvas, this.S, rectF, (en2Var == null || !en2Var.m) ? 0.4f : 0.0f);
                }
                if (z) {
                }
            }
        }
        z = false;
        if (en2Var != null) {
        }
        if (!ul.n0) {
        }
        cameraView = this.d;
        if (cameraView == null) {
        }
        g((en2Var == null && en2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
        if (z) {
        }
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        q59 q59Var;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (ul.n0) {
                TextureView textureView = view instanceof TextureView ? (TextureView) view : view instanceof CameraView ? ((CameraView) view).getTextureView() : null;
                if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                    canvas.scale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
            } else {
                view.draw(canvas);
            }
            if (f > 0.0f) {
                canvas.drawColor(svb.r1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view != this.d || (q59Var = this.c) == null) {
                return;
            }
            q59Var.a(canvas, rectF);
        }
    }

    public Object getBlurRenderNode() {
        Shader.TileMode tileMode;
        if (this.O == null && Build.VERSION.SDK_INT >= 31) {
            this.O = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.P = renderNode;
            float M = ul.M(32.0f);
            float M2 = ul.M(32.0f);
            tileMode = Shader.TileMode.DECAL;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(M, M2, tileMode));
        }
        return this.P;
    }

    public ArrayList<ufb> getContent() {
        ArrayList<ufb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ufb ufbVar = ((en2) obj).n;
            if (ufbVar != null) {
                arrayList.add(ufbVar);
            }
        }
        return arrayList;
    }

    public en2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        en2 mainPart;
        ufb ufbVar;
        if (!this.o0 || (mainPart = getMainPart()) == null || (ufbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((long) ((ufbVar.W - ufbVar.V) * ufbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return i2;
            }
            if (((en2) arrayList.get(i)).n != null) {
                i2++;
            }
            i++;
        }
    }

    public float getFilledProgress() {
        return getFilledCount() / getTotalCount();
    }

    public vm2 getLayout() {
        return this.f;
    }

    public en2 getMainPart() {
        en2 en2Var = null;
        if (!this.o0) {
            return null;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            en2 en2Var2 = (en2) obj;
            ufb ufbVar = en2Var2.n;
            if (ufbVar != null && ufbVar.K) {
                long j2 = ufbVar.h0;
                dn2 dn2Var = en2Var2.d;
                if (dn2Var != null && dn2Var.getDuration() > 0) {
                    j2 = en2Var2.d.getDuration();
                }
                if (j2 > j) {
                    en2Var = en2Var2;
                    j = j2;
                }
            }
        }
        return en2Var;
    }

    public en2 getNext() {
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
            i = xg4.g(((en2) arrayList2.get(i)).a, i, 1, arrayList);
        }
    }

    public long getPosition() {
        if (!this.o0) {
            return 0L;
        }
        if (!this.r0) {
            return this.v0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.p0;
        if (j > getDuration()) {
            this.p0 = currentTimeMillis - (j % getDuration());
        }
        return j;
    }

    public long getPositionWithOffset() {
        long j = 0;
        if (!this.o0) {
            return 0L;
        }
        getPosition();
        en2 mainPart = getMainPart();
        if (mainPart != null) {
            ufb ufbVar = mainPart.n;
            j = ufbVar.X + ((long) (ufbVar.V * ufbVar.h0));
        }
        return getPosition() + j;
    }

    public int getTotalCount() {
        return this.h.size();
    }

    public final void h(Canvas canvas) {
        if (this.O == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        RenderNode f = un0.f(this.O);
        f.endRecording();
        canvas.drawRenderNode(f);
        Object obj = this.P;
        if (obj != null) {
            RenderNode f2 = un0.f(obj);
            f2.setPosition(0, 0, getWidth(), getHeight());
            f2.beginRecording().drawRenderNode(f);
            f2.endRecording();
        }
    }

    public final boolean i() {
        return this.f.e.size() > 1;
    }

    public final void j(RectF rectF, um2 um2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = ul.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        int[] iArr = um2Var.a.d;
        int i = um2Var.c;
        float f = measuredWidth / iArr[i];
        float f2 = measuredHeight / r1.c;
        rectF.set(um2Var.b * f, i * f2, f * (r6 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, um2 um2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = ul.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, um2Var);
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

    public final boolean l(ufb ufbVar) {
        if (ufbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                ufb ufbVar2 = ((en2) obj).n;
                if (ufbVar2 != null && ufbVar2.K && ufbVar2.P > 0.0f) {
                    ufbVar.P = 0.0f;
                    break;
                }
            }
        }
        en2 en2Var = this.r;
        if (en2Var != null) {
            en2Var.a(ufbVar);
        }
        q();
        requestLayout();
        return this.r == null;
    }

    public final void m(long j, boolean z) {
        if (this.o0) {
            long k = Utilities.k(j, getDuration(), 0L);
            if (!this.r0) {
                this.v0 = k;
            }
            this.p0 = System.currentTimeMillis() - k;
            this.q0 = z;
            if (this.o0) {
                bn2 bn2Var = this.x0;
                ul.r(bn2Var);
                bn2Var.run();
            }
        }
    }

    public final void n(ufb ufbVar) {
        if (ufbVar == null || ufbVar.T == null) {
            b();
            return;
        }
        o(ufbVar.S);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            ((en2) arrayList.get(i)).a((ufb) ufbVar.T.get(i));
            i++;
        }
    }

    public final void o(vm2 vm2Var) {
        if (vm2Var == null) {
            vm2Var = new vm2(".");
        }
        ArrayList arrayList = vm2Var.e;
        this.f = vm2Var;
        bn2 bn2Var = this.I;
        ul.r(bn2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i >= Math.max(size, arrayList2.size())) {
                q();
                invalidate();
                ul.f3(bn2Var, 360L);
                return;
            }
            um2 um2Var = i < arrayList.size() ? (um2) arrayList.get(i) : null;
            en2 en2Var = i < arrayList2.size() ? (en2) arrayList2.get(i) : null;
            if (en2Var == null && um2Var != null) {
                en2 en2Var2 = new en2(this);
                if (this.l0) {
                    en2Var2.c.I();
                }
                en2Var2.b(um2Var, true);
                arrayList2.add(en2Var2);
            } else if (um2Var != null) {
                en2Var.b(um2Var, true);
            } else if (en2Var != null) {
                this.n.add(en2Var);
                arrayList2.remove(en2Var);
                en2Var.b(null, true);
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
                this.l0 = true;
                return;
            } else {
                ((en2) arrayList.get(i)).c.I();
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
                this.l0 = false;
                ul.r(this.x0);
                return;
            } else {
                ((en2) arrayList.get(i)).c.K();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        en2 en2Var;
        ufb ufbVar;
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
                        en2Var = null;
                        break;
                    } else {
                        if (childAt == ((en2) arrayList.get(i6)).e) {
                            en2Var = (en2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    }
                }
                if (en2Var == null || (ufbVar = en2Var.n) == null || (i3 = ufbVar.k0) <= 0 || (i4 = ufbVar.l0) <= 0) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                } else {
                    if (ufbVar.Q % 90 == 1) {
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
        boolean z = cameraView != null && this.V;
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
            en2 en2Var = (en2) arrayList.get(i);
            if (en2Var.n == null) {
                if (this.r != null) {
                    this.s = en2Var;
                    break;
                }
                this.r = en2Var;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            en2 en2Var2 = (en2) arrayList.get(i2);
            en2Var2.m = en2Var2 == this.r;
        }
    }

    public void setCameraNeedsBlur(boolean z) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        p();
    }

    public void setCameraThumb(Drawable drawable) {
        this.S = drawable;
        invalidate();
    }

    public void setCameraThumbVisible(boolean z) {
        this.T = z;
        invalidate();
    }

    public void setCameraView(CameraView cameraView) {
        CameraView cameraView2 = this.d;
        byte b = 1;
        if (cameraView2 != cameraView && cameraView2 != null) {
            cameraView2.unlistenDraw(new bn2(this, b));
            ul.D2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, n0f.e(-1, -1, yt7.D1));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new bn2(this, b));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new bn2(this, b));
        }
        p();
        invalidate();
    }

    public void setCancelGestures(Runnable runnable) {
        this.m0 = runnable;
    }

    public void setMuted(boolean z) {
        if (this.w0 == z) {
            return;
        }
        this.w0 = z;
    }

    public void setOnCameraThumbClick(Runnable runnable) {
        this.U = runnable;
    }

    public void setPlaying(boolean z) {
        boolean z2 = this.u0;
        this.u0 = true;
        if (this.r0 != z) {
            this.r0 = z;
            if (!z) {
                this.v0 = getPosition();
            } else if (z2) {
                m(this.v0, false);
            } else {
                this.q0 = false;
            }
            if (this.o0) {
                bn2 bn2Var = this.x0;
                ul.r(bn2Var);
                bn2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                wm0 wm0Var = this.H;
                if (wm0Var != null) {
                    wm0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((en2) arrayList.get(i2)).a = i2;
                }
            }
            this.q0 = false;
            this.v0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                en2 en2Var = (en2) obj;
                dn2 dn2Var = en2Var.d;
                if (dn2Var != null) {
                    dn2Var.setAudioEnabled(z, true);
                    if (!z || this.r0) {
                        en2Var.d.play();
                    } else {
                        en2Var.d.pause();
                    }
                }
            }
            bn2 bn2Var = this.x0;
            ul.r(bn2Var);
            if (z) {
                this.p0 = System.currentTimeMillis();
                ul.f3(bn2Var, (long) (1000.0f / ul.r));
            }
        }
    }

    public void setPreviewView(jt8 jt8Var) {
        this.t0 = jt8Var;
    }

    public void setResetState(Runnable runnable) {
        this.n0 = runnable;
    }

    @Override // ry5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        xg4.a(this, z);
    }

    public void setTimelineView(e0c e0cVar) {
        this.s0 = e0cVar;
    }
}
