package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Property;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class r extends zx5 {
    public static final /* synthetic */ int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final rx5 E;
    public boolean E0;
    public final qx5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final lo4 H;
    public int H0;
    public final lo4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final no4 K;
    public boolean K0;
    public final int[] L;
    public final ox5 L0;
    public final Matrix M;
    public final pr4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public c0a Q;
    public a0a R;
    public b0a S;
    public uz9 T;
    public vwb U;
    public fsc V;
    public tx5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final vx5 f;
    public final cd9 f0;
    public cd9 g0;
    public final int h;
    public cd9 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final int n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final boolean r;
    public boolean r0;
    public final View s;
    public boolean s0;
    public boolean t0;
    public long u0;
    public int v0;
    public final sx5 w;
    public Bitmap w0;
    public final gz9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, vx5 vx5Var, k0c k0cVar, boolean z) {
        super(context);
        this.h = znc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        final byte b = 0;
        this.L0 = new ox5(this, (byte) 0);
        this.M0 = new pr4((Object) this, (byte) 9);
        this.f = vx5Var;
        this.n = vx5Var.getClassGuid();
        this.r = vx5Var.z();
        this.s = vx5Var.getFragmentView();
        setWillNotDraw(false);
        no4 no4Var = new no4(context, null, this, null);
        this.K = no4Var;
        no4Var.o = 0.5f;
        no4Var.n = no4.f(0.5f);
        no4Var.g();
        addView(no4Var.b, n6f.e(-1, -1, xw7.D1));
        sx5 sx5Var = new sx5(this, context);
        this.w = sx5Var;
        gz9 gz9Var = new gz9(context);
        this.x = gz9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        rx5 rx5Var = new rx5(b, context, this);
        final byte b2 = 1;
        rx5Var.setOpaque(true);
        rx5Var.setClickable(true);
        rx5Var.setCameraDistance(bm.M(8000.0f));
        byte b3 = 6;
        rx5Var.setOutlineProvider(new sj(b3));
        rx5Var.setClipToOutline(true);
        this.E = rx5Var;
        frameLayout.addView(rx5Var, n6f.e(-1, -1, xw7.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        qx5 qx5Var = new qx5(this, context, paint);
        this.F = qx5Var;
        qx5Var.setOutlineProvider(new sj((byte) 5));
        qx5Var.setClipToOutline(true);
        frameLayout.addView(qx5Var, n6f.e(-1, -1, xw7.D1));
        gz9Var.addView(frameLayout, n6f.d(-1, -1.0f, xw7.D1, 14.0f, 14.0f, 14.0f, 14.0f));
        sx5Var.addView(gz9Var, n6f.e(-1, -1, xw7.D1));
        int i = bm.v;
        addView(sx5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(no4Var.c, n6f.e(-1, -1, xw7.D1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        addView(linearLayout, n6f.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        lo4 lo4Var = new lo4(context);
        this.H = lo4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        lo4Var.setScaleType(scaleType);
        lo4Var.setContentDescription(wi6.M0(2131754747, null));
        linearLayout.addView(lo4Var, n6f.o(44, 44));
        lo4Var.setOnClickListener(new View.OnClickListener(this) { // from class: px5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b0a b0aVar;
                uz9 uz9Var;
                b0a b0aVar2;
                int i2;
                byte b4 = b;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        c0a c0aVar = rVar.Q;
                        if (c0aVar != null && (b0aVar = rVar.S) != null && (uz9Var = rVar.T) != null && b0aVar.a == 3 && !b0aVar.f && !rVar.q0) {
                            vz9 vz9Var = uz9Var.a;
                            vz9 vz9Var2 = vz9.a;
                            if (vz9Var == vz9Var2) {
                                vz9Var2 = vz9.b;
                            }
                            c0aVar.getClass();
                            c0a.v();
                            int i3 = c0aVar.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (c0aVar.s != vz9Var2) {
                                    c0aVar.m.b("camera facing requested: " + c0aVar.s + " -> " + vz9Var2 + ", state=" + nu9.A(c0aVar.b0));
                                    c0aVar.s = vz9Var2;
                                    int i4 = c0aVar.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        c0aVar.e();
                                        ky9 ky9Var = c0aVar.l;
                                        ky9Var.E = vz9Var2;
                                        Handler handler = ky9Var.n;
                                        if (!ky9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new ay9(ky9Var, vz9Var2, (byte) 1));
                                        }
                                        c0aVar.z = z2;
                                    }
                                    c0aVar.n();
                                    c0aVar.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        c0a c0aVar2 = rVar.Q;
                        if (c0aVar2 != null && (b0aVar2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !b0aVar2.g;
                            ky9 ky9Var2 = c0aVar2.l;
                            c0a.v();
                            if (c0aVar2.b0 == 3 && !c0aVar2.z && (i2 = c0aVar2.c0) != 1) {
                                c0aVar2.x = z3;
                                if (i2 == 3) {
                                    c0aVar2.w(z3);
                                    ky9Var2.T(false);
                                } else {
                                    c0aVar2.w(false);
                                    ky9Var2.T(z3);
                                }
                                c0aVar2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        lo4 lo4Var2 = new lo4(context);
        this.I = lo4Var2;
        lo4Var2.setScaleType(scaleType);
        linearLayout.addView(lo4Var2, n6f.o(44, 44));
        lo4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: px5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b0a b0aVar;
                uz9 uz9Var;
                b0a b0aVar2;
                int i2;
                byte b4 = b2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        c0a c0aVar = rVar.Q;
                        if (c0aVar != null && (b0aVar = rVar.S) != null && (uz9Var = rVar.T) != null && b0aVar.a == 3 && !b0aVar.f && !rVar.q0) {
                            vz9 vz9Var = uz9Var.a;
                            vz9 vz9Var2 = vz9.a;
                            if (vz9Var == vz9Var2) {
                                vz9Var2 = vz9.b;
                            }
                            c0aVar.getClass();
                            c0a.v();
                            int i3 = c0aVar.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (c0aVar.s != vz9Var2) {
                                    c0aVar.m.b("camera facing requested: " + c0aVar.s + " -> " + vz9Var2 + ", state=" + nu9.A(c0aVar.b0));
                                    c0aVar.s = vz9Var2;
                                    int i4 = c0aVar.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        c0aVar.e();
                                        ky9 ky9Var = c0aVar.l;
                                        ky9Var.E = vz9Var2;
                                        Handler handler = ky9Var.n;
                                        if (!ky9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new ay9(ky9Var, vz9Var2, (byte) 1));
                                        }
                                        c0aVar.z = z2;
                                    }
                                    c0aVar.n();
                                    c0aVar.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        c0a c0aVar2 = rVar.Q;
                        if (c0aVar2 != null && (b0aVar2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !b0aVar2.g;
                            ky9 ky9Var2 = c0aVar2.l;
                            c0a.v();
                            if (c0aVar2.b0 == 3 && !c0aVar2.z && (i2 = c0aVar2.c0) != 1) {
                                c0aVar2.x = z3;
                                if (i2 == 3) {
                                    c0aVar2.w(z3);
                                    ky9Var2.T(false);
                                } else {
                                    c0aVar2.w(false);
                                    ky9Var2.T(z3);
                                }
                                c0aVar2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        int M = bm.M(z ? 24.0f : 28.0f);
        this.P = M;
        cd9 cd9Var = new cd9(R.raw.roundcamera_flip, M, M);
        this.f0 = cd9Var;
        cd9Var.setCallback(lo4Var);
        cd9Var.I(cd9Var.e[0] - 1);
        lo4Var.setImageDrawable(cd9Var);
        A();
        if (!z) {
            no4Var.a(lo4Var);
            no4Var.a(lo4Var2);
        } else if (k0cVar != null && !k0cVar.a()) {
            lo4Var.setInvert(0.6f);
            lo4Var2.setInvert(0.6f);
        }
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, n6f.e(48, 48, 17));
        rx5Var.setOnTouchListener(new c7(this, b3));
        super.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getCameraFlipElapsedMs() {
        if (this.u0 == 0) {
            return 0L;
        }
        return Math.max(0L, SystemClock.elapsedRealtime() - this.u0);
    }

    private long getCurrentDurationMs() {
        b0a b0aVar;
        c0a c0aVar = this.Q;
        if (c0aVar == null || (b0aVar = this.S) == null) {
            return 0L;
        }
        return b0aVar.a == 3 ? c0aVar.j() : b0aVar.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingUiFrameClockActive(boolean z) {
        ps1 ps1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            ox5 ox5Var = this.L0;
            if (z) {
                tj2.e().a(30, ox5Var);
            } else {
                tj2.e().h(ox5Var);
            }
            if (this.d != z) {
                this.d = z;
                xx5 xx5Var = this.c;
                if (xx5Var == null || (ps1Var = ((zv1) ((cq6) xx5Var).b).b0) == null) {
                    return;
                }
                ps1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = bm.X(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        no4 no4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            no4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            no4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        b0a b0aVar = this.S;
        int i = this.P;
        lo4 lo4Var = this.I;
        if (b0aVar == null || !b0aVar.g) {
            if (this.g0 == null) {
                cd9 cd9Var = new cd9(R.raw.roundcamera_flash_on, i, i);
                this.g0 = cd9Var;
                cd9Var.setCallback(lo4Var);
            }
            lo4Var.setImageDrawable(this.g0);
            return;
        }
        if (this.h0 == null) {
            cd9 cd9Var2 = new cd9(R.raw.roundcamera_flash_off, i, i);
            this.h0 = cd9Var2;
            cd9Var2.setCallback(lo4Var);
        }
        lo4Var.setImageDrawable(this.h0);
    }

    public final void B() {
        ps1 ps1Var;
        b0a b0aVar = this.S;
        if (b0aVar != null) {
            long j = b0aVar.d;
            if (b0aVar.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + b0aVar.b) - b0aVar.c);
                this.x0 = min;
                this.x.setProgress(min / j);
                xx5 xx5Var = this.c;
                if (xx5Var == null || (ps1Var = ((zv1) ((cq6) xx5Var).b).b0) == null || !ps1Var.Y1) {
                    return;
                }
                ps1Var.X1 = min;
                e02 e02Var = ps1Var.Z0;
                if (e02Var != null && e02Var.r) {
                    e02Var.h = min;
                    e02Var.invalidate();
                }
                zz1 zz1Var = ps1Var.a2;
                if (zz1Var != null && zz1Var.f) {
                    if (!zz1Var.e) {
                        long j2 = zz1Var.h;
                        if (j2 >= 0) {
                            if (!zz1Var.c) {
                                zz1Var.a = zz1.a(Math.max(0L, min - j2));
                            }
                            zz1Var.invalidate();
                        }
                    }
                    zz1Var.h = min;
                    zz1Var.a = 1.0f;
                    zz1Var.invalidate();
                }
                ChatActivityEnterView.SlideTextView slideTextView = ps1Var.Z1;
                if (slideTextView == null || !slideTextView.H || slideTextView.n == 1.0f) {
                    return;
                }
                slideTextView.invalidate();
            }
        }
    }

    public final void d() {
        b0a b0aVar;
        fsc fscVar;
        if (this.Q == null || (b0aVar = this.S) == null || (fscVar = this.V) == null) {
            return;
        }
        long j = b0aVar.b;
        long max = Math.max(0L, fscVar.a);
        long j2 = this.V.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        c0a c0aVar = this.Q;
        c0aVar.getClass();
        c0a.v();
        if (c0aVar.b0 == 5) {
            long max2 = Math.max(0L, Math.min(c0aVar.J, max));
            long max3 = Math.max(max2, Math.min(c0aVar.J, j));
            if (max3 - max2 >= Math.min(800L, c0aVar.J)) {
                c0aVar.L = max2;
                c0aVar.M = max3;
                o94 o94Var = c0aVar.X;
                if (o94Var != null) {
                    o94Var.k1(max2);
                }
                c0aVar.d.getClass();
                c0aVar.o();
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        rx5 rx5Var = this.E;
        if (rx5Var.getWidth() > 0 && rx5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            rx5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / rx5Var.getWidth();
                float height = bitmap.getHeight() / rx5Var.getHeight();
                fArr[1] = (width / height) * fArr[1];
                fArr[2] = fArr[2] * width;
                fArr[3] = (height / width) * fArr[3];
                fArr[5] = fArr[5] * height;
                fArr[6] = fArr[6] / width;
                fArr[7] = fArr[7] / height;
                matrix.setValues(fArr);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(createBitmap).drawBitmap(bitmap, matrix, this.O);
                bitmap.recycle();
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void f(boolean z) {
        c0a c0aVar;
        if (p() || (c0aVar = this.Q) == null || !c0aVar.a()) {
            return;
        }
        this.W = null;
        s(z ? 0 : 6);
        vwb vwbVar = this.U;
        if (vwbVar != null) {
            vwbVar.d(true);
        }
        this.U = null;
        MediaController.y().W(false);
        w(false);
    }

    public final void g() {
        if (this.q0 || this.e0 != null) {
            this.v0++;
            ValueAnimator valueAnimator = this.e0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.e0.cancel();
                this.e0 = null;
            }
            FrameLayout frameLayout = this.y;
            frameLayout.animate().cancel();
            frameLayout.animate().setListener(null);
            frameLayout.setRotationY(0.0f);
            this.q0 = false;
            this.r0 = false;
            this.s0 = false;
            this.t0 = false;
            n(false);
        }
    }

    @Override // zx5
    public View getButtonsLayout() {
        return this.G;
    }

    @Override // zx5
    public wx5 getCameraContainer() {
        return this.w;
    }

    @Override // zx5
    public RectF getCameraRect() {
        rx5 rx5Var = this.E;
        int[] iArr = this.L;
        rx5Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], rx5Var.getWidth() + r2, rx5Var.getHeight() + iArr[1]);
    }

    @Override // zx5
    public View getMuteImageView() {
        return this.J;
    }

    @Override // zx5
    public Paint getPaint() {
        return this.x.getPaint();
    }

    @Override // zx5
    public TextureView getTextureView() {
        return this.E;
    }

    public final void h(float f, int i) {
        b0a b0aVar;
        if (this.Q == null || (b0aVar = this.S) == null || b0aVar.a != 5) {
            return;
        }
        d();
        if (i == 0) {
            this.Q.r();
            return;
        }
        if (i == 1) {
            this.Q.p();
            return;
        }
        if (i == 2) {
            c0a c0aVar = this.Q;
            long j = (long) (f * this.S.b);
            c0aVar.getClass();
            c0a.v();
            if (c0aVar.b0 != 5 || c0aVar.X == null) {
                return;
            }
            long j2 = c0aVar.L;
            c0aVar.X.k1(Math.max(j2, Math.min(Math.max(j2, c0aVar.M - 1), j)));
            c0aVar.d.getClass();
        }
    }

    public final fsc i(File file, long j, uwb uwbVar) {
        xz9 xz9Var;
        fsc fscVar = new fsc();
        fscVar.a = -1L;
        fscVar.b = -1L;
        fscVar.r = j;
        fscVar.q = Math.max(1L, uwbVar == null ? file.length() : uwbVar.a);
        fscVar.s = true;
        c0a c0aVar = this.Q;
        fscVar.n = (c0aVar == null || (xz9Var = c0aVar.v) == null) ? (byte) 30 : xz9Var.a;
        a0a a0aVar = this.R;
        short s = a0aVar == null ? (short) 480 : a0aVar.a;
        fscVar.h = s;
        fscVar.k = s;
        fscVar.i = s;
        fscVar.l = s;
        fscVar.o = file.getAbsolutePath();
        if (uwbVar != null) {
            fscVar.w = uwbVar.b;
            fscVar.x = uwbVar.c;
            fscVar.y = uwbVar.d;
            fscVar.z = uwbVar.e;
        }
        return fscVar;
    }

    public final void j() {
        setRecordingUiFrameClockActive(false);
        g();
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.Q == null || !p()) {
            c0a c0aVar = this.Q;
            if (c0aVar != null) {
                c0aVar.s();
                this.Q = null;
            }
        } else {
            this.b0 = true;
            this.Q.s();
        }
        vwb vwbVar = this.U;
        if (vwbVar != null && !this.b0) {
            vwbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.y().W(false);
        x();
    }

    public final void k() {
        b0a b0aVar;
        if (this.W == null || this.a0 || this.Q == null || (b0aVar = this.S) == null) {
            return;
        }
        int i = b0aVar.a;
        if (i == 5) {
            d();
        } else if (i != 3) {
            return;
        }
        c0a c0aVar = this.Q;
        boolean z = this.l0;
        boolean z2 = !z;
        c0aVar.getClass();
        c0a.v();
        int i2 = c0aVar.b0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            c0aVar.m.b("finish requested: state=" + nu9.A(c0aVar.b0) + ", includeAudio=" + z2 + ", durationMs=" + c0aVar.j() + ", trim=" + c0aVar.L + ".." + c0aVar.M);
            c0aVar.C = z2;
            if (c0aVar.b0 == 3) {
                c0aVar.J = c0aVar.j();
                c0aVar.B = true;
                c0aVar.e();
                c0aVar.i.removeCallbacks(c0aVar.Y);
                c0aVar.x(7);
                boolean Y = c0aVar.l.Y();
                c0aVar.F = Y;
                if (!Y) {
                    c0aVar.h(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                c0aVar.t();
                c0aVar.x(7);
                c0aVar.j.execute(new st7(c0aVar, c0aVar.V, c0aVar.l() || z, c0aVar.W, z2, c0aVar.l() ? 1 : 2, c0aVar.U));
            }
            z3 = true;
        }
        this.a0 = z3;
    }

    public final void l() {
        if (this.E0) {
            this.E0 = false;
            this.C0 = -1;
            this.D0 = -1;
            if (this.Q == null) {
                return;
            }
            ValueAnimator valueAnimator = this.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.d0 = ofFloat;
            ofFloat.setDuration(350L);
            this.d0.addUpdateListener(new nx5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        sx5 sx5Var = this.w;
        sx5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        sx5Var.setTranslationY(0.0f + this.y0);
        sx5Var.setImageReceiver(null);
        MediaController.y().Z();
    }

    public final void n(boolean z) {
        if (this.p0) {
            this.p0 = false;
            qx5 qx5Var = this.F;
            qx5Var.animate().cancel();
            if (z) {
                qx5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
            } else {
                qx5Var.setAlpha(0.0f);
            }
        }
    }

    public final void o() {
        if (this.o0) {
            this.o0 = false;
            qx5 qx5Var = this.F;
            qx5Var.invalidate();
            qx5Var.animate().cancel();
            qx5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        }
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

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = ((float) (View.MeasureSpec.getSize(i2) - getPaddingBottom())) > ((float) View.MeasureSpec.getSize(i)) * 1.3f ? bm.v : bm.u;
        if (this.H0 != i3) {
            this.H0 = i3;
            sx5 sx5Var = this.w;
            sx5Var.getLayoutParams().width = bm.M(28.0f) + i3;
            sx5Var.getLayoutParams().height = bm.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - bm.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        no4 no4Var = this.K;
        no4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        no4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return motionEvent.getAction() != 0 || motionEvent.getY() <= ((float) (getMeasuredHeight() - getPaddingBottom()));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        c0a c0aVar;
        b0a b0aVar;
        super.onWindowVisibilityChanged(i);
        if (i == 0 || (c0aVar = this.Q) == null || (b0aVar = this.S) == null) {
            return;
        }
        if (b0aVar.a == 3) {
            r();
        } else if (b0aVar.e) {
            c0aVar.p();
        }
    }

    public final boolean p() {
        c0a c0aVar;
        if (this.W == null || !this.a0 || (c0aVar = this.Q) == null) {
            return false;
        }
        c0a.v();
        int i = c0aVar.b0;
        new b0a(i, c0aVar.J, c0aVar.K, c0aVar.r, c0aVar.A, c0aVar.z, c0aVar.x);
        return i == 7;
    }

    public final void q() {
        if (this.q0 && this.t0 && this.r0 && this.s0) {
            this.q0 = false;
            zf4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        b0a b0aVar;
        if (this.Q == null || (b0aVar = this.S) == null || b0aVar.a != 3) {
            return;
        }
        s(2);
        this.Q.q();
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        xw7.f(this.h).k(xw7.p2, Integer.valueOf(this.n), Integer.valueOf(i));
    }

    @Override // zx5
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // zx5
    public void setIsMessageTransition(boolean z) {
        this.w.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.G.setAlpha(0.0f);
        sx5 sx5Var = this.w;
        sx5Var.setAlpha(0.0f);
        sx5Var.setScaleX(0.1f);
        sx5Var.setScaleY(0.1f);
        sx5Var.setTranslationX(0.0f);
        ImageView imageView = this.J;
        imageView.setAlpha(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        this.x.getPaint().setAlpha(0);
        try {
            Activity activity = (Activity) getContext();
            if (i == 0) {
                activity.getWindow().addFlags(128);
            } else {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        rx5 rx5Var = this.E;
        if (!rx5Var.isAvailable() || (bitmap = rx5Var.getBitmap(xw7.J2, xw7.J2)) == null) {
            return;
        }
        try {
            if (bitmap.getWidth() == 0 || bitmap.getHeight() == 0 || bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) == 0) {
                if (bitmap != bitmap2) {
                    return;
                } else {
                    return;
                }
            }
            bitmap = e(bitmap);
            Utilities.stackBlurBitmap(bitmap, 15);
            Bitmap bitmap3 = this.w0;
            this.w0 = bitmap;
            if (bitmap3 != null && bitmap3 != bitmap && !bitmap3.isRecycled()) {
                bitmap3.recycle();
            }
            if (z) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(org.telegram.messenger.a.h(), "icthumb.jpg"));
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Throwable unused) {
                }
            }
            if (bitmap != this.w0) {
                bitmap.recycle();
            }
        } finally {
            if (bitmap != this.w0) {
                bitmap.recycle();
            }
        }
    }

    public final void u(int i, int i2, int i3, long j, long j2, boolean z) {
        if (this.Q == null || this.S == null) {
            return;
        }
        if (i == 3) {
            r();
            return;
        }
        if ((i == 1 || i == 4) && this.W == null) {
            long currentDurationMs = getCurrentDurationMs();
            if (currentDurationMs < 800) {
                xw7.f(this.h).k(xw7.u2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                f(false);
                return;
            }
            if (this.S.a == 3) {
                s(5);
            }
            this.j0 = false;
            this.W = new tx5(i2, i3, j, j2, z);
            k();
        }
    }

    public final void v() {
        if (this.Q != null) {
            return;
        }
        setVisibility(0);
        this.x.getPaint().setAlpha(xw7.d4);
        this.m0 = false;
        this.l0 = false;
        this.W = null;
        this.a0 = false;
        this.i0 = false;
        this.k0 = false;
        this.x0 = 0L;
        this.x.setProgress(0.0f);
        qx5 qx5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                qx5Var.setImageBitmap(bitmap);
            } else {
                qx5Var.setImageResource(R.drawable.icplaceholder);
            }
            this.o0 = true;
            qx5Var.animate().cancel();
            qx5Var.setAlpha(1.0f);
            qx5Var.invalidate();
        }
        this.U = new vwb(this.h, this.r);
        this.R = (a0a) ewd.b.a();
        tz9 tz9Var = new tz9(getContext(), this.E);
        tz9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        tz9Var.d = (vz9) ewd.g.a();
        tz9Var.e = this.R;
        tz9Var.h = ewd.e.a();
        tz9Var.f = (wz9) ewd.c.a();
        tz9Var.g = (xz9) ewd.d.a();
        tz9Var.i = ewd.f.a();
        tz9Var.j = this.r;
        pr4 pr4Var = this.M0;
        tz9Var.k = pr4Var;
        vwb vwbVar = this.U;
        tz9Var.l = vwbVar;
        tz9Var.m = new c45((Object) this, (byte) 14);
        if (tz9Var.d == null) {
            cub.b("Initial camera is required");
            return;
        }
        if (tz9Var.e == null) {
            cub.b("Output resolution is required");
            return;
        }
        if (tz9Var.h <= 0) {
            cub.b("Video bitrate is required");
            return;
        }
        if (tz9Var.f == null) {
            cub.b("Camera resolution is required");
            return;
        }
        if (tz9Var.g == null) {
            cub.b("Frame rate is required");
            return;
        }
        if (pr4Var == null) {
            cub.b("Session listener is required");
            return;
        }
        if (vwbVar == null) {
            cub.b("Output listener is required");
            return;
        }
        this.Q = new c0a(tz9Var);
        MediaController.y().W(true);
        c0a c0aVar = this.Q;
        c0aVar.getClass();
        c0a.v();
        if (c0aVar.b0 == 1) {
            try {
                c0aVar.m.b("start requested");
                c0aVar.c(true);
                c0aVar.x(2);
                c0aVar.l.X(c0aVar.V, 0L, c0aVar.s);
            } catch (Exception e) {
                c0aVar.h(e);
            }
        }
        w(true);
    }

    public final void w(boolean z) {
        float f;
        float f2;
        ux5 ux5Var = this.a;
        if (ux5Var != null) {
            ((km1) ux5Var).b.Gd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.y().n0(z);
        sx5 sx5Var = this.w;
        if (z && !this.n0) {
            sx5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            sx5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        float M = (z || Math.max(getCurrentDurationMs(), this.x0) <= 300) ? 0.0f : bm.M(24.0f) - (getMeasuredWidth() * 0.5f);
        if (z) {
            f2 = 0.0f;
            f = 1.0f;
        } else {
            f = 0.0f;
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new nx5(this, (byte) 0));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        LinearLayout linearLayout = this.G;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property, fArr), ObjectAnimator.ofFloat(sx5Var, (Property<sx5, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(sx5Var, (Property<sx5, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(sx5Var, (Property<sx5, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(sx5Var, (Property<sx5, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.J, (Property<ImageView, Float>) property, (this.l0 && z) ? 1.0f : 0.0f), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (z) {
            setTranslationX(0.0f);
        } else {
            this.c0.addListener(new xx4((Object) this, (byte) 12));
        }
        this.c0.start();
    }

    public final void x() {
        if (this.F0) {
            this.F0 = false;
            xw7.e().k(xw7.m1, 512);
        }
    }

    public final void y() {
        b0a b0aVar;
        c0a c0aVar = this.Q;
        if (c0aVar == null || (b0aVar = this.S) == null) {
            return;
        }
        int i = b0aVar.a;
        if (i == 3) {
            r();
            return;
        }
        if (i == 5) {
            c0a.v();
            if (c0aVar.b0 != 5 || c0aVar.M - c0aVar.L >= c0aVar.r) {
                return;
            }
            c0aVar.R++;
            c0aVar.E = false;
            c0aVar.m.b("resume requested: trim=" + c0aVar.L + ".." + c0aVar.M + ", sourceDurationMs=" + c0aVar.J);
            c0aVar.t();
            c0aVar.x(6);
            c0aVar.j.execute(new oi7((Object) c0aVar, c0aVar.l(), (Object) c0aVar.V, (Object) c0aVar.U, (Object) c0aVar.W, (byte) 18));
            this.V = null;
            this.j0 = true;
            this.k0 = false;
        }
    }

    public final void z() {
        uz9 uz9Var;
        b0a b0aVar = this.S;
        boolean z = false;
        boolean z2 = (b0aVar == null || b0aVar.a != 3 || b0aVar.f || this.q0) ? false : true;
        this.H.setEnabled(z2);
        if (z2 && (uz9Var = this.T) != null && uz9Var.b != 1) {
            z = true;
        }
        this.I.setEnabled(z);
        A();
    }
}
