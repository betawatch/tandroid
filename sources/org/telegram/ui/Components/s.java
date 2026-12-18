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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s extends r26 {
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
    public final ld H;
    public boolean H0;
    private final Path H1;
    public ValueAnimator H2;
    public final i26 I;
    public float I0;
    public float I1;
    public final View I2;
    public final j26 J;
    public int J0;
    public float J1;
    public hn0 J2;
    public final y6c K;
    public long K0;
    public float K1;
    public ValueAnimator K2;
    public final fs4 L;
    public boolean L0;
    public boolean L1;
    public int L2;
    public final fs4 M;
    public boolean M0;
    public long M1;
    public final ImageView N;
    public final b26 N0;
    public long N1;
    public final int[] O;
    public boolean O0;
    public final ozc O1;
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
    public final lzc T;
    public int T0;
    public boolean T1;
    public final lzc U;
    public final d61 U0;
    public boolean U1;
    public r5a V;
    public final hzc V0;
    public volatile float[] V1;
    public p5a W;
    public boolean W0;
    private final Path W1;
    public boolean X0;
    public long X1;
    public byte Y0;
    public final f26 Y1;
    public float Z0;
    public final uzc Z1;
    public q5a a0;
    public float a1;
    public float a2;
    public j5a b0;
    public float b1;
    public ValueAnimator b2;
    public o2c c0;
    public float c1;
    public final int[] c2;
    public byc d0;
    public float d1;
    public final kzc d2;
    public l26 e0;
    public float e1;
    public final RectF e2;
    public final n26 f;
    public boolean f0;
    public float f1;
    public final RectF f2;
    public boolean g0;
    public boolean g1;
    public boolean g2;
    public final f6c h;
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
    public final f26 p1;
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
    public final kn4 v2;
    public final View w;
    public long w0;
    public float w1;
    public float w2;
    public final k26 x;
    public int x0;
    public float x1;
    public ValueAnimator x2;
    public final t4a y;
    public Bitmap y0;
    public float y1;
    public GradientDrawable y2;
    public long z0;
    public float z1;
    public h26 z2;

    public s(Context context, n26 n26Var, f6c f6cVar, boolean z) {
        super(context);
        this.n = ztc.w0;
        this.O = new int[2];
        this.P = new Matrix();
        this.Q = new float[9];
        byte b = 3;
        this.R = new Paint(3);
        this.S = new int[2];
        this.E0 = -1;
        this.F0 = -1;
        this.I0 = Float.NaN;
        final byte b2 = 1;
        this.N0 = new b26(this, b2);
        this.S0 = new Rect();
        this.b1 = 0.71f;
        this.c1 = 0.29f;
        this.p1 = new f26(this, b2);
        this.A1 = new RectF();
        this.B1 = new RectF();
        this.C1 = new Matrix();
        this.D1 = new Paint(3);
        this.H1 = new Path();
        this.R1 = new float[512];
        this.S1 = new float[512];
        this.W1 = new Path();
        final byte b3 = 0;
        this.Y1 = new f26(this, b3);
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
        this.v2 = new kn4(this);
        this.B2 = ep7.e1().getFloat("vm_flash_level", 1.0f);
        this.F2 = -1;
        this.G2 = new Paint(1);
        this.L2 = -1;
        this.f = n26Var;
        this.h = f6cVar;
        this.r = n26Var.getClassGuid();
        this.s = n26Var.B();
        this.w = n26Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.I2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.j9 = 0.0f;
        addView(view, zdf.e(-1, -1, v18.D1));
        k26 k26Var = new k26(this, context);
        this.x = k26Var;
        t4a t4aVar = new t4a(context);
        this.y = t4aVar;
        ld ldVar = new ld((byte) 28, context, (Object) this);
        this.H = ldVar;
        i26 i26Var = new i26(b3, context, this);
        i26Var.setOpaque(false);
        i26Var.setClickable(true);
        i26Var.setCameraDistance(cm.M(8000.0f));
        this.I = i26Var;
        ldVar.addView(i26Var, zdf.e(-1, -1, v18.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        j26 j26Var = new j26(this, context, paint);
        this.J = j26Var;
        j26Var.setOutlineProvider(new bn0(this, (byte) 6));
        j26Var.setClipToOutline(true);
        ldVar.addView(j26Var, zdf.e(-1, -1, v18.D1));
        uzc uzcVar = new uzc(context);
        this.Z1 = uzcVar;
        uzcVar.setListener(new c26(this));
        ldVar.addView(uzcVar, zdf.e(-1, -1, v18.D1));
        t4aVar.addView(ldVar, zdf.d(-1, -1.0f, v18.D1, 32.0f, 32.0f, 32.0f, 32.0f));
        t4aVar.setArcInset(cm.M(32.0f));
        t4aVar.setDayTheme(f6cVar == null || !f6cVar.a());
        k26Var.addView(t4aVar, zdf.e(-1, -1, v18.D1));
        int i = cm.v;
        addView(k26Var, new FrameLayout.LayoutParams(i, i, 49));
        kzc kzcVar = new kzc(context);
        this.d2 = kzcVar;
        kzcVar.a = new p34(this, n26Var, (byte) 11);
        addView(kzcVar, zdf.e(-1, -1, v18.D1));
        y6c y6cVar = new y6c((byte) 8, context, this);
        this.K = y6cVar;
        y6cVar.setOrientation(0);
        y6cVar.setClipChildren(false);
        y6cVar.setClipToPadding(false);
        addView(y6cVar, zdf.e(-2, 50, 51));
        fs4 fs4Var = new fs4(context);
        this.L = fs4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        fs4Var.setScaleType(scaleType);
        fs4Var.setContentDescription(on6.M0(2131754747, null));
        fs4Var.setOnClickListener(new View.OnClickListener(this) { // from class: e26
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                q5a q5aVar;
                q5a q5aVar2;
                int i2;
                byte b4 = b3;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.V != null && (q5aVar = sVar.a0) != null && sVar.b0 != null && q5aVar.a() && !sVar.s0) {
                            k5a k5aVar = sVar.b0.a;
                            k5a k5aVar2 = k5a.a;
                            if (k5aVar == k5aVar2) {
                                k5aVar2 = k5a.b;
                            }
                            if (sVar.W0 && sVar.Z0 > 0.95f) {
                                sVar.R();
                                lzc lzcVar = sVar.T;
                                lzcVar.o = lzcVar.n;
                                lzcVar.p += 180.0f;
                                lzcVar.q = SystemClock.uptimeMillis();
                                lzcVar.invalidateSelf();
                                break;
                            } else {
                                g4a g4aVar = sVar.V.l.v;
                                if (g4aVar != null) {
                                    g4aVar.O0 = true;
                                    g4aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                r5a r5aVar = sVar.V;
                                r5aVar.getClass();
                                r5a.C();
                                if (!r5aVar.q()) {
                                    if (r5aVar.u != k5aVar2) {
                                        r5aVar.o.b("camera facing requested: " + r5aVar.u + " -> " + k5aVar2 + ", state=" + le9.B(r5aVar.k0));
                                        r5aVar.u = k5aVar2;
                                        int i3 = r5aVar.k0;
                                        if (i3 == 3 || i3 == 2) {
                                            boolean z3 = r5aVar.z;
                                            r5aVar.g();
                                            r5aVar.A = z3 && r5aVar.k0 == 3;
                                            o3a o3aVar = r5aVar.l;
                                            o3aVar.E = k5aVar2;
                                            Handler handler = o3aVar.n;
                                            if (o3aVar.V && handler != null) {
                                                handler.post(new ay9(o3aVar, k5aVar2, (byte) 9));
                                                z2 = true;
                                            }
                                            r5aVar.D = z2;
                                        }
                                        r5aVar.t();
                                        r5aVar.u();
                                    }
                                    lzc lzcVar2 = sVar.T;
                                    lzcVar2.o = lzcVar2.n;
                                    lzcVar2.p += 180.0f;
                                    lzcVar2.q = SystemClock.uptimeMillis();
                                    lzcVar2.invalidateSelf();
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        sVar.V();
                        break;
                    default:
                        if (sVar.V != null && (q5aVar2 = sVar.a0) != null && q5aVar2.a()) {
                            boolean z4 = sVar.W0;
                            sVar.W0 = !z4;
                            if (z4 && !sVar.X0 && sVar.Z0 > 0.95f && sVar.f1 < 0.001f) {
                                i26 i26Var2 = sVar.I;
                                int width = i26Var2.getWidth();
                                int height = i26Var2.getHeight();
                                if (width > 0 && height > 0 && i26Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = i26Var2.getBitmap(i4, i5);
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
                                                ld ldVar2 = sVar.H;
                                                if (ldVar2 != null) {
                                                    ldVar2.invalidate();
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
                            hzc hzcVar = sVar.V0;
                            if (hzcVar != null) {
                                hzcVar.a(sVar.W0);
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
        fs4 fs4Var2 = new fs4(context);
        this.M = fs4Var2;
        fs4Var2.setScaleType(scaleType);
        fs4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: e26
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                q5a q5aVar;
                q5a q5aVar2;
                int i2;
                byte b4 = b2;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.V != null && (q5aVar = sVar.a0) != null && sVar.b0 != null && q5aVar.a() && !sVar.s0) {
                            k5a k5aVar = sVar.b0.a;
                            k5a k5aVar2 = k5a.a;
                            if (k5aVar == k5aVar2) {
                                k5aVar2 = k5a.b;
                            }
                            if (sVar.W0 && sVar.Z0 > 0.95f) {
                                sVar.R();
                                lzc lzcVar = sVar.T;
                                lzcVar.o = lzcVar.n;
                                lzcVar.p += 180.0f;
                                lzcVar.q = SystemClock.uptimeMillis();
                                lzcVar.invalidateSelf();
                                break;
                            } else {
                                g4a g4aVar = sVar.V.l.v;
                                if (g4aVar != null) {
                                    g4aVar.O0 = true;
                                    g4aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                r5a r5aVar = sVar.V;
                                r5aVar.getClass();
                                r5a.C();
                                if (!r5aVar.q()) {
                                    if (r5aVar.u != k5aVar2) {
                                        r5aVar.o.b("camera facing requested: " + r5aVar.u + " -> " + k5aVar2 + ", state=" + le9.B(r5aVar.k0));
                                        r5aVar.u = k5aVar2;
                                        int i3 = r5aVar.k0;
                                        if (i3 == 3 || i3 == 2) {
                                            boolean z3 = r5aVar.z;
                                            r5aVar.g();
                                            r5aVar.A = z3 && r5aVar.k0 == 3;
                                            o3a o3aVar = r5aVar.l;
                                            o3aVar.E = k5aVar2;
                                            Handler handler = o3aVar.n;
                                            if (o3aVar.V && handler != null) {
                                                handler.post(new ay9(o3aVar, k5aVar2, (byte) 9));
                                                z2 = true;
                                            }
                                            r5aVar.D = z2;
                                        }
                                        r5aVar.t();
                                        r5aVar.u();
                                    }
                                    lzc lzcVar2 = sVar.T;
                                    lzcVar2.o = lzcVar2.n;
                                    lzcVar2.p += 180.0f;
                                    lzcVar2.q = SystemClock.uptimeMillis();
                                    lzcVar2.invalidateSelf();
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        sVar.V();
                        break;
                    default:
                        if (sVar.V != null && (q5aVar2 = sVar.a0) != null && q5aVar2.a()) {
                            boolean z4 = sVar.W0;
                            sVar.W0 = !z4;
                            if (z4 && !sVar.X0 && sVar.Z0 > 0.95f && sVar.f1 < 0.001f) {
                                i26 i26Var2 = sVar.I;
                                int width = i26Var2.getWidth();
                                int height = i26Var2.getHeight();
                                if (width > 0 && height > 0 && i26Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = i26Var2.getBitmap(i4, i5);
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
                                                ld ldVar2 = sVar.H;
                                                if (ldVar2 != null) {
                                                    ldVar2.invalidate();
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
                            hzc hzcVar = sVar.V0;
                            if (hzcVar != null) {
                                hzcVar.a(sVar.W0);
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
        fs4Var2.setOnLongClickListener(new au(this, (byte) 5));
        fs4Var2.setOnTouchListener(new View.OnTouchListener(this) { // from class: a26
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
                vc4 vc4Var;
                VelocityTracker velocityTracker;
                byte b4 = b2;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        uzc uzcVar2 = sVar.Z1;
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
                                            if (!sVar.g1 && Math.hypot((x - sVar.i1) * width, (y - sVar.j1) * height) > cm.M(8.0f)) {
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
                                            hzc hzcVar = sVar.V0;
                                            if (hzcVar != null) {
                                                hzcVar.b(b5);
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
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.G0 || sVar.W0 || !sVar.a0.a() || !uzcVar2.d(motionEvent))) {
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
                                        r5a r5aVar = sVar.V;
                                        if (r5aVar != null && i2 == 5) {
                                            boolean z5 = sVar.m0;
                                            sVar.m0 = !z5;
                                            r5a.C();
                                            if (r5aVar.k0 == 5 && (vc4Var = r5aVar.e0) != null) {
                                                vc4Var.R(!z5 ? 0.0f : f);
                                            }
                                            byc bycVar = sVar.d0;
                                            if (bycVar != null) {
                                                bycVar.u = sVar.m0;
                                            }
                                            imageView.animate().cancel();
                                            wz8.t(imageView.animate(), sVar.m0 ? f : 0.0f, 180L);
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
                                        j5a j5aVar = sVar.b0;
                                        float f7 = j5aVar == null ? f : j5aVar.d;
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
                                            uzcVar2.removeCallbacks(uzcVar2.N);
                                            uzcVar2.n = max2;
                                            if (!uzcVar2.w) {
                                                uzcVar2.setShown(true);
                                            }
                                            uzcVar2.x = true;
                                            uzcVar2.removeCallbacks(uzcVar2.M);
                                            uzcVar2.invalidate();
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
                            float i3 = Utilities.i(((sVar.D2 - motionEvent.getRawY()) / cm.M(138.0f)) + sVar.E2, 1.0f, 0.1f);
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
                            h26 h26Var = sVar.z2;
                            if (h26Var != null) {
                                h26Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.A2 = false;
                            ep7.e1().edit().putFloat("vm_flash_level", sVar.B2).apply();
                            sVar.i(0.0f);
                        }
                        return true;
                }
            }
        });
        y6cVar.addView(fs4Var2, zdf.o(50, 50));
        y6cVar.addView(fs4Var, zdf.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        nkf.b(fs4Var2, 0.08f, 1.4f);
        nkf.b(fs4Var, 0.08f, 1.4f);
        hzc hzcVar = new hzc();
        this.V0 = hzcVar;
        hzcVar.s = cm.M(22.0f);
        if (f6cVar != null && f6cVar.a()) {
            hzcVar.i = -3092272;
            hzcVar.j = -13853712;
            hzcVar.invalidateSelf();
        }
        d61 d61Var = new d61(context, b);
        this.U0 = d61Var;
        d61Var.setScaleType(scaleType);
        d61Var.setImageDrawable(hzcVar);
        d61Var.setContentDescription("Dual camera");
        I(false, false);
        final byte b4 = 2;
        d61Var.setOnClickListener(new View.OnClickListener(this) { // from class: e26
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                q5a q5aVar;
                q5a q5aVar2;
                int i2;
                byte b42 = b4;
                boolean z2 = false;
                s sVar = this.b;
                switch (b42) {
                    case 0:
                        if (sVar.V != null && (q5aVar = sVar.a0) != null && sVar.b0 != null && q5aVar.a() && !sVar.s0) {
                            k5a k5aVar = sVar.b0.a;
                            k5a k5aVar2 = k5a.a;
                            if (k5aVar == k5aVar2) {
                                k5aVar2 = k5a.b;
                            }
                            if (sVar.W0 && sVar.Z0 > 0.95f) {
                                sVar.R();
                                lzc lzcVar = sVar.T;
                                lzcVar.o = lzcVar.n;
                                lzcVar.p += 180.0f;
                                lzcVar.q = SystemClock.uptimeMillis();
                                lzcVar.invalidateSelf();
                                break;
                            } else {
                                g4a g4aVar = sVar.V.l.v;
                                if (g4aVar != null) {
                                    g4aVar.O0 = true;
                                    g4aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                r5a r5aVar = sVar.V;
                                r5aVar.getClass();
                                r5a.C();
                                if (!r5aVar.q()) {
                                    if (r5aVar.u != k5aVar2) {
                                        r5aVar.o.b("camera facing requested: " + r5aVar.u + " -> " + k5aVar2 + ", state=" + le9.B(r5aVar.k0));
                                        r5aVar.u = k5aVar2;
                                        int i3 = r5aVar.k0;
                                        if (i3 == 3 || i3 == 2) {
                                            boolean z3 = r5aVar.z;
                                            r5aVar.g();
                                            r5aVar.A = z3 && r5aVar.k0 == 3;
                                            o3a o3aVar = r5aVar.l;
                                            o3aVar.E = k5aVar2;
                                            Handler handler = o3aVar.n;
                                            if (o3aVar.V && handler != null) {
                                                handler.post(new ay9(o3aVar, k5aVar2, (byte) 9));
                                                z2 = true;
                                            }
                                            r5aVar.D = z2;
                                        }
                                        r5aVar.t();
                                        r5aVar.u();
                                    }
                                    lzc lzcVar2 = sVar.T;
                                    lzcVar2.o = lzcVar2.n;
                                    lzcVar2.p += 180.0f;
                                    lzcVar2.q = SystemClock.uptimeMillis();
                                    lzcVar2.invalidateSelf();
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        sVar.V();
                        break;
                    default:
                        if (sVar.V != null && (q5aVar2 = sVar.a0) != null && q5aVar2.a()) {
                            boolean z4 = sVar.W0;
                            sVar.W0 = !z4;
                            if (z4 && !sVar.X0 && sVar.Z0 > 0.95f && sVar.f1 < 0.001f) {
                                i26 i26Var2 = sVar.I;
                                int width = i26Var2.getWidth();
                                int height = i26Var2.getHeight();
                                if (width > 0 && height > 0 && i26Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = i26Var2.getBitmap(i4, i5);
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
                                                ld ldVar2 = sVar.H;
                                                if (ldVar2 != null) {
                                                    ldVar2.invalidate();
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
                            hzc hzcVar2 = sVar.V0;
                            if (hzcVar2 != null) {
                                hzcVar2.a(sVar.W0);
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
        y6cVar.addView(d61Var, zdf.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        nkf.b(d61Var, 0.08f, 1.4f);
        ozc ozcVar = new ozc(context);
        this.O1 = ozcVar;
        if (f6cVar != null && f6cVar.a()) {
            ozcVar.w = -3092272;
            ozcVar.x = -855310;
        }
        int i2 = ep7.e1().getInt("vm_last_shape", 0);
        this.Q1 = i2;
        ozcVar.setSelected(i2);
        ozcVar.setListener(new ah3(this));
        addView(ozcVar, zdf.e(v18.v2, 50, 51));
        lzc lzcVar = new lzc(1);
        this.T = lzcVar;
        fs4Var.setImageDrawable(lzcVar);
        lzc lzcVar2 = new lzc(0);
        this.U = lzcVar2;
        lzcVar2.a(true, false);
        fs4Var2.setImageDrawable(lzcVar2);
        Z();
        if (z && f6cVar != null && !f6cVar.a()) {
            fs4Var.setInvert(0.75f);
            fs4Var2.setInvert(0.75f);
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, zdf.e(48, 48, 17));
        i26Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: a26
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
                vc4 vc4Var;
                VelocityTracker velocityTracker;
                byte b42 = b3;
                s sVar = this.b;
                switch (b42) {
                    case 0:
                        uzc uzcVar2 = sVar.Z1;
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
                                            if (!sVar.g1 && Math.hypot((x - sVar.i1) * width, (y - sVar.j1) * height) > cm.M(8.0f)) {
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
                                            hzc hzcVar2 = sVar.V0;
                                            if (hzcVar2 != null) {
                                                hzcVar2.b(b5);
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
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.G0 || sVar.W0 || !sVar.a0.a() || !uzcVar2.d(motionEvent))) {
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
                                        r5a r5aVar = sVar.V;
                                        if (r5aVar != null && i22 == 5) {
                                            boolean z5 = sVar.m0;
                                            sVar.m0 = !z5;
                                            r5a.C();
                                            if (r5aVar.k0 == 5 && (vc4Var = r5aVar.e0) != null) {
                                                vc4Var.R(!z5 ? 0.0f : f);
                                            }
                                            byc bycVar = sVar.d0;
                                            if (bycVar != null) {
                                                bycVar.u = sVar.m0;
                                            }
                                            imageView2.animate().cancel();
                                            wz8.t(imageView2.animate(), sVar.m0 ? f : 0.0f, 180L);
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
                                        j5a j5aVar = sVar.b0;
                                        float f7 = j5aVar == null ? f : j5aVar.d;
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
                                            uzcVar2.removeCallbacks(uzcVar2.N);
                                            uzcVar2.n = max2;
                                            if (!uzcVar2.w) {
                                                uzcVar2.setShown(true);
                                            }
                                            uzcVar2.x = true;
                                            uzcVar2.removeCallbacks(uzcVar2.M);
                                            uzcVar2.invalidate();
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
                            float i3 = Utilities.i(((sVar.D2 - motionEvent.getRawY()) / cm.M(138.0f)) + sVar.E2, 1.0f, 0.1f);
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
                            h26 h26Var = sVar.z2;
                            if (h26Var != null) {
                                h26Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.A2 = false;
                            ep7.e1().edit().putFloat("vm_flash_level", sVar.B2).apply();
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
        q5a q5aVar;
        r5a r5aVar = this.V;
        if (r5aVar == null || (q5aVar = this.a0) == null) {
            return 0L;
        }
        return q5aVar.a == 3 ? r5aVar.n() : q5aVar.b;
    }

    private void setDisplayRate(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = cm.X(getContext());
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
        b26 b26Var = this.N0;
        if (z) {
            wk2.e().a(30, b26Var);
        } else {
            wk2.e().h(b26Var);
        }
        a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = cm.X(getContext());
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
        ld ldVar = this.H;
        if (this.L1 != z) {
            this.L1 = z;
            if (z) {
                r5a r5aVar = this.V;
                if (r5aVar != null) {
                    o3a o3aVar = r5aVar.l;
                    o3aVar.t1 = true;
                    g4a g4aVar = o3aVar.v;
                    if (g4aVar != null) {
                        g4aVar.Y1 = true;
                    }
                }
            } else {
                this.M1 = SystemClock.uptimeMillis() + 150;
                r5a r5aVar2 = this.V;
                if (r5aVar2 != null) {
                    o3a o3aVar2 = r5aVar2.l;
                    o3aVar2.t1 = false;
                    g4a g4aVar2 = o3aVar2.v;
                    if (g4aVar2 != null) {
                        g4aVar2.Y1 = false;
                    }
                }
                if (ldVar != null) {
                    ldVar.postInvalidateDelayed(166L);
                }
            }
            if (ldVar != null) {
                ldVar.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShownShape(float[] fArr) {
        j26 j26Var;
        boolean z = (this.V1 == null) != (fArr == null);
        this.V1 = fArr;
        if (z && (j26Var = this.J) != null) {
            j26Var.invalidateOutline();
        }
        ld ldVar = this.H;
        if (ldVar != null) {
            ldVar.invalidate();
        }
        kzc kzcVar = this.d2;
        if (kzcVar != null) {
            kzcVar.setShape(fArr);
        }
        t4a t4aVar = this.y;
        if (t4aVar != null) {
            t4aVar.setShapeRadii(fArr);
        }
        uzc uzcVar = this.Z1;
        if (uzcVar != null) {
            uzcVar.setShape(fArr);
        }
    }

    public final void A() {
        if (this.s0 && this.v0 && this.t0 && this.u0) {
            this.s0 = false;
            pj4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            X();
        }
    }

    public final int B(int i, int i2) {
        int i3;
        int M = cm.M(24.0f) + cm.m;
        int M3 = i2 - cm.M(250.0f);
        n26 n26Var = this.f;
        int[] iArr = this.S;
        boolean T = n26Var.T(iArr);
        int i4 = 0;
        if (T) {
            int i5 = iArr[0];
            int i6 = iArr[1];
            getLocationInWindow(iArr);
            int M4 = ((i6 - iArr[1]) - ((int) (cm.M(44.0f) * 1.5f))) - cm.M(20.0f);
            int M5 = (i6 - iArr[1]) - (cm.M(44.0f) / 2);
            i3 = (i5 - iArr[0]) - (cm.M(44.0f) / 2);
            i4 = M5;
            M3 = M4;
        } else {
            i3 = 0;
        }
        int M6 = M3 - cm.M(16.0f);
        int max = Math.max(cm.M(160.0f), Math.min(cm.M(370.0f), Math.min(i - cm.M(32.0f), M6 - M)));
        int min = Math.min(Math.max(M, ((int) (i2 * 0.4f)) - (max / 2)), Math.max(M, M6 - max));
        if (T) {
            int M7 = (i4 - cm.M(16.0f)) - M;
            int min2 = Math.min(y40.z(32.0f, i, cm.M(370.0f)), Math.min(((i3 - cm.M(16.0f)) << 1) - i, M7));
            if (min2 > max) {
                min = wz8.g(M7, min2, 2, M);
                max = min2;
            }
        }
        this.T0 = min;
        return max;
    }

    public final void C() {
        q5a q5aVar;
        if (this.V == null || (q5aVar = this.a0) == null || q5aVar.a != 3) {
            return;
        }
        E(2);
        this.V.w();
    }

    public final void D() {
        n26 n26Var = this.f;
        int[] iArr = this.S;
        boolean T = n26Var.T(iArr);
        ozc ozcVar = this.O1;
        y6c y6cVar = this.K;
        if (!T) {
            y6cVar.setTranslationX(cm.M(16.0f) - cm.M(3.0f));
            y6cVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - cm.M(87.0f));
            ozcVar.setVisibility(8);
            return;
        }
        int i = iArr[0];
        int i2 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i2 - iArr[1]) - cm.M(25.0f);
        int M3 = cm.M(16.0f);
        float M4 = M3 - cm.M(3.0f);
        this.P1 = M4;
        y6cVar.setTranslationX(M4 + (ozcVar.h ? -(cm.M(160.0f) - cm.M(44.0f)) : 0));
        y6cVar.setTranslationY(M);
        int M5 = (i - iArr[0]) - cm.M(22.0f);
        int i3 = 0;
        for (int i4 = 0; i4 < y6cVar.getChildCount(); i4++) {
            if (y6cVar.getChildAt(i4).getVisibility() != 8) {
                i3++;
            }
        }
        int i5 = i3 + 1;
        int max = Math.max(cm.M(12.0f), ((M5 - M3) - (cm.M(44.0f) * i5)) / Math.max(1, i5));
        ozcVar.setTranslationX(cm.M(3.0f) + ((M5 - max) - ozcVar.getLayoutParams().width));
        ozcVar.setTranslationY(y6cVar.getTranslationY());
        for (int i6 = 1; i6 < y6cVar.getChildCount(); i6++) {
            View childAt = y6cVar.getChildAt(i6);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.leftMargin != max - cm.M(6.0f)) {
                layoutParams.leftMargin = max - cm.M(6.0f);
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void E(int i) {
        if (this.l0 && i == 2) {
            return;
        }
        this.l0 = true;
        v18.f(this.n).k(v18.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void F() {
        if (this.V != null) {
            float max = Math.max(0.0f, this.Z0);
            byte b = this.Y0;
            float b2 = bkf.b(0.3f, b);
            float c = bkf.c(0.3f, b);
            float z = nk4.z(this.b1, b2, max, b2);
            float z2 = nk4.z(this.c1, c, max, c);
            float f = (0.16000001f * max) + 0.02f;
            boolean z3 = max > 0.001f || this.f1 > 0.001f;
            if (z3 && !this.E1) {
                this.N1 = SystemClock.uptimeMillis() + 150;
                ld ldVar = this.H;
                if (ldVar != null) {
                    ldVar.postInvalidateDelayed(166L);
                }
            }
            this.E1 = z3;
            r5a r5aVar = this.V;
            float f2 = this.f1;
            g4a g4aVar = r5aVar.l.v;
            if (g4aVar != null) {
                g4aVar.m0 = z;
                g4aVar.n0 = z2;
                g4aVar.o0 = f;
                g4aVar.p0 = 1.0f;
                g4aVar.q0 = f2;
                g4aVar.l0 = z3;
                if (z3 && (z != g4aVar.U1 || z2 != g4aVar.V1 || f != g4aVar.W1)) {
                    g4aVar.X1 = SystemClock.uptimeMillis() + 120;
                }
                g4aVar.U1 = z;
                g4aVar.V1 = z2;
                g4aVar.W1 = f;
                Handler handler = g4aVar.E;
                if (handler != null && z3 && (((f2 > 0.001f && f2 < 0.999f) || g4aVar.X1 > SystemClock.uptimeMillis()) && !g4aVar.C1)) {
                    g4aVar.C1 = true;
                    handler.post(g4aVar.J1);
                }
            }
            r5a r5aVar2 = this.V;
            r5aVar2.m.b = (this.W0 ? 1 : 0) | (this.X0 ? 2 : 0);
            this.V.m.c = this.Y0;
            r5a r5aVar3 = this.V;
            boolean z4 = this.g1;
            float f3 = this.b1;
            float f4 = this.c1;
            r5aVar3.m.e = f3;
            r5aVar3.m.f = f4;
            r5aVar3.m.d = z4;
            this.I1 = z;
            this.J1 = z2;
            this.K1 = f;
            ld ldVar2 = this.H;
            if (ldVar2 != null) {
                ldVar2.invalidate();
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
                v18.f(this.n).k(v18.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                l(false);
                return;
            }
            if (this.a0.a == 3) {
                E(5);
            }
            this.e0 = new l26(i2, i3, j, j2, z);
            this.r2 = true;
            this.q2 = false;
            this.Z1.setShown(false);
            y6c y6cVar = this.K;
            y6cVar.animate().cancel();
            for (int i4 = 0; i4 < y6cVar.getChildCount(); i4++) {
                View childAt = y6cVar.getChildAt(i4);
                childAt.animate().cancel();
                childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(i83.h).start();
            }
            ozc ozcVar = this.O1;
            ozcVar.setOpen(false);
            ozcVar.animate().cancel();
            ViewPropertyAnimator duration = ozcVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).start();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(y6cVar, (Property<y6c, Float>) View.ALPHA, 0.0f);
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(i83Var);
            ofFloat.start();
            r();
        }
    }

    public final void I(boolean z, boolean z2) {
        boolean z3 = false;
        int i = this.s ? 8 : 0;
        d61 d61Var = this.U0;
        d61Var.setVisibility(i);
        d61Var.setEnabled(z);
        d61Var.setClickable(z);
        d61Var.animate().cancel();
        if (this.q2 && this.u2 > 0.0f) {
            z3 = true;
        }
        float f = (z ? 1.0f : 0.45f) * (z3 ? 1.0f : 0.0f);
        float f2 = z3 ? 1.0f : 0.6f;
        if (z2) {
            d61Var.animate().alpha(f).scaleX(f2).scaleY(f2).setStartDelay(0L).setDuration(220L).setInterpolator(i83.g).start();
            return;
        }
        d61Var.setAlpha(f);
        d61Var.setScaleX(f2);
        d61Var.setScaleY(f2);
    }

    public final void J(boolean z, boolean z2) {
        float f = z ? 1.0f : 0.0f;
        if (this.u2 != f) {
            this.u2 = f;
            if (this.q2) {
                y6c y6cVar = this.K;
                int childCount = y6cVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = y6cVar.getChildAt(i);
                    childAt.animate().cancel();
                    d61 d61Var = this.U0;
                    if (z2) {
                        if (z) {
                            childAt.setScaleX(0.8f);
                            childAt.setScaleY(0.8f);
                        }
                        childAt.animate().alpha(((childAt != d61Var || d61Var.isEnabled()) ? 1.0f : 0.45f) * f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(z ? (((childCount - 1) - i) * 22) + 72 : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? M2 : i83.h).start();
                    } else {
                        childAt.setAlpha(((childAt != d61Var || d61Var.isEnabled()) ? 1.0f : 0.45f) * f);
                        childAt.setScaleX(z ? 1.0f : 0.6f);
                        childAt.setScaleY(z ? 1.0f : 0.6f);
                    }
                    i++;
                }
                ozc ozcVar = this.O1;
                if (ozcVar.getVisibility() == 0) {
                    ozcVar.animate().cancel();
                    if (z2) {
                        ozcVar.animate().alpha(y6cVar.getAlpha() * f).setStartDelay(z ? 50L : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? i83.g : i83.h).start();
                    } else {
                        ozcVar.setAlpha(y6cVar.getAlpha() * f);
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
            kzc kzcVar = this.d2;
            if (kzcVar != null) {
                kzcVar.Q = false;
                kzcVar.S = null;
                kzcVar.W = null;
                kzcVar.a0 = null;
                kzcVar.b();
                kzcVar.setVisibility(8);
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
        this.y.getPaint().setAlpha(v18.d4);
        this.n0 = false;
        this.m0 = false;
        this.e0 = null;
        this.f0 = false;
        this.k0 = false;
        this.l0 = false;
        this.z0 = 0L;
        this.y.setProgress(0.0f);
        j26 j26Var = this.J;
        if (!this.r0) {
            if (this.y0 == null) {
                try {
                    this.y0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.y0;
            if (bitmap != null) {
                j26Var.setImageBitmap(bitmap);
            } else {
                j26Var.setImageResource(R.drawable.icplaceholder);
            }
            this.r0 = true;
            j26Var.animate().cancel();
            j26Var.setAlpha(1.0f);
            j26Var.invalidate();
        }
        this.c0 = new o2c(this.n, this.s);
        this.W = (p5a) d3e.b.a();
        i5a i5aVar = new i5a(getContext(), this.I);
        i5aVar.c = new File(org.telegram.messenger.a.h(), "cache");
        i5aVar.d = (k5a) d3e.g.a();
        i5aVar.e = this.W;
        i5aVar.h = d3e.e.a();
        i5aVar.f = (l5a) d3e.c.a();
        i5aVar.g = (m5a) d3e.d.a();
        i5aVar.i = d3e.f.a();
        boolean z = this.s;
        i5aVar.j = z;
        i5aVar.k = !z;
        kn4 kn4Var = this.v2;
        i5aVar.l = kn4Var;
        o2c o2cVar = this.c0;
        i5aVar.m = o2cVar;
        i5aVar.n = new c26(this);
        if (i5aVar.d == null) {
            wzb.b("Initial camera is required");
            return;
        }
        if (i5aVar.e == null) {
            wzb.b("Output resolution is required");
            return;
        }
        if (i5aVar.h <= 0) {
            wzb.b("Video bitrate is required");
            return;
        }
        if (i5aVar.f == null) {
            wzb.b("Camera resolution is required");
            return;
        }
        if (i5aVar.g == null) {
            wzb.b("Frame rate is required");
            return;
        }
        if (kn4Var == null) {
            wzb.b("Session listener is required");
            return;
        }
        if (o2cVar == null) {
            wzb.b("Output listener is required");
            return;
        }
        this.V = new r5a(i5aVar);
        MediaController.x().W(true);
        r5a r5aVar = this.V;
        r5aVar.getClass();
        r5a.C();
        a15 a15Var = r5a.m0;
        if (a15Var != null) {
            a15Var.run();
        }
        if (r5aVar.k0 == 1) {
            try {
                r5aVar.o.b("start requested");
                r5aVar.e(true);
                r5aVar.D(2);
                r5aVar.l.Y(r5aVar.c0, 0L, r5aVar.u);
            } catch (Exception e) {
                r5aVar.k(e);
            }
        }
        this.x.setRotation(0.0f);
        this.x.setTranslationZ(0.0f);
        this.x.setTranslationX(0.0f);
        this.x.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        hzc hzcVar = this.V0;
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
        this.b1 = bkf.b(0.44f, 0);
        this.c1 = bkf.c(0.44f, 0);
        this.e1 = 0.0f;
        this.d1 = 0.0f;
        this.h1 = false;
        this.g1 = false;
        if (hzcVar != null) {
            hzcVar.a(false);
            hzcVar.b(0);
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
            float[] fArr = u5a.c[i];
            float[] fArr2 = this.R1;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            Arrays.fill(this.S1, 0.0f);
            this.U1 = true;
            r5a r5aVar2 = this.V;
            float[] fArr3 = (float[]) fArr.clone();
            o3a o3aVar = r5aVar2.l;
            o3aVar.s1 = fArr3;
            g4a g4aVar = o3aVar.v;
            if (g4aVar != null) {
                g4aVar.j0 = fArr3;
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
                ((ImageView) childAt).setImageAlpha(v18.d4);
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
            m26 m26Var = this.a;
            if (m26Var != null) {
                ((jn1) m26Var).b.Hd.a(z, true);
            }
        } else {
            postDelayed(new z16(this, this.G1, b2), 260L);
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
        k26 k26Var = this.x;
        if (z && !this.o0) {
            k26Var.setTranslationX(0.0f);
            this.B0 = getMeasuredHeight() * 0.5f;
            c0();
        }
        this.o0 = z;
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        float M = (z || Math.max(getCurrentDurationMs(), this.z0) <= 300) ? 0.0f : cm.M(24.0f) - (getMeasuredWidth() * 0.5f);
        if (z) {
            f2 = 1.0f;
            f = 0.0f;
        } else {
            f = 1.0f;
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new d26(this, (byte) 4));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        y6c y6cVar = this.K;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(y6cVar, (Property<y6c, Float>) property, fArr), ObjectAnimator.ofFloat(k26Var, (Property<k26, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(k26Var, (Property<k26, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(k26Var, (Property<k26, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(k26Var, (Property<k26, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.N, (Property<ImageView, Float>) property, (this.m0 && z) ? 1.0f : 0.0f), ofFloat);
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
            t4a t4aVar = this.y;
            t4aVar.setArcFade(1.0f);
            t4aVar.setArcReveal(0.0f);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o2 = ofFloat2;
            ofFloat2.addUpdateListener(new d26(this, b2));
            this.o2.setStartDelay(140L);
            this.o2.setDuration(380L);
            this.o2.setInterpolator(i83.h);
            this.o2.start();
            setTranslationX(0.0f);
        } else {
            this.h0.addListener(new g26(this, b));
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
        y6c y6cVar = this.K;
        k26 k26Var = this.x;
        if (z && (getMeasuredWidth() == 0 || this.J0 == 0 || (!this.h2 && getMeasuredWidth() != 0 && (B(getMeasuredWidth(), getMeasuredHeight()) != this.J0 || this.T0 - cm.M(32.0f) != ((FrameLayout.LayoutParams) k26Var.getLayoutParams()).topMargin)))) {
            this.h2 = true;
            this.g2 = true;
            k26Var.setAlpha(0.0f);
            y6cVar.setAlpha(0.0f);
            this.o0 = true;
            requestLayout();
            return true;
        }
        this.g2 = false;
        if (getMeasuredWidth() == 0 || this.J0 == 0) {
            return false;
        }
        float measuredWidth = (getMeasuredWidth() - this.J0) / 2.0f;
        float M = ((FrameLayout.LayoutParams) k26Var.getLayoutParams()).topMargin + cm.M(32.0f) + this.A0;
        float f = this.J0;
        RectF rectF = this.e2;
        rectF.set(measuredWidth, M, measuredWidth + f, f + M);
        Bitmap bitmap3 = this.y0;
        ImageView imageView3 = this.N;
        View view3 = this.w;
        kzc kzcVar = this.d2;
        n26 n26Var = this.f;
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
                        bitmap = this.I.getBitmap(Math.min(this.J0, cm.M(240.0f)), Math.min(this.J0, cm.M(240.0f)));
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
                            if (n26Var.C(iArr2)) {
                                this.i2 = false;
                                int i4 = iArr2[0];
                                int i5 = iArr2[1];
                                getLocationInWindow(iArr);
                                c = 1;
                                new RectF(rectF).offset(iArr[0], iArr[1]);
                                if (n26Var.O()) {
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
                                            izc izcVar = new izc(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                            z16 z16Var = new z16(this, this.G1, b);
                                            kzcVar.Q = false;
                                            kzcVar.b();
                                            kzcVar.W = izcVar;
                                            kzcVar.a0 = z16Var;
                                            rootView = kzcVar.getRootView();
                                            if (rootView != null || rootView == kzcVar) {
                                                z4 = false;
                                                kzcVar.setVisibility(0);
                                                kzcVar.invalidate();
                                            } else {
                                                kzcVar.c0 = rootView;
                                                dd1 dd1Var = new dd1(kzcVar, rootView, (byte) 5);
                                                kzcVar.b0 = dd1Var;
                                                z4 = false;
                                                dd1Var.setBounds(0, 0, rootView.getWidth(), rootView.getHeight());
                                                rootView.getOverlay().add(kzcVar.b0);
                                                kzcVar.setVisibility(8);
                                                kzcVar.b0.invalidateSelf();
                                            }
                                            if (bitmap2 != null) {
                                                kzcVar.f0 = bitmap2;
                                                kzcVar.g0.set(rectF2);
                                                kzcVar.j0 = AnimationUtils.currentAnimationTimeMillis();
                                            }
                                            this.o0 = z4;
                                            if (view2 != null) {
                                                view2.invalidate();
                                            }
                                            k26Var.animate().cancel();
                                            k26Var.setAlpha(0.0f);
                                            y6cVar.animate().alpha(0.0f).setDuration(160L).start();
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
                                    izc izcVar2 = new izc(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                    z16 z16Var2 = new z16(this, this.G1, b2);
                                    kzcVar.Q = false;
                                    kzcVar.b();
                                    kzcVar.W = izcVar2;
                                    kzcVar.a0 = z16Var2;
                                    rootView = kzcVar.getRootView();
                                    if (rootView != null) {
                                    }
                                    z4 = false;
                                    kzcVar.setVisibility(0);
                                    kzcVar.invalidate();
                                    if (bitmap2 != null) {
                                    }
                                    this.o0 = z4;
                                    if (view2 != null) {
                                    }
                                    k26Var.animate().cancel();
                                    k26Var.setAlpha(0.0f);
                                    y6cVar.animate().alpha(0.0f).setDuration(160L).start();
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
        if (!n26Var.T(iArr)) {
            return z2;
        }
        int i6 = iArr[z2];
        int i7 = iArr[c];
        getLocationInWindow(iArr);
        float M3 = cm.M(12.0f) + (i6 - iArr[z2]);
        float M4 = cm.M(97.0f) + (i7 - iArr[c]);
        float M5 = cm.M(20.0f);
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
        k26Var.animate().cancel();
        k26Var.setScaleX(1.0f);
        k26Var.setScaleY(1.0f);
        k26Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        c0();
        k26Var.setAlpha(0.0f);
        int i8 = this.G1;
        float f14 = (z && this.r0) ? 0.15686275f : 0.0f;
        rh rhVar = new rh((Object) this, i8, (byte) 9);
        RectF rectF4 = kzcVar.r;
        RectF rectF5 = kzcVar.s;
        if (z || !kzcVar.Q || !kzcVar.P || kzcVar.O == null) {
            kzcVar.x = false;
            kzcVar.w = z ? 0.5f : 0.32f;
            kzcVar.K = z ? 0.0f : 1.0f;
            kzcVar.L = z ? 1.0f : 0.0f;
            kzcVar.M = 0.0f;
            kzcVar.N = 0.0f;
            kzcVar.P = z;
            kzcVar.S = rhVar;
            kzcVar.T = f14;
            rectF4.set(rectF);
            rectF5.set(rectF3);
            int width3 = (int) rectF4.width();
            Paint paint2 = kzcVar.h;
            int max2 = Math.max(64, Math.min(width3, 720));
            Bitmap bitmap4 = kzcVar.O;
            if (bitmap4 == null || bitmap4.getWidth() != max2) {
                Bitmap bitmap5 = kzcVar.O;
                if (bitmap5 != null) {
                    bitmap5.recycle();
                }
                kzcVar.O = Bitmap.createBitmap(max2, max2, Bitmap.Config.ARGB_8888);
            }
            kzcVar.O.eraseColor(0);
            Canvas canvas2 = new Canvas(kzcVar.O);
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
                matrix.postTranslate(y40.c(bitmap3.getWidth(), max3, f15, 2.0f), y40.c(bitmap3.getHeight(), max3, f15, 2.0f));
                bitmapShader.setLocalMatrix(matrix);
                paint3.setShader(bitmapShader);
            }
            Path path2 = new Path();
            float[] fArr = kzcVar.b;
            if (fArr != null) {
                u5a.c(path2, fArr, f17, f17, f17);
            } else {
                path2.addCircle(f17, f17, f17, Path.Direction.CW);
            }
            canvas2.drawPath(path2, paint3);
            if (kzcVar.T > 0.0f) {
                paint2.setColor(-16777216);
                paint2.setAlpha((int) (kzcVar.T * 255.0f));
                canvas2.drawPath(path2, paint2);
            }
            Bitmap bitmap6 = kzcVar.O;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            kzcVar.f.setShader(new BitmapShader(bitmap6, tileMode2, tileMode2));
            kzcVar.R = SystemClock.uptimeMillis();
            i = 1;
            kzcVar.Q = true;
            c2 = 0;
            kzcVar.setVisibility(0);
            kzcVar.invalidate();
        } else {
            kzcVar.P = false;
            kzcVar.S = rhVar;
            kzcVar.x = true;
            kzcVar.y = kzcVar.K;
            kzcVar.H = kzcVar.L;
            kzcVar.I = kzcVar.M;
            kzcVar.J = Math.max(kzcVar.N, 0.0f);
            kzcVar.w = ((kzc.a(kzcVar.K) * 0.55f) + 0.45f) * 0.32f;
            rectF5.set(rectF3);
            kzcVar.R = SystemClock.uptimeMillis() - 8;
            kzcVar.invalidate();
            i = 1;
            c2 = 0;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.h0 = animatorSet;
        float[] fArr2 = new float[i];
        fArr2[c2] = z ? 1.0f : 0.0f;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(y6cVar, (Property<y6c, Float>) property, fArr2);
        float[] fArr3 = new float[i];
        fArr3[c2] = (this.m0 && z) ? 1.0f : 0.0f;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, fArr3);
        Animator[] animatorArr = new Animator[2];
        animatorArr[c2] = ofFloat;
        animatorArr[i] = ofFloat2;
        animatorSet.playTogether(animatorArr);
        this.h0.setStartDelay(z ? 120L : 0L);
        this.h0.setDuration(z ? 260L : 180L);
        this.h0.setInterpolator(i83.h);
        this.h0.start();
        if (!z) {
            return true;
        }
        setTranslationX(0.0f);
        for (int i9 = 0; i9 < y6cVar.getChildCount(); i9++) {
            View childAt = y6cVar.getChildAt(i9);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay((((y6cVar.getChildCount() - 1) - i9) * 50) + 120).setDuration(360L).setInterpolator(i83.k).start();
        }
        ValueAnimator valueAnimator = this.p2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.s2 = 1.0f;
        t4a t4aVar = this.y;
        t4aVar.setArcFade(1.0f);
        t4aVar.setArcReveal(0.0f);
        ValueAnimator valueAnimator2 = this.o2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat3;
        ofFloat3.addUpdateListener(new d26(this, (byte) 5));
        this.o2.setStartDelay(420L);
        this.o2.setDuration(380L);
        this.o2.setInterpolator(i83.h);
        this.o2.start();
        return true;
    }

    public final void P() {
        if (this.H0) {
            this.H0 = false;
            v18.e().k(v18.m1, 512);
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
        r5a r5aVar = this.V;
        if (r5aVar != null) {
            j5a j5aVar = this.b0;
            k5a k5aVar = null;
            k5a k5aVar2 = j5aVar != null ? j5aVar.b : null;
            if (!z && k5aVar2 != null && k5aVar2 == (k5aVar = k5a.a)) {
                k5aVar = k5a.b;
            }
            r5a.C();
            if (r5aVar.B != k5aVar) {
                r5aVar.B = k5aVar;
                if (r5aVar.v != null) {
                    r5aVar.G();
                    r5aVar.t();
                    if (r5aVar.z && r5aVar.k0 == 3 && !r5aVar.D) {
                        if (r5aVar.l0 == 1) {
                            r5aVar.z = false;
                        }
                        r5aVar.a();
                        r5aVar.u();
                    }
                }
            }
        }
        this.r1 = this.f1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.q1 = currentAnimationTimeMillis;
        r5a r5aVar2 = this.V;
        if (r5aVar2 != null) {
            float f = this.r1;
            float f2 = this.X0 ? 1.0f : 0.0f;
            g4a g4aVar = r5aVar2.l.v;
            if (g4aVar != null) {
                g4aVar.M1 = f;
                g4aVar.N1 = f2;
                g4aVar.L1 = currentAnimationTimeMillis;
                Handler handler = g4aVar.E;
                if (handler != null && !g4aVar.C1) {
                    g4aVar.C1 = true;
                    handler.post(g4aVar.J1);
                }
            }
        }
        Q();
    }

    public final void S() {
        ld ldVar = this.H;
        if (ldVar != null) {
            r5a r5aVar = this.V;
            int i = ((r5aVar == null || !r5aVar.p()) ? 0 : 1) | (u() ? 2 : 0);
            if (i != this.L2) {
                this.L2 = i;
                ldVar.invalidate();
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
        q5a q5aVar = this.a0;
        if (q5aVar == null) {
            return false;
        }
        int i = q5aVar.a;
        if (i == 5) {
            return true;
        }
        if (this.O0) {
            return i == 6 || i == 2;
        }
        return false;
    }

    public final void V() {
        q5a q5aVar;
        r5a r5aVar = this.V;
        if (r5aVar == null || (q5aVar = this.a0) == null || this.b0 == null) {
            return;
        }
        boolean z = !q5aVar.g;
        r5a.C();
        if (r5aVar.k0 != 3 || r5aVar.D || r5aVar.l0 == 1) {
            return;
        }
        r5aVar.z = z;
        r5aVar.a();
        r5aVar.u();
        Z();
    }

    public final void W() {
        q5a q5aVar;
        int min;
        Bitmap bitmap;
        r5a r5aVar;
        ot1 ot1Var;
        r5a r5aVar2 = this.V;
        if (r5aVar2 == null || (q5aVar = this.a0) == null) {
            return;
        }
        int i = q5aVar.a;
        if (i == 3) {
            C();
            return;
        }
        if (this.O0 && (i == 2 || i == 6)) {
            r5a.C();
            int i2 = r5aVar2.k0;
            if (i2 == 2 || i2 == 6) {
                r5aVar2.o.b("pause requested while starting: state=".concat(le9.B(r5aVar2.k0)));
                r5aVar2.I = true;
                E(2);
                return;
            }
            return;
        }
        if (i == 5) {
            if (this.I.isAvailable()) {
                try {
                    min = Math.min(this.I.getWidth(), cm.M(240.0f));
                } catch (Throwable unused) {
                }
                if (min > 0) {
                    bitmap = this.I.getBitmap(min, min);
                    r5aVar = this.V;
                    r5aVar.getClass();
                    r5a.C();
                    if (r5aVar.k0 == 5 || r5aVar.T - r5aVar.S >= r5aVar.t) {
                    }
                    r5aVar.Y++;
                    r5aVar.I = false;
                    r5aVar.o.b("resume requested: trim=" + r5aVar.S + ".." + r5aVar.T + ", sourceDurationMs=" + r5aVar.N);
                    r5aVar.z();
                    r5aVar.D(6);
                    r5aVar.j.execute(new bn7((Object) r5aVar, r5aVar.r(), (Object) r5aVar.c0, (Object) r5aVar.b0, (Object) r5aVar.d0, (byte) 18));
                    if (bitmap != null) {
                        this.J.animate().cancel();
                        this.J.setImageBitmap(bitmap);
                        this.J.setAlpha(1.0f);
                        this.P0 = true;
                    }
                    this.d0 = null;
                    this.l0 = false;
                    this.O0 = true;
                    v18.f(this.n).k(v18.r2, new Object[0]);
                    a(true);
                    long j = this.a0.b;
                    p26 p26Var = this.c;
                    if (p26Var == null || (ot1Var = ((zw1) ((uu6) p26Var).a).d0) == null || !ot1Var.b2) {
                        return;
                    }
                    ot1Var.a2 = j;
                    m12 m12Var = ot1Var.c1;
                    if (m12Var != null && m12Var.r) {
                        m12Var.h = j;
                        m12Var.invalidate();
                    }
                    i12 i12Var = ot1Var.d2;
                    if (i12Var != null && i12Var.f) {
                        if (!i12Var.e) {
                            long j2 = i12Var.h;
                            if (j2 >= 0) {
                                if (!i12Var.c) {
                                    i12Var.a = i12.a(Math.max(0L, j - j2));
                                }
                                i12Var.invalidate();
                            }
                        }
                        i12Var.h = j;
                        i12Var.a = 1.0f;
                        i12Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = ot1Var.c2;
                    if (slideTextView == null || !slideTextView.K || slideTextView.n == 1.0f) {
                        return;
                    }
                    slideTextView.invalidate();
                    return;
                }
            }
            bitmap = null;
            r5aVar = this.V;
            r5aVar.getClass();
            r5a.C();
            if (r5aVar.k0 == 5) {
            }
        }
    }

    public final void X() {
        j5a j5aVar;
        q5a q5aVar = this.a0;
        boolean z = false;
        boolean z2 = (q5aVar == null || !q5aVar.a() || this.s0) ? false : true;
        this.L.setEnabled(z2);
        if (z2 && (j5aVar = this.b0) != null && j5aVar.c != 1) {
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
        r5a r5aVar;
        boolean z;
        if (this.U0 == null || (r5aVar = this.V) == null) {
            return;
        }
        if (!this.s) {
            o3a o3aVar = r5aVar.l;
            if (o3aVar.n0 && !o3aVar.m0 && o3aVar.r1 > o3aVar.e) {
                z = true;
                if (z == this.U0.isEnabled()) {
                    if (!z) {
                        this.W0 = false;
                        hzc hzcVar = this.V0;
                        if (hzcVar != null) {
                            hzcVar.a(false);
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
        q5a q5aVar = this.a0;
        boolean z = q5aVar != null && q5aVar.g;
        boolean z2 = this.w2 > 0.5f;
        fs4 fs4Var = this.M;
        if (z2 != z) {
            if (this.y2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.y2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.y2.setColor(-419441142);
                fs4Var.setForeground(new sc(this));
            }
            ValueAnimator valueAnimator = this.x2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w2, z ? 1.0f : 0.0f);
            this.x2 = ofFloat;
            ofFloat.addUpdateListener(new d26(this, (byte) 2));
            this.x2.setDuration(220L);
            this.x2.setInterpolator(i83.h);
            this.x2.start();
        }
        lzc lzcVar = this.U;
        lzcVar.a(!z, true);
        if (fs4Var.getDrawable() != lzcVar) {
            fs4Var.setImageDrawable(lzcVar);
        }
    }

    public final void a0() {
        ot1 ot1Var;
        q5a q5aVar = this.a0;
        if (q5aVar != null) {
            long j = q5aVar.d;
            if (q5aVar.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + q5aVar.b) - q5aVar.c);
                this.z0 = min;
                this.y.setProgress(min / j);
                if (this.u2 < 1.0f && this.f.z()) {
                    J(true, true);
                }
                p26 p26Var = this.c;
                if (p26Var == null || (ot1Var = ((zw1) ((uu6) p26Var).a).d0) == null || !ot1Var.b2) {
                    return;
                }
                ot1Var.a2 = min;
                m12 m12Var = ot1Var.c1;
                if (m12Var != null && m12Var.r) {
                    m12Var.h = min;
                    m12Var.invalidate();
                }
                i12 i12Var = ot1Var.d2;
                if (i12Var != null && i12Var.f) {
                    if (!i12Var.e) {
                        long j2 = i12Var.h;
                        if (j2 >= 0) {
                            if (!i12Var.c) {
                                i12Var.a = i12.a(Math.max(0L, min - j2));
                            }
                            i12Var.invalidate();
                        }
                    }
                    i12Var.h = min;
                    i12Var.a = 1.0f;
                    i12Var.invalidate();
                }
                ChatActivityEnterView.SlideTextView slideTextView = ot1Var.c2;
                if (slideTextView == null || !slideTextView.K || slideTextView.n == 1.0f) {
                    return;
                }
                slideTextView.invalidate();
            }
        }
    }

    public final void b0(int i) {
        y6c y6cVar;
        r5a r5aVar;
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
        ofFloat.addUpdateListener(new d26(this, (byte) 6));
        this.p2.setDuration(z ? 320L : 240L);
        this.p2.setInterpolator(i83.h);
        this.p2.start();
        n26 n26Var = this.f;
        if (!z && (bitmap = this.y0) != null && !bitmap.isRecycled()) {
            try {
                n26Var.u(Bitmap.createScaledBitmap(this.y0, cm.M(64.0f), cm.M(64.0f), true));
            } catch (Throwable unused) {
            }
        }
        if (!z && (r5aVar = this.V) != null) {
            ArrayList m = r5aVar.m(Math.max(1L, getCurrentDurationMs()));
            if (!m.isEmpty()) {
                n26Var.Z(m);
            }
        }
        float f2 = z ? this.u2 : 0.0f;
        int i2 = 0;
        while (true) {
            y6cVar = this.K;
            long j = 200;
            if (i2 >= y6cVar.getChildCount()) {
                break;
            }
            View childAt = y6cVar.getChildAt(i2);
            childAt.animate().cancel();
            childAt.setTranslationX(f);
            childAt.setTranslationY(f);
            if (childAt instanceof ImageView) {
                ((ImageView) childAt).setImageAlpha(v18.d4);
            }
            ViewPropertyAnimator animate = childAt.animate();
            d61 d61Var = this.U0;
            ViewPropertyAnimator startDelay = animate.alpha(((childAt != d61Var || d61Var.isEnabled()) ? 1.0f : 0.45f) * f2).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L);
            if (z) {
                j = 320;
            }
            startDelay.setDuration(j).setInterpolator(i83.h).start();
            i2++;
            f = 0.0f;
        }
        ozc ozcVar = this.O1;
        if (ozcVar.getVisibility() == 0) {
            ozcVar.setOpen(false);
            ozcVar.animate().cancel();
            ozcVar.animate().alpha(z ? y6cVar.getAlpha() * this.u2 : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L).setDuration(z ? 320L : 200L).setInterpolator(i83.h).start();
        }
    }

    public final void c0() {
        this.x.setTranslationY(this.B0 + this.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            ozc ozcVar = this.O1;
            if (ozcVar.h) {
                Rect rect = this.S0;
                ozcVar.getHitRect(rect);
                if (!rect.contains((int) (motionEvent.getX() - (ozcVar.getParent() == this ? 0 : ((View) ozcVar.getParent()).getLeft())), (int) (motionEvent.getY() - (ozcVar.getParent() == this ? 0 : ((View) ozcVar.getParent()).getTop())))) {
                    ozcVar.setOpen(false);
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    y6c y6cVar = this.K;
                    if (y6cVar != null && y6cVar.getVisibility() == 0 && y6cVar.getAlpha() > 0.01f) {
                        float left = (x - y6cVar.getLeft()) - y6cVar.getTranslationX();
                        float top = (y - y6cVar.getTop()) - y6cVar.getTranslationY();
                        for (int i = 0; i < y6cVar.getChildCount(); i++) {
                            View childAt = y6cVar.getChildAt(i);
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

    @Override // r26
    public View getButtonsLayout() {
        return this.K;
    }

    @Override // r26
    public o26 getCameraContainer() {
        return this.x;
    }

    @Override // r26
    public RectF getCameraRect() {
        i26 i26Var = this.I;
        int[] iArr = this.O;
        i26Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], i26Var.getWidth() + r2, i26Var.getHeight() + iArr[1]);
    }

    @Override // r26
    public View getMuteImageView() {
        return this.N;
    }

    @Override // r26
    public Paint getPaint() {
        return this.y.getPaint();
    }

    @Override // r26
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
        ofFloat.addUpdateListener(new d26(this, (byte) 1));
        this.H2.setDuration(f > 0.0f ? 380L : 300L);
        this.H2.setInterpolator(f > 0.0f ? i83.k : i83.h);
        this.H2.start();
    }

    public final void j() {
        q5a q5aVar;
        byc bycVar;
        if (this.V == null || (q5aVar = this.a0) == null || (bycVar = this.d0) == null) {
            return;
        }
        long j = q5aVar.b;
        long max = Math.max(0L, bycVar.a);
        long j2 = this.d0.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        r5a r5aVar = this.V;
        r5aVar.getClass();
        r5a.C();
        if (r5aVar.k0 == 5) {
            long max2 = Math.max(0L, Math.min(r5aVar.N, max));
            long max3 = Math.max(max2, Math.min(r5aVar.N, j));
            if (max3 - max2 >= Math.min(800L, r5aVar.N)) {
                r5aVar.S = max2;
                r5aVar.T = max3;
                vc4 vc4Var = r5aVar.e0;
                if (vc4Var != null) {
                    vc4Var.l1(max2);
                }
                r5aVar.d.getClass();
                r5aVar.u();
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        i26 i26Var = this.I;
        if (i26Var.getWidth() > 0 && i26Var.getHeight() > 0) {
            Matrix matrix = this.P;
            i26Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.Q;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / i26Var.getWidth();
                float height = bitmap.getHeight() / i26Var.getHeight();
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
        r5a r5aVar = this.V;
        if (r5aVar == null || !r5aVar.b()) {
            return;
        }
        this.F1 = true;
        this.i2 = y;
        boolean z2 = z && !y;
        this.j2 = z2;
        this.k2 = z2 ? Math.min(0.0f, this.f.g()) : Float.NaN;
        this.e0 = null;
        E(z ? 0 : 6);
        o2c o2cVar = this.c0;
        if (o2cVar != null) {
            o2cVar.d(true);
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
        q5a q5aVar;
        if (this.V == null || (q5aVar = this.a0) == null || q5aVar.a != 5) {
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
            r5a r5aVar = this.V;
            long j = (long) (f * this.a0.b);
            r5aVar.getClass();
            r5a.C();
            if (r5aVar.k0 != 5 || r5aVar.e0 == null) {
                return;
            }
            long j2 = r5aVar.S;
            r5aVar.e0.l1(Math.max(j2, Math.min(Math.max(j2, r5aVar.T - 1), j)));
            r5aVar.d.getClass();
        }
    }

    public final byc o(File file, long j, n2c n2cVar) {
        m5a m5aVar;
        byc bycVar = new byc();
        bycVar.a = -1L;
        bycVar.b = -1L;
        bycVar.r = j;
        bycVar.q = Math.max(1L, n2cVar == null ? file.length() : n2cVar.a);
        bycVar.s = true;
        r5a r5aVar = this.V;
        bycVar.n = (r5aVar == null || (m5aVar = r5aVar.x) == null) ? (byte) 30 : m5aVar.a;
        p5a p5aVar = this.W;
        short s = p5aVar == null ? (short) 480 : p5aVar.a;
        bycVar.h = s;
        bycVar.k = s;
        bycVar.i = s;
        bycVar.l = s;
        bycVar.o = file.getAbsolutePath();
        if (n2cVar != null) {
            bycVar.x = n2cVar.b;
            bycVar.y = n2cVar.c;
            bycVar.z = n2cVar.d;
            bycVar.A = n2cVar.e;
        }
        return bycVar;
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
            post(new b26(this, (byte) 0));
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
        int M = cm.M(32.0f);
        k26 k26Var = this.x;
        ((FrameLayout.LayoutParams) k26Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.N;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((B / 2) + i3) - cm.M(24.0f);
        if (this.J0 != B) {
            this.J0 = B;
            int i5 = B + (M << 1);
            k26Var.getLayoutParams().width = i5;
            k26Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        q5a q5aVar;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Q0 = (this.V == null || (q5aVar = this.a0) == null || !q5aVar.a() || this.W0 || motionEvent.getPointerCount() != 1) ? false : true;
        }
        if (this.Q0) {
            int pointerCount = motionEvent.getPointerCount();
            uzc uzcVar = this.Z1;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                uzcVar.d(obtain);
                obtain.recycle();
                this.Q0 = false;
                return true;
            }
            if (actionMasked != 1 || (uzcVar.K && uzcVar.L)) {
                uzcVar.d(motionEvent);
            } else {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                uzcVar.d(obtain2);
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
        r5a r5aVar;
        q5a q5aVar;
        super.onWindowVisibilityChanged(i);
        if (i == 0 || (r5aVar = this.V) == null || (q5aVar = this.a0) == null) {
            return;
        }
        if (q5aVar.a == 3) {
            C();
        } else if (q5aVar.e) {
            r5aVar.v();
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
        u5a.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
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
            r5a r5aVar = this.V;
            if (r5aVar != null) {
                r5aVar.y();
                this.V = null;
            }
        } else {
            this.g0 = true;
            this.V.y();
        }
        o2c o2cVar = this.c0;
        if (o2cVar != null && !this.g0) {
            o2cVar.d(!this.n0);
            this.c0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        P();
    }

    public final void r() {
        q5a q5aVar;
        if (this.e0 == null || this.f0 || this.V == null || (q5aVar = this.a0) == null) {
            return;
        }
        int i = q5aVar.a;
        if (i == 5) {
            j();
        } else if (i != 3) {
            return;
        }
        r5a r5aVar = this.V;
        boolean z = this.m0;
        boolean z2 = !z;
        r5aVar.getClass();
        r5a.C();
        int i2 = r5aVar.k0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            r5aVar.o.b("finish requested: state=" + le9.B(r5aVar.k0) + ", includeAudio=" + z2 + ", durationMs=" + r5aVar.n() + ", trim=" + r5aVar.S + ".." + r5aVar.T);
            r5aVar.G = z2;
            if (r5aVar.k0 == 3) {
                r5aVar.N = r5aVar.n();
                r5aVar.F = true;
                r5aVar.g();
                r5aVar.i.removeCallbacks(r5aVar.f0);
                r5aVar.D(7);
                boolean Z = r5aVar.l.Z();
                r5aVar.J = Z;
                if (!Z) {
                    r5aVar.k(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                r5aVar.A();
                r5aVar.D(7);
                r5aVar.j.execute(new d5a(r5aVar, r5aVar.c0, r5aVar.r() || z, r5aVar.d0, z2, r5aVar.r() ? 1 : 2, r5aVar.b0));
            }
            z3 = true;
        }
        this.f0 = z3;
    }

    public final void s() {
        if (this.G0) {
            uzc uzcVar = this.Z1;
            szc szcVar = uzcVar.M;
            if (uzcVar.x) {
                uzcVar.x = false;
                uzcVar.removeCallbacks(szcVar);
                uzcVar.postDelayed(szcVar, 2000L);
                uzcVar.invalidate();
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
            this.i0.addUpdateListener(new d26(this, (byte) 3));
            this.i0.start();
        }
    }

    @Override // r26
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // r26
    public void setIsMessageTransition(boolean z) {
        this.x.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        y6c y6cVar = this.K;
        y6cVar.setAlpha(0.0f);
        ChatActivityEnterView.l9 = new WeakReference(y6cVar);
        k26 k26Var = this.x;
        k26Var.setAlpha(0.0f);
        k26Var.setScaleX(0.1f);
        k26Var.setScaleY(0.1f);
        k26Var.setTranslationX(0.0f);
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
            pj4.g(e, true);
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
        ofFloat.addUpdateListener(new vm(this, alpha, f, f3, f2, (byte) 3));
        this.K2.setDuration(250L);
        this.K2.setInterpolator(i83.h);
        this.K2.start();
    }

    public final boolean u() {
        r5a r5aVar;
        g4a g4aVar;
        if (this.Z0 <= 0.001f && this.f1 <= 0.001f) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        return (uptimeMillis >= this.N1 || !((r5aVar = this.V) == null || (g4aVar = r5aVar.l.v) == null || !g4aVar.I1)) && !this.L1 && uptimeMillis >= this.M1;
    }

    public final void v() {
        setDisplayRate(false);
        q();
        k26 k26Var = this.x;
        k26Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        c0();
        k26Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (this.r0) {
            this.r0 = false;
            j26 j26Var = this.J;
            j26Var.invalidate();
            j26Var.animate().cancel();
            j26Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(i83.j).start();
        }
    }

    public final void x(boolean z) {
        if (this.P0) {
            this.P0 = false;
            j26 j26Var = this.J;
            j26Var.animate().cancel();
            if (z) {
                j26Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(i83.j).start();
            } else {
                j26Var.setAlpha(0.0f);
            }
        }
    }

    public final boolean y() {
        q5a q5aVar = this.a0;
        if (q5aVar == null) {
            return false;
        }
        int i = q5aVar.a;
        return i == 4 || i == 5 || i == 6;
    }

    public final boolean z() {
        r5a r5aVar;
        if (this.e0 == null || !this.f0 || (r5aVar = this.V) == null) {
            return false;
        }
        r5a.C();
        int i = r5aVar.k0;
        new q5a(i, r5aVar.N, r5aVar.O, r5aVar.t, r5aVar.E, r5aVar.D, r5aVar.z);
        return i == 7;
    }
}
