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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class rm2 extends FrameLayout implements aw5 {
    public final int E;
    public final LinearGradient F;
    public final Matrix G;
    public final tm0 H;
    public final nm2 I;
    public final mn J;
    public final mn[] K;
    public final mn L;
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
    public final f73 b;
    public float b0;
    public final c19 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public hm2 f;
    public boolean f0;
    public boolean g0;
    public final ArrayList h;
    public qm2 h0;
    public qm2 i0;
    public nm2 j0;
    public qm2 k0;
    public boolean l0;
    public Runnable m0;
    public final ArrayList n;
    public Runnable n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public qm2 r;
    public boolean r0;
    public qm2 s;
    public mvb s0;
    public ap8 t0;
    public boolean u0;
    public long v0;
    public final Paint w;
    public boolean w0;
    private final Path x;
    public final nm2 x0;
    public final float[] y;

    public rm2(Activity activity, tm0 tm0Var, FrameLayout frameLayout, f73 f73Var) {
        super(activity);
        this.c = new c19(new nm2(this, (byte) 1));
        this.f = new hm2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.I = new nm2(this, (byte) 2);
        r53 r53Var = r53.h;
        this.J = new mn(this, 0L, 320L, r53Var);
        this.K = new mn[]{new mn(this, 0L, 320L, r53Var), new mn(this, 0L, 320L, r53Var), new mn(this, 0L, 320L, r53Var), new mn(this, 0L, 320L, r53Var), new mn(this, 0L, 320L, r53Var)};
        this.L = new mn(this, 0L, 320L, r53Var);
        this.M = new float[5];
        this.N = new float[5];
        this.Q = new RectF();
        this.R = new Path();
        this.T = true;
        this.r0 = true;
        this.u0 = true;
        this.x0 = new nm2(this, (byte) 3);
        this.H = tm0Var;
        this.a = frameLayout;
        this.b = f73Var;
        setBackgroundColor(-14737633);
        qm2 qm2Var = new qm2(this);
        qm2Var.b((gm2) this.f.e.get(0), false);
        qm2Var.m = true;
        if (this.l0) {
            qm2Var.c.I();
        }
        arrayList.add(qm2Var);
        this.r = qm2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(hm.L(8.0f));
        int L = hm.L(300.0f);
        this.E = L;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, L, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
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
            canvas.drawColor(brb.p1(drawable.getAlpha() * f, -16777216));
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
        nm2 nm2Var = this.j0;
        if (nm2Var == null) {
            return true;
        }
        hm.r(nm2Var);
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
            ((qm2) obj).a(null);
        }
        q();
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
    public final void d(Canvas canvas, RectF rectF, qm2 qm2Var) {
        boolean z;
        ImageView imageView;
        CameraView cameraView;
        if (hm.m0 && qm2Var == this.k0) {
            return;
        }
        if (qm2Var == this.i0) {
            mn mnVar = this.L;
            if (mnVar.c > 0.0f) {
                canvas.save();
                this.R.rewind();
                RectF rectF2 = hm.P;
                rectF2.set(rectF);
                rectF2.inset(hm.L(10.0f) * mnVar.c, hm.L(10.0f) * mnVar.c);
                float L = hm.L(12.0f) * mnVar.c;
                this.R.addRoundRect(rectF2, L, L, Path.Direction.CW);
                canvas.clipPath(this.R);
                z = true;
                if (qm2Var != null) {
                    ImageReceiver imageReceiver = qm2Var.c;
                    if (qm2Var.n != null) {
                        TextureView textureView = qm2Var.e;
                        if (textureView == null || !qm2Var.f) {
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
                if (!hm.m0) {
                    setCameraNeedsBlur(!this.o0);
                    if (this.e == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
                        g(0.75f, canvas, rectF, this.d);
                    } else {
                        RenderNode h = rn0.h(this.e);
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
                if (cameraView == null || !this.T) {
                    g((qm2Var == null && qm2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
                } else {
                    c(canvas, this.S, rectF, (qm2Var == null || !qm2Var.m) ? 0.4f : 0.0f);
                }
                if (z) {
                }
            }
        }
        z = false;
        if (qm2Var != null) {
        }
        if (!hm.m0) {
        }
        cameraView = this.d;
        if (cameraView == null) {
        }
        g((qm2Var == null && qm2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
        if (z) {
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
        tm0 tm0Var;
        qm2 qm2Var;
        int i;
        if (this.O == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            canvas2 = canvas;
        } else {
            RenderNode h = rn0.h(this.O);
            h.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = h.beginRecording();
        }
        super.dispatchDraw(canvas2);
        boolean i2 = i();
        mn mnVar = this.J;
        mn[] mnVarArr = this.K;
        float f5 = 0.0f;
        if (!i2 && !this.g0 && !this.f0) {
            float f6 = mnVar.c;
            hm2 hm2Var = this.f;
            if (f6 == hm2Var.c && mnVarArr[0].c == hm2Var.d[0]) {
                c19 c19Var = this.c;
                if (!c19Var.b && c19Var.d.c <= 0.0f) {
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
        float e = mnVar.e(false, this.f.c);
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
            if (i4 >= mnVarArr.length) {
                break;
            }
            mnVarArr[i4].e(false, 1.0f);
            i4++;
        }
        int i5 = 0;
        boolean z = false;
        float f7 = 0.0f;
        while (true) {
            arrayList = this.h;
            f2 = f;
            int size = arrayList.size();
            f3 = f5;
            rectF = this.Q;
            if (i5 >= size) {
                break;
            }
            qm2 qm2Var2 = (qm2) arrayList.get(i5);
            gm2 gm2Var = qm2Var2.h;
            int i6 = gm2Var.c;
            float f8 = d2;
            int i7 = gm2Var.b;
            float f9 = e;
            mn[] mnVarArr2 = mnVarArr;
            float e2 = mnVarArr[i6].e(false, gm2Var.a.d[i6]);
            if (this.g0 || this.f0) {
                i = i6;
                hm.X1(qm2Var2.j, qm2Var2.k, qm2Var2.l, rectF);
            } else {
                i = i6;
                rectF.set((getMeasuredWidth() / e2) * i7, (getMeasuredHeight() / f9) * i6, (getMeasuredWidth() / e2) * (i7 + 1), (getMeasuredHeight() / f9) * (i + 1));
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f7 = Math.max(f7, rectF.bottom);
            if (f8 <= f3 || qm2Var2 != this.i0) {
                if (this.o0 && qm2Var2.d != null) {
                    z = true;
                }
                d(canvas2, rectF, qm2Var2);
            }
            i5++;
            f = f2;
            f5 = f3;
            d2 = f8;
            e = f9;
            mnVarArr = mnVarArr2;
        }
        float f10 = d2;
        float f11 = e;
        mn[] mnVarArr3 = mnVarArr;
        int i8 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i8 >= arrayList2.size()) {
                break;
            }
            qm2 qm2Var3 = (qm2) arrayList2.get(i8);
            gm2 gm2Var2 = qm2Var3.h;
            int i9 = gm2Var2.c;
            int i10 = gm2Var2.b;
            int i11 = i8;
            float e3 = mnVarArr3[i9].e(false, i9 >= this.f.d.length ? f2 : r13[i9]);
            rectF.set((getMeasuredWidth() / e3) * i10, (getMeasuredHeight() / f11) * i9, (getMeasuredWidth() / e3) * (i10 + 1), (i9 + 1) * (getMeasuredHeight() / f11));
            fArr2[i9] = Math.min(fArr2[i9], rectF.left);
            fArr[i9] = Math.max(fArr[i9], rectF.right);
            f7 = Math.max(f7, rectF.bottom);
            if (this.o0 && qm2Var3.d != null) {
                z = true;
            }
            d(canvas2, rectF, qm2Var3);
            i8 = i11 + 1;
        }
        if (this.f0) {
            f4 = f3;
        } else {
            int i12 = 0;
            while (i12 < Math.ceil(d)) {
                if (fArr2[i12] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f11) * i12, fArr2[i12], (getMeasuredHeight() / f11) * (i12 + 1));
                    d(canvas2, rectF, null);
                }
                if (fArr[i12] < getMeasuredWidth()) {
                    rectF.set(fArr[i12], (getMeasuredHeight() / f11) * i12, getMeasuredWidth(), (getMeasuredHeight() / f11) * (i12 + 1));
                    d(canvas2, rectF, null);
                }
                i12++;
                f3 = 0.0f;
            }
            if (f7 < getMeasuredHeight()) {
                f4 = 0.0f;
                rectF.set(0.0f, f7, getMeasuredWidth(), getMeasuredHeight());
                d(canvas2, rectF, null);
            } else {
                f4 = 0.0f;
            }
        }
        if (f10 > f4 && (qm2Var = this.i0) != null) {
            gm2 gm2Var3 = qm2Var.h;
            int i13 = gm2Var3.c;
            int i14 = gm2Var3.b;
            float e4 = mnVarArr3[i13].e(false, this.f.d[i13]);
            if (this.f0) {
                hm.X1(qm2Var.j, qm2Var.k, qm2Var.l, rectF);
            } else {
                rectF.set((getMeasuredWidth() / e4) * i14, (getMeasuredHeight() / f11) * i13, (getMeasuredWidth() / e4) * (i14 + 1), (getMeasuredHeight() / f11) * (i13 + 1));
            }
            canvas2.save();
            canvas2.translate(hm.R1(this.b0, this.d0, qm2Var.l) * f10, hm.R1(this.c0, this.e0, qm2Var.l) * f10);
            d(canvas2, rectF, qm2Var);
            canvas2.restore();
        }
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            qm2 qm2Var4 = (qm2) arrayList.get(i15);
            gm2 gm2Var4 = qm2Var4.h;
            float e5 = qm2Var4.b.e(false, 0.0f);
            if (e5 > 0.0f) {
                int i16 = gm2Var4.c;
                int i17 = gm2Var4.c;
                int i18 = gm2Var4.b;
                float e6 = mnVarArr3[i16].e(false, gm2Var4.a.d[i16]);
                if (this.g0 || this.f0) {
                    hm.X1(qm2Var4.j, qm2Var4.k, qm2Var4.l, rectF);
                } else {
                    rectF.set((getMeasuredWidth() / e6) * i18, (getMeasuredHeight() / f11) * i17, (getMeasuredWidth() / e6) * (i18 + 1), (getMeasuredHeight() / f11) * (i17 + 1));
                }
                RectF rectF2 = hm.P;
                rectF2.set(rectF);
                rectF2.inset(hm.L(4.0f), hm.L(4.0f));
                Matrix matrix = this.G;
                matrix.reset();
                float f12 = rectF.left;
                int i19 = this.E;
                matrix.postTranslate(hm.R1(((float) Math.sqrt((i19 * i19) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - e5) + f12, 0.0f);
                matrix.postRotate(-25.0f);
                this.F.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(op7.d4);
                this.x.rewind();
                gm2 gm2Var5 = qm2Var4.h;
                float L = (gm2Var5.b == 0 && gm2Var5.c == 0) ? hm.L(8.0f) : 0.0f;
                float[] fArr3 = this.y;
                fArr3[1] = L;
                fArr3[0] = L;
                gm2 gm2Var6 = qm2Var4.h;
                float L2 = (gm2Var6.b == gm2Var6.a.b + (-1) && gm2Var6.c == 0) ? hm.L(8.0f) : 0.0f;
                fArr3[2] = L2;
                fArr3[1] = L2;
                gm2 gm2Var7 = qm2Var4.h;
                int i20 = gm2Var7.b;
                hm2 hm2Var2 = gm2Var7.a;
                float L3 = (i20 == hm2Var2.b + (-1) && gm2Var7.c == hm2Var2.c + (-1)) ? hm.L(8.0f) : 0.0f;
                fArr3[4] = L3;
                fArr3[3] = L3;
                gm2 gm2Var8 = qm2Var4.h;
                float L4 = (gm2Var8.b == 0 && gm2Var8.c == gm2Var8.a.c + (-1)) ? hm.L(8.0f) : 0.0f;
                fArr3[6] = L4;
                fArr3[5] = L4;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                canvas2.drawPath(this.x, paint);
            }
        }
        if (z && (tm0Var = this.H) != null) {
            tm0Var.d();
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
        mn[] mnVarArr;
        RectF rectF;
        boolean z;
        qm2 qm2Var;
        nm2 nm2Var;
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
        mn mnVar = this.J;
        float f = mnVar.c;
        int i = 0;
        while (true) {
            arrayList = this.h;
            int size = arrayList.size();
            mnVarArr = this.K;
            rectF = this.Q;
            if (i >= size) {
                z = z2;
                qm2Var = null;
                break;
            }
            qm2Var = (qm2) arrayList.get(i);
            gm2 gm2Var = qm2Var.h;
            int i2 = gm2Var.c;
            int i3 = gm2Var.b;
            float f2 = mnVarArr[i2].c;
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
            this.h0 = qm2Var;
            if (qm2Var != null) {
                nm2 nm2Var2 = new nm2(this, b);
                this.j0 = nm2Var2;
                hm.d3(nm2Var2, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 2) {
            if (nwe.a(motionEvent.getX(), motionEvent.getY(), this.W, this.a0) > hm.e * 1.2f && (nm2Var = this.j0) != null) {
                hm.r(nm2Var);
                this.j0 = null;
            }
            if (!this.f0 && getFilledProgress() >= 1.0f && this.h0 != null && qm2Var != null && nwe.a(motionEvent.getX(), motionEvent.getY(), this.W, this.a0) > hm.e * 1.2f) {
                this.f0 = z;
                this.i0 = this.h0;
                this.d0 = 0.0f;
                this.b0 = 0.0f;
                this.e0 = 0.0f;
                this.c0 = 0.0f;
                invalidate();
                nm2 nm2Var3 = this.j0;
                if (nm2Var3 != null) {
                    hm.r(nm2Var3);
                    this.j0 = null;
                }
            } else if (this.f0 && this.i0 != null) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float f3 = mnVar.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    gm2 gm2Var2 = ((qm2) arrayList.get(i4)).h;
                    int i5 = gm2Var2.c;
                    int i6 = gm2Var2.b;
                    float f4 = mnVarArr[i5].c;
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
                    gm2 gm2Var3 = this.i0.h;
                    int i7 = gm2Var3.c;
                    int i8 = gm2Var3.b;
                    float f6 = mnVarArr[i7].c;
                    rectF.set((getMeasuredWidth() / f6) * i8, (getMeasuredHeight() / f5) * i7, (getMeasuredWidth() / f6) * (i8 + 1), (getMeasuredHeight() / f5) * (i7 + 1));
                    this.b0 = this.d0;
                    this.c0 = this.e0;
                    this.W = rectF.centerX();
                    this.a0 = rectF.centerY();
                }
                this.d0 = motionEvent.getX() - this.W;
                this.e0 = motionEvent.getY() - this.a0;
                invalidate();
            } else if (this.h0 != qm2Var) {
                this.h0 = null;
                nm2 nm2Var4 = this.j0;
                if (nm2Var4 != null) {
                    hm.r(nm2Var4);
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
                    nm2 nm2Var5 = this.j0;
                    if (nm2Var5 == null) {
                        return z3;
                    }
                    hm.r(nm2Var5);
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
        if (view == this.d && hm.m0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // aw5
    public final void e(RectF rectF) {
        qm2 qm2Var = this.k0;
        if (qm2Var == null) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            return;
        }
        gm2 gm2Var = qm2Var.h;
        hm2 hm2Var = gm2Var.a;
        int i = gm2Var.b;
        int i2 = gm2Var.c;
        float f = hm2Var.c;
        float e = this.K[i2].e(false, hm2Var.d[i2]);
        rectF.set((getMeasuredWidth() / e) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / e) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
    }

    @Override // aw5
    public final void f(Canvas canvas, float f) {
        qm2 qm2Var = this.k0;
        if (qm2Var != null) {
            gm2 gm2Var = qm2Var.h;
            hm2 hm2Var = gm2Var.a;
            int i = gm2Var.b;
            int i2 = gm2Var.c;
            float f2 = hm2Var.c;
            float e = this.K[i2].e(false, hm2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / e) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / e) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.Q;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            d(canvas, rectF, this.k0);
        }
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        c19 c19Var;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (hm.m0) {
                TextureView textureView = view instanceof TextureView ? (TextureView) view : view instanceof CameraView ? ((CameraView) view).getTextureView() : null;
                if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                    canvas.scale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
            } else {
                view.draw(canvas);
            }
            if (f > 0.0f) {
                canvas.drawColor(brb.p1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view != this.d || (c19Var = this.c) == null) {
                return;
            }
            c19Var.a(canvas, rectF);
        }
    }

    public Object getBlurRenderNode() {
        Shader.TileMode tileMode;
        if (this.O == null && Build.VERSION.SDK_INT >= 31) {
            this.O = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.P = renderNode;
            float L = hm.L(32.0f);
            float L2 = hm.L(32.0f);
            tileMode = Shader.TileMode.DECAL;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(L, L2, tileMode));
        }
        return this.P;
    }

    public ArrayList<zab> getContent() {
        ArrayList<zab> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            zab zabVar = ((qm2) obj).n;
            if (zabVar != null) {
                arrayList.add(zabVar);
            }
        }
        return arrayList;
    }

    public qm2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        qm2 mainPart;
        zab zabVar;
        if (!this.o0 || (mainPart = getMainPart()) == null || (zabVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((long) ((zabVar.W - zabVar.V) * zabVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return i2;
            }
            if (((qm2) arrayList.get(i)).n != null) {
                i2++;
            }
            i++;
        }
    }

    public float getFilledProgress() {
        return getFilledCount() / getTotalCount();
    }

    public hm2 getLayout() {
        return this.f;
    }

    public qm2 getMainPart() {
        qm2 qm2Var = null;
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
            qm2 qm2Var2 = (qm2) obj;
            zab zabVar = qm2Var2.n;
            if (zabVar != null && zabVar.K) {
                long j2 = zabVar.h0;
                pm2 pm2Var = qm2Var2.d;
                if (pm2Var != null && pm2Var.getDuration() > 0) {
                    j2 = qm2Var2.d.getDuration();
                }
                if (j2 > j) {
                    qm2Var = qm2Var2;
                    j = j2;
                }
            }
        }
        return qm2Var;
    }

    public qm2 getNext() {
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
            i = te4.g(((qm2) arrayList2.get(i)).a, i, 1, arrayList);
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
        qm2 mainPart = getMainPart();
        if (mainPart != null) {
            zab zabVar = mainPart.n;
            j = zabVar.X + ((long) (zabVar.V * zabVar.h0));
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
        RenderNode h = rn0.h(this.O);
        h.endRecording();
        canvas.drawRenderNode(h);
        Object obj = this.P;
        if (obj != null) {
            RenderNode h2 = rn0.h(obj);
            h2.setPosition(0, 0, getWidth(), getHeight());
            h2.beginRecording().drawRenderNode(h);
            h2.endRecording();
        }
    }

    public final boolean i() {
        return this.f.e.size() > 1;
    }

    public final void j(RectF rectF, gm2 gm2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = hm.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        int[] iArr = gm2Var.a.d;
        int i = gm2Var.c;
        float f = measuredWidth / iArr[i];
        float f2 = measuredHeight / r1.c;
        rectF.set(gm2Var.b * f, i * f2, f * (r6 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, gm2 gm2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = hm.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, gm2Var);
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

    public final boolean l(zab zabVar) {
        if (zabVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                zab zabVar2 = ((qm2) obj).n;
                if (zabVar2 != null && zabVar2.K && zabVar2.P > 0.0f) {
                    zabVar.P = 0.0f;
                    break;
                }
            }
        }
        qm2 qm2Var = this.r;
        if (qm2Var != null) {
            qm2Var.a(zabVar);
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
                nm2 nm2Var = this.x0;
                hm.r(nm2Var);
                nm2Var.run();
            }
        }
    }

    public final void n(zab zabVar) {
        if (zabVar == null || zabVar.T == null) {
            b();
            return;
        }
        o(zabVar.S);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            ((qm2) arrayList.get(i)).a((zab) zabVar.T.get(i));
            i++;
        }
    }

    public final void o(hm2 hm2Var) {
        if (hm2Var == null) {
            hm2Var = new hm2(".");
        }
        ArrayList arrayList = hm2Var.e;
        this.f = hm2Var;
        nm2 nm2Var = this.I;
        hm.r(nm2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i >= Math.max(size, arrayList2.size())) {
                q();
                invalidate();
                hm.d3(nm2Var, 360L);
                return;
            }
            gm2 gm2Var = i < arrayList.size() ? (gm2) arrayList.get(i) : null;
            qm2 qm2Var = i < arrayList2.size() ? (qm2) arrayList2.get(i) : null;
            if (qm2Var == null && gm2Var != null) {
                qm2 qm2Var2 = new qm2(this);
                if (this.l0) {
                    qm2Var2.c.I();
                }
                qm2Var2.b(gm2Var, true);
                arrayList2.add(qm2Var2);
            } else if (gm2Var != null) {
                qm2Var.b(gm2Var, true);
            } else if (qm2Var != null) {
                this.n.add(qm2Var);
                arrayList2.remove(qm2Var);
                qm2Var.b(null, true);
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
                ((qm2) arrayList.get(i)).c.I();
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
                hm.r(this.x0);
                return;
            } else {
                ((qm2) arrayList.get(i)).c.K();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qm2 qm2Var;
        zab zabVar;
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
                        qm2Var = null;
                        break;
                    } else {
                        if (childAt == ((qm2) arrayList.get(i6)).e) {
                            qm2Var = (qm2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    }
                }
                if (qm2Var == null || (zabVar = qm2Var.n) == null || (i3 = zabVar.k0) <= 0 || (i4 = zabVar.l0) <= 0) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                } else {
                    if (zabVar.Q % 90 == 1) {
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
            qm2 qm2Var = (qm2) arrayList.get(i);
            if (qm2Var.n == null) {
                if (this.r != null) {
                    this.s = qm2Var;
                    break;
                }
                this.r = qm2Var;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            qm2 qm2Var2 = (qm2) arrayList.get(i2);
            qm2Var2.m = qm2Var2 == this.r;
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
            cameraView2.unlistenDraw(new nm2(this, b));
            hm.B2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, dve.e(-1, -1, op7.D1));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new nm2(this, b));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new nm2(this, b));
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
                nm2 nm2Var = this.x0;
                hm.r(nm2Var);
                nm2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                tm0 tm0Var = this.H;
                if (tm0Var != null) {
                    tm0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((qm2) arrayList.get(i2)).a = i2;
                }
            }
            this.q0 = false;
            this.v0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qm2 qm2Var = (qm2) obj;
                pm2 pm2Var = qm2Var.d;
                if (pm2Var != null) {
                    pm2Var.setAudioEnabled(z, true);
                    if (!z || this.r0) {
                        qm2Var.d.play();
                    } else {
                        qm2Var.d.pause();
                    }
                }
            }
            nm2 nm2Var = this.x0;
            hm.r(nm2Var);
            if (z) {
                this.p0 = System.currentTimeMillis();
                hm.d3(nm2Var, (long) (1000.0f / hm.r));
            }
        }
    }

    public void setPreviewView(ap8 ap8Var) {
        this.t0 = ap8Var;
    }

    public void setResetState(Runnable runnable) {
        this.n0 = runnable;
    }

    @Override // aw5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        te4.a(this, z);
    }

    public void setTimelineView(mvb mvbVar) {
        this.s0 = mvbVar;
    }
}
