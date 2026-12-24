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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class cm3 extends di0 implements zpb, e8c {
    public boolean A0;
    public boolean A1;
    public int A2;
    public float A3;
    public int A4;
    public boolean B0;
    public vj9 B1;
    public int B2;
    public boolean B3;
    public float B4;
    public boolean C0;
    public boolean C1;
    public StaticLayout C2;
    public boolean C3;
    public boolean C4;
    public boolean D0;
    public boolean D1;
    public boolean D2;
    public boolean D3;
    public ValueAnimator D4;
    public boolean E0;
    public float E1;
    public float E2;
    public boolean E3;
    public long E4;
    public float F0;
    public float F1;
    public boolean F2;
    public int F3;
    public int F4;
    public un0 G0;
    public float G1;
    public boolean G2;
    public int G3;
    public final gq3 G4;
    public boolean H;
    public boolean H0;
    public boolean H1;
    public Paint H2;
    public int H3;
    public StaticLayout H4;
    public boolean I;
    public final int I0;
    public final v71 I1;
    public Paint I2;
    public float I3;
    public int I4;
    public lxa J;
    public xl3 J0;
    public final Paint J1;
    public boolean J2;
    public boolean J3;
    public int J4;
    public byte K;
    public long K0;
    public final RectF K1;
    public int K2;
    public boolean K3;
    public int K4;
    public byte L;
    public String L0;
    public z4c L1;
    public int L2;
    public int L3;
    public final zl3 L4;
    public byte M;
    public int M0;
    public boolean M1;
    public int M2;
    public LayerDrawable M3;
    public final h8c M4;
    public byte N;
    public long N0;
    public lq3 N1;
    public int N2;
    public int N3;
    public int N4;
    public final byte O;
    public String O0;
    public boolean O1;
    public int O2;
    public boolean O3;
    public byte O4;
    public final byte P;
    public int P0;
    public int P1;
    public int P2;
    public int P3;
    public int P4;
    public TLRPC.TL_forumTopic Q;
    public boolean Q0;
    public int Q1;
    public StaticLayout Q2;
    public int Q3;
    public bm3 Q4;
    public boolean R;
    public boolean R0;
    public String R1;
    public int R2;
    public int R3;
    public GradientDrawable R4;
    public boolean S;
    public boolean S0;
    public int S1;
    public boolean S2;
    public int S3;
    public int S4;
    public boolean T;
    public boolean T0;
    public vj9 T1;
    public boolean T2;
    public int T3;
    public int T4;
    public boolean U;
    public int U0;
    public int U1;
    public boolean U2;
    public boolean U3;
    public Paint U4;
    public Paint V;
    public int V0;
    public boolean V1;
    public boolean V2;
    public final fp0 V3;
    public c29 V4;
    public Paint W;
    public boolean W0;
    public Paint W1;
    public int W2;
    public ValueAnimator W3;
    public Drawable W4;
    public int X0;
    public final boolean[] X1;
    public int X2;
    public ValueAnimator X3;
    public int X4;
    public int Y0;
    public final ImageReceiver[] Y1;
    public int Y2;
    public float Y3;
    public Drawable Y4;
    public int Z0;
    public final boolean[] Z1;
    public int Z2;
    public float Z3;
    public Drawable Z4;
    public float a0;
    public boolean a1;
    public final boolean[] a2;
    public int a3;
    public StaticLayout a4;
    public ColorFilter[] a5;
    public boolean b0;
    public int b1;
    public final ImageReceiver b2;
    public int b3;
    public StaticLayout b4;
    public int[] b5;
    public boolean c0;
    public boolean c1;
    public zo8 c2;
    public int c3;
    public StaticLayout c4;
    public Runnable c5;
    public TextPaint d0;
    public boolean d1;
    public final le0 d2;
    public int d3;
    public StaticLayout d4;
    public boolean e;
    public Paint e0;
    public boolean e1;
    public boolean e2;
    public int e3;
    public boolean e4;
    public final boolean f;
    public de1 f0;
    public float f1;
    public float f2;
    public int f3;
    public boolean f4;
    public yl3 g0;
    public boolean g1;
    public final wl3 g2;
    public int g3;
    public boolean g4;
    public float h;
    public boolean h0;
    public boolean h1;
    public xf9 h2;
    public StaticLayout h3;
    public int h4;
    public boolean i0;
    public fi7 i1;
    public TLRPC.User i2;
    public StaticLayout i3;
    public int i4;
    public boolean j0;
    public ArrayList j1;
    public TLRPC.Chat j2;
    public int j3;
    public int j4;
    public Drawable[] k0;
    public boolean k1;
    public TLRPC.EncryptedChat k2;
    public StaticLayout k3;
    public int k4;
    public float l0;
    public CharSequence l1;
    public CharSequence l2;
    public final Stack l3;
    public StaticLayout l4;
    public boolean m0;
    public int m1;
    public int m2;
    public final ArrayList m3;
    public boolean m4;
    public boolean n;
    public boolean n0;
    public int n1;
    public boolean n2;
    public final Stack n3;
    public boolean n4;
    public int o0;
    public int o1;
    public TLRPC.DraftMessage o2;
    public final ArrayList o3;
    public boolean o4;
    public float p0;
    public boolean p1;
    public final io p2;
    public yn p3;
    public final wb p4;
    public rdc q0;
    public boolean q1;
    public boolean q2;
    public yn q3;
    public final pn q4;
    public vj9 r;
    public Paint r0;
    public float r1;
    public final io r2;
    public yn r3;
    public final pn r4;
    public int s;
    public Paint s0;
    public float s1;
    public long s2;
    public yn s3;
    public byte s4;
    public boolean t0;
    public float t1;
    public cb t2;
    public int t3;
    public boolean t4;
    public boolean u0;
    public float u1;
    public final boolean u2;
    public int u3;
    public final RectF u4;
    public boolean v0;
    public int v1;
    public boolean v2;
    public StaticLayout v3;
    public oq3 v4;
    public boolean w;
    public omd w0;
    public float w1;
    public boolean w2;
    public boolean w3;
    private Path w4;
    public boolean x;
    public final ul3 x0;
    public int x1;
    public boolean x2;
    public int x3;
    public RectF x4;
    public boolean y;
    private Path y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public y8b z0;
    public float z1;
    public boolean z2;
    public boolean z3;
    public int z4;

    /* JADX WARN: Multi-variable type inference failed */
    public cm3(gq3 gq3Var, Context context, boolean z, int i, h8c h8cVar) {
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
        ul3 ul3Var = new ul3(this);
        this.x0 = ul3Var;
        this.C0 = true;
        this.F0 = 0.0f;
        this.g1 = false;
        this.h1 = false;
        this.I1 = new v71(this);
        this.J1 = new Paint(1);
        this.K1 = new RectF();
        this.O1 = false;
        this.X1 = new boolean[3];
        this.Y1 = new ImageReceiver[3];
        this.Z1 = new boolean[3];
        this.a2 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b2 = imageReceiver;
        this.d2 = new le0((h8c) null);
        this.g2 = new wl3(0 == true ? 1 : 0);
        m93 m93Var = m93.h;
        this.p2 = new io(this, 0L, 350L, m93Var);
        this.r2 = new io(this, 0L, 350L, m93Var);
        this.l3 = new Stack();
        this.m3 = new ArrayList();
        this.n3 = new Stack();
        this.o3 = new ArrayList();
        this.O3 = true;
        this.V3 = new fp0(320L, this, m93Var);
        this.Y3 = 1.0f;
        this.Z3 = 1.0f;
        this.u4 = new RectF();
        this.A4 = -1;
        this.K4 = -1;
        this.L4 = new zl3(this);
        ul3Var.I = true;
        this.M4 = h8cVar;
        this.G4 = gq3Var;
        l8c.Q(context);
        this.y = false;
        this.H = false;
        imageReceiver.p0(cn.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i2 >= imageReceiverArr.length) {
                this.u2 = z;
                this.I0 = i;
                wb wbVar = new wb(b, context, this);
                this.p4 = wbVar;
                addView(wbVar);
                this.q4 = new pn(cn.M(22.0f), wbVar);
                this.r4 = new pn(cn.M(17.0f), this);
                this.b2.C1 = true;
                return;
            }
            imageReceiverArr[i2] = new ImageReceiver(this);
            ImageReceiver imageReceiver2 = this.Y1[i2];
            imageReceiver2.y = true;
            imageReceiver2.p0(cn.M(2.0f));
            this.Y1[i2].C1 = true;
            i2++;
        }
    }

    public static SpannableStringBuilder L(int i, CharSequence charSequence, CharSequence charSequence2) {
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

    private fi7 getCaptionMessage() {
        if (this.j1 == null) {
            fi7 fi7Var = this.i1;
            if (fi7Var == null || (fi7Var.z == null && !fi7.I2(fi7Var.k))) {
                return null;
            }
            return this.i1;
        }
        int i = 0;
        fi7 fi7Var2 = null;
        for (int i2 = 0; i2 < this.j1.size(); i2++) {
            fi7 fi7Var3 = (fi7) this.j1.get(i2);
            if (fi7Var3 != null && (fi7Var3.z != null || fi7.I2(fi7Var3.k))) {
                if (!TextUtils.isEmpty(fi7Var3.z) || fi7.I2(fi7Var3.k)) {
                    i++;
                }
                fi7Var2 = fi7Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return fi7Var2;
    }

    private int getCollapsedHeight() {
        boolean z = this.u2;
        int M = cn.M((z || yxa.l1) ? this.N : this.M) + 1;
        if (this.T) {
            M += cn.M(20.0f);
        }
        if (!P() || ((z || yxa.l1) && !U())) {
            return M;
        }
        return cn.M(U() ? this.P : this.O) + M;
    }

    private Paint getPaintReorderGradient() {
        int u0 = l8c.u0(l8c.X5, this.M4);
        if (this.T4 != u0 || this.U4 == null) {
            this.T4 = u0;
            if (this.U4 == null) {
                this.U4 = new Paint(1);
            }
            this.U4.setShader(new LinearGradient(0.0f, 0.0f, cn.M(24.0f), 0.0f, new int[]{0, u0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.U4;
    }

    private TextPaint getTimeTextPaint() {
        return this.J3 ? Q() ? l8c.G0 : l8c.H0 : l8c.F0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.Q;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public static SpannableString k0() {
        SpannableString spannableString = new SpannableString("* ");
        pr2 pr2Var = new pr2(R.drawable.msg_filled_data_voice, 0);
        pr2Var.c(cn.M(20.0f));
        pr2Var.I = cn.M(13.0f);
        pr2Var.r = -cn.M(3.5f);
        spannableString.setSpan(pr2Var, 0, 1, 33);
        return spannableString;
    }

    public final void B() {
        cb cbVar;
        boolean z = this.o0 > 0 && !this.y2 && !V() && ((cbVar = this.t2) == null || !cbVar.a.q) && !this.x0.w;
        this.z2 = z;
        this.p0 = z ? 1.0f : 0.0f;
    }

    public final int C() {
        if (!U() || this.m0 || this.e) {
            return getCollapsedHeight();
        }
        int M = cn.M((this.u2 || yxa.l1) ? 86.0f : 91.0f);
        if (this.v2) {
            M++;
        }
        return P() ? cn.M(this.P) + M : M;
    }

    public final void D(int i, int i2) {
        this.B4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.D4 = ofFloat;
        ofFloat.setDuration(220L);
        this.D4.setInterpolator(m93.f);
        this.z4 = i;
        this.y4 = i2;
        this.D4.addUpdateListener(new sl3(this, (byte) 2));
        this.D4.addListener(new vl3(this, (byte) 2));
        this.C4 = true;
        this.D4.start();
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
    public final boolean E(Canvas canvas) {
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
        c29 c29Var;
        TLRPC.Chat chat = this.j2;
        boolean z6 = false;
        if (chat == null || (chat.flags2 & 2048) == 0) {
            z = false;
        } else {
            float w = this.b2.w();
            float v = this.b2.v();
            cb cbVar2 = this.t2;
            float progress = (cbVar2 == null || !cbVar2.a.q) ? 1.0f : 1.0f - cbVar2.getProgress();
            if (this.Z4 == null) {
                this.Z4 = getContext().getResources().getDrawable(R.drawable.star_small_outline).mutate();
            }
            int v0 = l8c.v0(null, l8c.X5, false);
            if (this.X4 != v0) {
                Drawable drawable3 = this.Z4;
                this.X4 = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            if (this.Y4 == null) {
                this.Y4 = getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate();
            }
            int M13 = cn.M(19.33f);
            Rect rect = cn.Q;
            int i2 = (int) v;
            int i3 = (int) w;
            int i4 = i3 - M13;
            rect.set((cn.M(1.66f) + i2) - M13, i4, cn.M(1.66f) + i2, i3);
            rect.inset(-cn.M(1.0f), -cn.M(1.0f));
            this.Z4.setBounds(rect);
            int i5 = (int) (progress * 255.0f);
            this.Z4.setAlpha(i5);
            this.Z4.draw(canvas);
            rect.set((cn.M(1.66f) + i2) - M13, i4, cn.M(1.66f) + i2, i3);
            this.Y4.setBounds(rect);
            this.Y4.setAlpha(i5);
            this.Y4.draw(canvas);
            z = true;
        }
        float e = this.p2.e(this.q2 && !z);
        float f8 = 10.0f;
        if (e > 0.0f) {
            float r = this.b2.r() + cn.M(18.0f);
            float q = this.b2.q() + cn.M(18.0f);
            canvas.save();
            l8c.q0.setColor(l8c.u0(l8c.X5, this.M4));
            canvas.drawCircle(q, r, cn.M(11.33f) * e, l8c.q0);
            c29 c29Var2 = this.V4;
            if (c29Var2 == null) {
                c29 c29Var3 = new c29(l8c.uk, l8c.vk, -1, -1, this.M4);
                this.V4 = c29Var3;
                c29Var = c29Var3;
            } else {
                c29Var = c29Var2;
            }
            c29Var.d((int) (q - cn.M(10.0f)), 0.0f, (int) (r - cn.M(10.0f)), (int) (cn.M(10.0f) + q), 0.0f, (int) (cn.M(10.0f) + r));
            canvas.drawCircle(q, r, cn.M(10.0f) * e, this.V4.f);
            if (this.W4 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.W4 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.W4.setBounds((int) (q - (((r4.getIntrinsicWidth() / 2.0f) * 0.875f) * e)), (int) (r - (((this.W4.getIntrinsicHeight() / 2.0f) * 0.875f) * e)), (int) (((this.W4.getIntrinsicWidth() / 2.0f) * 0.875f * e) + q), (int) (((this.W4.getIntrinsicHeight() / 2.0f) * 0.875f * e) + r));
            this.W4.setAlpha((int) (e * 255.0f));
            this.W4.draw(canvas);
            canvas.restore();
            return false;
        }
        if (!this.Q0 || this.M0 != 0 || z) {
            return false;
        }
        boolean z7 = (this.o0 <= 0 || V() || this.y2 || this.x0.w) ? false : true;
        this.z2 = z7;
        if (this.l0 != 1.0f && (z7 || this.p0 > 0.0f)) {
            rdc rdcVar = this.q0;
            if (rdcVar != null) {
                int i6 = rdcVar.f;
                int i7 = this.o0;
                if (i6 != i7) {
                }
                if (this.r0 == null) {
                    this.r0 = new Paint(1);
                    Paint paint = new Paint(1);
                    this.s0 = paint;
                    paint.setColor(838860800);
                }
                int w2 = (int) (this.b2.w() - cn.M(9.0f));
                boolean z8 = xo6.a0;
                ul3 ul3Var = this.x0;
                int M14 = (int) (!z8 ? ul3Var.F.left + cn.M(9.0f) : ul3Var.F.right - cn.M(9.0f));
                this.q0.setBounds(0, 0, cn.M(22.0f), cn.M(22.0f));
                this.q0.b(this.o0);
                imageReceiver = this.b2;
                drawable = imageReceiver.e0;
                if (drawable != null || (bitmapShader2 = imageReceiver.f0) == null) {
                    drawable2 = imageReceiver.q0;
                    if (drawable2 != null || (bitmapShader = imageReceiver.g0) == null) {
                        this.r0.setShader(null);
                        if (this.b2.m() == null && !this.b2.m().isRecycled()) {
                            this.r0.setColor(cn.K0(this.b2.m()));
                        } else if (this.b2.s() instanceof dzc) {
                            Paint paint2 = this.r0;
                            le0 le0Var = this.d2;
                            boolean z9 = le0Var.g;
                            int i8 = le0Var.e;
                            if (z9) {
                                j8c i9 = l8c.I.i(false);
                                i8 = l8c.y(l8c.I, i9 != null ? i9.c : 0, i8);
                            }
                            paint2.setColor(i8);
                        } else {
                            this.r0.setColor(((dzc) this.b2.s()).a.a());
                        }
                        canvas.save();
                        float f9 = (1.0f - this.l0) * this.p0;
                        cbVar = this.t2;
                        if (cbVar != null) {
                            f9 *= 1.0f - cbVar.getProgress();
                        }
                        float f10 = M14;
                        float f11 = w2;
                        canvas.scale(f9, f9, f10, f11);
                        canvas.drawCircle(f10, f11, cn.O(11.0f), this.r0);
                        canvas.drawCircle(f10, f11, cn.O(11.0f), this.s0);
                        canvas.save();
                        canvas.translate(f10 - cn.O(11.0f), f11 - cn.O(11.0f));
                        this.q0.draw(canvas);
                        canvas.restore();
                        canvas.restore();
                    } else {
                        imageReceiver.j(null, drawable2, j38.d4, bitmapShader, 0, 0, 0);
                    }
                } else {
                    imageReceiver.j(null, drawable, j38.d4, bitmapShader2, 0, 0, 0);
                }
                ImageReceiver imageReceiver2 = this.b2;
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
                cbVar = this.t2;
                if (cbVar != null) {
                }
                float f102 = M14;
                float f112 = w2;
                canvas.scale(f92, f92, f102, f112);
                canvas.drawCircle(f102, f112, cn.O(11.0f), this.r0);
                canvas.drawCircle(f102, f112, cn.O(11.0f), this.s0);
                canvas.save();
                canvas.translate(f102 - cn.O(11.0f), f112 - cn.O(11.0f));
                this.q0.draw(canvas);
                canvas.restore();
                canvas.restore();
            }
            int i10 = this.o0;
            rdc rdcVar2 = new rdc(a.b, null);
            rdcVar2.m = true;
            rdcVar2.b(i10);
            this.q0 = rdcVar2;
            if (this.r0 == null) {
            }
            int w22 = (int) (this.b2.w() - cn.M(9.0f));
            boolean z82 = xo6.a0;
            ul3 ul3Var2 = this.x0;
            int M142 = (int) (!z82 ? ul3Var2.F.left + cn.M(9.0f) : ul3Var2.F.right - cn.M(9.0f));
            this.q0.setBounds(0, 0, cn.M(22.0f), cn.M(22.0f));
            this.q0.b(this.o0);
            imageReceiver = this.b2;
            drawable = imageReceiver.e0;
            if (drawable != null) {
            }
            drawable2 = imageReceiver.q0;
            if (drawable2 != null) {
            }
            this.r0.setShader(null);
            if (this.b2.m() == null) {
            }
            if (this.b2.s() instanceof dzc) {
            }
            canvas.save();
            float f922 = (1.0f - this.l0) * this.p0;
            cbVar = this.t2;
            if (cbVar != null) {
            }
            float f1022 = M142;
            float f1122 = w22;
            canvas.scale(f922, f922, f1022, f1122);
            canvas.drawCircle(f1022, f1122, cn.O(11.0f), this.r0);
            canvas.drawCircle(f1022, f1122, cn.O(11.0f), this.s0);
            canvas.save();
            canvas.translate(f1022 - cn.O(11.0f), f1122 - cn.O(11.0f));
            this.q0.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
        TLRPC.User user = this.i2;
        if (user == null || pq7.N2(user) || this.i2.bot) {
            TLRPC.Chat chat2 = this.j2;
            if (chat2 != null) {
                boolean z10 = chat2.call_active && chat2.call_not_empty;
                this.y2 = z10;
                if ((z10 || this.t1 != 0.0f) && this.l0 < 1.0f) {
                    cb cbVar3 = this.t2;
                    float progress2 = (cbVar3 == null || !cbVar3.a.q) ? 1.0f : 1.0f - cbVar3.getProgress();
                    int M15 = (int) (this.x0.F.bottom - cn.M((this.u2 || yxa.l1) ? 6.0f : 8.0f));
                    boolean z11 = xo6.a0;
                    f = 0.10666667f;
                    ul3 ul3Var3 = this.x0;
                    if (z11) {
                        float f12 = ul3Var3.F.left;
                        if (!this.u2 && !yxa.l1) {
                            f8 = 6.0f;
                        }
                        M = f12 + cn.M(f8);
                    } else {
                        float f13 = ul3Var3.F.right;
                        if (!this.u2 && !yxa.l1) {
                            f8 = 6.0f;
                        }
                        M = f13 - cn.M(f8);
                    }
                    int i11 = (int) M;
                    if (this.l0 != 0.0f) {
                        canvas.save();
                        float f14 = 1.0f - this.l0;
                        canvas.scale(f14, f14, i11, M15);
                    }
                    Paint paint3 = l8c.q0;
                    int i12 = l8c.X5;
                    paint3.setColor(l8c.u0(i12, this.M4));
                    float f15 = i11;
                    float f16 = M15;
                    canvas.drawCircle(f15, f16, cn.M(11.0f) * this.t1 * progress2, l8c.q0);
                    l8c.q0.setColor(l8c.u0(l8c.N8, this.M4));
                    canvas.drawCircle(f15, f16, cn.M(9.0f) * this.t1 * progress2, l8c.q0);
                    l8c.q0.setColor(l8c.u0(i12, this.M4));
                    if (!ol6.e(360928)) {
                        this.u1 = 0.65f;
                    }
                    int i13 = this.v1;
                    if (i13 != 0) {
                        i = 360928;
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 == 3) {
                                    M2 = cn.M(3.0f) - (cn.M(2.0f) * this.u1);
                                    M3 = cn.M(1.0f);
                                    M4 = cn.M(2.0f);
                                    f2 = this.u1;
                                } else if (i13 == 4) {
                                    M2 = (cn.M(4.0f) * this.u1) + cn.M(1.0f);
                                    M10 = cn.M(3.0f);
                                    M11 = cn.M(2.0f);
                                    f5 = this.u1;
                                } else if (i13 == 5) {
                                    M5 = cn.M(5.0f) - (cn.M(4.0f) * this.u1);
                                    M8 = cn.M(1.0f);
                                    M9 = cn.M(4.0f);
                                    f4 = this.u1;
                                } else if (i13 == 6) {
                                    M5 = cn.M(1.0f) + (cn.M(4.0f) * this.u1);
                                    M6 = cn.M(5.0f);
                                    M7 = cn.M(4.0f);
                                    f3 = this.u1;
                                } else {
                                    M2 = cn.M(5.0f) - (cn.M(4.0f) * this.u1);
                                    M3 = cn.M(1.0f);
                                    M4 = cn.M(2.0f);
                                    f2 = this.u1;
                                }
                                f6 = M3 + (M4 * f2);
                                if (this.t1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.save();
                                    float f17 = this.t1 * progress2;
                                    canvas.scale(f17, f17, f15, f16);
                                }
                                z2 = true;
                                this.u4.set(i11 - cn.M(1.0f), f16 - M2, cn.M(1.0f) + i11, M2 + f16);
                                canvas.drawRoundRect(this.u4, cn.M(1.0f), cn.M(1.0f), l8c.q0);
                                float f18 = f16 - f6;
                                float f19 = f16 + f6;
                                this.u4.set(i11 - cn.M(5.0f), f18, i11 - cn.M(3.0f), f19);
                                canvas.drawRoundRect(this.u4, cn.M(1.0f), cn.M(1.0f), l8c.q0);
                                this.u4.set(cn.M(3.0f) + i11, f18, cn.M(5.0f) + i11, f19);
                                canvas.drawRoundRect(this.u4, cn.M(1.0f), cn.M(1.0f), l8c.q0);
                                if (this.t1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.restore();
                                }
                                if (ol6.e(i)) {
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
                                z3 = this.y2;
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
                                z4 = this.z2;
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
                            M5 = cn.M(1.0f) + (cn.M(2.0f) * this.u1);
                            M6 = cn.M(5.0f);
                            M7 = cn.M(4.0f);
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
                            this.u4.set(i11 - cn.M(1.0f), f16 - M2, cn.M(1.0f) + i11, M2 + f16);
                            canvas.drawRoundRect(this.u4, cn.M(1.0f), cn.M(1.0f), l8c.q0);
                            float f182 = f16 - f6;
                            float f192 = f16 + f6;
                            this.u4.set(i11 - cn.M(5.0f), f182, i11 - cn.M(3.0f), f192);
                            canvas.drawRoundRect(this.u4, cn.M(1.0f), cn.M(1.0f), l8c.q0);
                            this.u4.set(cn.M(3.0f) + i11, f182, cn.M(5.0f) + i11, f192);
                            canvas.drawRoundRect(this.u4, cn.M(1.0f), cn.M(1.0f), l8c.q0);
                            if (this.t1 >= 1.0f) {
                            }
                            canvas.restore();
                            if (ol6.e(i)) {
                            }
                            z3 = this.y2;
                            float f212 = this.t1;
                            if (z3) {
                            }
                            if (this.l0 != 0.0f) {
                            }
                            z4 = this.z2;
                            float f242 = this.p0;
                            if (z4) {
                            }
                            this.p0 = Utilities.i(f242, 1.0f, 0.0f);
                            return z5;
                        }
                        M5 = cn.M(5.0f) - (cn.M(4.0f) * this.u1);
                        M8 = cn.M(1.0f);
                        M9 = cn.M(4.0f);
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
                        this.u4.set(i11 - cn.M(1.0f), f16 - M2, cn.M(1.0f) + i11, M2 + f16);
                        canvas.drawRoundRect(this.u4, cn.M(1.0f), cn.M(1.0f), l8c.q0);
                        float f1822 = f16 - f6;
                        float f1922 = f16 + f6;
                        this.u4.set(i11 - cn.M(5.0f), f1822, i11 - cn.M(3.0f), f1922);
                        canvas.drawRoundRect(this.u4, cn.M(1.0f), cn.M(1.0f), l8c.q0);
                        this.u4.set(cn.M(3.0f) + i11, f1822, cn.M(5.0f) + i11, f1922);
                        canvas.drawRoundRect(this.u4, cn.M(1.0f), cn.M(1.0f), l8c.q0);
                        if (this.t1 >= 1.0f) {
                        }
                        canvas.restore();
                        if (ol6.e(i)) {
                        }
                        z3 = this.y2;
                        float f2122 = this.t1;
                        if (z3) {
                        }
                        if (this.l0 != 0.0f) {
                        }
                        z4 = this.z2;
                        float f2422 = this.p0;
                        if (z4) {
                        }
                        this.p0 = Utilities.i(f2422, 1.0f, 0.0f);
                        return z5;
                    }
                    i = 360928;
                    M2 = (cn.M(4.0f) * this.u1) + cn.M(1.0f);
                    M10 = cn.M(3.0f);
                    M11 = cn.M(2.0f);
                    f5 = this.u1;
                    f6 = M10 - (M11 * f5);
                    if (this.t1 >= 1.0f) {
                    }
                    canvas.save();
                    float f17222 = this.t1 * progress2;
                    canvas.scale(f17222, f17222, f15, f16);
                    z2 = true;
                    this.u4.set(i11 - cn.M(1.0f), f16 - M2, cn.M(1.0f) + i11, M2 + f16);
                    canvas.drawRoundRect(this.u4, cn.M(1.0f), cn.M(1.0f), l8c.q0);
                    float f18222 = f16 - f6;
                    float f19222 = f16 + f6;
                    this.u4.set(i11 - cn.M(5.0f), f18222, i11 - cn.M(3.0f), f19222);
                    canvas.drawRoundRect(this.u4, cn.M(1.0f), cn.M(1.0f), l8c.q0);
                    this.u4.set(cn.M(3.0f) + i11, f18222, cn.M(5.0f) + i11, f19222);
                    canvas.drawRoundRect(this.u4, cn.M(1.0f), cn.M(1.0f), l8c.q0);
                    if (this.t1 >= 1.0f) {
                    }
                    canvas.restore();
                    if (ol6.e(i)) {
                    }
                    z3 = this.y2;
                    float f21222 = this.t1;
                    if (z3) {
                    }
                    if (this.l0 != 0.0f) {
                    }
                    z4 = this.z2;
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
                int M16 = (int) (this.x0.F.bottom - cn.M((this.u2 || yxa.l1) ? 6.0f : 8.0f));
                boolean z12 = xo6.a0;
                ul3 ul3Var4 = this.x0;
                if (z12) {
                    float f25 = ul3Var4.F.left;
                    if (!this.u2 && !yxa.l1) {
                        f8 = 6.0f;
                    }
                    M12 = f25 + cn.M(f8);
                } else {
                    float f26 = ul3Var4.F.right;
                    if (!this.u2 && !yxa.l1) {
                        f8 = 6.0f;
                    }
                    M12 = f26 - cn.M(f8);
                }
                int i15 = (int) M12;
                l8c.q0.setColor(l8c.u0(l8c.X5, this.M4));
                float f27 = i15;
                float f28 = M16;
                canvas.drawCircle(f27, f28, cn.M(7.0f) * this.s1, l8c.q0);
                l8c.q0.setColor(l8c.u0(l8c.N8, this.M4));
                canvas.drawCircle(f27, f28, cn.M(5.0f) * this.s1, l8c.q0);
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
        z4 = this.z2;
        float f242222 = this.p0;
        if (z4) {
        }
        this.p0 = Utilities.i(f242222, 1.0f, 0.0f);
        return z5;
    }

    public final void F(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        if (f != 0.0f || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                di0.o(this.Y2, this.Z2, l8c.U0);
                if (f != 1.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, l8c.U0.getBounds().centerX(), l8c.T0.getBounds().centerY());
                    l8c.U0.setAlpha((int) (f * 255.0f));
                }
                l8c.U0.draw(canvas);
                if (f != 1.0f) {
                    canvas.restore();
                    l8c.U0.setAlpha(j38.d4);
                }
                invalidate();
                return;
            }
            if (z3) {
                if (!z2) {
                    di0.o(this.X2, this.Z2, l8c.Q0);
                    if (f != 1.0f) {
                        canvas.save();
                        canvas.scale(f2, f2, l8c.Q0.getBounds().centerX(), l8c.T0.getBounds().centerY());
                        l8c.Q0.setAlpha((int) (f * 255.0f));
                    }
                    l8c.Q0.draw(canvas);
                    if (f != 1.0f) {
                        canvas.restore();
                        l8c.Q0.setAlpha(j38.d4);
                        return;
                    }
                    return;
                }
                di0.o(this.a3, this.Z2, l8c.T0);
                if (z4) {
                    canvas.save();
                    canvas.scale(f2, f2, l8c.T0.getBounds().centerX(), l8c.T0.getBounds().centerY());
                    l8c.T0.setAlpha((int) (255.0f * f));
                } else if (f != 0.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, l8c.T0.getBounds().centerX(), l8c.T0.getBounds().centerY());
                    int i = (int) (255.0f * f);
                    l8c.T0.setAlpha(i);
                    l8c.S0.setAlpha(i);
                }
                l8c.T0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    canvas.save();
                    canvas.translate((1.0f - f) * cn.M(4.0f), 0.0f);
                }
                di0.o(this.W2, this.Z2, l8c.S0);
                l8c.S0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    l8c.T0.setAlpha(j38.d4);
                } else if (f != 0.0f) {
                    canvas.restore();
                    l8c.T0.setAlpha(j38.d4);
                    l8c.S0.setAlpha(j38.d4);
                }
            }
        }
    }

    public final void H(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
        float f2;
        Paint paint;
        boolean z3;
        RectF rectF;
        RectF rectF2;
        boolean z4 = U() || T();
        if (!(this.J3 && this.O3) && this.Y3 == 1.0f) {
            return;
        }
        float f3 = (this.V0 != 0 || this.W0) ? this.Y3 : 1.0f - this.Y3;
        int i4 = j38.d4;
        if (z2) {
            if (this.W == null) {
                Paint paint2 = new Paint();
                this.W = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                this.W.setStrokeWidth(cn.M(2.0f));
                this.W.setStrokeJoin(Paint.Join.ROUND);
                this.W.setStrokeCap(Paint.Cap.ROUND);
            }
            f2 = 1.0f;
            this.W.setColor(or2.f(Color.alpha(r14) / 255.0f, l8c.v0(null, l8c.X5, false), or2.p(l8c.v0(null, l8c.m9, false), j38.d4)));
        } else {
            f2 = 1.0f;
        }
        if (this.S && this.Q.read_inbox_max_id == 0) {
            paint = this.V;
            if (paint == null) {
                paint = new Paint();
                this.V = paint;
            }
            int u0 = l8c.u0(z ? l8c.Nk : l8c.Mk, this.M4);
            paint.setColor(u0);
            l8c.J0.setColor(u0);
            i4 = z ? 30 : 40;
            z3 = true;
        } else {
            paint = (z || this.M0 != 0) ? l8c.v0 : l8c.t0;
            z3 = false;
        }
        StaticLayout staticLayout = this.b4;
        RectF rectF3 = this.u4;
        if (staticLayout == null || this.V0 == 0) {
            if (this.V0 != 0) {
                staticLayout = this.a4;
            }
            paint.setAlpha((int) ((f2 - this.A3) * i4));
            l8c.J0.setAlpha((int) ((f2 - this.A3) * 255.0f));
            float f4 = i;
            rectF3.set(i2, f4, cn.M(12.666f) + this.R3 + i2, cn.M(20.666f) + i);
            int save = canvas.save();
            if (f != f2) {
                canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
            }
            if (f3 != f2) {
                canvas.scale(f3, f3, rectF3.centerX(), rectF3.centerY());
            }
            if (z4) {
                if (this.w4 == null || (rectF = this.x4) == null || !rectF.equals(rectF3)) {
                    RectF rectF4 = this.x4;
                    if (rectF4 == null) {
                        this.x4 = new RectF(rectF3);
                    } else {
                        rectF4.set(rectF3);
                    }
                    Path path = this.w4;
                    if (path == null) {
                        path = new Path();
                        this.w4 = path;
                    }
                    xie.a(path, this.x4, cn.M(10.33f));
                }
                canvas.drawPath(this.w4, paint);
                if (z2) {
                    canvas.drawPath(this.w4, this.W);
                }
            } else {
                canvas.drawRoundRect(rectF3, cn.M(11.5f), cn.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, cn.M(11.5f), cn.M(11.5f), this.W);
                }
            }
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(cn.M(6.333f) + i2, cn.O(3.0f) + f4);
                staticLayout.draw(canvas);
                canvas.restore();
            }
            canvas.restoreToCount(save);
        } else {
            paint.setAlpha((int) ((f2 - this.A3) * i4));
            l8c.J0.setAlpha((int) ((f2 - this.A3) * 255.0f));
            float f5 = f3 * 2.0f;
            float f6 = f5 > f2 ? f2 : f5;
            float f7 = f2 - f6;
            float f8 = (i3 * f7) + (i2 * f6);
            float f9 = i;
            rectF3.set(f8, f9, (this.S3 * f7) + (this.R3 * f6) + f8 + cn.M(12.666f), cn.M(20.666f) + i);
            float interpolation = ((f3 <= 0.5f ? m93.g.getInterpolation(f5) : m93.i.getInterpolation(f2 - ((f3 - 0.5f) * 2.0f))) * 0.1f) + f2;
            canvas.save();
            float f10 = interpolation * f;
            canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
            if (z4) {
                if (this.w4 == null || (rectF2 = this.x4) == null || !rectF2.equals(rectF3)) {
                    RectF rectF5 = this.x4;
                    if (rectF5 == null) {
                        this.x4 = new RectF(rectF3);
                    } else {
                        rectF5.set(rectF3);
                    }
                    Path path2 = this.w4;
                    if (path2 == null) {
                        path2 = new Path();
                        this.w4 = path2;
                    }
                    xie.a(path2, this.x4, cn.M(10.33f));
                }
                canvas.drawPath(this.w4, paint);
                if (z2) {
                    canvas.drawPath(this.w4, this.W);
                }
            } else {
                canvas.drawRoundRect(rectF3, cn.M(11.5f), cn.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, cn.M(11.5f), cn.M(11.5f), this.W);
                }
            }
            if (this.c4 != null) {
                canvas.save();
                canvas.translate(cn.O(6.333f) + f8, cn.O(3.0f) + f9);
                this.c4.draw(canvas);
                canvas.restore();
            }
            int alpha = l8c.J0.getAlpha();
            float f11 = alpha;
            l8c.J0.setAlpha((int) (f11 * f6));
            if (this.d4 != null) {
                canvas.save();
                canvas.translate(cn.O(6.333f) + f8, cn.O(3.0f) + ((this.U3 ? cn.M(17.0f) : -cn.M(17.0f)) * f7) + f9);
                this.d4.draw(canvas);
                canvas.restore();
            } else if (this.a4 != null) {
                canvas.save();
                canvas.translate(cn.O(6.333f) + f8, cn.O(3.0f) + ((this.U3 ? cn.M(17.0f) : -cn.M(17.0f)) * f7) + f9);
                this.a4.draw(canvas);
                canvas.restore();
            }
            if (this.b4 != null) {
                l8c.J0.setAlpha((int) (f11 * f7));
                canvas.save();
                canvas.translate(cn.O(6.333f) + f8, cn.O(3.0f) + ((this.U3 ? -cn.M(17.0f) : cn.M(17.0f)) * f6) + f9);
                this.b4.draw(canvas);
                canvas.restore();
            }
            l8c.J0.setAlpha(alpha);
            canvas.restore();
        }
        if (z3) {
            l8c.J0.setColor(l8c.v0(null, l8c.Q8, false));
        }
    }

    public boolean I() {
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
    public final CharSequence J() {
        TLRPC.Chat N0;
        TLRPC.User user;
        TLRPC.User a2;
        String M0;
        int i = this.I0;
        pq7 v1 = pq7.v1(i);
        ArrayList X0 = v1.X0(this.M0);
        this.P0 = X0.size();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = X0.size();
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) X0.get(i2);
            if (!v1.B2(dialog.id)) {
                boolean B = km3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = km3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        N0 = v1.N0(Long.valueOf(-j2));
                        user = null;
                        if (N0 == null) {
                            M0 = N0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M0 = uwc.z(user) ? xo6.M0(2131748967, null) : cn.V(j03.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M0.length() + length;
                        spannableStringBuilder.append((CharSequence) M0);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new etc(cn.o(), l8c.u0(l8c.S8, this.M4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        a2 = v1.a2(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat b1 = v1.b1(Integer.valueOf((int) (j & 4294967295L)));
                    a2 = b1 != null ? v1.a2(Long.valueOf(b1.user_id)) : null;
                }
                user = a2;
                N0 = null;
                if (N0 == null) {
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
        if (pq7.v1(i).j0.C(true) > 0) {
            int max = Math.max(1, pq7.v1(i).j0.C(true));
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append(", ");
            }
            spannableStringBuilder.append(xo6.G(max, "Stories", new Object[0]));
        }
        return u24.m(spannableStringBuilder, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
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
    public final CharSequence K() {
        TLRPC.Chat N0;
        TLRPC.User user;
        TLRPC.User a2;
        String M0;
        pq7 v1 = pq7.v1(this.I0);
        ArrayList arrayList = (ArrayList) v1.x.f(-this.K0);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!v1.B2(dialog.id)) {
                boolean B = km3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = km3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        N0 = v1.N0(Long.valueOf(-j2));
                        user = null;
                        if (N0 == null) {
                            M0 = N0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M0 = uwc.z(user) ? xo6.M0(2131748967, null) : cn.V(j03.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M0.length() + length;
                        spannableStringBuilder.append((CharSequence) M0);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new etc(cn.o(), l8c.u0(l8c.S8, this.M4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        a2 = v1.a2(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat b1 = v1.b1(Integer.valueOf((int) (j & 4294967295L)));
                    a2 = b1 != null ? v1.a2(Long.valueOf(b1.user_id)) : null;
                }
                user = a2;
                N0 = null;
                if (N0 == null) {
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
        return u24.m(spannableStringBuilder, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
    }

    public final CharSequence M() {
        bm3 bm3Var = this.Q4;
        if (bm3Var == null) {
            bm3Var = new bm3(this);
            this.Q4 = bm3Var;
        }
        bm3Var.a(this.I0, this.i1, this.j2);
        this.Q4.getClass();
        bm3 bm3Var2 = this.Q4;
        this.P4 = bm3Var2.c;
        this.i0 = bm3Var2.d;
        return bm3Var2.g;
    }

    public final ColorFilter N(int i, int i2) {
        ColorFilter[] colorFilterArr = this.a5;
        if (colorFilterArr == null) {
            this.b5 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.a5 = colorFilterArr;
        }
        if (i2 != this.b5[i] || colorFilterArr[i] == null) {
            this.b5[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.a5[i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, cm3] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.text.Spannable, android.text.SpannableString, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.CharSequence] */
    public final SpannableStringBuilder O(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence N2;
        TLRPC.Message message;
        CharSequence charSequence2;
        String G;
        SpannableStringBuilder valueOf;
        fi7 captionMessage = getCaptionMessage();
        fi7 fi7Var = this.i1;
        CharSequence charSequence3 = fi7Var != null ? fi7Var.v : null;
        this.h0 = true;
        if (!TextUtils.isEmpty(str)) {
            return L(i, str, charSequence);
        }
        fi7 fi7Var2 = this.i1;
        TLRPC.Message message2 = fi7Var2.k;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence4 = fi7Var2.w;
            if (charSequence4 == null || ((message2.action instanceof TLRPC.TL_messageActionTopicCreate) && this.S)) {
                charSequence4 = fi7Var2.v;
            }
            if (fi7.P4(fi7Var2)) {
                valueOf = L(i, charSequence4, charSequence);
                if (this.i1.j2[0] instanceof mx4) {
                    int i2 = this.I0;
                    TLRPC.TL_forumTopic g = pq7.v1(i2).m4.g(-fi7.E0(this.i1.k), fi7.i2(i2, this.i1.k, true, false));
                    if (g != null) {
                        ((mx4) this.i1.j2[0]).b(g.icon_color);
                    }
                }
            } else {
                this.h0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence4);
            }
            if (z) {
                u(valueOf);
            }
            return valueOf;
        }
        if (captionMessage != null && (captionMessage.z != null || fi7.I2(captionMessage.k))) {
            CharSequence charSequence5 = captionMessage.z;
            String charSequence6 = charSequence5 != null ? charSequence5.toString() : captionMessage.k.message;
            String k0 = fi7.d5(captionMessage.k) ? k0() : !this.b0 ? "" : fi7.X4(captionMessage.k) ? "📹 " : fi7.d5(captionMessage.k) ? "🎤 " : captionMessage.U3() ? "🎧 " : fi7.d4(captionMessage.k) ? "🖼 " : "📎 ";
            if (captionMessage.A2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.d2;
                int measuredWidth = getMeasuredWidth() - cn.M(this.L + 47);
                if (this.c0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.d0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.d0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.c2) {
                    charSequence7 = cn.R(charSequence7, (String) captionMessage.b2.get(0), measuredWidth, this.d0);
                }
                return new SpannableStringBuilder(k0).append(charSequence7);
            }
            int length = charSequence6.length();
            CharSequence charSequence8 = charSequence6;
            if (length > 150) {
                charSequence8 = charSequence6.subSequence(0, j38.f2);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.i6();
            x57.i(captionMessage.k.entities, charSequence8, spannableString, j38.m4);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.d0;
                x57.a(arrayList, spannableString, textPaint != null ? textPaint.getFontMetricsInt() : null);
            }
            CharSequence append = new SpannableStringBuilder(k0).append(cn.N2(spannableString));
            if (z) {
                append = u(append);
            }
            return L(i, append, charSequence);
        }
        fi7 fi7Var3 = this.i1;
        TLRPC.Message message4 = fi7Var3.k;
        TL_iv.RichMessage richMessage = message4.rich_message;
        h8c h8cVar = this.M4;
        if (richMessage != null) {
            boolean Y2 = richMessage.blocks.size() == 1 ? fi7.Y2(this.i1.k.rich_message.blocks.get(0)) : false;
            SpannableStringBuilder L = L(i, this.i1.v, charSequence);
            if (Y2 && !U()) {
                try {
                    L.setSpan(new fx4(l8c.j9, h8cVar), this.c0 ? charSequence.length() + 2 : 0, L.length(), 33);
                    return L;
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
            return L;
        }
        if (message4.media == null || fi7Var3.R3()) {
            fi7 fi7Var4 = this.i1;
            String str2 = fi7Var4.k.message;
            if (str2 == null) {
                return new SpannableStringBuilder();
            }
            if (fi7Var4.A2()) {
                CharSequence charSequence9 = this.i1.d2;
                N2 = str2;
                if (charSequence9 != null) {
                    N2 = charSequence9;
                }
                int measuredWidth2 = getMeasuredWidth() - cn.M(this.L + 33);
                if (this.c0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(charSequence.toString()));
                    }
                    measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(": "));
                }
                if (measuredWidth2 > 0) {
                    N2 = cn.R(N2, (String) this.i1.b2.get(0), measuredWidth2, this.d0);
                }
            } else {
                int length2 = str2.length();
                CharSequence charSequence10 = str2;
                if (length2 > 150) {
                    charSequence10 = str2.subSequence(0, j38.f2);
                }
                N2 = cn.N2(charSequence10);
            }
            ?? spannableString2 = new SpannableString(N2);
            fi7 fi7Var5 = this.i1;
            if (fi7Var5 != null) {
                fi7Var5.i6();
            }
            fi7 fi7Var6 = this.i1;
            Pattern pattern = x57.X1;
            x57.i(fi7Var6.k.entities, fi7Var6.v, spannableString2, j38.m4);
            fi7 fi7Var7 = this.i1;
            if (fi7Var7 != null && (message = fi7Var7.k) != null) {
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                TextPaint textPaint2 = this.d0;
                x57.a(arrayList2, spannableString2, textPaint2 != null ? textPaint2.getFontMetricsInt() : null);
            }
            if (z) {
                spannableString2 = u(spannableString2);
            }
            return L(i, spannableString2, charSequence);
        }
        this.d0 = l8c.E0[this.H0 ? 1 : 0];
        int i3 = l8c.i9;
        fi7 fi7Var8 = this.i1;
        TLRPC.MessageMedia messageMedia = fi7Var8.k.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
            if (tL_textWithEntities == null || tL_textWithEntities.entities == null) {
                charSequence2 = jm3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities.text, true);
            } else {
                SpannableString spannableString3 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                x57.i(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString3, -1);
                x57.a(tL_messageMediaPoll.poll.question.entities, spannableString3, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                charSequence2 = jm3.a(R.drawable.dialog_media_poll_20, spannableString3, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
            if (tL_textWithEntities3 == null || tL_textWithEntities3.entities == null) {
                charSequence2 = jm3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities3.text, true);
            } else {
                SpannableString spannableString4 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                x57.i(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString4, -1);
                x57.a(tL_messageMediaToDo.todo.title.entities, spannableString4, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                charSequence2 = jm3.a(R.drawable.dialog_media_checklist_20, spannableString4, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            charSequence2 = jm3.a(R.drawable.dialog_media_game_20, messageMedia.game.title, true);
        } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            charSequence2 = messageMedia.title;
        } else if (fi7Var8.D == 14) {
            charSequence2 = y50.j("🎧 \u2068", fi7Var8.A1(true), " - ", this.i1.C1(true), "\u2069");
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
            charSequence2 = djb.b1(xo6.a0(null, null, 2131753902, this.V1 ? size > 1 ? xo6.G(size, "Media", new Object[0]) : xo6.M0(2131753886, null) : size > 1 ? xo6.G(size, "Photos", new Object[0]) : xo6.M0(2131753901, null)));
            i3 = l8c.j9;
        } else if (this.U1 > 1) {
            boolean z2 = this.V1;
            ArrayList arrayList3 = this.j1;
            if (z2) {
                G = xo6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]);
            } else {
                G = xo6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
            }
            charSequence2 = G;
            i3 = l8c.j9;
        } else {
            charSequence2 = charSequence3.toString();
            i3 = l8c.j9;
        }
        if (charSequence2 instanceof String) {
            charSequence2 = ((String) charSequence2).replace('\n', ' ');
        }
        if (fi7.d5(this.i1.k) && TextUtils.isEmpty(this.i1.k.message)) {
            charSequence2 = new SpannableStringBuilder(k0()).append(charSequence2);
        }
        if (z) {
            charSequence2 = u(charSequence2);
        }
        SpannableStringBuilder L2 = L(i, charSequence2, charSequence);
        if (!U()) {
            try {
                L2.setSpan(new fx4(i3, h8cVar), this.c0 ? charSequence.length() + 2 : 0, L2.length(), 33);
                return L2;
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
        }
        return L2;
    }

    public final boolean P() {
        omd omdVar = this.w0;
        return (omdVar == null || ((ArrayList) omdVar.d).isEmpty()) ? false : true;
    }

    public final boolean Q() {
        if (hh2.Y(this.j2)) {
            return !this.h1;
        }
        if (this.S) {
            return this.d1;
        }
        TLRPC.Chat chat = this.j2;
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
        if (R() || this.S0 || (chat = this.j2) == null) {
            return false;
        }
        if (!chat.forum) {
            if (!hh2.p0(chat)) {
                return false;
            }
            if (!hh2.A(this.I0, this.j2, 24)) {
                return false;
            }
        }
        return !this.S;
    }

    public final boolean V() {
        TLRPC.User user;
        if (U() || this.x0.w || (user = this.i2) == null || user.self) {
            return false;
        }
        TLRPC.UserStatus userStatus = user.status;
        int i = this.I0;
        if (userStatus != null && userStatus.expires <= 0 && pq7.v1(i).f0.containsKey(Long.valueOf(this.i2.id))) {
            return true;
        }
        TLRPC.UserStatus userStatus2 = this.i2.status;
        return userStatus2 != null && userStatus2.expires > ConnectionsManager.getInstance(i).getCurrentTime();
    }

    public final boolean W(float f) {
        return !xo6.a0 ? f >= 0.0f && f < ((float) cn.M(60.0f)) : f >= ((float) (getMeasuredWidth() - cn.M(60.0f))) && f < ((float) getMeasuredWidth());
    }

    public final void X(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.B3 == z) {
            if (getIsPinned()) {
                return;
            }
            this.B3 = false;
        } else {
            this.B3 = z;
            if (z2) {
                this.A3 = z ? 0.0f : 1.0f;
            } else {
                this.A3 = z ? 1.0f : 0.0f;
            }
            invalidate();
        }
    }

    public final void Y() {
        boolean z = yxa.m1;
        this.p1 = z;
        float f = z ? 0.0f : 1.0f;
        this.G1 = f;
        this.d2.o = f;
        this.w1 = 0.0f;
        this.A1 = false;
        this.A3 = (getIsPinned() && this.B3) ? 1.0f : 0.0f;
        this.z3 = true;
        this.r1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        pn pnVar = this.q4;
        if (pnVar != null && this.z3) {
            pnVar.a();
        }
        pn pnVar2 = this.r4;
        if (pnVar2 == null || !this.z3) {
            return;
        }
        pnVar2.a();
    }

    public final void a0(boolean z, boolean z2) {
        if (this.t2 == null) {
            if (!z) {
                return;
            }
            cb cbVar = new cb(this, getContext(), this.M4, (byte) 1);
            this.t2 = cbVar;
            cbVar.b(-1, l8c.X5, l8c.e7);
            this.t2.setDrawUnchecked(false);
            this.t2.setDrawBackgroundAsArc(3);
            addView(this.t2);
        }
        this.t2.a(z, z2);
        B();
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.S8));
        hashSet.add(Integer.valueOf(l8c.c9));
        hashSet.add(Integer.valueOf(l8c.a9));
        hashSet.add(Integer.valueOf(l8c.i9));
        hashSet.add(Integer.valueOf(l8c.R8));
        hashSet.add(Integer.valueOf(l8c.d9));
        hashSet.add(Integer.valueOf(l8c.j9));
        hashSet.add(Integer.valueOf(l8c.e9));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.e7));
        hashSet.add(Integer.valueOf(l8c.X8));
        hashSet.add(Integer.valueOf(l8c.W8));
        hashSet.add(Integer.valueOf(l8c.S5));
        hashSet.add(Integer.valueOf(l8c.m9));
        hashSet.add(Integer.valueOf(l8c.T8));
        hashSet.add(Integer.valueOf(l8c.h9));
        hashSet.add(Integer.valueOf(l8c.g9));
        hashSet.add(Integer.valueOf(l8c.f9));
        hashSet.add(Integer.valueOf(l8c.b9));
        hashSet.add(Integer.valueOf(l8c.t9));
        hashSet.add(Integer.valueOf(l8c.xi));
        hashSet.add(Integer.valueOf(l8c.Bi));
        hashSet.add(Integer.valueOf(l8c.P8));
        hashSet.add(Integer.valueOf(l8c.O8));
        hashSet.add(Integer.valueOf(l8c.uk));
        hashSet.add(Integer.valueOf(l8c.vk));
        hashSet.add(Integer.valueOf(l8c.N8));
        hashSet.add(Integer.valueOf(l8c.Nk));
        hashSet.add(Integer.valueOf(l8c.Mk));
        hashSet.add(Integer.valueOf(l8c.Q8));
    }

    public final void b0(long j, fi7 fi7Var, int i, boolean z, boolean z2) {
        if (this.K0 != j) {
            this.A4 = -1;
        }
        this.K0 = j;
        this.E4 = System.currentTimeMillis();
        this.i1 = fi7Var;
        this.x2 = z;
        this.Q0 = false;
        this.U0 = i;
        if (fi7Var != null) {
            int i2 = fi7Var.k.edit_date;
        }
        this.V0 = 0;
        this.W0 = false;
        this.o1 = fi7Var != null ? fi7Var.i1() : 0;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = 0;
        this.a1 = fi7Var != null && fi7Var.R4();
        fi7 fi7Var2 = this.i1;
        if (fi7Var2 != null) {
            this.b1 = fi7Var2.k.send_state;
        }
        g0(0, z2);
    }

    public final void c0(TLRPC.Dialog dialog, int i, int i2) {
        if (this.K0 != dialog.id) {
            ValueAnimator valueAnimator = this.D4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.D4.cancel();
            }
            this.C4 = false;
            this.A4 = -1;
        }
        this.K0 = dialog.id;
        this.E4 = System.currentTimeMillis();
        this.Q0 = true;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            this.N0 = dialog.community_id;
        } else {
            this.N0 = 0L;
        }
        if (dialog instanceof TLRPC.TL_dialogFolder) {
            this.M0 = ((TLRPC.TL_dialogFolder) dialog).folder.id;
            xf9 xf9Var = this.h2;
            if (xf9Var != null) {
                xf9Var.H = this;
                xf9Var.h();
            }
        } else {
            this.M0 = 0;
        }
        this.m1 = i;
        boolean z = i == 3;
        Runnable runnable = this.c5;
        if (z != (runnable != null)) {
            if (z) {
                this.c5 = j38.f(this.I0).h(this, j38.o3, new hj2(this, (byte) 29));
            } else if (runnable != null) {
                runnable.run();
                this.c5 = null;
            }
        }
        if (this.w0 == null) {
            this.w0 = new omd(this);
        }
        this.n1 = i2;
        this.o1 = 0;
        if (g0(0, false)) {
            requestLayout();
        }
        z();
        y();
        x();
        B();
    }

    public final void d0(TLRPC.TL_forumTopic tL_forumTopic, long j, fi7 fi7Var, boolean z, boolean z2) {
        xf9 xf9Var;
        this.Q = tL_forumTopic;
        this.S = tL_forumTopic != null;
        if (this.K0 != j) {
            this.A4 = -1;
        }
        Drawable drawable = fi7Var.j2[0];
        if (drawable instanceof mx4) {
            ((mx4) drawable).b(tL_forumTopic.icon_color);
        }
        this.K0 = j;
        this.E4 = System.currentTimeMillis();
        this.i1 = fi7Var;
        this.Q0 = false;
        this.j0 = z;
        this.U0 = fi7Var.k.date;
        this.W0 = false;
        this.o1 = fi7Var.i1();
        this.a1 = fi7Var.R4();
        fi7 fi7Var2 = this.i1;
        if (fi7Var2 != null) {
            this.b1 = fi7Var2.k.send_state;
        }
        if (!z2) {
            this.A4 = -1;
        }
        if (tL_forumTopic != null) {
            this.j1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.Q;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (xf9Var = this.h2) != null) {
            xf9Var.H = this;
            xf9Var.h();
        }
        g0(0, z2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.S && !this.I && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.x0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(int i, fi7 fi7Var) {
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = fi7Var.p0;
        TLObject tLObject = fi7Var.n0;
        if (fi7Var.J4()) {
            TL_stories.StoryItem storyItem = fi7Var.k.media.storyItem;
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
        TLRPC.PhotoSize T = ok4.T(arrayList);
        if (T == null) {
            T = ok4.y(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize y = ok4.y(arrayList, cn.b1(false), false, null, true);
        TLRPC.PhotoSize photoSize = T != y ? y : null;
        if (photoSize == null || !ix3.q(this.I0).d(fi7Var)) {
            photoSize = T;
        }
        if (T != null) {
            this.V1 = this.V1 || fi7.X4(fi7Var.k) || fi7Var.s4();
            int i2 = this.U1;
            if (i2 < 3) {
                this.U1 = i2 + 1;
                this.Z1[i] = (fi7.X4(fi7Var.k) || fi7Var.s4()) && !fi7Var.C2();
                this.a2[i] = fi7Var.C2();
                int i3 = (fi7Var.D != 1 || photoSize == null) ? 0 : photoSize.size;
                String str = fi7Var.C2() ? "5_5_b" : "20_20";
                ImageReceiver[] imageReceiverArr = this.Y1;
                imageReceiverArr[i].Y(xz5.f(photoSize, tLObject), str, xz5.f(T, tLObject), str, null, i3, null, fi7Var, 0);
                imageReceiverArr[i].p0(cn.M(fi7Var.s4() ? 18.0f : 2.0f));
                this.b0 = false;
            }
        }
    }

    public final void f0() {
        xf9 xf9Var = this.h2;
        if (xf9Var != null) {
            if (this.S) {
                xf9Var.K = cn.M(24.0f);
                this.h2.L = cn.M(24.0f);
                this.h2.M = 0.0f;
            } else {
                ul3 ul3Var = this.x0;
                RectF rectF = ul3Var.F;
                RectF rectF2 = ul3Var.F;
                xf9Var.K = rectF.centerY();
                this.h2.L = rectF2.centerX();
                this.h2.M = rectF2.width() / 2.0f;
                if (!pq7.v1(this.I0).R1().h.isEmpty()) {
                    this.h2.M -= cn.O(3.5f);
                }
                xf9 xf9Var2 = this.h2;
                this.b2.p();
                xf9Var2.getClass();
            }
            xf9 xf9Var3 = this.h2;
            if (xf9Var3.E || xf9Var3.I == null) {
                return;
            }
            AnimatorSet animatorSet = xf9Var3.B;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                xf9Var3.B.cancel();
            }
            xf9Var3.E = true;
            xf9Var3.F = true;
            xf9Var3.D = 0.0f;
            xf9Var3.I.getTranslationY();
            Typeface typeface = cn.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new vf9(xf9Var3, (byte) 3));
            ofFloat.setInterpolator(m93.h);
            ofFloat.setDuration(250L);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new vf9(xf9Var3, (byte) 4));
            m93 m93Var = m93.j;
            ofFloat2.setInterpolator(m93Var);
            ofFloat2.setDuration(150L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new vf9(xf9Var3, (byte) 5));
            ofFloat3.setInterpolator(m93Var);
            ofFloat3.setDuration(135L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            xf9Var3.B = animatorSet2;
            animatorSet2.addListener(new j59((Object) xf9Var3, (byte) 5));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3);
            animatorSet3.setStartDelay(180L);
            xf9Var3.B.playTogether(ofFloat, animatorSet3);
            xf9Var3.B.start();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:252:0x0526, code lost:
    
        if (hh2.A(r6, r5, 24) != false) goto L276;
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
    public final boolean g0(int i, boolean z) {
        boolean z2;
        int i2;
        le0 le0Var;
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
        fi7 fi7Var;
        float f;
        boolean z9;
        int M;
        TLRPC.User user;
        TLRPC.Chat chat;
        int i8;
        ValueAnimator valueAnimator;
        int i9;
        String str;
        TLRPC.Chat N0;
        fi7 fi7Var2;
        ArrayList v3;
        fi7 fi7Var3;
        boolean z10;
        fi7 fi7Var4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        HashMap hashMap;
        fi7 fi7Var5;
        boolean z11;
        long j2;
        boolean z12;
        int i16;
        vp7 vp7Var;
        int i17;
        vp7 vp7Var2;
        dm3 dm3Var;
        vp7 vp7Var3;
        String str2;
        fi7 fi7Var6;
        int i18;
        fi7 fi7Var7;
        ImageReceiver imageReceiver3;
        boolean U = U();
        boolean z13 = false;
        this.o0 = 0;
        xl3 xl3Var = this.J0;
        ImageReceiver imageReceiver4 = this.b2;
        le0 le0Var2 = this.d2;
        int i19 = this.I0;
        if (xl3Var != null) {
            this.U0 = xl3Var.h;
            byte b = xl3Var.d;
            this.a1 = b != 0;
            this.V0 = b;
            this.D3 = xl3Var.e;
            this.c1 = xl3Var.f;
            this.g1 = false;
            this.h1 = false;
            le0Var2.j(xl3Var.c, xl3Var.a, null, null);
            if (this.I) {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.d0(null, "50_50", this.J, null, 0L);
            } else {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.d0(null, "50_50", le0Var2, null, 0L);
            }
            int i20 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.Y1;
                if (i20 >= imageReceiverArr.length) {
                    break;
                }
                imageReceiverArr[i20].f0(null);
                i20++;
            }
            this.y = false;
            this.H = false;
            imageReceiver3.p0(cn.M(26.0f));
            this.e1 = false;
            i5 = i19;
            z3 = U;
            z7 = false;
            z8 = false;
            f = 0.0f;
        } else {
            ImageReceiver imageReceiver5 = imageReceiver4;
            int i21 = this.V0;
            boolean z14 = this.Y0 != 0;
            boolean z15 = this.W0;
            this.g1 = false;
            this.h1 = false;
            this.K4 = -1;
            boolean z16 = this.Q0;
            int[] iArr = qjc.w;
            if (z16) {
                boolean z17 = true;
                le0Var = le0Var2;
                i3 = 2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) pq7.v1(i19).W.f(this.K0);
                if (dialog != null) {
                    this.K4 = dialog.read_outbox_max_id;
                    this.o0 = dialog.ttl_period;
                    if (i == 0) {
                        this.k1 = pq7.v1(i19).A0.f(dialog.id) != null;
                        ArrayList arrayList = (ArrayList) pq7.v1(i19).X.f(dialog.id);
                        this.j1 = arrayList;
                        fi7 fi7Var8 = (arrayList == null || arrayList.size() <= 0) ? null : (fi7) this.j1.get(0);
                        this.i1 = fi7Var8;
                        this.a1 = fi7Var8 != null && fi7Var8.R4();
                        TLRPC.Chat N02 = pq7.v1(i19).N0(Long.valueOf(-dialog.id));
                        if (N02 == null || !(N02.forum || (N02.monoforum && hh2.A(i19, N02, 24)))) {
                            i2 = i19;
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                this.V0 = et7.a0(i2).P;
                                this.X0 = 0;
                                this.Y0 = 0;
                                this.Z0 = 0;
                            } else {
                                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                                    imageReceiver5 = imageReceiver5;
                                    on6 R0 = pq7.v1(i2).R0(-dialog.id);
                                    this.V0 = R0.a;
                                    this.X0 = R0.b;
                                    this.Y0 = R0.c;
                                    this.Z0 = R0.d;
                                    this.h1 = R0.e;
                                } else {
                                    imageReceiver5 = imageReceiver5;
                                    this.V0 = dialog.unread_count;
                                    this.X0 = dialog.unread_mentions_count;
                                    this.Y0 = dialog.unread_reactions_count;
                                    this.Z0 = dialog.unread_poll_votes_count;
                                }
                                if (hh2.p0(N02)) {
                                    this.X0 = 0;
                                }
                                this.W0 = dialog.unread_mark;
                                fi7Var6 = this.i1;
                                if (fi7Var6 != null) {
                                    int i22 = fi7Var6.k.edit_date;
                                }
                                this.U0 = dialog.last_message_date;
                                i18 = this.m1;
                                if (i18 != 7 || i18 == 8) {
                                    vp7 vp7Var4 = pq7.v1(i2).Q[this.m1 != 8 ? (char) 1 : (char) 0];
                                    this.D3 = vp7Var4 == null && vp7Var4.j.indexOfKey(dialog.id) >= 0;
                                } else {
                                    this.D3 = this.M0 == 0 && dialog.pinned;
                                }
                                fi7Var7 = this.i1;
                                if (fi7Var7 != null) {
                                    this.b1 = fi7Var7.k.send_state;
                                }
                            }
                        } else {
                            i2 = i19;
                            pq7.v1(i19).m4.i(N02.id);
                            this.V0 = iArr[0];
                            this.X0 = iArr[1];
                            this.Y0 = iArr[2];
                            this.g1 = iArr[3] != 0;
                            this.Z0 = iArr[4];
                        }
                        imageReceiver5 = imageReceiver5;
                        if (hh2.p0(N02)) {
                        }
                        this.W0 = dialog.unread_mark;
                        fi7Var6 = this.i1;
                        if (fi7Var6 != null) {
                        }
                        this.U0 = dialog.last_message_date;
                        i18 = this.m1;
                        if (i18 != 7) {
                        }
                        vp7 vp7Var42 = pq7.v1(i2).Q[this.m1 != 8 ? (char) 1 : (char) 0];
                        this.D3 = vp7Var42 == null && vp7Var42.j.indexOfKey(dialog.id) >= 0;
                        fi7Var7 = this.i1;
                        if (fi7Var7 != null) {
                        }
                    } else {
                        i2 = i19;
                    }
                } else {
                    i2 = i19;
                    this.V0 = 0;
                    this.X0 = 0;
                    this.Y0 = 0;
                    this.Z0 = 0;
                    this.U0 = 0;
                    this.k1 = false;
                }
                z2 = z17;
                if (this.K0 != 0) {
                    int i23 = d4a.V;
                    z2 = z17;
                }
            } else {
                z2 = 1;
                i2 = i19;
                le0Var = le0Var2;
                i3 = 2;
                this.D3 = false;
            }
            TLRPC.TL_forumTopic tL_forumTopic = this.Q;
            if (tL_forumTopic != null) {
                this.V0 = tL_forumTopic.unread_count;
                this.X0 = tL_forumTopic.unread_mentions_count;
                this.Y0 = tL_forumTopic.unread_reactions_count;
                this.Z0 = tL_forumTopic.unread_poll_votes_count;
            }
            if (this.m1 == i3) {
                this.D3 = false;
            }
            omd omdVar = this.w0;
            if (omdVar != null) {
                boolean isEmpty = ((ArrayList) omdVar.d).isEmpty();
                omd omdVar2 = this.w0;
                int i24 = this.m1;
                i4 = i21;
                long j3 = this.K0;
                cm3 cm3Var = (cm3) omdVar2.b;
                ArrayList arrayList2 = (ArrayList) omdVar2.c;
                ArrayList arrayList3 = (ArrayList) omdVar2.d;
                z4 = false;
                k5 a = k5.a(i2);
                pq7 v1 = pq7.v1(i2);
                imageReceiver = imageReceiver5;
                vp7[] vp7VarArr = v1.Q;
                if (v1.s4 && hwc.h(a.a).p()) {
                    ArrayList arrayList4 = v1.L0;
                    if (i24 == 7) {
                        vp7Var = vp7VarArr[0];
                        i16 = 8;
                    } else {
                        i16 = 8;
                        vp7Var = i24 == 8 ? vp7VarArr[z2] : null;
                    }
                    arrayList2.clear();
                    z3 = U;
                    if (i24 == 0 || i24 == 7 || i24 == i16) {
                        int i25 = 0;
                        while (i25 < arrayList4.size()) {
                            vp7 vp7Var5 = (vp7) arrayList4.get(i25);
                            if (vp7Var5 != null) {
                                vp7Var2 = vp7Var;
                                i17 = i25;
                                if (vp7Var5 != vp7Var2 && vp7Var5.m >= 0 && vp7Var5.a(a, j3)) {
                                    arrayList2.add(vp7Var5);
                                }
                            } else {
                                i17 = i25;
                                vp7Var2 = vp7Var;
                            }
                            i25 = i17 + 1;
                            vp7Var = vp7Var2;
                        }
                    }
                    int i26 = 0;
                    z12 = false;
                    while (i26 < arrayList3.size()) {
                        dm3 dm3Var2 = (dm3) arrayList3.get(i26);
                        int i27 = 0;
                        while (true) {
                            if (i27 >= arrayList2.size()) {
                                vp7Var3 = null;
                                break;
                            }
                            if (((vp7) arrayList2.get(i27)).a == dm3Var2.a) {
                                vp7Var3 = (vp7) arrayList2.get(i27);
                                break;
                            }
                            i27++;
                        }
                        if (vp7Var3 == null) {
                            arrayList3.remove(i26);
                            i26--;
                        } else {
                            if (vp7Var3.m != dm3Var2.b || ((str2 = vp7Var3.b) != null && dm3Var2.c != null && str2.length() != dm3Var2.c.i().length())) {
                                arrayList3.set(i26, dm3.b(cm3Var, vp7Var3));
                            }
                            i26++;
                        }
                        z12 = z2;
                        i26++;
                    }
                    for (int i28 = 0; i28 < arrayList2.size(); i28++) {
                        vp7 vp7Var6 = (vp7) arrayList2.get(i28);
                        int i29 = 0;
                        while (true) {
                            if (i29 >= arrayList3.size()) {
                                dm3Var = null;
                                break;
                            }
                            if (((dm3) arrayList3.get(i29)).a == vp7Var6.a) {
                                dm3Var = (dm3) arrayList3.get(i29);
                                break;
                            }
                            i29++;
                        }
                        if (dm3Var == null) {
                            arrayList3.add(i28, dm3.b(cm3Var, vp7Var6));
                            z12 = z2;
                        }
                    }
                    arrayList2.clear();
                } else {
                    z3 = U;
                    boolean isEmpty2 = arrayList3.isEmpty();
                    arrayList3.clear();
                    z12 = !isEmpty2;
                }
                if (z12) {
                    z5 = isEmpty != ((ArrayList) this.w0.d).isEmpty() ? z2 : false;
                    z7 = z5;
                    z6 = z2;
                    if (i == 0) {
                        TLRPC.User user2 = this.i2;
                        if (user2 != null && !pq7.N2(user2) && !this.i2.bot && (i & 4) != 0) {
                            this.i2 = pq7.v1(i2).a2(Long.valueOf(this.i2.id));
                            if (this.E0 != V()) {
                                z6 = z2;
                            }
                        }
                        int i30 = pq7.A5;
                        if ((524288 & i) != 0) {
                            TLRPC.User user3 = this.i2;
                            pn pnVar = this.q4;
                            if (user3 != null) {
                                TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(this.i2.id));
                                this.i2 = a2;
                                if (a2 == null || km3.f(a2.emoji_status) == 0) {
                                    this.G2 = true;
                                    pnVar.g(d29.d().e, z);
                                    pnVar.m(z4, z);
                                } else {
                                    this.G2 = z2;
                                    pnVar.j(km3.f(this.i2.emoji_status), z);
                                    pnVar.m(km3.A(this.i2.emoji_status), z);
                                }
                                j2 = km3.c(this.i2);
                                z11 = true;
                            } else {
                                z11 = z6;
                                j2 = 0;
                            }
                            if (this.j2 != null) {
                                TLRPC.Chat N03 = pq7.v1(i2).N0(Long.valueOf(this.j2.id));
                                this.j2 = N03;
                                if (N03 == null || km3.f(N03.emoji_status) == 0) {
                                    this.G2 = true;
                                    pnVar.g(d29.d().e, z);
                                    pnVar.m(false, z);
                                } else {
                                    this.G2 = true;
                                    pnVar.j(km3.f(this.j2.emoji_status), z);
                                    pnVar.m(km3.A(this.j2.emoji_status), z);
                                }
                                j2 = km3.c(this.j2);
                                z11 = true;
                            }
                            z10 = this.n4;
                            pn pnVar2 = this.r4;
                            if (j2 != 0) {
                                z10 = !z10;
                                pnVar2.j(j2, z);
                            } else {
                                pnVar2.g(null, z);
                            }
                            z6 = z11;
                        } else {
                            z10 = false;
                        }
                        if ((this.Q0 || this.S) && (i & 64) != 0) {
                            CharSequence F1 = pq7.v1(i2).F1(this.K0, getTopicId(), true);
                            CharSequence charSequence = this.l2;
                            if (charSequence == null ? F1 != null : !(F1 != null && charSequence.equals(F1))) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (32768 & i) != 0 && (fi7Var5 = this.i1) != null && fi7Var5.v != this.l1) {
                            z10 = true;
                        }
                        if (!z10 && (i & TLObject.FLAG_13) != 0 && this.j2 != null) {
                            TLRPC.Chat N04 = pq7.v1(i2).N0(Long.valueOf(this.j2.id));
                            if ((N04 != null && N04.call_active && N04.call_not_empty) != this.y2) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (i & 2) != 0) {
                            TLRPC.Chat chat2 = this.j2;
                            if (chat2 == null) {
                                i5 = i2;
                            } else if (chat2.monoforum) {
                                i5 = i2;
                            }
                            bm3 bm3Var = this.Q4;
                            if (bm3Var != null && (hashMap = bm3Var.f) != null && !hashMap.isEmpty()) {
                                for (Map.Entry entry : bm3Var.f.entrySet()) {
                                    ((af0) entry.getValue()).c(((Long) entry.getKey()).longValue());
                                }
                            }
                            z10 = true;
                            if (!z10 && (i & 1) != 0 && this.j2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 8) != 0 && this.i2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 16) != 0 && this.i2 == null) {
                                z10 = true;
                            }
                            if (!z10) {
                                fi7 fi7Var9 = this.i1;
                                if (fi7Var9 != null && this.a1 != fi7Var9.R4()) {
                                    this.a1 = this.i1.R4();
                                    z10 = true;
                                }
                                if (this.Q0) {
                                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) pq7.v1(i5).W.f(this.K0);
                                    TLRPC.Chat N05 = dialog2 == null ? null : pq7.v1(i5).N0(Long.valueOf(-dialog2.id));
                                    if (N05 == null || !(N05.forum || (N05.monoforum && hh2.A(i5, N05, 24)))) {
                                        if (dialog2 instanceof TLRPC.TL_dialogFolder) {
                                            i12 = et7.a0(i5).P;
                                            z8 = z5;
                                        } else if (dialog2 instanceof TLRPC.TL_dialogCommunity) {
                                            on6 R02 = pq7.v1(i5).R0(-dialog2.id);
                                            int i31 = R02.a;
                                            int i32 = R02.b;
                                            int i33 = R02.c;
                                            z8 = z5;
                                            int i34 = R02.d;
                                            this.h1 = R02.e;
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
                                        pq7.v1(i5).m4.i(N05.id);
                                        i12 = iArr[0];
                                        i15 = iArr[1];
                                        i14 = iArr[2];
                                        this.g1 = iArr[3] != 0;
                                        i13 = iArr[4];
                                        z8 = z5;
                                    }
                                    if (hh2.p0(N05)) {
                                        i15 = 0;
                                    }
                                    if (dialog2 != null && (this.V0 != i12 || this.W0 != dialog2.unread_mark || this.X0 != i15 || this.Y0 != i14)) {
                                        this.V0 = i12;
                                        this.X0 = i15;
                                        this.W0 = dialog2.unread_mark;
                                        this.Y0 = i14;
                                        this.Z0 = i13;
                                        z10 = true;
                                    }
                                    if (!z10 && (i & TLObject.FLAG_12) != 0 && (fi7Var4 = this.i1) != null) {
                                        i10 = this.b1;
                                        i11 = fi7Var4.k.send_state;
                                        if (i10 != i11) {
                                            this.b1 = i11;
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
                                i10 = this.b1;
                                i11 = fi7Var4.k.send_state;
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
                    this.i2 = null;
                    this.j2 = null;
                    this.k2 = null;
                    if (this.N0 != 0) {
                        pq7 v12 = pq7.v1(i5);
                        ArrayList arrayList5 = (ArrayList) v12.x.f(this.N0);
                        if (arrayList5 != null) {
                            int size = arrayList5.size();
                            for (int i38 = 0; i38 < size; i38++) {
                                ArrayList arrayList6 = (ArrayList) v12.X.f(((TLRPC.Dialog) arrayList5.get(i38)).id);
                                if (arrayList6 != null && !arrayList6.isEmpty()) {
                                    fi7Var3 = (fi7) arrayList6.get(0);
                                    break;
                                }
                            }
                        }
                        fi7Var3 = null;
                        this.i1 = fi7Var3;
                    }
                    i6 = this.M0;
                    if (i6 == 0) {
                        this.c1 = false;
                        this.e1 = false;
                        gq3 gq3Var = this.G4;
                        if (gq3Var == null || (v3 = gq3Var.v3(i5, this.m1, i6, false)) == null || v3.isEmpty()) {
                            fi7Var2 = null;
                        } else {
                            int size2 = v3.size();
                            fi7Var2 = null;
                            for (int i39 = 0; i39 < size2; i39++) {
                                TLRPC.Dialog dialog3 = (TLRPC.Dialog) v3.get(i39);
                                mv6 mv6Var = pq7.v1(i5).X;
                                if (mv6Var != null) {
                                    ArrayList arrayList7 = (ArrayList) mv6Var.f(dialog3.id);
                                    fi7 fi7Var10 = (arrayList7 == null || arrayList7.isEmpty()) ? null : (fi7) arrayList7.get(0);
                                    if (fi7Var10 != null && (fi7Var2 == null || fi7Var10.k.date > fi7Var2.k.date)) {
                                        fi7Var2 = fi7Var10;
                                    }
                                    if (dialog3.pinnedNum == 0 && fi7Var2 != null) {
                                        break;
                                    }
                                }
                            }
                        }
                        this.i1 = fi7Var2;
                        j = fi7Var2 != null ? fi7.E0(fi7Var2.k) : 0L;
                    } else {
                        this.e1 = false;
                        if (this.Q != null) {
                            boolean s2 = pq7.v1(i5).s2(this.K0, 0L, null);
                            boolean s22 = pq7.v1(i5).s2(this.K0, this.Q.id, null);
                            this.d1 = s22;
                            if (s2 == s22) {
                                this.c1 = false;
                                this.e1 = false;
                            } else {
                                this.c1 = s22;
                                this.e1 = !s22;
                            }
                        } else {
                            this.c1 = this.Q0 && pq7.v1(i5).s2(this.K0, (long) getTopicId(), null);
                        }
                        j = this.K0;
                    }
                    if (j != 0) {
                        if (km3.B(j)) {
                            TLRPC.EncryptedChat b1 = pq7.v1(i5).b1(Integer.valueOf((int) (j & 4294967295L)));
                            this.k2 = b1;
                            if (b1 != null) {
                                this.i2 = pq7.v1(i5).a2(Long.valueOf(this.k2.user_id));
                            }
                        } else if (km3.D(j)) {
                            this.i2 = pq7.v1(i5).a2(Long.valueOf(j));
                        } else {
                            TLRPC.Chat N06 = pq7.v1(i5).N0(Long.valueOf(-j));
                            this.j2 = N06;
                            if (!this.Q0 && N06 != null && N06.migrated_to != null && (N0 = pq7.v1(i5).N0(Long.valueOf(this.j2.migrated_to.channel_id))) != null) {
                                this.j2 = N0;
                            }
                        }
                        if (this.x2 && this.i2 != null && this.i1.a4()) {
                            this.i2 = pq7.v1(i5).a2(Long.valueOf(hwc.h(i5).n));
                        }
                    }
                    this.H = this.R0 && hh2.Y(this.j2) && this.Q0;
                    if (this.M0 == 0) {
                        l8c.s1.setCallback(this);
                        le0 le0Var3 = le0Var;
                        i7 = 2;
                        le0Var3.f(2);
                        imageReceiver2 = imageReceiver;
                        imageReceiver2.c0(null, null, le0Var3, null, this.i2, 0);
                    } else {
                        le0 le0Var4 = le0Var;
                        imageReceiver2 = imageReceiver;
                        i7 = 2;
                        if (!this.R || (fi7Var = this.i1) == null) {
                            TLRPC.User user4 = this.i2;
                            if (user4 != null) {
                                le0Var4.q(user4);
                                if (uwc.B(this.i2)) {
                                    le0Var4.f(12);
                                    imageReceiver2.c0(null, null, le0Var4, null, this.i2, 0);
                                } else if (uwc.u(this.i2)) {
                                    le0Var4.f(21);
                                    imageReceiver2.c0(null, null, le0Var4, null, this.i2, 0);
                                } else if (uwc.D(this.i2) && this.u0 && !this.t0) {
                                    le0Var4.f(22);
                                    imageReceiver2.c0(null, null, le0Var4, null, this.i2, 0);
                                } else if (!uwc.D(this.i2) || this.x2 || this.t0) {
                                    imageReceiver2.U(this.i2, le0Var4, null, true, 1, false);
                                } else {
                                    le0Var4.f(1);
                                    imageReceiver2.c0(null, null, le0Var4, null, this.i2, 0);
                                }
                            } else {
                                TLRPC.Chat chat3 = this.j2;
                                if (chat3 != null) {
                                    if (chat3.monoforum) {
                                        px4.o(i5, chat3, le0Var4, imageReceiver2);
                                        le0Var4.p = 1.0f;
                                    } else {
                                        le0Var4.p(chat3);
                                        imageReceiver2.T(chat3, le0Var4, null);
                                    }
                                }
                            }
                        } else {
                            le0Var4.o(fi7Var.f1());
                            imageReceiver2.T(this.i1.f1(), le0Var4, null);
                        }
                    }
                    boolean z18 = z6;
                    if (z && (((i8 = i4) != this.V0 || z15 != this.W0) && (!this.Q0 || System.currentTimeMillis() - this.E4 > 100))) {
                        valueAnimator = this.W3;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float[] fArr = new float[i7];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                        this.W3 = ofFloat;
                        ofFloat.addUpdateListener(new sl3(this, (byte) 0));
                        this.W3.addListener(new vl3(this, (byte) 0));
                        if ((i8 != 0 || this.W0) && (this.W0 || !z15)) {
                            this.W3.setDuration(220L);
                            this.W3.setInterpolator(new OvershootInterpolator());
                        } else {
                            int i40 = this.V0;
                            ValueAnimator valueAnimator2 = this.W3;
                            if (i40 == 0) {
                                valueAnimator2.setDuration(150L);
                                this.W3.setInterpolator(m93.f);
                            } else {
                                valueAnimator2.setDuration(430L);
                                this.W3.setInterpolator(m93.f);
                            }
                        }
                        if (this.J3 || !this.O3 || this.a4 == null) {
                            i9 = i8;
                        } else {
                            String format = String.format("%d", Integer.valueOf(i8));
                            String format2 = String.format("%d", Integer.valueOf(this.V0));
                            if (format.length() == format2.length()) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(format2);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(format2);
                                int i41 = 0;
                                while (i41 < format.length()) {
                                    if (format.charAt(i41) == format2.charAt(i41)) {
                                        int i42 = i41 + 1;
                                        spannableStringBuilder.setSpan(new d33((byte) 1), i41, i42, 0);
                                        str = format2;
                                        spannableStringBuilder2.setSpan(new d33((byte) 1), i41, i42, 0);
                                    } else {
                                        str = format2;
                                        spannableStringBuilder3.setSpan(new d33((byte) 1), i41, i41 + 1, 0);
                                    }
                                    i41++;
                                    format2 = str;
                                }
                                i9 = i8;
                                int max = Math.max(cn.M(8.0f), (int) Math.ceil(l8c.J0.measureText(format)));
                                TextPaint textPaint = l8c.J0;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                this.b4 = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                                this.c4 = new StaticLayout(spannableStringBuilder3, l8c.J0, max, alignment, 1.0f, 0.0f, false);
                                this.d4 = new StaticLayout(spannableStringBuilder2, l8c.J0, max, alignment, 1.0f, 0.0f, false);
                            } else {
                                i9 = i8;
                                this.b4 = this.a4;
                            }
                        }
                        this.S3 = this.R3;
                        this.T3 = this.Q3;
                        this.U3 = this.V0 <= i9;
                        this.W3.start();
                    }
                    this.V3.a(this.Z0 == 0, z);
                    boolean z19 = this.Y0 == 0;
                    if (z || z19 == z14) {
                        f = 0.0f;
                    } else {
                        ValueAnimator valueAnimator3 = this.X3;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        f = 0.0f;
                        this.Z3 = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.X3 = ofFloat2;
                        ofFloat2.addUpdateListener(new sl3(this, (byte) 1));
                        this.X3.addListener(new vl3(this, (byte) 1));
                        ValueAnimator valueAnimator4 = this.X3;
                        if (z19) {
                            valueAnimator4.setDuration(220L);
                            this.X3.setInterpolator(new OvershootInterpolator());
                        } else {
                            valueAnimator4.setDuration(150L);
                            this.X3.setInterpolator(m93.f);
                        }
                        this.X3.start();
                    }
                    z9 = T() && (chat = this.j2) != null && chat.monoforum;
                    this.y = z9;
                    if (!z9) {
                        M = 1;
                    } else if (this.H) {
                        M = cn.M(12.0f);
                    } else {
                        TLRPC.Chat chat4 = this.j2;
                        M = ((chat4 == null || !chat4.forum || this.M0 != 0 || this.R) && (this.u0 || (user = this.i2) == null || !user.self || !pq7.v1(i5).V3)) ? cn.M(28.0f) : cn.M(16.0f);
                    }
                    imageReceiver2.p0(M);
                    z13 = z18;
                }
            } else {
                z3 = U;
                z4 = false;
                i4 = i21;
                imageReceiver = imageReceiver5;
            }
            z5 = z4;
            z6 = z5;
            z7 = z6;
            if (i == 0) {
            }
            this.i2 = null;
            this.j2 = null;
            this.k2 = null;
            if (this.N0 != 0) {
            }
            i6 = this.M0;
            if (i6 == 0) {
            }
            if (j != 0) {
            }
            this.H = this.R0 && hh2.Y(this.j2) && this.Q0;
            if (this.M0 == 0) {
            }
            boolean z182 = z6;
            if (z) {
                valueAnimator = this.W3;
                if (valueAnimator != null) {
                }
                float[] fArr2 = new float[i7];
                // fill-array-data instruction
                fArr2[0] = 0.0f;
                fArr2[1] = 1.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr2);
                this.W3 = ofFloat3;
                ofFloat3.addUpdateListener(new sl3(this, (byte) 0));
                this.W3.addListener(new vl3(this, (byte) 0));
                if (i8 != 0) {
                }
                this.W3.setDuration(220L);
                this.W3.setInterpolator(new OvershootInterpolator());
                if (this.J3) {
                }
                i9 = i8;
                this.S3 = this.R3;
                this.T3 = this.Q3;
                this.U3 = this.V0 <= i9;
                this.W3.start();
            }
            this.V3.a(this.Z0 == 0, z);
            if (this.Y0 == 0) {
            }
            if (z) {
            }
            f = 0.0f;
            if (T()) {
            }
            this.y = z9;
            if (!z9) {
            }
            imageReceiver2.p0(M);
            z13 = z182;
        }
        if (!this.S && (getMeasuredWidth() != 0 || getMeasuredHeight() != 0)) {
            z8 = true;
        }
        if (!z13) {
            int i43 = this.x0.y;
            kqb.r(pq7.v1(i5).R1(), getDialogId());
        }
        if (!z) {
            this.f1 = (this.c1 || this.e1) ? 1.0f : f;
            ValueAnimator valueAnimator5 = this.W3;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
        }
        invalidate();
        if (U() != z3) {
            z7 = true;
        }
        if (z8) {
            if (this.z3) {
                v();
            } else {
                this.D0 = true;
            }
        }
        i0(z);
        return z7;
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
        return this.D3 || this.E3;
    }

    public fi7 getMessage() {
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
        TLRPC.Chat N0;
        TLRPC.User user;
        String str;
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        String str2;
        fi7 fi7Var;
        TLRPC.Message message2;
        TLRPC.User a2;
        fi7 fi7Var2;
        TLRPC.Message message3;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Message message4;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        TLRPC.MessageFwdHeader messageFwdHeader4;
        fi7 fi7Var3 = this.i1;
        if (fi7Var3 != null) {
            long d1 = fi7Var3.d1();
            int i = this.I0;
            long e = hwc.h(i).e();
            if (!this.u0 && this.K0 == e) {
                long W1 = this.i1.W1();
                if (W1 != e) {
                    if (W1 != 2666000) {
                        TLRPC.Message message5 = this.i1.k;
                        if (message5 != null && (messageFwdHeader4 = message5.fwd_from) != null) {
                            long n = km3.n(messageFwdHeader4.saved_from_id);
                            if (n == 0) {
                                n = km3.n(this.i1.k.fwd_from.from_id);
                            }
                            if (n > 0) {
                            }
                        }
                        d1 = W1;
                    }
                }
            }
            if (this.u0 && (message4 = this.i1.k) != null && (messageFwdHeader3 = message4.fwd_from) != null) {
                d1 = km3.n(messageFwdHeader3.saved_from_id);
                if (d1 == 0) {
                    d1 = km3.n(this.i1.k.fwd_from.from_id);
                }
            }
            if (km3.D(d1)) {
                user = pq7.v1(i).a2(Long.valueOf(d1));
                N0 = null;
            } else {
                N0 = pq7.v1(i).N0(Long.valueOf(-d1));
                user = null;
            }
            long j = this.K0;
            if (j != e) {
                if (j == 489000 && (fi7Var2 = this.i1) != null && (message3 = fi7Var2.k) != null && (messageFwdHeader2 = message3.fwd_from) != null) {
                    String str3 = messageFwdHeader2.from_name;
                    if (str3 != null) {
                        return cn.V(str3);
                    }
                    long n2 = km3.n(messageFwdHeader2.from_id);
                    if (km3.D(n2)) {
                        return uwc.r(pq7.v1(i).a2(Long.valueOf(n2)));
                    }
                    TLRPC.Chat N02 = pq7.v1(i).N0(Long.valueOf(-n2));
                    return N02 == null ? "" : N02.title;
                }
                if (this.i1.a4() && user != null) {
                    return xo6.M0(2131750384, null);
                }
                if (!this.u0 && (fi7Var = this.i1) != null && (message2 = fi7Var.k) != null && (message2.from_id instanceof TLRPC.TL_peerUser) && (a2 = pq7.v1(i).a2(Long.valueOf(this.i1.k.from_id.user_id))) != null) {
                    return cn.V(uwc.k(a2, true).replace("\n", ""));
                }
                fi7 fi7Var4 = this.i1;
                return (fi7Var4 == null || (message = fi7Var4.k) == null || (messageFwdHeader = message.fwd_from) == null || (str2 = messageFwdHeader.from_name) == null) ? user != null ? (this.u2 || yxa.l1) ? uwc.z(user) ? xo6.M0(2131748967, null) : cn.V(j03.m(0, user.first_name, user.last_name).replace("\n", "")) : cn.V(uwc.k(user, true).replace("\n", "")) : (N0 == null || (str = N0.title) == null) ? "DELETED" : cn.V(str.replace("\n", "")) : cn.V(str2);
            }
            if (user != null) {
                return cn.V(uwc.k(user, true).replace("\n", ""));
            }
            if (N0 != null) {
                return cn.V(N0.title.replace("\n", ""));
            }
        }
        return null;
    }

    public long getStarsPrice() {
        return this.s2;
    }

    @Override // android.view.View
    public float getTranslationX() {
        return this.z1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        if (ix3.q(r33.I0).c(1, r4.size) == false) goto L44;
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
    public final void h0() {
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
        fi7 fi7Var = this.i1;
        if (fi7Var != null) {
            String H1 = pq7.v1(fi7Var.K1).H1(this.i1.k.restriction_reason);
            fi7 fi7Var2 = this.i1;
            TLRPC.PhotoSize photoSize4 = null;
            int i3 = 3;
            boolean z3 = false;
            if (fi7Var2 != null && (message = fi7Var2.k) != null) {
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                    this.U1 = 0;
                    this.V1 = false;
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < tL_messageMediaPaidMedia.extended_media.size() && this.U1 < i3) {
                        TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i4);
                        boolean z4 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
                        boolean[] zArr = this.a2;
                        boolean[] zArr2 = this.Z1;
                        ImageReceiver[] imageReceiverArr = this.Y1;
                        if (z4) {
                            i = i5 + 1;
                            TLRPC.PhotoSize photoSize5 = ((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb;
                            if (i5 < i3 && photoSize5 != null) {
                                this.V1 = z3;
                                int i6 = this.U1;
                                if (i6 < i3) {
                                    this.U1 = i6 + 1;
                                    zArr2[i5] = z3;
                                    zArr[i5] = true;
                                    imageReceiverArr[i5].Y(xz5.f(photoSize5, this.i1.k), "2_2_b", null, null, null, 0L, null, this.i1, 0);
                                    imageReceiverArr[i5].p0(cn.M(2.0f));
                                    this.b0 = z3;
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
                                boolean W4 = fi7.W4(messageMedia2.document);
                                ?? r82 = messageMedia2.document;
                                z = W4;
                                r14 = r82.thumbs;
                                photoSize = r82;
                                T = ok4.T(r14);
                                if (T == null) {
                                    T = ok4.y(r14, 40, z3, photoSize4, z3);
                                }
                                photoSize2 = T;
                                y = ok4.y(r14, cn.b1(z3), z3, photoSize4, true);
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
                                    this.V1 = (this.V1 || z) ? true : z2;
                                    int i7 = this.U1;
                                    if (i7 < 3) {
                                        this.U1 = i7 + 1;
                                        zArr2[i2] = z;
                                        zArr[i2] = z2;
                                        imageReceiverArr[i2].Y(xz5.f(y, photoSize), "20_20", xz5.f(photoSize2, photoSize), "20_20", null, (long) ((z || y == null) ? z2 : y.size), null, this.i1, 0);
                                        imageReceiverArr[i2].p0(cn.M(2.0f));
                                        this.b0 = z2;
                                    }
                                }
                            } else {
                                TLRPC.PhotoSize photoSize6 = photoSize4;
                                r14 = photoSize6;
                                photoSize3 = photoSize6;
                            }
                            z = z3;
                            photoSize = photoSize3;
                            T = ok4.T(r14);
                            if (T == null) {
                            }
                            photoSize2 = T;
                            y = ok4.y(r14, cn.b1(z3), z3, photoSize4, true);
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
            ArrayList arrayList = this.j1;
            if (arrayList != null && arrayList.size() > 1 && TextUtils.isEmpty(H1) && this.M0 == 0 && this.k2 == null) {
                this.U1 = 0;
                this.V1 = false;
                Collections.sort(this.j1, Comparator$-CC.comparingInt(new jo((byte) 3)));
                for (int i8 = 0; i8 < Math.min(3, this.j1.size()); i8++) {
                    fi7 fi7Var3 = (fi7) this.j1.get(i8);
                    if (fi7Var3 != null && !fi7Var3.A5() && (fi7.d4(fi7Var3.k) || fi7Var3.X3() || fi7.X4(fi7Var3.k) || fi7Var3.s4() || fi7Var3.J4())) {
                        String str = fi7Var3.l5() ? fi7Var3.k.media.webpage.type : null;
                        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                            e0(i8, fi7Var3);
                        }
                    }
                }
                return;
            }
            fi7 fi7Var4 = this.i1;
            if (fi7Var4 == null || this.M0 != 0) {
                return;
            }
            this.U1 = 0;
            this.V1 = false;
            if (fi7Var4.A5()) {
                return;
            }
            if (fi7.d4(this.i1.k) || this.i1.X3() || fi7.X4(this.i1.k) || this.i1.s4() || this.i1.J4()) {
                String str2 = this.i1.l5() ? this.i1.k.media.webpage.type : null;
                if ("app".equals(str2) || "profile".equals(str2) || "article".equals(str2)) {
                    return;
                }
                if (str2 == null || !str2.startsWith("telegram_")) {
                    e0(0, this.i1);
                }
            }
        }
    }

    public final void i0(boolean z) {
        TL_account.RequirementToContact S2 = (this.c5 == null || this.i2 == null) ? null : pq7.v1(this.I0).S2(this.i2.id);
        boolean z2 = S2 instanceof TL_account.requirementToContactPremium;
        if (this.q2 == z2 && this.s2 == km3.j(S2)) {
            return;
        }
        this.q2 = z2;
        this.s2 = km3.j(S2);
        if (!z) {
            this.p2.g(this.q2, true);
            this.r2.g(this.s2 > 0, true);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate() {
        if (lwb.A1) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable == this.B1 || drawable == l8c.s1) {
            invalidate(drawable.getBounds());
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void j0() {
        if (this.U1 > 0) {
            StaticLayout staticLayout = U() ? this.k3 : this.h3;
            int i = U() ? this.f3 : this.e3;
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        am3[] am3VarArr = (am3[]) ((Spanned) text).getSpans(0, text.length(), am3.class);
                        boolean[] zArr = this.X1;
                        if (am3VarArr == null || am3VarArr.length <= 0) {
                            for (int i2 = 0; i2 < 3; i2++) {
                                zArr[i2] = false;
                            }
                            return;
                        }
                        int spanStart = ((Spanned) text).getSpanStart(am3VarArr[0]);
                        if (spanStart < 0) {
                            spanStart = 0;
                        }
                        int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                        if (ceil != 0 && !this.A0 && !this.B0) {
                            ceil += cn.M(3.0f);
                        }
                        for (int i3 = 0; i3 < this.U1; i3++) {
                            this.Y1[i3].O0 = i + ceil + cn.M((this.O4 + 2) * i3);
                            zArr[i3] = true;
                        }
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b2.H();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].H();
            i++;
        }
        Y();
        this.p3 = co.update(0, this, this.p3, this.h3);
        this.q3 = co.update(0, this, this.q3, this.v3);
        this.r3 = co.update(0, this, this.r3, this.k3);
        this.s3 = co.update(0, this, this.s3, this.C2);
        pn pnVar = this.q4;
        if (pnVar != null) {
            pnVar.a();
        }
        pn pnVar2 = this.r4;
        if (pnVar2 != null) {
            pnVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A1 = false;
        this.D1 = false;
        this.E1 = 0.0f;
        this.z3 = false;
        this.A3 = (getIsPinned() && this.B3) ? 1.0f : 0.0f;
        this.b2.J();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].J();
            i++;
        }
        vj9 vj9Var = this.B1;
        if (vj9Var != null) {
            vj9Var.stop();
            this.B1.P(true, 0.0f);
            this.B1.setCallback(null);
            this.B1 = null;
            this.C1 = false;
        }
        oq3 oq3Var = this.v4;
        if (oq3Var != null) {
            oq3Var.d.remove(Long.valueOf(this.K0));
        }
        pn pnVar = this.q4;
        if (pnVar != null) {
            pnVar.b();
        }
        pn pnVar2 = this.r4;
        if (pnVar2 != null) {
            pnVar2.b();
        }
        co.release(this, this.p3);
        co.release(this, this.q3);
        co.release(this, this.r3);
        co.release(this, this.s3);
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
        vj9 vj9Var;
        String str;
        vj9 vj9Var2;
        int i2;
        int i3;
        float f2;
        int i4;
        h8c h8cVar;
        boolean z2;
        wb wbVar;
        wl3 wl3Var;
        String str2;
        float f3;
        int i5;
        String str3;
        float f4;
        wl3 wl3Var2;
        float f5;
        wl3 wl3Var3;
        String str4;
        int ceil;
        int i6;
        StaticLayout staticLayout;
        float f6;
        boolean z3;
        vj9 vj9Var3;
        float f7;
        float f8;
        h8c h8cVar2;
        float f9;
        cm3 cm3Var;
        int i7;
        h8c h8cVar3;
        wl3 wl3Var4;
        wb wbVar2;
        ?? r12;
        float f10;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        ImageReceiver imageReceiver;
        boolean z6;
        ul3 ul3Var;
        cm3 cm3Var2;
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
        un0 un0Var;
        TLRPC.TL_forumTopic tL_forumTopic2;
        xf9 xf9Var;
        zl3 zl3Var;
        float f13;
        float f14;
        int i11;
        int i12;
        float f15;
        int i13;
        boolean z10;
        zl3 zl3Var2;
        int i14;
        RectF rectF;
        h8c h8cVar4;
        zl3 zl3Var3;
        float f16;
        boolean z11;
        byte b;
        cm3 cm3Var3;
        boolean z12;
        float f17;
        omd omdVar;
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
        slb s0;
        float z17;
        int i18;
        xl3 xl3Var;
        gq3 gq3Var;
        yo3 yo3Var;
        TLRPC.TL_forumTopic tL_forumTopic3;
        xf9 xf9Var2;
        TLRPC.TL_forumTopic tL_forumTopic4;
        Canvas canvas3 = canvas;
        if ((this.K0 == 0 && this.J0 == null) || !this.C0) {
            return;
        }
        boolean z18 = this.f;
        wb wbVar3 = this.p4;
        if (z18 && ((this.M0 != 0 || (this.S && (tL_forumTopic4 = this.Q) != null && tL_forumTopic4.id == 1)) && (xf9Var2 = this.h2) != null && xf9Var2.C == 0.0f && this.z1 == 0.0f)) {
            canvas3.save();
            canvas3.translate(0.0f, (-this.H3) - this.h);
            canvas3.clipRect(0.0f, (1.0f - this.h2.J) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            this.h2.c(canvas3, false);
            canvas3.restore();
            wbVar3.setVisibility(4);
            return;
        }
        boolean z19 = z18 && (this.M0 != 0 || (this.S && (tL_forumTopic3 = this.Q) != null && tL_forumTopic3.id == 1)) && this.h2 != null && this.z1 == 0.0f && (gq3Var = this.G4) != null && gq3Var.F3() && ((yo3Var = gq3Var.K3) == null || !yo3Var.c());
        xf9 xf9Var3 = this.h2;
        float f20 = xf9Var3 != null ? xf9Var3.J : 1.0f;
        if (z19) {
            canvas3.save();
            canvas3.clipRect(0.0f, (1.0f - f20) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.w1 != 0.0f && Build.VERSION.SDK_INT != 24) {
            canvas3.save();
            canvas3.clipRect(0.0f, this.x1 * this.w1, getMeasuredWidth(), getMeasuredHeight() - ((int) (this.y1 * this.w1)));
        }
        float f21 = this.z1;
        wl3 wl3Var5 = this.g2;
        h8c h8cVar5 = this.M4;
        if (f21 == 0.0f && this.r1 == 0.0f) {
            vj9 vj9Var4 = this.B1;
            if (vj9Var4 != null) {
                vj9Var4.stop();
                this.B1.P(true, 0.0f);
                this.B1.setCallback(null);
                this.B1 = null;
                this.C1 = false;
            }
            f = 1.0f;
            h8cVar = h8cVar5;
            z2 = z18;
            wbVar = wbVar3;
            f6 = 2.0f;
            wl3Var3 = wl3Var5;
        } else {
            canvas3.save();
            canvas3.translate(0.0f, -this.H3);
            if (this.O1) {
                u0 = l8c.u0(this.P1, h8cVar5);
                u02 = l8c.u0(this.Q1, h8cVar5);
                String str5 = this.R1;
                f = 1.0f;
                i = this.S1;
                L0 = xo6.M0(i, str5);
                z = false;
                vj9Var = this.T1;
                this.B1 = vj9Var;
            } else {
                f = 1.0f;
                z = false;
                if (this.M0 != 0) {
                    if (this.p1) {
                        u0 = l8c.u0(l8c.X8, h8cVar5);
                        u02 = l8c.u0(l8c.W8, h8cVar5);
                        i = 2131743329;
                        L0 = xo6.L0(2131743329);
                        vj9Var = l8c.w1;
                        this.B1 = vj9Var;
                    } else {
                        u0 = l8c.u0(l8c.W8, h8cVar5);
                        u02 = l8c.u0(l8c.X8, h8cVar5);
                        i = 2131748955;
                        L0 = xo6.L0(2131748955);
                        vj9Var = l8c.v1;
                        this.B1 = vj9Var;
                    }
                } else if (this.S2) {
                    u0 = l8c.u0(l8c.W8, h8cVar5);
                    u02 = l8c.u0(l8c.X8, h8cVar5);
                    i = 2131746160;
                    L0 = xo6.L0(2131746160);
                    vj9Var = l8c.x1;
                    this.B1 = vj9Var;
                } else if (this.n1 == 0) {
                    u0 = l8c.u0(l8c.W8, h8cVar5);
                    u02 = l8c.u0(l8c.X8, h8cVar5);
                    if (hh2.Y(this.j2)) {
                        String L02 = xo6.L0(2131743750);
                        u0 = l8c.u0(l8c.S5, h8cVar5);
                        vj9 vj9Var5 = l8c.I1;
                        this.B1 = vj9Var5;
                        str = L02;
                        vj9Var2 = vj9Var5;
                        i2 = 2131743750;
                        i3 = u0;
                        if (this.w || (vj9Var3 = this.r) == null) {
                            this.r = vj9Var2;
                            this.s = i2;
                        } else {
                            this.B1 = vj9Var3;
                            i2 = this.s;
                        }
                        if (!this.C1 && Math.abs(this.z1) > cn.M(43.0f)) {
                            this.C1 = true;
                            this.B1.P(true, 0.0f);
                            this.B1.setCallback(this);
                            this.B1.start();
                        }
                        float measuredWidth = getMeasuredWidth() + this.z1;
                        if (this.E1 >= f) {
                            l8c.s0.setColor(u0);
                            h8cVar = h8cVar5;
                            z2 = z18;
                            wbVar = wbVar3;
                            wl3Var = wl3Var5;
                            str2 = "Arrow";
                            f2 = 0.0f;
                            f3 = measuredWidth;
                            i4 = i2;
                            canvas3.drawRect(measuredWidth - cn.M(8.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight(), l8c.s0);
                            if (this.E1 == 0.0f) {
                                if (l8c.y1) {
                                    l8c.t1.M(l8c.F0(l8c.W8), str2);
                                    l8c.y1 = z;
                                }
                                if (l8c.z1) {
                                    vj9 vj9Var6 = l8c.x1;
                                    vj9Var6.d0 = true;
                                    int i19 = l8c.W8;
                                    vj9Var6.M(l8c.F0(i19), "Line 1");
                                    l8c.x1.M(l8c.F0(i19), "Line 2");
                                    l8c.x1.M(l8c.F0(i19), "Line 3");
                                    l8c.x1.j();
                                    l8c.z1 = z;
                                }
                            }
                        } else {
                            f2 = 0.0f;
                            i4 = i2;
                            h8cVar = h8cVar5;
                            z2 = z18;
                            wbVar = wbVar3;
                            wl3Var = wl3Var5;
                            str2 = "Arrow";
                            f3 = measuredWidth;
                        }
                        int measuredWidth2 = (getMeasuredWidth() - cn.M(43.0f)) - (this.B1.getIntrinsicWidth() / 2);
                        int E = j19.E(52.0f, getMeasuredHeight(), 2);
                        int intrinsicWidth = (this.B1.getIntrinsicWidth() / 2) + measuredWidth2;
                        int intrinsicHeight = (this.B1.getIntrinsicHeight() / 2) + E;
                        if (this.E1 <= f2) {
                            canvas3.save();
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            canvas3.clipRect(f3 - cn.M(8.0f), f2, getMeasuredWidth(), getMeasuredHeight());
                            l8c.s0.setColor(i3);
                            wl3Var2 = wl3Var;
                            canvas3.drawCircle(intrinsicWidth, intrinsicHeight, cn.G.getInterpolation(this.E1) * ((float) Math.sqrt(((intrinsicHeight - getMeasuredHeight()) * (intrinsicHeight - getMeasuredHeight())) + (intrinsicWidth * intrinsicWidth))), l8c.s0);
                            canvas3.restore();
                            if (l8c.y1) {
                                z3 = true;
                            } else {
                                l8c.t1.M(l8c.F0(l8c.X8), str2);
                                z3 = true;
                                l8c.y1 = true;
                            }
                            if (!l8c.z1) {
                                vj9 vj9Var7 = l8c.x1;
                                vj9Var7.d0 = z3;
                                int i20 = l8c.X8;
                                vj9Var7.M(l8c.F0(i20), "Line 1");
                                l8c.x1.M(l8c.F0(i20), "Line 2");
                                l8c.x1.M(l8c.F0(i20), "Line 3");
                                l8c.x1.j();
                                l8c.z1 = true;
                            }
                        } else {
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            wl3Var2 = wl3Var;
                        }
                        canvas3.save();
                        canvas3.translate(measuredWidth2, E);
                        f5 = this.F1;
                        if (f5 != 0.0f || f5 == f) {
                            wl3Var3 = wl3Var2;
                        } else {
                            wl3Var3 = wl3Var2;
                            float interpolation = wl3Var3.getInterpolation(f5) + f;
                            canvas3.scale(interpolation, interpolation, this.B1.getIntrinsicWidth() / 2, this.B1.getIntrinsicHeight() / 2);
                        }
                        boolean z20 = z;
                        di0.o(z20 ? 1 : 0, z20 ? 1 : 0, this.B1);
                        this.B1.draw(canvas3);
                        canvas3.restore();
                        canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        str4 = str3;
                        ceil = (int) Math.ceil(l8c.J0.measureText(str4));
                        i6 = i5;
                        if (this.I4 == i6 || this.J4 != getMeasuredWidth()) {
                            this.I4 = i6;
                            this.J4 = getMeasuredWidth();
                            TextPaint textPaint = l8c.K0;
                            int min = Math.min(cn.M(80.0f), ceil);
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            staticLayout = new StaticLayout(str4, textPaint, min, alignment, 1.0f, 0.0f, false);
                            this.H4 = staticLayout;
                            if (staticLayout.getLineCount() > 1) {
                                this.H4 = new StaticLayout(str4, l8c.L0, Math.min(cn.M(82.0f), ceil), alignment, 1.0f, 0.0f, false);
                            }
                        }
                        if (this.H4 == null) {
                            canvas3.save();
                            f6 = 2.0f;
                            canvas3.translate((getMeasuredWidth() - cn.M(43.0f)) - (this.H4.getWidth() / 2.0f), cn.M(36.0f) + E + (this.H4.getLineCount() > 1 ? -cn.M(4.0f) : 0.0f));
                            this.H4.draw(canvas3);
                            canvas3.restore();
                        } else {
                            f6 = 2.0f;
                        }
                        canvas3.restore();
                    } else {
                        int i21 = this.I0;
                        if (yxa.m(i21) == 3) {
                            if (this.c1) {
                                i = 2131743749;
                                L0 = xo6.L0(2131743749);
                                vj9Var = l8c.G1;
                                this.B1 = vj9Var;
                            } else {
                                i = 2131743767;
                                L0 = xo6.L0(2131743767);
                                vj9Var = l8c.F1;
                                this.B1 = vj9Var;
                            }
                        } else if (yxa.m(i21) == 4) {
                            i = 2131743770;
                            L0 = xo6.L0(2131743770);
                            u0 = l8c.u0(l8c.S5, h8cVar5);
                            vj9Var = l8c.H1;
                            this.B1 = vj9Var;
                        } else if (yxa.m(i21) == 1) {
                            if (this.V0 > 0 || this.W0) {
                                i = 2131743769;
                                L0 = xo6.L0(2131743769);
                                vj9Var = l8c.J1;
                                this.B1 = vj9Var;
                            } else {
                                i = 2131743768;
                                L0 = xo6.L0(2131743768);
                                vj9Var = l8c.K1;
                                this.B1 = vj9Var;
                            }
                        } else if (yxa.m(i21) != 0) {
                            i = 2131754125;
                            L0 = xo6.L0(2131754125);
                            vj9Var = l8c.t1;
                            this.B1 = vj9Var;
                        } else if (getIsPinned()) {
                            i = 2131743748;
                            L0 = xo6.L0(2131743748);
                            vj9Var = l8c.M1;
                            this.B1 = vj9Var;
                        } else {
                            i = 2131743766;
                            L0 = xo6.L0(2131743766);
                            vj9Var = l8c.L1;
                            this.B1 = vj9Var;
                        }
                    }
                } else {
                    u0 = l8c.u0(l8c.X8, h8cVar5);
                    u02 = l8c.u0(l8c.W8, h8cVar5);
                    i = 2131743361;
                    L0 = xo6.L0(2131743361);
                    vj9Var = l8c.u1;
                    this.B1 = vj9Var;
                }
            }
            int i22 = i;
            i3 = u02;
            i2 = i22;
            vj9 vj9Var8 = vj9Var;
            str = L0;
            vj9Var2 = vj9Var8;
            if (this.w) {
            }
            this.r = vj9Var2;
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
            int measuredWidth22 = (getMeasuredWidth() - cn.M(43.0f)) - (this.B1.getIntrinsicWidth() / 2);
            int E2 = j19.E(52.0f, getMeasuredHeight(), 2);
            int intrinsicWidth2 = (this.B1.getIntrinsicWidth() / 2) + measuredWidth22;
            int intrinsicHeight2 = (this.B1.getIntrinsicHeight() / 2) + E2;
            if (this.E1 <= f2) {
            }
            canvas3.save();
            canvas3.translate(measuredWidth22, E2);
            f5 = this.F1;
            if (f5 != 0.0f) {
            }
            wl3Var3 = wl3Var2;
            boolean z202 = z;
            di0.o(z202 ? 1 : 0, z202 ? 1 : 0, this.B1);
            this.B1.draw(canvas3);
            canvas3.restore();
            canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            str4 = str3;
            ceil = (int) Math.ceil(l8c.J0.measureText(str4));
            i6 = i5;
            if (this.I4 == i6) {
            }
            this.I4 = i6;
            this.J4 = getMeasuredWidth();
            TextPaint textPaint2 = l8c.K0;
            int min2 = Math.min(cn.M(80.0f), ceil);
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
            staticLayout = new StaticLayout(str4, textPaint2, min2, alignment2, 1.0f, 0.0f, false);
            this.H4 = staticLayout;
            if (staticLayout.getLineCount() > 1) {
            }
            if (this.H4 == null) {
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
        float M2 = cn.M(8.0f) * this.r1;
        boolean z21 = this.t4;
        RectF rectF2 = this.u4;
        if (z21) {
            f8 = 0.0f;
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), cn.Y1(this.l0, getMeasuredHeight(), getCollapsedHeight()));
            rectF2.offset(0.0f, (-this.H3) + this.F0);
            canvas3.drawRoundRect(rectF2, M2, M2, l8c.r0);
        } else {
            f8 = 0.0f;
        }
        canvas3.save();
        canvas3.translate(f8, (-this.h) * this.l0);
        if (this.M0 == 0 || (yxa.m1 && this.G1 == f8)) {
            h8cVar2 = h8cVar;
            if (getIsPinned() || this.C3) {
                l8c.s0.setColor(l8c.u0(l8c.m9, h8cVar2));
                l8c.s0.setAlpha((int) ((1.0f - this.l0) * r3.getAlpha()));
            }
        } else {
            h8cVar2 = h8cVar;
            float f22 = f;
            l8c.s0.setColor(cn.U0(this.G1, f22, 0, l8c.u0(l8c.m9, h8cVar2)));
            l8c.s0.setAlpha((int) ((f22 - this.l0) * r3.getAlpha()));
        }
        canvas3.restore();
        zl3 zl3Var4 = this.L4;
        zl3Var4.b();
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
                if (yxa.o() >= 2) {
                    zl3Var = zl3Var4;
                    f14 = 1.0f;
                    f13 = f6;
                    i12 = -1;
                    i23 = canvas3.saveLayerAlpha(dg9.d(1.0f, i24, cn.M(8.0f), cn.M(d4a.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.l0) * 255.0f), 31);
                    i11 = 1;
                } else {
                    zl3Var = zl3Var4;
                    f13 = f6;
                    i12 = -1;
                    f14 = 1.0f;
                    int save = canvas3.save();
                    i11 = 1;
                    canvas3.clipRect(dg9.d(1.0f, i24, cn.M(8.0f), cn.M(d4a.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    i23 = save;
                }
                canvas3.translate((-(getMeasuredWidth() - cn.M(74.0f))) * 0.7f * this.l0, 0.0f);
                f7 += (-(getMeasuredWidth() - cn.M(74.0f))) * 0.7f * this.l0;
            } else {
                zl3Var = zl3Var4;
                f13 = f6;
                f14 = 1.0f;
                i11 = 1;
                i12 = -1;
            }
            float f24 = f7;
            if (this.z1 != 0.0f || this.r1 != 0.0f) {
                canvas3.save();
                l8c.s0.setColor(l8c.u0(l8c.X5, h8cVar2));
                rectF2.set(getMeasuredWidth() - cn.M(64.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF2.offset(0.0f, -this.H3);
                canvas3.drawRoundRect(rectF2, M2, M2, l8c.s0);
                if (this.t4) {
                    canvas3.drawRoundRect(rectF2, M2, M2, l8c.r0);
                }
                if (this.M0 != 0 && (!yxa.m1 || this.G1 != 0.0f)) {
                    l8c.s0.setColor(cn.U0(this.G1, f14, 0, l8c.u0(l8c.m9, h8cVar2)));
                    l8c.s0.setAlpha((int) ((f14 - this.l0) * r0.getAlpha()));
                } else if (getIsPinned() || this.C3) {
                    l8c.s0.setColor(l8c.u0(l8c.m9, h8cVar2));
                    l8c.s0.setAlpha((int) ((f14 - this.l0) * r0.getAlpha()));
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
            if (this.J2) {
                di0.o(this.M2, this.N2, l8c.X0);
                l8c.X0.draw(canvas3);
            }
            boolean z22 = this.u2;
            int M3 = cn.M((z22 || yxa.l1) ? 10.0f : 14.0f);
            if (((!z22 && !yxa.l1) || U()) && P()) {
                M3 -= cn.M(U() ? 8.0f : 9.0f);
            }
            if (this.C2 != null) {
                if (!this.G2 || this.D2) {
                    f15 = 24.0f;
                    i13 = i23;
                } else {
                    if (this.F2 && this.H2 == null) {
                        Paint paint = new Paint();
                        this.H2 = paint;
                        paint.setShader(new LinearGradient(0.0f, 0.0f, cn.M(24.0f), 0.0f, new int[]{i12, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.H2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    } else if (this.I2 == null) {
                        Paint paint2 = new Paint();
                        this.I2 = paint2;
                        paint2.setShader(new LinearGradient(0.0f, 0.0f, cn.M(24.0f), 0.0f, new int[]{0, i12}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.I2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    f15 = 24.0f;
                    i13 = i23;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), j38.d4, 31);
                    int i25 = this.A2;
                    canvas3.clipRect(i25, 0, this.B2 + i25, getMeasuredHeight());
                }
                if (this.M0 != 0) {
                    TextPaint textPaint3 = l8c.y0[this.H0 ? 1 : 0];
                    int u03 = l8c.u0(l8c.S8, h8cVar2);
                    textPaint3.linkColor = u03;
                    textPaint3.setColor(u03);
                } else if (this.k2 != null || ((xl3Var = this.J0) != null && xl3Var.g == 2)) {
                    TextPaint textPaint4 = l8c.y0[this.H0 ? 1 : 0];
                    int u04 = l8c.u0(l8c.T8, h8cVar2);
                    textPaint4.linkColor = u04;
                    textPaint4.setColor(u04);
                } else {
                    TextPaint textPaint5 = l8c.y0[this.H0 ? 1 : 0];
                    int u05 = l8c.u0(l8c.R8, h8cVar2);
                    textPaint5.linkColor = u05;
                    textPaint5.setColor(u05);
                }
                canvas3.save();
                canvas3.translate(this.A2 + this.E2, M3);
                this.C2.draw(canvas3);
                StaticLayout staticLayout4 = this.C2;
                z10 = z22;
                zl3Var2 = zl3Var;
                i14 = i11;
                co.drawAnimatedEmojis(canvas3, staticLayout4, this.s3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, N(0, staticLayout4.getPaint().getColor()));
                canvas3.restore();
                if (this.G2 && !this.D2) {
                    canvas3.save();
                    boolean z23 = this.F2;
                    int i26 = this.A2;
                    if (z23) {
                        canvas3.translate(i26, 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, cn.M(f15), getMeasuredHeight(), this.H2);
                    } else {
                        canvas3.translate((i26 + this.B2) - cn.M(f15), 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, cn.M(f15), getMeasuredHeight(), this.I2);
                    }
                    canvas3.restore();
                    canvas3.restore();
                }
            } else {
                f15 = 24.0f;
                i13 = i23;
                z10 = z22;
                zl3Var2 = zl3Var;
                i14 = i11;
            }
            if (this.Q2 != null && this.M0 == 0) {
                canvas3.save();
                canvas3.translate(this.O2, this.P2);
                TextPaint timeTextPaint = getTimeTextPaint();
                if (getIsPinned()) {
                    canvas3.translate(cn.M(20.0f), 0.0f);
                    float height = (this.Q2.getHeight() / f13) - cn.M(8.5f);
                    float f29 = -cn.M(20.0f);
                    float M4 = cn.M(6.0f) + this.Q2.getWidth();
                    Drawable drawable = (!this.J3 || Q()) ? l8c.i1 : l8c.j1;
                    int M5 = (int) (((cn.M(17.0f) - drawable.getIntrinsicHeight()) / f13) + height);
                    int M6 = cn.M(4.0f) + ((int) f29);
                    drawable.setBounds(M6, M5, drawable.getIntrinsicWidth() + M6, drawable.getIntrinsicHeight() + M5);
                    int alpha = timeTextPaint.getAlpha();
                    timeTextPaint.setAlpha(27);
                    canvas3.drawRoundRect(f29, height, M4, height + cn.M(17.0f), cn.M(8.5f), cn.M(8.5f), timeTextPaint);
                    timeTextPaint.setAlpha(alpha);
                    drawable.draw(canvas3);
                }
                int color = this.Q2.getPaint().getColor();
                int color2 = (timeTextPaint != l8c.F0 || h8cVar2 == null) ? timeTextPaint.getColor() : l8c.u0(l8c.k9, h8cVar2);
                int i27 = color != color2 ? i14 : 0;
                if (i27 != 0) {
                    this.Q2.getPaint().setColor(color2);
                }
                this.Q2.draw(canvas3);
                if (i27 != 0) {
                    this.Q2.getPaint().setColor(color);
                }
                canvas3.restore();
            }
            if (I()) {
                l8c.Y0.setBounds(this.R2, ((this.Q2.getHeight() - l8c.Y0.getIntrinsicHeight()) / 2) + this.P2, l8c.Y0.getIntrinsicWidth() + this.R2, l8c.Y0.getIntrinsicHeight() + ((this.Q2.getHeight() - l8c.Y0.getIntrinsicHeight()) / 2) + this.P2);
                l8c.Y0.draw(canvas3);
            }
            if (this.v3 != null && !U()) {
                if (this.M0 != 0) {
                    TextPaint textPaint6 = l8c.D0;
                    int u06 = l8c.u0(l8c.h9, h8cVar2);
                    textPaint6.linkColor = u06;
                    textPaint6.setColor(u06);
                } else if (this.o2 != null) {
                    TextPaint textPaint7 = l8c.D0;
                    int u07 = l8c.u0(l8c.d9, h8cVar2);
                    textPaint7.linkColor = u07;
                    textPaint7.setColor(u07);
                } else {
                    TextPaint textPaint8 = l8c.D0;
                    int u08 = l8c.u0(l8c.g9, h8cVar2);
                    textPaint8.linkColor = u08;
                    textPaint8.setColor(u08);
                }
                canvas3.save();
                canvas3.translate(this.u3, this.t3);
                try {
                    this.v3.draw(canvas3);
                    StaticLayout staticLayout5 = this.v3;
                    co.drawAnimatedEmojis(canvas3, staticLayout5, this.q3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, N(i14, staticLayout5.getPaint().getColor()));
                } catch (Exception e) {
                    tk4.f(e);
                }
                canvas3.restore();
            }
            if (this.h3 != null) {
                if (this.M0 == 0) {
                    TextPaint textPaint9 = l8c.C0[this.H0 ? 1 : 0];
                    int u09 = l8c.u0(l8c.a9, h8cVar2);
                    textPaint9.linkColor = u09;
                    textPaint9.setColor(u09);
                } else if (this.j2 != null) {
                    TextPaint textPaint10 = l8c.C0[this.H0 ? 1 : 0];
                    int u010 = l8c.u0(l8c.f9, h8cVar2);
                    textPaint10.linkColor = u010;
                    textPaint10.setColor(u010);
                } else {
                    TextPaint textPaint11 = l8c.C0[this.H0 ? 1 : 0];
                    int u011 = l8c.u0(l8c.b9, h8cVar2);
                    textPaint11.linkColor = u011;
                    textPaint11.setColor(u011);
                }
                float M7 = cn.M(14.0f);
                zl3 zl3Var5 = zl3Var2;
                boolean z24 = zl3Var5.m;
                int i28 = this.d3;
                float f30 = zl3Var5.l;
                float f31 = z24 ? i28 - (f30 * M7) : i28 + (f30 * M7);
                if (((!z10 && !yxa.l1) || U()) && P()) {
                    f31 -= cn.M(U() ? 10.0f : 11.0f);
                }
                if (zl3Var5.l != 1.0f) {
                    canvas3.save();
                    canvas3.translate(this.e3, f31);
                    int alpha2 = this.h3.getPaint().getAlpha();
                    this.h3.getPaint().setAlpha((int) ((1.0f - zl3Var5.l) * alpha2));
                    ArrayList arrayList = this.m3;
                    if (arrayList.isEmpty()) {
                        f19 = M7;
                        rectF = rectF2;
                        h8cVar4 = h8cVar2;
                        wl3Var4 = wl3Var3;
                        zl3Var3 = zl3Var5;
                        i18 = alpha2;
                        f16 = 1.0f;
                        this.h3.draw(canvas3);
                        StaticLayout staticLayout6 = this.h3;
                        co.drawAnimatedEmojis(canvas3, staticLayout6, this.p3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, N(2, staticLayout6.getPaint().getColor()));
                    } else {
                        try {
                            canvas3.save();
                            y8b.d(canvas3, arrayList);
                            this.h3.draw(canvas3);
                            try {
                                StaticLayout staticLayout7 = this.h3;
                                try {
                                    wl3Var4 = wl3Var3;
                                    i18 = alpha2;
                                    f19 = M7;
                                    h8cVar4 = h8cVar2;
                                    f16 = 1.0f;
                                    rectF = rectF2;
                                    zl3Var3 = zl3Var5;
                                } catch (Exception e2) {
                                    e = e2;
                                    f19 = M7;
                                    rectF = rectF2;
                                    h8cVar4 = h8cVar2;
                                    wl3Var4 = wl3Var3;
                                    zl3Var3 = zl3Var5;
                                    i18 = alpha2;
                                    f16 = 1.0f;
                                    tk4.f(e);
                                    this.h3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z25 = zl3Var3.m;
                                    int i29 = this.d3;
                                    float f32 = zl3Var3.l;
                                    if (!z25) {
                                    }
                                    if (!z10) {
                                        z16 -= cn.M(U() ? 10.0f : 11.0f);
                                        canvas3.translate(this.g3, z16);
                                        staticLayout3 = this.i3;
                                        if (staticLayout3 != null) {
                                            int alpha3 = staticLayout3.getPaint().getAlpha();
                                            this.i3.getPaint().setAlpha((int) (alpha3 * zl3Var3.l));
                                            this.i3.draw(canvas3);
                                            this.i3.getPaint().setAlpha(alpha3);
                                        }
                                        canvas3.restore();
                                        if (this.i3 != null) {
                                            canvas3.save();
                                            s0.b(or2.p(l8c.t0(l8c.j9), (int) (Color.alpha(r4) * zl3Var3.l)));
                                            boolean z26 = zl3Var3.m;
                                            int i30 = this.d3;
                                            float f33 = zl3Var3.l;
                                            if (!z26) {
                                            }
                                            if (!z10) {
                                                z17 -= cn.M(U() ? 10.0f : 11.0f);
                                                if (i17 != 1) {
                                                }
                                                canvas3.translate(this.F4, z17 + (i17 == 1 ? cn.M(f16) : 0));
                                                s0.draw(canvas3);
                                                invalidate();
                                                canvas3.restore();
                                            }
                                            z17 -= cn.M(U() ? 10.0f : 11.0f);
                                            if (i17 != 1) {
                                            }
                                            canvas3.translate(this.F4, z17 + (i17 == 1 ? cn.M(f16) : 0));
                                            s0.draw(canvas3);
                                            invalidate();
                                            canvas3.restore();
                                        }
                                        if (this.k3 != null) {
                                        }
                                        if (this.M0 != 0) {
                                        }
                                        float f34 = 12.5f;
                                        if (cm3Var3.n4) {
                                        }
                                        h8cVar3 = h8cVar4;
                                        if (cm3Var3.e1) {
                                        }
                                        if (cm3Var3.m1 != 2) {
                                        }
                                        i7 = 17;
                                        if (cm3Var3.m4) {
                                        }
                                        z4 = z11 ? 1 : 0;
                                        if (!cm3Var3.B3) {
                                        }
                                        if (!xo6.a0) {
                                        }
                                        l8c.W0.setAlpha((int) (cm3Var3.A3 * 255.0f));
                                        di0.o(cm3Var3.G3, cm3Var3.F3, l8c.W0);
                                        l8c.W0.draw(canvas3);
                                        float f35 = cm3Var3.V3.e;
                                        if (cm3Var3.w3) {
                                        }
                                        cm3Var = cm3Var3;
                                        f10 = f16;
                                        if (cm3Var.K3) {
                                        }
                                        if (cm3Var.U1 > 0) {
                                        }
                                        omdVar = cm3Var.w0;
                                        if (omdVar != null) {
                                        }
                                        i15 = i13;
                                        r12 = z11;
                                        if (i15 != -1) {
                                        }
                                        z5 = cm3Var.e2;
                                        imageReceiver = cm3Var.b2;
                                        if (z5) {
                                        }
                                        z6 = cm3Var.x;
                                        ul3Var = cm3Var.x0;
                                        if (z6) {
                                        }
                                        if (cm3Var.e2) {
                                        }
                                        if (imageReceiver.U0) {
                                        }
                                        if (cm3Var.l0 > 0.0f) {
                                        }
                                        cm3Var2 = cm3Var;
                                        if (cm3Var2.F0 != 0.0f) {
                                        }
                                        if (cm3Var2.z1 != 0.0f) {
                                        }
                                        if (z2) {
                                        }
                                        if (cm3Var2.v2) {
                                        }
                                        f11 = 0.0f;
                                        i10 = 1;
                                        if (cm3Var2.w1 != f11) {
                                        }
                                        canvas2 = canvas;
                                        if (z19) {
                                        }
                                        z7 = cm3Var2.B3;
                                        if (!z7) {
                                        }
                                        float f36 = cm3Var2.A3;
                                        if (z7) {
                                        }
                                    }
                                    z16 -= cn.M(U() ? 10.0f : 11.0f);
                                    canvas3.translate(this.g3, z16);
                                    staticLayout3 = this.i3;
                                    if (staticLayout3 != null) {
                                    }
                                    canvas3.restore();
                                    if (this.i3 != null) {
                                    }
                                    if (this.k3 != null) {
                                    }
                                    if (this.M0 != 0) {
                                    }
                                    float f342 = 12.5f;
                                    if (cm3Var3.n4) {
                                    }
                                    h8cVar3 = h8cVar4;
                                    if (cm3Var3.e1) {
                                    }
                                    if (cm3Var3.m1 != 2) {
                                    }
                                    i7 = 17;
                                    if (cm3Var3.m4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!cm3Var3.B3) {
                                    }
                                    if (!xo6.a0) {
                                    }
                                    l8c.W0.setAlpha((int) (cm3Var3.A3 * 255.0f));
                                    di0.o(cm3Var3.G3, cm3Var3.F3, l8c.W0);
                                    l8c.W0.draw(canvas3);
                                    float f352 = cm3Var3.V3.e;
                                    if (cm3Var3.w3) {
                                    }
                                    cm3Var = cm3Var3;
                                    f10 = f16;
                                    if (cm3Var.K3) {
                                    }
                                    if (cm3Var.U1 > 0) {
                                    }
                                    omdVar = cm3Var.w0;
                                    if (omdVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = cm3Var.e2;
                                    imageReceiver = cm3Var.b2;
                                    if (z5) {
                                    }
                                    z6 = cm3Var.x;
                                    ul3Var = cm3Var.x0;
                                    if (z6) {
                                    }
                                    if (cm3Var.e2) {
                                    }
                                    if (imageReceiver.U0) {
                                    }
                                    if (cm3Var.l0 > 0.0f) {
                                    }
                                    cm3Var2 = cm3Var;
                                    if (cm3Var2.F0 != 0.0f) {
                                    }
                                    if (cm3Var2.z1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (cm3Var2.v2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (cm3Var2.w1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = cm3Var2.B3;
                                    if (!z7) {
                                    }
                                    float f362 = cm3Var2.A3;
                                    if (z7) {
                                    }
                                }
                                try {
                                    co.drawAnimatedEmojis(canvas3, staticLayout7, this.p3, -0.075f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, N(2, staticLayout7.getPaint().getColor()));
                                    canvas3.restore();
                                    for (int i31 = 0; i31 < arrayList.size(); i31++) {
                                        y8b y8bVar = (y8b) arrayList.get(i31);
                                        y8bVar.h(this.h3.getPaint().getColor());
                                        y8bVar.draw(canvas3);
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    tk4.f(e);
                                    this.h3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z252 = zl3Var3.m;
                                    int i292 = this.d3;
                                    float f322 = zl3Var3.l;
                                    if (!z252) {
                                    }
                                    if (!z10) {
                                    }
                                    z16 -= cn.M(U() ? 10.0f : 11.0f);
                                    canvas3.translate(this.g3, z16);
                                    staticLayout3 = this.i3;
                                    if (staticLayout3 != null) {
                                    }
                                    canvas3.restore();
                                    if (this.i3 != null) {
                                    }
                                    if (this.k3 != null) {
                                    }
                                    if (this.M0 != 0) {
                                    }
                                    float f3422 = 12.5f;
                                    if (cm3Var3.n4) {
                                    }
                                    h8cVar3 = h8cVar4;
                                    if (cm3Var3.e1) {
                                    }
                                    if (cm3Var3.m1 != 2) {
                                    }
                                    i7 = 17;
                                    if (cm3Var3.m4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!cm3Var3.B3) {
                                    }
                                    if (!xo6.a0) {
                                    }
                                    l8c.W0.setAlpha((int) (cm3Var3.A3 * 255.0f));
                                    di0.o(cm3Var3.G3, cm3Var3.F3, l8c.W0);
                                    l8c.W0.draw(canvas3);
                                    float f3522 = cm3Var3.V3.e;
                                    if (cm3Var3.w3) {
                                    }
                                    cm3Var = cm3Var3;
                                    f10 = f16;
                                    if (cm3Var.K3) {
                                    }
                                    if (cm3Var.U1 > 0) {
                                    }
                                    omdVar = cm3Var.w0;
                                    if (omdVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = cm3Var.e2;
                                    imageReceiver = cm3Var.b2;
                                    if (z5) {
                                    }
                                    z6 = cm3Var.x;
                                    ul3Var = cm3Var.x0;
                                    if (z6) {
                                    }
                                    if (cm3Var.e2) {
                                    }
                                    if (imageReceiver.U0) {
                                    }
                                    if (cm3Var.l0 > 0.0f) {
                                    }
                                    cm3Var2 = cm3Var;
                                    if (cm3Var2.F0 != 0.0f) {
                                    }
                                    if (cm3Var2.z1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (cm3Var2.v2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (cm3Var2.w1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = cm3Var2.B3;
                                    if (!z7) {
                                    }
                                    float f3622 = cm3Var2.A3;
                                    if (z7) {
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                f19 = M7;
                                rectF = rectF2;
                                h8cVar4 = h8cVar2;
                                wl3Var4 = wl3Var3;
                                zl3Var3 = zl3Var5;
                                i18 = alpha2;
                                f16 = 1.0f;
                                tk4.f(e);
                                this.h3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z2522 = zl3Var3.m;
                                int i2922 = this.d3;
                                float f3222 = zl3Var3.l;
                                if (!z2522) {
                                }
                                if (!z10) {
                                }
                                z16 -= cn.M(U() ? 10.0f : 11.0f);
                                canvas3.translate(this.g3, z16);
                                staticLayout3 = this.i3;
                                if (staticLayout3 != null) {
                                }
                                canvas3.restore();
                                if (this.i3 != null) {
                                }
                                if (this.k3 != null) {
                                }
                                if (this.M0 != 0) {
                                }
                                float f34222 = 12.5f;
                                if (cm3Var3.n4) {
                                }
                                h8cVar3 = h8cVar4;
                                if (cm3Var3.e1) {
                                }
                                if (cm3Var3.m1 != 2) {
                                }
                                i7 = 17;
                                if (cm3Var3.m4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!cm3Var3.B3) {
                                }
                                if (!xo6.a0) {
                                }
                                l8c.W0.setAlpha((int) (cm3Var3.A3 * 255.0f));
                                di0.o(cm3Var3.G3, cm3Var3.F3, l8c.W0);
                                l8c.W0.draw(canvas3);
                                float f35222 = cm3Var3.V3.e;
                                if (cm3Var3.w3) {
                                }
                                cm3Var = cm3Var3;
                                f10 = f16;
                                if (cm3Var.K3) {
                                }
                                if (cm3Var.U1 > 0) {
                                }
                                omdVar = cm3Var.w0;
                                if (omdVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = cm3Var.e2;
                                imageReceiver = cm3Var.b2;
                                if (z5) {
                                }
                                z6 = cm3Var.x;
                                ul3Var = cm3Var.x0;
                                if (z6) {
                                }
                                if (cm3Var.e2) {
                                }
                                if (imageReceiver.U0) {
                                }
                                if (cm3Var.l0 > 0.0f) {
                                }
                                cm3Var2 = cm3Var;
                                if (cm3Var2.F0 != 0.0f) {
                                }
                                if (cm3Var2.z1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (cm3Var2.v2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (cm3Var2.w1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z19) {
                                }
                                z7 = cm3Var2.B3;
                                if (!z7) {
                                }
                                float f36222 = cm3Var2.A3;
                                if (z7) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            f19 = M7;
                        }
                    }
                    this.h3.getPaint().setAlpha(i18);
                    canvas3.restore();
                } else {
                    f19 = M7;
                    rectF = rectF2;
                    h8cVar4 = h8cVar2;
                    wl3Var4 = wl3Var3;
                    zl3Var3 = zl3Var5;
                    f16 = 1.0f;
                }
                canvas3.save();
                boolean z25222 = zl3Var3.m;
                int i29222 = this.d3;
                float f32222 = zl3Var3.l;
                z16 = !z25222 ? rl4.z(f16, f32222, f19, i29222) : dg9.d(f16, f32222, f19, i29222);
                if (((!z10 && !yxa.l1) || U()) && P()) {
                    z16 -= cn.M(U() ? 10.0f : 11.0f);
                }
                canvas3.translate(this.g3, z16);
                staticLayout3 = this.i3;
                if (staticLayout3 != null && zl3Var3.l > 0.0f) {
                    int alpha32 = staticLayout3.getPaint().getAlpha();
                    this.i3.getPaint().setAlpha((int) (alpha32 * zl3Var3.l));
                    this.i3.draw(canvas3);
                    this.i3.getPaint().setAlpha(alpha32);
                }
                canvas3.restore();
                if (this.i3 != null && (((i17 = this.m2) >= 0 || (zl3Var3.l > 0.0f && (i17 = zl3Var3.n) >= 0)) && (s0 = l8c.s0(i17)) != null)) {
                    canvas3.save();
                    s0.b(or2.p(l8c.t0(l8c.j9), (int) (Color.alpha(r4) * zl3Var3.l)));
                    boolean z262 = zl3Var3.m;
                    int i302 = this.d3;
                    float f332 = zl3Var3.l;
                    z17 = !z262 ? rl4.z(f16, f332, f19, i302) : dg9.d(f16, f332, f19, i302);
                    if (((!z10 && !yxa.l1) || U()) && P()) {
                        z17 -= cn.M(U() ? 10.0f : 11.0f);
                    }
                    if (i17 != 1 || i17 == 4) {
                        canvas3.translate(this.F4, z17 + (i17 == 1 ? cn.M(f16) : 0));
                    } else {
                        canvas3.translate(this.F4, ((cn.M(18.0f) - s0.getIntrinsicHeight()) / f13) + z17);
                    }
                    s0.draw(canvas3);
                    invalidate();
                    canvas3.restore();
                }
            } else {
                rectF = rectF2;
                h8cVar4 = h8cVar2;
                wl3Var4 = wl3Var3;
                zl3Var3 = zl3Var2;
                f16 = 1.0f;
            }
            if (this.k3 != null) {
                canvas3.save();
                if (this.e0 == null) {
                    this.e0 = new Paint(1);
                }
                de1 de1Var = this.f0;
                if (de1Var == null) {
                    de1Var = new de1(this);
                    this.f0 = de1Var;
                    z15 = false;
                    final boolean z27 = false ? 1 : 0;
                    de1Var.h = new Runnable(this) { // from class: tl3
                        public final /* synthetic */ cm3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = z27;
                            cm3 cm3Var4 = this.b;
                            switch (b3) {
                                case 0:
                                    yl3 yl3Var = cm3Var4.g0;
                                    if (yl3Var != null) {
                                        yl3Var.o(cm3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    yl3 yl3Var2 = cm3Var4.g0;
                                    if (yl3Var2 != null) {
                                        yl3Var2.v(cm3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    final byte b3 = 1;
                    Runnable runnable = new Runnable(this) { // from class: tl3
                        public final /* synthetic */ cm3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            cm3 cm3Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    yl3 yl3Var = cm3Var4.g0;
                                    if (yl3Var != null) {
                                        yl3Var.o(cm3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    yl3 yl3Var2 = cm3Var4.g0;
                                    if (yl3Var2 != null) {
                                        yl3Var2.v(cm3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    de1Var.l = true;
                    de1Var.j = runnable;
                } else {
                    z15 = false;
                }
                if (this.i0 && this.P4 != 0 && ((i16 = this.m1) == 0 || i16 == 7 || i16 == 8)) {
                    int p = or2.p(this.d0.getColor(), l8c.i1() ? 36 : 26);
                    de1Var.g.setColor(p);
                    l4a l4aVar = de1Var.e;
                    if (l4aVar != null) {
                        l8c.G1(l4aVar, p, true);
                    }
                    de1 de1Var2 = this.f0;
                    de1Var2.i = z15;
                    de1Var2.c = z15 ? 1 : 0;
                    int i32 = this.P4;
                    if (i32 != 0 && i32 > 0) {
                        float f37 = this.d3;
                        if (((!z10 && !yxa.l1) || U()) && P()) {
                            f37 -= cn.M(U() ? 10.0f : 11.0f);
                        }
                        RectF rectF3 = cn.P;
                        float primaryHorizontal = this.h3.getPrimaryHorizontal(z15 ? 1 : 0) + cn.M(f13) + this.e3;
                        float f38 = this.e3;
                        StaticLayout staticLayout8 = this.h3;
                        rectF3.set(primaryHorizontal, f37, (staticLayout8.getPrimaryHorizontal(Math.min(staticLayout8.getText().length(), this.P4)) + f38) - cn.M(3.0f), this.j3 - cn.M(4.0f));
                        rectF3.inset(-cn.M(8.0f), -cn.M(4.0f));
                        if (rectF3.right > rectF3.left) {
                            this.f0.a(rectF3);
                        }
                    }
                    float lineLeft = this.k3.getLineLeft(z15 ? 1 : 0);
                    RectF rectF4 = cn.P;
                    rectF4.set(this.f3 + lineLeft + cn.M(f13), cn.M(f13) + this.j3, this.k3.getLineWidth(z15 ? 1 : 0) + this.f3 + lineLeft + cn.M(12.0f), this.k3.getHeight() + this.j3);
                    rectF4.inset(-cn.M(8.0f), -cn.M(3.0f));
                    this.f0.a(rectF4);
                    de1 de1Var3 = this.f0;
                    de1Var3.c(canvas3, de1Var3.g);
                    l4a l4aVar2 = de1Var3.e;
                    if (l4aVar2 != null) {
                        l4aVar2.draw(canvas3);
                    }
                    l8c.r1.setAlpha(j38.I1);
                    di0.p(l8c.r1, rectF4.right - cn.M(18.0f), ds1.x(rectF4.height(), l8c.r1.getIntrinsicHeight(), f13, rectF4.top));
                    l8c.r1.draw(canvas3);
                }
                canvas3.translate(this.f3, this.j3);
                ArrayList arrayList2 = this.o3;
                if (arrayList2.isEmpty()) {
                    b = 3;
                    this.k3.draw(canvas3);
                    StaticLayout staticLayout9 = this.k3;
                    co.drawAnimatedEmojis(canvas3, staticLayout9, this.r3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, N(3, staticLayout9.getPaint().getColor()));
                } else {
                    try {
                        canvas3.save();
                        y8b.d(canvas3, arrayList2);
                        this.k3.draw(canvas3);
                        staticLayout2 = this.k3;
                        b = 3;
                    } catch (Exception e6) {
                        e = e6;
                        b = 3;
                    }
                    try {
                        co.drawAnimatedEmojis(canvas3, staticLayout2, this.r3, -0.075f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, N(3, staticLayout2.getPaint().getColor()));
                        canvas3.restore();
                        for (int i33 = z15 ? 1 : 0; i33 < arrayList2.size(); i33++) {
                            y8b y8bVar2 = (y8b) arrayList2.get(i33);
                            y8bVar2.h(this.k3.getPaint().getColor());
                            y8bVar2.draw(canvas3);
                        }
                    } catch (Exception e7) {
                        e = e7;
                        tk4.f(e);
                        canvas.restore();
                        z11 = z15;
                        if (this.M0 != 0) {
                        }
                        float f342222 = 12.5f;
                        if (cm3Var3.n4) {
                        }
                        h8cVar3 = h8cVar4;
                        if (cm3Var3.e1) {
                        }
                        if (cm3Var3.m1 != 2) {
                        }
                        i7 = 17;
                        if (cm3Var3.m4) {
                        }
                        z4 = z11 ? 1 : 0;
                        if (!cm3Var3.B3) {
                        }
                        if (!xo6.a0) {
                        }
                        l8c.W0.setAlpha((int) (cm3Var3.A3 * 255.0f));
                        di0.o(cm3Var3.G3, cm3Var3.F3, l8c.W0);
                        l8c.W0.draw(canvas3);
                        float f352222 = cm3Var3.V3.e;
                        if (cm3Var3.w3) {
                        }
                        cm3Var = cm3Var3;
                        f10 = f16;
                        if (cm3Var.K3) {
                        }
                        if (cm3Var.U1 > 0) {
                        }
                        omdVar = cm3Var.w0;
                        if (omdVar != null) {
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                        z5 = cm3Var.e2;
                        imageReceiver = cm3Var.b2;
                        if (z5) {
                        }
                        z6 = cm3Var.x;
                        ul3Var = cm3Var.x0;
                        if (z6) {
                            if (!cm3Var.y) {
                            }
                            if (!cm3Var.R0) {
                                float centerX = ul3Var.F.centerX() + cn.M(20.33f);
                                float centerY = ul3Var.F.centerY() + cn.M(19.0f);
                                un0Var = cm3Var.G0;
                                if (un0Var == null) {
                                }
                                yx3.d(un0Var, centerX, centerY, i7);
                                canvas3.drawCircle(cm3Var.G0.getBounds().exactCenterX(), cm3Var.G0.getBounds().exactCenterY(), cn.M(8.0f), l8c.k0(l8c.u0(l8c.X5, h8cVar3)));
                                cm3Var.G0.draw(canvas3);
                            }
                        }
                        if (cm3Var.e2) {
                        }
                        if (imageReceiver.U0) {
                            i9 = 1;
                        }
                        if (cm3Var.l0 > 0.0f) {
                        }
                        cm3Var2 = cm3Var;
                        if (cm3Var2.F0 != 0.0f) {
                        }
                        if (cm3Var2.z1 != 0.0f) {
                        }
                        if (z2) {
                            canvas3.save();
                            canvas3.translate(0.0f, (-cm3Var2.H3) - (cm3Var2.h * cm3Var2.l0));
                            canvas3.clipRect(0.0f, (f10 - cm3Var2.h2.J) * cm3Var2.getMeasuredHeight(), cm3Var2.getMeasuredWidth(), cm3Var2.getMeasuredHeight());
                            cm3Var2.h2.c(canvas3, r12);
                            canvas3.restore();
                        }
                        if (cm3Var2.v2) {
                        }
                        f11 = 0.0f;
                        i10 = 1;
                        if (cm3Var2.w1 != f11) {
                        }
                        canvas2 = canvas;
                        if (z19) {
                        }
                        z7 = cm3Var2.B3;
                        if (!z7) {
                        }
                        float f362222 = cm3Var2.A3;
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
                int i34 = (this.V2 ? 1 : 0) + (this.T2 ? 2 : z11 ? 1 : 0) + (this.U2 ? 4 : z11 ? 1 : 0);
                int i35 = this.A4;
                if (i35 >= 0 && i35 != i34 && !this.C4) {
                    D(i35, i34);
                }
                boolean z28 = this.C4;
                if (z28) {
                    i34 = this.y4;
                }
                boolean z29 = (i34 & 1) != 0 ? true : z11 ? 1 : 0;
                boolean z30 = (i34 & 2) != 0 ? true : z11 ? 1 : 0;
                boolean z31 = (i34 & 4) != 0 ? true : z11 ? 1 : 0;
                if (z28) {
                    int i36 = this.z4;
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
                        F(canvas, z32, z33, z14, false, f16 - this.B4);
                        F(canvas, z29, z30, z13, false, this.B4);
                    } else {
                        F(canvas, z29, z30, z13, true, this.B4);
                    }
                    cm3Var3 = this;
                    canvas3 = canvas;
                } else {
                    i8 = 4;
                    canvas3 = canvas;
                    F(canvas3, z29, z30, z31, false, 1.0f);
                    cm3Var3 = this;
                }
                cm3Var3.A4 = (cm3Var3.V2 ? 1 : 0) + (cm3Var3.T2 ? 2 : z11 ? 1 : 0) + (cm3Var3.U2 ? i8 : z11 ? 1 : 0);
            } else {
                canvas3 = canvas;
                cm3Var3 = this;
                i8 = 4;
            }
            float f3422222 = 12.5f;
            if (cm3Var3.n4) {
                int M8 = cn.M((z10 || yxa.l1) ? 12.5f : 15.5f);
                if (((!z10 && !yxa.l1) || cm3Var3.U()) && cm3Var3.P()) {
                    M8 -= cn.M(9.0f);
                }
                pn pnVar = cm3Var3.r4;
                if (pnVar != null) {
                    pnVar.setBounds(cm3Var3.A2 - cn.M(19.0f), cn.M(-1.0f) + M8, cm3Var3.A2 - cn.M(2.0f), cn.M(16.0f) + M8);
                    h8cVar3 = h8cVar4;
                    pnVar.k(Integer.valueOf(l8c.u0(l8c.t9, h8cVar3)));
                    pnVar.draw(canvas3);
                    boolean z34 = (!cm3Var3.e1 || cm3Var3.c1 || cm3Var3.T0) ? true : z11 ? 1 : 0;
                    if (cm3Var3.m1 != 2 || ((!z34 && cm3Var3.f1 <= 0.0f) || cm3Var3.m4 || !((b2 = cm3Var3.s4) == 0 || b2 == b))) {
                        i7 = 17;
                    } else {
                        float f39 = cm3Var3.f1;
                        if (z34) {
                            if (f39 != f16) {
                                float f40 = f39 + 0.10666667f;
                                cm3Var3.f1 = f40;
                                if (f40 > f16) {
                                    cm3Var3.f1 = f16;
                                } else {
                                    cm3Var3.invalidate();
                                }
                            }
                        } else if (f39 != 0.0f) {
                            float f41 = f39 - 0.10666667f;
                            cm3Var3.f1 = f41;
                            if (f41 < 0.0f) {
                                cm3Var3.f1 = 0.0f;
                            } else {
                                cm3Var3.invalidate();
                            }
                        }
                        float M9 = ((cm3Var3.o4 || cm3Var3.s4 == b) ? cm3Var3.L2 : cm3Var3.K2) - cn.M((z10 || yxa.l1) ? 0.0f : f16);
                        float M10 = cn.M(yxa.l1 ? 13.5f : 17.5f);
                        if (((!z10 && !yxa.l1) || cm3Var3.U()) && cm3Var3.P()) {
                            M10 -= cn.M(cm3Var3.U() ? 8.0f : 9.0f);
                        }
                        di0.p(l8c.Z0, M9, M10);
                        di0.p(l8c.a1, M9, M10);
                        i7 = 17;
                        yx3.d(l8c.b1, l8c.Z0.getBounds().exactCenterX() + cn.M(2.0f), l8c.Z0.getBounds().exactCenterY(), 17);
                        if (cm3Var3.f1 != f16) {
                            canvas3.save();
                            float f42 = cm3Var3.f1;
                            canvas3.scale(f42, f42, l8c.Z0.getBounds().centerX(), l8c.Z0.getBounds().centerY());
                            if (cm3Var3.T0) {
                                l8c.b1.setAlpha((int) (cm3Var3.f1 * 255.0f));
                                l8c.b1.draw(canvas3);
                                l8c.b1.setAlpha(j38.d4);
                            } else if (cm3Var3.e1) {
                                l8c.a1.setAlpha((int) (cm3Var3.f1 * 255.0f));
                                l8c.a1.draw(canvas3);
                                l8c.a1.setAlpha(j38.d4);
                            } else {
                                l8c.Z0.setAlpha((int) (cm3Var3.f1 * 255.0f));
                                l8c.Z0.draw(canvas3);
                                l8c.Z0.setAlpha(j38.d4);
                            }
                            canvas3.restore();
                        } else if (cm3Var3.T0) {
                            l8c.b1.draw(canvas3);
                        } else if (cm3Var3.e1) {
                            l8c.a1.draw(canvas3);
                        } else {
                            l8c.Z0.draw(canvas3);
                        }
                    }
                    if (cm3Var3.m4) {
                        float M11 = cn.M((z10 || yxa.l1) ? 13.5f : 16.5f);
                        if (((!z10 && !yxa.l1) || cm3Var3.U()) && cm3Var3.P()) {
                            M11 -= cn.M(9.0f);
                        }
                        di0.p(l8c.c1, cm3Var3.K2 - cn.M(f16), M11);
                        di0.p(l8c.g1, cm3Var3.K2 - cn.M(f16), M11);
                        l8c.c1.draw(canvas3);
                        l8c.g1.draw(canvas3);
                        wbVar2 = wbVar;
                    } else if (cm3Var3.o4) {
                        int M12 = cn.M((z10 || yxa.l1) ? 12.5f : 15.5f);
                        if (((!z10 && !yxa.l1) || cm3Var3.U()) && cm3Var3.P()) {
                            M12 -= cn.M(9.0f);
                        }
                        pn pnVar2 = cm3Var3.q4;
                        if (pnVar2 != null) {
                            wbVar2 = wbVar;
                            wbVar2.setTranslationX((f24 + cm3Var3.K2) - cn.M(2.0f));
                            wbVar2.setTranslationY((f9 + M12) - cn.M(4.0f));
                            if (cm3Var3.l0 > 0.0f) {
                                pnVar2.setBounds(cm3Var3.K2 - cn.M(2.0f), M12 - cn.M(4.0f), cn.M(20.0f) + cm3Var3.K2, cn.M(22.0f) + (M12 - cn.M(4.0f)));
                                pnVar2.draw(canvas3);
                                z12 = z11 ? 1 : 0;
                            } else {
                                z12 = true;
                            }
                            pnVar2.k(Integer.valueOf(l8c.u0(l8c.t9, h8cVar3)));
                        } else {
                            wbVar2 = wbVar;
                            Drawable drawable2 = d29.d().e;
                            int M13 = cm3Var3.K2 - cn.M(f16);
                            if (!z10 && !yxa.l1) {
                                f3422222 = 15.5f;
                            }
                            di0.o(M13, cn.M(f3422222), drawable2);
                            drawable2.draw(canvas3);
                            z12 = z11 ? 1 : 0;
                        }
                        z4 = z12;
                        if (!cm3Var3.B3 || cm3Var3.A3 != 0.0f) {
                            if (!xo6.a0) {
                                Paint paintReorderGradient = cm3Var3.getPaintReorderGradient();
                                paintReorderGradient.setAlpha((int) (cm3Var3.A3 * 255.0f));
                                canvas3.save();
                                canvas3.translate(cm3Var3.G3 - cn.M(f15), cm3Var3.F3);
                                float f43 = f15;
                                canvas.drawRect(0.0f, 0.0f, dg9.f(f43, cm3Var3.G3, cm3Var3.getMeasuredWidth()), cn.M(f43), paintReorderGradient);
                                canvas3 = canvas;
                                canvas3.restore();
                            }
                            l8c.W0.setAlpha((int) (cm3Var3.A3 * 255.0f));
                            di0.o(cm3Var3.G3, cm3Var3.F3, l8c.W0);
                            l8c.W0.draw(canvas3);
                        }
                        float f3522222 = cm3Var3.V3.e;
                        if (cm3Var3.w3) {
                            RectF rectF5 = rectF;
                            if (((cm3Var3.J3 || cm3Var3.e4) && cm3Var3.O3) || cm3Var3.Y3 != f16 || cm3Var3.f4 || cm3Var3.Z3 != f16 || cm3Var3.g4 || f3522222 > 0.0f) {
                                boolean Q = cm3Var3.Q();
                                canvas3 = canvas;
                                f10 = f16;
                                H(canvas3, Q, cm3Var3.P3, cm3Var3.Q3, cm3Var3.T3, 1.0f, false);
                                cm3Var = this;
                                if (cm3Var.e4) {
                                    l8c.t0.setAlpha((int) ((f10 - cm3Var.A3) * 255.0f));
                                    if (cm3Var.l4 != null) {
                                        rectF5.set(cm3Var.h4, cm3Var.P3, cn.M(12.666f) + r1 + cm3Var.k4, cn.M(20.666f) + cm3Var.P3);
                                        canvas3.drawRoundRect(rectF5, rectF5.height() / 2.0f, rectF5.height() / 2.0f, (!Q || cm3Var.n1 == 0) ? l8c.t0 : l8c.v0);
                                        l8c.J0.setAlpha((int) ((f10 - cm3Var.A3) * 255.0f));
                                        canvas3.save();
                                        canvas3.translate(cn.M(6.333f) + cm3Var.h4, cn.M(4.0f) + cm3Var.P3);
                                        cm3Var.l4.draw(canvas3);
                                        canvas3.restore();
                                    } else {
                                        Drawable drawable3 = l8c.k1;
                                        drawable3.setAlpha((int) ((f10 - cm3Var.A3) * 255.0f));
                                        yx3.d(drawable3, cn.M(10.333f) + cm3Var.h4, cn.M(10.333f) + cm3Var.P3, i7);
                                        drawable3.draw(canvas3);
                                    }
                                }
                                if (cm3Var.f4 || cm3Var.Z3 != f10) {
                                    f17 = 10.333f;
                                    rectF5.set(cm3Var.i4, cm3Var.P3, cn.M(20.666f) + r1, cn.M(20.666f) + cm3Var.P3);
                                    float f44 = cm3Var.Z3;
                                    if (f44 == f10) {
                                        f44 = f10;
                                    } else if (!cm3Var.f4) {
                                        f44 = f10 - f44;
                                    }
                                    Drawable drawable4 = Q ? l8c.o1 : l8c.l1;
                                    drawable4.setAlpha((int) ((f10 - cm3Var.A3) * 255.0f));
                                    yx3.d(drawable4, cn.M(10.333f) + r1, cn.M(10.333f) + cm3Var.P3, i7);
                                    yx3.b(canvas3, drawable4, f44);
                                } else {
                                    f17 = 10.333f;
                                }
                                if ((cm3Var.g4 || f3522222 > 0.0f) && f3522222 != 0.0f) {
                                    rectF5.set(cm3Var.j4, cm3Var.P3, cn.M(20.666f) + r1, cn.M(20.666f) + cm3Var.P3);
                                    Drawable drawable5 = Q ? l8c.p1 : l8c.m1;
                                    drawable5.setAlpha((int) ((f10 - cm3Var.A3) * 255.0f));
                                    yx3.d(drawable5, cn.M(f17) + r1, cn.M(f17) + cm3Var.P3, i7);
                                    yx3.b(canvas3, drawable5, f3522222);
                                }
                                if (cm3Var.K3) {
                                    if (cm3Var.M3 == null) {
                                        cm3Var.M3 = (LayerDrawable) cm3Var.getContext().getDrawable(R.drawable.dialog_gram_transfer).mutate();
                                    }
                                    int u012 = l8c.u0(cm3Var.Q() ? l8c.P8 : l8c.O8, h8cVar3);
                                    if (cm3Var.N3 != u012) {
                                        Drawable drawable6 = cm3Var.M3.getDrawable(z11 ? 1 : 0);
                                        cm3Var.N3 = u012;
                                        drawable6.setColorFilter(new PorterDuffColorFilter(u012, PorterDuff.Mode.SRC_IN));
                                    }
                                    int M14 = ((cn.M(20.666f) - cn.M(28.0f)) / 2) + cm3Var.P3;
                                    LayerDrawable layerDrawable = cm3Var.M3;
                                    int i37 = cm3Var.L3;
                                    layerDrawable.setBounds(i37, M14, cn.M(28.0f) + i37, cn.M(28.0f) + M14);
                                    cm3Var.M3.setAlpha((int) ((f10 - cm3Var.A3) * 255.0f));
                                    cm3Var.M3.draw(canvas3);
                                }
                                if (cm3Var.U1 > 0) {
                                    float f45 = zl3Var3.l;
                                    if (f45 != f10) {
                                        if (f45 > 0.0f) {
                                            canvas.saveLayerAlpha(0.0f, 0.0f, cm3Var.getWidth(), cm3Var.getHeight(), (int) ((f10 - f45) * 255.0f), 31);
                                            canvas3 = canvas;
                                            if (zl3Var3.m) {
                                                M = -cn.M(14.0f);
                                                f18 = zl3Var3.l;
                                            } else {
                                                M = cn.M(14.0f);
                                                f18 = zl3Var3.l;
                                            }
                                            canvas3.translate(0.0f, M * f18);
                                        }
                                        for (int i38 = z11 ? 1 : 0; i38 < cm3Var.U1; i38++) {
                                            if (cm3Var.X1[i38]) {
                                                if (cm3Var.W1 == null) {
                                                    Paint paint3 = new Paint(1);
                                                    cm3Var.W1 = paint3;
                                                    paint3.setShadowLayer(cn.M(1.34f), 0.0f, cn.M(0.34f), 402653184);
                                                    cm3Var.W1.setColor(z11 ? 1 : 0);
                                                }
                                                RectF rectF6 = cn.P;
                                                ImageReceiver[] imageReceiverArr = cm3Var.Y1;
                                                ImageReceiver imageReceiver2 = imageReceiverArr[i38];
                                                rectF6.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), imageReceiverArr[i38].w());
                                                imageReceiverArr[i38].g(canvas3);
                                                if (cm3Var.a2[i38]) {
                                                    Path path = cm3Var.y0;
                                                    if (path == null) {
                                                        cm3Var.y0 = new Path();
                                                    } else {
                                                        path.rewind();
                                                    }
                                                    Path path2 = cm3Var.y0;
                                                    int[] iArr = imageReceiverArr[i38].a1;
                                                    path2.addRoundRect(rectF6, iArr[z11 ? 1 : 0], iArr[1], Path.Direction.CW);
                                                    canvas3.save();
                                                    canvas3.clipPath(cm3Var.y0);
                                                    y8b y8bVar3 = cm3Var.z0;
                                                    if (y8bVar3 == null) {
                                                        y8bVar3 = new y8b();
                                                        cm3Var.z0 = y8bVar3;
                                                    }
                                                    y8bVar3.h(or2.p(-1, 82));
                                                    y8b y8bVar4 = cm3Var.z0;
                                                    ImageReceiver imageReceiver3 = imageReceiverArr[i38];
                                                    y8bVar4.setBounds((int) imageReceiver3.O0, (int) imageReceiver3.P0, (int) imageReceiver3.v(), (int) imageReceiverArr[i38].w());
                                                    cm3Var.z0.draw(canvas3);
                                                    cm3Var.invalidate();
                                                    canvas3.restore();
                                                }
                                                if (cm3Var.Z1[i38]) {
                                                    di0.o((int) (imageReceiverArr[i38].q() - (l8c.R0.getIntrinsicWidth() / 2)), (int) (imageReceiverArr[i38].r() - (l8c.R0.getIntrinsicHeight() / 2)), l8c.R0);
                                                    l8c.R0.draw(canvas3);
                                                }
                                            }
                                        }
                                        if (zl3Var3.l > 0.0f) {
                                            canvas3.restore();
                                        }
                                    }
                                }
                                omdVar = cm3Var.w0;
                                if (omdVar != null && !omdVar.k()) {
                                    canvas3.save();
                                    canvas3.translate(cm3Var.b3, (cm3Var.getMeasuredHeight() - cn.M(21.66f)) - (cm3Var.v2 ? 1 : 0));
                                    cm3Var.w0.c(canvas3, cm3Var.c3 - cm3Var.b3);
                                    canvas3.restore();
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                    canvas3.restoreToCount(i15);
                                    r12 = z11;
                                }
                            } else {
                                if (cm3Var3.H1) {
                                    canvas3.save();
                                    float a = cm3Var3.I1.a(0.05f);
                                    RectF rectF7 = cm3Var3.K1;
                                    canvas3.scale(a, a, rectF7.centerX(), rectF7.centerY());
                                    cm3Var3.J1.setColor(l8c.u0(l8c.xi, h8cVar3));
                                    canvas3.drawRoundRect(rectF7, rectF7.height() / 2.0f, rectF7.height() / 2.0f, cm3Var3.J1);
                                    z4c z4cVar = cm3Var3.L1;
                                    if (z4cVar != null) {
                                        z4cVar.c(rectF7.left + cn.M(13.0f), rectF7.centerY(), 1.0f, l8c.u0(l8c.Bi, h8cVar3), canvas);
                                    }
                                    canvas.restore();
                                }
                                canvas3 = canvas;
                            }
                        } else {
                            l8c.V0.setAlpha((int) ((f16 - cm3Var3.A3) * 255.0f));
                            RectF rectF8 = rectF;
                            rectF8.set(cm3Var3.y3, cm3Var3.x3, cn.M(20.666f) + r0, cn.M(20.666f) + cm3Var3.x3);
                            float f46 = cn.p * 10.5f;
                            canvas3.drawRoundRect(rectF8, f46, f46, l8c.u0);
                            di0.o(cn.M(4.5f) + cm3Var3.y3, cn.M(5.0f) + cm3Var3.x3, l8c.V0);
                            l8c.V0.draw(canvas3);
                        }
                        cm3Var = cm3Var3;
                        f10 = f16;
                        if (cm3Var.K3) {
                        }
                        if (cm3Var.U1 > 0) {
                        }
                        omdVar = cm3Var.w0;
                        if (omdVar != null) {
                            canvas3.save();
                            canvas3.translate(cm3Var.b3, (cm3Var.getMeasuredHeight() - cn.M(21.66f)) - (cm3Var.v2 ? 1 : 0));
                            cm3Var.w0.c(canvas3, cm3Var.c3 - cm3Var.b3);
                            canvas3.restore();
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                    } else {
                        wbVar2 = wbVar;
                        if (cm3Var3.s4 != 0) {
                            int M15 = cn.M((z10 || yxa.l1) ? 12.0f : 15.0f);
                            if (((!z10 && !yxa.l1) || cm3Var3.U()) && cm3Var3.P()) {
                                M15 -= cn.M(9.0f);
                            }
                            byte b4 = cm3Var3.s4;
                            cca ccaVar = b4 != 1 ? b4 != b ? l8c.e1 : l8c.f1 : l8c.d1;
                            di0.o(cm3Var3.K2, M15, ccaVar);
                            ccaVar.draw(canvas3);
                        }
                    }
                    z4 = z11 ? 1 : 0;
                    if (!cm3Var3.B3) {
                    }
                    if (!xo6.a0) {
                    }
                    l8c.W0.setAlpha((int) (cm3Var3.A3 * 255.0f));
                    di0.o(cm3Var3.G3, cm3Var3.F3, l8c.W0);
                    l8c.W0.draw(canvas3);
                    float f35222222 = cm3Var3.V3.e;
                    if (cm3Var3.w3) {
                    }
                    cm3Var = cm3Var3;
                    f10 = f16;
                    if (cm3Var.K3) {
                    }
                    if (cm3Var.U1 > 0) {
                    }
                    omdVar = cm3Var.w0;
                    if (omdVar != null) {
                    }
                    i15 = i13;
                    r12 = z11;
                    if (i15 != -1) {
                    }
                }
            }
            h8cVar3 = h8cVar4;
            if (cm3Var3.e1) {
            }
            if (cm3Var3.m1 != 2) {
            }
            i7 = 17;
            if (cm3Var3.m4) {
            }
            z4 = z11 ? 1 : 0;
            if (!cm3Var3.B3) {
            }
            if (!xo6.a0) {
            }
            l8c.W0.setAlpha((int) (cm3Var3.A3 * 255.0f));
            di0.o(cm3Var3.G3, cm3Var3.F3, l8c.W0);
            l8c.W0.draw(canvas3);
            float f352222222 = cm3Var3.V3.e;
            if (cm3Var3.w3) {
            }
            cm3Var = cm3Var3;
            f10 = f16;
            if (cm3Var.K3) {
            }
            if (cm3Var.U1 > 0) {
            }
            omdVar = cm3Var.w0;
            if (omdVar != null) {
            }
            i15 = i13;
            r12 = z11;
            if (i15 != -1) {
            }
        } else {
            cm3Var = this;
            i7 = 17;
            h8cVar3 = h8cVar2;
            wl3Var4 = wl3Var3;
            wbVar2 = wbVar;
            r12 = 0;
            f10 = 1.0f;
            i8 = 4;
            z4 = false;
            i9 = 0;
        }
        z5 = cm3Var.e2;
        imageReceiver = cm3Var.b2;
        if (z5) {
            canvas3.save();
            float interpolation2 = wl3Var4.getInterpolation(cm3Var.f2 / 170.0f) + f10;
            canvas3.scale(interpolation2, interpolation2, imageReceiver.q(), imageReceiver.r());
        }
        z6 = cm3Var.x;
        ul3Var = cm3Var.x0;
        if (z6 && (!cm3Var.S || (tL_forumTopic2 = cm3Var.Q) == null || tL_forumTopic2.id != 1 || (xf9Var = cm3Var.h2) == null || !xf9Var.X || xf9Var.Y)) {
            if (!cm3Var.y) {
                zo8 zo8Var = cm3Var.c2;
                if (zo8Var == null) {
                    zo8Var = new zo8();
                    cm3Var.c2 = zo8Var;
                }
                zo8Var.a((int) ul3Var.F.centerX(), (int) ul3Var.F.centerY(), (int) (ul3Var.F.width() / 2.0f));
                canvas3.save();
                canvas3.clipPath(cm3Var.c2);
                imageReceiver.j0(ul3Var.F);
                imageReceiver.g(canvas3);
                canvas3.restore();
            } else if (cm3Var.H) {
                yx3.f(imageReceiver, cn.O(f10) + ul3Var.F.centerX(), ul3Var.F.centerY(), cn.M(48.0f), cn.M(48.0f));
                yx3.a(canvas3, l8c.P0, imageReceiver.q(), imageReceiver.r(), cn.M(48.0f));
                imageReceiver.g(canvas3);
            } else {
                boolean z35 = cm3Var.I;
                ul3Var.r = (z35 || cm3Var.M0 != 0) ? true : r12;
                int i39 = ul3Var.z;
                if (z35) {
                    ul3Var.z = 1;
                }
                kqb.h(cm3Var.K0, canvas3, imageReceiver, ul3Var);
                if (ul3Var.w) {
                    cm3Var.B();
                }
                ul3Var.z = i39;
            }
            if (!cm3Var.R0 && ((((chat = cm3Var.j2) != null && chat.linked_community_id != 0) || ((user = cm3Var.i2) != null && user.linked_community_id != 0)) && !cm3Var.H && cm3Var.Q0 && !cm3Var.R())) {
                float centerX2 = ul3Var.F.centerX() + cn.M(20.33f);
                float centerY2 = ul3Var.F.centerY() + cn.M(19.0f);
                un0Var = cm3Var.G0;
                if (un0Var == null) {
                    un0Var = new un0();
                    cm3Var.G0 = un0Var;
                }
                yx3.d(un0Var, centerX2, centerY2, i7);
                canvas3.drawCircle(cm3Var.G0.getBounds().exactCenterX(), cm3Var.G0.getBounds().exactCenterY(), cn.M(8.0f), l8c.k0(l8c.u0(l8c.X5, h8cVar3)));
                cm3Var.G0.draw(canvas3);
            }
        }
        if (cm3Var.e2) {
            canvas3.restore();
        }
        if (imageReceiver.U0 && E(canvas)) {
            i9 = 1;
        }
        if (cm3Var.l0 > 0.0f || cm3Var.M0 != 0) {
            cm3Var2 = cm3Var;
        } else {
            boolean Q2 = cm3Var.Q();
            RectF rectF9 = ul3Var.F;
            int width = (int) (((rectF9.width() + rectF9.left) - cm3Var.R3) - cn.M(5.0f));
            RectF rectF10 = ul3Var.F;
            H(canvas3, Q2, (int) ((ul3Var.F.height() + imageReceiver.P0) - cn.M(22.0f)), width, (int) (((rectF10.width() + rectF10.left) - cm3Var.S3) - cn.M(5.0f)), cm3Var.l0, true);
            cm3Var2 = this;
        }
        if (cm3Var2.F0 != 0.0f) {
            canvas3.restore();
        }
        if (cm3Var2.z1 != 0.0f) {
            canvas3.restore();
        }
        if (z2 && ((cm3Var2.M0 != 0 || (cm3Var2.S && (tL_forumTopic = cm3Var2.Q) != null && tL_forumTopic.id == 1)) && cm3Var2.z1 == 0.0f && cm3Var2.h2 != null)) {
            canvas3.save();
            canvas3.translate(0.0f, (-cm3Var2.H3) - (cm3Var2.h * cm3Var2.l0));
            canvas3.clipRect(0.0f, (f10 - cm3Var2.h2.J) * cm3Var2.getMeasuredHeight(), cm3Var2.getMeasuredWidth(), cm3Var2.getMeasuredHeight());
            cm3Var2.h2.c(canvas3, r12);
            canvas3.restore();
        }
        if (cm3Var2.v2) {
            int M16 = (cm3Var2.w2 || (cm3Var2.M0 != 0 && cm3Var2.p1)) ? r12 : cn.M(cm3Var2.L);
            if (cm3Var2.l0 != f10) {
                int alpha4 = l8c.h0.getAlpha();
                float f47 = cm3Var2.l0;
                if (f47 != 0.0f) {
                    l8c.h0.setAlpha((int) ((f10 - f47) * alpha4));
                }
                i10 = 1;
                float measuredHeight = (cm3Var2.getMeasuredHeight() - 1) - (cm3Var2.h * cm3Var2.l0);
                if (xo6.a0) {
                    canvas.drawLine(0.0f, measuredHeight, cm3Var2.getMeasuredWidth() - M16, measuredHeight, l8c.h0);
                } else {
                    canvas.drawLine(M16, measuredHeight, cm3Var2.getMeasuredWidth(), measuredHeight, l8c.h0);
                }
                f11 = 0.0f;
                if (cm3Var2.l0 != 0.0f) {
                    l8c.h0.setAlpha(alpha4);
                }
                if (cm3Var2.w1 != f11) {
                    if (Build.VERSION.SDK_INT != 24) {
                        canvas.restore();
                    } else {
                        l8c.s0.setColor(l8c.u0(l8c.X5, h8cVar3));
                        canvas.drawRect(0.0f, 0.0f, cm3Var2.getMeasuredWidth(), cm3Var2.x1 * cm3Var2.w1, l8c.s0);
                        canvas.drawRect(0.0f, cm3Var2.getMeasuredHeight() - ((int) (cm3Var2.y1 * cm3Var2.w1)), cm3Var2.getMeasuredWidth(), cm3Var2.getMeasuredHeight(), l8c.s0);
                        canvas2 = canvas;
                        if (z19) {
                            float f48 = f10 - f20;
                            int measuredHeight2 = (int) (cm3Var2.getMeasuredHeight() * f48);
                            int t0 = l8c.t0(l8c.X5);
                            GradientDrawable gradientDrawable = cm3Var2.R4;
                            if (gradientDrawable == null) {
                                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, null);
                                cm3Var2.R4 = gradientDrawable;
                            }
                            if (cm3Var2.S4 != t0) {
                                cm3Var2.S4 = t0;
                                gradientDrawable.setColors(new int[]{t0, 16777215 & t0});
                            }
                            float a2 = qhf.a((f48 - 0.05f) * 10.0f, 0.0f, f10);
                            cm3Var2.R4.setBounds(r12, measuredHeight2, cm3Var2.getMeasuredWidth(), cn.M(6.0f) + measuredHeight2);
                            cm3Var2.R4.setAlpha((int) (a2 * 255.0f));
                            cm3Var2.R4.draw(canvas2);
                            canvas2.restore();
                        }
                        z7 = cm3Var2.B3;
                        if (!z7 || cm3Var2.A3 != 0.0f) {
                            float f3622222 = cm3Var2.A3;
                            if (z7) {
                                f12 = 0.0f;
                                if (f3622222 > 0.0f) {
                                    float f49 = f3622222 - 0.09411765f;
                                    cm3Var2.A3 = f49;
                                    if (f49 < 0.0f) {
                                        cm3Var2.A3 = 0.0f;
                                    }
                                    i9 = i10;
                                }
                                z8 = cm3Var2.p1;
                                float f50 = cm3Var2.G1;
                                if (!z8) {
                                    if (f50 > f12) {
                                        float f51 = f50 - 0.069565214f;
                                        cm3Var2.G1 = f51;
                                        if (f51 < f12) {
                                            cm3Var2.G1 = f12;
                                            f51 = 0.0f;
                                        }
                                        le0 le0Var = cm3Var2.d2;
                                        if (le0Var.n == 2) {
                                            le0Var.o = m93.h.getInterpolation(f51);
                                        }
                                        i9 = i10;
                                    }
                                    if (cm3Var2.e2) {
                                        float f52 = cm3Var2.f2 + 16.0f;
                                        cm3Var2.f2 = f52;
                                        if (f52 >= 170.0f) {
                                            cm3Var2.f2 = 170.0f;
                                            cm3Var2.e2 = r12;
                                        }
                                        i9 = i10;
                                    }
                                    z9 = cm3Var2.D1;
                                    float f53 = cm3Var2.F1;
                                    if (z9) {
                                        if (f53 == 1.0f) {
                                            cm3Var2.F1 = 0.0f;
                                            i9 = i10;
                                        }
                                        float f54 = cm3Var2.E1;
                                        if (f54 > 0.0f) {
                                            float f55 = f54 - 0.053333335f;
                                            cm3Var2.E1 = f55;
                                            if (f55 < 0.0f) {
                                                cm3Var2.E1 = 0.0f;
                                            }
                                        }
                                        i10 = i9;
                                    } else {
                                        if (f53 < 1.0f) {
                                            float f56 = f53 + 0.09411765f;
                                            cm3Var2.F1 = f56;
                                            if (f56 > 1.0f) {
                                                cm3Var2.F1 = 1.0f;
                                                i9 = i10;
                                            }
                                        }
                                        float f57 = cm3Var2.E1;
                                        if (f57 < 1.0f) {
                                            float f58 = f57 + 0.053333335f;
                                            cm3Var2.E1 = f58;
                                            if (f58 > 1.0f) {
                                                cm3Var2.E1 = 1.0f;
                                            }
                                        }
                                        i10 = i9;
                                    }
                                    wbVar2.setVisibility(!z4 ? r12 : i8);
                                    if (i10 == 0) {
                                        cm3Var2.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                if (f50 < 1.0f) {
                                    float f59 = f50 + 0.069565214f;
                                    cm3Var2.G1 = f59;
                                    if (f59 > 1.0f) {
                                        cm3Var2.G1 = 1.0f;
                                        f59 = 1.0f;
                                    }
                                    le0 le0Var2 = cm3Var2.d2;
                                    if (le0Var2.n == 2) {
                                        le0Var2.o = m93.h.getInterpolation(f59);
                                    }
                                    i9 = i10;
                                }
                                if (cm3Var2.e2) {
                                }
                                z9 = cm3Var2.D1;
                                float f532 = cm3Var2.F1;
                                if (z9) {
                                }
                                wbVar2.setVisibility(!z4 ? r12 : i8);
                                if (i10 == 0) {
                                }
                            } else if (f3622222 < 1.0f) {
                                float f60 = f3622222 + 0.09411765f;
                                cm3Var2.A3 = f60;
                                if (f60 > 1.0f) {
                                    cm3Var2.A3 = 1.0f;
                                }
                                i9 = i10;
                            }
                        }
                        f12 = 0.0f;
                        z8 = cm3Var2.p1;
                        float f502 = cm3Var2.G1;
                        if (!z8) {
                        }
                    }
                }
                canvas2 = canvas;
                if (z19) {
                }
                z7 = cm3Var2.B3;
                if (!z7) {
                }
                float f36222222 = cm3Var2.A3;
                if (z7) {
                }
            }
        }
        f11 = 0.0f;
        i10 = 1;
        if (cm3Var2.w1 != f11) {
        }
        canvas2 = canvas;
        if (z19) {
        }
        z7 = cm3Var2.B3;
        if (!z7) {
        }
        float f362222222 = cm3Var2.A3;
        if (z7) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        xf9 xf9Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (T() && (xf9Var = this.h2) != null && yxa.m1 && xf9Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!T() && this.G4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_chat_preview, xo6.M0(2131754936, null)));
            }
        }
        cb cbVar = this.t2;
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
        wb wbVar = this.p4;
        if (wbVar != null) {
            wbVar.layout(0, 0, cn.M(22.0f), cn.M(22.0f));
        }
        if (this.t2 != null) {
            byte b = this.L;
            boolean z2 = this.u2;
            int M2 = cn.M(b - ((z2 || yxa.l1) ? (byte) 29 : (byte) 27));
            if (this.n0) {
                i5 = cn.M(8.0f);
                M = (getMeasuredHeight() - this.t2.getMeasuredHeight()) >> 1;
            } else {
                if (xo6.a0) {
                    M2 = (i3 - i) - M2;
                }
                int i6 = M2;
                M = cn.M(this.a0 + ((z2 || yxa.l1) ? 6 : 0));
                i5 = i6;
            }
            cb cbVar = this.t2;
            cbVar.layout(i5, M, cbVar.getMeasuredWidth() + i5, this.t2.getMeasuredHeight() + M);
        }
        int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
        if (measuredWidth != this.N4 || this.D0) {
            this.D0 = false;
            this.N4 = measuredWidth;
            try {
                v();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        wb wbVar = this.p4;
        if (wbVar != null) {
            wbVar.measure(View.MeasureSpec.makeMeasureSpec(cn.M(22.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(22.0f), TLObject.FLAG_30));
        }
        cb cbVar = this.t2;
        if (cbVar != null) {
            cbVar.measure(View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30));
        }
        if (this.S) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.u2;
            setMeasuredDimension(size, cn.M(((z || yxa.l1) ? this.N : this.M) + ((!P() || ((z || yxa.l1) && !U())) ? (byte) 0 : U() ? this.P : this.O)) + (this.v2 ? 1 : 0));
            this.T = false;
            if (this.S && !P()) {
                v();
                if (this.U) {
                    this.T = true;
                    v();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), C());
        this.x1 = 0;
        this.y1 = getMeasuredHeight();
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        fi7 captionMessage;
        TLRPC.User a2;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.O0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.M0 == 1) {
            sb.append(xo6.M0(2131754089, null));
            sb.append(". ");
        } else {
            if (this.k2 != null) {
                sb.append(xo6.M0(2131754772, null));
                sb.append(". ");
            }
            if (!this.S || this.Q == null) {
                TLRPC.User user = this.i2;
                if (user != null) {
                    if (uwc.B(user)) {
                        sb.append(xo6.M0(2131745825, null));
                    } else if (uwc.u(this.i2)) {
                        sb.append(xo6.M0(2131754205, null));
                    } else {
                        if (this.i2.bot) {
                            sb.append(xo6.M0(2131753111, null));
                            sb.append(". ");
                        }
                        TLRPC.User user2 = this.i2;
                        if (user2.self) {
                            sb.append(xo6.M0(2131745460, null));
                        } else {
                            sb.append(j03.m(0, user2.first_name, user2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    TLRPC.Chat chat = this.j2;
                    if (chat != null) {
                        if (chat.broadcast) {
                            sb.append(xo6.M0(2131754900, null));
                        } else {
                            sb.append(xo6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.j2.title);
                        sb.append(". ");
                    }
                }
            } else {
                sb.append(xo6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.Q.title);
                sb.append(". ");
            }
        }
        if (this.m4) {
            sb.append(xo6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.c1) {
            sb.append(xo6.M0(2131754824, null));
            sb.append(". ");
        }
        if (V()) {
            sb.append(xo6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.V0;
        if (i > 0) {
            sb.append(xo6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.X0;
        if (i2 > 0) {
            sb.append(xo6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.Y0 > 0) {
            sb.append(xo6.M0(2131754836, null));
            sb.append(". ");
        }
        fi7 fi7Var = this.i1;
        if (fi7Var == null || this.M0 != 0) {
            accessibilityEvent.setContentDescription(sb);
            setContentDescription(sb);
            return;
        }
        int i3 = this.U0;
        if (i3 == 0) {
            i3 = fi7Var.k.date;
        }
        String s = xo6.s(i3, true);
        if (this.i1.Z3()) {
            sb.append(xo6.a0("AccDescrSentDate", null, 2131754760, s));
        } else {
            sb.append(xo6.a0("AccDescrReceivedDate", null, 2131754784, s));
        }
        sb.append(". ");
        if (this.j2 != null && !this.i1.Z3() && this.i1.B3() && this.i1.k.action == null && (a2 = pq7.v1(this.I0).a2(Long.valueOf(this.i1.k.from_id.user_id))) != null) {
            sb.append(j03.m(0, a2.first_name, a2.last_name));
            sb.append(". ");
        }
        if (this.k2 == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.i1.v);
            if (!this.i1.R3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                if (sb2.length() > 0) {
                    sb2.append(". ");
                }
                sb2.append(captionMessage.z);
            }
            StaticLayout staticLayout = this.h3;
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
            yl3 yl3Var = this.g0;
            if (yl3Var == null || yl3Var.l()) {
                if (this.H1) {
                    boolean contains = this.K1.contains(motionEvent.getX(), motionEvent.getY());
                    int action = motionEvent.getAction();
                    v71 v71Var = this.I1;
                    if (action == 0 || motionEvent.getAction() == 2) {
                        v71Var.c(contains);
                    } else {
                        if (v71Var.i && motionEvent.getAction() == 1) {
                            lq3 lq3Var = this.N1;
                            if (lq3Var != null) {
                                lq3Var.a(this.i2);
                            }
                            v71Var.c(false);
                            return true;
                        }
                        if (v71Var.i && motionEvent.getAction() == 3) {
                            v71Var.c(false);
                            return true;
                        }
                    }
                }
                if (this.i0) {
                    de1 de1Var = this.f0;
                    if (de1Var != null) {
                        if (this.k3 != null) {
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
        gq3 gq3Var;
        if (i != R.id.acc_action_chat_preview || (gq3Var = this.G4) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        gq3Var.k5(this);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (getParent() != null && getParent().isLayoutRequested()) {
            getParent().requestLayout();
        }
        super.requestLayout();
    }

    public void setArchivedPullAnimation(xf9 xf9Var) {
        this.h2 = xf9Var;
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
        v();
        requestLayout();
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.L0 = str;
    }

    public void setDialog(xl3 xl3Var) {
        this.J0 = xl3Var;
        this.o1 = 0;
        g0(0, true);
        z();
        y();
        x();
        B();
    }

    public void setDialogCellDelegate(yl3 yl3Var) {
        this.g0 = yl3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.t4 != z) {
            invalidate();
        }
        this.t4 = z;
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
            this.L1 = new z4c(xo6.M0(2131752966, null), 14.0f, cn.o());
        }
        this.H1 = z;
        this.I1.c(false);
    }

    public void setPinForced(boolean z) {
        this.E3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            v();
        }
        invalidate();
    }

    public void setPreloader(oq3 oq3Var) {
        this.v4 = oq3Var;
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
        vj9 vj9Var = this.B1;
        if (vj9Var != null && f == 0.0f) {
            vj9Var.P(true, 0.0f);
            this.C1 = false;
            this.p1 = yxa.m1;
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
            if (z != z2 && this.p1 == yxa.m1) {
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

    public final CharSequence u(CharSequence charSequence) {
        if (this.U1 <= 0) {
            return charSequence;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.insert(0, (CharSequence) " ");
        valueOf.setSpan(new am3(cn.M(((this.O4 + 2) * this.U1) + 3)), 0, 1, 33);
        return valueOf;
    }

    @Override // e8c
    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.K0 == 0 && this.J0 == null) {
                    return;
                }
                g0(0, true);
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
    
        if (fi7.Y2(r51.i1.k.rich_message.blocks.get(0)) != false) goto L785;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1819:0x0b39, code lost:
    
        if (hh2.n0(r51.j2) == false) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1821:0x0b41, code lost:
    
        if (px4.k(r51.i1) != false) goto L576;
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
    
        if (hh2.g(r51.I0, r51.j2) != false) goto L1768;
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
    
        tk4.f(r0);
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
    /* JADX WARN: Type inference failed for: r51v0, types: [android.view.View, cm3] */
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
    public void v() {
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
        TLRPC.Chat N0;
        TLRPC.Chat chat2;
        String str4;
        boolean z6;
        fi7 fi7Var;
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
        fi7 fi7Var2;
        TLRPC.Message message2;
        String str7;
        int i6;
        CharSequence l;
        CharSequence charSequence13;
        CharSequence z1;
        TLRPC.User user;
        fi7 fi7Var3;
        TLRPC.User user2;
        CharSequence charSequence14;
        CharSequence J;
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
        fi7 fi7Var4;
        boolean z7;
        String str14;
        String str15;
        pq7 v1;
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
        fi7 fi7Var5;
        TLRPC.Message message3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fi7 fi7Var6;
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
        omd omdVar;
        float f7;
        boolean z12;
        int max;
        boolean U;
        int M4;
        int i14;
        ImageReceiver[] imageReceiverArr2;
        fi7 fi7Var7;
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
        fi7 fi7Var8;
        omd omdVar2;
        float f8;
        int M5;
        int M6;
        omd omdVar3;
        int M7;
        StaticLayout staticLayout3;
        CharSequence z15;
        boolean z16;
        CharSequence charSequence26;
        String str26;
        SpannableStringBuilder L;
        if (this.m0) {
            return;
        }
        if (this.Q0 && !this.L4.a() && this.M0 == 0 && this.N0 == 0 && this.k2 == null) {
            return;
        }
        if (!this.u2) {
            boolean z17 = yxa.a;
        }
        l8c.y0[0].setTextSize(cn.M(17.0f));
        l8c.z0[0].setTextSize(cn.M(17.0f));
        l8c.C0[0].setTextSize(cn.M(16.0f));
        l8c.E0[0].setTextSize(cn.M(16.0f));
        boolean z18 = true;
        l8c.y0[1].setTextSize(cn.M(16.0f));
        l8c.z0[1].setTextSize(cn.M(16.0f));
        l8c.C0[1].setTextSize(cn.M(15.0f));
        l8c.E0[1].setTextSize(cn.M(15.0f));
        TextPaint textPaint = l8c.C0[1];
        int u0 = l8c.u0(l8c.c9, this.M4);
        textPaint.linkColor = u0;
        textPaint.setColor(u0);
        this.H0 = true;
        this.O4 = (byte) 18;
        this.P0 = 0;
        String str27 = null;
        CharSequence F1 = (U() || !(this.Q0 || this.S)) ? null : pq7.v1(this.I0).F1(this.K0, getTopicId(), true);
        this.d0 = l8c.C0[this.H0 ? 1 : 0];
        this.J2 = false;
        this.m4 = false;
        this.n4 = false;
        this.o4 = false;
        this.A0 = false;
        this.B0 = false;
        this.s4 = (byte) 0;
        this.C3 = false;
        this.U1 = 0;
        this.V1 = false;
        this.G2 = false;
        boolean z19 = (uwc.D(this.i2) || this.x2) ? false : true;
        this.m2 = -1;
        if (!U()) {
            this.k3 = null;
        }
        setOpenBotButton(false);
        if ((this.u2 || yxa.l1) && this.M0 == 0 && !U() && !P()) {
            this.c0 = false;
            i = 2;
        } else {
            this.c0 = true;
            i = 1;
        }
        fi7 fi7Var9 = this.i1;
        if (fi7Var9 != null) {
            fi7Var9.u6(false);
        }
        fi7 fi7Var10 = this.i1;
        CharSequence charSequence27 = fi7Var10 != null ? fi7Var10.v : null;
        if (charSequence27 instanceof Spannable) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence27);
            f2 = 16.0f;
            f = 17.0f;
            for (mtc mtcVar : (mtc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), mtc.class)) {
                spannableStringBuilder.removeSpan(mtcVar);
            }
            for (ltc ltcVar : (ltc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ltc.class)) {
                spannableStringBuilder.removeSpan(ltcVar);
            }
            charSequence27 = spannableStringBuilder;
        } else {
            f = 17.0f;
            f2 = 16.0f;
        }
        this.l1 = charSequence27;
        if (this.I) {
            this.C3 = true;
            z = false;
            z19 = false;
        } else {
            z = true;
        }
        xl3 xl3Var = this.J0;
        boolean z20 = z;
        if (xl3Var != null) {
            if (xl3Var.g == 2) {
                this.J2 = true;
                if (this.u2 || yxa.l1) {
                    this.N2 = cn.M(12.5f);
                    if (xo6.a0) {
                        this.M2 = (getMeasuredWidth() - cn.M(this.L + 6)) - l8c.X0.getIntrinsicWidth();
                        this.A2 = cn.M(22.0f);
                    } else {
                        this.M2 = cn.M(this.L + 6);
                        this.A2 = l8c.X0.getIntrinsicWidth() + cn.M(this.L + 10);
                    }
                } else {
                    this.N2 = cn.M(16.5f);
                    if (xo6.a0) {
                        this.M2 = (getMeasuredWidth() - cn.M(this.L + 4)) - l8c.X0.getIntrinsicWidth();
                        this.A2 = cn.M(18.0f);
                    } else {
                        this.M2 = cn.M(this.L + 4);
                        this.A2 = l8c.X0.getIntrinsicWidth() + cn.M(this.L + 8);
                    }
                }
            } else {
                this.m4 = !this.q1 && xl3Var.i;
                if (this.u2 || yxa.l1) {
                    if (xo6.a0) {
                        this.A2 = cn.M(22.0f);
                    } else {
                        this.A2 = cn.M(this.L + 6);
                    }
                } else if (xo6.a0) {
                    this.A2 = cn.M(18.0f);
                } else {
                    this.A2 = cn.M(this.L + 4);
                }
            }
            xl3 xl3Var2 = this.J0;
            if (xl3Var2.g == 1) {
                L0 = xo6.L0(2131750384);
                xl3 xl3Var3 = this.J0;
                if (xl3Var3.j) {
                    this.d0 = l8c.E0[this.H0 ? 1 : 0];
                    L = L(i, this.i1.v, null);
                    L.setSpan(new fx4(l8c.i9, this.M4), 0, L.length(), 33);
                } else {
                    String str28 = xl3Var3.b;
                    if (str28.length() > 150) {
                        str28 = str28.substring(0, j38.f2);
                    }
                    L = (this.u2 || yxa.l1) ? L(i, str28, L0) : L(i, str28.replace('\n', ' '), L0);
                }
                CharSequence l2 = u24.l(L, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                z16 = false;
                charSequence26 = l2;
            } else {
                String str29 = xl3Var2.b;
                if (xl3Var2.j) {
                    this.d0 = l8c.E0[this.H0 ? 1 : 0];
                }
                z16 = true;
                L0 = null;
                charSequence26 = str29;
            }
            c = '\n';
            str16 = xo6.e1(this.J0.h);
            byte b3 = this.J0.d;
            if (b3 != 0) {
                this.J3 = true;
                str26 = String.format("%d", Integer.valueOf(b3));
            } else {
                this.J3 = false;
                str26 = null;
            }
            xl3 xl3Var4 = this.J0;
            int i16 = xl3Var4.k;
            if (i16 == 2) {
                this.T2 = true;
                this.U2 = true;
                this.V2 = false;
            } else if (i16 == 1) {
                this.T2 = false;
                this.U2 = true;
                this.V2 = false;
            } else {
                this.V2 = false;
                this.T2 = false;
                this.U2 = false;
            }
            this.w3 = false;
            charSequence18 = xl3Var4.a;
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
            if (this.u2 || yxa.l1) {
                if (xo6.a0) {
                    this.A2 = cn.M(22.0f);
                } else {
                    this.A2 = cn.M(this.L + 6);
                }
            } else if (xo6.a0) {
                this.A2 = cn.M(18.0f);
            } else {
                this.A2 = cn.M(this.L + 4);
            }
            TLRPC.EncryptedChat encryptedChat = this.k2;
            int i17 = this.M0;
            if (encryptedChat != null) {
                if (i17 == 0) {
                    this.J2 = true;
                    if (this.u2 || yxa.l1) {
                        this.N2 = cn.M(12.5f);
                        if (xo6.a0) {
                            this.M2 = (getMeasuredWidth() - cn.M(this.L + 6)) - l8c.X0.getIntrinsicWidth();
                            this.A2 = cn.M(22.0f);
                        } else {
                            this.M2 = cn.M(this.L + 6);
                            this.A2 = l8c.X0.getIntrinsicWidth() + cn.M(this.L + 10);
                        }
                    } else {
                        this.N2 = cn.M(16.5f);
                        if (xo6.a0) {
                            this.M2 = (getMeasuredWidth() - cn.M(this.L + 4)) - l8c.X0.getIntrinsicWidth();
                            this.A2 = cn.M(18.0f);
                        } else {
                            this.M2 = cn.M(this.L + 4);
                            this.A2 = l8c.X0.getIntrinsicWidth() + cn.M(this.L + 8);
                        }
                    }
                }
            } else if (i17 == 0 && !this.S) {
                TLRPC.Chat chat3 = this.j2;
                if (chat3 != null) {
                    long c4 = km3.c(chat3);
                    TLRPC.Chat chat4 = this.j2;
                    if (chat4.scam) {
                        this.s4 = (byte) 1;
                        l8c.d1.a();
                    } else if (chat4.fake) {
                        this.s4 = (byte) 2;
                        l8c.e1.a();
                    } else if (km3.f(chat4.emoji_status) != 0) {
                        this.o4 = true;
                        this.G2 = true;
                        pn pnVar = this.q4;
                        pnVar.a = xo6.a0;
                        pnVar.j(km3.f(this.j2.emoji_status), false);
                        this.q4.m(km3.A(this.j2.emoji_status), false);
                    } else {
                        boolean z21 = this.q1;
                        this.m4 = !z21 && this.j2.verified;
                        this.n4 = (z21 || this.j2.bot_verification_icon == 0) ? false : true;
                    }
                    charSequence = charSequence27;
                    j = c4;
                    str = "%d";
                } else {
                    TLRPC.User user3 = this.i2;
                    if (user3 != null) {
                        j = km3.c(user3);
                        TLRPC.User user4 = this.i2;
                        if (user4.scam) {
                            this.s4 = (byte) 1;
                            l8c.d1.a();
                        } else if (user4.fake) {
                            this.s4 = (byte) 2;
                            l8c.e1.a();
                        } else {
                            if (this.k2 == null) {
                                charSequence = charSequence27;
                                if (km3.B(this.K0)) {
                                    str = "%d";
                                } else {
                                    str = "%d";
                                    if (pq7.v1(this.I0).u2(this.i2.id)) {
                                        this.s4 = (byte) 3;
                                        l8c.f1.a();
                                        if (this.s4 != 3) {
                                            pq7.v1(this.I0);
                                            if (pq7.I2(this.i2)) {
                                                long j3 = hwc.h(this.I0).n;
                                                long j4 = this.i2.id;
                                                if (j3 != j4 && j4 != 0) {
                                                    z2 = true;
                                                    this.o4 = z2;
                                                    if (z2) {
                                                        Long i18 = uwc.i(this.i2);
                                                        pn pnVar2 = this.q4;
                                                        pnVar2.a = xo6.a0;
                                                        if (i18 != null) {
                                                            this.G2 = true;
                                                            pnVar2.j(i18.longValue(), false);
                                                            this.q4.m(km3.A(this.i2.emoji_status), false);
                                                        } else {
                                                            this.G2 = true;
                                                            pnVar2.g(d29.d().e, false);
                                                            this.q4.m(false, false);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z2 = false;
                                        this.o4 = z2;
                                        if (z2) {
                                        }
                                    }
                                }
                            } else {
                                str = "%d";
                                charSequence = charSequence27;
                            }
                            boolean z22 = this.q1;
                            this.m4 = !z22 && this.i2.verified;
                            this.n4 = (z22 || uwc.D(this.i2) || this.i2.bot_verification_icon == 0) ? false : true;
                            if (this.s4 != 3) {
                            }
                            z2 = false;
                            this.o4 = z2;
                            if (z2) {
                            }
                        }
                        str = "%d";
                        charSequence = charSequence27;
                        if (this.s4 != 3) {
                        }
                        z2 = false;
                        this.o4 = z2;
                        if (z2) {
                        }
                    } else {
                        str = "%d";
                        charSequence = charSequence27;
                        j = 0;
                    }
                }
                if (j != 0 && this.n4) {
                    this.r4.j(j, false);
                }
                i2 = this.U0;
                if (i2 == 0 && (fi7Var6 = this.i1) != null) {
                    i2 = fi7Var6.k.date;
                }
                if (!this.S) {
                    boolean z23 = x57.e0(this.I0).V(this.K0, (long) getTopicId()) != null;
                    this.n2 = z23;
                    TLRPC.DraftMessage U2 = !z23 ? x57.e0(this.I0).U(this.K0, getTopicId()) : null;
                    this.o2 = U2;
                    if (U2 != null && TextUtils.isEmpty(U2.message)) {
                        this.o2 = null;
                    }
                } else if (this.Q0 || this.v0) {
                    boolean z24 = x57.e0(this.I0).V(this.K0, (long) getTopicId()) != null;
                    this.n2 = z24;
                    this.o2 = !z24 ? x57.e0(this.I0).U(this.K0, 0L) : null;
                } else {
                    this.n2 = false;
                    this.o2 = null;
                }
                if (!this.n2) {
                    TLRPC.DraftMessage draftMessage2 = this.o2;
                    if (draftMessage2 != null) {
                        if (draftMessage2 != null && TextUtils.isEmpty(draftMessage2.message)) {
                            TLRPC.DraftMessage draftMessage3 = this.o2;
                            if (draftMessage3.rich_message == null) {
                                TLRPC.InputReplyTo inputReplyTo = draftMessage3.reply_to;
                                if (inputReplyTo != null) {
                                }
                                this.o2 = null;
                                this.n2 = false;
                                str2 = "d ";
                                if (!U()) {
                                    this.o2 = null;
                                    this.n2 = false;
                                    this.b0 = true;
                                    h0();
                                    L0 = hh2.p0(this.j2) ? null : cn.V(getMessageNameString());
                                    if (hh2.p0(this.j2)) {
                                        if (i == 1) {
                                            i = 2;
                                        }
                                        L0 = null;
                                        if (i == 3) {
                                            i = 4;
                                        }
                                    }
                                    charSequence6 = M();
                                    fi7 fi7Var11 = this.i1;
                                    String O = this.i1 != null ? O(i, L0, fi7Var11 != null ? pq7.v1(fi7Var11.K1).H1(this.i1.k.restriction_reason) : null, true) : "";
                                    String str30 = O;
                                    if (this.h0) {
                                        int length = O.length();
                                        str30 = O;
                                        str30 = O;
                                        if (length >= 0 && L0 != null) {
                                            ?? valueOf = SpannableStringBuilder.valueOf(O);
                                            valueOf.setSpan(new fx4(l8c.R8, this.M4), 0, Math.min(valueOf.length(), L0.length() + 1), 0);
                                            str30 = valueOf;
                                        }
                                    }
                                    this.d0 = l8c.C0[this.H0 ? 1 : 0];
                                    str3 = null;
                                    z5 = z20;
                                    charSequence5 = "";
                                    i4 = -1;
                                    str27 = str30;
                                } else if (TextUtils.isEmpty(this.L0)) {
                                    if (F1 != null) {
                                        this.l2 = F1;
                                        int intValue = pq7.v1(this.I0).G1(this.K0, getTopicId()).intValue();
                                        this.m2 = intValue;
                                        slb s0 = l8c.s0(intValue);
                                        int M8 = s0 != null ? cn.M(3.0f) + s0.getIntrinsicWidth() : 0;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        CharSequence replace = TextUtils.replace(F1, new String[]{"..."}, new String[]{""});
                                        int indexOf = this.m2 == 5 ? replace.toString().indexOf("**oo**") : -1;
                                        if (indexOf >= 0) {
                                            spannableStringBuilder2.append(replace).setSpan(new am3(l8c.s0(this.m2).getIntrinsicWidth()), indexOf, indexOf + 6, 0);
                                        } else {
                                            spannableStringBuilder2.append((CharSequence) " ").append(replace).setSpan(new am3(M8), 0, 1, 0);
                                        }
                                        i3 = indexOf;
                                        z3 = false;
                                        charSequence2 = spannableStringBuilder2;
                                    } else {
                                        this.l2 = null;
                                        this.m2 = -1;
                                        i3 = -1;
                                        z3 = true;
                                        charSequence2 = "";
                                    }
                                    if (this.n2 || this.o2 != null) {
                                        str3 = null;
                                        L0 = xo6.L0(2131751265);
                                        TLRPC.DraftMessage draftMessage4 = this.o2;
                                        if (draftMessage4 == null || !TextUtils.isEmpty(draftMessage4.message) || this.o2.rich_message != null) {
                                            TLRPC.DraftMessage draftMessage5 = this.o2;
                                            if (draftMessage5 != null && (richMessage = draftMessage5.rich_message) != null) {
                                                charSequence3 = fi7.f0(richMessage, j38.f2);
                                            } else if (this.n2) {
                                                charSequence3 = xo6.L0(2131753935);
                                            } else if (draftMessage5 != null) {
                                                String str31 = draftMessage5.message;
                                                int length2 = str31.length();
                                                charSequence3 = str31;
                                                if (length2 > 150) {
                                                    charSequence3 = str31.subSequence(0, j38.f2);
                                                }
                                            } else {
                                                charSequence3 = "";
                                            }
                                            SpannableString spannableString = new SpannableString(charSequence3);
                                            TLRPC.DraftMessage draftMessage6 = this.o2;
                                            if (draftMessage6 != null) {
                                                x57.j(draftMessage6, spannableString);
                                                TLRPC.DraftMessage draftMessage7 = this.o2;
                                                if (draftMessage7 != null && (arrayList = draftMessage7.entities) != null) {
                                                    TextPaint textPaint2 = this.d0;
                                                    x57.a(arrayList, spannableString, textPaint2 == null ? null : textPaint2.getFontMetricsInt());
                                                }
                                            } else if (this.n2) {
                                                spannableString.setSpan(new fx4(l8c.j9, this.M4), 0, spannableString.length(), 33);
                                            }
                                            SpannableStringBuilder L2 = L(i, cn.N2(spannableString), L0);
                                            if ((this.u2 || yxa.l1) && !P()) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                                L2.setSpan(new fx4(l8c.d9, this.M4), 0, L0.length() + 1, 33);
                                            }
                                            charSequence4 = u24.l(L2, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), z4);
                                        } else if ((this.u2 || yxa.l1) && !P()) {
                                            i4 = i3;
                                            z5 = z20;
                                            str27 = null;
                                            z18 = false;
                                            charSequence5 = charSequence2;
                                            charSequence6 = "";
                                        } else {
                                            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(L0);
                                            valueOf2.setSpan(new fx4(l8c.d9, this.M4), 0, L0.length(), 33);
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
                                        if (this.k1) {
                                            this.d0 = l8c.E0[this.H0 ? 1 : 0];
                                            charSequence16 = xo6.L0(2131748933);
                                        } else {
                                            fi7 fi7Var12 = this.i1;
                                            if (fi7Var12 != null) {
                                                String H1 = pq7.v1(fi7Var12.K1).H1(this.i1.k.restriction_reason);
                                                long d1 = this.i1.d1();
                                                boolean D = km3.D(d1);
                                                str3 = null;
                                                int i19 = this.I0;
                                                if (D) {
                                                    pq7.v1(i19).a2(Long.valueOf(d1));
                                                    N0 = null;
                                                } else {
                                                    N0 = pq7.v1(i19).N0(Long.valueOf(-d1));
                                                }
                                                this.O3 = true;
                                                if (this.m1 == 0 && this.K0 > 0 && this.i1.a4() && (tL_messageReactions = this.i1.k.reactions) != null && (arrayList2 = tL_messageReactions.recent_reactions) != null && !arrayList2.isEmpty() && this.Y0 > 0) {
                                                    TLRPC.MessagePeerReaction messagePeerReaction = this.i1.k.reactions.recent_reactions.get(0);
                                                    if (messagePeerReaction.unread) {
                                                        long j5 = messagePeerReaction.peer_id.user_id;
                                                        if (j5 != 0) {
                                                            chat2 = N0;
                                                            if (j5 != hwc.h(this.I0).n) {
                                                                pm9 d = pm9.d(messagePeerReaction.reaction);
                                                                this.d0 = l8c.E0[this.H0 ? 1 : 0];
                                                                String str32 = d.f;
                                                                z6 = true;
                                                                if (str32 != null) {
                                                                    str4 = xo6.Z(2131745964, str32);
                                                                } else {
                                                                    String Z = xo6.Z(2131745964, "**reaction**");
                                                                    int indexOf2 = Z.indexOf("**reaction**");
                                                                    ?? spannableStringBuilder3 = new SpannableStringBuilder(Z.replace("**reaction**", "d"));
                                                                    long j6 = d.g;
                                                                    TextPaint textPaint3 = this.d0;
                                                                    spannableStringBuilder3.setSpan(new co(j6, textPaint3 == null ? null : textPaint3.getFontMetricsInt()), indexOf2, indexOf2 + 1, 0);
                                                                    str4 = spannableStringBuilder3;
                                                                    z6 = true;
                                                                }
                                                                if (z6) {
                                                                    charSequence9 = str4;
                                                                } else {
                                                                    int i20 = this.m1;
                                                                    if (i20 == 2) {
                                                                        TLRPC.Chat chat5 = this.j2;
                                                                        if (chat5 != null) {
                                                                            if (hh2.T(chat5)) {
                                                                                TLRPC.Chat chat6 = this.j2;
                                                                                if (!chat6.megagroup) {
                                                                                    int i21 = chat6.participants_count;
                                                                                    str11 = i21 != 0 ? xo6.I(i21, "Subscribers") : !hh2.t0(chat6) ? xo6.L0(2131752258).toLowerCase() : xo6.L0(2131752247).toLowerCase();
                                                                                }
                                                                            }
                                                                            TLRPC.Chat chat7 = this.j2;
                                                                            int i22 = chat7.participants_count;
                                                                            str11 = i22 != 0 ? xo6.I(i22, "Members") : chat7.has_geo ? xo6.L0(2131748278) : !hh2.t0(chat7) ? xo6.L0(2131748277).toLowerCase() : xo6.L0(2131748274).toLowerCase();
                                                                        } else {
                                                                            str11 = "";
                                                                        }
                                                                        this.O3 = false;
                                                                        str9 = str11;
                                                                    } else if (i20 == 3 && uwc.D(this.i2)) {
                                                                        gq3 gq3Var = this.G4;
                                                                        str9 = xo6.L0((gq3Var == null || !gq3Var.S0) ? 2131745455 : 2131745454);
                                                                    } else {
                                                                        boolean z25 = this.u2;
                                                                        if (!z25 && !yxa.l1 && this.N0 != 0) {
                                                                            J = K();
                                                                        } else if (z25 || yxa.l1 || this.M0 == 0) {
                                                                            fi7 fi7Var13 = this.i1;
                                                                            if (!(fi7Var13.k instanceof TLRPC.TL_messageService) || (fi7.P4(fi7Var13) && !(this.i1.k.action instanceof TLRPC.TL_messageActionTopicCreate))) {
                                                                                this.b0 = true;
                                                                                h0();
                                                                                String V3 = (this.u0 || (user2 = this.i2) == null || !user2.self || this.i1.a4()) ? null : cn.V(getMessageNameString());
                                                                                if ((!this.u0 || (user = this.i2) == null || user.self || (fi7Var3 = this.i1) == null || !fi7Var3.a4()) && V3 == null && ((fi7Var = this.i1) == null || (message2 = fi7Var.k) == null || message2.guestchat_via_from == null)) {
                                                                                    TLRPC.Chat chat8 = this.j2;
                                                                                    if (chat8 != null) {
                                                                                        long j7 = chat8.id;
                                                                                        if (j7 > 0) {
                                                                                            str5 = "d ";
                                                                                            if (chat2 != null) {
                                                                                            }
                                                                                            if (hh2.T(chat8)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str5 = "d ";
                                                                                    TLRPC.User user5 = this.i2;
                                                                                    if (user5 == null || user5.id != 489000 || (fi7Var2 = this.i1) == null || fi7Var2.a1() == null) {
                                                                                        boolean isEmpty = TextUtils.isEmpty(H1);
                                                                                        CharSequence charSequence28 = H1;
                                                                                        if (isEmpty) {
                                                                                            boolean P4 = fi7.P4(this.i1);
                                                                                            fi7 fi7Var14 = this.i1;
                                                                                            if (P4) {
                                                                                                CharSequence charSequence29 = fi7Var14.w;
                                                                                                if (charSequence29 != null) {
                                                                                                    charSequence12 = charSequence29;
                                                                                                    if (fi7Var14.k.action instanceof TLRPC.TL_messageActionTopicCreate) {
                                                                                                        charSequence12 = charSequence29;
                                                                                                    }
                                                                                                    charSequence28 = charSequence12;
                                                                                                    if (fi7Var14.j2[0] instanceof mx4) {
                                                                                                        TLRPC.TL_forumTopic g = pq7.v1(this.I0).m4.g(-this.i1.D0(), fi7.h2(this.I0, this.i1.k, true));
                                                                                                        charSequence28 = charSequence12;
                                                                                                        if (g != null) {
                                                                                                            ((mx4) this.i1.j2[0]).b(g.icon_color);
                                                                                                            charSequence28 = charSequence12;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                charSequence12 = fi7Var14.v;
                                                                                                charSequence28 = charSequence12;
                                                                                                if (fi7Var14.j2[0] instanceof mx4) {
                                                                                                }
                                                                                            } else {
                                                                                                TLRPC.MessageMedia messageMedia = fi7Var14.k.media;
                                                                                                if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                                                                                    charSequence28 = xo6.L0(2131753900);
                                                                                                } else {
                                                                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                                                                        TLRPC.Document document = messageMedia.document;
                                                                                                        if (((document instanceof TLRPC.TL_documentEmpty) || document == null) && messageMedia.ttl_seconds != 0) {
                                                                                                            charSequence28 = messageMedia.voice ? xo6.L0(2131753882) : messageMedia.round ? xo6.L0(2131753893) : xo6.L0(2131753885);
                                                                                                        }
                                                                                                    }
                                                                                                    String str33 = "🎧 ";
                                                                                                    if (getCaptionMessage() == null || (this.i1.k.media instanceof TLRPC.TL_messageMediaPoll)) {
                                                                                                        fi7 fi7Var15 = this.i1;
                                                                                                        TLRPC.Message message4 = fi7Var15.k;
                                                                                                        TLRPC.MessageMedia messageMedia2 = message4.media;
                                                                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPaidMedia) {
                                                                                                            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia2).extended_media.size();
                                                                                                            if (this.V1) {
                                                                                                                i5 = 1;
                                                                                                                c3 = 0;
                                                                                                                G = size > 1 ? xo6.G(size, "Media", new Object[0]) : xo6.L0(2131753886);
                                                                                                            } else {
                                                                                                                c3 = 0;
                                                                                                                i5 = 1;
                                                                                                                G = size > 1 ? xo6.G(size, "Photos", new Object[0]) : xo6.L0(2131753901);
                                                                                                            }
                                                                                                            Object[] objArr = new Object[i5];
                                                                                                            objArr[c3] = G;
                                                                                                            SpannableStringBuilder b1 = djb.b1(xo6.Z(2131753902, objArr));
                                                                                                            this.d0 = l8c.E0[this.H0 ? 1 : 0];
                                                                                                            charSequence28 = b1;
                                                                                                        } else if (this.U1 > 1) {
                                                                                                            boolean z26 = this.V1;
                                                                                                            ArrayList arrayList3 = this.j1;
                                                                                                            String G2 = z26 ? xo6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]) : xo6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
                                                                                                            this.d0 = l8c.E0[this.H0 ? 1 : 0];
                                                                                                            charSequence28 = G2;
                                                                                                        } else {
                                                                                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                                                                                                                TLRPC.MessageFwdHeader messageFwdHeader = message4.fwd_from;
                                                                                                                if (messageFwdHeader != null) {
                                                                                                                    TLRPC.Peer peer = messageFwdHeader.from_id;
                                                                                                                    if (peer instanceof TLRPC.TL_peerChannel) {
                                                                                                                        V = hh2.U(this.I0, peer.channel_id);
                                                                                                                        charSequence11 = xo6.L0(!V ? 2131753437 : 2131753431);
                                                                                                                    }
                                                                                                                }
                                                                                                                V = hh2.V(this.j2);
                                                                                                                charSequence11 = xo6.L0(!V ? 2131753437 : 2131753431);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                                                                                                charSequence11 = xo6.L0(2131753347);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                                                                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                                                                                                                if (tL_textWithEntities2 == null || tL_textWithEntities2.entities == null) {
                                                                                                                    charSequence11 = jm3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities2.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaPoll.poll.question;
                                                                                                                    x57.h(tL_textWithEntities3.entities, tL_textWithEntities3.text, spannableString2);
                                                                                                                    x57.a(tL_messageMediaPoll.poll.question.entities, spannableString2, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                                                                                                                    charSequence11 = jm3.a(R.drawable.dialog_media_poll_20, spannableString2, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                                                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                                                                                                                if (tL_textWithEntities4 == null || tL_textWithEntities4.entities == null) {
                                                                                                                    charSequence11 = jm3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities4.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_messageMediaToDo.todo.title;
                                                                                                                    x57.h(tL_textWithEntities5.entities, tL_textWithEntities5.text, spannableString3);
                                                                                                                    x57.a(tL_messageMediaToDo.todo.title.entities, spannableString3, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                                                                                                                    charSequence11 = jm3.a(R.drawable.dialog_media_checklist_20, spannableString3, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                                                                                charSequence11 = jm3.a(R.drawable.dialog_media_game_20, messageMedia2.game.title, false);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice) {
                                                                                                                charSequence11 = messageMedia2.title;
                                                                                                            } else if (fi7Var15.D == 14) {
                                                                                                                charSequence11 = yz6.n("🎧 ", fi7Var15.A1(true), " - ", this.i1.C1(true));
                                                                                                            } else if (!(messageMedia2 instanceof TLRPC.TL_messageMediaStory) || !messageMedia2.via_mention) {
                                                                                                                if (!fi7Var15.A2() || TextUtils.isEmpty(this.i1.k.message)) {
                                                                                                                    SpannableString spannableString4 = new SpannableString(charSequence);
                                                                                                                    fi7 fi7Var16 = this.i1;
                                                                                                                    if (fi7Var16 != null) {
                                                                                                                        fi7Var16.i6();
                                                                                                                    }
                                                                                                                    fi7 fi7Var17 = this.i1;
                                                                                                                    Pattern pattern = x57.X1;
                                                                                                                    x57.i(fi7Var17.k.entities, fi7Var17.v, spannableString4, j38.m4);
                                                                                                                    fi7 fi7Var18 = this.i1;
                                                                                                                    if (fi7Var18 != null && (message = fi7Var18.k) != null) {
                                                                                                                        ArrayList<TLRPC.MessageEntity> arrayList4 = message.entities;
                                                                                                                        TextPaint textPaint4 = this.d0;
                                                                                                                        x57.a(arrayList4, spannableString4, textPaint4 == null ? null : textPaint4.getFontMetricsInt());
                                                                                                                    }
                                                                                                                    charSequence10 = spannableString4;
                                                                                                                    if (this.i1.b5()) {
                                                                                                                        charSequence10 = spannableString4;
                                                                                                                        if (TextUtils.isEmpty(this.i1.k.message)) {
                                                                                                                            charSequence10 = new SpannableStringBuilder(k0()).append((CharSequence) spannableString4);
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    CharSequence charSequence30 = this.i1.d2;
                                                                                                                    int measuredWidth = getMeasuredWidth() - cn.M(this.L + 23);
                                                                                                                    fi7 fi7Var19 = this.i1;
                                                                                                                    charSequence10 = charSequence30;
                                                                                                                    if (fi7Var19.c2) {
                                                                                                                        charSequence10 = cn.R(charSequence30, (String) fi7Var19.b2.get(0), measuredWidth, this.d0);
                                                                                                                    }
                                                                                                                }
                                                                                                                cn.z1(charSequence10, this.i1.b2, this.M4);
                                                                                                                charSequence11 = charSequence10;
                                                                                                            } else if (fi7Var15.Z3()) {
                                                                                                                TLRPC.User a2 = pq7.v1(this.I0).a2(Long.valueOf(this.i1.D0()));
                                                                                                                if (a2 != null) {
                                                                                                                    str6 = uwc.j(a2);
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
                                                                                                                charSequence11 = xo6.Z(2131743886, objArr2);
                                                                                                            } else {
                                                                                                                charSequence11 = xo6.L0(2131744063);
                                                                                                            }
                                                                                                            fi7 fi7Var20 = this.i1;
                                                                                                            if (fi7Var20.k.media == null || fi7Var20.R3()) {
                                                                                                                TL_iv.RichMessage richMessage2 = this.i1.k.rich_message;
                                                                                                                charSequence28 = charSequence11;
                                                                                                                if (richMessage2 != null) {
                                                                                                                    charSequence28 = charSequence11;
                                                                                                                    if (richMessage2.blocks.size() == 1) {
                                                                                                                        charSequence28 = charSequence11;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            this.d0 = l8c.E0[this.H0 ? 1 : 0];
                                                                                                            charSequence28 = charSequence11;
                                                                                                        }
                                                                                                    } else {
                                                                                                        fi7 captionMessage = getCaptionMessage();
                                                                                                        CharSequence charSequence31 = captionMessage.z;
                                                                                                        if (charSequence31 == null) {
                                                                                                            charSequence31 = captionMessage.k.message;
                                                                                                        }
                                                                                                        if (captionMessage.b5()) {
                                                                                                            str33 = k0();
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
                                                                                                                x57.i(captionMessage.k.entities, charSequence31, spannableString5, j38.m4);
                                                                                                                ArrayList<TLRPC.MessageEntity> arrayList5 = captionMessage.k.entities;
                                                                                                                TextPaint textPaint5 = this.d0;
                                                                                                                x57.a(arrayList5, spannableString5, textPaint5 == null ? null : textPaint5.getFontMetricsInt());
                                                                                                            }
                                                                                                            charSequence28 = new SpannableStringBuilder(str33).append((CharSequence) spannableString5);
                                                                                                        } else {
                                                                                                            CharSequence charSequence32 = captionMessage.d2;
                                                                                                            int measuredWidth2 = getMeasuredWidth() - cn.M(this.L + 47);
                                                                                                            if (this.c0) {
                                                                                                                measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(": "));
                                                                                                            }
                                                                                                            if (measuredWidth2 > 0 && captionMessage.c2) {
                                                                                                                charSequence32 = cn.R(charSequence32, (String) captionMessage.b2.get(0), measuredWidth2, this.d0);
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
                                                                                            spannableStringBuilder4.setSpan(new pr2(getContext().getDrawable(R.drawable.msg_mini_replystory).mutate()), 0, 1, 0);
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
                                                                                                    charSequence34 = charSequence8.subSequence(0, j38.f2);
                                                                                                }
                                                                                                N2 = cn.N2(charSequence34);
                                                                                            } else {
                                                                                                N2 = this.i1.d2;
                                                                                                int measuredWidth3 = getMeasuredWidth() - cn.M((((this.O4 + 2) * this.U1) + (this.L + 23)) + 3);
                                                                                                fi7 fi7Var21 = this.i1;
                                                                                                if (fi7Var21.c2) {
                                                                                                    N2 = cn.R(N2, (String) fi7Var21.b2.get(0), measuredWidth3, this.d0);
                                                                                                }
                                                                                            }
                                                                                            CharSequence spannableStringBuilder5 = !(N2 instanceof SpannableStringBuilder) ? new SpannableStringBuilder(N2) : N2;
                                                                                            SpannableStringBuilder spannableStringBuilder6 = (SpannableStringBuilder) spannableStringBuilder5;
                                                                                            spannableStringBuilder6.insert(0, (CharSequence) " ");
                                                                                            spannableStringBuilder6.setSpan(new am3(cn.M(((this.O4 + 2) * this.U1) + 3)), 0, 1, 33);
                                                                                            u24.l(spannableStringBuilder6, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                            CharSequence charSequence35 = spannableStringBuilder5;
                                                                                            if (this.i1.A2()) {
                                                                                                CharSequence z110 = cn.z1(spannableStringBuilder6, this.i1.b2, this.M4);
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
                                                                                                pr2 pr2Var = new pr2(getContext().getDrawable(R.drawable.mini_forwarded).mutate());
                                                                                                pr2Var.x = 0.9f;
                                                                                                spannableStringBuilder7.setSpan(pr2Var, 0, 1, 0);
                                                                                                charSequence9 = spannableStringBuilder7;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str2 = str5;
                                                                                }
                                                                                if (V3 == null) {
                                                                                    V3 = getMessageNameString();
                                                                                }
                                                                                String V4 = cn.V(V3);
                                                                                TLRPC.Chat chat9 = this.j2;
                                                                                if (chat9 != null && chat9.forum && !this.S && !this.R) {
                                                                                    CharSequence j8 = pq7.v1(this.I0).m4.j(this.j2, this.i1, this.d0);
                                                                                    if (!TextUtils.isEmpty(j8)) {
                                                                                        SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("-");
                                                                                        pr2 pr2Var2 = new pr2(a.b.getDrawable(R.drawable.msg_mini_forumarrow).mutate());
                                                                                        pr2Var2.a((this.u2 || yxa.l1) ? -1 : l8c.e9);
                                                                                        spannableStringBuilder8.setSpan(pr2Var2, 0, 1, 0);
                                                                                        ?? spannableStringBuilder9 = new SpannableStringBuilder();
                                                                                        spannableStringBuilder9.append(V4).append((CharSequence) spannableStringBuilder8).append(j8);
                                                                                        str7 = spannableStringBuilder9;
                                                                                        SpannableStringBuilder O2 = O(i, str7, H1, false);
                                                                                        if (!this.R || ((this.u2 || yxa.l1) && (this.M0 == 0 || O2.length() <= 0))) {
                                                                                            i6 = 0;
                                                                                        } else {
                                                                                            try {
                                                                                                fx4 fx4Var = new fx4(l8c.e9, this.M4);
                                                                                                i6 = str7.length() + 1;
                                                                                                try {
                                                                                                    O2.setSpan(fx4Var, 0, i6, 33);
                                                                                                } catch (Exception e) {
                                                                                                    e = e;
                                                                                                    tk4.f(e);
                                                                                                    l = u24.l(O2, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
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
                                                                                                    z18 = z3;
                                                                                                    i4 = i3;
                                                                                                    L0 = str12;
                                                                                                    str27 = null;
                                                                                                    charSequence7 = charSequence15;
                                                                                                    charSequence5 = charSequence2;
                                                                                                    charSequence6 = charSequence7;
                                                                                                    z5 = z20;
                                                                                                    if (!this.A0) {
                                                                                                    }
                                                                                                    if (TextUtils.isEmpty(this.L0)) {
                                                                                                    }
                                                                                                    str13 = "";
                                                                                                    fi7Var4 = this.i1;
                                                                                                    if (fi7Var4 != null) {
                                                                                                    }
                                                                                                    this.T2 = false;
                                                                                                    this.U2 = false;
                                                                                                    this.V2 = fi7Var4 == null && fi7Var4.z4() && this.K0 == hwc.h(this.I0).e();
                                                                                                    z7 = false;
                                                                                                    this.J3 = false;
                                                                                                    this.e4 = false;
                                                                                                    this.f4 = false;
                                                                                                    this.g4 = false;
                                                                                                    this.w3 = false;
                                                                                                    str14 = str3;
                                                                                                    str15 = str14;
                                                                                                    this.S2 = z7;
                                                                                                    v1 = pq7.v1(this.I0);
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
                                                                                                    if (I()) {
                                                                                                    }
                                                                                                    if (xo6.a0) {
                                                                                                    }
                                                                                                    if (this.J2) {
                                                                                                    }
                                                                                                    if (this.V2) {
                                                                                                    }
                                                                                                    if (this.c1) {
                                                                                                    }
                                                                                                    if (!this.o4) {
                                                                                                    }
                                                                                                    if (z11) {
                                                                                                    }
                                                                                                    if (this.n4) {
                                                                                                    }
                                                                                                    M7 = this.B2 - cn.M(12.0f);
                                                                                                    if (M7 < 0) {
                                                                                                    }
                                                                                                    if (charSequence18 instanceof String) {
                                                                                                    }
                                                                                                    if (this.G2) {
                                                                                                    }
                                                                                                    float f9 = M7;
                                                                                                    this.U = l8c.y0[this.H0 ? 1 : 0].measureText(charSequence18.toString()) > f9;
                                                                                                    if (!this.T) {
                                                                                                    }
                                                                                                    CharSequence l3 = u24.l(charSequence18, l8c.y0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                    fi7 fi7Var22 = this.i1;
                                                                                                    if (fi7Var22 == null) {
                                                                                                    }
                                                                                                    if (this.T) {
                                                                                                    }
                                                                                                    this.E2 = (this.G2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -cn.M(f3);
                                                                                                    this.F2 = this.C2.isRtlCharAt(0);
                                                                                                    this.s3 = co.update(0, (View) this, this.s3, this.C2);
                                                                                                    if (this.u2) {
                                                                                                    }
                                                                                                    f4 = 39.0f;
                                                                                                    f5 = 8.0f;
                                                                                                    f6 = 13.0f;
                                                                                                    M = cn.M(11.0f);
                                                                                                    this.t3 = cn.M(32.0f);
                                                                                                    this.P2 = cn.M(13.0f);
                                                                                                    this.x3 = cn.M(42.33f);
                                                                                                    this.F3 = cn.M(43.0f);
                                                                                                    this.P3 = cn.M(42.33f);
                                                                                                    this.Z2 = cn.M(13.0f);
                                                                                                    int measuredWidth4 = getMeasuredWidth() - cn.M(this.L + 21);
                                                                                                    if (xo6.a0) {
                                                                                                    }
                                                                                                    this.x0.F.set(M2, M, cn.M(56.0f) + M2, cn.M(56.0f) + M);
                                                                                                    i11 = 0;
                                                                                                    while (true) {
                                                                                                        imageReceiverArr = this.Y1;
                                                                                                        if (i11 < imageReceiverArr.length) {
                                                                                                        }
                                                                                                        imageReceiverArr[i11].h0(((this.O4 + 2) * i11) + M3, ((cn.M(31.0f) + M) + (this.T ? cn.M(20.0f) : 0)) - ((this.u2 || yxa.l1 || (omdVar = this.w0) == null || omdVar.k()) ? 0 : cn.M(9.0f)), cn.M(18.0f), cn.M(18.0f));
                                                                                                        i11++;
                                                                                                    }
                                                                                                    i12 = measuredWidth4;
                                                                                                    i13 = M;
                                                                                                    if (xo6.a0) {
                                                                                                    }
                                                                                                    if (this.T) {
                                                                                                    }
                                                                                                    if (!this.u2) {
                                                                                                    }
                                                                                                    this.P2 -= cn.M(6.0f);
                                                                                                    this.Z2 -= cn.M(6.0f);
                                                                                                    if (getIsPinned()) {
                                                                                                    }
                                                                                                    if (this.w3) {
                                                                                                    }
                                                                                                    if (this.w3) {
                                                                                                    }
                                                                                                    this.K3 = z12;
                                                                                                    if (z12) {
                                                                                                    }
                                                                                                    if (z18) {
                                                                                                    }
                                                                                                    max = Math.max(cn.M(12.0f), i12);
                                                                                                    this.j3 = cn.M((!this.u2 || yxa.l1) ? 58.0f : 62.0f);
                                                                                                    if (!this.u2) {
                                                                                                    }
                                                                                                    this.j3 -= cn.M(!U() ? 10.0f : 12.0f);
                                                                                                    U = U();
                                                                                                    boolean z27 = this.u2;
                                                                                                    if (!U) {
                                                                                                    }
                                                                                                    if (this.T) {
                                                                                                    }
                                                                                                    this.q3 = co.update(0, (View) this, this.q3, this.v3);
                                                                                                    if (TextUtils.isEmpty(str19)) {
                                                                                                    }
                                                                                                    this.r3 = co.update(0, (View) this, this.r3, this.k3);
                                                                                                    if (!TextUtils.isEmpty(charSequence17)) {
                                                                                                    }
                                                                                                    if (charSequence19 instanceof Spannable) {
                                                                                                    }
                                                                                                    if (this.u2) {
                                                                                                    }
                                                                                                    this.d0 = l8c.C0[this.H0 ? 1 : 0];
                                                                                                    charSequence23 = charSequence20;
                                                                                                    charSequence24 = null;
                                                                                                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                                                                                    if (this.u2) {
                                                                                                    }
                                                                                                    if (this.U1 > 0) {
                                                                                                    }
                                                                                                    int i23 = max;
                                                                                                    TextPaint textPaint6 = this.d0;
                                                                                                    float M9 = cn.M(1.0f);
                                                                                                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                                                                                    this.h3 = ekb.b(charSequence23, textPaint6, i23, M9, i23, charSequence24 == null ? 1 : 2);
                                                                                                    max = i23;
                                                                                                    this.l3.addAll(this.m3);
                                                                                                    this.m3.clear();
                                                                                                    b2 = 3;
                                                                                                    y8b.b(this, this.h3, -2, -2, this.l3, this.m3);
                                                                                                    this.p3 = co.update(0, (View) this, this.p3, this.h3);
                                                                                                    z13 = xo6.a0;
                                                                                                    StaticLayout staticLayout4 = this.C2;
                                                                                                    if (z13) {
                                                                                                    }
                                                                                                    staticLayout2 = this.i3;
                                                                                                    if (staticLayout2 != null) {
                                                                                                    }
                                                                                                    j0();
                                                                                                }
                                                                                            } catch (Exception e2) {
                                                                                                e = e2;
                                                                                                i6 = 0;
                                                                                            }
                                                                                        }
                                                                                        l = u24.l(O2, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                        if (this.i1.A2() && (z1 = cn.z1(l, this.i1.b2, this.M4)) != null) {
                                                                                            l = z1;
                                                                                        }
                                                                                        if (this.U1 > 0) {
                                                                                            if (!(l instanceof SpannableStringBuilder)) {
                                                                                                l = new SpannableStringBuilder(l);
                                                                                            }
                                                                                            SpannableStringBuilder spannableStringBuilder10 = (SpannableStringBuilder) l;
                                                                                            if (i6 >= spannableStringBuilder10.length()) {
                                                                                                spannableStringBuilder10.append((CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new am3(cn.M(((this.O4 + 2) * this.U1) + 3)), spannableStringBuilder10.length() - 1, spannableStringBuilder10.length(), 33);
                                                                                            } else {
                                                                                                spannableStringBuilder10.insert(i6, (CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new am3(cn.M(((this.O4 + 2) * this.U1) + 3)), i6, i6 + 1, 33);
                                                                                            }
                                                                                        }
                                                                                        charSequence13 = l;
                                                                                        str8 = str7;
                                                                                        z3 = false;
                                                                                        charSequence15 = charSequence13;
                                                                                        str10 = str8;
                                                                                        if (this.N0 == 0) {
                                                                                            str12 = K();
                                                                                        } else if (this.M0 != 0) {
                                                                                            str12 = J();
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
                                                                                SpannableStringBuilder O22 = O(i, str7, H1, false);
                                                                                if (this.R) {
                                                                                }
                                                                                i6 = 0;
                                                                                l = u24.l(O22, l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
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
                                                                                z18 = z3;
                                                                                i4 = i3;
                                                                                L0 = str12;
                                                                                str27 = null;
                                                                                charSequence7 = charSequence15;
                                                                                charSequence5 = charSequence2;
                                                                                charSequence6 = charSequence7;
                                                                                z5 = z20;
                                                                            } else {
                                                                                fi7 fi7Var23 = this.i1;
                                                                                TLRPC.MessageAction messageAction = fi7Var23.k.action;
                                                                                if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                                                                                    boolean a4 = fi7Var23.a4();
                                                                                    boolean z28 = ((TLRPC.TL_messageActionPhoneCall) messageAction).video;
                                                                                    charSequence14 = a4 ? jm3.a(z28 ? R.drawable.dialog_media_outgoing_video_call_20 : R.drawable.dialog_media_outgoing_call_20, charSequence, false) : jm3.a(z28 ? R.drawable.dialog_media_incoming_video_call_20 : R.drawable.dialog_media_incoming_call_20, charSequence, false);
                                                                                } else if (hh2.V(this.j2) && (this.i1.k.action instanceof TLRPC.TL_messageActionChannelMigrateFrom)) {
                                                                                    charSequence14 = "";
                                                                                    z19 = false;
                                                                                } else {
                                                                                    CharSequence charSequence36 = this.i1.w;
                                                                                    charSequence14 = charSequence36;
                                                                                    if (charSequence36 == null) {
                                                                                        charSequence14 = charSequence;
                                                                                    }
                                                                                }
                                                                                this.d0 = l8c.E0[this.H0 ? 1 : 0];
                                                                                charSequence9 = charSequence14;
                                                                                if (this.i1.D == 21) {
                                                                                    h0();
                                                                                    charSequence9 = u(charSequence14);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            J = J();
                                                                        }
                                                                        charSequence13 = J;
                                                                        str8 = null;
                                                                        z3 = false;
                                                                        charSequence15 = charSequence13;
                                                                        str10 = str8;
                                                                        if (this.N0 == 0) {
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
                                                                    if (this.N0 == 0) {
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
                                                                if (this.N0 == 0) {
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
                                                            if (this.N0 == 0) {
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
                                                chat2 = N0;
                                                str4 = "";
                                                z6 = false;
                                                if (z6) {
                                                }
                                                str10 = null;
                                                charSequence15 = charSequence9;
                                                if (this.N0 == 0) {
                                                }
                                                z18 = z3;
                                                i4 = i3;
                                                L0 = str12;
                                                str27 = null;
                                                charSequence7 = charSequence15;
                                                charSequence5 = charSequence2;
                                                charSequence6 = charSequence7;
                                                z5 = z20;
                                            } else if (this.N0 != 0) {
                                                charSequence16 = K();
                                            } else if (this.M0 != 0) {
                                                charSequence16 = J();
                                            } else {
                                                TLRPC.EncryptedChat encryptedChat2 = this.k2;
                                                if (encryptedChat2 != null) {
                                                    this.d0 = l8c.E0[this.H0 ? 1 : 0];
                                                    if (encryptedChat2 instanceof TLRPC.TL_encryptedChatRequested) {
                                                        charSequence16 = xo6.L0(2131751052);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatWaiting) {
                                                        charSequence16 = xo6.Z(2131753711, uwc.j(this.i2));
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatDiscarded) {
                                                        charSequence16 = xo6.L0(2131751051);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                                        charSequence16 = encryptedChat2.admin_id == hwc.h(this.I0).e() ? xo6.Z(2131751063, uwc.j(this.i2)) : xo6.L0(2131751064);
                                                    }
                                                } else if (this.m1 == 3 && uwc.D(this.i2)) {
                                                    gq3 gq3Var2 = this.G4;
                                                    z18 = z3;
                                                    i4 = i3;
                                                    z19 = false;
                                                    L0 = null;
                                                    str3 = null;
                                                    charSequence5 = charSequence2;
                                                    charSequence6 = xo6.L0((gq3Var2 == null || !gq3Var2.S0) ? 2131745455 : 2131745454);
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
                                    this.o2 = null;
                                    this.n2 = false;
                                    charSequence6 = this.L0;
                                    this.d0 = l8c.C0[this.H0 ? 1 : 0];
                                    L0 = null;
                                    str3 = null;
                                    z5 = z20;
                                    charSequence5 = "";
                                    i4 = -1;
                                }
                                if (!this.A0 && !T() && !U() && !R() && this.o2 == null && (fi7Var5 = this.i1) != null && (message3 = fi7Var5.k) != null && (message3.action instanceof TLRPC.TL_messageActionStarGift)) {
                                    this.B0 = true;
                                    SpannableStringBuilder spannableStringBuilder11 = new SpannableStringBuilder(charSequence6);
                                    spannableStringBuilder11.insert(0, (CharSequence) str2);
                                    pr2 pr2Var3 = new pr2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    pr2Var3.L = 1.25f;
                                    pr2Var3.M = 1.25f;
                                    pr2Var3.K = 0.9f;
                                    pr2Var3.x = 0.9f;
                                    spannableStringBuilder11.setSpan(pr2Var3, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.i1.k.action).message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        this.d0 = l8c.C0[this.H0 ? 1 : 0];
                                    }
                                    charSequence6 = spannableStringBuilder11;
                                }
                                if (TextUtils.isEmpty(this.L0)) {
                                    if (this.o2 != null) {
                                        str13 = xo6.e1(r6.date);
                                    } else {
                                        int i24 = this.U0;
                                        if (i24 != 0) {
                                            str13 = xo6.e1(i24);
                                        } else {
                                            if (this.i1 != null) {
                                                str13 = xo6.e1(r6.k.date);
                                            }
                                        }
                                    }
                                    fi7Var4 = this.i1;
                                    if (fi7Var4 != null || this.u0) {
                                        this.T2 = false;
                                        this.U2 = false;
                                        this.V2 = fi7Var4 == null && fi7Var4.z4() && this.K0 == hwc.h(this.I0).e();
                                        z7 = false;
                                        this.J3 = false;
                                        this.e4 = false;
                                        this.f4 = false;
                                        this.g4 = false;
                                        this.w3 = false;
                                        str14 = str3;
                                        str15 = str14;
                                    } else {
                                        if (this.M0 != 0) {
                                            int i25 = this.V0;
                                            int i26 = this.X0;
                                            int i27 = i25 + i26;
                                            if (i27 <= 0) {
                                                z10 = false;
                                                this.J3 = false;
                                                this.e4 = false;
                                                str25 = str3;
                                                str24 = str25;
                                            } else if (i25 > i26) {
                                                this.J3 = true;
                                                z10 = false;
                                                this.e4 = false;
                                                str24 = String.format(str, Integer.valueOf(i27));
                                                str25 = str3;
                                            } else {
                                                z10 = false;
                                                this.J3 = false;
                                                this.e4 = true;
                                                str25 = String.format(str, Integer.valueOf(i27));
                                                str24 = str3;
                                            }
                                            this.f4 = z10;
                                            this.g4 = z10;
                                        } else {
                                            String str34 = str;
                                            if (this.k1) {
                                                this.J3 = false;
                                                z19 = false;
                                                str22 = str3;
                                                z8 = true;
                                            } else {
                                                int i28 = this.V0;
                                                z8 = true;
                                                if (i28 != 0) {
                                                    this.J3 = true;
                                                    str22 = String.format(str34, Integer.valueOf(i28));
                                                } else if (this.W0) {
                                                    this.J3 = true;
                                                    str22 = "";
                                                } else {
                                                    this.J3 = false;
                                                    str22 = str3;
                                                }
                                            }
                                            if (this.X0 != 0) {
                                                this.e4 = z8;
                                                str23 = "@";
                                            } else {
                                                this.e4 = false;
                                                str23 = str3;
                                            }
                                            this.f4 = this.Y0 > 0;
                                            this.g4 = this.Z0 > 0;
                                            str24 = str22;
                                            str25 = str23;
                                        }
                                        if (this.i1.Z3() && this.o2 == null && z19) {
                                            fi7 fi7Var24 = this.i1;
                                            if (!(fi7Var24.k.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                                                if (fi7Var24.z4()) {
                                                    z9 = false;
                                                    this.T2 = false;
                                                    this.U2 = false;
                                                    this.V2 = true;
                                                    this.w3 = false;
                                                } else {
                                                    z9 = false;
                                                    if (this.i1.y4()) {
                                                        this.T2 = false;
                                                        this.U2 = false;
                                                        this.V2 = false;
                                                        this.w3 = true;
                                                        this.J3 = false;
                                                        this.e4 = false;
                                                    } else if (this.i1.B4()) {
                                                        TLRPC.TL_forumTopic tL_forumTopic = this.Q;
                                                        if (tL_forumTopic != null) {
                                                            this.T2 = tL_forumTopic.read_outbox_max_id >= this.i1.i1();
                                                        } else if (this.Q0) {
                                                            int i29 = this.K4;
                                                            this.T2 = (i29 > 0 && i29 >= this.i1.i1()) || !this.i1.R4() || (hh2.T(this.j2) && !this.j2.megagroup);
                                                        } else {
                                                            this.T2 = !this.i1.R4() || (hh2.T(this.j2) && !this.j2.megagroup);
                                                        }
                                                        this.U2 = true;
                                                        z9 = false;
                                                        this.V2 = false;
                                                        this.w3 = false;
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
                                        this.T2 = false;
                                        this.U2 = false;
                                        this.V2 = false;
                                        this.w3 = false;
                                        str15 = str25;
                                        str14 = str24;
                                        z7 = z9;
                                    }
                                    this.S2 = z7;
                                    v1 = pq7.v1(this.I0);
                                    if (this.m1 == 0 && v1.J2(this.K0, true)) {
                                        this.C3 = true;
                                        this.S2 = true;
                                        i8 = v1.y2;
                                        if (i8 != 0) {
                                            str13 = xo6.L0(2131743227);
                                        } else if (i8 == 1) {
                                            str13 = xo6.N0("PsaType_" + v1.A2);
                                            if (TextUtils.isEmpty(str13)) {
                                                str13 = xo6.L0(2131746154);
                                            }
                                            if (!TextUtils.isEmpty(v1.z2)) {
                                                charSequence6 = v1.z2;
                                                this.U1 = 0;
                                            }
                                        }
                                    }
                                    str16 = str13;
                                    str17 = this.O0;
                                    if (str17 == null) {
                                        if (this.M0 == 0) {
                                            TLRPC.Chat chat10 = this.j2;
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
                                                    j2 = pq7.v1(this.I0).m4.k(this.j2, this.i1, this.d0, this.k0);
                                                    if (j2 == null) {
                                                        str18 = L0;
                                                        V2 = "";
                                                        if (V2 != null && V2.length() == 0) {
                                                            V2 = xo6.L0(2131748967);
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
                                                    boolean z29 = this.j0;
                                                    TLRPC.TL_forumTopic tL_forumTopic2 = this.Q;
                                                    j2 = z29 ? px4.j(tL_forumTopic2, l8c.y0[this.H0 ? 1 : 0], r62) : cn.V(tL_forumTopic2.title);
                                                } else {
                                                    if (!chat10.monoforum || chat10.linked_monoforum_id == 0) {
                                                        str18 = L0;
                                                        V2 = cn.V(chat10.title);
                                                    } else {
                                                        TLRPC.Chat N02 = pq7.v1(this.I0).N0(Long.valueOf(this.j2.linked_monoforum_id));
                                                        if (N02 != null) {
                                                            ?? spannableStringBuilder12 = new SpannableStringBuilder(cn.V(N02.title));
                                                            spannableStringBuilder12.append(" ");
                                                            int length4 = spannableStringBuilder12.length();
                                                            spannableStringBuilder12.append(xo6.L0(2131747978));
                                                            str18 = L0;
                                                            spannableStringBuilder12.setSpan(new fo4(xo6.L0(2131747978), l8c.s6, this.M4), length4, spannableStringBuilder12.length(), 33);
                                                            str21 = spannableStringBuilder12;
                                                        } else {
                                                            str18 = L0;
                                                            str21 = cn.V(this.j2.title);
                                                        }
                                                        V2 = str21;
                                                    }
                                                    if (V2 != null) {
                                                        V2 = xo6.L0(2131748967);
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
                                                TLRPC.User user6 = this.i2;
                                                if (user6 != null) {
                                                    if (uwc.B(user6)) {
                                                        V2 = xo6.L0(2131745825);
                                                    } else if (uwc.u(this.i2)) {
                                                        V2 = xo6.L0(2131754205);
                                                    } else if (!uwc.D(this.i2) || this.t0) {
                                                        if (this.S) {
                                                            Drawable[] drawableArr5 = this.k0;
                                                            ?? r0 = drawableArr5;
                                                            if (drawableArr5 == null) {
                                                                Drawable[] drawableArr6 = new Drawable[1];
                                                                this.k0 = drawableArr6;
                                                                r0 = drawableArr6;
                                                            }
                                                            r0[0] = str3;
                                                            boolean z30 = this.j0;
                                                            TLRPC.TL_forumTopic tL_forumTopic3 = this.Q;
                                                            V2 = z30 ? px4.j(tL_forumTopic3, l8c.y0[this.H0 ? 1 : 0], r0) : cn.V(tL_forumTopic3.title);
                                                        } else {
                                                            V2 = cn.V(uwc.r(this.i2));
                                                        }
                                                    } else if (this.u0) {
                                                        V2 = xo6.L0(2131747934);
                                                    } else if (this.x2) {
                                                        V2 = xo6.L0(2131750384);
                                                    } else {
                                                        if (this.m1 == 3) {
                                                            this.C3 = true;
                                                        }
                                                        V2 = xo6.L0(2131745460);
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
                                                this.Q2 = new StaticLayout(str16, timeTextPaint, ceil, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                i9 = cn.M(getIsPinned() ? 24.0f : 0.0f) + ceil;
                                                if (xo6.a0) {
                                                    this.O2 = cn.M(15.0f);
                                                } else {
                                                    this.O2 = yz6.y(15.0f, getMeasuredWidth(), i9);
                                                }
                                            } else {
                                                this.Q2 = str3;
                                                this.O2 = 0;
                                                i9 = 0;
                                            }
                                            if (I()) {
                                                boolean z31 = xo6.a0;
                                                int i30 = this.O2;
                                                if (z31) {
                                                    this.R2 = cn.M(4.0f) + i30 + i9;
                                                } else {
                                                    this.R2 = (i30 - l8c.Y0.getIntrinsicWidth()) - cn.M(4.0f);
                                                }
                                                i10 = l8c.Y0.getIntrinsicWidth() + cn.M(4.0f);
                                                i9 += i10;
                                            } else {
                                                i10 = 0;
                                            }
                                            if (xo6.a0) {
                                                y = yz6.y(this.L + 13, getMeasuredWidth() - this.A2, i9);
                                                this.B2 = y;
                                                this.A2 += i9;
                                            } else {
                                                y = yz6.y(22.0f, getMeasuredWidth() - this.A2, i9);
                                                this.B2 = y;
                                            }
                                            if (this.J2) {
                                                this.B2 = y - (l8c.X0.getIntrinsicWidth() + cn.M(xo6.a0 ? 8.0f : 4.0f));
                                            }
                                            if (this.V2) {
                                                int M10 = cn.M(5.0f) + l8c.U0.getIntrinsicWidth();
                                                this.B2 -= M10;
                                                boolean z32 = xo6.a0;
                                                int i31 = this.O2;
                                                if (z32) {
                                                    this.Y2 = cn.M(5.0f) + i31 + i9;
                                                    this.A2 += M10;
                                                } else {
                                                    this.Y2 = (i31 - i10) - M10;
                                                }
                                            } else if (this.U2) {
                                                int M11 = cn.M(5.0f) + l8c.Q0.getIntrinsicWidth();
                                                int i32 = this.B2 - M11;
                                                this.B2 = i32;
                                                if (this.T2) {
                                                    this.B2 = dg9.f(8.0f, l8c.T0.getIntrinsicWidth(), i32);
                                                    boolean z33 = xo6.a0;
                                                    int i33 = this.O2;
                                                    if (z33) {
                                                        int M12 = cn.M(5.0f) + i33 + i9;
                                                        this.W2 = M12;
                                                        this.a3 = cn.M(5.5f) + M12;
                                                        this.A2 = ds1.h(8.0f, l8c.T0.getIntrinsicWidth() + M11, this.A2);
                                                    } else {
                                                        int i34 = (i33 - i10) - M11;
                                                        this.a3 = i34;
                                                        this.W2 = i34 - cn.M(5.5f);
                                                    }
                                                } else {
                                                    boolean z34 = xo6.a0;
                                                    int i35 = this.O2;
                                                    if (z34) {
                                                        this.X2 = cn.M(5.0f) + i35 + i9;
                                                        this.A2 += M11;
                                                    } else {
                                                        this.X2 = (i35 - i10) - M11;
                                                    }
                                                }
                                            }
                                            z11 = (!this.c1 || this.T0 || this.e1 || this.f1 > 0.0f) && !this.m4 && ((b = this.s4) == 0 || b == 3);
                                            if (!this.o4 && this.q4.c() != null) {
                                                int M13 = cn.M(36.0f);
                                                if (z11) {
                                                    M13 += l8c.Z0.getIntrinsicWidth() + cn.M(6.0f);
                                                }
                                                this.B2 -= M13;
                                                if (xo6.a0) {
                                                    this.A2 += M13;
                                                }
                                            } else if (z11) {
                                                int intrinsicWidth = l8c.Z0.getIntrinsicWidth() + cn.M(6.0f);
                                                if (this.o4) {
                                                    intrinsicWidth += cn.M(36.0f);
                                                } else if (this.s4 == 3) {
                                                    intrinsicWidth += l8c.f1.getIntrinsicWidth() + cn.M(6.0f);
                                                }
                                                this.B2 -= intrinsicWidth;
                                                if (xo6.a0) {
                                                    this.A2 += intrinsicWidth;
                                                }
                                            } else if (this.m4) {
                                                int intrinsicWidth2 = l8c.c1.getIntrinsicWidth() + cn.M(6.0f);
                                                this.B2 -= intrinsicWidth2;
                                                if (xo6.a0) {
                                                    this.A2 += intrinsicWidth2;
                                                }
                                            } else if (this.o4) {
                                                int M14 = cn.M(36.0f);
                                                this.B2 -= M14;
                                                if (xo6.a0) {
                                                    this.A2 += M14;
                                                }
                                            } else if (this.s4 != 0) {
                                                int M15 = cn.M(6.0f);
                                                byte b4 = this.s4;
                                                int intrinsicWidth3 = (b4 != 1 ? b4 != 3 ? l8c.e1 : l8c.f1 : l8c.d1).getIntrinsicWidth() + M15;
                                                this.B2 -= intrinsicWidth3;
                                                if (xo6.a0) {
                                                    this.A2 += intrinsicWidth3;
                                                }
                                            }
                                            if (this.n4) {
                                                this.B2 -= cn.M(21.0f);
                                            }
                                            M7 = this.B2 - cn.M(12.0f);
                                            if (M7 < 0) {
                                                M7 = 0;
                                            }
                                            if (charSequence18 instanceof String) {
                                                charSequence18 = ((String) charSequence18).replace(c, ' ');
                                            }
                                            if (this.G2) {
                                                f3 = 36.0f;
                                                try {
                                                    this.D2 = charSequence18.length() == TextUtils.ellipsize(charSequence18, l8c.y0[this.H0 ? 1 : 0], (float) M7, TextUtils.TruncateAt.END).length();
                                                    M7 += cn.M(48.0f);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    tk4.f(e);
                                                    this.s3 = co.update(0, (View) this, this.s3, this.C2);
                                                    if (this.u2) {
                                                    }
                                                    f4 = 39.0f;
                                                    f5 = 8.0f;
                                                    f6 = 13.0f;
                                                    M = cn.M(11.0f);
                                                    this.t3 = cn.M(32.0f);
                                                    this.P2 = cn.M(13.0f);
                                                    this.x3 = cn.M(42.33f);
                                                    this.F3 = cn.M(43.0f);
                                                    this.P3 = cn.M(42.33f);
                                                    this.Z2 = cn.M(13.0f);
                                                    int measuredWidth42 = getMeasuredWidth() - cn.M(this.L + 21);
                                                    if (xo6.a0) {
                                                    }
                                                    this.x0.F.set(M2, M, cn.M(56.0f) + M2, cn.M(56.0f) + M);
                                                    i11 = 0;
                                                    while (true) {
                                                        imageReceiverArr = this.Y1;
                                                        if (i11 < imageReceiverArr.length) {
                                                        }
                                                        imageReceiverArr[i11].h0(((this.O4 + 2) * i11) + M3, ((cn.M(31.0f) + M) + (this.T ? cn.M(20.0f) : 0)) - ((this.u2 || yxa.l1 || (omdVar = this.w0) == null || omdVar.k()) ? 0 : cn.M(9.0f)), cn.M(18.0f), cn.M(18.0f));
                                                        i11++;
                                                    }
                                                    i12 = measuredWidth42;
                                                    i13 = M;
                                                    if (xo6.a0) {
                                                    }
                                                    if (this.T) {
                                                    }
                                                    if (!this.u2) {
                                                    }
                                                    this.P2 -= cn.M(6.0f);
                                                    this.Z2 -= cn.M(6.0f);
                                                    if (getIsPinned()) {
                                                    }
                                                    if (this.w3) {
                                                    }
                                                    if (this.w3) {
                                                    }
                                                    this.K3 = z12;
                                                    if (z12) {
                                                    }
                                                    if (z18) {
                                                    }
                                                    max = Math.max(cn.M(12.0f), i12);
                                                    this.j3 = cn.M((!this.u2 || yxa.l1) ? 58.0f : 62.0f);
                                                    if (!this.u2) {
                                                    }
                                                    this.j3 -= cn.M(!U() ? 10.0f : 12.0f);
                                                    U = U();
                                                    boolean z272 = this.u2;
                                                    if (!U) {
                                                    }
                                                    if (this.T) {
                                                    }
                                                    this.q3 = co.update(0, (View) this, this.q3, this.v3);
                                                    if (TextUtils.isEmpty(str19)) {
                                                    }
                                                    this.r3 = co.update(0, (View) this, this.r3, this.k3);
                                                    if (!TextUtils.isEmpty(charSequence17)) {
                                                    }
                                                    if (charSequence19 instanceof Spannable) {
                                                    }
                                                    if (this.u2) {
                                                    }
                                                    this.d0 = l8c.C0[this.H0 ? 1 : 0];
                                                    charSequence23 = charSequence20;
                                                    charSequence24 = null;
                                                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                                    if (this.u2) {
                                                    }
                                                    if (this.U1 > 0) {
                                                    }
                                                    int i232 = max;
                                                    TextPaint textPaint62 = this.d0;
                                                    float M92 = cn.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                                    this.h3 = ekb.b(charSequence23, textPaint62, i232, M92, i232, charSequence24 == null ? 1 : 2);
                                                    max = i232;
                                                    this.l3.addAll(this.m3);
                                                    this.m3.clear();
                                                    b2 = 3;
                                                    y8b.b(this, this.h3, -2, -2, this.l3, this.m3);
                                                    this.p3 = co.update(0, (View) this, this.p3, this.h3);
                                                    z13 = xo6.a0;
                                                    StaticLayout staticLayout42 = this.C2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.i3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    j0();
                                                }
                                            } else {
                                                f3 = 36.0f;
                                            }
                                            float f92 = M7;
                                            this.U = l8c.y0[this.H0 ? 1 : 0].measureText(charSequence18.toString()) > f92;
                                            if (!this.T) {
                                                charSequence18 = TextUtils.ellipsize(charSequence18, l8c.y0[this.H0 ? 1 : 0], f92, TextUtils.TruncateAt.END);
                                            }
                                            CharSequence l32 = u24.l(charSequence18, l8c.y0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                            fi7 fi7Var222 = this.i1;
                                            CharSequence charSequence37 = (fi7Var222 == null && fi7Var222.A2() && (z15 = cn.z1(l32, this.i1.b2, this.M4)) != null) ? z15 : l32;
                                            if (this.T) {
                                                TextPaint textPaint7 = l8c.y0[this.H0 ? 1 : 0];
                                                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                                                staticLayout3 = ekb.b(charSequence37, textPaint7, M7, 0.0f, M7, 2);
                                                this.C2 = staticLayout3;
                                            } else {
                                                staticLayout3 = new StaticLayout(charSequence37, l8c.y0[this.H0 ? 1 : 0], Math.max(M7, this.B2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.C2 = staticLayout3;
                                            }
                                            this.E2 = (this.G2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -cn.M(f3);
                                            this.F2 = this.C2.isRtlCharAt(0);
                                            this.s3 = co.update(0, (View) this, this.s3, this.C2);
                                            if (this.u2 && !yxa.l1) {
                                                int M16 = cn.M(9.0f);
                                                this.t3 = cn.M(31.0f);
                                                this.P2 = cn.M(f2);
                                                this.x3 = cn.M(38.0f);
                                                this.F3 = cn.M(39.0f);
                                                this.P3 = cn.M(this.S ? 35.0f : 38.0f);
                                                this.Z2 = cn.M(f);
                                                i12 = getMeasuredWidth() - cn.M((this.L + 20) - (xo6.a0 ? 0 : 12));
                                                if (xo6.a0) {
                                                    int M17 = cn.M(22.0f);
                                                    this.u3 = M17;
                                                    this.e3 = M17;
                                                    this.g3 = M17;
                                                    this.f3 = M17;
                                                    f4 = 39.0f;
                                                    M5 = getMeasuredWidth() - cn.M(this.K + 52);
                                                    f8 = 9.0f;
                                                    M6 = M5 - cn.M(((this.O4 + 2) * this.U1) + 9);
                                                } else {
                                                    f4 = 39.0f;
                                                    f8 = 9.0f;
                                                    int M18 = cn.M(this.L + 4);
                                                    this.u3 = M18;
                                                    this.e3 = M18;
                                                    this.g3 = M18;
                                                    this.f3 = M18;
                                                    M5 = cn.M(this.K);
                                                    M6 = cn.M(67.0f) + M5;
                                                }
                                                f6 = 13.0f;
                                                f5 = 8.0f;
                                                i13 = M16;
                                                this.x0.F.set(M5, M16, cn.M(52.0f) + M5, cn.M(52.0f) + i13);
                                                int i36 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr3 = this.Y1;
                                                    if (i36 >= imageReceiverArr3.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr3[i36].h0(((this.O4 + 2) * i36) + M6, ((cn.M(30.0f) + i13) + (this.T ? cn.M(20.0f) : 0)) - ((this.u2 || yxa.l1 || (omdVar3 = this.w0) == null || omdVar3.k()) ? 0 : cn.M(f8)), cn.M(this.O4), cn.M(this.O4));
                                                    i36++;
                                                }
                                            } else {
                                                f4 = 39.0f;
                                                f5 = 8.0f;
                                                f6 = 13.0f;
                                                M = cn.M(11.0f);
                                                this.t3 = cn.M(32.0f);
                                                this.P2 = cn.M(13.0f);
                                                this.x3 = cn.M(42.33f);
                                                this.F3 = cn.M(43.0f);
                                                this.P3 = cn.M(42.33f);
                                                this.Z2 = cn.M(13.0f);
                                                int measuredWidth422 = getMeasuredWidth() - cn.M(this.L + 21);
                                                if (xo6.a0) {
                                                    int M19 = cn.M(this.L + 6);
                                                    this.u3 = M19;
                                                    this.e3 = M19;
                                                    this.g3 = M19;
                                                    this.f3 = M19;
                                                    M2 = cn.M(this.K);
                                                    M3 = cn.M(69.0f) + M2;
                                                } else {
                                                    int M20 = cn.M(f2);
                                                    this.u3 = M20;
                                                    this.e3 = M20;
                                                    this.g3 = M20;
                                                    this.f3 = M20;
                                                    M2 = getMeasuredWidth() - cn.M(this.K + 56);
                                                    M3 = M2 - cn.M(31.0f);
                                                }
                                                this.x0.F.set(M2, M, cn.M(56.0f) + M2, cn.M(56.0f) + M);
                                                i11 = 0;
                                                while (true) {
                                                    imageReceiverArr = this.Y1;
                                                    if (i11 < imageReceiverArr.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr[i11].h0(((this.O4 + 2) * i11) + M3, ((cn.M(31.0f) + M) + (this.T ? cn.M(20.0f) : 0)) - ((this.u2 || yxa.l1 || (omdVar = this.w0) == null || omdVar.k()) ? 0 : cn.M(9.0f)), cn.M(18.0f), cn.M(18.0f));
                                                    i11++;
                                                }
                                                i12 = measuredWidth422;
                                                i13 = M;
                                            }
                                            if (xo6.a0) {
                                                this.b3 = this.e3;
                                                this.c3 = getMeasuredWidth() - cn.M(64.0f);
                                            } else {
                                                this.c3 = getMeasuredWidth() - cn.M(this.L);
                                                this.b3 = cn.M(64.0f);
                                            }
                                            if (this.T) {
                                                this.t3 = cn.M(20.0f) + this.t3;
                                            }
                                            if (((!this.u2 && !yxa.l1) || U()) && (omdVar2 = this.w0) != null && !omdVar2.k()) {
                                                this.P2 -= cn.M(6.0f);
                                                this.Z2 -= cn.M(6.0f);
                                            }
                                            if (getIsPinned()) {
                                                if (xo6.a0) {
                                                    this.G3 = cn.M(14.0f);
                                                } else {
                                                    this.G3 = (getMeasuredWidth() - l8c.h1.getIntrinsicWidth()) - cn.M(14.0f);
                                                }
                                            }
                                            if (this.w3) {
                                                int M21 = cn.M(29.0f);
                                                i12 -= M21;
                                                if (xo6.a0) {
                                                    this.y3 = cn.M(15.666f);
                                                    this.e3 += M21;
                                                    this.g3 += M21;
                                                    this.f3 += M21;
                                                    this.u3 += M21;
                                                } else {
                                                    this.y3 = getMeasuredWidth() - cn.M(36.3333f);
                                                }
                                                f7 = 25.0f;
                                            } else if (str20 != null || str27 != null || this.f4 || this.g4) {
                                                f7 = 25.0f;
                                                if (str20 != null) {
                                                    this.R3 = Math.max(cn.M(f5), (int) Math.ceil(l8c.J0.measureText(str20)));
                                                    this.a4 = new StaticLayout(str20, l8c.J0, this.R3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    int M22 = cn.M(f) + this.R3;
                                                    i12 -= M22;
                                                    if (xo6.a0) {
                                                        this.Q3 = cn.M(15.666f);
                                                        this.e3 += M22;
                                                        this.g3 += M22;
                                                        this.f3 += M22;
                                                        this.u3 += M22;
                                                    } else {
                                                        this.Q3 = j19.C(12.666f, this.R3, getMeasuredWidth() - cn.M(15.666f));
                                                    }
                                                    this.J3 = true;
                                                } else {
                                                    this.R3 = 0;
                                                }
                                                if (str27 != null) {
                                                    if (this.M0 != 0) {
                                                        this.k4 = Math.max(cn.M(f5), (int) Math.ceil(l8c.J0.measureText(str27)));
                                                        this.l4 = new StaticLayout(str27, l8c.J0, this.k4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    } else {
                                                        this.k4 = cn.M(f5);
                                                    }
                                                    int M23 = cn.M(f) + this.k4;
                                                    i12 -= M23;
                                                    if (xo6.a0) {
                                                        int M24 = cn.M(15.666f);
                                                        int i37 = this.R3;
                                                        this.h4 = M24 + (i37 != 0 ? i37 + cn.M(f) : 0);
                                                        this.e3 += M23;
                                                        this.g3 += M23;
                                                        this.f3 += M23;
                                                        this.u3 += M23;
                                                    } else {
                                                        int C = j19.C(12.666f, this.k4, getMeasuredWidth()) - cn.M(15.666f);
                                                        int i38 = this.R3;
                                                        this.h4 = C - (i38 != 0 ? i38 + cn.M(f) : 0);
                                                    }
                                                    this.e4 = true;
                                                } else {
                                                    this.k4 = 0;
                                                }
                                                if (this.f4) {
                                                    int M25 = cn.M(25.0f);
                                                    i12 -= M25;
                                                    if (xo6.a0) {
                                                        int M26 = cn.M(15.666f);
                                                        this.i4 = M26;
                                                        if (this.e4) {
                                                            int i39 = this.k4;
                                                            M26 += i39 != 0 ? i39 + cn.M(f) : 0;
                                                            this.i4 = M26;
                                                        }
                                                        if (this.J3) {
                                                            int i40 = this.R3;
                                                            this.i4 = M26 + (i40 != 0 ? i40 + cn.M(f) : 0);
                                                        }
                                                        this.e3 += M25;
                                                        this.g3 += M25;
                                                        this.f3 += M25;
                                                        this.u3 += M25;
                                                    } else {
                                                        int measuredWidth5 = getMeasuredWidth() - cn.M(36.332f);
                                                        this.i4 = measuredWidth5;
                                                        if (this.e4) {
                                                            int i41 = this.k4;
                                                            measuredWidth5 -= i41 != 0 ? i41 + cn.M(f) : 0;
                                                            this.i4 = measuredWidth5;
                                                        }
                                                        if (this.J3) {
                                                            int i42 = this.R3;
                                                            this.i4 = measuredWidth5 - (i42 != 0 ? i42 + cn.M(f) : 0);
                                                        }
                                                    }
                                                }
                                                if (this.g4) {
                                                    int M27 = cn.M(25.0f);
                                                    i12 -= M27;
                                                    if (xo6.a0) {
                                                        int M28 = cn.M(15.666f);
                                                        this.j4 = M28;
                                                        if (this.f4) {
                                                            M28 += cn.M(25.0f);
                                                            this.j4 = M28;
                                                        }
                                                        if (this.e4) {
                                                            int i43 = this.k4;
                                                            M28 += i43 != 0 ? i43 + cn.M(f) : 0;
                                                            this.j4 = M28;
                                                        }
                                                        if (this.J3) {
                                                            int i44 = this.R3;
                                                            this.j4 = M28 + (i44 != 0 ? i44 + cn.M(f) : 0);
                                                        }
                                                        this.e3 += M27;
                                                        this.g3 += M27;
                                                        this.f3 += M27;
                                                        this.u3 += M27;
                                                    } else {
                                                        int measuredWidth6 = getMeasuredWidth() - cn.M(36.332f);
                                                        this.j4 = measuredWidth6;
                                                        if (this.f4) {
                                                            measuredWidth6 -= cn.M(25.0f);
                                                            this.j4 = measuredWidth6;
                                                        }
                                                        if (this.e4) {
                                                            int i45 = this.k4;
                                                            measuredWidth6 -= i45 != 0 ? i45 + cn.M(f) : 0;
                                                            this.j4 = measuredWidth6;
                                                        }
                                                        if (this.J3) {
                                                            int i46 = this.R3;
                                                            this.j4 = measuredWidth6 - (i46 != 0 ? i46 + cn.M(f) : 0);
                                                        }
                                                    }
                                                }
                                            } else if (!this.M1 || T() || U() || R() || !uwc.v(this.i2) || !this.i2.bot_has_main_app) {
                                                f7 = 25.0f;
                                                this.J3 = false;
                                                this.e4 = false;
                                            } else {
                                                setOpenBotButton(true);
                                                int M29 = (int) (cn.M(26.0f) + this.L1.c);
                                                int M30 = cn.M(f6);
                                                i12 -= M29;
                                                int M31 = (this.u2 || yxa.l1) ? cn.M(40.0f) : this.S ? cn.M(33.0f) : cn.M(f3);
                                                boolean z35 = xo6.a0;
                                                RectF rectF = this.K1;
                                                if (z35) {
                                                    int M32 = cn.M(f6);
                                                    f7 = 25.0f;
                                                    rectF.set(cn.M(f6), M31, M32 + M29, cn.M(28.0f) + M31);
                                                    int i47 = M29 + M30;
                                                    this.e3 += i47;
                                                    this.g3 += i47;
                                                    this.f3 += i47;
                                                    this.u3 += i47;
                                                } else {
                                                    rectF.set((getMeasuredWidth() - M29) - cn.M(f6), M31, getMeasuredWidth() - cn.M(f6), cn.M(28.0f) + M31);
                                                    f7 = 25.0f;
                                                }
                                                this.J3 = false;
                                                this.e4 = false;
                                            }
                                            z12 = this.w3 && this.J0 == null && !T() && !U() && !R() && (this.V0 > 0 || this.W0) && (fi7Var8 = this.i1) != null && !fi7Var8.a4() && (this.i1.k.action instanceof TLRPC.TL_messageActionGramTransfer);
                                            this.K3 = z12;
                                            if (z12) {
                                                int M33 = (this.J3 && this.O3) ? this.R3 + cn.M(f) : 0;
                                                if (this.e4 && this.O3) {
                                                    M33 = dg9.w(f, this.k4, M33);
                                                }
                                                if (this.f4) {
                                                    M33 += cn.M(f7);
                                                }
                                                if (this.g4) {
                                                    M33 += cn.M(f7);
                                                }
                                                if (this.H1) {
                                                    M33 = dg9.w(4.0f, (int) this.K1.width(), M33);
                                                }
                                                this.L3 = xo6.a0 ? cn.M(15.666f) + M33 : yz6.y(43.666f, getMeasuredWidth(), M33);
                                                i12 -= cn.M(32.0f);
                                                if (xo6.a0) {
                                                    this.e3 = cn.M(32.0f) + this.e3;
                                                    this.g3 = cn.M(32.0f) + this.g3;
                                                    this.f3 = cn.M(32.0f) + this.f3;
                                                    this.u3 = cn.M(32.0f) + this.u3;
                                                }
                                            }
                                            if (z18) {
                                                if (charSequence19 == null) {
                                                    charSequence19 = "";
                                                }
                                                int length5 = charSequence19.length();
                                                CharSequence charSequence38 = charSequence19;
                                                if (length5 > 150) {
                                                    charSequence38 = charSequence19.subSequence(0, j38.f2);
                                                }
                                                charSequence19 = u24.l(((this.u2 || yxa.l1) && !P() && charSequence20 == null) ? cn.X2(charSequence38) : cn.N2(charSequence38), l8c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                fi7 fi7Var25 = this.i1;
                                                if (fi7Var25 != null && (z14 = cn.z1(charSequence19, fi7Var25.b2, this.M4)) != null) {
                                                    charSequence19 = z14;
                                                }
                                            }
                                            max = Math.max(cn.M(12.0f), i12);
                                            this.j3 = cn.M((!this.u2 || yxa.l1) ? 58.0f : 62.0f);
                                            if (((!this.u2 && !yxa.l1) || U()) && P()) {
                                                this.j3 -= cn.M(!U() ? 10.0f : 12.0f);
                                            }
                                            U = U();
                                            boolean z2722 = this.u2;
                                            if (!U) {
                                                this.d3 = cn.M((z2722 || yxa.l1) ? 34.0f : f4);
                                                int i48 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr4 = this.Y1;
                                                    if (i48 >= imageReceiverArr4.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr4[i48].P0 = this.j3;
                                                    i48++;
                                                }
                                            } else if ((z2722 || yxa.l1) && !P() && charSequence20 != null && (this.M0 == 0 || this.P0 == 1)) {
                                                try {
                                                    fi7Var7 = this.i1;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                }
                                                if (fi7Var7 != null && fi7Var7.A2()) {
                                                    CharSequence z111 = cn.z1(charSequence20, this.i1.b2, this.M4);
                                                    if (z111 != null) {
                                                        charSequence22 = z111;
                                                        TextPaint textPaint8 = l8c.D0;
                                                        Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                                                        TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                                                        this.v3 = ekb.b(charSequence22, textPaint8, max, 0.0f, max, 1);
                                                        charSequence20 = charSequence22;
                                                        this.d3 = cn.M(51.0f);
                                                        M4 = (this.U || !this.S) ? 0 : cn.M(20.0f);
                                                        i14 = 0;
                                                        while (true) {
                                                            imageReceiverArr2 = this.Y1;
                                                            if (i14 >= imageReceiverArr2.length) {
                                                                break;
                                                            }
                                                            imageReceiverArr2[i14].P0 = cn.M(40.0f) + i13 + M4;
                                                            i14++;
                                                        }
                                                    }
                                                }
                                                charSequence22 = charSequence20;
                                                TextPaint textPaint82 = l8c.D0;
                                                Layout.Alignment alignment42 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt42 = TextUtils.TruncateAt.END;
                                                this.v3 = ekb.b(charSequence22, textPaint82, max, 0.0f, max, 1);
                                                charSequence20 = charSequence22;
                                                this.d3 = cn.M(51.0f);
                                                if (this.U) {
                                                }
                                                i14 = 0;
                                                while (true) {
                                                    imageReceiverArr2 = this.Y1;
                                                    if (i14 >= imageReceiverArr2.length) {
                                                    }
                                                    imageReceiverArr2[i14].P0 = cn.M(40.0f) + i13 + M4;
                                                    i14++;
                                                }
                                            } else {
                                                this.v3 = null;
                                                if (this.u2 || yxa.l1) {
                                                    this.d3 = cn.M(32.0f);
                                                    int M34 = (this.U && this.S) ? cn.M(20.0f) : 0;
                                                    int i49 = 0;
                                                    while (true) {
                                                        ImageReceiver[] imageReceiverArr5 = this.Y1;
                                                        if (i49 >= imageReceiverArr5.length) {
                                                            break;
                                                        }
                                                        imageReceiverArr5[i49].P0 = cn.M(21.0f) + i13 + M34;
                                                        i49++;
                                                    }
                                                } else {
                                                    this.d3 = cn.M(f4);
                                                }
                                            }
                                            if (this.T) {
                                                this.d3 = cn.M(20.0f) + this.d3;
                                            }
                                            this.q3 = co.update(0, (View) this, this.q3, this.v3);
                                            if (TextUtils.isEmpty(str19)) {
                                                this.k3 = null;
                                            } else {
                                                this.k3 = new StaticLayout(TextUtils.ellipsize(u24.l(str19, this.d0.getFontMetricsInt(), false), this.d0, max - cn.M(26.0f), TextUtils.TruncateAt.END), this.d0, max - cn.M(20.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.n3.addAll(this.o3);
                                                this.o3.clear();
                                                y8b.c(this, this.k3, this.n3, this.o3);
                                            }
                                            this.r3 = co.update(0, (View) this, this.r3, this.k3);
                                            if (!TextUtils.isEmpty(charSequence17)) {
                                                if ((this.u2 || yxa.l1) && !P()) {
                                                    TextPaint textPaint9 = l8c.E0[this.H0 ? 1 : 0];
                                                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                                                    float M35 = cn.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                                                    this.i3 = ekb.b(charSequence17, textPaint9, max, M35, max, 1);
                                                } else {
                                                    int i50 = max;
                                                    try {
                                                        this.i3 = new StaticLayout(TextUtils.ellipsize(charSequence17, this.d0, max - cn.M(12.0f), TextUtils.TruncateAt.END), l8c.E0[this.H0 ? 1 : 0], i50, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        max = i50;
                                                        tk4.f(e);
                                                        if (charSequence19 instanceof Spannable) {
                                                        }
                                                        if (this.u2) {
                                                        }
                                                        this.d0 = l8c.C0[this.H0 ? 1 : 0];
                                                        charSequence23 = charSequence20;
                                                        charSequence24 = null;
                                                        Layout.Alignment alignment22 = Layout.Alignment.ALIGN_NORMAL;
                                                        if (this.u2) {
                                                        }
                                                        if (this.U1 > 0) {
                                                        }
                                                        int i2322 = max;
                                                        TextPaint textPaint622 = this.d0;
                                                        float M922 = cn.M(1.0f);
                                                        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                                                        this.h3 = ekb.b(charSequence23, textPaint622, i2322, M922, i2322, charSequence24 == null ? 1 : 2);
                                                        max = i2322;
                                                        this.l3.addAll(this.m3);
                                                        this.m3.clear();
                                                        b2 = 3;
                                                        y8b.b(this, this.h3, -2, -2, this.l3, this.m3);
                                                        this.p3 = co.update(0, (View) this, this.p3, this.h3);
                                                        z13 = xo6.a0;
                                                        StaticLayout staticLayout422 = this.C2;
                                                        if (z13) {
                                                        }
                                                        staticLayout2 = this.i3;
                                                        if (staticLayout2 != null) {
                                                        }
                                                        j0();
                                                    }
                                                }
                                            }
                                            if (charSequence19 instanceof Spannable) {
                                                try {
                                                    Spannable spannable = (Spannable) charSequence19;
                                                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                                                        if ((obj instanceof ClickableSpan) || (obj instanceof zo2) || ((this.N0 == 0 && !T() && (obj instanceof etc)) || (obj instanceof vo2) || (obj instanceof lj9) || (obj instanceof kj9) || ((obj instanceof StyleSpan) && ((StyleSpan) obj).getStyle() == 1))) {
                                                            spannable.removeSpan(obj);
                                                        }
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    staticLayout = null;
                                                    b2 = 3;
                                                    this.h3 = staticLayout;
                                                    tk4.f(e);
                                                    this.p3 = co.update(0, (View) this, this.p3, this.h3);
                                                    z13 = xo6.a0;
                                                    StaticLayout staticLayout4222 = this.C2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.i3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    j0();
                                                }
                                            }
                                            if ((!this.u2 || yxa.l1) && !P() && this.M0 != 0 && this.P0 > 1) {
                                                this.d0 = l8c.C0[this.H0 ? 1 : 0];
                                                charSequence23 = charSequence20;
                                                charSequence24 = null;
                                            } else {
                                                if ((this.u2 || yxa.l1) && !P() && charSequence20 == null) {
                                                    charSequence25 = charSequence19;
                                                    if (hh2.p0(this.j2)) {
                                                        charSequence25 = charSequence19;
                                                    }
                                                    charSequence24 = charSequence20;
                                                    charSequence23 = charSequence25;
                                                }
                                                charSequence25 = (U() || !(charSequence19 instanceof Spanned) || ((am3[]) ((Spanned) charSequence19).getSpans(0, charSequence19.length(), am3.class)).length > 0) ? TextUtils.ellipsize(charSequence19, this.d0, max - cn.M(12.0f), TextUtils.TruncateAt.END) : TextUtils.ellipsize(charSequence19, this.d0, max - cn.M(((this.O4 + 2) * this.U1) + 15), TextUtils.TruncateAt.END);
                                                charSequence24 = charSequence20;
                                                charSequence23 = charSequence25;
                                            }
                                            Layout.Alignment alignment222 = Layout.Alignment.ALIGN_NORMAL;
                                            if ((!this.u2 || yxa.l1) && !P()) {
                                                if (this.U1 > 0 && charSequence24 != null) {
                                                    max += cn.M(5.0f);
                                                }
                                                int i23222 = max;
                                                TextPaint textPaint6222 = this.d0;
                                                float M9222 = cn.M(1.0f);
                                                TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
                                                this.h3 = ekb.b(charSequence23, textPaint6222, i23222, M9222, i23222, charSequence24 == null ? 1 : 2);
                                                max = i23222;
                                            } else {
                                                if (this.U1 > 0) {
                                                    max += cn.M(((this.O4 + 2) * r0) + 3);
                                                    if (xo6.a0 && !U()) {
                                                        this.e3 -= cn.M(((this.O4 + 2) * this.U1) + 3);
                                                    }
                                                }
                                                int i51 = max;
                                                try {
                                                    this.h3 = new StaticLayout(charSequence23, this.d0, i51, alignment222, 1.0f, 0.0f, false);
                                                    max = i51;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    b2 = 3;
                                                    max = i51;
                                                    staticLayout = null;
                                                    this.h3 = staticLayout;
                                                    tk4.f(e);
                                                    this.p3 = co.update(0, (View) this, this.p3, this.h3);
                                                    z13 = xo6.a0;
                                                    StaticLayout staticLayout42222 = this.C2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.i3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    j0();
                                                }
                                            }
                                            this.l3.addAll(this.m3);
                                            this.m3.clear();
                                            b2 = 3;
                                            y8b.b(this, this.h3, -2, -2, this.l3, this.m3);
                                            this.p3 = co.update(0, (View) this, this.p3, this.h3);
                                            z13 = xo6.a0;
                                            StaticLayout staticLayout422222 = this.C2;
                                            if (z13) {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineRight = this.C2.getLineRight(0);
                                                    if (this.G2) {
                                                        lineRight = Math.min(this.B2, lineRight);
                                                    }
                                                    if (lineRight == this.B2) {
                                                        double ceil2 = Math.ceil(this.C2.getLineWidth(0));
                                                        if (this.G2) {
                                                            ceil2 = Math.min(this.B2, ceil2);
                                                        }
                                                        double d2 = this.B2;
                                                        if (ceil2 < d2) {
                                                            this.A2 = (int) (this.A2 - (d2 - ceil2));
                                                        }
                                                    }
                                                    if (this.n4) {
                                                        this.A2 = cn.M(21.0f) + this.A2;
                                                    }
                                                    int M36 = (int) (this.A2 + lineRight + cn.M(6.0f));
                                                    this.K2 = M36;
                                                    if (this.o4) {
                                                        this.L2 = cn.M(30.0f) + M36;
                                                    } else if (this.s4 == b2) {
                                                        this.L2 = cn.M(6.0f) + l8c.f1.getIntrinsicWidth() + M36;
                                                    }
                                                }
                                                StaticLayout staticLayout5 = this.h3;
                                                float f10 = 2.1474836E9f;
                                                if (staticLayout5 != null && (lineCount3 = staticLayout5.getLineCount()) > 0) {
                                                    float f11 = 2.1474836E9f;
                                                    for (int i52 = 0; i52 < lineCount3; i52++) {
                                                        f11 = Math.min(f11, this.h3.getLineLeft(i52));
                                                    }
                                                    this.e3 = (int) (this.e3 - f11);
                                                }
                                                StaticLayout staticLayout6 = this.k3;
                                                if (staticLayout6 != null && (lineCount2 = staticLayout6.getLineCount()) > 0) {
                                                    float f12 = 2.1474836E9f;
                                                    for (int i53 = 0; i53 < lineCount2; i53++) {
                                                        f12 = Math.min(f12, this.k3.getLineLeft(i53));
                                                    }
                                                    this.f3 = (int) (this.f3 - f12);
                                                }
                                                StaticLayout staticLayout7 = this.i3;
                                                if (staticLayout7 != null && (lineCount = staticLayout7.getLineCount()) > 0) {
                                                    for (int i54 = 0; i54 < lineCount; i54++) {
                                                        f10 = Math.min(f10, this.i3.getLineLeft(i54));
                                                    }
                                                    this.g3 = (int) (this.g3 - f10);
                                                }
                                                StaticLayout staticLayout8 = this.v3;
                                                if (staticLayout8 != null && staticLayout8.getLineCount() > 0) {
                                                    this.u3 = (int) (this.u3 - this.v3.getLineLeft(0));
                                                }
                                            } else {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineLeft = this.C2.getLineLeft(0);
                                                    double ceil3 = Math.ceil(this.C2.getLineWidth(0));
                                                    int M37 = cn.M(12.0f) + this.A2;
                                                    this.A2 = M37;
                                                    if (this.n4) {
                                                        this.A2 = cn.M(21.0f) + M37;
                                                    }
                                                    if (this.G2) {
                                                        ceil3 = Math.min(this.B2, ceil3);
                                                    }
                                                    boolean z36 = this.c1;
                                                    if ((z36 || this.e1 || this.f1 > 0.0f) && this.s4 == b2) {
                                                        int M38 = (int) ((((this.B2 - ceil3) + this.A2) - cn.M(6.0f)) - l8c.f1.getIntrinsicWidth());
                                                        this.K2 = M38;
                                                        this.L2 = (M38 - cn.M(6.0f)) - l8c.Z0.getIntrinsicWidth();
                                                    } else if ((z36 || this.e1 || this.f1 > 0.0f) && !this.m4 && this.s4 == 0) {
                                                        boolean z37 = this.o4;
                                                        int i55 = this.A2;
                                                        int i56 = this.B2;
                                                        if (z37) {
                                                            int M39 = (int) ((((i56 - ceil3) - lineLeft) + i55) - cn.M(24.0f));
                                                            this.K2 = M39;
                                                            this.L2 = (M39 - cn.M(6.0f)) - l8c.Z0.getIntrinsicWidth();
                                                        } else {
                                                            this.K2 = (int) ((((i56 - ceil3) + i55) - cn.M(6.0f)) - l8c.Z0.getIntrinsicWidth());
                                                        }
                                                    } else if (this.m4) {
                                                        this.K2 = (int) ((((this.B2 - ceil3) + this.A2) - cn.M(6.0f)) - l8c.c1.getIntrinsicWidth());
                                                    } else if (this.o4) {
                                                        int M40 = (int) ((((this.B2 - ceil3) - lineLeft) + this.A2) - cn.M(24.0f));
                                                        this.K2 = M40;
                                                        this.L2 = (M40 - cn.M(6.0f)) - l8c.Z0.getIntrinsicWidth();
                                                    } else {
                                                        byte b5 = this.s4;
                                                        int i57 = this.A2;
                                                        int i58 = this.B2;
                                                        if (b5 != 0) {
                                                            double M41 = ((i58 - ceil3) + i57) - cn.M(6.0f);
                                                            byte b6 = this.s4;
                                                            this.K2 = (int) (M41 - (b6 != 1 ? b6 != b2 ? l8c.e1 : l8c.f1 : l8c.d1).getIntrinsicWidth());
                                                        } else {
                                                            this.K2 = (int) ((((i58 - ceil3) + i57) - cn.M(6.0f)) - l8c.Z0.getIntrinsicWidth());
                                                        }
                                                    }
                                                    if (lineLeft == 0.0f) {
                                                        double d3 = this.B2;
                                                        if (ceil3 < d3) {
                                                            this.A2 = (int) ((d3 - ceil3) + this.A2);
                                                        }
                                                    }
                                                }
                                                StaticLayout staticLayout9 = this.h3;
                                                int i59 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                if (staticLayout9 != null && (lineCount6 = staticLayout9.getLineCount()) > 0) {
                                                    int i60 = Integer.MAX_VALUE;
                                                    int i61 = 0;
                                                    while (true) {
                                                        if (i61 >= lineCount6) {
                                                            break;
                                                        }
                                                        if (this.h3.getLineLeft(i61) != 0.0f) {
                                                            i60 = 0;
                                                            break;
                                                        } else {
                                                            i60 = Math.min(i60, (int) (max - Math.ceil(this.h3.getLineWidth(i61))));
                                                            i61++;
                                                        }
                                                    }
                                                    if (i60 != Integer.MAX_VALUE) {
                                                        this.e3 += i60;
                                                    }
                                                }
                                                StaticLayout staticLayout10 = this.i3;
                                                if (staticLayout10 != null && (lineCount5 = staticLayout10.getLineCount()) > 0) {
                                                    int i62 = Integer.MAX_VALUE;
                                                    int i63 = 0;
                                                    while (true) {
                                                        if (i63 >= lineCount5) {
                                                            break;
                                                        }
                                                        if (this.i3.getLineLeft(i63) != 0.0f) {
                                                            i62 = 0;
                                                            break;
                                                        } else {
                                                            i62 = Math.min(i62, (int) (max - Math.ceil(this.i3.getLineWidth(i63))));
                                                            i63++;
                                                        }
                                                    }
                                                    if (i62 != Integer.MAX_VALUE) {
                                                        this.g3 += i62;
                                                    }
                                                }
                                                StaticLayout staticLayout11 = this.v3;
                                                if (staticLayout11 != null && staticLayout11.getLineCount() > 0 && this.v3.getLineLeft(0) == 0.0f) {
                                                    double ceil4 = Math.ceil(this.v3.getLineWidth(0));
                                                    double d4 = max;
                                                    if (ceil4 < d4) {
                                                        this.u3 = (int) ((d4 - ceil4) + this.u3);
                                                    }
                                                }
                                                StaticLayout staticLayout12 = this.k3;
                                                if (staticLayout12 != null && (lineCount4 = staticLayout12.getLineCount()) > 0) {
                                                    for (int i64 = 0; i64 < lineCount4; i64++) {
                                                        i59 = (int) Math.min(i59, this.k3.getWidth() - this.k3.getLineRight(i64));
                                                    }
                                                    this.f3 += i59;
                                                }
                                            }
                                            staticLayout2 = this.i3;
                                            if (staticLayout2 != null && this.m2 >= 0 && staticLayout2.getText().length() > 0) {
                                                if (i7 >= 0 || (i15 = i7 + 1) >= this.i3.getText().length()) {
                                                    primaryHorizontal = this.i3.getPrimaryHorizontal(0);
                                                    primaryHorizontal2 = this.i3.getPrimaryHorizontal(1);
                                                } else {
                                                    primaryHorizontal = this.i3.getPrimaryHorizontal(i7);
                                                    primaryHorizontal2 = this.i3.getPrimaryHorizontal(i15);
                                                }
                                                int i65 = this.g3;
                                                if (primaryHorizontal >= primaryHorizontal2) {
                                                    this.F4 = (int) (i65 + primaryHorizontal);
                                                } else {
                                                    this.F4 = (int) (i65 + primaryHorizontal2 + cn.M(3.0f));
                                                }
                                            }
                                            j0();
                                        }
                                        str17 = xo6.L0(2131754089);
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
                                fi7Var4 = this.i1;
                                if (fi7Var4 != null) {
                                }
                                this.T2 = false;
                                this.U2 = false;
                                this.V2 = fi7Var4 == null && fi7Var4.z4() && this.K0 == hwc.h(this.I0).e();
                                z7 = false;
                                this.J3 = false;
                                this.e4 = false;
                                this.f4 = false;
                                this.g4 = false;
                                this.w3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.S2 = z7;
                                v1 = pq7.v1(this.I0);
                                if (this.m1 == 0) {
                                    this.C3 = true;
                                    this.S2 = true;
                                    i8 = v1.y2;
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
                    if (hh2.T(this.j2)) {
                        TLRPC.Chat chat11 = this.j2;
                        if (!chat11.megagroup) {
                            if (!chat11.creator) {
                                TLRPC.TL_chatAdminRights tL_chatAdminRights = chat11.admin_rights;
                                if (tL_chatAdminRights != null) {
                                }
                                this.o2 = null;
                                this.n2 = false;
                                str2 = "d ";
                                if (!U()) {
                                }
                                if (!this.A0) {
                                    this.B0 = true;
                                    SpannableStringBuilder spannableStringBuilder112 = new SpannableStringBuilder(charSequence6);
                                    spannableStringBuilder112.insert(0, (CharSequence) str2);
                                    pr2 pr2Var32 = new pr2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    pr2Var32.L = 1.25f;
                                    pr2Var32.M = 1.25f;
                                    pr2Var32.K = 0.9f;
                                    pr2Var32.x = 0.9f;
                                    spannableStringBuilder112.setSpan(pr2Var32, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.i1.k.action).message;
                                    if (tL_textWithEntities != null) {
                                        this.d0 = l8c.C0[this.H0 ? 1 : 0];
                                    }
                                    charSequence6 = spannableStringBuilder112;
                                }
                                if (TextUtils.isEmpty(this.L0)) {
                                }
                                str13 = "";
                                fi7Var4 = this.i1;
                                if (fi7Var4 != null) {
                                }
                                this.T2 = false;
                                this.U2 = false;
                                this.V2 = fi7Var4 == null && fi7Var4.z4() && this.K0 == hwc.h(this.I0).e();
                                z7 = false;
                                this.J3 = false;
                                this.e4 = false;
                                this.f4 = false;
                                this.g4 = false;
                                this.w3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.S2 = z7;
                                v1 = pq7.v1(this.I0);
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
                    chat = this.j2;
                    if (chat != null) {
                        if (chat.left) {
                        }
                        this.o2 = null;
                        this.n2 = false;
                        str2 = "d ";
                        if (!U()) {
                        }
                        if (!this.A0) {
                        }
                        if (TextUtils.isEmpty(this.L0)) {
                        }
                        str13 = "";
                        fi7Var4 = this.i1;
                        if (fi7Var4 != null) {
                        }
                        this.T2 = false;
                        this.U2 = false;
                        this.V2 = fi7Var4 == null && fi7Var4.z4() && this.K0 == hwc.h(this.I0).e();
                        z7 = false;
                        this.J3 = false;
                        this.e4 = false;
                        this.f4 = false;
                        this.g4 = false;
                        this.w3 = false;
                        str14 = str3;
                        str15 = str14;
                        this.S2 = z7;
                        v1 = pq7.v1(this.I0);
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
                    if (hh2.c0(chat)) {
                    }
                    str2 = "d ";
                    if (!U()) {
                    }
                    if (!this.A0) {
                    }
                    if (TextUtils.isEmpty(this.L0)) {
                    }
                    str13 = "";
                    fi7Var4 = this.i1;
                    if (fi7Var4 != null) {
                    }
                    this.T2 = false;
                    this.U2 = false;
                    this.V2 = fi7Var4 == null && fi7Var4.z4() && this.K0 == hwc.h(this.I0).e();
                    z7 = false;
                    this.J3 = false;
                    this.e4 = false;
                    this.f4 = false;
                    this.g4 = false;
                    this.w3 = false;
                    str14 = str3;
                    str15 = str14;
                    this.S2 = z7;
                    v1 = pq7.v1(this.I0);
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
                draftMessage = this.o2;
                if (draftMessage != null) {
                    if (i2 > draftMessage.date) {
                    }
                }
                if (hh2.T(this.j2)) {
                }
                chat = this.j2;
                if (chat != null) {
                }
                if (hh2.c0(chat)) {
                }
                str2 = "d ";
                if (!U()) {
                }
                if (!this.A0) {
                }
                if (TextUtils.isEmpty(this.L0)) {
                }
                str13 = "";
                fi7Var4 = this.i1;
                if (fi7Var4 != null) {
                }
                this.T2 = false;
                this.U2 = false;
                this.V2 = fi7Var4 == null && fi7Var4.z4() && this.K0 == hwc.h(this.I0).e();
                z7 = false;
                this.J3 = false;
                this.e4 = false;
                this.f4 = false;
                this.g4 = false;
                this.w3 = false;
                str14 = str3;
                str15 = str14;
                this.S2 = z7;
                v1 = pq7.v1(this.I0);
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
                i2 = fi7Var6.k.date;
            }
            if (!this.S) {
            }
            if (!this.n2) {
            }
            draftMessage = this.o2;
            if (draftMessage != null) {
            }
            if (hh2.T(this.j2)) {
            }
            chat = this.j2;
            if (chat != null) {
            }
            if (hh2.c0(chat)) {
            }
            str2 = "d ";
            if (!U()) {
            }
            if (!this.A0) {
            }
            if (TextUtils.isEmpty(this.L0)) {
            }
            str13 = "";
            fi7Var4 = this.i1;
            if (fi7Var4 != null) {
            }
            this.T2 = false;
            this.U2 = false;
            this.V2 = fi7Var4 == null && fi7Var4.z4() && this.K0 == hwc.h(this.I0).e();
            z7 = false;
            this.J3 = false;
            this.e4 = false;
            this.f4 = false;
            this.g4 = false;
            this.w3 = false;
            str14 = str3;
            str15 = str14;
            this.S2 = z7;
            v1 = pq7.v1(this.I0);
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
        if (I()) {
        }
        if (xo6.a0) {
        }
        if (this.J2) {
        }
        if (this.V2) {
        }
        if (this.c1) {
        }
        if (!this.o4) {
        }
        if (z11) {
        }
        if (this.n4) {
        }
        M7 = this.B2 - cn.M(12.0f);
        if (M7 < 0) {
        }
        if (charSequence18 instanceof String) {
        }
        if (this.G2) {
        }
        float f922 = M7;
        this.U = l8c.y0[this.H0 ? 1 : 0].measureText(charSequence18.toString()) > f922;
        if (!this.T) {
        }
        CharSequence l322 = u24.l(charSequence18, l8c.y0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
        fi7 fi7Var2222 = this.i1;
        if (fi7Var2222 == null) {
        }
        if (this.T) {
        }
        this.E2 = (this.G2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -cn.M(f3);
        this.F2 = this.C2.isRtlCharAt(0);
        this.s3 = co.update(0, (View) this, this.s3, this.C2);
        if (this.u2) {
        }
        f4 = 39.0f;
        f5 = 8.0f;
        f6 = 13.0f;
        M = cn.M(11.0f);
        this.t3 = cn.M(32.0f);
        this.P2 = cn.M(13.0f);
        this.x3 = cn.M(42.33f);
        this.F3 = cn.M(43.0f);
        this.P3 = cn.M(42.33f);
        this.Z2 = cn.M(13.0f);
        int measuredWidth4222 = getMeasuredWidth() - cn.M(this.L + 21);
        if (xo6.a0) {
        }
        this.x0.F.set(M2, M, cn.M(56.0f) + M2, cn.M(56.0f) + M);
        i11 = 0;
        while (true) {
            imageReceiverArr = this.Y1;
            if (i11 < imageReceiverArr.length) {
            }
            imageReceiverArr[i11].h0(((this.O4 + 2) * i11) + M3, ((cn.M(31.0f) + M) + (this.T ? cn.M(20.0f) : 0)) - ((this.u2 || yxa.l1 || (omdVar = this.w0) == null || omdVar.k()) ? 0 : cn.M(9.0f)), cn.M(18.0f), cn.M(18.0f));
            i11++;
        }
        i12 = measuredWidth4222;
        i13 = M;
        if (xo6.a0) {
        }
        if (this.T) {
        }
        if (!this.u2) {
            this.P2 -= cn.M(6.0f);
            this.Z2 -= cn.M(6.0f);
            if (getIsPinned()) {
            }
            if (this.w3) {
            }
            if (this.w3) {
            }
            this.K3 = z12;
            if (z12) {
            }
            if (z18) {
            }
            max = Math.max(cn.M(12.0f), i12);
            this.j3 = cn.M((!this.u2 || yxa.l1) ? 58.0f : 62.0f);
            if (!this.u2) {
                this.j3 -= cn.M(!U() ? 10.0f : 12.0f);
                U = U();
                boolean z27222 = this.u2;
                if (!U) {
                }
                if (this.T) {
                }
                this.q3 = co.update(0, (View) this, this.q3, this.v3);
                if (TextUtils.isEmpty(str19)) {
                }
                this.r3 = co.update(0, (View) this, this.r3, this.k3);
                if (!TextUtils.isEmpty(charSequence17)) {
                }
                if (charSequence19 instanceof Spannable) {
                }
                if (this.u2) {
                }
                this.d0 = l8c.C0[this.H0 ? 1 : 0];
                charSequence23 = charSequence20;
                charSequence24 = null;
                Layout.Alignment alignment2222 = Layout.Alignment.ALIGN_NORMAL;
                if (this.u2) {
                }
                if (this.U1 > 0) {
                    max += cn.M(5.0f);
                }
                int i232222 = max;
                TextPaint textPaint62222 = this.d0;
                float M92222 = cn.M(1.0f);
                TextUtils.TruncateAt truncateAt2222 = TextUtils.TruncateAt.END;
                this.h3 = ekb.b(charSequence23, textPaint62222, i232222, M92222, i232222, charSequence24 == null ? 1 : 2);
                max = i232222;
                this.l3.addAll(this.m3);
                this.m3.clear();
                b2 = 3;
                y8b.b(this, this.h3, -2, -2, this.l3, this.m3);
                this.p3 = co.update(0, (View) this, this.p3, this.h3);
                z13 = xo6.a0;
                StaticLayout staticLayout4222222 = this.C2;
                if (z13) {
                }
                staticLayout2 = this.i3;
                if (staticLayout2 != null) {
                    if (i7 >= 0) {
                    }
                    primaryHorizontal = this.i3.getPrimaryHorizontal(0);
                    primaryHorizontal2 = this.i3.getPrimaryHorizontal(1);
                    int i652 = this.g3;
                    if (primaryHorizontal >= primaryHorizontal2) {
                    }
                }
                j0();
            }
            this.j3 -= cn.M(!U() ? 10.0f : 12.0f);
            U = U();
            boolean z272222 = this.u2;
            if (!U) {
            }
            if (this.T) {
            }
            this.q3 = co.update(0, (View) this, this.q3, this.v3);
            if (TextUtils.isEmpty(str19)) {
            }
            this.r3 = co.update(0, (View) this, this.r3, this.k3);
            if (!TextUtils.isEmpty(charSequence17)) {
            }
            if (charSequence19 instanceof Spannable) {
            }
            if (this.u2) {
            }
            this.d0 = l8c.C0[this.H0 ? 1 : 0];
            charSequence23 = charSequence20;
            charSequence24 = null;
            Layout.Alignment alignment22222 = Layout.Alignment.ALIGN_NORMAL;
            if (this.u2) {
            }
            if (this.U1 > 0) {
            }
            int i2322222 = max;
            TextPaint textPaint622222 = this.d0;
            float M922222 = cn.M(1.0f);
            TextUtils.TruncateAt truncateAt22222 = TextUtils.TruncateAt.END;
            this.h3 = ekb.b(charSequence23, textPaint622222, i2322222, M922222, i2322222, charSequence24 == null ? 1 : 2);
            max = i2322222;
            this.l3.addAll(this.m3);
            this.m3.clear();
            b2 = 3;
            y8b.b(this, this.h3, -2, -2, this.l3, this.m3);
            this.p3 = co.update(0, (View) this, this.p3, this.h3);
            z13 = xo6.a0;
            StaticLayout staticLayout42222222 = this.C2;
            if (z13) {
            }
            staticLayout2 = this.i3;
            if (staticLayout2 != null) {
            }
            j0();
        }
        this.P2 -= cn.M(6.0f);
        this.Z2 -= cn.M(6.0f);
        if (getIsPinned()) {
        }
        if (this.w3) {
        }
        if (this.w3) {
        }
        this.K3 = z12;
        if (z12) {
        }
        if (z18) {
        }
        max = Math.max(cn.M(12.0f), i12);
        this.j3 = cn.M((!this.u2 || yxa.l1) ? 58.0f : 62.0f);
        if (!this.u2) {
        }
        this.j3 -= cn.M(!U() ? 10.0f : 12.0f);
        U = U();
        boolean z2722222 = this.u2;
        if (!U) {
        }
        if (this.T) {
        }
        this.q3 = co.update(0, (View) this, this.q3, this.v3);
        if (TextUtils.isEmpty(str19)) {
        }
        this.r3 = co.update(0, (View) this, this.r3, this.k3);
        if (!TextUtils.isEmpty(charSequence17)) {
        }
        if (charSequence19 instanceof Spannable) {
        }
        if (this.u2) {
        }
        this.d0 = l8c.C0[this.H0 ? 1 : 0];
        charSequence23 = charSequence20;
        charSequence24 = null;
        Layout.Alignment alignment222222 = Layout.Alignment.ALIGN_NORMAL;
        if (this.u2) {
        }
        if (this.U1 > 0) {
        }
        int i23222222 = max;
        TextPaint textPaint6222222 = this.d0;
        float M9222222 = cn.M(1.0f);
        TextUtils.TruncateAt truncateAt222222 = TextUtils.TruncateAt.END;
        this.h3 = ekb.b(charSequence23, textPaint6222222, i23222222, M9222222, i23222222, charSequence24 == null ? 1 : 2);
        max = i23222222;
        this.l3.addAll(this.m3);
        this.m3.clear();
        b2 = 3;
        y8b.b(this, this.h3, -2, -2, this.l3, this.m3);
        this.p3 = co.update(0, (View) this, this.p3, this.h3);
        z13 = xo6.a0;
        StaticLayout staticLayout422222222 = this.C2;
        if (z13) {
        }
        staticLayout2 = this.i3;
        if (staticLayout2 != null) {
        }
        j0();
    }

    public final void x() {
        TLRPC.Message message;
        fi7 fi7Var = this.i1;
        if (fi7Var == null || (message = fi7Var.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && this.a1) {
            oj2 e = oj2.e(this.I0);
            long j = this.K0;
            TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
            e.q(j, s9c.c(chatTheme), chatTheme, false);
        }
    }

    public final void y() {
        TLRPC.Chat chat = this.j2;
        boolean z = chat != null && chat.call_active && chat.call_not_empty;
        this.y2 = z;
        this.t1 = z ? 1.0f : 0.0f;
    }

    public final void z() {
        TLRPC.User a2;
        if (this.i2 != null && (a2 = pq7.v1(this.I0).a2(Long.valueOf(this.i2.id))) != null) {
            this.i2 = a2;
        }
        this.s1 = V() ? 1.0f : 0.0f;
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lwb.A1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public cm3(Context context, boolean z) {
        this(null, context, z, hwc.w0, null);
    }
}
