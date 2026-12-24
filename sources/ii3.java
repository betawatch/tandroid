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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class ii3 extends rg0 implements dib, h0c {
    public boolean A0;
    public boolean A1;
    public boolean A2;
    public boolean A3;
    public ValueAnimator A4;
    public boolean B0;
    public float B1;
    public float B2;
    public boolean B3;
    public long B4;
    public float C0;
    public float C1;
    public boolean C2;
    public int C3;
    public int C4;
    public cm0 D0;
    public float D1;
    public boolean D2;
    public int D3;
    public final om3 D4;
    public boolean E;
    public boolean E0;
    public boolean E1;
    public Paint E2;
    public int E3;
    public StaticLayout E4;
    public boolean F;
    public final int F0;
    public final b61 F1;
    public Paint F2;
    public float F3;
    public int F4;
    public vpa G;
    public di3 G0;
    public final Paint G1;
    public boolean G2;
    public boolean G3;
    public int G4;
    public byte H;
    public long H0;
    public final RectF H1;
    public int H2;
    public boolean H3;
    public int H4;
    public byte I;
    public String I0;
    public dxb I1;
    public int I2;
    public int I3;
    public final fi3 I4;
    public byte J;
    public int J0;
    public boolean J1;
    public int J2;
    public LayerDrawable J3;
    public final k0c J4;
    public byte K;
    public long K0;
    public zh3 K1;
    public int K2;
    public int K3;
    public int K4;
    public final byte L;
    public String L0;
    public boolean L1;
    public int L2;
    public boolean L3;
    public byte L4;
    public final byte M;
    public int M0;
    public int M1;
    public int M2;
    public int M3;
    public int M4;
    public TLRPC.TL_forumTopic N;
    public boolean N0;
    public int N1;
    public StaticLayout N2;
    public int N3;
    public hi3 N4;
    public boolean O;
    public boolean O0;
    public String O1;
    public int O2;
    public int O3;
    public GradientDrawable O4;
    public boolean P;
    public boolean P0;
    public int P1;
    public boolean P2;
    public int P3;
    public int P4;
    public boolean Q;
    public boolean Q0;
    public cd9 Q1;
    public boolean Q2;
    public int Q3;
    public int Q4;
    public boolean R;
    public int R0;
    public int R1;
    public boolean R2;
    public boolean R3;
    public Paint R4;
    public Paint S;
    public int S0;
    public boolean S1;
    public boolean S2;
    public final mn0 S3;
    public ov8 S4;
    public Paint T;
    public boolean T0;
    public Paint T1;
    public int T2;
    public ValueAnimator T3;
    public Drawable T4;
    public float U;
    public int U0;
    public final boolean[] U1;
    public int U2;
    public ValueAnimator U3;
    public int U4;
    public boolean V;
    public int V0;
    public final ImageReceiver[] V1;
    public int V2;
    public float V3;
    public Drawable V4;
    public boolean W;
    public int W0;
    public final boolean[] W1;
    public int W2;
    public float W3;
    public Drawable W4;
    public boolean X0;
    public final boolean[] X1;
    public int X2;
    public StaticLayout X3;
    public ColorFilter[] X4;
    public int Y0;
    public final ImageReceiver Y1;
    public int Y2;
    public StaticLayout Y3;
    public int[] Y4;
    public boolean Z0;
    public mi8 Z1;
    public int Z2;
    public StaticLayout Z3;
    public Runnable Z4;
    public TextPaint a0;
    public boolean a1;
    public final ad0 a2;
    public int a3;
    public StaticLayout a4;
    public Paint b0;
    public boolean b1;
    public boolean b2;
    public int b3;
    public boolean b4;
    public kc1 c0;
    public float c1;
    public float c2;
    public int c3;
    public boolean c4;
    public ei3 d0;
    public boolean d1;
    public final ci3 d2;
    public int d3;
    public boolean d4;
    public boolean e;
    public boolean e0;
    public boolean e1;
    public h99 e2;
    public StaticLayout e3;
    public int e4;
    public final boolean f;
    public boolean f0;
    public fc7 f1;
    public TLRPC.User f2;
    public StaticLayout f3;
    public int f4;
    public boolean g0;
    public ArrayList g1;
    public TLRPC.Chat g2;
    public int g3;
    public int g4;
    public float h;
    public Drawable[] h0;
    public boolean h1;
    public TLRPC.EncryptedChat h2;
    public StaticLayout h3;
    public int h4;
    public float i0;
    public CharSequence i1;
    public CharSequence i2;
    public final Stack i3;
    public StaticLayout i4;
    public boolean j0;
    public int j1;
    public int j2;
    public final ArrayList j3;
    public boolean j4;
    public boolean k0;
    public int k1;
    public boolean k2;
    public final Stack k3;
    public boolean k4;
    public int l0;
    public int l1;
    public TLRPC.DraftMessage l2;
    public final ArrayList l3;
    public boolean l4;
    public float m0;
    public boolean m1;
    public final gn m2;
    public xm m3;
    public final wb m4;
    public boolean n;
    public t5c n0;
    public boolean n1;
    public boolean n2;
    public xm n3;
    public final om n4;
    public Paint o0;
    public float o1;
    public final gn o2;
    public xm o3;
    public final om o4;
    public Paint p0;
    public float p1;
    public long p2;
    public xm p3;
    public byte p4;
    public boolean q0;
    public float q1;
    public cb q2;
    public int q3;
    public boolean q4;
    public cd9 r;
    public boolean r0;
    public float r1;
    public final boolean r2;
    public int r3;
    public final RectF r4;
    public int s;
    public boolean s0;
    public int s1;
    public boolean s2;
    public StaticLayout s3;
    public vm3 s4;
    public xcd t0;
    public float t1;
    public boolean t2;
    public boolean t3;
    private Path t4;
    public final ai3 u0;
    public int u1;
    public boolean u2;
    public int u3;
    public RectF u4;
    private Path v0;
    public int v1;
    public boolean v2;
    public int v3;
    public int v4;
    public boolean w;
    public d1b w0;
    public float w1;
    public boolean w2;
    public boolean w3;
    public int w4;
    public boolean x;
    public boolean x0;
    public boolean x1;
    public int x2;
    public float x3;
    public int x4;
    public boolean y;
    public boolean y0;
    public cd9 y1;
    public int y2;
    public boolean y3;
    public float y4;
    public boolean z0;
    public boolean z1;
    public StaticLayout z2;
    public boolean z3;
    public boolean z4;

    /* JADX WARN: Multi-variable type inference failed */
    public ii3(om3 om3Var, Context context, boolean z, int i, k0c k0cVar) {
        super(context);
        this.f = true;
        this.x = true;
        int i2 = 0;
        this.y = false;
        byte b = 11;
        this.H = (byte) 11;
        this.I = (byte) 72;
        this.J = (byte) 70;
        this.K = (byte) 76;
        this.L = (byte) 3;
        this.M = (byte) 11;
        this.U = 42.0f;
        ai3 ai3Var = new ai3(this);
        this.u0 = ai3Var;
        this.z0 = true;
        this.C0 = 0.0f;
        this.d1 = false;
        this.e1 = false;
        this.F1 = new b61(this);
        this.G1 = new Paint(1);
        this.H1 = new RectF();
        this.L1 = false;
        this.U1 = new boolean[3];
        this.V1 = new ImageReceiver[3];
        this.W1 = new boolean[3];
        this.X1 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Y1 = imageReceiver;
        this.a2 = new ad0((k0c) null);
        this.d2 = new ci3(0 == true ? 1 : 0);
        a73 a73Var = a73.h;
        this.m2 = new gn(this, 0L, 350L, a73Var);
        this.o2 = new gn(this, 0L, 350L, a73Var);
        this.i3 = new Stack();
        this.j3 = new ArrayList();
        this.k3 = new Stack();
        this.l3 = new ArrayList();
        this.L3 = true;
        this.S3 = new mn0(320L, this, a73Var);
        this.V3 = 1.0f;
        this.W3 = 1.0f;
        this.r4 = new RectF();
        this.x4 = -1;
        this.H4 = -1;
        this.I4 = new fi3(this);
        ai3Var.I = true;
        this.J4 = k0cVar;
        this.D4 = om3Var;
        p0c.Q(context);
        this.y = false;
        this.E = false;
        imageReceiver.o0(bm.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.V1;
            if (i2 >= imageReceiverArr.length) {
                this.r2 = z;
                this.F0 = i;
                wb wbVar = new wb(b, context, this);
                this.m4 = wbVar;
                addView(wbVar);
                this.n4 = new om(bm.M(22.0f), wbVar);
                this.o4 = new om(bm.M(17.0f), this);
                this.Y1.z1 = true;
                return;
            }
            imageReceiverArr[i2] = new ImageReceiver(this);
            ImageReceiver imageReceiver2 = this.V1[i2];
            imageReceiver2.y = true;
            imageReceiver2.o0(bm.M(2.0f));
            this.V1[i2].z1 = true;
            i2++;
        }
    }

    public static SpannableStringBuilder O(int i, CharSequence charSequence, CharSequence charSequence2) {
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

    private fc7 getCaptionMessage() {
        if (this.g1 == null) {
            fc7 fc7Var = this.f1;
            if (fc7Var == null || (fc7Var.z == null && !fc7.E2(fc7Var.k))) {
                return null;
            }
            return this.f1;
        }
        int i = 0;
        fc7 fc7Var2 = null;
        for (int i2 = 0; i2 < this.g1.size(); i2++) {
            fc7 fc7Var3 = (fc7) this.g1.get(i2);
            if (fc7Var3 != null && (fc7Var3.z != null || fc7.E2(fc7Var3.k))) {
                if (!TextUtils.isEmpty(fc7Var3.z) || fc7.E2(fc7Var3.k)) {
                    i++;
                }
                fc7Var2 = fc7Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return fc7Var2;
    }

    private int getCollapsedHeight() {
        boolean z = this.r2;
        int M = bm.M((z || hqa.m1) ? this.K : this.J) + 1;
        if (this.Q) {
            M += bm.M(20.0f);
        }
        if (!S() || ((z || hqa.m1) && !W())) {
            return M;
        }
        return bm.M(W() ? this.M : this.L) + M;
    }

    private Paint getPaintReorderGradient() {
        int u0 = p0c.u0(p0c.X5, this.J4);
        if (this.Q4 != u0 || this.R4 == null) {
            this.Q4 = u0;
            if (this.R4 == null) {
                this.R4 = new Paint(1);
            }
            this.R4.setShader(new LinearGradient(0.0f, 0.0f, bm.M(24.0f), 0.0f, new int[]{0, u0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.R4;
    }

    private TextPaint getTimeTextPaint() {
        return this.G3 ? T() ? p0c.G0 : p0c.H0 : p0c.F0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.N;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public static SpannableString l0() {
        SpannableString spannableString = new SpannableString("* ");
        gp2 gp2Var = new gp2(R.drawable.msg_filled_data_voice, 0);
        gp2Var.c(bm.M(20.0f));
        gp2Var.F = bm.M(13.0f);
        gp2Var.r = -bm.M(3.5f);
        spannableString.setSpan(gp2Var, 0, 1, 33);
        return spannableString;
    }

    public final void A() {
        TLRPC.Chat chat = this.g2;
        boolean z = chat != null && chat.call_active && chat.call_not_empty;
        this.v2 = z;
        this.q1 = z ? 1.0f : 0.0f;
    }

    public final void B() {
        TLRPC.User Z1;
        if (this.f2 != null && (Z1 = pk7.u1(this.F0).Z1(Long.valueOf(this.f2.id))) != null) {
            this.f2 = Z1;
        }
        this.p1 = X() ? 1.0f : 0.0f;
    }

    public final void D() {
        cb cbVar;
        boolean z = this.l0 > 0 && !this.v2 && !X() && ((cbVar = this.q2) == null || !cbVar.a.q) && !this.u0.w;
        this.w2 = z;
        this.m0 = z ? 1.0f : 0.0f;
    }

    public final int E() {
        if (!W() || this.j0 || this.e) {
            return getCollapsedHeight();
        }
        int M = bm.M((this.r2 || hqa.m1) ? 86.0f : 91.0f);
        if (this.s2) {
            M++;
        }
        return S() ? bm.M(this.M) + M : M;
    }

    public final void F(int i, int i2) {
        this.y4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A4 = ofFloat;
        ofFloat.setDuration(220L);
        this.A4.setInterpolator(a73.f);
        this.w4 = i;
        this.v4 = i2;
        this.A4.addUpdateListener(new xh3(this, (byte) 2));
        this.A4.addListener(new bi3(this, (byte) 2));
        this.z4 = true;
        this.A4.start();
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
    public final boolean H(Canvas canvas) {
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
        ov8 ov8Var;
        TLRPC.Chat chat = this.g2;
        boolean z6 = false;
        if (chat == null || (chat.flags2 & 2048) == 0) {
            z = false;
        } else {
            float w = this.Y1.w();
            float v = this.Y1.v();
            cb cbVar2 = this.q2;
            float progress = (cbVar2 == null || !cbVar2.a.q) ? 1.0f : 1.0f - cbVar2.getProgress();
            if (this.W4 == null) {
                this.W4 = getContext().getResources().getDrawable(R.drawable.star_small_outline).mutate();
            }
            int v0 = p0c.v0(null, p0c.X5, false);
            if (this.U4 != v0) {
                Drawable drawable3 = this.W4;
                this.U4 = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            if (this.V4 == null) {
                this.V4 = getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate();
            }
            int M13 = bm.M(19.33f);
            Rect rect = bm.Q;
            int i2 = (int) v;
            int i3 = (int) w;
            int i4 = i3 - M13;
            rect.set((bm.M(1.66f) + i2) - M13, i4, bm.M(1.66f) + i2, i3);
            rect.inset(-bm.M(1.0f), -bm.M(1.0f));
            this.W4.setBounds(rect);
            int i5 = (int) (progress * 255.0f);
            this.W4.setAlpha(i5);
            this.W4.draw(canvas);
            rect.set((bm.M(1.66f) + i2) - M13, i4, bm.M(1.66f) + i2, i3);
            this.V4.setBounds(rect);
            this.V4.setAlpha(i5);
            this.V4.draw(canvas);
            z = true;
        }
        float e = this.m2.e(this.n2 && !z);
        float f8 = 10.0f;
        if (e > 0.0f) {
            float r = this.Y1.r() + bm.M(18.0f);
            float q = this.Y1.q() + bm.M(18.0f);
            canvas.save();
            p0c.q0.setColor(p0c.u0(p0c.X5, this.J4));
            canvas.drawCircle(q, r, bm.M(11.33f) * e, p0c.q0);
            ov8 ov8Var2 = this.S4;
            if (ov8Var2 == null) {
                ov8 ov8Var3 = new ov8(p0c.uk, p0c.vk, -1, -1, this.J4);
                this.S4 = ov8Var3;
                ov8Var = ov8Var3;
            } else {
                ov8Var = ov8Var2;
            }
            ov8Var.d((int) (q - bm.M(10.0f)), 0.0f, (int) (r - bm.M(10.0f)), (int) (bm.M(10.0f) + q), 0.0f, (int) (bm.M(10.0f) + r));
            canvas.drawCircle(q, r, bm.M(10.0f) * e, this.S4.f);
            if (this.T4 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.T4 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.T4.setBounds((int) (q - (((r4.getIntrinsicWidth() / 2.0f) * 0.875f) * e)), (int) (r - (((this.T4.getIntrinsicHeight() / 2.0f) * 0.875f) * e)), (int) (((this.T4.getIntrinsicWidth() / 2.0f) * 0.875f * e) + q), (int) (((this.T4.getIntrinsicHeight() / 2.0f) * 0.875f * e) + r));
            this.T4.setAlpha((int) (e * 255.0f));
            this.T4.draw(canvas);
            canvas.restore();
            return false;
        }
        if (!this.N0 || this.J0 != 0 || z) {
            return false;
        }
        boolean z7 = (this.l0 <= 0 || X() || this.v2 || this.u0.w) ? false : true;
        this.w2 = z7;
        if (this.i0 != 1.0f && (z7 || this.m0 > 0.0f)) {
            t5c t5cVar = this.n0;
            if (t5cVar != null) {
                int i6 = t5cVar.f;
                int i7 = this.l0;
                if (i6 != i7) {
                }
                if (this.o0 == null) {
                    this.o0 = new Paint(1);
                    Paint paint = new Paint(1);
                    this.p0 = paint;
                    paint.setColor(838860800);
                }
                int w2 = (int) (this.Y1.w() - bm.M(9.0f));
                boolean z8 = wi6.a0;
                ai3 ai3Var = this.u0;
                int M14 = (int) (!z8 ? ai3Var.F.left + bm.M(9.0f) : ai3Var.F.right - bm.M(9.0f));
                this.n0.setBounds(0, 0, bm.M(22.0f), bm.M(22.0f));
                this.n0.b(this.l0);
                imageReceiver = this.Y1;
                drawable = imageReceiver.b0;
                if (drawable != null || (bitmapShader2 = imageReceiver.c0) == null) {
                    drawable2 = imageReceiver.n0;
                    if (drawable2 != null || (bitmapShader = imageReceiver.d0) == null) {
                        this.o0.setShader(null);
                        if (this.Y1.m() == null && !this.Y1.m().isRecycled()) {
                            this.o0.setColor(bm.K0(this.Y1.m()));
                        } else if (this.Y1.s() instanceof vqc) {
                            Paint paint2 = this.o0;
                            ad0 ad0Var = this.a2;
                            boolean z9 = ad0Var.g;
                            int i8 = ad0Var.e;
                            if (z9) {
                                n0c i9 = p0c.I.i(false);
                                i8 = p0c.y(p0c.I, i9 != null ? i9.c : 0, i8);
                            }
                            paint2.setColor(i8);
                        } else {
                            this.o0.setColor(((vqc) this.Y1.s()).a.a());
                        }
                        canvas.save();
                        float f9 = (1.0f - this.i0) * this.m0;
                        cbVar = this.q2;
                        if (cbVar != null) {
                            f9 *= 1.0f - cbVar.getProgress();
                        }
                        float f10 = M14;
                        float f11 = w2;
                        canvas.scale(f9, f9, f10, f11);
                        canvas.drawCircle(f10, f11, bm.O(11.0f), this.o0);
                        canvas.drawCircle(f10, f11, bm.O(11.0f), this.p0);
                        canvas.save();
                        canvas.translate(f10 - bm.O(11.0f), f11 - bm.O(11.0f));
                        this.n0.draw(canvas);
                        canvas.restore();
                        canvas.restore();
                    } else {
                        imageReceiver.j(null, drawable2, xw7.d4, bitmapShader, 0, 0, 0);
                    }
                } else {
                    imageReceiver.j(null, drawable, xw7.d4, bitmapShader2, 0, 0, 0);
                }
                ImageReceiver imageReceiver2 = this.Y1;
                BitmapShader bitmapShader3 = imageReceiver2.c0;
                if (bitmapShader3 != null) {
                    this.o0.setShader(bitmapShader3);
                } else {
                    BitmapShader bitmapShader4 = imageReceiver2.d0;
                    if (bitmapShader4 != null) {
                        this.o0.setShader(bitmapShader4);
                    }
                }
                canvas.save();
                float f92 = (1.0f - this.i0) * this.m0;
                cbVar = this.q2;
                if (cbVar != null) {
                }
                float f102 = M14;
                float f112 = w2;
                canvas.scale(f92, f92, f102, f112);
                canvas.drawCircle(f102, f112, bm.O(11.0f), this.o0);
                canvas.drawCircle(f102, f112, bm.O(11.0f), this.p0);
                canvas.save();
                canvas.translate(f102 - bm.O(11.0f), f112 - bm.O(11.0f));
                this.n0.draw(canvas);
                canvas.restore();
                canvas.restore();
            }
            int i10 = this.l0;
            t5c t5cVar2 = new t5c(a.b, null);
            t5cVar2.m = true;
            t5cVar2.b(i10);
            this.n0 = t5cVar2;
            if (this.o0 == null) {
            }
            int w22 = (int) (this.Y1.w() - bm.M(9.0f));
            boolean z82 = wi6.a0;
            ai3 ai3Var2 = this.u0;
            int M142 = (int) (!z82 ? ai3Var2.F.left + bm.M(9.0f) : ai3Var2.F.right - bm.M(9.0f));
            this.n0.setBounds(0, 0, bm.M(22.0f), bm.M(22.0f));
            this.n0.b(this.l0);
            imageReceiver = this.Y1;
            drawable = imageReceiver.b0;
            if (drawable != null) {
            }
            drawable2 = imageReceiver.n0;
            if (drawable2 != null) {
            }
            this.o0.setShader(null);
            if (this.Y1.m() == null) {
            }
            if (this.Y1.s() instanceof vqc) {
            }
            canvas.save();
            float f922 = (1.0f - this.i0) * this.m0;
            cbVar = this.q2;
            if (cbVar != null) {
            }
            float f1022 = M142;
            float f1122 = w22;
            canvas.scale(f922, f922, f1022, f1122);
            canvas.drawCircle(f1022, f1122, bm.O(11.0f), this.o0);
            canvas.drawCircle(f1022, f1122, bm.O(11.0f), this.p0);
            canvas.save();
            canvas.translate(f1022 - bm.O(11.0f), f1122 - bm.O(11.0f));
            this.n0.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
        TLRPC.User user = this.f2;
        if (user == null || pk7.L2(user) || this.f2.bot) {
            TLRPC.Chat chat2 = this.g2;
            if (chat2 != null) {
                boolean z10 = chat2.call_active && chat2.call_not_empty;
                this.v2 = z10;
                if ((z10 || this.q1 != 0.0f) && this.i0 < 1.0f) {
                    cb cbVar3 = this.q2;
                    float progress2 = (cbVar3 == null || !cbVar3.a.q) ? 1.0f : 1.0f - cbVar3.getProgress();
                    int M15 = (int) (this.u0.F.bottom - bm.M((this.r2 || hqa.m1) ? 6.0f : 8.0f));
                    boolean z11 = wi6.a0;
                    f = 0.10666667f;
                    ai3 ai3Var3 = this.u0;
                    if (z11) {
                        float f12 = ai3Var3.F.left;
                        if (!this.r2 && !hqa.m1) {
                            f8 = 6.0f;
                        }
                        M = f12 + bm.M(f8);
                    } else {
                        float f13 = ai3Var3.F.right;
                        if (!this.r2 && !hqa.m1) {
                            f8 = 6.0f;
                        }
                        M = f13 - bm.M(f8);
                    }
                    int i11 = (int) M;
                    if (this.i0 != 0.0f) {
                        canvas.save();
                        float f14 = 1.0f - this.i0;
                        canvas.scale(f14, f14, i11, M15);
                    }
                    Paint paint3 = p0c.q0;
                    int i12 = p0c.X5;
                    paint3.setColor(p0c.u0(i12, this.J4));
                    float f15 = i11;
                    float f16 = M15;
                    canvas.drawCircle(f15, f16, bm.M(11.0f) * this.q1 * progress2, p0c.q0);
                    p0c.q0.setColor(p0c.u0(p0c.N8, this.J4));
                    canvas.drawCircle(f15, f16, bm.M(9.0f) * this.q1 * progress2, p0c.q0);
                    p0c.q0.setColor(p0c.u0(i12, this.J4));
                    if (!nf6.e(360928)) {
                        this.r1 = 0.65f;
                    }
                    int i13 = this.s1;
                    if (i13 != 0) {
                        i = 360928;
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 == 3) {
                                    M2 = bm.M(3.0f) - (bm.M(2.0f) * this.r1);
                                    M3 = bm.M(1.0f);
                                    M4 = bm.M(2.0f);
                                    f2 = this.r1;
                                } else if (i13 == 4) {
                                    M2 = (bm.M(4.0f) * this.r1) + bm.M(1.0f);
                                    M10 = bm.M(3.0f);
                                    M11 = bm.M(2.0f);
                                    f5 = this.r1;
                                } else if (i13 == 5) {
                                    M5 = bm.M(5.0f) - (bm.M(4.0f) * this.r1);
                                    M8 = bm.M(1.0f);
                                    M9 = bm.M(4.0f);
                                    f4 = this.r1;
                                } else if (i13 == 6) {
                                    M5 = bm.M(1.0f) + (bm.M(4.0f) * this.r1);
                                    M6 = bm.M(5.0f);
                                    M7 = bm.M(4.0f);
                                    f3 = this.r1;
                                } else {
                                    M2 = bm.M(5.0f) - (bm.M(4.0f) * this.r1);
                                    M3 = bm.M(1.0f);
                                    M4 = bm.M(2.0f);
                                    f2 = this.r1;
                                }
                                f6 = M3 + (M4 * f2);
                                if (this.q1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.save();
                                    float f17 = this.q1 * progress2;
                                    canvas.scale(f17, f17, f15, f16);
                                }
                                z2 = true;
                                this.r4.set(i11 - bm.M(1.0f), f16 - M2, bm.M(1.0f) + i11, M2 + f16);
                                canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), p0c.q0);
                                float f18 = f16 - f6;
                                float f19 = f16 + f6;
                                this.r4.set(i11 - bm.M(5.0f), f18, i11 - bm.M(3.0f), f19);
                                canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), p0c.q0);
                                this.r4.set(bm.M(3.0f) + i11, f18, bm.M(5.0f) + i11, f19);
                                canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), p0c.q0);
                                if (this.q1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.restore();
                                }
                                if (nf6.e(i)) {
                                    float f20 = this.r1 + 0.04f;
                                    this.r1 = f20;
                                    if (f20 >= 1.0f) {
                                        this.r1 = 0.0f;
                                        int i14 = this.s1 + 1;
                                        this.s1 = i14;
                                        if (i14 >= 8) {
                                            this.s1 = 0;
                                        }
                                    }
                                    z6 = true;
                                }
                                z3 = this.v2;
                                float f21 = this.q1;
                                if (z3) {
                                    if (f21 > 0.0f) {
                                        float f22 = f21 - 0.10666667f;
                                        this.q1 = f22;
                                        if (f22 < 0.0f) {
                                            this.q1 = 0.0f;
                                        }
                                    }
                                } else if (f21 < 1.0f) {
                                    float f23 = f21 + 0.10666667f;
                                    this.q1 = f23;
                                    if (f23 > 1.0f) {
                                        this.q1 = 1.0f;
                                    }
                                }
                                if (this.i0 != 0.0f) {
                                    canvas.restore();
                                }
                                z4 = this.w2;
                                float f24 = this.m0;
                                if (z4) {
                                    if (f24 < 1.0f) {
                                        f24 += f;
                                        this.m0 = f24;
                                        z5 = z2;
                                    }
                                    z5 = z6;
                                } else {
                                    if (f24 > 0.0f) {
                                        f24 -= f;
                                        this.m0 = f24;
                                        z5 = z2;
                                    }
                                    z5 = z6;
                                }
                                this.m0 = Utilities.i(f24, 1.0f, 0.0f);
                                return z5;
                            }
                            M5 = bm.M(1.0f) + (bm.M(2.0f) * this.r1);
                            M6 = bm.M(5.0f);
                            M7 = bm.M(4.0f);
                            f3 = this.r1;
                            f7 = M6 - (M7 * f3);
                            M2 = M5;
                            f6 = f7;
                            if (this.q1 >= 1.0f) {
                            }
                            canvas.save();
                            float f172 = this.q1 * progress2;
                            canvas.scale(f172, f172, f15, f16);
                            z2 = true;
                            this.r4.set(i11 - bm.M(1.0f), f16 - M2, bm.M(1.0f) + i11, M2 + f16);
                            canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), p0c.q0);
                            float f182 = f16 - f6;
                            float f192 = f16 + f6;
                            this.r4.set(i11 - bm.M(5.0f), f182, i11 - bm.M(3.0f), f192);
                            canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), p0c.q0);
                            this.r4.set(bm.M(3.0f) + i11, f182, bm.M(5.0f) + i11, f192);
                            canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), p0c.q0);
                            if (this.q1 >= 1.0f) {
                            }
                            canvas.restore();
                            if (nf6.e(i)) {
                            }
                            z3 = this.v2;
                            float f212 = this.q1;
                            if (z3) {
                            }
                            if (this.i0 != 0.0f) {
                            }
                            z4 = this.w2;
                            float f242 = this.m0;
                            if (z4) {
                            }
                            this.m0 = Utilities.i(f242, 1.0f, 0.0f);
                            return z5;
                        }
                        M5 = bm.M(5.0f) - (bm.M(4.0f) * this.r1);
                        M8 = bm.M(1.0f);
                        M9 = bm.M(4.0f);
                        f4 = this.r1;
                        f7 = M8 + (M9 * f4);
                        M2 = M5;
                        f6 = f7;
                        if (this.q1 >= 1.0f) {
                        }
                        canvas.save();
                        float f1722 = this.q1 * progress2;
                        canvas.scale(f1722, f1722, f15, f16);
                        z2 = true;
                        this.r4.set(i11 - bm.M(1.0f), f16 - M2, bm.M(1.0f) + i11, M2 + f16);
                        canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), p0c.q0);
                        float f1822 = f16 - f6;
                        float f1922 = f16 + f6;
                        this.r4.set(i11 - bm.M(5.0f), f1822, i11 - bm.M(3.0f), f1922);
                        canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), p0c.q0);
                        this.r4.set(bm.M(3.0f) + i11, f1822, bm.M(5.0f) + i11, f1922);
                        canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), p0c.q0);
                        if (this.q1 >= 1.0f) {
                        }
                        canvas.restore();
                        if (nf6.e(i)) {
                        }
                        z3 = this.v2;
                        float f2122 = this.q1;
                        if (z3) {
                        }
                        if (this.i0 != 0.0f) {
                        }
                        z4 = this.w2;
                        float f2422 = this.m0;
                        if (z4) {
                        }
                        this.m0 = Utilities.i(f2422, 1.0f, 0.0f);
                        return z5;
                    }
                    i = 360928;
                    M2 = (bm.M(4.0f) * this.r1) + bm.M(1.0f);
                    M10 = bm.M(3.0f);
                    M11 = bm.M(2.0f);
                    f5 = this.r1;
                    f6 = M10 - (M11 * f5);
                    if (this.q1 >= 1.0f) {
                    }
                    canvas.save();
                    float f17222 = this.q1 * progress2;
                    canvas.scale(f17222, f17222, f15, f16);
                    z2 = true;
                    this.r4.set(i11 - bm.M(1.0f), f16 - M2, bm.M(1.0f) + i11, M2 + f16);
                    canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), p0c.q0);
                    float f18222 = f16 - f6;
                    float f19222 = f16 + f6;
                    this.r4.set(i11 - bm.M(5.0f), f18222, i11 - bm.M(3.0f), f19222);
                    canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), p0c.q0);
                    this.r4.set(bm.M(3.0f) + i11, f18222, bm.M(5.0f) + i11, f19222);
                    canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), p0c.q0);
                    if (this.q1 >= 1.0f) {
                    }
                    canvas.restore();
                    if (nf6.e(i)) {
                    }
                    z3 = this.v2;
                    float f21222 = this.q1;
                    if (z3) {
                    }
                    if (this.i0 != 0.0f) {
                    }
                    z4 = this.w2;
                    float f24222 = this.m0;
                    if (z4) {
                    }
                    this.m0 = Utilities.i(f24222, 1.0f, 0.0f);
                    return z5;
                }
            }
        } else {
            boolean X = X();
            this.B0 = X;
            if (X || this.p1 != 0.0f) {
                int M16 = (int) (this.u0.F.bottom - bm.M((this.r2 || hqa.m1) ? 6.0f : 8.0f));
                boolean z12 = wi6.a0;
                ai3 ai3Var4 = this.u0;
                if (z12) {
                    float f25 = ai3Var4.F.left;
                    if (!this.r2 && !hqa.m1) {
                        f8 = 6.0f;
                    }
                    M12 = f25 + bm.M(f8);
                } else {
                    float f26 = ai3Var4.F.right;
                    if (!this.r2 && !hqa.m1) {
                        f8 = 6.0f;
                    }
                    M12 = f26 - bm.M(f8);
                }
                int i15 = (int) M12;
                p0c.q0.setColor(p0c.u0(p0c.X5, this.J4));
                float f27 = i15;
                float f28 = M16;
                canvas.drawCircle(f27, f28, bm.M(7.0f) * this.p1, p0c.q0);
                p0c.q0.setColor(p0c.u0(p0c.N8, this.J4));
                canvas.drawCircle(f27, f28, bm.M(5.0f) * this.p1, p0c.q0);
                float f29 = this.p1;
                if (X) {
                    if (f29 < 1.0f) {
                        float f30 = f29 + 0.10666667f;
                        this.p1 = f30;
                        if (f30 > 1.0f) {
                            this.p1 = 1.0f;
                        }
                        z6 = true;
                    }
                } else if (f29 > 0.0f) {
                    float f31 = f29 - 0.10666667f;
                    this.p1 = f31;
                    if (f31 < 0.0f) {
                        this.p1 = 0.0f;
                    }
                    z6 = true;
                }
            }
        }
        f = 0.10666667f;
        z2 = true;
        z4 = this.w2;
        float f242222 = this.m0;
        if (z4) {
        }
        this.m0 = Utilities.i(f242222, 1.0f, 0.0f);
        return z5;
    }

    public final void I(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        if (f != 0.0f || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                rg0.r(this.V2, this.W2, p0c.U0);
                if (f != 1.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, p0c.U0.getBounds().centerX(), p0c.T0.getBounds().centerY());
                    p0c.U0.setAlpha((int) (f * 255.0f));
                }
                p0c.U0.draw(canvas);
                if (f != 1.0f) {
                    canvas.restore();
                    p0c.U0.setAlpha(xw7.d4);
                }
                invalidate();
                return;
            }
            if (z3) {
                if (!z2) {
                    rg0.r(this.U2, this.W2, p0c.Q0);
                    if (f != 1.0f) {
                        canvas.save();
                        canvas.scale(f2, f2, p0c.Q0.getBounds().centerX(), p0c.T0.getBounds().centerY());
                        p0c.Q0.setAlpha((int) (f * 255.0f));
                    }
                    p0c.Q0.draw(canvas);
                    if (f != 1.0f) {
                        canvas.restore();
                        p0c.Q0.setAlpha(xw7.d4);
                        return;
                    }
                    return;
                }
                rg0.r(this.X2, this.W2, p0c.T0);
                if (z4) {
                    canvas.save();
                    canvas.scale(f2, f2, p0c.T0.getBounds().centerX(), p0c.T0.getBounds().centerY());
                    p0c.T0.setAlpha((int) (255.0f * f));
                } else if (f != 0.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, p0c.T0.getBounds().centerX(), p0c.T0.getBounds().centerY());
                    int i = (int) (255.0f * f);
                    p0c.T0.setAlpha(i);
                    p0c.S0.setAlpha(i);
                }
                p0c.T0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    canvas.save();
                    canvas.translate((1.0f - f) * bm.M(4.0f), 0.0f);
                }
                rg0.r(this.T2, this.W2, p0c.S0);
                p0c.S0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    p0c.T0.setAlpha(xw7.d4);
                } else if (f != 0.0f) {
                    canvas.restore();
                    p0c.T0.setAlpha(xw7.d4);
                    p0c.S0.setAlpha(xw7.d4);
                }
            }
        }
    }

    public final void J(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
        float f2;
        Paint paint;
        boolean z3;
        RectF rectF;
        RectF rectF2;
        boolean z4 = W() || V();
        if (!(this.G3 && this.L3) && this.V3 == 1.0f) {
            return;
        }
        float f3 = (this.S0 != 0 || this.T0) ? this.V3 : 1.0f - this.V3;
        int i4 = xw7.d4;
        if (z2) {
            if (this.T == null) {
                Paint paint2 = new Paint();
                this.T = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                this.T.setStrokeWidth(bm.M(2.0f));
                this.T.setStrokeJoin(Paint.Join.ROUND);
                this.T.setStrokeCap(Paint.Cap.ROUND);
            }
            f2 = 1.0f;
            this.T.setColor(fp2.f(Color.alpha(r14) / 255.0f, p0c.v0(null, p0c.X5, false), fp2.p(p0c.v0(null, p0c.m9, false), xw7.d4)));
        } else {
            f2 = 1.0f;
        }
        if (this.P && this.N.read_inbox_max_id == 0) {
            paint = this.S;
            if (paint == null) {
                paint = new Paint();
                this.S = paint;
            }
            int u0 = p0c.u0(z ? p0c.Nk : p0c.Mk, this.J4);
            paint.setColor(u0);
            p0c.J0.setColor(u0);
            i4 = z ? 30 : 40;
            z3 = true;
        } else {
            paint = (z || this.J0 != 0) ? p0c.v0 : p0c.t0;
            z3 = false;
        }
        StaticLayout staticLayout = this.Y3;
        RectF rectF3 = this.r4;
        if (staticLayout == null || this.S0 == 0) {
            if (this.S0 != 0) {
                staticLayout = this.X3;
            }
            paint.setAlpha((int) ((f2 - this.x3) * i4));
            p0c.J0.setAlpha((int) ((f2 - this.x3) * 255.0f));
            float f4 = i;
            rectF3.set(i2, f4, bm.M(12.666f) + this.O3 + i2, bm.M(20.666f) + i);
            int save = canvas.save();
            if (f != f2) {
                canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
            }
            if (f3 != f2) {
                canvas.scale(f3, f3, rectF3.centerX(), rectF3.centerY());
            }
            if (z4) {
                if (this.t4 == null || (rectF = this.u4) == null || !rectF.equals(rectF3)) {
                    RectF rectF4 = this.u4;
                    if (rectF4 == null) {
                        this.u4 = new RectF(rectF3);
                    } else {
                        rectF4.set(rectF3);
                    }
                    Path path = this.t4;
                    if (path == null) {
                        path = new Path();
                        this.t4 = path;
                    }
                    l8e.a(path, this.u4, bm.M(10.33f));
                }
                canvas.drawPath(this.t4, paint);
                if (z2) {
                    canvas.drawPath(this.t4, this.T);
                }
            } else {
                canvas.drawRoundRect(rectF3, bm.M(11.5f), bm.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, bm.M(11.5f), bm.M(11.5f), this.T);
                }
            }
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(bm.M(6.333f) + i2, bm.O(3.0f) + f4);
                staticLayout.draw(canvas);
                canvas.restore();
            }
            canvas.restoreToCount(save);
        } else {
            paint.setAlpha((int) ((f2 - this.x3) * i4));
            p0c.J0.setAlpha((int) ((f2 - this.x3) * 255.0f));
            float f5 = f3 * 2.0f;
            float f6 = f5 > f2 ? f2 : f5;
            float f7 = f2 - f6;
            float f8 = (i3 * f7) + (i2 * f6);
            float f9 = i;
            rectF3.set(f8, f9, (this.P3 * f7) + (this.O3 * f6) + f8 + bm.M(12.666f), bm.M(20.666f) + i);
            float interpolation = ((f3 <= 0.5f ? a73.g.getInterpolation(f5) : a73.i.getInterpolation(f2 - ((f3 - 0.5f) * 2.0f))) * 0.1f) + f2;
            canvas.save();
            float f10 = interpolation * f;
            canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
            if (z4) {
                if (this.t4 == null || (rectF2 = this.u4) == null || !rectF2.equals(rectF3)) {
                    RectF rectF5 = this.u4;
                    if (rectF5 == null) {
                        this.u4 = new RectF(rectF3);
                    } else {
                        rectF5.set(rectF3);
                    }
                    Path path2 = this.t4;
                    if (path2 == null) {
                        path2 = new Path();
                        this.t4 = path2;
                    }
                    l8e.a(path2, this.u4, bm.M(10.33f));
                }
                canvas.drawPath(this.t4, paint);
                if (z2) {
                    canvas.drawPath(this.t4, this.T);
                }
            } else {
                canvas.drawRoundRect(rectF3, bm.M(11.5f), bm.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, bm.M(11.5f), bm.M(11.5f), this.T);
                }
            }
            if (this.Z3 != null) {
                canvas.save();
                canvas.translate(bm.O(6.333f) + f8, bm.O(3.0f) + f9);
                this.Z3.draw(canvas);
                canvas.restore();
            }
            int alpha = p0c.J0.getAlpha();
            float f11 = alpha;
            p0c.J0.setAlpha((int) (f11 * f6));
            if (this.a4 != null) {
                canvas.save();
                canvas.translate(bm.O(6.333f) + f8, bm.O(3.0f) + ((this.R3 ? bm.M(17.0f) : -bm.M(17.0f)) * f7) + f9);
                this.a4.draw(canvas);
                canvas.restore();
            } else if (this.X3 != null) {
                canvas.save();
                canvas.translate(bm.O(6.333f) + f8, bm.O(3.0f) + ((this.R3 ? bm.M(17.0f) : -bm.M(17.0f)) * f7) + f9);
                this.X3.draw(canvas);
                canvas.restore();
            }
            if (this.Y3 != null) {
                p0c.J0.setAlpha((int) (f11 * f7));
                canvas.save();
                canvas.translate(bm.O(6.333f) + f8, bm.O(3.0f) + ((this.R3 ? -bm.M(17.0f) : bm.M(17.0f)) * f6) + f9);
                this.Y3.draw(canvas);
                canvas.restore();
            }
            p0c.J0.setAlpha(alpha);
            canvas.restore();
        }
        if (z3) {
            p0c.J0.setColor(p0c.v0(null, p0c.Q8, false));
        }
    }

    public boolean K() {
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
    public final CharSequence L() {
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.User Z1;
        String M02;
        int i = this.F0;
        pk7 u1 = pk7.u1(i);
        ArrayList W0 = u1.W0(this.J0);
        this.M0 = W0.size();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = W0.size();
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i2);
            if (!u1.z2(dialog.id)) {
                boolean B = qi3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = qi3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        M0 = u1.M0(Long.valueOf(-j2));
                        user = null;
                        if (M0 == null) {
                            M02 = M0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M02 = moc.z(user) ? wi6.M0(2131749000, null) : bm.V(yx2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M02.length() + length;
                        spannableStringBuilder.append((CharSequence) M02);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new vkc(bm.o(), p0c.u0(p0c.S8, this.J4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        Z1 = u1.Z1(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat a1 = u1.a1(Integer.valueOf((int) (j & 4294967295L)));
                    Z1 = a1 != null ? u1.Z1(Long.valueOf(a1.user_id)) : null;
                }
                user = Z1;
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
        if (pk7.u1(i).g0.C(true) > 0) {
            int max = Math.max(1, pk7.u1(i).g0.C(true));
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append(", ");
            }
            spannableStringBuilder.append(wi6.G(max, "Stories", new Object[0]));
        }
        return sy3.m(spannableStringBuilder, p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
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
    public final CharSequence M() {
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.User Z1;
        String M02;
        pk7 u1 = pk7.u1(this.F0);
        ArrayList arrayList = (ArrayList) u1.x.f(-this.H0);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!u1.z2(dialog.id)) {
                boolean B = qi3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = qi3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        M0 = u1.M0(Long.valueOf(-j2));
                        user = null;
                        if (M0 == null) {
                            M02 = M0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M02 = moc.z(user) ? wi6.M0(2131749000, null) : bm.V(yx2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M02.length() + length;
                        spannableStringBuilder.append((CharSequence) M02);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new vkc(bm.o(), p0c.u0(p0c.S8, this.J4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        Z1 = u1.Z1(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat a1 = u1.a1(Integer.valueOf((int) (j & 4294967295L)));
                    Z1 = a1 != null ? u1.Z1(Long.valueOf(a1.user_id)) : null;
                }
                user = Z1;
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
        return sy3.m(spannableStringBuilder, p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
    }

    public final CharSequence P() {
        hi3 hi3Var = this.N4;
        if (hi3Var == null) {
            hi3Var = new hi3(this);
            this.N4 = hi3Var;
        }
        hi3Var.a(this.F0, this.f1, this.g2);
        this.N4.getClass();
        hi3 hi3Var2 = this.N4;
        this.M4 = hi3Var2.c;
        this.f0 = hi3Var2.d;
        return hi3Var2.g;
    }

    public final ColorFilter Q(int i, int i2) {
        ColorFilter[] colorFilterArr = this.X4;
        if (colorFilterArr == null) {
            this.Y4 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.X4 = colorFilterArr;
        }
        if (i2 != this.Y4[i] || colorFilterArr[i] == null) {
            this.Y4[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.X4[i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, ii3] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.text.Spannable, android.text.SpannableString, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.CharSequence] */
    public final SpannableStringBuilder R(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence N2;
        TLRPC.Message message;
        CharSequence charSequence2;
        String G;
        SpannableStringBuilder valueOf;
        fc7 captionMessage = getCaptionMessage();
        fc7 fc7Var = this.f1;
        CharSequence charSequence3 = fc7Var != null ? fc7Var.v : null;
        this.e0 = true;
        if (!TextUtils.isEmpty(str)) {
            return O(i, str, charSequence);
        }
        fc7 fc7Var2 = this.f1;
        TLRPC.Message message2 = fc7Var2.k;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence4 = fc7Var2.w;
            if (charSequence4 == null || ((message2.action instanceof TLRPC.TL_messageActionTopicCreate) && this.P)) {
                charSequence4 = fc7Var2.v;
            }
            if (fc7.N4(fc7Var2)) {
                valueOf = O(i, charSequence4, charSequence);
                if (this.f1.j2[0] instanceof ms4) {
                    int i2 = this.F0;
                    TLRPC.TL_forumTopic g = pk7.u1(i2).j4.g(-fc7.E0(this.f1.k), fc7.f2(i2, this.f1.k, true, false));
                    if (g != null) {
                        ((ms4) this.f1.j2[0]).b(g.icon_color);
                    }
                }
            } else {
                this.e0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence4);
            }
            if (z) {
                v(valueOf);
            }
            return valueOf;
        }
        if (captionMessage != null && (captionMessage.z != null || fc7.E2(captionMessage.k))) {
            CharSequence charSequence5 = captionMessage.z;
            String charSequence6 = charSequence5 != null ? charSequence5.toString() : captionMessage.k.message;
            String l0 = fc7.b5(captionMessage.k) ? l0() : !this.V ? "" : fc7.V4(captionMessage.k) ? "📹 " : fc7.b5(captionMessage.k) ? "🎤 " : captionMessage.S3() ? "🎧 " : fc7.b4(captionMessage.k) ? "🖼 " : "📎 ";
            if (captionMessage.w2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.d2;
                int measuredWidth = getMeasuredWidth() - bm.M(this.I + 47);
                if (this.W) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.a0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.a0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.c2) {
                    charSequence7 = bm.R(charSequence7, (String) captionMessage.b2.get(0), measuredWidth, this.a0);
                }
                return new SpannableStringBuilder(l0).append(charSequence7);
            }
            int length = charSequence6.length();
            CharSequence charSequence8 = charSequence6;
            if (length > 150) {
                charSequence8 = charSequence6.subSequence(0, xw7.f2);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.g6();
            uz6.i(captionMessage.k.entities, charSequence8, spannableString, xw7.m4);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.a0;
                uz6.a(arrayList, spannableString, textPaint != null ? textPaint.getFontMetricsInt() : null);
            }
            CharSequence append = new SpannableStringBuilder(l0).append(bm.N2(spannableString));
            if (z) {
                append = v(append);
            }
            return O(i, append, charSequence);
        }
        fc7 fc7Var3 = this.f1;
        TLRPC.Message message4 = fc7Var3.k;
        TL_iv.RichMessage richMessage = message4.rich_message;
        k0c k0cVar = this.J4;
        if (richMessage != null) {
            boolean U2 = richMessage.blocks.size() == 1 ? fc7.U2(this.f1.k.rich_message.blocks.get(0)) : false;
            SpannableStringBuilder O = O(i, this.f1.v, charSequence);
            if (U2 && !W()) {
                try {
                    O.setSpan(new fs4(p0c.j9, k0cVar), this.W ? charSequence.length() + 2 : 0, O.length(), 33);
                    return O;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            return O;
        }
        if (message4.media == null || fc7Var3.P3()) {
            fc7 fc7Var4 = this.f1;
            String str2 = fc7Var4.k.message;
            if (str2 == null) {
                return new SpannableStringBuilder();
            }
            if (fc7Var4.w2()) {
                CharSequence charSequence9 = this.f1.d2;
                N2 = str2;
                if (charSequence9 != null) {
                    N2 = charSequence9;
                }
                int measuredWidth2 = getMeasuredWidth() - bm.M(this.I + 33);
                if (this.W) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth2 = (int) (measuredWidth2 - this.a0.measureText(charSequence.toString()));
                    }
                    measuredWidth2 = (int) (measuredWidth2 - this.a0.measureText(": "));
                }
                if (measuredWidth2 > 0) {
                    N2 = bm.R(N2, (String) this.f1.b2.get(0), measuredWidth2, this.a0);
                }
            } else {
                int length2 = str2.length();
                CharSequence charSequence10 = str2;
                if (length2 > 150) {
                    charSequence10 = str2.subSequence(0, xw7.f2);
                }
                N2 = bm.N2(charSequence10);
            }
            ?? spannableString2 = new SpannableString(N2);
            fc7 fc7Var5 = this.f1;
            if (fc7Var5 != null) {
                fc7Var5.g6();
            }
            fc7 fc7Var6 = this.f1;
            Pattern pattern = uz6.U1;
            uz6.i(fc7Var6.k.entities, fc7Var6.v, spannableString2, xw7.m4);
            fc7 fc7Var7 = this.f1;
            if (fc7Var7 != null && (message = fc7Var7.k) != null) {
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                TextPaint textPaint2 = this.a0;
                uz6.a(arrayList2, spannableString2, textPaint2 != null ? textPaint2.getFontMetricsInt() : null);
            }
            if (z) {
                spannableString2 = v(spannableString2);
            }
            return O(i, spannableString2, charSequence);
        }
        this.a0 = p0c.E0[this.E0 ? 1 : 0];
        int i3 = p0c.i9;
        fc7 fc7Var8 = this.f1;
        TLRPC.MessageMedia messageMedia = fc7Var8.k.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
            if (tL_textWithEntities == null || tL_textWithEntities.entities == null) {
                charSequence2 = pi3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities.text, true);
            } else {
                SpannableString spannableString3 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                uz6.i(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString3, -1);
                uz6.a(tL_messageMediaPoll.poll.question.entities, spannableString3, p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt());
                charSequence2 = pi3.a(R.drawable.dialog_media_poll_20, spannableString3, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
            if (tL_textWithEntities3 == null || tL_textWithEntities3.entities == null) {
                charSequence2 = pi3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities3.text, true);
            } else {
                SpannableString spannableString4 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                uz6.i(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString4, -1);
                uz6.a(tL_messageMediaToDo.todo.title.entities, spannableString4, p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt());
                charSequence2 = pi3.a(R.drawable.dialog_media_checklist_20, spannableString4, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            charSequence2 = pi3.a(R.drawable.dialog_media_game_20, messageMedia.game.title, true);
        } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            charSequence2 = messageMedia.title;
        } else if (fc7Var8.D == 14) {
            charSequence2 = o40.k("🎧 \u2068", fc7Var8.A1(true), " - ", this.f1.C1(true), "\u2069");
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
            charSequence2 = fbb.U0(wi6.a0(null, null, 2131753934, this.S1 ? size > 1 ? wi6.G(size, "Media", new Object[0]) : wi6.M0(2131753918, null) : size > 1 ? wi6.G(size, "Photos", new Object[0]) : wi6.M0(2131753933, null)));
            i3 = p0c.j9;
        } else if (this.R1 > 1) {
            boolean z2 = this.S1;
            ArrayList arrayList3 = this.g1;
            if (z2) {
                G = wi6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]);
            } else {
                G = wi6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
            }
            charSequence2 = G;
            i3 = p0c.j9;
        } else {
            charSequence2 = charSequence3.toString();
            i3 = p0c.j9;
        }
        if (charSequence2 instanceof String) {
            charSequence2 = ((String) charSequence2).replace('\n', ' ');
        }
        if (fc7.b5(this.f1.k) && TextUtils.isEmpty(this.f1.k.message)) {
            charSequence2 = new SpannableStringBuilder(l0()).append(charSequence2);
        }
        if (z) {
            charSequence2 = v(charSequence2);
        }
        SpannableStringBuilder O2 = O(i, charSequence2, charSequence);
        if (!W()) {
            try {
                O2.setSpan(new fs4(i3, k0cVar), this.W ? charSequence.length() + 2 : 0, O2.length(), 33);
                return O2;
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        return O2;
    }

    public final boolean S() {
        xcd xcdVar = this.t0;
        return (xcdVar == null || ((ArrayList) xcdVar.c).isEmpty()) ? false : true;
    }

    public final boolean T() {
        if (bf2.Y(this.g2)) {
            return !this.e1;
        }
        if (this.P) {
            return this.a1;
        }
        TLRPC.Chat chat = this.g2;
        return (chat != null && chat.forum && this.N == null) ? !this.d1 : this.Z0;
    }

    public final boolean U() {
        return this.J0 > 0;
    }

    public final boolean V() {
        return this.J0 != 0;
    }

    public boolean W() {
        TLRPC.Chat chat;
        if (U() || this.P0 || (chat = this.g2) == null) {
            return false;
        }
        if (!chat.forum) {
            if (!bf2.p0(chat)) {
                return false;
            }
            if (!bf2.A(this.F0, this.g2, 24)) {
                return false;
            }
        }
        return !this.P;
    }

    public final boolean X() {
        TLRPC.User user;
        if (W() || this.u0.w || (user = this.f2) == null || user.self) {
            return false;
        }
        TLRPC.UserStatus userStatus = user.status;
        int i = this.F0;
        if (userStatus != null && userStatus.expires <= 0 && pk7.u1(i).c0.containsKey(Long.valueOf(this.f2.id))) {
            return true;
        }
        TLRPC.UserStatus userStatus2 = this.f2.status;
        return userStatus2 != null && userStatus2.expires > ConnectionsManager.getInstance(i).getCurrentTime();
    }

    public final boolean Y(float f) {
        return !wi6.a0 ? f >= 0.0f && f < ((float) bm.M(60.0f)) : f >= ((float) (getMeasuredWidth() - bm.M(60.0f))) && f < ((float) getMeasuredWidth());
    }

    public final void Z(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.y3 == z) {
            if (getIsPinned()) {
                return;
            }
            this.y3 = false;
        } else {
            this.y3 = z;
            if (z2) {
                this.x3 = z ? 0.0f : 1.0f;
            } else {
                this.x3 = z ? 1.0f : 0.0f;
            }
            invalidate();
        }
    }

    public final void a0() {
        boolean z = hqa.n1;
        this.m1 = z;
        float f = z ? 0.0f : 1.0f;
        this.D1 = f;
        this.a2.o = f;
        this.t1 = 0.0f;
        this.x1 = false;
        this.x3 = (getIsPinned() && this.y3) ? 1.0f : 0.0f;
        this.w3 = true;
        this.o1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        om omVar = this.n4;
        if (omVar != null && this.w3) {
            omVar.a();
        }
        om omVar2 = this.o4;
        if (omVar2 == null || !this.w3) {
            return;
        }
        omVar2.a();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.S8));
        hashSet.add(Integer.valueOf(p0c.c9));
        hashSet.add(Integer.valueOf(p0c.a9));
        hashSet.add(Integer.valueOf(p0c.i9));
        hashSet.add(Integer.valueOf(p0c.R8));
        hashSet.add(Integer.valueOf(p0c.d9));
        hashSet.add(Integer.valueOf(p0c.j9));
        hashSet.add(Integer.valueOf(p0c.e9));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.e7));
        hashSet.add(Integer.valueOf(p0c.X8));
        hashSet.add(Integer.valueOf(p0c.W8));
        hashSet.add(Integer.valueOf(p0c.S5));
        hashSet.add(Integer.valueOf(p0c.m9));
        hashSet.add(Integer.valueOf(p0c.T8));
        hashSet.add(Integer.valueOf(p0c.h9));
        hashSet.add(Integer.valueOf(p0c.g9));
        hashSet.add(Integer.valueOf(p0c.f9));
        hashSet.add(Integer.valueOf(p0c.b9));
        hashSet.add(Integer.valueOf(p0c.t9));
        hashSet.add(Integer.valueOf(p0c.xi));
        hashSet.add(Integer.valueOf(p0c.Bi));
        hashSet.add(Integer.valueOf(p0c.P8));
        hashSet.add(Integer.valueOf(p0c.O8));
        hashSet.add(Integer.valueOf(p0c.uk));
        hashSet.add(Integer.valueOf(p0c.vk));
        hashSet.add(Integer.valueOf(p0c.N8));
        hashSet.add(Integer.valueOf(p0c.Nk));
        hashSet.add(Integer.valueOf(p0c.Mk));
        hashSet.add(Integer.valueOf(p0c.Q8));
    }

    public final void b0(boolean z, boolean z2) {
        if (this.q2 == null) {
            if (!z) {
                return;
            }
            cb cbVar = new cb(this, getContext(), this.J4, (byte) 1);
            this.q2 = cbVar;
            cbVar.b(-1, p0c.X5, p0c.e7);
            this.q2.setDrawUnchecked(false);
            this.q2.setDrawBackgroundAsArc(3);
            addView(this.q2);
        }
        this.q2.a(z, z2);
        D();
    }

    public final void c0(long j, fc7 fc7Var, int i, boolean z, boolean z2) {
        if (this.H0 != j) {
            this.x4 = -1;
        }
        this.H0 = j;
        this.B4 = System.currentTimeMillis();
        this.f1 = fc7Var;
        this.u2 = z;
        this.N0 = false;
        this.R0 = i;
        if (fc7Var != null) {
            int i2 = fc7Var.k.edit_date;
        }
        this.S0 = 0;
        this.T0 = false;
        this.l1 = fc7Var != null ? fc7Var.i1() : 0;
        this.U0 = 0;
        this.V0 = 0;
        this.W0 = 0;
        this.X0 = fc7Var != null && fc7Var.P4();
        fc7 fc7Var2 = this.f1;
        if (fc7Var2 != null) {
            this.Y0 = fc7Var2.k.send_state;
        }
        h0(0, z2);
    }

    public final void d0(TLRPC.Dialog dialog, int i, int i2) {
        byte b = 0;
        if (this.H0 != dialog.id) {
            ValueAnimator valueAnimator = this.A4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.A4.cancel();
            }
            this.z4 = false;
            this.x4 = -1;
        }
        this.H0 = dialog.id;
        this.B4 = System.currentTimeMillis();
        this.N0 = true;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            this.K0 = dialog.community_id;
        } else {
            this.K0 = 0L;
        }
        if (dialog instanceof TLRPC.TL_dialogFolder) {
            this.J0 = ((TLRPC.TL_dialogFolder) dialog).folder.id;
            h99 h99Var = this.e2;
            if (h99Var != null) {
                h99Var.H = this;
                h99Var.h();
            }
        } else {
            this.J0 = 0;
        }
        this.j1 = i;
        boolean z = i == 3;
        Runnable runnable = this.Z4;
        if (z != (runnable != null)) {
            if (z) {
                this.Z4 = xw7.f(this.F0).h(this, xw7.o3, new zh3(this, b));
            } else if (runnable != null) {
                runnable.run();
                this.Z4 = null;
            }
        }
        if (this.t0 == null) {
            xcd xcdVar = new xcd();
            xcdVar.b = new ArrayList();
            xcdVar.c = new ArrayList();
            xcdVar.d = null;
            xcdVar.a = this;
            this.t0 = xcdVar;
        }
        this.k1 = i2;
        this.l1 = 0;
        if (h0(0, false)) {
            requestLayout();
        }
        B();
        A();
        z();
        D();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.P && !this.F && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.u0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(TLRPC.TL_forumTopic tL_forumTopic, long j, fc7 fc7Var, boolean z, boolean z2) {
        h99 h99Var;
        this.N = tL_forumTopic;
        this.P = tL_forumTopic != null;
        if (this.H0 != j) {
            this.x4 = -1;
        }
        Drawable drawable = fc7Var.j2[0];
        if (drawable instanceof ms4) {
            ((ms4) drawable).b(tL_forumTopic.icon_color);
        }
        this.H0 = j;
        this.B4 = System.currentTimeMillis();
        this.f1 = fc7Var;
        this.N0 = false;
        this.g0 = z;
        this.R0 = fc7Var.k.date;
        this.T0 = false;
        this.l1 = fc7Var.i1();
        this.X0 = fc7Var.P4();
        fc7 fc7Var2 = this.f1;
        if (fc7Var2 != null) {
            this.Y0 = fc7Var2.k.send_state;
        }
        if (!z2) {
            this.x4 = -1;
        }
        if (tL_forumTopic != null) {
            this.g1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.N;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (h99Var = this.e2) != null) {
            h99Var.H = this;
            h99Var.h();
        }
        h0(0, z2);
    }

    public final void f0(int i, fc7 fc7Var) {
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = fc7Var.p0;
        TLObject tLObject = fc7Var.n0;
        if (fc7Var.H4()) {
            TL_stories.StoryItem storyItem = fc7Var.k.media.storyItem;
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
        TLRPC.PhotoSize T = uf4.T(arrayList);
        if (T == null) {
            T = uf4.y(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize y = uf4.y(arrayList, bm.b1(false), false, null, true);
        TLRPC.PhotoSize photoSize = T != y ? y : null;
        if (photoSize == null || !ot3.q(this.F0).d(fc7Var)) {
            photoSize = T;
        }
        if (T != null) {
            this.S1 = this.S1 || fc7.V4(fc7Var.k) || fc7Var.q4();
            int i2 = this.R1;
            if (i2 < 3) {
                this.R1 = i2 + 1;
                this.W1[i] = (fc7.V4(fc7Var.k) || fc7Var.q4()) && !fc7Var.y2();
                this.X1[i] = fc7Var.y2();
                int i3 = (fc7Var.D != 1 || photoSize == null) ? 0 : photoSize.size;
                String str = fc7Var.y2() ? "5_5_b" : "20_20";
                ImageReceiver[] imageReceiverArr = this.V1;
                imageReceiverArr[i].X(gu5.f(photoSize, tLObject), str, gu5.f(T, tLObject), str, null, i3, null, fc7Var, 0);
                imageReceiverArr[i].o0(bm.M(fc7Var.q4() ? 18.0f : 2.0f));
                this.V = false;
            }
        }
    }

    public final void g0() {
        h99 h99Var = this.e2;
        if (h99Var != null) {
            if (this.P) {
                h99Var.K = bm.M(24.0f);
                this.e2.L = bm.M(24.0f);
                this.e2.M = 0.0f;
            } else {
                ai3 ai3Var = this.u0;
                RectF rectF = ai3Var.F;
                RectF rectF2 = ai3Var.F;
                h99Var.K = rectF.centerY();
                this.e2.L = rectF2.centerX();
                this.e2.M = rectF2.width() / 2.0f;
                if (!pk7.u1(this.F0).Q1().h.isEmpty()) {
                    this.e2.M -= bm.O(3.5f);
                }
                h99 h99Var2 = this.e2;
                this.Y1.p();
                h99Var2.getClass();
            }
            h99 h99Var3 = this.e2;
            if (h99Var3.E || h99Var3.I == null) {
                return;
            }
            AnimatorSet animatorSet = h99Var3.B;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                h99Var3.B.cancel();
            }
            h99Var3.E = true;
            h99Var3.F = true;
            h99Var3.D = 0.0f;
            h99Var3.I.getTranslationY();
            Typeface typeface = bm.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new f99(h99Var3, (byte) 3));
            ofFloat.setInterpolator(a73.h);
            ofFloat.setDuration(250L);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new f99(h99Var3, (byte) 4));
            a73 a73Var = a73.j;
            ofFloat2.setInterpolator(a73Var);
            ofFloat2.setDuration(150L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new f99(h99Var3, (byte) 5));
            ofFloat3.setInterpolator(a73Var);
            ofFloat3.setDuration(135L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            h99Var3.B = animatorSet2;
            animatorSet2.addListener(new o29((Object) h99Var3, (byte) 3));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3);
            animatorSet3.setStartDelay(180L);
            h99Var3.B.playTogether(ofFloat, animatorSet3);
            h99Var3.B.start();
        }
    }

    public float getClipProgress() {
        return this.t1;
    }

    public int getCurrentDialogFolderId() {
        return this.J0;
    }

    public long getDialogId() {
        return this.H0;
    }

    public boolean getHasUnread() {
        return this.S0 != 0 || this.T0;
    }

    public boolean getIsMuted() {
        return this.Z0;
    }

    public boolean getIsPinned() {
        return this.A3 || this.B3;
    }

    public fc7 getMessage() {
        return this.f1;
    }

    public int getMessageId() {
        return this.l1;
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
        fc7 fc7Var;
        TLRPC.Message message2;
        TLRPC.User Z1;
        fc7 fc7Var2;
        TLRPC.Message message3;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Message message4;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        TLRPC.MessageFwdHeader messageFwdHeader4;
        fc7 fc7Var3 = this.f1;
        if (fc7Var3 != null) {
            long d1 = fc7Var3.d1();
            int i = this.F0;
            long e = znc.h(i).e();
            if (!this.r0 && this.H0 == e) {
                long T1 = this.f1.T1();
                if (T1 != e) {
                    if (T1 != 2666000) {
                        TLRPC.Message message5 = this.f1.k;
                        if (message5 != null && (messageFwdHeader4 = message5.fwd_from) != null) {
                            long n = qi3.n(messageFwdHeader4.saved_from_id);
                            if (n == 0) {
                                n = qi3.n(this.f1.k.fwd_from.from_id);
                            }
                            if (n > 0) {
                            }
                        }
                        d1 = T1;
                    }
                }
            }
            if (this.r0 && (message4 = this.f1.k) != null && (messageFwdHeader3 = message4.fwd_from) != null) {
                d1 = qi3.n(messageFwdHeader3.saved_from_id);
                if (d1 == 0) {
                    d1 = qi3.n(this.f1.k.fwd_from.from_id);
                }
            }
            if (qi3.D(d1)) {
                user = pk7.u1(i).Z1(Long.valueOf(d1));
                M0 = null;
            } else {
                M0 = pk7.u1(i).M0(Long.valueOf(-d1));
                user = null;
            }
            long j = this.H0;
            if (j != e) {
                if (j == 489000 && (fc7Var2 = this.f1) != null && (message3 = fc7Var2.k) != null && (messageFwdHeader2 = message3.fwd_from) != null) {
                    String str3 = messageFwdHeader2.from_name;
                    if (str3 != null) {
                        return bm.V(str3);
                    }
                    long n2 = qi3.n(messageFwdHeader2.from_id);
                    if (qi3.D(n2)) {
                        return moc.r(pk7.u1(i).Z1(Long.valueOf(n2)));
                    }
                    TLRPC.Chat M02 = pk7.u1(i).M0(Long.valueOf(-n2));
                    return M02 == null ? "" : M02.title;
                }
                if (this.f1.Y3() && user != null) {
                    return wi6.M0(2131750417, null);
                }
                if (!this.r0 && (fc7Var = this.f1) != null && (message2 = fc7Var.k) != null && (message2.from_id instanceof TLRPC.TL_peerUser) && (Z1 = pk7.u1(i).Z1(Long.valueOf(this.f1.k.from_id.user_id))) != null) {
                    return bm.V(moc.k(Z1, true).replace("\n", ""));
                }
                fc7 fc7Var4 = this.f1;
                return (fc7Var4 == null || (message = fc7Var4.k) == null || (messageFwdHeader = message.fwd_from) == null || (str2 = messageFwdHeader.from_name) == null) ? user != null ? (this.r2 || hqa.m1) ? moc.z(user) ? wi6.M0(2131749000, null) : bm.V(yx2.m(0, user.first_name, user.last_name).replace("\n", "")) : bm.V(moc.k(user, true).replace("\n", "")) : (M0 == null || (str = M0.title) == null) ? "DELETED" : bm.V(str.replace("\n", "")) : bm.V(str2);
            }
            if (user != null) {
                return bm.V(moc.k(user, true).replace("\n", ""));
            }
            if (M0 != null) {
                return bm.V(M0.title.replace("\n", ""));
            }
        }
        return null;
    }

    public long getStarsPrice() {
        return this.p2;
    }

    @Override // android.view.View
    public float getTranslationX() {
        return this.w1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0a90  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0a9c  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0b06  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0b08  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0a9e  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0a92  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ab  */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v16 */
    /* JADX WARN: Type inference failed for: r27v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h0(int i, boolean z) {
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
        fc7 fc7Var;
        boolean z13;
        boolean z14;
        float f;
        int M;
        TLRPC.User user;
        boolean z15;
        TLRPC.Chat chat;
        boolean z16;
        String str;
        TLRPC.Chat M0;
        fc7 fc7Var2;
        ArrayList o3;
        fc7 fc7Var3;
        boolean z17;
        boolean z18;
        boolean z19;
        fc7 fc7Var4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TLRPC.Chat chat2;
        HashMap hashMap;
        fc7 fc7Var5;
        long j3;
        boolean z20;
        int i11;
        vj7 vj7Var;
        int i12;
        vj7 vj7Var2;
        ji3 ji3Var;
        vj7 vj7Var3;
        String str2;
        boolean z21;
        boolean z22;
        fc7 fc7Var6;
        int i13;
        fc7 fc7Var7;
        boolean W = W();
        this.l0 = 0;
        di3 di3Var = this.G0;
        ImageReceiver imageReceiver4 = this.Y1;
        ad0 ad0Var = this.a2;
        int i14 = this.F0;
        if (di3Var != null) {
            this.R0 = di3Var.h;
            byte b = di3Var.d;
            this.X0 = b != 0;
            this.S0 = b;
            this.A3 = di3Var.e;
            this.Z0 = di3Var.f;
            this.d1 = false;
            this.e1 = false;
            ad0Var.j(di3Var.c, di3Var.a, null, null);
            if (this.F) {
                imageReceiver4.c0(null, "50_50", this.G, null, 0L);
            } else {
                imageReceiver4.c0(null, "50_50", ad0Var, null, 0L);
            }
            int i15 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.V1;
                if (i15 >= imageReceiverArr.length) {
                    break;
                }
                imageReceiverArr[i15].e0(null);
                i15++;
            }
            this.y = false;
            this.E = false;
            imageReceiver4.o0(bm.M(26.0f));
            this.b1 = false;
            z15 = false;
            z8 = false;
            z9 = false;
            f = 0.0f;
        } else {
            int i16 = this.S0;
            boolean z23 = this.V0 != 0;
            boolean z24 = this.T0;
            this.d1 = false;
            this.e1 = false;
            this.H4 = -1;
            boolean z25 = this.N0;
            int[] iArr = sbc.w;
            boolean z26 = z23;
            if (z25) {
                j = 0;
                TLRPC.Dialog dialog = (TLRPC.Dialog) pk7.u1(i14).T.f(this.H0);
                if (dialog != null) {
                    this.H4 = dialog.read_outbox_max_id;
                    this.l0 = dialog.ttl_period;
                    if (i == 0) {
                        this.h1 = pk7.u1(i14).x0.f(dialog.id) != null;
                        ArrayList arrayList = (ArrayList) pk7.u1(i14).U.f(dialog.id);
                        this.g1 = arrayList;
                        fc7 fc7Var8 = (arrayList == null || arrayList.size() <= 0) ? null : (fc7) this.g1.get(0);
                        this.f1 = fc7Var8;
                        this.X0 = fc7Var8 != null && fc7Var8.P4();
                        TLRPC.Chat M02 = pk7.u1(i14).M0(Long.valueOf(-dialog.id));
                        if (M02 == null || !(M02.forum || (M02.monoforum && bf2.A(i14, M02, 24)))) {
                            imageReceiver = imageReceiver4;
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                this.S0 = en7.a0(i14).M;
                                this.U0 = 0;
                                this.V0 = 0;
                                this.W0 = 0;
                            } else {
                                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                                    z22 = true;
                                    nh6 Q0 = pk7.u1(i14).Q0(-dialog.id);
                                    this.S0 = Q0.a;
                                    this.U0 = Q0.b;
                                    this.V0 = Q0.c;
                                    this.W0 = Q0.d;
                                    this.e1 = Q0.e;
                                } else {
                                    z22 = true;
                                    this.S0 = dialog.unread_count;
                                    this.U0 = dialog.unread_mentions_count;
                                    this.V0 = dialog.unread_reactions_count;
                                    this.W0 = dialog.unread_poll_votes_count;
                                }
                                if (bf2.p0(M02)) {
                                    this.U0 = 0;
                                }
                                this.T0 = dialog.unread_mark;
                                fc7Var6 = this.f1;
                                if (fc7Var6 != null) {
                                    int i17 = fc7Var6.k.edit_date;
                                }
                                this.R0 = dialog.last_message_date;
                                i13 = this.j1;
                                if (i13 != 7 || i13 == 8) {
                                    vj7 vj7Var4 = pk7.u1(i14).N[this.j1 != 8 ? z22 ? 1 : 0 : (char) 0];
                                    this.A3 = (vj7Var4 != null || vj7Var4.j.indexOfKey(dialog.id) < 0) ? false : z22 ? 1 : 0;
                                } else {
                                    this.A3 = (this.J0 == 0 && dialog.pinned) ? z22 ? 1 : 0 : false;
                                }
                                fc7Var7 = this.f1;
                                z21 = z22;
                                if (fc7Var7 != null) {
                                    this.Y0 = fc7Var7.k.send_state;
                                    z21 = z22;
                                }
                            }
                        } else {
                            imageReceiver = imageReceiver4;
                            pk7.u1(i14).j4.i(M02.id);
                            this.S0 = iArr[0];
                            this.U0 = iArr[1];
                            this.V0 = iArr[2];
                            this.d1 = iArr[3] != 0;
                            this.W0 = iArr[4];
                        }
                        z22 = true;
                        if (bf2.p0(M02)) {
                        }
                        this.T0 = dialog.unread_mark;
                        fc7Var6 = this.f1;
                        if (fc7Var6 != null) {
                        }
                        this.R0 = dialog.last_message_date;
                        i13 = this.j1;
                        if (i13 != 7) {
                        }
                        vj7 vj7Var42 = pk7.u1(i14).N[this.j1 != 8 ? z22 ? 1 : 0 : (char) 0];
                        this.A3 = (vj7Var42 != null || vj7Var42.j.indexOfKey(dialog.id) < 0) ? false : z22 ? 1 : 0;
                        fc7Var7 = this.f1;
                        z21 = z22;
                        if (fc7Var7 != null) {
                        }
                    } else {
                        z21 = true;
                        imageReceiver = imageReceiver4;
                    }
                } else {
                    z21 = true;
                    imageReceiver = imageReceiver4;
                    this.S0 = 0;
                    this.U0 = 0;
                    this.V0 = 0;
                    this.W0 = 0;
                    this.R0 = 0;
                    this.h1 = false;
                }
                z2 = z21;
                if (this.H0 != 0) {
                    int i18 = lx9.S;
                    z2 = z21;
                }
            } else {
                z2 = 1;
                imageReceiver = imageReceiver4;
                j = 0;
                this.A3 = false;
            }
            TLRPC.TL_forumTopic tL_forumTopic = this.N;
            if (tL_forumTopic != null) {
                this.S0 = tL_forumTopic.unread_count;
                this.U0 = tL_forumTopic.unread_mentions_count;
                this.V0 = tL_forumTopic.unread_reactions_count;
                this.W0 = tL_forumTopic.unread_poll_votes_count;
            }
            if (this.j1 == 2) {
                this.A3 = false;
            }
            xcd xcdVar = this.t0;
            if (xcdVar != null) {
                boolean isEmpty = ((ArrayList) xcdVar.c).isEmpty();
                xcd xcdVar2 = this.t0;
                int i19 = this.j1;
                z3 = false;
                long j4 = this.H0;
                ii3 ii3Var = (ii3) xcdVar2.a;
                ArrayList arrayList2 = (ArrayList) xcdVar2.b;
                ArrayList arrayList3 = (ArrayList) xcdVar2.c;
                k5 a = k5.a(i14);
                pk7 u1 = pk7.u1(i14);
                z4 = z24;
                vj7[] vj7VarArr = u1.N;
                if (u1.o4 && znc.h(a.a).p()) {
                    ArrayList arrayList4 = u1.I0;
                    if (i19 == 7) {
                        vj7Var = vj7VarArr[0];
                        i11 = 8;
                    } else {
                        i11 = 8;
                        vj7Var = i19 == 8 ? vj7VarArr[z2] : null;
                    }
                    arrayList2.clear();
                    imageReceiver2 = imageReceiver;
                    if (i19 == 0 || i19 == 7 || i19 == i11) {
                        int i20 = 0;
                        while (i20 < arrayList4.size()) {
                            vj7 vj7Var5 = (vj7) arrayList4.get(i20);
                            if (vj7Var5 != null) {
                                vj7Var2 = vj7Var;
                                i12 = i20;
                                if (vj7Var5 != vj7Var2 && vj7Var5.m >= 0 && vj7Var5.a(a, j4)) {
                                    arrayList2.add(vj7Var5);
                                }
                            } else {
                                i12 = i20;
                                vj7Var2 = vj7Var;
                            }
                            i20 = i12 + 1;
                            vj7Var = vj7Var2;
                        }
                    }
                    int i21 = 0;
                    z20 = false;
                    while (i21 < arrayList3.size()) {
                        ji3 ji3Var2 = (ji3) arrayList3.get(i21);
                        int i22 = 0;
                        while (true) {
                            if (i22 >= arrayList2.size()) {
                                vj7Var3 = null;
                                break;
                            }
                            if (((vj7) arrayList2.get(i22)).a == ji3Var2.a) {
                                vj7Var3 = (vj7) arrayList2.get(i22);
                                break;
                            }
                            i22++;
                        }
                        if (vj7Var3 == null) {
                            arrayList3.remove(i21);
                            i21--;
                        } else {
                            if (vj7Var3.m != ji3Var2.b || ((str2 = vj7Var3.b) != null && ji3Var2.c != null && str2.length() != ji3Var2.c.i().length())) {
                                arrayList3.set(i21, ji3.b(ii3Var, vj7Var3));
                            }
                            i21++;
                        }
                        z20 = z2;
                        i21++;
                    }
                    for (int i23 = 0; i23 < arrayList2.size(); i23++) {
                        vj7 vj7Var6 = (vj7) arrayList2.get(i23);
                        int i24 = 0;
                        while (true) {
                            if (i24 >= arrayList3.size()) {
                                ji3Var = null;
                                break;
                            }
                            if (((ji3) arrayList3.get(i24)).a == vj7Var6.a) {
                                ji3Var = (ji3) arrayList3.get(i24);
                                break;
                            }
                            i24++;
                        }
                        if (ji3Var == null) {
                            arrayList3.add(i23, ji3.b(ii3Var, vj7Var6));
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
                    z5 = isEmpty != ((ArrayList) this.t0.c).isEmpty() ? z2 : false;
                    z6 = z5;
                    z7 = z2;
                    if (i == 0) {
                        TLRPC.User user2 = this.f2;
                        if (user2 != null && !pk7.L2(user2) && !this.f2.bot && (i & 4) != 0) {
                            this.f2 = pk7.u1(i14).Z1(Long.valueOf(this.f2.id));
                            if (this.B0 != X()) {
                                z7 = z2;
                            }
                        }
                        int i25 = pk7.w5;
                        if ((524288 & i) != 0) {
                            TLRPC.User user3 = this.f2;
                            om omVar = this.n4;
                            if (user3 != null) {
                                TLRPC.User Z1 = pk7.u1(i14).Z1(Long.valueOf(this.f2.id));
                                this.f2 = Z1;
                                if (Z1 == null || qi3.f(Z1.emoji_status) == j) {
                                    this.D2 = true;
                                    omVar.g(pv8.d().e, z);
                                    omVar.m(z3, z);
                                } else {
                                    this.D2 = z2;
                                    omVar.j(qi3.f(this.f2.emoji_status), z);
                                    omVar.m(qi3.A(this.f2.emoji_status), z);
                                }
                                j3 = qi3.c(this.f2);
                                z7 = true;
                            } else {
                                j3 = j;
                            }
                            if (this.g2 != null) {
                                TLRPC.Chat M03 = pk7.u1(i14).M0(Long.valueOf(this.g2.id));
                                this.g2 = M03;
                                if (M03 == null || qi3.f(M03.emoji_status) == j) {
                                    this.D2 = true;
                                    omVar.g(pv8.d().e, z);
                                    omVar.m(false, z);
                                } else {
                                    this.D2 = true;
                                    omVar.j(qi3.f(this.g2.emoji_status), z);
                                    omVar.m(qi3.A(this.g2.emoji_status), z);
                                }
                                j3 = qi3.c(this.g2);
                                z7 = true;
                            }
                            boolean z27 = this.k4;
                            om omVar2 = this.o4;
                            if (j3 != j) {
                                z27 = !z27;
                                omVar2.j(j3, z);
                            } else {
                                omVar2.g(null, z);
                            }
                            z17 = z7;
                            z18 = z27;
                        } else {
                            z17 = z7;
                            z18 = false;
                        }
                        if ((this.N0 || this.P) && (i & 64) != 0) {
                            CharSequence E1 = pk7.u1(i14).E1(this.H0, getTopicId(), true);
                            CharSequence charSequence = this.i2;
                            if (charSequence == null ? E1 != null : !(E1 != null && charSequence.equals(E1))) {
                                z18 = true;
                            }
                        }
                        if (!z18 && (32768 & i) != 0 && (fc7Var5 = this.f1) != null && fc7Var5.v != this.i1) {
                            z18 = true;
                        }
                        if (!z18 && (i & TLObject.FLAG_13) != 0 && this.g2 != null) {
                            TLRPC.Chat M04 = pk7.u1(i14).M0(Long.valueOf(this.g2.id));
                            if ((M04 != null && M04.call_active && M04.call_not_empty) != this.v2) {
                                z18 = true;
                            }
                        }
                        if (!z18 && (i & 2) != 0 && ((chat2 = this.g2) == null || (chat2.monoforum && bf2.A(i14, chat2, 24)))) {
                            hi3 hi3Var = this.N4;
                            if (hi3Var != null && (hashMap = hi3Var.f) != null && !hashMap.isEmpty()) {
                                for (Map.Entry entry : hi3Var.f.entrySet()) {
                                    ((pd0) entry.getValue()).c(((Long) entry.getKey()).longValue());
                                }
                            }
                            z18 = true;
                        }
                        if (!z18 && (i & 1) != 0 && this.g2 == null) {
                            z18 = true;
                        }
                        if (!z18 && (i & 8) != 0 && this.f2 == null) {
                            z18 = true;
                        }
                        if (!z18 && (i & 16) != 0 && this.f2 == null) {
                            z18 = true;
                        }
                        if (!z18) {
                            fc7 fc7Var9 = this.f1;
                            if (fc7Var9 != null && this.X0 != fc7Var9.P4()) {
                                this.X0 = this.f1.P4();
                                z18 = true;
                            }
                            if (this.N0) {
                                TLRPC.Dialog dialog2 = (TLRPC.Dialog) pk7.u1(i14).T.f(this.H0);
                                TLRPC.Chat M05 = dialog2 == null ? null : pk7.u1(i14).M0(Long.valueOf(-dialog2.id));
                                if (M05 == null || !(M05.forum || (M05.monoforum && bf2.A(i14, M05, 24)))) {
                                    z8 = z5;
                                    z9 = z6;
                                    if (dialog2 instanceof TLRPC.TL_dialogFolder) {
                                        i7 = en7.a0(i14).M;
                                        z19 = z17;
                                    } else if (dialog2 instanceof TLRPC.TL_dialogCommunity) {
                                        z19 = z17;
                                        nh6 Q02 = pk7.u1(i14).Q0(-dialog2.id);
                                        int i26 = Q02.a;
                                        int i27 = Q02.b;
                                        int i28 = Q02.c;
                                        int i29 = Q02.d;
                                        this.e1 = Q02.e;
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
                                    pk7.u1(i14).j4.i(M05.id);
                                    i7 = iArr[0];
                                    i8 = iArr[1];
                                    int i30 = iArr[2];
                                    this.d1 = iArr[3] != 0;
                                    i10 = iArr[4];
                                    z19 = z17;
                                    i9 = i30;
                                }
                                if (bf2.p0(M05)) {
                                    i8 = 0;
                                }
                                if (dialog2 != null && (this.S0 != i7 || this.T0 != dialog2.unread_mark || this.U0 != i8 || this.V0 != i9)) {
                                    this.S0 = i7;
                                    this.U0 = i8;
                                    this.T0 = dialog2.unread_mark;
                                    this.V0 = i9;
                                    this.W0 = i10;
                                    z18 = true;
                                }
                                if (!z18 && (i & TLObject.FLAG_12) != 0 && (fc7Var4 = this.f1) != null) {
                                    i5 = this.Y0;
                                    i6 = fc7Var4.k.send_state;
                                    if (i5 != i6) {
                                        this.Y0 = i6;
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
                            i5 = this.Y0;
                            i6 = fc7Var4.k.send_state;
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
                    this.f2 = null;
                    this.g2 = null;
                    this.h2 = null;
                    if (this.K0 != j) {
                        pk7 u12 = pk7.u1(i14);
                        ArrayList arrayList5 = (ArrayList) u12.x.f(this.K0);
                        if (arrayList5 != null) {
                            int size = arrayList5.size();
                            for (int i31 = 0; i31 < size; i31++) {
                                ArrayList arrayList6 = (ArrayList) u12.U.f(((TLRPC.Dialog) arrayList5.get(i31)).id);
                                if (arrayList6 != null && !arrayList6.isEmpty()) {
                                    fc7Var3 = (fc7) arrayList6.get(0);
                                    break;
                                }
                            }
                        }
                        fc7Var3 = null;
                        this.f1 = fc7Var3;
                    }
                    i2 = this.J0;
                    if (i2 == 0) {
                        this.Z0 = false;
                        this.b1 = false;
                        om3 om3Var = this.D4;
                        if (om3Var == null || (o3 = om3Var.o3(i14, this.j1, i2, false)) == null || o3.isEmpty()) {
                            fc7Var2 = null;
                        } else {
                            int size2 = o3.size();
                            fc7Var2 = null;
                            for (int i32 = 0; i32 < size2; i32++) {
                                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(i32);
                                kp6 kp6Var = pk7.u1(i14).U;
                                if (kp6Var != null) {
                                    ArrayList arrayList7 = (ArrayList) kp6Var.f(dialog3.id);
                                    fc7 fc7Var10 = (arrayList7 == null || arrayList7.isEmpty()) ? null : (fc7) arrayList7.get(0);
                                    if (fc7Var10 != null && (fc7Var2 == null || fc7Var10.k.date > fc7Var2.k.date)) {
                                        fc7Var2 = fc7Var10;
                                    }
                                    if (dialog3.pinnedNum == 0 && fc7Var2 != null) {
                                        break;
                                    }
                                }
                            }
                        }
                        this.f1 = fc7Var2;
                        j2 = fc7Var2 != null ? fc7.E0(fc7Var2.k) : j;
                    } else {
                        this.b1 = false;
                        if (this.N != null) {
                            boolean q2 = pk7.u1(i14).q2(this.H0, j);
                            boolean q22 = pk7.u1(i14).q2(this.H0, this.N.id);
                            this.a1 = q22;
                            if (q2 == q22) {
                                this.Z0 = false;
                                this.b1 = false;
                            } else {
                                this.Z0 = q22;
                                this.b1 = !q22;
                            }
                        } else {
                            this.Z0 = this.N0 && pk7.u1(i14).q2(this.H0, (long) getTopicId());
                        }
                        j2 = this.H0;
                        j = 0;
                    }
                    if (j2 != j) {
                        if (qi3.B(j2)) {
                            TLRPC.EncryptedChat a1 = pk7.u1(i14).a1(Integer.valueOf(qi3.h(j2)));
                            this.h2 = a1;
                            if (a1 != null) {
                                this.f2 = pk7.u1(i14).Z1(Long.valueOf(this.h2.user_id));
                            }
                        } else if (qi3.D(j2)) {
                            this.f2 = pk7.u1(i14).Z1(Long.valueOf(j2));
                        } else {
                            TLRPC.Chat M06 = pk7.u1(i14).M0(Long.valueOf(-j2));
                            this.g2 = M06;
                            if (!this.N0 && M06 != null && M06.migrated_to != null && (M0 = pk7.u1(i14).M0(Long.valueOf(this.g2.migrated_to.channel_id))) != null) {
                                this.g2 = M0;
                            }
                        }
                        if (this.u2 && this.f2 != null && this.f1.Y3()) {
                            this.f2 = pk7.u1(i14).Z1(Long.valueOf(znc.h(i14).n));
                        }
                    }
                    this.E = this.O0 && bf2.Y(this.g2) && this.N0;
                    if (this.J0 == 0) {
                        p0c.s1.setCallback(this);
                        ad0Var.f(2);
                        i4 = 2;
                        i3 = i16;
                        z11 = z26;
                        imageReceiver3 = imageReceiver2;
                        z12 = z4;
                        imageReceiver3.b0(null, null, ad0Var, null, this.f2, 0);
                    } else {
                        i3 = i16;
                        z11 = z26;
                        imageReceiver3 = imageReceiver2;
                        z12 = z4;
                        i4 = 2;
                        if (!this.O || (fc7Var = this.f1) == null) {
                            TLRPC.User user4 = this.f2;
                            if (user4 != null) {
                                ad0Var.q(user4);
                                if (moc.B(this.f2)) {
                                    ad0Var.f(12);
                                    imageReceiver3.b0(null, null, ad0Var, null, this.f2, 0);
                                } else if (moc.u(this.f2)) {
                                    ad0Var.f(21);
                                    imageReceiver3.b0(null, null, ad0Var, null, this.f2, 0);
                                } else if (moc.D(this.f2) && this.r0 && !this.q0) {
                                    ad0Var.f(22);
                                    imageReceiver3.b0(null, null, ad0Var, null, this.f2, 0);
                                } else if (!moc.D(this.f2) || this.u2 || this.q0) {
                                    imageReceiver3.T(this.f2, ad0Var, null, true, 1, false);
                                } else {
                                    ad0Var.f(1);
                                    imageReceiver3.b0(null, null, ad0Var, null, this.f2, 0);
                                }
                            } else {
                                TLRPC.Chat chat3 = this.g2;
                                if (chat3 != null) {
                                    if (chat3.monoforum) {
                                        ps4.o(i14, chat3, ad0Var, imageReceiver3);
                                        ad0Var.p = 1.0f;
                                    } else {
                                        ad0Var.p(chat3);
                                        imageReceiver3.S(chat3, ad0Var, null);
                                    }
                                }
                            }
                        } else {
                            ad0Var.o(fc7Var.f1());
                            imageReceiver3.S(this.f1.f1(), ad0Var, null);
                        }
                    }
                    if (z || ((i3 == this.S0 && z12 == this.T0) || (this.N0 && System.currentTimeMillis() - this.B4 <= 100))) {
                        z13 = z10;
                        z14 = false;
                    } else {
                        ValueAnimator valueAnimator = this.T3;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float[] fArr = new float[i4];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                        this.T3 = ofFloat;
                        ofFloat.addUpdateListener(new xh3(this, (byte) 0));
                        this.T3.addListener(new bi3(this, (byte) 0));
                        if ((i3 == 0 || this.T0) && (this.T0 || !z12)) {
                            this.T3.setDuration(220L);
                            this.T3.setInterpolator(new OvershootInterpolator());
                        } else {
                            int i33 = this.S0;
                            ValueAnimator valueAnimator2 = this.T3;
                            if (i33 == 0) {
                                valueAnimator2.setDuration(150L);
                                this.T3.setInterpolator(a73.f);
                            } else {
                                valueAnimator2.setDuration(430L);
                                this.T3.setInterpolator(a73.f);
                            }
                        }
                        if (this.G3 && this.L3 && this.X3 != null) {
                            String format = String.format("%d", Integer.valueOf(i3));
                            String format2 = String.format("%d", Integer.valueOf(this.S0));
                            if (format.length() == format2.length()) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(format2);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(format2);
                                int i34 = 0;
                                while (i34 < format.length()) {
                                    if (format.charAt(i34) == format2.charAt(i34)) {
                                        int i35 = i34 + 1;
                                        z16 = z10;
                                        spannableStringBuilder.setSpan(new t03((byte) 1), i34, i35, 0);
                                        str = format2;
                                        spannableStringBuilder2.setSpan(new t03((byte) 1), i34, i35, 0);
                                    } else {
                                        z16 = z10;
                                        str = format2;
                                        spannableStringBuilder3.setSpan(new t03((byte) 1), i34, i34 + 1, 0);
                                    }
                                    i34++;
                                    z10 = z16;
                                    format2 = str;
                                }
                                z13 = z10;
                                z14 = false;
                                int max = Math.max(bm.M(8.0f), (int) Math.ceil(p0c.J0.measureText(format)));
                                TextPaint textPaint = p0c.J0;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                this.Y3 = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                                this.Z3 = new StaticLayout(spannableStringBuilder3, p0c.J0, max, alignment, 1.0f, 0.0f, false);
                                this.a4 = new StaticLayout(spannableStringBuilder2, p0c.J0, max, alignment, 1.0f, 0.0f, false);
                            } else {
                                z13 = z10;
                                z14 = false;
                                this.Y3 = this.X3;
                            }
                        } else {
                            z13 = z10;
                            z14 = false;
                        }
                        this.P3 = this.O3;
                        this.Q3 = this.N3;
                        this.R3 = this.S0 > i3 ? true : z14;
                        this.T3.start();
                    }
                    this.S3.a(this.W0 == 0 ? true : z14, z);
                    boolean z28 = this.V0 == 0 ? true : z14;
                    if (z || z28 == z11) {
                        f = 0.0f;
                    } else {
                        ValueAnimator valueAnimator3 = this.U3;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        f = 0.0f;
                        this.W3 = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.U3 = ofFloat2;
                        ofFloat2.addUpdateListener(new xh3(this, (byte) 1));
                        this.U3.addListener(new bi3(this, (byte) 1));
                        ValueAnimator valueAnimator4 = this.U3;
                        if (z28) {
                            valueAnimator4.setDuration(220L);
                            this.U3.setInterpolator(new OvershootInterpolator());
                        } else {
                            valueAnimator4.setDuration(150L);
                            this.U3.setInterpolator(a73.f);
                        }
                        this.U3.start();
                    }
                    if (!V() && (chat = this.g2) != null && chat.monoforum) {
                        z14 = true;
                    }
                    this.y = z14;
                    if (!z14) {
                        M = 1;
                    } else if (this.E) {
                        M = bm.M(12.0f);
                    } else {
                        TLRPC.Chat chat4 = this.g2;
                        M = ((chat4 == null || !chat4.forum || this.J0 != 0 || this.O) && (this.r0 || (user = this.f2) == null || !user.self || !pk7.u1(i14).S3)) ? bm.M(28.0f) : bm.M(16.0f);
                    }
                    imageReceiver3.o0(M);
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
            this.f2 = null;
            this.g2 = null;
            this.h2 = null;
            if (this.K0 != j) {
            }
            i2 = this.J0;
            if (i2 == 0) {
            }
            if (j2 != j) {
            }
            this.E = this.O0 && bf2.Y(this.g2) && this.N0;
            if (this.J0 == 0) {
            }
            if (z) {
            }
            z13 = z10;
            z14 = false;
            this.S3.a(this.W0 == 0 ? true : z14, z);
            if (this.V0 == 0) {
            }
            if (z) {
            }
            f = 0.0f;
            if (!V()) {
                z14 = true;
            }
            this.y = z14;
            if (!z14) {
            }
            imageReceiver3.o0(M);
            z15 = z13;
        }
        boolean z29 = (this.P || (getMeasuredWidth() == 0 && getMeasuredHeight() == 0)) ? z8 : true;
        if (!z15) {
            int i36 = this.u0.y;
            oib.r(pk7.u1(i14).Q1(), getDialogId());
        }
        if (!z) {
            this.c1 = (this.Z0 || this.b1) ? 1.0f : f;
            ValueAnimator valueAnimator5 = this.T3;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
        }
        invalidate();
        if (W() != W) {
            z9 = true;
        }
        if (z29) {
            if (this.w3) {
                x();
            } else {
                this.A0 = true;
            }
        }
        j0(z);
        return z9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        if (ot3.q(r33.F0).c(1, r4.size) == false) goto L44;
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
    public final void i0() {
        TLRPC.Message message;
        int i;
        ?? r14;
        boolean z;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize T;
        TLRPC.PhotoSize photoSize2;
        TLRPC.PhotoSize y;
        boolean z2;
        int i2;
        TLRPC.PhotoSize photoSize3;
        fc7 fc7Var = this.f1;
        if (fc7Var != null) {
            String G1 = pk7.u1(fc7Var.K1).G1(this.f1.k.restriction_reason);
            fc7 fc7Var2 = this.f1;
            TLRPC.PhotoSize photoSize4 = null;
            int i3 = 3;
            boolean z3 = false;
            if (fc7Var2 != null && (message = fc7Var2.k) != null) {
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                    this.R1 = 0;
                    this.S1 = false;
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < tL_messageMediaPaidMedia.extended_media.size() && this.R1 < i3) {
                        TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i4);
                        boolean z4 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
                        boolean[] zArr = this.X1;
                        boolean[] zArr2 = this.W1;
                        ImageReceiver[] imageReceiverArr = this.V1;
                        if (z4) {
                            i = i5 + 1;
                            TLRPC.PhotoSize photoSize5 = ((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb;
                            if (i5 < i3 && photoSize5 != null) {
                                this.S1 = z3;
                                int i6 = this.R1;
                                if (i6 < i3) {
                                    this.R1 = i6 + 1;
                                    zArr2[i5] = z3;
                                    zArr[i5] = true;
                                    imageReceiverArr[i5].X(gu5.f(photoSize5, this.f1.k), "2_2_b", null, null, null, 0L, null, this.f1, 0);
                                    imageReceiverArr[i5].o0(bm.M(2.0f));
                                    this.V = z3;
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
                                boolean U4 = fc7.U4(messageMedia2.document);
                                ?? r82 = messageMedia2.document;
                                z = U4;
                                r14 = r82.thumbs;
                                photoSize = r82;
                                T = uf4.T(r14);
                                if (T == null) {
                                    T = uf4.y(r14, 40, z3, photoSize4, z3);
                                }
                                photoSize2 = T;
                                y = uf4.y(r14, bm.b1(z3), z3, photoSize4, true);
                                if (photoSize2 == y) {
                                    y = photoSize4;
                                }
                                if (y == null) {
                                    z2 = z3;
                                    i2 = i5;
                                } else {
                                    z2 = z3;
                                    i2 = i5;
                                }
                                y = photoSize2;
                                if (photoSize2 != null) {
                                    this.S1 = (this.S1 || z) ? true : z2;
                                    int i7 = this.R1;
                                    if (i7 < 3) {
                                        this.R1 = i7 + 1;
                                        zArr2[i2] = z;
                                        zArr[i2] = z2;
                                        imageReceiverArr[i2].X(gu5.f(y, photoSize), "20_20", gu5.f(photoSize2, photoSize), "20_20", null, (long) ((z || y == null) ? z2 : y.size), null, this.f1, 0);
                                        imageReceiverArr[i2].o0(bm.M(2.0f));
                                        this.V = z2;
                                    }
                                }
                            } else {
                                TLRPC.PhotoSize photoSize6 = photoSize4;
                                r14 = photoSize6;
                                photoSize3 = photoSize6;
                            }
                            z = z3;
                            photoSize = photoSize3;
                            T = uf4.T(r14);
                            if (T == null) {
                            }
                            photoSize2 = T;
                            y = uf4.y(r14, bm.b1(z3), z3, photoSize4, true);
                            if (photoSize2 == y) {
                            }
                            if (y == null) {
                            }
                            y = photoSize2;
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
            ArrayList arrayList = this.g1;
            if (arrayList != null && arrayList.size() > 1 && TextUtils.isEmpty(G1) && this.J0 == 0 && this.h2 == null) {
                this.R1 = 0;
                this.S1 = false;
                Collections.sort(this.g1, Comparator$-CC.comparingInt(new hn((byte) 3)));
                for (int i8 = 0; i8 < Math.min(3, this.g1.size()); i8++) {
                    fc7 fc7Var3 = (fc7) this.g1.get(i8);
                    if (fc7Var3 != null && !fc7Var3.y5() && (fc7.b4(fc7Var3.k) || fc7Var3.V3() || fc7.V4(fc7Var3.k) || fc7Var3.q4() || fc7Var3.H4())) {
                        String str = fc7Var3.j5() ? fc7Var3.k.media.webpage.type : null;
                        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                            f0(i8, fc7Var3);
                        }
                    }
                }
                return;
            }
            fc7 fc7Var4 = this.f1;
            if (fc7Var4 == null || this.J0 != 0) {
                return;
            }
            this.R1 = 0;
            this.S1 = false;
            if (fc7Var4.y5()) {
                return;
            }
            if (fc7.b4(this.f1.k) || this.f1.V3() || fc7.V4(this.f1.k) || this.f1.q4() || this.f1.H4()) {
                String str2 = this.f1.j5() ? this.f1.k.media.webpage.type : null;
                if ("app".equals(str2) || "profile".equals(str2) || "article".equals(str2)) {
                    return;
                }
                if (str2 == null || !str2.startsWith("telegram_")) {
                    f0(0, this.f1);
                }
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (qob.x1) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable == this.y1 || drawable == p0c.s1) {
            invalidate(drawable.getBounds());
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void j0(boolean z) {
        TL_account.RequirementToContact Q2 = (this.Z4 == null || this.f2 == null) ? null : pk7.u1(this.F0).Q2(this.f2.id);
        boolean z2 = Q2 instanceof TL_account.requirementToContactPremium;
        if (this.n2 == z2 && this.p2 == qi3.j(Q2)) {
            return;
        }
        this.n2 = z2;
        this.p2 = qi3.j(Q2);
        if (!z) {
            this.m2.g(this.n2, true);
            this.o2.g(this.p2 > 0, true);
        }
        invalidate();
    }

    public final void k0() {
        if (this.R1 > 0) {
            StaticLayout staticLayout = W() ? this.h3 : this.e3;
            int i = W() ? this.c3 : this.b3;
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        gi3[] gi3VarArr = (gi3[]) ((Spanned) text).getSpans(0, text.length(), gi3.class);
                        boolean[] zArr = this.U1;
                        if (gi3VarArr == null || gi3VarArr.length <= 0) {
                            for (int i2 = 0; i2 < 3; i2++) {
                                zArr[i2] = false;
                            }
                            return;
                        }
                        int spanStart = ((Spanned) text).getSpanStart(gi3VarArr[0]);
                        if (spanStart < 0) {
                            spanStart = 0;
                        }
                        int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                        if (ceil != 0 && !this.x0 && !this.y0) {
                            ceil += bm.M(3.0f);
                        }
                        for (int i3 = 0; i3 < this.R1; i3++) {
                            this.V1[i3].L0 = i + ceil + bm.M((this.L4 + 2) * i3);
                            zArr[i3] = true;
                        }
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Y1.H();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.V1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].H();
            i++;
        }
        a0();
        this.m3 = bn.update(0, this, this.m3, this.e3);
        this.n3 = bn.update(0, this, this.n3, this.s3);
        this.o3 = bn.update(0, this, this.o3, this.h3);
        this.p3 = bn.update(0, this, this.p3, this.z2);
        om omVar = this.n4;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = this.o4;
        if (omVar2 != null) {
            omVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x1 = false;
        this.A1 = false;
        this.B1 = 0.0f;
        this.w3 = false;
        this.x3 = (getIsPinned() && this.y3) ? 1.0f : 0.0f;
        this.Y1.J();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.V1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].J();
            i++;
        }
        cd9 cd9Var = this.y1;
        if (cd9Var != null) {
            cd9Var.stop();
            this.y1.P(true, 0.0f);
            this.y1.setCallback(null);
            this.y1 = null;
            this.z1 = false;
        }
        vm3 vm3Var = this.s4;
        if (vm3Var != null) {
            vm3Var.d.remove(Long.valueOf(this.H0));
        }
        om omVar = this.n4;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = this.o4;
        if (omVar2 != null) {
            omVar2.b();
        }
        bn.release(this, this.m3);
        bn.release(this, this.n3);
        bn.release(this, this.o3);
        bn.release(this, this.p3);
        this.u0.g();
        this.c0 = null;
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
        cd9 cd9Var;
        String str;
        cd9 cd9Var2;
        int i2;
        int i3;
        float f2;
        int i4;
        k0c k0cVar;
        boolean z2;
        wb wbVar;
        ci3 ci3Var;
        String str2;
        float f3;
        int i5;
        String str3;
        float f4;
        ci3 ci3Var2;
        float f5;
        ci3 ci3Var3;
        String str4;
        int ceil;
        int i6;
        StaticLayout staticLayout;
        float f6;
        boolean z3;
        cd9 cd9Var3;
        float f7;
        float f8;
        k0c k0cVar2;
        float f9;
        ii3 ii3Var;
        int i7;
        k0c k0cVar3;
        ci3 ci3Var4;
        wb wbVar2;
        ?? r12;
        float f10;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        ImageReceiver imageReceiver;
        boolean z6;
        ai3 ai3Var;
        ii3 ii3Var2;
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
        cm0 cm0Var;
        TLRPC.TL_forumTopic tL_forumTopic2;
        h99 h99Var;
        fi3 fi3Var;
        float f13;
        float f14;
        int i11;
        int i12;
        float f15;
        int i13;
        boolean z10;
        fi3 fi3Var2;
        int i14;
        RectF rectF;
        k0c k0cVar4;
        fi3 fi3Var3;
        float f16;
        boolean z11;
        byte b;
        ii3 ii3Var3;
        boolean z12;
        float f17;
        xcd xcdVar;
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
        wdb s0;
        float z17;
        int i18;
        di3 di3Var;
        om3 om3Var;
        fl3 fl3Var;
        TLRPC.TL_forumTopic tL_forumTopic3;
        h99 h99Var2;
        TLRPC.TL_forumTopic tL_forumTopic4;
        Canvas canvas3 = canvas;
        if ((this.H0 == 0 && this.G0 == null) || !this.z0) {
            return;
        }
        boolean z18 = this.f;
        wb wbVar3 = this.m4;
        if (z18 && ((this.J0 != 0 || (this.P && (tL_forumTopic4 = this.N) != null && tL_forumTopic4.id == 1)) && (h99Var2 = this.e2) != null && h99Var2.C == 0.0f && this.w1 == 0.0f)) {
            canvas3.save();
            canvas3.translate(0.0f, (-this.E3) - this.h);
            canvas3.clipRect(0.0f, (1.0f - this.e2.J) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            this.e2.c(canvas3, false);
            canvas3.restore();
            wbVar3.setVisibility(4);
            return;
        }
        boolean z19 = z18 && (this.J0 != 0 || (this.P && (tL_forumTopic3 = this.N) != null && tL_forumTopic3.id == 1)) && this.e2 != null && this.w1 == 0.0f && (om3Var = this.D4) != null && om3Var.y3() && ((fl3Var = om3Var.H3) == null || !fl3Var.c());
        h99 h99Var3 = this.e2;
        float f20 = h99Var3 != null ? h99Var3.J : 1.0f;
        if (z19) {
            canvas3.save();
            canvas3.clipRect(0.0f, (1.0f - f20) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.t1 != 0.0f && Build.VERSION.SDK_INT != 24) {
            canvas3.save();
            canvas3.clipRect(0.0f, this.u1 * this.t1, getMeasuredWidth(), getMeasuredHeight() - ((int) (this.v1 * this.t1)));
        }
        float f21 = this.w1;
        ci3 ci3Var5 = this.d2;
        k0c k0cVar5 = this.J4;
        if (f21 == 0.0f && this.o1 == 0.0f) {
            cd9 cd9Var4 = this.y1;
            if (cd9Var4 != null) {
                cd9Var4.stop();
                this.y1.P(true, 0.0f);
                this.y1.setCallback(null);
                this.y1 = null;
                this.z1 = false;
            }
            f = 1.0f;
            k0cVar = k0cVar5;
            z2 = z18;
            wbVar = wbVar3;
            f6 = 2.0f;
            ci3Var3 = ci3Var5;
        } else {
            canvas3.save();
            canvas3.translate(0.0f, -this.E3);
            if (this.L1) {
                u0 = p0c.u0(this.M1, k0cVar5);
                u02 = p0c.u0(this.N1, k0cVar5);
                String str5 = this.O1;
                f = 1.0f;
                i = this.P1;
                L0 = wi6.M0(i, str5);
                z = false;
                cd9Var = this.Q1;
                this.y1 = cd9Var;
            } else {
                f = 1.0f;
                z = false;
                if (this.J0 != 0) {
                    if (this.m1) {
                        u0 = p0c.u0(p0c.X8, k0cVar5);
                        u02 = p0c.u0(p0c.W8, k0cVar5);
                        i = 2131743360;
                        L0 = wi6.L0(2131743360);
                        cd9Var = p0c.w1;
                        this.y1 = cd9Var;
                    } else {
                        u0 = p0c.u0(p0c.W8, k0cVar5);
                        u02 = p0c.u0(p0c.X8, k0cVar5);
                        i = 2131748988;
                        L0 = wi6.L0(2131748988);
                        cd9Var = p0c.v1;
                        this.y1 = cd9Var;
                    }
                } else if (this.P2) {
                    u0 = p0c.u0(p0c.W8, k0cVar5);
                    u02 = p0c.u0(p0c.X8, k0cVar5);
                    i = 2131746191;
                    L0 = wi6.L0(2131746191);
                    cd9Var = p0c.x1;
                    this.y1 = cd9Var;
                } else if (this.k1 == 0) {
                    u0 = p0c.u0(p0c.W8, k0cVar5);
                    u02 = p0c.u0(p0c.X8, k0cVar5);
                    if (bf2.Y(this.g2)) {
                        String L02 = wi6.L0(2131743781);
                        u0 = p0c.u0(p0c.S5, k0cVar5);
                        cd9 cd9Var5 = p0c.I1;
                        this.y1 = cd9Var5;
                        str = L02;
                        cd9Var2 = cd9Var5;
                        i2 = 2131743781;
                        i3 = u0;
                        if (this.w || (cd9Var3 = this.r) == null) {
                            this.r = cd9Var2;
                            this.s = i2;
                        } else {
                            this.y1 = cd9Var3;
                            i2 = this.s;
                        }
                        if (!this.z1 && Math.abs(this.w1) > bm.M(43.0f)) {
                            this.z1 = true;
                            this.y1.P(true, 0.0f);
                            this.y1.setCallback(this);
                            this.y1.start();
                        }
                        float measuredWidth = getMeasuredWidth() + this.w1;
                        if (this.B1 >= f) {
                            p0c.s0.setColor(u0);
                            k0cVar = k0cVar5;
                            z2 = z18;
                            wbVar = wbVar3;
                            ci3Var = ci3Var5;
                            str2 = "Arrow";
                            f2 = 0.0f;
                            f3 = measuredWidth;
                            i4 = i2;
                            canvas3.drawRect(measuredWidth - bm.M(8.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight(), p0c.s0);
                            if (this.B1 == 0.0f) {
                                if (p0c.y1) {
                                    p0c.t1.M(p0c.F0(p0c.W8), str2);
                                    p0c.y1 = z;
                                }
                                if (p0c.z1) {
                                    cd9 cd9Var6 = p0c.x1;
                                    cd9Var6.a0 = true;
                                    int i19 = p0c.W8;
                                    cd9Var6.M(p0c.F0(i19), "Line 1");
                                    p0c.x1.M(p0c.F0(i19), "Line 2");
                                    p0c.x1.M(p0c.F0(i19), "Line 3");
                                    p0c.x1.j();
                                    p0c.z1 = z;
                                }
                            }
                        } else {
                            f2 = 0.0f;
                            i4 = i2;
                            k0cVar = k0cVar5;
                            z2 = z18;
                            wbVar = wbVar3;
                            ci3Var = ci3Var5;
                            str2 = "Arrow";
                            f3 = measuredWidth;
                        }
                        int measuredWidth2 = (getMeasuredWidth() - bm.M(43.0f)) - (this.y1.getIntrinsicWidth() / 2);
                        int E = vu8.E(52.0f, getMeasuredHeight(), 2);
                        int intrinsicWidth = (this.y1.getIntrinsicWidth() / 2) + measuredWidth2;
                        int intrinsicHeight = (this.y1.getIntrinsicHeight() / 2) + E;
                        if (this.B1 <= f2) {
                            canvas3.save();
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            canvas3.clipRect(f3 - bm.M(8.0f), f2, getMeasuredWidth(), getMeasuredHeight());
                            p0c.s0.setColor(i3);
                            ci3Var2 = ci3Var;
                            canvas3.drawCircle(intrinsicWidth, intrinsicHeight, bm.G.getInterpolation(this.B1) * ((float) Math.sqrt(((intrinsicHeight - getMeasuredHeight()) * (intrinsicHeight - getMeasuredHeight())) + (intrinsicWidth * intrinsicWidth))), p0c.s0);
                            canvas3.restore();
                            if (p0c.y1) {
                                z3 = true;
                            } else {
                                p0c.t1.M(p0c.F0(p0c.X8), str2);
                                z3 = true;
                                p0c.y1 = true;
                            }
                            if (!p0c.z1) {
                                cd9 cd9Var7 = p0c.x1;
                                cd9Var7.a0 = z3;
                                int i20 = p0c.X8;
                                cd9Var7.M(p0c.F0(i20), "Line 1");
                                p0c.x1.M(p0c.F0(i20), "Line 2");
                                p0c.x1.M(p0c.F0(i20), "Line 3");
                                p0c.x1.j();
                                p0c.z1 = true;
                            }
                        } else {
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            ci3Var2 = ci3Var;
                        }
                        canvas3.save();
                        canvas3.translate(measuredWidth2, E);
                        f5 = this.C1;
                        if (f5 != 0.0f || f5 == f) {
                            ci3Var3 = ci3Var2;
                        } else {
                            ci3Var3 = ci3Var2;
                            float interpolation = ci3Var3.getInterpolation(f5) + f;
                            canvas3.scale(interpolation, interpolation, this.y1.getIntrinsicWidth() / 2, this.y1.getIntrinsicHeight() / 2);
                        }
                        boolean z20 = z;
                        rg0.r(z20 ? 1 : 0, z20 ? 1 : 0, this.y1);
                        this.y1.draw(canvas3);
                        canvas3.restore();
                        canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        str4 = str3;
                        ceil = (int) Math.ceil(p0c.J0.measureText(str4));
                        i6 = i5;
                        if (this.F4 == i6 || this.G4 != getMeasuredWidth()) {
                            this.F4 = i6;
                            this.G4 = getMeasuredWidth();
                            TextPaint textPaint = p0c.K0;
                            int min = Math.min(bm.M(80.0f), ceil);
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            staticLayout = new StaticLayout(str4, textPaint, min, alignment, 1.0f, 0.0f, false);
                            this.E4 = staticLayout;
                            if (staticLayout.getLineCount() > 1) {
                                this.E4 = new StaticLayout(str4, p0c.L0, Math.min(bm.M(82.0f), ceil), alignment, 1.0f, 0.0f, false);
                            }
                        }
                        if (this.E4 == null) {
                            canvas3.save();
                            f6 = 2.0f;
                            canvas3.translate((getMeasuredWidth() - bm.M(43.0f)) - (this.E4.getWidth() / 2.0f), bm.M(36.0f) + E + (this.E4.getLineCount() > 1 ? -bm.M(4.0f) : 0.0f));
                            this.E4.draw(canvas3);
                            canvas3.restore();
                        } else {
                            f6 = 2.0f;
                        }
                        canvas3.restore();
                    } else {
                        int i21 = this.F0;
                        if (hqa.m(i21) == 3) {
                            if (this.Z0) {
                                i = 2131743780;
                                L0 = wi6.L0(2131743780);
                                cd9Var = p0c.G1;
                                this.y1 = cd9Var;
                            } else {
                                i = 2131743798;
                                L0 = wi6.L0(2131743798);
                                cd9Var = p0c.F1;
                                this.y1 = cd9Var;
                            }
                        } else if (hqa.m(i21) == 4) {
                            i = 2131743801;
                            L0 = wi6.L0(2131743801);
                            u0 = p0c.u0(p0c.S5, k0cVar5);
                            cd9Var = p0c.H1;
                            this.y1 = cd9Var;
                        } else if (hqa.m(i21) == 1) {
                            if (this.S0 > 0 || this.T0) {
                                i = 2131743800;
                                L0 = wi6.L0(2131743800);
                                cd9Var = p0c.J1;
                                this.y1 = cd9Var;
                            } else {
                                i = 2131743799;
                                L0 = wi6.L0(2131743799);
                                cd9Var = p0c.K1;
                                this.y1 = cd9Var;
                            }
                        } else if (hqa.m(i21) != 0) {
                            i = 2131754157;
                            L0 = wi6.L0(2131754157);
                            cd9Var = p0c.t1;
                            this.y1 = cd9Var;
                        } else if (getIsPinned()) {
                            i = 2131743779;
                            L0 = wi6.L0(2131743779);
                            cd9Var = p0c.M1;
                            this.y1 = cd9Var;
                        } else {
                            i = 2131743797;
                            L0 = wi6.L0(2131743797);
                            cd9Var = p0c.L1;
                            this.y1 = cd9Var;
                        }
                    }
                } else {
                    u0 = p0c.u0(p0c.X8, k0cVar5);
                    u02 = p0c.u0(p0c.W8, k0cVar5);
                    i = 2131743392;
                    L0 = wi6.L0(2131743392);
                    cd9Var = p0c.u1;
                    this.y1 = cd9Var;
                }
            }
            int i22 = i;
            i3 = u02;
            i2 = i22;
            cd9 cd9Var8 = cd9Var;
            str = L0;
            cd9Var2 = cd9Var8;
            if (this.w) {
            }
            this.r = cd9Var2;
            this.s = i2;
            if (!this.z1) {
                this.z1 = true;
                this.y1.P(true, 0.0f);
                this.y1.setCallback(this);
                this.y1.start();
            }
            float measuredWidth3 = getMeasuredWidth() + this.w1;
            if (this.B1 >= f) {
            }
            int measuredWidth22 = (getMeasuredWidth() - bm.M(43.0f)) - (this.y1.getIntrinsicWidth() / 2);
            int E2 = vu8.E(52.0f, getMeasuredHeight(), 2);
            int intrinsicWidth2 = (this.y1.getIntrinsicWidth() / 2) + measuredWidth22;
            int intrinsicHeight2 = (this.y1.getIntrinsicHeight() / 2) + E2;
            if (this.B1 <= f2) {
            }
            canvas3.save();
            canvas3.translate(measuredWidth22, E2);
            f5 = this.C1;
            if (f5 != 0.0f) {
            }
            ci3Var3 = ci3Var2;
            boolean z202 = z;
            rg0.r(z202 ? 1 : 0, z202 ? 1 : 0, this.y1);
            this.y1.draw(canvas3);
            canvas3.restore();
            canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            str4 = str3;
            ceil = (int) Math.ceil(p0c.J0.measureText(str4));
            i6 = i5;
            if (this.F4 == i6) {
            }
            this.F4 = i6;
            this.G4 = getMeasuredWidth();
            TextPaint textPaint2 = p0c.K0;
            int min2 = Math.min(bm.M(80.0f), ceil);
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
            staticLayout = new StaticLayout(str4, textPaint2, min2, alignment2, 1.0f, 0.0f, false);
            this.E4 = staticLayout;
            if (staticLayout.getLineCount() > 1) {
            }
            if (this.E4 == null) {
            }
            canvas3.restore();
        }
        if (this.w1 != 0.0f) {
            canvas3.save();
            canvas3.translate(this.w1, 0.0f);
            f7 = 0.0f + this.w1;
        } else {
            f7 = 0.0f;
        }
        float M2 = bm.M(8.0f) * this.o1;
        boolean z21 = this.q4;
        RectF rectF2 = this.r4;
        if (z21) {
            f8 = 0.0f;
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), bm.Y1(this.i0, getMeasuredHeight(), getCollapsedHeight()));
            rectF2.offset(0.0f, (-this.E3) + this.C0);
            canvas3.drawRoundRect(rectF2, M2, M2, p0c.r0);
        } else {
            f8 = 0.0f;
        }
        canvas3.save();
        canvas3.translate(f8, (-this.h) * this.i0);
        if (this.J0 == 0 || (hqa.n1 && this.D1 == f8)) {
            k0cVar2 = k0cVar;
            if (getIsPinned() || this.z3) {
                p0c.s0.setColor(p0c.u0(p0c.m9, k0cVar2));
                p0c.s0.setAlpha((int) ((1.0f - this.i0) * r3.getAlpha()));
            }
        } else {
            k0cVar2 = k0cVar;
            float f22 = f;
            p0c.s0.setColor(bm.U0(this.D1, f22, 0, p0c.u0(p0c.m9, k0cVar2)));
            p0c.s0.setAlpha((int) ((f22 - this.i0) * r3.getAlpha()));
        }
        canvas3.restore();
        fi3 fi3Var4 = this.I4;
        fi3Var4.b();
        if (this.C0 != 0.0f) {
            canvas3.save();
            canvas3.translate(0.0f, this.C0);
            f9 = this.C0 + 0.0f;
        } else {
            f9 = 0.0f;
        }
        float f23 = this.i0;
        if (f23 != 1.0f) {
            int i23 = -1;
            if (f23 != 0.0f) {
                float i24 = Utilities.i(f23 / 0.4f, 1.0f, 0.0f);
                if (hqa.o() >= 2) {
                    fi3Var = fi3Var4;
                    f14 = 1.0f;
                    f13 = f6;
                    i12 = -1;
                    i23 = canvas3.saveLayerAlpha(j47.z(1.0f, i24, bm.M(8.0f), bm.M(lx9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.i0) * 255.0f), 31);
                    i11 = 1;
                } else {
                    fi3Var = fi3Var4;
                    f13 = f6;
                    i12 = -1;
                    f14 = 1.0f;
                    int save = canvas3.save();
                    i11 = 1;
                    canvas3.clipRect(j47.z(1.0f, i24, bm.M(8.0f), bm.M(lx9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    i23 = save;
                }
                canvas3.translate((-(getMeasuredWidth() - bm.M(74.0f))) * 0.7f * this.i0, 0.0f);
                f7 += (-(getMeasuredWidth() - bm.M(74.0f))) * 0.7f * this.i0;
            } else {
                fi3Var = fi3Var4;
                f13 = f6;
                f14 = 1.0f;
                i11 = 1;
                i12 = -1;
            }
            float f24 = f7;
            if (this.w1 != 0.0f || this.o1 != 0.0f) {
                canvas3.save();
                p0c.s0.setColor(p0c.u0(p0c.X5, k0cVar2));
                rectF2.set(getMeasuredWidth() - bm.M(64.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF2.offset(0.0f, -this.E3);
                canvas3.drawRoundRect(rectF2, M2, M2, p0c.s0);
                if (this.q4) {
                    canvas3.drawRoundRect(rectF2, M2, M2, p0c.r0);
                }
                if (this.J0 != 0 && (!hqa.n1 || this.D1 != 0.0f)) {
                    p0c.s0.setColor(bm.U0(this.D1, f14, 0, p0c.u0(p0c.m9, k0cVar2)));
                    p0c.s0.setAlpha((int) ((f14 - this.i0) * r0.getAlpha()));
                } else if (getIsPinned() || this.z3) {
                    p0c.s0.setColor(p0c.u0(p0c.m9, k0cVar2));
                    p0c.s0.setAlpha((int) ((f14 - this.i0) * r0.getAlpha()));
                }
                canvas3.restore();
            }
            float f25 = this.w1;
            float f26 = this.o1;
            if (f25 != 0.0f) {
                if (f26 < f14) {
                    float f27 = f26 + 0.10666667f;
                    this.o1 = f27;
                    if (f27 > f14) {
                        this.o1 = f14;
                    }
                    i9 = i11;
                }
                i9 = 0;
            } else {
                if (f26 > 0.0f) {
                    float f28 = f26 - 0.10666667f;
                    this.o1 = f28;
                    if (f28 < 0.0f) {
                        this.o1 = 0.0f;
                    }
                    i9 = i11;
                }
                i9 = 0;
            }
            if (this.G2) {
                rg0.r(this.J2, this.K2, p0c.X0);
                p0c.X0.draw(canvas3);
            }
            boolean z22 = this.r2;
            int M3 = bm.M((z22 || hqa.m1) ? 10.0f : 14.0f);
            if (((!z22 && !hqa.m1) || W()) && S()) {
                M3 -= bm.M(W() ? 8.0f : 9.0f);
            }
            if (this.z2 != null) {
                if (!this.D2 || this.A2) {
                    f15 = 24.0f;
                    i13 = i23;
                } else {
                    if (this.C2 && this.E2 == null) {
                        Paint paint = new Paint();
                        this.E2 = paint;
                        paint.setShader(new LinearGradient(0.0f, 0.0f, bm.M(24.0f), 0.0f, new int[]{i12, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.E2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    } else if (this.F2 == null) {
                        Paint paint2 = new Paint();
                        this.F2 = paint2;
                        paint2.setShader(new LinearGradient(0.0f, 0.0f, bm.M(24.0f), 0.0f, new int[]{0, i12}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.F2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    f15 = 24.0f;
                    i13 = i23;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), xw7.d4, 31);
                    int i25 = this.x2;
                    canvas3.clipRect(i25, 0, this.y2 + i25, getMeasuredHeight());
                }
                if (this.J0 != 0) {
                    TextPaint textPaint3 = p0c.y0[this.E0 ? 1 : 0];
                    int u03 = p0c.u0(p0c.S8, k0cVar2);
                    textPaint3.linkColor = u03;
                    textPaint3.setColor(u03);
                } else if (this.h2 != null || ((di3Var = this.G0) != null && di3Var.g == 2)) {
                    TextPaint textPaint4 = p0c.y0[this.E0 ? 1 : 0];
                    int u04 = p0c.u0(p0c.T8, k0cVar2);
                    textPaint4.linkColor = u04;
                    textPaint4.setColor(u04);
                } else {
                    TextPaint textPaint5 = p0c.y0[this.E0 ? 1 : 0];
                    int u05 = p0c.u0(p0c.R8, k0cVar2);
                    textPaint5.linkColor = u05;
                    textPaint5.setColor(u05);
                }
                canvas3.save();
                canvas3.translate(this.x2 + this.B2, M3);
                this.z2.draw(canvas3);
                StaticLayout staticLayout4 = this.z2;
                z10 = z22;
                fi3Var2 = fi3Var;
                i14 = i11;
                bn.drawAnimatedEmojis(canvas3, staticLayout4, this.p3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, Q(0, staticLayout4.getPaint().getColor()));
                canvas3.restore();
                if (this.D2 && !this.A2) {
                    canvas3.save();
                    boolean z23 = this.C2;
                    int i26 = this.x2;
                    if (z23) {
                        canvas3.translate(i26, 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, bm.M(f15), getMeasuredHeight(), this.E2);
                    } else {
                        canvas3.translate((i26 + this.y2) - bm.M(f15), 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, bm.M(f15), getMeasuredHeight(), this.F2);
                    }
                    canvas3.restore();
                    canvas3.restore();
                }
            } else {
                f15 = 24.0f;
                i13 = i23;
                z10 = z22;
                fi3Var2 = fi3Var;
                i14 = i11;
            }
            if (this.N2 != null && this.J0 == 0) {
                canvas3.save();
                canvas3.translate(this.L2, this.M2);
                TextPaint timeTextPaint = getTimeTextPaint();
                if (getIsPinned()) {
                    canvas3.translate(bm.M(20.0f), 0.0f);
                    float height = (this.N2.getHeight() / f13) - bm.M(8.5f);
                    float f29 = -bm.M(20.0f);
                    float M4 = bm.M(6.0f) + this.N2.getWidth();
                    Drawable drawable = (!this.G3 || T()) ? p0c.i1 : p0c.j1;
                    int M5 = (int) (((bm.M(17.0f) - drawable.getIntrinsicHeight()) / f13) + height);
                    int M6 = bm.M(4.0f) + ((int) f29);
                    drawable.setBounds(M6, M5, drawable.getIntrinsicWidth() + M6, drawable.getIntrinsicHeight() + M5);
                    int alpha = timeTextPaint.getAlpha();
                    timeTextPaint.setAlpha(27);
                    canvas3.drawRoundRect(f29, height, M4, height + bm.M(17.0f), bm.M(8.5f), bm.M(8.5f), timeTextPaint);
                    timeTextPaint.setAlpha(alpha);
                    drawable.draw(canvas3);
                }
                int color = this.N2.getPaint().getColor();
                int color2 = (timeTextPaint != p0c.F0 || k0cVar2 == null) ? timeTextPaint.getColor() : p0c.u0(p0c.k9, k0cVar2);
                int i27 = color != color2 ? i14 : 0;
                if (i27 != 0) {
                    this.N2.getPaint().setColor(color2);
                }
                this.N2.draw(canvas3);
                if (i27 != 0) {
                    this.N2.getPaint().setColor(color);
                }
                canvas3.restore();
            }
            if (K()) {
                p0c.Y0.setBounds(this.O2, ((this.N2.getHeight() - p0c.Y0.getIntrinsicHeight()) / 2) + this.M2, p0c.Y0.getIntrinsicWidth() + this.O2, p0c.Y0.getIntrinsicHeight() + ((this.N2.getHeight() - p0c.Y0.getIntrinsicHeight()) / 2) + this.M2);
                p0c.Y0.draw(canvas3);
            }
            if (this.s3 != null && !W()) {
                if (this.J0 != 0) {
                    TextPaint textPaint6 = p0c.D0;
                    int u06 = p0c.u0(p0c.h9, k0cVar2);
                    textPaint6.linkColor = u06;
                    textPaint6.setColor(u06);
                } else if (this.l2 != null) {
                    TextPaint textPaint7 = p0c.D0;
                    int u07 = p0c.u0(p0c.d9, k0cVar2);
                    textPaint7.linkColor = u07;
                    textPaint7.setColor(u07);
                } else {
                    TextPaint textPaint8 = p0c.D0;
                    int u08 = p0c.u0(p0c.g9, k0cVar2);
                    textPaint8.linkColor = u08;
                    textPaint8.setColor(u08);
                }
                canvas3.save();
                canvas3.translate(this.r3, this.q3);
                try {
                    this.s3.draw(canvas3);
                    StaticLayout staticLayout5 = this.s3;
                    bn.drawAnimatedEmojis(canvas3, staticLayout5, this.n3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, Q(i14, staticLayout5.getPaint().getColor()));
                } catch (Exception e) {
                    zf4.f(e);
                }
                canvas3.restore();
            }
            if (this.e3 != null) {
                if (this.J0 == 0) {
                    TextPaint textPaint9 = p0c.C0[this.E0 ? 1 : 0];
                    int u09 = p0c.u0(p0c.a9, k0cVar2);
                    textPaint9.linkColor = u09;
                    textPaint9.setColor(u09);
                } else if (this.g2 != null) {
                    TextPaint textPaint10 = p0c.C0[this.E0 ? 1 : 0];
                    int u010 = p0c.u0(p0c.f9, k0cVar2);
                    textPaint10.linkColor = u010;
                    textPaint10.setColor(u010);
                } else {
                    TextPaint textPaint11 = p0c.C0[this.E0 ? 1 : 0];
                    int u011 = p0c.u0(p0c.b9, k0cVar2);
                    textPaint11.linkColor = u011;
                    textPaint11.setColor(u011);
                }
                float M7 = bm.M(14.0f);
                fi3 fi3Var5 = fi3Var2;
                boolean z24 = fi3Var5.m;
                int i28 = this.a3;
                float f30 = fi3Var5.l;
                float f31 = z24 ? i28 - (f30 * M7) : i28 + (f30 * M7);
                if (((!z10 && !hqa.m1) || W()) && S()) {
                    f31 -= bm.M(W() ? 10.0f : 11.0f);
                }
                if (fi3Var5.l != 1.0f) {
                    canvas3.save();
                    canvas3.translate(this.b3, f31);
                    int alpha2 = this.e3.getPaint().getAlpha();
                    this.e3.getPaint().setAlpha((int) ((1.0f - fi3Var5.l) * alpha2));
                    ArrayList arrayList = this.j3;
                    if (arrayList.isEmpty()) {
                        f19 = M7;
                        rectF = rectF2;
                        k0cVar4 = k0cVar2;
                        ci3Var4 = ci3Var3;
                        fi3Var3 = fi3Var5;
                        i18 = alpha2;
                        f16 = 1.0f;
                        this.e3.draw(canvas3);
                        StaticLayout staticLayout6 = this.e3;
                        bn.drawAnimatedEmojis(canvas3, staticLayout6, this.m3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, Q(2, staticLayout6.getPaint().getColor()));
                    } else {
                        try {
                            canvas3.save();
                            d1b.d(canvas3, arrayList);
                            this.e3.draw(canvas3);
                            try {
                                StaticLayout staticLayout7 = this.e3;
                                try {
                                    ci3Var4 = ci3Var3;
                                    i18 = alpha2;
                                    f19 = M7;
                                    k0cVar4 = k0cVar2;
                                    f16 = 1.0f;
                                    rectF = rectF2;
                                    fi3Var3 = fi3Var5;
                                } catch (Exception e2) {
                                    e = e2;
                                    f19 = M7;
                                    rectF = rectF2;
                                    k0cVar4 = k0cVar2;
                                    ci3Var4 = ci3Var3;
                                    fi3Var3 = fi3Var5;
                                    i18 = alpha2;
                                    f16 = 1.0f;
                                    zf4.f(e);
                                    this.e3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z25 = fi3Var3.m;
                                    int i29 = this.a3;
                                    float f32 = fi3Var3.l;
                                    if (!z25) {
                                    }
                                    if (!z10) {
                                        z16 -= bm.M(W() ? 10.0f : 11.0f);
                                        canvas3.translate(this.d3, z16);
                                        staticLayout3 = this.f3;
                                        if (staticLayout3 != null) {
                                            int alpha3 = staticLayout3.getPaint().getAlpha();
                                            this.f3.getPaint().setAlpha((int) (alpha3 * fi3Var3.l));
                                            this.f3.draw(canvas3);
                                            this.f3.getPaint().setAlpha(alpha3);
                                        }
                                        canvas3.restore();
                                        if (this.f3 != null) {
                                            canvas3.save();
                                            s0.b(fp2.p(p0c.t0(p0c.j9), (int) (Color.alpha(r4) * fi3Var3.l)));
                                            boolean z26 = fi3Var3.m;
                                            int i30 = this.a3;
                                            float f33 = fi3Var3.l;
                                            if (!z26) {
                                            }
                                            if (!z10) {
                                                z17 -= bm.M(W() ? 10.0f : 11.0f);
                                                if (i17 != 1) {
                                                }
                                                canvas3.translate(this.C4, z17 + (i17 == 1 ? bm.M(f16) : 0));
                                                s0.draw(canvas3);
                                                invalidate();
                                                canvas3.restore();
                                            }
                                            z17 -= bm.M(W() ? 10.0f : 11.0f);
                                            if (i17 != 1) {
                                            }
                                            canvas3.translate(this.C4, z17 + (i17 == 1 ? bm.M(f16) : 0));
                                            s0.draw(canvas3);
                                            invalidate();
                                            canvas3.restore();
                                        }
                                        if (this.h3 != null) {
                                        }
                                        if (this.J0 != 0) {
                                        }
                                        float f34 = 12.5f;
                                        if (ii3Var3.k4) {
                                        }
                                        k0cVar3 = k0cVar4;
                                        if (ii3Var3.b1) {
                                        }
                                        if (ii3Var3.j1 != 2) {
                                        }
                                        i7 = 17;
                                        if (ii3Var3.j4) {
                                        }
                                        z4 = z11 ? 1 : 0;
                                        if (!ii3Var3.y3) {
                                        }
                                        if (!wi6.a0) {
                                        }
                                        p0c.W0.setAlpha((int) (ii3Var3.x3 * 255.0f));
                                        rg0.r(ii3Var3.D3, ii3Var3.C3, p0c.W0);
                                        p0c.W0.draw(canvas3);
                                        float f35 = ii3Var3.S3.e;
                                        if (ii3Var3.t3) {
                                        }
                                        ii3Var = ii3Var3;
                                        f10 = f16;
                                        if (ii3Var.H3) {
                                        }
                                        if (ii3Var.R1 > 0) {
                                        }
                                        xcdVar = ii3Var.t0;
                                        if (xcdVar != null) {
                                        }
                                        i15 = i13;
                                        r12 = z11;
                                        if (i15 != -1) {
                                        }
                                        z5 = ii3Var.b2;
                                        imageReceiver = ii3Var.Y1;
                                        if (z5) {
                                        }
                                        z6 = ii3Var.x;
                                        ai3Var = ii3Var.u0;
                                        if (z6) {
                                        }
                                        if (ii3Var.b2) {
                                        }
                                        if (imageReceiver.R0) {
                                        }
                                        if (ii3Var.i0 > 0.0f) {
                                        }
                                        ii3Var2 = ii3Var;
                                        if (ii3Var2.C0 != 0.0f) {
                                        }
                                        if (ii3Var2.w1 != 0.0f) {
                                        }
                                        if (z2) {
                                        }
                                        if (ii3Var2.s2) {
                                        }
                                        f11 = 0.0f;
                                        i10 = 1;
                                        if (ii3Var2.t1 != f11) {
                                        }
                                        canvas2 = canvas;
                                        if (z19) {
                                        }
                                        z7 = ii3Var2.y3;
                                        if (!z7) {
                                        }
                                        float f36 = ii3Var2.x3;
                                        if (z7) {
                                        }
                                    }
                                    z16 -= bm.M(W() ? 10.0f : 11.0f);
                                    canvas3.translate(this.d3, z16);
                                    staticLayout3 = this.f3;
                                    if (staticLayout3 != null) {
                                    }
                                    canvas3.restore();
                                    if (this.f3 != null) {
                                    }
                                    if (this.h3 != null) {
                                    }
                                    if (this.J0 != 0) {
                                    }
                                    float f342 = 12.5f;
                                    if (ii3Var3.k4) {
                                    }
                                    k0cVar3 = k0cVar4;
                                    if (ii3Var3.b1) {
                                    }
                                    if (ii3Var3.j1 != 2) {
                                    }
                                    i7 = 17;
                                    if (ii3Var3.j4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!ii3Var3.y3) {
                                    }
                                    if (!wi6.a0) {
                                    }
                                    p0c.W0.setAlpha((int) (ii3Var3.x3 * 255.0f));
                                    rg0.r(ii3Var3.D3, ii3Var3.C3, p0c.W0);
                                    p0c.W0.draw(canvas3);
                                    float f352 = ii3Var3.S3.e;
                                    if (ii3Var3.t3) {
                                    }
                                    ii3Var = ii3Var3;
                                    f10 = f16;
                                    if (ii3Var.H3) {
                                    }
                                    if (ii3Var.R1 > 0) {
                                    }
                                    xcdVar = ii3Var.t0;
                                    if (xcdVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = ii3Var.b2;
                                    imageReceiver = ii3Var.Y1;
                                    if (z5) {
                                    }
                                    z6 = ii3Var.x;
                                    ai3Var = ii3Var.u0;
                                    if (z6) {
                                    }
                                    if (ii3Var.b2) {
                                    }
                                    if (imageReceiver.R0) {
                                    }
                                    if (ii3Var.i0 > 0.0f) {
                                    }
                                    ii3Var2 = ii3Var;
                                    if (ii3Var2.C0 != 0.0f) {
                                    }
                                    if (ii3Var2.w1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (ii3Var2.s2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (ii3Var2.t1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = ii3Var2.y3;
                                    if (!z7) {
                                    }
                                    float f362 = ii3Var2.x3;
                                    if (z7) {
                                    }
                                }
                                try {
                                    bn.drawAnimatedEmojis(canvas3, staticLayout7, this.m3, -0.075f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, Q(2, staticLayout7.getPaint().getColor()));
                                    canvas3.restore();
                                    for (int i31 = 0; i31 < arrayList.size(); i31++) {
                                        d1b d1bVar = (d1b) arrayList.get(i31);
                                        d1bVar.h(this.e3.getPaint().getColor());
                                        d1bVar.draw(canvas3);
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    zf4.f(e);
                                    this.e3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z252 = fi3Var3.m;
                                    int i292 = this.a3;
                                    float f322 = fi3Var3.l;
                                    if (!z252) {
                                    }
                                    if (!z10) {
                                    }
                                    z16 -= bm.M(W() ? 10.0f : 11.0f);
                                    canvas3.translate(this.d3, z16);
                                    staticLayout3 = this.f3;
                                    if (staticLayout3 != null) {
                                    }
                                    canvas3.restore();
                                    if (this.f3 != null) {
                                    }
                                    if (this.h3 != null) {
                                    }
                                    if (this.J0 != 0) {
                                    }
                                    float f3422 = 12.5f;
                                    if (ii3Var3.k4) {
                                    }
                                    k0cVar3 = k0cVar4;
                                    if (ii3Var3.b1) {
                                    }
                                    if (ii3Var3.j1 != 2) {
                                    }
                                    i7 = 17;
                                    if (ii3Var3.j4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!ii3Var3.y3) {
                                    }
                                    if (!wi6.a0) {
                                    }
                                    p0c.W0.setAlpha((int) (ii3Var3.x3 * 255.0f));
                                    rg0.r(ii3Var3.D3, ii3Var3.C3, p0c.W0);
                                    p0c.W0.draw(canvas3);
                                    float f3522 = ii3Var3.S3.e;
                                    if (ii3Var3.t3) {
                                    }
                                    ii3Var = ii3Var3;
                                    f10 = f16;
                                    if (ii3Var.H3) {
                                    }
                                    if (ii3Var.R1 > 0) {
                                    }
                                    xcdVar = ii3Var.t0;
                                    if (xcdVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = ii3Var.b2;
                                    imageReceiver = ii3Var.Y1;
                                    if (z5) {
                                    }
                                    z6 = ii3Var.x;
                                    ai3Var = ii3Var.u0;
                                    if (z6) {
                                    }
                                    if (ii3Var.b2) {
                                    }
                                    if (imageReceiver.R0) {
                                    }
                                    if (ii3Var.i0 > 0.0f) {
                                    }
                                    ii3Var2 = ii3Var;
                                    if (ii3Var2.C0 != 0.0f) {
                                    }
                                    if (ii3Var2.w1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (ii3Var2.s2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (ii3Var2.t1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = ii3Var2.y3;
                                    if (!z7) {
                                    }
                                    float f3622 = ii3Var2.x3;
                                    if (z7) {
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                f19 = M7;
                                rectF = rectF2;
                                k0cVar4 = k0cVar2;
                                ci3Var4 = ci3Var3;
                                fi3Var3 = fi3Var5;
                                i18 = alpha2;
                                f16 = 1.0f;
                                zf4.f(e);
                                this.e3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z2522 = fi3Var3.m;
                                int i2922 = this.a3;
                                float f3222 = fi3Var3.l;
                                if (!z2522) {
                                }
                                if (!z10) {
                                }
                                z16 -= bm.M(W() ? 10.0f : 11.0f);
                                canvas3.translate(this.d3, z16);
                                staticLayout3 = this.f3;
                                if (staticLayout3 != null) {
                                }
                                canvas3.restore();
                                if (this.f3 != null) {
                                }
                                if (this.h3 != null) {
                                }
                                if (this.J0 != 0) {
                                }
                                float f34222 = 12.5f;
                                if (ii3Var3.k4) {
                                }
                                k0cVar3 = k0cVar4;
                                if (ii3Var3.b1) {
                                }
                                if (ii3Var3.j1 != 2) {
                                }
                                i7 = 17;
                                if (ii3Var3.j4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!ii3Var3.y3) {
                                }
                                if (!wi6.a0) {
                                }
                                p0c.W0.setAlpha((int) (ii3Var3.x3 * 255.0f));
                                rg0.r(ii3Var3.D3, ii3Var3.C3, p0c.W0);
                                p0c.W0.draw(canvas3);
                                float f35222 = ii3Var3.S3.e;
                                if (ii3Var3.t3) {
                                }
                                ii3Var = ii3Var3;
                                f10 = f16;
                                if (ii3Var.H3) {
                                }
                                if (ii3Var.R1 > 0) {
                                }
                                xcdVar = ii3Var.t0;
                                if (xcdVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = ii3Var.b2;
                                imageReceiver = ii3Var.Y1;
                                if (z5) {
                                }
                                z6 = ii3Var.x;
                                ai3Var = ii3Var.u0;
                                if (z6) {
                                }
                                if (ii3Var.b2) {
                                }
                                if (imageReceiver.R0) {
                                }
                                if (ii3Var.i0 > 0.0f) {
                                }
                                ii3Var2 = ii3Var;
                                if (ii3Var2.C0 != 0.0f) {
                                }
                                if (ii3Var2.w1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (ii3Var2.s2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (ii3Var2.t1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z19) {
                                }
                                z7 = ii3Var2.y3;
                                if (!z7) {
                                }
                                float f36222 = ii3Var2.x3;
                                if (z7) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            f19 = M7;
                        }
                    }
                    this.e3.getPaint().setAlpha(i18);
                    canvas3.restore();
                } else {
                    f19 = M7;
                    rectF = rectF2;
                    k0cVar4 = k0cVar2;
                    ci3Var4 = ci3Var3;
                    fi3Var3 = fi3Var5;
                    f16 = 1.0f;
                }
                canvas3.save();
                boolean z25222 = fi3Var3.m;
                int i29222 = this.a3;
                float f32222 = fi3Var3.l;
                z16 = !z25222 ? ho4.z(f16, f32222, f19, i29222) : j47.z(f16, f32222, f19, i29222);
                if (((!z10 && !hqa.m1) || W()) && S()) {
                    z16 -= bm.M(W() ? 10.0f : 11.0f);
                }
                canvas3.translate(this.d3, z16);
                staticLayout3 = this.f3;
                if (staticLayout3 != null && fi3Var3.l > 0.0f) {
                    int alpha32 = staticLayout3.getPaint().getAlpha();
                    this.f3.getPaint().setAlpha((int) (alpha32 * fi3Var3.l));
                    this.f3.draw(canvas3);
                    this.f3.getPaint().setAlpha(alpha32);
                }
                canvas3.restore();
                if (this.f3 != null && (((i17 = this.j2) >= 0 || (fi3Var3.l > 0.0f && (i17 = fi3Var3.n) >= 0)) && (s0 = p0c.s0(i17)) != null)) {
                    canvas3.save();
                    s0.b(fp2.p(p0c.t0(p0c.j9), (int) (Color.alpha(r4) * fi3Var3.l)));
                    boolean z262 = fi3Var3.m;
                    int i302 = this.a3;
                    float f332 = fi3Var3.l;
                    z17 = !z262 ? ho4.z(f16, f332, f19, i302) : j47.z(f16, f332, f19, i302);
                    if (((!z10 && !hqa.m1) || W()) && S()) {
                        z17 -= bm.M(W() ? 10.0f : 11.0f);
                    }
                    if (i17 != 1 || i17 == 4) {
                        canvas3.translate(this.C4, z17 + (i17 == 1 ? bm.M(f16) : 0));
                    } else {
                        canvas3.translate(this.C4, ((bm.M(18.0f) - s0.getIntrinsicHeight()) / f13) + z17);
                    }
                    s0.draw(canvas3);
                    invalidate();
                    canvas3.restore();
                }
            } else {
                rectF = rectF2;
                k0cVar4 = k0cVar2;
                ci3Var4 = ci3Var3;
                fi3Var3 = fi3Var2;
                f16 = 1.0f;
            }
            if (this.h3 != null) {
                canvas3.save();
                if (this.b0 == null) {
                    this.b0 = new Paint(1);
                }
                kc1 kc1Var = this.c0;
                if (kc1Var == null) {
                    kc1Var = new kc1(this);
                    this.c0 = kc1Var;
                    z15 = false;
                    final boolean z27 = false ? 1 : 0;
                    kc1Var.h = new Runnable(this) { // from class: yh3
                        public final /* synthetic */ ii3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = z27;
                            ii3 ii3Var4 = this.b;
                            switch (b3) {
                                case 0:
                                    ei3 ei3Var = ii3Var4.d0;
                                    if (ei3Var != null) {
                                        ei3Var.o(ii3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    ei3 ei3Var2 = ii3Var4.d0;
                                    if (ei3Var2 != null) {
                                        ei3Var2.v(ii3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    final byte b3 = 1;
                    Runnable runnable = new Runnable(this) { // from class: yh3
                        public final /* synthetic */ ii3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            ii3 ii3Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    ei3 ei3Var = ii3Var4.d0;
                                    if (ei3Var != null) {
                                        ei3Var.o(ii3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    ei3 ei3Var2 = ii3Var4.d0;
                                    if (ei3Var2 != null) {
                                        ei3Var2.v(ii3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    kc1Var.l = true;
                    kc1Var.j = runnable;
                } else {
                    z15 = false;
                }
                if (this.f0 && this.M4 != 0 && ((i16 = this.j1) == 0 || i16 == 7 || i16 == 8)) {
                    int p = fp2.p(this.a0.getColor(), p0c.h1() ? 36 : 26);
                    kc1Var.g.setColor(p);
                    tx9 tx9Var = kc1Var.e;
                    if (tx9Var != null) {
                        p0c.F1(tx9Var, p, true);
                    }
                    kc1 kc1Var2 = this.c0;
                    kc1Var2.i = z15;
                    kc1Var2.c = z15 ? 1 : 0;
                    int i32 = this.M4;
                    if (i32 != 0 && i32 > 0) {
                        float f37 = this.a3;
                        if (((!z10 && !hqa.m1) || W()) && S()) {
                            f37 -= bm.M(W() ? 10.0f : 11.0f);
                        }
                        RectF rectF3 = bm.P;
                        float primaryHorizontal = this.e3.getPrimaryHorizontal(z15 ? 1 : 0) + bm.M(f13) + this.b3;
                        float f38 = this.b3;
                        StaticLayout staticLayout8 = this.e3;
                        rectF3.set(primaryHorizontal, f37, (staticLayout8.getPrimaryHorizontal(Math.min(staticLayout8.getText().length(), this.M4)) + f38) - bm.M(3.0f), this.g3 - bm.M(4.0f));
                        rectF3.inset(-bm.M(8.0f), -bm.M(4.0f));
                        if (rectF3.right > rectF3.left) {
                            this.c0.a(rectF3);
                        }
                    }
                    float lineLeft = this.h3.getLineLeft(z15 ? 1 : 0);
                    RectF rectF4 = bm.P;
                    rectF4.set(this.c3 + lineLeft + bm.M(f13), bm.M(f13) + this.g3, this.h3.getLineWidth(z15 ? 1 : 0) + this.c3 + lineLeft + bm.M(12.0f), this.h3.getHeight() + this.g3);
                    rectF4.inset(-bm.M(8.0f), -bm.M(3.0f));
                    this.c0.a(rectF4);
                    kc1 kc1Var3 = this.c0;
                    kc1Var3.c(canvas3, kc1Var3.g);
                    tx9 tx9Var2 = kc1Var3.e;
                    if (tx9Var2 != null) {
                        tx9Var2.draw(canvas3);
                    }
                    p0c.r1.setAlpha(xw7.I1);
                    rg0.s(p0c.r1, rectF4.right - bm.M(18.0f), xr1.y(rectF4.height(), p0c.r1.getIntrinsicHeight(), f13, rectF4.top));
                    p0c.r1.draw(canvas3);
                }
                canvas3.translate(this.c3, this.g3);
                ArrayList arrayList2 = this.l3;
                if (arrayList2.isEmpty()) {
                    b = 3;
                    this.h3.draw(canvas3);
                    StaticLayout staticLayout9 = this.h3;
                    bn.drawAnimatedEmojis(canvas3, staticLayout9, this.o3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, Q(3, staticLayout9.getPaint().getColor()));
                } else {
                    try {
                        canvas3.save();
                        d1b.d(canvas3, arrayList2);
                        this.h3.draw(canvas3);
                        staticLayout2 = this.h3;
                        b = 3;
                    } catch (Exception e6) {
                        e = e6;
                        b = 3;
                    }
                    try {
                        bn.drawAnimatedEmojis(canvas3, staticLayout2, this.o3, -0.075f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, Q(3, staticLayout2.getPaint().getColor()));
                        canvas3.restore();
                        for (int i33 = z15 ? 1 : 0; i33 < arrayList2.size(); i33++) {
                            d1b d1bVar2 = (d1b) arrayList2.get(i33);
                            d1bVar2.h(this.h3.getPaint().getColor());
                            d1bVar2.draw(canvas3);
                        }
                    } catch (Exception e7) {
                        e = e7;
                        zf4.f(e);
                        canvas.restore();
                        z11 = z15;
                        if (this.J0 != 0) {
                        }
                        float f342222 = 12.5f;
                        if (ii3Var3.k4) {
                        }
                        k0cVar3 = k0cVar4;
                        if (ii3Var3.b1) {
                        }
                        if (ii3Var3.j1 != 2) {
                        }
                        i7 = 17;
                        if (ii3Var3.j4) {
                        }
                        z4 = z11 ? 1 : 0;
                        if (!ii3Var3.y3) {
                        }
                        if (!wi6.a0) {
                        }
                        p0c.W0.setAlpha((int) (ii3Var3.x3 * 255.0f));
                        rg0.r(ii3Var3.D3, ii3Var3.C3, p0c.W0);
                        p0c.W0.draw(canvas3);
                        float f352222 = ii3Var3.S3.e;
                        if (ii3Var3.t3) {
                        }
                        ii3Var = ii3Var3;
                        f10 = f16;
                        if (ii3Var.H3) {
                        }
                        if (ii3Var.R1 > 0) {
                        }
                        xcdVar = ii3Var.t0;
                        if (xcdVar != null) {
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                        z5 = ii3Var.b2;
                        imageReceiver = ii3Var.Y1;
                        if (z5) {
                        }
                        z6 = ii3Var.x;
                        ai3Var = ii3Var.u0;
                        if (z6) {
                            if (!ii3Var.y) {
                            }
                            if (!ii3Var.O0) {
                                float centerX = ai3Var.F.centerX() + bm.M(20.33f);
                                float centerY = ai3Var.F.centerY() + bm.M(19.0f);
                                cm0Var = ii3Var.D0;
                                if (cm0Var == null) {
                                }
                                eu3.d(cm0Var, centerX, centerY, i7);
                                canvas3.drawCircle(ii3Var.D0.getBounds().exactCenterX(), ii3Var.D0.getBounds().exactCenterY(), bm.M(8.0f), p0c.k0(p0c.u0(p0c.X5, k0cVar3)));
                                ii3Var.D0.draw(canvas3);
                            }
                        }
                        if (ii3Var.b2) {
                        }
                        if (imageReceiver.R0) {
                            i9 = 1;
                        }
                        if (ii3Var.i0 > 0.0f) {
                        }
                        ii3Var2 = ii3Var;
                        if (ii3Var2.C0 != 0.0f) {
                        }
                        if (ii3Var2.w1 != 0.0f) {
                        }
                        if (z2) {
                            canvas3.save();
                            canvas3.translate(0.0f, (-ii3Var2.E3) - (ii3Var2.h * ii3Var2.i0));
                            canvas3.clipRect(0.0f, (f10 - ii3Var2.e2.J) * ii3Var2.getMeasuredHeight(), ii3Var2.getMeasuredWidth(), ii3Var2.getMeasuredHeight());
                            ii3Var2.e2.c(canvas3, r12);
                            canvas3.restore();
                        }
                        if (ii3Var2.s2) {
                        }
                        f11 = 0.0f;
                        i10 = 1;
                        if (ii3Var2.t1 != f11) {
                        }
                        canvas2 = canvas;
                        if (z19) {
                        }
                        z7 = ii3Var2.y3;
                        if (!z7) {
                        }
                        float f362222 = ii3Var2.x3;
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
            if (this.J0 != 0) {
                int i34 = (this.S2 ? 1 : 0) + (this.Q2 ? 2 : z11 ? 1 : 0) + (this.R2 ? 4 : z11 ? 1 : 0);
                int i35 = this.x4;
                if (i35 >= 0 && i35 != i34 && !this.z4) {
                    F(i35, i34);
                }
                boolean z28 = this.z4;
                if (z28) {
                    i34 = this.v4;
                }
                boolean z29 = (i34 & 1) != 0 ? true : z11 ? 1 : 0;
                boolean z30 = (i34 & 2) != 0 ? true : z11 ? 1 : 0;
                boolean z31 = (i34 & 4) != 0 ? true : z11 ? 1 : 0;
                if (z28) {
                    int i36 = this.w4;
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
                        I(canvas, z32, z33, z14, false, f16 - this.y4);
                        I(canvas, z29, z30, z13, false, this.y4);
                    } else {
                        I(canvas, z29, z30, z13, true, this.y4);
                    }
                    ii3Var3 = this;
                    canvas3 = canvas;
                } else {
                    i8 = 4;
                    canvas3 = canvas;
                    I(canvas3, z29, z30, z31, false, 1.0f);
                    ii3Var3 = this;
                }
                ii3Var3.x4 = (ii3Var3.S2 ? 1 : 0) + (ii3Var3.Q2 ? 2 : z11 ? 1 : 0) + (ii3Var3.R2 ? i8 : z11 ? 1 : 0);
            } else {
                canvas3 = canvas;
                ii3Var3 = this;
                i8 = 4;
            }
            float f3422222 = 12.5f;
            if (ii3Var3.k4) {
                int M8 = bm.M((z10 || hqa.m1) ? 12.5f : 15.5f);
                if (((!z10 && !hqa.m1) || ii3Var3.W()) && ii3Var3.S()) {
                    M8 -= bm.M(9.0f);
                }
                om omVar = ii3Var3.o4;
                if (omVar != null) {
                    omVar.setBounds(ii3Var3.x2 - bm.M(19.0f), bm.M(-1.0f) + M8, ii3Var3.x2 - bm.M(2.0f), bm.M(16.0f) + M8);
                    k0cVar3 = k0cVar4;
                    omVar.k(Integer.valueOf(p0c.u0(p0c.t9, k0cVar3)));
                    omVar.draw(canvas3);
                    boolean z34 = (!ii3Var3.b1 || ii3Var3.Z0 || ii3Var3.Q0) ? true : z11 ? 1 : 0;
                    if (ii3Var3.j1 != 2 || ((!z34 && ii3Var3.c1 <= 0.0f) || ii3Var3.j4 || !((b2 = ii3Var3.p4) == 0 || b2 == b))) {
                        i7 = 17;
                    } else {
                        float f39 = ii3Var3.c1;
                        if (z34) {
                            if (f39 != f16) {
                                float f40 = f39 + 0.10666667f;
                                ii3Var3.c1 = f40;
                                if (f40 > f16) {
                                    ii3Var3.c1 = f16;
                                } else {
                                    ii3Var3.invalidate();
                                }
                            }
                        } else if (f39 != 0.0f) {
                            float f41 = f39 - 0.10666667f;
                            ii3Var3.c1 = f41;
                            if (f41 < 0.0f) {
                                ii3Var3.c1 = 0.0f;
                            } else {
                                ii3Var3.invalidate();
                            }
                        }
                        float M9 = ((ii3Var3.l4 || ii3Var3.p4 == b) ? ii3Var3.I2 : ii3Var3.H2) - bm.M((z10 || hqa.m1) ? 0.0f : f16);
                        float M10 = bm.M(hqa.m1 ? 13.5f : 17.5f);
                        if (((!z10 && !hqa.m1) || ii3Var3.W()) && ii3Var3.S()) {
                            M10 -= bm.M(ii3Var3.W() ? 8.0f : 9.0f);
                        }
                        rg0.s(p0c.Z0, M9, M10);
                        rg0.s(p0c.a1, M9, M10);
                        i7 = 17;
                        eu3.d(p0c.b1, p0c.Z0.getBounds().exactCenterX() + bm.M(2.0f), p0c.Z0.getBounds().exactCenterY(), 17);
                        if (ii3Var3.c1 != f16) {
                            canvas3.save();
                            float f42 = ii3Var3.c1;
                            canvas3.scale(f42, f42, p0c.Z0.getBounds().centerX(), p0c.Z0.getBounds().centerY());
                            if (ii3Var3.Q0) {
                                p0c.b1.setAlpha((int) (ii3Var3.c1 * 255.0f));
                                p0c.b1.draw(canvas3);
                                p0c.b1.setAlpha(xw7.d4);
                            } else if (ii3Var3.b1) {
                                p0c.a1.setAlpha((int) (ii3Var3.c1 * 255.0f));
                                p0c.a1.draw(canvas3);
                                p0c.a1.setAlpha(xw7.d4);
                            } else {
                                p0c.Z0.setAlpha((int) (ii3Var3.c1 * 255.0f));
                                p0c.Z0.draw(canvas3);
                                p0c.Z0.setAlpha(xw7.d4);
                            }
                            canvas3.restore();
                        } else if (ii3Var3.Q0) {
                            p0c.b1.draw(canvas3);
                        } else if (ii3Var3.b1) {
                            p0c.a1.draw(canvas3);
                        } else {
                            p0c.Z0.draw(canvas3);
                        }
                    }
                    if (ii3Var3.j4) {
                        float M11 = bm.M((z10 || hqa.m1) ? 13.5f : 16.5f);
                        if (((!z10 && !hqa.m1) || ii3Var3.W()) && ii3Var3.S()) {
                            M11 -= bm.M(9.0f);
                        }
                        rg0.s(p0c.c1, ii3Var3.H2 - bm.M(f16), M11);
                        rg0.s(p0c.g1, ii3Var3.H2 - bm.M(f16), M11);
                        p0c.c1.draw(canvas3);
                        p0c.g1.draw(canvas3);
                        wbVar2 = wbVar;
                    } else if (ii3Var3.l4) {
                        int M12 = bm.M((z10 || hqa.m1) ? 12.5f : 15.5f);
                        if (((!z10 && !hqa.m1) || ii3Var3.W()) && ii3Var3.S()) {
                            M12 -= bm.M(9.0f);
                        }
                        om omVar2 = ii3Var3.n4;
                        if (omVar2 != null) {
                            wbVar2 = wbVar;
                            wbVar2.setTranslationX((f24 + ii3Var3.H2) - bm.M(2.0f));
                            wbVar2.setTranslationY((f9 + M12) - bm.M(4.0f));
                            if (ii3Var3.i0 > 0.0f) {
                                omVar2.setBounds(ii3Var3.H2 - bm.M(2.0f), M12 - bm.M(4.0f), bm.M(20.0f) + ii3Var3.H2, bm.M(22.0f) + (M12 - bm.M(4.0f)));
                                omVar2.draw(canvas3);
                                z12 = z11 ? 1 : 0;
                            } else {
                                z12 = true;
                            }
                            omVar2.k(Integer.valueOf(p0c.u0(p0c.t9, k0cVar3)));
                        } else {
                            wbVar2 = wbVar;
                            Drawable drawable2 = pv8.d().e;
                            int M13 = ii3Var3.H2 - bm.M(f16);
                            if (!z10 && !hqa.m1) {
                                f3422222 = 15.5f;
                            }
                            rg0.r(M13, bm.M(f3422222), drawable2);
                            drawable2.draw(canvas3);
                            z12 = z11 ? 1 : 0;
                        }
                        z4 = z12;
                        if (!ii3Var3.y3 || ii3Var3.x3 != 0.0f) {
                            if (!wi6.a0) {
                                Paint paintReorderGradient = ii3Var3.getPaintReorderGradient();
                                paintReorderGradient.setAlpha((int) (ii3Var3.x3 * 255.0f));
                                canvas3.save();
                                canvas3.translate(ii3Var3.D3 - bm.M(f15), ii3Var3.C3);
                                float f43 = f15;
                                canvas.drawRect(0.0f, 0.0f, nu9.f(f43, ii3Var3.D3, ii3Var3.getMeasuredWidth()), bm.M(f43), paintReorderGradient);
                                canvas3 = canvas;
                                canvas3.restore();
                            }
                            p0c.W0.setAlpha((int) (ii3Var3.x3 * 255.0f));
                            rg0.r(ii3Var3.D3, ii3Var3.C3, p0c.W0);
                            p0c.W0.draw(canvas3);
                        }
                        float f3522222 = ii3Var3.S3.e;
                        if (ii3Var3.t3) {
                            RectF rectF5 = rectF;
                            if (((ii3Var3.G3 || ii3Var3.b4) && ii3Var3.L3) || ii3Var3.V3 != f16 || ii3Var3.c4 || ii3Var3.W3 != f16 || ii3Var3.d4 || f3522222 > 0.0f) {
                                boolean T = ii3Var3.T();
                                canvas3 = canvas;
                                f10 = f16;
                                J(canvas3, T, ii3Var3.M3, ii3Var3.N3, ii3Var3.Q3, 1.0f, false);
                                ii3Var = this;
                                if (ii3Var.b4) {
                                    p0c.t0.setAlpha((int) ((f10 - ii3Var.x3) * 255.0f));
                                    if (ii3Var.i4 != null) {
                                        rectF5.set(ii3Var.e4, ii3Var.M3, bm.M(12.666f) + r1 + ii3Var.h4, bm.M(20.666f) + ii3Var.M3);
                                        canvas3.drawRoundRect(rectF5, rectF5.height() / 2.0f, rectF5.height() / 2.0f, (!T || ii3Var.k1 == 0) ? p0c.t0 : p0c.v0);
                                        p0c.J0.setAlpha((int) ((f10 - ii3Var.x3) * 255.0f));
                                        canvas3.save();
                                        canvas3.translate(bm.M(6.333f) + ii3Var.e4, bm.M(4.0f) + ii3Var.M3);
                                        ii3Var.i4.draw(canvas3);
                                        canvas3.restore();
                                    } else {
                                        Drawable drawable3 = p0c.k1;
                                        drawable3.setAlpha((int) ((f10 - ii3Var.x3) * 255.0f));
                                        eu3.d(drawable3, bm.M(10.333f) + ii3Var.e4, bm.M(10.333f) + ii3Var.M3, i7);
                                        drawable3.draw(canvas3);
                                    }
                                }
                                if (ii3Var.c4 || ii3Var.W3 != f10) {
                                    f17 = 10.333f;
                                    rectF5.set(ii3Var.f4, ii3Var.M3, bm.M(20.666f) + r1, bm.M(20.666f) + ii3Var.M3);
                                    float f44 = ii3Var.W3;
                                    if (f44 == f10) {
                                        f44 = f10;
                                    } else if (!ii3Var.c4) {
                                        f44 = f10 - f44;
                                    }
                                    Drawable drawable4 = T ? p0c.o1 : p0c.l1;
                                    drawable4.setAlpha((int) ((f10 - ii3Var.x3) * 255.0f));
                                    eu3.d(drawable4, bm.M(10.333f) + r1, bm.M(10.333f) + ii3Var.M3, i7);
                                    eu3.b(canvas3, drawable4, f44);
                                } else {
                                    f17 = 10.333f;
                                }
                                if ((ii3Var.d4 || f3522222 > 0.0f) && f3522222 != 0.0f) {
                                    rectF5.set(ii3Var.g4, ii3Var.M3, bm.M(20.666f) + r1, bm.M(20.666f) + ii3Var.M3);
                                    Drawable drawable5 = T ? p0c.p1 : p0c.m1;
                                    drawable5.setAlpha((int) ((f10 - ii3Var.x3) * 255.0f));
                                    eu3.d(drawable5, bm.M(f17) + r1, bm.M(f17) + ii3Var.M3, i7);
                                    eu3.b(canvas3, drawable5, f3522222);
                                }
                                if (ii3Var.H3) {
                                    if (ii3Var.J3 == null) {
                                        ii3Var.J3 = (LayerDrawable) ii3Var.getContext().getDrawable(R.drawable.dialog_gram_transfer).mutate();
                                    }
                                    int u012 = p0c.u0(ii3Var.T() ? p0c.P8 : p0c.O8, k0cVar3);
                                    if (ii3Var.K3 != u012) {
                                        Drawable drawable6 = ii3Var.J3.getDrawable(z11 ? 1 : 0);
                                        ii3Var.K3 = u012;
                                        drawable6.setColorFilter(new PorterDuffColorFilter(u012, PorterDuff.Mode.SRC_IN));
                                    }
                                    int M14 = ((bm.M(20.666f) - bm.M(28.0f)) / 2) + ii3Var.M3;
                                    LayerDrawable layerDrawable = ii3Var.J3;
                                    int i37 = ii3Var.I3;
                                    layerDrawable.setBounds(i37, M14, bm.M(28.0f) + i37, bm.M(28.0f) + M14);
                                    ii3Var.J3.setAlpha((int) ((f10 - ii3Var.x3) * 255.0f));
                                    ii3Var.J3.draw(canvas3);
                                }
                                if (ii3Var.R1 > 0) {
                                    float f45 = fi3Var3.l;
                                    if (f45 != f10) {
                                        if (f45 > 0.0f) {
                                            canvas.saveLayerAlpha(0.0f, 0.0f, ii3Var.getWidth(), ii3Var.getHeight(), (int) ((f10 - f45) * 255.0f), 31);
                                            canvas3 = canvas;
                                            if (fi3Var3.m) {
                                                M = -bm.M(14.0f);
                                                f18 = fi3Var3.l;
                                            } else {
                                                M = bm.M(14.0f);
                                                f18 = fi3Var3.l;
                                            }
                                            canvas3.translate(0.0f, M * f18);
                                        }
                                        for (int i38 = z11 ? 1 : 0; i38 < ii3Var.R1; i38++) {
                                            if (ii3Var.U1[i38]) {
                                                if (ii3Var.T1 == null) {
                                                    Paint paint3 = new Paint(1);
                                                    ii3Var.T1 = paint3;
                                                    paint3.setShadowLayer(bm.M(1.34f), 0.0f, bm.M(0.34f), 402653184);
                                                    ii3Var.T1.setColor(z11 ? 1 : 0);
                                                }
                                                RectF rectF6 = bm.P;
                                                ImageReceiver[] imageReceiverArr = ii3Var.V1;
                                                ImageReceiver imageReceiver2 = imageReceiverArr[i38];
                                                rectF6.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.v(), imageReceiverArr[i38].w());
                                                imageReceiverArr[i38].g(canvas3);
                                                if (ii3Var.X1[i38]) {
                                                    Path path = ii3Var.v0;
                                                    if (path == null) {
                                                        ii3Var.v0 = new Path();
                                                    } else {
                                                        path.rewind();
                                                    }
                                                    Path path2 = ii3Var.v0;
                                                    int[] iArr = imageReceiverArr[i38].X0;
                                                    path2.addRoundRect(rectF6, iArr[z11 ? 1 : 0], iArr[1], Path.Direction.CW);
                                                    canvas3.save();
                                                    canvas3.clipPath(ii3Var.v0);
                                                    d1b d1bVar3 = ii3Var.w0;
                                                    if (d1bVar3 == null) {
                                                        d1bVar3 = new d1b();
                                                        ii3Var.w0 = d1bVar3;
                                                    }
                                                    d1bVar3.h(fp2.p(-1, 82));
                                                    d1b d1bVar4 = ii3Var.w0;
                                                    ImageReceiver imageReceiver3 = imageReceiverArr[i38];
                                                    d1bVar4.setBounds((int) imageReceiver3.L0, (int) imageReceiver3.M0, (int) imageReceiver3.v(), (int) imageReceiverArr[i38].w());
                                                    ii3Var.w0.draw(canvas3);
                                                    ii3Var.invalidate();
                                                    canvas3.restore();
                                                }
                                                if (ii3Var.W1[i38]) {
                                                    rg0.r((int) (imageReceiverArr[i38].q() - (p0c.R0.getIntrinsicWidth() / 2)), (int) (imageReceiverArr[i38].r() - (p0c.R0.getIntrinsicHeight() / 2)), p0c.R0);
                                                    p0c.R0.draw(canvas3);
                                                }
                                            }
                                        }
                                        if (fi3Var3.l > 0.0f) {
                                            canvas3.restore();
                                        }
                                    }
                                }
                                xcdVar = ii3Var.t0;
                                if (xcdVar != null && !xcdVar.i()) {
                                    canvas3.save();
                                    canvas3.translate(ii3Var.Y2, (ii3Var.getMeasuredHeight() - bm.M(21.66f)) - (ii3Var.s2 ? 1 : 0));
                                    ii3Var.t0.e(canvas3, ii3Var.Z2 - ii3Var.Y2);
                                    canvas3.restore();
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                    canvas3.restoreToCount(i15);
                                    r12 = z11;
                                }
                            } else {
                                if (ii3Var3.E1) {
                                    canvas3.save();
                                    float a = ii3Var3.F1.a(0.05f);
                                    RectF rectF7 = ii3Var3.H1;
                                    canvas3.scale(a, a, rectF7.centerX(), rectF7.centerY());
                                    ii3Var3.G1.setColor(p0c.u0(p0c.xi, k0cVar3));
                                    canvas3.drawRoundRect(rectF7, rectF7.height() / 2.0f, rectF7.height() / 2.0f, ii3Var3.G1);
                                    dxb dxbVar = ii3Var3.I1;
                                    if (dxbVar != null) {
                                        dxbVar.c(rectF7.left + bm.M(13.0f), rectF7.centerY(), 1.0f, p0c.u0(p0c.Bi, k0cVar3), canvas);
                                    }
                                    canvas.restore();
                                }
                                canvas3 = canvas;
                            }
                        } else {
                            p0c.V0.setAlpha((int) ((f16 - ii3Var3.x3) * 255.0f));
                            RectF rectF8 = rectF;
                            rectF8.set(ii3Var3.v3, ii3Var3.u3, bm.M(20.666f) + r0, bm.M(20.666f) + ii3Var3.u3);
                            float f46 = bm.p * 10.5f;
                            canvas3.drawRoundRect(rectF8, f46, f46, p0c.u0);
                            rg0.r(bm.M(4.5f) + ii3Var3.v3, bm.M(5.0f) + ii3Var3.u3, p0c.V0);
                            p0c.V0.draw(canvas3);
                        }
                        ii3Var = ii3Var3;
                        f10 = f16;
                        if (ii3Var.H3) {
                        }
                        if (ii3Var.R1 > 0) {
                        }
                        xcdVar = ii3Var.t0;
                        if (xcdVar != null) {
                            canvas3.save();
                            canvas3.translate(ii3Var.Y2, (ii3Var.getMeasuredHeight() - bm.M(21.66f)) - (ii3Var.s2 ? 1 : 0));
                            ii3Var.t0.e(canvas3, ii3Var.Z2 - ii3Var.Y2);
                            canvas3.restore();
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                    } else {
                        wbVar2 = wbVar;
                        if (ii3Var3.p4 != 0) {
                            int M15 = bm.M((z10 || hqa.m1) ? 12.0f : 15.0f);
                            if (((!z10 && !hqa.m1) || ii3Var3.W()) && ii3Var3.S()) {
                                M15 -= bm.M(9.0f);
                            }
                            byte b4 = ii3Var3.p4;
                            s4a s4aVar = b4 != 1 ? b4 != b ? p0c.e1 : p0c.f1 : p0c.d1;
                            rg0.r(ii3Var3.H2, M15, s4aVar);
                            s4aVar.draw(canvas3);
                        }
                    }
                    z4 = z11 ? 1 : 0;
                    if (!ii3Var3.y3) {
                    }
                    if (!wi6.a0) {
                    }
                    p0c.W0.setAlpha((int) (ii3Var3.x3 * 255.0f));
                    rg0.r(ii3Var3.D3, ii3Var3.C3, p0c.W0);
                    p0c.W0.draw(canvas3);
                    float f35222222 = ii3Var3.S3.e;
                    if (ii3Var3.t3) {
                    }
                    ii3Var = ii3Var3;
                    f10 = f16;
                    if (ii3Var.H3) {
                    }
                    if (ii3Var.R1 > 0) {
                    }
                    xcdVar = ii3Var.t0;
                    if (xcdVar != null) {
                    }
                    i15 = i13;
                    r12 = z11;
                    if (i15 != -1) {
                    }
                }
            }
            k0cVar3 = k0cVar4;
            if (ii3Var3.b1) {
            }
            if (ii3Var3.j1 != 2) {
            }
            i7 = 17;
            if (ii3Var3.j4) {
            }
            z4 = z11 ? 1 : 0;
            if (!ii3Var3.y3) {
            }
            if (!wi6.a0) {
            }
            p0c.W0.setAlpha((int) (ii3Var3.x3 * 255.0f));
            rg0.r(ii3Var3.D3, ii3Var3.C3, p0c.W0);
            p0c.W0.draw(canvas3);
            float f352222222 = ii3Var3.S3.e;
            if (ii3Var3.t3) {
            }
            ii3Var = ii3Var3;
            f10 = f16;
            if (ii3Var.H3) {
            }
            if (ii3Var.R1 > 0) {
            }
            xcdVar = ii3Var.t0;
            if (xcdVar != null) {
            }
            i15 = i13;
            r12 = z11;
            if (i15 != -1) {
            }
        } else {
            ii3Var = this;
            i7 = 17;
            k0cVar3 = k0cVar2;
            ci3Var4 = ci3Var3;
            wbVar2 = wbVar;
            r12 = 0;
            f10 = 1.0f;
            i8 = 4;
            z4 = false;
            i9 = 0;
        }
        z5 = ii3Var.b2;
        imageReceiver = ii3Var.Y1;
        if (z5) {
            canvas3.save();
            float interpolation2 = ci3Var4.getInterpolation(ii3Var.c2 / 170.0f) + f10;
            canvas3.scale(interpolation2, interpolation2, imageReceiver.q(), imageReceiver.r());
        }
        z6 = ii3Var.x;
        ai3Var = ii3Var.u0;
        if (z6 && (!ii3Var.P || (tL_forumTopic2 = ii3Var.N) == null || tL_forumTopic2.id != 1 || (h99Var = ii3Var.e2) == null || !h99Var.X || h99Var.Y)) {
            if (!ii3Var.y) {
                mi8 mi8Var = ii3Var.Z1;
                if (mi8Var == null) {
                    mi8Var = new mi8();
                    ii3Var.Z1 = mi8Var;
                }
                mi8Var.a((int) ai3Var.F.centerX(), (int) ai3Var.F.centerY(), (int) (ai3Var.F.width() / 2.0f));
                canvas3.save();
                canvas3.clipPath(ii3Var.Z1);
                imageReceiver.i0(ai3Var.F);
                imageReceiver.g(canvas3);
                canvas3.restore();
            } else if (ii3Var.E) {
                eu3.f(imageReceiver, bm.O(f10) + ai3Var.F.centerX(), ai3Var.F.centerY(), bm.M(48.0f), bm.M(48.0f));
                eu3.a(canvas3, p0c.P0, imageReceiver.q(), imageReceiver.r(), bm.M(48.0f));
                imageReceiver.g(canvas3);
            } else {
                boolean z35 = ii3Var.F;
                ai3Var.r = (z35 || ii3Var.J0 != 0) ? true : r12;
                int i39 = ai3Var.z;
                if (z35) {
                    ai3Var.z = 1;
                }
                oib.h(ii3Var.H0, canvas3, imageReceiver, ai3Var);
                if (ai3Var.w) {
                    ii3Var.D();
                }
                ai3Var.z = i39;
            }
            if (!ii3Var.O0 && ((((chat = ii3Var.g2) != null && chat.linked_community_id != 0) || ((user = ii3Var.f2) != null && user.linked_community_id != 0)) && !ii3Var.E && ii3Var.N0 && !ii3Var.U())) {
                float centerX2 = ai3Var.F.centerX() + bm.M(20.33f);
                float centerY2 = ai3Var.F.centerY() + bm.M(19.0f);
                cm0Var = ii3Var.D0;
                if (cm0Var == null) {
                    cm0Var = new cm0();
                    ii3Var.D0 = cm0Var;
                }
                eu3.d(cm0Var, centerX2, centerY2, i7);
                canvas3.drawCircle(ii3Var.D0.getBounds().exactCenterX(), ii3Var.D0.getBounds().exactCenterY(), bm.M(8.0f), p0c.k0(p0c.u0(p0c.X5, k0cVar3)));
                ii3Var.D0.draw(canvas3);
            }
        }
        if (ii3Var.b2) {
            canvas3.restore();
        }
        if (imageReceiver.R0 && H(canvas)) {
            i9 = 1;
        }
        if (ii3Var.i0 > 0.0f || ii3Var.J0 != 0) {
            ii3Var2 = ii3Var;
        } else {
            boolean T2 = ii3Var.T();
            RectF rectF9 = ai3Var.F;
            int width = (int) (((rectF9.width() + rectF9.left) - ii3Var.O3) - bm.M(5.0f));
            RectF rectF10 = ai3Var.F;
            J(canvas3, T2, (int) ((ai3Var.F.height() + imageReceiver.M0) - bm.M(22.0f)), width, (int) (((rectF10.width() + rectF10.left) - ii3Var.P3) - bm.M(5.0f)), ii3Var.i0, true);
            ii3Var2 = this;
        }
        if (ii3Var2.C0 != 0.0f) {
            canvas3.restore();
        }
        if (ii3Var2.w1 != 0.0f) {
            canvas3.restore();
        }
        if (z2 && ((ii3Var2.J0 != 0 || (ii3Var2.P && (tL_forumTopic = ii3Var2.N) != null && tL_forumTopic.id == 1)) && ii3Var2.w1 == 0.0f && ii3Var2.e2 != null)) {
            canvas3.save();
            canvas3.translate(0.0f, (-ii3Var2.E3) - (ii3Var2.h * ii3Var2.i0));
            canvas3.clipRect(0.0f, (f10 - ii3Var2.e2.J) * ii3Var2.getMeasuredHeight(), ii3Var2.getMeasuredWidth(), ii3Var2.getMeasuredHeight());
            ii3Var2.e2.c(canvas3, r12);
            canvas3.restore();
        }
        if (ii3Var2.s2) {
            int M16 = (ii3Var2.t2 || (ii3Var2.J0 != 0 && ii3Var2.m1)) ? r12 : bm.M(ii3Var2.I);
            if (ii3Var2.i0 != f10) {
                int alpha4 = p0c.h0.getAlpha();
                float f47 = ii3Var2.i0;
                if (f47 != 0.0f) {
                    p0c.h0.setAlpha((int) ((f10 - f47) * alpha4));
                }
                i10 = 1;
                float measuredHeight = (ii3Var2.getMeasuredHeight() - 1) - (ii3Var2.h * ii3Var2.i0);
                if (wi6.a0) {
                    canvas.drawLine(0.0f, measuredHeight, ii3Var2.getMeasuredWidth() - M16, measuredHeight, p0c.h0);
                } else {
                    canvas.drawLine(M16, measuredHeight, ii3Var2.getMeasuredWidth(), measuredHeight, p0c.h0);
                }
                f11 = 0.0f;
                if (ii3Var2.i0 != 0.0f) {
                    p0c.h0.setAlpha(alpha4);
                }
                if (ii3Var2.t1 != f11) {
                    if (Build.VERSION.SDK_INT != 24) {
                        canvas.restore();
                    } else {
                        p0c.s0.setColor(p0c.u0(p0c.X5, k0cVar3));
                        canvas.drawRect(0.0f, 0.0f, ii3Var2.getMeasuredWidth(), ii3Var2.u1 * ii3Var2.t1, p0c.s0);
                        canvas.drawRect(0.0f, ii3Var2.getMeasuredHeight() - ((int) (ii3Var2.v1 * ii3Var2.t1)), ii3Var2.getMeasuredWidth(), ii3Var2.getMeasuredHeight(), p0c.s0);
                        canvas2 = canvas;
                        if (z19) {
                            float f48 = f10 - f20;
                            int measuredHeight2 = (int) (ii3Var2.getMeasuredHeight() * f48);
                            int t0 = p0c.t0(p0c.X5);
                            GradientDrawable gradientDrawable = ii3Var2.O4;
                            if (gradientDrawable == null) {
                                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, null);
                                ii3Var2.O4 = gradientDrawable;
                            }
                            if (ii3Var2.P4 != t0) {
                                ii3Var2.P4 = t0;
                                gradientDrawable.setColors(new int[]{t0, 16777215 & t0});
                            }
                            float a2 = t7f.a((f48 - 0.05f) * 10.0f, 0.0f, f10);
                            ii3Var2.O4.setBounds(r12, measuredHeight2, ii3Var2.getMeasuredWidth(), bm.M(6.0f) + measuredHeight2);
                            ii3Var2.O4.setAlpha((int) (a2 * 255.0f));
                            ii3Var2.O4.draw(canvas2);
                            canvas2.restore();
                        }
                        z7 = ii3Var2.y3;
                        if (!z7 || ii3Var2.x3 != 0.0f) {
                            float f3622222 = ii3Var2.x3;
                            if (z7) {
                                f12 = 0.0f;
                                if (f3622222 > 0.0f) {
                                    float f49 = f3622222 - 0.09411765f;
                                    ii3Var2.x3 = f49;
                                    if (f49 < 0.0f) {
                                        ii3Var2.x3 = 0.0f;
                                    }
                                    i9 = i10;
                                }
                                z8 = ii3Var2.m1;
                                float f50 = ii3Var2.D1;
                                if (!z8) {
                                    if (f50 > f12) {
                                        float f51 = f50 - 0.069565214f;
                                        ii3Var2.D1 = f51;
                                        if (f51 < f12) {
                                            ii3Var2.D1 = f12;
                                            f51 = 0.0f;
                                        }
                                        ad0 ad0Var = ii3Var2.a2;
                                        if (ad0Var.n == 2) {
                                            ad0Var.o = a73.h.getInterpolation(f51);
                                        }
                                        i9 = i10;
                                    }
                                    if (ii3Var2.b2) {
                                        float f52 = ii3Var2.c2 + 16.0f;
                                        ii3Var2.c2 = f52;
                                        if (f52 >= 170.0f) {
                                            ii3Var2.c2 = 170.0f;
                                            ii3Var2.b2 = r12;
                                        }
                                        i9 = i10;
                                    }
                                    z9 = ii3Var2.A1;
                                    float f53 = ii3Var2.C1;
                                    if (z9) {
                                        if (f53 == 1.0f) {
                                            ii3Var2.C1 = 0.0f;
                                            i9 = i10;
                                        }
                                        float f54 = ii3Var2.B1;
                                        if (f54 > 0.0f) {
                                            float f55 = f54 - 0.053333335f;
                                            ii3Var2.B1 = f55;
                                            if (f55 < 0.0f) {
                                                ii3Var2.B1 = 0.0f;
                                            }
                                        }
                                        i10 = i9;
                                    } else {
                                        if (f53 < 1.0f) {
                                            float f56 = f53 + 0.09411765f;
                                            ii3Var2.C1 = f56;
                                            if (f56 > 1.0f) {
                                                ii3Var2.C1 = 1.0f;
                                                i9 = i10;
                                            }
                                        }
                                        float f57 = ii3Var2.B1;
                                        if (f57 < 1.0f) {
                                            float f58 = f57 + 0.053333335f;
                                            ii3Var2.B1 = f58;
                                            if (f58 > 1.0f) {
                                                ii3Var2.B1 = 1.0f;
                                            }
                                        }
                                        i10 = i9;
                                    }
                                    wbVar2.setVisibility(!z4 ? r12 : i8);
                                    if (i10 == 0) {
                                        ii3Var2.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                if (f50 < 1.0f) {
                                    float f59 = f50 + 0.069565214f;
                                    ii3Var2.D1 = f59;
                                    if (f59 > 1.0f) {
                                        ii3Var2.D1 = 1.0f;
                                        f59 = 1.0f;
                                    }
                                    ad0 ad0Var2 = ii3Var2.a2;
                                    if (ad0Var2.n == 2) {
                                        ad0Var2.o = a73.h.getInterpolation(f59);
                                    }
                                    i9 = i10;
                                }
                                if (ii3Var2.b2) {
                                }
                                z9 = ii3Var2.A1;
                                float f532 = ii3Var2.C1;
                                if (z9) {
                                }
                                wbVar2.setVisibility(!z4 ? r12 : i8);
                                if (i10 == 0) {
                                }
                            } else if (f3622222 < 1.0f) {
                                float f60 = f3622222 + 0.09411765f;
                                ii3Var2.x3 = f60;
                                if (f60 > 1.0f) {
                                    ii3Var2.x3 = 1.0f;
                                }
                                i9 = i10;
                            }
                        }
                        f12 = 0.0f;
                        z8 = ii3Var2.m1;
                        float f502 = ii3Var2.D1;
                        if (!z8) {
                        }
                    }
                }
                canvas2 = canvas;
                if (z19) {
                }
                z7 = ii3Var2.y3;
                if (!z7) {
                }
                float f36222222 = ii3Var2.x3;
                if (z7) {
                }
            }
        }
        f11 = 0.0f;
        i10 = 1;
        if (ii3Var2.t1 != f11) {
        }
        canvas2 = canvas;
        if (z19) {
        }
        z7 = ii3Var2.y3;
        if (!z7) {
        }
        float f362222222 = ii3Var2.x3;
        if (z7) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        h99 h99Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (V() && (h99Var = this.e2) != null && hqa.n1 && h99Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!V() && this.D4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_chat_preview, wi6.M0(2131754936, null)));
            }
        }
        cb cbVar = this.q2;
        if (cbVar == null || !cbVar.a.q) {
            return;
        }
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.i0 != 0.0f || this.P || this.F || !this.u0.a(this, motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5;
        if (this.H0 == 0 && this.G0 == null) {
            return;
        }
        wb wbVar = this.m4;
        if (wbVar != null) {
            wbVar.layout(0, 0, bm.M(22.0f), bm.M(22.0f));
        }
        if (this.q2 != null) {
            byte b = this.I;
            boolean z2 = this.r2;
            int M2 = bm.M(b - ((z2 || hqa.m1) ? (byte) 29 : (byte) 27));
            if (this.k0) {
                i5 = bm.M(8.0f);
                M = (getMeasuredHeight() - this.q2.getMeasuredHeight()) >> 1;
            } else {
                if (wi6.a0) {
                    M2 = (i3 - i) - M2;
                }
                int i6 = M2;
                M = bm.M(this.U + ((z2 || hqa.m1) ? 6 : 0));
                i5 = i6;
            }
            cb cbVar = this.q2;
            cbVar.layout(i5, M, cbVar.getMeasuredWidth() + i5, this.q2.getMeasuredHeight() + M);
        }
        int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
        if (measuredWidth != this.K4 || this.A0) {
            this.A0 = false;
            this.K4 = measuredWidth;
            try {
                x();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        wb wbVar = this.m4;
        if (wbVar != null) {
            wbVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(22.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(22.0f), TLObject.FLAG_30));
        }
        cb cbVar = this.q2;
        if (cbVar != null) {
            cbVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
        }
        if (this.P) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.r2;
            setMeasuredDimension(size, bm.M(((z || hqa.m1) ? this.K : this.J) + ((!S() || ((z || hqa.m1) && !W())) ? (byte) 0 : W() ? this.M : this.L)) + (this.s2 ? 1 : 0));
            this.Q = false;
            if (this.P && !S()) {
                x();
                if (this.R) {
                    this.Q = true;
                    x();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), E());
        this.u1 = 0;
        this.v1 = getMeasuredHeight();
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        fc7 captionMessage;
        TLRPC.User Z1;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.L0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.J0 == 1) {
            sb.append(wi6.M0(2131754121, null));
            sb.append(". ");
        } else {
            if (this.h2 != null) {
                sb.append(wi6.M0(2131754772, null));
                sb.append(". ");
            }
            if (!this.P || this.N == null) {
                TLRPC.User user = this.f2;
                if (user != null) {
                    if (moc.B(user)) {
                        sb.append(wi6.M0(2131745856, null));
                    } else if (moc.u(this.f2)) {
                        sb.append(wi6.M0(2131754237, null));
                    } else {
                        if (this.f2.bot) {
                            sb.append(wi6.M0(2131753143, null));
                            sb.append(". ");
                        }
                        TLRPC.User user2 = this.f2;
                        if (user2.self) {
                            sb.append(wi6.M0(2131745491, null));
                        } else {
                            sb.append(yx2.m(0, user2.first_name, user2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    TLRPC.Chat chat = this.g2;
                    if (chat != null) {
                        if (chat.broadcast) {
                            sb.append(wi6.M0(2131754900, null));
                        } else {
                            sb.append(wi6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.g2.title);
                        sb.append(". ");
                    }
                }
            } else {
                sb.append(wi6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.N.title);
                sb.append(". ");
            }
        }
        if (this.j4) {
            sb.append(wi6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.Z0) {
            sb.append(wi6.M0(2131754824, null));
            sb.append(". ");
        }
        if (X()) {
            sb.append(wi6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.S0;
        if (i > 0) {
            sb.append(wi6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.U0;
        if (i2 > 0) {
            sb.append(wi6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.V0 > 0) {
            sb.append(wi6.M0(2131754836, null));
            sb.append(". ");
        }
        fc7 fc7Var = this.f1;
        if (fc7Var == null || this.J0 != 0) {
            accessibilityEvent.setContentDescription(sb);
            setContentDescription(sb);
            return;
        }
        int i3 = this.R0;
        if (i3 == 0) {
            i3 = fc7Var.k.date;
        }
        String s = wi6.s(i3, true);
        if (this.f1.X3()) {
            sb.append(wi6.a0("AccDescrSentDate", null, 2131754760, s));
        } else {
            sb.append(wi6.a0("AccDescrReceivedDate", null, 2131754784, s));
        }
        sb.append(". ");
        if (this.g2 != null && !this.f1.X3() && this.f1.z3() && this.f1.k.action == null && (Z1 = pk7.u1(this.F0).Z1(Long.valueOf(this.f1.k.from_id.user_id))) != null) {
            sb.append(yx2.m(0, Z1.first_name, Z1.last_name));
            sb.append(". ");
        }
        if (this.h2 == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f1.v);
            if (!this.f1.P3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                if (sb2.length() > 0) {
                    sb2.append(". ");
                }
                sb2.append(captionMessage.z);
            }
            StaticLayout staticLayout = this.e3;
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
        if (this.i0 != 0.0f || this.P || this.F || !this.u0.a(this, motionEvent)) {
            ei3 ei3Var = this.d0;
            if (ei3Var == null || ei3Var.l()) {
                if (this.E1) {
                    boolean contains = this.H1.contains(motionEvent.getX(), motionEvent.getY());
                    int action = motionEvent.getAction();
                    b61 b61Var = this.F1;
                    if (action == 0 || motionEvent.getAction() == 2) {
                        b61Var.c(contains);
                    } else {
                        if (b61Var.i && motionEvent.getAction() == 1) {
                            zh3 zh3Var = this.K1;
                            if (zh3Var != null) {
                                zh3Var.a(this.f2);
                            }
                            b61Var.c(false);
                            return true;
                        }
                        if (b61Var.i && motionEvent.getAction() == 3) {
                            b61Var.c(false);
                            return true;
                        }
                    }
                }
                if (this.f0) {
                    kc1 kc1Var = this.c0;
                    if (kc1Var != null) {
                        if (this.h3 != null) {
                            int i = this.j1;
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
        om3 om3Var;
        if (i != R.id.acc_action_chat_preview || (om3Var = this.D4) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        om3Var.d5(this);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (getParent() != null && getParent().isLayoutRequested()) {
            getParent().requestLayout();
        }
        super.requestLayout();
    }

    public void setArchivedPullAnimation(h99 h99Var) {
        this.e2 = h99Var;
    }

    public void setBottomClip(int i) {
        this.v1 = i;
    }

    public void setClipProgress(float f) {
        this.t1 = f;
        invalidate();
    }

    public void setCurrentDialogId(long j) {
        this.H0 = j;
    }

    public void setCustomMessage(String str) {
        if (TextUtils.equals(this.I0, str)) {
            return;
        }
        this.I0 = str;
        x();
        requestLayout();
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.I0 = str;
    }

    public void setDialog(di3 di3Var) {
        this.G0 = di3Var;
        this.l1 = 0;
        h0(0, true);
        B();
        A();
        z();
        D();
    }

    public void setDialogCellDelegate(ei3 ei3Var) {
        this.d0 = ei3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.q4 != z) {
            invalidate();
        }
        this.q4 = z;
    }

    public void setIsTransitionSupport(boolean z) {
        this.j0 = z;
    }

    public void setMoving(boolean z) {
        this.n = z;
    }

    public void setOpenBotButton(boolean z) {
        if (this.E1 == z) {
            return;
        }
        if (this.I1 == null) {
            this.I1 = new dxb(wi6.M0(2131752998, null), 14.0f, bm.o());
        }
        this.E1 = z;
        this.F1.c(false);
    }

    public void setPinForced(boolean z) {
        this.B3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            x();
        }
        invalidate();
    }

    public void setPreloader(vm3 vm3Var) {
        this.s4 = vm3Var;
    }

    public void setRightFragmentOpenedProgress(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            invalidate();
        }
    }

    public void setSliding(boolean z) {
        this.x1 = z;
    }

    public void setTitleOverride(String str) {
        this.L0 = str;
    }

    public void setTopClip(int i) {
        this.u1 = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f == this.w1) {
            return;
        }
        this.w1 = f;
        cd9 cd9Var = this.y1;
        if (cd9Var != null && f == 0.0f) {
            cd9Var.P(true, 0.0f);
            this.z1 = false;
            this.m1 = hqa.n1;
            this.B1 = 0.0f;
            this.x1 = false;
        }
        float f2 = this.w1;
        if (f2 != 0.0f) {
            this.x1 = true;
        } else {
            this.C1 = 0.0f;
            this.B1 = 0.0f;
            this.A1 = false;
        }
        if (this.x1 && !this.w) {
            boolean z = this.A1;
            boolean z2 = Math.abs(f2) >= ((float) getMeasuredWidth()) * 0.45f;
            this.A1 = z2;
            if (z != z2 && this.m1 == hqa.n1) {
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
        }
        invalidate();
    }

    public void setVisible(boolean z) {
        if (this.z0 != z) {
            this.z0 = z;
            if (z) {
                invalidate();
            }
        }
    }

    @Override // h0c
    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.H0 == 0 && this.G0 == null) {
                    return;
                }
                h0(0, true);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final CharSequence v(CharSequence charSequence) {
        if (this.R1 <= 0) {
            return charSequence;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.insert(0, (CharSequence) " ");
        valueOf.setSpan(new gi3(bm.M(((this.L4 + 2) * this.R1) + 3)), 0, 1, 33);
        return valueOf;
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
    
        if (r51.P != false) goto L595;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1713:0x0f8b, code lost:
    
        if (fc7.U2(r51.f1.k.rich_message.blocks.get(0)) != false) goto L785;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1819:0x0b39, code lost:
    
        if (bf2.n0(r51.g2) == false) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1821:0x0b41, code lost:
    
        if (ps4.k(r51.f1) != false) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1896:0x0653, code lost:
    
        if (r2.post_messages == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1902:0x065f, code lost:
    
        if (r2.kicked != false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1906:0x0669, code lost:
    
        if (r51.P == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1912:0x0639, code lost:
    
        if (r51.S0 != 0) goto L317;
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
    
        if (bf2.g(r51.F0, r51.g2) != false) goto L1768;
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
    
        zf4.f(r0);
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
    /* JADX WARN: Type inference failed for: r51v0, types: [android.view.View, ii3] */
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
    public void x() {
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
        TL_iv.RichMessage richMessage;
        CharSequence charSequence4;
        int i4;
        boolean z5;
        CharSequence charSequence5;
        CharSequence charSequence6;
        CharSequence charSequence7;
        TLRPC.Chat M0;
        TLRPC.Chat chat2;
        String str4;
        boolean z6;
        fc7 fc7Var;
        String str5;
        CharSequence charSequence8;
        CharSequence charSequence9;
        CharSequence N2;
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
        fc7 fc7Var2;
        TLRPC.Message message2;
        String str7;
        int i6;
        CharSequence l;
        CharSequence charSequence13;
        CharSequence z1;
        TLRPC.User user;
        fc7 fc7Var3;
        TLRPC.User user2;
        CharSequence charSequence14;
        CharSequence L;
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
        fc7 fc7Var4;
        boolean z7;
        String str14;
        String str15;
        pk7 u1;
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
        fc7 fc7Var5;
        TLRPC.Message message3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fc7 fc7Var6;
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
        xcd xcdVar;
        float f7;
        boolean z12;
        int max;
        boolean W;
        int M4;
        int i14;
        ImageReceiver[] imageReceiverArr2;
        fc7 fc7Var7;
        CharSequence charSequence22;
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
        CharSequence charSequence23;
        CharSequence charSequence24;
        CharSequence charSequence25;
        CharSequence z14;
        fc7 fc7Var8;
        xcd xcdVar2;
        float f8;
        int M5;
        int M6;
        xcd xcdVar3;
        int M7;
        StaticLayout staticLayout3;
        CharSequence z15;
        boolean z16;
        CharSequence charSequence26;
        String str26;
        SpannableStringBuilder O;
        if (this.j0) {
            return;
        }
        if (this.N0 && !this.I4.a() && this.J0 == 0 && this.K0 == 0 && this.h2 == null) {
            return;
        }
        if (!this.r2) {
            boolean z17 = hqa.a;
        }
        p0c.y0[0].setTextSize(bm.M(17.0f));
        p0c.z0[0].setTextSize(bm.M(17.0f));
        p0c.C0[0].setTextSize(bm.M(16.0f));
        p0c.E0[0].setTextSize(bm.M(16.0f));
        boolean z18 = true;
        p0c.y0[1].setTextSize(bm.M(16.0f));
        p0c.z0[1].setTextSize(bm.M(16.0f));
        p0c.C0[1].setTextSize(bm.M(15.0f));
        p0c.E0[1].setTextSize(bm.M(15.0f));
        TextPaint textPaint = p0c.C0[1];
        int u0 = p0c.u0(p0c.c9, this.J4);
        textPaint.linkColor = u0;
        textPaint.setColor(u0);
        this.E0 = true;
        this.L4 = (byte) 18;
        this.M0 = 0;
        String str27 = null;
        CharSequence E1 = (W() || !(this.N0 || this.P)) ? null : pk7.u1(this.F0).E1(this.H0, getTopicId(), true);
        this.a0 = p0c.C0[this.E0 ? 1 : 0];
        this.G2 = false;
        this.j4 = false;
        this.k4 = false;
        this.l4 = false;
        this.x0 = false;
        this.y0 = false;
        this.p4 = (byte) 0;
        this.z3 = false;
        this.R1 = 0;
        this.S1 = false;
        this.D2 = false;
        boolean z19 = (moc.D(this.f2) || this.u2) ? false : true;
        this.j2 = -1;
        if (!W()) {
            this.h3 = null;
        }
        setOpenBotButton(false);
        if ((this.r2 || hqa.m1) && this.J0 == 0 && !W() && !S()) {
            this.W = false;
            i = 2;
        } else {
            this.W = true;
            i = 1;
        }
        fc7 fc7Var9 = this.f1;
        if (fc7Var9 != null) {
            fc7Var9.s6(false);
        }
        fc7 fc7Var10 = this.f1;
        CharSequence charSequence27 = fc7Var10 != null ? fc7Var10.v : null;
        if (charSequence27 instanceof Spannable) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence27);
            f2 = 16.0f;
            f = 17.0f;
            for (dlc dlcVar : (dlc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), dlc.class)) {
                spannableStringBuilder.removeSpan(dlcVar);
            }
            for (clc clcVar : (clc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), clc.class)) {
                spannableStringBuilder.removeSpan(clcVar);
            }
            charSequence27 = spannableStringBuilder;
        } else {
            f = 17.0f;
            f2 = 16.0f;
        }
        this.i1 = charSequence27;
        if (this.F) {
            this.z3 = true;
            z = false;
            z19 = false;
        } else {
            z = true;
        }
        di3 di3Var = this.G0;
        boolean z20 = z;
        if (di3Var != null) {
            if (di3Var.g == 2) {
                this.G2 = true;
                if (this.r2 || hqa.m1) {
                    this.K2 = bm.M(12.5f);
                    if (wi6.a0) {
                        this.J2 = (getMeasuredWidth() - bm.M(this.I + 6)) - p0c.X0.getIntrinsicWidth();
                        this.x2 = bm.M(22.0f);
                    } else {
                        this.J2 = bm.M(this.I + 6);
                        this.x2 = p0c.X0.getIntrinsicWidth() + bm.M(this.I + 10);
                    }
                } else {
                    this.K2 = bm.M(16.5f);
                    if (wi6.a0) {
                        this.J2 = (getMeasuredWidth() - bm.M(this.I + 4)) - p0c.X0.getIntrinsicWidth();
                        this.x2 = bm.M(18.0f);
                    } else {
                        this.J2 = bm.M(this.I + 4);
                        this.x2 = p0c.X0.getIntrinsicWidth() + bm.M(this.I + 8);
                    }
                }
            } else {
                this.j4 = !this.n1 && di3Var.i;
                if (this.r2 || hqa.m1) {
                    if (wi6.a0) {
                        this.x2 = bm.M(22.0f);
                    } else {
                        this.x2 = bm.M(this.I + 6);
                    }
                } else if (wi6.a0) {
                    this.x2 = bm.M(18.0f);
                } else {
                    this.x2 = bm.M(this.I + 4);
                }
            }
            di3 di3Var2 = this.G0;
            if (di3Var2.g == 1) {
                L0 = wi6.L0(2131750417);
                di3 di3Var3 = this.G0;
                if (di3Var3.j) {
                    this.a0 = p0c.E0[this.E0 ? 1 : 0];
                    O = O(i, this.f1.v, null);
                    O.setSpan(new fs4(p0c.i9, this.J4), 0, O.length(), 33);
                } else {
                    String str28 = di3Var3.b;
                    if (str28.length() > 150) {
                        str28 = str28.substring(0, xw7.f2);
                    }
                    O = (this.r2 || hqa.m1) ? O(i, str28, L0) : O(i, str28.replace('\n', ' '), L0);
                }
                CharSequence l2 = sy3.l(O, p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                z16 = false;
                charSequence26 = l2;
            } else {
                String str29 = di3Var2.b;
                if (di3Var2.j) {
                    this.a0 = p0c.E0[this.E0 ? 1 : 0];
                }
                z16 = true;
                L0 = null;
                charSequence26 = str29;
            }
            c = '\n';
            str16 = wi6.e1(this.G0.h);
            byte b3 = this.G0.d;
            if (b3 != 0) {
                this.G3 = true;
                str26 = String.format("%d", Integer.valueOf(b3));
            } else {
                this.G3 = false;
                str26 = null;
            }
            di3 di3Var4 = this.G0;
            int i16 = di3Var4.k;
            if (i16 == 2) {
                this.Q2 = true;
                this.R2 = true;
                this.S2 = false;
            } else if (i16 == 1) {
                this.Q2 = false;
                this.R2 = true;
                this.S2 = false;
            } else {
                this.S2 = false;
                this.Q2 = false;
                this.R2 = false;
            }
            this.t3 = false;
            charSequence18 = di3Var4.a;
            charSequence21 = charSequence26;
            z18 = z16;
            str20 = str26;
            str19 = null;
            str3 = null;
            z5 = z20;
            charSequence17 = "";
            i7 = -1;
        } else {
            c = '\n';
            if (this.r2 || hqa.m1) {
                if (wi6.a0) {
                    this.x2 = bm.M(22.0f);
                } else {
                    this.x2 = bm.M(this.I + 6);
                }
            } else if (wi6.a0) {
                this.x2 = bm.M(18.0f);
            } else {
                this.x2 = bm.M(this.I + 4);
            }
            TLRPC.EncryptedChat encryptedChat = this.h2;
            int i17 = this.J0;
            if (encryptedChat != null) {
                if (i17 == 0) {
                    this.G2 = true;
                    if (this.r2 || hqa.m1) {
                        this.K2 = bm.M(12.5f);
                        if (wi6.a0) {
                            this.J2 = (getMeasuredWidth() - bm.M(this.I + 6)) - p0c.X0.getIntrinsicWidth();
                            this.x2 = bm.M(22.0f);
                        } else {
                            this.J2 = bm.M(this.I + 6);
                            this.x2 = p0c.X0.getIntrinsicWidth() + bm.M(this.I + 10);
                        }
                    } else {
                        this.K2 = bm.M(16.5f);
                        if (wi6.a0) {
                            this.J2 = (getMeasuredWidth() - bm.M(this.I + 4)) - p0c.X0.getIntrinsicWidth();
                            this.x2 = bm.M(18.0f);
                        } else {
                            this.J2 = bm.M(this.I + 4);
                            this.x2 = p0c.X0.getIntrinsicWidth() + bm.M(this.I + 8);
                        }
                    }
                }
            } else if (i17 == 0 && !this.P) {
                TLRPC.Chat chat3 = this.g2;
                if (chat3 != null) {
                    long c4 = qi3.c(chat3);
                    TLRPC.Chat chat4 = this.g2;
                    if (chat4.scam) {
                        this.p4 = (byte) 1;
                        p0c.d1.a();
                    } else if (chat4.fake) {
                        this.p4 = (byte) 2;
                        p0c.e1.a();
                    } else if (qi3.f(chat4.emoji_status) != 0) {
                        this.l4 = true;
                        this.D2 = true;
                        om omVar = this.n4;
                        omVar.a = wi6.a0;
                        omVar.j(qi3.f(this.g2.emoji_status), false);
                        this.n4.m(qi3.A(this.g2.emoji_status), false);
                    } else {
                        boolean z21 = this.n1;
                        this.j4 = !z21 && this.g2.verified;
                        this.k4 = (z21 || this.g2.bot_verification_icon == 0) ? false : true;
                    }
                    charSequence = charSequence27;
                    j = c4;
                    str = "%d";
                } else {
                    TLRPC.User user3 = this.f2;
                    if (user3 != null) {
                        j = qi3.c(user3);
                        TLRPC.User user4 = this.f2;
                        if (user4.scam) {
                            this.p4 = (byte) 1;
                            p0c.d1.a();
                        } else if (user4.fake) {
                            this.p4 = (byte) 2;
                            p0c.e1.a();
                        } else {
                            if (this.h2 == null) {
                                charSequence = charSequence27;
                                if (qi3.B(this.H0)) {
                                    str = "%d";
                                } else {
                                    str = "%d";
                                    if (pk7.u1(this.F0).t2(this.f2.id)) {
                                        this.p4 = (byte) 3;
                                        p0c.f1.a();
                                        if (this.p4 != 3) {
                                            pk7.u1(this.F0);
                                            if (pk7.G2(this.f2)) {
                                                long j3 = znc.h(this.F0).n;
                                                long j4 = this.f2.id;
                                                if (j3 != j4 && j4 != 0) {
                                                    z2 = true;
                                                    this.l4 = z2;
                                                    if (z2) {
                                                        Long i18 = moc.i(this.f2);
                                                        om omVar2 = this.n4;
                                                        omVar2.a = wi6.a0;
                                                        if (i18 != null) {
                                                            this.D2 = true;
                                                            omVar2.j(i18.longValue(), false);
                                                            this.n4.m(qi3.A(this.f2.emoji_status), false);
                                                        } else {
                                                            this.D2 = true;
                                                            omVar2.g(pv8.d().e, false);
                                                            this.n4.m(false, false);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z2 = false;
                                        this.l4 = z2;
                                        if (z2) {
                                        }
                                    }
                                }
                            } else {
                                str = "%d";
                                charSequence = charSequence27;
                            }
                            boolean z22 = this.n1;
                            this.j4 = !z22 && this.f2.verified;
                            this.k4 = (z22 || moc.D(this.f2) || this.f2.bot_verification_icon == 0) ? false : true;
                            if (this.p4 != 3) {
                            }
                            z2 = false;
                            this.l4 = z2;
                            if (z2) {
                            }
                        }
                        str = "%d";
                        charSequence = charSequence27;
                        if (this.p4 != 3) {
                        }
                        z2 = false;
                        this.l4 = z2;
                        if (z2) {
                        }
                    } else {
                        str = "%d";
                        charSequence = charSequence27;
                        j = 0;
                    }
                }
                if (j != 0 && this.k4) {
                    this.o4.j(j, false);
                }
                i2 = this.R0;
                if (i2 == 0 && (fc7Var6 = this.f1) != null) {
                    i2 = fc7Var6.k.date;
                }
                if (!this.P) {
                    boolean z23 = uz6.e0(this.F0).V(this.H0, (long) getTopicId()) != null;
                    this.k2 = z23;
                    TLRPC.DraftMessage U = !z23 ? uz6.e0(this.F0).U(this.H0, getTopicId()) : null;
                    this.l2 = U;
                    if (U != null && TextUtils.isEmpty(U.message)) {
                        this.l2 = null;
                    }
                } else if (this.N0 || this.s0) {
                    boolean z24 = uz6.e0(this.F0).V(this.H0, (long) getTopicId()) != null;
                    this.k2 = z24;
                    this.l2 = !z24 ? uz6.e0(this.F0).U(this.H0, 0L) : null;
                } else {
                    this.k2 = false;
                    this.l2 = null;
                }
                if (!this.k2) {
                    TLRPC.DraftMessage draftMessage2 = this.l2;
                    if (draftMessage2 != null) {
                        if (draftMessage2 != null && TextUtils.isEmpty(draftMessage2.message)) {
                            TLRPC.DraftMessage draftMessage3 = this.l2;
                            if (draftMessage3.rich_message == null) {
                                TLRPC.InputReplyTo inputReplyTo = draftMessage3.reply_to;
                                if (inputReplyTo != null) {
                                }
                                this.l2 = null;
                                this.k2 = false;
                                str2 = "d ";
                                if (!W()) {
                                    this.l2 = null;
                                    this.k2 = false;
                                    this.V = true;
                                    i0();
                                    L0 = bf2.p0(this.g2) ? null : bm.V(getMessageNameString());
                                    if (bf2.p0(this.g2)) {
                                        if (i == 1) {
                                            i = 2;
                                        }
                                        L0 = null;
                                        if (i == 3) {
                                            i = 4;
                                        }
                                    }
                                    charSequence6 = P();
                                    fc7 fc7Var11 = this.f1;
                                    String R = this.f1 != null ? R(i, L0, fc7Var11 != null ? pk7.u1(fc7Var11.K1).G1(this.f1.k.restriction_reason) : null, true) : "";
                                    String str30 = R;
                                    if (this.e0) {
                                        int length = R.length();
                                        str30 = R;
                                        str30 = R;
                                        if (length >= 0 && L0 != null) {
                                            ?? valueOf = SpannableStringBuilder.valueOf(R);
                                            valueOf.setSpan(new fs4(p0c.R8, this.J4), 0, Math.min(valueOf.length(), L0.length() + 1), 0);
                                            str30 = valueOf;
                                        }
                                    }
                                    this.a0 = p0c.C0[this.E0 ? 1 : 0];
                                    str3 = null;
                                    z5 = z20;
                                    charSequence5 = "";
                                    i4 = -1;
                                    str27 = str30;
                                } else if (TextUtils.isEmpty(this.I0)) {
                                    if (E1 != null) {
                                        this.i2 = E1;
                                        int intValue = pk7.u1(this.F0).F1(this.H0, getTopicId()).intValue();
                                        this.j2 = intValue;
                                        wdb s0 = p0c.s0(intValue);
                                        int M8 = s0 != null ? bm.M(3.0f) + s0.getIntrinsicWidth() : 0;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        CharSequence replace = TextUtils.replace(E1, new String[]{"..."}, new String[]{""});
                                        int indexOf = this.j2 == 5 ? replace.toString().indexOf("**oo**") : -1;
                                        if (indexOf >= 0) {
                                            spannableStringBuilder2.append(replace).setSpan(new gi3(p0c.s0(this.j2).getIntrinsicWidth()), indexOf, indexOf + 6, 0);
                                        } else {
                                            spannableStringBuilder2.append((CharSequence) " ").append(replace).setSpan(new gi3(M8), 0, 1, 0);
                                        }
                                        i3 = indexOf;
                                        z3 = false;
                                        charSequence2 = spannableStringBuilder2;
                                    } else {
                                        this.i2 = null;
                                        this.j2 = -1;
                                        i3 = -1;
                                        z3 = true;
                                        charSequence2 = "";
                                    }
                                    if (this.k2 || this.l2 != null) {
                                        str3 = null;
                                        L0 = wi6.L0(2131751298);
                                        TLRPC.DraftMessage draftMessage4 = this.l2;
                                        if (draftMessage4 == null || !TextUtils.isEmpty(draftMessage4.message) || this.l2.rich_message != null) {
                                            TLRPC.DraftMessage draftMessage5 = this.l2;
                                            if (draftMessage5 != null && (richMessage = draftMessage5.rich_message) != null) {
                                                charSequence3 = fc7.f0(richMessage, xw7.f2);
                                            } else if (this.k2) {
                                                charSequence3 = wi6.L0(2131753967);
                                            } else if (draftMessage5 != null) {
                                                String str31 = draftMessage5.message;
                                                int length2 = str31.length();
                                                charSequence3 = str31;
                                                if (length2 > 150) {
                                                    charSequence3 = str31.subSequence(0, xw7.f2);
                                                }
                                            } else {
                                                charSequence3 = "";
                                            }
                                            SpannableString spannableString = new SpannableString(charSequence3);
                                            TLRPC.DraftMessage draftMessage6 = this.l2;
                                            if (draftMessage6 != null) {
                                                uz6.j(draftMessage6, spannableString);
                                                TLRPC.DraftMessage draftMessage7 = this.l2;
                                                if (draftMessage7 != null && (arrayList = draftMessage7.entities) != null) {
                                                    TextPaint textPaint2 = this.a0;
                                                    uz6.a(arrayList, spannableString, textPaint2 == null ? null : textPaint2.getFontMetricsInt());
                                                }
                                            } else if (this.k2) {
                                                spannableString.setSpan(new fs4(p0c.j9, this.J4), 0, spannableString.length(), 33);
                                            }
                                            SpannableStringBuilder O2 = O(i, bm.N2(spannableString), L0);
                                            if ((this.r2 || hqa.m1) && !S()) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                                O2.setSpan(new fs4(p0c.d9, this.J4), 0, L0.length() + 1, 33);
                                            }
                                            charSequence4 = sy3.l(O2, p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt(), z4);
                                        } else if ((this.r2 || hqa.m1) && !S()) {
                                            i4 = i3;
                                            z5 = z20;
                                            str27 = null;
                                            z18 = false;
                                            charSequence5 = charSequence2;
                                            charSequence6 = "";
                                        } else {
                                            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(L0);
                                            valueOf2.setSpan(new fs4(p0c.d9, this.J4), 0, L0.length(), 33);
                                            charSequence4 = valueOf2;
                                        }
                                        i4 = i3;
                                        str27 = null;
                                        z18 = false;
                                        charSequence7 = charSequence4;
                                        charSequence5 = charSequence2;
                                        charSequence6 = charSequence7;
                                        z5 = z20;
                                    } else {
                                        if (this.h1) {
                                            this.a0 = p0c.E0[this.E0 ? 1 : 0];
                                            charSequence16 = wi6.L0(2131748966);
                                        } else {
                                            fc7 fc7Var12 = this.f1;
                                            if (fc7Var12 != null) {
                                                String G1 = pk7.u1(fc7Var12.K1).G1(this.f1.k.restriction_reason);
                                                long d1 = this.f1.d1();
                                                boolean D = qi3.D(d1);
                                                str3 = null;
                                                int i19 = this.F0;
                                                if (D) {
                                                    pk7.u1(i19).Z1(Long.valueOf(d1));
                                                    M0 = null;
                                                } else {
                                                    M0 = pk7.u1(i19).M0(Long.valueOf(-d1));
                                                }
                                                this.L3 = true;
                                                if (this.j1 == 0 && this.H0 > 0 && this.f1.Y3() && (tL_messageReactions = this.f1.k.reactions) != null && (arrayList2 = tL_messageReactions.recent_reactions) != null && !arrayList2.isEmpty() && this.V0 > 0) {
                                                    TLRPC.MessagePeerReaction messagePeerReaction = this.f1.k.reactions.recent_reactions.get(0);
                                                    if (messagePeerReaction.unread) {
                                                        long j5 = messagePeerReaction.peer_id.user_id;
                                                        if (j5 != 0) {
                                                            chat2 = M0;
                                                            if (j5 != znc.h(this.F0).n) {
                                                                vf9 d = vf9.d(messagePeerReaction.reaction);
                                                                this.a0 = p0c.E0[this.E0 ? 1 : 0];
                                                                String str32 = d.f;
                                                                z6 = true;
                                                                if (str32 != null) {
                                                                    str4 = wi6.Z(2131745995, str32);
                                                                } else {
                                                                    String Z = wi6.Z(2131745995, "**reaction**");
                                                                    int indexOf2 = Z.indexOf("**reaction**");
                                                                    ?? spannableStringBuilder3 = new SpannableStringBuilder(Z.replace("**reaction**", "d"));
                                                                    long j6 = d.g;
                                                                    TextPaint textPaint3 = this.a0;
                                                                    spannableStringBuilder3.setSpan(new bn(j6, textPaint3 == null ? null : textPaint3.getFontMetricsInt()), indexOf2, indexOf2 + 1, 0);
                                                                    str4 = spannableStringBuilder3;
                                                                    z6 = true;
                                                                }
                                                                if (z6) {
                                                                    charSequence9 = str4;
                                                                } else {
                                                                    int i20 = this.j1;
                                                                    if (i20 == 2) {
                                                                        TLRPC.Chat chat5 = this.g2;
                                                                        if (chat5 != null) {
                                                                            if (bf2.T(chat5)) {
                                                                                TLRPC.Chat chat6 = this.g2;
                                                                                if (!chat6.megagroup) {
                                                                                    int i21 = chat6.participants_count;
                                                                                    str11 = i21 != 0 ? wi6.I(i21, "Subscribers") : !bf2.t0(chat6) ? wi6.L0(2131752290).toLowerCase() : wi6.L0(2131752279).toLowerCase();
                                                                                }
                                                                            }
                                                                            TLRPC.Chat chat7 = this.g2;
                                                                            int i22 = chat7.participants_count;
                                                                            str11 = i22 != 0 ? wi6.I(i22, "Members") : chat7.has_geo ? wi6.L0(2131748311) : !bf2.t0(chat7) ? wi6.L0(2131748310).toLowerCase() : wi6.L0(2131748307).toLowerCase();
                                                                        } else {
                                                                            str11 = "";
                                                                        }
                                                                        this.L3 = false;
                                                                        str9 = str11;
                                                                    } else if (i20 == 3 && moc.D(this.f2)) {
                                                                        om3 om3Var = this.D4;
                                                                        str9 = wi6.L0((om3Var == null || !om3Var.P0) ? 2131745486 : 2131745485);
                                                                    } else {
                                                                        boolean z25 = this.r2;
                                                                        if (!z25 && !hqa.m1 && this.K0 != 0) {
                                                                            L = M();
                                                                        } else if (z25 || hqa.m1 || this.J0 == 0) {
                                                                            fc7 fc7Var13 = this.f1;
                                                                            if (!(fc7Var13.k instanceof TLRPC.TL_messageService) || (fc7.N4(fc7Var13) && !(this.f1.k.action instanceof TLRPC.TL_messageActionTopicCreate))) {
                                                                                this.V = true;
                                                                                i0();
                                                                                String V3 = (this.r0 || (user2 = this.f2) == null || !user2.self || this.f1.Y3()) ? null : bm.V(getMessageNameString());
                                                                                if ((!this.r0 || (user = this.f2) == null || user.self || (fc7Var3 = this.f1) == null || !fc7Var3.Y3()) && V3 == null && ((fc7Var = this.f1) == null || (message2 = fc7Var.k) == null || message2.guestchat_via_from == null)) {
                                                                                    TLRPC.Chat chat8 = this.g2;
                                                                                    if (chat8 != null) {
                                                                                        long j7 = chat8.id;
                                                                                        if (j7 > 0) {
                                                                                            str5 = "d ";
                                                                                            if (chat2 != null) {
                                                                                            }
                                                                                            if (bf2.T(chat8)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str5 = "d ";
                                                                                    TLRPC.User user5 = this.f2;
                                                                                    if (user5 == null || user5.id != 489000 || (fc7Var2 = this.f1) == null || fc7Var2.a1() == null) {
                                                                                        boolean isEmpty = TextUtils.isEmpty(G1);
                                                                                        CharSequence charSequence28 = G1;
                                                                                        if (isEmpty) {
                                                                                            boolean N4 = fc7.N4(this.f1);
                                                                                            fc7 fc7Var14 = this.f1;
                                                                                            if (N4) {
                                                                                                CharSequence charSequence29 = fc7Var14.w;
                                                                                                if (charSequence29 != null) {
                                                                                                    charSequence12 = charSequence29;
                                                                                                    if (fc7Var14.k.action instanceof TLRPC.TL_messageActionTopicCreate) {
                                                                                                        charSequence12 = charSequence29;
                                                                                                    }
                                                                                                    charSequence28 = charSequence12;
                                                                                                    if (fc7Var14.j2[0] instanceof ms4) {
                                                                                                        TLRPC.TL_forumTopic g = pk7.u1(this.F0).j4.g(-this.f1.D0(), fc7.e2(this.F0, this.f1.k, true));
                                                                                                        charSequence28 = charSequence12;
                                                                                                        if (g != null) {
                                                                                                            ((ms4) this.f1.j2[0]).b(g.icon_color);
                                                                                                            charSequence28 = charSequence12;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                charSequence12 = fc7Var14.v;
                                                                                                charSequence28 = charSequence12;
                                                                                                if (fc7Var14.j2[0] instanceof ms4) {
                                                                                                }
                                                                                            } else {
                                                                                                TLRPC.MessageMedia messageMedia = fc7Var14.k.media;
                                                                                                if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                                                                                    charSequence28 = wi6.L0(2131753932);
                                                                                                } else {
                                                                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                                                                        TLRPC.Document document = messageMedia.document;
                                                                                                        if (((document instanceof TLRPC.TL_documentEmpty) || document == null) && messageMedia.ttl_seconds != 0) {
                                                                                                            charSequence28 = messageMedia.voice ? wi6.L0(2131753914) : messageMedia.round ? wi6.L0(2131753925) : wi6.L0(2131753917);
                                                                                                        }
                                                                                                    }
                                                                                                    String str33 = "🎧 ";
                                                                                                    if (getCaptionMessage() == null || (this.f1.k.media instanceof TLRPC.TL_messageMediaPoll)) {
                                                                                                        fc7 fc7Var15 = this.f1;
                                                                                                        TLRPC.Message message4 = fc7Var15.k;
                                                                                                        TLRPC.MessageMedia messageMedia2 = message4.media;
                                                                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPaidMedia) {
                                                                                                            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia2).extended_media.size();
                                                                                                            if (this.S1) {
                                                                                                                i5 = 1;
                                                                                                                c3 = 0;
                                                                                                                G = size > 1 ? wi6.G(size, "Media", new Object[0]) : wi6.L0(2131753918);
                                                                                                            } else {
                                                                                                                c3 = 0;
                                                                                                                i5 = 1;
                                                                                                                G = size > 1 ? wi6.G(size, "Photos", new Object[0]) : wi6.L0(2131753933);
                                                                                                            }
                                                                                                            Object[] objArr = new Object[i5];
                                                                                                            objArr[c3] = G;
                                                                                                            SpannableStringBuilder U0 = fbb.U0(wi6.Z(2131753934, objArr));
                                                                                                            this.a0 = p0c.E0[this.E0 ? 1 : 0];
                                                                                                            charSequence28 = U0;
                                                                                                        } else if (this.R1 > 1) {
                                                                                                            boolean z26 = this.S1;
                                                                                                            ArrayList arrayList3 = this.g1;
                                                                                                            String G2 = z26 ? wi6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]) : wi6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
                                                                                                            this.a0 = p0c.E0[this.E0 ? 1 : 0];
                                                                                                            charSequence28 = G2;
                                                                                                        } else {
                                                                                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                                                                                                                TLRPC.MessageFwdHeader messageFwdHeader = message4.fwd_from;
                                                                                                                if (messageFwdHeader != null) {
                                                                                                                    TLRPC.Peer peer = messageFwdHeader.from_id;
                                                                                                                    if (peer instanceof TLRPC.TL_peerChannel) {
                                                                                                                        V = bf2.U(this.F0, peer.channel_id);
                                                                                                                        charSequence11 = wi6.L0(!V ? 2131753469 : 2131753463);
                                                                                                                    }
                                                                                                                }
                                                                                                                V = bf2.V(this.g2);
                                                                                                                charSequence11 = wi6.L0(!V ? 2131753469 : 2131753463);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                                                                                                charSequence11 = wi6.L0(2131753379);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                                                                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                                                                                                                if (tL_textWithEntities2 == null || tL_textWithEntities2.entities == null) {
                                                                                                                    charSequence11 = pi3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities2.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaPoll.poll.question;
                                                                                                                    uz6.h(tL_textWithEntities3.entities, tL_textWithEntities3.text, spannableString2);
                                                                                                                    uz6.a(tL_messageMediaPoll.poll.question.entities, spannableString2, p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt());
                                                                                                                    charSequence11 = pi3.a(R.drawable.dialog_media_poll_20, spannableString2, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                                                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                                                                                                                if (tL_textWithEntities4 == null || tL_textWithEntities4.entities == null) {
                                                                                                                    charSequence11 = pi3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities4.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_messageMediaToDo.todo.title;
                                                                                                                    uz6.h(tL_textWithEntities5.entities, tL_textWithEntities5.text, spannableString3);
                                                                                                                    uz6.a(tL_messageMediaToDo.todo.title.entities, spannableString3, p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt());
                                                                                                                    charSequence11 = pi3.a(R.drawable.dialog_media_checklist_20, spannableString3, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                                                                                charSequence11 = pi3.a(R.drawable.dialog_media_game_20, messageMedia2.game.title, false);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice) {
                                                                                                                charSequence11 = messageMedia2.title;
                                                                                                            } else if (fc7Var15.D == 14) {
                                                                                                                charSequence11 = ho4.q("🎧 ", fc7Var15.A1(true), " - ", this.f1.C1(true));
                                                                                                            } else if (!(messageMedia2 instanceof TLRPC.TL_messageMediaStory) || !messageMedia2.via_mention) {
                                                                                                                if (!fc7Var15.w2() || TextUtils.isEmpty(this.f1.k.message)) {
                                                                                                                    SpannableString spannableString4 = new SpannableString(charSequence);
                                                                                                                    fc7 fc7Var16 = this.f1;
                                                                                                                    if (fc7Var16 != null) {
                                                                                                                        fc7Var16.g6();
                                                                                                                    }
                                                                                                                    fc7 fc7Var17 = this.f1;
                                                                                                                    Pattern pattern = uz6.U1;
                                                                                                                    uz6.i(fc7Var17.k.entities, fc7Var17.v, spannableString4, xw7.m4);
                                                                                                                    fc7 fc7Var18 = this.f1;
                                                                                                                    if (fc7Var18 != null && (message = fc7Var18.k) != null) {
                                                                                                                        ArrayList<TLRPC.MessageEntity> arrayList4 = message.entities;
                                                                                                                        TextPaint textPaint4 = this.a0;
                                                                                                                        uz6.a(arrayList4, spannableString4, textPaint4 == null ? null : textPaint4.getFontMetricsInt());
                                                                                                                    }
                                                                                                                    charSequence10 = spannableString4;
                                                                                                                    if (this.f1.Z4()) {
                                                                                                                        charSequence10 = spannableString4;
                                                                                                                        if (TextUtils.isEmpty(this.f1.k.message)) {
                                                                                                                            charSequence10 = new SpannableStringBuilder(l0()).append((CharSequence) spannableString4);
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    CharSequence charSequence30 = this.f1.d2;
                                                                                                                    int measuredWidth = getMeasuredWidth() - bm.M(this.I + 23);
                                                                                                                    fc7 fc7Var19 = this.f1;
                                                                                                                    charSequence10 = charSequence30;
                                                                                                                    if (fc7Var19.c2) {
                                                                                                                        charSequence10 = bm.R(charSequence30, (String) fc7Var19.b2.get(0), measuredWidth, this.a0);
                                                                                                                    }
                                                                                                                }
                                                                                                                bm.z1(charSequence10, this.f1.b2, this.J4);
                                                                                                                charSequence11 = charSequence10;
                                                                                                            } else if (fc7Var15.X3()) {
                                                                                                                TLRPC.User Z1 = pk7.u1(this.F0).Z1(Long.valueOf(this.f1.D0()));
                                                                                                                if (Z1 != null) {
                                                                                                                    str6 = moc.j(Z1);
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
                                                                                                                charSequence11 = wi6.Z(2131743917, objArr2);
                                                                                                            } else {
                                                                                                                charSequence11 = wi6.L0(2131744094);
                                                                                                            }
                                                                                                            fc7 fc7Var20 = this.f1;
                                                                                                            if (fc7Var20.k.media == null || fc7Var20.P3()) {
                                                                                                                TL_iv.RichMessage richMessage2 = this.f1.k.rich_message;
                                                                                                                charSequence28 = charSequence11;
                                                                                                                if (richMessage2 != null) {
                                                                                                                    charSequence28 = charSequence11;
                                                                                                                    if (richMessage2.blocks.size() == 1) {
                                                                                                                        charSequence28 = charSequence11;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            this.a0 = p0c.E0[this.E0 ? 1 : 0];
                                                                                                            charSequence28 = charSequence11;
                                                                                                        }
                                                                                                    } else {
                                                                                                        fc7 captionMessage = getCaptionMessage();
                                                                                                        CharSequence charSequence31 = captionMessage.z;
                                                                                                        if (charSequence31 == null) {
                                                                                                            charSequence31 = captionMessage.k.message;
                                                                                                        }
                                                                                                        if (captionMessage.Z4()) {
                                                                                                            str33 = l0();
                                                                                                        } else if (!this.V) {
                                                                                                            str33 = "";
                                                                                                        } else if (captionMessage.R4()) {
                                                                                                            str33 = "📹 ";
                                                                                                        } else if (captionMessage.Z4()) {
                                                                                                            str33 = "🎤 ";
                                                                                                        } else if (!captionMessage.S3()) {
                                                                                                            str33 = captionMessage.a4() ? "🖼 " : "📎 ";
                                                                                                        }
                                                                                                        if (!captionMessage.w2() || TextUtils.isEmpty(captionMessage.k.message)) {
                                                                                                            SpannableString spannableString5 = new SpannableString(charSequence31);
                                                                                                            if (captionMessage.k != null) {
                                                                                                                captionMessage.g6();
                                                                                                                uz6.i(captionMessage.k.entities, charSequence31, spannableString5, xw7.m4);
                                                                                                                ArrayList<TLRPC.MessageEntity> arrayList5 = captionMessage.k.entities;
                                                                                                                TextPaint textPaint5 = this.a0;
                                                                                                                uz6.a(arrayList5, spannableString5, textPaint5 == null ? null : textPaint5.getFontMetricsInt());
                                                                                                            }
                                                                                                            charSequence28 = new SpannableStringBuilder(str33).append((CharSequence) spannableString5);
                                                                                                        } else {
                                                                                                            CharSequence charSequence32 = captionMessage.d2;
                                                                                                            int measuredWidth2 = getMeasuredWidth() - bm.M(this.I + 47);
                                                                                                            if (this.W) {
                                                                                                                measuredWidth2 = (int) (measuredWidth2 - this.a0.measureText(": "));
                                                                                                            }
                                                                                                            if (measuredWidth2 > 0 && captionMessage.c2) {
                                                                                                                charSequence32 = bm.R(charSequence32, (String) captionMessage.b2.get(0), measuredWidth2, this.a0);
                                                                                                            }
                                                                                                            charSequence28 = new SpannableStringBuilder(str33).append(charSequence32);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (this.f1.o4()) {
                                                                                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence28);
                                                                                            str2 = str5;
                                                                                            spannableStringBuilder4.insert(0, (CharSequence) str2);
                                                                                            spannableStringBuilder4.setSpan(new gp2(getContext().getDrawable(R.drawable.msg_mini_replystory).mutate()), 0, 1, 0);
                                                                                            charSequence8 = spannableStringBuilder4;
                                                                                        } else {
                                                                                            str2 = str5;
                                                                                            charSequence8 = charSequence28;
                                                                                        }
                                                                                        CharSequence charSequence33 = charSequence8;
                                                                                        if (this.R1 > 0) {
                                                                                            if (!this.f1.w2() || TextUtils.isEmpty(this.f1.k.message)) {
                                                                                                int length3 = charSequence8.length();
                                                                                                CharSequence charSequence34 = charSequence8;
                                                                                                if (length3 > 150) {
                                                                                                    charSequence34 = charSequence8.subSequence(0, xw7.f2);
                                                                                                }
                                                                                                N2 = bm.N2(charSequence34);
                                                                                            } else {
                                                                                                N2 = this.f1.d2;
                                                                                                int measuredWidth3 = getMeasuredWidth() - bm.M((((this.L4 + 2) * this.R1) + (this.I + 23)) + 3);
                                                                                                fc7 fc7Var21 = this.f1;
                                                                                                if (fc7Var21.c2) {
                                                                                                    N2 = bm.R(N2, (String) fc7Var21.b2.get(0), measuredWidth3, this.a0);
                                                                                                }
                                                                                            }
                                                                                            CharSequence spannableStringBuilder5 = !(N2 instanceof SpannableStringBuilder) ? new SpannableStringBuilder(N2) : N2;
                                                                                            SpannableStringBuilder spannableStringBuilder6 = (SpannableStringBuilder) spannableStringBuilder5;
                                                                                            spannableStringBuilder6.insert(0, (CharSequence) " ");
                                                                                            spannableStringBuilder6.setSpan(new gi3(bm.M(((this.L4 + 2) * this.R1) + 3)), 0, 1, 33);
                                                                                            sy3.l(spannableStringBuilder6, p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                            CharSequence charSequence35 = spannableStringBuilder5;
                                                                                            if (this.f1.w2()) {
                                                                                                CharSequence z110 = bm.z1(spannableStringBuilder6, this.f1.b2, this.J4);
                                                                                                charSequence35 = spannableStringBuilder5;
                                                                                                if (z110 != null) {
                                                                                                    charSequence35 = z110;
                                                                                                }
                                                                                            }
                                                                                            z3 = false;
                                                                                            charSequence33 = charSequence35;
                                                                                        }
                                                                                        charSequence9 = charSequence33;
                                                                                        if (this.f1.t3()) {
                                                                                            charSequence9 = charSequence33;
                                                                                            if (this.f1.z5()) {
                                                                                                this.x0 = true;
                                                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(charSequence33);
                                                                                                spannableStringBuilder7.insert(0, (CharSequence) str2);
                                                                                                gp2 gp2Var = new gp2(getContext().getDrawable(R.drawable.mini_forwarded).mutate());
                                                                                                gp2Var.x = 0.9f;
                                                                                                spannableStringBuilder7.setSpan(gp2Var, 0, 1, 0);
                                                                                                charSequence9 = spannableStringBuilder7;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str2 = str5;
                                                                                }
                                                                                if (V3 == null) {
                                                                                    V3 = getMessageNameString();
                                                                                }
                                                                                String V4 = bm.V(V3);
                                                                                TLRPC.Chat chat9 = this.g2;
                                                                                if (chat9 != null && chat9.forum && !this.P && !this.O) {
                                                                                    CharSequence j8 = pk7.u1(this.F0).j4.j(this.g2, this.f1, this.a0);
                                                                                    if (!TextUtils.isEmpty(j8)) {
                                                                                        SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("-");
                                                                                        gp2 gp2Var2 = new gp2(a.b.getDrawable(R.drawable.msg_mini_forumarrow).mutate());
                                                                                        gp2Var2.a((this.r2 || hqa.m1) ? -1 : p0c.e9);
                                                                                        spannableStringBuilder8.setSpan(gp2Var2, 0, 1, 0);
                                                                                        ?? spannableStringBuilder9 = new SpannableStringBuilder();
                                                                                        spannableStringBuilder9.append(V4).append((CharSequence) spannableStringBuilder8).append(j8);
                                                                                        str7 = spannableStringBuilder9;
                                                                                        SpannableStringBuilder R2 = R(i, str7, G1, false);
                                                                                        if (!this.O || ((this.r2 || hqa.m1) && (this.J0 == 0 || R2.length() <= 0))) {
                                                                                            i6 = 0;
                                                                                        } else {
                                                                                            try {
                                                                                                fs4 fs4Var = new fs4(p0c.e9, this.J4);
                                                                                                i6 = str7.length() + 1;
                                                                                                try {
                                                                                                    R2.setSpan(fs4Var, 0, i6, 33);
                                                                                                } catch (Exception e) {
                                                                                                    e = e;
                                                                                                    zf4.f(e);
                                                                                                    l = sy3.l(R2, p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                    if (this.f1.w2()) {
                                                                                                    }
                                                                                                    if (this.R1 > 0) {
                                                                                                    }
                                                                                                    charSequence13 = l;
                                                                                                    str8 = str7;
                                                                                                    z3 = false;
                                                                                                    charSequence15 = charSequence13;
                                                                                                    str10 = str8;
                                                                                                    if (this.K0 == 0) {
                                                                                                    }
                                                                                                    z18 = z3;
                                                                                                    i4 = i3;
                                                                                                    L0 = str12;
                                                                                                    str27 = null;
                                                                                                    charSequence7 = charSequence15;
                                                                                                    charSequence5 = charSequence2;
                                                                                                    charSequence6 = charSequence7;
                                                                                                    z5 = z20;
                                                                                                    if (!this.x0) {
                                                                                                    }
                                                                                                    if (TextUtils.isEmpty(this.I0)) {
                                                                                                    }
                                                                                                    str13 = "";
                                                                                                    fc7Var4 = this.f1;
                                                                                                    if (fc7Var4 != null) {
                                                                                                    }
                                                                                                    this.Q2 = false;
                                                                                                    this.R2 = false;
                                                                                                    this.S2 = fc7Var4 == null && fc7Var4.x4() && this.H0 == znc.h(this.F0).e();
                                                                                                    z7 = false;
                                                                                                    this.G3 = false;
                                                                                                    this.b4 = false;
                                                                                                    this.c4 = false;
                                                                                                    this.d4 = false;
                                                                                                    this.t3 = false;
                                                                                                    str14 = str3;
                                                                                                    str15 = str14;
                                                                                                    this.P2 = z7;
                                                                                                    u1 = pk7.u1(this.F0);
                                                                                                    if (this.j1 == 0) {
                                                                                                    }
                                                                                                    str16 = str13;
                                                                                                    str17 = this.L0;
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
                                                                                                    if (K()) {
                                                                                                    }
                                                                                                    if (wi6.a0) {
                                                                                                    }
                                                                                                    if (this.G2) {
                                                                                                    }
                                                                                                    if (this.S2) {
                                                                                                    }
                                                                                                    if (this.Z0) {
                                                                                                    }
                                                                                                    if (!this.l4) {
                                                                                                    }
                                                                                                    if (z11) {
                                                                                                    }
                                                                                                    if (this.k4) {
                                                                                                    }
                                                                                                    M7 = this.y2 - bm.M(12.0f);
                                                                                                    if (M7 < 0) {
                                                                                                    }
                                                                                                    if (charSequence18 instanceof String) {
                                                                                                    }
                                                                                                    if (this.D2) {
                                                                                                    }
                                                                                                    float f9 = M7;
                                                                                                    this.R = p0c.y0[this.E0 ? 1 : 0].measureText(charSequence18.toString()) > f9;
                                                                                                    if (!this.Q) {
                                                                                                    }
                                                                                                    CharSequence l3 = sy3.l(charSequence18, p0c.y0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                    fc7 fc7Var22 = this.f1;
                                                                                                    if (fc7Var22 == null) {
                                                                                                    }
                                                                                                    if (this.Q) {
                                                                                                    }
                                                                                                    this.B2 = (this.D2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -bm.M(f3);
                                                                                                    this.C2 = this.z2.isRtlCharAt(0);
                                                                                                    this.p3 = bn.update(0, (View) this, this.p3, this.z2);
                                                                                                    if (this.r2) {
                                                                                                    }
                                                                                                    f4 = 39.0f;
                                                                                                    f5 = 8.0f;
                                                                                                    f6 = 13.0f;
                                                                                                    M = bm.M(11.0f);
                                                                                                    this.q3 = bm.M(32.0f);
                                                                                                    this.M2 = bm.M(13.0f);
                                                                                                    this.u3 = bm.M(42.33f);
                                                                                                    this.C3 = bm.M(43.0f);
                                                                                                    this.M3 = bm.M(42.33f);
                                                                                                    this.W2 = bm.M(13.0f);
                                                                                                    int measuredWidth4 = getMeasuredWidth() - bm.M(this.I + 21);
                                                                                                    if (wi6.a0) {
                                                                                                    }
                                                                                                    this.u0.F.set(M2, M, bm.M(56.0f) + M2, bm.M(56.0f) + M);
                                                                                                    i11 = 0;
                                                                                                    while (true) {
                                                                                                        imageReceiverArr = this.V1;
                                                                                                        if (i11 < imageReceiverArr.length) {
                                                                                                        }
                                                                                                        imageReceiverArr[i11].g0(((this.L4 + 2) * i11) + M3, ((bm.M(31.0f) + M) + (this.Q ? bm.M(20.0f) : 0)) - ((this.r2 || hqa.m1 || (xcdVar = this.t0) == null || xcdVar.i()) ? 0 : bm.M(9.0f)), bm.M(18.0f), bm.M(18.0f));
                                                                                                        i11++;
                                                                                                    }
                                                                                                    i12 = measuredWidth4;
                                                                                                    i13 = M;
                                                                                                    if (wi6.a0) {
                                                                                                    }
                                                                                                    if (this.Q) {
                                                                                                    }
                                                                                                    if (!this.r2) {
                                                                                                    }
                                                                                                    this.M2 -= bm.M(6.0f);
                                                                                                    this.W2 -= bm.M(6.0f);
                                                                                                    if (getIsPinned()) {
                                                                                                    }
                                                                                                    if (this.t3) {
                                                                                                    }
                                                                                                    if (this.t3) {
                                                                                                    }
                                                                                                    this.H3 = z12;
                                                                                                    if (z12) {
                                                                                                    }
                                                                                                    if (z18) {
                                                                                                    }
                                                                                                    max = Math.max(bm.M(12.0f), i12);
                                                                                                    this.g3 = bm.M((!this.r2 || hqa.m1) ? 58.0f : 62.0f);
                                                                                                    if (!this.r2) {
                                                                                                    }
                                                                                                    this.g3 -= bm.M(!W() ? 10.0f : 12.0f);
                                                                                                    W = W();
                                                                                                    boolean z27 = this.r2;
                                                                                                    if (!W) {
                                                                                                    }
                                                                                                    if (this.Q) {
                                                                                                    }
                                                                                                    this.n3 = bn.update(0, (View) this, this.n3, this.s3);
                                                                                                    if (TextUtils.isEmpty(str19)) {
                                                                                                    }
                                                                                                    this.o3 = bn.update(0, (View) this, this.o3, this.h3);
                                                                                                    if (!TextUtils.isEmpty(charSequence17)) {
                                                                                                    }
                                                                                                    if (charSequence19 instanceof Spannable) {
                                                                                                    }
                                                                                                    if (this.r2) {
                                                                                                    }
                                                                                                    this.a0 = p0c.C0[this.E0 ? 1 : 0];
                                                                                                    charSequence23 = charSequence20;
                                                                                                    charSequence24 = null;
                                                                                                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                                                                                    if (this.r2) {
                                                                                                    }
                                                                                                    if (this.R1 > 0) {
                                                                                                    }
                                                                                                    int i23 = max;
                                                                                                    TextPaint textPaint6 = this.a0;
                                                                                                    float M9 = bm.M(1.0f);
                                                                                                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                                                                                    this.e3 = gcb.b(charSequence23, textPaint6, i23, M9, i23, charSequence24 == null ? 1 : 2);
                                                                                                    max = i23;
                                                                                                    this.i3.addAll(this.j3);
                                                                                                    this.j3.clear();
                                                                                                    b2 = 3;
                                                                                                    d1b.b(this, this.e3, -2, -2, this.i3, this.j3);
                                                                                                    this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                                                                                                    z13 = wi6.a0;
                                                                                                    StaticLayout staticLayout4 = this.z2;
                                                                                                    if (z13) {
                                                                                                    }
                                                                                                    staticLayout2 = this.f3;
                                                                                                    if (staticLayout2 != null) {
                                                                                                    }
                                                                                                    k0();
                                                                                                }
                                                                                            } catch (Exception e2) {
                                                                                                e = e2;
                                                                                                i6 = 0;
                                                                                            }
                                                                                        }
                                                                                        l = sy3.l(R2, p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                        if (this.f1.w2() && (z1 = bm.z1(l, this.f1.b2, this.J4)) != null) {
                                                                                            l = z1;
                                                                                        }
                                                                                        if (this.R1 > 0) {
                                                                                            if (!(l instanceof SpannableStringBuilder)) {
                                                                                                l = new SpannableStringBuilder(l);
                                                                                            }
                                                                                            SpannableStringBuilder spannableStringBuilder10 = (SpannableStringBuilder) l;
                                                                                            if (i6 >= spannableStringBuilder10.length()) {
                                                                                                spannableStringBuilder10.append((CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new gi3(bm.M(((this.L4 + 2) * this.R1) + 3)), spannableStringBuilder10.length() - 1, spannableStringBuilder10.length(), 33);
                                                                                            } else {
                                                                                                spannableStringBuilder10.insert(i6, (CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new gi3(bm.M(((this.L4 + 2) * this.R1) + 3)), i6, i6 + 1, 33);
                                                                                            }
                                                                                        }
                                                                                        charSequence13 = l;
                                                                                        str8 = str7;
                                                                                        z3 = false;
                                                                                        charSequence15 = charSequence13;
                                                                                        str10 = str8;
                                                                                        if (this.K0 == 0) {
                                                                                            str12 = M();
                                                                                        } else if (this.J0 != 0) {
                                                                                            str12 = L();
                                                                                        } else {
                                                                                            z18 = z3;
                                                                                            i4 = i3;
                                                                                            L0 = str10;
                                                                                            str27 = null;
                                                                                            charSequence7 = charSequence15;
                                                                                            charSequence5 = charSequence2;
                                                                                            charSequence6 = charSequence7;
                                                                                            z5 = z20;
                                                                                        }
                                                                                        z18 = z3;
                                                                                        i4 = i3;
                                                                                        L0 = str12;
                                                                                        str27 = null;
                                                                                        charSequence7 = charSequence15;
                                                                                        charSequence5 = charSequence2;
                                                                                        charSequence6 = charSequence7;
                                                                                        z5 = z20;
                                                                                    }
                                                                                }
                                                                                str7 = V4;
                                                                                SpannableStringBuilder R22 = R(i, str7, G1, false);
                                                                                if (this.O) {
                                                                                }
                                                                                i6 = 0;
                                                                                l = sy3.l(R22, p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                if (this.f1.w2()) {
                                                                                    l = z1;
                                                                                }
                                                                                if (this.R1 > 0) {
                                                                                }
                                                                                charSequence13 = l;
                                                                                str8 = str7;
                                                                                z3 = false;
                                                                                charSequence15 = charSequence13;
                                                                                str10 = str8;
                                                                                if (this.K0 == 0) {
                                                                                }
                                                                                z18 = z3;
                                                                                i4 = i3;
                                                                                L0 = str12;
                                                                                str27 = null;
                                                                                charSequence7 = charSequence15;
                                                                                charSequence5 = charSequence2;
                                                                                charSequence6 = charSequence7;
                                                                                z5 = z20;
                                                                            } else {
                                                                                fc7 fc7Var23 = this.f1;
                                                                                TLRPC.MessageAction messageAction = fc7Var23.k.action;
                                                                                if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                                                                                    boolean Y3 = fc7Var23.Y3();
                                                                                    boolean z28 = ((TLRPC.TL_messageActionPhoneCall) messageAction).video;
                                                                                    charSequence14 = Y3 ? pi3.a(z28 ? R.drawable.dialog_media_outgoing_video_call_20 : R.drawable.dialog_media_outgoing_call_20, charSequence, false) : pi3.a(z28 ? R.drawable.dialog_media_incoming_video_call_20 : R.drawable.dialog_media_incoming_call_20, charSequence, false);
                                                                                } else if (bf2.V(this.g2) && (this.f1.k.action instanceof TLRPC.TL_messageActionChannelMigrateFrom)) {
                                                                                    charSequence14 = "";
                                                                                    z19 = false;
                                                                                } else {
                                                                                    CharSequence charSequence36 = this.f1.w;
                                                                                    charSequence14 = charSequence36;
                                                                                    if (charSequence36 == null) {
                                                                                        charSequence14 = charSequence;
                                                                                    }
                                                                                }
                                                                                this.a0 = p0c.E0[this.E0 ? 1 : 0];
                                                                                charSequence9 = charSequence14;
                                                                                if (this.f1.D == 21) {
                                                                                    i0();
                                                                                    charSequence9 = v(charSequence14);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            L = L();
                                                                        }
                                                                        charSequence13 = L;
                                                                        str8 = null;
                                                                        z3 = false;
                                                                        charSequence15 = charSequence13;
                                                                        str10 = str8;
                                                                        if (this.K0 == 0) {
                                                                        }
                                                                        z18 = z3;
                                                                        i4 = i3;
                                                                        L0 = str12;
                                                                        str27 = null;
                                                                        charSequence7 = charSequence15;
                                                                        charSequence5 = charSequence2;
                                                                        charSequence6 = charSequence7;
                                                                        z5 = z20;
                                                                    }
                                                                    str10 = null;
                                                                    z19 = false;
                                                                    z20 = false;
                                                                    charSequence15 = str9;
                                                                    if (this.K0 == 0) {
                                                                    }
                                                                    z18 = z3;
                                                                    i4 = i3;
                                                                    L0 = str12;
                                                                    str27 = null;
                                                                    charSequence7 = charSequence15;
                                                                    charSequence5 = charSequence2;
                                                                    charSequence6 = charSequence7;
                                                                    z5 = z20;
                                                                }
                                                                str10 = null;
                                                                charSequence15 = charSequence9;
                                                                if (this.K0 == 0) {
                                                                }
                                                                z18 = z3;
                                                                i4 = i3;
                                                                L0 = str12;
                                                                str27 = null;
                                                                charSequence7 = charSequence15;
                                                                charSequence5 = charSequence2;
                                                                charSequence6 = charSequence7;
                                                                z5 = z20;
                                                            }
                                                            str4 = "";
                                                            z6 = false;
                                                            if (z6) {
                                                            }
                                                            str10 = null;
                                                            charSequence15 = charSequence9;
                                                            if (this.K0 == 0) {
                                                            }
                                                            z18 = z3;
                                                            i4 = i3;
                                                            L0 = str12;
                                                            str27 = null;
                                                            charSequence7 = charSequence15;
                                                            charSequence5 = charSequence2;
                                                            charSequence6 = charSequence7;
                                                            z5 = z20;
                                                        }
                                                    }
                                                }
                                                chat2 = M0;
                                                str4 = "";
                                                z6 = false;
                                                if (z6) {
                                                }
                                                str10 = null;
                                                charSequence15 = charSequence9;
                                                if (this.K0 == 0) {
                                                }
                                                z18 = z3;
                                                i4 = i3;
                                                L0 = str12;
                                                str27 = null;
                                                charSequence7 = charSequence15;
                                                charSequence5 = charSequence2;
                                                charSequence6 = charSequence7;
                                                z5 = z20;
                                            } else if (this.K0 != 0) {
                                                charSequence16 = M();
                                            } else if (this.J0 != 0) {
                                                charSequence16 = L();
                                            } else {
                                                TLRPC.EncryptedChat encryptedChat2 = this.h2;
                                                if (encryptedChat2 != null) {
                                                    this.a0 = p0c.E0[this.E0 ? 1 : 0];
                                                    if (encryptedChat2 instanceof TLRPC.TL_encryptedChatRequested) {
                                                        charSequence16 = wi6.L0(2131751085);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatWaiting) {
                                                        charSequence16 = wi6.Z(2131753743, moc.j(this.f2));
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatDiscarded) {
                                                        charSequence16 = wi6.L0(2131751084);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                                        charSequence16 = encryptedChat2.admin_id == znc.h(this.F0).e() ? wi6.Z(2131751096, moc.j(this.f2)) : wi6.L0(2131751097);
                                                    }
                                                } else if (this.j1 == 3 && moc.D(this.f2)) {
                                                    om3 om3Var2 = this.D4;
                                                    z18 = z3;
                                                    i4 = i3;
                                                    z19 = false;
                                                    L0 = null;
                                                    str3 = null;
                                                    charSequence5 = charSequence2;
                                                    charSequence6 = wi6.L0((om3Var2 == null || !om3Var2.P0) ? 2131745486 : 2131745485);
                                                    z5 = false;
                                                }
                                                z18 = z3;
                                                i4 = i3;
                                                L0 = null;
                                                str3 = null;
                                                z5 = z20;
                                                charSequence5 = charSequence2;
                                                charSequence6 = "";
                                            }
                                        }
                                        z18 = z3;
                                        i4 = i3;
                                        L0 = null;
                                        str3 = null;
                                        charSequence7 = charSequence16;
                                        charSequence5 = charSequence2;
                                        charSequence6 = charSequence7;
                                        z5 = z20;
                                    }
                                } else {
                                    this.l2 = null;
                                    this.k2 = false;
                                    charSequence6 = this.I0;
                                    this.a0 = p0c.C0[this.E0 ? 1 : 0];
                                    L0 = null;
                                    str3 = null;
                                    z5 = z20;
                                    charSequence5 = "";
                                    i4 = -1;
                                }
                                if (!this.x0 && !V() && !W() && !U() && this.l2 == null && (fc7Var5 = this.f1) != null && (message3 = fc7Var5.k) != null && (message3.action instanceof TLRPC.TL_messageActionStarGift)) {
                                    this.y0 = true;
                                    SpannableStringBuilder spannableStringBuilder11 = new SpannableStringBuilder(charSequence6);
                                    spannableStringBuilder11.insert(0, (CharSequence) str2);
                                    gp2 gp2Var3 = new gp2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    gp2Var3.I = 1.25f;
                                    gp2Var3.J = 1.25f;
                                    gp2Var3.H = 0.9f;
                                    gp2Var3.x = 0.9f;
                                    spannableStringBuilder11.setSpan(gp2Var3, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.f1.k.action).message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        this.a0 = p0c.C0[this.E0 ? 1 : 0];
                                    }
                                    charSequence6 = spannableStringBuilder11;
                                }
                                if (TextUtils.isEmpty(this.I0)) {
                                    if (this.l2 != null) {
                                        str13 = wi6.e1(r6.date);
                                    } else {
                                        int i24 = this.R0;
                                        if (i24 != 0) {
                                            str13 = wi6.e1(i24);
                                        } else {
                                            if (this.f1 != null) {
                                                str13 = wi6.e1(r6.k.date);
                                            }
                                        }
                                    }
                                    fc7Var4 = this.f1;
                                    if (fc7Var4 != null || this.r0) {
                                        this.Q2 = false;
                                        this.R2 = false;
                                        this.S2 = fc7Var4 == null && fc7Var4.x4() && this.H0 == znc.h(this.F0).e();
                                        z7 = false;
                                        this.G3 = false;
                                        this.b4 = false;
                                        this.c4 = false;
                                        this.d4 = false;
                                        this.t3 = false;
                                        str14 = str3;
                                        str15 = str14;
                                    } else {
                                        if (this.J0 != 0) {
                                            int i25 = this.S0;
                                            int i26 = this.U0;
                                            int i27 = i25 + i26;
                                            if (i27 <= 0) {
                                                z10 = false;
                                                this.G3 = false;
                                                this.b4 = false;
                                                str25 = str3;
                                                str24 = str25;
                                            } else if (i25 > i26) {
                                                this.G3 = true;
                                                z10 = false;
                                                this.b4 = false;
                                                str24 = String.format(str, Integer.valueOf(i27));
                                                str25 = str3;
                                            } else {
                                                z10 = false;
                                                this.G3 = false;
                                                this.b4 = true;
                                                str25 = String.format(str, Integer.valueOf(i27));
                                                str24 = str3;
                                            }
                                            this.c4 = z10;
                                            this.d4 = z10;
                                        } else {
                                            String str34 = str;
                                            if (this.h1) {
                                                this.G3 = false;
                                                z19 = false;
                                                str22 = str3;
                                                z8 = true;
                                            } else {
                                                int i28 = this.S0;
                                                z8 = true;
                                                if (i28 != 0) {
                                                    this.G3 = true;
                                                    str22 = String.format(str34, Integer.valueOf(i28));
                                                } else if (this.T0) {
                                                    this.G3 = true;
                                                    str22 = "";
                                                } else {
                                                    this.G3 = false;
                                                    str22 = str3;
                                                }
                                            }
                                            if (this.U0 != 0) {
                                                this.b4 = z8;
                                                str23 = "@";
                                            } else {
                                                this.b4 = false;
                                                str23 = str3;
                                            }
                                            this.c4 = this.V0 > 0;
                                            this.d4 = this.W0 > 0;
                                            str24 = str22;
                                            str25 = str23;
                                        }
                                        if (this.f1.X3() && this.l2 == null && z19) {
                                            fc7 fc7Var24 = this.f1;
                                            if (!(fc7Var24.k.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                                                if (fc7Var24.x4()) {
                                                    z9 = false;
                                                    this.Q2 = false;
                                                    this.R2 = false;
                                                    this.S2 = true;
                                                    this.t3 = false;
                                                } else {
                                                    z9 = false;
                                                    if (this.f1.w4()) {
                                                        this.Q2 = false;
                                                        this.R2 = false;
                                                        this.S2 = false;
                                                        this.t3 = true;
                                                        this.G3 = false;
                                                        this.b4 = false;
                                                    } else if (this.f1.z4()) {
                                                        TLRPC.TL_forumTopic tL_forumTopic = this.N;
                                                        if (tL_forumTopic != null) {
                                                            this.Q2 = tL_forumTopic.read_outbox_max_id >= this.f1.i1();
                                                        } else if (this.N0) {
                                                            int i29 = this.H4;
                                                            this.Q2 = (i29 > 0 && i29 >= this.f1.i1()) || !this.f1.P4() || (bf2.T(this.g2) && !this.g2.megagroup);
                                                        } else {
                                                            this.Q2 = !this.f1.P4() || (bf2.T(this.g2) && !this.g2.megagroup);
                                                        }
                                                        this.R2 = true;
                                                        z9 = false;
                                                        this.S2 = false;
                                                        this.t3 = false;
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
                                        this.Q2 = false;
                                        this.R2 = false;
                                        this.S2 = false;
                                        this.t3 = false;
                                        str15 = str25;
                                        str14 = str24;
                                        z7 = z9;
                                    }
                                    this.P2 = z7;
                                    u1 = pk7.u1(this.F0);
                                    if (this.j1 == 0 && u1.H2(this.H0, true)) {
                                        this.z3 = true;
                                        this.P2 = true;
                                        i8 = u1.v2;
                                        if (i8 != 0) {
                                            str13 = wi6.L0(2131743258);
                                        } else if (i8 == 1) {
                                            str13 = wi6.N0("PsaType_" + u1.x2);
                                            if (TextUtils.isEmpty(str13)) {
                                                str13 = wi6.L0(2131746185);
                                            }
                                            if (!TextUtils.isEmpty(u1.w2)) {
                                                charSequence6 = u1.w2;
                                                this.R1 = 0;
                                            }
                                        }
                                    }
                                    str16 = str13;
                                    str17 = this.L0;
                                    if (str17 == null) {
                                        if (this.J0 == 0) {
                                            TLRPC.Chat chat10 = this.g2;
                                            if (chat10 != null) {
                                                if (this.O) {
                                                    Drawable[] drawableArr = this.h0;
                                                    ?? r6 = drawableArr;
                                                    if (drawableArr == null) {
                                                        Drawable[] drawableArr2 = new Drawable[1];
                                                        this.h0 = drawableArr2;
                                                        r6 = drawableArr2;
                                                    }
                                                    r6[0] = str3;
                                                    j2 = pk7.u1(this.F0).j4.k(this.g2, this.f1, this.a0, this.h0);
                                                    if (j2 == null) {
                                                        str18 = L0;
                                                        V2 = "";
                                                        if (V2 != null && V2.length() == 0) {
                                                            V2 = wi6.L0(2131749000);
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
                                                } else if (this.P) {
                                                    Drawable[] drawableArr3 = this.h0;
                                                    ?? r62 = drawableArr3;
                                                    if (drawableArr3 == null) {
                                                        Drawable[] drawableArr4 = new Drawable[1];
                                                        this.h0 = drawableArr4;
                                                        r62 = drawableArr4;
                                                    }
                                                    r62[0] = str3;
                                                    boolean z29 = this.g0;
                                                    TLRPC.TL_forumTopic tL_forumTopic2 = this.N;
                                                    j2 = z29 ? ps4.j(tL_forumTopic2, p0c.y0[this.E0 ? 1 : 0], r62) : bm.V(tL_forumTopic2.title);
                                                } else {
                                                    if (!chat10.monoforum || chat10.linked_monoforum_id == 0) {
                                                        str18 = L0;
                                                        V2 = bm.V(chat10.title);
                                                    } else {
                                                        TLRPC.Chat M02 = pk7.u1(this.F0).M0(Long.valueOf(this.g2.linked_monoforum_id));
                                                        if (M02 != null) {
                                                            ?? spannableStringBuilder12 = new SpannableStringBuilder(bm.V(M02.title));
                                                            spannableStringBuilder12.append(" ");
                                                            int length4 = spannableStringBuilder12.length();
                                                            spannableStringBuilder12.append(wi6.L0(2131748009));
                                                            str18 = L0;
                                                            spannableStringBuilder12.setSpan(new jj4(wi6.L0(2131748009), p0c.s6, this.J4), length4, spannableStringBuilder12.length(), 33);
                                                            str21 = spannableStringBuilder12;
                                                        } else {
                                                            str18 = L0;
                                                            str21 = bm.V(this.g2.title);
                                                        }
                                                        V2 = str21;
                                                    }
                                                    if (V2 != null) {
                                                        V2 = wi6.L0(2131749000);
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
                                                TLRPC.User user6 = this.f2;
                                                if (user6 != null) {
                                                    if (moc.B(user6)) {
                                                        V2 = wi6.L0(2131745856);
                                                    } else if (moc.u(this.f2)) {
                                                        V2 = wi6.L0(2131754237);
                                                    } else if (!moc.D(this.f2) || this.q0) {
                                                        if (this.P) {
                                                            Drawable[] drawableArr5 = this.h0;
                                                            ?? r0 = drawableArr5;
                                                            if (drawableArr5 == null) {
                                                                Drawable[] drawableArr6 = new Drawable[1];
                                                                this.h0 = drawableArr6;
                                                                r0 = drawableArr6;
                                                            }
                                                            r0[0] = str3;
                                                            boolean z30 = this.g0;
                                                            TLRPC.TL_forumTopic tL_forumTopic3 = this.N;
                                                            V2 = z30 ? ps4.j(tL_forumTopic3, p0c.y0[this.E0 ? 1 : 0], r0) : bm.V(tL_forumTopic3.title);
                                                        } else {
                                                            V2 = bm.V(moc.r(this.f2));
                                                        }
                                                    } else if (this.r0) {
                                                        V2 = wi6.L0(2131747965);
                                                    } else if (this.u2) {
                                                        V2 = wi6.L0(2131750417);
                                                    } else {
                                                        if (this.j1 == 3) {
                                                            this.z3 = true;
                                                        }
                                                        V2 = wi6.L0(2131745491);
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
                                                this.N2 = new StaticLayout(str16, timeTextPaint, ceil, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                i9 = bm.M(getIsPinned() ? 24.0f : 0.0f) + ceil;
                                                if (wi6.a0) {
                                                    this.L2 = bm.M(15.0f);
                                                } else {
                                                    this.L2 = j47.x(15.0f, getMeasuredWidth(), i9);
                                                }
                                            } else {
                                                this.N2 = str3;
                                                this.L2 = 0;
                                                i9 = 0;
                                            }
                                            if (K()) {
                                                boolean z31 = wi6.a0;
                                                int i30 = this.L2;
                                                if (z31) {
                                                    this.O2 = bm.M(4.0f) + i30 + i9;
                                                } else {
                                                    this.O2 = (i30 - p0c.Y0.getIntrinsicWidth()) - bm.M(4.0f);
                                                }
                                                i10 = p0c.Y0.getIntrinsicWidth() + bm.M(4.0f);
                                                i9 += i10;
                                            } else {
                                                i10 = 0;
                                            }
                                            if (wi6.a0) {
                                                x = j47.x(this.I + 13, getMeasuredWidth() - this.x2, i9);
                                                this.y2 = x;
                                                this.x2 += i9;
                                            } else {
                                                x = j47.x(22.0f, getMeasuredWidth() - this.x2, i9);
                                                this.y2 = x;
                                            }
                                            if (this.G2) {
                                                this.y2 = x - (p0c.X0.getIntrinsicWidth() + bm.M(wi6.a0 ? 8.0f : 4.0f));
                                            }
                                            if (this.S2) {
                                                int M10 = bm.M(5.0f) + p0c.U0.getIntrinsicWidth();
                                                this.y2 -= M10;
                                                boolean z32 = wi6.a0;
                                                int i31 = this.L2;
                                                if (z32) {
                                                    this.V2 = bm.M(5.0f) + i31 + i9;
                                                    this.x2 += M10;
                                                } else {
                                                    this.V2 = (i31 - i10) - M10;
                                                }
                                            } else if (this.R2) {
                                                int M11 = bm.M(5.0f) + p0c.Q0.getIntrinsicWidth();
                                                int i32 = this.y2 - M11;
                                                this.y2 = i32;
                                                if (this.Q2) {
                                                    this.y2 = nu9.f(8.0f, p0c.T0.getIntrinsicWidth(), i32);
                                                    boolean z33 = wi6.a0;
                                                    int i33 = this.L2;
                                                    if (z33) {
                                                        int M12 = bm.M(5.0f) + i33 + i9;
                                                        this.T2 = M12;
                                                        this.X2 = bm.M(5.5f) + M12;
                                                        this.x2 = xr1.k(8.0f, p0c.T0.getIntrinsicWidth() + M11, this.x2);
                                                    } else {
                                                        int i34 = (i33 - i10) - M11;
                                                        this.X2 = i34;
                                                        this.T2 = i34 - bm.M(5.5f);
                                                    }
                                                } else {
                                                    boolean z34 = wi6.a0;
                                                    int i35 = this.L2;
                                                    if (z34) {
                                                        this.U2 = bm.M(5.0f) + i35 + i9;
                                                        this.x2 += M11;
                                                    } else {
                                                        this.U2 = (i35 - i10) - M11;
                                                    }
                                                }
                                            }
                                            z11 = (!this.Z0 || this.Q0 || this.b1 || this.c1 > 0.0f) && !this.j4 && ((b = this.p4) == 0 || b == 3);
                                            if (!this.l4 && this.n4.c() != null) {
                                                int M13 = bm.M(36.0f);
                                                if (z11) {
                                                    M13 += p0c.Z0.getIntrinsicWidth() + bm.M(6.0f);
                                                }
                                                this.y2 -= M13;
                                                if (wi6.a0) {
                                                    this.x2 += M13;
                                                }
                                            } else if (z11) {
                                                int intrinsicWidth = p0c.Z0.getIntrinsicWidth() + bm.M(6.0f);
                                                if (this.l4) {
                                                    intrinsicWidth += bm.M(36.0f);
                                                } else if (this.p4 == 3) {
                                                    intrinsicWidth += p0c.f1.getIntrinsicWidth() + bm.M(6.0f);
                                                }
                                                this.y2 -= intrinsicWidth;
                                                if (wi6.a0) {
                                                    this.x2 += intrinsicWidth;
                                                }
                                            } else if (this.j4) {
                                                int intrinsicWidth2 = p0c.c1.getIntrinsicWidth() + bm.M(6.0f);
                                                this.y2 -= intrinsicWidth2;
                                                if (wi6.a0) {
                                                    this.x2 += intrinsicWidth2;
                                                }
                                            } else if (this.l4) {
                                                int M14 = bm.M(36.0f);
                                                this.y2 -= M14;
                                                if (wi6.a0) {
                                                    this.x2 += M14;
                                                }
                                            } else if (this.p4 != 0) {
                                                int M15 = bm.M(6.0f);
                                                byte b4 = this.p4;
                                                int intrinsicWidth3 = (b4 != 1 ? b4 != 3 ? p0c.e1 : p0c.f1 : p0c.d1).getIntrinsicWidth() + M15;
                                                this.y2 -= intrinsicWidth3;
                                                if (wi6.a0) {
                                                    this.x2 += intrinsicWidth3;
                                                }
                                            }
                                            if (this.k4) {
                                                this.y2 -= bm.M(21.0f);
                                            }
                                            M7 = this.y2 - bm.M(12.0f);
                                            if (M7 < 0) {
                                                M7 = 0;
                                            }
                                            if (charSequence18 instanceof String) {
                                                charSequence18 = ((String) charSequence18).replace(c, ' ');
                                            }
                                            if (this.D2) {
                                                f3 = 36.0f;
                                                try {
                                                    this.A2 = charSequence18.length() == TextUtils.ellipsize(charSequence18, p0c.y0[this.E0 ? 1 : 0], (float) M7, TextUtils.TruncateAt.END).length();
                                                    M7 += bm.M(48.0f);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    zf4.f(e);
                                                    this.p3 = bn.update(0, (View) this, this.p3, this.z2);
                                                    if (this.r2) {
                                                    }
                                                    f4 = 39.0f;
                                                    f5 = 8.0f;
                                                    f6 = 13.0f;
                                                    M = bm.M(11.0f);
                                                    this.q3 = bm.M(32.0f);
                                                    this.M2 = bm.M(13.0f);
                                                    this.u3 = bm.M(42.33f);
                                                    this.C3 = bm.M(43.0f);
                                                    this.M3 = bm.M(42.33f);
                                                    this.W2 = bm.M(13.0f);
                                                    int measuredWidth42 = getMeasuredWidth() - bm.M(this.I + 21);
                                                    if (wi6.a0) {
                                                    }
                                                    this.u0.F.set(M2, M, bm.M(56.0f) + M2, bm.M(56.0f) + M);
                                                    i11 = 0;
                                                    while (true) {
                                                        imageReceiverArr = this.V1;
                                                        if (i11 < imageReceiverArr.length) {
                                                        }
                                                        imageReceiverArr[i11].g0(((this.L4 + 2) * i11) + M3, ((bm.M(31.0f) + M) + (this.Q ? bm.M(20.0f) : 0)) - ((this.r2 || hqa.m1 || (xcdVar = this.t0) == null || xcdVar.i()) ? 0 : bm.M(9.0f)), bm.M(18.0f), bm.M(18.0f));
                                                        i11++;
                                                    }
                                                    i12 = measuredWidth42;
                                                    i13 = M;
                                                    if (wi6.a0) {
                                                    }
                                                    if (this.Q) {
                                                    }
                                                    if (!this.r2) {
                                                    }
                                                    this.M2 -= bm.M(6.0f);
                                                    this.W2 -= bm.M(6.0f);
                                                    if (getIsPinned()) {
                                                    }
                                                    if (this.t3) {
                                                    }
                                                    if (this.t3) {
                                                    }
                                                    this.H3 = z12;
                                                    if (z12) {
                                                    }
                                                    if (z18) {
                                                    }
                                                    max = Math.max(bm.M(12.0f), i12);
                                                    this.g3 = bm.M((!this.r2 || hqa.m1) ? 58.0f : 62.0f);
                                                    if (!this.r2) {
                                                    }
                                                    this.g3 -= bm.M(!W() ? 10.0f : 12.0f);
                                                    W = W();
                                                    boolean z272 = this.r2;
                                                    if (!W) {
                                                    }
                                                    if (this.Q) {
                                                    }
                                                    this.n3 = bn.update(0, (View) this, this.n3, this.s3);
                                                    if (TextUtils.isEmpty(str19)) {
                                                    }
                                                    this.o3 = bn.update(0, (View) this, this.o3, this.h3);
                                                    if (!TextUtils.isEmpty(charSequence17)) {
                                                    }
                                                    if (charSequence19 instanceof Spannable) {
                                                    }
                                                    if (this.r2) {
                                                    }
                                                    this.a0 = p0c.C0[this.E0 ? 1 : 0];
                                                    charSequence23 = charSequence20;
                                                    charSequence24 = null;
                                                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                                    if (this.r2) {
                                                    }
                                                    if (this.R1 > 0) {
                                                    }
                                                    int i232 = max;
                                                    TextPaint textPaint62 = this.a0;
                                                    float M92 = bm.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                                    this.e3 = gcb.b(charSequence23, textPaint62, i232, M92, i232, charSequence24 == null ? 1 : 2);
                                                    max = i232;
                                                    this.i3.addAll(this.j3);
                                                    this.j3.clear();
                                                    b2 = 3;
                                                    d1b.b(this, this.e3, -2, -2, this.i3, this.j3);
                                                    this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                                                    z13 = wi6.a0;
                                                    StaticLayout staticLayout42 = this.z2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.f3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    k0();
                                                }
                                            } else {
                                                f3 = 36.0f;
                                            }
                                            float f92 = M7;
                                            this.R = p0c.y0[this.E0 ? 1 : 0].measureText(charSequence18.toString()) > f92;
                                            if (!this.Q) {
                                                charSequence18 = TextUtils.ellipsize(charSequence18, p0c.y0[this.E0 ? 1 : 0], f92, TextUtils.TruncateAt.END);
                                            }
                                            CharSequence l32 = sy3.l(charSequence18, p0c.y0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                            fc7 fc7Var222 = this.f1;
                                            CharSequence charSequence37 = (fc7Var222 == null && fc7Var222.w2() && (z15 = bm.z1(l32, this.f1.b2, this.J4)) != null) ? z15 : l32;
                                            if (this.Q) {
                                                TextPaint textPaint7 = p0c.y0[this.E0 ? 1 : 0];
                                                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                                                staticLayout3 = gcb.b(charSequence37, textPaint7, M7, 0.0f, M7, 2);
                                                this.z2 = staticLayout3;
                                            } else {
                                                staticLayout3 = new StaticLayout(charSequence37, p0c.y0[this.E0 ? 1 : 0], Math.max(M7, this.y2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.z2 = staticLayout3;
                                            }
                                            this.B2 = (this.D2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -bm.M(f3);
                                            this.C2 = this.z2.isRtlCharAt(0);
                                            this.p3 = bn.update(0, (View) this, this.p3, this.z2);
                                            if (this.r2 && !hqa.m1) {
                                                int M16 = bm.M(9.0f);
                                                this.q3 = bm.M(31.0f);
                                                this.M2 = bm.M(f2);
                                                this.u3 = bm.M(38.0f);
                                                this.C3 = bm.M(39.0f);
                                                this.M3 = bm.M(this.P ? 35.0f : 38.0f);
                                                this.W2 = bm.M(f);
                                                i12 = getMeasuredWidth() - bm.M((this.I + 20) - (wi6.a0 ? 0 : 12));
                                                if (wi6.a0) {
                                                    int M17 = bm.M(22.0f);
                                                    this.r3 = M17;
                                                    this.b3 = M17;
                                                    this.d3 = M17;
                                                    this.c3 = M17;
                                                    f4 = 39.0f;
                                                    M5 = getMeasuredWidth() - bm.M(this.H + 52);
                                                    f8 = 9.0f;
                                                    M6 = M5 - bm.M(((this.L4 + 2) * this.R1) + 9);
                                                } else {
                                                    f4 = 39.0f;
                                                    f8 = 9.0f;
                                                    int M18 = bm.M(this.I + 4);
                                                    this.r3 = M18;
                                                    this.b3 = M18;
                                                    this.d3 = M18;
                                                    this.c3 = M18;
                                                    M5 = bm.M(this.H);
                                                    M6 = bm.M(67.0f) + M5;
                                                }
                                                f6 = 13.0f;
                                                f5 = 8.0f;
                                                i13 = M16;
                                                this.u0.F.set(M5, M16, bm.M(52.0f) + M5, bm.M(52.0f) + i13);
                                                int i36 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr3 = this.V1;
                                                    if (i36 >= imageReceiverArr3.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr3[i36].g0(((this.L4 + 2) * i36) + M6, ((bm.M(30.0f) + i13) + (this.Q ? bm.M(20.0f) : 0)) - ((this.r2 || hqa.m1 || (xcdVar3 = this.t0) == null || xcdVar3.i()) ? 0 : bm.M(f8)), bm.M(this.L4), bm.M(this.L4));
                                                    i36++;
                                                }
                                            } else {
                                                f4 = 39.0f;
                                                f5 = 8.0f;
                                                f6 = 13.0f;
                                                M = bm.M(11.0f);
                                                this.q3 = bm.M(32.0f);
                                                this.M2 = bm.M(13.0f);
                                                this.u3 = bm.M(42.33f);
                                                this.C3 = bm.M(43.0f);
                                                this.M3 = bm.M(42.33f);
                                                this.W2 = bm.M(13.0f);
                                                int measuredWidth422 = getMeasuredWidth() - bm.M(this.I + 21);
                                                if (wi6.a0) {
                                                    int M19 = bm.M(this.I + 6);
                                                    this.r3 = M19;
                                                    this.b3 = M19;
                                                    this.d3 = M19;
                                                    this.c3 = M19;
                                                    M2 = bm.M(this.H);
                                                    M3 = bm.M(69.0f) + M2;
                                                } else {
                                                    int M20 = bm.M(f2);
                                                    this.r3 = M20;
                                                    this.b3 = M20;
                                                    this.d3 = M20;
                                                    this.c3 = M20;
                                                    M2 = getMeasuredWidth() - bm.M(this.H + 56);
                                                    M3 = M2 - bm.M(31.0f);
                                                }
                                                this.u0.F.set(M2, M, bm.M(56.0f) + M2, bm.M(56.0f) + M);
                                                i11 = 0;
                                                while (true) {
                                                    imageReceiverArr = this.V1;
                                                    if (i11 < imageReceiverArr.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr[i11].g0(((this.L4 + 2) * i11) + M3, ((bm.M(31.0f) + M) + (this.Q ? bm.M(20.0f) : 0)) - ((this.r2 || hqa.m1 || (xcdVar = this.t0) == null || xcdVar.i()) ? 0 : bm.M(9.0f)), bm.M(18.0f), bm.M(18.0f));
                                                    i11++;
                                                }
                                                i12 = measuredWidth422;
                                                i13 = M;
                                            }
                                            if (wi6.a0) {
                                                this.Y2 = this.b3;
                                                this.Z2 = getMeasuredWidth() - bm.M(64.0f);
                                            } else {
                                                this.Z2 = getMeasuredWidth() - bm.M(this.I);
                                                this.Y2 = bm.M(64.0f);
                                            }
                                            if (this.Q) {
                                                this.q3 = bm.M(20.0f) + this.q3;
                                            }
                                            if (((!this.r2 && !hqa.m1) || W()) && (xcdVar2 = this.t0) != null && !xcdVar2.i()) {
                                                this.M2 -= bm.M(6.0f);
                                                this.W2 -= bm.M(6.0f);
                                            }
                                            if (getIsPinned()) {
                                                if (wi6.a0) {
                                                    this.D3 = bm.M(14.0f);
                                                } else {
                                                    this.D3 = (getMeasuredWidth() - p0c.h1.getIntrinsicWidth()) - bm.M(14.0f);
                                                }
                                            }
                                            if (this.t3) {
                                                int M21 = bm.M(29.0f);
                                                i12 -= M21;
                                                if (wi6.a0) {
                                                    this.v3 = bm.M(15.666f);
                                                    this.b3 += M21;
                                                    this.d3 += M21;
                                                    this.c3 += M21;
                                                    this.r3 += M21;
                                                } else {
                                                    this.v3 = getMeasuredWidth() - bm.M(36.3333f);
                                                }
                                                f7 = 25.0f;
                                            } else if (str20 != null || str27 != null || this.c4 || this.d4) {
                                                f7 = 25.0f;
                                                if (str20 != null) {
                                                    this.O3 = Math.max(bm.M(f5), (int) Math.ceil(p0c.J0.measureText(str20)));
                                                    this.X3 = new StaticLayout(str20, p0c.J0, this.O3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    int M22 = bm.M(f) + this.O3;
                                                    i12 -= M22;
                                                    if (wi6.a0) {
                                                        this.N3 = bm.M(15.666f);
                                                        this.b3 += M22;
                                                        this.d3 += M22;
                                                        this.c3 += M22;
                                                        this.r3 += M22;
                                                    } else {
                                                        this.N3 = vu8.C(12.666f, this.O3, getMeasuredWidth() - bm.M(15.666f));
                                                    }
                                                    this.G3 = true;
                                                } else {
                                                    this.O3 = 0;
                                                }
                                                if (str27 != null) {
                                                    if (this.J0 != 0) {
                                                        this.h4 = Math.max(bm.M(f5), (int) Math.ceil(p0c.J0.measureText(str27)));
                                                        this.i4 = new StaticLayout(str27, p0c.J0, this.h4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    } else {
                                                        this.h4 = bm.M(f5);
                                                    }
                                                    int M23 = bm.M(f) + this.h4;
                                                    i12 -= M23;
                                                    if (wi6.a0) {
                                                        int M24 = bm.M(15.666f);
                                                        int i37 = this.O3;
                                                        this.e4 = M24 + (i37 != 0 ? i37 + bm.M(f) : 0);
                                                        this.b3 += M23;
                                                        this.d3 += M23;
                                                        this.c3 += M23;
                                                        this.r3 += M23;
                                                    } else {
                                                        int C = vu8.C(12.666f, this.h4, getMeasuredWidth()) - bm.M(15.666f);
                                                        int i38 = this.O3;
                                                        this.e4 = C - (i38 != 0 ? i38 + bm.M(f) : 0);
                                                    }
                                                    this.b4 = true;
                                                } else {
                                                    this.h4 = 0;
                                                }
                                                if (this.c4) {
                                                    int M25 = bm.M(25.0f);
                                                    i12 -= M25;
                                                    if (wi6.a0) {
                                                        int M26 = bm.M(15.666f);
                                                        this.f4 = M26;
                                                        if (this.b4) {
                                                            int i39 = this.h4;
                                                            M26 += i39 != 0 ? i39 + bm.M(f) : 0;
                                                            this.f4 = M26;
                                                        }
                                                        if (this.G3) {
                                                            int i40 = this.O3;
                                                            this.f4 = M26 + (i40 != 0 ? i40 + bm.M(f) : 0);
                                                        }
                                                        this.b3 += M25;
                                                        this.d3 += M25;
                                                        this.c3 += M25;
                                                        this.r3 += M25;
                                                    } else {
                                                        int measuredWidth5 = getMeasuredWidth() - bm.M(36.332f);
                                                        this.f4 = measuredWidth5;
                                                        if (this.b4) {
                                                            int i41 = this.h4;
                                                            measuredWidth5 -= i41 != 0 ? i41 + bm.M(f) : 0;
                                                            this.f4 = measuredWidth5;
                                                        }
                                                        if (this.G3) {
                                                            int i42 = this.O3;
                                                            this.f4 = measuredWidth5 - (i42 != 0 ? i42 + bm.M(f) : 0);
                                                        }
                                                    }
                                                }
                                                if (this.d4) {
                                                    int M27 = bm.M(25.0f);
                                                    i12 -= M27;
                                                    if (wi6.a0) {
                                                        int M28 = bm.M(15.666f);
                                                        this.g4 = M28;
                                                        if (this.c4) {
                                                            M28 += bm.M(25.0f);
                                                            this.g4 = M28;
                                                        }
                                                        if (this.b4) {
                                                            int i43 = this.h4;
                                                            M28 += i43 != 0 ? i43 + bm.M(f) : 0;
                                                            this.g4 = M28;
                                                        }
                                                        if (this.G3) {
                                                            int i44 = this.O3;
                                                            this.g4 = M28 + (i44 != 0 ? i44 + bm.M(f) : 0);
                                                        }
                                                        this.b3 += M27;
                                                        this.d3 += M27;
                                                        this.c3 += M27;
                                                        this.r3 += M27;
                                                    } else {
                                                        int measuredWidth6 = getMeasuredWidth() - bm.M(36.332f);
                                                        this.g4 = measuredWidth6;
                                                        if (this.c4) {
                                                            measuredWidth6 -= bm.M(25.0f);
                                                            this.g4 = measuredWidth6;
                                                        }
                                                        if (this.b4) {
                                                            int i45 = this.h4;
                                                            measuredWidth6 -= i45 != 0 ? i45 + bm.M(f) : 0;
                                                            this.g4 = measuredWidth6;
                                                        }
                                                        if (this.G3) {
                                                            int i46 = this.O3;
                                                            this.g4 = measuredWidth6 - (i46 != 0 ? i46 + bm.M(f) : 0);
                                                        }
                                                    }
                                                }
                                            } else if (!this.J1 || V() || W() || U() || !moc.v(this.f2) || !this.f2.bot_has_main_app) {
                                                f7 = 25.0f;
                                                this.G3 = false;
                                                this.b4 = false;
                                            } else {
                                                setOpenBotButton(true);
                                                int M29 = (int) (bm.M(26.0f) + this.I1.c);
                                                int M30 = bm.M(f6);
                                                i12 -= M29;
                                                int M31 = (this.r2 || hqa.m1) ? bm.M(40.0f) : this.P ? bm.M(33.0f) : bm.M(f3);
                                                boolean z35 = wi6.a0;
                                                RectF rectF = this.H1;
                                                if (z35) {
                                                    int M32 = bm.M(f6);
                                                    f7 = 25.0f;
                                                    rectF.set(bm.M(f6), M31, M32 + M29, bm.M(28.0f) + M31);
                                                    int i47 = M29 + M30;
                                                    this.b3 += i47;
                                                    this.d3 += i47;
                                                    this.c3 += i47;
                                                    this.r3 += i47;
                                                } else {
                                                    rectF.set((getMeasuredWidth() - M29) - bm.M(f6), M31, getMeasuredWidth() - bm.M(f6), bm.M(28.0f) + M31);
                                                    f7 = 25.0f;
                                                }
                                                this.G3 = false;
                                                this.b4 = false;
                                            }
                                            z12 = this.t3 && this.G0 == null && !V() && !W() && !U() && (this.S0 > 0 || this.T0) && (fc7Var8 = this.f1) != null && !fc7Var8.Y3() && (this.f1.k.action instanceof TLRPC.TL_messageActionGramTransfer);
                                            this.H3 = z12;
                                            if (z12) {
                                                int M33 = (this.G3 && this.L3) ? this.O3 + bm.M(f) : 0;
                                                if (this.b4 && this.L3) {
                                                    M33 = nu9.w(f, this.h4, M33);
                                                }
                                                if (this.c4) {
                                                    M33 += bm.M(f7);
                                                }
                                                if (this.d4) {
                                                    M33 += bm.M(f7);
                                                }
                                                if (this.E1) {
                                                    M33 = nu9.w(4.0f, (int) this.H1.width(), M33);
                                                }
                                                this.I3 = wi6.a0 ? bm.M(15.666f) + M33 : j47.x(43.666f, getMeasuredWidth(), M33);
                                                i12 -= bm.M(32.0f);
                                                if (wi6.a0) {
                                                    this.b3 = bm.M(32.0f) + this.b3;
                                                    this.d3 = bm.M(32.0f) + this.d3;
                                                    this.c3 = bm.M(32.0f) + this.c3;
                                                    this.r3 = bm.M(32.0f) + this.r3;
                                                }
                                            }
                                            if (z18) {
                                                if (charSequence19 == null) {
                                                    charSequence19 = "";
                                                }
                                                int length5 = charSequence19.length();
                                                CharSequence charSequence38 = charSequence19;
                                                if (length5 > 150) {
                                                    charSequence38 = charSequence19.subSequence(0, xw7.f2);
                                                }
                                                charSequence19 = sy3.l(((this.r2 || hqa.m1) && !S() && charSequence20 == null) ? bm.X2(charSequence38) : bm.N2(charSequence38), p0c.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                fc7 fc7Var25 = this.f1;
                                                if (fc7Var25 != null && (z14 = bm.z1(charSequence19, fc7Var25.b2, this.J4)) != null) {
                                                    charSequence19 = z14;
                                                }
                                            }
                                            max = Math.max(bm.M(12.0f), i12);
                                            this.g3 = bm.M((!this.r2 || hqa.m1) ? 58.0f : 62.0f);
                                            if (((!this.r2 && !hqa.m1) || W()) && S()) {
                                                this.g3 -= bm.M(!W() ? 10.0f : 12.0f);
                                            }
                                            W = W();
                                            boolean z2722 = this.r2;
                                            if (!W) {
                                                this.a3 = bm.M((z2722 || hqa.m1) ? 34.0f : f4);
                                                int i48 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr4 = this.V1;
                                                    if (i48 >= imageReceiverArr4.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr4[i48].M0 = this.g3;
                                                    i48++;
                                                }
                                            } else if ((z2722 || hqa.m1) && !S() && charSequence20 != null && (this.J0 == 0 || this.M0 == 1)) {
                                                try {
                                                    fc7Var7 = this.f1;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                }
                                                if (fc7Var7 != null && fc7Var7.w2()) {
                                                    CharSequence z111 = bm.z1(charSequence20, this.f1.b2, this.J4);
                                                    if (z111 != null) {
                                                        charSequence22 = z111;
                                                        TextPaint textPaint8 = p0c.D0;
                                                        Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                                                        TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                                                        this.s3 = gcb.b(charSequence22, textPaint8, max, 0.0f, max, 1);
                                                        charSequence20 = charSequence22;
                                                        this.a3 = bm.M(51.0f);
                                                        M4 = (this.R || !this.P) ? 0 : bm.M(20.0f);
                                                        i14 = 0;
                                                        while (true) {
                                                            imageReceiverArr2 = this.V1;
                                                            if (i14 >= imageReceiverArr2.length) {
                                                                break;
                                                            }
                                                            imageReceiverArr2[i14].M0 = bm.M(40.0f) + i13 + M4;
                                                            i14++;
                                                        }
                                                    }
                                                }
                                                charSequence22 = charSequence20;
                                                TextPaint textPaint82 = p0c.D0;
                                                Layout.Alignment alignment42 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt42 = TextUtils.TruncateAt.END;
                                                this.s3 = gcb.b(charSequence22, textPaint82, max, 0.0f, max, 1);
                                                charSequence20 = charSequence22;
                                                this.a3 = bm.M(51.0f);
                                                if (this.R) {
                                                }
                                                i14 = 0;
                                                while (true) {
                                                    imageReceiverArr2 = this.V1;
                                                    if (i14 >= imageReceiverArr2.length) {
                                                    }
                                                    imageReceiverArr2[i14].M0 = bm.M(40.0f) + i13 + M4;
                                                    i14++;
                                                }
                                            } else {
                                                this.s3 = null;
                                                if (this.r2 || hqa.m1) {
                                                    this.a3 = bm.M(32.0f);
                                                    int M34 = (this.R && this.P) ? bm.M(20.0f) : 0;
                                                    int i49 = 0;
                                                    while (true) {
                                                        ImageReceiver[] imageReceiverArr5 = this.V1;
                                                        if (i49 >= imageReceiverArr5.length) {
                                                            break;
                                                        }
                                                        imageReceiverArr5[i49].M0 = bm.M(21.0f) + i13 + M34;
                                                        i49++;
                                                    }
                                                } else {
                                                    this.a3 = bm.M(f4);
                                                }
                                            }
                                            if (this.Q) {
                                                this.a3 = bm.M(20.0f) + this.a3;
                                            }
                                            this.n3 = bn.update(0, (View) this, this.n3, this.s3);
                                            if (TextUtils.isEmpty(str19)) {
                                                this.h3 = null;
                                            } else {
                                                this.h3 = new StaticLayout(TextUtils.ellipsize(sy3.l(str19, this.a0.getFontMetricsInt(), false), this.a0, max - bm.M(26.0f), TextUtils.TruncateAt.END), this.a0, max - bm.M(20.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.k3.addAll(this.l3);
                                                this.l3.clear();
                                                d1b.c(this, this.h3, this.k3, this.l3);
                                            }
                                            this.o3 = bn.update(0, (View) this, this.o3, this.h3);
                                            if (!TextUtils.isEmpty(charSequence17)) {
                                                if ((this.r2 || hqa.m1) && !S()) {
                                                    TextPaint textPaint9 = p0c.E0[this.E0 ? 1 : 0];
                                                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                                                    float M35 = bm.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                                                    this.f3 = gcb.b(charSequence17, textPaint9, max, M35, max, 1);
                                                } else {
                                                    int i50 = max;
                                                    try {
                                                        this.f3 = new StaticLayout(TextUtils.ellipsize(charSequence17, this.a0, max - bm.M(12.0f), TextUtils.TruncateAt.END), p0c.E0[this.E0 ? 1 : 0], i50, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        max = i50;
                                                        zf4.f(e);
                                                        if (charSequence19 instanceof Spannable) {
                                                        }
                                                        if (this.r2) {
                                                        }
                                                        this.a0 = p0c.C0[this.E0 ? 1 : 0];
                                                        charSequence23 = charSequence20;
                                                        charSequence24 = null;
                                                        Layout.Alignment alignment22 = Layout.Alignment.ALIGN_NORMAL;
                                                        if (this.r2) {
                                                        }
                                                        if (this.R1 > 0) {
                                                        }
                                                        int i2322 = max;
                                                        TextPaint textPaint622 = this.a0;
                                                        float M922 = bm.M(1.0f);
                                                        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                                                        this.e3 = gcb.b(charSequence23, textPaint622, i2322, M922, i2322, charSequence24 == null ? 1 : 2);
                                                        max = i2322;
                                                        this.i3.addAll(this.j3);
                                                        this.j3.clear();
                                                        b2 = 3;
                                                        d1b.b(this, this.e3, -2, -2, this.i3, this.j3);
                                                        this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                                                        z13 = wi6.a0;
                                                        StaticLayout staticLayout422 = this.z2;
                                                        if (z13) {
                                                        }
                                                        staticLayout2 = this.f3;
                                                        if (staticLayout2 != null) {
                                                        }
                                                        k0();
                                                    }
                                                }
                                            }
                                            if (charSequence19 instanceof Spannable) {
                                                try {
                                                    Spannable spannable = (Spannable) charSequence19;
                                                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                                                        if ((obj instanceof ClickableSpan) || (obj instanceof tm2) || ((this.K0 == 0 && !V() && (obj instanceof vkc)) || (obj instanceof pm2) || (obj instanceof rc9) || (obj instanceof qc9) || ((obj instanceof StyleSpan) && ((StyleSpan) obj).getStyle() == 1))) {
                                                            spannable.removeSpan(obj);
                                                        }
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    staticLayout = null;
                                                    b2 = 3;
                                                    this.e3 = staticLayout;
                                                    zf4.f(e);
                                                    this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                                                    z13 = wi6.a0;
                                                    StaticLayout staticLayout4222 = this.z2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.f3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    k0();
                                                }
                                            }
                                            if ((!this.r2 || hqa.m1) && !S() && this.J0 != 0 && this.M0 > 1) {
                                                this.a0 = p0c.C0[this.E0 ? 1 : 0];
                                                charSequence23 = charSequence20;
                                                charSequence24 = null;
                                            } else {
                                                if ((this.r2 || hqa.m1) && !S() && charSequence20 == null) {
                                                    charSequence25 = charSequence19;
                                                    if (bf2.p0(this.g2)) {
                                                        charSequence25 = charSequence19;
                                                    }
                                                    charSequence24 = charSequence20;
                                                    charSequence23 = charSequence25;
                                                }
                                                charSequence25 = (W() || !(charSequence19 instanceof Spanned) || ((gi3[]) ((Spanned) charSequence19).getSpans(0, charSequence19.length(), gi3.class)).length > 0) ? TextUtils.ellipsize(charSequence19, this.a0, max - bm.M(12.0f), TextUtils.TruncateAt.END) : TextUtils.ellipsize(charSequence19, this.a0, max - bm.M(((this.L4 + 2) * this.R1) + 15), TextUtils.TruncateAt.END);
                                                charSequence24 = charSequence20;
                                                charSequence23 = charSequence25;
                                            }
                                            Layout.Alignment alignment222 = Layout.Alignment.ALIGN_NORMAL;
                                            if ((!this.r2 || hqa.m1) && !S()) {
                                                if (this.R1 > 0 && charSequence24 != null) {
                                                    max += bm.M(5.0f);
                                                }
                                                int i23222 = max;
                                                TextPaint textPaint6222 = this.a0;
                                                float M9222 = bm.M(1.0f);
                                                TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
                                                this.e3 = gcb.b(charSequence23, textPaint6222, i23222, M9222, i23222, charSequence24 == null ? 1 : 2);
                                                max = i23222;
                                            } else {
                                                if (this.R1 > 0) {
                                                    max += bm.M(((this.L4 + 2) * r0) + 3);
                                                    if (wi6.a0 && !W()) {
                                                        this.b3 -= bm.M(((this.L4 + 2) * this.R1) + 3);
                                                    }
                                                }
                                                int i51 = max;
                                                try {
                                                    this.e3 = new StaticLayout(charSequence23, this.a0, i51, alignment222, 1.0f, 0.0f, false);
                                                    max = i51;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    b2 = 3;
                                                    max = i51;
                                                    staticLayout = null;
                                                    this.e3 = staticLayout;
                                                    zf4.f(e);
                                                    this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                                                    z13 = wi6.a0;
                                                    StaticLayout staticLayout42222 = this.z2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.f3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    k0();
                                                }
                                            }
                                            this.i3.addAll(this.j3);
                                            this.j3.clear();
                                            b2 = 3;
                                            d1b.b(this, this.e3, -2, -2, this.i3, this.j3);
                                            this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                                            z13 = wi6.a0;
                                            StaticLayout staticLayout422222 = this.z2;
                                            if (z13) {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineRight = this.z2.getLineRight(0);
                                                    if (this.D2) {
                                                        lineRight = Math.min(this.y2, lineRight);
                                                    }
                                                    if (lineRight == this.y2) {
                                                        double ceil2 = Math.ceil(this.z2.getLineWidth(0));
                                                        if (this.D2) {
                                                            ceil2 = Math.min(this.y2, ceil2);
                                                        }
                                                        double d2 = this.y2;
                                                        if (ceil2 < d2) {
                                                            this.x2 = (int) (this.x2 - (d2 - ceil2));
                                                        }
                                                    }
                                                    if (this.k4) {
                                                        this.x2 = bm.M(21.0f) + this.x2;
                                                    }
                                                    int M36 = (int) (this.x2 + lineRight + bm.M(6.0f));
                                                    this.H2 = M36;
                                                    if (this.l4) {
                                                        this.I2 = bm.M(30.0f) + M36;
                                                    } else if (this.p4 == b2) {
                                                        this.I2 = bm.M(6.0f) + p0c.f1.getIntrinsicWidth() + M36;
                                                    }
                                                }
                                                StaticLayout staticLayout5 = this.e3;
                                                float f10 = 2.1474836E9f;
                                                if (staticLayout5 != null && (lineCount3 = staticLayout5.getLineCount()) > 0) {
                                                    float f11 = 2.1474836E9f;
                                                    for (int i52 = 0; i52 < lineCount3; i52++) {
                                                        f11 = Math.min(f11, this.e3.getLineLeft(i52));
                                                    }
                                                    this.b3 = (int) (this.b3 - f11);
                                                }
                                                StaticLayout staticLayout6 = this.h3;
                                                if (staticLayout6 != null && (lineCount2 = staticLayout6.getLineCount()) > 0) {
                                                    float f12 = 2.1474836E9f;
                                                    for (int i53 = 0; i53 < lineCount2; i53++) {
                                                        f12 = Math.min(f12, this.h3.getLineLeft(i53));
                                                    }
                                                    this.c3 = (int) (this.c3 - f12);
                                                }
                                                StaticLayout staticLayout7 = this.f3;
                                                if (staticLayout7 != null && (lineCount = staticLayout7.getLineCount()) > 0) {
                                                    for (int i54 = 0; i54 < lineCount; i54++) {
                                                        f10 = Math.min(f10, this.f3.getLineLeft(i54));
                                                    }
                                                    this.d3 = (int) (this.d3 - f10);
                                                }
                                                StaticLayout staticLayout8 = this.s3;
                                                if (staticLayout8 != null && staticLayout8.getLineCount() > 0) {
                                                    this.r3 = (int) (this.r3 - this.s3.getLineLeft(0));
                                                }
                                            } else {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineLeft = this.z2.getLineLeft(0);
                                                    double ceil3 = Math.ceil(this.z2.getLineWidth(0));
                                                    int M37 = bm.M(12.0f) + this.x2;
                                                    this.x2 = M37;
                                                    if (this.k4) {
                                                        this.x2 = bm.M(21.0f) + M37;
                                                    }
                                                    if (this.D2) {
                                                        ceil3 = Math.min(this.y2, ceil3);
                                                    }
                                                    boolean z36 = this.Z0;
                                                    if ((z36 || this.b1 || this.c1 > 0.0f) && this.p4 == b2) {
                                                        int M38 = (int) ((((this.y2 - ceil3) + this.x2) - bm.M(6.0f)) - p0c.f1.getIntrinsicWidth());
                                                        this.H2 = M38;
                                                        this.I2 = (M38 - bm.M(6.0f)) - p0c.Z0.getIntrinsicWidth();
                                                    } else if ((z36 || this.b1 || this.c1 > 0.0f) && !this.j4 && this.p4 == 0) {
                                                        boolean z37 = this.l4;
                                                        int i55 = this.x2;
                                                        int i56 = this.y2;
                                                        if (z37) {
                                                            int M39 = (int) ((((i56 - ceil3) - lineLeft) + i55) - bm.M(24.0f));
                                                            this.H2 = M39;
                                                            this.I2 = (M39 - bm.M(6.0f)) - p0c.Z0.getIntrinsicWidth();
                                                        } else {
                                                            this.H2 = (int) ((((i56 - ceil3) + i55) - bm.M(6.0f)) - p0c.Z0.getIntrinsicWidth());
                                                        }
                                                    } else if (this.j4) {
                                                        this.H2 = (int) ((((this.y2 - ceil3) + this.x2) - bm.M(6.0f)) - p0c.c1.getIntrinsicWidth());
                                                    } else if (this.l4) {
                                                        int M40 = (int) ((((this.y2 - ceil3) - lineLeft) + this.x2) - bm.M(24.0f));
                                                        this.H2 = M40;
                                                        this.I2 = (M40 - bm.M(6.0f)) - p0c.Z0.getIntrinsicWidth();
                                                    } else {
                                                        byte b5 = this.p4;
                                                        int i57 = this.x2;
                                                        int i58 = this.y2;
                                                        if (b5 != 0) {
                                                            double M41 = ((i58 - ceil3) + i57) - bm.M(6.0f);
                                                            byte b6 = this.p4;
                                                            this.H2 = (int) (M41 - (b6 != 1 ? b6 != b2 ? p0c.e1 : p0c.f1 : p0c.d1).getIntrinsicWidth());
                                                        } else {
                                                            this.H2 = (int) ((((i58 - ceil3) + i57) - bm.M(6.0f)) - p0c.Z0.getIntrinsicWidth());
                                                        }
                                                    }
                                                    if (lineLeft == 0.0f) {
                                                        double d3 = this.y2;
                                                        if (ceil3 < d3) {
                                                            this.x2 = (int) ((d3 - ceil3) + this.x2);
                                                        }
                                                    }
                                                }
                                                StaticLayout staticLayout9 = this.e3;
                                                int i59 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                if (staticLayout9 != null && (lineCount6 = staticLayout9.getLineCount()) > 0) {
                                                    int i60 = Integer.MAX_VALUE;
                                                    int i61 = 0;
                                                    while (true) {
                                                        if (i61 >= lineCount6) {
                                                            break;
                                                        }
                                                        if (this.e3.getLineLeft(i61) != 0.0f) {
                                                            i60 = 0;
                                                            break;
                                                        } else {
                                                            i60 = Math.min(i60, (int) (max - Math.ceil(this.e3.getLineWidth(i61))));
                                                            i61++;
                                                        }
                                                    }
                                                    if (i60 != Integer.MAX_VALUE) {
                                                        this.b3 += i60;
                                                    }
                                                }
                                                StaticLayout staticLayout10 = this.f3;
                                                if (staticLayout10 != null && (lineCount5 = staticLayout10.getLineCount()) > 0) {
                                                    int i62 = Integer.MAX_VALUE;
                                                    int i63 = 0;
                                                    while (true) {
                                                        if (i63 >= lineCount5) {
                                                            break;
                                                        }
                                                        if (this.f3.getLineLeft(i63) != 0.0f) {
                                                            i62 = 0;
                                                            break;
                                                        } else {
                                                            i62 = Math.min(i62, (int) (max - Math.ceil(this.f3.getLineWidth(i63))));
                                                            i63++;
                                                        }
                                                    }
                                                    if (i62 != Integer.MAX_VALUE) {
                                                        this.d3 += i62;
                                                    }
                                                }
                                                StaticLayout staticLayout11 = this.s3;
                                                if (staticLayout11 != null && staticLayout11.getLineCount() > 0 && this.s3.getLineLeft(0) == 0.0f) {
                                                    double ceil4 = Math.ceil(this.s3.getLineWidth(0));
                                                    double d4 = max;
                                                    if (ceil4 < d4) {
                                                        this.r3 = (int) ((d4 - ceil4) + this.r3);
                                                    }
                                                }
                                                StaticLayout staticLayout12 = this.h3;
                                                if (staticLayout12 != null && (lineCount4 = staticLayout12.getLineCount()) > 0) {
                                                    for (int i64 = 0; i64 < lineCount4; i64++) {
                                                        i59 = (int) Math.min(i59, this.h3.getWidth() - this.h3.getLineRight(i64));
                                                    }
                                                    this.c3 += i59;
                                                }
                                            }
                                            staticLayout2 = this.f3;
                                            if (staticLayout2 != null && this.j2 >= 0 && staticLayout2.getText().length() > 0) {
                                                if (i7 >= 0 || (i15 = i7 + 1) >= this.f3.getText().length()) {
                                                    primaryHorizontal = this.f3.getPrimaryHorizontal(0);
                                                    primaryHorizontal2 = this.f3.getPrimaryHorizontal(1);
                                                } else {
                                                    primaryHorizontal = this.f3.getPrimaryHorizontal(i7);
                                                    primaryHorizontal2 = this.f3.getPrimaryHorizontal(i15);
                                                }
                                                int i65 = this.d3;
                                                if (primaryHorizontal >= primaryHorizontal2) {
                                                    this.C4 = (int) (i65 + primaryHorizontal);
                                                } else {
                                                    this.C4 = (int) (i65 + primaryHorizontal2 + bm.M(3.0f));
                                                }
                                            }
                                            k0();
                                        }
                                        str17 = wi6.L0(2131754121);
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
                                fc7Var4 = this.f1;
                                if (fc7Var4 != null) {
                                }
                                this.Q2 = false;
                                this.R2 = false;
                                this.S2 = fc7Var4 == null && fc7Var4.x4() && this.H0 == znc.h(this.F0).e();
                                z7 = false;
                                this.G3 = false;
                                this.b4 = false;
                                this.c4 = false;
                                this.d4 = false;
                                this.t3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.P2 = z7;
                                u1 = pk7.u1(this.F0);
                                if (this.j1 == 0) {
                                    this.z3 = true;
                                    this.P2 = true;
                                    i8 = u1.v2;
                                    if (i8 != 0) {
                                    }
                                }
                                str16 = str13;
                                str17 = this.L0;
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
                    if (bf2.T(this.g2)) {
                        TLRPC.Chat chat11 = this.g2;
                        if (!chat11.megagroup) {
                            if (!chat11.creator) {
                                TLRPC.TL_chatAdminRights tL_chatAdminRights = chat11.admin_rights;
                                if (tL_chatAdminRights != null) {
                                }
                                this.l2 = null;
                                this.k2 = false;
                                str2 = "d ";
                                if (!W()) {
                                }
                                if (!this.x0) {
                                    this.y0 = true;
                                    SpannableStringBuilder spannableStringBuilder112 = new SpannableStringBuilder(charSequence6);
                                    spannableStringBuilder112.insert(0, (CharSequence) str2);
                                    gp2 gp2Var32 = new gp2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    gp2Var32.I = 1.25f;
                                    gp2Var32.J = 1.25f;
                                    gp2Var32.H = 0.9f;
                                    gp2Var32.x = 0.9f;
                                    spannableStringBuilder112.setSpan(gp2Var32, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.f1.k.action).message;
                                    if (tL_textWithEntities != null) {
                                        this.a0 = p0c.C0[this.E0 ? 1 : 0];
                                    }
                                    charSequence6 = spannableStringBuilder112;
                                }
                                if (TextUtils.isEmpty(this.I0)) {
                                }
                                str13 = "";
                                fc7Var4 = this.f1;
                                if (fc7Var4 != null) {
                                }
                                this.Q2 = false;
                                this.R2 = false;
                                this.S2 = fc7Var4 == null && fc7Var4.x4() && this.H0 == znc.h(this.F0).e();
                                z7 = false;
                                this.G3 = false;
                                this.b4 = false;
                                this.c4 = false;
                                this.d4 = false;
                                this.t3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.P2 = z7;
                                u1 = pk7.u1(this.F0);
                                if (this.j1 == 0) {
                                }
                                str16 = str13;
                                str17 = this.L0;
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
                    chat = this.g2;
                    if (chat != null) {
                        if (chat.left) {
                        }
                        this.l2 = null;
                        this.k2 = false;
                        str2 = "d ";
                        if (!W()) {
                        }
                        if (!this.x0) {
                        }
                        if (TextUtils.isEmpty(this.I0)) {
                        }
                        str13 = "";
                        fc7Var4 = this.f1;
                        if (fc7Var4 != null) {
                        }
                        this.Q2 = false;
                        this.R2 = false;
                        this.S2 = fc7Var4 == null && fc7Var4.x4() && this.H0 == znc.h(this.F0).e();
                        z7 = false;
                        this.G3 = false;
                        this.b4 = false;
                        this.c4 = false;
                        this.d4 = false;
                        this.t3 = false;
                        str14 = str3;
                        str15 = str14;
                        this.P2 = z7;
                        u1 = pk7.u1(this.F0);
                        if (this.j1 == 0) {
                        }
                        str16 = str13;
                        str17 = this.L0;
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
                    if (bf2.c0(chat)) {
                    }
                    str2 = "d ";
                    if (!W()) {
                    }
                    if (!this.x0) {
                    }
                    if (TextUtils.isEmpty(this.I0)) {
                    }
                    str13 = "";
                    fc7Var4 = this.f1;
                    if (fc7Var4 != null) {
                    }
                    this.Q2 = false;
                    this.R2 = false;
                    this.S2 = fc7Var4 == null && fc7Var4.x4() && this.H0 == znc.h(this.F0).e();
                    z7 = false;
                    this.G3 = false;
                    this.b4 = false;
                    this.c4 = false;
                    this.d4 = false;
                    this.t3 = false;
                    str14 = str3;
                    str15 = str14;
                    this.P2 = z7;
                    u1 = pk7.u1(this.F0);
                    if (this.j1 == 0) {
                    }
                    str16 = str13;
                    str17 = this.L0;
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
                draftMessage = this.l2;
                if (draftMessage != null) {
                    if (i2 > draftMessage.date) {
                    }
                }
                if (bf2.T(this.g2)) {
                }
                chat = this.g2;
                if (chat != null) {
                }
                if (bf2.c0(chat)) {
                }
                str2 = "d ";
                if (!W()) {
                }
                if (!this.x0) {
                }
                if (TextUtils.isEmpty(this.I0)) {
                }
                str13 = "";
                fc7Var4 = this.f1;
                if (fc7Var4 != null) {
                }
                this.Q2 = false;
                this.R2 = false;
                this.S2 = fc7Var4 == null && fc7Var4.x4() && this.H0 == znc.h(this.F0).e();
                z7 = false;
                this.G3 = false;
                this.b4 = false;
                this.c4 = false;
                this.d4 = false;
                this.t3 = false;
                str14 = str3;
                str15 = str14;
                this.P2 = z7;
                u1 = pk7.u1(this.F0);
                if (this.j1 == 0) {
                }
                str16 = str13;
                str17 = this.L0;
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
            i2 = this.R0;
            if (i2 == 0) {
                i2 = fc7Var6.k.date;
            }
            if (!this.P) {
            }
            if (!this.k2) {
            }
            draftMessage = this.l2;
            if (draftMessage != null) {
            }
            if (bf2.T(this.g2)) {
            }
            chat = this.g2;
            if (chat != null) {
            }
            if (bf2.c0(chat)) {
            }
            str2 = "d ";
            if (!W()) {
            }
            if (!this.x0) {
            }
            if (TextUtils.isEmpty(this.I0)) {
            }
            str13 = "";
            fc7Var4 = this.f1;
            if (fc7Var4 != null) {
            }
            this.Q2 = false;
            this.R2 = false;
            this.S2 = fc7Var4 == null && fc7Var4.x4() && this.H0 == znc.h(this.F0).e();
            z7 = false;
            this.G3 = false;
            this.b4 = false;
            this.c4 = false;
            this.d4 = false;
            this.t3 = false;
            str14 = str3;
            str15 = str14;
            this.P2 = z7;
            u1 = pk7.u1(this.F0);
            if (this.j1 == 0) {
            }
            str16 = str13;
            str17 = this.L0;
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
        if (K()) {
        }
        if (wi6.a0) {
        }
        if (this.G2) {
        }
        if (this.S2) {
        }
        if (this.Z0) {
        }
        if (!this.l4) {
        }
        if (z11) {
        }
        if (this.k4) {
        }
        M7 = this.y2 - bm.M(12.0f);
        if (M7 < 0) {
        }
        if (charSequence18 instanceof String) {
        }
        if (this.D2) {
        }
        float f922 = M7;
        this.R = p0c.y0[this.E0 ? 1 : 0].measureText(charSequence18.toString()) > f922;
        if (!this.Q) {
        }
        CharSequence l322 = sy3.l(charSequence18, p0c.y0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
        fc7 fc7Var2222 = this.f1;
        if (fc7Var2222 == null) {
        }
        if (this.Q) {
        }
        this.B2 = (this.D2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -bm.M(f3);
        this.C2 = this.z2.isRtlCharAt(0);
        this.p3 = bn.update(0, (View) this, this.p3, this.z2);
        if (this.r2) {
        }
        f4 = 39.0f;
        f5 = 8.0f;
        f6 = 13.0f;
        M = bm.M(11.0f);
        this.q3 = bm.M(32.0f);
        this.M2 = bm.M(13.0f);
        this.u3 = bm.M(42.33f);
        this.C3 = bm.M(43.0f);
        this.M3 = bm.M(42.33f);
        this.W2 = bm.M(13.0f);
        int measuredWidth4222 = getMeasuredWidth() - bm.M(this.I + 21);
        if (wi6.a0) {
        }
        this.u0.F.set(M2, M, bm.M(56.0f) + M2, bm.M(56.0f) + M);
        i11 = 0;
        while (true) {
            imageReceiverArr = this.V1;
            if (i11 < imageReceiverArr.length) {
            }
            imageReceiverArr[i11].g0(((this.L4 + 2) * i11) + M3, ((bm.M(31.0f) + M) + (this.Q ? bm.M(20.0f) : 0)) - ((this.r2 || hqa.m1 || (xcdVar = this.t0) == null || xcdVar.i()) ? 0 : bm.M(9.0f)), bm.M(18.0f), bm.M(18.0f));
            i11++;
        }
        i12 = measuredWidth4222;
        i13 = M;
        if (wi6.a0) {
        }
        if (this.Q) {
        }
        if (!this.r2) {
            this.M2 -= bm.M(6.0f);
            this.W2 -= bm.M(6.0f);
            if (getIsPinned()) {
            }
            if (this.t3) {
            }
            if (this.t3) {
            }
            this.H3 = z12;
            if (z12) {
            }
            if (z18) {
            }
            max = Math.max(bm.M(12.0f), i12);
            this.g3 = bm.M((!this.r2 || hqa.m1) ? 58.0f : 62.0f);
            if (!this.r2) {
                this.g3 -= bm.M(!W() ? 10.0f : 12.0f);
                W = W();
                boolean z27222 = this.r2;
                if (!W) {
                }
                if (this.Q) {
                }
                this.n3 = bn.update(0, (View) this, this.n3, this.s3);
                if (TextUtils.isEmpty(str19)) {
                }
                this.o3 = bn.update(0, (View) this, this.o3, this.h3);
                if (!TextUtils.isEmpty(charSequence17)) {
                }
                if (charSequence19 instanceof Spannable) {
                }
                if (this.r2) {
                }
                this.a0 = p0c.C0[this.E0 ? 1 : 0];
                charSequence23 = charSequence20;
                charSequence24 = null;
                Layout.Alignment alignment2222 = Layout.Alignment.ALIGN_NORMAL;
                if (this.r2) {
                }
                if (this.R1 > 0) {
                    max += bm.M(5.0f);
                }
                int i232222 = max;
                TextPaint textPaint62222 = this.a0;
                float M92222 = bm.M(1.0f);
                TextUtils.TruncateAt truncateAt2222 = TextUtils.TruncateAt.END;
                this.e3 = gcb.b(charSequence23, textPaint62222, i232222, M92222, i232222, charSequence24 == null ? 1 : 2);
                max = i232222;
                this.i3.addAll(this.j3);
                this.j3.clear();
                b2 = 3;
                d1b.b(this, this.e3, -2, -2, this.i3, this.j3);
                this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                z13 = wi6.a0;
                StaticLayout staticLayout4222222 = this.z2;
                if (z13) {
                }
                staticLayout2 = this.f3;
                if (staticLayout2 != null) {
                    if (i7 >= 0) {
                    }
                    primaryHorizontal = this.f3.getPrimaryHorizontal(0);
                    primaryHorizontal2 = this.f3.getPrimaryHorizontal(1);
                    int i652 = this.d3;
                    if (primaryHorizontal >= primaryHorizontal2) {
                    }
                }
                k0();
            }
            this.g3 -= bm.M(!W() ? 10.0f : 12.0f);
            W = W();
            boolean z272222 = this.r2;
            if (!W) {
            }
            if (this.Q) {
            }
            this.n3 = bn.update(0, (View) this, this.n3, this.s3);
            if (TextUtils.isEmpty(str19)) {
            }
            this.o3 = bn.update(0, (View) this, this.o3, this.h3);
            if (!TextUtils.isEmpty(charSequence17)) {
            }
            if (charSequence19 instanceof Spannable) {
            }
            if (this.r2) {
            }
            this.a0 = p0c.C0[this.E0 ? 1 : 0];
            charSequence23 = charSequence20;
            charSequence24 = null;
            Layout.Alignment alignment22222 = Layout.Alignment.ALIGN_NORMAL;
            if (this.r2) {
            }
            if (this.R1 > 0) {
            }
            int i2322222 = max;
            TextPaint textPaint622222 = this.a0;
            float M922222 = bm.M(1.0f);
            TextUtils.TruncateAt truncateAt22222 = TextUtils.TruncateAt.END;
            this.e3 = gcb.b(charSequence23, textPaint622222, i2322222, M922222, i2322222, charSequence24 == null ? 1 : 2);
            max = i2322222;
            this.i3.addAll(this.j3);
            this.j3.clear();
            b2 = 3;
            d1b.b(this, this.e3, -2, -2, this.i3, this.j3);
            this.m3 = bn.update(0, (View) this, this.m3, this.e3);
            z13 = wi6.a0;
            StaticLayout staticLayout42222222 = this.z2;
            if (z13) {
            }
            staticLayout2 = this.f3;
            if (staticLayout2 != null) {
            }
            k0();
        }
        this.M2 -= bm.M(6.0f);
        this.W2 -= bm.M(6.0f);
        if (getIsPinned()) {
        }
        if (this.t3) {
        }
        if (this.t3) {
        }
        this.H3 = z12;
        if (z12) {
        }
        if (z18) {
        }
        max = Math.max(bm.M(12.0f), i12);
        this.g3 = bm.M((!this.r2 || hqa.m1) ? 58.0f : 62.0f);
        if (!this.r2) {
        }
        this.g3 -= bm.M(!W() ? 10.0f : 12.0f);
        W = W();
        boolean z2722222 = this.r2;
        if (!W) {
        }
        if (this.Q) {
        }
        this.n3 = bn.update(0, (View) this, this.n3, this.s3);
        if (TextUtils.isEmpty(str19)) {
        }
        this.o3 = bn.update(0, (View) this, this.o3, this.h3);
        if (!TextUtils.isEmpty(charSequence17)) {
        }
        if (charSequence19 instanceof Spannable) {
        }
        if (this.r2) {
        }
        this.a0 = p0c.C0[this.E0 ? 1 : 0];
        charSequence23 = charSequence20;
        charSequence24 = null;
        Layout.Alignment alignment222222 = Layout.Alignment.ALIGN_NORMAL;
        if (this.r2) {
        }
        if (this.R1 > 0) {
        }
        int i23222222 = max;
        TextPaint textPaint6222222 = this.a0;
        float M9222222 = bm.M(1.0f);
        TextUtils.TruncateAt truncateAt222222 = TextUtils.TruncateAt.END;
        this.e3 = gcb.b(charSequence23, textPaint6222222, i23222222, M9222222, i23222222, charSequence24 == null ? 1 : 2);
        max = i23222222;
        this.i3.addAll(this.j3);
        this.j3.clear();
        b2 = 3;
        d1b.b(this, this.e3, -2, -2, this.i3, this.j3);
        this.m3 = bn.update(0, (View) this, this.m3, this.e3);
        z13 = wi6.a0;
        StaticLayout staticLayout422222222 = this.z2;
        if (z13) {
        }
        staticLayout2 = this.f3;
        if (staticLayout2 != null) {
        }
        k0();
    }

    public final void z() {
        TLRPC.Message message;
        fc7 fc7Var = this.f1;
        if (fc7Var == null || (message = fc7Var.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && this.X0) {
            hh2 e = hh2.e(this.F0);
            long j = this.H0;
            TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
            e.q(j, w1c.c(chatTheme), chatTheme, false);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (qob.x1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public ii3(Context context, boolean z) {
        this(null, context, z, znc.t0, null);
    }
}
