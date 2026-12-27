// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.OvershootInterpolator;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Stack;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ul3 extends ai0 implements sob, ypd {
    public boolean A0;
    public boolean A1;
    public boolean A2;
    public boolean A3;
    public int A4;
    public boolean B0;
    public qi9 B1;
    public int B2;
    public float B3;
    public int B4;
    public boolean C0;
    public boolean C1;
    public int C2;
    public boolean C3;
    public float C4;
    public boolean D0;
    public boolean D1;
    public StaticLayout D2;
    public boolean D3;
    public boolean D4;
    public boolean E0;
    public float E1;
    public boolean E2;
    public boolean E3;
    public ValueAnimator E4;
    public float F0;
    public float F1;
    public float F2;
    public boolean F3;
    public long F4;
    public qn0 G0;
    public float G1;
    public boolean G2;
    public int G3;
    public int G4;
    public boolean H;
    public boolean H0;
    public boolean H1;
    public boolean H2;
    public int H3;
    public final yp3 H4;
    public boolean I;
    public final int I0;
    public final o71 I1;
    public Paint I2;
    public int I3;
    public StaticLayout I4;
    public dwa J;
    public pl3 J0;
    public final Paint J1;
    public Paint J2;
    public float J3;
    public int J4;
    public byte K;
    public long K0;
    public final RectF K1;
    public boolean K2;
    public boolean K3;
    public int K4;
    public byte L;
    public String L0;
    public vmd L1;
    public int L2;
    public boolean L3;
    public int L4;
    public byte M;
    public int M0;
    public boolean M1;
    public int M2;
    public int M3;
    public final rl3 M4;
    public byte N;
    public long N0;
    public dq3 N1;
    public int N2;
    public LayerDrawable N3;
    public final bqd N4;
    public final byte O;
    public String O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public final byte P;
    public int P0;
    public int P1;
    public int P2;
    public boolean P3;
    public byte P4;
    public TLRPC.TL_forumTopic Q;
    public boolean Q0;
    public int Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public boolean R;
    public boolean R0;
    public String R1;
    public StaticLayout R2;
    public int R3;
    public tl3 R4;
    public boolean S;
    public boolean S0;
    public int S1;
    public int S2;
    public int S3;
    public GradientDrawable S4;
    public boolean T;
    public boolean T0;
    public qi9 T1;
    public boolean T2;
    public int T3;
    public int T4;
    public boolean U;
    public int U0;
    public int U1;
    public boolean U2;
    public int U3;
    public int U4;
    public Paint V;
    public int V0;
    public boolean V1;
    public boolean V2;
    public boolean V3;
    public Paint V4;
    public Paint W;
    public boolean W0;
    public Paint W1;
    public boolean W2;
    public final bp0 W3;
    public z09 W4;
    public int X0;
    public final boolean[] X1;
    public int X2;
    public ValueAnimator X3;
    public Drawable X4;
    public int Y0;
    public final ImageReceiver[] Y1;
    public int Y2;
    public ValueAnimator Y3;
    public int Y4;
    public int Z0;
    public final h5a[] Z1;
    public int Z2;
    public float Z3;
    public Drawable Z4;
    public float a0;
    public boolean a1;
    public final boolean[] a2;
    public int a3;
    public float a4;
    public Drawable a5;
    public boolean b0;
    public int b1;
    public final boolean[] b2;
    public int b3;
    public StaticLayout b4;
    public ColorFilter[] b5;
    public boolean c0;
    public boolean c1;
    public final ImageReceiver c2;
    public int c3;
    public StaticLayout c4;
    public int[] c5;
    public TextPaint d0;
    public boolean d1;
    public vn8 d2;
    public int d3;
    public StaticLayout d4;
    public Runnable d5;
    public boolean e;
    public Paint e0;
    public boolean e1;
    public final je0 e2;
    public int e3;
    public StaticLayout e4;
    public final boolean f;
    public wd1 f0;
    public float f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public ql3 g0;
    public boolean g1;
    public float g2;
    public int g3;
    public boolean g4;
    public float h;
    public boolean h0;
    public boolean h1;
    public final ol3 h2;
    public int h3;
    public boolean h4;
    public boolean i0;
    public hh7 i1;
    public ue9 i2;
    public StaticLayout i3;
    public int i4;
    public boolean j0;
    public ArrayList j1;
    public TLRPC.User j2;
    public StaticLayout j3;
    public int j4;
    public Drawable[] k0;
    public boolean k1;
    public TLRPC.Chat k2;
    public int k3;
    public int k4;
    public float l0;
    public CharSequence l1;
    public TLRPC.EncryptedChat l2;
    public StaticLayout l3;
    public int l4;
    public boolean m0;
    public int m1;
    public CharSequence m2;
    public final Stack m3;
    public StaticLayout m4;
    public boolean n;
    public boolean n0;
    public int n1;
    public int n2;
    public final ArrayList n3;
    public boolean n4;
    public int o0;
    public int o1;
    public boolean o2;
    public final Stack o3;
    public boolean o4;
    public float p0;
    public boolean p1;
    public TLRPC.DraftMessage p2;
    public final ArrayList p3;
    public boolean p4;
    public ivd q0;
    public boolean q1;
    public final go q2;
    public wn q3;
    public final wb q4;
    public qi9 r;
    public Paint r0;
    public float r1;
    public boolean r2;
    public wn r3;
    public final nn r4;
    public int s;
    public Paint s0;
    public float s1;
    public final go s2;
    public wn s3;
    public final nn s4;
    public boolean t0;
    public float t1;
    public long t2;
    public wn t3;
    public byte t4;
    public boolean u0;
    public float u1;
    public cb u2;
    public int u3;
    public boolean u4;
    public boolean v0;
    public int v1;
    public final boolean v2;
    public int v3;
    public final RectF v4;
    public boolean w;
    public e4f w0;
    public float w1;
    public boolean w2;
    public StaticLayout w3;
    public gq3 w4;
    public boolean x;
    public final ml3 x0;
    public int x1;
    public boolean x2;
    public boolean x3;
    private Path x4;
    public boolean y;
    private Path y0;
    public int y1;
    public boolean y2;
    public int y3;
    public RectF y4;
    public s7b z0;
    public float z1;
    public boolean z2;
    public int z3;
    public int z4;

    /* JADX WARN: Multi-variable type inference failed */
    public ul3(yp3 yp3Var, Context context, boolean z, int i, bqd bqdVar) {
        super(context);
        this.f = true;
        this.x = true;
        int i2 = 0;
        this.y = false;
        byte b = 11;
        this.K = (byte) 11;
        this.L = (byte) 72;
        this.M = (byte) 70;
        this.N = (byte) 76;
        this.O = (byte) 3;
        this.P = (byte) 11;
        this.a0 = 42.0f;
        ml3 ml3Var = new ml3(this);
        this.x0 = ml3Var;
        this.C0 = true;
        this.F0 = 0.0f;
        this.g1 = false;
        this.h1 = false;
        this.I1 = new o71(this);
        this.J1 = new Paint(1);
        this.K1 = new RectF();
        this.O1 = false;
        this.X1 = new boolean[3];
        this.Y1 = new ImageReceiver[3];
        this.Z1 = new h5a[3];
        this.a2 = new boolean[3];
        this.b2 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c2 = imageReceiver;
        this.e2 = new je0((bqd) null);
        this.h2 = new ol3(0 == true ? 1 : 0);
        c93 c93Var = c93.h;
        this.q2 = new go(this, 0L, 350L, c93Var);
        this.s2 = new go(this, 0L, 350L, c93Var);
        this.m3 = new Stack();
        this.n3 = new ArrayList();
        this.o3 = new Stack();
        this.p3 = new ArrayList();
        this.P3 = true;
        this.W3 = new bp0(320L, this, c93Var);
        this.Z3 = 1.0f;
        this.a4 = 1.0f;
        this.v4 = new RectF();
        this.B4 = -1;
        this.L4 = -1;
        this.M4 = new rl3(this);
        ml3Var.I = true;
        this.N4 = bqdVar;
        this.H4 = yp3Var;
        fqd.Q(context);
        this.y = false;
        this.H = false;
        imageReceiver.p0(an.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i2 >= imageReceiverArr.length) {
                this.v2 = z;
                this.I0 = i;
                wb wbVar = new wb(b, context, this);
                this.q4 = wbVar;
                addView(wbVar);
                this.r4 = new nn(an.M(22.0f), wbVar);
                this.s4 = new nn(an.M(17.0f), this);
                this.c2.C1 = true;
                return;
            }
            imageReceiverArr[i2] = new ImageReceiver(this);
            ImageReceiver imageReceiver2 = this.Y1[i2];
            imageReceiver2.y = true;
            imageReceiver2.p0(an.M(2.0f));
            this.Y1[i2].C1 = true;
            i2++;
        }
    }

    public static SpannableStringBuilder J(int i, CharSequence charSequence, CharSequence charSequence2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 1) {
            spannableStringBuilder.append(charSequence2).append((CharSequence) ": \u2068").append(charSequence).append((CharSequence) "\u2069");
            return spannableStringBuilder;
        }
        if (i == 2) {
            spannableStringBuilder.append((CharSequence) "\u2068").append(charSequence).append((CharSequence) "\u2069");
            return spannableStringBuilder;
        }
        if (i == 3) {
            spannableStringBuilder.append(charSequence2).append((CharSequence) ": ").append(charSequence);
            return spannableStringBuilder;
        }
        if (i != 4) {
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private hh7 getCaptionMessage() {
        if (this.j1 == null) {
            hh7 hh7Var = this.i1;
            if (hh7Var == null || (hh7Var.z == null && !hh7.I2(hh7Var.k))) {
                return null;
            }
            return this.i1;
        }
        int i = 0;
        hh7 hh7Var2 = null;
        for (int i2 = 0; i2 < this.j1.size(); i2++) {
            hh7 hh7Var3 = (hh7) this.j1.get(i2);
            if (hh7Var3 != null && (hh7Var3.z != null || hh7.I2(hh7Var3.k))) {
                if (!TextUtils.isEmpty(hh7Var3.z) || hh7.I2(hh7Var3.k)) {
                    i++;
                }
                hh7Var2 = hh7Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return hh7Var2;
    }

    private int getCollapsedHeight() {
        boolean z = this.v2;
        int M = an.M((z || pwa.l1) ? this.N : this.M) + 1;
        if (this.T) {
            M += an.M(20.0f);
        }
        if (!O() || ((z || pwa.l1) && !U())) {
            return M;
        }
        return an.M(U() ? this.P : this.O) + M;
    }

    private Paint getPaintReorderGradient() {
        int u0 = fqd.u0(fqd.X5, this.N4);
        if (this.U4 != u0 || this.V4 == null) {
            this.U4 = u0;
            if (this.V4 == null) {
                this.V4 = new Paint(1);
            }
            this.V4.setShader(new LinearGradient(0.0f, 0.0f, an.M(24.0f), 0.0f, new int[]{0, u0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.V4;
    }

    private TextPaint getTimeTextPaint() {
        return this.K3 ? Q() ? fqd.G0 : fqd.H0 : fqd.F0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.Q;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public static SpannableString m0() {
        SpannableString spannableString = new SpannableString("* ");
        gr2 gr2Var = new gr2(R.drawable.msg_filled_data_voice, 0);
        gr2Var.c(an.M(20.0f));
        gr2Var.I = an.M(13.0f);
        gr2Var.r = -an.M(3.5f);
        spannableString.setSpan(gr2Var, 0, 1, 33);
        return spannableString;
    }

    public final int A() {
        if (!U() || this.m0 || this.e) {
            return getCollapsedHeight();
        }
        int M = an.M((this.v2 || pwa.l1) ? 86.0f : 91.0f);
        if (this.w2) {
            M++;
        }
        return O() ? an.M(this.P) + M : M;
    }

    public final void B(int i, int i2) {
        this.C4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.E4 = ofFloat;
        ofFloat.setDuration(220L);
        this.E4.setInterpolator(c93.f);
        this.A4 = i;
        this.z4 = i2;
        this.E4.addUpdateListener(new kl3(this, (byte) 2));
        this.E4.addListener(new nl3(this, (byte) 2));
        this.D4 = true;
        this.E4.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0225, code lost:
    
        if (r3 > 0) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0321  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean C(Canvas canvas) {
        boolean z;
        float f;
        float M;
        int i;
        float M2;
        float M3;
        float M4;
        float f2;
        float M5;
        float M6;
        float M7;
        float f3;
        float M8;
        float M9;
        float f4;
        float M10;
        float M11;
        float f5;
        float f6;
        float f7;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        float M12;
        ImageReceiver imageReceiver;
        Drawable drawable;
        Drawable drawable2;
        BitmapShader bitmapShader;
        cb cbVar;
        BitmapShader bitmapShader2;
        z09 z09Var;
        TLRPC.Chat chat = this.k2;
        boolean z6 = false;
        if (chat == null || (chat.flags2 & 2048) == 0) {
            z = false;
        } else {
            float w = this.c2.w();
            float v = this.c2.v();
            cb cbVar2 = this.u2;
            float progress = (cbVar2 == null || !cbVar2.a.q) ? 1.0f : 1.0f - cbVar2.getProgress();
            if (this.a5 == null) {
                this.a5 = getContext().getResources().getDrawable(R.drawable.star_small_outline).mutate();
            }
            int v0 = fqd.v0(null, fqd.X5, false);
            if (this.Y4 != v0) {
                Drawable drawable3 = this.a5;
                this.Y4 = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            if (this.Z4 == null) {
                this.Z4 = getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate();
            }
            int M13 = an.M(19.33f);
            Rect rect = an.Q;
            int i2 = (int) v;
            int i3 = (int) w;
            int i4 = i3 - M13;
            rect.set((an.M(1.66f) + i2) - M13, i4, an.M(1.66f) + i2, i3);
            rect.inset(-an.M(1.0f), -an.M(1.0f));
            this.a5.setBounds(rect);
            int i5 = (int) (progress * 255.0f);
            this.a5.setAlpha(i5);
            this.a5.draw(canvas);
            rect.set((an.M(1.66f) + i2) - M13, i4, an.M(1.66f) + i2, i3);
            this.Z4.setBounds(rect);
            this.Z4.setAlpha(i5);
            this.Z4.draw(canvas);
            z = true;
        }
        float e = this.q2.e(this.r2 && !z);
        float f8 = 10.0f;
        if (e > 0.0f) {
            float r = this.c2.r() + an.M(18.0f);
            float q = this.c2.q() + an.M(18.0f);
            canvas.save();
            fqd.q0.setColor(fqd.u0(fqd.X5, this.N4));
            canvas.drawCircle(q, r, an.M(11.33f) * e, fqd.q0);
            z09 z09Var2 = this.W4;
            if (z09Var2 == null) {
                z09 z09Var3 = new z09(fqd.uk, fqd.vk, -1, -1, this.N4);
                this.W4 = z09Var3;
                z09Var = z09Var3;
            } else {
                z09Var = z09Var2;
            }
            z09Var.d((int) (q - an.M(10.0f)), 0.0f, (int) (r - an.M(10.0f)), (int) (an.M(10.0f) + q), 0.0f, (int) (an.M(10.0f) + r));
            canvas.drawCircle(q, r, an.M(10.0f) * e, this.W4.f);
            if (this.X4 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.X4 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.X4.setBounds((int) (q - (((r4.getIntrinsicWidth() / 2.0f) * 0.875f) * e)), (int) (r - (((this.X4.getIntrinsicHeight() / 2.0f) * 0.875f) * e)), (int) (((this.X4.getIntrinsicWidth() / 2.0f) * 0.875f * e) + q), (int) (((this.X4.getIntrinsicHeight() / 2.0f) * 0.875f * e) + r));
            this.X4.setAlpha((int) (e * 255.0f));
            this.X4.draw(canvas);
            canvas.restore();
            return false;
        }
        if (!this.Q0 || this.M0 != 0 || z) {
            return false;
        }
        boolean z7 = (this.o0 <= 0 || V() || this.z2 || this.x0.w) ? false : true;
        this.A2 = z7;
        if (this.l0 != 1.0f && (z7 || this.p0 > 0.0f)) {
            ivd ivdVar = this.q0;
            if (ivdVar != null) {
                int i6 = ivdVar.f;
                int i7 = this.o0;
                if (i6 != i7) {
                }
                if (this.r0 == null) {
                    this.r0 = new Paint(1);
                    Paint paint = new Paint(1);
                    this.s0 = paint;
                    paint.setColor(838860800);
                }
                int w2 = (int) (this.c2.w() - an.M(9.0f));
                boolean z8 = oo6.a0;
                ml3 ml3Var = this.x0;
                int M14 = (int) (!z8 ? ml3Var.F.left + an.M(9.0f) : ml3Var.F.right - an.M(9.0f));
                this.q0.setBounds(0, 0, an.M(22.0f), an.M(22.0f));
                this.q0.b(this.o0);
                imageReceiver = this.c2;
                drawable = imageReceiver.e0;
                if (drawable != null || (bitmapShader2 = imageReceiver.f0) == null) {
                    drawable2 = imageReceiver.q0;
                    if (drawable2 != null || (bitmapShader = imageReceiver.g0) == null) {
                        this.r0.setShader(null);
                        if (this.c2.m() == null && !this.c2.m().isRecycled()) {
                            this.r0.setColor(an.K0(this.c2.m()));
                        } else if (this.c2.s() instanceof xge) {
                            Paint paint2 = this.r0;
                            je0 je0Var = this.e2;
                            boolean z9 = je0Var.g;
                            int i8 = je0Var.e;
                            if (z9) {
                                dqd i9 = fqd.I.i(false);
                                i8 = fqd.y(fqd.I, i9 != null ? i9.c : 0, i8);
                            }
                            paint2.setColor(i8);
                        } else {
                            this.r0.setColor(((xge) this.c2.s()).a.a());
                        }
                        canvas.save();
                        float f9 = (1.0f - this.l0) * this.p0;
                        cbVar = this.u2;
                        if (cbVar != null) {
                            f9 *= 1.0f - cbVar.getProgress();
                        }
                        float f10 = M14;
                        float f11 = w2;
                        canvas.scale(f9, f9, f10, f11);
                        canvas.drawCircle(f10, f11, an.O(11.0f), this.r0);
                        canvas.drawCircle(f10, f11, an.O(11.0f), this.s0);
                        canvas.save();
                        canvas.translate(f10 - an.O(11.0f), f11 - an.O(11.0f));
                        this.q0.draw(canvas);
                        canvas.restore();
                        canvas.restore();
                    } else {
                        imageReceiver.j(null, drawable2, q28.d4, bitmapShader, 0, 0, 0);
                    }
                } else {
                    imageReceiver.j(null, drawable, q28.d4, bitmapShader2, 0, 0, 0);
                }
                ImageReceiver imageReceiver2 = this.c2;
                BitmapShader bitmapShader3 = imageReceiver2.f0;
                if (bitmapShader3 != null) {
                    this.r0.setShader(bitmapShader3);
                } else {
                    BitmapShader bitmapShader4 = imageReceiver2.g0;
                    if (bitmapShader4 != null) {
                        this.r0.setShader(bitmapShader4);
                    }
                }
                canvas.save();
                float f92 = (1.0f - this.l0) * this.p0;
                cbVar = this.u2;
                if (cbVar != null) {
                }
                float f102 = M14;
                float f112 = w2;
                canvas.scale(f92, f92, f102, f112);
                canvas.drawCircle(f102, f112, an.O(11.0f), this.r0);
                canvas.drawCircle(f102, f112, an.O(11.0f), this.s0);
                canvas.save();
                canvas.translate(f102 - an.O(11.0f), f112 - an.O(11.0f));
                this.q0.draw(canvas);
                canvas.restore();
                canvas.restore();
            }
            int i10 = this.o0;
            ivd ivdVar2 = new ivd(a.b, null);
            ivdVar2.m = true;
            ivdVar2.b(i10);
            this.q0 = ivdVar2;
            if (this.r0 == null) {
            }
            int w22 = (int) (this.c2.w() - an.M(9.0f));
            boolean z82 = oo6.a0;
            ml3 ml3Var2 = this.x0;
            int M142 = (int) (!z82 ? ml3Var2.F.left + an.M(9.0f) : ml3Var2.F.right - an.M(9.0f));
            this.q0.setBounds(0, 0, an.M(22.0f), an.M(22.0f));
            this.q0.b(this.o0);
            imageReceiver = this.c2;
            drawable = imageReceiver.e0;
            if (drawable != null) {
            }
            drawable2 = imageReceiver.q0;
            if (drawable2 != null) {
            }
            this.r0.setShader(null);
            if (this.c2.m() == null) {
            }
            if (this.c2.s() instanceof xge) {
            }
            canvas.save();
            float f922 = (1.0f - this.l0) * this.p0;
            cbVar = this.u2;
            if (cbVar != null) {
            }
            float f1022 = M142;
            float f1122 = w22;
            canvas.scale(f922, f922, f1022, f1122);
            canvas.drawCircle(f1022, f1122, an.O(11.0f), this.r0);
            canvas.drawCircle(f1022, f1122, an.O(11.0f), this.s0);
            canvas.save();
            canvas.translate(f1022 - an.O(11.0f), f1122 - an.O(11.0f));
            this.q0.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
        TLRPC.User user = this.j2;
        if (user == null || wp7.O2(user) || this.j2.bot) {
            TLRPC.Chat chat2 = this.k2;
            if (chat2 != null) {
                boolean z10 = chat2.call_active && chat2.call_not_empty;
                this.z2 = z10;
                if ((z10 || this.t1 != 0.0f) && this.l0 < 1.0f) {
                    cb cbVar3 = this.u2;
                    float progress2 = (cbVar3 == null || !cbVar3.a.q) ? 1.0f : 1.0f - cbVar3.getProgress();
                    int M15 = (int) (this.x0.F.bottom - an.M((this.v2 || pwa.l1) ? 6.0f : 8.0f));
                    boolean z11 = oo6.a0;
                    f = 0.10666667f;
                    ml3 ml3Var3 = this.x0;
                    if (z11) {
                        float f12 = ml3Var3.F.left;
                        if (!this.v2 && !pwa.l1) {
                            f8 = 6.0f;
                        }
                        M = f12 + an.M(f8);
                    } else {
                        float f13 = ml3Var3.F.right;
                        if (!this.v2 && !pwa.l1) {
                            f8 = 6.0f;
                        }
                        M = f13 - an.M(f8);
                    }
                    int i11 = (int) M;
                    if (this.l0 != 0.0f) {
                        canvas.save();
                        float f14 = 1.0f - this.l0;
                        canvas.scale(f14, f14, i11, M15);
                    }
                    Paint paint3 = fqd.q0;
                    int i12 = fqd.X5;
                    paint3.setColor(fqd.u0(i12, this.N4));
                    float f15 = i11;
                    float f16 = M15;
                    canvas.drawCircle(f15, f16, an.M(11.0f) * this.t1 * progress2, fqd.q0);
                    fqd.q0.setColor(fqd.u0(fqd.N8, this.N4));
                    canvas.drawCircle(f15, f16, an.M(9.0f) * this.t1 * progress2, fqd.q0);
                    fqd.q0.setColor(fqd.u0(i12, this.N4));
                    if (!gl6.e(360928)) {
                        this.u1 = 0.65f;
                    }
                    int i13 = this.v1;
                    if (i13 != 0) {
                        i = 360928;
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 == 3) {
                                    M2 = an.M(3.0f) - (an.M(2.0f) * this.u1);
                                    M3 = an.M(1.0f);
                                    M4 = an.M(2.0f);
                                    f2 = this.u1;
                                } else if (i13 == 4) {
                                    M2 = (an.M(4.0f) * this.u1) + an.M(1.0f);
                                    M10 = an.M(3.0f);
                                    M11 = an.M(2.0f);
                                    f5 = this.u1;
                                } else if (i13 == 5) {
                                    M5 = an.M(5.0f) - (an.M(4.0f) * this.u1);
                                    M8 = an.M(1.0f);
                                    M9 = an.M(4.0f);
                                    f4 = this.u1;
                                } else if (i13 == 6) {
                                    M5 = an.M(1.0f) + (an.M(4.0f) * this.u1);
                                    M6 = an.M(5.0f);
                                    M7 = an.M(4.0f);
                                    f3 = this.u1;
                                } else {
                                    M2 = an.M(5.0f) - (an.M(4.0f) * this.u1);
                                    M3 = an.M(1.0f);
                                    M4 = an.M(2.0f);
                                    f2 = this.u1;
                                }
                                f6 = M3 + (M4 * f2);
                                if (this.t1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.save();
                                    float f17 = this.t1 * progress2;
                                    canvas.scale(f17, f17, f15, f16);
                                }
                                z2 = true;
                                this.v4.set(i11 - an.M(1.0f), f16 - M2, an.M(1.0f) + i11, M2 + f16);
                                canvas.drawRoundRect(this.v4, an.M(1.0f), an.M(1.0f), fqd.q0);
                                float f18 = f16 - f6;
                                float f19 = f16 + f6;
                                this.v4.set(i11 - an.M(5.0f), f18, i11 - an.M(3.0f), f19);
                                canvas.drawRoundRect(this.v4, an.M(1.0f), an.M(1.0f), fqd.q0);
                                this.v4.set(an.M(3.0f) + i11, f18, an.M(5.0f) + i11, f19);
                                canvas.drawRoundRect(this.v4, an.M(1.0f), an.M(1.0f), fqd.q0);
                                if (this.t1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.restore();
                                }
                                if (gl6.e(i)) {
                                    float f20 = this.u1 + 0.04f;
                                    this.u1 = f20;
                                    if (f20 >= 1.0f) {
                                        this.u1 = 0.0f;
                                        int i14 = this.v1 + 1;
                                        this.v1 = i14;
                                        if (i14 >= 8) {
                                            this.v1 = 0;
                                        }
                                    }
                                    z6 = true;
                                }
                                z3 = this.z2;
                                float f21 = this.t1;
                                if (z3) {
                                    if (f21 > 0.0f) {
                                        float f22 = f21 - 0.10666667f;
                                        this.t1 = f22;
                                        if (f22 < 0.0f) {
                                            this.t1 = 0.0f;
                                        }
                                    }
                                } else if (f21 < 1.0f) {
                                    float f23 = f21 + 0.10666667f;
                                    this.t1 = f23;
                                    if (f23 > 1.0f) {
                                        this.t1 = 1.0f;
                                    }
                                }
                                if (this.l0 != 0.0f) {
                                    canvas.restore();
                                }
                                z4 = this.A2;
                                float f24 = this.p0;
                                if (z4) {
                                    if (f24 < 1.0f) {
                                        f24 += f;
                                        this.p0 = f24;
                                        z5 = z2;
                                    }
                                    z5 = z6;
                                } else {
                                    if (f24 > 0.0f) {
                                        f24 -= f;
                                        this.p0 = f24;
                                        z5 = z2;
                                    }
                                    z5 = z6;
                                }
                                this.p0 = Utilities.i(f24, 1.0f, 0.0f);
                                return z5;
                            }
                            M5 = an.M(1.0f) + (an.M(2.0f) * this.u1);
                            M6 = an.M(5.0f);
                            M7 = an.M(4.0f);
                            f3 = this.u1;
                            f7 = M6 - (M7 * f3);
                            M2 = M5;
                            f6 = f7;
                            if (this.t1 >= 1.0f) {
                            }
                            canvas.save();
                            float f172 = this.t1 * progress2;
                            canvas.scale(f172, f172, f15, f16);
                            z2 = true;
                            this.v4.set(i11 - an.M(1.0f), f16 - M2, an.M(1.0f) + i11, M2 + f16);
                            canvas.drawRoundRect(this.v4, an.M(1.0f), an.M(1.0f), fqd.q0);
                            float f182 = f16 - f6;
                            float f192 = f16 + f6;
                            this.v4.set(i11 - an.M(5.0f), f182, i11 - an.M(3.0f), f192);
                            canvas.drawRoundRect(this.v4, an.M(1.0f), an.M(1.0f), fqd.q0);
                            this.v4.set(an.M(3.0f) + i11, f182, an.M(5.0f) + i11, f192);
                            canvas.drawRoundRect(this.v4, an.M(1.0f), an.M(1.0f), fqd.q0);
                            if (this.t1 >= 1.0f) {
                            }
                            canvas.restore();
                            if (gl6.e(i)) {
                            }
                            z3 = this.z2;
                            float f212 = this.t1;
                            if (z3) {
                            }
                            if (this.l0 != 0.0f) {
                            }
                            z4 = this.A2;
                            float f242 = this.p0;
                            if (z4) {
                            }
                            this.p0 = Utilities.i(f242, 1.0f, 0.0f);
                            return z5;
                        }
                        M5 = an.M(5.0f) - (an.M(4.0f) * this.u1);
                        M8 = an.M(1.0f);
                        M9 = an.M(4.0f);
                        f4 = this.u1;
                        f7 = M8 + (M9 * f4);
                        M2 = M5;
                        f6 = f7;
                        if (this.t1 >= 1.0f) {
                        }
                        canvas.save();
                        float f1722 = this.t1 * progress2;
                        canvas.scale(f1722, f1722, f15, f16);
                        z2 = true;
                        this.v4.set(i11 - an.M(1.0f), f16 - M2, an.M(1.0f) + i11, M2 + f16);
                        canvas.drawRoundRect(this.v4, an.M(1.0f), an.M(1.0f), fqd.q0);
                        float f1822 = f16 - f6;
                        float f1922 = f16 + f6;
                        this.v4.set(i11 - an.M(5.0f), f1822, i11 - an.M(3.0f), f1922);
                        canvas.drawRoundRect(this.v4, an.M(1.0f), an.M(1.0f), fqd.q0);
                        this.v4.set(an.M(3.0f) + i11, f1822, an.M(5.0f) + i11, f1922);
                        canvas.drawRoundRect(this.v4, an.M(1.0f), an.M(1.0f), fqd.q0);
                        if (this.t1 >= 1.0f) {
                        }
                        canvas.restore();
                        if (gl6.e(i)) {
                        }
                        z3 = this.z2;
                        float f2122 = this.t1;
                        if (z3) {
                        }
                        if (this.l0 != 0.0f) {
                        }
                        z4 = this.A2;
                        float f2422 = this.p0;
                        if (z4) {
                        }
                        this.p0 = Utilities.i(f2422, 1.0f, 0.0f);
                        return z5;
                    }
                    i = 360928;
                    M2 = (an.M(4.0f) * this.u1) + an.M(1.0f);
                    M10 = an.M(3.0f);
                    M11 = an.M(2.0f);
                    f5 = this.u1;
                    f6 = M10 - (M11 * f5);
                    if (this.t1 >= 1.0f) {
                    }
                    canvas.save();
                    float f17222 = this.t1 * progress2;
                    canvas.scale(f17222, f17222, f15, f16);
                    z2 = true;
                    this.v4.set(i11 - an.M(1.0f), f16 - M2, an.M(1.0f) + i11, M2 + f16);
                    canvas.drawRoundRect(this.v4, an.M(1.0f), an.M(1.0f), fqd.q0);
                    float f18222 = f16 - f6;
                    float f19222 = f16 + f6;
                    this.v4.set(i11 - an.M(5.0f), f18222, i11 - an.M(3.0f), f19222);
                    canvas.drawRoundRect(this.v4, an.M(1.0f), an.M(1.0f), fqd.q0);
                    this.v4.set(an.M(3.0f) + i11, f18222, an.M(5.0f) + i11, f19222);
                    canvas.drawRoundRect(this.v4, an.M(1.0f), an.M(1.0f), fqd.q0);
                    if (this.t1 >= 1.0f) {
                    }
                    canvas.restore();
                    if (gl6.e(i)) {
                    }
                    z3 = this.z2;
                    float f21222 = this.t1;
                    if (z3) {
                    }
                    if (this.l0 != 0.0f) {
                    }
                    z4 = this.A2;
                    float f24222 = this.p0;
                    if (z4) {
                    }
                    this.p0 = Utilities.i(f24222, 1.0f, 0.0f);
                    return z5;
                }
            }
        } else {
            boolean V = V();
            this.E0 = V;
            if (V || this.s1 != 0.0f) {
                int M16 = (int) (this.x0.F.bottom - an.M((this.v2 || pwa.l1) ? 6.0f : 8.0f));
                boolean z12 = oo6.a0;
                ml3 ml3Var4 = this.x0;
                if (z12) {
                    float f25 = ml3Var4.F.left;
                    if (!this.v2 && !pwa.l1) {
                        f8 = 6.0f;
                    }
                    M12 = f25 + an.M(f8);
                } else {
                    float f26 = ml3Var4.F.right;
                    if (!this.v2 && !pwa.l1) {
                        f8 = 6.0f;
                    }
                    M12 = f26 - an.M(f8);
                }
                int i15 = (int) M12;
                fqd.q0.setColor(fqd.u0(fqd.X5, this.N4));
                float f27 = i15;
                float f28 = M16;
                canvas.drawCircle(f27, f28, an.M(7.0f) * this.s1, fqd.q0);
                fqd.q0.setColor(fqd.u0(fqd.N8, this.N4));
                canvas.drawCircle(f27, f28, an.M(5.0f) * this.s1, fqd.q0);
                float f29 = this.s1;
                if (V) {
                    if (f29 < 1.0f) {
                        float f30 = f29 + 0.10666667f;
                        this.s1 = f30;
                        if (f30 > 1.0f) {
                            this.s1 = 1.0f;
                        }
                        z6 = true;
                    }
                } else if (f29 > 0.0f) {
                    float f31 = f29 - 0.10666667f;
                    this.s1 = f31;
                    if (f31 < 0.0f) {
                        this.s1 = 0.0f;
                    }
                    z6 = true;
                }
            }
        }
        f = 0.10666667f;
        z2 = true;
        z4 = this.A2;
        float f242222 = this.p0;
        if (z4) {
        }
        this.p0 = Utilities.i(f242222, 1.0f, 0.0f);
        return z5;
    }

    public final void D(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        if (f != 0.0f || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                ai0.o(this.Z2, this.a3, fqd.U0);
                if (f != 1.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, fqd.U0.getBounds().centerX(), fqd.T0.getBounds().centerY());
                    fqd.U0.setAlpha((int) (f * 255.0f));
                }
                fqd.U0.draw(canvas);
                if (f != 1.0f) {
                    canvas.restore();
                    fqd.U0.setAlpha(q28.d4);
                }
                invalidate();
                return;
            }
            if (z3) {
                if (!z2) {
                    ai0.o(this.Y2, this.a3, fqd.Q0);
                    if (f != 1.0f) {
                        canvas.save();
                        canvas.scale(f2, f2, fqd.Q0.getBounds().centerX(), fqd.T0.getBounds().centerY());
                        fqd.Q0.setAlpha((int) (f * 255.0f));
                    }
                    fqd.Q0.draw(canvas);
                    if (f != 1.0f) {
                        canvas.restore();
                        fqd.Q0.setAlpha(q28.d4);
                        return;
                    }
                    return;
                }
                ai0.o(this.b3, this.a3, fqd.T0);
                if (z4) {
                    canvas.save();
                    canvas.scale(f2, f2, fqd.T0.getBounds().centerX(), fqd.T0.getBounds().centerY());
                    fqd.T0.setAlpha((int) (255.0f * f));
                } else if (f != 0.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, fqd.T0.getBounds().centerX(), fqd.T0.getBounds().centerY());
                    int i = (int) (255.0f * f);
                    fqd.T0.setAlpha(i);
                    fqd.S0.setAlpha(i);
                }
                fqd.T0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    canvas.save();
                    canvas.translate((1.0f - f) * an.M(4.0f), 0.0f);
                }
                ai0.o(this.X2, this.a3, fqd.S0);
                fqd.S0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    fqd.T0.setAlpha(q28.d4);
                } else if (f != 0.0f) {
                    canvas.restore();
                    fqd.T0.setAlpha(q28.d4);
                    fqd.S0.setAlpha(q28.d4);
                }
            }
        }
    }

    public final void E(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
        float f2;
        Paint paint;
        boolean z3;
        RectF rectF;
        RectF rectF2;
        boolean z4 = U() || T();
        if (!(this.K3 && this.P3) && this.Z3 == 1.0f) {
            return;
        }
        float f3 = (this.V0 != 0 || this.W0) ? this.Z3 : 1.0f - this.Z3;
        int i4 = q28.d4;
        if (z2) {
            if (this.W == null) {
                Paint paint2 = new Paint();
                this.W = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                this.W.setStrokeWidth(an.M(2.0f));
                this.W.setStrokeJoin(Paint.Join.ROUND);
                this.W.setStrokeCap(Paint.Cap.ROUND);
            }
            f2 = 1.0f;
            this.W.setColor(fr2.f(Color.alpha(r14) / 255.0f, fqd.v0(null, fqd.X5, false), fr2.p(fqd.v0(null, fqd.m9, false), q28.d4)));
        } else {
            f2 = 1.0f;
        }
        if (this.S && this.Q.read_inbox_max_id == 0) {
            paint = this.V;
            if (paint == null) {
                paint = new Paint();
                this.V = paint;
            }
            int u0 = fqd.u0(z ? fqd.Nk : fqd.Mk, this.N4);
            paint.setColor(u0);
            fqd.J0.setColor(u0);
            i4 = z ? 30 : 40;
            z3 = true;
        } else {
            paint = (z || this.M0 != 0) ? fqd.v0 : fqd.t0;
            z3 = false;
        }
        StaticLayout staticLayout = this.c4;
        RectF rectF3 = this.v4;
        if (staticLayout == null || this.V0 == 0) {
            if (this.V0 != 0) {
                staticLayout = this.b4;
            }
            paint.setAlpha((int) ((f2 - this.B3) * i4));
            fqd.J0.setAlpha((int) ((f2 - this.B3) * 255.0f));
            float f4 = i;
            rectF3.set(i2, f4, an.M(12.666f) + this.S3 + i2, an.M(20.666f) + i);
            int save = canvas.save();
            if (f != f2) {
                canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
            }
            if (f3 != f2) {
                canvas.scale(f3, f3, rectF3.centerX(), rectF3.centerY());
            }
            if (z4) {
                if (this.x4 == null || (rectF = this.y4) == null || !rectF.equals(rectF3)) {
                    RectF rectF4 = this.y4;
                    if (rectF4 == null) {
                        this.y4 = new RectF(rectF3);
                    } else {
                        rectF4.set(rectF3);
                    }
                    Path path = this.x4;
                    if (path == null) {
                        path = new Path();
                        this.x4 = path;
                    }
                    s0g.a(path, this.y4, an.M(10.33f));
                }
                canvas.drawPath(this.x4, paint);
                if (z2) {
                    canvas.drawPath(this.x4, this.W);
                }
            } else {
                canvas.drawRoundRect(rectF3, an.M(11.5f), an.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, an.M(11.5f), an.M(11.5f), this.W);
                }
            }
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(an.M(6.333f) + i2, an.O(3.0f) + f4);
                staticLayout.draw(canvas);
                canvas.restore();
            }
            canvas.restoreToCount(save);
        } else {
            paint.setAlpha((int) ((f2 - this.B3) * i4));
            fqd.J0.setAlpha((int) ((f2 - this.B3) * 255.0f));
            float f5 = f3 * 2.0f;
            float f6 = f5 > f2 ? f2 : f5;
            float f7 = f2 - f6;
            float f8 = (i3 * f7) + (i2 * f6);
            float f9 = i;
            rectF3.set(f8, f9, (this.T3 * f7) + (this.S3 * f6) + f8 + an.M(12.666f), an.M(20.666f) + i);
            float interpolation = ((f3 <= 0.5f ? c93.g.getInterpolation(f5) : c93.i.getInterpolation(f2 - ((f3 - 0.5f) * 2.0f))) * 0.1f) + f2;
            canvas.save();
            float f10 = interpolation * f;
            canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
            if (z4) {
                if (this.x4 == null || (rectF2 = this.y4) == null || !rectF2.equals(rectF3)) {
                    RectF rectF5 = this.y4;
                    if (rectF5 == null) {
                        this.y4 = new RectF(rectF3);
                    } else {
                        rectF5.set(rectF3);
                    }
                    Path path2 = this.x4;
                    if (path2 == null) {
                        path2 = new Path();
                        this.x4 = path2;
                    }
                    s0g.a(path2, this.y4, an.M(10.33f));
                }
                canvas.drawPath(this.x4, paint);
                if (z2) {
                    canvas.drawPath(this.x4, this.W);
                }
            } else {
                canvas.drawRoundRect(rectF3, an.M(11.5f), an.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, an.M(11.5f), an.M(11.5f), this.W);
                }
            }
            if (this.d4 != null) {
                canvas.save();
                canvas.translate(an.O(6.333f) + f8, an.O(3.0f) + f9);
                this.d4.draw(canvas);
                canvas.restore();
            }
            int alpha = fqd.J0.getAlpha();
            float f11 = alpha;
            fqd.J0.setAlpha((int) (f11 * f6));
            if (this.e4 != null) {
                canvas.save();
                canvas.translate(an.O(6.333f) + f8, an.O(3.0f) + ((this.V3 ? an.M(17.0f) : -an.M(17.0f)) * f7) + f9);
                this.e4.draw(canvas);
                canvas.restore();
            } else if (this.b4 != null) {
                canvas.save();
                canvas.translate(an.O(6.333f) + f8, an.O(3.0f) + ((this.V3 ? an.M(17.0f) : -an.M(17.0f)) * f7) + f9);
                this.b4.draw(canvas);
                canvas.restore();
            }
            if (this.c4 != null) {
                fqd.J0.setAlpha((int) (f11 * f7));
                canvas.save();
                canvas.translate(an.O(6.333f) + f8, an.O(3.0f) + ((this.V3 ? -an.M(17.0f) : an.M(17.0f)) * f6) + f9);
                this.c4.draw(canvas);
                canvas.restore();
            }
            fqd.J0.setAlpha(alpha);
            canvas.restore();
        }
        if (z3) {
            fqd.J0.setColor(fqd.v0(null, fqd.Q8, false));
        }
    }

    public boolean G() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00dd A[EDGE_INSN: B:23:0x00dd->B:24:0x00dd BREAK  A[LOOP:0: B:2:0x001d->B:34:0x00d9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence H() {
        TLRPC.Chat O0;
        TLRPC.User user;
        TLRPC.User b2;
        String M0;
        int i = this.I0;
        wp7 w1 = wp7.w1(i);
        ArrayList Y0 = w1.Y0(this.M0);
        this.P0 = Y0.size();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = Y0.size();
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) Y0.get(i2);
            if (!w1.C2(dialog.id)) {
                boolean B = cm3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = cm3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        O0 = w1.O0(Long.valueOf(-j2));
                        user = null;
                        if (O0 == null) {
                            M0 = O0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M0 = nee.z(user) ? oo6.M0(2131748970, null) : an.V(a03.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M0.length() + length;
                        spannableStringBuilder.append((CharSequence) M0);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new wae(an.o(), fqd.u0(fqd.S8, this.N4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        b2 = w1.b2(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat c1 = w1.c1(Integer.valueOf((int) (j & 4294967295L)));
                    b2 = c1 != null ? w1.b2(Long.valueOf(c1.user_id)) : null;
                }
                user = b2;
                O0 = null;
                if (O0 == null) {
                }
                if (spannableStringBuilder.length() > 0) {
                }
                int length3 = spannableStringBuilder.length();
                int length22 = M0.length() + length3;
                spannableStringBuilder.append((CharSequence) M0);
                if (dialog.unread_count > 0) {
                }
                if (spannableStringBuilder.length() <= 150) {
                }
            }
        }
        if (wp7.w1(i).j0.C(true) > 0) {
            int max = Math.max(1, wp7.w1(i).j0.C(true));
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append(", ");
            }
            spannableStringBuilder.append(oo6.G(max, "Stories", new Object[0]));
        }
        return o24.m(spannableStringBuilder, fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e3 A[EDGE_INSN: B:26:0x00e3->B:27:0x00e3 BREAK  A[LOOP:0: B:5:0x0023->B:31:0x00df], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00df A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence I() {
        TLRPC.Chat O0;
        TLRPC.User user;
        TLRPC.User b2;
        String M0;
        wp7 w1 = wp7.w1(this.I0);
        ArrayList arrayList = (ArrayList) w1.x.f(-this.K0);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!w1.C2(dialog.id)) {
                boolean B = cm3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = cm3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        O0 = w1.O0(Long.valueOf(-j2));
                        user = null;
                        if (O0 == null) {
                            M0 = O0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M0 = nee.z(user) ? oo6.M0(2131748970, null) : an.V(a03.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M0.length() + length;
                        spannableStringBuilder.append((CharSequence) M0);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new wae(an.o(), fqd.u0(fqd.S8, this.N4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        b2 = w1.b2(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat c1 = w1.c1(Integer.valueOf((int) (j & 4294967295L)));
                    b2 = c1 != null ? w1.b2(Long.valueOf(c1.user_id)) : null;
                }
                user = b2;
                O0 = null;
                if (O0 == null) {
                }
                if (spannableStringBuilder.length() > 0) {
                }
                int length3 = spannableStringBuilder.length();
                int length22 = M0.length() + length3;
                spannableStringBuilder.append((CharSequence) M0);
                if (dialog.unread_count > 0) {
                }
                if (spannableStringBuilder.length() <= 150) {
                }
            }
        }
        return o24.m(spannableStringBuilder, fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
    }

    public final CharSequence K() {
        tl3 tl3Var = this.R4;
        if (tl3Var == null) {
            tl3Var = new tl3(this);
            this.R4 = tl3Var;
        }
        tl3Var.a(this.I0, this.i1, this.k2);
        this.R4.getClass();
        tl3 tl3Var2 = this.R4;
        this.Q4 = tl3Var2.c;
        this.i0 = tl3Var2.d;
        return tl3Var2.g;
    }

    public final ColorFilter L(int i, int i2) {
        ColorFilter[] colorFilterArr = this.b5;
        if (colorFilterArr == null) {
            this.c5 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.b5 = colorFilterArr;
        }
        if (i2 != this.c5[i] || colorFilterArr[i] == null) {
            this.c5[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.b5[i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, ul3] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.text.Spannable, android.text.SpannableString, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.CharSequence] */
    public final SpannableStringBuilder M(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence O2;
        TLRPC.Message message;
        CharSequence charSequence2;
        String G;
        SpannableStringBuilder valueOf;
        hh7 captionMessage = getCaptionMessage();
        hh7 hh7Var = this.i1;
        CharSequence charSequence3 = hh7Var != null ? hh7Var.v : null;
        this.h0 = true;
        if (!TextUtils.isEmpty(str)) {
            return J(i, str, charSequence);
        }
        hh7 hh7Var2 = this.i1;
        TLRPC.Message message2 = hh7Var2.k;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence4 = hh7Var2.w;
            if (charSequence4 == null || ((message2.action instanceof TLRPC.TL_messageActionTopicCreate) && this.S)) {
                charSequence4 = hh7Var2.v;
            }
            if (hh7.P4(hh7Var2)) {
                valueOf = J(i, charSequence4, charSequence);
                if (this.i1.j2[0] instanceof fx4) {
                    int i2 = this.I0;
                    TLRPC.TL_forumTopic g = wp7.w1(i2).m4.g(-hh7.E0(this.i1.k), hh7.i2(i2, this.i1.k, true, false));
                    if (g != null) {
                        ((fx4) this.i1.j2[0]).b(g.icon_color);
                    }
                }
            } else {
                this.h0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence4);
            }
            if (z) {
                s(valueOf);
            }
            return valueOf;
        }
        if (captionMessage != null && (captionMessage.z != null || hh7.I2(captionMessage.k))) {
            CharSequence charSequence5 = captionMessage.z;
            String charSequence6 = charSequence5 != null ? charSequence5.toString() : captionMessage.k.message;
            String m0 = hh7.d5(captionMessage.k) ? m0() : !this.b0 ? "" : hh7.X4(captionMessage.k) ? "📹 " : hh7.d5(captionMessage.k) ? "🎤 " : captionMessage.U3() ? "🎧 " : hh7.d4(captionMessage.k) ? "🖼 " : "📎 ";
            if (captionMessage.A2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.d2;
                int measuredWidth = getMeasuredWidth() - an.M(this.L + 47);
                if (this.c0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.d0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.d0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.c2) {
                    charSequence7 = an.R(charSequence7, (String) captionMessage.b2.get(0), measuredWidth, this.d0);
                }
                return new SpannableStringBuilder(m0).append(charSequence7);
            }
            int length = charSequence6.length();
            CharSequence charSequence8 = charSequence6;
            if (length > 150) {
                charSequence8 = charSequence6.subSequence(0, q28.f2);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.i6();
            c57.i(captionMessage.k.entities, charSequence8, spannableString, q28.m4);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.d0;
                c57.a(arrayList, spannableString, textPaint != null ? textPaint.getFontMetricsInt() : null);
            }
            CharSequence append = new SpannableStringBuilder(m0).append(an.O2(spannableString));
            if (z) {
                append = s(append);
            }
            return J(i, append, charSequence);
        }
        hh7 hh7Var3 = this.i1;
        TLRPC.Message message4 = hh7Var3.k;
        j6c j6cVar = message4.rich_message;
        bqd bqdVar = this.N4;
        if (j6cVar != null) {
            boolean Y2 = j6cVar.blocks.size() == 1 ? hh7.Y2(this.i1.k.rich_message.blocks.get(0)) : false;
            SpannableStringBuilder J = J(i, this.i1.v, charSequence);
            if (Y2 && !U()) {
                try {
                    J.setSpan(new yw4(fqd.j9, bqdVar), this.c0 ? charSequence.length() + 2 : 0, J.length(), 33);
                    return J;
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
            return J;
        }
        if (message4.media == null || hh7Var3.R3()) {
            hh7 hh7Var4 = this.i1;
            String str2 = hh7Var4.k.message;
            if (str2 == null) {
                return new SpannableStringBuilder();
            }
            if (hh7Var4.A2()) {
                CharSequence charSequence9 = this.i1.d2;
                O2 = str2;
                if (charSequence9 != null) {
                    O2 = charSequence9;
                }
                int measuredWidth2 = getMeasuredWidth() - an.M(this.L + 33);
                if (this.c0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(charSequence.toString()));
                    }
                    measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(": "));
                }
                if (measuredWidth2 > 0) {
                    O2 = an.R(O2, (String) this.i1.b2.get(0), measuredWidth2, this.d0);
                }
            } else {
                int length2 = str2.length();
                CharSequence charSequence10 = str2;
                if (length2 > 150) {
                    charSequence10 = str2.subSequence(0, q28.f2);
                }
                O2 = an.O2(charSequence10);
            }
            ?? spannableString2 = new SpannableString(O2);
            hh7 hh7Var5 = this.i1;
            if (hh7Var5 != null) {
                hh7Var5.i6();
            }
            hh7 hh7Var6 = this.i1;
            Pattern pattern = c57.X1;
            c57.i(hh7Var6.k.entities, hh7Var6.v, spannableString2, q28.m4);
            hh7 hh7Var7 = this.i1;
            if (hh7Var7 != null && (message = hh7Var7.k) != null) {
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                TextPaint textPaint2 = this.d0;
                c57.a(arrayList2, spannableString2, textPaint2 != null ? textPaint2.getFontMetricsInt() : null);
            }
            if (z) {
                spannableString2 = s(spannableString2);
            }
            return J(i, spannableString2, charSequence);
        }
        this.d0 = fqd.E0[this.H0 ? 1 : 0];
        int i3 = fqd.i9;
        hh7 hh7Var8 = this.i1;
        TLRPC.MessageMedia messageMedia = hh7Var8.k.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
            if (tL_textWithEntities == null || tL_textWithEntities.entities == null) {
                charSequence2 = bm3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities.text, true);
            } else {
                SpannableString spannableString3 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                c57.i(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString3, -1);
                c57.a(tL_messageMediaPoll.poll.question.entities, spannableString3, fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                charSequence2 = bm3.a(R.drawable.dialog_media_poll_20, spannableString3, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
            if (tL_textWithEntities3 == null || tL_textWithEntities3.entities == null) {
                charSequence2 = bm3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities3.text, true);
            } else {
                SpannableString spannableString4 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                c57.i(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString4, -1);
                c57.a(tL_messageMediaToDo.todo.title.entities, spannableString4, fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                charSequence2 = bm3.a(R.drawable.dialog_media_checklist_20, spannableString4, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            charSequence2 = bm3.a(R.drawable.dialog_media_game_20, messageMedia.game.title, true);
        } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            charSequence2 = messageMedia.title;
        } else if (hh7Var8.D == 14) {
            charSequence2 = w50.j("🎧 \u2068", hh7Var8.A1(true), " - ", this.i1.C1(true), "\u2069");
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
            charSequence2 = xhb.b1(oo6.a0(null, null, 2131753902, this.V1 ? size > 1 ? oo6.G(size, "Media", new Object[0]) : oo6.M0(2131753886, null) : size > 1 ? oo6.G(size, "Photos", new Object[0]) : oo6.M0(2131753901, null)));
            i3 = fqd.j9;
        } else if (this.U1 > 1) {
            boolean z2 = this.V1;
            ArrayList arrayList3 = this.j1;
            if (z2) {
                G = oo6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]);
            } else {
                G = oo6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
            }
            charSequence2 = G;
            i3 = fqd.j9;
        } else {
            charSequence2 = charSequence3.toString();
            i3 = fqd.j9;
        }
        if (charSequence2 instanceof String) {
            charSequence2 = ((String) charSequence2).replace('\n', ' ');
        }
        if (hh7.d5(this.i1.k) && TextUtils.isEmpty(this.i1.k.message)) {
            charSequence2 = new SpannableStringBuilder(m0()).append(charSequence2);
        }
        if (z) {
            charSequence2 = s(charSequence2);
        }
        SpannableStringBuilder J2 = J(i, charSequence2, charSequence);
        if (!U()) {
            try {
                J2.setSpan(new yw4(i3, bqdVar), this.c0 ? charSequence.length() + 2 : 0, J2.length(), 33);
                return J2;
            } catch (Exception e2) {
                lk4.g(e2, true);
            }
        }
        return J2;
    }

    public final boolean O() {
        e4f e4fVar = this.w0;
        return (e4fVar == null || ((ArrayList) e4fVar.d).isEmpty()) ? false : true;
    }

    public final boolean Q() {
        if (xg2.Y(this.k2)) {
            return !this.h1;
        }
        if (this.S) {
            return this.d1;
        }
        TLRPC.Chat chat = this.k2;
        return (chat != null && chat.forum && this.Q == null) ? !this.g1 : this.c1;
    }

    public final boolean R() {
        return this.M0 > 0;
    }

    public final boolean T() {
        return this.M0 != 0;
    }

    public boolean U() {
        TLRPC.Chat chat;
        if (R() || this.S0 || (chat = this.k2) == null) {
            return false;
        }
        if (!chat.forum) {
            if (!xg2.p0(chat)) {
                return false;
            }
            if (!xg2.A(this.I0, this.k2, 24)) {
                return false;
            }
        }
        return !this.S;
    }

    public final boolean V() {
        TLRPC.User user;
        if (U() || this.x0.w || (user = this.j2) == null || user.self) {
            return false;
        }
        TLRPC.UserStatus userStatus = user.status;
        int i = this.I0;
        if (userStatus != null && userStatus.expires <= 0 && wp7.w1(i).f0.containsKey(Long.valueOf(this.j2.id))) {
            return true;
        }
        TLRPC.UserStatus userStatus2 = this.j2.status;
        return userStatus2 != null && userStatus2.expires > ConnectionsManager.getInstance(i).getCurrentTime();
    }

    public final boolean W(float f) {
        return !oo6.a0 ? f >= 0.0f && f < ((float) an.M(60.0f)) : f >= ((float) (getMeasuredWidth() - an.M(60.0f))) && f < ((float) getMeasuredWidth());
    }

    public final void Y(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.C3 == z) {
            if (getIsPinned()) {
                return;
            }
            this.C3 = false;
        } else {
            this.C3 = z;
            if (z2) {
                this.B3 = z ? 0.0f : 1.0f;
            } else {
                this.B3 = z ? 1.0f : 0.0f;
            }
            invalidate();
        }
    }

    public final void Z() {
        boolean z = pwa.m1;
        this.p1 = z;
        float f = z ? 0.0f : 1.0f;
        this.G1 = f;
        this.e2.o = f;
        this.w1 = 0.0f;
        this.A1 = false;
        this.B3 = (getIsPinned() && this.C3) ? 1.0f : 0.0f;
        this.A3 = true;
        this.r1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        nn nnVar = this.r4;
        if (nnVar != null && this.A3) {
            nnVar.a();
        }
        nn nnVar2 = this.s4;
        if (nnVar2 == null || !this.A3) {
            return;
        }
        nnVar2.a();
    }

    public final void a0(boolean z, boolean z2) {
        if (this.u2 == null) {
            if (!z) {
                return;
            }
            cb cbVar = new cb(this, getContext(), this.N4, (byte) 1);
            this.u2 = cbVar;
            cbVar.b(-1, fqd.X5, fqd.e7);
            this.u2.setDrawUnchecked(false);
            this.u2.setDrawBackgroundAsArc(3);
            addView(this.u2);
        }
        this.u2.a(z, z2);
        z();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.S8));
        hashSet.add(Integer.valueOf(fqd.c9));
        hashSet.add(Integer.valueOf(fqd.a9));
        hashSet.add(Integer.valueOf(fqd.i9));
        hashSet.add(Integer.valueOf(fqd.R8));
        hashSet.add(Integer.valueOf(fqd.d9));
        hashSet.add(Integer.valueOf(fqd.j9));
        hashSet.add(Integer.valueOf(fqd.e9));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.X5));
        hashSet.add(Integer.valueOf(fqd.e7));
        hashSet.add(Integer.valueOf(fqd.X8));
        hashSet.add(Integer.valueOf(fqd.W8));
        hashSet.add(Integer.valueOf(fqd.S5));
        hashSet.add(Integer.valueOf(fqd.m9));
        hashSet.add(Integer.valueOf(fqd.T8));
        hashSet.add(Integer.valueOf(fqd.h9));
        hashSet.add(Integer.valueOf(fqd.g9));
        hashSet.add(Integer.valueOf(fqd.f9));
        hashSet.add(Integer.valueOf(fqd.b9));
        hashSet.add(Integer.valueOf(fqd.t9));
        hashSet.add(Integer.valueOf(fqd.xi));
        hashSet.add(Integer.valueOf(fqd.Bi));
        hashSet.add(Integer.valueOf(fqd.P8));
        hashSet.add(Integer.valueOf(fqd.O8));
        hashSet.add(Integer.valueOf(fqd.uk));
        hashSet.add(Integer.valueOf(fqd.vk));
        hashSet.add(Integer.valueOf(fqd.N8));
        hashSet.add(Integer.valueOf(fqd.Nk));
        hashSet.add(Integer.valueOf(fqd.Mk));
        hashSet.add(Integer.valueOf(fqd.Q8));
    }

    public final void b0(long j, hh7 hh7Var, int i, boolean z, boolean z2) {
        if (this.K0 != j) {
            this.B4 = -1;
        }
        this.K0 = j;
        this.F4 = System.currentTimeMillis();
        this.i1 = hh7Var;
        this.y2 = z;
        this.Q0 = false;
        this.U0 = i;
        if (hh7Var != null) {
            int i2 = hh7Var.k.edit_date;
        }
        this.V0 = 0;
        this.W0 = false;
        this.o1 = hh7Var != null ? hh7Var.i1() : 0;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = 0;
        this.a1 = hh7Var != null && hh7Var.R4();
        hh7 hh7Var2 = this.i1;
        if (hh7Var2 != null) {
            this.b1 = hh7Var2.k.send_state;
        }
        i0(0, z2);
    }

    public final void c0(TLRPC.Dialog dialog, int i, int i2) {
        if (this.K0 != dialog.id) {
            ValueAnimator valueAnimator = this.E4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.E4.cancel();
            }
            this.D4 = false;
            this.B4 = -1;
        }
        this.K0 = dialog.id;
        this.F4 = System.currentTimeMillis();
        this.Q0 = true;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            this.N0 = dialog.community_id;
        } else {
            this.N0 = 0L;
        }
        if (dialog instanceof TLRPC.TL_dialogFolder) {
            this.M0 = ((TLRPC.TL_dialogFolder) dialog).folder.id;
            ue9 ue9Var = this.i2;
            if (ue9Var != null) {
                ue9Var.H = this;
                ue9Var.h();
            }
        } else {
            this.M0 = 0;
        }
        this.m1 = i;
        boolean z = i == 3;
        Runnable runnable = this.d5;
        if (z != (runnable != null)) {
            if (z) {
                this.d5 = q28.f(this.I0).h(this, q28.o3, new xi2(this, (byte) 29));
            } else if (runnable != null) {
                runnable.run();
                this.d5 = null;
            }
        }
        if (this.w0 == null) {
            this.w0 = new e4f(this);
        }
        this.n1 = i2;
        this.o1 = 0;
        if (i0(0, false)) {
            requestLayout();
        }
        x();
        w();
        u();
        z();
    }

    public final void d0(TLRPC.TL_forumTopic tL_forumTopic, long j, hh7 hh7Var, boolean z, boolean z2) {
        ue9 ue9Var;
        this.Q = tL_forumTopic;
        this.S = tL_forumTopic != null;
        if (this.K0 != j) {
            this.B4 = -1;
        }
        Drawable drawable = hh7Var.j2[0];
        if (drawable instanceof fx4) {
            ((fx4) drawable).b(tL_forumTopic.icon_color);
        }
        this.K0 = j;
        this.F4 = System.currentTimeMillis();
        this.i1 = hh7Var;
        this.Q0 = false;
        this.j0 = z;
        this.U0 = hh7Var.k.date;
        this.W0 = false;
        this.o1 = hh7Var.i1();
        this.a1 = hh7Var.R4();
        hh7 hh7Var2 = this.i1;
        if (hh7Var2 != null) {
            this.b1 = hh7Var2.k.send_state;
        }
        if (!z2) {
            this.B4 = -1;
        }
        if (tL_forumTopic != null) {
            this.j1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.Q;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (ue9Var = this.i2) != null) {
            ue9Var.H = this;
            ue9Var.h();
        }
        i0(0, z2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.S && !this.I && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.x0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void f0(int i, hh7 hh7Var) {
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = hh7Var.p0;
        TLObject tLObject = hh7Var.n0;
        if (hh7Var.J4()) {
            TL_stories.StoryItem storyItem = hh7Var.k.media.storyItem;
            if (storyItem == null || (messageMedia = storyItem.media) == null) {
                return;
            }
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                arrayList = document.thumbs;
                tLObject = document;
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    arrayList = photo.sizes;
                    tLObject = photo;
                }
            }
        }
        TLRPC.PhotoSize T = gk4.T(arrayList);
        if (T == null) {
            T = gk4.y(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize y = gk4.y(arrayList, an.b1(false), false, null, true);
        TLRPC.PhotoSize photoSize = T != y ? y : null;
        if (photoSize == null || !bx3.q(this.I0).d(hh7Var)) {
            photoSize = T;
        }
        if (T != null) {
            this.V1 = this.V1 || hh7.X4(hh7Var.k) || hh7Var.s4();
            int i2 = this.U1;
            if (i2 < 3) {
                this.U1 = i2 + 1;
                this.a2[i] = (hh7.X4(hh7Var.k) || hh7Var.s4()) && !hh7Var.C2();
                this.b2[i] = hh7Var.C2();
                int i3 = (hh7Var.D != 1 || photoSize == null) ? 0 : photoSize.size;
                String str = hh7Var.C2() ? "5_5_b" : "20_20";
                ImageReceiver[] imageReceiverArr = this.Y1;
                imageReceiverArr[i].Y(mz5.f(photoSize, tLObject), str, mz5.f(T, tLObject), str, null, i3, null, hh7Var, 0);
                imageReceiverArr[i].p0(an.M(hh7Var.s4() ? 18.0f : 2.0f));
                g0(i, hh7Var.V1(30));
                this.b0 = false;
            }
        }
    }

    public final void g0(int i, h6a h6aVar) {
        ImageReceiver imageReceiver = this.Y1[i];
        if (h6aVar == null) {
            imageReceiver.H1 = null;
            return;
        }
        h5a[] h5aVarArr = this.Z1;
        if (h5aVarArr[i] == null) {
            h5aVarArr[i] = new h5a();
        }
        h5a h5aVar = h5aVarArr[i];
        h5aVar.f(h6aVar, 0L);
        imageReceiver.H1 = new db2((Object) h5aVar, (Object) imageReceiver, (byte) 24);
    }

    public float getClipProgress() {
        return this.w1;
    }

    public int getCurrentDialogFolderId() {
        return this.M0;
    }

    public long getDialogId() {
        return this.K0;
    }

    public boolean getHasUnread() {
        return this.V0 != 0 || this.W0;
    }

    public boolean getIsMuted() {
        return this.c1;
    }

    public boolean getIsPinned() {
        return this.E3 || this.F3;
    }

    public hh7 getMessage() {
        return this.i1;
    }

    public int getMessageId() {
        return this.o1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r2 != r9) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getMessageNameString() {
        TLRPC.Chat O0;
        TLRPC.User user;
        String str;
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        String str2;
        hh7 hh7Var;
        TLRPC.Message message2;
        TLRPC.User b2;
        hh7 hh7Var2;
        TLRPC.Message message3;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Message message4;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        TLRPC.MessageFwdHeader messageFwdHeader4;
        hh7 hh7Var3 = this.i1;
        if (hh7Var3 != null) {
            long d1 = hh7Var3.d1();
            int i = this.I0;
            long e = aee.h(i).e();
            if (!this.u0 && this.K0 == e) {
                long W1 = this.i1.W1();
                if (W1 != e) {
                    if (W1 != 2666000) {
                        TLRPC.Message message5 = this.i1.k;
                        if (message5 != null && (messageFwdHeader4 = message5.fwd_from) != null) {
                            long n = cm3.n(messageFwdHeader4.saved_from_id);
                            if (n == 0) {
                                n = cm3.n(this.i1.k.fwd_from.from_id);
                            }
                            if (n > 0) {
                            }
                        }
                        d1 = W1;
                    }
                }
            }
            if (this.u0 && (message4 = this.i1.k) != null && (messageFwdHeader3 = message4.fwd_from) != null) {
                d1 = cm3.n(messageFwdHeader3.saved_from_id);
                if (d1 == 0) {
                    d1 = cm3.n(this.i1.k.fwd_from.from_id);
                }
            }
            if (cm3.D(d1)) {
                user = wp7.w1(i).b2(Long.valueOf(d1));
                O0 = null;
            } else {
                O0 = wp7.w1(i).O0(Long.valueOf(-d1));
                user = null;
            }
            long j = this.K0;
            if (j != e) {
                if (j == 489000 && (hh7Var2 = this.i1) != null && (message3 = hh7Var2.k) != null && (messageFwdHeader2 = message3.fwd_from) != null) {
                    String str3 = messageFwdHeader2.from_name;
                    if (str3 != null) {
                        return an.V(str3);
                    }
                    long n2 = cm3.n(messageFwdHeader2.from_id);
                    if (cm3.D(n2)) {
                        return nee.r(wp7.w1(i).b2(Long.valueOf(n2)));
                    }
                    TLRPC.Chat O02 = wp7.w1(i).O0(Long.valueOf(-n2));
                    return O02 == null ? "" : O02.title;
                }
                if (this.i1.a4() && user != null) {
                    return oo6.M0(2131750383, null);
                }
                if (!this.u0 && (hh7Var = this.i1) != null && (message2 = hh7Var.k) != null && (message2.from_id instanceof TLRPC.TL_peerUser) && (b2 = wp7.w1(i).b2(Long.valueOf(this.i1.k.from_id.user_id))) != null) {
                    return an.V(nee.k(b2, true).replace("\n", ""));
                }
                hh7 hh7Var4 = this.i1;
                return (hh7Var4 == null || (message = hh7Var4.k) == null || (messageFwdHeader = message.fwd_from) == null || (str2 = messageFwdHeader.from_name) == null) ? user != null ? (this.v2 || pwa.l1) ? nee.z(user) ? oo6.M0(2131748970, null) : an.V(a03.m(0, user.first_name, user.last_name).replace("\n", "")) : an.V(nee.k(user, true).replace("\n", "")) : (O0 == null || (str = O0.title) == null) ? "DELETED" : an.V(str.replace("\n", "")) : an.V(str2);
            }
            if (user != null) {
                return an.V(nee.k(user, true).replace("\n", ""));
            }
            if (O0 != null) {
                return an.V(O0.title.replace("\n", ""));
            }
        }
        return null;
    }

    public long getStarsPrice() {
        return this.t2;
    }

    @Override // android.view.View
    public float getTranslationX() {
        return this.z1;
    }

    public final void h0() {
        ue9 ue9Var = this.i2;
        if (ue9Var != null) {
            if (this.S) {
                ue9Var.K = an.M(24.0f);
                this.i2.L = an.M(24.0f);
                this.i2.M = 0.0f;
            } else {
                ml3 ml3Var = this.x0;
                RectF rectF = ml3Var.F;
                RectF rectF2 = ml3Var.F;
                ue9Var.K = rectF.centerY();
                this.i2.L = rectF2.centerX();
                this.i2.M = rectF2.width() / 2.0f;
                if (!wp7.w1(this.I0).S1().h.isEmpty()) {
                    this.i2.M -= an.O(3.5f);
                }
                ue9 ue9Var2 = this.i2;
                this.c2.p();
                ue9Var2.getClass();
            }
            ue9 ue9Var3 = this.i2;
            if (ue9Var3.E || ue9Var3.I == null) {
                return;
            }
            AnimatorSet animatorSet = ue9Var3.B;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                ue9Var3.B.cancel();
            }
            ue9Var3.E = true;
            ue9Var3.F = true;
            ue9Var3.D = 0.0f;
            ue9Var3.I.getTranslationY();
            Typeface typeface = an.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new se9(ue9Var3, (byte) 3));
            ofFloat.setInterpolator(c93.h);
            ofFloat.setDuration(250L);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new se9(ue9Var3, (byte) 4));
            c93 c93Var = c93.j;
            ofFloat2.setInterpolator(c93Var);
            ofFloat2.setDuration(150L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new se9(ue9Var3, (byte) 5));
            ofFloat3.setInterpolator(c93Var);
            ofFloat3.setDuration(135L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            ue9Var3.B = animatorSet2;
            animatorSet2.addListener(new f49((Object) ue9Var3, (byte) 5));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3);
            animatorSet3.setStartDelay(180L);
            ue9Var3.B.playTogether(ofFloat, animatorSet3);
            ue9Var3.B.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0a90  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0a9c  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0b06  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0b08  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0a9e  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0a92  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0863  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ab  */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v16 */
    /* JADX WARN: Type inference failed for: r27v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i0(int i, boolean z) {
        boolean z2;
        ImageReceiver imageReceiver;
        long j;
        boolean z3;
        boolean z4;
        ImageReceiver imageReceiver2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int i2;
        long j2;
        int i3;
        boolean z11;
        ImageReceiver imageReceiver3;
        boolean z12;
        int i4;
        hh7 hh7Var;
        boolean z13;
        boolean z14;
        float f;
        int M;
        TLRPC.User user;
        boolean z15;
        TLRPC.Chat chat;
        boolean z16;
        String str;
        TLRPC.Chat O0;
        hh7 hh7Var2;
        ArrayList v3;
        hh7 hh7Var3;
        boolean z17;
        boolean z18;
        boolean z19;
        hh7 hh7Var4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TLRPC.Chat chat2;
        HashMap hashMap;
        hh7 hh7Var5;
        long j3;
        boolean z20;
        int i11;
        cp7 cp7Var;
        int i12;
        cp7 cp7Var2;
        vl3 vl3Var;
        cp7 cp7Var3;
        String str2;
        boolean z21;
        boolean z22;
        hh7 hh7Var6;
        int i13;
        hh7 hh7Var7;
        boolean U = U();
        this.o0 = 0;
        pl3 pl3Var = this.J0;
        ImageReceiver imageReceiver4 = this.c2;
        je0 je0Var = this.e2;
        int i14 = this.I0;
        if (pl3Var != null) {
            this.U0 = pl3Var.h;
            byte b = pl3Var.d;
            this.a1 = b != 0;
            this.V0 = b;
            this.E3 = pl3Var.e;
            this.c1 = pl3Var.f;
            this.g1 = false;
            this.h1 = false;
            je0Var.j(pl3Var.c, pl3Var.a, null, null);
            if (this.I) {
                imageReceiver4.d0(null, "50_50", this.J, null, 0L);
            } else {
                imageReceiver4.d0(null, "50_50", je0Var, null, 0L);
            }
            int i15 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.Y1;
                if (i15 >= imageReceiverArr.length) {
                    break;
                }
                imageReceiverArr[i15].f0(null);
                i15++;
            }
            this.y = false;
            this.H = false;
            imageReceiver4.p0(an.M(26.0f));
            this.e1 = false;
            z15 = false;
            z8 = false;
            z9 = false;
            f = 0.0f;
        } else {
            int i16 = this.V0;
            boolean z23 = this.Y0 != 0;
            boolean z24 = this.W0;
            this.g1 = false;
            this.h1 = false;
            this.L4 = -1;
            boolean z25 = this.Q0;
            int[] iArr = h1e.w;
            boolean z26 = z23;
            if (z25) {
                j = 0;
                TLRPC.Dialog dialog = (TLRPC.Dialog) wp7.w1(i14).W.f(this.K0);
                if (dialog != null) {
                    this.L4 = dialog.read_outbox_max_id;
                    this.o0 = dialog.ttl_period;
                    if (i == 0) {
                        this.k1 = wp7.w1(i14).A0.f(dialog.id) != null;
                        ArrayList arrayList = (ArrayList) wp7.w1(i14).X.f(dialog.id);
                        this.j1 = arrayList;
                        hh7 hh7Var8 = (arrayList == null || arrayList.size() <= 0) ? null : (hh7) this.j1.get(0);
                        this.i1 = hh7Var8;
                        this.a1 = hh7Var8 != null && hh7Var8.R4();
                        TLRPC.Chat O02 = wp7.w1(i14).O0(Long.valueOf(-dialog.id));
                        if (O02 == null || !(O02.forum || (O02.monoforum && xg2.A(i14, O02, 24)))) {
                            imageReceiver = imageReceiver4;
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                this.V0 = ms7.b0(i14).P;
                                this.X0 = 0;
                                this.Y0 = 0;
                                this.Z0 = 0;
                            } else {
                                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                                    z22 = true;
                                    fn6 S0 = wp7.w1(i14).S0(-dialog.id);
                                    this.V0 = S0.a;
                                    this.X0 = S0.b;
                                    this.Y0 = S0.c;
                                    this.Z0 = S0.d;
                                    this.h1 = S0.e;
                                } else {
                                    z22 = true;
                                    this.V0 = dialog.unread_count;
                                    this.X0 = dialog.unread_mentions_count;
                                    this.Y0 = dialog.unread_reactions_count;
                                    this.Z0 = dialog.unread_poll_votes_count;
                                }
                                if (xg2.p0(O02)) {
                                    this.X0 = 0;
                                }
                                this.W0 = dialog.unread_mark;
                                hh7Var6 = this.i1;
                                if (hh7Var6 != null) {
                                    int i17 = hh7Var6.k.edit_date;
                                }
                                this.U0 = dialog.last_message_date;
                                i13 = this.m1;
                                if (i13 != 7 || i13 == 8) {
                                    cp7 cp7Var4 = wp7.w1(i14).Q[this.m1 != 8 ? z22 ? 1 : 0 : (char) 0];
                                    this.E3 = (cp7Var4 != null || cp7Var4.j.indexOfKey(dialog.id) < 0) ? false : z22 ? 1 : 0;
                                } else {
                                    this.E3 = (this.M0 == 0 && dialog.pinned) ? z22 ? 1 : 0 : false;
                                }
                                hh7Var7 = this.i1;
                                z21 = z22;
                                if (hh7Var7 != null) {
                                    this.b1 = hh7Var7.k.send_state;
                                    z21 = z22;
                                }
                            }
                        } else {
                            imageReceiver = imageReceiver4;
                            wp7.w1(i14).m4.i(O02.id);
                            this.V0 = iArr[0];
                            this.X0 = iArr[1];
                            this.Y0 = iArr[2];
                            this.g1 = iArr[3] != 0;
                            this.Z0 = iArr[4];
                        }
                        z22 = true;
                        if (xg2.p0(O02)) {
                        }
                        this.W0 = dialog.unread_mark;
                        hh7Var6 = this.i1;
                        if (hh7Var6 != null) {
                        }
                        this.U0 = dialog.last_message_date;
                        i13 = this.m1;
                        if (i13 != 7) {
                        }
                        cp7 cp7Var42 = wp7.w1(i14).Q[this.m1 != 8 ? z22 ? 1 : 0 : (char) 0];
                        this.E3 = (cp7Var42 != null || cp7Var42.j.indexOfKey(dialog.id) < 0) ? false : z22 ? 1 : 0;
                        hh7Var7 = this.i1;
                        z21 = z22;
                        if (hh7Var7 != null) {
                        }
                    } else {
                        z21 = true;
                        imageReceiver = imageReceiver4;
                    }
                } else {
                    z21 = true;
                    imageReceiver = imageReceiver4;
                    this.V0 = 0;
                    this.X0 = 0;
                    this.Y0 = 0;
                    this.Z0 = 0;
                    this.U0 = 0;
                    this.k1 = false;
                }
                z2 = z21;
                if (this.K0 != 0) {
                    int i18 = x2a.V;
                    z2 = z21;
                }
            } else {
                z2 = 1;
                imageReceiver = imageReceiver4;
                j = 0;
                this.E3 = false;
            }
            TLRPC.TL_forumTopic tL_forumTopic = this.Q;
            if (tL_forumTopic != null) {
                this.V0 = tL_forumTopic.unread_count;
                this.X0 = tL_forumTopic.unread_mentions_count;
                this.Y0 = tL_forumTopic.unread_reactions_count;
                this.Z0 = tL_forumTopic.unread_poll_votes_count;
            }
            if (this.m1 == 2) {
                this.E3 = false;
            }
            e4f e4fVar = this.w0;
            if (e4fVar != null) {
                boolean isEmpty = ((ArrayList) e4fVar.d).isEmpty();
                e4f e4fVar2 = this.w0;
                int i19 = this.m1;
                z3 = false;
                long j4 = this.K0;
                ul3 ul3Var = (ul3) e4fVar2.b;
                ArrayList arrayList2 = (ArrayList) e4fVar2.c;
                ArrayList arrayList3 = (ArrayList) e4fVar2.d;
                k5 a = k5.a(i14);
                wp7 w1 = wp7.w1(i14);
                z4 = z24;
                cp7[] cp7VarArr = w1.Q;
                if (w1.s4 && aee.h(a.a).p()) {
                    ArrayList arrayList4 = w1.L0;
                    if (i19 == 7) {
                        cp7Var = cp7VarArr[0];
                        i11 = 8;
                    } else {
                        i11 = 8;
                        cp7Var = i19 == 8 ? cp7VarArr[z2] : null;
                    }
                    arrayList2.clear();
                    imageReceiver2 = imageReceiver;
                    if (i19 == 0 || i19 == 7 || i19 == i11) {
                        int i20 = 0;
                        while (i20 < arrayList4.size()) {
                            cp7 cp7Var5 = (cp7) arrayList4.get(i20);
                            if (cp7Var5 != null) {
                                cp7Var2 = cp7Var;
                                i12 = i20;
                                if (cp7Var5 != cp7Var2 && cp7Var5.m >= 0 && cp7Var5.a(a, j4)) {
                                    arrayList2.add(cp7Var5);
                                }
                            } else {
                                i12 = i20;
                                cp7Var2 = cp7Var;
                            }
                            i20 = i12 + 1;
                            cp7Var = cp7Var2;
                        }
                    }
                    int i21 = 0;
                    z20 = false;
                    while (i21 < arrayList3.size()) {
                        vl3 vl3Var2 = (vl3) arrayList3.get(i21);
                        int i22 = 0;
                        while (true) {
                            if (i22 >= arrayList2.size()) {
                                cp7Var3 = null;
                                break;
                            }
                            if (((cp7) arrayList2.get(i22)).a == vl3Var2.a) {
                                cp7Var3 = (cp7) arrayList2.get(i22);
                                break;
                            }
                            i22++;
                        }
                        if (cp7Var3 == null) {
                            arrayList3.remove(i21);
                            i21--;
                        } else {
                            if (cp7Var3.m != vl3Var2.b || ((str2 = cp7Var3.b) != null && vl3Var2.c != null && str2.length() != vl3Var2.c.i().length())) {
                                arrayList3.set(i21, vl3.b(ul3Var, cp7Var3));
                            }
                            i21++;
                        }
                        z20 = z2;
                        i21++;
                    }
                    for (int i23 = 0; i23 < arrayList2.size(); i23++) {
                        cp7 cp7Var6 = (cp7) arrayList2.get(i23);
                        int i24 = 0;
                        while (true) {
                            if (i24 >= arrayList3.size()) {
                                vl3Var = null;
                                break;
                            }
                            if (((vl3) arrayList3.get(i24)).a == cp7Var6.a) {
                                vl3Var = (vl3) arrayList3.get(i24);
                                break;
                            }
                            i24++;
                        }
                        if (vl3Var == null) {
                            arrayList3.add(i23, vl3.b(ul3Var, cp7Var6));
                            z20 = z2;
                        }
                    }
                    arrayList2.clear();
                } else {
                    imageReceiver2 = imageReceiver;
                    boolean isEmpty2 = arrayList3.isEmpty();
                    arrayList3.clear();
                    z20 = !isEmpty2;
                }
                if (z20) {
                    z5 = isEmpty != ((ArrayList) this.w0.d).isEmpty() ? z2 : false;
                    z6 = z5;
                    z7 = z2;
                    if (i == 0) {
                        TLRPC.User user2 = this.j2;
                        if (user2 != null && !wp7.O2(user2) && !this.j2.bot && (i & 4) != 0) {
                            this.j2 = wp7.w1(i14).b2(Long.valueOf(this.j2.id));
                            if (this.E0 != V()) {
                                z7 = z2;
                            }
                        }
                        int i25 = wp7.A5;
                        if ((524288 & i) != 0) {
                            TLRPC.User user3 = this.j2;
                            nn nnVar = this.r4;
                            if (user3 != null) {
                                TLRPC.User b2 = wp7.w1(i14).b2(Long.valueOf(this.j2.id));
                                this.j2 = b2;
                                if (b2 == null || cm3.f(b2.emoji_status) == j) {
                                    this.H2 = true;
                                    nnVar.g(a19.d().e, z);
                                    nnVar.m(z3, z);
                                } else {
                                    this.H2 = z2;
                                    nnVar.j(cm3.f(this.j2.emoji_status), z);
                                    nnVar.m(cm3.A(this.j2.emoji_status), z);
                                }
                                j3 = cm3.c(this.j2);
                                z7 = true;
                            } else {
                                j3 = j;
                            }
                            if (this.k2 != null) {
                                TLRPC.Chat O03 = wp7.w1(i14).O0(Long.valueOf(this.k2.id));
                                this.k2 = O03;
                                if (O03 == null || cm3.f(O03.emoji_status) == j) {
                                    this.H2 = true;
                                    nnVar.g(a19.d().e, z);
                                    nnVar.m(false, z);
                                } else {
                                    this.H2 = true;
                                    nnVar.j(cm3.f(this.k2.emoji_status), z);
                                    nnVar.m(cm3.A(this.k2.emoji_status), z);
                                }
                                j3 = cm3.c(this.k2);
                                z7 = true;
                            }
                            boolean z27 = this.o4;
                            nn nnVar2 = this.s4;
                            if (j3 != j) {
                                z27 = !z27;
                                nnVar2.j(j3, z);
                            } else {
                                nnVar2.g(null, z);
                            }
                            z17 = z7;
                            z18 = z27;
                        } else {
                            z17 = z7;
                            z18 = false;
                        }
                        if ((this.Q0 || this.S) && (i & 64) != 0) {
                            CharSequence G1 = wp7.w1(i14).G1(this.K0, getTopicId(), true);
                            CharSequence charSequence = this.m2;
                            if (charSequence == null ? G1 != null : !(G1 != null && charSequence.equals(G1))) {
                                z18 = true;
                            }
                        }
                        if (!z18 && (32768 & i) != 0 && (hh7Var5 = this.i1) != null && hh7Var5.v != this.l1) {
                            z18 = true;
                        }
                        if (!z18 && (i & TLObject.FLAG_13) != 0 && this.k2 != null) {
                            TLRPC.Chat O04 = wp7.w1(i14).O0(Long.valueOf(this.k2.id));
                            if ((O04 != null && O04.call_active && O04.call_not_empty) != this.z2) {
                                z18 = true;
                            }
                        }
                        if (!z18 && (i & 2) != 0 && ((chat2 = this.k2) == null || (chat2.monoforum && xg2.A(i14, chat2, 24)))) {
                            tl3 tl3Var = this.R4;
                            if (tl3Var != null && (hashMap = tl3Var.f) != null && !hashMap.isEmpty()) {
                                for (Map.Entry entry : tl3Var.f.entrySet()) {
                                    ((ye0) entry.getValue()).c(((Long) entry.getKey()).longValue());
                                }
                            }
                            z18 = true;
                        }
                        if (!z18 && (i & 1) != 0 && this.k2 == null) {
                            z18 = true;
                        }
                        if (!z18 && (i & 8) != 0 && this.j2 == null) {
                            z18 = true;
                        }
                        if (!z18 && (i & 16) != 0 && this.j2 == null) {
                            z18 = true;
                        }
                        if (!z18) {
                            hh7 hh7Var9 = this.i1;
                            if (hh7Var9 != null && this.a1 != hh7Var9.R4()) {
                                this.a1 = this.i1.R4();
                                z18 = true;
                            }
                            if (this.Q0) {
                                TLRPC.Dialog dialog2 = (TLRPC.Dialog) wp7.w1(i14).W.f(this.K0);
                                TLRPC.Chat O05 = dialog2 == null ? null : wp7.w1(i14).O0(Long.valueOf(-dialog2.id));
                                if (O05 == null || !(O05.forum || (O05.monoforum && xg2.A(i14, O05, 24)))) {
                                    z8 = z5;
                                    z9 = z6;
                                    if (dialog2 instanceof TLRPC.TL_dialogFolder) {
                                        i7 = ms7.b0(i14).P;
                                        z19 = z17;
                                    } else if (dialog2 instanceof TLRPC.TL_dialogCommunity) {
                                        z19 = z17;
                                        fn6 S02 = wp7.w1(i14).S0(-dialog2.id);
                                        int i26 = S02.a;
                                        int i27 = S02.b;
                                        int i28 = S02.c;
                                        int i29 = S02.d;
                                        this.h1 = S02.e;
                                        i7 = i26;
                                        i8 = i27;
                                        i9 = i28;
                                        i10 = i29;
                                    } else {
                                        z19 = z17;
                                        if (dialog2 != null) {
                                            i7 = dialog2.unread_count;
                                            i8 = dialog2.unread_mentions_count;
                                            i9 = dialog2.unread_reactions_count;
                                            i10 = dialog2.unread_poll_votes_count;
                                        } else {
                                            i7 = 0;
                                        }
                                    }
                                    i8 = 0;
                                    i9 = 0;
                                    i10 = 0;
                                } else {
                                    z8 = z5;
                                    z9 = z6;
                                    wp7.w1(i14).m4.i(O05.id);
                                    i7 = iArr[0];
                                    i8 = iArr[1];
                                    int i30 = iArr[2];
                                    this.g1 = iArr[3] != 0;
                                    i10 = iArr[4];
                                    z19 = z17;
                                    i9 = i30;
                                }
                                if (xg2.p0(O05)) {
                                    i8 = 0;
                                }
                                if (dialog2 != null && (this.V0 != i7 || this.W0 != dialog2.unread_mark || this.X0 != i8 || this.Y0 != i9)) {
                                    this.V0 = i7;
                                    this.X0 = i8;
                                    this.W0 = dialog2.unread_mark;
                                    this.Y0 = i9;
                                    this.Z0 = i10;
                                    z18 = true;
                                }
                                if (!z18 && (i & TLObject.FLAG_12) != 0 && (hh7Var4 = this.i1) != null) {
                                    i5 = this.b1;
                                    i6 = hh7Var4.k.send_state;
                                    if (i5 != i6) {
                                        this.b1 = i6;
                                        z18 = true;
                                    }
                                }
                                if (z18) {
                                    invalidate();
                                    return z9;
                                }
                                z10 = z19;
                            }
                        }
                        z8 = z5;
                        z9 = z6;
                        z19 = z17;
                        if (!z18) {
                            i5 = this.b1;
                            i6 = hh7Var4.k.send_state;
                            if (i5 != i6) {
                            }
                        }
                        if (z18) {
                        }
                    } else {
                        z8 = z5;
                        z9 = z6;
                        z10 = z7;
                    }
                    this.j2 = null;
                    this.k2 = null;
                    this.l2 = null;
                    if (this.N0 != j) {
                        wp7 w12 = wp7.w1(i14);
                        ArrayList arrayList5 = (ArrayList) w12.x.f(this.N0);
                        if (arrayList5 != null) {
                            int size = arrayList5.size();
                            for (int i31 = 0; i31 < size; i31++) {
                                ArrayList arrayList6 = (ArrayList) w12.X.f(((TLRPC.Dialog) arrayList5.get(i31)).id);
                                if (arrayList6 != null && !arrayList6.isEmpty()) {
                                    hh7Var3 = (hh7) arrayList6.get(0);
                                    break;
                                }
                            }
                        }
                        hh7Var3 = null;
                        this.i1 = hh7Var3;
                    }
                    i2 = this.M0;
                    if (i2 == 0) {
                        this.c1 = false;
                        this.e1 = false;
                        yp3 yp3Var = this.H4;
                        if (yp3Var == null || (v3 = yp3Var.v3(i14, this.m1, i2, false)) == null || v3.isEmpty()) {
                            hh7Var2 = null;
                        } else {
                            int size2 = v3.size();
                            hh7 hh7Var10 = null;
                            for (int i32 = 0; i32 < size2; i32++) {
                                TLRPC.Dialog dialog3 = (TLRPC.Dialog) v3.get(i32);
                                dv6 dv6Var = wp7.w1(i14).X;
                                if (dv6Var != null) {
                                    ArrayList arrayList7 = (ArrayList) dv6Var.f(dialog3.id);
                                    hh7 hh7Var11 = (arrayList7 == null || arrayList7.isEmpty()) ? null : (hh7) arrayList7.get(0);
                                    if (hh7Var11 != null && (hh7Var10 == null || hh7Var11.k.date > hh7Var10.k.date)) {
                                        hh7Var10 = hh7Var11;
                                    }
                                    if (dialog3.pinnedNum == 0 && hh7Var10 != null) {
                                        break;
                                    }
                                }
                            }
                            hh7Var2 = hh7Var10;
                        }
                        this.i1 = hh7Var2;
                        j2 = hh7Var2 != null ? hh7.E0(hh7Var2.k) : j;
                    } else {
                        this.e1 = false;
                        if (this.Q != null) {
                            boolean s2 = wp7.w1(i14).s2(this.K0, j);
                            boolean s22 = wp7.w1(i14).s2(this.K0, this.Q.id);
                            this.d1 = s22;
                            if (s2 == s22) {
                                this.c1 = false;
                                this.e1 = false;
                            } else {
                                this.c1 = s22;
                                this.e1 = !s22;
                            }
                        } else {
                            this.c1 = this.Q0 && wp7.w1(i14).s2(this.K0, (long) getTopicId());
                        }
                        j2 = this.K0;
                        j = 0;
                    }
                    if (j2 != j) {
                        if (cm3.B(j2)) {
                            TLRPC.EncryptedChat c1 = wp7.w1(i14).c1(Integer.valueOf(cm3.h(j2)));
                            this.l2 = c1;
                            if (c1 != null) {
                                this.j2 = wp7.w1(i14).b2(Long.valueOf(this.l2.user_id));
                            }
                        } else if (cm3.D(j2)) {
                            this.j2 = wp7.w1(i14).b2(Long.valueOf(j2));
                        } else {
                            TLRPC.Chat O06 = wp7.w1(i14).O0(Long.valueOf(-j2));
                            this.k2 = O06;
                            if (!this.Q0 && O06 != null && O06.migrated_to != null && (O0 = wp7.w1(i14).O0(Long.valueOf(this.k2.migrated_to.channel_id))) != null) {
                                this.k2 = O0;
                            }
                        }
                        if (this.y2 && this.j2 != null && this.i1.a4()) {
                            this.j2 = wp7.w1(i14).b2(Long.valueOf(aee.h(i14).n));
                        }
                    }
                    this.H = this.R0 && xg2.Y(this.k2) && this.Q0;
                    if (this.M0 == 0) {
                        fqd.s1.setCallback(this);
                        je0Var.f(2);
                        i4 = 2;
                        i3 = i16;
                        z11 = z26;
                        imageReceiver3 = imageReceiver2;
                        z12 = z4;
                        imageReceiver3.c0(null, null, je0Var, null, this.j2, 0);
                    } else {
                        i3 = i16;
                        z11 = z26;
                        imageReceiver3 = imageReceiver2;
                        z12 = z4;
                        i4 = 2;
                        if (!this.R || (hh7Var = this.i1) == null) {
                            TLRPC.User user4 = this.j2;
                            if (user4 != null) {
                                je0Var.q(user4);
                                if (nee.B(this.j2)) {
                                    je0Var.f(12);
                                    imageReceiver3.c0(null, null, je0Var, null, this.j2, 0);
                                } else if (nee.u(this.j2)) {
                                    je0Var.f(21);
                                    imageReceiver3.c0(null, null, je0Var, null, this.j2, 0);
                                } else if (nee.D(this.j2) && this.u0 && !this.t0) {
                                    je0Var.f(22);
                                    imageReceiver3.c0(null, null, je0Var, null, this.j2, 0);
                                } else if (!nee.D(this.j2) || this.y2 || this.t0) {
                                    imageReceiver3.U(this.j2, je0Var, null, true, 1, false);
                                } else {
                                    je0Var.f(1);
                                    imageReceiver3.c0(null, null, je0Var, null, this.j2, 0);
                                }
                            } else {
                                TLRPC.Chat chat3 = this.k2;
                                if (chat3 != null) {
                                    if (chat3.monoforum) {
                                        ix4.o(i14, chat3, je0Var, imageReceiver3);
                                        je0Var.p = 1.0f;
                                    } else {
                                        je0Var.p(chat3);
                                        imageReceiver3.S(chat3, je0Var);
                                    }
                                }
                            }
                        } else {
                            je0Var.o(hh7Var.f1());
                            imageReceiver3.S(this.i1.f1(), je0Var);
                        }
                    }
                    if (z || ((i3 == this.V0 && z12 == this.W0) || (this.Q0 && System.currentTimeMillis() - this.F4 <= 100))) {
                        z13 = z10;
                        z14 = false;
                    } else {
                        ValueAnimator valueAnimator = this.X3;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float[] fArr = new float[i4];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                        this.X3 = ofFloat;
                        ofFloat.addUpdateListener(new kl3(this, (byte) 0));
                        this.X3.addListener(new nl3(this, (byte) 0));
                        if ((i3 == 0 || this.W0) && (this.W0 || !z12)) {
                            this.X3.setDuration(220L);
                            this.X3.setInterpolator(new OvershootInterpolator());
                        } else {
                            int i33 = this.V0;
                            ValueAnimator valueAnimator2 = this.X3;
                            if (i33 == 0) {
                                valueAnimator2.setDuration(150L);
                                this.X3.setInterpolator(c93.f);
                            } else {
                                valueAnimator2.setDuration(430L);
                                this.X3.setInterpolator(c93.f);
                            }
                        }
                        if (this.K3 && this.P3 && this.b4 != null) {
                            String format = String.format("%d", Integer.valueOf(i3));
                            String format2 = String.format("%d", Integer.valueOf(this.V0));
                            if (format.length() == format2.length()) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(format2);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(format2);
                                int i34 = 0;
                                while (i34 < format.length()) {
                                    if (format.charAt(i34) == format2.charAt(i34)) {
                                        int i35 = i34 + 1;
                                        z16 = z10;
                                        spannableStringBuilder.setSpan(new u23((byte) 1), i34, i35, 0);
                                        str = format2;
                                        spannableStringBuilder2.setSpan(new u23((byte) 1), i34, i35, 0);
                                    } else {
                                        z16 = z10;
                                        str = format2;
                                        spannableStringBuilder3.setSpan(new u23((byte) 1), i34, i34 + 1, 0);
                                    }
                                    i34++;
                                    z10 = z16;
                                    format2 = str;
                                }
                                z13 = z10;
                                z14 = false;
                                int max = Math.max(an.M(8.0f), (int) Math.ceil(fqd.J0.measureText(format)));
                                TextPaint textPaint = fqd.J0;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                this.c4 = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                                this.d4 = new StaticLayout(spannableStringBuilder3, fqd.J0, max, alignment, 1.0f, 0.0f, false);
                                this.e4 = new StaticLayout(spannableStringBuilder2, fqd.J0, max, alignment, 1.0f, 0.0f, false);
                            } else {
                                z13 = z10;
                                z14 = false;
                                this.c4 = this.b4;
                            }
                        } else {
                            z13 = z10;
                            z14 = false;
                        }
                        this.T3 = this.S3;
                        this.U3 = this.R3;
                        this.V3 = this.V0 > i3 ? true : z14;
                        this.X3.start();
                    }
                    this.W3.a(this.Z0 == 0 ? true : z14, z);
                    boolean z28 = this.Y0 == 0 ? true : z14;
                    if (z || z28 == z11) {
                        f = 0.0f;
                    } else {
                        ValueAnimator valueAnimator3 = this.Y3;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        f = 0.0f;
                        this.a4 = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.Y3 = ofFloat2;
                        ofFloat2.addUpdateListener(new kl3(this, (byte) 1));
                        this.Y3.addListener(new nl3(this, (byte) 1));
                        ValueAnimator valueAnimator4 = this.Y3;
                        if (z28) {
                            valueAnimator4.setDuration(220L);
                            this.Y3.setInterpolator(new OvershootInterpolator());
                        } else {
                            valueAnimator4.setDuration(150L);
                            this.Y3.setInterpolator(c93.f);
                        }
                        this.Y3.start();
                    }
                    if (!T() && (chat = this.k2) != null && chat.monoforum) {
                        z14 = true;
                    }
                    this.y = z14;
                    if (!z14) {
                        M = 1;
                    } else if (this.H) {
                        M = an.M(12.0f);
                    } else {
                        TLRPC.Chat chat4 = this.k2;
                        M = ((chat4 == null || !chat4.forum || this.M0 != 0 || this.R) && (this.u0 || (user = this.j2) == null || !user.self || !wp7.w1(i14).V3)) ? an.M(28.0f) : an.M(16.0f);
                    }
                    imageReceiver3.p0(M);
                    z15 = z13;
                }
            } else {
                z3 = false;
                z4 = z24;
                imageReceiver2 = imageReceiver;
            }
            z5 = z3;
            z6 = z5;
            z7 = z6;
            if (i == 0) {
            }
            this.j2 = null;
            this.k2 = null;
            this.l2 = null;
            if (this.N0 != j) {
            }
            i2 = this.M0;
            if (i2 == 0) {
            }
            if (j2 != j) {
            }
            this.H = this.R0 && xg2.Y(this.k2) && this.Q0;
            if (this.M0 == 0) {
            }
            if (z) {
            }
            z13 = z10;
            z14 = false;
            this.W3.a(this.Z0 == 0 ? true : z14, z);
            if (this.Y0 == 0) {
            }
            if (z) {
            }
            f = 0.0f;
            if (!T()) {
                z14 = true;
            }
            this.y = z14;
            if (!z14) {
            }
            imageReceiver3.p0(M);
            z15 = z13;
        }
        boolean z29 = (this.S || (getMeasuredWidth() == 0 && getMeasuredHeight() == 0)) ? z8 : true;
        if (!z15) {
            int i36 = this.x0.y;
            epb.r(wp7.w1(i14).S1(), getDialogId());
        }
        if (!z) {
            this.f1 = (this.c1 || this.e1) ? 1.0f : f;
            ValueAnimator valueAnimator5 = this.X3;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
        }
        invalidate();
        if (U() != U) {
            z9 = true;
        }
        if (z29) {
            if (this.A3) {
                t();
            } else {
                this.D0 = true;
            }
        }
        k0(z);
        return z9;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (gvb.A1) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable == this.B1 || drawable == fqd.s1) {
            invalidate(drawable.getBounds());
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f5  */
    /* JADX WARN: Type inference failed for: r32v0, types: [ul3] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [int] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3, types: [h6a, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r8v11, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r8v13, types: [org.telegram.tgnet.TLRPC$Photo] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0() {
        TLRPC.Message message;
        int i;
        ArrayList<TLRPC.PhotoSize> arrayList;
        boolean z;
        ?? r8;
        TLRPC.PhotoSize T;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize y;
        boolean z2;
        TLRPC.PhotoSize photoSize2;
        ArrayList<TLRPC.PhotoSize> arrayList2;
        hh7 hh7Var = this.i1;
        if (hh7Var != null) {
            String I1 = wp7.w1(hh7Var.K1).I1(this.i1.k.restriction_reason);
            hh7 hh7Var2 = this.i1;
            ?? r3 = 0;
            int i2 = 3;
            boolean z3 = false;
            if (hh7Var2 != null && (message = hh7Var2.k) != null) {
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                    this.U1 = 0;
                    this.V1 = false;
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < tL_messageMediaPaidMedia.extended_media.size() && this.U1 < i2) {
                        TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i3);
                        boolean z4 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
                        boolean[] zArr = this.b2;
                        boolean[] zArr2 = this.a2;
                        ImageReceiver[] imageReceiverArr = this.Y1;
                        if (z4) {
                            i = i4 + 1;
                            TLRPC.PhotoSize photoSize3 = ((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb;
                            r3 = r3;
                            r3 = r3;
                            if (i4 < i2 && photoSize3 != null) {
                                this.V1 = z3;
                                int i5 = this.U1;
                                r3 = r3;
                                if (i5 < i2) {
                                    this.U1 = i5 + 1;
                                    zArr2[i4] = z3;
                                    zArr[i4] = true;
                                    imageReceiverArr[i4].Y(mz5.f(photoSize3, this.i1.k), "2_2_b", null, null, null, 0L, null, this.i1, 0);
                                    imageReceiverArr[i4].p0(an.M(2.0f));
                                    g0(i4, r3);
                                    this.b0 = z3;
                                    r3 = r3;
                                }
                            }
                        } else if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                            i = i4 + 1;
                            TLRPC.MessageMedia messageMedia2 = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
                            if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                ?? r82 = messageMedia2.photo;
                                arrayList = r82.sizes;
                                arrayList2 = r82;
                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                                boolean W4 = hh7.W4(messageMedia2.document);
                                TLRPC.Document document = messageMedia2.document;
                                z = W4;
                                arrayList = document.thumbs;
                                r8 = document;
                                T = gk4.T(arrayList);
                                if (T == null) {
                                    T = gk4.y(arrayList, 40, z3, r3, z3);
                                }
                                photoSize = T;
                                y = gk4.y(arrayList, an.b1(z3), z3, r3, true);
                                if (photoSize == y) {
                                    y = r3;
                                }
                                if (y == null) {
                                    z2 = z3;
                                    TLRPC.PhotoSize photoSize4 = y;
                                    if (bx3.q(this.I0).c(1, y.size)) {
                                        photoSize2 = photoSize4;
                                        if (photoSize != null) {
                                            this.V1 = (this.V1 || z) ? true : z2;
                                            int i6 = this.U1;
                                            if (i6 < 3) {
                                                this.U1 = i6 + 1;
                                                zArr2[i4] = z;
                                                zArr[i4] = z2;
                                                imageReceiverArr[i4].Y(mz5.f(photoSize2, r8), "20_20", mz5.f(photoSize, r8), "20_20", null, (long) ((z || photoSize2 == null) ? z2 : photoSize2.size), null, this.i1, 0);
                                                imageReceiverArr[i4].p0(an.M(2.0f));
                                                r3 = 0;
                                                g0(i4, null);
                                                this.b0 = z2;
                                            }
                                        }
                                        r3 = 0;
                                    }
                                } else {
                                    z2 = z3;
                                }
                                photoSize2 = photoSize;
                                if (photoSize != null) {
                                }
                                r3 = 0;
                            } else {
                                ArrayList<TLRPC.PhotoSize> arrayList3 = r3;
                                arrayList = arrayList3;
                                arrayList2 = arrayList3;
                            }
                            z = z3;
                            r8 = arrayList2;
                            T = gk4.T(arrayList);
                            if (T == null) {
                            }
                            photoSize = T;
                            y = gk4.y(arrayList, an.b1(z3), z3, r3, true);
                            if (photoSize == y) {
                            }
                            if (y == null) {
                            }
                            photoSize2 = photoSize;
                            if (photoSize != null) {
                            }
                            r3 = 0;
                        } else {
                            i3++;
                            i2 = 3;
                            z3 = false;
                            r3 = r3;
                        }
                        i4 = i;
                        i3++;
                        i2 = 3;
                        z3 = false;
                        r3 = r3;
                    }
                    return;
                }
            }
            ArrayList arrayList4 = this.j1;
            if (arrayList4 != null && arrayList4.size() > 1 && TextUtils.isEmpty(I1) && this.M0 == 0 && this.l2 == null) {
                this.U1 = 0;
                this.V1 = false;
                Collections.sort(this.j1, Comparator$-CC.comparingInt(new ho((byte) 3)));
                for (int i7 = 0; i7 < Math.min(3, this.j1.size()); i7++) {
                    hh7 hh7Var3 = (hh7) this.j1.get(i7);
                    if (hh7Var3 != null && !hh7Var3.A5() && (hh7.d4(hh7Var3.k) || hh7Var3.X3() || hh7.X4(hh7Var3.k) || hh7Var3.s4() || hh7Var3.J4())) {
                        String str = hh7Var3.l5() ? hh7Var3.k.media.webpage.type : null;
                        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                            f0(i7, hh7Var3);
                        }
                    }
                }
                return;
            }
            hh7 hh7Var4 = this.i1;
            if (hh7Var4 == null || this.M0 != 0) {
                return;
            }
            this.U1 = 0;
            this.V1 = false;
            if (hh7Var4.A5()) {
                return;
            }
            if (hh7.d4(this.i1.k) || this.i1.X3() || hh7.X4(this.i1.k) || this.i1.s4() || this.i1.J4()) {
                String str2 = this.i1.l5() ? this.i1.k.media.webpage.type : null;
                if ("app".equals(str2) || "profile".equals(str2) || "article".equals(str2)) {
                    return;
                }
                if (str2 == null || !str2.startsWith("telegram_")) {
                    f0(0, this.i1);
                }
            }
        }
    }

    public final void k0(boolean z) {
        TL_account.RequirementToContact T2 = (this.d5 == null || this.j2 == null) ? null : wp7.w1(this.I0).T2(this.j2.id);
        boolean z2 = T2 instanceof TL_account.requirementToContactPremium;
        if (this.r2 == z2 && this.t2 == cm3.j(T2)) {
            return;
        }
        this.r2 = z2;
        this.t2 = cm3.j(T2);
        if (!z) {
            this.q2.g(this.r2, true);
            this.s2.g(this.t2 > 0, true);
        }
        invalidate();
    }

    public final void l0() {
        if (this.U1 > 0) {
            StaticLayout staticLayout = U() ? this.l3 : this.i3;
            int i = U() ? this.g3 : this.f3;
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        sl3[] sl3VarArr = (sl3[]) ((Spanned) text).getSpans(0, text.length(), sl3.class);
                        boolean[] zArr = this.X1;
                        if (sl3VarArr == null || sl3VarArr.length <= 0) {
                            for (int i2 = 0; i2 < 3; i2++) {
                                zArr[i2] = false;
                            }
                            return;
                        }
                        int spanStart = ((Spanned) text).getSpanStart(sl3VarArr[0]);
                        if (spanStart < 0) {
                            spanStart = 0;
                        }
                        int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                        if (ceil != 0 && !this.A0 && !this.B0) {
                            ceil += an.M(3.0f);
                        }
                        for (int i3 = 0; i3 < this.U1; i3++) {
                            this.Y1[i3].O0 = i + ceil + an.M((this.P4 + 2) * i3);
                            zArr[i3] = true;
                        }
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c2.H();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].H();
            i++;
        }
        Z();
        this.q3 = ao.update(0, this, this.q3, this.i3);
        this.r3 = ao.update(0, this, this.r3, this.w3);
        this.s3 = ao.update(0, this, this.s3, this.l3);
        this.t3 = ao.update(0, this, this.t3, this.D2);
        nn nnVar = this.r4;
        if (nnVar != null) {
            nnVar.a();
        }
        nn nnVar2 = this.s4;
        if (nnVar2 != null) {
            nnVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A1 = false;
        this.D1 = false;
        this.E1 = 0.0f;
        this.A3 = false;
        this.B3 = (getIsPinned() && this.C3) ? 1.0f : 0.0f;
        this.c2.J();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].J();
            i++;
        }
        qi9 qi9Var = this.B1;
        if (qi9Var != null) {
            qi9Var.stop();
            this.B1.P(true, 0.0f);
            this.B1.setCallback(null);
            this.B1 = null;
            this.C1 = false;
        }
        gq3 gq3Var = this.w4;
        if (gq3Var != null) {
            gq3Var.d.remove(Long.valueOf(this.K0));
        }
        nn nnVar = this.r4;
        if (nnVar != null) {
            nnVar.b();
        }
        nn nnVar2 = this.s4;
        if (nnVar2 != null) {
            nnVar2.b();
        }
        ao.release(this, this.q3);
        ao.release(this, this.r3);
        ao.release(this, this.s3);
        ao.release(this, this.t3);
        this.x0.g();
        this.f0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1025:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:1035:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:1052:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:1058:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:1061:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:1064:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:1065:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0cb5  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0cc2  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0cd8  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0cdb  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0ced  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0d20  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0d57  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0d7a  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0d7d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0d88  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0da7  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0dac  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0d5d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0dca  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0fcf  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x108c  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x10f0  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x1100 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x1248  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x1390  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x13f9  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x1638  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x16ac  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x17e9  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x181a  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x1835  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x1854  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x1871  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x194d  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x18ac  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x1986  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x198d  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x199d  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x19f3  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x19fc  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x1a01  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x1a54  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x1ad1  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x1b1f  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x1b7f  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x1bb4  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x1c00  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x1c19  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x1c5b  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x1c64  */
    /* JADX WARN: Removed duplicated region for block: B:702:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:703:0x1c5d  */
    /* JADX WARN: Removed duplicated region for block: B:705:0x1c3b  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x1bd6  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x1b8b  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x1b9e  */
    /* JADX WARN: Removed duplicated region for block: B:740:0x1447  */
    /* JADX WARN: Removed duplicated region for block: B:803:0x139c  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x1298  */
    /* JADX WARN: Removed duplicated region for block: B:901:0x107f  */
    /* JADX WARN: Removed duplicated region for block: B:919:0x0fc9  */
    /* JADX WARN: Removed duplicated region for block: B:922:0x0cbb  */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v61 */
    /* JADX WARN: Type inference failed for: r12v62 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean, int] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        float f;
        boolean z;
        int u0;
        int u02;
        int i;
        String L0;
        qi9 qi9Var;
        String str;
        qi9 qi9Var2;
        int i2;
        int i3;
        float f2;
        int i4;
        bqd bqdVar;
        boolean z2;
        wb wbVar;
        ol3 ol3Var;
        String str2;
        float f3;
        int i5;
        String str3;
        float f4;
        ol3 ol3Var2;
        float f5;
        ol3 ol3Var3;
        String str4;
        int ceil;
        int i6;
        StaticLayout staticLayout;
        float f6;
        boolean z3;
        qi9 qi9Var3;
        float f7;
        float f8;
        bqd bqdVar2;
        float f9;
        ul3 ul3Var;
        int i7;
        bqd bqdVar3;
        ol3 ol3Var4;
        wb wbVar2;
        ?? r12;
        float f10;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        ImageReceiver imageReceiver;
        boolean z6;
        ml3 ml3Var;
        ul3 ul3Var2;
        float f11;
        int i10;
        Canvas canvas2;
        boolean z7;
        float f12;
        boolean z8;
        boolean z9;
        TLRPC.TL_forumTopic tL_forumTopic;
        TLRPC.Chat chat;
        TLRPC.User user;
        qn0 qn0Var;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ue9 ue9Var;
        rl3 rl3Var;
        float f13;
        float f14;
        int i11;
        int i12;
        float f15;
        int i13;
        boolean z10;
        rl3 rl3Var2;
        int i14;
        RectF rectF;
        bqd bqdVar4;
        rl3 rl3Var3;
        float f16;
        boolean z11;
        byte b;
        ul3 ul3Var3;
        boolean z12;
        float f17;
        e4f e4fVar;
        int i15;
        float M;
        float f18;
        byte b2;
        boolean z13;
        boolean z14;
        boolean z15;
        StaticLayout staticLayout2;
        int i16;
        float f19;
        float z16;
        StaticLayout staticLayout3;
        int i17;
        mkb s0;
        float z17;
        int i18;
        pl3 pl3Var;
        yp3 yp3Var;
        qo3 qo3Var;
        TLRPC.TL_forumTopic tL_forumTopic3;
        ue9 ue9Var2;
        TLRPC.TL_forumTopic tL_forumTopic4;
        Canvas canvas3 = canvas;
        if ((this.K0 == 0 && this.J0 == null) || !this.C0) {
            return;
        }
        boolean z18 = this.f;
        wb wbVar3 = this.q4;
        if (z18 && ((this.M0 != 0 || (this.S && (tL_forumTopic4 = this.Q) != null && tL_forumTopic4.id == 1)) && (ue9Var2 = this.i2) != null && ue9Var2.C == 0.0f && this.z1 == 0.0f)) {
            canvas3.save();
            canvas3.translate(0.0f, (-this.I3) - this.h);
            canvas3.clipRect(0.0f, (1.0f - this.i2.J) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            this.i2.c(canvas3, false);
            canvas3.restore();
            wbVar3.setVisibility(4);
            return;
        }
        boolean z19 = z18 && (this.M0 != 0 || (this.S && (tL_forumTopic3 = this.Q) != null && tL_forumTopic3.id == 1)) && this.i2 != null && this.z1 == 0.0f && (yp3Var = this.H4) != null && yp3Var.F3() && ((qo3Var = yp3Var.K3) == null || !qo3Var.c());
        ue9 ue9Var3 = this.i2;
        float f20 = ue9Var3 != null ? ue9Var3.J : 1.0f;
        if (z19) {
            canvas3.save();
            canvas3.clipRect(0.0f, (1.0f - f20) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.w1 != 0.0f && Build.VERSION.SDK_INT != 24) {
            canvas3.save();
            canvas3.clipRect(0.0f, this.x1 * this.w1, getMeasuredWidth(), getMeasuredHeight() - ((int) (this.y1 * this.w1)));
        }
        float f21 = this.z1;
        ol3 ol3Var5 = this.h2;
        bqd bqdVar5 = this.N4;
        if (f21 == 0.0f && this.r1 == 0.0f) {
            qi9 qi9Var4 = this.B1;
            if (qi9Var4 != null) {
                qi9Var4.stop();
                this.B1.P(true, 0.0f);
                this.B1.setCallback(null);
                this.B1 = null;
                this.C1 = false;
            }
            f = 1.0f;
            bqdVar = bqdVar5;
            z2 = z18;
            wbVar = wbVar3;
            f6 = 2.0f;
            ol3Var3 = ol3Var5;
        } else {
            canvas3.save();
            canvas3.translate(0.0f, -this.I3);
            if (this.O1) {
                u0 = fqd.u0(this.P1, bqdVar5);
                u02 = fqd.u0(this.Q1, bqdVar5);
                String str5 = this.R1;
                f = 1.0f;
                i = this.S1;
                L0 = oo6.M0(i, str5);
                z = false;
                qi9Var = this.T1;
                this.B1 = qi9Var;
            } else {
                f = 1.0f;
                z = false;
                if (this.M0 != 0) {
                    if (this.p1) {
                        u0 = fqd.u0(fqd.X8, bqdVar5);
                        u02 = fqd.u0(fqd.W8, bqdVar5);
                        i = 2131743332;
                        L0 = oo6.L0(2131743332);
                        qi9Var = fqd.w1;
                        this.B1 = qi9Var;
                    } else {
                        u0 = fqd.u0(fqd.W8, bqdVar5);
                        u02 = fqd.u0(fqd.X8, bqdVar5);
                        i = 2131748958;
                        L0 = oo6.L0(2131748958);
                        qi9Var = fqd.v1;
                        this.B1 = qi9Var;
                    }
                } else if (this.T2) {
                    u0 = fqd.u0(fqd.W8, bqdVar5);
                    u02 = fqd.u0(fqd.X8, bqdVar5);
                    i = 2131746163;
                    L0 = oo6.L0(2131746163);
                    qi9Var = fqd.x1;
                    this.B1 = qi9Var;
                } else if (this.n1 == 0) {
                    u0 = fqd.u0(fqd.W8, bqdVar5);
                    u02 = fqd.u0(fqd.X8, bqdVar5);
                    if (xg2.Y(this.k2)) {
                        String L02 = oo6.L0(2131743753);
                        u0 = fqd.u0(fqd.S5, bqdVar5);
                        qi9 qi9Var5 = fqd.I1;
                        this.B1 = qi9Var5;
                        str = L02;
                        qi9Var2 = qi9Var5;
                        i2 = 2131743753;
                        i3 = u0;
                        if (this.w || (qi9Var3 = this.r) == null) {
                            this.r = qi9Var2;
                            this.s = i2;
                        } else {
                            this.B1 = qi9Var3;
                            i2 = this.s;
                        }
                        if (!this.C1 && Math.abs(this.z1) > an.M(43.0f)) {
                            this.C1 = true;
                            this.B1.P(true, 0.0f);
                            this.B1.setCallback(this);
                            this.B1.start();
                        }
                        float measuredWidth = getMeasuredWidth() + this.z1;
                        if (this.E1 >= f) {
                            fqd.s0.setColor(u0);
                            bqdVar = bqdVar5;
                            z2 = z18;
                            wbVar = wbVar3;
                            ol3Var = ol3Var5;
                            str2 = "Arrow";
                            f2 = 0.0f;
                            f3 = measuredWidth;
                            i4 = i2;
                            canvas3.drawRect(measuredWidth - an.M(8.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight(), fqd.s0);
                            if (this.E1 == 0.0f) {
                                if (fqd.y1) {
                                    fqd.t1.M(fqd.F0(fqd.W8), str2);
                                    fqd.y1 = z;
                                }
                                if (fqd.z1) {
                                    qi9 qi9Var6 = fqd.x1;
                                    qi9Var6.d0 = true;
                                    int i19 = fqd.W8;
                                    qi9Var6.M(fqd.F0(i19), "Line 1");
                                    fqd.x1.M(fqd.F0(i19), "Line 2");
                                    fqd.x1.M(fqd.F0(i19), "Line 3");
                                    fqd.x1.j();
                                    fqd.z1 = z;
                                }
                            }
                        } else {
                            f2 = 0.0f;
                            i4 = i2;
                            bqdVar = bqdVar5;
                            z2 = z18;
                            wbVar = wbVar3;
                            ol3Var = ol3Var5;
                            str2 = "Arrow";
                            f3 = measuredWidth;
                        }
                        int measuredWidth2 = (getMeasuredWidth() - an.M(43.0f)) - (this.B1.getIntrinsicWidth() / 2);
                        int E = g09.E(52.0f, getMeasuredHeight(), 2);
                        int intrinsicWidth = (this.B1.getIntrinsicWidth() / 2) + measuredWidth2;
                        int intrinsicHeight = (this.B1.getIntrinsicHeight() / 2) + E;
                        if (this.E1 <= f2) {
                            canvas3.save();
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            canvas3.clipRect(f3 - an.M(8.0f), f2, getMeasuredWidth(), getMeasuredHeight());
                            fqd.s0.setColor(i3);
                            ol3Var2 = ol3Var;
                            canvas3.drawCircle(intrinsicWidth, intrinsicHeight, an.G.getInterpolation(this.E1) * ((float) Math.sqrt(((intrinsicHeight - getMeasuredHeight()) * (intrinsicHeight - getMeasuredHeight())) + (intrinsicWidth * intrinsicWidth))), fqd.s0);
                            canvas3.restore();
                            if (fqd.y1) {
                                z3 = true;
                            } else {
                                fqd.t1.M(fqd.F0(fqd.X8), str2);
                                z3 = true;
                                fqd.y1 = true;
                            }
                            if (!fqd.z1) {
                                qi9 qi9Var7 = fqd.x1;
                                qi9Var7.d0 = z3;
                                int i20 = fqd.X8;
                                qi9Var7.M(fqd.F0(i20), "Line 1");
                                fqd.x1.M(fqd.F0(i20), "Line 2");
                                fqd.x1.M(fqd.F0(i20), "Line 3");
                                fqd.x1.j();
                                fqd.z1 = true;
                            }
                        } else {
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            ol3Var2 = ol3Var;
                        }
                        canvas3.save();
                        canvas3.translate(measuredWidth2, E);
                        f5 = this.F1;
                        if (f5 != 0.0f || f5 == f) {
                            ol3Var3 = ol3Var2;
                        } else {
                            ol3Var3 = ol3Var2;
                            float interpolation = ol3Var3.getInterpolation(f5) + f;
                            canvas3.scale(interpolation, interpolation, this.B1.getIntrinsicWidth() / 2, this.B1.getIntrinsicHeight() / 2);
                        }
                        boolean z20 = z;
                        ai0.o(z20 ? 1 : 0, z20 ? 1 : 0, this.B1);
                        this.B1.draw(canvas3);
                        canvas3.restore();
                        canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        str4 = str3;
                        ceil = (int) Math.ceil(fqd.J0.measureText(str4));
                        i6 = i5;
                        if (this.J4 == i6 || this.K4 != getMeasuredWidth()) {
                            this.J4 = i6;
                            this.K4 = getMeasuredWidth();
                            TextPaint textPaint = fqd.K0;
                            int min = Math.min(an.M(80.0f), ceil);
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            staticLayout = new StaticLayout(str4, textPaint, min, alignment, 1.0f, 0.0f, false);
                            this.I4 = staticLayout;
                            if (staticLayout.getLineCount() > 1) {
                                this.I4 = new StaticLayout(str4, fqd.L0, Math.min(an.M(82.0f), ceil), alignment, 1.0f, 0.0f, false);
                            }
                        }
                        if (this.I4 == null) {
                            canvas3.save();
                            f6 = 2.0f;
                            canvas3.translate((getMeasuredWidth() - an.M(43.0f)) - (this.I4.getWidth() / 2.0f), an.M(36.0f) + E + (this.I4.getLineCount() > 1 ? -an.M(4.0f) : 0.0f));
                            this.I4.draw(canvas3);
                            canvas3.restore();
                        } else {
                            f6 = 2.0f;
                        }
                        canvas3.restore();
                    } else {
                        int i21 = this.I0;
                        if (pwa.m(i21) == 3) {
                            if (this.c1) {
                                i = 2131743752;
                                L0 = oo6.L0(2131743752);
                                qi9Var = fqd.G1;
                                this.B1 = qi9Var;
                            } else {
                                i = 2131743770;
                                L0 = oo6.L0(2131743770);
                                qi9Var = fqd.F1;
                                this.B1 = qi9Var;
                            }
                        } else if (pwa.m(i21) == 4) {
                            i = 2131743773;
                            L0 = oo6.L0(2131743773);
                            u0 = fqd.u0(fqd.S5, bqdVar5);
                            qi9Var = fqd.H1;
                            this.B1 = qi9Var;
                        } else if (pwa.m(i21) == 1) {
                            if (this.V0 > 0 || this.W0) {
                                i = 2131743772;
                                L0 = oo6.L0(2131743772);
                                qi9Var = fqd.J1;
                                this.B1 = qi9Var;
                            } else {
                                i = 2131743771;
                                L0 = oo6.L0(2131743771);
                                qi9Var = fqd.K1;
                                this.B1 = qi9Var;
                            }
                        } else if (pwa.m(i21) != 0) {
                            i = 2131754125;
                            L0 = oo6.L0(2131754125);
                            qi9Var = fqd.t1;
                            this.B1 = qi9Var;
                        } else if (getIsPinned()) {
                            i = 2131743751;
                            L0 = oo6.L0(2131743751);
                            qi9Var = fqd.M1;
                            this.B1 = qi9Var;
                        } else {
                            i = 2131743769;
                            L0 = oo6.L0(2131743769);
                            qi9Var = fqd.L1;
                            this.B1 = qi9Var;
                        }
                    }
                } else {
                    u0 = fqd.u0(fqd.X8, bqdVar5);
                    u02 = fqd.u0(fqd.W8, bqdVar5);
                    i = 2131743364;
                    L0 = oo6.L0(2131743364);
                    qi9Var = fqd.u1;
                    this.B1 = qi9Var;
                }
            }
            int i22 = i;
            i3 = u02;
            i2 = i22;
            qi9 qi9Var8 = qi9Var;
            str = L0;
            qi9Var2 = qi9Var8;
            if (this.w) {
            }
            this.r = qi9Var2;
            this.s = i2;
            if (!this.C1) {
                this.C1 = true;
                this.B1.P(true, 0.0f);
                this.B1.setCallback(this);
                this.B1.start();
            }
            float measuredWidth3 = getMeasuredWidth() + this.z1;
            if (this.E1 >= f) {
            }
            int measuredWidth22 = (getMeasuredWidth() - an.M(43.0f)) - (this.B1.getIntrinsicWidth() / 2);
            int E2 = g09.E(52.0f, getMeasuredHeight(), 2);
            int intrinsicWidth2 = (this.B1.getIntrinsicWidth() / 2) + measuredWidth22;
            int intrinsicHeight2 = (this.B1.getIntrinsicHeight() / 2) + E2;
            if (this.E1 <= f2) {
            }
            canvas3.save();
            canvas3.translate(measuredWidth22, E2);
            f5 = this.F1;
            if (f5 != 0.0f) {
            }
            ol3Var3 = ol3Var2;
            boolean z202 = z;
            ai0.o(z202 ? 1 : 0, z202 ? 1 : 0, this.B1);
            this.B1.draw(canvas3);
            canvas3.restore();
            canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            str4 = str3;
            ceil = (int) Math.ceil(fqd.J0.measureText(str4));
            i6 = i5;
            if (this.J4 == i6) {
            }
            this.J4 = i6;
            this.K4 = getMeasuredWidth();
            TextPaint textPaint2 = fqd.K0;
            int min2 = Math.min(an.M(80.0f), ceil);
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
            staticLayout = new StaticLayout(str4, textPaint2, min2, alignment2, 1.0f, 0.0f, false);
            this.I4 = staticLayout;
            if (staticLayout.getLineCount() > 1) {
            }
            if (this.I4 == null) {
            }
            canvas3.restore();
        }
        if (this.z1 != 0.0f) {
            canvas3.save();
            canvas3.translate(this.z1, 0.0f);
            f7 = 0.0f + this.z1;
        } else {
            f7 = 0.0f;
        }
        float M2 = an.M(8.0f) * this.r1;
        boolean z21 = this.u4;
        RectF rectF2 = this.v4;
        if (z21) {
            f8 = 0.0f;
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), an.Y1(this.l0, getMeasuredHeight(), getCollapsedHeight()));
            rectF2.offset(0.0f, (-this.I3) + this.F0);
            canvas3.drawRoundRect(rectF2, M2, M2, fqd.r0);
        } else {
            f8 = 0.0f;
        }
        canvas3.save();
        canvas3.translate(f8, (-this.h) * this.l0);
        if (this.M0 == 0 || (pwa.m1 && this.G1 == f8)) {
            bqdVar2 = bqdVar;
            if (getIsPinned() || this.D3) {
                fqd.s0.setColor(fqd.u0(fqd.m9, bqdVar2));
                fqd.s0.setAlpha((int) ((1.0f - this.l0) * r3.getAlpha()));
            }
        } else {
            bqdVar2 = bqdVar;
            float f22 = f;
            fqd.s0.setColor(an.U0(this.G1, f22, 0, fqd.u0(fqd.m9, bqdVar2)));
            fqd.s0.setAlpha((int) ((f22 - this.l0) * r3.getAlpha()));
        }
        canvas3.restore();
        rl3 rl3Var4 = this.M4;
        rl3Var4.b();
        if (this.F0 != 0.0f) {
            canvas3.save();
            canvas3.translate(0.0f, this.F0);
            f9 = this.F0 + 0.0f;
        } else {
            f9 = 0.0f;
        }
        float f23 = this.l0;
        if (f23 != 1.0f) {
            int i23 = -1;
            if (f23 != 0.0f) {
                float i24 = Utilities.i(f23 / 0.4f, 1.0f, 0.0f);
                if (pwa.o() >= 2) {
                    rl3Var = rl3Var4;
                    f14 = 1.0f;
                    f13 = f6;
                    i12 = -1;
                    i23 = canvas3.saveLayerAlpha(dd9.d(1.0f, i24, an.M(8.0f), an.M(x2a.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.l0) * 255.0f), 31);
                    i11 = 1;
                } else {
                    rl3Var = rl3Var4;
                    f13 = f6;
                    i12 = -1;
                    f14 = 1.0f;
                    int save = canvas3.save();
                    i11 = 1;
                    canvas3.clipRect(dd9.d(1.0f, i24, an.M(8.0f), an.M(x2a.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    i23 = save;
                }
                canvas3.translate((-(getMeasuredWidth() - an.M(74.0f))) * 0.7f * this.l0, 0.0f);
                f7 += (-(getMeasuredWidth() - an.M(74.0f))) * 0.7f * this.l0;
            } else {
                rl3Var = rl3Var4;
                f13 = f6;
                f14 = 1.0f;
                i11 = 1;
                i12 = -1;
            }
            float f24 = f7;
            if (this.z1 != 0.0f || this.r1 != 0.0f) {
                canvas3.save();
                fqd.s0.setColor(fqd.u0(fqd.X5, bqdVar2));
                rectF2.set(getMeasuredWidth() - an.M(64.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF2.offset(0.0f, -this.I3);
                canvas3.drawRoundRect(rectF2, M2, M2, fqd.s0);
                if (this.u4) {
                    canvas3.drawRoundRect(rectF2, M2, M2, fqd.r0);
                }
                if (this.M0 != 0 && (!pwa.m1 || this.G1 != 0.0f)) {
                    fqd.s0.setColor(an.U0(this.G1, f14, 0, fqd.u0(fqd.m9, bqdVar2)));
                    fqd.s0.setAlpha((int) ((f14 - this.l0) * r0.getAlpha()));
                } else if (getIsPinned() || this.D3) {
                    fqd.s0.setColor(fqd.u0(fqd.m9, bqdVar2));
                    fqd.s0.setAlpha((int) ((f14 - this.l0) * r0.getAlpha()));
                }
                canvas3.restore();
            }
            float f25 = this.z1;
            float f26 = this.r1;
            if (f25 != 0.0f) {
                if (f26 < f14) {
                    float f27 = f26 + 0.10666667f;
                    this.r1 = f27;
                    if (f27 > f14) {
                        this.r1 = f14;
                    }
                    i9 = i11;
                }
                i9 = 0;
            } else {
                if (f26 > 0.0f) {
                    float f28 = f26 - 0.10666667f;
                    this.r1 = f28;
                    if (f28 < 0.0f) {
                        this.r1 = 0.0f;
                    }
                    i9 = i11;
                }
                i9 = 0;
            }
            if (this.K2) {
                ai0.o(this.N2, this.O2, fqd.X0);
                fqd.X0.draw(canvas3);
            }
            boolean z22 = this.v2;
            int M3 = an.M((z22 || pwa.l1) ? 10.0f : 14.0f);
            if (((!z22 && !pwa.l1) || U()) && O()) {
                M3 -= an.M(U() ? 8.0f : 9.0f);
            }
            if (this.D2 != null) {
                if (!this.H2 || this.E2) {
                    f15 = 24.0f;
                    i13 = i23;
                } else {
                    if (this.G2 && this.I2 == null) {
                        Paint paint = new Paint();
                        this.I2 = paint;
                        paint.setShader(new LinearGradient(0.0f, 0.0f, an.M(24.0f), 0.0f, new int[]{i12, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.I2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    } else if (this.J2 == null) {
                        Paint paint2 = new Paint();
                        this.J2 = paint2;
                        paint2.setShader(new LinearGradient(0.0f, 0.0f, an.M(24.0f), 0.0f, new int[]{0, i12}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.J2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    f15 = 24.0f;
                    i13 = i23;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), q28.d4, 31);
                    int i25 = this.B2;
                    canvas3.clipRect(i25, 0, this.C2 + i25, getMeasuredHeight());
                }
                if (this.M0 != 0) {
                    TextPaint textPaint3 = fqd.y0[this.H0 ? 1 : 0];
                    int u03 = fqd.u0(fqd.S8, bqdVar2);
                    textPaint3.linkColor = u03;
                    textPaint3.setColor(u03);
                } else if (this.l2 != null || ((pl3Var = this.J0) != null && pl3Var.g == 2)) {
                    TextPaint textPaint4 = fqd.y0[this.H0 ? 1 : 0];
                    int u04 = fqd.u0(fqd.T8, bqdVar2);
                    textPaint4.linkColor = u04;
                    textPaint4.setColor(u04);
                } else {
                    TextPaint textPaint5 = fqd.y0[this.H0 ? 1 : 0];
                    int u05 = fqd.u0(fqd.R8, bqdVar2);
                    textPaint5.linkColor = u05;
                    textPaint5.setColor(u05);
                }
                canvas3.save();
                canvas3.translate(this.B2 + this.F2, M3);
                this.D2.draw(canvas3);
                StaticLayout staticLayout4 = this.D2;
                z10 = z22;
                rl3Var2 = rl3Var;
                i14 = i11;
                ao.drawAnimatedEmojis(canvas3, staticLayout4, this.t3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, L(0, staticLayout4.getPaint().getColor()));
                canvas3.restore();
                if (this.H2 && !this.E2) {
                    canvas3.save();
                    boolean z23 = this.G2;
                    int i26 = this.B2;
                    if (z23) {
                        canvas3.translate(i26, 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, an.M(f15), getMeasuredHeight(), this.I2);
                    } else {
                        canvas3.translate((i26 + this.C2) - an.M(f15), 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, an.M(f15), getMeasuredHeight(), this.J2);
                    }
                    canvas3.restore();
                    canvas3.restore();
                }
            } else {
                f15 = 24.0f;
                i13 = i23;
                z10 = z22;
                rl3Var2 = rl3Var;
                i14 = i11;
            }
            if (this.R2 != null && this.M0 == 0) {
                canvas3.save();
                canvas3.translate(this.P2, this.Q2);
                TextPaint timeTextPaint = getTimeTextPaint();
                if (getIsPinned()) {
                    canvas3.translate(an.M(20.0f), 0.0f);
                    float height = (this.R2.getHeight() / f13) - an.M(8.5f);
                    float f29 = -an.M(20.0f);
                    float M4 = an.M(6.0f) + this.R2.getWidth();
                    Drawable drawable = (!this.K3 || Q()) ? fqd.i1 : fqd.j1;
                    int M5 = (int) (((an.M(17.0f) - drawable.getIntrinsicHeight()) / f13) + height);
                    int M6 = an.M(4.0f) + ((int) f29);
                    drawable.setBounds(M6, M5, drawable.getIntrinsicWidth() + M6, drawable.getIntrinsicHeight() + M5);
                    int alpha = timeTextPaint.getAlpha();
                    timeTextPaint.setAlpha(27);
                    canvas3.drawRoundRect(f29, height, M4, height + an.M(17.0f), an.M(8.5f), an.M(8.5f), timeTextPaint);
                    timeTextPaint.setAlpha(alpha);
                    drawable.draw(canvas3);
                }
                int color = this.R2.getPaint().getColor();
                int color2 = (timeTextPaint != fqd.F0 || bqdVar2 == null) ? timeTextPaint.getColor() : fqd.u0(fqd.k9, bqdVar2);
                int i27 = color != color2 ? i14 : 0;
                if (i27 != 0) {
                    this.R2.getPaint().setColor(color2);
                }
                this.R2.draw(canvas3);
                if (i27 != 0) {
                    this.R2.getPaint().setColor(color);
                }
                canvas3.restore();
            }
            if (G()) {
                fqd.Y0.setBounds(this.S2, ((this.R2.getHeight() - fqd.Y0.getIntrinsicHeight()) / 2) + this.Q2, fqd.Y0.getIntrinsicWidth() + this.S2, fqd.Y0.getIntrinsicHeight() + ((this.R2.getHeight() - fqd.Y0.getIntrinsicHeight()) / 2) + this.Q2);
                fqd.Y0.draw(canvas3);
            }
            if (this.w3 != null && !U()) {
                if (this.M0 != 0) {
                    TextPaint textPaint6 = fqd.D0;
                    int u06 = fqd.u0(fqd.h9, bqdVar2);
                    textPaint6.linkColor = u06;
                    textPaint6.setColor(u06);
                } else if (this.p2 != null) {
                    TextPaint textPaint7 = fqd.D0;
                    int u07 = fqd.u0(fqd.d9, bqdVar2);
                    textPaint7.linkColor = u07;
                    textPaint7.setColor(u07);
                } else {
                    TextPaint textPaint8 = fqd.D0;
                    int u08 = fqd.u0(fqd.g9, bqdVar2);
                    textPaint8.linkColor = u08;
                    textPaint8.setColor(u08);
                }
                canvas3.save();
                canvas3.translate(this.v3, this.u3);
                try {
                    this.w3.draw(canvas3);
                    StaticLayout staticLayout5 = this.w3;
                    ao.drawAnimatedEmojis(canvas3, staticLayout5, this.r3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, L(i14, staticLayout5.getPaint().getColor()));
                } catch (Exception e) {
                    lk4.f(e);
                }
                canvas3.restore();
            }
            if (this.i3 != null) {
                if (this.M0 == 0) {
                    TextPaint textPaint9 = fqd.C0[this.H0 ? 1 : 0];
                    int u09 = fqd.u0(fqd.a9, bqdVar2);
                    textPaint9.linkColor = u09;
                    textPaint9.setColor(u09);
                } else if (this.k2 != null) {
                    TextPaint textPaint10 = fqd.C0[this.H0 ? 1 : 0];
                    int u010 = fqd.u0(fqd.f9, bqdVar2);
                    textPaint10.linkColor = u010;
                    textPaint10.setColor(u010);
                } else {
                    TextPaint textPaint11 = fqd.C0[this.H0 ? 1 : 0];
                    int u011 = fqd.u0(fqd.b9, bqdVar2);
                    textPaint11.linkColor = u011;
                    textPaint11.setColor(u011);
                }
                float M7 = an.M(14.0f);
                rl3 rl3Var5 = rl3Var2;
                boolean z24 = rl3Var5.m;
                int i28 = this.e3;
                float f30 = rl3Var5.l;
                float f31 = z24 ? i28 - (f30 * M7) : i28 + (f30 * M7);
                if (((!z10 && !pwa.l1) || U()) && O()) {
                    f31 -= an.M(U() ? 10.0f : 11.0f);
                }
                if (rl3Var5.l != 1.0f) {
                    canvas3.save();
                    canvas3.translate(this.f3, f31);
                    int alpha2 = this.i3.getPaint().getAlpha();
                    this.i3.getPaint().setAlpha((int) ((1.0f - rl3Var5.l) * alpha2));
                    ArrayList arrayList = this.n3;
                    if (arrayList.isEmpty()) {
                        f19 = M7;
                        rectF = rectF2;
                        bqdVar4 = bqdVar2;
                        ol3Var4 = ol3Var3;
                        rl3Var3 = rl3Var5;
                        i18 = alpha2;
                        f16 = 1.0f;
                        this.i3.draw(canvas3);
                        StaticLayout staticLayout6 = this.i3;
                        ao.drawAnimatedEmojis(canvas3, staticLayout6, this.q3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, L(2, staticLayout6.getPaint().getColor()));
                    } else {
                        try {
                            canvas3.save();
                            s7b.d(canvas3, arrayList);
                            this.i3.draw(canvas3);
                            try {
                                StaticLayout staticLayout7 = this.i3;
                                try {
                                    ol3Var4 = ol3Var3;
                                    i18 = alpha2;
                                    f19 = M7;
                                    bqdVar4 = bqdVar2;
                                    f16 = 1.0f;
                                    rectF = rectF2;
                                    rl3Var3 = rl3Var5;
                                } catch (Exception e2) {
                                    e = e2;
                                    f19 = M7;
                                    rectF = rectF2;
                                    bqdVar4 = bqdVar2;
                                    ol3Var4 = ol3Var3;
                                    rl3Var3 = rl3Var5;
                                    i18 = alpha2;
                                    f16 = 1.0f;
                                    lk4.f(e);
                                    this.i3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z25 = rl3Var3.m;
                                    int i29 = this.e3;
                                    float f32 = rl3Var3.l;
                                    if (!z25) {
                                    }
                                    if (!z10) {
                                        z16 -= an.M(U() ? 10.0f : 11.0f);
                                        canvas3.translate(this.h3, z16);
                                        staticLayout3 = this.j3;
                                        if (staticLayout3 != null) {
                                            int alpha3 = staticLayout3.getPaint().getAlpha();
                                            this.j3.getPaint().setAlpha((int) (alpha3 * rl3Var3.l));
                                            this.j3.draw(canvas3);
                                            this.j3.getPaint().setAlpha(alpha3);
                                        }
                                        canvas3.restore();
                                        if (this.j3 != null) {
                                            canvas3.save();
                                            s0.b(fr2.p(fqd.t0(fqd.j9), (int) (Color.alpha(r4) * rl3Var3.l)));
                                            boolean z26 = rl3Var3.m;
                                            int i30 = this.e3;
                                            float f33 = rl3Var3.l;
                                            if (!z26) {
                                            }
                                            if (!z10) {
                                                z17 -= an.M(U() ? 10.0f : 11.0f);
                                                if (i17 != 1) {
                                                }
                                                canvas3.translate(this.G4, z17 + (i17 == 1 ? an.M(f16) : 0));
                                                s0.draw(canvas3);
                                                invalidate();
                                                canvas3.restore();
                                            }
                                            z17 -= an.M(U() ? 10.0f : 11.0f);
                                            if (i17 != 1) {
                                            }
                                            canvas3.translate(this.G4, z17 + (i17 == 1 ? an.M(f16) : 0));
                                            s0.draw(canvas3);
                                            invalidate();
                                            canvas3.restore();
                                        }
                                        if (this.l3 != null) {
                                        }
                                        if (this.M0 != 0) {
                                        }
                                        float f34 = 12.5f;
                                        if (ul3Var3.o4) {
                                        }
                                        bqdVar3 = bqdVar4;
                                        if (ul3Var3.e1) {
                                        }
                                        if (ul3Var3.m1 != 2) {
                                        }
                                        i7 = 17;
                                        if (ul3Var3.n4) {
                                        }
                                        z4 = z11 ? 1 : 0;
                                        if (!ul3Var3.C3) {
                                        }
                                        if (!oo6.a0) {
                                        }
                                        fqd.W0.setAlpha((int) (ul3Var3.B3 * 255.0f));
                                        ai0.o(ul3Var3.H3, ul3Var3.G3, fqd.W0);
                                        fqd.W0.draw(canvas3);
                                        float f35 = ul3Var3.W3.e;
                                        if (ul3Var3.x3) {
                                        }
                                        ul3Var = ul3Var3;
                                        f10 = f16;
                                        if (ul3Var.L3) {
                                        }
                                        if (ul3Var.U1 > 0) {
                                        }
                                        e4fVar = ul3Var.w0;
                                        if (e4fVar != null) {
                                        }
                                        i15 = i13;
                                        r12 = z11;
                                        if (i15 != -1) {
                                        }
                                        z5 = ul3Var.f2;
                                        imageReceiver = ul3Var.c2;
                                        if (z5) {
                                        }
                                        z6 = ul3Var.x;
                                        ml3Var = ul3Var.x0;
                                        if (z6) {
                                        }
                                        if (ul3Var.f2) {
                                        }
                                        if (imageReceiver.U0) {
                                        }
                                        if (ul3Var.l0 > 0.0f) {
                                        }
                                        ul3Var2 = ul3Var;
                                        if (ul3Var2.F0 != 0.0f) {
                                        }
                                        if (ul3Var2.z1 != 0.0f) {
                                        }
                                        if (z2) {
                                        }
                                        if (ul3Var2.w2) {
                                        }
                                        f11 = 0.0f;
                                        i10 = 1;
                                        if (ul3Var2.w1 != f11) {
                                        }
                                        canvas2 = canvas;
                                        if (z19) {
                                        }
                                        z7 = ul3Var2.C3;
                                        if (!z7) {
                                        }
                                        float f36 = ul3Var2.B3;
                                        if (z7) {
                                        }
                                    }
                                    z16 -= an.M(U() ? 10.0f : 11.0f);
                                    canvas3.translate(this.h3, z16);
                                    staticLayout3 = this.j3;
                                    if (staticLayout3 != null) {
                                    }
                                    canvas3.restore();
                                    if (this.j3 != null) {
                                    }
                                    if (this.l3 != null) {
                                    }
                                    if (this.M0 != 0) {
                                    }
                                    float f342 = 12.5f;
                                    if (ul3Var3.o4) {
                                    }
                                    bqdVar3 = bqdVar4;
                                    if (ul3Var3.e1) {
                                    }
                                    if (ul3Var3.m1 != 2) {
                                    }
                                    i7 = 17;
                                    if (ul3Var3.n4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!ul3Var3.C3) {
                                    }
                                    if (!oo6.a0) {
                                    }
                                    fqd.W0.setAlpha((int) (ul3Var3.B3 * 255.0f));
                                    ai0.o(ul3Var3.H3, ul3Var3.G3, fqd.W0);
                                    fqd.W0.draw(canvas3);
                                    float f352 = ul3Var3.W3.e;
                                    if (ul3Var3.x3) {
                                    }
                                    ul3Var = ul3Var3;
                                    f10 = f16;
                                    if (ul3Var.L3) {
                                    }
                                    if (ul3Var.U1 > 0) {
                                    }
                                    e4fVar = ul3Var.w0;
                                    if (e4fVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = ul3Var.f2;
                                    imageReceiver = ul3Var.c2;
                                    if (z5) {
                                    }
                                    z6 = ul3Var.x;
                                    ml3Var = ul3Var.x0;
                                    if (z6) {
                                    }
                                    if (ul3Var.f2) {
                                    }
                                    if (imageReceiver.U0) {
                                    }
                                    if (ul3Var.l0 > 0.0f) {
                                    }
                                    ul3Var2 = ul3Var;
                                    if (ul3Var2.F0 != 0.0f) {
                                    }
                                    if (ul3Var2.z1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (ul3Var2.w2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (ul3Var2.w1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = ul3Var2.C3;
                                    if (!z7) {
                                    }
                                    float f362 = ul3Var2.B3;
                                    if (z7) {
                                    }
                                }
                                try {
                                    ao.drawAnimatedEmojis(canvas3, staticLayout7, this.q3, -0.075f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, L(2, staticLayout7.getPaint().getColor()));
                                    canvas3.restore();
                                    for (int i31 = 0; i31 < arrayList.size(); i31++) {
                                        s7b s7bVar = (s7b) arrayList.get(i31);
                                        s7bVar.h(this.i3.getPaint().getColor());
                                        s7bVar.draw(canvas3);
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    lk4.f(e);
                                    this.i3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z252 = rl3Var3.m;
                                    int i292 = this.e3;
                                    float f322 = rl3Var3.l;
                                    if (!z252) {
                                    }
                                    if (!z10) {
                                    }
                                    z16 -= an.M(U() ? 10.0f : 11.0f);
                                    canvas3.translate(this.h3, z16);
                                    staticLayout3 = this.j3;
                                    if (staticLayout3 != null) {
                                    }
                                    canvas3.restore();
                                    if (this.j3 != null) {
                                    }
                                    if (this.l3 != null) {
                                    }
                                    if (this.M0 != 0) {
                                    }
                                    float f3422 = 12.5f;
                                    if (ul3Var3.o4) {
                                    }
                                    bqdVar3 = bqdVar4;
                                    if (ul3Var3.e1) {
                                    }
                                    if (ul3Var3.m1 != 2) {
                                    }
                                    i7 = 17;
                                    if (ul3Var3.n4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!ul3Var3.C3) {
                                    }
                                    if (!oo6.a0) {
                                    }
                                    fqd.W0.setAlpha((int) (ul3Var3.B3 * 255.0f));
                                    ai0.o(ul3Var3.H3, ul3Var3.G3, fqd.W0);
                                    fqd.W0.draw(canvas3);
                                    float f3522 = ul3Var3.W3.e;
                                    if (ul3Var3.x3) {
                                    }
                                    ul3Var = ul3Var3;
                                    f10 = f16;
                                    if (ul3Var.L3) {
                                    }
                                    if (ul3Var.U1 > 0) {
                                    }
                                    e4fVar = ul3Var.w0;
                                    if (e4fVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = ul3Var.f2;
                                    imageReceiver = ul3Var.c2;
                                    if (z5) {
                                    }
                                    z6 = ul3Var.x;
                                    ml3Var = ul3Var.x0;
                                    if (z6) {
                                    }
                                    if (ul3Var.f2) {
                                    }
                                    if (imageReceiver.U0) {
                                    }
                                    if (ul3Var.l0 > 0.0f) {
                                    }
                                    ul3Var2 = ul3Var;
                                    if (ul3Var2.F0 != 0.0f) {
                                    }
                                    if (ul3Var2.z1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (ul3Var2.w2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (ul3Var2.w1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = ul3Var2.C3;
                                    if (!z7) {
                                    }
                                    float f3622 = ul3Var2.B3;
                                    if (z7) {
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                f19 = M7;
                                rectF = rectF2;
                                bqdVar4 = bqdVar2;
                                ol3Var4 = ol3Var3;
                                rl3Var3 = rl3Var5;
                                i18 = alpha2;
                                f16 = 1.0f;
                                lk4.f(e);
                                this.i3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z2522 = rl3Var3.m;
                                int i2922 = this.e3;
                                float f3222 = rl3Var3.l;
                                if (!z2522) {
                                }
                                if (!z10) {
                                }
                                z16 -= an.M(U() ? 10.0f : 11.0f);
                                canvas3.translate(this.h3, z16);
                                staticLayout3 = this.j3;
                                if (staticLayout3 != null) {
                                }
                                canvas3.restore();
                                if (this.j3 != null) {
                                }
                                if (this.l3 != null) {
                                }
                                if (this.M0 != 0) {
                                }
                                float f34222 = 12.5f;
                                if (ul3Var3.o4) {
                                }
                                bqdVar3 = bqdVar4;
                                if (ul3Var3.e1) {
                                }
                                if (ul3Var3.m1 != 2) {
                                }
                                i7 = 17;
                                if (ul3Var3.n4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!ul3Var3.C3) {
                                }
                                if (!oo6.a0) {
                                }
                                fqd.W0.setAlpha((int) (ul3Var3.B3 * 255.0f));
                                ai0.o(ul3Var3.H3, ul3Var3.G3, fqd.W0);
                                fqd.W0.draw(canvas3);
                                float f35222 = ul3Var3.W3.e;
                                if (ul3Var3.x3) {
                                }
                                ul3Var = ul3Var3;
                                f10 = f16;
                                if (ul3Var.L3) {
                                }
                                if (ul3Var.U1 > 0) {
                                }
                                e4fVar = ul3Var.w0;
                                if (e4fVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = ul3Var.f2;
                                imageReceiver = ul3Var.c2;
                                if (z5) {
                                }
                                z6 = ul3Var.x;
                                ml3Var = ul3Var.x0;
                                if (z6) {
                                }
                                if (ul3Var.f2) {
                                }
                                if (imageReceiver.U0) {
                                }
                                if (ul3Var.l0 > 0.0f) {
                                }
                                ul3Var2 = ul3Var;
                                if (ul3Var2.F0 != 0.0f) {
                                }
                                if (ul3Var2.z1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (ul3Var2.w2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (ul3Var2.w1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z19) {
                                }
                                z7 = ul3Var2.C3;
                                if (!z7) {
                                }
                                float f36222 = ul3Var2.B3;
                                if (z7) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            f19 = M7;
                        }
                    }
                    this.i3.getPaint().setAlpha(i18);
                    canvas3.restore();
                } else {
                    f19 = M7;
                    rectF = rectF2;
                    bqdVar4 = bqdVar2;
                    ol3Var4 = ol3Var3;
                    rl3Var3 = rl3Var5;
                    f16 = 1.0f;
                }
                canvas3.save();
                boolean z25222 = rl3Var3.m;
                int i29222 = this.e3;
                float f32222 = rl3Var3.l;
                z16 = !z25222 ? jl4.z(f16, f32222, f19, i29222) : dd9.d(f16, f32222, f19, i29222);
                if (((!z10 && !pwa.l1) || U()) && O()) {
                    z16 -= an.M(U() ? 10.0f : 11.0f);
                }
                canvas3.translate(this.h3, z16);
                staticLayout3 = this.j3;
                if (staticLayout3 != null && rl3Var3.l > 0.0f) {
                    int alpha32 = staticLayout3.getPaint().getAlpha();
                    this.j3.getPaint().setAlpha((int) (alpha32 * rl3Var3.l));
                    this.j3.draw(canvas3);
                    this.j3.getPaint().setAlpha(alpha32);
                }
                canvas3.restore();
                if (this.j3 != null && (((i17 = this.n2) >= 0 || (rl3Var3.l > 0.0f && (i17 = rl3Var3.n) >= 0)) && (s0 = fqd.s0(i17)) != null)) {
                    canvas3.save();
                    s0.b(fr2.p(fqd.t0(fqd.j9), (int) (Color.alpha(r4) * rl3Var3.l)));
                    boolean z262 = rl3Var3.m;
                    int i302 = this.e3;
                    float f332 = rl3Var3.l;
                    z17 = !z262 ? jl4.z(f16, f332, f19, i302) : dd9.d(f16, f332, f19, i302);
                    if (((!z10 && !pwa.l1) || U()) && O()) {
                        z17 -= an.M(U() ? 10.0f : 11.0f);
                    }
                    if (i17 != 1 || i17 == 4) {
                        canvas3.translate(this.G4, z17 + (i17 == 1 ? an.M(f16) : 0));
                    } else {
                        canvas3.translate(this.G4, ((an.M(18.0f) - s0.getIntrinsicHeight()) / f13) + z17);
                    }
                    s0.draw(canvas3);
                    invalidate();
                    canvas3.restore();
                }
            } else {
                rectF = rectF2;
                bqdVar4 = bqdVar2;
                ol3Var4 = ol3Var3;
                rl3Var3 = rl3Var2;
                f16 = 1.0f;
            }
            if (this.l3 != null) {
                canvas3.save();
                if (this.e0 == null) {
                    this.e0 = new Paint(1);
                }
                wd1 wd1Var = this.f0;
                if (wd1Var == null) {
                    wd1Var = new wd1(this);
                    this.f0 = wd1Var;
                    z15 = false;
                    final boolean z27 = false ? 1 : 0;
                    wd1Var.h = new Runnable(this) { // from class: ll3
                        public final /* synthetic */ ul3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = z27;
                            ul3 ul3Var4 = this.b;
                            switch (b3) {
                                case 0:
                                    ql3 ql3Var = ul3Var4.g0;
                                    if (ql3Var != null) {
                                        ql3Var.o(ul3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    ql3 ql3Var2 = ul3Var4.g0;
                                    if (ql3Var2 != null) {
                                        ql3Var2.v(ul3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    final byte b3 = 1;
                    Runnable runnable = new Runnable(this) { // from class: ll3
                        public final /* synthetic */ ul3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            ul3 ul3Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    ql3 ql3Var = ul3Var4.g0;
                                    if (ql3Var != null) {
                                        ql3Var.o(ul3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    ql3 ql3Var2 = ul3Var4.g0;
                                    if (ql3Var2 != null) {
                                        ql3Var2.v(ul3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    wd1Var.l = true;
                    wd1Var.j = runnable;
                } else {
                    z15 = false;
                }
                if (this.i0 && this.Q4 != 0 && ((i16 = this.m1) == 0 || i16 == 7 || i16 == 8)) {
                    int p = fr2.p(this.d0.getColor(), fqd.i1() ? 36 : 26);
                    wd1Var.g.setColor(p);
                    f3a f3aVar = wd1Var.e;
                    if (f3aVar != null) {
                        fqd.G1(f3aVar, p, true);
                    }
                    wd1 wd1Var2 = this.f0;
                    wd1Var2.i = z15;
                    wd1Var2.c = z15 ? 1 : 0;
                    int i32 = this.Q4;
                    if (i32 != 0 && i32 > 0) {
                        float f37 = this.e3;
                        if (((!z10 && !pwa.l1) || U()) && O()) {
                            f37 -= an.M(U() ? 10.0f : 11.0f);
                        }
                        RectF rectF3 = an.P;
                        float primaryHorizontal = this.i3.getPrimaryHorizontal(z15 ? 1 : 0) + an.M(f13) + this.f3;
                        float f38 = this.f3;
                        StaticLayout staticLayout8 = this.i3;
                        rectF3.set(primaryHorizontal, f37, (staticLayout8.getPrimaryHorizontal(Math.min(staticLayout8.getText().length(), this.Q4)) + f38) - an.M(3.0f), this.k3 - an.M(4.0f));
                        rectF3.inset(-an.M(8.0f), -an.M(4.0f));
                        if (rectF3.right > rectF3.left) {
                            this.f0.a(rectF3);
                        }
                    }
                    float lineLeft = this.l3.getLineLeft(z15 ? 1 : 0);
                    RectF rectF4 = an.P;
                    rectF4.set(this.g3 + lineLeft + an.M(f13), an.M(f13) + this.k3, this.l3.getLineWidth(z15 ? 1 : 0) + this.g3 + lineLeft + an.M(12.0f), this.l3.getHeight() + this.k3);
                    rectF4.inset(-an.M(8.0f), -an.M(3.0f));
                    this.f0.a(rectF4);
                    wd1 wd1Var3 = this.f0;
                    wd1Var3.c(canvas3, wd1Var3.g);
                    f3a f3aVar2 = wd1Var3.e;
                    if (f3aVar2 != null) {
                        f3aVar2.draw(canvas3);
                    }
                    fqd.r1.setAlpha(q28.I1);
                    ai0.p(fqd.r1, rectF4.right - an.M(18.0f), wr1.x(rectF4.height(), fqd.r1.getIntrinsicHeight(), f13, rectF4.top));
                    fqd.r1.draw(canvas3);
                }
                canvas3.translate(this.g3, this.k3);
                ArrayList arrayList2 = this.p3;
                if (arrayList2.isEmpty()) {
                    b = 3;
                    this.l3.draw(canvas3);
                    StaticLayout staticLayout9 = this.l3;
                    ao.drawAnimatedEmojis(canvas3, staticLayout9, this.s3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, L(3, staticLayout9.getPaint().getColor()));
                } else {
                    try {
                        canvas3.save();
                        s7b.d(canvas3, arrayList2);
                        this.l3.draw(canvas3);
                        staticLayout2 = this.l3;
                        b = 3;
                    } catch (Exception e6) {
                        e = e6;
                        b = 3;
                    }
                    try {
                        ao.drawAnimatedEmojis(canvas3, staticLayout2, this.s3, -0.075f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, L(3, staticLayout2.getPaint().getColor()));
                        canvas3.restore();
                        for (int i33 = z15 ? 1 : 0; i33 < arrayList2.size(); i33++) {
                            s7b s7bVar2 = (s7b) arrayList2.get(i33);
                            s7bVar2.h(this.l3.getPaint().getColor());
                            s7bVar2.draw(canvas3);
                        }
                    } catch (Exception e7) {
                        e = e7;
                        lk4.f(e);
                        canvas.restore();
                        z11 = z15;
                        if (this.M0 != 0) {
                        }
                        float f342222 = 12.5f;
                        if (ul3Var3.o4) {
                        }
                        bqdVar3 = bqdVar4;
                        if (ul3Var3.e1) {
                        }
                        if (ul3Var3.m1 != 2) {
                        }
                        i7 = 17;
                        if (ul3Var3.n4) {
                        }
                        z4 = z11 ? 1 : 0;
                        if (!ul3Var3.C3) {
                        }
                        if (!oo6.a0) {
                        }
                        fqd.W0.setAlpha((int) (ul3Var3.B3 * 255.0f));
                        ai0.o(ul3Var3.H3, ul3Var3.G3, fqd.W0);
                        fqd.W0.draw(canvas3);
                        float f352222 = ul3Var3.W3.e;
                        if (ul3Var3.x3) {
                        }
                        ul3Var = ul3Var3;
                        f10 = f16;
                        if (ul3Var.L3) {
                        }
                        if (ul3Var.U1 > 0) {
                        }
                        e4fVar = ul3Var.w0;
                        if (e4fVar != null) {
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                        z5 = ul3Var.f2;
                        imageReceiver = ul3Var.c2;
                        if (z5) {
                        }
                        z6 = ul3Var.x;
                        ml3Var = ul3Var.x0;
                        if (z6) {
                            if (!ul3Var.y) {
                            }
                            if (!ul3Var.R0) {
                                float centerX = ml3Var.F.centerX() + an.M(20.33f);
                                float centerY = ml3Var.F.centerY() + an.M(19.0f);
                                qn0Var = ul3Var.G0;
                                if (qn0Var == null) {
                                }
                                rx3.d(qn0Var, centerX, centerY, i7);
                                canvas3.drawCircle(ul3Var.G0.getBounds().exactCenterX(), ul3Var.G0.getBounds().exactCenterY(), an.M(8.0f), fqd.k0(fqd.u0(fqd.X5, bqdVar3)));
                                ul3Var.G0.draw(canvas3);
                            }
                        }
                        if (ul3Var.f2) {
                        }
                        if (imageReceiver.U0) {
                            i9 = 1;
                        }
                        if (ul3Var.l0 > 0.0f) {
                        }
                        ul3Var2 = ul3Var;
                        if (ul3Var2.F0 != 0.0f) {
                        }
                        if (ul3Var2.z1 != 0.0f) {
                        }
                        if (z2) {
                            canvas3.save();
                            canvas3.translate(0.0f, (-ul3Var2.I3) - (ul3Var2.h * ul3Var2.l0));
                            canvas3.clipRect(0.0f, (f10 - ul3Var2.i2.J) * ul3Var2.getMeasuredHeight(), ul3Var2.getMeasuredWidth(), ul3Var2.getMeasuredHeight());
                            ul3Var2.i2.c(canvas3, r12);
                            canvas3.restore();
                        }
                        if (ul3Var2.w2) {
                        }
                        f11 = 0.0f;
                        i10 = 1;
                        if (ul3Var2.w1 != f11) {
                        }
                        canvas2 = canvas;
                        if (z19) {
                        }
                        z7 = ul3Var2.C3;
                        if (!z7) {
                        }
                        float f362222 = ul3Var2.B3;
                        if (z7) {
                        }
                    }
                }
                canvas.restore();
                z11 = z15;
            } else {
                z11 = false;
                b = 3;
            }
            if (this.M0 != 0) {
                int i34 = (this.W2 ? 1 : 0) + (this.U2 ? 2 : z11 ? 1 : 0) + (this.V2 ? 4 : z11 ? 1 : 0);
                int i35 = this.B4;
                if (i35 >= 0 && i35 != i34 && !this.D4) {
                    B(i35, i34);
                }
                boolean z28 = this.D4;
                if (z28) {
                    i34 = this.z4;
                }
                boolean z29 = (i34 & 1) != 0 ? true : z11 ? 1 : 0;
                boolean z30 = (i34 & 2) != 0 ? true : z11 ? 1 : 0;
                boolean z31 = (i34 & 4) != 0 ? true : z11 ? 1 : 0;
                if (z28) {
                    int i36 = this.A4;
                    boolean z32 = (i36 & 1) != 0 ? true : z11 ? 1 : 0;
                    boolean z33 = (i36 & 2) != 0 ? true : z11 ? 1 : 0;
                    i8 = 4;
                    if ((i36 & 4) != 0) {
                        z13 = z31;
                        z14 = true;
                    } else {
                        z13 = z31;
                        z14 = z11 ? 1 : 0;
                    }
                    if (z29 || z32 || !z14 || z33 || !z30 || !z13) {
                        D(canvas, z32, z33, z14, false, f16 - this.C4);
                        D(canvas, z29, z30, z13, false, this.C4);
                    } else {
                        D(canvas, z29, z30, z13, true, this.C4);
                    }
                    ul3Var3 = this;
                    canvas3 = canvas;
                } else {
                    i8 = 4;
                    canvas3 = canvas;
                    D(canvas3, z29, z30, z31, false, 1.0f);
                    ul3Var3 = this;
                }
                ul3Var3.B4 = (ul3Var3.W2 ? 1 : 0) + (ul3Var3.U2 ? 2 : z11 ? 1 : 0) + (ul3Var3.V2 ? i8 : z11 ? 1 : 0);
            } else {
                canvas3 = canvas;
                ul3Var3 = this;
                i8 = 4;
            }
            float f3422222 = 12.5f;
            if (ul3Var3.o4) {
                int M8 = an.M((z10 || pwa.l1) ? 12.5f : 15.5f);
                if (((!z10 && !pwa.l1) || ul3Var3.U()) && ul3Var3.O()) {
                    M8 -= an.M(9.0f);
                }
                nn nnVar = ul3Var3.s4;
                if (nnVar != null) {
                    nnVar.setBounds(ul3Var3.B2 - an.M(19.0f), an.M(-1.0f) + M8, ul3Var3.B2 - an.M(2.0f), an.M(16.0f) + M8);
                    bqdVar3 = bqdVar4;
                    nnVar.k(Integer.valueOf(fqd.u0(fqd.t9, bqdVar3)));
                    nnVar.draw(canvas3);
                    boolean z34 = (!ul3Var3.e1 || ul3Var3.c1 || ul3Var3.T0) ? true : z11 ? 1 : 0;
                    if (ul3Var3.m1 != 2 || ((!z34 && ul3Var3.f1 <= 0.0f) || ul3Var3.n4 || !((b2 = ul3Var3.t4) == 0 || b2 == b))) {
                        i7 = 17;
                    } else {
                        float f39 = ul3Var3.f1;
                        if (z34) {
                            if (f39 != f16) {
                                float f40 = f39 + 0.10666667f;
                                ul3Var3.f1 = f40;
                                if (f40 > f16) {
                                    ul3Var3.f1 = f16;
                                } else {
                                    ul3Var3.invalidate();
                                }
                            }
                        } else if (f39 != 0.0f) {
                            float f41 = f39 - 0.10666667f;
                            ul3Var3.f1 = f41;
                            if (f41 < 0.0f) {
                                ul3Var3.f1 = 0.0f;
                            } else {
                                ul3Var3.invalidate();
                            }
                        }
                        float M9 = ((ul3Var3.p4 || ul3Var3.t4 == b) ? ul3Var3.M2 : ul3Var3.L2) - an.M((z10 || pwa.l1) ? 0.0f : f16);
                        float M10 = an.M(pwa.l1 ? 13.5f : 17.5f);
                        if (((!z10 && !pwa.l1) || ul3Var3.U()) && ul3Var3.O()) {
                            M10 -= an.M(ul3Var3.U() ? 8.0f : 9.0f);
                        }
                        ai0.p(fqd.Z0, M9, M10);
                        ai0.p(fqd.a1, M9, M10);
                        i7 = 17;
                        rx3.d(fqd.b1, fqd.Z0.getBounds().exactCenterX() + an.M(2.0f), fqd.Z0.getBounds().exactCenterY(), 17);
                        if (ul3Var3.f1 != f16) {
                            canvas3.save();
                            float f42 = ul3Var3.f1;
                            canvas3.scale(f42, f42, fqd.Z0.getBounds().centerX(), fqd.Z0.getBounds().centerY());
                            if (ul3Var3.T0) {
                                fqd.b1.setAlpha((int) (ul3Var3.f1 * 255.0f));
                                fqd.b1.draw(canvas3);
                                fqd.b1.setAlpha(q28.d4);
                            } else if (ul3Var3.e1) {
                                fqd.a1.setAlpha((int) (ul3Var3.f1 * 255.0f));
                                fqd.a1.draw(canvas3);
                                fqd.a1.setAlpha(q28.d4);
                            } else {
                                fqd.Z0.setAlpha((int) (ul3Var3.f1 * 255.0f));
                                fqd.Z0.draw(canvas3);
                                fqd.Z0.setAlpha(q28.d4);
                            }
                            canvas3.restore();
                        } else if (ul3Var3.T0) {
                            fqd.b1.draw(canvas3);
                        } else if (ul3Var3.e1) {
                            fqd.a1.draw(canvas3);
                        } else {
                            fqd.Z0.draw(canvas3);
                        }
                    }
                    if (ul3Var3.n4) {
                        float M11 = an.M((z10 || pwa.l1) ? 13.5f : 16.5f);
                        if (((!z10 && !pwa.l1) || ul3Var3.U()) && ul3Var3.O()) {
                            M11 -= an.M(9.0f);
                        }
                        ai0.p(fqd.c1, ul3Var3.L2 - an.M(f16), M11);
                        ai0.p(fqd.g1, ul3Var3.L2 - an.M(f16), M11);
                        fqd.c1.draw(canvas3);
                        fqd.g1.draw(canvas3);
                        wbVar2 = wbVar;
                    } else if (ul3Var3.p4) {
                        int M12 = an.M((z10 || pwa.l1) ? 12.5f : 15.5f);
                        if (((!z10 && !pwa.l1) || ul3Var3.U()) && ul3Var3.O()) {
                            M12 -= an.M(9.0f);
                        }
                        nn nnVar2 = ul3Var3.r4;
                        if (nnVar2 != null) {
                            wbVar2 = wbVar;
                            wbVar2.setTranslationX((f24 + ul3Var3.L2) - an.M(2.0f));
                            wbVar2.setTranslationY((f9 + M12) - an.M(4.0f));
                            if (ul3Var3.l0 > 0.0f) {
                                nnVar2.setBounds(ul3Var3.L2 - an.M(2.0f), M12 - an.M(4.0f), an.M(20.0f) + ul3Var3.L2, an.M(22.0f) + (M12 - an.M(4.0f)));
                                nnVar2.draw(canvas3);
                                z12 = z11 ? 1 : 0;
                            } else {
                                z12 = true;
                            }
                            nnVar2.k(Integer.valueOf(fqd.u0(fqd.t9, bqdVar3)));
                        } else {
                            wbVar2 = wbVar;
                            Drawable drawable2 = a19.d().e;
                            int M13 = ul3Var3.L2 - an.M(f16);
                            if (!z10 && !pwa.l1) {
                                f3422222 = 15.5f;
                            }
                            ai0.o(M13, an.M(f3422222), drawable2);
                            drawable2.draw(canvas3);
                            z12 = z11 ? 1 : 0;
                        }
                        z4 = z12;
                        if (!ul3Var3.C3 || ul3Var3.B3 != 0.0f) {
                            if (!oo6.a0) {
                                Paint paintReorderGradient = ul3Var3.getPaintReorderGradient();
                                paintReorderGradient.setAlpha((int) (ul3Var3.B3 * 255.0f));
                                canvas3.save();
                                canvas3.translate(ul3Var3.H3 - an.M(f15), ul3Var3.G3);
                                float f43 = f15;
                                canvas.drawRect(0.0f, 0.0f, dd9.f(f43, ul3Var3.H3, ul3Var3.getMeasuredWidth()), an.M(f43), paintReorderGradient);
                                canvas3 = canvas;
                                canvas3.restore();
                            }
                            fqd.W0.setAlpha((int) (ul3Var3.B3 * 255.0f));
                            ai0.o(ul3Var3.H3, ul3Var3.G3, fqd.W0);
                            fqd.W0.draw(canvas3);
                        }
                        float f3522222 = ul3Var3.W3.e;
                        if (ul3Var3.x3) {
                            RectF rectF5 = rectF;
                            if (((ul3Var3.K3 || ul3Var3.f4) && ul3Var3.P3) || ul3Var3.Z3 != f16 || ul3Var3.g4 || ul3Var3.a4 != f16 || ul3Var3.h4 || f3522222 > 0.0f) {
                                boolean Q = ul3Var3.Q();
                                canvas3 = canvas;
                                f10 = f16;
                                E(canvas3, Q, ul3Var3.Q3, ul3Var3.R3, ul3Var3.U3, 1.0f, false);
                                ul3Var = this;
                                if (ul3Var.f4) {
                                    fqd.t0.setAlpha((int) ((f10 - ul3Var.B3) * 255.0f));
                                    if (ul3Var.m4 != null) {
                                        rectF5.set(ul3Var.i4, ul3Var.Q3, an.M(12.666f) + r1 + ul3Var.l4, an.M(20.666f) + ul3Var.Q3);
                                        canvas3.drawRoundRect(rectF5, rectF5.height() / 2.0f, rectF5.height() / 2.0f, (!Q || ul3Var.n1 == 0) ? fqd.t0 : fqd.v0);
                                        fqd.J0.setAlpha((int) ((f10 - ul3Var.B3) * 255.0f));
                                        canvas3.save();
                                        canvas3.translate(an.M(6.333f) + ul3Var.i4, an.M(4.0f) + ul3Var.Q3);
                                        ul3Var.m4.draw(canvas3);
                                        canvas3.restore();
                                    } else {
                                        Drawable drawable3 = fqd.k1;
                                        drawable3.setAlpha((int) ((f10 - ul3Var.B3) * 255.0f));
                                        rx3.d(drawable3, an.M(10.333f) + ul3Var.i4, an.M(10.333f) + ul3Var.Q3, i7);
                                        drawable3.draw(canvas3);
                                    }
                                }
                                if (ul3Var.g4 || ul3Var.a4 != f10) {
                                    f17 = 10.333f;
                                    rectF5.set(ul3Var.j4, ul3Var.Q3, an.M(20.666f) + r1, an.M(20.666f) + ul3Var.Q3);
                                    float f44 = ul3Var.a4;
                                    if (f44 == f10) {
                                        f44 = f10;
                                    } else if (!ul3Var.g4) {
                                        f44 = f10 - f44;
                                    }
                                    Drawable drawable4 = Q ? fqd.o1 : fqd.l1;
                                    drawable4.setAlpha((int) ((f10 - ul3Var.B3) * 255.0f));
                                    rx3.d(drawable4, an.M(10.333f) + r1, an.M(10.333f) + ul3Var.Q3, i7);
                                    rx3.b(canvas3, drawable4, f44);
                                } else {
                                    f17 = 10.333f;
                                }
                                if ((ul3Var.h4 || f3522222 > 0.0f) && f3522222 != 0.0f) {
                                    rectF5.set(ul3Var.k4, ul3Var.Q3, an.M(20.666f) + r1, an.M(20.666f) + ul3Var.Q3);
                                    Drawable drawable5 = Q ? fqd.p1 : fqd.m1;
                                    drawable5.setAlpha((int) ((f10 - ul3Var.B3) * 255.0f));
                                    rx3.d(drawable5, an.M(f17) + r1, an.M(f17) + ul3Var.Q3, i7);
                                    rx3.b(canvas3, drawable5, f3522222);
                                }
                                if (ul3Var.L3) {
                                    if (ul3Var.N3 == null) {
                                        ul3Var.N3 = (LayerDrawable) ul3Var.getContext().getDrawable(R.drawable.dialog_gram_transfer).mutate();
                                    }
                                    int u012 = fqd.u0(ul3Var.Q() ? fqd.P8 : fqd.O8, bqdVar3);
                                    if (ul3Var.O3 != u012) {
                                        Drawable drawable6 = ul3Var.N3.getDrawable(z11 ? 1 : 0);
                                        ul3Var.O3 = u012;
                                        drawable6.setColorFilter(new PorterDuffColorFilter(u012, PorterDuff.Mode.SRC_IN));
                                    }
                                    int M14 = ((an.M(20.666f) - an.M(28.0f)) / 2) + ul3Var.Q3;
                                    LayerDrawable layerDrawable = ul3Var.N3;
                                    int i37 = ul3Var.M3;
                                    layerDrawable.setBounds(i37, M14, an.M(28.0f) + i37, an.M(28.0f) + M14);
                                    ul3Var.N3.setAlpha((int) ((f10 - ul3Var.B3) * 255.0f));
                                    ul3Var.N3.draw(canvas3);
                                }
                                if (ul3Var.U1 > 0) {
                                    float f45 = rl3Var3.l;
                                    if (f45 != f10) {
                                        if (f45 > 0.0f) {
                                            canvas.saveLayerAlpha(0.0f, 0.0f, ul3Var.getWidth(), ul3Var.getHeight(), (int) ((f10 - f45) * 255.0f), 31);
                                            canvas3 = canvas;
                                            if (rl3Var3.m) {
                                                M = -an.M(14.0f);
                                                f18 = rl3Var3.l;
                                            } else {
                                                M = an.M(14.0f);
                                                f18 = rl3Var3.l;
                                            }
                                            canvas3.translate(0.0f, M * f18);
                                        }
                                        for (int i38 = z11 ? 1 : 0; i38 < ul3Var.U1; i38++) {
                                            if (ul3Var.X1[i38]) {
                                                if (ul3Var.W1 == null) {
                                                    Paint paint3 = new Paint(1);
                                                    ul3Var.W1 = paint3;
                                                    paint3.setShadowLayer(an.M(1.34f), 0.0f, an.M(0.34f), 402653184);
                                                    ul3Var.W1.setColor(z11 ? 1 : 0);
                                                }
                                                RectF rectF6 = an.P;
                                                ImageReceiver[] imageReceiverArr = ul3Var.Y1;
                                                ImageReceiver imageReceiver2 = imageReceiverArr[i38];
                                                rectF6.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), imageReceiverArr[i38].w());
                                                imageReceiverArr[i38].g(canvas3);
                                                if (ul3Var.b2[i38]) {
                                                    Path path = ul3Var.y0;
                                                    if (path == null) {
                                                        ul3Var.y0 = new Path();
                                                    } else {
                                                        path.rewind();
                                                    }
                                                    Path path2 = ul3Var.y0;
                                                    int[] iArr = imageReceiverArr[i38].a1;
                                                    path2.addRoundRect(rectF6, iArr[z11 ? 1 : 0], iArr[1], Path.Direction.CW);
                                                    canvas3.save();
                                                    canvas3.clipPath(ul3Var.y0);
                                                    s7b s7bVar3 = ul3Var.z0;
                                                    if (s7bVar3 == null) {
                                                        s7bVar3 = new s7b();
                                                        ul3Var.z0 = s7bVar3;
                                                    }
                                                    s7bVar3.h(fr2.p(-1, 82));
                                                    s7b s7bVar4 = ul3Var.z0;
                                                    ImageReceiver imageReceiver3 = imageReceiverArr[i38];
                                                    s7bVar4.setBounds((int) imageReceiver3.O0, (int) imageReceiver3.P0, (int) imageReceiver3.v(), (int) imageReceiverArr[i38].w());
                                                    ul3Var.z0.draw(canvas3);
                                                    ul3Var.invalidate();
                                                    canvas3.restore();
                                                }
                                                if (ul3Var.a2[i38]) {
                                                    ai0.o((int) (imageReceiverArr[i38].q() - (fqd.R0.getIntrinsicWidth() / 2)), (int) (imageReceiverArr[i38].r() - (fqd.R0.getIntrinsicHeight() / 2)), fqd.R0);
                                                    fqd.R0.draw(canvas3);
                                                }
                                            }
                                        }
                                        if (rl3Var3.l > 0.0f) {
                                            canvas3.restore();
                                        }
                                    }
                                }
                                e4fVar = ul3Var.w0;
                                if (e4fVar != null && !e4fVar.B()) {
                                    canvas3.save();
                                    canvas3.translate(ul3Var.c3, (ul3Var.getMeasuredHeight() - an.M(21.66f)) - (ul3Var.w2 ? 1 : 0));
                                    ul3Var.w0.i(canvas3, ul3Var.d3 - ul3Var.c3);
                                    canvas3.restore();
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                    canvas3.restoreToCount(i15);
                                    r12 = z11;
                                }
                            } else {
                                if (ul3Var3.H1) {
                                    canvas3.save();
                                    float a = ul3Var3.I1.a(0.05f);
                                    RectF rectF7 = ul3Var3.K1;
                                    canvas3.scale(a, a, rectF7.centerX(), rectF7.centerY());
                                    ul3Var3.J1.setColor(fqd.u0(fqd.xi, bqdVar3));
                                    canvas3.drawRoundRect(rectF7, rectF7.height() / 2.0f, rectF7.height() / 2.0f, ul3Var3.J1);
                                    vmd vmdVar = ul3Var3.L1;
                                    if (vmdVar != null) {
                                        vmdVar.c(rectF7.left + an.M(13.0f), rectF7.centerY(), 1.0f, fqd.u0(fqd.Bi, bqdVar3), canvas);
                                    }
                                    canvas.restore();
                                }
                                canvas3 = canvas;
                            }
                        } else {
                            fqd.V0.setAlpha((int) ((f16 - ul3Var3.B3) * 255.0f));
                            RectF rectF8 = rectF;
                            rectF8.set(ul3Var3.z3, ul3Var3.y3, an.M(20.666f) + r0, an.M(20.666f) + ul3Var3.y3);
                            float f46 = an.p * 10.5f;
                            canvas3.drawRoundRect(rectF8, f46, f46, fqd.u0);
                            ai0.o(an.M(4.5f) + ul3Var3.z3, an.M(5.0f) + ul3Var3.y3, fqd.V0);
                            fqd.V0.draw(canvas3);
                        }
                        ul3Var = ul3Var3;
                        f10 = f16;
                        if (ul3Var.L3) {
                        }
                        if (ul3Var.U1 > 0) {
                        }
                        e4fVar = ul3Var.w0;
                        if (e4fVar != null) {
                            canvas3.save();
                            canvas3.translate(ul3Var.c3, (ul3Var.getMeasuredHeight() - an.M(21.66f)) - (ul3Var.w2 ? 1 : 0));
                            ul3Var.w0.i(canvas3, ul3Var.d3 - ul3Var.c3);
                            canvas3.restore();
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                    } else {
                        wbVar2 = wbVar;
                        if (ul3Var3.t4 != 0) {
                            int M15 = an.M((z10 || pwa.l1) ? 12.0f : 15.0f);
                            if (((!z10 && !pwa.l1) || ul3Var3.U()) && ul3Var3.O()) {
                                M15 -= an.M(9.0f);
                            }
                            byte b4 = ul3Var3.t4;
                            vaa vaaVar = b4 != 1 ? b4 != b ? fqd.e1 : fqd.f1 : fqd.d1;
                            ai0.o(ul3Var3.L2, M15, vaaVar);
                            vaaVar.draw(canvas3);
                        }
                    }
                    z4 = z11 ? 1 : 0;
                    if (!ul3Var3.C3) {
                    }
                    if (!oo6.a0) {
                    }
                    fqd.W0.setAlpha((int) (ul3Var3.B3 * 255.0f));
                    ai0.o(ul3Var3.H3, ul3Var3.G3, fqd.W0);
                    fqd.W0.draw(canvas3);
                    float f35222222 = ul3Var3.W3.e;
                    if (ul3Var3.x3) {
                    }
                    ul3Var = ul3Var3;
                    f10 = f16;
                    if (ul3Var.L3) {
                    }
                    if (ul3Var.U1 > 0) {
                    }
                    e4fVar = ul3Var.w0;
                    if (e4fVar != null) {
                    }
                    i15 = i13;
                    r12 = z11;
                    if (i15 != -1) {
                    }
                }
            }
            bqdVar3 = bqdVar4;
            if (ul3Var3.e1) {
            }
            if (ul3Var3.m1 != 2) {
            }
            i7 = 17;
            if (ul3Var3.n4) {
            }
            z4 = z11 ? 1 : 0;
            if (!ul3Var3.C3) {
            }
            if (!oo6.a0) {
            }
            fqd.W0.setAlpha((int) (ul3Var3.B3 * 255.0f));
            ai0.o(ul3Var3.H3, ul3Var3.G3, fqd.W0);
            fqd.W0.draw(canvas3);
            float f352222222 = ul3Var3.W3.e;
            if (ul3Var3.x3) {
            }
            ul3Var = ul3Var3;
            f10 = f16;
            if (ul3Var.L3) {
            }
            if (ul3Var.U1 > 0) {
            }
            e4fVar = ul3Var.w0;
            if (e4fVar != null) {
            }
            i15 = i13;
            r12 = z11;
            if (i15 != -1) {
            }
        } else {
            ul3Var = this;
            i7 = 17;
            bqdVar3 = bqdVar2;
            ol3Var4 = ol3Var3;
            wbVar2 = wbVar;
            r12 = 0;
            f10 = 1.0f;
            i8 = 4;
            z4 = false;
            i9 = 0;
        }
        z5 = ul3Var.f2;
        imageReceiver = ul3Var.c2;
        if (z5) {
            canvas3.save();
            float interpolation2 = ol3Var4.getInterpolation(ul3Var.g2 / 170.0f) + f10;
            canvas3.scale(interpolation2, interpolation2, imageReceiver.q(), imageReceiver.r());
        }
        z6 = ul3Var.x;
        ml3Var = ul3Var.x0;
        if (z6 && (!ul3Var.S || (tL_forumTopic2 = ul3Var.Q) == null || tL_forumTopic2.id != 1 || (ue9Var = ul3Var.i2) == null || !ue9Var.X || ue9Var.Y)) {
            if (!ul3Var.y) {
                vn8 vn8Var = ul3Var.d2;
                if (vn8Var == null) {
                    vn8Var = new vn8();
                    ul3Var.d2 = vn8Var;
                }
                vn8Var.a((int) ml3Var.F.centerX(), (int) ml3Var.F.centerY(), (int) (ml3Var.F.width() / 2.0f));
                canvas3.save();
                canvas3.clipPath(ul3Var.d2);
                imageReceiver.j0(ml3Var.F);
                imageReceiver.g(canvas3);
                canvas3.restore();
            } else if (ul3Var.H) {
                rx3.f(imageReceiver, an.O(f10) + ml3Var.F.centerX(), ml3Var.F.centerY(), an.M(48.0f), an.M(48.0f));
                rx3.a(canvas3, fqd.P0, imageReceiver.q(), imageReceiver.r(), an.M(48.0f));
                imageReceiver.g(canvas3);
            } else {
                boolean z35 = ul3Var.I;
                ml3Var.r = (z35 || ul3Var.M0 != 0) ? true : r12;
                int i39 = ml3Var.z;
                if (z35) {
                    ml3Var.z = 1;
                }
                epb.h(ul3Var.K0, canvas3, imageReceiver, ml3Var);
                if (ml3Var.w) {
                    ul3Var.z();
                }
                ml3Var.z = i39;
            }
            if (!ul3Var.R0 && ((((chat = ul3Var.k2) != null && chat.linked_community_id != 0) || ((user = ul3Var.j2) != null && user.linked_community_id != 0)) && !ul3Var.H && ul3Var.Q0 && !ul3Var.R())) {
                float centerX2 = ml3Var.F.centerX() + an.M(20.33f);
                float centerY2 = ml3Var.F.centerY() + an.M(19.0f);
                qn0Var = ul3Var.G0;
                if (qn0Var == null) {
                    qn0Var = new qn0();
                    ul3Var.G0 = qn0Var;
                }
                rx3.d(qn0Var, centerX2, centerY2, i7);
                canvas3.drawCircle(ul3Var.G0.getBounds().exactCenterX(), ul3Var.G0.getBounds().exactCenterY(), an.M(8.0f), fqd.k0(fqd.u0(fqd.X5, bqdVar3)));
                ul3Var.G0.draw(canvas3);
            }
        }
        if (ul3Var.f2) {
            canvas3.restore();
        }
        if (imageReceiver.U0 && C(canvas)) {
            i9 = 1;
        }
        if (ul3Var.l0 > 0.0f || ul3Var.M0 != 0) {
            ul3Var2 = ul3Var;
        } else {
            boolean Q2 = ul3Var.Q();
            RectF rectF9 = ml3Var.F;
            int width = (int) (((rectF9.width() + rectF9.left) - ul3Var.S3) - an.M(5.0f));
            RectF rectF10 = ml3Var.F;
            E(canvas3, Q2, (int) ((ml3Var.F.height() + imageReceiver.P0) - an.M(22.0f)), width, (int) (((rectF10.width() + rectF10.left) - ul3Var.T3) - an.M(5.0f)), ul3Var.l0, true);
            ul3Var2 = this;
        }
        if (ul3Var2.F0 != 0.0f) {
            canvas3.restore();
        }
        if (ul3Var2.z1 != 0.0f) {
            canvas3.restore();
        }
        if (z2 && ((ul3Var2.M0 != 0 || (ul3Var2.S && (tL_forumTopic = ul3Var2.Q) != null && tL_forumTopic.id == 1)) && ul3Var2.z1 == 0.0f && ul3Var2.i2 != null)) {
            canvas3.save();
            canvas3.translate(0.0f, (-ul3Var2.I3) - (ul3Var2.h * ul3Var2.l0));
            canvas3.clipRect(0.0f, (f10 - ul3Var2.i2.J) * ul3Var2.getMeasuredHeight(), ul3Var2.getMeasuredWidth(), ul3Var2.getMeasuredHeight());
            ul3Var2.i2.c(canvas3, r12);
            canvas3.restore();
        }
        if (ul3Var2.w2) {
            int M16 = (ul3Var2.x2 || (ul3Var2.M0 != 0 && ul3Var2.p1)) ? r12 : an.M(ul3Var2.L);
            if (ul3Var2.l0 != f10) {
                int alpha4 = fqd.h0.getAlpha();
                float f47 = ul3Var2.l0;
                if (f47 != 0.0f) {
                    fqd.h0.setAlpha((int) ((f10 - f47) * alpha4));
                }
                i10 = 1;
                float measuredHeight = (ul3Var2.getMeasuredHeight() - 1) - (ul3Var2.h * ul3Var2.l0);
                if (oo6.a0) {
                    canvas.drawLine(0.0f, measuredHeight, ul3Var2.getMeasuredWidth() - M16, measuredHeight, fqd.h0);
                } else {
                    canvas.drawLine(M16, measuredHeight, ul3Var2.getMeasuredWidth(), measuredHeight, fqd.h0);
                }
                f11 = 0.0f;
                if (ul3Var2.l0 != 0.0f) {
                    fqd.h0.setAlpha(alpha4);
                }
                if (ul3Var2.w1 != f11) {
                    if (Build.VERSION.SDK_INT != 24) {
                        canvas.restore();
                    } else {
                        fqd.s0.setColor(fqd.u0(fqd.X5, bqdVar3));
                        canvas.drawRect(0.0f, 0.0f, ul3Var2.getMeasuredWidth(), ul3Var2.x1 * ul3Var2.w1, fqd.s0);
                        canvas.drawRect(0.0f, ul3Var2.getMeasuredHeight() - ((int) (ul3Var2.y1 * ul3Var2.w1)), ul3Var2.getMeasuredWidth(), ul3Var2.getMeasuredHeight(), fqd.s0);
                        canvas2 = canvas;
                        if (z19) {
                            float f48 = f10 - f20;
                            int measuredHeight2 = (int) (ul3Var2.getMeasuredHeight() * f48);
                            int t0 = fqd.t0(fqd.X5);
                            GradientDrawable gradientDrawable = ul3Var2.S4;
                            if (gradientDrawable == null) {
                                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, null);
                                ul3Var2.S4 = gradientDrawable;
                            }
                            if (ul3Var2.T4 != t0) {
                                ul3Var2.T4 = t0;
                                gradientDrawable.setColors(new int[]{t0, 16777215 & t0});
                            }
                            float a2 = lzg.a((f48 - 0.05f) * 10.0f, 0.0f, f10);
                            ul3Var2.S4.setBounds(r12, measuredHeight2, ul3Var2.getMeasuredWidth(), an.M(6.0f) + measuredHeight2);
                            ul3Var2.S4.setAlpha((int) (a2 * 255.0f));
                            ul3Var2.S4.draw(canvas2);
                            canvas2.restore();
                        }
                        z7 = ul3Var2.C3;
                        if (!z7 || ul3Var2.B3 != 0.0f) {
                            float f3622222 = ul3Var2.B3;
                            if (z7) {
                                f12 = 0.0f;
                                if (f3622222 > 0.0f) {
                                    float f49 = f3622222 - 0.09411765f;
                                    ul3Var2.B3 = f49;
                                    if (f49 < 0.0f) {
                                        ul3Var2.B3 = 0.0f;
                                    }
                                    i9 = i10;
                                }
                                z8 = ul3Var2.p1;
                                float f50 = ul3Var2.G1;
                                if (!z8) {
                                    if (f50 > f12) {
                                        float f51 = f50 - 0.069565214f;
                                        ul3Var2.G1 = f51;
                                        if (f51 < f12) {
                                            ul3Var2.G1 = f12;
                                            f51 = 0.0f;
                                        }
                                        je0 je0Var = ul3Var2.e2;
                                        if (je0Var.n == 2) {
                                            je0Var.o = c93.h.getInterpolation(f51);
                                        }
                                        i9 = i10;
                                    }
                                    if (ul3Var2.f2) {
                                        float f52 = ul3Var2.g2 + 16.0f;
                                        ul3Var2.g2 = f52;
                                        if (f52 >= 170.0f) {
                                            ul3Var2.g2 = 170.0f;
                                            ul3Var2.f2 = r12;
                                        }
                                        i9 = i10;
                                    }
                                    z9 = ul3Var2.D1;
                                    float f53 = ul3Var2.F1;
                                    if (z9) {
                                        if (f53 == 1.0f) {
                                            ul3Var2.F1 = 0.0f;
                                            i9 = i10;
                                        }
                                        float f54 = ul3Var2.E1;
                                        if (f54 > 0.0f) {
                                            float f55 = f54 - 0.053333335f;
                                            ul3Var2.E1 = f55;
                                            if (f55 < 0.0f) {
                                                ul3Var2.E1 = 0.0f;
                                            }
                                        }
                                        i10 = i9;
                                    } else {
                                        if (f53 < 1.0f) {
                                            float f56 = f53 + 0.09411765f;
                                            ul3Var2.F1 = f56;
                                            if (f56 > 1.0f) {
                                                ul3Var2.F1 = 1.0f;
                                                i9 = i10;
                                            }
                                        }
                                        float f57 = ul3Var2.E1;
                                        if (f57 < 1.0f) {
                                            float f58 = f57 + 0.053333335f;
                                            ul3Var2.E1 = f58;
                                            if (f58 > 1.0f) {
                                                ul3Var2.E1 = 1.0f;
                                            }
                                        }
                                        i10 = i9;
                                    }
                                    wbVar2.setVisibility(!z4 ? r12 : i8);
                                    if (i10 == 0) {
                                        ul3Var2.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                if (f50 < 1.0f) {
                                    float f59 = f50 + 0.069565214f;
                                    ul3Var2.G1 = f59;
                                    if (f59 > 1.0f) {
                                        ul3Var2.G1 = 1.0f;
                                        f59 = 1.0f;
                                    }
                                    je0 je0Var2 = ul3Var2.e2;
                                    if (je0Var2.n == 2) {
                                        je0Var2.o = c93.h.getInterpolation(f59);
                                    }
                                    i9 = i10;
                                }
                                if (ul3Var2.f2) {
                                }
                                z9 = ul3Var2.D1;
                                float f532 = ul3Var2.F1;
                                if (z9) {
                                }
                                wbVar2.setVisibility(!z4 ? r12 : i8);
                                if (i10 == 0) {
                                }
                            } else if (f3622222 < 1.0f) {
                                float f60 = f3622222 + 0.09411765f;
                                ul3Var2.B3 = f60;
                                if (f60 > 1.0f) {
                                    ul3Var2.B3 = 1.0f;
                                }
                                i9 = i10;
                            }
                        }
                        f12 = 0.0f;
                        z8 = ul3Var2.p1;
                        float f502 = ul3Var2.G1;
                        if (!z8) {
                        }
                    }
                }
                canvas2 = canvas;
                if (z19) {
                }
                z7 = ul3Var2.C3;
                if (!z7) {
                }
                float f36222222 = ul3Var2.B3;
                if (z7) {
                }
            }
        }
        f11 = 0.0f;
        i10 = 1;
        if (ul3Var2.w1 != f11) {
        }
        canvas2 = canvas;
        if (z19) {
        }
        z7 = ul3Var2.C3;
        if (!z7) {
        }
        float f362222222 = ul3Var2.B3;
        if (z7) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        ue9 ue9Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (T() && (ue9Var = this.i2) != null && pwa.m1 && ue9Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!T() && this.H4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_chat_preview, oo6.M0(2131754936, null)));
            }
        }
        cb cbVar = this.u2;
        if (cbVar == null || !cbVar.a.q) {
            return;
        }
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.l0 != 0.0f || this.S || this.I || !this.x0.a(this, motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5;
        if (this.K0 == 0 && this.J0 == null) {
            return;
        }
        wb wbVar = this.q4;
        if (wbVar != null) {
            wbVar.layout(0, 0, an.M(22.0f), an.M(22.0f));
        }
        if (this.u2 != null) {
            byte b = this.L;
            boolean z2 = this.v2;
            int M2 = an.M(b - ((z2 || pwa.l1) ? (byte) 29 : (byte) 27));
            if (this.n0) {
                i5 = an.M(8.0f);
                M = (getMeasuredHeight() - this.u2.getMeasuredHeight()) >> 1;
            } else {
                if (oo6.a0) {
                    M2 = (i3 - i) - M2;
                }
                int i6 = M2;
                M = an.M(this.a0 + ((z2 || pwa.l1) ? 6 : 0));
                i5 = i6;
            }
            cb cbVar = this.u2;
            cbVar.layout(i5, M, cbVar.getMeasuredWidth() + i5, this.u2.getMeasuredHeight() + M);
        }
        int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
        if (measuredWidth != this.O4 || this.D0) {
            this.D0 = false;
            this.O4 = measuredWidth;
            try {
                t();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        wb wbVar = this.q4;
        if (wbVar != null) {
            wbVar.measure(View.MeasureSpec.makeMeasureSpec(an.M(22.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(22.0f), TLObject.FLAG_30));
        }
        cb cbVar = this.u2;
        if (cbVar != null) {
            cbVar.measure(View.MeasureSpec.makeMeasureSpec(an.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), TLObject.FLAG_30));
        }
        if (this.S) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.v2;
            setMeasuredDimension(size, an.M(((z || pwa.l1) ? this.N : this.M) + ((!O() || ((z || pwa.l1) && !U())) ? (byte) 0 : U() ? this.P : this.O)) + (this.w2 ? 1 : 0));
            this.T = false;
            if (this.S && !O()) {
                t();
                if (this.U) {
                    this.T = true;
                    t();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), A());
        this.x1 = 0;
        this.y1 = getMeasuredHeight();
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        hh7 captionMessage;
        TLRPC.User b2;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.O0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.M0 == 1) {
            sb.append(oo6.M0(2131754089, null));
            sb.append(". ");
        } else {
            if (this.l2 != null) {
                sb.append(oo6.M0(2131754772, null));
                sb.append(". ");
            }
            if (!this.S || this.Q == null) {
                TLRPC.User user = this.j2;
                if (user != null) {
                    if (nee.B(user)) {
                        sb.append(oo6.M0(2131745828, null));
                    } else if (nee.u(this.j2)) {
                        sb.append(oo6.M0(2131754205, null));
                    } else {
                        if (this.j2.bot) {
                            sb.append(oo6.M0(2131753111, null));
                            sb.append(". ");
                        }
                        TLRPC.User user2 = this.j2;
                        if (user2.self) {
                            sb.append(oo6.M0(2131745463, null));
                        } else {
                            sb.append(a03.m(0, user2.first_name, user2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    TLRPC.Chat chat = this.k2;
                    if (chat != null) {
                        if (chat.broadcast) {
                            sb.append(oo6.M0(2131754900, null));
                        } else {
                            sb.append(oo6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.k2.title);
                        sb.append(". ");
                    }
                }
            } else {
                sb.append(oo6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.Q.title);
                sb.append(". ");
            }
        }
        if (this.n4) {
            sb.append(oo6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.c1) {
            sb.append(oo6.M0(2131754824, null));
            sb.append(". ");
        }
        if (V()) {
            sb.append(oo6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.V0;
        if (i > 0) {
            sb.append(oo6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.X0;
        if (i2 > 0) {
            sb.append(oo6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.Y0 > 0) {
            sb.append(oo6.M0(2131754836, null));
            sb.append(". ");
        }
        hh7 hh7Var = this.i1;
        if (hh7Var == null || this.M0 != 0) {
            accessibilityEvent.setContentDescription(sb);
            setContentDescription(sb);
            return;
        }
        int i3 = this.U0;
        if (i3 == 0) {
            i3 = hh7Var.k.date;
        }
        String s = oo6.s(i3, true);
        if (this.i1.Z3()) {
            sb.append(oo6.a0("AccDescrSentDate", null, 2131754760, s));
        } else {
            sb.append(oo6.a0("AccDescrReceivedDate", null, 2131754784, s));
        }
        sb.append(". ");
        if (this.k2 != null && !this.i1.Z3() && this.i1.B3() && this.i1.k.action == null && (b2 = wp7.w1(this.I0).b2(Long.valueOf(this.i1.k.from_id.user_id))) != null) {
            sb.append(a03.m(0, b2.first_name, b2.last_name));
            sb.append(". ");
        }
        if (this.l2 == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.i1.v);
            if (!this.i1.R3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                if (sb2.length() > 0) {
                    sb2.append(". ");
                }
                sb2.append(captionMessage.z);
            }
            StaticLayout staticLayout = this.i3;
            int length = staticLayout == null ? -1 : staticLayout.getText().length();
            if (length > 0) {
                int length2 = sb2.length();
                int indexOf = sb2.indexOf("\n", length);
                if (indexOf < length2 && indexOf >= 0) {
                    length2 = indexOf;
                }
                int indexOf2 = sb2.indexOf("\t", length);
                if (indexOf2 < length2 && indexOf2 >= 0) {
                    length2 = indexOf2;
                }
                int indexOf3 = sb2.indexOf(" ", length);
                if (indexOf3 < length2 && indexOf3 >= 0) {
                    length2 = indexOf3;
                }
                sb.append(sb2.substring(0, length2));
            } else {
                sb.append((CharSequence) sb2);
            }
        }
        accessibilityEvent.setContentDescription(sb);
        setContentDescription(sb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
    
        if (r0 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0084, code lost:
    
        if (r2 == 8) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x008a, code lost:
    
        if (r0.b(r7) != false) goto L51;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.l0 != 0.0f || this.S || this.I || !this.x0.a(this, motionEvent)) {
            ql3 ql3Var = this.g0;
            if (ql3Var == null || ql3Var.l()) {
                if (this.H1) {
                    boolean contains = this.K1.contains(motionEvent.getX(), motionEvent.getY());
                    int action = motionEvent.getAction();
                    o71 o71Var = this.I1;
                    if (action == 0 || motionEvent.getAction() == 2) {
                        o71Var.c(contains);
                    } else {
                        if (o71Var.i && motionEvent.getAction() == 1) {
                            dq3 dq3Var = this.N1;
                            if (dq3Var != null) {
                                dq3Var.a(this.j2);
                            }
                            o71Var.c(false);
                            return true;
                        }
                        if (o71Var.i && motionEvent.getAction() == 3) {
                            o71Var.c(false);
                            return true;
                        }
                    }
                }
                if (this.i0) {
                    wd1 wd1Var = this.f0;
                    if (wd1Var != null) {
                        if (this.l3 != null) {
                            int i = this.m1;
                            if (i != 0) {
                                if (i != 7) {
                                }
                            }
                        }
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        yp3 yp3Var;
        if (i != R.id.acc_action_chat_preview || (yp3Var = this.H4) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        yp3Var.k5(this);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (getParent() != null && getParent().isLayoutRequested()) {
            getParent().requestLayout();
        }
        super.requestLayout();
    }

    public final CharSequence s(CharSequence charSequence) {
        if (this.U1 <= 0) {
            return charSequence;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.insert(0, (CharSequence) " ");
        valueOf.setSpan(new sl3(an.M(((this.P4 + 2) * this.U1) + 3)), 0, 1, 33);
        return valueOf;
    }

    public void setArchivedPullAnimation(ue9 ue9Var) {
        this.i2 = ue9Var;
    }

    public void setBottomClip(int i) {
        this.y1 = i;
    }

    public void setClipProgress(float f) {
        this.w1 = f;
        invalidate();
    }

    public void setCurrentDialogId(long j) {
        this.K0 = j;
    }

    public void setCustomMessage(String str) {
        if (TextUtils.equals(this.L0, str)) {
            return;
        }
        this.L0 = str;
        t();
        requestLayout();
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.L0 = str;
    }

    public void setDialog(pl3 pl3Var) {
        this.J0 = pl3Var;
        this.o1 = 0;
        i0(0, true);
        x();
        w();
        u();
        z();
    }

    public void setDialogCellDelegate(ql3 ql3Var) {
        this.g0 = ql3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.u4 != z) {
            invalidate();
        }
        this.u4 = z;
    }

    public void setIsTransitionSupport(boolean z) {
        this.m0 = z;
    }

    public void setMoving(boolean z) {
        this.n = z;
    }

    public void setOpenBotButton(boolean z) {
        if (this.H1 == z) {
            return;
        }
        if (this.L1 == null) {
            this.L1 = new vmd(oo6.M0(2131752966, null), 14.0f, an.o());
        }
        this.H1 = z;
        this.I1.c(false);
    }

    public void setPinForced(boolean z) {
        this.F3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            t();
        }
        invalidate();
    }

    public void setPreloader(gq3 gq3Var) {
        this.w4 = gq3Var;
    }

    public void setRightFragmentOpenedProgress(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            invalidate();
        }
    }

    public void setSliding(boolean z) {
        this.A1 = z;
    }

    public void setTitleOverride(String str) {
        this.O0 = str;
    }

    public void setTopClip(int i) {
        this.x1 = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f == this.z1) {
            return;
        }
        this.z1 = f;
        qi9 qi9Var = this.B1;
        if (qi9Var != null && f == 0.0f) {
            qi9Var.P(true, 0.0f);
            this.C1 = false;
            this.p1 = pwa.m1;
            this.E1 = 0.0f;
            this.A1 = false;
        }
        float f2 = this.z1;
        if (f2 != 0.0f) {
            this.A1 = true;
        } else {
            this.F1 = 0.0f;
            this.E1 = 0.0f;
            this.D1 = false;
        }
        if (this.A1 && !this.w) {
            boolean z = this.D1;
            boolean z2 = Math.abs(f2) >= ((float) getMeasuredWidth()) * 0.45f;
            this.D1 = z2;
            if (z != z2 && this.p1 == pwa.m1) {
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
        }
        invalidate();
    }

    public void setVisible(boolean z) {
        if (this.C0 != z) {
            this.C0 = z;
            if (z) {
                invalidate();
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(143:15|(1:17)|18|(1:2028)(1:24)|25|(1:2027)(1:29)|30|(1:32)|33|(1:2026)(1:37)|38|(1:40)|41|(1:43)(1:2019)|44|(7:46|(1:48)|49|50|(1:52)|53|54)(1:2018)|55|(1:57)(1:2017)|58|(9:60|(2:62|(2:974|(1:976)(1:977))(2:66|(1:68)(1:973)))(4:978|(1:995)(1:982)|983|(2:991|(1:993)(1:994))(2:987|(1:989)(1:990)))|69|(3:71|(1:73)(4:960|(1:962)|963|(1:968)(1:967))|74)(3:969|(1:971)|972)|75|(1:77)(1:959)|78|(1:80)(1:(1:957)(1:958))|81)(38:996|(2:2013|(1:2015)(1:2016))(2:1000|(1:1002)(1:2012))|1003|(1:(2:1006|(2:1014|(1:1016)(1:1017))(2:1010|(1:1012)(1:1013))))(1:(37:1932|(3:1934|(1:1936)(2:1943|(1:1945)(2:1946|(1:1948)(5:1949|(1:1961)(1:1953)|1954|(1:1960)(1:1958)|1959)))|1937)(2:1962|(8:1964|(1:1966)(2:1984|(1:1986)(12:1987|(2:1989|(2:1991|(6:1993|1968|(2:1970|(2:1972|(3:1976|1977|(2:1979|(1:1981)(1:1982)))))|1983|1977|(0)))(1:2009))(1:2010)|1994|(1:2008)(1:1998)|1999|(1:2007)(1:2005)|2006|1968|(0)|1983|1977|(0)))|1967|1968|(0)|1983|1977|(0))(1:2011))|1938|(1:1942)|1019|(1:1023)|1024|(6:1026|(1:1028)(1:1914)|1029|(1:1031)(1:1913)|1032|(1:1036))(2:1915|(5:1920|(1:1922)(1:1928)|1923|(1:1925)(1:1927)|1926)(1:1919))|1037|(27:1039|(1:(2:1044|(22:1046|(1:1048)|1050|1051|(11:1053|(1:1055)(1:1297)|1056|(3:(1:1059)|1060|(1:1062))|1063|(1:1065)(1:1296)|1066|(1:1068)(1:1295)|1069|(2:1071|(1:1074))|1075)(2:1298|(1:1300)(3:(6:1302|(1:1304)(1:1885)|1305|(1:1307)(1:1884)|(1:1309)(1:1883)|1310)(1:1886)|1311|(4:1832|(7:1847|(2:1875|(1:1877)(1:(2:1879|(1:1881))(1:1882)))(1:1851)|1852|(2:1854|(3:1858|(1:1860)(1:1862)|1861))(2:1872|(1:1874))|1863|(1:1871)(1:1867)|1868)(2:1838|(2:1846|1346)(1:1842))|1843|1319)(4:1315|(1:1317)(2:1320|(2:1322|(1:1324)(2:1325|(1:1327)(4:1328|(2:1330|(1:1332)(2:1333|(1:1335)(2:1336|(1:1338)(2:1339|(2:1341|(1:1343)(1:1344))))))(2:1347|(3:1351|(1:1357)(1:1355)|1356))|1345|1346)))(13:1358|(1:1360)(1:1831)|1361|(2:1375|(2:1377|(10:1379|(9:1381|(1:1383)(3:1824|(1:1826)(1:1828)|1827)|(1:1385)(8:1396|(4:1398|(4:1400|(2:1402|(2:1404|(1:1406)(2:1410|(1:1412)(1:1413))))|1414|(1:1416)(2:1417|(1:1419)(2:1420|(1:1422)(1:1423))))(1:1424)|1407|1408)(2:1425|(9:1436|(1:(2:1451|(23:1482|(1:1823)(1:1490)|1491|(6:1566|(2:1568|(5:1570|(1:1572)|1816|(1:1818)|1820))|1822|1574|(8:1583|(2:1585|(5:1587|(4:1589|(1:1591)|1593|(2:1595|(1:1597)))|1598|1593|(0))(2:1599|(4:1606|(2:1608|(2:1613|(1:1615)(2:1616|(1:1618)(1:1619))))|1620|(2:1665|(3:1667|(2:1669|(1:1671)(1:1673))(2:1674|(1:1676)(1:1677))|1672)(2:1678|(3:1680|(3:(1:1683)(1:1687)|1684|1685)(3:1688|(1:1690)(1:1692)|1691)|1686)(5:1693|(5:1695|(2:1697|(3:1699|(1:1701)(1:1714)|1702))|1715|(0)(0)|1702)(2:1716|(1:1718)(2:1719|(2:1721|(1:1726)(1:1725))(2:1727|(2:1729|(1:1734)(1:1733))(2:1735|(1:1737)(2:1738|(1:1740)(2:1741|(1:1743)(2:1744|(3:1759|(6:1767|(1:1769)|1770|(3:1774|(1:1776)(1:1778)|1777)|1779|(2:1781|(1:1783)))(2:1763|(1:1765))|1766)(2:1748|(4:1750|(2:1752|(1:1754))(1:1757)|1755|1756)(1:1758)))))))))|1703|(2:1708|(2:1710|(1:1712)))|1707)))(6:1624|(1:1626)|1627|(1:1629)(2:1650|(1:1652)(2:1653|(1:1655)(2:1656|(1:1658)(2:1659|(2:1661|(1:1663)(1:1664))))))|1630|(3:1642|(3:1644|(1:1646)(1:1648)|1647)|1649)(4:1634|(1:1636)|(1:1640)|1641)))(1:1605)))|1784|(1:1786)(1:1815)|1787|(7:1789|(3:1806|(1:1808)|1809)(2:1793|(1:1795))|1796|(1:1798)(1:1805)|1799|(2:1801|(1:1803))|1804)|1810|(2:1812|(1:1814)))|1582)|(1:1502)|1503|(2:1511|(17:1513|(1:1557)(1:1517)|1518|1519|1520|(1:1556)(5:1526|1527|1528|1529|1530)|1531|(1:1535)|1536|(4:1538|(1:1540)|1541|(1:1543)(1:1544))|1545|1444|1387|(1:1389)(2:1392|(1:1394)(3:1395|1391|1319))|1390|1391|1319))|1558|1519|1520|(2:1522|1552)|1556|1531|(2:1533|1535)|1536|(0)|1545|1444|1387|(0)(0)|1390|1391|1319)(4:1457|(2:1459|(3:(1:1462)(1:1468)|1463|1464)(3:1469|(1:1471)(1:1473)|1472))(2:1474|(2:1479|(1:1481))(1:1478))|1465|(1:1467)))(1:1450))(1:1442)|1443|1444|1387|(0)(0)|1390|1391|1319)(3:1429|(1:1435)(1:1433)|1434))|1409|1387|(0)(0)|1390|1391|1319)|1386|1387|(0)(0)|1390|1391|1319)|1829|(0)(0)|1386|1387|(0)(0)|1390|1391|1319)))|1830|1829|(0)(0)|1386|1387|(0)(0)|1390|1391|1319))|1318|1319)))|1076|(3:1092|(1:1096)|1097)|1098|(10:1100|(1:1102)(2:1288|(1:1290)(2:1291|(1:1293)))|1103|(3:1279|(1:1287)(1:1285)|1286)(6:1107|(3:1109|(1:(1:1112)(1:1254))(1:1255)|1113)(9:1256|(1:1258)(2:1272|(1:1274)(2:1275|(1:1277)(1:1278)))|1259|(1:1261)(1:1271)|1262|(1:1264)(1:1270)|1265|(1:1267)(1:1269)|1268)|1114|(2:1119|(3:1121|(1:1123)(2:1214|(1:1216)(2:1217|(4:1219|(3:1221|(1:1223)(1:1227)|1224)(2:1228|(3:1230|(1:1242)(1:1234)|1235)(3:1243|(1:1251)(1:1249)|1250))|1225|1226)(1:1252)))|1124))|1253|1124)|1125|(2:1129|(1:1131)(1:(4:1133|(1:1135)|1136|(1:1138))))|1139|1140|(2:1143|(1:1145)(88:1146|(5:1148|(4:1150|(1:1152)|1153|(4:1155|1156|(1:1160)|1161))(2:1163|(4:1165|(1:1167)|1168|(1:1170)(1:1171))(4:1172|(1:1181)(3:1176|(1:1178)(1:1180)|1179)|(2:1158|1160)|1161))|1162|(0)|1161)(5:1182|(4:1184|(1:1186)(2:1187|(1:1189)(2:1190|(2:1204|(4:1206|(1:1208)|1209|(1:1211)(1:1212))(1:1213))(2:1194|(1:1196)(2:1197|(1:1199)(3:1200|(1:1202)|1203)))))|(0)|1161)|1156|(0)|1161)|83|(4:85|(1:87)(1:954)|88|(1:90)(1:953))(1:955)|91|(3:93|(1:95)(1:951)|96)(1:952)|97|(1:99)(1:950)|100|(3:102|(1:104)(1:106)|105)|107|(2:109|(1:111)(1:937))(2:938|(2:940|(2:942|(1:944)(1:945))(2:946|(1:948)(1:949))))|112|(1:936)(1:120)|121|(1:(4:899|(1:901)(2:905|(1:907))|902|(1:904))(2:908|(2:910|(1:912))(2:913|(2:915|(1:917))(2:918|(4:920|(2:922|(1:924)(1:928))(1:929)|925|(1:927))))))(4:125|(1:127)|128|(1:130))|131|(1:133)|134|135|136|(1:138)|139|(1:141)|142|(6:144|145|146|147|(1:149)(1:891)|150)(1:895)|151|(1:153)(1:890)|154|(1:156)|157|(1:889)(1:163)|164|(1:166)(1:888)|167|(1:887)(1:171)|172|173|(5:860|(1:862)(1:885)|863|(2:864|(5:866|(1:868)(1:882)|869|(2:880|881)(2:877|878)|879)(1:883))|884)(9:177|(1:179)(1:859)|180|181|(1:183)(1:858)|184|(1:186)(1:857)|187|(2:188|(5:190|(1:192)(1:206)|193|(2:204|205)(2:201|202)|203)(1:207)))|208|(1:210)(1:856)|211|(1:213)|214|(1:222)|223|(2:225|(1:227)(1:228))|229|(3:231|(1:233)(1:718)|234)(1:(7:753|(4:755|(1:757)(1:852)|758|759)(1:853)|(6:761|(1:763)(1:850)|764|(3:766|(1:768)(1:844)|769)(3:845|(1:847)(1:849)|848)|770|771)(1:851)|772|(2:774|(4:776|(3:778|(1:780)(1:782)|781)|783|(3:785|(1:787)(1:789)|788))(5:790|(3:792|(1:794)(1:796)|795)|797|(3:799|(1:801)(1:803)|802)|804))|805|(2:807|(6:809|(1:811)|812|(3:814|(1:816)(1:818)|817)|819|(3:821|(1:823)(1:825)|824))(7:826|(1:828)|829|(3:831|(1:833)(1:835)|834)|836|(3:838|(1:840)(1:842)|841)|843)))(2:725|(1:752)(6:737|(1:751)(2:741|(1:743)(1:750))|744|(1:746)(1:749)|747|748)))|235|(1:717)(1:255)|256|(14:258|(1:284)(1:262)|263|(1:267)|268|(1:270)|271|(1:273)|274|(1:276)|277|(1:279)(1:283)|280|(1:282))|(7:(1:287)|288|(1:290)|291|(1:304)(1:295)|296|(1:300))|305|(1:716)(1:309)|310|(3:316|(1:318)(1:320)|319)|321|(3:(1:651)(1:326)|327|(2:328|(1:330)(1:331)))(1:(16:678|679|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701))(2:655|(4:660|(1:670)(1:664)|665|(2:666|(1:668)(1:669)))(1:659)))|332|(1:334)|335|336|337|(1:339)(1:649)|340|341|342|343|(2:345|(1:361)(6:349|350|351|352|353|354))|362|363|(4:615|616|(3:618|(2:641|642)|639)|643)|365|(2:613|614)(5:369|(3:603|(1:605)|380)|373|(1:599)(1:379)|380)|381|(8:582|(2:585|586)|587|588|589|(1:591)(1:595)|592|593)(6:385|(2:387|(1:391))|392|393|394|395)|396|397|398|399|400|(9:(8:405|(1:407)|408|(1:410)|411|(1:453)(1:(2:447|(1:449)(1:450))(2:422|(1:424)(2:430|(1:432)(2:433|(3:435|(1:(1:438)(1:440))(1:441)|439)(1:442)))))|425|(2:427|(1:429)))|454|(3:458|(1:(1:467)(2:460|(1:462)(2:463|464)))|(1:466))|468|(3:472|(1:(1:481)(2:474|(1:476)(2:477|478)))|(1:480))|482|(2:488|(1:490))|491|(4:495|(1:497)|498|499))(9:(8:520|(1:522)|523|(4:525|(1:527)|528|(1:530))|531|(1:533)|534|(1:536)(2:537|(1:539)))|540|(4:544|(1:546)|547|548)|549|(4:553|(1:555)|556|557)|558|(4:562|(1:564)|565|566)|567|(1:571))|500|(3:(1:514)(1:509)|510|(1:512)(1:513))|515|516))|1142)|1294|1103|(1:1105)|1279|(1:1281)|1287|1286|1125|(3:1127|1129|(0)(0))|1139|1140|(0)|1142)))|1887|(2:1889|(2:1891|(22:1893|(1:1895)|1050|1051|(0)(0)|1076|(10:1078|1080|1082|1084|1086|1088|1090|1092|(2:1094|1096)|1097)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)))|1897|(22:1899|(1:1901)|1050|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|1903|(1:1905)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|1907|(2:1909|(1:1911))|1887|(0)|1897|(0)|1903|(0)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142))|1018|1019|(2:1021|1023)|1024|(0)(0)|1037|(0)|1907|(0)|1887|(0)|1897|(0)|1903|(0)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|82|83|(0)(0)|91|(0)(0)|97|(0)(0)|100|(0)|107|(0)(0)|112|(1:114)|930|932|936|121|(1:123)|(0)(0)|131|(0)|134|135|136|(0)|139|(0)|142|(0)(0)|151|(0)(0)|154|(0)|157|(1:159)|889|164|(0)(0)|167|(1:169)|887|172|173|(1:175)|860|(0)(0)|863|(3:864|(0)(0)|879)|884|208|(0)(0)|211|(0)|214|(68:216|218|220|222|223|(0)|229|(0)(0)|235|(1:237)|717|256|(0)|(0)|305|(1:307)|716|310|(49:312|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(1:367)|607|609|611|613|614|381|(1:383)|580|582|(2:585|586)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(6:502|504|(1:507)|514|510|(0)(0))|515|516)|714|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(0)|607|609|611|613|614|381|(0)|580|582|(0)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(0)|515|516)|854|218|220|222|223|(0)|229|(0)(0)|235|(0)|717|256|(0)|(0)|305|(0)|716|310|(0)|714|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(0)|607|609|611|613|614|381|(0)|580|582|(0)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(0)|515|516) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:(2:678|679)|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701)) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:678|679|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701)) */
    /* JADX WARN: Code restructure failed: missing block: B:1049:0x062d, code lost:
    
        if (r3.reply_to_msg_id == 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1573:0x0b2b, code lost:
    
        if (r42.id == r14) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1592:0x0b7f, code lost:
    
        if (r51.S != false) goto L595;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1713:0x0f8b, code lost:
    
        if (hh7.Y2(r51.i1.k.rich_message.blocks.get(0)) != false) goto L785;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1819:0x0b39, code lost:
    
        if (xg2.n0(r51.k2) == false) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1821:0x0b41, code lost:
    
        if (ix4.k(r51.i1) != false) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1896:0x0653, code lost:
    
        if (r2.post_messages == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1902:0x065f, code lost:
    
        if (r2.kicked != false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1906:0x0669, code lost:
    
        if (r51.S == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1912:0x0639, code lost:
    
        if (r51.V0 != 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x250d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x24a3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x24a4, code lost:
    
        r8 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x2418, code lost:
    
        if (xg2.g(r51.I0, r51.k2) != false) goto L1768;
     */
    /* JADX WARN: Code restructure failed: missing block: B:645:0x2515, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x2516, code lost:
    
        r14 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x237f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:706:0x222e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:707:0x222f, code lost:
    
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:708:0x2231, code lost:
    
        r2 = r42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:709:0x2237, code lost:
    
        lk4.f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:710:0x2234, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:896:0x1a6a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:897:0x1a6b, code lost:
    
        r32 = 36.0f;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1026:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x17c2  */
    /* JADX WARN: Removed duplicated region for block: B:1039:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:1053:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:1078:0x12f5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x17df  */
    /* JADX WARN: Removed duplicated region for block: B:1100:0x1370  */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x139a  */
    /* JADX WARN: Removed duplicated region for block: B:1127:0x1531  */
    /* JADX WARN: Removed duplicated region for block: B:1131:0x1542  */
    /* JADX WARN: Removed duplicated region for block: B:1132:0x154b  */
    /* JADX WARN: Removed duplicated region for block: B:1143:0x1589  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x187e  */
    /* JADX WARN: Removed duplicated region for block: B:1158:0x16ea  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x18a2  */
    /* JADX WARN: Removed duplicated region for block: B:1281:0x14fc  */
    /* JADX WARN: Removed duplicated region for block: B:1298:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x1969  */
    /* JADX WARN: Removed duplicated region for block: B:1385:0x097d  */
    /* JADX WARN: Removed duplicated region for block: B:1389:0x11e3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x197d  */
    /* JADX WARN: Removed duplicated region for block: B:1392:0x11ee  */
    /* JADX WARN: Removed duplicated region for block: B:1396:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x1982 A[Catch: Exception -> 0x1a6a, TryCatch #4 {Exception -> 0x1a6a, blocks: (B:136:0x1974, B:139:0x197e, B:141:0x1982, B:142:0x198c, B:144:0x1990), top: B:135:0x1974 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x1990 A[Catch: Exception -> 0x1a6a, TRY_LEAVE, TryCatch #4 {Exception -> 0x1a6a, blocks: (B:136:0x1974, B:139:0x197e, B:141:0x1982, B:142:0x198c, B:144:0x1990), top: B:135:0x1974 }] */
    /* JADX WARN: Removed duplicated region for block: B:1533:0x116f  */
    /* JADX WARN: Removed duplicated region for block: B:1538:0x1180  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x19cb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x19d4 A[Catch: Exception -> 0x1a68, TryCatch #13 {Exception -> 0x1a68, blocks: (B:147:0x1998, B:150:0x19ac, B:151:0x19b8, B:154:0x19ce, B:156:0x19d4, B:157:0x19e0, B:159:0x19f3, B:161:0x19f9, B:164:0x1a0a, B:166:0x1a0e, B:167:0x1a48, B:169:0x1a4c, B:171:0x1a53, B:172:0x1a5c, B:888:0x1a27), top: B:146:0x1998 }] */
    /* JADX WARN: Removed duplicated region for block: B:1595:0x0b8d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x19f3 A[Catch: Exception -> 0x1a68, TryCatch #13 {Exception -> 0x1a68, blocks: (B:147:0x1998, B:150:0x19ac, B:151:0x19b8, B:154:0x19ce, B:156:0x19d4, B:157:0x19e0, B:159:0x19f3, B:161:0x19f9, B:164:0x1a0a, B:166:0x1a0e, B:167:0x1a48, B:169:0x1a4c, B:171:0x1a53, B:172:0x1a5c, B:888:0x1a27), top: B:146:0x1998 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x1a0e A[Catch: Exception -> 0x1a68, TryCatch #13 {Exception -> 0x1a68, blocks: (B:147:0x1998, B:150:0x19ac, B:151:0x19b8, B:154:0x19ce, B:156:0x19d4, B:157:0x19e0, B:159:0x19f3, B:161:0x19f9, B:164:0x1a0a, B:166:0x1a0e, B:167:0x1a48, B:169:0x1a4c, B:171:0x1a53, B:172:0x1a5c, B:888:0x1a27), top: B:146:0x1998 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x1a4c A[Catch: Exception -> 0x1a68, TryCatch #13 {Exception -> 0x1a68, blocks: (B:147:0x1998, B:150:0x19ac, B:151:0x19b8, B:154:0x19ce, B:156:0x19d4, B:157:0x19e0, B:159:0x19f3, B:161:0x19f9, B:164:0x1a0a, B:166:0x1a0e, B:167:0x1a48, B:169:0x1a4c, B:171:0x1a53, B:172:0x1a5c, B:888:0x1a27), top: B:146:0x1998 }] */
    /* JADX WARN: Removed duplicated region for block: B:1701:0x0d8e  */
    /* JADX WARN: Removed duplicated region for block: B:1714:0x0d92  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x1a8e  */
    /* JADX WARN: Removed duplicated region for block: B:1889:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:1899:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:1905:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:1909:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:1915:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:1970:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:1979:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x1cb7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x1ce3  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x1cf0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x1d1c  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x1d44  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x206e  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x20a7  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x2131  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x2185  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x2198  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x21b0  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x21b3  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x21c4  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x22a6  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x22c5 A[Catch: Exception -> 0x2314, TryCatch #8 {Exception -> 0x2314, blocks: (B:337:0x22bf, B:339:0x22c5, B:649:0x2311), top: B:336:0x22bf }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x232a A[Catch: Exception -> 0x237f, TryCatch #10 {Exception -> 0x237f, blocks: (B:343:0x2324, B:345:0x232a, B:347:0x232e, B:349:0x2352, B:354:0x2378, B:359:0x2332, B:361:0x2338), top: B:342:0x2324 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x23d9 A[Catch: Exception -> 0x24d9, TRY_ENTER, TRY_LEAVE, TryCatch #12 {Exception -> 0x24d9, blocks: (B:616:0x2387, B:618:0x2399, B:620:0x239f, B:622:0x23a3, B:624:0x23ab, B:626:0x23b1, B:628:0x23b5, B:630:0x23b9, B:632:0x23bd, B:634:0x23c1, B:636:0x23c5, B:641:0x23cf, B:367:0x23d9, B:371:0x23fc, B:375:0x2420, B:377:0x2424, B:379:0x2437, B:383:0x246b, B:387:0x24ae, B:389:0x24bf, B:391:0x24c5, B:582:0x2475, B:585:0x247b, B:603:0x2408, B:605:0x2410, B:609:0x23e3, B:611:0x23e7, B:613:0x23ec), top: B:615:0x2387 }] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x246b A[Catch: Exception -> 0x24d9, TRY_ENTER, TRY_LEAVE, TryCatch #12 {Exception -> 0x24d9, blocks: (B:616:0x2387, B:618:0x2399, B:620:0x239f, B:622:0x23a3, B:624:0x23ab, B:626:0x23b1, B:628:0x23b5, B:630:0x23b9, B:632:0x23bd, B:634:0x23c1, B:636:0x23c5, B:641:0x23cf, B:367:0x23d9, B:371:0x23fc, B:375:0x2420, B:377:0x2424, B:379:0x2437, B:383:0x246b, B:387:0x24ae, B:389:0x24bf, B:391:0x24c5, B:582:0x2475, B:585:0x247b, B:603:0x2408, B:605:0x2410, B:609:0x23e3, B:611:0x23e7, B:613:0x23ec), top: B:615:0x2387 }] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x2533  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x2858  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x2897  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x289d  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x2754  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x2479 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:591:0x248f  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x2492  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x2387 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:649:0x2311 A[Catch: Exception -> 0x2314, TRY_LEAVE, TryCatch #8 {Exception -> 0x2314, blocks: (B:337:0x22bf, B:339:0x22c5, B:649:0x2311), top: B:336:0x22bf }] */
    /* JADX WARN: Removed duplicated region for block: B:652:0x21e5  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x2246  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x2256 A[LOOP:12: B:699:0x2251->B:701:0x2256, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:702:0x22a2 A[EDGE_INSN: B:702:0x22a2->B:332:0x22a2 BREAK  A[LOOP:12: B:699:0x2251->B:701:0x2256], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:719:0x1d7c  */
    /* JADX WARN: Removed duplicated region for block: B:856:0x1cce  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x1704  */
    /* JADX WARN: Removed duplicated region for block: B:862:0x1c03  */
    /* JADX WARN: Removed duplicated region for block: B:866:0x1c68  */
    /* JADX WARN: Removed duplicated region for block: B:883:0x1cb0 A[EDGE_INSN: B:883:0x1cb0->B:884:0x1cb0 BREAK  A[LOOP:13: B:864:0x1c63->B:879:0x1c9c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:885:0x1c24  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x1a27 A[Catch: Exception -> 0x1a68, TryCatch #13 {Exception -> 0x1a68, blocks: (B:147:0x1998, B:150:0x19ac, B:151:0x19b8, B:154:0x19ce, B:156:0x19d4, B:157:0x19e0, B:159:0x19f3, B:161:0x19f9, B:164:0x1a0a, B:166:0x1a0e, B:167:0x1a48, B:169:0x1a4c, B:171:0x1a53, B:172:0x1a5c, B:888:0x1a27), top: B:146:0x1998 }] */
    /* JADX WARN: Removed duplicated region for block: B:890:0x19cd  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x19b6  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x18ce  */
    /* JADX WARN: Removed duplicated region for block: B:908:0x1903  */
    /* JADX WARN: Removed duplicated region for block: B:938:0x1809  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x1764  */
    /* JADX WARN: Removed duplicated region for block: B:950:0x17a3  */
    /* JADX WARN: Removed duplicated region for block: B:952:0x178e  */
    /* JADX WARN: Removed duplicated region for block: B:955:0x1754  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x1793  */
    /* JADX WARN: Type inference failed for: r0v100, types: [android.graphics.drawable.Drawable[]] */
    /* JADX WARN: Type inference failed for: r0v690 */
    /* JADX WARN: Type inference failed for: r0v691 */
    /* JADX WARN: Type inference failed for: r12v31, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r4v282, types: [android.text.StaticLayout] */
    /* JADX WARN: Type inference failed for: r51v0, types: [android.view.View, ul3] */
    /* JADX WARN: Type inference failed for: r5v250, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r5v251, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v119, types: [android.graphics.drawable.Drawable[]] */
    /* JADX WARN: Type inference failed for: r6v126 */
    /* JADX WARN: Type inference failed for: r6v231 */
    /* JADX WARN: Type inference failed for: r6v232 */
    /* JADX WARN: Type inference failed for: r6v233 */
    /* JADX WARN: Type inference failed for: r6v234 */
    /* JADX WARN: Type inference failed for: r7v122, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v124, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v58, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v67, types: [android.text.SpannableStringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t() {
        int i;
        float f;
        float f2;
        boolean z;
        char c;
        String str;
        CharSequence charSequence;
        long j;
        boolean z2;
        int i2;
        TLRPC.DraftMessage draftMessage;
        TLRPC.Chat chat;
        String str2;
        int i3;
        boolean z3;
        CharSequence charSequence2;
        String str3;
        String L0;
        CharSequence charSequence3;
        boolean z4;
        ArrayList<TLRPC.MessageEntity> arrayList;
        j6c j6cVar;
        CharSequence charSequence4;
        int i4;
        boolean z5;
        CharSequence charSequence5;
        CharSequence charSequence6;
        CharSequence charSequence7;
        TLRPC.Chat O0;
        TLRPC.Chat chat2;
        String str4;
        boolean z6;
        hh7 hh7Var;
        String str5;
        CharSequence charSequence8;
        CharSequence charSequence9;
        CharSequence O2;
        TLRPC.Message message;
        CharSequence charSequence10;
        char c2;
        String str6;
        CharSequence charSequence11;
        boolean V;
        char c3;
        int i5;
        String G;
        CharSequence charSequence12;
        hh7 hh7Var2;
        TLRPC.Message message2;
        String str7;
        int i6;
        CharSequence l;
        CharSequence charSequence13;
        CharSequence z1;
        TLRPC.User user;
        hh7 hh7Var3;
        TLRPC.User user2;
        CharSequence charSequence14;
        CharSequence H;
        String str8;
        String str9;
        String str10;
        String str11;
        CharSequence charSequence15;
        String str12;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.MessagePeerReaction> arrayList2;
        CharSequence charSequence16;
        String str13;
        hh7 hh7Var4;
        boolean z7;
        String str14;
        String str15;
        wp7 w1;
        String str16;
        String str17;
        String str18;
        CharSequence V2;
        CharSequence charSequence17;
        String str19;
        int i7;
        CharSequence charSequence18;
        CharSequence charSequence19;
        CharSequence charSequence20;
        String str20;
        String str21;
        CharSequence j2;
        CharSequence charSequence21;
        int i8;
        boolean z8;
        String str22;
        String str23;
        String str24;
        String str25;
        boolean z9;
        boolean z10;
        hh7 hh7Var5;
        TLRPC.Message message3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        hh7 hh7Var6;
        int i9;
        int i10;
        int z11;
        byte b;
        boolean z12;
        float f3;
        float f4;
        float f5;
        float f6;
        int M;
        int M2;
        int M3;
        int i11;
        ImageReceiver[] imageReceiverArr;
        int i12;
        int i13;
        e4f e4fVar;
        float f7;
        boolean z13;
        int max;
        boolean U;
        int M4;
        int i14;
        ImageReceiver[] imageReceiverArr2;
        hh7 hh7Var7;
        CharSequence charSequence22;
        byte b2;
        StaticLayout staticLayout;
        boolean z14;
        int lineCount;
        int lineCount2;
        int lineCount3;
        StaticLayout staticLayout2;
        float primaryHorizontal;
        float primaryHorizontal2;
        int i15;
        int lineCount4;
        int lineCount5;
        int lineCount6;
        CharSequence charSequence23;
        CharSequence charSequence24;
        CharSequence charSequence25;
        CharSequence z15;
        hh7 hh7Var8;
        e4f e4fVar2;
        float f8;
        int M5;
        int M6;
        e4f e4fVar3;
        int M7;
        StaticLayout staticLayout3;
        CharSequence z16;
        boolean z17;
        CharSequence charSequence26;
        String str26;
        SpannableStringBuilder J;
        if (this.m0) {
            return;
        }
        if (this.Q0 && !this.M4.a() && this.M0 == 0 && this.N0 == 0 && this.l2 == null) {
            return;
        }
        if (!this.v2) {
            boolean z18 = pwa.a;
        }
        fqd.y0[0].setTextSize(an.M(17.0f));
        fqd.z0[0].setTextSize(an.M(17.0f));
        fqd.C0[0].setTextSize(an.M(16.0f));
        fqd.E0[0].setTextSize(an.M(16.0f));
        boolean z19 = true;
        fqd.y0[1].setTextSize(an.M(16.0f));
        fqd.z0[1].setTextSize(an.M(16.0f));
        fqd.C0[1].setTextSize(an.M(15.0f));
        fqd.E0[1].setTextSize(an.M(15.0f));
        TextPaint textPaint = fqd.C0[1];
        int u0 = fqd.u0(fqd.c9, this.N4);
        textPaint.linkColor = u0;
        textPaint.setColor(u0);
        this.H0 = true;
        this.P4 = (byte) 18;
        this.P0 = 0;
        String str27 = null;
        CharSequence G1 = (U() || !(this.Q0 || this.S)) ? null : wp7.w1(this.I0).G1(this.K0, getTopicId(), true);
        this.d0 = fqd.C0[this.H0 ? 1 : 0];
        this.K2 = false;
        this.n4 = false;
        this.o4 = false;
        this.p4 = false;
        this.A0 = false;
        this.B0 = false;
        this.t4 = (byte) 0;
        this.D3 = false;
        this.U1 = 0;
        this.V1 = false;
        this.H2 = false;
        boolean z20 = (nee.D(this.j2) || this.y2) ? false : true;
        this.n2 = -1;
        if (!U()) {
            this.l3 = null;
        }
        setOpenBotButton(false);
        if ((this.v2 || pwa.l1) && this.M0 == 0 && !U() && !O()) {
            this.c0 = false;
            i = 2;
        } else {
            this.c0 = true;
            i = 1;
        }
        hh7 hh7Var9 = this.i1;
        if (hh7Var9 != null) {
            hh7Var9.u6(false);
        }
        hh7 hh7Var10 = this.i1;
        CharSequence charSequence27 = hh7Var10 != null ? hh7Var10.v : null;
        if (charSequence27 instanceof Spannable) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence27);
            f2 = 16.0f;
            f = 17.0f;
            for (ebe ebeVar : (ebe[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ebe.class)) {
                spannableStringBuilder.removeSpan(ebeVar);
            }
            for (dbe dbeVar : (dbe[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), dbe.class)) {
                spannableStringBuilder.removeSpan(dbeVar);
            }
            charSequence27 = spannableStringBuilder;
        } else {
            f = 17.0f;
            f2 = 16.0f;
        }
        this.l1 = charSequence27;
        if (this.I) {
            this.D3 = true;
            z = false;
            z20 = false;
        } else {
            z = true;
        }
        pl3 pl3Var = this.J0;
        boolean z21 = z;
        if (pl3Var != null) {
            if (pl3Var.g == 2) {
                this.K2 = true;
                if (this.v2 || pwa.l1) {
                    this.O2 = an.M(12.5f);
                    if (oo6.a0) {
                        this.N2 = (getMeasuredWidth() - an.M(this.L + 6)) - fqd.X0.getIntrinsicWidth();
                        this.B2 = an.M(22.0f);
                    } else {
                        this.N2 = an.M(this.L + 6);
                        this.B2 = fqd.X0.getIntrinsicWidth() + an.M(this.L + 10);
                    }
                } else {
                    this.O2 = an.M(16.5f);
                    if (oo6.a0) {
                        this.N2 = (getMeasuredWidth() - an.M(this.L + 4)) - fqd.X0.getIntrinsicWidth();
                        this.B2 = an.M(18.0f);
                    } else {
                        this.N2 = an.M(this.L + 4);
                        this.B2 = fqd.X0.getIntrinsicWidth() + an.M(this.L + 8);
                    }
                }
            } else {
                this.n4 = !this.q1 && pl3Var.i;
                if (this.v2 || pwa.l1) {
                    if (oo6.a0) {
                        this.B2 = an.M(22.0f);
                    } else {
                        this.B2 = an.M(this.L + 6);
                    }
                } else if (oo6.a0) {
                    this.B2 = an.M(18.0f);
                } else {
                    this.B2 = an.M(this.L + 4);
                }
            }
            pl3 pl3Var2 = this.J0;
            if (pl3Var2.g == 1) {
                L0 = oo6.L0(2131750383);
                pl3 pl3Var3 = this.J0;
                if (pl3Var3.j) {
                    this.d0 = fqd.E0[this.H0 ? 1 : 0];
                    J = J(i, this.i1.v, null);
                    J.setSpan(new yw4(fqd.i9, this.N4), 0, J.length(), 33);
                } else {
                    String str28 = pl3Var3.b;
                    if (str28.length() > 150) {
                        str28 = str28.substring(0, q28.f2);
                    }
                    J = (this.v2 || pwa.l1) ? J(i, str28, L0) : J(i, str28.replace('\n', ' '), L0);
                }
                CharSequence l2 = o24.l(J, fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                z17 = false;
                charSequence26 = l2;
            } else {
                String str29 = pl3Var2.b;
                if (pl3Var2.j) {
                    this.d0 = fqd.E0[this.H0 ? 1 : 0];
                }
                z17 = true;
                L0 = null;
                charSequence26 = str29;
            }
            c = '\n';
            str16 = oo6.e1(this.J0.h);
            byte b3 = this.J0.d;
            if (b3 != 0) {
                this.K3 = true;
                str26 = String.format("%d", Integer.valueOf(b3));
            } else {
                this.K3 = false;
                str26 = null;
            }
            pl3 pl3Var4 = this.J0;
            int i16 = pl3Var4.k;
            if (i16 == 2) {
                this.U2 = true;
                this.V2 = true;
                this.W2 = false;
            } else if (i16 == 1) {
                this.U2 = false;
                this.V2 = true;
                this.W2 = false;
            } else {
                this.W2 = false;
                this.U2 = false;
                this.V2 = false;
            }
            this.x3 = false;
            charSequence18 = pl3Var4.a;
            charSequence21 = charSequence26;
            z19 = z17;
            str20 = str26;
            str19 = null;
            str3 = null;
            z5 = z21;
            charSequence17 = "";
            i7 = -1;
        } else {
            c = '\n';
            if (this.v2 || pwa.l1) {
                if (oo6.a0) {
                    this.B2 = an.M(22.0f);
                } else {
                    this.B2 = an.M(this.L + 6);
                }
            } else if (oo6.a0) {
                this.B2 = an.M(18.0f);
            } else {
                this.B2 = an.M(this.L + 4);
            }
            TLRPC.EncryptedChat encryptedChat = this.l2;
            int i17 = this.M0;
            if (encryptedChat != null) {
                if (i17 == 0) {
                    this.K2 = true;
                    if (this.v2 || pwa.l1) {
                        this.O2 = an.M(12.5f);
                        if (oo6.a0) {
                            this.N2 = (getMeasuredWidth() - an.M(this.L + 6)) - fqd.X0.getIntrinsicWidth();
                            this.B2 = an.M(22.0f);
                        } else {
                            this.N2 = an.M(this.L + 6);
                            this.B2 = fqd.X0.getIntrinsicWidth() + an.M(this.L + 10);
                        }
                    } else {
                        this.O2 = an.M(16.5f);
                        if (oo6.a0) {
                            this.N2 = (getMeasuredWidth() - an.M(this.L + 4)) - fqd.X0.getIntrinsicWidth();
                            this.B2 = an.M(18.0f);
                        } else {
                            this.N2 = an.M(this.L + 4);
                            this.B2 = fqd.X0.getIntrinsicWidth() + an.M(this.L + 8);
                        }
                    }
                }
            } else if (i17 == 0 && !this.S) {
                TLRPC.Chat chat3 = this.k2;
                if (chat3 != null) {
                    long c4 = cm3.c(chat3);
                    TLRPC.Chat chat4 = this.k2;
                    if (chat4.scam) {
                        this.t4 = (byte) 1;
                        fqd.d1.a();
                    } else if (chat4.fake) {
                        this.t4 = (byte) 2;
                        fqd.e1.a();
                    } else if (cm3.f(chat4.emoji_status) != 0) {
                        this.p4 = true;
                        this.H2 = true;
                        nn nnVar = this.r4;
                        nnVar.a = oo6.a0;
                        nnVar.j(cm3.f(this.k2.emoji_status), false);
                        this.r4.m(cm3.A(this.k2.emoji_status), false);
                    } else {
                        boolean z22 = this.q1;
                        this.n4 = !z22 && this.k2.verified;
                        this.o4 = (z22 || this.k2.bot_verification_icon == 0) ? false : true;
                    }
                    charSequence = charSequence27;
                    j = c4;
                    str = "%d";
                } else {
                    TLRPC.User user3 = this.j2;
                    if (user3 != null) {
                        j = cm3.c(user3);
                        TLRPC.User user4 = this.j2;
                        if (user4.scam) {
                            this.t4 = (byte) 1;
                            fqd.d1.a();
                        } else if (user4.fake) {
                            this.t4 = (byte) 2;
                            fqd.e1.a();
                        } else {
                            if (this.l2 == null) {
                                charSequence = charSequence27;
                                if (cm3.B(this.K0)) {
                                    str = "%d";
                                } else {
                                    str = "%d";
                                    if (wp7.w1(this.I0).v2(this.j2.id)) {
                                        this.t4 = (byte) 3;
                                        fqd.f1.a();
                                        if (this.t4 != 3) {
                                            wp7.w1(this.I0);
                                            if (wp7.J2(this.j2)) {
                                                long j3 = aee.h(this.I0).n;
                                                long j4 = this.j2.id;
                                                if (j3 != j4 && j4 != 0) {
                                                    z2 = true;
                                                    this.p4 = z2;
                                                    if (z2) {
                                                        Long i18 = nee.i(this.j2);
                                                        nn nnVar2 = this.r4;
                                                        nnVar2.a = oo6.a0;
                                                        if (i18 != null) {
                                                            this.H2 = true;
                                                            nnVar2.j(i18.longValue(), false);
                                                            this.r4.m(cm3.A(this.j2.emoji_status), false);
                                                        } else {
                                                            this.H2 = true;
                                                            nnVar2.g(a19.d().e, false);
                                                            this.r4.m(false, false);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z2 = false;
                                        this.p4 = z2;
                                        if (z2) {
                                        }
                                    }
                                }
                            } else {
                                str = "%d";
                                charSequence = charSequence27;
                            }
                            boolean z23 = this.q1;
                            this.n4 = !z23 && this.j2.verified;
                            this.o4 = (z23 || nee.D(this.j2) || this.j2.bot_verification_icon == 0) ? false : true;
                            if (this.t4 != 3) {
                            }
                            z2 = false;
                            this.p4 = z2;
                            if (z2) {
                            }
                        }
                        str = "%d";
                        charSequence = charSequence27;
                        if (this.t4 != 3) {
                        }
                        z2 = false;
                        this.p4 = z2;
                        if (z2) {
                        }
                    } else {
                        str = "%d";
                        charSequence = charSequence27;
                        j = 0;
                    }
                }
                if (j != 0 && this.o4) {
                    this.s4.j(j, false);
                }
                i2 = this.U0;
                if (i2 == 0 && (hh7Var6 = this.i1) != null) {
                    i2 = hh7Var6.k.date;
                }
                if (!this.S) {
                    boolean z24 = c57.e0(this.I0).V(this.K0, (long) getTopicId()) != null;
                    this.o2 = z24;
                    TLRPC.DraftMessage U2 = !z24 ? c57.e0(this.I0).U(this.K0, getTopicId()) : null;
                    this.p2 = U2;
                    if (U2 != null && TextUtils.isEmpty(U2.message)) {
                        this.p2 = null;
                    }
                } else if (this.Q0 || this.v0) {
                    boolean z25 = c57.e0(this.I0).V(this.K0, (long) getTopicId()) != null;
                    this.o2 = z25;
                    this.p2 = !z25 ? c57.e0(this.I0).U(this.K0, 0L) : null;
                } else {
                    this.o2 = false;
                    this.p2 = null;
                }
                if (!this.o2) {
                    TLRPC.DraftMessage draftMessage2 = this.p2;
                    if (draftMessage2 != null) {
                        if (draftMessage2 != null && TextUtils.isEmpty(draftMessage2.message)) {
                            TLRPC.DraftMessage draftMessage3 = this.p2;
                            if (draftMessage3.rich_message == null) {
                                TLRPC.InputReplyTo inputReplyTo = draftMessage3.reply_to;
                                if (inputReplyTo != null) {
                                }
                                this.p2 = null;
                                this.o2 = false;
                                str2 = "d ";
                                if (!U()) {
                                    this.p2 = null;
                                    this.o2 = false;
                                    this.b0 = true;
                                    j0();
                                    L0 = xg2.p0(this.k2) ? null : an.V(getMessageNameString());
                                    if (xg2.p0(this.k2)) {
                                        if (i == 1) {
                                            i = 2;
                                        }
                                        L0 = null;
                                        if (i == 3) {
                                            i = 4;
                                        }
                                    }
                                    charSequence6 = K();
                                    hh7 hh7Var11 = this.i1;
                                    String M8 = this.i1 != null ? M(i, L0, hh7Var11 != null ? wp7.w1(hh7Var11.K1).I1(this.i1.k.restriction_reason) : null, true) : "";
                                    String str30 = M8;
                                    if (this.h0) {
                                        int length = M8.length();
                                        str30 = M8;
                                        str30 = M8;
                                        if (length >= 0 && L0 != null) {
                                            ?? valueOf = SpannableStringBuilder.valueOf(M8);
                                            valueOf.setSpan(new yw4(fqd.R8, this.N4), 0, Math.min(valueOf.length(), L0.length() + 1), 0);
                                            str30 = valueOf;
                                        }
                                    }
                                    this.d0 = fqd.C0[this.H0 ? 1 : 0];
                                    str3 = null;
                                    z5 = z21;
                                    charSequence5 = "";
                                    i4 = -1;
                                    str27 = str30;
                                } else if (TextUtils.isEmpty(this.L0)) {
                                    if (G1 != null) {
                                        this.m2 = G1;
                                        int intValue = wp7.w1(this.I0).H1(this.K0, getTopicId()).intValue();
                                        this.n2 = intValue;
                                        mkb s0 = fqd.s0(intValue);
                                        int M9 = s0 != null ? an.M(3.0f) + s0.getIntrinsicWidth() : 0;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        CharSequence replace = TextUtils.replace(G1, new String[]{"..."}, new String[]{""});
                                        int indexOf = this.n2 == 5 ? replace.toString().indexOf("**oo**") : -1;
                                        if (indexOf >= 0) {
                                            spannableStringBuilder2.append(replace).setSpan(new sl3(fqd.s0(this.n2).getIntrinsicWidth()), indexOf, indexOf + 6, 0);
                                        } else {
                                            spannableStringBuilder2.append((CharSequence) " ").append(replace).setSpan(new sl3(M9), 0, 1, 0);
                                        }
                                        i3 = indexOf;
                                        z3 = false;
                                        charSequence2 = spannableStringBuilder2;
                                    } else {
                                        this.m2 = null;
                                        this.n2 = -1;
                                        i3 = -1;
                                        z3 = true;
                                        charSequence2 = "";
                                    }
                                    if (this.o2 || this.p2 != null) {
                                        str3 = null;
                                        L0 = oo6.L0(2131751265);
                                        TLRPC.DraftMessage draftMessage4 = this.p2;
                                        if (draftMessage4 == null || !TextUtils.isEmpty(draftMessage4.message) || this.p2.rich_message != null) {
                                            TLRPC.DraftMessage draftMessage5 = this.p2;
                                            if (draftMessage5 != null && (j6cVar = draftMessage5.rich_message) != null) {
                                                charSequence3 = hh7.f0(j6cVar, q28.f2);
                                            } else if (this.o2) {
                                                charSequence3 = oo6.L0(2131753935);
                                            } else if (draftMessage5 != null) {
                                                String str31 = draftMessage5.message;
                                                int length2 = str31.length();
                                                charSequence3 = str31;
                                                if (length2 > 150) {
                                                    charSequence3 = str31.subSequence(0, q28.f2);
                                                }
                                            } else {
                                                charSequence3 = "";
                                            }
                                            SpannableString spannableString = new SpannableString(charSequence3);
                                            TLRPC.DraftMessage draftMessage6 = this.p2;
                                            if (draftMessage6 != null) {
                                                c57.j(draftMessage6, spannableString);
                                                TLRPC.DraftMessage draftMessage7 = this.p2;
                                                if (draftMessage7 != null && (arrayList = draftMessage7.entities) != null) {
                                                    TextPaint textPaint2 = this.d0;
                                                    c57.a(arrayList, spannableString, textPaint2 == null ? null : textPaint2.getFontMetricsInt());
                                                }
                                            } else if (this.o2) {
                                                spannableString.setSpan(new yw4(fqd.j9, this.N4), 0, spannableString.length(), 33);
                                            }
                                            SpannableStringBuilder J2 = J(i, an.O2(spannableString), L0);
                                            if ((this.v2 || pwa.l1) && !O()) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                                J2.setSpan(new yw4(fqd.d9, this.N4), 0, L0.length() + 1, 33);
                                            }
                                            charSequence4 = o24.l(J2, fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt(), z4);
                                        } else if ((this.v2 || pwa.l1) && !O()) {
                                            i4 = i3;
                                            z5 = z21;
                                            str27 = null;
                                            z19 = false;
                                            charSequence5 = charSequence2;
                                            charSequence6 = "";
                                        } else {
                                            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(L0);
                                            valueOf2.setSpan(new yw4(fqd.d9, this.N4), 0, L0.length(), 33);
                                            charSequence4 = valueOf2;
                                        }
                                        i4 = i3;
                                        str27 = null;
                                        z19 = false;
                                        charSequence7 = charSequence4;
                                        charSequence5 = charSequence2;
                                        charSequence6 = charSequence7;
                                        z5 = z21;
                                    } else {
                                        if (this.k1) {
                                            this.d0 = fqd.E0[this.H0 ? 1 : 0];
                                            charSequence16 = oo6.L0(2131748936);
                                        } else {
                                            hh7 hh7Var12 = this.i1;
                                            if (hh7Var12 != null) {
                                                String I1 = wp7.w1(hh7Var12.K1).I1(this.i1.k.restriction_reason);
                                                long d1 = this.i1.d1();
                                                boolean D = cm3.D(d1);
                                                str3 = null;
                                                int i19 = this.I0;
                                                if (D) {
                                                    wp7.w1(i19).b2(Long.valueOf(d1));
                                                    O0 = null;
                                                } else {
                                                    O0 = wp7.w1(i19).O0(Long.valueOf(-d1));
                                                }
                                                this.P3 = true;
                                                if (this.m1 == 0 && this.K0 > 0 && this.i1.a4() && (tL_messageReactions = this.i1.k.reactions) != null && (arrayList2 = tL_messageReactions.recent_reactions) != null && !arrayList2.isEmpty() && this.Y0 > 0) {
                                                    TLRPC.MessagePeerReaction messagePeerReaction = this.i1.k.reactions.recent_reactions.get(0);
                                                    if (messagePeerReaction.unread) {
                                                        long j5 = messagePeerReaction.peer_id.user_id;
                                                        if (j5 != 0) {
                                                            chat2 = O0;
                                                            if (j5 != aee.h(this.I0).n) {
                                                                kl9 d = kl9.d(messagePeerReaction.reaction);
                                                                this.d0 = fqd.E0[this.H0 ? 1 : 0];
                                                                String str32 = d.f;
                                                                z6 = true;
                                                                if (str32 != null) {
                                                                    str4 = oo6.Z(2131745967, str32);
                                                                } else {
                                                                    String Z = oo6.Z(2131745967, "**reaction**");
                                                                    int indexOf2 = Z.indexOf("**reaction**");
                                                                    ?? spannableStringBuilder3 = new SpannableStringBuilder(Z.replace("**reaction**", "d"));
                                                                    long j6 = d.g;
                                                                    TextPaint textPaint3 = this.d0;
                                                                    spannableStringBuilder3.setSpan(new ao(j6, textPaint3 == null ? null : textPaint3.getFontMetricsInt()), indexOf2, indexOf2 + 1, 0);
                                                                    str4 = spannableStringBuilder3;
                                                                    z6 = true;
                                                                }
                                                                if (z6) {
                                                                    charSequence9 = str4;
                                                                } else {
                                                                    int i20 = this.m1;
                                                                    if (i20 == 2) {
                                                                        TLRPC.Chat chat5 = this.k2;
                                                                        if (chat5 != null) {
                                                                            if (xg2.T(chat5)) {
                                                                                TLRPC.Chat chat6 = this.k2;
                                                                                if (!chat6.megagroup) {
                                                                                    int i21 = chat6.participants_count;
                                                                                    str11 = i21 != 0 ? oo6.I(i21, "Subscribers") : !xg2.t0(chat6) ? oo6.L0(2131752258).toLowerCase() : oo6.L0(2131752247).toLowerCase();
                                                                                }
                                                                            }
                                                                            TLRPC.Chat chat7 = this.k2;
                                                                            int i22 = chat7.participants_count;
                                                                            str11 = i22 != 0 ? oo6.I(i22, "Members") : chat7.has_geo ? oo6.L0(2131748281) : !xg2.t0(chat7) ? oo6.L0(2131748280).toLowerCase() : oo6.L0(2131748277).toLowerCase();
                                                                        } else {
                                                                            str11 = "";
                                                                        }
                                                                        this.P3 = false;
                                                                        str9 = str11;
                                                                    } else if (i20 == 3 && nee.D(this.j2)) {
                                                                        yp3 yp3Var = this.H4;
                                                                        str9 = oo6.L0((yp3Var == null || !yp3Var.S0) ? 2131745458 : 2131745457);
                                                                    } else {
                                                                        boolean z26 = this.v2;
                                                                        if (!z26 && !pwa.l1 && this.N0 != 0) {
                                                                            H = I();
                                                                        } else if (z26 || pwa.l1 || this.M0 == 0) {
                                                                            hh7 hh7Var13 = this.i1;
                                                                            if (!(hh7Var13.k instanceof TLRPC.TL_messageService) || (hh7.P4(hh7Var13) && !(this.i1.k.action instanceof TLRPC.TL_messageActionTopicCreate))) {
                                                                                this.b0 = true;
                                                                                j0();
                                                                                String V3 = (this.u0 || (user2 = this.j2) == null || !user2.self || this.i1.a4()) ? null : an.V(getMessageNameString());
                                                                                if ((!this.u0 || (user = this.j2) == null || user.self || (hh7Var3 = this.i1) == null || !hh7Var3.a4()) && V3 == null && ((hh7Var = this.i1) == null || (message2 = hh7Var.k) == null || message2.guestchat_via_from == null)) {
                                                                                    TLRPC.Chat chat8 = this.k2;
                                                                                    if (chat8 != null) {
                                                                                        long j7 = chat8.id;
                                                                                        if (j7 > 0) {
                                                                                            str5 = "d ";
                                                                                            if (chat2 != null) {
                                                                                            }
                                                                                            if (xg2.T(chat8)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str5 = "d ";
                                                                                    TLRPC.User user5 = this.j2;
                                                                                    if (user5 == null || user5.id != 489000 || (hh7Var2 = this.i1) == null || hh7Var2.a1() == null) {
                                                                                        boolean isEmpty = TextUtils.isEmpty(I1);
                                                                                        CharSequence charSequence28 = I1;
                                                                                        if (isEmpty) {
                                                                                            boolean P4 = hh7.P4(this.i1);
                                                                                            hh7 hh7Var14 = this.i1;
                                                                                            if (P4) {
                                                                                                CharSequence charSequence29 = hh7Var14.w;
                                                                                                if (charSequence29 != null) {
                                                                                                    charSequence12 = charSequence29;
                                                                                                    if (hh7Var14.k.action instanceof TLRPC.TL_messageActionTopicCreate) {
                                                                                                        charSequence12 = charSequence29;
                                                                                                    }
                                                                                                    charSequence28 = charSequence12;
                                                                                                    if (hh7Var14.j2[0] instanceof fx4) {
                                                                                                        TLRPC.TL_forumTopic g = wp7.w1(this.I0).m4.g(-this.i1.D0(), hh7.h2(this.I0, this.i1.k, true));
                                                                                                        charSequence28 = charSequence12;
                                                                                                        if (g != null) {
                                                                                                            ((fx4) this.i1.j2[0]).b(g.icon_color);
                                                                                                            charSequence28 = charSequence12;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                charSequence12 = hh7Var14.v;
                                                                                                charSequence28 = charSequence12;
                                                                                                if (hh7Var14.j2[0] instanceof fx4) {
                                                                                                }
                                                                                            } else {
                                                                                                TLRPC.MessageMedia messageMedia = hh7Var14.k.media;
                                                                                                if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                                                                                    charSequence28 = oo6.L0(2131753900);
                                                                                                } else {
                                                                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                                                                        TLRPC.Document document = messageMedia.document;
                                                                                                        if (((document instanceof TLRPC.TL_documentEmpty) || document == null) && messageMedia.ttl_seconds != 0) {
                                                                                                            charSequence28 = messageMedia.voice ? oo6.L0(2131753882) : messageMedia.round ? oo6.L0(2131753893) : oo6.L0(2131753885);
                                                                                                        }
                                                                                                    }
                                                                                                    String str33 = "🎧 ";
                                                                                                    if (getCaptionMessage() == null || (this.i1.k.media instanceof TLRPC.TL_messageMediaPoll)) {
                                                                                                        hh7 hh7Var15 = this.i1;
                                                                                                        TLRPC.Message message4 = hh7Var15.k;
                                                                                                        TLRPC.MessageMedia messageMedia2 = message4.media;
                                                                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPaidMedia) {
                                                                                                            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia2).extended_media.size();
                                                                                                            if (this.V1) {
                                                                                                                i5 = 1;
                                                                                                                c3 = 0;
                                                                                                                G = size > 1 ? oo6.G(size, "Media", new Object[0]) : oo6.L0(2131753886);
                                                                                                            } else {
                                                                                                                c3 = 0;
                                                                                                                i5 = 1;
                                                                                                                G = size > 1 ? oo6.G(size, "Photos", new Object[0]) : oo6.L0(2131753901);
                                                                                                            }
                                                                                                            Object[] objArr = new Object[i5];
                                                                                                            objArr[c3] = G;
                                                                                                            SpannableStringBuilder b1 = xhb.b1(oo6.Z(2131753902, objArr));
                                                                                                            this.d0 = fqd.E0[this.H0 ? 1 : 0];
                                                                                                            charSequence28 = b1;
                                                                                                        } else if (this.U1 > 1) {
                                                                                                            boolean z27 = this.V1;
                                                                                                            ArrayList arrayList3 = this.j1;
                                                                                                            String G2 = z27 ? oo6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]) : oo6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
                                                                                                            this.d0 = fqd.E0[this.H0 ? 1 : 0];
                                                                                                            charSequence28 = G2;
                                                                                                        } else {
                                                                                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                                                                                                                TLRPC.MessageFwdHeader messageFwdHeader = message4.fwd_from;
                                                                                                                if (messageFwdHeader != null) {
                                                                                                                    TLRPC.Peer peer = messageFwdHeader.from_id;
                                                                                                                    if (peer instanceof TLRPC.TL_peerChannel) {
                                                                                                                        V = xg2.U(this.I0, peer.channel_id);
                                                                                                                        charSequence11 = oo6.L0(!V ? 2131753437 : 2131753431);
                                                                                                                    }
                                                                                                                }
                                                                                                                V = xg2.V(this.k2);
                                                                                                                charSequence11 = oo6.L0(!V ? 2131753437 : 2131753431);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                                                                                                charSequence11 = oo6.L0(2131753347);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                                                                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                                                                                                                if (tL_textWithEntities2 == null || tL_textWithEntities2.entities == null) {
                                                                                                                    charSequence11 = bm3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities2.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaPoll.poll.question;
                                                                                                                    c57.h(tL_textWithEntities3.entities, tL_textWithEntities3.text, spannableString2);
                                                                                                                    c57.a(tL_messageMediaPoll.poll.question.entities, spannableString2, fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                                                                                                                    charSequence11 = bm3.a(R.drawable.dialog_media_poll_20, spannableString2, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                                                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                                                                                                                if (tL_textWithEntities4 == null || tL_textWithEntities4.entities == null) {
                                                                                                                    charSequence11 = bm3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities4.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_messageMediaToDo.todo.title;
                                                                                                                    c57.h(tL_textWithEntities5.entities, tL_textWithEntities5.text, spannableString3);
                                                                                                                    c57.a(tL_messageMediaToDo.todo.title.entities, spannableString3, fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                                                                                                                    charSequence11 = bm3.a(R.drawable.dialog_media_checklist_20, spannableString3, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                                                                                charSequence11 = bm3.a(R.drawable.dialog_media_game_20, messageMedia2.game.title, false);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice) {
                                                                                                                charSequence11 = messageMedia2.title;
                                                                                                            } else if (hh7Var15.D == 14) {
                                                                                                                charSequence11 = cz6.o("🎧 ", hh7Var15.A1(true), " - ", this.i1.C1(true));
                                                                                                            } else if (!(messageMedia2 instanceof TLRPC.TL_messageMediaStory) || !messageMedia2.via_mention) {
                                                                                                                if (!hh7Var15.A2() || TextUtils.isEmpty(this.i1.k.message)) {
                                                                                                                    SpannableString spannableString4 = new SpannableString(charSequence);
                                                                                                                    hh7 hh7Var16 = this.i1;
                                                                                                                    if (hh7Var16 != null) {
                                                                                                                        hh7Var16.i6();
                                                                                                                    }
                                                                                                                    hh7 hh7Var17 = this.i1;
                                                                                                                    Pattern pattern = c57.X1;
                                                                                                                    c57.i(hh7Var17.k.entities, hh7Var17.v, spannableString4, q28.m4);
                                                                                                                    hh7 hh7Var18 = this.i1;
                                                                                                                    if (hh7Var18 != null && (message = hh7Var18.k) != null) {
                                                                                                                        ArrayList<TLRPC.MessageEntity> arrayList4 = message.entities;
                                                                                                                        TextPaint textPaint4 = this.d0;
                                                                                                                        c57.a(arrayList4, spannableString4, textPaint4 == null ? null : textPaint4.getFontMetricsInt());
                                                                                                                    }
                                                                                                                    charSequence10 = spannableString4;
                                                                                                                    if (this.i1.b5()) {
                                                                                                                        charSequence10 = spannableString4;
                                                                                                                        if (TextUtils.isEmpty(this.i1.k.message)) {
                                                                                                                            charSequence10 = new SpannableStringBuilder(m0()).append((CharSequence) spannableString4);
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    CharSequence charSequence30 = this.i1.d2;
                                                                                                                    int measuredWidth = getMeasuredWidth() - an.M(this.L + 23);
                                                                                                                    hh7 hh7Var19 = this.i1;
                                                                                                                    charSequence10 = charSequence30;
                                                                                                                    if (hh7Var19.c2) {
                                                                                                                        charSequence10 = an.R(charSequence30, (String) hh7Var19.b2.get(0), measuredWidth, this.d0);
                                                                                                                    }
                                                                                                                }
                                                                                                                an.z1(charSequence10, this.i1.b2, this.N4);
                                                                                                                charSequence11 = charSequence10;
                                                                                                            } else if (hh7Var15.Z3()) {
                                                                                                                TLRPC.User b22 = wp7.w1(this.I0).b2(Long.valueOf(this.i1.D0()));
                                                                                                                if (b22 != null) {
                                                                                                                    str6 = nee.j(b22);
                                                                                                                    int indexOf3 = str6.indexOf(32);
                                                                                                                    c2 = 0;
                                                                                                                    if (indexOf3 >= 0) {
                                                                                                                        str6 = str6.substring(0, indexOf3);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    c2 = 0;
                                                                                                                    str6 = "";
                                                                                                                }
                                                                                                                Object[] objArr2 = new Object[1];
                                                                                                                objArr2[c2] = str6;
                                                                                                                charSequence11 = oo6.Z(2131743889, objArr2);
                                                                                                            } else {
                                                                                                                charSequence11 = oo6.L0(2131744066);
                                                                                                            }
                                                                                                            hh7 hh7Var20 = this.i1;
                                                                                                            if (hh7Var20.k.media == null || hh7Var20.R3()) {
                                                                                                                j6c j6cVar2 = this.i1.k.rich_message;
                                                                                                                charSequence28 = charSequence11;
                                                                                                                if (j6cVar2 != null) {
                                                                                                                    charSequence28 = charSequence11;
                                                                                                                    if (j6cVar2.blocks.size() == 1) {
                                                                                                                        charSequence28 = charSequence11;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            this.d0 = fqd.E0[this.H0 ? 1 : 0];
                                                                                                            charSequence28 = charSequence11;
                                                                                                        }
                                                                                                    } else {
                                                                                                        hh7 captionMessage = getCaptionMessage();
                                                                                                        CharSequence charSequence31 = captionMessage.z;
                                                                                                        if (charSequence31 == null) {
                                                                                                            charSequence31 = captionMessage.k.message;
                                                                                                        }
                                                                                                        if (captionMessage.b5()) {
                                                                                                            str33 = m0();
                                                                                                        } else if (!this.b0) {
                                                                                                            str33 = "";
                                                                                                        } else if (captionMessage.T4()) {
                                                                                                            str33 = "📹 ";
                                                                                                        } else if (captionMessage.b5()) {
                                                                                                            str33 = "🎤 ";
                                                                                                        } else if (!captionMessage.U3()) {
                                                                                                            str33 = captionMessage.c4() ? "🖼 " : "📎 ";
                                                                                                        }
                                                                                                        if (!captionMessage.A2() || TextUtils.isEmpty(captionMessage.k.message)) {
                                                                                                            SpannableString spannableString5 = new SpannableString(charSequence31);
                                                                                                            if (captionMessage.k != null) {
                                                                                                                captionMessage.i6();
                                                                                                                c57.i(captionMessage.k.entities, charSequence31, spannableString5, q28.m4);
                                                                                                                ArrayList<TLRPC.MessageEntity> arrayList5 = captionMessage.k.entities;
                                                                                                                TextPaint textPaint5 = this.d0;
                                                                                                                c57.a(arrayList5, spannableString5, textPaint5 == null ? null : textPaint5.getFontMetricsInt());
                                                                                                            }
                                                                                                            charSequence28 = new SpannableStringBuilder(str33).append((CharSequence) spannableString5);
                                                                                                        } else {
                                                                                                            CharSequence charSequence32 = captionMessage.d2;
                                                                                                            int measuredWidth2 = getMeasuredWidth() - an.M(this.L + 47);
                                                                                                            if (this.c0) {
                                                                                                                measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(": "));
                                                                                                            }
                                                                                                            if (measuredWidth2 > 0 && captionMessage.c2) {
                                                                                                                charSequence32 = an.R(charSequence32, (String) captionMessage.b2.get(0), measuredWidth2, this.d0);
                                                                                                            }
                                                                                                            charSequence28 = new SpannableStringBuilder(str33).append(charSequence32);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (this.i1.q4()) {
                                                                                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence28);
                                                                                            str2 = str5;
                                                                                            spannableStringBuilder4.insert(0, (CharSequence) str2);
                                                                                            spannableStringBuilder4.setSpan(new gr2(getContext().getDrawable(R.drawable.msg_mini_replystory).mutate()), 0, 1, 0);
                                                                                            charSequence8 = spannableStringBuilder4;
                                                                                        } else {
                                                                                            str2 = str5;
                                                                                            charSequence8 = charSequence28;
                                                                                        }
                                                                                        CharSequence charSequence33 = charSequence8;
                                                                                        if (this.U1 > 0) {
                                                                                            if (!this.i1.A2() || TextUtils.isEmpty(this.i1.k.message)) {
                                                                                                int length3 = charSequence8.length();
                                                                                                CharSequence charSequence34 = charSequence8;
                                                                                                if (length3 > 150) {
                                                                                                    charSequence34 = charSequence8.subSequence(0, q28.f2);
                                                                                                }
                                                                                                O2 = an.O2(charSequence34);
                                                                                            } else {
                                                                                                O2 = this.i1.d2;
                                                                                                int measuredWidth3 = getMeasuredWidth() - an.M((((this.P4 + 2) * this.U1) + (this.L + 23)) + 3);
                                                                                                hh7 hh7Var21 = this.i1;
                                                                                                if (hh7Var21.c2) {
                                                                                                    O2 = an.R(O2, (String) hh7Var21.b2.get(0), measuredWidth3, this.d0);
                                                                                                }
                                                                                            }
                                                                                            CharSequence spannableStringBuilder5 = !(O2 instanceof SpannableStringBuilder) ? new SpannableStringBuilder(O2) : O2;
                                                                                            SpannableStringBuilder spannableStringBuilder6 = (SpannableStringBuilder) spannableStringBuilder5;
                                                                                            spannableStringBuilder6.insert(0, (CharSequence) " ");
                                                                                            spannableStringBuilder6.setSpan(new sl3(an.M(((this.P4 + 2) * this.U1) + 3)), 0, 1, 33);
                                                                                            o24.l(spannableStringBuilder6, fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                            CharSequence charSequence35 = spannableStringBuilder5;
                                                                                            if (this.i1.A2()) {
                                                                                                CharSequence z110 = an.z1(spannableStringBuilder6, this.i1.b2, this.N4);
                                                                                                charSequence35 = spannableStringBuilder5;
                                                                                                if (z110 != null) {
                                                                                                    charSequence35 = z110;
                                                                                                }
                                                                                            }
                                                                                            z3 = false;
                                                                                            charSequence33 = charSequence35;
                                                                                        }
                                                                                        charSequence9 = charSequence33;
                                                                                        if (this.i1.v3()) {
                                                                                            charSequence9 = charSequence33;
                                                                                            if (this.i1.B5()) {
                                                                                                this.A0 = true;
                                                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(charSequence33);
                                                                                                spannableStringBuilder7.insert(0, (CharSequence) str2);
                                                                                                gr2 gr2Var = new gr2(getContext().getDrawable(R.drawable.mini_forwarded).mutate());
                                                                                                gr2Var.x = 0.9f;
                                                                                                spannableStringBuilder7.setSpan(gr2Var, 0, 1, 0);
                                                                                                charSequence9 = spannableStringBuilder7;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str2 = str5;
                                                                                }
                                                                                if (V3 == null) {
                                                                                    V3 = getMessageNameString();
                                                                                }
                                                                                String V4 = an.V(V3);
                                                                                TLRPC.Chat chat9 = this.k2;
                                                                                if (chat9 != null && chat9.forum && !this.S && !this.R) {
                                                                                    CharSequence j8 = wp7.w1(this.I0).m4.j(this.k2, this.i1, this.d0);
                                                                                    if (!TextUtils.isEmpty(j8)) {
                                                                                        SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("-");
                                                                                        gr2 gr2Var2 = new gr2(a.b.getDrawable(R.drawable.msg_mini_forumarrow).mutate());
                                                                                        gr2Var2.a((this.v2 || pwa.l1) ? -1 : fqd.e9);
                                                                                        spannableStringBuilder8.setSpan(gr2Var2, 0, 1, 0);
                                                                                        ?? spannableStringBuilder9 = new SpannableStringBuilder();
                                                                                        spannableStringBuilder9.append(V4).append((CharSequence) spannableStringBuilder8).append(j8);
                                                                                        str7 = spannableStringBuilder9;
                                                                                        SpannableStringBuilder M10 = M(i, str7, I1, false);
                                                                                        if (!this.R || ((this.v2 || pwa.l1) && (this.M0 == 0 || M10.length() <= 0))) {
                                                                                            i6 = 0;
                                                                                        } else {
                                                                                            try {
                                                                                                yw4 yw4Var = new yw4(fqd.e9, this.N4);
                                                                                                i6 = str7.length() + 1;
                                                                                                try {
                                                                                                    M10.setSpan(yw4Var, 0, i6, 33);
                                                                                                } catch (Exception e) {
                                                                                                    e = e;
                                                                                                    lk4.f(e);
                                                                                                    l = o24.l(M10, fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                    if (this.i1.A2()) {
                                                                                                    }
                                                                                                    if (this.U1 > 0) {
                                                                                                    }
                                                                                                    charSequence13 = l;
                                                                                                    str8 = str7;
                                                                                                    z3 = false;
                                                                                                    charSequence15 = charSequence13;
                                                                                                    str10 = str8;
                                                                                                    if (this.N0 == 0) {
                                                                                                    }
                                                                                                    z19 = z3;
                                                                                                    i4 = i3;
                                                                                                    L0 = str12;
                                                                                                    str27 = null;
                                                                                                    charSequence7 = charSequence15;
                                                                                                    charSequence5 = charSequence2;
                                                                                                    charSequence6 = charSequence7;
                                                                                                    z5 = z21;
                                                                                                    if (!this.A0) {
                                                                                                    }
                                                                                                    if (TextUtils.isEmpty(this.L0)) {
                                                                                                    }
                                                                                                    str13 = "";
                                                                                                    hh7Var4 = this.i1;
                                                                                                    if (hh7Var4 != null) {
                                                                                                    }
                                                                                                    this.U2 = false;
                                                                                                    this.V2 = false;
                                                                                                    this.W2 = hh7Var4 == null && hh7Var4.z4() && this.K0 == aee.h(this.I0).e();
                                                                                                    z7 = false;
                                                                                                    this.K3 = false;
                                                                                                    this.f4 = false;
                                                                                                    this.g4 = false;
                                                                                                    this.h4 = false;
                                                                                                    this.x3 = false;
                                                                                                    str14 = str3;
                                                                                                    str15 = str14;
                                                                                                    this.T2 = z7;
                                                                                                    w1 = wp7.w1(this.I0);
                                                                                                    if (this.m1 == 0) {
                                                                                                    }
                                                                                                    str16 = str13;
                                                                                                    str17 = this.O0;
                                                                                                    if (str17 == null) {
                                                                                                    }
                                                                                                    str19 = str27;
                                                                                                    i7 = i4;
                                                                                                    charSequence18 = str17;
                                                                                                    str27 = str15;
                                                                                                    charSequence17 = charSequence5;
                                                                                                    str20 = str14;
                                                                                                    charSequence21 = charSequence6;
                                                                                                    charSequence20 = L0;
                                                                                                    charSequence19 = charSequence21;
                                                                                                    if (z5) {
                                                                                                    }
                                                                                                    if (G()) {
                                                                                                    }
                                                                                                    if (oo6.a0) {
                                                                                                    }
                                                                                                    if (this.K2) {
                                                                                                    }
                                                                                                    if (this.W2) {
                                                                                                    }
                                                                                                    if (this.c1) {
                                                                                                    }
                                                                                                    if (!this.p4) {
                                                                                                    }
                                                                                                    if (z12) {
                                                                                                    }
                                                                                                    if (this.o4) {
                                                                                                    }
                                                                                                    M7 = this.C2 - an.M(12.0f);
                                                                                                    if (M7 < 0) {
                                                                                                    }
                                                                                                    if (charSequence18 instanceof String) {
                                                                                                    }
                                                                                                    if (this.H2) {
                                                                                                    }
                                                                                                    float f9 = M7;
                                                                                                    this.U = fqd.y0[this.H0 ? 1 : 0].measureText(charSequence18.toString()) > f9;
                                                                                                    if (!this.T) {
                                                                                                    }
                                                                                                    CharSequence l3 = o24.l(charSequence18, fqd.y0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                    hh7 hh7Var22 = this.i1;
                                                                                                    if (hh7Var22 == null) {
                                                                                                    }
                                                                                                    if (this.T) {
                                                                                                    }
                                                                                                    this.F2 = (this.H2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -an.M(f3);
                                                                                                    this.G2 = this.D2.isRtlCharAt(0);
                                                                                                    this.t3 = ao.update(0, (View) this, this.t3, this.D2);
                                                                                                    if (this.v2) {
                                                                                                    }
                                                                                                    f4 = 39.0f;
                                                                                                    f5 = 8.0f;
                                                                                                    f6 = 13.0f;
                                                                                                    M = an.M(11.0f);
                                                                                                    this.u3 = an.M(32.0f);
                                                                                                    this.Q2 = an.M(13.0f);
                                                                                                    this.y3 = an.M(42.33f);
                                                                                                    this.G3 = an.M(43.0f);
                                                                                                    this.Q3 = an.M(42.33f);
                                                                                                    this.a3 = an.M(13.0f);
                                                                                                    int measuredWidth4 = getMeasuredWidth() - an.M(this.L + 21);
                                                                                                    if (oo6.a0) {
                                                                                                    }
                                                                                                    this.x0.F.set(M2, M, an.M(56.0f) + M2, an.M(56.0f) + M);
                                                                                                    i11 = 0;
                                                                                                    while (true) {
                                                                                                        imageReceiverArr = this.Y1;
                                                                                                        if (i11 < imageReceiverArr.length) {
                                                                                                        }
                                                                                                        imageReceiverArr[i11].h0(((this.P4 + 2) * i11) + M3, ((an.M(31.0f) + M) + (this.T ? an.M(20.0f) : 0)) - ((this.v2 || pwa.l1 || (e4fVar = this.w0) == null || e4fVar.B()) ? 0 : an.M(9.0f)), an.M(18.0f), an.M(18.0f));
                                                                                                        i11++;
                                                                                                    }
                                                                                                    i12 = measuredWidth4;
                                                                                                    i13 = M;
                                                                                                    if (oo6.a0) {
                                                                                                    }
                                                                                                    if (this.T) {
                                                                                                    }
                                                                                                    if (!this.v2) {
                                                                                                    }
                                                                                                    this.Q2 -= an.M(6.0f);
                                                                                                    this.a3 -= an.M(6.0f);
                                                                                                    if (getIsPinned()) {
                                                                                                    }
                                                                                                    if (this.x3) {
                                                                                                    }
                                                                                                    if (this.x3) {
                                                                                                    }
                                                                                                    this.L3 = z13;
                                                                                                    if (z13) {
                                                                                                    }
                                                                                                    if (z19) {
                                                                                                    }
                                                                                                    max = Math.max(an.M(12.0f), i12);
                                                                                                    this.k3 = an.M((!this.v2 || pwa.l1) ? 58.0f : 62.0f);
                                                                                                    if (!this.v2) {
                                                                                                    }
                                                                                                    this.k3 -= an.M(!U() ? 10.0f : 12.0f);
                                                                                                    U = U();
                                                                                                    boolean z28 = this.v2;
                                                                                                    if (!U) {
                                                                                                    }
                                                                                                    if (this.T) {
                                                                                                    }
                                                                                                    this.r3 = ao.update(0, (View) this, this.r3, this.w3);
                                                                                                    if (TextUtils.isEmpty(str19)) {
                                                                                                    }
                                                                                                    this.s3 = ao.update(0, (View) this, this.s3, this.l3);
                                                                                                    if (!TextUtils.isEmpty(charSequence17)) {
                                                                                                    }
                                                                                                    if (charSequence19 instanceof Spannable) {
                                                                                                    }
                                                                                                    if (this.v2) {
                                                                                                    }
                                                                                                    this.d0 = fqd.C0[this.H0 ? 1 : 0];
                                                                                                    charSequence23 = charSequence20;
                                                                                                    charSequence24 = null;
                                                                                                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                                                                                    if (this.v2) {
                                                                                                    }
                                                                                                    if (this.U1 > 0) {
                                                                                                    }
                                                                                                    int i23 = max;
                                                                                                    TextPaint textPaint6 = this.d0;
                                                                                                    float M11 = an.M(1.0f);
                                                                                                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                                                                                    this.i3 = yib.b(charSequence23, textPaint6, i23, M11, i23, charSequence24 == null ? 1 : 2);
                                                                                                    max = i23;
                                                                                                    this.m3.addAll(this.n3);
                                                                                                    this.n3.clear();
                                                                                                    b2 = 3;
                                                                                                    s7b.b(this, this.i3, -2, -2, this.m3, this.n3);
                                                                                                    this.q3 = ao.update(0, (View) this, this.q3, this.i3);
                                                                                                    z14 = oo6.a0;
                                                                                                    StaticLayout staticLayout4 = this.D2;
                                                                                                    if (z14) {
                                                                                                    }
                                                                                                    staticLayout2 = this.j3;
                                                                                                    if (staticLayout2 != null) {
                                                                                                    }
                                                                                                    l0();
                                                                                                }
                                                                                            } catch (Exception e2) {
                                                                                                e = e2;
                                                                                                i6 = 0;
                                                                                            }
                                                                                        }
                                                                                        l = o24.l(M10, fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                        if (this.i1.A2() && (z1 = an.z1(l, this.i1.b2, this.N4)) != null) {
                                                                                            l = z1;
                                                                                        }
                                                                                        if (this.U1 > 0) {
                                                                                            if (!(l instanceof SpannableStringBuilder)) {
                                                                                                l = new SpannableStringBuilder(l);
                                                                                            }
                                                                                            SpannableStringBuilder spannableStringBuilder10 = (SpannableStringBuilder) l;
                                                                                            if (i6 >= spannableStringBuilder10.length()) {
                                                                                                spannableStringBuilder10.append((CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new sl3(an.M(((this.P4 + 2) * this.U1) + 3)), spannableStringBuilder10.length() - 1, spannableStringBuilder10.length(), 33);
                                                                                            } else {
                                                                                                spannableStringBuilder10.insert(i6, (CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new sl3(an.M(((this.P4 + 2) * this.U1) + 3)), i6, i6 + 1, 33);
                                                                                            }
                                                                                        }
                                                                                        charSequence13 = l;
                                                                                        str8 = str7;
                                                                                        z3 = false;
                                                                                        charSequence15 = charSequence13;
                                                                                        str10 = str8;
                                                                                        if (this.N0 == 0) {
                                                                                            str12 = I();
                                                                                        } else if (this.M0 != 0) {
                                                                                            str12 = H();
                                                                                        } else {
                                                                                            z19 = z3;
                                                                                            i4 = i3;
                                                                                            L0 = str10;
                                                                                            str27 = null;
                                                                                            charSequence7 = charSequence15;
                                                                                            charSequence5 = charSequence2;
                                                                                            charSequence6 = charSequence7;
                                                                                            z5 = z21;
                                                                                        }
                                                                                        z19 = z3;
                                                                                        i4 = i3;
                                                                                        L0 = str12;
                                                                                        str27 = null;
                                                                                        charSequence7 = charSequence15;
                                                                                        charSequence5 = charSequence2;
                                                                                        charSequence6 = charSequence7;
                                                                                        z5 = z21;
                                                                                    }
                                                                                }
                                                                                str7 = V4;
                                                                                SpannableStringBuilder M102 = M(i, str7, I1, false);
                                                                                if (this.R) {
                                                                                }
                                                                                i6 = 0;
                                                                                l = o24.l(M102, fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                if (this.i1.A2()) {
                                                                                    l = z1;
                                                                                }
                                                                                if (this.U1 > 0) {
                                                                                }
                                                                                charSequence13 = l;
                                                                                str8 = str7;
                                                                                z3 = false;
                                                                                charSequence15 = charSequence13;
                                                                                str10 = str8;
                                                                                if (this.N0 == 0) {
                                                                                }
                                                                                z19 = z3;
                                                                                i4 = i3;
                                                                                L0 = str12;
                                                                                str27 = null;
                                                                                charSequence7 = charSequence15;
                                                                                charSequence5 = charSequence2;
                                                                                charSequence6 = charSequence7;
                                                                                z5 = z21;
                                                                            } else {
                                                                                hh7 hh7Var23 = this.i1;
                                                                                TLRPC.MessageAction messageAction = hh7Var23.k.action;
                                                                                if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                                                                                    boolean a4 = hh7Var23.a4();
                                                                                    boolean z29 = ((TLRPC.TL_messageActionPhoneCall) messageAction).video;
                                                                                    charSequence14 = a4 ? bm3.a(z29 ? R.drawable.dialog_media_outgoing_video_call_20 : R.drawable.dialog_media_outgoing_call_20, charSequence, false) : bm3.a(z29 ? R.drawable.dialog_media_incoming_video_call_20 : R.drawable.dialog_media_incoming_call_20, charSequence, false);
                                                                                } else if (xg2.V(this.k2) && (this.i1.k.action instanceof TLRPC.TL_messageActionChannelMigrateFrom)) {
                                                                                    charSequence14 = "";
                                                                                    z20 = false;
                                                                                } else {
                                                                                    CharSequence charSequence36 = this.i1.w;
                                                                                    charSequence14 = charSequence36;
                                                                                    if (charSequence36 == null) {
                                                                                        charSequence14 = charSequence;
                                                                                    }
                                                                                }
                                                                                this.d0 = fqd.E0[this.H0 ? 1 : 0];
                                                                                charSequence9 = charSequence14;
                                                                                if (this.i1.D == 21) {
                                                                                    j0();
                                                                                    charSequence9 = s(charSequence14);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            H = H();
                                                                        }
                                                                        charSequence13 = H;
                                                                        str8 = null;
                                                                        z3 = false;
                                                                        charSequence15 = charSequence13;
                                                                        str10 = str8;
                                                                        if (this.N0 == 0) {
                                                                        }
                                                                        z19 = z3;
                                                                        i4 = i3;
                                                                        L0 = str12;
                                                                        str27 = null;
                                                                        charSequence7 = charSequence15;
                                                                        charSequence5 = charSequence2;
                                                                        charSequence6 = charSequence7;
                                                                        z5 = z21;
                                                                    }
                                                                    str10 = null;
                                                                    z20 = false;
                                                                    z21 = false;
                                                                    charSequence15 = str9;
                                                                    if (this.N0 == 0) {
                                                                    }
                                                                    z19 = z3;
                                                                    i4 = i3;
                                                                    L0 = str12;
                                                                    str27 = null;
                                                                    charSequence7 = charSequence15;
                                                                    charSequence5 = charSequence2;
                                                                    charSequence6 = charSequence7;
                                                                    z5 = z21;
                                                                }
                                                                str10 = null;
                                                                charSequence15 = charSequence9;
                                                                if (this.N0 == 0) {
                                                                }
                                                                z19 = z3;
                                                                i4 = i3;
                                                                L0 = str12;
                                                                str27 = null;
                                                                charSequence7 = charSequence15;
                                                                charSequence5 = charSequence2;
                                                                charSequence6 = charSequence7;
                                                                z5 = z21;
                                                            }
                                                            str4 = "";
                                                            z6 = false;
                                                            if (z6) {
                                                            }
                                                            str10 = null;
                                                            charSequence15 = charSequence9;
                                                            if (this.N0 == 0) {
                                                            }
                                                            z19 = z3;
                                                            i4 = i3;
                                                            L0 = str12;
                                                            str27 = null;
                                                            charSequence7 = charSequence15;
                                                            charSequence5 = charSequence2;
                                                            charSequence6 = charSequence7;
                                                            z5 = z21;
                                                        }
                                                    }
                                                }
                                                chat2 = O0;
                                                str4 = "";
                                                z6 = false;
                                                if (z6) {
                                                }
                                                str10 = null;
                                                charSequence15 = charSequence9;
                                                if (this.N0 == 0) {
                                                }
                                                z19 = z3;
                                                i4 = i3;
                                                L0 = str12;
                                                str27 = null;
                                                charSequence7 = charSequence15;
                                                charSequence5 = charSequence2;
                                                charSequence6 = charSequence7;
                                                z5 = z21;
                                            } else if (this.N0 != 0) {
                                                charSequence16 = I();
                                            } else if (this.M0 != 0) {
                                                charSequence16 = H();
                                            } else {
                                                TLRPC.EncryptedChat encryptedChat2 = this.l2;
                                                if (encryptedChat2 != null) {
                                                    this.d0 = fqd.E0[this.H0 ? 1 : 0];
                                                    if (encryptedChat2 instanceof TLRPC.TL_encryptedChatRequested) {
                                                        charSequence16 = oo6.L0(2131751052);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatWaiting) {
                                                        charSequence16 = oo6.Z(2131753711, nee.j(this.j2));
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatDiscarded) {
                                                        charSequence16 = oo6.L0(2131751051);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                                        charSequence16 = encryptedChat2.admin_id == aee.h(this.I0).e() ? oo6.Z(2131751063, nee.j(this.j2)) : oo6.L0(2131751064);
                                                    }
                                                } else if (this.m1 == 3 && nee.D(this.j2)) {
                                                    yp3 yp3Var2 = this.H4;
                                                    z19 = z3;
                                                    i4 = i3;
                                                    z20 = false;
                                                    L0 = null;
                                                    str3 = null;
                                                    charSequence5 = charSequence2;
                                                    charSequence6 = oo6.L0((yp3Var2 == null || !yp3Var2.S0) ? 2131745458 : 2131745457);
                                                    z5 = false;
                                                }
                                                z19 = z3;
                                                i4 = i3;
                                                L0 = null;
                                                str3 = null;
                                                z5 = z21;
                                                charSequence5 = charSequence2;
                                                charSequence6 = "";
                                            }
                                        }
                                        z19 = z3;
                                        i4 = i3;
                                        L0 = null;
                                        str3 = null;
                                        charSequence7 = charSequence16;
                                        charSequence5 = charSequence2;
                                        charSequence6 = charSequence7;
                                        z5 = z21;
                                    }
                                } else {
                                    this.p2 = null;
                                    this.o2 = false;
                                    charSequence6 = this.L0;
                                    this.d0 = fqd.C0[this.H0 ? 1 : 0];
                                    L0 = null;
                                    str3 = null;
                                    z5 = z21;
                                    charSequence5 = "";
                                    i4 = -1;
                                }
                                if (!this.A0 && !T() && !U() && !R() && this.p2 == null && (hh7Var5 = this.i1) != null && (message3 = hh7Var5.k) != null && (message3.action instanceof TLRPC.TL_messageActionStarGift)) {
                                    this.B0 = true;
                                    SpannableStringBuilder spannableStringBuilder11 = new SpannableStringBuilder(charSequence6);
                                    spannableStringBuilder11.insert(0, (CharSequence) str2);
                                    gr2 gr2Var3 = new gr2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    gr2Var3.L = 1.25f;
                                    gr2Var3.M = 1.25f;
                                    gr2Var3.K = 0.9f;
                                    gr2Var3.x = 0.9f;
                                    spannableStringBuilder11.setSpan(gr2Var3, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.i1.k.action).message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        this.d0 = fqd.C0[this.H0 ? 1 : 0];
                                    }
                                    charSequence6 = spannableStringBuilder11;
                                }
                                if (TextUtils.isEmpty(this.L0)) {
                                    if (this.p2 != null) {
                                        str13 = oo6.e1(r6.date);
                                    } else {
                                        int i24 = this.U0;
                                        if (i24 != 0) {
                                            str13 = oo6.e1(i24);
                                        } else {
                                            if (this.i1 != null) {
                                                str13 = oo6.e1(r6.k.date);
                                            }
                                        }
                                    }
                                    hh7Var4 = this.i1;
                                    if (hh7Var4 != null || this.u0) {
                                        this.U2 = false;
                                        this.V2 = false;
                                        this.W2 = hh7Var4 == null && hh7Var4.z4() && this.K0 == aee.h(this.I0).e();
                                        z7 = false;
                                        this.K3 = false;
                                        this.f4 = false;
                                        this.g4 = false;
                                        this.h4 = false;
                                        this.x3 = false;
                                        str14 = str3;
                                        str15 = str14;
                                    } else {
                                        if (this.M0 != 0) {
                                            int i25 = this.V0;
                                            int i26 = this.X0;
                                            int i27 = i25 + i26;
                                            if (i27 <= 0) {
                                                z10 = false;
                                                this.K3 = false;
                                                this.f4 = false;
                                                str25 = str3;
                                                str24 = str25;
                                            } else if (i25 > i26) {
                                                this.K3 = true;
                                                z10 = false;
                                                this.f4 = false;
                                                str24 = String.format(str, Integer.valueOf(i27));
                                                str25 = str3;
                                            } else {
                                                z10 = false;
                                                this.K3 = false;
                                                this.f4 = true;
                                                str25 = String.format(str, Integer.valueOf(i27));
                                                str24 = str3;
                                            }
                                            this.g4 = z10;
                                            this.h4 = z10;
                                        } else {
                                            String str34 = str;
                                            if (this.k1) {
                                                this.K3 = false;
                                                z20 = false;
                                                str22 = str3;
                                                z8 = true;
                                            } else {
                                                int i28 = this.V0;
                                                z8 = true;
                                                if (i28 != 0) {
                                                    this.K3 = true;
                                                    str22 = String.format(str34, Integer.valueOf(i28));
                                                } else if (this.W0) {
                                                    this.K3 = true;
                                                    str22 = "";
                                                } else {
                                                    this.K3 = false;
                                                    str22 = str3;
                                                }
                                            }
                                            if (this.X0 != 0) {
                                                this.f4 = z8;
                                                str23 = "@";
                                            } else {
                                                this.f4 = false;
                                                str23 = str3;
                                            }
                                            this.g4 = this.Y0 > 0;
                                            this.h4 = this.Z0 > 0;
                                            str24 = str22;
                                            str25 = str23;
                                        }
                                        if (this.i1.Z3() && this.p2 == null && z20) {
                                            hh7 hh7Var24 = this.i1;
                                            if (!(hh7Var24.k.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                                                if (hh7Var24.z4()) {
                                                    z9 = false;
                                                    this.U2 = false;
                                                    this.V2 = false;
                                                    this.W2 = true;
                                                    this.x3 = false;
                                                } else {
                                                    z9 = false;
                                                    if (this.i1.y4()) {
                                                        this.U2 = false;
                                                        this.V2 = false;
                                                        this.W2 = false;
                                                        this.x3 = true;
                                                        this.K3 = false;
                                                        this.f4 = false;
                                                    } else if (this.i1.B4()) {
                                                        TLRPC.TL_forumTopic tL_forumTopic = this.Q;
                                                        if (tL_forumTopic != null) {
                                                            this.U2 = tL_forumTopic.read_outbox_max_id >= this.i1.i1();
                                                        } else if (this.Q0) {
                                                            int i29 = this.L4;
                                                            this.U2 = (i29 > 0 && i29 >= this.i1.i1()) || !this.i1.R4() || (xg2.T(this.k2) && !this.k2.megagroup);
                                                        } else {
                                                            this.U2 = !this.i1.R4() || (xg2.T(this.k2) && !this.k2.megagroup);
                                                        }
                                                        this.V2 = true;
                                                        z9 = false;
                                                        this.W2 = false;
                                                        this.x3 = false;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                }
                                                str15 = str25;
                                                str14 = str24;
                                                z7 = z9;
                                            }
                                        }
                                        z9 = false;
                                        this.U2 = false;
                                        this.V2 = false;
                                        this.W2 = false;
                                        this.x3 = false;
                                        str15 = str25;
                                        str14 = str24;
                                        z7 = z9;
                                    }
                                    this.T2 = z7;
                                    w1 = wp7.w1(this.I0);
                                    if (this.m1 == 0 && w1.K2(this.K0, true)) {
                                        this.D3 = true;
                                        this.T2 = true;
                                        i8 = w1.y2;
                                        if (i8 != 0) {
                                            str13 = oo6.L0(2131743230);
                                        } else if (i8 == 1) {
                                            str13 = oo6.N0("PsaType_" + w1.A2);
                                            if (TextUtils.isEmpty(str13)) {
                                                str13 = oo6.L0(2131746157);
                                            }
                                            if (!TextUtils.isEmpty(w1.z2)) {
                                                charSequence6 = w1.z2;
                                                this.U1 = 0;
                                            }
                                        }
                                    }
                                    str16 = str13;
                                    str17 = this.O0;
                                    if (str17 == null) {
                                        if (this.M0 == 0) {
                                            TLRPC.Chat chat10 = this.k2;
                                            if (chat10 != null) {
                                                if (this.R) {
                                                    Drawable[] drawableArr = this.k0;
                                                    ?? r6 = drawableArr;
                                                    if (drawableArr == null) {
                                                        Drawable[] drawableArr2 = new Drawable[1];
                                                        this.k0 = drawableArr2;
                                                        r6 = drawableArr2;
                                                    }
                                                    r6[0] = str3;
                                                    j2 = wp7.w1(this.I0).m4.k(this.k2, this.i1, this.d0, this.k0);
                                                    if (j2 == null) {
                                                        str18 = L0;
                                                        V2 = "";
                                                        if (V2 != null && V2.length() == 0) {
                                                            V2 = oo6.L0(2131748970);
                                                        }
                                                        charSequence17 = charSequence5;
                                                        str19 = str27;
                                                        i7 = i4;
                                                        charSequence18 = V2;
                                                        charSequence19 = charSequence6;
                                                        str27 = str15;
                                                        charSequence20 = str18;
                                                        str20 = str14;
                                                    }
                                                } else if (this.S) {
                                                    Drawable[] drawableArr3 = this.k0;
                                                    ?? r62 = drawableArr3;
                                                    if (drawableArr3 == null) {
                                                        Drawable[] drawableArr4 = new Drawable[1];
                                                        this.k0 = drawableArr4;
                                                        r62 = drawableArr4;
                                                    }
                                                    r62[0] = str3;
                                                    boolean z30 = this.j0;
                                                    TLRPC.TL_forumTopic tL_forumTopic2 = this.Q;
                                                    j2 = z30 ? ix4.j(tL_forumTopic2, fqd.y0[this.H0 ? 1 : 0], r62) : an.V(tL_forumTopic2.title);
                                                } else {
                                                    if (!chat10.monoforum || chat10.linked_monoforum_id == 0) {
                                                        str18 = L0;
                                                        V2 = an.V(chat10.title);
                                                    } else {
                                                        TLRPC.Chat O02 = wp7.w1(this.I0).O0(Long.valueOf(this.k2.linked_monoforum_id));
                                                        if (O02 != null) {
                                                            ?? spannableStringBuilder12 = new SpannableStringBuilder(an.V(O02.title));
                                                            spannableStringBuilder12.append(" ");
                                                            int length4 = spannableStringBuilder12.length();
                                                            spannableStringBuilder12.append(oo6.L0(2131747981));
                                                            str18 = L0;
                                                            spannableStringBuilder12.setSpan(new xn4(oo6.L0(2131747981), fqd.s6, this.N4), length4, spannableStringBuilder12.length(), 33);
                                                            str21 = spannableStringBuilder12;
                                                        } else {
                                                            str18 = L0;
                                                            str21 = an.V(this.k2.title);
                                                        }
                                                        V2 = str21;
                                                    }
                                                    if (V2 != null) {
                                                        V2 = oo6.L0(2131748970);
                                                    }
                                                    charSequence17 = charSequence5;
                                                    str19 = str27;
                                                    i7 = i4;
                                                    charSequence18 = V2;
                                                    charSequence19 = charSequence6;
                                                    str27 = str15;
                                                    charSequence20 = str18;
                                                    str20 = str14;
                                                }
                                                str18 = L0;
                                                V2 = j2;
                                                if (V2 != null) {
                                                }
                                                charSequence17 = charSequence5;
                                                str19 = str27;
                                                i7 = i4;
                                                charSequence18 = V2;
                                                charSequence19 = charSequence6;
                                                str27 = str15;
                                                charSequence20 = str18;
                                                str20 = str14;
                                            } else {
                                                str18 = L0;
                                                TLRPC.User user6 = this.j2;
                                                if (user6 != null) {
                                                    if (nee.B(user6)) {
                                                        V2 = oo6.L0(2131745828);
                                                    } else if (nee.u(this.j2)) {
                                                        V2 = oo6.L0(2131754205);
                                                    } else if (!nee.D(this.j2) || this.t0) {
                                                        if (this.S) {
                                                            Drawable[] drawableArr5 = this.k0;
                                                            ?? r0 = drawableArr5;
                                                            if (drawableArr5 == null) {
                                                                Drawable[] drawableArr6 = new Drawable[1];
                                                                this.k0 = drawableArr6;
                                                                r0 = drawableArr6;
                                                            }
                                                            r0[0] = str3;
                                                            boolean z31 = this.j0;
                                                            TLRPC.TL_forumTopic tL_forumTopic3 = this.Q;
                                                            V2 = z31 ? ix4.j(tL_forumTopic3, fqd.y0[this.H0 ? 1 : 0], r0) : an.V(tL_forumTopic3.title);
                                                        } else {
                                                            V2 = an.V(nee.r(this.j2));
                                                        }
                                                    } else if (this.u0) {
                                                        V2 = oo6.L0(2131747937);
                                                    } else if (this.y2) {
                                                        V2 = oo6.L0(2131750383);
                                                    } else {
                                                        if (this.m1 == 3) {
                                                            this.D3 = true;
                                                        }
                                                        V2 = oo6.L0(2131745463);
                                                    }
                                                    if (V2 != null) {
                                                    }
                                                    charSequence17 = charSequence5;
                                                    str19 = str27;
                                                    i7 = i4;
                                                    charSequence18 = V2;
                                                    charSequence19 = charSequence6;
                                                    str27 = str15;
                                                    charSequence20 = str18;
                                                    str20 = str14;
                                                }
                                                V2 = "";
                                                if (V2 != null) {
                                                }
                                                charSequence17 = charSequence5;
                                                str19 = str27;
                                                i7 = i4;
                                                charSequence18 = V2;
                                                charSequence19 = charSequence6;
                                                str27 = str15;
                                                charSequence20 = str18;
                                                str20 = str14;
                                            }
                                            if (z5) {
                                                TextPaint timeTextPaint = getTimeTextPaint();
                                                int ceil = (int) Math.ceil(timeTextPaint.measureText(str16));
                                                this.R2 = new StaticLayout(str16, timeTextPaint, ceil, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                i9 = an.M(getIsPinned() ? 24.0f : 0.0f) + ceil;
                                                if (oo6.a0) {
                                                    this.P2 = an.M(15.0f);
                                                } else {
                                                    this.P2 = cz6.z(15.0f, getMeasuredWidth(), i9);
                                                }
                                            } else {
                                                this.R2 = str3;
                                                this.P2 = 0;
                                                i9 = 0;
                                            }
                                            if (G()) {
                                                boolean z32 = oo6.a0;
                                                int i30 = this.P2;
                                                if (z32) {
                                                    this.S2 = an.M(4.0f) + i30 + i9;
                                                } else {
                                                    this.S2 = (i30 - fqd.Y0.getIntrinsicWidth()) - an.M(4.0f);
                                                }
                                                i10 = fqd.Y0.getIntrinsicWidth() + an.M(4.0f);
                                                i9 += i10;
                                            } else {
                                                i10 = 0;
                                            }
                                            if (oo6.a0) {
                                                z11 = cz6.z(this.L + 13, getMeasuredWidth() - this.B2, i9);
                                                this.C2 = z11;
                                                this.B2 += i9;
                                            } else {
                                                z11 = cz6.z(22.0f, getMeasuredWidth() - this.B2, i9);
                                                this.C2 = z11;
                                            }
                                            if (this.K2) {
                                                this.C2 = z11 - (fqd.X0.getIntrinsicWidth() + an.M(oo6.a0 ? 8.0f : 4.0f));
                                            }
                                            if (this.W2) {
                                                int M12 = an.M(5.0f) + fqd.U0.getIntrinsicWidth();
                                                this.C2 -= M12;
                                                boolean z33 = oo6.a0;
                                                int i31 = this.P2;
                                                if (z33) {
                                                    this.Z2 = an.M(5.0f) + i31 + i9;
                                                    this.B2 += M12;
                                                } else {
                                                    this.Z2 = (i31 - i10) - M12;
                                                }
                                            } else if (this.V2) {
                                                int M13 = an.M(5.0f) + fqd.Q0.getIntrinsicWidth();
                                                int i32 = this.C2 - M13;
                                                this.C2 = i32;
                                                if (this.U2) {
                                                    this.C2 = dd9.f(8.0f, fqd.T0.getIntrinsicWidth(), i32);
                                                    boolean z34 = oo6.a0;
                                                    int i33 = this.P2;
                                                    if (z34) {
                                                        int M14 = an.M(5.0f) + i33 + i9;
                                                        this.X2 = M14;
                                                        this.b3 = an.M(5.5f) + M14;
                                                        this.B2 = wr1.h(8.0f, fqd.T0.getIntrinsicWidth() + M13, this.B2);
                                                    } else {
                                                        int i34 = (i33 - i10) - M13;
                                                        this.b3 = i34;
                                                        this.X2 = i34 - an.M(5.5f);
                                                    }
                                                } else {
                                                    boolean z35 = oo6.a0;
                                                    int i35 = this.P2;
                                                    if (z35) {
                                                        this.Y2 = an.M(5.0f) + i35 + i9;
                                                        this.B2 += M13;
                                                    } else {
                                                        this.Y2 = (i35 - i10) - M13;
                                                    }
                                                }
                                            }
                                            z12 = (!this.c1 || this.T0 || this.e1 || this.f1 > 0.0f) && !this.n4 && ((b = this.t4) == 0 || b == 3);
                                            if (!this.p4 && this.r4.c() != null) {
                                                int M15 = an.M(36.0f);
                                                if (z12) {
                                                    M15 += fqd.Z0.getIntrinsicWidth() + an.M(6.0f);
                                                }
                                                this.C2 -= M15;
                                                if (oo6.a0) {
                                                    this.B2 += M15;
                                                }
                                            } else if (z12) {
                                                int intrinsicWidth = fqd.Z0.getIntrinsicWidth() + an.M(6.0f);
                                                if (this.p4) {
                                                    intrinsicWidth += an.M(36.0f);
                                                } else if (this.t4 == 3) {
                                                    intrinsicWidth += fqd.f1.getIntrinsicWidth() + an.M(6.0f);
                                                }
                                                this.C2 -= intrinsicWidth;
                                                if (oo6.a0) {
                                                    this.B2 += intrinsicWidth;
                                                }
                                            } else if (this.n4) {
                                                int intrinsicWidth2 = fqd.c1.getIntrinsicWidth() + an.M(6.0f);
                                                this.C2 -= intrinsicWidth2;
                                                if (oo6.a0) {
                                                    this.B2 += intrinsicWidth2;
                                                }
                                            } else if (this.p4) {
                                                int M16 = an.M(36.0f);
                                                this.C2 -= M16;
                                                if (oo6.a0) {
                                                    this.B2 += M16;
                                                }
                                            } else if (this.t4 != 0) {
                                                int M17 = an.M(6.0f);
                                                byte b4 = this.t4;
                                                int intrinsicWidth3 = (b4 != 1 ? b4 != 3 ? fqd.e1 : fqd.f1 : fqd.d1).getIntrinsicWidth() + M17;
                                                this.C2 -= intrinsicWidth3;
                                                if (oo6.a0) {
                                                    this.B2 += intrinsicWidth3;
                                                }
                                            }
                                            if (this.o4) {
                                                this.C2 -= an.M(21.0f);
                                            }
                                            M7 = this.C2 - an.M(12.0f);
                                            if (M7 < 0) {
                                                M7 = 0;
                                            }
                                            if (charSequence18 instanceof String) {
                                                charSequence18 = ((String) charSequence18).replace(c, ' ');
                                            }
                                            if (this.H2) {
                                                f3 = 36.0f;
                                                try {
                                                    this.E2 = charSequence18.length() == TextUtils.ellipsize(charSequence18, fqd.y0[this.H0 ? 1 : 0], (float) M7, TextUtils.TruncateAt.END).length();
                                                    M7 += an.M(48.0f);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    lk4.f(e);
                                                    this.t3 = ao.update(0, (View) this, this.t3, this.D2);
                                                    if (this.v2) {
                                                    }
                                                    f4 = 39.0f;
                                                    f5 = 8.0f;
                                                    f6 = 13.0f;
                                                    M = an.M(11.0f);
                                                    this.u3 = an.M(32.0f);
                                                    this.Q2 = an.M(13.0f);
                                                    this.y3 = an.M(42.33f);
                                                    this.G3 = an.M(43.0f);
                                                    this.Q3 = an.M(42.33f);
                                                    this.a3 = an.M(13.0f);
                                                    int measuredWidth42 = getMeasuredWidth() - an.M(this.L + 21);
                                                    if (oo6.a0) {
                                                    }
                                                    this.x0.F.set(M2, M, an.M(56.0f) + M2, an.M(56.0f) + M);
                                                    i11 = 0;
                                                    while (true) {
                                                        imageReceiverArr = this.Y1;
                                                        if (i11 < imageReceiverArr.length) {
                                                        }
                                                        imageReceiverArr[i11].h0(((this.P4 + 2) * i11) + M3, ((an.M(31.0f) + M) + (this.T ? an.M(20.0f) : 0)) - ((this.v2 || pwa.l1 || (e4fVar = this.w0) == null || e4fVar.B()) ? 0 : an.M(9.0f)), an.M(18.0f), an.M(18.0f));
                                                        i11++;
                                                    }
                                                    i12 = measuredWidth42;
                                                    i13 = M;
                                                    if (oo6.a0) {
                                                    }
                                                    if (this.T) {
                                                    }
                                                    if (!this.v2) {
                                                    }
                                                    this.Q2 -= an.M(6.0f);
                                                    this.a3 -= an.M(6.0f);
                                                    if (getIsPinned()) {
                                                    }
                                                    if (this.x3) {
                                                    }
                                                    if (this.x3) {
                                                    }
                                                    this.L3 = z13;
                                                    if (z13) {
                                                    }
                                                    if (z19) {
                                                    }
                                                    max = Math.max(an.M(12.0f), i12);
                                                    this.k3 = an.M((!this.v2 || pwa.l1) ? 58.0f : 62.0f);
                                                    if (!this.v2) {
                                                    }
                                                    this.k3 -= an.M(!U() ? 10.0f : 12.0f);
                                                    U = U();
                                                    boolean z282 = this.v2;
                                                    if (!U) {
                                                    }
                                                    if (this.T) {
                                                    }
                                                    this.r3 = ao.update(0, (View) this, this.r3, this.w3);
                                                    if (TextUtils.isEmpty(str19)) {
                                                    }
                                                    this.s3 = ao.update(0, (View) this, this.s3, this.l3);
                                                    if (!TextUtils.isEmpty(charSequence17)) {
                                                    }
                                                    if (charSequence19 instanceof Spannable) {
                                                    }
                                                    if (this.v2) {
                                                    }
                                                    this.d0 = fqd.C0[this.H0 ? 1 : 0];
                                                    charSequence23 = charSequence20;
                                                    charSequence24 = null;
                                                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                                    if (this.v2) {
                                                    }
                                                    if (this.U1 > 0) {
                                                    }
                                                    int i232 = max;
                                                    TextPaint textPaint62 = this.d0;
                                                    float M112 = an.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                                    this.i3 = yib.b(charSequence23, textPaint62, i232, M112, i232, charSequence24 == null ? 1 : 2);
                                                    max = i232;
                                                    this.m3.addAll(this.n3);
                                                    this.n3.clear();
                                                    b2 = 3;
                                                    s7b.b(this, this.i3, -2, -2, this.m3, this.n3);
                                                    this.q3 = ao.update(0, (View) this, this.q3, this.i3);
                                                    z14 = oo6.a0;
                                                    StaticLayout staticLayout42 = this.D2;
                                                    if (z14) {
                                                    }
                                                    staticLayout2 = this.j3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    l0();
                                                }
                                            } else {
                                                f3 = 36.0f;
                                            }
                                            float f92 = M7;
                                            this.U = fqd.y0[this.H0 ? 1 : 0].measureText(charSequence18.toString()) > f92;
                                            if (!this.T) {
                                                charSequence18 = TextUtils.ellipsize(charSequence18, fqd.y0[this.H0 ? 1 : 0], f92, TextUtils.TruncateAt.END);
                                            }
                                            CharSequence l32 = o24.l(charSequence18, fqd.y0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                            hh7 hh7Var222 = this.i1;
                                            CharSequence charSequence37 = (hh7Var222 == null && hh7Var222.A2() && (z16 = an.z1(l32, this.i1.b2, this.N4)) != null) ? z16 : l32;
                                            if (this.T) {
                                                TextPaint textPaint7 = fqd.y0[this.H0 ? 1 : 0];
                                                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                                                staticLayout3 = yib.b(charSequence37, textPaint7, M7, 0.0f, M7, 2);
                                                this.D2 = staticLayout3;
                                            } else {
                                                staticLayout3 = new StaticLayout(charSequence37, fqd.y0[this.H0 ? 1 : 0], Math.max(M7, this.C2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.D2 = staticLayout3;
                                            }
                                            this.F2 = (this.H2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -an.M(f3);
                                            this.G2 = this.D2.isRtlCharAt(0);
                                            this.t3 = ao.update(0, (View) this, this.t3, this.D2);
                                            if (this.v2 && !pwa.l1) {
                                                int M18 = an.M(9.0f);
                                                this.u3 = an.M(31.0f);
                                                this.Q2 = an.M(f2);
                                                this.y3 = an.M(38.0f);
                                                this.G3 = an.M(39.0f);
                                                this.Q3 = an.M(this.S ? 35.0f : 38.0f);
                                                this.a3 = an.M(f);
                                                i12 = getMeasuredWidth() - an.M((this.L + 20) - (oo6.a0 ? 0 : 12));
                                                if (oo6.a0) {
                                                    int M19 = an.M(22.0f);
                                                    this.v3 = M19;
                                                    this.f3 = M19;
                                                    this.h3 = M19;
                                                    this.g3 = M19;
                                                    f4 = 39.0f;
                                                    M5 = getMeasuredWidth() - an.M(this.K + 52);
                                                    f8 = 9.0f;
                                                    M6 = M5 - an.M(((this.P4 + 2) * this.U1) + 9);
                                                } else {
                                                    f4 = 39.0f;
                                                    f8 = 9.0f;
                                                    int M20 = an.M(this.L + 4);
                                                    this.v3 = M20;
                                                    this.f3 = M20;
                                                    this.h3 = M20;
                                                    this.g3 = M20;
                                                    M5 = an.M(this.K);
                                                    M6 = an.M(67.0f) + M5;
                                                }
                                                f6 = 13.0f;
                                                f5 = 8.0f;
                                                i13 = M18;
                                                this.x0.F.set(M5, M18, an.M(52.0f) + M5, an.M(52.0f) + i13);
                                                int i36 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr3 = this.Y1;
                                                    if (i36 >= imageReceiverArr3.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr3[i36].h0(((this.P4 + 2) * i36) + M6, ((an.M(30.0f) + i13) + (this.T ? an.M(20.0f) : 0)) - ((this.v2 || pwa.l1 || (e4fVar3 = this.w0) == null || e4fVar3.B()) ? 0 : an.M(f8)), an.M(this.P4), an.M(this.P4));
                                                    i36++;
                                                }
                                            } else {
                                                f4 = 39.0f;
                                                f5 = 8.0f;
                                                f6 = 13.0f;
                                                M = an.M(11.0f);
                                                this.u3 = an.M(32.0f);
                                                this.Q2 = an.M(13.0f);
                                                this.y3 = an.M(42.33f);
                                                this.G3 = an.M(43.0f);
                                                this.Q3 = an.M(42.33f);
                                                this.a3 = an.M(13.0f);
                                                int measuredWidth422 = getMeasuredWidth() - an.M(this.L + 21);
                                                if (oo6.a0) {
                                                    int M21 = an.M(this.L + 6);
                                                    this.v3 = M21;
                                                    this.f3 = M21;
                                                    this.h3 = M21;
                                                    this.g3 = M21;
                                                    M2 = an.M(this.K);
                                                    M3 = an.M(69.0f) + M2;
                                                } else {
                                                    int M22 = an.M(f2);
                                                    this.v3 = M22;
                                                    this.f3 = M22;
                                                    this.h3 = M22;
                                                    this.g3 = M22;
                                                    M2 = getMeasuredWidth() - an.M(this.K + 56);
                                                    M3 = M2 - an.M(31.0f);
                                                }
                                                this.x0.F.set(M2, M, an.M(56.0f) + M2, an.M(56.0f) + M);
                                                i11 = 0;
                                                while (true) {
                                                    imageReceiverArr = this.Y1;
                                                    if (i11 < imageReceiverArr.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr[i11].h0(((this.P4 + 2) * i11) + M3, ((an.M(31.0f) + M) + (this.T ? an.M(20.0f) : 0)) - ((this.v2 || pwa.l1 || (e4fVar = this.w0) == null || e4fVar.B()) ? 0 : an.M(9.0f)), an.M(18.0f), an.M(18.0f));
                                                    i11++;
                                                }
                                                i12 = measuredWidth422;
                                                i13 = M;
                                            }
                                            if (oo6.a0) {
                                                this.c3 = this.f3;
                                                this.d3 = getMeasuredWidth() - an.M(64.0f);
                                            } else {
                                                this.d3 = getMeasuredWidth() - an.M(this.L);
                                                this.c3 = an.M(64.0f);
                                            }
                                            if (this.T) {
                                                this.u3 = an.M(20.0f) + this.u3;
                                            }
                                            if (((!this.v2 && !pwa.l1) || U()) && (e4fVar2 = this.w0) != null && !e4fVar2.B()) {
                                                this.Q2 -= an.M(6.0f);
                                                this.a3 -= an.M(6.0f);
                                            }
                                            if (getIsPinned()) {
                                                if (oo6.a0) {
                                                    this.H3 = an.M(14.0f);
                                                } else {
                                                    this.H3 = (getMeasuredWidth() - fqd.h1.getIntrinsicWidth()) - an.M(14.0f);
                                                }
                                            }
                                            if (this.x3) {
                                                int M23 = an.M(29.0f);
                                                i12 -= M23;
                                                if (oo6.a0) {
                                                    this.z3 = an.M(15.666f);
                                                    this.f3 += M23;
                                                    this.h3 += M23;
                                                    this.g3 += M23;
                                                    this.v3 += M23;
                                                } else {
                                                    this.z3 = getMeasuredWidth() - an.M(36.3333f);
                                                }
                                                f7 = 25.0f;
                                            } else if (str20 != null || str27 != null || this.g4 || this.h4) {
                                                f7 = 25.0f;
                                                if (str20 != null) {
                                                    this.S3 = Math.max(an.M(f5), (int) Math.ceil(fqd.J0.measureText(str20)));
                                                    this.b4 = new StaticLayout(str20, fqd.J0, this.S3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    int M24 = an.M(f) + this.S3;
                                                    i12 -= M24;
                                                    if (oo6.a0) {
                                                        this.R3 = an.M(15.666f);
                                                        this.f3 += M24;
                                                        this.h3 += M24;
                                                        this.g3 += M24;
                                                        this.v3 += M24;
                                                    } else {
                                                        this.R3 = g09.C(12.666f, this.S3, getMeasuredWidth() - an.M(15.666f));
                                                    }
                                                    this.K3 = true;
                                                } else {
                                                    this.S3 = 0;
                                                }
                                                if (str27 != null) {
                                                    if (this.M0 != 0) {
                                                        this.l4 = Math.max(an.M(f5), (int) Math.ceil(fqd.J0.measureText(str27)));
                                                        this.m4 = new StaticLayout(str27, fqd.J0, this.l4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    } else {
                                                        this.l4 = an.M(f5);
                                                    }
                                                    int M25 = an.M(f) + this.l4;
                                                    i12 -= M25;
                                                    if (oo6.a0) {
                                                        int M26 = an.M(15.666f);
                                                        int i37 = this.S3;
                                                        this.i4 = M26 + (i37 != 0 ? i37 + an.M(f) : 0);
                                                        this.f3 += M25;
                                                        this.h3 += M25;
                                                        this.g3 += M25;
                                                        this.v3 += M25;
                                                    } else {
                                                        int C = g09.C(12.666f, this.l4, getMeasuredWidth()) - an.M(15.666f);
                                                        int i38 = this.S3;
                                                        this.i4 = C - (i38 != 0 ? i38 + an.M(f) : 0);
                                                    }
                                                    this.f4 = true;
                                                } else {
                                                    this.l4 = 0;
                                                }
                                                if (this.g4) {
                                                    int M27 = an.M(25.0f);
                                                    i12 -= M27;
                                                    if (oo6.a0) {
                                                        int M28 = an.M(15.666f);
                                                        this.j4 = M28;
                                                        if (this.f4) {
                                                            int i39 = this.l4;
                                                            M28 += i39 != 0 ? i39 + an.M(f) : 0;
                                                            this.j4 = M28;
                                                        }
                                                        if (this.K3) {
                                                            int i40 = this.S3;
                                                            this.j4 = M28 + (i40 != 0 ? i40 + an.M(f) : 0);
                                                        }
                                                        this.f3 += M27;
                                                        this.h3 += M27;
                                                        this.g3 += M27;
                                                        this.v3 += M27;
                                                    } else {
                                                        int measuredWidth5 = getMeasuredWidth() - an.M(36.332f);
                                                        this.j4 = measuredWidth5;
                                                        if (this.f4) {
                                                            int i41 = this.l4;
                                                            measuredWidth5 -= i41 != 0 ? i41 + an.M(f) : 0;
                                                            this.j4 = measuredWidth5;
                                                        }
                                                        if (this.K3) {
                                                            int i42 = this.S3;
                                                            this.j4 = measuredWidth5 - (i42 != 0 ? i42 + an.M(f) : 0);
                                                        }
                                                    }
                                                }
                                                if (this.h4) {
                                                    int M29 = an.M(25.0f);
                                                    i12 -= M29;
                                                    if (oo6.a0) {
                                                        int M30 = an.M(15.666f);
                                                        this.k4 = M30;
                                                        if (this.g4) {
                                                            M30 += an.M(25.0f);
                                                            this.k4 = M30;
                                                        }
                                                        if (this.f4) {
                                                            int i43 = this.l4;
                                                            M30 += i43 != 0 ? i43 + an.M(f) : 0;
                                                            this.k4 = M30;
                                                        }
                                                        if (this.K3) {
                                                            int i44 = this.S3;
                                                            this.k4 = M30 + (i44 != 0 ? i44 + an.M(f) : 0);
                                                        }
                                                        this.f3 += M29;
                                                        this.h3 += M29;
                                                        this.g3 += M29;
                                                        this.v3 += M29;
                                                    } else {
                                                        int measuredWidth6 = getMeasuredWidth() - an.M(36.332f);
                                                        this.k4 = measuredWidth6;
                                                        if (this.g4) {
                                                            measuredWidth6 -= an.M(25.0f);
                                                            this.k4 = measuredWidth6;
                                                        }
                                                        if (this.f4) {
                                                            int i45 = this.l4;
                                                            measuredWidth6 -= i45 != 0 ? i45 + an.M(f) : 0;
                                                            this.k4 = measuredWidth6;
                                                        }
                                                        if (this.K3) {
                                                            int i46 = this.S3;
                                                            this.k4 = measuredWidth6 - (i46 != 0 ? i46 + an.M(f) : 0);
                                                        }
                                                    }
                                                }
                                            } else if (!this.M1 || T() || U() || R() || !nee.v(this.j2) || !this.j2.bot_has_main_app) {
                                                f7 = 25.0f;
                                                this.K3 = false;
                                                this.f4 = false;
                                            } else {
                                                setOpenBotButton(true);
                                                int M31 = (int) (an.M(26.0f) + this.L1.c);
                                                int M32 = an.M(f6);
                                                i12 -= M31;
                                                int M33 = (this.v2 || pwa.l1) ? an.M(40.0f) : this.S ? an.M(33.0f) : an.M(f3);
                                                boolean z36 = oo6.a0;
                                                RectF rectF = this.K1;
                                                if (z36) {
                                                    int M34 = an.M(f6);
                                                    f7 = 25.0f;
                                                    rectF.set(an.M(f6), M33, M34 + M31, an.M(28.0f) + M33);
                                                    int i47 = M31 + M32;
                                                    this.f3 += i47;
                                                    this.h3 += i47;
                                                    this.g3 += i47;
                                                    this.v3 += i47;
                                                } else {
                                                    rectF.set((getMeasuredWidth() - M31) - an.M(f6), M33, getMeasuredWidth() - an.M(f6), an.M(28.0f) + M33);
                                                    f7 = 25.0f;
                                                }
                                                this.K3 = false;
                                                this.f4 = false;
                                            }
                                            z13 = this.x3 && this.J0 == null && !T() && !U() && !R() && (this.V0 > 0 || this.W0) && (hh7Var8 = this.i1) != null && !hh7Var8.a4() && (this.i1.k.action instanceof TLRPC.TL_messageActionGramTransfer);
                                            this.L3 = z13;
                                            if (z13) {
                                                int M35 = (this.K3 && this.P3) ? this.S3 + an.M(f) : 0;
                                                if (this.f4 && this.P3) {
                                                    M35 = dd9.v(f, this.l4, M35);
                                                }
                                                if (this.g4) {
                                                    M35 += an.M(f7);
                                                }
                                                if (this.h4) {
                                                    M35 += an.M(f7);
                                                }
                                                if (this.H1) {
                                                    M35 = dd9.v(4.0f, (int) this.K1.width(), M35);
                                                }
                                                this.M3 = oo6.a0 ? an.M(15.666f) + M35 : cz6.z(43.666f, getMeasuredWidth(), M35);
                                                i12 -= an.M(32.0f);
                                                if (oo6.a0) {
                                                    this.f3 = an.M(32.0f) + this.f3;
                                                    this.h3 = an.M(32.0f) + this.h3;
                                                    this.g3 = an.M(32.0f) + this.g3;
                                                    this.v3 = an.M(32.0f) + this.v3;
                                                }
                                            }
                                            if (z19) {
                                                if (charSequence19 == null) {
                                                    charSequence19 = "";
                                                }
                                                int length5 = charSequence19.length();
                                                CharSequence charSequence38 = charSequence19;
                                                if (length5 > 150) {
                                                    charSequence38 = charSequence19.subSequence(0, q28.f2);
                                                }
                                                charSequence19 = o24.l(((this.v2 || pwa.l1) && !O() && charSequence20 == null) ? an.Y2(charSequence38) : an.O2(charSequence38), fqd.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                hh7 hh7Var25 = this.i1;
                                                if (hh7Var25 != null && (z15 = an.z1(charSequence19, hh7Var25.b2, this.N4)) != null) {
                                                    charSequence19 = z15;
                                                }
                                            }
                                            max = Math.max(an.M(12.0f), i12);
                                            this.k3 = an.M((!this.v2 || pwa.l1) ? 58.0f : 62.0f);
                                            if (((!this.v2 && !pwa.l1) || U()) && O()) {
                                                this.k3 -= an.M(!U() ? 10.0f : 12.0f);
                                            }
                                            U = U();
                                            boolean z2822 = this.v2;
                                            if (!U) {
                                                this.e3 = an.M((z2822 || pwa.l1) ? 34.0f : f4);
                                                int i48 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr4 = this.Y1;
                                                    if (i48 >= imageReceiverArr4.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr4[i48].P0 = this.k3;
                                                    i48++;
                                                }
                                            } else if ((z2822 || pwa.l1) && !O() && charSequence20 != null && (this.M0 == 0 || this.P0 == 1)) {
                                                try {
                                                    hh7Var7 = this.i1;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                }
                                                if (hh7Var7 != null && hh7Var7.A2()) {
                                                    CharSequence z111 = an.z1(charSequence20, this.i1.b2, this.N4);
                                                    if (z111 != null) {
                                                        charSequence22 = z111;
                                                        TextPaint textPaint8 = fqd.D0;
                                                        Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                                                        TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                                                        this.w3 = yib.b(charSequence22, textPaint8, max, 0.0f, max, 1);
                                                        charSequence20 = charSequence22;
                                                        this.e3 = an.M(51.0f);
                                                        M4 = (this.U || !this.S) ? 0 : an.M(20.0f);
                                                        i14 = 0;
                                                        while (true) {
                                                            imageReceiverArr2 = this.Y1;
                                                            if (i14 >= imageReceiverArr2.length) {
                                                                break;
                                                            }
                                                            imageReceiverArr2[i14].P0 = an.M(40.0f) + i13 + M4;
                                                            i14++;
                                                        }
                                                    }
                                                }
                                                charSequence22 = charSequence20;
                                                TextPaint textPaint82 = fqd.D0;
                                                Layout.Alignment alignment42 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt42 = TextUtils.TruncateAt.END;
                                                this.w3 = yib.b(charSequence22, textPaint82, max, 0.0f, max, 1);
                                                charSequence20 = charSequence22;
                                                this.e3 = an.M(51.0f);
                                                if (this.U) {
                                                }
                                                i14 = 0;
                                                while (true) {
                                                    imageReceiverArr2 = this.Y1;
                                                    if (i14 >= imageReceiverArr2.length) {
                                                    }
                                                    imageReceiverArr2[i14].P0 = an.M(40.0f) + i13 + M4;
                                                    i14++;
                                                }
                                            } else {
                                                this.w3 = null;
                                                if (this.v2 || pwa.l1) {
                                                    this.e3 = an.M(32.0f);
                                                    int M36 = (this.U && this.S) ? an.M(20.0f) : 0;
                                                    int i49 = 0;
                                                    while (true) {
                                                        ImageReceiver[] imageReceiverArr5 = this.Y1;
                                                        if (i49 >= imageReceiverArr5.length) {
                                                            break;
                                                        }
                                                        imageReceiverArr5[i49].P0 = an.M(21.0f) + i13 + M36;
                                                        i49++;
                                                    }
                                                } else {
                                                    this.e3 = an.M(f4);
                                                }
                                            }
                                            if (this.T) {
                                                this.e3 = an.M(20.0f) + this.e3;
                                            }
                                            this.r3 = ao.update(0, (View) this, this.r3, this.w3);
                                            if (TextUtils.isEmpty(str19)) {
                                                this.l3 = null;
                                            } else {
                                                this.l3 = new StaticLayout(TextUtils.ellipsize(o24.l(str19, this.d0.getFontMetricsInt(), false), this.d0, max - an.M(26.0f), TextUtils.TruncateAt.END), this.d0, max - an.M(20.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.o3.addAll(this.p3);
                                                this.p3.clear();
                                                s7b.c(this, this.l3, this.o3, this.p3);
                                            }
                                            this.s3 = ao.update(0, (View) this, this.s3, this.l3);
                                            if (!TextUtils.isEmpty(charSequence17)) {
                                                if ((this.v2 || pwa.l1) && !O()) {
                                                    TextPaint textPaint9 = fqd.E0[this.H0 ? 1 : 0];
                                                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                                                    float M37 = an.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                                                    this.j3 = yib.b(charSequence17, textPaint9, max, M37, max, 1);
                                                } else {
                                                    int i50 = max;
                                                    try {
                                                        this.j3 = new StaticLayout(TextUtils.ellipsize(charSequence17, this.d0, max - an.M(12.0f), TextUtils.TruncateAt.END), fqd.E0[this.H0 ? 1 : 0], i50, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        max = i50;
                                                        lk4.f(e);
                                                        if (charSequence19 instanceof Spannable) {
                                                        }
                                                        if (this.v2) {
                                                        }
                                                        this.d0 = fqd.C0[this.H0 ? 1 : 0];
                                                        charSequence23 = charSequence20;
                                                        charSequence24 = null;
                                                        Layout.Alignment alignment22 = Layout.Alignment.ALIGN_NORMAL;
                                                        if (this.v2) {
                                                        }
                                                        if (this.U1 > 0) {
                                                        }
                                                        int i2322 = max;
                                                        TextPaint textPaint622 = this.d0;
                                                        float M1122 = an.M(1.0f);
                                                        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                                                        this.i3 = yib.b(charSequence23, textPaint622, i2322, M1122, i2322, charSequence24 == null ? 1 : 2);
                                                        max = i2322;
                                                        this.m3.addAll(this.n3);
                                                        this.n3.clear();
                                                        b2 = 3;
                                                        s7b.b(this, this.i3, -2, -2, this.m3, this.n3);
                                                        this.q3 = ao.update(0, (View) this, this.q3, this.i3);
                                                        z14 = oo6.a0;
                                                        StaticLayout staticLayout422 = this.D2;
                                                        if (z14) {
                                                        }
                                                        staticLayout2 = this.j3;
                                                        if (staticLayout2 != null) {
                                                        }
                                                        l0();
                                                    }
                                                }
                                            }
                                            if (charSequence19 instanceof Spannable) {
                                                try {
                                                    Spannable spannable = (Spannable) charSequence19;
                                                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                                                        if ((obj instanceof ClickableSpan) || (obj instanceof qo2) || ((this.N0 == 0 && !T() && (obj instanceof wae)) || (obj instanceof mo2) || (obj instanceof gi9) || (obj instanceof fi9) || ((obj instanceof StyleSpan) && ((StyleSpan) obj).getStyle() == 1))) {
                                                            spannable.removeSpan(obj);
                                                        }
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    staticLayout = null;
                                                    b2 = 3;
                                                    this.i3 = staticLayout;
                                                    lk4.f(e);
                                                    this.q3 = ao.update(0, (View) this, this.q3, this.i3);
                                                    z14 = oo6.a0;
                                                    StaticLayout staticLayout4222 = this.D2;
                                                    if (z14) {
                                                    }
                                                    staticLayout2 = this.j3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    l0();
                                                }
                                            }
                                            if ((!this.v2 || pwa.l1) && !O() && this.M0 != 0 && this.P0 > 1) {
                                                this.d0 = fqd.C0[this.H0 ? 1 : 0];
                                                charSequence23 = charSequence20;
                                                charSequence24 = null;
                                            } else {
                                                if ((this.v2 || pwa.l1) && !O() && charSequence20 == null) {
                                                    charSequence25 = charSequence19;
                                                    if (xg2.p0(this.k2)) {
                                                        charSequence25 = charSequence19;
                                                    }
                                                    charSequence24 = charSequence20;
                                                    charSequence23 = charSequence25;
                                                }
                                                charSequence25 = (U() || !(charSequence19 instanceof Spanned) || ((sl3[]) ((Spanned) charSequence19).getSpans(0, charSequence19.length(), sl3.class)).length > 0) ? TextUtils.ellipsize(charSequence19, this.d0, max - an.M(12.0f), TextUtils.TruncateAt.END) : TextUtils.ellipsize(charSequence19, this.d0, max - an.M(((this.P4 + 2) * this.U1) + 15), TextUtils.TruncateAt.END);
                                                charSequence24 = charSequence20;
                                                charSequence23 = charSequence25;
                                            }
                                            Layout.Alignment alignment222 = Layout.Alignment.ALIGN_NORMAL;
                                            if ((!this.v2 || pwa.l1) && !O()) {
                                                if (this.U1 > 0 && charSequence24 != null) {
                                                    max += an.M(5.0f);
                                                }
                                                int i23222 = max;
                                                TextPaint textPaint6222 = this.d0;
                                                float M11222 = an.M(1.0f);
                                                TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
                                                this.i3 = yib.b(charSequence23, textPaint6222, i23222, M11222, i23222, charSequence24 == null ? 1 : 2);
                                                max = i23222;
                                            } else {
                                                if (this.U1 > 0) {
                                                    max += an.M(((this.P4 + 2) * r0) + 3);
                                                    if (oo6.a0 && !U()) {
                                                        this.f3 -= an.M(((this.P4 + 2) * this.U1) + 3);
                                                    }
                                                }
                                                int i51 = max;
                                                try {
                                                    this.i3 = new StaticLayout(charSequence23, this.d0, i51, alignment222, 1.0f, 0.0f, false);
                                                    max = i51;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    b2 = 3;
                                                    max = i51;
                                                    staticLayout = null;
                                                    this.i3 = staticLayout;
                                                    lk4.f(e);
                                                    this.q3 = ao.update(0, (View) this, this.q3, this.i3);
                                                    z14 = oo6.a0;
                                                    StaticLayout staticLayout42222 = this.D2;
                                                    if (z14) {
                                                    }
                                                    staticLayout2 = this.j3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    l0();
                                                }
                                            }
                                            this.m3.addAll(this.n3);
                                            this.n3.clear();
                                            b2 = 3;
                                            s7b.b(this, this.i3, -2, -2, this.m3, this.n3);
                                            this.q3 = ao.update(0, (View) this, this.q3, this.i3);
                                            z14 = oo6.a0;
                                            StaticLayout staticLayout422222 = this.D2;
                                            if (z14) {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineRight = this.D2.getLineRight(0);
                                                    if (this.H2) {
                                                        lineRight = Math.min(this.C2, lineRight);
                                                    }
                                                    if (lineRight == this.C2) {
                                                        double ceil2 = Math.ceil(this.D2.getLineWidth(0));
                                                        if (this.H2) {
                                                            ceil2 = Math.min(this.C2, ceil2);
                                                        }
                                                        double d2 = this.C2;
                                                        if (ceil2 < d2) {
                                                            this.B2 = (int) (this.B2 - (d2 - ceil2));
                                                        }
                                                    }
                                                    if (this.o4) {
                                                        this.B2 = an.M(21.0f) + this.B2;
                                                    }
                                                    int M38 = (int) (this.B2 + lineRight + an.M(6.0f));
                                                    this.L2 = M38;
                                                    if (this.p4) {
                                                        this.M2 = an.M(30.0f) + M38;
                                                    } else if (this.t4 == b2) {
                                                        this.M2 = an.M(6.0f) + fqd.f1.getIntrinsicWidth() + M38;
                                                    }
                                                }
                                                StaticLayout staticLayout5 = this.i3;
                                                float f10 = 2.1474836E9f;
                                                if (staticLayout5 != null && (lineCount3 = staticLayout5.getLineCount()) > 0) {
                                                    float f11 = 2.1474836E9f;
                                                    for (int i52 = 0; i52 < lineCount3; i52++) {
                                                        f11 = Math.min(f11, this.i3.getLineLeft(i52));
                                                    }
                                                    this.f3 = (int) (this.f3 - f11);
                                                }
                                                StaticLayout staticLayout6 = this.l3;
                                                if (staticLayout6 != null && (lineCount2 = staticLayout6.getLineCount()) > 0) {
                                                    float f12 = 2.1474836E9f;
                                                    for (int i53 = 0; i53 < lineCount2; i53++) {
                                                        f12 = Math.min(f12, this.l3.getLineLeft(i53));
                                                    }
                                                    this.g3 = (int) (this.g3 - f12);
                                                }
                                                StaticLayout staticLayout7 = this.j3;
                                                if (staticLayout7 != null && (lineCount = staticLayout7.getLineCount()) > 0) {
                                                    for (int i54 = 0; i54 < lineCount; i54++) {
                                                        f10 = Math.min(f10, this.j3.getLineLeft(i54));
                                                    }
                                                    this.h3 = (int) (this.h3 - f10);
                                                }
                                                StaticLayout staticLayout8 = this.w3;
                                                if (staticLayout8 != null && staticLayout8.getLineCount() > 0) {
                                                    this.v3 = (int) (this.v3 - this.w3.getLineLeft(0));
                                                }
                                            } else {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineLeft = this.D2.getLineLeft(0);
                                                    double ceil3 = Math.ceil(this.D2.getLineWidth(0));
                                                    int M39 = an.M(12.0f) + this.B2;
                                                    this.B2 = M39;
                                                    if (this.o4) {
                                                        this.B2 = an.M(21.0f) + M39;
                                                    }
                                                    if (this.H2) {
                                                        ceil3 = Math.min(this.C2, ceil3);
                                                    }
                                                    boolean z37 = this.c1;
                                                    if ((z37 || this.e1 || this.f1 > 0.0f) && this.t4 == b2) {
                                                        int M40 = (int) ((((this.C2 - ceil3) + this.B2) - an.M(6.0f)) - fqd.f1.getIntrinsicWidth());
                                                        this.L2 = M40;
                                                        this.M2 = (M40 - an.M(6.0f)) - fqd.Z0.getIntrinsicWidth();
                                                    } else if ((z37 || this.e1 || this.f1 > 0.0f) && !this.n4 && this.t4 == 0) {
                                                        boolean z38 = this.p4;
                                                        int i55 = this.B2;
                                                        int i56 = this.C2;
                                                        if (z38) {
                                                            int M41 = (int) ((((i56 - ceil3) - lineLeft) + i55) - an.M(24.0f));
                                                            this.L2 = M41;
                                                            this.M2 = (M41 - an.M(6.0f)) - fqd.Z0.getIntrinsicWidth();
                                                        } else {
                                                            this.L2 = (int) ((((i56 - ceil3) + i55) - an.M(6.0f)) - fqd.Z0.getIntrinsicWidth());
                                                        }
                                                    } else if (this.n4) {
                                                        this.L2 = (int) ((((this.C2 - ceil3) + this.B2) - an.M(6.0f)) - fqd.c1.getIntrinsicWidth());
                                                    } else if (this.p4) {
                                                        int M42 = (int) ((((this.C2 - ceil3) - lineLeft) + this.B2) - an.M(24.0f));
                                                        this.L2 = M42;
                                                        this.M2 = (M42 - an.M(6.0f)) - fqd.Z0.getIntrinsicWidth();
                                                    } else {
                                                        byte b5 = this.t4;
                                                        int i57 = this.B2;
                                                        int i58 = this.C2;
                                                        if (b5 != 0) {
                                                            double M43 = ((i58 - ceil3) + i57) - an.M(6.0f);
                                                            byte b6 = this.t4;
                                                            this.L2 = (int) (M43 - (b6 != 1 ? b6 != b2 ? fqd.e1 : fqd.f1 : fqd.d1).getIntrinsicWidth());
                                                        } else {
                                                            this.L2 = (int) ((((i58 - ceil3) + i57) - an.M(6.0f)) - fqd.Z0.getIntrinsicWidth());
                                                        }
                                                    }
                                                    if (lineLeft == 0.0f) {
                                                        double d3 = this.C2;
                                                        if (ceil3 < d3) {
                                                            this.B2 = (int) ((d3 - ceil3) + this.B2);
                                                        }
                                                    }
                                                }
                                                StaticLayout staticLayout9 = this.i3;
                                                int i59 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                if (staticLayout9 != null && (lineCount6 = staticLayout9.getLineCount()) > 0) {
                                                    int i60 = Integer.MAX_VALUE;
                                                    int i61 = 0;
                                                    while (true) {
                                                        if (i61 >= lineCount6) {
                                                            break;
                                                        }
                                                        if (this.i3.getLineLeft(i61) != 0.0f) {
                                                            i60 = 0;
                                                            break;
                                                        } else {
                                                            i60 = Math.min(i60, (int) (max - Math.ceil(this.i3.getLineWidth(i61))));
                                                            i61++;
                                                        }
                                                    }
                                                    if (i60 != Integer.MAX_VALUE) {
                                                        this.f3 += i60;
                                                    }
                                                }
                                                StaticLayout staticLayout10 = this.j3;
                                                if (staticLayout10 != null && (lineCount5 = staticLayout10.getLineCount()) > 0) {
                                                    int i62 = Integer.MAX_VALUE;
                                                    int i63 = 0;
                                                    while (true) {
                                                        if (i63 >= lineCount5) {
                                                            break;
                                                        }
                                                        if (this.j3.getLineLeft(i63) != 0.0f) {
                                                            i62 = 0;
                                                            break;
                                                        } else {
                                                            i62 = Math.min(i62, (int) (max - Math.ceil(this.j3.getLineWidth(i63))));
                                                            i63++;
                                                        }
                                                    }
                                                    if (i62 != Integer.MAX_VALUE) {
                                                        this.h3 += i62;
                                                    }
                                                }
                                                StaticLayout staticLayout11 = this.w3;
                                                if (staticLayout11 != null && staticLayout11.getLineCount() > 0 && this.w3.getLineLeft(0) == 0.0f) {
                                                    double ceil4 = Math.ceil(this.w3.getLineWidth(0));
                                                    double d4 = max;
                                                    if (ceil4 < d4) {
                                                        this.v3 = (int) ((d4 - ceil4) + this.v3);
                                                    }
                                                }
                                                StaticLayout staticLayout12 = this.l3;
                                                if (staticLayout12 != null && (lineCount4 = staticLayout12.getLineCount()) > 0) {
                                                    for (int i64 = 0; i64 < lineCount4; i64++) {
                                                        i59 = (int) Math.min(i59, this.l3.getWidth() - this.l3.getLineRight(i64));
                                                    }
                                                    this.g3 += i59;
                                                }
                                            }
                                            staticLayout2 = this.j3;
                                            if (staticLayout2 != null && this.n2 >= 0 && staticLayout2.getText().length() > 0) {
                                                if (i7 >= 0 || (i15 = i7 + 1) >= this.j3.getText().length()) {
                                                    primaryHorizontal = this.j3.getPrimaryHorizontal(0);
                                                    primaryHorizontal2 = this.j3.getPrimaryHorizontal(1);
                                                } else {
                                                    primaryHorizontal = this.j3.getPrimaryHorizontal(i7);
                                                    primaryHorizontal2 = this.j3.getPrimaryHorizontal(i15);
                                                }
                                                int i65 = this.h3;
                                                if (primaryHorizontal >= primaryHorizontal2) {
                                                    this.G4 = (int) (i65 + primaryHorizontal);
                                                } else {
                                                    this.G4 = (int) (i65 + primaryHorizontal2 + an.M(3.0f));
                                                }
                                            }
                                            l0();
                                        }
                                        str17 = oo6.L0(2131754089);
                                    }
                                    str19 = str27;
                                    i7 = i4;
                                    charSequence18 = str17;
                                    str27 = str15;
                                    charSequence17 = charSequence5;
                                    str20 = str14;
                                    charSequence21 = charSequence6;
                                }
                                str13 = "";
                                hh7Var4 = this.i1;
                                if (hh7Var4 != null) {
                                }
                                this.U2 = false;
                                this.V2 = false;
                                this.W2 = hh7Var4 == null && hh7Var4.z4() && this.K0 == aee.h(this.I0).e();
                                z7 = false;
                                this.K3 = false;
                                this.f4 = false;
                                this.g4 = false;
                                this.h4 = false;
                                this.x3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.T2 = z7;
                                w1 = wp7.w1(this.I0);
                                if (this.m1 == 0) {
                                    this.D3 = true;
                                    this.T2 = true;
                                    i8 = w1.y2;
                                    if (i8 != 0) {
                                    }
                                }
                                str16 = str13;
                                str17 = this.O0;
                                if (str17 == null) {
                                }
                                str19 = str27;
                                i7 = i4;
                                charSequence18 = str17;
                                str27 = str15;
                                charSequence17 = charSequence5;
                                str20 = str14;
                                charSequence21 = charSequence6;
                            }
                        }
                    }
                    if (xg2.T(this.k2)) {
                        TLRPC.Chat chat11 = this.k2;
                        if (!chat11.megagroup) {
                            if (!chat11.creator) {
                                TLRPC.TL_chatAdminRights tL_chatAdminRights = chat11.admin_rights;
                                if (tL_chatAdminRights != null) {
                                }
                                this.p2 = null;
                                this.o2 = false;
                                str2 = "d ";
                                if (!U()) {
                                }
                                if (!this.A0) {
                                    this.B0 = true;
                                    SpannableStringBuilder spannableStringBuilder112 = new SpannableStringBuilder(charSequence6);
                                    spannableStringBuilder112.insert(0, (CharSequence) str2);
                                    gr2 gr2Var32 = new gr2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    gr2Var32.L = 1.25f;
                                    gr2Var32.M = 1.25f;
                                    gr2Var32.K = 0.9f;
                                    gr2Var32.x = 0.9f;
                                    spannableStringBuilder112.setSpan(gr2Var32, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.i1.k.action).message;
                                    if (tL_textWithEntities != null) {
                                        this.d0 = fqd.C0[this.H0 ? 1 : 0];
                                    }
                                    charSequence6 = spannableStringBuilder112;
                                }
                                if (TextUtils.isEmpty(this.L0)) {
                                }
                                str13 = "";
                                hh7Var4 = this.i1;
                                if (hh7Var4 != null) {
                                }
                                this.U2 = false;
                                this.V2 = false;
                                this.W2 = hh7Var4 == null && hh7Var4.z4() && this.K0 == aee.h(this.I0).e();
                                z7 = false;
                                this.K3 = false;
                                this.f4 = false;
                                this.g4 = false;
                                this.h4 = false;
                                this.x3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.T2 = z7;
                                w1 = wp7.w1(this.I0);
                                if (this.m1 == 0) {
                                }
                                str16 = str13;
                                str17 = this.O0;
                                if (str17 == null) {
                                }
                                str19 = str27;
                                i7 = i4;
                                charSequence18 = str17;
                                str27 = str15;
                                charSequence17 = charSequence5;
                                str20 = str14;
                                charSequence21 = charSequence6;
                            }
                        }
                    }
                    chat = this.k2;
                    if (chat != null) {
                        if (chat.left) {
                        }
                        this.p2 = null;
                        this.o2 = false;
                        str2 = "d ";
                        if (!U()) {
                        }
                        if (!this.A0) {
                        }
                        if (TextUtils.isEmpty(this.L0)) {
                        }
                        str13 = "";
                        hh7Var4 = this.i1;
                        if (hh7Var4 != null) {
                        }
                        this.U2 = false;
                        this.V2 = false;
                        this.W2 = hh7Var4 == null && hh7Var4.z4() && this.K0 == aee.h(this.I0).e();
                        z7 = false;
                        this.K3 = false;
                        this.f4 = false;
                        this.g4 = false;
                        this.h4 = false;
                        this.x3 = false;
                        str14 = str3;
                        str15 = str14;
                        this.T2 = z7;
                        w1 = wp7.w1(this.I0);
                        if (this.m1 == 0) {
                        }
                        str16 = str13;
                        str17 = this.O0;
                        if (str17 == null) {
                        }
                        str19 = str27;
                        i7 = i4;
                        charSequence18 = str17;
                        str27 = str15;
                        charSequence17 = charSequence5;
                        str20 = str14;
                        charSequence21 = charSequence6;
                    }
                    if (xg2.c0(chat)) {
                    }
                    str2 = "d ";
                    if (!U()) {
                    }
                    if (!this.A0) {
                    }
                    if (TextUtils.isEmpty(this.L0)) {
                    }
                    str13 = "";
                    hh7Var4 = this.i1;
                    if (hh7Var4 != null) {
                    }
                    this.U2 = false;
                    this.V2 = false;
                    this.W2 = hh7Var4 == null && hh7Var4.z4() && this.K0 == aee.h(this.I0).e();
                    z7 = false;
                    this.K3 = false;
                    this.f4 = false;
                    this.g4 = false;
                    this.h4 = false;
                    this.x3 = false;
                    str14 = str3;
                    str15 = str14;
                    this.T2 = z7;
                    w1 = wp7.w1(this.I0);
                    if (this.m1 == 0) {
                    }
                    str16 = str13;
                    str17 = this.O0;
                    if (str17 == null) {
                    }
                    str19 = str27;
                    i7 = i4;
                    charSequence18 = str17;
                    str27 = str15;
                    charSequence17 = charSequence5;
                    str20 = str14;
                    charSequence21 = charSequence6;
                }
                draftMessage = this.p2;
                if (draftMessage != null) {
                    if (i2 > draftMessage.date) {
                    }
                }
                if (xg2.T(this.k2)) {
                }
                chat = this.k2;
                if (chat != null) {
                }
                if (xg2.c0(chat)) {
                }
                str2 = "d ";
                if (!U()) {
                }
                if (!this.A0) {
                }
                if (TextUtils.isEmpty(this.L0)) {
                }
                str13 = "";
                hh7Var4 = this.i1;
                if (hh7Var4 != null) {
                }
                this.U2 = false;
                this.V2 = false;
                this.W2 = hh7Var4 == null && hh7Var4.z4() && this.K0 == aee.h(this.I0).e();
                z7 = false;
                this.K3 = false;
                this.f4 = false;
                this.g4 = false;
                this.h4 = false;
                this.x3 = false;
                str14 = str3;
                str15 = str14;
                this.T2 = z7;
                w1 = wp7.w1(this.I0);
                if (this.m1 == 0) {
                }
                str16 = str13;
                str17 = this.O0;
                if (str17 == null) {
                }
                str19 = str27;
                i7 = i4;
                charSequence18 = str17;
                str27 = str15;
                charSequence17 = charSequence5;
                str20 = str14;
                charSequence21 = charSequence6;
            }
            str = "%d";
            charSequence = charSequence27;
            i2 = this.U0;
            if (i2 == 0) {
                i2 = hh7Var6.k.date;
            }
            if (!this.S) {
            }
            if (!this.o2) {
            }
            draftMessage = this.p2;
            if (draftMessage != null) {
            }
            if (xg2.T(this.k2)) {
            }
            chat = this.k2;
            if (chat != null) {
            }
            if (xg2.c0(chat)) {
            }
            str2 = "d ";
            if (!U()) {
            }
            if (!this.A0) {
            }
            if (TextUtils.isEmpty(this.L0)) {
            }
            str13 = "";
            hh7Var4 = this.i1;
            if (hh7Var4 != null) {
            }
            this.U2 = false;
            this.V2 = false;
            this.W2 = hh7Var4 == null && hh7Var4.z4() && this.K0 == aee.h(this.I0).e();
            z7 = false;
            this.K3 = false;
            this.f4 = false;
            this.g4 = false;
            this.h4 = false;
            this.x3 = false;
            str14 = str3;
            str15 = str14;
            this.T2 = z7;
            w1 = wp7.w1(this.I0);
            if (this.m1 == 0) {
            }
            str16 = str13;
            str17 = this.O0;
            if (str17 == null) {
            }
            str19 = str27;
            i7 = i4;
            charSequence18 = str17;
            str27 = str15;
            charSequence17 = charSequence5;
            str20 = str14;
            charSequence21 = charSequence6;
        }
        charSequence20 = L0;
        charSequence19 = charSequence21;
        if (z5) {
        }
        if (G()) {
        }
        if (oo6.a0) {
        }
        if (this.K2) {
        }
        if (this.W2) {
        }
        if (this.c1) {
        }
        if (!this.p4) {
        }
        if (z12) {
        }
        if (this.o4) {
        }
        M7 = this.C2 - an.M(12.0f);
        if (M7 < 0) {
        }
        if (charSequence18 instanceof String) {
        }
        if (this.H2) {
        }
        float f922 = M7;
        this.U = fqd.y0[this.H0 ? 1 : 0].measureText(charSequence18.toString()) > f922;
        if (!this.T) {
        }
        CharSequence l322 = o24.l(charSequence18, fqd.y0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
        hh7 hh7Var2222 = this.i1;
        if (hh7Var2222 == null) {
        }
        if (this.T) {
        }
        this.F2 = (this.H2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -an.M(f3);
        this.G2 = this.D2.isRtlCharAt(0);
        this.t3 = ao.update(0, (View) this, this.t3, this.D2);
        if (this.v2) {
        }
        f4 = 39.0f;
        f5 = 8.0f;
        f6 = 13.0f;
        M = an.M(11.0f);
        this.u3 = an.M(32.0f);
        this.Q2 = an.M(13.0f);
        this.y3 = an.M(42.33f);
        this.G3 = an.M(43.0f);
        this.Q3 = an.M(42.33f);
        this.a3 = an.M(13.0f);
        int measuredWidth4222 = getMeasuredWidth() - an.M(this.L + 21);
        if (oo6.a0) {
        }
        this.x0.F.set(M2, M, an.M(56.0f) + M2, an.M(56.0f) + M);
        i11 = 0;
        while (true) {
            imageReceiverArr = this.Y1;
            if (i11 < imageReceiverArr.length) {
            }
            imageReceiverArr[i11].h0(((this.P4 + 2) * i11) + M3, ((an.M(31.0f) + M) + (this.T ? an.M(20.0f) : 0)) - ((this.v2 || pwa.l1 || (e4fVar = this.w0) == null || e4fVar.B()) ? 0 : an.M(9.0f)), an.M(18.0f), an.M(18.0f));
            i11++;
        }
        i12 = measuredWidth4222;
        i13 = M;
        if (oo6.a0) {
        }
        if (this.T) {
        }
        if (!this.v2) {
            this.Q2 -= an.M(6.0f);
            this.a3 -= an.M(6.0f);
            if (getIsPinned()) {
            }
            if (this.x3) {
            }
            if (this.x3) {
            }
            this.L3 = z13;
            if (z13) {
            }
            if (z19) {
            }
            max = Math.max(an.M(12.0f), i12);
            this.k3 = an.M((!this.v2 || pwa.l1) ? 58.0f : 62.0f);
            if (!this.v2) {
                this.k3 -= an.M(!U() ? 10.0f : 12.0f);
                U = U();
                boolean z28222 = this.v2;
                if (!U) {
                }
                if (this.T) {
                }
                this.r3 = ao.update(0, (View) this, this.r3, this.w3);
                if (TextUtils.isEmpty(str19)) {
                }
                this.s3 = ao.update(0, (View) this, this.s3, this.l3);
                if (!TextUtils.isEmpty(charSequence17)) {
                }
                if (charSequence19 instanceof Spannable) {
                }
                if (this.v2) {
                }
                this.d0 = fqd.C0[this.H0 ? 1 : 0];
                charSequence23 = charSequence20;
                charSequence24 = null;
                Layout.Alignment alignment2222 = Layout.Alignment.ALIGN_NORMAL;
                if (this.v2) {
                }
                if (this.U1 > 0) {
                    max += an.M(5.0f);
                }
                int i232222 = max;
                TextPaint textPaint62222 = this.d0;
                float M112222 = an.M(1.0f);
                TextUtils.TruncateAt truncateAt2222 = TextUtils.TruncateAt.END;
                this.i3 = yib.b(charSequence23, textPaint62222, i232222, M112222, i232222, charSequence24 == null ? 1 : 2);
                max = i232222;
                this.m3.addAll(this.n3);
                this.n3.clear();
                b2 = 3;
                s7b.b(this, this.i3, -2, -2, this.m3, this.n3);
                this.q3 = ao.update(0, (View) this, this.q3, this.i3);
                z14 = oo6.a0;
                StaticLayout staticLayout4222222 = this.D2;
                if (z14) {
                }
                staticLayout2 = this.j3;
                if (staticLayout2 != null) {
                    if (i7 >= 0) {
                    }
                    primaryHorizontal = this.j3.getPrimaryHorizontal(0);
                    primaryHorizontal2 = this.j3.getPrimaryHorizontal(1);
                    int i652 = this.h3;
                    if (primaryHorizontal >= primaryHorizontal2) {
                    }
                }
                l0();
            }
            this.k3 -= an.M(!U() ? 10.0f : 12.0f);
            U = U();
            boolean z282222 = this.v2;
            if (!U) {
            }
            if (this.T) {
            }
            this.r3 = ao.update(0, (View) this, this.r3, this.w3);
            if (TextUtils.isEmpty(str19)) {
            }
            this.s3 = ao.update(0, (View) this, this.s3, this.l3);
            if (!TextUtils.isEmpty(charSequence17)) {
            }
            if (charSequence19 instanceof Spannable) {
            }
            if (this.v2) {
            }
            this.d0 = fqd.C0[this.H0 ? 1 : 0];
            charSequence23 = charSequence20;
            charSequence24 = null;
            Layout.Alignment alignment22222 = Layout.Alignment.ALIGN_NORMAL;
            if (this.v2) {
            }
            if (this.U1 > 0) {
            }
            int i2322222 = max;
            TextPaint textPaint622222 = this.d0;
            float M1122222 = an.M(1.0f);
            TextUtils.TruncateAt truncateAt22222 = TextUtils.TruncateAt.END;
            this.i3 = yib.b(charSequence23, textPaint622222, i2322222, M1122222, i2322222, charSequence24 == null ? 1 : 2);
            max = i2322222;
            this.m3.addAll(this.n3);
            this.n3.clear();
            b2 = 3;
            s7b.b(this, this.i3, -2, -2, this.m3, this.n3);
            this.q3 = ao.update(0, (View) this, this.q3, this.i3);
            z14 = oo6.a0;
            StaticLayout staticLayout42222222 = this.D2;
            if (z14) {
            }
            staticLayout2 = this.j3;
            if (staticLayout2 != null) {
            }
            l0();
        }
        this.Q2 -= an.M(6.0f);
        this.a3 -= an.M(6.0f);
        if (getIsPinned()) {
        }
        if (this.x3) {
        }
        if (this.x3) {
        }
        this.L3 = z13;
        if (z13) {
        }
        if (z19) {
        }
        max = Math.max(an.M(12.0f), i12);
        this.k3 = an.M((!this.v2 || pwa.l1) ? 58.0f : 62.0f);
        if (!this.v2) {
        }
        this.k3 -= an.M(!U() ? 10.0f : 12.0f);
        U = U();
        boolean z2822222 = this.v2;
        if (!U) {
        }
        if (this.T) {
        }
        this.r3 = ao.update(0, (View) this, this.r3, this.w3);
        if (TextUtils.isEmpty(str19)) {
        }
        this.s3 = ao.update(0, (View) this, this.s3, this.l3);
        if (!TextUtils.isEmpty(charSequence17)) {
        }
        if (charSequence19 instanceof Spannable) {
        }
        if (this.v2) {
        }
        this.d0 = fqd.C0[this.H0 ? 1 : 0];
        charSequence23 = charSequence20;
        charSequence24 = null;
        Layout.Alignment alignment222222 = Layout.Alignment.ALIGN_NORMAL;
        if (this.v2) {
        }
        if (this.U1 > 0) {
        }
        int i23222222 = max;
        TextPaint textPaint6222222 = this.d0;
        float M11222222 = an.M(1.0f);
        TextUtils.TruncateAt truncateAt222222 = TextUtils.TruncateAt.END;
        this.i3 = yib.b(charSequence23, textPaint6222222, i23222222, M11222222, i23222222, charSequence24 == null ? 1 : 2);
        max = i23222222;
        this.m3.addAll(this.n3);
        this.n3.clear();
        b2 = 3;
        s7b.b(this, this.i3, -2, -2, this.m3, this.n3);
        this.q3 = ao.update(0, (View) this, this.q3, this.i3);
        z14 = oo6.a0;
        StaticLayout staticLayout422222222 = this.D2;
        if (z14) {
        }
        staticLayout2 = this.j3;
        if (staticLayout2 != null) {
        }
        l0();
    }

    public final void u() {
        TLRPC.Message message;
        hh7 hh7Var = this.i1;
        if (hh7Var == null || (message = hh7Var.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && this.a1) {
            ej2 e = ej2.e(this.I0);
            long j = this.K0;
            TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
            e.q(j, mrd.c(chatTheme), chatTheme, false);
        }
    }

    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.K0 == 0 && this.J0 == null) {
                    return;
                }
                i0(0, true);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void w() {
        TLRPC.Chat chat = this.k2;
        boolean z = chat != null && chat.call_active && chat.call_not_empty;
        this.z2 = z;
        this.t1 = z ? 1.0f : 0.0f;
    }

    public final void x() {
        TLRPC.User b2;
        if (this.j2 != null && (b2 = wp7.w1(this.I0).b2(Long.valueOf(this.j2.id))) != null) {
            this.j2 = b2;
        }
        this.s1 = V() ? 1.0f : 0.0f;
    }

    public final void z() {
        cb cbVar;
        boolean z = this.o0 > 0 && !this.z2 && !V() && ((cbVar = this.u2) == null || !cbVar.a.q) && !this.x0.w;
        this.A2 = z;
        this.p0 = z ? 1.0f : 0.0f;
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (gvb.A1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public ul3(Context context, boolean z) {
        this(null, context, z, aee.w0, null);
    }
}
