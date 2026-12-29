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
import android.os.Build;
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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s extends dy5 {
    public static final OvershootInterpolator T2 = new OvershootInterpolator(1.1f);
    public long A0;
    public float A1;
    public final int[] A2;
    public float B0;
    public float B1;
    public float B2;
    public float C0;
    public float C1;
    public final nk4 C2;
    public float D0;
    public float D1;
    public float D2;
    public float E0;
    public final RectF E1;
    public ValueAnimator E2;
    public int F0;
    public final RectF F1;
    public GradientDrawable F2;
    public int G0;
    public final Matrix G1;
    public rx5 G2;
    public final ly9 H;
    public boolean H0;
    public final Paint H1;
    public boolean H2;
    public final tx5 I;
    public boolean I0;
    public boolean I1;
    public float I2;
    public final sx5 J;
    public float J0;
    public boolean J1;
    public float J2;
    public final ux5 K;
    public int K0;
    public int K1;
    public float K2;
    public final mme L;
    public long L0;
    private final Path L1;
    public float L2;
    public final hp4 M;
    public boolean M0;
    public float M1;
    public int M2;
    public final hp4 N;
    public boolean N0;
    public float N1;
    public final Paint N2;
    public final ImageView O;
    public final lx5 O0;
    public float O1;
    public ValueAnimator O2;
    public final int[] P;
    public boolean P0;
    public boolean P1;
    public final View P2;
    public final Matrix Q;
    public boolean Q0;
    public long Q1;
    public in0 Q2;
    public final float[] R;
    public boolean R0;
    public long R1;
    public ValueAnimator R2;
    public final Paint S;
    public boolean S0;
    public final lff S1;
    public int S2;
    public final int[] T;
    public boolean T0;
    public float T1;
    public final iff U;
    public boolean U0;
    public int U1;
    public final iff V;
    public boolean V0;
    public final float[] V1;
    public iz9 W;
    public final Rect W0;
    public final float[] W1;
    public int X0;
    public boolean X1;
    public final v51 Y0;
    public boolean Y1;
    public final eff Z0;
    public volatile float[] Z1;
    public gz9 a0;
    public boolean a1;
    private final Path a2;
    public hz9 b0;
    public boolean b1;
    public long b2;
    public bz9 c0;
    public byte c1;
    public final px5 c2;
    public cie d0;
    public float d1;
    public final rff d2;
    public ydf e0;
    public float e1;
    public float e2;
    public final zx5 f;
    public wx5 f0;
    public float f1;
    public ValueAnimator f2;
    public boolean g0;
    public float g1;
    public final int[] g2;
    public final ule h;
    public boolean h0;
    public float h1;
    public final hff h2;
    public AnimatorSet i0;
    public float i1;
    public final RectF i2;
    public ValueAnimator j0;
    public float j1;
    public final RectF j2;
    public ValueAnimator k0;
    public boolean k1;
    public boolean k2;
    public boolean l0;
    public boolean l1;
    public boolean l2;
    public boolean m0;
    public float m1;
    public boolean m2;
    public final int n;
    public boolean n0;
    public float n1;
    public boolean n2;
    public boolean o0;
    public float o1;
    public float o2;
    public boolean p0;
    public float p1;
    public Bitmap p2;
    public int q0;
    public long q1;
    public long q2;
    public final int r;
    public int r0;
    public VelocityTracker r1;
    public float r2;
    public final boolean s;
    public boolean s0;
    public boolean s1;
    public xx5 s2;
    public boolean t0;
    public final px5 t1;
    public float t2;
    public boolean u0;
    public long u1;
    public int u2;
    public boolean v0;
    public float v1;
    public ValueAnimator v2;
    public boolean w;
    public boolean w0;
    public Bitmap w1;
    public ValueAnimator w2;
    public final View x;
    public long x0;
    public long x1;
    public boolean x2;
    public final vx5 y;
    public int y0;
    public float y1;
    public boolean y2;
    public Bitmap z0;
    public float z1;
    public float z2;

    public s(Context context, zx5 zx5Var, ule uleVar, boolean z) {
        super(context);
        int i = t9f.w0;
        this.n = i;
        this.P = new int[2];
        this.Q = new Matrix();
        byte b = 9;
        this.R = new float[9];
        this.S = new Paint(3);
        this.T = new int[2];
        this.F0 = -1;
        this.G0 = -1;
        this.J0 = Float.NaN;
        final byte b2 = 1;
        this.O0 = new lx5(this, b2);
        this.W0 = new Rect();
        this.f1 = 0.71f;
        this.g1 = 0.29f;
        this.t1 = new px5(this, b2);
        this.E1 = new RectF();
        this.F1 = new RectF();
        this.G1 = new Matrix();
        this.H1 = new Paint(3);
        this.L1 = new Path();
        this.V1 = new float[512];
        this.W1 = new float[512];
        this.a2 = new Path();
        final byte b3 = 0;
        this.c2 = new px5(this, b3);
        this.e2 = 1.0f;
        this.g2 = new int[2];
        this.i2 = new RectF();
        this.j2 = new RectF();
        this.o2 = Float.NaN;
        this.r2 = Float.NaN;
        this.x2 = true;
        this.z2 = 1.0f;
        this.A2 = new int[2];
        this.B2 = 1.0f;
        this.C2 = new nk4(this);
        this.I2 = mk7.g1().getFloat("vm_flash_level", 1.0f);
        this.M2 = -1;
        this.N2 = new Paint(1);
        this.S2 = -1;
        this.f = zx5Var;
        this.h = uleVar;
        this.r = zx5Var.getClassGuid();
        boolean C = zx5Var.C();
        this.s = C;
        this.w = C || !mk7.w1(i).r4.N0.f;
        this.x = zx5Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.P2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.s9 = 0.0f;
        addView(view, euh.e(-1, -1, ex7.D1));
        vx5 vx5Var = new vx5(this, context);
        this.y = vx5Var;
        ly9 ly9Var = new ly9(context);
        this.H = ly9Var;
        tx5 tx5Var = new tx5(b3, context, this);
        this.I = tx5Var;
        sx5 sx5Var = new sx5(b3, context, this);
        sx5Var.setOpaque(false);
        sx5Var.setClickable(true);
        sx5Var.setCameraDistance(nm.M(8000.0f));
        this.J = sx5Var;
        tx5Var.addView(sx5Var, euh.e(-1, -1, ex7.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        ux5 ux5Var = new ux5(this, context, paint, b3);
        this.K = ux5Var;
        ux5Var.setOutlineProvider(new cn0(this, (byte) 6));
        ux5Var.setClipToOutline(true);
        tx5Var.addView(ux5Var, euh.e(-1, -1, ex7.D1));
        rff rffVar = new rff(context);
        this.d2 = rffVar;
        rffVar.setListener(new mx5(this));
        tx5Var.addView(rffVar, euh.e(-1, -1, ex7.D1));
        ly9Var.addView(tx5Var, euh.d(-1, -1.0f, ex7.D1, 32.0f, 32.0f, 32.0f, 32.0f));
        ly9Var.setArcInset(nm.M(32.0f));
        ly9Var.setDayTheme(uleVar == null || !uleVar.a());
        vx5Var.addView(ly9Var, euh.e(-1, -1, ex7.D1));
        int i2 = nm.v;
        addView(vx5Var, new FrameLayout.LayoutParams(i2, i2, 49));
        hff hffVar = new hff(context);
        this.h2 = hffVar;
        hffVar.a = new jx3(this, zx5Var, (byte) 12);
        addView(hffVar, euh.e(-1, -1, ex7.D1));
        mme mmeVar = new mme(b, context, this);
        this.L = mmeVar;
        mmeVar.setOrientation(0);
        mmeVar.setClipChildren(false);
        mmeVar.setClipToPadding(false);
        addView(mmeVar, euh.e(-2, 50, 51));
        hp4 hp4Var = new hp4(context);
        this.M = hp4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        hp4Var.setScaleType(scaleType);
        hp4Var.setContentDescription(fj6.M0(2131754747, null));
        hp4Var.setOnClickListener(new View.OnClickListener(this) { // from class: jx5
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                hz9 hz9Var;
                int i3;
                hz9 hz9Var2;
                byte b4 = b2;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.W != null && (hz9Var = sVar.b0) != null && hz9Var.a()) {
                            boolean z3 = sVar.a1;
                            sVar.a1 = !z3;
                            if (z3 && !sVar.b1 && sVar.d1 > 0.95f && sVar.j1 < 0.001f) {
                                sx5 sx5Var2 = sVar.J;
                                int width = sx5Var2.getWidth();
                                int height = sx5Var2.getHeight();
                                if (width > 0 && height > 0 && sx5Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = sx5Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.g1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.g1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 < 4 || (i3 = min2 - max2) < 4) {
                                                bitmap.recycle();
                                            } else {
                                                Bitmap bitmap2 = sVar.w1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.w1 = Bitmap.createBitmap(bitmap, max, max2, i6, i3);
                                                bitmap.recycle();
                                                sVar.E1.set(0.0f, 0.0f, sVar.w1.getWidth(), sVar.w1.getHeight());
                                                sVar.y1 = ((max + min) / 2.0f) / f;
                                                sVar.z1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.A1 = (i6 / 2.0f) / f;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                sVar.D1 = sVar.O1;
                                                Paint paint2 = sVar.H1;
                                                Bitmap bitmap3 = sVar.w1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.x1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.e1 = 0.0f;
                                                sVar.d1 = 0.0f;
                                                sVar.I();
                                                tx5 tx5Var2 = sVar.I;
                                                if (tx5Var2 != null) {
                                                    tx5Var2.invalidate();
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.w1 = null;
                                    }
                                }
                            }
                            if (!sVar.a1 && sVar.b1) {
                                sVar.U();
                            }
                            sVar.W();
                            eff effVar = sVar.Z0;
                            if (effVar != null) {
                                effVar.a(sVar.a1);
                            }
                            try {
                                sVar.Y0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            break;
                        }
                        break;
                    case 1:
                        if (sVar.W != null && (hz9Var2 = sVar.b0) != null && sVar.c0 != null && hz9Var2.a() && !sVar.t0) {
                            cz9 cz9Var = sVar.c0.a;
                            cz9 cz9Var2 = cz9.a;
                            if (cz9Var == cz9Var2) {
                                cz9Var2 = cz9.b;
                            }
                            if (sVar.a1 && sVar.d1 > 0.95f) {
                                sVar.U();
                                iff iffVar = sVar.U;
                                iffVar.o = iffVar.n;
                                iffVar.p += 180.0f;
                                iffVar.q = SystemClock.uptimeMillis();
                                iffVar.invalidateSelf();
                                break;
                            } else {
                                yx9 yx9Var = sVar.W.l.v;
                                if (yx9Var != null) {
                                    yx9Var.O0 = true;
                                    yx9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                iz9 iz9Var = sVar.W;
                                iz9Var.getClass();
                                iz9.E();
                                if (!iz9Var.r()) {
                                    if (iz9Var.u != cz9Var2) {
                                        iz9Var.o.b("camera facing requested: " + iz9Var.u + " -> " + cz9Var2 + ", state=" + y69.B(iz9Var.l0));
                                        iz9Var.u = cz9Var2;
                                        int i7 = iz9Var.l0;
                                        if (i7 == 3 || i7 == 2) {
                                            boolean z4 = iz9Var.z;
                                            iz9Var.h();
                                            iz9Var.A = z4 && iz9Var.l0 == 3;
                                            ix9 ix9Var = iz9Var.l;
                                            ix9Var.E = cz9Var2;
                                            Handler handler = ix9Var.n;
                                            if (ix9Var.V && handler != null) {
                                                handler.post(new po9(ix9Var, cz9Var2, (byte) 13));
                                                z2 = true;
                                            }
                                            iz9Var.D = z2;
                                        }
                                        iz9Var.u();
                                        iz9Var.v();
                                    }
                                    iff iffVar2 = sVar.U;
                                    iffVar2.o = iffVar2.n;
                                    iffVar2.p += 180.0f;
                                    iffVar2.q = SystemClock.uptimeMillis();
                                    iffVar2.invalidateSelf();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        sVar.Y();
                        break;
                }
            }
        });
        hp4 hp4Var2 = new hp4(context);
        this.N = hp4Var2;
        hp4Var2.setScaleType(scaleType);
        final byte b4 = 2;
        hp4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: jx5
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                hz9 hz9Var;
                int i3;
                hz9 hz9Var2;
                byte b42 = b4;
                boolean z2 = false;
                s sVar = this.b;
                switch (b42) {
                    case 0:
                        if (sVar.W != null && (hz9Var = sVar.b0) != null && hz9Var.a()) {
                            boolean z3 = sVar.a1;
                            sVar.a1 = !z3;
                            if (z3 && !sVar.b1 && sVar.d1 > 0.95f && sVar.j1 < 0.001f) {
                                sx5 sx5Var2 = sVar.J;
                                int width = sx5Var2.getWidth();
                                int height = sx5Var2.getHeight();
                                if (width > 0 && height > 0 && sx5Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = sx5Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.g1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.g1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 < 4 || (i3 = min2 - max2) < 4) {
                                                bitmap.recycle();
                                            } else {
                                                Bitmap bitmap2 = sVar.w1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.w1 = Bitmap.createBitmap(bitmap, max, max2, i6, i3);
                                                bitmap.recycle();
                                                sVar.E1.set(0.0f, 0.0f, sVar.w1.getWidth(), sVar.w1.getHeight());
                                                sVar.y1 = ((max + min) / 2.0f) / f;
                                                sVar.z1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.A1 = (i6 / 2.0f) / f;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                sVar.D1 = sVar.O1;
                                                Paint paint2 = sVar.H1;
                                                Bitmap bitmap3 = sVar.w1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.x1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.e1 = 0.0f;
                                                sVar.d1 = 0.0f;
                                                sVar.I();
                                                tx5 tx5Var2 = sVar.I;
                                                if (tx5Var2 != null) {
                                                    tx5Var2.invalidate();
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.w1 = null;
                                    }
                                }
                            }
                            if (!sVar.a1 && sVar.b1) {
                                sVar.U();
                            }
                            sVar.W();
                            eff effVar = sVar.Z0;
                            if (effVar != null) {
                                effVar.a(sVar.a1);
                            }
                            try {
                                sVar.Y0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            break;
                        }
                        break;
                    case 1:
                        if (sVar.W != null && (hz9Var2 = sVar.b0) != null && sVar.c0 != null && hz9Var2.a() && !sVar.t0) {
                            cz9 cz9Var = sVar.c0.a;
                            cz9 cz9Var2 = cz9.a;
                            if (cz9Var == cz9Var2) {
                                cz9Var2 = cz9.b;
                            }
                            if (sVar.a1 && sVar.d1 > 0.95f) {
                                sVar.U();
                                iff iffVar = sVar.U;
                                iffVar.o = iffVar.n;
                                iffVar.p += 180.0f;
                                iffVar.q = SystemClock.uptimeMillis();
                                iffVar.invalidateSelf();
                                break;
                            } else {
                                yx9 yx9Var = sVar.W.l.v;
                                if (yx9Var != null) {
                                    yx9Var.O0 = true;
                                    yx9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                iz9 iz9Var = sVar.W;
                                iz9Var.getClass();
                                iz9.E();
                                if (!iz9Var.r()) {
                                    if (iz9Var.u != cz9Var2) {
                                        iz9Var.o.b("camera facing requested: " + iz9Var.u + " -> " + cz9Var2 + ", state=" + y69.B(iz9Var.l0));
                                        iz9Var.u = cz9Var2;
                                        int i7 = iz9Var.l0;
                                        if (i7 == 3 || i7 == 2) {
                                            boolean z4 = iz9Var.z;
                                            iz9Var.h();
                                            iz9Var.A = z4 && iz9Var.l0 == 3;
                                            ix9 ix9Var = iz9Var.l;
                                            ix9Var.E = cz9Var2;
                                            Handler handler = ix9Var.n;
                                            if (ix9Var.V && handler != null) {
                                                handler.post(new po9(ix9Var, cz9Var2, (byte) 13));
                                                z2 = true;
                                            }
                                            iz9Var.D = z2;
                                        }
                                        iz9Var.u();
                                        iz9Var.v();
                                    }
                                    iff iffVar2 = sVar.U;
                                    iffVar2.o = iffVar2.n;
                                    iffVar2.p += 180.0f;
                                    iffVar2.q = SystemClock.uptimeMillis();
                                    iffVar2.invalidateSelf();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        sVar.Y();
                        break;
                }
            }
        });
        hp4Var2.setOnLongClickListener(new ku(this, (byte) 5));
        hp4Var2.setOnTouchListener(new View.OnTouchListener(this) { // from class: kx5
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
                fa4 fa4Var;
                VelocityTracker velocityTracker;
                byte b5 = b2;
                s sVar = this.b;
                switch (b5) {
                    case 0:
                        rff rffVar2 = sVar.d2;
                        if (sVar.W == null || sVar.b0 == null) {
                            return false;
                        }
                        if (sVar.a1 && sVar.d1 >= 0.95f && view2.getWidth() != 0) {
                            float width = view2.getWidth();
                            float height = view2.getHeight();
                            float x = motionEvent.getX() / width;
                            float y = motionEvent.getY() / height;
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 0) {
                                if (actionMasked != 1) {
                                    if (actionMasked == 2) {
                                        if (sVar.l1) {
                                            VelocityTracker velocityTracker2 = sVar.r1;
                                            if (velocityTracker2 != null) {
                                                velocityTracker2.addMovement(motionEvent);
                                            }
                                            if (!sVar.k1 && Math.hypot((x - sVar.m1) * width, (y - sVar.n1) * height) > nm.M(8.0f)) {
                                                sVar.k1 = true;
                                                sVar.T();
                                            }
                                            if (sVar.k1) {
                                                float f3 = x + sVar.o1;
                                                float f4 = y + sVar.p1;
                                                float J = s.J(f3, 0.19800001f, 0.802f);
                                                float J2 = s.J(f4, 0.1872f, 0.7912f);
                                                sVar.f1 = J;
                                                sVar.g1 = J2;
                                                sVar.I();
                                            }
                                            f = 1.0f;
                                            z2 = true;
                                        }
                                        f = 1.0f;
                                    } else if (actionMasked != 3) {
                                        z2 = sVar.l1;
                                        f = 1.0f;
                                    }
                                }
                                if (sVar.l1) {
                                    sVar.l1 = false;
                                    VelocityTracker velocityTracker3 = sVar.r1;
                                    if (velocityTracker3 != null) {
                                        velocityTracker3.addMovement(motionEvent);
                                        sVar.r1.computeCurrentVelocity(1000);
                                    }
                                    if (sVar.k1) {
                                        VelocityTracker velocityTracker4 = sVar.r1;
                                        float xVelocity = velocityTracker4 != null ? velocityTracker4.getXVelocity() / width : 0.0f;
                                        VelocityTracker velocityTracker5 = sVar.r1;
                                        float yVelocity = velocityTracker5 != null ? velocityTracker5.getYVelocity() / height : 0.0f;
                                        float f5 = (xVelocity * 0.12f) + sVar.f1;
                                        float f6 = (0.12f * yVelocity) + sVar.g1;
                                        boolean z3 = f5 >= 0.5f;
                                        boolean z4 = f6 >= 0.5f;
                                        byte b6 = z3 ? z4 ? (byte) 1 : (byte) 0 : z4 ? (byte) 2 : (byte) 3;
                                        f = 1.0f;
                                        float hypot = (float) Math.hypot(xVelocity, yVelocity);
                                        if (hypot > 1.2f) {
                                            xVelocity = (xVelocity * 1.2f) / hypot;
                                        }
                                        sVar.h1 = xVelocity;
                                        if (hypot > 1.2f) {
                                            yVelocity = (yVelocity * 1.2f) / hypot;
                                        }
                                        sVar.i1 = yVelocity;
                                        sVar.k1 = false;
                                        if (b6 != sVar.c1) {
                                            sVar.c1 = b6;
                                            eff effVar = sVar.Z0;
                                            if (effVar != null) {
                                                effVar.b(b6);
                                            }
                                        }
                                        view2.performHapticFeedback(3);
                                    } else {
                                        f = 1.0f;
                                        if (motionEvent.getActionMasked() == 1) {
                                            sVar.U();
                                            view2.performHapticFeedback(3);
                                        }
                                        velocityTracker = sVar.r1;
                                        if (velocityTracker != null) {
                                            velocityTracker.recycle();
                                            sVar.r1 = null;
                                        }
                                        sVar.T();
                                        z2 = true;
                                    }
                                    velocityTracker = sVar.r1;
                                    if (velocityTracker != null) {
                                    }
                                    sVar.T();
                                    z2 = true;
                                }
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                                if (((float) Math.hypot(x - sVar.f1, y - sVar.g1)) <= 0.22500001f) {
                                    sVar.l1 = true;
                                    sVar.k1 = false;
                                    sVar.m1 = x;
                                    sVar.n1 = y;
                                    sVar.o1 = sVar.f1 - x;
                                    sVar.p1 = sVar.g1 - y;
                                    motionEvent.getEventTime();
                                    VelocityTracker velocityTracker6 = sVar.r1;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    sVar.r1 = obtain;
                                    obtain.addMovement(motionEvent);
                                    z2 = true;
                                }
                            }
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.H0 || sVar.a1 || !sVar.b0.a() || !rffVar2.d(motionEvent))) {
                                if (motionEvent.getActionMasked() != 0) {
                                    ValueAnimator valueAnimator = sVar.j0;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    sVar.H0 = false;
                                    sVar.F0 = motionEvent.getPointerId(0);
                                    sVar.G0 = -1;
                                    int i3 = sVar.b0.a;
                                    if (i3 == 5) {
                                        ImageView imageView = sVar.O;
                                        iz9 iz9Var = sVar.W;
                                        if (iz9Var != null && i3 == 5) {
                                            boolean z5 = sVar.n0;
                                            sVar.n0 = !z5;
                                            iz9.E();
                                            if (iz9Var.l0 == 5 && (fa4Var = iz9Var.e0) != null) {
                                                fa4Var.R(!z5 ? 0.0f : f);
                                            }
                                            ydf ydfVar = sVar.e0;
                                            if (ydfVar != null) {
                                                ydfVar.u = sVar.n0;
                                            }
                                            imageView.animate().cancel();
                                            nu8.t(imageView.animate(), sVar.n0 ? f : 0.0f, 180L);
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2 && sVar.b0.a()) {
                                    sVar.F0 = motionEvent.getPointerId(0);
                                    sVar.G0 = motionEvent.getPointerId(1);
                                    float hypot2 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                    sVar.D0 = hypot2;
                                    sVar.H0 = hypot2 > 0.0f;
                                    sVar.E0 = 0.0f;
                                } else if (motionEvent.getActionMasked() == 2 && sVar.H0) {
                                    int findPointerIndex = motionEvent.findPointerIndex(sVar.F0);
                                    int findPointerIndex2 = motionEvent.findPointerIndex(sVar.G0);
                                    if (findPointerIndex < 0 || findPointerIndex2 < 0) {
                                        sVar.s();
                                    } else {
                                        float hypot3 = ((float) Math.hypot(motionEvent.getX(findPointerIndex2) - motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex2) - motionEvent.getY(findPointerIndex))) / sVar.D0;
                                        bz9 bz9Var = sVar.c0;
                                        float f7 = bz9Var == null ? f : bz9Var.d;
                                        float max = (Math.max(0.0f, hypot3 - f) / 1.5f) + f;
                                        if (f7 <= f) {
                                            f2 = f;
                                        } else {
                                            f2 = f;
                                            r4 = Math.max(0.0f, Math.min(f2, (max - f) / (f7 - f)));
                                        }
                                        sVar.E0 = r4;
                                        sVar.W.G(r4);
                                        if (!sVar.a1) {
                                            float max2 = ((Math.max(1.01f, f7) - f2) * sVar.E0) + f2;
                                            rffVar2.removeCallbacks(rffVar2.N);
                                            rffVar2.n = max2;
                                            if (!rffVar2.w) {
                                                rffVar2.setShown(true);
                                            }
                                            rffVar2.x = true;
                                            rffVar2.removeCallbacks(rffVar2.M);
                                            rffVar2.invalidate();
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 6 && sVar.H0) {
                                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                                    if (pointerId == sVar.F0 || pointerId == sVar.G0) {
                                        sVar.s();
                                    }
                                } else if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && sVar.H0) {
                                    sVar.s();
                                }
                            }
                            return true;
                        }
                        f = 1.0f;
                        sVar.l1 = false;
                        z2 = false;
                        if (!z2) {
                            if (motionEvent.getActionMasked() != 0) {
                            }
                        }
                        return true;
                    default:
                        if (motionEvent.getActionMasked() == 0) {
                            sVar.K2 = motionEvent.getRawY();
                            sVar.L2 = sVar.I2;
                            return false;
                        }
                        if (!sVar.H2) {
                            return false;
                        }
                        if (motionEvent.getActionMasked() == 2) {
                            float i4 = Utilities.i(((sVar.K2 - motionEvent.getRawY()) / nm.M(138.0f)) + sVar.L2, 1.0f, 0.1f);
                            sVar.I2 = i4;
                            int round = Math.round(10.0f * i4);
                            if (round != sVar.M2) {
                                sVar.M2 = round;
                                try {
                                    sVar.N.performHapticFeedback(4);
                                } catch (Exception unused) {
                                }
                            }
                            Activity parentActivity = sVar.f.getParentActivity();
                            if (parentActivity != null && !Float.isNaN(sVar.J0)) {
                                WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
                                attributes.screenBrightness = Math.max(0.1f, i4);
                                parentActivity.getWindow().setAttributes(attributes);
                            }
                            rx5 rx5Var = sVar.G2;
                            if (rx5Var != null) {
                                rx5Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.H2 = false;
                            mk7.g1().edit().putFloat("vm_flash_level", sVar.I2).apply();
                            sVar.i(0.0f);
                        }
                        return true;
                }
            }
        });
        mmeVar.addView(hp4Var2, euh.o(50, 50));
        mmeVar.addView(hp4Var, euh.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        u0i.b(hp4Var2, 0.08f, 1.4f);
        u0i.b(hp4Var, 0.08f, 1.4f);
        eff effVar = new eff();
        this.Z0 = effVar;
        effVar.s = nm.M(22.0f);
        if (uleVar != null && uleVar.a()) {
            effVar.i = -3092272;
            effVar.j = -13853712;
            effVar.invalidateSelf();
        }
        v51 v51Var = new v51(context, (byte) 3);
        this.Y0 = v51Var;
        v51Var.setScaleType(scaleType);
        v51Var.setImageDrawable(effVar);
        v51Var.setContentDescription("Dual camera");
        L(false, false);
        v51Var.setOnClickListener(new View.OnClickListener(this) { // from class: jx5
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                hz9 hz9Var;
                int i3;
                hz9 hz9Var2;
                byte b42 = b3;
                boolean z2 = false;
                s sVar = this.b;
                switch (b42) {
                    case 0:
                        if (sVar.W != null && (hz9Var = sVar.b0) != null && hz9Var.a()) {
                            boolean z3 = sVar.a1;
                            sVar.a1 = !z3;
                            if (z3 && !sVar.b1 && sVar.d1 > 0.95f && sVar.j1 < 0.001f) {
                                sx5 sx5Var2 = sVar.J;
                                int width = sx5Var2.getWidth();
                                int height = sx5Var2.getHeight();
                                if (width > 0 && height > 0 && sx5Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = sx5Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.g1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.g1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 < 4 || (i3 = min2 - max2) < 4) {
                                                bitmap.recycle();
                                            } else {
                                                Bitmap bitmap2 = sVar.w1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.w1 = Bitmap.createBitmap(bitmap, max, max2, i6, i3);
                                                bitmap.recycle();
                                                sVar.E1.set(0.0f, 0.0f, sVar.w1.getWidth(), sVar.w1.getHeight());
                                                sVar.y1 = ((max + min) / 2.0f) / f;
                                                sVar.z1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.A1 = (i6 / 2.0f) / f;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                sVar.D1 = sVar.O1;
                                                Paint paint2 = sVar.H1;
                                                Bitmap bitmap3 = sVar.w1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.x1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.e1 = 0.0f;
                                                sVar.d1 = 0.0f;
                                                sVar.I();
                                                tx5 tx5Var2 = sVar.I;
                                                if (tx5Var2 != null) {
                                                    tx5Var2.invalidate();
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.w1 = null;
                                    }
                                }
                            }
                            if (!sVar.a1 && sVar.b1) {
                                sVar.U();
                            }
                            sVar.W();
                            eff effVar2 = sVar.Z0;
                            if (effVar2 != null) {
                                effVar2.a(sVar.a1);
                            }
                            try {
                                sVar.Y0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            break;
                        }
                        break;
                    case 1:
                        if (sVar.W != null && (hz9Var2 = sVar.b0) != null && sVar.c0 != null && hz9Var2.a() && !sVar.t0) {
                            cz9 cz9Var = sVar.c0.a;
                            cz9 cz9Var2 = cz9.a;
                            if (cz9Var == cz9Var2) {
                                cz9Var2 = cz9.b;
                            }
                            if (sVar.a1 && sVar.d1 > 0.95f) {
                                sVar.U();
                                iff iffVar = sVar.U;
                                iffVar.o = iffVar.n;
                                iffVar.p += 180.0f;
                                iffVar.q = SystemClock.uptimeMillis();
                                iffVar.invalidateSelf();
                                break;
                            } else {
                                yx9 yx9Var = sVar.W.l.v;
                                if (yx9Var != null) {
                                    yx9Var.O0 = true;
                                    yx9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                iz9 iz9Var = sVar.W;
                                iz9Var.getClass();
                                iz9.E();
                                if (!iz9Var.r()) {
                                    if (iz9Var.u != cz9Var2) {
                                        iz9Var.o.b("camera facing requested: " + iz9Var.u + " -> " + cz9Var2 + ", state=" + y69.B(iz9Var.l0));
                                        iz9Var.u = cz9Var2;
                                        int i7 = iz9Var.l0;
                                        if (i7 == 3 || i7 == 2) {
                                            boolean z4 = iz9Var.z;
                                            iz9Var.h();
                                            iz9Var.A = z4 && iz9Var.l0 == 3;
                                            ix9 ix9Var = iz9Var.l;
                                            ix9Var.E = cz9Var2;
                                            Handler handler = ix9Var.n;
                                            if (ix9Var.V && handler != null) {
                                                handler.post(new po9(ix9Var, cz9Var2, (byte) 13));
                                                z2 = true;
                                            }
                                            iz9Var.D = z2;
                                        }
                                        iz9Var.u();
                                        iz9Var.v();
                                    }
                                    iff iffVar2 = sVar.U;
                                    iffVar2.o = iffVar2.n;
                                    iffVar2.p += 180.0f;
                                    iffVar2.q = SystemClock.uptimeMillis();
                                    iffVar2.invalidateSelf();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        sVar.Y();
                        break;
                }
            }
        });
        mmeVar.addView(v51Var, euh.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        u0i.b(v51Var, 0.08f, 1.4f);
        lff lffVar = new lff(context);
        this.S1 = lffVar;
        if (uleVar != null && uleVar.a()) {
            lffVar.w = -3092272;
            lffVar.x = -855310;
        }
        int i3 = mk7.g1().getInt("vm_last_shape", 0);
        this.U1 = i3;
        lffVar.setSelected(i3);
        lffVar.setListener(new cf3((Object) this, (byte) 14));
        addView(lffVar, euh.e(ex7.v2, 50, 51));
        iff iffVar = new iff(1);
        this.U = iffVar;
        iffVar.t = true;
        hp4Var.setImageDrawable(iffVar);
        iff iffVar2 = new iff(0);
        this.V = iffVar2;
        iffVar2.a(true, false);
        hp4Var2.setImageDrawable(iffVar2);
        c0();
        if (z && uleVar != null && !uleVar.a()) {
            hp4Var.setInvert(0.75f);
            hp4Var2.setInvert(0.75f);
        }
        ImageView imageView = new ImageView(context);
        this.O = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, euh.e(48, 48, 17));
        sx5Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: kx5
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
                fa4 fa4Var;
                VelocityTracker velocityTracker;
                byte b5 = b3;
                s sVar = this.b;
                switch (b5) {
                    case 0:
                        rff rffVar2 = sVar.d2;
                        if (sVar.W == null || sVar.b0 == null) {
                            return false;
                        }
                        if (sVar.a1 && sVar.d1 >= 0.95f && view2.getWidth() != 0) {
                            float width = view2.getWidth();
                            float height = view2.getHeight();
                            float x = motionEvent.getX() / width;
                            float y = motionEvent.getY() / height;
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 0) {
                                if (actionMasked != 1) {
                                    if (actionMasked == 2) {
                                        if (sVar.l1) {
                                            VelocityTracker velocityTracker2 = sVar.r1;
                                            if (velocityTracker2 != null) {
                                                velocityTracker2.addMovement(motionEvent);
                                            }
                                            if (!sVar.k1 && Math.hypot((x - sVar.m1) * width, (y - sVar.n1) * height) > nm.M(8.0f)) {
                                                sVar.k1 = true;
                                                sVar.T();
                                            }
                                            if (sVar.k1) {
                                                float f3 = x + sVar.o1;
                                                float f4 = y + sVar.p1;
                                                float J = s.J(f3, 0.19800001f, 0.802f);
                                                float J2 = s.J(f4, 0.1872f, 0.7912f);
                                                sVar.f1 = J;
                                                sVar.g1 = J2;
                                                sVar.I();
                                            }
                                            f = 1.0f;
                                            z2 = true;
                                        }
                                        f = 1.0f;
                                    } else if (actionMasked != 3) {
                                        z2 = sVar.l1;
                                        f = 1.0f;
                                    }
                                }
                                if (sVar.l1) {
                                    sVar.l1 = false;
                                    VelocityTracker velocityTracker3 = sVar.r1;
                                    if (velocityTracker3 != null) {
                                        velocityTracker3.addMovement(motionEvent);
                                        sVar.r1.computeCurrentVelocity(1000);
                                    }
                                    if (sVar.k1) {
                                        VelocityTracker velocityTracker4 = sVar.r1;
                                        float xVelocity = velocityTracker4 != null ? velocityTracker4.getXVelocity() / width : 0.0f;
                                        VelocityTracker velocityTracker5 = sVar.r1;
                                        float yVelocity = velocityTracker5 != null ? velocityTracker5.getYVelocity() / height : 0.0f;
                                        float f5 = (xVelocity * 0.12f) + sVar.f1;
                                        float f6 = (0.12f * yVelocity) + sVar.g1;
                                        boolean z3 = f5 >= 0.5f;
                                        boolean z4 = f6 >= 0.5f;
                                        byte b6 = z3 ? z4 ? (byte) 1 : (byte) 0 : z4 ? (byte) 2 : (byte) 3;
                                        f = 1.0f;
                                        float hypot = (float) Math.hypot(xVelocity, yVelocity);
                                        if (hypot > 1.2f) {
                                            xVelocity = (xVelocity * 1.2f) / hypot;
                                        }
                                        sVar.h1 = xVelocity;
                                        if (hypot > 1.2f) {
                                            yVelocity = (yVelocity * 1.2f) / hypot;
                                        }
                                        sVar.i1 = yVelocity;
                                        sVar.k1 = false;
                                        if (b6 != sVar.c1) {
                                            sVar.c1 = b6;
                                            eff effVar2 = sVar.Z0;
                                            if (effVar2 != null) {
                                                effVar2.b(b6);
                                            }
                                        }
                                        view2.performHapticFeedback(3);
                                    } else {
                                        f = 1.0f;
                                        if (motionEvent.getActionMasked() == 1) {
                                            sVar.U();
                                            view2.performHapticFeedback(3);
                                        }
                                        velocityTracker = sVar.r1;
                                        if (velocityTracker != null) {
                                            velocityTracker.recycle();
                                            sVar.r1 = null;
                                        }
                                        sVar.T();
                                        z2 = true;
                                    }
                                    velocityTracker = sVar.r1;
                                    if (velocityTracker != null) {
                                    }
                                    sVar.T();
                                    z2 = true;
                                }
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                                if (((float) Math.hypot(x - sVar.f1, y - sVar.g1)) <= 0.22500001f) {
                                    sVar.l1 = true;
                                    sVar.k1 = false;
                                    sVar.m1 = x;
                                    sVar.n1 = y;
                                    sVar.o1 = sVar.f1 - x;
                                    sVar.p1 = sVar.g1 - y;
                                    motionEvent.getEventTime();
                                    VelocityTracker velocityTracker6 = sVar.r1;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    sVar.r1 = obtain;
                                    obtain.addMovement(motionEvent);
                                    z2 = true;
                                }
                            }
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.H0 || sVar.a1 || !sVar.b0.a() || !rffVar2.d(motionEvent))) {
                                if (motionEvent.getActionMasked() != 0) {
                                    ValueAnimator valueAnimator = sVar.j0;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    sVar.H0 = false;
                                    sVar.F0 = motionEvent.getPointerId(0);
                                    sVar.G0 = -1;
                                    int i32 = sVar.b0.a;
                                    if (i32 == 5) {
                                        ImageView imageView2 = sVar.O;
                                        iz9 iz9Var = sVar.W;
                                        if (iz9Var != null && i32 == 5) {
                                            boolean z5 = sVar.n0;
                                            sVar.n0 = !z5;
                                            iz9.E();
                                            if (iz9Var.l0 == 5 && (fa4Var = iz9Var.e0) != null) {
                                                fa4Var.R(!z5 ? 0.0f : f);
                                            }
                                            ydf ydfVar = sVar.e0;
                                            if (ydfVar != null) {
                                                ydfVar.u = sVar.n0;
                                            }
                                            imageView2.animate().cancel();
                                            nu8.t(imageView2.animate(), sVar.n0 ? f : 0.0f, 180L);
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2 && sVar.b0.a()) {
                                    sVar.F0 = motionEvent.getPointerId(0);
                                    sVar.G0 = motionEvent.getPointerId(1);
                                    float hypot2 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                    sVar.D0 = hypot2;
                                    sVar.H0 = hypot2 > 0.0f;
                                    sVar.E0 = 0.0f;
                                } else if (motionEvent.getActionMasked() == 2 && sVar.H0) {
                                    int findPointerIndex = motionEvent.findPointerIndex(sVar.F0);
                                    int findPointerIndex2 = motionEvent.findPointerIndex(sVar.G0);
                                    if (findPointerIndex < 0 || findPointerIndex2 < 0) {
                                        sVar.s();
                                    } else {
                                        float hypot3 = ((float) Math.hypot(motionEvent.getX(findPointerIndex2) - motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex2) - motionEvent.getY(findPointerIndex))) / sVar.D0;
                                        bz9 bz9Var = sVar.c0;
                                        float f7 = bz9Var == null ? f : bz9Var.d;
                                        float max = (Math.max(0.0f, hypot3 - f) / 1.5f) + f;
                                        if (f7 <= f) {
                                            f2 = f;
                                        } else {
                                            f2 = f;
                                            r4 = Math.max(0.0f, Math.min(f2, (max - f) / (f7 - f)));
                                        }
                                        sVar.E0 = r4;
                                        sVar.W.G(r4);
                                        if (!sVar.a1) {
                                            float max2 = ((Math.max(1.01f, f7) - f2) * sVar.E0) + f2;
                                            rffVar2.removeCallbacks(rffVar2.N);
                                            rffVar2.n = max2;
                                            if (!rffVar2.w) {
                                                rffVar2.setShown(true);
                                            }
                                            rffVar2.x = true;
                                            rffVar2.removeCallbacks(rffVar2.M);
                                            rffVar2.invalidate();
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 6 && sVar.H0) {
                                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                                    if (pointerId == sVar.F0 || pointerId == sVar.G0) {
                                        sVar.s();
                                    }
                                } else if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && sVar.H0) {
                                    sVar.s();
                                }
                            }
                            return true;
                        }
                        f = 1.0f;
                        sVar.l1 = false;
                        z2 = false;
                        if (!z2) {
                            if (motionEvent.getActionMasked() != 0) {
                            }
                        }
                        return true;
                    default:
                        if (motionEvent.getActionMasked() == 0) {
                            sVar.K2 = motionEvent.getRawY();
                            sVar.L2 = sVar.I2;
                            return false;
                        }
                        if (!sVar.H2) {
                            return false;
                        }
                        if (motionEvent.getActionMasked() == 2) {
                            float i4 = Utilities.i(((sVar.K2 - motionEvent.getRawY()) / nm.M(138.0f)) + sVar.L2, 1.0f, 0.1f);
                            sVar.I2 = i4;
                            int round = Math.round(10.0f * i4);
                            if (round != sVar.M2) {
                                sVar.M2 = round;
                                try {
                                    sVar.N.performHapticFeedback(4);
                                } catch (Exception unused) {
                                }
                            }
                            Activity parentActivity = sVar.f.getParentActivity();
                            if (parentActivity != null && !Float.isNaN(sVar.J0)) {
                                WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
                                attributes.screenBrightness = Math.max(0.1f, i4);
                                parentActivity.getWindow().setAttributes(attributes);
                            }
                            rx5 rx5Var = sVar.G2;
                            if (rx5Var != null) {
                                rx5Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.H2 = false;
                            mk7.g1().edit().putFloat("vm_flash_level", sVar.I2).apply();
                            sVar.i(0.0f);
                        }
                        return true;
                }
            }
        });
        super.setVisibility(4);
    }

    public static float J(float f, float f2, float f3) {
        float f4 = f3 - 0.02f;
        if (f > f4) {
            return (((float) Math.tanh((f - f4) / 0.02f)) * 0.02f) + f4;
        }
        float f5 = f2 + 0.02f;
        return f < f5 ? f5 - (((float) Math.tanh((f5 - f) / 0.02f)) * 0.02f) : f;
    }

    public static float[] P(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = (float) (6.283185307179586d / f4);
        float f8 = ((((f3 - f) * (f7 * f7)) - (((f5 * 2.0f) * f7) * f2)) * f6) + f2;
        return new float[]{(f6 * f8) + f, f8};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getCameraFlipElapsedMs() {
        if (this.x0 == 0) {
            return 0L;
        }
        return Math.max(0L, SystemClock.elapsedRealtime() - this.x0);
    }

    private long getCurrentDurationMs() {
        hz9 hz9Var;
        iz9 iz9Var = this.W;
        if (iz9Var == null || (hz9Var = this.b0) == null) {
            return 0L;
        }
        return hz9Var.a == 3 ? iz9Var.o() : hz9Var.b;
    }

    private void setDisplayRate(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = nm.X(getContext());
        }
        if (parentActivity != null) {
            WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
            float f = this.r2;
            if (z) {
                if (Float.isNaN(f)) {
                    this.r2 = attributes.preferredRefreshRate;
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
                attributes.preferredRefreshRate = this.r2;
                this.r2 = Float.NaN;
            }
            parentActivity.getWindow().setAttributes(attributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingUiFrameClockActive(boolean z) {
        if (z == this.M0) {
            return;
        }
        this.M0 = z;
        this.L0 = 0L;
        lx5 lx5Var = this.O0;
        if (z) {
            ej2.e().a(30, lx5Var);
        } else {
            ej2.e().h(lx5Var);
        }
        a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = nm.X(getContext());
        }
        if (parentActivity != null) {
            WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
            float f = this.J0;
            if (!z) {
                if (Float.isNaN(f)) {
                    return;
                }
                float f2 = this.J0;
                this.J0 = Float.NaN;
                t(0.0f, attributes.screenBrightness, f2);
                return;
            }
            if (Float.isNaN(f)) {
                this.J0 = attributes.screenBrightness;
            }
            float f3 = attributes.screenBrightness;
            if (f3 < 0.0f) {
                f3 = 0.5f;
            }
            t(1.0f, f3, Math.max(0.1f, this.I2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShapeMorphByView(boolean z) {
        tx5 tx5Var = this.I;
        if (this.P1 != z) {
            this.P1 = z;
            if (z) {
                iz9 iz9Var = this.W;
                if (iz9Var != null) {
                    ix9 ix9Var = iz9Var.l;
                    ix9Var.u1 = true;
                    yx9 yx9Var = ix9Var.v;
                    if (yx9Var != null) {
                        yx9Var.a2 = true;
                    }
                }
            } else {
                this.Q1 = SystemClock.uptimeMillis() + 150;
                iz9 iz9Var2 = this.W;
                if (iz9Var2 != null) {
                    ix9 ix9Var2 = iz9Var2.l;
                    ix9Var2.u1 = false;
                    yx9 yx9Var2 = ix9Var2.v;
                    if (yx9Var2 != null) {
                        yx9Var2.a2 = false;
                    }
                }
                if (tx5Var != null) {
                    tx5Var.postInvalidateDelayed(166L);
                }
            }
            if (tx5Var != null) {
                tx5Var.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShownShape(float[] fArr) {
        ux5 ux5Var;
        boolean z = (this.Z1 == null) != (fArr == null);
        this.Z1 = fArr;
        if (z && (ux5Var = this.K) != null) {
            ux5Var.invalidateOutline();
        }
        tx5 tx5Var = this.I;
        if (tx5Var != null) {
            tx5Var.invalidate();
        }
        hff hffVar = this.h2;
        if (hffVar != null) {
            hffVar.setShape(fArr);
        }
        ly9 ly9Var = this.H;
        if (ly9Var != null) {
            ly9Var.setShapeRadii(fArr);
        }
        rff rffVar = this.d2;
        if (rffVar != null) {
            rffVar.setShape(fArr);
        }
    }

    public final boolean A() {
        iz9 iz9Var;
        if (this.f0 == null || !this.g0 || (iz9Var = this.W) == null) {
            return false;
        }
        iz9.E();
        int i = iz9Var.l0;
        new hz9(i, iz9Var.N, iz9Var.O, iz9Var.t, iz9Var.E, iz9Var.D, iz9Var.z);
        return i == 7;
    }

    public final void B() {
        if (this.t0 && this.w0 && this.u0 && this.v0) {
            this.t0 = false;
            ug4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            a0();
        }
    }

    public final int C(int i, int i2) {
        int i3;
        int M = nm.M(24.0f) + nm.m;
        int M2 = i2 - nm.M(250.0f);
        zx5 zx5Var = this.f;
        int[] iArr = this.T;
        boolean U = zx5Var.U(iArr);
        int i4 = 0;
        if (U) {
            int i5 = iArr[0];
            int i6 = iArr[1];
            getLocationInWindow(iArr);
            int M3 = ((i6 - iArr[1]) - ((int) (nm.M(44.0f) * 1.5f))) - nm.M(20.0f);
            int M4 = (i6 - iArr[1]) - (nm.M(44.0f) / 2);
            i3 = (i5 - iArr[0]) - (nm.M(44.0f) / 2);
            i4 = M4;
            M2 = M3;
        } else {
            i3 = 0;
        }
        int M5 = M2 - nm.M(16.0f);
        int max = Math.max(nm.M(160.0f), Math.min(nm.M(370.0f), Math.min(i - nm.M(32.0f), M5 - M)));
        int min = Math.min(Math.max(M, ((int) (i2 * 0.4f)) - (max / 2)), Math.max(M, M5 - max));
        if (U) {
            int M6 = (i4 - nm.M(16.0f)) - M;
            int min2 = Math.min(h50.z(32.0f, i, nm.M(370.0f)), Math.min(((i3 - nm.M(16.0f)) << 1) - i, M6));
            if (min2 > max) {
                min = nu8.h(M6, min2, 2, M);
                max = min2;
            }
        }
        this.X0 = min;
        return max;
    }

    public final void D(boolean z) {
        hz9 hz9Var;
        if (this.R0 || (hz9Var = this.b0) == null || hz9Var.a != 5) {
            return;
        }
        if (z) {
            this.S0 = true;
        } else {
            this.T0 = true;
        }
        if (this.S0 && this.T0) {
            this.R0 = true;
            this.I.invalidate();
        }
    }

    public final void E() {
        hz9 hz9Var;
        iz9 iz9Var = this.W;
        if (iz9Var == null || (hz9Var = this.b0) == null) {
            return;
        }
        int i = hz9Var.a;
        if (i == 3) {
            F();
            return;
        }
        if (this.P0 && (i == 2 || i == 6)) {
            if (iz9Var.y()) {
                H(2);
            }
        } else if (hz9Var.e) {
            iz9Var.w();
        }
    }

    public final void F() {
        hz9 hz9Var;
        if (this.W == null || (hz9Var = this.b0) == null || hz9Var.a != 3) {
            return;
        }
        H(2);
        this.W.x();
    }

    public final void G() {
        zx5 zx5Var = this.f;
        int[] iArr = this.T;
        boolean U = zx5Var.U(iArr);
        lff lffVar = this.S1;
        mme mmeVar = this.L;
        if (!U) {
            mmeVar.setTranslationX(nm.M(16.0f) - nm.M(3.0f));
            mmeVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - nm.M(87.0f));
            lffVar.setVisibility(8);
            return;
        }
        int i = iArr[0];
        int i2 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i2 - iArr[1]) - nm.M(25.0f);
        int M2 = nm.M(16.0f);
        float M3 = M2 - nm.M(3.0f);
        this.T1 = M3;
        mmeVar.setTranslationX(M3 + (lffVar.h ? -(nm.M(160.0f) - nm.M(44.0f)) : 0));
        mmeVar.setTranslationY(M);
        int M4 = (i - iArr[0]) - nm.M(22.0f);
        int i3 = 0;
        for (int i4 = 0; i4 < mmeVar.getChildCount(); i4++) {
            if (mmeVar.getChildAt(i4).getVisibility() != 8) {
                i3++;
            }
        }
        int i5 = i3 + 1;
        int max = Math.max(nm.M(12.0f), ((M4 - M2) - (nm.M(44.0f) * i5)) / Math.max(1, i5));
        lffVar.setTranslationX(nm.M(3.0f) + ((M4 - max) - lffVar.getLayoutParams().width));
        lffVar.setTranslationY(mmeVar.getTranslationY());
        for (int i6 = 1; i6 < mmeVar.getChildCount(); i6++) {
            View childAt = mmeVar.getChildAt(i6);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.leftMargin != max - nm.M(6.0f)) {
                layoutParams.leftMargin = max - nm.M(6.0f);
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void H(int i) {
        if (this.m0 && i == 2) {
            return;
        }
        this.m0 = true;
        ex7.f(this.n).k(ex7.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void I() {
        if (this.W != null) {
            float max = Math.max(0.0f, this.d1);
            byte b = this.c1;
            float b2 = d0i.b(0.3f, b);
            float c = d0i.c(0.3f, b);
            float z = sh4.z(this.f1, b2, max, b2);
            float z2 = sh4.z(this.g1, c, max, c);
            float f = (0.16000001f * max) + 0.02f;
            boolean z3 = max > 0.001f || this.j1 > 0.001f;
            if (z3 && !this.I1) {
                this.R1 = SystemClock.uptimeMillis() + 150;
                tx5 tx5Var = this.I;
                if (tx5Var != null) {
                    tx5Var.postInvalidateDelayed(166L);
                }
            }
            this.I1 = z3;
            iz9 iz9Var = this.W;
            float f2 = this.j1;
            yx9 yx9Var = iz9Var.l.v;
            if (yx9Var != null) {
                yx9Var.m0 = z;
                yx9Var.n0 = z2;
                yx9Var.o0 = f;
                yx9Var.p0 = 1.0f;
                yx9Var.q0 = f2;
                yx9Var.l0 = z3;
                if (z3 && (z != yx9Var.V1 || z2 != yx9Var.W1 || f != yx9Var.X1)) {
                    yx9Var.Y1 = SystemClock.uptimeMillis() + 120;
                }
                yx9Var.V1 = z;
                yx9Var.W1 = z2;
                yx9Var.X1 = f;
                Handler handler = yx9Var.E;
                if (handler != null && z3 && (((f2 > 0.001f && f2 < 0.999f) || yx9Var.Y1 > SystemClock.uptimeMillis()) && !yx9Var.D1)) {
                    yx9Var.D1 = true;
                    handler.post(yx9Var.K1);
                }
            }
            iz9 iz9Var2 = this.W;
            iz9Var2.m.b = (this.a1 ? 1 : 0) | (this.b1 ? 2 : 0);
            this.W.m.c = this.c1;
            iz9 iz9Var3 = this.W;
            boolean z4 = this.k1;
            float f3 = this.f1;
            float f4 = this.g1;
            iz9Var3.m.e = f3;
            iz9Var3.m.f = f4;
            iz9Var3.m.d = z4;
            this.M1 = z;
            this.N1 = z2;
            this.O1 = f;
            tx5 tx5Var2 = this.I;
            if (tx5Var2 != null) {
                tx5Var2.invalidate();
            }
        }
    }

    public final void K(int i, int i2, int i3, long j, long j2, boolean z) {
        if (this.W == null || this.b0 == null) {
            return;
        }
        if (i == 3) {
            F();
            return;
        }
        if ((i == 1 || i == 4) && this.f0 == null) {
            long currentDurationMs = getCurrentDurationMs();
            if (currentDurationMs < 800) {
                ex7.f(this.n).k(ex7.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                l(false);
                return;
            }
            if (this.b0.a == 3) {
                H(5);
            }
            this.f0 = new wx5(i2, i3, j, j2, z);
            this.y2 = true;
            this.x2 = false;
            this.d2.setShown(false);
            mme mmeVar = this.L;
            mmeVar.animate().cancel();
            for (int i4 = 0; i4 < mmeVar.getChildCount(); i4++) {
                View childAt = mmeVar.getChildAt(i4);
                childAt.animate().cancel();
                childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(i63.h).start();
            }
            lff lffVar = this.S1;
            lffVar.setOpen(false);
            lffVar.animate().cancel();
            ViewPropertyAnimator duration = lffVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).start();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mmeVar, (Property<mme, Float>) View.ALPHA, 0.0f);
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(i63Var);
            ofFloat.start();
            r();
        }
    }

    public final void L(boolean z, boolean z2) {
        boolean z3 = false;
        int i = (this.w || y()) ? 8 : 0;
        v51 v51Var = this.Y0;
        v51Var.setVisibility(i);
        v51Var.setEnabled(z);
        v51Var.setClickable(z);
        v51Var.animate().cancel();
        if (this.x2 && this.B2 > 0.0f) {
            z3 = true;
        }
        float f = (z ? 1.0f : 0.45f) * (z3 ? 1.0f : 0.0f);
        float f2 = z3 ? 1.0f : 0.6f;
        if (z2) {
            v51Var.animate().alpha(f).scaleX(f2).scaleY(f2).setStartDelay(0L).setDuration(220L).setInterpolator(i63.g).start();
            return;
        }
        v51Var.setAlpha(f);
        v51Var.setScaleX(f2);
        v51Var.setScaleY(f2);
    }

    public final void M(boolean z, boolean z2) {
        float f = z ? 1.0f : 0.0f;
        if (this.B2 != f) {
            this.B2 = f;
            if (this.x2) {
                mme mmeVar = this.L;
                int childCount = mmeVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = mmeVar.getChildAt(i);
                    childAt.animate().cancel();
                    v51 v51Var = this.Y0;
                    if (z2) {
                        if (z) {
                            childAt.setScaleX(0.8f);
                            childAt.setScaleY(0.8f);
                        }
                        childAt.animate().alpha(((childAt != v51Var || v51Var.isEnabled()) ? 1.0f : 0.45f) * f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(z ? (((childCount - 1) - i) * 22) + 72 : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? T2 : i63.h).start();
                    } else {
                        childAt.setAlpha(((childAt != v51Var || v51Var.isEnabled()) ? 1.0f : 0.45f) * f);
                        childAt.setScaleX(z ? 1.0f : 0.6f);
                        childAt.setScaleY(z ? 1.0f : 0.6f);
                    }
                    i++;
                }
                lff lffVar = this.S1;
                if (lffVar.getVisibility() == 0) {
                    lffVar.animate().cancel();
                    if (z2) {
                        lffVar.animate().alpha(mmeVar.getAlpha() * f).setStartDelay(z ? 50L : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? i63.g : i63.h).start();
                    } else {
                        lffVar.setAlpha(mmeVar.getAlpha() * f);
                    }
                }
            }
        }
    }

    public final boolean N() {
        return !this.a1 && this.d1 <= 0.001f;
    }

    public final void O() {
        setDisplayRate(true);
        g0(true);
        if (this.W != null) {
            if (!this.J1) {
                return;
            }
            this.K1++;
            hff hffVar = this.h2;
            if (hffVar != null) {
                hffVar.Q = false;
                hffVar.S = null;
                hffVar.W = null;
                hffVar.a0 = null;
                hffVar.b();
                hffVar.setVisibility(8);
            }
            AnimatorSet animatorSet = this.i0;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.i0.cancel();
            }
            v();
            if (this.W != null) {
                return;
            }
        }
        this.J1 = false;
        this.q0 = 0;
        this.l2 = false;
        this.o2 = Float.NaN;
        setVisibility(0);
        this.H.getPaint().setAlpha(ex7.d4);
        this.o0 = false;
        this.n0 = false;
        this.f0 = null;
        this.g0 = false;
        this.l0 = false;
        this.m0 = false;
        this.A0 = 0L;
        this.H.setProgress(0.0f);
        ux5 ux5Var = this.K;
        if (!this.s0) {
            if (this.z0 == null) {
                try {
                    this.z0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.z0;
            if (bitmap != null) {
                ux5Var.setImageBitmap(bitmap);
            } else {
                ux5Var.setImageResource(R.drawable.icplaceholder);
            }
            this.s0 = true;
            ux5Var.animate().cancel();
            ux5Var.setAlpha(1.0f);
            ux5Var.invalidate();
        }
        this.w = this.s || !mk7.w1(this.n).r4.N0.f;
        this.d0 = new cie(this.n, this.s);
        this.a0 = (gz9) djg.b.a();
        az9 az9Var = new az9(getContext(), this.J);
        az9Var.c = pg4.B(4);
        az9Var.d = (cz9) djg.g.a();
        az9Var.e = this.a0;
        az9Var.h = djg.e.a();
        az9Var.f = (dz9) djg.c.a();
        az9Var.g = (ez9) djg.d.a();
        az9Var.i = djg.f.a();
        az9Var.j = this.s;
        az9Var.k = !this.w;
        nk4 nk4Var = this.C2;
        az9Var.l = nk4Var;
        cie cieVar = this.d0;
        az9Var.m = cieVar;
        az9Var.n = new mx5(this);
        if (az9Var.d == null) {
            rfe.b("Initial camera is required");
            return;
        }
        if (az9Var.e == null) {
            rfe.b("Output resolution is required");
            return;
        }
        if (az9Var.h <= 0) {
            rfe.b("Video bitrate is required");
            return;
        }
        if (az9Var.f == null) {
            rfe.b("Camera resolution is required");
            return;
        }
        if (az9Var.g == null) {
            rfe.b("Frame rate is required");
            return;
        }
        if (nk4Var == null) {
            rfe.b("Session listener is required");
            return;
        }
        if (cieVar == null) {
            rfe.b("Output listener is required");
            return;
        }
        this.W = new iz9(az9Var);
        MediaController.x().W(true);
        iz9 iz9Var = this.W;
        iz9Var.getClass();
        iz9.E();
        ay4 ay4Var = iz9.n0;
        if (ay4Var != null) {
            ay4Var.run();
        }
        if (iz9Var.l0 == 1) {
            try {
                iz9Var.o.b("start requested");
                iz9Var.e(true);
                iz9Var.F(2);
                iz9Var.l.a0(iz9Var.c0, 0L, iz9Var.u);
            } catch (Exception e) {
                iz9Var.l(e);
            }
        }
        this.y.setRotation(0.0f);
        this.y.setTranslationZ(0.0f);
        this.y.setTranslationX(0.0f);
        this.y.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        eff effVar = this.Z0;
        this.a1 = false;
        this.b1 = false;
        this.j1 = 0.0f;
        this.e1 = 0.0f;
        this.d1 = 0.0f;
        this.u1 = 0L;
        Bitmap bitmap2 = this.w1;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.w1 = null;
            this.H1.setShader(null);
        }
        this.S2 = -1;
        this.c1 = (byte) 0;
        this.f1 = d0i.b(0.44f, 0);
        this.g1 = d0i.c(0.44f, 0);
        this.i1 = 0.0f;
        this.h1 = 0.0f;
        this.l1 = false;
        this.k1 = false;
        if (effVar != null) {
            effVar.a(false);
            effVar.b(0);
        }
        if (this.Y0 != null) {
            L(false, false);
        }
        this.e2 = 1.0f;
        this.d2.setShown(false);
        this.d2.setRatio(1.0f);
        if (this.w) {
            this.U1 = 0;
        }
        this.W.m.a = this.U1;
        this.S1.setVisibility(this.w ? 8 : 0);
        this.S1.setOpen(false);
        this.S1.setSelected(this.U1);
        this.S1.animate().cancel();
        this.S1.setAlpha(1.0f);
        this.S1.setScaleX(1.0f);
        this.S1.setScaleY(1.0f);
        this.P1 = false;
        this.Q1 = 0L;
        int i = this.U1;
        if (i != 0) {
            float[] fArr = lz9.c[i];
            float[] fArr2 = this.V1;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            Arrays.fill(this.W1, 0.0f);
            this.Y1 = true;
            iz9 iz9Var2 = this.W;
            float[] fArr3 = (float[]) fArr.clone();
            ix9 ix9Var = iz9Var2.l;
            ix9Var.t1 = fArr3;
            yx9 yx9Var = ix9Var.v;
            if (yx9Var != null) {
                yx9Var.j0 = fArr3;
            }
            setShownShape((float[]) fArr.clone());
            setShapeMorphByView(N());
        } else {
            setShownShape(null);
            Arrays.fill(this.V1, 1.0f);
            Arrays.fill(this.W1, 0.0f);
            this.Y1 = true;
        }
        G();
        this.x2 = true;
        this.y2 = false;
        for (int i2 = 0; i2 < this.L.getChildCount(); i2++) {
            View childAt = this.L.getChildAt(i2);
            childAt.animate().cancel();
            childAt.setAlpha(1.0f);
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
            childAt.setTranslationX(0.0f);
            childAt.setTranslationY(0.0f);
            if (childAt instanceof ImageView) {
                ((ImageView) childAt).setImageAlpha(ex7.d4);
            }
        }
        this.B2 = 1.0f;
        M(false, false);
        Q(true);
    }

    public final void Q(boolean z) {
        float f;
        float f2;
        byte b = 1;
        byte b2 = 0;
        if (z || !this.m2) {
            yx5 yx5Var = this.a;
            if (yx5Var != null) {
                ((rm1) yx5Var).b.Md.a(z, true);
            }
        } else {
            postDelayed(new ox5(this, this.K1, b2), 260L);
        }
        AnimatorSet animatorSet = this.i0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.i0.cancel();
        }
        MediaController.x().n0(z);
        if (R(z)) {
            return;
        }
        vx5 vx5Var = this.y;
        if (z && !this.p0) {
            vx5Var.setTranslationX(0.0f);
            this.C0 = getMeasuredHeight() * 0.5f;
            f0();
        }
        this.p0 = z;
        View view = this.x;
        if (view != null) {
            view.invalidate();
        }
        float M = (z || Math.max(getCurrentDurationMs(), this.A0) <= 300) ? 0.0f : nm.M(24.0f) - (getMeasuredWidth() * 0.5f);
        if (z) {
            f2 = 1.0f;
            f = 0.0f;
        } else {
            f = 1.0f;
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new nx5(this, (byte) 6));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.i0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        mme mmeVar = this.L;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(mmeVar, (Property<mme, Float>) property, fArr), ObjectAnimator.ofFloat(vx5Var, (Property<vx5, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(vx5Var, (Property<vx5, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(vx5Var, (Property<vx5, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(vx5Var, (Property<vx5, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.O, (Property<ImageView, Float>) property, (this.n0 && z) ? 1.0f : 0.0f), ofFloat);
        this.i0.setDuration(180L);
        this.i0.setInterpolator(new DecelerateInterpolator());
        ValueAnimator valueAnimator = this.v2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            ValueAnimator valueAnimator2 = this.w2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.z2 = 1.0f;
            ly9 ly9Var = this.H;
            ly9Var.setArcFade(1.0f);
            ly9Var.setArcReveal(0.0f);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.v2 = ofFloat2;
            ofFloat2.addUpdateListener(new nx5(this, b2));
            this.v2.setStartDelay(140L);
            this.v2.setDuration(380L);
            this.v2.setInterpolator(i63.h);
            this.v2.start();
            setTranslationX(0.0f);
        } else {
            this.i0.addListener(new qx5(this, b));
        }
        this.i0.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0 A[Catch: all -> 0x00e5, TRY_LEAVE, TryCatch #3 {all -> 0x00e5, blocks: (B:33:0x00ad, B:35:0x00b7, B:38:0x00c0), top: B:32:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r8v52 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R(boolean z) {
        char c;
        boolean z2;
        View view;
        hff hffVar;
        int i;
        char c2;
        hff hffVar2;
        Bitmap bitmap;
        boolean z3;
        View view2;
        int i2;
        int i3;
        Bitmap bitmap2;
        hff hffVar3;
        View rootView;
        boolean z4;
        mme mmeVar = this.L;
        vx5 vx5Var = this.y;
        if (z && (getMeasuredWidth() == 0 || this.K0 == 0 || (!this.l2 && getMeasuredWidth() != 0 && (C(getMeasuredWidth(), getMeasuredHeight()) != this.K0 || this.X0 - nm.M(32.0f) != ((FrameLayout.LayoutParams) vx5Var.getLayoutParams()).topMargin)))) {
            this.l2 = true;
            this.k2 = true;
            vx5Var.setAlpha(0.0f);
            mmeVar.setAlpha(0.0f);
            this.p0 = true;
            requestLayout();
            return true;
        }
        this.k2 = false;
        if (getMeasuredWidth() == 0 || this.K0 == 0) {
            return false;
        }
        float measuredWidth = (getMeasuredWidth() - this.K0) / 2.0f;
        float M = ((FrameLayout.LayoutParams) vx5Var.getLayoutParams()).topMargin + nm.M(32.0f) + this.B0;
        float f = this.K0;
        RectF rectF = this.i2;
        rectF.set(measuredWidth, M, measuredWidth + f, f + M);
        Bitmap bitmap3 = this.z0;
        ImageView imageView = this.O;
        View view3 = this.x;
        hff hffVar4 = this.h2;
        zx5 zx5Var = this.f;
        int[] iArr = this.T;
        if (z) {
            c = 1;
            z2 = 0;
            view = view3;
            hffVar = hffVar4;
        } else {
            try {
                bitmap = this.p2;
                this.p2 = null;
            } catch (Throwable unused) {
                hffVar2 = hffVar4;
            }
            if (bitmap == null || bitmap.isRecycled()) {
                hffVar2 = hffVar4;
            } else {
                hffVar2 = hffVar4;
                try {
                    if (SystemClock.uptimeMillis() - this.q2 > 150) {
                        bitmap.recycle();
                    }
                    if (bitmap == null) {
                        bitmap = this.J.getBitmap(Math.min(this.K0, nm.M(240.0f)), Math.min(this.K0, nm.M(240.0f)));
                    }
                } catch (Throwable unused2) {
                }
                if (bitmap != null) {
                    try {
                        bitmap3 = p(bitmap);
                    } catch (Throwable unused3) {
                    }
                    boolean z5 = this.n2;
                    this.n2 = false;
                    if (!this.m2 || z5) {
                        if (bitmap3 != null) {
                            int[] iArr2 = this.A2;
                            if (zx5Var.D(iArr2)) {
                                this.m2 = false;
                                int i4 = iArr2[0];
                                int i5 = iArr2[1];
                                getLocationInWindow(iArr);
                                c = 1;
                                new RectF(rectF).offset(iArr[0], iArr[1]);
                                if (zx5Var.P()) {
                                    RectF rectF2 = new RectF();
                                    if (!X() && this.a1 && this.d1 > 0.95f && bitmap != null) {
                                        if (!bitmap3.isMutable()) {
                                            try {
                                                bitmap3 = bitmap3.copy(Bitmap.Config.ARGB_8888, true);
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                        float f2 = this.M1;
                                        float f3 = this.N1;
                                        float f4 = this.O1;
                                        if (bitmap3 != null && bitmap3.isMutable() && rectF.width() > 0.0f) {
                                            try {
                                                float width = bitmap3.getWidth();
                                                float f5 = f4 * width * 1.03f;
                                                float f6 = f2 * width;
                                                float height = f3 * bitmap3.getHeight();
                                                view2 = view3;
                                                try {
                                                    int max = Math.max(2, Math.round(f5 * 2.0f));
                                                    Bitmap createBitmap = Bitmap.createBitmap(max, max, Bitmap.Config.ARGB_8888);
                                                    i2 = i5;
                                                    try {
                                                        Canvas canvas = new Canvas(createBitmap);
                                                        Path path = new Path();
                                                        float f7 = max / 2.0f;
                                                        i3 = i4;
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
                                            fff fffVar = new fff(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                            ox5 ox5Var = new ox5(this, this.K1, b);
                                            hffVar3 = hffVar2;
                                            hffVar3.Q = false;
                                            hffVar3.b();
                                            hffVar3.W = fffVar;
                                            hffVar3.a0 = ox5Var;
                                            rootView = hffVar3.getRootView();
                                            if (rootView != null || rootView == hffVar3) {
                                                z4 = false;
                                                hffVar3.setVisibility(0);
                                                hffVar3.invalidate();
                                            } else {
                                                hffVar3.c0 = rootView;
                                                pc1 pc1Var = new pc1(hffVar3, rootView, (byte) 5);
                                                hffVar3.b0 = pc1Var;
                                                z4 = false;
                                                pc1Var.setBounds(0, 0, rootView.getWidth(), rootView.getHeight());
                                                rootView.getOverlay().add(hffVar3.b0);
                                                hffVar3.setVisibility(8);
                                                hffVar3.b0.invalidateSelf();
                                            }
                                            if (bitmap2 != null) {
                                                hffVar3.f0 = bitmap2;
                                                hffVar3.g0.set(rectF2);
                                                hffVar3.j0 = AnimationUtils.currentAnimationTimeMillis();
                                            }
                                            this.p0 = z4;
                                            if (view2 != null) {
                                                view2.invalidate();
                                            }
                                            vx5Var.animate().cancel();
                                            vx5Var.setAlpha(0.0f);
                                            mmeVar.animate().alpha(0.0f).setDuration(160L).start();
                                            this.S1.animate().alpha(0.0f).setStartDelay(0L).setDuration(160L).start();
                                            imageView.setAlpha(0.0f);
                                            return true;
                                        }
                                    }
                                    view2 = view3;
                                    i2 = i5;
                                    i3 = i4;
                                    bitmap2 = null;
                                    byte b2 = 1;
                                    fff fffVar2 = new fff(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                    ox5 ox5Var2 = new ox5(this, this.K1, b2);
                                    hffVar3 = hffVar2;
                                    hffVar3.Q = false;
                                    hffVar3.b();
                                    hffVar3.W = fffVar2;
                                    hffVar3.a0 = ox5Var2;
                                    rootView = hffVar3.getRootView();
                                    if (rootView != null) {
                                    }
                                    z4 = false;
                                    hffVar3.setVisibility(0);
                                    hffVar3.invalidate();
                                    if (bitmap2 != null) {
                                    }
                                    this.p0 = z4;
                                    if (view2 != null) {
                                    }
                                    vx5Var.animate().cancel();
                                    vx5Var.setAlpha(0.0f);
                                    mmeVar.animate().alpha(0.0f).setDuration(160L).start();
                                    this.S1.animate().alpha(0.0f).setStartDelay(0L).setDuration(160L).start();
                                    imageView.setAlpha(0.0f);
                                    return true;
                                }
                                view = view3;
                                hffVar = hffVar2;
                                z3 = false;
                            }
                        }
                        c = 1;
                        view = view3;
                        hffVar = hffVar2;
                        z3 = false;
                    } else {
                        c = 1;
                        z3 = false;
                        view = view3;
                        hffVar = hffVar2;
                    }
                    this.m2 = z3;
                    z2 = z3;
                }
                bitmap = null;
                boolean z52 = this.n2;
                this.n2 = false;
                if (this.m2) {
                }
                if (bitmap3 != null) {
                }
                c = 1;
                view = view3;
                hffVar = hffVar2;
                z3 = false;
                this.m2 = z3;
                z2 = z3;
            }
            bitmap = null;
            if (bitmap == null) {
            }
            if (bitmap != null) {
            }
            bitmap = null;
            boolean z522 = this.n2;
            this.n2 = false;
            if (this.m2) {
            }
            if (bitmap3 != null) {
            }
            c = 1;
            view = view3;
            hffVar = hffVar2;
            z3 = false;
            this.m2 = z3;
            z2 = z3;
        }
        if (!zx5Var.U(iArr)) {
            return z2;
        }
        int i6 = iArr[z2];
        int i7 = iArr[c];
        getLocationInWindow(iArr);
        float M2 = nm.M(12.0f) + (i6 - iArr[z2]);
        float M3 = nm.M(97.0f) + (i7 - iArr[c]);
        float M4 = nm.M(20.0f);
        float f10 = M2 - M4;
        float f11 = M3 - M4;
        float f12 = M2 + M4;
        float f13 = M3 + M4;
        RectF rectF3 = this.j2;
        rectF3.set(f10, f11, f12, f13);
        this.p0 = z;
        if (view != null) {
            view.invalidate();
        }
        vx5Var.animate().cancel();
        vx5Var.setScaleX(1.0f);
        vx5Var.setScaleY(1.0f);
        vx5Var.setTranslationX(0.0f);
        this.C0 = 0.0f;
        f0();
        vx5Var.setAlpha(0.0f);
        int i8 = this.K1;
        float f14 = (z && this.s0) ? 0.15686275f : 0.0f;
        oi oiVar = new oi((Object) this, i8, (byte) 9);
        RectF rectF4 = hffVar.r;
        RectF rectF5 = hffVar.s;
        if (z || !hffVar.Q || !hffVar.P || hffVar.O == null) {
            hffVar.x = false;
            hffVar.w = z ? 0.5f : 0.32f;
            hffVar.K = z ? 0.0f : 1.0f;
            hffVar.L = z ? 1.0f : 0.0f;
            hffVar.M = 0.0f;
            hffVar.N = 0.0f;
            hffVar.P = z;
            hffVar.S = oiVar;
            hffVar.T = f14;
            rectF4.set(rectF);
            rectF5.set(rectF3);
            int width3 = (int) rectF4.width();
            Paint paint2 = hffVar.h;
            int max2 = Math.max(64, Math.min(width3, 720));
            Bitmap bitmap4 = hffVar.O;
            if (bitmap4 == null || bitmap4.getWidth() != max2) {
                Bitmap bitmap5 = hffVar.O;
                if (bitmap5 != null) {
                    bitmap5.recycle();
                }
                hffVar.O = Bitmap.createBitmap(max2, max2, Bitmap.Config.ARGB_8888);
            }
            hffVar.O.eraseColor(0);
            Canvas canvas2 = new Canvas(hffVar.O);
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
                matrix.postTranslate(h50.c(bitmap3.getWidth(), max3, f15, 2.0f), h50.c(bitmap3.getHeight(), max3, f15, 2.0f));
                bitmapShader.setLocalMatrix(matrix);
                paint3.setShader(bitmapShader);
            }
            Path path2 = new Path();
            float[] fArr = hffVar.b;
            if (fArr != null) {
                lz9.c(path2, fArr, f17, f17, f17);
            } else {
                path2.addCircle(f17, f17, f17, Path.Direction.CW);
            }
            canvas2.drawPath(path2, paint3);
            if (hffVar.T > 0.0f) {
                paint2.setColor(-16777216);
                paint2.setAlpha((int) (hffVar.T * 255.0f));
                canvas2.drawPath(path2, paint2);
            }
            Bitmap bitmap6 = hffVar.O;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            hffVar.f.setShader(new BitmapShader(bitmap6, tileMode2, tileMode2));
            hffVar.R = SystemClock.uptimeMillis();
            i = 1;
            hffVar.Q = true;
            c2 = 0;
            hffVar.setVisibility(0);
            hffVar.invalidate();
        } else {
            hffVar.P = false;
            hffVar.S = oiVar;
            hffVar.x = true;
            hffVar.y = hffVar.K;
            hffVar.H = hffVar.L;
            hffVar.I = hffVar.M;
            hffVar.J = Math.max(hffVar.N, 0.0f);
            hffVar.w = ((hff.a(hffVar.K) * 0.55f) + 0.45f) * 0.32f;
            rectF5.set(rectF3);
            hffVar.R = SystemClock.uptimeMillis() - 8;
            hffVar.invalidate();
            i = 1;
            c2 = 0;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.i0 = animatorSet;
        float[] fArr2 = new float[i];
        fArr2[c2] = z ? 1.0f : 0.0f;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mmeVar, (Property<mme, Float>) property, fArr2);
        float[] fArr3 = new float[i];
        fArr3[c2] = (this.n0 && z) ? 1.0f : 0.0f;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, fArr3);
        Animator[] animatorArr = new Animator[2];
        animatorArr[c2] = ofFloat;
        animatorArr[i] = ofFloat2;
        animatorSet.playTogether(animatorArr);
        this.i0.setStartDelay(z ? 120L : 0L);
        this.i0.setDuration(z ? 260L : 180L);
        this.i0.setInterpolator(i63.h);
        this.i0.start();
        if (!z) {
            return true;
        }
        setTranslationX(0.0f);
        for (int i9 = 0; i9 < mmeVar.getChildCount(); i9++) {
            View childAt = mmeVar.getChildAt(i9);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay((((mmeVar.getChildCount() - 1) - i9) * 50) + 120).setDuration(360L).setInterpolator(i63.k).start();
        }
        ValueAnimator valueAnimator = this.w2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.z2 = 1.0f;
        ly9 ly9Var = this.H;
        ly9Var.setArcFade(1.0f);
        ly9Var.setArcReveal(0.0f);
        ValueAnimator valueAnimator2 = this.v2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.v2 = ofFloat3;
        ofFloat3.addUpdateListener(new nx5(this, (byte) 4));
        this.v2.setStartDelay(420L);
        this.v2.setDuration(380L);
        this.v2.setInterpolator(i63.h);
        this.v2.start();
        return true;
    }

    public final void S() {
        if (this.I0) {
            this.I0 = false;
            ex7.e().k(ex7.m1, 512);
        }
    }

    public final void T() {
        this.q1 = 0L;
        if (this.s1) {
            return;
        }
        this.s1 = true;
        postOnAnimation(this.t1);
    }

    public final void U() {
        boolean z = this.b1;
        this.b1 = !z;
        iz9 iz9Var = this.W;
        if (iz9Var != null) {
            bz9 bz9Var = this.c0;
            cz9 cz9Var = null;
            cz9 cz9Var2 = bz9Var != null ? bz9Var.b : null;
            if (!z && cz9Var2 != null && cz9Var2 == (cz9Var = cz9.a)) {
                cz9Var = cz9.b;
            }
            iz9.E();
            if (iz9Var.B != cz9Var) {
                iz9Var.B = cz9Var;
                if (iz9Var.v != null) {
                    iz9Var.I();
                    iz9Var.u();
                    if (iz9Var.z && iz9Var.l0 == 3 && !iz9Var.D) {
                        if (iz9Var.m0 == 1) {
                            iz9Var.z = false;
                        }
                        iz9Var.a();
                        iz9Var.v();
                    }
                }
            }
        }
        this.v1 = this.j1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.u1 = currentAnimationTimeMillis;
        iz9 iz9Var2 = this.W;
        if (iz9Var2 != null) {
            float f = this.v1;
            float f2 = this.b1 ? 1.0f : 0.0f;
            yx9 yx9Var = iz9Var2.l.v;
            if (yx9Var != null) {
                yx9Var.N1 = f;
                yx9Var.O1 = f2;
                yx9Var.M1 = currentAnimationTimeMillis;
                Handler handler = yx9Var.E;
                if (handler != null && !yx9Var.D1) {
                    yx9Var.D1 = true;
                    handler.post(yx9Var.K1);
                }
            }
        }
        T();
    }

    public final void V() {
        tx5 tx5Var = this.I;
        if (tx5Var != null) {
            iz9 iz9Var = this.W;
            int i = ((iz9Var == null || !iz9Var.q()) ? 0 : 1) | (u() ? 2 : 0);
            if (i != this.S2) {
                this.S2 = i;
                tx5Var.invalidate();
            }
        }
    }

    public final void W() {
        if (this.X1) {
            return;
        }
        setShapeMorphByView(this.Z1 != null && N());
    }

    public final boolean X() {
        hz9 hz9Var = this.b0;
        if (hz9Var == null) {
            return false;
        }
        int i = hz9Var.a;
        if (i == 5 && this.R0) {
            return true;
        }
        if (this.P0) {
            return i == 6 || i == 2;
        }
        return false;
    }

    public final void Y() {
        hz9 hz9Var;
        iz9 iz9Var = this.W;
        if (iz9Var == null || (hz9Var = this.b0) == null || this.c0 == null) {
            return;
        }
        boolean z = !hz9Var.g;
        iz9.E();
        if (iz9Var.l0 != 3 || iz9Var.D || iz9Var.m0 == 1) {
            return;
        }
        iz9Var.z = z;
        iz9Var.a();
        iz9Var.v();
        c0();
    }

    public final void Z() {
        hz9 hz9Var;
        int min;
        Bitmap bitmap;
        iz9 iz9Var;
        ts1 ts1Var;
        iz9 iz9Var2 = this.W;
        if (iz9Var2 == null || (hz9Var = this.b0) == null) {
            return;
        }
        int i = hz9Var.a;
        if (i == 3) {
            F();
            return;
        }
        if (this.P0 && (i == 2 || i == 6)) {
            if (iz9Var2.y()) {
                H(2);
                return;
            }
            return;
        }
        if (i == 5) {
            if (this.J.isAvailable()) {
                try {
                    min = Math.min(this.J.getWidth(), nm.M(240.0f));
                } catch (Throwable unused) {
                }
                if (min > 0) {
                    bitmap = this.J.getBitmap(min, min);
                    iz9Var = this.W;
                    iz9Var.getClass();
                    iz9.E();
                    if (iz9Var.l0 == 5 || iz9Var.T - iz9Var.S >= iz9Var.t) {
                    }
                    iz9Var.Y++;
                    iz9Var.I = false;
                    iz9Var.o.b("resume requested: trim=" + iz9Var.S + ".." + iz9Var.T + ", sourceDurationMs=" + iz9Var.N);
                    iz9Var.B();
                    iz9Var.F(6);
                    iz9Var.j.execute(new li7((Object) iz9Var, iz9Var.s(), (Object) iz9Var.c0, (Object) iz9Var.b0, (Object) iz9Var.d0, (byte) 18));
                    if (bitmap != null) {
                        this.K.animate().cancel();
                        this.K.setImageBitmap(bitmap);
                        this.K.setAlpha(1.0f);
                        this.Q0 = true;
                    }
                    this.e0 = null;
                    this.m0 = false;
                    this.P0 = true;
                    ex7.f(this.n).k(ex7.r2, new Object[0]);
                    a(true);
                    long j = this.b0.b;
                    by5 by5Var = this.c;
                    if (by5Var == null || (ts1Var = ((as1) by5Var).a.e0) == null || !ts1Var.b2) {
                        return;
                    }
                    ts1Var.a2 = j;
                    i02 i02Var = ts1Var.c1;
                    if (i02Var != null && i02Var.r) {
                        i02Var.h = j;
                        i02Var.invalidate();
                    }
                    e02 e02Var = ts1Var.d2;
                    if (e02Var != null && e02Var.f) {
                        if (!e02Var.e) {
                            long j2 = e02Var.h;
                            if (j2 >= 0) {
                                if (!e02Var.c) {
                                    e02Var.a = e02.a(Math.max(0L, j - j2));
                                }
                                e02Var.invalidate();
                            }
                        }
                        e02Var.h = j;
                        e02Var.a = 1.0f;
                        e02Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = ts1Var.c2;
                    if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                    n nVar = ts1Var.U7;
                    if (nVar == null || !nVar.d) {
                        return;
                    }
                    nVar.invalidate();
                    return;
                }
            }
            bitmap = null;
            iz9Var = this.W;
            iz9Var.getClass();
            iz9.E();
            if (iz9Var.l0 == 5) {
            }
        }
    }

    public final void a0() {
        bz9 bz9Var;
        hz9 hz9Var = this.b0;
        boolean z = false;
        boolean z2 = (hz9Var == null || !hz9Var.a() || this.t0) ? false : true;
        this.M.setEnabled(z2);
        if (z2 && (bz9Var = this.c0) != null && bz9Var.c != 1) {
            z = true;
        }
        this.N.setEnabled(z);
        c0();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0() {
        iz9 iz9Var;
        boolean z;
        if (this.Y0 == null || (iz9Var = this.W) == null) {
            return;
        }
        if (!this.w) {
            ix9 ix9Var = iz9Var.l;
            if (ix9Var.n0 && !ix9Var.m0) {
                ix9 ix9Var2 = iz9Var.l;
                if (ix9Var2.s1 > ix9Var2.e) {
                    z = true;
                    if (z != this.Y0.isEnabled()) {
                        if (!z && this.Y0.getVisibility() == 0 && y()) {
                            L(false, false);
                            return;
                        }
                        return;
                    }
                    if (!z) {
                        this.a1 = false;
                        eff effVar = this.Z0;
                        if (effVar != null) {
                            effVar.a(false);
                        }
                        W();
                        T();
                    }
                    L(z, true);
                    return;
                }
            }
        }
        z = false;
        if (z != this.Y0.isEnabled()) {
        }
    }

    public final void c0() {
        hz9 hz9Var = this.b0;
        boolean z = hz9Var != null && hz9Var.g;
        boolean z2 = this.D2 > 0.5f;
        hp4 hp4Var = this.N;
        if (z2 != z) {
            if (this.F2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.F2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.F2.setColor(-419441142);
                hp4Var.setForeground(new qd(this));
            }
            ValueAnimator valueAnimator = this.E2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D2, z ? 1.0f : 0.0f);
            this.E2 = ofFloat;
            ofFloat.addUpdateListener(new nx5(this, (byte) 2));
            this.E2.setDuration(220L);
            this.E2.setInterpolator(i63.h);
            this.E2.start();
        }
        iff iffVar = this.V;
        iffVar.a(!z, true);
        if (hp4Var.getDrawable() != iffVar) {
            hp4Var.setImageDrawable(iffVar);
        }
    }

    public final void d0() {
        ts1 ts1Var;
        hz9 hz9Var = this.b0;
        if (hz9Var != null) {
            long j = hz9Var.d;
            if (hz9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + hz9Var.b) - hz9Var.c);
                this.A0 = min;
                this.H.setProgress(min / j);
                if (this.B2 < 1.0f && this.f.A()) {
                    M(true, true);
                }
                by5 by5Var = this.c;
                if (by5Var == null || (ts1Var = ((as1) by5Var).a.e0) == null || !ts1Var.b2) {
                    return;
                }
                ts1Var.a2 = min;
                i02 i02Var = ts1Var.c1;
                if (i02Var != null && i02Var.r) {
                    i02Var.h = min;
                    i02Var.invalidate();
                }
                e02 e02Var = ts1Var.d2;
                if (e02Var != null && e02Var.f) {
                    if (!e02Var.e) {
                        long j2 = e02Var.h;
                        if (j2 >= 0) {
                            if (!e02Var.c) {
                                e02Var.a = e02.a(Math.max(0L, min - j2));
                            }
                            e02Var.invalidate();
                        }
                    }
                    e02Var.h = min;
                    e02Var.a = 1.0f;
                    e02Var.invalidate();
                }
                ChatActivityEnterView.SlideTextView slideTextView = ts1Var.c2;
                if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                    slideTextView.invalidate();
                }
                n nVar = ts1Var.U7;
                if (nVar == null || !nVar.d) {
                    return;
                }
                nVar.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            lff lffVar = this.S1;
            if (lffVar.h) {
                Rect rect = this.W0;
                lffVar.getHitRect(rect);
                if (!rect.contains((int) (motionEvent.getX() - (lffVar.getParent() == this ? 0 : ((View) lffVar.getParent()).getLeft())), (int) (motionEvent.getY() - (lffVar.getParent() == this ? 0 : ((View) lffVar.getParent()).getTop())))) {
                    lffVar.setOpen(false);
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    mme mmeVar = this.L;
                    if (mmeVar != null && mmeVar.getVisibility() == 0 && mmeVar.getAlpha() > 0.01f) {
                        float left = (x - mmeVar.getLeft()) - mmeVar.getTranslationX();
                        float top = (y - mmeVar.getTop()) - mmeVar.getTranslationY();
                        for (int i = 0; i < mmeVar.getChildCount(); i++) {
                            View childAt = mmeVar.getChildAt(i);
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
                    this.V0 = true;
                    return true;
                }
            }
        }
        if (!this.V0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.V0 = false;
        return true;
    }

    public final void e0(int i) {
        mme mmeVar;
        iz9 iz9Var;
        Bitmap bitmap;
        boolean z = i == 1 || i == 2 || i == 3;
        if (this.y2 || z == this.x2) {
            return;
        }
        this.x2 = z;
        if (!z) {
            this.d2.setShown(false);
        }
        ValueAnimator valueAnimator = this.w2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.v2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        float f = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z2, z ? 1.0f : 0.0f);
        this.w2 = ofFloat;
        ofFloat.addUpdateListener(new nx5(this, (byte) 5));
        this.w2.setDuration(z ? 320L : 240L);
        this.w2.setInterpolator(i63.h);
        this.w2.start();
        zx5 zx5Var = this.f;
        if (!z && (bitmap = this.z0) != null && !bitmap.isRecycled()) {
            try {
                zx5Var.v(Bitmap.createScaledBitmap(this.z0, nm.M(64.0f), nm.M(64.0f), true));
            } catch (Throwable unused) {
            }
        }
        if (!z && (iz9Var = this.W) != null) {
            ArrayList n = iz9Var.n(Math.max(1L, getCurrentDurationMs()));
            if (!n.isEmpty()) {
                zx5Var.b0(n);
            }
        }
        float f2 = z ? this.B2 : 0.0f;
        int i2 = 0;
        while (true) {
            mmeVar = this.L;
            long j = 200;
            if (i2 >= mmeVar.getChildCount()) {
                break;
            }
            View childAt = mmeVar.getChildAt(i2);
            childAt.animate().cancel();
            childAt.setTranslationX(f);
            childAt.setTranslationY(f);
            if (childAt instanceof ImageView) {
                ((ImageView) childAt).setImageAlpha(ex7.d4);
            }
            ViewPropertyAnimator animate = childAt.animate();
            v51 v51Var = this.Y0;
            ViewPropertyAnimator startDelay = animate.alpha(((childAt != v51Var || v51Var.isEnabled()) ? 1.0f : 0.45f) * f2).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L);
            if (z) {
                j = 320;
            }
            startDelay.setDuration(j).setInterpolator(i63.h).start();
            i2++;
            f = 0.0f;
        }
        lff lffVar = this.S1;
        if (lffVar.getVisibility() == 0) {
            lffVar.setOpen(false);
            lffVar.animate().cancel();
            lffVar.animate().alpha(z ? mmeVar.getAlpha() * this.B2 : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L).setDuration(z ? 320L : 200L).setInterpolator(i63.h).start();
        }
    }

    public final void f0() {
        this.y.setTranslationY(this.C0 + this.B0);
    }

    public final void g0(boolean z) {
        if (Build.VERSION.SDK_INT >= 24) {
            if (z != (this.s2 != null)) {
                Activity parentActivity = this.f.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = nm.X(getContext());
                }
                if (parentActivity != null) {
                    if (!z) {
                        kj0.p(parentActivity.getWindow(), this.s2);
                        this.s2 = null;
                    } else {
                        this.t2 = 0.0f;
                        this.u2 = 0;
                        this.s2 = kj0.q(parentActivity.getWindow(), new fn3(this, (byte) 21));
                    }
                }
            }
        }
    }

    @Override // dy5
    public View getButtonsLayout() {
        return this.L;
    }

    @Override // dy5
    public ay5 getCameraContainer() {
        return this.y;
    }

    @Override // dy5
    public RectF getCameraRect() {
        sx5 sx5Var = this.J;
        int[] iArr = this.P;
        sx5Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], sx5Var.getWidth() + r2, sx5Var.getHeight() + iArr[1]);
    }

    @Override // dy5
    public View getMuteImageView() {
        return this.O;
    }

    @Override // dy5
    public Paint getPaint() {
        return this.H.getPaint();
    }

    @Override // dy5
    public TextureView getTextureView() {
        return this.J;
    }

    public final void i(float f) {
        ValueAnimator valueAnimator = this.O2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J2, f);
        this.O2 = ofFloat;
        ofFloat.addUpdateListener(new nx5(this, (byte) 1));
        this.O2.setDuration(f > 0.0f ? 380L : 300L);
        this.O2.setInterpolator(f > 0.0f ? i63.k : i63.h);
        this.O2.start();
    }

    public final void j() {
        hz9 hz9Var;
        ydf ydfVar;
        if (this.W == null || (hz9Var = this.b0) == null || (ydfVar = this.e0) == null) {
            return;
        }
        long j = hz9Var.b;
        long max = Math.max(0L, ydfVar.a);
        long j2 = this.e0.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        iz9 iz9Var = this.W;
        iz9Var.getClass();
        iz9.E();
        if (iz9Var.l0 == 5) {
            long max2 = Math.max(0L, Math.min(iz9Var.N, max));
            long max3 = Math.max(max2, Math.min(iz9Var.N, j));
            if (max3 - max2 >= Math.min(800L, iz9Var.N)) {
                iz9Var.S = max2;
                iz9Var.T = max3;
                fa4 fa4Var = iz9Var.e0;
                if (fa4Var != null) {
                    fa4Var.l1(max2);
                }
                iz9Var.d.getClass();
                iz9Var.v();
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        sx5 sx5Var = this.J;
        if (sx5Var.getWidth() > 0 && sx5Var.getHeight() > 0) {
            Matrix matrix = this.Q;
            sx5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.R;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / sx5Var.getWidth();
                float height = bitmap.getHeight() / sx5Var.getHeight();
                fArr[1] = (width / height) * fArr[1];
                fArr[2] = fArr[2] * width;
                fArr[3] = (height / width) * fArr[3];
                fArr[5] = fArr[5] * height;
                fArr[6] = fArr[6] / width;
                fArr[7] = fArr[7] / height;
                matrix.setValues(fArr);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(createBitmap).drawBitmap(bitmap, matrix, this.S);
                bitmap.recycle();
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void l(boolean z) {
        if (A()) {
            return;
        }
        boolean z2 = z();
        iz9 iz9Var = this.W;
        if (iz9Var == null || !iz9Var.b()) {
            return;
        }
        this.J1 = true;
        this.m2 = z2;
        boolean z3 = z && !z2;
        this.n2 = z3;
        this.o2 = z3 ? Math.min(0.0f, this.f.g()) : Float.NaN;
        this.f0 = null;
        H(z ? 0 : 6);
        cie cieVar = this.d0;
        if (cieVar != null) {
            cieVar.d(true);
        }
        this.d0 = null;
        MediaController.x().W(false);
        Q(false);
    }

    public final void m() {
        if (this.t0 || this.k0 != null) {
            this.y0++;
            ValueAnimator valueAnimator = this.k0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.k0.cancel();
                this.k0 = null;
            }
            this.t0 = false;
            this.u0 = false;
            this.v0 = false;
            this.w0 = false;
        }
    }

    public final void n(float f, int i) {
        hz9 hz9Var;
        if (this.W == null || (hz9Var = this.b0) == null || hz9Var.a != 5) {
            return;
        }
        j();
        if (i == 0) {
            this.W.z();
            return;
        }
        if (i == 1) {
            this.W.w();
            return;
        }
        if (i == 2) {
            iz9 iz9Var = this.W;
            long j = (long) (f * this.b0.b);
            iz9Var.getClass();
            iz9.E();
            if (iz9Var.l0 != 5 || iz9Var.e0 == null) {
                return;
            }
            long j2 = iz9Var.S;
            iz9Var.e0.l1(Math.max(j2, Math.min(Math.max(j2, iz9Var.T - 1), j)));
            iz9Var.d.getClass();
        }
    }

    public final ydf o(File file, long j, c90 c90Var) {
        ez9 ez9Var;
        ydf ydfVar = new ydf();
        ydfVar.a = -1L;
        ydfVar.b = -1L;
        ydfVar.r = j;
        ydfVar.q = Math.max(1L, c90Var == null ? file.length() : c90Var.a);
        ydfVar.s = true;
        iz9 iz9Var = this.W;
        ydfVar.n = (iz9Var == null || (ez9Var = iz9Var.x) == null) ? (byte) 30 : ez9Var.a;
        gz9 gz9Var = this.a0;
        short s = gz9Var == null ? (short) 480 : gz9Var.a;
        ydfVar.h = s;
        ydfVar.k = s;
        ydfVar.i = s;
        ydfVar.l = s;
        ydfVar.o = file.getAbsolutePath();
        if (c90Var != null) {
            ydfVar.x = (g6c) c90Var.b;
            ydfVar.y = (b6c) c90Var.c;
            ydfVar.z = (byte[]) c90Var.d;
            ydfVar.A = (byte[]) c90Var.e;
        }
        return ydfVar;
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
        this.P2.layout(0, 0, i3 - i, i4 - i2);
        G();
        if (this.k2) {
            this.k2 = false;
            post(new lx5(this, (byte) 0));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean U = this.f.U(this.T);
        int C = C(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int i3 = this.X0;
        if (this.W == null) {
            this.q0 = 0;
        } else {
            int i4 = this.q0;
            if (i4 > 0) {
                i3 = this.r0;
                C = i4;
            } else if (U) {
                this.q0 = C;
                this.r0 = i3;
            }
        }
        int M = nm.M(32.0f);
        vx5 vx5Var = this.y;
        ((FrameLayout.LayoutParams) vx5Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.O;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((C / 2) + i3) - nm.M(24.0f);
        if (this.K0 != C) {
            this.K0 = C;
            int i5 = C + (M << 1);
            vx5Var.getLayoutParams().width = i5;
            vx5Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hz9 hz9Var;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.U0 = (this.W == null || (hz9Var = this.b0) == null || !hz9Var.a() || this.a1 || motionEvent.getPointerCount() != 1) ? false : true;
        }
        if (this.U0) {
            int pointerCount = motionEvent.getPointerCount();
            rff rffVar = this.d2;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                rffVar.d(obtain);
                obtain.recycle();
                this.U0 = false;
                return true;
            }
            if (actionMasked != 1 || (rffVar.K && rffVar.L)) {
                rffVar.d(motionEvent);
            } else {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                rffVar.d(obtain2);
                obtain2.recycle();
            }
            if (actionMasked == 1 || actionMasked == 3) {
                this.U0 = false;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0) {
            E();
        }
    }

    public final Bitmap p(Bitmap bitmap) {
        float[] fArr = this.Z1;
        if (fArr == null) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Path path = new Path();
        lz9.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final void q() {
        setDisplayRate(false);
        g0(false);
        Activity X = nm.X(getContext());
        if (X != null) {
            X.getWindow().clearFlags(128);
        }
        setRecordingUiFrameClockActive(false);
        m();
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        if (this.W == null || !A()) {
            iz9 iz9Var = this.W;
            if (iz9Var != null) {
                iz9Var.A();
                this.W = null;
            }
        } else {
            this.h0 = true;
            this.W.A();
        }
        cie cieVar = this.d0;
        if (cieVar != null && !this.h0) {
            cieVar.d(!this.o0);
            this.d0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        S();
    }

    public final void r() {
        hz9 hz9Var;
        if (this.f0 == null || this.g0 || this.W == null || (hz9Var = this.b0) == null) {
            return;
        }
        int i = hz9Var.a;
        if (i == 5) {
            j();
        } else if (i != 3) {
            return;
        }
        iz9 iz9Var = this.W;
        boolean z = this.n0;
        boolean z2 = !z;
        iz9Var.getClass();
        iz9.E();
        int i2 = iz9Var.l0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            iz9Var.o.b("finish requested: state=" + y69.B(iz9Var.l0) + ", includeAudio=" + z2 + ", durationMs=" + iz9Var.o() + ", trim=" + iz9Var.S + ".." + iz9Var.T);
            iz9Var.G = z2;
            if (iz9Var.l0 == 3) {
                iz9Var.N = iz9Var.o();
                iz9Var.F = true;
                iz9Var.h();
                iz9Var.i.removeCallbacks(iz9Var.f0);
                iz9Var.F(7);
                boolean b0 = iz9Var.l.b0();
                iz9Var.J = b0;
                if (!b0) {
                    iz9Var.l(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                iz9Var.C();
                iz9Var.F(7);
                iz9Var.j.execute(new zt7(iz9Var, iz9Var.c0, iz9Var.s() || z, iz9Var.d0, z2, iz9Var.s() ? 1 : 2, iz9Var.b0));
            }
            z3 = true;
        }
        this.g0 = z3;
    }

    public final void s() {
        if (this.H0) {
            rff rffVar = this.d2;
            pff pffVar = rffVar.M;
            if (rffVar.x) {
                rffVar.x = false;
                rffVar.removeCallbacks(pffVar);
                rffVar.postDelayed(pffVar, 2000L);
                rffVar.invalidate();
            }
            this.H0 = false;
            this.F0 = -1;
            this.G0 = -1;
            if (this.W == null) {
                return;
            }
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E0, 0.0f);
            this.j0 = ofFloat;
            ofFloat.setDuration(350L);
            this.j0.addUpdateListener(new nx5(this, (byte) 3));
            this.j0.start();
        }
    }

    @Override // dy5
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // dy5
    public void setIsMessageTransition(boolean z) {
        this.y.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        mme mmeVar = this.L;
        mmeVar.setAlpha(0.0f);
        ChatActivityEnterView.u9 = new WeakReference(mmeVar);
        vx5 vx5Var = this.y;
        vx5Var.setAlpha(0.0f);
        vx5Var.setScaleX(0.1f);
        vx5Var.setScaleY(0.1f);
        vx5Var.setTranslationX(0.0f);
        ImageView imageView = this.O;
        imageView.setAlpha(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        this.H.getPaint().setAlpha(0);
        try {
            Activity activity = (Activity) getContext();
            if (i == 0) {
                activity.getWindow().addFlags(128);
            } else {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void t(float f, float f2, float f3) {
        ValueAnimator valueAnimator = this.R2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float alpha = this.P2.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.R2 = ofFloat;
        ofFloat.addUpdateListener(new gn(this, alpha, f, f3, f2, (byte) 3));
        this.R2.setDuration(250L);
        this.R2.setInterpolator(i63.h);
        this.R2.start();
    }

    public final boolean u() {
        iz9 iz9Var;
        yx9 yx9Var;
        if (this.d1 <= 0.001f && this.j1 <= 0.001f) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        return (uptimeMillis >= this.R1 || !((iz9Var = this.W) == null || (yx9Var = iz9Var.l.v) == null || !yx9Var.J1)) && !this.P1 && uptimeMillis >= this.Q1;
    }

    public final void v() {
        q();
        vx5 vx5Var = this.y;
        vx5Var.setTranslationX(0.0f);
        this.C0 = 0.0f;
        f0();
        vx5Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (this.s0) {
            this.s0 = false;
            ux5 ux5Var = this.K;
            ux5Var.invalidate();
            ux5Var.animate().cancel();
            ux5Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(i63.j).start();
        }
    }

    public final void x(boolean z) {
        if (this.Q0) {
            this.Q0 = false;
            ux5 ux5Var = this.K;
            ux5Var.animate().cancel();
            if (z) {
                ux5Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(i63.j).start();
            } else {
                ux5Var.setAlpha(0.0f);
            }
        }
    }

    public final boolean y() {
        if (ix9.G(getContext())) {
            return true;
        }
        iz9 iz9Var = this.W;
        if (iz9Var == null) {
            return false;
        }
        ix9 ix9Var = iz9Var.l;
        int i = ix9Var.s1;
        if (!ix9Var.m0 || ix9Var.o0) {
            return i != 0 && i <= ix9Var.e;
        }
        return true;
    }

    public final boolean z() {
        hz9 hz9Var = this.b0;
        if (hz9Var == null) {
            return false;
        }
        int i = hz9Var.a;
        return i == 4 || i == 5 || i == 6;
    }
}
