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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ag3 extends jf0 implements eab, qrb {
    public boolean A0;
    public boolean A1;
    public StaticLayout A2;
    public boolean A3;
    public boolean A4;
    public boolean B0;
    public boolean B1;
    public boolean B2;
    public boolean B3;
    public ValueAnimator B4;
    public boolean C0;
    public float C1;
    public float C2;
    public boolean C3;
    public long C4;
    public float D0;
    public float D1;
    public boolean D2;
    public int D3;
    public int D4;
    public boolean E;
    public tk0 E0;
    public float E1;
    public boolean E2;
    public int E3;
    public final gk3 E4;
    public boolean F;
    public boolean F0;
    public boolean F1;
    public Paint F2;
    public int F3;
    public StaticLayout F4;
    public boolean G;
    public final int G0;
    public final w41 G1;
    public Paint G2;
    public float G3;
    public int G4;
    public fia H;
    public vf3 H0;
    public final Paint H1;
    public boolean H2;
    public boolean H3;
    public int H4;
    public byte I;
    public long I0;
    public final RectF I1;
    public int I2;
    public boolean I3;
    public int I4;
    public byte J;
    public String J0;
    public mob J1;
    public int J2;
    public int J3;
    public final xf3 J4;
    public byte K;
    public int K0;
    public boolean K1;
    public int K2;
    public LayerDrawable K3;
    public final trb K4;
    public byte L;
    public long L0;
    public lk3 L1;
    public int L2;
    public int L3;
    public int L4;
    public final byte M;
    public String M0;
    public boolean M1;
    public int M2;
    public boolean M3;
    public byte M4;
    public final byte N;
    public int N0;
    public int N1;
    public int N2;
    public int N3;
    public int N4;
    public TLRPC.TL_forumTopic O;
    public boolean O0;
    public int O1;
    public StaticLayout O2;
    public int O3;
    public zf3 O4;
    public boolean P;
    public boolean P0;
    public String P1;
    public int P2;
    public int P3;
    public GradientDrawable P4;
    public boolean Q;
    public boolean Q0;
    public int Q1;
    public boolean Q2;
    public int Q3;
    public int Q4;
    public boolean R;
    public boolean R0;
    public p59 R1;
    public boolean R2;
    public int R3;
    public int R4;
    public boolean S;
    public int S0;
    public int S1;
    public boolean S2;
    public boolean S3;
    public Paint S4;
    public Paint T;
    public int T0;
    public boolean T1;
    public boolean T2;
    public final fm0 T3;
    public lo8 T4;
    public Paint U;
    public boolean U0;
    public Paint U1;
    public int U2;
    public ValueAnimator U3;
    public Drawable U4;
    public float V;
    public int V0;
    public final boolean[] V1;
    public int V2;
    public ValueAnimator V3;
    public int V4;
    public boolean W;
    public int W0;
    public final ImageReceiver[] W1;
    public int W2;
    public float W3;
    public Drawable W4;
    public int X0;
    public final boolean[] X1;
    public int X2;
    public float X3;
    public Drawable X4;
    public boolean Y0;
    public final boolean[] Y1;
    public int Y2;
    public StaticLayout Y3;
    public ColorFilter[] Y4;
    public int Z0;
    public final ImageReceiver Z1;
    public int Z2;
    public StaticLayout Z3;
    public int[] Z4;
    public boolean a0;
    public boolean a1;
    public jb8 a2;
    public int a3;
    public StaticLayout a4;
    public Runnable a5;
    public TextPaint b0;
    public boolean b1;
    public final rb0 b2;
    public int b3;
    public StaticLayout b4;
    public Paint c0;
    public boolean c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public bb1 d0;
    public float d1;
    public float d2;
    public int d3;
    public boolean d4;
    public wf3 e0;
    public boolean e1;
    public final uf3 e2;
    public int e3;
    public boolean e4;
    public boolean f;
    public boolean f0;
    public boolean f1;
    public v19 f2;
    public StaticLayout f3;
    public int f4;
    public boolean g0;
    public a77 g1;
    public TLRPC.User g2;
    public StaticLayout g3;
    public int g4;
    public final boolean h;
    public boolean h0;
    public ArrayList h1;
    public TLRPC.Chat h2;
    public int h3;
    public int h4;
    public Drawable[] i0;
    public boolean i1;
    public TLRPC.EncryptedChat i2;
    public StaticLayout i3;
    public int i4;
    public float j0;
    public CharSequence j1;
    public CharSequence j2;
    public final Stack j3;
    public StaticLayout j4;
    public boolean k0;
    public int k1;
    public int k2;
    public final ArrayList k3;
    public boolean k4;
    public boolean l0;
    public int l1;
    public boolean l2;
    public final Stack l3;
    public boolean l4;
    public int m0;
    public int m1;
    public TLRPC.DraftMessage m2;
    public final ArrayList m3;
    public boolean m4;
    public float n;
    public float n0;
    public boolean n1;
    public final mm n2;
    public dm n3;
    public final tb n4;
    public owb o0;
    public boolean o1;
    public boolean o2;
    public dm o3;
    public final ul o4;
    public Paint p0;
    public float p1;
    public final mm p2;
    public dm p3;
    public final ul p4;
    public Paint q0;
    public float q1;
    public long q2;
    public dm q3;
    public byte q4;
    public boolean r;
    public boolean r0;
    public float r1;
    public za r2;
    public int r3;
    public boolean r4;
    public p59 s;
    public boolean s0;
    public float s1;
    public final boolean s2;
    public int s3;
    public final RectF s4;
    public boolean t0;
    public int t1;
    public boolean t2;
    public StaticLayout t3;
    public ok3 t4;
    public a3d u0;
    public float u1;
    public boolean u2;
    public boolean u3;
    private Path u4;
    public final sf3 v0;
    public int v1;
    public boolean v2;
    public int v3;
    public RectF v4;
    public int w;
    private Path w0;
    public int w1;
    public boolean w2;
    public int w3;
    public int w4;
    public boolean x;
    public hta x0;
    public float x1;
    public boolean x2;
    public boolean x3;
    public int x4;
    public boolean y;
    public boolean y0;
    public boolean y1;
    public int y2;
    public float y3;
    public int y4;
    public boolean z0;
    public p59 z1;
    public int z2;
    public boolean z3;
    public float z4;

    /* JADX WARN: Multi-variable type inference failed */
    public ag3(gk3 gk3Var, Context context, boolean z, int i, trb trbVar) {
        super(context);
        this.h = true;
        this.y = true;
        int i2 = 0;
        this.E = false;
        byte b = 11;
        this.I = (byte) 11;
        this.J = (byte) 72;
        this.K = (byte) 70;
        this.L = (byte) 76;
        this.M = (byte) 3;
        this.N = (byte) 11;
        this.V = 42.0f;
        sf3 sf3Var = new sf3(this);
        this.v0 = sf3Var;
        this.A0 = true;
        this.D0 = 0.0f;
        this.e1 = false;
        this.f1 = false;
        this.G1 = new w41(this);
        this.H1 = new Paint(1);
        this.I1 = new RectF();
        this.M1 = false;
        this.V1 = new boolean[3];
        this.W1 = new ImageReceiver[3];
        this.X1 = new boolean[3];
        this.Y1 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Z1 = imageReceiver;
        this.b2 = new rb0((trb) null);
        this.e2 = new uf3(0 == true ? 1 : 0);
        v43 v43Var = v43.h;
        this.n2 = new mm(this, 0L, 350L, v43Var);
        this.p2 = new mm(this, 0L, 350L, v43Var);
        this.j3 = new Stack();
        this.k3 = new ArrayList();
        this.l3 = new Stack();
        this.m3 = new ArrayList();
        this.M3 = true;
        this.T3 = new fm0(320L, this, v43Var);
        this.W3 = 1.0f;
        this.X3 = 1.0f;
        this.s4 = new RectF();
        this.y4 = -1;
        this.I4 = -1;
        this.J4 = new xf3(this);
        sf3Var.I = true;
        this.K4 = trbVar;
        this.E4 = gk3Var;
        xrb.S(context);
        this.E = false;
        this.F = false;
        imageReceiver.q0(hl.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.W1;
            if (i2 >= imageReceiverArr.length) {
                this.s2 = z;
                this.G0 = i;
                tb tbVar = new tb(b, context, this);
                this.n4 = tbVar;
                addView(tbVar);
                this.o4 = new ul(hl.M(22.0f), tbVar);
                this.p4 = new ul(hl.M(17.0f), this);
                this.Z1.A1 = true;
                return;
            }
            imageReceiverArr[i2] = new ImageReceiver(this);
            ImageReceiver imageReceiver2 = this.W1[i2];
            imageReceiver2.y = true;
            imageReceiver2.q0(hl.M(2.0f));
            this.W1[i2].A1 = true;
            i2++;
        }
    }

    public static SpannableStringBuilder Q(int i, CharSequence charSequence, CharSequence charSequence2) {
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

    private a77 getCaptionMessage() {
        CharSequence charSequence;
        if (this.h1 == null) {
            a77 a77Var = this.g1;
            if (a77Var == null || a77Var.z == null) {
                return null;
            }
            return a77Var;
        }
        int i = 0;
        a77 a77Var2 = null;
        for (int i2 = 0; i2 < this.h1.size(); i2++) {
            a77 a77Var3 = (a77) this.h1.get(i2);
            if (a77Var3 != null && (charSequence = a77Var3.z) != null) {
                if (!TextUtils.isEmpty(charSequence)) {
                    i++;
                }
                a77Var2 = a77Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return a77Var2;
    }

    private int getCollapsedHeight() {
        boolean z = this.s2;
        int M = hl.M((z || qia.l1) ? this.L : this.K) + 1;
        if (this.R) {
            M += hl.M(20.0f);
        }
        if (!U() || ((z || qia.l1) && !Z())) {
            return M;
        }
        return hl.M(Z() ? this.N : this.M) + M;
    }

    private Paint getPaintReorderGradient() {
        int v0 = xrb.v0(xrb.d6, this.K4);
        if (this.R4 != v0 || this.S4 == null) {
            this.R4 = v0;
            if (this.S4 == null) {
                this.S4 = new Paint(1);
            }
            this.S4.setShader(new LinearGradient(0.0f, 0.0f, hl.M(24.0f), 0.0f, new int[]{0, v0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.S4;
    }

    private TextPaint getTimeTextPaint() {
        return this.H3 ? V() ? xrb.I0 : xrb.J0 : xrb.H0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.O;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public final void C() {
        TLRPC.Message message;
        a77 a77Var = this.g1;
        if (a77Var == null || (message = a77Var.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && this.Y0) {
            kf2 e = kf2.e(this.G0);
            long j = this.I0;
            TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
            e.q(j, atb.c(chatTheme), chatTheme, false);
        }
    }

    public final void D() {
        TLRPC.Chat chat = this.h2;
        boolean z = chat != null && chat.call_active && chat.call_not_empty;
        this.w2 = z;
        this.r1 = z ? 1.0f : 0.0f;
    }

    public final void E() {
        TLRPC.User X1;
        if (this.g2 != null && (X1 = ef7.s1(this.G0).X1(Long.valueOf(this.g2.id))) != null) {
            this.g2 = X1;
        }
        this.q1 = a0() ? 1.0f : 0.0f;
    }

    public final void F() {
        za zaVar;
        boolean z = this.m0 > 0 && !this.w2 && !a0() && ((zaVar = this.r2) == null || !zaVar.a.q) && !this.v0.w;
        this.x2 = z;
        this.n0 = z ? 1.0f : 0.0f;
    }

    public final int H() {
        if (!Z() || this.k0 || this.f) {
            return getCollapsedHeight();
        }
        int M = hl.M((this.s2 || qia.l1) ? 86.0f : 91.0f);
        if (this.t2) {
            M++;
        }
        return U() ? hl.M(this.N) + M : M;
    }

    public final void I(int i, int i2) {
        this.z4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B4 = ofFloat;
        ofFloat.setDuration(220L);
        this.B4.setInterpolator(v43.f);
        this.x4 = i;
        this.w4 = i2;
        this.B4.addUpdateListener(new qf3(this, (byte) 2));
        this.B4.addListener(new tf3(this, (byte) 2));
        this.A4 = true;
        this.B4.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0225, code lost:
    
        if (r3 > 0) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0325  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean J(Canvas canvas) {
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
        za zaVar;
        BitmapShader bitmapShader2;
        lo8 lo8Var;
        TLRPC.Chat chat = this.h2;
        boolean z6 = false;
        if (chat == null || (chat.flags2 & 2048) == 0) {
            z = false;
        } else {
            float x = this.Z1.x();
            float w = this.Z1.w();
            za zaVar2 = this.r2;
            float progress = (zaVar2 == null || !zaVar2.a.q) ? 1.0f : 1.0f - zaVar2.getProgress();
            if (this.X4 == null) {
                this.X4 = getContext().getResources().getDrawable(R.drawable.star_small_outline).mutate();
            }
            int w0 = xrb.w0(null, xrb.d6, false);
            if (this.V4 != w0) {
                Drawable drawable3 = this.X4;
                this.V4 = w0;
                drawable3.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            if (this.W4 == null) {
                this.W4 = getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate();
            }
            int M13 = hl.M(19.33f);
            Rect rect = hl.Q;
            int i2 = (int) w;
            int i3 = (int) x;
            int i4 = i3 - M13;
            rect.set((hl.M(1.66f) + i2) - M13, i4, hl.M(1.66f) + i2, i3);
            rect.inset(-hl.M(1.0f), -hl.M(1.0f));
            this.X4.setBounds(rect);
            int i5 = (int) (progress * 255.0f);
            this.X4.setAlpha(i5);
            this.X4.draw(canvas);
            rect.set((hl.M(1.66f) + i2) - M13, i4, hl.M(1.66f) + i2, i3);
            this.W4.setBounds(rect);
            this.W4.setAlpha(i5);
            this.W4.draw(canvas);
            z = true;
        }
        float d = this.n2.d(this.o2 && !z);
        float f8 = 10.0f;
        if (d > 0.0f) {
            float s = this.Z1.s() + hl.M(18.0f);
            float r = this.Z1.r() + hl.M(18.0f);
            canvas.save();
            xrb.s0.setColor(xrb.v0(xrb.d6, this.K4));
            canvas.drawCircle(r, s, hl.M(11.33f) * d, xrb.s0);
            lo8 lo8Var2 = this.T4;
            if (lo8Var2 == null) {
                lo8 lo8Var3 = new lo8(xrb.Ck, xrb.Dk, -1, -1, this.K4);
                this.T4 = lo8Var3;
                lo8Var = lo8Var3;
            } else {
                lo8Var = lo8Var2;
            }
            lo8Var.d((int) (r - hl.M(10.0f)), 0.0f, (int) (s - hl.M(10.0f)), (int) (hl.M(10.0f) + r), 0.0f, (int) (hl.M(10.0f) + s));
            canvas.drawCircle(r, s, hl.M(10.0f) * d, this.T4.f);
            if (this.U4 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.U4 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.U4.setBounds((int) (r - (((r4.getIntrinsicWidth() / 2.0f) * 0.875f) * d)), (int) (s - (((this.U4.getIntrinsicHeight() / 2.0f) * 0.875f) * d)), (int) (((this.U4.getIntrinsicWidth() / 2.0f) * 0.875f * d) + r), (int) (((this.U4.getIntrinsicHeight() / 2.0f) * 0.875f * d) + s));
            this.U4.setAlpha((int) (d * 255.0f));
            this.U4.draw(canvas);
            canvas.restore();
            return false;
        }
        if (!this.O0 || this.K0 != 0 || z) {
            return false;
        }
        boolean z7 = (this.m0 <= 0 || a0() || this.w2 || this.v0.w) ? false : true;
        this.x2 = z7;
        if (this.j0 != 1.0f && (z7 || this.n0 > 0.0f)) {
            owb owbVar = this.o0;
            if (owbVar != null) {
                int i6 = owbVar.f;
                int i7 = this.m0;
                if (i6 != i7) {
                }
                if (this.p0 == null) {
                    this.p0 = new Paint(1);
                    Paint paint = new Paint(1);
                    this.q0 = paint;
                    paint.setColor(838860800);
                }
                int x2 = (int) (this.Z1.x() - hl.M(9.0f));
                boolean z8 = xd6.a0;
                sf3 sf3Var = this.v0;
                int M14 = (int) (!z8 ? sf3Var.F.left + hl.M(9.0f) : sf3Var.F.right - hl.M(9.0f));
                this.o0.setBounds(0, 0, hl.M(22.0f), hl.M(22.0f));
                this.o0.b(this.m0);
                imageReceiver = this.Z1;
                drawable = imageReceiver.b0;
                if (drawable != null || (bitmapShader2 = imageReceiver.c0) == null) {
                    drawable2 = imageReceiver.n0;
                    if (drawable2 != null || (bitmapShader = imageReceiver.d0) == null) {
                        this.p0.setShader(null);
                        if (this.Z1.n() == null && !this.Z1.n().isRecycled()) {
                            this.p0.setColor(hl.J0(this.Z1.n()));
                        } else if (this.Z1.t() instanceof hhc) {
                            Paint paint2 = this.p0;
                            rb0 rb0Var = this.b2;
                            boolean z9 = rb0Var.g;
                            int i8 = rb0Var.e;
                            if (z9) {
                                vrb i9 = xrb.I.i(false);
                                i8 = xrb.B(xrb.I, i9 != null ? i9.c : 0, i8);
                            }
                            paint2.setColor(i8);
                        } else {
                            this.p0.setColor(((hhc) this.Z1.t()).a.a());
                        }
                        canvas.save();
                        float f9 = (1.0f - this.j0) * this.n0;
                        zaVar = this.r2;
                        if (zaVar != null) {
                            f9 *= 1.0f - zaVar.getProgress();
                        }
                        float f10 = M14;
                        float f11 = x2;
                        canvas.scale(f9, f9, f10, f11);
                        canvas.drawCircle(f10, f11, hl.O(11.0f), this.p0);
                        canvas.drawCircle(f10, f11, hl.O(11.0f), this.q0);
                        canvas.save();
                        canvas.translate(f10 - hl.O(11.0f), f11 - hl.O(11.0f));
                        this.o0.draw(canvas);
                        canvas.restore();
                        canvas.restore();
                    } else {
                        imageReceiver.j(null, drawable2, lq7.d4, bitmapShader, 0, 0, 0, null);
                    }
                } else {
                    imageReceiver.j(null, drawable, lq7.d4, bitmapShader2, 0, 0, 0, null);
                }
                ImageReceiver imageReceiver2 = this.Z1;
                BitmapShader bitmapShader3 = imageReceiver2.c0;
                if (bitmapShader3 != null) {
                    this.p0.setShader(bitmapShader3);
                } else {
                    BitmapShader bitmapShader4 = imageReceiver2.d0;
                    if (bitmapShader4 != null) {
                        this.p0.setShader(bitmapShader4);
                    }
                }
                canvas.save();
                float f92 = (1.0f - this.j0) * this.n0;
                zaVar = this.r2;
                if (zaVar != null) {
                }
                float f102 = M14;
                float f112 = x2;
                canvas.scale(f92, f92, f102, f112);
                canvas.drawCircle(f102, f112, hl.O(11.0f), this.p0);
                canvas.drawCircle(f102, f112, hl.O(11.0f), this.q0);
                canvas.save();
                canvas.translate(f102 - hl.O(11.0f), f112 - hl.O(11.0f));
                this.o0.draw(canvas);
                canvas.restore();
                canvas.restore();
            }
            int i10 = this.m0;
            owb owbVar2 = new owb(a.b, null);
            owbVar2.m = true;
            owbVar2.b(i10);
            this.o0 = owbVar2;
            if (this.p0 == null) {
            }
            int x22 = (int) (this.Z1.x() - hl.M(9.0f));
            boolean z82 = xd6.a0;
            sf3 sf3Var2 = this.v0;
            int M142 = (int) (!z82 ? sf3Var2.F.left + hl.M(9.0f) : sf3Var2.F.right - hl.M(9.0f));
            this.o0.setBounds(0, 0, hl.M(22.0f), hl.M(22.0f));
            this.o0.b(this.m0);
            imageReceiver = this.Z1;
            drawable = imageReceiver.b0;
            if (drawable != null) {
            }
            drawable2 = imageReceiver.n0;
            if (drawable2 != null) {
            }
            this.p0.setShader(null);
            if (this.Z1.n() == null) {
            }
            if (this.Z1.t() instanceof hhc) {
            }
            canvas.save();
            float f922 = (1.0f - this.j0) * this.n0;
            zaVar = this.r2;
            if (zaVar != null) {
            }
            float f1022 = M142;
            float f1122 = x22;
            canvas.scale(f922, f922, f1022, f1122);
            canvas.drawCircle(f1022, f1122, hl.O(11.0f), this.p0);
            canvas.drawCircle(f1022, f1122, hl.O(11.0f), this.q0);
            canvas.save();
            canvas.translate(f1022 - hl.O(11.0f), f1122 - hl.O(11.0f));
            this.o0.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
        TLRPC.User user = this.g2;
        if (user == null || ef7.K2(user) || this.g2.bot) {
            TLRPC.Chat chat2 = this.h2;
            if (chat2 != null) {
                boolean z10 = chat2.call_active && chat2.call_not_empty;
                this.w2 = z10;
                if ((z10 || this.r1 != 0.0f) && this.j0 < 1.0f) {
                    za zaVar3 = this.r2;
                    float progress2 = (zaVar3 == null || !zaVar3.a.q) ? 1.0f : 1.0f - zaVar3.getProgress();
                    int M15 = (int) (this.v0.F.bottom - hl.M((this.s2 || qia.l1) ? 6.0f : 8.0f));
                    boolean z11 = xd6.a0;
                    f = 0.10666667f;
                    sf3 sf3Var3 = this.v0;
                    if (z11) {
                        float f12 = sf3Var3.F.left;
                        if (!this.s2 && !qia.l1) {
                            f8 = 6.0f;
                        }
                        M = f12 + hl.M(f8);
                    } else {
                        float f13 = sf3Var3.F.right;
                        if (!this.s2 && !qia.l1) {
                            f8 = 6.0f;
                        }
                        M = f13 - hl.M(f8);
                    }
                    int i11 = (int) M;
                    if (this.j0 != 0.0f) {
                        canvas.save();
                        float f14 = 1.0f - this.j0;
                        canvas.scale(f14, f14, i11, M15);
                    }
                    Paint paint3 = xrb.s0;
                    int i12 = xrb.d6;
                    paint3.setColor(xrb.v0(i12, this.K4));
                    float f15 = i11;
                    float f16 = M15;
                    canvas.drawCircle(f15, f16, hl.M(11.0f) * this.r1 * progress2, xrb.s0);
                    xrb.s0.setColor(xrb.v0(xrb.T8, this.K4));
                    canvas.drawCircle(f15, f16, hl.M(9.0f) * this.r1 * progress2, xrb.s0);
                    xrb.s0.setColor(xrb.v0(i12, this.K4));
                    if (!oa6.e(360928)) {
                        this.s1 = 0.65f;
                    }
                    int i13 = this.t1;
                    if (i13 != 0) {
                        i = 360928;
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 == 3) {
                                    M2 = hl.M(3.0f) - (hl.M(2.0f) * this.s1);
                                    M3 = hl.M(1.0f);
                                    M4 = hl.M(2.0f);
                                    f2 = this.s1;
                                } else if (i13 == 4) {
                                    M2 = (hl.M(4.0f) * this.s1) + hl.M(1.0f);
                                    M10 = hl.M(3.0f);
                                    M11 = hl.M(2.0f);
                                    f5 = this.s1;
                                } else if (i13 == 5) {
                                    M5 = hl.M(5.0f) - (hl.M(4.0f) * this.s1);
                                    M8 = hl.M(1.0f);
                                    M9 = hl.M(4.0f);
                                    f4 = this.s1;
                                } else if (i13 == 6) {
                                    M5 = hl.M(1.0f) + (hl.M(4.0f) * this.s1);
                                    M6 = hl.M(5.0f);
                                    M7 = hl.M(4.0f);
                                    f3 = this.s1;
                                } else {
                                    M2 = hl.M(5.0f) - (hl.M(4.0f) * this.s1);
                                    M3 = hl.M(1.0f);
                                    M4 = hl.M(2.0f);
                                    f2 = this.s1;
                                }
                                f6 = M3 + (M4 * f2);
                                if (this.r1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.save();
                                    float f17 = this.r1 * progress2;
                                    canvas.scale(f17, f17, f15, f16);
                                }
                                z2 = true;
                                this.s4.set(i11 - hl.M(1.0f), f16 - M2, hl.M(1.0f) + i11, M2 + f16);
                                canvas.drawRoundRect(this.s4, hl.M(1.0f), hl.M(1.0f), xrb.s0);
                                float f18 = f16 - f6;
                                float f19 = f16 + f6;
                                this.s4.set(i11 - hl.M(5.0f), f18, i11 - hl.M(3.0f), f19);
                                canvas.drawRoundRect(this.s4, hl.M(1.0f), hl.M(1.0f), xrb.s0);
                                this.s4.set(hl.M(3.0f) + i11, f18, hl.M(5.0f) + i11, f19);
                                canvas.drawRoundRect(this.s4, hl.M(1.0f), hl.M(1.0f), xrb.s0);
                                if (this.r1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.restore();
                                }
                                if (oa6.e(i)) {
                                    float f20 = this.s1 + 0.04f;
                                    this.s1 = f20;
                                    if (f20 >= 1.0f) {
                                        this.s1 = 0.0f;
                                        int i14 = this.t1 + 1;
                                        this.t1 = i14;
                                        if (i14 >= 8) {
                                            this.t1 = 0;
                                        }
                                    }
                                    z6 = true;
                                }
                                z3 = this.w2;
                                float f21 = this.r1;
                                if (z3) {
                                    if (f21 > 0.0f) {
                                        float f22 = f21 - 0.10666667f;
                                        this.r1 = f22;
                                        if (f22 < 0.0f) {
                                            this.r1 = 0.0f;
                                        }
                                    }
                                } else if (f21 < 1.0f) {
                                    float f23 = f21 + 0.10666667f;
                                    this.r1 = f23;
                                    if (f23 > 1.0f) {
                                        this.r1 = 1.0f;
                                    }
                                }
                                if (this.j0 != 0.0f) {
                                    canvas.restore();
                                }
                                z4 = this.x2;
                                float f24 = this.n0;
                                if (z4) {
                                    if (f24 < 1.0f) {
                                        f24 += f;
                                        this.n0 = f24;
                                        z5 = z2;
                                    }
                                    z5 = z6;
                                } else {
                                    if (f24 > 0.0f) {
                                        f24 -= f;
                                        this.n0 = f24;
                                        z5 = z2;
                                    }
                                    z5 = z6;
                                }
                                this.n0 = Utilities.i(f24, 1.0f, 0.0f);
                                return z5;
                            }
                            M5 = hl.M(1.0f) + (hl.M(2.0f) * this.s1);
                            M6 = hl.M(5.0f);
                            M7 = hl.M(4.0f);
                            f3 = this.s1;
                            f7 = M6 - (M7 * f3);
                            M2 = M5;
                            f6 = f7;
                            if (this.r1 >= 1.0f) {
                            }
                            canvas.save();
                            float f172 = this.r1 * progress2;
                            canvas.scale(f172, f172, f15, f16);
                            z2 = true;
                            this.s4.set(i11 - hl.M(1.0f), f16 - M2, hl.M(1.0f) + i11, M2 + f16);
                            canvas.drawRoundRect(this.s4, hl.M(1.0f), hl.M(1.0f), xrb.s0);
                            float f182 = f16 - f6;
                            float f192 = f16 + f6;
                            this.s4.set(i11 - hl.M(5.0f), f182, i11 - hl.M(3.0f), f192);
                            canvas.drawRoundRect(this.s4, hl.M(1.0f), hl.M(1.0f), xrb.s0);
                            this.s4.set(hl.M(3.0f) + i11, f182, hl.M(5.0f) + i11, f192);
                            canvas.drawRoundRect(this.s4, hl.M(1.0f), hl.M(1.0f), xrb.s0);
                            if (this.r1 >= 1.0f) {
                            }
                            canvas.restore();
                            if (oa6.e(i)) {
                            }
                            z3 = this.w2;
                            float f212 = this.r1;
                            if (z3) {
                            }
                            if (this.j0 != 0.0f) {
                            }
                            z4 = this.x2;
                            float f242 = this.n0;
                            if (z4) {
                            }
                            this.n0 = Utilities.i(f242, 1.0f, 0.0f);
                            return z5;
                        }
                        M5 = hl.M(5.0f) - (hl.M(4.0f) * this.s1);
                        M8 = hl.M(1.0f);
                        M9 = hl.M(4.0f);
                        f4 = this.s1;
                        f7 = M8 + (M9 * f4);
                        M2 = M5;
                        f6 = f7;
                        if (this.r1 >= 1.0f) {
                        }
                        canvas.save();
                        float f1722 = this.r1 * progress2;
                        canvas.scale(f1722, f1722, f15, f16);
                        z2 = true;
                        this.s4.set(i11 - hl.M(1.0f), f16 - M2, hl.M(1.0f) + i11, M2 + f16);
                        canvas.drawRoundRect(this.s4, hl.M(1.0f), hl.M(1.0f), xrb.s0);
                        float f1822 = f16 - f6;
                        float f1922 = f16 + f6;
                        this.s4.set(i11 - hl.M(5.0f), f1822, i11 - hl.M(3.0f), f1922);
                        canvas.drawRoundRect(this.s4, hl.M(1.0f), hl.M(1.0f), xrb.s0);
                        this.s4.set(hl.M(3.0f) + i11, f1822, hl.M(5.0f) + i11, f1922);
                        canvas.drawRoundRect(this.s4, hl.M(1.0f), hl.M(1.0f), xrb.s0);
                        if (this.r1 >= 1.0f) {
                        }
                        canvas.restore();
                        if (oa6.e(i)) {
                        }
                        z3 = this.w2;
                        float f2122 = this.r1;
                        if (z3) {
                        }
                        if (this.j0 != 0.0f) {
                        }
                        z4 = this.x2;
                        float f2422 = this.n0;
                        if (z4) {
                        }
                        this.n0 = Utilities.i(f2422, 1.0f, 0.0f);
                        return z5;
                    }
                    i = 360928;
                    M2 = (hl.M(4.0f) * this.s1) + hl.M(1.0f);
                    M10 = hl.M(3.0f);
                    M11 = hl.M(2.0f);
                    f5 = this.s1;
                    f6 = M10 - (M11 * f5);
                    if (this.r1 >= 1.0f) {
                    }
                    canvas.save();
                    float f17222 = this.r1 * progress2;
                    canvas.scale(f17222, f17222, f15, f16);
                    z2 = true;
                    this.s4.set(i11 - hl.M(1.0f), f16 - M2, hl.M(1.0f) + i11, M2 + f16);
                    canvas.drawRoundRect(this.s4, hl.M(1.0f), hl.M(1.0f), xrb.s0);
                    float f18222 = f16 - f6;
                    float f19222 = f16 + f6;
                    this.s4.set(i11 - hl.M(5.0f), f18222, i11 - hl.M(3.0f), f19222);
                    canvas.drawRoundRect(this.s4, hl.M(1.0f), hl.M(1.0f), xrb.s0);
                    this.s4.set(hl.M(3.0f) + i11, f18222, hl.M(5.0f) + i11, f19222);
                    canvas.drawRoundRect(this.s4, hl.M(1.0f), hl.M(1.0f), xrb.s0);
                    if (this.r1 >= 1.0f) {
                    }
                    canvas.restore();
                    if (oa6.e(i)) {
                    }
                    z3 = this.w2;
                    float f21222 = this.r1;
                    if (z3) {
                    }
                    if (this.j0 != 0.0f) {
                    }
                    z4 = this.x2;
                    float f24222 = this.n0;
                    if (z4) {
                    }
                    this.n0 = Utilities.i(f24222, 1.0f, 0.0f);
                    return z5;
                }
            }
        } else {
            boolean a0 = a0();
            this.C0 = a0;
            if (a0 || this.q1 != 0.0f) {
                int M16 = (int) (this.v0.F.bottom - hl.M((this.s2 || qia.l1) ? 6.0f : 8.0f));
                boolean z12 = xd6.a0;
                sf3 sf3Var4 = this.v0;
                if (z12) {
                    float f25 = sf3Var4.F.left;
                    if (!this.s2 && !qia.l1) {
                        f8 = 6.0f;
                    }
                    M12 = f25 + hl.M(f8);
                } else {
                    float f26 = sf3Var4.F.right;
                    if (!this.s2 && !qia.l1) {
                        f8 = 6.0f;
                    }
                    M12 = f26 - hl.M(f8);
                }
                int i15 = (int) M12;
                xrb.s0.setColor(xrb.v0(xrb.d6, this.K4));
                float f27 = i15;
                float f28 = M16;
                canvas.drawCircle(f27, f28, hl.M(7.0f) * this.q1, xrb.s0);
                xrb.s0.setColor(xrb.v0(xrb.T8, this.K4));
                canvas.drawCircle(f27, f28, hl.M(5.0f) * this.q1, xrb.s0);
                float f29 = this.q1;
                if (a0) {
                    if (f29 < 1.0f) {
                        float f30 = f29 + 0.10666667f;
                        this.q1 = f30;
                        if (f30 > 1.0f) {
                            this.q1 = 1.0f;
                        }
                        z6 = true;
                    }
                } else if (f29 > 0.0f) {
                    float f31 = f29 - 0.10666667f;
                    this.q1 = f31;
                    if (f31 < 0.0f) {
                        this.q1 = 0.0f;
                    }
                    z6 = true;
                }
            }
        }
        f = 0.10666667f;
        z2 = true;
        z4 = this.x2;
        float f242222 = this.n0;
        if (z4) {
        }
        this.n0 = Utilities.i(f242222, 1.0f, 0.0f);
        return z5;
    }

    public final void K(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        if (f != 0.0f || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                jf0.s(this.W2, this.X2, xrb.W0);
                if (f != 1.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, xrb.W0.getBounds().centerX(), xrb.V0.getBounds().centerY());
                    xrb.W0.setAlpha((int) (f * 255.0f));
                }
                xrb.W0.draw(canvas);
                if (f != 1.0f) {
                    canvas.restore();
                    xrb.W0.setAlpha(lq7.d4);
                }
                invalidate();
                return;
            }
            if (z3) {
                if (!z2) {
                    jf0.s(this.V2, this.X2, xrb.S0);
                    if (f != 1.0f) {
                        canvas.save();
                        canvas.scale(f2, f2, xrb.S0.getBounds().centerX(), xrb.V0.getBounds().centerY());
                        xrb.S0.setAlpha((int) (f * 255.0f));
                    }
                    xrb.S0.draw(canvas);
                    if (f != 1.0f) {
                        canvas.restore();
                        xrb.S0.setAlpha(lq7.d4);
                        return;
                    }
                    return;
                }
                jf0.s(this.Y2, this.X2, xrb.V0);
                if (z4) {
                    canvas.save();
                    canvas.scale(f2, f2, xrb.V0.getBounds().centerX(), xrb.V0.getBounds().centerY());
                    xrb.V0.setAlpha((int) (255.0f * f));
                } else if (f != 0.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, xrb.V0.getBounds().centerX(), xrb.V0.getBounds().centerY());
                    int i = (int) (255.0f * f);
                    xrb.V0.setAlpha(i);
                    xrb.U0.setAlpha(i);
                }
                xrb.V0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    canvas.save();
                    canvas.translate((1.0f - f) * hl.M(4.0f), 0.0f);
                }
                jf0.s(this.U2, this.X2, xrb.U0);
                xrb.U0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    xrb.V0.setAlpha(lq7.d4);
                } else if (f != 0.0f) {
                    canvas.restore();
                    xrb.V0.setAlpha(lq7.d4);
                    xrb.U0.setAlpha(lq7.d4);
                }
            }
        }
    }

    public final void L(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
        float f2;
        Paint paint;
        boolean z3;
        RectF rectF;
        RectF rectF2;
        boolean z4 = Z() || Y();
        if (!(this.H3 && this.M3) && this.W3 == 1.0f) {
            return;
        }
        float f3 = (this.T0 != 0 || this.U0) ? this.W3 : 1.0f - this.W3;
        int i4 = lq7.d4;
        if (z2) {
            if (this.U == null) {
                Paint paint2 = new Paint();
                this.U = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                this.U.setStrokeWidth(hl.M(2.0f));
                this.U.setStrokeJoin(Paint.Join.ROUND);
                this.U.setStrokeCap(Paint.Cap.ROUND);
            }
            f2 = 1.0f;
            this.U.setColor(fn2.f(Color.alpha(r14) / 255.0f, xrb.w0(null, xrb.d6, false), fn2.o(xrb.w0(null, xrb.s9, false), lq7.d4)));
        } else {
            f2 = 1.0f;
        }
        if (this.Q && this.O.read_inbox_max_id == 0) {
            paint = this.T;
            if (paint == null) {
                paint = new Paint();
                this.T = paint;
            }
            int v0 = xrb.v0(z ? xrb.Vk : xrb.Uk, this.K4);
            paint.setColor(v0);
            xrb.L0.setColor(v0);
            i4 = z ? 30 : 40;
            z3 = true;
        } else {
            paint = (z || this.K0 != 0) ? xrb.x0 : xrb.v0;
            z3 = false;
        }
        StaticLayout staticLayout = this.Z3;
        RectF rectF3 = this.s4;
        if (staticLayout == null || this.T0 == 0) {
            if (this.T0 != 0) {
                staticLayout = this.Y3;
            }
            paint.setAlpha((int) ((f2 - this.y3) * i4));
            xrb.L0.setAlpha((int) ((f2 - this.y3) * 255.0f));
            float f4 = i;
            rectF3.set(i2, f4, hl.M(12.666f) + this.P3 + i2, hl.M(20.666f) + i);
            int save = canvas.save();
            if (f != f2) {
                canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
            }
            if (f3 != f2) {
                canvas.scale(f3, f3, rectF3.centerX(), rectF3.centerY());
            }
            if (z4) {
                if (this.u4 == null || (rectF = this.v4) == null || !rectF.equals(rectF3)) {
                    RectF rectF4 = this.v4;
                    if (rectF4 == null) {
                        this.v4 = new RectF(rectF3);
                    } else {
                        rectF4.set(rectF3);
                    }
                    Path path = this.u4;
                    if (path == null) {
                        path = new Path();
                        this.u4 = path;
                    }
                    vyd.a(path, this.v4, hl.M(10.33f));
                }
                canvas.drawPath(this.u4, paint);
                if (z2) {
                    canvas.drawPath(this.u4, this.U);
                }
            } else {
                canvas.drawRoundRect(rectF3, hl.M(11.5f), hl.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, hl.M(11.5f), hl.M(11.5f), this.U);
                }
            }
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(hl.M(6.333f) + i2, hl.O(3.0f) + f4);
                staticLayout.draw(canvas);
                canvas.restore();
            }
            canvas.restoreToCount(save);
        } else {
            paint.setAlpha((int) ((f2 - this.y3) * i4));
            xrb.L0.setAlpha((int) ((f2 - this.y3) * 255.0f));
            float f5 = f3 * 2.0f;
            float f6 = f5 > f2 ? f2 : f5;
            float f7 = f2 - f6;
            float f8 = (i3 * f7) + (i2 * f6);
            float f9 = i;
            rectF3.set(f8, f9, (this.Q3 * f7) + (this.P3 * f6) + f8 + hl.M(12.666f), hl.M(20.666f) + i);
            float interpolation = ((f3 <= 0.5f ? v43.g.getInterpolation(f5) : v43.i.getInterpolation(f2 - ((f3 - 0.5f) * 2.0f))) * 0.1f) + f2;
            canvas.save();
            float f10 = interpolation * f;
            canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
            if (z4) {
                if (this.u4 == null || (rectF2 = this.v4) == null || !rectF2.equals(rectF3)) {
                    RectF rectF5 = this.v4;
                    if (rectF5 == null) {
                        this.v4 = new RectF(rectF3);
                    } else {
                        rectF5.set(rectF3);
                    }
                    Path path2 = this.u4;
                    if (path2 == null) {
                        path2 = new Path();
                        this.u4 = path2;
                    }
                    vyd.a(path2, this.v4, hl.M(10.33f));
                }
                canvas.drawPath(this.u4, paint);
                if (z2) {
                    canvas.drawPath(this.u4, this.U);
                }
            } else {
                canvas.drawRoundRect(rectF3, hl.M(11.5f), hl.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, hl.M(11.5f), hl.M(11.5f), this.U);
                }
            }
            if (this.a4 != null) {
                canvas.save();
                canvas.translate(hl.O(6.333f) + f8, hl.O(3.0f) + f9);
                this.a4.draw(canvas);
                canvas.restore();
            }
            int alpha = xrb.L0.getAlpha();
            float f11 = alpha;
            xrb.L0.setAlpha((int) (f11 * f6));
            if (this.b4 != null) {
                canvas.save();
                canvas.translate(hl.O(6.333f) + f8, hl.O(3.0f) + ((this.S3 ? hl.M(17.0f) : -hl.M(17.0f)) * f7) + f9);
                this.b4.draw(canvas);
                canvas.restore();
            } else if (this.Y3 != null) {
                canvas.save();
                canvas.translate(hl.O(6.333f) + f8, hl.O(3.0f) + ((this.S3 ? hl.M(17.0f) : -hl.M(17.0f)) * f7) + f9);
                this.Y3.draw(canvas);
                canvas.restore();
            }
            if (this.Z3 != null) {
                xrb.L0.setAlpha((int) (f11 * f7));
                canvas.save();
                canvas.translate(hl.O(6.333f) + f8, hl.O(3.0f) + ((this.S3 ? -hl.M(17.0f) : hl.M(17.0f)) * f6) + f9);
                this.Z3.draw(canvas);
                canvas.restore();
            }
            xrb.L0.setAlpha(alpha);
            canvas.restore();
        }
        if (z3) {
            xrb.L0.setColor(xrb.w0(null, xrb.W8, false));
        }
    }

    public boolean N() {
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
    public final CharSequence O() {
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.User X1;
        String M02;
        int i = this.G0;
        ef7 s1 = ef7.s1(i);
        ArrayList W0 = s1.W0(this.K0);
        this.N0 = W0.size();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = W0.size();
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i2);
            if (!s1.y2(dialog.id)) {
                boolean B = ig3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = ig3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        M0 = s1.M0(Long.valueOf(-j2));
                        user = null;
                        if (M0 == null) {
                            M02 = M0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M02 = jfc.z(user) ? xd6.M0(2131749074, null) : hl.V(wv2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M02.length() + length;
                        spannableStringBuilder.append((CharSequence) M02);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new xbc(hl.o(), xrb.v0(xrb.Y8, this.K4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        X1 = s1.X1(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat a1 = s1.a1(Integer.valueOf((int) (j & 4294967295L)));
                    X1 = a1 != null ? s1.X1(Long.valueOf(a1.user_id)) : null;
                }
                user = X1;
                M0 = null;
                if (M0 == null) {
                }
                if (spannableStringBuilder.length() > 0) {
                }
                int length3 = spannableStringBuilder.length();
                int length22 = M02.length() + length3;
                spannableStringBuilder.append((CharSequence) M02);
                if (dialog.unread_count > 0) {
                }
                if (spannableStringBuilder.length() <= 150) {
                }
            }
        }
        if (ef7.s1(i).e0.C(true) > 0) {
            int max = Math.max(1, ef7.s1(i).e0.C(true));
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append(", ");
            }
            spannableStringBuilder.append(xd6.G(max, "Stories", new Object[0]));
        }
        return bw3.m(spannableStringBuilder, xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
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
    public final CharSequence P() {
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.User X1;
        String M02;
        ef7 s1 = ef7.s1(this.G0);
        ArrayList arrayList = (ArrayList) s1.x.f(-this.I0);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!s1.y2(dialog.id)) {
                boolean B = ig3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = ig3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        M0 = s1.M0(Long.valueOf(-j2));
                        user = null;
                        if (M0 == null) {
                            M02 = M0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M02 = jfc.z(user) ? xd6.M0(2131749074, null) : hl.V(wv2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M02.length() + length;
                        spannableStringBuilder.append((CharSequence) M02);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new xbc(hl.o(), xrb.v0(xrb.Y8, this.K4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        X1 = s1.X1(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat a1 = s1.a1(Integer.valueOf((int) (j & 4294967295L)));
                    X1 = a1 != null ? s1.X1(Long.valueOf(a1.user_id)) : null;
                }
                user = X1;
                M0 = null;
                if (M0 == null) {
                }
                if (spannableStringBuilder.length() > 0) {
                }
                int length3 = spannableStringBuilder.length();
                int length22 = M02.length() + length3;
                spannableStringBuilder.append((CharSequence) M02);
                if (dialog.unread_count > 0) {
                }
                if (spannableStringBuilder.length() <= 150) {
                }
            }
        }
        return bw3.m(spannableStringBuilder, xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
    }

    public final CharSequence R() {
        zf3 zf3Var = this.O4;
        if (zf3Var == null) {
            zf3Var = new zf3(this);
            this.O4 = zf3Var;
        }
        zf3Var.a(this.G0, this.g1, this.h2);
        this.O4.getClass();
        zf3 zf3Var2 = this.O4;
        this.N4 = zf3Var2.c;
        this.g0 = zf3Var2.d;
        return zf3Var2.g;
    }

    public final ColorFilter S(int i, int i2) {
        ColorFilter[] colorFilterArr = this.Y4;
        if (colorFilterArr == null) {
            this.Z4 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.Y4 = colorFilterArr;
        }
        if (i2 != this.Z4[i] || colorFilterArr[i] == null) {
            this.Z4[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.Y4[i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [ag3, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.text.Spannable, android.text.SpannableString, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence] */
    public final SpannableStringBuilder T(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence K2;
        TLRPC.Message message;
        CharSequence charSequence2;
        String G;
        CharSequence charSequence3;
        SpannableStringBuilder valueOf;
        a77 captionMessage = getCaptionMessage();
        a77 a77Var = this.g1;
        CharSequence charSequence4 = a77Var != null ? a77Var.v : null;
        this.f0 = true;
        if (!TextUtils.isEmpty(str)) {
            return Q(i, str, charSequence);
        }
        a77 a77Var2 = this.g1;
        TLRPC.Message message2 = a77Var2.k;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence5 = a77Var2.w;
            if (charSequence5 == null || ((message2.action instanceof TLRPC.TL_messageActionTopicCreate) && this.Q)) {
                charSequence5 = a77Var2.v;
            }
            if (a77.D4(a77Var2)) {
                valueOf = Q(i, charSequence5, charSequence);
                if (this.g1.i2[0] instanceof rp4) {
                    int i2 = this.G0;
                    TLRPC.TL_forumTopic f = ef7.s1(i2).h4.f(-a77.B0(this.g1.k), a77.b2(i2, this.g1.k, true, false));
                    if (f != null) {
                        ((rp4) this.g1.i2[0]).b(f.icon_color);
                    }
                }
            } else {
                this.f0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence5);
            }
            if (z) {
                y(valueOf);
            }
            return valueOf;
        }
        if (captionMessage != null && (charSequence3 = captionMessage.z) != null) {
            String charSequence6 = charSequence3.toString();
            String str2 = !this.W ? "" : a77.K4(captionMessage.k) ? "📹 " : a77.Q4(captionMessage.k) ? "🎤 " : captionMessage.I3() ? "🎧 " : a77.R3(captionMessage.k) ? "🖼 " : "📎 ";
            if (captionMessage.r2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.c2;
                int measuredWidth = getMeasuredWidth() - hl.M(this.J + 47);
                if (this.a0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.b0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.b0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.b2) {
                    charSequence7 = hl.R(charSequence7, (String) captionMessage.a2.get(0), measuredWidth, this.b0);
                }
                return new SpannableStringBuilder(str2).append(charSequence7);
            }
            int length = charSequence6.length();
            CharSequence charSequence8 = charSequence6;
            if (length > 150) {
                charSequence8 = charSequence6.subSequence(0, lq7.f2);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.T5();
            qu6.h(captionMessage.k.entities, charSequence8, spannableString, lq7.m4);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.b0;
                qu6.a(textPaint != null ? textPaint.getFontMetricsInt() : null, spannableString, arrayList);
            }
            CharSequence append = new SpannableStringBuilder(str2).append(hl.K2(spannableString));
            if (z) {
                append = y(append);
            }
            return Q(i, append, charSequence);
        }
        TL_iv.RichMessage richMessage = message2.rich_message;
        trb trbVar = this.K4;
        if (richMessage != null) {
            boolean O2 = richMessage.blocks.size() == 1 ? a77.O2(this.g1.k.rich_message.blocks.get(0)) : false;
            SpannableStringBuilder Q = Q(i, this.g1.v, charSequence);
            if (O2 && !Z()) {
                try {
                    Q.setSpan(new kp4(xrb.p9, trbVar), this.a0 ? charSequence.length() + 2 : 0, Q.length(), 33);
                    return Q;
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
            return Q;
        }
        if (message2.media == null || a77Var2.F3()) {
            a77 a77Var3 = this.g1;
            String str3 = a77Var3.k.message;
            if (str3 == null) {
                return new SpannableStringBuilder();
            }
            if (a77Var3.r2()) {
                CharSequence charSequence9 = this.g1.c2;
                K2 = str3;
                if (charSequence9 != null) {
                    K2 = charSequence9;
                }
                int measuredWidth2 = getMeasuredWidth() - hl.M(this.J + 33);
                if (this.a0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth2 = (int) (measuredWidth2 - this.b0.measureText(charSequence.toString()));
                    }
                    measuredWidth2 = (int) (measuredWidth2 - this.b0.measureText(": "));
                }
                if (measuredWidth2 > 0) {
                    K2 = hl.R(K2, (String) this.g1.a2.get(0), measuredWidth2, this.b0);
                }
            } else {
                int length2 = str3.length();
                CharSequence charSequence10 = str3;
                if (length2 > 150) {
                    charSequence10 = str3.subSequence(0, lq7.f2);
                }
                K2 = hl.K2(charSequence10);
            }
            ?? spannableString2 = new SpannableString(K2);
            a77 a77Var4 = this.g1;
            if (a77Var4 != null) {
                a77Var4.T5();
            }
            a77 a77Var5 = this.g1;
            Pattern pattern = qu6.U1;
            qu6.h(a77Var5.k.entities, a77Var5.v, spannableString2, lq7.m4);
            a77 a77Var6 = this.g1;
            if (a77Var6 != null && (message = a77Var6.k) != null) {
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                TextPaint textPaint2 = this.b0;
                qu6.a(textPaint2 != null ? textPaint2.getFontMetricsInt() : null, spannableString2, arrayList2);
            }
            if (z) {
                spannableString2 = y(spannableString2);
            }
            return Q(i, spannableString2, charSequence);
        }
        this.b0 = xrb.G0[this.F0 ? 1 : 0];
        int i3 = xrb.o9;
        a77 a77Var7 = this.g1;
        TLRPC.MessageMedia messageMedia = a77Var7.k.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
            if (tL_textWithEntities == null || tL_textWithEntities.entities == null) {
                charSequence2 = hg3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities.text, true);
            } else {
                SpannableString spannableString3 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                qu6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString3, -1);
                qu6.a(xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString3, tL_messageMediaPoll.poll.question.entities);
                charSequence2 = hg3.a(R.drawable.dialog_media_poll_20, spannableString3, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
            if (tL_textWithEntities3 == null || tL_textWithEntities3.entities == null) {
                charSequence2 = hg3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities3.text, true);
            } else {
                SpannableString spannableString4 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                qu6.h(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString4, -1);
                qu6.a(xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString4, tL_messageMediaToDo.todo.title.entities);
                charSequence2 = hg3.a(R.drawable.dialog_media_checklist_20, spannableString4, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            charSequence2 = hg3.a(R.drawable.dialog_media_game_20, messageMedia.game.title, true);
        } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            charSequence2 = messageMedia.title;
        } else if (a77Var7.D == 14) {
            charSequence2 = b00.j("🎧 \u2068", a77Var7.w1(true), " - ", this.g1.y1(true), "\u2069");
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
            charSequence2 = h3b.S0(xd6.a0(null, null, 2131753934, this.T1 ? size > 1 ? xd6.G(size, "Media", new Object[0]) : xd6.M0(2131753918, null) : size > 1 ? xd6.G(size, "Photos", new Object[0]) : xd6.M0(2131753933, null)));
            i3 = xrb.p9;
        } else if (this.S1 > 1) {
            boolean z2 = this.T1;
            ArrayList arrayList3 = this.h1;
            if (z2) {
                G = xd6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]);
            } else {
                G = xd6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
            }
            charSequence2 = G;
            i3 = xrb.p9;
        } else {
            charSequence2 = charSequence4.toString();
            i3 = xrb.p9;
        }
        if (charSequence2 instanceof String) {
            charSequence2 = ((String) charSequence2).replace('\n', ' ');
        }
        if (z) {
            charSequence2 = y(charSequence2);
        }
        SpannableStringBuilder Q2 = Q(i, charSequence2, charSequence);
        if (!Z()) {
            try {
                Q2.setSpan(new kp4(i3, trbVar), this.a0 ? charSequence.length() + 2 : 0, Q2.length(), 33);
                return Q2;
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
        }
        return Q2;
    }

    public final boolean U() {
        a3d a3dVar = this.u0;
        return (a3dVar == null || ((ArrayList) a3dVar.d).isEmpty()) ? false : true;
    }

    public final boolean V() {
        if (gd2.Y(this.h2)) {
            return !this.f1;
        }
        if (this.Q) {
            return this.b1;
        }
        TLRPC.Chat chat = this.h2;
        return (chat != null && chat.forum && this.O == null) ? !this.e1 : this.a1;
    }

    public final boolean W() {
        return this.K0 > 0;
    }

    public final boolean Y() {
        return this.K0 != 0;
    }

    public boolean Z() {
        TLRPC.Chat chat;
        if (W() || this.Q0 || (chat = this.h2) == null) {
            return false;
        }
        if (!chat.forum) {
            if (!gd2.p0(chat)) {
                return false;
            }
            if (!gd2.A(this.G0, this.h2, 24)) {
                return false;
            }
        }
        return !this.Q;
    }

    public final boolean a0() {
        TLRPC.User user;
        if (Z() || this.v0.w || (user = this.g2) == null || user.self) {
            return false;
        }
        TLRPC.UserStatus userStatus = user.status;
        int i = this.G0;
        if (userStatus != null && userStatus.expires <= 0 && ef7.s1(i).a0.containsKey(Long.valueOf(this.g2.id))) {
            return true;
        }
        TLRPC.UserStatus userStatus2 = this.g2.status;
        return userStatus2 != null && userStatus2.expires > ConnectionsManager.getInstance(i).getCurrentTime();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Y8));
        hashSet.add(Integer.valueOf(xrb.i9));
        hashSet.add(Integer.valueOf(xrb.g9));
        hashSet.add(Integer.valueOf(xrb.o9));
        hashSet.add(Integer.valueOf(xrb.X8));
        hashSet.add(Integer.valueOf(xrb.j9));
        hashSet.add(Integer.valueOf(xrb.p9));
        hashSet.add(Integer.valueOf(xrb.k9));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.d6));
        hashSet.add(Integer.valueOf(xrb.k7));
        hashSet.add(Integer.valueOf(xrb.d9));
        hashSet.add(Integer.valueOf(xrb.c9));
        hashSet.add(Integer.valueOf(xrb.Y5));
        hashSet.add(Integer.valueOf(xrb.s9));
        hashSet.add(Integer.valueOf(xrb.Z8));
        hashSet.add(Integer.valueOf(xrb.n9));
        hashSet.add(Integer.valueOf(xrb.m9));
        hashSet.add(Integer.valueOf(xrb.l9));
        hashSet.add(Integer.valueOf(xrb.h9));
        hashSet.add(Integer.valueOf(xrb.z9));
        hashSet.add(Integer.valueOf(xrb.Fi));
        hashSet.add(Integer.valueOf(xrb.Ji));
        hashSet.add(Integer.valueOf(xrb.V8));
        hashSet.add(Integer.valueOf(xrb.U8));
        hashSet.add(Integer.valueOf(xrb.Ck));
        hashSet.add(Integer.valueOf(xrb.Dk));
        hashSet.add(Integer.valueOf(xrb.T8));
        hashSet.add(Integer.valueOf(xrb.Vk));
        hashSet.add(Integer.valueOf(xrb.Uk));
        hashSet.add(Integer.valueOf(xrb.W8));
    }

    public final boolean b0(float f) {
        return !xd6.a0 ? f >= 0.0f && f < ((float) hl.M(60.0f)) : f >= ((float) (getMeasuredWidth() - hl.M(60.0f))) && f < ((float) getMeasuredWidth());
    }

    public final void c0(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.z3 == z) {
            if (getIsPinned()) {
                return;
            }
            this.z3 = false;
        } else {
            this.z3 = z;
            if (z2) {
                this.y3 = z ? 0.0f : 1.0f;
            } else {
                this.y3 = z ? 1.0f : 0.0f;
            }
            invalidate();
        }
    }

    public final void d0() {
        boolean z = qia.m1;
        this.n1 = z;
        float f = z ? 0.0f : 1.0f;
        this.E1 = f;
        this.b2.o = f;
        this.u1 = 0.0f;
        this.y1 = false;
        this.y3 = (getIsPinned() && this.z3) ? 1.0f : 0.0f;
        this.x3 = true;
        this.p1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        ul ulVar = this.o4;
        if (ulVar != null && this.x3) {
            ulVar.a();
        }
        ul ulVar2 = this.p4;
        if (ulVar2 == null || !this.x3) {
            return;
        }
        ulVar2.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.Q && !this.G && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.v0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(boolean z, boolean z2) {
        if (this.r2 == null) {
            if (!z) {
                return;
            }
            za zaVar = new za(this, getContext(), this.K4, (byte) 1);
            this.r2 = zaVar;
            zaVar.b(-1, xrb.d6, xrb.k7);
            this.r2.setDrawUnchecked(false);
            this.r2.setDrawBackgroundAsArc(3);
            addView(this.r2);
        }
        this.r2.a(z, z2);
        F();
    }

    public final void f0(long j, a77 a77Var, int i, boolean z, boolean z2) {
        if (this.I0 != j) {
            this.y4 = -1;
        }
        this.I0 = j;
        this.C4 = System.currentTimeMillis();
        this.g1 = a77Var;
        this.v2 = z;
        this.O0 = false;
        this.S0 = i;
        if (a77Var != null) {
            int i2 = a77Var.k.edit_date;
        }
        this.T0 = 0;
        this.U0 = false;
        this.m1 = a77Var != null ? a77Var.e1() : 0;
        this.V0 = 0;
        this.W0 = 0;
        this.X0 = 0;
        this.Y0 = a77Var != null && a77Var.E4();
        a77 a77Var2 = this.g1;
        if (a77Var2 != null) {
            this.Z0 = a77Var2.k.send_state;
        }
        k0(0, z2);
    }

    public final void g0(TLRPC.Dialog dialog, int i, int i2) {
        if (this.I0 != dialog.id) {
            ValueAnimator valueAnimator = this.B4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.B4.cancel();
            }
            this.A4 = false;
            this.y4 = -1;
        }
        this.I0 = dialog.id;
        this.C4 = System.currentTimeMillis();
        this.O0 = true;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            this.L0 = dialog.community_id;
        } else {
            this.L0 = 0L;
        }
        if (dialog instanceof TLRPC.TL_dialogFolder) {
            this.K0 = ((TLRPC.TL_dialogFolder) dialog).folder.id;
            v19 v19Var = this.f2;
            if (v19Var != null) {
                v19Var.H = this;
                v19Var.h();
            }
        } else {
            this.K0 = 0;
        }
        this.k1 = i;
        boolean z = i == 3;
        Runnable runnable = this.a5;
        if (z != (runnable != null)) {
            if (z) {
                this.a5 = lq7.f(this.G0).h(this, lq7.j3, new i7d(this, (byte) 1));
            } else if (runnable != null) {
                runnable.run();
                this.a5 = null;
            }
        }
        if (this.u0 == null) {
            this.u0 = new a3d(this);
        }
        this.l1 = i2;
        this.m1 = 0;
        if (k0(0, false)) {
            requestLayout();
        }
        E();
        D();
        C();
        F();
    }

    public float getClipProgress() {
        return this.u1;
    }

    public int getCurrentDialogFolderId() {
        return this.K0;
    }

    public long getDialogId() {
        return this.I0;
    }

    public boolean getHasUnread() {
        return this.T0 != 0 || this.U0;
    }

    public boolean getIsMuted() {
        return this.a1;
    }

    public boolean getIsPinned() {
        return this.B3 || this.C3;
    }

    public a77 getMessage() {
        return this.g1;
    }

    public int getMessageId() {
        return this.m1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r2 != r9) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getMessageNameString() {
        TLRPC.Chat M0;
        TLRPC.User user;
        String str;
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        String str2;
        a77 a77Var;
        TLRPC.Message message2;
        TLRPC.User X1;
        a77 a77Var2;
        TLRPC.Message message3;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Message message4;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        TLRPC.MessageFwdHeader messageFwdHeader4;
        a77 a77Var3 = this.g1;
        if (a77Var3 != null) {
            long Z0 = a77Var3.Z0();
            int i = this.G0;
            long e = wec.h(i).e();
            if (!this.s0 && this.I0 == e) {
                long P1 = this.g1.P1();
                if (P1 != e) {
                    if (P1 != 2666000) {
                        TLRPC.Message message5 = this.g1.k;
                        if (message5 != null && (messageFwdHeader4 = message5.fwd_from) != null) {
                            long n = ig3.n(messageFwdHeader4.saved_from_id);
                            if (n == 0) {
                                n = ig3.n(this.g1.k.fwd_from.from_id);
                            }
                            if (n > 0) {
                            }
                        }
                        Z0 = P1;
                    }
                }
            }
            if (this.s0 && (message4 = this.g1.k) != null && (messageFwdHeader3 = message4.fwd_from) != null) {
                Z0 = ig3.n(messageFwdHeader3.saved_from_id);
                if (Z0 == 0) {
                    Z0 = ig3.n(this.g1.k.fwd_from.from_id);
                }
            }
            if (ig3.D(Z0)) {
                user = ef7.s1(i).X1(Long.valueOf(Z0));
                M0 = null;
            } else {
                M0 = ef7.s1(i).M0(Long.valueOf(-Z0));
                user = null;
            }
            long j = this.I0;
            if (j != e) {
                if (j == 489000 && (a77Var2 = this.g1) != null && (message3 = a77Var2.k) != null && (messageFwdHeader2 = message3.fwd_from) != null) {
                    String str3 = messageFwdHeader2.from_name;
                    if (str3 != null) {
                        return hl.V(str3);
                    }
                    long n2 = ig3.n(messageFwdHeader2.from_id);
                    if (ig3.D(n2)) {
                        return jfc.r(ef7.s1(i).X1(Long.valueOf(n2)));
                    }
                    TLRPC.Chat M02 = ef7.s1(i).M0(Long.valueOf(-n2));
                    return M02 == null ? "" : M02.title;
                }
                if (this.g1.O3() && user != null) {
                    return xd6.M0(2131750456, null);
                }
                if (!this.s0 && (a77Var = this.g1) != null && (message2 = a77Var.k) != null && (message2.from_id instanceof TLRPC.TL_peerUser) && (X1 = ef7.s1(i).X1(Long.valueOf(this.g1.k.from_id.user_id))) != null) {
                    return hl.V(jfc.k(X1, true).replace("\n", ""));
                }
                a77 a77Var4 = this.g1;
                return (a77Var4 == null || (message = a77Var4.k) == null || (messageFwdHeader = message.fwd_from) == null || (str2 = messageFwdHeader.from_name) == null) ? user != null ? (this.s2 || qia.l1) ? jfc.z(user) ? xd6.M0(2131749074, null) : hl.V(wv2.m(0, user.first_name, user.last_name).replace("\n", "")) : hl.V(jfc.k(user, true).replace("\n", "")) : (M0 == null || (str = M0.title) == null) ? "DELETED" : hl.V(str.replace("\n", "")) : hl.V(str2);
            }
            if (user != null) {
                return hl.V(jfc.k(user, true).replace("\n", ""));
            }
            if (M0 != null) {
                return hl.V(M0.title.replace("\n", ""));
            }
        }
        return null;
    }

    public long getStarsPrice() {
        return this.q2;
    }

    @Override // android.view.View
    public float getTranslationX() {
        return this.x1;
    }

    public final void h0(TLRPC.TL_forumTopic tL_forumTopic, long j, a77 a77Var, boolean z, boolean z2) {
        v19 v19Var;
        this.O = tL_forumTopic;
        this.Q = tL_forumTopic != null;
        if (this.I0 != j) {
            this.y4 = -1;
        }
        Drawable drawable = a77Var.i2[0];
        if (drawable instanceof rp4) {
            ((rp4) drawable).b(tL_forumTopic.icon_color);
        }
        this.I0 = j;
        this.C4 = System.currentTimeMillis();
        this.g1 = a77Var;
        this.O0 = false;
        this.h0 = z;
        this.S0 = a77Var.k.date;
        this.U0 = false;
        this.m1 = a77Var.e1();
        this.Y0 = a77Var.E4();
        a77 a77Var2 = this.g1;
        if (a77Var2 != null) {
            this.Z0 = a77Var2.k.send_state;
        }
        if (!z2) {
            this.y4 = -1;
        }
        if (tL_forumTopic != null) {
            this.h1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.O;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (v19Var = this.f2) != null) {
            v19Var.H = this;
            v19Var.h();
        }
        k0(0, z2);
    }

    public final void i0(int i, a77 a77Var) {
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = a77Var.p0;
        TLObject tLObject = a77Var.n0;
        if (a77Var.x4()) {
            TL_stories.StoryItem storyItem = a77Var.k.media.storyItem;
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
        TLRPC.PhotoSize R = zc4.R(arrayList);
        if (R == null) {
            R = zc4.x(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize x = zc4.x(arrayList, hl.Z0(false), false, null, true);
        TLRPC.PhotoSize photoSize = R != x ? x : null;
        if (photoSize == null || !yq3.q(this.G0).d(a77Var)) {
            photoSize = R;
        }
        if (R != null) {
            this.T1 = this.T1 || a77.K4(a77Var.k) || a77Var.g4();
            int i2 = this.S1;
            if (i2 < 3) {
                this.S1 = i2 + 1;
                this.X1[i] = (a77.K4(a77Var.k) || a77Var.g4()) && !a77Var.t2();
                this.Y1[i] = a77Var.t2();
                int i3 = (a77Var.D != 1 || photoSize == null) ? 0 : photoSize.size;
                String str = a77Var.t2() ? "5_5_b" : "20_20";
                ImageReceiver[] imageReceiverArr = this.W1;
                imageReceiverArr[i].Z(mp5.f(photoSize, tLObject), str, mp5.f(R, tLObject), str, null, i3, null, a77Var, 0);
                imageReceiverArr[i].q0(hl.M(a77Var.g4() ? 18.0f : 2.0f));
                this.W = false;
            }
        }
    }

    @Override // jf0, android.view.View
    public final void invalidate() {
        if (jgb.x1) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable == this.z1 || drawable == xrb.u1) {
            invalidate(drawable.getBounds());
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void j0() {
        v19 v19Var = this.f2;
        if (v19Var != null) {
            if (this.Q) {
                v19Var.K = hl.M(24.0f);
                this.f2.L = hl.M(24.0f);
                this.f2.M = 0.0f;
            } else {
                sf3 sf3Var = this.v0;
                RectF rectF = sf3Var.F;
                RectF rectF2 = sf3Var.F;
                v19Var.K = rectF.centerY();
                this.f2.L = rectF2.centerX();
                this.f2.M = rectF2.width() / 2.0f;
                if (!ef7.s1(this.G0).O1().h.isEmpty()) {
                    this.f2.M -= hl.O(3.5f);
                }
                v19 v19Var2 = this.f2;
                this.Z1.q();
                v19Var2.getClass();
            }
            v19 v19Var3 = this.f2;
            if (v19Var3.E || v19Var3.I == null) {
                return;
            }
            AnimatorSet animatorSet = v19Var3.B;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                v19Var3.B.cancel();
            }
            v19Var3.E = true;
            v19Var3.F = true;
            v19Var3.D = 0.0f;
            v19Var3.I.getTranslationY();
            Typeface typeface = hl.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new t19(v19Var3, (byte) 3));
            ofFloat.setInterpolator(v43.h);
            ofFloat.setDuration(250L);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new t19(v19Var3, (byte) 4));
            v43 v43Var = v43.j;
            ofFloat2.setInterpolator(v43Var);
            ofFloat2.setDuration(150L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new t19(v19Var3, (byte) 5));
            ofFloat3.setInterpolator(v43Var);
            ofFloat3.setDuration(135L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            v19Var3.B = animatorSet2;
            animatorSet2.addListener(new sb8(v19Var3, (byte) 24));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3);
            animatorSet3.setStartDelay(180L);
            v19Var3.B.playTogether(ofFloat, animatorSet3);
            v19Var3.B.start();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:252:0x0526, code lost:
    
        if (gd2.A(r6, r5, 24) != false) goto L276;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0aa4  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0aa6  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0ab2  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0abe  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0b2a  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0b2c  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0ac0  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0ab4  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b7  */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k0(int i, boolean z) {
        boolean z2;
        int i2;
        rb0 rb0Var;
        int i3;
        boolean z3;
        boolean z4;
        int i4;
        ImageReceiver imageReceiver;
        boolean z5;
        boolean z6;
        boolean z7;
        int i5;
        boolean z8;
        int i6;
        long j;
        ImageReceiver imageReceiver2;
        int i7;
        a77 a77Var;
        float f;
        boolean z9;
        int M;
        TLRPC.User user;
        TLRPC.Chat chat;
        int i8;
        ValueAnimator valueAnimator;
        int i9;
        String str;
        TLRPC.Chat M0;
        a77 a77Var2;
        ArrayList n3;
        a77 a77Var3;
        boolean z10;
        a77 a77Var4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        HashMap hashMap;
        a77 a77Var5;
        boolean z11;
        long j2;
        boolean z12;
        int i16;
        ke7 ke7Var;
        int i17;
        ke7 ke7Var2;
        bg3 bg3Var;
        ke7 ke7Var3;
        String str2;
        a77 a77Var6;
        int i18;
        a77 a77Var7;
        ImageReceiver imageReceiver3;
        boolean Z = Z();
        boolean z13 = false;
        this.m0 = 0;
        vf3 vf3Var = this.H0;
        ImageReceiver imageReceiver4 = this.Z1;
        rb0 rb0Var2 = this.b2;
        int i19 = this.G0;
        if (vf3Var != null) {
            this.S0 = vf3Var.h;
            byte b = vf3Var.d;
            this.Y0 = b != 0;
            this.T0 = b;
            this.B3 = vf3Var.e;
            this.a1 = vf3Var.f;
            this.e1 = false;
            this.f1 = false;
            rb0Var2.j(vf3Var.c, vf3Var.a, null, null);
            if (this.G) {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.e0(null, "50_50", this.H, null, 0L);
            } else {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.e0(null, "50_50", rb0Var2, null, 0L);
            }
            int i20 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.W1;
                if (i20 >= imageReceiverArr.length) {
                    break;
                }
                imageReceiverArr[i20].g0(null);
                i20++;
            }
            this.E = false;
            this.F = false;
            imageReceiver3.q0(hl.M(26.0f));
            this.c1 = false;
            i5 = i19;
            z3 = Z;
            z7 = false;
            z8 = false;
            f = 0.0f;
        } else {
            ImageReceiver imageReceiver5 = imageReceiver4;
            int i21 = this.T0;
            boolean z14 = this.W0 != 0;
            boolean z15 = this.U0;
            this.e1 = false;
            this.f1 = false;
            this.I4 = -1;
            boolean z16 = this.O0;
            int[] iArr = p2c.w;
            if (z16) {
                boolean z17 = true;
                rb0Var = rb0Var2;
                i3 = 2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) ef7.s1(i19).R.f(this.I0);
                if (dialog != null) {
                    this.I4 = dialog.read_outbox_max_id;
                    this.m0 = dialog.ttl_period;
                    if (i == 0) {
                        this.i1 = ef7.s1(i19).v0.f(dialog.id) != null;
                        ArrayList arrayList = (ArrayList) ef7.s1(i19).S.f(dialog.id);
                        this.h1 = arrayList;
                        a77 a77Var8 = (arrayList == null || arrayList.size() <= 0) ? null : (a77) this.h1.get(0);
                        this.g1 = a77Var8;
                        this.Y0 = a77Var8 != null && a77Var8.E4();
                        TLRPC.Chat M02 = ef7.s1(i19).M0(Long.valueOf(-dialog.id));
                        if (M02 == null || !(M02.forum || (M02.monoforum && gd2.A(i19, M02, 24)))) {
                            i2 = i19;
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                this.T0 = uh7.a0(i2).M;
                                this.V0 = 0;
                                this.W0 = 0;
                                this.X0 = 0;
                            } else {
                                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                                    imageReceiver5 = imageReceiver5;
                                    oc6 Q0 = ef7.s1(i2).Q0(-dialog.id);
                                    this.T0 = Q0.a;
                                    this.V0 = Q0.b;
                                    this.W0 = Q0.c;
                                    this.X0 = Q0.d;
                                    this.f1 = Q0.e;
                                } else {
                                    imageReceiver5 = imageReceiver5;
                                    this.T0 = dialog.unread_count;
                                    this.V0 = dialog.unread_mentions_count;
                                    this.W0 = dialog.unread_reactions_count;
                                    this.X0 = dialog.unread_poll_votes_count;
                                }
                                if (gd2.p0(M02)) {
                                    this.V0 = 0;
                                }
                                this.U0 = dialog.unread_mark;
                                a77Var6 = this.g1;
                                if (a77Var6 != null) {
                                    int i22 = a77Var6.k.edit_date;
                                }
                                this.S0 = dialog.last_message_date;
                                i18 = this.k1;
                                if (i18 != 7 || i18 == 8) {
                                    ke7 ke7Var4 = ef7.s1(i2).N[this.k1 != 8 ? (char) 1 : (char) 0];
                                    this.B3 = ke7Var4 == null && ke7Var4.j.indexOfKey(dialog.id) >= 0;
                                } else {
                                    this.B3 = this.K0 == 0 && dialog.pinned;
                                }
                                a77Var7 = this.g1;
                                if (a77Var7 != null) {
                                    this.Z0 = a77Var7.k.send_state;
                                }
                            }
                        } else {
                            i2 = i19;
                            ef7.s1(i19).h4.h(M02.id);
                            this.T0 = iArr[0];
                            this.V0 = iArr[1];
                            this.W0 = iArr[2];
                            this.e1 = iArr[3] != 0;
                            this.X0 = iArr[4];
                        }
                        imageReceiver5 = imageReceiver5;
                        if (gd2.p0(M02)) {
                        }
                        this.U0 = dialog.unread_mark;
                        a77Var6 = this.g1;
                        if (a77Var6 != null) {
                        }
                        this.S0 = dialog.last_message_date;
                        i18 = this.k1;
                        if (i18 != 7) {
                        }
                        ke7 ke7Var42 = ef7.s1(i2).N[this.k1 != 8 ? (char) 1 : (char) 0];
                        this.B3 = ke7Var42 == null && ke7Var42.j.indexOfKey(dialog.id) >= 0;
                        a77Var7 = this.g1;
                        if (a77Var7 != null) {
                        }
                    } else {
                        i2 = i19;
                    }
                } else {
                    i2 = i19;
                    this.T0 = 0;
                    this.V0 = 0;
                    this.W0 = 0;
                    this.X0 = 0;
                    this.S0 = 0;
                    this.i1 = false;
                }
                z2 = z17;
                if (this.I0 != 0) {
                    int i23 = hq9.S;
                    z2 = z17;
                }
            } else {
                z2 = 1;
                i2 = i19;
                rb0Var = rb0Var2;
                i3 = 2;
                this.B3 = false;
            }
            TLRPC.TL_forumTopic tL_forumTopic = this.O;
            if (tL_forumTopic != null) {
                this.T0 = tL_forumTopic.unread_count;
                this.V0 = tL_forumTopic.unread_mentions_count;
                this.W0 = tL_forumTopic.unread_reactions_count;
                this.X0 = tL_forumTopic.unread_poll_votes_count;
            }
            if (this.k1 == i3) {
                this.B3 = false;
            }
            a3d a3dVar = this.u0;
            if (a3dVar != null) {
                boolean isEmpty = ((ArrayList) a3dVar.d).isEmpty();
                a3d a3dVar2 = this.u0;
                int i24 = this.k1;
                i4 = i21;
                long j3 = this.I0;
                ag3 ag3Var = (ag3) a3dVar2.b;
                ArrayList arrayList2 = (ArrayList) a3dVar2.c;
                ArrayList arrayList3 = (ArrayList) a3dVar2.d;
                z4 = false;
                k5 a = k5.a(i2);
                ef7 s1 = ef7.s1(i2);
                imageReceiver = imageReceiver5;
                ke7[] ke7VarArr = s1.N;
                if (s1.m4 && wec.h(a.a).p()) {
                    ArrayList arrayList4 = s1.G0;
                    if (i24 == 7) {
                        ke7Var = ke7VarArr[0];
                        i16 = 8;
                    } else {
                        i16 = 8;
                        ke7Var = i24 == 8 ? ke7VarArr[z2] : null;
                    }
                    arrayList2.clear();
                    z3 = Z;
                    if (i24 == 0 || i24 == 7 || i24 == i16) {
                        int i25 = 0;
                        while (i25 < arrayList4.size()) {
                            ke7 ke7Var5 = (ke7) arrayList4.get(i25);
                            if (ke7Var5 != null) {
                                ke7Var2 = ke7Var;
                                i17 = i25;
                                if (ke7Var5 != ke7Var2 && ke7Var5.m >= 0 && ke7Var5.a(a, j3)) {
                                    arrayList2.add(ke7Var5);
                                }
                            } else {
                                i17 = i25;
                                ke7Var2 = ke7Var;
                            }
                            i25 = i17 + 1;
                            ke7Var = ke7Var2;
                        }
                    }
                    int i26 = 0;
                    z12 = false;
                    while (i26 < arrayList3.size()) {
                        bg3 bg3Var2 = (bg3) arrayList3.get(i26);
                        int i27 = 0;
                        while (true) {
                            if (i27 >= arrayList2.size()) {
                                ke7Var3 = null;
                                break;
                            }
                            if (((ke7) arrayList2.get(i27)).a == bg3Var2.a) {
                                ke7Var3 = (ke7) arrayList2.get(i27);
                                break;
                            }
                            i27++;
                        }
                        if (ke7Var3 == null) {
                            arrayList3.remove(i26);
                            i26--;
                        } else {
                            if (ke7Var3.m != bg3Var2.b || ((str2 = ke7Var3.b) != null && bg3Var2.c != null && str2.length() != bg3Var2.c.i().length())) {
                                arrayList3.set(i26, bg3.b(ag3Var, ke7Var3));
                            }
                            i26++;
                        }
                        z12 = z2;
                        i26++;
                    }
                    for (int i28 = 0; i28 < arrayList2.size(); i28++) {
                        ke7 ke7Var6 = (ke7) arrayList2.get(i28);
                        int i29 = 0;
                        while (true) {
                            if (i29 >= arrayList3.size()) {
                                bg3Var = null;
                                break;
                            }
                            if (((bg3) arrayList3.get(i29)).a == ke7Var6.a) {
                                bg3Var = (bg3) arrayList3.get(i29);
                                break;
                            }
                            i29++;
                        }
                        if (bg3Var == null) {
                            arrayList3.add(i28, bg3.b(ag3Var, ke7Var6));
                            z12 = z2;
                        }
                    }
                    arrayList2.clear();
                } else {
                    z3 = Z;
                    boolean isEmpty2 = arrayList3.isEmpty();
                    arrayList3.clear();
                    z12 = !isEmpty2;
                }
                if (z12) {
                    z5 = isEmpty != ((ArrayList) this.u0.d).isEmpty() ? z2 : false;
                    z7 = z5;
                    z6 = z2;
                    if (i == 0) {
                        TLRPC.User user2 = this.g2;
                        if (user2 != null && !ef7.K2(user2) && !this.g2.bot && (i & 4) != 0) {
                            this.g2 = ef7.s1(i2).X1(Long.valueOf(this.g2.id));
                            if (this.C0 != a0()) {
                                z6 = z2;
                            }
                        }
                        int i30 = ef7.s5;
                        if ((524288 & i) != 0) {
                            TLRPC.User user3 = this.g2;
                            ul ulVar = this.o4;
                            if (user3 != null) {
                                TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(this.g2.id));
                                this.g2 = X1;
                                if (X1 == null || ig3.f(X1.emoji_status) == 0) {
                                    this.E2 = true;
                                    ulVar.g(mo8.d().e, z);
                                    ulVar.m(z4, z);
                                } else {
                                    this.E2 = z2;
                                    ulVar.j(ig3.f(this.g2.emoji_status), z);
                                    ulVar.m(ig3.A(this.g2.emoji_status), z);
                                }
                                j2 = ig3.c(this.g2);
                                z11 = true;
                            } else {
                                z11 = z6;
                                j2 = 0;
                            }
                            if (this.h2 != null) {
                                TLRPC.Chat M03 = ef7.s1(i2).M0(Long.valueOf(this.h2.id));
                                this.h2 = M03;
                                if (M03 == null || ig3.f(M03.emoji_status) == 0) {
                                    this.E2 = true;
                                    ulVar.g(mo8.d().e, z);
                                    ulVar.m(false, z);
                                } else {
                                    this.E2 = true;
                                    ulVar.j(ig3.f(this.h2.emoji_status), z);
                                    ulVar.m(ig3.A(this.h2.emoji_status), z);
                                }
                                j2 = ig3.c(this.h2);
                                z11 = true;
                            }
                            z10 = this.l4;
                            ul ulVar2 = this.p4;
                            if (j2 != 0) {
                                z10 = !z10;
                                ulVar2.j(j2, z);
                            } else {
                                ulVar2.g(null, z);
                            }
                            z6 = z11;
                        } else {
                            z10 = false;
                        }
                        if ((this.O0 || this.Q) && (i & 64) != 0) {
                            CharSequence C1 = ef7.s1(i2).C1(this.I0, getTopicId(), true);
                            CharSequence charSequence = this.j2;
                            if (charSequence == null ? C1 != null : !(C1 != null && charSequence.equals(C1))) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (32768 & i) != 0 && (a77Var5 = this.g1) != null && a77Var5.v != this.j1) {
                            z10 = true;
                        }
                        if (!z10 && (i & TLObject.FLAG_13) != 0 && this.h2 != null) {
                            TLRPC.Chat M04 = ef7.s1(i2).M0(Long.valueOf(this.h2.id));
                            if ((M04 != null && M04.call_active && M04.call_not_empty) != this.w2) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (i & 2) != 0) {
                            TLRPC.Chat chat2 = this.h2;
                            if (chat2 == null) {
                                i5 = i2;
                            } else if (chat2.monoforum) {
                                i5 = i2;
                            }
                            zf3 zf3Var = this.O4;
                            if (zf3Var != null && (hashMap = zf3Var.f) != null && !hashMap.isEmpty()) {
                                for (Map.Entry entry : zf3Var.f.entrySet()) {
                                    ((gc0) entry.getValue()).c(((Long) entry.getKey()).longValue());
                                }
                            }
                            z10 = true;
                            if (!z10 && (i & 1) != 0 && this.h2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 8) != 0 && this.g2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 16) != 0 && this.g2 == null) {
                                z10 = true;
                            }
                            if (!z10) {
                                a77 a77Var9 = this.g1;
                                if (a77Var9 != null && this.Y0 != a77Var9.E4()) {
                                    this.Y0 = this.g1.E4();
                                    z10 = true;
                                }
                                if (this.O0) {
                                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ef7.s1(i5).R.f(this.I0);
                                    TLRPC.Chat M05 = dialog2 == null ? null : ef7.s1(i5).M0(Long.valueOf(-dialog2.id));
                                    if (M05 == null || !(M05.forum || (M05.monoforum && gd2.A(i5, M05, 24)))) {
                                        if (dialog2 instanceof TLRPC.TL_dialogFolder) {
                                            i12 = uh7.a0(i5).M;
                                            z8 = z5;
                                        } else if (dialog2 instanceof TLRPC.TL_dialogCommunity) {
                                            oc6 Q02 = ef7.s1(i5).Q0(-dialog2.id);
                                            int i31 = Q02.a;
                                            int i32 = Q02.b;
                                            int i33 = Q02.c;
                                            z8 = z5;
                                            int i34 = Q02.d;
                                            this.f1 = Q02.e;
                                            i12 = i31;
                                            i15 = i32;
                                            i14 = i33;
                                            i13 = i34;
                                        } else {
                                            z8 = z5;
                                            if (dialog2 != null) {
                                                int i35 = dialog2.unread_count;
                                                int i36 = dialog2.unread_mentions_count;
                                                int i37 = dialog2.unread_reactions_count;
                                                i13 = dialog2.unread_poll_votes_count;
                                                i14 = i37;
                                                i15 = i36;
                                                i12 = i35;
                                            } else {
                                                i12 = 0;
                                            }
                                        }
                                        i15 = 0;
                                        i14 = 0;
                                        i13 = 0;
                                    } else {
                                        ef7.s1(i5).h4.h(M05.id);
                                        i12 = iArr[0];
                                        i15 = iArr[1];
                                        i14 = iArr[2];
                                        this.e1 = iArr[3] != 0;
                                        i13 = iArr[4];
                                        z8 = z5;
                                    }
                                    if (gd2.p0(M05)) {
                                        i15 = 0;
                                    }
                                    if (dialog2 != null && (this.T0 != i12 || this.U0 != dialog2.unread_mark || this.V0 != i15 || this.W0 != i14)) {
                                        this.T0 = i12;
                                        this.V0 = i15;
                                        this.U0 = dialog2.unread_mark;
                                        this.W0 = i14;
                                        this.X0 = i13;
                                        z10 = true;
                                    }
                                    if (!z10 && (i & TLObject.FLAG_12) != 0 && (a77Var4 = this.g1) != null) {
                                        i10 = this.Z0;
                                        i11 = a77Var4.k.send_state;
                                        if (i10 != i11) {
                                            this.Z0 = i11;
                                            z10 = true;
                                        }
                                    }
                                    if (!z10) {
                                        invalidate();
                                        return z7;
                                    }
                                }
                            }
                            z8 = z5;
                            if (!z10) {
                                i10 = this.Z0;
                                i11 = a77Var4.k.send_state;
                                if (i10 != i11) {
                                }
                            }
                            if (!z10) {
                            }
                        }
                        i5 = i2;
                        if (!z10) {
                            z10 = true;
                        }
                        if (!z10) {
                            z10 = true;
                        }
                        if (!z10) {
                            z10 = true;
                        }
                        if (!z10) {
                        }
                        z8 = z5;
                        if (!z10) {
                        }
                        if (!z10) {
                        }
                    } else {
                        i5 = i2;
                        z8 = z5;
                    }
                    this.g2 = null;
                    this.h2 = null;
                    this.i2 = null;
                    if (this.L0 != 0) {
                        ef7 s12 = ef7.s1(i5);
                        ArrayList arrayList5 = (ArrayList) s12.x.f(this.L0);
                        if (arrayList5 != null) {
                            int size = arrayList5.size();
                            for (int i38 = 0; i38 < size; i38++) {
                                ArrayList arrayList6 = (ArrayList) s12.S.f(((TLRPC.Dialog) arrayList5.get(i38)).id);
                                if (arrayList6 != null && !arrayList6.isEmpty()) {
                                    a77Var3 = (a77) arrayList6.get(0);
                                    break;
                                }
                            }
                        }
                        a77Var3 = null;
                        this.g1 = a77Var3;
                    }
                    i6 = this.K0;
                    if (i6 == 0) {
                        this.a1 = false;
                        this.c1 = false;
                        gk3 gk3Var = this.E4;
                        if (gk3Var == null || (n3 = gk3Var.n3(i5, this.k1, i6, false)) == null || n3.isEmpty()) {
                            a77Var2 = null;
                        } else {
                            int size2 = n3.size();
                            a77Var2 = null;
                            for (int i39 = 0; i39 < size2; i39++) {
                                TLRPC.Dialog dialog3 = (TLRPC.Dialog) n3.get(i39);
                                ik6 ik6Var = ef7.s1(i5).S;
                                if (ik6Var != null) {
                                    ArrayList arrayList7 = (ArrayList) ik6Var.f(dialog3.id);
                                    a77 a77Var10 = (arrayList7 == null || arrayList7.isEmpty()) ? null : (a77) arrayList7.get(0);
                                    if (a77Var10 != null && (a77Var2 == null || a77Var10.k.date > a77Var2.k.date)) {
                                        a77Var2 = a77Var10;
                                    }
                                    if (dialog3.pinnedNum == 0 && a77Var2 != null) {
                                        break;
                                    }
                                }
                            }
                        }
                        this.g1 = a77Var2;
                        j = a77Var2 != null ? a77.B0(a77Var2.k) : 0L;
                    } else {
                        this.c1 = false;
                        if (this.O != null) {
                            boolean p2 = ef7.s1(i5).p2(this.I0, 0L, null);
                            boolean p22 = ef7.s1(i5).p2(this.I0, this.O.id, null);
                            this.b1 = p22;
                            if (p2 == p22) {
                                this.a1 = false;
                                this.c1 = false;
                            } else {
                                this.a1 = p22;
                                this.c1 = !p22;
                            }
                        } else {
                            this.a1 = this.O0 && ef7.s1(i5).p2(this.I0, (long) getTopicId(), null);
                        }
                        j = this.I0;
                    }
                    if (j != 0) {
                        if (ig3.B(j)) {
                            TLRPC.EncryptedChat a1 = ef7.s1(i5).a1(Integer.valueOf((int) (j & 4294967295L)));
                            this.i2 = a1;
                            if (a1 != null) {
                                this.g2 = ef7.s1(i5).X1(Long.valueOf(this.i2.user_id));
                            }
                        } else if (ig3.D(j)) {
                            this.g2 = ef7.s1(i5).X1(Long.valueOf(j));
                        } else {
                            TLRPC.Chat M06 = ef7.s1(i5).M0(Long.valueOf(-j));
                            this.h2 = M06;
                            if (!this.O0 && M06 != null && M06.migrated_to != null && (M0 = ef7.s1(i5).M0(Long.valueOf(this.h2.migrated_to.channel_id))) != null) {
                                this.h2 = M0;
                            }
                        }
                        if (this.v2 && this.g2 != null && this.g1.O3()) {
                            this.g2 = ef7.s1(i5).X1(Long.valueOf(wec.h(i5).n));
                        }
                    }
                    this.F = this.P0 && gd2.Y(this.h2) && this.O0;
                    if (this.K0 == 0) {
                        xrb.u1.setCallback(this);
                        rb0 rb0Var3 = rb0Var;
                        i7 = 2;
                        rb0Var3.f(2);
                        imageReceiver2 = imageReceiver;
                        imageReceiver2.d0(null, null, rb0Var3, null, this.g2, 0);
                    } else {
                        rb0 rb0Var4 = rb0Var;
                        imageReceiver2 = imageReceiver;
                        i7 = 2;
                        if (!this.P || (a77Var = this.g1) == null) {
                            TLRPC.User user4 = this.g2;
                            if (user4 != null) {
                                rb0Var4.q(user4);
                                if (jfc.B(this.g2)) {
                                    rb0Var4.f(12);
                                    imageReceiver2.d0(null, null, rb0Var4, null, this.g2, 0);
                                } else if (jfc.u(this.g2)) {
                                    rb0Var4.f(21);
                                    imageReceiver2.d0(null, null, rb0Var4, null, this.g2, 0);
                                } else if (jfc.D(this.g2) && this.s0 && !this.r0) {
                                    rb0Var4.f(22);
                                    imageReceiver2.d0(null, null, rb0Var4, null, this.g2, 0);
                                } else if (!jfc.D(this.g2) || this.v2 || this.r0) {
                                    imageReceiver2.V(this.g2, rb0Var4, null, true, 1, false);
                                } else {
                                    rb0Var4.f(1);
                                    imageReceiver2.d0(null, null, rb0Var4, null, this.g2, 0);
                                }
                            } else {
                                TLRPC.Chat chat3 = this.h2;
                                if (chat3 != null) {
                                    if (chat3.monoforum) {
                                        up4.p(i5, chat3, rb0Var4, imageReceiver2);
                                        rb0Var4.p = 1.0f;
                                    } else {
                                        rb0Var4.p(chat3);
                                        imageReceiver2.U(chat3, rb0Var4, null);
                                    }
                                }
                            }
                        } else {
                            rb0Var4.o(a77Var.b1());
                            imageReceiver2.U(this.g1.b1(), rb0Var4, null);
                        }
                    }
                    boolean z18 = z6;
                    if (z && (((i8 = i4) != this.T0 || z15 != this.U0) && (!this.O0 || System.currentTimeMillis() - this.C4 > 100))) {
                        valueAnimator = this.U3;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float[] fArr = new float[i7];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                        this.U3 = ofFloat;
                        ofFloat.addUpdateListener(new qf3(this, (byte) 0));
                        this.U3.addListener(new tf3(this, (byte) 0));
                        if ((i8 != 0 || this.U0) && (this.U0 || !z15)) {
                            this.U3.setDuration(220L);
                            this.U3.setInterpolator(new OvershootInterpolator());
                        } else {
                            int i40 = this.T0;
                            ValueAnimator valueAnimator2 = this.U3;
                            if (i40 == 0) {
                                valueAnimator2.setDuration(150L);
                                this.U3.setInterpolator(v43.f);
                            } else {
                                valueAnimator2.setDuration(430L);
                                this.U3.setInterpolator(v43.f);
                            }
                        }
                        if (this.H3 || !this.M3 || this.Y3 == null) {
                            i9 = i8;
                        } else {
                            String format = String.format("%d", Integer.valueOf(i8));
                            String format2 = String.format("%d", Integer.valueOf(this.T0));
                            if (format.length() == format2.length()) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(format2);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(format2);
                                int i41 = 0;
                                while (i41 < format.length()) {
                                    if (format.charAt(i41) == format2.charAt(i41)) {
                                        int i42 = i41 + 1;
                                        spannableStringBuilder.setSpan(new qy2((byte) 1), i41, i42, 0);
                                        str = format2;
                                        spannableStringBuilder2.setSpan(new qy2((byte) 1), i41, i42, 0);
                                    } else {
                                        str = format2;
                                        spannableStringBuilder3.setSpan(new qy2((byte) 1), i41, i41 + 1, 0);
                                    }
                                    i41++;
                                    format2 = str;
                                }
                                i9 = i8;
                                int max = Math.max(hl.M(8.0f), (int) Math.ceil(xrb.L0.measureText(format)));
                                TextPaint textPaint = xrb.L0;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                this.Z3 = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                                this.a4 = new StaticLayout(spannableStringBuilder3, xrb.L0, max, alignment, 1.0f, 0.0f, false);
                                this.b4 = new StaticLayout(spannableStringBuilder2, xrb.L0, max, alignment, 1.0f, 0.0f, false);
                            } else {
                                i9 = i8;
                                this.Z3 = this.Y3;
                            }
                        }
                        this.Q3 = this.P3;
                        this.R3 = this.O3;
                        this.S3 = this.T0 <= i9;
                        this.U3.start();
                    }
                    this.T3.a(this.X0 == 0, z);
                    boolean z19 = this.W0 == 0;
                    if (z || z19 == z14) {
                        f = 0.0f;
                    } else {
                        ValueAnimator valueAnimator3 = this.V3;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        f = 0.0f;
                        this.X3 = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.V3 = ofFloat2;
                        ofFloat2.addUpdateListener(new qf3(this, (byte) 1));
                        this.V3.addListener(new tf3(this, (byte) 1));
                        ValueAnimator valueAnimator4 = this.V3;
                        if (z19) {
                            valueAnimator4.setDuration(220L);
                            this.V3.setInterpolator(new OvershootInterpolator());
                        } else {
                            valueAnimator4.setDuration(150L);
                            this.V3.setInterpolator(v43.f);
                        }
                        this.V3.start();
                    }
                    z9 = Y() && (chat = this.h2) != null && chat.monoforum;
                    this.E = z9;
                    if (!z9) {
                        M = 1;
                    } else if (this.F) {
                        M = hl.M(12.0f);
                    } else {
                        TLRPC.Chat chat4 = this.h2;
                        M = ((chat4 == null || !chat4.forum || this.K0 != 0 || this.P) && (this.s0 || (user = this.g2) == null || !user.self || !ef7.s1(i5).Q3)) ? hl.M(28.0f) : hl.M(16.0f);
                    }
                    imageReceiver2.q0(M);
                    z13 = z18;
                }
            } else {
                z3 = Z;
                z4 = false;
                i4 = i21;
                imageReceiver = imageReceiver5;
            }
            z5 = z4;
            z6 = z5;
            z7 = z6;
            if (i == 0) {
            }
            this.g2 = null;
            this.h2 = null;
            this.i2 = null;
            if (this.L0 != 0) {
            }
            i6 = this.K0;
            if (i6 == 0) {
            }
            if (j != 0) {
            }
            this.F = this.P0 && gd2.Y(this.h2) && this.O0;
            if (this.K0 == 0) {
            }
            boolean z182 = z6;
            if (z) {
                valueAnimator = this.U3;
                if (valueAnimator != null) {
                }
                float[] fArr2 = new float[i7];
                // fill-array-data instruction
                fArr2[0] = 0.0f;
                fArr2[1] = 1.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr2);
                this.U3 = ofFloat3;
                ofFloat3.addUpdateListener(new qf3(this, (byte) 0));
                this.U3.addListener(new tf3(this, (byte) 0));
                if (i8 != 0) {
                }
                this.U3.setDuration(220L);
                this.U3.setInterpolator(new OvershootInterpolator());
                if (this.H3) {
                }
                i9 = i8;
                this.Q3 = this.P3;
                this.R3 = this.O3;
                this.S3 = this.T0 <= i9;
                this.U3.start();
            }
            this.T3.a(this.X0 == 0, z);
            if (this.W0 == 0) {
            }
            if (z) {
            }
            f = 0.0f;
            if (Y()) {
            }
            this.E = z9;
            if (!z9) {
            }
            imageReceiver2.q0(M);
            z13 = z182;
        }
        if (!this.Q && (getMeasuredWidth() != 0 || getMeasuredHeight() != 0)) {
            z8 = true;
        }
        if (!z13) {
            int i43 = this.v0.y;
            pab.r(ef7.s1(i5).O1(), getDialogId());
        }
        if (!z) {
            this.d1 = (this.a1 || this.c1) ? 1.0f : f;
            ValueAnimator valueAnimator5 = this.U3;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
        }
        invalidate();
        if (Z() != z3) {
            z7 = true;
        }
        if (z8) {
            if (this.x3) {
                z();
            } else {
                this.B0 = true;
            }
        }
        m0(z);
        return z7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        if (yq3.q(r33.G0).c(1, r4.size) == false) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0  */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.util.ArrayList<org.telegram.tgnet.TLRPC$PhotoSize>] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v25, types: [org.telegram.tgnet.TLRPC$Document] */
    /* JADX WARN: Type inference failed for: r8v28, types: [org.telegram.tgnet.TLRPC$Photo] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0() {
        TLRPC.Message message;
        int i;
        ?? r14;
        boolean z;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize R;
        TLRPC.PhotoSize photoSize2;
        TLRPC.PhotoSize x;
        boolean z2;
        int i2;
        TLRPC.PhotoSize photoSize3;
        a77 a77Var = this.g1;
        if (a77Var != null) {
            String E1 = ef7.s1(a77Var.K1).E1(this.g1.k.restriction_reason);
            a77 a77Var2 = this.g1;
            TLRPC.PhotoSize photoSize4 = null;
            int i3 = 3;
            boolean z3 = false;
            if (a77Var2 != null && (message = a77Var2.k) != null) {
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                    this.S1 = 0;
                    this.T1 = false;
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < tL_messageMediaPaidMedia.extended_media.size() && this.S1 < i3) {
                        TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i4);
                        boolean z4 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
                        boolean[] zArr = this.Y1;
                        boolean[] zArr2 = this.X1;
                        ImageReceiver[] imageReceiverArr = this.W1;
                        if (z4) {
                            i = i5 + 1;
                            TLRPC.PhotoSize photoSize5 = ((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb;
                            if (i5 < i3 && photoSize5 != null) {
                                this.T1 = z3;
                                int i6 = this.S1;
                                if (i6 < i3) {
                                    this.S1 = i6 + 1;
                                    zArr2[i5] = z3;
                                    zArr[i5] = true;
                                    imageReceiverArr[i5].Z(mp5.f(photoSize5, this.g1.k), "2_2_b", null, null, null, 0L, null, this.g1, 0);
                                    imageReceiverArr[i5].q0(hl.M(2.0f));
                                    this.W = z3;
                                }
                            }
                        } else if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                            i = i5 + 1;
                            TLRPC.MessageMedia messageMedia2 = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
                            if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                ?? r8 = messageMedia2.photo;
                                r14 = r8.sizes;
                                photoSize3 = r8;
                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                                boolean J4 = a77.J4(messageMedia2.document);
                                ?? r82 = messageMedia2.document;
                                z = J4;
                                r14 = r82.thumbs;
                                photoSize = r82;
                                R = zc4.R(r14);
                                if (R == null) {
                                    R = zc4.x(r14, 40, z3, photoSize4, z3);
                                }
                                photoSize2 = R;
                                x = zc4.x(r14, hl.Z0(z3), z3, photoSize4, true);
                                if (photoSize2 == x) {
                                    x = photoSize4;
                                }
                                if (x == null) {
                                    z2 = z3;
                                    i2 = i5;
                                } else {
                                    z2 = z3;
                                    i2 = i5;
                                }
                                x = photoSize2;
                                if (photoSize2 != null) {
                                    this.T1 = (this.T1 || z) ? true : z2;
                                    int i7 = this.S1;
                                    if (i7 < 3) {
                                        this.S1 = i7 + 1;
                                        zArr2[i2] = z;
                                        zArr[i2] = z2;
                                        imageReceiverArr[i2].Z(mp5.f(x, photoSize), "20_20", mp5.f(photoSize2, photoSize), "20_20", null, (long) ((z || x == null) ? z2 : x.size), null, this.g1, 0);
                                        imageReceiverArr[i2].q0(hl.M(2.0f));
                                        this.W = z2;
                                    }
                                }
                            } else {
                                TLRPC.PhotoSize photoSize6 = photoSize4;
                                r14 = photoSize6;
                                photoSize3 = photoSize6;
                            }
                            z = z3;
                            photoSize = photoSize3;
                            R = zc4.R(r14);
                            if (R == null) {
                            }
                            photoSize2 = R;
                            x = zc4.x(r14, hl.Z0(z3), z3, photoSize4, true);
                            if (photoSize2 == x) {
                            }
                            if (x == null) {
                            }
                            x = photoSize2;
                            if (photoSize2 != null) {
                            }
                        } else {
                            i4++;
                            photoSize4 = null;
                            i3 = 3;
                            z3 = false;
                        }
                        i5 = i;
                        i4++;
                        photoSize4 = null;
                        i3 = 3;
                        z3 = false;
                    }
                    return;
                }
            }
            ArrayList arrayList = this.h1;
            if (arrayList != null && arrayList.size() > 1 && TextUtils.isEmpty(E1) && this.K0 == 0 && this.i2 == null) {
                this.S1 = 0;
                this.T1 = false;
                Collections.sort(this.h1, Comparator$-CC.comparingInt(new nm((byte) 3)));
                for (int i8 = 0; i8 < Math.min(3, this.h1.size()); i8++) {
                    a77 a77Var3 = (a77) this.h1.get(i8);
                    if (a77Var3 != null && !a77Var3.l5() && (a77.R3(a77Var3.k) || a77Var3.L3() || a77.K4(a77Var3.k) || a77Var3.g4() || a77Var3.x4())) {
                        String str = a77Var3.Y4() ? a77Var3.k.media.webpage.type : null;
                        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                            i0(i8, a77Var3);
                        }
                    }
                }
                return;
            }
            a77 a77Var4 = this.g1;
            if (a77Var4 == null || this.K0 != 0) {
                return;
            }
            this.S1 = 0;
            this.T1 = false;
            if (a77Var4.l5()) {
                return;
            }
            if (a77.R3(this.g1.k) || this.g1.L3() || a77.K4(this.g1.k) || this.g1.g4() || this.g1.x4()) {
                String str2 = this.g1.Y4() ? this.g1.k.media.webpage.type : null;
                if ("app".equals(str2) || "profile".equals(str2) || "article".equals(str2)) {
                    return;
                }
                if (str2 == null || !str2.startsWith("telegram_")) {
                    i0(0, this.g1);
                }
            }
        }
    }

    public final void m0(boolean z) {
        TL_account.RequirementToContact P2 = (this.a5 == null || this.g2 == null) ? null : ef7.s1(this.G0).P2(this.g2.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.o2 == z2 && this.q2 == ig3.j(P2)) {
            return;
        }
        this.o2 = z2;
        this.q2 = ig3.j(P2);
        if (!z) {
            this.n2.f(this.o2, true);
            this.p2.f(this.q2 > 0, true);
        }
        invalidate();
    }

    public final void n0() {
        if (this.S1 > 0) {
            StaticLayout staticLayout = Z() ? this.i3 : this.f3;
            int i = Z() ? this.d3 : this.c3;
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        yf3[] yf3VarArr = (yf3[]) ((Spanned) text).getSpans(0, text.length(), yf3.class);
                        boolean[] zArr = this.V1;
                        if (yf3VarArr == null || yf3VarArr.length <= 0) {
                            for (int i2 = 0; i2 < 3; i2++) {
                                zArr[i2] = false;
                            }
                            return;
                        }
                        int spanStart = ((Spanned) text).getSpanStart(yf3VarArr[0]);
                        if (spanStart < 0) {
                            spanStart = 0;
                        }
                        int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                        if (ceil != 0 && !this.y0 && !this.z0) {
                            ceil += hl.M(3.0f);
                        }
                        for (int i3 = 0; i3 < this.S1; i3++) {
                            this.W1[i3].L0 = i + ceil + hl.M((this.M4 + 2) * i3);
                            zArr[i3] = true;
                        }
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Z1.I();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.W1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].I();
            i++;
        }
        d0();
        this.n3 = hm.update(0, this, this.n3, this.f3);
        this.o3 = hm.update(0, this, this.o3, this.t3);
        this.p3 = hm.update(0, this, this.p3, this.i3);
        this.q3 = hm.update(0, this, this.q3, this.A2);
        ul ulVar = this.o4;
        if (ulVar != null) {
            ulVar.a();
        }
        ul ulVar2 = this.p4;
        if (ulVar2 != null) {
            ulVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y1 = false;
        this.B1 = false;
        this.C1 = 0.0f;
        this.x3 = false;
        this.y3 = (getIsPinned() && this.z3) ? 1.0f : 0.0f;
        this.Z1.K();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.W1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].K();
            i++;
        }
        p59 p59Var = this.z1;
        if (p59Var != null) {
            p59Var.stop();
            this.z1.O(true, 0.0f);
            this.z1.setCallback(null);
            this.z1 = null;
            this.A1 = false;
        }
        ok3 ok3Var = this.t4;
        if (ok3Var != null) {
            ok3Var.d.remove(Long.valueOf(this.I0));
        }
        ul ulVar = this.o4;
        if (ulVar != null) {
            ulVar.b();
        }
        ul ulVar2 = this.p4;
        if (ulVar2 != null) {
            ulVar2.b();
        }
        hm.release(this, this.n3);
        hm.release(this, this.o3);
        hm.release(this, this.p3);
        hm.release(this, this.q3);
        this.v0.g();
        this.d0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1021:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:1031:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:1048:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:1054:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:1057:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:1060:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:1061:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0cac  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0cb9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0ccf  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0cd2  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0ce4  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0d17  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0d4e  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0d71  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0d74  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0d7f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0d9e  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0da3  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0d54  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0dc1  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0fc6  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x1083  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x10e7  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x10f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x123f  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x1387  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x13f0  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x162f  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x16a3  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x17e0  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x1811  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x182c  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x184b  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x1868  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x1944  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x18a3  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x197d  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x1984  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x1994  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x19ea  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x19f3  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x19f8  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x1a4b  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x1ac8  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x1b16  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x1b76  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x1bab  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x1bf7  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x1c10  */
    /* JADX WARN: Removed duplicated region for block: B:693:0x1c52  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x1c5b  */
    /* JADX WARN: Removed duplicated region for block: B:698:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:699:0x1c54  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x1c32  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x1bcd  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x1b82  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x1b95  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x143e  */
    /* JADX WARN: Removed duplicated region for block: B:799:0x1393  */
    /* JADX WARN: Removed duplicated region for block: B:804:0x128f  */
    /* JADX WARN: Removed duplicated region for block: B:897:0x1076  */
    /* JADX WARN: Removed duplicated region for block: B:915:0x0fc0  */
    /* JADX WARN: Removed duplicated region for block: B:918:0x0cb2  */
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
        int v0;
        int v02;
        int i;
        String L0;
        p59 p59Var;
        String str;
        p59 p59Var2;
        int i2;
        int i3;
        float f2;
        int i4;
        trb trbVar;
        boolean z2;
        tb tbVar;
        uf3 uf3Var;
        String str2;
        float f3;
        int i5;
        String str3;
        float f4;
        uf3 uf3Var2;
        float f5;
        uf3 uf3Var3;
        String str4;
        int ceil;
        int i6;
        StaticLayout staticLayout;
        float f6;
        boolean z3;
        p59 p59Var3;
        float f7;
        float f8;
        trb trbVar2;
        float f9;
        ag3 ag3Var;
        int i7;
        trb trbVar3;
        uf3 uf3Var4;
        tb tbVar2;
        ?? r12;
        float f10;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        ImageReceiver imageReceiver;
        boolean z6;
        sf3 sf3Var;
        ag3 ag3Var2;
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
        tk0 tk0Var;
        TLRPC.TL_forumTopic tL_forumTopic2;
        v19 v19Var;
        xf3 xf3Var;
        float f13;
        float f14;
        int i11;
        int i12;
        float f15;
        int i13;
        boolean z10;
        xf3 xf3Var2;
        int i14;
        RectF rectF;
        trb trbVar4;
        xf3 xf3Var3;
        float f16;
        boolean z11;
        byte b;
        ag3 ag3Var3;
        boolean z12;
        float f17;
        a3d a3dVar;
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
        float A;
        StaticLayout staticLayout3;
        int i17;
        x5b t0;
        float A2;
        int i18;
        StaticLayout staticLayout4;
        vf3 vf3Var;
        gk3 gk3Var;
        xi3 xi3Var;
        TLRPC.TL_forumTopic tL_forumTopic3;
        v19 v19Var2;
        TLRPC.TL_forumTopic tL_forumTopic4;
        Canvas canvas3 = canvas;
        if ((this.I0 == 0 && this.H0 == null) || !this.A0) {
            return;
        }
        boolean z16 = this.h;
        tb tbVar3 = this.n4;
        if (z16 && ((this.K0 != 0 || (this.Q && (tL_forumTopic4 = this.O) != null && tL_forumTopic4.id == 1)) && (v19Var2 = this.f2) != null && v19Var2.C == 0.0f && this.x1 == 0.0f)) {
            canvas3.save();
            canvas3.translate(0.0f, (-this.F3) - this.n);
            canvas3.clipRect(0.0f, (1.0f - this.f2.J) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            this.f2.c(canvas3, false);
            canvas3.restore();
            tbVar3.setVisibility(4);
            return;
        }
        boolean z17 = z16 && (this.K0 != 0 || (this.Q && (tL_forumTopic3 = this.O) != null && tL_forumTopic3.id == 1)) && this.f2 != null && this.x1 == 0.0f && (gk3Var = this.E4) != null && gk3Var.x3() && ((xi3Var = gk3Var.H3) == null || !xi3Var.c());
        v19 v19Var3 = this.f2;
        float f20 = v19Var3 != null ? v19Var3.J : 1.0f;
        if (z17) {
            canvas3.save();
            canvas3.clipRect(0.0f, (1.0f - f20) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.u1 != 0.0f && Build.VERSION.SDK_INT != 24) {
            canvas3.save();
            canvas3.clipRect(0.0f, this.v1 * this.u1, getMeasuredWidth(), getMeasuredHeight() - ((int) (this.w1 * this.u1)));
        }
        float f21 = this.x1;
        uf3 uf3Var5 = this.e2;
        trb trbVar5 = this.K4;
        if (f21 == 0.0f && this.p1 == 0.0f) {
            p59 p59Var4 = this.z1;
            if (p59Var4 != null) {
                p59Var4.stop();
                this.z1.O(true, 0.0f);
                this.z1.setCallback(null);
                this.z1 = null;
                this.A1 = false;
            }
            f = 1.0f;
            trbVar = trbVar5;
            z2 = z16;
            tbVar = tbVar3;
            f6 = 2.0f;
            uf3Var3 = uf3Var5;
        } else {
            canvas3.save();
            canvas3.translate(0.0f, -this.F3);
            if (this.M1) {
                v0 = xrb.v0(this.N1, trbVar5);
                v02 = xrb.v0(this.O1, trbVar5);
                String str5 = this.P1;
                f = 1.0f;
                i = this.Q1;
                L0 = xd6.M0(i, str5);
                z = false;
                p59Var = this.R1;
                this.z1 = p59Var;
            } else {
                f = 1.0f;
                z = false;
                if (this.K0 != 0) {
                    if (this.n1) {
                        v0 = xrb.v0(xrb.d9, trbVar5);
                        v02 = xrb.v0(xrb.c9, trbVar5);
                        i = 2131743530;
                        L0 = xd6.L0(2131743530);
                        p59Var = xrb.y1;
                        this.z1 = p59Var;
                    } else {
                        v0 = xrb.v0(xrb.c9, trbVar5);
                        v02 = xrb.v0(xrb.d9, trbVar5);
                        i = 2131749062;
                        L0 = xd6.L0(2131749062);
                        p59Var = xrb.x1;
                        this.z1 = p59Var;
                    }
                } else if (this.Q2) {
                    v0 = xrb.v0(xrb.c9, trbVar5);
                    v02 = xrb.v0(xrb.d9, trbVar5);
                    i = 2131746318;
                    L0 = xd6.L0(2131746318);
                    p59Var = xrb.z1;
                    this.z1 = p59Var;
                } else if (this.l1 == 0) {
                    v0 = xrb.v0(xrb.c9, trbVar5);
                    v02 = xrb.v0(xrb.d9, trbVar5);
                    if (gd2.Y(this.h2)) {
                        String L02 = xd6.L0(2131743949);
                        v0 = xrb.v0(xrb.Y5, trbVar5);
                        p59 p59Var5 = xrb.K1;
                        this.z1 = p59Var5;
                        str = L02;
                        p59Var2 = p59Var5;
                        i2 = 2131743949;
                        i3 = v0;
                        if (this.x || (p59Var3 = this.s) == null) {
                            this.s = p59Var2;
                            this.w = i2;
                        } else {
                            this.z1 = p59Var3;
                            i2 = this.w;
                        }
                        if (!this.A1 && Math.abs(this.x1) > hl.M(43.0f)) {
                            this.A1 = true;
                            this.z1.O(true, 0.0f);
                            this.z1.setCallback(this);
                            this.z1.start();
                        }
                        float measuredWidth = getMeasuredWidth() + this.x1;
                        if (this.C1 >= f) {
                            xrb.u0.setColor(v0);
                            trbVar = trbVar5;
                            z2 = z16;
                            tbVar = tbVar3;
                            uf3Var = uf3Var5;
                            str2 = "Arrow";
                            f2 = 0.0f;
                            f3 = measuredWidth;
                            i4 = i2;
                            canvas3.drawRect(measuredWidth - hl.M(8.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight(), xrb.u0);
                            if (this.C1 == 0.0f) {
                                if (xrb.A1) {
                                    xrb.v1.L(xrb.F0(xrb.c9), str2);
                                    xrb.A1 = z;
                                }
                                if (xrb.B1) {
                                    p59 p59Var6 = xrb.z1;
                                    p59Var6.a0 = true;
                                    int i19 = xrb.c9;
                                    p59Var6.L(xrb.F0(i19), "Line 1");
                                    xrb.z1.L(xrb.F0(i19), "Line 2");
                                    xrb.z1.L(xrb.F0(i19), "Line 3");
                                    xrb.z1.j();
                                    xrb.B1 = z;
                                }
                            }
                        } else {
                            f2 = 0.0f;
                            i4 = i2;
                            trbVar = trbVar5;
                            z2 = z16;
                            tbVar = tbVar3;
                            uf3Var = uf3Var5;
                            str2 = "Arrow";
                            f3 = measuredWidth;
                        }
                        int measuredWidth2 = (getMeasuredWidth() - hl.M(43.0f)) - (this.z1.getIntrinsicWidth() / 2);
                        int D = tn8.D(52.0f, getMeasuredHeight(), 2);
                        int intrinsicWidth = (this.z1.getIntrinsicWidth() / 2) + measuredWidth2;
                        int intrinsicHeight = (this.z1.getIntrinsicHeight() / 2) + D;
                        if (this.C1 <= f2) {
                            canvas3.save();
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            canvas3.clipRect(f3 - hl.M(8.0f), f2, getMeasuredWidth(), getMeasuredHeight());
                            xrb.u0.setColor(i3);
                            uf3Var2 = uf3Var;
                            canvas3.drawCircle(intrinsicWidth, intrinsicHeight, hl.G.getInterpolation(this.C1) * ((float) Math.sqrt(((intrinsicHeight - getMeasuredHeight()) * (intrinsicHeight - getMeasuredHeight())) + (intrinsicWidth * intrinsicWidth))), xrb.u0);
                            canvas3.restore();
                            if (xrb.A1) {
                                z3 = true;
                            } else {
                                xrb.v1.L(xrb.F0(xrb.d9), str2);
                                z3 = true;
                                xrb.A1 = true;
                            }
                            if (!xrb.B1) {
                                p59 p59Var7 = xrb.z1;
                                p59Var7.a0 = z3;
                                int i20 = xrb.d9;
                                p59Var7.L(xrb.F0(i20), "Line 1");
                                xrb.z1.L(xrb.F0(i20), "Line 2");
                                xrb.z1.L(xrb.F0(i20), "Line 3");
                                xrb.z1.j();
                                xrb.B1 = true;
                            }
                        } else {
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            uf3Var2 = uf3Var;
                        }
                        canvas3.save();
                        canvas3.translate(measuredWidth2, D);
                        f5 = this.D1;
                        if (f5 != 0.0f || f5 == f) {
                            uf3Var3 = uf3Var2;
                        } else {
                            uf3Var3 = uf3Var2;
                            float interpolation = uf3Var3.getInterpolation(f5) + f;
                            canvas3.scale(interpolation, interpolation, this.z1.getIntrinsicWidth() / 2, this.z1.getIntrinsicHeight() / 2);
                        }
                        boolean z18 = z;
                        jf0.s(z18 ? 1 : 0, z18 ? 1 : 0, this.z1);
                        this.z1.draw(canvas3);
                        canvas3.restore();
                        canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        str4 = str3;
                        ceil = (int) Math.ceil(xrb.L0.measureText(str4));
                        i6 = i5;
                        if (this.G4 == i6 || this.H4 != getMeasuredWidth()) {
                            this.G4 = i6;
                            this.H4 = getMeasuredWidth();
                            TextPaint textPaint = xrb.M0;
                            int min = Math.min(hl.M(80.0f), ceil);
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            staticLayout = new StaticLayout(str4, textPaint, min, alignment, 1.0f, 0.0f, false);
                            this.F4 = staticLayout;
                            if (staticLayout.getLineCount() > 1) {
                                this.F4 = new StaticLayout(str4, xrb.N0, Math.min(hl.M(82.0f), ceil), alignment, 1.0f, 0.0f, false);
                            }
                        }
                        if (this.F4 == null) {
                            canvas3.save();
                            f6 = 2.0f;
                            canvas3.translate((getMeasuredWidth() - hl.M(43.0f)) - (this.F4.getWidth() / 2.0f), hl.M(36.0f) + D + (this.F4.getLineCount() > 1 ? -hl.M(4.0f) : 0.0f));
                            this.F4.draw(canvas3);
                            canvas3.restore();
                        } else {
                            f6 = 2.0f;
                        }
                        canvas3.restore();
                    } else {
                        int i21 = this.G0;
                        if (qia.m(i21) == 3) {
                            if (this.a1) {
                                i = 2131743948;
                                L0 = xd6.L0(2131743948);
                                p59Var = xrb.I1;
                                this.z1 = p59Var;
                            } else {
                                i = 2131743966;
                                L0 = xd6.L0(2131743966);
                                p59Var = xrb.H1;
                                this.z1 = p59Var;
                            }
                        } else if (qia.m(i21) == 4) {
                            i = 2131743969;
                            L0 = xd6.L0(2131743969);
                            v0 = xrb.v0(xrb.Y5, trbVar5);
                            p59Var = xrb.J1;
                            this.z1 = p59Var;
                        } else if (qia.m(i21) == 1) {
                            if (this.T0 > 0 || this.U0) {
                                i = 2131743968;
                                L0 = xd6.L0(2131743968);
                                p59Var = xrb.L1;
                                this.z1 = p59Var;
                            } else {
                                i = 2131743967;
                                L0 = xd6.L0(2131743967);
                                p59Var = xrb.M1;
                                this.z1 = p59Var;
                            }
                        } else if (qia.m(i21) != 0) {
                            i = 2131754157;
                            L0 = xd6.L0(2131754157);
                            p59Var = xrb.v1;
                            this.z1 = p59Var;
                        } else if (getIsPinned()) {
                            i = 2131743947;
                            L0 = xd6.L0(2131743947);
                            p59Var = xrb.O1;
                            this.z1 = p59Var;
                        } else {
                            i = 2131743965;
                            L0 = xd6.L0(2131743965);
                            p59Var = xrb.N1;
                            this.z1 = p59Var;
                        }
                    }
                } else {
                    v0 = xrb.v0(xrb.d9, trbVar5);
                    v02 = xrb.v0(xrb.c9, trbVar5);
                    i = 2131743562;
                    L0 = xd6.L0(2131743562);
                    p59Var = xrb.w1;
                    this.z1 = p59Var;
                }
            }
            int i22 = i;
            i3 = v02;
            i2 = i22;
            p59 p59Var8 = p59Var;
            str = L0;
            p59Var2 = p59Var8;
            if (this.x) {
            }
            this.s = p59Var2;
            this.w = i2;
            if (!this.A1) {
                this.A1 = true;
                this.z1.O(true, 0.0f);
                this.z1.setCallback(this);
                this.z1.start();
            }
            float measuredWidth3 = getMeasuredWidth() + this.x1;
            if (this.C1 >= f) {
            }
            int measuredWidth22 = (getMeasuredWidth() - hl.M(43.0f)) - (this.z1.getIntrinsicWidth() / 2);
            int D2 = tn8.D(52.0f, getMeasuredHeight(), 2);
            int intrinsicWidth2 = (this.z1.getIntrinsicWidth() / 2) + measuredWidth22;
            int intrinsicHeight2 = (this.z1.getIntrinsicHeight() / 2) + D2;
            if (this.C1 <= f2) {
            }
            canvas3.save();
            canvas3.translate(measuredWidth22, D2);
            f5 = this.D1;
            if (f5 != 0.0f) {
            }
            uf3Var3 = uf3Var2;
            boolean z182 = z;
            jf0.s(z182 ? 1 : 0, z182 ? 1 : 0, this.z1);
            this.z1.draw(canvas3);
            canvas3.restore();
            canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            str4 = str3;
            ceil = (int) Math.ceil(xrb.L0.measureText(str4));
            i6 = i5;
            if (this.G4 == i6) {
            }
            this.G4 = i6;
            this.H4 = getMeasuredWidth();
            TextPaint textPaint2 = xrb.M0;
            int min2 = Math.min(hl.M(80.0f), ceil);
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
            staticLayout = new StaticLayout(str4, textPaint2, min2, alignment2, 1.0f, 0.0f, false);
            this.F4 = staticLayout;
            if (staticLayout.getLineCount() > 1) {
            }
            if (this.F4 == null) {
            }
            canvas3.restore();
        }
        if (this.x1 != 0.0f) {
            canvas3.save();
            canvas3.translate(this.x1, 0.0f);
            f7 = 0.0f + this.x1;
        } else {
            f7 = 0.0f;
        }
        float M2 = hl.M(8.0f) * this.p1;
        boolean z19 = this.r4;
        RectF rectF2 = this.s4;
        if (z19) {
            f8 = 0.0f;
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), hl.V1(this.j0, getMeasuredHeight(), getCollapsedHeight()));
            rectF2.offset(0.0f, (-this.F3) + this.D0);
            canvas3.drawRoundRect(rectF2, M2, M2, xrb.t0);
        } else {
            f8 = 0.0f;
        }
        canvas3.save();
        canvas3.translate(f8, (-this.n) * this.j0);
        if (this.K0 == 0 || (qia.m1 && this.E1 == f8)) {
            trbVar2 = trbVar;
            if (getIsPinned() || this.A3) {
                xrb.u0.setColor(xrb.v0(xrb.s9, trbVar2));
                xrb.u0.setAlpha((int) ((1.0f - this.j0) * r3.getAlpha()));
            }
        } else {
            trbVar2 = trbVar;
            float f22 = f;
            xrb.u0.setColor(hl.S0(this.E1, f22, 0, xrb.v0(xrb.s9, trbVar2)));
            xrb.u0.setAlpha((int) ((f22 - this.j0) * r3.getAlpha()));
        }
        canvas3.restore();
        xf3 xf3Var4 = this.J4;
        xf3Var4.b();
        if (this.D0 != 0.0f) {
            canvas3.save();
            canvas3.translate(0.0f, this.D0);
            f9 = this.D0 + 0.0f;
        } else {
            f9 = 0.0f;
        }
        float f23 = this.j0;
        if (f23 != 1.0f) {
            int i23 = -1;
            if (f23 != 0.0f) {
                float i24 = Utilities.i(f23 / 0.4f, 1.0f, 0.0f);
                if (qia.o() >= 2) {
                    xf3Var = xf3Var4;
                    f14 = 1.0f;
                    f13 = f6;
                    i12 = -1;
                    i23 = canvas3.saveLayerAlpha(uv6.B(1.0f, i24, hl.M(8.0f), hl.M(hq9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.j0) * 255.0f), 31);
                    i11 = 1;
                } else {
                    xf3Var = xf3Var4;
                    f13 = f6;
                    i12 = -1;
                    f14 = 1.0f;
                    int save = canvas3.save();
                    i11 = 1;
                    canvas3.clipRect(uv6.B(1.0f, i24, hl.M(8.0f), hl.M(hq9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    i23 = save;
                }
                canvas3.translate((-(getMeasuredWidth() - hl.M(74.0f))) * 0.7f * this.j0, 0.0f);
                f7 += (-(getMeasuredWidth() - hl.M(74.0f))) * 0.7f * this.j0;
            } else {
                xf3Var = xf3Var4;
                f13 = f6;
                f14 = 1.0f;
                i11 = 1;
                i12 = -1;
            }
            float f24 = f7;
            if (this.x1 != 0.0f || this.p1 != 0.0f) {
                canvas3.save();
                xrb.u0.setColor(xrb.v0(xrb.d6, trbVar2));
                rectF2.set(getMeasuredWidth() - hl.M(64.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF2.offset(0.0f, -this.F3);
                canvas3.drawRoundRect(rectF2, M2, M2, xrb.u0);
                if (this.r4) {
                    canvas3.drawRoundRect(rectF2, M2, M2, xrb.t0);
                }
                if (this.K0 != 0 && (!qia.m1 || this.E1 != 0.0f)) {
                    xrb.u0.setColor(hl.S0(this.E1, f14, 0, xrb.v0(xrb.s9, trbVar2)));
                    xrb.u0.setAlpha((int) ((f14 - this.j0) * r0.getAlpha()));
                } else if (getIsPinned() || this.A3) {
                    xrb.u0.setColor(xrb.v0(xrb.s9, trbVar2));
                    xrb.u0.setAlpha((int) ((f14 - this.j0) * r0.getAlpha()));
                }
                canvas3.restore();
            }
            float f25 = this.x1;
            float f26 = this.p1;
            if (f25 != 0.0f) {
                if (f26 < f14) {
                    float f27 = f26 + 0.10666667f;
                    this.p1 = f27;
                    if (f27 > f14) {
                        this.p1 = f14;
                    }
                    i9 = i11;
                }
                i9 = 0;
            } else {
                if (f26 > 0.0f) {
                    float f28 = f26 - 0.10666667f;
                    this.p1 = f28;
                    if (f28 < 0.0f) {
                        this.p1 = 0.0f;
                    }
                    i9 = i11;
                }
                i9 = 0;
            }
            if (this.H2) {
                jf0.s(this.K2, this.L2, xrb.Z0);
                xrb.Z0.draw(canvas3);
            }
            boolean z20 = this.s2;
            int M3 = hl.M((z20 || qia.l1) ? 10.0f : 14.0f);
            if (((!z20 && !qia.l1) || Z()) && U()) {
                M3 -= hl.M(Z() ? 8.0f : 9.0f);
            }
            if (this.A2 != null) {
                if (!this.E2 || this.B2) {
                    f15 = 24.0f;
                    i13 = i23;
                } else {
                    if (this.D2 && this.F2 == null) {
                        Paint paint = new Paint();
                        this.F2 = paint;
                        paint.setShader(new LinearGradient(0.0f, 0.0f, hl.M(24.0f), 0.0f, new int[]{i12, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.F2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    } else if (this.G2 == null) {
                        Paint paint2 = new Paint();
                        this.G2 = paint2;
                        paint2.setShader(new LinearGradient(0.0f, 0.0f, hl.M(24.0f), 0.0f, new int[]{0, i12}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.G2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    f15 = 24.0f;
                    i13 = i23;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), lq7.d4, 31);
                    int i25 = this.y2;
                    canvas3.clipRect(i25, 0, this.z2 + i25, getMeasuredHeight());
                }
                if (this.K0 != 0) {
                    TextPaint textPaint3 = xrb.A0[this.F0 ? 1 : 0];
                    int v03 = xrb.v0(xrb.Y8, trbVar2);
                    textPaint3.linkColor = v03;
                    textPaint3.setColor(v03);
                } else if (this.i2 != null || ((vf3Var = this.H0) != null && vf3Var.g == 2)) {
                    TextPaint textPaint4 = xrb.A0[this.F0 ? 1 : 0];
                    int v04 = xrb.v0(xrb.Z8, trbVar2);
                    textPaint4.linkColor = v04;
                    textPaint4.setColor(v04);
                } else {
                    TextPaint textPaint5 = xrb.A0[this.F0 ? 1 : 0];
                    int v05 = xrb.v0(xrb.X8, trbVar2);
                    textPaint5.linkColor = v05;
                    textPaint5.setColor(v05);
                }
                canvas3.save();
                canvas3.translate(this.y2 + this.C2, M3);
                hta.g(canvas3, this.A2);
                StaticLayout staticLayout5 = this.A2;
                z10 = z20;
                xf3Var2 = xf3Var;
                i14 = i11;
                hm.drawAnimatedEmojis(canvas3, staticLayout5, this.q3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, S(0, staticLayout5.getPaint().getColor()));
                canvas3.restore();
                if (this.E2 && !this.B2) {
                    canvas3.save();
                    boolean z21 = this.D2;
                    int i26 = this.y2;
                    if (z21) {
                        canvas3.translate(i26, 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, hl.M(f15), getMeasuredHeight(), this.F2);
                    } else {
                        canvas3.translate((i26 + this.z2) - hl.M(f15), 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, hl.M(f15), getMeasuredHeight(), this.G2);
                    }
                    canvas3.restore();
                    canvas3.restore();
                }
            } else {
                f15 = 24.0f;
                i13 = i23;
                z10 = z20;
                xf3Var2 = xf3Var;
                i14 = i11;
            }
            if (this.O2 != null && this.K0 == 0) {
                canvas3.save();
                canvas3.translate(this.M2, this.N2);
                TextPaint timeTextPaint = getTimeTextPaint();
                if (getIsPinned()) {
                    canvas3.translate(hl.M(20.0f), 0.0f);
                    float height = (this.O2.getHeight() / f13) - hl.M(8.5f);
                    float f29 = -hl.M(20.0f);
                    float M4 = hl.M(6.0f) + this.O2.getWidth();
                    Drawable drawable = (!this.H3 || V()) ? xrb.k1 : xrb.l1;
                    int M5 = (int) (((hl.M(17.0f) - drawable.getIntrinsicHeight()) / f13) + height);
                    int M6 = hl.M(4.0f) + ((int) f29);
                    drawable.setBounds(M6, M5, drawable.getIntrinsicWidth() + M6, drawable.getIntrinsicHeight() + M5);
                    int alpha = timeTextPaint.getAlpha();
                    timeTextPaint.setAlpha(27);
                    canvas3.drawRoundRect(f29, height, M4, height + hl.M(17.0f), hl.M(8.5f), hl.M(8.5f), timeTextPaint);
                    timeTextPaint.setAlpha(alpha);
                    drawable.draw(canvas3);
                }
                int color = this.O2.getPaint().getColor();
                int i27 = color != timeTextPaint.getColor() ? i14 : 0;
                if (i27 != 0) {
                    this.O2.getPaint().setColor(timeTextPaint.getColor());
                }
                hta.g(canvas3, this.O2);
                if (i27 != 0) {
                    this.O2.getPaint().setColor(color);
                }
                canvas3.restore();
            }
            if (N()) {
                xrb.a1.setBounds(this.P2, ((this.O2.getHeight() - xrb.a1.getIntrinsicHeight()) / 2) + this.N2, xrb.a1.getIntrinsicWidth() + this.P2, xrb.a1.getIntrinsicHeight() + ((this.O2.getHeight() - xrb.a1.getIntrinsicHeight()) / 2) + this.N2);
                xrb.a1.draw(canvas3);
            }
            if (this.t3 != null && !Z()) {
                if (this.K0 != 0) {
                    TextPaint textPaint6 = xrb.F0;
                    int v06 = xrb.v0(xrb.n9, trbVar2);
                    textPaint6.linkColor = v06;
                    textPaint6.setColor(v06);
                } else if (this.m2 != null) {
                    TextPaint textPaint7 = xrb.F0;
                    int v07 = xrb.v0(xrb.j9, trbVar2);
                    textPaint7.linkColor = v07;
                    textPaint7.setColor(v07);
                } else {
                    TextPaint textPaint8 = xrb.F0;
                    int v08 = xrb.v0(xrb.m9, trbVar2);
                    textPaint8.linkColor = v08;
                    textPaint8.setColor(v08);
                }
                canvas3.save();
                canvas3.translate(this.s3, this.r3);
                try {
                    hta.g(canvas3, this.t3);
                    StaticLayout staticLayout6 = this.t3;
                    hm.drawAnimatedEmojis(canvas3, staticLayout6, this.o3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, S(i14, staticLayout6.getPaint().getColor()));
                } catch (Exception e) {
                    ed4.f(e);
                }
                canvas3.restore();
            }
            if (this.f3 != null) {
                if (this.K0 == 0) {
                    TextPaint textPaint9 = xrb.E0[this.F0 ? 1 : 0];
                    int v09 = xrb.v0(xrb.g9, trbVar2);
                    textPaint9.linkColor = v09;
                    textPaint9.setColor(v09);
                } else if (this.h2 != null) {
                    TextPaint textPaint10 = xrb.E0[this.F0 ? 1 : 0];
                    int v010 = xrb.v0(xrb.l9, trbVar2);
                    textPaint10.linkColor = v010;
                    textPaint10.setColor(v010);
                } else {
                    TextPaint textPaint11 = xrb.E0[this.F0 ? 1 : 0];
                    int v011 = xrb.v0(xrb.h9, trbVar2);
                    textPaint11.linkColor = v011;
                    textPaint11.setColor(v011);
                }
                float M7 = hl.M(14.0f);
                xf3 xf3Var5 = xf3Var2;
                boolean z22 = xf3Var5.m;
                int i28 = this.b3;
                float f30 = xf3Var5.l;
                float f31 = z22 ? i28 - (f30 * M7) : i28 + (f30 * M7);
                if (((!z10 && !qia.l1) || Z()) && U()) {
                    f31 -= hl.M(Z() ? 10.0f : 11.0f);
                }
                if (xf3Var5.l != 1.0f) {
                    canvas3.save();
                    canvas3.translate(this.c3, f31);
                    int alpha2 = this.f3.getPaint().getAlpha();
                    this.f3.getPaint().setAlpha((int) ((1.0f - xf3Var5.l) * alpha2));
                    ArrayList arrayList = this.k3;
                    if (arrayList.isEmpty()) {
                        f19 = M7;
                        rectF = rectF2;
                        trbVar4 = trbVar2;
                        uf3Var4 = uf3Var3;
                        xf3Var3 = xf3Var5;
                        i18 = alpha2;
                        f16 = 1.0f;
                        hta.g(canvas3, this.f3);
                        StaticLayout staticLayout7 = this.f3;
                        hm.drawAnimatedEmojis(canvas3, staticLayout7, this.n3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, S(2, staticLayout7.getPaint().getColor()));
                    } else {
                        try {
                            canvas3.save();
                            hta.d(canvas3, arrayList);
                            hta.g(canvas3, this.f3);
                            try {
                                staticLayout4 = this.f3;
                            } catch (Exception e2) {
                                e = e2;
                                f19 = M7;
                                rectF = rectF2;
                                trbVar4 = trbVar2;
                                uf3Var4 = uf3Var3;
                                xf3Var3 = xf3Var5;
                                i18 = alpha2;
                                f16 = 1.0f;
                                ed4.f(e);
                                this.f3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z23 = xf3Var3.m;
                                int i29 = this.b3;
                                float f32 = xf3Var3.l;
                                if (!z23) {
                                }
                                if (!z10) {
                                }
                                A -= hl.M(Z() ? 10.0f : 11.0f);
                                canvas3.translate(this.e3, A);
                                staticLayout3 = this.g3;
                                if (staticLayout3 != null) {
                                }
                                canvas3.restore();
                                if (this.g3 != null) {
                                }
                                if (this.i3 != null) {
                                }
                                if (this.K0 != 0) {
                                }
                                float f33 = 12.5f;
                                if (ag3Var3.l4) {
                                }
                                trbVar3 = trbVar4;
                                if (ag3Var3.c1) {
                                }
                                if (ag3Var3.k1 != 2) {
                                }
                                i7 = 17;
                                if (ag3Var3.k4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!ag3Var3.z3) {
                                }
                                if (!xd6.a0) {
                                }
                                xrb.Y0.setAlpha((int) (ag3Var3.y3 * 255.0f));
                                jf0.s(ag3Var3.E3, ag3Var3.D3, xrb.Y0);
                                xrb.Y0.draw(canvas3);
                                float f34 = ag3Var3.T3.e;
                                if (ag3Var3.u3) {
                                }
                                ag3Var = ag3Var3;
                                f10 = f16;
                                if (ag3Var.I3) {
                                }
                                if (ag3Var.S1 > 0) {
                                }
                                a3dVar = ag3Var.u0;
                                if (a3dVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = ag3Var.c2;
                                imageReceiver = ag3Var.Z1;
                                if (z5) {
                                }
                                z6 = ag3Var.y;
                                sf3Var = ag3Var.v0;
                                if (z6) {
                                }
                                if (ag3Var.c2) {
                                }
                                if (imageReceiver.R0) {
                                }
                                if (ag3Var.j0 > 0.0f) {
                                }
                                ag3Var2 = ag3Var;
                                if (ag3Var2.D0 != 0.0f) {
                                }
                                if (ag3Var2.x1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (ag3Var2.t2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (ag3Var2.u1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z17) {
                                }
                                z7 = ag3Var2.z3;
                                if (!z7) {
                                }
                                float f35 = ag3Var2.y3;
                                if (z7) {
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            f19 = M7;
                        }
                        try {
                            uf3Var4 = uf3Var3;
                            i18 = alpha2;
                            f19 = M7;
                            trbVar4 = trbVar2;
                            f16 = 1.0f;
                            rectF = rectF2;
                            xf3Var3 = xf3Var5;
                            try {
                                hm.drawAnimatedEmojis(canvas3, staticLayout4, this.n3, -0.075f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, S(2, staticLayout4.getPaint().getColor()));
                                canvas3.restore();
                                for (int i30 = 0; i30 < arrayList.size(); i30++) {
                                    hta htaVar = (hta) arrayList.get(i30);
                                    htaVar.i(this.f3.getPaint().getColor());
                                    htaVar.draw(canvas3);
                                }
                            } catch (Exception e4) {
                                e = e4;
                                ed4.f(e);
                                this.f3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z232 = xf3Var3.m;
                                int i292 = this.b3;
                                float f322 = xf3Var3.l;
                                if (!z232) {
                                }
                                if (!z10) {
                                    A -= hl.M(Z() ? 10.0f : 11.0f);
                                    canvas3.translate(this.e3, A);
                                    staticLayout3 = this.g3;
                                    if (staticLayout3 != null) {
                                        int alpha3 = staticLayout3.getPaint().getAlpha();
                                        this.g3.getPaint().setAlpha((int) (alpha3 * xf3Var3.l));
                                        this.g3.draw(canvas3);
                                        this.g3.getPaint().setAlpha(alpha3);
                                    }
                                    canvas3.restore();
                                    if (this.g3 != null) {
                                        canvas3.save();
                                        t0.b(fn2.o(xrb.u0(xrb.p9), (int) (Color.alpha(r4) * xf3Var3.l)));
                                        boolean z24 = xf3Var3.m;
                                        int i31 = this.b3;
                                        float f36 = xf3Var3.l;
                                        if (!z24) {
                                        }
                                        if (!z10) {
                                            A2 -= hl.M(Z() ? 10.0f : 11.0f);
                                            if (i17 != 1) {
                                            }
                                            canvas3.translate(this.D4, A2 + (i17 == 1 ? hl.M(f16) : 0));
                                            t0.draw(canvas3);
                                            invalidate();
                                            canvas3.restore();
                                        }
                                        A2 -= hl.M(Z() ? 10.0f : 11.0f);
                                        if (i17 != 1) {
                                        }
                                        canvas3.translate(this.D4, A2 + (i17 == 1 ? hl.M(f16) : 0));
                                        t0.draw(canvas3);
                                        invalidate();
                                        canvas3.restore();
                                    }
                                    if (this.i3 != null) {
                                    }
                                    if (this.K0 != 0) {
                                    }
                                    float f332 = 12.5f;
                                    if (ag3Var3.l4) {
                                    }
                                    trbVar3 = trbVar4;
                                    if (ag3Var3.c1) {
                                    }
                                    if (ag3Var3.k1 != 2) {
                                    }
                                    i7 = 17;
                                    if (ag3Var3.k4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!ag3Var3.z3) {
                                    }
                                    if (!xd6.a0) {
                                    }
                                    xrb.Y0.setAlpha((int) (ag3Var3.y3 * 255.0f));
                                    jf0.s(ag3Var3.E3, ag3Var3.D3, xrb.Y0);
                                    xrb.Y0.draw(canvas3);
                                    float f342 = ag3Var3.T3.e;
                                    if (ag3Var3.u3) {
                                    }
                                    ag3Var = ag3Var3;
                                    f10 = f16;
                                    if (ag3Var.I3) {
                                    }
                                    if (ag3Var.S1 > 0) {
                                    }
                                    a3dVar = ag3Var.u0;
                                    if (a3dVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = ag3Var.c2;
                                    imageReceiver = ag3Var.Z1;
                                    if (z5) {
                                    }
                                    z6 = ag3Var.y;
                                    sf3Var = ag3Var.v0;
                                    if (z6) {
                                        if (!ag3Var.E) {
                                        }
                                        if (!ag3Var.P0) {
                                            float centerX = sf3Var.F.centerX() + hl.M(20.33f);
                                            float centerY = sf3Var.F.centerY() + hl.M(19.0f);
                                            tk0Var = ag3Var.E0;
                                            if (tk0Var == null) {
                                            }
                                            or3.d(tk0Var, centerX, centerY, i7);
                                            canvas3.drawCircle(ag3Var.E0.getBounds().exactCenterX(), ag3Var.E0.getBounds().exactCenterY(), hl.M(8.0f), xrb.l0(xrb.v0(xrb.d6, trbVar3)));
                                            ag3Var.E0.draw(canvas3);
                                        }
                                    }
                                    if (ag3Var.c2) {
                                    }
                                    if (imageReceiver.R0) {
                                        i9 = 1;
                                    }
                                    if (ag3Var.j0 > 0.0f) {
                                    }
                                    ag3Var2 = ag3Var;
                                    if (ag3Var2.D0 != 0.0f) {
                                    }
                                    if (ag3Var2.x1 != 0.0f) {
                                    }
                                    if (z2) {
                                        canvas3.save();
                                        canvas3.translate(0.0f, (-ag3Var2.F3) - (ag3Var2.n * ag3Var2.j0));
                                        canvas3.clipRect(0.0f, (f10 - ag3Var2.f2.J) * ag3Var2.getMeasuredHeight(), ag3Var2.getMeasuredWidth(), ag3Var2.getMeasuredHeight());
                                        ag3Var2.f2.c(canvas3, r12);
                                        canvas3.restore();
                                    }
                                    if (ag3Var2.t2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (ag3Var2.u1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z17) {
                                    }
                                    z7 = ag3Var2.z3;
                                    if (!z7) {
                                    }
                                    float f352 = ag3Var2.y3;
                                    if (z7) {
                                    }
                                }
                                A -= hl.M(Z() ? 10.0f : 11.0f);
                                canvas3.translate(this.e3, A);
                                staticLayout3 = this.g3;
                                if (staticLayout3 != null) {
                                }
                                canvas3.restore();
                                if (this.g3 != null) {
                                }
                                if (this.i3 != null) {
                                }
                                if (this.K0 != 0) {
                                }
                                float f3322 = 12.5f;
                                if (ag3Var3.l4) {
                                }
                                trbVar3 = trbVar4;
                                if (ag3Var3.c1) {
                                }
                                if (ag3Var3.k1 != 2) {
                                }
                                i7 = 17;
                                if (ag3Var3.k4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!ag3Var3.z3) {
                                }
                                if (!xd6.a0) {
                                }
                                xrb.Y0.setAlpha((int) (ag3Var3.y3 * 255.0f));
                                jf0.s(ag3Var3.E3, ag3Var3.D3, xrb.Y0);
                                xrb.Y0.draw(canvas3);
                                float f3422 = ag3Var3.T3.e;
                                if (ag3Var3.u3) {
                                }
                                ag3Var = ag3Var3;
                                f10 = f16;
                                if (ag3Var.I3) {
                                }
                                if (ag3Var.S1 > 0) {
                                }
                                a3dVar = ag3Var.u0;
                                if (a3dVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = ag3Var.c2;
                                imageReceiver = ag3Var.Z1;
                                if (z5) {
                                }
                                z6 = ag3Var.y;
                                sf3Var = ag3Var.v0;
                                if (z6) {
                                }
                                if (ag3Var.c2) {
                                }
                                if (imageReceiver.R0) {
                                }
                                if (ag3Var.j0 > 0.0f) {
                                }
                                ag3Var2 = ag3Var;
                                if (ag3Var2.D0 != 0.0f) {
                                }
                                if (ag3Var2.x1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (ag3Var2.t2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (ag3Var2.u1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z17) {
                                }
                                z7 = ag3Var2.z3;
                                if (!z7) {
                                }
                                float f3522 = ag3Var2.y3;
                                if (z7) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            f19 = M7;
                            rectF = rectF2;
                            trbVar4 = trbVar2;
                            uf3Var4 = uf3Var3;
                            xf3Var3 = xf3Var5;
                            i18 = alpha2;
                            f16 = 1.0f;
                            ed4.f(e);
                            this.f3.getPaint().setAlpha(i18);
                            canvas3.restore();
                            canvas3.save();
                            boolean z2322 = xf3Var3.m;
                            int i2922 = this.b3;
                            float f3222 = xf3Var3.l;
                            if (!z2322) {
                            }
                            if (!z10) {
                            }
                            A -= hl.M(Z() ? 10.0f : 11.0f);
                            canvas3.translate(this.e3, A);
                            staticLayout3 = this.g3;
                            if (staticLayout3 != null) {
                            }
                            canvas3.restore();
                            if (this.g3 != null) {
                            }
                            if (this.i3 != null) {
                            }
                            if (this.K0 != 0) {
                            }
                            float f33222 = 12.5f;
                            if (ag3Var3.l4) {
                            }
                            trbVar3 = trbVar4;
                            if (ag3Var3.c1) {
                            }
                            if (ag3Var3.k1 != 2) {
                            }
                            i7 = 17;
                            if (ag3Var3.k4) {
                            }
                            z4 = z11 ? 1 : 0;
                            if (!ag3Var3.z3) {
                            }
                            if (!xd6.a0) {
                            }
                            xrb.Y0.setAlpha((int) (ag3Var3.y3 * 255.0f));
                            jf0.s(ag3Var3.E3, ag3Var3.D3, xrb.Y0);
                            xrb.Y0.draw(canvas3);
                            float f34222 = ag3Var3.T3.e;
                            if (ag3Var3.u3) {
                            }
                            ag3Var = ag3Var3;
                            f10 = f16;
                            if (ag3Var.I3) {
                            }
                            if (ag3Var.S1 > 0) {
                            }
                            a3dVar = ag3Var.u0;
                            if (a3dVar != null) {
                            }
                            i15 = i13;
                            r12 = z11;
                            if (i15 != -1) {
                            }
                            z5 = ag3Var.c2;
                            imageReceiver = ag3Var.Z1;
                            if (z5) {
                            }
                            z6 = ag3Var.y;
                            sf3Var = ag3Var.v0;
                            if (z6) {
                            }
                            if (ag3Var.c2) {
                            }
                            if (imageReceiver.R0) {
                            }
                            if (ag3Var.j0 > 0.0f) {
                            }
                            ag3Var2 = ag3Var;
                            if (ag3Var2.D0 != 0.0f) {
                            }
                            if (ag3Var2.x1 != 0.0f) {
                            }
                            if (z2) {
                            }
                            if (ag3Var2.t2) {
                            }
                            f11 = 0.0f;
                            i10 = 1;
                            if (ag3Var2.u1 != f11) {
                            }
                            canvas2 = canvas;
                            if (z17) {
                            }
                            z7 = ag3Var2.z3;
                            if (!z7) {
                            }
                            float f35222 = ag3Var2.y3;
                            if (z7) {
                            }
                        }
                    }
                    this.f3.getPaint().setAlpha(i18);
                    canvas3.restore();
                } else {
                    f19 = M7;
                    rectF = rectF2;
                    trbVar4 = trbVar2;
                    uf3Var4 = uf3Var3;
                    xf3Var3 = xf3Var5;
                    f16 = 1.0f;
                }
                canvas3.save();
                boolean z23222 = xf3Var3.m;
                int i29222 = this.b3;
                float f32222 = xf3Var3.l;
                A = !z23222 ? se4.A(f16, f32222, f19, i29222) : uv6.B(f16, f32222, f19, i29222);
                if (((!z10 && !qia.l1) || Z()) && U()) {
                    A -= hl.M(Z() ? 10.0f : 11.0f);
                }
                canvas3.translate(this.e3, A);
                staticLayout3 = this.g3;
                if (staticLayout3 != null && xf3Var3.l > 0.0f) {
                    int alpha32 = staticLayout3.getPaint().getAlpha();
                    this.g3.getPaint().setAlpha((int) (alpha32 * xf3Var3.l));
                    this.g3.draw(canvas3);
                    this.g3.getPaint().setAlpha(alpha32);
                }
                canvas3.restore();
                if (this.g3 != null && (((i17 = this.k2) >= 0 || (xf3Var3.l > 0.0f && (i17 = xf3Var3.n) >= 0)) && (t0 = xrb.t0(i17)) != null)) {
                    canvas3.save();
                    t0.b(fn2.o(xrb.u0(xrb.p9), (int) (Color.alpha(r4) * xf3Var3.l)));
                    boolean z242 = xf3Var3.m;
                    int i312 = this.b3;
                    float f362 = xf3Var3.l;
                    A2 = !z242 ? se4.A(f16, f362, f19, i312) : uv6.B(f16, f362, f19, i312);
                    if (((!z10 && !qia.l1) || Z()) && U()) {
                        A2 -= hl.M(Z() ? 10.0f : 11.0f);
                    }
                    if (i17 != 1 || i17 == 4) {
                        canvas3.translate(this.D4, A2 + (i17 == 1 ? hl.M(f16) : 0));
                    } else {
                        canvas3.translate(this.D4, ((hl.M(18.0f) - t0.getIntrinsicHeight()) / f13) + A2);
                    }
                    t0.draw(canvas3);
                    invalidate();
                    canvas3.restore();
                }
            } else {
                rectF = rectF2;
                trbVar4 = trbVar2;
                uf3Var4 = uf3Var3;
                xf3Var3 = xf3Var2;
                f16 = 1.0f;
            }
            if (this.i3 != null) {
                canvas3.save();
                if (this.c0 == null) {
                    this.c0 = new Paint(1);
                }
                bb1 bb1Var = this.d0;
                if (bb1Var == null) {
                    bb1Var = new bb1(this);
                    this.d0 = bb1Var;
                    z15 = false;
                    final boolean z25 = false ? 1 : 0;
                    bb1Var.h = new Runnable(this) { // from class: rf3
                        public final /* synthetic */ ag3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = z25;
                            ag3 ag3Var4 = this.b;
                            switch (b3) {
                                case 0:
                                    wf3 wf3Var = ag3Var4.e0;
                                    if (wf3Var != null) {
                                        wf3Var.o(ag3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    wf3 wf3Var2 = ag3Var4.e0;
                                    if (wf3Var2 != null) {
                                        wf3Var2.v(ag3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    final byte b3 = 1;
                    Runnable runnable = new Runnable(this) { // from class: rf3
                        public final /* synthetic */ ag3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            ag3 ag3Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    wf3 wf3Var = ag3Var4.e0;
                                    if (wf3Var != null) {
                                        wf3Var.o(ag3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    wf3 wf3Var2 = ag3Var4.e0;
                                    if (wf3Var2 != null) {
                                        wf3Var2.v(ag3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    bb1Var.l = true;
                    bb1Var.j = runnable;
                } else {
                    z15 = false;
                }
                if (this.g0 && this.N4 != 0 && ((i16 = this.k1) == 0 || i16 == 7 || i16 == 8)) {
                    int o = fn2.o(this.b0.getColor(), xrb.h1() ? 36 : 26);
                    bb1Var.g.setColor(o);
                    hf0 hf0Var = bb1Var.e;
                    if (hf0Var != null) {
                        xrb.F1(hf0Var, o, true);
                    }
                    bb1 bb1Var2 = this.d0;
                    bb1Var2.i = z15;
                    bb1Var2.c = z15 ? 1 : 0;
                    int i32 = this.N4;
                    if (i32 != 0 && i32 > 0) {
                        float f37 = this.b3;
                        if (((!z10 && !qia.l1) || Z()) && U()) {
                            f37 -= hl.M(Z() ? 10.0f : 11.0f);
                        }
                        RectF rectF3 = hl.P;
                        float primaryHorizontal = this.f3.getPrimaryHorizontal(z15 ? 1 : 0) + hl.M(f13) + this.c3;
                        float f38 = this.c3;
                        StaticLayout staticLayout8 = this.f3;
                        rectF3.set(primaryHorizontal, f37, (staticLayout8.getPrimaryHorizontal(Math.min(staticLayout8.getText().length(), this.N4)) + f38) - hl.M(3.0f), this.h3 - hl.M(4.0f));
                        rectF3.inset(-hl.M(8.0f), -hl.M(4.0f));
                        if (rectF3.right > rectF3.left) {
                            this.d0.a(rectF3);
                        }
                    }
                    float lineLeft = this.i3.getLineLeft(z15 ? 1 : 0);
                    RectF rectF4 = hl.P;
                    rectF4.set(this.d3 + lineLeft + hl.M(f13), hl.M(f13) + this.h3, this.i3.getLineWidth(z15 ? 1 : 0) + this.d3 + lineLeft + hl.M(12.0f), this.i3.getHeight() + this.h3);
                    rectF4.inset(-hl.M(8.0f), -hl.M(3.0f));
                    this.d0.a(rectF4);
                    bb1 bb1Var3 = this.d0;
                    bb1Var3.c(canvas3, bb1Var3.g);
                    hf0 hf0Var2 = bb1Var3.e;
                    if (hf0Var2 != null) {
                        hf0Var2.draw(canvas3);
                    }
                    xrb.t1.setAlpha(lq7.I1);
                    jf0.u(xrb.t1, rectF4.right - hl.M(18.0f), dp1.z(rectF4.height(), xrb.t1.getIntrinsicHeight(), f13, rectF4.top));
                    xrb.t1.draw(canvas3);
                }
                canvas3.translate(this.d3, this.h3);
                ArrayList arrayList2 = this.m3;
                if (arrayList2.isEmpty()) {
                    b = 3;
                    hta.g(canvas3, this.i3);
                    StaticLayout staticLayout9 = this.i3;
                    hm.drawAnimatedEmojis(canvas3, staticLayout9, this.p3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, S(3, staticLayout9.getPaint().getColor()));
                } else {
                    try {
                        canvas3.save();
                        hta.d(canvas3, arrayList2);
                        hta.g(canvas3, this.i3);
                        staticLayout2 = this.i3;
                        b = 3;
                    } catch (Exception e6) {
                        e = e6;
                        b = 3;
                    }
                    try {
                        hm.drawAnimatedEmojis(canvas3, staticLayout2, this.p3, -0.075f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, S(3, staticLayout2.getPaint().getColor()));
                        canvas3.restore();
                        for (int i33 = z15 ? 1 : 0; i33 < arrayList2.size(); i33++) {
                            hta htaVar2 = (hta) arrayList2.get(i33);
                            htaVar2.i(this.i3.getPaint().getColor());
                            htaVar2.draw(canvas3);
                        }
                    } catch (Exception e7) {
                        e = e7;
                        ed4.f(e);
                        canvas.restore();
                        z11 = z15;
                        if (this.K0 != 0) {
                        }
                        float f332222 = 12.5f;
                        if (ag3Var3.l4) {
                        }
                        trbVar3 = trbVar4;
                        if (ag3Var3.c1) {
                        }
                        if (ag3Var3.k1 != 2) {
                        }
                        i7 = 17;
                        if (ag3Var3.k4) {
                        }
                        z4 = z11 ? 1 : 0;
                        if (!ag3Var3.z3) {
                        }
                        if (!xd6.a0) {
                        }
                        xrb.Y0.setAlpha((int) (ag3Var3.y3 * 255.0f));
                        jf0.s(ag3Var3.E3, ag3Var3.D3, xrb.Y0);
                        xrb.Y0.draw(canvas3);
                        float f342222 = ag3Var3.T3.e;
                        if (ag3Var3.u3) {
                        }
                        ag3Var = ag3Var3;
                        f10 = f16;
                        if (ag3Var.I3) {
                        }
                        if (ag3Var.S1 > 0) {
                        }
                        a3dVar = ag3Var.u0;
                        if (a3dVar != null) {
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                        z5 = ag3Var.c2;
                        imageReceiver = ag3Var.Z1;
                        if (z5) {
                        }
                        z6 = ag3Var.y;
                        sf3Var = ag3Var.v0;
                        if (z6) {
                        }
                        if (ag3Var.c2) {
                        }
                        if (imageReceiver.R0) {
                        }
                        if (ag3Var.j0 > 0.0f) {
                        }
                        ag3Var2 = ag3Var;
                        if (ag3Var2.D0 != 0.0f) {
                        }
                        if (ag3Var2.x1 != 0.0f) {
                        }
                        if (z2) {
                        }
                        if (ag3Var2.t2) {
                        }
                        f11 = 0.0f;
                        i10 = 1;
                        if (ag3Var2.u1 != f11) {
                        }
                        canvas2 = canvas;
                        if (z17) {
                        }
                        z7 = ag3Var2.z3;
                        if (!z7) {
                        }
                        float f352222 = ag3Var2.y3;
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
            if (this.K0 != 0) {
                int i34 = (this.T2 ? 1 : 0) + (this.R2 ? 2 : z11 ? 1 : 0) + (this.S2 ? 4 : z11 ? 1 : 0);
                int i35 = this.y4;
                if (i35 >= 0 && i35 != i34 && !this.A4) {
                    I(i35, i34);
                }
                boolean z26 = this.A4;
                if (z26) {
                    i34 = this.w4;
                }
                boolean z27 = (i34 & 1) != 0 ? true : z11 ? 1 : 0;
                boolean z28 = (i34 & 2) != 0 ? true : z11 ? 1 : 0;
                boolean z29 = (i34 & 4) != 0 ? true : z11 ? 1 : 0;
                if (z26) {
                    int i36 = this.x4;
                    boolean z30 = (i36 & 1) != 0 ? true : z11 ? 1 : 0;
                    boolean z31 = (i36 & 2) != 0 ? true : z11 ? 1 : 0;
                    i8 = 4;
                    if ((i36 & 4) != 0) {
                        z13 = z29;
                        z14 = true;
                    } else {
                        z13 = z29;
                        z14 = z11 ? 1 : 0;
                    }
                    if (z27 || z30 || !z14 || z31 || !z28 || !z13) {
                        K(canvas, z30, z31, z14, false, f16 - this.z4);
                        K(canvas, z27, z28, z13, false, this.z4);
                    } else {
                        K(canvas, z27, z28, z13, true, this.z4);
                    }
                    ag3Var3 = this;
                    canvas3 = canvas;
                } else {
                    i8 = 4;
                    canvas3 = canvas;
                    K(canvas3, z27, z28, z29, false, 1.0f);
                    ag3Var3 = this;
                }
                ag3Var3.y4 = (ag3Var3.T2 ? 1 : 0) + (ag3Var3.R2 ? 2 : z11 ? 1 : 0) + (ag3Var3.S2 ? i8 : z11 ? 1 : 0);
            } else {
                canvas3 = canvas;
                ag3Var3 = this;
                i8 = 4;
            }
            float f3322222 = 12.5f;
            if (ag3Var3.l4) {
                int M8 = hl.M((z10 || qia.l1) ? 12.5f : 15.5f);
                if (((!z10 && !qia.l1) || ag3Var3.Z()) && ag3Var3.U()) {
                    M8 -= hl.M(9.0f);
                }
                ul ulVar = ag3Var3.p4;
                if (ulVar != null) {
                    ulVar.setBounds(ag3Var3.y2 - hl.M(19.0f), hl.M(-1.0f) + M8, ag3Var3.y2 - hl.M(2.0f), hl.M(16.0f) + M8);
                    trbVar3 = trbVar4;
                    ulVar.k(Integer.valueOf(xrb.v0(xrb.z9, trbVar3)));
                    ulVar.draw(canvas3);
                    boolean z32 = (!ag3Var3.c1 || ag3Var3.a1 || ag3Var3.R0) ? true : z11 ? 1 : 0;
                    if (ag3Var3.k1 != 2 || ((!z32 && ag3Var3.d1 <= 0.0f) || ag3Var3.k4 || !((b2 = ag3Var3.q4) == 0 || b2 == b))) {
                        i7 = 17;
                    } else {
                        float f39 = ag3Var3.d1;
                        if (z32) {
                            if (f39 != f16) {
                                float f40 = f39 + 0.10666667f;
                                ag3Var3.d1 = f40;
                                if (f40 > f16) {
                                    ag3Var3.d1 = f16;
                                } else {
                                    ag3Var3.invalidate();
                                }
                            }
                        } else if (f39 != 0.0f) {
                            float f41 = f39 - 0.10666667f;
                            ag3Var3.d1 = f41;
                            if (f41 < 0.0f) {
                                ag3Var3.d1 = 0.0f;
                            } else {
                                ag3Var3.invalidate();
                            }
                        }
                        float M9 = ((ag3Var3.m4 || ag3Var3.q4 == b) ? ag3Var3.J2 : ag3Var3.I2) - hl.M((z10 || qia.l1) ? 0.0f : f16);
                        float M10 = hl.M(qia.l1 ? 13.5f : 17.5f);
                        if (((!z10 && !qia.l1) || ag3Var3.Z()) && ag3Var3.U()) {
                            M10 -= hl.M(ag3Var3.Z() ? 8.0f : 9.0f);
                        }
                        jf0.u(xrb.b1, M9, M10);
                        jf0.u(xrb.c1, M9, M10);
                        i7 = 17;
                        or3.d(xrb.d1, xrb.b1.getBounds().exactCenterX() + hl.M(2.0f), xrb.b1.getBounds().exactCenterY(), 17);
                        if (ag3Var3.d1 != f16) {
                            canvas3.save();
                            float f42 = ag3Var3.d1;
                            canvas3.scale(f42, f42, xrb.b1.getBounds().centerX(), xrb.b1.getBounds().centerY());
                            if (ag3Var3.R0) {
                                xrb.d1.setAlpha((int) (ag3Var3.d1 * 255.0f));
                                xrb.d1.draw(canvas3);
                                xrb.d1.setAlpha(lq7.d4);
                            } else if (ag3Var3.c1) {
                                xrb.c1.setAlpha((int) (ag3Var3.d1 * 255.0f));
                                xrb.c1.draw(canvas3);
                                xrb.c1.setAlpha(lq7.d4);
                            } else {
                                xrb.b1.setAlpha((int) (ag3Var3.d1 * 255.0f));
                                xrb.b1.draw(canvas3);
                                xrb.b1.setAlpha(lq7.d4);
                            }
                            canvas3.restore();
                        } else if (ag3Var3.R0) {
                            xrb.d1.draw(canvas3);
                        } else if (ag3Var3.c1) {
                            xrb.c1.draw(canvas3);
                        } else {
                            xrb.b1.draw(canvas3);
                        }
                    }
                    if (ag3Var3.k4) {
                        float M11 = hl.M((z10 || qia.l1) ? 13.5f : 16.5f);
                        if (((!z10 && !qia.l1) || ag3Var3.Z()) && ag3Var3.U()) {
                            M11 -= hl.M(9.0f);
                        }
                        jf0.u(xrb.e1, ag3Var3.I2 - hl.M(f16), M11);
                        jf0.u(xrb.i1, ag3Var3.I2 - hl.M(f16), M11);
                        xrb.e1.draw(canvas3);
                        xrb.i1.draw(canvas3);
                        tbVar2 = tbVar;
                    } else if (ag3Var3.m4) {
                        int M12 = hl.M((z10 || qia.l1) ? 12.5f : 15.5f);
                        if (((!z10 && !qia.l1) || ag3Var3.Z()) && ag3Var3.U()) {
                            M12 -= hl.M(9.0f);
                        }
                        ul ulVar2 = ag3Var3.o4;
                        if (ulVar2 != null) {
                            tbVar2 = tbVar;
                            tbVar2.setTranslationX((f24 + ag3Var3.I2) - hl.M(2.0f));
                            tbVar2.setTranslationY((f9 + M12) - hl.M(4.0f));
                            if (ag3Var3.j0 > 0.0f) {
                                ulVar2.setBounds(ag3Var3.I2 - hl.M(2.0f), M12 - hl.M(4.0f), hl.M(20.0f) + ag3Var3.I2, hl.M(22.0f) + (M12 - hl.M(4.0f)));
                                ulVar2.draw(canvas3);
                                z12 = z11 ? 1 : 0;
                            } else {
                                z12 = true;
                            }
                            ulVar2.k(Integer.valueOf(xrb.v0(xrb.z9, trbVar3)));
                        } else {
                            tbVar2 = tbVar;
                            Drawable drawable2 = mo8.d().e;
                            int M13 = ag3Var3.I2 - hl.M(f16);
                            if (!z10 && !qia.l1) {
                                f3322222 = 15.5f;
                            }
                            jf0.s(M13, hl.M(f3322222), drawable2);
                            drawable2.draw(canvas3);
                            z12 = z11 ? 1 : 0;
                        }
                        z4 = z12;
                        if (!ag3Var3.z3 || ag3Var3.y3 != 0.0f) {
                            if (!xd6.a0) {
                                Paint paintReorderGradient = ag3Var3.getPaintReorderGradient();
                                paintReorderGradient.setAlpha((int) (ag3Var3.y3 * 255.0f));
                                canvas3.save();
                                canvas3.translate(ag3Var3.E3 - hl.M(f15), ag3Var3.D3);
                                float f43 = f15;
                                canvas.drawRect(0.0f, 0.0f, jl9.f(f43, ag3Var3.E3, ag3Var3.getMeasuredWidth()), hl.M(f43), paintReorderGradient);
                                canvas3 = canvas;
                                canvas3.restore();
                            }
                            xrb.Y0.setAlpha((int) (ag3Var3.y3 * 255.0f));
                            jf0.s(ag3Var3.E3, ag3Var3.D3, xrb.Y0);
                            xrb.Y0.draw(canvas3);
                        }
                        float f3422222 = ag3Var3.T3.e;
                        if (ag3Var3.u3) {
                            RectF rectF5 = rectF;
                            if (((ag3Var3.H3 || ag3Var3.c4) && ag3Var3.M3) || ag3Var3.W3 != f16 || ag3Var3.d4 || ag3Var3.X3 != f16 || ag3Var3.e4 || f3422222 > 0.0f) {
                                boolean V = ag3Var3.V();
                                canvas3 = canvas;
                                f10 = f16;
                                L(canvas3, V, ag3Var3.N3, ag3Var3.O3, ag3Var3.R3, 1.0f, false);
                                ag3Var = this;
                                if (ag3Var.c4) {
                                    xrb.v0.setAlpha((int) ((f10 - ag3Var.y3) * 255.0f));
                                    if (ag3Var.j4 != null) {
                                        rectF5.set(ag3Var.f4, ag3Var.N3, hl.M(12.666f) + r1 + ag3Var.i4, hl.M(20.666f) + ag3Var.N3);
                                        canvas3.drawRoundRect(rectF5, rectF5.height() / 2.0f, rectF5.height() / 2.0f, (!V || ag3Var.l1 == 0) ? xrb.v0 : xrb.x0);
                                        xrb.L0.setAlpha((int) ((f10 - ag3Var.y3) * 255.0f));
                                        canvas3.save();
                                        canvas3.translate(hl.M(6.333f) + ag3Var.f4, hl.M(4.0f) + ag3Var.N3);
                                        ag3Var.j4.draw(canvas3);
                                        canvas3.restore();
                                    } else {
                                        Drawable drawable3 = xrb.m1;
                                        drawable3.setAlpha((int) ((f10 - ag3Var.y3) * 255.0f));
                                        or3.d(drawable3, hl.M(10.333f) + ag3Var.f4, hl.M(10.333f) + ag3Var.N3, i7);
                                        drawable3.draw(canvas3);
                                    }
                                }
                                if (ag3Var.d4 || ag3Var.X3 != f10) {
                                    f17 = 10.333f;
                                    rectF5.set(ag3Var.g4, ag3Var.N3, hl.M(20.666f) + r1, hl.M(20.666f) + ag3Var.N3);
                                    float f44 = ag3Var.X3;
                                    if (f44 == f10) {
                                        f44 = f10;
                                    } else if (!ag3Var.d4) {
                                        f44 = f10 - f44;
                                    }
                                    Drawable drawable4 = V ? xrb.q1 : xrb.n1;
                                    drawable4.setAlpha((int) ((f10 - ag3Var.y3) * 255.0f));
                                    or3.d(drawable4, hl.M(10.333f) + r1, hl.M(10.333f) + ag3Var.N3, i7);
                                    or3.b(canvas3, drawable4, f44);
                                } else {
                                    f17 = 10.333f;
                                }
                                if ((ag3Var.e4 || f3422222 > 0.0f) && f3422222 != 0.0f) {
                                    rectF5.set(ag3Var.h4, ag3Var.N3, hl.M(20.666f) + r1, hl.M(20.666f) + ag3Var.N3);
                                    Drawable drawable5 = V ? xrb.r1 : xrb.o1;
                                    drawable5.setAlpha((int) ((f10 - ag3Var.y3) * 255.0f));
                                    or3.d(drawable5, hl.M(f17) + r1, hl.M(f17) + ag3Var.N3, i7);
                                    or3.b(canvas3, drawable5, f3422222);
                                }
                                if (ag3Var.I3) {
                                    if (ag3Var.K3 == null) {
                                        ag3Var.K3 = (LayerDrawable) ag3Var.getContext().getDrawable(R.drawable.dialog_gram_transfer).mutate();
                                    }
                                    int v012 = xrb.v0(ag3Var.V() ? xrb.V8 : xrb.U8, trbVar3);
                                    if (ag3Var.L3 != v012) {
                                        Drawable drawable6 = ag3Var.K3.getDrawable(z11 ? 1 : 0);
                                        ag3Var.L3 = v012;
                                        drawable6.setColorFilter(new PorterDuffColorFilter(v012, PorterDuff.Mode.SRC_IN));
                                    }
                                    int M14 = ((hl.M(20.666f) - hl.M(28.0f)) / 2) + ag3Var.N3;
                                    LayerDrawable layerDrawable = ag3Var.K3;
                                    int i37 = ag3Var.J3;
                                    layerDrawable.setBounds(i37, M14, hl.M(28.0f) + i37, hl.M(28.0f) + M14);
                                    ag3Var.K3.setAlpha((int) ((f10 - ag3Var.y3) * 255.0f));
                                    ag3Var.K3.draw(canvas3);
                                }
                                if (ag3Var.S1 > 0) {
                                    float f45 = xf3Var3.l;
                                    if (f45 != f10) {
                                        if (f45 > 0.0f) {
                                            canvas.saveLayerAlpha(0.0f, 0.0f, ag3Var.getWidth(), ag3Var.getHeight(), (int) ((f10 - f45) * 255.0f), 31);
                                            canvas3 = canvas;
                                            if (xf3Var3.m) {
                                                M = -hl.M(14.0f);
                                                f18 = xf3Var3.l;
                                            } else {
                                                M = hl.M(14.0f);
                                                f18 = xf3Var3.l;
                                            }
                                            canvas3.translate(0.0f, M * f18);
                                        }
                                        for (int i38 = z11 ? 1 : 0; i38 < ag3Var.S1; i38++) {
                                            if (ag3Var.V1[i38]) {
                                                if (ag3Var.U1 == null) {
                                                    Paint paint3 = new Paint(1);
                                                    ag3Var.U1 = paint3;
                                                    paint3.setShadowLayer(hl.M(1.34f), 0.0f, hl.M(0.34f), 402653184);
                                                    ag3Var.U1.setColor(z11 ? 1 : 0);
                                                }
                                                RectF rectF6 = hl.P;
                                                ImageReceiver[] imageReceiverArr = ag3Var.W1;
                                                ImageReceiver imageReceiver2 = imageReceiverArr[i38];
                                                rectF6.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), imageReceiverArr[i38].x());
                                                imageReceiverArr[i38].g(canvas3);
                                                if (ag3Var.Y1[i38]) {
                                                    Path path = ag3Var.w0;
                                                    if (path == null) {
                                                        ag3Var.w0 = new Path();
                                                    } else {
                                                        path.rewind();
                                                    }
                                                    Path path2 = ag3Var.w0;
                                                    int[] iArr = imageReceiverArr[i38].X0;
                                                    path2.addRoundRect(rectF6, iArr[z11 ? 1 : 0], iArr[1], Path.Direction.CW);
                                                    canvas3.save();
                                                    canvas3.clipPath(ag3Var.w0);
                                                    hta htaVar3 = ag3Var.x0;
                                                    if (htaVar3 == null) {
                                                        htaVar3 = new hta();
                                                        ag3Var.x0 = htaVar3;
                                                    }
                                                    htaVar3.i(fn2.o(-1, 82));
                                                    hta htaVar4 = ag3Var.x0;
                                                    ImageReceiver imageReceiver3 = imageReceiverArr[i38];
                                                    htaVar4.setBounds((int) imageReceiver3.L0, (int) imageReceiver3.M0, (int) imageReceiver3.w(), (int) imageReceiverArr[i38].x());
                                                    ag3Var.x0.draw(canvas3);
                                                    ag3Var.invalidate();
                                                    canvas3.restore();
                                                }
                                                if (ag3Var.X1[i38]) {
                                                    jf0.s((int) (imageReceiverArr[i38].r() - (xrb.T0.getIntrinsicWidth() / 2)), (int) (imageReceiverArr[i38].s() - (xrb.T0.getIntrinsicHeight() / 2)), xrb.T0);
                                                    xrb.T0.draw(canvas3);
                                                }
                                            }
                                        }
                                        if (xf3Var3.l > 0.0f) {
                                            canvas3.restore();
                                        }
                                    }
                                }
                                a3dVar = ag3Var.u0;
                                if (a3dVar != null && !a3dVar.D()) {
                                    canvas3.save();
                                    canvas3.translate(ag3Var.Z2, (ag3Var.getMeasuredHeight() - hl.M(21.66f)) - (ag3Var.t2 ? 1 : 0));
                                    ag3Var.u0.l(canvas3, ag3Var.a3 - ag3Var.Z2);
                                    canvas3.restore();
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                    canvas3.restoreToCount(i15);
                                    r12 = z11;
                                }
                            } else {
                                if (ag3Var3.F1) {
                                    canvas3.save();
                                    float a = ag3Var3.G1.a(0.05f);
                                    RectF rectF7 = ag3Var3.I1;
                                    canvas3.scale(a, a, rectF7.centerX(), rectF7.centerY());
                                    ag3Var3.H1.setColor(xrb.v0(xrb.Fi, trbVar3));
                                    canvas3.drawRoundRect(rectF7, rectF7.height() / 2.0f, rectF7.height() / 2.0f, ag3Var3.H1);
                                    mob mobVar = ag3Var3.J1;
                                    if (mobVar != null) {
                                        mobVar.c(rectF7.left + hl.M(13.0f), rectF7.centerY(), 1.0f, xrb.v0(xrb.Ji, trbVar3), canvas);
                                    }
                                    canvas.restore();
                                }
                                canvas3 = canvas;
                            }
                        } else {
                            xrb.X0.setAlpha((int) ((f16 - ag3Var3.y3) * 255.0f));
                            RectF rectF8 = rectF;
                            rectF8.set(ag3Var3.w3, ag3Var3.v3, hl.M(20.666f) + r0, hl.M(20.666f) + ag3Var3.v3);
                            float f46 = hl.p * 10.5f;
                            canvas3.drawRoundRect(rectF8, f46, f46, xrb.w0);
                            jf0.s(hl.M(4.5f) + ag3Var3.w3, hl.M(5.0f) + ag3Var3.v3, xrb.X0);
                            xrb.X0.draw(canvas3);
                        }
                        ag3Var = ag3Var3;
                        f10 = f16;
                        if (ag3Var.I3) {
                        }
                        if (ag3Var.S1 > 0) {
                        }
                        a3dVar = ag3Var.u0;
                        if (a3dVar != null) {
                            canvas3.save();
                            canvas3.translate(ag3Var.Z2, (ag3Var.getMeasuredHeight() - hl.M(21.66f)) - (ag3Var.t2 ? 1 : 0));
                            ag3Var.u0.l(canvas3, ag3Var.a3 - ag3Var.Z2);
                            canvas3.restore();
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                    } else {
                        tbVar2 = tbVar;
                        if (ag3Var3.q4 != 0) {
                            int M15 = hl.M((z10 || qia.l1) ? 12.0f : 15.0f);
                            if (((!z10 && !qia.l1) || ag3Var3.Z()) && ag3Var3.U()) {
                                M15 -= hl.M(9.0f);
                            }
                            byte b4 = ag3Var3.q4;
                            px9 px9Var = b4 != 1 ? b4 != b ? xrb.g1 : xrb.h1 : xrb.f1;
                            jf0.s(ag3Var3.I2, M15, px9Var);
                            px9Var.draw(canvas3);
                        }
                    }
                    z4 = z11 ? 1 : 0;
                    if (!ag3Var3.z3) {
                    }
                    if (!xd6.a0) {
                    }
                    xrb.Y0.setAlpha((int) (ag3Var3.y3 * 255.0f));
                    jf0.s(ag3Var3.E3, ag3Var3.D3, xrb.Y0);
                    xrb.Y0.draw(canvas3);
                    float f34222222 = ag3Var3.T3.e;
                    if (ag3Var3.u3) {
                    }
                    ag3Var = ag3Var3;
                    f10 = f16;
                    if (ag3Var.I3) {
                    }
                    if (ag3Var.S1 > 0) {
                    }
                    a3dVar = ag3Var.u0;
                    if (a3dVar != null) {
                    }
                    i15 = i13;
                    r12 = z11;
                    if (i15 != -1) {
                    }
                }
            }
            trbVar3 = trbVar4;
            if (ag3Var3.c1) {
            }
            if (ag3Var3.k1 != 2) {
            }
            i7 = 17;
            if (ag3Var3.k4) {
            }
            z4 = z11 ? 1 : 0;
            if (!ag3Var3.z3) {
            }
            if (!xd6.a0) {
            }
            xrb.Y0.setAlpha((int) (ag3Var3.y3 * 255.0f));
            jf0.s(ag3Var3.E3, ag3Var3.D3, xrb.Y0);
            xrb.Y0.draw(canvas3);
            float f342222222 = ag3Var3.T3.e;
            if (ag3Var3.u3) {
            }
            ag3Var = ag3Var3;
            f10 = f16;
            if (ag3Var.I3) {
            }
            if (ag3Var.S1 > 0) {
            }
            a3dVar = ag3Var.u0;
            if (a3dVar != null) {
            }
            i15 = i13;
            r12 = z11;
            if (i15 != -1) {
            }
        } else {
            ag3Var = this;
            i7 = 17;
            trbVar3 = trbVar2;
            uf3Var4 = uf3Var3;
            tbVar2 = tbVar;
            r12 = 0;
            f10 = 1.0f;
            i8 = 4;
            z4 = false;
            i9 = 0;
        }
        z5 = ag3Var.c2;
        imageReceiver = ag3Var.Z1;
        if (z5) {
            canvas3.save();
            float interpolation2 = uf3Var4.getInterpolation(ag3Var.d2 / 170.0f) + f10;
            canvas3.scale(interpolation2, interpolation2, imageReceiver.r(), imageReceiver.s());
        }
        z6 = ag3Var.y;
        sf3Var = ag3Var.v0;
        if (z6 && (!ag3Var.Q || (tL_forumTopic2 = ag3Var.O) == null || tL_forumTopic2.id != 1 || (v19Var = ag3Var.f2) == null || !v19Var.X || v19Var.Y)) {
            if (!ag3Var.E) {
                jb8 jb8Var = ag3Var.a2;
                if (jb8Var == null) {
                    jb8Var = new jb8();
                    ag3Var.a2 = jb8Var;
                }
                jb8Var.a((int) sf3Var.F.centerX(), (int) sf3Var.F.centerY(), (int) (sf3Var.F.width() / 2.0f));
                canvas3.save();
                canvas3.clipPath(ag3Var.a2);
                imageReceiver.k0(sf3Var.F);
                imageReceiver.g(canvas3);
                canvas3.restore();
            } else if (ag3Var.F) {
                or3.f(imageReceiver, hl.O(f10) + sf3Var.F.centerX(), sf3Var.F.centerY(), hl.M(48.0f), hl.M(48.0f));
                or3.a(canvas3, xrb.R0, imageReceiver.r(), imageReceiver.s(), hl.M(48.0f));
                imageReceiver.g(canvas3);
            } else {
                boolean z33 = ag3Var.G;
                sf3Var.r = (z33 || ag3Var.K0 != 0) ? true : r12;
                int i39 = sf3Var.z;
                if (z33) {
                    sf3Var.z = 1;
                }
                pab.h(ag3Var.I0, canvas3, imageReceiver, sf3Var);
                if (sf3Var.w) {
                    ag3Var.F();
                }
                sf3Var.z = i39;
            }
            if (!ag3Var.P0 && ((((chat = ag3Var.h2) != null && chat.linked_community_id != 0) || ((user = ag3Var.g2) != null && user.linked_community_id != 0)) && !ag3Var.F && ag3Var.O0 && !ag3Var.W())) {
                float centerX2 = sf3Var.F.centerX() + hl.M(20.33f);
                float centerY2 = sf3Var.F.centerY() + hl.M(19.0f);
                tk0Var = ag3Var.E0;
                if (tk0Var == null) {
                    tk0Var = new tk0();
                    ag3Var.E0 = tk0Var;
                }
                or3.d(tk0Var, centerX2, centerY2, i7);
                canvas3.drawCircle(ag3Var.E0.getBounds().exactCenterX(), ag3Var.E0.getBounds().exactCenterY(), hl.M(8.0f), xrb.l0(xrb.v0(xrb.d6, trbVar3)));
                ag3Var.E0.draw(canvas3);
            }
        }
        if (ag3Var.c2) {
            canvas3.restore();
        }
        if (imageReceiver.R0 && J(canvas)) {
            i9 = 1;
        }
        if (ag3Var.j0 > 0.0f || ag3Var.K0 != 0) {
            ag3Var2 = ag3Var;
        } else {
            boolean V2 = ag3Var.V();
            RectF rectF9 = sf3Var.F;
            int width = (int) (((rectF9.width() + rectF9.left) - ag3Var.P3) - hl.M(5.0f));
            RectF rectF10 = sf3Var.F;
            L(canvas3, V2, (int) ((sf3Var.F.height() + imageReceiver.M0) - hl.M(22.0f)), width, (int) (((rectF10.width() + rectF10.left) - ag3Var.Q3) - hl.M(5.0f)), ag3Var.j0, true);
            ag3Var2 = this;
        }
        if (ag3Var2.D0 != 0.0f) {
            canvas3.restore();
        }
        if (ag3Var2.x1 != 0.0f) {
            canvas3.restore();
        }
        if (z2 && ((ag3Var2.K0 != 0 || (ag3Var2.Q && (tL_forumTopic = ag3Var2.O) != null && tL_forumTopic.id == 1)) && ag3Var2.x1 == 0.0f && ag3Var2.f2 != null)) {
            canvas3.save();
            canvas3.translate(0.0f, (-ag3Var2.F3) - (ag3Var2.n * ag3Var2.j0));
            canvas3.clipRect(0.0f, (f10 - ag3Var2.f2.J) * ag3Var2.getMeasuredHeight(), ag3Var2.getMeasuredWidth(), ag3Var2.getMeasuredHeight());
            ag3Var2.f2.c(canvas3, r12);
            canvas3.restore();
        }
        if (ag3Var2.t2) {
            int M16 = (ag3Var2.u2 || (ag3Var2.K0 != 0 && ag3Var2.n1)) ? r12 : hl.M(ag3Var2.J);
            if (ag3Var2.j0 != f10) {
                int alpha4 = xrb.j0.getAlpha();
                float f47 = ag3Var2.j0;
                if (f47 != 0.0f) {
                    xrb.j0.setAlpha((int) ((f10 - f47) * alpha4));
                }
                i10 = 1;
                float measuredHeight = (ag3Var2.getMeasuredHeight() - 1) - (ag3Var2.n * ag3Var2.j0);
                if (xd6.a0) {
                    canvas.drawLine(0.0f, measuredHeight, ag3Var2.getMeasuredWidth() - M16, measuredHeight, xrb.j0);
                } else {
                    canvas.drawLine(M16, measuredHeight, ag3Var2.getMeasuredWidth(), measuredHeight, xrb.j0);
                }
                f11 = 0.0f;
                if (ag3Var2.j0 != 0.0f) {
                    xrb.j0.setAlpha(alpha4);
                }
                if (ag3Var2.u1 != f11) {
                    if (Build.VERSION.SDK_INT != 24) {
                        canvas.restore();
                    } else {
                        xrb.u0.setColor(xrb.v0(xrb.d6, trbVar3));
                        canvas.drawRect(0.0f, 0.0f, ag3Var2.getMeasuredWidth(), ag3Var2.v1 * ag3Var2.u1, xrb.u0);
                        canvas.drawRect(0.0f, ag3Var2.getMeasuredHeight() - ((int) (ag3Var2.w1 * ag3Var2.u1)), ag3Var2.getMeasuredWidth(), ag3Var2.getMeasuredHeight(), xrb.u0);
                        canvas2 = canvas;
                        if (z17) {
                            float f48 = f10 - f20;
                            int measuredHeight2 = (int) (ag3Var2.getMeasuredHeight() * f48);
                            int u0 = xrb.u0(xrb.d6);
                            GradientDrawable gradientDrawable = ag3Var2.P4;
                            if (gradientDrawable == null) {
                                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, null);
                                ag3Var2.P4 = gradientDrawable;
                            }
                            if (ag3Var2.Q4 != u0) {
                                ag3Var2.Q4 = u0;
                                gradientDrawable.setColors(new int[]{u0, 16777215 & u0});
                            }
                            float a2 = xxe.a((f48 - 0.05f) * 10.0f, 0.0f, f10);
                            ag3Var2.P4.setBounds(r12, measuredHeight2, ag3Var2.getMeasuredWidth(), hl.M(6.0f) + measuredHeight2);
                            ag3Var2.P4.setAlpha((int) (a2 * 255.0f));
                            ag3Var2.P4.draw(canvas2);
                            canvas2.restore();
                        }
                        z7 = ag3Var2.z3;
                        if (!z7 || ag3Var2.y3 != 0.0f) {
                            float f3522222 = ag3Var2.y3;
                            if (z7) {
                                f12 = 0.0f;
                                if (f3522222 > 0.0f) {
                                    float f49 = f3522222 - 0.09411765f;
                                    ag3Var2.y3 = f49;
                                    if (f49 < 0.0f) {
                                        ag3Var2.y3 = 0.0f;
                                    }
                                    i9 = i10;
                                }
                                z8 = ag3Var2.n1;
                                float f50 = ag3Var2.E1;
                                if (!z8) {
                                    if (f50 > f12) {
                                        float f51 = f50 - 0.069565214f;
                                        ag3Var2.E1 = f51;
                                        if (f51 < f12) {
                                            ag3Var2.E1 = f12;
                                            f51 = 0.0f;
                                        }
                                        rb0 rb0Var = ag3Var2.b2;
                                        if (rb0Var.n == 2) {
                                            rb0Var.o = v43.h.getInterpolation(f51);
                                        }
                                        i9 = i10;
                                    }
                                    if (ag3Var2.c2) {
                                        float f52 = ag3Var2.d2 + 16.0f;
                                        ag3Var2.d2 = f52;
                                        if (f52 >= 170.0f) {
                                            ag3Var2.d2 = 170.0f;
                                            ag3Var2.c2 = r12;
                                        }
                                        i9 = i10;
                                    }
                                    z9 = ag3Var2.B1;
                                    float f53 = ag3Var2.D1;
                                    if (z9) {
                                        if (f53 == 1.0f) {
                                            ag3Var2.D1 = 0.0f;
                                            i9 = i10;
                                        }
                                        float f54 = ag3Var2.C1;
                                        if (f54 > 0.0f) {
                                            float f55 = f54 - 0.053333335f;
                                            ag3Var2.C1 = f55;
                                            if (f55 < 0.0f) {
                                                ag3Var2.C1 = 0.0f;
                                            }
                                        }
                                        i10 = i9;
                                    } else {
                                        if (f53 < 1.0f) {
                                            float f56 = f53 + 0.09411765f;
                                            ag3Var2.D1 = f56;
                                            if (f56 > 1.0f) {
                                                ag3Var2.D1 = 1.0f;
                                                i9 = i10;
                                            }
                                        }
                                        float f57 = ag3Var2.C1;
                                        if (f57 < 1.0f) {
                                            float f58 = f57 + 0.053333335f;
                                            ag3Var2.C1 = f58;
                                            if (f58 > 1.0f) {
                                                ag3Var2.C1 = 1.0f;
                                            }
                                        }
                                        i10 = i9;
                                    }
                                    tbVar2.setVisibility(!z4 ? r12 : i8);
                                    if (i10 == 0) {
                                        ag3Var2.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                if (f50 < 1.0f) {
                                    float f59 = f50 + 0.069565214f;
                                    ag3Var2.E1 = f59;
                                    if (f59 > 1.0f) {
                                        ag3Var2.E1 = 1.0f;
                                        f59 = 1.0f;
                                    }
                                    rb0 rb0Var2 = ag3Var2.b2;
                                    if (rb0Var2.n == 2) {
                                        rb0Var2.o = v43.h.getInterpolation(f59);
                                    }
                                    i9 = i10;
                                }
                                if (ag3Var2.c2) {
                                }
                                z9 = ag3Var2.B1;
                                float f532 = ag3Var2.D1;
                                if (z9) {
                                }
                                tbVar2.setVisibility(!z4 ? r12 : i8);
                                if (i10 == 0) {
                                }
                            } else if (f3522222 < 1.0f) {
                                float f60 = f3522222 + 0.09411765f;
                                ag3Var2.y3 = f60;
                                if (f60 > 1.0f) {
                                    ag3Var2.y3 = 1.0f;
                                }
                                i9 = i10;
                            }
                        }
                        f12 = 0.0f;
                        z8 = ag3Var2.n1;
                        float f502 = ag3Var2.E1;
                        if (!z8) {
                        }
                    }
                }
                canvas2 = canvas;
                if (z17) {
                }
                z7 = ag3Var2.z3;
                if (!z7) {
                }
                float f35222222 = ag3Var2.y3;
                if (z7) {
                }
            }
        }
        f11 = 0.0f;
        i10 = 1;
        if (ag3Var2.u1 != f11) {
        }
        canvas2 = canvas;
        if (z17) {
        }
        z7 = ag3Var2.z3;
        if (!z7) {
        }
        float f352222222 = ag3Var2.y3;
        if (z7) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        v19 v19Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (Y() && (v19Var = this.f2) != null && qia.m1 && v19Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!Y() && this.E4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_chat_preview, xd6.M0(2131754936, null)));
            }
        }
        za zaVar = this.r2;
        if (zaVar == null || !zaVar.a.q) {
            return;
        }
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.j0 != 0.0f || this.Q || this.G || !this.v0.a(this, motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5;
        if (this.I0 == 0 && this.H0 == null) {
            return;
        }
        tb tbVar = this.n4;
        if (tbVar != null) {
            tbVar.layout(0, 0, hl.M(22.0f), hl.M(22.0f));
        }
        if (this.r2 != null) {
            byte b = this.J;
            boolean z2 = this.s2;
            int M2 = hl.M(b - ((z2 || qia.l1) ? (byte) 29 : (byte) 27));
            if (this.l0) {
                i5 = hl.M(8.0f);
                M = (getMeasuredHeight() - this.r2.getMeasuredHeight()) >> 1;
            } else {
                if (xd6.a0) {
                    M2 = (i3 - i) - M2;
                }
                int i6 = M2;
                M = hl.M(this.V + ((z2 || qia.l1) ? 6 : 0));
                i5 = i6;
            }
            za zaVar = this.r2;
            zaVar.layout(i5, M, zaVar.getMeasuredWidth() + i5, this.r2.getMeasuredHeight() + M);
        }
        int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
        if (measuredWidth != this.L4 || this.B0) {
            this.B0 = false;
            this.L4 = measuredWidth;
            try {
                z();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        tb tbVar = this.n4;
        if (tbVar != null) {
            tbVar.measure(View.MeasureSpec.makeMeasureSpec(hl.M(22.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(22.0f), TLObject.FLAG_30));
        }
        za zaVar = this.r2;
        if (zaVar != null) {
            zaVar.measure(View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), TLObject.FLAG_30));
        }
        if (this.Q) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.s2;
            setMeasuredDimension(size, hl.M(((z || qia.l1) ? this.L : this.K) + ((!U() || ((z || qia.l1) && !Z())) ? (byte) 0 : Z() ? this.N : this.M)) + (this.t2 ? 1 : 0));
            this.R = false;
            if (this.Q && !U()) {
                z();
                if (this.S) {
                    this.R = true;
                    z();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), H());
        this.v1 = 0;
        this.w1 = getMeasuredHeight();
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        a77 captionMessage;
        TLRPC.User X1;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.M0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.K0 == 1) {
            sb.append(xd6.M0(2131754121, null));
            sb.append(". ");
        } else {
            if (this.i2 != null) {
                sb.append(xd6.M0(2131754772, null));
                sb.append(". ");
            }
            if (!this.Q || this.O == null) {
                TLRPC.User user = this.g2;
                if (user != null) {
                    if (jfc.B(user)) {
                        sb.append(xd6.M0(2131745985, null));
                    } else if (jfc.u(this.g2)) {
                        sb.append(xd6.M0(2131754237, null));
                    } else {
                        if (this.g2.bot) {
                            sb.append(xd6.M0(2131753141, null));
                            sb.append(". ");
                        }
                        TLRPC.User user2 = this.g2;
                        if (user2.self) {
                            sb.append(xd6.M0(2131745621, null));
                        } else {
                            sb.append(wv2.m(0, user2.first_name, user2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    TLRPC.Chat chat = this.h2;
                    if (chat != null) {
                        if (chat.broadcast) {
                            sb.append(xd6.M0(2131754900, null));
                        } else {
                            sb.append(xd6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.h2.title);
                        sb.append(". ");
                    }
                }
            } else {
                sb.append(xd6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.O.title);
                sb.append(". ");
            }
        }
        if (this.k4) {
            sb.append(xd6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.a1) {
            sb.append(xd6.M0(2131754824, null));
            sb.append(". ");
        }
        if (a0()) {
            sb.append(xd6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.T0;
        if (i > 0) {
            sb.append(xd6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.V0;
        if (i2 > 0) {
            sb.append(xd6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.W0 > 0) {
            sb.append(xd6.M0(2131754836, null));
            sb.append(". ");
        }
        a77 a77Var = this.g1;
        if (a77Var == null || this.K0 != 0) {
            accessibilityEvent.setContentDescription(sb);
            setContentDescription(sb);
            return;
        }
        int i3 = this.S0;
        if (i3 == 0) {
            i3 = a77Var.k.date;
        }
        String s = xd6.s(i3, true);
        if (this.g1.N3()) {
            sb.append(xd6.a0("AccDescrSentDate", null, 2131754760, s));
        } else {
            sb.append(xd6.a0("AccDescrReceivedDate", null, 2131754784, s));
        }
        sb.append(". ");
        if (this.h2 != null && !this.g1.N3() && this.g1.p3() && this.g1.k.action == null && (X1 = ef7.s1(this.G0).X1(Long.valueOf(this.g1.k.from_id.user_id))) != null) {
            sb.append(wv2.m(0, X1.first_name, X1.last_name));
            sb.append(". ");
        }
        if (this.i2 == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.g1.v);
            if (!this.g1.F3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                if (sb2.length() > 0) {
                    sb2.append(". ");
                }
                sb2.append(captionMessage.z);
            }
            StaticLayout staticLayout = this.f3;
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
        if (this.j0 != 0.0f || this.Q || this.G || !this.v0.a(this, motionEvent)) {
            wf3 wf3Var = this.e0;
            if (wf3Var == null || wf3Var.m()) {
                if (this.F1) {
                    boolean contains = this.I1.contains(motionEvent.getX(), motionEvent.getY());
                    int action = motionEvent.getAction();
                    w41 w41Var = this.G1;
                    if (action == 0 || motionEvent.getAction() == 2) {
                        w41Var.c(contains);
                    } else {
                        if (w41Var.i && motionEvent.getAction() == 1) {
                            lk3 lk3Var = this.L1;
                            if (lk3Var != null) {
                                lk3Var.a(this.g2);
                            }
                            w41Var.c(false);
                            return true;
                        }
                        if (w41Var.i && motionEvent.getAction() == 3) {
                            w41Var.c(false);
                            return true;
                        }
                    }
                }
                if (this.g0) {
                    bb1 bb1Var = this.d0;
                    if (bb1Var != null) {
                        if (this.i3 != null) {
                            int i = this.k1;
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
        gk3 gk3Var;
        if (i != R.id.acc_action_chat_preview || (gk3Var = this.E4) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        gk3Var.b5(this);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (getParent() != null && getParent().isLayoutRequested()) {
            getParent().requestLayout();
        }
        super.requestLayout();
    }

    public void setArchivedPullAnimation(v19 v19Var) {
        this.f2 = v19Var;
    }

    public void setBottomClip(int i) {
        this.w1 = i;
    }

    public void setClipProgress(float f) {
        this.u1 = f;
        invalidate();
    }

    public void setCurrentDialogId(long j) {
        this.I0 = j;
    }

    public void setCustomMessage(String str) {
        if (TextUtils.equals(this.J0, str)) {
            return;
        }
        this.J0 = str;
        z();
        requestLayout();
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.J0 = str;
    }

    public void setDialog(vf3 vf3Var) {
        this.H0 = vf3Var;
        this.m1 = 0;
        k0(0, true);
        E();
        D();
        C();
        F();
    }

    public void setDialogCellDelegate(wf3 wf3Var) {
        this.e0 = wf3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.r4 != z) {
            invalidate();
        }
        this.r4 = z;
    }

    public void setIsTransitionSupport(boolean z) {
        this.k0 = z;
    }

    public void setMoving(boolean z) {
        this.r = z;
    }

    public void setOpenBotButton(boolean z) {
        if (this.F1 == z) {
            return;
        }
        if (this.J1 == null) {
            this.J1 = new mob(xd6.M0(2131752996, null), 14.0f, hl.o());
        }
        this.F1 = z;
        this.G1.c(false);
    }

    public void setPinForced(boolean z) {
        this.C3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            z();
        }
        invalidate();
    }

    public void setPreloader(ok3 ok3Var) {
        this.t4 = ok3Var;
    }

    public void setRightFragmentOpenedProgress(float f) {
        if (this.j0 != f) {
            this.j0 = f;
            invalidate();
        }
    }

    public void setSliding(boolean z) {
        this.y1 = z;
    }

    public void setTitleOverride(String str) {
        this.M0 = str;
    }

    public void setTopClip(int i) {
        this.v1 = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f == this.x1) {
            return;
        }
        this.x1 = f;
        p59 p59Var = this.z1;
        if (p59Var != null && f == 0.0f) {
            p59Var.O(true, 0.0f);
            this.A1 = false;
            this.n1 = qia.m1;
            this.C1 = 0.0f;
            this.y1 = false;
        }
        float f2 = this.x1;
        if (f2 != 0.0f) {
            this.y1 = true;
        } else {
            this.D1 = 0.0f;
            this.C1 = 0.0f;
            this.B1 = false;
        }
        if (this.y1 && !this.x) {
            boolean z = this.B1;
            boolean z2 = Math.abs(f2) >= ((float) getMeasuredWidth()) * 0.45f;
            this.B1 = z2;
            if (z != z2 && this.n1 == qia.m1) {
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
        }
        invalidate();
    }

    public void setVisible(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            if (z) {
                invalidate();
            }
        }
    }

    @Override // qrb
    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.I0 == 0 && this.H0 == null) {
                    return;
                }
                k0(0, true);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final CharSequence y(CharSequence charSequence) {
        if (this.S1 <= 0) {
            return charSequence;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.insert(0, (CharSequence) " ");
        valueOf.setSpan(new yf3(hl.M(((this.M4 + 2) * this.S1) + 3)), 0, 1, 33);
        return valueOf;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(143:15|(1:17)|18|(1:2016)(1:24)|25|(1:2015)(1:29)|30|(1:32)|33|(1:2014)(1:37)|38|(1:40)|41|(1:43)(1:2007)|44|(7:46|(1:48)|49|50|(1:52)|53|54)(1:2006)|55|(1:57)(1:2005)|58|(9:60|(2:62|(2:974|(1:976)(1:977))(2:66|(1:68)(1:973)))(4:978|(1:995)(1:982)|983|(2:991|(1:993)(1:994))(2:987|(1:989)(1:990)))|69|(3:71|(1:73)(4:960|(1:962)|963|(1:968)(1:967))|74)(3:969|(1:971)|972)|75|(1:77)(1:959)|78|(1:80)(1:(1:957)(1:958))|81)(38:996|(2:2001|(1:2003)(1:2004))(2:1000|(1:1002)(1:2000))|1003|(1:(2:1006|(2:1014|(1:1016)(1:1017))(2:1010|(1:1012)(1:1013))))(1:(37:1920|(3:1922|(1:1924)(2:1931|(1:1933)(2:1934|(1:1936)(5:1937|(1:1949)(1:1941)|1942|(1:1948)(1:1946)|1947)))|1925)(2:1950|(8:1952|(1:1954)(2:1972|(1:1974)(12:1975|(2:1977|(2:1979|(6:1981|1956|(2:1958|(2:1960|(3:1964|1965|(2:1967|(1:1969)(1:1970)))))|1971|1965|(0)))(1:1997))(1:1998)|1982|(1:1996)(1:1986)|1987|(1:1995)(1:1993)|1994|1956|(0)|1971|1965|(0)))|1955|1956|(0)|1971|1965|(0))(1:1999))|1926|(1:1930)|1019|(1:1023)|1024|(6:1026|(1:1028)(1:1902)|1029|(1:1031)(1:1901)|1032|(1:1036))(2:1903|(5:1908|(1:1910)(1:1916)|1911|(1:1913)(1:1915)|1914)(1:1907))|1037|(27:1039|(1:(2:1044|(22:1046|(1:1048)|1050|1051|(11:1053|(1:1055)(1:1297)|1056|(3:(1:1059)|1060|(1:1062))|1063|(1:1065)(1:1296)|1066|(1:1068)(1:1295)|1069|(2:1071|(1:1074))|1075)(2:1298|(1:1300)(3:(6:1302|(1:1304)(1:1873)|1305|(1:1307)(1:1872)|(1:1309)(1:1871)|1310)(1:1874)|1311|(4:1819|(7:1835|(2:1863|(1:1865)(1:(2:1867|(1:1869))(1:1870)))(1:1839)|1840|(2:1842|(3:1846|(1:1848)(1:1850)|1849))(2:1860|(1:1862))|1851|(1:1859)(1:1855)|1856)(2:1825|(2:1834|1831)(1:1829))|1830|1831)(3:1315|(1:1317)(2:1319|(2:1321|(1:1323)(2:1324|(1:1326)(3:1327|(2:1329|(1:1331)(2:1332|(1:1334)(2:1335|(1:1337)(2:1338|(2:1340|(1:1342)(1:1343))))))(2:1345|(3:1349|(1:1355)(1:1353)|1354))|1344)))(12:1356|(1:1358)(1:1818)|1359|(2:1373|(2:1375|(9:1377|(8:1379|(1:1381)(3:1811|(1:1813)(1:1815)|1814)|(1:1383)(7:1394|(4:1396|(4:1398|(2:1400|(2:1402|(1:1404)(2:1408|(1:1410)(1:1411))))|1412|(1:1414)(2:1415|(1:1417)(2:1418|(1:1420)(1:1421))))(1:1422)|1405|1406)(2:1423|(8:1434|(1:(2:1449|(23:1480|(1:1810)(1:1488)|1489|(6:1564|(2:1566|(5:1568|(1:1570)|1803|(1:1805)|1807))|1809|1572|(8:1581|(2:1583|(5:1585|(4:1587|(1:1589)|1591|(2:1593|(1:1595)))|1596|1591|(0))(2:1597|(4:1604|(2:1606|(2:1611|(1:1613)(2:1614|(1:1616)(1:1617))))|1618|(2:1657|(3:1659|(2:1661|(1:1663)(1:1665))(2:1666|(1:1668)(1:1669))|1664)(2:1670|(3:1672|(3:(1:1675)(1:1679)|1676|1677)(3:1680|(1:1682)(1:1684)|1683)|1678)(5:1685|(5:1687|(2:1689|(3:1691|(1:1693)(1:1706)|1694))|1707|(0)(0)|1694)(2:1708|(1:1710)(2:1711|(2:1713|(1:1718)(1:1717))(2:1719|(2:1721|(1:1726)(1:1725))(2:1727|(1:1729)(2:1730|(1:1732)(2:1733|(1:1735)(2:1736|(3:1751|(4:1759|(1:1761)|1762|(2:1764|(3:1766|(1:1768)(1:1770)|1769)))(2:1755|(1:1757))|1758)(2:1740|(4:1742|(2:1744|(1:1746))(1:1749)|1747|1748)(1:1750)))))))))|1695|(2:1700|(2:1702|(1:1704)))|1699)))(4:1622|(1:1624)(2:1645|(1:1647)(2:1648|(1:1650)(2:1651|(2:1653|(1:1655)(1:1656)))))|1625|(3:1637|(3:1639|(1:1641)(1:1643)|1642)|1644)(4:1629|(1:1631)|(1:1635)|1636)))(1:1603)))|1771|(1:1773)(1:1802)|1774|(7:1776|(3:1793|(1:1795)|1796)(2:1780|(1:1782))|1783|(1:1785)(1:1792)|1786|(2:1788|(1:1790))|1791)|1797|(2:1799|(1:1801)))|1580)|1499|(1:1501)|1502|(2:1510|(16:1512|(1:1516)|1517|1518|1519|(1:1555)(5:1525|1526|1527|1528|1529)|1530|(1:1534)|1535|(4:1537|(1:1539)|1540|(1:1542)(1:1543))|1544|1442|1385|(1:1387)(2:1390|(1:1392)(2:1393|1389))|1388|1389))|1556|1518|1519|(2:1521|1551)|1555|1530|(2:1532|1534)|1535|(0)|1544|1442|1385|(0)(0)|1388|1389)(4:1455|(2:1457|(3:(1:1460)(1:1466)|1461|1462)(3:1467|(1:1469)(1:1471)|1470))(2:1472|(2:1477|(1:1479))(1:1476))|1463|(1:1465)))(1:1448))(1:1440)|1441|1442|1385|(0)(0)|1388|1389)(3:1427|(1:1433)(1:1431)|1432))|1407|1385|(0)(0)|1388|1389)|1384|1385|(0)(0)|1388|1389)|1816|(0)(0)|1384|1385|(0)(0)|1388|1389)))|1817|1816|(0)(0)|1384|1385|(0)(0)|1388|1389))|1318)))|1076|(3:1092|(1:1096)|1097)|1098|(10:1100|(1:1102)(2:1288|(1:1290)(2:1291|(1:1293)))|1103|(3:1279|(1:1287)(1:1285)|1286)(6:1107|(3:1109|(1:(1:1112)(1:1254))(1:1255)|1113)(9:1256|(1:1258)(2:1272|(1:1274)(2:1275|(1:1277)(1:1278)))|1259|(1:1261)(1:1271)|1262|(1:1264)(1:1270)|1265|(1:1267)(1:1269)|1268)|1114|(2:1119|(3:1121|(1:1123)(2:1214|(1:1216)(2:1217|(4:1219|(3:1221|(1:1223)(1:1227)|1224)(2:1228|(3:1230|(1:1242)(1:1234)|1235)(3:1243|(1:1251)(1:1249)|1250))|1225|1226)(1:1252)))|1124))|1253|1124)|1125|(2:1129|(1:1131)(1:(4:1133|(1:1135)|1136|(1:1138))))|1139|1140|(2:1143|(1:1145)(88:1146|(5:1148|(4:1150|(1:1152)|1153|(4:1155|1156|(1:1160)|1161))(2:1163|(4:1165|(1:1167)|1168|(1:1170)(1:1171))(4:1172|(1:1181)(3:1176|(1:1178)(1:1180)|1179)|(2:1158|1160)|1161))|1162|(0)|1161)(5:1182|(4:1184|(1:1186)(2:1187|(1:1189)(2:1190|(2:1204|(4:1206|(1:1208)|1209|(1:1211)(1:1212))(1:1213))(2:1194|(1:1196)(2:1197|(1:1199)(3:1200|(1:1202)|1203)))))|(0)|1161)|1156|(0)|1161)|83|(4:85|(1:87)(1:954)|88|(1:90)(1:953))(1:955)|91|(3:93|(1:95)(1:951)|96)(1:952)|97|(1:99)(1:950)|100|(3:102|(1:104)(1:106)|105)|107|(2:109|(1:111)(1:937))(2:938|(2:940|(2:942|(1:944)(1:945))(2:946|(1:948)(1:949))))|112|(1:936)(1:120)|121|(1:(4:899|(1:901)(2:905|(1:907))|902|(1:904))(2:908|(2:910|(1:912))(2:913|(2:915|(1:917))(2:918|(4:920|(2:922|(1:924)(1:928))(1:929)|925|(1:927))))))(4:125|(1:127)|128|(1:130))|131|(1:133)|134|135|136|(1:138)|139|(1:141)|142|(6:144|145|146|147|(1:149)(1:891)|150)(1:895)|151|(1:153)(1:890)|154|(1:156)|157|(1:889)(1:163)|164|(1:166)(1:888)|167|(1:887)(1:171)|172|173|(5:860|(1:862)(1:885)|863|(2:864|(5:866|(1:868)(1:882)|869|(2:880|881)(2:877|878)|879)(1:883))|884)(9:177|(1:179)(1:859)|180|181|(1:183)(1:858)|184|(1:186)(1:857)|187|(2:188|(5:190|(1:192)(1:206)|193|(2:204|205)(2:201|202)|203)(1:207)))|208|(1:210)(1:856)|211|(1:213)|214|(1:222)|223|(2:225|(1:227)(1:228))|229|(3:231|(1:233)(1:718)|234)(1:(7:753|(4:755|(1:757)(1:852)|758|759)(1:853)|(6:761|(1:763)(1:850)|764|(3:766|(1:768)(1:844)|769)(3:845|(1:847)(1:849)|848)|770|771)(1:851)|772|(2:774|(4:776|(3:778|(1:780)(1:782)|781)|783|(3:785|(1:787)(1:789)|788))(5:790|(3:792|(1:794)(1:796)|795)|797|(3:799|(1:801)(1:803)|802)|804))|805|(2:807|(6:809|(1:811)|812|(3:814|(1:816)(1:818)|817)|819|(3:821|(1:823)(1:825)|824))(7:826|(1:828)|829|(3:831|(1:833)(1:835)|834)|836|(3:838|(1:840)(1:842)|841)|843)))(2:725|(1:752)(6:737|(1:751)(2:741|(1:743)(1:750))|744|(1:746)(1:749)|747|748)))|235|(1:717)(1:255)|256|(14:258|(1:284)(1:262)|263|(1:267)|268|(1:270)|271|(1:273)|274|(1:276)|277|(1:279)(1:283)|280|(1:282))|(7:(1:287)|288|(1:290)|291|(1:304)(1:295)|296|(1:300))|305|(1:716)(1:309)|310|(3:316|(1:318)(1:320)|319)|321|(3:(1:651)(1:326)|327|(2:328|(1:330)(1:331)))(1:(16:678|679|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701))(2:655|(4:660|(1:670)(1:664)|665|(2:666|(1:668)(1:669)))(1:659)))|332|(1:334)|335|336|337|(1:339)(1:649)|340|341|342|343|(2:345|(1:361)(6:349|350|351|352|353|354))|362|363|(4:615|616|(3:618|(2:641|642)|639)|643)|365|(2:613|614)(5:369|(3:603|(1:605)|380)|373|(1:599)(1:379)|380)|381|(8:582|(2:585|586)|587|588|589|(1:591)(1:595)|592|593)(6:385|(2:387|(1:391))|392|393|394|395)|396|397|398|399|400|(9:(8:405|(1:407)|408|(1:410)|411|(1:453)(1:(2:447|(1:449)(1:450))(2:422|(1:424)(2:430|(1:432)(2:433|(3:435|(1:(1:438)(1:440))(1:441)|439)(1:442)))))|425|(2:427|(1:429)))|454|(3:458|(1:(1:467)(2:460|(1:462)(2:463|464)))|(1:466))|468|(3:472|(1:(1:481)(2:474|(1:476)(2:477|478)))|(1:480))|482|(2:488|(1:490))|491|(4:495|(1:497)|498|499))(9:(8:520|(1:522)|523|(4:525|(1:527)|528|(1:530))|531|(1:533)|534|(1:536)(2:537|(1:539)))|540|(4:544|(1:546)|547|548)|549|(4:553|(1:555)|556|557)|558|(4:562|(1:564)|565|566)|567|(1:571))|500|(3:(1:514)(1:509)|510|(1:512)(1:513))|515|516))|1142)|1294|1103|(1:1105)|1279|(1:1281)|1287|1286|1125|(3:1127|1129|(0)(0))|1139|1140|(0)|1142)))|1875|(2:1877|(2:1879|(22:1881|(1:1883)|1050|1051|(0)(0)|1076|(10:1078|1080|1082|1084|1086|1088|1090|1092|(2:1094|1096)|1097)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)))|1885|(22:1887|(1:1889)|1050|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|1891|(1:1893)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|1895|(2:1897|(1:1899))|1875|(0)|1885|(0)|1891|(0)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142))|1018|1019|(2:1021|1023)|1024|(0)(0)|1037|(0)|1895|(0)|1875|(0)|1885|(0)|1891|(0)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|82|83|(0)(0)|91|(0)(0)|97|(0)(0)|100|(0)|107|(0)(0)|112|(1:114)|930|932|936|121|(1:123)|(0)(0)|131|(0)|134|135|136|(0)|139|(0)|142|(0)(0)|151|(0)(0)|154|(0)|157|(1:159)|889|164|(0)(0)|167|(1:169)|887|172|173|(1:175)|860|(0)(0)|863|(3:864|(0)(0)|879)|884|208|(0)(0)|211|(0)|214|(68:216|218|220|222|223|(0)|229|(0)(0)|235|(1:237)|717|256|(0)|(0)|305|(1:307)|716|310|(49:312|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(1:367)|607|609|611|613|614|381|(1:383)|580|582|(2:585|586)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(6:502|504|(1:507)|514|510|(0)(0))|515|516)|714|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(0)|607|609|611|613|614|381|(0)|580|582|(0)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(0)|515|516)|854|218|220|222|223|(0)|229|(0)(0)|235|(0)|717|256|(0)|(0)|305|(0)|716|310|(0)|714|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(0)|607|609|611|613|614|381|(0)|580|582|(0)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(0)|515|516) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:(2:678|679)|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701)) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:678|679|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701)) */
    /* JADX WARN: Code restructure failed: missing block: B:1049:0x062d, code lost:
    
        if (r3.reply_to_msg_id == 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1571:0x0b2c, code lost:
    
        if (r42.id == r14) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1590:0x0b81, code lost:
    
        if (r51.Q != false) goto L594;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1705:0x0f5f, code lost:
    
        if (a77.O2(r51.g1.k.rich_message.blocks.get(0)) != false) goto L773;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1806:0x0b3a, code lost:
    
        if (gd2.n0(r51.h2) == false) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1808:0x0b42, code lost:
    
        if (up4.l(r51.g1) != false) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1884:0x0653, code lost:
    
        if (r2.post_messages == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1890:0x065f, code lost:
    
        if (r2.kicked != false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1894:0x0669, code lost:
    
        if (r51.Q == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1900:0x0639, code lost:
    
        if (r51.T0 != 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x24eb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x2481, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x2482, code lost:
    
        r8 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x23f6, code lost:
    
        if (gd2.g(r51.G0, r51.h2) != false) goto L1756;
     */
    /* JADX WARN: Code restructure failed: missing block: B:645:0x24f3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x24f4, code lost:
    
        r14 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x235d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:706:0x220c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:707:0x220d, code lost:
    
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:708:0x220f, code lost:
    
        r2 = r42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:709:0x2215, code lost:
    
        ed4.f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:710:0x2212, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:896:0x1a48, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:897:0x1a49, code lost:
    
        r32 = 36.0f;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1026:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x17a0  */
    /* JADX WARN: Removed duplicated region for block: B:1039:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:1053:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:1078:0x12d3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x17bd  */
    /* JADX WARN: Removed duplicated region for block: B:1100:0x134e  */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x1378  */
    /* JADX WARN: Removed duplicated region for block: B:1127:0x150f  */
    /* JADX WARN: Removed duplicated region for block: B:1131:0x1520  */
    /* JADX WARN: Removed duplicated region for block: B:1132:0x1529  */
    /* JADX WARN: Removed duplicated region for block: B:1143:0x1567  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x185c  */
    /* JADX WARN: Removed duplicated region for block: B:1158:0x16c8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x1880  */
    /* JADX WARN: Removed duplicated region for block: B:1281:0x14da  */
    /* JADX WARN: Removed duplicated region for block: B:1298:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x1947  */
    /* JADX WARN: Removed duplicated region for block: B:1383:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:1387:0x11b5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x195b  */
    /* JADX WARN: Removed duplicated region for block: B:1390:0x11c5  */
    /* JADX WARN: Removed duplicated region for block: B:1394:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x1960 A[Catch: Exception -> 0x1a48, TryCatch #10 {Exception -> 0x1a48, blocks: (B:136:0x1952, B:139:0x195c, B:141:0x1960, B:142:0x196a, B:144:0x196e), top: B:135:0x1952 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x196e A[Catch: Exception -> 0x1a48, TRY_LEAVE, TryCatch #10 {Exception -> 0x1a48, blocks: (B:136:0x1952, B:139:0x195c, B:141:0x1960, B:142:0x196a, B:144:0x196e), top: B:135:0x1952 }] */
    /* JADX WARN: Removed duplicated region for block: B:1532:0x1141  */
    /* JADX WARN: Removed duplicated region for block: B:1537:0x1152  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x19a9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x19b2 A[Catch: Exception -> 0x1a46, TryCatch #11 {Exception -> 0x1a46, blocks: (B:147:0x1976, B:150:0x198a, B:151:0x1996, B:154:0x19ac, B:156:0x19b2, B:157:0x19be, B:159:0x19d1, B:161:0x19d7, B:164:0x19e8, B:166:0x19ec, B:167:0x1a26, B:169:0x1a2a, B:171:0x1a31, B:172:0x1a3a, B:888:0x1a05), top: B:146:0x1976 }] */
    /* JADX WARN: Removed duplicated region for block: B:1593:0x0b8f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x19d1 A[Catch: Exception -> 0x1a46, TryCatch #11 {Exception -> 0x1a46, blocks: (B:147:0x1976, B:150:0x198a, B:151:0x1996, B:154:0x19ac, B:156:0x19b2, B:157:0x19be, B:159:0x19d1, B:161:0x19d7, B:164:0x19e8, B:166:0x19ec, B:167:0x1a26, B:169:0x1a2a, B:171:0x1a31, B:172:0x1a3a, B:888:0x1a05), top: B:146:0x1976 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x19ec A[Catch: Exception -> 0x1a46, TryCatch #11 {Exception -> 0x1a46, blocks: (B:147:0x1976, B:150:0x198a, B:151:0x1996, B:154:0x19ac, B:156:0x19b2, B:157:0x19be, B:159:0x19d1, B:161:0x19d7, B:164:0x19e8, B:166:0x19ec, B:167:0x1a26, B:169:0x1a2a, B:171:0x1a31, B:172:0x1a3a, B:888:0x1a05), top: B:146:0x1976 }] */
    /* JADX WARN: Removed duplicated region for block: B:1693:0x0d81  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x1a2a A[Catch: Exception -> 0x1a46, TryCatch #11 {Exception -> 0x1a46, blocks: (B:147:0x1976, B:150:0x198a, B:151:0x1996, B:154:0x19ac, B:156:0x19b2, B:157:0x19be, B:159:0x19d1, B:161:0x19d7, B:164:0x19e8, B:166:0x19ec, B:167:0x1a26, B:169:0x1a2a, B:171:0x1a31, B:172:0x1a3a, B:888:0x1a05), top: B:146:0x1976 }] */
    /* JADX WARN: Removed duplicated region for block: B:1706:0x0d85  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x1a6c  */
    /* JADX WARN: Removed duplicated region for block: B:1877:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:1887:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:1893:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:1897:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:1903:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:1958:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:1967:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x1c95  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x1cc1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x1cce  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x1cfa  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x1d22  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x204c  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x2085  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x210f  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x2163  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x2176  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x218e  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x2191  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x21a2  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x2284  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x22a3 A[Catch: Exception -> 0x22f2, TryCatch #7 {Exception -> 0x22f2, blocks: (B:337:0x229d, B:339:0x22a3, B:649:0x22ef), top: B:336:0x229d }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x2308 A[Catch: Exception -> 0x235d, TryCatch #8 {Exception -> 0x235d, blocks: (B:343:0x2302, B:345:0x2308, B:347:0x230c, B:349:0x2330, B:354:0x2356, B:359:0x2310, B:361:0x2316), top: B:342:0x2302 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x23b7 A[Catch: Exception -> 0x24b7, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x24b7, blocks: (B:616:0x2365, B:618:0x2377, B:620:0x237d, B:622:0x2381, B:624:0x2389, B:626:0x238f, B:628:0x2393, B:630:0x2397, B:632:0x239b, B:634:0x239f, B:636:0x23a3, B:641:0x23ad, B:367:0x23b7, B:371:0x23da, B:375:0x23fe, B:377:0x2402, B:379:0x2415, B:383:0x2449, B:387:0x248c, B:389:0x249d, B:391:0x24a3, B:582:0x2453, B:585:0x2459, B:603:0x23e6, B:605:0x23ee, B:609:0x23c1, B:611:0x23c5, B:613:0x23ca), top: B:615:0x2365 }] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x2449 A[Catch: Exception -> 0x24b7, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x24b7, blocks: (B:616:0x2365, B:618:0x2377, B:620:0x237d, B:622:0x2381, B:624:0x2389, B:626:0x238f, B:628:0x2393, B:630:0x2397, B:632:0x239b, B:634:0x239f, B:636:0x23a3, B:641:0x23ad, B:367:0x23b7, B:371:0x23da, B:375:0x23fe, B:377:0x2402, B:379:0x2415, B:383:0x2449, B:387:0x248c, B:389:0x249d, B:391:0x24a3, B:582:0x2453, B:585:0x2459, B:603:0x23e6, B:605:0x23ee, B:609:0x23c1, B:611:0x23c5, B:613:0x23ca), top: B:615:0x2365 }] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x2511  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x2836  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x2875  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x287b  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x2732  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x2457 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:591:0x246d  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x2470  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x2365 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:649:0x22ef A[Catch: Exception -> 0x22f2, TRY_LEAVE, TryCatch #7 {Exception -> 0x22f2, blocks: (B:337:0x229d, B:339:0x22a3, B:649:0x22ef), top: B:336:0x229d }] */
    /* JADX WARN: Removed duplicated region for block: B:652:0x21c3  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x2224  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x2234 A[LOOP:12: B:699:0x222f->B:701:0x2234, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:702:0x2280 A[EDGE_INSN: B:702:0x2280->B:332:0x2280 BREAK  A[LOOP:12: B:699:0x222f->B:701:0x2234], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:719:0x1d5a  */
    /* JADX WARN: Removed duplicated region for block: B:856:0x1cac  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x16e2  */
    /* JADX WARN: Removed duplicated region for block: B:862:0x1be1  */
    /* JADX WARN: Removed duplicated region for block: B:866:0x1c46  */
    /* JADX WARN: Removed duplicated region for block: B:883:0x1c8e A[EDGE_INSN: B:883:0x1c8e->B:884:0x1c8e BREAK  A[LOOP:13: B:864:0x1c41->B:879:0x1c7a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:885:0x1c02  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x1a05 A[Catch: Exception -> 0x1a46, TryCatch #11 {Exception -> 0x1a46, blocks: (B:147:0x1976, B:150:0x198a, B:151:0x1996, B:154:0x19ac, B:156:0x19b2, B:157:0x19be, B:159:0x19d1, B:161:0x19d7, B:164:0x19e8, B:166:0x19ec, B:167:0x1a26, B:169:0x1a2a, B:171:0x1a31, B:172:0x1a3a, B:888:0x1a05), top: B:146:0x1976 }] */
    /* JADX WARN: Removed duplicated region for block: B:890:0x19ab  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x1994  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x18ac  */
    /* JADX WARN: Removed duplicated region for block: B:908:0x18e1  */
    /* JADX WARN: Removed duplicated region for block: B:938:0x17e7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x1742  */
    /* JADX WARN: Removed duplicated region for block: B:950:0x1781  */
    /* JADX WARN: Removed duplicated region for block: B:952:0x176c  */
    /* JADX WARN: Removed duplicated region for block: B:955:0x1732  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x1771  */
    /* JADX WARN: Type inference failed for: r0v689 */
    /* JADX WARN: Type inference failed for: r0v690 */
    /* JADX WARN: Type inference failed for: r0v99, types: [android.graphics.drawable.Drawable[]] */
    /* JADX WARN: Type inference failed for: r12v31, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r4v25, types: [android.text.StaticLayout] */
    /* JADX WARN: Type inference failed for: r51v0, types: [ag3, android.view.View] */
    /* JADX WARN: Type inference failed for: r5v243, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r5v244, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v113, types: [android.graphics.drawable.Drawable[]] */
    /* JADX WARN: Type inference failed for: r6v120 */
    /* JADX WARN: Type inference failed for: r6v225 */
    /* JADX WARN: Type inference failed for: r6v226 */
    /* JADX WARN: Type inference failed for: r6v227 */
    /* JADX WARN: Type inference failed for: r6v228 */
    /* JADX WARN: Type inference failed for: r7v127, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v129, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v55, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v65, types: [android.text.SpannableStringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void z() {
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
        boolean z3;
        CharSequence charSequence2;
        int i3;
        String str3;
        String L0;
        CharSequence charSequence3;
        boolean z4;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TL_iv.RichMessage richMessage;
        int i4;
        boolean z5;
        CharSequence charSequence4;
        CharSequence charSequence5;
        CharSequence charSequence6;
        TLRPC.Chat M0;
        TLRPC.Chat chat2;
        String str4;
        boolean z6;
        a77 a77Var;
        String str5;
        CharSequence charSequence7;
        CharSequence charSequence8;
        CharSequence K2;
        CharSequence charSequence9;
        char c2;
        String str6;
        CharSequence charSequence10;
        boolean V;
        char c3;
        int i5;
        String G;
        CharSequence charSequence11;
        a77 a77Var2;
        TLRPC.Message message;
        String str7;
        int i6;
        CharSequence l;
        CharSequence charSequence12;
        CharSequence w1;
        kp4 kp4Var;
        TLRPC.User user;
        a77 a77Var3;
        TLRPC.User user2;
        CharSequence charSequence13;
        CharSequence O;
        String str8;
        String str9;
        String str10;
        String str11;
        CharSequence charSequence14;
        String str12;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.MessagePeerReaction> arrayList2;
        CharSequence Z;
        String str13;
        a77 a77Var4;
        boolean z7;
        String str14;
        String str15;
        ef7 s1;
        String str16;
        String str17;
        String str18;
        CharSequence V2;
        CharSequence charSequence15;
        String str19;
        int i7;
        CharSequence charSequence16;
        CharSequence charSequence17;
        CharSequence charSequence18;
        String str20;
        String str21;
        CharSequence k;
        CharSequence charSequence19;
        int i8;
        boolean z8;
        String str22;
        String str23;
        String str24;
        String str25;
        boolean z9;
        boolean z10;
        a77 a77Var5;
        TLRPC.Message message2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        a77 a77Var6;
        int i9;
        int i10;
        int y;
        byte b;
        boolean z11;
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
        a3d a3dVar;
        float f7;
        boolean z12;
        int max;
        boolean Z2;
        int M4;
        int i14;
        ImageReceiver[] imageReceiverArr2;
        a77 a77Var7;
        CharSequence charSequence20;
        byte b2;
        StaticLayout staticLayout;
        boolean z13;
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
        CharSequence charSequence21;
        CharSequence charSequence22;
        CharSequence charSequence23;
        CharSequence w12;
        a77 a77Var8;
        a3d a3dVar2;
        float f8;
        int M5;
        int M6;
        a3d a3dVar3;
        int M7;
        StaticLayout staticLayout3;
        CharSequence w13;
        boolean z14;
        CharSequence charSequence24;
        String str26;
        SpannableStringBuilder Q;
        if (this.k0) {
            return;
        }
        if (this.O0 && !this.J4.a() && this.K0 == 0 && this.L0 == 0 && this.i2 == null) {
            return;
        }
        if (!this.s2) {
            boolean z15 = qia.a;
        }
        xrb.A0[0].setTextSize(hl.M(17.0f));
        xrb.B0[0].setTextSize(hl.M(17.0f));
        xrb.E0[0].setTextSize(hl.M(16.0f));
        xrb.G0[0].setTextSize(hl.M(16.0f));
        boolean z16 = true;
        xrb.A0[1].setTextSize(hl.M(16.0f));
        xrb.B0[1].setTextSize(hl.M(16.0f));
        xrb.E0[1].setTextSize(hl.M(15.0f));
        xrb.G0[1].setTextSize(hl.M(15.0f));
        TextPaint textPaint = xrb.E0[1];
        int v0 = xrb.v0(xrb.i9, this.K4);
        textPaint.linkColor = v0;
        textPaint.setColor(v0);
        this.F0 = true;
        this.M4 = (byte) 18;
        this.N0 = 0;
        String str27 = null;
        CharSequence C1 = (Z() || !(this.O0 || this.Q)) ? null : ef7.s1(this.G0).C1(this.I0, getTopicId(), true);
        this.b0 = xrb.E0[this.F0 ? 1 : 0];
        this.H2 = false;
        this.k4 = false;
        this.l4 = false;
        this.m4 = false;
        this.y0 = false;
        this.z0 = false;
        this.q4 = (byte) 0;
        this.A3 = false;
        this.S1 = 0;
        this.T1 = false;
        this.E2 = false;
        boolean z17 = (jfc.D(this.g2) || this.v2) ? false : true;
        this.k2 = -1;
        if (!Z()) {
            this.i3 = null;
        }
        setOpenBotButton(false);
        if ((this.s2 || qia.l1) && this.K0 == 0 && !Z() && !U()) {
            this.a0 = false;
            i = 2;
        } else {
            this.a0 = true;
            i = 1;
        }
        a77 a77Var9 = this.g1;
        if (a77Var9 != null) {
            a77Var9.f6(false);
        }
        a77 a77Var10 = this.g1;
        CharSequence charSequence25 = a77Var10 != null ? a77Var10.v : null;
        if (charSequence25 instanceof Spannable) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence25);
            f2 = 16.0f;
            f = 17.0f;
            for (fcc fccVar : (fcc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fcc.class)) {
                spannableStringBuilder.removeSpan(fccVar);
            }
            for (ecc eccVar : (ecc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ecc.class)) {
                spannableStringBuilder.removeSpan(eccVar);
            }
            charSequence25 = spannableStringBuilder;
        } else {
            f = 17.0f;
            f2 = 16.0f;
        }
        this.j1 = charSequence25;
        if (this.G) {
            this.A3 = true;
            z = false;
            z17 = false;
        } else {
            z = true;
        }
        vf3 vf3Var = this.H0;
        boolean z18 = z;
        if (vf3Var != null) {
            if (vf3Var.g == 2) {
                this.H2 = true;
                if (this.s2 || qia.l1) {
                    this.L2 = hl.M(12.5f);
                    if (xd6.a0) {
                        this.K2 = (getMeasuredWidth() - hl.M(this.J + 6)) - xrb.Z0.getIntrinsicWidth();
                        this.y2 = hl.M(22.0f);
                    } else {
                        this.K2 = hl.M(this.J + 6);
                        this.y2 = xrb.Z0.getIntrinsicWidth() + hl.M(this.J + 10);
                    }
                } else {
                    this.L2 = hl.M(16.5f);
                    if (xd6.a0) {
                        this.K2 = (getMeasuredWidth() - hl.M(this.J + 4)) - xrb.Z0.getIntrinsicWidth();
                        this.y2 = hl.M(18.0f);
                    } else {
                        this.K2 = hl.M(this.J + 4);
                        this.y2 = xrb.Z0.getIntrinsicWidth() + hl.M(this.J + 8);
                    }
                }
            } else {
                this.k4 = !this.o1 && vf3Var.i;
                if (this.s2 || qia.l1) {
                    if (xd6.a0) {
                        this.y2 = hl.M(22.0f);
                    } else {
                        this.y2 = hl.M(this.J + 6);
                    }
                } else if (xd6.a0) {
                    this.y2 = hl.M(18.0f);
                } else {
                    this.y2 = hl.M(this.J + 4);
                }
            }
            vf3 vf3Var2 = this.H0;
            if (vf3Var2.g == 1) {
                L0 = xd6.L0(2131750456);
                vf3 vf3Var3 = this.H0;
                if (vf3Var3.j) {
                    this.b0 = xrb.G0[this.F0 ? 1 : 0];
                    Q = Q(i, this.g1.v, null);
                    Q.setSpan(new kp4(xrb.o9, this.K4), 0, Q.length(), 33);
                } else {
                    String str28 = vf3Var3.b;
                    if (str28.length() > 150) {
                        str28 = str28.substring(0, lq7.f2);
                    }
                    Q = (this.s2 || qia.l1) ? Q(i, str28, L0) : Q(i, str28.replace('\n', ' '), L0);
                }
                CharSequence l2 = bw3.l(Q, xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                z14 = false;
                charSequence24 = l2;
            } else {
                String str29 = vf3Var2.b;
                if (vf3Var2.j) {
                    this.b0 = xrb.G0[this.F0 ? 1 : 0];
                }
                z14 = true;
                L0 = null;
                charSequence24 = str29;
            }
            c = '\n';
            str16 = xd6.e1(this.H0.h);
            byte b3 = this.H0.d;
            if (b3 != 0) {
                this.H3 = true;
                str26 = String.format("%d", Integer.valueOf(b3));
            } else {
                this.H3 = false;
                str26 = null;
            }
            vf3 vf3Var4 = this.H0;
            int i16 = vf3Var4.k;
            if (i16 == 2) {
                this.R2 = true;
                this.S2 = true;
                this.T2 = false;
            } else if (i16 == 1) {
                this.R2 = false;
                this.S2 = true;
                this.T2 = false;
            } else {
                this.T2 = false;
                this.R2 = false;
                this.S2 = false;
            }
            this.u3 = false;
            charSequence16 = vf3Var4.a;
            charSequence19 = charSequence24;
            z16 = z14;
            str20 = str26;
            str19 = null;
            str3 = null;
            z5 = z18;
            charSequence15 = "";
            i7 = -1;
        } else {
            c = '\n';
            if (this.s2 || qia.l1) {
                if (xd6.a0) {
                    this.y2 = hl.M(22.0f);
                } else {
                    this.y2 = hl.M(this.J + 6);
                }
            } else if (xd6.a0) {
                this.y2 = hl.M(18.0f);
            } else {
                this.y2 = hl.M(this.J + 4);
            }
            TLRPC.EncryptedChat encryptedChat = this.i2;
            int i17 = this.K0;
            if (encryptedChat != null) {
                if (i17 == 0) {
                    this.H2 = true;
                    if (this.s2 || qia.l1) {
                        this.L2 = hl.M(12.5f);
                        if (xd6.a0) {
                            this.K2 = (getMeasuredWidth() - hl.M(this.J + 6)) - xrb.Z0.getIntrinsicWidth();
                            this.y2 = hl.M(22.0f);
                        } else {
                            this.K2 = hl.M(this.J + 6);
                            this.y2 = xrb.Z0.getIntrinsicWidth() + hl.M(this.J + 10);
                        }
                    } else {
                        this.L2 = hl.M(16.5f);
                        if (xd6.a0) {
                            this.K2 = (getMeasuredWidth() - hl.M(this.J + 4)) - xrb.Z0.getIntrinsicWidth();
                            this.y2 = hl.M(18.0f);
                        } else {
                            this.K2 = hl.M(this.J + 4);
                            this.y2 = xrb.Z0.getIntrinsicWidth() + hl.M(this.J + 8);
                        }
                    }
                }
            } else if (i17 == 0 && !this.Q) {
                TLRPC.Chat chat3 = this.h2;
                if (chat3 != null) {
                    long c4 = ig3.c(chat3);
                    TLRPC.Chat chat4 = this.h2;
                    if (chat4.scam) {
                        this.q4 = (byte) 1;
                        xrb.f1.a();
                    } else if (chat4.fake) {
                        this.q4 = (byte) 2;
                        xrb.g1.a();
                    } else if (ig3.f(chat4.emoji_status) != 0) {
                        this.m4 = true;
                        this.E2 = true;
                        ul ulVar = this.o4;
                        ulVar.a = xd6.a0;
                        ulVar.j(ig3.f(this.h2.emoji_status), false);
                        this.o4.m(ig3.A(this.h2.emoji_status), false);
                    } else {
                        boolean z19 = this.o1;
                        this.k4 = !z19 && this.h2.verified;
                        this.l4 = (z19 || this.h2.bot_verification_icon == 0) ? false : true;
                    }
                    charSequence = charSequence25;
                    j = c4;
                    str = "%d";
                } else {
                    TLRPC.User user3 = this.g2;
                    if (user3 != null) {
                        j = ig3.c(user3);
                        TLRPC.User user4 = this.g2;
                        if (user4.scam) {
                            this.q4 = (byte) 1;
                            xrb.f1.a();
                        } else if (user4.fake) {
                            this.q4 = (byte) 2;
                            xrb.g1.a();
                        } else {
                            if (this.i2 == null) {
                                charSequence = charSequence25;
                                if (ig3.B(this.I0)) {
                                    str = "%d";
                                } else {
                                    str = "%d";
                                    if (ef7.s1(this.G0).r2(this.g2.id)) {
                                        this.q4 = (byte) 3;
                                        xrb.h1.a();
                                        if (this.q4 != 3) {
                                            ef7.s1(this.G0);
                                            if (ef7.F2(this.g2)) {
                                                long j2 = wec.h(this.G0).n;
                                                long j3 = this.g2.id;
                                                if (j2 != j3 && j3 != 0) {
                                                    z2 = true;
                                                    this.m4 = z2;
                                                    if (z2) {
                                                        Long i18 = jfc.i(this.g2);
                                                        ul ulVar2 = this.o4;
                                                        ulVar2.a = xd6.a0;
                                                        if (i18 != null) {
                                                            this.E2 = true;
                                                            ulVar2.j(i18.longValue(), false);
                                                            this.o4.m(ig3.A(this.g2.emoji_status), false);
                                                        } else {
                                                            this.E2 = true;
                                                            ulVar2.g(mo8.d().e, false);
                                                            this.o4.m(false, false);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z2 = false;
                                        this.m4 = z2;
                                        if (z2) {
                                        }
                                    }
                                }
                            } else {
                                str = "%d";
                                charSequence = charSequence25;
                            }
                            boolean z20 = this.o1;
                            this.k4 = !z20 && this.g2.verified;
                            this.l4 = (z20 || jfc.D(this.g2) || this.g2.bot_verification_icon == 0) ? false : true;
                            if (this.q4 != 3) {
                            }
                            z2 = false;
                            this.m4 = z2;
                            if (z2) {
                            }
                        }
                        str = "%d";
                        charSequence = charSequence25;
                        if (this.q4 != 3) {
                        }
                        z2 = false;
                        this.m4 = z2;
                        if (z2) {
                        }
                    } else {
                        str = "%d";
                        charSequence = charSequence25;
                        j = 0;
                    }
                }
                if (j != 0 && this.l4) {
                    this.p4.j(j, false);
                }
                i2 = this.S0;
                if (i2 == 0 && (a77Var6 = this.g1) != null) {
                    i2 = a77Var6.k.date;
                }
                if (!this.Q) {
                    boolean z21 = qu6.d0(this.G0).U(this.I0, (long) getTopicId()) != null;
                    this.l2 = z21;
                    TLRPC.DraftMessage T = !z21 ? qu6.d0(this.G0).T(this.I0, getTopicId()) : null;
                    this.m2 = T;
                    if (T != null && TextUtils.isEmpty(T.message)) {
                        this.m2 = null;
                    }
                } else if (this.O0 || this.t0) {
                    boolean z22 = qu6.d0(this.G0).U(this.I0, (long) getTopicId()) != null;
                    this.l2 = z22;
                    this.m2 = !z22 ? qu6.d0(this.G0).T(this.I0, 0L) : null;
                } else {
                    this.l2 = false;
                    this.m2 = null;
                }
                if (!this.l2) {
                    TLRPC.DraftMessage draftMessage2 = this.m2;
                    if (draftMessage2 != null) {
                        if (draftMessage2 != null && TextUtils.isEmpty(draftMessage2.message)) {
                            TLRPC.DraftMessage draftMessage3 = this.m2;
                            if (draftMessage3.rich_message == null) {
                                TLRPC.InputReplyTo inputReplyTo = draftMessage3.reply_to;
                                if (inputReplyTo != null) {
                                }
                                this.m2 = null;
                                this.l2 = false;
                                str2 = "d ";
                                if (!Z()) {
                                    this.m2 = null;
                                    this.l2 = false;
                                    this.W = true;
                                    l0();
                                    L0 = gd2.p0(this.h2) ? null : hl.V(getMessageNameString());
                                    if (gd2.p0(this.h2)) {
                                        if (i == 1) {
                                            i = 2;
                                        }
                                        L0 = null;
                                        if (i == 3) {
                                            i = 4;
                                        }
                                    }
                                    charSequence5 = R();
                                    a77 a77Var11 = this.g1;
                                    String T2 = this.g1 != null ? T(i, L0, a77Var11 != null ? ef7.s1(a77Var11.K1).E1(this.g1.k.restriction_reason) : null, true) : "";
                                    String str30 = T2;
                                    if (this.f0) {
                                        int length = T2.length();
                                        str30 = T2;
                                        str30 = T2;
                                        if (length >= 0 && L0 != null) {
                                            ?? valueOf = SpannableStringBuilder.valueOf(T2);
                                            valueOf.setSpan(new kp4(xrb.X8, this.K4), 0, Math.min(valueOf.length(), L0.length() + 1), 0);
                                            str30 = valueOf;
                                        }
                                    }
                                    this.b0 = xrb.E0[this.F0 ? 1 : 0];
                                    str3 = null;
                                    z5 = z18;
                                    charSequence4 = "";
                                    i4 = -1;
                                    str27 = str30;
                                } else if (TextUtils.isEmpty(this.J0)) {
                                    if (C1 != null) {
                                        this.j2 = C1;
                                        int intValue = ef7.s1(this.G0).D1(this.I0, getTopicId()).intValue();
                                        this.k2 = intValue;
                                        x5b t0 = xrb.t0(intValue);
                                        int M8 = t0 != null ? hl.M(3.0f) + t0.getIntrinsicWidth() : 0;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        CharSequence replace = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
                                        i3 = this.k2 == 5 ? replace.toString().indexOf("**oo**") : -1;
                                        if (i3 >= 0) {
                                            spannableStringBuilder2.append(replace).setSpan(new yf3(xrb.t0(this.k2).getIntrinsicWidth()), i3, i3 + 6, 0);
                                        } else {
                                            spannableStringBuilder2.append((CharSequence) " ").append(replace).setSpan(new yf3(M8), 0, 1, 0);
                                        }
                                        z3 = false;
                                        charSequence2 = spannableStringBuilder2;
                                    } else {
                                        this.j2 = null;
                                        this.k2 = -1;
                                        z3 = true;
                                        charSequence2 = "";
                                        i3 = -1;
                                    }
                                    if (this.l2 || this.m2 != null) {
                                        str3 = null;
                                        L0 = xd6.L0(2131751299);
                                        TLRPC.DraftMessage draftMessage4 = this.m2;
                                        if (draftMessage4 == null || !TextUtils.isEmpty(draftMessage4.message) || this.m2.rich_message != null) {
                                            TLRPC.DraftMessage draftMessage5 = this.m2;
                                            if (draftMessage5 != null && (richMessage = draftMessage5.rich_message) != null) {
                                                charSequence3 = a77.e0(richMessage, lq7.f2);
                                            } else if (this.l2) {
                                                charSequence3 = xd6.L0(2131753967);
                                            } else if (draftMessage5 != null) {
                                                String str31 = draftMessage5.message;
                                                int length2 = str31.length();
                                                charSequence3 = str31;
                                                if (length2 > 150) {
                                                    charSequence3 = str31.subSequence(0, lq7.f2);
                                                }
                                            } else {
                                                charSequence3 = "";
                                            }
                                            SpannableString spannableString = new SpannableString(charSequence3);
                                            TLRPC.DraftMessage draftMessage6 = this.m2;
                                            if (draftMessage6 != null) {
                                                qu6.i(draftMessage6, spannableString);
                                                TLRPC.DraftMessage draftMessage7 = this.m2;
                                                if (draftMessage7 != null && (arrayList = draftMessage7.entities) != null) {
                                                    TextPaint textPaint2 = this.b0;
                                                    qu6.a(textPaint2 == null ? null : textPaint2.getFontMetricsInt(), spannableString, arrayList);
                                                }
                                            } else if (this.l2) {
                                                spannableString.setSpan(new kp4(xrb.p9, this.K4), 0, spannableString.length(), 33);
                                            }
                                            SpannableStringBuilder Q2 = Q(i, hl.K2(spannableString), L0);
                                            if ((this.s2 || qia.l1) && !U()) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                                Q2.setSpan(new kp4(xrb.j9, this.K4), 0, L0.length() + 1, 33);
                                            }
                                            charSequence6 = bw3.l(Q2, xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), z4);
                                        } else if ((this.s2 || qia.l1) && !U()) {
                                            charSequence4 = charSequence2;
                                            i4 = i3;
                                            z5 = z18;
                                            charSequence5 = "";
                                            str27 = null;
                                            z16 = false;
                                        } else {
                                            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(L0);
                                            valueOf2.setSpan(new kp4(xrb.j9, this.K4), 0, L0.length(), 33);
                                            charSequence6 = valueOf2;
                                        }
                                        CharSequence charSequence26 = charSequence6;
                                        charSequence4 = charSequence2;
                                        charSequence5 = charSequence26;
                                        i4 = i3;
                                        z5 = z18;
                                        str27 = null;
                                        z16 = false;
                                    } else {
                                        if (this.i1) {
                                            this.b0 = xrb.G0[this.F0 ? 1 : 0];
                                            Z = xd6.L0(2131749040);
                                        } else {
                                            a77 a77Var12 = this.g1;
                                            if (a77Var12 != null) {
                                                String E1 = ef7.s1(a77Var12.K1).E1(this.g1.k.restriction_reason);
                                                long Z0 = this.g1.Z0();
                                                boolean D = ig3.D(Z0);
                                                str3 = null;
                                                int i19 = this.G0;
                                                if (D) {
                                                    ef7.s1(i19).X1(Long.valueOf(Z0));
                                                    M0 = null;
                                                } else {
                                                    M0 = ef7.s1(i19).M0(Long.valueOf(-Z0));
                                                }
                                                this.M3 = true;
                                                if (this.k1 == 0 && this.I0 > 0 && this.g1.O3() && (tL_messageReactions = this.g1.k.reactions) != null && (arrayList2 = tL_messageReactions.recent_reactions) != null && !arrayList2.isEmpty() && this.W0 > 0) {
                                                    TLRPC.MessagePeerReaction messagePeerReaction = this.g1.k.reactions.recent_reactions.get(0);
                                                    if (messagePeerReaction.unread) {
                                                        long j4 = messagePeerReaction.peer_id.user_id;
                                                        if (j4 != 0) {
                                                            chat2 = M0;
                                                            if (j4 != wec.h(this.G0).n) {
                                                                k89 d = k89.d(messagePeerReaction.reaction);
                                                                this.b0 = xrb.G0[this.F0 ? 1 : 0];
                                                                String str32 = d.f;
                                                                z6 = true;
                                                                if (str32 != null) {
                                                                    str4 = xd6.Z(2131746122, str32);
                                                                } else {
                                                                    String Z3 = xd6.Z(2131746122, "**reaction**");
                                                                    int indexOf = Z3.indexOf("**reaction**");
                                                                    ?? spannableStringBuilder3 = new SpannableStringBuilder(Z3.replace("**reaction**", "d"));
                                                                    long j5 = d.g;
                                                                    TextPaint textPaint3 = this.b0;
                                                                    spannableStringBuilder3.setSpan(new hm(j5, textPaint3 == null ? null : textPaint3.getFontMetricsInt()), indexOf, indexOf + 1, 0);
                                                                    str4 = spannableStringBuilder3;
                                                                    z6 = true;
                                                                }
                                                                if (z6) {
                                                                    charSequence8 = str4;
                                                                } else {
                                                                    int i20 = this.k1;
                                                                    if (i20 == 2) {
                                                                        TLRPC.Chat chat5 = this.h2;
                                                                        if (chat5 != null) {
                                                                            if (gd2.T(chat5)) {
                                                                                TLRPC.Chat chat6 = this.h2;
                                                                                if (!chat6.megagroup) {
                                                                                    int i21 = chat6.participants_count;
                                                                                    str11 = i21 != 0 ? xd6.I(i21, "Subscribers") : !gd2.t0(chat6) ? xd6.L0(2131752291).toLowerCase() : xd6.L0(2131752280).toLowerCase();
                                                                                }
                                                                            }
                                                                            TLRPC.Chat chat7 = this.h2;
                                                                            int i22 = chat7.participants_count;
                                                                            str11 = i22 != 0 ? xd6.I(i22, "Members") : chat7.has_geo ? xd6.L0(2131748388) : !gd2.t0(chat7) ? xd6.L0(2131748387).toLowerCase() : xd6.L0(2131748384).toLowerCase();
                                                                        } else {
                                                                            str11 = "";
                                                                        }
                                                                        this.M3 = false;
                                                                        str9 = str11;
                                                                    } else if (i20 == 3 && jfc.D(this.g2)) {
                                                                        gk3 gk3Var = this.E4;
                                                                        str9 = xd6.L0((gk3Var == null || !gk3Var.P0) ? 2131745616 : 2131745615);
                                                                    } else {
                                                                        boolean z23 = this.s2;
                                                                        if (!z23 && !qia.l1 && this.L0 != 0) {
                                                                            O = P();
                                                                        } else if (z23 || qia.l1 || this.K0 == 0) {
                                                                            a77 a77Var13 = this.g1;
                                                                            if (!(a77Var13.k instanceof TLRPC.TL_messageService) || (a77.D4(a77Var13) && !(this.g1.k.action instanceof TLRPC.TL_messageActionTopicCreate))) {
                                                                                this.W = true;
                                                                                l0();
                                                                                String V3 = (this.s0 || (user2 = this.g2) == null || !user2.self || this.g1.O3()) ? null : hl.V(getMessageNameString());
                                                                                if ((!this.s0 || (user = this.g2) == null || user.self || (a77Var3 = this.g1) == null || !a77Var3.O3()) && V3 == null && ((a77Var = this.g1) == null || (message = a77Var.k) == null || message.guestchat_via_from == null)) {
                                                                                    TLRPC.Chat chat8 = this.h2;
                                                                                    if (chat8 != null) {
                                                                                        long j6 = chat8.id;
                                                                                        if (j6 > 0) {
                                                                                            str5 = "d ";
                                                                                            if (chat2 != null) {
                                                                                            }
                                                                                            if (gd2.T(chat8)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str5 = "d ";
                                                                                    TLRPC.User user5 = this.g2;
                                                                                    if (user5 == null || user5.id != 489000 || (a77Var2 = this.g1) == null || a77Var2.W0() == null) {
                                                                                        boolean isEmpty = TextUtils.isEmpty(E1);
                                                                                        CharSequence charSequence27 = E1;
                                                                                        if (isEmpty) {
                                                                                            boolean D4 = a77.D4(this.g1);
                                                                                            a77 a77Var14 = this.g1;
                                                                                            if (D4) {
                                                                                                CharSequence charSequence28 = a77Var14.w;
                                                                                                if (charSequence28 != null) {
                                                                                                    charSequence11 = charSequence28;
                                                                                                    if (a77Var14.k.action instanceof TLRPC.TL_messageActionTopicCreate) {
                                                                                                        charSequence11 = charSequence28;
                                                                                                    }
                                                                                                    charSequence27 = charSequence11;
                                                                                                    if (a77Var14.i2[0] instanceof rp4) {
                                                                                                        TLRPC.TL_forumTopic f9 = ef7.s1(this.G0).h4.f(-this.g1.A0(), a77.a2(this.G0, this.g1.k, true));
                                                                                                        charSequence27 = charSequence11;
                                                                                                        if (f9 != null) {
                                                                                                            ((rp4) this.g1.i2[0]).b(f9.icon_color);
                                                                                                            charSequence27 = charSequence11;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                charSequence11 = a77Var14.v;
                                                                                                charSequence27 = charSequence11;
                                                                                                if (a77Var14.i2[0] instanceof rp4) {
                                                                                                }
                                                                                            } else {
                                                                                                TLRPC.MessageMedia messageMedia = a77Var14.k.media;
                                                                                                if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                                                                                    charSequence27 = xd6.L0(2131753932);
                                                                                                } else {
                                                                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                                                                        TLRPC.Document document = messageMedia.document;
                                                                                                        if (((document instanceof TLRPC.TL_documentEmpty) || document == null) && messageMedia.ttl_seconds != 0) {
                                                                                                            charSequence27 = messageMedia.voice ? xd6.L0(2131753914) : messageMedia.round ? xd6.L0(2131753925) : xd6.L0(2131753917);
                                                                                                        }
                                                                                                    }
                                                                                                    String str33 = "🎧 ";
                                                                                                    if (getCaptionMessage() == null || (this.g1.k.media instanceof TLRPC.TL_messageMediaPoll)) {
                                                                                                        a77 a77Var15 = this.g1;
                                                                                                        TLRPC.Message message3 = a77Var15.k;
                                                                                                        TLRPC.MessageMedia messageMedia2 = message3.media;
                                                                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPaidMedia) {
                                                                                                            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia2).extended_media.size();
                                                                                                            if (this.T1) {
                                                                                                                i5 = 1;
                                                                                                                c3 = 0;
                                                                                                                G = size > 1 ? xd6.G(size, "Media", new Object[0]) : xd6.L0(2131753918);
                                                                                                            } else {
                                                                                                                c3 = 0;
                                                                                                                i5 = 1;
                                                                                                                G = size > 1 ? xd6.G(size, "Photos", new Object[0]) : xd6.L0(2131753933);
                                                                                                            }
                                                                                                            Object[] objArr = new Object[i5];
                                                                                                            objArr[c3] = G;
                                                                                                            SpannableStringBuilder S0 = h3b.S0(xd6.Z(2131753934, objArr));
                                                                                                            this.b0 = xrb.G0[this.F0 ? 1 : 0];
                                                                                                            charSequence27 = S0;
                                                                                                        } else if (this.S1 > 1) {
                                                                                                            boolean z24 = this.T1;
                                                                                                            ArrayList arrayList3 = this.h1;
                                                                                                            String G2 = z24 ? xd6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]) : xd6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
                                                                                                            this.b0 = xrb.G0[this.F0 ? 1 : 0];
                                                                                                            charSequence27 = G2;
                                                                                                        } else {
                                                                                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                                                                                                                TLRPC.MessageFwdHeader messageFwdHeader = message3.fwd_from;
                                                                                                                if (messageFwdHeader != null) {
                                                                                                                    TLRPC.Peer peer = messageFwdHeader.from_id;
                                                                                                                    if (peer instanceof TLRPC.TL_peerChannel) {
                                                                                                                        V = gd2.U(this.G0, peer.channel_id);
                                                                                                                        charSequence10 = xd6.L0(!V ? 2131753467 : 2131753461);
                                                                                                                    }
                                                                                                                }
                                                                                                                V = gd2.V(this.h2);
                                                                                                                charSequence10 = xd6.L0(!V ? 2131753467 : 2131753461);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                                                                                                charSequence10 = xd6.L0(2131753377);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                                                                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                                                                                                                if (tL_textWithEntities2 == null || tL_textWithEntities2.entities == null) {
                                                                                                                    charSequence10 = hg3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities2.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaPoll.poll.question;
                                                                                                                    qu6.h(tL_textWithEntities3.entities, tL_textWithEntities3.text, spannableString2, -1);
                                                                                                                    qu6.a(xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString2, tL_messageMediaPoll.poll.question.entities);
                                                                                                                    charSequence10 = hg3.a(R.drawable.dialog_media_poll_20, spannableString2, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                                                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                                                                                                                if (tL_textWithEntities4 == null || tL_textWithEntities4.entities == null) {
                                                                                                                    charSequence10 = hg3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities4.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_messageMediaToDo.todo.title;
                                                                                                                    qu6.h(tL_textWithEntities5.entities, tL_textWithEntities5.text, spannableString3, -1);
                                                                                                                    qu6.a(xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString3, tL_messageMediaToDo.todo.title.entities);
                                                                                                                    charSequence10 = hg3.a(R.drawable.dialog_media_checklist_20, spannableString3, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                                                                                charSequence10 = hg3.a(R.drawable.dialog_media_game_20, messageMedia2.game.title, false);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice) {
                                                                                                                charSequence10 = messageMedia2.title;
                                                                                                            } else if (a77Var15.D == 14) {
                                                                                                                charSequence10 = se4.r("🎧 ", a77Var15.w1(true), " - ", this.g1.y1(true));
                                                                                                            } else if (!(messageMedia2 instanceof TLRPC.TL_messageMediaStory) || !messageMedia2.via_mention) {
                                                                                                                if (!a77Var15.r2() || TextUtils.isEmpty(this.g1.k.message)) {
                                                                                                                    SpannableString spannableString4 = new SpannableString(charSequence);
                                                                                                                    a77 a77Var16 = this.g1;
                                                                                                                    if (a77Var16 != null) {
                                                                                                                        a77Var16.T5();
                                                                                                                    }
                                                                                                                    a77 a77Var17 = this.g1;
                                                                                                                    Pattern pattern = qu6.U1;
                                                                                                                    qu6.h(a77Var17.k.entities, a77Var17.v, spannableString4, lq7.m4);
                                                                                                                    a77 a77Var18 = this.g1;
                                                                                                                    charSequence9 = spannableString4;
                                                                                                                    if (a77Var18 != null) {
                                                                                                                        TLRPC.Message message4 = a77Var18.k;
                                                                                                                        charSequence9 = spannableString4;
                                                                                                                        if (message4 != null) {
                                                                                                                            ArrayList<TLRPC.MessageEntity> arrayList4 = message4.entities;
                                                                                                                            TextPaint textPaint4 = this.b0;
                                                                                                                            qu6.a(textPaint4 == null ? null : textPaint4.getFontMetricsInt(), spannableString4, arrayList4);
                                                                                                                            charSequence9 = spannableString4;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    CharSequence charSequence29 = this.g1.c2;
                                                                                                                    int measuredWidth = getMeasuredWidth() - hl.M(this.J + 23);
                                                                                                                    a77 a77Var19 = this.g1;
                                                                                                                    charSequence9 = charSequence29;
                                                                                                                    if (a77Var19.b2) {
                                                                                                                        charSequence9 = hl.R(charSequence29, (String) a77Var19.a2.get(0), measuredWidth, this.b0);
                                                                                                                    }
                                                                                                                }
                                                                                                                hl.w1(charSequence9, this.g1.a2, this.K4);
                                                                                                                charSequence10 = charSequence9;
                                                                                                            } else if (a77Var15.N3()) {
                                                                                                                TLRPC.User X1 = ef7.s1(this.G0).X1(Long.valueOf(this.g1.A0()));
                                                                                                                if (X1 != null) {
                                                                                                                    str6 = jfc.j(X1);
                                                                                                                    int indexOf2 = str6.indexOf(32);
                                                                                                                    c2 = 0;
                                                                                                                    if (indexOf2 >= 0) {
                                                                                                                        str6 = str6.substring(0, indexOf2);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    c2 = 0;
                                                                                                                    str6 = "";
                                                                                                                }
                                                                                                                Object[] objArr2 = new Object[1];
                                                                                                                objArr2[c2] = str6;
                                                                                                                charSequence10 = xd6.Z(2131744085, objArr2);
                                                                                                            } else {
                                                                                                                charSequence10 = xd6.L0(2131744262);
                                                                                                            }
                                                                                                            a77 a77Var20 = this.g1;
                                                                                                            if (a77Var20.k.media == null || a77Var20.F3()) {
                                                                                                                TL_iv.RichMessage richMessage2 = this.g1.k.rich_message;
                                                                                                                charSequence27 = charSequence10;
                                                                                                                if (richMessage2 != null) {
                                                                                                                    charSequence27 = charSequence10;
                                                                                                                    if (richMessage2.blocks.size() == 1) {
                                                                                                                        charSequence27 = charSequence10;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            this.b0 = xrb.G0[this.F0 ? 1 : 0];
                                                                                                            charSequence27 = charSequence10;
                                                                                                        }
                                                                                                    } else {
                                                                                                        a77 captionMessage = getCaptionMessage();
                                                                                                        if (!this.W) {
                                                                                                            str33 = "";
                                                                                                        } else if (captionMessage.G4()) {
                                                                                                            str33 = "📹 ";
                                                                                                        } else if (captionMessage.O4()) {
                                                                                                            str33 = "🎤 ";
                                                                                                        } else if (!captionMessage.I3()) {
                                                                                                            str33 = captionMessage.Q3() ? "🖼 " : "📎 ";
                                                                                                        }
                                                                                                        if (!captionMessage.r2() || TextUtils.isEmpty(captionMessage.k.message)) {
                                                                                                            SpannableString spannableString5 = new SpannableString(captionMessage.z);
                                                                                                            if (captionMessage.k != null) {
                                                                                                                captionMessage.T5();
                                                                                                                qu6.h(captionMessage.k.entities, captionMessage.z, spannableString5, lq7.m4);
                                                                                                                ArrayList<TLRPC.MessageEntity> arrayList5 = captionMessage.k.entities;
                                                                                                                TextPaint textPaint5 = this.b0;
                                                                                                                qu6.a(textPaint5 == null ? null : textPaint5.getFontMetricsInt(), spannableString5, arrayList5);
                                                                                                            }
                                                                                                            charSequence27 = new SpannableStringBuilder(str33).append((CharSequence) spannableString5);
                                                                                                        } else {
                                                                                                            CharSequence charSequence30 = captionMessage.c2;
                                                                                                            int measuredWidth2 = getMeasuredWidth() - hl.M(this.J + 47);
                                                                                                            if (this.a0) {
                                                                                                                measuredWidth2 = (int) (measuredWidth2 - this.b0.measureText(": "));
                                                                                                            }
                                                                                                            if (measuredWidth2 > 0 && captionMessage.b2) {
                                                                                                                charSequence30 = hl.R(charSequence30, (String) captionMessage.a2.get(0), measuredWidth2, this.b0);
                                                                                                            }
                                                                                                            charSequence27 = new SpannableStringBuilder(str33).append(charSequence30);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (this.g1.e4()) {
                                                                                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence27);
                                                                                            str2 = str5;
                                                                                            spannableStringBuilder4.insert(0, (CharSequence) str2);
                                                                                            spannableStringBuilder4.setSpan(new gn2(getContext().getDrawable(R.drawable.msg_mini_replystory).mutate()), 0, 1, 0);
                                                                                            charSequence7 = spannableStringBuilder4;
                                                                                        } else {
                                                                                            str2 = str5;
                                                                                            charSequence7 = charSequence27;
                                                                                        }
                                                                                        CharSequence charSequence31 = charSequence7;
                                                                                        if (this.S1 > 0) {
                                                                                            if (!this.g1.r2() || TextUtils.isEmpty(this.g1.k.message)) {
                                                                                                int length3 = charSequence7.length();
                                                                                                CharSequence charSequence32 = charSequence7;
                                                                                                if (length3 > 150) {
                                                                                                    charSequence32 = charSequence7.subSequence(0, lq7.f2);
                                                                                                }
                                                                                                K2 = hl.K2(charSequence32);
                                                                                            } else {
                                                                                                K2 = this.g1.c2;
                                                                                                int measuredWidth3 = getMeasuredWidth() - hl.M((((this.M4 + 2) * this.S1) + (this.J + 23)) + 3);
                                                                                                a77 a77Var21 = this.g1;
                                                                                                if (a77Var21.b2) {
                                                                                                    K2 = hl.R(K2, (String) a77Var21.a2.get(0), measuredWidth3, this.b0);
                                                                                                }
                                                                                            }
                                                                                            CharSequence spannableStringBuilder5 = !(K2 instanceof SpannableStringBuilder) ? new SpannableStringBuilder(K2) : K2;
                                                                                            SpannableStringBuilder spannableStringBuilder6 = (SpannableStringBuilder) spannableStringBuilder5;
                                                                                            spannableStringBuilder6.insert(0, (CharSequence) " ");
                                                                                            spannableStringBuilder6.setSpan(new yf3(hl.M(((this.M4 + 2) * this.S1) + 3)), 0, 1, 33);
                                                                                            bw3.l(spannableStringBuilder6, xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                            CharSequence charSequence33 = spannableStringBuilder5;
                                                                                            if (this.g1.r2()) {
                                                                                                CharSequence w14 = hl.w1(spannableStringBuilder6, this.g1.a2, this.K4);
                                                                                                charSequence33 = spannableStringBuilder5;
                                                                                                if (w14 != null) {
                                                                                                    charSequence33 = w14;
                                                                                                }
                                                                                            }
                                                                                            z3 = false;
                                                                                            charSequence31 = charSequence33;
                                                                                        }
                                                                                        charSequence8 = charSequence31;
                                                                                        if (this.g1.j3()) {
                                                                                            charSequence8 = charSequence31;
                                                                                            if (this.g1.m5()) {
                                                                                                this.y0 = true;
                                                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(charSequence31);
                                                                                                spannableStringBuilder7.insert(0, (CharSequence) str2);
                                                                                                gn2 gn2Var = new gn2(getContext().getDrawable(R.drawable.mini_forwarded).mutate());
                                                                                                gn2Var.x = 0.9f;
                                                                                                spannableStringBuilder7.setSpan(gn2Var, 0, 1, 0);
                                                                                                charSequence8 = spannableStringBuilder7;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str2 = str5;
                                                                                }
                                                                                int i23 = -1;
                                                                                if (V3 == null) {
                                                                                    V3 = getMessageNameString();
                                                                                }
                                                                                String V4 = hl.V(V3);
                                                                                TLRPC.Chat chat9 = this.h2;
                                                                                if (chat9 != null && chat9.forum && !this.Q && !this.P) {
                                                                                    CharSequence i24 = ef7.s1(this.G0).h4.i(this.h2, this.g1, this.b0);
                                                                                    if (!TextUtils.isEmpty(i24)) {
                                                                                        SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("-");
                                                                                        gn2 gn2Var2 = new gn2(a.b.getDrawable(R.drawable.msg_mini_forumarrow).mutate());
                                                                                        if (!this.s2 && !qia.l1) {
                                                                                            i23 = xrb.k9;
                                                                                        }
                                                                                        gn2Var2.a(i23);
                                                                                        spannableStringBuilder8.setSpan(gn2Var2, 0, 1, 0);
                                                                                        ?? spannableStringBuilder9 = new SpannableStringBuilder();
                                                                                        spannableStringBuilder9.append(V4).append((CharSequence) spannableStringBuilder8).append(i24);
                                                                                        str7 = spannableStringBuilder9;
                                                                                        SpannableStringBuilder T3 = T(i, str7, E1, false);
                                                                                        if (!this.P || ((this.s2 || qia.l1) && (this.K0 == 0 || T3.length() <= 0))) {
                                                                                            i6 = 0;
                                                                                        } else {
                                                                                            try {
                                                                                                kp4Var = new kp4(xrb.k9, this.K4);
                                                                                                i6 = str7.length() + 1;
                                                                                            } catch (Exception e) {
                                                                                                e = e;
                                                                                                i6 = 0;
                                                                                            }
                                                                                            try {
                                                                                                T3.setSpan(kp4Var, 0, i6, 33);
                                                                                            } catch (Exception e2) {
                                                                                                e = e2;
                                                                                                ed4.f(e);
                                                                                                l = bw3.l(T3, xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                if (this.g1.r2()) {
                                                                                                }
                                                                                                if (this.S1 > 0) {
                                                                                                }
                                                                                                charSequence12 = l;
                                                                                                str8 = str7;
                                                                                                z3 = false;
                                                                                                charSequence14 = charSequence12;
                                                                                                str10 = str8;
                                                                                                if (this.L0 == 0) {
                                                                                                }
                                                                                                CharSequence charSequence34 = charSequence14;
                                                                                                charSequence4 = charSequence2;
                                                                                                charSequence5 = charSequence34;
                                                                                                z16 = z3;
                                                                                                i4 = i3;
                                                                                                L0 = str12;
                                                                                                z5 = z18;
                                                                                                str27 = null;
                                                                                                if (!this.y0) {
                                                                                                }
                                                                                                if (TextUtils.isEmpty(this.J0)) {
                                                                                                }
                                                                                                str13 = "";
                                                                                                a77Var4 = this.g1;
                                                                                                if (a77Var4 != null) {
                                                                                                }
                                                                                                this.R2 = false;
                                                                                                this.S2 = false;
                                                                                                this.T2 = a77Var4 == null && a77Var4.n4() && this.I0 == wec.h(this.G0).e();
                                                                                                z7 = false;
                                                                                                this.H3 = false;
                                                                                                this.c4 = false;
                                                                                                this.d4 = false;
                                                                                                this.e4 = false;
                                                                                                this.u3 = false;
                                                                                                str14 = str3;
                                                                                                str15 = str14;
                                                                                                this.Q2 = z7;
                                                                                                s1 = ef7.s1(this.G0);
                                                                                                if (this.k1 == 0) {
                                                                                                }
                                                                                                str16 = str13;
                                                                                                str17 = this.M0;
                                                                                                if (str17 == null) {
                                                                                                }
                                                                                                str19 = str27;
                                                                                                i7 = i4;
                                                                                                charSequence16 = str17;
                                                                                                str27 = str15;
                                                                                                charSequence15 = charSequence4;
                                                                                                str20 = str14;
                                                                                                charSequence19 = charSequence5;
                                                                                                charSequence18 = L0;
                                                                                                charSequence17 = charSequence19;
                                                                                                if (z5) {
                                                                                                }
                                                                                                if (N()) {
                                                                                                }
                                                                                                if (xd6.a0) {
                                                                                                }
                                                                                                if (this.H2) {
                                                                                                }
                                                                                                if (this.T2) {
                                                                                                }
                                                                                                if (this.a1) {
                                                                                                }
                                                                                                if (!this.m4) {
                                                                                                }
                                                                                                if (z11) {
                                                                                                }
                                                                                                if (this.l4) {
                                                                                                }
                                                                                                M7 = this.z2 - hl.M(12.0f);
                                                                                                if (M7 < 0) {
                                                                                                }
                                                                                                if (charSequence16 instanceof String) {
                                                                                                }
                                                                                                if (this.E2) {
                                                                                                }
                                                                                                float f10 = M7;
                                                                                                this.S = xrb.A0[this.F0 ? 1 : 0].measureText(charSequence16.toString()) > f10;
                                                                                                if (!this.R) {
                                                                                                }
                                                                                                CharSequence l3 = bw3.l(charSequence16, xrb.A0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                a77 a77Var22 = this.g1;
                                                                                                if (a77Var22 == null) {
                                                                                                }
                                                                                                if (this.R) {
                                                                                                }
                                                                                                this.C2 = (this.E2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -hl.M(f3);
                                                                                                this.D2 = this.A2.isRtlCharAt(0);
                                                                                                this.q3 = hm.update(0, (View) this, this.q3, this.A2);
                                                                                                if (this.s2) {
                                                                                                }
                                                                                                f4 = 39.0f;
                                                                                                f5 = 8.0f;
                                                                                                f6 = 13.0f;
                                                                                                M = hl.M(11.0f);
                                                                                                this.r3 = hl.M(32.0f);
                                                                                                this.N2 = hl.M(13.0f);
                                                                                                this.v3 = hl.M(42.33f);
                                                                                                this.D3 = hl.M(43.0f);
                                                                                                this.N3 = hl.M(42.33f);
                                                                                                this.X2 = hl.M(13.0f);
                                                                                                int measuredWidth4 = getMeasuredWidth() - hl.M(this.J + 21);
                                                                                                if (xd6.a0) {
                                                                                                }
                                                                                                this.v0.F.set(M2, M, hl.M(56.0f) + M2, hl.M(56.0f) + M);
                                                                                                i11 = 0;
                                                                                                while (true) {
                                                                                                    imageReceiverArr = this.W1;
                                                                                                    if (i11 < imageReceiverArr.length) {
                                                                                                    }
                                                                                                    imageReceiverArr[i11].i0(((this.M4 + 2) * i11) + M3, ((hl.M(31.0f) + M) + (this.R ? hl.M(20.0f) : 0)) - ((this.s2 || qia.l1 || (a3dVar = this.u0) == null || a3dVar.D()) ? 0 : hl.M(9.0f)), hl.M(18.0f), hl.M(18.0f));
                                                                                                    i11++;
                                                                                                }
                                                                                                i12 = measuredWidth4;
                                                                                                i13 = M;
                                                                                                if (xd6.a0) {
                                                                                                }
                                                                                                if (this.R) {
                                                                                                }
                                                                                                if (!this.s2) {
                                                                                                }
                                                                                                this.N2 -= hl.M(6.0f);
                                                                                                this.X2 -= hl.M(6.0f);
                                                                                                if (getIsPinned()) {
                                                                                                }
                                                                                                if (this.u3) {
                                                                                                }
                                                                                                if (this.u3) {
                                                                                                }
                                                                                                this.I3 = z12;
                                                                                                if (z12) {
                                                                                                }
                                                                                                if (z16) {
                                                                                                }
                                                                                                max = Math.max(hl.M(12.0f), i12);
                                                                                                this.h3 = hl.M((!this.s2 || qia.l1) ? 58.0f : 62.0f);
                                                                                                if (!this.s2) {
                                                                                                }
                                                                                                this.h3 -= hl.M(!Z() ? 10.0f : 12.0f);
                                                                                                Z2 = Z();
                                                                                                boolean z25 = this.s2;
                                                                                                if (!Z2) {
                                                                                                }
                                                                                                if (this.R) {
                                                                                                }
                                                                                                this.o3 = hm.update(0, (View) this, this.o3, this.t3);
                                                                                                if (TextUtils.isEmpty(str19)) {
                                                                                                }
                                                                                                this.p3 = hm.update(0, (View) this, this.p3, this.i3);
                                                                                                if (!TextUtils.isEmpty(charSequence15)) {
                                                                                                }
                                                                                                if (charSequence17 instanceof Spannable) {
                                                                                                }
                                                                                                if (this.s2) {
                                                                                                }
                                                                                                this.b0 = xrb.E0[this.F0 ? 1 : 0];
                                                                                                charSequence21 = charSequence18;
                                                                                                charSequence22 = null;
                                                                                                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                                                                                if (this.s2) {
                                                                                                }
                                                                                                if (this.S1 > 0) {
                                                                                                }
                                                                                                int i25 = max;
                                                                                                TextPaint textPaint6 = this.b0;
                                                                                                float M9 = hl.M(1.0f);
                                                                                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                                                                                this.f3 = i4b.b(charSequence21, textPaint6, i25, M9, i25, charSequence22 == null ? 1 : 2);
                                                                                                max = i25;
                                                                                                this.j3.addAll(this.k3);
                                                                                                this.k3.clear();
                                                                                                b2 = 3;
                                                                                                hta.b(this, this.f3, -2, -2, this.j3, this.k3);
                                                                                                this.n3 = hm.update(0, (View) this, this.n3, this.f3);
                                                                                                z13 = xd6.a0;
                                                                                                StaticLayout staticLayout4 = this.A2;
                                                                                                if (z13) {
                                                                                                }
                                                                                                staticLayout2 = this.g3;
                                                                                                if (staticLayout2 != null) {
                                                                                                }
                                                                                                n0();
                                                                                            }
                                                                                        }
                                                                                        l = bw3.l(T3, xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                        if (this.g1.r2() && (w1 = hl.w1(l, this.g1.a2, this.K4)) != null) {
                                                                                            l = w1;
                                                                                        }
                                                                                        if (this.S1 > 0) {
                                                                                            if (!(l instanceof SpannableStringBuilder)) {
                                                                                                l = new SpannableStringBuilder(l);
                                                                                            }
                                                                                            SpannableStringBuilder spannableStringBuilder10 = (SpannableStringBuilder) l;
                                                                                            if (i6 >= spannableStringBuilder10.length()) {
                                                                                                spannableStringBuilder10.append((CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new yf3(hl.M(((this.M4 + 2) * this.S1) + 3)), spannableStringBuilder10.length() - 1, spannableStringBuilder10.length(), 33);
                                                                                            } else {
                                                                                                spannableStringBuilder10.insert(i6, (CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new yf3(hl.M(((this.M4 + 2) * this.S1) + 3)), i6, i6 + 1, 33);
                                                                                            }
                                                                                        }
                                                                                        charSequence12 = l;
                                                                                        str8 = str7;
                                                                                        z3 = false;
                                                                                        charSequence14 = charSequence12;
                                                                                        str10 = str8;
                                                                                        if (this.L0 == 0) {
                                                                                            str12 = P();
                                                                                        } else if (this.K0 != 0) {
                                                                                            str12 = O();
                                                                                        } else {
                                                                                            CharSequence charSequence35 = charSequence14;
                                                                                            charSequence4 = charSequence2;
                                                                                            charSequence5 = charSequence35;
                                                                                            z16 = z3;
                                                                                            i4 = i3;
                                                                                            L0 = str10;
                                                                                            z5 = z18;
                                                                                            str27 = null;
                                                                                        }
                                                                                        CharSequence charSequence342 = charSequence14;
                                                                                        charSequence4 = charSequence2;
                                                                                        charSequence5 = charSequence342;
                                                                                        z16 = z3;
                                                                                        i4 = i3;
                                                                                        L0 = str12;
                                                                                        z5 = z18;
                                                                                        str27 = null;
                                                                                    }
                                                                                }
                                                                                str7 = V4;
                                                                                SpannableStringBuilder T32 = T(i, str7, E1, false);
                                                                                if (this.P) {
                                                                                }
                                                                                i6 = 0;
                                                                                l = bw3.l(T32, xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                if (this.g1.r2()) {
                                                                                    l = w1;
                                                                                }
                                                                                if (this.S1 > 0) {
                                                                                }
                                                                                charSequence12 = l;
                                                                                str8 = str7;
                                                                                z3 = false;
                                                                                charSequence14 = charSequence12;
                                                                                str10 = str8;
                                                                                if (this.L0 == 0) {
                                                                                }
                                                                                CharSequence charSequence3422 = charSequence14;
                                                                                charSequence4 = charSequence2;
                                                                                charSequence5 = charSequence3422;
                                                                                z16 = z3;
                                                                                i4 = i3;
                                                                                L0 = str12;
                                                                                z5 = z18;
                                                                                str27 = null;
                                                                            } else {
                                                                                a77 a77Var23 = this.g1;
                                                                                TLRPC.MessageAction messageAction = a77Var23.k.action;
                                                                                if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                                                                                    boolean O3 = a77Var23.O3();
                                                                                    boolean z26 = ((TLRPC.TL_messageActionPhoneCall) messageAction).video;
                                                                                    charSequence13 = O3 ? hg3.a(z26 ? R.drawable.dialog_media_outgoing_video_call_20 : R.drawable.dialog_media_outgoing_call_20, charSequence, false) : hg3.a(z26 ? R.drawable.dialog_media_incoming_video_call_20 : R.drawable.dialog_media_incoming_call_20, charSequence, false);
                                                                                } else if (gd2.V(this.h2) && (this.g1.k.action instanceof TLRPC.TL_messageActionChannelMigrateFrom)) {
                                                                                    charSequence13 = "";
                                                                                    z17 = false;
                                                                                } else {
                                                                                    CharSequence charSequence36 = this.g1.w;
                                                                                    charSequence13 = charSequence36;
                                                                                    if (charSequence36 == null) {
                                                                                        charSequence13 = charSequence;
                                                                                    }
                                                                                }
                                                                                this.b0 = xrb.G0[this.F0 ? 1 : 0];
                                                                                charSequence8 = charSequence13;
                                                                                if (this.g1.D == 21) {
                                                                                    l0();
                                                                                    charSequence8 = y(charSequence13);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            O = O();
                                                                        }
                                                                        charSequence12 = O;
                                                                        str8 = null;
                                                                        z3 = false;
                                                                        charSequence14 = charSequence12;
                                                                        str10 = str8;
                                                                        if (this.L0 == 0) {
                                                                        }
                                                                        CharSequence charSequence34222 = charSequence14;
                                                                        charSequence4 = charSequence2;
                                                                        charSequence5 = charSequence34222;
                                                                        z16 = z3;
                                                                        i4 = i3;
                                                                        L0 = str12;
                                                                        z5 = z18;
                                                                        str27 = null;
                                                                    }
                                                                    str10 = null;
                                                                    z17 = false;
                                                                    z18 = false;
                                                                    charSequence14 = str9;
                                                                    if (this.L0 == 0) {
                                                                    }
                                                                    CharSequence charSequence342222 = charSequence14;
                                                                    charSequence4 = charSequence2;
                                                                    charSequence5 = charSequence342222;
                                                                    z16 = z3;
                                                                    i4 = i3;
                                                                    L0 = str12;
                                                                    z5 = z18;
                                                                    str27 = null;
                                                                }
                                                                str10 = null;
                                                                charSequence14 = charSequence8;
                                                                if (this.L0 == 0) {
                                                                }
                                                                CharSequence charSequence3422222 = charSequence14;
                                                                charSequence4 = charSequence2;
                                                                charSequence5 = charSequence3422222;
                                                                z16 = z3;
                                                                i4 = i3;
                                                                L0 = str12;
                                                                z5 = z18;
                                                                str27 = null;
                                                            }
                                                            str4 = "";
                                                            z6 = false;
                                                            if (z6) {
                                                            }
                                                            str10 = null;
                                                            charSequence14 = charSequence8;
                                                            if (this.L0 == 0) {
                                                            }
                                                            CharSequence charSequence34222222 = charSequence14;
                                                            charSequence4 = charSequence2;
                                                            charSequence5 = charSequence34222222;
                                                            z16 = z3;
                                                            i4 = i3;
                                                            L0 = str12;
                                                            z5 = z18;
                                                            str27 = null;
                                                        }
                                                    }
                                                }
                                                chat2 = M0;
                                                str4 = "";
                                                z6 = false;
                                                if (z6) {
                                                }
                                                str10 = null;
                                                charSequence14 = charSequence8;
                                                if (this.L0 == 0) {
                                                }
                                                CharSequence charSequence342222222 = charSequence14;
                                                charSequence4 = charSequence2;
                                                charSequence5 = charSequence342222222;
                                                z16 = z3;
                                                i4 = i3;
                                                L0 = str12;
                                                z5 = z18;
                                                str27 = null;
                                            } else if (this.L0 != 0) {
                                                Z = P();
                                            } else if (this.K0 != 0) {
                                                Z = O();
                                            } else {
                                                TLRPC.EncryptedChat encryptedChat2 = this.i2;
                                                if (encryptedChat2 != null) {
                                                    this.b0 = xrb.G0[this.F0 ? 1 : 0];
                                                    if (encryptedChat2 instanceof TLRPC.TL_encryptedChatRequested) {
                                                        Z = xd6.L0(2131751086);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatWaiting) {
                                                        Z = xd6.Z(2131753742, jfc.j(this.g2));
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatDiscarded) {
                                                        Z = xd6.L0(2131751085);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                                        Z = encryptedChat2.admin_id == wec.h(this.G0).e() ? xd6.Z(2131751097, jfc.j(this.g2)) : xd6.L0(2131751098);
                                                    }
                                                } else if (this.k1 == 3 && jfc.D(this.g2)) {
                                                    gk3 gk3Var2 = this.E4;
                                                    int i26 = (gk3Var2 == null || !gk3Var2.P0) ? 2131745616 : 2131745615;
                                                    charSequence4 = charSequence2;
                                                    charSequence5 = xd6.L0(i26);
                                                    z16 = z3;
                                                    i4 = i3;
                                                    z5 = false;
                                                    z17 = false;
                                                    L0 = null;
                                                    str3 = null;
                                                }
                                                z16 = z3;
                                                charSequence4 = charSequence2;
                                                i4 = i3;
                                                L0 = null;
                                                str3 = null;
                                                z5 = z18;
                                                charSequence5 = "";
                                            }
                                        }
                                        CharSequence charSequence37 = Z;
                                        charSequence4 = charSequence2;
                                        charSequence5 = charSequence37;
                                        z16 = z3;
                                        i4 = i3;
                                        L0 = null;
                                        str3 = null;
                                        z5 = z18;
                                    }
                                } else {
                                    this.m2 = null;
                                    this.l2 = false;
                                    charSequence5 = this.J0;
                                    this.b0 = xrb.E0[this.F0 ? 1 : 0];
                                    L0 = null;
                                    str3 = null;
                                    z5 = z18;
                                    charSequence4 = "";
                                    i4 = -1;
                                }
                                if (!this.y0 && !Y() && !Z() && !W() && this.m2 == null && (a77Var5 = this.g1) != null && (message2 = a77Var5.k) != null && (message2.action instanceof TLRPC.TL_messageActionStarGift)) {
                                    this.z0 = true;
                                    SpannableStringBuilder spannableStringBuilder11 = new SpannableStringBuilder(charSequence5);
                                    spannableStringBuilder11.insert(0, (CharSequence) str2);
                                    gn2 gn2Var3 = new gn2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    gn2Var3.I = 1.25f;
                                    gn2Var3.J = 1.25f;
                                    gn2Var3.H = 0.9f;
                                    gn2Var3.x = 0.9f;
                                    spannableStringBuilder11.setSpan(gn2Var3, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.g1.k.action).message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        this.b0 = xrb.E0[this.F0 ? 1 : 0];
                                    }
                                    charSequence5 = spannableStringBuilder11;
                                }
                                if (TextUtils.isEmpty(this.J0)) {
                                    if (this.m2 != null) {
                                        str13 = xd6.e1(r6.date);
                                    } else {
                                        int i27 = this.S0;
                                        if (i27 != 0) {
                                            str13 = xd6.e1(i27);
                                        } else {
                                            if (this.g1 != null) {
                                                str13 = xd6.e1(r6.k.date);
                                            }
                                        }
                                    }
                                    a77Var4 = this.g1;
                                    if (a77Var4 != null || this.s0) {
                                        this.R2 = false;
                                        this.S2 = false;
                                        this.T2 = a77Var4 == null && a77Var4.n4() && this.I0 == wec.h(this.G0).e();
                                        z7 = false;
                                        this.H3 = false;
                                        this.c4 = false;
                                        this.d4 = false;
                                        this.e4 = false;
                                        this.u3 = false;
                                        str14 = str3;
                                        str15 = str14;
                                    } else {
                                        if (this.K0 != 0) {
                                            int i28 = this.T0;
                                            int i29 = this.V0;
                                            int i30 = i28 + i29;
                                            if (i30 <= 0) {
                                                z10 = false;
                                                this.H3 = false;
                                                this.c4 = false;
                                                str25 = str3;
                                                str24 = str25;
                                            } else if (i28 > i29) {
                                                this.H3 = true;
                                                z10 = false;
                                                this.c4 = false;
                                                str24 = String.format(str, Integer.valueOf(i30));
                                                str25 = str3;
                                            } else {
                                                z10 = false;
                                                this.H3 = false;
                                                this.c4 = true;
                                                str25 = String.format(str, Integer.valueOf(i30));
                                                str24 = str3;
                                            }
                                            this.d4 = z10;
                                            this.e4 = z10;
                                        } else {
                                            String str34 = str;
                                            if (this.i1) {
                                                this.H3 = false;
                                                z17 = false;
                                                str22 = str3;
                                                z8 = true;
                                            } else {
                                                int i31 = this.T0;
                                                z8 = true;
                                                if (i31 != 0) {
                                                    this.H3 = true;
                                                    str22 = String.format(str34, Integer.valueOf(i31));
                                                } else if (this.U0) {
                                                    this.H3 = true;
                                                    str22 = "";
                                                } else {
                                                    this.H3 = false;
                                                    str22 = str3;
                                                }
                                            }
                                            if (this.V0 != 0) {
                                                this.c4 = z8;
                                                str23 = "@";
                                            } else {
                                                this.c4 = false;
                                                str23 = str3;
                                            }
                                            this.d4 = this.W0 > 0;
                                            this.e4 = this.X0 > 0;
                                            str24 = str22;
                                            str25 = str23;
                                        }
                                        if (this.g1.N3() && this.m2 == null && z17) {
                                            a77 a77Var24 = this.g1;
                                            if (!(a77Var24.k.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                                                if (a77Var24.n4()) {
                                                    z9 = false;
                                                    this.R2 = false;
                                                    this.S2 = false;
                                                    this.T2 = true;
                                                    this.u3 = false;
                                                } else {
                                                    z9 = false;
                                                    if (this.g1.m4()) {
                                                        this.R2 = false;
                                                        this.S2 = false;
                                                        this.T2 = false;
                                                        this.u3 = true;
                                                        this.H3 = false;
                                                        this.c4 = false;
                                                    } else if (this.g1.p4()) {
                                                        TLRPC.TL_forumTopic tL_forumTopic = this.O;
                                                        if (tL_forumTopic != null) {
                                                            this.R2 = tL_forumTopic.read_outbox_max_id >= this.g1.e1();
                                                        } else if (this.O0) {
                                                            int i32 = this.I4;
                                                            this.R2 = (i32 > 0 && i32 >= this.g1.e1()) || !this.g1.E4() || (gd2.T(this.h2) && !this.h2.megagroup);
                                                        } else {
                                                            this.R2 = !this.g1.E4() || (gd2.T(this.h2) && !this.h2.megagroup);
                                                        }
                                                        this.S2 = true;
                                                        z9 = false;
                                                        this.T2 = false;
                                                        this.u3 = false;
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
                                        this.R2 = false;
                                        this.S2 = false;
                                        this.T2 = false;
                                        this.u3 = false;
                                        str15 = str25;
                                        str14 = str24;
                                        z7 = z9;
                                    }
                                    this.Q2 = z7;
                                    s1 = ef7.s1(this.G0);
                                    if (this.k1 == 0 && s1.G2(this.I0, true)) {
                                        this.A3 = true;
                                        this.Q2 = true;
                                        i8 = s1.t2;
                                        if (i8 != 0) {
                                            str13 = xd6.L0(2131743428);
                                        } else if (i8 == 1) {
                                            str13 = xd6.N0("PsaType_" + s1.v2);
                                            if (TextUtils.isEmpty(str13)) {
                                                str13 = xd6.L0(2131746312);
                                            }
                                            if (!TextUtils.isEmpty(s1.u2)) {
                                                charSequence5 = s1.u2;
                                                this.S1 = 0;
                                            }
                                        }
                                    }
                                    str16 = str13;
                                    str17 = this.M0;
                                    if (str17 == null) {
                                        if (this.K0 == 0) {
                                            TLRPC.Chat chat10 = this.h2;
                                            if (chat10 != null) {
                                                if (this.P) {
                                                    Drawable[] drawableArr = this.i0;
                                                    ?? r6 = drawableArr;
                                                    if (drawableArr == null) {
                                                        Drawable[] drawableArr2 = new Drawable[1];
                                                        this.i0 = drawableArr2;
                                                        r6 = drawableArr2;
                                                    }
                                                    r6[0] = str3;
                                                    k = ef7.s1(this.G0).h4.j(this.h2, this.g1, this.b0, this.i0);
                                                    if (k == null) {
                                                        str18 = L0;
                                                        V2 = "";
                                                        if (V2 != null && V2.length() == 0) {
                                                            V2 = xd6.L0(2131749074);
                                                        }
                                                        charSequence15 = charSequence4;
                                                        str19 = str27;
                                                        i7 = i4;
                                                        charSequence16 = V2;
                                                        charSequence17 = charSequence5;
                                                        str27 = str15;
                                                        charSequence18 = str18;
                                                        str20 = str14;
                                                    }
                                                } else if (this.Q) {
                                                    Drawable[] drawableArr3 = this.i0;
                                                    ?? r62 = drawableArr3;
                                                    if (drawableArr3 == null) {
                                                        Drawable[] drawableArr4 = new Drawable[1];
                                                        this.i0 = drawableArr4;
                                                        r62 = drawableArr4;
                                                    }
                                                    r62[0] = str3;
                                                    boolean z27 = this.h0;
                                                    TLRPC.TL_forumTopic tL_forumTopic2 = this.O;
                                                    k = z27 ? up4.k(tL_forumTopic2, xrb.A0[this.F0 ? 1 : 0], r62) : hl.V(tL_forumTopic2.title);
                                                } else {
                                                    if (!chat10.monoforum || chat10.linked_monoforum_id == 0) {
                                                        str18 = L0;
                                                        V2 = hl.V(chat10.title);
                                                    } else {
                                                        TLRPC.Chat M02 = ef7.s1(this.G0).M0(Long.valueOf(this.h2.linked_monoforum_id));
                                                        if (M02 != null) {
                                                            ?? spannableStringBuilder12 = new SpannableStringBuilder(hl.V(M02.title));
                                                            spannableStringBuilder12.append(" ");
                                                            int length4 = spannableStringBuilder12.length();
                                                            spannableStringBuilder12.append(xd6.L0(2131748093));
                                                            str18 = L0;
                                                            spannableStringBuilder12.setSpan(new pg4(xd6.L0(2131748093), xrb.y6, this.K4), length4, spannableStringBuilder12.length(), 33);
                                                            str21 = spannableStringBuilder12;
                                                        } else {
                                                            str18 = L0;
                                                            str21 = hl.V(this.h2.title);
                                                        }
                                                        V2 = str21;
                                                    }
                                                    if (V2 != null) {
                                                        V2 = xd6.L0(2131749074);
                                                    }
                                                    charSequence15 = charSequence4;
                                                    str19 = str27;
                                                    i7 = i4;
                                                    charSequence16 = V2;
                                                    charSequence17 = charSequence5;
                                                    str27 = str15;
                                                    charSequence18 = str18;
                                                    str20 = str14;
                                                }
                                                str18 = L0;
                                                V2 = k;
                                                if (V2 != null) {
                                                }
                                                charSequence15 = charSequence4;
                                                str19 = str27;
                                                i7 = i4;
                                                charSequence16 = V2;
                                                charSequence17 = charSequence5;
                                                str27 = str15;
                                                charSequence18 = str18;
                                                str20 = str14;
                                            } else {
                                                str18 = L0;
                                                TLRPC.User user6 = this.g2;
                                                if (user6 != null) {
                                                    if (jfc.B(user6)) {
                                                        V2 = xd6.L0(2131745985);
                                                    } else if (jfc.u(this.g2)) {
                                                        V2 = xd6.L0(2131754237);
                                                    } else if (!jfc.D(this.g2) || this.r0) {
                                                        if (this.Q) {
                                                            Drawable[] drawableArr5 = this.i0;
                                                            ?? r0 = drawableArr5;
                                                            if (drawableArr5 == null) {
                                                                Drawable[] drawableArr6 = new Drawable[1];
                                                                this.i0 = drawableArr6;
                                                                r0 = drawableArr6;
                                                            }
                                                            r0[0] = str3;
                                                            boolean z28 = this.h0;
                                                            TLRPC.TL_forumTopic tL_forumTopic3 = this.O;
                                                            V2 = z28 ? up4.k(tL_forumTopic3, xrb.A0[this.F0 ? 1 : 0], r0) : hl.V(tL_forumTopic3.title);
                                                        } else {
                                                            V2 = hl.V(jfc.r(this.g2));
                                                        }
                                                    } else if (this.s0) {
                                                        V2 = xd6.L0(2131748049);
                                                    } else if (this.v2) {
                                                        V2 = xd6.L0(2131750456);
                                                    } else {
                                                        if (this.k1 == 3) {
                                                            this.A3 = true;
                                                        }
                                                        V2 = xd6.L0(2131745621);
                                                    }
                                                    if (V2 != null) {
                                                    }
                                                    charSequence15 = charSequence4;
                                                    str19 = str27;
                                                    i7 = i4;
                                                    charSequence16 = V2;
                                                    charSequence17 = charSequence5;
                                                    str27 = str15;
                                                    charSequence18 = str18;
                                                    str20 = str14;
                                                }
                                                V2 = "";
                                                if (V2 != null) {
                                                }
                                                charSequence15 = charSequence4;
                                                str19 = str27;
                                                i7 = i4;
                                                charSequence16 = V2;
                                                charSequence17 = charSequence5;
                                                str27 = str15;
                                                charSequence18 = str18;
                                                str20 = str14;
                                            }
                                            if (z5) {
                                                TextPaint timeTextPaint = getTimeTextPaint();
                                                int ceil = (int) Math.ceil(timeTextPaint.measureText(str16));
                                                this.O2 = new StaticLayout(str16, timeTextPaint, ceil, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                i9 = hl.M(getIsPinned() ? 24.0f : 0.0f) + ceil;
                                                if (xd6.a0) {
                                                    this.M2 = hl.M(15.0f);
                                                } else {
                                                    this.M2 = uv6.y(15.0f, getMeasuredWidth(), i9);
                                                }
                                            } else {
                                                this.O2 = str3;
                                                this.M2 = 0;
                                                i9 = 0;
                                            }
                                            if (N()) {
                                                boolean z29 = xd6.a0;
                                                int i33 = this.M2;
                                                if (z29) {
                                                    this.P2 = hl.M(4.0f) + i33 + i9;
                                                } else {
                                                    this.P2 = (i33 - xrb.a1.getIntrinsicWidth()) - hl.M(4.0f);
                                                }
                                                i10 = xrb.a1.getIntrinsicWidth() + hl.M(4.0f);
                                                i9 += i10;
                                            } else {
                                                i10 = 0;
                                            }
                                            if (xd6.a0) {
                                                y = uv6.y(this.J + 13, getMeasuredWidth() - this.y2, i9);
                                                this.z2 = y;
                                                this.y2 += i9;
                                            } else {
                                                y = uv6.y(22.0f, getMeasuredWidth() - this.y2, i9);
                                                this.z2 = y;
                                            }
                                            if (this.H2) {
                                                this.z2 = y - (xrb.Z0.getIntrinsicWidth() + hl.M(xd6.a0 ? 8.0f : 4.0f));
                                            }
                                            if (this.T2) {
                                                int M10 = hl.M(5.0f) + xrb.W0.getIntrinsicWidth();
                                                this.z2 -= M10;
                                                boolean z30 = xd6.a0;
                                                int i34 = this.M2;
                                                if (z30) {
                                                    this.W2 = hl.M(5.0f) + i34 + i9;
                                                    this.y2 += M10;
                                                } else {
                                                    this.W2 = (i34 - i10) - M10;
                                                }
                                            } else if (this.S2) {
                                                int M11 = hl.M(5.0f) + xrb.S0.getIntrinsicWidth();
                                                int i35 = this.z2 - M11;
                                                this.z2 = i35;
                                                if (this.R2) {
                                                    this.z2 = jl9.f(8.0f, xrb.V0.getIntrinsicWidth(), i35);
                                                    boolean z31 = xd6.a0;
                                                    int i36 = this.M2;
                                                    if (z31) {
                                                        int M12 = hl.M(5.0f) + i36 + i9;
                                                        this.U2 = M12;
                                                        this.Y2 = hl.M(5.5f) + M12;
                                                        this.y2 = b00.A(8.0f, xrb.V0.getIntrinsicWidth() + M11, this.y2);
                                                    } else {
                                                        int i37 = (i36 - i10) - M11;
                                                        this.Y2 = i37;
                                                        this.U2 = i37 - hl.M(5.5f);
                                                    }
                                                } else {
                                                    boolean z32 = xd6.a0;
                                                    int i38 = this.M2;
                                                    if (z32) {
                                                        this.V2 = hl.M(5.0f) + i38 + i9;
                                                        this.y2 += M11;
                                                    } else {
                                                        this.V2 = (i38 - i10) - M11;
                                                    }
                                                }
                                            }
                                            z11 = (!this.a1 || this.R0 || this.c1 || this.d1 > 0.0f) && !this.k4 && ((b = this.q4) == 0 || b == 3);
                                            if (!this.m4 && this.o4.c() != null) {
                                                int M13 = hl.M(36.0f);
                                                if (z11) {
                                                    M13 += xrb.b1.getIntrinsicWidth() + hl.M(6.0f);
                                                }
                                                this.z2 -= M13;
                                                if (xd6.a0) {
                                                    this.y2 += M13;
                                                }
                                            } else if (z11) {
                                                int intrinsicWidth = xrb.b1.getIntrinsicWidth() + hl.M(6.0f);
                                                if (this.m4) {
                                                    intrinsicWidth += hl.M(36.0f);
                                                } else if (this.q4 == 3) {
                                                    intrinsicWidth += xrb.h1.getIntrinsicWidth() + hl.M(6.0f);
                                                }
                                                this.z2 -= intrinsicWidth;
                                                if (xd6.a0) {
                                                    this.y2 += intrinsicWidth;
                                                }
                                            } else if (this.k4) {
                                                int intrinsicWidth2 = xrb.e1.getIntrinsicWidth() + hl.M(6.0f);
                                                this.z2 -= intrinsicWidth2;
                                                if (xd6.a0) {
                                                    this.y2 += intrinsicWidth2;
                                                }
                                            } else if (this.m4) {
                                                int M14 = hl.M(36.0f);
                                                this.z2 -= M14;
                                                if (xd6.a0) {
                                                    this.y2 += M14;
                                                }
                                            } else if (this.q4 != 0) {
                                                int M15 = hl.M(6.0f);
                                                byte b4 = this.q4;
                                                int intrinsicWidth3 = (b4 != 1 ? b4 != 3 ? xrb.g1 : xrb.h1 : xrb.f1).getIntrinsicWidth() + M15;
                                                this.z2 -= intrinsicWidth3;
                                                if (xd6.a0) {
                                                    this.y2 += intrinsicWidth3;
                                                }
                                            }
                                            if (this.l4) {
                                                this.z2 -= hl.M(21.0f);
                                            }
                                            M7 = this.z2 - hl.M(12.0f);
                                            if (M7 < 0) {
                                                M7 = 0;
                                            }
                                            if (charSequence16 instanceof String) {
                                                charSequence16 = ((String) charSequence16).replace(c, ' ');
                                            }
                                            if (this.E2) {
                                                f3 = 36.0f;
                                                try {
                                                    this.B2 = charSequence16.length() == TextUtils.ellipsize(charSequence16, xrb.A0[this.F0 ? 1 : 0], (float) M7, TextUtils.TruncateAt.END).length();
                                                    M7 += hl.M(48.0f);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    ed4.f(e);
                                                    this.q3 = hm.update(0, (View) this, this.q3, this.A2);
                                                    if (this.s2) {
                                                    }
                                                    f4 = 39.0f;
                                                    f5 = 8.0f;
                                                    f6 = 13.0f;
                                                    M = hl.M(11.0f);
                                                    this.r3 = hl.M(32.0f);
                                                    this.N2 = hl.M(13.0f);
                                                    this.v3 = hl.M(42.33f);
                                                    this.D3 = hl.M(43.0f);
                                                    this.N3 = hl.M(42.33f);
                                                    this.X2 = hl.M(13.0f);
                                                    int measuredWidth42 = getMeasuredWidth() - hl.M(this.J + 21);
                                                    if (xd6.a0) {
                                                    }
                                                    this.v0.F.set(M2, M, hl.M(56.0f) + M2, hl.M(56.0f) + M);
                                                    i11 = 0;
                                                    while (true) {
                                                        imageReceiverArr = this.W1;
                                                        if (i11 < imageReceiverArr.length) {
                                                        }
                                                        imageReceiverArr[i11].i0(((this.M4 + 2) * i11) + M3, ((hl.M(31.0f) + M) + (this.R ? hl.M(20.0f) : 0)) - ((this.s2 || qia.l1 || (a3dVar = this.u0) == null || a3dVar.D()) ? 0 : hl.M(9.0f)), hl.M(18.0f), hl.M(18.0f));
                                                        i11++;
                                                    }
                                                    i12 = measuredWidth42;
                                                    i13 = M;
                                                    if (xd6.a0) {
                                                    }
                                                    if (this.R) {
                                                    }
                                                    if (!this.s2) {
                                                    }
                                                    this.N2 -= hl.M(6.0f);
                                                    this.X2 -= hl.M(6.0f);
                                                    if (getIsPinned()) {
                                                    }
                                                    if (this.u3) {
                                                    }
                                                    if (this.u3) {
                                                    }
                                                    this.I3 = z12;
                                                    if (z12) {
                                                    }
                                                    if (z16) {
                                                    }
                                                    max = Math.max(hl.M(12.0f), i12);
                                                    this.h3 = hl.M((!this.s2 || qia.l1) ? 58.0f : 62.0f);
                                                    if (!this.s2) {
                                                    }
                                                    this.h3 -= hl.M(!Z() ? 10.0f : 12.0f);
                                                    Z2 = Z();
                                                    boolean z252 = this.s2;
                                                    if (!Z2) {
                                                    }
                                                    if (this.R) {
                                                    }
                                                    this.o3 = hm.update(0, (View) this, this.o3, this.t3);
                                                    if (TextUtils.isEmpty(str19)) {
                                                    }
                                                    this.p3 = hm.update(0, (View) this, this.p3, this.i3);
                                                    if (!TextUtils.isEmpty(charSequence15)) {
                                                    }
                                                    if (charSequence17 instanceof Spannable) {
                                                    }
                                                    if (this.s2) {
                                                    }
                                                    this.b0 = xrb.E0[this.F0 ? 1 : 0];
                                                    charSequence21 = charSequence18;
                                                    charSequence22 = null;
                                                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                                    if (this.s2) {
                                                    }
                                                    if (this.S1 > 0) {
                                                    }
                                                    int i252 = max;
                                                    TextPaint textPaint62 = this.b0;
                                                    float M92 = hl.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                                    this.f3 = i4b.b(charSequence21, textPaint62, i252, M92, i252, charSequence22 == null ? 1 : 2);
                                                    max = i252;
                                                    this.j3.addAll(this.k3);
                                                    this.k3.clear();
                                                    b2 = 3;
                                                    hta.b(this, this.f3, -2, -2, this.j3, this.k3);
                                                    this.n3 = hm.update(0, (View) this, this.n3, this.f3);
                                                    z13 = xd6.a0;
                                                    StaticLayout staticLayout42 = this.A2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.g3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    n0();
                                                }
                                            } else {
                                                f3 = 36.0f;
                                            }
                                            float f102 = M7;
                                            this.S = xrb.A0[this.F0 ? 1 : 0].measureText(charSequence16.toString()) > f102;
                                            if (!this.R) {
                                                charSequence16 = TextUtils.ellipsize(charSequence16, xrb.A0[this.F0 ? 1 : 0], f102, TextUtils.TruncateAt.END);
                                            }
                                            CharSequence l32 = bw3.l(charSequence16, xrb.A0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                            a77 a77Var222 = this.g1;
                                            CharSequence charSequence38 = (a77Var222 == null && a77Var222.r2() && (w13 = hl.w1(l32, this.g1.a2, this.K4)) != null) ? w13 : l32;
                                            if (this.R) {
                                                TextPaint textPaint7 = xrb.A0[this.F0 ? 1 : 0];
                                                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                                                staticLayout3 = i4b.b(charSequence38, textPaint7, M7, 0.0f, M7, 2);
                                                this.A2 = staticLayout3;
                                            } else {
                                                staticLayout3 = new StaticLayout(charSequence38, xrb.A0[this.F0 ? 1 : 0], Math.max(M7, this.z2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.A2 = staticLayout3;
                                            }
                                            this.C2 = (this.E2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -hl.M(f3);
                                            this.D2 = this.A2.isRtlCharAt(0);
                                            this.q3 = hm.update(0, (View) this, this.q3, this.A2);
                                            if (this.s2 && !qia.l1) {
                                                int M16 = hl.M(9.0f);
                                                this.r3 = hl.M(31.0f);
                                                this.N2 = hl.M(f2);
                                                this.v3 = hl.M(38.0f);
                                                this.D3 = hl.M(39.0f);
                                                this.N3 = hl.M(this.Q ? 35.0f : 38.0f);
                                                this.X2 = hl.M(f);
                                                i12 = getMeasuredWidth() - hl.M((this.J + 20) - (xd6.a0 ? 0 : 12));
                                                if (xd6.a0) {
                                                    int M17 = hl.M(22.0f);
                                                    this.s3 = M17;
                                                    this.c3 = M17;
                                                    this.e3 = M17;
                                                    this.d3 = M17;
                                                    f4 = 39.0f;
                                                    M5 = getMeasuredWidth() - hl.M(this.I + 52);
                                                    f8 = 9.0f;
                                                    M6 = M5 - hl.M(((this.M4 + 2) * this.S1) + 9);
                                                } else {
                                                    f4 = 39.0f;
                                                    f8 = 9.0f;
                                                    int M18 = hl.M(this.J + 4);
                                                    this.s3 = M18;
                                                    this.c3 = M18;
                                                    this.e3 = M18;
                                                    this.d3 = M18;
                                                    M5 = hl.M(this.I);
                                                    M6 = hl.M(67.0f) + M5;
                                                }
                                                f6 = 13.0f;
                                                f5 = 8.0f;
                                                i13 = M16;
                                                this.v0.F.set(M5, M16, hl.M(52.0f) + M5, hl.M(52.0f) + i13);
                                                int i39 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr3 = this.W1;
                                                    if (i39 >= imageReceiverArr3.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr3[i39].i0(((this.M4 + 2) * i39) + M6, ((hl.M(30.0f) + i13) + (this.R ? hl.M(20.0f) : 0)) - ((this.s2 || qia.l1 || (a3dVar3 = this.u0) == null || a3dVar3.D()) ? 0 : hl.M(f8)), hl.M(this.M4), hl.M(this.M4));
                                                    i39++;
                                                }
                                            } else {
                                                f4 = 39.0f;
                                                f5 = 8.0f;
                                                f6 = 13.0f;
                                                M = hl.M(11.0f);
                                                this.r3 = hl.M(32.0f);
                                                this.N2 = hl.M(13.0f);
                                                this.v3 = hl.M(42.33f);
                                                this.D3 = hl.M(43.0f);
                                                this.N3 = hl.M(42.33f);
                                                this.X2 = hl.M(13.0f);
                                                int measuredWidth422 = getMeasuredWidth() - hl.M(this.J + 21);
                                                if (xd6.a0) {
                                                    int M19 = hl.M(this.J + 6);
                                                    this.s3 = M19;
                                                    this.c3 = M19;
                                                    this.e3 = M19;
                                                    this.d3 = M19;
                                                    M2 = hl.M(this.I);
                                                    M3 = hl.M(69.0f) + M2;
                                                } else {
                                                    int M20 = hl.M(f2);
                                                    this.s3 = M20;
                                                    this.c3 = M20;
                                                    this.e3 = M20;
                                                    this.d3 = M20;
                                                    M2 = getMeasuredWidth() - hl.M(this.I + 56);
                                                    M3 = M2 - hl.M(31.0f);
                                                }
                                                this.v0.F.set(M2, M, hl.M(56.0f) + M2, hl.M(56.0f) + M);
                                                i11 = 0;
                                                while (true) {
                                                    imageReceiverArr = this.W1;
                                                    if (i11 < imageReceiverArr.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr[i11].i0(((this.M4 + 2) * i11) + M3, ((hl.M(31.0f) + M) + (this.R ? hl.M(20.0f) : 0)) - ((this.s2 || qia.l1 || (a3dVar = this.u0) == null || a3dVar.D()) ? 0 : hl.M(9.0f)), hl.M(18.0f), hl.M(18.0f));
                                                    i11++;
                                                }
                                                i12 = measuredWidth422;
                                                i13 = M;
                                            }
                                            if (xd6.a0) {
                                                this.Z2 = this.c3;
                                                this.a3 = getMeasuredWidth() - hl.M(64.0f);
                                            } else {
                                                this.a3 = getMeasuredWidth() - hl.M(this.J);
                                                this.Z2 = hl.M(64.0f);
                                            }
                                            if (this.R) {
                                                this.r3 = hl.M(20.0f) + this.r3;
                                            }
                                            if (((!this.s2 && !qia.l1) || Z()) && (a3dVar2 = this.u0) != null && !a3dVar2.D()) {
                                                this.N2 -= hl.M(6.0f);
                                                this.X2 -= hl.M(6.0f);
                                            }
                                            if (getIsPinned()) {
                                                if (xd6.a0) {
                                                    this.E3 = hl.M(14.0f);
                                                } else {
                                                    this.E3 = (getMeasuredWidth() - xrb.j1.getIntrinsicWidth()) - hl.M(14.0f);
                                                }
                                            }
                                            if (this.u3) {
                                                int M21 = hl.M(29.0f);
                                                i12 -= M21;
                                                if (xd6.a0) {
                                                    this.w3 = hl.M(15.666f);
                                                    this.c3 += M21;
                                                    this.e3 += M21;
                                                    this.d3 += M21;
                                                    this.s3 += M21;
                                                } else {
                                                    this.w3 = getMeasuredWidth() - hl.M(36.3333f);
                                                }
                                                f7 = 25.0f;
                                            } else if (str20 != null || str27 != null || this.d4 || this.e4) {
                                                f7 = 25.0f;
                                                if (str20 != null) {
                                                    this.P3 = Math.max(hl.M(f5), (int) Math.ceil(xrb.L0.measureText(str20)));
                                                    this.Y3 = new StaticLayout(str20, xrb.L0, this.P3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    int M22 = hl.M(f) + this.P3;
                                                    i12 -= M22;
                                                    if (xd6.a0) {
                                                        this.O3 = hl.M(15.666f);
                                                        this.c3 += M22;
                                                        this.e3 += M22;
                                                        this.d3 += M22;
                                                        this.s3 += M22;
                                                    } else {
                                                        this.O3 = tn8.B(12.666f, this.P3, getMeasuredWidth() - hl.M(15.666f));
                                                    }
                                                    this.H3 = true;
                                                } else {
                                                    this.P3 = 0;
                                                }
                                                if (str27 != null) {
                                                    if (this.K0 != 0) {
                                                        this.i4 = Math.max(hl.M(f5), (int) Math.ceil(xrb.L0.measureText(str27)));
                                                        this.j4 = new StaticLayout(str27, xrb.L0, this.i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    } else {
                                                        this.i4 = hl.M(f5);
                                                    }
                                                    int M23 = hl.M(f) + this.i4;
                                                    i12 -= M23;
                                                    if (xd6.a0) {
                                                        int M24 = hl.M(15.666f);
                                                        int i40 = this.P3;
                                                        this.f4 = M24 + (i40 != 0 ? i40 + hl.M(f) : 0);
                                                        this.c3 += M23;
                                                        this.e3 += M23;
                                                        this.d3 += M23;
                                                        this.s3 += M23;
                                                    } else {
                                                        int B = tn8.B(12.666f, this.i4, getMeasuredWidth()) - hl.M(15.666f);
                                                        int i41 = this.P3;
                                                        this.f4 = B - (i41 != 0 ? i41 + hl.M(f) : 0);
                                                    }
                                                    this.c4 = true;
                                                } else {
                                                    this.i4 = 0;
                                                }
                                                if (this.d4) {
                                                    int M25 = hl.M(25.0f);
                                                    i12 -= M25;
                                                    if (xd6.a0) {
                                                        int M26 = hl.M(15.666f);
                                                        this.g4 = M26;
                                                        if (this.c4) {
                                                            int i42 = this.i4;
                                                            M26 += i42 != 0 ? i42 + hl.M(f) : 0;
                                                            this.g4 = M26;
                                                        }
                                                        if (this.H3) {
                                                            int i43 = this.P3;
                                                            this.g4 = M26 + (i43 != 0 ? i43 + hl.M(f) : 0);
                                                        }
                                                        this.c3 += M25;
                                                        this.e3 += M25;
                                                        this.d3 += M25;
                                                        this.s3 += M25;
                                                    } else {
                                                        int measuredWidth5 = getMeasuredWidth() - hl.M(36.332f);
                                                        this.g4 = measuredWidth5;
                                                        if (this.c4) {
                                                            int i44 = this.i4;
                                                            measuredWidth5 -= i44 != 0 ? i44 + hl.M(f) : 0;
                                                            this.g4 = measuredWidth5;
                                                        }
                                                        if (this.H3) {
                                                            int i45 = this.P3;
                                                            this.g4 = measuredWidth5 - (i45 != 0 ? i45 + hl.M(f) : 0);
                                                        }
                                                    }
                                                }
                                                if (this.e4) {
                                                    int M27 = hl.M(25.0f);
                                                    i12 -= M27;
                                                    if (xd6.a0) {
                                                        int M28 = hl.M(15.666f);
                                                        this.h4 = M28;
                                                        if (this.d4) {
                                                            M28 += hl.M(25.0f);
                                                            this.h4 = M28;
                                                        }
                                                        if (this.c4) {
                                                            int i46 = this.i4;
                                                            M28 += i46 != 0 ? i46 + hl.M(f) : 0;
                                                            this.h4 = M28;
                                                        }
                                                        if (this.H3) {
                                                            int i47 = this.P3;
                                                            this.h4 = M28 + (i47 != 0 ? i47 + hl.M(f) : 0);
                                                        }
                                                        this.c3 += M27;
                                                        this.e3 += M27;
                                                        this.d3 += M27;
                                                        this.s3 += M27;
                                                    } else {
                                                        int measuredWidth6 = getMeasuredWidth() - hl.M(36.332f);
                                                        this.h4 = measuredWidth6;
                                                        if (this.d4) {
                                                            measuredWidth6 -= hl.M(25.0f);
                                                            this.h4 = measuredWidth6;
                                                        }
                                                        if (this.c4) {
                                                            int i48 = this.i4;
                                                            measuredWidth6 -= i48 != 0 ? i48 + hl.M(f) : 0;
                                                            this.h4 = measuredWidth6;
                                                        }
                                                        if (this.H3) {
                                                            int i49 = this.P3;
                                                            this.h4 = measuredWidth6 - (i49 != 0 ? i49 + hl.M(f) : 0);
                                                        }
                                                    }
                                                }
                                            } else if (!this.K1 || Y() || Z() || W() || !jfc.v(this.g2) || !this.g2.bot_has_main_app) {
                                                f7 = 25.0f;
                                                this.H3 = false;
                                                this.c4 = false;
                                            } else {
                                                setOpenBotButton(true);
                                                int M29 = (int) (hl.M(26.0f) + this.J1.c);
                                                int M30 = hl.M(f6);
                                                i12 -= M29;
                                                int M31 = (this.s2 || qia.l1) ? hl.M(40.0f) : this.Q ? hl.M(33.0f) : hl.M(f3);
                                                boolean z33 = xd6.a0;
                                                RectF rectF = this.I1;
                                                if (z33) {
                                                    int M32 = hl.M(f6);
                                                    f7 = 25.0f;
                                                    rectF.set(hl.M(f6), M31, M32 + M29, hl.M(28.0f) + M31);
                                                    int i50 = M29 + M30;
                                                    this.c3 += i50;
                                                    this.e3 += i50;
                                                    this.d3 += i50;
                                                    this.s3 += i50;
                                                } else {
                                                    rectF.set((getMeasuredWidth() - M29) - hl.M(f6), M31, getMeasuredWidth() - hl.M(f6), hl.M(28.0f) + M31);
                                                    f7 = 25.0f;
                                                }
                                                this.H3 = false;
                                                this.c4 = false;
                                            }
                                            z12 = this.u3 && this.H0 == null && !Y() && !Z() && !W() && (this.T0 > 0 || this.U0) && (a77Var8 = this.g1) != null && !a77Var8.O3() && (this.g1.k.action instanceof TLRPC.TL_messageActionGramTransfer);
                                            this.I3 = z12;
                                            if (z12) {
                                                int M33 = (this.H3 && this.M3) ? this.P3 + hl.M(f) : 0;
                                                if (this.c4 && this.M3) {
                                                    M33 = jl9.v(f, this.i4, M33);
                                                }
                                                if (this.d4) {
                                                    M33 += hl.M(f7);
                                                }
                                                if (this.e4) {
                                                    M33 += hl.M(f7);
                                                }
                                                if (this.F1) {
                                                    M33 = jl9.v(4.0f, (int) this.I1.width(), M33);
                                                }
                                                this.J3 = xd6.a0 ? hl.M(15.666f) + M33 : uv6.y(43.666f, getMeasuredWidth(), M33);
                                                i12 -= hl.M(32.0f);
                                                if (xd6.a0) {
                                                    this.c3 = hl.M(32.0f) + this.c3;
                                                    this.e3 = hl.M(32.0f) + this.e3;
                                                    this.d3 = hl.M(32.0f) + this.d3;
                                                    this.s3 = hl.M(32.0f) + this.s3;
                                                }
                                            }
                                            if (z16) {
                                                if (charSequence17 == null) {
                                                    charSequence17 = "";
                                                }
                                                int length5 = charSequence17.length();
                                                CharSequence charSequence39 = charSequence17;
                                                if (length5 > 150) {
                                                    charSequence39 = charSequence17.subSequence(0, lq7.f2);
                                                }
                                                charSequence17 = bw3.l(((this.s2 || qia.l1) && !U() && charSequence18 == null) ? hl.U2(charSequence39) : hl.K2(charSequence39), xrb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                a77 a77Var25 = this.g1;
                                                if (a77Var25 != null && (w12 = hl.w1(charSequence17, a77Var25.a2, this.K4)) != null) {
                                                    charSequence17 = w12;
                                                }
                                            }
                                            max = Math.max(hl.M(12.0f), i12);
                                            this.h3 = hl.M((!this.s2 || qia.l1) ? 58.0f : 62.0f);
                                            if (((!this.s2 && !qia.l1) || Z()) && U()) {
                                                this.h3 -= hl.M(!Z() ? 10.0f : 12.0f);
                                            }
                                            Z2 = Z();
                                            boolean z2522 = this.s2;
                                            if (!Z2) {
                                                this.b3 = hl.M((z2522 || qia.l1) ? 34.0f : f4);
                                                int i51 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr4 = this.W1;
                                                    if (i51 >= imageReceiverArr4.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr4[i51].M0 = this.h3;
                                                    i51++;
                                                }
                                            } else if ((z2522 || qia.l1) && !U() && charSequence18 != null && (this.K0 == 0 || this.N0 == 1)) {
                                                try {
                                                    a77Var7 = this.g1;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                }
                                                if (a77Var7 != null && a77Var7.r2()) {
                                                    CharSequence w15 = hl.w1(charSequence18, this.g1.a2, this.K4);
                                                    if (w15 != null) {
                                                        charSequence20 = w15;
                                                        TextPaint textPaint8 = xrb.F0;
                                                        Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                                                        TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                                                        this.t3 = i4b.b(charSequence20, textPaint8, max, 0.0f, max, 1);
                                                        charSequence18 = charSequence20;
                                                        this.b3 = hl.M(51.0f);
                                                        M4 = (this.S || !this.Q) ? 0 : hl.M(20.0f);
                                                        i14 = 0;
                                                        while (true) {
                                                            imageReceiverArr2 = this.W1;
                                                            if (i14 >= imageReceiverArr2.length) {
                                                                break;
                                                            }
                                                            imageReceiverArr2[i14].M0 = hl.M(40.0f) + i13 + M4;
                                                            i14++;
                                                        }
                                                    }
                                                }
                                                charSequence20 = charSequence18;
                                                TextPaint textPaint82 = xrb.F0;
                                                Layout.Alignment alignment42 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt42 = TextUtils.TruncateAt.END;
                                                this.t3 = i4b.b(charSequence20, textPaint82, max, 0.0f, max, 1);
                                                charSequence18 = charSequence20;
                                                this.b3 = hl.M(51.0f);
                                                if (this.S) {
                                                }
                                                i14 = 0;
                                                while (true) {
                                                    imageReceiverArr2 = this.W1;
                                                    if (i14 >= imageReceiverArr2.length) {
                                                    }
                                                    imageReceiverArr2[i14].M0 = hl.M(40.0f) + i13 + M4;
                                                    i14++;
                                                }
                                            } else {
                                                this.t3 = null;
                                                if (this.s2 || qia.l1) {
                                                    this.b3 = hl.M(32.0f);
                                                    int M34 = (this.S && this.Q) ? hl.M(20.0f) : 0;
                                                    int i52 = 0;
                                                    while (true) {
                                                        ImageReceiver[] imageReceiverArr5 = this.W1;
                                                        if (i52 >= imageReceiverArr5.length) {
                                                            break;
                                                        }
                                                        imageReceiverArr5[i52].M0 = hl.M(21.0f) + i13 + M34;
                                                        i52++;
                                                    }
                                                } else {
                                                    this.b3 = hl.M(f4);
                                                }
                                            }
                                            if (this.R) {
                                                this.b3 = hl.M(20.0f) + this.b3;
                                            }
                                            this.o3 = hm.update(0, (View) this, this.o3, this.t3);
                                            if (TextUtils.isEmpty(str19)) {
                                                this.i3 = null;
                                            } else {
                                                this.i3 = new StaticLayout(TextUtils.ellipsize(bw3.l(str19, this.b0.getFontMetricsInt(), false), this.b0, max - hl.M(26.0f), TextUtils.TruncateAt.END), this.b0, max - hl.M(20.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.l3.addAll(this.m3);
                                                this.m3.clear();
                                                hta.c(this, this.i3, this.l3, this.m3);
                                            }
                                            this.p3 = hm.update(0, (View) this, this.p3, this.i3);
                                            if (!TextUtils.isEmpty(charSequence15)) {
                                                if ((this.s2 || qia.l1) && !U()) {
                                                    TextPaint textPaint9 = xrb.G0[this.F0 ? 1 : 0];
                                                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                                                    float M35 = hl.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                                                    this.g3 = i4b.b(charSequence15, textPaint9, max, M35, max, 1);
                                                } else {
                                                    int i53 = max;
                                                    try {
                                                        this.g3 = new StaticLayout(TextUtils.ellipsize(charSequence15, this.b0, max - hl.M(12.0f), TextUtils.TruncateAt.END), xrb.G0[this.F0 ? 1 : 0], i53, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        max = i53;
                                                        ed4.f(e);
                                                        if (charSequence17 instanceof Spannable) {
                                                        }
                                                        if (this.s2) {
                                                        }
                                                        this.b0 = xrb.E0[this.F0 ? 1 : 0];
                                                        charSequence21 = charSequence18;
                                                        charSequence22 = null;
                                                        Layout.Alignment alignment22 = Layout.Alignment.ALIGN_NORMAL;
                                                        if (this.s2) {
                                                        }
                                                        if (this.S1 > 0) {
                                                        }
                                                        int i2522 = max;
                                                        TextPaint textPaint622 = this.b0;
                                                        float M922 = hl.M(1.0f);
                                                        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                                                        this.f3 = i4b.b(charSequence21, textPaint622, i2522, M922, i2522, charSequence22 == null ? 1 : 2);
                                                        max = i2522;
                                                        this.j3.addAll(this.k3);
                                                        this.k3.clear();
                                                        b2 = 3;
                                                        hta.b(this, this.f3, -2, -2, this.j3, this.k3);
                                                        this.n3 = hm.update(0, (View) this, this.n3, this.f3);
                                                        z13 = xd6.a0;
                                                        StaticLayout staticLayout422 = this.A2;
                                                        if (z13) {
                                                        }
                                                        staticLayout2 = this.g3;
                                                        if (staticLayout2 != null) {
                                                        }
                                                        n0();
                                                    }
                                                }
                                            }
                                            if (charSequence17 instanceof Spannable) {
                                                try {
                                                    Spannable spannable = (Spannable) charSequence17;
                                                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                                                        if ((obj instanceof ClickableSpan) || (obj instanceof tk2) || ((this.L0 == 0 && !Y() && (obj instanceof xbc)) || (obj instanceof pk2) || (obj instanceof f59) || (obj instanceof e59) || ((obj instanceof StyleSpan) && ((StyleSpan) obj).getStyle() == 1))) {
                                                            spannable.removeSpan(obj);
                                                        }
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    staticLayout = null;
                                                    b2 = 3;
                                                    this.f3 = staticLayout;
                                                    ed4.f(e);
                                                    this.n3 = hm.update(0, (View) this, this.n3, this.f3);
                                                    z13 = xd6.a0;
                                                    StaticLayout staticLayout4222 = this.A2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.g3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    n0();
                                                }
                                            }
                                            if ((!this.s2 || qia.l1) && !U() && this.K0 != 0 && this.N0 > 1) {
                                                this.b0 = xrb.E0[this.F0 ? 1 : 0];
                                                charSequence21 = charSequence18;
                                                charSequence22 = null;
                                            } else {
                                                if ((this.s2 || qia.l1) && !U() && charSequence18 == null) {
                                                    charSequence23 = charSequence17;
                                                    if (gd2.p0(this.h2)) {
                                                        charSequence23 = charSequence17;
                                                    }
                                                    charSequence22 = charSequence18;
                                                    charSequence21 = charSequence23;
                                                }
                                                charSequence23 = (Z() || !(charSequence17 instanceof Spanned) || ((yf3[]) ((Spanned) charSequence17).getSpans(0, charSequence17.length(), yf3.class)).length > 0) ? TextUtils.ellipsize(charSequence17, this.b0, max - hl.M(12.0f), TextUtils.TruncateAt.END) : TextUtils.ellipsize(charSequence17, this.b0, max - hl.M(((this.M4 + 2) * this.S1) + 15), TextUtils.TruncateAt.END);
                                                charSequence22 = charSequence18;
                                                charSequence21 = charSequence23;
                                            }
                                            Layout.Alignment alignment222 = Layout.Alignment.ALIGN_NORMAL;
                                            if ((!this.s2 || qia.l1) && !U()) {
                                                if (this.S1 > 0 && charSequence22 != null) {
                                                    max += hl.M(5.0f);
                                                }
                                                int i25222 = max;
                                                TextPaint textPaint6222 = this.b0;
                                                float M9222 = hl.M(1.0f);
                                                TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
                                                this.f3 = i4b.b(charSequence21, textPaint6222, i25222, M9222, i25222, charSequence22 == null ? 1 : 2);
                                                max = i25222;
                                            } else {
                                                if (this.S1 > 0) {
                                                    max += hl.M(((this.M4 + 2) * r0) + 3);
                                                    if (xd6.a0 && !Z()) {
                                                        this.c3 -= hl.M(((this.M4 + 2) * this.S1) + 3);
                                                    }
                                                }
                                                int i54 = max;
                                                try {
                                                    this.f3 = new StaticLayout(charSequence21, this.b0, i54, alignment222, 1.0f, 0.0f, false);
                                                    max = i54;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    b2 = 3;
                                                    max = i54;
                                                    staticLayout = null;
                                                    this.f3 = staticLayout;
                                                    ed4.f(e);
                                                    this.n3 = hm.update(0, (View) this, this.n3, this.f3);
                                                    z13 = xd6.a0;
                                                    StaticLayout staticLayout42222 = this.A2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.g3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    n0();
                                                }
                                            }
                                            this.j3.addAll(this.k3);
                                            this.k3.clear();
                                            b2 = 3;
                                            hta.b(this, this.f3, -2, -2, this.j3, this.k3);
                                            this.n3 = hm.update(0, (View) this, this.n3, this.f3);
                                            z13 = xd6.a0;
                                            StaticLayout staticLayout422222 = this.A2;
                                            if (z13) {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineRight = this.A2.getLineRight(0);
                                                    if (this.E2) {
                                                        lineRight = Math.min(this.z2, lineRight);
                                                    }
                                                    if (lineRight == this.z2) {
                                                        double ceil2 = Math.ceil(this.A2.getLineWidth(0));
                                                        if (this.E2) {
                                                            ceil2 = Math.min(this.z2, ceil2);
                                                        }
                                                        double d2 = this.z2;
                                                        if (ceil2 < d2) {
                                                            this.y2 = (int) (this.y2 - (d2 - ceil2));
                                                        }
                                                    }
                                                    if (this.l4) {
                                                        this.y2 = hl.M(21.0f) + this.y2;
                                                    }
                                                    int M36 = (int) (this.y2 + lineRight + hl.M(6.0f));
                                                    this.I2 = M36;
                                                    if (this.m4) {
                                                        this.J2 = hl.M(30.0f) + M36;
                                                    } else if (this.q4 == b2) {
                                                        this.J2 = hl.M(6.0f) + xrb.h1.getIntrinsicWidth() + M36;
                                                    }
                                                }
                                                StaticLayout staticLayout5 = this.f3;
                                                float f11 = 2.1474836E9f;
                                                if (staticLayout5 != null && (lineCount3 = staticLayout5.getLineCount()) > 0) {
                                                    float f12 = 2.1474836E9f;
                                                    for (int i55 = 0; i55 < lineCount3; i55++) {
                                                        f12 = Math.min(f12, this.f3.getLineLeft(i55));
                                                    }
                                                    this.c3 = (int) (this.c3 - f12);
                                                }
                                                StaticLayout staticLayout6 = this.i3;
                                                if (staticLayout6 != null && (lineCount2 = staticLayout6.getLineCount()) > 0) {
                                                    float f13 = 2.1474836E9f;
                                                    for (int i56 = 0; i56 < lineCount2; i56++) {
                                                        f13 = Math.min(f13, this.i3.getLineLeft(i56));
                                                    }
                                                    this.d3 = (int) (this.d3 - f13);
                                                }
                                                StaticLayout staticLayout7 = this.g3;
                                                if (staticLayout7 != null && (lineCount = staticLayout7.getLineCount()) > 0) {
                                                    for (int i57 = 0; i57 < lineCount; i57++) {
                                                        f11 = Math.min(f11, this.g3.getLineLeft(i57));
                                                    }
                                                    this.e3 = (int) (this.e3 - f11);
                                                }
                                                StaticLayout staticLayout8 = this.t3;
                                                if (staticLayout8 != null && staticLayout8.getLineCount() > 0) {
                                                    this.s3 = (int) (this.s3 - this.t3.getLineLeft(0));
                                                }
                                            } else {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineLeft = this.A2.getLineLeft(0);
                                                    double ceil3 = Math.ceil(this.A2.getLineWidth(0));
                                                    int M37 = hl.M(12.0f) + this.y2;
                                                    this.y2 = M37;
                                                    if (this.l4) {
                                                        this.y2 = hl.M(21.0f) + M37;
                                                    }
                                                    if (this.E2) {
                                                        ceil3 = Math.min(this.z2, ceil3);
                                                    }
                                                    boolean z34 = this.a1;
                                                    if ((z34 || this.c1 || this.d1 > 0.0f) && this.q4 == b2) {
                                                        int M38 = (int) ((((this.z2 - ceil3) + this.y2) - hl.M(6.0f)) - xrb.h1.getIntrinsicWidth());
                                                        this.I2 = M38;
                                                        this.J2 = (M38 - hl.M(6.0f)) - xrb.b1.getIntrinsicWidth();
                                                    } else if ((z34 || this.c1 || this.d1 > 0.0f) && !this.k4 && this.q4 == 0) {
                                                        boolean z35 = this.m4;
                                                        int i58 = this.y2;
                                                        int i59 = this.z2;
                                                        if (z35) {
                                                            int M39 = (int) ((((i59 - ceil3) - lineLeft) + i58) - hl.M(24.0f));
                                                            this.I2 = M39;
                                                            this.J2 = (M39 - hl.M(6.0f)) - xrb.b1.getIntrinsicWidth();
                                                        } else {
                                                            this.I2 = (int) ((((i59 - ceil3) + i58) - hl.M(6.0f)) - xrb.b1.getIntrinsicWidth());
                                                        }
                                                    } else if (this.k4) {
                                                        this.I2 = (int) ((((this.z2 - ceil3) + this.y2) - hl.M(6.0f)) - xrb.e1.getIntrinsicWidth());
                                                    } else if (this.m4) {
                                                        int M40 = (int) ((((this.z2 - ceil3) - lineLeft) + this.y2) - hl.M(24.0f));
                                                        this.I2 = M40;
                                                        this.J2 = (M40 - hl.M(6.0f)) - xrb.b1.getIntrinsicWidth();
                                                    } else {
                                                        byte b5 = this.q4;
                                                        int i60 = this.y2;
                                                        int i61 = this.z2;
                                                        if (b5 != 0) {
                                                            double M41 = ((i61 - ceil3) + i60) - hl.M(6.0f);
                                                            byte b6 = this.q4;
                                                            this.I2 = (int) (M41 - (b6 != 1 ? b6 != b2 ? xrb.g1 : xrb.h1 : xrb.f1).getIntrinsicWidth());
                                                        } else {
                                                            this.I2 = (int) ((((i61 - ceil3) + i60) - hl.M(6.0f)) - xrb.b1.getIntrinsicWidth());
                                                        }
                                                    }
                                                    if (lineLeft == 0.0f) {
                                                        double d3 = this.z2;
                                                        if (ceil3 < d3) {
                                                            this.y2 = (int) ((d3 - ceil3) + this.y2);
                                                        }
                                                    }
                                                }
                                                StaticLayout staticLayout9 = this.f3;
                                                int i62 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                if (staticLayout9 != null && (lineCount6 = staticLayout9.getLineCount()) > 0) {
                                                    int i63 = Integer.MAX_VALUE;
                                                    int i64 = 0;
                                                    while (true) {
                                                        if (i64 >= lineCount6) {
                                                            break;
                                                        }
                                                        if (this.f3.getLineLeft(i64) != 0.0f) {
                                                            i63 = 0;
                                                            break;
                                                        } else {
                                                            i63 = Math.min(i63, (int) (max - Math.ceil(this.f3.getLineWidth(i64))));
                                                            i64++;
                                                        }
                                                    }
                                                    if (i63 != Integer.MAX_VALUE) {
                                                        this.c3 += i63;
                                                    }
                                                }
                                                StaticLayout staticLayout10 = this.g3;
                                                if (staticLayout10 != null && (lineCount5 = staticLayout10.getLineCount()) > 0) {
                                                    int i65 = Integer.MAX_VALUE;
                                                    int i66 = 0;
                                                    while (true) {
                                                        if (i66 >= lineCount5) {
                                                            break;
                                                        }
                                                        if (this.g3.getLineLeft(i66) != 0.0f) {
                                                            i65 = 0;
                                                            break;
                                                        } else {
                                                            i65 = Math.min(i65, (int) (max - Math.ceil(this.g3.getLineWidth(i66))));
                                                            i66++;
                                                        }
                                                    }
                                                    if (i65 != Integer.MAX_VALUE) {
                                                        this.e3 += i65;
                                                    }
                                                }
                                                StaticLayout staticLayout11 = this.t3;
                                                if (staticLayout11 != null && staticLayout11.getLineCount() > 0 && this.t3.getLineLeft(0) == 0.0f) {
                                                    double ceil4 = Math.ceil(this.t3.getLineWidth(0));
                                                    double d4 = max;
                                                    if (ceil4 < d4) {
                                                        this.s3 = (int) ((d4 - ceil4) + this.s3);
                                                    }
                                                }
                                                StaticLayout staticLayout12 = this.i3;
                                                if (staticLayout12 != null && (lineCount4 = staticLayout12.getLineCount()) > 0) {
                                                    for (int i67 = 0; i67 < lineCount4; i67++) {
                                                        i62 = (int) Math.min(i62, this.i3.getWidth() - this.i3.getLineRight(i67));
                                                    }
                                                    this.d3 += i62;
                                                }
                                            }
                                            staticLayout2 = this.g3;
                                            if (staticLayout2 != null && this.k2 >= 0 && staticLayout2.getText().length() > 0) {
                                                if (i7 >= 0 || (i15 = i7 + 1) >= this.g3.getText().length()) {
                                                    primaryHorizontal = this.g3.getPrimaryHorizontal(0);
                                                    primaryHorizontal2 = this.g3.getPrimaryHorizontal(1);
                                                } else {
                                                    primaryHorizontal = this.g3.getPrimaryHorizontal(i7);
                                                    primaryHorizontal2 = this.g3.getPrimaryHorizontal(i15);
                                                }
                                                int i68 = this.e3;
                                                if (primaryHorizontal >= primaryHorizontal2) {
                                                    this.D4 = (int) (i68 + primaryHorizontal);
                                                } else {
                                                    this.D4 = (int) (i68 + primaryHorizontal2 + hl.M(3.0f));
                                                }
                                            }
                                            n0();
                                        }
                                        str17 = xd6.L0(2131754121);
                                    }
                                    str19 = str27;
                                    i7 = i4;
                                    charSequence16 = str17;
                                    str27 = str15;
                                    charSequence15 = charSequence4;
                                    str20 = str14;
                                    charSequence19 = charSequence5;
                                }
                                str13 = "";
                                a77Var4 = this.g1;
                                if (a77Var4 != null) {
                                }
                                this.R2 = false;
                                this.S2 = false;
                                this.T2 = a77Var4 == null && a77Var4.n4() && this.I0 == wec.h(this.G0).e();
                                z7 = false;
                                this.H3 = false;
                                this.c4 = false;
                                this.d4 = false;
                                this.e4 = false;
                                this.u3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.Q2 = z7;
                                s1 = ef7.s1(this.G0);
                                if (this.k1 == 0) {
                                    this.A3 = true;
                                    this.Q2 = true;
                                    i8 = s1.t2;
                                    if (i8 != 0) {
                                    }
                                }
                                str16 = str13;
                                str17 = this.M0;
                                if (str17 == null) {
                                }
                                str19 = str27;
                                i7 = i4;
                                charSequence16 = str17;
                                str27 = str15;
                                charSequence15 = charSequence4;
                                str20 = str14;
                                charSequence19 = charSequence5;
                            }
                        }
                    }
                    if (gd2.T(this.h2)) {
                        TLRPC.Chat chat11 = this.h2;
                        if (!chat11.megagroup) {
                            if (!chat11.creator) {
                                TLRPC.TL_chatAdminRights tL_chatAdminRights = chat11.admin_rights;
                                if (tL_chatAdminRights != null) {
                                }
                                this.m2 = null;
                                this.l2 = false;
                                str2 = "d ";
                                if (!Z()) {
                                }
                                if (!this.y0) {
                                    this.z0 = true;
                                    SpannableStringBuilder spannableStringBuilder112 = new SpannableStringBuilder(charSequence5);
                                    spannableStringBuilder112.insert(0, (CharSequence) str2);
                                    gn2 gn2Var32 = new gn2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    gn2Var32.I = 1.25f;
                                    gn2Var32.J = 1.25f;
                                    gn2Var32.H = 0.9f;
                                    gn2Var32.x = 0.9f;
                                    spannableStringBuilder112.setSpan(gn2Var32, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.g1.k.action).message;
                                    if (tL_textWithEntities != null) {
                                        this.b0 = xrb.E0[this.F0 ? 1 : 0];
                                    }
                                    charSequence5 = spannableStringBuilder112;
                                }
                                if (TextUtils.isEmpty(this.J0)) {
                                }
                                str13 = "";
                                a77Var4 = this.g1;
                                if (a77Var4 != null) {
                                }
                                this.R2 = false;
                                this.S2 = false;
                                this.T2 = a77Var4 == null && a77Var4.n4() && this.I0 == wec.h(this.G0).e();
                                z7 = false;
                                this.H3 = false;
                                this.c4 = false;
                                this.d4 = false;
                                this.e4 = false;
                                this.u3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.Q2 = z7;
                                s1 = ef7.s1(this.G0);
                                if (this.k1 == 0) {
                                }
                                str16 = str13;
                                str17 = this.M0;
                                if (str17 == null) {
                                }
                                str19 = str27;
                                i7 = i4;
                                charSequence16 = str17;
                                str27 = str15;
                                charSequence15 = charSequence4;
                                str20 = str14;
                                charSequence19 = charSequence5;
                            }
                        }
                    }
                    chat = this.h2;
                    if (chat != null) {
                        if (chat.left) {
                        }
                        this.m2 = null;
                        this.l2 = false;
                        str2 = "d ";
                        if (!Z()) {
                        }
                        if (!this.y0) {
                        }
                        if (TextUtils.isEmpty(this.J0)) {
                        }
                        str13 = "";
                        a77Var4 = this.g1;
                        if (a77Var4 != null) {
                        }
                        this.R2 = false;
                        this.S2 = false;
                        this.T2 = a77Var4 == null && a77Var4.n4() && this.I0 == wec.h(this.G0).e();
                        z7 = false;
                        this.H3 = false;
                        this.c4 = false;
                        this.d4 = false;
                        this.e4 = false;
                        this.u3 = false;
                        str14 = str3;
                        str15 = str14;
                        this.Q2 = z7;
                        s1 = ef7.s1(this.G0);
                        if (this.k1 == 0) {
                        }
                        str16 = str13;
                        str17 = this.M0;
                        if (str17 == null) {
                        }
                        str19 = str27;
                        i7 = i4;
                        charSequence16 = str17;
                        str27 = str15;
                        charSequence15 = charSequence4;
                        str20 = str14;
                        charSequence19 = charSequence5;
                    }
                    if (gd2.c0(chat)) {
                    }
                    str2 = "d ";
                    if (!Z()) {
                    }
                    if (!this.y0) {
                    }
                    if (TextUtils.isEmpty(this.J0)) {
                    }
                    str13 = "";
                    a77Var4 = this.g1;
                    if (a77Var4 != null) {
                    }
                    this.R2 = false;
                    this.S2 = false;
                    this.T2 = a77Var4 == null && a77Var4.n4() && this.I0 == wec.h(this.G0).e();
                    z7 = false;
                    this.H3 = false;
                    this.c4 = false;
                    this.d4 = false;
                    this.e4 = false;
                    this.u3 = false;
                    str14 = str3;
                    str15 = str14;
                    this.Q2 = z7;
                    s1 = ef7.s1(this.G0);
                    if (this.k1 == 0) {
                    }
                    str16 = str13;
                    str17 = this.M0;
                    if (str17 == null) {
                    }
                    str19 = str27;
                    i7 = i4;
                    charSequence16 = str17;
                    str27 = str15;
                    charSequence15 = charSequence4;
                    str20 = str14;
                    charSequence19 = charSequence5;
                }
                draftMessage = this.m2;
                if (draftMessage != null) {
                    if (i2 > draftMessage.date) {
                    }
                }
                if (gd2.T(this.h2)) {
                }
                chat = this.h2;
                if (chat != null) {
                }
                if (gd2.c0(chat)) {
                }
                str2 = "d ";
                if (!Z()) {
                }
                if (!this.y0) {
                }
                if (TextUtils.isEmpty(this.J0)) {
                }
                str13 = "";
                a77Var4 = this.g1;
                if (a77Var4 != null) {
                }
                this.R2 = false;
                this.S2 = false;
                this.T2 = a77Var4 == null && a77Var4.n4() && this.I0 == wec.h(this.G0).e();
                z7 = false;
                this.H3 = false;
                this.c4 = false;
                this.d4 = false;
                this.e4 = false;
                this.u3 = false;
                str14 = str3;
                str15 = str14;
                this.Q2 = z7;
                s1 = ef7.s1(this.G0);
                if (this.k1 == 0) {
                }
                str16 = str13;
                str17 = this.M0;
                if (str17 == null) {
                }
                str19 = str27;
                i7 = i4;
                charSequence16 = str17;
                str27 = str15;
                charSequence15 = charSequence4;
                str20 = str14;
                charSequence19 = charSequence5;
            }
            str = "%d";
            charSequence = charSequence25;
            i2 = this.S0;
            if (i2 == 0) {
                i2 = a77Var6.k.date;
            }
            if (!this.Q) {
            }
            if (!this.l2) {
            }
            draftMessage = this.m2;
            if (draftMessage != null) {
            }
            if (gd2.T(this.h2)) {
            }
            chat = this.h2;
            if (chat != null) {
            }
            if (gd2.c0(chat)) {
            }
            str2 = "d ";
            if (!Z()) {
            }
            if (!this.y0) {
            }
            if (TextUtils.isEmpty(this.J0)) {
            }
            str13 = "";
            a77Var4 = this.g1;
            if (a77Var4 != null) {
            }
            this.R2 = false;
            this.S2 = false;
            this.T2 = a77Var4 == null && a77Var4.n4() && this.I0 == wec.h(this.G0).e();
            z7 = false;
            this.H3 = false;
            this.c4 = false;
            this.d4 = false;
            this.e4 = false;
            this.u3 = false;
            str14 = str3;
            str15 = str14;
            this.Q2 = z7;
            s1 = ef7.s1(this.G0);
            if (this.k1 == 0) {
            }
            str16 = str13;
            str17 = this.M0;
            if (str17 == null) {
            }
            str19 = str27;
            i7 = i4;
            charSequence16 = str17;
            str27 = str15;
            charSequence15 = charSequence4;
            str20 = str14;
            charSequence19 = charSequence5;
        }
        charSequence18 = L0;
        charSequence17 = charSequence19;
        if (z5) {
        }
        if (N()) {
        }
        if (xd6.a0) {
        }
        if (this.H2) {
        }
        if (this.T2) {
        }
        if (this.a1) {
        }
        if (!this.m4) {
        }
        if (z11) {
        }
        if (this.l4) {
        }
        M7 = this.z2 - hl.M(12.0f);
        if (M7 < 0) {
        }
        if (charSequence16 instanceof String) {
        }
        if (this.E2) {
        }
        float f1022 = M7;
        this.S = xrb.A0[this.F0 ? 1 : 0].measureText(charSequence16.toString()) > f1022;
        if (!this.R) {
        }
        CharSequence l322 = bw3.l(charSequence16, xrb.A0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
        a77 a77Var2222 = this.g1;
        if (a77Var2222 == null) {
        }
        if (this.R) {
        }
        this.C2 = (this.E2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -hl.M(f3);
        this.D2 = this.A2.isRtlCharAt(0);
        this.q3 = hm.update(0, (View) this, this.q3, this.A2);
        if (this.s2) {
        }
        f4 = 39.0f;
        f5 = 8.0f;
        f6 = 13.0f;
        M = hl.M(11.0f);
        this.r3 = hl.M(32.0f);
        this.N2 = hl.M(13.0f);
        this.v3 = hl.M(42.33f);
        this.D3 = hl.M(43.0f);
        this.N3 = hl.M(42.33f);
        this.X2 = hl.M(13.0f);
        int measuredWidth4222 = getMeasuredWidth() - hl.M(this.J + 21);
        if (xd6.a0) {
        }
        this.v0.F.set(M2, M, hl.M(56.0f) + M2, hl.M(56.0f) + M);
        i11 = 0;
        while (true) {
            imageReceiverArr = this.W1;
            if (i11 < imageReceiverArr.length) {
            }
            imageReceiverArr[i11].i0(((this.M4 + 2) * i11) + M3, ((hl.M(31.0f) + M) + (this.R ? hl.M(20.0f) : 0)) - ((this.s2 || qia.l1 || (a3dVar = this.u0) == null || a3dVar.D()) ? 0 : hl.M(9.0f)), hl.M(18.0f), hl.M(18.0f));
            i11++;
        }
        i12 = measuredWidth4222;
        i13 = M;
        if (xd6.a0) {
        }
        if (this.R) {
        }
        if (!this.s2) {
            this.N2 -= hl.M(6.0f);
            this.X2 -= hl.M(6.0f);
            if (getIsPinned()) {
            }
            if (this.u3) {
            }
            if (this.u3) {
            }
            this.I3 = z12;
            if (z12) {
            }
            if (z16) {
            }
            max = Math.max(hl.M(12.0f), i12);
            this.h3 = hl.M((!this.s2 || qia.l1) ? 58.0f : 62.0f);
            if (!this.s2) {
                this.h3 -= hl.M(!Z() ? 10.0f : 12.0f);
                Z2 = Z();
                boolean z25222 = this.s2;
                if (!Z2) {
                }
                if (this.R) {
                }
                this.o3 = hm.update(0, (View) this, this.o3, this.t3);
                if (TextUtils.isEmpty(str19)) {
                }
                this.p3 = hm.update(0, (View) this, this.p3, this.i3);
                if (!TextUtils.isEmpty(charSequence15)) {
                }
                if (charSequence17 instanceof Spannable) {
                }
                if (this.s2) {
                }
                this.b0 = xrb.E0[this.F0 ? 1 : 0];
                charSequence21 = charSequence18;
                charSequence22 = null;
                Layout.Alignment alignment2222 = Layout.Alignment.ALIGN_NORMAL;
                if (this.s2) {
                }
                if (this.S1 > 0) {
                    max += hl.M(5.0f);
                }
                int i252222 = max;
                TextPaint textPaint62222 = this.b0;
                float M92222 = hl.M(1.0f);
                TextUtils.TruncateAt truncateAt2222 = TextUtils.TruncateAt.END;
                this.f3 = i4b.b(charSequence21, textPaint62222, i252222, M92222, i252222, charSequence22 == null ? 1 : 2);
                max = i252222;
                this.j3.addAll(this.k3);
                this.k3.clear();
                b2 = 3;
                hta.b(this, this.f3, -2, -2, this.j3, this.k3);
                this.n3 = hm.update(0, (View) this, this.n3, this.f3);
                z13 = xd6.a0;
                StaticLayout staticLayout4222222 = this.A2;
                if (z13) {
                }
                staticLayout2 = this.g3;
                if (staticLayout2 != null) {
                    if (i7 >= 0) {
                    }
                    primaryHorizontal = this.g3.getPrimaryHorizontal(0);
                    primaryHorizontal2 = this.g3.getPrimaryHorizontal(1);
                    int i682 = this.e3;
                    if (primaryHorizontal >= primaryHorizontal2) {
                    }
                }
                n0();
            }
            this.h3 -= hl.M(!Z() ? 10.0f : 12.0f);
            Z2 = Z();
            boolean z252222 = this.s2;
            if (!Z2) {
            }
            if (this.R) {
            }
            this.o3 = hm.update(0, (View) this, this.o3, this.t3);
            if (TextUtils.isEmpty(str19)) {
            }
            this.p3 = hm.update(0, (View) this, this.p3, this.i3);
            if (!TextUtils.isEmpty(charSequence15)) {
            }
            if (charSequence17 instanceof Spannable) {
            }
            if (this.s2) {
            }
            this.b0 = xrb.E0[this.F0 ? 1 : 0];
            charSequence21 = charSequence18;
            charSequence22 = null;
            Layout.Alignment alignment22222 = Layout.Alignment.ALIGN_NORMAL;
            if (this.s2) {
            }
            if (this.S1 > 0) {
            }
            int i2522222 = max;
            TextPaint textPaint622222 = this.b0;
            float M922222 = hl.M(1.0f);
            TextUtils.TruncateAt truncateAt22222 = TextUtils.TruncateAt.END;
            this.f3 = i4b.b(charSequence21, textPaint622222, i2522222, M922222, i2522222, charSequence22 == null ? 1 : 2);
            max = i2522222;
            this.j3.addAll(this.k3);
            this.k3.clear();
            b2 = 3;
            hta.b(this, this.f3, -2, -2, this.j3, this.k3);
            this.n3 = hm.update(0, (View) this, this.n3, this.f3);
            z13 = xd6.a0;
            StaticLayout staticLayout42222222 = this.A2;
            if (z13) {
            }
            staticLayout2 = this.g3;
            if (staticLayout2 != null) {
            }
            n0();
        }
        this.N2 -= hl.M(6.0f);
        this.X2 -= hl.M(6.0f);
        if (getIsPinned()) {
        }
        if (this.u3) {
        }
        if (this.u3) {
        }
        this.I3 = z12;
        if (z12) {
        }
        if (z16) {
        }
        max = Math.max(hl.M(12.0f), i12);
        this.h3 = hl.M((!this.s2 || qia.l1) ? 58.0f : 62.0f);
        if (!this.s2) {
        }
        this.h3 -= hl.M(!Z() ? 10.0f : 12.0f);
        Z2 = Z();
        boolean z2522222 = this.s2;
        if (!Z2) {
        }
        if (this.R) {
        }
        this.o3 = hm.update(0, (View) this, this.o3, this.t3);
        if (TextUtils.isEmpty(str19)) {
        }
        this.p3 = hm.update(0, (View) this, this.p3, this.i3);
        if (!TextUtils.isEmpty(charSequence15)) {
        }
        if (charSequence17 instanceof Spannable) {
        }
        if (this.s2) {
        }
        this.b0 = xrb.E0[this.F0 ? 1 : 0];
        charSequence21 = charSequence18;
        charSequence22 = null;
        Layout.Alignment alignment222222 = Layout.Alignment.ALIGN_NORMAL;
        if (this.s2) {
        }
        if (this.S1 > 0) {
        }
        int i25222222 = max;
        TextPaint textPaint6222222 = this.b0;
        float M9222222 = hl.M(1.0f);
        TextUtils.TruncateAt truncateAt222222 = TextUtils.TruncateAt.END;
        this.f3 = i4b.b(charSequence21, textPaint6222222, i25222222, M9222222, i25222222, charSequence22 == null ? 1 : 2);
        max = i25222222;
        this.j3.addAll(this.k3);
        this.k3.clear();
        b2 = 3;
        hta.b(this, this.f3, -2, -2, this.j3, this.k3);
        this.n3 = hm.update(0, (View) this, this.n3, this.f3);
        z13 = xd6.a0;
        StaticLayout staticLayout422222222 = this.A2;
        if (z13) {
        }
        staticLayout2 = this.g3;
        if (staticLayout2 != null) {
        }
        n0();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (jgb.x1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public ag3(Context context, boolean z) {
        this(null, context, z, wec.t0, null);
    }
}
