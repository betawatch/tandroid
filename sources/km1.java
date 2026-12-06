// default package

import android.R;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AlignmentSpan;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class km1 extends mg0 implements qs3, ut7, yo5 {
    public static final HashMap x2;
    public float A0;
    public StaticLayout A1;
    public float B0;
    public float B1;
    public boolean C0;
    public StaticLayout C1;
    public boolean D0;
    public float D1;
    public boolean E;
    public final xb9 E0;
    public final TextPaint E1;
    public boolean F;
    public float F0;
    public final TextPaint F1;
    public boolean G;
    public float G0;
    public final TextPaint G1;
    public final int H;
    public o2b H0;
    public TLRPC.Document H1;
    public final ImageReceiver I;
    public axc I0;
    public TLRPC.VideoSize I1;
    public Drawable J;
    public boolean J0;
    public final RadialProgress2 J1;
    private Path K;
    public float K0;
    public int K1;
    public final uc0 L;
    public float L0;
    public boolean L1;
    public StaticLayout M;
    public float M0;
    public RectF M1;
    public int N;
    public final RectF N0;
    public final gf1 N1;
    public int O;
    public mmb O0;
    public boolean O1;
    public StaticLayout P;
    public k97 P0;
    public ColorMatrixColorFilter P1;
    public int Q;
    public int Q0;
    public CornerPathEffect Q1;
    public int R;
    public CharSequence R0;
    private Path R1;
    public int S;
    public n15 S0;
    public hsb S1;
    public int T;
    public int T0;
    public final View T1;
    public int U;
    public int U0;
    private Path U1;
    public int V;
    public Paint V0;
    public final s2b V1;
    public boolean W;
    public TextPaint W0;
    public int W1;
    public final ArrayList X0;
    public final ArrayList X1;
    public final ArrayList Y0;
    public rd Y1;
    private Path Z0;
    public boolean Z1;
    public boolean a0;
    public int a1;
    public int a2;
    public RadialProgressView b0;
    public int b1;
    public TLRPC.TL_messageActionStarGiftOnchainOffer b2;
    public float c0;
    public final RectF c1;
    public boolean c2;
    public final jeb d0;
    public boolean d1;
    public int d2;
    public int e;
    public boolean e0;
    public boolean e1;
    public boolean e2;
    public int f;
    public boolean f0;
    public hm1 f1;
    public t15 f2;
    public boolean g0;
    public final nvb g1;
    public float g2;
    public final z51 h;
    public boolean h0;
    public int h1;
    public final Paint h2;
    public boolean i0;
    public int i1;
    public boolean i2;
    public int j0;
    public StaticLayout j1;
    public View.OnClickListener j2;
    public boolean k0;
    public Paint k1;
    public int k2;
    public int l0;
    public hsb l1;
    private final Path l2;
    public boolean m0;
    public StaticLayout m1;
    public final float[] m2;
    public lf6 n;
    public w5c n0;
    public boolean n1;
    public final float[] n2;
    public final RectF o0;
    public boolean o1;
    private final Path o2;
    public final ArrayList p0;
    public int p1;
    public final int[] p2;
    public final Stack q0;
    public final zm q1;
    public int q2;
    public final boolean r;
    public qm r0;
    public uo3 r1;
    public SpannableStringBuilder r2;
    public View s;
    public TextPaint s0;
    public im1 s1;
    public boolean s2;
    public float t0;
    public int t1;
    public Runnable t2;
    public float u0;
    public int u1;
    public PorterDuffColorFilter u2;
    public int v0;
    public int v1;
    public int v2;
    public final int w;
    public boolean w0;
    public hsb w1;
    public final jm1 w2;
    public URLSpan x;
    public sr5 x0;
    public StaticLayout x1;
    public axa y;
    public float y0;
    public boolean y1;
    public float z0;
    public TextPaint z1;

    static {
        HashMap hashMap = new HashMap();
        x2 = hashMap;
        f10.r(1, hashMap, "1⃣", 3, "2⃣");
        f10.r(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public km1(nvb nvbVar, Context context, boolean z) {
        super(context);
        this.h = new z51(this);
        int i = uic.t0;
        this.H = i;
        jeb jebVar = new jeb(null, false);
        this.d0 = jebVar;
        this.m0 = true;
        this.o0 = new RectF();
        this.p0 = new ArrayList();
        this.q0 = new Stack();
        this.E0 = new xb9(this);
        this.N0 = new RectF();
        this.T0 = -1;
        this.U0 = -1;
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new Path();
        this.c1 = new RectF();
        this.d1 = true;
        this.e1 = false;
        this.n1 = false;
        this.o1 = false;
        this.q1 = new zm(this, 0L, 320L, n63.h);
        this.y1 = true;
        TextPaint textPaint = new TextPaint(1);
        this.E1 = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.F1 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.G1 = textPaint3;
        this.J1 = new RadialProgress2(this, null);
        this.N1 = new gf1((Object) this, (byte) 3);
        this.U1 = new Path();
        this.X1 = new ArrayList();
        this.a2 = -1;
        this.d2 = -1;
        this.h2 = new Paint(1);
        this.l2 = new Path();
        this.m2 = new float[8];
        this.n2 = new float[8];
        this.o2 = new Path();
        this.p2 = new int[]{R.attr.state_enabled, R.attr.state_pressed};
        this.w2 = new jm1(this);
        jebVar.a = false;
        this.r = z;
        this.g1 = nvbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.q0(ul.u / 2);
        this.L = new uc0((nvb) null);
        this.w = ss3.q(i).k();
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        View view = new View(context);
        this.T1 = view;
        view.setBackground(svb.f0(svb.r1(0.1f, -16777216), 7, ul.M(16.0f)));
        view.setVisibility(8);
        addView(view);
        s2b s2bVar = new s2b(10);
        this.V1 = s2bVar;
        s2bVar.N = 100;
        s2bVar.I = false;
        s2bVar.L = true;
        s2bVar.G = false;
        s2bVar.J = true;
        s2bVar.H = true;
        s2bVar.r = (byte) 1;
        s2bVar.w = 0.98f;
        s2bVar.v = 0.98f;
        s2bVar.u = 0.98f;
        s2bVar.g = false;
        s2bVar.o = 0.0f;
        s2bVar.x = (short) 750;
        s2bVar.y = (short) 750;
        s2bVar.c();
    }

    public static SpannableStringBuilder G(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ul.H2(str, false, ul.M(6.0f), -ul.M(1.3f), 0.8f, org.telegram.messenger.beta.R.drawable.floating_check));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new qh3(ul.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            cm1.j();
            spannableStringBuilder.setSpan(cm1.g(ul.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static float a0(StaticLayout staticLayout) {
        float f = 0.0f;
        for (int i = 0; i < staticLayout.getLineCount(); i++) {
            float ceil = (int) Math.ceil(staticLayout.getLineWidth(i));
            if (ceil > f) {
                f = ceil;
            }
        }
        return f;
    }

    private float getWalletActionTop() {
        return ul.M(11.0f) + this.S + this.O;
    }

    private void setStarsPaused(boolean z) {
        s2b s2bVar = this.V1;
        boolean z2 = s2bVar.g;
        ArrayList arrayList = s2bVar.n;
        if (z == z2) {
            return;
        }
        s2bVar.g = z;
        if (z) {
            s2bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            r2b r2bVar = (r2b) arrayList.get(i);
            r2bVar.a = (System.currentTimeMillis() - s2bVar.Q) + r2bVar.a;
        }
        invalidate();
    }

    public final boolean A(float f, int i) {
        xb9 xb9Var = this.E0;
        if (!xb9Var.H) {
            return false;
        }
        float y = getY() + xb9Var.c;
        return y > f && (y + ((float) xb9Var.m)) - ((float) ul.M(16.0f)) < ((float) i);
    }

    public final void B() {
        SpannableStringBuilder spannableStringBuilder;
        int M = this.i1 - ul.M(16.0f);
        float M2 = ul.M(14.0f);
        TextPaint textPaint = this.E1;
        textPaint.setTextSize(M2);
        float M3 = ul.M(13.0f);
        TextPaint textPaint2 = this.F1;
        textPaint2.setTextSize(M3);
        TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.P0.k.action;
        int i = tL_messageActionGiftCode.months;
        TLRPC.Chat M0 = qh7.s1(this.H).M0(Long.valueOf(-ai3.n(tL_messageActionGiftCode.boost_peer)));
        String str = M0 == null ? null : M0.title;
        boolean z = tL_messageActionGiftCode.via_giveaway;
        String M02 = tL_messageActionGiftCode.unclaimed ? fg6.M0(2131753162, "BoostingUnclaimedPrize") : fg6.M0(2131753528, "BoostingCongratulations");
        String G = i == 12 ? fg6.G(1, "BoldYears", new Object[0]) : fg6.G(i, "BoldMonths", new Object[0]);
        if (!z) {
            spannableStringBuilder = new SpannableStringBuilder(ul.U2(str == null ? fg6.M0(2131753296, null) : fg6.a0("BoostingReceivedGiftFrom", null, 2131753297, str)));
            spannableStringBuilder.append((CharSequence) "\n\n");
            ez6.s(null, null, 2131753298, new Object[]{G}, spannableStringBuilder);
        } else if (tL_messageActionGiftCode.unclaimed) {
            spannableStringBuilder = new SpannableStringBuilder(ul.U2(fg6.a0(null, null, 2131753152, str)));
            spannableStringBuilder.append((CharSequence) "\n\n");
            ez6.s(null, null, 2131753161, new Object[]{G}, spannableStringBuilder);
        } else {
            spannableStringBuilder = new SpannableStringBuilder(ul.U2(fg6.a0(null, null, 2131753293, str)));
            spannableStringBuilder.append((CharSequence) "\n\n");
            ez6.s(null, null, 2131753294, new Object[]{G}, spannableStringBuilder);
        }
        String M03 = fg6.M0(2131753295, "BoostingReceivedGiftOpenBtn");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M02);
        valueOf.setSpan(new vfc(ul.o()), 0, valueOf.length(), 33);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        this.j1 = new StaticLayout(valueOf, textPaint, M, alignment, 1.1f, 0.0f, false);
        this.m1 = null;
        this.l1 = null;
        im1 im1Var = this.s1;
        if (im1Var != null) {
            um.release(im1Var.i, im1Var.h);
        }
        im1 im1Var2 = new im1(this);
        this.s1 = im1Var2;
        im1Var2.a(M, textPaint2, spannableStringBuilder);
        SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
        valueOf2.setSpan(new vfc(ul.o()), 0, valueOf2.length(), 33);
        this.o1 = false;
        this.p1 = 0;
        this.w1 = null;
        StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) Q("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
        this.x1 = staticLayout;
        this.y1 = true;
        this.D1 = a0(staticLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    public final void E(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        ?? r4;
        int i3;
        int a;
        CharSequence charSequence4 = charSequence2;
        int M = i2 - ul.M(16.0f);
        k97 k97Var = this.P0;
        if (k97Var != null && k97Var.D == 30) {
            M -= ul.M(16.0f);
        }
        int i4 = M;
        if (charSequence != null) {
            k97 k97Var2 = this.P0;
            TextPaint textPaint = this.E1;
            if (k97Var2 == null || k97Var2.D != 30) {
                textPaint.setTextSize(ul.M(16.0f));
            } else {
                textPaint.setTextSize(ul.M(14.0f));
            }
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new vfc(ul.o()), 0, valueOf.length(), 33);
            r4 = 0;
            this.j1 = new StaticLayout(valueOf, textPaint, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            r4 = 0;
            this.j1 = null;
        }
        this.m1 = null;
        if (spannableStringBuilder != null) {
            hsb hsbVar = new hsb(spannableStringBuilder, 10.0f, null);
            this.l1 = hsbVar;
            hsbVar.a.linkColor = -1;
        } else {
            this.l1 = null;
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        TextPaint textPaint2 = this.F1;
        if (tL_messageActionStarGiftOnchainOffer != null) {
            textPaint2.setTextSize(Q("paintChatActionText").getTextSize());
        } else {
            k97 k97Var3 = this.P0;
            if (k97Var3 != null) {
                if (k97Var3.D == 35) {
                    textPaint2.setTextSize(ul.M(14.3f));
                } else if (Y() || (i3 = this.P0.D) == 30 || i3 == 18 || i3 == 31 || i3 == 37 || i3 == 33) {
                    textPaint2.setTextSize(ul.M(13.0f));
                }
            }
            textPaint2.setTextSize(ul.M(15.0f));
        }
        int M2 = i4 - ul.M(12.0f);
        k97 k97Var4 = this.P0;
        if (k97Var4 != null && k97Var4.D == 22 && k97.B0(k97Var4.k) >= 0 && (a = uk5.a(charSequence4, textPaint2)) < M2 && a > M2 / 5.0f) {
            M2 = a;
        }
        im1 im1Var = this.s1;
        if (charSequence4 == 0) {
            if (im1Var != null) {
                um.release(im1Var.i, im1Var.h);
                this.s1 = null;
            }
            this.o1 = r4;
        } else {
            if (im1Var == null) {
                this.s1 = new im1(this);
            }
            try {
                charSequence4 = yx3.m(charSequence4, textPaint2.getFontMetricsInt(), r4, null, r4);
            } catch (Exception unused) {
            }
            this.s1.a(M2, textPaint2, charSequence4);
            if (!z || this.s1.d.getLineCount() <= 3) {
                this.o1 = r4;
                this.q1.f(true, true);
                this.p1 = r4;
            } else {
                this.o1 = !this.n1;
                this.p1 = this.s1.d.getLineBottom(2);
                this.w1 = new hsb(fg6.M0(2131750217, null), textPaint2.getTextSize() / ul.p, ul.o());
                int lineBottom = this.s1.d.getLineBottom(2);
                this.u1 = lineBottom;
                this.v1 = lineBottom - this.s1.d.getLineTop(2);
                this.t1 = (int) this.s1.d.getLineRight(2);
            }
            if (this.o1) {
                int lineEnd = this.s1.d.getLineEnd(2) - 1;
                im1 im1Var2 = this.s1;
                CharSequence charSequence5 = charSequence4;
                if (lineEnd >= 0) {
                    charSequence5 = charSequence4.subSequence(r4, lineEnd);
                }
                im1Var2.a(M2, textPaint2, charSequence5);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new vfc(ul.o()), r4, valueOf2.length(), 33);
            boolean z3 = true;
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) Q("paintChatActionText"), i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.x1 = staticLayout;
            if (!z2 || this.o1) {
                z3 = r4;
            }
            this.y1 = z3;
            this.D1 = a0(staticLayout);
        } else {
            this.x1 = null;
            this.y1 = r4;
            this.D1 = 0.0f;
        }
        if (str == null) {
            this.R1 = null;
            this.S1 = null;
            return;
        }
        if (this.Q1 == null) {
            this.Q1 = new CornerPathEffect(ul.M(5.0f));
        }
        if (this.R1 == null) {
            Path path = new Path();
            this.R1 = path;
            t15.d(path, 1.35f, r4);
        }
        hsb hsbVar2 = new hsb(str, i, ul.o());
        this.S1 = hsbVar2;
        hsbVar2.p = ul.M(62.0f);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:12|(1:14)|15|(28:17|(2:19|(2:23|(21:25|26|(3:28|(3:30|(1:32)|33)|34)(1:97)|35|(1:37)(1:96)|38|39|(2:43|(2:45|(1:49)))|50|(1:95)(1:56)|57|(1:59)|60|(4:78|79|(5:81|82|(1:84)|85|86)|92)|64|(1:66)|67|(1:69)(1:77)|70|71|(2:73|74)(1:76))))|98|26|(0)(0)|35|(0)(0)|38|39|(3:41|43|(0))|50|(1:52)|95|57|(0)|60|(1:62)|78|79|(0)|92|64|(0)|67|(0)(0)|70|71|(0)(0))|99|26|(0)(0)|35|(0)(0)|38|39|(0)|50|(0)|95|57|(0)|60|(0)|78|79|(0)|92|64|(0)|67|(0)(0)|70|71|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0193, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0194, code lost:
    
        if4.g(r0, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(int i, CharSequence charSequence) {
        TextPaint textPaint;
        int i2;
        CharSequence charSequence2;
        CharSequence charSequence3;
        k97 k97Var;
        StaticLayout staticLayout;
        k97 k97Var2;
        int lineCount;
        hm1 hm1Var;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int M = i - ul.M(30.0f);
        if (this.i0) {
            M -= ul.M(64.0f);
        }
        if (X()) {
            M = Math.min(M - ul.M(this.i0 ? 28.0f : 82.0f), ul.M(272.0f));
        }
        if (M < 0) {
            return;
        }
        int i3 = this.k2;
        if (i3 > 0) {
            M = Math.min(i3, M);
        }
        int i4 = M;
        this.d1 = true;
        if (!X()) {
            k97 k97Var3 = this.P0;
            if (k97Var3 != null) {
                int i5 = k97Var3.D;
                if (i5 != 34 && i5 != 35) {
                    if (k97Var3.s2) {
                        textPaint = (TextPaint) Q("paintChatActionText2");
                        textPaint.linkColor = textPaint.getColor();
                        if (X()) {
                            if (charSequence instanceof Spannable) {
                                Spannable spannable = (Spannable) charSequence;
                                for (vx3 vx3Var : (vx3[]) spannable.getSpans(0, spannable.length(), vx3.class)) {
                                    spannable.removeSpan(vx3Var);
                                }
                            }
                            charSequence2 = yx3.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
                        } else {
                            charSequence2 = charSequence;
                        }
                        TextPaint textPaint2 = textPaint;
                        charSequence3 = charSequence2;
                        this.M = new StaticLayout(charSequence2, textPaint2, i4, X() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                        this.P = null;
                        k97Var = this.P0;
                        if (k97Var != null && (message = k97Var.k) != null) {
                            messageAction = message.action;
                            if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                                TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction;
                                if (!tL_messageActionSuggestedPostApproval.rejected && !tL_messageActionSuggestedPostApproval.balance_too_low) {
                                    this.P = new StaticLayout(yx3.n(ul.U2(fg6.M0(2131743961, null)), textPaint2.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint2, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                }
                            }
                        }
                        this.r0 = um.update(0, this, (this.r || (hm1Var = this.f1) == null || hm1Var.f()) ? false : true, this.r0, this.M);
                        this.O = 0;
                        this.N = 0;
                        this.Q = 0;
                        staticLayout = this.P;
                        if (staticLayout != null) {
                            int height = staticLayout.getHeight();
                            this.Q = height;
                            this.Q = ul.M(12.0f) + height;
                        }
                        k97Var2 = this.P0;
                        if (k97Var2 != null || !k97Var2.j2) {
                            lineCount = this.M.getLineCount();
                            for (i2 = 0; i2 < lineCount; i2++) {
                                try {
                                    float lineWidth = this.M.getLineWidth(i2);
                                    float f = i4;
                                    if (lineWidth > f) {
                                        lineWidth = f;
                                    }
                                    this.O = (int) Math.max(this.O, Math.ceil(this.M.getLineBottom(i2)));
                                    this.N = (int) Math.max(this.N, Math.ceil(lineWidth));
                                } catch (Exception e) {
                                    if4.g(e, true);
                                    return;
                                }
                            }
                        }
                        this.R = (i - this.N) / 2;
                        int M2 = ul.M(7.0f);
                        this.S = M2;
                        if (this.P != null) {
                            this.S = to9.w(11.0f, this.Q, M2);
                        }
                        this.T = (i - (X() ? this.N : this.M.getWidth())) / 2;
                        this.U = (i - i4) / 2;
                        Stack stack = this.q0;
                        ArrayList arrayList = this.p0;
                        stack.addAll(arrayList);
                        arrayList.clear();
                        if (charSequence3 instanceof Spannable) {
                            StaticLayout staticLayout2 = this.M;
                            int i6 = this.R;
                            axa.a(this, staticLayout2, i6, i6 + this.N, (Spannable) charSequence3, stack, arrayList, null);
                            return;
                        }
                        return;
                    }
                }
            }
            textPaint = (TextPaint) Q("paintChatActionText");
            textPaint.linkColor = textPaint.getColor();
            if (X()) {
            }
            TextPaint textPaint22 = textPaint;
            charSequence3 = charSequence2;
            this.M = new StaticLayout(charSequence2, textPaint22, i4, X() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.P = null;
            k97Var = this.P0;
            if (k97Var != null) {
                messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                }
            }
            this.r0 = um.update(0, this, (this.r || (hm1Var = this.f1) == null || hm1Var.f()) ? false : true, this.r0, this.M);
            this.O = 0;
            this.N = 0;
            this.Q = 0;
            staticLayout = this.P;
            if (staticLayout != null) {
            }
            k97Var2 = this.P0;
            if (k97Var2 != null) {
            }
            lineCount = this.M.getLineCount();
            while (i2 < lineCount) {
            }
            this.R = (i - this.N) / 2;
            int M22 = ul.M(7.0f);
            this.S = M22;
            if (this.P != null) {
            }
            this.T = (i - (X() ? this.N : this.M.getWidth())) / 2;
            this.U = (i - i4) / 2;
            Stack stack2 = this.q0;
            ArrayList arrayList2 = this.p0;
            stack2.addAll(arrayList2);
            arrayList2.clear();
            if (charSequence3 instanceof Spannable) {
            }
        }
        textPaint = (TextPaint) Q("paintChatActionText3");
        textPaint.linkColor = textPaint.getColor();
        if (X()) {
        }
        TextPaint textPaint222 = textPaint;
        charSequence3 = charSequence2;
        this.M = new StaticLayout(charSequence2, textPaint222, i4, X() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.P = null;
        k97Var = this.P0;
        if (k97Var != null) {
        }
        this.r0 = um.update(0, this, (this.r || (hm1Var = this.f1) == null || hm1Var.f()) ? false : true, this.r0, this.M);
        this.O = 0;
        this.N = 0;
        this.Q = 0;
        staticLayout = this.P;
        if (staticLayout != null) {
        }
        k97Var2 = this.P0;
        if (k97Var2 != null) {
        }
        lineCount = this.M.getLineCount();
        while (i2 < lineCount) {
        }
        this.R = (i - this.N) / 2;
        int M222 = ul.M(7.0f);
        this.S = M222;
        if (this.P != null) {
        }
        this.T = (i - (X() ? this.N : this.M.getWidth())) / 2;
        this.U = (i - i4) / 2;
        Stack stack22 = this.q0;
        ArrayList arrayList22 = this.p0;
        stack22.addAll(arrayList22);
        arrayList22.clear();
        if (charSequence3 instanceof Spannable) {
        }
    }

    public final void H(Canvas canvas, boolean z) {
        km1 km1Var;
        Paint paint;
        Paint paint2;
        nvb nvbVar;
        float f;
        float f2;
        float f3;
        float f4;
        nvb nvbVar2;
        Paint paint3;
        Paint paint4;
        int i;
        int i2;
        Canvas canvas2;
        float f5;
        float f6;
        float f7;
        RectF rectF;
        int i3;
        im1 im1Var;
        int M;
        RectF rectF2;
        ArrayList arrayList;
        int i4;
        int i5;
        Paint paint5;
        int i6;
        float f8;
        ArrayList arrayList2;
        StaticLayout staticLayout;
        int i7;
        int i8;
        int i9;
        int i10;
        km1 km1Var2 = this;
        if (km1Var2.r) {
            if (km1Var2.S() && !z) {
                return;
            }
            if (!km1Var2.S() && z) {
                return;
            }
        }
        Paint Q = km1Var2.Q("paintChatActionBackground");
        Paint Q2 = km1Var2.Q("paintChatActionBackgroundDarken");
        km1Var2.s0 = (TextPaint) km1Var2.Q("paintChatActionText");
        int i11 = km1Var2.T0;
        nvb nvbVar3 = km1Var2.g1;
        if (i11 >= 0) {
            int w0 = svb.w0(i11, nvbVar3);
            if (km1Var2.V0 == null) {
                Paint paint6 = new Paint(1);
                km1Var2.V0 = paint6;
                paint6.setColor(w0);
                TextPaint textPaint = new TextPaint(1);
                km1Var2.W0 = textPaint;
                textPaint.setTypeface(ul.o());
                km1Var2.W0.setTextSize(ul.M(Math.max(16, fma.R0) - 2));
                km1Var2.W0.setColor(svb.w0(km1Var2.U0, nvbVar3));
            }
            Q = km1Var2.V0;
            km1Var2.s0 = km1Var2.W0;
        }
        if (km1Var2.d1) {
            km1Var2.d1 = false;
            km1Var2.a1 = km1Var2.getWidth();
            km1Var2.b1 = 0;
            Path path = km1Var2.Z0;
            StaticLayout staticLayout2 = km1Var2.M;
            int measuredWidth = km1Var2.getMeasuredWidth() / 2;
            int M2 = ul.M(4.0f);
            f2 = 6.0f;
            ArrayList arrayList3 = km1Var2.X0;
            arrayList3.clear();
            int lineCount = staticLayout2 == null ? 0 : staticLayout2.getLineCount();
            f3 = 8.0f;
            int M3 = ul.M(11.0f);
            f = 4.0f;
            int M4 = ul.M(8.0f);
            int i12 = 0;
            f4 = 2.0f;
            int i13 = 0;
            while (i12 < lineCount) {
                nvb nvbVar4 = nvbVar3;
                int ceil = (int) Math.ceil(staticLayout2.getLineWidth(i12));
                if (i12 == 0 || (i10 = i13 - ceil) <= 0) {
                    i8 = ceil;
                } else {
                    i8 = ceil;
                    if (i10 <= (M3 * 1.5f) + M4) {
                        i9 = i13;
                        i12 = xg4.g(i9, i12, 1, arrayList3);
                        i13 = i9;
                        nvbVar3 = nvbVar4;
                    }
                }
                i9 = i8;
                i12 = xg4.g(i9, i12, 1, arrayList3);
                i13 = i9;
                nvbVar3 = nvbVar4;
            }
            nvbVar = nvbVar3;
            for (int i14 = lineCount - 2; i14 >= 0; i14--) {
                int intValue = ((Integer) arrayList3.get(i14)).intValue();
                int i15 = i13 - intValue;
                if (i15 > 0) {
                    i7 = intValue;
                    if (i15 <= (M3 * 1.5f) + M4) {
                        arrayList3.set(i14, Integer.valueOf(i13));
                    }
                } else {
                    i7 = intValue;
                }
                i13 = i7;
                arrayList3.set(i14, Integer.valueOf(i13));
            }
            int M5 = ul.M(3.0f);
            int M6 = ul.M(6.0f);
            int i16 = M3 - M5;
            ArrayList arrayList4 = km1Var2.Y0;
            arrayList4.clear();
            path.reset();
            float f9 = measuredWidth;
            path.moveTo(f9, M2);
            int i17 = i13;
            int i18 = 0;
            int i19 = 0;
            while (true) {
                rectF2 = km1Var2.c1;
                if (i19 >= lineCount) {
                    break;
                }
                int intValue2 = ((Integer) arrayList3.get(i19)).intValue();
                int lineBottom = staticLayout2.getLineBottom(i19);
                int i20 = lineCount;
                int i21 = i20 - 1;
                if (i19 < i21) {
                    paint5 = Q2;
                    i6 = ((Integer) arrayList3.get(i19 + 1)).intValue();
                } else {
                    paint5 = Q2;
                    i6 = 0;
                }
                int i22 = lineBottom - i18;
                if (i19 == 0 || intValue2 > i17) {
                    i22 = ul.M(3.0f) + i22;
                }
                if (i19 == i21 || intValue2 > i6) {
                    i22 = ul.M(3.0f) + i22;
                }
                Paint paint7 = Q;
                float f10 = (intValue2 / 2.0f) + f9;
                int i23 = (i19 == i21 || intValue2 >= i6 || i19 == 0 || intValue2 >= i17) ? M4 : M6;
                if (i19 == 0 || intValue2 > i17) {
                    f8 = f10;
                    arrayList2 = arrayList3;
                    staticLayout = staticLayout2;
                    rectF2.set((f8 - M5) - M3, M2, f8 + i16, (M3 << 1) + M2);
                    z();
                    path.arcTo(rectF2, -90.0f, 90.0f);
                } else {
                    f8 = f10;
                    if (intValue2 < i17) {
                        float f11 = f8 + i16;
                        staticLayout = staticLayout2;
                        arrayList2 = arrayList3;
                        rectF2.set(f11, M2, (i23 << 1) + f11, r13 + M2);
                        z();
                        path.arcTo(rectF2, -90.0f, -90.0f);
                    } else {
                        arrayList2 = arrayList3;
                        staticLayout = staticLayout2;
                    }
                }
                M2 += i22;
                if (i19 != i21 && intValue2 < i6) {
                    M2 -= ul.M(3.0f);
                    i22 -= ul.M(3.0f);
                }
                if (i19 != 0 && intValue2 < i17) {
                    M2 -= ul.M(3.0f);
                    i22 -= ul.M(3.0f);
                }
                arrayList4.add(Integer.valueOf(i22));
                if (i19 == i21 || intValue2 > i6) {
                    rectF2.set((f8 - M5) - M3, M2 - (M3 << 1), f8 + i16, M2);
                    z();
                    path.arcTo(rectF2, 0.0f, 90.0f);
                } else if (intValue2 < i6) {
                    float f12 = f8 + i16;
                    rectF2.set(f12, M2 - r0, (i23 << 1) + f12, M2);
                    z();
                    path.arcTo(rectF2, 180.0f, -90.0f);
                }
                i19++;
                km1Var2 = this;
                i17 = intValue2;
                i18 = lineBottom;
                lineCount = i20;
                Q2 = paint5;
                Q = paint7;
                staticLayout2 = staticLayout;
                arrayList3 = arrayList2;
            }
            paint = Q;
            paint2 = Q2;
            ArrayList arrayList5 = arrayList3;
            StaticLayout staticLayout3 = staticLayout2;
            int i24 = lineCount - 1;
            int i25 = i24;
            while (i25 >= 0) {
                if (i25 != 0) {
                    arrayList = arrayList5;
                    i4 = ((Integer) arrayList.get(i25 - 1)).intValue();
                } else {
                    arrayList = arrayList5;
                    i4 = 0;
                }
                int intValue3 = ((Integer) arrayList.get(i25)).intValue();
                int intValue4 = i25 != i24 ? ((Integer) arrayList.get(i25 + 1)).intValue() : 0;
                StaticLayout staticLayout4 = staticLayout3;
                staticLayout4.getLineBottom(i25);
                float f13 = measuredWidth - (intValue3 / 2);
                int i26 = (i25 == i24 || intValue3 >= intValue4 || i25 == 0 || intValue3 >= i4) ? M4 : M6;
                if (i25 == i24 || intValue3 > intValue4) {
                    arrayList5 = arrayList;
                    i5 = i24;
                    staticLayout3 = staticLayout4;
                    rectF2.set(f13 - i16, M2 - (M3 << 1), M5 + f13 + M3, M2);
                    z();
                    path.arcTo(rectF2, 90.0f, 90.0f);
                } else if (intValue3 < intValue4) {
                    float f14 = f13 - i16;
                    arrayList5 = arrayList;
                    i5 = i24;
                    staticLayout3 = staticLayout4;
                    rectF2.set(f14 - (i26 << 1), M2 - r2, f14, M2);
                    z();
                    path.arcTo(rectF2, 90.0f, -90.0f);
                } else {
                    arrayList5 = arrayList;
                    i5 = i24;
                    staticLayout3 = staticLayout4;
                }
                M2 -= ((Integer) arrayList4.get(i25)).intValue();
                if (i25 == 0 || intValue3 > i4) {
                    rectF2.set(f13 - i16, M2, f13 + M5 + M3, (M3 << 1) + M2);
                    z();
                    path.arcTo(rectF2, 180.0f, 90.0f);
                } else if (intValue3 < i4) {
                    float f15 = f13 - i16;
                    rectF2.set(f15 - (i26 << 1), M2, f15, r13 + M2);
                    z();
                    path.arcTo(rectF2, 0.0f, -90.0f);
                }
                i25--;
                i24 = i5;
            }
            path.close();
            int measuredWidth2 = getMeasuredWidth() / 2;
            if (!X() || Y()) {
                km1Var = this;
            } else {
                float f16 = measuredWidth2;
                km1Var = this;
                rectF2.left = (f16 - (km1Var.N / 2.0f)) - ul.M(17.0f);
                rectF2.top = M2;
                rectF2.right = (km1Var.N / 2.0f) + f16 + ul.M(17.0f);
                rectF2.bottom = ul.M(28.0f) + M2 + km1Var.O + km1Var.Q;
                km1Var.Z0.reset();
                km1Var.Z0.addRoundRect(rectF2, ul.M(15.0f), ul.M(15.0f), Path.Direction.CW);
                km1Var.Z0.close();
            }
        } else {
            km1Var = km1Var2;
            paint = Q;
            paint2 = Q2;
            nvbVar = nvbVar3;
            f = 4.0f;
            f2 = 6.0f;
            f3 = 8.0f;
            f4 = 2.0f;
        }
        if (!km1Var.w0) {
            km1Var.v0 = ((ViewGroup) km1Var.getParent()).getMeasuredHeight();
        }
        if (nvbVar != null) {
            nvbVar2 = nvbVar;
            nvbVar2.c(km1Var.u0, km1Var.t0 + ul.M(f), km1Var.getMeasuredWidth(), km1Var.v0);
        } else {
            nvbVar2 = nvbVar;
            svb.q(km1Var.u0, km1Var.t0 + ul.M(f), km1Var.getMeasuredWidth(), km1Var.v0);
        }
        boolean z2 = km1Var instanceof ks1;
        float f17 = (!z2 || svb.i1(nvbVar2)) ? 1.0f : 0.75f;
        if (!z || (km1Var.getAlpha() == 1.0f && !z2)) {
            paint3 = paint2;
            paint4 = paint;
            if (z2) {
                i = paint4.getAlpha();
                i2 = paint3.getAlpha();
                paint4.setAlpha((int) (i * f17));
                paint3.setAlpha((int) (i2 * f17));
            } else {
                i = -1;
                i2 = -1;
            }
        } else {
            i = paint.getAlpha();
            i2 = paint2.getAlpha();
            paint4 = paint;
            paint4.setAlpha((int) (km1Var.getAlpha() * i * f17));
            paint3 = paint2;
            paint3.setAlpha((int) (km1Var.getAlpha() * i2 * f17));
        }
        k97 k97Var = km1Var.P0;
        Paint paint8 = km1Var.h2;
        if (k97Var == null || !k97Var.j2) {
            canvas2 = canvas;
            canvas2.drawPath(km1Var.Z0, paint4);
            if (km1Var.S() && paint3.getAlpha() > 0) {
                canvas2.drawPath(km1Var.Z0, paint3);
            }
            if (km1Var.g2 > 0.0f) {
                int alpha = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (km1Var.getAlpha() * alpha));
                }
                canvas2.drawPath(km1Var.Z0, paint8);
                paint8.setAlpha(alpha);
            }
        } else {
            canvas2 = canvas;
        }
        if (km1Var.U()) {
            int width = km1Var.getWidth();
            km1Var.I0.getClass();
            float M7 = (width - ul.M(206.0f)) / f4;
            float walletActionTop = km1Var.getWalletActionTop();
            km1Var.I0.getClass();
            float M8 = ul.M(206.0f) + M7;
            if (km1Var.I0.q0 == null) {
                M = ul.M(140.0f);
                f5 = 140.0f;
                f6 = 20.0f;
            } else {
                f5 = 140.0f;
                f6 = 20.0f;
                M = ul.M(150.0f) + ((int) Math.ceil(r13.q0.h()));
            }
            RectF rectF3 = km1Var.N0;
            rectF3.set(M7, walletActionTop, M8, M + walletActionTop);
            canvas2.save();
            km1Var.I0.c(canvas2, M7, walletActionTop);
            canvas2.drawRoundRect(rectF3, ul.M(f6), ul.M(f6), paint4);
            if (km1Var.S() && paint3.getAlpha() > 0) {
                canvas2.drawRoundRect(rectF3, ul.M(f6), ul.M(f6), paint3);
            }
            f7 = 0.0f;
            if (km1Var.g2 > 0.0f) {
                int alpha2 = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (km1Var.getAlpha() * alpha2));
                }
                canvas2.drawRoundRect(rectF3, ul.M(f6), ul.M(f6), paint8);
                paint8.setAlpha(alpha2);
            }
            canvas2.restore();
        } else {
            f5 = 140.0f;
            f6 = 20.0f;
            f7 = 0.0f;
        }
        k97 k97Var2 = km1Var.P0;
        if (km1Var.T()) {
            float M9 = km1Var.H0.T.f + ul.M(f3);
            float width2 = (km1Var.getWidth() - M9) / f4;
            float M10 = km1Var.H0.p ? f7 : ul.M(12.0f) + km1Var.S + km1Var.O;
            RectF rectF4 = ul.P;
            rectF4.set(width2, M10, M9 + width2, km1Var.H0.P + M10 + ul.M(f3));
            RectF rectF5 = km1Var.M1;
            if (rectF5 == null) {
                rectF5 = new RectF();
                km1Var.M1 = rectF5;
            }
            rectF5.set(rectF4);
            canvas2.drawRoundRect(km1Var.M1, ul.M(16.0f), ul.M(16.0f), paint4);
            if (km1Var.S()) {
                canvas2.drawRoundRect(km1Var.M1, ul.M(16.0f), ul.M(16.0f), paint3);
            }
        } else if (km1Var.O0 != null) {
            float M11 = ul.M(174.0f);
            mmb mmbVar = km1Var.O0;
            mmbVar.getClass();
            float M12 = ul.M(f5) + ((int) mmbVar.f.h()) + (mmbVar.i ? ul.M(40.0f) : 0);
            float width3 = (km1Var.getWidth() - M11) / f4;
            RectF rectF6 = km1Var.M1;
            if (rectF6 == null) {
                rectF6 = new RectF();
                km1Var.M1 = rectF6;
            }
            rectF6.set(width3, ul.M(f), M11 + width3, ul.M(f) + M12);
            canvas2.drawRoundRect(km1Var.M1, ul.M(16.0f), ul.M(16.0f), paint4);
            if (km1Var.S()) {
                canvas2.drawRoundRect(km1Var.M1, ul.M(16.0f), ul.M(16.0f), paint3);
            }
        } else if (km1Var.W(k97Var2)) {
            float width4 = (km1Var.getWidth() - km1Var.i1) / f4;
            float f18 = km1Var.S + km1Var.O;
            if (km1Var.Y()) {
                float M13 = f18 + ul.M(f);
                rectF = ul.P;
                rectF.set(width4, M13, km1Var.i1 + width4, km1Var.e + M13);
            } else {
                float M14 = f18 + ul.M(12.0f);
                rectF = ul.P;
                float f19 = km1Var.i1;
                rectF.set(width4, M14, width4 + f19, f19 + M14 + km1Var.K1);
            }
            if (k97Var2 != null && k97Var2.D == 18 && !km1Var.o1 && (im1Var = km1Var.s1) != null && km1Var.p1 > 0) {
                rectF.bottom = ez6.B(1.0f, km1Var.q1.c, im1Var.d.getHeight() - km1Var.p1, rectF.bottom);
            }
            RectF rectF7 = km1Var.M1;
            if (rectF7 == null) {
                rectF7 = new RectF();
                km1Var.M1 = rectF7;
            }
            rectF7.set(rectF);
            if (k97Var2 == null || (!((i3 = k97Var2.D) == 33 || i3 == 35) || km1Var.Y1 == null)) {
                canvas2.drawRoundRect(km1Var.M1, ul.M(f6), ul.M(f6), paint4);
                if (km1Var.S()) {
                    canvas2.drawRoundRect(km1Var.M1, ul.M(f6), ul.M(f6), paint3);
                }
            } else {
                float M15 = ul.M(16.0f);
                float[] fArr = km1Var.m2;
                Arrays.fill(fArr, M15);
                float M16 = ul.M(f2);
                fArr[7] = M16;
                fArr[6] = M16;
                fArr[5] = M16;
                fArr[4] = M16;
                km1Var.l2.rewind();
                km1Var.l2.addRoundRect(km1Var.M1, fArr, Path.Direction.CW);
                canvas2.drawPath(km1Var.l2, paint4);
                if (km1Var.S()) {
                    canvas2.drawPath(km1Var.l2, paint3);
                }
            }
        }
        if (i >= 0) {
            paint4.setAlpha(i);
            paint3.setAlpha(i2);
        }
    }

    public final void I(Canvas canvas) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        if (tL_messageActionStarGiftOnchainOffer == null || this.f2 == null || !(tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            return;
        }
        ImageReceiver imageReceiver = this.I;
        float M = imageReceiver.L0 + imageReceiver.N0 + ul.M(10.0f) + ul.M(1.9805f);
        int M2 = (int) ((M + ul.M(48.0f)) - ul.M(40.800003f));
        int M3 = (int) ((imageReceiver.M0 - ul.M(10.0f)) - ul.M(1.7f));
        this.f2.setBounds(M2 - ul.M(39.0f), M3, M2, ul.M(42.6f) + M3);
        this.f2.draw(canvas);
    }

    public final void K(Canvas canvas) {
        float f;
        float f2;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f3 = 2.0f;
        canvas2.translate(this.j0 / 2.0f, getPaddingTop());
        canvas2.save();
        canvas2.translate(this.T, this.S);
        StaticLayout staticLayout = this.M;
        um.drawAnimatedEmojis(canvas2, staticLayout, this.r0, 0.0f, this.p0, 0.0f, 0.0f, 0.0f, 1.0f, staticLayout != null ? N(staticLayout.getPaint().getColor()) : null);
        canvas2.restore();
        float f4 = 4.0f;
        if (T()) {
            canvas2.save();
            float width = getWidth();
            o2b o2bVar = this.H0;
            canvas2.translate((width - o2bVar.T.f) / 2.0f, o2bVar.p ? ul.M(4.0f) : ul.M(16.0f) + this.S + this.O);
            this.H0.c(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
        w5c w5cVar = this.n0;
        nvb nvbVar = this.g1;
        if (w5cVar != null) {
            float alpha = getAlpha();
            if (nvbVar != null) {
                nvbVar.c(this.u0, this.t0 + 0.0f, getMeasuredWidth(), this.v0);
            } else {
                svb.q(this.u0, this.t0 + 0.0f, getMeasuredWidth(), this.v0);
            }
            this.n0.c(canvas, getWidth(), this.j0, 0.0f, 1.0f, alpha, this.m0);
            canvas2 = canvas;
        }
        ArrayList arrayList = this.X1;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (nvbVar != null) {
            nvbVar.c(this.u0, this.t0 + ul.M(4.0f), getMeasuredWidth(), this.v0);
        } else {
            svb.q(this.u0, this.t0 + ul.M(4.0f), getMeasuredWidth(), this.v0);
        }
        float width2 = (getWidth() - this.i1) / 2.0f;
        float M = ul.M(4.0f) + ul.M(4.0f) + this.S + this.O + this.e;
        float M2 = (this.i1 - ul.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            zp0 zp0Var = (zp0) arrayList.get(i);
            float b = zp0Var.b();
            float M3 = ((ul.M(f4) + M2) * i) + width2;
            float f5 = M3 + M2;
            RectF rectF = this.c1;
            rectF.set(M3, M, f5, zp0Var.f + M);
            canvas2.save();
            if (b != 1.0f) {
                f = f4;
                canvas2.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f4;
            }
            float M4 = ul.M(Math.min(6.75f, fma.T0));
            float[] fArr = this.n2;
            Arrays.fill(fArr, M4);
            if ((zp0Var.g & 9) == 9) {
                float M5 = ul.M(fma.T0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((zp0Var.g & 10) == 10) {
                float M6 = ul.M(fma.T0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.o2.rewind();
            this.o2.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas2.drawPath(this.o2, Q("paintChatActionBackground"));
            if (S()) {
                canvas2.drawPath(this.o2, svb.h2);
            }
            canvas2.save();
            canvas2.clipPath(this.o2);
            kg0 kg0Var = zp0Var.s;
            if (kg0Var != null) {
                int i2 = (int) M;
                kg0Var.setBounds((int) M3, i2, (int) f5, zp0Var.f + i2);
                zp0Var.s.setAlpha(yt7.d4);
                zp0Var.s.draw(canvas2);
            }
            canvas2.restore();
            canvas2.save();
            float M7 = zp0Var.t != null ? ul.M(26.0f) : 0;
            float y = iq1.y(M2 - (zp0Var.h.j() + (zp0Var.t != null ? ul.M(f) : 0)), M7, f3, M3);
            Drawable drawable = zp0Var.t;
            if (drawable != null) {
                int i3 = (int) y;
                f2 = f3;
                drawable.setBounds(i3, (int) (((zp0Var.f - ul.M(24.0f)) / f3) + M), ul.M(24.0f) + i3, ul.M(24.0f) + ((int) (((zp0Var.f - ul.M(24.0f)) / f2) + M)));
                zp0Var.t.setAlpha(zp0Var.m ? 128 : yt7.d4);
                zp0Var.t.draw(canvas2);
                y += M7;
            } else {
                f2 = f3;
            }
            zp0Var.h.p = Math.max(1, (((int) M2) - ul.M(15.0f)) - r6);
            zp0Var.h.f(canvas2, y, (ul.M(40.0f) / f2) + M, zp0Var.m ? 0.5f : 1.0f);
            canvas2.restore();
            canvas2.restore();
            i++;
            f4 = f;
            f3 = f2;
        }
    }

    public final void L(Canvas canvas, boolean z) {
        if (this.r) {
            if (S() && !z) {
                return;
            }
            if (!S() && z) {
                return;
            }
        }
        M(canvas, z, null);
    }

    public final void M(Canvas canvas, boolean z, Integer num) {
        Canvas canvas2;
        float alpha = z ? getAlpha() : 1.0f;
        if (alpha > 0.0f) {
            nvb nvbVar = this.g1;
            if (nvbVar != null) {
                nvbVar.c(this.u0, this.t0 + ul.M(4.0f), getMeasuredWidth(), this.v0);
            } else {
                svb.q(this.u0, this.t0 + ul.M(4.0f), getMeasuredWidth(), this.v0);
            }
            k97 k97Var = this.P0;
            if (k97Var == null || !k97Var.P5()) {
                return;
            }
            xb9 xb9Var = this.E0;
            xb9Var.getClass();
            xb9Var.a = 1.0f;
            if (alpha < 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            jm1 jm1Var = this.w2;
            xb9Var.d(canvas2, jm1Var.b ? jm1Var.c : 1.0f, num);
            if (alpha < 1.0f) {
                canvas2.restore();
            }
        }
    }

    public final ColorFilter N(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.v2 && (porterDuffColorFilter = this.u2) != null) {
            return porterDuffColorFilter;
        }
        this.v2 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.u2 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    @Override // qs3
    public final void O(String str) {
        TLRPC.PhotoSize photoSize;
        k97 k97Var = this.P0;
        if (k97Var == null || k97Var.D != 11) {
            return;
        }
        int size = k97Var.p0.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                photoSize = null;
                break;
            }
            photoSize = (TLRPC.PhotoSize) k97Var.p0.get(i);
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                break;
            } else {
                i++;
            }
        }
        this.I.Z(this.x0, "g", sr5.f(photoSize, k97Var.n0), "50_50_b", this.L, 0L, null, k97Var, 1);
        ss3.q(this.H).v(this);
    }

    public final int P(k97 k97Var) {
        int i;
        int i2 = this.h1;
        int i3 = k97Var.D;
        if (i3 == 37) {
            i2 = ul.M(52.0f);
        } else if (i3 == 21 || Y()) {
            i2 = ul.M(78.0f);
        }
        if (X() || (i = k97Var.D) == 34 || i == 35) {
            return 0;
        }
        return i2;
    }

    public Paint Q(String str) {
        nvb nvbVar = this.g1;
        Paint e = nvbVar != null ? nvbVar.e(str) : null;
        return e != null ? e : svb.U0(str);
    }

    public final float R(k97 k97Var) {
        qh7 s1;
        String str;
        if (k97Var == null) {
            return 1.0f;
        }
        try {
            if (k97Var.D == 22 && (str = (s1 = qh7.s1(this.H)).L2) != null && TextUtils.equals(k97Var.k.action.wallpaper.uploadingImage, str)) {
                return s1.M2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            if4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean S() {
        if (this.V0 != null) {
            return false;
        }
        nvb nvbVar = this.g1;
        return nvbVar != null ? nvbVar.h() : svb.d1();
    }

    public final boolean T() {
        o2b o2bVar = this.H0;
        return (o2bVar == null || o2bVar.Q == null) ? false : true;
    }

    public final boolean U() {
        TLRPC.Message message;
        k97 k97Var = this.P0;
        return (k97Var == null || (message = k97Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer)) ? false : true;
    }

    public final void V() {
        hm1 hm1Var = this.f1;
        if (hm1Var != null && hm1Var.f()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean W(k97 k97Var) {
        if (k97Var == null) {
            return false;
        }
        int i = k97Var.D;
        return i == 30 || i == 18 || i == 25 || Y();
    }

    public final boolean X() {
        TLRPC.Message message;
        k97 k97Var = this.P0;
        return (k97Var == null || (message = k97Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? false : true;
    }

    public final boolean Y() {
        k97 k97Var;
        int i;
        if (T() || this.O0 != null || (i = (k97Var = this.P0).D) == 31 || i == 37 || i == 33 || i == 35 || i == 34 || i == 21 || i == 22 || k97Var.z4()) {
            return true;
        }
        TLRPC.Message message = this.P0.k;
        if (message == null) {
            return false;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
            return ((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).balance_too_low || ((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).rejected;
        }
        return false;
    }

    public final boolean Z() {
        k97 k97Var = this.P0;
        if (k97Var == null) {
            return false;
        }
        TLRPC.Message message = k97Var.k;
        TLRPC.MessageAction messageAction = message.action;
        if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
            return ijc.D(qh7.s1(this.H).X1(Long.valueOf(this.P0.k.from_id.user_id)));
        }
        return false;
    }

    @Override // yo5
    public final boolean a() {
        return false;
    }

    public final boolean b0() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        if (tL_messageActionStarGiftOnchainOffer == null || !this.c2) {
            return false;
        }
        long j = tL_messageActionStarGiftOnchainOffer.offer_id;
        Long l = (Long) jz7.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && jz7.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.H;
        return jz7.k(i, j) || jz7.m(i, j);
    }

    @Override // yo5
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        hm1 hm1Var = this.f1;
        if (hm1Var != null) {
            hm1Var.x(this, reactionCount, z, f, f2);
        }
    }

    public final CharSequence c0(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = jz7.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = fg6.M0(2131749513, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = fg6.M0(2131749512, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = fg6.M0(2131749517, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.H).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? fg6.M0(2131749515, null) : max == 0 ? fg6.M0(2131749514, null) : ul.U2(fg6.a0(null, null, 2131749551, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
            }
        }
        if (charSequence == null) {
            return spannableStringBuilder;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        spannableStringBuilder2.append((CharSequence) "\n\n");
        spannableStringBuilder2.append(charSequence);
        return spannableStringBuilder2;
    }

    public final void d0(CharacterStyle characterStyle) {
        if (this.f1 == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        String url = ((URLSpan) characterStyle).getURL();
        if (url.startsWith("task")) {
            this.f1.l(this, this.P0.O1(), Integer.parseInt(url.substring(5)));
            return;
        }
        if (url.startsWith("topic")) {
            URLSpan uRLSpan = this.x;
            if (uRLSpan instanceof cgc) {
                TLObject tLObject = ((cgc) uRLSpan).c;
                if (tLObject instanceof TLRPC.TL_forumTopic) {
                    vr4.n(this.f1.v(), -this.f1.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("invite")) {
            URLSpan uRLSpan2 = this.x;
            if (uRLSpan2 instanceof cgc) {
                TLObject tLObject2 = ((cgc) uRLSpan2).c;
                if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                    this.f1.w((TLRPC.TL_chatInviteExported) tLObject2);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("game")) {
            this.f1.y(this, this.P0.O1());
        } else if (url.startsWith("http")) {
            q11.u(getContext(), url);
        } else {
            this.f1.D(Long.parseLong(url));
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k97 k97Var;
        if (i == yt7.o1) {
            setSpoilersSuppressed(false);
            return;
        }
        if (i == yt7.n4 || i == yt7.M3) {
            invalidate();
            return;
        }
        if (i == yt7.n1) {
            setSpoilersSuppressed(true);
            return;
        }
        if (i == yt7.Z2 || i == yt7.I3 || i == yt7.a3) {
            k97 k97Var2 = this.P0;
            if (k97Var2 != null) {
                i0(k97Var2, true);
                return;
            }
            return;
        }
        if (i == yt7.A0) {
            if (!Objects.equals(objArr[0], uic.h(this.H).c0) || (k97Var = this.P0) == null) {
                return;
            }
            i0(k97Var, true);
            return;
        }
        if (i == yt7.e4 && U()) {
            this.r2 = null;
            this.V = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.T1) {
            return super.drawChild(canvas, view, j);
        }
        float a = this.h.a(0.02f);
        canvas.save();
        canvas.scale(a, a, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e0() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
        k97 k97Var = this.P0;
        TLRPC.MessageAction messageAction = k97Var.k.action;
        tL_premiumGiftOption.amount = messageAction.amount;
        tL_premiumGiftOption.months = messageAction.months;
        tL_premiumGiftOption.currency = messageAction.currency;
        String str = null;
        if (k97Var != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !Z()) {
            str = ((TLRPC.TL_messageActionGiftCode) this.P0.k.action).slug;
        }
        if (this.f1 != null) {
            ul.e3(new xv0(this, tL_premiumGiftOption, str));
        }
    }

    public final void f0() {
        TLRPC.Message message;
        k97 k97Var = this.P0;
        if (k97Var == null || (message = k97Var.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        boolean z = messageAction instanceof TLRPC.TL_messageActionGiftStars;
        jeb jebVar = this.d0;
        if (z) {
            Context context = getContext();
            TLRPC.Message message2 = this.P0.k;
            int i = message2.date;
            TLRPC.Peer peer = message2.from_id;
            TLRPC.Peer peer2 = message2.peer_id;
            TLRPC.TL_messageActionGiftStars tL_messageActionGiftStars = (TLRPC.TL_messageActionGiftStars) message2.action;
            nvb nvbVar = jebVar.J;
            TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
            starsTransaction.title = null;
            starsTransaction.description = null;
            starsTransaction.photo = null;
            TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
            starsTransaction.peer = tL_starsTransactionPeer;
            tL_starsTransactionPeer.peer = peer;
            starsTransaction.date = i;
            starsTransaction.amount = TL_stars.StarsAmount.ofStars(tL_messageActionGiftStars.stars);
            starsTransaction.id = tL_messageActionGiftStars.transaction_id;
            starsTransaction.gift = true;
            starsTransaction.sent_by = peer;
            starsTransaction.received_by = peer2;
            c7b.l1(context, false, 0L, this.H, starsTransaction, nvbVar);
            return;
        }
        if (messageAction instanceof TLRPC.TL_messageActionPrizeStars) {
            Context context2 = getContext();
            TLRPC.Message message3 = this.P0.k;
            int i2 = message3.date;
            TLRPC.Peer peer3 = message3.from_id;
            TLRPC.Peer peer4 = message3.peer_id;
            TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) message3.action;
            nvb nvbVar2 = jebVar.J;
            TL_stars.StarsTransaction starsTransaction2 = new TL_stars.StarsTransaction();
            starsTransaction2.title = null;
            starsTransaction2.description = null;
            starsTransaction2.photo = null;
            TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer2 = new TL_stars.TL_starsTransactionPeer();
            starsTransaction2.peer = tL_starsTransactionPeer2;
            tL_starsTransactionPeer2.peer = tL_messageActionPrizeStars.boost_peer;
            starsTransaction2.date = i2;
            starsTransaction2.amount = TL_stars.StarsAmount.ofStars(tL_messageActionPrizeStars.stars);
            starsTransaction2.id = tL_messageActionPrizeStars.transaction_id;
            starsTransaction2.gift = true;
            starsTransaction2.flags |= TLObject.FLAG_13;
            starsTransaction2.giveaway_post_id = tL_messageActionPrizeStars.giveaway_msg_id;
            starsTransaction2.sent_by = peer3;
            starsTransaction2.received_by = peer4;
            c7b.l1(context2, false, 0L, this.H, starsTransaction2, nvbVar2);
            return;
        }
        if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
            Context context3 = getContext();
            TLRPC.Message message4 = this.P0.k;
            int i3 = message4.date;
            TLRPC.Peer peer5 = message4.from_id;
            TLRPC.Peer peer6 = message4.peer_id;
            TLRPC.TL_messageActionGiftTon tL_messageActionGiftTon = (TLRPC.TL_messageActionGiftTon) message4.action;
            nvb nvbVar3 = jebVar.J;
            TL_stars.StarsTransaction starsTransaction3 = new TL_stars.StarsTransaction();
            starsTransaction3.title = null;
            starsTransaction3.description = null;
            starsTransaction3.photo = null;
            TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer3 = new TL_stars.TL_starsTransactionPeer();
            starsTransaction3.peer = tL_starsTransactionPeer3;
            tL_starsTransactionPeer3.peer = peer5;
            starsTransaction3.date = i3;
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            starsTransaction3.amount = tL_starsTonAmount;
            tL_starsTonAmount.amount = tL_messageActionGiftTon.cryptoAmount;
            starsTransaction3.id = tL_messageActionGiftTon.transaction_id;
            starsTransaction3.gift = true;
            starsTransaction3.sent_by = peer5;
            starsTransaction3.received_by = peer6;
            c7b.l1(context3, false, 0L, this.H, starsTransaction3, nvbVar3);
            return;
        }
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            if (((TLRPC.TL_messageActionStarGift) messageAction).forceIn) {
                return;
            }
            m2b m2bVar = new m2b(getContext(), this.H, k97.B0(this.P0.k), this.g1, null);
            m2bVar.g2(this.P0, null);
            m2bVar.show();
            return;
        }
        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
            if (!((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift.burned) {
                m2b m2bVar2 = new m2b(getContext(), this.H, k97.B0(this.P0.k), this.g1, null);
                m2bVar2.g2(this.P0, null);
                m2bVar2.show();
                return;
            } else {
                e S = LaunchActivity.S();
                if (S != null) {
                    gu2.u(null, 2131743477, h41.b0(S), org.telegram.messenger.beta.R.raw.fire_on, 36);
                    return;
                }
                return;
            }
        }
        if (messageAction instanceof TLRPC.TL_messageActionSetChatTheme) {
            TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    m2b m2bVar3 = new m2b(getContext(), this.H, 0L, this.g1, null);
                    m2bVar3.h2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    m2bVar3.show();
                }
            }
        }
    }

    public final boolean g0(float f, float f2, no1 no1Var) {
        byte b = 0;
        if (U() && !this.P0.P3() && !this.P0.k.premiumEffectWasPlayed) {
            float y = getY() + getPaddingTop() + getWalletActionTop();
            if (y >= f && y + ul.M(140.0f) <= f2) {
                axc axcVar = this.I0;
                d99 d99Var = axcVar.l;
                if (axcVar.i0 && axcVar.j0 == null) {
                    axcVar.i0 = false;
                    axcVar.k0 = no1Var;
                    axcVar.K.e(true, 0.0f);
                    axcVar.M = false;
                    axcVar.N = 0L;
                    axcVar.b();
                    axcVar.g();
                    axcVar.t = 18.0f;
                    axcVar.u.f();
                    d99Var.P(true, 0.0f);
                    d99Var.start();
                    axcVar.H = true;
                    float f3 = axcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    axcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    axcVar.j0.setInterpolator(n63.h);
                    axcVar.j0.addUpdateListener(new xn1(axcVar, f3, (byte) 8));
                    axcVar.j0.addListener(new xwc(axcVar, b));
                    axcVar.j0.start();
                    axcVar.a.invalidate();
                    this.P0.k.premiumEffectWasPlayed = true;
                    gk7.a0(this.H).a2(k97.B0(this.P0.k), this.P0.k);
                    return true;
                }
            }
        }
        return false;
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // mg0
    public int getBoundsLeft() {
        if (T()) {
            int width = ((int) (getWidth() - (this.H0.T.f + ul.M(8.0f)))) / 2;
            return this.H0.p ? width : Math.min(this.a1, width);
        }
        if (W(this.P0)) {
            return er8.g(getWidth(), this.i1, 2, this.j0 / 2);
        }
        int i = this.a1;
        ImageReceiver imageReceiver = this.I;
        if (imageReceiver != null && imageReceiver.R0) {
            i = Math.min((int) imageReceiver.L0, i);
        }
        return (this.j0 / 2) + i;
    }

    @Override // mg0
    public int getBoundsRight() {
        if (T()) {
            int M = ((int) ((this.H0.T.f + ul.M(8.0f)) + getWidth())) / 2;
            return this.H0.p ? M : Math.max(this.b1, M);
        }
        if (W(this.P0)) {
            return ((getWidth() + this.i1) / 2) + (this.j0 / 2);
        }
        int i = this.b1;
        ImageReceiver imageReceiver = this.I;
        if (imageReceiver != null && imageReceiver.R0) {
            i = Math.max((int) imageReceiver.w(), i);
        }
        return (this.j0 / 2) + i;
    }

    @Override // yo5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    public c97 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.Q0;
    }

    public hm1 getDelegate() {
        return this.f1;
    }

    @Override // yo5
    public float getDeltaBottom() {
        return 0.0f;
    }

    public float getDeltaLeft() {
        return 0.0f;
    }

    public float getDeltaRight() {
        return 0.0f;
    }

    public float getDeltaTop() {
        return 0.0f;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // yo5
    public k97 getMessageObject() {
        return this.P0;
    }

    @Override // qs3
    public int getObserverTag() {
        return this.w;
    }

    public ImageReceiver getPhotoImage() {
        return this.I;
    }

    public xb9 getReactionsLayout() {
        return this.E0;
    }

    @Override // yo5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public jm1 getTransitionParams() {
        return this.w2;
    }

    public float getWalletSlidingOffset() {
        return this.M0;
    }

    public final void h0(int i, boolean z, boolean z2) {
        int i2 = this.Q0;
        if (i2 == i || i2 / 3600 == i / 3600) {
            return;
        }
        String M0 = z ? i == 2147483646 ? fg6.M0(2131748236, "MessageScheduledUntilOnline") : fg6.a0("MessageScheduledOn", null, 2131748272, fg6.u(i, false)) : fg6.u(i, false);
        this.Q0 = i;
        CharSequence charSequence = this.R0;
        if (charSequence == null || !TextUtils.equals(M0, charSequence)) {
            this.R0 = M0;
            this.r2 = null;
            l0(z2);
        }
    }

    @Override // yo5
    public final boolean i() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0b3c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0ba0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0ba9  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0b8f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0919  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x095d A[EDGE_INSN: B:487:0x095d->B:483:0x095d BREAK  A[LOOP:6: B:458:0x0911->B:485:0x095a], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v108 */
    /* JADX WARN: Type inference failed for: r4v109 */
    /* JADX WARN: Type inference failed for: r4v14, types: [org.telegram.tgnet.TLRPC$messages_StickerSet] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i0(k97 k97Var, boolean z) {
        StaticLayout staticLayout;
        TLRPC.TL_messageReactions tL_messageReactions;
        nvb nvbVar;
        int i;
        ImageReceiver imageReceiver;
        int i2;
        nvb nvbVar2;
        int i3;
        String str;
        k97 k97Var2;
        String str2;
        TLRPC.Document document;
        TLRPC.Document document2;
        String str3;
        ArrayList<TLRPC.TL_stickerPack> arrayList;
        k97 k97Var3;
        int i4;
        TLRPC.Document document3;
        TLRPC.Document document4;
        TLRPC.Document document5;
        int i5;
        int i6;
        boolean z2;
        int i7;
        ImageReceiver imageReceiver2;
        TLRPC.PhotoSize photoSize;
        ImageReceiver imageReceiver3;
        TLRPC.VideoSize videoSize;
        TLRPC.PhotoSize photoSize2;
        boolean z3;
        float f;
        RadialProgress2 radialProgress2;
        TLRPC.WallPaper wallPaper;
        TLRPC.MessageAction messageAction;
        ImageReceiver imageReceiver4;
        float f2;
        w5c w5cVar;
        int i8;
        int paddingTop;
        int i9;
        TLRPC.Message message;
        String l;
        String str4;
        ActivityManager activityManager;
        k97 k97Var4 = k97Var;
        if (k97Var4 != null) {
            if (this.P0 != k97Var4 && this.M0 != 0.0f) {
                setWalletSlidingOffset(0.0f);
            }
            k97 k97Var5 = this.P0;
            if (k97Var5 != k97Var4) {
                this.n = null;
            }
            TLRPC.Message message2 = k97Var4.k;
            if ((message2 == null || !(message2.action instanceof TLRPC.TL_messageActionGramTransfer) || this.a2 == message2.send_state) && k97Var5 == k97Var4 && (((staticLayout = this.M) == null || TextUtils.equals(staticLayout.getText(), k97Var4.v)) && !((!this.D0 && k97Var4.C != null) || z || k97Var4.D == 21 || k97Var4.M1))) {
                return;
            }
            boolean z4 = j21.a;
            ArrayList arrayList2 = this.X1;
            arrayList2.clear();
            this.Y1 = null;
            this.b2 = null;
            this.r2 = null;
            k97 k97Var6 = this.P0;
            byte b = 1;
            boolean z5 = k97Var6 == null || k97Var6.m1 != k97Var4.m1;
            if (k97Var6 != null) {
                k97Var4.o1 = k97Var6.o1;
            }
            if (!z5 && k97Var6 != null && U()) {
                k97Var4.k.premiumEffectWasPlayed |= this.P0.k.premiumEffectWasPlayed;
            }
            this.P0 = k97Var4;
            boolean U = U();
            nvb nvbVar3 = this.g1;
            if (U && this.I0 == null) {
                axc axcVar = new axc(this, nvbVar3);
                this.I0 = axcVar;
                axcVar.s0 = new dm1(this, b);
                axcVar.n(this.J0);
            }
            axc axcVar2 = this.I0;
            if (axcVar2 != null) {
                boolean U2 = U();
                km1 km1Var = axcVar2.a;
                axcVar2.n = U2;
                if (U2 && axcVar2.m == null && !axcVar2.o && er8.A(km1Var) && fma.o() != 0 && (activityManager = (ActivityManager) km1Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                    zwc zwcVar = new zwc(axcVar2, km1Var.getContext(), new vwc(axcVar2, (byte) 1));
                    axcVar2.m = zwcVar;
                    km1Var.addView(zwcVar, new ViewGroup.LayoutParams(ul.M(42.0f), ul.M(42.0f)));
                }
                zwc zwcVar2 = axcVar2.m;
                if (zwcVar2 != null) {
                    zwcVar2.setVisibility((!U2 || axcVar2.o) ? 8 : 0);
                    axcVar2.m.setPaused(!U2 || axcVar2.o);
                }
                if (!U2) {
                    axcVar2.f();
                    axcVar2.k();
                }
            }
            TLRPC.Message message3 = k97Var4.k;
            int i10 = this.H;
            if (message3 != null && (message3.action instanceof TLRPC.TL_messageActionGramTransfer)) {
                qh7 s1 = qh7.s1(i10);
                long n = ai3.n(k97Var4.k.peer_id);
                if (ijc.C(n)) {
                    l = fg6.M0(2131742485, null);
                } else if (k97Var4.k.peer_id == null) {
                    str4 = null;
                    axc axcVar3 = this.I0;
                    boolean P3 = k97Var4.P3();
                    TLRPC.Message message4 = k97Var4.k;
                    axcVar3.m(P3, (TLRPC.TL_messageActionGramTransfer) message4.action, str4, message4.send_state, z5, !message4.premiumEffectWasPlayed);
                    this.a2 = k97Var4.k.send_state;
                } else {
                    l = ai3.l(s1.b2(n));
                }
                str4 = l;
                axc axcVar32 = this.I0;
                boolean P32 = k97Var4.P3();
                TLRPC.Message message42 = k97Var4.k;
                axcVar32.m(P32, (TLRPC.TL_messageActionGramTransfer) message42.action, str4, message42.send_state, z5, !message42.premiumEffectWasPlayed);
                this.a2 = k97Var4.k.send_state;
            }
            k97Var4.M1 = false;
            this.D0 = k97Var4.C != null;
            ss3.q(i10).v(this);
            this.V = 0;
            this.G = false;
            im1 im1Var = this.s1;
            if (im1Var != null && z5) {
                um.release(im1Var.i, im1Var.h);
                this.s1 = null;
                this.n1 = false;
            }
            if (z5 || k97Var4.H) {
                k97Var4.H = false;
                TLRPC.Message message5 = k97Var4.k;
                boolean z6 = (message5 == null || (tL_messageReactions = message5.reactions) == null || !tL_messageReactions.reactions_as_tags) ? false : true;
                boolean P5 = k97Var4.P5();
                xb9 xb9Var = this.E0;
                if (P5) {
                    xb9Var.r(k97Var4, z6, nvbVar3);
                } else {
                    xb9Var.r(null, false, nvbVar3);
                }
            }
            int i11 = k97Var4.D;
            mmb mmbVar = this.O0;
            if (i11 == 32) {
                if (mmbVar == null) {
                    mmb mmbVar2 = new mmb(i10, this, nvbVar3);
                    this.O0 = mmbVar2;
                    if (this.i2) {
                        mmbVar2.d.N(mmbVar2.b);
                    }
                }
                this.O0.c(k97Var4);
            } else if (mmbVar != null) {
                mmbVar.d.N(null);
                this.O0 = null;
            }
            if (this.H0 == null && (message = k97Var4.k) != null && (message.action instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                o2b o2bVar = new o2b(i10, nvbVar3, this);
                this.H0 = o2bVar;
                if (this.i2) {
                    o2bVar.a();
                }
            }
            o2b o2bVar2 = this.H0;
            if (o2bVar2 != null) {
                o2bVar2.f(k97Var4, !z5);
            }
            ImageReceiver imageReceiver5 = this.I;
            imageReceiver5.N(0);
            imageReceiver5.e();
            if (k97Var4.D != 22) {
                this.J = null;
            }
            if (k97Var4.J0 != -1) {
                b7f.b(this, 0.02f, 1.2f);
                this.k2 = Math.max(ul.M(250.0f), uk5.a(k97Var4.v, (TextPaint) Q("paintChatActionText")));
                hz8 P0 = dh1.P0(k97Var4.v);
                if (P0 != null) {
                    P0.g = this;
                }
            } else {
                setStateListAnimator(null);
                this.k2 = 0;
            }
            boolean z42 = k97Var4.z4();
            uc0 uc0Var = this.L;
            if (z42) {
                TLRPC.User X1 = qh7.s1(i10).X1(Long.valueOf(k97Var4.k.media.user_id));
                uc0Var.q(X1);
                TL_stories.StoryItem storyItem = k97Var4.k.media.storyItem;
                if (storyItem == null || !storyItem.noforwards) {
                    meb.x(imageReceiver5, storyItem);
                } else {
                    imageReceiver5.V(X1, uc0Var, null, true, 0, true);
                }
                imageReceiver5.q0((int) (this.h1 / 2.0f));
            } else {
                int i12 = k97Var4.D;
                RadialProgress2 radialProgress22 = this.J1;
                if (i12 != 22) {
                    ImageReceiver imageReceiver6 = imageReceiver5;
                    if (i12 == 21) {
                        imageReceiver6.q0((int) (this.h1 / 2.0f));
                        imageReceiver6.v0 = true;
                        imageReceiver6.h1 = null;
                        TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) k97Var4.k.action;
                        TLRPC.VideoSize y = df4.y(1000, tL_messageActionSuggestProfilePhoto.photo.video_sizes);
                        ArrayList<TLRPC.VideoSize> arrayList3 = tL_messageActionSuggestProfilePhoto.photo.video_sizes;
                        sr5 j = (arrayList3 == null || arrayList3.isEmpty()) ? null : sr5.j(y, tL_messageActionSuggestProfilePhoto.photo);
                        TLRPC.Photo photo = k97Var4.k.action.photo;
                        if (k97Var4.I1 == null) {
                            int size = k97Var4.p0.size();
                            for (int i13 = 0; i13 < size; i13++) {
                                photoSize2 = (TLRPC.PhotoSize) k97Var4.p0.get(i13);
                                if (photoSize2 instanceof TLRPC.TL_photoStrippedSize) {
                                    break;
                                }
                            }
                        }
                        photoSize2 = null;
                        TLRPC.PhotoSize x = df4.x(k97Var4.p0, 1000, false, null, false);
                        if (x == null) {
                            nvbVar = nvbVar3;
                            i = i10;
                            z3 = false;
                            f = 1.0f;
                            radialProgress2 = radialProgress22;
                        } else if (y != null) {
                            i = i10;
                            z3 = false;
                            nvbVar = nvbVar3;
                            f = 1.0f;
                            radialProgress2 = radialProgress22;
                            imageReceiver6.Y(j, "g", sr5.i(x, photo), "150_150", sr5.f(photoSize2, k97Var4.n0), "50_50_b", k97Var4.I1, 0L, null, k97Var, 0);
                            k97Var4 = k97Var;
                            imageReceiver6 = imageReceiver6;
                        } else {
                            nvbVar = nvbVar3;
                            i = i10;
                            z3 = false;
                            f = 1.0f;
                            radialProgress2 = radialProgress22;
                            imageReceiver6.Z(sr5.i(x, photo), "150_150", sr5.f(photoSize2, k97Var4.n0), "50_50_b", k97Var4.I1, 0L, null, k97Var4, 0);
                        }
                        imageReceiver6.v0 = z3;
                        is5 is5Var = (is5) qh7.s1(i).p4.get(k97Var4.k.local_id);
                        if (is5Var == null || is5Var.X == f) {
                            boolean z7 = !z5;
                            radialProgress2.o(z7, f);
                            radialProgress2.setIcon(4, z7, z7);
                        } else {
                            boolean z8 = !z5;
                            radialProgress2.setIcon(3, z8, z8);
                        }
                    } else {
                        nvbVar = nvbVar3;
                        i = i10;
                        byte b2 = 2;
                        if (i12 == 31 || i12 == 33 || i12 == 30 || i12 == 18 || i12 == 25 || i12 == 35) {
                            imageReceiver6.q0(0);
                            TLRPC.MessageAction messageAction2 = k97Var4.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                long g = qh7.s1(i).n4.Q.g(TimeUnit.SECONDS);
                                if (tL_messageActionNoForwardsRequest.expired) {
                                    imageReceiver = imageReceiver6;
                                } else {
                                    imageReceiver = imageReceiver6;
                                    if (k97Var4.k.date + g >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                        z2 = false;
                                        this.Z1 = z2;
                                        if (!k97Var4.O3() || tL_messageActionNoForwardsRequest.expired || this.Z1) {
                                            i7 = 8;
                                        } else {
                                            ArrayList arrayList4 = new ArrayList();
                                            i7 = 8;
                                            arrayList4.add(new jr0[]{new lr0(7, 2131751372, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new lr0(8, 2131751373, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                                            this.Y1 = new rd((jr0[][]) arrayList4.toArray(new jr0[arrayList4.size()][]), 0, b2);
                                        }
                                        document = null;
                                        str2 = null;
                                        k97Var2 = null;
                                        k97Var3 = null;
                                        i2 = i7;
                                        i3 = i;
                                        nvbVar2 = nvbVar;
                                    }
                                }
                                z2 = true;
                                this.Z1 = z2;
                                if (k97Var4.O3()) {
                                }
                                i7 = 8;
                                document = null;
                                str2 = null;
                                k97Var2 = null;
                                k97Var3 = null;
                                i2 = i7;
                                i3 = i;
                                nvbVar2 = nvbVar;
                            } else {
                                imageReceiver = imageReceiver6;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                    TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction2;
                                    TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                                    if (starGift != null) {
                                        document5 = u0c.e(starGift);
                                        i2 = 8;
                                        n15 n15Var = this.S0;
                                        if (n15Var == null) {
                                            nvbVar2 = nvbVar;
                                            n15Var = new n15(this, nvbVar2, false);
                                            this.S0 = n15Var;
                                        } else {
                                            nvbVar2 = nvbVar;
                                        }
                                        n15Var.e((TL_stars.starGiftAttributeBackdrop) x4b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                        this.S0.f((TL_stars.starGiftAttributePattern) x4b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                                    } else {
                                        i2 = 8;
                                        nvbVar2 = nvbVar;
                                        document5 = null;
                                    }
                                    this.Z1 = tL_messageActionStarGiftPurchaseOffer.expires_at < ConnectionsManager.getInstance(i).getCurrentTime();
                                    if (!k97Var4.O3() && !tL_messageActionStarGiftPurchaseOffer.accepted && !tL_messageActionStarGiftPurchaseOffer.declined && !this.Z1) {
                                        ArrayList arrayList5 = new ArrayList();
                                        arrayList5.add(new jr0[]{new lr0(5, 2131749669, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new lr0(6, 2131749679, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                                        this.Y1 = new rd((jr0[][]) arrayList5.toArray(new jr0[arrayList5.size()][]), 0, b2);
                                    }
                                    document = document5;
                                    i3 = i;
                                } else {
                                    i2 = 8;
                                    nvbVar2 = nvbVar;
                                    if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                                        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction2;
                                        TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer.gift;
                                        if (starGift2 != null) {
                                            document4 = u0c.e(starGift2);
                                            n15 n15Var2 = this.S0;
                                            if (n15Var2 == null) {
                                                n15Var2 = new n15(this, nvbVar2, false);
                                                this.S0 = n15Var2;
                                            }
                                            n15Var2.e((TL_stars.starGiftAttributeBackdrop) x4b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                            this.S0.f((TL_stars.starGiftAttributePattern) x4b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class));
                                        } else {
                                            document4 = null;
                                        }
                                        this.b2 = tL_messageActionStarGiftOnchainOffer;
                                        i3 = i;
                                        boolean i14 = jz7.i(i3, tL_messageActionStarGiftOnchainOffer);
                                        this.c2 = i14;
                                        this.d2 = -1;
                                        this.Z1 = !i14;
                                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                            t15 t15Var = this.f2;
                                            if (t15Var == null) {
                                                t15Var = new t15(this, 0.85f);
                                                this.f2 = t15Var;
                                            }
                                            if (!tL_messageActionStarGiftOnchainOffer.buyer && (tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled)) {
                                                t15Var.f(-698031);
                                                this.f2.h(10, fg6.M0(2131749531, null), false);
                                            } else {
                                                t15Var.e((TL_stars.starGiftAttributeBackdrop) x4b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class), false, false);
                                                this.f2.h(9, "#".concat(fg6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                                            }
                                        }
                                    } else {
                                        i3 = i;
                                        if (!(messageAction2 instanceof TLRPC.TL_messageActionSetChatTheme)) {
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                                TL_stars.StarGift starGift3 = ((TLRPC.TL_messageActionStarGift) messageAction2).gift;
                                                if (starGift3 != null) {
                                                    document3 = starGift3.sticker;
                                                    k97Var3 = k97Var4;
                                                    document = document3;
                                                    str2 = null;
                                                    k97Var2 = null;
                                                }
                                                document3 = null;
                                                k97Var3 = k97Var4;
                                                document = document3;
                                                str2 = null;
                                                k97Var2 = null;
                                            } else {
                                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction2;
                                                    if (tL_messageActionStarGiftUnique.refunded) {
                                                        TL_stars.StarGift starGift4 = tL_messageActionStarGiftUnique.gift;
                                                        if (starGift4 != null) {
                                                            document3 = starGift4.getDocument();
                                                            k97Var3 = k97Var4;
                                                            document = document3;
                                                            str2 = null;
                                                            k97Var2 = null;
                                                        }
                                                        document3 = null;
                                                        k97Var3 = k97Var4;
                                                        document = document3;
                                                        str2 = null;
                                                        k97Var2 = null;
                                                    }
                                                }
                                                if (messageAction2 instanceof TLRPC.TL_messageActionGiftTon) {
                                                    str = uic.h(i3).d0;
                                                    if (str == null) {
                                                        yw6.d0(i3).E();
                                                        return;
                                                    }
                                                } else {
                                                    str = uic.h(i3).c0;
                                                    if (str == null) {
                                                        yw6.d0(i3).B();
                                                        return;
                                                    }
                                                }
                                                String str5 = str;
                                                TLRPC.TL_messages_stickerSet q0 = yw6.d0(i3).q0(str5);
                                                ?? r4 = q0;
                                                if (q0 == null) {
                                                    r4 = yw6.d0(i3).o0(str5);
                                                }
                                                if (r4 != 0) {
                                                    TLRPC.MessageAction messageAction3 = k97Var4.k.action;
                                                    int i15 = messageAction3.months;
                                                    if (k97Var4.D == 30) {
                                                        String str6 = "3⃣";
                                                        if (messageAction3 instanceof TLRPC.TL_messageActionGiftTon) {
                                                            long j2 = messageAction3.cryptoAmount;
                                                            if (j2 > 10000000000L) {
                                                                if (j2 <= 50000000000L) {
                                                                    str6 = "1⃣";
                                                                }
                                                                i4 = 0;
                                                                while (true) {
                                                                    if (i4 < r4.packs.size()) {
                                                                        break;
                                                                    }
                                                                    TLRPC.TL_stickerPack tL_stickerPack = r4.packs.get(i4);
                                                                    if (TextUtils.equals(tL_stickerPack.emoticon, str6) && !tL_stickerPack.documents.isEmpty()) {
                                                                        long longValue = tL_stickerPack.documents.get(0).longValue();
                                                                        for (int i16 = 0; i16 < r4.documents.size(); i16++) {
                                                                            document2 = r4.documents.get(i16);
                                                                            if (document2 != null && document2.id == longValue) {
                                                                                break;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        i4++;
                                                                    }
                                                                }
                                                                document2 = null;
                                                            }
                                                            str6 = "2⃣";
                                                            i4 = 0;
                                                            while (true) {
                                                                if (i4 < r4.packs.size()) {
                                                                }
                                                                i4++;
                                                            }
                                                            document2 = null;
                                                        } else {
                                                            long j3 = messageAction3 instanceof TLRPC.TL_messageActionGiftStars ? ((TLRPC.TL_messageActionGiftStars) messageAction3).stars : ((TLRPC.TL_messageActionPrizeStars) messageAction3).stars;
                                                            if (j3 > 1000) {
                                                                if (j3 >= 2500) {
                                                                    str6 = "4⃣";
                                                                }
                                                                i4 = 0;
                                                                while (true) {
                                                                    if (i4 < r4.packs.size()) {
                                                                    }
                                                                    i4++;
                                                                }
                                                                document2 = null;
                                                            }
                                                            str6 = "2⃣";
                                                            i4 = 0;
                                                            while (true) {
                                                                if (i4 < r4.packs.size()) {
                                                                }
                                                                i4++;
                                                            }
                                                            document2 = null;
                                                        }
                                                    } else {
                                                        String str7 = (String) x2.get(Integer.valueOf(i15));
                                                        ArrayList<TLRPC.TL_stickerPack> arrayList6 = r4.packs;
                                                        int size2 = arrayList6.size();
                                                        int i17 = 0;
                                                        TLRPC.Document document6 = null;
                                                        while (i17 < size2) {
                                                            TLRPC.TL_stickerPack tL_stickerPack2 = arrayList6.get(i17);
                                                            i17++;
                                                            TLRPC.TL_stickerPack tL_stickerPack3 = tL_stickerPack2;
                                                            if (Objects.equals(tL_stickerPack3.emoticon, str7)) {
                                                                ArrayList<Long> arrayList7 = tL_stickerPack3.documents;
                                                                int size3 = arrayList7.size();
                                                                TLRPC.Document document7 = document6;
                                                                int i18 = 0;
                                                                while (true) {
                                                                    if (i18 >= size3) {
                                                                        str3 = str7;
                                                                        arrayList = arrayList6;
                                                                        break;
                                                                    }
                                                                    Long l2 = arrayList7.get(i18);
                                                                    i18++;
                                                                    long longValue2 = l2.longValue();
                                                                    ArrayList<TLRPC.Document> arrayList8 = r4.documents;
                                                                    int size4 = arrayList8.size();
                                                                    str3 = str7;
                                                                    int i19 = 0;
                                                                    while (true) {
                                                                        if (i19 >= size4) {
                                                                            arrayList = arrayList6;
                                                                            break;
                                                                        }
                                                                        TLRPC.Document document8 = arrayList8.get(i19);
                                                                        int i20 = i19 + 1;
                                                                        int i21 = size4;
                                                                        TLRPC.Document document9 = document8;
                                                                        arrayList = arrayList6;
                                                                        if (document9.id == longValue2) {
                                                                            document7 = document9;
                                                                            break;
                                                                        } else {
                                                                            arrayList6 = arrayList;
                                                                            size4 = i21;
                                                                            i19 = i20;
                                                                        }
                                                                    }
                                                                    if (document7 != null) {
                                                                        break;
                                                                    }
                                                                    str7 = str3;
                                                                    arrayList6 = arrayList;
                                                                }
                                                                document6 = document7;
                                                            } else {
                                                                str3 = str7;
                                                                arrayList = arrayList6;
                                                            }
                                                            if (document6 != null) {
                                                                break;
                                                            }
                                                            str7 = str3;
                                                            arrayList6 = arrayList;
                                                        }
                                                        document2 = document6;
                                                    }
                                                    if (document2 != null || r4.documents.isEmpty()) {
                                                        k97Var3 = r4;
                                                        document = document2;
                                                    } else {
                                                        document = r4.documents.get(0);
                                                        k97Var3 = r4;
                                                    }
                                                    str2 = str5;
                                                    k97Var2 = k97Var3;
                                                } else {
                                                    k97Var2 = r4;
                                                    str2 = str5;
                                                    document = null;
                                                    k97Var3 = null;
                                                }
                                            }
                                            if (!this.k0 && this.e0 && this.i0 && (this.f0 || this.g0 || this.h0)) {
                                                this.l0 = ul.M(33.0f);
                                                w5c w5cVar2 = this.n0;
                                                if (w5cVar2 == null) {
                                                    w5cVar2 = new w5c(i3, this, nvbVar2, true);
                                                    this.n0 = w5cVar2;
                                                    w5cVar2.s = new dm1(this, (byte) 3);
                                                }
                                                if (!w5cVar2.e(this.P0)) {
                                                    this.n0.b();
                                                    this.n0 = null;
                                                    this.l0 = 0;
                                                } else if (this.i2) {
                                                    this.n0.a();
                                                }
                                                i8 = 0;
                                            } else {
                                                w5cVar = this.n0;
                                                if (w5cVar != null) {
                                                    w5cVar.b();
                                                    this.n0 = null;
                                                }
                                                i8 = 0;
                                                this.l0 = 0;
                                            }
                                            paddingTop = getPaddingTop();
                                            i9 = this.l0;
                                            if (paddingTop != i9) {
                                                setPadding(i8, i9, i8, i8);
                                            }
                                            this.T1.setVisibility((W(k97Var) || T()) ? i2 : i8);
                                            vr4.b(k97Var4);
                                            requestLayout();
                                        }
                                        TL_stars.StarGift starGift5 = ((TLRPC.TL_chatThemeUniqueGift) ((TLRPC.TL_messageActionSetChatTheme) messageAction2).theme).gift;
                                        if (starGift5 != null) {
                                            document4 = u0c.e(starGift5);
                                            n15 n15Var3 = this.S0;
                                            if (n15Var3 == null) {
                                                n15Var3 = new n15(this, nvbVar2, false);
                                                this.S0 = n15Var3;
                                            }
                                            n15Var3.e((TL_stars.starGiftAttributeBackdrop) x4b.i(starGift5.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                            this.S0.f((TL_stars.starGiftAttributePattern) x4b.i(starGift5.attributes, TL_stars.starGiftAttributePattern.class));
                                        } else {
                                            document4 = null;
                                        }
                                    }
                                    document = document4;
                                }
                                str2 = null;
                                k97Var2 = null;
                                k97Var3 = null;
                            }
                            rd rdVar = this.Y1;
                            if (rdVar != null) {
                                int length = ((jr0[][]) rdVar.c).length;
                                int i22 = 0;
                                while (i22 < length) {
                                    int length2 = ((jr0[][]) this.Y1.c)[i22].length;
                                    int i23 = 0;
                                    while (i23 < length2) {
                                        jr0 jr0Var = ((jr0[][]) this.Y1.c)[i22][i23];
                                        zp0 zp0Var = new zp0(new dm1(this, (byte) 2));
                                        zp0Var.j = (lr0) jr0Var;
                                        int c = jr0Var.c();
                                        if (c != 0) {
                                            Drawable drawable = getResources().getDrawable(c);
                                            zp0Var.t = drawable;
                                            i5 = length;
                                            i6 = i22;
                                            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                                        } else {
                                            i5 = length;
                                            i6 = i22;
                                        }
                                        zp0Var.f = ul.M(40.0f);
                                        int i24 = zp0Var.g | 8;
                                        zp0Var.g = i24;
                                        int b3 = v1e.b(i24, 1, i23 == 0);
                                        zp0Var.g = b3;
                                        zp0Var.g = v1e.b(b3, 2, i23 == 1);
                                        zp0Var.h = new hsb(jr0Var.d(), (TextPaint) Q("paintChatBotButton"));
                                        arrayList2.add(zp0Var);
                                        i23++;
                                        length = i5;
                                        i22 = i6;
                                    }
                                    i22++;
                                    length = length;
                                }
                            }
                            this.L1 = k97Var4.n1;
                            this.H1 = document;
                            if (document != null) {
                                ImageReceiver imageReceiver7 = imageReceiver;
                                imageReceiver7.v0 = true;
                                int i25 = k97Var4.D;
                                if (i25 != 31 && i25 != 37 && i25 != 33) {
                                    imageReceiver7.h1 = this.N1;
                                }
                                this.I1 = null;
                                int i26 = 0;
                                while (true) {
                                    if (i26 >= document.video_thumbs.size()) {
                                        break;
                                    }
                                    if ("f".equals(document.video_thumbs.get(i26).type)) {
                                        this.I1 = document.video_thumbs.get(i26);
                                        break;
                                    }
                                    i26++;
                                }
                                if (z5 || k97Var4.D != 18) {
                                    xnb f3 = sr3.f(document, svb.a7, 0.3f, null);
                                    imageReceiver7.M(0);
                                    sr5 b4 = sr5.b(document);
                                    Locale locale = Locale.US;
                                    imageReceiver7.d0(b4, to9.k(k97Var4.m1, "160_160_nr_messageId="), f3, "tgs", k97Var3, 1);
                                }
                            } else if (str2 != null) {
                                yw6.d0(i3).e1(str2, false, k97Var2 == null);
                            }
                            if (!this.k0) {
                            }
                            w5cVar = this.n0;
                            if (w5cVar != null) {
                            }
                            i8 = 0;
                            this.l0 = 0;
                            paddingTop = getPaddingTop();
                            i9 = this.l0;
                            if (paddingTop != i9) {
                            }
                            this.T1.setVisibility((W(k97Var) || T()) ? i2 : i8);
                            vr4.b(k97Var4);
                            requestLayout();
                        }
                        if (i12 == 37) {
                            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(((TLRPC.TL_messageActionChangeCommunity) k97Var4.k.action).community_id));
                            imageReceiver6.v0 = true;
                            imageReceiver6.h1 = null;
                            imageReceiver6.q0(ul.M(14.0f));
                            imageReceiver6.N(1);
                            uc0Var.p(M0);
                            imageReceiver6.U(M0, new lf1(getContext(), ul.M(14.0f)), M0);
                        } else if (i12 == 11) {
                            imageReceiver6.v0 = true;
                            imageReceiver6.h1 = null;
                            imageReceiver6.q0(ul.u / 2);
                            imageReceiver6.N(1);
                            uc0Var.j(k97.B0(k97Var4.k), null, null, null);
                            if (k97Var4.k.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                                imageReceiver2 = imageReceiver6;
                                imageReceiver2.d0(null, null, uc0Var, null, k97Var4, 0);
                            } else {
                                imageReceiver2 = imageReceiver6;
                                if (k97Var4.I1 == null) {
                                    int size5 = k97Var4.p0.size();
                                    for (int i27 = 0; i27 < size5; i27++) {
                                        photoSize = (TLRPC.PhotoSize) k97Var4.p0.get(i27);
                                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                            break;
                                        }
                                    }
                                }
                                photoSize = null;
                                TLRPC.PhotoSize x3 = df4.x(k97Var4.p0, 640, false, null, false);
                                if (x3 != null) {
                                    TLRPC.Photo photo2 = k97Var4.k.action.photo;
                                    if (!photo2.video_sizes.isEmpty()) {
                                        boolean z9 = fma.a;
                                        if (wc6.e(2048)) {
                                            TLRPC.VideoSize y2 = df4.y(1000, photo2.video_sizes);
                                            if (k97Var4.z0 || ss3.q(i).c(4, y2.size)) {
                                                videoSize = y2;
                                                if (videoSize == null) {
                                                    imageReceiver2.Z(sr5.j(videoSize, photo2), "g", sr5.f(photoSize, k97Var4.n0), "50_50_b", k97Var4.I1, 0L, null, k97Var4, 1);
                                                } else {
                                                    imageReceiver2.Z(sr5.f(x3, k97Var4.n0), "150_150", sr5.f(photoSize, k97Var4.n0), "50_50_b", k97Var4.I1, 0L, null, k97Var4, 1);
                                                }
                                            } else {
                                                this.x0 = sr5.j(y2, photo2);
                                                ss3.q(i).a(df4.s(null, y2), k97Var4, this);
                                            }
                                        }
                                    }
                                    videoSize = null;
                                    if (videoSize == null) {
                                    }
                                } else {
                                    imageReceiver3 = imageReceiver2;
                                    imageReceiver3.g0(uc0Var);
                                    imageReceiver3.v0(!PhotoViewer.P0(k97Var4), false);
                                }
                            }
                            imageReceiver3 = imageReceiver2;
                            imageReceiver3.v0(!PhotoViewer.P0(k97Var4), false);
                        } else {
                            imageReceiver6.v0 = true;
                            imageReceiver6.h1 = null;
                            imageReceiver6.g0(null);
                        }
                    }
                    i3 = i;
                    nvbVar2 = nvbVar;
                    i2 = 8;
                    if (!this.k0) {
                    }
                    w5cVar = this.n0;
                    if (w5cVar != null) {
                    }
                    i8 = 0;
                    this.l0 = 0;
                    paddingTop = getPaddingTop();
                    i9 = this.l0;
                    if (paddingTop != i9) {
                    }
                    this.T1.setVisibility((W(k97Var) || T()) ? i2 : i8);
                    vr4.b(k97Var4);
                    requestLayout();
                }
                if (k97Var4.I1 == null) {
                    int size6 = k97Var4.p0.size();
                    for (int i28 = 0; i28 < size6 && !(((TLRPC.PhotoSize) k97Var4.p0.get(i28)) instanceof TLRPC.TL_photoStrippedSize); i28++) {
                    }
                }
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = k97Var4.L1;
                if (tL_channelAdminLogEvent != null) {
                    TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                    if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                        wallPaper = ((TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction).new_value;
                        if (TextUtils.isEmpty(vg2.h(wallPaper))) {
                            boolean b5 = nvbVar3 != null ? nvbVar3.b() : svb.I.o();
                            imageReceiver5.f();
                            String h = vg2.h(wallPaper);
                            int i29 = jt8.C0;
                            m14 g2 = vg2.e(i10).g(vwb.d(h));
                            Drawable r0 = g2 == null ? svb.r0() : jt8.f(i10, g2, b5);
                            this.J = r0;
                            if (r0 != null) {
                                r0.setCallback(this);
                            }
                            imageReceiver4 = imageReceiver5;
                            f2 = 1.0f;
                        } else if (wallPaper != null) {
                            String str8 = wallPaper.uploadingImage;
                            if (str8 != null) {
                                sr5 g3 = sr5.g(str8);
                                StringBuilder sb = new StringBuilder("150_150_wallpaper");
                                f2 = 1.0f;
                                sb.append(wallPaper.id);
                                sb.append(z92.e(wallPaper.settings));
                                imageReceiver5.Z(g3, sb.toString(), null, null, z92.b(wallPaper), 0L, null, wallPaper, 1);
                                this.J = null;
                                imageReceiver4 = imageReceiver5;
                            } else {
                                TLRPC.WallPaper wallPaper2 = wallPaper;
                                f2 = 1.0f;
                                TLObject tLObject = k97Var4.n0;
                                imageReceiver5.Z(sr5.b(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : wallPaper2.document), "150_150_wallpaper" + wallPaper2.id + z92.e(wallPaper2.settings), null, null, z92.b(wallPaper2), 0L, null, wallPaper2, 1);
                                imageReceiver4 = imageReceiver5;
                                this.J = null;
                            }
                        } else {
                            imageReceiver4 = imageReceiver5;
                            f2 = 1.0f;
                            this.J = null;
                        }
                        imageReceiver4.q0((int) (this.h1 / 2.0f));
                        if (R(k97Var) != f2) {
                            boolean z10 = !z5;
                            radialProgress22.o(z10, f2);
                            radialProgress22.setIcon(4, z10, z10);
                        } else {
                            boolean z11 = !z5;
                            radialProgress22.setIcon(3, z11, z11);
                        }
                    }
                }
                TLRPC.Message message6 = k97Var4.k;
                wallPaper = (message6 == null || (messageAction = message6.action) == null) ? null : messageAction.wallpaper;
                if (TextUtils.isEmpty(vg2.h(wallPaper))) {
                }
                imageReceiver4.q0((int) (this.h1 / 2.0f));
                if (R(k97Var) != f2) {
                }
            }
            nvbVar2 = nvbVar3;
            i3 = i10;
            i2 = 8;
            if (!this.k0) {
            }
            w5cVar = this.n0;
            if (w5cVar != null) {
            }
            i8 = 0;
            this.l0 = 0;
            paddingTop = getPaddingTop();
            i9 = this.l0;
            if (paddingTop != i9) {
            }
            this.T1.setVisibility((W(k97Var) || T()) ? i2 : i8);
            vr4.b(k97Var4);
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        Runnable runnable = this.t2;
        if (runnable != null) {
            runnable.run();
        }
        if (!this.s2 || getParent() == null) {
            return;
        }
        View view2 = (View) getParent();
        if (view2.getParent() != null) {
            view2.invalidate();
            ((View) view2.getParent()).invalidate();
        }
    }

    public final void j0(float f, int i) {
        this.w0 = true;
        this.v0 = i;
        this.t0 = f;
        this.u0 = 0.0f;
    }

    @Override // yo5
    public final boolean k() {
        return false;
    }

    public final void k0() {
        final byte b = 1;
        final byte b2 = 0;
        if (this.b2 != null && this.c2 && this.P0 != null) {
            boolean b0 = b0();
            boolean z = this.e2;
            if (b0 != z) {
                this.e2 = !z;
                final k97 k97Var = this.P0;
                post(new Runnable(this) { // from class: em1
                    public final /* synthetic */ km1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        k97 k97Var2 = k97Var;
                        km1 km1Var = this.b;
                        switch (b3) {
                            case 0:
                                if (km1Var.P0 == k97Var2) {
                                    km1Var.i0(k97Var2, true);
                                    km1Var.requestLayout();
                                    break;
                                }
                                break;
                            default:
                                if (km1Var.P0 == k97Var2) {
                                    km1Var.i0(k97Var2, true);
                                    km1Var.requestLayout();
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        if (tL_messageActionStarGiftOnchainOffer == null || !this.c2 || this.P0 == null || this.s1 == null) {
            return;
        }
        HashMap hashMap = jz7.a;
        int i = tL_messageActionStarGiftOnchainOffer.expires_at;
        int i2 = this.H;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.d2;
        if (max <= 0) {
            if (i3 != 0) {
                this.d2 = 0;
                this.c2 = jz7.i(i2, this.b2);
                final k97 k97Var2 = this.P0;
                post(new Runnable(this) { // from class: em1
                    public final /* synthetic */ km1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        k97 k97Var22 = k97Var2;
                        km1 km1Var = this.b;
                        switch (b3) {
                            case 0:
                                if (km1Var.P0 == k97Var22) {
                                    km1Var.i0(k97Var22, true);
                                    km1Var.requestLayout();
                                    break;
                                }
                                break;
                            default:
                                if (km1Var.P0 == k97Var22) {
                                    km1Var.i0(k97Var22, true);
                                    km1Var.requestLayout();
                                    break;
                                }
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (max != i3) {
            this.d2 = max;
            this.s1.a(this.s1.c, this.F1, c0(jz7.d(this.b2), this.b2));
        }
        postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // yo5
    public final boolean l() {
        return false;
    }

    public final void l0(boolean z) {
        if (getMeasuredWidth() != 0) {
            F(getMeasuredWidth(), this.R0);
            invalidate();
        }
        if (this.C0) {
            w();
        } else if (z) {
            ul.e3(new dm1(this, (byte) 5));
        } else {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        hm1 hm1Var;
        super.onAttachedToWindow();
        this.i2 = true;
        this.I.I();
        setStarsPaused(false);
        this.r0 = um.update(0, this, (!this.r || (hm1Var = this.f1) == null || hm1Var.f()) ? false : true, this.r0, this.M);
        im1 im1Var = this.s1;
        if (im1Var != null) {
            im1Var.h = um.update(0, (View) im1Var.i, false, im1Var.h, im1Var.d);
        }
        int i = this.H;
        yt7.f(i).b(this, yt7.Z2);
        yt7.f(i).b(this, yt7.a3);
        yt7.f(i).b(this, yt7.I3);
        yt7.f(i).b(this, yt7.A0);
        yt7.f(i).b(this, yt7.e4);
        yt7.e().b(this, yt7.n4);
        yt7.e().b(this, yt7.M3);
        k97 k97Var = this.P0;
        if (k97Var != null && k97Var.D == 21) {
            i0(k97Var, true);
        }
        o2b o2bVar = this.H0;
        if (o2bVar != null) {
            o2bVar.a();
        }
        xb9 xb9Var = this.E0;
        ArrayList arrayList = xb9Var.s;
        xb9Var.D = true;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ub9) arrayList.get(i2)).a();
        }
        w5c w5cVar = this.n0;
        if (w5cVar != null) {
            w5cVar.a();
        }
        mmb mmbVar = this.O0;
        if (mmbVar != null) {
            mmbVar.d.N(mmbVar.b);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i2 = false;
        int i = this.H;
        ss3.q(i).v(this);
        this.I.K();
        setStarsPaused(true);
        this.C0 = false;
        um.release(this, this.r0);
        im1 im1Var = this.s1;
        if (im1Var != null) {
            um.release(im1Var.i, im1Var.h);
        }
        yt7.f(i).n(this, yt7.Z2);
        yt7.f(i).n(this, yt7.a3);
        yt7.f(i).n(this, yt7.I3);
        yt7.f(i).n(this, yt7.A0);
        yt7.f(i).n(this, yt7.e4);
        yt7.e().n(this, yt7.n4);
        yt7.e().n(this, yt7.M3);
        this.d0.g();
        this.w2.a = false;
        o2b o2bVar = this.H0;
        if (o2bVar != null) {
            o2bVar.S = false;
            o2bVar.d.K();
            o2bVar.e.b();
            g05 g05Var = o2bVar.y;
            g05Var.d.K();
            um.release((View) null, g05Var.q);
            g05Var.q = null;
        }
        this.E0.p();
        w5c w5cVar = this.n0;
        if (w5cVar != null) {
            w5cVar.b();
        }
        mmb mmbVar = this.O0;
        if (mmbVar != null) {
            mmbVar.d.N(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0602, code lost:
    
        if (r3 == 33) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0de8, code lost:
    
        if (jz7.l(r37, r1.offer_id) == false) goto L395;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0549 A[LOOP:1: B:109:0x0547->B:110:0x0549, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x074f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0bcb  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0bde  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0c24  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0d2a  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0d46  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0dd8  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0e6b  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0e9d  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0ed8  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0f3d  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0f0a  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0f14  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0f0c  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0edd  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0eb3  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0e13  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0d34  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0bf2  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0a34  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x068f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        TextPaint textPaint;
        int i3;
        ArrayList arrayList;
        int i4;
        RadialProgress2 radialProgress2;
        int i5;
        km1 km1Var;
        float f;
        int M;
        int i6;
        int i7;
        float M2;
        StaticLayout staticLayout;
        int i8;
        Canvas canvas2;
        float f2;
        float f3;
        float f4;
        hsb hsbVar;
        im1 im1Var;
        StaticLayout staticLayout2;
        nvb nvbVar;
        RectF rectF;
        boolean z;
        float i9;
        Paint Q;
        boolean b;
        ColorMatrixColorFilter colorMatrixColorFilter;
        ColorMatrix colorMatrix;
        int i10;
        float f5;
        float f6;
        km1 km1Var2;
        int i11;
        hsb hsbVar2;
        hm1 hm1Var;
        int size;
        int i12;
        Canvas canvas3 = canvas;
        canvas3.save();
        canvas3.translate(this.j0 / 2.0f, getPaddingTop());
        k97 k97Var = this.P0;
        float d = this.q1.d(!this.o1);
        int i13 = this.h1;
        boolean T = T();
        jeb jebVar = this.d0;
        TextPaint textPaint2 = this.F1;
        ImageReceiver imageReceiver = this.I;
        if (!T && this.O0 == null && W(k97Var)) {
            this.h1 = this.i1 - ul.M(106.0f);
            if (Y()) {
                i13 = P(k97Var);
                float f7 = (this.V - i13) / 2.0f;
                float M3 = ul.M(16.0f) + ul.M(4.0f) + this.S + this.O;
                if (k97Var.z4()) {
                    jebVar.d = k97Var.k.media.storyItem;
                }
                float f8 = i13;
                jebVar.F.set(f7, M3, f7 + f8, f8 + M3);
                int i14 = k97Var.D;
                if (i14 == 31 || i14 == 33 || i14 == 34 || i14 == 35) {
                    f7 += ul.M(10.0f);
                    M3 += ul.M(10.0f);
                    i13 -= ul.M(20.0f);
                }
                if (k97Var.D == 37) {
                    f7 += ul.M(2.0f);
                }
                imageReceiver.i0(f7, M3, Math.max(0, i13), Math.max(0, i13));
                int i15 = k97Var.D;
                if (i15 == 31 || i15 == 33 || i15 == 34 || i15 == 35) {
                    i13 = ul.M(20.0f) + i13;
                }
            } else {
                int i16 = k97Var.D;
                if (i16 == 11) {
                    int i17 = this.V;
                    float f9 = this.h1;
                    imageReceiver.i0((i17 - r3) / 2.0f, (this.i1 * 0.075f) + this.S + this.O, f9, f9);
                } else if (i16 == 25) {
                    i13 = (int) (this.h1 * (ul.Q1() ? 1.0f : 1.2f));
                    float f10 = i13;
                    imageReceiver.i0((this.V - i13) / 2.0f, ((this.i1 * 0.075f) + (this.S + this.O)) - ul.M(22.0f), f10, f10);
                } else if (k97Var.s4()) {
                    float f11 = i13;
                    imageReceiver.i0((this.V - i13) / 2.0f, (this.i1 * 0.075f) + this.S + this.O + ul.M(2.0f), f11, f11);
                } else {
                    int i18 = k97Var.D;
                    int i19 = this.h1;
                    if (i18 == 30) {
                        i13 = (int) (i19 * 1.1f);
                        TLRPC.Message message = k97Var.k;
                        if (message == null || (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                            float f12 = i13;
                            imageReceiver.i0((this.V - i13) / 2.0f, ((this.i1 * 0.075f) + (this.S + this.O)) - ul.M(12.0f), f12, f12);
                        } else {
                            float f13 = i13;
                            imageReceiver.i0((this.V - i13) / 2.0f, ((this.i1 * 0.075f) + (this.S + this.O)) - ul.M(22.0f), f13, f13);
                        }
                    } else {
                        i13 = (int) (i19 * 1.0f);
                        float f14 = i13;
                        imageReceiver.i0((this.V - i13) / 2.0f, ((this.i1 * 0.075f) + (this.S + this.O)) - ul.M(4.0f), f14, f14);
                    }
                }
            }
            TextPaint textPaint3 = (TextPaint) Q("paintChatActionText");
            this.s0 = textPaint3;
            if (textPaint3 != null) {
                TextPaint textPaint4 = this.E1;
                if (textPaint4 != null && textPaint4.getColor() != this.s0.getColor()) {
                    textPaint4.setColor(this.s0.getColor());
                }
                TextPaint textPaint5 = this.G1;
                if (textPaint5 != null && textPaint5.getColor() != this.s0.getColor()) {
                    textPaint5.setColor(this.s0.getColor());
                    textPaint5.linkColor = this.s0.getColor();
                }
                if (textPaint2 != null && textPaint2.getColor() != this.s0.getColor()) {
                    textPaint2.setColor(this.s0.getColor());
                    textPaint2.linkColor = this.s0.getColor();
                }
            }
        }
        int i20 = i13;
        H(canvas3, false);
        if (U()) {
            canvas3.save();
            int width = getWidth();
            this.I0.getClass();
            float h = (width - axc.h()) / 2.0f;
            this.K0 = h;
            float walletActionTop = getWalletActionTop();
            this.L0 = walletActionTop;
            canvas3.translate(h, walletActionTop);
            this.I0.o((this.j0 / 2.0f) + this.K0, this.L0 + getPaddingTop());
            this.I0.d(canvas3);
            canvas3.restore();
        }
        boolean T2 = T();
        int i21 = this.H;
        RadialProgress2 radialProgress22 = this.J1;
        if (T2) {
            canvas3.save();
            float width2 = (getWidth() - this.H0.d()) / 2.0f;
            this.F0 = width2;
            float M4 = this.H0.p ? ul.M(4.0f) : ul.M(16.0f) + this.S + this.O;
            this.G0 = M4;
            canvas3.translate(width2, M4);
            this.H0.b(canvas3);
            hm1 hm1Var2 = this.f1;
            if (hm1Var2 == null || hm1Var2.f()) {
                this.H0.c(canvas3);
            }
            canvas3.restore();
        } else if (this.O0 != null) {
            canvas3.save();
            this.O0.a(canvas3);
            canvas3.restore();
        } else if (W(k97Var) || (k97Var != null && k97Var.D == 11)) {
            n15 n15Var = this.S0;
            if (n15Var != null && ((i2 = k97Var.D) == 31 || i2 == 37 || i2 == 33)) {
                n15Var.setBounds((int) (imageReceiver.L0 - ul.M(13.33f)), (int) (imageReceiver.M0 - ul.M(14.0f)), (int) (imageReceiver.L0 + imageReceiver.N0 + ul.M(13.33f)), (int) (imageReceiver.M0 + imageReceiver.O0 + ul.M(14.0f)));
                this.S0.draw(canvas3);
            }
            if (this.J != null) {
                canvas3.save();
                canvas3.translate(imageReceiver.L0, imageReceiver.M0);
                Path path = this.K;
                if (path == null) {
                    this.K = new Path();
                } else {
                    path.rewind();
                }
                Path path2 = this.K;
                float f15 = imageReceiver.N0 / 2.0f;
                path2.addCircle(f15, imageReceiver.O0 / 2.0f, f15, Path.Direction.CW);
                canvas3.clipPath(this.K);
                this.J.setBounds(0, 0, (int) imageReceiver.N0, (int) imageReceiver.O0);
                this.J.draw(canvas3);
                canvas3.restore();
            } else if (k97Var.z4()) {
                TLRPC.MessageMedia messageMedia = k97Var.k.media;
                long j = messageMedia.user_id;
                jebVar.c = messageMedia.id;
                meb.h(j, canvas3, imageReceiver, jebVar);
            } else {
                imageReceiver.g(canvas3);
            }
            I(canvas);
            k0();
            if (k97Var.D == 37) {
                it3.a(canvas3, svb.R0, imageReceiver.L0 + ul.M(26.0f), imageReceiver.M0 + ul.M(26.0f), ul.M(52.0f));
            }
            float f16 = imageReceiver.L0;
            float f17 = imageReceiver.M0;
            radialProgress22.a.set(f16, f17, imageReceiver.N0 + f16, imageReceiver.O0 + f17);
            int i22 = k97Var.D;
            if (i22 != 21) {
                i = 22;
                if (i22 == 22) {
                    float R = R(k97Var);
                    radialProgress22.o(true, R);
                    radialProgress22.setCircleRadius(ul.M(26.0f));
                    radialProgress22.G = ul.M(24.0f);
                    radialProgress22.g(svb.cf, svb.df, svb.ef, svb.ff);
                    if (R == 1.0f) {
                        radialProgress22.setIcon(4, true, true);
                    } else {
                        radialProgress22.setIcon(3, true, true);
                    }
                    radialProgress22.draw(canvas3);
                }
                textPaint = this.s0;
                i3 = i;
                arrayList = this.p0;
                if (textPaint != null || this.M == null) {
                    i4 = i21;
                    radialProgress2 = radialProgress22;
                    i5 = i3;
                } else {
                    canvas3.save();
                    canvas3.translate(this.T, this.S);
                    if (this.M.getPaint() != this.s0) {
                        w();
                    }
                    canvas3.save();
                    axa.d(canvas3, arrayList);
                    this.M.draw(canvas3);
                    hm1 hm1Var3 = this.f1;
                    if (hm1Var3 == null || hm1Var3.f()) {
                        StaticLayout staticLayout3 = this.M;
                        radialProgress2 = radialProgress22;
                        i4 = i21;
                        i5 = i3;
                        um.drawAnimatedEmojis(canvas, staticLayout3, this.r0, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, staticLayout3 == null ? null : N(staticLayout3.getPaint().getColor()));
                        canvas3 = canvas;
                    } else {
                        i4 = i21;
                        radialProgress2 = radialProgress22;
                        i5 = i3;
                    }
                    canvas3.restore();
                    int size2 = arrayList.size();
                    int i23 = 0;
                    while (i23 < size2) {
                        Object obj = arrayList.get(i23);
                        i23++;
                        axa axaVar = (axa) obj;
                        axaVar.h(this.M.getPaint().getColor());
                        axaVar.draw(canvas3);
                    }
                    canvas3.restore();
                }
                if (this.s0 != null && this.P != null) {
                    canvas3.save();
                    canvas3.translate(this.U, this.S - this.Q);
                    if (this.P.getPaint() != this.s0) {
                        w();
                    }
                    canvas3.save();
                    axa.d(canvas3, arrayList);
                    this.P.draw(canvas3);
                    hm1Var = this.f1;
                    if (hm1Var != null || hm1Var.f()) {
                        StaticLayout staticLayout4 = this.P;
                        qm qmVar = this.r0;
                        StaticLayout staticLayout5 = this.M;
                        um.drawAnimatedEmojis(canvas, staticLayout4, qmVar, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, staticLayout5 != null ? null : N(staticLayout5.getPaint().getColor()));
                        canvas3 = canvas;
                    }
                    canvas3.restore();
                    size = arrayList.size();
                    i12 = 0;
                    while (i12 < size) {
                        Object obj2 = arrayList.get(i12);
                        i12++;
                        axa axaVar2 = (axa) obj2;
                        axaVar2.h(this.P.getPaint().getColor());
                        axaVar2.draw(canvas3);
                    }
                    canvas3.restore();
                }
                if (T() && W(k97Var)) {
                    canvas3.save();
                    float f18 = (this.V - this.i1) / 2.0f;
                    if (k97Var.D != i5) {
                        f18 += ul.M(8.0f);
                    }
                    float f19 = f18;
                    if (Y()) {
                        RectF rectF2 = this.M1;
                        f = rectF2 != null ? rectF2.top : ul.M(4.0f) + this.S + this.O;
                        M = ul.M(16.0f);
                        if (i20 > 0) {
                            M = (M << 1) + i20;
                        }
                    } else {
                        float f20 = (this.i1 * 0.075f) + this.S + this.O;
                        if (k97Var.D != 21) {
                            i20 = this.h1;
                        }
                        float M5 = f20 + i20 + ul.M(4.0f);
                        if (k97Var.D == 21) {
                            M5 += ul.M(16.0f);
                        }
                        f = M5;
                        if (k97Var.s4()) {
                            M = ul.M(12.0f);
                        } else {
                            if (k97Var.D == 30 && !k97Var.s4()) {
                                f -= ul.M(3.66f);
                            }
                            i6 = k97Var.D;
                            if (i6 != 31 || i6 == 37) {
                                i7 = 33;
                            } else {
                                i7 = 33;
                            }
                            f -= ul.M(3.66f);
                            canvas3.translate(f19, f);
                            if (this.j1 == null) {
                                canvas3.save();
                                canvas3.translate(((this.i1 - ul.M(16.0f)) - this.j1.getWidth()) / 2.0f, 0.0f);
                                this.j1.draw(canvas3);
                                canvas3.restore();
                                float height = this.j1.getHeight() + f;
                                if (this.m1 != null) {
                                    canvas3.save();
                                    canvas3.translate(((this.i1 - ul.M(16.0f)) - this.m1.getWidth()) / 2.0f, ul.M(4.0f) + this.j1.getHeight());
                                    this.m1.draw(canvas3);
                                    canvas3.restore();
                                    height += ul.M(10.0f) + this.m1.getHeight();
                                }
                                M2 = height + ul.M(k97Var.D == 25 ? 6.0f : 0.0f);
                            } else {
                                M2 = f - ul.M(4.0f);
                            }
                            float f21 = M2;
                            canvas3.restore();
                            staticLayout = this.j1;
                            int i24 = TLObject.FLAG_28;
                            if (staticLayout != null || (hsbVar2 = this.l1) == null) {
                                i8 = i7;
                                canvas2 = canvas3;
                                f2 = 0.0f;
                            } else {
                                float j2 = hsbVar2.j() + ul.M(12.0f);
                                float y = iq1.y(this.i1 - ul.M(16.0f), j2, 2.0f, f19);
                                float height2 = f + this.j1.getHeight() + ul.M(14.0f);
                                Paint paint = this.k1;
                                if (paint == null) {
                                    paint = new Paint(1);
                                    this.k1 = paint;
                                }
                                paint.setColor(svb.j1() ? 285212671 : 268435456);
                                RectF rectF3 = ul.P;
                                rectF3.set(y, height2 - ul.M(8.0f), j2 + y, ul.M(8.0f) + height2);
                                canvas3.drawRoundRect(rectF3, ul.M(8.0f), ul.M(8.0f), this.k1);
                                Canvas canvas4 = canvas3;
                                f2 = 0.0f;
                                i8 = 33;
                                this.l1.c(y + ul.M(6.0f), height2, 1.0f, -855638017, canvas4);
                                canvas2 = canvas4;
                                f21 += ul.M(24.0f);
                            }
                            float M6 = f21 + ul.M(4.0f);
                            if (k97Var.D == 18) {
                                M6 += ul.M(2.0f);
                            }
                            float f22 = M6;
                            canvas2.save();
                            canvas2.translate(f19, f22);
                            if (k97Var.D != i5) {
                                RadialProgress2 radialProgress23 = radialProgress2;
                                if ((radialProgress23.c ? radialProgress23.j : radialProgress23.i).b() == 1.0f) {
                                    i10 = 4;
                                    if (radialProgress23.a() == 4) {
                                        if (this.s1 != null) {
                                            canvas2.save();
                                            canvas2.translate((this.i1 - this.s1.d.getWidth()) / 2.0f, f2);
                                            this.s1.a = ((this.i1 - r3.d.getWidth()) / 2.0f) + f19;
                                            this.s1.b = f22;
                                            int color = textPaint2.getColor();
                                            im1 im1Var2 = this.s1;
                                            f5 = f19;
                                            f3 = f2;
                                            axa.g(this, false, color, 0, im1Var2.g, 1, im1Var2.d, im1Var2.f, canvas, false);
                                            im1 im1Var3 = this.s1;
                                            um.drawAnimatedEmojis(canvas, im1Var3.d, im1Var3.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, N(textPaint2.getColor()));
                                            canvas3 = canvas;
                                            canvas3.restore();
                                            km1Var = this;
                                            f4 = f5;
                                        } else {
                                            f3 = f2;
                                            km1Var = this;
                                            canvas3 = canvas2;
                                            f4 = f19;
                                        }
                                    }
                                } else {
                                    i10 = 4;
                                }
                                f5 = f19;
                                f3 = f2;
                                int i25 = i8;
                                canvas3 = canvas2;
                                if (this.A1 == null) {
                                    TextPaint textPaint6 = new TextPaint();
                                    this.z1 = textPaint6;
                                    textPaint6.setTextSize(ul.M(13.0f));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.L0(2131754551));
                                    int indexOf = spannableStringBuilder.toString().indexOf("...");
                                    if (indexOf < 0) {
                                        indexOf = spannableStringBuilder.toString().indexOf("…");
                                        i11 = 1;
                                    } else {
                                        i11 = 3;
                                    }
                                    if (indexOf >= 0) {
                                        SpannableString spannableString = new SpannableString("…");
                                        mic micVar = new mic();
                                        micVar.r = true;
                                        micVar.b(this);
                                        f6 = 0.2f;
                                        spannableString.setSpan(micVar, 0, spannableString.length(), i25);
                                        spannableStringBuilder.replace(indexOf, indexOf + i11, (CharSequence) spannableString);
                                    } else {
                                        f6 = 0.2f;
                                    }
                                    TextPaint textPaint7 = this.z1;
                                    im1 im1Var4 = this.s1;
                                    this.A1 = new StaticLayout(spannableStringBuilder, textPaint7, im1Var4 == null ? 1 : im1Var4.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                } else {
                                    f6 = 0.2f;
                                }
                                float R2 = R(k97Var);
                                if (this.C1 == null || this.B1 != R2) {
                                    this.B1 = R2;
                                    String l = to9.l(new StringBuilder(), (int) (R2 * 100.0f), "%");
                                    im1 im1Var5 = this.s1;
                                    this.C1 = new StaticLayout(l, textPaint2, im1Var5 == null ? 1 : im1Var5.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                }
                                this.z1.setColor(textPaint2.getColor());
                                if (radialProgress23.a() == i10) {
                                    float b2 = (radialProgress23.c ? radialProgress23.j : radialProgress23.i).b();
                                    int color2 = textPaint2.getColor();
                                    float f23 = 1.0f - b2;
                                    this.z1.setAlpha((int) (Color.alpha(color2) * f23));
                                    textPaint2.setAlpha((int) (Color.alpha(color2) * b2));
                                    textPaint2.linkColor = textPaint2.getColor();
                                    if (this.s1 != null) {
                                        float f24 = (b2 * f6) + 0.8f;
                                        canvas3.save();
                                        canvas3.scale(f24, f24, this.i1 / 2.0f, this.s1.d.getHeight() / 2.0f);
                                        canvas3.translate((this.i1 - this.s1.d.getWidth()) / 2.0f, f3);
                                        this.s1.a = ((this.i1 - r1.d.getWidth()) / 2.0f) + f5;
                                        this.s1.b = f22;
                                        int color3 = textPaint2.getColor();
                                        im1 im1Var6 = this.s1;
                                        axa.g(this, false, color3, 0, im1Var6.g, 1, im1Var6.d, im1Var6.f, canvas3, false);
                                        im1 im1Var7 = this.s1;
                                        km1Var2 = this;
                                        um.drawAnimatedEmojis(canvas, im1Var7.d, im1Var7.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, N(textPaint2.getColor()));
                                        canvas3 = canvas;
                                        canvas3.restore();
                                    } else {
                                        km1Var2 = this;
                                    }
                                    textPaint2.setAlpha((int) (Color.alpha(color2) * f23));
                                    textPaint2.linkColor = textPaint2.getColor();
                                    float f25 = (f23 * f6) + 0.8f;
                                    canvas3.save();
                                    canvas3.scale(f25, f25, km1Var2.i1 / 2.0f, km1Var2.A1.getHeight() / 2.0f);
                                    canvas3.translate((km1Var2.i1 - km1Var2.A1.getWidth()) / 2.0f, f3);
                                    km1Var2.A1.draw(canvas3);
                                    canvas3.restore();
                                    canvas3.save();
                                    canvas3.translate(f3, ul.M(4.0f) + km1Var2.A1.getHeight());
                                    canvas3.scale(f25, f25, km1Var2.i1 / 2.0f, km1Var2.C1.getHeight() / 2.0f);
                                    canvas3.translate((km1Var2.i1 - km1Var2.C1.getWidth()) / 2.0f, f3);
                                    km1Var2.C1.draw(canvas3);
                                    canvas3.restore();
                                    textPaint2.setColor(color2);
                                    textPaint2.linkColor = color2;
                                } else {
                                    km1Var2 = this;
                                    canvas3.save();
                                    canvas3.translate((km1Var2.i1 - km1Var2.A1.getWidth()) / 2.0f, f3);
                                    km1Var2.A1.draw(canvas3);
                                    canvas3.restore();
                                    canvas3.save();
                                    canvas3.translate((km1Var2.i1 - km1Var2.C1.getWidth()) / 2.0f, ul.M(4.0f) + km1Var2.A1.getHeight());
                                    km1Var2.C1.draw(canvas3);
                                    canvas3.restore();
                                }
                                km1Var = km1Var2;
                                f4 = f5;
                            } else {
                                f3 = f2;
                                canvas3 = canvas2;
                                im1 im1Var8 = this.s1;
                                if (im1Var8 != null) {
                                    float height3 = im1Var8.d.getHeight();
                                    if (d < 1.0f) {
                                        height3 = ul.T1(this.p1, height3, d);
                                        RectF rectF4 = ul.P;
                                        rectF4.set(f3, -ul.M(20.0f), getWidth(), height3);
                                        canvas3.saveLayerAlpha(rectF4, yt7.d4, 31);
                                    } else {
                                        canvas3.save();
                                    }
                                    canvas3.translate(((this.i1 - ul.M(16.0f)) - this.s1.d.getWidth()) / 2.0f, f3);
                                    this.s1.a = (((this.i1 - ul.M(16.0f)) - this.s1.d.getWidth()) / 2.0f) + f19;
                                    im1 im1Var9 = this.s1;
                                    im1Var9.b = f22;
                                    int color4 = im1Var9.e.getColor();
                                    im1 im1Var10 = this.s1;
                                    float f26 = height3;
                                    f4 = f19;
                                    axa.g(this, false, color4, 0, im1Var10.g, 1, im1Var10.d, im1Var10.f, canvas3, false);
                                    im1 im1Var11 = this.s1;
                                    StaticLayout staticLayout6 = im1Var11.d;
                                    qm qmVar2 = im1Var11.h;
                                    ColorFilter N = N(textPaint2.getColor());
                                    km1Var = this;
                                    um.drawAnimatedEmojis(canvas, staticLayout6, qmVar2, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, N);
                                    canvas3 = canvas;
                                    if (d < 1.0f && km1Var.w1 != null) {
                                        canvas3.save();
                                        if (km1Var.r1 == null) {
                                            km1Var.r1 = new uo3((byte) 8);
                                        }
                                        canvas3.translate((-((km1Var.i1 - ul.M(16.0f)) - km1Var.s1.d.getWidth())) / 2.0f, f3);
                                        RectF rectF5 = ul.P;
                                        rectF5.set((km1Var.t1 - km1Var.w1.c) + ul.M(8.0f), (km1Var.u1 - km1Var.v1) - ul.M(6.0f), ul.M(6.0f) + km1Var.t1, km1Var.u1);
                                        float f27 = 1.0f - d;
                                        km1Var.r1.p(canvas3, rectF5, f27);
                                        rectF5.set((km1Var.t1 - km1Var.w1.c) - ul.M(16.0f), (km1Var.u1 - km1Var.v1) - ul.M(6.0f), (km1Var.t1 - km1Var.w1.c) + ul.M(8.0f), km1Var.u1);
                                        km1Var.r1.r(canvas3, rectF5, 2, f27);
                                        rectF5.set(f3, f26 - ul.M(12.0f), km1Var.getWidth(), f26);
                                        km1Var.r1.r(canvas3, rectF5, 3, (1.0f - f27) * f27 * 4.0f);
                                        canvas3.restore();
                                    }
                                    canvas3.restore();
                                    if (d < 1.0f && (hsbVar = km1Var.w1) != null) {
                                        hsbVar.c((km1Var.t1 - hsbVar.c) + ul.M(5.0f), (km1Var.u1 - (km1Var.v1 / 2.0f)) - ul.M(1.0f), 1.0f - d, km1Var.s1.e.getColor(), canvas3);
                                    }
                                } else {
                                    km1Var = this;
                                    f4 = f19;
                                }
                            }
                            canvas3.restore();
                            im1Var = km1Var.s1;
                            if (im1Var != null) {
                                im1Var.d.getHeight();
                            }
                            staticLayout2 = km1Var.x1;
                            if (staticLayout2 != null) {
                                staticLayout2.getHeight();
                            }
                            km1Var.getHeight();
                            nvbVar = km1Var.g1;
                            if (nvbVar == null) {
                                nvbVar.c(km1Var.u0, km1Var.t0 + ul.M(4.0f), km1Var.getMeasuredWidth(), km1Var.v0);
                            } else {
                                svb.q(km1Var.u0, km1Var.t0 + ul.M(4.0f), km1Var.getMeasuredWidth(), km1Var.v0);
                            }
                            float a = km1Var.h.a(0.02f);
                            canvas3.save();
                            rectF = km1Var.o0;
                            canvas3.scale(a, a, rectF.centerX(), rectF.centerY());
                            if (km1Var.x1 != null) {
                                canvas3.drawRoundRect(rectF, ul.M(15.0f), ul.M(15.0f), km1Var.Q("paintChatActionBackgroundSelected"));
                                if (km1Var.S()) {
                                    canvas3.drawRoundRect(rectF, ul.M(15.0f), ul.M(15.0f), km1Var.Q("paintChatActionBackgroundDarken"));
                                }
                                float f28 = km1Var.g2;
                                Paint paint2 = km1Var.h2;
                                if (f28 > f3) {
                                    canvas3.drawRoundRect(rectF, ul.M(15.0f), ul.M(15.0f), paint2);
                                }
                                if (km1Var.getMessageObject().D == 31 || km1Var.getMessageObject().D == 37 || km1Var.getMessageObject().D == 33) {
                                    boolean b3 = nvbVar != null ? nvbVar.b() : svb.j1();
                                    int color5 = paint2.getColor();
                                    if (b3) {
                                        i24 = 620756991;
                                    }
                                    paint2.setColor(i24);
                                    canvas3.drawRoundRect(rectF, ul.M(15.0f), ul.M(15.0f), paint2);
                                    paint2.setColor(color5);
                                }
                                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = km1Var.b2;
                                if ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (km1Var.getMessageObject().D == 31 || km1Var.getMessageObject().D == 37 || km1Var.getMessageObject().D == 33 || km1Var.getMessageObject().D == 21 || km1Var.getMessageObject().D == 22 || km1Var.getMessageObject().D == 24)) {
                                    km1Var.invalidate();
                                } else {
                                    km1Var.U1.rewind();
                                    km1Var.U1.addRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), Path.Direction.CW);
                                    canvas3.save();
                                    canvas3.clipPath(km1Var.U1);
                                    s2b s2bVar = km1Var.V1;
                                    s2bVar.d(canvas3);
                                    if (!s2bVar.g) {
                                        km1Var.invalidate();
                                    }
                                    canvas3.restore();
                                }
                            }
                            z = k97Var.q;
                            float f29 = km1Var.c0;
                            if (z) {
                                if (f29 != f3) {
                                    f29 -= 0.10666667f;
                                    km1Var.c0 = f29;
                                }
                            } else if (f29 != 1.0f) {
                                f29 += 0.10666667f;
                                km1Var.c0 = f29;
                            }
                            i9 = Utilities.i(f29, 1.0f, f3);
                            km1Var.c0 = i9;
                            if (i9 != f3) {
                                if (km1Var.b0 == null) {
                                    km1Var.b0 = new RadialProgressView(km1Var.getContext());
                                }
                                int M7 = ul.M(16.0f);
                                canvas3.save();
                                float f30 = km1Var.c0;
                                canvas3.scale(f30, f30, rectF.centerX(), rectF.centerY());
                                km1Var.b0.setSize(M7);
                                km1Var.b0.setProgressColor(svb.v0(svb.Zc));
                                km1Var.b0.a(canvas3, rectF.centerX(), rectF.centerY());
                                canvas3.restore();
                            }
                            if (km1Var.c0 != 1.0f && km1Var.x1 != null) {
                                canvas3.save();
                                float f31 = 1.0f - km1Var.c0;
                                canvas3.scale(f31, f31, rectF.centerX(), rectF.centerY());
                                canvas3.translate(f4, rectF.top + ul.M(7.0f));
                                canvas3.translate(((km1Var.i1 - ul.M(16.0f)) - km1Var.x1.getWidth()) / 2.0f, f3);
                                km1Var.x1.draw(canvas3);
                                canvas3.restore();
                            }
                            if (!k97Var.r) {
                                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = km1Var.b2;
                                if (tL_messageActionStarGiftOnchainOffer2 != null && km1Var.c2) {
                                }
                                lf6 lf6Var = km1Var.n;
                                if (lf6Var != null) {
                                    lf6Var.e(rectF);
                                    km1Var.n.j(16.0f);
                                    km1Var.n.a();
                                    km1Var.n.draw(canvas3);
                                    if (km1Var.n.c()) {
                                        km1Var.n.b = -1L;
                                    }
                                }
                                canvas3.restore();
                                if (km1Var.M1 != null && km1Var.R1 != null && km1Var.S1 != null) {
                                    Q = km1Var.Q("paintChatActionBackground");
                                    Paint Q2 = km1Var.Q("paintChatActionBackgroundDarken");
                                    float M8 = (km1Var.M1.right - ul.M(65.0f)) + ul.M(2.0f);
                                    float M9 = km1Var.M1.top - ul.M(2.0f);
                                    if (nvbVar == null) {
                                        nvbVar.c(km1Var.u0 + M8, km1Var.t0 + ul.M(4.0f) + M9, km1Var.getMeasuredWidth(), km1Var.v0);
                                    } else {
                                        svb.q(km1Var.u0 + M8, km1Var.t0 + ul.M(4.0f) + M9, km1Var.getMeasuredWidth(), km1Var.v0);
                                    }
                                    canvas3.save();
                                    canvas3.translate(M8, M9);
                                    ColorFilter colorFilter = Q.getColorFilter();
                                    PathEffect pathEffect = Q.getPathEffect();
                                    b = nvbVar == null ? nvbVar.b() : svb.j1();
                                    colorMatrixColorFilter = km1Var.P1;
                                    if (colorMatrixColorFilter != null || km1Var.O1 != b) {
                                        colorMatrix = new ColorMatrix();
                                        if ((Q.getColorFilter() instanceof ColorMatrixColorFilter) && Build.VERSION.SDK_INT >= 26) {
                                            ((ColorMatrixColorFilter) Q.getColorFilter()).getColorMatrix(colorMatrix);
                                        }
                                        ul.h(colorMatrix, !b ? 0.1f : -0.08f);
                                        ul.i(colorMatrix, b ? 0.15f : 0.1f);
                                        ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                                        km1Var.P1 = colorMatrixColorFilter2;
                                        km1Var.O1 = b;
                                        colorMatrixColorFilter = colorMatrixColorFilter2;
                                    }
                                    Q.setColorFilter(colorMatrixColorFilter);
                                    Q.setPathEffect(km1Var.Q1);
                                    canvas3.drawPath(km1Var.R1, Q);
                                    Q.setColorFilter(colorFilter);
                                    Q.setPathEffect(pathEffect);
                                    if (km1Var.S()) {
                                        PathEffect pathEffect2 = Q2.getPathEffect();
                                        Q2.setPathEffect(km1Var.Q1);
                                        canvas3.drawPath(km1Var.R1, Q2);
                                        Q2.setPathEffect(pathEffect2);
                                    }
                                    canvas3.rotate(45.0f, ul.M(40.43f), ul.M(24.56f));
                                    km1Var.S1.c(ul.M(40.43f) - (km1Var.S1.c / 2.0f), ul.M(26.0f), 1.0f, -1, canvas3);
                                    canvas3.restore();
                                }
                            }
                            if (km1Var.n == null) {
                                lf6 lf6Var2 = new lf6(nvbVar);
                                km1Var.n = lf6Var2;
                                lf6Var2.setCallback(km1Var);
                                lf6 lf6Var3 = km1Var.n;
                                lf6Var3.t = 2.0f;
                                lf6Var3.D = true;
                                lf6Var3.g(svb.r1(0.08f, -1), svb.r1(0.2f, -1), svb.r1(0.2f, -1), svb.r1(0.7f, -1));
                                km1Var.n.x.setStrokeWidth(ul.M(1.0f));
                            }
                            lf6 lf6Var4 = km1Var.n;
                            lf6Var4.c = -1L;
                            lf6Var4.e(rectF);
                            km1Var.n.j(16.0f);
                            km1Var.n.draw(canvas3);
                            canvas3.restore();
                            if (km1Var.M1 != null) {
                                Q = km1Var.Q("paintChatActionBackground");
                                Paint Q22 = km1Var.Q("paintChatActionBackgroundDarken");
                                float M82 = (km1Var.M1.right - ul.M(65.0f)) + ul.M(2.0f);
                                float M92 = km1Var.M1.top - ul.M(2.0f);
                                if (nvbVar == null) {
                                }
                                canvas3.save();
                                canvas3.translate(M82, M92);
                                ColorFilter colorFilter2 = Q.getColorFilter();
                                PathEffect pathEffect3 = Q.getPathEffect();
                                if (nvbVar == null) {
                                }
                                colorMatrixColorFilter = km1Var.P1;
                                if (colorMatrixColorFilter != null) {
                                }
                                colorMatrix = new ColorMatrix();
                                if (Q.getColorFilter() instanceof ColorMatrixColorFilter) {
                                    ((ColorMatrixColorFilter) Q.getColorFilter()).getColorMatrix(colorMatrix);
                                }
                                ul.h(colorMatrix, !b ? 0.1f : -0.08f);
                                ul.i(colorMatrix, b ? 0.15f : 0.1f);
                                ColorMatrixColorFilter colorMatrixColorFilter22 = new ColorMatrixColorFilter(colorMatrix);
                                km1Var.P1 = colorMatrixColorFilter22;
                                km1Var.O1 = b;
                                colorMatrixColorFilter = colorMatrixColorFilter22;
                                Q.setColorFilter(colorMatrixColorFilter);
                                Q.setPathEffect(km1Var.Q1);
                                canvas3.drawPath(km1Var.R1, Q);
                                Q.setColorFilter(colorFilter2);
                                Q.setPathEffect(pathEffect3);
                                if (km1Var.S()) {
                                }
                                canvas3.rotate(45.0f, ul.M(40.43f), ul.M(24.56f));
                                km1Var.S1.c(ul.M(40.43f) - (km1Var.S1.c / 2.0f), ul.M(26.0f), 1.0f, -1, canvas3);
                                canvas3.restore();
                            }
                        }
                    }
                    f += M;
                    i6 = k97Var.D;
                    if (i6 != 31) {
                    }
                    i7 = 33;
                    f -= ul.M(3.66f);
                    canvas3.translate(f19, f);
                    if (this.j1 == null) {
                    }
                    float f212 = M2;
                    canvas3.restore();
                    staticLayout = this.j1;
                    int i242 = TLObject.FLAG_28;
                    if (staticLayout != null) {
                    }
                    i8 = i7;
                    canvas2 = canvas3;
                    f2 = 0.0f;
                    float M62 = f212 + ul.M(4.0f);
                    if (k97Var.D == 18) {
                    }
                    float f222 = M62;
                    canvas2.save();
                    canvas2.translate(f19, f222);
                    if (k97Var.D != i5) {
                    }
                    canvas3.restore();
                    im1Var = km1Var.s1;
                    if (im1Var != null) {
                    }
                    staticLayout2 = km1Var.x1;
                    if (staticLayout2 != null) {
                    }
                    km1Var.getHeight();
                    nvbVar = km1Var.g1;
                    if (nvbVar == null) {
                    }
                    float a2 = km1Var.h.a(0.02f);
                    canvas3.save();
                    rectF = km1Var.o0;
                    canvas3.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    if (km1Var.x1 != null) {
                    }
                    z = k97Var.q;
                    float f292 = km1Var.c0;
                    if (z) {
                    }
                    i9 = Utilities.i(f292, 1.0f, f3);
                    km1Var.c0 = i9;
                    if (i9 != f3) {
                    }
                    if (km1Var.c0 != 1.0f) {
                        canvas3.save();
                        float f312 = 1.0f - km1Var.c0;
                        canvas3.scale(f312, f312, rectF.centerX(), rectF.centerY());
                        canvas3.translate(f4, rectF.top + ul.M(7.0f));
                        canvas3.translate(((km1Var.i1 - ul.M(16.0f)) - km1Var.x1.getWidth()) / 2.0f, f3);
                        km1Var.x1.draw(canvas3);
                        canvas3.restore();
                    }
                    if (!k97Var.r) {
                    }
                    if (km1Var.n == null) {
                    }
                    lf6 lf6Var42 = km1Var.n;
                    lf6Var42.c = -1L;
                    lf6Var42.e(rectF);
                    km1Var.n.j(16.0f);
                    km1Var.n.draw(canvas3);
                    canvas3.restore();
                    if (km1Var.M1 != null) {
                    }
                } else {
                    km1Var = this;
                }
                km1Var.L(canvas3, false);
                km1Var.w2.a();
                canvas3.restore();
            }
            is5 is5Var = (is5) qh7.s1(i21).p4.get(k97Var.k.local_id);
            if (is5Var != null) {
                radialProgress22.o(true, is5Var.X);
                radialProgress22.setCircleRadius(((int) (imageReceiver.N0 * 0.5f)) + 1);
                radialProgress22.G = ul.M(24.0f);
                radialProgress22.g(svb.cf, svb.df, svb.ef, svb.ff);
                if (is5Var.X == 1.0f) {
                    radialProgress22.setIcon(4, true, true);
                } else {
                    radialProgress22.setIcon(3, true, true);
                }
            }
            radialProgress22.draw(canvas3);
        }
        i = 22;
        textPaint = this.s0;
        i3 = i;
        arrayList = this.p0;
        if (textPaint != null) {
        }
        i4 = i21;
        radialProgress2 = radialProgress22;
        i5 = i3;
        if (this.s0 != null) {
            canvas3.save();
            canvas3.translate(this.U, this.S - this.Q);
            if (this.P.getPaint() != this.s0) {
            }
            canvas3.save();
            axa.d(canvas3, arrayList);
            this.P.draw(canvas3);
            hm1Var = this.f1;
            if (hm1Var != null) {
            }
            StaticLayout staticLayout42 = this.P;
            qm qmVar3 = this.r0;
            StaticLayout staticLayout52 = this.M;
            um.drawAnimatedEmojis(canvas, staticLayout42, qmVar3, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, staticLayout52 != null ? null : N(staticLayout52.getPaint().getColor()));
            canvas3 = canvas;
            canvas3.restore();
            size = arrayList.size();
            i12 = 0;
            while (i12 < size) {
            }
            canvas3.restore();
        }
        if (T()) {
        }
        km1Var = this;
        km1Var.L(canvas3, false);
        km1Var.w2.a();
        canvas3.restore();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        k97 k97Var = this.P0;
        if (TextUtils.isEmpty(this.R0) && k97Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.r2;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder(!TextUtils.isEmpty(this.R0) ? this.R0 : k97Var.v);
            for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(characterStyle);
                int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle);
                spannableStringBuilder.removeSpan(characterStyle);
                spannableStringBuilder.setSpan(new r1((Object) this, (Object) characterStyle, (byte) 3), spanStart, spanEnd, 33);
            }
            this.r2 = spannableStringBuilder;
        }
        if (Build.VERSION.SDK_INT < 24) {
            accessibilityNodeInfo.setContentDescription(spannableStringBuilder.toString());
        } else {
            accessibilityNodeInfo.setText(spannableStringBuilder);
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        RectF rectF = this.o0;
        this.T1.layout((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        axc axcVar = this.I0;
        zwc zwcVar = axcVar == null ? null : axcVar.m;
        if (zwcVar != null) {
            zwcVar.layout(0, 0, ul.M(42.0f), ul.M(42.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        float f;
        float f2;
        int i3;
        boolean T;
        xb9 xb9Var;
        float f3;
        boolean z;
        boolean Y;
        float f4;
        float M;
        float f5;
        float M2;
        StaticLayout staticLayout;
        float f6;
        float f7;
        TLRPC.Message message;
        int measuredWidth;
        int i4;
        int M3;
        int i5;
        int M4;
        int i6;
        axc axcVar = this.I0;
        zwc zwcVar = axcVar == null ? null : axcVar.m;
        if (zwcVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ul.M(42.0f), TLObject.FLAG_30);
            zwcVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        k97 k97Var = this.P0;
        if (k97Var == null && this.R0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(14.0f) + this.l0 + this.O);
            return;
        }
        if (W(k97Var)) {
            this.i1 = f10.y(64.0f, (ul.q.y - a.getCurrentActionBarHeight()) - ul.m, (int) (ul.Q1() ? ul.Q0() * 0.6f : (ul.q.x * 0.62f) - ul.M(34.0f)));
            if ((!ul.Q1() && ((i6 = k97Var.D) == 18 || i6 == 30 || X())) || k97Var.D == 35) {
                this.i1 = (int) (this.i1 * 1.2f);
            }
            this.h1 = this.i1 - ul.M(106.0f);
            if (k97Var.D == 31) {
                this.i1 = Math.min(this.i1, ul.M(192.0f));
                this.h1 = ul.M(78.0f);
            }
            if (k97Var.D == 33) {
                this.i1 = Math.min(this.i1, ul.M(220.0f));
                this.h1 = ul.M(78.0f);
            }
            int i7 = k97Var.D;
            ImageReceiver imageReceiver = this.I;
            if (i7 == 37) {
                this.h1 = ul.M(52.0f);
                imageReceiver.q0(ul.M(14.0f));
            } else if (Y()) {
                imageReceiver.q0(this.h1 / 2);
            } else {
                imageReceiver.q0(0);
            }
        }
        int max = Math.max(ul.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.V != max) {
            this.C0 = true;
            this.V = max;
            w();
        }
        if (k97Var != null) {
            f = 30.0f;
            if (k97Var.D == 11) {
                i5 = ul.u;
                M4 = ul.M(10.0f);
            } else if (W(k97Var)) {
                i5 = this.i1;
                M4 = ul.M(12.0f);
            } else if (U()) {
                f2 = 140.0f;
                i3 = (this.I0.q0 == null ? ul.M(140.0f) : ((int) Math.ceil(r3.q0.h())) + ul.M(150.0f)) + ul.M(8.0f);
                T = T();
                xb9Var = this.E0;
                if (T) {
                    r9 = to9.w(8.0f, this.H0.P, this.H0.p ? 0 : ul.M(16.0f) + this.S + this.O);
                    if (!xb9Var.p) {
                        M3 = ul.M(8.0f) + xb9Var.m;
                        xb9Var.n = M3;
                        r9 += M3;
                    }
                    f4 = 8.0f;
                    f5 = 24.0f;
                } else {
                    mmb mmbVar = this.O0;
                    if (mmbVar != null) {
                        r9 = ul.M(12.0f) + ul.M(f2) + ((int) mmbVar.f.h()) + (mmbVar.i ? ul.M(40.0f) : 0);
                        if (!xb9Var.p) {
                            M3 = ul.M(8.0f) + xb9Var.m;
                            xb9Var.n = M3;
                            r9 += M3;
                        }
                    } else if (W(k97Var)) {
                        if (k97Var != null) {
                            f3 = 16.0f;
                            if (k97Var.D == 25) {
                                z = true;
                                int P = P(k97Var);
                                Y = Y();
                                f4 = 8.0f;
                                int i8 = this.S + this.O;
                                if (Y) {
                                    M = (this.s1 == null ? 0 : ul.M(4.0f) + r13.d.getHeight()) + (this.i1 * 0.075f) + i8 + P + ul.M(4.0f);
                                } else {
                                    int M5 = ul.M(4.0f) + i8;
                                    int M6 = ul.M(f3);
                                    if (P > 0) {
                                        M6 = (M6 << 1) + P;
                                    }
                                    int i9 = M5 + M6;
                                    im1 im1Var = this.s1;
                                    M = i9 + (im1Var == null ? 0 : ul.M(4.0f) + im1Var.d.getHeight());
                                }
                                this.K1 = 0;
                                if (this.j1 == null) {
                                    float height = M + r15.getHeight();
                                    if (this.j1.getLineCount() > 1) {
                                        f5 = 24.0f;
                                        this.K1 = (this.j1.getHeight() - this.j1.getLineTop(1)) + this.K1;
                                    } else {
                                        f5 = 24.0f;
                                    }
                                    M2 = height + ul.M(z ? 6.0f : 0.0f);
                                    if (this.m1 != null) {
                                        M2 += ul.M(9.0f) + r4.getHeight();
                                    }
                                    if (this.l1 != null) {
                                        M2 += ul.M(f5);
                                    }
                                } else {
                                    f5 = 24.0f;
                                    M2 = M - ul.M(12.0f);
                                    this.K1 -= ul.M(f);
                                }
                                im1 im1Var2 = this.s1;
                                int height2 = im1Var2 != null ? 0 : im1Var2.d.getHeight();
                                if (this.s1 != null) {
                                    this.K1 = 0;
                                } else if (this.m1 != null) {
                                    this.K1 = to9.w(10.0f, height2, this.K1);
                                } else {
                                    k97 k97Var2 = this.P0;
                                    if (k97Var2.D == 18 || k97Var2.s4()) {
                                        this.K1 = f10.A(this.x1 == null ? 0.0f : 10.0f, height2, this.K1);
                                    } else if (this.P0.D == 30) {
                                        this.K1 = f10.A(20.0f, height2, this.K1);
                                    } else if (this.o1) {
                                        this.K1 += height2;
                                    } else if (this.s1.d.getLineCount() > 2) {
                                        this.K1 = ((this.s1.d.getLineCount() * (this.s1.d.getLineBottom(0) - this.s1.d.getLineTop(0))) - 2) + this.K1;
                                    }
                                }
                                if (this.l1 != null) {
                                    this.K1 = ul.M(f5) + this.K1;
                                }
                                int M7 = this.K1 - ul.M(z ? 14.0f : 0.0f);
                                this.K1 = M7;
                                i3 += M7;
                                int M8 = ul.M(14.0f) + this.O + i3;
                                staticLayout = this.x1;
                                RectF rectF = this.o0;
                                if (staticLayout == null) {
                                    float y = iq1.y((M8 - M2) - staticLayout.getHeight(), ul.M(8.0f), 2.0f, M2);
                                    if (this.P0.s4()) {
                                        y += ul.M(4.0f);
                                    }
                                    float f8 = (this.V - this.D1) / 2.0f;
                                    f6 = 2.0f;
                                    f7 = 18.0f;
                                    rectF.set(f8 - ul.M(18.0f), y - ul.M(8.0f), f8 + this.D1 + ul.M(18.0f), y + (this.x1 != null ? r8.getHeight() : 0) + ul.M(8.0f));
                                } else {
                                    f6 = 2.0f;
                                    f7 = 18.0f;
                                    i3 -= ul.M(40.0f);
                                    this.K1 -= ul.M(40.0f);
                                    k97 k97Var3 = this.P0;
                                    if (k97Var3 != null && (message = k97Var3.k) != null && (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                                        i3 -= ul.M(8.0f);
                                        this.K1 -= ul.M(8.0f);
                                    }
                                }
                                measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
                                s2b s2bVar = this.V1;
                                s2bVar.a.set(rectF);
                                s2bVar.b.set(rectF);
                                if (this.W1 != measuredWidth) {
                                    this.W1 = measuredWidth;
                                    s2bVar.f();
                                }
                                if (Y()) {
                                    int M9 = ul.M(4.0f) + this.S + this.O;
                                    this.e = 0;
                                    int M10 = ul.M(f3);
                                    if (P > 0) {
                                        M10 = (M10 << 1) + P;
                                    }
                                    this.e = M10;
                                    StaticLayout staticLayout2 = this.m1;
                                    if (staticLayout2 != null) {
                                        M10 = to9.w(10.0f, staticLayout2.getHeight(), M10);
                                        this.e = M10;
                                    }
                                    if (this.l1 != null) {
                                        M10 += ul.M(15.0f);
                                        this.e = M10;
                                    }
                                    int i10 = M10 + height2;
                                    this.e = i10;
                                    float f9 = (this.V - this.D1) / f6;
                                    if (this.x1 != null) {
                                        this.f = ul.M(7.0f) + i10 + M9;
                                        rectF.set(f9 - ul.M(f7), this.f, f9 + this.D1 + ul.M(f7), this.x1.getHeight() + this.f + (ul.M(8.0f) << 1));
                                        this.e = (int) (rectF.height() + ul.M(4.0f) + this.e);
                                    } else if (!X() && (i4 = k97Var.D) != 34 && i4 != 33 && i4 != 35) {
                                        rectF.set(f9 - ul.M(f7), this.f, f9 + this.D1 + ul.M(f7), ul.M(17.0f) + this.f + (ul.M(8.0f) << 1));
                                        this.e = ul.M(17.0f) + this.e;
                                    }
                                    int M11 = ul.M(15.0f) + this.e;
                                    this.e = M11;
                                    int M12 = ul.M(6.0f) + M9 + M11;
                                    if (!xb9Var.p) {
                                        int M13 = ul.M(8.0f) + xb9Var.m;
                                        xb9Var.n = M13;
                                        M12 += M13;
                                    }
                                    r9 = M12;
                                    if (this.Y1 != null) {
                                        r9 += ul.M(44.0f);
                                    }
                                }
                                rectF.inset(ul.M(5.0f), ul.M(1.0f));
                            }
                        } else {
                            f3 = 16.0f;
                        }
                        z = false;
                        int P2 = P(k97Var);
                        Y = Y();
                        f4 = 8.0f;
                        int i82 = this.S + this.O;
                        if (Y) {
                        }
                        this.K1 = 0;
                        if (this.j1 == null) {
                        }
                        im1 im1Var22 = this.s1;
                        if (im1Var22 != null) {
                        }
                        if (this.s1 != null) {
                        }
                        if (this.l1 != null) {
                        }
                        int M72 = this.K1 - ul.M(z ? 14.0f : 0.0f);
                        this.K1 = M72;
                        i3 += M72;
                        int M82 = ul.M(14.0f) + this.O + i3;
                        staticLayout = this.x1;
                        RectF rectF2 = this.o0;
                        if (staticLayout == null) {
                        }
                        measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
                        s2b s2bVar2 = this.V1;
                        s2bVar2.a.set(rectF2);
                        s2bVar2.b.set(rectF2);
                        if (this.W1 != measuredWidth) {
                        }
                        if (Y()) {
                        }
                        rectF2.inset(ul.M(5.0f), ul.M(1.0f));
                    }
                    f4 = 8.0f;
                    f5 = 24.0f;
                }
                if (this.P0 != null && !xb9Var.p) {
                    int M14 = ul.M(f4) + xb9Var.m;
                    xb9Var.n = M14;
                    i3 += M14;
                }
                if (X()) {
                    i3 = to9.w(f5, this.Q, i3);
                }
                if (k97Var == null && Y()) {
                    setMeasuredDimension(max, this.l0 + r9);
                } else {
                    setMeasuredDimension(max, ul.M(14.0f) + this.l0 + this.O + i3);
                }
                xb9Var.c = (getMeasuredHeight() - getPaddingTop()) - xb9Var.n;
            }
            i3 = M4 + i5;
            f2 = 140.0f;
            T = T();
            xb9Var = this.E0;
            if (T) {
            }
            if (this.P0 != null) {
                int M142 = ul.M(f4) + xb9Var.m;
                xb9Var.n = M142;
                i3 += M142;
            }
            if (X()) {
            }
            if (k97Var == null) {
            }
            setMeasuredDimension(max, ul.M(14.0f) + this.l0 + this.O + i3);
            xb9Var.c = (getMeasuredHeight() - getPaddingTop()) - xb9Var.n;
        }
        f = 30.0f;
        f2 = 140.0f;
        i3 = 0;
        T = T();
        xb9Var = this.E0;
        if (T) {
        }
        if (this.P0 != null) {
        }
        if (X()) {
        }
        if (k97Var == null) {
        }
        setMeasuredDimension(max, ul.M(14.0f) + this.l0 + this.O + i3);
        xb9Var.c = (getMeasuredHeight() - getPaddingTop()) - xb9Var.n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a9, code lost:
    
        if (r11.i == false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02e5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        is5 is5Var;
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        im1 im1Var;
        wb7 wb7Var;
        ck ckVar;
        im1 im1Var2;
        TLRPC.Message message2;
        boolean z;
        boolean z2;
        boolean z3;
        StaticLayout staticLayout;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        TLRPC.Message message3;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer;
        int i;
        km1 km1Var;
        boolean z8;
        dm1 dm1Var;
        k97 k97Var = this.P0;
        float x = motionEvent.getX() - (this.j0 / 2.0f);
        this.y0 = x;
        float y = motionEvent.getY() + getPaddingTop();
        this.z0 = y;
        boolean z9 = true;
        if (k97Var == null) {
            if (this.j2 != null) {
                if (motionEvent.getAction() == 0) {
                    if (x >= this.a1 && x <= this.b1) {
                        this.F = true;
                        return true;
                    }
                } else if (this.F) {
                    if (motionEvent.getAction() == 1) {
                        this.j2.onClick(this);
                        this.F = false;
                    } else if (motionEvent.getAction() == 3) {
                        this.F = false;
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        w5c w5cVar = this.n0;
        if (w5cVar == null || !w5cVar.d(motionEvent, false)) {
            mmb mmbVar = this.O0;
            if (mmbVar != null) {
                z51 z51Var = mmbVar.m;
                boolean contains = mmbVar.k.contains(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0) {
                    z51Var.c(contains);
                } else if (motionEvent.getAction() != 2) {
                    if (motionEvent.getAction() == 1) {
                        if (z51Var.i) {
                            mmbVar.b();
                        }
                        z51Var.c(false);
                    } else if (motionEvent.getAction() == 3) {
                        z51Var.c(false);
                    }
                }
            }
            if (!T() || !this.H0.e(this.F0, this.G0, motionEvent)) {
                if (U()) {
                    axc axcVar = this.I0;
                    float f = (this.j0 / 2.0f) + this.K0;
                    float paddingTop = this.L0 + getPaddingTop();
                    ArrayList arrayList = axcVar.c;
                    z51 z51Var2 = axcVar.Y;
                    float x3 = motionEvent.getX() - f;
                    float y2 = motionEvent.getY() - paddingTop;
                    km1 km1Var2 = axcVar.a;
                    if (motionEvent.getActionMasked() == 0) {
                        float x4 = motionEvent.getX() - f;
                        float y3 = motionEvent.getY() - paddingTop;
                        zwc zwcVar = axcVar.m;
                        if (zwcVar != null && zwcVar.n && axcVar.w.contains((int) x4, (int) y3)) {
                            if (!axcVar.D && axcVar.C <= 1.001f) {
                                axcVar.A = axcVar.g();
                                axcVar.B = axcVar.k.F * 0.14f;
                            }
                            ValueAnimator valueAnimator = axcVar.G;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                axcVar.G = null;
                            }
                            axcVar.D = false;
                            axcVar.x = motionEvent.getPointerId(0);
                            axcVar.y = motionEvent.getX();
                            axcVar.z = motionEvent.getY();
                            axcVar.r0 = false;
                            z51Var2.c(false);
                            if (km1Var2.getParent() != null) {
                                km1Var2.getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            axcVar.a(3.0f);
                            if (z9) {
                                if (this.I0.x != -1) {
                                    n();
                                    return true;
                                }
                                if (motionEvent.getAction() == 0) {
                                    this.A0 = motionEvent.getX();
                                    this.B0 = motionEvent.getY();
                                    v();
                                    return true;
                                }
                                if (motionEvent.getAction() != 2) {
                                    n();
                                    return true;
                                }
                                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                                if (Math.abs(motionEvent.getX() - this.A0) > scaledTouchSlop || Math.abs(motionEvent.getY() - this.B0) > scaledTouchSlop) {
                                    n();
                                    return true;
                                }
                            }
                        }
                        float M = ul.M(4.0f);
                        boolean z10 = x3 < M && x3 <= ((float) ul.M(206.0f)) - M && y2 >= M && y2 <= ((float) ul.M(140.0f)) - M;
                        if (axcVar.q0 != null) {
                            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = axcVar.l0;
                            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !axcVar.m0) {
                                float M2 = x3 - ((ul.M(206.0f) - axcVar.q0.j()) / 2.0f);
                                float M3 = y2 - ul.M(143.0f);
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    km1Var = km1Var2;
                                    if (((axa) obj).getBounds().contains((int) M2, (int) M3)) {
                                        z8 = true;
                                        break;
                                    }
                                    km1Var2 = km1Var;
                                }
                            }
                        }
                        km1Var = km1Var2;
                        z8 = false;
                        boolean z11 = !z10 || z8;
                        if (motionEvent.getAction() != 0) {
                            axcVar.r0 = z11;
                            z51Var2.c(z11);
                        } else if (motionEvent.getAction() == 2) {
                            if (axcVar.r0) {
                                z51Var2.c(z11);
                            }
                        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                            z9 = axcVar.r0;
                            boolean z12 = motionEvent.getAction() == 1 && z9 && z11;
                            axcVar.r0 = false;
                            z51Var2.c(false);
                            if (z12 && z8) {
                                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = axcVar.l0;
                                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                                    axcVar.m0 = true;
                                    hsb hsbVar = axcVar.q0;
                                    hsbVar.p(yx3.m(tL_messageActionGramTransfer2.comment, hsbVar.a.getFontMetricsInt(), false, null, 0));
                                    axcVar.d.addAll(arrayList);
                                    arrayList.clear();
                                    km1Var.requestLayout();
                                    km1Var.invalidate();
                                    if (z9) {
                                    }
                                }
                            }
                            if (z12 && (dm1Var = axcVar.s0) != null) {
                                dm1Var.run();
                            }
                            if (z9) {
                            }
                        }
                        z9 = axcVar.r0;
                        if (z9) {
                        }
                    } else {
                        if (axcVar.x != -1) {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 1) {
                                if (actionMasked == 2) {
                                    int findPointerIndex = motionEvent.findPointerIndex(axcVar.x);
                                    if (findPointerIndex < 0) {
                                        axcVar.j();
                                    } else {
                                        float f2 = 0.013962634f / ul.p;
                                        axcVar.A = xg4.A(motionEvent.getX(findPointerIndex), axcVar.y, f2, axcVar.A);
                                        axcVar.B = xg4.A(motionEvent.getY(findPointerIndex), axcVar.z, f2, axcVar.B);
                                        axcVar.y = motionEvent.getX(findPointerIndex);
                                        axcVar.z = motionEvent.getY(findPointerIndex);
                                        km1Var2.invalidate();
                                    }
                                } else if (actionMasked != 3) {
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == axcVar.x) {
                                        int i3 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                                        axcVar.x = motionEvent.getPointerId(i3);
                                        axcVar.y = motionEvent.getX(i3);
                                        axcVar.z = motionEvent.getY(i3);
                                    }
                                }
                                if (z9) {
                                }
                            }
                            axcVar.j();
                            if (z9) {
                            }
                        }
                        float M4 = ul.M(4.0f);
                        if (x3 < M4) {
                        }
                        if (axcVar.q0 != null) {
                        }
                        km1Var = km1Var2;
                        z8 = false;
                        if (z10) {
                        }
                        if (motionEvent.getAction() != 0) {
                        }
                        z9 = axcVar.r0;
                        if (z9) {
                        }
                    }
                    return true;
                }
                if (!this.E0.c(motionEvent)) {
                    int action = motionEvent.getAction();
                    ImageReceiver imageReceiver = this.I;
                    int i4 = this.H;
                    RectF rectF = this.o0;
                    View view = this.T1;
                    z51 z51Var3 = this.h;
                    if (action != 0) {
                        b = 4;
                        if (motionEvent.getAction() != 2) {
                            n();
                        }
                        if (this.F) {
                            if (motionEvent.getAction() == 2) {
                                if (x < this.a1 || x > this.b1) {
                                    z = false;
                                    this.F = false;
                                    z2 = z;
                                }
                            } else if (motionEvent.getAction() == 1) {
                                View.OnClickListener onClickListener = this.j2;
                                if (onClickListener != null) {
                                    onClickListener.onClick(this);
                                }
                                this.F = false;
                            } else if (motionEvent.getAction() == 3) {
                                this.F = false;
                            }
                            z2 = false;
                        } else if (this.E) {
                            int action2 = motionEvent.getAction();
                            if (action2 == 1) {
                                this.E = false;
                                view.setPressed(false);
                                z51Var3.c(false);
                                if (this.f1 != null && k97Var.C != null && (message2 = k97Var.k) != null && u0c.g(message2.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                                    this.f1.y(this, this.P0.O1());
                                } else if (this.o1 && !this.n1 && (im1Var2 = this.s1) != null) {
                                    int height = im1Var2.d.getHeight() - this.p1;
                                    this.n1 = true;
                                    hm1 hm1Var = this.f1;
                                    if (hm1Var != null) {
                                        hm1Var.h(this);
                                        if (getParent() instanceof ce9) {
                                            ((ce9) getParent()).A0(0, ul.M(24.0f) + height, null);
                                            return true;
                                        }
                                    }
                                } else if (this.O0 != null && this.M1.contains(motionEvent.getX(), motionEvent.getY())) {
                                    this.O0.b();
                                    return true;
                                }
                            } else if (action2 == 2) {
                                im1 im1Var3 = this.s1;
                                if (im1Var3 == null || !this.o1) {
                                    this.E = false;
                                } else {
                                    RectF rectF2 = ul.P;
                                    float f3 = im1Var3.a;
                                    rectF2.set(f3, im1Var3.b, im1Var3.d.getWidth() + f3, this.s1.b + r8.d.getHeight());
                                    if (!rectF2.contains(x, y)) {
                                        this.E = false;
                                    }
                                }
                                z = true;
                                z2 = z;
                            } else if (action2 == 3) {
                                this.E = false;
                                z51Var3.c(false);
                            }
                            z = false;
                            z2 = z;
                        } else {
                            if (this.a0) {
                                int action3 = motionEvent.getAction();
                                if (action3 == 1) {
                                    this.W = false;
                                    this.a0 = false;
                                    view.setPressed(false);
                                    z51Var3.c(false);
                                    if (this.b2 != null) {
                                        playSoundEffect(0);
                                        hm1 hm1Var2 = this.f1;
                                        e v = hm1Var2 != null ? hm1Var2.v() : LaunchActivity.S();
                                        if (v != null && this.b2 != null && this.P0 != null) {
                                            final h41 b0 = h41.b0(v);
                                            if (this.b2.buyer) {
                                                final Context context = getContext();
                                                int f1 = this.P0.f1();
                                                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.b2;
                                                HashMap hashMap = jz7.a;
                                                final long j = tL_messageActionStarGiftOnchainOffer2.offer_id;
                                                if (jz7.b(j)) {
                                                    TL_stars.cancelStarGiftOnchainOffer cancelstargiftonchainoffer = new TL_stars.cancelStarGiftOnchainOffer();
                                                    cancelstargiftonchainoffer.offer_msg_id = f1;
                                                    final int i5 = this.H;
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                                    sc scVar = new sc((byte) 0);
                                                    final nvb nvbVar = this.g1;
                                                    connectionsManager.sendRequestTyped(cancelstargiftonchainoffer, scVar, new fkc() { // from class: hz7
                                                        @Override // fkc
                                                        public final void a(Object obj2, Object obj3) {
                                                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                                            long j2 = j;
                                                            Context context2 = context;
                                                            int i6 = i5;
                                                            nvb nvbVar2 = nvbVar;
                                                            h41 h41Var = b0;
                                                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                                                jz7.g(j2);
                                                                wz7.v(context2, i6, nvbVar2, h41Var, tL_error, null);
                                                                return;
                                                            }
                                                            z65 p = jz7.p(context2, nvbVar2, h41Var, i6, tL_payments_starGiftOnchainOfferTx);
                                                            if (p == null) {
                                                                jz7.g(j2);
                                                                return;
                                                            }
                                                            ex7 ex7Var = new ex7(context2, i6, tL_messageActionStarGiftOnchainOffer2, tL_payments_starGiftOnchainOfferTx, p, nvbVar2, h41Var);
                                                            int i7 = az7.u2;
                                                            boolean[] zArr = new boolean[1];
                                                            ci7 ci7Var = new ci7((Object) zArr, (Object) new Runnable[]{c.D(i6).k(p, new p((Object) zArr, (Object) ci7Var, (Object) ex7Var, (byte) 23))}, (Object) ex7Var, (byte) 20);
                                                            ul.f3(ci7Var, 5000L);
                                                        }
                                                    });
                                                }
                                            } else {
                                                final Context context2 = getContext();
                                                final int f12 = this.P0.f1();
                                                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.b2;
                                                HashMap hashMap2 = jz7.a;
                                                final long j2 = tL_messageActionStarGiftOnchainOffer3.offer_id;
                                                final int i6 = this.H;
                                                if (jz7.k(i6, j2)) {
                                                    jz7.r(b0);
                                                } else if (jz7.b(j2)) {
                                                    TL_stars.acceptStarGiftOnchainOffer acceptstargiftonchainoffer = new TL_stars.acceptStarGiftOnchainOffer();
                                                    acceptstargiftonchainoffer.offer_msg_id = f12;
                                                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i6);
                                                    sc scVar2 = new sc((byte) 0);
                                                    final nvb nvbVar2 = this.g1;
                                                    connectionsManager2.sendRequestTyped(acceptstargiftonchainoffer, scVar2, new fkc() { // from class: gz7
                                                        @Override // fkc
                                                        public final void a(Object obj2, Object obj3) {
                                                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                                            long j3 = j2;
                                                            Context context3 = context2;
                                                            nvb nvbVar3 = nvbVar2;
                                                            int i7 = i6;
                                                            h41 h41Var = b0;
                                                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                                                jz7.g(j3);
                                                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                                                    wz7.v(context3, i7, nvbVar3, h41Var, tL_error, null);
                                                                    return;
                                                                } else {
                                                                    wz7.t(context3, nvbVar3, fg6.M0(2131749507, null), null);
                                                                    return;
                                                                }
                                                            }
                                                            z65 p = jz7.p(context3, nvbVar3, h41Var, i7, tL_payments_starGiftOnchainOfferTx);
                                                            if (p == null) {
                                                                jz7.g(j3);
                                                                return;
                                                            }
                                                            TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                                                            if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                                                try {
                                                                    z65 b2 = z65.b(tL_payments_starGiftOnchainOfferTxMessage);
                                                                    List list = b2.g;
                                                                    if (list == null) {
                                                                        list = Collections.singletonList(b2);
                                                                    }
                                                                    Iterator it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            break;
                                                                        } else if (((z65) it.next()).e != 3) {
                                                                            b2 = null;
                                                                            break;
                                                                        }
                                                                    }
                                                                    p.f = b2;
                                                                } catch (Exception e) {
                                                                    if4.g(e, true);
                                                                }
                                                            }
                                                            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer4 = tL_messageActionStarGiftOnchainOffer3;
                                                            TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer4.gift;
                                                            String j4 = starGift2 != null ? wz7.j(starGift2) : "";
                                                            az7 az7Var = new az7(context3, i7, tL_messageActionStarGiftOnchainOffer4.gift, nvbVar3);
                                                            az7Var.b1(ul.U2(fg6.a0(null, null, 2131749523, j4, wz7.m(tL_messageActionStarGiftOnchainOffer4.amount))), fg6.M0(2131749522, null));
                                                            String M0 = fg6.M0(2131749489, null);
                                                            SpannableStringBuilder n = wz7.n(tL_messageActionStarGiftOnchainOffer4.amount);
                                                            zqb zqbVar = az7Var.U1;
                                                            zqbVar.g(M0, n, null, null);
                                                            wz7.c(az7Var, tL_messageActionStarGiftOnchainOffer4.amount, tL_messageActionStarGiftOnchainOffer4.fee_bps, nvbVar3);
                                                            TL_stars.StarGift starGift3 = tL_messageActionStarGiftOnchainOffer4.gift;
                                                            if (starGift3 != null) {
                                                                wz7.b(az7Var, starGift3);
                                                                if (tL_messageActionStarGiftOnchainOffer4.gift.availability_total > 0) {
                                                                    zqbVar.g(fg6.M0(2131750254, null), fg6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer4.gift.availability_issued).concat(fg6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer4.gift.availability_total)), null, null);
                                                                }
                                                            }
                                                            TL_wallet.walletOnchainGiftActionOfferAccept walletonchaingiftactionofferaccept = new TL_wallet.walletOnchainGiftActionOfferAccept();
                                                            walletonchaingiftactionofferaccept.offer_address = tL_messageActionStarGiftOnchainOffer4.offer_address;
                                                            walletonchaingiftactionofferaccept.price = tL_messageActionStarGiftOnchainOffer4.amount;
                                                            TL_stars.StarGift starGift4 = tL_messageActionStarGiftOnchainOffer4.gift;
                                                            p.h = walletonchaingiftactionofferaccept;
                                                            p.i = starGift4;
                                                            long j5 = tL_messageActionStarGiftOnchainOffer4.offer_id;
                                                            boolean[] zArr = new boolean[1];
                                                            jz7.j(j5, Long.MAX_VALUE);
                                                            az7Var.setOnDismissListener(new dz7(zArr, j5, (byte) 1));
                                                            az7Var.q2.setVisibility(0);
                                                            String M02 = fg6.M0(2131749559, null);
                                                            m01 m01Var = new m01(context3, i7, f12, tL_messageActionStarGiftOnchainOffer4, nvbVar3, az7Var);
                                                            g61 g61Var = az7Var.X1;
                                                            g61Var.i(M02, false, true);
                                                            g61Var.setOnClickListener(new hy5(az7Var, m01Var, (byte) 14));
                                                            int i8 = tL_messageActionStarGiftOnchainOffer4.expires_at - 10;
                                                            hl6 hl6Var = new hl6((byte) 9);
                                                            az7Var.i2 = i8;
                                                            az7Var.j2 = hl6Var;
                                                            az7Var.W0();
                                                            az7Var.Y0(fg6.M0(2131749526, null));
                                                            az7Var.l2 = 2131749569;
                                                            az7Var.Z0(p);
                                                            String str = j4;
                                                            az7Var.X0(new nc7((Object) zArr, j5, i7, (Object) str, (byte) 15), new uu0(str, j5, i7, tL_messageActionStarGiftOnchainOffer4), new bz7(context3, i7, nvbVar3, az7Var, (byte) 0));
                                                            az7Var.show();
                                                        }
                                                    });
                                                }
                                            }
                                        }
                                        invalidate();
                                    } else if (this.f1 != null) {
                                        int i7 = k97Var.D;
                                        if (i7 == 37) {
                                            playSoundEffect(0);
                                            e S = LaunchActivity.S();
                                            if (S != null) {
                                                new sq2(S, ((TLRPC.TL_messageActionChangeCommunity) k97Var.k.action).community_id, null, null).show();
                                            }
                                        } else if (i7 == 31) {
                                            playSoundEffect(0);
                                            f0();
                                        } else if (i7 == 25) {
                                            playSoundEffect(0);
                                            if (this.f1 != null) {
                                                ul.e3(new qk1(this, (TLRPC.TL_messageActionGiftCode) this.P0.k.action, (byte) 1));
                                            }
                                        } else if (i7 == 18) {
                                            playSoundEffect(0);
                                            e0();
                                        } else if (i7 == 30) {
                                            playSoundEffect(0);
                                            f0();
                                        } else {
                                            TLRPC.Message message4 = k97Var.k;
                                            if (message4 != null) {
                                                TLRPC.MessageAction messageAction = message4.action;
                                                if ((messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) && ((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).balance_too_low) {
                                                    playSoundEffect(0);
                                                    TLRPC.Message message5 = this.P0.k;
                                                    if (message5 != null) {
                                                        TLRPC.SuggestedPost suggestedPost = message5.suggested_post;
                                                        if (suggestedPost != null) {
                                                            wb7Var = wb7.b(suggestedPost);
                                                        } else {
                                                            TLRPC.MessageAction messageAction2 = message5.action;
                                                            if (messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                                                                wb7Var = new wb7(ck.m(((TLRPC.TL_messageActionSuggestedPostApproval) messageAction2).price), r1.schedule_date);
                                                            }
                                                        }
                                                        ckVar = wb7Var.a;
                                                        if (ckVar != null && ckVar.a == dk.a) {
                                                            new q6b(getContext(), this.g1, wb7Var.a.a(), 13, vr4.i(i4, k97.B0(this.P0.k)), null, k97.B0(this.P0.k)).show();
                                                        }
                                                    }
                                                    wb7Var = null;
                                                    ckVar = wb7Var.a;
                                                    if (ckVar != null) {
                                                        new q6b(getContext(), this.g1, wb7Var.a.a(), 13, vr4.i(i4, k97.B0(this.P0.k)), null, k97.B0(this.P0.k)).show();
                                                    }
                                                }
                                            }
                                            if (((is5) qh7.s1(i4).p4.get(k97Var.k.local_id)) == null) {
                                                boolean z13 = this.y1;
                                                hm1 hm1Var3 = this.f1;
                                                if (z13) {
                                                    hm1Var3.n(this);
                                                } else {
                                                    hm1Var3.I(this);
                                                }
                                            }
                                        }
                                    }
                                } else if (action3 != 2) {
                                    if (action3 == 3) {
                                        this.W = false;
                                        this.a0 = false;
                                        view.setPressed(false);
                                        z51Var3.c(false);
                                    }
                                } else if (!W(k97Var) || (!rectF.contains(x, y) && !this.M1.contains(x, y))) {
                                    this.a0 = false;
                                    view.setPressed(false);
                                    z51Var3.c(false);
                                }
                            } else if (this.W) {
                                int action4 = motionEvent.getAction();
                                if (action4 == 1) {
                                    this.W = false;
                                    if (!this.o1 || this.n1 || (im1Var = this.s1) == null) {
                                        int i8 = k97Var.D;
                                        if (i8 == 31) {
                                            f0();
                                        } else if (i8 == 25) {
                                            if (this.f1 != null) {
                                                ul.e3(new qk1(this, (TLRPC.TL_messageActionGiftCode) this.P0.k.action, (byte) 1));
                                            }
                                        } else if (i8 == 18) {
                                            e0();
                                        } else if (i8 == 30) {
                                            f0();
                                        } else if (i8 == 33) {
                                            k97 k97Var2 = this.P0;
                                            if (k97Var2 != null && (message = k97Var2.k) != null) {
                                                TLRPC.MessageAction messageAction3 = message.action;
                                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                                                    starGift = ((TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction3).gift;
                                                } else if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                                    starGift = ((TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction3).gift;
                                                }
                                                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.slug)) {
                                                    playSoundEffect(0);
                                                    m2b m2bVar = new m2b(getContext(), this.H, 0L, this.g1, null);
                                                    m2bVar.h2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                                                    m2bVar.show();
                                                }
                                            }
                                        } else if (this.f1 != null) {
                                            if (i8 != 21 || (is5Var = (is5) qh7.s1(i4).p4.get(k97Var.k.local_id)) == null) {
                                                this.f1.n(this);
                                                playSoundEffect(0);
                                            } else {
                                                is5Var.a();
                                            }
                                        }
                                    } else {
                                        int height2 = im1Var.d.getHeight() - this.p1;
                                        this.n1 = true;
                                        hm1 hm1Var4 = this.f1;
                                        if (hm1Var4 != null) {
                                            hm1Var4.h(this);
                                            if (getParent() instanceof ce9) {
                                                ((ce9) getParent()).A0(0, ul.M(16.0f) + height2, null);
                                                return true;
                                            }
                                        }
                                    }
                                } else if (action4 != 2) {
                                    if (action4 == 3) {
                                        this.W = false;
                                    }
                                } else if (Y()) {
                                    if (!this.M1.contains(x, y)) {
                                        this.W = false;
                                    }
                                } else if (!imageReceiver.H(x, y)) {
                                    this.W = false;
                                }
                            }
                            z2 = false;
                        }
                    } else if (this.f1 != null) {
                        if ((k97Var.D == 11 || W(k97Var)) && imageReceiver.H(x, y)) {
                            this.W = true;
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (k97Var.D == 33 && this.M1.contains(x, y) && (this.x1 == null || !rectF.contains(x, y))) {
                            this.W = true;
                            z5 = true;
                        }
                        if (this.J1.i.q == 4 && (((i = k97Var.D) == 21 || i == 22) && this.M1.contains(x, y))) {
                            this.W = true;
                            z5 = true;
                        }
                        im1 im1Var4 = this.s1;
                        if (im1Var4 == null || !this.o1) {
                            z6 = z5;
                            b = 4;
                        } else {
                            RectF rectF3 = ul.P;
                            float f4 = im1Var4.a;
                            b = 4;
                            z6 = z5;
                            rectF3.set(f4, im1Var4.b, im1Var4.d.getWidth() + f4, this.s1.b + r1.d.getHeight());
                            if (rectF3.contains(x, y)) {
                                this.E = true;
                                z6 = true;
                            }
                        }
                        if (!W(k97Var) || this.x1 == null || (((tL_messageActionStarGiftOnchainOffer = this.b2) != null && this.c2 && jz7.l(i4, tL_messageActionStarGiftOnchainOffer.offer_id)) || !(rectF.contains(x, y) || (this.y1 && this.M1.contains(x, y))))) {
                            z7 = true;
                        } else {
                            z7 = true;
                            this.a0 = true;
                            view.setPressed(true);
                            z51Var3.c(true);
                            z6 = true;
                        }
                        if (!z6 && X()) {
                            this.E = z7;
                            z6 = true;
                        }
                        if (!z6) {
                            k97 k97Var3 = this.P0;
                            if (u0c.g((k97Var3 == null || (message3 = k97Var3.k) == null) ? null : message3.action, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                                this.E = true;
                                z6 = true;
                            }
                        }
                        if (z6) {
                            v();
                        }
                        z2 = z6;
                    } else {
                        b = 4;
                        z2 = false;
                    }
                    if (!z2 && (motionEvent.getAction() == 0 || ((this.x != null || this.y != null) && motionEvent.getAction() == 1))) {
                        im1 im1Var5 = this.s1;
                        if (im1Var5 != null && !im1Var5.f.isEmpty() && !this.G) {
                            ArrayList arrayList2 = this.s1.f;
                            int size2 = arrayList2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = arrayList2.get(i9);
                                i9++;
                                axa axaVar = (axa) obj2;
                                Rect bounds = axaVar.getBounds();
                                im1 im1Var6 = this.s1;
                                if (bounds.contains((int) (x - im1Var6.a), (int) (y - im1Var6.b))) {
                                    this.x = null;
                                    if (motionEvent.getAction() == 0) {
                                        this.y = axaVar;
                                        z2 = true;
                                    } else {
                                        axa axaVar2 = this.y;
                                        z3 = true;
                                        if (axaVar == axaVar2) {
                                            this.G = true;
                                            axaVar2.q = new dm1(this, b);
                                            float sqrt = (float) Math.sqrt(Math.pow(this.s1.d.getHeight(), 2.0d) + Math.pow(this.s1.d.getWidth(), 2.0d));
                                            axa axaVar3 = this.y;
                                            im1 im1Var7 = this.s1;
                                            axaVar3.j((int) (x - im1Var7.a), (int) (y - im1Var7.b), sqrt, false);
                                            invalidate();
                                        }
                                        z2 = true;
                                    }
                                }
                            }
                        }
                        z3 = true;
                        if (!z2 && (staticLayout = this.M) != null) {
                            if (x >= this.R) {
                                float f5 = this.S;
                                if (y >= f5 && x <= r5 + this.N && y <= r6 + this.O) {
                                    float f6 = y - f5;
                                    float f7 = x - this.T;
                                    if (!z2) {
                                        int lineForVertical = staticLayout.getLineForVertical((int) f6);
                                        int offsetForHorizontal = this.M.getOffsetForHorizontal(lineForVertical, f7);
                                        float lineLeft = this.M.getLineLeft(lineForVertical);
                                        if (lineLeft <= f7 && this.M.getLineWidth(lineForVertical) + lineLeft >= f7) {
                                            CharSequence charSequence = k97Var.v;
                                            if (charSequence instanceof Spannable) {
                                                URLSpan[] uRLSpanArr = (URLSpan[]) ((Spannable) charSequence).getSpans(offsetForHorizontal, offsetForHorizontal, URLSpan.class);
                                                if (uRLSpanArr.length != 0) {
                                                    if (motionEvent.getAction() == 0) {
                                                        this.x = uRLSpanArr[0];
                                                    } else {
                                                        URLSpan uRLSpan = uRLSpanArr[0];
                                                        URLSpan uRLSpan2 = this.x;
                                                        if (uRLSpan == uRLSpan2) {
                                                            d0(uRLSpan2);
                                                        }
                                                    }
                                                    z4 = z3;
                                                    z2 = z4;
                                                } else {
                                                    this.x = null;
                                                }
                                                z4 = z2;
                                                z2 = z4;
                                            }
                                        }
                                        this.x = null;
                                    }
                                }
                            }
                        }
                        this.x = null;
                    }
                    if (!z2) {
                        z2 = x(motionEvent);
                    }
                    return !z2 ? super.onTouchEvent(motionEvent) : z2;
                }
                return true;
            }
        }
        return true;
    }

    @Override // mg0
    public final boolean p() {
        hm1 hm1Var = this.f1;
        if (hm1Var != null) {
            return hm1Var.h0(this, this.y0, this.z0);
        }
        return false;
    }

    public void setCustomText(CharSequence charSequence) {
        this.R0 = charSequence;
        if (charSequence != null) {
            l0(false);
        }
    }

    public void setDelegate(hm1 hm1Var) {
        this.f1 = hm1Var;
    }

    public void setInvalidateColors(boolean z) {
        if (this.e1 == z) {
            return;
        }
        this.e1 = z;
        invalidate();
    }

    public void setInvalidateListener(Runnable runnable) {
        this.t2 = runnable;
    }

    public void setInvalidateWithParent(View view) {
        this.s = view;
    }

    public void setInvalidatesParent(boolean z) {
        this.s2 = z;
    }

    public void setMessageObject(k97 k97Var) {
        i0(k97Var, false);
    }

    public void setOnActionClickListener(View.OnClickListener onClickListener) {
        this.j2 = onClickListener;
    }

    public void setOverrideTextMaxWidth(int i) {
        this.k2 = i;
    }

    public void setScrimReaction(Integer num) {
        this.E0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.m0 != z) {
            this.m0 = z;
            V();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        this.J0 = z;
        axc axcVar = this.I0;
        if (axcVar != null) {
            axcVar.n(z);
        }
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((axa) obj).invalidateSelf();
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.M0) + f);
        this.M0 = f;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.J || drawable == this.n || super.verifyDrawable(drawable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:172:0x067e, code lost:
    
        if (r11 == false) goto L290;
     */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence L0;
        CharSequence charSequence3;
        boolean z;
        CharSequence Z;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList2;
        CharSequence charSequence4;
        int i;
        String G;
        CharSequence L02;
        CharSequence charSequence5;
        boolean z2;
        long j;
        boolean z3;
        SpannableStringBuilder spannableStringBuilder;
        long j2;
        TL_stars.StarGift starGift;
        String str;
        CharSequence U2;
        TL_stars.StarGift starGift2;
        String str2;
        CharSequence charSequence6;
        String q;
        TLRPC.Peer peer;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int i2;
        TLRPC.MessageMedia messageMedia;
        k97 k97Var = this.P0;
        int i3 = this.H;
        if (k97Var == null) {
            charSequence = this.R0;
        } else if (U()) {
            CharSequence q2 = c.D(i3).q(((TLRPC.TL_messageActionGramTransfer) k97Var.k.action).amount, false);
            if (!TextUtils.isEmpty(q2)) {
                charSequence = fg6.V(null, null, 2131742488, um.cloneSpans(k97Var.v), q2);
                if (charSequence == null) {
                    TLRPC.Message message2 = k97Var.k;
                    if (message2 == null || (messageMedia = message2.media) == null || messageMedia.ttl_seconds == 0) {
                        charSequence = um.cloneSpans(k97Var.v);
                    } else if (messageMedia.photo != null) {
                        charSequence = fg6.M0(2131753932, null);
                    } else {
                        TLRPC.Document document = messageMedia.document;
                        charSequence = ((document instanceof TLRPC.TL_documentEmpty) || ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && document == null)) ? messageMedia.voice ? fg6.M0(2131753914, null) : messageMedia.round ? fg6.M0(2131753925, null) : fg6.M0(2131753917, null) : um.cloneSpans(k97Var.v);
                    }
                }
            }
            charSequence = null;
            if (charSequence == null) {
            }
        } else {
            if (k97Var.h3()) {
                charSequence = k97Var.k.media.user_id != uic.h(i3).e() ? meb.e(new Object[0], 2131750831, true) : meb.e(new Object[]{qh7.s1(i3).X1(Long.valueOf(k97.B0(k97Var.k))).first_name}, 2131750830, true);
            } else {
                hm1 hm1Var = this.f1;
                if (hm1Var != null && hm1Var.c() == 0 && k97.E4(k97Var)) {
                    charSequence = vr4.c(qh7.s1(i3).j4.f(-k97.B0(k97Var.k), k97.c2(i3, k97Var.k, true, false)), k97Var);
                }
                charSequence = null;
            }
            if (charSequence == null) {
            }
        }
        k97 k97Var2 = this.P0;
        if (k97Var2 != null && k97Var2.j2) {
            charSequence = "";
        }
        if (k97Var2 != null && (message = k97Var2.k) != null && (messageAction = message.action) != null) {
            if (messageAction instanceof TLRPC.TL_messageActionTodoAppendTasks) {
                i2 = org.telegram.messenger.beta.R.drawable.mini_checklist_add;
            } else if (messageAction instanceof TLRPC.TL_messageActionTodoCompletions) {
                TLRPC.TL_messageActionTodoCompletions tL_messageActionTodoCompletions = (TLRPC.TL_messageActionTodoCompletions) messageAction;
                i2 = tL_messageActionTodoCompletions.incompleted.size() > tL_messageActionTodoCompletions.completed.size() ? org.telegram.messenger.beta.R.drawable.mini_checklist_undone : org.telegram.messenger.beta.R.drawable.mini_checklist_done;
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
                spannableStringBuilder2.insert(0, (CharSequence) "i ");
                spannableStringBuilder2.setSpan(new ro2(i2, 0), 0, 1, 33);
                charSequence = spannableStringBuilder2;
            }
        }
        F(this.V, charSequence);
        if (this.O0 != null) {
            this.M = null;
            this.O = 0;
            this.P = null;
            this.Q = 0;
            this.S = 0;
        }
        if (k97Var != null) {
            TLRPC.Message message3 = k97Var.k;
            if (message3 != null) {
                TLRPC.MessageAction messageAction2 = message3.action;
                if ((messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) && ((TLRPC.TL_messageActionSuggestedPostApproval) messageAction2).balance_too_low) {
                    E(null, null, charSequence, false, !se2.z(i3, 24, k97.B0(message3)) ? fg6.M0(2131744750, null) : null, 11, null, this.i1, false);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                }
            }
            CharSequence charSequence7 = charSequence;
            if (message3 != null) {
                TLRPC.MessageAction messageAction3 = message3.action;
                if ((messageAction3 instanceof TLRPC.TL_messageActionSuggestedPostApproval) && ((TLRPC.TL_messageActionSuggestedPostApproval) messageAction3).rejected) {
                    E(null, null, charSequence7, false, null, 11, null, this.i1, false);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                }
            }
            int i4 = k97Var.D;
            if (i4 == 11) {
                float M = ul.M(19.0f) + this.O;
                float f = ul.u;
                this.I.i0((this.V - ul.u) / 2.0f, M, f, f);
            } else if (i4 == 25) {
                B();
            } else {
                long j3 = 0;
                TextPaint textPaint = this.F1;
                if (i4 == 30) {
                    TLRPC.User X1 = qh7.s1(i3).X1(Long.valueOf(k97.B0(this.P0.k)));
                    TLRPC.MessageAction messageAction4 = k97Var.k.action;
                    if (messageAction4 instanceof TLRPC.TL_messageActionGiftStars) {
                        E(fg6.H(',', "ActionGiftStarsTitle", (int) ((TLRPC.TL_messageActionGiftStars) messageAction4).stars), null, ul.U2(this.P0.P3() ? fg6.a0(null, null, 2131754624, ijc.l(X1)) : fg6.M0(2131754623, null)), false, fg6.M0(2131754619, null), 11, null, this.i1, true);
                    } else if ((messageAction4 instanceof TLRPC.TL_messageActionStarGiftUnique) && ((TLRPC.TL_messageActionStarGiftUnique) messageAction4).refunded) {
                        long e = uic.h(i3).e();
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) k97Var.k.action;
                        if (k97Var.P3() != (!tL_messageActionStarGiftUnique.upgrade)) {
                            e = k97.B0(k97Var.k);
                        }
                        TLRPC.User X12 = qh7.s1(i3).X1(Long.valueOf(e));
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) fg6.M0(tL_messageActionStarGiftUnique.prepaid_upgrade ? 2131750382 : 2131750391, null)).append((CharSequence) " ");
                        if (X12 != null && X12.photo != null) {
                            spannableStringBuilder3.append((CharSequence) "a ");
                            jd0 jd0Var = new jd0(18.0f, i3, this);
                            jd0Var.e(X12);
                            spannableStringBuilder3.setSpan(jd0Var, spannableStringBuilder3.length() - 2, spannableStringBuilder3.length() - 1, 33);
                        }
                        spannableStringBuilder3.append((CharSequence) ijc.l(X12));
                        E(spannableStringBuilder3, null, fg6.M0(2131750383, null), false, fg6.M0(2131754619, null), 12, fg6.M0(2131749833, null), this.i1, true);
                    } else if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction4;
                        long j4 = tL_messageActionStarGift.convert_stars;
                        long e2 = uic.h(i3).e();
                        TLRPC.Peer peer2 = tL_messageActionStarGift.peer;
                        boolean z4 = peer2 != null && (!tL_messageActionStarGift.prepaid_upgrade || (peer2 instanceof TLRPC.TL_peerChannel));
                        boolean z5 = k97.B0(k97Var.k) == e2 && !z4;
                        long a1 = k97Var.a1();
                        if (!tL_messageActionStarGift.prepaid_upgrade && (peer = tL_messageActionStarGift.from_id) != null) {
                            a1 = ai3.n(peer);
                        }
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        TLObject b2 = qh7.s1(i3).b2(a1);
                        long n = ai3.n(tL_messageActionStarGift.to_id);
                        TLObject b22 = qh7.s1(i3).b2(n);
                        if (!tL_messageActionStarGift.can_upgrade || tL_messageActionStarGift.converted) {
                            z2 = z4;
                            j = n;
                        } else {
                            z2 = z4;
                            j = n;
                            if (tL_messageActionStarGift.upgrade_stars > 0 && !tL_messageActionStarGift.upgraded) {
                                z3 = true;
                                if (j == 0 && tL_messageActionStarGift.auction_acquired && b22 != null) {
                                    spannableStringBuilder4.append((CharSequence) fg6.M0(2131750388, null)).append((CharSequence) " ");
                                    if (!(b22 instanceof TLRPC.User) ? !(!(b22 instanceof TLRPC.Chat) || ((TLRPC.Chat) b22).photo == null) : ((TLRPC.User) b22).photo != null) {
                                        spannableStringBuilder4.append((CharSequence) "a ");
                                        jd0 jd0Var2 = new jd0(18.0f, i3, this);
                                        uc0 uc0Var = jd0Var2.c;
                                        uc0Var.o(b22);
                                        jd0Var2.b.U(b22, uc0Var, null);
                                        spannableStringBuilder4.setSpan(jd0Var2, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                                    }
                                    spannableStringBuilder = spannableStringBuilder4;
                                    spannableStringBuilder.append((CharSequence) ai3.t(b22));
                                    j2 = j4;
                                } else {
                                    spannableStringBuilder = spannableStringBuilder4;
                                    if (z5) {
                                        j2 = j4;
                                        spannableStringBuilder.append((CharSequence) fg6.M0(tL_messageActionStarGift.prepaid_upgrade ? 2131750382 : 2131750391, null)).append((CharSequence) " ");
                                        if (!(b2 instanceof TLRPC.User) ? !(!(b2 instanceof TLRPC.Chat) || ((TLRPC.Chat) b2).photo == null) : ((TLRPC.User) b2).photo != null) {
                                            spannableStringBuilder.append((CharSequence) "a ");
                                            jd0 jd0Var3 = new jd0(18.0f, i3, this);
                                            uc0 uc0Var2 = jd0Var3.c;
                                            uc0Var2.o(b2);
                                            jd0Var3.b.U(b2, uc0Var2, null);
                                            spannableStringBuilder.setSpan(jd0Var3, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 33);
                                        }
                                        spannableStringBuilder.append((CharSequence) ai3.t(b2));
                                    } else if (tL_messageActionStarGift.gift_num <= 0 || (starGift = tL_messageActionStarGift.gift) == null || (str = starGift.title) == null) {
                                        j2 = j4;
                                        spannableStringBuilder.append((CharSequence) fg6.M0(2131750393, null));
                                    } else {
                                        j2 = j4;
                                        spannableStringBuilder.append((CharSequence) str).append((CharSequence) " #").append((CharSequence) fg6.E(tL_messageActionStarGift.gift_num, ','));
                                    }
                                }
                                boolean z6 = !((k97Var.P3() || z5) && tL_messageActionStarGift.converted) && tL_messageActionStarGift.convert_stars > 0 && ((int) qh7.s1(i3).n4.G3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i3).getCurrentTime() - k97Var.k.date) > 0 && !tL_messageActionStarGift.refunded;
                                if (tL_messageActionStarGift.refunded) {
                                    TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGift.message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(tL_messageActionStarGift.message.text);
                                        textPaint.setTextSize(ul.M(13.0f));
                                        k97.a(spannableStringBuilder5, tL_messageActionStarGift.message.entities, false, true, true);
                                        U2 = k97.A5(textPaint.getFontMetricsInt(), yx3.m(spannableStringBuilder5, textPaint.getFontMetricsInt(), false, null, 0), tL_messageActionStarGift.message.entities);
                                    } else if (tL_messageActionStarGift.auction_acquired) {
                                        U2 = fg6.Z(2131750374, fg6.E(tL_messageActionStarGift.gift.stars + tL_messageActionStarGift.upgrade_stars, ','));
                                    } else if (!z2) {
                                        long j5 = j2;
                                        if (z5) {
                                            U2 = (!tL_messageActionStarGift.converted || j5 <= 0) ? tL_messageActionStarGift.can_upgrade ? ul.U2(fg6.L0(2131750396)) : ul.U2(fg6.L0(2131750397)) : fg6.I((int) j5, "Gift2ActionConvertedInfo");
                                        } else if (z3) {
                                            U2 = ul.U2(k97Var.P3() ? fg6.Z(2131750384, ijc.l(X1)) : fg6.L0(2131750385));
                                        } else {
                                            U2 = k97Var.P3() ? (!z6 || j5 <= 0) ? tL_messageActionStarGift.can_upgrade ? ul.U2(fg6.Z(2131750405, ijc.l(X1))) : ul.U2(fg6.Z(2131750406, ijc.l(X1))) : ul.U2(fg6.J((int) j5, "Gift2ActionOutInfo", ijc.l(X1))) : tL_messageActionStarGift.converted ? fg6.I((int) j5, "Gift2ActionConvertedInfo") : tL_messageActionStarGift.saved ? !z6 ? fg6.L0(2131750420) : fg6.L0(2131750399) : !z6 ? fg6.L0(2131750421) : ul.U2(fg6.I((int) j5, "Gift2ActionInfo"));
                                        }
                                    } else if (tL_messageActionStarGift.converted) {
                                        U2 = fg6.I((int) j2, "Gift2ActionConvertedInfo");
                                    } else {
                                        long j6 = j2;
                                        U2 = (!z6 || j6 <= 0) ? ul.U2(fg6.L0(2131750412)) : ul.U2(fg6.I((int) j6, "Gift2ActionInfoChannel"));
                                    }
                                } else {
                                    U2 = fg6.L0(2131750419);
                                }
                                CharSequence charSequence8 = U2;
                                starGift2 = tL_messageActionStarGift.gift;
                                if (starGift2 == null && starGift2.limited) {
                                    int i5 = starGift2.availability_total;
                                    str2 = fg6.Z(2131750087, i5 > 1500 ? ul.p0(i5, 0) : Integer.valueOf(i5));
                                } else {
                                    str2 = null;
                                }
                                CharSequence L03 = fg6.L0(2131754619);
                                if (k97Var.P3()) {
                                    charSequence6 = L03;
                                    if (!tL_messageActionStarGift.forceIn) {
                                    }
                                }
                                charSequence6 = L03;
                                charSequence6 = L03;
                                if (!k97Var.P3() && z3) {
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
                                    spannableStringBuilder6.append("^  ");
                                    ro2 ro2Var = new ro2(org.telegram.messenger.beta.R.drawable.gift_unpack);
                                    ro2Var.I = 0.8f;
                                    ro2Var.J = 0.8f;
                                    spannableStringBuilder6.setSpan(ro2Var, 0, 1, 33);
                                    spannableStringBuilder6.append(fg6.L0(2131749824));
                                    charSequence6 = spannableStringBuilder6;
                                }
                                TL_stars.StarGift starGift3 = tL_messageActionStarGift.gift;
                                E(spannableStringBuilder, (starGift3 != null || starGift3.released_by == null || (q = ai3.q(qh7.s1(i3).b2(ai3.n(tL_messageActionStarGift.gift.released_by)))) == null) ? null : m2b.e2(fg6.Z(2131750401, "@".concat(q))), charSequence8, false, charSequence6, 11, str2, this.i1, true);
                            }
                        }
                        z3 = false;
                        if (j == 0) {
                        }
                        spannableStringBuilder = spannableStringBuilder4;
                        if (z5) {
                        }
                        if (k97Var.P3()) {
                        }
                        if (tL_messageActionStarGift.refunded) {
                        }
                        CharSequence charSequence82 = U2;
                        starGift2 = tL_messageActionStarGift.gift;
                        if (starGift2 == null) {
                        }
                        str2 = null;
                        CharSequence L032 = fg6.L0(2131754619);
                        if (k97Var.P3()) {
                        }
                        charSequence6 = L032;
                        charSequence6 = L032;
                        if (!k97Var.P3()) {
                            SpannableStringBuilder spannableStringBuilder62 = new SpannableStringBuilder();
                            spannableStringBuilder62.append("^  ");
                            ro2 ro2Var2 = new ro2(org.telegram.messenger.beta.R.drawable.gift_unpack);
                            ro2Var2.I = 0.8f;
                            ro2Var2.J = 0.8f;
                            spannableStringBuilder62.setSpan(ro2Var2, 0, 1, 33);
                            spannableStringBuilder62.append(fg6.L0(2131749824));
                            charSequence6 = spannableStringBuilder62;
                        }
                        TL_stars.StarGift starGift32 = tL_messageActionStarGift.gift;
                        E(spannableStringBuilder, (starGift32 != null || starGift32.released_by == null || (q = ai3.q(qh7.s1(i3).b2(ai3.n(tL_messageActionStarGift.gift.released_by)))) == null) ? null : m2b.e2(fg6.Z(2131750401, "@".concat(q))), charSequence82, false, charSequence6, 11, str2, this.i1, true);
                    } else if (messageAction4 instanceof TLRPC.TL_messageActionGiftTon) {
                        E(fg6.L0(2131754617), null, this.P0.v, false, fg6.L0(2131754619), 11, null, this.i1, true);
                        this.M = null;
                        this.O = 0;
                        this.P = null;
                        this.Q = 0;
                        this.S = 0;
                    } else {
                        E(fg6.L0(2131754546), null, this.P0.v, false, fg6.L0(2131754619), 11, null, this.i1, true);
                        this.M = null;
                        this.O = 0;
                        this.P = null;
                        this.Q = 0;
                        this.S = 0;
                    }
                } else if (i4 == 33) {
                    TLRPC.MessageAction messageAction5 = message3.action;
                    if (messageAction5 instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction5;
                        HashMap hashMap = jz7.a;
                        this.d2 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                        boolean b0 = b0();
                        this.e2 = b0;
                        if (this.c2) {
                            if (b0) {
                                L02 = fg6.L0(2131748523);
                            } else {
                                L02 = fg6.L0(tL_messageActionStarGiftOnchainOffer.buyer ? 2131749506 : 2131749532);
                            }
                            charSequence5 = L02;
                        } else {
                            charSequence5 = null;
                        }
                        E(null, null, c0(jz7.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer), false, charSequence5, 11, null, this.i1, this.c2 && !tL_messageActionStarGiftOnchainOffer.buyer);
                        this.M = null;
                        this.O = 0;
                        this.P = null;
                        this.Q = 0;
                        this.S = 0;
                    } else {
                        TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction5;
                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(charSequence7);
                        spannableStringBuilder7.append((CharSequence) "\n\n");
                        if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                            spannableStringBuilder7.append((CharSequence) ul.U2(fg6.L0(2131749633)));
                        } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                            spannableStringBuilder7.append((CharSequence) ul.U2(fg6.L0(2131749630)));
                        } else {
                            int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                            if (max == 0) {
                                spannableStringBuilder7.append((CharSequence) ul.U2(fg6.L0(2131749632)));
                            } else {
                                int i6 = max / 60;
                                int i7 = max / 3600;
                                if (i7 > 0) {
                                    i = 0;
                                    G = fg6.G(i7, "ShortHoursAgo", new Object[0]) + " " + fg6.G(i6 % 60, "ShortMinutesAgo", new Object[0]);
                                } else {
                                    i = 0;
                                    G = fg6.G(i6, "ShortMinutesAgo", new Object[0]);
                                }
                                if (G.endsWith(".")) {
                                    G = gu2.m(1, i, G);
                                }
                                Object[] objArr = new Object[1];
                                objArr[i] = G;
                                spannableStringBuilder7.append((CharSequence) ul.U2(fg6.Z(2131749631, objArr)));
                            }
                        }
                        E(null, null, spannableStringBuilder7, false, null, 11, null, this.i1, false);
                        this.M = null;
                        this.O = 0;
                        this.P = null;
                        this.Q = 0;
                        this.S = 0;
                    }
                } else if (i4 == 34) {
                    E(null, null, charSequence7, false, null, 11, null, this.i1, false);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                } else if (i4 == 35) {
                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) message3.action;
                    SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                    String t = ai3.t(qh7.s1(i3).X1(Long.valueOf(k97Var.A0())));
                    if (tL_messageActionNoForwardsRequest.new_value) {
                        spannableStringBuilder8.append(k97Var.O3() ? fg6.L0(2131745053) : ul.U2(fg6.Z(2131745056, t)));
                    } else {
                        spannableStringBuilder8.append(k97Var.O3() ? fg6.L0(2131745042) : ul.U2(fg6.Z(2131745045, t)));
                    }
                    if (tL_messageActionNoForwardsRequest.new_value) {
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) G(fg6.L0(2131745063)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) G(fg6.L0(2131745062)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) G(fg6.L0(2131745061)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) G(fg6.L0(2131745060)));
                    } else {
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) G(fg6.L0(2131745052)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) G(fg6.L0(2131745051)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) G(fg6.L0(2131745050)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) G(fg6.L0(2131745049)));
                    }
                    E(null, null, spannableStringBuilder8, false, null, 11, null, this.i1, false);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                } else if (i4 == 31) {
                    TL_stars.StarGift starGift4 = ((TLRPC.TL_chatThemeUniqueGift) ((TLRPC.TL_messageActionSetChatTheme) message3.action).theme).gift;
                    StringBuilder sb = new StringBuilder();
                    sb.append(starGift4.title);
                    sb.append(" #");
                    String m = ez6.m(starGift4.num, ',', sb);
                    long a12 = k97Var.a1();
                    E(null, null, ul.U2(uic.h(i3).e() == a12 ? fg6.Z(2131749361, m) : fg6.Z(2131749362, ai3.r(i3, a12), m)), false, fg6.L0(2131749363), 11, null, this.i1, true);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                } else if (i4 == 37) {
                    TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message3.action;
                    long n2 = ai3.n(message3.peer_id);
                    boolean U = se2.U(i3, -n2);
                    boolean z7 = n2 > 0;
                    String r = ai3.r(i3, ai3.n(k97Var.k.from_id));
                    String r2 = ai3.r(i3, -tL_messageActionChangeCommunity.community_id);
                    SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder();
                    spannableStringBuilder9.append((CharSequence) br2.a(k97Var, r2, r, U, z7));
                    E(null, null, spannableStringBuilder9, false, fg6.L0(2131749363), 11, null, this.i1, true);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                } else if (i4 == 18) {
                    TLRPC.MessageAction messageAction6 = message3.action;
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = messageAction6 instanceof TLRPC.TL_messageActionGiftPremium ? ((TLRPC.TL_messageActionGiftPremium) messageAction6).message : messageAction6 instanceof TLRPC.TL_messageActionGiftCode ? ((TLRPC.TL_messageActionGiftCode) messageAction6).message : null;
                    if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                        charSequence4 = null;
                    } else {
                        SpannableStringBuilder spannableStringBuilder10 = new SpannableStringBuilder(tL_textWithEntities2.text);
                        textPaint.setTextSize(ul.M(13.0f));
                        k97.a(spannableStringBuilder10, tL_textWithEntities2.entities, false, true, true);
                        charSequence4 = k97.A5(textPaint.getFontMetricsInt(), yx3.m(spannableStringBuilder10, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities2.entities);
                    }
                    if (charSequence4 == null) {
                        charSequence4 = fg6.L0(2131754634);
                    }
                    CharSequence charSequence9 = charSequence4;
                    k97 k97Var3 = this.P0;
                    CharSequence L04 = fg6.L0((k97Var3 == null || !(k97Var3.k.action instanceof TLRPC.TL_messageActionGiftCode) || Z()) ? 2131754627 : 2131749442);
                    TLRPC.MessageAction messageAction7 = k97Var.k.action;
                    int i8 = messageAction7.months;
                    if (i8 >= 1) {
                        E(fg6.I(i8, "ActionGiftPremiumTitle2"), null, charSequence9, true, L04, 11, null, this.i1, false);
                    } else {
                        E(fg6.I(messageAction7.days, "ActionGiftPremiumTitle2Days"), null, charSequence9, true, L04, 11, null, this.i1, false);
                    }
                } else if (i4 == 21) {
                    TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) message3.action;
                    qh7 s1 = qh7.s1(i3);
                    if (!k97Var.P3()) {
                        j3 = k97Var.A0();
                    }
                    TLRPC.User X13 = s1.X1(Long.valueOf(j3));
                    boolean z8 = tL_messageActionSuggestProfilePhoto.video || !((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
                    if (X13.id == uic.h(i3).n) {
                        TLRPC.User X14 = qh7.s1(i3).X1(Long.valueOf(k97Var.A0()));
                        Z = z8 ? fg6.Z(2131754537, X14.first_name) : fg6.Z(2131754541, X14.first_name);
                    } else {
                        String str3 = X13.first_name;
                        Z = z8 ? fg6.Z(2131754535, str3) : fg6.Z(2131754539, str3);
                    }
                    E(null, null, Z, false, (tL_messageActionSuggestProfilePhoto.video || !((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) ? fg6.L0(2131743133) : fg6.L0(2131743141), 11, null, this.i1, true);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                } else if (i4 == 22) {
                    TLRPC.User X15 = qh7.s1(i3).X1(Long.valueOf(k97Var.P3() ? 0L : k97Var.A0()));
                    if (k97Var.A0() < 0) {
                        charSequence3 = k97Var.v;
                    } else if (!k97Var.P3() && k97Var.Y4() && k97Var.T2()) {
                        charSequence2 = k97Var.v;
                        L0 = fg6.L0(2131745961);
                        z = false;
                        E(null, null, charSequence2, false, L0, 11, null, this.i1, z);
                        this.M = null;
                        this.O = 0;
                        this.P = null;
                        this.Q = 0;
                        this.S = 0;
                    } else if (X15 == null || X15.id != uic.h(i3).n) {
                        charSequence2 = k97Var.v;
                        L0 = fg6.L0(2131743132);
                        z = true;
                        E(null, null, charSequence2, false, L0, 11, null, this.i1, z);
                        this.M = null;
                        this.O = 0;
                        this.P = null;
                        this.Q = 0;
                        this.S = 0;
                    } else {
                        charSequence3 = k97Var.v;
                    }
                    charSequence2 = charSequence3;
                    L0 = null;
                    z = true;
                    E(null, null, charSequence2, false, L0, 11, null, this.i1, z);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                } else if (k97Var.z4()) {
                    TLRPC.User X16 = qh7.s1(i3).X1(Long.valueOf(k97Var.k.media.user_id));
                    E(null, null, X16.self ? ul.U2(fg6.Z(2131744034, qh7.s1(i3).X1(Long.valueOf(k97Var.A0())).first_name)) : ul.U2(fg6.Z(2131744210, X16.first_name)), false, fg6.L0(2131744211), 11, null, this.i1, true);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                }
            }
        }
        int M2 = ul.M(12.0f);
        xb9 xb9Var = this.E0;
        xb9Var.b = M2;
        xb9Var.o(this.V - ul.M(24.0f), 1);
    }

    public final boolean x(MotionEvent motionEvent) {
        int i;
        int i2;
        lr0 lr0Var;
        k97 k97Var;
        TLRPC.Message message;
        k97 k97Var2;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j;
        TLObject M0;
        String str;
        Context context;
        boolean z;
        int i3;
        SpannableStringBuilder U2;
        boolean z2;
        ArrayList arrayList = this.X1;
        if (arrayList.isEmpty()) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        float width = (getWidth() - this.i1) / 2.0f;
        float f = 4.0f;
        float M = ul.M(4.0f) + ul.M(4.0f) + this.S + this.O + this.e;
        float M2 = (this.i1 - ul.M(4.0f)) / 2.0f;
        int action = motionEvent.getAction();
        nvb nvbVar = this.g1;
        if (action == 0) {
            this.q2 = -1;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                zp0 zp0Var = (zp0) arrayList.get(i4);
                float M3 = ((ul.M(f) + M2) * i4) + width;
                RectF rectF = ul.P;
                rectF.set(M3, M, M3 + M2, zp0Var.f + M);
                float f2 = x;
                float f3 = y;
                if (rectF.contains(f2, f3)) {
                    this.q2 = i4;
                    V();
                    if (zp0Var.s == null) {
                        kg0 Y = svb.Y(svb.w0(svb.ed, nvbVar), 6, 6);
                        zp0Var.s = Y;
                        Y.setCallback(this);
                    }
                    zp0Var.s.setHotspot(f2, f3);
                    zp0Var.s.setState(this.p2);
                    zp0Var.c(!zp0Var.m);
                    return true;
                }
                i4++;
                f = 4.0f;
            }
            return false;
        }
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() != 3 || (i = this.q2) == -1) {
                return false;
            }
            zp0 zp0Var2 = (zp0) arrayList.get(i);
            kg0 kg0Var = zp0Var2.s;
            if (kg0Var != null) {
                kg0Var.setState(StateSet.NOTHING);
            }
            zp0Var2.c(false);
            this.q2 = -1;
            V();
            return false;
        }
        if (this.q2 == -1) {
            return false;
        }
        playSoundEffect(0);
        zp0 zp0Var3 = (zp0) arrayList.get(this.q2);
        kg0 kg0Var2 = zp0Var3.s;
        if (kg0Var2 != null) {
            kg0Var2.setState(StateSet.NOTHING);
        }
        zp0Var3.c(false);
        if (this.f1 == null || zp0Var3.m || (lr0Var = zp0Var3.j) == null) {
            i2 = -1;
        } else {
            if (getMessageObject() != null) {
                byte b = lr0Var.a;
                byte b2 = 2;
                if (b == 5) {
                    hm1 hm1Var = this.f1;
                    e v = hm1Var != null ? hm1Var.v() : null;
                    if (v != null && this.P0 != null) {
                        xj.s0(v, fg6.M0(2131749645, null), ul.U2(fg6.a0(null, null, 2131749646, ai3.s(k97.B0(this.P0.k)))), fg6.M0(2131749647, null), true, new qk1(this, v, b2));
                    }
                } else if (b == 6) {
                    k97 k97Var3 = this.P0;
                    if (k97Var3 != null && (message3 = k97Var3.k) != null) {
                        TLRPC.MessageAction messageAction = message3.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                            e Q = LaunchActivity.Q();
                            Context context2 = getContext();
                            long B0 = k97.B0(this.P0.k);
                            int f1 = this.P0.f1();
                            int[] iArr = m05.C1;
                            ck n = ck.n(tL_messageActionStarGiftPurchaseOffer.price);
                            dk dkVar = n.a;
                            int i5 = this.H;
                            dk dkVar2 = dk.a;
                            ck j2 = ck.j((n.b * (dkVar == dkVar2 ? qh7.s1(i5).n4.m.f() : qh7.s1(i5).n4.n.f())) / 1000, dkVar);
                            TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String m = ez6.m(starGift.num, ',', sb);
                            if (B0 >= 0) {
                                j = 0;
                                M0 = qh7.s1(i5).X1(Long.valueOf(B0));
                            } else {
                                j = 0;
                                M0 = qh7.s1(i5).M0(Long.valueOf(-B0));
                            }
                            String d = n.d();
                            String d2 = j2.d();
                            if (dkVar == dk.b) {
                                str = m;
                                context = context2;
                                z = true;
                            } else {
                                str = m;
                                context = context2;
                                z = false;
                            }
                            LinearLayout j3 = to9.j(context, 1);
                            j3.addView(new n1b(context, starGift, M0), n0f.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            qwb.X(textView, svb.j5, nvbVar);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(ul.U2(dkVar == dkVar2 ? fg6.a0(null, null, 2131749623, d, ai3.s(B0), str, d2) : fg6.a0(null, null, 2131749622, d, ai3.s(B0), str, d2)));
                            j3.addView(textView, n0f.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            zqb zqbVar = new zqb(context, nvbVar);
                            frameLayout.addView(zqbVar, n0f.e(-1, -1, yt7.D1));
                            m2b.U0(zqbVar, x4b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                            m2b.U0(zqbVar, x4b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                            m2b.U0(zqbVar, x4b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                            j3.addView(frameLayout, n0f.t(-1, -2, 48, 23, 16, 23, 4));
                            ck k = ck.k(starGift.value_usd_amount / Math.pow(10.0d, gj0.h().g("USD")), dkVar);
                            if (k.c() > 0.0d && starGift.value_usd_amount > j) {
                                if (k.b >= j2.b) {
                                    int round = (int) Math.round((1.0d - (j2.c() / k.c())) * 100.0d);
                                    U2 = ul.U2(fg6.a0(null, null, 2131749672, iq1.p(round, "%"), starGift.title));
                                    z2 = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    U2 = ul.U2(fg6.a0(null, null, 2131749675, iq1.p((int) Math.round(((j2.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                    z2 = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(U2);
                                qwb.X(textView2, z2 ? svb.p7 : svb.y6, nvbVar);
                                j3.addView(textView2, n0f.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                            alertDialog$Builder.n(j3);
                            alertDialog$Builder.j(c7b.V0(fg6.a0(null, null, 2131749640, d2), z), new eu3(f1, i5, Q));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        hm1 hm1Var2 = this.f1;
                        e v2 = hm1Var2 != null ? hm1Var2.v() : null;
                        if (v2 != null && (k97Var2 = this.P0) != null && (message2 = k97Var2.k) != null) {
                            TLRPC.MessageAction messageAction2 = message2.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                final byte b3 = 0;
                                xj.s0(v2, fg6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131745058 : 2131745047, null), fg6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131745059 : 2131745048, null), fg6.M0(2131745064, null), false, new Runnable(this) { // from class: fm1
                                    public final /* synthetic */ km1 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                        km1 km1Var = this.b;
                                        switch (b4) {
                                            case 0:
                                                qh7.s1(km1Var.H).s5(k97.B0(km1Var.P0.k), km1Var.P0.f1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                break;
                                            default:
                                                qh7.s1(km1Var.H).s5(k97.B0(km1Var.P0.k), km1Var.P0.f1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        hm1 hm1Var3 = this.f1;
                        e v3 = hm1Var3 != null ? hm1Var3.v() : null;
                        if (v3 != null && (k97Var = this.P0) != null && (message = k97Var.k) != null) {
                            TLRPC.MessageAction messageAction3 = message.action;
                            if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                final byte b4 = 1;
                                xj.s0(v3, fg6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131745058 : 2131745047, null), fg6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131745057 : 2131745046, null), fg6.M0(2131745064, null), false, new Runnable(this) { // from class: fm1
                                    public final /* synthetic */ km1 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                        km1 km1Var = this.b;
                                        switch (b42) {
                                            case 0:
                                                qh7.s1(km1Var.H).s5(k97.B0(km1Var.P0.k), km1Var.P0.f1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                break;
                                            default:
                                                qh7.s1(km1Var.H).s5(k97.B0(km1Var.P0.k), km1Var.P0.f1(), tL_messageActionNoForwardsRequest22.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
            }
            i2 = -1;
        }
        this.q2 = i2;
        V();
        return false;
    }

    public final void z() {
        float f = this.a1;
        RectF rectF = this.c1;
        this.a1 = (int) Math.min(f, rectF.left);
        this.b1 = (int) Math.max(this.b1, rectF.right);
    }

    @Override // qs3
    public final void C(boolean z) {
    }

    @Override // yo5
    public final void b(boolean z, boolean z2) {
    }

    @Override // qs3
    public final void h(long j, long j2) {
    }

    @Override // qs3
    public final void m(long j, long j2) {
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!this.s2 || getParent() == null) {
            return;
        }
        View view2 = (View) getParent();
        if (view2.getParent() != null) {
            view2.invalidate();
            ((View) view2.getParent()).invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!this.s2 || getParent() == null) {
            return;
        }
        View view2 = (View) getParent();
        if (view2.getParent() != null) {
            view2.invalidate();
            ((View) view2.getParent()).invalidate();
        }
    }

    public km1(Context context) {
        this(null, context, false);
    }
}
