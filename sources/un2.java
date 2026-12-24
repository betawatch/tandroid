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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public abstract class un2 extends FrameLayout implements f16 {
    public final int E;
    public final LinearGradient F;
    public final Matrix G;
    public final an0 H;
    public final qn2 I;
    public final gn J;
    public final gn[] K;
    public final gn L;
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
    public final n83 b;
    public float b0;
    public final p99 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public kn2 f;
    public boolean f0;
    public boolean g0;
    public final ArrayList h;
    public tn2 h0;
    public tn2 i0;
    public qn2 j0;
    public tn2 k0;
    public boolean l0;
    public Runnable m0;
    public final ArrayList n;
    public Runnable n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public tn2 r;
    public boolean r0;
    public tn2 s;
    public m5c s0;
    public cx8 t0;
    public boolean u0;
    public long v0;
    public final Paint w;
    public boolean w0;
    private final Path x;
    public final qn2 x0;
    public final float[] y;

    public un2(Activity activity, an0 an0Var, FrameLayout frameLayout, n83 n83Var) {
        super(activity);
        this.c = new p99(new qn2(this, (byte) 1));
        this.f = new kn2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.I = new qn2(this, (byte) 2);
        a73 a73Var = a73.h;
        this.J = new gn(this, 0L, 320L, a73Var);
        this.K = new gn[]{new gn(this, 0L, 320L, a73Var), new gn(this, 0L, 320L, a73Var), new gn(this, 0L, 320L, a73Var), new gn(this, 0L, 320L, a73Var), new gn(this, 0L, 320L, a73Var)};
        this.L = new gn(this, 0L, 320L, a73Var);
        this.M = new float[5];
        this.N = new float[5];
        this.Q = new RectF();
        this.R = new Path();
        this.T = true;
        this.r0 = true;
        this.u0 = true;
        this.x0 = new qn2(this, (byte) 3);
        this.H = an0Var;
        this.a = frameLayout;
        this.b = n83Var;
        setBackgroundColor(-14737633);
        tn2 tn2Var = new tn2(this);
        tn2Var.b((jn2) this.f.e.get(0), false);
        tn2Var.m = true;
        if (this.l0) {
            tn2Var.c.H();
        }
        arrayList.add(tn2Var);
        this.r = tn2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(bm.M(8.0f));
        int M = bm.M(300.0f);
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
            canvas.drawColor(p0c.p1(drawable.getAlpha() * f, -16777216));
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
        qn2 qn2Var = this.j0;
        if (qn2Var == null) {
            return true;
        }
        bm.r(qn2Var);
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
            ((tn2) obj).a(null);
        }
        q();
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
    public final void d(Canvas canvas, RectF rectF, tn2 tn2Var) {
        boolean z;
        ImageView imageView;
        CameraView cameraView;
        if (bm.n0 && tn2Var == this.k0) {
            return;
        }
        if (tn2Var == this.i0) {
            gn gnVar = this.L;
            if (gnVar.c > 0.0f) {
                canvas.save();
                this.R.rewind();
                RectF rectF2 = bm.P;
                rectF2.set(rectF);
                rectF2.inset(bm.M(10.0f) * gnVar.c, bm.M(10.0f) * gnVar.c);
                float M = bm.M(12.0f) * gnVar.c;
                this.R.addRoundRect(rectF2, M, M, Path.Direction.CW);
                canvas.clipPath(this.R);
                z = true;
                if (tn2Var != null) {
                    ImageReceiver imageReceiver = tn2Var.c;
                    if (tn2Var.n != null) {
                        TextureView textureView = tn2Var.e;
                        if (textureView == null || !tn2Var.f) {
                            imageReceiver.g0(rectF.left, rectF.top, rectF.width(), rectF.height());
                            if (!imageReceiver.g(canvas)) {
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
                if (!bm.n0) {
                    setCameraNeedsBlur(!this.o0);
                    if (this.e == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
                        g(0.75f, canvas, rectF, this.d);
                    } else {
                        RenderNode f = yn0.f(this.e);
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
                    g((tn2Var == null && tn2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
                } else {
                    c(canvas, this.S, rectF, (tn2Var == null || !tn2Var.m) ? 0.4f : 0.0f);
                }
                if (z) {
                }
            }
        }
        z = false;
        if (tn2Var != null) {
        }
        if (!bm.n0) {
        }
        cameraView = this.d;
        if (cameraView == null) {
        }
        g((tn2Var == null && tn2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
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
        an0 an0Var;
        tn2 tn2Var;
        int i;
        if (this.O == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            canvas2 = canvas;
        } else {
            RenderNode f5 = yn0.f(this.O);
            f5.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = f5.beginRecording();
        }
        super.dispatchDraw(canvas2);
        boolean i2 = i();
        gn gnVar = this.J;
        gn[] gnVarArr = this.K;
        float f6 = 0.0f;
        if (!i2 && !this.g0 && !this.f0) {
            float f7 = gnVar.c;
            kn2 kn2Var = this.f;
            if (f7 == kn2Var.c && gnVarArr[0].c == kn2Var.d[0]) {
                p99 p99Var = this.c;
                if (!p99Var.b && p99Var.d.c <= 0.0f) {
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
        float e = this.L.e(this.f0);
        float f8 = gnVar.f(false, this.f.c);
        int i3 = 0;
        while (true) {
            double d2 = i3;
            d = f8;
            double ceil = Math.ceil(d);
            fArr = this.N;
            fArr2 = this.M;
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
            if (i4 >= gnVarArr.length) {
                break;
            }
            gnVarArr[i4].f(false, 1.0f);
            i4++;
        }
        int i5 = 0;
        boolean z = false;
        float f9 = 0.0f;
        while (true) {
            arrayList = this.h;
            f2 = f;
            int size = arrayList.size();
            f3 = f6;
            rectF = this.Q;
            if (i5 >= size) {
                break;
            }
            tn2 tn2Var2 = (tn2) arrayList.get(i5);
            jn2 jn2Var = tn2Var2.h;
            int i6 = jn2Var.c;
            float f10 = e;
            int i7 = jn2Var.b;
            float f11 = f8;
            gn[] gnVarArr2 = gnVarArr;
            float f12 = gnVarArr[i6].f(false, jn2Var.a.d[i6]);
            if (this.g0 || this.f0) {
                i = i6;
                bm.Z1(tn2Var2.l, tn2Var2.j, tn2Var2.k, rectF);
            } else {
                i = i6;
                rectF.set((getMeasuredWidth() / f12) * i7, (getMeasuredHeight() / f11) * i6, (getMeasuredWidth() / f12) * (i7 + 1), (getMeasuredHeight() / f11) * (i + 1));
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f9 = Math.max(f9, rectF.bottom);
            if (f10 <= f3 || tn2Var2 != this.i0) {
                if (this.o0 && tn2Var2.d != null) {
                    z = true;
                }
                d(canvas2, rectF, tn2Var2);
            }
            i5++;
            f = f2;
            f6 = f3;
            e = f10;
            f8 = f11;
            gnVarArr = gnVarArr2;
        }
        float f13 = e;
        float f14 = f8;
        gn[] gnVarArr3 = gnVarArr;
        int i8 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i8 >= arrayList2.size()) {
                break;
            }
            tn2 tn2Var3 = (tn2) arrayList2.get(i8);
            jn2 jn2Var2 = tn2Var3.h;
            int i9 = jn2Var2.c;
            int i10 = jn2Var2.b;
            int i11 = i8;
            float f15 = gnVarArr3[i9].f(false, i9 >= this.f.d.length ? f2 : r13[i9]);
            rectF.set((getMeasuredWidth() / f15) * i10, (getMeasuredHeight() / f14) * i9, (getMeasuredWidth() / f15) * (i10 + 1), (i9 + 1) * (getMeasuredHeight() / f14));
            fArr2[i9] = Math.min(fArr2[i9], rectF.left);
            fArr[i9] = Math.max(fArr[i9], rectF.right);
            f9 = Math.max(f9, rectF.bottom);
            if (this.o0 && tn2Var3.d != null) {
                z = true;
            }
            d(canvas2, rectF, tn2Var3);
            i8 = i11 + 1;
        }
        if (this.f0) {
            f4 = f3;
        } else {
            int i12 = 0;
            while (i12 < Math.ceil(d)) {
                if (fArr2[i12] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f14) * i12, fArr2[i12], (getMeasuredHeight() / f14) * (i12 + 1));
                    d(canvas2, rectF, null);
                }
                if (fArr[i12] < getMeasuredWidth()) {
                    rectF.set(fArr[i12], (getMeasuredHeight() / f14) * i12, getMeasuredWidth(), (getMeasuredHeight() / f14) * (i12 + 1));
                    d(canvas2, rectF, null);
                }
                i12++;
                f3 = 0.0f;
            }
            if (f9 < getMeasuredHeight()) {
                f4 = 0.0f;
                rectF.set(0.0f, f9, getMeasuredWidth(), getMeasuredHeight());
                d(canvas2, rectF, null);
            } else {
                f4 = 0.0f;
            }
        }
        if (f13 > f4 && (tn2Var = this.i0) != null) {
            jn2 jn2Var3 = tn2Var.h;
            int i13 = jn2Var3.c;
            int i14 = jn2Var3.b;
            float f16 = gnVarArr3[i13].f(false, this.f.d[i13]);
            if (this.f0) {
                bm.Z1(tn2Var.l, tn2Var.j, tn2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / f16) * i14, (getMeasuredHeight() / f14) * i13, (getMeasuredWidth() / f16) * (i14 + 1), (getMeasuredHeight() / f14) * (i13 + 1));
            }
            canvas2.save();
            canvas2.translate(bm.V1(this.b0, this.d0, tn2Var.l) * f13, bm.V1(this.c0, this.e0, tn2Var.l) * f13);
            d(canvas2, rectF, tn2Var);
            canvas2.restore();
        }
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            tn2 tn2Var4 = (tn2) arrayList.get(i15);
            jn2 jn2Var4 = tn2Var4.h;
            float f17 = tn2Var4.b.f(false, 0.0f);
            if (f17 > 0.0f) {
                int i16 = jn2Var4.c;
                int i17 = jn2Var4.c;
                int i18 = jn2Var4.b;
                float f18 = gnVarArr3[i16].f(false, jn2Var4.a.d[i16]);
                if (this.g0 || this.f0) {
                    bm.Z1(tn2Var4.l, tn2Var4.j, tn2Var4.k, rectF);
                } else {
                    rectF.set((getMeasuredWidth() / f18) * i18, (getMeasuredHeight() / f14) * i17, (getMeasuredWidth() / f18) * (i18 + 1), (getMeasuredHeight() / f14) * (i17 + 1));
                }
                RectF rectF2 = bm.P;
                rectF2.set(rectF);
                rectF2.inset(bm.M(4.0f), bm.M(4.0f));
                Matrix matrix = this.G;
                matrix.reset();
                float f19 = rectF.left;
                int i19 = this.E;
                matrix.postTranslate(bm.V1(((float) Math.sqrt((i19 * i19) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - f17) + f19, 0.0f);
                matrix.postRotate(-25.0f);
                this.F.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(xw7.d4);
                this.x.rewind();
                jn2 jn2Var5 = tn2Var4.h;
                float M = (jn2Var5.b == 0 && jn2Var5.c == 0) ? bm.M(8.0f) : 0.0f;
                float[] fArr3 = this.y;
                fArr3[1] = M;
                fArr3[0] = M;
                jn2 jn2Var6 = tn2Var4.h;
                float M2 = (jn2Var6.b == jn2Var6.a.b + (-1) && jn2Var6.c == 0) ? bm.M(8.0f) : 0.0f;
                fArr3[2] = M2;
                fArr3[1] = M2;
                jn2 jn2Var7 = tn2Var4.h;
                int i20 = jn2Var7.b;
                kn2 kn2Var2 = jn2Var7.a;
                float M3 = (i20 == kn2Var2.b + (-1) && jn2Var7.c == kn2Var2.c + (-1)) ? bm.M(8.0f) : 0.0f;
                fArr3[4] = M3;
                fArr3[3] = M3;
                jn2 jn2Var8 = tn2Var4.h;
                float M4 = (jn2Var8.b == 0 && jn2Var8.c == jn2Var8.a.c + (-1)) ? bm.M(8.0f) : 0.0f;
                fArr3[6] = M4;
                fArr3[5] = M4;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                canvas2.drawPath(this.x, paint);
            }
        }
        if (z && (an0Var = this.H) != null) {
            an0Var.d();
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
        gn[] gnVarArr;
        RectF rectF;
        boolean z;
        tn2 tn2Var;
        qn2 qn2Var;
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
        gn gnVar = this.J;
        float f = gnVar.c;
        int i = 0;
        while (true) {
            arrayList = this.h;
            int size = arrayList.size();
            gnVarArr = this.K;
            rectF = this.Q;
            if (i >= size) {
                z = z2;
                tn2Var = null;
                break;
            }
            tn2Var = (tn2) arrayList.get(i);
            jn2 jn2Var = tn2Var.h;
            int i2 = jn2Var.c;
            int i3 = jn2Var.b;
            float f2 = gnVarArr[i2].c;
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
            this.h0 = tn2Var;
            if (tn2Var != null) {
                qn2 qn2Var2 = new qn2(this, b);
                this.j0 = qn2Var2;
                bm.h3(qn2Var2, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 2) {
            if (s7f.a(motionEvent.getX(), motionEvent.getY(), this.W, this.a0) > bm.e * 1.2f && (qn2Var = this.j0) != null) {
                bm.r(qn2Var);
                this.j0 = null;
            }
            if (!this.f0 && getFilledProgress() >= 1.0f && this.h0 != null && tn2Var != null && s7f.a(motionEvent.getX(), motionEvent.getY(), this.W, this.a0) > bm.e * 1.2f) {
                this.f0 = z;
                this.i0 = this.h0;
                this.d0 = 0.0f;
                this.b0 = 0.0f;
                this.e0 = 0.0f;
                this.c0 = 0.0f;
                invalidate();
                qn2 qn2Var3 = this.j0;
                if (qn2Var3 != null) {
                    bm.r(qn2Var3);
                    this.j0 = null;
                }
            } else if (this.f0 && this.i0 != null) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float f3 = gnVar.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    jn2 jn2Var2 = ((tn2) arrayList.get(i4)).h;
                    int i5 = jn2Var2.c;
                    int i6 = jn2Var2.b;
                    float f4 = gnVarArr[i5].c;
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
                    jn2 jn2Var3 = this.i0.h;
                    int i7 = jn2Var3.c;
                    int i8 = jn2Var3.b;
                    float f6 = gnVarArr[i7].c;
                    rectF.set((getMeasuredWidth() / f6) * i8, (getMeasuredHeight() / f5) * i7, (getMeasuredWidth() / f6) * (i8 + 1), (getMeasuredHeight() / f5) * (i7 + 1));
                    this.b0 = this.d0;
                    this.c0 = this.e0;
                    this.W = rectF.centerX();
                    this.a0 = rectF.centerY();
                }
                this.d0 = motionEvent.getX() - this.W;
                this.e0 = motionEvent.getY() - this.a0;
                invalidate();
            } else if (this.h0 != tn2Var) {
                this.h0 = null;
                qn2 qn2Var4 = this.j0;
                if (qn2Var4 != null) {
                    bm.r(qn2Var4);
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
                    qn2 qn2Var5 = this.j0;
                    if (qn2Var5 == null) {
                        return z3;
                    }
                    bm.r(qn2Var5);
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
        if (view == this.d && bm.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // f16
    public final void e(RectF rectF) {
        tn2 tn2Var = this.k0;
        if (tn2Var == null) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            return;
        }
        jn2 jn2Var = tn2Var.h;
        kn2 kn2Var = jn2Var.a;
        int i = jn2Var.b;
        int i2 = jn2Var.c;
        float f = kn2Var.c;
        float f2 = this.K[i2].f(false, kn2Var.d[i2]);
        rectF.set((getMeasuredWidth() / f2) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / f2) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
    }

    @Override // f16
    public final void f(Canvas canvas, float f) {
        tn2 tn2Var = this.k0;
        if (tn2Var != null) {
            jn2 jn2Var = tn2Var.h;
            kn2 kn2Var = jn2Var.a;
            int i = jn2Var.b;
            int i2 = jn2Var.c;
            float f2 = kn2Var.c;
            float f3 = this.K[i2].f(false, kn2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / f3) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / f3) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.Q;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            d(canvas, rectF, this.k0);
        }
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        p99 p99Var;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (bm.n0) {
                TextureView textureView = view instanceof TextureView ? (TextureView) view : view instanceof CameraView ? ((CameraView) view).getTextureView() : null;
                if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                    canvas.scale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
            } else {
                view.draw(canvas);
            }
            if (f > 0.0f) {
                canvas.drawColor(p0c.p1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view != this.d || (p99Var = this.c) == null) {
                return;
            }
            p99Var.a(canvas, rectF);
        }
    }

    public Object getBlurRenderNode() {
        Shader.TileMode tileMode;
        if (this.O == null && Build.VERSION.SDK_INT >= 31) {
            this.O = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.P = renderNode;
            float M = bm.M(32.0f);
            float M2 = bm.M(32.0f);
            tileMode = Shader.TileMode.DECAL;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(M, M2, tileMode));
        }
        return this.P;
    }

    public ArrayList<hkb> getContent() {
        ArrayList<hkb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            hkb hkbVar = ((tn2) obj).n;
            if (hkbVar != null) {
                arrayList.add(hkbVar);
            }
        }
        return arrayList;
    }

    public tn2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        tn2 mainPart;
        hkb hkbVar;
        if (!this.o0 || (mainPart = getMainPart()) == null || (hkbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((long) ((hkbVar.W - hkbVar.V) * hkbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return i2;
            }
            if (((tn2) arrayList.get(i)).n != null) {
                i2++;
            }
            i++;
        }
    }

    public float getFilledProgress() {
        return getFilledCount() / getTotalCount();
    }

    public kn2 getLayout() {
        return this.f;
    }

    public tn2 getMainPart() {
        tn2 tn2Var = null;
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
            tn2 tn2Var2 = (tn2) obj;
            hkb hkbVar = tn2Var2.n;
            if (hkbVar != null && hkbVar.K) {
                long j2 = hkbVar.h0;
                sn2 sn2Var = tn2Var2.d;
                if (sn2Var != null && sn2Var.getDuration() > 0) {
                    j2 = tn2Var2.d.getDuration();
                }
                if (j2 > j) {
                    tn2Var = tn2Var2;
                    j = j2;
                }
            }
        }
        return tn2Var;
    }

    public tn2 getNext() {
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
            i = ho4.g(((tn2) arrayList2.get(i)).a, i, 1, arrayList);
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
        tn2 mainPart = getMainPart();
        if (mainPart != null) {
            hkb hkbVar = mainPart.n;
            j = hkbVar.X + ((long) (hkbVar.V * hkbVar.h0));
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
        RenderNode f = yn0.f(this.O);
        f.endRecording();
        canvas.drawRenderNode(f);
        Object obj = this.P;
        if (obj != null) {
            RenderNode f2 = yn0.f(obj);
            f2.setPosition(0, 0, getWidth(), getHeight());
            f2.beginRecording().drawRenderNode(f);
            f2.endRecording();
        }
    }

    public final boolean i() {
        return this.f.e.size() > 1;
    }

    public final void j(RectF rectF, jn2 jn2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = bm.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        int[] iArr = jn2Var.a.d;
        int i = jn2Var.c;
        float f = measuredWidth / iArr[i];
        float f2 = measuredHeight / r1.c;
        rectF.set(jn2Var.b * f, i * f2, f * (r6 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, jn2 jn2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = bm.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, jn2Var);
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

    public final boolean l(hkb hkbVar) {
        if (hkbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                hkb hkbVar2 = ((tn2) obj).n;
                if (hkbVar2 != null && hkbVar2.K && hkbVar2.P > 0.0f) {
                    hkbVar.P = 0.0f;
                    break;
                }
            }
        }
        tn2 tn2Var = this.r;
        if (tn2Var != null) {
            tn2Var.a(hkbVar);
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
                qn2 qn2Var = this.x0;
                bm.r(qn2Var);
                qn2Var.run();
            }
        }
    }

    public final void n(hkb hkbVar) {
        if (hkbVar == null || hkbVar.T == null) {
            b();
            return;
        }
        o(hkbVar.S);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            ((tn2) arrayList.get(i)).a((hkb) hkbVar.T.get(i));
            i++;
        }
    }

    public final void o(kn2 kn2Var) {
        if (kn2Var == null) {
            kn2Var = new kn2(".");
        }
        ArrayList arrayList = kn2Var.e;
        this.f = kn2Var;
        qn2 qn2Var = this.I;
        bm.r(qn2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i >= Math.max(size, arrayList2.size())) {
                q();
                invalidate();
                bm.h3(qn2Var, 360L);
                return;
            }
            jn2 jn2Var = i < arrayList.size() ? (jn2) arrayList.get(i) : null;
            tn2 tn2Var = i < arrayList2.size() ? (tn2) arrayList2.get(i) : null;
            if (tn2Var == null && jn2Var != null) {
                tn2 tn2Var2 = new tn2(this);
                if (this.l0) {
                    tn2Var2.c.H();
                }
                tn2Var2.b(jn2Var, true);
                arrayList2.add(tn2Var2);
            } else if (jn2Var != null) {
                tn2Var.b(jn2Var, true);
            } else if (tn2Var != null) {
                this.n.add(tn2Var);
                arrayList2.remove(tn2Var);
                tn2Var.b(null, true);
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
                ((tn2) arrayList.get(i)).c.H();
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
                bm.r(this.x0);
                return;
            } else {
                ((tn2) arrayList.get(i)).c.J();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        tn2 tn2Var;
        hkb hkbVar;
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
                        tn2Var = null;
                        break;
                    } else {
                        if (childAt == ((tn2) arrayList.get(i6)).e) {
                            tn2Var = (tn2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    }
                }
                if (tn2Var == null || (hkbVar = tn2Var.n) == null || (i3 = hkbVar.k0) <= 0 || (i4 = hkbVar.l0) <= 0) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                } else {
                    if (hkbVar.Q % 90 == 1) {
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
            tn2 tn2Var = (tn2) arrayList.get(i);
            if (tn2Var.n == null) {
                if (this.r != null) {
                    this.s = tn2Var;
                    break;
                }
                this.r = tn2Var;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tn2 tn2Var2 = (tn2) arrayList.get(i2);
            tn2Var2.m = tn2Var2 == this.r;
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
            cameraView2.unlistenDraw(new qn2(this, b));
            bm.F2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, n6f.e(-1, -1, xw7.D1));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new qn2(this, b));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new qn2(this, b));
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
                qn2 qn2Var = this.x0;
                bm.r(qn2Var);
                qn2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                an0 an0Var = this.H;
                if (an0Var != null) {
                    an0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((tn2) arrayList.get(i2)).a = i2;
                }
            }
            this.q0 = false;
            this.v0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tn2 tn2Var = (tn2) obj;
                sn2 sn2Var = tn2Var.d;
                if (sn2Var != null) {
                    sn2Var.setAudioEnabled(z, true);
                    if (!z || this.r0) {
                        tn2Var.d.play();
                    } else {
                        tn2Var.d.pause();
                    }
                }
            }
            qn2 qn2Var = this.x0;
            bm.r(qn2Var);
            if (z) {
                this.p0 = System.currentTimeMillis();
                bm.h3(qn2Var, (long) (1000.0f / bm.r));
            }
        }
    }

    public void setPreviewView(cx8 cx8Var) {
        this.t0 = cx8Var;
    }

    public void setResetState(Runnable runnable) {
        this.n0 = runnable;
    }

    @Override // f16
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        ho4.a(this, z);
    }

    public void setTimelineView(m5c m5cVar) {
        this.s0 = m5cVar;
    }
}
