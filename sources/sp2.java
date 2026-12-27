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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class sp2 extends FrameLayout implements v66 {
    public final op2 A0;
    public final int H;
    public final LinearGradient I;
    public final Matrix J;
    public final po0 K;
    public final op2 L;
    public final go M;
    public final go[] N;
    public final go O;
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
    public final ta3 b;
    public boolean b0;
    public final cf9 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public ip2 f;
    public float f0;
    public float g0;
    public final ArrayList h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public rp2 k0;
    public rp2 l0;
    public op2 m0;
    public final ArrayList n;
    public rp2 n0;
    public boolean o0;
    public Runnable p0;
    public Runnable q0;
    public rp2 r;
    public boolean r0;
    public rp2 s;
    public long s0;
    public boolean t0;
    public boolean u0;
    public bvd v0;
    public final Paint w;
    public n29 w0;
    private final Path x;
    public boolean x0;
    public final float[] y;
    public long y0;
    public boolean z0;

    public sp2(Activity activity, po0 po0Var, FrameLayout frameLayout, ta3 ta3Var) {
        super(activity);
        this.c = new cf9(new op2(this, (byte) 1));
        this.f = new ip2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.L = new op2(this, (byte) 2);
        c93 c93Var = c93.h;
        this.M = new go(this, 0L, 320L, c93Var);
        this.N = new go[]{new go(this, 0L, 320L, c93Var), new go(this, 0L, 320L, c93Var), new go(this, 0L, 320L, c93Var), new go(this, 0L, 320L, c93Var), new go(this, 0L, 320L, c93Var)};
        this.O = new go(this, 0L, 320L, c93Var);
        this.P = new float[5];
        this.Q = new float[5];
        this.T = new RectF();
        this.U = new Path();
        this.W = true;
        this.u0 = true;
        this.x0 = true;
        this.A0 = new op2(this, (byte) 3);
        this.K = po0Var;
        this.a = frameLayout;
        this.b = ta3Var;
        setBackgroundColor(-14737633);
        rp2 rp2Var = new rp2(this);
        rp2Var.b((hp2) this.f.e.get(0), false);
        rp2Var.m = true;
        if (this.o0) {
            rp2Var.c.H();
        }
        arrayList.add(rp2Var);
        this.r = rp2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(an.M(8.0f));
        int M = an.M(300.0f);
        this.H = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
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
            canvas.drawColor(fqd.q1(drawable.getAlpha() * f, -16777216));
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
        op2 op2Var = this.m0;
        if (op2Var == null) {
            return true;
        }
        an.r(op2Var);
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
            ((rp2) obj).a(null);
        }
        q();
    }

    @Override // v66
    public final void d(RectF rectF) {
        rp2 rp2Var = this.n0;
        if (rp2Var == null) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            return;
        }
        hp2 hp2Var = rp2Var.h;
        ip2 ip2Var = hp2Var.a;
        int i = hp2Var.b;
        int i2 = hp2Var.c;
        float f = ip2Var.c;
        float f2 = this.N[i2].f(false, ip2Var.d[i2]);
        rectF.set((getMeasuredWidth() / f2) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / f2) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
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
        po0 po0Var;
        rp2 rp2Var;
        int i;
        if (this.R == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            canvas2 = canvas;
        } else {
            RenderNode h = lo0.h(this.R);
            h.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = h.beginRecording();
        }
        super.dispatchDraw(canvas2);
        boolean i2 = i();
        go goVar = this.M;
        go[] goVarArr = this.N;
        float f5 = 0.0f;
        if (!i2 && !this.j0 && !this.i0) {
            float f6 = goVar.c;
            ip2 ip2Var = this.f;
            if (f6 == ip2Var.c && goVarArr[0].c == ip2Var.d[0]) {
                cf9 cf9Var = this.c;
                if (!cf9Var.b && cf9Var.d.c <= 0.0f) {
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
        float f7 = goVar.f(false, this.f.c);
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
            if (i4 >= goVarArr.length) {
                break;
            }
            goVarArr[i4].f(false, 1.0f);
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
            rp2 rp2Var2 = (rp2) arrayList.get(i5);
            hp2 hp2Var = rp2Var2.h;
            int i6 = hp2Var.c;
            float f9 = e;
            int i7 = hp2Var.b;
            float f10 = f7;
            go[] goVarArr2 = goVarArr;
            float f11 = goVarArr[i6].f(false, hp2Var.a.d[i6]);
            if (this.j0 || this.i0) {
                i = i6;
                an.Z1(rp2Var2.l, rp2Var2.j, rp2Var2.k, rectF);
            } else {
                i = i6;
                rectF.set((getMeasuredWidth() / f11) * i7, (getMeasuredHeight() / f10) * i6, (getMeasuredWidth() / f11) * (i7 + 1), (getMeasuredHeight() / f10) * (i + 1));
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f8 = Math.max(f8, rectF.bottom);
            if (f9 <= f3 || rp2Var2 != this.l0) {
                if (this.r0 && rp2Var2.d != null) {
                    z = true;
                }
                f(canvas2, rectF, rp2Var2);
            }
            i5++;
            f = f2;
            f5 = f3;
            e = f9;
            f7 = f10;
            goVarArr = goVarArr2;
        }
        float f12 = e;
        float f13 = f7;
        go[] goVarArr3 = goVarArr;
        int i8 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i8 >= arrayList2.size()) {
                break;
            }
            rp2 rp2Var3 = (rp2) arrayList2.get(i8);
            hp2 hp2Var2 = rp2Var3.h;
            int i9 = hp2Var2.c;
            int i10 = hp2Var2.b;
            int i11 = i8;
            float f14 = goVarArr3[i9].f(false, i9 >= this.f.d.length ? f2 : r13[i9]);
            rectF.set((getMeasuredWidth() / f14) * i10, (getMeasuredHeight() / f13) * i9, (getMeasuredWidth() / f14) * (i10 + 1), (i9 + 1) * (getMeasuredHeight() / f13));
            fArr2[i9] = Math.min(fArr2[i9], rectF.left);
            fArr[i9] = Math.max(fArr[i9], rectF.right);
            f8 = Math.max(f8, rectF.bottom);
            if (this.r0 && rp2Var3.d != null) {
                z = true;
            }
            f(canvas2, rectF, rp2Var3);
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
        if (f12 > f4 && (rp2Var = this.l0) != null) {
            hp2 hp2Var3 = rp2Var.h;
            int i13 = hp2Var3.c;
            int i14 = hp2Var3.b;
            float f15 = goVarArr3[i13].f(false, this.f.d[i13]);
            if (this.i0) {
                an.Z1(rp2Var.l, rp2Var.j, rp2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / f15) * i14, (getMeasuredHeight() / f13) * i13, (getMeasuredWidth() / f15) * (i14 + 1), (getMeasuredHeight() / f13) * (i13 + 1));
            }
            canvas2.save();
            canvas2.translate(an.V1(this.e0, this.g0, rp2Var.l) * f12, an.V1(this.f0, this.h0, rp2Var.l) * f12);
            f(canvas2, rectF, rp2Var);
            canvas2.restore();
        }
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            rp2 rp2Var4 = (rp2) arrayList.get(i15);
            hp2 hp2Var4 = rp2Var4.h;
            float f16 = rp2Var4.b.f(false, 0.0f);
            if (f16 > 0.0f) {
                int i16 = hp2Var4.c;
                int i17 = hp2Var4.c;
                int i18 = hp2Var4.b;
                float f17 = goVarArr3[i16].f(false, hp2Var4.a.d[i16]);
                if (this.j0 || this.i0) {
                    an.Z1(rp2Var4.l, rp2Var4.j, rp2Var4.k, rectF);
                } else {
                    rectF.set((getMeasuredWidth() / f17) * i18, (getMeasuredHeight() / f13) * i17, (getMeasuredWidth() / f17) * (i18 + 1), (getMeasuredHeight() / f13) * (i17 + 1));
                }
                RectF rectF2 = an.P;
                rectF2.set(rectF);
                rectF2.inset(an.M(4.0f), an.M(4.0f));
                Matrix matrix = this.J;
                matrix.reset();
                float f18 = rectF.left;
                int i19 = this.H;
                matrix.postTranslate(an.V1(((float) Math.sqrt((i19 * i19) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - f16) + f18, 0.0f);
                matrix.postRotate(-25.0f);
                this.I.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(q28.d4);
                this.x.rewind();
                hp2 hp2Var5 = rp2Var4.h;
                float M = (hp2Var5.b == 0 && hp2Var5.c == 0) ? an.M(8.0f) : 0.0f;
                float[] fArr3 = this.y;
                fArr3[1] = M;
                fArr3[0] = M;
                hp2 hp2Var6 = rp2Var4.h;
                float M2 = (hp2Var6.b == hp2Var6.a.b + (-1) && hp2Var6.c == 0) ? an.M(8.0f) : 0.0f;
                fArr3[2] = M2;
                fArr3[1] = M2;
                hp2 hp2Var7 = rp2Var4.h;
                int i20 = hp2Var7.b;
                ip2 ip2Var2 = hp2Var7.a;
                float M3 = (i20 == ip2Var2.b + (-1) && hp2Var7.c == ip2Var2.c + (-1)) ? an.M(8.0f) : 0.0f;
                fArr3[4] = M3;
                fArr3[3] = M3;
                hp2 hp2Var8 = rp2Var4.h;
                float M4 = (hp2Var8.b == 0 && hp2Var8.c == hp2Var8.a.c + (-1)) ? an.M(8.0f) : 0.0f;
                fArr3[6] = M4;
                fArr3[5] = M4;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                canvas2.drawPath(this.x, paint);
            }
        }
        if (z && (po0Var = this.K) != null) {
            po0Var.d();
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
        go[] goVarArr;
        RectF rectF;
        boolean z;
        rp2 rp2Var;
        op2 op2Var;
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
        go goVar = this.M;
        float f = goVar.c;
        int i = 0;
        while (true) {
            arrayList = this.h;
            int size = arrayList.size();
            goVarArr = this.N;
            rectF = this.T;
            if (i >= size) {
                z = z2;
                rp2Var = null;
                break;
            }
            rp2Var = (rp2) arrayList.get(i);
            hp2 hp2Var = rp2Var.h;
            int i2 = hp2Var.c;
            int i3 = hp2Var.b;
            float f2 = goVarArr[i2].c;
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
            this.k0 = rp2Var;
            if (rp2Var != null) {
                op2 op2Var2 = new op2(this, b);
                this.m0 = op2Var2;
                an.i3(op2Var2, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 2) {
            if (izg.a(motionEvent.getX(), motionEvent.getY(), this.c0, this.d0) > an.e * 1.2f && (op2Var = this.m0) != null) {
                an.r(op2Var);
                this.m0 = null;
            }
            if (!this.i0 && getFilledProgress() >= 1.0f && this.k0 != null && rp2Var != null && izg.a(motionEvent.getX(), motionEvent.getY(), this.c0, this.d0) > an.e * 1.2f) {
                this.i0 = z;
                this.l0 = this.k0;
                this.g0 = 0.0f;
                this.e0 = 0.0f;
                this.h0 = 0.0f;
                this.f0 = 0.0f;
                invalidate();
                op2 op2Var3 = this.m0;
                if (op2Var3 != null) {
                    an.r(op2Var3);
                    this.m0 = null;
                }
            } else if (this.i0 && this.l0 != null) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float f3 = goVar.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    hp2 hp2Var2 = ((rp2) arrayList.get(i4)).h;
                    int i5 = hp2Var2.c;
                    int i6 = hp2Var2.b;
                    float f4 = goVarArr[i5].c;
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
                    hp2 hp2Var3 = this.l0.h;
                    int i7 = hp2Var3.c;
                    int i8 = hp2Var3.b;
                    float f6 = goVarArr[i7].c;
                    rectF.set((getMeasuredWidth() / f6) * i8, (getMeasuredHeight() / f5) * i7, (getMeasuredWidth() / f6) * (i8 + 1), (getMeasuredHeight() / f5) * (i7 + 1));
                    this.e0 = this.g0;
                    this.f0 = this.h0;
                    this.c0 = rectF.centerX();
                    this.d0 = rectF.centerY();
                }
                this.g0 = motionEvent.getX() - this.c0;
                this.h0 = motionEvent.getY() - this.d0;
                invalidate();
            } else if (this.k0 != rp2Var) {
                this.k0 = null;
                op2 op2Var4 = this.m0;
                if (op2Var4 != null) {
                    an.r(op2Var4);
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
                    op2 op2Var5 = this.m0;
                    if (op2Var5 == null) {
                        return z3;
                    }
                    an.r(op2Var5);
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
        if (view == this.d && an.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // v66
    public final void e(Canvas canvas, float f) {
        rp2 rp2Var = this.n0;
        if (rp2Var != null) {
            hp2 hp2Var = rp2Var.h;
            ip2 ip2Var = hp2Var.a;
            int i = hp2Var.b;
            int i2 = hp2Var.c;
            float f2 = ip2Var.c;
            float f3 = this.N[i2].f(false, ip2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / f3) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / f3) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.T;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            f(canvas, rectF, this.n0);
        }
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
    public final void f(Canvas canvas, RectF rectF, rp2 rp2Var) {
        boolean z;
        ImageView imageView;
        CameraView cameraView;
        if (an.n0 && rp2Var == this.n0) {
            return;
        }
        if (rp2Var == this.l0) {
            go goVar = this.O;
            if (goVar.c > 0.0f) {
                canvas.save();
                this.U.rewind();
                RectF rectF2 = an.P;
                rectF2.set(rectF);
                rectF2.inset(an.M(10.0f) * goVar.c, an.M(10.0f) * goVar.c);
                float M = an.M(12.0f) * goVar.c;
                this.U.addRoundRect(rectF2, M, M, Path.Direction.CW);
                canvas.clipPath(this.U);
                z = true;
                if (rp2Var != null) {
                    ImageReceiver imageReceiver = rp2Var.c;
                    if (rp2Var.n != null) {
                        TextureView textureView = rp2Var.e;
                        if (textureView == null || !rp2Var.f) {
                            imageReceiver.h0(rectF.left, rectF.top, rectF.width(), rectF.height());
                            if (!imageReceiver.g(canvas)) {
                                CameraView cameraView2 = this.d;
                                if (cameraView2 == null && this.W) {
                                    c(canvas, this.V, rectF, 0.0f);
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
                if (!an.n0) {
                    setCameraNeedsBlur(!this.r0);
                    if (this.e == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
                        g(0.75f, canvas, rectF, this.d);
                    } else {
                        RenderNode h = lo0.h(this.e);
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
                    g((rp2Var == null && rp2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
                } else {
                    c(canvas, this.V, rectF, (rp2Var == null || !rp2Var.m) ? 0.4f : 0.0f);
                }
                if (z) {
                }
            }
        }
        z = false;
        if (rp2Var != null) {
        }
        if (!an.n0) {
        }
        cameraView = this.d;
        if (cameraView == null) {
        }
        g((rp2Var == null && rp2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
        if (z) {
        }
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        cf9 cf9Var;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (an.n0) {
                TextureView textureView = view instanceof TextureView ? (TextureView) view : view instanceof CameraView ? ((CameraView) view).getTextureView() : null;
                if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                    canvas.scale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
            } else {
                view.draw(canvas);
            }
            if (f > 0.0f) {
                canvas.drawColor(fqd.q1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view != this.d || (cf9Var = this.c) == null) {
                return;
            }
            cf9Var.a(canvas, rectF);
        }
    }

    public Object getBlurRenderNode() {
        Shader.TileMode tileMode;
        if (this.R == null && Build.VERSION.SDK_INT >= 31) {
            this.R = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.S = renderNode;
            float M = an.M(32.0f);
            float M2 = an.M(32.0f);
            tileMode = Shader.TileMode.DECAL;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(M, M2, tileMode));
        }
        return this.S;
    }

    public ArrayList<vqb> getContent() {
        ArrayList<vqb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            vqb vqbVar = ((rp2) obj).n;
            if (vqbVar != null) {
                arrayList.add(vqbVar);
            }
        }
        return arrayList;
    }

    public rp2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        rp2 mainPart;
        vqb vqbVar;
        if (!this.r0 || (mainPart = getMainPart()) == null || (vqbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((long) ((vqbVar.W - vqbVar.V) * vqbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return i2;
            }
            if (((rp2) arrayList.get(i)).n != null) {
                i2++;
            }
            i++;
        }
    }

    public float getFilledProgress() {
        return getFilledCount() / getTotalCount();
    }

    public ip2 getLayout() {
        return this.f;
    }

    public rp2 getMainPart() {
        rp2 rp2Var = null;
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
            rp2 rp2Var2 = (rp2) obj;
            vqb vqbVar = rp2Var2.n;
            if (vqbVar != null && vqbVar.K) {
                long j2 = vqbVar.h0;
                qp2 qp2Var = rp2Var2.d;
                if (qp2Var != null && qp2Var.getDuration() > 0) {
                    j2 = rp2Var2.d.getDuration();
                }
                if (j2 > j) {
                    rp2Var = rp2Var2;
                    j = j2;
                }
            }
        }
        return rp2Var;
    }

    public rp2 getNext() {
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
            i = cz6.f(((rp2) arrayList2.get(i)).a, i, 1, arrayList);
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
        rp2 mainPart = getMainPart();
        if (mainPart != null) {
            vqb vqbVar = mainPart.n;
            j = vqbVar.X + ((long) (vqbVar.V * vqbVar.h0));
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
        RenderNode h = lo0.h(this.R);
        h.endRecording();
        canvas.drawRenderNode(h);
        Object obj = this.S;
        if (obj != null) {
            RenderNode h2 = lo0.h(obj);
            h2.setPosition(0, 0, getWidth(), getHeight());
            h2.beginRecording().drawRenderNode(h);
            h2.endRecording();
        }
    }

    public final boolean i() {
        return this.f.e.size() > 1;
    }

    public final void j(RectF rectF, hp2 hp2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = an.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        int[] iArr = hp2Var.a.d;
        int i = hp2Var.c;
        float f = measuredWidth / iArr[i];
        float f2 = measuredHeight / r1.c;
        rectF.set(hp2Var.b * f, i * f2, f * (r6 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, hp2 hp2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = an.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, hp2Var);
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

    public final boolean l(vqb vqbVar) {
        if (vqbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                vqb vqbVar2 = ((rp2) obj).n;
                if (vqbVar2 != null && vqbVar2.K && vqbVar2.P > 0.0f) {
                    vqbVar.P = 0.0f;
                    break;
                }
            }
        }
        rp2 rp2Var = this.r;
        if (rp2Var != null) {
            rp2Var.a(vqbVar);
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
                op2 op2Var = this.A0;
                an.r(op2Var);
                op2Var.run();
            }
        }
    }

    public final void n(vqb vqbVar) {
        if (vqbVar == null || vqbVar.T == null) {
            b();
            return;
        }
        o(vqbVar.S);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            ((rp2) arrayList.get(i)).a((vqb) vqbVar.T.get(i));
            i++;
        }
    }

    public final void o(ip2 ip2Var) {
        if (ip2Var == null) {
            ip2Var = new ip2(".");
        }
        ArrayList arrayList = ip2Var.e;
        this.f = ip2Var;
        op2 op2Var = this.L;
        an.r(op2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i >= Math.max(size, arrayList2.size())) {
                q();
                invalidate();
                an.i3(op2Var, 360L);
                return;
            }
            hp2 hp2Var = i < arrayList.size() ? (hp2) arrayList.get(i) : null;
            rp2 rp2Var = i < arrayList2.size() ? (rp2) arrayList2.get(i) : null;
            if (rp2Var == null && hp2Var != null) {
                rp2 rp2Var2 = new rp2(this);
                if (this.o0) {
                    rp2Var2.c.H();
                }
                rp2Var2.b(hp2Var, true);
                arrayList2.add(rp2Var2);
            } else if (hp2Var != null) {
                rp2Var.b(hp2Var, true);
            } else if (rp2Var != null) {
                this.n.add(rp2Var);
                arrayList2.remove(rp2Var);
                rp2Var.b(null, true);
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
                ((rp2) arrayList.get(i)).c.H();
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
                an.r(this.A0);
                return;
            } else {
                ((rp2) arrayList.get(i)).c.J();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        rp2 rp2Var;
        vqb vqbVar;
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
                        rp2Var = null;
                        break;
                    } else {
                        if (childAt == ((rp2) arrayList.get(i6)).e) {
                            rp2Var = (rp2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    }
                }
                if (rp2Var == null || (vqbVar = rp2Var.n) == null || (i3 = vqbVar.k0) <= 0 || (i4 = vqbVar.l0) <= 0) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                } else {
                    if (vqbVar.Q % 90 == 1) {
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
            rp2 rp2Var = (rp2) arrayList.get(i);
            if (rp2Var.n == null) {
                if (this.r != null) {
                    this.s = rp2Var;
                    break;
                }
                this.r = rp2Var;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            rp2 rp2Var2 = (rp2) arrayList.get(i2);
            rp2Var2.m = rp2Var2 == this.r;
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
            cameraView2.unlistenDraw(new op2(this, b));
            an.F2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, hyg.e(-1, -1, q28.D1));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new op2(this, b));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new op2(this, b));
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
                op2 op2Var = this.A0;
                an.r(op2Var);
                op2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                po0 po0Var = this.K;
                if (po0Var != null) {
                    po0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((rp2) arrayList.get(i2)).a = i2;
                }
            }
            this.t0 = false;
            this.y0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                rp2 rp2Var = (rp2) obj;
                qp2 qp2Var = rp2Var.d;
                if (qp2Var != null) {
                    qp2Var.setAudioEnabled(z, true);
                    if (!z || this.u0) {
                        rp2Var.d.play();
                    } else {
                        rp2Var.d.pause();
                    }
                }
            }
            op2 op2Var = this.A0;
            an.r(op2Var);
            if (z) {
                this.s0 = System.currentTimeMillis();
                an.i3(op2Var, (long) (1000.0f / an.r));
            }
        }
    }

    public void setPreviewView(n29 n29Var) {
        this.w0 = n29Var;
    }

    public void setResetState(Runnable runnable) {
        this.q0 = runnable;
    }

    @Override // v66
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        jl4.b(this, z);
    }

    public void setTimelineView(bvd bvdVar) {
        this.v0 = bvdVar;
    }
}
