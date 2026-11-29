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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r extends xs5 {
    public static final /* synthetic */ int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final ps5 E;
    public boolean E0;
    public final os5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final tl4 H;
    public int H0;
    public final tl4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final vl4 K;
    public boolean K0;
    public final int[] L;
    public final ms5 L0;
    public final Matrix M;
    public final dj4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public bs9 Q;
    public zr9 R;
    public as9 S;
    public tr9 T;
    public inb U;
    public qhc V;
    public rs5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final ts5 f;
    public final q49 f0;
    public q49 g0;
    public final int h;
    public q49 h0;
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
    public final qs5 w;
    public Bitmap w0;
    public final er9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, ts5 ts5Var, wqb wqbVar, boolean z) {
        super(context);
        this.h = aec.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        final byte b = 0;
        this.L0 = new ms5(this, (byte) 0);
        this.M0 = new dj4((Object) this, (byte) 9);
        this.f = ts5Var;
        this.n = ts5Var.getClassGuid();
        this.r = ts5Var.x();
        this.s = ts5Var.getFragmentView();
        setWillNotDraw(false);
        vl4 vl4Var = new vl4(context, null, this, null);
        this.K = vl4Var;
        vl4Var.o = 0.5f;
        vl4Var.n = vl4.f(0.5f);
        vl4Var.g();
        addView(vl4Var.b, dve.e(-1, -1, op7.D1));
        qs5 qs5Var = new qs5(this, context);
        this.w = qs5Var;
        er9 er9Var = new er9(context);
        this.x = er9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        ps5 ps5Var = new ps5(b, context, this);
        final byte b2 = 1;
        ps5Var.setOpaque(true);
        ps5Var.setClickable(true);
        ps5Var.setCameraDistance(hm.L(8000.0f));
        byte b3 = 6;
        ps5Var.setOutlineProvider(new yj(b3));
        ps5Var.setClipToOutline(true);
        this.E = ps5Var;
        frameLayout.addView(ps5Var, dve.e(-1, -1, op7.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        os5 os5Var = new os5(this, context, paint);
        this.F = os5Var;
        os5Var.setOutlineProvider(new yj((byte) 5));
        os5Var.setClipToOutline(true);
        frameLayout.addView(os5Var, dve.e(-1, -1, op7.D1));
        er9Var.addView(frameLayout, dve.d(-1, -1.0f, op7.D1, 14.0f, 14.0f, 14.0f, 14.0f));
        qs5Var.addView(er9Var, dve.e(-1, -1, op7.D1));
        int i = hm.v;
        addView(qs5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(vl4Var.c, dve.e(-1, -1, op7.D1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(hm.L(6.0f), hm.L(6.0f), hm.L(6.0f), hm.L(6.0f));
        addView(linearLayout, dve.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        tl4 tl4Var = new tl4(context);
        this.H = tl4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        tl4Var.setScaleType(scaleType);
        tl4Var.setContentDescription(nd6.M0(2131754747, null));
        linearLayout.addView(tl4Var, dve.o(44, 44));
        tl4Var.setOnClickListener(new View.OnClickListener(this) { // from class: ns5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                as9 as9Var;
                tr9 tr9Var;
                as9 as9Var2;
                int i2;
                byte b4 = b;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        bs9 bs9Var = rVar.Q;
                        if (bs9Var != null && (as9Var = rVar.S) != null && (tr9Var = rVar.T) != null && as9Var.a == 3 && !as9Var.f && !rVar.q0) {
                            ur9 ur9Var = tr9Var.a;
                            ur9 ur9Var2 = ur9.a;
                            if (ur9Var == ur9Var2) {
                                ur9Var2 = ur9.b;
                            }
                            bs9Var.getClass();
                            bs9.v();
                            int i3 = bs9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (bs9Var.s != ur9Var2) {
                                    bs9Var.m.b("camera facing requested: " + bs9Var.s + " -> " + ur9Var2 + ", state=" + mk9.A(bs9Var.b0));
                                    bs9Var.s = ur9Var2;
                                    int i4 = bs9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        bs9Var.e();
                                        iq9 iq9Var = bs9Var.l;
                                        iq9Var.E = ur9Var2;
                                        Handler handler = iq9Var.n;
                                        if (!iq9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new op9(iq9Var, ur9Var2, (byte) 2));
                                        }
                                        bs9Var.z = z2;
                                    }
                                    bs9Var.n();
                                    bs9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        bs9 bs9Var2 = rVar.Q;
                        if (bs9Var2 != null && (as9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !as9Var2.g;
                            iq9 iq9Var2 = bs9Var2.l;
                            bs9.v();
                            if (bs9Var2.b0 == 3 && !bs9Var2.z && (i2 = bs9Var2.c0) != 1) {
                                bs9Var2.x = z3;
                                if (i2 == 3) {
                                    bs9Var2.w(z3);
                                    iq9Var2.S(false);
                                } else {
                                    bs9Var2.w(false);
                                    iq9Var2.S(z3);
                                }
                                bs9Var2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        tl4 tl4Var2 = new tl4(context);
        this.I = tl4Var2;
        tl4Var2.setScaleType(scaleType);
        linearLayout.addView(tl4Var2, dve.o(44, 44));
        tl4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ns5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                as9 as9Var;
                tr9 tr9Var;
                as9 as9Var2;
                int i2;
                byte b4 = b2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        bs9 bs9Var = rVar.Q;
                        if (bs9Var != null && (as9Var = rVar.S) != null && (tr9Var = rVar.T) != null && as9Var.a == 3 && !as9Var.f && !rVar.q0) {
                            ur9 ur9Var = tr9Var.a;
                            ur9 ur9Var2 = ur9.a;
                            if (ur9Var == ur9Var2) {
                                ur9Var2 = ur9.b;
                            }
                            bs9Var.getClass();
                            bs9.v();
                            int i3 = bs9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (bs9Var.s != ur9Var2) {
                                    bs9Var.m.b("camera facing requested: " + bs9Var.s + " -> " + ur9Var2 + ", state=" + mk9.A(bs9Var.b0));
                                    bs9Var.s = ur9Var2;
                                    int i4 = bs9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        bs9Var.e();
                                        iq9 iq9Var = bs9Var.l;
                                        iq9Var.E = ur9Var2;
                                        Handler handler = iq9Var.n;
                                        if (!iq9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new op9(iq9Var, ur9Var2, (byte) 2));
                                        }
                                        bs9Var.z = z2;
                                    }
                                    bs9Var.n();
                                    bs9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        bs9 bs9Var2 = rVar.Q;
                        if (bs9Var2 != null && (as9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !as9Var2.g;
                            iq9 iq9Var2 = bs9Var2.l;
                            bs9.v();
                            if (bs9Var2.b0 == 3 && !bs9Var2.z && (i2 = bs9Var2.c0) != 1) {
                                bs9Var2.x = z3;
                                if (i2 == 3) {
                                    bs9Var2.w(z3);
                                    iq9Var2.S(false);
                                } else {
                                    bs9Var2.w(false);
                                    iq9Var2.S(z3);
                                }
                                bs9Var2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        int L = hm.L(z ? 24.0f : 28.0f);
        this.P = L;
        q49 q49Var = new q49(R.raw.roundcamera_flip, L, L);
        this.f0 = q49Var;
        q49Var.setCallback(tl4Var);
        q49Var.H(q49Var.e[0] - 1);
        tl4Var.setImageDrawable(q49Var);
        A();
        if (!z) {
            vl4Var.a(tl4Var);
            vl4Var.a(tl4Var2);
        } else if (wqbVar != null && !wqbVar.a()) {
            tl4Var.setInvert(0.6f);
            tl4Var2.setInvert(0.6f);
        }
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, dve.e(48, 48, 17));
        ps5Var.setOnTouchListener(new a7(this, b3));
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
        as9 as9Var;
        bs9 bs9Var = this.Q;
        if (bs9Var == null || (as9Var = this.S) == null) {
            return 0L;
        }
        return as9Var.a == 3 ? bs9Var.j() : as9Var.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingUiFrameClockActive(boolean z) {
        ns1 ns1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            ms5 ms5Var = this.L0;
            if (z) {
                qi2.d().a(30, ms5Var);
            } else {
                qi2.d().g(ms5Var);
            }
            if (this.d != z) {
                this.d = z;
                vs5 vs5Var = this.c;
                if (vs5Var == null || (ns1Var = ((zv1) ((rk6) vs5Var).b).a0) == null) {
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
            parentActivity = hm.W(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        vl4 vl4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            vl4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            vl4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        as9 as9Var = this.S;
        int i = this.P;
        tl4 tl4Var = this.I;
        if (as9Var == null || !as9Var.g) {
            if (this.g0 == null) {
                q49 q49Var = new q49(R.raw.roundcamera_flash_on, i, i);
                this.g0 = q49Var;
                q49Var.setCallback(tl4Var);
            }
            tl4Var.setImageDrawable(this.g0);
            return;
        }
        if (this.h0 == null) {
            q49 q49Var2 = new q49(R.raw.roundcamera_flash_off, i, i);
            this.h0 = q49Var2;
            q49Var2.setCallback(tl4Var);
        }
        tl4Var.setImageDrawable(this.h0);
    }

    public final void B() {
        ns1 ns1Var;
        as9 as9Var = this.S;
        if (as9Var != null) {
            long j = as9Var.d;
            if (as9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + as9Var.b) - as9Var.c);
                this.x0 = min;
                this.x.setProgress(min / j);
                vs5 vs5Var = this.c;
                if (vs5Var == null || (ns1Var = ((zv1) ((rk6) vs5Var).b).a0) == null || !ns1Var.Y1) {
                    return;
                }
                ns1Var.X1 = min;
                d02 d02Var = ns1Var.Z0;
                if (d02Var != null && d02Var.r) {
                    d02Var.h = min;
                    d02Var.invalidate();
                }
                zz1 zz1Var = ns1Var.a2;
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
                ChatActivityEnterView.SlideTextView slideTextView = ns1Var.Z1;
                if (slideTextView == null || !slideTextView.H || slideTextView.n == 1.0f) {
                    return;
                }
                slideTextView.invalidate();
            }
        }
    }

    public final void d() {
        as9 as9Var;
        qhc qhcVar;
        if (this.Q == null || (as9Var = this.S) == null || (qhcVar = this.V) == null) {
            return;
        }
        long j = as9Var.b;
        long max = Math.max(0L, qhcVar.a);
        long j2 = this.V.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        bs9 bs9Var = this.Q;
        bs9Var.getClass();
        bs9.v();
        if (bs9Var.b0 == 5) {
            long max2 = Math.max(0L, Math.min(bs9Var.J, max));
            long max3 = Math.max(max2, Math.min(bs9Var.J, j));
            if (max3 - max2 >= Math.min(800L, bs9Var.J)) {
                bs9Var.L = max2;
                bs9Var.M = max3;
                v74 v74Var = bs9Var.X;
                if (v74Var != null) {
                    v74Var.k1(max2);
                }
                bs9Var.d.getClass();
                bs9Var.o();
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        ps5 ps5Var = this.E;
        if (ps5Var.getWidth() > 0 && ps5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            ps5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / ps5Var.getWidth();
                float height = bitmap.getHeight() / ps5Var.getHeight();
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
        bs9 bs9Var;
        if (p() || (bs9Var = this.Q) == null || !bs9Var.a()) {
            return;
        }
        this.W = null;
        s(z ? 0 : 6);
        inb inbVar = this.U;
        if (inbVar != null) {
            inbVar.d(true);
        }
        this.U = null;
        MediaController.z().b0(false);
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

    @Override // xs5
    public View getButtonsLayout() {
        return this.G;
    }

    @Override // xs5
    public us5 getCameraContainer() {
        return this.w;
    }

    @Override // xs5
    public RectF getCameraRect() {
        ps5 ps5Var = this.E;
        int[] iArr = this.L;
        ps5Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], ps5Var.getWidth() + r2, ps5Var.getHeight() + iArr[1]);
    }

    @Override // xs5
    public View getMuteImageView() {
        return this.J;
    }

    @Override // xs5
    public Paint getPaint() {
        return this.x.getPaint();
    }

    @Override // xs5
    public TextureView getTextureView() {
        return this.E;
    }

    public final void h(float f, int i) {
        as9 as9Var;
        if (this.Q == null || (as9Var = this.S) == null || as9Var.a != 5) {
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
            bs9 bs9Var = this.Q;
            long j = (long) (f * this.S.b);
            bs9Var.getClass();
            bs9.v();
            if (bs9Var.b0 != 5 || bs9Var.X == null) {
                return;
            }
            long j2 = bs9Var.L;
            bs9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, bs9Var.M - 1), j)));
            bs9Var.d.getClass();
        }
    }

    public final qhc i(File file, long j, hnb hnbVar) {
        wr9 wr9Var;
        qhc qhcVar = new qhc();
        qhcVar.a = -1L;
        qhcVar.b = -1L;
        qhcVar.r = j;
        qhcVar.q = Math.max(1L, hnbVar == null ? file.length() : hnbVar.a);
        qhcVar.s = true;
        bs9 bs9Var = this.Q;
        qhcVar.n = (bs9Var == null || (wr9Var = bs9Var.v) == null) ? (byte) 30 : wr9Var.a;
        zr9 zr9Var = this.R;
        short s = zr9Var == null ? (short) 480 : zr9Var.a;
        qhcVar.h = s;
        qhcVar.k = s;
        qhcVar.i = s;
        qhcVar.l = s;
        qhcVar.o = file.getAbsolutePath();
        if (hnbVar != null) {
            qhcVar.w = hnbVar.b;
            qhcVar.x = hnbVar.c;
            qhcVar.y = hnbVar.d;
            qhcVar.z = hnbVar.e;
        }
        return qhcVar;
    }

    public final void j() {
        setRecordingUiFrameClockActive(false);
        g();
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.Q == null || !p()) {
            bs9 bs9Var = this.Q;
            if (bs9Var != null) {
                bs9Var.s();
                this.Q = null;
            }
        } else {
            this.b0 = true;
            this.Q.s();
        }
        inb inbVar = this.U;
        if (inbVar != null && !this.b0) {
            inbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.z().b0(false);
        x();
    }

    public final void k() {
        as9 as9Var;
        if (this.W == null || this.a0 || this.Q == null || (as9Var = this.S) == null) {
            return;
        }
        int i = as9Var.a;
        if (i == 5) {
            d();
        } else if (i != 3) {
            return;
        }
        bs9 bs9Var = this.Q;
        boolean z = this.l0;
        boolean z2 = !z;
        bs9Var.getClass();
        bs9.v();
        int i2 = bs9Var.b0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            bs9Var.m.b("finish requested: state=" + mk9.A(bs9Var.b0) + ", includeAudio=" + z2 + ", durationMs=" + bs9Var.j() + ", trim=" + bs9Var.L + ".." + bs9Var.M);
            bs9Var.C = z2;
            if (bs9Var.b0 == 3) {
                bs9Var.J = bs9Var.j();
                bs9Var.B = true;
                bs9Var.e();
                bs9Var.i.removeCallbacks(bs9Var.Y);
                bs9Var.x(7);
                boolean W = bs9Var.l.W();
                bs9Var.F = W;
                if (!W) {
                    bs9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                bs9Var.t();
                bs9Var.x(7);
                bs9Var.j.execute(new nr9(bs9Var, bs9Var.V, bs9Var.l() || z, bs9Var.W, z2, bs9Var.l() ? 1 : 2, bs9Var.U));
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
            this.d0.addUpdateListener(new ls5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        qs5 qs5Var = this.w;
        qs5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        qs5Var.setTranslationY(0.0f + this.y0);
        qs5Var.setImageReceiver(null);
        MediaController.z().e0();
    }

    public final void n(boolean z) {
        if (this.p0) {
            this.p0 = false;
            os5 os5Var = this.F;
            os5Var.animate().cancel();
            if (z) {
                os5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
            } else {
                os5Var.setAlpha(0.0f);
            }
        }
    }

    public final void o() {
        if (this.o0) {
            this.o0 = false;
            os5 os5Var = this.F;
            os5Var.invalidate();
            os5Var.animate().cancel();
            os5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
        int i3 = ((float) (View.MeasureSpec.getSize(i2) - getPaddingBottom())) > ((float) View.MeasureSpec.getSize(i)) * 1.3f ? hm.v : hm.u;
        if (this.H0 != i3) {
            this.H0 = i3;
            qs5 qs5Var = this.w;
            qs5Var.getLayoutParams().width = hm.L(28.0f) + i3;
            qs5Var.getLayoutParams().height = hm.L(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - hm.L(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        vl4 vl4Var = this.K;
        vl4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        vl4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return motionEvent.getAction() != 0 || motionEvent.getY() <= ((float) (getMeasuredHeight() - getPaddingBottom()));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        bs9 bs9Var;
        as9 as9Var;
        super.onWindowVisibilityChanged(i);
        if (i == 0 || (bs9Var = this.Q) == null || (as9Var = this.S) == null) {
            return;
        }
        if (as9Var.a == 3) {
            r();
        } else if (as9Var.e) {
            bs9Var.p();
        }
    }

    public final boolean p() {
        bs9 bs9Var;
        if (this.W == null || !this.a0 || (bs9Var = this.Q) == null) {
            return false;
        }
        bs9.v();
        int i = bs9Var.b0;
        new as9(i, bs9Var.J, bs9Var.K, bs9Var.r, bs9Var.A, bs9Var.z, bs9Var.x);
        return i == 7;
    }

    public final void q() {
        if (this.q0 && this.t0 && this.r0 && this.s0) {
            this.q0 = false;
            fd4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        as9 as9Var;
        if (this.Q == null || (as9Var = this.S) == null || as9Var.a != 3) {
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
        op7.f(this.h).k(op7.n2, Integer.valueOf(this.n), Integer.valueOf(i));
    }

    @Override // xs5
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // xs5
    public void setIsMessageTransition(boolean z) {
        this.w.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.G.setAlpha(0.0f);
        qs5 qs5Var = this.w;
        qs5Var.setAlpha(0.0f);
        qs5Var.setScaleX(0.1f);
        qs5Var.setScaleY(0.1f);
        qs5Var.setTranslationX(0.0f);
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
            fd4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        ps5 ps5Var = this.E;
        if (!ps5Var.isAvailable() || (bitmap = ps5Var.getBitmap(op7.J2, op7.J2)) == null) {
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
                op7.f(this.h).k(op7.s2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                f(false);
                return;
            }
            if (this.S.a == 3) {
                s(5);
            }
            this.j0 = false;
            this.W = new rs5(i2, i3, j, j2, z);
            k();
        }
    }

    public final void v() {
        if (this.Q != null) {
            return;
        }
        setVisibility(0);
        this.x.getPaint().setAlpha(op7.d4);
        this.m0 = false;
        this.l0 = false;
        this.W = null;
        this.a0 = false;
        this.i0 = false;
        this.k0 = false;
        this.x0 = 0L;
        this.x.setProgress(0.0f);
        os5 os5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                os5Var.setImageBitmap(bitmap);
            } else {
                os5Var.setImageResource(R.drawable.icplaceholder);
            }
            this.o0 = true;
            os5Var.animate().cancel();
            os5Var.setAlpha(1.0f);
            os5Var.invalidate();
        }
        this.U = new inb(this.h, this.r);
        this.R = (zr9) zkd.d.a();
        sr9 sr9Var = new sr9(getContext(), this.E);
        sr9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        sr9Var.d = (ur9) zkd.i.a();
        sr9Var.e = this.R;
        sr9Var.h = zkd.g.a();
        sr9Var.f = (vr9) zkd.e.a();
        sr9Var.g = (wr9) zkd.f.a();
        in0 in0Var = zkd.h;
        in0Var.a();
        sr9Var.i = in0Var.e;
        sr9Var.j = this.r;
        dj4 dj4Var = this.M0;
        sr9Var.k = dj4Var;
        inb inbVar = this.U;
        sr9Var.l = inbVar;
        sr9Var.m = new ux4((Object) this, (byte) 16);
        if (sr9Var.d == null) {
            okb.g("Initial camera is required");
            return;
        }
        if (sr9Var.e == null) {
            okb.g("Output resolution is required");
            return;
        }
        if (sr9Var.h <= 0) {
            okb.g("Video bitrate is required");
            return;
        }
        if (sr9Var.f == null) {
            okb.g("Camera resolution is required");
            return;
        }
        if (sr9Var.g == null) {
            okb.g("Frame rate is required");
            return;
        }
        if (dj4Var == null) {
            okb.g("Session listener is required");
            return;
        }
        if (inbVar == null) {
            okb.g("Output listener is required");
            return;
        }
        this.Q = new bs9(sr9Var);
        MediaController.z().b0(true);
        bs9 bs9Var = this.Q;
        bs9Var.getClass();
        bs9.v();
        if (bs9Var.b0 == 1) {
            try {
                bs9Var.m.b("start requested");
                bs9Var.c(true);
                bs9Var.x(2);
                bs9Var.l.V(bs9Var.V, 0L, bs9Var.s);
            } catch (Exception e) {
                bs9Var.h(e);
            }
        }
        w(true);
    }

    public final void w(boolean z) {
        float f;
        float f2;
        ss5 ss5Var = this.a;
        if (ss5Var != null) {
            ((em1) ss5Var).b.ud.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.z().r0(z);
        qs5 qs5Var = this.w;
        if (z && !this.n0) {
            qs5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            qs5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        float L = (z || Math.max(getCurrentDurationMs(), this.x0) <= 300) ? 0.0f : hm.L(24.0f) - (getMeasuredWidth() * 0.5f);
        if (z) {
            f2 = 0.0f;
            f = 1.0f;
        } else {
            f = 0.0f;
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new ls5(this, (byte) 0));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        LinearLayout linearLayout = this.G;
        Property property = View.ALPHA;
        byte b = 5;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property, fArr), ObjectAnimator.ofFloat(qs5Var, (Property<qs5, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(qs5Var, (Property<qs5, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(qs5Var, (Property<qs5, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(qs5Var, (Property<qs5, Float>) View.TRANSLATION_X, L), ObjectAnimator.ofFloat(this.J, (Property<ImageView, Float>) property, (this.l0 && z) ? 1.0f : 0.0f), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (z) {
            setTranslationX(0.0f);
        } else {
            this.c0.addListener(new zb5(this, b));
        }
        this.c0.start();
    }

    public final void x() {
        if (this.F0) {
            this.F0 = false;
            op7.e().k(op7.k1, 512);
        }
    }

    public final void y() {
        as9 as9Var;
        bs9 bs9Var = this.Q;
        if (bs9Var == null || (as9Var = this.S) == null) {
            return;
        }
        int i = as9Var.a;
        if (i == 3) {
            r();
            return;
        }
        if (i == 5) {
            bs9.v();
            if (bs9Var.b0 != 5 || bs9Var.M - bs9Var.L >= bs9Var.r) {
                return;
            }
            bs9Var.R++;
            bs9Var.E = false;
            bs9Var.m.b("resume requested: trim=" + bs9Var.L + ".." + bs9Var.M + ", sourceDurationMs=" + bs9Var.J);
            bs9Var.t();
            bs9Var.x(6);
            bs9Var.j.execute(new zc7((Object) bs9Var, bs9Var.l(), (Object) bs9Var.V, (Object) bs9Var.U, (Object) bs9Var.W, (byte) 18));
            this.V = null;
            this.j0 = true;
            this.k0 = false;
        }
    }

    public final void z() {
        tr9 tr9Var;
        as9 as9Var = this.S;
        boolean z = false;
        boolean z2 = (as9Var == null || as9Var.a != 3 || as9Var.f || this.q0) ? false : true;
        this.H.setEnabled(z2);
        if (z2 && (tr9Var = this.T) != null && tr9Var.b != 1) {
            z = true;
        }
        this.I.setEnabled(z);
        A();
    }
}
