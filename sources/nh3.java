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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class nh3 extends hg0 implements ccb, ptb {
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
    public rl0 E0;
    public float E1;
    public boolean E2;
    public int E3;
    public final sl3 E4;
    public boolean F;
    public boolean F0;
    public boolean F1;
    public Paint F2;
    public int F3;
    public StaticLayout F4;
    public boolean G;
    public final int G0;
    public final u51 G1;
    public Paint G2;
    public float G3;
    public int G4;
    public bka H;
    public ih3 H0;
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
    public nqb J1;
    public int J2;
    public int J3;
    public final kh3 J4;
    public byte K;
    public int K0;
    public boolean K1;
    public int K2;
    public LayerDrawable K3;
    public final stb K4;
    public byte L;
    public long L0;
    public xl3 L1;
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
    public mh3 O4;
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
    public l79 R1;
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
    public final dn0 T3;
    public gq8 T4;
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
    public ed8 a2;
    public int a3;
    public StaticLayout a4;
    public Runnable a5;
    public TextPaint b0;
    public boolean b1;
    public final pc0 b2;
    public int b3;
    public StaticLayout b4;
    public Paint c0;
    public boolean c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public ac1 d0;
    public float d1;
    public float d2;
    public int d3;
    public boolean d4;
    public jh3 e0;
    public boolean e1;
    public final hh3 e2;
    public int e3;
    public boolean e4;
    public boolean f;
    public boolean f0;
    public boolean f1;
    public q39 f2;
    public StaticLayout f3;
    public int f4;
    public boolean g0;
    public u87 g1;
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
    public final um n2;
    public lm n3;
    public final tb n4;
    public oyb o0;
    public boolean o1;
    public boolean o2;
    public lm o3;
    public final cm o4;
    public Paint p0;
    public float p1;
    public final um p2;
    public lm p3;
    public final cm p4;
    public Paint q0;
    public float q1;
    public long q2;
    public lm q3;
    public byte q4;
    public boolean r;
    public boolean r0;
    public float r1;
    public za r2;
    public int r3;
    public boolean r4;
    public l79 s;
    public boolean s0;
    public float s1;
    public final boolean s2;
    public int s3;
    public final RectF s4;
    public boolean t0;
    public int t1;
    public boolean t2;
    public StaticLayout t3;
    public am3 t4;
    public d5d u0;
    public float u1;
    public boolean u2;
    public boolean u3;
    private Path u4;
    public final fh3 v0;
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
    public fva x0;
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
    public l79 z1;
    public int z2;
    public boolean z3;
    public float z4;

    /* JADX WARN: Multi-variable type inference failed */
    public nh3(sl3 sl3Var, Context context, boolean z, int i, stb stbVar) {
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
        fh3 fh3Var = new fh3(this);
        this.v0 = fh3Var;
        this.A0 = true;
        this.D0 = 0.0f;
        this.e1 = false;
        this.f1 = false;
        this.G1 = new u51(this);
        this.H1 = new Paint(1);
        this.I1 = new RectF();
        this.M1 = false;
        this.V1 = new boolean[3];
        this.W1 = new ImageReceiver[3];
        this.X1 = new boolean[3];
        this.Y1 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Z1 = imageReceiver;
        this.b2 = new pc0((stb) null);
        this.e2 = new hh3(0 == true ? 1 : 0);
        k63 k63Var = k63.h;
        this.n2 = new um(this, 0L, 350L, k63Var);
        this.p2 = new um(this, 0L, 350L, k63Var);
        this.j3 = new Stack();
        this.k3 = new ArrayList();
        this.l3 = new Stack();
        this.m3 = new ArrayList();
        this.M3 = true;
        this.T3 = new dn0(320L, this, k63Var);
        this.W3 = 1.0f;
        this.X3 = 1.0f;
        this.s4 = new RectF();
        this.y4 = -1;
        this.I4 = -1;
        this.J4 = new kh3(this);
        fh3Var.I = true;
        this.K4 = stbVar;
        this.E4 = sl3Var;
        wtb.S(context);
        this.E = false;
        this.F = false;
        imageReceiver.q0(pl.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.W1;
            if (i2 >= imageReceiverArr.length) {
                this.s2 = z;
                this.G0 = i;
                tb tbVar = new tb(b, context, this);
                this.n4 = tbVar;
                addView(tbVar);
                this.o4 = new cm(pl.M(22.0f), tbVar);
                this.p4 = new cm(pl.M(17.0f), this);
                this.Z1.A1 = true;
                return;
            }
            imageReceiverArr[i2] = new ImageReceiver(this);
            ImageReceiver imageReceiver2 = this.W1[i2];
            imageReceiver2.y = true;
            imageReceiver2.q0(pl.M(2.0f));
            this.W1[i2].A1 = true;
            i2++;
        }
    }

    public static SpannableStringBuilder R(int i, CharSequence charSequence, CharSequence charSequence2) {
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

    private u87 getCaptionMessage() {
        CharSequence charSequence;
        if (this.h1 == null) {
            u87 u87Var = this.g1;
            if (u87Var == null || u87Var.z == null) {
                return null;
            }
            return u87Var;
        }
        int i = 0;
        u87 u87Var2 = null;
        for (int i2 = 0; i2 < this.h1.size(); i2++) {
            u87 u87Var3 = (u87) this.h1.get(i2);
            if (u87Var3 != null && (charSequence = u87Var3.z) != null) {
                if (!TextUtils.isEmpty(charSequence)) {
                    i++;
                }
                u87Var2 = u87Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return u87Var2;
    }

    private int getCollapsedHeight() {
        boolean z = this.s2;
        int M = pl.M((z || mka.k1) ? this.L : this.K) + 1;
        if (this.R) {
            M += pl.M(20.0f);
        }
        if (!V() || ((z || mka.k1) && !Z())) {
            return M;
        }
        return pl.M(Z() ? this.N : this.M) + M;
    }

    private Paint getPaintReorderGradient() {
        int v0 = wtb.v0(wtb.d6, this.K4);
        if (this.R4 != v0 || this.S4 == null) {
            this.R4 = v0;
            if (this.S4 == null) {
                this.S4 = new Paint(1);
            }
            this.S4.setShader(new LinearGradient(0.0f, 0.0f, pl.M(24.0f), 0.0f, new int[]{0, v0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.S4;
    }

    private TextPaint getTimeTextPaint() {
        return this.H3 ? W() ? wtb.I0 : wtb.J0 : wtb.H0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.O;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public final void A() {
        TLRPC.Chat chat = this.h2;
        boolean z = chat != null && chat.call_active && chat.call_not_empty;
        this.w2 = z;
        this.r1 = z ? 1.0f : 0.0f;
    }

    public final void C() {
        TLRPC.User X1;
        if (this.g2 != null && (X1 = ah7.s1(this.G0).X1(Long.valueOf(this.g2.id))) != null) {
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

    public final int I() {
        if (!Z() || this.k0 || this.f) {
            return getCollapsedHeight();
        }
        int M = pl.M((this.s2 || mka.k1) ? 86.0f : 91.0f);
        if (this.t2) {
            M++;
        }
        return V() ? pl.M(this.N) + M : M;
    }

    public final void J(int i, int i2) {
        this.z4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B4 = ofFloat;
        ofFloat.setDuration(220L);
        this.B4.setInterpolator(k63.f);
        this.x4 = i;
        this.w4 = i2;
        this.B4.addUpdateListener(new dh3(this, (byte) 2));
        this.B4.addListener(new gh3(this, (byte) 2));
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
    public final boolean K(Canvas canvas) {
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
        gq8 gq8Var;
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
            int w0 = wtb.w0(null, wtb.d6, false);
            if (this.V4 != w0) {
                Drawable drawable3 = this.X4;
                this.V4 = w0;
                drawable3.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            if (this.W4 == null) {
                this.W4 = getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate();
            }
            int M13 = pl.M(19.33f);
            Rect rect = pl.Q;
            int i2 = (int) w;
            int i3 = (int) x;
            int i4 = i3 - M13;
            rect.set((pl.M(1.66f) + i2) - M13, i4, pl.M(1.66f) + i2, i3);
            rect.inset(-pl.M(1.0f), -pl.M(1.0f));
            this.X4.setBounds(rect);
            int i5 = (int) (progress * 255.0f);
            this.X4.setAlpha(i5);
            this.X4.draw(canvas);
            rect.set((pl.M(1.66f) + i2) - M13, i4, pl.M(1.66f) + i2, i3);
            this.W4.setBounds(rect);
            this.W4.setAlpha(i5);
            this.W4.draw(canvas);
            z = true;
        }
        float d = this.n2.d(this.o2 && !z);
        float f8 = 10.0f;
        if (d > 0.0f) {
            float s = this.Z1.s() + pl.M(18.0f);
            float r = this.Z1.r() + pl.M(18.0f);
            canvas.save();
            wtb.s0.setColor(wtb.v0(wtb.d6, this.K4));
            canvas.drawCircle(r, s, pl.M(11.33f) * d, wtb.s0);
            gq8 gq8Var2 = this.T4;
            if (gq8Var2 == null) {
                gq8 gq8Var3 = new gq8(wtb.Ck, wtb.Dk, -1, -1, this.K4);
                this.T4 = gq8Var3;
                gq8Var = gq8Var3;
            } else {
                gq8Var = gq8Var2;
            }
            gq8Var.d((int) (r - pl.M(10.0f)), 0.0f, (int) (s - pl.M(10.0f)), (int) (pl.M(10.0f) + r), 0.0f, (int) (pl.M(10.0f) + s));
            canvas.drawCircle(r, s, pl.M(10.0f) * d, this.T4.f);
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
            oyb oybVar = this.o0;
            if (oybVar != null) {
                int i6 = oybVar.f;
                int i7 = this.m0;
                if (i6 != i7) {
                }
                if (this.p0 == null) {
                    this.p0 = new Paint(1);
                    Paint paint = new Paint(1);
                    this.q0 = paint;
                    paint.setColor(838860800);
                }
                int x2 = (int) (this.Z1.x() - pl.M(9.0f));
                boolean z8 = qf6.a0;
                fh3 fh3Var = this.v0;
                int M14 = (int) (!z8 ? fh3Var.F.left + pl.M(9.0f) : fh3Var.F.right - pl.M(9.0f));
                this.o0.setBounds(0, 0, pl.M(22.0f), pl.M(22.0f));
                this.o0.b(this.m0);
                imageReceiver = this.Z1;
                drawable = imageReceiver.b0;
                if (drawable != null || (bitmapShader2 = imageReceiver.c0) == null) {
                    drawable2 = imageReceiver.n0;
                    if (drawable2 != null || (bitmapShader = imageReceiver.d0) == null) {
                        this.p0.setShader(null);
                        if (this.Z1.n() == null && !this.Z1.n().isRecycled()) {
                            this.p0.setColor(pl.J0(this.Z1.n()));
                        } else if (this.Z1.t() instanceof jjc) {
                            Paint paint2 = this.p0;
                            pc0 pc0Var = this.b2;
                            boolean z9 = pc0Var.g;
                            int i8 = pc0Var.e;
                            if (z9) {
                                utb i9 = wtb.I.i(false);
                                i8 = wtb.B(wtb.I, i9 != null ? i9.c : 0, i8);
                            }
                            paint2.setColor(i8);
                        } else {
                            this.p0.setColor(((jjc) this.Z1.t()).a.a());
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
                        canvas.drawCircle(f10, f11, pl.O(11.0f), this.p0);
                        canvas.drawCircle(f10, f11, pl.O(11.0f), this.q0);
                        canvas.save();
                        canvas.translate(f10 - pl.O(11.0f), f11 - pl.O(11.0f));
                        this.o0.draw(canvas);
                        canvas.restore();
                        canvas.restore();
                    } else {
                        imageReceiver.j(null, drawable2, es7.d4, bitmapShader, 0, 0, 0, null);
                    }
                } else {
                    imageReceiver.j(null, drawable, es7.d4, bitmapShader2, 0, 0, 0, null);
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
                canvas.drawCircle(f102, f112, pl.O(11.0f), this.p0);
                canvas.drawCircle(f102, f112, pl.O(11.0f), this.q0);
                canvas.save();
                canvas.translate(f102 - pl.O(11.0f), f112 - pl.O(11.0f));
                this.o0.draw(canvas);
                canvas.restore();
                canvas.restore();
            }
            int i10 = this.m0;
            oyb oybVar2 = new oyb(a.b, null);
            oybVar2.m = true;
            oybVar2.b(i10);
            this.o0 = oybVar2;
            if (this.p0 == null) {
            }
            int x22 = (int) (this.Z1.x() - pl.M(9.0f));
            boolean z82 = qf6.a0;
            fh3 fh3Var2 = this.v0;
            int M142 = (int) (!z82 ? fh3Var2.F.left + pl.M(9.0f) : fh3Var2.F.right - pl.M(9.0f));
            this.o0.setBounds(0, 0, pl.M(22.0f), pl.M(22.0f));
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
            if (this.Z1.t() instanceof jjc) {
            }
            canvas.save();
            float f922 = (1.0f - this.j0) * this.n0;
            zaVar = this.r2;
            if (zaVar != null) {
            }
            float f1022 = M142;
            float f1122 = x22;
            canvas.scale(f922, f922, f1022, f1122);
            canvas.drawCircle(f1022, f1122, pl.O(11.0f), this.p0);
            canvas.drawCircle(f1022, f1122, pl.O(11.0f), this.q0);
            canvas.save();
            canvas.translate(f1022 - pl.O(11.0f), f1122 - pl.O(11.0f));
            this.o0.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
        TLRPC.User user = this.g2;
        if (user == null || ah7.K2(user) || this.g2.bot) {
            TLRPC.Chat chat2 = this.h2;
            if (chat2 != null) {
                boolean z10 = chat2.call_active && chat2.call_not_empty;
                this.w2 = z10;
                if ((z10 || this.r1 != 0.0f) && this.j0 < 1.0f) {
                    za zaVar3 = this.r2;
                    float progress2 = (zaVar3 == null || !zaVar3.a.q) ? 1.0f : 1.0f - zaVar3.getProgress();
                    int M15 = (int) (this.v0.F.bottom - pl.M((this.s2 || mka.k1) ? 6.0f : 8.0f));
                    boolean z11 = qf6.a0;
                    f = 0.10666667f;
                    fh3 fh3Var3 = this.v0;
                    if (z11) {
                        float f12 = fh3Var3.F.left;
                        if (!this.s2 && !mka.k1) {
                            f8 = 6.0f;
                        }
                        M = f12 + pl.M(f8);
                    } else {
                        float f13 = fh3Var3.F.right;
                        if (!this.s2 && !mka.k1) {
                            f8 = 6.0f;
                        }
                        M = f13 - pl.M(f8);
                    }
                    int i11 = (int) M;
                    if (this.j0 != 0.0f) {
                        canvas.save();
                        float f14 = 1.0f - this.j0;
                        canvas.scale(f14, f14, i11, M15);
                    }
                    Paint paint3 = wtb.s0;
                    int i12 = wtb.d6;
                    paint3.setColor(wtb.v0(i12, this.K4));
                    float f15 = i11;
                    float f16 = M15;
                    canvas.drawCircle(f15, f16, pl.M(11.0f) * this.r1 * progress2, wtb.s0);
                    wtb.s0.setColor(wtb.v0(wtb.T8, this.K4));
                    canvas.drawCircle(f15, f16, pl.M(9.0f) * this.r1 * progress2, wtb.s0);
                    wtb.s0.setColor(wtb.v0(i12, this.K4));
                    if (!hc6.e(360928)) {
                        this.s1 = 0.65f;
                    }
                    int i13 = this.t1;
                    if (i13 != 0) {
                        i = 360928;
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 == 3) {
                                    M2 = pl.M(3.0f) - (pl.M(2.0f) * this.s1);
                                    M3 = pl.M(1.0f);
                                    M4 = pl.M(2.0f);
                                    f2 = this.s1;
                                } else if (i13 == 4) {
                                    M2 = (pl.M(4.0f) * this.s1) + pl.M(1.0f);
                                    M10 = pl.M(3.0f);
                                    M11 = pl.M(2.0f);
                                    f5 = this.s1;
                                } else if (i13 == 5) {
                                    M5 = pl.M(5.0f) - (pl.M(4.0f) * this.s1);
                                    M8 = pl.M(1.0f);
                                    M9 = pl.M(4.0f);
                                    f4 = this.s1;
                                } else if (i13 == 6) {
                                    M5 = pl.M(1.0f) + (pl.M(4.0f) * this.s1);
                                    M6 = pl.M(5.0f);
                                    M7 = pl.M(4.0f);
                                    f3 = this.s1;
                                } else {
                                    M2 = pl.M(5.0f) - (pl.M(4.0f) * this.s1);
                                    M3 = pl.M(1.0f);
                                    M4 = pl.M(2.0f);
                                    f2 = this.s1;
                                }
                                f6 = M3 + (M4 * f2);
                                if (this.r1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.save();
                                    float f17 = this.r1 * progress2;
                                    canvas.scale(f17, f17, f15, f16);
                                }
                                z2 = true;
                                this.s4.set(i11 - pl.M(1.0f), f16 - M2, pl.M(1.0f) + i11, M2 + f16);
                                canvas.drawRoundRect(this.s4, pl.M(1.0f), pl.M(1.0f), wtb.s0);
                                float f18 = f16 - f6;
                                float f19 = f16 + f6;
                                this.s4.set(i11 - pl.M(5.0f), f18, i11 - pl.M(3.0f), f19);
                                canvas.drawRoundRect(this.s4, pl.M(1.0f), pl.M(1.0f), wtb.s0);
                                this.s4.set(pl.M(3.0f) + i11, f18, pl.M(5.0f) + i11, f19);
                                canvas.drawRoundRect(this.s4, pl.M(1.0f), pl.M(1.0f), wtb.s0);
                                if (this.r1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.restore();
                                }
                                if (hc6.e(i)) {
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
                            M5 = pl.M(1.0f) + (pl.M(2.0f) * this.s1);
                            M6 = pl.M(5.0f);
                            M7 = pl.M(4.0f);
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
                            this.s4.set(i11 - pl.M(1.0f), f16 - M2, pl.M(1.0f) + i11, M2 + f16);
                            canvas.drawRoundRect(this.s4, pl.M(1.0f), pl.M(1.0f), wtb.s0);
                            float f182 = f16 - f6;
                            float f192 = f16 + f6;
                            this.s4.set(i11 - pl.M(5.0f), f182, i11 - pl.M(3.0f), f192);
                            canvas.drawRoundRect(this.s4, pl.M(1.0f), pl.M(1.0f), wtb.s0);
                            this.s4.set(pl.M(3.0f) + i11, f182, pl.M(5.0f) + i11, f192);
                            canvas.drawRoundRect(this.s4, pl.M(1.0f), pl.M(1.0f), wtb.s0);
                            if (this.r1 >= 1.0f) {
                            }
                            canvas.restore();
                            if (hc6.e(i)) {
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
                        M5 = pl.M(5.0f) - (pl.M(4.0f) * this.s1);
                        M8 = pl.M(1.0f);
                        M9 = pl.M(4.0f);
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
                        this.s4.set(i11 - pl.M(1.0f), f16 - M2, pl.M(1.0f) + i11, M2 + f16);
                        canvas.drawRoundRect(this.s4, pl.M(1.0f), pl.M(1.0f), wtb.s0);
                        float f1822 = f16 - f6;
                        float f1922 = f16 + f6;
                        this.s4.set(i11 - pl.M(5.0f), f1822, i11 - pl.M(3.0f), f1922);
                        canvas.drawRoundRect(this.s4, pl.M(1.0f), pl.M(1.0f), wtb.s0);
                        this.s4.set(pl.M(3.0f) + i11, f1822, pl.M(5.0f) + i11, f1922);
                        canvas.drawRoundRect(this.s4, pl.M(1.0f), pl.M(1.0f), wtb.s0);
                        if (this.r1 >= 1.0f) {
                        }
                        canvas.restore();
                        if (hc6.e(i)) {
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
                    M2 = (pl.M(4.0f) * this.s1) + pl.M(1.0f);
                    M10 = pl.M(3.0f);
                    M11 = pl.M(2.0f);
                    f5 = this.s1;
                    f6 = M10 - (M11 * f5);
                    if (this.r1 >= 1.0f) {
                    }
                    canvas.save();
                    float f17222 = this.r1 * progress2;
                    canvas.scale(f17222, f17222, f15, f16);
                    z2 = true;
                    this.s4.set(i11 - pl.M(1.0f), f16 - M2, pl.M(1.0f) + i11, M2 + f16);
                    canvas.drawRoundRect(this.s4, pl.M(1.0f), pl.M(1.0f), wtb.s0);
                    float f18222 = f16 - f6;
                    float f19222 = f16 + f6;
                    this.s4.set(i11 - pl.M(5.0f), f18222, i11 - pl.M(3.0f), f19222);
                    canvas.drawRoundRect(this.s4, pl.M(1.0f), pl.M(1.0f), wtb.s0);
                    this.s4.set(pl.M(3.0f) + i11, f18222, pl.M(5.0f) + i11, f19222);
                    canvas.drawRoundRect(this.s4, pl.M(1.0f), pl.M(1.0f), wtb.s0);
                    if (this.r1 >= 1.0f) {
                    }
                    canvas.restore();
                    if (hc6.e(i)) {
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
                int M16 = (int) (this.v0.F.bottom - pl.M((this.s2 || mka.k1) ? 6.0f : 8.0f));
                boolean z12 = qf6.a0;
                fh3 fh3Var4 = this.v0;
                if (z12) {
                    float f25 = fh3Var4.F.left;
                    if (!this.s2 && !mka.k1) {
                        f8 = 6.0f;
                    }
                    M12 = f25 + pl.M(f8);
                } else {
                    float f26 = fh3Var4.F.right;
                    if (!this.s2 && !mka.k1) {
                        f8 = 6.0f;
                    }
                    M12 = f26 - pl.M(f8);
                }
                int i15 = (int) M12;
                wtb.s0.setColor(wtb.v0(wtb.d6, this.K4));
                float f27 = i15;
                float f28 = M16;
                canvas.drawCircle(f27, f28, pl.M(7.0f) * this.q1, wtb.s0);
                wtb.s0.setColor(wtb.v0(wtb.T8, this.K4));
                canvas.drawCircle(f27, f28, pl.M(5.0f) * this.q1, wtb.s0);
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

    public final void L(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        if (f != 0.0f || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                hg0.s(this.W2, this.X2, wtb.W0);
                if (f != 1.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, wtb.W0.getBounds().centerX(), wtb.V0.getBounds().centerY());
                    wtb.W0.setAlpha((int) (f * 255.0f));
                }
                wtb.W0.draw(canvas);
                if (f != 1.0f) {
                    canvas.restore();
                    wtb.W0.setAlpha(es7.d4);
                }
                invalidate();
                return;
            }
            if (z3) {
                if (!z2) {
                    hg0.s(this.V2, this.X2, wtb.S0);
                    if (f != 1.0f) {
                        canvas.save();
                        canvas.scale(f2, f2, wtb.S0.getBounds().centerX(), wtb.V0.getBounds().centerY());
                        wtb.S0.setAlpha((int) (f * 255.0f));
                    }
                    wtb.S0.draw(canvas);
                    if (f != 1.0f) {
                        canvas.restore();
                        wtb.S0.setAlpha(es7.d4);
                        return;
                    }
                    return;
                }
                hg0.s(this.Y2, this.X2, wtb.V0);
                if (z4) {
                    canvas.save();
                    canvas.scale(f2, f2, wtb.V0.getBounds().centerX(), wtb.V0.getBounds().centerY());
                    wtb.V0.setAlpha((int) (255.0f * f));
                } else if (f != 0.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, wtb.V0.getBounds().centerX(), wtb.V0.getBounds().centerY());
                    int i = (int) (255.0f * f);
                    wtb.V0.setAlpha(i);
                    wtb.U0.setAlpha(i);
                }
                wtb.V0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    canvas.save();
                    canvas.translate((1.0f - f) * pl.M(4.0f), 0.0f);
                }
                hg0.s(this.U2, this.X2, wtb.U0);
                wtb.U0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    wtb.V0.setAlpha(es7.d4);
                } else if (f != 0.0f) {
                    canvas.restore();
                    wtb.V0.setAlpha(es7.d4);
                    wtb.U0.setAlpha(es7.d4);
                }
            }
        }
    }

    public final void M(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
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
        int i4 = es7.d4;
        if (z2) {
            if (this.U == null) {
                Paint paint2 = new Paint();
                this.U = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                this.U.setStrokeWidth(pl.M(2.0f));
                this.U.setStrokeJoin(Paint.Join.ROUND);
                this.U.setStrokeCap(Paint.Cap.ROUND);
            }
            f2 = 1.0f;
            this.U.setColor(mo2.f(Color.alpha(r14) / 255.0f, wtb.w0(null, wtb.d6, false), mo2.o(wtb.w0(null, wtb.s9, false), es7.d4)));
        } else {
            f2 = 1.0f;
        }
        if (this.Q && this.O.read_inbox_max_id == 0) {
            paint = this.T;
            if (paint == null) {
                paint = new Paint();
                this.T = paint;
            }
            int v0 = wtb.v0(z ? wtb.Vk : wtb.Uk, this.K4);
            paint.setColor(v0);
            wtb.L0.setColor(v0);
            i4 = z ? 30 : 40;
            z3 = true;
        } else {
            paint = (z || this.K0 != 0) ? wtb.x0 : wtb.v0;
            z3 = false;
        }
        StaticLayout staticLayout = this.Z3;
        RectF rectF3 = this.s4;
        if (staticLayout == null || this.T0 == 0) {
            if (this.T0 != 0) {
                staticLayout = this.Y3;
            }
            paint.setAlpha((int) ((f2 - this.y3) * i4));
            wtb.L0.setAlpha((int) ((f2 - this.y3) * 255.0f));
            float f4 = i;
            rectF3.set(i2, f4, pl.M(12.666f) + this.P3 + i2, pl.M(20.666f) + i);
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
                    d1e.a(path, this.v4, pl.M(10.33f));
                }
                canvas.drawPath(this.u4, paint);
                if (z2) {
                    canvas.drawPath(this.u4, this.U);
                }
            } else {
                canvas.drawRoundRect(rectF3, pl.M(11.5f), pl.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, pl.M(11.5f), pl.M(11.5f), this.U);
                }
            }
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(pl.M(6.333f) + i2, pl.O(3.0f) + f4);
                staticLayout.draw(canvas);
                canvas.restore();
            }
            canvas.restoreToCount(save);
        } else {
            paint.setAlpha((int) ((f2 - this.y3) * i4));
            wtb.L0.setAlpha((int) ((f2 - this.y3) * 255.0f));
            float f5 = f3 * 2.0f;
            float f6 = f5 > f2 ? f2 : f5;
            float f7 = f2 - f6;
            float f8 = (i3 * f7) + (i2 * f6);
            float f9 = i;
            rectF3.set(f8, f9, (this.Q3 * f7) + (this.P3 * f6) + f8 + pl.M(12.666f), pl.M(20.666f) + i);
            float interpolation = ((f3 <= 0.5f ? k63.g.getInterpolation(f5) : k63.i.getInterpolation(f2 - ((f3 - 0.5f) * 2.0f))) * 0.1f) + f2;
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
                    d1e.a(path2, this.v4, pl.M(10.33f));
                }
                canvas.drawPath(this.u4, paint);
                if (z2) {
                    canvas.drawPath(this.u4, this.U);
                }
            } else {
                canvas.drawRoundRect(rectF3, pl.M(11.5f), pl.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, pl.M(11.5f), pl.M(11.5f), this.U);
                }
            }
            if (this.a4 != null) {
                canvas.save();
                canvas.translate(pl.O(6.333f) + f8, pl.O(3.0f) + f9);
                this.a4.draw(canvas);
                canvas.restore();
            }
            int alpha = wtb.L0.getAlpha();
            float f11 = alpha;
            wtb.L0.setAlpha((int) (f11 * f6));
            if (this.b4 != null) {
                canvas.save();
                canvas.translate(pl.O(6.333f) + f8, pl.O(3.0f) + ((this.S3 ? pl.M(17.0f) : -pl.M(17.0f)) * f7) + f9);
                this.b4.draw(canvas);
                canvas.restore();
            } else if (this.Y3 != null) {
                canvas.save();
                canvas.translate(pl.O(6.333f) + f8, pl.O(3.0f) + ((this.S3 ? pl.M(17.0f) : -pl.M(17.0f)) * f7) + f9);
                this.Y3.draw(canvas);
                canvas.restore();
            }
            if (this.Z3 != null) {
                wtb.L0.setAlpha((int) (f11 * f7));
                canvas.save();
                canvas.translate(pl.O(6.333f) + f8, pl.O(3.0f) + ((this.S3 ? -pl.M(17.0f) : pl.M(17.0f)) * f6) + f9);
                this.Z3.draw(canvas);
                canvas.restore();
            }
            wtb.L0.setAlpha(alpha);
            canvas.restore();
        }
        if (z3) {
            wtb.L0.setColor(wtb.w0(null, wtb.W8, false));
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
    public final CharSequence P() {
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.User X1;
        String M02;
        int i = this.G0;
        ah7 s1 = ah7.s1(i);
        ArrayList W0 = s1.W0(this.K0);
        this.N0 = W0.size();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = W0.size();
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i2);
            if (!s1.y2(dialog.id)) {
                boolean B = vh3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = vh3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        M0 = s1.M0(Long.valueOf(-j2));
                        user = null;
                        if (M0 == null) {
                            M02 = M0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M02 = mhc.z(user) ? qf6.M0(2131749074, null) : pl.V(jx2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M02.length() + length;
                        spannableStringBuilder.append((CharSequence) M02);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new zdc(pl.o(), wtb.v0(wtb.Y8, this.K4)), length, length2, 33);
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
        if (ah7.s1(i).g0.C(true) > 0) {
            int max = Math.max(1, ah7.s1(i).g0.C(true));
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append(", ");
            }
            spannableStringBuilder.append(qf6.G(max, "Stories", new Object[0]));
        }
        return tx3.m(spannableStringBuilder, wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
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
    public final CharSequence Q() {
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.User X1;
        String M02;
        ah7 s1 = ah7.s1(this.G0);
        ArrayList arrayList = (ArrayList) s1.x.f(-this.I0);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!s1.y2(dialog.id)) {
                boolean B = vh3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = vh3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        M0 = s1.M0(Long.valueOf(-j2));
                        user = null;
                        if (M0 == null) {
                            M02 = M0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M02 = mhc.z(user) ? qf6.M0(2131749074, null) : pl.V(jx2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M02.length() + length;
                        spannableStringBuilder.append((CharSequence) M02);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new zdc(pl.o(), wtb.v0(wtb.Y8, this.K4)), length, length2, 33);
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
        return tx3.m(spannableStringBuilder, wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
    }

    public final CharSequence S() {
        mh3 mh3Var = this.O4;
        if (mh3Var == null) {
            mh3Var = new mh3(this);
            this.O4 = mh3Var;
        }
        mh3Var.a(this.G0, this.g1, this.h2);
        this.O4.getClass();
        mh3 mh3Var2 = this.O4;
        this.N4 = mh3Var2.c;
        this.g0 = mh3Var2.d;
        return mh3Var2.g;
    }

    public final ColorFilter T(int i, int i2) {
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
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, nh3] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.text.Spannable, android.text.SpannableString, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence] */
    public final SpannableStringBuilder U(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence L2;
        TLRPC.Message message;
        CharSequence charSequence2;
        String G;
        CharSequence charSequence3;
        SpannableStringBuilder valueOf;
        u87 captionMessage = getCaptionMessage();
        u87 u87Var = this.g1;
        CharSequence charSequence4 = u87Var != null ? u87Var.v : null;
        this.f0 = true;
        if (!TextUtils.isEmpty(str)) {
            return R(i, str, charSequence);
        }
        u87 u87Var2 = this.g1;
        TLRPC.Message message2 = u87Var2.k;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence5 = u87Var2.w;
            if (charSequence5 == null || ((message2.action instanceof TLRPC.TL_messageActionTopicCreate) && this.Q)) {
                charSequence5 = u87Var2.v;
            }
            if (u87.E4(u87Var2)) {
                valueOf = R(i, charSequence5, charSequence);
                if (this.g1.i2[0] instanceof ir4) {
                    int i2 = this.G0;
                    TLRPC.TL_forumTopic f = ah7.s1(i2).j4.f(-u87.B0(this.g1.k), u87.c2(i2, this.g1.k, true, false));
                    if (f != null) {
                        ((ir4) this.g1.i2[0]).b(f.icon_color);
                    }
                }
            } else {
                this.f0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence5);
            }
            if (z) {
                x(valueOf);
            }
            return valueOf;
        }
        if (captionMessage != null && (charSequence3 = captionMessage.z) != null) {
            String charSequence6 = charSequence3.toString();
            String str2 = !this.W ? "" : u87.L4(captionMessage.k) ? "📹 " : u87.R4(captionMessage.k) ? "🎤 " : captionMessage.J3() ? "🎧 " : u87.S3(captionMessage.k) ? "🖼 " : "📎 ";
            if (captionMessage.s2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.c2;
                int measuredWidth = getMeasuredWidth() - pl.M(this.J + 47);
                if (this.a0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.b0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.b0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.b2) {
                    charSequence7 = pl.R(charSequence7, (String) captionMessage.a2.get(0), measuredWidth, this.b0);
                }
                return new SpannableStringBuilder(str2).append(charSequence7);
            }
            int length = charSequence6.length();
            CharSequence charSequence8 = charSequence6;
            if (length > 150) {
                charSequence8 = charSequence6.subSequence(0, es7.f2);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.V5();
            iw6.h(captionMessage.k.entities, charSequence8, spannableString, es7.m4);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.b0;
                iw6.a(textPaint != null ? textPaint.getFontMetricsInt() : null, spannableString, arrayList);
            }
            CharSequence append = new SpannableStringBuilder(str2).append(pl.L2(spannableString));
            if (z) {
                append = x(append);
            }
            return R(i, append, charSequence);
        }
        TL_iv.RichMessage richMessage = message2.rich_message;
        stb stbVar = this.K4;
        if (richMessage != null) {
            boolean P2 = richMessage.blocks.size() == 1 ? u87.P2(this.g1.k.rich_message.blocks.get(0)) : false;
            SpannableStringBuilder R = R(i, this.g1.v, charSequence);
            if (P2 && !Z()) {
                try {
                    R.setSpan(new br4(wtb.p9, stbVar), this.a0 ? charSequence.length() + 2 : 0, R.length(), 33);
                    return R;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
            return R;
        }
        if (message2.media == null || u87Var2.G3()) {
            u87 u87Var3 = this.g1;
            String str3 = u87Var3.k.message;
            if (str3 == null) {
                return new SpannableStringBuilder();
            }
            if (u87Var3.s2()) {
                CharSequence charSequence9 = this.g1.c2;
                L2 = str3;
                if (charSequence9 != null) {
                    L2 = charSequence9;
                }
                int measuredWidth2 = getMeasuredWidth() - pl.M(this.J + 33);
                if (this.a0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth2 = (int) (measuredWidth2 - this.b0.measureText(charSequence.toString()));
                    }
                    measuredWidth2 = (int) (measuredWidth2 - this.b0.measureText(": "));
                }
                if (measuredWidth2 > 0) {
                    L2 = pl.R(L2, (String) this.g1.a2.get(0), measuredWidth2, this.b0);
                }
            } else {
                int length2 = str3.length();
                CharSequence charSequence10 = str3;
                if (length2 > 150) {
                    charSequence10 = str3.subSequence(0, es7.f2);
                }
                L2 = pl.L2(charSequence10);
            }
            ?? spannableString2 = new SpannableString(L2);
            u87 u87Var4 = this.g1;
            if (u87Var4 != null) {
                u87Var4.V5();
            }
            u87 u87Var5 = this.g1;
            Pattern pattern = iw6.U1;
            iw6.h(u87Var5.k.entities, u87Var5.v, spannableString2, es7.m4);
            u87 u87Var6 = this.g1;
            if (u87Var6 != null && (message = u87Var6.k) != null) {
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                TextPaint textPaint2 = this.b0;
                iw6.a(textPaint2 != null ? textPaint2.getFontMetricsInt() : null, spannableString2, arrayList2);
            }
            if (z) {
                spannableString2 = x(spannableString2);
            }
            return R(i, spannableString2, charSequence);
        }
        this.b0 = wtb.G0[this.F0 ? 1 : 0];
        int i3 = wtb.o9;
        u87 u87Var7 = this.g1;
        TLRPC.MessageMedia messageMedia = u87Var7.k.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
            if (tL_textWithEntities == null || tL_textWithEntities.entities == null) {
                charSequence2 = uh3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities.text, true);
            } else {
                SpannableString spannableString3 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                iw6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString3, -1);
                iw6.a(wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString3, tL_messageMediaPoll.poll.question.entities);
                charSequence2 = uh3.a(R.drawable.dialog_media_poll_20, spannableString3, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
            if (tL_textWithEntities3 == null || tL_textWithEntities3.entities == null) {
                charSequence2 = uh3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities3.text, true);
            } else {
                SpannableString spannableString4 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                iw6.h(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString4, -1);
                iw6.a(wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString4, tL_messageMediaToDo.todo.title.entities);
                charSequence2 = uh3.a(R.drawable.dialog_media_checklist_20, spannableString4, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            charSequence2 = uh3.a(R.drawable.dialog_media_game_20, messageMedia.game.title, true);
        } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            charSequence2 = messageMedia.title;
        } else if (u87Var7.D == 14) {
            charSequence2 = a10.j("🎧 \u2068", u87Var7.x1(true), " - ", this.g1.z1(true), "\u2069");
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
            charSequence2 = f5b.T0(qf6.a0(null, null, 2131753934, this.T1 ? size > 1 ? qf6.G(size, "Media", new Object[0]) : qf6.M0(2131753918, null) : size > 1 ? qf6.G(size, "Photos", new Object[0]) : qf6.M0(2131753933, null)));
            i3 = wtb.p9;
        } else if (this.S1 > 1) {
            boolean z2 = this.T1;
            ArrayList arrayList3 = this.h1;
            if (z2) {
                G = qf6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]);
            } else {
                G = qf6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
            }
            charSequence2 = G;
            i3 = wtb.p9;
        } else {
            charSequence2 = charSequence4.toString();
            i3 = wtb.p9;
        }
        if (charSequence2 instanceof String) {
            charSequence2 = ((String) charSequence2).replace('\n', ' ');
        }
        if (z) {
            charSequence2 = x(charSequence2);
        }
        SpannableStringBuilder R2 = R(i, charSequence2, charSequence);
        if (!Z()) {
            try {
                R2.setSpan(new br4(i3, stbVar), this.a0 ? charSequence.length() + 2 : 0, R2.length(), 33);
                return R2;
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
        return R2;
    }

    public final boolean V() {
        d5d d5dVar = this.u0;
        return (d5dVar == null || ((ArrayList) d5dVar.d).isEmpty()) ? false : true;
    }

    public final boolean W() {
        if (oe2.Y(this.h2)) {
            return !this.f1;
        }
        if (this.Q) {
            return this.b1;
        }
        TLRPC.Chat chat = this.h2;
        return (chat != null && chat.forum && this.O == null) ? !this.e1 : this.a1;
    }

    public final boolean X() {
        return this.K0 > 0;
    }

    public final boolean Y() {
        return this.K0 != 0;
    }

    public boolean Z() {
        TLRPC.Chat chat;
        if (X() || this.Q0 || (chat = this.h2) == null) {
            return false;
        }
        if (!chat.forum) {
            if (!oe2.p0(chat)) {
                return false;
            }
            if (!oe2.A(this.G0, this.h2, 24)) {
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
        if (userStatus != null && userStatus.expires <= 0 && ah7.s1(i).c0.containsKey(Long.valueOf(this.g2.id))) {
            return true;
        }
        TLRPC.UserStatus userStatus2 = this.g2.status;
        return userStatus2 != null && userStatus2.expires > ConnectionsManager.getInstance(i).getCurrentTime();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Y8));
        hashSet.add(Integer.valueOf(wtb.i9));
        hashSet.add(Integer.valueOf(wtb.g9));
        hashSet.add(Integer.valueOf(wtb.o9));
        hashSet.add(Integer.valueOf(wtb.X8));
        hashSet.add(Integer.valueOf(wtb.j9));
        hashSet.add(Integer.valueOf(wtb.p9));
        hashSet.add(Integer.valueOf(wtb.k9));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.k7));
        hashSet.add(Integer.valueOf(wtb.d9));
        hashSet.add(Integer.valueOf(wtb.c9));
        hashSet.add(Integer.valueOf(wtb.Y5));
        hashSet.add(Integer.valueOf(wtb.s9));
        hashSet.add(Integer.valueOf(wtb.Z8));
        hashSet.add(Integer.valueOf(wtb.n9));
        hashSet.add(Integer.valueOf(wtb.m9));
        hashSet.add(Integer.valueOf(wtb.l9));
        hashSet.add(Integer.valueOf(wtb.h9));
        hashSet.add(Integer.valueOf(wtb.z9));
        hashSet.add(Integer.valueOf(wtb.Fi));
        hashSet.add(Integer.valueOf(wtb.Ji));
        hashSet.add(Integer.valueOf(wtb.V8));
        hashSet.add(Integer.valueOf(wtb.U8));
        hashSet.add(Integer.valueOf(wtb.Ck));
        hashSet.add(Integer.valueOf(wtb.Dk));
        hashSet.add(Integer.valueOf(wtb.T8));
        hashSet.add(Integer.valueOf(wtb.Vk));
        hashSet.add(Integer.valueOf(wtb.Uk));
        hashSet.add(Integer.valueOf(wtb.W8));
    }

    public final boolean b0(float f) {
        return !qf6.a0 ? f >= 0.0f && f < ((float) pl.M(60.0f)) : f >= ((float) (getMeasuredWidth() - pl.M(60.0f))) && f < ((float) getMeasuredWidth());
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
        boolean z = mka.l1;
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
        cm cmVar = this.o4;
        if (cmVar != null && this.x3) {
            cmVar.a();
        }
        cm cmVar2 = this.p4;
        if (cmVar2 == null || !this.x3) {
            return;
        }
        cmVar2.a();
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
            zaVar.b(-1, wtb.d6, wtb.k7);
            this.r2.setDrawUnchecked(false);
            this.r2.setDrawBackgroundAsArc(3);
            addView(this.r2);
        }
        this.r2.a(z, z2);
        F();
    }

    public final void f0(long j, u87 u87Var, int i, boolean z, boolean z2) {
        if (this.I0 != j) {
            this.y4 = -1;
        }
        this.I0 = j;
        this.C4 = System.currentTimeMillis();
        this.g1 = u87Var;
        this.v2 = z;
        this.O0 = false;
        this.S0 = i;
        if (u87Var != null) {
            int i2 = u87Var.k.edit_date;
        }
        this.T0 = 0;
        this.U0 = false;
        this.m1 = u87Var != null ? u87Var.f1() : 0;
        this.V0 = 0;
        this.W0 = 0;
        this.X0 = 0;
        this.Y0 = u87Var != null && u87Var.F4();
        u87 u87Var2 = this.g1;
        if (u87Var2 != null) {
            this.Z0 = u87Var2.k.send_state;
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
            q39 q39Var = this.f2;
            if (q39Var != null) {
                q39Var.H = this;
                q39Var.h();
            }
        } else {
            this.K0 = 0;
        }
        this.k1 = i;
        boolean z = i == 3;
        Runnable runnable = this.a5;
        if (z != (runnable != null)) {
            if (z) {
                this.a5 = es7.f(this.G0).h(this, es7.j3, new l9d(this, (byte) 1));
            } else if (runnable != null) {
                runnable.run();
                this.a5 = null;
            }
        }
        if (this.u0 == null) {
            this.u0 = new d5d(this);
        }
        this.l1 = i2;
        this.m1 = 0;
        if (k0(0, false)) {
            requestLayout();
        }
        C();
        A();
        z();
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

    public u87 getMessage() {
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
        u87 u87Var;
        TLRPC.Message message2;
        TLRPC.User X1;
        u87 u87Var2;
        TLRPC.Message message3;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Message message4;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        TLRPC.MessageFwdHeader messageFwdHeader4;
        u87 u87Var3 = this.g1;
        if (u87Var3 != null) {
            long a1 = u87Var3.a1();
            int i = this.G0;
            long e = ygc.h(i).e();
            if (!this.s0 && this.I0 == e) {
                long Q1 = this.g1.Q1();
                if (Q1 != e) {
                    if (Q1 != 2666000) {
                        TLRPC.Message message5 = this.g1.k;
                        if (message5 != null && (messageFwdHeader4 = message5.fwd_from) != null) {
                            long n = vh3.n(messageFwdHeader4.saved_from_id);
                            if (n == 0) {
                                n = vh3.n(this.g1.k.fwd_from.from_id);
                            }
                            if (n > 0) {
                            }
                        }
                        a1 = Q1;
                    }
                }
            }
            if (this.s0 && (message4 = this.g1.k) != null && (messageFwdHeader3 = message4.fwd_from) != null) {
                a1 = vh3.n(messageFwdHeader3.saved_from_id);
                if (a1 == 0) {
                    a1 = vh3.n(this.g1.k.fwd_from.from_id);
                }
            }
            if (vh3.D(a1)) {
                user = ah7.s1(i).X1(Long.valueOf(a1));
                M0 = null;
            } else {
                M0 = ah7.s1(i).M0(Long.valueOf(-a1));
                user = null;
            }
            long j = this.I0;
            if (j != e) {
                if (j == 489000 && (u87Var2 = this.g1) != null && (message3 = u87Var2.k) != null && (messageFwdHeader2 = message3.fwd_from) != null) {
                    String str3 = messageFwdHeader2.from_name;
                    if (str3 != null) {
                        return pl.V(str3);
                    }
                    long n2 = vh3.n(messageFwdHeader2.from_id);
                    if (vh3.D(n2)) {
                        return mhc.r(ah7.s1(i).X1(Long.valueOf(n2)));
                    }
                    TLRPC.Chat M02 = ah7.s1(i).M0(Long.valueOf(-n2));
                    return M02 == null ? "" : M02.title;
                }
                if (this.g1.P3() && user != null) {
                    return qf6.M0(2131750456, null);
                }
                if (!this.s0 && (u87Var = this.g1) != null && (message2 = u87Var.k) != null && (message2.from_id instanceof TLRPC.TL_peerUser) && (X1 = ah7.s1(i).X1(Long.valueOf(this.g1.k.from_id.user_id))) != null) {
                    return pl.V(mhc.k(X1, true).replace("\n", ""));
                }
                u87 u87Var4 = this.g1;
                return (u87Var4 == null || (message = u87Var4.k) == null || (messageFwdHeader = message.fwd_from) == null || (str2 = messageFwdHeader.from_name) == null) ? user != null ? (this.s2 || mka.k1) ? mhc.z(user) ? qf6.M0(2131749074, null) : pl.V(jx2.m(0, user.first_name, user.last_name).replace("\n", "")) : pl.V(mhc.k(user, true).replace("\n", "")) : (M0 == null || (str = M0.title) == null) ? "DELETED" : pl.V(str.replace("\n", "")) : pl.V(str2);
            }
            if (user != null) {
                return pl.V(mhc.k(user, true).replace("\n", ""));
            }
            if (M0 != null) {
                return pl.V(M0.title.replace("\n", ""));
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

    public final void h0(TLRPC.TL_forumTopic tL_forumTopic, long j, u87 u87Var, boolean z, boolean z2) {
        q39 q39Var;
        this.O = tL_forumTopic;
        this.Q = tL_forumTopic != null;
        if (this.I0 != j) {
            this.y4 = -1;
        }
        Drawable drawable = u87Var.i2[0];
        if (drawable instanceof ir4) {
            ((ir4) drawable).b(tL_forumTopic.icon_color);
        }
        this.I0 = j;
        this.C4 = System.currentTimeMillis();
        this.g1 = u87Var;
        this.O0 = false;
        this.h0 = z;
        this.S0 = u87Var.k.date;
        this.U0 = false;
        this.m1 = u87Var.f1();
        this.Y0 = u87Var.F4();
        u87 u87Var2 = this.g1;
        if (u87Var2 != null) {
            this.Z0 = u87Var2.k.send_state;
        }
        if (!z2) {
            this.y4 = -1;
        }
        if (tL_forumTopic != null) {
            this.h1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.O;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (q39Var = this.f2) != null) {
            q39Var.H = this;
            q39Var.h();
        }
        k0(0, z2);
    }

    public final void i0(int i, u87 u87Var) {
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = u87Var.p0;
        TLObject tLObject = u87Var.n0;
        if (u87Var.y4()) {
            TL_stories.StoryItem storyItem = u87Var.k.media.storyItem;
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
        TLRPC.PhotoSize S = qe4.S(arrayList);
        if (S == null) {
            S = qe4.x(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize x = qe4.x(arrayList, pl.Z0(false), false, null, true);
        TLRPC.PhotoSize photoSize = S != x ? x : null;
        if (photoSize == null || !ns3.q(this.G0).d(u87Var)) {
            photoSize = S;
        }
        if (S != null) {
            this.T1 = this.T1 || u87.L4(u87Var.k) || u87Var.h4();
            int i2 = this.S1;
            if (i2 < 3) {
                this.S1 = i2 + 1;
                this.X1[i] = (u87.L4(u87Var.k) || u87Var.h4()) && !u87Var.u2();
                this.Y1[i] = u87Var.u2();
                int i3 = (u87Var.D != 1 || photoSize == null) ? 0 : photoSize.size;
                String str = u87Var.u2() ? "5_5_b" : "20_20";
                ImageReceiver[] imageReceiverArr = this.W1;
                imageReceiverArr[i].Z(er5.f(photoSize, tLObject), str, er5.f(S, tLObject), str, null, i3, null, u87Var, 0);
                imageReceiverArr[i].q0(pl.M(u87Var.h4() ? 18.0f : 2.0f));
                this.W = false;
            }
        }
    }

    @Override // hg0, android.view.View
    public final void invalidate() {
        if (hib.x1) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable == this.z1 || drawable == wtb.u1) {
            invalidate(drawable.getBounds());
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void j0() {
        q39 q39Var = this.f2;
        if (q39Var != null) {
            if (this.Q) {
                q39Var.K = pl.M(24.0f);
                this.f2.L = pl.M(24.0f);
                this.f2.M = 0.0f;
            } else {
                fh3 fh3Var = this.v0;
                RectF rectF = fh3Var.F;
                RectF rectF2 = fh3Var.F;
                q39Var.K = rectF.centerY();
                this.f2.L = rectF2.centerX();
                this.f2.M = rectF2.width() / 2.0f;
                if (!ah7.s1(this.G0).O1().h.isEmpty()) {
                    this.f2.M -= pl.O(3.5f);
                }
                q39 q39Var2 = this.f2;
                this.Z1.q();
                q39Var2.getClass();
            }
            q39 q39Var3 = this.f2;
            if (q39Var3.E || q39Var3.I == null) {
                return;
            }
            AnimatorSet animatorSet = q39Var3.B;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                q39Var3.B.cancel();
            }
            q39Var3.E = true;
            q39Var3.F = true;
            q39Var3.D = 0.0f;
            q39Var3.I.getTranslationY();
            Typeface typeface = pl.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new o39(q39Var3, (byte) 3));
            ofFloat.setInterpolator(k63.h);
            ofFloat.setDuration(250L);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new o39(q39Var3, (byte) 4));
            k63 k63Var = k63.j;
            ofFloat2.setInterpolator(k63Var);
            ofFloat2.setDuration(150L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new o39(q39Var3, (byte) 5));
            ofFloat3.setInterpolator(k63Var);
            ofFloat3.setDuration(135L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            q39Var3.B = animatorSet2;
            animatorSet2.addListener(new kb8(q39Var3, (byte) 26));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3);
            animatorSet3.setStartDelay(180L);
            q39Var3.B.playTogether(ofFloat, animatorSet3);
            q39Var3.B.start();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:252:0x0526, code lost:
    
        if (oe2.A(r6, r5, 24) != false) goto L276;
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
        pc0 pc0Var;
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
        u87 u87Var;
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
        u87 u87Var2;
        ArrayList o3;
        u87 u87Var3;
        boolean z10;
        u87 u87Var4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        HashMap hashMap;
        u87 u87Var5;
        boolean z11;
        long j2;
        boolean z12;
        int i16;
        gg7 gg7Var;
        int i17;
        gg7 gg7Var2;
        oh3 oh3Var;
        gg7 gg7Var3;
        String str2;
        u87 u87Var6;
        int i18;
        u87 u87Var7;
        ImageReceiver imageReceiver3;
        boolean Z = Z();
        boolean z13 = false;
        this.m0 = 0;
        ih3 ih3Var = this.H0;
        ImageReceiver imageReceiver4 = this.Z1;
        pc0 pc0Var2 = this.b2;
        int i19 = this.G0;
        if (ih3Var != null) {
            this.S0 = ih3Var.h;
            byte b = ih3Var.d;
            this.Y0 = b != 0;
            this.T0 = b;
            this.B3 = ih3Var.e;
            this.a1 = ih3Var.f;
            this.e1 = false;
            this.f1 = false;
            pc0Var2.j(ih3Var.c, ih3Var.a, null, null);
            if (this.G) {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.e0(null, "50_50", this.H, null, 0L);
            } else {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.e0(null, "50_50", pc0Var2, null, 0L);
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
            imageReceiver3.q0(pl.M(26.0f));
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
            int[] iArr = q4c.w;
            if (z16) {
                boolean z17 = true;
                pc0Var = pc0Var2;
                i3 = 2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) ah7.s1(i19).T.f(this.I0);
                if (dialog != null) {
                    this.I4 = dialog.read_outbox_max_id;
                    this.m0 = dialog.ttl_period;
                    if (i == 0) {
                        this.i1 = ah7.s1(i19).x0.f(dialog.id) != null;
                        ArrayList arrayList = (ArrayList) ah7.s1(i19).U.f(dialog.id);
                        this.h1 = arrayList;
                        u87 u87Var8 = (arrayList == null || arrayList.size() <= 0) ? null : (u87) this.h1.get(0);
                        this.g1 = u87Var8;
                        this.Y0 = u87Var8 != null && u87Var8.F4();
                        TLRPC.Chat M02 = ah7.s1(i19).M0(Long.valueOf(-dialog.id));
                        if (M02 == null || !(M02.forum || (M02.monoforum && oe2.A(i19, M02, 24)))) {
                            i2 = i19;
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                this.T0 = pj7.a0(i2).M;
                                this.V0 = 0;
                                this.W0 = 0;
                                this.X0 = 0;
                            } else {
                                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                                    imageReceiver5 = imageReceiver5;
                                    he6 Q0 = ah7.s1(i2).Q0(-dialog.id);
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
                                if (oe2.p0(M02)) {
                                    this.V0 = 0;
                                }
                                this.U0 = dialog.unread_mark;
                                u87Var6 = this.g1;
                                if (u87Var6 != null) {
                                    int i22 = u87Var6.k.edit_date;
                                }
                                this.S0 = dialog.last_message_date;
                                i18 = this.k1;
                                if (i18 != 7 || i18 == 8) {
                                    gg7 gg7Var4 = ah7.s1(i2).N[this.k1 != 8 ? (char) 1 : (char) 0];
                                    this.B3 = gg7Var4 == null && gg7Var4.j.indexOfKey(dialog.id) >= 0;
                                } else {
                                    this.B3 = this.K0 == 0 && dialog.pinned;
                                }
                                u87Var7 = this.g1;
                                if (u87Var7 != null) {
                                    this.Z0 = u87Var7.k.send_state;
                                }
                            }
                        } else {
                            i2 = i19;
                            ah7.s1(i19).j4.h(M02.id);
                            this.T0 = iArr[0];
                            this.V0 = iArr[1];
                            this.W0 = iArr[2];
                            this.e1 = iArr[3] != 0;
                            this.X0 = iArr[4];
                        }
                        imageReceiver5 = imageReceiver5;
                        if (oe2.p0(M02)) {
                        }
                        this.U0 = dialog.unread_mark;
                        u87Var6 = this.g1;
                        if (u87Var6 != null) {
                        }
                        this.S0 = dialog.last_message_date;
                        i18 = this.k1;
                        if (i18 != 7) {
                        }
                        gg7 gg7Var42 = ah7.s1(i2).N[this.k1 != 8 ? (char) 1 : (char) 0];
                        this.B3 = gg7Var42 == null && gg7Var42.j.indexOfKey(dialog.id) >= 0;
                        u87Var7 = this.g1;
                        if (u87Var7 != null) {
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
                    int i23 = bs9.S;
                    z2 = z17;
                }
            } else {
                z2 = 1;
                i2 = i19;
                pc0Var = pc0Var2;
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
            d5d d5dVar = this.u0;
            if (d5dVar != null) {
                boolean isEmpty = ((ArrayList) d5dVar.d).isEmpty();
                d5d d5dVar2 = this.u0;
                int i24 = this.k1;
                i4 = i21;
                long j3 = this.I0;
                nh3 nh3Var = (nh3) d5dVar2.b;
                ArrayList arrayList2 = (ArrayList) d5dVar2.c;
                ArrayList arrayList3 = (ArrayList) d5dVar2.d;
                z4 = false;
                k5 a = k5.a(i2);
                ah7 s1 = ah7.s1(i2);
                imageReceiver = imageReceiver5;
                gg7[] gg7VarArr = s1.N;
                if (s1.o4 && ygc.h(a.a).p()) {
                    ArrayList arrayList4 = s1.I0;
                    if (i24 == 7) {
                        gg7Var = gg7VarArr[0];
                        i16 = 8;
                    } else {
                        i16 = 8;
                        gg7Var = i24 == 8 ? gg7VarArr[z2] : null;
                    }
                    arrayList2.clear();
                    z3 = Z;
                    if (i24 == 0 || i24 == 7 || i24 == i16) {
                        int i25 = 0;
                        while (i25 < arrayList4.size()) {
                            gg7 gg7Var5 = (gg7) arrayList4.get(i25);
                            if (gg7Var5 != null) {
                                gg7Var2 = gg7Var;
                                i17 = i25;
                                if (gg7Var5 != gg7Var2 && gg7Var5.m >= 0 && gg7Var5.a(a, j3)) {
                                    arrayList2.add(gg7Var5);
                                }
                            } else {
                                i17 = i25;
                                gg7Var2 = gg7Var;
                            }
                            i25 = i17 + 1;
                            gg7Var = gg7Var2;
                        }
                    }
                    int i26 = 0;
                    z12 = false;
                    while (i26 < arrayList3.size()) {
                        oh3 oh3Var2 = (oh3) arrayList3.get(i26);
                        int i27 = 0;
                        while (true) {
                            if (i27 >= arrayList2.size()) {
                                gg7Var3 = null;
                                break;
                            }
                            if (((gg7) arrayList2.get(i27)).a == oh3Var2.a) {
                                gg7Var3 = (gg7) arrayList2.get(i27);
                                break;
                            }
                            i27++;
                        }
                        if (gg7Var3 == null) {
                            arrayList3.remove(i26);
                            i26--;
                        } else {
                            if (gg7Var3.m != oh3Var2.b || ((str2 = gg7Var3.b) != null && oh3Var2.c != null && str2.length() != oh3Var2.c.i().length())) {
                                arrayList3.set(i26, oh3.b(nh3Var, gg7Var3));
                            }
                            i26++;
                        }
                        z12 = z2;
                        i26++;
                    }
                    for (int i28 = 0; i28 < arrayList2.size(); i28++) {
                        gg7 gg7Var6 = (gg7) arrayList2.get(i28);
                        int i29 = 0;
                        while (true) {
                            if (i29 >= arrayList3.size()) {
                                oh3Var = null;
                                break;
                            }
                            if (((oh3) arrayList3.get(i29)).a == gg7Var6.a) {
                                oh3Var = (oh3) arrayList3.get(i29);
                                break;
                            }
                            i29++;
                        }
                        if (oh3Var == null) {
                            arrayList3.add(i28, oh3.b(nh3Var, gg7Var6));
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
                        if (user2 != null && !ah7.K2(user2) && !this.g2.bot && (i & 4) != 0) {
                            this.g2 = ah7.s1(i2).X1(Long.valueOf(this.g2.id));
                            if (this.C0 != a0()) {
                                z6 = z2;
                            }
                        }
                        int i30 = ah7.u5;
                        if ((524288 & i) != 0) {
                            TLRPC.User user3 = this.g2;
                            cm cmVar = this.o4;
                            if (user3 != null) {
                                TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(this.g2.id));
                                this.g2 = X1;
                                if (X1 == null || vh3.f(X1.emoji_status) == 0) {
                                    this.E2 = true;
                                    cmVar.g(hq8.d().e, z);
                                    cmVar.m(z4, z);
                                } else {
                                    this.E2 = z2;
                                    cmVar.j(vh3.f(this.g2.emoji_status), z);
                                    cmVar.m(vh3.A(this.g2.emoji_status), z);
                                }
                                j2 = vh3.c(this.g2);
                                z11 = true;
                            } else {
                                z11 = z6;
                                j2 = 0;
                            }
                            if (this.h2 != null) {
                                TLRPC.Chat M03 = ah7.s1(i2).M0(Long.valueOf(this.h2.id));
                                this.h2 = M03;
                                if (M03 == null || vh3.f(M03.emoji_status) == 0) {
                                    this.E2 = true;
                                    cmVar.g(hq8.d().e, z);
                                    cmVar.m(false, z);
                                } else {
                                    this.E2 = true;
                                    cmVar.j(vh3.f(this.h2.emoji_status), z);
                                    cmVar.m(vh3.A(this.h2.emoji_status), z);
                                }
                                j2 = vh3.c(this.h2);
                                z11 = true;
                            }
                            z10 = this.l4;
                            cm cmVar2 = this.p4;
                            if (j2 != 0) {
                                z10 = !z10;
                                cmVar2.j(j2, z);
                            } else {
                                cmVar2.g(null, z);
                            }
                            z6 = z11;
                        } else {
                            z10 = false;
                        }
                        if ((this.O0 || this.Q) && (i & 64) != 0) {
                            CharSequence C1 = ah7.s1(i2).C1(this.I0, getTopicId(), true);
                            CharSequence charSequence = this.j2;
                            if (charSequence == null ? C1 != null : !(C1 != null && charSequence.equals(C1))) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (32768 & i) != 0 && (u87Var5 = this.g1) != null && u87Var5.v != this.j1) {
                            z10 = true;
                        }
                        if (!z10 && (i & TLObject.FLAG_13) != 0 && this.h2 != null) {
                            TLRPC.Chat M04 = ah7.s1(i2).M0(Long.valueOf(this.h2.id));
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
                            mh3 mh3Var = this.O4;
                            if (mh3Var != null && (hashMap = mh3Var.f) != null && !hashMap.isEmpty()) {
                                for (Map.Entry entry : mh3Var.f.entrySet()) {
                                    ((ed0) entry.getValue()).c(((Long) entry.getKey()).longValue());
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
                                u87 u87Var9 = this.g1;
                                if (u87Var9 != null && this.Y0 != u87Var9.F4()) {
                                    this.Y0 = this.g1.F4();
                                    z10 = true;
                                }
                                if (this.O0) {
                                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ah7.s1(i5).T.f(this.I0);
                                    TLRPC.Chat M05 = dialog2 == null ? null : ah7.s1(i5).M0(Long.valueOf(-dialog2.id));
                                    if (M05 == null || !(M05.forum || (M05.monoforum && oe2.A(i5, M05, 24)))) {
                                        if (dialog2 instanceof TLRPC.TL_dialogFolder) {
                                            i12 = pj7.a0(i5).M;
                                            z8 = z5;
                                        } else if (dialog2 instanceof TLRPC.TL_dialogCommunity) {
                                            he6 Q02 = ah7.s1(i5).Q0(-dialog2.id);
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
                                        ah7.s1(i5).j4.h(M05.id);
                                        i12 = iArr[0];
                                        i15 = iArr[1];
                                        i14 = iArr[2];
                                        this.e1 = iArr[3] != 0;
                                        i13 = iArr[4];
                                        z8 = z5;
                                    }
                                    if (oe2.p0(M05)) {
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
                                    if (!z10 && (i & TLObject.FLAG_12) != 0 && (u87Var4 = this.g1) != null) {
                                        i10 = this.Z0;
                                        i11 = u87Var4.k.send_state;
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
                                i11 = u87Var4.k.send_state;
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
                        ah7 s12 = ah7.s1(i5);
                        ArrayList arrayList5 = (ArrayList) s12.x.f(this.L0);
                        if (arrayList5 != null) {
                            int size = arrayList5.size();
                            for (int i38 = 0; i38 < size; i38++) {
                                ArrayList arrayList6 = (ArrayList) s12.U.f(((TLRPC.Dialog) arrayList5.get(i38)).id);
                                if (arrayList6 != null && !arrayList6.isEmpty()) {
                                    u87Var3 = (u87) arrayList6.get(0);
                                    break;
                                }
                            }
                        }
                        u87Var3 = null;
                        this.g1 = u87Var3;
                    }
                    i6 = this.K0;
                    if (i6 == 0) {
                        this.a1 = false;
                        this.c1 = false;
                        sl3 sl3Var = this.E4;
                        if (sl3Var == null || (o3 = sl3Var.o3(i5, this.k1, i6, false)) == null || o3.isEmpty()) {
                            u87Var2 = null;
                        } else {
                            int size2 = o3.size();
                            u87Var2 = null;
                            for (int i39 = 0; i39 < size2; i39++) {
                                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(i39);
                                bm6 bm6Var = ah7.s1(i5).U;
                                if (bm6Var != null) {
                                    ArrayList arrayList7 = (ArrayList) bm6Var.f(dialog3.id);
                                    u87 u87Var10 = (arrayList7 == null || arrayList7.isEmpty()) ? null : (u87) arrayList7.get(0);
                                    if (u87Var10 != null && (u87Var2 == null || u87Var10.k.date > u87Var2.k.date)) {
                                        u87Var2 = u87Var10;
                                    }
                                    if (dialog3.pinnedNum == 0 && u87Var2 != null) {
                                        break;
                                    }
                                }
                            }
                        }
                        this.g1 = u87Var2;
                        j = u87Var2 != null ? u87.B0(u87Var2.k) : 0L;
                    } else {
                        this.c1 = false;
                        if (this.O != null) {
                            boolean p2 = ah7.s1(i5).p2(this.I0, 0L, null);
                            boolean p22 = ah7.s1(i5).p2(this.I0, this.O.id, null);
                            this.b1 = p22;
                            if (p2 == p22) {
                                this.a1 = false;
                                this.c1 = false;
                            } else {
                                this.a1 = p22;
                                this.c1 = !p22;
                            }
                        } else {
                            this.a1 = this.O0 && ah7.s1(i5).p2(this.I0, (long) getTopicId(), null);
                        }
                        j = this.I0;
                    }
                    if (j != 0) {
                        if (vh3.B(j)) {
                            TLRPC.EncryptedChat a1 = ah7.s1(i5).a1(Integer.valueOf((int) (j & 4294967295L)));
                            this.i2 = a1;
                            if (a1 != null) {
                                this.g2 = ah7.s1(i5).X1(Long.valueOf(this.i2.user_id));
                            }
                        } else if (vh3.D(j)) {
                            this.g2 = ah7.s1(i5).X1(Long.valueOf(j));
                        } else {
                            TLRPC.Chat M06 = ah7.s1(i5).M0(Long.valueOf(-j));
                            this.h2 = M06;
                            if (!this.O0 && M06 != null && M06.migrated_to != null && (M0 = ah7.s1(i5).M0(Long.valueOf(this.h2.migrated_to.channel_id))) != null) {
                                this.h2 = M0;
                            }
                        }
                        if (this.v2 && this.g2 != null && this.g1.P3()) {
                            this.g2 = ah7.s1(i5).X1(Long.valueOf(ygc.h(i5).n));
                        }
                    }
                    this.F = this.P0 && oe2.Y(this.h2) && this.O0;
                    if (this.K0 == 0) {
                        wtb.u1.setCallback(this);
                        pc0 pc0Var3 = pc0Var;
                        i7 = 2;
                        pc0Var3.f(2);
                        imageReceiver2 = imageReceiver;
                        imageReceiver2.d0(null, null, pc0Var3, null, this.g2, 0);
                    } else {
                        pc0 pc0Var4 = pc0Var;
                        imageReceiver2 = imageReceiver;
                        i7 = 2;
                        if (!this.P || (u87Var = this.g1) == null) {
                            TLRPC.User user4 = this.g2;
                            if (user4 != null) {
                                pc0Var4.q(user4);
                                if (mhc.B(this.g2)) {
                                    pc0Var4.f(12);
                                    imageReceiver2.d0(null, null, pc0Var4, null, this.g2, 0);
                                } else if (mhc.u(this.g2)) {
                                    pc0Var4.f(21);
                                    imageReceiver2.d0(null, null, pc0Var4, null, this.g2, 0);
                                } else if (mhc.D(this.g2) && this.s0 && !this.r0) {
                                    pc0Var4.f(22);
                                    imageReceiver2.d0(null, null, pc0Var4, null, this.g2, 0);
                                } else if (!mhc.D(this.g2) || this.v2 || this.r0) {
                                    imageReceiver2.V(this.g2, pc0Var4, null, true, 1, false);
                                } else {
                                    pc0Var4.f(1);
                                    imageReceiver2.d0(null, null, pc0Var4, null, this.g2, 0);
                                }
                            } else {
                                TLRPC.Chat chat3 = this.h2;
                                if (chat3 != null) {
                                    if (chat3.monoforum) {
                                        lr4.p(i5, chat3, pc0Var4, imageReceiver2);
                                        pc0Var4.p = 1.0f;
                                    } else {
                                        pc0Var4.p(chat3);
                                        imageReceiver2.U(chat3, pc0Var4, null);
                                    }
                                }
                            }
                        } else {
                            pc0Var4.o(u87Var.c1());
                            imageReceiver2.U(this.g1.c1(), pc0Var4, null);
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
                        ofFloat.addUpdateListener(new dh3(this, (byte) 0));
                        this.U3.addListener(new gh3(this, (byte) 0));
                        if ((i8 != 0 || this.U0) && (this.U0 || !z15)) {
                            this.U3.setDuration(220L);
                            this.U3.setInterpolator(new OvershootInterpolator());
                        } else {
                            int i40 = this.T0;
                            ValueAnimator valueAnimator2 = this.U3;
                            if (i40 == 0) {
                                valueAnimator2.setDuration(150L);
                                this.U3.setInterpolator(k63.f);
                            } else {
                                valueAnimator2.setDuration(430L);
                                this.U3.setInterpolator(k63.f);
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
                                        spannableStringBuilder.setSpan(new d03((byte) 1), i41, i42, 0);
                                        str = format2;
                                        spannableStringBuilder2.setSpan(new d03((byte) 1), i41, i42, 0);
                                    } else {
                                        str = format2;
                                        spannableStringBuilder3.setSpan(new d03((byte) 1), i41, i41 + 1, 0);
                                    }
                                    i41++;
                                    format2 = str;
                                }
                                i9 = i8;
                                int max = Math.max(pl.M(8.0f), (int) Math.ceil(wtb.L0.measureText(format)));
                                TextPaint textPaint = wtb.L0;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                this.Z3 = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                                this.a4 = new StaticLayout(spannableStringBuilder3, wtb.L0, max, alignment, 1.0f, 0.0f, false);
                                this.b4 = new StaticLayout(spannableStringBuilder2, wtb.L0, max, alignment, 1.0f, 0.0f, false);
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
                        ofFloat2.addUpdateListener(new dh3(this, (byte) 1));
                        this.V3.addListener(new gh3(this, (byte) 1));
                        ValueAnimator valueAnimator4 = this.V3;
                        if (z19) {
                            valueAnimator4.setDuration(220L);
                            this.V3.setInterpolator(new OvershootInterpolator());
                        } else {
                            valueAnimator4.setDuration(150L);
                            this.V3.setInterpolator(k63.f);
                        }
                        this.V3.start();
                    }
                    z9 = Y() && (chat = this.h2) != null && chat.monoforum;
                    this.E = z9;
                    if (!z9) {
                        M = 1;
                    } else if (this.F) {
                        M = pl.M(12.0f);
                    } else {
                        TLRPC.Chat chat4 = this.h2;
                        M = ((chat4 == null || !chat4.forum || this.K0 != 0 || this.P) && (this.s0 || (user = this.g2) == null || !user.self || !ah7.s1(i5).S3)) ? pl.M(28.0f) : pl.M(16.0f);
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
            this.F = this.P0 && oe2.Y(this.h2) && this.O0;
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
                ofFloat3.addUpdateListener(new dh3(this, (byte) 0));
                this.U3.addListener(new gh3(this, (byte) 0));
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
            ocb.r(ah7.s1(i5).O1(), getDialogId());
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
                y();
            } else {
                this.B0 = true;
            }
        }
        m0(z);
        return z7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        if (ns3.q(r33.G0).c(1, r4.size) == false) goto L44;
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
        TLRPC.PhotoSize S;
        TLRPC.PhotoSize photoSize2;
        TLRPC.PhotoSize x;
        boolean z2;
        int i2;
        TLRPC.PhotoSize photoSize3;
        u87 u87Var = this.g1;
        if (u87Var != null) {
            String E1 = ah7.s1(u87Var.K1).E1(this.g1.k.restriction_reason);
            u87 u87Var2 = this.g1;
            TLRPC.PhotoSize photoSize4 = null;
            int i3 = 3;
            boolean z3 = false;
            if (u87Var2 != null && (message = u87Var2.k) != null) {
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
                                    imageReceiverArr[i5].Z(er5.f(photoSize5, this.g1.k), "2_2_b", null, null, null, 0L, null, this.g1, 0);
                                    imageReceiverArr[i5].q0(pl.M(2.0f));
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
                                boolean K4 = u87.K4(messageMedia2.document);
                                ?? r82 = messageMedia2.document;
                                z = K4;
                                r14 = r82.thumbs;
                                photoSize = r82;
                                S = qe4.S(r14);
                                if (S == null) {
                                    S = qe4.x(r14, 40, z3, photoSize4, z3);
                                }
                                photoSize2 = S;
                                x = qe4.x(r14, pl.Z0(z3), z3, photoSize4, true);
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
                                        imageReceiverArr[i2].Z(er5.f(x, photoSize), "20_20", er5.f(photoSize2, photoSize), "20_20", null, (long) ((z || x == null) ? z2 : x.size), null, this.g1, 0);
                                        imageReceiverArr[i2].q0(pl.M(2.0f));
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
                            S = qe4.S(r14);
                            if (S == null) {
                            }
                            photoSize2 = S;
                            x = qe4.x(r14, pl.Z0(z3), z3, photoSize4, true);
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
                Collections.sort(this.h1, Comparator$-CC.comparingInt(new vm((byte) 3)));
                for (int i8 = 0; i8 < Math.min(3, this.h1.size()); i8++) {
                    u87 u87Var3 = (u87) this.h1.get(i8);
                    if (u87Var3 != null && !u87Var3.n5() && (u87.S3(u87Var3.k) || u87Var3.M3() || u87.L4(u87Var3.k) || u87Var3.h4() || u87Var3.y4())) {
                        String str = u87Var3.Z4() ? u87Var3.k.media.webpage.type : null;
                        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                            i0(i8, u87Var3);
                        }
                    }
                }
                return;
            }
            u87 u87Var4 = this.g1;
            if (u87Var4 == null || this.K0 != 0) {
                return;
            }
            this.S1 = 0;
            this.T1 = false;
            if (u87Var4.n5()) {
                return;
            }
            if (u87.S3(this.g1.k) || this.g1.M3() || u87.L4(this.g1.k) || this.g1.h4() || this.g1.y4()) {
                String str2 = this.g1.Z4() ? this.g1.k.media.webpage.type : null;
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
        TL_account.RequirementToContact P2 = (this.a5 == null || this.g2 == null) ? null : ah7.s1(this.G0).P2(this.g2.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.o2 == z2 && this.q2 == vh3.j(P2)) {
            return;
        }
        this.o2 = z2;
        this.q2 = vh3.j(P2);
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
                        lh3[] lh3VarArr = (lh3[]) ((Spanned) text).getSpans(0, text.length(), lh3.class);
                        boolean[] zArr = this.V1;
                        if (lh3VarArr == null || lh3VarArr.length <= 0) {
                            for (int i2 = 0; i2 < 3; i2++) {
                                zArr[i2] = false;
                            }
                            return;
                        }
                        int spanStart = ((Spanned) text).getSpanStart(lh3VarArr[0]);
                        if (spanStart < 0) {
                            spanStart = 0;
                        }
                        int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                        if (ceil != 0 && !this.y0 && !this.z0) {
                            ceil += pl.M(3.0f);
                        }
                        for (int i3 = 0; i3 < this.S1; i3++) {
                            this.W1[i3].L0 = i + ceil + pl.M((this.M4 + 2) * i3);
                            zArr[i3] = true;
                        }
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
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
        this.n3 = pm.update(0, this, this.n3, this.f3);
        this.o3 = pm.update(0, this, this.o3, this.t3);
        this.p3 = pm.update(0, this, this.p3, this.i3);
        this.q3 = pm.update(0, this, this.q3, this.A2);
        cm cmVar = this.o4;
        if (cmVar != null) {
            cmVar.a();
        }
        cm cmVar2 = this.p4;
        if (cmVar2 != null) {
            cmVar2.a();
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
        l79 l79Var = this.z1;
        if (l79Var != null) {
            l79Var.stop();
            this.z1.P(true, 0.0f);
            this.z1.setCallback(null);
            this.z1 = null;
            this.A1 = false;
        }
        am3 am3Var = this.t4;
        if (am3Var != null) {
            am3Var.d.remove(Long.valueOf(this.I0));
        }
        cm cmVar = this.o4;
        if (cmVar != null) {
            cmVar.b();
        }
        cm cmVar2 = this.p4;
        if (cmVar2 != null) {
            cmVar2.b();
        }
        pm.release(this, this.n3);
        pm.release(this, this.o3);
        pm.release(this, this.p3);
        pm.release(this, this.q3);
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
        l79 l79Var;
        String str;
        l79 l79Var2;
        int i2;
        int i3;
        float f2;
        int i4;
        stb stbVar;
        boolean z2;
        tb tbVar;
        hh3 hh3Var;
        String str2;
        float f3;
        int i5;
        String str3;
        float f4;
        hh3 hh3Var2;
        float f5;
        hh3 hh3Var3;
        String str4;
        int ceil;
        int i6;
        StaticLayout staticLayout;
        float f6;
        boolean z3;
        l79 l79Var3;
        float f7;
        float f8;
        stb stbVar2;
        float f9;
        nh3 nh3Var;
        int i7;
        stb stbVar3;
        hh3 hh3Var4;
        tb tbVar2;
        ?? r12;
        float f10;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        ImageReceiver imageReceiver;
        boolean z6;
        fh3 fh3Var;
        nh3 nh3Var2;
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
        rl0 rl0Var;
        TLRPC.TL_forumTopic tL_forumTopic2;
        q39 q39Var;
        kh3 kh3Var;
        float f13;
        float f14;
        int i11;
        int i12;
        float f15;
        int i13;
        boolean z10;
        kh3 kh3Var2;
        int i14;
        RectF rectF;
        stb stbVar4;
        kh3 kh3Var3;
        float f16;
        boolean z11;
        byte b;
        nh3 nh3Var3;
        boolean z12;
        float f17;
        d5d d5dVar;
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
        w7b t0;
        float z17;
        int i18;
        StaticLayout staticLayout4;
        ih3 ih3Var;
        sl3 sl3Var;
        kk3 kk3Var;
        TLRPC.TL_forumTopic tL_forumTopic3;
        q39 q39Var2;
        TLRPC.TL_forumTopic tL_forumTopic4;
        Canvas canvas3 = canvas;
        if ((this.I0 == 0 && this.H0 == null) || !this.A0) {
            return;
        }
        boolean z18 = this.h;
        tb tbVar3 = this.n4;
        if (z18 && ((this.K0 != 0 || (this.Q && (tL_forumTopic4 = this.O) != null && tL_forumTopic4.id == 1)) && (q39Var2 = this.f2) != null && q39Var2.C == 0.0f && this.x1 == 0.0f)) {
            canvas3.save();
            canvas3.translate(0.0f, (-this.F3) - this.n);
            canvas3.clipRect(0.0f, (1.0f - this.f2.J) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            this.f2.c(canvas3, false);
            canvas3.restore();
            tbVar3.setVisibility(4);
            return;
        }
        boolean z19 = z18 && (this.K0 != 0 || (this.Q && (tL_forumTopic3 = this.O) != null && tL_forumTopic3.id == 1)) && this.f2 != null && this.x1 == 0.0f && (sl3Var = this.E4) != null && sl3Var.y3() && ((kk3Var = sl3Var.H3) == null || !kk3Var.c());
        q39 q39Var3 = this.f2;
        float f20 = q39Var3 != null ? q39Var3.J : 1.0f;
        if (z19) {
            canvas3.save();
            canvas3.clipRect(0.0f, (1.0f - f20) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.u1 != 0.0f && Build.VERSION.SDK_INT != 24) {
            canvas3.save();
            canvas3.clipRect(0.0f, this.v1 * this.u1, getMeasuredWidth(), getMeasuredHeight() - ((int) (this.w1 * this.u1)));
        }
        float f21 = this.x1;
        hh3 hh3Var5 = this.e2;
        stb stbVar5 = this.K4;
        if (f21 == 0.0f && this.p1 == 0.0f) {
            l79 l79Var4 = this.z1;
            if (l79Var4 != null) {
                l79Var4.stop();
                this.z1.P(true, 0.0f);
                this.z1.setCallback(null);
                this.z1 = null;
                this.A1 = false;
            }
            f = 1.0f;
            stbVar = stbVar5;
            z2 = z18;
            tbVar = tbVar3;
            f6 = 2.0f;
            hh3Var3 = hh3Var5;
        } else {
            canvas3.save();
            canvas3.translate(0.0f, -this.F3);
            if (this.M1) {
                v0 = wtb.v0(this.N1, stbVar5);
                v02 = wtb.v0(this.O1, stbVar5);
                String str5 = this.P1;
                f = 1.0f;
                i = this.Q1;
                L0 = qf6.M0(i, str5);
                z = false;
                l79Var = this.R1;
                this.z1 = l79Var;
            } else {
                f = 1.0f;
                z = false;
                if (this.K0 != 0) {
                    if (this.n1) {
                        v0 = wtb.v0(wtb.d9, stbVar5);
                        v02 = wtb.v0(wtb.c9, stbVar5);
                        i = 2131743522;
                        L0 = qf6.L0(2131743522);
                        l79Var = wtb.y1;
                        this.z1 = l79Var;
                    } else {
                        v0 = wtb.v0(wtb.c9, stbVar5);
                        v02 = wtb.v0(wtb.d9, stbVar5);
                        i = 2131749062;
                        L0 = qf6.L0(2131749062);
                        l79Var = wtb.x1;
                        this.z1 = l79Var;
                    }
                } else if (this.Q2) {
                    v0 = wtb.v0(wtb.c9, stbVar5);
                    v02 = wtb.v0(wtb.d9, stbVar5);
                    i = 2131746313;
                    L0 = qf6.L0(2131746313);
                    l79Var = wtb.z1;
                    this.z1 = l79Var;
                } else if (this.l1 == 0) {
                    v0 = wtb.v0(wtb.c9, stbVar5);
                    v02 = wtb.v0(wtb.d9, stbVar5);
                    if (oe2.Y(this.h2)) {
                        String L02 = qf6.L0(2131743941);
                        v0 = wtb.v0(wtb.Y5, stbVar5);
                        l79 l79Var5 = wtb.K1;
                        this.z1 = l79Var5;
                        str = L02;
                        l79Var2 = l79Var5;
                        i2 = 2131743941;
                        i3 = v0;
                        if (this.x || (l79Var3 = this.s) == null) {
                            this.s = l79Var2;
                            this.w = i2;
                        } else {
                            this.z1 = l79Var3;
                            i2 = this.w;
                        }
                        if (!this.A1 && Math.abs(this.x1) > pl.M(43.0f)) {
                            this.A1 = true;
                            this.z1.P(true, 0.0f);
                            this.z1.setCallback(this);
                            this.z1.start();
                        }
                        float measuredWidth = getMeasuredWidth() + this.x1;
                        if (this.C1 >= f) {
                            wtb.u0.setColor(v0);
                            stbVar = stbVar5;
                            z2 = z18;
                            tbVar = tbVar3;
                            hh3Var = hh3Var5;
                            str2 = "Arrow";
                            f2 = 0.0f;
                            f3 = measuredWidth;
                            i4 = i2;
                            canvas3.drawRect(measuredWidth - pl.M(8.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight(), wtb.u0);
                            if (this.C1 == 0.0f) {
                                if (wtb.A1) {
                                    wtb.v1.M(wtb.F0(wtb.c9), str2);
                                    wtb.A1 = z;
                                }
                                if (wtb.B1) {
                                    l79 l79Var6 = wtb.z1;
                                    l79Var6.a0 = true;
                                    int i19 = wtb.c9;
                                    l79Var6.M(wtb.F0(i19), "Line 1");
                                    wtb.z1.M(wtb.F0(i19), "Line 2");
                                    wtb.z1.M(wtb.F0(i19), "Line 3");
                                    wtb.z1.j();
                                    wtb.B1 = z;
                                }
                            }
                        } else {
                            f2 = 0.0f;
                            i4 = i2;
                            stbVar = stbVar5;
                            z2 = z18;
                            tbVar = tbVar3;
                            hh3Var = hh3Var5;
                            str2 = "Arrow";
                            f3 = measuredWidth;
                        }
                        int measuredWidth2 = (getMeasuredWidth() - pl.M(43.0f)) - (this.z1.getIntrinsicWidth() / 2);
                        int D = op8.D(52.0f, getMeasuredHeight(), 2);
                        int intrinsicWidth = (this.z1.getIntrinsicWidth() / 2) + measuredWidth2;
                        int intrinsicHeight = (this.z1.getIntrinsicHeight() / 2) + D;
                        if (this.C1 <= f2) {
                            canvas3.save();
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            canvas3.clipRect(f3 - pl.M(8.0f), f2, getMeasuredWidth(), getMeasuredHeight());
                            wtb.u0.setColor(i3);
                            hh3Var2 = hh3Var;
                            canvas3.drawCircle(intrinsicWidth, intrinsicHeight, pl.G.getInterpolation(this.C1) * ((float) Math.sqrt(((intrinsicHeight - getMeasuredHeight()) * (intrinsicHeight - getMeasuredHeight())) + (intrinsicWidth * intrinsicWidth))), wtb.u0);
                            canvas3.restore();
                            if (wtb.A1) {
                                z3 = true;
                            } else {
                                wtb.v1.M(wtb.F0(wtb.d9), str2);
                                z3 = true;
                                wtb.A1 = true;
                            }
                            if (!wtb.B1) {
                                l79 l79Var7 = wtb.z1;
                                l79Var7.a0 = z3;
                                int i20 = wtb.d9;
                                l79Var7.M(wtb.F0(i20), "Line 1");
                                wtb.z1.M(wtb.F0(i20), "Line 2");
                                wtb.z1.M(wtb.F0(i20), "Line 3");
                                wtb.z1.j();
                                wtb.B1 = true;
                            }
                        } else {
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            hh3Var2 = hh3Var;
                        }
                        canvas3.save();
                        canvas3.translate(measuredWidth2, D);
                        f5 = this.D1;
                        if (f5 != 0.0f || f5 == f) {
                            hh3Var3 = hh3Var2;
                        } else {
                            hh3Var3 = hh3Var2;
                            float interpolation = hh3Var3.getInterpolation(f5) + f;
                            canvas3.scale(interpolation, interpolation, this.z1.getIntrinsicWidth() / 2, this.z1.getIntrinsicHeight() / 2);
                        }
                        boolean z20 = z;
                        hg0.s(z20 ? 1 : 0, z20 ? 1 : 0, this.z1);
                        this.z1.draw(canvas3);
                        canvas3.restore();
                        canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        str4 = str3;
                        ceil = (int) Math.ceil(wtb.L0.measureText(str4));
                        i6 = i5;
                        if (this.G4 == i6 || this.H4 != getMeasuredWidth()) {
                            this.G4 = i6;
                            this.H4 = getMeasuredWidth();
                            TextPaint textPaint = wtb.M0;
                            int min = Math.min(pl.M(80.0f), ceil);
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            staticLayout = new StaticLayout(str4, textPaint, min, alignment, 1.0f, 0.0f, false);
                            this.F4 = staticLayout;
                            if (staticLayout.getLineCount() > 1) {
                                this.F4 = new StaticLayout(str4, wtb.N0, Math.min(pl.M(82.0f), ceil), alignment, 1.0f, 0.0f, false);
                            }
                        }
                        if (this.F4 == null) {
                            canvas3.save();
                            f6 = 2.0f;
                            canvas3.translate((getMeasuredWidth() - pl.M(43.0f)) - (this.F4.getWidth() / 2.0f), pl.M(36.0f) + D + (this.F4.getLineCount() > 1 ? -pl.M(4.0f) : 0.0f));
                            this.F4.draw(canvas3);
                            canvas3.restore();
                        } else {
                            f6 = 2.0f;
                        }
                        canvas3.restore();
                    } else {
                        int i21 = this.G0;
                        if (mka.m(i21) == 3) {
                            if (this.a1) {
                                i = 2131743940;
                                L0 = qf6.L0(2131743940);
                                l79Var = wtb.I1;
                                this.z1 = l79Var;
                            } else {
                                i = 2131743958;
                                L0 = qf6.L0(2131743958);
                                l79Var = wtb.H1;
                                this.z1 = l79Var;
                            }
                        } else if (mka.m(i21) == 4) {
                            i = 2131743961;
                            L0 = qf6.L0(2131743961);
                            v0 = wtb.v0(wtb.Y5, stbVar5);
                            l79Var = wtb.J1;
                            this.z1 = l79Var;
                        } else if (mka.m(i21) == 1) {
                            if (this.T0 > 0 || this.U0) {
                                i = 2131743960;
                                L0 = qf6.L0(2131743960);
                                l79Var = wtb.L1;
                                this.z1 = l79Var;
                            } else {
                                i = 2131743959;
                                L0 = qf6.L0(2131743959);
                                l79Var = wtb.M1;
                                this.z1 = l79Var;
                            }
                        } else if (mka.m(i21) != 0) {
                            i = 2131754157;
                            L0 = qf6.L0(2131754157);
                            l79Var = wtb.v1;
                            this.z1 = l79Var;
                        } else if (getIsPinned()) {
                            i = 2131743939;
                            L0 = qf6.L0(2131743939);
                            l79Var = wtb.O1;
                            this.z1 = l79Var;
                        } else {
                            i = 2131743957;
                            L0 = qf6.L0(2131743957);
                            l79Var = wtb.N1;
                            this.z1 = l79Var;
                        }
                    }
                } else {
                    v0 = wtb.v0(wtb.d9, stbVar5);
                    v02 = wtb.v0(wtb.c9, stbVar5);
                    i = 2131743554;
                    L0 = qf6.L0(2131743554);
                    l79Var = wtb.w1;
                    this.z1 = l79Var;
                }
            }
            int i22 = i;
            i3 = v02;
            i2 = i22;
            l79 l79Var8 = l79Var;
            str = L0;
            l79Var2 = l79Var8;
            if (this.x) {
            }
            this.s = l79Var2;
            this.w = i2;
            if (!this.A1) {
                this.A1 = true;
                this.z1.P(true, 0.0f);
                this.z1.setCallback(this);
                this.z1.start();
            }
            float measuredWidth3 = getMeasuredWidth() + this.x1;
            if (this.C1 >= f) {
            }
            int measuredWidth22 = (getMeasuredWidth() - pl.M(43.0f)) - (this.z1.getIntrinsicWidth() / 2);
            int D2 = op8.D(52.0f, getMeasuredHeight(), 2);
            int intrinsicWidth2 = (this.z1.getIntrinsicWidth() / 2) + measuredWidth22;
            int intrinsicHeight2 = (this.z1.getIntrinsicHeight() / 2) + D2;
            if (this.C1 <= f2) {
            }
            canvas3.save();
            canvas3.translate(measuredWidth22, D2);
            f5 = this.D1;
            if (f5 != 0.0f) {
            }
            hh3Var3 = hh3Var2;
            boolean z202 = z;
            hg0.s(z202 ? 1 : 0, z202 ? 1 : 0, this.z1);
            this.z1.draw(canvas3);
            canvas3.restore();
            canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            str4 = str3;
            ceil = (int) Math.ceil(wtb.L0.measureText(str4));
            i6 = i5;
            if (this.G4 == i6) {
            }
            this.G4 = i6;
            this.H4 = getMeasuredWidth();
            TextPaint textPaint2 = wtb.M0;
            int min2 = Math.min(pl.M(80.0f), ceil);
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
        float M2 = pl.M(8.0f) * this.p1;
        boolean z21 = this.r4;
        RectF rectF2 = this.s4;
        if (z21) {
            f8 = 0.0f;
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), pl.W1(this.j0, getMeasuredHeight(), getCollapsedHeight()));
            rectF2.offset(0.0f, (-this.F3) + this.D0);
            canvas3.drawRoundRect(rectF2, M2, M2, wtb.t0);
        } else {
            f8 = 0.0f;
        }
        canvas3.save();
        canvas3.translate(f8, (-this.n) * this.j0);
        if (this.K0 == 0 || (mka.l1 && this.E1 == f8)) {
            stbVar2 = stbVar;
            if (getIsPinned() || this.A3) {
                wtb.u0.setColor(wtb.v0(wtb.s9, stbVar2));
                wtb.u0.setAlpha((int) ((1.0f - this.j0) * r3.getAlpha()));
            }
        } else {
            stbVar2 = stbVar;
            float f22 = f;
            wtb.u0.setColor(pl.S0(this.E1, f22, 0, wtb.v0(wtb.s9, stbVar2)));
            wtb.u0.setAlpha((int) ((f22 - this.j0) * r3.getAlpha()));
        }
        canvas3.restore();
        kh3 kh3Var4 = this.J4;
        kh3Var4.b();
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
                if (mka.o() >= 2) {
                    kh3Var = kh3Var4;
                    f14 = 1.0f;
                    f13 = f6;
                    i12 = -1;
                    i23 = canvas3.saveLayerAlpha(x07.z(1.0f, i24, pl.M(8.0f), pl.M(bs9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.j0) * 255.0f), 31);
                    i11 = 1;
                } else {
                    kh3Var = kh3Var4;
                    f13 = f6;
                    i12 = -1;
                    f14 = 1.0f;
                    int save = canvas3.save();
                    i11 = 1;
                    canvas3.clipRect(x07.z(1.0f, i24, pl.M(8.0f), pl.M(bs9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    i23 = save;
                }
                canvas3.translate((-(getMeasuredWidth() - pl.M(74.0f))) * 0.7f * this.j0, 0.0f);
                f7 += (-(getMeasuredWidth() - pl.M(74.0f))) * 0.7f * this.j0;
            } else {
                kh3Var = kh3Var4;
                f13 = f6;
                f14 = 1.0f;
                i11 = 1;
                i12 = -1;
            }
            float f24 = f7;
            if (this.x1 != 0.0f || this.p1 != 0.0f) {
                canvas3.save();
                wtb.u0.setColor(wtb.v0(wtb.d6, stbVar2));
                rectF2.set(getMeasuredWidth() - pl.M(64.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF2.offset(0.0f, -this.F3);
                canvas3.drawRoundRect(rectF2, M2, M2, wtb.u0);
                if (this.r4) {
                    canvas3.drawRoundRect(rectF2, M2, M2, wtb.t0);
                }
                if (this.K0 != 0 && (!mka.l1 || this.E1 != 0.0f)) {
                    wtb.u0.setColor(pl.S0(this.E1, f14, 0, wtb.v0(wtb.s9, stbVar2)));
                    wtb.u0.setAlpha((int) ((f14 - this.j0) * r0.getAlpha()));
                } else if (getIsPinned() || this.A3) {
                    wtb.u0.setColor(wtb.v0(wtb.s9, stbVar2));
                    wtb.u0.setAlpha((int) ((f14 - this.j0) * r0.getAlpha()));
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
                hg0.s(this.K2, this.L2, wtb.Z0);
                wtb.Z0.draw(canvas3);
            }
            boolean z22 = this.s2;
            int M3 = pl.M((z22 || mka.k1) ? 10.0f : 14.0f);
            if (((!z22 && !mka.k1) || Z()) && V()) {
                M3 -= pl.M(Z() ? 8.0f : 9.0f);
            }
            if (this.A2 != null) {
                if (!this.E2 || this.B2) {
                    f15 = 24.0f;
                    i13 = i23;
                } else {
                    if (this.D2 && this.F2 == null) {
                        Paint paint = new Paint();
                        this.F2 = paint;
                        paint.setShader(new LinearGradient(0.0f, 0.0f, pl.M(24.0f), 0.0f, new int[]{i12, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.F2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    } else if (this.G2 == null) {
                        Paint paint2 = new Paint();
                        this.G2 = paint2;
                        paint2.setShader(new LinearGradient(0.0f, 0.0f, pl.M(24.0f), 0.0f, new int[]{0, i12}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.G2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    f15 = 24.0f;
                    i13 = i23;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), es7.d4, 31);
                    int i25 = this.y2;
                    canvas3.clipRect(i25, 0, this.z2 + i25, getMeasuredHeight());
                }
                if (this.K0 != 0) {
                    TextPaint textPaint3 = wtb.A0[this.F0 ? 1 : 0];
                    int v03 = wtb.v0(wtb.Y8, stbVar2);
                    textPaint3.linkColor = v03;
                    textPaint3.setColor(v03);
                } else if (this.i2 != null || ((ih3Var = this.H0) != null && ih3Var.g == 2)) {
                    TextPaint textPaint4 = wtb.A0[this.F0 ? 1 : 0];
                    int v04 = wtb.v0(wtb.Z8, stbVar2);
                    textPaint4.linkColor = v04;
                    textPaint4.setColor(v04);
                } else {
                    TextPaint textPaint5 = wtb.A0[this.F0 ? 1 : 0];
                    int v05 = wtb.v0(wtb.X8, stbVar2);
                    textPaint5.linkColor = v05;
                    textPaint5.setColor(v05);
                }
                canvas3.save();
                canvas3.translate(this.y2 + this.C2, M3);
                fva.g(canvas3, this.A2);
                StaticLayout staticLayout5 = this.A2;
                z10 = z22;
                kh3Var2 = kh3Var;
                i14 = i11;
                pm.drawAnimatedEmojis(canvas3, staticLayout5, this.q3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, T(0, staticLayout5.getPaint().getColor()));
                canvas3.restore();
                if (this.E2 && !this.B2) {
                    canvas3.save();
                    boolean z23 = this.D2;
                    int i26 = this.y2;
                    if (z23) {
                        canvas3.translate(i26, 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, pl.M(f15), getMeasuredHeight(), this.F2);
                    } else {
                        canvas3.translate((i26 + this.z2) - pl.M(f15), 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, pl.M(f15), getMeasuredHeight(), this.G2);
                    }
                    canvas3.restore();
                    canvas3.restore();
                }
            } else {
                f15 = 24.0f;
                i13 = i23;
                z10 = z22;
                kh3Var2 = kh3Var;
                i14 = i11;
            }
            if (this.O2 != null && this.K0 == 0) {
                canvas3.save();
                canvas3.translate(this.M2, this.N2);
                TextPaint timeTextPaint = getTimeTextPaint();
                if (getIsPinned()) {
                    canvas3.translate(pl.M(20.0f), 0.0f);
                    float height = (this.O2.getHeight() / f13) - pl.M(8.5f);
                    float f29 = -pl.M(20.0f);
                    float M4 = pl.M(6.0f) + this.O2.getWidth();
                    Drawable drawable = (!this.H3 || W()) ? wtb.k1 : wtb.l1;
                    int M5 = (int) (((pl.M(17.0f) - drawable.getIntrinsicHeight()) / f13) + height);
                    int M6 = pl.M(4.0f) + ((int) f29);
                    drawable.setBounds(M6, M5, drawable.getIntrinsicWidth() + M6, drawable.getIntrinsicHeight() + M5);
                    int alpha = timeTextPaint.getAlpha();
                    timeTextPaint.setAlpha(27);
                    canvas3.drawRoundRect(f29, height, M4, height + pl.M(17.0f), pl.M(8.5f), pl.M(8.5f), timeTextPaint);
                    timeTextPaint.setAlpha(alpha);
                    drawable.draw(canvas3);
                }
                int color = this.O2.getPaint().getColor();
                int i27 = color != timeTextPaint.getColor() ? i14 : 0;
                if (i27 != 0) {
                    this.O2.getPaint().setColor(timeTextPaint.getColor());
                }
                fva.g(canvas3, this.O2);
                if (i27 != 0) {
                    this.O2.getPaint().setColor(color);
                }
                canvas3.restore();
            }
            if (N()) {
                wtb.a1.setBounds(this.P2, ((this.O2.getHeight() - wtb.a1.getIntrinsicHeight()) / 2) + this.N2, wtb.a1.getIntrinsicWidth() + this.P2, wtb.a1.getIntrinsicHeight() + ((this.O2.getHeight() - wtb.a1.getIntrinsicHeight()) / 2) + this.N2);
                wtb.a1.draw(canvas3);
            }
            if (this.t3 != null && !Z()) {
                if (this.K0 != 0) {
                    TextPaint textPaint6 = wtb.F0;
                    int v06 = wtb.v0(wtb.n9, stbVar2);
                    textPaint6.linkColor = v06;
                    textPaint6.setColor(v06);
                } else if (this.m2 != null) {
                    TextPaint textPaint7 = wtb.F0;
                    int v07 = wtb.v0(wtb.j9, stbVar2);
                    textPaint7.linkColor = v07;
                    textPaint7.setColor(v07);
                } else {
                    TextPaint textPaint8 = wtb.F0;
                    int v08 = wtb.v0(wtb.m9, stbVar2);
                    textPaint8.linkColor = v08;
                    textPaint8.setColor(v08);
                }
                canvas3.save();
                canvas3.translate(this.s3, this.r3);
                try {
                    fva.g(canvas3, this.t3);
                    StaticLayout staticLayout6 = this.t3;
                    pm.drawAnimatedEmojis(canvas3, staticLayout6, this.o3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, T(i14, staticLayout6.getPaint().getColor()));
                } catch (Exception e) {
                    ve4.f(e);
                }
                canvas3.restore();
            }
            if (this.f3 != null) {
                if (this.K0 == 0) {
                    TextPaint textPaint9 = wtb.E0[this.F0 ? 1 : 0];
                    int v09 = wtb.v0(wtb.g9, stbVar2);
                    textPaint9.linkColor = v09;
                    textPaint9.setColor(v09);
                } else if (this.h2 != null) {
                    TextPaint textPaint10 = wtb.E0[this.F0 ? 1 : 0];
                    int v010 = wtb.v0(wtb.l9, stbVar2);
                    textPaint10.linkColor = v010;
                    textPaint10.setColor(v010);
                } else {
                    TextPaint textPaint11 = wtb.E0[this.F0 ? 1 : 0];
                    int v011 = wtb.v0(wtb.h9, stbVar2);
                    textPaint11.linkColor = v011;
                    textPaint11.setColor(v011);
                }
                float M7 = pl.M(14.0f);
                kh3 kh3Var5 = kh3Var2;
                boolean z24 = kh3Var5.m;
                int i28 = this.b3;
                float f30 = kh3Var5.l;
                float f31 = z24 ? i28 - (f30 * M7) : i28 + (f30 * M7);
                if (((!z10 && !mka.k1) || Z()) && V()) {
                    f31 -= pl.M(Z() ? 10.0f : 11.0f);
                }
                if (kh3Var5.l != 1.0f) {
                    canvas3.save();
                    canvas3.translate(this.c3, f31);
                    int alpha2 = this.f3.getPaint().getAlpha();
                    this.f3.getPaint().setAlpha((int) ((1.0f - kh3Var5.l) * alpha2));
                    ArrayList arrayList = this.k3;
                    if (arrayList.isEmpty()) {
                        f19 = M7;
                        rectF = rectF2;
                        stbVar4 = stbVar2;
                        hh3Var4 = hh3Var3;
                        kh3Var3 = kh3Var5;
                        i18 = alpha2;
                        f16 = 1.0f;
                        fva.g(canvas3, this.f3);
                        StaticLayout staticLayout7 = this.f3;
                        pm.drawAnimatedEmojis(canvas3, staticLayout7, this.n3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, T(2, staticLayout7.getPaint().getColor()));
                    } else {
                        try {
                            canvas3.save();
                            fva.d(canvas3, arrayList);
                            fva.g(canvas3, this.f3);
                            try {
                                staticLayout4 = this.f3;
                            } catch (Exception e2) {
                                e = e2;
                                f19 = M7;
                                rectF = rectF2;
                                stbVar4 = stbVar2;
                                hh3Var4 = hh3Var3;
                                kh3Var3 = kh3Var5;
                                i18 = alpha2;
                                f16 = 1.0f;
                                ve4.f(e);
                                this.f3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z25 = kh3Var3.m;
                                int i29 = this.b3;
                                float f32 = kh3Var3.l;
                                if (!z25) {
                                }
                                if (!z10) {
                                }
                                z16 -= pl.M(Z() ? 10.0f : 11.0f);
                                canvas3.translate(this.e3, z16);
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
                                if (nh3Var3.l4) {
                                }
                                stbVar3 = stbVar4;
                                if (nh3Var3.c1) {
                                }
                                if (nh3Var3.k1 != 2) {
                                }
                                i7 = 17;
                                if (nh3Var3.k4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!nh3Var3.z3) {
                                }
                                if (!qf6.a0) {
                                }
                                wtb.Y0.setAlpha((int) (nh3Var3.y3 * 255.0f));
                                hg0.s(nh3Var3.E3, nh3Var3.D3, wtb.Y0);
                                wtb.Y0.draw(canvas3);
                                float f34 = nh3Var3.T3.e;
                                if (nh3Var3.u3) {
                                }
                                nh3Var = nh3Var3;
                                f10 = f16;
                                if (nh3Var.I3) {
                                }
                                if (nh3Var.S1 > 0) {
                                }
                                d5dVar = nh3Var.u0;
                                if (d5dVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = nh3Var.c2;
                                imageReceiver = nh3Var.Z1;
                                if (z5) {
                                }
                                z6 = nh3Var.y;
                                fh3Var = nh3Var.v0;
                                if (z6) {
                                }
                                if (nh3Var.c2) {
                                }
                                if (imageReceiver.R0) {
                                }
                                if (nh3Var.j0 > 0.0f) {
                                }
                                nh3Var2 = nh3Var;
                                if (nh3Var2.D0 != 0.0f) {
                                }
                                if (nh3Var2.x1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (nh3Var2.t2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (nh3Var2.u1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z19) {
                                }
                                z7 = nh3Var2.z3;
                                if (!z7) {
                                }
                                float f35 = nh3Var2.y3;
                                if (z7) {
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            f19 = M7;
                        }
                        try {
                            hh3Var4 = hh3Var3;
                            i18 = alpha2;
                            f19 = M7;
                            stbVar4 = stbVar2;
                            f16 = 1.0f;
                            rectF = rectF2;
                            kh3Var3 = kh3Var5;
                            try {
                                pm.drawAnimatedEmojis(canvas3, staticLayout4, this.n3, -0.075f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, T(2, staticLayout4.getPaint().getColor()));
                                canvas3.restore();
                                for (int i30 = 0; i30 < arrayList.size(); i30++) {
                                    fva fvaVar = (fva) arrayList.get(i30);
                                    fvaVar.i(this.f3.getPaint().getColor());
                                    fvaVar.draw(canvas3);
                                }
                            } catch (Exception e4) {
                                e = e4;
                                ve4.f(e);
                                this.f3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z252 = kh3Var3.m;
                                int i292 = this.b3;
                                float f322 = kh3Var3.l;
                                if (!z252) {
                                }
                                if (!z10) {
                                    z16 -= pl.M(Z() ? 10.0f : 11.0f);
                                    canvas3.translate(this.e3, z16);
                                    staticLayout3 = this.g3;
                                    if (staticLayout3 != null) {
                                        int alpha3 = staticLayout3.getPaint().getAlpha();
                                        this.g3.getPaint().setAlpha((int) (alpha3 * kh3Var3.l));
                                        this.g3.draw(canvas3);
                                        this.g3.getPaint().setAlpha(alpha3);
                                    }
                                    canvas3.restore();
                                    if (this.g3 != null) {
                                        canvas3.save();
                                        t0.b(mo2.o(wtb.u0(wtb.p9), (int) (Color.alpha(r4) * kh3Var3.l)));
                                        boolean z26 = kh3Var3.m;
                                        int i31 = this.b3;
                                        float f36 = kh3Var3.l;
                                        if (!z26) {
                                        }
                                        if (!z10) {
                                            z17 -= pl.M(Z() ? 10.0f : 11.0f);
                                            if (i17 != 1) {
                                            }
                                            canvas3.translate(this.D4, z17 + (i17 == 1 ? pl.M(f16) : 0));
                                            t0.draw(canvas3);
                                            invalidate();
                                            canvas3.restore();
                                        }
                                        z17 -= pl.M(Z() ? 10.0f : 11.0f);
                                        if (i17 != 1) {
                                        }
                                        canvas3.translate(this.D4, z17 + (i17 == 1 ? pl.M(f16) : 0));
                                        t0.draw(canvas3);
                                        invalidate();
                                        canvas3.restore();
                                    }
                                    if (this.i3 != null) {
                                    }
                                    if (this.K0 != 0) {
                                    }
                                    float f332 = 12.5f;
                                    if (nh3Var3.l4) {
                                    }
                                    stbVar3 = stbVar4;
                                    if (nh3Var3.c1) {
                                    }
                                    if (nh3Var3.k1 != 2) {
                                    }
                                    i7 = 17;
                                    if (nh3Var3.k4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!nh3Var3.z3) {
                                    }
                                    if (!qf6.a0) {
                                    }
                                    wtb.Y0.setAlpha((int) (nh3Var3.y3 * 255.0f));
                                    hg0.s(nh3Var3.E3, nh3Var3.D3, wtb.Y0);
                                    wtb.Y0.draw(canvas3);
                                    float f342 = nh3Var3.T3.e;
                                    if (nh3Var3.u3) {
                                    }
                                    nh3Var = nh3Var3;
                                    f10 = f16;
                                    if (nh3Var.I3) {
                                    }
                                    if (nh3Var.S1 > 0) {
                                    }
                                    d5dVar = nh3Var.u0;
                                    if (d5dVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = nh3Var.c2;
                                    imageReceiver = nh3Var.Z1;
                                    if (z5) {
                                    }
                                    z6 = nh3Var.y;
                                    fh3Var = nh3Var.v0;
                                    if (z6) {
                                        if (!nh3Var.E) {
                                        }
                                        if (!nh3Var.P0) {
                                            float centerX = fh3Var.F.centerX() + pl.M(20.33f);
                                            float centerY = fh3Var.F.centerY() + pl.M(19.0f);
                                            rl0Var = nh3Var.E0;
                                            if (rl0Var == null) {
                                            }
                                            dt3.d(rl0Var, centerX, centerY, i7);
                                            canvas3.drawCircle(nh3Var.E0.getBounds().exactCenterX(), nh3Var.E0.getBounds().exactCenterY(), pl.M(8.0f), wtb.l0(wtb.v0(wtb.d6, stbVar3)));
                                            nh3Var.E0.draw(canvas3);
                                        }
                                    }
                                    if (nh3Var.c2) {
                                    }
                                    if (imageReceiver.R0) {
                                        i9 = 1;
                                    }
                                    if (nh3Var.j0 > 0.0f) {
                                    }
                                    nh3Var2 = nh3Var;
                                    if (nh3Var2.D0 != 0.0f) {
                                    }
                                    if (nh3Var2.x1 != 0.0f) {
                                    }
                                    if (z2) {
                                        canvas3.save();
                                        canvas3.translate(0.0f, (-nh3Var2.F3) - (nh3Var2.n * nh3Var2.j0));
                                        canvas3.clipRect(0.0f, (f10 - nh3Var2.f2.J) * nh3Var2.getMeasuredHeight(), nh3Var2.getMeasuredWidth(), nh3Var2.getMeasuredHeight());
                                        nh3Var2.f2.c(canvas3, r12);
                                        canvas3.restore();
                                    }
                                    if (nh3Var2.t2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (nh3Var2.u1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = nh3Var2.z3;
                                    if (!z7) {
                                    }
                                    float f352 = nh3Var2.y3;
                                    if (z7) {
                                    }
                                }
                                z16 -= pl.M(Z() ? 10.0f : 11.0f);
                                canvas3.translate(this.e3, z16);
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
                                if (nh3Var3.l4) {
                                }
                                stbVar3 = stbVar4;
                                if (nh3Var3.c1) {
                                }
                                if (nh3Var3.k1 != 2) {
                                }
                                i7 = 17;
                                if (nh3Var3.k4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!nh3Var3.z3) {
                                }
                                if (!qf6.a0) {
                                }
                                wtb.Y0.setAlpha((int) (nh3Var3.y3 * 255.0f));
                                hg0.s(nh3Var3.E3, nh3Var3.D3, wtb.Y0);
                                wtb.Y0.draw(canvas3);
                                float f3422 = nh3Var3.T3.e;
                                if (nh3Var3.u3) {
                                }
                                nh3Var = nh3Var3;
                                f10 = f16;
                                if (nh3Var.I3) {
                                }
                                if (nh3Var.S1 > 0) {
                                }
                                d5dVar = nh3Var.u0;
                                if (d5dVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = nh3Var.c2;
                                imageReceiver = nh3Var.Z1;
                                if (z5) {
                                }
                                z6 = nh3Var.y;
                                fh3Var = nh3Var.v0;
                                if (z6) {
                                }
                                if (nh3Var.c2) {
                                }
                                if (imageReceiver.R0) {
                                }
                                if (nh3Var.j0 > 0.0f) {
                                }
                                nh3Var2 = nh3Var;
                                if (nh3Var2.D0 != 0.0f) {
                                }
                                if (nh3Var2.x1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (nh3Var2.t2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (nh3Var2.u1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z19) {
                                }
                                z7 = nh3Var2.z3;
                                if (!z7) {
                                }
                                float f3522 = nh3Var2.y3;
                                if (z7) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            f19 = M7;
                            rectF = rectF2;
                            stbVar4 = stbVar2;
                            hh3Var4 = hh3Var3;
                            kh3Var3 = kh3Var5;
                            i18 = alpha2;
                            f16 = 1.0f;
                            ve4.f(e);
                            this.f3.getPaint().setAlpha(i18);
                            canvas3.restore();
                            canvas3.save();
                            boolean z2522 = kh3Var3.m;
                            int i2922 = this.b3;
                            float f3222 = kh3Var3.l;
                            if (!z2522) {
                            }
                            if (!z10) {
                            }
                            z16 -= pl.M(Z() ? 10.0f : 11.0f);
                            canvas3.translate(this.e3, z16);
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
                            if (nh3Var3.l4) {
                            }
                            stbVar3 = stbVar4;
                            if (nh3Var3.c1) {
                            }
                            if (nh3Var3.k1 != 2) {
                            }
                            i7 = 17;
                            if (nh3Var3.k4) {
                            }
                            z4 = z11 ? 1 : 0;
                            if (!nh3Var3.z3) {
                            }
                            if (!qf6.a0) {
                            }
                            wtb.Y0.setAlpha((int) (nh3Var3.y3 * 255.0f));
                            hg0.s(nh3Var3.E3, nh3Var3.D3, wtb.Y0);
                            wtb.Y0.draw(canvas3);
                            float f34222 = nh3Var3.T3.e;
                            if (nh3Var3.u3) {
                            }
                            nh3Var = nh3Var3;
                            f10 = f16;
                            if (nh3Var.I3) {
                            }
                            if (nh3Var.S1 > 0) {
                            }
                            d5dVar = nh3Var.u0;
                            if (d5dVar != null) {
                            }
                            i15 = i13;
                            r12 = z11;
                            if (i15 != -1) {
                            }
                            z5 = nh3Var.c2;
                            imageReceiver = nh3Var.Z1;
                            if (z5) {
                            }
                            z6 = nh3Var.y;
                            fh3Var = nh3Var.v0;
                            if (z6) {
                            }
                            if (nh3Var.c2) {
                            }
                            if (imageReceiver.R0) {
                            }
                            if (nh3Var.j0 > 0.0f) {
                            }
                            nh3Var2 = nh3Var;
                            if (nh3Var2.D0 != 0.0f) {
                            }
                            if (nh3Var2.x1 != 0.0f) {
                            }
                            if (z2) {
                            }
                            if (nh3Var2.t2) {
                            }
                            f11 = 0.0f;
                            i10 = 1;
                            if (nh3Var2.u1 != f11) {
                            }
                            canvas2 = canvas;
                            if (z19) {
                            }
                            z7 = nh3Var2.z3;
                            if (!z7) {
                            }
                            float f35222 = nh3Var2.y3;
                            if (z7) {
                            }
                        }
                    }
                    this.f3.getPaint().setAlpha(i18);
                    canvas3.restore();
                } else {
                    f19 = M7;
                    rectF = rectF2;
                    stbVar4 = stbVar2;
                    hh3Var4 = hh3Var3;
                    kh3Var3 = kh3Var5;
                    f16 = 1.0f;
                }
                canvas3.save();
                boolean z25222 = kh3Var3.m;
                int i29222 = this.b3;
                float f32222 = kh3Var3.l;
                z16 = !z25222 ? en4.z(f16, f32222, f19, i29222) : x07.z(f16, f32222, f19, i29222);
                if (((!z10 && !mka.k1) || Z()) && V()) {
                    z16 -= pl.M(Z() ? 10.0f : 11.0f);
                }
                canvas3.translate(this.e3, z16);
                staticLayout3 = this.g3;
                if (staticLayout3 != null && kh3Var3.l > 0.0f) {
                    int alpha32 = staticLayout3.getPaint().getAlpha();
                    this.g3.getPaint().setAlpha((int) (alpha32 * kh3Var3.l));
                    this.g3.draw(canvas3);
                    this.g3.getPaint().setAlpha(alpha32);
                }
                canvas3.restore();
                if (this.g3 != null && (((i17 = this.k2) >= 0 || (kh3Var3.l > 0.0f && (i17 = kh3Var3.n) >= 0)) && (t0 = wtb.t0(i17)) != null)) {
                    canvas3.save();
                    t0.b(mo2.o(wtb.u0(wtb.p9), (int) (Color.alpha(r4) * kh3Var3.l)));
                    boolean z262 = kh3Var3.m;
                    int i312 = this.b3;
                    float f362 = kh3Var3.l;
                    z17 = !z262 ? en4.z(f16, f362, f19, i312) : x07.z(f16, f362, f19, i312);
                    if (((!z10 && !mka.k1) || Z()) && V()) {
                        z17 -= pl.M(Z() ? 10.0f : 11.0f);
                    }
                    if (i17 != 1 || i17 == 4) {
                        canvas3.translate(this.D4, z17 + (i17 == 1 ? pl.M(f16) : 0));
                    } else {
                        canvas3.translate(this.D4, ((pl.M(18.0f) - t0.getIntrinsicHeight()) / f13) + z17);
                    }
                    t0.draw(canvas3);
                    invalidate();
                    canvas3.restore();
                }
            } else {
                rectF = rectF2;
                stbVar4 = stbVar2;
                hh3Var4 = hh3Var3;
                kh3Var3 = kh3Var2;
                f16 = 1.0f;
            }
            if (this.i3 != null) {
                canvas3.save();
                if (this.c0 == null) {
                    this.c0 = new Paint(1);
                }
                ac1 ac1Var = this.d0;
                if (ac1Var == null) {
                    ac1Var = new ac1(this);
                    this.d0 = ac1Var;
                    z15 = false;
                    final boolean z27 = false ? 1 : 0;
                    ac1Var.h = new Runnable(this) { // from class: eh3
                        public final /* synthetic */ nh3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = z27;
                            nh3 nh3Var4 = this.b;
                            switch (b3) {
                                case 0:
                                    jh3 jh3Var = nh3Var4.e0;
                                    if (jh3Var != null) {
                                        jh3Var.o(nh3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    jh3 jh3Var2 = nh3Var4.e0;
                                    if (jh3Var2 != null) {
                                        jh3Var2.v(nh3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    final byte b3 = 1;
                    Runnable runnable = new Runnable(this) { // from class: eh3
                        public final /* synthetic */ nh3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            nh3 nh3Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    jh3 jh3Var = nh3Var4.e0;
                                    if (jh3Var != null) {
                                        jh3Var.o(nh3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    jh3 jh3Var2 = nh3Var4.e0;
                                    if (jh3Var2 != null) {
                                        jh3Var2.v(nh3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ac1Var.l = true;
                    ac1Var.j = runnable;
                } else {
                    z15 = false;
                }
                if (this.g0 && this.N4 != 0 && ((i16 = this.k1) == 0 || i16 == 7 || i16 == 8)) {
                    int o = mo2.o(this.b0.getColor(), wtb.h1() ? 36 : 26);
                    ac1Var.g.setColor(o);
                    fg0 fg0Var = ac1Var.e;
                    if (fg0Var != null) {
                        wtb.F1(fg0Var, o, true);
                    }
                    ac1 ac1Var2 = this.d0;
                    ac1Var2.i = z15;
                    ac1Var2.c = z15 ? 1 : 0;
                    int i32 = this.N4;
                    if (i32 != 0 && i32 > 0) {
                        float f37 = this.b3;
                        if (((!z10 && !mka.k1) || Z()) && V()) {
                            f37 -= pl.M(Z() ? 10.0f : 11.0f);
                        }
                        RectF rectF3 = pl.P;
                        float primaryHorizontal = this.f3.getPrimaryHorizontal(z15 ? 1 : 0) + pl.M(f13) + this.c3;
                        float f38 = this.c3;
                        StaticLayout staticLayout8 = this.f3;
                        rectF3.set(primaryHorizontal, f37, (staticLayout8.getPrimaryHorizontal(Math.min(staticLayout8.getText().length(), this.N4)) + f38) - pl.M(3.0f), this.h3 - pl.M(4.0f));
                        rectF3.inset(-pl.M(8.0f), -pl.M(4.0f));
                        if (rectF3.right > rectF3.left) {
                            this.d0.a(rectF3);
                        }
                    }
                    float lineLeft = this.i3.getLineLeft(z15 ? 1 : 0);
                    RectF rectF4 = pl.P;
                    rectF4.set(this.d3 + lineLeft + pl.M(f13), pl.M(f13) + this.h3, this.i3.getLineWidth(z15 ? 1 : 0) + this.d3 + lineLeft + pl.M(12.0f), this.i3.getHeight() + this.h3);
                    rectF4.inset(-pl.M(8.0f), -pl.M(3.0f));
                    this.d0.a(rectF4);
                    ac1 ac1Var3 = this.d0;
                    ac1Var3.c(canvas3, ac1Var3.g);
                    fg0 fg0Var2 = ac1Var3.e;
                    if (fg0Var2 != null) {
                        fg0Var2.draw(canvas3);
                    }
                    wtb.t1.setAlpha(es7.I1);
                    hg0.t(wtb.t1, rectF4.right - pl.M(18.0f), dq1.z(rectF4.height(), wtb.t1.getIntrinsicHeight(), f13, rectF4.top));
                    wtb.t1.draw(canvas3);
                }
                canvas3.translate(this.d3, this.h3);
                ArrayList arrayList2 = this.m3;
                if (arrayList2.isEmpty()) {
                    b = 3;
                    fva.g(canvas3, this.i3);
                    StaticLayout staticLayout9 = this.i3;
                    pm.drawAnimatedEmojis(canvas3, staticLayout9, this.p3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, T(3, staticLayout9.getPaint().getColor()));
                } else {
                    try {
                        canvas3.save();
                        fva.d(canvas3, arrayList2);
                        fva.g(canvas3, this.i3);
                        staticLayout2 = this.i3;
                        b = 3;
                    } catch (Exception e6) {
                        e = e6;
                        b = 3;
                    }
                    try {
                        pm.drawAnimatedEmojis(canvas3, staticLayout2, this.p3, -0.075f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, T(3, staticLayout2.getPaint().getColor()));
                        canvas3.restore();
                        for (int i33 = z15 ? 1 : 0; i33 < arrayList2.size(); i33++) {
                            fva fvaVar2 = (fva) arrayList2.get(i33);
                            fvaVar2.i(this.i3.getPaint().getColor());
                            fvaVar2.draw(canvas3);
                        }
                    } catch (Exception e7) {
                        e = e7;
                        ve4.f(e);
                        canvas.restore();
                        z11 = z15;
                        if (this.K0 != 0) {
                        }
                        float f332222 = 12.5f;
                        if (nh3Var3.l4) {
                        }
                        stbVar3 = stbVar4;
                        if (nh3Var3.c1) {
                        }
                        if (nh3Var3.k1 != 2) {
                        }
                        i7 = 17;
                        if (nh3Var3.k4) {
                        }
                        z4 = z11 ? 1 : 0;
                        if (!nh3Var3.z3) {
                        }
                        if (!qf6.a0) {
                        }
                        wtb.Y0.setAlpha((int) (nh3Var3.y3 * 255.0f));
                        hg0.s(nh3Var3.E3, nh3Var3.D3, wtb.Y0);
                        wtb.Y0.draw(canvas3);
                        float f342222 = nh3Var3.T3.e;
                        if (nh3Var3.u3) {
                        }
                        nh3Var = nh3Var3;
                        f10 = f16;
                        if (nh3Var.I3) {
                        }
                        if (nh3Var.S1 > 0) {
                        }
                        d5dVar = nh3Var.u0;
                        if (d5dVar != null) {
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                        z5 = nh3Var.c2;
                        imageReceiver = nh3Var.Z1;
                        if (z5) {
                        }
                        z6 = nh3Var.y;
                        fh3Var = nh3Var.v0;
                        if (z6) {
                        }
                        if (nh3Var.c2) {
                        }
                        if (imageReceiver.R0) {
                        }
                        if (nh3Var.j0 > 0.0f) {
                        }
                        nh3Var2 = nh3Var;
                        if (nh3Var2.D0 != 0.0f) {
                        }
                        if (nh3Var2.x1 != 0.0f) {
                        }
                        if (z2) {
                        }
                        if (nh3Var2.t2) {
                        }
                        f11 = 0.0f;
                        i10 = 1;
                        if (nh3Var2.u1 != f11) {
                        }
                        canvas2 = canvas;
                        if (z19) {
                        }
                        z7 = nh3Var2.z3;
                        if (!z7) {
                        }
                        float f352222 = nh3Var2.y3;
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
                    J(i35, i34);
                }
                boolean z28 = this.A4;
                if (z28) {
                    i34 = this.w4;
                }
                boolean z29 = (i34 & 1) != 0 ? true : z11 ? 1 : 0;
                boolean z30 = (i34 & 2) != 0 ? true : z11 ? 1 : 0;
                boolean z31 = (i34 & 4) != 0 ? true : z11 ? 1 : 0;
                if (z28) {
                    int i36 = this.x4;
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
                        L(canvas, z32, z33, z14, false, f16 - this.z4);
                        L(canvas, z29, z30, z13, false, this.z4);
                    } else {
                        L(canvas, z29, z30, z13, true, this.z4);
                    }
                    nh3Var3 = this;
                    canvas3 = canvas;
                } else {
                    i8 = 4;
                    canvas3 = canvas;
                    L(canvas3, z29, z30, z31, false, 1.0f);
                    nh3Var3 = this;
                }
                nh3Var3.y4 = (nh3Var3.T2 ? 1 : 0) + (nh3Var3.R2 ? 2 : z11 ? 1 : 0) + (nh3Var3.S2 ? i8 : z11 ? 1 : 0);
            } else {
                canvas3 = canvas;
                nh3Var3 = this;
                i8 = 4;
            }
            float f3322222 = 12.5f;
            if (nh3Var3.l4) {
                int M8 = pl.M((z10 || mka.k1) ? 12.5f : 15.5f);
                if (((!z10 && !mka.k1) || nh3Var3.Z()) && nh3Var3.V()) {
                    M8 -= pl.M(9.0f);
                }
                cm cmVar = nh3Var3.p4;
                if (cmVar != null) {
                    cmVar.setBounds(nh3Var3.y2 - pl.M(19.0f), pl.M(-1.0f) + M8, nh3Var3.y2 - pl.M(2.0f), pl.M(16.0f) + M8);
                    stbVar3 = stbVar4;
                    cmVar.k(Integer.valueOf(wtb.v0(wtb.z9, stbVar3)));
                    cmVar.draw(canvas3);
                    boolean z34 = (!nh3Var3.c1 || nh3Var3.a1 || nh3Var3.R0) ? true : z11 ? 1 : 0;
                    if (nh3Var3.k1 != 2 || ((!z34 && nh3Var3.d1 <= 0.0f) || nh3Var3.k4 || !((b2 = nh3Var3.q4) == 0 || b2 == b))) {
                        i7 = 17;
                    } else {
                        float f39 = nh3Var3.d1;
                        if (z34) {
                            if (f39 != f16) {
                                float f40 = f39 + 0.10666667f;
                                nh3Var3.d1 = f40;
                                if (f40 > f16) {
                                    nh3Var3.d1 = f16;
                                } else {
                                    nh3Var3.invalidate();
                                }
                            }
                        } else if (f39 != 0.0f) {
                            float f41 = f39 - 0.10666667f;
                            nh3Var3.d1 = f41;
                            if (f41 < 0.0f) {
                                nh3Var3.d1 = 0.0f;
                            } else {
                                nh3Var3.invalidate();
                            }
                        }
                        float M9 = ((nh3Var3.m4 || nh3Var3.q4 == b) ? nh3Var3.J2 : nh3Var3.I2) - pl.M((z10 || mka.k1) ? 0.0f : f16);
                        float M10 = pl.M(mka.k1 ? 13.5f : 17.5f);
                        if (((!z10 && !mka.k1) || nh3Var3.Z()) && nh3Var3.V()) {
                            M10 -= pl.M(nh3Var3.Z() ? 8.0f : 9.0f);
                        }
                        hg0.t(wtb.b1, M9, M10);
                        hg0.t(wtb.c1, M9, M10);
                        i7 = 17;
                        dt3.d(wtb.d1, wtb.b1.getBounds().exactCenterX() + pl.M(2.0f), wtb.b1.getBounds().exactCenterY(), 17);
                        if (nh3Var3.d1 != f16) {
                            canvas3.save();
                            float f42 = nh3Var3.d1;
                            canvas3.scale(f42, f42, wtb.b1.getBounds().centerX(), wtb.b1.getBounds().centerY());
                            if (nh3Var3.R0) {
                                wtb.d1.setAlpha((int) (nh3Var3.d1 * 255.0f));
                                wtb.d1.draw(canvas3);
                                wtb.d1.setAlpha(es7.d4);
                            } else if (nh3Var3.c1) {
                                wtb.c1.setAlpha((int) (nh3Var3.d1 * 255.0f));
                                wtb.c1.draw(canvas3);
                                wtb.c1.setAlpha(es7.d4);
                            } else {
                                wtb.b1.setAlpha((int) (nh3Var3.d1 * 255.0f));
                                wtb.b1.draw(canvas3);
                                wtb.b1.setAlpha(es7.d4);
                            }
                            canvas3.restore();
                        } else if (nh3Var3.R0) {
                            wtb.d1.draw(canvas3);
                        } else if (nh3Var3.c1) {
                            wtb.c1.draw(canvas3);
                        } else {
                            wtb.b1.draw(canvas3);
                        }
                    }
                    if (nh3Var3.k4) {
                        float M11 = pl.M((z10 || mka.k1) ? 13.5f : 16.5f);
                        if (((!z10 && !mka.k1) || nh3Var3.Z()) && nh3Var3.V()) {
                            M11 -= pl.M(9.0f);
                        }
                        hg0.t(wtb.e1, nh3Var3.I2 - pl.M(f16), M11);
                        hg0.t(wtb.i1, nh3Var3.I2 - pl.M(f16), M11);
                        wtb.e1.draw(canvas3);
                        wtb.i1.draw(canvas3);
                        tbVar2 = tbVar;
                    } else if (nh3Var3.m4) {
                        int M12 = pl.M((z10 || mka.k1) ? 12.5f : 15.5f);
                        if (((!z10 && !mka.k1) || nh3Var3.Z()) && nh3Var3.V()) {
                            M12 -= pl.M(9.0f);
                        }
                        cm cmVar2 = nh3Var3.o4;
                        if (cmVar2 != null) {
                            tbVar2 = tbVar;
                            tbVar2.setTranslationX((f24 + nh3Var3.I2) - pl.M(2.0f));
                            tbVar2.setTranslationY((f9 + M12) - pl.M(4.0f));
                            if (nh3Var3.j0 > 0.0f) {
                                cmVar2.setBounds(nh3Var3.I2 - pl.M(2.0f), M12 - pl.M(4.0f), pl.M(20.0f) + nh3Var3.I2, pl.M(22.0f) + (M12 - pl.M(4.0f)));
                                cmVar2.draw(canvas3);
                                z12 = z11 ? 1 : 0;
                            } else {
                                z12 = true;
                            }
                            cmVar2.k(Integer.valueOf(wtb.v0(wtb.z9, stbVar3)));
                        } else {
                            tbVar2 = tbVar;
                            Drawable drawable2 = hq8.d().e;
                            int M13 = nh3Var3.I2 - pl.M(f16);
                            if (!z10 && !mka.k1) {
                                f3322222 = 15.5f;
                            }
                            hg0.s(M13, pl.M(f3322222), drawable2);
                            drawable2.draw(canvas3);
                            z12 = z11 ? 1 : 0;
                        }
                        z4 = z12;
                        if (!nh3Var3.z3 || nh3Var3.y3 != 0.0f) {
                            if (!qf6.a0) {
                                Paint paintReorderGradient = nh3Var3.getPaintReorderGradient();
                                paintReorderGradient.setAlpha((int) (nh3Var3.y3 * 255.0f));
                                canvas3.save();
                                canvas3.translate(nh3Var3.E3 - pl.M(f15), nh3Var3.D3);
                                float f43 = f15;
                                canvas.drawRect(0.0f, 0.0f, ep9.f(f43, nh3Var3.E3, nh3Var3.getMeasuredWidth()), pl.M(f43), paintReorderGradient);
                                canvas3 = canvas;
                                canvas3.restore();
                            }
                            wtb.Y0.setAlpha((int) (nh3Var3.y3 * 255.0f));
                            hg0.s(nh3Var3.E3, nh3Var3.D3, wtb.Y0);
                            wtb.Y0.draw(canvas3);
                        }
                        float f3422222 = nh3Var3.T3.e;
                        if (nh3Var3.u3) {
                            RectF rectF5 = rectF;
                            if (((nh3Var3.H3 || nh3Var3.c4) && nh3Var3.M3) || nh3Var3.W3 != f16 || nh3Var3.d4 || nh3Var3.X3 != f16 || nh3Var3.e4 || f3422222 > 0.0f) {
                                boolean W = nh3Var3.W();
                                canvas3 = canvas;
                                f10 = f16;
                                M(canvas3, W, nh3Var3.N3, nh3Var3.O3, nh3Var3.R3, 1.0f, false);
                                nh3Var = this;
                                if (nh3Var.c4) {
                                    wtb.v0.setAlpha((int) ((f10 - nh3Var.y3) * 255.0f));
                                    if (nh3Var.j4 != null) {
                                        rectF5.set(nh3Var.f4, nh3Var.N3, pl.M(12.666f) + r1 + nh3Var.i4, pl.M(20.666f) + nh3Var.N3);
                                        canvas3.drawRoundRect(rectF5, rectF5.height() / 2.0f, rectF5.height() / 2.0f, (!W || nh3Var.l1 == 0) ? wtb.v0 : wtb.x0);
                                        wtb.L0.setAlpha((int) ((f10 - nh3Var.y3) * 255.0f));
                                        canvas3.save();
                                        canvas3.translate(pl.M(6.333f) + nh3Var.f4, pl.M(4.0f) + nh3Var.N3);
                                        nh3Var.j4.draw(canvas3);
                                        canvas3.restore();
                                    } else {
                                        Drawable drawable3 = wtb.m1;
                                        drawable3.setAlpha((int) ((f10 - nh3Var.y3) * 255.0f));
                                        dt3.d(drawable3, pl.M(10.333f) + nh3Var.f4, pl.M(10.333f) + nh3Var.N3, i7);
                                        drawable3.draw(canvas3);
                                    }
                                }
                                if (nh3Var.d4 || nh3Var.X3 != f10) {
                                    f17 = 10.333f;
                                    rectF5.set(nh3Var.g4, nh3Var.N3, pl.M(20.666f) + r1, pl.M(20.666f) + nh3Var.N3);
                                    float f44 = nh3Var.X3;
                                    if (f44 == f10) {
                                        f44 = f10;
                                    } else if (!nh3Var.d4) {
                                        f44 = f10 - f44;
                                    }
                                    Drawable drawable4 = W ? wtb.q1 : wtb.n1;
                                    drawable4.setAlpha((int) ((f10 - nh3Var.y3) * 255.0f));
                                    dt3.d(drawable4, pl.M(10.333f) + r1, pl.M(10.333f) + nh3Var.N3, i7);
                                    dt3.b(canvas3, drawable4, f44);
                                } else {
                                    f17 = 10.333f;
                                }
                                if ((nh3Var.e4 || f3422222 > 0.0f) && f3422222 != 0.0f) {
                                    rectF5.set(nh3Var.h4, nh3Var.N3, pl.M(20.666f) + r1, pl.M(20.666f) + nh3Var.N3);
                                    Drawable drawable5 = W ? wtb.r1 : wtb.o1;
                                    drawable5.setAlpha((int) ((f10 - nh3Var.y3) * 255.0f));
                                    dt3.d(drawable5, pl.M(f17) + r1, pl.M(f17) + nh3Var.N3, i7);
                                    dt3.b(canvas3, drawable5, f3422222);
                                }
                                if (nh3Var.I3) {
                                    if (nh3Var.K3 == null) {
                                        nh3Var.K3 = (LayerDrawable) nh3Var.getContext().getDrawable(R.drawable.dialog_gram_transfer).mutate();
                                    }
                                    int v012 = wtb.v0(nh3Var.W() ? wtb.V8 : wtb.U8, stbVar3);
                                    if (nh3Var.L3 != v012) {
                                        Drawable drawable6 = nh3Var.K3.getDrawable(z11 ? 1 : 0);
                                        nh3Var.L3 = v012;
                                        drawable6.setColorFilter(new PorterDuffColorFilter(v012, PorterDuff.Mode.SRC_IN));
                                    }
                                    int M14 = ((pl.M(20.666f) - pl.M(28.0f)) / 2) + nh3Var.N3;
                                    LayerDrawable layerDrawable = nh3Var.K3;
                                    int i37 = nh3Var.J3;
                                    layerDrawable.setBounds(i37, M14, pl.M(28.0f) + i37, pl.M(28.0f) + M14);
                                    nh3Var.K3.setAlpha((int) ((f10 - nh3Var.y3) * 255.0f));
                                    nh3Var.K3.draw(canvas3);
                                }
                                if (nh3Var.S1 > 0) {
                                    float f45 = kh3Var3.l;
                                    if (f45 != f10) {
                                        if (f45 > 0.0f) {
                                            canvas.saveLayerAlpha(0.0f, 0.0f, nh3Var.getWidth(), nh3Var.getHeight(), (int) ((f10 - f45) * 255.0f), 31);
                                            canvas3 = canvas;
                                            if (kh3Var3.m) {
                                                M = -pl.M(14.0f);
                                                f18 = kh3Var3.l;
                                            } else {
                                                M = pl.M(14.0f);
                                                f18 = kh3Var3.l;
                                            }
                                            canvas3.translate(0.0f, M * f18);
                                        }
                                        for (int i38 = z11 ? 1 : 0; i38 < nh3Var.S1; i38++) {
                                            if (nh3Var.V1[i38]) {
                                                if (nh3Var.U1 == null) {
                                                    Paint paint3 = new Paint(1);
                                                    nh3Var.U1 = paint3;
                                                    paint3.setShadowLayer(pl.M(1.34f), 0.0f, pl.M(0.34f), 402653184);
                                                    nh3Var.U1.setColor(z11 ? 1 : 0);
                                                }
                                                RectF rectF6 = pl.P;
                                                ImageReceiver[] imageReceiverArr = nh3Var.W1;
                                                ImageReceiver imageReceiver2 = imageReceiverArr[i38];
                                                rectF6.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), imageReceiverArr[i38].x());
                                                imageReceiverArr[i38].g(canvas3);
                                                if (nh3Var.Y1[i38]) {
                                                    Path path = nh3Var.w0;
                                                    if (path == null) {
                                                        nh3Var.w0 = new Path();
                                                    } else {
                                                        path.rewind();
                                                    }
                                                    Path path2 = nh3Var.w0;
                                                    int[] iArr = imageReceiverArr[i38].X0;
                                                    path2.addRoundRect(rectF6, iArr[z11 ? 1 : 0], iArr[1], Path.Direction.CW);
                                                    canvas3.save();
                                                    canvas3.clipPath(nh3Var.w0);
                                                    fva fvaVar3 = nh3Var.x0;
                                                    if (fvaVar3 == null) {
                                                        fvaVar3 = new fva();
                                                        nh3Var.x0 = fvaVar3;
                                                    }
                                                    fvaVar3.i(mo2.o(-1, 82));
                                                    fva fvaVar4 = nh3Var.x0;
                                                    ImageReceiver imageReceiver3 = imageReceiverArr[i38];
                                                    fvaVar4.setBounds((int) imageReceiver3.L0, (int) imageReceiver3.M0, (int) imageReceiver3.w(), (int) imageReceiverArr[i38].x());
                                                    nh3Var.x0.draw(canvas3);
                                                    nh3Var.invalidate();
                                                    canvas3.restore();
                                                }
                                                if (nh3Var.X1[i38]) {
                                                    hg0.s((int) (imageReceiverArr[i38].r() - (wtb.T0.getIntrinsicWidth() / 2)), (int) (imageReceiverArr[i38].s() - (wtb.T0.getIntrinsicHeight() / 2)), wtb.T0);
                                                    wtb.T0.draw(canvas3);
                                                }
                                            }
                                        }
                                        if (kh3Var3.l > 0.0f) {
                                            canvas3.restore();
                                        }
                                    }
                                }
                                d5dVar = nh3Var.u0;
                                if (d5dVar != null && !d5dVar.D()) {
                                    canvas3.save();
                                    canvas3.translate(nh3Var.Z2, (nh3Var.getMeasuredHeight() - pl.M(21.66f)) - (nh3Var.t2 ? 1 : 0));
                                    nh3Var.u0.f(canvas3, nh3Var.a3 - nh3Var.Z2);
                                    canvas3.restore();
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                    canvas3.restoreToCount(i15);
                                    r12 = z11;
                                }
                            } else {
                                if (nh3Var3.F1) {
                                    canvas3.save();
                                    float a = nh3Var3.G1.a(0.05f);
                                    RectF rectF7 = nh3Var3.I1;
                                    canvas3.scale(a, a, rectF7.centerX(), rectF7.centerY());
                                    nh3Var3.H1.setColor(wtb.v0(wtb.Fi, stbVar3));
                                    canvas3.drawRoundRect(rectF7, rectF7.height() / 2.0f, rectF7.height() / 2.0f, nh3Var3.H1);
                                    nqb nqbVar = nh3Var3.J1;
                                    if (nqbVar != null) {
                                        nqbVar.c(rectF7.left + pl.M(13.0f), rectF7.centerY(), 1.0f, wtb.v0(wtb.Ji, stbVar3), canvas);
                                    }
                                    canvas.restore();
                                }
                                canvas3 = canvas;
                            }
                        } else {
                            wtb.X0.setAlpha((int) ((f16 - nh3Var3.y3) * 255.0f));
                            RectF rectF8 = rectF;
                            rectF8.set(nh3Var3.w3, nh3Var3.v3, pl.M(20.666f) + r0, pl.M(20.666f) + nh3Var3.v3);
                            float f46 = pl.p * 10.5f;
                            canvas3.drawRoundRect(rectF8, f46, f46, wtb.w0);
                            hg0.s(pl.M(4.5f) + nh3Var3.w3, pl.M(5.0f) + nh3Var3.v3, wtb.X0);
                            wtb.X0.draw(canvas3);
                        }
                        nh3Var = nh3Var3;
                        f10 = f16;
                        if (nh3Var.I3) {
                        }
                        if (nh3Var.S1 > 0) {
                        }
                        d5dVar = nh3Var.u0;
                        if (d5dVar != null) {
                            canvas3.save();
                            canvas3.translate(nh3Var.Z2, (nh3Var.getMeasuredHeight() - pl.M(21.66f)) - (nh3Var.t2 ? 1 : 0));
                            nh3Var.u0.f(canvas3, nh3Var.a3 - nh3Var.Z2);
                            canvas3.restore();
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                    } else {
                        tbVar2 = tbVar;
                        if (nh3Var3.q4 != 0) {
                            int M15 = pl.M((z10 || mka.k1) ? 12.0f : 15.0f);
                            if (((!z10 && !mka.k1) || nh3Var3.Z()) && nh3Var3.V()) {
                                M15 -= pl.M(9.0f);
                            }
                            byte b4 = nh3Var3.q4;
                            iz9 iz9Var = b4 != 1 ? b4 != b ? wtb.g1 : wtb.h1 : wtb.f1;
                            hg0.s(nh3Var3.I2, M15, iz9Var);
                            iz9Var.draw(canvas3);
                        }
                    }
                    z4 = z11 ? 1 : 0;
                    if (!nh3Var3.z3) {
                    }
                    if (!qf6.a0) {
                    }
                    wtb.Y0.setAlpha((int) (nh3Var3.y3 * 255.0f));
                    hg0.s(nh3Var3.E3, nh3Var3.D3, wtb.Y0);
                    wtb.Y0.draw(canvas3);
                    float f34222222 = nh3Var3.T3.e;
                    if (nh3Var3.u3) {
                    }
                    nh3Var = nh3Var3;
                    f10 = f16;
                    if (nh3Var.I3) {
                    }
                    if (nh3Var.S1 > 0) {
                    }
                    d5dVar = nh3Var.u0;
                    if (d5dVar != null) {
                    }
                    i15 = i13;
                    r12 = z11;
                    if (i15 != -1) {
                    }
                }
            }
            stbVar3 = stbVar4;
            if (nh3Var3.c1) {
            }
            if (nh3Var3.k1 != 2) {
            }
            i7 = 17;
            if (nh3Var3.k4) {
            }
            z4 = z11 ? 1 : 0;
            if (!nh3Var3.z3) {
            }
            if (!qf6.a0) {
            }
            wtb.Y0.setAlpha((int) (nh3Var3.y3 * 255.0f));
            hg0.s(nh3Var3.E3, nh3Var3.D3, wtb.Y0);
            wtb.Y0.draw(canvas3);
            float f342222222 = nh3Var3.T3.e;
            if (nh3Var3.u3) {
            }
            nh3Var = nh3Var3;
            f10 = f16;
            if (nh3Var.I3) {
            }
            if (nh3Var.S1 > 0) {
            }
            d5dVar = nh3Var.u0;
            if (d5dVar != null) {
            }
            i15 = i13;
            r12 = z11;
            if (i15 != -1) {
            }
        } else {
            nh3Var = this;
            i7 = 17;
            stbVar3 = stbVar2;
            hh3Var4 = hh3Var3;
            tbVar2 = tbVar;
            r12 = 0;
            f10 = 1.0f;
            i8 = 4;
            z4 = false;
            i9 = 0;
        }
        z5 = nh3Var.c2;
        imageReceiver = nh3Var.Z1;
        if (z5) {
            canvas3.save();
            float interpolation2 = hh3Var4.getInterpolation(nh3Var.d2 / 170.0f) + f10;
            canvas3.scale(interpolation2, interpolation2, imageReceiver.r(), imageReceiver.s());
        }
        z6 = nh3Var.y;
        fh3Var = nh3Var.v0;
        if (z6 && (!nh3Var.Q || (tL_forumTopic2 = nh3Var.O) == null || tL_forumTopic2.id != 1 || (q39Var = nh3Var.f2) == null || !q39Var.X || q39Var.Y)) {
            if (!nh3Var.E) {
                ed8 ed8Var = nh3Var.a2;
                if (ed8Var == null) {
                    ed8Var = new ed8();
                    nh3Var.a2 = ed8Var;
                }
                ed8Var.a((int) fh3Var.F.centerX(), (int) fh3Var.F.centerY(), (int) (fh3Var.F.width() / 2.0f));
                canvas3.save();
                canvas3.clipPath(nh3Var.a2);
                imageReceiver.k0(fh3Var.F);
                imageReceiver.g(canvas3);
                canvas3.restore();
            } else if (nh3Var.F) {
                dt3.f(imageReceiver, pl.O(f10) + fh3Var.F.centerX(), fh3Var.F.centerY(), pl.M(48.0f), pl.M(48.0f));
                dt3.a(canvas3, wtb.R0, imageReceiver.r(), imageReceiver.s(), pl.M(48.0f));
                imageReceiver.g(canvas3);
            } else {
                boolean z35 = nh3Var.G;
                fh3Var.r = (z35 || nh3Var.K0 != 0) ? true : r12;
                int i39 = fh3Var.z;
                if (z35) {
                    fh3Var.z = 1;
                }
                ocb.h(nh3Var.I0, canvas3, imageReceiver, fh3Var);
                if (fh3Var.w) {
                    nh3Var.F();
                }
                fh3Var.z = i39;
            }
            if (!nh3Var.P0 && ((((chat = nh3Var.h2) != null && chat.linked_community_id != 0) || ((user = nh3Var.g2) != null && user.linked_community_id != 0)) && !nh3Var.F && nh3Var.O0 && !nh3Var.X())) {
                float centerX2 = fh3Var.F.centerX() + pl.M(20.33f);
                float centerY2 = fh3Var.F.centerY() + pl.M(19.0f);
                rl0Var = nh3Var.E0;
                if (rl0Var == null) {
                    rl0Var = new rl0();
                    nh3Var.E0 = rl0Var;
                }
                dt3.d(rl0Var, centerX2, centerY2, i7);
                canvas3.drawCircle(nh3Var.E0.getBounds().exactCenterX(), nh3Var.E0.getBounds().exactCenterY(), pl.M(8.0f), wtb.l0(wtb.v0(wtb.d6, stbVar3)));
                nh3Var.E0.draw(canvas3);
            }
        }
        if (nh3Var.c2) {
            canvas3.restore();
        }
        if (imageReceiver.R0 && K(canvas)) {
            i9 = 1;
        }
        if (nh3Var.j0 > 0.0f || nh3Var.K0 != 0) {
            nh3Var2 = nh3Var;
        } else {
            boolean W2 = nh3Var.W();
            RectF rectF9 = fh3Var.F;
            int width = (int) (((rectF9.width() + rectF9.left) - nh3Var.P3) - pl.M(5.0f));
            RectF rectF10 = fh3Var.F;
            M(canvas3, W2, (int) ((fh3Var.F.height() + imageReceiver.M0) - pl.M(22.0f)), width, (int) (((rectF10.width() + rectF10.left) - nh3Var.Q3) - pl.M(5.0f)), nh3Var.j0, true);
            nh3Var2 = this;
        }
        if (nh3Var2.D0 != 0.0f) {
            canvas3.restore();
        }
        if (nh3Var2.x1 != 0.0f) {
            canvas3.restore();
        }
        if (z2 && ((nh3Var2.K0 != 0 || (nh3Var2.Q && (tL_forumTopic = nh3Var2.O) != null && tL_forumTopic.id == 1)) && nh3Var2.x1 == 0.0f && nh3Var2.f2 != null)) {
            canvas3.save();
            canvas3.translate(0.0f, (-nh3Var2.F3) - (nh3Var2.n * nh3Var2.j0));
            canvas3.clipRect(0.0f, (f10 - nh3Var2.f2.J) * nh3Var2.getMeasuredHeight(), nh3Var2.getMeasuredWidth(), nh3Var2.getMeasuredHeight());
            nh3Var2.f2.c(canvas3, r12);
            canvas3.restore();
        }
        if (nh3Var2.t2) {
            int M16 = (nh3Var2.u2 || (nh3Var2.K0 != 0 && nh3Var2.n1)) ? r12 : pl.M(nh3Var2.J);
            if (nh3Var2.j0 != f10) {
                int alpha4 = wtb.j0.getAlpha();
                float f47 = nh3Var2.j0;
                if (f47 != 0.0f) {
                    wtb.j0.setAlpha((int) ((f10 - f47) * alpha4));
                }
                i10 = 1;
                float measuredHeight = (nh3Var2.getMeasuredHeight() - 1) - (nh3Var2.n * nh3Var2.j0);
                if (qf6.a0) {
                    canvas.drawLine(0.0f, measuredHeight, nh3Var2.getMeasuredWidth() - M16, measuredHeight, wtb.j0);
                } else {
                    canvas.drawLine(M16, measuredHeight, nh3Var2.getMeasuredWidth(), measuredHeight, wtb.j0);
                }
                f11 = 0.0f;
                if (nh3Var2.j0 != 0.0f) {
                    wtb.j0.setAlpha(alpha4);
                }
                if (nh3Var2.u1 != f11) {
                    if (Build.VERSION.SDK_INT != 24) {
                        canvas.restore();
                    } else {
                        wtb.u0.setColor(wtb.v0(wtb.d6, stbVar3));
                        canvas.drawRect(0.0f, 0.0f, nh3Var2.getMeasuredWidth(), nh3Var2.v1 * nh3Var2.u1, wtb.u0);
                        canvas.drawRect(0.0f, nh3Var2.getMeasuredHeight() - ((int) (nh3Var2.w1 * nh3Var2.u1)), nh3Var2.getMeasuredWidth(), nh3Var2.getMeasuredHeight(), wtb.u0);
                        canvas2 = canvas;
                        if (z19) {
                            float f48 = f10 - f20;
                            int measuredHeight2 = (int) (nh3Var2.getMeasuredHeight() * f48);
                            int u0 = wtb.u0(wtb.d6);
                            GradientDrawable gradientDrawable = nh3Var2.P4;
                            if (gradientDrawable == null) {
                                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, null);
                                nh3Var2.P4 = gradientDrawable;
                            }
                            if (nh3Var2.Q4 != u0) {
                                nh3Var2.Q4 = u0;
                                gradientDrawable.setColors(new int[]{u0, 16777215 & u0});
                            }
                            float a2 = yze.a((f48 - 0.05f) * 10.0f, 0.0f, f10);
                            nh3Var2.P4.setBounds(r12, measuredHeight2, nh3Var2.getMeasuredWidth(), pl.M(6.0f) + measuredHeight2);
                            nh3Var2.P4.setAlpha((int) (a2 * 255.0f));
                            nh3Var2.P4.draw(canvas2);
                            canvas2.restore();
                        }
                        z7 = nh3Var2.z3;
                        if (!z7 || nh3Var2.y3 != 0.0f) {
                            float f3522222 = nh3Var2.y3;
                            if (z7) {
                                f12 = 0.0f;
                                if (f3522222 > 0.0f) {
                                    float f49 = f3522222 - 0.09411765f;
                                    nh3Var2.y3 = f49;
                                    if (f49 < 0.0f) {
                                        nh3Var2.y3 = 0.0f;
                                    }
                                    i9 = i10;
                                }
                                z8 = nh3Var2.n1;
                                float f50 = nh3Var2.E1;
                                if (!z8) {
                                    if (f50 > f12) {
                                        float f51 = f50 - 0.069565214f;
                                        nh3Var2.E1 = f51;
                                        if (f51 < f12) {
                                            nh3Var2.E1 = f12;
                                            f51 = 0.0f;
                                        }
                                        pc0 pc0Var = nh3Var2.b2;
                                        if (pc0Var.n == 2) {
                                            pc0Var.o = k63.h.getInterpolation(f51);
                                        }
                                        i9 = i10;
                                    }
                                    if (nh3Var2.c2) {
                                        float f52 = nh3Var2.d2 + 16.0f;
                                        nh3Var2.d2 = f52;
                                        if (f52 >= 170.0f) {
                                            nh3Var2.d2 = 170.0f;
                                            nh3Var2.c2 = r12;
                                        }
                                        i9 = i10;
                                    }
                                    z9 = nh3Var2.B1;
                                    float f53 = nh3Var2.D1;
                                    if (z9) {
                                        if (f53 == 1.0f) {
                                            nh3Var2.D1 = 0.0f;
                                            i9 = i10;
                                        }
                                        float f54 = nh3Var2.C1;
                                        if (f54 > 0.0f) {
                                            float f55 = f54 - 0.053333335f;
                                            nh3Var2.C1 = f55;
                                            if (f55 < 0.0f) {
                                                nh3Var2.C1 = 0.0f;
                                            }
                                        }
                                        i10 = i9;
                                    } else {
                                        if (f53 < 1.0f) {
                                            float f56 = f53 + 0.09411765f;
                                            nh3Var2.D1 = f56;
                                            if (f56 > 1.0f) {
                                                nh3Var2.D1 = 1.0f;
                                                i9 = i10;
                                            }
                                        }
                                        float f57 = nh3Var2.C1;
                                        if (f57 < 1.0f) {
                                            float f58 = f57 + 0.053333335f;
                                            nh3Var2.C1 = f58;
                                            if (f58 > 1.0f) {
                                                nh3Var2.C1 = 1.0f;
                                            }
                                        }
                                        i10 = i9;
                                    }
                                    tbVar2.setVisibility(!z4 ? r12 : i8);
                                    if (i10 == 0) {
                                        nh3Var2.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                if (f50 < 1.0f) {
                                    float f59 = f50 + 0.069565214f;
                                    nh3Var2.E1 = f59;
                                    if (f59 > 1.0f) {
                                        nh3Var2.E1 = 1.0f;
                                        f59 = 1.0f;
                                    }
                                    pc0 pc0Var2 = nh3Var2.b2;
                                    if (pc0Var2.n == 2) {
                                        pc0Var2.o = k63.h.getInterpolation(f59);
                                    }
                                    i9 = i10;
                                }
                                if (nh3Var2.c2) {
                                }
                                z9 = nh3Var2.B1;
                                float f532 = nh3Var2.D1;
                                if (z9) {
                                }
                                tbVar2.setVisibility(!z4 ? r12 : i8);
                                if (i10 == 0) {
                                }
                            } else if (f3522222 < 1.0f) {
                                float f60 = f3522222 + 0.09411765f;
                                nh3Var2.y3 = f60;
                                if (f60 > 1.0f) {
                                    nh3Var2.y3 = 1.0f;
                                }
                                i9 = i10;
                            }
                        }
                        f12 = 0.0f;
                        z8 = nh3Var2.n1;
                        float f502 = nh3Var2.E1;
                        if (!z8) {
                        }
                    }
                }
                canvas2 = canvas;
                if (z19) {
                }
                z7 = nh3Var2.z3;
                if (!z7) {
                }
                float f35222222 = nh3Var2.y3;
                if (z7) {
                }
            }
        }
        f11 = 0.0f;
        i10 = 1;
        if (nh3Var2.u1 != f11) {
        }
        canvas2 = canvas;
        if (z19) {
        }
        z7 = nh3Var2.z3;
        if (!z7) {
        }
        float f352222222 = nh3Var2.y3;
        if (z7) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        q39 q39Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (Y() && (q39Var = this.f2) != null && mka.l1 && q39Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!Y() && this.E4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_chat_preview, qf6.M0(2131754936, null)));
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
            tbVar.layout(0, 0, pl.M(22.0f), pl.M(22.0f));
        }
        if (this.r2 != null) {
            byte b = this.J;
            boolean z2 = this.s2;
            int M2 = pl.M(b - ((z2 || mka.k1) ? (byte) 29 : (byte) 27));
            if (this.l0) {
                i5 = pl.M(8.0f);
                M = (getMeasuredHeight() - this.r2.getMeasuredHeight()) >> 1;
            } else {
                if (qf6.a0) {
                    M2 = (i3 - i) - M2;
                }
                int i6 = M2;
                M = pl.M(this.V + ((z2 || mka.k1) ? 6 : 0));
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
                y();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        tb tbVar = this.n4;
        if (tbVar != null) {
            tbVar.measure(View.MeasureSpec.makeMeasureSpec(pl.M(22.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(22.0f), TLObject.FLAG_30));
        }
        za zaVar = this.r2;
        if (zaVar != null) {
            zaVar.measure(View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), TLObject.FLAG_30));
        }
        if (this.Q) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.s2;
            setMeasuredDimension(size, pl.M(((z || mka.k1) ? this.L : this.K) + ((!V() || ((z || mka.k1) && !Z())) ? (byte) 0 : Z() ? this.N : this.M)) + (this.t2 ? 1 : 0));
            this.R = false;
            if (this.Q && !V()) {
                y();
                if (this.S) {
                    this.R = true;
                    y();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), I());
        this.v1 = 0;
        this.w1 = getMeasuredHeight();
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        u87 captionMessage;
        TLRPC.User X1;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.M0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.K0 == 1) {
            sb.append(qf6.M0(2131754121, null));
            sb.append(". ");
        } else {
            if (this.i2 != null) {
                sb.append(qf6.M0(2131754772, null));
                sb.append(". ");
            }
            if (!this.Q || this.O == null) {
                TLRPC.User user = this.g2;
                if (user != null) {
                    if (mhc.B(user)) {
                        sb.append(qf6.M0(2131745978, null));
                    } else if (mhc.u(this.g2)) {
                        sb.append(qf6.M0(2131754237, null));
                    } else {
                        if (this.g2.bot) {
                            sb.append(qf6.M0(2131753141, null));
                            sb.append(". ");
                        }
                        TLRPC.User user2 = this.g2;
                        if (user2.self) {
                            sb.append(qf6.M0(2131745614, null));
                        } else {
                            sb.append(jx2.m(0, user2.first_name, user2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    TLRPC.Chat chat = this.h2;
                    if (chat != null) {
                        if (chat.broadcast) {
                            sb.append(qf6.M0(2131754900, null));
                        } else {
                            sb.append(qf6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.h2.title);
                        sb.append(". ");
                    }
                }
            } else {
                sb.append(qf6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.O.title);
                sb.append(". ");
            }
        }
        if (this.k4) {
            sb.append(qf6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.a1) {
            sb.append(qf6.M0(2131754824, null));
            sb.append(". ");
        }
        if (a0()) {
            sb.append(qf6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.T0;
        if (i > 0) {
            sb.append(qf6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.V0;
        if (i2 > 0) {
            sb.append(qf6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.W0 > 0) {
            sb.append(qf6.M0(2131754836, null));
            sb.append(". ");
        }
        u87 u87Var = this.g1;
        if (u87Var == null || this.K0 != 0) {
            accessibilityEvent.setContentDescription(sb);
            setContentDescription(sb);
            return;
        }
        int i3 = this.S0;
        if (i3 == 0) {
            i3 = u87Var.k.date;
        }
        String s = qf6.s(i3, true);
        if (this.g1.O3()) {
            sb.append(qf6.a0("AccDescrSentDate", null, 2131754760, s));
        } else {
            sb.append(qf6.a0("AccDescrReceivedDate", null, 2131754784, s));
        }
        sb.append(". ");
        if (this.h2 != null && !this.g1.O3() && this.g1.q3() && this.g1.k.action == null && (X1 = ah7.s1(this.G0).X1(Long.valueOf(this.g1.k.from_id.user_id))) != null) {
            sb.append(jx2.m(0, X1.first_name, X1.last_name));
            sb.append(". ");
        }
        if (this.i2 == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.g1.v);
            if (!this.g1.G3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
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
            jh3 jh3Var = this.e0;
            if (jh3Var == null || jh3Var.l()) {
                if (this.F1) {
                    boolean contains = this.I1.contains(motionEvent.getX(), motionEvent.getY());
                    int action = motionEvent.getAction();
                    u51 u51Var = this.G1;
                    if (action == 0 || motionEvent.getAction() == 2) {
                        u51Var.c(contains);
                    } else {
                        if (u51Var.i && motionEvent.getAction() == 1) {
                            xl3 xl3Var = this.L1;
                            if (xl3Var != null) {
                                xl3Var.a(this.g2);
                            }
                            u51Var.c(false);
                            return true;
                        }
                        if (u51Var.i && motionEvent.getAction() == 3) {
                            u51Var.c(false);
                            return true;
                        }
                    }
                }
                if (this.g0) {
                    ac1 ac1Var = this.d0;
                    if (ac1Var != null) {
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
        sl3 sl3Var;
        if (i != R.id.acc_action_chat_preview || (sl3Var = this.E4) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        sl3Var.c5(this);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (getParent() != null && getParent().isLayoutRequested()) {
            getParent().requestLayout();
        }
        super.requestLayout();
    }

    public void setArchivedPullAnimation(q39 q39Var) {
        this.f2 = q39Var;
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
        y();
        requestLayout();
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.J0 = str;
    }

    public void setDialog(ih3 ih3Var) {
        this.H0 = ih3Var;
        this.m1 = 0;
        k0(0, true);
        C();
        A();
        z();
        F();
    }

    public void setDialogCellDelegate(jh3 jh3Var) {
        this.e0 = jh3Var;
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
            this.J1 = new nqb(qf6.M0(2131752996, null), 14.0f, pl.o());
        }
        this.F1 = z;
        this.G1.c(false);
    }

    public void setPinForced(boolean z) {
        this.C3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            y();
        }
        invalidate();
    }

    public void setPreloader(am3 am3Var) {
        this.t4 = am3Var;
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
        l79 l79Var = this.z1;
        if (l79Var != null && f == 0.0f) {
            l79Var.P(true, 0.0f);
            this.A1 = false;
            this.n1 = mka.l1;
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
            if (z != z2 && this.n1 == mka.l1) {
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

    @Override // ptb
    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.I0 == 0 && this.H0 == null) {
                    return;
                }
                k0(0, true);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final CharSequence x(CharSequence charSequence) {
        if (this.S1 <= 0) {
            return charSequence;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.insert(0, (CharSequence) " ");
        valueOf.setSpan(new lh3(pl.M(((this.M4 + 2) * this.S1) + 3)), 0, 1, 33);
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
    
        if (u87.P2(r51.g1.k.rich_message.blocks.get(0)) != false) goto L773;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1806:0x0b3a, code lost:
    
        if (oe2.n0(r51.h2) == false) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1808:0x0b42, code lost:
    
        if (lr4.l(r51.g1) != false) goto L574;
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
    
        if (oe2.g(r51.G0, r51.h2) != false) goto L1756;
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
    
        ve4.f(r0);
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
    /* JADX WARN: Type inference failed for: r51v0, types: [android.view.View, nh3] */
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
    public void y() {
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
        u87 u87Var;
        String str5;
        CharSequence charSequence7;
        CharSequence charSequence8;
        CharSequence L2;
        CharSequence charSequence9;
        char c2;
        String str6;
        CharSequence charSequence10;
        boolean V;
        char c3;
        int i5;
        String G;
        CharSequence charSequence11;
        u87 u87Var2;
        TLRPC.Message message;
        String str7;
        int i6;
        CharSequence l;
        CharSequence charSequence12;
        CharSequence x1;
        br4 br4Var;
        TLRPC.User user;
        u87 u87Var3;
        TLRPC.User user2;
        CharSequence charSequence13;
        CharSequence P;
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
        u87 u87Var4;
        boolean z7;
        String str14;
        String str15;
        ah7 s1;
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
        u87 u87Var5;
        TLRPC.Message message2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        u87 u87Var6;
        int i9;
        int i10;
        int x;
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
        d5d d5dVar;
        float f7;
        boolean z12;
        int max;
        boolean Z2;
        int M4;
        int i14;
        ImageReceiver[] imageReceiverArr2;
        u87 u87Var7;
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
        CharSequence x12;
        u87 u87Var8;
        d5d d5dVar2;
        float f8;
        int M5;
        int M6;
        d5d d5dVar3;
        int M7;
        StaticLayout staticLayout3;
        CharSequence x13;
        boolean z14;
        CharSequence charSequence24;
        String str26;
        SpannableStringBuilder R;
        if (this.k0) {
            return;
        }
        if (this.O0 && !this.J4.a() && this.K0 == 0 && this.L0 == 0 && this.i2 == null) {
            return;
        }
        if (!this.s2) {
            boolean z15 = mka.a;
        }
        wtb.A0[0].setTextSize(pl.M(17.0f));
        wtb.B0[0].setTextSize(pl.M(17.0f));
        wtb.E0[0].setTextSize(pl.M(16.0f));
        wtb.G0[0].setTextSize(pl.M(16.0f));
        boolean z16 = true;
        wtb.A0[1].setTextSize(pl.M(16.0f));
        wtb.B0[1].setTextSize(pl.M(16.0f));
        wtb.E0[1].setTextSize(pl.M(15.0f));
        wtb.G0[1].setTextSize(pl.M(15.0f));
        TextPaint textPaint = wtb.E0[1];
        int v0 = wtb.v0(wtb.i9, this.K4);
        textPaint.linkColor = v0;
        textPaint.setColor(v0);
        this.F0 = true;
        this.M4 = (byte) 18;
        this.N0 = 0;
        String str27 = null;
        CharSequence C1 = (Z() || !(this.O0 || this.Q)) ? null : ah7.s1(this.G0).C1(this.I0, getTopicId(), true);
        this.b0 = wtb.E0[this.F0 ? 1 : 0];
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
        boolean z17 = (mhc.D(this.g2) || this.v2) ? false : true;
        this.k2 = -1;
        if (!Z()) {
            this.i3 = null;
        }
        setOpenBotButton(false);
        if ((this.s2 || mka.k1) && this.K0 == 0 && !Z() && !V()) {
            this.a0 = false;
            i = 2;
        } else {
            this.a0 = true;
            i = 1;
        }
        u87 u87Var9 = this.g1;
        if (u87Var9 != null) {
            u87Var9.h6(false);
        }
        u87 u87Var10 = this.g1;
        CharSequence charSequence25 = u87Var10 != null ? u87Var10.v : null;
        if (charSequence25 instanceof Spannable) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence25);
            f2 = 16.0f;
            f = 17.0f;
            for (hec hecVar : (hec[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hec.class)) {
                spannableStringBuilder.removeSpan(hecVar);
            }
            for (gec gecVar : (gec[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gec.class)) {
                spannableStringBuilder.removeSpan(gecVar);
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
        ih3 ih3Var = this.H0;
        boolean z18 = z;
        if (ih3Var != null) {
            if (ih3Var.g == 2) {
                this.H2 = true;
                if (this.s2 || mka.k1) {
                    this.L2 = pl.M(12.5f);
                    if (qf6.a0) {
                        this.K2 = (getMeasuredWidth() - pl.M(this.J + 6)) - wtb.Z0.getIntrinsicWidth();
                        this.y2 = pl.M(22.0f);
                    } else {
                        this.K2 = pl.M(this.J + 6);
                        this.y2 = wtb.Z0.getIntrinsicWidth() + pl.M(this.J + 10);
                    }
                } else {
                    this.L2 = pl.M(16.5f);
                    if (qf6.a0) {
                        this.K2 = (getMeasuredWidth() - pl.M(this.J + 4)) - wtb.Z0.getIntrinsicWidth();
                        this.y2 = pl.M(18.0f);
                    } else {
                        this.K2 = pl.M(this.J + 4);
                        this.y2 = wtb.Z0.getIntrinsicWidth() + pl.M(this.J + 8);
                    }
                }
            } else {
                this.k4 = !this.o1 && ih3Var.i;
                if (this.s2 || mka.k1) {
                    if (qf6.a0) {
                        this.y2 = pl.M(22.0f);
                    } else {
                        this.y2 = pl.M(this.J + 6);
                    }
                } else if (qf6.a0) {
                    this.y2 = pl.M(18.0f);
                } else {
                    this.y2 = pl.M(this.J + 4);
                }
            }
            ih3 ih3Var2 = this.H0;
            if (ih3Var2.g == 1) {
                L0 = qf6.L0(2131750456);
                ih3 ih3Var3 = this.H0;
                if (ih3Var3.j) {
                    this.b0 = wtb.G0[this.F0 ? 1 : 0];
                    R = R(i, this.g1.v, null);
                    R.setSpan(new br4(wtb.o9, this.K4), 0, R.length(), 33);
                } else {
                    String str28 = ih3Var3.b;
                    if (str28.length() > 150) {
                        str28 = str28.substring(0, es7.f2);
                    }
                    R = (this.s2 || mka.k1) ? R(i, str28, L0) : R(i, str28.replace('\n', ' '), L0);
                }
                CharSequence l2 = tx3.l(R, wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                z14 = false;
                charSequence24 = l2;
            } else {
                String str29 = ih3Var2.b;
                if (ih3Var2.j) {
                    this.b0 = wtb.G0[this.F0 ? 1 : 0];
                }
                z14 = true;
                L0 = null;
                charSequence24 = str29;
            }
            c = '\n';
            str16 = qf6.e1(this.H0.h);
            byte b3 = this.H0.d;
            if (b3 != 0) {
                this.H3 = true;
                str26 = String.format("%d", Integer.valueOf(b3));
            } else {
                this.H3 = false;
                str26 = null;
            }
            ih3 ih3Var4 = this.H0;
            int i16 = ih3Var4.k;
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
            charSequence16 = ih3Var4.a;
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
            if (this.s2 || mka.k1) {
                if (qf6.a0) {
                    this.y2 = pl.M(22.0f);
                } else {
                    this.y2 = pl.M(this.J + 6);
                }
            } else if (qf6.a0) {
                this.y2 = pl.M(18.0f);
            } else {
                this.y2 = pl.M(this.J + 4);
            }
            TLRPC.EncryptedChat encryptedChat = this.i2;
            int i17 = this.K0;
            if (encryptedChat != null) {
                if (i17 == 0) {
                    this.H2 = true;
                    if (this.s2 || mka.k1) {
                        this.L2 = pl.M(12.5f);
                        if (qf6.a0) {
                            this.K2 = (getMeasuredWidth() - pl.M(this.J + 6)) - wtb.Z0.getIntrinsicWidth();
                            this.y2 = pl.M(22.0f);
                        } else {
                            this.K2 = pl.M(this.J + 6);
                            this.y2 = wtb.Z0.getIntrinsicWidth() + pl.M(this.J + 10);
                        }
                    } else {
                        this.L2 = pl.M(16.5f);
                        if (qf6.a0) {
                            this.K2 = (getMeasuredWidth() - pl.M(this.J + 4)) - wtb.Z0.getIntrinsicWidth();
                            this.y2 = pl.M(18.0f);
                        } else {
                            this.K2 = pl.M(this.J + 4);
                            this.y2 = wtb.Z0.getIntrinsicWidth() + pl.M(this.J + 8);
                        }
                    }
                }
            } else if (i17 == 0 && !this.Q) {
                TLRPC.Chat chat3 = this.h2;
                if (chat3 != null) {
                    long c4 = vh3.c(chat3);
                    TLRPC.Chat chat4 = this.h2;
                    if (chat4.scam) {
                        this.q4 = (byte) 1;
                        wtb.f1.a();
                    } else if (chat4.fake) {
                        this.q4 = (byte) 2;
                        wtb.g1.a();
                    } else if (vh3.f(chat4.emoji_status) != 0) {
                        this.m4 = true;
                        this.E2 = true;
                        cm cmVar = this.o4;
                        cmVar.a = qf6.a0;
                        cmVar.j(vh3.f(this.h2.emoji_status), false);
                        this.o4.m(vh3.A(this.h2.emoji_status), false);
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
                        j = vh3.c(user3);
                        TLRPC.User user4 = this.g2;
                        if (user4.scam) {
                            this.q4 = (byte) 1;
                            wtb.f1.a();
                        } else if (user4.fake) {
                            this.q4 = (byte) 2;
                            wtb.g1.a();
                        } else {
                            if (this.i2 == null) {
                                charSequence = charSequence25;
                                if (vh3.B(this.I0)) {
                                    str = "%d";
                                } else {
                                    str = "%d";
                                    if (ah7.s1(this.G0).r2(this.g2.id)) {
                                        this.q4 = (byte) 3;
                                        wtb.h1.a();
                                        if (this.q4 != 3) {
                                            ah7.s1(this.G0);
                                            if (ah7.F2(this.g2)) {
                                                long j2 = ygc.h(this.G0).n;
                                                long j3 = this.g2.id;
                                                if (j2 != j3 && j3 != 0) {
                                                    z2 = true;
                                                    this.m4 = z2;
                                                    if (z2) {
                                                        Long i18 = mhc.i(this.g2);
                                                        cm cmVar2 = this.o4;
                                                        cmVar2.a = qf6.a0;
                                                        if (i18 != null) {
                                                            this.E2 = true;
                                                            cmVar2.j(i18.longValue(), false);
                                                            this.o4.m(vh3.A(this.g2.emoji_status), false);
                                                        } else {
                                                            this.E2 = true;
                                                            cmVar2.g(hq8.d().e, false);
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
                            this.l4 = (z20 || mhc.D(this.g2) || this.g2.bot_verification_icon == 0) ? false : true;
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
                if (i2 == 0 && (u87Var6 = this.g1) != null) {
                    i2 = u87Var6.k.date;
                }
                if (!this.Q) {
                    boolean z21 = iw6.d0(this.G0).U(this.I0, (long) getTopicId()) != null;
                    this.l2 = z21;
                    TLRPC.DraftMessage T = !z21 ? iw6.d0(this.G0).T(this.I0, getTopicId()) : null;
                    this.m2 = T;
                    if (T != null && TextUtils.isEmpty(T.message)) {
                        this.m2 = null;
                    }
                } else if (this.O0 || this.t0) {
                    boolean z22 = iw6.d0(this.G0).U(this.I0, (long) getTopicId()) != null;
                    this.l2 = z22;
                    this.m2 = !z22 ? iw6.d0(this.G0).T(this.I0, 0L) : null;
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
                                    L0 = oe2.p0(this.h2) ? null : pl.V(getMessageNameString());
                                    if (oe2.p0(this.h2)) {
                                        if (i == 1) {
                                            i = 2;
                                        }
                                        L0 = null;
                                        if (i == 3) {
                                            i = 4;
                                        }
                                    }
                                    charSequence5 = S();
                                    u87 u87Var11 = this.g1;
                                    String U = this.g1 != null ? U(i, L0, u87Var11 != null ? ah7.s1(u87Var11.K1).E1(this.g1.k.restriction_reason) : null, true) : "";
                                    String str30 = U;
                                    if (this.f0) {
                                        int length = U.length();
                                        str30 = U;
                                        str30 = U;
                                        if (length >= 0 && L0 != null) {
                                            ?? valueOf = SpannableStringBuilder.valueOf(U);
                                            valueOf.setSpan(new br4(wtb.X8, this.K4), 0, Math.min(valueOf.length(), L0.length() + 1), 0);
                                            str30 = valueOf;
                                        }
                                    }
                                    this.b0 = wtb.E0[this.F0 ? 1 : 0];
                                    str3 = null;
                                    z5 = z18;
                                    charSequence4 = "";
                                    i4 = -1;
                                    str27 = str30;
                                } else if (TextUtils.isEmpty(this.J0)) {
                                    if (C1 != null) {
                                        this.j2 = C1;
                                        int intValue = ah7.s1(this.G0).D1(this.I0, getTopicId()).intValue();
                                        this.k2 = intValue;
                                        w7b t0 = wtb.t0(intValue);
                                        int M8 = t0 != null ? pl.M(3.0f) + t0.getIntrinsicWidth() : 0;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        CharSequence replace = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
                                        i3 = this.k2 == 5 ? replace.toString().indexOf("**oo**") : -1;
                                        if (i3 >= 0) {
                                            spannableStringBuilder2.append(replace).setSpan(new lh3(wtb.t0(this.k2).getIntrinsicWidth()), i3, i3 + 6, 0);
                                        } else {
                                            spannableStringBuilder2.append((CharSequence) " ").append(replace).setSpan(new lh3(M8), 0, 1, 0);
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
                                        L0 = qf6.L0(2131751299);
                                        TLRPC.DraftMessage draftMessage4 = this.m2;
                                        if (draftMessage4 == null || !TextUtils.isEmpty(draftMessage4.message) || this.m2.rich_message != null) {
                                            TLRPC.DraftMessage draftMessage5 = this.m2;
                                            if (draftMessage5 != null && (richMessage = draftMessage5.rich_message) != null) {
                                                charSequence3 = u87.e0(richMessage, es7.f2);
                                            } else if (this.l2) {
                                                charSequence3 = qf6.L0(2131753967);
                                            } else if (draftMessage5 != null) {
                                                String str31 = draftMessage5.message;
                                                int length2 = str31.length();
                                                charSequence3 = str31;
                                                if (length2 > 150) {
                                                    charSequence3 = str31.subSequence(0, es7.f2);
                                                }
                                            } else {
                                                charSequence3 = "";
                                            }
                                            SpannableString spannableString = new SpannableString(charSequence3);
                                            TLRPC.DraftMessage draftMessage6 = this.m2;
                                            if (draftMessage6 != null) {
                                                iw6.i(draftMessage6, spannableString);
                                                TLRPC.DraftMessage draftMessage7 = this.m2;
                                                if (draftMessage7 != null && (arrayList = draftMessage7.entities) != null) {
                                                    TextPaint textPaint2 = this.b0;
                                                    iw6.a(textPaint2 == null ? null : textPaint2.getFontMetricsInt(), spannableString, arrayList);
                                                }
                                            } else if (this.l2) {
                                                spannableString.setSpan(new br4(wtb.p9, this.K4), 0, spannableString.length(), 33);
                                            }
                                            SpannableStringBuilder R2 = R(i, pl.L2(spannableString), L0);
                                            if ((this.s2 || mka.k1) && !V()) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                                R2.setSpan(new br4(wtb.j9, this.K4), 0, L0.length() + 1, 33);
                                            }
                                            charSequence6 = tx3.l(R2, wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), z4);
                                        } else if ((this.s2 || mka.k1) && !V()) {
                                            charSequence4 = charSequence2;
                                            i4 = i3;
                                            z5 = z18;
                                            charSequence5 = "";
                                            str27 = null;
                                            z16 = false;
                                        } else {
                                            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(L0);
                                            valueOf2.setSpan(new br4(wtb.j9, this.K4), 0, L0.length(), 33);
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
                                            this.b0 = wtb.G0[this.F0 ? 1 : 0];
                                            Z = qf6.L0(2131749040);
                                        } else {
                                            u87 u87Var12 = this.g1;
                                            if (u87Var12 != null) {
                                                String E1 = ah7.s1(u87Var12.K1).E1(this.g1.k.restriction_reason);
                                                long a1 = this.g1.a1();
                                                boolean D = vh3.D(a1);
                                                str3 = null;
                                                int i19 = this.G0;
                                                if (D) {
                                                    ah7.s1(i19).X1(Long.valueOf(a1));
                                                    M0 = null;
                                                } else {
                                                    M0 = ah7.s1(i19).M0(Long.valueOf(-a1));
                                                }
                                                this.M3 = true;
                                                if (this.k1 == 0 && this.I0 > 0 && this.g1.P3() && (tL_messageReactions = this.g1.k.reactions) != null && (arrayList2 = tL_messageReactions.recent_reactions) != null && !arrayList2.isEmpty() && this.W0 > 0) {
                                                    TLRPC.MessagePeerReaction messagePeerReaction = this.g1.k.reactions.recent_reactions.get(0);
                                                    if (messagePeerReaction.unread) {
                                                        long j4 = messagePeerReaction.peer_id.user_id;
                                                        if (j4 != 0) {
                                                            chat2 = M0;
                                                            if (j4 != ygc.h(this.G0).n) {
                                                                ga9 d = ga9.d(messagePeerReaction.reaction);
                                                                this.b0 = wtb.G0[this.F0 ? 1 : 0];
                                                                String str32 = d.f;
                                                                z6 = true;
                                                                if (str32 != null) {
                                                                    str4 = qf6.Z(2131746117, str32);
                                                                } else {
                                                                    String Z3 = qf6.Z(2131746117, "**reaction**");
                                                                    int indexOf = Z3.indexOf("**reaction**");
                                                                    ?? spannableStringBuilder3 = new SpannableStringBuilder(Z3.replace("**reaction**", "d"));
                                                                    long j5 = d.g;
                                                                    TextPaint textPaint3 = this.b0;
                                                                    spannableStringBuilder3.setSpan(new pm(j5, textPaint3 == null ? null : textPaint3.getFontMetricsInt()), indexOf, indexOf + 1, 0);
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
                                                                            if (oe2.T(chat5)) {
                                                                                TLRPC.Chat chat6 = this.h2;
                                                                                if (!chat6.megagroup) {
                                                                                    int i21 = chat6.participants_count;
                                                                                    str11 = i21 != 0 ? qf6.I(i21, "Subscribers") : !oe2.t0(chat6) ? qf6.L0(2131752291).toLowerCase() : qf6.L0(2131752280).toLowerCase();
                                                                                }
                                                                            }
                                                                            TLRPC.Chat chat7 = this.h2;
                                                                            int i22 = chat7.participants_count;
                                                                            str11 = i22 != 0 ? qf6.I(i22, "Members") : chat7.has_geo ? qf6.L0(2131748385) : !oe2.t0(chat7) ? qf6.L0(2131748384).toLowerCase() : qf6.L0(2131748381).toLowerCase();
                                                                        } else {
                                                                            str11 = "";
                                                                        }
                                                                        this.M3 = false;
                                                                        str9 = str11;
                                                                    } else if (i20 == 3 && mhc.D(this.g2)) {
                                                                        sl3 sl3Var = this.E4;
                                                                        str9 = qf6.L0((sl3Var == null || !sl3Var.P0) ? 2131745609 : 2131745608);
                                                                    } else {
                                                                        boolean z23 = this.s2;
                                                                        if (!z23 && !mka.k1 && this.L0 != 0) {
                                                                            P = Q();
                                                                        } else if (z23 || mka.k1 || this.K0 == 0) {
                                                                            u87 u87Var13 = this.g1;
                                                                            if (!(u87Var13.k instanceof TLRPC.TL_messageService) || (u87.E4(u87Var13) && !(this.g1.k.action instanceof TLRPC.TL_messageActionTopicCreate))) {
                                                                                this.W = true;
                                                                                l0();
                                                                                String V3 = (this.s0 || (user2 = this.g2) == null || !user2.self || this.g1.P3()) ? null : pl.V(getMessageNameString());
                                                                                if ((!this.s0 || (user = this.g2) == null || user.self || (u87Var3 = this.g1) == null || !u87Var3.P3()) && V3 == null && ((u87Var = this.g1) == null || (message = u87Var.k) == null || message.guestchat_via_from == null)) {
                                                                                    TLRPC.Chat chat8 = this.h2;
                                                                                    if (chat8 != null) {
                                                                                        long j6 = chat8.id;
                                                                                        if (j6 > 0) {
                                                                                            str5 = "d ";
                                                                                            if (chat2 != null) {
                                                                                            }
                                                                                            if (oe2.T(chat8)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str5 = "d ";
                                                                                    TLRPC.User user5 = this.g2;
                                                                                    if (user5 == null || user5.id != 489000 || (u87Var2 = this.g1) == null || u87Var2.X0() == null) {
                                                                                        boolean isEmpty = TextUtils.isEmpty(E1);
                                                                                        CharSequence charSequence27 = E1;
                                                                                        if (isEmpty) {
                                                                                            boolean E4 = u87.E4(this.g1);
                                                                                            u87 u87Var14 = this.g1;
                                                                                            if (E4) {
                                                                                                CharSequence charSequence28 = u87Var14.w;
                                                                                                if (charSequence28 != null) {
                                                                                                    charSequence11 = charSequence28;
                                                                                                    if (u87Var14.k.action instanceof TLRPC.TL_messageActionTopicCreate) {
                                                                                                        charSequence11 = charSequence28;
                                                                                                    }
                                                                                                    charSequence27 = charSequence11;
                                                                                                    if (u87Var14.i2[0] instanceof ir4) {
                                                                                                        TLRPC.TL_forumTopic f9 = ah7.s1(this.G0).j4.f(-this.g1.A0(), u87.b2(this.G0, this.g1.k, true));
                                                                                                        charSequence27 = charSequence11;
                                                                                                        if (f9 != null) {
                                                                                                            ((ir4) this.g1.i2[0]).b(f9.icon_color);
                                                                                                            charSequence27 = charSequence11;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                charSequence11 = u87Var14.v;
                                                                                                charSequence27 = charSequence11;
                                                                                                if (u87Var14.i2[0] instanceof ir4) {
                                                                                                }
                                                                                            } else {
                                                                                                TLRPC.MessageMedia messageMedia = u87Var14.k.media;
                                                                                                if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                                                                                    charSequence27 = qf6.L0(2131753932);
                                                                                                } else {
                                                                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                                                                        TLRPC.Document document = messageMedia.document;
                                                                                                        if (((document instanceof TLRPC.TL_documentEmpty) || document == null) && messageMedia.ttl_seconds != 0) {
                                                                                                            charSequence27 = messageMedia.voice ? qf6.L0(2131753914) : messageMedia.round ? qf6.L0(2131753925) : qf6.L0(2131753917);
                                                                                                        }
                                                                                                    }
                                                                                                    String str33 = "🎧 ";
                                                                                                    if (getCaptionMessage() == null || (this.g1.k.media instanceof TLRPC.TL_messageMediaPoll)) {
                                                                                                        u87 u87Var15 = this.g1;
                                                                                                        TLRPC.Message message3 = u87Var15.k;
                                                                                                        TLRPC.MessageMedia messageMedia2 = message3.media;
                                                                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPaidMedia) {
                                                                                                            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia2).extended_media.size();
                                                                                                            if (this.T1) {
                                                                                                                i5 = 1;
                                                                                                                c3 = 0;
                                                                                                                G = size > 1 ? qf6.G(size, "Media", new Object[0]) : qf6.L0(2131753918);
                                                                                                            } else {
                                                                                                                c3 = 0;
                                                                                                                i5 = 1;
                                                                                                                G = size > 1 ? qf6.G(size, "Photos", new Object[0]) : qf6.L0(2131753933);
                                                                                                            }
                                                                                                            Object[] objArr = new Object[i5];
                                                                                                            objArr[c3] = G;
                                                                                                            SpannableStringBuilder T0 = f5b.T0(qf6.Z(2131753934, objArr));
                                                                                                            this.b0 = wtb.G0[this.F0 ? 1 : 0];
                                                                                                            charSequence27 = T0;
                                                                                                        } else if (this.S1 > 1) {
                                                                                                            boolean z24 = this.T1;
                                                                                                            ArrayList arrayList3 = this.h1;
                                                                                                            String G2 = z24 ? qf6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]) : qf6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
                                                                                                            this.b0 = wtb.G0[this.F0 ? 1 : 0];
                                                                                                            charSequence27 = G2;
                                                                                                        } else {
                                                                                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                                                                                                                TLRPC.MessageFwdHeader messageFwdHeader = message3.fwd_from;
                                                                                                                if (messageFwdHeader != null) {
                                                                                                                    TLRPC.Peer peer = messageFwdHeader.from_id;
                                                                                                                    if (peer instanceof TLRPC.TL_peerChannel) {
                                                                                                                        V = oe2.U(this.G0, peer.channel_id);
                                                                                                                        charSequence10 = qf6.L0(!V ? 2131753467 : 2131753461);
                                                                                                                    }
                                                                                                                }
                                                                                                                V = oe2.V(this.h2);
                                                                                                                charSequence10 = qf6.L0(!V ? 2131753467 : 2131753461);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                                                                                                charSequence10 = qf6.L0(2131753377);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                                                                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                                                                                                                if (tL_textWithEntities2 == null || tL_textWithEntities2.entities == null) {
                                                                                                                    charSequence10 = uh3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities2.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaPoll.poll.question;
                                                                                                                    iw6.h(tL_textWithEntities3.entities, tL_textWithEntities3.text, spannableString2, -1);
                                                                                                                    iw6.a(wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString2, tL_messageMediaPoll.poll.question.entities);
                                                                                                                    charSequence10 = uh3.a(R.drawable.dialog_media_poll_20, spannableString2, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                                                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                                                                                                                if (tL_textWithEntities4 == null || tL_textWithEntities4.entities == null) {
                                                                                                                    charSequence10 = uh3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities4.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_messageMediaToDo.todo.title;
                                                                                                                    iw6.h(tL_textWithEntities5.entities, tL_textWithEntities5.text, spannableString3, -1);
                                                                                                                    iw6.a(wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString3, tL_messageMediaToDo.todo.title.entities);
                                                                                                                    charSequence10 = uh3.a(R.drawable.dialog_media_checklist_20, spannableString3, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                                                                                charSequence10 = uh3.a(R.drawable.dialog_media_game_20, messageMedia2.game.title, false);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice) {
                                                                                                                charSequence10 = messageMedia2.title;
                                                                                                            } else if (u87Var15.D == 14) {
                                                                                                                charSequence10 = en4.q("🎧 ", u87Var15.x1(true), " - ", this.g1.z1(true));
                                                                                                            } else if (!(messageMedia2 instanceof TLRPC.TL_messageMediaStory) || !messageMedia2.via_mention) {
                                                                                                                if (!u87Var15.s2() || TextUtils.isEmpty(this.g1.k.message)) {
                                                                                                                    SpannableString spannableString4 = new SpannableString(charSequence);
                                                                                                                    u87 u87Var16 = this.g1;
                                                                                                                    if (u87Var16 != null) {
                                                                                                                        u87Var16.V5();
                                                                                                                    }
                                                                                                                    u87 u87Var17 = this.g1;
                                                                                                                    Pattern pattern = iw6.U1;
                                                                                                                    iw6.h(u87Var17.k.entities, u87Var17.v, spannableString4, es7.m4);
                                                                                                                    u87 u87Var18 = this.g1;
                                                                                                                    charSequence9 = spannableString4;
                                                                                                                    if (u87Var18 != null) {
                                                                                                                        TLRPC.Message message4 = u87Var18.k;
                                                                                                                        charSequence9 = spannableString4;
                                                                                                                        if (message4 != null) {
                                                                                                                            ArrayList<TLRPC.MessageEntity> arrayList4 = message4.entities;
                                                                                                                            TextPaint textPaint4 = this.b0;
                                                                                                                            iw6.a(textPaint4 == null ? null : textPaint4.getFontMetricsInt(), spannableString4, arrayList4);
                                                                                                                            charSequence9 = spannableString4;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    CharSequence charSequence29 = this.g1.c2;
                                                                                                                    int measuredWidth = getMeasuredWidth() - pl.M(this.J + 23);
                                                                                                                    u87 u87Var19 = this.g1;
                                                                                                                    charSequence9 = charSequence29;
                                                                                                                    if (u87Var19.b2) {
                                                                                                                        charSequence9 = pl.R(charSequence29, (String) u87Var19.a2.get(0), measuredWidth, this.b0);
                                                                                                                    }
                                                                                                                }
                                                                                                                pl.x1(charSequence9, this.g1.a2, this.K4);
                                                                                                                charSequence10 = charSequence9;
                                                                                                            } else if (u87Var15.O3()) {
                                                                                                                TLRPC.User X1 = ah7.s1(this.G0).X1(Long.valueOf(this.g1.A0()));
                                                                                                                if (X1 != null) {
                                                                                                                    str6 = mhc.j(X1);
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
                                                                                                                charSequence10 = qf6.Z(2131744077, objArr2);
                                                                                                            } else {
                                                                                                                charSequence10 = qf6.L0(2131744254);
                                                                                                            }
                                                                                                            u87 u87Var20 = this.g1;
                                                                                                            if (u87Var20.k.media == null || u87Var20.G3()) {
                                                                                                                TL_iv.RichMessage richMessage2 = this.g1.k.rich_message;
                                                                                                                charSequence27 = charSequence10;
                                                                                                                if (richMessage2 != null) {
                                                                                                                    charSequence27 = charSequence10;
                                                                                                                    if (richMessage2.blocks.size() == 1) {
                                                                                                                        charSequence27 = charSequence10;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            this.b0 = wtb.G0[this.F0 ? 1 : 0];
                                                                                                            charSequence27 = charSequence10;
                                                                                                        }
                                                                                                    } else {
                                                                                                        u87 captionMessage = getCaptionMessage();
                                                                                                        if (!this.W) {
                                                                                                            str33 = "";
                                                                                                        } else if (captionMessage.H4()) {
                                                                                                            str33 = "📹 ";
                                                                                                        } else if (captionMessage.P4()) {
                                                                                                            str33 = "🎤 ";
                                                                                                        } else if (!captionMessage.J3()) {
                                                                                                            str33 = captionMessage.R3() ? "🖼 " : "📎 ";
                                                                                                        }
                                                                                                        if (!captionMessage.s2() || TextUtils.isEmpty(captionMessage.k.message)) {
                                                                                                            SpannableString spannableString5 = new SpannableString(captionMessage.z);
                                                                                                            if (captionMessage.k != null) {
                                                                                                                captionMessage.V5();
                                                                                                                iw6.h(captionMessage.k.entities, captionMessage.z, spannableString5, es7.m4);
                                                                                                                ArrayList<TLRPC.MessageEntity> arrayList5 = captionMessage.k.entities;
                                                                                                                TextPaint textPaint5 = this.b0;
                                                                                                                iw6.a(textPaint5 == null ? null : textPaint5.getFontMetricsInt(), spannableString5, arrayList5);
                                                                                                            }
                                                                                                            charSequence27 = new SpannableStringBuilder(str33).append((CharSequence) spannableString5);
                                                                                                        } else {
                                                                                                            CharSequence charSequence30 = captionMessage.c2;
                                                                                                            int measuredWidth2 = getMeasuredWidth() - pl.M(this.J + 47);
                                                                                                            if (this.a0) {
                                                                                                                measuredWidth2 = (int) (measuredWidth2 - this.b0.measureText(": "));
                                                                                                            }
                                                                                                            if (measuredWidth2 > 0 && captionMessage.b2) {
                                                                                                                charSequence30 = pl.R(charSequence30, (String) captionMessage.a2.get(0), measuredWidth2, this.b0);
                                                                                                            }
                                                                                                            charSequence27 = new SpannableStringBuilder(str33).append(charSequence30);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (this.g1.f4()) {
                                                                                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence27);
                                                                                            str2 = str5;
                                                                                            spannableStringBuilder4.insert(0, (CharSequence) str2);
                                                                                            spannableStringBuilder4.setSpan(new no2(getContext().getDrawable(R.drawable.msg_mini_replystory).mutate()), 0, 1, 0);
                                                                                            charSequence7 = spannableStringBuilder4;
                                                                                        } else {
                                                                                            str2 = str5;
                                                                                            charSequence7 = charSequence27;
                                                                                        }
                                                                                        CharSequence charSequence31 = charSequence7;
                                                                                        if (this.S1 > 0) {
                                                                                            if (!this.g1.s2() || TextUtils.isEmpty(this.g1.k.message)) {
                                                                                                int length3 = charSequence7.length();
                                                                                                CharSequence charSequence32 = charSequence7;
                                                                                                if (length3 > 150) {
                                                                                                    charSequence32 = charSequence7.subSequence(0, es7.f2);
                                                                                                }
                                                                                                L2 = pl.L2(charSequence32);
                                                                                            } else {
                                                                                                L2 = this.g1.c2;
                                                                                                int measuredWidth3 = getMeasuredWidth() - pl.M((((this.M4 + 2) * this.S1) + (this.J + 23)) + 3);
                                                                                                u87 u87Var21 = this.g1;
                                                                                                if (u87Var21.b2) {
                                                                                                    L2 = pl.R(L2, (String) u87Var21.a2.get(0), measuredWidth3, this.b0);
                                                                                                }
                                                                                            }
                                                                                            CharSequence spannableStringBuilder5 = !(L2 instanceof SpannableStringBuilder) ? new SpannableStringBuilder(L2) : L2;
                                                                                            SpannableStringBuilder spannableStringBuilder6 = (SpannableStringBuilder) spannableStringBuilder5;
                                                                                            spannableStringBuilder6.insert(0, (CharSequence) " ");
                                                                                            spannableStringBuilder6.setSpan(new lh3(pl.M(((this.M4 + 2) * this.S1) + 3)), 0, 1, 33);
                                                                                            tx3.l(spannableStringBuilder6, wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                            CharSequence charSequence33 = spannableStringBuilder5;
                                                                                            if (this.g1.s2()) {
                                                                                                CharSequence x14 = pl.x1(spannableStringBuilder6, this.g1.a2, this.K4);
                                                                                                charSequence33 = spannableStringBuilder5;
                                                                                                if (x14 != null) {
                                                                                                    charSequence33 = x14;
                                                                                                }
                                                                                            }
                                                                                            z3 = false;
                                                                                            charSequence31 = charSequence33;
                                                                                        }
                                                                                        charSequence8 = charSequence31;
                                                                                        if (this.g1.k3()) {
                                                                                            charSequence8 = charSequence31;
                                                                                            if (this.g1.o5()) {
                                                                                                this.y0 = true;
                                                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(charSequence31);
                                                                                                spannableStringBuilder7.insert(0, (CharSequence) str2);
                                                                                                no2 no2Var = new no2(getContext().getDrawable(R.drawable.mini_forwarded).mutate());
                                                                                                no2Var.x = 0.9f;
                                                                                                spannableStringBuilder7.setSpan(no2Var, 0, 1, 0);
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
                                                                                String V4 = pl.V(V3);
                                                                                TLRPC.Chat chat9 = this.h2;
                                                                                if (chat9 != null && chat9.forum && !this.Q && !this.P) {
                                                                                    CharSequence i24 = ah7.s1(this.G0).j4.i(this.h2, this.g1, this.b0);
                                                                                    if (!TextUtils.isEmpty(i24)) {
                                                                                        SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("-");
                                                                                        no2 no2Var2 = new no2(a.b.getDrawable(R.drawable.msg_mini_forumarrow).mutate());
                                                                                        if (!this.s2 && !mka.k1) {
                                                                                            i23 = wtb.k9;
                                                                                        }
                                                                                        no2Var2.a(i23);
                                                                                        spannableStringBuilder8.setSpan(no2Var2, 0, 1, 0);
                                                                                        ?? spannableStringBuilder9 = new SpannableStringBuilder();
                                                                                        spannableStringBuilder9.append(V4).append((CharSequence) spannableStringBuilder8).append(i24);
                                                                                        str7 = spannableStringBuilder9;
                                                                                        SpannableStringBuilder U2 = U(i, str7, E1, false);
                                                                                        if (!this.P || ((this.s2 || mka.k1) && (this.K0 == 0 || U2.length() <= 0))) {
                                                                                            i6 = 0;
                                                                                        } else {
                                                                                            try {
                                                                                                br4Var = new br4(wtb.k9, this.K4);
                                                                                                i6 = str7.length() + 1;
                                                                                            } catch (Exception e) {
                                                                                                e = e;
                                                                                                i6 = 0;
                                                                                            }
                                                                                            try {
                                                                                                U2.setSpan(br4Var, 0, i6, 33);
                                                                                            } catch (Exception e2) {
                                                                                                e = e2;
                                                                                                ve4.f(e);
                                                                                                l = tx3.l(U2, wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                if (this.g1.s2()) {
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
                                                                                                u87Var4 = this.g1;
                                                                                                if (u87Var4 != null) {
                                                                                                }
                                                                                                this.R2 = false;
                                                                                                this.S2 = false;
                                                                                                this.T2 = u87Var4 == null && u87Var4.o4() && this.I0 == ygc.h(this.G0).e();
                                                                                                z7 = false;
                                                                                                this.H3 = false;
                                                                                                this.c4 = false;
                                                                                                this.d4 = false;
                                                                                                this.e4 = false;
                                                                                                this.u3 = false;
                                                                                                str14 = str3;
                                                                                                str15 = str14;
                                                                                                this.Q2 = z7;
                                                                                                s1 = ah7.s1(this.G0);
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
                                                                                                if (qf6.a0) {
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
                                                                                                M7 = this.z2 - pl.M(12.0f);
                                                                                                if (M7 < 0) {
                                                                                                }
                                                                                                if (charSequence16 instanceof String) {
                                                                                                }
                                                                                                if (this.E2) {
                                                                                                }
                                                                                                float f10 = M7;
                                                                                                this.S = wtb.A0[this.F0 ? 1 : 0].measureText(charSequence16.toString()) > f10;
                                                                                                if (!this.R) {
                                                                                                }
                                                                                                CharSequence l3 = tx3.l(charSequence16, wtb.A0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                u87 u87Var22 = this.g1;
                                                                                                if (u87Var22 == null) {
                                                                                                }
                                                                                                if (this.R) {
                                                                                                }
                                                                                                this.C2 = (this.E2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -pl.M(f3);
                                                                                                this.D2 = this.A2.isRtlCharAt(0);
                                                                                                this.q3 = pm.update(0, (View) this, this.q3, this.A2);
                                                                                                if (this.s2) {
                                                                                                }
                                                                                                f4 = 39.0f;
                                                                                                f5 = 8.0f;
                                                                                                f6 = 13.0f;
                                                                                                M = pl.M(11.0f);
                                                                                                this.r3 = pl.M(32.0f);
                                                                                                this.N2 = pl.M(13.0f);
                                                                                                this.v3 = pl.M(42.33f);
                                                                                                this.D3 = pl.M(43.0f);
                                                                                                this.N3 = pl.M(42.33f);
                                                                                                this.X2 = pl.M(13.0f);
                                                                                                int measuredWidth4 = getMeasuredWidth() - pl.M(this.J + 21);
                                                                                                if (qf6.a0) {
                                                                                                }
                                                                                                this.v0.F.set(M2, M, pl.M(56.0f) + M2, pl.M(56.0f) + M);
                                                                                                i11 = 0;
                                                                                                while (true) {
                                                                                                    imageReceiverArr = this.W1;
                                                                                                    if (i11 < imageReceiverArr.length) {
                                                                                                    }
                                                                                                    imageReceiverArr[i11].i0(((this.M4 + 2) * i11) + M3, ((pl.M(31.0f) + M) + (this.R ? pl.M(20.0f) : 0)) - ((this.s2 || mka.k1 || (d5dVar = this.u0) == null || d5dVar.D()) ? 0 : pl.M(9.0f)), pl.M(18.0f), pl.M(18.0f));
                                                                                                    i11++;
                                                                                                }
                                                                                                i12 = measuredWidth4;
                                                                                                i13 = M;
                                                                                                if (qf6.a0) {
                                                                                                }
                                                                                                if (this.R) {
                                                                                                }
                                                                                                if (!this.s2) {
                                                                                                }
                                                                                                this.N2 -= pl.M(6.0f);
                                                                                                this.X2 -= pl.M(6.0f);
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
                                                                                                max = Math.max(pl.M(12.0f), i12);
                                                                                                this.h3 = pl.M((!this.s2 || mka.k1) ? 58.0f : 62.0f);
                                                                                                if (!this.s2) {
                                                                                                }
                                                                                                this.h3 -= pl.M(!Z() ? 10.0f : 12.0f);
                                                                                                Z2 = Z();
                                                                                                boolean z25 = this.s2;
                                                                                                if (!Z2) {
                                                                                                }
                                                                                                if (this.R) {
                                                                                                }
                                                                                                this.o3 = pm.update(0, (View) this, this.o3, this.t3);
                                                                                                if (TextUtils.isEmpty(str19)) {
                                                                                                }
                                                                                                this.p3 = pm.update(0, (View) this, this.p3, this.i3);
                                                                                                if (!TextUtils.isEmpty(charSequence15)) {
                                                                                                }
                                                                                                if (charSequence17 instanceof Spannable) {
                                                                                                }
                                                                                                if (this.s2) {
                                                                                                }
                                                                                                this.b0 = wtb.E0[this.F0 ? 1 : 0];
                                                                                                charSequence21 = charSequence18;
                                                                                                charSequence22 = null;
                                                                                                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                                                                                if (this.s2) {
                                                                                                }
                                                                                                if (this.S1 > 0) {
                                                                                                }
                                                                                                int i25 = max;
                                                                                                TextPaint textPaint6 = this.b0;
                                                                                                float M9 = pl.M(1.0f);
                                                                                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                                                                                this.f3 = g6b.b(charSequence21, textPaint6, i25, M9, i25, charSequence22 == null ? 1 : 2);
                                                                                                max = i25;
                                                                                                this.j3.addAll(this.k3);
                                                                                                this.k3.clear();
                                                                                                b2 = 3;
                                                                                                fva.b(this, this.f3, -2, -2, this.j3, this.k3);
                                                                                                this.n3 = pm.update(0, (View) this, this.n3, this.f3);
                                                                                                z13 = qf6.a0;
                                                                                                StaticLayout staticLayout4 = this.A2;
                                                                                                if (z13) {
                                                                                                }
                                                                                                staticLayout2 = this.g3;
                                                                                                if (staticLayout2 != null) {
                                                                                                }
                                                                                                n0();
                                                                                            }
                                                                                        }
                                                                                        l = tx3.l(U2, wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                        if (this.g1.s2() && (x1 = pl.x1(l, this.g1.a2, this.K4)) != null) {
                                                                                            l = x1;
                                                                                        }
                                                                                        if (this.S1 > 0) {
                                                                                            if (!(l instanceof SpannableStringBuilder)) {
                                                                                                l = new SpannableStringBuilder(l);
                                                                                            }
                                                                                            SpannableStringBuilder spannableStringBuilder10 = (SpannableStringBuilder) l;
                                                                                            if (i6 >= spannableStringBuilder10.length()) {
                                                                                                spannableStringBuilder10.append((CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new lh3(pl.M(((this.M4 + 2) * this.S1) + 3)), spannableStringBuilder10.length() - 1, spannableStringBuilder10.length(), 33);
                                                                                            } else {
                                                                                                spannableStringBuilder10.insert(i6, (CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new lh3(pl.M(((this.M4 + 2) * this.S1) + 3)), i6, i6 + 1, 33);
                                                                                            }
                                                                                        }
                                                                                        charSequence12 = l;
                                                                                        str8 = str7;
                                                                                        z3 = false;
                                                                                        charSequence14 = charSequence12;
                                                                                        str10 = str8;
                                                                                        if (this.L0 == 0) {
                                                                                            str12 = Q();
                                                                                        } else if (this.K0 != 0) {
                                                                                            str12 = P();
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
                                                                                SpannableStringBuilder U22 = U(i, str7, E1, false);
                                                                                if (this.P) {
                                                                                }
                                                                                i6 = 0;
                                                                                l = tx3.l(U22, wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                if (this.g1.s2()) {
                                                                                    l = x1;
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
                                                                                u87 u87Var23 = this.g1;
                                                                                TLRPC.MessageAction messageAction = u87Var23.k.action;
                                                                                if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                                                                                    boolean P3 = u87Var23.P3();
                                                                                    boolean z26 = ((TLRPC.TL_messageActionPhoneCall) messageAction).video;
                                                                                    charSequence13 = P3 ? uh3.a(z26 ? R.drawable.dialog_media_outgoing_video_call_20 : R.drawable.dialog_media_outgoing_call_20, charSequence, false) : uh3.a(z26 ? R.drawable.dialog_media_incoming_video_call_20 : R.drawable.dialog_media_incoming_call_20, charSequence, false);
                                                                                } else if (oe2.V(this.h2) && (this.g1.k.action instanceof TLRPC.TL_messageActionChannelMigrateFrom)) {
                                                                                    charSequence13 = "";
                                                                                    z17 = false;
                                                                                } else {
                                                                                    CharSequence charSequence36 = this.g1.w;
                                                                                    charSequence13 = charSequence36;
                                                                                    if (charSequence36 == null) {
                                                                                        charSequence13 = charSequence;
                                                                                    }
                                                                                }
                                                                                this.b0 = wtb.G0[this.F0 ? 1 : 0];
                                                                                charSequence8 = charSequence13;
                                                                                if (this.g1.D == 21) {
                                                                                    l0();
                                                                                    charSequence8 = x(charSequence13);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            P = P();
                                                                        }
                                                                        charSequence12 = P;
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
                                                Z = Q();
                                            } else if (this.K0 != 0) {
                                                Z = P();
                                            } else {
                                                TLRPC.EncryptedChat encryptedChat2 = this.i2;
                                                if (encryptedChat2 != null) {
                                                    this.b0 = wtb.G0[this.F0 ? 1 : 0];
                                                    if (encryptedChat2 instanceof TLRPC.TL_encryptedChatRequested) {
                                                        Z = qf6.L0(2131751086);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatWaiting) {
                                                        Z = qf6.Z(2131753742, mhc.j(this.g2));
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatDiscarded) {
                                                        Z = qf6.L0(2131751085);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                                        Z = encryptedChat2.admin_id == ygc.h(this.G0).e() ? qf6.Z(2131751097, mhc.j(this.g2)) : qf6.L0(2131751098);
                                                    }
                                                } else if (this.k1 == 3 && mhc.D(this.g2)) {
                                                    sl3 sl3Var2 = this.E4;
                                                    int i26 = (sl3Var2 == null || !sl3Var2.P0) ? 2131745609 : 2131745608;
                                                    charSequence4 = charSequence2;
                                                    charSequence5 = qf6.L0(i26);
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
                                    this.b0 = wtb.E0[this.F0 ? 1 : 0];
                                    L0 = null;
                                    str3 = null;
                                    z5 = z18;
                                    charSequence4 = "";
                                    i4 = -1;
                                }
                                if (!this.y0 && !Y() && !Z() && !X() && this.m2 == null && (u87Var5 = this.g1) != null && (message2 = u87Var5.k) != null && (message2.action instanceof TLRPC.TL_messageActionStarGift)) {
                                    this.z0 = true;
                                    SpannableStringBuilder spannableStringBuilder11 = new SpannableStringBuilder(charSequence5);
                                    spannableStringBuilder11.insert(0, (CharSequence) str2);
                                    no2 no2Var3 = new no2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    no2Var3.I = 1.25f;
                                    no2Var3.J = 1.25f;
                                    no2Var3.H = 0.9f;
                                    no2Var3.x = 0.9f;
                                    spannableStringBuilder11.setSpan(no2Var3, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.g1.k.action).message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        this.b0 = wtb.E0[this.F0 ? 1 : 0];
                                    }
                                    charSequence5 = spannableStringBuilder11;
                                }
                                if (TextUtils.isEmpty(this.J0)) {
                                    if (this.m2 != null) {
                                        str13 = qf6.e1(r6.date);
                                    } else {
                                        int i27 = this.S0;
                                        if (i27 != 0) {
                                            str13 = qf6.e1(i27);
                                        } else {
                                            if (this.g1 != null) {
                                                str13 = qf6.e1(r6.k.date);
                                            }
                                        }
                                    }
                                    u87Var4 = this.g1;
                                    if (u87Var4 != null || this.s0) {
                                        this.R2 = false;
                                        this.S2 = false;
                                        this.T2 = u87Var4 == null && u87Var4.o4() && this.I0 == ygc.h(this.G0).e();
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
                                        if (this.g1.O3() && this.m2 == null && z17) {
                                            u87 u87Var24 = this.g1;
                                            if (!(u87Var24.k.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                                                if (u87Var24.o4()) {
                                                    z9 = false;
                                                    this.R2 = false;
                                                    this.S2 = false;
                                                    this.T2 = true;
                                                    this.u3 = false;
                                                } else {
                                                    z9 = false;
                                                    if (this.g1.n4()) {
                                                        this.R2 = false;
                                                        this.S2 = false;
                                                        this.T2 = false;
                                                        this.u3 = true;
                                                        this.H3 = false;
                                                        this.c4 = false;
                                                    } else if (this.g1.q4()) {
                                                        TLRPC.TL_forumTopic tL_forumTopic = this.O;
                                                        if (tL_forumTopic != null) {
                                                            this.R2 = tL_forumTopic.read_outbox_max_id >= this.g1.f1();
                                                        } else if (this.O0) {
                                                            int i32 = this.I4;
                                                            this.R2 = (i32 > 0 && i32 >= this.g1.f1()) || !this.g1.F4() || (oe2.T(this.h2) && !this.h2.megagroup);
                                                        } else {
                                                            this.R2 = !this.g1.F4() || (oe2.T(this.h2) && !this.h2.megagroup);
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
                                    s1 = ah7.s1(this.G0);
                                    if (this.k1 == 0 && s1.G2(this.I0, true)) {
                                        this.A3 = true;
                                        this.Q2 = true;
                                        i8 = s1.v2;
                                        if (i8 != 0) {
                                            str13 = qf6.L0(2131743420);
                                        } else if (i8 == 1) {
                                            str13 = qf6.N0("PsaType_" + s1.x2);
                                            if (TextUtils.isEmpty(str13)) {
                                                str13 = qf6.L0(2131746307);
                                            }
                                            if (!TextUtils.isEmpty(s1.w2)) {
                                                charSequence5 = s1.w2;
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
                                                    k = ah7.s1(this.G0).j4.j(this.h2, this.g1, this.b0, this.i0);
                                                    if (k == null) {
                                                        str18 = L0;
                                                        V2 = "";
                                                        if (V2 != null && V2.length() == 0) {
                                                            V2 = qf6.L0(2131749074);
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
                                                    k = z27 ? lr4.k(tL_forumTopic2, wtb.A0[this.F0 ? 1 : 0], r62) : pl.V(tL_forumTopic2.title);
                                                } else {
                                                    if (!chat10.monoforum || chat10.linked_monoforum_id == 0) {
                                                        str18 = L0;
                                                        V2 = pl.V(chat10.title);
                                                    } else {
                                                        TLRPC.Chat M02 = ah7.s1(this.G0).M0(Long.valueOf(this.h2.linked_monoforum_id));
                                                        if (M02 != null) {
                                                            ?? spannableStringBuilder12 = new SpannableStringBuilder(pl.V(M02.title));
                                                            spannableStringBuilder12.append(" ");
                                                            int length4 = spannableStringBuilder12.length();
                                                            spannableStringBuilder12.append(qf6.L0(2131748090));
                                                            str18 = L0;
                                                            spannableStringBuilder12.setSpan(new gi4(qf6.L0(2131748090), wtb.y6, this.K4), length4, spannableStringBuilder12.length(), 33);
                                                            str21 = spannableStringBuilder12;
                                                        } else {
                                                            str18 = L0;
                                                            str21 = pl.V(this.h2.title);
                                                        }
                                                        V2 = str21;
                                                    }
                                                    if (V2 != null) {
                                                        V2 = qf6.L0(2131749074);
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
                                                    if (mhc.B(user6)) {
                                                        V2 = qf6.L0(2131745978);
                                                    } else if (mhc.u(this.g2)) {
                                                        V2 = qf6.L0(2131754237);
                                                    } else if (!mhc.D(this.g2) || this.r0) {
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
                                                            V2 = z28 ? lr4.k(tL_forumTopic3, wtb.A0[this.F0 ? 1 : 0], r0) : pl.V(tL_forumTopic3.title);
                                                        } else {
                                                            V2 = pl.V(mhc.r(this.g2));
                                                        }
                                                    } else if (this.s0) {
                                                        V2 = qf6.L0(2131748046);
                                                    } else if (this.v2) {
                                                        V2 = qf6.L0(2131750456);
                                                    } else {
                                                        if (this.k1 == 3) {
                                                            this.A3 = true;
                                                        }
                                                        V2 = qf6.L0(2131745614);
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
                                                i9 = pl.M(getIsPinned() ? 24.0f : 0.0f) + ceil;
                                                if (qf6.a0) {
                                                    this.M2 = pl.M(15.0f);
                                                } else {
                                                    this.M2 = x07.x(15.0f, getMeasuredWidth(), i9);
                                                }
                                            } else {
                                                this.O2 = str3;
                                                this.M2 = 0;
                                                i9 = 0;
                                            }
                                            if (N()) {
                                                boolean z29 = qf6.a0;
                                                int i33 = this.M2;
                                                if (z29) {
                                                    this.P2 = pl.M(4.0f) + i33 + i9;
                                                } else {
                                                    this.P2 = (i33 - wtb.a1.getIntrinsicWidth()) - pl.M(4.0f);
                                                }
                                                i10 = wtb.a1.getIntrinsicWidth() + pl.M(4.0f);
                                                i9 += i10;
                                            } else {
                                                i10 = 0;
                                            }
                                            if (qf6.a0) {
                                                x = x07.x(this.J + 13, getMeasuredWidth() - this.y2, i9);
                                                this.z2 = x;
                                                this.y2 += i9;
                                            } else {
                                                x = x07.x(22.0f, getMeasuredWidth() - this.y2, i9);
                                                this.z2 = x;
                                            }
                                            if (this.H2) {
                                                this.z2 = x - (wtb.Z0.getIntrinsicWidth() + pl.M(qf6.a0 ? 8.0f : 4.0f));
                                            }
                                            if (this.T2) {
                                                int M10 = pl.M(5.0f) + wtb.W0.getIntrinsicWidth();
                                                this.z2 -= M10;
                                                boolean z30 = qf6.a0;
                                                int i34 = this.M2;
                                                if (z30) {
                                                    this.W2 = pl.M(5.0f) + i34 + i9;
                                                    this.y2 += M10;
                                                } else {
                                                    this.W2 = (i34 - i10) - M10;
                                                }
                                            } else if (this.S2) {
                                                int M11 = pl.M(5.0f) + wtb.S0.getIntrinsicWidth();
                                                int i35 = this.z2 - M11;
                                                this.z2 = i35;
                                                if (this.R2) {
                                                    this.z2 = ep9.f(8.0f, wtb.V0.getIntrinsicWidth(), i35);
                                                    boolean z31 = qf6.a0;
                                                    int i36 = this.M2;
                                                    if (z31) {
                                                        int M12 = pl.M(5.0f) + i36 + i9;
                                                        this.U2 = M12;
                                                        this.Y2 = pl.M(5.5f) + M12;
                                                        this.y2 = a10.A(8.0f, wtb.V0.getIntrinsicWidth() + M11, this.y2);
                                                    } else {
                                                        int i37 = (i36 - i10) - M11;
                                                        this.Y2 = i37;
                                                        this.U2 = i37 - pl.M(5.5f);
                                                    }
                                                } else {
                                                    boolean z32 = qf6.a0;
                                                    int i38 = this.M2;
                                                    if (z32) {
                                                        this.V2 = pl.M(5.0f) + i38 + i9;
                                                        this.y2 += M11;
                                                    } else {
                                                        this.V2 = (i38 - i10) - M11;
                                                    }
                                                }
                                            }
                                            z11 = (!this.a1 || this.R0 || this.c1 || this.d1 > 0.0f) && !this.k4 && ((b = this.q4) == 0 || b == 3);
                                            if (!this.m4 && this.o4.c() != null) {
                                                int M13 = pl.M(36.0f);
                                                if (z11) {
                                                    M13 += wtb.b1.getIntrinsicWidth() + pl.M(6.0f);
                                                }
                                                this.z2 -= M13;
                                                if (qf6.a0) {
                                                    this.y2 += M13;
                                                }
                                            } else if (z11) {
                                                int intrinsicWidth = wtb.b1.getIntrinsicWidth() + pl.M(6.0f);
                                                if (this.m4) {
                                                    intrinsicWidth += pl.M(36.0f);
                                                } else if (this.q4 == 3) {
                                                    intrinsicWidth += wtb.h1.getIntrinsicWidth() + pl.M(6.0f);
                                                }
                                                this.z2 -= intrinsicWidth;
                                                if (qf6.a0) {
                                                    this.y2 += intrinsicWidth;
                                                }
                                            } else if (this.k4) {
                                                int intrinsicWidth2 = wtb.e1.getIntrinsicWidth() + pl.M(6.0f);
                                                this.z2 -= intrinsicWidth2;
                                                if (qf6.a0) {
                                                    this.y2 += intrinsicWidth2;
                                                }
                                            } else if (this.m4) {
                                                int M14 = pl.M(36.0f);
                                                this.z2 -= M14;
                                                if (qf6.a0) {
                                                    this.y2 += M14;
                                                }
                                            } else if (this.q4 != 0) {
                                                int M15 = pl.M(6.0f);
                                                byte b4 = this.q4;
                                                int intrinsicWidth3 = (b4 != 1 ? b4 != 3 ? wtb.g1 : wtb.h1 : wtb.f1).getIntrinsicWidth() + M15;
                                                this.z2 -= intrinsicWidth3;
                                                if (qf6.a0) {
                                                    this.y2 += intrinsicWidth3;
                                                }
                                            }
                                            if (this.l4) {
                                                this.z2 -= pl.M(21.0f);
                                            }
                                            M7 = this.z2 - pl.M(12.0f);
                                            if (M7 < 0) {
                                                M7 = 0;
                                            }
                                            if (charSequence16 instanceof String) {
                                                charSequence16 = ((String) charSequence16).replace(c, ' ');
                                            }
                                            if (this.E2) {
                                                f3 = 36.0f;
                                                try {
                                                    this.B2 = charSequence16.length() == TextUtils.ellipsize(charSequence16, wtb.A0[this.F0 ? 1 : 0], (float) M7, TextUtils.TruncateAt.END).length();
                                                    M7 += pl.M(48.0f);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    ve4.f(e);
                                                    this.q3 = pm.update(0, (View) this, this.q3, this.A2);
                                                    if (this.s2) {
                                                    }
                                                    f4 = 39.0f;
                                                    f5 = 8.0f;
                                                    f6 = 13.0f;
                                                    M = pl.M(11.0f);
                                                    this.r3 = pl.M(32.0f);
                                                    this.N2 = pl.M(13.0f);
                                                    this.v3 = pl.M(42.33f);
                                                    this.D3 = pl.M(43.0f);
                                                    this.N3 = pl.M(42.33f);
                                                    this.X2 = pl.M(13.0f);
                                                    int measuredWidth42 = getMeasuredWidth() - pl.M(this.J + 21);
                                                    if (qf6.a0) {
                                                    }
                                                    this.v0.F.set(M2, M, pl.M(56.0f) + M2, pl.M(56.0f) + M);
                                                    i11 = 0;
                                                    while (true) {
                                                        imageReceiverArr = this.W1;
                                                        if (i11 < imageReceiverArr.length) {
                                                        }
                                                        imageReceiverArr[i11].i0(((this.M4 + 2) * i11) + M3, ((pl.M(31.0f) + M) + (this.R ? pl.M(20.0f) : 0)) - ((this.s2 || mka.k1 || (d5dVar = this.u0) == null || d5dVar.D()) ? 0 : pl.M(9.0f)), pl.M(18.0f), pl.M(18.0f));
                                                        i11++;
                                                    }
                                                    i12 = measuredWidth42;
                                                    i13 = M;
                                                    if (qf6.a0) {
                                                    }
                                                    if (this.R) {
                                                    }
                                                    if (!this.s2) {
                                                    }
                                                    this.N2 -= pl.M(6.0f);
                                                    this.X2 -= pl.M(6.0f);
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
                                                    max = Math.max(pl.M(12.0f), i12);
                                                    this.h3 = pl.M((!this.s2 || mka.k1) ? 58.0f : 62.0f);
                                                    if (!this.s2) {
                                                    }
                                                    this.h3 -= pl.M(!Z() ? 10.0f : 12.0f);
                                                    Z2 = Z();
                                                    boolean z252 = this.s2;
                                                    if (!Z2) {
                                                    }
                                                    if (this.R) {
                                                    }
                                                    this.o3 = pm.update(0, (View) this, this.o3, this.t3);
                                                    if (TextUtils.isEmpty(str19)) {
                                                    }
                                                    this.p3 = pm.update(0, (View) this, this.p3, this.i3);
                                                    if (!TextUtils.isEmpty(charSequence15)) {
                                                    }
                                                    if (charSequence17 instanceof Spannable) {
                                                    }
                                                    if (this.s2) {
                                                    }
                                                    this.b0 = wtb.E0[this.F0 ? 1 : 0];
                                                    charSequence21 = charSequence18;
                                                    charSequence22 = null;
                                                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                                    if (this.s2) {
                                                    }
                                                    if (this.S1 > 0) {
                                                    }
                                                    int i252 = max;
                                                    TextPaint textPaint62 = this.b0;
                                                    float M92 = pl.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                                    this.f3 = g6b.b(charSequence21, textPaint62, i252, M92, i252, charSequence22 == null ? 1 : 2);
                                                    max = i252;
                                                    this.j3.addAll(this.k3);
                                                    this.k3.clear();
                                                    b2 = 3;
                                                    fva.b(this, this.f3, -2, -2, this.j3, this.k3);
                                                    this.n3 = pm.update(0, (View) this, this.n3, this.f3);
                                                    z13 = qf6.a0;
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
                                            this.S = wtb.A0[this.F0 ? 1 : 0].measureText(charSequence16.toString()) > f102;
                                            if (!this.R) {
                                                charSequence16 = TextUtils.ellipsize(charSequence16, wtb.A0[this.F0 ? 1 : 0], f102, TextUtils.TruncateAt.END);
                                            }
                                            CharSequence l32 = tx3.l(charSequence16, wtb.A0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                            u87 u87Var222 = this.g1;
                                            CharSequence charSequence38 = (u87Var222 == null && u87Var222.s2() && (x13 = pl.x1(l32, this.g1.a2, this.K4)) != null) ? x13 : l32;
                                            if (this.R) {
                                                TextPaint textPaint7 = wtb.A0[this.F0 ? 1 : 0];
                                                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                                                staticLayout3 = g6b.b(charSequence38, textPaint7, M7, 0.0f, M7, 2);
                                                this.A2 = staticLayout3;
                                            } else {
                                                staticLayout3 = new StaticLayout(charSequence38, wtb.A0[this.F0 ? 1 : 0], Math.max(M7, this.z2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.A2 = staticLayout3;
                                            }
                                            this.C2 = (this.E2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -pl.M(f3);
                                            this.D2 = this.A2.isRtlCharAt(0);
                                            this.q3 = pm.update(0, (View) this, this.q3, this.A2);
                                            if (this.s2 && !mka.k1) {
                                                int M16 = pl.M(9.0f);
                                                this.r3 = pl.M(31.0f);
                                                this.N2 = pl.M(f2);
                                                this.v3 = pl.M(38.0f);
                                                this.D3 = pl.M(39.0f);
                                                this.N3 = pl.M(this.Q ? 35.0f : 38.0f);
                                                this.X2 = pl.M(f);
                                                i12 = getMeasuredWidth() - pl.M((this.J + 20) - (qf6.a0 ? 0 : 12));
                                                if (qf6.a0) {
                                                    int M17 = pl.M(22.0f);
                                                    this.s3 = M17;
                                                    this.c3 = M17;
                                                    this.e3 = M17;
                                                    this.d3 = M17;
                                                    f4 = 39.0f;
                                                    M5 = getMeasuredWidth() - pl.M(this.I + 52);
                                                    f8 = 9.0f;
                                                    M6 = M5 - pl.M(((this.M4 + 2) * this.S1) + 9);
                                                } else {
                                                    f4 = 39.0f;
                                                    f8 = 9.0f;
                                                    int M18 = pl.M(this.J + 4);
                                                    this.s3 = M18;
                                                    this.c3 = M18;
                                                    this.e3 = M18;
                                                    this.d3 = M18;
                                                    M5 = pl.M(this.I);
                                                    M6 = pl.M(67.0f) + M5;
                                                }
                                                f6 = 13.0f;
                                                f5 = 8.0f;
                                                i13 = M16;
                                                this.v0.F.set(M5, M16, pl.M(52.0f) + M5, pl.M(52.0f) + i13);
                                                int i39 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr3 = this.W1;
                                                    if (i39 >= imageReceiverArr3.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr3[i39].i0(((this.M4 + 2) * i39) + M6, ((pl.M(30.0f) + i13) + (this.R ? pl.M(20.0f) : 0)) - ((this.s2 || mka.k1 || (d5dVar3 = this.u0) == null || d5dVar3.D()) ? 0 : pl.M(f8)), pl.M(this.M4), pl.M(this.M4));
                                                    i39++;
                                                }
                                            } else {
                                                f4 = 39.0f;
                                                f5 = 8.0f;
                                                f6 = 13.0f;
                                                M = pl.M(11.0f);
                                                this.r3 = pl.M(32.0f);
                                                this.N2 = pl.M(13.0f);
                                                this.v3 = pl.M(42.33f);
                                                this.D3 = pl.M(43.0f);
                                                this.N3 = pl.M(42.33f);
                                                this.X2 = pl.M(13.0f);
                                                int measuredWidth422 = getMeasuredWidth() - pl.M(this.J + 21);
                                                if (qf6.a0) {
                                                    int M19 = pl.M(this.J + 6);
                                                    this.s3 = M19;
                                                    this.c3 = M19;
                                                    this.e3 = M19;
                                                    this.d3 = M19;
                                                    M2 = pl.M(this.I);
                                                    M3 = pl.M(69.0f) + M2;
                                                } else {
                                                    int M20 = pl.M(f2);
                                                    this.s3 = M20;
                                                    this.c3 = M20;
                                                    this.e3 = M20;
                                                    this.d3 = M20;
                                                    M2 = getMeasuredWidth() - pl.M(this.I + 56);
                                                    M3 = M2 - pl.M(31.0f);
                                                }
                                                this.v0.F.set(M2, M, pl.M(56.0f) + M2, pl.M(56.0f) + M);
                                                i11 = 0;
                                                while (true) {
                                                    imageReceiverArr = this.W1;
                                                    if (i11 < imageReceiverArr.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr[i11].i0(((this.M4 + 2) * i11) + M3, ((pl.M(31.0f) + M) + (this.R ? pl.M(20.0f) : 0)) - ((this.s2 || mka.k1 || (d5dVar = this.u0) == null || d5dVar.D()) ? 0 : pl.M(9.0f)), pl.M(18.0f), pl.M(18.0f));
                                                    i11++;
                                                }
                                                i12 = measuredWidth422;
                                                i13 = M;
                                            }
                                            if (qf6.a0) {
                                                this.Z2 = this.c3;
                                                this.a3 = getMeasuredWidth() - pl.M(64.0f);
                                            } else {
                                                this.a3 = getMeasuredWidth() - pl.M(this.J);
                                                this.Z2 = pl.M(64.0f);
                                            }
                                            if (this.R) {
                                                this.r3 = pl.M(20.0f) + this.r3;
                                            }
                                            if (((!this.s2 && !mka.k1) || Z()) && (d5dVar2 = this.u0) != null && !d5dVar2.D()) {
                                                this.N2 -= pl.M(6.0f);
                                                this.X2 -= pl.M(6.0f);
                                            }
                                            if (getIsPinned()) {
                                                if (qf6.a0) {
                                                    this.E3 = pl.M(14.0f);
                                                } else {
                                                    this.E3 = (getMeasuredWidth() - wtb.j1.getIntrinsicWidth()) - pl.M(14.0f);
                                                }
                                            }
                                            if (this.u3) {
                                                int M21 = pl.M(29.0f);
                                                i12 -= M21;
                                                if (qf6.a0) {
                                                    this.w3 = pl.M(15.666f);
                                                    this.c3 += M21;
                                                    this.e3 += M21;
                                                    this.d3 += M21;
                                                    this.s3 += M21;
                                                } else {
                                                    this.w3 = getMeasuredWidth() - pl.M(36.3333f);
                                                }
                                                f7 = 25.0f;
                                            } else if (str20 != null || str27 != null || this.d4 || this.e4) {
                                                f7 = 25.0f;
                                                if (str20 != null) {
                                                    this.P3 = Math.max(pl.M(f5), (int) Math.ceil(wtb.L0.measureText(str20)));
                                                    this.Y3 = new StaticLayout(str20, wtb.L0, this.P3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    int M22 = pl.M(f) + this.P3;
                                                    i12 -= M22;
                                                    if (qf6.a0) {
                                                        this.O3 = pl.M(15.666f);
                                                        this.c3 += M22;
                                                        this.e3 += M22;
                                                        this.d3 += M22;
                                                        this.s3 += M22;
                                                    } else {
                                                        this.O3 = op8.B(12.666f, this.P3, getMeasuredWidth() - pl.M(15.666f));
                                                    }
                                                    this.H3 = true;
                                                } else {
                                                    this.P3 = 0;
                                                }
                                                if (str27 != null) {
                                                    if (this.K0 != 0) {
                                                        this.i4 = Math.max(pl.M(f5), (int) Math.ceil(wtb.L0.measureText(str27)));
                                                        this.j4 = new StaticLayout(str27, wtb.L0, this.i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    } else {
                                                        this.i4 = pl.M(f5);
                                                    }
                                                    int M23 = pl.M(f) + this.i4;
                                                    i12 -= M23;
                                                    if (qf6.a0) {
                                                        int M24 = pl.M(15.666f);
                                                        int i40 = this.P3;
                                                        this.f4 = M24 + (i40 != 0 ? i40 + pl.M(f) : 0);
                                                        this.c3 += M23;
                                                        this.e3 += M23;
                                                        this.d3 += M23;
                                                        this.s3 += M23;
                                                    } else {
                                                        int B = op8.B(12.666f, this.i4, getMeasuredWidth()) - pl.M(15.666f);
                                                        int i41 = this.P3;
                                                        this.f4 = B - (i41 != 0 ? i41 + pl.M(f) : 0);
                                                    }
                                                    this.c4 = true;
                                                } else {
                                                    this.i4 = 0;
                                                }
                                                if (this.d4) {
                                                    int M25 = pl.M(25.0f);
                                                    i12 -= M25;
                                                    if (qf6.a0) {
                                                        int M26 = pl.M(15.666f);
                                                        this.g4 = M26;
                                                        if (this.c4) {
                                                            int i42 = this.i4;
                                                            M26 += i42 != 0 ? i42 + pl.M(f) : 0;
                                                            this.g4 = M26;
                                                        }
                                                        if (this.H3) {
                                                            int i43 = this.P3;
                                                            this.g4 = M26 + (i43 != 0 ? i43 + pl.M(f) : 0);
                                                        }
                                                        this.c3 += M25;
                                                        this.e3 += M25;
                                                        this.d3 += M25;
                                                        this.s3 += M25;
                                                    } else {
                                                        int measuredWidth5 = getMeasuredWidth() - pl.M(36.332f);
                                                        this.g4 = measuredWidth5;
                                                        if (this.c4) {
                                                            int i44 = this.i4;
                                                            measuredWidth5 -= i44 != 0 ? i44 + pl.M(f) : 0;
                                                            this.g4 = measuredWidth5;
                                                        }
                                                        if (this.H3) {
                                                            int i45 = this.P3;
                                                            this.g4 = measuredWidth5 - (i45 != 0 ? i45 + pl.M(f) : 0);
                                                        }
                                                    }
                                                }
                                                if (this.e4) {
                                                    int M27 = pl.M(25.0f);
                                                    i12 -= M27;
                                                    if (qf6.a0) {
                                                        int M28 = pl.M(15.666f);
                                                        this.h4 = M28;
                                                        if (this.d4) {
                                                            M28 += pl.M(25.0f);
                                                            this.h4 = M28;
                                                        }
                                                        if (this.c4) {
                                                            int i46 = this.i4;
                                                            M28 += i46 != 0 ? i46 + pl.M(f) : 0;
                                                            this.h4 = M28;
                                                        }
                                                        if (this.H3) {
                                                            int i47 = this.P3;
                                                            this.h4 = M28 + (i47 != 0 ? i47 + pl.M(f) : 0);
                                                        }
                                                        this.c3 += M27;
                                                        this.e3 += M27;
                                                        this.d3 += M27;
                                                        this.s3 += M27;
                                                    } else {
                                                        int measuredWidth6 = getMeasuredWidth() - pl.M(36.332f);
                                                        this.h4 = measuredWidth6;
                                                        if (this.d4) {
                                                            measuredWidth6 -= pl.M(25.0f);
                                                            this.h4 = measuredWidth6;
                                                        }
                                                        if (this.c4) {
                                                            int i48 = this.i4;
                                                            measuredWidth6 -= i48 != 0 ? i48 + pl.M(f) : 0;
                                                            this.h4 = measuredWidth6;
                                                        }
                                                        if (this.H3) {
                                                            int i49 = this.P3;
                                                            this.h4 = measuredWidth6 - (i49 != 0 ? i49 + pl.M(f) : 0);
                                                        }
                                                    }
                                                }
                                            } else if (!this.K1 || Y() || Z() || X() || !mhc.v(this.g2) || !this.g2.bot_has_main_app) {
                                                f7 = 25.0f;
                                                this.H3 = false;
                                                this.c4 = false;
                                            } else {
                                                setOpenBotButton(true);
                                                int M29 = (int) (pl.M(26.0f) + this.J1.c);
                                                int M30 = pl.M(f6);
                                                i12 -= M29;
                                                int M31 = (this.s2 || mka.k1) ? pl.M(40.0f) : this.Q ? pl.M(33.0f) : pl.M(f3);
                                                boolean z33 = qf6.a0;
                                                RectF rectF = this.I1;
                                                if (z33) {
                                                    int M32 = pl.M(f6);
                                                    f7 = 25.0f;
                                                    rectF.set(pl.M(f6), M31, M32 + M29, pl.M(28.0f) + M31);
                                                    int i50 = M29 + M30;
                                                    this.c3 += i50;
                                                    this.e3 += i50;
                                                    this.d3 += i50;
                                                    this.s3 += i50;
                                                } else {
                                                    rectF.set((getMeasuredWidth() - M29) - pl.M(f6), M31, getMeasuredWidth() - pl.M(f6), pl.M(28.0f) + M31);
                                                    f7 = 25.0f;
                                                }
                                                this.H3 = false;
                                                this.c4 = false;
                                            }
                                            z12 = this.u3 && this.H0 == null && !Y() && !Z() && !X() && (this.T0 > 0 || this.U0) && (u87Var8 = this.g1) != null && !u87Var8.P3() && (this.g1.k.action instanceof TLRPC.TL_messageActionGramTransfer);
                                            this.I3 = z12;
                                            if (z12) {
                                                int M33 = (this.H3 && this.M3) ? this.P3 + pl.M(f) : 0;
                                                if (this.c4 && this.M3) {
                                                    M33 = ep9.v(f, this.i4, M33);
                                                }
                                                if (this.d4) {
                                                    M33 += pl.M(f7);
                                                }
                                                if (this.e4) {
                                                    M33 += pl.M(f7);
                                                }
                                                if (this.F1) {
                                                    M33 = ep9.v(4.0f, (int) this.I1.width(), M33);
                                                }
                                                this.J3 = qf6.a0 ? pl.M(15.666f) + M33 : x07.x(43.666f, getMeasuredWidth(), M33);
                                                i12 -= pl.M(32.0f);
                                                if (qf6.a0) {
                                                    this.c3 = pl.M(32.0f) + this.c3;
                                                    this.e3 = pl.M(32.0f) + this.e3;
                                                    this.d3 = pl.M(32.0f) + this.d3;
                                                    this.s3 = pl.M(32.0f) + this.s3;
                                                }
                                            }
                                            if (z16) {
                                                if (charSequence17 == null) {
                                                    charSequence17 = "";
                                                }
                                                int length5 = charSequence17.length();
                                                CharSequence charSequence39 = charSequence17;
                                                if (length5 > 150) {
                                                    charSequence39 = charSequence17.subSequence(0, es7.f2);
                                                }
                                                charSequence17 = tx3.l(((this.s2 || mka.k1) && !V() && charSequence18 == null) ? pl.V2(charSequence39) : pl.L2(charSequence39), wtb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                u87 u87Var25 = this.g1;
                                                if (u87Var25 != null && (x12 = pl.x1(charSequence17, u87Var25.a2, this.K4)) != null) {
                                                    charSequence17 = x12;
                                                }
                                            }
                                            max = Math.max(pl.M(12.0f), i12);
                                            this.h3 = pl.M((!this.s2 || mka.k1) ? 58.0f : 62.0f);
                                            if (((!this.s2 && !mka.k1) || Z()) && V()) {
                                                this.h3 -= pl.M(!Z() ? 10.0f : 12.0f);
                                            }
                                            Z2 = Z();
                                            boolean z2522 = this.s2;
                                            if (!Z2) {
                                                this.b3 = pl.M((z2522 || mka.k1) ? 34.0f : f4);
                                                int i51 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr4 = this.W1;
                                                    if (i51 >= imageReceiverArr4.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr4[i51].M0 = this.h3;
                                                    i51++;
                                                }
                                            } else if ((z2522 || mka.k1) && !V() && charSequence18 != null && (this.K0 == 0 || this.N0 == 1)) {
                                                try {
                                                    u87Var7 = this.g1;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                }
                                                if (u87Var7 != null && u87Var7.s2()) {
                                                    CharSequence x15 = pl.x1(charSequence18, this.g1.a2, this.K4);
                                                    if (x15 != null) {
                                                        charSequence20 = x15;
                                                        TextPaint textPaint8 = wtb.F0;
                                                        Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                                                        TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                                                        this.t3 = g6b.b(charSequence20, textPaint8, max, 0.0f, max, 1);
                                                        charSequence18 = charSequence20;
                                                        this.b3 = pl.M(51.0f);
                                                        M4 = (this.S || !this.Q) ? 0 : pl.M(20.0f);
                                                        i14 = 0;
                                                        while (true) {
                                                            imageReceiverArr2 = this.W1;
                                                            if (i14 >= imageReceiverArr2.length) {
                                                                break;
                                                            }
                                                            imageReceiverArr2[i14].M0 = pl.M(40.0f) + i13 + M4;
                                                            i14++;
                                                        }
                                                    }
                                                }
                                                charSequence20 = charSequence18;
                                                TextPaint textPaint82 = wtb.F0;
                                                Layout.Alignment alignment42 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt42 = TextUtils.TruncateAt.END;
                                                this.t3 = g6b.b(charSequence20, textPaint82, max, 0.0f, max, 1);
                                                charSequence18 = charSequence20;
                                                this.b3 = pl.M(51.0f);
                                                if (this.S) {
                                                }
                                                i14 = 0;
                                                while (true) {
                                                    imageReceiverArr2 = this.W1;
                                                    if (i14 >= imageReceiverArr2.length) {
                                                    }
                                                    imageReceiverArr2[i14].M0 = pl.M(40.0f) + i13 + M4;
                                                    i14++;
                                                }
                                            } else {
                                                this.t3 = null;
                                                if (this.s2 || mka.k1) {
                                                    this.b3 = pl.M(32.0f);
                                                    int M34 = (this.S && this.Q) ? pl.M(20.0f) : 0;
                                                    int i52 = 0;
                                                    while (true) {
                                                        ImageReceiver[] imageReceiverArr5 = this.W1;
                                                        if (i52 >= imageReceiverArr5.length) {
                                                            break;
                                                        }
                                                        imageReceiverArr5[i52].M0 = pl.M(21.0f) + i13 + M34;
                                                        i52++;
                                                    }
                                                } else {
                                                    this.b3 = pl.M(f4);
                                                }
                                            }
                                            if (this.R) {
                                                this.b3 = pl.M(20.0f) + this.b3;
                                            }
                                            this.o3 = pm.update(0, (View) this, this.o3, this.t3);
                                            if (TextUtils.isEmpty(str19)) {
                                                this.i3 = null;
                                            } else {
                                                this.i3 = new StaticLayout(TextUtils.ellipsize(tx3.l(str19, this.b0.getFontMetricsInt(), false), this.b0, max - pl.M(26.0f), TextUtils.TruncateAt.END), this.b0, max - pl.M(20.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.l3.addAll(this.m3);
                                                this.m3.clear();
                                                fva.c(this, this.i3, this.l3, this.m3);
                                            }
                                            this.p3 = pm.update(0, (View) this, this.p3, this.i3);
                                            if (!TextUtils.isEmpty(charSequence15)) {
                                                if ((this.s2 || mka.k1) && !V()) {
                                                    TextPaint textPaint9 = wtb.G0[this.F0 ? 1 : 0];
                                                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                                                    float M35 = pl.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                                                    this.g3 = g6b.b(charSequence15, textPaint9, max, M35, max, 1);
                                                } else {
                                                    int i53 = max;
                                                    try {
                                                        this.g3 = new StaticLayout(TextUtils.ellipsize(charSequence15, this.b0, max - pl.M(12.0f), TextUtils.TruncateAt.END), wtb.G0[this.F0 ? 1 : 0], i53, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        max = i53;
                                                        ve4.f(e);
                                                        if (charSequence17 instanceof Spannable) {
                                                        }
                                                        if (this.s2) {
                                                        }
                                                        this.b0 = wtb.E0[this.F0 ? 1 : 0];
                                                        charSequence21 = charSequence18;
                                                        charSequence22 = null;
                                                        Layout.Alignment alignment22 = Layout.Alignment.ALIGN_NORMAL;
                                                        if (this.s2) {
                                                        }
                                                        if (this.S1 > 0) {
                                                        }
                                                        int i2522 = max;
                                                        TextPaint textPaint622 = this.b0;
                                                        float M922 = pl.M(1.0f);
                                                        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                                                        this.f3 = g6b.b(charSequence21, textPaint622, i2522, M922, i2522, charSequence22 == null ? 1 : 2);
                                                        max = i2522;
                                                        this.j3.addAll(this.k3);
                                                        this.k3.clear();
                                                        b2 = 3;
                                                        fva.b(this, this.f3, -2, -2, this.j3, this.k3);
                                                        this.n3 = pm.update(0, (View) this, this.n3, this.f3);
                                                        z13 = qf6.a0;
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
                                                        if ((obj instanceof ClickableSpan) || (obj instanceof am2) || ((this.L0 == 0 && !Y() && (obj instanceof zdc)) || (obj instanceof wl2) || (obj instanceof b79) || (obj instanceof a79) || ((obj instanceof StyleSpan) && ((StyleSpan) obj).getStyle() == 1))) {
                                                            spannable.removeSpan(obj);
                                                        }
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    staticLayout = null;
                                                    b2 = 3;
                                                    this.f3 = staticLayout;
                                                    ve4.f(e);
                                                    this.n3 = pm.update(0, (View) this, this.n3, this.f3);
                                                    z13 = qf6.a0;
                                                    StaticLayout staticLayout4222 = this.A2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.g3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    n0();
                                                }
                                            }
                                            if ((!this.s2 || mka.k1) && !V() && this.K0 != 0 && this.N0 > 1) {
                                                this.b0 = wtb.E0[this.F0 ? 1 : 0];
                                                charSequence21 = charSequence18;
                                                charSequence22 = null;
                                            } else {
                                                if ((this.s2 || mka.k1) && !V() && charSequence18 == null) {
                                                    charSequence23 = charSequence17;
                                                    if (oe2.p0(this.h2)) {
                                                        charSequence23 = charSequence17;
                                                    }
                                                    charSequence22 = charSequence18;
                                                    charSequence21 = charSequence23;
                                                }
                                                charSequence23 = (Z() || !(charSequence17 instanceof Spanned) || ((lh3[]) ((Spanned) charSequence17).getSpans(0, charSequence17.length(), lh3.class)).length > 0) ? TextUtils.ellipsize(charSequence17, this.b0, max - pl.M(12.0f), TextUtils.TruncateAt.END) : TextUtils.ellipsize(charSequence17, this.b0, max - pl.M(((this.M4 + 2) * this.S1) + 15), TextUtils.TruncateAt.END);
                                                charSequence22 = charSequence18;
                                                charSequence21 = charSequence23;
                                            }
                                            Layout.Alignment alignment222 = Layout.Alignment.ALIGN_NORMAL;
                                            if ((!this.s2 || mka.k1) && !V()) {
                                                if (this.S1 > 0 && charSequence22 != null) {
                                                    max += pl.M(5.0f);
                                                }
                                                int i25222 = max;
                                                TextPaint textPaint6222 = this.b0;
                                                float M9222 = pl.M(1.0f);
                                                TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
                                                this.f3 = g6b.b(charSequence21, textPaint6222, i25222, M9222, i25222, charSequence22 == null ? 1 : 2);
                                                max = i25222;
                                            } else {
                                                if (this.S1 > 0) {
                                                    max += pl.M(((this.M4 + 2) * r0) + 3);
                                                    if (qf6.a0 && !Z()) {
                                                        this.c3 -= pl.M(((this.M4 + 2) * this.S1) + 3);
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
                                                    ve4.f(e);
                                                    this.n3 = pm.update(0, (View) this, this.n3, this.f3);
                                                    z13 = qf6.a0;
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
                                            fva.b(this, this.f3, -2, -2, this.j3, this.k3);
                                            this.n3 = pm.update(0, (View) this, this.n3, this.f3);
                                            z13 = qf6.a0;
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
                                                        this.y2 = pl.M(21.0f) + this.y2;
                                                    }
                                                    int M36 = (int) (this.y2 + lineRight + pl.M(6.0f));
                                                    this.I2 = M36;
                                                    if (this.m4) {
                                                        this.J2 = pl.M(30.0f) + M36;
                                                    } else if (this.q4 == b2) {
                                                        this.J2 = pl.M(6.0f) + wtb.h1.getIntrinsicWidth() + M36;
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
                                                    int M37 = pl.M(12.0f) + this.y2;
                                                    this.y2 = M37;
                                                    if (this.l4) {
                                                        this.y2 = pl.M(21.0f) + M37;
                                                    }
                                                    if (this.E2) {
                                                        ceil3 = Math.min(this.z2, ceil3);
                                                    }
                                                    boolean z34 = this.a1;
                                                    if ((z34 || this.c1 || this.d1 > 0.0f) && this.q4 == b2) {
                                                        int M38 = (int) ((((this.z2 - ceil3) + this.y2) - pl.M(6.0f)) - wtb.h1.getIntrinsicWidth());
                                                        this.I2 = M38;
                                                        this.J2 = (M38 - pl.M(6.0f)) - wtb.b1.getIntrinsicWidth();
                                                    } else if ((z34 || this.c1 || this.d1 > 0.0f) && !this.k4 && this.q4 == 0) {
                                                        boolean z35 = this.m4;
                                                        int i58 = this.y2;
                                                        int i59 = this.z2;
                                                        if (z35) {
                                                            int M39 = (int) ((((i59 - ceil3) - lineLeft) + i58) - pl.M(24.0f));
                                                            this.I2 = M39;
                                                            this.J2 = (M39 - pl.M(6.0f)) - wtb.b1.getIntrinsicWidth();
                                                        } else {
                                                            this.I2 = (int) ((((i59 - ceil3) + i58) - pl.M(6.0f)) - wtb.b1.getIntrinsicWidth());
                                                        }
                                                    } else if (this.k4) {
                                                        this.I2 = (int) ((((this.z2 - ceil3) + this.y2) - pl.M(6.0f)) - wtb.e1.getIntrinsicWidth());
                                                    } else if (this.m4) {
                                                        int M40 = (int) ((((this.z2 - ceil3) - lineLeft) + this.y2) - pl.M(24.0f));
                                                        this.I2 = M40;
                                                        this.J2 = (M40 - pl.M(6.0f)) - wtb.b1.getIntrinsicWidth();
                                                    } else {
                                                        byte b5 = this.q4;
                                                        int i60 = this.y2;
                                                        int i61 = this.z2;
                                                        if (b5 != 0) {
                                                            double M41 = ((i61 - ceil3) + i60) - pl.M(6.0f);
                                                            byte b6 = this.q4;
                                                            this.I2 = (int) (M41 - (b6 != 1 ? b6 != b2 ? wtb.g1 : wtb.h1 : wtb.f1).getIntrinsicWidth());
                                                        } else {
                                                            this.I2 = (int) ((((i61 - ceil3) + i60) - pl.M(6.0f)) - wtb.b1.getIntrinsicWidth());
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
                                                    this.D4 = (int) (i68 + primaryHorizontal2 + pl.M(3.0f));
                                                }
                                            }
                                            n0();
                                        }
                                        str17 = qf6.L0(2131754121);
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
                                u87Var4 = this.g1;
                                if (u87Var4 != null) {
                                }
                                this.R2 = false;
                                this.S2 = false;
                                this.T2 = u87Var4 == null && u87Var4.o4() && this.I0 == ygc.h(this.G0).e();
                                z7 = false;
                                this.H3 = false;
                                this.c4 = false;
                                this.d4 = false;
                                this.e4 = false;
                                this.u3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.Q2 = z7;
                                s1 = ah7.s1(this.G0);
                                if (this.k1 == 0) {
                                    this.A3 = true;
                                    this.Q2 = true;
                                    i8 = s1.v2;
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
                    if (oe2.T(this.h2)) {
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
                                    no2 no2Var32 = new no2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    no2Var32.I = 1.25f;
                                    no2Var32.J = 1.25f;
                                    no2Var32.H = 0.9f;
                                    no2Var32.x = 0.9f;
                                    spannableStringBuilder112.setSpan(no2Var32, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.g1.k.action).message;
                                    if (tL_textWithEntities != null) {
                                        this.b0 = wtb.E0[this.F0 ? 1 : 0];
                                    }
                                    charSequence5 = spannableStringBuilder112;
                                }
                                if (TextUtils.isEmpty(this.J0)) {
                                }
                                str13 = "";
                                u87Var4 = this.g1;
                                if (u87Var4 != null) {
                                }
                                this.R2 = false;
                                this.S2 = false;
                                this.T2 = u87Var4 == null && u87Var4.o4() && this.I0 == ygc.h(this.G0).e();
                                z7 = false;
                                this.H3 = false;
                                this.c4 = false;
                                this.d4 = false;
                                this.e4 = false;
                                this.u3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.Q2 = z7;
                                s1 = ah7.s1(this.G0);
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
                        u87Var4 = this.g1;
                        if (u87Var4 != null) {
                        }
                        this.R2 = false;
                        this.S2 = false;
                        this.T2 = u87Var4 == null && u87Var4.o4() && this.I0 == ygc.h(this.G0).e();
                        z7 = false;
                        this.H3 = false;
                        this.c4 = false;
                        this.d4 = false;
                        this.e4 = false;
                        this.u3 = false;
                        str14 = str3;
                        str15 = str14;
                        this.Q2 = z7;
                        s1 = ah7.s1(this.G0);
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
                    if (oe2.c0(chat)) {
                    }
                    str2 = "d ";
                    if (!Z()) {
                    }
                    if (!this.y0) {
                    }
                    if (TextUtils.isEmpty(this.J0)) {
                    }
                    str13 = "";
                    u87Var4 = this.g1;
                    if (u87Var4 != null) {
                    }
                    this.R2 = false;
                    this.S2 = false;
                    this.T2 = u87Var4 == null && u87Var4.o4() && this.I0 == ygc.h(this.G0).e();
                    z7 = false;
                    this.H3 = false;
                    this.c4 = false;
                    this.d4 = false;
                    this.e4 = false;
                    this.u3 = false;
                    str14 = str3;
                    str15 = str14;
                    this.Q2 = z7;
                    s1 = ah7.s1(this.G0);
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
                if (oe2.T(this.h2)) {
                }
                chat = this.h2;
                if (chat != null) {
                }
                if (oe2.c0(chat)) {
                }
                str2 = "d ";
                if (!Z()) {
                }
                if (!this.y0) {
                }
                if (TextUtils.isEmpty(this.J0)) {
                }
                str13 = "";
                u87Var4 = this.g1;
                if (u87Var4 != null) {
                }
                this.R2 = false;
                this.S2 = false;
                this.T2 = u87Var4 == null && u87Var4.o4() && this.I0 == ygc.h(this.G0).e();
                z7 = false;
                this.H3 = false;
                this.c4 = false;
                this.d4 = false;
                this.e4 = false;
                this.u3 = false;
                str14 = str3;
                str15 = str14;
                this.Q2 = z7;
                s1 = ah7.s1(this.G0);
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
                i2 = u87Var6.k.date;
            }
            if (!this.Q) {
            }
            if (!this.l2) {
            }
            draftMessage = this.m2;
            if (draftMessage != null) {
            }
            if (oe2.T(this.h2)) {
            }
            chat = this.h2;
            if (chat != null) {
            }
            if (oe2.c0(chat)) {
            }
            str2 = "d ";
            if (!Z()) {
            }
            if (!this.y0) {
            }
            if (TextUtils.isEmpty(this.J0)) {
            }
            str13 = "";
            u87Var4 = this.g1;
            if (u87Var4 != null) {
            }
            this.R2 = false;
            this.S2 = false;
            this.T2 = u87Var4 == null && u87Var4.o4() && this.I0 == ygc.h(this.G0).e();
            z7 = false;
            this.H3 = false;
            this.c4 = false;
            this.d4 = false;
            this.e4 = false;
            this.u3 = false;
            str14 = str3;
            str15 = str14;
            this.Q2 = z7;
            s1 = ah7.s1(this.G0);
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
        if (qf6.a0) {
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
        M7 = this.z2 - pl.M(12.0f);
        if (M7 < 0) {
        }
        if (charSequence16 instanceof String) {
        }
        if (this.E2) {
        }
        float f1022 = M7;
        this.S = wtb.A0[this.F0 ? 1 : 0].measureText(charSequence16.toString()) > f1022;
        if (!this.R) {
        }
        CharSequence l322 = tx3.l(charSequence16, wtb.A0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
        u87 u87Var2222 = this.g1;
        if (u87Var2222 == null) {
        }
        if (this.R) {
        }
        this.C2 = (this.E2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -pl.M(f3);
        this.D2 = this.A2.isRtlCharAt(0);
        this.q3 = pm.update(0, (View) this, this.q3, this.A2);
        if (this.s2) {
        }
        f4 = 39.0f;
        f5 = 8.0f;
        f6 = 13.0f;
        M = pl.M(11.0f);
        this.r3 = pl.M(32.0f);
        this.N2 = pl.M(13.0f);
        this.v3 = pl.M(42.33f);
        this.D3 = pl.M(43.0f);
        this.N3 = pl.M(42.33f);
        this.X2 = pl.M(13.0f);
        int measuredWidth4222 = getMeasuredWidth() - pl.M(this.J + 21);
        if (qf6.a0) {
        }
        this.v0.F.set(M2, M, pl.M(56.0f) + M2, pl.M(56.0f) + M);
        i11 = 0;
        while (true) {
            imageReceiverArr = this.W1;
            if (i11 < imageReceiverArr.length) {
            }
            imageReceiverArr[i11].i0(((this.M4 + 2) * i11) + M3, ((pl.M(31.0f) + M) + (this.R ? pl.M(20.0f) : 0)) - ((this.s2 || mka.k1 || (d5dVar = this.u0) == null || d5dVar.D()) ? 0 : pl.M(9.0f)), pl.M(18.0f), pl.M(18.0f));
            i11++;
        }
        i12 = measuredWidth4222;
        i13 = M;
        if (qf6.a0) {
        }
        if (this.R) {
        }
        if (!this.s2) {
            this.N2 -= pl.M(6.0f);
            this.X2 -= pl.M(6.0f);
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
            max = Math.max(pl.M(12.0f), i12);
            this.h3 = pl.M((!this.s2 || mka.k1) ? 58.0f : 62.0f);
            if (!this.s2) {
                this.h3 -= pl.M(!Z() ? 10.0f : 12.0f);
                Z2 = Z();
                boolean z25222 = this.s2;
                if (!Z2) {
                }
                if (this.R) {
                }
                this.o3 = pm.update(0, (View) this, this.o3, this.t3);
                if (TextUtils.isEmpty(str19)) {
                }
                this.p3 = pm.update(0, (View) this, this.p3, this.i3);
                if (!TextUtils.isEmpty(charSequence15)) {
                }
                if (charSequence17 instanceof Spannable) {
                }
                if (this.s2) {
                }
                this.b0 = wtb.E0[this.F0 ? 1 : 0];
                charSequence21 = charSequence18;
                charSequence22 = null;
                Layout.Alignment alignment2222 = Layout.Alignment.ALIGN_NORMAL;
                if (this.s2) {
                }
                if (this.S1 > 0) {
                    max += pl.M(5.0f);
                }
                int i252222 = max;
                TextPaint textPaint62222 = this.b0;
                float M92222 = pl.M(1.0f);
                TextUtils.TruncateAt truncateAt2222 = TextUtils.TruncateAt.END;
                this.f3 = g6b.b(charSequence21, textPaint62222, i252222, M92222, i252222, charSequence22 == null ? 1 : 2);
                max = i252222;
                this.j3.addAll(this.k3);
                this.k3.clear();
                b2 = 3;
                fva.b(this, this.f3, -2, -2, this.j3, this.k3);
                this.n3 = pm.update(0, (View) this, this.n3, this.f3);
                z13 = qf6.a0;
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
            this.h3 -= pl.M(!Z() ? 10.0f : 12.0f);
            Z2 = Z();
            boolean z252222 = this.s2;
            if (!Z2) {
            }
            if (this.R) {
            }
            this.o3 = pm.update(0, (View) this, this.o3, this.t3);
            if (TextUtils.isEmpty(str19)) {
            }
            this.p3 = pm.update(0, (View) this, this.p3, this.i3);
            if (!TextUtils.isEmpty(charSequence15)) {
            }
            if (charSequence17 instanceof Spannable) {
            }
            if (this.s2) {
            }
            this.b0 = wtb.E0[this.F0 ? 1 : 0];
            charSequence21 = charSequence18;
            charSequence22 = null;
            Layout.Alignment alignment22222 = Layout.Alignment.ALIGN_NORMAL;
            if (this.s2) {
            }
            if (this.S1 > 0) {
            }
            int i2522222 = max;
            TextPaint textPaint622222 = this.b0;
            float M922222 = pl.M(1.0f);
            TextUtils.TruncateAt truncateAt22222 = TextUtils.TruncateAt.END;
            this.f3 = g6b.b(charSequence21, textPaint622222, i2522222, M922222, i2522222, charSequence22 == null ? 1 : 2);
            max = i2522222;
            this.j3.addAll(this.k3);
            this.k3.clear();
            b2 = 3;
            fva.b(this, this.f3, -2, -2, this.j3, this.k3);
            this.n3 = pm.update(0, (View) this, this.n3, this.f3);
            z13 = qf6.a0;
            StaticLayout staticLayout42222222 = this.A2;
            if (z13) {
            }
            staticLayout2 = this.g3;
            if (staticLayout2 != null) {
            }
            n0();
        }
        this.N2 -= pl.M(6.0f);
        this.X2 -= pl.M(6.0f);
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
        max = Math.max(pl.M(12.0f), i12);
        this.h3 = pl.M((!this.s2 || mka.k1) ? 58.0f : 62.0f);
        if (!this.s2) {
        }
        this.h3 -= pl.M(!Z() ? 10.0f : 12.0f);
        Z2 = Z();
        boolean z2522222 = this.s2;
        if (!Z2) {
        }
        if (this.R) {
        }
        this.o3 = pm.update(0, (View) this, this.o3, this.t3);
        if (TextUtils.isEmpty(str19)) {
        }
        this.p3 = pm.update(0, (View) this, this.p3, this.i3);
        if (!TextUtils.isEmpty(charSequence15)) {
        }
        if (charSequence17 instanceof Spannable) {
        }
        if (this.s2) {
        }
        this.b0 = wtb.E0[this.F0 ? 1 : 0];
        charSequence21 = charSequence18;
        charSequence22 = null;
        Layout.Alignment alignment222222 = Layout.Alignment.ALIGN_NORMAL;
        if (this.s2) {
        }
        if (this.S1 > 0) {
        }
        int i25222222 = max;
        TextPaint textPaint6222222 = this.b0;
        float M9222222 = pl.M(1.0f);
        TextUtils.TruncateAt truncateAt222222 = TextUtils.TruncateAt.END;
        this.f3 = g6b.b(charSequence21, textPaint6222222, i25222222, M9222222, i25222222, charSequence22 == null ? 1 : 2);
        max = i25222222;
        this.j3.addAll(this.k3);
        this.k3.clear();
        b2 = 3;
        fva.b(this, this.f3, -2, -2, this.j3, this.k3);
        this.n3 = pm.update(0, (View) this, this.n3, this.f3);
        z13 = qf6.a0;
        StaticLayout staticLayout422222222 = this.A2;
        if (z13) {
        }
        staticLayout2 = this.g3;
        if (staticLayout2 != null) {
        }
        n0();
    }

    public final void z() {
        TLRPC.Message message;
        u87 u87Var = this.g1;
        if (u87Var == null || (message = u87Var.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && this.Y0) {
            rg2 e = rg2.e(this.G0);
            long j = this.I0;
            TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
            e.q(j, zub.c(chatTheme), chatTheme, false);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (hib.x1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public nh3(Context context, boolean z) {
        this(null, context, z, ygc.t0, null);
    }
}
