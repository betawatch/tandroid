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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class r extends xu5 {
    public static final /* synthetic */ int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final pu5 E;
    public boolean E0;
    public final ou5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final hn4 H;
    public int H0;
    public final hn4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final jn4 K;
    public boolean K0;
    public final int[] L;
    public final mu5 L0;
    public final Matrix M;
    public final co4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public tu9 Q;
    public ru9 R;
    public su9 S;
    public lu9 T;
    public fqb U;
    public pkc V;
    public ru5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final tu5 f;
    public final l79 f0;
    public l79 g0;
    public final int h;
    public l79 h0;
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
    public final qu5 w;
    public Bitmap w0;
    public final wt9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, tu5 tu5Var, stb stbVar, boolean z) {
        super(context);
        this.h = ygc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        final byte b = 0;
        this.L0 = new mu5(this, (byte) 0);
        this.M0 = new co4((Object) this, (byte) 9);
        this.f = tu5Var;
        this.n = tu5Var.getClassGuid();
        this.r = tu5Var.y();
        this.s = tu5Var.getFragmentView();
        setWillNotDraw(false);
        jn4 jn4Var = new jn4(context, null, this, null);
        this.K = jn4Var;
        jn4Var.o = 0.5f;
        jn4Var.n = jn4.f(0.5f);
        jn4Var.g();
        addView(jn4Var.b, tye.e(-1, -1, es7.D1));
        qu5 qu5Var = new qu5(this, context);
        this.w = qu5Var;
        wt9 wt9Var = new wt9(context);
        this.x = wt9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        pu5 pu5Var = new pu5(b, context, this);
        final byte b2 = 1;
        pu5Var.setOpaque(true);
        pu5Var.setClickable(true);
        pu5Var.setCameraDistance(ol.M(8000.0f));
        byte b3 = 6;
        pu5Var.setOutlineProvider(new fj(b3));
        pu5Var.setClipToOutline(true);
        this.E = pu5Var;
        frameLayout.addView(pu5Var, tye.e(-1, -1, es7.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        ou5 ou5Var = new ou5(this, context, paint);
        this.F = ou5Var;
        ou5Var.setOutlineProvider(new fj((byte) 5));
        ou5Var.setClipToOutline(true);
        frameLayout.addView(ou5Var, tye.e(-1, -1, es7.D1));
        wt9Var.addView(frameLayout, tye.d(-1, -1.0f, es7.D1, 14.0f, 14.0f, 14.0f, 14.0f));
        qu5Var.addView(wt9Var, tye.e(-1, -1, es7.D1));
        int i = ol.v;
        addView(qu5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(jn4Var.c, tye.e(-1, -1, es7.D1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(ol.M(6.0f), ol.M(6.0f), ol.M(6.0f), ol.M(6.0f));
        addView(linearLayout, tye.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        hn4 hn4Var = new hn4(context);
        this.H = hn4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        hn4Var.setScaleType(scaleType);
        hn4Var.setContentDescription(pf6.M0(2131754747, null));
        linearLayout.addView(hn4Var, tye.o(44, 44));
        hn4Var.setOnClickListener(new View.OnClickListener(this) { // from class: nu5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                su9 su9Var;
                lu9 lu9Var;
                su9 su9Var2;
                int i2;
                byte b4 = b;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        tu9 tu9Var = rVar.Q;
                        if (tu9Var != null && (su9Var = rVar.S) != null && (lu9Var = rVar.T) != null && su9Var.a == 3 && !su9Var.f && !rVar.q0) {
                            mu9 mu9Var = lu9Var.a;
                            mu9 mu9Var2 = mu9.a;
                            if (mu9Var == mu9Var2) {
                                mu9Var2 = mu9.b;
                            }
                            tu9Var.getClass();
                            tu9.v();
                            int i3 = tu9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (tu9Var.s != mu9Var2) {
                                    tu9Var.m.b("camera facing requested: " + tu9Var.s + " -> " + mu9Var2 + ", state=" + dn9.A(tu9Var.b0));
                                    tu9Var.s = mu9Var2;
                                    int i4 = tu9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        tu9Var.e();
                                        at9 at9Var = tu9Var.l;
                                        at9Var.E = mu9Var2;
                                        Handler handler = at9Var.n;
                                        if (!at9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new ap9(at9Var, mu9Var2, (byte) 6));
                                        }
                                        tu9Var.z = z2;
                                    }
                                    tu9Var.n();
                                    tu9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        tu9 tu9Var2 = rVar.Q;
                        if (tu9Var2 != null && (su9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !su9Var2.g;
                            at9 at9Var2 = tu9Var2.l;
                            tu9.v();
                            if (tu9Var2.b0 == 3 && !tu9Var2.z && (i2 = tu9Var2.c0) != 1) {
                                tu9Var2.x = z3;
                                if (i2 == 3) {
                                    tu9Var2.w(z3);
                                    at9Var2.S(false);
                                } else {
                                    tu9Var2.w(false);
                                    at9Var2.S(z3);
                                }
                                tu9Var2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        hn4 hn4Var2 = new hn4(context);
        this.I = hn4Var2;
        hn4Var2.setScaleType(scaleType);
        linearLayout.addView(hn4Var2, tye.o(44, 44));
        hn4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: nu5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                su9 su9Var;
                lu9 lu9Var;
                su9 su9Var2;
                int i2;
                byte b4 = b2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        tu9 tu9Var = rVar.Q;
                        if (tu9Var != null && (su9Var = rVar.S) != null && (lu9Var = rVar.T) != null && su9Var.a == 3 && !su9Var.f && !rVar.q0) {
                            mu9 mu9Var = lu9Var.a;
                            mu9 mu9Var2 = mu9.a;
                            if (mu9Var == mu9Var2) {
                                mu9Var2 = mu9.b;
                            }
                            tu9Var.getClass();
                            tu9.v();
                            int i3 = tu9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (tu9Var.s != mu9Var2) {
                                    tu9Var.m.b("camera facing requested: " + tu9Var.s + " -> " + mu9Var2 + ", state=" + dn9.A(tu9Var.b0));
                                    tu9Var.s = mu9Var2;
                                    int i4 = tu9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        tu9Var.e();
                                        at9 at9Var = tu9Var.l;
                                        at9Var.E = mu9Var2;
                                        Handler handler = at9Var.n;
                                        if (!at9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new ap9(at9Var, mu9Var2, (byte) 6));
                                        }
                                        tu9Var.z = z2;
                                    }
                                    tu9Var.n();
                                    tu9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        tu9 tu9Var2 = rVar.Q;
                        if (tu9Var2 != null && (su9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !su9Var2.g;
                            at9 at9Var2 = tu9Var2.l;
                            tu9.v();
                            if (tu9Var2.b0 == 3 && !tu9Var2.z && (i2 = tu9Var2.c0) != 1) {
                                tu9Var2.x = z3;
                                if (i2 == 3) {
                                    tu9Var2.w(z3);
                                    at9Var2.S(false);
                                } else {
                                    tu9Var2.w(false);
                                    at9Var2.S(z3);
                                }
                                tu9Var2.o();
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
        l79 l79Var = new l79(R.raw.roundcamera_flip, M, M);
        this.f0 = l79Var;
        l79Var.setCallback(hn4Var);
        l79Var.H(l79Var.e[0] - 1);
        hn4Var.setImageDrawable(l79Var);
        A();
        if (!z) {
            jn4Var.a(hn4Var);
            jn4Var.a(hn4Var2);
        } else if (stbVar != null && !stbVar.b()) {
            hn4Var.setInvert(0.6f);
            hn4Var2.setInvert(0.6f);
        }
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, tye.e(48, 48, 17));
        pu5Var.setOnTouchListener(new a7(this, b3));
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
        su9 su9Var;
        tu9 tu9Var = this.Q;
        if (tu9Var == null || (su9Var = this.S) == null) {
            return 0L;
        }
        return su9Var.a == 3 ? tu9Var.j() : su9Var.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingUiFrameClockActive(boolean z) {
        ns1 ns1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            mu5 mu5Var = this.L0;
            if (z) {
                yi2.d().a(30, mu5Var);
            } else {
                yi2.d().g(mu5Var);
            }
            if (this.d != z) {
                this.d = z;
                vu5 vu5Var = this.c;
                if (vu5Var == null || (ns1Var = ((bw1) ((if9) vu5Var).b).a0) == null) {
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
        jn4 jn4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            jn4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            jn4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        su9 su9Var = this.S;
        int i = this.P;
        hn4 hn4Var = this.I;
        if (su9Var == null || !su9Var.g) {
            if (this.g0 == null) {
                l79 l79Var = new l79(R.raw.roundcamera_flash_on, i, i);
                this.g0 = l79Var;
                l79Var.setCallback(hn4Var);
            }
            hn4Var.setImageDrawable(this.g0);
            return;
        }
        if (this.h0 == null) {
            l79 l79Var2 = new l79(R.raw.roundcamera_flash_off, i, i);
            this.h0 = l79Var2;
            l79Var2.setCallback(hn4Var);
        }
        hn4Var.setImageDrawable(this.h0);
    }

    public final void B() {
        ns1 ns1Var;
        su9 su9Var = this.S;
        if (su9Var != null) {
            long j = su9Var.d;
            if (su9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + su9Var.b) - su9Var.c);
                this.x0 = min;
                this.x.setProgress(min / j);
                vu5 vu5Var = this.c;
                if (vu5Var == null || (ns1Var = ((bw1) ((if9) vu5Var).b).a0) == null || !ns1Var.Y1) {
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
        su9 su9Var;
        pkc pkcVar;
        if (this.Q == null || (su9Var = this.S) == null || (pkcVar = this.V) == null) {
            return;
        }
        long j = su9Var.b;
        long max = Math.max(0L, pkcVar.a);
        long j2 = this.V.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        tu9 tu9Var = this.Q;
        tu9Var.getClass();
        tu9.v();
        if (tu9Var.b0 == 5) {
            long max2 = Math.max(0L, Math.min(tu9Var.J, max));
            long max3 = Math.max(max2, Math.min(tu9Var.J, j));
            if (max3 - max2 >= Math.min(800L, tu9Var.J)) {
                tu9Var.L = max2;
                tu9Var.M = max3;
                t84 t84Var = tu9Var.X;
                if (t84Var != null) {
                    t84Var.k1(max2);
                }
                tu9Var.d.getClass();
                tu9Var.o();
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        pu5 pu5Var = this.E;
        if (pu5Var.getWidth() > 0 && pu5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            pu5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / pu5Var.getWidth();
                float height = bitmap.getHeight() / pu5Var.getHeight();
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
        tu9 tu9Var;
        if (p() || (tu9Var = this.Q) == null || !tu9Var.a()) {
            return;
        }
        this.W = null;
        s(z ? 0 : 6);
        fqb fqbVar = this.U;
        if (fqbVar != null) {
            fqbVar.d(true);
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

    @Override // xu5
    public View getButtonsLayout() {
        return this.G;
    }

    @Override // xu5
    public uu5 getCameraContainer() {
        return this.w;
    }

    @Override // xu5
    public RectF getCameraRect() {
        pu5 pu5Var = this.E;
        int[] iArr = this.L;
        pu5Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], pu5Var.getWidth() + r2, pu5Var.getHeight() + iArr[1]);
    }

    @Override // xu5
    public View getMuteImageView() {
        return this.J;
    }

    @Override // xu5
    public Paint getPaint() {
        return this.x.getPaint();
    }

    @Override // xu5
    public TextureView getTextureView() {
        return this.E;
    }

    public final void h(float f, int i) {
        su9 su9Var;
        if (this.Q == null || (su9Var = this.S) == null || su9Var.a != 5) {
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
            tu9 tu9Var = this.Q;
            long j = (long) (f * this.S.b);
            tu9Var.getClass();
            tu9.v();
            if (tu9Var.b0 != 5 || tu9Var.X == null) {
                return;
            }
            long j2 = tu9Var.L;
            tu9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, tu9Var.M - 1), j)));
            tu9Var.d.getClass();
        }
    }

    public final pkc i(File file, long j, eqb eqbVar) {
        ou9 ou9Var;
        pkc pkcVar = new pkc();
        pkcVar.a = -1L;
        pkcVar.b = -1L;
        pkcVar.r = j;
        pkcVar.q = Math.max(1L, eqbVar == null ? file.length() : eqbVar.a);
        pkcVar.s = true;
        tu9 tu9Var = this.Q;
        pkcVar.n = (tu9Var == null || (ou9Var = tu9Var.v) == null) ? (byte) 30 : ou9Var.a;
        ru9 ru9Var = this.R;
        short s = ru9Var == null ? (short) 480 : ru9Var.a;
        pkcVar.h = s;
        pkcVar.k = s;
        pkcVar.i = s;
        pkcVar.l = s;
        pkcVar.o = file.getAbsolutePath();
        if (eqbVar != null) {
            pkcVar.w = eqbVar.b;
            pkcVar.x = eqbVar.c;
            pkcVar.y = eqbVar.d;
            pkcVar.z = eqbVar.e;
        }
        return pkcVar;
    }

    public final void j() {
        setRecordingUiFrameClockActive(false);
        g();
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.Q == null || !p()) {
            tu9 tu9Var = this.Q;
            if (tu9Var != null) {
                tu9Var.s();
                this.Q = null;
            }
        } else {
            this.b0 = true;
            this.Q.s();
        }
        fqb fqbVar = this.U;
        if (fqbVar != null && !this.b0) {
            fqbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.y().a0(false);
        x();
    }

    public final void k() {
        su9 su9Var;
        if (this.W == null || this.a0 || this.Q == null || (su9Var = this.S) == null) {
            return;
        }
        int i = su9Var.a;
        if (i == 5) {
            d();
        } else if (i != 3) {
            return;
        }
        tu9 tu9Var = this.Q;
        boolean z = this.l0;
        boolean z2 = !z;
        tu9Var.getClass();
        tu9.v();
        int i2 = tu9Var.b0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            tu9Var.m.b("finish requested: state=" + dn9.A(tu9Var.b0) + ", includeAudio=" + z2 + ", durationMs=" + tu9Var.j() + ", trim=" + tu9Var.L + ".." + tu9Var.M);
            tu9Var.C = z2;
            if (tu9Var.b0 == 3) {
                tu9Var.J = tu9Var.j();
                tu9Var.B = true;
                tu9Var.e();
                tu9Var.i.removeCallbacks(tu9Var.Y);
                tu9Var.x(7);
                boolean W = tu9Var.l.W();
                tu9Var.F = W;
                if (!W) {
                    tu9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                tu9Var.t();
                tu9Var.x(7);
                tu9Var.j.execute(new fu9(tu9Var, tu9Var.V, tu9Var.l() || z, tu9Var.W, z2, tu9Var.l() ? 1 : 2, tu9Var.U));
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
            this.d0.addUpdateListener(new lu5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        qu5 qu5Var = this.w;
        qu5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        qu5Var.setTranslationY(0.0f + this.y0);
        qu5Var.setImageReceiver(null);
        MediaController.y().d0();
    }

    public final void n(boolean z) {
        if (this.p0) {
            this.p0 = false;
            ou5 ou5Var = this.F;
            ou5Var.animate().cancel();
            if (z) {
                ou5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
            } else {
                ou5Var.setAlpha(0.0f);
            }
        }
    }

    public final void o() {
        if (this.o0) {
            this.o0 = false;
            ou5 ou5Var = this.F;
            ou5Var.invalidate();
            ou5Var.animate().cancel();
            ou5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            qu5 qu5Var = this.w;
            qu5Var.getLayoutParams().width = ol.M(28.0f) + i3;
            qu5Var.getLayoutParams().height = ol.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - ol.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        jn4 jn4Var = this.K;
        jn4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        jn4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return motionEvent.getAction() != 0 || motionEvent.getY() <= ((float) (getMeasuredHeight() - getPaddingBottom()));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        tu9 tu9Var;
        su9 su9Var;
        super.onWindowVisibilityChanged(i);
        if (i == 0 || (tu9Var = this.Q) == null || (su9Var = this.S) == null) {
            return;
        }
        if (su9Var.a == 3) {
            r();
        } else if (su9Var.e) {
            tu9Var.p();
        }
    }

    public final boolean p() {
        tu9 tu9Var;
        if (this.W == null || !this.a0 || (tu9Var = this.Q) == null) {
            return false;
        }
        tu9.v();
        int i = tu9Var.b0;
        new su9(i, tu9Var.J, tu9Var.K, tu9Var.r, tu9Var.A, tu9Var.z, tu9Var.x);
        return i == 7;
    }

    public final void q() {
        if (this.q0 && this.t0 && this.r0 && this.s0) {
            this.q0 = false;
            ve4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        su9 su9Var;
        if (this.Q == null || (su9Var = this.S) == null || su9Var.a != 3) {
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
        es7.f(this.h).k(es7.n2, Integer.valueOf(this.n), Integer.valueOf(i));
    }

    @Override // xu5
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // xu5
    public void setIsMessageTransition(boolean z) {
        this.w.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.G.setAlpha(0.0f);
        qu5 qu5Var = this.w;
        qu5Var.setAlpha(0.0f);
        qu5Var.setScaleX(0.1f);
        qu5Var.setScaleY(0.1f);
        qu5Var.setTranslationX(0.0f);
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
            ve4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        pu5 pu5Var = this.E;
        if (!pu5Var.isAvailable() || (bitmap = pu5Var.getBitmap(es7.J2, es7.J2)) == null) {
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
                es7.f(this.h).k(es7.s2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                f(false);
                return;
            }
            if (this.S.a == 3) {
                s(5);
            }
            this.j0 = false;
            this.W = new ru5(i2, i3, j, j2, z);
            k();
        }
    }

    public final void v() {
        if (this.Q != null) {
            return;
        }
        setVisibility(0);
        this.x.getPaint().setAlpha(es7.d4);
        this.m0 = false;
        this.l0 = false;
        this.W = null;
        this.a0 = false;
        this.i0 = false;
        this.k0 = false;
        this.x0 = 0L;
        this.x.setProgress(0.0f);
        ou5 ou5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                ou5Var.setImageBitmap(bitmap);
            } else {
                ou5Var.setImageResource(R.drawable.icplaceholder);
            }
            this.o0 = true;
            ou5Var.animate().cancel();
            ou5Var.setAlpha(1.0f);
            ou5Var.invalidate();
        }
        this.U = new fqb(this.h, this.r);
        this.R = (ru9) lod.d.a();
        ku9 ku9Var = new ku9(getContext(), this.E);
        ku9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        ku9Var.d = (mu9) lod.i.a();
        ku9Var.e = this.R;
        ku9Var.h = lod.g.a();
        ku9Var.f = (nu9) lod.e.a();
        ku9Var.g = (ou9) lod.f.a();
        fn0 fn0Var = lod.h;
        fn0Var.a();
        ku9Var.i = fn0Var.e;
        ku9Var.j = this.r;
        co4 co4Var = this.M0;
        ku9Var.k = co4Var;
        fqb fqbVar = this.U;
        ku9Var.l = fqbVar;
        ku9Var.m = new o35((Object) this, (byte) 13);
        if (ku9Var.d == null) {
            knb.g("Initial camera is required");
            return;
        }
        if (ku9Var.e == null) {
            knb.g("Output resolution is required");
            return;
        }
        if (ku9Var.h <= 0) {
            knb.g("Video bitrate is required");
            return;
        }
        if (ku9Var.f == null) {
            knb.g("Camera resolution is required");
            return;
        }
        if (ku9Var.g == null) {
            knb.g("Frame rate is required");
            return;
        }
        if (co4Var == null) {
            knb.g("Session listener is required");
            return;
        }
        if (fqbVar == null) {
            knb.g("Output listener is required");
            return;
        }
        this.Q = new tu9(ku9Var);
        MediaController.y().a0(true);
        tu9 tu9Var = this.Q;
        tu9Var.getClass();
        tu9.v();
        if (tu9Var.b0 == 1) {
            try {
                tu9Var.m.b("start requested");
                tu9Var.c(true);
                tu9Var.x(2);
                tu9Var.l.V(tu9Var.V, 0L, tu9Var.s);
            } catch (Exception e) {
                tu9Var.h(e);
            }
        }
        w(true);
    }

    public final void w(boolean z) {
        float f;
        float f2;
        su5 su5Var = this.a;
        if (su5Var != null) {
            ((fm1) su5Var).b.vd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.y().q0(z);
        qu5 qu5Var = this.w;
        if (z && !this.n0) {
            qu5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            qu5Var.setTranslationY(measuredHeight + this.y0);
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
        ofFloat.addUpdateListener(new lu5(this, (byte) 0));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        LinearLayout linearLayout = this.G;
        Property property = View.ALPHA;
        byte b = 5;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property, fArr), ObjectAnimator.ofFloat(qu5Var, (Property<qu5, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(qu5Var, (Property<qu5, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(qu5Var, (Property<qu5, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(qu5Var, (Property<qu5, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.J, (Property<ImageView, Float>) property, (this.l0 && z) ? 1.0f : 0.0f), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (z) {
            setTranslationX(0.0f);
        } else {
            this.c0.addListener(new ae5(this, b));
        }
        this.c0.start();
    }

    public final void x() {
        if (this.F0) {
            this.F0 = false;
            es7.e().k(es7.k1, 512);
        }
    }

    public final void y() {
        su9 su9Var;
        tu9 tu9Var = this.Q;
        if (tu9Var == null || (su9Var = this.S) == null) {
            return;
        }
        int i = su9Var.a;
        if (i == 3) {
            r();
            return;
        }
        if (i == 5) {
            tu9.v();
            if (tu9Var.b0 != 5 || tu9Var.M - tu9Var.L >= tu9Var.r) {
                return;
            }
            tu9Var.R++;
            tu9Var.E = false;
            tu9Var.m.b("resume requested: trim=" + tu9Var.L + ".." + tu9Var.M + ", sourceDurationMs=" + tu9Var.J);
            tu9Var.t();
            tu9Var.x(6);
            tu9Var.j.execute(new ze7((Object) tu9Var, tu9Var.l(), (Object) tu9Var.V, (Object) tu9Var.U, (Object) tu9Var.W, (byte) 18));
            this.V = null;
            this.j0 = true;
            this.k0 = false;
        }
    }

    public final void z() {
        lu9 lu9Var;
        su9 su9Var = this.S;
        boolean z = false;
        boolean z2 = (su9Var == null || su9Var.a != 3 || su9Var.f || this.q0) ? false : true;
        this.H.setEnabled(z2);
        if (z2 && (lu9Var = this.T) != null && lu9Var.b != 1) {
            z = true;
        }
        this.I.setEnabled(z);
        A();
    }
}
