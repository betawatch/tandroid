package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Property;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s extends y36 {
    public static final OvershootInterpolator M2 = new OvershootInterpolator(1.1f);
    public float A0;
    public final RectF A1;
    public boolean A2;
    public float B0;
    public final RectF B1;
    public float B2;
    public float C0;
    public final Matrix C1;
    public float C2;
    public float D0;
    public final Paint D1;
    public float D2;
    public int E0;
    public boolean E1;
    public float E2;
    public int F0;
    public boolean F1;
    public int F2;
    public boolean G0;
    public int G1;
    public final Paint G2;
    public final me H;
    public boolean H0;
    private final Path H1;
    public ValueAnimator H2;
    public final p36 I;
    public float I0;
    public float I1;
    public final View I2;
    public final q36 J;
    public int J0;
    public float J1;
    public io0 J2;
    public final z8c K;
    public long K0;
    public float K1;
    public ValueAnimator K2;
    public final lt4 L;
    public boolean L0;
    public boolean L1;
    public int L2;
    public final lt4 M;
    public boolean M0;
    public long M1;
    public final ImageView N;
    public final i36 N0;
    public long N1;
    public final int[] O;
    public boolean O0;
    public final z1d O1;
    public final Matrix P;
    public boolean P0;
    public float P1;
    public final float[] Q;
    public boolean Q0;
    public int Q1;
    public final Paint R;
    public boolean R0;
    public final float[] R1;
    public final int[] S;
    public final Rect S0;
    public final float[] S1;
    public final w1d T;
    public int T0;
    public boolean T1;
    public final w1d U;
    public final d71 U0;
    public boolean U1;
    public f7a V;
    public final s1d V0;
    public volatile float[] V1;
    public d7a W;
    public boolean W0;
    private final Path W1;
    public boolean X0;
    public long X1;
    public byte Y0;
    public final m36 Y1;
    public float Z0;
    public final f2d Z1;
    public e7a a0;
    public float a1;
    public float a2;
    public x6a b0;
    public float b1;
    public ValueAnimator b2;
    public p4c c0;
    public float c1;
    public final int[] c2;
    public n0d d0;
    public float d1;
    public final v1d d2;
    public s36 e0;
    public float e1;
    public final RectF e2;
    public final u36 f;
    public boolean f0;
    public float f1;
    public final RectF f2;
    public boolean g0;
    public boolean g1;
    public boolean g2;
    public final h8c h;
    public AnimatorSet h0;
    public boolean h1;
    public boolean h2;
    public ValueAnimator i0;
    public float i1;
    public boolean i2;
    public ValueAnimator j0;
    public float j1;
    public boolean j2;
    public boolean k0;
    public float k1;
    public float k2;
    public boolean l0;
    public float l1;
    public Bitmap l2;
    public boolean m0;
    public long m1;
    public long m2;
    public final int n;
    public boolean n0;
    public VelocityTracker n1;
    public float n2;
    public boolean o0;
    public boolean o1;
    public ValueAnimator o2;
    public int p0;
    public final m36 p1;
    public ValueAnimator p2;
    public int q0;
    public long q1;
    public boolean q2;
    public final int r;
    public boolean r0;
    public float r1;
    public boolean r2;
    public final boolean s;
    public boolean s0;
    public Bitmap s1;
    public float s2;
    public boolean t0;
    public long t1;
    public final int[] t2;
    public boolean u0;
    public float u1;
    public float u2;
    public boolean v0;
    public float v1;
    public final oo4 v2;
    public final View w;
    public long w0;
    public float w1;
    public float w2;
    public final r36 x;
    public int x0;
    public float x1;
    public ValueAnimator x2;
    public final i6a y;
    public Bitmap y0;
    public float y1;
    public GradientDrawable y2;
    public long z0;
    public float z1;
    public o36 z2;

    public s(Context context, u36 u36Var, h8c h8cVar, boolean z) {
        super(context);
        this.n = hwc.w0;
        this.O = new int[2];
        this.P = new Matrix();
        this.Q = new float[9];
        this.R = new Paint(3);
        this.S = new int[2];
        this.E0 = -1;
        this.F0 = -1;
        this.I0 = Float.NaN;
        final byte b = 1;
        this.N0 = new i36(this, b);
        this.S0 = new Rect();
        this.b1 = 0.71f;
        this.c1 = 0.29f;
        this.p1 = new m36(this, b);
        this.A1 = new RectF();
        this.B1 = new RectF();
        this.C1 = new Matrix();
        this.D1 = new Paint(3);
        this.H1 = new Path();
        this.R1 = new float[512];
        this.S1 = new float[512];
        this.W1 = new Path();
        final byte b2 = 0;
        this.Y1 = new m36(this, b2);
        this.a2 = 1.0f;
        this.c2 = new int[2];
        this.e2 = new RectF();
        this.f2 = new RectF();
        this.k2 = Float.NaN;
        this.n2 = Float.NaN;
        this.q2 = true;
        this.s2 = 1.0f;
        this.t2 = new int[2];
        this.u2 = 1.0f;
        byte b3 = 11;
        this.v2 = new oo4(this, b3);
        this.B2 = pq7.f1().getFloat("vm_flash_level", 1.0f);
        this.F2 = -1;
        this.G2 = new Paint(1);
        this.L2 = -1;
        this.f = u36Var;
        this.h = h8cVar;
        this.r = u36Var.getClassGuid();
        this.s = u36Var.B();
        this.w = u36Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.I2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.s9 = 0.0f;
        addView(view, mgf.e(-1, -1, j38.D1));
        r36 r36Var = new r36(this, context);
        this.x = r36Var;
        i6a i6aVar = new i6a(context);
        this.y = i6aVar;
        me meVar = new me((byte) 28, context, (Object) this);
        this.H = meVar;
        p36 p36Var = new p36(b2, context, this);
        p36Var.setOpaque(false);
        p36Var.setClickable(true);
        p36Var.setCameraDistance(cn.M(8000.0f));
        this.I = p36Var;
        meVar.addView(p36Var, mgf.e(-1, -1, j38.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        q36 q36Var = new q36(this, context, paint);
        this.J = q36Var;
        q36Var.setOutlineProvider(new co0(this, (byte) 6));
        q36Var.setClipToOutline(true);
        meVar.addView(q36Var, mgf.e(-1, -1, j38.D1));
        f2d f2dVar = new f2d(context);
        this.Z1 = f2dVar;
        f2dVar.setListener(new j36(this));
        meVar.addView(f2dVar, mgf.e(-1, -1, j38.D1));
        i6aVar.addView(meVar, mgf.d(-1, -1.0f, j38.D1, 32.0f, 32.0f, 32.0f, 32.0f));
        i6aVar.setArcInset(cn.M(32.0f));
        i6aVar.setDayTheme(h8cVar == null || !h8cVar.a());
        r36Var.addView(i6aVar, mgf.e(-1, -1, j38.D1));
        int i = cn.v;
        addView(r36Var, new FrameLayout.LayoutParams(i, i, 49));
        v1d v1dVar = new v1d(context);
        this.d2 = v1dVar;
        v1dVar.a = new x44(this, u36Var, b3);
        addView(v1dVar, mgf.e(-1, -1, j38.D1));
        z8c z8cVar = new z8c((byte) 8, context, this);
        this.K = z8cVar;
        z8cVar.setOrientation(0);
        z8cVar.setClipChildren(false);
        z8cVar.setClipToPadding(false);
        addView(z8cVar, mgf.e(-2, 50, 51));
        lt4 lt4Var = new lt4(context);
        this.L = lt4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        lt4Var.setScaleType(scaleType);
        lt4Var.setContentDescription(xo6.M0(2131754747, null));
        lt4Var.setOnClickListener(new View.OnClickListener(this) { // from class: l36
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                e7a e7aVar;
                e7a e7aVar2;
                int i2;
                byte b4 = b2;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.V != null && (e7aVar = sVar.a0) != null && sVar.b0 != null && e7aVar.a() && !sVar.s0) {
                            y6a y6aVar = sVar.b0.a;
                            y6a y6aVar2 = y6a.a;
                            if (y6aVar == y6aVar2) {
                                y6aVar2 = y6a.b;
                            }
                            if (sVar.W0 && sVar.Z0 > 0.95f) {
                                sVar.R();
                                w1d w1dVar = sVar.T;
                                w1dVar.o = w1dVar.n;
                                w1dVar.p += 180.0f;
                                w1dVar.q = SystemClock.uptimeMillis();
                                w1dVar.invalidateSelf();
                                break;
                            } else {
                                v5a v5aVar = sVar.V.l.v;
                                if (v5aVar != null) {
                                    v5aVar.O0 = true;
                                    v5aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                f7a f7aVar = sVar.V;
                                f7aVar.getClass();
                                f7a.C();
                                if (!f7aVar.q()) {
                                    if (f7aVar.u != y6aVar2) {
                                        f7aVar.o.b("camera facing requested: " + f7aVar.u + " -> " + y6aVar2 + ", state=" + dg9.B(f7aVar.k0));
                                        f7aVar.u = y6aVar2;
                                        int i3 = f7aVar.k0;
                                        if (i3 == 3 || i3 == 2) {
                                            boolean z3 = f7aVar.z;
                                            f7aVar.g();
                                            f7aVar.A = z3 && f7aVar.k0 == 3;
                                            d5a d5aVar = f7aVar.l;
                                            d5aVar.E = y6aVar2;
                                            Handler handler = d5aVar.n;
                                            if (d5aVar.V && handler != null) {
                                                handler.post(new hw9(d5aVar, y6aVar2, (byte) 13));
                                                z2 = true;
                                            }
                                            f7aVar.D = z2;
                                        }
                                        f7aVar.t();
                                        f7aVar.u();
                                    }
                                    w1d w1dVar2 = sVar.T;
                                    w1dVar2.o = w1dVar2.n;
                                    w1dVar2.p += 180.0f;
                                    w1dVar2.q = SystemClock.uptimeMillis();
                                    w1dVar2.invalidateSelf();
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        sVar.V();
                        break;
                    default:
                        if (sVar.V != null && (e7aVar2 = sVar.a0) != null && e7aVar2.a()) {
                            boolean z4 = sVar.W0;
                            sVar.W0 = !z4;
                            if (z4 && !sVar.X0 && sVar.Z0 > 0.95f && sVar.f1 < 0.001f) {
                                p36 p36Var2 = sVar.I;
                                int width = p36Var2.getWidth();
                                int height = p36Var2.getHeight();
                                if (width > 0 && height > 0 && p36Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = p36Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.b1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.c1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.b1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.c1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 < 4 || (i2 = min2 - max2) < 4) {
                                                bitmap.recycle();
                                            } else {
                                                Bitmap bitmap2 = sVar.s1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.s1 = Bitmap.createBitmap(bitmap, max, max2, i6, i2);
                                                bitmap.recycle();
                                                sVar.A1.set(0.0f, 0.0f, sVar.s1.getWidth(), sVar.s1.getHeight());
                                                sVar.u1 = ((max + min) / 2.0f) / f;
                                                sVar.v1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.w1 = (i6 / 2.0f) / f;
                                                sVar.x1 = sVar.I1;
                                                sVar.y1 = sVar.J1;
                                                sVar.z1 = sVar.K1;
                                                Paint paint2 = sVar.D1;
                                                Bitmap bitmap3 = sVar.s1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.t1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.a1 = 0.0f;
                                                sVar.Z0 = 0.0f;
                                                sVar.F();
                                                me meVar2 = sVar.H;
                                                if (meVar2 != null) {
                                                    meVar2.invalidate();
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.s1 = null;
                                    }
                                }
                            }
                            if (!sVar.W0 && sVar.X0) {
                                sVar.R();
                            }
                            sVar.T();
                            s1d s1dVar = sVar.V0;
                            if (s1dVar != null) {
                                s1dVar.a(sVar.W0);
                            }
                            try {
                                sVar.U0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.Q();
                            break;
                        }
                        break;
                }
            }
        });
        lt4 lt4Var2 = new lt4(context);
        this.M = lt4Var2;
        lt4Var2.setScaleType(scaleType);
        lt4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: l36
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                e7a e7aVar;
                e7a e7aVar2;
                int i2;
                byte b4 = b;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.V != null && (e7aVar = sVar.a0) != null && sVar.b0 != null && e7aVar.a() && !sVar.s0) {
                            y6a y6aVar = sVar.b0.a;
                            y6a y6aVar2 = y6a.a;
                            if (y6aVar == y6aVar2) {
                                y6aVar2 = y6a.b;
                            }
                            if (sVar.W0 && sVar.Z0 > 0.95f) {
                                sVar.R();
                                w1d w1dVar = sVar.T;
                                w1dVar.o = w1dVar.n;
                                w1dVar.p += 180.0f;
                                w1dVar.q = SystemClock.uptimeMillis();
                                w1dVar.invalidateSelf();
                                break;
                            } else {
                                v5a v5aVar = sVar.V.l.v;
                                if (v5aVar != null) {
                                    v5aVar.O0 = true;
                                    v5aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                f7a f7aVar = sVar.V;
                                f7aVar.getClass();
                                f7a.C();
                                if (!f7aVar.q()) {
                                    if (f7aVar.u != y6aVar2) {
                                        f7aVar.o.b("camera facing requested: " + f7aVar.u + " -> " + y6aVar2 + ", state=" + dg9.B(f7aVar.k0));
                                        f7aVar.u = y6aVar2;
                                        int i3 = f7aVar.k0;
                                        if (i3 == 3 || i3 == 2) {
                                            boolean z3 = f7aVar.z;
                                            f7aVar.g();
                                            f7aVar.A = z3 && f7aVar.k0 == 3;
                                            d5a d5aVar = f7aVar.l;
                                            d5aVar.E = y6aVar2;
                                            Handler handler = d5aVar.n;
                                            if (d5aVar.V && handler != null) {
                                                handler.post(new hw9(d5aVar, y6aVar2, (byte) 13));
                                                z2 = true;
                                            }
                                            f7aVar.D = z2;
                                        }
                                        f7aVar.t();
                                        f7aVar.u();
                                    }
                                    w1d w1dVar2 = sVar.T;
                                    w1dVar2.o = w1dVar2.n;
                                    w1dVar2.p += 180.0f;
                                    w1dVar2.q = SystemClock.uptimeMillis();
                                    w1dVar2.invalidateSelf();
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        sVar.V();
                        break;
                    default:
                        if (sVar.V != null && (e7aVar2 = sVar.a0) != null && e7aVar2.a()) {
                            boolean z4 = sVar.W0;
                            sVar.W0 = !z4;
                            if (z4 && !sVar.X0 && sVar.Z0 > 0.95f && sVar.f1 < 0.001f) {
                                p36 p36Var2 = sVar.I;
                                int width = p36Var2.getWidth();
                                int height = p36Var2.getHeight();
                                if (width > 0 && height > 0 && p36Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = p36Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.b1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.c1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.b1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.c1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 < 4 || (i2 = min2 - max2) < 4) {
                                                bitmap.recycle();
                                            } else {
                                                Bitmap bitmap2 = sVar.s1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.s1 = Bitmap.createBitmap(bitmap, max, max2, i6, i2);
                                                bitmap.recycle();
                                                sVar.A1.set(0.0f, 0.0f, sVar.s1.getWidth(), sVar.s1.getHeight());
                                                sVar.u1 = ((max + min) / 2.0f) / f;
                                                sVar.v1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.w1 = (i6 / 2.0f) / f;
                                                sVar.x1 = sVar.I1;
                                                sVar.y1 = sVar.J1;
                                                sVar.z1 = sVar.K1;
                                                Paint paint2 = sVar.D1;
                                                Bitmap bitmap3 = sVar.s1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.t1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.a1 = 0.0f;
                                                sVar.Z0 = 0.0f;
                                                sVar.F();
                                                me meVar2 = sVar.H;
                                                if (meVar2 != null) {
                                                    meVar2.invalidate();
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.s1 = null;
                                    }
                                }
                            }
                            if (!sVar.W0 && sVar.X0) {
                                sVar.R();
                            }
                            sVar.T();
                            s1d s1dVar = sVar.V0;
                            if (s1dVar != null) {
                                s1dVar.a(sVar.W0);
                            }
                            try {
                                sVar.U0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.Q();
                            break;
                        }
                        break;
                }
            }
        });
        lt4Var2.setOnLongClickListener(new av(this, (byte) 5));
        lt4Var2.setOnTouchListener(new View.OnTouchListener(this) { // from class: h36
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:193:0x01e9  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x025e  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x02b8  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                float f;
                boolean z2;
                float f2;
                ae4 ae4Var;
                VelocityTracker velocityTracker;
                byte b4 = b;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        f2d f2dVar2 = sVar.Z1;
                        if (sVar.V == null || sVar.a0 == null) {
                            return false;
                        }
                        if (sVar.W0 && sVar.Z0 >= 0.95f && view2.getWidth() != 0) {
                            float width = view2.getWidth();
                            float height = view2.getHeight();
                            float x = motionEvent.getX() / width;
                            float y = motionEvent.getY() / height;
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 0) {
                                if (actionMasked != 1) {
                                    if (actionMasked == 2) {
                                        if (sVar.h1) {
                                            VelocityTracker velocityTracker2 = sVar.n1;
                                            if (velocityTracker2 != null) {
                                                velocityTracker2.addMovement(motionEvent);
                                            }
                                            if (!sVar.g1 && Math.hypot((x - sVar.i1) * width, (y - sVar.j1) * height) > cn.M(8.0f)) {
                                                sVar.g1 = true;
                                                sVar.Q();
                                            }
                                            if (sVar.g1) {
                                                float f3 = x + sVar.k1;
                                                float f4 = y + sVar.l1;
                                                float G = s.G(f3, 0.19800001f, 0.802f);
                                                float G2 = s.G(f4, 0.1872f, 0.7912f);
                                                sVar.b1 = G;
                                                sVar.c1 = G2;
                                                sVar.F();
                                            }
                                            f = 1.0f;
                                            z2 = true;
                                        }
                                        f = 1.0f;
                                    } else if (actionMasked != 3) {
                                        z2 = sVar.h1;
                                        f = 1.0f;
                                    }
                                }
                                if (sVar.h1) {
                                    sVar.h1 = false;
                                    VelocityTracker velocityTracker3 = sVar.n1;
                                    if (velocityTracker3 != null) {
                                        velocityTracker3.addMovement(motionEvent);
                                        sVar.n1.computeCurrentVelocity(1000);
                                    }
                                    if (sVar.g1) {
                                        VelocityTracker velocityTracker4 = sVar.n1;
                                        float xVelocity = velocityTracker4 != null ? velocityTracker4.getXVelocity() / width : 0.0f;
                                        VelocityTracker velocityTracker5 = sVar.n1;
                                        float yVelocity = velocityTracker5 != null ? velocityTracker5.getYVelocity() / height : 0.0f;
                                        float f5 = (xVelocity * 0.12f) + sVar.b1;
                                        float f6 = (0.12f * yVelocity) + sVar.c1;
                                        boolean z3 = f5 >= 0.5f;
                                        boolean z4 = f6 >= 0.5f;
                                        byte b5 = z3 ? z4 ? (byte) 1 : (byte) 0 : z4 ? (byte) 2 : (byte) 3;
                                        f = 1.0f;
                                        float hypot = (float) Math.hypot(xVelocity, yVelocity);
                                        if (hypot > 1.2f) {
                                            xVelocity = (xVelocity * 1.2f) / hypot;
                                        }
                                        sVar.d1 = xVelocity;
                                        if (hypot > 1.2f) {
                                            yVelocity = (yVelocity * 1.2f) / hypot;
                                        }
                                        sVar.e1 = yVelocity;
                                        sVar.g1 = false;
                                        if (b5 != sVar.Y0) {
                                            sVar.Y0 = b5;
                                            s1d s1dVar = sVar.V0;
                                            if (s1dVar != null) {
                                                s1dVar.b(b5);
                                            }
                                        }
                                        view2.performHapticFeedback(3);
                                    } else {
                                        f = 1.0f;
                                        if (motionEvent.getActionMasked() == 1) {
                                            sVar.R();
                                            view2.performHapticFeedback(3);
                                        }
                                        velocityTracker = sVar.n1;
                                        if (velocityTracker != null) {
                                            velocityTracker.recycle();
                                            sVar.n1 = null;
                                        }
                                        sVar.Q();
                                        z2 = true;
                                    }
                                    velocityTracker = sVar.n1;
                                    if (velocityTracker != null) {
                                    }
                                    sVar.Q();
                                    z2 = true;
                                }
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                                if (((float) Math.hypot(x - sVar.b1, y - sVar.c1)) <= 0.22500001f) {
                                    sVar.h1 = true;
                                    sVar.g1 = false;
                                    sVar.i1 = x;
                                    sVar.j1 = y;
                                    sVar.k1 = sVar.b1 - x;
                                    sVar.l1 = sVar.c1 - y;
                                    motionEvent.getEventTime();
                                    VelocityTracker velocityTracker6 = sVar.n1;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    sVar.n1 = obtain;
                                    obtain.addMovement(motionEvent);
                                    z2 = true;
                                }
                            }
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.G0 || sVar.W0 || !sVar.a0.a() || !f2dVar2.d(motionEvent))) {
                                if (motionEvent.getActionMasked() != 0) {
                                    ValueAnimator valueAnimator = sVar.i0;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    sVar.G0 = false;
                                    sVar.E0 = motionEvent.getPointerId(0);
                                    sVar.F0 = -1;
                                    int i2 = sVar.a0.a;
                                    if (i2 == 5) {
                                        ImageView imageView = sVar.N;
                                        f7a f7aVar = sVar.V;
                                        if (f7aVar != null && i2 == 5) {
                                            boolean z5 = sVar.m0;
                                            sVar.m0 = !z5;
                                            f7a.C();
                                            if (f7aVar.k0 == 5 && (ae4Var = f7aVar.e0) != null) {
                                                ae4Var.R(!z5 ? 0.0f : f);
                                            }
                                            n0d n0dVar = sVar.d0;
                                            if (n0dVar != null) {
                                                n0dVar.u = sVar.m0;
                                            }
                                            imageView.animate().cancel();
                                            j19.t(imageView.animate(), sVar.m0 ? f : 0.0f, 180L);
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2 && sVar.a0.a()) {
                                    sVar.E0 = motionEvent.getPointerId(0);
                                    sVar.F0 = motionEvent.getPointerId(1);
                                    float hypot2 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                    sVar.C0 = hypot2;
                                    sVar.G0 = hypot2 > 0.0f;
                                    sVar.D0 = 0.0f;
                                } else if (motionEvent.getActionMasked() == 2 && sVar.G0) {
                                    int findPointerIndex = motionEvent.findPointerIndex(sVar.E0);
                                    int findPointerIndex2 = motionEvent.findPointerIndex(sVar.F0);
                                    if (findPointerIndex < 0 || findPointerIndex2 < 0) {
                                        sVar.s();
                                    } else {
                                        float hypot3 = ((float) Math.hypot(motionEvent.getX(findPointerIndex2) - motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex2) - motionEvent.getY(findPointerIndex))) / sVar.C0;
                                        x6a x6aVar = sVar.b0;
                                        float f7 = x6aVar == null ? f : x6aVar.d;
                                        float max = (Math.max(0.0f, hypot3 - f) / 1.5f) + f;
                                        if (f7 <= f) {
                                            f2 = f;
                                        } else {
                                            f2 = f;
                                            r4 = Math.max(0.0f, Math.min(f2, (max - f) / (f7 - f)));
                                        }
                                        sVar.D0 = r4;
                                        sVar.V.E(r4);
                                        if (!sVar.W0) {
                                            float max2 = ((Math.max(1.01f, f7) - f2) * sVar.D0) + f2;
                                            f2dVar2.removeCallbacks(f2dVar2.N);
                                            f2dVar2.n = max2;
                                            if (!f2dVar2.w) {
                                                f2dVar2.setShown(true);
                                            }
                                            f2dVar2.x = true;
                                            f2dVar2.removeCallbacks(f2dVar2.M);
                                            f2dVar2.invalidate();
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 6 && sVar.G0) {
                                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                                    if (pointerId == sVar.E0 || pointerId == sVar.F0) {
                                        sVar.s();
                                    }
                                } else if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && sVar.G0) {
                                    sVar.s();
                                }
                            }
                            return true;
                        }
                        f = 1.0f;
                        sVar.h1 = false;
                        z2 = false;
                        if (!z2) {
                            if (motionEvent.getActionMasked() != 0) {
                            }
                        }
                        return true;
                    default:
                        if (motionEvent.getActionMasked() == 0) {
                            sVar.D2 = motionEvent.getRawY();
                            sVar.E2 = sVar.B2;
                            return false;
                        }
                        if (!sVar.A2) {
                            return false;
                        }
                        if (motionEvent.getActionMasked() == 2) {
                            float i3 = Utilities.i(((sVar.D2 - motionEvent.getRawY()) / cn.M(138.0f)) + sVar.E2, 1.0f, 0.1f);
                            sVar.B2 = i3;
                            int round = Math.round(10.0f * i3);
                            if (round != sVar.F2) {
                                sVar.F2 = round;
                                try {
                                    sVar.M.performHapticFeedback(4);
                                } catch (Exception unused) {
                                }
                            }
                            Activity parentActivity = sVar.f.getParentActivity();
                            if (parentActivity != null && !Float.isNaN(sVar.I0)) {
                                WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
                                attributes.screenBrightness = Math.max(0.1f, i3);
                                parentActivity.getWindow().setAttributes(attributes);
                            }
                            o36 o36Var = sVar.z2;
                            if (o36Var != null) {
                                o36Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.A2 = false;
                            pq7.f1().edit().putFloat("vm_flash_level", sVar.B2).apply();
                            sVar.i(0.0f);
                        }
                        return true;
                }
            }
        });
        z8cVar.addView(lt4Var2, mgf.o(50, 50));
        z8cVar.addView(lt4Var, mgf.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        anf.b(lt4Var2, 0.08f, 1.4f);
        anf.b(lt4Var, 0.08f, 1.4f);
        s1d s1dVar = new s1d();
        this.V0 = s1dVar;
        s1dVar.s = cn.M(22.0f);
        if (h8cVar != null && h8cVar.a()) {
            s1dVar.i = -3092272;
            s1dVar.j = -13853712;
            s1dVar.invalidateSelf();
        }
        d71 d71Var = new d71(context, (byte) 3);
        this.U0 = d71Var;
        d71Var.setScaleType(scaleType);
        d71Var.setImageDrawable(s1dVar);
        d71Var.setContentDescription("Dual camera");
        I(false, false);
        final byte b4 = 2;
        d71Var.setOnClickListener(new View.OnClickListener(this) { // from class: l36
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                e7a e7aVar;
                e7a e7aVar2;
                int i2;
                byte b42 = b4;
                boolean z2 = false;
                s sVar = this.b;
                switch (b42) {
                    case 0:
                        if (sVar.V != null && (e7aVar = sVar.a0) != null && sVar.b0 != null && e7aVar.a() && !sVar.s0) {
                            y6a y6aVar = sVar.b0.a;
                            y6a y6aVar2 = y6a.a;
                            if (y6aVar == y6aVar2) {
                                y6aVar2 = y6a.b;
                            }
                            if (sVar.W0 && sVar.Z0 > 0.95f) {
                                sVar.R();
                                w1d w1dVar = sVar.T;
                                w1dVar.o = w1dVar.n;
                                w1dVar.p += 180.0f;
                                w1dVar.q = SystemClock.uptimeMillis();
                                w1dVar.invalidateSelf();
                                break;
                            } else {
                                v5a v5aVar = sVar.V.l.v;
                                if (v5aVar != null) {
                                    v5aVar.O0 = true;
                                    v5aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                f7a f7aVar = sVar.V;
                                f7aVar.getClass();
                                f7a.C();
                                if (!f7aVar.q()) {
                                    if (f7aVar.u != y6aVar2) {
                                        f7aVar.o.b("camera facing requested: " + f7aVar.u + " -> " + y6aVar2 + ", state=" + dg9.B(f7aVar.k0));
                                        f7aVar.u = y6aVar2;
                                        int i3 = f7aVar.k0;
                                        if (i3 == 3 || i3 == 2) {
                                            boolean z3 = f7aVar.z;
                                            f7aVar.g();
                                            f7aVar.A = z3 && f7aVar.k0 == 3;
                                            d5a d5aVar = f7aVar.l;
                                            d5aVar.E = y6aVar2;
                                            Handler handler = d5aVar.n;
                                            if (d5aVar.V && handler != null) {
                                                handler.post(new hw9(d5aVar, y6aVar2, (byte) 13));
                                                z2 = true;
                                            }
                                            f7aVar.D = z2;
                                        }
                                        f7aVar.t();
                                        f7aVar.u();
                                    }
                                    w1d w1dVar2 = sVar.T;
                                    w1dVar2.o = w1dVar2.n;
                                    w1dVar2.p += 180.0f;
                                    w1dVar2.q = SystemClock.uptimeMillis();
                                    w1dVar2.invalidateSelf();
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        sVar.V();
                        break;
                    default:
                        if (sVar.V != null && (e7aVar2 = sVar.a0) != null && e7aVar2.a()) {
                            boolean z4 = sVar.W0;
                            sVar.W0 = !z4;
                            if (z4 && !sVar.X0 && sVar.Z0 > 0.95f && sVar.f1 < 0.001f) {
                                p36 p36Var2 = sVar.I;
                                int width = p36Var2.getWidth();
                                int height = p36Var2.getHeight();
                                if (width > 0 && height > 0 && p36Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = p36Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.b1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.c1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.b1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.c1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 < 4 || (i2 = min2 - max2) < 4) {
                                                bitmap.recycle();
                                            } else {
                                                Bitmap bitmap2 = sVar.s1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.s1 = Bitmap.createBitmap(bitmap, max, max2, i6, i2);
                                                bitmap.recycle();
                                                sVar.A1.set(0.0f, 0.0f, sVar.s1.getWidth(), sVar.s1.getHeight());
                                                sVar.u1 = ((max + min) / 2.0f) / f;
                                                sVar.v1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.w1 = (i6 / 2.0f) / f;
                                                sVar.x1 = sVar.I1;
                                                sVar.y1 = sVar.J1;
                                                sVar.z1 = sVar.K1;
                                                Paint paint2 = sVar.D1;
                                                Bitmap bitmap3 = sVar.s1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.t1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.a1 = 0.0f;
                                                sVar.Z0 = 0.0f;
                                                sVar.F();
                                                me meVar2 = sVar.H;
                                                if (meVar2 != null) {
                                                    meVar2.invalidate();
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.s1 = null;
                                    }
                                }
                            }
                            if (!sVar.W0 && sVar.X0) {
                                sVar.R();
                            }
                            sVar.T();
                            s1d s1dVar2 = sVar.V0;
                            if (s1dVar2 != null) {
                                s1dVar2.a(sVar.W0);
                            }
                            try {
                                sVar.U0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.Q();
                            break;
                        }
                        break;
                }
            }
        });
        z8cVar.addView(d71Var, mgf.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        anf.b(d71Var, 0.08f, 1.4f);
        z1d z1dVar = new z1d(context);
        this.O1 = z1dVar;
        if (h8cVar != null && h8cVar.a()) {
            z1dVar.w = -3092272;
            z1dVar.x = -855310;
        }
        int i2 = pq7.f1().getInt("vm_last_shape", 0);
        this.Q1 = i2;
        z1dVar.setSelected(i2);
        z1dVar.setListener(new ei3(this));
        addView(z1dVar, mgf.e(j38.v2, 50, 51));
        w1d w1dVar = new w1d(1);
        this.T = w1dVar;
        lt4Var.setImageDrawable(w1dVar);
        w1d w1dVar2 = new w1d(0);
        this.U = w1dVar2;
        w1dVar2.a(true, false);
        lt4Var2.setImageDrawable(w1dVar2);
        Z();
        if (z && h8cVar != null && !h8cVar.a()) {
            lt4Var.setInvert(0.75f);
            lt4Var2.setInvert(0.75f);
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, mgf.e(48, 48, 17));
        p36Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: h36
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:193:0x01e9  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x025e  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x02b8  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                float f;
                boolean z2;
                float f2;
                ae4 ae4Var;
                VelocityTracker velocityTracker;
                byte b42 = b2;
                s sVar = this.b;
                switch (b42) {
                    case 0:
                        f2d f2dVar2 = sVar.Z1;
                        if (sVar.V == null || sVar.a0 == null) {
                            return false;
                        }
                        if (sVar.W0 && sVar.Z0 >= 0.95f && view2.getWidth() != 0) {
                            float width = view2.getWidth();
                            float height = view2.getHeight();
                            float x = motionEvent.getX() / width;
                            float y = motionEvent.getY() / height;
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 0) {
                                if (actionMasked != 1) {
                                    if (actionMasked == 2) {
                                        if (sVar.h1) {
                                            VelocityTracker velocityTracker2 = sVar.n1;
                                            if (velocityTracker2 != null) {
                                                velocityTracker2.addMovement(motionEvent);
                                            }
                                            if (!sVar.g1 && Math.hypot((x - sVar.i1) * width, (y - sVar.j1) * height) > cn.M(8.0f)) {
                                                sVar.g1 = true;
                                                sVar.Q();
                                            }
                                            if (sVar.g1) {
                                                float f3 = x + sVar.k1;
                                                float f4 = y + sVar.l1;
                                                float G = s.G(f3, 0.19800001f, 0.802f);
                                                float G2 = s.G(f4, 0.1872f, 0.7912f);
                                                sVar.b1 = G;
                                                sVar.c1 = G2;
                                                sVar.F();
                                            }
                                            f = 1.0f;
                                            z2 = true;
                                        }
                                        f = 1.0f;
                                    } else if (actionMasked != 3) {
                                        z2 = sVar.h1;
                                        f = 1.0f;
                                    }
                                }
                                if (sVar.h1) {
                                    sVar.h1 = false;
                                    VelocityTracker velocityTracker3 = sVar.n1;
                                    if (velocityTracker3 != null) {
                                        velocityTracker3.addMovement(motionEvent);
                                        sVar.n1.computeCurrentVelocity(1000);
                                    }
                                    if (sVar.g1) {
                                        VelocityTracker velocityTracker4 = sVar.n1;
                                        float xVelocity = velocityTracker4 != null ? velocityTracker4.getXVelocity() / width : 0.0f;
                                        VelocityTracker velocityTracker5 = sVar.n1;
                                        float yVelocity = velocityTracker5 != null ? velocityTracker5.getYVelocity() / height : 0.0f;
                                        float f5 = (xVelocity * 0.12f) + sVar.b1;
                                        float f6 = (0.12f * yVelocity) + sVar.c1;
                                        boolean z3 = f5 >= 0.5f;
                                        boolean z4 = f6 >= 0.5f;
                                        byte b5 = z3 ? z4 ? (byte) 1 : (byte) 0 : z4 ? (byte) 2 : (byte) 3;
                                        f = 1.0f;
                                        float hypot = (float) Math.hypot(xVelocity, yVelocity);
                                        if (hypot > 1.2f) {
                                            xVelocity = (xVelocity * 1.2f) / hypot;
                                        }
                                        sVar.d1 = xVelocity;
                                        if (hypot > 1.2f) {
                                            yVelocity = (yVelocity * 1.2f) / hypot;
                                        }
                                        sVar.e1 = yVelocity;
                                        sVar.g1 = false;
                                        if (b5 != sVar.Y0) {
                                            sVar.Y0 = b5;
                                            s1d s1dVar2 = sVar.V0;
                                            if (s1dVar2 != null) {
                                                s1dVar2.b(b5);
                                            }
                                        }
                                        view2.performHapticFeedback(3);
                                    } else {
                                        f = 1.0f;
                                        if (motionEvent.getActionMasked() == 1) {
                                            sVar.R();
                                            view2.performHapticFeedback(3);
                                        }
                                        velocityTracker = sVar.n1;
                                        if (velocityTracker != null) {
                                            velocityTracker.recycle();
                                            sVar.n1 = null;
                                        }
                                        sVar.Q();
                                        z2 = true;
                                    }
                                    velocityTracker = sVar.n1;
                                    if (velocityTracker != null) {
                                    }
                                    sVar.Q();
                                    z2 = true;
                                }
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                                if (((float) Math.hypot(x - sVar.b1, y - sVar.c1)) <= 0.22500001f) {
                                    sVar.h1 = true;
                                    sVar.g1 = false;
                                    sVar.i1 = x;
                                    sVar.j1 = y;
                                    sVar.k1 = sVar.b1 - x;
                                    sVar.l1 = sVar.c1 - y;
                                    motionEvent.getEventTime();
                                    VelocityTracker velocityTracker6 = sVar.n1;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    sVar.n1 = obtain;
                                    obtain.addMovement(motionEvent);
                                    z2 = true;
                                }
                            }
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.G0 || sVar.W0 || !sVar.a0.a() || !f2dVar2.d(motionEvent))) {
                                if (motionEvent.getActionMasked() != 0) {
                                    ValueAnimator valueAnimator = sVar.i0;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    sVar.G0 = false;
                                    sVar.E0 = motionEvent.getPointerId(0);
                                    sVar.F0 = -1;
                                    int i22 = sVar.a0.a;
                                    if (i22 == 5) {
                                        ImageView imageView2 = sVar.N;
                                        f7a f7aVar = sVar.V;
                                        if (f7aVar != null && i22 == 5) {
                                            boolean z5 = sVar.m0;
                                            sVar.m0 = !z5;
                                            f7a.C();
                                            if (f7aVar.k0 == 5 && (ae4Var = f7aVar.e0) != null) {
                                                ae4Var.R(!z5 ? 0.0f : f);
                                            }
                                            n0d n0dVar = sVar.d0;
                                            if (n0dVar != null) {
                                                n0dVar.u = sVar.m0;
                                            }
                                            imageView2.animate().cancel();
                                            j19.t(imageView2.animate(), sVar.m0 ? f : 0.0f, 180L);
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2 && sVar.a0.a()) {
                                    sVar.E0 = motionEvent.getPointerId(0);
                                    sVar.F0 = motionEvent.getPointerId(1);
                                    float hypot2 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                    sVar.C0 = hypot2;
                                    sVar.G0 = hypot2 > 0.0f;
                                    sVar.D0 = 0.0f;
                                } else if (motionEvent.getActionMasked() == 2 && sVar.G0) {
                                    int findPointerIndex = motionEvent.findPointerIndex(sVar.E0);
                                    int findPointerIndex2 = motionEvent.findPointerIndex(sVar.F0);
                                    if (findPointerIndex < 0 || findPointerIndex2 < 0) {
                                        sVar.s();
                                    } else {
                                        float hypot3 = ((float) Math.hypot(motionEvent.getX(findPointerIndex2) - motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex2) - motionEvent.getY(findPointerIndex))) / sVar.C0;
                                        x6a x6aVar = sVar.b0;
                                        float f7 = x6aVar == null ? f : x6aVar.d;
                                        float max = (Math.max(0.0f, hypot3 - f) / 1.5f) + f;
                                        if (f7 <= f) {
                                            f2 = f;
                                        } else {
                                            f2 = f;
                                            r4 = Math.max(0.0f, Math.min(f2, (max - f) / (f7 - f)));
                                        }
                                        sVar.D0 = r4;
                                        sVar.V.E(r4);
                                        if (!sVar.W0) {
                                            float max2 = ((Math.max(1.01f, f7) - f2) * sVar.D0) + f2;
                                            f2dVar2.removeCallbacks(f2dVar2.N);
                                            f2dVar2.n = max2;
                                            if (!f2dVar2.w) {
                                                f2dVar2.setShown(true);
                                            }
                                            f2dVar2.x = true;
                                            f2dVar2.removeCallbacks(f2dVar2.M);
                                            f2dVar2.invalidate();
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 6 && sVar.G0) {
                                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                                    if (pointerId == sVar.E0 || pointerId == sVar.F0) {
                                        sVar.s();
                                    }
                                } else if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && sVar.G0) {
                                    sVar.s();
                                }
                            }
                            return true;
                        }
                        f = 1.0f;
                        sVar.h1 = false;
                        z2 = false;
                        if (!z2) {
                            if (motionEvent.getActionMasked() != 0) {
                            }
                        }
                        return true;
                    default:
                        if (motionEvent.getActionMasked() == 0) {
                            sVar.D2 = motionEvent.getRawY();
                            sVar.E2 = sVar.B2;
                            return false;
                        }
                        if (!sVar.A2) {
                            return false;
                        }
                        if (motionEvent.getActionMasked() == 2) {
                            float i3 = Utilities.i(((sVar.D2 - motionEvent.getRawY()) / cn.M(138.0f)) + sVar.E2, 1.0f, 0.1f);
                            sVar.B2 = i3;
                            int round = Math.round(10.0f * i3);
                            if (round != sVar.F2) {
                                sVar.F2 = round;
                                try {
                                    sVar.M.performHapticFeedback(4);
                                } catch (Exception unused) {
                                }
                            }
                            Activity parentActivity = sVar.f.getParentActivity();
                            if (parentActivity != null && !Float.isNaN(sVar.I0)) {
                                WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
                                attributes.screenBrightness = Math.max(0.1f, i3);
                                parentActivity.getWindow().setAttributes(attributes);
                            }
                            o36 o36Var = sVar.z2;
                            if (o36Var != null) {
                                o36Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.A2 = false;
                            pq7.f1().edit().putFloat("vm_flash_level", sVar.B2).apply();
                            sVar.i(0.0f);
                        }
                        return true;
                }
            }
        });
        super.setVisibility(4);
    }

    public static float G(float f, float f2, float f3) {
        float f4 = f3 - 0.02f;
        if (f > f4) {
            return (((float) Math.tanh((f - f4) / 0.02f)) * 0.02f) + f4;
        }
        float f5 = f2 + 0.02f;
        return f < f5 ? f5 - (((float) Math.tanh((f5 - f) / 0.02f)) * 0.02f) : f;
    }

    public static float[] M(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = (float) (6.283185307179586d / f4);
        float f8 = ((((f3 - f) * (f7 * f7)) - (((f5 * 2.0f) * f7) * f2)) * f6) + f2;
        return new float[]{(f6 * f8) + f, f8};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getCameraFlipElapsedMs() {
        if (this.w0 == 0) {
            return 0L;
        }
        return Math.max(0L, SystemClock.elapsedRealtime() - this.w0);
    }

    private long getCurrentDurationMs() {
        e7a e7aVar;
        f7a f7aVar = this.V;
        if (f7aVar == null || (e7aVar = this.a0) == null) {
            return 0L;
        }
        return e7aVar.a == 3 ? f7aVar.n() : e7aVar.b;
    }

    private void setDisplayRate(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = cn.X(getContext());
        }
        if (parentActivity != null) {
            WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
            float f = this.n2;
            if (z) {
                if (Float.isNaN(f)) {
                    this.n2 = attributes.preferredRefreshRate;
                }
                if (attributes.preferredRefreshRate == 60.0f) {
                    return;
                } else {
                    attributes.preferredRefreshRate = 60.0f;
                }
            } else {
                if (Float.isNaN(f)) {
                    return;
                }
                attributes.preferredRefreshRate = this.n2;
                this.n2 = Float.NaN;
            }
            parentActivity.getWindow().setAttributes(attributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingUiFrameClockActive(boolean z) {
        if (z == this.L0) {
            return;
        }
        this.L0 = z;
        this.K0 = 0L;
        i36 i36Var = this.N0;
        if (z) {
            zl2.e().a(30, i36Var);
        } else {
            zl2.e().h(i36Var);
        }
        a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = cn.X(getContext());
        }
        if (parentActivity != null) {
            WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
            float f = this.I0;
            if (!z) {
                if (Float.isNaN(f)) {
                    return;
                }
                float f2 = this.I0;
                this.I0 = Float.NaN;
                t(0.0f, attributes.screenBrightness, f2);
                return;
            }
            if (Float.isNaN(f)) {
                this.I0 = attributes.screenBrightness;
            }
            float f3 = attributes.screenBrightness;
            if (f3 < 0.0f) {
                f3 = 0.5f;
            }
            t(1.0f, f3, Math.max(0.1f, this.B2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShapeMorphByView(boolean z) {
        me meVar = this.H;
        if (this.L1 != z) {
            this.L1 = z;
            if (z) {
                f7a f7aVar = this.V;
                if (f7aVar != null) {
                    d5a d5aVar = f7aVar.l;
                    d5aVar.t1 = true;
                    v5a v5aVar = d5aVar.v;
                    if (v5aVar != null) {
                        v5aVar.Z1 = true;
                    }
                }
            } else {
                this.M1 = SystemClock.uptimeMillis() + 150;
                f7a f7aVar2 = this.V;
                if (f7aVar2 != null) {
                    d5a d5aVar2 = f7aVar2.l;
                    d5aVar2.t1 = false;
                    v5a v5aVar2 = d5aVar2.v;
                    if (v5aVar2 != null) {
                        v5aVar2.Z1 = false;
                    }
                }
                if (meVar != null) {
                    meVar.postInvalidateDelayed(166L);
                }
            }
            if (meVar != null) {
                meVar.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShownShape(float[] fArr) {
        q36 q36Var;
        boolean z = (this.V1 == null) != (fArr == null);
        this.V1 = fArr;
        if (z && (q36Var = this.J) != null) {
            q36Var.invalidateOutline();
        }
        me meVar = this.H;
        if (meVar != null) {
            meVar.invalidate();
        }
        v1d v1dVar = this.d2;
        if (v1dVar != null) {
            v1dVar.setShape(fArr);
        }
        i6a i6aVar = this.y;
        if (i6aVar != null) {
            i6aVar.setShapeRadii(fArr);
        }
        f2d f2dVar = this.Z1;
        if (f2dVar != null) {
            f2dVar.setShape(fArr);
        }
    }

    public final void A() {
        if (this.s0 && this.v0 && this.t0 && this.u0) {
            this.s0 = false;
            tk4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            X();
        }
    }

    public final int B(int i, int i2) {
        int i3;
        int M = cn.M(24.0f) + cn.m;
        int M3 = i2 - cn.M(250.0f);
        u36 u36Var = this.f;
        int[] iArr = this.S;
        boolean T = u36Var.T(iArr);
        int i4 = 0;
        if (T) {
            int i5 = iArr[0];
            int i6 = iArr[1];
            getLocationInWindow(iArr);
            int M4 = ((i6 - iArr[1]) - ((int) (cn.M(44.0f) * 1.5f))) - cn.M(20.0f);
            int M5 = (i6 - iArr[1]) - (cn.M(44.0f) / 2);
            i3 = (i5 - iArr[0]) - (cn.M(44.0f) / 2);
            i4 = M5;
            M3 = M4;
        } else {
            i3 = 0;
        }
        int M6 = M3 - cn.M(16.0f);
        int max = Math.max(cn.M(160.0f), Math.min(cn.M(370.0f), Math.min(i - cn.M(32.0f), M6 - M)));
        int min = Math.min(Math.max(M, ((int) (i2 * 0.4f)) - (max / 2)), Math.max(M, M6 - max));
        if (T) {
            int M7 = (i4 - cn.M(16.0f)) - M;
            int min2 = Math.min(y50.z(32.0f, i, cn.M(370.0f)), Math.min(((i3 - cn.M(16.0f)) << 1) - i, M7));
            if (min2 > max) {
                min = j19.h(M7, min2, 2, M);
                max = min2;
            }
        }
        this.T0 = min;
        return max;
    }

    public final void C() {
        e7a e7aVar;
        if (this.V == null || (e7aVar = this.a0) == null || e7aVar.a != 3) {
            return;
        }
        E(2);
        this.V.w();
    }

    public final void D() {
        u36 u36Var = this.f;
        int[] iArr = this.S;
        boolean T = u36Var.T(iArr);
        z1d z1dVar = this.O1;
        z8c z8cVar = this.K;
        if (!T) {
            z8cVar.setTranslationX(cn.M(16.0f) - cn.M(3.0f));
            z8cVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - cn.M(87.0f));
            z1dVar.setVisibility(8);
            return;
        }
        int i = iArr[0];
        int i2 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i2 - iArr[1]) - cn.M(25.0f);
        int M3 = cn.M(16.0f);
        float M4 = M3 - cn.M(3.0f);
        this.P1 = M4;
        z8cVar.setTranslationX(M4 + (z1dVar.h ? -(cn.M(160.0f) - cn.M(44.0f)) : 0));
        z8cVar.setTranslationY(M);
        int M5 = (i - iArr[0]) - cn.M(22.0f);
        int i3 = 0;
        for (int i4 = 0; i4 < z8cVar.getChildCount(); i4++) {
            if (z8cVar.getChildAt(i4).getVisibility() != 8) {
                i3++;
            }
        }
        int i5 = i3 + 1;
        int max = Math.max(cn.M(12.0f), ((M5 - M3) - (cn.M(44.0f) * i5)) / Math.max(1, i5));
        z1dVar.setTranslationX(cn.M(3.0f) + ((M5 - max) - z1dVar.getLayoutParams().width));
        z1dVar.setTranslationY(z8cVar.getTranslationY());
        for (int i6 = 1; i6 < z8cVar.getChildCount(); i6++) {
            View childAt = z8cVar.getChildAt(i6);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.leftMargin != max - cn.M(6.0f)) {
                layoutParams.leftMargin = max - cn.M(6.0f);
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void E(int i) {
        if (this.l0 && i == 2) {
            return;
        }
        this.l0 = true;
        j38.f(this.n).k(j38.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void F() {
        if (this.V != null) {
            float max = Math.max(0.0f, this.Z0);
            byte b = this.Y0;
            float b2 = omf.b(0.3f, b);
            float c = omf.c(0.3f, b);
            float z = rl4.z(this.b1, b2, max, b2);
            float z2 = rl4.z(this.c1, c, max, c);
            float f = (0.16000001f * max) + 0.02f;
            boolean z3 = max > 0.001f || this.f1 > 0.001f;
            if (z3 && !this.E1) {
                this.N1 = SystemClock.uptimeMillis() + 150;
                me meVar = this.H;
                if (meVar != null) {
                    meVar.postInvalidateDelayed(166L);
                }
            }
            this.E1 = z3;
            f7a f7aVar = this.V;
            float f2 = this.f1;
            v5a v5aVar = f7aVar.l.v;
            if (v5aVar != null) {
                v5aVar.m0 = z;
                v5aVar.n0 = z2;
                v5aVar.o0 = f;
                v5aVar.p0 = 1.0f;
                v5aVar.q0 = f2;
                v5aVar.l0 = z3;
                if (z3 && (z != v5aVar.V1 || z2 != v5aVar.W1 || f != v5aVar.X1)) {
                    v5aVar.Y1 = SystemClock.uptimeMillis() + 120;
                }
                v5aVar.V1 = z;
                v5aVar.W1 = z2;
                v5aVar.X1 = f;
                Handler handler = v5aVar.E;
                if (handler != null && z3 && (((f2 > 0.001f && f2 < 0.999f) || v5aVar.Y1 > SystemClock.uptimeMillis()) && !v5aVar.D1)) {
                    v5aVar.D1 = true;
                    handler.post(v5aVar.K1);
                }
            }
            f7a f7aVar2 = this.V;
            f7aVar2.m.b = (this.W0 ? 1 : 0) | (this.X0 ? 2 : 0);
            this.V.m.c = this.Y0;
            f7a f7aVar3 = this.V;
            boolean z4 = this.g1;
            float f3 = this.b1;
            float f4 = this.c1;
            f7aVar3.m.e = f3;
            f7aVar3.m.f = f4;
            f7aVar3.m.d = z4;
            this.I1 = z;
            this.J1 = z2;
            this.K1 = f;
            me meVar2 = this.H;
            if (meVar2 != null) {
                meVar2.invalidate();
            }
        }
    }

    public final void H(int i, int i2, int i3, long j, long j2, boolean z) {
        if (this.V == null || this.a0 == null) {
            return;
        }
        if (i == 3) {
            C();
            return;
        }
        if ((i == 1 || i == 4) && this.e0 == null) {
            long currentDurationMs = getCurrentDurationMs();
            if (currentDurationMs < 800) {
                j38.f(this.n).k(j38.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                l(false);
                return;
            }
            if (this.a0.a == 3) {
                E(5);
            }
            this.e0 = new s36(i2, i3, j, j2, z);
            this.r2 = true;
            this.q2 = false;
            this.Z1.setShown(false);
            z8c z8cVar = this.K;
            z8cVar.animate().cancel();
            for (int i4 = 0; i4 < z8cVar.getChildCount(); i4++) {
                View childAt = z8cVar.getChildAt(i4);
                childAt.animate().cancel();
                childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(m93.h).start();
            }
            z1d z1dVar = this.O1;
            z1dVar.setOpen(false);
            z1dVar.animate().cancel();
            ViewPropertyAnimator duration = z1dVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).start();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(z8cVar, (Property<z8c, Float>) View.ALPHA, 0.0f);
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(m93Var);
            ofFloat.start();
            r();
        }
    }

    public final void I(boolean z, boolean z2) {
        boolean z3 = false;
        int i = this.s ? 8 : 0;
        d71 d71Var = this.U0;
        d71Var.setVisibility(i);
        d71Var.setEnabled(z);
        d71Var.setClickable(z);
        d71Var.animate().cancel();
        if (this.q2 && this.u2 > 0.0f) {
            z3 = true;
        }
        float f = (z ? 1.0f : 0.45f) * (z3 ? 1.0f : 0.0f);
        float f2 = z3 ? 1.0f : 0.6f;
        if (z2) {
            d71Var.animate().alpha(f).scaleX(f2).scaleY(f2).setStartDelay(0L).setDuration(220L).setInterpolator(m93.g).start();
            return;
        }
        d71Var.setAlpha(f);
        d71Var.setScaleX(f2);
        d71Var.setScaleY(f2);
    }

    public final void J(boolean z, boolean z2) {
        float f = z ? 1.0f : 0.0f;
        if (this.u2 != f) {
            this.u2 = f;
            if (this.q2) {
                z8c z8cVar = this.K;
                int childCount = z8cVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = z8cVar.getChildAt(i);
                    childAt.animate().cancel();
                    d71 d71Var = this.U0;
                    if (z2) {
                        if (z) {
                            childAt.setScaleX(0.8f);
                            childAt.setScaleY(0.8f);
                        }
                        childAt.animate().alpha(((childAt != d71Var || d71Var.isEnabled()) ? 1.0f : 0.45f) * f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(z ? (((childCount - 1) - i) * 22) + 72 : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? M2 : m93.h).start();
                    } else {
                        childAt.setAlpha(((childAt != d71Var || d71Var.isEnabled()) ? 1.0f : 0.45f) * f);
                        childAt.setScaleX(z ? 1.0f : 0.6f);
                        childAt.setScaleY(z ? 1.0f : 0.6f);
                    }
                    i++;
                }
                z1d z1dVar = this.O1;
                if (z1dVar.getVisibility() == 0) {
                    z1dVar.animate().cancel();
                    if (z2) {
                        z1dVar.animate().alpha(z8cVar.getAlpha() * f).setStartDelay(z ? 50L : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? m93.g : m93.h).start();
                    } else {
                        z1dVar.setAlpha(z8cVar.getAlpha() * f);
                    }
                }
            }
        }
    }

    public final boolean K() {
        return !this.W0 && this.Z0 <= 0.001f;
    }

    public final void L() {
        setDisplayRate(true);
        if (this.V != null) {
            if (!this.F1) {
                return;
            }
            this.G1++;
            v1d v1dVar = this.d2;
            if (v1dVar != null) {
                v1dVar.Q = false;
                v1dVar.S = null;
                v1dVar.W = null;
                v1dVar.a0 = null;
                v1dVar.b();
                v1dVar.setVisibility(8);
            }
            AnimatorSet animatorSet = this.h0;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.h0.cancel();
            }
            v();
            if (this.V != null) {
                return;
            }
        }
        this.F1 = false;
        this.p0 = 0;
        this.h2 = false;
        this.k2 = Float.NaN;
        setVisibility(0);
        this.y.getPaint().setAlpha(j38.d4);
        this.n0 = false;
        this.m0 = false;
        this.e0 = null;
        this.f0 = false;
        this.k0 = false;
        this.l0 = false;
        this.z0 = 0L;
        this.y.setProgress(0.0f);
        q36 q36Var = this.J;
        if (!this.r0) {
            if (this.y0 == null) {
                try {
                    this.y0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.y0;
            if (bitmap != null) {
                q36Var.setImageBitmap(bitmap);
            } else {
                q36Var.setImageResource(R.drawable.icplaceholder);
            }
            this.r0 = true;
            q36Var.animate().cancel();
            q36Var.setAlpha(1.0f);
            q36Var.invalidate();
        }
        this.c0 = new p4c(this.n, this.s);
        this.W = (d7a) s5e.b.a();
        w6a w6aVar = new w6a(getContext(), this.I);
        w6aVar.c = new File(org.telegram.messenger.a.h(), "cache");
        w6aVar.d = (y6a) s5e.g.a();
        w6aVar.e = this.W;
        w6aVar.h = s5e.e.a();
        w6aVar.f = (z6a) s5e.c.a();
        w6aVar.g = (a7a) s5e.d.a();
        w6aVar.i = s5e.f.a();
        boolean z = this.s;
        w6aVar.j = z;
        w6aVar.k = !z;
        oo4 oo4Var = this.v2;
        w6aVar.l = oo4Var;
        p4c p4cVar = this.c0;
        w6aVar.m = p4cVar;
        w6aVar.n = new j36(this);
        if (w6aVar.d == null) {
            w5c.h("Initial camera is required");
            return;
        }
        if (w6aVar.e == null) {
            w5c.h("Output resolution is required");
            return;
        }
        if (w6aVar.h <= 0) {
            w5c.h("Video bitrate is required");
            return;
        }
        if (w6aVar.f == null) {
            w5c.h("Camera resolution is required");
            return;
        }
        if (w6aVar.g == null) {
            w5c.h("Frame rate is required");
            return;
        }
        if (oo4Var == null) {
            w5c.h("Session listener is required");
            return;
        }
        if (p4cVar == null) {
            w5c.h("Output listener is required");
            return;
        }
        this.V = new f7a(w6aVar);
        MediaController.x().W(true);
        f7a f7aVar = this.V;
        f7aVar.getClass();
        f7a.C();
        f25 f25Var = f7a.m0;
        if (f25Var != null) {
            f25Var.run();
        }
        if (f7aVar.k0 == 1) {
            try {
                f7aVar.o.b("start requested");
                f7aVar.e(true);
                f7aVar.D(2);
                f7aVar.l.Y(f7aVar.c0, 0L, f7aVar.u);
            } catch (Exception e) {
                f7aVar.k(e);
            }
        }
        this.x.setRotation(0.0f);
        this.x.setTranslationZ(0.0f);
        this.x.setTranslationX(0.0f);
        this.x.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        s1d s1dVar = this.V0;
        this.W0 = false;
        this.X0 = false;
        this.f1 = 0.0f;
        this.a1 = 0.0f;
        this.Z0 = 0.0f;
        this.q1 = 0L;
        Bitmap bitmap2 = this.s1;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.s1 = null;
            this.D1.setShader(null);
        }
        this.L2 = -1;
        this.Y0 = (byte) 0;
        this.b1 = omf.b(0.44f, 0);
        this.c1 = omf.c(0.44f, 0);
        this.e1 = 0.0f;
        this.d1 = 0.0f;
        this.h1 = false;
        this.g1 = false;
        if (s1dVar != null) {
            s1dVar.a(false);
            s1dVar.b(0);
        }
        if (this.U0 != null) {
            I(false, false);
        }
        this.a2 = 1.0f;
        this.Z1.setShown(false);
        this.Z1.setRatio(1.0f);
        if (this.s) {
            this.Q1 = 0;
        }
        this.V.m.a = this.Q1;
        this.O1.setVisibility(this.s ? 8 : 0);
        this.O1.setOpen(false);
        this.O1.setSelected(this.Q1);
        this.O1.animate().cancel();
        this.O1.setAlpha(1.0f);
        this.O1.setScaleX(1.0f);
        this.O1.setScaleY(1.0f);
        this.L1 = false;
        this.M1 = 0L;
        int i = this.Q1;
        if (i != 0) {
            float[] fArr = i7a.c[i];
            float[] fArr2 = this.R1;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            Arrays.fill(this.S1, 0.0f);
            this.U1 = true;
            f7a f7aVar2 = this.V;
            float[] fArr3 = (float[]) fArr.clone();
            d5a d5aVar = f7aVar2.l;
            d5aVar.s1 = fArr3;
            v5a v5aVar = d5aVar.v;
            if (v5aVar != null) {
                v5aVar.j0 = fArr3;
            }
            setShownShape((float[]) fArr.clone());
            setShapeMorphByView(K());
        } else {
            setShownShape(null);
            Arrays.fill(this.R1, 1.0f);
            Arrays.fill(this.S1, 0.0f);
            this.U1 = true;
        }
        D();
        this.q2 = true;
        this.r2 = false;
        for (int i2 = 0; i2 < this.K.getChildCount(); i2++) {
            View childAt = this.K.getChildAt(i2);
            childAt.animate().cancel();
            childAt.setAlpha(1.0f);
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
            childAt.setTranslationX(0.0f);
            childAt.setTranslationY(0.0f);
            if (childAt instanceof ImageView) {
                ((ImageView) childAt).setImageAlpha(j38.d4);
            }
        }
        this.u2 = 1.0f;
        J(false, false);
        N(true);
    }

    public final void N(boolean z) {
        float f;
        float f2;
        byte b = 1;
        byte b2 = 0;
        if (z || !this.i2) {
            t36 t36Var = this.a;
            if (t36Var != null) {
                ((ho1) t36Var).b.Ld.a(z, true);
            }
        } else {
            postDelayed(new g36(this, this.G1, b2), 260L);
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.h0.cancel();
        }
        MediaController.x().n0(z);
        if (O(z)) {
            return;
        }
        r36 r36Var = this.x;
        if (z && !this.o0) {
            r36Var.setTranslationX(0.0f);
            this.B0 = getMeasuredHeight() * 0.5f;
            c0();
        }
        this.o0 = z;
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        float M = (z || Math.max(getCurrentDurationMs(), this.z0) <= 300) ? 0.0f : cn.M(24.0f) - (getMeasuredWidth() * 0.5f);
        if (z) {
            f2 = 1.0f;
            f = 0.0f;
        } else {
            f = 1.0f;
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new k36(this, (byte) 4));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        z8c z8cVar = this.K;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(z8cVar, (Property<z8c, Float>) property, fArr), ObjectAnimator.ofFloat(r36Var, (Property<r36, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(r36Var, (Property<r36, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(r36Var, (Property<r36, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(r36Var, (Property<r36, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.N, (Property<ImageView, Float>) property, (this.m0 && z) ? 1.0f : 0.0f), ofFloat);
        this.h0.setDuration(180L);
        this.h0.setInterpolator(new DecelerateInterpolator());
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            ValueAnimator valueAnimator2 = this.p2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.s2 = 1.0f;
            i6a i6aVar = this.y;
            i6aVar.setArcFade(1.0f);
            i6aVar.setArcReveal(0.0f);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o2 = ofFloat2;
            ofFloat2.addUpdateListener(new k36(this, b2));
            this.o2.setStartDelay(140L);
            this.o2.setDuration(380L);
            this.o2.setInterpolator(m93.h);
            this.o2.start();
            setTranslationX(0.0f);
        } else {
            this.h0.addListener(new n36(this, b));
        }
        this.h0.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0 A[Catch: all -> 0x00e5, TRY_LEAVE, TryCatch #3 {all -> 0x00e5, blocks: (B:33:0x00ad, B:35:0x00b7, B:38:0x00c0), top: B:32:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r10v58 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O(boolean z) {
        char c;
        boolean z2;
        ImageView imageView;
        View view;
        int i;
        char c2;
        ImageView imageView2;
        Bitmap bitmap;
        boolean z3;
        int i2;
        int i3;
        View view2;
        Bitmap bitmap2;
        View rootView;
        boolean z4;
        z8c z8cVar = this.K;
        r36 r36Var = this.x;
        if (z && (getMeasuredWidth() == 0 || this.J0 == 0 || (!this.h2 && getMeasuredWidth() != 0 && (B(getMeasuredWidth(), getMeasuredHeight()) != this.J0 || this.T0 - cn.M(32.0f) != ((FrameLayout.LayoutParams) r36Var.getLayoutParams()).topMargin)))) {
            this.h2 = true;
            this.g2 = true;
            r36Var.setAlpha(0.0f);
            z8cVar.setAlpha(0.0f);
            this.o0 = true;
            requestLayout();
            return true;
        }
        this.g2 = false;
        if (getMeasuredWidth() == 0 || this.J0 == 0) {
            return false;
        }
        float measuredWidth = (getMeasuredWidth() - this.J0) / 2.0f;
        float M = ((FrameLayout.LayoutParams) r36Var.getLayoutParams()).topMargin + cn.M(32.0f) + this.A0;
        float f = this.J0;
        RectF rectF = this.e2;
        rectF.set(measuredWidth, M, measuredWidth + f, f + M);
        Bitmap bitmap3 = this.y0;
        ImageView imageView3 = this.N;
        View view3 = this.w;
        v1d v1dVar = this.d2;
        u36 u36Var = this.f;
        int[] iArr = this.S;
        if (z) {
            c = 1;
            z2 = 0;
            imageView = imageView3;
            view = view3;
        } else {
            try {
                bitmap = this.l2;
                this.l2 = null;
            } catch (Throwable unused) {
                imageView2 = imageView3;
            }
            if (bitmap == null || bitmap.isRecycled()) {
                imageView2 = imageView3;
            } else {
                imageView2 = imageView3;
                try {
                    if (SystemClock.uptimeMillis() - this.m2 > 150) {
                        bitmap.recycle();
                    }
                    if (bitmap == null) {
                        bitmap = this.I.getBitmap(Math.min(this.J0, cn.M(240.0f)), Math.min(this.J0, cn.M(240.0f)));
                    }
                } catch (Throwable unused2) {
                }
                if (bitmap != null) {
                    try {
                        bitmap3 = p(bitmap);
                    } catch (Throwable unused3) {
                    }
                    boolean z5 = this.j2;
                    this.j2 = false;
                    if (!this.i2 || z5) {
                        if (bitmap3 != null) {
                            int[] iArr2 = this.t2;
                            if (u36Var.D(iArr2)) {
                                this.i2 = false;
                                int i4 = iArr2[0];
                                int i5 = iArr2[1];
                                getLocationInWindow(iArr);
                                c = 1;
                                new RectF(rectF).offset(iArr[0], iArr[1]);
                                if (u36Var.O()) {
                                    RectF rectF2 = new RectF();
                                    if (!U() && this.W0 && this.Z0 > 0.95f && bitmap != null) {
                                        if (!bitmap3.isMutable()) {
                                            try {
                                                bitmap3 = bitmap3.copy(Bitmap.Config.ARGB_8888, true);
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                        float f2 = this.I1;
                                        float f3 = this.J1;
                                        float f4 = this.K1;
                                        if (bitmap3 != null && bitmap3.isMutable() && rectF.width() > 0.0f) {
                                            try {
                                                float width = bitmap3.getWidth();
                                                float f5 = f4 * width * 1.03f;
                                                float f6 = f2 * width;
                                                float height = f3 * bitmap3.getHeight();
                                                i2 = i5;
                                                try {
                                                    i3 = i4;
                                                    try {
                                                        int max = Math.max(2, Math.round(f5 * 2.0f));
                                                        Bitmap createBitmap = Bitmap.createBitmap(max, max, Bitmap.Config.ARGB_8888);
                                                        Canvas canvas = new Canvas(createBitmap);
                                                        Path path = new Path();
                                                        float f7 = max / 2.0f;
                                                        view2 = view3;
                                                        try {
                                                            path.addCircle(f7, f7, f7, Path.Direction.CW);
                                                            canvas.clipPath(path);
                                                            canvas.drawBitmap(bitmap, f7 - f6, f7 - height, (Paint) null);
                                                            Paint paint = new Paint(1);
                                                            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                            new Canvas(bitmap3).drawCircle(f6, height, f5, paint);
                                                            float width2 = rectF.width() / width;
                                                            float f8 = rectF.left;
                                                            float f9 = rectF.top;
                                                            rectF2.set(((f6 - f5) * width2) + f8, ((height - f5) * width2) + f9, ((f6 + f5) * width2) + f8, ((height + f5) * width2) + f9);
                                                            bitmap2 = createBitmap;
                                                        } catch (Throwable unused5) {
                                                        }
                                                    } catch (Throwable unused6) {
                                                    }
                                                } catch (Throwable unused7) {
                                                }
                                            } catch (Throwable unused8) {
                                            }
                                            byte b = 1;
                                            t1d t1dVar = new t1d(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                            g36 g36Var = new g36(this, this.G1, b);
                                            v1dVar.Q = false;
                                            v1dVar.b();
                                            v1dVar.W = t1dVar;
                                            v1dVar.a0 = g36Var;
                                            rootView = v1dVar.getRootView();
                                            if (rootView != null || rootView == v1dVar) {
                                                z4 = false;
                                                v1dVar.setVisibility(0);
                                                v1dVar.invalidate();
                                            } else {
                                                v1dVar.c0 = rootView;
                                                ce1 ce1Var = new ce1(v1dVar, rootView, (byte) 5);
                                                v1dVar.b0 = ce1Var;
                                                z4 = false;
                                                ce1Var.setBounds(0, 0, rootView.getWidth(), rootView.getHeight());
                                                rootView.getOverlay().add(v1dVar.b0);
                                                v1dVar.setVisibility(8);
                                                v1dVar.b0.invalidateSelf();
                                            }
                                            if (bitmap2 != null) {
                                                v1dVar.f0 = bitmap2;
                                                v1dVar.g0.set(rectF2);
                                                v1dVar.j0 = AnimationUtils.currentAnimationTimeMillis();
                                            }
                                            this.o0 = z4;
                                            if (view2 != null) {
                                                view2.invalidate();
                                            }
                                            r36Var.animate().cancel();
                                            r36Var.setAlpha(0.0f);
                                            z8cVar.animate().alpha(0.0f).setDuration(160L).start();
                                            this.O1.animate().alpha(0.0f).setStartDelay(0L).setDuration(160L).start();
                                            imageView2.setAlpha(0.0f);
                                            return true;
                                        }
                                    }
                                    i2 = i5;
                                    i3 = i4;
                                    view2 = view3;
                                    bitmap2 = null;
                                    byte b2 = 1;
                                    t1d t1dVar2 = new t1d(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                    g36 g36Var2 = new g36(this, this.G1, b2);
                                    v1dVar.Q = false;
                                    v1dVar.b();
                                    v1dVar.W = t1dVar2;
                                    v1dVar.a0 = g36Var2;
                                    rootView = v1dVar.getRootView();
                                    if (rootView != null) {
                                    }
                                    z4 = false;
                                    v1dVar.setVisibility(0);
                                    v1dVar.invalidate();
                                    if (bitmap2 != null) {
                                    }
                                    this.o0 = z4;
                                    if (view2 != null) {
                                    }
                                    r36Var.animate().cancel();
                                    r36Var.setAlpha(0.0f);
                                    z8cVar.animate().alpha(0.0f).setDuration(160L).start();
                                    this.O1.animate().alpha(0.0f).setStartDelay(0L).setDuration(160L).start();
                                    imageView2.setAlpha(0.0f);
                                    return true;
                                }
                                view = view3;
                                imageView = imageView2;
                                z3 = false;
                            }
                        }
                        c = 1;
                        view = view3;
                        imageView = imageView2;
                        z3 = false;
                    } else {
                        c = 1;
                        z3 = false;
                        view = view3;
                        imageView = imageView2;
                    }
                    this.i2 = z3;
                    z2 = z3;
                }
                bitmap = null;
                boolean z52 = this.j2;
                this.j2 = false;
                if (this.i2) {
                }
                if (bitmap3 != null) {
                }
                c = 1;
                view = view3;
                imageView = imageView2;
                z3 = false;
                this.i2 = z3;
                z2 = z3;
            }
            bitmap = null;
            if (bitmap == null) {
            }
            if (bitmap != null) {
            }
            bitmap = null;
            boolean z522 = this.j2;
            this.j2 = false;
            if (this.i2) {
            }
            if (bitmap3 != null) {
            }
            c = 1;
            view = view3;
            imageView = imageView2;
            z3 = false;
            this.i2 = z3;
            z2 = z3;
        }
        if (!u36Var.T(iArr)) {
            return z2;
        }
        int i6 = iArr[z2];
        int i7 = iArr[c];
        getLocationInWindow(iArr);
        float M3 = cn.M(12.0f) + (i6 - iArr[z2]);
        float M4 = cn.M(97.0f) + (i7 - iArr[c]);
        float M5 = cn.M(20.0f);
        float f10 = M3 - M5;
        float f11 = M4 - M5;
        float f12 = M3 + M5;
        float f13 = M4 + M5;
        RectF rectF3 = this.f2;
        rectF3.set(f10, f11, f12, f13);
        this.o0 = z;
        if (view != null) {
            view.invalidate();
        }
        r36Var.animate().cancel();
        r36Var.setScaleX(1.0f);
        r36Var.setScaleY(1.0f);
        r36Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        c0();
        r36Var.setAlpha(0.0f);
        int i8 = this.G1;
        float f14 = (z && this.r0) ? 0.15686275f : 0.0f;
        ri riVar = new ri((Object) this, i8, (byte) 9);
        RectF rectF4 = v1dVar.r;
        RectF rectF5 = v1dVar.s;
        if (z || !v1dVar.Q || !v1dVar.P || v1dVar.O == null) {
            v1dVar.x = false;
            v1dVar.w = z ? 0.5f : 0.32f;
            v1dVar.K = z ? 0.0f : 1.0f;
            v1dVar.L = z ? 1.0f : 0.0f;
            v1dVar.M = 0.0f;
            v1dVar.N = 0.0f;
            v1dVar.P = z;
            v1dVar.S = riVar;
            v1dVar.T = f14;
            rectF4.set(rectF);
            rectF5.set(rectF3);
            int width3 = (int) rectF4.width();
            Paint paint2 = v1dVar.h;
            int max2 = Math.max(64, Math.min(width3, 720));
            Bitmap bitmap4 = v1dVar.O;
            if (bitmap4 == null || bitmap4.getWidth() != max2) {
                Bitmap bitmap5 = v1dVar.O;
                if (bitmap5 != null) {
                    bitmap5.recycle();
                }
                v1dVar.O = Bitmap.createBitmap(max2, max2, Bitmap.Config.ARGB_8888);
            }
            v1dVar.O.eraseColor(0);
            Canvas canvas2 = new Canvas(v1dVar.O);
            float f15 = max2;
            float f16 = (f15 - 4.0f) / f15;
            float f17 = f15 / 2.0f;
            canvas2.scale(f16, f16, f17, f17);
            Paint paint3 = new Paint(3);
            if (bitmap3 == null || bitmap3.isRecycled()) {
                paint3.setColor(-12959930);
            } else {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                Matrix matrix = new Matrix();
                float max3 = Math.max(f15 / bitmap3.getWidth(), f15 / bitmap3.getHeight());
                matrix.setScale(max3, max3);
                matrix.postTranslate(y50.c(bitmap3.getWidth(), max3, f15, 2.0f), y50.c(bitmap3.getHeight(), max3, f15, 2.0f));
                bitmapShader.setLocalMatrix(matrix);
                paint3.setShader(bitmapShader);
            }
            Path path2 = new Path();
            float[] fArr = v1dVar.b;
            if (fArr != null) {
                i7a.c(path2, fArr, f17, f17, f17);
            } else {
                path2.addCircle(f17, f17, f17, Path.Direction.CW);
            }
            canvas2.drawPath(path2, paint3);
            if (v1dVar.T > 0.0f) {
                paint2.setColor(-16777216);
                paint2.setAlpha((int) (v1dVar.T * 255.0f));
                canvas2.drawPath(path2, paint2);
            }
            Bitmap bitmap6 = v1dVar.O;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            v1dVar.f.setShader(new BitmapShader(bitmap6, tileMode2, tileMode2));
            v1dVar.R = SystemClock.uptimeMillis();
            i = 1;
            v1dVar.Q = true;
            c2 = 0;
            v1dVar.setVisibility(0);
            v1dVar.invalidate();
        } else {
            v1dVar.P = false;
            v1dVar.S = riVar;
            v1dVar.x = true;
            v1dVar.y = v1dVar.K;
            v1dVar.H = v1dVar.L;
            v1dVar.I = v1dVar.M;
            v1dVar.J = Math.max(v1dVar.N, 0.0f);
            v1dVar.w = ((v1d.a(v1dVar.K) * 0.55f) + 0.45f) * 0.32f;
            rectF5.set(rectF3);
            v1dVar.R = SystemClock.uptimeMillis() - 8;
            v1dVar.invalidate();
            i = 1;
            c2 = 0;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.h0 = animatorSet;
        float[] fArr2 = new float[i];
        fArr2[c2] = z ? 1.0f : 0.0f;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(z8cVar, (Property<z8c, Float>) property, fArr2);
        float[] fArr3 = new float[i];
        fArr3[c2] = (this.m0 && z) ? 1.0f : 0.0f;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, fArr3);
        Animator[] animatorArr = new Animator[2];
        animatorArr[c2] = ofFloat;
        animatorArr[i] = ofFloat2;
        animatorSet.playTogether(animatorArr);
        this.h0.setStartDelay(z ? 120L : 0L);
        this.h0.setDuration(z ? 260L : 180L);
        this.h0.setInterpolator(m93.h);
        this.h0.start();
        if (!z) {
            return true;
        }
        setTranslationX(0.0f);
        for (int i9 = 0; i9 < z8cVar.getChildCount(); i9++) {
            View childAt = z8cVar.getChildAt(i9);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay((((z8cVar.getChildCount() - 1) - i9) * 50) + 120).setDuration(360L).setInterpolator(m93.k).start();
        }
        ValueAnimator valueAnimator = this.p2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.s2 = 1.0f;
        i6a i6aVar = this.y;
        i6aVar.setArcFade(1.0f);
        i6aVar.setArcReveal(0.0f);
        ValueAnimator valueAnimator2 = this.o2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat3;
        ofFloat3.addUpdateListener(new k36(this, (byte) 5));
        this.o2.setStartDelay(420L);
        this.o2.setDuration(380L);
        this.o2.setInterpolator(m93.h);
        this.o2.start();
        return true;
    }

    public final void P() {
        if (this.H0) {
            this.H0 = false;
            j38.e().k(j38.m1, 512);
        }
    }

    public final void Q() {
        this.m1 = 0L;
        if (this.o1) {
            return;
        }
        this.o1 = true;
        postOnAnimation(this.p1);
    }

    public final void R() {
        boolean z = this.X0;
        this.X0 = !z;
        f7a f7aVar = this.V;
        if (f7aVar != null) {
            x6a x6aVar = this.b0;
            y6a y6aVar = null;
            y6a y6aVar2 = x6aVar != null ? x6aVar.b : null;
            if (!z && y6aVar2 != null && y6aVar2 == (y6aVar = y6a.a)) {
                y6aVar = y6a.b;
            }
            f7a.C();
            if (f7aVar.B != y6aVar) {
                f7aVar.B = y6aVar;
                if (f7aVar.v != null) {
                    f7aVar.G();
                    f7aVar.t();
                    if (f7aVar.z && f7aVar.k0 == 3 && !f7aVar.D) {
                        if (f7aVar.l0 == 1) {
                            f7aVar.z = false;
                        }
                        f7aVar.a();
                        f7aVar.u();
                    }
                }
            }
        }
        this.r1 = this.f1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.q1 = currentAnimationTimeMillis;
        f7a f7aVar2 = this.V;
        if (f7aVar2 != null) {
            float f = this.r1;
            float f2 = this.X0 ? 1.0f : 0.0f;
            v5a v5aVar = f7aVar2.l.v;
            if (v5aVar != null) {
                v5aVar.N1 = f;
                v5aVar.O1 = f2;
                v5aVar.M1 = currentAnimationTimeMillis;
                Handler handler = v5aVar.E;
                if (handler != null && !v5aVar.D1) {
                    v5aVar.D1 = true;
                    handler.post(v5aVar.K1);
                }
            }
        }
        Q();
    }

    public final void S() {
        me meVar = this.H;
        if (meVar != null) {
            f7a f7aVar = this.V;
            int i = ((f7aVar == null || !f7aVar.p()) ? 0 : 1) | (u() ? 2 : 0);
            if (i != this.L2) {
                this.L2 = i;
                meVar.invalidate();
            }
        }
    }

    public final void T() {
        if (this.T1) {
            return;
        }
        setShapeMorphByView(this.V1 != null && K());
    }

    public final boolean U() {
        e7a e7aVar = this.a0;
        if (e7aVar == null) {
            return false;
        }
        int i = e7aVar.a;
        if (i == 5) {
            return true;
        }
        if (this.O0) {
            return i == 6 || i == 2;
        }
        return false;
    }

    public final void V() {
        e7a e7aVar;
        f7a f7aVar = this.V;
        if (f7aVar == null || (e7aVar = this.a0) == null || this.b0 == null) {
            return;
        }
        boolean z = !e7aVar.g;
        f7a.C();
        if (f7aVar.k0 != 3 || f7aVar.D || f7aVar.l0 == 1) {
            return;
        }
        f7aVar.z = z;
        f7aVar.a();
        f7aVar.u();
        Z();
    }

    public final void W() {
        e7a e7aVar;
        int min;
        Bitmap bitmap;
        f7a f7aVar;
        lu1 lu1Var;
        f7a f7aVar2 = this.V;
        if (f7aVar2 == null || (e7aVar = this.a0) == null) {
            return;
        }
        int i = e7aVar.a;
        if (i == 3) {
            C();
            return;
        }
        if (this.O0 && (i == 2 || i == 6)) {
            f7a.C();
            int i2 = f7aVar2.k0;
            if (i2 == 2 || i2 == 6) {
                f7aVar2.o.b("pause requested while starting: state=".concat(dg9.B(f7aVar2.k0)));
                f7aVar2.I = true;
                E(2);
                return;
            }
            return;
        }
        if (i == 5) {
            if (this.I.isAvailable()) {
                try {
                    min = Math.min(this.I.getWidth(), cn.M(240.0f));
                } catch (Throwable unused) {
                }
                if (min > 0) {
                    bitmap = this.I.getBitmap(min, min);
                    f7aVar = this.V;
                    f7aVar.getClass();
                    f7a.C();
                    if (f7aVar.k0 == 5 || f7aVar.T - f7aVar.S >= f7aVar.t) {
                    }
                    f7aVar.Y++;
                    f7aVar.I = false;
                    f7aVar.o.b("resume requested: trim=" + f7aVar.S + ".." + f7aVar.T + ", sourceDurationMs=" + f7aVar.N);
                    f7aVar.z();
                    f7aVar.D(6);
                    f7aVar.j.execute(new oo7((Object) f7aVar, f7aVar.r(), (Object) f7aVar.c0, (Object) f7aVar.b0, (Object) f7aVar.d0, (byte) 18));
                    if (bitmap != null) {
                        this.J.animate().cancel();
                        this.J.setImageBitmap(bitmap);
                        this.J.setAlpha(1.0f);
                        this.P0 = true;
                    }
                    this.d0 = null;
                    this.l0 = false;
                    this.O0 = true;
                    j38.f(this.n).k(j38.r2, new Object[0]);
                    a(true);
                    long j = this.a0.b;
                    w36 w36Var = this.c;
                    if (w36Var == null || (lu1Var = ((yx1) ((ew6) w36Var).a).e0) == null || !lu1Var.b2) {
                        return;
                    }
                    lu1Var.a2 = j;
                    j22 j22Var = lu1Var.c1;
                    if (j22Var != null && j22Var.r) {
                        j22Var.h = j;
                        j22Var.invalidate();
                    }
                    f22 f22Var = lu1Var.d2;
                    if (f22Var != null && f22Var.f) {
                        if (!f22Var.e) {
                            long j2 = f22Var.h;
                            if (j2 >= 0) {
                                if (!f22Var.c) {
                                    f22Var.a = f22.a(Math.max(0L, j - j2));
                                }
                                f22Var.invalidate();
                            }
                        }
                        f22Var.h = j;
                        f22Var.a = 1.0f;
                        f22Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = lu1Var.c2;
                    if (slideTextView == null || !slideTextView.K || slideTextView.n == 1.0f) {
                        return;
                    }
                    slideTextView.invalidate();
                    return;
                }
            }
            bitmap = null;
            f7aVar = this.V;
            f7aVar.getClass();
            f7a.C();
            if (f7aVar.k0 == 5) {
            }
        }
    }

    public final void X() {
        x6a x6aVar;
        e7a e7aVar = this.a0;
        boolean z = false;
        boolean z2 = (e7aVar == null || !e7aVar.a() || this.s0) ? false : true;
        this.L.setEnabled(z2);
        if (z2 && (x6aVar = this.b0) != null && x6aVar.c != 1) {
            z = true;
        }
        this.M.setEnabled(z);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y() {
        f7a f7aVar;
        boolean z;
        if (this.U0 == null || (f7aVar = this.V) == null) {
            return;
        }
        if (!this.s) {
            d5a d5aVar = f7aVar.l;
            if (d5aVar.n0 && !d5aVar.m0 && d5aVar.r1 > d5aVar.e) {
                z = true;
                if (z == this.U0.isEnabled()) {
                    if (!z) {
                        this.W0 = false;
                        s1d s1dVar = this.V0;
                        if (s1dVar != null) {
                            s1dVar.a(false);
                        }
                        T();
                        Q();
                    }
                    I(z, true);
                    return;
                }
                return;
            }
        }
        z = false;
        if (z == this.U0.isEnabled()) {
        }
    }

    public final void Z() {
        e7a e7aVar = this.a0;
        boolean z = e7aVar != null && e7aVar.g;
        boolean z2 = this.w2 > 0.5f;
        lt4 lt4Var = this.M;
        if (z2 != z) {
            if (this.y2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.y2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.y2.setColor(-419441142);
                lt4Var.setForeground(new ud(this));
            }
            ValueAnimator valueAnimator = this.x2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w2, z ? 1.0f : 0.0f);
            this.x2 = ofFloat;
            ofFloat.addUpdateListener(new k36(this, (byte) 2));
            this.x2.setDuration(220L);
            this.x2.setInterpolator(m93.h);
            this.x2.start();
        }
        w1d w1dVar = this.U;
        w1dVar.a(!z, true);
        if (lt4Var.getDrawable() != w1dVar) {
            lt4Var.setImageDrawable(w1dVar);
        }
    }

    public final void a0() {
        lu1 lu1Var;
        e7a e7aVar = this.a0;
        if (e7aVar != null) {
            long j = e7aVar.d;
            if (e7aVar.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + e7aVar.b) - e7aVar.c);
                this.z0 = min;
                this.y.setProgress(min / j);
                if (this.u2 < 1.0f && this.f.A()) {
                    J(true, true);
                }
                w36 w36Var = this.c;
                if (w36Var == null || (lu1Var = ((yx1) ((ew6) w36Var).a).e0) == null || !lu1Var.b2) {
                    return;
                }
                lu1Var.a2 = min;
                j22 j22Var = lu1Var.c1;
                if (j22Var != null && j22Var.r) {
                    j22Var.h = min;
                    j22Var.invalidate();
                }
                f22 f22Var = lu1Var.d2;
                if (f22Var != null && f22Var.f) {
                    if (!f22Var.e) {
                        long j2 = f22Var.h;
                        if (j2 >= 0) {
                            if (!f22Var.c) {
                                f22Var.a = f22.a(Math.max(0L, min - j2));
                            }
                            f22Var.invalidate();
                        }
                    }
                    f22Var.h = min;
                    f22Var.a = 1.0f;
                    f22Var.invalidate();
                }
                ChatActivityEnterView.SlideTextView slideTextView = lu1Var.c2;
                if (slideTextView == null || !slideTextView.K || slideTextView.n == 1.0f) {
                    return;
                }
                slideTextView.invalidate();
            }
        }
    }

    public final void b0(int i) {
        z8c z8cVar;
        f7a f7aVar;
        Bitmap bitmap;
        boolean z = i == 1 || i == 2 || i == 3;
        if (this.r2 || z == this.q2) {
            return;
        }
        this.q2 = z;
        if (!z) {
            this.Z1.setShown(false);
        }
        ValueAnimator valueAnimator = this.p2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.o2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        float f = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s2, z ? 1.0f : 0.0f);
        this.p2 = ofFloat;
        ofFloat.addUpdateListener(new k36(this, (byte) 6));
        this.p2.setDuration(z ? 320L : 240L);
        this.p2.setInterpolator(m93.h);
        this.p2.start();
        u36 u36Var = this.f;
        if (!z && (bitmap = this.y0) != null && !bitmap.isRecycled()) {
            try {
                u36Var.u(Bitmap.createScaledBitmap(this.y0, cn.M(64.0f), cn.M(64.0f), true));
            } catch (Throwable unused) {
            }
        }
        if (!z && (f7aVar = this.V) != null) {
            ArrayList m = f7aVar.m(Math.max(1L, getCurrentDurationMs()));
            if (!m.isEmpty()) {
                u36Var.Z(m);
            }
        }
        float f2 = z ? this.u2 : 0.0f;
        int i2 = 0;
        while (true) {
            z8cVar = this.K;
            long j = 200;
            if (i2 >= z8cVar.getChildCount()) {
                break;
            }
            View childAt = z8cVar.getChildAt(i2);
            childAt.animate().cancel();
            childAt.setTranslationX(f);
            childAt.setTranslationY(f);
            if (childAt instanceof ImageView) {
                ((ImageView) childAt).setImageAlpha(j38.d4);
            }
            ViewPropertyAnimator animate = childAt.animate();
            d71 d71Var = this.U0;
            ViewPropertyAnimator startDelay = animate.alpha(((childAt != d71Var || d71Var.isEnabled()) ? 1.0f : 0.45f) * f2).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L);
            if (z) {
                j = 320;
            }
            startDelay.setDuration(j).setInterpolator(m93.h).start();
            i2++;
            f = 0.0f;
        }
        z1d z1dVar = this.O1;
        if (z1dVar.getVisibility() == 0) {
            z1dVar.setOpen(false);
            z1dVar.animate().cancel();
            z1dVar.animate().alpha(z ? z8cVar.getAlpha() * this.u2 : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L).setDuration(z ? 320L : 200L).setInterpolator(m93.h).start();
        }
    }

    public final void c0() {
        this.x.setTranslationY(this.B0 + this.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            z1d z1dVar = this.O1;
            if (z1dVar.h) {
                Rect rect = this.S0;
                z1dVar.getHitRect(rect);
                if (!rect.contains((int) (motionEvent.getX() - (z1dVar.getParent() == this ? 0 : ((View) z1dVar.getParent()).getLeft())), (int) (motionEvent.getY() - (z1dVar.getParent() == this ? 0 : ((View) z1dVar.getParent()).getTop())))) {
                    z1dVar.setOpen(false);
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    z8c z8cVar = this.K;
                    if (z8cVar != null && z8cVar.getVisibility() == 0 && z8cVar.getAlpha() > 0.01f) {
                        float left = (x - z8cVar.getLeft()) - z8cVar.getTranslationX();
                        float top = (y - z8cVar.getTop()) - z8cVar.getTranslationY();
                        for (int i = 0; i < z8cVar.getChildCount(); i++) {
                            View childAt = z8cVar.getChildAt(i);
                            if (childAt.getVisibility() == 0 && childAt.getAlpha() > 0.01f) {
                                if (left < childAt.getTranslationX() + childAt.getLeft()) {
                                    continue;
                                } else if (left >= childAt.getTranslationX() + childAt.getRight()) {
                                    continue;
                                } else if (top < childAt.getTranslationY() + childAt.getTop()) {
                                    continue;
                                } else if (top >= childAt.getTranslationY() + childAt.getBottom()) {
                                }
                            }
                        }
                    }
                    this.R0 = true;
                    return true;
                }
            }
        }
        if (!this.R0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.R0 = false;
        return true;
    }

    @Override // y36
    public View getButtonsLayout() {
        return this.K;
    }

    @Override // y36
    public v36 getCameraContainer() {
        return this.x;
    }

    @Override // y36
    public RectF getCameraRect() {
        p36 p36Var = this.I;
        int[] iArr = this.O;
        p36Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], p36Var.getWidth() + r2, p36Var.getHeight() + iArr[1]);
    }

    @Override // y36
    public View getMuteImageView() {
        return this.N;
    }

    @Override // y36
    public Paint getPaint() {
        return this.y.getPaint();
    }

    @Override // y36
    public TextureView getTextureView() {
        return this.I;
    }

    public final void i(float f) {
        ValueAnimator valueAnimator = this.H2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C2, f);
        this.H2 = ofFloat;
        ofFloat.addUpdateListener(new k36(this, (byte) 1));
        this.H2.setDuration(f > 0.0f ? 380L : 300L);
        this.H2.setInterpolator(f > 0.0f ? m93.k : m93.h);
        this.H2.start();
    }

    public final void j() {
        e7a e7aVar;
        n0d n0dVar;
        if (this.V == null || (e7aVar = this.a0) == null || (n0dVar = this.d0) == null) {
            return;
        }
        long j = e7aVar.b;
        long max = Math.max(0L, n0dVar.a);
        long j2 = this.d0.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        f7a f7aVar = this.V;
        f7aVar.getClass();
        f7a.C();
        if (f7aVar.k0 == 5) {
            long max2 = Math.max(0L, Math.min(f7aVar.N, max));
            long max3 = Math.max(max2, Math.min(f7aVar.N, j));
            if (max3 - max2 >= Math.min(800L, f7aVar.N)) {
                f7aVar.S = max2;
                f7aVar.T = max3;
                ae4 ae4Var = f7aVar.e0;
                if (ae4Var != null) {
                    ae4Var.l1(max2);
                }
                f7aVar.d.getClass();
                f7aVar.u();
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        p36 p36Var = this.I;
        if (p36Var.getWidth() > 0 && p36Var.getHeight() > 0) {
            Matrix matrix = this.P;
            p36Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.Q;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / p36Var.getWidth();
                float height = bitmap.getHeight() / p36Var.getHeight();
                fArr[1] = (width / height) * fArr[1];
                fArr[2] = fArr[2] * width;
                fArr[3] = (height / width) * fArr[3];
                fArr[5] = fArr[5] * height;
                fArr[6] = fArr[6] / width;
                fArr[7] = fArr[7] / height;
                matrix.setValues(fArr);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(createBitmap).drawBitmap(bitmap, matrix, this.R);
                bitmap.recycle();
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void l(boolean z) {
        if (z()) {
            return;
        }
        boolean y = y();
        f7a f7aVar = this.V;
        if (f7aVar == null || !f7aVar.b()) {
            return;
        }
        this.F1 = true;
        this.i2 = y;
        boolean z2 = z && !y;
        this.j2 = z2;
        this.k2 = z2 ? Math.min(0.0f, this.f.g()) : Float.NaN;
        this.e0 = null;
        E(z ? 0 : 6);
        p4c p4cVar = this.c0;
        if (p4cVar != null) {
            p4cVar.d(true);
        }
        this.c0 = null;
        MediaController.x().W(false);
        N(false);
    }

    public final void m() {
        if (this.s0 || this.j0 != null) {
            this.x0++;
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.j0.cancel();
                this.j0 = null;
            }
            this.s0 = false;
            this.t0 = false;
            this.u0 = false;
            this.v0 = false;
        }
    }

    public final void n(float f, int i) {
        e7a e7aVar;
        if (this.V == null || (e7aVar = this.a0) == null || e7aVar.a != 5) {
            return;
        }
        j();
        if (i == 0) {
            this.V.x();
            return;
        }
        if (i == 1) {
            this.V.v();
            return;
        }
        if (i == 2) {
            f7a f7aVar = this.V;
            long j = (long) (f * this.a0.b);
            f7aVar.getClass();
            f7a.C();
            if (f7aVar.k0 != 5 || f7aVar.e0 == null) {
                return;
            }
            long j2 = f7aVar.S;
            f7aVar.e0.l1(Math.max(j2, Math.min(Math.max(j2, f7aVar.T - 1), j)));
            f7aVar.d.getClass();
        }
    }

    public final n0d o(File file, long j, o4c o4cVar) {
        a7a a7aVar;
        n0d n0dVar = new n0d();
        n0dVar.a = -1L;
        n0dVar.b = -1L;
        n0dVar.r = j;
        n0dVar.q = Math.max(1L, o4cVar == null ? file.length() : o4cVar.a);
        n0dVar.s = true;
        f7a f7aVar = this.V;
        n0dVar.n = (f7aVar == null || (a7aVar = f7aVar.x) == null) ? (byte) 30 : a7aVar.a;
        d7a d7aVar = this.W;
        short s = d7aVar == null ? (short) 480 : d7aVar.a;
        n0dVar.h = s;
        n0dVar.k = s;
        n0dVar.i = s;
        n0dVar.l = s;
        n0dVar.o = file.getAbsolutePath();
        if (o4cVar != null) {
            n0dVar.x = o4cVar.b;
            n0dVar.y = o4cVar.c;
            n0dVar.z = o4cVar.d;
            n0dVar.A = o4cVar.e;
        }
        return n0dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setScreenFlashEnabled(false);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.I2.layout(0, 0, i3 - i, i4 - i2);
        D();
        if (this.g2) {
            this.g2 = false;
            post(new i36(this, (byte) 0));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean T = this.f.T(this.S);
        int B = B(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int i3 = this.T0;
        if (this.V == null) {
            this.p0 = 0;
        } else {
            int i4 = this.p0;
            if (i4 > 0) {
                i3 = this.q0;
                B = i4;
            } else if (T) {
                this.p0 = B;
                this.q0 = i3;
            }
        }
        int M = cn.M(32.0f);
        r36 r36Var = this.x;
        ((FrameLayout.LayoutParams) r36Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.N;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((B / 2) + i3) - cn.M(24.0f);
        if (this.J0 != B) {
            this.J0 = B;
            int i5 = B + (M << 1);
            r36Var.getLayoutParams().width = i5;
            r36Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        e7a e7aVar;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Q0 = (this.V == null || (e7aVar = this.a0) == null || !e7aVar.a() || this.W0 || motionEvent.getPointerCount() != 1) ? false : true;
        }
        if (this.Q0) {
            int pointerCount = motionEvent.getPointerCount();
            f2d f2dVar = this.Z1;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                f2dVar.d(obtain);
                obtain.recycle();
                this.Q0 = false;
                return true;
            }
            if (actionMasked != 1 || (f2dVar.K && f2dVar.L)) {
                f2dVar.d(motionEvent);
            } else {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                f2dVar.d(obtain2);
                obtain2.recycle();
            }
            if (actionMasked == 1 || actionMasked == 3) {
                this.Q0 = false;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        f7a f7aVar;
        e7a e7aVar;
        super.onWindowVisibilityChanged(i);
        if (i == 0 || (f7aVar = this.V) == null || (e7aVar = this.a0) == null) {
            return;
        }
        if (e7aVar.a == 3) {
            C();
        } else if (e7aVar.e) {
            f7aVar.v();
        }
    }

    public final Bitmap p(Bitmap bitmap) {
        float[] fArr = this.V1;
        if (fArr == null) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Path path = new Path();
        i7a.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final void q() {
        setRecordingUiFrameClockActive(false);
        m();
        ValueAnimator valueAnimator = this.i0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.V == null || !z()) {
            f7a f7aVar = this.V;
            if (f7aVar != null) {
                f7aVar.y();
                this.V = null;
            }
        } else {
            this.g0 = true;
            this.V.y();
        }
        p4c p4cVar = this.c0;
        if (p4cVar != null && !this.g0) {
            p4cVar.d(!this.n0);
            this.c0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        P();
    }

    public final void r() {
        e7a e7aVar;
        if (this.e0 == null || this.f0 || this.V == null || (e7aVar = this.a0) == null) {
            return;
        }
        int i = e7aVar.a;
        if (i == 5) {
            j();
        } else if (i != 3) {
            return;
        }
        f7a f7aVar = this.V;
        boolean z = this.m0;
        boolean z2 = !z;
        f7aVar.getClass();
        f7a.C();
        int i2 = f7aVar.k0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            f7aVar.o.b("finish requested: state=" + dg9.B(f7aVar.k0) + ", includeAudio=" + z2 + ", durationMs=" + f7aVar.n() + ", trim=" + f7aVar.S + ".." + f7aVar.T);
            f7aVar.G = z2;
            if (f7aVar.k0 == 3) {
                f7aVar.N = f7aVar.n();
                f7aVar.F = true;
                f7aVar.g();
                f7aVar.i.removeCallbacks(f7aVar.f0);
                f7aVar.D(7);
                boolean Z = f7aVar.l.Z();
                f7aVar.J = Z;
                if (!Z) {
                    f7aVar.k(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                f7aVar.A();
                f7aVar.D(7);
                f7aVar.j.execute(new e08(f7aVar, f7aVar.c0, f7aVar.r() || z, f7aVar.d0, z2, f7aVar.r() ? 1 : 2, f7aVar.b0));
            }
            z3 = true;
        }
        this.f0 = z3;
    }

    public final void s() {
        if (this.G0) {
            f2d f2dVar = this.Z1;
            d2d d2dVar = f2dVar.M;
            if (f2dVar.x) {
                f2dVar.x = false;
                f2dVar.removeCallbacks(d2dVar);
                f2dVar.postDelayed(d2dVar, 2000L);
                f2dVar.invalidate();
            }
            this.G0 = false;
            this.E0 = -1;
            this.F0 = -1;
            if (this.V == null) {
                return;
            }
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D0, 0.0f);
            this.i0 = ofFloat;
            ofFloat.setDuration(350L);
            this.i0.addUpdateListener(new k36(this, (byte) 3));
            this.i0.start();
        }
    }

    @Override // y36
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // y36
    public void setIsMessageTransition(boolean z) {
        this.x.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        z8c z8cVar = this.K;
        z8cVar.setAlpha(0.0f);
        ChatActivityEnterView.u9 = new WeakReference(z8cVar);
        r36 r36Var = this.x;
        r36Var.setAlpha(0.0f);
        r36Var.setScaleX(0.1f);
        r36Var.setScaleY(0.1f);
        r36Var.setTranslationX(0.0f);
        ImageView imageView = this.N;
        imageView.setAlpha(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        this.y.getPaint().setAlpha(0);
        try {
            Activity activity = (Activity) getContext();
            if (i == 0) {
                activity.getWindow().addFlags(128);
            } else {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void t(float f, float f2, float f3) {
        ValueAnimator valueAnimator = this.K2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float alpha = this.I2.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.K2 = ofFloat;
        ofFloat.addUpdateListener(new vn(this, alpha, f, f3, f2, (byte) 3));
        this.K2.setDuration(250L);
        this.K2.setInterpolator(m93.h);
        this.K2.start();
    }

    public final boolean u() {
        f7a f7aVar;
        v5a v5aVar;
        if (this.Z0 <= 0.001f && this.f1 <= 0.001f) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        return (uptimeMillis >= this.N1 || !((f7aVar = this.V) == null || (v5aVar = f7aVar.l.v) == null || !v5aVar.J1)) && !this.L1 && uptimeMillis >= this.M1;
    }

    public final void v() {
        setDisplayRate(false);
        q();
        r36 r36Var = this.x;
        r36Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        c0();
        r36Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (this.r0) {
            this.r0 = false;
            q36 q36Var = this.J;
            q36Var.invalidate();
            q36Var.animate().cancel();
            q36Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(m93.j).start();
        }
    }

    public final void x(boolean z) {
        if (this.P0) {
            this.P0 = false;
            q36 q36Var = this.J;
            q36Var.animate().cancel();
            if (z) {
                q36Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(m93.j).start();
            } else {
                q36Var.setAlpha(0.0f);
            }
        }
    }

    public final boolean y() {
        e7a e7aVar = this.a0;
        if (e7aVar == null) {
            return false;
        }
        int i = e7aVar.a;
        return i == 4 || i == 5 || i == 6;
    }

    public final boolean z() {
        f7a f7aVar;
        if (this.e0 == null || !this.f0 || (f7aVar = this.V) == null) {
            return false;
        }
        f7a.C();
        int i = f7aVar.k0;
        new e7a(i, f7aVar.N, f7aVar.O, f7aVar.t, f7aVar.E, f7aVar.D, f7aVar.z);
        return i == 7;
    }
}
