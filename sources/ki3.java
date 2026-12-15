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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class ki3 extends rg0 implements hgb, xxb {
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
    public dm0 D0;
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
    public final e61 F1;
    public Paint F2;
    public float F3;
    public int F4;
    public wna G;
    public fi3 G0;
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
    public vub I1;
    public int I2;
    public int I3;
    public final hi3 I4;
    public byte J;
    public int J0;
    public boolean J1;
    public int J2;
    public LayerDrawable J3;
    public final ayb J4;
    public byte K;
    public long K0;
    public bi3 K1;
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
    public ji3 N4;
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
    public eb9 Q1;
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
    public final on0 S3;
    public vt8 S4;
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
    public vg8 Z1;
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
    public nc1 c0;
    public float c1;
    public float c2;
    public int c3;
    public boolean c4;
    public gi3 d0;
    public boolean d1;
    public final ei3 d2;
    public int d3;
    public boolean d4;
    public boolean e;
    public boolean e0;
    public boolean e1;
    public l79 e2;
    public StaticLayout e3;
    public int e4;
    public final boolean f;
    public boolean f0;
    public bb7 f1;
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
    public b3c n0;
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
    public eb9 r;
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
    public q9d t0;
    public float t1;
    public boolean t2;
    public boolean t3;
    private Path t4;
    public final ci3 u0;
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
    public dza w0;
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
    public eb9 y1;
    public int y2;
    public boolean y3;
    public float y4;
    public boolean z0;
    public boolean z1;
    public StaticLayout z2;
    public boolean z3;
    public boolean z4;

    /* JADX WARN: Multi-variable type inference failed */
    public ki3(om3 om3Var, Context context, boolean z, int i, ayb aybVar) {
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
        ci3 ci3Var = new ci3(this);
        this.u0 = ci3Var;
        this.z0 = true;
        this.C0 = 0.0f;
        this.d1 = false;
        this.e1 = false;
        this.F1 = new e61(this);
        this.G1 = new Paint(1);
        this.H1 = new RectF();
        this.L1 = false;
        this.U1 = new boolean[3];
        this.V1 = new ImageReceiver[3];
        this.W1 = new boolean[3];
        this.X1 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Y1 = imageReceiver;
        this.a2 = new ad0((ayb) null);
        this.d2 = new ei3(0 == true ? 1 : 0);
        f73 f73Var = f73.h;
        this.m2 = new gn(this, 0L, 350L, f73Var);
        this.o2 = new gn(this, 0L, 350L, f73Var);
        this.i3 = new Stack();
        this.j3 = new ArrayList();
        this.k3 = new Stack();
        this.l3 = new ArrayList();
        this.L3 = true;
        this.S3 = new on0(320L, this, f73Var);
        this.V3 = 1.0f;
        this.W3 = 1.0f;
        this.r4 = new RectF();
        this.x4 = -1;
        this.H4 = -1;
        this.I4 = new hi3(this);
        ci3Var.I = true;
        this.J4 = aybVar;
        this.D4 = om3Var;
        eyb.P(context);
        this.y = false;
        this.E = false;
        imageReceiver.q0(bm.M(26.0f));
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
                this.Y1.A1 = true;
                return;
            }
            imageReceiverArr[i2] = new ImageReceiver(this);
            ImageReceiver imageReceiver2 = this.V1[i2];
            imageReceiver2.y = true;
            imageReceiver2.q0(bm.M(2.0f));
            this.V1[i2].A1 = true;
            i2++;
        }
    }

    public static SpannableStringBuilder P(int i, CharSequence charSequence, CharSequence charSequence2) {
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

    private bb7 getCaptionMessage() {
        if (this.g1 == null) {
            bb7 bb7Var = this.f1;
            if (bb7Var == null || (bb7Var.z == null && !bb7.A2(bb7Var.k))) {
                return null;
            }
            return this.f1;
        }
        int i = 0;
        bb7 bb7Var2 = null;
        for (int i2 = 0; i2 < this.g1.size(); i2++) {
            bb7 bb7Var3 = (bb7) this.g1.get(i2);
            if (bb7Var3 != null && (bb7Var3.z != null || bb7.A2(bb7Var3.k))) {
                if (!TextUtils.isEmpty(bb7Var3.z) || bb7.A2(bb7Var3.k)) {
                    i++;
                }
                bb7Var2 = bb7Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return bb7Var2;
    }

    private int getCollapsedHeight() {
        boolean z = this.r2;
        int M = bm.M((z || hoa.l1) ? this.K : this.J) + 1;
        if (this.Q) {
            M += bm.M(20.0f);
        }
        if (!T() || ((z || hoa.l1) && !X())) {
            return M;
        }
        return bm.M(X() ? this.M : this.L) + M;
    }

    private Paint getPaintReorderGradient() {
        int u0 = eyb.u0(eyb.X5, this.J4);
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
        return this.G3 ? U() ? eyb.G0 : eyb.H0 : eyb.F0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.N;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public static SpannableString m0() {
        SpannableString spannableString = new SpannableString("* ");
        ip2 ip2Var = new ip2(R.drawable.msg_filled_data_voice, 0);
        ip2Var.c(bm.M(20.0f));
        ip2Var.F = bm.M(13.0f);
        ip2Var.r = -bm.M(3.5f);
        spannableString.setSpan(ip2Var, 0, 1, 33);
        return spannableString;
    }

    public final void A() {
        TLRPC.Message message;
        bb7 bb7Var = this.f1;
        if (bb7Var == null || (message = bb7Var.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && this.X0) {
            hh2 e = hh2.e(this.F0);
            long j = this.H0;
            TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
            e.q(j, lzb.c(chatTheme), chatTheme, false);
        }
    }

    public final void B() {
        TLRPC.Chat chat = this.g2;
        boolean z = chat != null && chat.call_active && chat.call_not_empty;
        this.v2 = z;
        this.q1 = z ? 1.0f : 0.0f;
    }

    public final void D() {
        TLRPC.User X1;
        if (this.f2 != null && (X1 = mj7.s1(this.F0).X1(Long.valueOf(this.f2.id))) != null) {
            this.f2 = X1;
        }
        this.p1 = Y() ? 1.0f : 0.0f;
    }

    public final void F() {
        cb cbVar;
        boolean z = this.l0 > 0 && !this.v2 && !Y() && ((cbVar = this.q2) == null || !cbVar.a.q) && !this.u0.w;
        this.w2 = z;
        this.m0 = z ? 1.0f : 0.0f;
    }

    public final int G() {
        if (!X() || this.j0 || this.e) {
            return getCollapsedHeight();
        }
        int M = bm.M((this.r2 || hoa.l1) ? 86.0f : 91.0f);
        if (this.s2) {
            M++;
        }
        return T() ? bm.M(this.M) + M : M;
    }

    public final void H(int i, int i2) {
        this.y4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A4 = ofFloat;
        ofFloat.setDuration(220L);
        this.A4.setInterpolator(f73.f);
        this.w4 = i;
        this.v4 = i2;
        this.A4.addUpdateListener(new zh3(this, (byte) 2));
        this.A4.addListener(new di3(this, (byte) 2));
        this.z4 = true;
        this.A4.start();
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
    public final boolean I(Canvas canvas) {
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
        vt8 vt8Var;
        TLRPC.Chat chat = this.g2;
        boolean z6 = false;
        if (chat == null || (chat.flags2 & 2048) == 0) {
            z = false;
        } else {
            float x = this.Y1.x();
            float w = this.Y1.w();
            cb cbVar2 = this.q2;
            float progress = (cbVar2 == null || !cbVar2.a.q) ? 1.0f : 1.0f - cbVar2.getProgress();
            if (this.W4 == null) {
                this.W4 = getContext().getResources().getDrawable(R.drawable.star_small_outline).mutate();
            }
            int v0 = eyb.v0(null, eyb.X5, false);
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
            int i2 = (int) w;
            int i3 = (int) x;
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
        float d = this.m2.d(this.n2 && !z);
        float f8 = 10.0f;
        if (d > 0.0f) {
            float s = this.Y1.s() + bm.M(18.0f);
            float r = this.Y1.r() + bm.M(18.0f);
            canvas.save();
            eyb.q0.setColor(eyb.u0(eyb.X5, this.J4));
            canvas.drawCircle(r, s, bm.M(11.33f) * d, eyb.q0);
            vt8 vt8Var2 = this.S4;
            if (vt8Var2 == null) {
                vt8 vt8Var3 = new vt8(eyb.uk, eyb.vk, -1, -1, this.J4);
                this.S4 = vt8Var3;
                vt8Var = vt8Var3;
            } else {
                vt8Var = vt8Var2;
            }
            vt8Var.d((int) (r - bm.M(10.0f)), 0.0f, (int) (s - bm.M(10.0f)), (int) (bm.M(10.0f) + r), 0.0f, (int) (bm.M(10.0f) + s));
            canvas.drawCircle(r, s, bm.M(10.0f) * d, this.S4.f);
            if (this.T4 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.T4 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.T4.setBounds((int) (r - (((r4.getIntrinsicWidth() / 2.0f) * 0.875f) * d)), (int) (s - (((this.T4.getIntrinsicHeight() / 2.0f) * 0.875f) * d)), (int) (((this.T4.getIntrinsicWidth() / 2.0f) * 0.875f * d) + r), (int) (((this.T4.getIntrinsicHeight() / 2.0f) * 0.875f * d) + s));
            this.T4.setAlpha((int) (d * 255.0f));
            this.T4.draw(canvas);
            canvas.restore();
            return false;
        }
        if (!this.N0 || this.J0 != 0 || z) {
            return false;
        }
        boolean z7 = (this.l0 <= 0 || Y() || this.v2 || this.u0.w) ? false : true;
        this.w2 = z7;
        if (this.i0 != 1.0f && (z7 || this.m0 > 0.0f)) {
            b3c b3cVar = this.n0;
            if (b3cVar != null) {
                int i6 = b3cVar.f;
                int i7 = this.l0;
                if (i6 != i7) {
                }
                if (this.o0 == null) {
                    this.o0 = new Paint(1);
                    Paint paint = new Paint(1);
                    this.p0 = paint;
                    paint.setColor(838860800);
                }
                int x2 = (int) (this.Y1.x() - bm.M(9.0f));
                boolean z8 = ii6.a0;
                ci3 ci3Var = this.u0;
                int M14 = (int) (!z8 ? ci3Var.F.left + bm.M(9.0f) : ci3Var.F.right - bm.M(9.0f));
                this.n0.setBounds(0, 0, bm.M(22.0f), bm.M(22.0f));
                this.n0.b(this.l0);
                imageReceiver = this.Y1;
                drawable = imageReceiver.b0;
                if (drawable != null || (bitmapShader2 = imageReceiver.c0) == null) {
                    drawable2 = imageReceiver.n0;
                    if (drawable2 != null || (bitmapShader = imageReceiver.d0) == null) {
                        this.o0.setShader(null);
                        if (this.Y1.n() == null && !this.Y1.n().isRecycled()) {
                            this.o0.setColor(bm.J0(this.Y1.n()));
                        } else if (this.Y1.t() instanceof snc) {
                            Paint paint2 = this.o0;
                            ad0 ad0Var = this.a2;
                            boolean z9 = ad0Var.g;
                            int i8 = ad0Var.e;
                            if (z9) {
                                cyb i9 = eyb.I.i(false);
                                i8 = eyb.y(eyb.I, i9 != null ? i9.c : 0, i8);
                            }
                            paint2.setColor(i8);
                        } else {
                            this.o0.setColor(((snc) this.Y1.t()).a.a());
                        }
                        canvas.save();
                        float f9 = (1.0f - this.i0) * this.m0;
                        cbVar = this.q2;
                        if (cbVar != null) {
                            f9 *= 1.0f - cbVar.getProgress();
                        }
                        float f10 = M14;
                        float f11 = x2;
                        canvas.scale(f9, f9, f10, f11);
                        canvas.drawCircle(f10, f11, bm.O(11.0f), this.o0);
                        canvas.drawCircle(f10, f11, bm.O(11.0f), this.p0);
                        canvas.save();
                        canvas.translate(f10 - bm.O(11.0f), f11 - bm.O(11.0f));
                        this.n0.draw(canvas);
                        canvas.restore();
                        canvas.restore();
                    } else {
                        imageReceiver.j(null, drawable2, sv7.d4, bitmapShader, 0, 0, 0, null);
                    }
                } else {
                    imageReceiver.j(null, drawable, sv7.d4, bitmapShader2, 0, 0, 0, null);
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
                float f112 = x2;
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
            b3c b3cVar2 = new b3c(a.b, null);
            b3cVar2.m = true;
            b3cVar2.b(i10);
            this.n0 = b3cVar2;
            if (this.o0 == null) {
            }
            int x22 = (int) (this.Y1.x() - bm.M(9.0f));
            boolean z82 = ii6.a0;
            ci3 ci3Var2 = this.u0;
            int M142 = (int) (!z82 ? ci3Var2.F.left + bm.M(9.0f) : ci3Var2.F.right - bm.M(9.0f));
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
            if (this.Y1.n() == null) {
            }
            if (this.Y1.t() instanceof snc) {
            }
            canvas.save();
            float f922 = (1.0f - this.i0) * this.m0;
            cbVar = this.q2;
            if (cbVar != null) {
            }
            float f1022 = M142;
            float f1122 = x22;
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
        if (user == null || mj7.K2(user) || this.f2.bot) {
            TLRPC.Chat chat2 = this.g2;
            if (chat2 != null) {
                boolean z10 = chat2.call_active && chat2.call_not_empty;
                this.v2 = z10;
                if ((z10 || this.q1 != 0.0f) && this.i0 < 1.0f) {
                    cb cbVar3 = this.q2;
                    float progress2 = (cbVar3 == null || !cbVar3.a.q) ? 1.0f : 1.0f - cbVar3.getProgress();
                    int M15 = (int) (this.u0.F.bottom - bm.M((this.r2 || hoa.l1) ? 6.0f : 8.0f));
                    boolean z11 = ii6.a0;
                    f = 0.10666667f;
                    ci3 ci3Var3 = this.u0;
                    if (z11) {
                        float f12 = ci3Var3.F.left;
                        if (!this.r2 && !hoa.l1) {
                            f8 = 6.0f;
                        }
                        M = f12 + bm.M(f8);
                    } else {
                        float f13 = ci3Var3.F.right;
                        if (!this.r2 && !hoa.l1) {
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
                    Paint paint3 = eyb.q0;
                    int i12 = eyb.X5;
                    paint3.setColor(eyb.u0(i12, this.J4));
                    float f15 = i11;
                    float f16 = M15;
                    canvas.drawCircle(f15, f16, bm.M(11.0f) * this.q1 * progress2, eyb.q0);
                    eyb.q0.setColor(eyb.u0(eyb.N8, this.J4));
                    canvas.drawCircle(f15, f16, bm.M(9.0f) * this.q1 * progress2, eyb.q0);
                    eyb.q0.setColor(eyb.u0(i12, this.J4));
                    if (!ze6.e(360928)) {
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
                                canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), eyb.q0);
                                float f18 = f16 - f6;
                                float f19 = f16 + f6;
                                this.r4.set(i11 - bm.M(5.0f), f18, i11 - bm.M(3.0f), f19);
                                canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), eyb.q0);
                                this.r4.set(bm.M(3.0f) + i11, f18, bm.M(5.0f) + i11, f19);
                                canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), eyb.q0);
                                if (this.q1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.restore();
                                }
                                if (ze6.e(i)) {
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
                            canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), eyb.q0);
                            float f182 = f16 - f6;
                            float f192 = f16 + f6;
                            this.r4.set(i11 - bm.M(5.0f), f182, i11 - bm.M(3.0f), f192);
                            canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), eyb.q0);
                            this.r4.set(bm.M(3.0f) + i11, f182, bm.M(5.0f) + i11, f192);
                            canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), eyb.q0);
                            if (this.q1 >= 1.0f) {
                            }
                            canvas.restore();
                            if (ze6.e(i)) {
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
                        canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), eyb.q0);
                        float f1822 = f16 - f6;
                        float f1922 = f16 + f6;
                        this.r4.set(i11 - bm.M(5.0f), f1822, i11 - bm.M(3.0f), f1922);
                        canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), eyb.q0);
                        this.r4.set(bm.M(3.0f) + i11, f1822, bm.M(5.0f) + i11, f1922);
                        canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), eyb.q0);
                        if (this.q1 >= 1.0f) {
                        }
                        canvas.restore();
                        if (ze6.e(i)) {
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
                    canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), eyb.q0);
                    float f18222 = f16 - f6;
                    float f19222 = f16 + f6;
                    this.r4.set(i11 - bm.M(5.0f), f18222, i11 - bm.M(3.0f), f19222);
                    canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), eyb.q0);
                    this.r4.set(bm.M(3.0f) + i11, f18222, bm.M(5.0f) + i11, f19222);
                    canvas.drawRoundRect(this.r4, bm.M(1.0f), bm.M(1.0f), eyb.q0);
                    if (this.q1 >= 1.0f) {
                    }
                    canvas.restore();
                    if (ze6.e(i)) {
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
            boolean Y = Y();
            this.B0 = Y;
            if (Y || this.p1 != 0.0f) {
                int M16 = (int) (this.u0.F.bottom - bm.M((this.r2 || hoa.l1) ? 6.0f : 8.0f));
                boolean z12 = ii6.a0;
                ci3 ci3Var4 = this.u0;
                if (z12) {
                    float f25 = ci3Var4.F.left;
                    if (!this.r2 && !hoa.l1) {
                        f8 = 6.0f;
                    }
                    M12 = f25 + bm.M(f8);
                } else {
                    float f26 = ci3Var4.F.right;
                    if (!this.r2 && !hoa.l1) {
                        f8 = 6.0f;
                    }
                    M12 = f26 - bm.M(f8);
                }
                int i15 = (int) M12;
                eyb.q0.setColor(eyb.u0(eyb.X5, this.J4));
                float f27 = i15;
                float f28 = M16;
                canvas.drawCircle(f27, f28, bm.M(7.0f) * this.p1, eyb.q0);
                eyb.q0.setColor(eyb.u0(eyb.N8, this.J4));
                canvas.drawCircle(f27, f28, bm.M(5.0f) * this.p1, eyb.q0);
                float f29 = this.p1;
                if (Y) {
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

    public final void J(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        if (f != 0.0f || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                rg0.r(this.V2, this.W2, eyb.U0);
                if (f != 1.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, eyb.U0.getBounds().centerX(), eyb.T0.getBounds().centerY());
                    eyb.U0.setAlpha((int) (f * 255.0f));
                }
                eyb.U0.draw(canvas);
                if (f != 1.0f) {
                    canvas.restore();
                    eyb.U0.setAlpha(sv7.d4);
                }
                invalidate();
                return;
            }
            if (z3) {
                if (!z2) {
                    rg0.r(this.U2, this.W2, eyb.Q0);
                    if (f != 1.0f) {
                        canvas.save();
                        canvas.scale(f2, f2, eyb.Q0.getBounds().centerX(), eyb.T0.getBounds().centerY());
                        eyb.Q0.setAlpha((int) (f * 255.0f));
                    }
                    eyb.Q0.draw(canvas);
                    if (f != 1.0f) {
                        canvas.restore();
                        eyb.Q0.setAlpha(sv7.d4);
                        return;
                    }
                    return;
                }
                rg0.r(this.X2, this.W2, eyb.T0);
                if (z4) {
                    canvas.save();
                    canvas.scale(f2, f2, eyb.T0.getBounds().centerX(), eyb.T0.getBounds().centerY());
                    eyb.T0.setAlpha((int) (255.0f * f));
                } else if (f != 0.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, eyb.T0.getBounds().centerX(), eyb.T0.getBounds().centerY());
                    int i = (int) (255.0f * f);
                    eyb.T0.setAlpha(i);
                    eyb.S0.setAlpha(i);
                }
                eyb.T0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    canvas.save();
                    canvas.translate((1.0f - f) * bm.M(4.0f), 0.0f);
                }
                rg0.r(this.T2, this.W2, eyb.S0);
                eyb.S0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    eyb.T0.setAlpha(sv7.d4);
                } else if (f != 0.0f) {
                    canvas.restore();
                    eyb.T0.setAlpha(sv7.d4);
                    eyb.S0.setAlpha(sv7.d4);
                }
            }
        }
    }

    public final void K(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
        float f2;
        Paint paint;
        boolean z3;
        RectF rectF;
        RectF rectF2;
        boolean z4 = X() || W();
        if (!(this.G3 && this.L3) && this.V3 == 1.0f) {
            return;
        }
        float f3 = (this.S0 != 0 || this.T0) ? this.V3 : 1.0f - this.V3;
        int i4 = sv7.d4;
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
            this.T.setColor(hp2.f(Color.alpha(r14) / 255.0f, eyb.v0(null, eyb.X5, false), hp2.o(eyb.v0(null, eyb.m9, false), sv7.d4)));
        } else {
            f2 = 1.0f;
        }
        if (this.P && this.N.read_inbox_max_id == 0) {
            paint = this.S;
            if (paint == null) {
                paint = new Paint();
                this.S = paint;
            }
            int u0 = eyb.u0(z ? eyb.Nk : eyb.Mk, this.J4);
            paint.setColor(u0);
            eyb.J0.setColor(u0);
            i4 = z ? 30 : 40;
            z3 = true;
        } else {
            paint = (z || this.J0 != 0) ? eyb.v0 : eyb.t0;
            z3 = false;
        }
        StaticLayout staticLayout = this.Y3;
        RectF rectF3 = this.r4;
        if (staticLayout == null || this.S0 == 0) {
            if (this.S0 != 0) {
                staticLayout = this.X3;
            }
            paint.setAlpha((int) ((f2 - this.x3) * i4));
            eyb.J0.setAlpha((int) ((f2 - this.x3) * 255.0f));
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
                    o5e.a(path, this.u4, bm.M(10.33f));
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
            eyb.J0.setAlpha((int) ((f2 - this.x3) * 255.0f));
            float f5 = f3 * 2.0f;
            float f6 = f5 > f2 ? f2 : f5;
            float f7 = f2 - f6;
            float f8 = (i3 * f7) + (i2 * f6);
            float f9 = i;
            rectF3.set(f8, f9, (this.P3 * f7) + (this.O3 * f6) + f8 + bm.M(12.666f), bm.M(20.666f) + i);
            float interpolation = ((f3 <= 0.5f ? f73.g.getInterpolation(f5) : f73.i.getInterpolation(f2 - ((f3 - 0.5f) * 2.0f))) * 0.1f) + f2;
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
                    o5e.a(path2, this.u4, bm.M(10.33f));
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
            int alpha = eyb.J0.getAlpha();
            float f11 = alpha;
            eyb.J0.setAlpha((int) (f11 * f6));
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
                eyb.J0.setAlpha((int) (f11 * f7));
                canvas.save();
                canvas.translate(bm.O(6.333f) + f8, bm.O(3.0f) + ((this.R3 ? -bm.M(17.0f) : bm.M(17.0f)) * f6) + f9);
                this.Y3.draw(canvas);
                canvas.restore();
            }
            eyb.J0.setAlpha(alpha);
            canvas.restore();
        }
        if (z3) {
            eyb.J0.setColor(eyb.v0(null, eyb.Q8, false));
        }
    }

    public boolean L() {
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
    public final CharSequence M() {
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.User X1;
        String M02;
        int i = this.F0;
        mj7 s1 = mj7.s1(i);
        ArrayList W0 = s1.W0(this.J0);
        this.M0 = W0.size();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = W0.size();
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i2);
            if (!s1.y2(dialog.id)) {
                boolean B = si3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = si3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        M0 = s1.M0(Long.valueOf(-j2));
                        user = null;
                        if (M0 == null) {
                            M02 = M0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M02 = tlc.z(user) ? ii6.M0(2131749049, null) : bm.V(by2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M02.length() + length;
                        spannableStringBuilder.append((CharSequence) M02);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new fic(bm.o(), eyb.u0(eyb.S8, this.J4)), length, length2, 33);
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
        if (mj7.s1(i).g0.C(true) > 0) {
            int max = Math.max(1, mj7.s1(i).g0.C(true));
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append(", ");
            }
            spannableStringBuilder.append(ii6.G(max, "Stories", new Object[0]));
        }
        return ry3.m(spannableStringBuilder, eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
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
    public final CharSequence N() {
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.User X1;
        String M02;
        mj7 s1 = mj7.s1(this.F0);
        ArrayList arrayList = (ArrayList) s1.x.f(-this.H0);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!s1.y2(dialog.id)) {
                boolean B = si3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = si3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        M0 = s1.M0(Long.valueOf(-j2));
                        user = null;
                        if (M0 == null) {
                            M02 = M0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M02 = tlc.z(user) ? ii6.M0(2131749049, null) : bm.V(by2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M02.length() + length;
                        spannableStringBuilder.append((CharSequence) M02);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new fic(bm.o(), eyb.u0(eyb.S8, this.J4)), length, length2, 33);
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
        return ry3.m(spannableStringBuilder, eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
    }

    public final CharSequence Q() {
        ji3 ji3Var = this.N4;
        if (ji3Var == null) {
            ji3Var = new ji3(this);
            this.N4 = ji3Var;
        }
        ji3Var.a(this.F0, this.f1, this.g2);
        this.N4.getClass();
        ji3 ji3Var2 = this.N4;
        this.M4 = ji3Var2.c;
        this.f0 = ji3Var2.d;
        return ji3Var2.g;
    }

    public final ColorFilter R(int i, int i2) {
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
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, ki3] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.text.Spannable, android.text.SpannableString, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.CharSequence] */
    public final SpannableStringBuilder S(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence M2;
        TLRPC.Message message;
        CharSequence charSequence2;
        String G;
        SpannableStringBuilder valueOf;
        bb7 captionMessage = getCaptionMessage();
        bb7 bb7Var = this.f1;
        CharSequence charSequence3 = bb7Var != null ? bb7Var.v : null;
        this.e0 = true;
        if (!TextUtils.isEmpty(str)) {
            return P(i, str, charSequence);
        }
        bb7 bb7Var2 = this.f1;
        TLRPC.Message message2 = bb7Var2.k;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence4 = bb7Var2.w;
            if (charSequence4 == null || ((message2.action instanceof TLRPC.TL_messageActionTopicCreate) && this.P)) {
                charSequence4 = bb7Var2.v;
            }
            if (bb7.F4(bb7Var2)) {
                valueOf = P(i, charSequence4, charSequence);
                if (this.f1.i2[0] instanceof ms4) {
                    int i2 = this.F0;
                    TLRPC.TL_forumTopic f = mj7.s1(i2).j4.f(-bb7.B0(this.f1.k), bb7.c2(i2, this.f1.k, true, false));
                    if (f != null) {
                        ((ms4) this.f1.i2[0]).b(f.icon_color);
                    }
                }
            } else {
                this.e0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence4);
            }
            if (z) {
                y(valueOf);
            }
            return valueOf;
        }
        if (captionMessage != null && (captionMessage.z != null || bb7.A2(captionMessage.k))) {
            CharSequence charSequence5 = captionMessage.z;
            String charSequence6 = charSequence5 != null ? charSequence5.toString() : captionMessage.k.message;
            String m0 = bb7.T4(captionMessage.k) ? m0() : !this.V ? "" : bb7.N4(captionMessage.k) ? "📹 " : bb7.T4(captionMessage.k) ? "🎤 " : captionMessage.K3() ? "🎧 " : bb7.T3(captionMessage.k) ? "🖼 " : "📎 ";
            if (captionMessage.s2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.c2;
                int measuredWidth = getMeasuredWidth() - bm.M(this.I + 47);
                if (this.W) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.a0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.a0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.b2) {
                    charSequence7 = bm.R(charSequence7, (String) captionMessage.a2.get(0), measuredWidth, this.a0);
                }
                return new SpannableStringBuilder(m0).append(charSequence7);
            }
            int length = charSequence6.length();
            CharSequence charSequence8 = charSequence6;
            if (length > 150) {
                charSequence8 = charSequence6.subSequence(0, sv7.f2);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.Y5();
            qy6.h(captionMessage.k.entities, charSequence8, spannableString, sv7.m4);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.a0;
                qy6.a(arrayList, spannableString, textPaint != null ? textPaint.getFontMetricsInt() : null);
            }
            CharSequence append = new SpannableStringBuilder(m0).append(bm.M2(spannableString));
            if (z) {
                append = y(append);
            }
            return P(i, append, charSequence);
        }
        bb7 bb7Var3 = this.f1;
        TLRPC.Message message4 = bb7Var3.k;
        TL_iv.RichMessage richMessage = message4.rich_message;
        ayb aybVar = this.J4;
        if (richMessage != null) {
            boolean Q2 = richMessage.blocks.size() == 1 ? bb7.Q2(this.f1.k.rich_message.blocks.get(0)) : false;
            SpannableStringBuilder P = P(i, this.f1.v, charSequence);
            if (Q2 && !X()) {
                try {
                    P.setSpan(new fs4(eyb.j9, aybVar), this.W ? charSequence.length() + 2 : 0, P.length(), 33);
                    return P;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
            return P;
        }
        if (message4.media == null || bb7Var3.H3()) {
            bb7 bb7Var4 = this.f1;
            String str2 = bb7Var4.k.message;
            if (str2 == null) {
                return new SpannableStringBuilder();
            }
            if (bb7Var4.s2()) {
                CharSequence charSequence9 = this.f1.c2;
                M2 = str2;
                if (charSequence9 != null) {
                    M2 = charSequence9;
                }
                int measuredWidth2 = getMeasuredWidth() - bm.M(this.I + 33);
                if (this.W) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth2 = (int) (measuredWidth2 - this.a0.measureText(charSequence.toString()));
                    }
                    measuredWidth2 = (int) (measuredWidth2 - this.a0.measureText(": "));
                }
                if (measuredWidth2 > 0) {
                    M2 = bm.R(M2, (String) this.f1.a2.get(0), measuredWidth2, this.a0);
                }
            } else {
                int length2 = str2.length();
                CharSequence charSequence10 = str2;
                if (length2 > 150) {
                    charSequence10 = str2.subSequence(0, sv7.f2);
                }
                M2 = bm.M2(charSequence10);
            }
            ?? spannableString2 = new SpannableString(M2);
            bb7 bb7Var5 = this.f1;
            if (bb7Var5 != null) {
                bb7Var5.Y5();
            }
            bb7 bb7Var6 = this.f1;
            Pattern pattern = qy6.U1;
            qy6.h(bb7Var6.k.entities, bb7Var6.v, spannableString2, sv7.m4);
            bb7 bb7Var7 = this.f1;
            if (bb7Var7 != null && (message = bb7Var7.k) != null) {
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                TextPaint textPaint2 = this.a0;
                qy6.a(arrayList2, spannableString2, textPaint2 != null ? textPaint2.getFontMetricsInt() : null);
            }
            if (z) {
                spannableString2 = y(spannableString2);
            }
            return P(i, spannableString2, charSequence);
        }
        this.a0 = eyb.E0[this.E0 ? 1 : 0];
        int i3 = eyb.i9;
        bb7 bb7Var8 = this.f1;
        TLRPC.MessageMedia messageMedia = bb7Var8.k.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
            if (tL_textWithEntities == null || tL_textWithEntities.entities == null) {
                charSequence2 = ri3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities.text, true);
            } else {
                SpannableString spannableString3 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                qy6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString3, -1);
                qy6.a(tL_messageMediaPoll.poll.question.entities, spannableString3, eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt());
                charSequence2 = ri3.a(R.drawable.dialog_media_poll_20, spannableString3, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
            if (tL_textWithEntities3 == null || tL_textWithEntities3.entities == null) {
                charSequence2 = ri3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities3.text, true);
            } else {
                SpannableString spannableString4 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                qy6.h(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString4, -1);
                qy6.a(tL_messageMediaToDo.todo.title.entities, spannableString4, eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt());
                charSequence2 = ri3.a(R.drawable.dialog_media_checklist_20, spannableString4, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            charSequence2 = ri3.a(R.drawable.dialog_media_game_20, messageMedia.game.title, true);
        } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            charSequence2 = messageMedia.title;
        } else if (bb7Var8.D == 14) {
            charSequence2 = o40.k("🎧 \u2068", bb7Var8.x1(true), " - ", this.f1.z1(true), "\u2069");
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
            charSequence2 = k9b.U0(ii6.a0(null, null, 2131753934, this.S1 ? size > 1 ? ii6.G(size, "Media", new Object[0]) : ii6.M0(2131753918, null) : size > 1 ? ii6.G(size, "Photos", new Object[0]) : ii6.M0(2131753933, null)));
            i3 = eyb.j9;
        } else if (this.R1 > 1) {
            boolean z2 = this.S1;
            ArrayList arrayList3 = this.g1;
            if (z2) {
                G = ii6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]);
            } else {
                G = ii6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
            }
            charSequence2 = G;
            i3 = eyb.j9;
        } else {
            charSequence2 = charSequence3.toString();
            i3 = eyb.j9;
        }
        if (charSequence2 instanceof String) {
            charSequence2 = ((String) charSequence2).replace('\n', ' ');
        }
        if (bb7.T4(this.f1.k) && TextUtils.isEmpty(this.f1.k.message)) {
            charSequence2 = new SpannableStringBuilder(m0()).append(charSequence2);
        }
        if (z) {
            charSequence2 = y(charSequence2);
        }
        SpannableStringBuilder P2 = P(i, charSequence2, charSequence);
        if (!X()) {
            try {
                P2.setSpan(new fs4(i3, aybVar), this.W ? charSequence.length() + 2 : 0, P2.length(), 33);
                return P2;
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
        return P2;
    }

    public final boolean T() {
        q9d q9dVar = this.t0;
        return (q9dVar == null || ((ArrayList) q9dVar.c).isEmpty()) ? false : true;
    }

    public final boolean U() {
        if (bf2.Y(this.g2)) {
            return !this.e1;
        }
        if (this.P) {
            return this.a1;
        }
        TLRPC.Chat chat = this.g2;
        return (chat != null && chat.forum && this.N == null) ? !this.d1 : this.Z0;
    }

    public final boolean V() {
        return this.J0 > 0;
    }

    public final boolean W() {
        return this.J0 != 0;
    }

    public boolean X() {
        TLRPC.Chat chat;
        if (V() || this.P0 || (chat = this.g2) == null) {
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

    public final boolean Y() {
        TLRPC.User user;
        if (X() || this.u0.w || (user = this.f2) == null || user.self) {
            return false;
        }
        TLRPC.UserStatus userStatus = user.status;
        int i = this.F0;
        if (userStatus != null && userStatus.expires <= 0 && mj7.s1(i).c0.containsKey(Long.valueOf(this.f2.id))) {
            return true;
        }
        TLRPC.UserStatus userStatus2 = this.f2.status;
        return userStatus2 != null && userStatus2.expires > ConnectionsManager.getInstance(i).getCurrentTime();
    }

    public final boolean Z(float f) {
        return !ii6.a0 ? f >= 0.0f && f < ((float) bm.M(60.0f)) : f >= ((float) (getMeasuredWidth() - bm.M(60.0f))) && f < ((float) getMeasuredWidth());
    }

    public final void a0(boolean z, boolean z2) {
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

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.S8));
        hashSet.add(Integer.valueOf(eyb.c9));
        hashSet.add(Integer.valueOf(eyb.a9));
        hashSet.add(Integer.valueOf(eyb.i9));
        hashSet.add(Integer.valueOf(eyb.R8));
        hashSet.add(Integer.valueOf(eyb.d9));
        hashSet.add(Integer.valueOf(eyb.j9));
        hashSet.add(Integer.valueOf(eyb.e9));
        hashSet.add(Integer.valueOf(eyb.s6));
        hashSet.add(Integer.valueOf(eyb.X5));
        hashSet.add(Integer.valueOf(eyb.e7));
        hashSet.add(Integer.valueOf(eyb.X8));
        hashSet.add(Integer.valueOf(eyb.W8));
        hashSet.add(Integer.valueOf(eyb.S5));
        hashSet.add(Integer.valueOf(eyb.m9));
        hashSet.add(Integer.valueOf(eyb.T8));
        hashSet.add(Integer.valueOf(eyb.h9));
        hashSet.add(Integer.valueOf(eyb.g9));
        hashSet.add(Integer.valueOf(eyb.f9));
        hashSet.add(Integer.valueOf(eyb.b9));
        hashSet.add(Integer.valueOf(eyb.t9));
        hashSet.add(Integer.valueOf(eyb.xi));
        hashSet.add(Integer.valueOf(eyb.Bi));
        hashSet.add(Integer.valueOf(eyb.P8));
        hashSet.add(Integer.valueOf(eyb.O8));
        hashSet.add(Integer.valueOf(eyb.uk));
        hashSet.add(Integer.valueOf(eyb.vk));
        hashSet.add(Integer.valueOf(eyb.N8));
        hashSet.add(Integer.valueOf(eyb.Nk));
        hashSet.add(Integer.valueOf(eyb.Mk));
        hashSet.add(Integer.valueOf(eyb.Q8));
    }

    public final void b0() {
        boolean z = hoa.m1;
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

    public final void c0(boolean z, boolean z2) {
        if (this.q2 == null) {
            if (!z) {
                return;
            }
            cb cbVar = new cb(this, getContext(), this.J4, (byte) 1);
            this.q2 = cbVar;
            cbVar.b(-1, eyb.X5, eyb.e7);
            this.q2.setDrawUnchecked(false);
            this.q2.setDrawBackgroundAsArc(3);
            addView(this.q2);
        }
        this.q2.a(z, z2);
        F();
    }

    public final void d0(long j, bb7 bb7Var, int i, boolean z, boolean z2) {
        if (this.H0 != j) {
            this.x4 = -1;
        }
        this.H0 = j;
        this.B4 = System.currentTimeMillis();
        this.f1 = bb7Var;
        this.u2 = z;
        this.N0 = false;
        this.R0 = i;
        if (bb7Var != null) {
            int i2 = bb7Var.k.edit_date;
        }
        this.S0 = 0;
        this.T0 = false;
        this.l1 = bb7Var != null ? bb7Var.f1() : 0;
        this.U0 = 0;
        this.V0 = 0;
        this.W0 = 0;
        this.X0 = bb7Var != null && bb7Var.H4();
        bb7 bb7Var2 = this.f1;
        if (bb7Var2 != null) {
            this.Y0 = bb7Var2.k.send_state;
        }
        i0(0, z2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.P && !this.F && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.u0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(TLRPC.Dialog dialog, int i, int i2) {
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
            l79 l79Var = this.e2;
            if (l79Var != null) {
                l79Var.H = this;
                l79Var.h();
            }
        } else {
            this.J0 = 0;
        }
        this.j1 = i;
        boolean z = i == 3;
        Runnable runnable = this.Z4;
        if (z != (runnable != null)) {
            if (z) {
                this.Z4 = sv7.f(this.F0).h(this, sv7.l3, new bi3(this, b));
            } else if (runnable != null) {
                runnable.run();
                this.Z4 = null;
            }
        }
        if (this.t0 == null) {
            q9d q9dVar = new q9d();
            q9dVar.b = new ArrayList();
            q9dVar.c = new ArrayList();
            q9dVar.d = null;
            q9dVar.a = this;
            this.t0 = q9dVar;
        }
        this.k1 = i2;
        this.l1 = 0;
        if (i0(0, false)) {
            requestLayout();
        }
        D();
        B();
        A();
        F();
    }

    public final void f0(TLRPC.TL_forumTopic tL_forumTopic, long j, bb7 bb7Var, boolean z, boolean z2) {
        l79 l79Var;
        this.N = tL_forumTopic;
        this.P = tL_forumTopic != null;
        if (this.H0 != j) {
            this.x4 = -1;
        }
        Drawable drawable = bb7Var.i2[0];
        if (drawable instanceof ms4) {
            ((ms4) drawable).b(tL_forumTopic.icon_color);
        }
        this.H0 = j;
        this.B4 = System.currentTimeMillis();
        this.f1 = bb7Var;
        this.N0 = false;
        this.g0 = z;
        this.R0 = bb7Var.k.date;
        this.T0 = false;
        this.l1 = bb7Var.f1();
        this.X0 = bb7Var.H4();
        bb7 bb7Var2 = this.f1;
        if (bb7Var2 != null) {
            this.Y0 = bb7Var2.k.send_state;
        }
        if (!z2) {
            this.x4 = -1;
        }
        if (tL_forumTopic != null) {
            this.g1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.N;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (l79Var = this.e2) != null) {
            l79Var.H = this;
            l79Var.h();
        }
        i0(0, z2);
    }

    public final void g0(int i, bb7 bb7Var) {
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = bb7Var.p0;
        TLObject tLObject = bb7Var.n0;
        if (bb7Var.z4()) {
            TL_stories.StoryItem storyItem = bb7Var.k.media.storyItem;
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
        TLRPC.PhotoSize S = xf4.S(arrayList);
        if (S == null) {
            S = xf4.x(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize x = xf4.x(arrayList, bm.a1(false), false, null, true);
        TLRPC.PhotoSize photoSize = S != x ? x : null;
        if (photoSize == null || !lt3.q(this.F0).d(bb7Var)) {
            photoSize = S;
        }
        if (S != null) {
            this.S1 = this.S1 || bb7.N4(bb7Var.k) || bb7Var.i4();
            int i2 = this.R1;
            if (i2 < 3) {
                this.R1 = i2 + 1;
                this.W1[i] = (bb7.N4(bb7Var.k) || bb7Var.i4()) && !bb7Var.u2();
                this.X1[i] = bb7Var.u2();
                int i3 = (bb7Var.D != 1 || photoSize == null) ? 0 : photoSize.size;
                String str = bb7Var.u2() ? "5_5_b" : "20_20";
                ImageReceiver[] imageReceiverArr = this.V1;
                imageReceiverArr[i].Z(tt5.f(photoSize, tLObject), str, tt5.f(S, tLObject), str, null, i3, null, bb7Var, 0);
                imageReceiverArr[i].q0(bm.M(bb7Var.i4() ? 18.0f : 2.0f));
                this.V = false;
            }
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

    public bb7 getMessage() {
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
        bb7 bb7Var;
        TLRPC.Message message2;
        TLRPC.User X1;
        bb7 bb7Var2;
        TLRPC.Message message3;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Message message4;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        TLRPC.MessageFwdHeader messageFwdHeader4;
        bb7 bb7Var3 = this.f1;
        if (bb7Var3 != null) {
            long a1 = bb7Var3.a1();
            int i = this.F0;
            long e = glc.h(i).e();
            if (!this.r0 && this.H0 == e) {
                long Q1 = this.f1.Q1();
                if (Q1 != e) {
                    if (Q1 != 2666000) {
                        TLRPC.Message message5 = this.f1.k;
                        if (message5 != null && (messageFwdHeader4 = message5.fwd_from) != null) {
                            long n = si3.n(messageFwdHeader4.saved_from_id);
                            if (n == 0) {
                                n = si3.n(this.f1.k.fwd_from.from_id);
                            }
                            if (n > 0) {
                            }
                        }
                        a1 = Q1;
                    }
                }
            }
            if (this.r0 && (message4 = this.f1.k) != null && (messageFwdHeader3 = message4.fwd_from) != null) {
                a1 = si3.n(messageFwdHeader3.saved_from_id);
                if (a1 == 0) {
                    a1 = si3.n(this.f1.k.fwd_from.from_id);
                }
            }
            if (si3.D(a1)) {
                user = mj7.s1(i).X1(Long.valueOf(a1));
                M0 = null;
            } else {
                M0 = mj7.s1(i).M0(Long.valueOf(-a1));
                user = null;
            }
            long j = this.H0;
            if (j != e) {
                if (j == 489000 && (bb7Var2 = this.f1) != null && (message3 = bb7Var2.k) != null && (messageFwdHeader2 = message3.fwd_from) != null) {
                    String str3 = messageFwdHeader2.from_name;
                    if (str3 != null) {
                        return bm.V(str3);
                    }
                    long n2 = si3.n(messageFwdHeader2.from_id);
                    if (si3.D(n2)) {
                        return tlc.r(mj7.s1(i).X1(Long.valueOf(n2)));
                    }
                    TLRPC.Chat M02 = mj7.s1(i).M0(Long.valueOf(-n2));
                    return M02 == null ? "" : M02.title;
                }
                if (this.f1.Q3() && user != null) {
                    return ii6.M0(2131750454, null);
                }
                if (!this.r0 && (bb7Var = this.f1) != null && (message2 = bb7Var.k) != null && (message2.from_id instanceof TLRPC.TL_peerUser) && (X1 = mj7.s1(i).X1(Long.valueOf(this.f1.k.from_id.user_id))) != null) {
                    return bm.V(tlc.k(X1, true).replace("\n", ""));
                }
                bb7 bb7Var4 = this.f1;
                return (bb7Var4 == null || (message = bb7Var4.k) == null || (messageFwdHeader = message.fwd_from) == null || (str2 = messageFwdHeader.from_name) == null) ? user != null ? (this.r2 || hoa.l1) ? tlc.z(user) ? ii6.M0(2131749049, null) : bm.V(by2.m(0, user.first_name, user.last_name).replace("\n", "")) : bm.V(tlc.k(user, true).replace("\n", "")) : (M0 == null || (str = M0.title) == null) ? "DELETED" : bm.V(str.replace("\n", "")) : bm.V(str2);
            }
            if (user != null) {
                return bm.V(tlc.k(user, true).replace("\n", ""));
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

    public final void h0() {
        l79 l79Var = this.e2;
        if (l79Var != null) {
            if (this.P) {
                l79Var.K = bm.M(24.0f);
                this.e2.L = bm.M(24.0f);
                this.e2.M = 0.0f;
            } else {
                ci3 ci3Var = this.u0;
                RectF rectF = ci3Var.F;
                RectF rectF2 = ci3Var.F;
                l79Var.K = rectF.centerY();
                this.e2.L = rectF2.centerX();
                this.e2.M = rectF2.width() / 2.0f;
                if (!mj7.s1(this.F0).O1().h.isEmpty()) {
                    this.e2.M -= bm.O(3.5f);
                }
                l79 l79Var2 = this.e2;
                this.Y1.q();
                l79Var2.getClass();
            }
            l79 l79Var3 = this.e2;
            if (l79Var3.E || l79Var3.I == null) {
                return;
            }
            AnimatorSet animatorSet = l79Var3.B;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                l79Var3.B.cancel();
            }
            l79Var3.E = true;
            l79Var3.F = true;
            l79Var3.D = 0.0f;
            l79Var3.I.getTranslationY();
            Typeface typeface = bm.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new j79(l79Var3, (byte) 3));
            ofFloat.setInterpolator(f73.h);
            ofFloat.setDuration(250L);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new j79(l79Var3, (byte) 4));
            f73 f73Var = f73.j;
            ofFloat2.setInterpolator(f73Var);
            ofFloat2.setDuration(150L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new j79(l79Var3, (byte) 5));
            ofFloat3.setInterpolator(f73Var);
            ofFloat3.setDuration(135L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            l79Var3.B = animatorSet2;
            animatorSet2.addListener(new a19((Object) l79Var3, (byte) 3));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3);
            animatorSet3.setStartDelay(180L);
            l79Var3.B.playTogether(ofFloat, animatorSet3);
            l79Var3.B.start();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:252:0x0526, code lost:
    
        if (bf2.A(r6, r5, 24) != false) goto L276;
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
    public final boolean i0(int i, boolean z) {
        boolean z2;
        int i2;
        ad0 ad0Var;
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
        bb7 bb7Var;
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
        bb7 bb7Var2;
        ArrayList o3;
        bb7 bb7Var3;
        boolean z10;
        bb7 bb7Var4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        HashMap hashMap;
        bb7 bb7Var5;
        boolean z11;
        long j2;
        boolean z12;
        int i16;
        ri7 ri7Var;
        int i17;
        ri7 ri7Var2;
        li3 li3Var;
        ri7 ri7Var3;
        String str2;
        bb7 bb7Var6;
        int i18;
        bb7 bb7Var7;
        ImageReceiver imageReceiver3;
        boolean X = X();
        boolean z13 = false;
        this.l0 = 0;
        fi3 fi3Var = this.G0;
        ImageReceiver imageReceiver4 = this.Y1;
        ad0 ad0Var2 = this.a2;
        int i19 = this.F0;
        if (fi3Var != null) {
            this.R0 = fi3Var.h;
            byte b = fi3Var.d;
            this.X0 = b != 0;
            this.S0 = b;
            this.A3 = fi3Var.e;
            this.Z0 = fi3Var.f;
            this.d1 = false;
            this.e1 = false;
            ad0Var2.j(fi3Var.c, fi3Var.a, null, null);
            if (this.F) {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.e0(null, "50_50", this.G, null, 0L);
            } else {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.e0(null, "50_50", ad0Var2, null, 0L);
            }
            int i20 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.V1;
                if (i20 >= imageReceiverArr.length) {
                    break;
                }
                imageReceiverArr[i20].g0(null);
                i20++;
            }
            this.y = false;
            this.E = false;
            imageReceiver3.q0(bm.M(26.0f));
            this.b1 = false;
            i5 = i19;
            z3 = X;
            z7 = false;
            z8 = false;
            f = 0.0f;
        } else {
            ImageReceiver imageReceiver5 = imageReceiver4;
            int i21 = this.S0;
            boolean z14 = this.V0 != 0;
            boolean z15 = this.T0;
            this.d1 = false;
            this.e1 = false;
            this.H4 = -1;
            boolean z16 = this.N0;
            int[] iArr = b9c.w;
            if (z16) {
                boolean z17 = true;
                ad0Var = ad0Var2;
                i3 = 2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) mj7.s1(i19).T.f(this.H0);
                if (dialog != null) {
                    this.H4 = dialog.read_outbox_max_id;
                    this.l0 = dialog.ttl_period;
                    if (i == 0) {
                        this.h1 = mj7.s1(i19).x0.f(dialog.id) != null;
                        ArrayList arrayList = (ArrayList) mj7.s1(i19).U.f(dialog.id);
                        this.g1 = arrayList;
                        bb7 bb7Var8 = (arrayList == null || arrayList.size() <= 0) ? null : (bb7) this.g1.get(0);
                        this.f1 = bb7Var8;
                        this.X0 = bb7Var8 != null && bb7Var8.H4();
                        TLRPC.Chat M02 = mj7.s1(i19).M0(Long.valueOf(-dialog.id));
                        if (M02 == null || !(M02.forum || (M02.monoforum && bf2.A(i19, M02, 24)))) {
                            i2 = i19;
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                this.S0 = am7.a0(i2).M;
                                this.U0 = 0;
                                this.V0 = 0;
                                this.W0 = 0;
                            } else {
                                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                                    imageReceiver5 = imageReceiver5;
                                    zg6 Q0 = mj7.s1(i2).Q0(-dialog.id);
                                    this.S0 = Q0.a;
                                    this.U0 = Q0.b;
                                    this.V0 = Q0.c;
                                    this.W0 = Q0.d;
                                    this.e1 = Q0.e;
                                } else {
                                    imageReceiver5 = imageReceiver5;
                                    this.S0 = dialog.unread_count;
                                    this.U0 = dialog.unread_mentions_count;
                                    this.V0 = dialog.unread_reactions_count;
                                    this.W0 = dialog.unread_poll_votes_count;
                                }
                                if (bf2.p0(M02)) {
                                    this.U0 = 0;
                                }
                                this.T0 = dialog.unread_mark;
                                bb7Var6 = this.f1;
                                if (bb7Var6 != null) {
                                    int i22 = bb7Var6.k.edit_date;
                                }
                                this.R0 = dialog.last_message_date;
                                i18 = this.j1;
                                if (i18 != 7 || i18 == 8) {
                                    ri7 ri7Var4 = mj7.s1(i2).N[this.j1 != 8 ? (char) 1 : (char) 0];
                                    this.A3 = ri7Var4 == null && ri7Var4.j.indexOfKey(dialog.id) >= 0;
                                } else {
                                    this.A3 = this.J0 == 0 && dialog.pinned;
                                }
                                bb7Var7 = this.f1;
                                if (bb7Var7 != null) {
                                    this.Y0 = bb7Var7.k.send_state;
                                }
                            }
                        } else {
                            i2 = i19;
                            mj7.s1(i19).j4.h(M02.id);
                            this.S0 = iArr[0];
                            this.U0 = iArr[1];
                            this.V0 = iArr[2];
                            this.d1 = iArr[3] != 0;
                            this.W0 = iArr[4];
                        }
                        imageReceiver5 = imageReceiver5;
                        if (bf2.p0(M02)) {
                        }
                        this.T0 = dialog.unread_mark;
                        bb7Var6 = this.f1;
                        if (bb7Var6 != null) {
                        }
                        this.R0 = dialog.last_message_date;
                        i18 = this.j1;
                        if (i18 != 7) {
                        }
                        ri7 ri7Var42 = mj7.s1(i2).N[this.j1 != 8 ? (char) 1 : (char) 0];
                        this.A3 = ri7Var42 == null && ri7Var42.j.indexOfKey(dialog.id) >= 0;
                        bb7Var7 = this.f1;
                        if (bb7Var7 != null) {
                        }
                    } else {
                        i2 = i19;
                    }
                } else {
                    i2 = i19;
                    this.S0 = 0;
                    this.U0 = 0;
                    this.V0 = 0;
                    this.W0 = 0;
                    this.R0 = 0;
                    this.h1 = false;
                }
                z2 = z17;
                if (this.H0 != 0) {
                    int i23 = ov9.S;
                    z2 = z17;
                }
            } else {
                z2 = 1;
                i2 = i19;
                ad0Var = ad0Var2;
                i3 = 2;
                this.A3 = false;
            }
            TLRPC.TL_forumTopic tL_forumTopic = this.N;
            if (tL_forumTopic != null) {
                this.S0 = tL_forumTopic.unread_count;
                this.U0 = tL_forumTopic.unread_mentions_count;
                this.V0 = tL_forumTopic.unread_reactions_count;
                this.W0 = tL_forumTopic.unread_poll_votes_count;
            }
            if (this.j1 == i3) {
                this.A3 = false;
            }
            q9d q9dVar = this.t0;
            if (q9dVar != null) {
                boolean isEmpty = ((ArrayList) q9dVar.c).isEmpty();
                q9d q9dVar2 = this.t0;
                int i24 = this.j1;
                i4 = i21;
                long j3 = this.H0;
                ki3 ki3Var = (ki3) q9dVar2.a;
                ArrayList arrayList2 = (ArrayList) q9dVar2.b;
                ArrayList arrayList3 = (ArrayList) q9dVar2.c;
                z4 = false;
                k5 a = k5.a(i2);
                mj7 s1 = mj7.s1(i2);
                imageReceiver = imageReceiver5;
                ri7[] ri7VarArr = s1.N;
                if (s1.o4 && glc.h(a.a).p()) {
                    ArrayList arrayList4 = s1.I0;
                    if (i24 == 7) {
                        ri7Var = ri7VarArr[0];
                        i16 = 8;
                    } else {
                        i16 = 8;
                        ri7Var = i24 == 8 ? ri7VarArr[z2] : null;
                    }
                    arrayList2.clear();
                    z3 = X;
                    if (i24 == 0 || i24 == 7 || i24 == i16) {
                        int i25 = 0;
                        while (i25 < arrayList4.size()) {
                            ri7 ri7Var5 = (ri7) arrayList4.get(i25);
                            if (ri7Var5 != null) {
                                ri7Var2 = ri7Var;
                                i17 = i25;
                                if (ri7Var5 != ri7Var2 && ri7Var5.m >= 0 && ri7Var5.a(a, j3)) {
                                    arrayList2.add(ri7Var5);
                                }
                            } else {
                                i17 = i25;
                                ri7Var2 = ri7Var;
                            }
                            i25 = i17 + 1;
                            ri7Var = ri7Var2;
                        }
                    }
                    int i26 = 0;
                    z12 = false;
                    while (i26 < arrayList3.size()) {
                        li3 li3Var2 = (li3) arrayList3.get(i26);
                        int i27 = 0;
                        while (true) {
                            if (i27 >= arrayList2.size()) {
                                ri7Var3 = null;
                                break;
                            }
                            if (((ri7) arrayList2.get(i27)).a == li3Var2.a) {
                                ri7Var3 = (ri7) arrayList2.get(i27);
                                break;
                            }
                            i27++;
                        }
                        if (ri7Var3 == null) {
                            arrayList3.remove(i26);
                            i26--;
                        } else {
                            if (ri7Var3.m != li3Var2.b || ((str2 = ri7Var3.b) != null && li3Var2.c != null && str2.length() != li3Var2.c.i().length())) {
                                arrayList3.set(i26, li3.b(ki3Var, ri7Var3));
                            }
                            i26++;
                        }
                        z12 = z2;
                        i26++;
                    }
                    for (int i28 = 0; i28 < arrayList2.size(); i28++) {
                        ri7 ri7Var6 = (ri7) arrayList2.get(i28);
                        int i29 = 0;
                        while (true) {
                            if (i29 >= arrayList3.size()) {
                                li3Var = null;
                                break;
                            }
                            if (((li3) arrayList3.get(i29)).a == ri7Var6.a) {
                                li3Var = (li3) arrayList3.get(i29);
                                break;
                            }
                            i29++;
                        }
                        if (li3Var == null) {
                            arrayList3.add(i28, li3.b(ki3Var, ri7Var6));
                            z12 = z2;
                        }
                    }
                    arrayList2.clear();
                } else {
                    z3 = X;
                    boolean isEmpty2 = arrayList3.isEmpty();
                    arrayList3.clear();
                    z12 = !isEmpty2;
                }
                if (z12) {
                    z5 = isEmpty != ((ArrayList) this.t0.c).isEmpty() ? z2 : false;
                    z7 = z5;
                    z6 = z2;
                    if (i == 0) {
                        TLRPC.User user2 = this.f2;
                        if (user2 != null && !mj7.K2(user2) && !this.f2.bot && (i & 4) != 0) {
                            this.f2 = mj7.s1(i2).X1(Long.valueOf(this.f2.id));
                            if (this.B0 != Y()) {
                                z6 = z2;
                            }
                        }
                        int i30 = mj7.w5;
                        if ((524288 & i) != 0) {
                            TLRPC.User user3 = this.f2;
                            om omVar = this.n4;
                            if (user3 != null) {
                                TLRPC.User X1 = mj7.s1(i2).X1(Long.valueOf(this.f2.id));
                                this.f2 = X1;
                                if (X1 == null || si3.f(X1.emoji_status) == 0) {
                                    this.D2 = true;
                                    omVar.g(wt8.d().e, z);
                                    omVar.m(z4, z);
                                } else {
                                    this.D2 = z2;
                                    omVar.j(si3.f(this.f2.emoji_status), z);
                                    omVar.m(si3.A(this.f2.emoji_status), z);
                                }
                                j2 = si3.c(this.f2);
                                z11 = true;
                            } else {
                                z11 = z6;
                                j2 = 0;
                            }
                            if (this.g2 != null) {
                                TLRPC.Chat M03 = mj7.s1(i2).M0(Long.valueOf(this.g2.id));
                                this.g2 = M03;
                                if (M03 == null || si3.f(M03.emoji_status) == 0) {
                                    this.D2 = true;
                                    omVar.g(wt8.d().e, z);
                                    omVar.m(false, z);
                                } else {
                                    this.D2 = true;
                                    omVar.j(si3.f(this.g2.emoji_status), z);
                                    omVar.m(si3.A(this.g2.emoji_status), z);
                                }
                                j2 = si3.c(this.g2);
                                z11 = true;
                            }
                            z10 = this.k4;
                            om omVar2 = this.o4;
                            if (j2 != 0) {
                                z10 = !z10;
                                omVar2.j(j2, z);
                            } else {
                                omVar2.g(null, z);
                            }
                            z6 = z11;
                        } else {
                            z10 = false;
                        }
                        if ((this.N0 || this.P) && (i & 64) != 0) {
                            CharSequence C1 = mj7.s1(i2).C1(this.H0, getTopicId(), true);
                            CharSequence charSequence = this.i2;
                            if (charSequence == null ? C1 != null : !(C1 != null && charSequence.equals(C1))) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (32768 & i) != 0 && (bb7Var5 = this.f1) != null && bb7Var5.v != this.i1) {
                            z10 = true;
                        }
                        if (!z10 && (i & TLObject.FLAG_13) != 0 && this.g2 != null) {
                            TLRPC.Chat M04 = mj7.s1(i2).M0(Long.valueOf(this.g2.id));
                            if ((M04 != null && M04.call_active && M04.call_not_empty) != this.v2) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (i & 2) != 0) {
                            TLRPC.Chat chat2 = this.g2;
                            if (chat2 == null) {
                                i5 = i2;
                            } else if (chat2.monoforum) {
                                i5 = i2;
                            }
                            ji3 ji3Var = this.N4;
                            if (ji3Var != null && (hashMap = ji3Var.f) != null && !hashMap.isEmpty()) {
                                for (Map.Entry entry : ji3Var.f.entrySet()) {
                                    ((pd0) entry.getValue()).c(((Long) entry.getKey()).longValue());
                                }
                            }
                            z10 = true;
                            if (!z10 && (i & 1) != 0 && this.g2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 8) != 0 && this.f2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 16) != 0 && this.f2 == null) {
                                z10 = true;
                            }
                            if (!z10) {
                                bb7 bb7Var9 = this.f1;
                                if (bb7Var9 != null && this.X0 != bb7Var9.H4()) {
                                    this.X0 = this.f1.H4();
                                    z10 = true;
                                }
                                if (this.N0) {
                                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) mj7.s1(i5).T.f(this.H0);
                                    TLRPC.Chat M05 = dialog2 == null ? null : mj7.s1(i5).M0(Long.valueOf(-dialog2.id));
                                    if (M05 == null || !(M05.forum || (M05.monoforum && bf2.A(i5, M05, 24)))) {
                                        if (dialog2 instanceof TLRPC.TL_dialogFolder) {
                                            i12 = am7.a0(i5).M;
                                            z8 = z5;
                                        } else if (dialog2 instanceof TLRPC.TL_dialogCommunity) {
                                            zg6 Q02 = mj7.s1(i5).Q0(-dialog2.id);
                                            int i31 = Q02.a;
                                            int i32 = Q02.b;
                                            int i33 = Q02.c;
                                            z8 = z5;
                                            int i34 = Q02.d;
                                            this.e1 = Q02.e;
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
                                        mj7.s1(i5).j4.h(M05.id);
                                        i12 = iArr[0];
                                        i15 = iArr[1];
                                        i14 = iArr[2];
                                        this.d1 = iArr[3] != 0;
                                        i13 = iArr[4];
                                        z8 = z5;
                                    }
                                    if (bf2.p0(M05)) {
                                        i15 = 0;
                                    }
                                    if (dialog2 != null && (this.S0 != i12 || this.T0 != dialog2.unread_mark || this.U0 != i15 || this.V0 != i14)) {
                                        this.S0 = i12;
                                        this.U0 = i15;
                                        this.T0 = dialog2.unread_mark;
                                        this.V0 = i14;
                                        this.W0 = i13;
                                        z10 = true;
                                    }
                                    if (!z10 && (i & TLObject.FLAG_12) != 0 && (bb7Var4 = this.f1) != null) {
                                        i10 = this.Y0;
                                        i11 = bb7Var4.k.send_state;
                                        if (i10 != i11) {
                                            this.Y0 = i11;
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
                                i10 = this.Y0;
                                i11 = bb7Var4.k.send_state;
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
                    this.f2 = null;
                    this.g2 = null;
                    this.h2 = null;
                    if (this.K0 != 0) {
                        mj7 s12 = mj7.s1(i5);
                        ArrayList arrayList5 = (ArrayList) s12.x.f(this.K0);
                        if (arrayList5 != null) {
                            int size = arrayList5.size();
                            for (int i38 = 0; i38 < size; i38++) {
                                ArrayList arrayList6 = (ArrayList) s12.U.f(((TLRPC.Dialog) arrayList5.get(i38)).id);
                                if (arrayList6 != null && !arrayList6.isEmpty()) {
                                    bb7Var3 = (bb7) arrayList6.get(0);
                                    break;
                                }
                            }
                        }
                        bb7Var3 = null;
                        this.f1 = bb7Var3;
                    }
                    i6 = this.J0;
                    if (i6 == 0) {
                        this.Z0 = false;
                        this.b1 = false;
                        om3 om3Var = this.D4;
                        if (om3Var == null || (o3 = om3Var.o3(i5, this.j1, i6, false)) == null || o3.isEmpty()) {
                            bb7Var2 = null;
                        } else {
                            int size2 = o3.size();
                            bb7Var2 = null;
                            for (int i39 = 0; i39 < size2; i39++) {
                                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(i39);
                                uo6 uo6Var = mj7.s1(i5).U;
                                if (uo6Var != null) {
                                    ArrayList arrayList7 = (ArrayList) uo6Var.f(dialog3.id);
                                    bb7 bb7Var10 = (arrayList7 == null || arrayList7.isEmpty()) ? null : (bb7) arrayList7.get(0);
                                    if (bb7Var10 != null && (bb7Var2 == null || bb7Var10.k.date > bb7Var2.k.date)) {
                                        bb7Var2 = bb7Var10;
                                    }
                                    if (dialog3.pinnedNum == 0 && bb7Var2 != null) {
                                        break;
                                    }
                                }
                            }
                        }
                        this.f1 = bb7Var2;
                        j = bb7Var2 != null ? bb7.B0(bb7Var2.k) : 0L;
                    } else {
                        this.b1 = false;
                        if (this.N != null) {
                            boolean p2 = mj7.s1(i5).p2(this.H0, 0L, null);
                            boolean p22 = mj7.s1(i5).p2(this.H0, this.N.id, null);
                            this.a1 = p22;
                            if (p2 == p22) {
                                this.Z0 = false;
                                this.b1 = false;
                            } else {
                                this.Z0 = p22;
                                this.b1 = !p22;
                            }
                        } else {
                            this.Z0 = this.N0 && mj7.s1(i5).p2(this.H0, (long) getTopicId(), null);
                        }
                        j = this.H0;
                    }
                    if (j != 0) {
                        if (si3.B(j)) {
                            TLRPC.EncryptedChat a1 = mj7.s1(i5).a1(Integer.valueOf((int) (j & 4294967295L)));
                            this.h2 = a1;
                            if (a1 != null) {
                                this.f2 = mj7.s1(i5).X1(Long.valueOf(this.h2.user_id));
                            }
                        } else if (si3.D(j)) {
                            this.f2 = mj7.s1(i5).X1(Long.valueOf(j));
                        } else {
                            TLRPC.Chat M06 = mj7.s1(i5).M0(Long.valueOf(-j));
                            this.g2 = M06;
                            if (!this.N0 && M06 != null && M06.migrated_to != null && (M0 = mj7.s1(i5).M0(Long.valueOf(this.g2.migrated_to.channel_id))) != null) {
                                this.g2 = M0;
                            }
                        }
                        if (this.u2 && this.f2 != null && this.f1.Q3()) {
                            this.f2 = mj7.s1(i5).X1(Long.valueOf(glc.h(i5).n));
                        }
                    }
                    this.E = this.O0 && bf2.Y(this.g2) && this.N0;
                    if (this.J0 == 0) {
                        eyb.s1.setCallback(this);
                        ad0 ad0Var3 = ad0Var;
                        i7 = 2;
                        ad0Var3.f(2);
                        imageReceiver2 = imageReceiver;
                        imageReceiver2.d0(null, null, ad0Var3, null, this.f2, 0);
                    } else {
                        ad0 ad0Var4 = ad0Var;
                        imageReceiver2 = imageReceiver;
                        i7 = 2;
                        if (!this.O || (bb7Var = this.f1) == null) {
                            TLRPC.User user4 = this.f2;
                            if (user4 != null) {
                                ad0Var4.q(user4);
                                if (tlc.B(this.f2)) {
                                    ad0Var4.f(12);
                                    imageReceiver2.d0(null, null, ad0Var4, null, this.f2, 0);
                                } else if (tlc.u(this.f2)) {
                                    ad0Var4.f(21);
                                    imageReceiver2.d0(null, null, ad0Var4, null, this.f2, 0);
                                } else if (tlc.D(this.f2) && this.r0 && !this.q0) {
                                    ad0Var4.f(22);
                                    imageReceiver2.d0(null, null, ad0Var4, null, this.f2, 0);
                                } else if (!tlc.D(this.f2) || this.u2 || this.q0) {
                                    imageReceiver2.V(this.f2, ad0Var4, null, true, 1, false);
                                } else {
                                    ad0Var4.f(1);
                                    imageReceiver2.d0(null, null, ad0Var4, null, this.f2, 0);
                                }
                            } else {
                                TLRPC.Chat chat3 = this.g2;
                                if (chat3 != null) {
                                    if (chat3.monoforum) {
                                        ps4.o(i5, chat3, ad0Var4, imageReceiver2);
                                        ad0Var4.p = 1.0f;
                                    } else {
                                        ad0Var4.p(chat3);
                                        imageReceiver2.U(chat3, ad0Var4, null);
                                    }
                                }
                            }
                        } else {
                            ad0Var4.o(bb7Var.c1());
                            imageReceiver2.U(this.f1.c1(), ad0Var4, null);
                        }
                    }
                    boolean z18 = z6;
                    if (z && (((i8 = i4) != this.S0 || z15 != this.T0) && (!this.N0 || System.currentTimeMillis() - this.B4 > 100))) {
                        valueAnimator = this.T3;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float[] fArr = new float[i7];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                        this.T3 = ofFloat;
                        ofFloat.addUpdateListener(new zh3(this, (byte) 0));
                        this.T3.addListener(new di3(this, (byte) 0));
                        if ((i8 != 0 || this.T0) && (this.T0 || !z15)) {
                            this.T3.setDuration(220L);
                            this.T3.setInterpolator(new OvershootInterpolator());
                        } else {
                            int i40 = this.S0;
                            ValueAnimator valueAnimator2 = this.T3;
                            if (i40 == 0) {
                                valueAnimator2.setDuration(150L);
                                this.T3.setInterpolator(f73.f);
                            } else {
                                valueAnimator2.setDuration(430L);
                                this.T3.setInterpolator(f73.f);
                            }
                        }
                        if (this.G3 || !this.L3 || this.X3 == null) {
                            i9 = i8;
                        } else {
                            String format = String.format("%d", Integer.valueOf(i8));
                            String format2 = String.format("%d", Integer.valueOf(this.S0));
                            if (format.length() == format2.length()) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(format2);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(format2);
                                int i41 = 0;
                                while (i41 < format.length()) {
                                    if (format.charAt(i41) == format2.charAt(i41)) {
                                        int i42 = i41 + 1;
                                        spannableStringBuilder.setSpan(new w03((byte) 1), i41, i42, 0);
                                        str = format2;
                                        spannableStringBuilder2.setSpan(new w03((byte) 1), i41, i42, 0);
                                    } else {
                                        str = format2;
                                        spannableStringBuilder3.setSpan(new w03((byte) 1), i41, i41 + 1, 0);
                                    }
                                    i41++;
                                    format2 = str;
                                }
                                i9 = i8;
                                int max = Math.max(bm.M(8.0f), (int) Math.ceil(eyb.J0.measureText(format)));
                                TextPaint textPaint = eyb.J0;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                this.Y3 = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                                this.Z3 = new StaticLayout(spannableStringBuilder3, eyb.J0, max, alignment, 1.0f, 0.0f, false);
                                this.a4 = new StaticLayout(spannableStringBuilder2, eyb.J0, max, alignment, 1.0f, 0.0f, false);
                            } else {
                                i9 = i8;
                                this.Y3 = this.X3;
                            }
                        }
                        this.P3 = this.O3;
                        this.Q3 = this.N3;
                        this.R3 = this.S0 <= i9;
                        this.T3.start();
                    }
                    this.S3.a(this.W0 == 0, z);
                    boolean z19 = this.V0 == 0;
                    if (z || z19 == z14) {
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
                        ofFloat2.addUpdateListener(new zh3(this, (byte) 1));
                        this.U3.addListener(new di3(this, (byte) 1));
                        ValueAnimator valueAnimator4 = this.U3;
                        if (z19) {
                            valueAnimator4.setDuration(220L);
                            this.U3.setInterpolator(new OvershootInterpolator());
                        } else {
                            valueAnimator4.setDuration(150L);
                            this.U3.setInterpolator(f73.f);
                        }
                        this.U3.start();
                    }
                    z9 = W() && (chat = this.g2) != null && chat.monoforum;
                    this.y = z9;
                    if (!z9) {
                        M = 1;
                    } else if (this.E) {
                        M = bm.M(12.0f);
                    } else {
                        TLRPC.Chat chat4 = this.g2;
                        M = ((chat4 == null || !chat4.forum || this.J0 != 0 || this.O) && (this.r0 || (user = this.f2) == null || !user.self || !mj7.s1(i5).S3)) ? bm.M(28.0f) : bm.M(16.0f);
                    }
                    imageReceiver2.q0(M);
                    z13 = z18;
                }
            } else {
                z3 = X;
                z4 = false;
                i4 = i21;
                imageReceiver = imageReceiver5;
            }
            z5 = z4;
            z6 = z5;
            z7 = z6;
            if (i == 0) {
            }
            this.f2 = null;
            this.g2 = null;
            this.h2 = null;
            if (this.K0 != 0) {
            }
            i6 = this.J0;
            if (i6 == 0) {
            }
            if (j != 0) {
            }
            this.E = this.O0 && bf2.Y(this.g2) && this.N0;
            if (this.J0 == 0) {
            }
            boolean z182 = z6;
            if (z) {
                valueAnimator = this.T3;
                if (valueAnimator != null) {
                }
                float[] fArr2 = new float[i7];
                // fill-array-data instruction
                fArr2[0] = 0.0f;
                fArr2[1] = 1.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr2);
                this.T3 = ofFloat3;
                ofFloat3.addUpdateListener(new zh3(this, (byte) 0));
                this.T3.addListener(new di3(this, (byte) 0));
                if (i8 != 0) {
                }
                this.T3.setDuration(220L);
                this.T3.setInterpolator(new OvershootInterpolator());
                if (this.G3) {
                }
                i9 = i8;
                this.P3 = this.O3;
                this.Q3 = this.N3;
                this.R3 = this.S0 <= i9;
                this.T3.start();
            }
            this.S3.a(this.W0 == 0, z);
            if (this.V0 == 0) {
            }
            if (z) {
            }
            f = 0.0f;
            if (W()) {
            }
            this.y = z9;
            if (!z9) {
            }
            imageReceiver2.q0(M);
            z13 = z182;
        }
        if (!this.P && (getMeasuredWidth() != 0 || getMeasuredHeight() != 0)) {
            z8 = true;
        }
        if (!z13) {
            int i43 = this.u0.y;
            sgb.r(mj7.s1(i5).O1(), getDialogId());
        }
        if (!z) {
            this.c1 = (this.Z0 || this.b1) ? 1.0f : f;
            ValueAnimator valueAnimator5 = this.T3;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
        }
        invalidate();
        if (X() != z3) {
            z7 = true;
        }
        if (z8) {
            if (this.w3) {
                z();
            } else {
                this.A0 = true;
            }
        }
        k0(z);
        return z7;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (qmb.x1) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable == this.y1 || drawable == eyb.s1) {
            invalidate(drawable.getBounds());
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        if (lt3.q(r33.F0).c(1, r4.size) == false) goto L44;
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
    public final void j0() {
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
        bb7 bb7Var = this.f1;
        if (bb7Var != null) {
            String E1 = mj7.s1(bb7Var.K1).E1(this.f1.k.restriction_reason);
            bb7 bb7Var2 = this.f1;
            TLRPC.PhotoSize photoSize4 = null;
            int i3 = 3;
            boolean z3 = false;
            if (bb7Var2 != null && (message = bb7Var2.k) != null) {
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
                                    imageReceiverArr[i5].Z(tt5.f(photoSize5, this.f1.k), "2_2_b", null, null, null, 0L, null, this.f1, 0);
                                    imageReceiverArr[i5].q0(bm.M(2.0f));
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
                                boolean M4 = bb7.M4(messageMedia2.document);
                                ?? r82 = messageMedia2.document;
                                z = M4;
                                r14 = r82.thumbs;
                                photoSize = r82;
                                S = xf4.S(r14);
                                if (S == null) {
                                    S = xf4.x(r14, 40, z3, photoSize4, z3);
                                }
                                photoSize2 = S;
                                x = xf4.x(r14, bm.a1(z3), z3, photoSize4, true);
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
                                    this.S1 = (this.S1 || z) ? true : z2;
                                    int i7 = this.R1;
                                    if (i7 < 3) {
                                        this.R1 = i7 + 1;
                                        zArr2[i2] = z;
                                        zArr[i2] = z2;
                                        imageReceiverArr[i2].Z(tt5.f(x, photoSize), "20_20", tt5.f(photoSize2, photoSize), "20_20", null, (long) ((z || x == null) ? z2 : x.size), null, this.f1, 0);
                                        imageReceiverArr[i2].q0(bm.M(2.0f));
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
                            S = xf4.S(r14);
                            if (S == null) {
                            }
                            photoSize2 = S;
                            x = xf4.x(r14, bm.a1(z3), z3, photoSize4, true);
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
            ArrayList arrayList = this.g1;
            if (arrayList != null && arrayList.size() > 1 && TextUtils.isEmpty(E1) && this.J0 == 0 && this.h2 == null) {
                this.R1 = 0;
                this.S1 = false;
                Collections.sort(this.g1, Comparator$-CC.comparingInt(new hn((byte) 3)));
                for (int i8 = 0; i8 < Math.min(3, this.g1.size()); i8++) {
                    bb7 bb7Var3 = (bb7) this.g1.get(i8);
                    if (bb7Var3 != null && !bb7Var3.q5() && (bb7.T3(bb7Var3.k) || bb7Var3.N3() || bb7.N4(bb7Var3.k) || bb7Var3.i4() || bb7Var3.z4())) {
                        String str = bb7Var3.b5() ? bb7Var3.k.media.webpage.type : null;
                        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                            g0(i8, bb7Var3);
                        }
                    }
                }
                return;
            }
            bb7 bb7Var4 = this.f1;
            if (bb7Var4 == null || this.J0 != 0) {
                return;
            }
            this.R1 = 0;
            this.S1 = false;
            if (bb7Var4.q5()) {
                return;
            }
            if (bb7.T3(this.f1.k) || this.f1.N3() || bb7.N4(this.f1.k) || this.f1.i4() || this.f1.z4()) {
                String str2 = this.f1.b5() ? this.f1.k.media.webpage.type : null;
                if ("app".equals(str2) || "profile".equals(str2) || "article".equals(str2)) {
                    return;
                }
                if (str2 == null || !str2.startsWith("telegram_")) {
                    g0(0, this.f1);
                }
            }
        }
    }

    public final void k0(boolean z) {
        TL_account.RequirementToContact P2 = (this.Z4 == null || this.f2 == null) ? null : mj7.s1(this.F0).P2(this.f2.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.n2 == z2 && this.p2 == si3.j(P2)) {
            return;
        }
        this.n2 = z2;
        this.p2 = si3.j(P2);
        if (!z) {
            this.m2.f(this.n2, true);
            this.o2.f(this.p2 > 0, true);
        }
        invalidate();
    }

    public final void l0() {
        if (this.R1 > 0) {
            StaticLayout staticLayout = X() ? this.h3 : this.e3;
            int i = X() ? this.c3 : this.b3;
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        ii3[] ii3VarArr = (ii3[]) ((Spanned) text).getSpans(0, text.length(), ii3.class);
                        boolean[] zArr = this.U1;
                        if (ii3VarArr == null || ii3VarArr.length <= 0) {
                            for (int i2 = 0; i2 < 3; i2++) {
                                zArr[i2] = false;
                            }
                            return;
                        }
                        int spanStart = ((Spanned) text).getSpanStart(ii3VarArr[0]);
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
                    cg4.g(e, true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Y1.I();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.V1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].I();
            i++;
        }
        b0();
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
        this.Y1.K();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.V1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].K();
            i++;
        }
        eb9 eb9Var = this.y1;
        if (eb9Var != null) {
            eb9Var.stop();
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
        eb9 eb9Var;
        String str;
        eb9 eb9Var2;
        int i2;
        int i3;
        float f2;
        int i4;
        ayb aybVar;
        boolean z2;
        wb wbVar;
        ei3 ei3Var;
        String str2;
        float f3;
        int i5;
        String str3;
        float f4;
        ei3 ei3Var2;
        float f5;
        ei3 ei3Var3;
        String str4;
        int ceil;
        int i6;
        StaticLayout staticLayout;
        float f6;
        boolean z3;
        eb9 eb9Var3;
        float f7;
        float f8;
        ayb aybVar2;
        float f9;
        ki3 ki3Var;
        int i7;
        ayb aybVar3;
        ei3 ei3Var4;
        wb wbVar2;
        ?? r12;
        float f10;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        ImageReceiver imageReceiver;
        boolean z6;
        ci3 ci3Var;
        ki3 ki3Var2;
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
        dm0 dm0Var;
        TLRPC.TL_forumTopic tL_forumTopic2;
        l79 l79Var;
        hi3 hi3Var;
        float f13;
        float f14;
        int i11;
        int i12;
        float f15;
        int i13;
        boolean z10;
        hi3 hi3Var2;
        int i14;
        RectF rectF;
        ayb aybVar4;
        hi3 hi3Var3;
        float f16;
        boolean z11;
        byte b;
        ki3 ki3Var3;
        boolean z12;
        float f17;
        q9d q9dVar;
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
        acb s0;
        float z17;
        int i18;
        fi3 fi3Var;
        om3 om3Var;
        gl3 gl3Var;
        TLRPC.TL_forumTopic tL_forumTopic3;
        l79 l79Var2;
        TLRPC.TL_forumTopic tL_forumTopic4;
        Canvas canvas3 = canvas;
        if ((this.H0 == 0 && this.G0 == null) || !this.z0) {
            return;
        }
        boolean z18 = this.f;
        wb wbVar3 = this.m4;
        if (z18 && ((this.J0 != 0 || (this.P && (tL_forumTopic4 = this.N) != null && tL_forumTopic4.id == 1)) && (l79Var2 = this.e2) != null && l79Var2.C == 0.0f && this.w1 == 0.0f)) {
            canvas3.save();
            canvas3.translate(0.0f, (-this.E3) - this.h);
            canvas3.clipRect(0.0f, (1.0f - this.e2.J) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            this.e2.c(canvas3, false);
            canvas3.restore();
            wbVar3.setVisibility(4);
            return;
        }
        boolean z19 = z18 && (this.J0 != 0 || (this.P && (tL_forumTopic3 = this.N) != null && tL_forumTopic3.id == 1)) && this.e2 != null && this.w1 == 0.0f && (om3Var = this.D4) != null && om3Var.y3() && ((gl3Var = om3Var.H3) == null || !gl3Var.c());
        l79 l79Var3 = this.e2;
        float f20 = l79Var3 != null ? l79Var3.J : 1.0f;
        if (z19) {
            canvas3.save();
            canvas3.clipRect(0.0f, (1.0f - f20) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.t1 != 0.0f && Build.VERSION.SDK_INT != 24) {
            canvas3.save();
            canvas3.clipRect(0.0f, this.u1 * this.t1, getMeasuredWidth(), getMeasuredHeight() - ((int) (this.v1 * this.t1)));
        }
        float f21 = this.w1;
        ei3 ei3Var5 = this.d2;
        ayb aybVar5 = this.J4;
        if (f21 == 0.0f && this.o1 == 0.0f) {
            eb9 eb9Var4 = this.y1;
            if (eb9Var4 != null) {
                eb9Var4.stop();
                this.y1.P(true, 0.0f);
                this.y1.setCallback(null);
                this.y1 = null;
                this.z1 = false;
            }
            f = 1.0f;
            aybVar = aybVar5;
            z2 = z18;
            wbVar = wbVar3;
            f6 = 2.0f;
            ei3Var3 = ei3Var5;
        } else {
            canvas3.save();
            canvas3.translate(0.0f, -this.E3);
            if (this.L1) {
                u0 = eyb.u0(this.M1, aybVar5);
                u02 = eyb.u0(this.N1, aybVar5);
                String str5 = this.O1;
                f = 1.0f;
                i = this.P1;
                L0 = ii6.M0(i, str5);
                z = false;
                eb9Var = this.Q1;
                this.y1 = eb9Var;
            } else {
                f = 1.0f;
                z = false;
                if (this.J0 != 0) {
                    if (this.m1) {
                        u0 = eyb.u0(eyb.X8, aybVar5);
                        u02 = eyb.u0(eyb.W8, aybVar5);
                        i = 2131743441;
                        L0 = ii6.L0(2131743441);
                        eb9Var = eyb.w1;
                        this.y1 = eb9Var;
                    } else {
                        u0 = eyb.u0(eyb.W8, aybVar5);
                        u02 = eyb.u0(eyb.X8, aybVar5);
                        i = 2131749037;
                        L0 = ii6.L0(2131749037);
                        eb9Var = eyb.v1;
                        this.y1 = eb9Var;
                    }
                } else if (this.P2) {
                    u0 = eyb.u0(eyb.W8, aybVar5);
                    u02 = eyb.u0(eyb.X8, aybVar5);
                    i = 2131746241;
                    L0 = ii6.L0(2131746241);
                    eb9Var = eyb.x1;
                    this.y1 = eb9Var;
                } else if (this.k1 == 0) {
                    u0 = eyb.u0(eyb.W8, aybVar5);
                    u02 = eyb.u0(eyb.X8, aybVar5);
                    if (bf2.Y(this.g2)) {
                        String L02 = ii6.L0(2131743860);
                        u0 = eyb.u0(eyb.S5, aybVar5);
                        eb9 eb9Var5 = eyb.I1;
                        this.y1 = eb9Var5;
                        str = L02;
                        eb9Var2 = eb9Var5;
                        i2 = 2131743860;
                        i3 = u0;
                        if (this.w || (eb9Var3 = this.r) == null) {
                            this.r = eb9Var2;
                            this.s = i2;
                        } else {
                            this.y1 = eb9Var3;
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
                            eyb.s0.setColor(u0);
                            aybVar = aybVar5;
                            z2 = z18;
                            wbVar = wbVar3;
                            ei3Var = ei3Var5;
                            str2 = "Arrow";
                            f2 = 0.0f;
                            f3 = measuredWidth;
                            i4 = i2;
                            canvas3.drawRect(measuredWidth - bm.M(8.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight(), eyb.s0);
                            if (this.B1 == 0.0f) {
                                if (eyb.y1) {
                                    eyb.t1.M(eyb.E0(eyb.W8), str2);
                                    eyb.y1 = z;
                                }
                                if (eyb.z1) {
                                    eb9 eb9Var6 = eyb.x1;
                                    eb9Var6.a0 = true;
                                    int i19 = eyb.W8;
                                    eb9Var6.M(eyb.E0(i19), "Line 1");
                                    eyb.x1.M(eyb.E0(i19), "Line 2");
                                    eyb.x1.M(eyb.E0(i19), "Line 3");
                                    eyb.x1.j();
                                    eyb.z1 = z;
                                }
                            }
                        } else {
                            f2 = 0.0f;
                            i4 = i2;
                            aybVar = aybVar5;
                            z2 = z18;
                            wbVar = wbVar3;
                            ei3Var = ei3Var5;
                            str2 = "Arrow";
                            f3 = measuredWidth;
                        }
                        int measuredWidth2 = (getMeasuredWidth() - bm.M(43.0f)) - (this.y1.getIntrinsicWidth() / 2);
                        int E = dt8.E(52.0f, getMeasuredHeight(), 2);
                        int intrinsicWidth = (this.y1.getIntrinsicWidth() / 2) + measuredWidth2;
                        int intrinsicHeight = (this.y1.getIntrinsicHeight() / 2) + E;
                        if (this.B1 <= f2) {
                            canvas3.save();
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            canvas3.clipRect(f3 - bm.M(8.0f), f2, getMeasuredWidth(), getMeasuredHeight());
                            eyb.s0.setColor(i3);
                            ei3Var2 = ei3Var;
                            canvas3.drawCircle(intrinsicWidth, intrinsicHeight, bm.G.getInterpolation(this.B1) * ((float) Math.sqrt(((intrinsicHeight - getMeasuredHeight()) * (intrinsicHeight - getMeasuredHeight())) + (intrinsicWidth * intrinsicWidth))), eyb.s0);
                            canvas3.restore();
                            if (eyb.y1) {
                                z3 = true;
                            } else {
                                eyb.t1.M(eyb.E0(eyb.X8), str2);
                                z3 = true;
                                eyb.y1 = true;
                            }
                            if (!eyb.z1) {
                                eb9 eb9Var7 = eyb.x1;
                                eb9Var7.a0 = z3;
                                int i20 = eyb.X8;
                                eb9Var7.M(eyb.E0(i20), "Line 1");
                                eyb.x1.M(eyb.E0(i20), "Line 2");
                                eyb.x1.M(eyb.E0(i20), "Line 3");
                                eyb.x1.j();
                                eyb.z1 = true;
                            }
                        } else {
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            ei3Var2 = ei3Var;
                        }
                        canvas3.save();
                        canvas3.translate(measuredWidth2, E);
                        f5 = this.C1;
                        if (f5 != 0.0f || f5 == f) {
                            ei3Var3 = ei3Var2;
                        } else {
                            ei3Var3 = ei3Var2;
                            float interpolation = ei3Var3.getInterpolation(f5) + f;
                            canvas3.scale(interpolation, interpolation, this.y1.getIntrinsicWidth() / 2, this.y1.getIntrinsicHeight() / 2);
                        }
                        boolean z20 = z;
                        rg0.r(z20 ? 1 : 0, z20 ? 1 : 0, this.y1);
                        this.y1.draw(canvas3);
                        canvas3.restore();
                        canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        str4 = str3;
                        ceil = (int) Math.ceil(eyb.J0.measureText(str4));
                        i6 = i5;
                        if (this.F4 == i6 || this.G4 != getMeasuredWidth()) {
                            this.F4 = i6;
                            this.G4 = getMeasuredWidth();
                            TextPaint textPaint = eyb.K0;
                            int min = Math.min(bm.M(80.0f), ceil);
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            staticLayout = new StaticLayout(str4, textPaint, min, alignment, 1.0f, 0.0f, false);
                            this.E4 = staticLayout;
                            if (staticLayout.getLineCount() > 1) {
                                this.E4 = new StaticLayout(str4, eyb.L0, Math.min(bm.M(82.0f), ceil), alignment, 1.0f, 0.0f, false);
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
                        if (hoa.m(i21) == 3) {
                            if (this.Z0) {
                                i = 2131743859;
                                L0 = ii6.L0(2131743859);
                                eb9Var = eyb.G1;
                                this.y1 = eb9Var;
                            } else {
                                i = 2131743877;
                                L0 = ii6.L0(2131743877);
                                eb9Var = eyb.F1;
                                this.y1 = eb9Var;
                            }
                        } else if (hoa.m(i21) == 4) {
                            i = 2131743880;
                            L0 = ii6.L0(2131743880);
                            u0 = eyb.u0(eyb.S5, aybVar5);
                            eb9Var = eyb.H1;
                            this.y1 = eb9Var;
                        } else if (hoa.m(i21) == 1) {
                            if (this.S0 > 0 || this.T0) {
                                i = 2131743879;
                                L0 = ii6.L0(2131743879);
                                eb9Var = eyb.J1;
                                this.y1 = eb9Var;
                            } else {
                                i = 2131743878;
                                L0 = ii6.L0(2131743878);
                                eb9Var = eyb.K1;
                                this.y1 = eb9Var;
                            }
                        } else if (hoa.m(i21) != 0) {
                            i = 2131754157;
                            L0 = ii6.L0(2131754157);
                            eb9Var = eyb.t1;
                            this.y1 = eb9Var;
                        } else if (getIsPinned()) {
                            i = 2131743858;
                            L0 = ii6.L0(2131743858);
                            eb9Var = eyb.M1;
                            this.y1 = eb9Var;
                        } else {
                            i = 2131743876;
                            L0 = ii6.L0(2131743876);
                            eb9Var = eyb.L1;
                            this.y1 = eb9Var;
                        }
                    }
                } else {
                    u0 = eyb.u0(eyb.X8, aybVar5);
                    u02 = eyb.u0(eyb.W8, aybVar5);
                    i = 2131743473;
                    L0 = ii6.L0(2131743473);
                    eb9Var = eyb.u1;
                    this.y1 = eb9Var;
                }
            }
            int i22 = i;
            i3 = u02;
            i2 = i22;
            eb9 eb9Var8 = eb9Var;
            str = L0;
            eb9Var2 = eb9Var8;
            if (this.w) {
            }
            this.r = eb9Var2;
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
            int E2 = dt8.E(52.0f, getMeasuredHeight(), 2);
            int intrinsicWidth2 = (this.y1.getIntrinsicWidth() / 2) + measuredWidth22;
            int intrinsicHeight2 = (this.y1.getIntrinsicHeight() / 2) + E2;
            if (this.B1 <= f2) {
            }
            canvas3.save();
            canvas3.translate(measuredWidth22, E2);
            f5 = this.C1;
            if (f5 != 0.0f) {
            }
            ei3Var3 = ei3Var2;
            boolean z202 = z;
            rg0.r(z202 ? 1 : 0, z202 ? 1 : 0, this.y1);
            this.y1.draw(canvas3);
            canvas3.restore();
            canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            str4 = str3;
            ceil = (int) Math.ceil(eyb.J0.measureText(str4));
            i6 = i5;
            if (this.F4 == i6) {
            }
            this.F4 = i6;
            this.G4 = getMeasuredWidth();
            TextPaint textPaint2 = eyb.K0;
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
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), bm.X1(this.i0, getMeasuredHeight(), getCollapsedHeight()));
            rectF2.offset(0.0f, (-this.E3) + this.C0);
            canvas3.drawRoundRect(rectF2, M2, M2, eyb.r0);
        } else {
            f8 = 0.0f;
        }
        canvas3.save();
        canvas3.translate(f8, (-this.h) * this.i0);
        if (this.J0 == 0 || (hoa.m1 && this.D1 == f8)) {
            aybVar2 = aybVar;
            if (getIsPinned() || this.z3) {
                eyb.s0.setColor(eyb.u0(eyb.m9, aybVar2));
                eyb.s0.setAlpha((int) ((1.0f - this.i0) * r3.getAlpha()));
            }
        } else {
            aybVar2 = aybVar;
            float f22 = f;
            eyb.s0.setColor(bm.T0(this.D1, f22, 0, eyb.u0(eyb.m9, aybVar2)));
            eyb.s0.setAlpha((int) ((f22 - this.i0) * r3.getAlpha()));
        }
        canvas3.restore();
        hi3 hi3Var4 = this.I4;
        hi3Var4.b();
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
                if (hoa.o() >= 2) {
                    hi3Var = hi3Var4;
                    f14 = 1.0f;
                    f13 = f6;
                    i12 = -1;
                    i23 = canvas3.saveLayerAlpha(e37.z(1.0f, i24, bm.M(8.0f), bm.M(ov9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.i0) * 255.0f), 31);
                    i11 = 1;
                } else {
                    hi3Var = hi3Var4;
                    f13 = f6;
                    i12 = -1;
                    f14 = 1.0f;
                    int save = canvas3.save();
                    i11 = 1;
                    canvas3.clipRect(e37.z(1.0f, i24, bm.M(8.0f), bm.M(ov9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    i23 = save;
                }
                canvas3.translate((-(getMeasuredWidth() - bm.M(74.0f))) * 0.7f * this.i0, 0.0f);
                f7 += (-(getMeasuredWidth() - bm.M(74.0f))) * 0.7f * this.i0;
            } else {
                hi3Var = hi3Var4;
                f13 = f6;
                f14 = 1.0f;
                i11 = 1;
                i12 = -1;
            }
            float f24 = f7;
            if (this.w1 != 0.0f || this.o1 != 0.0f) {
                canvas3.save();
                eyb.s0.setColor(eyb.u0(eyb.X5, aybVar2));
                rectF2.set(getMeasuredWidth() - bm.M(64.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF2.offset(0.0f, -this.E3);
                canvas3.drawRoundRect(rectF2, M2, M2, eyb.s0);
                if (this.q4) {
                    canvas3.drawRoundRect(rectF2, M2, M2, eyb.r0);
                }
                if (this.J0 != 0 && (!hoa.m1 || this.D1 != 0.0f)) {
                    eyb.s0.setColor(bm.T0(this.D1, f14, 0, eyb.u0(eyb.m9, aybVar2)));
                    eyb.s0.setAlpha((int) ((f14 - this.i0) * r0.getAlpha()));
                } else if (getIsPinned() || this.z3) {
                    eyb.s0.setColor(eyb.u0(eyb.m9, aybVar2));
                    eyb.s0.setAlpha((int) ((f14 - this.i0) * r0.getAlpha()));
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
                rg0.r(this.J2, this.K2, eyb.X0);
                eyb.X0.draw(canvas3);
            }
            boolean z22 = this.r2;
            int M3 = bm.M((z22 || hoa.l1) ? 10.0f : 14.0f);
            if (((!z22 && !hoa.l1) || X()) && T()) {
                M3 -= bm.M(X() ? 8.0f : 9.0f);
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
                    canvas3.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), sv7.d4, 31);
                    int i25 = this.x2;
                    canvas3.clipRect(i25, 0, this.y2 + i25, getMeasuredHeight());
                }
                if (this.J0 != 0) {
                    TextPaint textPaint3 = eyb.y0[this.E0 ? 1 : 0];
                    int u03 = eyb.u0(eyb.S8, aybVar2);
                    textPaint3.linkColor = u03;
                    textPaint3.setColor(u03);
                } else if (this.h2 != null || ((fi3Var = this.G0) != null && fi3Var.g == 2)) {
                    TextPaint textPaint4 = eyb.y0[this.E0 ? 1 : 0];
                    int u04 = eyb.u0(eyb.T8, aybVar2);
                    textPaint4.linkColor = u04;
                    textPaint4.setColor(u04);
                } else {
                    TextPaint textPaint5 = eyb.y0[this.E0 ? 1 : 0];
                    int u05 = eyb.u0(eyb.R8, aybVar2);
                    textPaint5.linkColor = u05;
                    textPaint5.setColor(u05);
                }
                canvas3.save();
                canvas3.translate(this.x2 + this.B2, M3);
                this.z2.draw(canvas3);
                StaticLayout staticLayout4 = this.z2;
                z10 = z22;
                hi3Var2 = hi3Var;
                i14 = i11;
                bn.drawAnimatedEmojis(canvas3, staticLayout4, this.p3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, R(0, staticLayout4.getPaint().getColor()));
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
                hi3Var2 = hi3Var;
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
                    Drawable drawable = (!this.G3 || U()) ? eyb.i1 : eyb.j1;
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
                int color2 = (timeTextPaint != eyb.F0 || aybVar2 == null) ? timeTextPaint.getColor() : eyb.u0(eyb.k9, aybVar2);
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
            if (L()) {
                eyb.Y0.setBounds(this.O2, ((this.N2.getHeight() - eyb.Y0.getIntrinsicHeight()) / 2) + this.M2, eyb.Y0.getIntrinsicWidth() + this.O2, eyb.Y0.getIntrinsicHeight() + ((this.N2.getHeight() - eyb.Y0.getIntrinsicHeight()) / 2) + this.M2);
                eyb.Y0.draw(canvas3);
            }
            if (this.s3 != null && !X()) {
                if (this.J0 != 0) {
                    TextPaint textPaint6 = eyb.D0;
                    int u06 = eyb.u0(eyb.h9, aybVar2);
                    textPaint6.linkColor = u06;
                    textPaint6.setColor(u06);
                } else if (this.l2 != null) {
                    TextPaint textPaint7 = eyb.D0;
                    int u07 = eyb.u0(eyb.d9, aybVar2);
                    textPaint7.linkColor = u07;
                    textPaint7.setColor(u07);
                } else {
                    TextPaint textPaint8 = eyb.D0;
                    int u08 = eyb.u0(eyb.g9, aybVar2);
                    textPaint8.linkColor = u08;
                    textPaint8.setColor(u08);
                }
                canvas3.save();
                canvas3.translate(this.r3, this.q3);
                try {
                    this.s3.draw(canvas3);
                    StaticLayout staticLayout5 = this.s3;
                    bn.drawAnimatedEmojis(canvas3, staticLayout5, this.n3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, R(i14, staticLayout5.getPaint().getColor()));
                } catch (Exception e) {
                    cg4.f(e);
                }
                canvas3.restore();
            }
            if (this.e3 != null) {
                if (this.J0 == 0) {
                    TextPaint textPaint9 = eyb.C0[this.E0 ? 1 : 0];
                    int u09 = eyb.u0(eyb.a9, aybVar2);
                    textPaint9.linkColor = u09;
                    textPaint9.setColor(u09);
                } else if (this.g2 != null) {
                    TextPaint textPaint10 = eyb.C0[this.E0 ? 1 : 0];
                    int u010 = eyb.u0(eyb.f9, aybVar2);
                    textPaint10.linkColor = u010;
                    textPaint10.setColor(u010);
                } else {
                    TextPaint textPaint11 = eyb.C0[this.E0 ? 1 : 0];
                    int u011 = eyb.u0(eyb.b9, aybVar2);
                    textPaint11.linkColor = u011;
                    textPaint11.setColor(u011);
                }
                float M7 = bm.M(14.0f);
                hi3 hi3Var5 = hi3Var2;
                boolean z24 = hi3Var5.m;
                int i28 = this.a3;
                float f30 = hi3Var5.l;
                float f31 = z24 ? i28 - (f30 * M7) : i28 + (f30 * M7);
                if (((!z10 && !hoa.l1) || X()) && T()) {
                    f31 -= bm.M(X() ? 10.0f : 11.0f);
                }
                if (hi3Var5.l != 1.0f) {
                    canvas3.save();
                    canvas3.translate(this.b3, f31);
                    int alpha2 = this.e3.getPaint().getAlpha();
                    this.e3.getPaint().setAlpha((int) ((1.0f - hi3Var5.l) * alpha2));
                    ArrayList arrayList = this.j3;
                    if (arrayList.isEmpty()) {
                        f19 = M7;
                        rectF = rectF2;
                        aybVar4 = aybVar2;
                        ei3Var4 = ei3Var3;
                        hi3Var3 = hi3Var5;
                        i18 = alpha2;
                        f16 = 1.0f;
                        this.e3.draw(canvas3);
                        StaticLayout staticLayout6 = this.e3;
                        bn.drawAnimatedEmojis(canvas3, staticLayout6, this.m3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, R(2, staticLayout6.getPaint().getColor()));
                    } else {
                        try {
                            canvas3.save();
                            dza.d(canvas3, arrayList);
                            this.e3.draw(canvas3);
                            try {
                                StaticLayout staticLayout7 = this.e3;
                                try {
                                    ei3Var4 = ei3Var3;
                                    i18 = alpha2;
                                    f19 = M7;
                                    aybVar4 = aybVar2;
                                    f16 = 1.0f;
                                    rectF = rectF2;
                                    hi3Var3 = hi3Var5;
                                } catch (Exception e2) {
                                    e = e2;
                                    f19 = M7;
                                    rectF = rectF2;
                                    aybVar4 = aybVar2;
                                    ei3Var4 = ei3Var3;
                                    hi3Var3 = hi3Var5;
                                    i18 = alpha2;
                                    f16 = 1.0f;
                                    cg4.f(e);
                                    this.e3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z25 = hi3Var3.m;
                                    int i29 = this.a3;
                                    float f32 = hi3Var3.l;
                                    if (!z25) {
                                    }
                                    if (!z10) {
                                        z16 -= bm.M(X() ? 10.0f : 11.0f);
                                        canvas3.translate(this.d3, z16);
                                        staticLayout3 = this.f3;
                                        if (staticLayout3 != null) {
                                            int alpha3 = staticLayout3.getPaint().getAlpha();
                                            this.f3.getPaint().setAlpha((int) (alpha3 * hi3Var3.l));
                                            this.f3.draw(canvas3);
                                            this.f3.getPaint().setAlpha(alpha3);
                                        }
                                        canvas3.restore();
                                        if (this.f3 != null) {
                                            canvas3.save();
                                            s0.b(hp2.o(eyb.t0(eyb.j9), (int) (Color.alpha(r4) * hi3Var3.l)));
                                            boolean z26 = hi3Var3.m;
                                            int i30 = this.a3;
                                            float f33 = hi3Var3.l;
                                            if (!z26) {
                                            }
                                            if (!z10) {
                                                z17 -= bm.M(X() ? 10.0f : 11.0f);
                                                if (i17 != 1) {
                                                }
                                                canvas3.translate(this.C4, z17 + (i17 == 1 ? bm.M(f16) : 0));
                                                s0.draw(canvas3);
                                                invalidate();
                                                canvas3.restore();
                                            }
                                            z17 -= bm.M(X() ? 10.0f : 11.0f);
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
                                        if (ki3Var3.k4) {
                                        }
                                        aybVar3 = aybVar4;
                                        if (ki3Var3.b1) {
                                        }
                                        if (ki3Var3.j1 != 2) {
                                        }
                                        i7 = 17;
                                        if (ki3Var3.j4) {
                                        }
                                        z4 = z11 ? 1 : 0;
                                        if (!ki3Var3.y3) {
                                        }
                                        if (!ii6.a0) {
                                        }
                                        eyb.W0.setAlpha((int) (ki3Var3.x3 * 255.0f));
                                        rg0.r(ki3Var3.D3, ki3Var3.C3, eyb.W0);
                                        eyb.W0.draw(canvas3);
                                        float f35 = ki3Var3.S3.e;
                                        if (ki3Var3.t3) {
                                        }
                                        ki3Var = ki3Var3;
                                        f10 = f16;
                                        if (ki3Var.H3) {
                                        }
                                        if (ki3Var.R1 > 0) {
                                        }
                                        q9dVar = ki3Var.t0;
                                        if (q9dVar != null) {
                                        }
                                        i15 = i13;
                                        r12 = z11;
                                        if (i15 != -1) {
                                        }
                                        z5 = ki3Var.b2;
                                        imageReceiver = ki3Var.Y1;
                                        if (z5) {
                                        }
                                        z6 = ki3Var.x;
                                        ci3Var = ki3Var.u0;
                                        if (z6) {
                                        }
                                        if (ki3Var.b2) {
                                        }
                                        if (imageReceiver.R0) {
                                        }
                                        if (ki3Var.i0 > 0.0f) {
                                        }
                                        ki3Var2 = ki3Var;
                                        if (ki3Var2.C0 != 0.0f) {
                                        }
                                        if (ki3Var2.w1 != 0.0f) {
                                        }
                                        if (z2) {
                                        }
                                        if (ki3Var2.s2) {
                                        }
                                        f11 = 0.0f;
                                        i10 = 1;
                                        if (ki3Var2.t1 != f11) {
                                        }
                                        canvas2 = canvas;
                                        if (z19) {
                                        }
                                        z7 = ki3Var2.y3;
                                        if (!z7) {
                                        }
                                        float f36 = ki3Var2.x3;
                                        if (z7) {
                                        }
                                    }
                                    z16 -= bm.M(X() ? 10.0f : 11.0f);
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
                                    if (ki3Var3.k4) {
                                    }
                                    aybVar3 = aybVar4;
                                    if (ki3Var3.b1) {
                                    }
                                    if (ki3Var3.j1 != 2) {
                                    }
                                    i7 = 17;
                                    if (ki3Var3.j4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!ki3Var3.y3) {
                                    }
                                    if (!ii6.a0) {
                                    }
                                    eyb.W0.setAlpha((int) (ki3Var3.x3 * 255.0f));
                                    rg0.r(ki3Var3.D3, ki3Var3.C3, eyb.W0);
                                    eyb.W0.draw(canvas3);
                                    float f352 = ki3Var3.S3.e;
                                    if (ki3Var3.t3) {
                                    }
                                    ki3Var = ki3Var3;
                                    f10 = f16;
                                    if (ki3Var.H3) {
                                    }
                                    if (ki3Var.R1 > 0) {
                                    }
                                    q9dVar = ki3Var.t0;
                                    if (q9dVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = ki3Var.b2;
                                    imageReceiver = ki3Var.Y1;
                                    if (z5) {
                                    }
                                    z6 = ki3Var.x;
                                    ci3Var = ki3Var.u0;
                                    if (z6) {
                                    }
                                    if (ki3Var.b2) {
                                    }
                                    if (imageReceiver.R0) {
                                    }
                                    if (ki3Var.i0 > 0.0f) {
                                    }
                                    ki3Var2 = ki3Var;
                                    if (ki3Var2.C0 != 0.0f) {
                                    }
                                    if (ki3Var2.w1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (ki3Var2.s2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (ki3Var2.t1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = ki3Var2.y3;
                                    if (!z7) {
                                    }
                                    float f362 = ki3Var2.x3;
                                    if (z7) {
                                    }
                                }
                                try {
                                    bn.drawAnimatedEmojis(canvas3, staticLayout7, this.m3, -0.075f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, R(2, staticLayout7.getPaint().getColor()));
                                    canvas3.restore();
                                    for (int i31 = 0; i31 < arrayList.size(); i31++) {
                                        dza dzaVar = (dza) arrayList.get(i31);
                                        dzaVar.h(this.e3.getPaint().getColor());
                                        dzaVar.draw(canvas3);
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    cg4.f(e);
                                    this.e3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z252 = hi3Var3.m;
                                    int i292 = this.a3;
                                    float f322 = hi3Var3.l;
                                    if (!z252) {
                                    }
                                    if (!z10) {
                                    }
                                    z16 -= bm.M(X() ? 10.0f : 11.0f);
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
                                    if (ki3Var3.k4) {
                                    }
                                    aybVar3 = aybVar4;
                                    if (ki3Var3.b1) {
                                    }
                                    if (ki3Var3.j1 != 2) {
                                    }
                                    i7 = 17;
                                    if (ki3Var3.j4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!ki3Var3.y3) {
                                    }
                                    if (!ii6.a0) {
                                    }
                                    eyb.W0.setAlpha((int) (ki3Var3.x3 * 255.0f));
                                    rg0.r(ki3Var3.D3, ki3Var3.C3, eyb.W0);
                                    eyb.W0.draw(canvas3);
                                    float f3522 = ki3Var3.S3.e;
                                    if (ki3Var3.t3) {
                                    }
                                    ki3Var = ki3Var3;
                                    f10 = f16;
                                    if (ki3Var.H3) {
                                    }
                                    if (ki3Var.R1 > 0) {
                                    }
                                    q9dVar = ki3Var.t0;
                                    if (q9dVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = ki3Var.b2;
                                    imageReceiver = ki3Var.Y1;
                                    if (z5) {
                                    }
                                    z6 = ki3Var.x;
                                    ci3Var = ki3Var.u0;
                                    if (z6) {
                                    }
                                    if (ki3Var.b2) {
                                    }
                                    if (imageReceiver.R0) {
                                    }
                                    if (ki3Var.i0 > 0.0f) {
                                    }
                                    ki3Var2 = ki3Var;
                                    if (ki3Var2.C0 != 0.0f) {
                                    }
                                    if (ki3Var2.w1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (ki3Var2.s2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (ki3Var2.t1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = ki3Var2.y3;
                                    if (!z7) {
                                    }
                                    float f3622 = ki3Var2.x3;
                                    if (z7) {
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                f19 = M7;
                                rectF = rectF2;
                                aybVar4 = aybVar2;
                                ei3Var4 = ei3Var3;
                                hi3Var3 = hi3Var5;
                                i18 = alpha2;
                                f16 = 1.0f;
                                cg4.f(e);
                                this.e3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z2522 = hi3Var3.m;
                                int i2922 = this.a3;
                                float f3222 = hi3Var3.l;
                                if (!z2522) {
                                }
                                if (!z10) {
                                }
                                z16 -= bm.M(X() ? 10.0f : 11.0f);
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
                                if (ki3Var3.k4) {
                                }
                                aybVar3 = aybVar4;
                                if (ki3Var3.b1) {
                                }
                                if (ki3Var3.j1 != 2) {
                                }
                                i7 = 17;
                                if (ki3Var3.j4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!ki3Var3.y3) {
                                }
                                if (!ii6.a0) {
                                }
                                eyb.W0.setAlpha((int) (ki3Var3.x3 * 255.0f));
                                rg0.r(ki3Var3.D3, ki3Var3.C3, eyb.W0);
                                eyb.W0.draw(canvas3);
                                float f35222 = ki3Var3.S3.e;
                                if (ki3Var3.t3) {
                                }
                                ki3Var = ki3Var3;
                                f10 = f16;
                                if (ki3Var.H3) {
                                }
                                if (ki3Var.R1 > 0) {
                                }
                                q9dVar = ki3Var.t0;
                                if (q9dVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = ki3Var.b2;
                                imageReceiver = ki3Var.Y1;
                                if (z5) {
                                }
                                z6 = ki3Var.x;
                                ci3Var = ki3Var.u0;
                                if (z6) {
                                }
                                if (ki3Var.b2) {
                                }
                                if (imageReceiver.R0) {
                                }
                                if (ki3Var.i0 > 0.0f) {
                                }
                                ki3Var2 = ki3Var;
                                if (ki3Var2.C0 != 0.0f) {
                                }
                                if (ki3Var2.w1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (ki3Var2.s2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (ki3Var2.t1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z19) {
                                }
                                z7 = ki3Var2.y3;
                                if (!z7) {
                                }
                                float f36222 = ki3Var2.x3;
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
                    aybVar4 = aybVar2;
                    ei3Var4 = ei3Var3;
                    hi3Var3 = hi3Var5;
                    f16 = 1.0f;
                }
                canvas3.save();
                boolean z25222 = hi3Var3.m;
                int i29222 = this.a3;
                float f32222 = hi3Var3.l;
                z16 = !z25222 ? jo4.z(f16, f32222, f19, i29222) : e37.z(f16, f32222, f19, i29222);
                if (((!z10 && !hoa.l1) || X()) && T()) {
                    z16 -= bm.M(X() ? 10.0f : 11.0f);
                }
                canvas3.translate(this.d3, z16);
                staticLayout3 = this.f3;
                if (staticLayout3 != null && hi3Var3.l > 0.0f) {
                    int alpha32 = staticLayout3.getPaint().getAlpha();
                    this.f3.getPaint().setAlpha((int) (alpha32 * hi3Var3.l));
                    this.f3.draw(canvas3);
                    this.f3.getPaint().setAlpha(alpha32);
                }
                canvas3.restore();
                if (this.f3 != null && (((i17 = this.j2) >= 0 || (hi3Var3.l > 0.0f && (i17 = hi3Var3.n) >= 0)) && (s0 = eyb.s0(i17)) != null)) {
                    canvas3.save();
                    s0.b(hp2.o(eyb.t0(eyb.j9), (int) (Color.alpha(r4) * hi3Var3.l)));
                    boolean z262 = hi3Var3.m;
                    int i302 = this.a3;
                    float f332 = hi3Var3.l;
                    z17 = !z262 ? jo4.z(f16, f332, f19, i302) : e37.z(f16, f332, f19, i302);
                    if (((!z10 && !hoa.l1) || X()) && T()) {
                        z17 -= bm.M(X() ? 10.0f : 11.0f);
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
                aybVar4 = aybVar2;
                ei3Var4 = ei3Var3;
                hi3Var3 = hi3Var2;
                f16 = 1.0f;
            }
            if (this.h3 != null) {
                canvas3.save();
                if (this.b0 == null) {
                    this.b0 = new Paint(1);
                }
                nc1 nc1Var = this.c0;
                if (nc1Var == null) {
                    nc1Var = new nc1(this);
                    this.c0 = nc1Var;
                    z15 = false;
                    final boolean z27 = false ? 1 : 0;
                    nc1Var.h = new Runnable(this) { // from class: ai3
                        public final /* synthetic */ ki3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = z27;
                            ki3 ki3Var4 = this.b;
                            switch (b3) {
                                case 0:
                                    gi3 gi3Var = ki3Var4.d0;
                                    if (gi3Var != null) {
                                        gi3Var.o(ki3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    gi3 gi3Var2 = ki3Var4.d0;
                                    if (gi3Var2 != null) {
                                        gi3Var2.w(ki3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    final byte b3 = 1;
                    Runnable runnable = new Runnable(this) { // from class: ai3
                        public final /* synthetic */ ki3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            ki3 ki3Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    gi3 gi3Var = ki3Var4.d0;
                                    if (gi3Var != null) {
                                        gi3Var.o(ki3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    gi3 gi3Var2 = ki3Var4.d0;
                                    if (gi3Var2 != null) {
                                        gi3Var2.w(ki3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    nc1Var.l = true;
                    nc1Var.j = runnable;
                } else {
                    z15 = false;
                }
                if (this.f0 && this.M4 != 0 && ((i16 = this.j1) == 0 || i16 == 7 || i16 == 8)) {
                    int o = hp2.o(this.a0.getColor(), eyb.h1() ? 36 : 26);
                    nc1Var.g.setColor(o);
                    xv9 xv9Var = nc1Var.e;
                    if (xv9Var != null) {
                        eyb.F1(xv9Var, o, true);
                    }
                    nc1 nc1Var2 = this.c0;
                    nc1Var2.i = z15;
                    nc1Var2.c = z15 ? 1 : 0;
                    int i32 = this.M4;
                    if (i32 != 0 && i32 > 0) {
                        float f37 = this.a3;
                        if (((!z10 && !hoa.l1) || X()) && T()) {
                            f37 -= bm.M(X() ? 10.0f : 11.0f);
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
                    nc1 nc1Var3 = this.c0;
                    nc1Var3.c(canvas3, nc1Var3.g);
                    xv9 xv9Var2 = nc1Var3.e;
                    if (xv9Var2 != null) {
                        xv9Var2.draw(canvas3);
                    }
                    eyb.r1.setAlpha(sv7.I1);
                    rg0.s(eyb.r1, rectF4.right - bm.M(18.0f), ds1.y(rectF4.height(), eyb.r1.getIntrinsicHeight(), f13, rectF4.top));
                    eyb.r1.draw(canvas3);
                }
                canvas3.translate(this.c3, this.g3);
                ArrayList arrayList2 = this.l3;
                if (arrayList2.isEmpty()) {
                    b = 3;
                    this.h3.draw(canvas3);
                    StaticLayout staticLayout9 = this.h3;
                    bn.drawAnimatedEmojis(canvas3, staticLayout9, this.o3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, R(3, staticLayout9.getPaint().getColor()));
                } else {
                    try {
                        canvas3.save();
                        dza.d(canvas3, arrayList2);
                        this.h3.draw(canvas3);
                        staticLayout2 = this.h3;
                        b = 3;
                    } catch (Exception e6) {
                        e = e6;
                        b = 3;
                    }
                    try {
                        bn.drawAnimatedEmojis(canvas3, staticLayout2, this.o3, -0.075f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, R(3, staticLayout2.getPaint().getColor()));
                        canvas3.restore();
                        for (int i33 = z15 ? 1 : 0; i33 < arrayList2.size(); i33++) {
                            dza dzaVar2 = (dza) arrayList2.get(i33);
                            dzaVar2.h(this.h3.getPaint().getColor());
                            dzaVar2.draw(canvas3);
                        }
                    } catch (Exception e7) {
                        e = e7;
                        cg4.f(e);
                        canvas.restore();
                        z11 = z15;
                        if (this.J0 != 0) {
                        }
                        float f342222 = 12.5f;
                        if (ki3Var3.k4) {
                        }
                        aybVar3 = aybVar4;
                        if (ki3Var3.b1) {
                        }
                        if (ki3Var3.j1 != 2) {
                        }
                        i7 = 17;
                        if (ki3Var3.j4) {
                        }
                        z4 = z11 ? 1 : 0;
                        if (!ki3Var3.y3) {
                        }
                        if (!ii6.a0) {
                        }
                        eyb.W0.setAlpha((int) (ki3Var3.x3 * 255.0f));
                        rg0.r(ki3Var3.D3, ki3Var3.C3, eyb.W0);
                        eyb.W0.draw(canvas3);
                        float f352222 = ki3Var3.S3.e;
                        if (ki3Var3.t3) {
                        }
                        ki3Var = ki3Var3;
                        f10 = f16;
                        if (ki3Var.H3) {
                        }
                        if (ki3Var.R1 > 0) {
                        }
                        q9dVar = ki3Var.t0;
                        if (q9dVar != null) {
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                        z5 = ki3Var.b2;
                        imageReceiver = ki3Var.Y1;
                        if (z5) {
                        }
                        z6 = ki3Var.x;
                        ci3Var = ki3Var.u0;
                        if (z6) {
                            if (!ki3Var.y) {
                            }
                            if (!ki3Var.O0) {
                                float centerX = ci3Var.F.centerX() + bm.M(20.33f);
                                float centerY = ci3Var.F.centerY() + bm.M(19.0f);
                                dm0Var = ki3Var.D0;
                                if (dm0Var == null) {
                                }
                                bu3.d(dm0Var, centerX, centerY, i7);
                                canvas3.drawCircle(ki3Var.D0.getBounds().exactCenterX(), ki3Var.D0.getBounds().exactCenterY(), bm.M(8.0f), eyb.j0(eyb.u0(eyb.X5, aybVar3)));
                                ki3Var.D0.draw(canvas3);
                            }
                        }
                        if (ki3Var.b2) {
                        }
                        if (imageReceiver.R0) {
                            i9 = 1;
                        }
                        if (ki3Var.i0 > 0.0f) {
                        }
                        ki3Var2 = ki3Var;
                        if (ki3Var2.C0 != 0.0f) {
                        }
                        if (ki3Var2.w1 != 0.0f) {
                        }
                        if (z2) {
                            canvas3.save();
                            canvas3.translate(0.0f, (-ki3Var2.E3) - (ki3Var2.h * ki3Var2.i0));
                            canvas3.clipRect(0.0f, (f10 - ki3Var2.e2.J) * ki3Var2.getMeasuredHeight(), ki3Var2.getMeasuredWidth(), ki3Var2.getMeasuredHeight());
                            ki3Var2.e2.c(canvas3, r12);
                            canvas3.restore();
                        }
                        if (ki3Var2.s2) {
                        }
                        f11 = 0.0f;
                        i10 = 1;
                        if (ki3Var2.t1 != f11) {
                        }
                        canvas2 = canvas;
                        if (z19) {
                        }
                        z7 = ki3Var2.y3;
                        if (!z7) {
                        }
                        float f362222 = ki3Var2.x3;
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
                    H(i35, i34);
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
                        J(canvas, z32, z33, z14, false, f16 - this.y4);
                        J(canvas, z29, z30, z13, false, this.y4);
                    } else {
                        J(canvas, z29, z30, z13, true, this.y4);
                    }
                    ki3Var3 = this;
                    canvas3 = canvas;
                } else {
                    i8 = 4;
                    canvas3 = canvas;
                    J(canvas3, z29, z30, z31, false, 1.0f);
                    ki3Var3 = this;
                }
                ki3Var3.x4 = (ki3Var3.S2 ? 1 : 0) + (ki3Var3.Q2 ? 2 : z11 ? 1 : 0) + (ki3Var3.R2 ? i8 : z11 ? 1 : 0);
            } else {
                canvas3 = canvas;
                ki3Var3 = this;
                i8 = 4;
            }
            float f3422222 = 12.5f;
            if (ki3Var3.k4) {
                int M8 = bm.M((z10 || hoa.l1) ? 12.5f : 15.5f);
                if (((!z10 && !hoa.l1) || ki3Var3.X()) && ki3Var3.T()) {
                    M8 -= bm.M(9.0f);
                }
                om omVar = ki3Var3.o4;
                if (omVar != null) {
                    omVar.setBounds(ki3Var3.x2 - bm.M(19.0f), bm.M(-1.0f) + M8, ki3Var3.x2 - bm.M(2.0f), bm.M(16.0f) + M8);
                    aybVar3 = aybVar4;
                    omVar.k(Integer.valueOf(eyb.u0(eyb.t9, aybVar3)));
                    omVar.draw(canvas3);
                    boolean z34 = (!ki3Var3.b1 || ki3Var3.Z0 || ki3Var3.Q0) ? true : z11 ? 1 : 0;
                    if (ki3Var3.j1 != 2 || ((!z34 && ki3Var3.c1 <= 0.0f) || ki3Var3.j4 || !((b2 = ki3Var3.p4) == 0 || b2 == b))) {
                        i7 = 17;
                    } else {
                        float f39 = ki3Var3.c1;
                        if (z34) {
                            if (f39 != f16) {
                                float f40 = f39 + 0.10666667f;
                                ki3Var3.c1 = f40;
                                if (f40 > f16) {
                                    ki3Var3.c1 = f16;
                                } else {
                                    ki3Var3.invalidate();
                                }
                            }
                        } else if (f39 != 0.0f) {
                            float f41 = f39 - 0.10666667f;
                            ki3Var3.c1 = f41;
                            if (f41 < 0.0f) {
                                ki3Var3.c1 = 0.0f;
                            } else {
                                ki3Var3.invalidate();
                            }
                        }
                        float M9 = ((ki3Var3.l4 || ki3Var3.p4 == b) ? ki3Var3.I2 : ki3Var3.H2) - bm.M((z10 || hoa.l1) ? 0.0f : f16);
                        float M10 = bm.M(hoa.l1 ? 13.5f : 17.5f);
                        if (((!z10 && !hoa.l1) || ki3Var3.X()) && ki3Var3.T()) {
                            M10 -= bm.M(ki3Var3.X() ? 8.0f : 9.0f);
                        }
                        rg0.s(eyb.Z0, M9, M10);
                        rg0.s(eyb.a1, M9, M10);
                        i7 = 17;
                        bu3.d(eyb.b1, eyb.Z0.getBounds().exactCenterX() + bm.M(2.0f), eyb.Z0.getBounds().exactCenterY(), 17);
                        if (ki3Var3.c1 != f16) {
                            canvas3.save();
                            float f42 = ki3Var3.c1;
                            canvas3.scale(f42, f42, eyb.Z0.getBounds().centerX(), eyb.Z0.getBounds().centerY());
                            if (ki3Var3.Q0) {
                                eyb.b1.setAlpha((int) (ki3Var3.c1 * 255.0f));
                                eyb.b1.draw(canvas3);
                                eyb.b1.setAlpha(sv7.d4);
                            } else if (ki3Var3.b1) {
                                eyb.a1.setAlpha((int) (ki3Var3.c1 * 255.0f));
                                eyb.a1.draw(canvas3);
                                eyb.a1.setAlpha(sv7.d4);
                            } else {
                                eyb.Z0.setAlpha((int) (ki3Var3.c1 * 255.0f));
                                eyb.Z0.draw(canvas3);
                                eyb.Z0.setAlpha(sv7.d4);
                            }
                            canvas3.restore();
                        } else if (ki3Var3.Q0) {
                            eyb.b1.draw(canvas3);
                        } else if (ki3Var3.b1) {
                            eyb.a1.draw(canvas3);
                        } else {
                            eyb.Z0.draw(canvas3);
                        }
                    }
                    if (ki3Var3.j4) {
                        float M11 = bm.M((z10 || hoa.l1) ? 13.5f : 16.5f);
                        if (((!z10 && !hoa.l1) || ki3Var3.X()) && ki3Var3.T()) {
                            M11 -= bm.M(9.0f);
                        }
                        rg0.s(eyb.c1, ki3Var3.H2 - bm.M(f16), M11);
                        rg0.s(eyb.g1, ki3Var3.H2 - bm.M(f16), M11);
                        eyb.c1.draw(canvas3);
                        eyb.g1.draw(canvas3);
                        wbVar2 = wbVar;
                    } else if (ki3Var3.l4) {
                        int M12 = bm.M((z10 || hoa.l1) ? 12.5f : 15.5f);
                        if (((!z10 && !hoa.l1) || ki3Var3.X()) && ki3Var3.T()) {
                            M12 -= bm.M(9.0f);
                        }
                        om omVar2 = ki3Var3.n4;
                        if (omVar2 != null) {
                            wbVar2 = wbVar;
                            wbVar2.setTranslationX((f24 + ki3Var3.H2) - bm.M(2.0f));
                            wbVar2.setTranslationY((f9 + M12) - bm.M(4.0f));
                            if (ki3Var3.i0 > 0.0f) {
                                omVar2.setBounds(ki3Var3.H2 - bm.M(2.0f), M12 - bm.M(4.0f), bm.M(20.0f) + ki3Var3.H2, bm.M(22.0f) + (M12 - bm.M(4.0f)));
                                omVar2.draw(canvas3);
                                z12 = z11 ? 1 : 0;
                            } else {
                                z12 = true;
                            }
                            omVar2.k(Integer.valueOf(eyb.u0(eyb.t9, aybVar3)));
                        } else {
                            wbVar2 = wbVar;
                            Drawable drawable2 = wt8.d().e;
                            int M13 = ki3Var3.H2 - bm.M(f16);
                            if (!z10 && !hoa.l1) {
                                f3422222 = 15.5f;
                            }
                            rg0.r(M13, bm.M(f3422222), drawable2);
                            drawable2.draw(canvas3);
                            z12 = z11 ? 1 : 0;
                        }
                        z4 = z12;
                        if (!ki3Var3.y3 || ki3Var3.x3 != 0.0f) {
                            if (!ii6.a0) {
                                Paint paintReorderGradient = ki3Var3.getPaintReorderGradient();
                                paintReorderGradient.setAlpha((int) (ki3Var3.x3 * 255.0f));
                                canvas3.save();
                                canvas3.translate(ki3Var3.D3 - bm.M(f15), ki3Var3.C3);
                                float f43 = f15;
                                canvas.drawRect(0.0f, 0.0f, qs9.f(f43, ki3Var3.D3, ki3Var3.getMeasuredWidth()), bm.M(f43), paintReorderGradient);
                                canvas3 = canvas;
                                canvas3.restore();
                            }
                            eyb.W0.setAlpha((int) (ki3Var3.x3 * 255.0f));
                            rg0.r(ki3Var3.D3, ki3Var3.C3, eyb.W0);
                            eyb.W0.draw(canvas3);
                        }
                        float f3522222 = ki3Var3.S3.e;
                        if (ki3Var3.t3) {
                            RectF rectF5 = rectF;
                            if (((ki3Var3.G3 || ki3Var3.b4) && ki3Var3.L3) || ki3Var3.V3 != f16 || ki3Var3.c4 || ki3Var3.W3 != f16 || ki3Var3.d4 || f3522222 > 0.0f) {
                                boolean U = ki3Var3.U();
                                canvas3 = canvas;
                                f10 = f16;
                                K(canvas3, U, ki3Var3.M3, ki3Var3.N3, ki3Var3.Q3, 1.0f, false);
                                ki3Var = this;
                                if (ki3Var.b4) {
                                    eyb.t0.setAlpha((int) ((f10 - ki3Var.x3) * 255.0f));
                                    if (ki3Var.i4 != null) {
                                        rectF5.set(ki3Var.e4, ki3Var.M3, bm.M(12.666f) + r1 + ki3Var.h4, bm.M(20.666f) + ki3Var.M3);
                                        canvas3.drawRoundRect(rectF5, rectF5.height() / 2.0f, rectF5.height() / 2.0f, (!U || ki3Var.k1 == 0) ? eyb.t0 : eyb.v0);
                                        eyb.J0.setAlpha((int) ((f10 - ki3Var.x3) * 255.0f));
                                        canvas3.save();
                                        canvas3.translate(bm.M(6.333f) + ki3Var.e4, bm.M(4.0f) + ki3Var.M3);
                                        ki3Var.i4.draw(canvas3);
                                        canvas3.restore();
                                    } else {
                                        Drawable drawable3 = eyb.k1;
                                        drawable3.setAlpha((int) ((f10 - ki3Var.x3) * 255.0f));
                                        bu3.d(drawable3, bm.M(10.333f) + ki3Var.e4, bm.M(10.333f) + ki3Var.M3, i7);
                                        drawable3.draw(canvas3);
                                    }
                                }
                                if (ki3Var.c4 || ki3Var.W3 != f10) {
                                    f17 = 10.333f;
                                    rectF5.set(ki3Var.f4, ki3Var.M3, bm.M(20.666f) + r1, bm.M(20.666f) + ki3Var.M3);
                                    float f44 = ki3Var.W3;
                                    if (f44 == f10) {
                                        f44 = f10;
                                    } else if (!ki3Var.c4) {
                                        f44 = f10 - f44;
                                    }
                                    Drawable drawable4 = U ? eyb.o1 : eyb.l1;
                                    drawable4.setAlpha((int) ((f10 - ki3Var.x3) * 255.0f));
                                    bu3.d(drawable4, bm.M(10.333f) + r1, bm.M(10.333f) + ki3Var.M3, i7);
                                    bu3.b(canvas3, drawable4, f44);
                                } else {
                                    f17 = 10.333f;
                                }
                                if ((ki3Var.d4 || f3522222 > 0.0f) && f3522222 != 0.0f) {
                                    rectF5.set(ki3Var.g4, ki3Var.M3, bm.M(20.666f) + r1, bm.M(20.666f) + ki3Var.M3);
                                    Drawable drawable5 = U ? eyb.p1 : eyb.m1;
                                    drawable5.setAlpha((int) ((f10 - ki3Var.x3) * 255.0f));
                                    bu3.d(drawable5, bm.M(f17) + r1, bm.M(f17) + ki3Var.M3, i7);
                                    bu3.b(canvas3, drawable5, f3522222);
                                }
                                if (ki3Var.H3) {
                                    if (ki3Var.J3 == null) {
                                        ki3Var.J3 = (LayerDrawable) ki3Var.getContext().getDrawable(R.drawable.dialog_gram_transfer).mutate();
                                    }
                                    int u012 = eyb.u0(ki3Var.U() ? eyb.P8 : eyb.O8, aybVar3);
                                    if (ki3Var.K3 != u012) {
                                        Drawable drawable6 = ki3Var.J3.getDrawable(z11 ? 1 : 0);
                                        ki3Var.K3 = u012;
                                        drawable6.setColorFilter(new PorterDuffColorFilter(u012, PorterDuff.Mode.SRC_IN));
                                    }
                                    int M14 = ((bm.M(20.666f) - bm.M(28.0f)) / 2) + ki3Var.M3;
                                    LayerDrawable layerDrawable = ki3Var.J3;
                                    int i37 = ki3Var.I3;
                                    layerDrawable.setBounds(i37, M14, bm.M(28.0f) + i37, bm.M(28.0f) + M14);
                                    ki3Var.J3.setAlpha((int) ((f10 - ki3Var.x3) * 255.0f));
                                    ki3Var.J3.draw(canvas3);
                                }
                                if (ki3Var.R1 > 0) {
                                    float f45 = hi3Var3.l;
                                    if (f45 != f10) {
                                        if (f45 > 0.0f) {
                                            canvas.saveLayerAlpha(0.0f, 0.0f, ki3Var.getWidth(), ki3Var.getHeight(), (int) ((f10 - f45) * 255.0f), 31);
                                            canvas3 = canvas;
                                            if (hi3Var3.m) {
                                                M = -bm.M(14.0f);
                                                f18 = hi3Var3.l;
                                            } else {
                                                M = bm.M(14.0f);
                                                f18 = hi3Var3.l;
                                            }
                                            canvas3.translate(0.0f, M * f18);
                                        }
                                        for (int i38 = z11 ? 1 : 0; i38 < ki3Var.R1; i38++) {
                                            if (ki3Var.U1[i38]) {
                                                if (ki3Var.T1 == null) {
                                                    Paint paint3 = new Paint(1);
                                                    ki3Var.T1 = paint3;
                                                    paint3.setShadowLayer(bm.M(1.34f), 0.0f, bm.M(0.34f), 402653184);
                                                    ki3Var.T1.setColor(z11 ? 1 : 0);
                                                }
                                                RectF rectF6 = bm.P;
                                                ImageReceiver[] imageReceiverArr = ki3Var.V1;
                                                ImageReceiver imageReceiver2 = imageReceiverArr[i38];
                                                rectF6.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), imageReceiverArr[i38].x());
                                                imageReceiverArr[i38].g(canvas3);
                                                if (ki3Var.X1[i38]) {
                                                    Path path = ki3Var.v0;
                                                    if (path == null) {
                                                        ki3Var.v0 = new Path();
                                                    } else {
                                                        path.rewind();
                                                    }
                                                    Path path2 = ki3Var.v0;
                                                    int[] iArr = imageReceiverArr[i38].X0;
                                                    path2.addRoundRect(rectF6, iArr[z11 ? 1 : 0], iArr[1], Path.Direction.CW);
                                                    canvas3.save();
                                                    canvas3.clipPath(ki3Var.v0);
                                                    dza dzaVar3 = ki3Var.w0;
                                                    if (dzaVar3 == null) {
                                                        dzaVar3 = new dza();
                                                        ki3Var.w0 = dzaVar3;
                                                    }
                                                    dzaVar3.h(hp2.o(-1, 82));
                                                    dza dzaVar4 = ki3Var.w0;
                                                    ImageReceiver imageReceiver3 = imageReceiverArr[i38];
                                                    dzaVar4.setBounds((int) imageReceiver3.L0, (int) imageReceiver3.M0, (int) imageReceiver3.w(), (int) imageReceiverArr[i38].x());
                                                    ki3Var.w0.draw(canvas3);
                                                    ki3Var.invalidate();
                                                    canvas3.restore();
                                                }
                                                if (ki3Var.W1[i38]) {
                                                    rg0.r((int) (imageReceiverArr[i38].r() - (eyb.R0.getIntrinsicWidth() / 2)), (int) (imageReceiverArr[i38].s() - (eyb.R0.getIntrinsicHeight() / 2)), eyb.R0);
                                                    eyb.R0.draw(canvas3);
                                                }
                                            }
                                        }
                                        if (hi3Var3.l > 0.0f) {
                                            canvas3.restore();
                                        }
                                    }
                                }
                                q9dVar = ki3Var.t0;
                                if (q9dVar != null && !q9dVar.i()) {
                                    canvas3.save();
                                    canvas3.translate(ki3Var.Y2, (ki3Var.getMeasuredHeight() - bm.M(21.66f)) - (ki3Var.s2 ? 1 : 0));
                                    ki3Var.t0.e(canvas3, ki3Var.Z2 - ki3Var.Y2);
                                    canvas3.restore();
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                    canvas3.restoreToCount(i15);
                                    r12 = z11;
                                }
                            } else {
                                if (ki3Var3.E1) {
                                    canvas3.save();
                                    float a = ki3Var3.F1.a(0.05f);
                                    RectF rectF7 = ki3Var3.H1;
                                    canvas3.scale(a, a, rectF7.centerX(), rectF7.centerY());
                                    ki3Var3.G1.setColor(eyb.u0(eyb.xi, aybVar3));
                                    canvas3.drawRoundRect(rectF7, rectF7.height() / 2.0f, rectF7.height() / 2.0f, ki3Var3.G1);
                                    vub vubVar = ki3Var3.I1;
                                    if (vubVar != null) {
                                        vubVar.c(rectF7.left + bm.M(13.0f), rectF7.centerY(), 1.0f, eyb.u0(eyb.Bi, aybVar3), canvas);
                                    }
                                    canvas.restore();
                                }
                                canvas3 = canvas;
                            }
                        } else {
                            eyb.V0.setAlpha((int) ((f16 - ki3Var3.x3) * 255.0f));
                            RectF rectF8 = rectF;
                            rectF8.set(ki3Var3.v3, ki3Var3.u3, bm.M(20.666f) + r0, bm.M(20.666f) + ki3Var3.u3);
                            float f46 = bm.p * 10.5f;
                            canvas3.drawRoundRect(rectF8, f46, f46, eyb.u0);
                            rg0.r(bm.M(4.5f) + ki3Var3.v3, bm.M(5.0f) + ki3Var3.u3, eyb.V0);
                            eyb.V0.draw(canvas3);
                        }
                        ki3Var = ki3Var3;
                        f10 = f16;
                        if (ki3Var.H3) {
                        }
                        if (ki3Var.R1 > 0) {
                        }
                        q9dVar = ki3Var.t0;
                        if (q9dVar != null) {
                            canvas3.save();
                            canvas3.translate(ki3Var.Y2, (ki3Var.getMeasuredHeight() - bm.M(21.66f)) - (ki3Var.s2 ? 1 : 0));
                            ki3Var.t0.e(canvas3, ki3Var.Z2 - ki3Var.Y2);
                            canvas3.restore();
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                    } else {
                        wbVar2 = wbVar;
                        if (ki3Var3.p4 != 0) {
                            int M15 = bm.M((z10 || hoa.l1) ? 12.0f : 15.0f);
                            if (((!z10 && !hoa.l1) || ki3Var3.X()) && ki3Var3.T()) {
                                M15 -= bm.M(9.0f);
                            }
                            byte b4 = ki3Var3.p4;
                            w2a w2aVar = b4 != 1 ? b4 != b ? eyb.e1 : eyb.f1 : eyb.d1;
                            rg0.r(ki3Var3.H2, M15, w2aVar);
                            w2aVar.draw(canvas3);
                        }
                    }
                    z4 = z11 ? 1 : 0;
                    if (!ki3Var3.y3) {
                    }
                    if (!ii6.a0) {
                    }
                    eyb.W0.setAlpha((int) (ki3Var3.x3 * 255.0f));
                    rg0.r(ki3Var3.D3, ki3Var3.C3, eyb.W0);
                    eyb.W0.draw(canvas3);
                    float f35222222 = ki3Var3.S3.e;
                    if (ki3Var3.t3) {
                    }
                    ki3Var = ki3Var3;
                    f10 = f16;
                    if (ki3Var.H3) {
                    }
                    if (ki3Var.R1 > 0) {
                    }
                    q9dVar = ki3Var.t0;
                    if (q9dVar != null) {
                    }
                    i15 = i13;
                    r12 = z11;
                    if (i15 != -1) {
                    }
                }
            }
            aybVar3 = aybVar4;
            if (ki3Var3.b1) {
            }
            if (ki3Var3.j1 != 2) {
            }
            i7 = 17;
            if (ki3Var3.j4) {
            }
            z4 = z11 ? 1 : 0;
            if (!ki3Var3.y3) {
            }
            if (!ii6.a0) {
            }
            eyb.W0.setAlpha((int) (ki3Var3.x3 * 255.0f));
            rg0.r(ki3Var3.D3, ki3Var3.C3, eyb.W0);
            eyb.W0.draw(canvas3);
            float f352222222 = ki3Var3.S3.e;
            if (ki3Var3.t3) {
            }
            ki3Var = ki3Var3;
            f10 = f16;
            if (ki3Var.H3) {
            }
            if (ki3Var.R1 > 0) {
            }
            q9dVar = ki3Var.t0;
            if (q9dVar != null) {
            }
            i15 = i13;
            r12 = z11;
            if (i15 != -1) {
            }
        } else {
            ki3Var = this;
            i7 = 17;
            aybVar3 = aybVar2;
            ei3Var4 = ei3Var3;
            wbVar2 = wbVar;
            r12 = 0;
            f10 = 1.0f;
            i8 = 4;
            z4 = false;
            i9 = 0;
        }
        z5 = ki3Var.b2;
        imageReceiver = ki3Var.Y1;
        if (z5) {
            canvas3.save();
            float interpolation2 = ei3Var4.getInterpolation(ki3Var.c2 / 170.0f) + f10;
            canvas3.scale(interpolation2, interpolation2, imageReceiver.r(), imageReceiver.s());
        }
        z6 = ki3Var.x;
        ci3Var = ki3Var.u0;
        if (z6 && (!ki3Var.P || (tL_forumTopic2 = ki3Var.N) == null || tL_forumTopic2.id != 1 || (l79Var = ki3Var.e2) == null || !l79Var.X || l79Var.Y)) {
            if (!ki3Var.y) {
                vg8 vg8Var = ki3Var.Z1;
                if (vg8Var == null) {
                    vg8Var = new vg8();
                    ki3Var.Z1 = vg8Var;
                }
                vg8Var.a((int) ci3Var.F.centerX(), (int) ci3Var.F.centerY(), (int) (ci3Var.F.width() / 2.0f));
                canvas3.save();
                canvas3.clipPath(ki3Var.Z1);
                imageReceiver.k0(ci3Var.F);
                imageReceiver.g(canvas3);
                canvas3.restore();
            } else if (ki3Var.E) {
                bu3.f(imageReceiver, bm.O(f10) + ci3Var.F.centerX(), ci3Var.F.centerY(), bm.M(48.0f), bm.M(48.0f));
                bu3.a(canvas3, eyb.P0, imageReceiver.r(), imageReceiver.s(), bm.M(48.0f));
                imageReceiver.g(canvas3);
            } else {
                boolean z35 = ki3Var.F;
                ci3Var.r = (z35 || ki3Var.J0 != 0) ? true : r12;
                int i39 = ci3Var.z;
                if (z35) {
                    ci3Var.z = 1;
                }
                sgb.h(ki3Var.H0, canvas3, imageReceiver, ci3Var);
                if (ci3Var.w) {
                    ki3Var.F();
                }
                ci3Var.z = i39;
            }
            if (!ki3Var.O0 && ((((chat = ki3Var.g2) != null && chat.linked_community_id != 0) || ((user = ki3Var.f2) != null && user.linked_community_id != 0)) && !ki3Var.E && ki3Var.N0 && !ki3Var.V())) {
                float centerX2 = ci3Var.F.centerX() + bm.M(20.33f);
                float centerY2 = ci3Var.F.centerY() + bm.M(19.0f);
                dm0Var = ki3Var.D0;
                if (dm0Var == null) {
                    dm0Var = new dm0();
                    ki3Var.D0 = dm0Var;
                }
                bu3.d(dm0Var, centerX2, centerY2, i7);
                canvas3.drawCircle(ki3Var.D0.getBounds().exactCenterX(), ki3Var.D0.getBounds().exactCenterY(), bm.M(8.0f), eyb.j0(eyb.u0(eyb.X5, aybVar3)));
                ki3Var.D0.draw(canvas3);
            }
        }
        if (ki3Var.b2) {
            canvas3.restore();
        }
        if (imageReceiver.R0 && I(canvas)) {
            i9 = 1;
        }
        if (ki3Var.i0 > 0.0f || ki3Var.J0 != 0) {
            ki3Var2 = ki3Var;
        } else {
            boolean U2 = ki3Var.U();
            RectF rectF9 = ci3Var.F;
            int width = (int) (((rectF9.width() + rectF9.left) - ki3Var.O3) - bm.M(5.0f));
            RectF rectF10 = ci3Var.F;
            K(canvas3, U2, (int) ((ci3Var.F.height() + imageReceiver.M0) - bm.M(22.0f)), width, (int) (((rectF10.width() + rectF10.left) - ki3Var.P3) - bm.M(5.0f)), ki3Var.i0, true);
            ki3Var2 = this;
        }
        if (ki3Var2.C0 != 0.0f) {
            canvas3.restore();
        }
        if (ki3Var2.w1 != 0.0f) {
            canvas3.restore();
        }
        if (z2 && ((ki3Var2.J0 != 0 || (ki3Var2.P && (tL_forumTopic = ki3Var2.N) != null && tL_forumTopic.id == 1)) && ki3Var2.w1 == 0.0f && ki3Var2.e2 != null)) {
            canvas3.save();
            canvas3.translate(0.0f, (-ki3Var2.E3) - (ki3Var2.h * ki3Var2.i0));
            canvas3.clipRect(0.0f, (f10 - ki3Var2.e2.J) * ki3Var2.getMeasuredHeight(), ki3Var2.getMeasuredWidth(), ki3Var2.getMeasuredHeight());
            ki3Var2.e2.c(canvas3, r12);
            canvas3.restore();
        }
        if (ki3Var2.s2) {
            int M16 = (ki3Var2.t2 || (ki3Var2.J0 != 0 && ki3Var2.m1)) ? r12 : bm.M(ki3Var2.I);
            if (ki3Var2.i0 != f10) {
                int alpha4 = eyb.h0.getAlpha();
                float f47 = ki3Var2.i0;
                if (f47 != 0.0f) {
                    eyb.h0.setAlpha((int) ((f10 - f47) * alpha4));
                }
                i10 = 1;
                float measuredHeight = (ki3Var2.getMeasuredHeight() - 1) - (ki3Var2.h * ki3Var2.i0);
                if (ii6.a0) {
                    canvas.drawLine(0.0f, measuredHeight, ki3Var2.getMeasuredWidth() - M16, measuredHeight, eyb.h0);
                } else {
                    canvas.drawLine(M16, measuredHeight, ki3Var2.getMeasuredWidth(), measuredHeight, eyb.h0);
                }
                f11 = 0.0f;
                if (ki3Var2.i0 != 0.0f) {
                    eyb.h0.setAlpha(alpha4);
                }
                if (ki3Var2.t1 != f11) {
                    if (Build.VERSION.SDK_INT != 24) {
                        canvas.restore();
                    } else {
                        eyb.s0.setColor(eyb.u0(eyb.X5, aybVar3));
                        canvas.drawRect(0.0f, 0.0f, ki3Var2.getMeasuredWidth(), ki3Var2.u1 * ki3Var2.t1, eyb.s0);
                        canvas.drawRect(0.0f, ki3Var2.getMeasuredHeight() - ((int) (ki3Var2.v1 * ki3Var2.t1)), ki3Var2.getMeasuredWidth(), ki3Var2.getMeasuredHeight(), eyb.s0);
                        canvas2 = canvas;
                        if (z19) {
                            float f48 = f10 - f20;
                            int measuredHeight2 = (int) (ki3Var2.getMeasuredHeight() * f48);
                            int t0 = eyb.t0(eyb.X5);
                            GradientDrawable gradientDrawable = ki3Var2.O4;
                            if (gradientDrawable == null) {
                                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, null);
                                ki3Var2.O4 = gradientDrawable;
                            }
                            if (ki3Var2.P4 != t0) {
                                ki3Var2.P4 = t0;
                                gradientDrawable.setColors(new int[]{t0, 16777215 & t0});
                            }
                            float a2 = o4f.a((f48 - 0.05f) * 10.0f, 0.0f, f10);
                            ki3Var2.O4.setBounds(r12, measuredHeight2, ki3Var2.getMeasuredWidth(), bm.M(6.0f) + measuredHeight2);
                            ki3Var2.O4.setAlpha((int) (a2 * 255.0f));
                            ki3Var2.O4.draw(canvas2);
                            canvas2.restore();
                        }
                        z7 = ki3Var2.y3;
                        if (!z7 || ki3Var2.x3 != 0.0f) {
                            float f3622222 = ki3Var2.x3;
                            if (z7) {
                                f12 = 0.0f;
                                if (f3622222 > 0.0f) {
                                    float f49 = f3622222 - 0.09411765f;
                                    ki3Var2.x3 = f49;
                                    if (f49 < 0.0f) {
                                        ki3Var2.x3 = 0.0f;
                                    }
                                    i9 = i10;
                                }
                                z8 = ki3Var2.m1;
                                float f50 = ki3Var2.D1;
                                if (!z8) {
                                    if (f50 > f12) {
                                        float f51 = f50 - 0.069565214f;
                                        ki3Var2.D1 = f51;
                                        if (f51 < f12) {
                                            ki3Var2.D1 = f12;
                                            f51 = 0.0f;
                                        }
                                        ad0 ad0Var = ki3Var2.a2;
                                        if (ad0Var.n == 2) {
                                            ad0Var.o = f73.h.getInterpolation(f51);
                                        }
                                        i9 = i10;
                                    }
                                    if (ki3Var2.b2) {
                                        float f52 = ki3Var2.c2 + 16.0f;
                                        ki3Var2.c2 = f52;
                                        if (f52 >= 170.0f) {
                                            ki3Var2.c2 = 170.0f;
                                            ki3Var2.b2 = r12;
                                        }
                                        i9 = i10;
                                    }
                                    z9 = ki3Var2.A1;
                                    float f53 = ki3Var2.C1;
                                    if (z9) {
                                        if (f53 == 1.0f) {
                                            ki3Var2.C1 = 0.0f;
                                            i9 = i10;
                                        }
                                        float f54 = ki3Var2.B1;
                                        if (f54 > 0.0f) {
                                            float f55 = f54 - 0.053333335f;
                                            ki3Var2.B1 = f55;
                                            if (f55 < 0.0f) {
                                                ki3Var2.B1 = 0.0f;
                                            }
                                        }
                                        i10 = i9;
                                    } else {
                                        if (f53 < 1.0f) {
                                            float f56 = f53 + 0.09411765f;
                                            ki3Var2.C1 = f56;
                                            if (f56 > 1.0f) {
                                                ki3Var2.C1 = 1.0f;
                                                i9 = i10;
                                            }
                                        }
                                        float f57 = ki3Var2.B1;
                                        if (f57 < 1.0f) {
                                            float f58 = f57 + 0.053333335f;
                                            ki3Var2.B1 = f58;
                                            if (f58 > 1.0f) {
                                                ki3Var2.B1 = 1.0f;
                                            }
                                        }
                                        i10 = i9;
                                    }
                                    wbVar2.setVisibility(!z4 ? r12 : i8);
                                    if (i10 == 0) {
                                        ki3Var2.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                if (f50 < 1.0f) {
                                    float f59 = f50 + 0.069565214f;
                                    ki3Var2.D1 = f59;
                                    if (f59 > 1.0f) {
                                        ki3Var2.D1 = 1.0f;
                                        f59 = 1.0f;
                                    }
                                    ad0 ad0Var2 = ki3Var2.a2;
                                    if (ad0Var2.n == 2) {
                                        ad0Var2.o = f73.h.getInterpolation(f59);
                                    }
                                    i9 = i10;
                                }
                                if (ki3Var2.b2) {
                                }
                                z9 = ki3Var2.A1;
                                float f532 = ki3Var2.C1;
                                if (z9) {
                                }
                                wbVar2.setVisibility(!z4 ? r12 : i8);
                                if (i10 == 0) {
                                }
                            } else if (f3622222 < 1.0f) {
                                float f60 = f3622222 + 0.09411765f;
                                ki3Var2.x3 = f60;
                                if (f60 > 1.0f) {
                                    ki3Var2.x3 = 1.0f;
                                }
                                i9 = i10;
                            }
                        }
                        f12 = 0.0f;
                        z8 = ki3Var2.m1;
                        float f502 = ki3Var2.D1;
                        if (!z8) {
                        }
                    }
                }
                canvas2 = canvas;
                if (z19) {
                }
                z7 = ki3Var2.y3;
                if (!z7) {
                }
                float f36222222 = ki3Var2.x3;
                if (z7) {
                }
            }
        }
        f11 = 0.0f;
        i10 = 1;
        if (ki3Var2.t1 != f11) {
        }
        canvas2 = canvas;
        if (z19) {
        }
        z7 = ki3Var2.y3;
        if (!z7) {
        }
        float f362222222 = ki3Var2.x3;
        if (z7) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        l79 l79Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (W() && (l79Var = this.e2) != null && hoa.m1 && l79Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!W() && this.D4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_chat_preview, ii6.M0(2131754936, null)));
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
            int M2 = bm.M(b - ((z2 || hoa.l1) ? (byte) 29 : (byte) 27));
            if (this.k0) {
                i5 = bm.M(8.0f);
                M = (getMeasuredHeight() - this.q2.getMeasuredHeight()) >> 1;
            } else {
                if (ii6.a0) {
                    M2 = (i3 - i) - M2;
                }
                int i6 = M2;
                M = bm.M(this.U + ((z2 || hoa.l1) ? 6 : 0));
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
                z();
            } catch (Exception e) {
                cg4.g(e, true);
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
            setMeasuredDimension(size, bm.M(((z || hoa.l1) ? this.K : this.J) + ((!T() || ((z || hoa.l1) && !X())) ? (byte) 0 : X() ? this.M : this.L)) + (this.s2 ? 1 : 0));
            this.Q = false;
            if (this.P && !T()) {
                z();
                if (this.R) {
                    this.Q = true;
                    z();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), G());
        this.u1 = 0;
        this.v1 = getMeasuredHeight();
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        bb7 captionMessage;
        TLRPC.User X1;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.L0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.J0 == 1) {
            sb.append(ii6.M0(2131754121, null));
            sb.append(". ");
        } else {
            if (this.h2 != null) {
                sb.append(ii6.M0(2131754772, null));
                sb.append(". ");
            }
            if (!this.P || this.N == null) {
                TLRPC.User user = this.f2;
                if (user != null) {
                    if (tlc.B(user)) {
                        sb.append(ii6.M0(2131745906, null));
                    } else if (tlc.u(this.f2)) {
                        sb.append(ii6.M0(2131754237, null));
                    } else {
                        if (this.f2.bot) {
                            sb.append(ii6.M0(2131753143, null));
                            sb.append(". ");
                        }
                        TLRPC.User user2 = this.f2;
                        if (user2.self) {
                            sb.append(ii6.M0(2131745541, null));
                        } else {
                            sb.append(by2.m(0, user2.first_name, user2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    TLRPC.Chat chat = this.g2;
                    if (chat != null) {
                        if (chat.broadcast) {
                            sb.append(ii6.M0(2131754900, null));
                        } else {
                            sb.append(ii6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.g2.title);
                        sb.append(". ");
                    }
                }
            } else {
                sb.append(ii6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.N.title);
                sb.append(". ");
            }
        }
        if (this.j4) {
            sb.append(ii6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.Z0) {
            sb.append(ii6.M0(2131754824, null));
            sb.append(". ");
        }
        if (Y()) {
            sb.append(ii6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.S0;
        if (i > 0) {
            sb.append(ii6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.U0;
        if (i2 > 0) {
            sb.append(ii6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.V0 > 0) {
            sb.append(ii6.M0(2131754836, null));
            sb.append(". ");
        }
        bb7 bb7Var = this.f1;
        if (bb7Var == null || this.J0 != 0) {
            accessibilityEvent.setContentDescription(sb);
            setContentDescription(sb);
            return;
        }
        int i3 = this.R0;
        if (i3 == 0) {
            i3 = bb7Var.k.date;
        }
        String s = ii6.s(i3, true);
        if (this.f1.P3()) {
            sb.append(ii6.a0("AccDescrSentDate", null, 2131754760, s));
        } else {
            sb.append(ii6.a0("AccDescrReceivedDate", null, 2131754784, s));
        }
        sb.append(". ");
        if (this.g2 != null && !this.f1.P3() && this.f1.r3() && this.f1.k.action == null && (X1 = mj7.s1(this.F0).X1(Long.valueOf(this.f1.k.from_id.user_id))) != null) {
            sb.append(by2.m(0, X1.first_name, X1.last_name));
            sb.append(". ");
        }
        if (this.h2 == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f1.v);
            if (!this.f1.H3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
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
            gi3 gi3Var = this.d0;
            if (gi3Var == null || gi3Var.l()) {
                if (this.E1) {
                    boolean contains = this.H1.contains(motionEvent.getX(), motionEvent.getY());
                    int action = motionEvent.getAction();
                    e61 e61Var = this.F1;
                    if (action == 0 || motionEvent.getAction() == 2) {
                        e61Var.c(contains);
                    } else {
                        if (e61Var.i && motionEvent.getAction() == 1) {
                            bi3 bi3Var = this.K1;
                            if (bi3Var != null) {
                                bi3Var.a(this.f2);
                            }
                            e61Var.c(false);
                            return true;
                        }
                        if (e61Var.i && motionEvent.getAction() == 3) {
                            e61Var.c(false);
                            return true;
                        }
                    }
                }
                if (this.f0) {
                    nc1 nc1Var = this.c0;
                    if (nc1Var != null) {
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

    public void setArchivedPullAnimation(l79 l79Var) {
        this.e2 = l79Var;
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
        z();
        requestLayout();
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.I0 = str;
    }

    public void setDialog(fi3 fi3Var) {
        this.G0 = fi3Var;
        this.l1 = 0;
        i0(0, true);
        D();
        B();
        A();
        F();
    }

    public void setDialogCellDelegate(gi3 gi3Var) {
        this.d0 = gi3Var;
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
            this.I1 = new vub(ii6.M0(2131752998, null), 14.0f, bm.o());
        }
        this.E1 = z;
        this.F1.c(false);
    }

    public void setPinForced(boolean z) {
        this.B3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            z();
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
        eb9 eb9Var = this.y1;
        if (eb9Var != null && f == 0.0f) {
            eb9Var.P(true, 0.0f);
            this.z1 = false;
            this.m1 = hoa.m1;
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
            if (z != z2 && this.m1 == hoa.m1) {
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

    @Override // xxb
    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.H0 == 0 && this.G0 == null) {
                    return;
                }
                i0(0, true);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final CharSequence y(CharSequence charSequence) {
        if (this.R1 <= 0) {
            return charSequence;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.insert(0, (CharSequence) " ");
        valueOf.setSpan(new ii3(bm.M(((this.L4 + 2) * this.R1) + 3)), 0, 1, 33);
        return valueOf;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(143:15|(1:17)|18|(1:2027)(1:24)|25|(1:2026)(1:29)|30|(1:32)|33|(1:2025)(1:37)|38|(1:40)|41|(1:43)(1:2018)|44|(7:46|(1:48)|49|50|(1:52)|53|54)(1:2017)|55|(1:57)(1:2016)|58|(9:60|(2:62|(2:974|(1:976)(1:977))(2:66|(1:68)(1:973)))(4:978|(1:995)(1:982)|983|(2:991|(1:993)(1:994))(2:987|(1:989)(1:990)))|69|(3:71|(1:73)(4:960|(1:962)|963|(1:968)(1:967))|74)(3:969|(1:971)|972)|75|(1:77)(1:959)|78|(1:80)(1:(1:957)(1:958))|81)(38:996|(2:2012|(1:2014)(1:2015))(2:1000|(1:1002)(1:2011))|1003|(1:(2:1006|(2:1014|(1:1016)(1:1017))(2:1010|(1:1012)(1:1013))))(1:(37:1931|(3:1933|(1:1935)(2:1942|(1:1944)(2:1945|(1:1947)(5:1948|(1:1960)(1:1952)|1953|(1:1959)(1:1957)|1958)))|1936)(2:1961|(8:1963|(1:1965)(2:1983|(1:1985)(12:1986|(2:1988|(2:1990|(6:1992|1967|(2:1969|(2:1971|(3:1975|1976|(2:1978|(1:1980)(1:1981)))))|1982|1976|(0)))(1:2008))(1:2009)|1993|(1:2007)(1:1997)|1998|(1:2006)(1:2004)|2005|1967|(0)|1982|1976|(0)))|1966|1967|(0)|1982|1976|(0))(1:2010))|1937|(1:1941)|1019|(1:1023)|1024|(6:1026|(1:1028)(1:1913)|1029|(1:1031)(1:1912)|1032|(1:1036))(2:1914|(5:1919|(1:1921)(1:1927)|1922|(1:1924)(1:1926)|1925)(1:1918))|1037|(27:1039|(1:(2:1044|(22:1046|(1:1048)|1050|1051|(11:1053|(1:1055)(1:1297)|1056|(3:(1:1059)|1060|(1:1062))|1063|(1:1065)(1:1296)|1066|(1:1068)(1:1295)|1069|(2:1071|(1:1074))|1075)(2:1298|(1:1300)(3:(6:1302|(1:1304)(1:1884)|1305|(1:1307)(1:1883)|(1:1309)(1:1882)|1310)(1:1885)|1311|(4:1830|(7:1846|(2:1874|(1:1876)(1:(2:1878|(1:1880))(1:1881)))(1:1850)|1851|(2:1853|(3:1857|(1:1859)(1:1861)|1860))(2:1871|(1:1873))|1862|(1:1870)(1:1866)|1867)(2:1836|(2:1845|1842)(1:1840))|1841|1842)(3:1315|(1:1317)(2:1319|(2:1321|(1:1323)(2:1324|(1:1326)(3:1327|(2:1329|(1:1331)(2:1332|(1:1334)(2:1335|(1:1337)(2:1338|(2:1340|(1:1342)(1:1343))))))(2:1345|(3:1349|(1:1355)(1:1353)|1354))|1344)))(12:1356|(1:1358)(1:1829)|1359|(2:1373|(2:1375|(9:1377|(8:1379|(1:1381)(3:1822|(1:1824)(1:1826)|1825)|(1:1383)(7:1394|(4:1396|(4:1398|(2:1400|(2:1402|(1:1404)(2:1408|(1:1410)(1:1411))))|1412|(1:1414)(2:1415|(1:1417)(2:1418|(1:1420)(1:1421))))(1:1422)|1405|1406)(2:1423|(8:1434|(1:(2:1449|(23:1480|(1:1821)(1:1488)|1489|(6:1564|(2:1566|(5:1568|(1:1570)|1814|(1:1816)|1818))|1820|1572|(8:1581|(2:1583|(5:1585|(4:1587|(1:1589)|1591|(2:1593|(1:1595)))|1596|1591|(0))(2:1597|(4:1604|(2:1606|(2:1611|(1:1613)(2:1614|(1:1616)(1:1617))))|1618|(2:1663|(3:1665|(2:1667|(1:1669)(1:1671))(2:1672|(1:1674)(1:1675))|1670)(2:1676|(3:1678|(3:(1:1681)(1:1685)|1682|1683)(3:1686|(1:1688)(1:1690)|1689)|1684)(5:1691|(5:1693|(2:1695|(3:1697|(1:1699)(1:1712)|1700))|1713|(0)(0)|1700)(2:1714|(1:1716)(2:1717|(2:1719|(1:1724)(1:1723))(2:1725|(2:1727|(1:1732)(1:1731))(2:1733|(1:1735)(2:1736|(1:1738)(2:1739|(1:1741)(2:1742|(3:1757|(6:1765|(1:1767)|1768|(3:1772|(1:1774)(1:1776)|1775)|1777|(2:1779|(1:1781)))(2:1761|(1:1763))|1764)(2:1746|(4:1748|(2:1750|(1:1752))(1:1755)|1753|1754)(1:1756)))))))))|1701|(2:1706|(2:1708|(1:1710)))|1705)))(6:1622|(1:1624)|1625|(1:1627)(2:1648|(1:1650)(2:1651|(1:1653)(2:1654|(1:1656)(2:1657|(2:1659|(1:1661)(1:1662))))))|1628|(3:1640|(3:1642|(1:1644)(1:1646)|1645)|1647)(4:1632|(1:1634)|(1:1638)|1639)))(1:1603)))|1782|(1:1784)(1:1813)|1785|(7:1787|(3:1804|(1:1806)|1807)(2:1791|(1:1793))|1794|(1:1796)(1:1803)|1797|(2:1799|(1:1801))|1802)|1808|(2:1810|(1:1812)))|1580)|1499|(1:1501)|1502|(2:1510|(16:1512|(1:1516)|1517|1518|1519|(1:1555)(5:1525|1526|1527|1528|1529)|1530|(1:1534)|1535|(4:1537|(1:1539)|1540|(1:1542)(1:1543))|1544|1442|1385|(1:1387)(2:1390|(1:1392)(2:1393|1389))|1388|1389))|1556|1518|1519|(2:1521|1551)|1555|1530|(2:1532|1534)|1535|(0)|1544|1442|1385|(0)(0)|1388|1389)(4:1455|(2:1457|(3:(1:1460)(1:1466)|1461|1462)(3:1467|(1:1469)(1:1471)|1470))(2:1472|(2:1477|(1:1479))(1:1476))|1463|(1:1465)))(1:1448))(1:1440)|1441|1442|1385|(0)(0)|1388|1389)(3:1427|(1:1433)(1:1431)|1432))|1407|1385|(0)(0)|1388|1389)|1384|1385|(0)(0)|1388|1389)|1827|(0)(0)|1384|1385|(0)(0)|1388|1389)))|1828|1827|(0)(0)|1384|1385|(0)(0)|1388|1389))|1318)))|1076|(3:1092|(1:1096)|1097)|1098|(10:1100|(1:1102)(2:1288|(1:1290)(2:1291|(1:1293)))|1103|(3:1279|(1:1287)(1:1285)|1286)(6:1107|(3:1109|(1:(1:1112)(1:1254))(1:1255)|1113)(9:1256|(1:1258)(2:1272|(1:1274)(2:1275|(1:1277)(1:1278)))|1259|(1:1261)(1:1271)|1262|(1:1264)(1:1270)|1265|(1:1267)(1:1269)|1268)|1114|(2:1119|(3:1121|(1:1123)(2:1214|(1:1216)(2:1217|(4:1219|(3:1221|(1:1223)(1:1227)|1224)(2:1228|(3:1230|(1:1242)(1:1234)|1235)(3:1243|(1:1251)(1:1249)|1250))|1225|1226)(1:1252)))|1124))|1253|1124)|1125|(2:1129|(1:1131)(1:(4:1133|(1:1135)|1136|(1:1138))))|1139|1140|(2:1143|(1:1145)(88:1146|(5:1148|(4:1150|(1:1152)|1153|(4:1155|1156|(1:1160)|1161))(2:1163|(4:1165|(1:1167)|1168|(1:1170)(1:1171))(4:1172|(1:1181)(3:1176|(1:1178)(1:1180)|1179)|(2:1158|1160)|1161))|1162|(0)|1161)(5:1182|(4:1184|(1:1186)(2:1187|(1:1189)(2:1190|(2:1204|(4:1206|(1:1208)|1209|(1:1211)(1:1212))(1:1213))(2:1194|(1:1196)(2:1197|(1:1199)(3:1200|(1:1202)|1203)))))|(0)|1161)|1156|(0)|1161)|83|(4:85|(1:87)(1:954)|88|(1:90)(1:953))(1:955)|91|(3:93|(1:95)(1:951)|96)(1:952)|97|(1:99)(1:950)|100|(3:102|(1:104)(1:106)|105)|107|(2:109|(1:111)(1:937))(2:938|(2:940|(2:942|(1:944)(1:945))(2:946|(1:948)(1:949))))|112|(1:936)(1:120)|121|(1:(4:899|(1:901)(2:905|(1:907))|902|(1:904))(2:908|(2:910|(1:912))(2:913|(2:915|(1:917))(2:918|(4:920|(2:922|(1:924)(1:928))(1:929)|925|(1:927))))))(4:125|(1:127)|128|(1:130))|131|(1:133)|134|135|136|(1:138)|139|(1:141)|142|(6:144|145|146|147|(1:149)(1:891)|150)(1:895)|151|(1:153)(1:890)|154|(1:156)|157|(1:889)(1:163)|164|(1:166)(1:888)|167|(1:887)(1:171)|172|173|(5:860|(1:862)(1:885)|863|(2:864|(5:866|(1:868)(1:882)|869|(2:880|881)(2:877|878)|879)(1:883))|884)(9:177|(1:179)(1:859)|180|181|(1:183)(1:858)|184|(1:186)(1:857)|187|(2:188|(5:190|(1:192)(1:206)|193|(2:204|205)(2:201|202)|203)(1:207)))|208|(1:210)(1:856)|211|(1:213)|214|(1:222)|223|(2:225|(1:227)(1:228))|229|(3:231|(1:233)(1:718)|234)(1:(7:753|(4:755|(1:757)(1:852)|758|759)(1:853)|(6:761|(1:763)(1:850)|764|(3:766|(1:768)(1:844)|769)(3:845|(1:847)(1:849)|848)|770|771)(1:851)|772|(2:774|(4:776|(3:778|(1:780)(1:782)|781)|783|(3:785|(1:787)(1:789)|788))(5:790|(3:792|(1:794)(1:796)|795)|797|(3:799|(1:801)(1:803)|802)|804))|805|(2:807|(6:809|(1:811)|812|(3:814|(1:816)(1:818)|817)|819|(3:821|(1:823)(1:825)|824))(7:826|(1:828)|829|(3:831|(1:833)(1:835)|834)|836|(3:838|(1:840)(1:842)|841)|843)))(2:725|(1:752)(6:737|(1:751)(2:741|(1:743)(1:750))|744|(1:746)(1:749)|747|748)))|235|(1:717)(1:255)|256|(14:258|(1:284)(1:262)|263|(1:267)|268|(1:270)|271|(1:273)|274|(1:276)|277|(1:279)(1:283)|280|(1:282))|(7:(1:287)|288|(1:290)|291|(1:304)(1:295)|296|(1:300))|305|(1:716)(1:309)|310|(3:316|(1:318)(1:320)|319)|321|(3:(1:651)(1:326)|327|(2:328|(1:330)(1:331)))(1:(16:678|679|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701))(2:655|(4:660|(1:670)(1:664)|665|(2:666|(1:668)(1:669)))(1:659)))|332|(1:334)|335|336|337|(1:339)(1:649)|340|341|342|343|(2:345|(1:361)(6:349|350|351|352|353|354))|362|363|(4:615|616|(3:618|(2:641|642)|639)|643)|365|(2:613|614)(5:369|(3:603|(1:605)|380)|373|(1:599)(1:379)|380)|381|(8:582|(2:585|586)|587|588|589|(1:591)(1:595)|592|593)(6:385|(2:387|(1:391))|392|393|394|395)|396|397|398|399|400|(9:(8:405|(1:407)|408|(1:410)|411|(1:453)(1:(2:447|(1:449)(1:450))(2:422|(1:424)(2:430|(1:432)(2:433|(3:435|(1:(1:438)(1:440))(1:441)|439)(1:442)))))|425|(2:427|(1:429)))|454|(3:458|(1:(1:467)(2:460|(1:462)(2:463|464)))|(1:466))|468|(3:472|(1:(1:481)(2:474|(1:476)(2:477|478)))|(1:480))|482|(2:488|(1:490))|491|(4:495|(1:497)|498|499))(9:(8:520|(1:522)|523|(4:525|(1:527)|528|(1:530))|531|(1:533)|534|(1:536)(2:537|(1:539)))|540|(4:544|(1:546)|547|548)|549|(4:553|(1:555)|556|557)|558|(4:562|(1:564)|565|566)|567|(1:571))|500|(3:(1:514)(1:509)|510|(1:512)(1:513))|515|516))|1142)|1294|1103|(1:1105)|1279|(1:1281)|1287|1286|1125|(3:1127|1129|(0)(0))|1139|1140|(0)|1142)))|1886|(2:1888|(2:1890|(22:1892|(1:1894)|1050|1051|(0)(0)|1076|(10:1078|1080|1082|1084|1086|1088|1090|1092|(2:1094|1096)|1097)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)))|1896|(22:1898|(1:1900)|1050|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|1902|(1:1904)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|1906|(2:1908|(1:1910))|1886|(0)|1896|(0)|1902|(0)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142))|1018|1019|(2:1021|1023)|1024|(0)(0)|1037|(0)|1906|(0)|1886|(0)|1896|(0)|1902|(0)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|82|83|(0)(0)|91|(0)(0)|97|(0)(0)|100|(0)|107|(0)(0)|112|(1:114)|930|932|936|121|(1:123)|(0)(0)|131|(0)|134|135|136|(0)|139|(0)|142|(0)(0)|151|(0)(0)|154|(0)|157|(1:159)|889|164|(0)(0)|167|(1:169)|887|172|173|(1:175)|860|(0)(0)|863|(3:864|(0)(0)|879)|884|208|(0)(0)|211|(0)|214|(68:216|218|220|222|223|(0)|229|(0)(0)|235|(1:237)|717|256|(0)|(0)|305|(1:307)|716|310|(49:312|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(1:367)|607|609|611|613|614|381|(1:383)|580|582|(2:585|586)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(6:502|504|(1:507)|514|510|(0)(0))|515|516)|714|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(0)|607|609|611|613|614|381|(0)|580|582|(0)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(0)|515|516)|854|218|220|222|223|(0)|229|(0)(0)|235|(0)|717|256|(0)|(0)|305|(0)|716|310|(0)|714|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(0)|607|609|611|613|614|381|(0)|580|582|(0)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(0)|515|516) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:(2:678|679)|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701)) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:678|679|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701)) */
    /* JADX WARN: Code restructure failed: missing block: B:1049:0x062d, code lost:
    
        if (r3.reply_to_msg_id == 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1571:0x0b2c, code lost:
    
        if (r42.id == r14) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1590:0x0b81, code lost:
    
        if (r51.P != false) goto L594;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1711:0x0f8f, code lost:
    
        if (bb7.Q2(r51.f1.k.rich_message.blocks.get(0)) != false) goto L784;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1817:0x0b3a, code lost:
    
        if (bf2.n0(r51.g2) == false) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1819:0x0b42, code lost:
    
        if (ps4.k(r51.f1) != false) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1895:0x0653, code lost:
    
        if (r2.post_messages == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1901:0x065f, code lost:
    
        if (r2.kicked != false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1905:0x0669, code lost:
    
        if (r51.P == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1911:0x0639, code lost:
    
        if (r51.S0 != 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x251b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x24b1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x24b2, code lost:
    
        r8 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x2426, code lost:
    
        if (bf2.g(r51.F0, r51.g2) != false) goto L1767;
     */
    /* JADX WARN: Code restructure failed: missing block: B:645:0x2523, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x2524, code lost:
    
        r14 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x238d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:706:0x223c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:707:0x223d, code lost:
    
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:708:0x223f, code lost:
    
        r2 = r42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:709:0x2245, code lost:
    
        cg4.f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:710:0x2242, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:896:0x1a78, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:897:0x1a79, code lost:
    
        r32 = 36.0f;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1026:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x17d0  */
    /* JADX WARN: Removed duplicated region for block: B:1039:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:1053:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:1078:0x1303  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x17ed  */
    /* JADX WARN: Removed duplicated region for block: B:1100:0x137e  */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x13a8  */
    /* JADX WARN: Removed duplicated region for block: B:1127:0x153f  */
    /* JADX WARN: Removed duplicated region for block: B:1131:0x1550  */
    /* JADX WARN: Removed duplicated region for block: B:1132:0x1559  */
    /* JADX WARN: Removed duplicated region for block: B:1143:0x1597  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x188c  */
    /* JADX WARN: Removed duplicated region for block: B:1158:0x16f8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x18b0  */
    /* JADX WARN: Removed duplicated region for block: B:1281:0x150a  */
    /* JADX WARN: Removed duplicated region for block: B:1298:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x1977  */
    /* JADX WARN: Removed duplicated region for block: B:1383:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:1387:0x11e5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x198b  */
    /* JADX WARN: Removed duplicated region for block: B:1390:0x11f5  */
    /* JADX WARN: Removed duplicated region for block: B:1394:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x1990 A[Catch: Exception -> 0x1a78, TryCatch #2 {Exception -> 0x1a78, blocks: (B:136:0x1982, B:139:0x198c, B:141:0x1990, B:142:0x199a, B:144:0x199e), top: B:135:0x1982 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x199e A[Catch: Exception -> 0x1a78, TRY_LEAVE, TryCatch #2 {Exception -> 0x1a78, blocks: (B:136:0x1982, B:139:0x198c, B:141:0x1990, B:142:0x199a, B:144:0x199e), top: B:135:0x1982 }] */
    /* JADX WARN: Removed duplicated region for block: B:1532:0x1171  */
    /* JADX WARN: Removed duplicated region for block: B:1537:0x1182  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x19d9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x19e2 A[Catch: Exception -> 0x1a76, TryCatch #3 {Exception -> 0x1a76, blocks: (B:147:0x19a6, B:150:0x19ba, B:151:0x19c6, B:154:0x19dc, B:156:0x19e2, B:157:0x19ee, B:159:0x1a01, B:161:0x1a07, B:164:0x1a18, B:166:0x1a1c, B:167:0x1a56, B:169:0x1a5a, B:171:0x1a61, B:172:0x1a6a, B:888:0x1a35), top: B:146:0x19a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:1593:0x0b8f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x1a01 A[Catch: Exception -> 0x1a76, TryCatch #3 {Exception -> 0x1a76, blocks: (B:147:0x19a6, B:150:0x19ba, B:151:0x19c6, B:154:0x19dc, B:156:0x19e2, B:157:0x19ee, B:159:0x1a01, B:161:0x1a07, B:164:0x1a18, B:166:0x1a1c, B:167:0x1a56, B:169:0x1a5a, B:171:0x1a61, B:172:0x1a6a, B:888:0x1a35), top: B:146:0x19a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x1a1c A[Catch: Exception -> 0x1a76, TryCatch #3 {Exception -> 0x1a76, blocks: (B:147:0x19a6, B:150:0x19ba, B:151:0x19c6, B:154:0x19dc, B:156:0x19e2, B:157:0x19ee, B:159:0x1a01, B:161:0x1a07, B:164:0x1a18, B:166:0x1a1c, B:167:0x1a56, B:169:0x1a5a, B:171:0x1a61, B:172:0x1a6a, B:888:0x1a35), top: B:146:0x19a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:1699:0x0d90  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x1a5a A[Catch: Exception -> 0x1a76, TryCatch #3 {Exception -> 0x1a76, blocks: (B:147:0x19a6, B:150:0x19ba, B:151:0x19c6, B:154:0x19dc, B:156:0x19e2, B:157:0x19ee, B:159:0x1a01, B:161:0x1a07, B:164:0x1a18, B:166:0x1a1c, B:167:0x1a56, B:169:0x1a5a, B:171:0x1a61, B:172:0x1a6a, B:888:0x1a35), top: B:146:0x19a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:1712:0x0d94  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x1a9c  */
    /* JADX WARN: Removed duplicated region for block: B:1888:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:1898:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:1904:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:1908:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:1914:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:1969:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:1978:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x1cc5  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x1cf1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x1cfe  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x1d2a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x1d52  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x207c  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x20b5  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x213f  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x2193  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x21a6  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x21be  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x21c1  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x21d2  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x22b4  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x22d3 A[Catch: Exception -> 0x2322, TryCatch #14 {Exception -> 0x2322, blocks: (B:337:0x22cd, B:339:0x22d3, B:649:0x231f), top: B:336:0x22cd }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x2338 A[Catch: Exception -> 0x238d, TryCatch #0 {Exception -> 0x238d, blocks: (B:343:0x2332, B:345:0x2338, B:347:0x233c, B:349:0x2360, B:354:0x2386, B:359:0x2340, B:361:0x2346), top: B:342:0x2332 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x23e7 A[Catch: Exception -> 0x24e7, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x24e7, blocks: (B:616:0x2395, B:618:0x23a7, B:620:0x23ad, B:622:0x23b1, B:624:0x23b9, B:626:0x23bf, B:628:0x23c3, B:630:0x23c7, B:632:0x23cb, B:634:0x23cf, B:636:0x23d3, B:641:0x23dd, B:367:0x23e7, B:371:0x240a, B:375:0x242e, B:377:0x2432, B:379:0x2445, B:383:0x2479, B:387:0x24bc, B:389:0x24cd, B:391:0x24d3, B:582:0x2483, B:585:0x2489, B:603:0x2416, B:605:0x241e, B:609:0x23f1, B:611:0x23f5, B:613:0x23fa), top: B:615:0x2395 }] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x2479 A[Catch: Exception -> 0x24e7, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x24e7, blocks: (B:616:0x2395, B:618:0x23a7, B:620:0x23ad, B:622:0x23b1, B:624:0x23b9, B:626:0x23bf, B:628:0x23c3, B:630:0x23c7, B:632:0x23cb, B:634:0x23cf, B:636:0x23d3, B:641:0x23dd, B:367:0x23e7, B:371:0x240a, B:375:0x242e, B:377:0x2432, B:379:0x2445, B:383:0x2479, B:387:0x24bc, B:389:0x24cd, B:391:0x24d3, B:582:0x2483, B:585:0x2489, B:603:0x2416, B:605:0x241e, B:609:0x23f1, B:611:0x23f5, B:613:0x23fa), top: B:615:0x2395 }] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x2541  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x2866  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x28a5  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x28ab  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x2762  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x2487 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:591:0x249d  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x24a0  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x2395 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:649:0x231f A[Catch: Exception -> 0x2322, TRY_LEAVE, TryCatch #14 {Exception -> 0x2322, blocks: (B:337:0x22cd, B:339:0x22d3, B:649:0x231f), top: B:336:0x22cd }] */
    /* JADX WARN: Removed duplicated region for block: B:652:0x21f3  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x2254  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x2264 A[LOOP:12: B:699:0x225f->B:701:0x2264, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:702:0x22b0 A[EDGE_INSN: B:702:0x22b0->B:332:0x22b0 BREAK  A[LOOP:12: B:699:0x225f->B:701:0x2264], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:719:0x1d8a  */
    /* JADX WARN: Removed duplicated region for block: B:856:0x1cdc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x1712  */
    /* JADX WARN: Removed duplicated region for block: B:862:0x1c11  */
    /* JADX WARN: Removed duplicated region for block: B:866:0x1c76  */
    /* JADX WARN: Removed duplicated region for block: B:883:0x1cbe A[EDGE_INSN: B:883:0x1cbe->B:884:0x1cbe BREAK  A[LOOP:13: B:864:0x1c71->B:879:0x1caa], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:885:0x1c32  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x1a35 A[Catch: Exception -> 0x1a76, TryCatch #3 {Exception -> 0x1a76, blocks: (B:147:0x19a6, B:150:0x19ba, B:151:0x19c6, B:154:0x19dc, B:156:0x19e2, B:157:0x19ee, B:159:0x1a01, B:161:0x1a07, B:164:0x1a18, B:166:0x1a1c, B:167:0x1a56, B:169:0x1a5a, B:171:0x1a61, B:172:0x1a6a, B:888:0x1a35), top: B:146:0x19a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:890:0x19db  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x19c4  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x18dc  */
    /* JADX WARN: Removed duplicated region for block: B:908:0x1911  */
    /* JADX WARN: Removed duplicated region for block: B:938:0x1817  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x1772  */
    /* JADX WARN: Removed duplicated region for block: B:950:0x17b1  */
    /* JADX WARN: Removed duplicated region for block: B:952:0x179c  */
    /* JADX WARN: Removed duplicated region for block: B:955:0x1762  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x17a1  */
    /* JADX WARN: Type inference failed for: r0v689 */
    /* JADX WARN: Type inference failed for: r0v690 */
    /* JADX WARN: Type inference failed for: r0v99, types: [android.graphics.drawable.Drawable[]] */
    /* JADX WARN: Type inference failed for: r12v31, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r4v25, types: [android.text.StaticLayout] */
    /* JADX WARN: Type inference failed for: r51v0, types: [android.view.View, ki3] */
    /* JADX WARN: Type inference failed for: r5v250, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r5v251, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v115, types: [android.graphics.drawable.Drawable[]] */
    /* JADX WARN: Type inference failed for: r6v122 */
    /* JADX WARN: Type inference failed for: r6v227 */
    /* JADX WARN: Type inference failed for: r6v228 */
    /* JADX WARN: Type inference failed for: r6v229 */
    /* JADX WARN: Type inference failed for: r6v230 */
    /* JADX WARN: Type inference failed for: r7v122, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v124, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v57, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v67, types: [android.text.SpannableStringBuilder] */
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
        bb7 bb7Var;
        String str5;
        CharSequence charSequence7;
        CharSequence charSequence8;
        CharSequence M2;
        TLRPC.Message message;
        CharSequence charSequence9;
        char c2;
        String str6;
        CharSequence charSequence10;
        boolean V;
        char c3;
        int i5;
        String G;
        CharSequence charSequence11;
        bb7 bb7Var2;
        TLRPC.Message message2;
        String str7;
        int i6;
        CharSequence l;
        CharSequence charSequence12;
        CharSequence y1;
        fs4 fs4Var;
        TLRPC.User user;
        bb7 bb7Var3;
        TLRPC.User user2;
        CharSequence charSequence13;
        CharSequence M;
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
        bb7 bb7Var4;
        boolean z7;
        String str14;
        String str15;
        mj7 s1;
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
        CharSequence j2;
        CharSequence charSequence19;
        int i8;
        boolean z8;
        String str22;
        String str23;
        String str24;
        String str25;
        boolean z9;
        boolean z10;
        bb7 bb7Var5;
        TLRPC.Message message3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        bb7 bb7Var6;
        int i9;
        int i10;
        int x;
        byte b;
        boolean z11;
        float f3;
        float f4;
        float f5;
        float f6;
        int M3;
        int M4;
        int M5;
        int i11;
        ImageReceiver[] imageReceiverArr;
        int i12;
        int i13;
        q9d q9dVar;
        float f7;
        boolean z12;
        int max;
        boolean X;
        int M6;
        int i14;
        ImageReceiver[] imageReceiverArr2;
        bb7 bb7Var7;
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
        CharSequence y12;
        bb7 bb7Var8;
        q9d q9dVar2;
        float f8;
        int M7;
        int M8;
        q9d q9dVar3;
        int M9;
        StaticLayout staticLayout3;
        CharSequence y13;
        boolean z14;
        CharSequence charSequence24;
        String str26;
        SpannableStringBuilder P;
        if (this.j0) {
            return;
        }
        if (this.N0 && !this.I4.a() && this.J0 == 0 && this.K0 == 0 && this.h2 == null) {
            return;
        }
        if (!this.r2) {
            boolean z15 = hoa.a;
        }
        eyb.y0[0].setTextSize(bm.M(17.0f));
        eyb.z0[0].setTextSize(bm.M(17.0f));
        eyb.C0[0].setTextSize(bm.M(16.0f));
        eyb.E0[0].setTextSize(bm.M(16.0f));
        boolean z16 = true;
        eyb.y0[1].setTextSize(bm.M(16.0f));
        eyb.z0[1].setTextSize(bm.M(16.0f));
        eyb.C0[1].setTextSize(bm.M(15.0f));
        eyb.E0[1].setTextSize(bm.M(15.0f));
        TextPaint textPaint = eyb.C0[1];
        int u0 = eyb.u0(eyb.c9, this.J4);
        textPaint.linkColor = u0;
        textPaint.setColor(u0);
        this.E0 = true;
        this.L4 = (byte) 18;
        this.M0 = 0;
        String str27 = null;
        CharSequence C1 = (X() || !(this.N0 || this.P)) ? null : mj7.s1(this.F0).C1(this.H0, getTopicId(), true);
        this.a0 = eyb.C0[this.E0 ? 1 : 0];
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
        boolean z17 = (tlc.D(this.f2) || this.u2) ? false : true;
        this.j2 = -1;
        if (!X()) {
            this.h3 = null;
        }
        setOpenBotButton(false);
        if ((this.r2 || hoa.l1) && this.J0 == 0 && !X() && !T()) {
            this.W = false;
            i = 2;
        } else {
            this.W = true;
            i = 1;
        }
        bb7 bb7Var9 = this.f1;
        if (bb7Var9 != null) {
            bb7Var9.k6(false);
        }
        bb7 bb7Var10 = this.f1;
        CharSequence charSequence25 = bb7Var10 != null ? bb7Var10.v : null;
        if (charSequence25 instanceof Spannable) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence25);
            f2 = 16.0f;
            f = 17.0f;
            for (nic nicVar : (nic[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nic.class)) {
                spannableStringBuilder.removeSpan(nicVar);
            }
            for (mic micVar : (mic[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), mic.class)) {
                spannableStringBuilder.removeSpan(micVar);
            }
            charSequence25 = spannableStringBuilder;
        } else {
            f = 17.0f;
            f2 = 16.0f;
        }
        this.i1 = charSequence25;
        if (this.F) {
            this.z3 = true;
            z = false;
            z17 = false;
        } else {
            z = true;
        }
        fi3 fi3Var = this.G0;
        boolean z18 = z;
        if (fi3Var != null) {
            if (fi3Var.g == 2) {
                this.G2 = true;
                if (this.r2 || hoa.l1) {
                    this.K2 = bm.M(12.5f);
                    if (ii6.a0) {
                        this.J2 = (getMeasuredWidth() - bm.M(this.I + 6)) - eyb.X0.getIntrinsicWidth();
                        this.x2 = bm.M(22.0f);
                    } else {
                        this.J2 = bm.M(this.I + 6);
                        this.x2 = eyb.X0.getIntrinsicWidth() + bm.M(this.I + 10);
                    }
                } else {
                    this.K2 = bm.M(16.5f);
                    if (ii6.a0) {
                        this.J2 = (getMeasuredWidth() - bm.M(this.I + 4)) - eyb.X0.getIntrinsicWidth();
                        this.x2 = bm.M(18.0f);
                    } else {
                        this.J2 = bm.M(this.I + 4);
                        this.x2 = eyb.X0.getIntrinsicWidth() + bm.M(this.I + 8);
                    }
                }
            } else {
                this.j4 = !this.n1 && fi3Var.i;
                if (this.r2 || hoa.l1) {
                    if (ii6.a0) {
                        this.x2 = bm.M(22.0f);
                    } else {
                        this.x2 = bm.M(this.I + 6);
                    }
                } else if (ii6.a0) {
                    this.x2 = bm.M(18.0f);
                } else {
                    this.x2 = bm.M(this.I + 4);
                }
            }
            fi3 fi3Var2 = this.G0;
            if (fi3Var2.g == 1) {
                L0 = ii6.L0(2131750454);
                fi3 fi3Var3 = this.G0;
                if (fi3Var3.j) {
                    this.a0 = eyb.E0[this.E0 ? 1 : 0];
                    P = P(i, this.f1.v, null);
                    P.setSpan(new fs4(eyb.i9, this.J4), 0, P.length(), 33);
                } else {
                    String str28 = fi3Var3.b;
                    if (str28.length() > 150) {
                        str28 = str28.substring(0, sv7.f2);
                    }
                    P = (this.r2 || hoa.l1) ? P(i, str28, L0) : P(i, str28.replace('\n', ' '), L0);
                }
                CharSequence l2 = ry3.l(P, eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                z14 = false;
                charSequence24 = l2;
            } else {
                String str29 = fi3Var2.b;
                if (fi3Var2.j) {
                    this.a0 = eyb.E0[this.E0 ? 1 : 0];
                }
                z14 = true;
                L0 = null;
                charSequence24 = str29;
            }
            c = '\n';
            str16 = ii6.e1(this.G0.h);
            byte b3 = this.G0.d;
            if (b3 != 0) {
                this.G3 = true;
                str26 = String.format("%d", Integer.valueOf(b3));
            } else {
                this.G3 = false;
                str26 = null;
            }
            fi3 fi3Var4 = this.G0;
            int i16 = fi3Var4.k;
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
            charSequence16 = fi3Var4.a;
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
            if (this.r2 || hoa.l1) {
                if (ii6.a0) {
                    this.x2 = bm.M(22.0f);
                } else {
                    this.x2 = bm.M(this.I + 6);
                }
            } else if (ii6.a0) {
                this.x2 = bm.M(18.0f);
            } else {
                this.x2 = bm.M(this.I + 4);
            }
            TLRPC.EncryptedChat encryptedChat = this.h2;
            int i17 = this.J0;
            if (encryptedChat != null) {
                if (i17 == 0) {
                    this.G2 = true;
                    if (this.r2 || hoa.l1) {
                        this.K2 = bm.M(12.5f);
                        if (ii6.a0) {
                            this.J2 = (getMeasuredWidth() - bm.M(this.I + 6)) - eyb.X0.getIntrinsicWidth();
                            this.x2 = bm.M(22.0f);
                        } else {
                            this.J2 = bm.M(this.I + 6);
                            this.x2 = eyb.X0.getIntrinsicWidth() + bm.M(this.I + 10);
                        }
                    } else {
                        this.K2 = bm.M(16.5f);
                        if (ii6.a0) {
                            this.J2 = (getMeasuredWidth() - bm.M(this.I + 4)) - eyb.X0.getIntrinsicWidth();
                            this.x2 = bm.M(18.0f);
                        } else {
                            this.J2 = bm.M(this.I + 4);
                            this.x2 = eyb.X0.getIntrinsicWidth() + bm.M(this.I + 8);
                        }
                    }
                }
            } else if (i17 == 0 && !this.P) {
                TLRPC.Chat chat3 = this.g2;
                if (chat3 != null) {
                    long c4 = si3.c(chat3);
                    TLRPC.Chat chat4 = this.g2;
                    if (chat4.scam) {
                        this.p4 = (byte) 1;
                        eyb.d1.a();
                    } else if (chat4.fake) {
                        this.p4 = (byte) 2;
                        eyb.e1.a();
                    } else if (si3.f(chat4.emoji_status) != 0) {
                        this.l4 = true;
                        this.D2 = true;
                        om omVar = this.n4;
                        omVar.a = ii6.a0;
                        omVar.j(si3.f(this.g2.emoji_status), false);
                        this.n4.m(si3.A(this.g2.emoji_status), false);
                    } else {
                        boolean z19 = this.n1;
                        this.j4 = !z19 && this.g2.verified;
                        this.k4 = (z19 || this.g2.bot_verification_icon == 0) ? false : true;
                    }
                    charSequence = charSequence25;
                    j = c4;
                    str = "%d";
                } else {
                    TLRPC.User user3 = this.f2;
                    if (user3 != null) {
                        j = si3.c(user3);
                        TLRPC.User user4 = this.f2;
                        if (user4.scam) {
                            this.p4 = (byte) 1;
                            eyb.d1.a();
                        } else if (user4.fake) {
                            this.p4 = (byte) 2;
                            eyb.e1.a();
                        } else {
                            if (this.h2 == null) {
                                charSequence = charSequence25;
                                if (si3.B(this.H0)) {
                                    str = "%d";
                                } else {
                                    str = "%d";
                                    if (mj7.s1(this.F0).r2(this.f2.id)) {
                                        this.p4 = (byte) 3;
                                        eyb.f1.a();
                                        if (this.p4 != 3) {
                                            mj7.s1(this.F0);
                                            if (mj7.F2(this.f2)) {
                                                long j3 = glc.h(this.F0).n;
                                                long j4 = this.f2.id;
                                                if (j3 != j4 && j4 != 0) {
                                                    z2 = true;
                                                    this.l4 = z2;
                                                    if (z2) {
                                                        Long i18 = tlc.i(this.f2);
                                                        om omVar2 = this.n4;
                                                        omVar2.a = ii6.a0;
                                                        if (i18 != null) {
                                                            this.D2 = true;
                                                            omVar2.j(i18.longValue(), false);
                                                            this.n4.m(si3.A(this.f2.emoji_status), false);
                                                        } else {
                                                            this.D2 = true;
                                                            omVar2.g(wt8.d().e, false);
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
                                charSequence = charSequence25;
                            }
                            boolean z20 = this.n1;
                            this.j4 = !z20 && this.f2.verified;
                            this.k4 = (z20 || tlc.D(this.f2) || this.f2.bot_verification_icon == 0) ? false : true;
                            if (this.p4 != 3) {
                            }
                            z2 = false;
                            this.l4 = z2;
                            if (z2) {
                            }
                        }
                        str = "%d";
                        charSequence = charSequence25;
                        if (this.p4 != 3) {
                        }
                        z2 = false;
                        this.l4 = z2;
                        if (z2) {
                        }
                    } else {
                        str = "%d";
                        charSequence = charSequence25;
                        j = 0;
                    }
                }
                if (j != 0 && this.k4) {
                    this.o4.j(j, false);
                }
                i2 = this.R0;
                if (i2 == 0 && (bb7Var6 = this.f1) != null) {
                    i2 = bb7Var6.k.date;
                }
                if (!this.P) {
                    boolean z21 = qy6.d0(this.F0).U(this.H0, (long) getTopicId()) != null;
                    this.k2 = z21;
                    TLRPC.DraftMessage T = !z21 ? qy6.d0(this.F0).T(this.H0, getTopicId()) : null;
                    this.l2 = T;
                    if (T != null && TextUtils.isEmpty(T.message)) {
                        this.l2 = null;
                    }
                } else if (this.N0 || this.s0) {
                    boolean z22 = qy6.d0(this.F0).U(this.H0, (long) getTopicId()) != null;
                    this.k2 = z22;
                    this.l2 = !z22 ? qy6.d0(this.F0).T(this.H0, 0L) : null;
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
                                if (!X()) {
                                    this.l2 = null;
                                    this.k2 = false;
                                    this.V = true;
                                    j0();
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
                                    charSequence5 = Q();
                                    bb7 bb7Var11 = this.f1;
                                    String S = this.f1 != null ? S(i, L0, bb7Var11 != null ? mj7.s1(bb7Var11.K1).E1(this.f1.k.restriction_reason) : null, true) : "";
                                    String str30 = S;
                                    if (this.e0) {
                                        int length = S.length();
                                        str30 = S;
                                        str30 = S;
                                        if (length >= 0 && L0 != null) {
                                            ?? valueOf = SpannableStringBuilder.valueOf(S);
                                            valueOf.setSpan(new fs4(eyb.R8, this.J4), 0, Math.min(valueOf.length(), L0.length() + 1), 0);
                                            str30 = valueOf;
                                        }
                                    }
                                    this.a0 = eyb.C0[this.E0 ? 1 : 0];
                                    str3 = null;
                                    z5 = z18;
                                    charSequence4 = "";
                                    i4 = -1;
                                    str27 = str30;
                                } else if (TextUtils.isEmpty(this.I0)) {
                                    if (C1 != null) {
                                        this.i2 = C1;
                                        int intValue = mj7.s1(this.F0).D1(this.H0, getTopicId()).intValue();
                                        this.j2 = intValue;
                                        acb s0 = eyb.s0(intValue);
                                        int M10 = s0 != null ? bm.M(3.0f) + s0.getIntrinsicWidth() : 0;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        CharSequence replace = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
                                        i3 = this.j2 == 5 ? replace.toString().indexOf("**oo**") : -1;
                                        if (i3 >= 0) {
                                            spannableStringBuilder2.append(replace).setSpan(new ii3(eyb.s0(this.j2).getIntrinsicWidth()), i3, i3 + 6, 0);
                                        } else {
                                            spannableStringBuilder2.append((CharSequence) " ").append(replace).setSpan(new ii3(M10), 0, 1, 0);
                                        }
                                        z3 = false;
                                        charSequence2 = spannableStringBuilder2;
                                    } else {
                                        this.i2 = null;
                                        this.j2 = -1;
                                        z3 = true;
                                        charSequence2 = "";
                                        i3 = -1;
                                    }
                                    if (this.k2 || this.l2 != null) {
                                        str3 = null;
                                        L0 = ii6.L0(2131751301);
                                        TLRPC.DraftMessage draftMessage4 = this.l2;
                                        if (draftMessage4 == null || !TextUtils.isEmpty(draftMessage4.message) || this.l2.rich_message != null) {
                                            TLRPC.DraftMessage draftMessage5 = this.l2;
                                            if (draftMessage5 != null && (richMessage = draftMessage5.rich_message) != null) {
                                                charSequence3 = bb7.e0(richMessage, sv7.f2);
                                            } else if (this.k2) {
                                                charSequence3 = ii6.L0(2131753967);
                                            } else if (draftMessage5 != null) {
                                                String str31 = draftMessage5.message;
                                                int length2 = str31.length();
                                                charSequence3 = str31;
                                                if (length2 > 150) {
                                                    charSequence3 = str31.subSequence(0, sv7.f2);
                                                }
                                            } else {
                                                charSequence3 = "";
                                            }
                                            SpannableString spannableString = new SpannableString(charSequence3);
                                            TLRPC.DraftMessage draftMessage6 = this.l2;
                                            if (draftMessage6 != null) {
                                                qy6.i(draftMessage6, spannableString);
                                                TLRPC.DraftMessage draftMessage7 = this.l2;
                                                if (draftMessage7 != null && (arrayList = draftMessage7.entities) != null) {
                                                    TextPaint textPaint2 = this.a0;
                                                    qy6.a(arrayList, spannableString, textPaint2 == null ? null : textPaint2.getFontMetricsInt());
                                                }
                                            } else if (this.k2) {
                                                spannableString.setSpan(new fs4(eyb.j9, this.J4), 0, spannableString.length(), 33);
                                            }
                                            SpannableStringBuilder P2 = P(i, bm.M2(spannableString), L0);
                                            if ((this.r2 || hoa.l1) && !T()) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                                P2.setSpan(new fs4(eyb.d9, this.J4), 0, L0.length() + 1, 33);
                                            }
                                            charSequence6 = ry3.l(P2, eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt(), z4);
                                        } else if ((this.r2 || hoa.l1) && !T()) {
                                            charSequence4 = charSequence2;
                                            i4 = i3;
                                            z5 = z18;
                                            charSequence5 = "";
                                            str27 = null;
                                            z16 = false;
                                        } else {
                                            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(L0);
                                            valueOf2.setSpan(new fs4(eyb.d9, this.J4), 0, L0.length(), 33);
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
                                        if (this.h1) {
                                            this.a0 = eyb.E0[this.E0 ? 1 : 0];
                                            Z = ii6.L0(2131749015);
                                        } else {
                                            bb7 bb7Var12 = this.f1;
                                            if (bb7Var12 != null) {
                                                String E1 = mj7.s1(bb7Var12.K1).E1(this.f1.k.restriction_reason);
                                                long a1 = this.f1.a1();
                                                boolean D = si3.D(a1);
                                                str3 = null;
                                                int i19 = this.F0;
                                                if (D) {
                                                    mj7.s1(i19).X1(Long.valueOf(a1));
                                                    M0 = null;
                                                } else {
                                                    M0 = mj7.s1(i19).M0(Long.valueOf(-a1));
                                                }
                                                this.L3 = true;
                                                if (this.j1 == 0 && this.H0 > 0 && this.f1.Q3() && (tL_messageReactions = this.f1.k.reactions) != null && (arrayList2 = tL_messageReactions.recent_reactions) != null && !arrayList2.isEmpty() && this.V0 > 0) {
                                                    TLRPC.MessagePeerReaction messagePeerReaction = this.f1.k.reactions.recent_reactions.get(0);
                                                    if (messagePeerReaction.unread) {
                                                        long j5 = messagePeerReaction.peer_id.user_id;
                                                        if (j5 != 0) {
                                                            chat2 = M0;
                                                            if (j5 != glc.h(this.F0).n) {
                                                                yd9 d = yd9.d(messagePeerReaction.reaction);
                                                                this.a0 = eyb.E0[this.E0 ? 1 : 0];
                                                                String str32 = d.f;
                                                                z6 = true;
                                                                if (str32 != null) {
                                                                    str4 = ii6.Z(2131746045, str32);
                                                                } else {
                                                                    String Z2 = ii6.Z(2131746045, "**reaction**");
                                                                    int indexOf = Z2.indexOf("**reaction**");
                                                                    ?? spannableStringBuilder3 = new SpannableStringBuilder(Z2.replace("**reaction**", "d"));
                                                                    long j6 = d.g;
                                                                    TextPaint textPaint3 = this.a0;
                                                                    spannableStringBuilder3.setSpan(new bn(j6, textPaint3 == null ? null : textPaint3.getFontMetricsInt()), indexOf, indexOf + 1, 0);
                                                                    str4 = spannableStringBuilder3;
                                                                    z6 = true;
                                                                }
                                                                if (z6) {
                                                                    charSequence8 = str4;
                                                                } else {
                                                                    int i20 = this.j1;
                                                                    if (i20 == 2) {
                                                                        TLRPC.Chat chat5 = this.g2;
                                                                        if (chat5 != null) {
                                                                            if (bf2.T(chat5)) {
                                                                                TLRPC.Chat chat6 = this.g2;
                                                                                if (!chat6.megagroup) {
                                                                                    int i21 = chat6.participants_count;
                                                                                    str11 = i21 != 0 ? ii6.I(i21, "Subscribers") : !bf2.t0(chat6) ? ii6.L0(2131752293).toLowerCase() : ii6.L0(2131752282).toLowerCase();
                                                                                }
                                                                            }
                                                                            TLRPC.Chat chat7 = this.g2;
                                                                            int i22 = chat7.participants_count;
                                                                            str11 = i22 != 0 ? ii6.I(i22, "Members") : chat7.has_geo ? ii6.L0(2131748360) : !bf2.t0(chat7) ? ii6.L0(2131748359).toLowerCase() : ii6.L0(2131748356).toLowerCase();
                                                                        } else {
                                                                            str11 = "";
                                                                        }
                                                                        this.L3 = false;
                                                                        str9 = str11;
                                                                    } else if (i20 == 3 && tlc.D(this.f2)) {
                                                                        om3 om3Var = this.D4;
                                                                        str9 = ii6.L0((om3Var == null || !om3Var.P0) ? 2131745536 : 2131745535);
                                                                    } else {
                                                                        boolean z23 = this.r2;
                                                                        if (!z23 && !hoa.l1 && this.K0 != 0) {
                                                                            M = N();
                                                                        } else if (z23 || hoa.l1 || this.J0 == 0) {
                                                                            bb7 bb7Var13 = this.f1;
                                                                            if (!(bb7Var13.k instanceof TLRPC.TL_messageService) || (bb7.F4(bb7Var13) && !(this.f1.k.action instanceof TLRPC.TL_messageActionTopicCreate))) {
                                                                                this.V = true;
                                                                                j0();
                                                                                String V3 = (this.r0 || (user2 = this.f2) == null || !user2.self || this.f1.Q3()) ? null : bm.V(getMessageNameString());
                                                                                if ((!this.r0 || (user = this.f2) == null || user.self || (bb7Var3 = this.f1) == null || !bb7Var3.Q3()) && V3 == null && ((bb7Var = this.f1) == null || (message2 = bb7Var.k) == null || message2.guestchat_via_from == null)) {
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
                                                                                    if (user5 == null || user5.id != 489000 || (bb7Var2 = this.f1) == null || bb7Var2.X0() == null) {
                                                                                        boolean isEmpty = TextUtils.isEmpty(E1);
                                                                                        CharSequence charSequence27 = E1;
                                                                                        if (isEmpty) {
                                                                                            boolean F4 = bb7.F4(this.f1);
                                                                                            bb7 bb7Var14 = this.f1;
                                                                                            if (F4) {
                                                                                                CharSequence charSequence28 = bb7Var14.w;
                                                                                                if (charSequence28 != null) {
                                                                                                    charSequence11 = charSequence28;
                                                                                                    if (bb7Var14.k.action instanceof TLRPC.TL_messageActionTopicCreate) {
                                                                                                        charSequence11 = charSequence28;
                                                                                                    }
                                                                                                    charSequence27 = charSequence11;
                                                                                                    if (bb7Var14.i2[0] instanceof ms4) {
                                                                                                        TLRPC.TL_forumTopic f9 = mj7.s1(this.F0).j4.f(-this.f1.A0(), bb7.b2(this.F0, this.f1.k, true));
                                                                                                        charSequence27 = charSequence11;
                                                                                                        if (f9 != null) {
                                                                                                            ((ms4) this.f1.i2[0]).b(f9.icon_color);
                                                                                                            charSequence27 = charSequence11;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                charSequence11 = bb7Var14.v;
                                                                                                charSequence27 = charSequence11;
                                                                                                if (bb7Var14.i2[0] instanceof ms4) {
                                                                                                }
                                                                                            } else {
                                                                                                TLRPC.MessageMedia messageMedia = bb7Var14.k.media;
                                                                                                if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                                                                                    charSequence27 = ii6.L0(2131753932);
                                                                                                } else {
                                                                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                                                                        TLRPC.Document document = messageMedia.document;
                                                                                                        if (((document instanceof TLRPC.TL_documentEmpty) || document == null) && messageMedia.ttl_seconds != 0) {
                                                                                                            charSequence27 = messageMedia.voice ? ii6.L0(2131753914) : messageMedia.round ? ii6.L0(2131753925) : ii6.L0(2131753917);
                                                                                                        }
                                                                                                    }
                                                                                                    String str33 = "🎧 ";
                                                                                                    if (getCaptionMessage() == null || (this.f1.k.media instanceof TLRPC.TL_messageMediaPoll)) {
                                                                                                        bb7 bb7Var15 = this.f1;
                                                                                                        TLRPC.Message message4 = bb7Var15.k;
                                                                                                        TLRPC.MessageMedia messageMedia2 = message4.media;
                                                                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPaidMedia) {
                                                                                                            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia2).extended_media.size();
                                                                                                            if (this.S1) {
                                                                                                                i5 = 1;
                                                                                                                c3 = 0;
                                                                                                                G = size > 1 ? ii6.G(size, "Media", new Object[0]) : ii6.L0(2131753918);
                                                                                                            } else {
                                                                                                                c3 = 0;
                                                                                                                i5 = 1;
                                                                                                                G = size > 1 ? ii6.G(size, "Photos", new Object[0]) : ii6.L0(2131753933);
                                                                                                            }
                                                                                                            Object[] objArr = new Object[i5];
                                                                                                            objArr[c3] = G;
                                                                                                            SpannableStringBuilder U0 = k9b.U0(ii6.Z(2131753934, objArr));
                                                                                                            this.a0 = eyb.E0[this.E0 ? 1 : 0];
                                                                                                            charSequence27 = U0;
                                                                                                        } else if (this.R1 > 1) {
                                                                                                            boolean z24 = this.S1;
                                                                                                            ArrayList arrayList3 = this.g1;
                                                                                                            String G2 = z24 ? ii6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]) : ii6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
                                                                                                            this.a0 = eyb.E0[this.E0 ? 1 : 0];
                                                                                                            charSequence27 = G2;
                                                                                                        } else {
                                                                                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                                                                                                                TLRPC.MessageFwdHeader messageFwdHeader = message4.fwd_from;
                                                                                                                if (messageFwdHeader != null) {
                                                                                                                    TLRPC.Peer peer = messageFwdHeader.from_id;
                                                                                                                    if (peer instanceof TLRPC.TL_peerChannel) {
                                                                                                                        V = bf2.U(this.F0, peer.channel_id);
                                                                                                                        charSequence10 = ii6.L0(!V ? 2131753469 : 2131753463);
                                                                                                                    }
                                                                                                                }
                                                                                                                V = bf2.V(this.g2);
                                                                                                                charSequence10 = ii6.L0(!V ? 2131753469 : 2131753463);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                                                                                                charSequence10 = ii6.L0(2131753379);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                                                                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                                                                                                                if (tL_textWithEntities2 == null || tL_textWithEntities2.entities == null) {
                                                                                                                    charSequence10 = ri3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities2.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaPoll.poll.question;
                                                                                                                    qy6.h(tL_textWithEntities3.entities, tL_textWithEntities3.text, spannableString2, -1);
                                                                                                                    qy6.a(tL_messageMediaPoll.poll.question.entities, spannableString2, eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt());
                                                                                                                    charSequence10 = ri3.a(R.drawable.dialog_media_poll_20, spannableString2, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                                                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                                                                                                                if (tL_textWithEntities4 == null || tL_textWithEntities4.entities == null) {
                                                                                                                    charSequence10 = ri3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities4.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_messageMediaToDo.todo.title;
                                                                                                                    qy6.h(tL_textWithEntities5.entities, tL_textWithEntities5.text, spannableString3, -1);
                                                                                                                    qy6.a(tL_messageMediaToDo.todo.title.entities, spannableString3, eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt());
                                                                                                                    charSequence10 = ri3.a(R.drawable.dialog_media_checklist_20, spannableString3, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                                                                                charSequence10 = ri3.a(R.drawable.dialog_media_game_20, messageMedia2.game.title, false);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice) {
                                                                                                                charSequence10 = messageMedia2.title;
                                                                                                            } else if (bb7Var15.D == 14) {
                                                                                                                charSequence10 = jo4.q("🎧 ", bb7Var15.x1(true), " - ", this.f1.z1(true));
                                                                                                            } else if (!(messageMedia2 instanceof TLRPC.TL_messageMediaStory) || !messageMedia2.via_mention) {
                                                                                                                if (!bb7Var15.s2() || TextUtils.isEmpty(this.f1.k.message)) {
                                                                                                                    SpannableString spannableString4 = new SpannableString(charSequence);
                                                                                                                    bb7 bb7Var16 = this.f1;
                                                                                                                    if (bb7Var16 != null) {
                                                                                                                        bb7Var16.Y5();
                                                                                                                    }
                                                                                                                    bb7 bb7Var17 = this.f1;
                                                                                                                    Pattern pattern = qy6.U1;
                                                                                                                    qy6.h(bb7Var17.k.entities, bb7Var17.v, spannableString4, sv7.m4);
                                                                                                                    bb7 bb7Var18 = this.f1;
                                                                                                                    if (bb7Var18 != null && (message = bb7Var18.k) != null) {
                                                                                                                        ArrayList<TLRPC.MessageEntity> arrayList4 = message.entities;
                                                                                                                        TextPaint textPaint4 = this.a0;
                                                                                                                        qy6.a(arrayList4, spannableString4, textPaint4 == null ? null : textPaint4.getFontMetricsInt());
                                                                                                                    }
                                                                                                                    charSequence9 = spannableString4;
                                                                                                                    if (this.f1.R4()) {
                                                                                                                        charSequence9 = spannableString4;
                                                                                                                        if (TextUtils.isEmpty(this.f1.k.message)) {
                                                                                                                            charSequence9 = new SpannableStringBuilder(m0()).append((CharSequence) spannableString4);
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    CharSequence charSequence29 = this.f1.c2;
                                                                                                                    int measuredWidth = getMeasuredWidth() - bm.M(this.I + 23);
                                                                                                                    bb7 bb7Var19 = this.f1;
                                                                                                                    charSequence9 = charSequence29;
                                                                                                                    if (bb7Var19.b2) {
                                                                                                                        charSequence9 = bm.R(charSequence29, (String) bb7Var19.a2.get(0), measuredWidth, this.a0);
                                                                                                                    }
                                                                                                                }
                                                                                                                bm.y1(charSequence9, this.f1.a2, this.J4);
                                                                                                                charSequence10 = charSequence9;
                                                                                                            } else if (bb7Var15.P3()) {
                                                                                                                TLRPC.User X1 = mj7.s1(this.F0).X1(Long.valueOf(this.f1.A0()));
                                                                                                                if (X1 != null) {
                                                                                                                    str6 = tlc.j(X1);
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
                                                                                                                charSequence10 = ii6.Z(2131743996, objArr2);
                                                                                                            } else {
                                                                                                                charSequence10 = ii6.L0(2131744173);
                                                                                                            }
                                                                                                            bb7 bb7Var20 = this.f1;
                                                                                                            if (bb7Var20.k.media == null || bb7Var20.H3()) {
                                                                                                                TL_iv.RichMessage richMessage2 = this.f1.k.rich_message;
                                                                                                                charSequence27 = charSequence10;
                                                                                                                if (richMessage2 != null) {
                                                                                                                    charSequence27 = charSequence10;
                                                                                                                    if (richMessage2.blocks.size() == 1) {
                                                                                                                        charSequence27 = charSequence10;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            this.a0 = eyb.E0[this.E0 ? 1 : 0];
                                                                                                            charSequence27 = charSequence10;
                                                                                                        }
                                                                                                    } else {
                                                                                                        bb7 captionMessage = getCaptionMessage();
                                                                                                        CharSequence charSequence30 = captionMessage.z;
                                                                                                        if (charSequence30 == null) {
                                                                                                            charSequence30 = captionMessage.k.message;
                                                                                                        }
                                                                                                        if (captionMessage.R4()) {
                                                                                                            str33 = m0();
                                                                                                        } else if (!this.V) {
                                                                                                            str33 = "";
                                                                                                        } else if (captionMessage.J4()) {
                                                                                                            str33 = "📹 ";
                                                                                                        } else if (captionMessage.R4()) {
                                                                                                            str33 = "🎤 ";
                                                                                                        } else if (!captionMessage.K3()) {
                                                                                                            str33 = captionMessage.S3() ? "🖼 " : "📎 ";
                                                                                                        }
                                                                                                        if (!captionMessage.s2() || TextUtils.isEmpty(captionMessage.k.message)) {
                                                                                                            SpannableString spannableString5 = new SpannableString(charSequence30);
                                                                                                            if (captionMessage.k != null) {
                                                                                                                captionMessage.Y5();
                                                                                                                qy6.h(captionMessage.k.entities, charSequence30, spannableString5, sv7.m4);
                                                                                                                ArrayList<TLRPC.MessageEntity> arrayList5 = captionMessage.k.entities;
                                                                                                                TextPaint textPaint5 = this.a0;
                                                                                                                qy6.a(arrayList5, spannableString5, textPaint5 == null ? null : textPaint5.getFontMetricsInt());
                                                                                                            }
                                                                                                            charSequence27 = new SpannableStringBuilder(str33).append((CharSequence) spannableString5);
                                                                                                        } else {
                                                                                                            CharSequence charSequence31 = captionMessage.c2;
                                                                                                            int measuredWidth2 = getMeasuredWidth() - bm.M(this.I + 47);
                                                                                                            if (this.W) {
                                                                                                                measuredWidth2 = (int) (measuredWidth2 - this.a0.measureText(": "));
                                                                                                            }
                                                                                                            if (measuredWidth2 > 0 && captionMessage.b2) {
                                                                                                                charSequence31 = bm.R(charSequence31, (String) captionMessage.a2.get(0), measuredWidth2, this.a0);
                                                                                                            }
                                                                                                            charSequence27 = new SpannableStringBuilder(str33).append(charSequence31);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (this.f1.g4()) {
                                                                                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence27);
                                                                                            str2 = str5;
                                                                                            spannableStringBuilder4.insert(0, (CharSequence) str2);
                                                                                            spannableStringBuilder4.setSpan(new ip2(getContext().getDrawable(R.drawable.msg_mini_replystory).mutate()), 0, 1, 0);
                                                                                            charSequence7 = spannableStringBuilder4;
                                                                                        } else {
                                                                                            str2 = str5;
                                                                                            charSequence7 = charSequence27;
                                                                                        }
                                                                                        CharSequence charSequence32 = charSequence7;
                                                                                        if (this.R1 > 0) {
                                                                                            if (!this.f1.s2() || TextUtils.isEmpty(this.f1.k.message)) {
                                                                                                int length3 = charSequence7.length();
                                                                                                CharSequence charSequence33 = charSequence7;
                                                                                                if (length3 > 150) {
                                                                                                    charSequence33 = charSequence7.subSequence(0, sv7.f2);
                                                                                                }
                                                                                                M2 = bm.M2(charSequence33);
                                                                                            } else {
                                                                                                M2 = this.f1.c2;
                                                                                                int measuredWidth3 = getMeasuredWidth() - bm.M((((this.L4 + 2) * this.R1) + (this.I + 23)) + 3);
                                                                                                bb7 bb7Var21 = this.f1;
                                                                                                if (bb7Var21.b2) {
                                                                                                    M2 = bm.R(M2, (String) bb7Var21.a2.get(0), measuredWidth3, this.a0);
                                                                                                }
                                                                                            }
                                                                                            CharSequence spannableStringBuilder5 = !(M2 instanceof SpannableStringBuilder) ? new SpannableStringBuilder(M2) : M2;
                                                                                            SpannableStringBuilder spannableStringBuilder6 = (SpannableStringBuilder) spannableStringBuilder5;
                                                                                            spannableStringBuilder6.insert(0, (CharSequence) " ");
                                                                                            spannableStringBuilder6.setSpan(new ii3(bm.M(((this.L4 + 2) * this.R1) + 3)), 0, 1, 33);
                                                                                            ry3.l(spannableStringBuilder6, eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                            CharSequence charSequence34 = spannableStringBuilder5;
                                                                                            if (this.f1.s2()) {
                                                                                                CharSequence y14 = bm.y1(spannableStringBuilder6, this.f1.a2, this.J4);
                                                                                                charSequence34 = spannableStringBuilder5;
                                                                                                if (y14 != null) {
                                                                                                    charSequence34 = y14;
                                                                                                }
                                                                                            }
                                                                                            z3 = false;
                                                                                            charSequence32 = charSequence34;
                                                                                        }
                                                                                        charSequence8 = charSequence32;
                                                                                        if (this.f1.l3()) {
                                                                                            charSequence8 = charSequence32;
                                                                                            if (this.f1.r5()) {
                                                                                                this.x0 = true;
                                                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(charSequence32);
                                                                                                spannableStringBuilder7.insert(0, (CharSequence) str2);
                                                                                                ip2 ip2Var = new ip2(getContext().getDrawable(R.drawable.mini_forwarded).mutate());
                                                                                                ip2Var.x = 0.9f;
                                                                                                spannableStringBuilder7.setSpan(ip2Var, 0, 1, 0);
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
                                                                                String V4 = bm.V(V3);
                                                                                TLRPC.Chat chat9 = this.g2;
                                                                                if (chat9 != null && chat9.forum && !this.P && !this.O) {
                                                                                    CharSequence i24 = mj7.s1(this.F0).j4.i(this.g2, this.f1, this.a0);
                                                                                    if (!TextUtils.isEmpty(i24)) {
                                                                                        SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("-");
                                                                                        ip2 ip2Var2 = new ip2(a.b.getDrawable(R.drawable.msg_mini_forumarrow).mutate());
                                                                                        if (!this.r2 && !hoa.l1) {
                                                                                            i23 = eyb.e9;
                                                                                        }
                                                                                        ip2Var2.a(i23);
                                                                                        spannableStringBuilder8.setSpan(ip2Var2, 0, 1, 0);
                                                                                        ?? spannableStringBuilder9 = new SpannableStringBuilder();
                                                                                        spannableStringBuilder9.append(V4).append((CharSequence) spannableStringBuilder8).append(i24);
                                                                                        str7 = spannableStringBuilder9;
                                                                                        SpannableStringBuilder S2 = S(i, str7, E1, false);
                                                                                        if (!this.O || ((this.r2 || hoa.l1) && (this.J0 == 0 || S2.length() <= 0))) {
                                                                                            i6 = 0;
                                                                                        } else {
                                                                                            try {
                                                                                                fs4Var = new fs4(eyb.e9, this.J4);
                                                                                                i6 = str7.length() + 1;
                                                                                            } catch (Exception e) {
                                                                                                e = e;
                                                                                                i6 = 0;
                                                                                            }
                                                                                            try {
                                                                                                S2.setSpan(fs4Var, 0, i6, 33);
                                                                                            } catch (Exception e2) {
                                                                                                e = e2;
                                                                                                cg4.f(e);
                                                                                                l = ry3.l(S2, eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                if (this.f1.s2()) {
                                                                                                }
                                                                                                if (this.R1 > 0) {
                                                                                                }
                                                                                                charSequence12 = l;
                                                                                                str8 = str7;
                                                                                                z3 = false;
                                                                                                charSequence14 = charSequence12;
                                                                                                str10 = str8;
                                                                                                if (this.K0 == 0) {
                                                                                                }
                                                                                                CharSequence charSequence35 = charSequence14;
                                                                                                charSequence4 = charSequence2;
                                                                                                charSequence5 = charSequence35;
                                                                                                z16 = z3;
                                                                                                i4 = i3;
                                                                                                L0 = str12;
                                                                                                z5 = z18;
                                                                                                str27 = null;
                                                                                                if (!this.x0) {
                                                                                                }
                                                                                                if (TextUtils.isEmpty(this.I0)) {
                                                                                                }
                                                                                                str13 = "";
                                                                                                bb7Var4 = this.f1;
                                                                                                if (bb7Var4 != null) {
                                                                                                }
                                                                                                this.Q2 = false;
                                                                                                this.R2 = false;
                                                                                                this.S2 = bb7Var4 == null && bb7Var4.p4() && this.H0 == glc.h(this.F0).e();
                                                                                                z7 = false;
                                                                                                this.G3 = false;
                                                                                                this.b4 = false;
                                                                                                this.c4 = false;
                                                                                                this.d4 = false;
                                                                                                this.t3 = false;
                                                                                                str14 = str3;
                                                                                                str15 = str14;
                                                                                                this.P2 = z7;
                                                                                                s1 = mj7.s1(this.F0);
                                                                                                if (this.j1 == 0) {
                                                                                                }
                                                                                                str16 = str13;
                                                                                                str17 = this.L0;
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
                                                                                                if (L()) {
                                                                                                }
                                                                                                if (ii6.a0) {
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
                                                                                                M9 = this.y2 - bm.M(12.0f);
                                                                                                if (M9 < 0) {
                                                                                                }
                                                                                                if (charSequence16 instanceof String) {
                                                                                                }
                                                                                                if (this.D2) {
                                                                                                }
                                                                                                float f10 = M9;
                                                                                                this.R = eyb.y0[this.E0 ? 1 : 0].measureText(charSequence16.toString()) > f10;
                                                                                                if (!this.Q) {
                                                                                                }
                                                                                                CharSequence l3 = ry3.l(charSequence16, eyb.y0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                bb7 bb7Var22 = this.f1;
                                                                                                if (bb7Var22 == null) {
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
                                                                                                M3 = bm.M(11.0f);
                                                                                                this.q3 = bm.M(32.0f);
                                                                                                this.M2 = bm.M(13.0f);
                                                                                                this.u3 = bm.M(42.33f);
                                                                                                this.C3 = bm.M(43.0f);
                                                                                                this.M3 = bm.M(42.33f);
                                                                                                this.W2 = bm.M(13.0f);
                                                                                                int measuredWidth4 = getMeasuredWidth() - bm.M(this.I + 21);
                                                                                                if (ii6.a0) {
                                                                                                }
                                                                                                this.u0.F.set(M4, M3, bm.M(56.0f) + M4, bm.M(56.0f) + M3);
                                                                                                i11 = 0;
                                                                                                while (true) {
                                                                                                    imageReceiverArr = this.V1;
                                                                                                    if (i11 < imageReceiverArr.length) {
                                                                                                    }
                                                                                                    imageReceiverArr[i11].i0(((this.L4 + 2) * i11) + M5, ((bm.M(31.0f) + M3) + (this.Q ? bm.M(20.0f) : 0)) - ((this.r2 || hoa.l1 || (q9dVar = this.t0) == null || q9dVar.i()) ? 0 : bm.M(9.0f)), bm.M(18.0f), bm.M(18.0f));
                                                                                                    i11++;
                                                                                                }
                                                                                                i12 = measuredWidth4;
                                                                                                i13 = M3;
                                                                                                if (ii6.a0) {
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
                                                                                                if (z16) {
                                                                                                }
                                                                                                max = Math.max(bm.M(12.0f), i12);
                                                                                                this.g3 = bm.M((!this.r2 || hoa.l1) ? 58.0f : 62.0f);
                                                                                                if (!this.r2) {
                                                                                                }
                                                                                                this.g3 -= bm.M(!X() ? 10.0f : 12.0f);
                                                                                                X = X();
                                                                                                boolean z25 = this.r2;
                                                                                                if (!X) {
                                                                                                }
                                                                                                if (this.Q) {
                                                                                                }
                                                                                                this.n3 = bn.update(0, (View) this, this.n3, this.s3);
                                                                                                if (TextUtils.isEmpty(str19)) {
                                                                                                }
                                                                                                this.o3 = bn.update(0, (View) this, this.o3, this.h3);
                                                                                                if (!TextUtils.isEmpty(charSequence15)) {
                                                                                                }
                                                                                                if (charSequence17 instanceof Spannable) {
                                                                                                }
                                                                                                if (this.r2) {
                                                                                                }
                                                                                                this.a0 = eyb.C0[this.E0 ? 1 : 0];
                                                                                                charSequence21 = charSequence18;
                                                                                                charSequence22 = null;
                                                                                                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                                                                                if (this.r2) {
                                                                                                }
                                                                                                if (this.R1 > 0) {
                                                                                                }
                                                                                                int i25 = max;
                                                                                                TextPaint textPaint6 = this.a0;
                                                                                                float M11 = bm.M(1.0f);
                                                                                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                                                                                this.e3 = lab.b(charSequence21, textPaint6, i25, M11, i25, charSequence22 == null ? 1 : 2);
                                                                                                max = i25;
                                                                                                this.i3.addAll(this.j3);
                                                                                                this.j3.clear();
                                                                                                b2 = 3;
                                                                                                dza.b(this, this.e3, -2, -2, this.i3, this.j3);
                                                                                                this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                                                                                                z13 = ii6.a0;
                                                                                                StaticLayout staticLayout4 = this.z2;
                                                                                                if (z13) {
                                                                                                }
                                                                                                staticLayout2 = this.f3;
                                                                                                if (staticLayout2 != null) {
                                                                                                }
                                                                                                l0();
                                                                                            }
                                                                                        }
                                                                                        l = ry3.l(S2, eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                        if (this.f1.s2() && (y1 = bm.y1(l, this.f1.a2, this.J4)) != null) {
                                                                                            l = y1;
                                                                                        }
                                                                                        if (this.R1 > 0) {
                                                                                            if (!(l instanceof SpannableStringBuilder)) {
                                                                                                l = new SpannableStringBuilder(l);
                                                                                            }
                                                                                            SpannableStringBuilder spannableStringBuilder10 = (SpannableStringBuilder) l;
                                                                                            if (i6 >= spannableStringBuilder10.length()) {
                                                                                                spannableStringBuilder10.append((CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new ii3(bm.M(((this.L4 + 2) * this.R1) + 3)), spannableStringBuilder10.length() - 1, spannableStringBuilder10.length(), 33);
                                                                                            } else {
                                                                                                spannableStringBuilder10.insert(i6, (CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new ii3(bm.M(((this.L4 + 2) * this.R1) + 3)), i6, i6 + 1, 33);
                                                                                            }
                                                                                        }
                                                                                        charSequence12 = l;
                                                                                        str8 = str7;
                                                                                        z3 = false;
                                                                                        charSequence14 = charSequence12;
                                                                                        str10 = str8;
                                                                                        if (this.K0 == 0) {
                                                                                            str12 = N();
                                                                                        } else if (this.J0 != 0) {
                                                                                            str12 = M();
                                                                                        } else {
                                                                                            CharSequence charSequence36 = charSequence14;
                                                                                            charSequence4 = charSequence2;
                                                                                            charSequence5 = charSequence36;
                                                                                            z16 = z3;
                                                                                            i4 = i3;
                                                                                            L0 = str10;
                                                                                            z5 = z18;
                                                                                            str27 = null;
                                                                                        }
                                                                                        CharSequence charSequence352 = charSequence14;
                                                                                        charSequence4 = charSequence2;
                                                                                        charSequence5 = charSequence352;
                                                                                        z16 = z3;
                                                                                        i4 = i3;
                                                                                        L0 = str12;
                                                                                        z5 = z18;
                                                                                        str27 = null;
                                                                                    }
                                                                                }
                                                                                str7 = V4;
                                                                                SpannableStringBuilder S22 = S(i, str7, E1, false);
                                                                                if (this.O) {
                                                                                }
                                                                                i6 = 0;
                                                                                l = ry3.l(S22, eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                if (this.f1.s2()) {
                                                                                    l = y1;
                                                                                }
                                                                                if (this.R1 > 0) {
                                                                                }
                                                                                charSequence12 = l;
                                                                                str8 = str7;
                                                                                z3 = false;
                                                                                charSequence14 = charSequence12;
                                                                                str10 = str8;
                                                                                if (this.K0 == 0) {
                                                                                }
                                                                                CharSequence charSequence3522 = charSequence14;
                                                                                charSequence4 = charSequence2;
                                                                                charSequence5 = charSequence3522;
                                                                                z16 = z3;
                                                                                i4 = i3;
                                                                                L0 = str12;
                                                                                z5 = z18;
                                                                                str27 = null;
                                                                            } else {
                                                                                bb7 bb7Var23 = this.f1;
                                                                                TLRPC.MessageAction messageAction = bb7Var23.k.action;
                                                                                if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                                                                                    boolean Q3 = bb7Var23.Q3();
                                                                                    boolean z26 = ((TLRPC.TL_messageActionPhoneCall) messageAction).video;
                                                                                    charSequence13 = Q3 ? ri3.a(z26 ? R.drawable.dialog_media_outgoing_video_call_20 : R.drawable.dialog_media_outgoing_call_20, charSequence, false) : ri3.a(z26 ? R.drawable.dialog_media_incoming_video_call_20 : R.drawable.dialog_media_incoming_call_20, charSequence, false);
                                                                                } else if (bf2.V(this.g2) && (this.f1.k.action instanceof TLRPC.TL_messageActionChannelMigrateFrom)) {
                                                                                    charSequence13 = "";
                                                                                    z17 = false;
                                                                                } else {
                                                                                    CharSequence charSequence37 = this.f1.w;
                                                                                    charSequence13 = charSequence37;
                                                                                    if (charSequence37 == null) {
                                                                                        charSequence13 = charSequence;
                                                                                    }
                                                                                }
                                                                                this.a0 = eyb.E0[this.E0 ? 1 : 0];
                                                                                charSequence8 = charSequence13;
                                                                                if (this.f1.D == 21) {
                                                                                    j0();
                                                                                    charSequence8 = y(charSequence13);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            M = M();
                                                                        }
                                                                        charSequence12 = M;
                                                                        str8 = null;
                                                                        z3 = false;
                                                                        charSequence14 = charSequence12;
                                                                        str10 = str8;
                                                                        if (this.K0 == 0) {
                                                                        }
                                                                        CharSequence charSequence35222 = charSequence14;
                                                                        charSequence4 = charSequence2;
                                                                        charSequence5 = charSequence35222;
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
                                                                    if (this.K0 == 0) {
                                                                    }
                                                                    CharSequence charSequence352222 = charSequence14;
                                                                    charSequence4 = charSequence2;
                                                                    charSequence5 = charSequence352222;
                                                                    z16 = z3;
                                                                    i4 = i3;
                                                                    L0 = str12;
                                                                    z5 = z18;
                                                                    str27 = null;
                                                                }
                                                                str10 = null;
                                                                charSequence14 = charSequence8;
                                                                if (this.K0 == 0) {
                                                                }
                                                                CharSequence charSequence3522222 = charSequence14;
                                                                charSequence4 = charSequence2;
                                                                charSequence5 = charSequence3522222;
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
                                                            if (this.K0 == 0) {
                                                            }
                                                            CharSequence charSequence35222222 = charSequence14;
                                                            charSequence4 = charSequence2;
                                                            charSequence5 = charSequence35222222;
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
                                                if (this.K0 == 0) {
                                                }
                                                CharSequence charSequence352222222 = charSequence14;
                                                charSequence4 = charSequence2;
                                                charSequence5 = charSequence352222222;
                                                z16 = z3;
                                                i4 = i3;
                                                L0 = str12;
                                                z5 = z18;
                                                str27 = null;
                                            } else if (this.K0 != 0) {
                                                Z = N();
                                            } else if (this.J0 != 0) {
                                                Z = M();
                                            } else {
                                                TLRPC.EncryptedChat encryptedChat2 = this.h2;
                                                if (encryptedChat2 != null) {
                                                    this.a0 = eyb.E0[this.E0 ? 1 : 0];
                                                    if (encryptedChat2 instanceof TLRPC.TL_encryptedChatRequested) {
                                                        Z = ii6.L0(2131751088);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatWaiting) {
                                                        Z = ii6.Z(2131753743, tlc.j(this.f2));
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatDiscarded) {
                                                        Z = ii6.L0(2131751087);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                                        Z = encryptedChat2.admin_id == glc.h(this.F0).e() ? ii6.Z(2131751099, tlc.j(this.f2)) : ii6.L0(2131751100);
                                                    }
                                                } else if (this.j1 == 3 && tlc.D(this.f2)) {
                                                    om3 om3Var2 = this.D4;
                                                    int i26 = (om3Var2 == null || !om3Var2.P0) ? 2131745536 : 2131745535;
                                                    charSequence4 = charSequence2;
                                                    charSequence5 = ii6.L0(i26);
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
                                        CharSequence charSequence38 = Z;
                                        charSequence4 = charSequence2;
                                        charSequence5 = charSequence38;
                                        z16 = z3;
                                        i4 = i3;
                                        L0 = null;
                                        str3 = null;
                                        z5 = z18;
                                    }
                                } else {
                                    this.l2 = null;
                                    this.k2 = false;
                                    charSequence5 = this.I0;
                                    this.a0 = eyb.C0[this.E0 ? 1 : 0];
                                    L0 = null;
                                    str3 = null;
                                    z5 = z18;
                                    charSequence4 = "";
                                    i4 = -1;
                                }
                                if (!this.x0 && !W() && !X() && !V() && this.l2 == null && (bb7Var5 = this.f1) != null && (message3 = bb7Var5.k) != null && (message3.action instanceof TLRPC.TL_messageActionStarGift)) {
                                    this.y0 = true;
                                    SpannableStringBuilder spannableStringBuilder11 = new SpannableStringBuilder(charSequence5);
                                    spannableStringBuilder11.insert(0, (CharSequence) str2);
                                    ip2 ip2Var3 = new ip2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    ip2Var3.I = 1.25f;
                                    ip2Var3.J = 1.25f;
                                    ip2Var3.H = 0.9f;
                                    ip2Var3.x = 0.9f;
                                    spannableStringBuilder11.setSpan(ip2Var3, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.f1.k.action).message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        this.a0 = eyb.C0[this.E0 ? 1 : 0];
                                    }
                                    charSequence5 = spannableStringBuilder11;
                                }
                                if (TextUtils.isEmpty(this.I0)) {
                                    if (this.l2 != null) {
                                        str13 = ii6.e1(r6.date);
                                    } else {
                                        int i27 = this.R0;
                                        if (i27 != 0) {
                                            str13 = ii6.e1(i27);
                                        } else {
                                            if (this.f1 != null) {
                                                str13 = ii6.e1(r6.k.date);
                                            }
                                        }
                                    }
                                    bb7Var4 = this.f1;
                                    if (bb7Var4 != null || this.r0) {
                                        this.Q2 = false;
                                        this.R2 = false;
                                        this.S2 = bb7Var4 == null && bb7Var4.p4() && this.H0 == glc.h(this.F0).e();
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
                                            int i28 = this.S0;
                                            int i29 = this.U0;
                                            int i30 = i28 + i29;
                                            if (i30 <= 0) {
                                                z10 = false;
                                                this.G3 = false;
                                                this.b4 = false;
                                                str25 = str3;
                                                str24 = str25;
                                            } else if (i28 > i29) {
                                                this.G3 = true;
                                                z10 = false;
                                                this.b4 = false;
                                                str24 = String.format(str, Integer.valueOf(i30));
                                                str25 = str3;
                                            } else {
                                                z10 = false;
                                                this.G3 = false;
                                                this.b4 = true;
                                                str25 = String.format(str, Integer.valueOf(i30));
                                                str24 = str3;
                                            }
                                            this.c4 = z10;
                                            this.d4 = z10;
                                        } else {
                                            String str34 = str;
                                            if (this.h1) {
                                                this.G3 = false;
                                                z17 = false;
                                                str22 = str3;
                                                z8 = true;
                                            } else {
                                                int i31 = this.S0;
                                                z8 = true;
                                                if (i31 != 0) {
                                                    this.G3 = true;
                                                    str22 = String.format(str34, Integer.valueOf(i31));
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
                                        if (this.f1.P3() && this.l2 == null && z17) {
                                            bb7 bb7Var24 = this.f1;
                                            if (!(bb7Var24.k.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                                                if (bb7Var24.p4()) {
                                                    z9 = false;
                                                    this.Q2 = false;
                                                    this.R2 = false;
                                                    this.S2 = true;
                                                    this.t3 = false;
                                                } else {
                                                    z9 = false;
                                                    if (this.f1.o4()) {
                                                        this.Q2 = false;
                                                        this.R2 = false;
                                                        this.S2 = false;
                                                        this.t3 = true;
                                                        this.G3 = false;
                                                        this.b4 = false;
                                                    } else if (this.f1.r4()) {
                                                        TLRPC.TL_forumTopic tL_forumTopic = this.N;
                                                        if (tL_forumTopic != null) {
                                                            this.Q2 = tL_forumTopic.read_outbox_max_id >= this.f1.f1();
                                                        } else if (this.N0) {
                                                            int i32 = this.H4;
                                                            this.Q2 = (i32 > 0 && i32 >= this.f1.f1()) || !this.f1.H4() || (bf2.T(this.g2) && !this.g2.megagroup);
                                                        } else {
                                                            this.Q2 = !this.f1.H4() || (bf2.T(this.g2) && !this.g2.megagroup);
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
                                    s1 = mj7.s1(this.F0);
                                    if (this.j1 == 0 && s1.G2(this.H0, true)) {
                                        this.z3 = true;
                                        this.P2 = true;
                                        i8 = s1.v2;
                                        if (i8 != 0) {
                                            str13 = ii6.L0(2131743339);
                                        } else if (i8 == 1) {
                                            str13 = ii6.N0("PsaType_" + s1.x2);
                                            if (TextUtils.isEmpty(str13)) {
                                                str13 = ii6.L0(2131746235);
                                            }
                                            if (!TextUtils.isEmpty(s1.w2)) {
                                                charSequence5 = s1.w2;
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
                                                    j2 = mj7.s1(this.F0).j4.j(this.g2, this.f1, this.a0, this.h0);
                                                    if (j2 == null) {
                                                        str18 = L0;
                                                        V2 = "";
                                                        if (V2 != null && V2.length() == 0) {
                                                            V2 = ii6.L0(2131749049);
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
                                                } else if (this.P) {
                                                    Drawable[] drawableArr3 = this.h0;
                                                    ?? r62 = drawableArr3;
                                                    if (drawableArr3 == null) {
                                                        Drawable[] drawableArr4 = new Drawable[1];
                                                        this.h0 = drawableArr4;
                                                        r62 = drawableArr4;
                                                    }
                                                    r62[0] = str3;
                                                    boolean z27 = this.g0;
                                                    TLRPC.TL_forumTopic tL_forumTopic2 = this.N;
                                                    j2 = z27 ? ps4.j(tL_forumTopic2, eyb.y0[this.E0 ? 1 : 0], r62) : bm.V(tL_forumTopic2.title);
                                                } else {
                                                    if (!chat10.monoforum || chat10.linked_monoforum_id == 0) {
                                                        str18 = L0;
                                                        V2 = bm.V(chat10.title);
                                                    } else {
                                                        TLRPC.Chat M02 = mj7.s1(this.F0).M0(Long.valueOf(this.g2.linked_monoforum_id));
                                                        if (M02 != null) {
                                                            ?? spannableStringBuilder12 = new SpannableStringBuilder(bm.V(M02.title));
                                                            spannableStringBuilder12.append(" ");
                                                            int length4 = spannableStringBuilder12.length();
                                                            spannableStringBuilder12.append(ii6.L0(2131748058));
                                                            str18 = L0;
                                                            spannableStringBuilder12.setSpan(new mj4(ii6.L0(2131748058), eyb.s6, this.J4), length4, spannableStringBuilder12.length(), 33);
                                                            str21 = spannableStringBuilder12;
                                                        } else {
                                                            str18 = L0;
                                                            str21 = bm.V(this.g2.title);
                                                        }
                                                        V2 = str21;
                                                    }
                                                    if (V2 != null) {
                                                        V2 = ii6.L0(2131749049);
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
                                                V2 = j2;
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
                                                TLRPC.User user6 = this.f2;
                                                if (user6 != null) {
                                                    if (tlc.B(user6)) {
                                                        V2 = ii6.L0(2131745906);
                                                    } else if (tlc.u(this.f2)) {
                                                        V2 = ii6.L0(2131754237);
                                                    } else if (!tlc.D(this.f2) || this.q0) {
                                                        if (this.P) {
                                                            Drawable[] drawableArr5 = this.h0;
                                                            ?? r0 = drawableArr5;
                                                            if (drawableArr5 == null) {
                                                                Drawable[] drawableArr6 = new Drawable[1];
                                                                this.h0 = drawableArr6;
                                                                r0 = drawableArr6;
                                                            }
                                                            r0[0] = str3;
                                                            boolean z28 = this.g0;
                                                            TLRPC.TL_forumTopic tL_forumTopic3 = this.N;
                                                            V2 = z28 ? ps4.j(tL_forumTopic3, eyb.y0[this.E0 ? 1 : 0], r0) : bm.V(tL_forumTopic3.title);
                                                        } else {
                                                            V2 = bm.V(tlc.r(this.f2));
                                                        }
                                                    } else if (this.r0) {
                                                        V2 = ii6.L0(2131748014);
                                                    } else if (this.u2) {
                                                        V2 = ii6.L0(2131750454);
                                                    } else {
                                                        if (this.j1 == 3) {
                                                            this.z3 = true;
                                                        }
                                                        V2 = ii6.L0(2131745541);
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
                                                this.N2 = new StaticLayout(str16, timeTextPaint, ceil, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                i9 = bm.M(getIsPinned() ? 24.0f : 0.0f) + ceil;
                                                if (ii6.a0) {
                                                    this.L2 = bm.M(15.0f);
                                                } else {
                                                    this.L2 = e37.x(15.0f, getMeasuredWidth(), i9);
                                                }
                                            } else {
                                                this.N2 = str3;
                                                this.L2 = 0;
                                                i9 = 0;
                                            }
                                            if (L()) {
                                                boolean z29 = ii6.a0;
                                                int i33 = this.L2;
                                                if (z29) {
                                                    this.O2 = bm.M(4.0f) + i33 + i9;
                                                } else {
                                                    this.O2 = (i33 - eyb.Y0.getIntrinsicWidth()) - bm.M(4.0f);
                                                }
                                                i10 = eyb.Y0.getIntrinsicWidth() + bm.M(4.0f);
                                                i9 += i10;
                                            } else {
                                                i10 = 0;
                                            }
                                            if (ii6.a0) {
                                                x = e37.x(this.I + 13, getMeasuredWidth() - this.x2, i9);
                                                this.y2 = x;
                                                this.x2 += i9;
                                            } else {
                                                x = e37.x(22.0f, getMeasuredWidth() - this.x2, i9);
                                                this.y2 = x;
                                            }
                                            if (this.G2) {
                                                this.y2 = x - (eyb.X0.getIntrinsicWidth() + bm.M(ii6.a0 ? 8.0f : 4.0f));
                                            }
                                            if (this.S2) {
                                                int M12 = bm.M(5.0f) + eyb.U0.getIntrinsicWidth();
                                                this.y2 -= M12;
                                                boolean z30 = ii6.a0;
                                                int i34 = this.L2;
                                                if (z30) {
                                                    this.V2 = bm.M(5.0f) + i34 + i9;
                                                    this.x2 += M12;
                                                } else {
                                                    this.V2 = (i34 - i10) - M12;
                                                }
                                            } else if (this.R2) {
                                                int M13 = bm.M(5.0f) + eyb.Q0.getIntrinsicWidth();
                                                int i35 = this.y2 - M13;
                                                this.y2 = i35;
                                                if (this.Q2) {
                                                    this.y2 = qs9.f(8.0f, eyb.T0.getIntrinsicWidth(), i35);
                                                    boolean z31 = ii6.a0;
                                                    int i36 = this.L2;
                                                    if (z31) {
                                                        int M14 = bm.M(5.0f) + i36 + i9;
                                                        this.T2 = M14;
                                                        this.X2 = bm.M(5.5f) + M14;
                                                        this.x2 = ds1.k(8.0f, eyb.T0.getIntrinsicWidth() + M13, this.x2);
                                                    } else {
                                                        int i37 = (i36 - i10) - M13;
                                                        this.X2 = i37;
                                                        this.T2 = i37 - bm.M(5.5f);
                                                    }
                                                } else {
                                                    boolean z32 = ii6.a0;
                                                    int i38 = this.L2;
                                                    if (z32) {
                                                        this.U2 = bm.M(5.0f) + i38 + i9;
                                                        this.x2 += M13;
                                                    } else {
                                                        this.U2 = (i38 - i10) - M13;
                                                    }
                                                }
                                            }
                                            z11 = (!this.Z0 || this.Q0 || this.b1 || this.c1 > 0.0f) && !this.j4 && ((b = this.p4) == 0 || b == 3);
                                            if (!this.l4 && this.n4.c() != null) {
                                                int M15 = bm.M(36.0f);
                                                if (z11) {
                                                    M15 += eyb.Z0.getIntrinsicWidth() + bm.M(6.0f);
                                                }
                                                this.y2 -= M15;
                                                if (ii6.a0) {
                                                    this.x2 += M15;
                                                }
                                            } else if (z11) {
                                                int intrinsicWidth = eyb.Z0.getIntrinsicWidth() + bm.M(6.0f);
                                                if (this.l4) {
                                                    intrinsicWidth += bm.M(36.0f);
                                                } else if (this.p4 == 3) {
                                                    intrinsicWidth += eyb.f1.getIntrinsicWidth() + bm.M(6.0f);
                                                }
                                                this.y2 -= intrinsicWidth;
                                                if (ii6.a0) {
                                                    this.x2 += intrinsicWidth;
                                                }
                                            } else if (this.j4) {
                                                int intrinsicWidth2 = eyb.c1.getIntrinsicWidth() + bm.M(6.0f);
                                                this.y2 -= intrinsicWidth2;
                                                if (ii6.a0) {
                                                    this.x2 += intrinsicWidth2;
                                                }
                                            } else if (this.l4) {
                                                int M16 = bm.M(36.0f);
                                                this.y2 -= M16;
                                                if (ii6.a0) {
                                                    this.x2 += M16;
                                                }
                                            } else if (this.p4 != 0) {
                                                int M17 = bm.M(6.0f);
                                                byte b4 = this.p4;
                                                int intrinsicWidth3 = (b4 != 1 ? b4 != 3 ? eyb.e1 : eyb.f1 : eyb.d1).getIntrinsicWidth() + M17;
                                                this.y2 -= intrinsicWidth3;
                                                if (ii6.a0) {
                                                    this.x2 += intrinsicWidth3;
                                                }
                                            }
                                            if (this.k4) {
                                                this.y2 -= bm.M(21.0f);
                                            }
                                            M9 = this.y2 - bm.M(12.0f);
                                            if (M9 < 0) {
                                                M9 = 0;
                                            }
                                            if (charSequence16 instanceof String) {
                                                charSequence16 = ((String) charSequence16).replace(c, ' ');
                                            }
                                            if (this.D2) {
                                                f3 = 36.0f;
                                                try {
                                                    this.A2 = charSequence16.length() == TextUtils.ellipsize(charSequence16, eyb.y0[this.E0 ? 1 : 0], (float) M9, TextUtils.TruncateAt.END).length();
                                                    M9 += bm.M(48.0f);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    cg4.f(e);
                                                    this.p3 = bn.update(0, (View) this, this.p3, this.z2);
                                                    if (this.r2) {
                                                    }
                                                    f4 = 39.0f;
                                                    f5 = 8.0f;
                                                    f6 = 13.0f;
                                                    M3 = bm.M(11.0f);
                                                    this.q3 = bm.M(32.0f);
                                                    this.M2 = bm.M(13.0f);
                                                    this.u3 = bm.M(42.33f);
                                                    this.C3 = bm.M(43.0f);
                                                    this.M3 = bm.M(42.33f);
                                                    this.W2 = bm.M(13.0f);
                                                    int measuredWidth42 = getMeasuredWidth() - bm.M(this.I + 21);
                                                    if (ii6.a0) {
                                                    }
                                                    this.u0.F.set(M4, M3, bm.M(56.0f) + M4, bm.M(56.0f) + M3);
                                                    i11 = 0;
                                                    while (true) {
                                                        imageReceiverArr = this.V1;
                                                        if (i11 < imageReceiverArr.length) {
                                                        }
                                                        imageReceiverArr[i11].i0(((this.L4 + 2) * i11) + M5, ((bm.M(31.0f) + M3) + (this.Q ? bm.M(20.0f) : 0)) - ((this.r2 || hoa.l1 || (q9dVar = this.t0) == null || q9dVar.i()) ? 0 : bm.M(9.0f)), bm.M(18.0f), bm.M(18.0f));
                                                        i11++;
                                                    }
                                                    i12 = measuredWidth42;
                                                    i13 = M3;
                                                    if (ii6.a0) {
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
                                                    if (z16) {
                                                    }
                                                    max = Math.max(bm.M(12.0f), i12);
                                                    this.g3 = bm.M((!this.r2 || hoa.l1) ? 58.0f : 62.0f);
                                                    if (!this.r2) {
                                                    }
                                                    this.g3 -= bm.M(!X() ? 10.0f : 12.0f);
                                                    X = X();
                                                    boolean z252 = this.r2;
                                                    if (!X) {
                                                    }
                                                    if (this.Q) {
                                                    }
                                                    this.n3 = bn.update(0, (View) this, this.n3, this.s3);
                                                    if (TextUtils.isEmpty(str19)) {
                                                    }
                                                    this.o3 = bn.update(0, (View) this, this.o3, this.h3);
                                                    if (!TextUtils.isEmpty(charSequence15)) {
                                                    }
                                                    if (charSequence17 instanceof Spannable) {
                                                    }
                                                    if (this.r2) {
                                                    }
                                                    this.a0 = eyb.C0[this.E0 ? 1 : 0];
                                                    charSequence21 = charSequence18;
                                                    charSequence22 = null;
                                                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                                    if (this.r2) {
                                                    }
                                                    if (this.R1 > 0) {
                                                    }
                                                    int i252 = max;
                                                    TextPaint textPaint62 = this.a0;
                                                    float M112 = bm.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                                    this.e3 = lab.b(charSequence21, textPaint62, i252, M112, i252, charSequence22 == null ? 1 : 2);
                                                    max = i252;
                                                    this.i3.addAll(this.j3);
                                                    this.j3.clear();
                                                    b2 = 3;
                                                    dza.b(this, this.e3, -2, -2, this.i3, this.j3);
                                                    this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                                                    z13 = ii6.a0;
                                                    StaticLayout staticLayout42 = this.z2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.f3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    l0();
                                                }
                                            } else {
                                                f3 = 36.0f;
                                            }
                                            float f102 = M9;
                                            this.R = eyb.y0[this.E0 ? 1 : 0].measureText(charSequence16.toString()) > f102;
                                            if (!this.Q) {
                                                charSequence16 = TextUtils.ellipsize(charSequence16, eyb.y0[this.E0 ? 1 : 0], f102, TextUtils.TruncateAt.END);
                                            }
                                            CharSequence l32 = ry3.l(charSequence16, eyb.y0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                            bb7 bb7Var222 = this.f1;
                                            CharSequence charSequence39 = (bb7Var222 == null && bb7Var222.s2() && (y13 = bm.y1(l32, this.f1.a2, this.J4)) != null) ? y13 : l32;
                                            if (this.Q) {
                                                TextPaint textPaint7 = eyb.y0[this.E0 ? 1 : 0];
                                                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                                                staticLayout3 = lab.b(charSequence39, textPaint7, M9, 0.0f, M9, 2);
                                                this.z2 = staticLayout3;
                                            } else {
                                                staticLayout3 = new StaticLayout(charSequence39, eyb.y0[this.E0 ? 1 : 0], Math.max(M9, this.y2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.z2 = staticLayout3;
                                            }
                                            this.B2 = (this.D2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -bm.M(f3);
                                            this.C2 = this.z2.isRtlCharAt(0);
                                            this.p3 = bn.update(0, (View) this, this.p3, this.z2);
                                            if (this.r2 && !hoa.l1) {
                                                int M18 = bm.M(9.0f);
                                                this.q3 = bm.M(31.0f);
                                                this.M2 = bm.M(f2);
                                                this.u3 = bm.M(38.0f);
                                                this.C3 = bm.M(39.0f);
                                                this.M3 = bm.M(this.P ? 35.0f : 38.0f);
                                                this.W2 = bm.M(f);
                                                i12 = getMeasuredWidth() - bm.M((this.I + 20) - (ii6.a0 ? 0 : 12));
                                                if (ii6.a0) {
                                                    int M19 = bm.M(22.0f);
                                                    this.r3 = M19;
                                                    this.b3 = M19;
                                                    this.d3 = M19;
                                                    this.c3 = M19;
                                                    f4 = 39.0f;
                                                    M7 = getMeasuredWidth() - bm.M(this.H + 52);
                                                    f8 = 9.0f;
                                                    M8 = M7 - bm.M(((this.L4 + 2) * this.R1) + 9);
                                                } else {
                                                    f4 = 39.0f;
                                                    f8 = 9.0f;
                                                    int M20 = bm.M(this.I + 4);
                                                    this.r3 = M20;
                                                    this.b3 = M20;
                                                    this.d3 = M20;
                                                    this.c3 = M20;
                                                    M7 = bm.M(this.H);
                                                    M8 = bm.M(67.0f) + M7;
                                                }
                                                f6 = 13.0f;
                                                f5 = 8.0f;
                                                i13 = M18;
                                                this.u0.F.set(M7, M18, bm.M(52.0f) + M7, bm.M(52.0f) + i13);
                                                int i39 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr3 = this.V1;
                                                    if (i39 >= imageReceiverArr3.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr3[i39].i0(((this.L4 + 2) * i39) + M8, ((bm.M(30.0f) + i13) + (this.Q ? bm.M(20.0f) : 0)) - ((this.r2 || hoa.l1 || (q9dVar3 = this.t0) == null || q9dVar3.i()) ? 0 : bm.M(f8)), bm.M(this.L4), bm.M(this.L4));
                                                    i39++;
                                                }
                                            } else {
                                                f4 = 39.0f;
                                                f5 = 8.0f;
                                                f6 = 13.0f;
                                                M3 = bm.M(11.0f);
                                                this.q3 = bm.M(32.0f);
                                                this.M2 = bm.M(13.0f);
                                                this.u3 = bm.M(42.33f);
                                                this.C3 = bm.M(43.0f);
                                                this.M3 = bm.M(42.33f);
                                                this.W2 = bm.M(13.0f);
                                                int measuredWidth422 = getMeasuredWidth() - bm.M(this.I + 21);
                                                if (ii6.a0) {
                                                    int M21 = bm.M(this.I + 6);
                                                    this.r3 = M21;
                                                    this.b3 = M21;
                                                    this.d3 = M21;
                                                    this.c3 = M21;
                                                    M4 = bm.M(this.H);
                                                    M5 = bm.M(69.0f) + M4;
                                                } else {
                                                    int M22 = bm.M(f2);
                                                    this.r3 = M22;
                                                    this.b3 = M22;
                                                    this.d3 = M22;
                                                    this.c3 = M22;
                                                    M4 = getMeasuredWidth() - bm.M(this.H + 56);
                                                    M5 = M4 - bm.M(31.0f);
                                                }
                                                this.u0.F.set(M4, M3, bm.M(56.0f) + M4, bm.M(56.0f) + M3);
                                                i11 = 0;
                                                while (true) {
                                                    imageReceiverArr = this.V1;
                                                    if (i11 < imageReceiverArr.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr[i11].i0(((this.L4 + 2) * i11) + M5, ((bm.M(31.0f) + M3) + (this.Q ? bm.M(20.0f) : 0)) - ((this.r2 || hoa.l1 || (q9dVar = this.t0) == null || q9dVar.i()) ? 0 : bm.M(9.0f)), bm.M(18.0f), bm.M(18.0f));
                                                    i11++;
                                                }
                                                i12 = measuredWidth422;
                                                i13 = M3;
                                            }
                                            if (ii6.a0) {
                                                this.Y2 = this.b3;
                                                this.Z2 = getMeasuredWidth() - bm.M(64.0f);
                                            } else {
                                                this.Z2 = getMeasuredWidth() - bm.M(this.I);
                                                this.Y2 = bm.M(64.0f);
                                            }
                                            if (this.Q) {
                                                this.q3 = bm.M(20.0f) + this.q3;
                                            }
                                            if (((!this.r2 && !hoa.l1) || X()) && (q9dVar2 = this.t0) != null && !q9dVar2.i()) {
                                                this.M2 -= bm.M(6.0f);
                                                this.W2 -= bm.M(6.0f);
                                            }
                                            if (getIsPinned()) {
                                                if (ii6.a0) {
                                                    this.D3 = bm.M(14.0f);
                                                } else {
                                                    this.D3 = (getMeasuredWidth() - eyb.h1.getIntrinsicWidth()) - bm.M(14.0f);
                                                }
                                            }
                                            if (this.t3) {
                                                int M23 = bm.M(29.0f);
                                                i12 -= M23;
                                                if (ii6.a0) {
                                                    this.v3 = bm.M(15.666f);
                                                    this.b3 += M23;
                                                    this.d3 += M23;
                                                    this.c3 += M23;
                                                    this.r3 += M23;
                                                } else {
                                                    this.v3 = getMeasuredWidth() - bm.M(36.3333f);
                                                }
                                                f7 = 25.0f;
                                            } else if (str20 != null || str27 != null || this.c4 || this.d4) {
                                                f7 = 25.0f;
                                                if (str20 != null) {
                                                    this.O3 = Math.max(bm.M(f5), (int) Math.ceil(eyb.J0.measureText(str20)));
                                                    this.X3 = new StaticLayout(str20, eyb.J0, this.O3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    int M24 = bm.M(f) + this.O3;
                                                    i12 -= M24;
                                                    if (ii6.a0) {
                                                        this.N3 = bm.M(15.666f);
                                                        this.b3 += M24;
                                                        this.d3 += M24;
                                                        this.c3 += M24;
                                                        this.r3 += M24;
                                                    } else {
                                                        this.N3 = dt8.C(12.666f, this.O3, getMeasuredWidth() - bm.M(15.666f));
                                                    }
                                                    this.G3 = true;
                                                } else {
                                                    this.O3 = 0;
                                                }
                                                if (str27 != null) {
                                                    if (this.J0 != 0) {
                                                        this.h4 = Math.max(bm.M(f5), (int) Math.ceil(eyb.J0.measureText(str27)));
                                                        this.i4 = new StaticLayout(str27, eyb.J0, this.h4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    } else {
                                                        this.h4 = bm.M(f5);
                                                    }
                                                    int M25 = bm.M(f) + this.h4;
                                                    i12 -= M25;
                                                    if (ii6.a0) {
                                                        int M26 = bm.M(15.666f);
                                                        int i40 = this.O3;
                                                        this.e4 = M26 + (i40 != 0 ? i40 + bm.M(f) : 0);
                                                        this.b3 += M25;
                                                        this.d3 += M25;
                                                        this.c3 += M25;
                                                        this.r3 += M25;
                                                    } else {
                                                        int C = dt8.C(12.666f, this.h4, getMeasuredWidth()) - bm.M(15.666f);
                                                        int i41 = this.O3;
                                                        this.e4 = C - (i41 != 0 ? i41 + bm.M(f) : 0);
                                                    }
                                                    this.b4 = true;
                                                } else {
                                                    this.h4 = 0;
                                                }
                                                if (this.c4) {
                                                    int M27 = bm.M(25.0f);
                                                    i12 -= M27;
                                                    if (ii6.a0) {
                                                        int M28 = bm.M(15.666f);
                                                        this.f4 = M28;
                                                        if (this.b4) {
                                                            int i42 = this.h4;
                                                            M28 += i42 != 0 ? i42 + bm.M(f) : 0;
                                                            this.f4 = M28;
                                                        }
                                                        if (this.G3) {
                                                            int i43 = this.O3;
                                                            this.f4 = M28 + (i43 != 0 ? i43 + bm.M(f) : 0);
                                                        }
                                                        this.b3 += M27;
                                                        this.d3 += M27;
                                                        this.c3 += M27;
                                                        this.r3 += M27;
                                                    } else {
                                                        int measuredWidth5 = getMeasuredWidth() - bm.M(36.332f);
                                                        this.f4 = measuredWidth5;
                                                        if (this.b4) {
                                                            int i44 = this.h4;
                                                            measuredWidth5 -= i44 != 0 ? i44 + bm.M(f) : 0;
                                                            this.f4 = measuredWidth5;
                                                        }
                                                        if (this.G3) {
                                                            int i45 = this.O3;
                                                            this.f4 = measuredWidth5 - (i45 != 0 ? i45 + bm.M(f) : 0);
                                                        }
                                                    }
                                                }
                                                if (this.d4) {
                                                    int M29 = bm.M(25.0f);
                                                    i12 -= M29;
                                                    if (ii6.a0) {
                                                        int M30 = bm.M(15.666f);
                                                        this.g4 = M30;
                                                        if (this.c4) {
                                                            M30 += bm.M(25.0f);
                                                            this.g4 = M30;
                                                        }
                                                        if (this.b4) {
                                                            int i46 = this.h4;
                                                            M30 += i46 != 0 ? i46 + bm.M(f) : 0;
                                                            this.g4 = M30;
                                                        }
                                                        if (this.G3) {
                                                            int i47 = this.O3;
                                                            this.g4 = M30 + (i47 != 0 ? i47 + bm.M(f) : 0);
                                                        }
                                                        this.b3 += M29;
                                                        this.d3 += M29;
                                                        this.c3 += M29;
                                                        this.r3 += M29;
                                                    } else {
                                                        int measuredWidth6 = getMeasuredWidth() - bm.M(36.332f);
                                                        this.g4 = measuredWidth6;
                                                        if (this.c4) {
                                                            measuredWidth6 -= bm.M(25.0f);
                                                            this.g4 = measuredWidth6;
                                                        }
                                                        if (this.b4) {
                                                            int i48 = this.h4;
                                                            measuredWidth6 -= i48 != 0 ? i48 + bm.M(f) : 0;
                                                            this.g4 = measuredWidth6;
                                                        }
                                                        if (this.G3) {
                                                            int i49 = this.O3;
                                                            this.g4 = measuredWidth6 - (i49 != 0 ? i49 + bm.M(f) : 0);
                                                        }
                                                    }
                                                }
                                            } else if (!this.J1 || W() || X() || V() || !tlc.v(this.f2) || !this.f2.bot_has_main_app) {
                                                f7 = 25.0f;
                                                this.G3 = false;
                                                this.b4 = false;
                                            } else {
                                                setOpenBotButton(true);
                                                int M31 = (int) (bm.M(26.0f) + this.I1.c);
                                                int M32 = bm.M(f6);
                                                i12 -= M31;
                                                int M33 = (this.r2 || hoa.l1) ? bm.M(40.0f) : this.P ? bm.M(33.0f) : bm.M(f3);
                                                boolean z33 = ii6.a0;
                                                RectF rectF = this.H1;
                                                if (z33) {
                                                    int M34 = bm.M(f6);
                                                    f7 = 25.0f;
                                                    rectF.set(bm.M(f6), M33, M34 + M31, bm.M(28.0f) + M33);
                                                    int i50 = M31 + M32;
                                                    this.b3 += i50;
                                                    this.d3 += i50;
                                                    this.c3 += i50;
                                                    this.r3 += i50;
                                                } else {
                                                    rectF.set((getMeasuredWidth() - M31) - bm.M(f6), M33, getMeasuredWidth() - bm.M(f6), bm.M(28.0f) + M33);
                                                    f7 = 25.0f;
                                                }
                                                this.G3 = false;
                                                this.b4 = false;
                                            }
                                            z12 = this.t3 && this.G0 == null && !W() && !X() && !V() && (this.S0 > 0 || this.T0) && (bb7Var8 = this.f1) != null && !bb7Var8.Q3() && (this.f1.k.action instanceof TLRPC.TL_messageActionGramTransfer);
                                            this.H3 = z12;
                                            if (z12) {
                                                int M35 = (this.G3 && this.L3) ? this.O3 + bm.M(f) : 0;
                                                if (this.b4 && this.L3) {
                                                    M35 = qs9.v(f, this.h4, M35);
                                                }
                                                if (this.c4) {
                                                    M35 += bm.M(f7);
                                                }
                                                if (this.d4) {
                                                    M35 += bm.M(f7);
                                                }
                                                if (this.E1) {
                                                    M35 = qs9.v(4.0f, (int) this.H1.width(), M35);
                                                }
                                                this.I3 = ii6.a0 ? bm.M(15.666f) + M35 : e37.x(43.666f, getMeasuredWidth(), M35);
                                                i12 -= bm.M(32.0f);
                                                if (ii6.a0) {
                                                    this.b3 = bm.M(32.0f) + this.b3;
                                                    this.d3 = bm.M(32.0f) + this.d3;
                                                    this.c3 = bm.M(32.0f) + this.c3;
                                                    this.r3 = bm.M(32.0f) + this.r3;
                                                }
                                            }
                                            if (z16) {
                                                if (charSequence17 == null) {
                                                    charSequence17 = "";
                                                }
                                                int length5 = charSequence17.length();
                                                CharSequence charSequence40 = charSequence17;
                                                if (length5 > 150) {
                                                    charSequence40 = charSequence17.subSequence(0, sv7.f2);
                                                }
                                                charSequence17 = ry3.l(((this.r2 || hoa.l1) && !T() && charSequence18 == null) ? bm.W2(charSequence40) : bm.M2(charSequence40), eyb.C0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                bb7 bb7Var25 = this.f1;
                                                if (bb7Var25 != null && (y12 = bm.y1(charSequence17, bb7Var25.a2, this.J4)) != null) {
                                                    charSequence17 = y12;
                                                }
                                            }
                                            max = Math.max(bm.M(12.0f), i12);
                                            this.g3 = bm.M((!this.r2 || hoa.l1) ? 58.0f : 62.0f);
                                            if (((!this.r2 && !hoa.l1) || X()) && T()) {
                                                this.g3 -= bm.M(!X() ? 10.0f : 12.0f);
                                            }
                                            X = X();
                                            boolean z2522 = this.r2;
                                            if (!X) {
                                                this.a3 = bm.M((z2522 || hoa.l1) ? 34.0f : f4);
                                                int i51 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr4 = this.V1;
                                                    if (i51 >= imageReceiverArr4.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr4[i51].M0 = this.g3;
                                                    i51++;
                                                }
                                            } else if ((z2522 || hoa.l1) && !T() && charSequence18 != null && (this.J0 == 0 || this.M0 == 1)) {
                                                try {
                                                    bb7Var7 = this.f1;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                }
                                                if (bb7Var7 != null && bb7Var7.s2()) {
                                                    CharSequence y15 = bm.y1(charSequence18, this.f1.a2, this.J4);
                                                    if (y15 != null) {
                                                        charSequence20 = y15;
                                                        TextPaint textPaint8 = eyb.D0;
                                                        Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                                                        TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                                                        this.s3 = lab.b(charSequence20, textPaint8, max, 0.0f, max, 1);
                                                        charSequence18 = charSequence20;
                                                        this.a3 = bm.M(51.0f);
                                                        M6 = (this.R || !this.P) ? 0 : bm.M(20.0f);
                                                        i14 = 0;
                                                        while (true) {
                                                            imageReceiverArr2 = this.V1;
                                                            if (i14 >= imageReceiverArr2.length) {
                                                                break;
                                                            }
                                                            imageReceiverArr2[i14].M0 = bm.M(40.0f) + i13 + M6;
                                                            i14++;
                                                        }
                                                    }
                                                }
                                                charSequence20 = charSequence18;
                                                TextPaint textPaint82 = eyb.D0;
                                                Layout.Alignment alignment42 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt42 = TextUtils.TruncateAt.END;
                                                this.s3 = lab.b(charSequence20, textPaint82, max, 0.0f, max, 1);
                                                charSequence18 = charSequence20;
                                                this.a3 = bm.M(51.0f);
                                                if (this.R) {
                                                }
                                                i14 = 0;
                                                while (true) {
                                                    imageReceiverArr2 = this.V1;
                                                    if (i14 >= imageReceiverArr2.length) {
                                                    }
                                                    imageReceiverArr2[i14].M0 = bm.M(40.0f) + i13 + M6;
                                                    i14++;
                                                }
                                            } else {
                                                this.s3 = null;
                                                if (this.r2 || hoa.l1) {
                                                    this.a3 = bm.M(32.0f);
                                                    int M36 = (this.R && this.P) ? bm.M(20.0f) : 0;
                                                    int i52 = 0;
                                                    while (true) {
                                                        ImageReceiver[] imageReceiverArr5 = this.V1;
                                                        if (i52 >= imageReceiverArr5.length) {
                                                            break;
                                                        }
                                                        imageReceiverArr5[i52].M0 = bm.M(21.0f) + i13 + M36;
                                                        i52++;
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
                                                this.h3 = new StaticLayout(TextUtils.ellipsize(ry3.l(str19, this.a0.getFontMetricsInt(), false), this.a0, max - bm.M(26.0f), TextUtils.TruncateAt.END), this.a0, max - bm.M(20.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.k3.addAll(this.l3);
                                                this.l3.clear();
                                                dza.c(this, this.h3, this.k3, this.l3);
                                            }
                                            this.o3 = bn.update(0, (View) this, this.o3, this.h3);
                                            if (!TextUtils.isEmpty(charSequence15)) {
                                                if ((this.r2 || hoa.l1) && !T()) {
                                                    TextPaint textPaint9 = eyb.E0[this.E0 ? 1 : 0];
                                                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                                                    float M37 = bm.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                                                    this.f3 = lab.b(charSequence15, textPaint9, max, M37, max, 1);
                                                } else {
                                                    int i53 = max;
                                                    try {
                                                        this.f3 = new StaticLayout(TextUtils.ellipsize(charSequence15, this.a0, max - bm.M(12.0f), TextUtils.TruncateAt.END), eyb.E0[this.E0 ? 1 : 0], i53, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        max = i53;
                                                        cg4.f(e);
                                                        if (charSequence17 instanceof Spannable) {
                                                        }
                                                        if (this.r2) {
                                                        }
                                                        this.a0 = eyb.C0[this.E0 ? 1 : 0];
                                                        charSequence21 = charSequence18;
                                                        charSequence22 = null;
                                                        Layout.Alignment alignment22 = Layout.Alignment.ALIGN_NORMAL;
                                                        if (this.r2) {
                                                        }
                                                        if (this.R1 > 0) {
                                                        }
                                                        int i2522 = max;
                                                        TextPaint textPaint622 = this.a0;
                                                        float M1122 = bm.M(1.0f);
                                                        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                                                        this.e3 = lab.b(charSequence21, textPaint622, i2522, M1122, i2522, charSequence22 == null ? 1 : 2);
                                                        max = i2522;
                                                        this.i3.addAll(this.j3);
                                                        this.j3.clear();
                                                        b2 = 3;
                                                        dza.b(this, this.e3, -2, -2, this.i3, this.j3);
                                                        this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                                                        z13 = ii6.a0;
                                                        StaticLayout staticLayout422 = this.z2;
                                                        if (z13) {
                                                        }
                                                        staticLayout2 = this.f3;
                                                        if (staticLayout2 != null) {
                                                        }
                                                        l0();
                                                    }
                                                }
                                            }
                                            if (charSequence17 instanceof Spannable) {
                                                try {
                                                    Spannable spannable = (Spannable) charSequence17;
                                                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                                                        if ((obj instanceof ClickableSpan) || (obj instanceof um2) || ((this.K0 == 0 && !W() && (obj instanceof fic)) || (obj instanceof qm2) || (obj instanceof ua9) || (obj instanceof ta9) || ((obj instanceof StyleSpan) && ((StyleSpan) obj).getStyle() == 1))) {
                                                            spannable.removeSpan(obj);
                                                        }
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    staticLayout = null;
                                                    b2 = 3;
                                                    this.e3 = staticLayout;
                                                    cg4.f(e);
                                                    this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                                                    z13 = ii6.a0;
                                                    StaticLayout staticLayout4222 = this.z2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.f3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    l0();
                                                }
                                            }
                                            if ((!this.r2 || hoa.l1) && !T() && this.J0 != 0 && this.M0 > 1) {
                                                this.a0 = eyb.C0[this.E0 ? 1 : 0];
                                                charSequence21 = charSequence18;
                                                charSequence22 = null;
                                            } else {
                                                if ((this.r2 || hoa.l1) && !T() && charSequence18 == null) {
                                                    charSequence23 = charSequence17;
                                                    if (bf2.p0(this.g2)) {
                                                        charSequence23 = charSequence17;
                                                    }
                                                    charSequence22 = charSequence18;
                                                    charSequence21 = charSequence23;
                                                }
                                                charSequence23 = (X() || !(charSequence17 instanceof Spanned) || ((ii3[]) ((Spanned) charSequence17).getSpans(0, charSequence17.length(), ii3.class)).length > 0) ? TextUtils.ellipsize(charSequence17, this.a0, max - bm.M(12.0f), TextUtils.TruncateAt.END) : TextUtils.ellipsize(charSequence17, this.a0, max - bm.M(((this.L4 + 2) * this.R1) + 15), TextUtils.TruncateAt.END);
                                                charSequence22 = charSequence18;
                                                charSequence21 = charSequence23;
                                            }
                                            Layout.Alignment alignment222 = Layout.Alignment.ALIGN_NORMAL;
                                            if ((!this.r2 || hoa.l1) && !T()) {
                                                if (this.R1 > 0 && charSequence22 != null) {
                                                    max += bm.M(5.0f);
                                                }
                                                int i25222 = max;
                                                TextPaint textPaint6222 = this.a0;
                                                float M11222 = bm.M(1.0f);
                                                TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
                                                this.e3 = lab.b(charSequence21, textPaint6222, i25222, M11222, i25222, charSequence22 == null ? 1 : 2);
                                                max = i25222;
                                            } else {
                                                if (this.R1 > 0) {
                                                    max += bm.M(((this.L4 + 2) * r0) + 3);
                                                    if (ii6.a0 && !X()) {
                                                        this.b3 -= bm.M(((this.L4 + 2) * this.R1) + 3);
                                                    }
                                                }
                                                int i54 = max;
                                                try {
                                                    this.e3 = new StaticLayout(charSequence21, this.a0, i54, alignment222, 1.0f, 0.0f, false);
                                                    max = i54;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    b2 = 3;
                                                    max = i54;
                                                    staticLayout = null;
                                                    this.e3 = staticLayout;
                                                    cg4.f(e);
                                                    this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                                                    z13 = ii6.a0;
                                                    StaticLayout staticLayout42222 = this.z2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.f3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    l0();
                                                }
                                            }
                                            this.i3.addAll(this.j3);
                                            this.j3.clear();
                                            b2 = 3;
                                            dza.b(this, this.e3, -2, -2, this.i3, this.j3);
                                            this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                                            z13 = ii6.a0;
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
                                                    int M38 = (int) (this.x2 + lineRight + bm.M(6.0f));
                                                    this.H2 = M38;
                                                    if (this.l4) {
                                                        this.I2 = bm.M(30.0f) + M38;
                                                    } else if (this.p4 == b2) {
                                                        this.I2 = bm.M(6.0f) + eyb.f1.getIntrinsicWidth() + M38;
                                                    }
                                                }
                                                StaticLayout staticLayout5 = this.e3;
                                                float f11 = 2.1474836E9f;
                                                if (staticLayout5 != null && (lineCount3 = staticLayout5.getLineCount()) > 0) {
                                                    float f12 = 2.1474836E9f;
                                                    for (int i55 = 0; i55 < lineCount3; i55++) {
                                                        f12 = Math.min(f12, this.e3.getLineLeft(i55));
                                                    }
                                                    this.b3 = (int) (this.b3 - f12);
                                                }
                                                StaticLayout staticLayout6 = this.h3;
                                                if (staticLayout6 != null && (lineCount2 = staticLayout6.getLineCount()) > 0) {
                                                    float f13 = 2.1474836E9f;
                                                    for (int i56 = 0; i56 < lineCount2; i56++) {
                                                        f13 = Math.min(f13, this.h3.getLineLeft(i56));
                                                    }
                                                    this.c3 = (int) (this.c3 - f13);
                                                }
                                                StaticLayout staticLayout7 = this.f3;
                                                if (staticLayout7 != null && (lineCount = staticLayout7.getLineCount()) > 0) {
                                                    for (int i57 = 0; i57 < lineCount; i57++) {
                                                        f11 = Math.min(f11, this.f3.getLineLeft(i57));
                                                    }
                                                    this.d3 = (int) (this.d3 - f11);
                                                }
                                                StaticLayout staticLayout8 = this.s3;
                                                if (staticLayout8 != null && staticLayout8.getLineCount() > 0) {
                                                    this.r3 = (int) (this.r3 - this.s3.getLineLeft(0));
                                                }
                                            } else {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineLeft = this.z2.getLineLeft(0);
                                                    double ceil3 = Math.ceil(this.z2.getLineWidth(0));
                                                    int M39 = bm.M(12.0f) + this.x2;
                                                    this.x2 = M39;
                                                    if (this.k4) {
                                                        this.x2 = bm.M(21.0f) + M39;
                                                    }
                                                    if (this.D2) {
                                                        ceil3 = Math.min(this.y2, ceil3);
                                                    }
                                                    boolean z34 = this.Z0;
                                                    if ((z34 || this.b1 || this.c1 > 0.0f) && this.p4 == b2) {
                                                        int M40 = (int) ((((this.y2 - ceil3) + this.x2) - bm.M(6.0f)) - eyb.f1.getIntrinsicWidth());
                                                        this.H2 = M40;
                                                        this.I2 = (M40 - bm.M(6.0f)) - eyb.Z0.getIntrinsicWidth();
                                                    } else if ((z34 || this.b1 || this.c1 > 0.0f) && !this.j4 && this.p4 == 0) {
                                                        boolean z35 = this.l4;
                                                        int i58 = this.x2;
                                                        int i59 = this.y2;
                                                        if (z35) {
                                                            int M41 = (int) ((((i59 - ceil3) - lineLeft) + i58) - bm.M(24.0f));
                                                            this.H2 = M41;
                                                            this.I2 = (M41 - bm.M(6.0f)) - eyb.Z0.getIntrinsicWidth();
                                                        } else {
                                                            this.H2 = (int) ((((i59 - ceil3) + i58) - bm.M(6.0f)) - eyb.Z0.getIntrinsicWidth());
                                                        }
                                                    } else if (this.j4) {
                                                        this.H2 = (int) ((((this.y2 - ceil3) + this.x2) - bm.M(6.0f)) - eyb.c1.getIntrinsicWidth());
                                                    } else if (this.l4) {
                                                        int M42 = (int) ((((this.y2 - ceil3) - lineLeft) + this.x2) - bm.M(24.0f));
                                                        this.H2 = M42;
                                                        this.I2 = (M42 - bm.M(6.0f)) - eyb.Z0.getIntrinsicWidth();
                                                    } else {
                                                        byte b5 = this.p4;
                                                        int i60 = this.x2;
                                                        int i61 = this.y2;
                                                        if (b5 != 0) {
                                                            double M43 = ((i61 - ceil3) + i60) - bm.M(6.0f);
                                                            byte b6 = this.p4;
                                                            this.H2 = (int) (M43 - (b6 != 1 ? b6 != b2 ? eyb.e1 : eyb.f1 : eyb.d1).getIntrinsicWidth());
                                                        } else {
                                                            this.H2 = (int) ((((i61 - ceil3) + i60) - bm.M(6.0f)) - eyb.Z0.getIntrinsicWidth());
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
                                                int i62 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                if (staticLayout9 != null && (lineCount6 = staticLayout9.getLineCount()) > 0) {
                                                    int i63 = Integer.MAX_VALUE;
                                                    int i64 = 0;
                                                    while (true) {
                                                        if (i64 >= lineCount6) {
                                                            break;
                                                        }
                                                        if (this.e3.getLineLeft(i64) != 0.0f) {
                                                            i63 = 0;
                                                            break;
                                                        } else {
                                                            i63 = Math.min(i63, (int) (max - Math.ceil(this.e3.getLineWidth(i64))));
                                                            i64++;
                                                        }
                                                    }
                                                    if (i63 != Integer.MAX_VALUE) {
                                                        this.b3 += i63;
                                                    }
                                                }
                                                StaticLayout staticLayout10 = this.f3;
                                                if (staticLayout10 != null && (lineCount5 = staticLayout10.getLineCount()) > 0) {
                                                    int i65 = Integer.MAX_VALUE;
                                                    int i66 = 0;
                                                    while (true) {
                                                        if (i66 >= lineCount5) {
                                                            break;
                                                        }
                                                        if (this.f3.getLineLeft(i66) != 0.0f) {
                                                            i65 = 0;
                                                            break;
                                                        } else {
                                                            i65 = Math.min(i65, (int) (max - Math.ceil(this.f3.getLineWidth(i66))));
                                                            i66++;
                                                        }
                                                    }
                                                    if (i65 != Integer.MAX_VALUE) {
                                                        this.d3 += i65;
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
                                                    for (int i67 = 0; i67 < lineCount4; i67++) {
                                                        i62 = (int) Math.min(i62, this.h3.getWidth() - this.h3.getLineRight(i67));
                                                    }
                                                    this.c3 += i62;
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
                                                int i68 = this.d3;
                                                if (primaryHorizontal >= primaryHorizontal2) {
                                                    this.C4 = (int) (i68 + primaryHorizontal);
                                                } else {
                                                    this.C4 = (int) (i68 + primaryHorizontal2 + bm.M(3.0f));
                                                }
                                            }
                                            l0();
                                        }
                                        str17 = ii6.L0(2131754121);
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
                                bb7Var4 = this.f1;
                                if (bb7Var4 != null) {
                                }
                                this.Q2 = false;
                                this.R2 = false;
                                this.S2 = bb7Var4 == null && bb7Var4.p4() && this.H0 == glc.h(this.F0).e();
                                z7 = false;
                                this.G3 = false;
                                this.b4 = false;
                                this.c4 = false;
                                this.d4 = false;
                                this.t3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.P2 = z7;
                                s1 = mj7.s1(this.F0);
                                if (this.j1 == 0) {
                                    this.z3 = true;
                                    this.P2 = true;
                                    i8 = s1.v2;
                                    if (i8 != 0) {
                                    }
                                }
                                str16 = str13;
                                str17 = this.L0;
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
                                if (!X()) {
                                }
                                if (!this.x0) {
                                    this.y0 = true;
                                    SpannableStringBuilder spannableStringBuilder112 = new SpannableStringBuilder(charSequence5);
                                    spannableStringBuilder112.insert(0, (CharSequence) str2);
                                    ip2 ip2Var32 = new ip2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    ip2Var32.I = 1.25f;
                                    ip2Var32.J = 1.25f;
                                    ip2Var32.H = 0.9f;
                                    ip2Var32.x = 0.9f;
                                    spannableStringBuilder112.setSpan(ip2Var32, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.f1.k.action).message;
                                    if (tL_textWithEntities != null) {
                                        this.a0 = eyb.C0[this.E0 ? 1 : 0];
                                    }
                                    charSequence5 = spannableStringBuilder112;
                                }
                                if (TextUtils.isEmpty(this.I0)) {
                                }
                                str13 = "";
                                bb7Var4 = this.f1;
                                if (bb7Var4 != null) {
                                }
                                this.Q2 = false;
                                this.R2 = false;
                                this.S2 = bb7Var4 == null && bb7Var4.p4() && this.H0 == glc.h(this.F0).e();
                                z7 = false;
                                this.G3 = false;
                                this.b4 = false;
                                this.c4 = false;
                                this.d4 = false;
                                this.t3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.P2 = z7;
                                s1 = mj7.s1(this.F0);
                                if (this.j1 == 0) {
                                }
                                str16 = str13;
                                str17 = this.L0;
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
                    chat = this.g2;
                    if (chat != null) {
                        if (chat.left) {
                        }
                        this.l2 = null;
                        this.k2 = false;
                        str2 = "d ";
                        if (!X()) {
                        }
                        if (!this.x0) {
                        }
                        if (TextUtils.isEmpty(this.I0)) {
                        }
                        str13 = "";
                        bb7Var4 = this.f1;
                        if (bb7Var4 != null) {
                        }
                        this.Q2 = false;
                        this.R2 = false;
                        this.S2 = bb7Var4 == null && bb7Var4.p4() && this.H0 == glc.h(this.F0).e();
                        z7 = false;
                        this.G3 = false;
                        this.b4 = false;
                        this.c4 = false;
                        this.d4 = false;
                        this.t3 = false;
                        str14 = str3;
                        str15 = str14;
                        this.P2 = z7;
                        s1 = mj7.s1(this.F0);
                        if (this.j1 == 0) {
                        }
                        str16 = str13;
                        str17 = this.L0;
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
                    if (bf2.c0(chat)) {
                    }
                    str2 = "d ";
                    if (!X()) {
                    }
                    if (!this.x0) {
                    }
                    if (TextUtils.isEmpty(this.I0)) {
                    }
                    str13 = "";
                    bb7Var4 = this.f1;
                    if (bb7Var4 != null) {
                    }
                    this.Q2 = false;
                    this.R2 = false;
                    this.S2 = bb7Var4 == null && bb7Var4.p4() && this.H0 == glc.h(this.F0).e();
                    z7 = false;
                    this.G3 = false;
                    this.b4 = false;
                    this.c4 = false;
                    this.d4 = false;
                    this.t3 = false;
                    str14 = str3;
                    str15 = str14;
                    this.P2 = z7;
                    s1 = mj7.s1(this.F0);
                    if (this.j1 == 0) {
                    }
                    str16 = str13;
                    str17 = this.L0;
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
                if (!X()) {
                }
                if (!this.x0) {
                }
                if (TextUtils.isEmpty(this.I0)) {
                }
                str13 = "";
                bb7Var4 = this.f1;
                if (bb7Var4 != null) {
                }
                this.Q2 = false;
                this.R2 = false;
                this.S2 = bb7Var4 == null && bb7Var4.p4() && this.H0 == glc.h(this.F0).e();
                z7 = false;
                this.G3 = false;
                this.b4 = false;
                this.c4 = false;
                this.d4 = false;
                this.t3 = false;
                str14 = str3;
                str15 = str14;
                this.P2 = z7;
                s1 = mj7.s1(this.F0);
                if (this.j1 == 0) {
                }
                str16 = str13;
                str17 = this.L0;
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
            i2 = this.R0;
            if (i2 == 0) {
                i2 = bb7Var6.k.date;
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
            if (!X()) {
            }
            if (!this.x0) {
            }
            if (TextUtils.isEmpty(this.I0)) {
            }
            str13 = "";
            bb7Var4 = this.f1;
            if (bb7Var4 != null) {
            }
            this.Q2 = false;
            this.R2 = false;
            this.S2 = bb7Var4 == null && bb7Var4.p4() && this.H0 == glc.h(this.F0).e();
            z7 = false;
            this.G3 = false;
            this.b4 = false;
            this.c4 = false;
            this.d4 = false;
            this.t3 = false;
            str14 = str3;
            str15 = str14;
            this.P2 = z7;
            s1 = mj7.s1(this.F0);
            if (this.j1 == 0) {
            }
            str16 = str13;
            str17 = this.L0;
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
        if (L()) {
        }
        if (ii6.a0) {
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
        M9 = this.y2 - bm.M(12.0f);
        if (M9 < 0) {
        }
        if (charSequence16 instanceof String) {
        }
        if (this.D2) {
        }
        float f1022 = M9;
        this.R = eyb.y0[this.E0 ? 1 : 0].measureText(charSequence16.toString()) > f1022;
        if (!this.Q) {
        }
        CharSequence l322 = ry3.l(charSequence16, eyb.y0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
        bb7 bb7Var2222 = this.f1;
        if (bb7Var2222 == null) {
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
        M3 = bm.M(11.0f);
        this.q3 = bm.M(32.0f);
        this.M2 = bm.M(13.0f);
        this.u3 = bm.M(42.33f);
        this.C3 = bm.M(43.0f);
        this.M3 = bm.M(42.33f);
        this.W2 = bm.M(13.0f);
        int measuredWidth4222 = getMeasuredWidth() - bm.M(this.I + 21);
        if (ii6.a0) {
        }
        this.u0.F.set(M4, M3, bm.M(56.0f) + M4, bm.M(56.0f) + M3);
        i11 = 0;
        while (true) {
            imageReceiverArr = this.V1;
            if (i11 < imageReceiverArr.length) {
            }
            imageReceiverArr[i11].i0(((this.L4 + 2) * i11) + M5, ((bm.M(31.0f) + M3) + (this.Q ? bm.M(20.0f) : 0)) - ((this.r2 || hoa.l1 || (q9dVar = this.t0) == null || q9dVar.i()) ? 0 : bm.M(9.0f)), bm.M(18.0f), bm.M(18.0f));
            i11++;
        }
        i12 = measuredWidth4222;
        i13 = M3;
        if (ii6.a0) {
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
            if (z16) {
            }
            max = Math.max(bm.M(12.0f), i12);
            this.g3 = bm.M((!this.r2 || hoa.l1) ? 58.0f : 62.0f);
            if (!this.r2) {
                this.g3 -= bm.M(!X() ? 10.0f : 12.0f);
                X = X();
                boolean z25222 = this.r2;
                if (!X) {
                }
                if (this.Q) {
                }
                this.n3 = bn.update(0, (View) this, this.n3, this.s3);
                if (TextUtils.isEmpty(str19)) {
                }
                this.o3 = bn.update(0, (View) this, this.o3, this.h3);
                if (!TextUtils.isEmpty(charSequence15)) {
                }
                if (charSequence17 instanceof Spannable) {
                }
                if (this.r2) {
                }
                this.a0 = eyb.C0[this.E0 ? 1 : 0];
                charSequence21 = charSequence18;
                charSequence22 = null;
                Layout.Alignment alignment2222 = Layout.Alignment.ALIGN_NORMAL;
                if (this.r2) {
                }
                if (this.R1 > 0) {
                    max += bm.M(5.0f);
                }
                int i252222 = max;
                TextPaint textPaint62222 = this.a0;
                float M112222 = bm.M(1.0f);
                TextUtils.TruncateAt truncateAt2222 = TextUtils.TruncateAt.END;
                this.e3 = lab.b(charSequence21, textPaint62222, i252222, M112222, i252222, charSequence22 == null ? 1 : 2);
                max = i252222;
                this.i3.addAll(this.j3);
                this.j3.clear();
                b2 = 3;
                dza.b(this, this.e3, -2, -2, this.i3, this.j3);
                this.m3 = bn.update(0, (View) this, this.m3, this.e3);
                z13 = ii6.a0;
                StaticLayout staticLayout4222222 = this.z2;
                if (z13) {
                }
                staticLayout2 = this.f3;
                if (staticLayout2 != null) {
                    if (i7 >= 0) {
                    }
                    primaryHorizontal = this.f3.getPrimaryHorizontal(0);
                    primaryHorizontal2 = this.f3.getPrimaryHorizontal(1);
                    int i682 = this.d3;
                    if (primaryHorizontal >= primaryHorizontal2) {
                    }
                }
                l0();
            }
            this.g3 -= bm.M(!X() ? 10.0f : 12.0f);
            X = X();
            boolean z252222 = this.r2;
            if (!X) {
            }
            if (this.Q) {
            }
            this.n3 = bn.update(0, (View) this, this.n3, this.s3);
            if (TextUtils.isEmpty(str19)) {
            }
            this.o3 = bn.update(0, (View) this, this.o3, this.h3);
            if (!TextUtils.isEmpty(charSequence15)) {
            }
            if (charSequence17 instanceof Spannable) {
            }
            if (this.r2) {
            }
            this.a0 = eyb.C0[this.E0 ? 1 : 0];
            charSequence21 = charSequence18;
            charSequence22 = null;
            Layout.Alignment alignment22222 = Layout.Alignment.ALIGN_NORMAL;
            if (this.r2) {
            }
            if (this.R1 > 0) {
            }
            int i2522222 = max;
            TextPaint textPaint622222 = this.a0;
            float M1122222 = bm.M(1.0f);
            TextUtils.TruncateAt truncateAt22222 = TextUtils.TruncateAt.END;
            this.e3 = lab.b(charSequence21, textPaint622222, i2522222, M1122222, i2522222, charSequence22 == null ? 1 : 2);
            max = i2522222;
            this.i3.addAll(this.j3);
            this.j3.clear();
            b2 = 3;
            dza.b(this, this.e3, -2, -2, this.i3, this.j3);
            this.m3 = bn.update(0, (View) this, this.m3, this.e3);
            z13 = ii6.a0;
            StaticLayout staticLayout42222222 = this.z2;
            if (z13) {
            }
            staticLayout2 = this.f3;
            if (staticLayout2 != null) {
            }
            l0();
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
        if (z16) {
        }
        max = Math.max(bm.M(12.0f), i12);
        this.g3 = bm.M((!this.r2 || hoa.l1) ? 58.0f : 62.0f);
        if (!this.r2) {
        }
        this.g3 -= bm.M(!X() ? 10.0f : 12.0f);
        X = X();
        boolean z2522222 = this.r2;
        if (!X) {
        }
        if (this.Q) {
        }
        this.n3 = bn.update(0, (View) this, this.n3, this.s3);
        if (TextUtils.isEmpty(str19)) {
        }
        this.o3 = bn.update(0, (View) this, this.o3, this.h3);
        if (!TextUtils.isEmpty(charSequence15)) {
        }
        if (charSequence17 instanceof Spannable) {
        }
        if (this.r2) {
        }
        this.a0 = eyb.C0[this.E0 ? 1 : 0];
        charSequence21 = charSequence18;
        charSequence22 = null;
        Layout.Alignment alignment222222 = Layout.Alignment.ALIGN_NORMAL;
        if (this.r2) {
        }
        if (this.R1 > 0) {
        }
        int i25222222 = max;
        TextPaint textPaint6222222 = this.a0;
        float M11222222 = bm.M(1.0f);
        TextUtils.TruncateAt truncateAt222222 = TextUtils.TruncateAt.END;
        this.e3 = lab.b(charSequence21, textPaint6222222, i25222222, M11222222, i25222222, charSequence22 == null ? 1 : 2);
        max = i25222222;
        this.i3.addAll(this.j3);
        this.j3.clear();
        b2 = 3;
        dza.b(this, this.e3, -2, -2, this.i3, this.j3);
        this.m3 = bn.update(0, (View) this, this.m3, this.e3);
        z13 = ii6.a0;
        StaticLayout staticLayout422222222 = this.z2;
        if (z13) {
        }
        staticLayout2 = this.f3;
        if (staticLayout2 != null) {
        }
        l0();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (qmb.x1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public ki3(Context context, boolean z) {
        this(null, context, z, glc.t0, null);
    }
}
