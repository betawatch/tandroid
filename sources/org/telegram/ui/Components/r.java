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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r extends wu5 {
    public static final /* synthetic */ int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final ou5 E;
    public boolean E0;
    public final nu5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final gn4 H;
    public int H0;
    public final gn4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final in4 K;
    public boolean K0;
    public final int[] L;
    public final lu5 L0;
    public final Matrix M;
    public final bo4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public su9 Q;
    public qu9 R;
    public ru9 S;
    public ku9 T;
    public eqb U;
    public okc V;
    public qu5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final su5 f;
    public final k79 f0;
    public k79 g0;
    public final int h;
    public k79 h0;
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
    public final pu5 w;
    public Bitmap w0;
    public final vt9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, su5 su5Var, rtb rtbVar, boolean z) {
        super(context);
        this.h = xgc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        final byte b = 0;
        this.L0 = new lu5(this, (byte) 0);
        this.M0 = new bo4((Object) this, (byte) 9);
        this.f = su5Var;
        this.n = su5Var.getClassGuid();
        this.r = su5Var.y();
        this.s = su5Var.getFragmentView();
        setWillNotDraw(false);
        in4 in4Var = new in4(context, null, this, null);
        this.K = in4Var;
        in4Var.o = 0.5f;
        in4Var.n = in4.f(0.5f);
        in4Var.g();
        addView(in4Var.b, sye.e(-1, -1, ds7.D1));
        pu5 pu5Var = new pu5(this, context);
        this.w = pu5Var;
        vt9 vt9Var = new vt9(context);
        this.x = vt9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        ou5 ou5Var = new ou5(b, context, this);
        final byte b2 = 1;
        ou5Var.setOpaque(true);
        ou5Var.setClickable(true);
        ou5Var.setCameraDistance(ol.M(8000.0f));
        byte b3 = 6;
        ou5Var.setOutlineProvider(new fj(b3));
        ou5Var.setClipToOutline(true);
        this.E = ou5Var;
        frameLayout.addView(ou5Var, sye.e(-1, -1, ds7.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        nu5 nu5Var = new nu5(this, context, paint);
        this.F = nu5Var;
        nu5Var.setOutlineProvider(new fj((byte) 5));
        nu5Var.setClipToOutline(true);
        frameLayout.addView(nu5Var, sye.e(-1, -1, ds7.D1));
        vt9Var.addView(frameLayout, sye.d(-1, -1.0f, ds7.D1, 14.0f, 14.0f, 14.0f, 14.0f));
        pu5Var.addView(vt9Var, sye.e(-1, -1, ds7.D1));
        int i = ol.v;
        addView(pu5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(in4Var.c, sye.e(-1, -1, ds7.D1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(ol.M(6.0f), ol.M(6.0f), ol.M(6.0f), ol.M(6.0f));
        addView(linearLayout, sye.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        gn4 gn4Var = new gn4(context);
        this.H = gn4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        gn4Var.setScaleType(scaleType);
        gn4Var.setContentDescription(of6.M0(2131754747, null));
        linearLayout.addView(gn4Var, sye.o(44, 44));
        gn4Var.setOnClickListener(new View.OnClickListener(this) { // from class: mu5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ru9 ru9Var;
                ku9 ku9Var;
                ru9 ru9Var2;
                int i2;
                byte b4 = b;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        su9 su9Var = rVar.Q;
                        if (su9Var != null && (ru9Var = rVar.S) != null && (ku9Var = rVar.T) != null && ru9Var.a == 3 && !ru9Var.f && !rVar.q0) {
                            lu9 lu9Var = ku9Var.a;
                            lu9 lu9Var2 = lu9.a;
                            if (lu9Var == lu9Var2) {
                                lu9Var2 = lu9.b;
                            }
                            su9Var.getClass();
                            su9.v();
                            int i3 = su9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (su9Var.s != lu9Var2) {
                                    su9Var.m.b("camera facing requested: " + su9Var.s + " -> " + lu9Var2 + ", state=" + cn9.A(su9Var.b0));
                                    su9Var.s = lu9Var2;
                                    int i4 = su9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        su9Var.e();
                                        zs9 zs9Var = su9Var.l;
                                        zs9Var.E = lu9Var2;
                                        Handler handler = zs9Var.n;
                                        if (!zs9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new zo9(zs9Var, lu9Var2, (byte) 6));
                                        }
                                        su9Var.z = z2;
                                    }
                                    su9Var.n();
                                    su9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        su9 su9Var2 = rVar.Q;
                        if (su9Var2 != null && (ru9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !ru9Var2.g;
                            zs9 zs9Var2 = su9Var2.l;
                            su9.v();
                            if (su9Var2.b0 == 3 && !su9Var2.z && (i2 = su9Var2.c0) != 1) {
                                su9Var2.x = z3;
                                if (i2 == 3) {
                                    su9Var2.w(z3);
                                    zs9Var2.S(false);
                                } else {
                                    su9Var2.w(false);
                                    zs9Var2.S(z3);
                                }
                                su9Var2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        gn4 gn4Var2 = new gn4(context);
        this.I = gn4Var2;
        gn4Var2.setScaleType(scaleType);
        linearLayout.addView(gn4Var2, sye.o(44, 44));
        gn4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: mu5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ru9 ru9Var;
                ku9 ku9Var;
                ru9 ru9Var2;
                int i2;
                byte b4 = b2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        su9 su9Var = rVar.Q;
                        if (su9Var != null && (ru9Var = rVar.S) != null && (ku9Var = rVar.T) != null && ru9Var.a == 3 && !ru9Var.f && !rVar.q0) {
                            lu9 lu9Var = ku9Var.a;
                            lu9 lu9Var2 = lu9.a;
                            if (lu9Var == lu9Var2) {
                                lu9Var2 = lu9.b;
                            }
                            su9Var.getClass();
                            su9.v();
                            int i3 = su9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (su9Var.s != lu9Var2) {
                                    su9Var.m.b("camera facing requested: " + su9Var.s + " -> " + lu9Var2 + ", state=" + cn9.A(su9Var.b0));
                                    su9Var.s = lu9Var2;
                                    int i4 = su9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        su9Var.e();
                                        zs9 zs9Var = su9Var.l;
                                        zs9Var.E = lu9Var2;
                                        Handler handler = zs9Var.n;
                                        if (!zs9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new zo9(zs9Var, lu9Var2, (byte) 6));
                                        }
                                        su9Var.z = z2;
                                    }
                                    su9Var.n();
                                    su9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        su9 su9Var2 = rVar.Q;
                        if (su9Var2 != null && (ru9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !ru9Var2.g;
                            zs9 zs9Var2 = su9Var2.l;
                            su9.v();
                            if (su9Var2.b0 == 3 && !su9Var2.z && (i2 = su9Var2.c0) != 1) {
                                su9Var2.x = z3;
                                if (i2 == 3) {
                                    su9Var2.w(z3);
                                    zs9Var2.S(false);
                                } else {
                                    su9Var2.w(false);
                                    zs9Var2.S(z3);
                                }
                                su9Var2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        int M = ol.M(z ? 24.0f : 28.0f);
        this.P = M;
        k79 k79Var = new k79(R.raw.roundcamera_flip, M, M);
        this.f0 = k79Var;
        k79Var.setCallback(gn4Var);
        k79Var.I(k79Var.e[0] - 1);
        gn4Var.setImageDrawable(k79Var);
        A();
        if (!z) {
            in4Var.a(gn4Var);
            in4Var.a(gn4Var2);
        } else if (rtbVar != null && !rtbVar.b()) {
            gn4Var.setInvert(0.6f);
            gn4Var2.setInvert(0.6f);
        }
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, sye.e(48, 48, 17));
        ou5Var.setOnTouchListener(new a7(this, b3));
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
        ru9 ru9Var;
        su9 su9Var = this.Q;
        if (su9Var == null || (ru9Var = this.S) == null) {
            return 0L;
        }
        return ru9Var.a == 3 ? su9Var.j() : ru9Var.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingUiFrameClockActive(boolean z) {
        ns1 ns1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            lu5 lu5Var = this.L0;
            if (z) {
                yi2.d().a(30, lu5Var);
            } else {
                yi2.d().g(lu5Var);
            }
            if (this.d != z) {
                this.d = z;
                uu5 uu5Var = this.c;
                if (uu5Var == null || (ns1Var = ((bw1) ((hf9) uu5Var).b).a0) == null) {
                    return;
                }
                ns1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = ol.X(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        in4 in4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            in4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            in4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        ru9 ru9Var = this.S;
        int i = this.P;
        gn4 gn4Var = this.I;
        if (ru9Var == null || !ru9Var.g) {
            if (this.g0 == null) {
                k79 k79Var = new k79(R.raw.roundcamera_flash_on, i, i);
                this.g0 = k79Var;
                k79Var.setCallback(gn4Var);
            }
            gn4Var.setImageDrawable(this.g0);
            return;
        }
        if (this.h0 == null) {
            k79 k79Var2 = new k79(R.raw.roundcamera_flash_off, i, i);
            this.h0 = k79Var2;
            k79Var2.setCallback(gn4Var);
        }
        gn4Var.setImageDrawable(this.h0);
    }

    public final void B() {
        ns1 ns1Var;
        ru9 ru9Var = this.S;
        if (ru9Var != null) {
            long j = ru9Var.d;
            if (ru9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + ru9Var.b) - ru9Var.c);
                this.x0 = min;
                this.x.setProgress(min / j);
                uu5 uu5Var = this.c;
                if (uu5Var == null || (ns1Var = ((bw1) ((hf9) uu5Var).b).a0) == null || !ns1Var.Y1) {
                    return;
                }
                ns1Var.X1 = min;
                f02 f02Var = ns1Var.Z0;
                if (f02Var != null && f02Var.r) {
                    f02Var.h = min;
                    f02Var.invalidate();
                }
                b02 b02Var = ns1Var.a2;
                if (b02Var != null && b02Var.f) {
                    if (!b02Var.e) {
                        long j2 = b02Var.h;
                        if (j2 >= 0) {
                            if (!b02Var.c) {
                                b02Var.a = b02.a(Math.max(0L, min - j2));
                            }
                            b02Var.invalidate();
                        }
                    }
                    b02Var.h = min;
                    b02Var.a = 1.0f;
                    b02Var.invalidate();
                }
                ChatActivityEnterView.SlideTextView slideTextView = ns1Var.Z1;
                if (slideTextView == null || !slideTextView.H || slideTextView.n == 1.0f) {
                    return;
                }
                slideTextView.invalidate();
            }
        }
    }

    public final void d() {
        ru9 ru9Var;
        okc okcVar;
        if (this.Q == null || (ru9Var = this.S) == null || (okcVar = this.V) == null) {
            return;
        }
        long j = ru9Var.b;
        long max = Math.max(0L, okcVar.a);
        long j2 = this.V.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        su9 su9Var = this.Q;
        su9Var.getClass();
        su9.v();
        if (su9Var.b0 == 5) {
            long max2 = Math.max(0L, Math.min(su9Var.J, max));
            long max3 = Math.max(max2, Math.min(su9Var.J, j));
            if (max3 - max2 >= Math.min(800L, su9Var.J)) {
                su9Var.L = max2;
                su9Var.M = max3;
                t84 t84Var = su9Var.X;
                if (t84Var != null) {
                    t84Var.k1(max2);
                }
                su9Var.d.getClass();
                su9Var.o();
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        ou5 ou5Var = this.E;
        if (ou5Var.getWidth() > 0 && ou5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            ou5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / ou5Var.getWidth();
                float height = bitmap.getHeight() / ou5Var.getHeight();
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
        su9 su9Var;
        if (p() || (su9Var = this.Q) == null || !su9Var.a()) {
            return;
        }
        this.W = null;
        s(z ? 0 : 6);
        eqb eqbVar = this.U;
        if (eqbVar != null) {
            eqbVar.d(true);
        }
        this.U = null;
        MediaController.y().a0(false);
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

    @Override // wu5
    public View getButtonsLayout() {
        return this.G;
    }

    @Override // wu5
    public tu5 getCameraContainer() {
        return this.w;
    }

    @Override // wu5
    public RectF getCameraRect() {
        ou5 ou5Var = this.E;
        int[] iArr = this.L;
        ou5Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], ou5Var.getWidth() + r2, ou5Var.getHeight() + iArr[1]);
    }

    @Override // wu5
    public View getMuteImageView() {
        return this.J;
    }

    @Override // wu5
    public Paint getPaint() {
        return this.x.getPaint();
    }

    @Override // wu5
    public TextureView getTextureView() {
        return this.E;
    }

    public final void h(float f, int i) {
        ru9 ru9Var;
        if (this.Q == null || (ru9Var = this.S) == null || ru9Var.a != 5) {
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
            su9 su9Var = this.Q;
            long j = (long) (f * this.S.b);
            su9Var.getClass();
            su9.v();
            if (su9Var.b0 != 5 || su9Var.X == null) {
                return;
            }
            long j2 = su9Var.L;
            su9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, su9Var.M - 1), j)));
            su9Var.d.getClass();
        }
    }

    public final okc i(File file, long j, dqb dqbVar) {
        nu9 nu9Var;
        okc okcVar = new okc();
        okcVar.a = -1L;
        okcVar.b = -1L;
        okcVar.r = j;
        okcVar.q = Math.max(1L, dqbVar == null ? file.length() : dqbVar.a);
        okcVar.s = true;
        su9 su9Var = this.Q;
        okcVar.n = (su9Var == null || (nu9Var = su9Var.v) == null) ? (byte) 30 : nu9Var.a;
        qu9 qu9Var = this.R;
        short s = qu9Var == null ? (short) 480 : qu9Var.a;
        okcVar.h = s;
        okcVar.k = s;
        okcVar.i = s;
        okcVar.l = s;
        okcVar.o = file.getAbsolutePath();
        if (dqbVar != null) {
            okcVar.w = dqbVar.b;
            okcVar.x = dqbVar.c;
            okcVar.y = dqbVar.d;
            okcVar.z = dqbVar.e;
        }
        return okcVar;
    }

    public final void j() {
        setRecordingUiFrameClockActive(false);
        g();
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.Q == null || !p()) {
            su9 su9Var = this.Q;
            if (su9Var != null) {
                su9Var.s();
                this.Q = null;
            }
        } else {
            this.b0 = true;
            this.Q.s();
        }
        eqb eqbVar = this.U;
        if (eqbVar != null && !this.b0) {
            eqbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.y().a0(false);
        x();
    }

    public final void k() {
        ru9 ru9Var;
        if (this.W == null || this.a0 || this.Q == null || (ru9Var = this.S) == null) {
            return;
        }
        int i = ru9Var.a;
        if (i == 5) {
            d();
        } else if (i != 3) {
            return;
        }
        su9 su9Var = this.Q;
        boolean z = this.l0;
        boolean z2 = !z;
        su9Var.getClass();
        su9.v();
        int i2 = su9Var.b0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            su9Var.m.b("finish requested: state=" + cn9.A(su9Var.b0) + ", includeAudio=" + z2 + ", durationMs=" + su9Var.j() + ", trim=" + su9Var.L + ".." + su9Var.M);
            su9Var.C = z2;
            if (su9Var.b0 == 3) {
                su9Var.J = su9Var.j();
                su9Var.B = true;
                su9Var.e();
                su9Var.i.removeCallbacks(su9Var.Y);
                su9Var.x(7);
                boolean W = su9Var.l.W();
                su9Var.F = W;
                if (!W) {
                    su9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                su9Var.t();
                su9Var.x(7);
                su9Var.j.execute(new eu9(su9Var, su9Var.V, su9Var.l() || z, su9Var.W, z2, su9Var.l() ? 1 : 2, su9Var.U));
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
            this.d0.addUpdateListener(new ku5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        pu5 pu5Var = this.w;
        pu5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        pu5Var.setTranslationY(0.0f + this.y0);
        pu5Var.setImageReceiver(null);
        MediaController.y().d0();
    }

    public final void n(boolean z) {
        if (this.p0) {
            this.p0 = false;
            nu5 nu5Var = this.F;
            nu5Var.animate().cancel();
            if (z) {
                nu5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
            } else {
                nu5Var.setAlpha(0.0f);
            }
        }
    }

    public final void o() {
        if (this.o0) {
            this.o0 = false;
            nu5 nu5Var = this.F;
            nu5Var.invalidate();
            nu5Var.animate().cancel();
            nu5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
        int i3 = ((float) (View.MeasureSpec.getSize(i2) - getPaddingBottom())) > ((float) View.MeasureSpec.getSize(i)) * 1.3f ? ol.v : ol.u;
        if (this.H0 != i3) {
            this.H0 = i3;
            pu5 pu5Var = this.w;
            pu5Var.getLayoutParams().width = ol.M(28.0f) + i3;
            pu5Var.getLayoutParams().height = ol.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - ol.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        in4 in4Var = this.K;
        in4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        in4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return motionEvent.getAction() != 0 || motionEvent.getY() <= ((float) (getMeasuredHeight() - getPaddingBottom()));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        su9 su9Var;
        ru9 ru9Var;
        super.onWindowVisibilityChanged(i);
        if (i == 0 || (su9Var = this.Q) == null || (ru9Var = this.S) == null) {
            return;
        }
        if (ru9Var.a == 3) {
            r();
        } else if (ru9Var.e) {
            su9Var.p();
        }
    }

    public final boolean p() {
        su9 su9Var;
        if (this.W == null || !this.a0 || (su9Var = this.Q) == null) {
            return false;
        }
        su9.v();
        int i = su9Var.b0;
        new ru9(i, su9Var.J, su9Var.K, su9Var.r, su9Var.A, su9Var.z, su9Var.x);
        return i == 7;
    }

    public final void q() {
        if (this.q0 && this.t0 && this.r0 && this.s0) {
            this.q0 = false;
            ue4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        ru9 ru9Var;
        if (this.Q == null || (ru9Var = this.S) == null || ru9Var.a != 3) {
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
        ds7.f(this.h).k(ds7.n2, Integer.valueOf(this.n), Integer.valueOf(i));
    }

    @Override // wu5
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // wu5
    public void setIsMessageTransition(boolean z) {
        this.w.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.G.setAlpha(0.0f);
        pu5 pu5Var = this.w;
        pu5Var.setAlpha(0.0f);
        pu5Var.setScaleX(0.1f);
        pu5Var.setScaleY(0.1f);
        pu5Var.setTranslationX(0.0f);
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
            ue4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        ou5 ou5Var = this.E;
        if (!ou5Var.isAvailable() || (bitmap = ou5Var.getBitmap(ds7.J2, ds7.J2)) == null) {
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
                ds7.f(this.h).k(ds7.s2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                f(false);
                return;
            }
            if (this.S.a == 3) {
                s(5);
            }
            this.j0 = false;
            this.W = new qu5(i2, i3, j, j2, z);
            k();
        }
    }

    public final void v() {
        if (this.Q != null) {
            return;
        }
        setVisibility(0);
        this.x.getPaint().setAlpha(ds7.d4);
        this.m0 = false;
        this.l0 = false;
        this.W = null;
        this.a0 = false;
        this.i0 = false;
        this.k0 = false;
        this.x0 = 0L;
        this.x.setProgress(0.0f);
        nu5 nu5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                nu5Var.setImageBitmap(bitmap);
            } else {
                nu5Var.setImageResource(R.drawable.icplaceholder);
            }
            this.o0 = true;
            nu5Var.animate().cancel();
            nu5Var.setAlpha(1.0f);
            nu5Var.invalidate();
        }
        this.U = new eqb(this.h, this.r);
        this.R = (qu9) kod.d.a();
        ju9 ju9Var = new ju9(getContext(), this.E);
        ju9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        ju9Var.d = (lu9) kod.i.a();
        ju9Var.e = this.R;
        ju9Var.h = kod.g.a();
        ju9Var.f = (mu9) kod.e.a();
        ju9Var.g = (nu9) kod.f.a();
        fn0 fn0Var = kod.h;
        fn0Var.a();
        ju9Var.i = fn0Var.d;
        ju9Var.j = this.r;
        bo4 bo4Var = this.M0;
        ju9Var.k = bo4Var;
        eqb eqbVar = this.U;
        ju9Var.l = eqbVar;
        ju9Var.m = new n35((Object) this, (byte) 13);
        if (ju9Var.d == null) {
            jnb.g("Initial camera is required");
            return;
        }
        if (ju9Var.e == null) {
            jnb.g("Output resolution is required");
            return;
        }
        if (ju9Var.h <= 0) {
            jnb.g("Video bitrate is required");
            return;
        }
        if (ju9Var.f == null) {
            jnb.g("Camera resolution is required");
            return;
        }
        if (ju9Var.g == null) {
            jnb.g("Frame rate is required");
            return;
        }
        if (bo4Var == null) {
            jnb.g("Session listener is required");
            return;
        }
        if (eqbVar == null) {
            jnb.g("Output listener is required");
            return;
        }
        this.Q = new su9(ju9Var);
        MediaController.y().a0(true);
        su9 su9Var = this.Q;
        su9Var.getClass();
        su9.v();
        if (su9Var.b0 == 1) {
            try {
                su9Var.m.b("start requested");
                su9Var.c(true);
                su9Var.x(2);
                su9Var.l.V(su9Var.V, 0L, su9Var.s);
            } catch (Exception e) {
                su9Var.h(e);
            }
        }
        w(true);
    }

    public final void w(boolean z) {
        float f;
        float f2;
        ru5 ru5Var = this.a;
        if (ru5Var != null) {
            ((fm1) ru5Var).b.vd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.y().q0(z);
        pu5 pu5Var = this.w;
        if (z && !this.n0) {
            pu5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            pu5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        float M = (z || Math.max(getCurrentDurationMs(), this.x0) <= 300) ? 0.0f : ol.M(24.0f) - (getMeasuredWidth() * 0.5f);
        if (z) {
            f2 = 0.0f;
            f = 1.0f;
        } else {
            f = 0.0f;
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new ku5(this, (byte) 0));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        LinearLayout linearLayout = this.G;
        Property property = View.ALPHA;
        byte b = 5;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property, fArr), ObjectAnimator.ofFloat(pu5Var, (Property<pu5, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(pu5Var, (Property<pu5, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(pu5Var, (Property<pu5, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(pu5Var, (Property<pu5, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.J, (Property<ImageView, Float>) property, (this.l0 && z) ? 1.0f : 0.0f), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (z) {
            setTranslationX(0.0f);
        } else {
            this.c0.addListener(new zd5(this, b));
        }
        this.c0.start();
    }

    public final void x() {
        if (this.F0) {
            this.F0 = false;
            ds7.e().k(ds7.k1, 512);
        }
    }

    public final void y() {
        ru9 ru9Var;
        su9 su9Var = this.Q;
        if (su9Var == null || (ru9Var = this.S) == null) {
            return;
        }
        int i = ru9Var.a;
        if (i == 3) {
            r();
            return;
        }
        if (i == 5) {
            su9.v();
            if (su9Var.b0 != 5 || su9Var.M - su9Var.L >= su9Var.r) {
                return;
            }
            su9Var.R++;
            su9Var.E = false;
            su9Var.m.b("resume requested: trim=" + su9Var.L + ".." + su9Var.M + ", sourceDurationMs=" + su9Var.J);
            su9Var.t();
            su9Var.x(6);
            su9Var.j.execute(new ye7((Object) su9Var, su9Var.l(), (Object) su9Var.V, (Object) su9Var.U, (Object) su9Var.W, (byte) 18));
            this.V = null;
            this.j0 = true;
            this.k0 = false;
        }
    }

    public final void z() {
        ku9 ku9Var;
        ru9 ru9Var = this.S;
        boolean z = false;
        boolean z2 = (ru9Var == null || ru9Var.a != 3 || ru9Var.f || this.q0) ? false : true;
        this.H.setEnabled(z2);
        if (z2 && (ku9Var = this.T) != null && ku9Var.b != 1) {
            z = true;
        }
        this.I.setEnabled(z);
        A();
    }
}
