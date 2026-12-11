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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class mm1 extends rg0 implements ss3, nu7, bq5 {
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
    public final tc9 E0;
    public final TextPaint E1;
    public boolean F;
    public float F0;
    public final TextPaint F1;
    public boolean G;
    public float G0;
    public final TextPaint G1;
    public final int H;
    public f3b H0;
    public TLRPC.Document H1;
    public final ImageReceiver I;
    public kxc I0;
    public TLRPC.VideoSize I1;
    public Drawable J;
    public boolean J0;
    public final RadialProgress2 J1;
    private Path K;
    public float K0;
    public int K1;
    public final zc0 L;
    public float L0;
    public boolean L1;
    public StaticLayout M;
    public float M0;
    public RectF M1;
    public int N;
    public final RectF N0;
    public final bf1 N1;
    public int O;
    public enb O0;
    public boolean O1;
    public StaticLayout P;
    public ca7 P0;
    public ColorMatrixColorFilter P1;
    public int Q;
    public int Q0;
    public CornerPathEffect Q1;
    public int R;
    public CharSequence R0;
    private Path R1;
    public int S;
    public r25 S0;
    public ysb S1;
    public int T;
    public int T0;
    public final View T1;
    public int U;
    public int U0;
    private Path U1;
    public int V;
    public Paint V0;
    public final j3b V1;
    public boolean W;
    public TextPaint W0;
    public int W1;
    public final ArrayList X0;
    public final ArrayList X1;
    public final ArrayList Y0;
    public pd Y1;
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
    public final zeb d0;
    public boolean d1;
    public int d2;
    public int e;
    public boolean e0;
    public boolean e1;
    public boolean e2;
    public int f;
    public boolean f0;
    public jm1 f1;
    public x25 f2;
    public boolean g0;
    public final ewb g1;
    public float g2;
    public final e61 h;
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
    public ysb l1;
    private final Path l2;
    public boolean m0;
    public StaticLayout m1;
    public final float[] m2;
    public pg6 n;
    public k6c n0;
    public boolean n1;
    public final float[] n2;
    public final RectF o0;
    public boolean o1;
    private final Path o2;
    public final ArrayList p0;
    public int p1;
    public final int[] p2;
    public final Stack q0;
    public final fn q1;
    public int q2;
    public final boolean r;
    public wm r0;
    public wo3 r1;
    public SpannableStringBuilder r2;
    public View s;
    public TextPaint s0;
    public km1 s1;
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
    public ysb w1;
    public final lm1 w2;
    public URLSpan x;
    public vs5 x0;
    public StaticLayout x1;
    public qxa y;
    public float y0;
    public boolean y1;
    public float z0;
    public TextPaint z1;

    static {
        HashMap hashMap = new HashMap();
        x2 = hashMap;
        j10.r(1, hashMap, "1⃣", 3, "2⃣");
        j10.r(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public mm1(ewb ewbVar, Context context, boolean z) {
        super(context);
        this.h = new e61(this);
        int i = djc.t0;
        this.H = i;
        zeb zebVar = new zeb(null, false);
        this.d0 = zebVar;
        this.m0 = true;
        this.o0 = new RectF();
        this.p0 = new ArrayList();
        this.q0 = new Stack();
        this.E0 = new tc9(this);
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
        this.q1 = new fn(this, 0L, 320L, r63.h);
        this.y1 = true;
        TextPaint textPaint = new TextPaint(1);
        this.E1 = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.F1 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.G1 = textPaint3;
        this.J1 = new RadialProgress2(this, null);
        this.N1 = new bf1((Object) this, (byte) 4);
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
        this.w2 = new lm1(this);
        zebVar.a = false;
        this.r = z;
        this.g1 = ewbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.q0(am.u / 2);
        this.L = new zc0((ewb) null);
        this.w = us3.q(i).k();
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        View view = new View(context);
        this.T1 = view;
        view.setBackground(jwb.f0(jwb.r1(0.1f, -16777216), 7, am.M(16.0f)));
        view.setVisibility(8);
        addView(view);
        j3b j3bVar = new j3b(10);
        this.V1 = j3bVar;
        j3bVar.N = 100;
        j3bVar.I = false;
        j3bVar.L = true;
        j3bVar.G = false;
        j3bVar.J = true;
        j3bVar.H = true;
        j3bVar.r = (byte) 1;
        j3bVar.w = 0.98f;
        j3bVar.v = 0.98f;
        j3bVar.u = 0.98f;
        j3bVar.g = false;
        j3bVar.o = 0.0f;
        j3bVar.x = (short) 750;
        j3bVar.y = (short) 750;
        j3bVar.c();
    }

    public static SpannableStringBuilder D(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(am.I2(str, false, am.M(6.0f), -am.M(1.3f), 0.8f, org.telegram.messenger.beta.R.drawable.floating_check));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new vh3(am.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            em1.j();
            spannableStringBuilder.setSpan(em1.g(am.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static float Y(StaticLayout staticLayout) {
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
        return am.M(11.0f) + this.S + this.O;
    }

    private void setStarsPaused(boolean z) {
        j3b j3bVar = this.V1;
        boolean z2 = j3bVar.g;
        ArrayList arrayList = j3bVar.n;
        if (z == z2) {
            return;
        }
        j3bVar.g = z;
        if (z) {
            j3bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            i3b i3bVar = (i3b) arrayList.get(i);
            i3bVar.a = (System.currentTimeMillis() - j3bVar.Q) + i3bVar.a;
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    public final void A(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        ?? r4;
        int i3;
        int a;
        CharSequence charSequence4 = charSequence2;
        int M = i2 - am.M(16.0f);
        ca7 ca7Var = this.P0;
        if (ca7Var != null && ca7Var.D == 30) {
            M -= am.M(16.0f);
        }
        int i4 = M;
        if (charSequence != null) {
            ca7 ca7Var2 = this.P0;
            TextPaint textPaint = this.E1;
            if (ca7Var2 == null || ca7Var2.D != 30) {
                textPaint.setTextSize(am.M(16.0f));
            } else {
                textPaint.setTextSize(am.M(14.0f));
            }
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new dgc(am.o()), 0, valueOf.length(), 33);
            r4 = 0;
            this.j1 = new StaticLayout(valueOf, textPaint, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            r4 = 0;
            this.j1 = null;
        }
        this.m1 = null;
        if (spannableStringBuilder != null) {
            ysb ysbVar = new ysb(spannableStringBuilder, 10.0f, null);
            this.l1 = ysbVar;
            ysbVar.a.linkColor = -1;
        } else {
            this.l1 = null;
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        TextPaint textPaint2 = this.F1;
        if (tL_messageActionStarGiftOnchainOffer != null) {
            textPaint2.setTextSize(N("paintChatActionText").getTextSize());
        } else {
            ca7 ca7Var3 = this.P0;
            if (ca7Var3 != null) {
                if (ca7Var3.D == 35) {
                    textPaint2.setTextSize(am.M(14.3f));
                } else if (W() || (i3 = this.P0.D) == 30 || i3 == 18 || i3 == 31 || i3 == 37 || i3 == 33) {
                    textPaint2.setTextSize(am.M(13.0f));
                }
            }
            textPaint2.setTextSize(am.M(15.0f));
        }
        int M2 = i4 - am.M(12.0f);
        ca7 ca7Var4 = this.P0;
        if (ca7Var4 != null && ca7Var4.D == 22 && ca7.B0(ca7Var4.k) >= 0 && (a = xl5.a(charSequence4, textPaint2)) < M2 && a > M2 / 5.0f) {
            M2 = a;
        }
        km1 km1Var = this.s1;
        if (charSequence4 == 0) {
            if (km1Var != null) {
                an.release(km1Var.i, km1Var.h);
                this.s1 = null;
            }
            this.o1 = r4;
        } else {
            if (km1Var == null) {
                this.s1 = new km1(this);
            }
            try {
                charSequence4 = ay3.m(charSequence4, textPaint2.getFontMetricsInt(), r4, null, r4);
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
                this.w1 = new ysb(jh6.M0(2131750218, null), textPaint2.getTextSize() / am.p, am.o());
                int lineBottom = this.s1.d.getLineBottom(2);
                this.u1 = lineBottom;
                this.v1 = lineBottom - this.s1.d.getLineTop(2);
                this.t1 = (int) this.s1.d.getLineRight(2);
            }
            if (this.o1) {
                int lineEnd = this.s1.d.getLineEnd(2) - 1;
                km1 km1Var2 = this.s1;
                CharSequence charSequence5 = charSequence4;
                if (lineEnd >= 0) {
                    charSequence5 = charSequence4.subSequence(r4, lineEnd);
                }
                km1Var2.a(M2, textPaint2, charSequence5);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new dgc(am.o()), r4, valueOf2.length(), 33);
            boolean z3 = true;
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) N("paintChatActionText"), i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.x1 = staticLayout;
            if (!z2 || this.o1) {
                z3 = r4;
            }
            this.y1 = z3;
            this.D1 = Y(staticLayout);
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
            this.Q1 = new CornerPathEffect(am.M(5.0f));
        }
        if (this.R1 == null) {
            Path path = new Path();
            this.R1 = path;
            x25.d(path, 1.35f, r4);
        }
        ysb ysbVar2 = new ysb(str, i, am.o());
        this.S1 = ysbVar2;
        ysbVar2.p = am.M(62.0f);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:12|(1:14)|15|(28:17|(2:19|(2:23|(21:25|26|(3:28|(3:30|(1:32)|33)|34)(1:97)|35|(1:37)(1:96)|38|39|(2:43|(2:45|(1:49)))|50|(1:95)(1:56)|57|(1:59)|60|(4:78|79|(5:81|82|(1:84)|85|86)|92)|64|(1:66)|67|(1:69)(1:77)|70|71|(2:73|74)(1:76))))|98|26|(0)(0)|35|(0)(0)|38|39|(3:41|43|(0))|50|(1:52)|95|57|(0)|60|(1:62)|78|79|(0)|92|64|(0)|67|(0)(0)|70|71|(0)(0))|99|26|(0)(0)|35|(0)(0)|38|39|(0)|50|(0)|95|57|(0)|60|(0)|78|79|(0)|92|64|(0)|67|(0)(0)|70|71|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0193, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0194, code lost:
    
        lf4.g(r0, true);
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
    public final void B(int i, CharSequence charSequence) {
        TextPaint textPaint;
        int i2;
        CharSequence charSequence2;
        CharSequence charSequence3;
        ca7 ca7Var;
        StaticLayout staticLayout;
        ca7 ca7Var2;
        int lineCount;
        jm1 jm1Var;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int M = i - am.M(30.0f);
        if (this.i0) {
            M -= am.M(64.0f);
        }
        if (V()) {
            M = Math.min(M - am.M(this.i0 ? 28.0f : 82.0f), am.M(272.0f));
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
        if (!V()) {
            ca7 ca7Var3 = this.P0;
            if (ca7Var3 != null) {
                int i5 = ca7Var3.D;
                if (i5 != 34 && i5 != 35) {
                    if (ca7Var3.s2) {
                        textPaint = (TextPaint) N("paintChatActionText2");
                        textPaint.linkColor = textPaint.getColor();
                        if (V()) {
                            if (charSequence instanceof Spannable) {
                                Spannable spannable = (Spannable) charSequence;
                                for (xx3 xx3Var : (xx3[]) spannable.getSpans(0, spannable.length(), xx3.class)) {
                                    spannable.removeSpan(xx3Var);
                                }
                            }
                            charSequence2 = ay3.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
                        } else {
                            charSequence2 = charSequence;
                        }
                        TextPaint textPaint2 = textPaint;
                        charSequence3 = charSequence2;
                        this.M = new StaticLayout(charSequence2, textPaint2, i4, V() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                        this.P = null;
                        ca7Var = this.P0;
                        if (ca7Var != null && (message = ca7Var.k) != null) {
                            messageAction = message.action;
                            if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                                TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction;
                                if (!tL_messageActionSuggestedPostApproval.rejected && !tL_messageActionSuggestedPostApproval.balance_too_low) {
                                    this.P = new StaticLayout(ay3.n(am.V2(jh6.M0(2131743938, null)), textPaint2.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint2, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                }
                            }
                        }
                        this.r0 = an.update(0, this, (this.r || (jm1Var = this.f1) == null || jm1Var.f()) ? false : true, this.r0, this.M);
                        this.O = 0;
                        this.N = 0;
                        this.Q = 0;
                        staticLayout = this.P;
                        if (staticLayout != null) {
                            int height = staticLayout.getHeight();
                            this.Q = height;
                            this.Q = am.M(12.0f) + height;
                        }
                        ca7Var2 = this.P0;
                        if (ca7Var2 != null || !ca7Var2.j2) {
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
                                    lf4.g(e, true);
                                    return;
                                }
                            }
                        }
                        this.R = (i - this.N) / 2;
                        int M2 = am.M(7.0f);
                        this.S = M2;
                        if (this.P != null) {
                            this.S = gp9.w(11.0f, this.Q, M2);
                        }
                        this.T = (i - (V() ? this.N : this.M.getWidth())) / 2;
                        this.U = (i - i4) / 2;
                        Stack stack = this.q0;
                        ArrayList arrayList = this.p0;
                        stack.addAll(arrayList);
                        arrayList.clear();
                        if (charSequence3 instanceof Spannable) {
                            StaticLayout staticLayout2 = this.M;
                            int i6 = this.R;
                            qxa.a(this, staticLayout2, i6, i6 + this.N, (Spannable) charSequence3, stack, arrayList, null);
                            return;
                        }
                        return;
                    }
                }
            }
            textPaint = (TextPaint) N("paintChatActionText");
            textPaint.linkColor = textPaint.getColor();
            if (V()) {
            }
            TextPaint textPaint22 = textPaint;
            charSequence3 = charSequence2;
            this.M = new StaticLayout(charSequence2, textPaint22, i4, V() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.P = null;
            ca7Var = this.P0;
            if (ca7Var != null) {
                messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                }
            }
            this.r0 = an.update(0, this, (this.r || (jm1Var = this.f1) == null || jm1Var.f()) ? false : true, this.r0, this.M);
            this.O = 0;
            this.N = 0;
            this.Q = 0;
            staticLayout = this.P;
            if (staticLayout != null) {
            }
            ca7Var2 = this.P0;
            if (ca7Var2 != null) {
            }
            lineCount = this.M.getLineCount();
            while (i2 < lineCount) {
            }
            this.R = (i - this.N) / 2;
            int M22 = am.M(7.0f);
            this.S = M22;
            if (this.P != null) {
            }
            this.T = (i - (V() ? this.N : this.M.getWidth())) / 2;
            this.U = (i - i4) / 2;
            Stack stack2 = this.q0;
            ArrayList arrayList2 = this.p0;
            stack2.addAll(arrayList2);
            arrayList2.clear();
            if (charSequence3 instanceof Spannable) {
            }
        }
        textPaint = (TextPaint) N("paintChatActionText3");
        textPaint.linkColor = textPaint.getColor();
        if (V()) {
        }
        TextPaint textPaint222 = textPaint;
        charSequence3 = charSequence2;
        this.M = new StaticLayout(charSequence2, textPaint222, i4, V() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.P = null;
        ca7Var = this.P0;
        if (ca7Var != null) {
        }
        this.r0 = an.update(0, this, (this.r || (jm1Var = this.f1) == null || jm1Var.f()) ? false : true, this.r0, this.M);
        this.O = 0;
        this.N = 0;
        this.Q = 0;
        staticLayout = this.P;
        if (staticLayout != null) {
        }
        ca7Var2 = this.P0;
        if (ca7Var2 != null) {
        }
        lineCount = this.M.getLineCount();
        while (i2 < lineCount) {
        }
        this.R = (i - this.N) / 2;
        int M222 = am.M(7.0f);
        this.S = M222;
        if (this.P != null) {
        }
        this.T = (i - (V() ? this.N : this.M.getWidth())) / 2;
        this.U = (i - i4) / 2;
        Stack stack22 = this.q0;
        ArrayList arrayList22 = this.p0;
        stack22.addAll(arrayList22);
        arrayList22.clear();
        if (charSequence3 instanceof Spannable) {
        }
    }

    public final void E(Canvas canvas, boolean z) {
        mm1 mm1Var;
        Paint paint;
        Paint paint2;
        ewb ewbVar;
        float f;
        float f2;
        float f3;
        float f4;
        ewb ewbVar2;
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
        km1 km1Var;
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
        mm1 mm1Var2 = this;
        if (mm1Var2.r) {
            if (mm1Var2.Q() && !z) {
                return;
            }
            if (!mm1Var2.Q() && z) {
                return;
            }
        }
        Paint N = mm1Var2.N("paintChatActionBackground");
        Paint N2 = mm1Var2.N("paintChatActionBackgroundDarken");
        mm1Var2.s0 = (TextPaint) mm1Var2.N("paintChatActionText");
        int i11 = mm1Var2.T0;
        ewb ewbVar3 = mm1Var2.g1;
        if (i11 >= 0) {
            int w0 = jwb.w0(i11, ewbVar3);
            if (mm1Var2.V0 == null) {
                Paint paint6 = new Paint(1);
                mm1Var2.V0 = paint6;
                paint6.setColor(w0);
                TextPaint textPaint = new TextPaint(1);
                mm1Var2.W0 = textPaint;
                textPaint.setTypeface(am.o());
                mm1Var2.W0.setTextSize(am.M(Math.max(16, uma.R0) - 2));
                mm1Var2.W0.setColor(jwb.w0(mm1Var2.U0, ewbVar3));
            }
            N = mm1Var2.V0;
            mm1Var2.s0 = mm1Var2.W0;
        }
        if (mm1Var2.d1) {
            mm1Var2.d1 = false;
            mm1Var2.a1 = mm1Var2.getWidth();
            mm1Var2.b1 = 0;
            Path path = mm1Var2.Z0;
            StaticLayout staticLayout2 = mm1Var2.M;
            int measuredWidth = mm1Var2.getMeasuredWidth() / 2;
            int M2 = am.M(4.0f);
            f2 = 6.0f;
            ArrayList arrayList3 = mm1Var2.X0;
            arrayList3.clear();
            int lineCount = staticLayout2 == null ? 0 : staticLayout2.getLineCount();
            f3 = 8.0f;
            int M3 = am.M(11.0f);
            f = 4.0f;
            int M4 = am.M(8.0f);
            int i12 = 0;
            f4 = 2.0f;
            int i13 = 0;
            while (i12 < lineCount) {
                ewb ewbVar4 = ewbVar3;
                int ceil = (int) Math.ceil(staticLayout2.getLineWidth(i12));
                if (i12 == 0 || (i10 = i13 - ceil) <= 0) {
                    i8 = ceil;
                } else {
                    i8 = ceil;
                    if (i10 <= (M3 * 1.5f) + M4) {
                        i9 = i13;
                        i12 = ah4.g(i9, i12, 1, arrayList3);
                        i13 = i9;
                        ewbVar3 = ewbVar4;
                    }
                }
                i9 = i8;
                i12 = ah4.g(i9, i12, 1, arrayList3);
                i13 = i9;
                ewbVar3 = ewbVar4;
            }
            ewbVar = ewbVar3;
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
            int M5 = am.M(3.0f);
            int M6 = am.M(6.0f);
            int i16 = M3 - M5;
            ArrayList arrayList4 = mm1Var2.Y0;
            arrayList4.clear();
            path.reset();
            float f9 = measuredWidth;
            path.moveTo(f9, M2);
            int i17 = i13;
            int i18 = 0;
            int i19 = 0;
            while (true) {
                rectF2 = mm1Var2.c1;
                if (i19 >= lineCount) {
                    break;
                }
                int intValue2 = ((Integer) arrayList3.get(i19)).intValue();
                int lineBottom = staticLayout2.getLineBottom(i19);
                int i20 = lineCount;
                int i21 = i20 - 1;
                if (i19 < i21) {
                    paint5 = N2;
                    i6 = ((Integer) arrayList3.get(i19 + 1)).intValue();
                } else {
                    paint5 = N2;
                    i6 = 0;
                }
                int i22 = lineBottom - i18;
                if (i19 == 0 || intValue2 > i17) {
                    i22 = am.M(3.0f) + i22;
                }
                if (i19 == i21 || intValue2 > i6) {
                    i22 = am.M(3.0f) + i22;
                }
                Paint paint7 = N;
                float f10 = (intValue2 / 2.0f) + f9;
                int i23 = (i19 == i21 || intValue2 >= i6 || i19 == 0 || intValue2 >= i17) ? M4 : M6;
                if (i19 == 0 || intValue2 > i17) {
                    f8 = f10;
                    arrayList2 = arrayList3;
                    staticLayout = staticLayout2;
                    rectF2.set((f8 - M5) - M3, M2, f8 + i16, (M3 << 1) + M2);
                    x();
                    path.arcTo(rectF2, -90.0f, 90.0f);
                } else {
                    f8 = f10;
                    if (intValue2 < i17) {
                        float f11 = f8 + i16;
                        staticLayout = staticLayout2;
                        arrayList2 = arrayList3;
                        rectF2.set(f11, M2, (i23 << 1) + f11, r13 + M2);
                        x();
                        path.arcTo(rectF2, -90.0f, -90.0f);
                    } else {
                        arrayList2 = arrayList3;
                        staticLayout = staticLayout2;
                    }
                }
                M2 += i22;
                if (i19 != i21 && intValue2 < i6) {
                    M2 -= am.M(3.0f);
                    i22 -= am.M(3.0f);
                }
                if (i19 != 0 && intValue2 < i17) {
                    M2 -= am.M(3.0f);
                    i22 -= am.M(3.0f);
                }
                arrayList4.add(Integer.valueOf(i22));
                if (i19 == i21 || intValue2 > i6) {
                    rectF2.set((f8 - M5) - M3, M2 - (M3 << 1), f8 + i16, M2);
                    x();
                    path.arcTo(rectF2, 0.0f, 90.0f);
                } else if (intValue2 < i6) {
                    float f12 = f8 + i16;
                    rectF2.set(f12, M2 - r0, (i23 << 1) + f12, M2);
                    x();
                    path.arcTo(rectF2, 180.0f, -90.0f);
                }
                i19++;
                mm1Var2 = this;
                i17 = intValue2;
                i18 = lineBottom;
                lineCount = i20;
                N2 = paint5;
                N = paint7;
                staticLayout2 = staticLayout;
                arrayList3 = arrayList2;
            }
            paint = N;
            paint2 = N2;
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
                    x();
                    path.arcTo(rectF2, 90.0f, 90.0f);
                } else if (intValue3 < intValue4) {
                    float f14 = f13 - i16;
                    arrayList5 = arrayList;
                    i5 = i24;
                    staticLayout3 = staticLayout4;
                    rectF2.set(f14 - (i26 << 1), M2 - r2, f14, M2);
                    x();
                    path.arcTo(rectF2, 90.0f, -90.0f);
                } else {
                    arrayList5 = arrayList;
                    i5 = i24;
                    staticLayout3 = staticLayout4;
                }
                M2 -= ((Integer) arrayList4.get(i25)).intValue();
                if (i25 == 0 || intValue3 > i4) {
                    rectF2.set(f13 - i16, M2, f13 + M5 + M3, (M3 << 1) + M2);
                    x();
                    path.arcTo(rectF2, 180.0f, 90.0f);
                } else if (intValue3 < i4) {
                    float f15 = f13 - i16;
                    rectF2.set(f15 - (i26 << 1), M2, f15, r13 + M2);
                    x();
                    path.arcTo(rectF2, 0.0f, -90.0f);
                }
                i25--;
                i24 = i5;
            }
            path.close();
            int measuredWidth2 = getMeasuredWidth() / 2;
            if (!V() || W()) {
                mm1Var = this;
            } else {
                float f16 = measuredWidth2;
                mm1Var = this;
                rectF2.left = (f16 - (mm1Var.N / 2.0f)) - am.M(17.0f);
                rectF2.top = M2;
                rectF2.right = (mm1Var.N / 2.0f) + f16 + am.M(17.0f);
                rectF2.bottom = am.M(28.0f) + M2 + mm1Var.O + mm1Var.Q;
                mm1Var.Z0.reset();
                mm1Var.Z0.addRoundRect(rectF2, am.M(15.0f), am.M(15.0f), Path.Direction.CW);
                mm1Var.Z0.close();
            }
        } else {
            mm1Var = mm1Var2;
            paint = N;
            paint2 = N2;
            ewbVar = ewbVar3;
            f = 4.0f;
            f2 = 6.0f;
            f3 = 8.0f;
            f4 = 2.0f;
        }
        if (!mm1Var.w0) {
            mm1Var.v0 = ((ViewGroup) mm1Var.getParent()).getMeasuredHeight();
        }
        if (ewbVar != null) {
            ewbVar2 = ewbVar;
            ewbVar2.c(mm1Var.u0, mm1Var.t0 + am.M(f), mm1Var.getMeasuredWidth(), mm1Var.v0);
        } else {
            ewbVar2 = ewbVar;
            jwb.q(mm1Var.u0, mm1Var.t0 + am.M(f), mm1Var.getMeasuredWidth(), mm1Var.v0);
        }
        boolean z2 = mm1Var instanceof ns1;
        float f17 = (!z2 || jwb.i1(ewbVar2)) ? 1.0f : 0.75f;
        if (!z || (mm1Var.getAlpha() == 1.0f && !z2)) {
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
            paint4.setAlpha((int) (mm1Var.getAlpha() * i * f17));
            paint3 = paint2;
            paint3.setAlpha((int) (mm1Var.getAlpha() * i2 * f17));
        }
        ca7 ca7Var = mm1Var.P0;
        Paint paint8 = mm1Var.h2;
        if (ca7Var == null || !ca7Var.j2) {
            canvas2 = canvas;
            canvas2.drawPath(mm1Var.Z0, paint4);
            if (mm1Var.Q() && paint3.getAlpha() > 0) {
                canvas2.drawPath(mm1Var.Z0, paint3);
            }
            if (mm1Var.g2 > 0.0f) {
                int alpha = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (mm1Var.getAlpha() * alpha));
                }
                canvas2.drawPath(mm1Var.Z0, paint8);
                paint8.setAlpha(alpha);
            }
        } else {
            canvas2 = canvas;
        }
        if (mm1Var.S()) {
            int width = mm1Var.getWidth();
            mm1Var.I0.getClass();
            float M7 = (width - am.M(206.0f)) / f4;
            float walletActionTop = mm1Var.getWalletActionTop();
            mm1Var.I0.getClass();
            float M8 = am.M(206.0f) + M7;
            if (mm1Var.I0.q0 == null) {
                M = am.M(140.0f);
                f5 = 140.0f;
                f6 = 20.0f;
            } else {
                f5 = 140.0f;
                f6 = 20.0f;
                M = am.M(150.0f) + ((int) Math.ceil(r13.q0.h()));
            }
            RectF rectF3 = mm1Var.N0;
            rectF3.set(M7, walletActionTop, M8, M + walletActionTop);
            canvas2.save();
            mm1Var.I0.c(canvas2, M7, walletActionTop);
            canvas2.drawRoundRect(rectF3, am.M(f6), am.M(f6), paint4);
            if (mm1Var.Q() && paint3.getAlpha() > 0) {
                canvas2.drawRoundRect(rectF3, am.M(f6), am.M(f6), paint3);
            }
            f7 = 0.0f;
            if (mm1Var.g2 > 0.0f) {
                int alpha2 = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (mm1Var.getAlpha() * alpha2));
                }
                canvas2.drawRoundRect(rectF3, am.M(f6), am.M(f6), paint8);
                paint8.setAlpha(alpha2);
            }
            canvas2.restore();
        } else {
            f5 = 140.0f;
            f6 = 20.0f;
            f7 = 0.0f;
        }
        ca7 ca7Var2 = mm1Var.P0;
        if (mm1Var.R()) {
            float M9 = mm1Var.H0.T.f + am.M(f3);
            float width2 = (mm1Var.getWidth() - M9) / f4;
            float M10 = mm1Var.H0.p ? f7 : am.M(12.0f) + mm1Var.S + mm1Var.O;
            RectF rectF4 = am.P;
            rectF4.set(width2, M10, M9 + width2, mm1Var.H0.P + M10 + am.M(f3));
            RectF rectF5 = mm1Var.M1;
            if (rectF5 == null) {
                rectF5 = new RectF();
                mm1Var.M1 = rectF5;
            }
            rectF5.set(rectF4);
            canvas2.drawRoundRect(mm1Var.M1, am.M(16.0f), am.M(16.0f), paint4);
            if (mm1Var.Q()) {
                canvas2.drawRoundRect(mm1Var.M1, am.M(16.0f), am.M(16.0f), paint3);
            }
        } else if (mm1Var.O0 != null) {
            float M11 = am.M(174.0f);
            enb enbVar = mm1Var.O0;
            enbVar.getClass();
            float M12 = am.M(f5) + ((int) enbVar.f.h()) + (enbVar.i ? am.M(40.0f) : 0);
            float width3 = (mm1Var.getWidth() - M11) / f4;
            RectF rectF6 = mm1Var.M1;
            if (rectF6 == null) {
                rectF6 = new RectF();
                mm1Var.M1 = rectF6;
            }
            rectF6.set(width3, am.M(f), M11 + width3, am.M(f) + M12);
            canvas2.drawRoundRect(mm1Var.M1, am.M(16.0f), am.M(16.0f), paint4);
            if (mm1Var.Q()) {
                canvas2.drawRoundRect(mm1Var.M1, am.M(16.0f), am.M(16.0f), paint3);
            }
        } else if (mm1Var.U(ca7Var2)) {
            float width4 = (mm1Var.getWidth() - mm1Var.i1) / f4;
            float f18 = mm1Var.S + mm1Var.O;
            if (mm1Var.W()) {
                float M13 = f18 + am.M(f);
                rectF = am.P;
                rectF.set(width4, M13, mm1Var.i1 + width4, mm1Var.e + M13);
            } else {
                float M14 = f18 + am.M(12.0f);
                rectF = am.P;
                float f19 = mm1Var.i1;
                rectF.set(width4, M14, width4 + f19, f19 + M14 + mm1Var.K1);
            }
            if (ca7Var2 != null && ca7Var2.D == 18 && !mm1Var.o1 && (km1Var = mm1Var.s1) != null && mm1Var.p1 > 0) {
                rectF.bottom = xz6.B(1.0f, mm1Var.q1.c, km1Var.d.getHeight() - mm1Var.p1, rectF.bottom);
            }
            RectF rectF7 = mm1Var.M1;
            if (rectF7 == null) {
                rectF7 = new RectF();
                mm1Var.M1 = rectF7;
            }
            rectF7.set(rectF);
            if (ca7Var2 == null || (!((i3 = ca7Var2.D) == 33 || i3 == 35) || mm1Var.Y1 == null)) {
                canvas2.drawRoundRect(mm1Var.M1, am.M(f6), am.M(f6), paint4);
                if (mm1Var.Q()) {
                    canvas2.drawRoundRect(mm1Var.M1, am.M(f6), am.M(f6), paint3);
                }
            } else {
                float M15 = am.M(16.0f);
                float[] fArr = mm1Var.m2;
                Arrays.fill(fArr, M15);
                float M16 = am.M(f2);
                fArr[7] = M16;
                fArr[6] = M16;
                fArr[5] = M16;
                fArr[4] = M16;
                mm1Var.l2.rewind();
                mm1Var.l2.addRoundRect(mm1Var.M1, fArr, Path.Direction.CW);
                canvas2.drawPath(mm1Var.l2, paint4);
                if (mm1Var.Q()) {
                    canvas2.drawPath(mm1Var.l2, paint3);
                }
            }
        }
        if (i >= 0) {
            paint4.setAlpha(i);
            paint3.setAlpha(i2);
        }
    }

    public final void F(Canvas canvas) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        if (tL_messageActionStarGiftOnchainOffer == null || this.f2 == null || !(tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            return;
        }
        ImageReceiver imageReceiver = this.I;
        float M = imageReceiver.L0 + imageReceiver.N0 + am.M(10.0f) + am.M(1.9805f);
        int M2 = (int) ((M + am.M(48.0f)) - am.M(40.800003f));
        int M3 = (int) ((imageReceiver.M0 - am.M(10.0f)) - am.M(1.7f));
        this.f2.setBounds(M2 - am.M(39.0f), M3, M2, am.M(42.6f) + M3);
        this.f2.draw(canvas);
    }

    public final void G(Canvas canvas) {
        float f;
        float f2;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f3 = 2.0f;
        canvas2.translate(this.j0 / 2.0f, getPaddingTop());
        canvas2.save();
        canvas2.translate(this.T, this.S);
        StaticLayout staticLayout = this.M;
        an.drawAnimatedEmojis(canvas2, staticLayout, this.r0, 0.0f, this.p0, 0.0f, 0.0f, 0.0f, 1.0f, staticLayout != null ? L(staticLayout.getPaint().getColor()) : null);
        canvas2.restore();
        float f4 = 4.0f;
        if (R()) {
            canvas2.save();
            float width = getWidth();
            f3b f3bVar = this.H0;
            canvas2.translate((width - f3bVar.T.f) / 2.0f, f3bVar.p ? am.M(4.0f) : am.M(16.0f) + this.S + this.O);
            this.H0.c(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
        k6c k6cVar = this.n0;
        ewb ewbVar = this.g1;
        if (k6cVar != null) {
            float alpha = getAlpha();
            if (ewbVar != null) {
                ewbVar.c(this.u0, this.t0 + 0.0f, getMeasuredWidth(), this.v0);
            } else {
                jwb.q(this.u0, this.t0 + 0.0f, getMeasuredWidth(), this.v0);
            }
            this.n0.c(canvas, getWidth(), this.j0, 0.0f, 1.0f, alpha, this.m0);
            canvas2 = canvas;
        }
        ArrayList arrayList = this.X1;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (ewbVar != null) {
            ewbVar.c(this.u0, this.t0 + am.M(4.0f), getMeasuredWidth(), this.v0);
        } else {
            jwb.q(this.u0, this.t0 + am.M(4.0f), getMeasuredWidth(), this.v0);
        }
        float width2 = (getWidth() - this.i1) / 2.0f;
        float M = am.M(4.0f) + am.M(4.0f) + this.S + this.O + this.e;
        float M2 = (this.i1 - am.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            fq0 fq0Var = (fq0) arrayList.get(i);
            float b = fq0Var.b();
            float M3 = ((am.M(f4) + M2) * i) + width2;
            float f5 = M3 + M2;
            RectF rectF = this.c1;
            rectF.set(M3, M, f5, fq0Var.f + M);
            canvas2.save();
            if (b != 1.0f) {
                f = f4;
                canvas2.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f4;
            }
            float M4 = am.M(Math.min(6.75f, uma.T0));
            float[] fArr = this.n2;
            Arrays.fill(fArr, M4);
            if ((fq0Var.g & 9) == 9) {
                float M5 = am.M(uma.T0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((fq0Var.g & 10) == 10) {
                float M6 = am.M(uma.T0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.o2.rewind();
            this.o2.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas2.drawPath(this.o2, N("paintChatActionBackground"));
            if (Q()) {
                canvas2.drawPath(this.o2, jwb.h2);
            }
            canvas2.save();
            canvas2.clipPath(this.o2);
            pg0 pg0Var = fq0Var.s;
            if (pg0Var != null) {
                int i2 = (int) M;
                pg0Var.setBounds((int) M3, i2, (int) f5, fq0Var.f + i2);
                fq0Var.s.setAlpha(ru7.d4);
                fq0Var.s.draw(canvas2);
            }
            canvas2.restore();
            canvas2.save();
            float M7 = fq0Var.t != null ? am.M(26.0f) : 0;
            float y = kq1.y(M2 - (fq0Var.h.j() + (fq0Var.t != null ? am.M(f) : 0)), M7, f3, M3);
            Drawable drawable = fq0Var.t;
            if (drawable != null) {
                int i3 = (int) y;
                f2 = f3;
                drawable.setBounds(i3, (int) (((fq0Var.f - am.M(24.0f)) / f3) + M), am.M(24.0f) + i3, am.M(24.0f) + ((int) (((fq0Var.f - am.M(24.0f)) / f2) + M)));
                fq0Var.t.setAlpha(fq0Var.m ? 128 : ru7.d4);
                fq0Var.t.draw(canvas2);
                y += M7;
            } else {
                f2 = f3;
            }
            fq0Var.h.p = Math.max(1, (((int) M2) - am.M(15.0f)) - r6);
            fq0Var.h.f(canvas2, y, (am.M(40.0f) / f2) + M, fq0Var.m ? 0.5f : 1.0f);
            canvas2.restore();
            canvas2.restore();
            i++;
            f4 = f;
            f3 = f2;
        }
    }

    public final void H(Canvas canvas, boolean z) {
        if (this.r) {
            if (Q() && !z) {
                return;
            }
            if (!Q() && z) {
                return;
            }
        }
        J(canvas, z, null);
    }

    public final void J(Canvas canvas, boolean z, Integer num) {
        Canvas canvas2;
        float alpha = z ? getAlpha() : 1.0f;
        if (alpha > 0.0f) {
            ewb ewbVar = this.g1;
            if (ewbVar != null) {
                ewbVar.c(this.u0, this.t0 + am.M(4.0f), getMeasuredWidth(), this.v0);
            } else {
                jwb.q(this.u0, this.t0 + am.M(4.0f), getMeasuredWidth(), this.v0);
            }
            ca7 ca7Var = this.P0;
            if (ca7Var == null || !ca7Var.Q5()) {
                return;
            }
            tc9 tc9Var = this.E0;
            tc9Var.getClass();
            tc9Var.a = 1.0f;
            if (alpha < 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            lm1 lm1Var = this.w2;
            tc9Var.d(canvas2, lm1Var.b ? lm1Var.c : 1.0f, num);
            if (alpha < 1.0f) {
                canvas2.restore();
            }
        }
    }

    public final ColorFilter L(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.v2 && (porterDuffColorFilter = this.u2) != null) {
            return porterDuffColorFilter;
        }
        this.v2 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.u2 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public final int M(ca7 ca7Var) {
        int i;
        int i2 = this.h1;
        int i3 = ca7Var.D;
        if (i3 == 37) {
            i2 = am.M(52.0f);
        } else if (i3 == 21 || W()) {
            i2 = am.M(78.0f);
        }
        if (V() || (i = ca7Var.D) == 34 || i == 35) {
            return 0;
        }
        return i2;
    }

    public Paint N(String str) {
        ewb ewbVar = this.g1;
        Paint e = ewbVar != null ? ewbVar.e(str) : null;
        return e != null ? e : jwb.U0(str);
    }

    @Override // ss3
    public final void O(String str) {
        TLRPC.PhotoSize photoSize;
        ca7 ca7Var = this.P0;
        if (ca7Var == null || ca7Var.D != 11) {
            return;
        }
        int size = ca7Var.p0.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                photoSize = null;
                break;
            }
            photoSize = (TLRPC.PhotoSize) ca7Var.p0.get(i);
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                break;
            } else {
                i++;
            }
        }
        this.I.Z(this.x0, "g", vs5.f(photoSize, ca7Var.n0), "50_50_b", this.L, 0L, null, ca7Var, 1);
        us3.q(this.H).v(this);
    }

    public final float P(ca7 ca7Var) {
        li7 s1;
        String str;
        if (ca7Var == null) {
            return 1.0f;
        }
        try {
            if (ca7Var.D == 22 && (str = (s1 = li7.s1(this.H)).L2) != null && TextUtils.equals(ca7Var.k.action.wallpaper.uploadingImage, str)) {
                return s1.M2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            lf4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean Q() {
        if (this.V0 != null) {
            return false;
        }
        ewb ewbVar = this.g1;
        return ewbVar != null ? ewbVar.h() : jwb.d1();
    }

    public final boolean R() {
        f3b f3bVar = this.H0;
        return (f3bVar == null || f3bVar.Q == null) ? false : true;
    }

    public final boolean S() {
        TLRPC.Message message;
        ca7 ca7Var = this.P0;
        return (ca7Var == null || (message = ca7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer)) ? false : true;
    }

    public final void T() {
        jm1 jm1Var = this.f1;
        if (jm1Var != null && jm1Var.f()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean U(ca7 ca7Var) {
        if (ca7Var == null) {
            return false;
        }
        int i = ca7Var.D;
        return i == 30 || i == 18 || i == 25 || W();
    }

    public final boolean V() {
        TLRPC.Message message;
        ca7 ca7Var = this.P0;
        return (ca7Var == null || (message = ca7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? false : true;
    }

    public final boolean W() {
        ca7 ca7Var;
        int i;
        if (R() || this.O0 != null || (i = (ca7Var = this.P0).D) == 31 || i == 37 || i == 33 || i == 35 || i == 34 || i == 21 || i == 22 || ca7Var.z4()) {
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

    public final boolean X() {
        ca7 ca7Var = this.P0;
        if (ca7Var == null) {
            return false;
        }
        TLRPC.Message message = ca7Var.k;
        TLRPC.MessageAction messageAction = message.action;
        if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
            return rjc.D(li7.s1(this.H).X1(Long.valueOf(this.P0.k.from_id.user_id)));
        }
        return false;
    }

    public final boolean Z() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.b2;
        if (tL_messageActionStarGiftOnchainOffer == null || !this.c2) {
            return false;
        }
        long j = tL_messageActionStarGiftOnchainOffer.offer_id;
        Long l = (Long) b08.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && b08.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.H;
        return b08.k(i, j) || b08.m(i, j);
    }

    @Override // bq5
    public final boolean a() {
        return false;
    }

    public final CharSequence b0(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = b08.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = jh6.M0(2131749496, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = jh6.M0(2131749495, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = jh6.M0(2131749500, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.H).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? jh6.M0(2131749498, null) : max == 0 ? jh6.M0(2131749497, null) : am.V2(jh6.a0(null, null, 2131749534, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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

    @Override // bq5
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        jm1 jm1Var = this.f1;
        if (jm1Var != null) {
            jm1Var.x(this, reactionCount, z, f, f2);
        }
    }

    public final void c0(CharacterStyle characterStyle) {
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
            if (uRLSpan instanceof kgc) {
                TLObject tLObject = ((kgc) uRLSpan).c;
                if (tLObject instanceof TLRPC.TL_forumTopic) {
                    zr4.n(this.f1.v(), -this.f1.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("invite")) {
            URLSpan uRLSpan2 = this.x;
            if (uRLSpan2 instanceof kgc) {
                TLObject tLObject2 = ((kgc) uRLSpan2).c;
                if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                    this.f1.w((TLRPC.TL_chatInviteExported) tLObject2);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("game")) {
            this.f1.A(this, this.P0.O1());
        } else if (url.startsWith("http")) {
            v11.u(getContext(), url);
        } else {
            this.f1.H(Long.parseLong(url));
        }
    }

    public final void d0() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
        ca7 ca7Var = this.P0;
        TLRPC.MessageAction messageAction = ca7Var.k.action;
        tL_premiumGiftOption.amount = messageAction.amount;
        tL_premiumGiftOption.months = messageAction.months;
        tL_premiumGiftOption.currency = messageAction.currency;
        String str = null;
        if (ca7Var != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !X()) {
            str = ((TLRPC.TL_messageActionGiftCode) this.P0.k.action).slug;
        }
        if (this.f1 != null) {
            am.f3(new xw0(this, tL_premiumGiftOption, str));
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ca7 ca7Var;
        if (i == ru7.o1) {
            setSpoilersSuppressed(false);
            return;
        }
        if (i == ru7.n4 || i == ru7.M3) {
            invalidate();
            return;
        }
        if (i == ru7.n1) {
            setSpoilersSuppressed(true);
            return;
        }
        if (i == ru7.Z2 || i == ru7.I3 || i == ru7.a3) {
            ca7 ca7Var2 = this.P0;
            if (ca7Var2 != null) {
                h0(ca7Var2, true);
                return;
            }
            return;
        }
        if (i == ru7.A0) {
            if (!Objects.equals(objArr[0], djc.h(this.H).c0) || (ca7Var = this.P0) == null) {
                return;
            }
            h0(ca7Var, true);
            return;
        }
        if (i == ru7.e4 && S()) {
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
        TLRPC.Message message;
        ca7 ca7Var = this.P0;
        if (ca7Var == null || (message = ca7Var.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        boolean z = messageAction instanceof TLRPC.TL_messageActionGiftStars;
        zeb zebVar = this.d0;
        if (z) {
            Context context = getContext();
            TLRPC.Message message2 = this.P0.k;
            int i = message2.date;
            TLRPC.Peer peer = message2.from_id;
            TLRPC.Peer peer2 = message2.peer_id;
            TLRPC.TL_messageActionGiftStars tL_messageActionGiftStars = (TLRPC.TL_messageActionGiftStars) message2.action;
            ewb ewbVar = zebVar.J;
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
            t7b.m1(context, false, 0L, this.H, starsTransaction, ewbVar);
            return;
        }
        if (messageAction instanceof TLRPC.TL_messageActionPrizeStars) {
            Context context2 = getContext();
            TLRPC.Message message3 = this.P0.k;
            int i2 = message3.date;
            TLRPC.Peer peer3 = message3.from_id;
            TLRPC.Peer peer4 = message3.peer_id;
            TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) message3.action;
            ewb ewbVar2 = zebVar.J;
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
            t7b.m1(context2, false, 0L, this.H, starsTransaction2, ewbVar2);
            return;
        }
        if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
            Context context3 = getContext();
            TLRPC.Message message4 = this.P0.k;
            int i3 = message4.date;
            TLRPC.Peer peer5 = message4.from_id;
            TLRPC.Peer peer6 = message4.peer_id;
            TLRPC.TL_messageActionGiftTon tL_messageActionGiftTon = (TLRPC.TL_messageActionGiftTon) message4.action;
            ewb ewbVar3 = zebVar.J;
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
            t7b.m1(context3, false, 0L, this.H, starsTransaction3, ewbVar3);
            return;
        }
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            if (((TLRPC.TL_messageActionStarGift) messageAction).forceIn) {
                return;
            }
            d3b d3bVar = new d3b(getContext(), this.H, ca7.B0(this.P0.k), this.g1, null);
            d3bVar.i2(this.P0, null);
            d3bVar.show();
            return;
        }
        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
            if (!((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift.burned) {
                d3b d3bVar2 = new d3b(getContext(), this.H, ca7.B0(this.P0.k), this.g1, null);
                d3bVar2.i2(this.P0, null);
                d3bVar2.show();
                return;
            } else {
                e S = LaunchActivity.S();
                if (S != null) {
                    ku2.u(null, 2131743454, m41.b0(S), org.telegram.messenger.beta.R.raw.fire_on, 36);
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
                    d3b d3bVar3 = new d3b(getContext(), this.H, 0L, this.g1, null);
                    d3bVar3.j2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    d3bVar3.show();
                }
            }
        }
    }

    public final boolean f0(float f, float f2, po1 po1Var) {
        if (S() && !this.P0.P3() && !this.P0.k.premiumEffectWasPlayed) {
            float y = getY() + getPaddingTop() + getWalletActionTop();
            if (y >= f && y + am.M(140.0f) <= f2) {
                kxc kxcVar = this.I0;
                z99 z99Var = kxcVar.l;
                if (kxcVar.i0 && kxcVar.j0 == null) {
                    kxcVar.i0 = false;
                    kxcVar.k0 = po1Var;
                    kxcVar.K.e(true, 0.0f);
                    kxcVar.M = false;
                    kxcVar.N = 0L;
                    kxcVar.b();
                    kxcVar.g();
                    kxcVar.t = 18.0f;
                    kxcVar.u.f();
                    z99Var.P(true, 0.0f);
                    z99Var.start();
                    kxcVar.H = true;
                    float f3 = kxcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    kxcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    kxcVar.j0.setInterpolator(r63.h);
                    kxcVar.j0.addUpdateListener(new zn1(kxcVar, f3, (byte) 8));
                    kxcVar.j0.addListener(new ivc(kxcVar, (byte) 1));
                    kxcVar.j0.start();
                    kxcVar.a.invalidate();
                    this.P0.k.premiumEffectWasPlayed = true;
                    zk7.a0(this.H).a2(ca7.B0(this.P0.k), this.P0.k);
                    return true;
                }
            }
        }
        return false;
    }

    public final void g0(int i, boolean z, boolean z2) {
        int i2 = this.Q0;
        if (i2 == i || i2 / 3600 == i / 3600) {
            return;
        }
        String M0 = z ? i == 2147483646 ? jh6.M0(2131748219, "MessageScheduledUntilOnline") : jh6.a0("MessageScheduledOn", null, 2131748255, jh6.u(i, false)) : jh6.u(i, false);
        this.Q0 = i;
        CharSequence charSequence = this.R0;
        if (charSequence == null || !TextUtils.equals(M0, charSequence)) {
            this.R0 = M0;
            this.r2 = null;
            k0(z2);
        }
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // rg0
    public int getBoundsLeft() {
        if (R()) {
            int width = ((int) (getWidth() - (this.H0.T.f + am.M(8.0f)))) / 2;
            return this.H0.p ? width : Math.min(this.a1, width);
        }
        if (U(this.P0)) {
            return zr8.g(getWidth(), this.i1, 2, this.j0 / 2);
        }
        int i = this.a1;
        ImageReceiver imageReceiver = this.I;
        if (imageReceiver != null && imageReceiver.R0) {
            i = Math.min((int) imageReceiver.L0, i);
        }
        return (this.j0 / 2) + i;
    }

    @Override // rg0
    public int getBoundsRight() {
        if (R()) {
            int M = ((int) ((this.H0.T.f + am.M(8.0f)) + getWidth())) / 2;
            return this.H0.p ? M : Math.max(this.b1, M);
        }
        if (U(this.P0)) {
            return ((getWidth() + this.i1) / 2) + (this.j0 / 2);
        }
        int i = this.b1;
        ImageReceiver imageReceiver = this.I;
        if (imageReceiver != null && imageReceiver.R0) {
            i = Math.max((int) imageReceiver.w(), i);
        }
        return (this.j0 / 2) + i;
    }

    @Override // bq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    public u97 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.Q0;
    }

    public jm1 getDelegate() {
        return this.f1;
    }

    @Override // bq5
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

    @Override // bq5
    public ca7 getMessageObject() {
        return this.P0;
    }

    @Override // ss3
    public int getObserverTag() {
        return this.w;
    }

    public ImageReceiver getPhotoImage() {
        return this.I;
    }

    public tc9 getReactionsLayout() {
        return this.E0;
    }

    @Override // bq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public lm1 getTransitionParams() {
        return this.w2;
    }

    public float getWalletSlidingOffset() {
        return this.M0;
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
    public final void h0(ca7 ca7Var, boolean z) {
        StaticLayout staticLayout;
        TLRPC.TL_messageReactions tL_messageReactions;
        ewb ewbVar;
        int i;
        ImageReceiver imageReceiver;
        int i2;
        ewb ewbVar2;
        int i3;
        String str;
        ca7 ca7Var2;
        String str2;
        TLRPC.Document document;
        TLRPC.Document document2;
        String str3;
        ArrayList<TLRPC.TL_stickerPack> arrayList;
        ca7 ca7Var3;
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
        k6c k6cVar;
        int i8;
        int paddingTop;
        int i9;
        TLRPC.Message message;
        String l;
        String str4;
        ActivityManager activityManager;
        ca7 ca7Var4 = ca7Var;
        if (ca7Var4 != null) {
            if (this.P0 != ca7Var4 && this.M0 != 0.0f) {
                setWalletSlidingOffset(0.0f);
            }
            ca7 ca7Var5 = this.P0;
            if (ca7Var5 != ca7Var4) {
                this.n = null;
            }
            TLRPC.Message message2 = ca7Var4.k;
            if ((message2 == null || !(message2.action instanceof TLRPC.TL_messageActionGramTransfer) || this.a2 == message2.send_state) && ca7Var5 == ca7Var4 && (((staticLayout = this.M) == null || TextUtils.equals(staticLayout.getText(), ca7Var4.v)) && !((!this.D0 && ca7Var4.C != null) || z || ca7Var4.D == 21 || ca7Var4.M1))) {
                return;
            }
            boolean z4 = o21.a;
            ArrayList arrayList2 = this.X1;
            arrayList2.clear();
            this.Y1 = null;
            this.b2 = null;
            this.r2 = null;
            ca7 ca7Var6 = this.P0;
            byte b = 1;
            boolean z5 = ca7Var6 == null || ca7Var6.m1 != ca7Var4.m1;
            if (ca7Var6 != null) {
                ca7Var4.o1 = ca7Var6.o1;
            }
            if (!z5 && ca7Var6 != null && S()) {
                ca7Var4.k.premiumEffectWasPlayed |= this.P0.k.premiumEffectWasPlayed;
            }
            this.P0 = ca7Var4;
            boolean S = S();
            ewb ewbVar3 = this.g1;
            if (S && this.I0 == null) {
                kxc kxcVar = new kxc(this, ewbVar3);
                this.I0 = kxcVar;
                kxcVar.s0 = new fm1(this, b);
                kxcVar.n(this.J0);
            }
            kxc kxcVar2 = this.I0;
            if (kxcVar2 != null) {
                boolean S2 = S();
                mm1 mm1Var = kxcVar2.a;
                kxcVar2.n = S2;
                if (S2 && kxcVar2.m == null && !kxcVar2.o && zr8.A(mm1Var) && uma.o() != 0 && (activityManager = (ActivityManager) mm1Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                    jxc jxcVar = new jxc(kxcVar2, mm1Var.getContext(), new gxc(kxcVar2, (byte) 1));
                    kxcVar2.m = jxcVar;
                    mm1Var.addView(jxcVar, new ViewGroup.LayoutParams(am.M(42.0f), am.M(42.0f)));
                }
                jxc jxcVar2 = kxcVar2.m;
                if (jxcVar2 != null) {
                    jxcVar2.setVisibility((!S2 || kxcVar2.o) ? 8 : 0);
                    kxcVar2.m.setPaused(!S2 || kxcVar2.o);
                }
                if (!S2) {
                    kxcVar2.f();
                    kxcVar2.k();
                }
            }
            TLRPC.Message message3 = ca7Var4.k;
            int i10 = this.H;
            if (message3 != null && (message3.action instanceof TLRPC.TL_messageActionGramTransfer)) {
                li7 s1 = li7.s1(i10);
                long n = fi3.n(ca7Var4.k.peer_id);
                if (rjc.C(n)) {
                    l = jh6.M0(2131742462, null);
                } else if (ca7Var4.k.peer_id == null) {
                    str4 = null;
                    kxc kxcVar3 = this.I0;
                    boolean P3 = ca7Var4.P3();
                    TLRPC.Message message4 = ca7Var4.k;
                    kxcVar3.m(P3, (TLRPC.TL_messageActionGramTransfer) message4.action, str4, message4.send_state, z5, !message4.premiumEffectWasPlayed);
                    this.a2 = ca7Var4.k.send_state;
                } else {
                    l = fi3.l(s1.b2(n));
                }
                str4 = l;
                kxc kxcVar32 = this.I0;
                boolean P32 = ca7Var4.P3();
                TLRPC.Message message42 = ca7Var4.k;
                kxcVar32.m(P32, (TLRPC.TL_messageActionGramTransfer) message42.action, str4, message42.send_state, z5, !message42.premiumEffectWasPlayed);
                this.a2 = ca7Var4.k.send_state;
            }
            ca7Var4.M1 = false;
            this.D0 = ca7Var4.C != null;
            us3.q(i10).v(this);
            this.V = 0;
            this.G = false;
            km1 km1Var = this.s1;
            if (km1Var != null && z5) {
                an.release(km1Var.i, km1Var.h);
                this.s1 = null;
                this.n1 = false;
            }
            if (z5 || ca7Var4.H) {
                ca7Var4.H = false;
                TLRPC.Message message5 = ca7Var4.k;
                boolean z6 = (message5 == null || (tL_messageReactions = message5.reactions) == null || !tL_messageReactions.reactions_as_tags) ? false : true;
                boolean Q5 = ca7Var4.Q5();
                tc9 tc9Var = this.E0;
                if (Q5) {
                    tc9Var.r(ca7Var4, z6, ewbVar3);
                } else {
                    tc9Var.r(null, false, ewbVar3);
                }
            }
            int i11 = ca7Var4.D;
            enb enbVar = this.O0;
            if (i11 == 32) {
                if (enbVar == null) {
                    enb enbVar2 = new enb(i10, this, ewbVar3);
                    this.O0 = enbVar2;
                    if (this.i2) {
                        enbVar2.d.N(enbVar2.b);
                    }
                }
                this.O0.c(ca7Var4);
            } else if (enbVar != null) {
                enbVar.d.N(null);
                this.O0 = null;
            }
            if (this.H0 == null && (message = ca7Var4.k) != null && (message.action instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                f3b f3bVar = new f3b(i10, ewbVar3, this);
                this.H0 = f3bVar;
                if (this.i2) {
                    f3bVar.a();
                }
            }
            f3b f3bVar2 = this.H0;
            if (f3bVar2 != null) {
                f3bVar2.f(ca7Var4, !z5);
            }
            ImageReceiver imageReceiver5 = this.I;
            imageReceiver5.N(0);
            imageReceiver5.e();
            if (ca7Var4.D != 22) {
                this.J = null;
            }
            if (ca7Var4.J0 != -1) {
                n7f.b(this, 0.02f, 1.2f);
                this.k2 = Math.max(am.M(250.0f), xl5.a(ca7Var4.v, (TextPaint) N("paintChatActionText")));
                f09 Q0 = fh1.Q0(ca7Var4.v);
                if (Q0 != null) {
                    Q0.g = this;
                }
            } else {
                setStateListAnimator(null);
                this.k2 = 0;
            }
            boolean z42 = ca7Var4.z4();
            zc0 zc0Var = this.L;
            if (z42) {
                TLRPC.User X1 = li7.s1(i10).X1(Long.valueOf(ca7Var4.k.media.user_id));
                zc0Var.q(X1);
                TL_stories.StoryItem storyItem = ca7Var4.k.media.storyItem;
                if (storyItem == null || !storyItem.noforwards) {
                    cfb.x(imageReceiver5, storyItem);
                } else {
                    imageReceiver5.V(X1, zc0Var, null, true, 0, true);
                }
                imageReceiver5.q0((int) (this.h1 / 2.0f));
            } else {
                int i12 = ca7Var4.D;
                RadialProgress2 radialProgress22 = this.J1;
                if (i12 != 22) {
                    ImageReceiver imageReceiver6 = imageReceiver5;
                    if (i12 == 21) {
                        imageReceiver6.q0((int) (this.h1 / 2.0f));
                        imageReceiver6.v0 = true;
                        imageReceiver6.h1 = null;
                        TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) ca7Var4.k.action;
                        TLRPC.VideoSize y = gf4.y(1000, tL_messageActionSuggestProfilePhoto.photo.video_sizes);
                        ArrayList<TLRPC.VideoSize> arrayList3 = tL_messageActionSuggestProfilePhoto.photo.video_sizes;
                        vs5 j = (arrayList3 == null || arrayList3.isEmpty()) ? null : vs5.j(y, tL_messageActionSuggestProfilePhoto.photo);
                        TLRPC.Photo photo = ca7Var4.k.action.photo;
                        if (ca7Var4.I1 == null) {
                            int size = ca7Var4.p0.size();
                            for (int i13 = 0; i13 < size; i13++) {
                                photoSize2 = (TLRPC.PhotoSize) ca7Var4.p0.get(i13);
                                if (photoSize2 instanceof TLRPC.TL_photoStrippedSize) {
                                    break;
                                }
                            }
                        }
                        photoSize2 = null;
                        TLRPC.PhotoSize x = gf4.x(ca7Var4.p0, 1000, false, null, false);
                        if (x == null) {
                            ewbVar = ewbVar3;
                            i = i10;
                            z3 = false;
                            f = 1.0f;
                            radialProgress2 = radialProgress22;
                        } else if (y != null) {
                            i = i10;
                            z3 = false;
                            ewbVar = ewbVar3;
                            f = 1.0f;
                            radialProgress2 = radialProgress22;
                            imageReceiver6.Y(j, "g", vs5.i(x, photo), "150_150", vs5.f(photoSize2, ca7Var4.n0), "50_50_b", ca7Var4.I1, 0L, null, ca7Var, 0);
                            ca7Var4 = ca7Var;
                            imageReceiver6 = imageReceiver6;
                        } else {
                            ewbVar = ewbVar3;
                            i = i10;
                            z3 = false;
                            f = 1.0f;
                            radialProgress2 = radialProgress22;
                            imageReceiver6.Z(vs5.i(x, photo), "150_150", vs5.f(photoSize2, ca7Var4.n0), "50_50_b", ca7Var4.I1, 0L, null, ca7Var4, 0);
                        }
                        imageReceiver6.v0 = z3;
                        lt5 lt5Var = (lt5) li7.s1(i).p4.get(ca7Var4.k.local_id);
                        if (lt5Var == null || lt5Var.X == f) {
                            boolean z7 = !z5;
                            radialProgress2.o(z7, f);
                            radialProgress2.setIcon(4, z7, z7);
                        } else {
                            boolean z8 = !z5;
                            radialProgress2.setIcon(3, z8, z8);
                        }
                    } else {
                        ewbVar = ewbVar3;
                        i = i10;
                        byte b2 = 2;
                        if (i12 == 31 || i12 == 33 || i12 == 30 || i12 == 18 || i12 == 25 || i12 == 35) {
                            imageReceiver6.q0(0);
                            TLRPC.MessageAction messageAction2 = ca7Var4.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                long g = li7.s1(i).n4.Q.g(TimeUnit.SECONDS);
                                if (tL_messageActionNoForwardsRequest.expired) {
                                    imageReceiver = imageReceiver6;
                                } else {
                                    imageReceiver = imageReceiver6;
                                    if (ca7Var4.k.date + g >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                        z2 = false;
                                        this.Z1 = z2;
                                        if (!ca7Var4.O3() || tL_messageActionNoForwardsRequest.expired || this.Z1) {
                                            i7 = 8;
                                        } else {
                                            ArrayList arrayList4 = new ArrayList();
                                            i7 = 8;
                                            arrayList4.add(new pr0[]{new rr0(7, 2131751373, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new rr0(8, 2131751374, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                                            this.Y1 = new pd((pr0[][]) arrayList4.toArray(new pr0[arrayList4.size()][]), 0, b2);
                                        }
                                        document = null;
                                        str2 = null;
                                        ca7Var2 = null;
                                        ca7Var3 = null;
                                        i2 = i7;
                                        i3 = i;
                                        ewbVar2 = ewbVar;
                                    }
                                }
                                z2 = true;
                                this.Z1 = z2;
                                if (ca7Var4.O3()) {
                                }
                                i7 = 8;
                                document = null;
                                str2 = null;
                                ca7Var2 = null;
                                ca7Var3 = null;
                                i2 = i7;
                                i3 = i;
                                ewbVar2 = ewbVar;
                            } else {
                                imageReceiver = imageReceiver6;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                    TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction2;
                                    TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                                    if (starGift != null) {
                                        document5 = j1c.e(starGift);
                                        i2 = 8;
                                        r25 r25Var = this.S0;
                                        if (r25Var == null) {
                                            ewbVar2 = ewbVar;
                                            r25Var = new r25(this, ewbVar2, false);
                                            this.S0 = r25Var;
                                        } else {
                                            ewbVar2 = ewbVar;
                                        }
                                        r25Var.e((TL_stars.starGiftAttributeBackdrop) o5b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                        this.S0.f((TL_stars.starGiftAttributePattern) o5b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                                    } else {
                                        i2 = 8;
                                        ewbVar2 = ewbVar;
                                        document5 = null;
                                    }
                                    this.Z1 = tL_messageActionStarGiftPurchaseOffer.expires_at < ConnectionsManager.getInstance(i).getCurrentTime();
                                    if (!ca7Var4.O3() && !tL_messageActionStarGiftPurchaseOffer.accepted && !tL_messageActionStarGiftPurchaseOffer.declined && !this.Z1) {
                                        ArrayList arrayList5 = new ArrayList();
                                        arrayList5.add(new pr0[]{new rr0(5, 2131749655, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new rr0(6, 2131749665, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                                        this.Y1 = new pd((pr0[][]) arrayList5.toArray(new pr0[arrayList5.size()][]), 0, b2);
                                    }
                                    document = document5;
                                    i3 = i;
                                } else {
                                    i2 = 8;
                                    ewbVar2 = ewbVar;
                                    if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                                        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction2;
                                        TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer.gift;
                                        if (starGift2 != null) {
                                            document4 = j1c.e(starGift2);
                                            r25 r25Var2 = this.S0;
                                            if (r25Var2 == null) {
                                                r25Var2 = new r25(this, ewbVar2, false);
                                                this.S0 = r25Var2;
                                            }
                                            r25Var2.e((TL_stars.starGiftAttributeBackdrop) o5b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                            this.S0.f((TL_stars.starGiftAttributePattern) o5b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class));
                                        } else {
                                            document4 = null;
                                        }
                                        this.b2 = tL_messageActionStarGiftOnchainOffer;
                                        i3 = i;
                                        boolean i14 = b08.i(i3, tL_messageActionStarGiftOnchainOffer);
                                        this.c2 = i14;
                                        this.d2 = -1;
                                        this.Z1 = !i14;
                                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                            x25 x25Var = this.f2;
                                            if (x25Var == null) {
                                                x25Var = new x25(this, 0.85f);
                                                this.f2 = x25Var;
                                            }
                                            if (!tL_messageActionStarGiftOnchainOffer.buyer && (tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled)) {
                                                x25Var.f(-698031);
                                                this.f2.h(10, jh6.M0(2131749514, null), false);
                                            } else {
                                                x25Var.e((TL_stars.starGiftAttributeBackdrop) o5b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class), false, false);
                                                this.f2.h(9, "#".concat(jh6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                                            }
                                        }
                                    } else {
                                        i3 = i;
                                        if (!(messageAction2 instanceof TLRPC.TL_messageActionSetChatTheme)) {
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                                TL_stars.StarGift starGift3 = ((TLRPC.TL_messageActionStarGift) messageAction2).gift;
                                                if (starGift3 != null) {
                                                    document3 = starGift3.sticker;
                                                    ca7Var3 = ca7Var4;
                                                    document = document3;
                                                    str2 = null;
                                                    ca7Var2 = null;
                                                }
                                                document3 = null;
                                                ca7Var3 = ca7Var4;
                                                document = document3;
                                                str2 = null;
                                                ca7Var2 = null;
                                            } else {
                                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction2;
                                                    if (tL_messageActionStarGiftUnique.refunded) {
                                                        TL_stars.StarGift starGift4 = tL_messageActionStarGiftUnique.gift;
                                                        if (starGift4 != null) {
                                                            document3 = starGift4.getDocument();
                                                            ca7Var3 = ca7Var4;
                                                            document = document3;
                                                            str2 = null;
                                                            ca7Var2 = null;
                                                        }
                                                        document3 = null;
                                                        ca7Var3 = ca7Var4;
                                                        document = document3;
                                                        str2 = null;
                                                        ca7Var2 = null;
                                                    }
                                                }
                                                if (messageAction2 instanceof TLRPC.TL_messageActionGiftTon) {
                                                    str = djc.h(i3).d0;
                                                    if (str == null) {
                                                        rx6.d0(i3).E();
                                                        return;
                                                    }
                                                } else {
                                                    str = djc.h(i3).c0;
                                                    if (str == null) {
                                                        rx6.d0(i3).B();
                                                        return;
                                                    }
                                                }
                                                String str5 = str;
                                                TLRPC.TL_messages_stickerSet q0 = rx6.d0(i3).q0(str5);
                                                ?? r4 = q0;
                                                if (q0 == null) {
                                                    r4 = rx6.d0(i3).o0(str5);
                                                }
                                                if (r4 != 0) {
                                                    TLRPC.MessageAction messageAction3 = ca7Var4.k.action;
                                                    int i15 = messageAction3.months;
                                                    if (ca7Var4.D == 30) {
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
                                                        ca7Var3 = r4;
                                                        document = document2;
                                                    } else {
                                                        document = r4.documents.get(0);
                                                        ca7Var3 = r4;
                                                    }
                                                    str2 = str5;
                                                    ca7Var2 = ca7Var3;
                                                } else {
                                                    ca7Var2 = r4;
                                                    str2 = str5;
                                                    document = null;
                                                    ca7Var3 = null;
                                                }
                                            }
                                            if (!this.k0 && this.e0 && this.i0 && (this.f0 || this.g0 || this.h0)) {
                                                this.l0 = am.M(33.0f);
                                                k6c k6cVar2 = this.n0;
                                                if (k6cVar2 == null) {
                                                    k6cVar2 = new k6c(i3, this, ewbVar2, true);
                                                    this.n0 = k6cVar2;
                                                    k6cVar2.s = new fm1(this, (byte) 3);
                                                }
                                                if (!k6cVar2.e(this.P0)) {
                                                    this.n0.b();
                                                    this.n0 = null;
                                                    this.l0 = 0;
                                                } else if (this.i2) {
                                                    this.n0.a();
                                                }
                                                i8 = 0;
                                            } else {
                                                k6cVar = this.n0;
                                                if (k6cVar != null) {
                                                    k6cVar.b();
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
                                            this.T1.setVisibility((U(ca7Var) || R()) ? i2 : i8);
                                            zr4.b(ca7Var4);
                                            requestLayout();
                                        }
                                        TL_stars.StarGift starGift5 = ((TLRPC.TL_chatThemeUniqueGift) ((TLRPC.TL_messageActionSetChatTheme) messageAction2).theme).gift;
                                        if (starGift5 != null) {
                                            document4 = j1c.e(starGift5);
                                            r25 r25Var3 = this.S0;
                                            if (r25Var3 == null) {
                                                r25Var3 = new r25(this, ewbVar2, false);
                                                this.S0 = r25Var3;
                                            }
                                            r25Var3.e((TL_stars.starGiftAttributeBackdrop) o5b.i(starGift5.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                            this.S0.f((TL_stars.starGiftAttributePattern) o5b.i(starGift5.attributes, TL_stars.starGiftAttributePattern.class));
                                        } else {
                                            document4 = null;
                                        }
                                    }
                                    document = document4;
                                }
                                str2 = null;
                                ca7Var2 = null;
                                ca7Var3 = null;
                            }
                            pd pdVar = this.Y1;
                            if (pdVar != null) {
                                int length = ((pr0[][]) pdVar.c).length;
                                int i22 = 0;
                                while (i22 < length) {
                                    int length2 = ((pr0[][]) this.Y1.c)[i22].length;
                                    int i23 = 0;
                                    while (i23 < length2) {
                                        pr0 pr0Var = ((pr0[][]) this.Y1.c)[i22][i23];
                                        fq0 fq0Var = new fq0(new fm1(this, (byte) 2));
                                        fq0Var.j = (rr0) pr0Var;
                                        int c = pr0Var.c();
                                        if (c != 0) {
                                            Drawable drawable = getResources().getDrawable(c);
                                            fq0Var.t = drawable;
                                            i5 = length;
                                            i6 = i22;
                                            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                                        } else {
                                            i5 = length;
                                            i6 = i22;
                                        }
                                        fq0Var.f = am.M(40.0f);
                                        int i24 = fq0Var.g | 8;
                                        fq0Var.g = i24;
                                        int b3 = h2e.b(i24, 1, i23 == 0);
                                        fq0Var.g = b3;
                                        fq0Var.g = h2e.b(b3, 2, i23 == 1);
                                        fq0Var.h = new ysb(pr0Var.d(), (TextPaint) N("paintChatBotButton"));
                                        arrayList2.add(fq0Var);
                                        i23++;
                                        length = i5;
                                        i22 = i6;
                                    }
                                    i22++;
                                    length = length;
                                }
                            }
                            this.L1 = ca7Var4.n1;
                            this.H1 = document;
                            if (document != null) {
                                ImageReceiver imageReceiver7 = imageReceiver;
                                imageReceiver7.v0 = true;
                                int i25 = ca7Var4.D;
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
                                if (z5 || ca7Var4.D != 18) {
                                    pob f3 = ur3.f(document, jwb.a7, 0.3f, null);
                                    imageReceiver7.M(0);
                                    vs5 b4 = vs5.b(document);
                                    Locale locale = Locale.US;
                                    imageReceiver7.d0(b4, gp9.k(ca7Var4.m1, "160_160_nr_messageId="), f3, "tgs", ca7Var3, 1);
                                }
                            } else if (str2 != null) {
                                rx6.d0(i3).e1(str2, false, ca7Var2 == null);
                            }
                            if (!this.k0) {
                            }
                            k6cVar = this.n0;
                            if (k6cVar != null) {
                            }
                            i8 = 0;
                            this.l0 = 0;
                            paddingTop = getPaddingTop();
                            i9 = this.l0;
                            if (paddingTop != i9) {
                            }
                            this.T1.setVisibility((U(ca7Var) || R()) ? i2 : i8);
                            zr4.b(ca7Var4);
                            requestLayout();
                        }
                        if (i12 == 37) {
                            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(((TLRPC.TL_messageActionChangeCommunity) ca7Var4.k.action).community_id));
                            imageReceiver6.v0 = true;
                            imageReceiver6.h1 = null;
                            imageReceiver6.q0(am.M(14.0f));
                            imageReceiver6.N(1);
                            zc0Var.p(M0);
                            imageReceiver6.U(M0, new of1(getContext(), am.M(14.0f)), M0);
                        } else if (i12 == 11) {
                            imageReceiver6.v0 = true;
                            imageReceiver6.h1 = null;
                            imageReceiver6.q0(am.u / 2);
                            imageReceiver6.N(1);
                            zc0Var.j(ca7.B0(ca7Var4.k), null, null, null);
                            if (ca7Var4.k.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                                imageReceiver2 = imageReceiver6;
                                imageReceiver2.d0(null, null, zc0Var, null, ca7Var4, 0);
                            } else {
                                imageReceiver2 = imageReceiver6;
                                if (ca7Var4.I1 == null) {
                                    int size5 = ca7Var4.p0.size();
                                    for (int i27 = 0; i27 < size5; i27++) {
                                        photoSize = (TLRPC.PhotoSize) ca7Var4.p0.get(i27);
                                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                            break;
                                        }
                                    }
                                }
                                photoSize = null;
                                TLRPC.PhotoSize x3 = gf4.x(ca7Var4.p0, 640, false, null, false);
                                if (x3 != null) {
                                    TLRPC.Photo photo2 = ca7Var4.k.action.photo;
                                    if (!photo2.video_sizes.isEmpty()) {
                                        boolean z9 = uma.a;
                                        if (ae6.e(2048)) {
                                            TLRPC.VideoSize y2 = gf4.y(1000, photo2.video_sizes);
                                            if (ca7Var4.z0 || us3.q(i).c(4, y2.size)) {
                                                videoSize = y2;
                                                if (videoSize == null) {
                                                    imageReceiver2.Z(vs5.j(videoSize, photo2), "g", vs5.f(photoSize, ca7Var4.n0), "50_50_b", ca7Var4.I1, 0L, null, ca7Var4, 1);
                                                } else {
                                                    imageReceiver2.Z(vs5.f(x3, ca7Var4.n0), "150_150", vs5.f(photoSize, ca7Var4.n0), "50_50_b", ca7Var4.I1, 0L, null, ca7Var4, 1);
                                                }
                                            } else {
                                                this.x0 = vs5.j(y2, photo2);
                                                us3.q(i).a(gf4.s(null, y2), ca7Var4, this);
                                            }
                                        }
                                    }
                                    videoSize = null;
                                    if (videoSize == null) {
                                    }
                                } else {
                                    imageReceiver3 = imageReceiver2;
                                    imageReceiver3.g0(zc0Var);
                                    imageReceiver3.v0(!PhotoViewer.P0(ca7Var4), false);
                                }
                            }
                            imageReceiver3 = imageReceiver2;
                            imageReceiver3.v0(!PhotoViewer.P0(ca7Var4), false);
                        } else {
                            imageReceiver6.v0 = true;
                            imageReceiver6.h1 = null;
                            imageReceiver6.g0(null);
                        }
                    }
                    i3 = i;
                    ewbVar2 = ewbVar;
                    i2 = 8;
                    if (!this.k0) {
                    }
                    k6cVar = this.n0;
                    if (k6cVar != null) {
                    }
                    i8 = 0;
                    this.l0 = 0;
                    paddingTop = getPaddingTop();
                    i9 = this.l0;
                    if (paddingTop != i9) {
                    }
                    this.T1.setVisibility((U(ca7Var) || R()) ? i2 : i8);
                    zr4.b(ca7Var4);
                    requestLayout();
                }
                if (ca7Var4.I1 == null) {
                    int size6 = ca7Var4.p0.size();
                    for (int i28 = 0; i28 < size6 && !(((TLRPC.PhotoSize) ca7Var4.p0.get(i28)) instanceof TLRPC.TL_photoStrippedSize); i28++) {
                    }
                }
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = ca7Var4.L1;
                if (tL_channelAdminLogEvent != null) {
                    TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                    if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                        wallPaper = ((TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction).new_value;
                        if (TextUtils.isEmpty(yg2.h(wallPaper))) {
                            boolean b5 = ewbVar3 != null ? ewbVar3.b() : jwb.I.o();
                            imageReceiver5.f();
                            String h = yg2.h(wallPaper);
                            int i29 = gu8.C0;
                            p14 g2 = yg2.e(i10).g(mxb.d(h));
                            Drawable r0 = g2 == null ? jwb.r0() : gu8.f(i10, g2, b5);
                            this.J = r0;
                            if (r0 != null) {
                                r0.setCallback(this);
                            }
                            imageReceiver4 = imageReceiver5;
                            f2 = 1.0f;
                        } else if (wallPaper != null) {
                            String str8 = wallPaper.uploadingImage;
                            if (str8 != null) {
                                vs5 g3 = vs5.g(str8);
                                StringBuilder sb = new StringBuilder("150_150_wallpaper");
                                f2 = 1.0f;
                                sb.append(wallPaper.id);
                                sb.append(ba2.e(wallPaper.settings));
                                imageReceiver5.Z(g3, sb.toString(), null, null, ba2.b(wallPaper), 0L, null, wallPaper, 1);
                                this.J = null;
                                imageReceiver4 = imageReceiver5;
                            } else {
                                TLRPC.WallPaper wallPaper2 = wallPaper;
                                f2 = 1.0f;
                                TLObject tLObject = ca7Var4.n0;
                                imageReceiver5.Z(vs5.b(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : wallPaper2.document), "150_150_wallpaper" + wallPaper2.id + ba2.e(wallPaper2.settings), null, null, ba2.b(wallPaper2), 0L, null, wallPaper2, 1);
                                imageReceiver4 = imageReceiver5;
                                this.J = null;
                            }
                        } else {
                            imageReceiver4 = imageReceiver5;
                            f2 = 1.0f;
                            this.J = null;
                        }
                        imageReceiver4.q0((int) (this.h1 / 2.0f));
                        if (P(ca7Var) != f2) {
                            boolean z10 = !z5;
                            radialProgress22.o(z10, f2);
                            radialProgress22.setIcon(4, z10, z10);
                        } else {
                            boolean z11 = !z5;
                            radialProgress22.setIcon(3, z11, z11);
                        }
                    }
                }
                TLRPC.Message message6 = ca7Var4.k;
                wallPaper = (message6 == null || (messageAction = message6.action) == null) ? null : messageAction.wallpaper;
                if (TextUtils.isEmpty(yg2.h(wallPaper))) {
                }
                imageReceiver4.q0((int) (this.h1 / 2.0f));
                if (P(ca7Var) != f2) {
                }
            }
            ewbVar2 = ewbVar3;
            i3 = i10;
            i2 = 8;
            if (!this.k0) {
            }
            k6cVar = this.n0;
            if (k6cVar != null) {
            }
            i8 = 0;
            this.l0 = 0;
            paddingTop = getPaddingTop();
            i9 = this.l0;
            if (paddingTop != i9) {
            }
            this.T1.setVisibility((U(ca7Var) || R()) ? i2 : i8);
            zr4.b(ca7Var4);
            requestLayout();
        }
    }

    @Override // bq5
    public final boolean i() {
        return false;
    }

    public final void i0(float f, int i) {
        this.w0 = true;
        this.v0 = i;
        this.t0 = f;
        this.u0 = 0.0f;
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

    public final void j0() {
        final byte b = 1;
        final byte b2 = 0;
        if (this.b2 != null && this.c2 && this.P0 != null) {
            boolean Z = Z();
            boolean z = this.e2;
            if (Z != z) {
                this.e2 = !z;
                final ca7 ca7Var = this.P0;
                post(new Runnable(this) { // from class: gm1
                    public final /* synthetic */ mm1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ca7 ca7Var2 = ca7Var;
                        mm1 mm1Var = this.b;
                        switch (b3) {
                            case 0:
                                if (mm1Var.P0 == ca7Var2) {
                                    mm1Var.h0(ca7Var2, true);
                                    mm1Var.requestLayout();
                                    break;
                                }
                                break;
                            default:
                                if (mm1Var.P0 == ca7Var2) {
                                    mm1Var.h0(ca7Var2, true);
                                    mm1Var.requestLayout();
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
        HashMap hashMap = b08.a;
        int i = tL_messageActionStarGiftOnchainOffer.expires_at;
        int i2 = this.H;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.d2;
        if (max <= 0) {
            if (i3 != 0) {
                this.d2 = 0;
                this.c2 = b08.i(i2, this.b2);
                final ca7 ca7Var2 = this.P0;
                post(new Runnable(this) { // from class: gm1
                    public final /* synthetic */ mm1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        ca7 ca7Var22 = ca7Var2;
                        mm1 mm1Var = this.b;
                        switch (b3) {
                            case 0:
                                if (mm1Var.P0 == ca7Var22) {
                                    mm1Var.h0(ca7Var22, true);
                                    mm1Var.requestLayout();
                                    break;
                                }
                                break;
                            default:
                                if (mm1Var.P0 == ca7Var22) {
                                    mm1Var.h0(ca7Var22, true);
                                    mm1Var.requestLayout();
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
            this.s1.a(this.s1.c, this.F1, b0(b08.d(this.b2), this.b2));
        }
        postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // bq5
    public final boolean k() {
        return false;
    }

    public final void k0(boolean z) {
        if (getMeasuredWidth() != 0) {
            B(getMeasuredWidth(), this.R0);
            invalidate();
        }
        if (this.C0) {
            v();
        } else if (z) {
            am.f3(new fm1(this, (byte) 5));
        } else {
            requestLayout();
        }
    }

    @Override // bq5
    public final boolean l() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        jm1 jm1Var;
        super.onAttachedToWindow();
        this.i2 = true;
        this.I.I();
        setStarsPaused(false);
        this.r0 = an.update(0, this, (!this.r || (jm1Var = this.f1) == null || jm1Var.f()) ? false : true, this.r0, this.M);
        km1 km1Var = this.s1;
        if (km1Var != null) {
            km1Var.h = an.update(0, (View) km1Var.i, false, km1Var.h, km1Var.d);
        }
        int i = this.H;
        ru7.f(i).b(this, ru7.Z2);
        ru7.f(i).b(this, ru7.a3);
        ru7.f(i).b(this, ru7.I3);
        ru7.f(i).b(this, ru7.A0);
        ru7.f(i).b(this, ru7.e4);
        ru7.e().b(this, ru7.n4);
        ru7.e().b(this, ru7.M3);
        ca7 ca7Var = this.P0;
        if (ca7Var != null && ca7Var.D == 21) {
            h0(ca7Var, true);
        }
        f3b f3bVar = this.H0;
        if (f3bVar != null) {
            f3bVar.a();
        }
        tc9 tc9Var = this.E0;
        ArrayList arrayList = tc9Var.s;
        tc9Var.D = true;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((qc9) arrayList.get(i2)).a();
        }
        k6c k6cVar = this.n0;
        if (k6cVar != null) {
            k6cVar.a();
        }
        enb enbVar = this.O0;
        if (enbVar != null) {
            enbVar.d.N(enbVar.b);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i2 = false;
        int i = this.H;
        us3.q(i).v(this);
        this.I.K();
        setStarsPaused(true);
        this.C0 = false;
        an.release(this, this.r0);
        km1 km1Var = this.s1;
        if (km1Var != null) {
            an.release(km1Var.i, km1Var.h);
        }
        ru7.f(i).n(this, ru7.Z2);
        ru7.f(i).n(this, ru7.a3);
        ru7.f(i).n(this, ru7.I3);
        ru7.f(i).n(this, ru7.A0);
        ru7.f(i).n(this, ru7.e4);
        ru7.e().n(this, ru7.n4);
        ru7.e().n(this, ru7.M3);
        this.d0.g();
        this.w2.a = false;
        f3b f3bVar = this.H0;
        if (f3bVar != null) {
            f3bVar.S = false;
            f3bVar.d.K();
            f3bVar.e.b();
            k15 k15Var = f3bVar.y;
            k15Var.d.K();
            an.release((View) null, k15Var.q);
            k15Var.q = null;
        }
        this.E0.p();
        k6c k6cVar = this.n0;
        if (k6cVar != null) {
            k6cVar.b();
        }
        enb enbVar = this.O0;
        if (enbVar != null) {
            enbVar.d.N(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0602, code lost:
    
        if (r3 == 33) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0de8, code lost:
    
        if (b08.l(r37, r1.offer_id) == false) goto L395;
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
        mm1 mm1Var;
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
        ysb ysbVar;
        km1 km1Var;
        StaticLayout staticLayout2;
        ewb ewbVar;
        RectF rectF;
        boolean z;
        float i9;
        Paint N;
        boolean b;
        ColorMatrixColorFilter colorMatrixColorFilter;
        ColorMatrix colorMatrix;
        int i10;
        float f5;
        float f6;
        mm1 mm1Var2;
        int i11;
        ysb ysbVar2;
        jm1 jm1Var;
        int size;
        int i12;
        Canvas canvas3 = canvas;
        canvas3.save();
        canvas3.translate(this.j0 / 2.0f, getPaddingTop());
        ca7 ca7Var = this.P0;
        float d = this.q1.d(!this.o1);
        int i13 = this.h1;
        boolean R = R();
        zeb zebVar = this.d0;
        TextPaint textPaint2 = this.F1;
        ImageReceiver imageReceiver = this.I;
        if (!R && this.O0 == null && U(ca7Var)) {
            this.h1 = this.i1 - am.M(106.0f);
            if (W()) {
                i13 = M(ca7Var);
                float f7 = (this.V - i13) / 2.0f;
                float M3 = am.M(16.0f) + am.M(4.0f) + this.S + this.O;
                if (ca7Var.z4()) {
                    zebVar.d = ca7Var.k.media.storyItem;
                }
                float f8 = i13;
                zebVar.F.set(f7, M3, f7 + f8, f8 + M3);
                int i14 = ca7Var.D;
                if (i14 == 31 || i14 == 33 || i14 == 34 || i14 == 35) {
                    f7 += am.M(10.0f);
                    M3 += am.M(10.0f);
                    i13 -= am.M(20.0f);
                }
                if (ca7Var.D == 37) {
                    f7 += am.M(2.0f);
                }
                imageReceiver.i0(f7, M3, Math.max(0, i13), Math.max(0, i13));
                int i15 = ca7Var.D;
                if (i15 == 31 || i15 == 33 || i15 == 34 || i15 == 35) {
                    i13 = am.M(20.0f) + i13;
                }
            } else {
                int i16 = ca7Var.D;
                if (i16 == 11) {
                    int i17 = this.V;
                    float f9 = this.h1;
                    imageReceiver.i0((i17 - r3) / 2.0f, (this.i1 * 0.075f) + this.S + this.O, f9, f9);
                } else if (i16 == 25) {
                    i13 = (int) (this.h1 * (am.R1() ? 1.0f : 1.2f));
                    float f10 = i13;
                    imageReceiver.i0((this.V - i13) / 2.0f, ((this.i1 * 0.075f) + (this.S + this.O)) - am.M(22.0f), f10, f10);
                } else if (ca7Var.s4()) {
                    float f11 = i13;
                    imageReceiver.i0((this.V - i13) / 2.0f, (this.i1 * 0.075f) + this.S + this.O + am.M(2.0f), f11, f11);
                } else {
                    int i18 = ca7Var.D;
                    int i19 = this.h1;
                    if (i18 == 30) {
                        i13 = (int) (i19 * 1.1f);
                        TLRPC.Message message = ca7Var.k;
                        if (message == null || (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                            float f12 = i13;
                            imageReceiver.i0((this.V - i13) / 2.0f, ((this.i1 * 0.075f) + (this.S + this.O)) - am.M(12.0f), f12, f12);
                        } else {
                            float f13 = i13;
                            imageReceiver.i0((this.V - i13) / 2.0f, ((this.i1 * 0.075f) + (this.S + this.O)) - am.M(22.0f), f13, f13);
                        }
                    } else {
                        i13 = (int) (i19 * 1.0f);
                        float f14 = i13;
                        imageReceiver.i0((this.V - i13) / 2.0f, ((this.i1 * 0.075f) + (this.S + this.O)) - am.M(4.0f), f14, f14);
                    }
                }
            }
            TextPaint textPaint3 = (TextPaint) N("paintChatActionText");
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
        E(canvas3, false);
        if (S()) {
            canvas3.save();
            int width = getWidth();
            this.I0.getClass();
            float h = (width - kxc.h()) / 2.0f;
            this.K0 = h;
            float walletActionTop = getWalletActionTop();
            this.L0 = walletActionTop;
            canvas3.translate(h, walletActionTop);
            this.I0.o((this.j0 / 2.0f) + this.K0, this.L0 + getPaddingTop());
            this.I0.d(canvas3);
            canvas3.restore();
        }
        boolean R2 = R();
        int i21 = this.H;
        RadialProgress2 radialProgress22 = this.J1;
        if (R2) {
            canvas3.save();
            float width2 = (getWidth() - this.H0.d()) / 2.0f;
            this.F0 = width2;
            float M4 = this.H0.p ? am.M(4.0f) : am.M(16.0f) + this.S + this.O;
            this.G0 = M4;
            canvas3.translate(width2, M4);
            this.H0.b(canvas3);
            jm1 jm1Var2 = this.f1;
            if (jm1Var2 == null || jm1Var2.f()) {
                this.H0.c(canvas3);
            }
            canvas3.restore();
        } else if (this.O0 != null) {
            canvas3.save();
            this.O0.a(canvas3);
            canvas3.restore();
        } else if (U(ca7Var) || (ca7Var != null && ca7Var.D == 11)) {
            r25 r25Var = this.S0;
            if (r25Var != null && ((i2 = ca7Var.D) == 31 || i2 == 37 || i2 == 33)) {
                r25Var.setBounds((int) (imageReceiver.L0 - am.M(13.33f)), (int) (imageReceiver.M0 - am.M(14.0f)), (int) (imageReceiver.L0 + imageReceiver.N0 + am.M(13.33f)), (int) (imageReceiver.M0 + imageReceiver.O0 + am.M(14.0f)));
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
            } else if (ca7Var.z4()) {
                TLRPC.MessageMedia messageMedia = ca7Var.k.media;
                long j = messageMedia.user_id;
                zebVar.c = messageMedia.id;
                cfb.h(j, canvas3, imageReceiver, zebVar);
            } else {
                imageReceiver.g(canvas3);
            }
            F(canvas);
            j0();
            if (ca7Var.D == 37) {
                kt3.a(canvas3, jwb.R0, imageReceiver.L0 + am.M(26.0f), imageReceiver.M0 + am.M(26.0f), am.M(52.0f));
            }
            float f16 = imageReceiver.L0;
            float f17 = imageReceiver.M0;
            radialProgress22.a.set(f16, f17, imageReceiver.N0 + f16, imageReceiver.O0 + f17);
            int i22 = ca7Var.D;
            if (i22 != 21) {
                i = 22;
                if (i22 == 22) {
                    float P = P(ca7Var);
                    radialProgress22.o(true, P);
                    radialProgress22.setCircleRadius(am.M(26.0f));
                    radialProgress22.G = am.M(24.0f);
                    radialProgress22.g(jwb.cf, jwb.df, jwb.ef, jwb.ff);
                    if (P == 1.0f) {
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
                        v();
                    }
                    canvas3.save();
                    qxa.d(canvas3, arrayList);
                    this.M.draw(canvas3);
                    jm1 jm1Var3 = this.f1;
                    if (jm1Var3 == null || jm1Var3.f()) {
                        StaticLayout staticLayout3 = this.M;
                        radialProgress2 = radialProgress22;
                        i4 = i21;
                        i5 = i3;
                        an.drawAnimatedEmojis(canvas, staticLayout3, this.r0, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, staticLayout3 == null ? null : L(staticLayout3.getPaint().getColor()));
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
                        qxa qxaVar = (qxa) obj;
                        qxaVar.h(this.M.getPaint().getColor());
                        qxaVar.draw(canvas3);
                    }
                    canvas3.restore();
                }
                if (this.s0 != null && this.P != null) {
                    canvas3.save();
                    canvas3.translate(this.U, this.S - this.Q);
                    if (this.P.getPaint() != this.s0) {
                        v();
                    }
                    canvas3.save();
                    qxa.d(canvas3, arrayList);
                    this.P.draw(canvas3);
                    jm1Var = this.f1;
                    if (jm1Var != null || jm1Var.f()) {
                        StaticLayout staticLayout4 = this.P;
                        wm wmVar = this.r0;
                        StaticLayout staticLayout5 = this.M;
                        an.drawAnimatedEmojis(canvas, staticLayout4, wmVar, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, staticLayout5 != null ? null : L(staticLayout5.getPaint().getColor()));
                        canvas3 = canvas;
                    }
                    canvas3.restore();
                    size = arrayList.size();
                    i12 = 0;
                    while (i12 < size) {
                        Object obj2 = arrayList.get(i12);
                        i12++;
                        qxa qxaVar2 = (qxa) obj2;
                        qxaVar2.h(this.P.getPaint().getColor());
                        qxaVar2.draw(canvas3);
                    }
                    canvas3.restore();
                }
                if (R() && U(ca7Var)) {
                    canvas3.save();
                    float f18 = (this.V - this.i1) / 2.0f;
                    if (ca7Var.D != i5) {
                        f18 += am.M(8.0f);
                    }
                    float f19 = f18;
                    if (W()) {
                        RectF rectF2 = this.M1;
                        f = rectF2 != null ? rectF2.top : am.M(4.0f) + this.S + this.O;
                        M = am.M(16.0f);
                        if (i20 > 0) {
                            M = (M << 1) + i20;
                        }
                    } else {
                        float f20 = (this.i1 * 0.075f) + this.S + this.O;
                        if (ca7Var.D != 21) {
                            i20 = this.h1;
                        }
                        float M5 = f20 + i20 + am.M(4.0f);
                        if (ca7Var.D == 21) {
                            M5 += am.M(16.0f);
                        }
                        f = M5;
                        if (ca7Var.s4()) {
                            M = am.M(12.0f);
                        } else {
                            if (ca7Var.D == 30 && !ca7Var.s4()) {
                                f -= am.M(3.66f);
                            }
                            i6 = ca7Var.D;
                            if (i6 != 31 || i6 == 37) {
                                i7 = 33;
                            } else {
                                i7 = 33;
                            }
                            f -= am.M(3.66f);
                            canvas3.translate(f19, f);
                            if (this.j1 == null) {
                                canvas3.save();
                                canvas3.translate(((this.i1 - am.M(16.0f)) - this.j1.getWidth()) / 2.0f, 0.0f);
                                this.j1.draw(canvas3);
                                canvas3.restore();
                                float height = this.j1.getHeight() + f;
                                if (this.m1 != null) {
                                    canvas3.save();
                                    canvas3.translate(((this.i1 - am.M(16.0f)) - this.m1.getWidth()) / 2.0f, am.M(4.0f) + this.j1.getHeight());
                                    this.m1.draw(canvas3);
                                    canvas3.restore();
                                    height += am.M(10.0f) + this.m1.getHeight();
                                }
                                M2 = height + am.M(ca7Var.D == 25 ? 6.0f : 0.0f);
                            } else {
                                M2 = f - am.M(4.0f);
                            }
                            float f21 = M2;
                            canvas3.restore();
                            staticLayout = this.j1;
                            int i24 = TLObject.FLAG_28;
                            if (staticLayout != null || (ysbVar2 = this.l1) == null) {
                                i8 = i7;
                                canvas2 = canvas3;
                                f2 = 0.0f;
                            } else {
                                float j2 = ysbVar2.j() + am.M(12.0f);
                                float y = kq1.y(this.i1 - am.M(16.0f), j2, 2.0f, f19);
                                float height2 = f + this.j1.getHeight() + am.M(14.0f);
                                Paint paint = this.k1;
                                if (paint == null) {
                                    paint = new Paint(1);
                                    this.k1 = paint;
                                }
                                paint.setColor(jwb.j1() ? 285212671 : 268435456);
                                RectF rectF3 = am.P;
                                rectF3.set(y, height2 - am.M(8.0f), j2 + y, am.M(8.0f) + height2);
                                canvas3.drawRoundRect(rectF3, am.M(8.0f), am.M(8.0f), this.k1);
                                Canvas canvas4 = canvas3;
                                f2 = 0.0f;
                                i8 = 33;
                                this.l1.c(y + am.M(6.0f), height2, 1.0f, -855638017, canvas4);
                                canvas2 = canvas4;
                                f21 += am.M(24.0f);
                            }
                            float M6 = f21 + am.M(4.0f);
                            if (ca7Var.D == 18) {
                                M6 += am.M(2.0f);
                            }
                            float f22 = M6;
                            canvas2.save();
                            canvas2.translate(f19, f22);
                            if (ca7Var.D != i5) {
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
                                            km1 km1Var2 = this.s1;
                                            f5 = f19;
                                            f3 = f2;
                                            qxa.g(this, false, color, 0, km1Var2.g, 1, km1Var2.d, km1Var2.f, canvas, false);
                                            km1 km1Var3 = this.s1;
                                            an.drawAnimatedEmojis(canvas, km1Var3.d, km1Var3.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, L(textPaint2.getColor()));
                                            canvas3 = canvas;
                                            canvas3.restore();
                                            mm1Var = this;
                                            f4 = f5;
                                        } else {
                                            f3 = f2;
                                            mm1Var = this;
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
                                    textPaint6.setTextSize(am.M(13.0f));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.L0(2131754551));
                                    int indexOf = spannableStringBuilder.toString().indexOf("...");
                                    if (indexOf < 0) {
                                        indexOf = spannableStringBuilder.toString().indexOf("…");
                                        i11 = 1;
                                    } else {
                                        i11 = 3;
                                    }
                                    if (indexOf >= 0) {
                                        SpannableString spannableString = new SpannableString("…");
                                        vic vicVar = new vic();
                                        vicVar.r = true;
                                        vicVar.b(this);
                                        f6 = 0.2f;
                                        spannableString.setSpan(vicVar, 0, spannableString.length(), i25);
                                        spannableStringBuilder.replace(indexOf, indexOf + i11, (CharSequence) spannableString);
                                    } else {
                                        f6 = 0.2f;
                                    }
                                    TextPaint textPaint7 = this.z1;
                                    km1 km1Var4 = this.s1;
                                    this.A1 = new StaticLayout(spannableStringBuilder, textPaint7, km1Var4 == null ? 1 : km1Var4.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                } else {
                                    f6 = 0.2f;
                                }
                                float P2 = P(ca7Var);
                                if (this.C1 == null || this.B1 != P2) {
                                    this.B1 = P2;
                                    String l = gp9.l(new StringBuilder(), (int) (P2 * 100.0f), "%");
                                    km1 km1Var5 = this.s1;
                                    this.C1 = new StaticLayout(l, textPaint2, km1Var5 == null ? 1 : km1Var5.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
                                        km1 km1Var6 = this.s1;
                                        qxa.g(this, false, color3, 0, km1Var6.g, 1, km1Var6.d, km1Var6.f, canvas3, false);
                                        km1 km1Var7 = this.s1;
                                        mm1Var2 = this;
                                        an.drawAnimatedEmojis(canvas, km1Var7.d, km1Var7.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, L(textPaint2.getColor()));
                                        canvas3 = canvas;
                                        canvas3.restore();
                                    } else {
                                        mm1Var2 = this;
                                    }
                                    textPaint2.setAlpha((int) (Color.alpha(color2) * f23));
                                    textPaint2.linkColor = textPaint2.getColor();
                                    float f25 = (f23 * f6) + 0.8f;
                                    canvas3.save();
                                    canvas3.scale(f25, f25, mm1Var2.i1 / 2.0f, mm1Var2.A1.getHeight() / 2.0f);
                                    canvas3.translate((mm1Var2.i1 - mm1Var2.A1.getWidth()) / 2.0f, f3);
                                    mm1Var2.A1.draw(canvas3);
                                    canvas3.restore();
                                    canvas3.save();
                                    canvas3.translate(f3, am.M(4.0f) + mm1Var2.A1.getHeight());
                                    canvas3.scale(f25, f25, mm1Var2.i1 / 2.0f, mm1Var2.C1.getHeight() / 2.0f);
                                    canvas3.translate((mm1Var2.i1 - mm1Var2.C1.getWidth()) / 2.0f, f3);
                                    mm1Var2.C1.draw(canvas3);
                                    canvas3.restore();
                                    textPaint2.setColor(color2);
                                    textPaint2.linkColor = color2;
                                } else {
                                    mm1Var2 = this;
                                    canvas3.save();
                                    canvas3.translate((mm1Var2.i1 - mm1Var2.A1.getWidth()) / 2.0f, f3);
                                    mm1Var2.A1.draw(canvas3);
                                    canvas3.restore();
                                    canvas3.save();
                                    canvas3.translate((mm1Var2.i1 - mm1Var2.C1.getWidth()) / 2.0f, am.M(4.0f) + mm1Var2.A1.getHeight());
                                    mm1Var2.C1.draw(canvas3);
                                    canvas3.restore();
                                }
                                mm1Var = mm1Var2;
                                f4 = f5;
                            } else {
                                f3 = f2;
                                canvas3 = canvas2;
                                km1 km1Var8 = this.s1;
                                if (km1Var8 != null) {
                                    float height3 = km1Var8.d.getHeight();
                                    if (d < 1.0f) {
                                        height3 = am.U1(this.p1, height3, d);
                                        RectF rectF4 = am.P;
                                        rectF4.set(f3, -am.M(20.0f), getWidth(), height3);
                                        canvas3.saveLayerAlpha(rectF4, ru7.d4, 31);
                                    } else {
                                        canvas3.save();
                                    }
                                    canvas3.translate(((this.i1 - am.M(16.0f)) - this.s1.d.getWidth()) / 2.0f, f3);
                                    this.s1.a = (((this.i1 - am.M(16.0f)) - this.s1.d.getWidth()) / 2.0f) + f19;
                                    km1 km1Var9 = this.s1;
                                    km1Var9.b = f22;
                                    int color4 = km1Var9.e.getColor();
                                    km1 km1Var10 = this.s1;
                                    float f26 = height3;
                                    f4 = f19;
                                    qxa.g(this, false, color4, 0, km1Var10.g, 1, km1Var10.d, km1Var10.f, canvas3, false);
                                    km1 km1Var11 = this.s1;
                                    StaticLayout staticLayout6 = km1Var11.d;
                                    wm wmVar2 = km1Var11.h;
                                    ColorFilter L = L(textPaint2.getColor());
                                    mm1Var = this;
                                    an.drawAnimatedEmojis(canvas, staticLayout6, wmVar2, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, L);
                                    canvas3 = canvas;
                                    if (d < 1.0f && mm1Var.w1 != null) {
                                        canvas3.save();
                                        if (mm1Var.r1 == null) {
                                            mm1Var.r1 = new wo3((byte) 8);
                                        }
                                        canvas3.translate((-((mm1Var.i1 - am.M(16.0f)) - mm1Var.s1.d.getWidth())) / 2.0f, f3);
                                        RectF rectF5 = am.P;
                                        rectF5.set((mm1Var.t1 - mm1Var.w1.c) + am.M(8.0f), (mm1Var.u1 - mm1Var.v1) - am.M(6.0f), am.M(6.0f) + mm1Var.t1, mm1Var.u1);
                                        float f27 = 1.0f - d;
                                        mm1Var.r1.p(canvas3, rectF5, f27);
                                        rectF5.set((mm1Var.t1 - mm1Var.w1.c) - am.M(16.0f), (mm1Var.u1 - mm1Var.v1) - am.M(6.0f), (mm1Var.t1 - mm1Var.w1.c) + am.M(8.0f), mm1Var.u1);
                                        mm1Var.r1.r(canvas3, rectF5, 2, f27);
                                        rectF5.set(f3, f26 - am.M(12.0f), mm1Var.getWidth(), f26);
                                        mm1Var.r1.r(canvas3, rectF5, 3, (1.0f - f27) * f27 * 4.0f);
                                        canvas3.restore();
                                    }
                                    canvas3.restore();
                                    if (d < 1.0f && (ysbVar = mm1Var.w1) != null) {
                                        ysbVar.c((mm1Var.t1 - ysbVar.c) + am.M(5.0f), (mm1Var.u1 - (mm1Var.v1 / 2.0f)) - am.M(1.0f), 1.0f - d, mm1Var.s1.e.getColor(), canvas3);
                                    }
                                } else {
                                    mm1Var = this;
                                    f4 = f19;
                                }
                            }
                            canvas3.restore();
                            km1Var = mm1Var.s1;
                            if (km1Var != null) {
                                km1Var.d.getHeight();
                            }
                            staticLayout2 = mm1Var.x1;
                            if (staticLayout2 != null) {
                                staticLayout2.getHeight();
                            }
                            mm1Var.getHeight();
                            ewbVar = mm1Var.g1;
                            if (ewbVar == null) {
                                ewbVar.c(mm1Var.u0, mm1Var.t0 + am.M(4.0f), mm1Var.getMeasuredWidth(), mm1Var.v0);
                            } else {
                                jwb.q(mm1Var.u0, mm1Var.t0 + am.M(4.0f), mm1Var.getMeasuredWidth(), mm1Var.v0);
                            }
                            float a = mm1Var.h.a(0.02f);
                            canvas3.save();
                            rectF = mm1Var.o0;
                            canvas3.scale(a, a, rectF.centerX(), rectF.centerY());
                            if (mm1Var.x1 != null) {
                                canvas3.drawRoundRect(rectF, am.M(15.0f), am.M(15.0f), mm1Var.N("paintChatActionBackgroundSelected"));
                                if (mm1Var.Q()) {
                                    canvas3.drawRoundRect(rectF, am.M(15.0f), am.M(15.0f), mm1Var.N("paintChatActionBackgroundDarken"));
                                }
                                float f28 = mm1Var.g2;
                                Paint paint2 = mm1Var.h2;
                                if (f28 > f3) {
                                    canvas3.drawRoundRect(rectF, am.M(15.0f), am.M(15.0f), paint2);
                                }
                                if (mm1Var.getMessageObject().D == 31 || mm1Var.getMessageObject().D == 37 || mm1Var.getMessageObject().D == 33) {
                                    boolean b3 = ewbVar != null ? ewbVar.b() : jwb.j1();
                                    int color5 = paint2.getColor();
                                    if (b3) {
                                        i24 = 620756991;
                                    }
                                    paint2.setColor(i24);
                                    canvas3.drawRoundRect(rectF, am.M(15.0f), am.M(15.0f), paint2);
                                    paint2.setColor(color5);
                                }
                                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = mm1Var.b2;
                                if ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (mm1Var.getMessageObject().D == 31 || mm1Var.getMessageObject().D == 37 || mm1Var.getMessageObject().D == 33 || mm1Var.getMessageObject().D == 21 || mm1Var.getMessageObject().D == 22 || mm1Var.getMessageObject().D == 24)) {
                                    mm1Var.invalidate();
                                } else {
                                    mm1Var.U1.rewind();
                                    mm1Var.U1.addRoundRect(rectF, am.M(16.0f), am.M(16.0f), Path.Direction.CW);
                                    canvas3.save();
                                    canvas3.clipPath(mm1Var.U1);
                                    j3b j3bVar = mm1Var.V1;
                                    j3bVar.d(canvas3);
                                    if (!j3bVar.g) {
                                        mm1Var.invalidate();
                                    }
                                    canvas3.restore();
                                }
                            }
                            z = ca7Var.q;
                            float f29 = mm1Var.c0;
                            if (z) {
                                if (f29 != f3) {
                                    f29 -= 0.10666667f;
                                    mm1Var.c0 = f29;
                                }
                            } else if (f29 != 1.0f) {
                                f29 += 0.10666667f;
                                mm1Var.c0 = f29;
                            }
                            i9 = Utilities.i(f29, 1.0f, f3);
                            mm1Var.c0 = i9;
                            if (i9 != f3) {
                                if (mm1Var.b0 == null) {
                                    mm1Var.b0 = new RadialProgressView(mm1Var.getContext());
                                }
                                int M7 = am.M(16.0f);
                                canvas3.save();
                                float f30 = mm1Var.c0;
                                canvas3.scale(f30, f30, rectF.centerX(), rectF.centerY());
                                mm1Var.b0.setSize(M7);
                                mm1Var.b0.setProgressColor(jwb.v0(jwb.Zc));
                                mm1Var.b0.a(canvas3, rectF.centerX(), rectF.centerY());
                                canvas3.restore();
                            }
                            if (mm1Var.c0 != 1.0f && mm1Var.x1 != null) {
                                canvas3.save();
                                float f31 = 1.0f - mm1Var.c0;
                                canvas3.scale(f31, f31, rectF.centerX(), rectF.centerY());
                                canvas3.translate(f4, rectF.top + am.M(7.0f));
                                canvas3.translate(((mm1Var.i1 - am.M(16.0f)) - mm1Var.x1.getWidth()) / 2.0f, f3);
                                mm1Var.x1.draw(canvas3);
                                canvas3.restore();
                            }
                            if (!ca7Var.r) {
                                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = mm1Var.b2;
                                if (tL_messageActionStarGiftOnchainOffer2 != null && mm1Var.c2) {
                                }
                                pg6 pg6Var = mm1Var.n;
                                if (pg6Var != null) {
                                    pg6Var.e(rectF);
                                    mm1Var.n.j(16.0f);
                                    mm1Var.n.a();
                                    mm1Var.n.draw(canvas3);
                                    if (mm1Var.n.c()) {
                                        mm1Var.n.b = -1L;
                                    }
                                }
                                canvas3.restore();
                                if (mm1Var.M1 != null && mm1Var.R1 != null && mm1Var.S1 != null) {
                                    N = mm1Var.N("paintChatActionBackground");
                                    Paint N2 = mm1Var.N("paintChatActionBackgroundDarken");
                                    float M8 = (mm1Var.M1.right - am.M(65.0f)) + am.M(2.0f);
                                    float M9 = mm1Var.M1.top - am.M(2.0f);
                                    if (ewbVar == null) {
                                        ewbVar.c(mm1Var.u0 + M8, mm1Var.t0 + am.M(4.0f) + M9, mm1Var.getMeasuredWidth(), mm1Var.v0);
                                    } else {
                                        jwb.q(mm1Var.u0 + M8, mm1Var.t0 + am.M(4.0f) + M9, mm1Var.getMeasuredWidth(), mm1Var.v0);
                                    }
                                    canvas3.save();
                                    canvas3.translate(M8, M9);
                                    ColorFilter colorFilter = N.getColorFilter();
                                    PathEffect pathEffect = N.getPathEffect();
                                    b = ewbVar == null ? ewbVar.b() : jwb.j1();
                                    colorMatrixColorFilter = mm1Var.P1;
                                    if (colorMatrixColorFilter != null || mm1Var.O1 != b) {
                                        colorMatrix = new ColorMatrix();
                                        if ((N.getColorFilter() instanceof ColorMatrixColorFilter) && Build.VERSION.SDK_INT >= 26) {
                                            ((ColorMatrixColorFilter) N.getColorFilter()).getColorMatrix(colorMatrix);
                                        }
                                        am.h(colorMatrix, !b ? 0.1f : -0.08f);
                                        am.i(colorMatrix, b ? 0.15f : 0.1f);
                                        ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                                        mm1Var.P1 = colorMatrixColorFilter2;
                                        mm1Var.O1 = b;
                                        colorMatrixColorFilter = colorMatrixColorFilter2;
                                    }
                                    N.setColorFilter(colorMatrixColorFilter);
                                    N.setPathEffect(mm1Var.Q1);
                                    canvas3.drawPath(mm1Var.R1, N);
                                    N.setColorFilter(colorFilter);
                                    N.setPathEffect(pathEffect);
                                    if (mm1Var.Q()) {
                                        PathEffect pathEffect2 = N2.getPathEffect();
                                        N2.setPathEffect(mm1Var.Q1);
                                        canvas3.drawPath(mm1Var.R1, N2);
                                        N2.setPathEffect(pathEffect2);
                                    }
                                    canvas3.rotate(45.0f, am.M(40.43f), am.M(24.56f));
                                    mm1Var.S1.c(am.M(40.43f) - (mm1Var.S1.c / 2.0f), am.M(26.0f), 1.0f, -1, canvas3);
                                    canvas3.restore();
                                }
                            }
                            if (mm1Var.n == null) {
                                pg6 pg6Var2 = new pg6(ewbVar);
                                mm1Var.n = pg6Var2;
                                pg6Var2.setCallback(mm1Var);
                                pg6 pg6Var3 = mm1Var.n;
                                pg6Var3.t = 2.0f;
                                pg6Var3.D = true;
                                pg6Var3.g(jwb.r1(0.08f, -1), jwb.r1(0.2f, -1), jwb.r1(0.2f, -1), jwb.r1(0.7f, -1));
                                mm1Var.n.x.setStrokeWidth(am.M(1.0f));
                            }
                            pg6 pg6Var4 = mm1Var.n;
                            pg6Var4.c = -1L;
                            pg6Var4.e(rectF);
                            mm1Var.n.j(16.0f);
                            mm1Var.n.draw(canvas3);
                            canvas3.restore();
                            if (mm1Var.M1 != null) {
                                N = mm1Var.N("paintChatActionBackground");
                                Paint N22 = mm1Var.N("paintChatActionBackgroundDarken");
                                float M82 = (mm1Var.M1.right - am.M(65.0f)) + am.M(2.0f);
                                float M92 = mm1Var.M1.top - am.M(2.0f);
                                if (ewbVar == null) {
                                }
                                canvas3.save();
                                canvas3.translate(M82, M92);
                                ColorFilter colorFilter2 = N.getColorFilter();
                                PathEffect pathEffect3 = N.getPathEffect();
                                if (ewbVar == null) {
                                }
                                colorMatrixColorFilter = mm1Var.P1;
                                if (colorMatrixColorFilter != null) {
                                }
                                colorMatrix = new ColorMatrix();
                                if (N.getColorFilter() instanceof ColorMatrixColorFilter) {
                                    ((ColorMatrixColorFilter) N.getColorFilter()).getColorMatrix(colorMatrix);
                                }
                                am.h(colorMatrix, !b ? 0.1f : -0.08f);
                                am.i(colorMatrix, b ? 0.15f : 0.1f);
                                ColorMatrixColorFilter colorMatrixColorFilter22 = new ColorMatrixColorFilter(colorMatrix);
                                mm1Var.P1 = colorMatrixColorFilter22;
                                mm1Var.O1 = b;
                                colorMatrixColorFilter = colorMatrixColorFilter22;
                                N.setColorFilter(colorMatrixColorFilter);
                                N.setPathEffect(mm1Var.Q1);
                                canvas3.drawPath(mm1Var.R1, N);
                                N.setColorFilter(colorFilter2);
                                N.setPathEffect(pathEffect3);
                                if (mm1Var.Q()) {
                                }
                                canvas3.rotate(45.0f, am.M(40.43f), am.M(24.56f));
                                mm1Var.S1.c(am.M(40.43f) - (mm1Var.S1.c / 2.0f), am.M(26.0f), 1.0f, -1, canvas3);
                                canvas3.restore();
                            }
                        }
                    }
                    f += M;
                    i6 = ca7Var.D;
                    if (i6 != 31) {
                    }
                    i7 = 33;
                    f -= am.M(3.66f);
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
                    float M62 = f212 + am.M(4.0f);
                    if (ca7Var.D == 18) {
                    }
                    float f222 = M62;
                    canvas2.save();
                    canvas2.translate(f19, f222);
                    if (ca7Var.D != i5) {
                    }
                    canvas3.restore();
                    km1Var = mm1Var.s1;
                    if (km1Var != null) {
                    }
                    staticLayout2 = mm1Var.x1;
                    if (staticLayout2 != null) {
                    }
                    mm1Var.getHeight();
                    ewbVar = mm1Var.g1;
                    if (ewbVar == null) {
                    }
                    float a2 = mm1Var.h.a(0.02f);
                    canvas3.save();
                    rectF = mm1Var.o0;
                    canvas3.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    if (mm1Var.x1 != null) {
                    }
                    z = ca7Var.q;
                    float f292 = mm1Var.c0;
                    if (z) {
                    }
                    i9 = Utilities.i(f292, 1.0f, f3);
                    mm1Var.c0 = i9;
                    if (i9 != f3) {
                    }
                    if (mm1Var.c0 != 1.0f) {
                        canvas3.save();
                        float f312 = 1.0f - mm1Var.c0;
                        canvas3.scale(f312, f312, rectF.centerX(), rectF.centerY());
                        canvas3.translate(f4, rectF.top + am.M(7.0f));
                        canvas3.translate(((mm1Var.i1 - am.M(16.0f)) - mm1Var.x1.getWidth()) / 2.0f, f3);
                        mm1Var.x1.draw(canvas3);
                        canvas3.restore();
                    }
                    if (!ca7Var.r) {
                    }
                    if (mm1Var.n == null) {
                    }
                    pg6 pg6Var42 = mm1Var.n;
                    pg6Var42.c = -1L;
                    pg6Var42.e(rectF);
                    mm1Var.n.j(16.0f);
                    mm1Var.n.draw(canvas3);
                    canvas3.restore();
                    if (mm1Var.M1 != null) {
                    }
                } else {
                    mm1Var = this;
                }
                mm1Var.H(canvas3, false);
                mm1Var.w2.a();
                canvas3.restore();
            }
            lt5 lt5Var = (lt5) li7.s1(i21).p4.get(ca7Var.k.local_id);
            if (lt5Var != null) {
                radialProgress22.o(true, lt5Var.X);
                radialProgress22.setCircleRadius(((int) (imageReceiver.N0 * 0.5f)) + 1);
                radialProgress22.G = am.M(24.0f);
                radialProgress22.g(jwb.cf, jwb.df, jwb.ef, jwb.ff);
                if (lt5Var.X == 1.0f) {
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
            qxa.d(canvas3, arrayList);
            this.P.draw(canvas3);
            jm1Var = this.f1;
            if (jm1Var != null) {
            }
            StaticLayout staticLayout42 = this.P;
            wm wmVar3 = this.r0;
            StaticLayout staticLayout52 = this.M;
            an.drawAnimatedEmojis(canvas, staticLayout42, wmVar3, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, staticLayout52 != null ? null : L(staticLayout52.getPaint().getColor()));
            canvas3 = canvas;
            canvas3.restore();
            size = arrayList.size();
            i12 = 0;
            while (i12 < size) {
            }
            canvas3.restore();
        }
        if (R()) {
        }
        mm1Var = this;
        mm1Var.H(canvas3, false);
        mm1Var.w2.a();
        canvas3.restore();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ca7 ca7Var = this.P0;
        if (TextUtils.isEmpty(this.R0) && ca7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.r2;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder(!TextUtils.isEmpty(this.R0) ? this.R0 : ca7Var.v);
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
        kxc kxcVar = this.I0;
        jxc jxcVar = kxcVar == null ? null : kxcVar.m;
        if (jxcVar != null) {
            jxcVar.layout(0, 0, am.M(42.0f), am.M(42.0f));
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
        boolean R;
        tc9 tc9Var;
        float f3;
        boolean z;
        boolean W;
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
        kxc kxcVar = this.I0;
        jxc jxcVar = kxcVar == null ? null : kxcVar.m;
        if (jxcVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(am.M(42.0f), TLObject.FLAG_30);
            jxcVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        ca7 ca7Var = this.P0;
        if (ca7Var == null && this.R0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(14.0f) + this.l0 + this.O);
            return;
        }
        if (U(ca7Var)) {
            this.i1 = j10.y(64.0f, (am.q.y - a.getCurrentActionBarHeight()) - am.m, (int) (am.R1() ? am.R0() * 0.6f : (am.q.x * 0.62f) - am.M(34.0f)));
            if ((!am.R1() && ((i6 = ca7Var.D) == 18 || i6 == 30 || V())) || ca7Var.D == 35) {
                this.i1 = (int) (this.i1 * 1.2f);
            }
            this.h1 = this.i1 - am.M(106.0f);
            if (ca7Var.D == 31) {
                this.i1 = Math.min(this.i1, am.M(192.0f));
                this.h1 = am.M(78.0f);
            }
            if (ca7Var.D == 33) {
                this.i1 = Math.min(this.i1, am.M(220.0f));
                this.h1 = am.M(78.0f);
            }
            int i7 = ca7Var.D;
            ImageReceiver imageReceiver = this.I;
            if (i7 == 37) {
                this.h1 = am.M(52.0f);
                imageReceiver.q0(am.M(14.0f));
            } else if (W()) {
                imageReceiver.q0(this.h1 / 2);
            } else {
                imageReceiver.q0(0);
            }
        }
        int max = Math.max(am.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.V != max) {
            this.C0 = true;
            this.V = max;
            v();
        }
        if (ca7Var != null) {
            f = 30.0f;
            if (ca7Var.D == 11) {
                i5 = am.u;
                M4 = am.M(10.0f);
            } else if (U(ca7Var)) {
                i5 = this.i1;
                M4 = am.M(12.0f);
            } else if (S()) {
                f2 = 140.0f;
                i3 = (this.I0.q0 == null ? am.M(140.0f) : ((int) Math.ceil(r3.q0.h())) + am.M(150.0f)) + am.M(8.0f);
                R = R();
                tc9Var = this.E0;
                if (R) {
                    r9 = gp9.w(8.0f, this.H0.P, this.H0.p ? 0 : am.M(16.0f) + this.S + this.O);
                    if (!tc9Var.p) {
                        M3 = am.M(8.0f) + tc9Var.m;
                        tc9Var.n = M3;
                        r9 += M3;
                    }
                    f4 = 8.0f;
                    f5 = 24.0f;
                } else {
                    enb enbVar = this.O0;
                    if (enbVar != null) {
                        r9 = am.M(12.0f) + am.M(f2) + ((int) enbVar.f.h()) + (enbVar.i ? am.M(40.0f) : 0);
                        if (!tc9Var.p) {
                            M3 = am.M(8.0f) + tc9Var.m;
                            tc9Var.n = M3;
                            r9 += M3;
                        }
                    } else if (U(ca7Var)) {
                        if (ca7Var != null) {
                            f3 = 16.0f;
                            if (ca7Var.D == 25) {
                                z = true;
                                int M5 = M(ca7Var);
                                W = W();
                                f4 = 8.0f;
                                int i8 = this.S + this.O;
                                if (W) {
                                    M = (this.s1 == null ? 0 : am.M(4.0f) + r13.d.getHeight()) + (this.i1 * 0.075f) + i8 + M5 + am.M(4.0f);
                                } else {
                                    int M6 = am.M(4.0f) + i8;
                                    int M7 = am.M(f3);
                                    if (M5 > 0) {
                                        M7 = (M7 << 1) + M5;
                                    }
                                    int i9 = M6 + M7;
                                    km1 km1Var = this.s1;
                                    M = i9 + (km1Var == null ? 0 : am.M(4.0f) + km1Var.d.getHeight());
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
                                    M2 = height + am.M(z ? 6.0f : 0.0f);
                                    if (this.m1 != null) {
                                        M2 += am.M(9.0f) + r4.getHeight();
                                    }
                                    if (this.l1 != null) {
                                        M2 += am.M(f5);
                                    }
                                } else {
                                    f5 = 24.0f;
                                    M2 = M - am.M(12.0f);
                                    this.K1 -= am.M(f);
                                }
                                km1 km1Var2 = this.s1;
                                int height2 = km1Var2 != null ? 0 : km1Var2.d.getHeight();
                                if (this.s1 != null) {
                                    this.K1 = 0;
                                } else if (this.m1 != null) {
                                    this.K1 = gp9.w(10.0f, height2, this.K1);
                                } else {
                                    ca7 ca7Var2 = this.P0;
                                    if (ca7Var2.D == 18 || ca7Var2.s4()) {
                                        this.K1 = j10.A(this.x1 == null ? 0.0f : 10.0f, height2, this.K1);
                                    } else if (this.P0.D == 30) {
                                        this.K1 = j10.A(20.0f, height2, this.K1);
                                    } else if (this.o1) {
                                        this.K1 += height2;
                                    } else if (this.s1.d.getLineCount() > 2) {
                                        this.K1 = ((this.s1.d.getLineCount() * (this.s1.d.getLineBottom(0) - this.s1.d.getLineTop(0))) - 2) + this.K1;
                                    }
                                }
                                if (this.l1 != null) {
                                    this.K1 = am.M(f5) + this.K1;
                                }
                                int M8 = this.K1 - am.M(z ? 14.0f : 0.0f);
                                this.K1 = M8;
                                i3 += M8;
                                int M9 = am.M(14.0f) + this.O + i3;
                                staticLayout = this.x1;
                                RectF rectF = this.o0;
                                if (staticLayout == null) {
                                    float y = kq1.y((M9 - M2) - staticLayout.getHeight(), am.M(8.0f), 2.0f, M2);
                                    if (this.P0.s4()) {
                                        y += am.M(4.0f);
                                    }
                                    float f8 = (this.V - this.D1) / 2.0f;
                                    f6 = 2.0f;
                                    f7 = 18.0f;
                                    rectF.set(f8 - am.M(18.0f), y - am.M(8.0f), f8 + this.D1 + am.M(18.0f), y + (this.x1 != null ? r8.getHeight() : 0) + am.M(8.0f));
                                } else {
                                    f6 = 2.0f;
                                    f7 = 18.0f;
                                    i3 -= am.M(40.0f);
                                    this.K1 -= am.M(40.0f);
                                    ca7 ca7Var3 = this.P0;
                                    if (ca7Var3 != null && (message = ca7Var3.k) != null && (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                                        i3 -= am.M(8.0f);
                                        this.K1 -= am.M(8.0f);
                                    }
                                }
                                measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
                                j3b j3bVar = this.V1;
                                j3bVar.a.set(rectF);
                                j3bVar.b.set(rectF);
                                if (this.W1 != measuredWidth) {
                                    this.W1 = measuredWidth;
                                    j3bVar.f();
                                }
                                if (W()) {
                                    int M10 = am.M(4.0f) + this.S + this.O;
                                    this.e = 0;
                                    int M11 = am.M(f3);
                                    if (M5 > 0) {
                                        M11 = (M11 << 1) + M5;
                                    }
                                    this.e = M11;
                                    StaticLayout staticLayout2 = this.m1;
                                    if (staticLayout2 != null) {
                                        M11 = gp9.w(10.0f, staticLayout2.getHeight(), M11);
                                        this.e = M11;
                                    }
                                    if (this.l1 != null) {
                                        M11 += am.M(15.0f);
                                        this.e = M11;
                                    }
                                    int i10 = M11 + height2;
                                    this.e = i10;
                                    float f9 = (this.V - this.D1) / f6;
                                    if (this.x1 != null) {
                                        this.f = am.M(7.0f) + i10 + M10;
                                        rectF.set(f9 - am.M(f7), this.f, f9 + this.D1 + am.M(f7), this.x1.getHeight() + this.f + (am.M(8.0f) << 1));
                                        this.e = (int) (rectF.height() + am.M(4.0f) + this.e);
                                    } else if (!V() && (i4 = ca7Var.D) != 34 && i4 != 33 && i4 != 35) {
                                        rectF.set(f9 - am.M(f7), this.f, f9 + this.D1 + am.M(f7), am.M(17.0f) + this.f + (am.M(8.0f) << 1));
                                        this.e = am.M(17.0f) + this.e;
                                    }
                                    int M12 = am.M(15.0f) + this.e;
                                    this.e = M12;
                                    int M13 = am.M(6.0f) + M10 + M12;
                                    if (!tc9Var.p) {
                                        int M14 = am.M(8.0f) + tc9Var.m;
                                        tc9Var.n = M14;
                                        M13 += M14;
                                    }
                                    r9 = M13;
                                    if (this.Y1 != null) {
                                        r9 += am.M(44.0f);
                                    }
                                }
                                rectF.inset(am.M(5.0f), am.M(1.0f));
                            }
                        } else {
                            f3 = 16.0f;
                        }
                        z = false;
                        int M52 = M(ca7Var);
                        W = W();
                        f4 = 8.0f;
                        int i82 = this.S + this.O;
                        if (W) {
                        }
                        this.K1 = 0;
                        if (this.j1 == null) {
                        }
                        km1 km1Var22 = this.s1;
                        if (km1Var22 != null) {
                        }
                        if (this.s1 != null) {
                        }
                        if (this.l1 != null) {
                        }
                        int M82 = this.K1 - am.M(z ? 14.0f : 0.0f);
                        this.K1 = M82;
                        i3 += M82;
                        int M92 = am.M(14.0f) + this.O + i3;
                        staticLayout = this.x1;
                        RectF rectF2 = this.o0;
                        if (staticLayout == null) {
                        }
                        measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
                        j3b j3bVar2 = this.V1;
                        j3bVar2.a.set(rectF2);
                        j3bVar2.b.set(rectF2);
                        if (this.W1 != measuredWidth) {
                        }
                        if (W()) {
                        }
                        rectF2.inset(am.M(5.0f), am.M(1.0f));
                    }
                    f4 = 8.0f;
                    f5 = 24.0f;
                }
                if (this.P0 != null && !tc9Var.p) {
                    int M15 = am.M(f4) + tc9Var.m;
                    tc9Var.n = M15;
                    i3 += M15;
                }
                if (V()) {
                    i3 = gp9.w(f5, this.Q, i3);
                }
                if (ca7Var == null && W()) {
                    setMeasuredDimension(max, this.l0 + r9);
                } else {
                    setMeasuredDimension(max, am.M(14.0f) + this.l0 + this.O + i3);
                }
                tc9Var.c = (getMeasuredHeight() - getPaddingTop()) - tc9Var.n;
            }
            i3 = M4 + i5;
            f2 = 140.0f;
            R = R();
            tc9Var = this.E0;
            if (R) {
            }
            if (this.P0 != null) {
                int M152 = am.M(f4) + tc9Var.m;
                tc9Var.n = M152;
                i3 += M152;
            }
            if (V()) {
            }
            if (ca7Var == null) {
            }
            setMeasuredDimension(max, am.M(14.0f) + this.l0 + this.O + i3);
            tc9Var.c = (getMeasuredHeight() - getPaddingTop()) - tc9Var.n;
        }
        f = 30.0f;
        f2 = 140.0f;
        i3 = 0;
        R = R();
        tc9Var = this.E0;
        if (R) {
        }
        if (this.P0 != null) {
        }
        if (V()) {
        }
        if (ca7Var == null) {
        }
        setMeasuredDimension(max, am.M(14.0f) + this.l0 + this.O + i3);
        tc9Var.c = (getMeasuredHeight() - getPaddingTop()) - tc9Var.n;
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
        lt5 lt5Var;
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        km1 km1Var;
        pc7 pc7Var;
        hk hkVar;
        km1 km1Var2;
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
        mm1 mm1Var;
        boolean z8;
        fm1 fm1Var;
        ca7 ca7Var = this.P0;
        float x = motionEvent.getX() - (this.j0 / 2.0f);
        this.y0 = x;
        float y = motionEvent.getY() + getPaddingTop();
        this.z0 = y;
        boolean z9 = true;
        if (ca7Var == null) {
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
        k6c k6cVar = this.n0;
        if (k6cVar == null || !k6cVar.d(motionEvent, false)) {
            enb enbVar = this.O0;
            if (enbVar != null) {
                e61 e61Var = enbVar.m;
                boolean contains = enbVar.k.contains(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0) {
                    e61Var.c(contains);
                } else if (motionEvent.getAction() != 2) {
                    if (motionEvent.getAction() == 1) {
                        if (e61Var.i) {
                            enbVar.b();
                        }
                        e61Var.c(false);
                    } else if (motionEvent.getAction() == 3) {
                        e61Var.c(false);
                    }
                }
            }
            if (!R() || !this.H0.e(this.F0, this.G0, motionEvent)) {
                if (S()) {
                    kxc kxcVar = this.I0;
                    float f = (this.j0 / 2.0f) + this.K0;
                    float paddingTop = this.L0 + getPaddingTop();
                    ArrayList arrayList = kxcVar.c;
                    e61 e61Var2 = kxcVar.Y;
                    float x3 = motionEvent.getX() - f;
                    float y2 = motionEvent.getY() - paddingTop;
                    mm1 mm1Var2 = kxcVar.a;
                    if (motionEvent.getActionMasked() == 0) {
                        float x4 = motionEvent.getX() - f;
                        float y3 = motionEvent.getY() - paddingTop;
                        jxc jxcVar = kxcVar.m;
                        if (jxcVar != null && jxcVar.n && kxcVar.w.contains((int) x4, (int) y3)) {
                            if (!kxcVar.D && kxcVar.C <= 1.001f) {
                                kxcVar.A = kxcVar.g();
                                kxcVar.B = kxcVar.k.F * 0.14f;
                            }
                            ValueAnimator valueAnimator = kxcVar.G;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                kxcVar.G = null;
                            }
                            kxcVar.D = false;
                            kxcVar.x = motionEvent.getPointerId(0);
                            kxcVar.y = motionEvent.getX();
                            kxcVar.z = motionEvent.getY();
                            kxcVar.r0 = false;
                            e61Var2.c(false);
                            if (mm1Var2.getParent() != null) {
                                mm1Var2.getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            kxcVar.a(3.0f);
                            if (z9) {
                                if (this.I0.x != -1) {
                                    n();
                                    return true;
                                }
                                if (motionEvent.getAction() == 0) {
                                    this.A0 = motionEvent.getX();
                                    this.B0 = motionEvent.getY();
                                    u();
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
                        float M = am.M(4.0f);
                        boolean z10 = x3 < M && x3 <= ((float) am.M(206.0f)) - M && y2 >= M && y2 <= ((float) am.M(140.0f)) - M;
                        if (kxcVar.q0 != null) {
                            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = kxcVar.l0;
                            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !kxcVar.m0) {
                                float M2 = x3 - ((am.M(206.0f) - kxcVar.q0.j()) / 2.0f);
                                float M3 = y2 - am.M(143.0f);
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    mm1Var = mm1Var2;
                                    if (((qxa) obj).getBounds().contains((int) M2, (int) M3)) {
                                        z8 = true;
                                        break;
                                    }
                                    mm1Var2 = mm1Var;
                                }
                            }
                        }
                        mm1Var = mm1Var2;
                        z8 = false;
                        boolean z11 = !z10 || z8;
                        if (motionEvent.getAction() != 0) {
                            kxcVar.r0 = z11;
                            e61Var2.c(z11);
                        } else if (motionEvent.getAction() == 2) {
                            if (kxcVar.r0) {
                                e61Var2.c(z11);
                            }
                        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                            z9 = kxcVar.r0;
                            boolean z12 = motionEvent.getAction() == 1 && z9 && z11;
                            kxcVar.r0 = false;
                            e61Var2.c(false);
                            if (z12 && z8) {
                                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = kxcVar.l0;
                                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                                    kxcVar.m0 = true;
                                    ysb ysbVar = kxcVar.q0;
                                    ysbVar.p(ay3.m(tL_messageActionGramTransfer2.comment, ysbVar.a.getFontMetricsInt(), false, null, 0));
                                    kxcVar.d.addAll(arrayList);
                                    arrayList.clear();
                                    mm1Var.requestLayout();
                                    mm1Var.invalidate();
                                    if (z9) {
                                    }
                                }
                            }
                            if (z12 && (fm1Var = kxcVar.s0) != null) {
                                fm1Var.run();
                            }
                            if (z9) {
                            }
                        }
                        z9 = kxcVar.r0;
                        if (z9) {
                        }
                    } else {
                        if (kxcVar.x != -1) {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 1) {
                                if (actionMasked == 2) {
                                    int findPointerIndex = motionEvent.findPointerIndex(kxcVar.x);
                                    if (findPointerIndex < 0) {
                                        kxcVar.j();
                                    } else {
                                        float f2 = 0.013962634f / am.p;
                                        kxcVar.A = ah4.A(motionEvent.getX(findPointerIndex), kxcVar.y, f2, kxcVar.A);
                                        kxcVar.B = ah4.A(motionEvent.getY(findPointerIndex), kxcVar.z, f2, kxcVar.B);
                                        kxcVar.y = motionEvent.getX(findPointerIndex);
                                        kxcVar.z = motionEvent.getY(findPointerIndex);
                                        mm1Var2.invalidate();
                                    }
                                } else if (actionMasked != 3) {
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == kxcVar.x) {
                                        int i3 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                                        kxcVar.x = motionEvent.getPointerId(i3);
                                        kxcVar.y = motionEvent.getX(i3);
                                        kxcVar.z = motionEvent.getY(i3);
                                    }
                                }
                                if (z9) {
                                }
                            }
                            kxcVar.j();
                            if (z9) {
                            }
                        }
                        float M4 = am.M(4.0f);
                        if (x3 < M4) {
                        }
                        if (kxcVar.q0 != null) {
                        }
                        mm1Var = mm1Var2;
                        z8 = false;
                        if (z10) {
                        }
                        if (motionEvent.getAction() != 0) {
                        }
                        z9 = kxcVar.r0;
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
                    e61 e61Var3 = this.h;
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
                                e61Var3.c(false);
                                if (this.f1 != null && ca7Var.C != null && (message2 = ca7Var.k) != null && j1c.g(message2.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                                    this.f1.A(this, this.P0.O1());
                                } else if (this.o1 && !this.n1 && (km1Var2 = this.s1) != null) {
                                    int height = km1Var2.d.getHeight() - this.p1;
                                    this.n1 = true;
                                    jm1 jm1Var = this.f1;
                                    if (jm1Var != null) {
                                        jm1Var.h(this);
                                        if (getParent() instanceof ye9) {
                                            ((ye9) getParent()).A0(0, am.M(24.0f) + height, null);
                                            return true;
                                        }
                                    }
                                } else if (this.O0 != null && this.M1.contains(motionEvent.getX(), motionEvent.getY())) {
                                    this.O0.b();
                                    return true;
                                }
                            } else if (action2 == 2) {
                                km1 km1Var3 = this.s1;
                                if (km1Var3 == null || !this.o1) {
                                    this.E = false;
                                } else {
                                    RectF rectF2 = am.P;
                                    float f3 = km1Var3.a;
                                    rectF2.set(f3, km1Var3.b, km1Var3.d.getWidth() + f3, this.s1.b + r8.d.getHeight());
                                    if (!rectF2.contains(x, y)) {
                                        this.E = false;
                                    }
                                }
                                z = true;
                                z2 = z;
                            } else if (action2 == 3) {
                                this.E = false;
                                e61Var3.c(false);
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
                                    e61Var3.c(false);
                                    if (this.b2 != null) {
                                        playSoundEffect(0);
                                        jm1 jm1Var2 = this.f1;
                                        e v = jm1Var2 != null ? jm1Var2.v() : LaunchActivity.S();
                                        if (v != null && this.b2 != null && this.P0 != null) {
                                            final m41 b0 = m41.b0(v);
                                            if (this.b2.buyer) {
                                                final Context context = getContext();
                                                int f1 = this.P0.f1();
                                                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.b2;
                                                HashMap hashMap = b08.a;
                                                final long j = tL_messageActionStarGiftOnchainOffer2.offer_id;
                                                if (b08.b(j)) {
                                                    TL_stars.cancelStarGiftOnchainOffer cancelstargiftonchainoffer = new TL_stars.cancelStarGiftOnchainOffer();
                                                    cancelstargiftonchainoffer.offer_msg_id = f1;
                                                    final int i5 = this.H;
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                                    sc scVar = new sc((byte) 0);
                                                    final ewb ewbVar = this.g1;
                                                    connectionsManager.sendRequestTyped(cancelstargiftonchainoffer, scVar, new qkc() { // from class: zz7
                                                        @Override // qkc
                                                        public final void a(Object obj2, Object obj3) {
                                                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                                            long j2 = j;
                                                            Context context2 = context;
                                                            int i6 = i5;
                                                            ewb ewbVar2 = ewbVar;
                                                            m41 m41Var = b0;
                                                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                                                b08.g(j2);
                                                                q08.w(context2, i6, ewbVar2, m41Var, tL_error, null);
                                                                return;
                                                            }
                                                            e85 p = b08.p(context2, ewbVar2, m41Var, i6, tL_payments_starGiftOnchainOfferTx);
                                                            if (p == null) {
                                                                b08.g(j2);
                                                                return;
                                                            }
                                                            wx7 wx7Var = new wx7(context2, i6, tL_messageActionStarGiftOnchainOffer2, tL_payments_starGiftOnchainOfferTx, p, ewbVar2, m41Var);
                                                            int i7 = sz7.u2;
                                                            boolean[] zArr = new boolean[1];
                                                            fi7 fi7Var = new fi7(zArr, new Runnable[]{c.D(i6).k(p, new p((Object) zArr, (Object) fi7Var, (Object) wx7Var, (byte) 23))}, wx7Var, (byte) 21);
                                                            am.g3(fi7Var, 5000L);
                                                        }
                                                    });
                                                }
                                            } else {
                                                final Context context2 = getContext();
                                                final int f12 = this.P0.f1();
                                                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.b2;
                                                HashMap hashMap2 = b08.a;
                                                final long j2 = tL_messageActionStarGiftOnchainOffer3.offer_id;
                                                final int i6 = this.H;
                                                if (b08.k(i6, j2)) {
                                                    b08.r(b0);
                                                } else if (b08.b(j2)) {
                                                    TL_stars.acceptStarGiftOnchainOffer acceptstargiftonchainoffer = new TL_stars.acceptStarGiftOnchainOffer();
                                                    acceptstargiftonchainoffer.offer_msg_id = f12;
                                                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i6);
                                                    sc scVar2 = new sc((byte) 0);
                                                    final ewb ewbVar2 = this.g1;
                                                    connectionsManager2.sendRequestTyped(acceptstargiftonchainoffer, scVar2, new qkc() { // from class: yz7
                                                        @Override // qkc
                                                        public final void a(Object obj2, Object obj3) {
                                                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                                            long j3 = j2;
                                                            Context context3 = context2;
                                                            ewb ewbVar3 = ewbVar2;
                                                            int i7 = i6;
                                                            m41 m41Var = b0;
                                                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                                                b08.g(j3);
                                                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                                                    q08.w(context3, i7, ewbVar3, m41Var, tL_error, null);
                                                                    return;
                                                                } else {
                                                                    q08.u(context3, ewbVar3, jh6.M0(2131749490, null), null);
                                                                    return;
                                                                }
                                                            }
                                                            e85 p = b08.p(context3, ewbVar3, m41Var, i7, tL_payments_starGiftOnchainOfferTx);
                                                            if (p == null) {
                                                                b08.g(j3);
                                                                return;
                                                            }
                                                            TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                                                            if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                                                try {
                                                                    e85 b2 = e85.b(tL_payments_starGiftOnchainOfferTxMessage);
                                                                    List list = b2.g;
                                                                    if (list == null) {
                                                                        list = Collections.singletonList(b2);
                                                                    }
                                                                    Iterator it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            break;
                                                                        } else if (((e85) it.next()).e != 3) {
                                                                            b2 = null;
                                                                            break;
                                                                        }
                                                                    }
                                                                    p.f = b2;
                                                                } catch (Exception e) {
                                                                    lf4.g(e, true);
                                                                }
                                                            }
                                                            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer4 = tL_messageActionStarGiftOnchainOffer3;
                                                            TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer4.gift;
                                                            String j4 = starGift2 != null ? q08.j(starGift2) : "";
                                                            sz7 sz7Var = new sz7(context3, i7, tL_messageActionStarGiftOnchainOffer4.gift, ewbVar3);
                                                            sz7Var.b1(am.V2(jh6.a0(null, null, 2131749506, j4, q08.n(tL_messageActionStarGiftOnchainOffer4.amount))), jh6.M0(2131749505, null));
                                                            String M0 = jh6.M0(2131749472, null);
                                                            SpannableStringBuilder o = q08.o(tL_messageActionStarGiftOnchainOffer4.amount);
                                                            qrb qrbVar = sz7Var.U1;
                                                            qrbVar.g(M0, o, null, null);
                                                            q08.c(sz7Var, tL_messageActionStarGiftOnchainOffer4.amount, tL_messageActionStarGiftOnchainOffer4.fee_bps, ewbVar3);
                                                            TL_stars.StarGift starGift3 = tL_messageActionStarGiftOnchainOffer4.gift;
                                                            if (starGift3 != null) {
                                                                q08.b(sz7Var, starGift3);
                                                                if (tL_messageActionStarGiftOnchainOffer4.gift.availability_total > 0) {
                                                                    qrbVar.g(jh6.M0(2131750255, null), jh6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer4.gift.availability_issued).concat(jh6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer4.gift.availability_total)), null, null);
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
                                                            b08.j(j5, Long.MAX_VALUE);
                                                            sz7Var.setOnDismissListener(new vz7(zArr, j5, (byte) 1));
                                                            sz7Var.q2.setVisibility(0);
                                                            String M02 = jh6.M0(2131749542, null);
                                                            r01 r01Var = new r01(context3, i7, f12, tL_messageActionStarGiftOnchainOffer4, ewbVar3, sz7Var);
                                                            l61 l61Var = sz7Var.X1;
                                                            l61Var.i(M02, false, true);
                                                            l61Var.setOnClickListener(new gx5(sz7Var, r01Var, (byte) 16));
                                                            int i8 = tL_messageActionStarGiftOnchainOffer4.expires_at - 10;
                                                            km6 km6Var = new km6((byte) 10);
                                                            sz7Var.i2 = i8;
                                                            sz7Var.j2 = km6Var;
                                                            sz7Var.W0();
                                                            sz7Var.Y0(jh6.M0(2131749509, null));
                                                            sz7Var.l2 = 2131749552;
                                                            sz7Var.Z0(p);
                                                            String str = j4;
                                                            sz7Var.X0(new gd7((Object) zArr, j5, i7, (Object) str, (byte) 15), new zu0(str, j5, i7, tL_messageActionStarGiftOnchainOffer4), new tz7(context3, i7, ewbVar3, sz7Var, (byte) 0));
                                                            sz7Var.show();
                                                        }
                                                    });
                                                }
                                            }
                                        }
                                        invalidate();
                                    } else if (this.f1 != null) {
                                        int i7 = ca7Var.D;
                                        if (i7 == 37) {
                                            playSoundEffect(0);
                                            e S = LaunchActivity.S();
                                            if (S != null) {
                                                new wq2(S, ((TLRPC.TL_messageActionChangeCommunity) ca7Var.k.action).community_id, null, null).show();
                                            }
                                        } else if (i7 == 31) {
                                            playSoundEffect(0);
                                            e0();
                                        } else if (i7 == 25) {
                                            playSoundEffect(0);
                                            if (this.f1 != null) {
                                                am.f3(new ek1(this, (TLRPC.TL_messageActionGiftCode) this.P0.k.action, (byte) 2));
                                            }
                                        } else if (i7 == 18) {
                                            playSoundEffect(0);
                                            d0();
                                        } else if (i7 == 30) {
                                            playSoundEffect(0);
                                            e0();
                                        } else {
                                            TLRPC.Message message4 = ca7Var.k;
                                            if (message4 != null) {
                                                TLRPC.MessageAction messageAction = message4.action;
                                                if ((messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) && ((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).balance_too_low) {
                                                    playSoundEffect(0);
                                                    TLRPC.Message message5 = this.P0.k;
                                                    if (message5 != null) {
                                                        TLRPC.SuggestedPost suggestedPost = message5.suggested_post;
                                                        if (suggestedPost != null) {
                                                            pc7Var = pc7.b(suggestedPost);
                                                        } else {
                                                            TLRPC.MessageAction messageAction2 = message5.action;
                                                            if (messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                                                                pc7Var = new pc7(hk.m(((TLRPC.TL_messageActionSuggestedPostApproval) messageAction2).price), r1.schedule_date);
                                                            }
                                                        }
                                                        hkVar = pc7Var.a;
                                                        if (hkVar != null && hkVar.a == ik.a) {
                                                            new i7b(getContext(), this.g1, pc7Var.a.a(), 13, zr4.i(i4, ca7.B0(this.P0.k)), null, ca7.B0(this.P0.k)).show();
                                                        }
                                                    }
                                                    pc7Var = null;
                                                    hkVar = pc7Var.a;
                                                    if (hkVar != null) {
                                                        new i7b(getContext(), this.g1, pc7Var.a.a(), 13, zr4.i(i4, ca7.B0(this.P0.k)), null, ca7.B0(this.P0.k)).show();
                                                    }
                                                }
                                            }
                                            if (((lt5) li7.s1(i4).p4.get(ca7Var.k.local_id)) == null) {
                                                boolean z13 = this.y1;
                                                jm1 jm1Var3 = this.f1;
                                                if (z13) {
                                                    jm1Var3.m(this);
                                                } else {
                                                    jm1Var3.I(this);
                                                }
                                            }
                                        }
                                    }
                                } else if (action3 != 2) {
                                    if (action3 == 3) {
                                        this.W = false;
                                        this.a0 = false;
                                        view.setPressed(false);
                                        e61Var3.c(false);
                                    }
                                } else if (!U(ca7Var) || (!rectF.contains(x, y) && !this.M1.contains(x, y))) {
                                    this.a0 = false;
                                    view.setPressed(false);
                                    e61Var3.c(false);
                                }
                            } else if (this.W) {
                                int action4 = motionEvent.getAction();
                                if (action4 == 1) {
                                    this.W = false;
                                    if (!this.o1 || this.n1 || (km1Var = this.s1) == null) {
                                        int i8 = ca7Var.D;
                                        if (i8 == 31) {
                                            e0();
                                        } else if (i8 == 25) {
                                            if (this.f1 != null) {
                                                am.f3(new ek1(this, (TLRPC.TL_messageActionGiftCode) this.P0.k.action, (byte) 2));
                                            }
                                        } else if (i8 == 18) {
                                            d0();
                                        } else if (i8 == 30) {
                                            e0();
                                        } else if (i8 == 33) {
                                            ca7 ca7Var2 = this.P0;
                                            if (ca7Var2 != null && (message = ca7Var2.k) != null) {
                                                TLRPC.MessageAction messageAction3 = message.action;
                                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                                                    starGift = ((TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction3).gift;
                                                } else if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                                    starGift = ((TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction3).gift;
                                                }
                                                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.slug)) {
                                                    playSoundEffect(0);
                                                    d3b d3bVar = new d3b(getContext(), this.H, 0L, this.g1, null);
                                                    d3bVar.j2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                                                    d3bVar.show();
                                                }
                                            }
                                        } else if (this.f1 != null) {
                                            if (i8 != 21 || (lt5Var = (lt5) li7.s1(i4).p4.get(ca7Var.k.local_id)) == null) {
                                                this.f1.m(this);
                                                playSoundEffect(0);
                                            } else {
                                                lt5Var.a();
                                            }
                                        }
                                    } else {
                                        int height2 = km1Var.d.getHeight() - this.p1;
                                        this.n1 = true;
                                        jm1 jm1Var4 = this.f1;
                                        if (jm1Var4 != null) {
                                            jm1Var4.h(this);
                                            if (getParent() instanceof ye9) {
                                                ((ye9) getParent()).A0(0, am.M(16.0f) + height2, null);
                                                return true;
                                            }
                                        }
                                    }
                                } else if (action4 != 2) {
                                    if (action4 == 3) {
                                        this.W = false;
                                    }
                                } else if (W()) {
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
                        if ((ca7Var.D == 11 || U(ca7Var)) && imageReceiver.H(x, y)) {
                            this.W = true;
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (ca7Var.D == 33 && this.M1.contains(x, y) && (this.x1 == null || !rectF.contains(x, y))) {
                            this.W = true;
                            z5 = true;
                        }
                        if (this.J1.i.q == 4 && (((i = ca7Var.D) == 21 || i == 22) && this.M1.contains(x, y))) {
                            this.W = true;
                            z5 = true;
                        }
                        km1 km1Var4 = this.s1;
                        if (km1Var4 == null || !this.o1) {
                            z6 = z5;
                            b = 4;
                        } else {
                            RectF rectF3 = am.P;
                            float f4 = km1Var4.a;
                            b = 4;
                            z6 = z5;
                            rectF3.set(f4, km1Var4.b, km1Var4.d.getWidth() + f4, this.s1.b + r1.d.getHeight());
                            if (rectF3.contains(x, y)) {
                                this.E = true;
                                z6 = true;
                            }
                        }
                        if (!U(ca7Var) || this.x1 == null || (((tL_messageActionStarGiftOnchainOffer = this.b2) != null && this.c2 && b08.l(i4, tL_messageActionStarGiftOnchainOffer.offer_id)) || !(rectF.contains(x, y) || (this.y1 && this.M1.contains(x, y))))) {
                            z7 = true;
                        } else {
                            z7 = true;
                            this.a0 = true;
                            view.setPressed(true);
                            e61Var3.c(true);
                            z6 = true;
                        }
                        if (!z6 && V()) {
                            this.E = z7;
                            z6 = true;
                        }
                        if (!z6) {
                            ca7 ca7Var3 = this.P0;
                            if (j1c.g((ca7Var3 == null || (message3 = ca7Var3.k) == null) ? null : message3.action, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                                this.E = true;
                                z6 = true;
                            }
                        }
                        if (z6) {
                            u();
                        }
                        z2 = z6;
                    } else {
                        b = 4;
                        z2 = false;
                    }
                    if (!z2 && (motionEvent.getAction() == 0 || ((this.x != null || this.y != null) && motionEvent.getAction() == 1))) {
                        km1 km1Var5 = this.s1;
                        if (km1Var5 != null && !km1Var5.f.isEmpty() && !this.G) {
                            ArrayList arrayList2 = this.s1.f;
                            int size2 = arrayList2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = arrayList2.get(i9);
                                i9++;
                                qxa qxaVar = (qxa) obj2;
                                Rect bounds = qxaVar.getBounds();
                                km1 km1Var6 = this.s1;
                                if (bounds.contains((int) (x - km1Var6.a), (int) (y - km1Var6.b))) {
                                    this.x = null;
                                    if (motionEvent.getAction() == 0) {
                                        this.y = qxaVar;
                                        z2 = true;
                                    } else {
                                        qxa qxaVar2 = this.y;
                                        z3 = true;
                                        if (qxaVar == qxaVar2) {
                                            this.G = true;
                                            qxaVar2.q = new fm1(this, b);
                                            float sqrt = (float) Math.sqrt(Math.pow(this.s1.d.getHeight(), 2.0d) + Math.pow(this.s1.d.getWidth(), 2.0d));
                                            qxa qxaVar3 = this.y;
                                            km1 km1Var7 = this.s1;
                                            qxaVar3.j((int) (x - km1Var7.a), (int) (y - km1Var7.b), sqrt, false);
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
                                            CharSequence charSequence = ca7Var.v;
                                            if (charSequence instanceof Spannable) {
                                                URLSpan[] uRLSpanArr = (URLSpan[]) ((Spannable) charSequence).getSpans(offsetForHorizontal, offsetForHorizontal, URLSpan.class);
                                                if (uRLSpanArr.length != 0) {
                                                    if (motionEvent.getAction() == 0) {
                                                        this.x = uRLSpanArr[0];
                                                    } else {
                                                        URLSpan uRLSpan = uRLSpanArr[0];
                                                        URLSpan uRLSpan2 = this.x;
                                                        if (uRLSpan == uRLSpan2) {
                                                            c0(uRLSpan2);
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
                        z2 = w(motionEvent);
                    }
                    return !z2 ? super.onTouchEvent(motionEvent) : z2;
                }
                return true;
            }
        }
        return true;
    }

    @Override // rg0
    public final boolean p() {
        jm1 jm1Var = this.f1;
        if (jm1Var != null) {
            return jm1Var.e0(this, this.y0, this.z0);
        }
        return false;
    }

    public void setCustomText(CharSequence charSequence) {
        this.R0 = charSequence;
        if (charSequence != null) {
            k0(false);
        }
    }

    public void setDelegate(jm1 jm1Var) {
        this.f1 = jm1Var;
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

    public void setMessageObject(ca7 ca7Var) {
        h0(ca7Var, false);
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
            T();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        this.J0 = z;
        kxc kxcVar = this.I0;
        if (kxcVar != null) {
            kxcVar.n(z);
        }
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qxa) obj).invalidateSelf();
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.M0) + f);
        this.M0 = f;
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
    public final void v() {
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
        CharSequence V2;
        TL_stars.StarGift starGift2;
        String str2;
        CharSequence charSequence6;
        String q;
        TLRPC.Peer peer;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int i2;
        TLRPC.MessageMedia messageMedia;
        ca7 ca7Var = this.P0;
        int i3 = this.H;
        if (ca7Var == null) {
            charSequence = this.R0;
        } else if (S()) {
            CharSequence q2 = c.D(i3).q(((TLRPC.TL_messageActionGramTransfer) ca7Var.k.action).amount, false);
            if (!TextUtils.isEmpty(q2)) {
                charSequence = jh6.V(null, null, 2131742465, an.cloneSpans(ca7Var.v), q2);
                if (charSequence == null) {
                    TLRPC.Message message2 = ca7Var.k;
                    if (message2 == null || (messageMedia = message2.media) == null || messageMedia.ttl_seconds == 0) {
                        charSequence = an.cloneSpans(ca7Var.v);
                    } else if (messageMedia.photo != null) {
                        charSequence = jh6.M0(2131753932, null);
                    } else {
                        TLRPC.Document document = messageMedia.document;
                        charSequence = ((document instanceof TLRPC.TL_documentEmpty) || ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && document == null)) ? messageMedia.voice ? jh6.M0(2131753914, null) : messageMedia.round ? jh6.M0(2131753925, null) : jh6.M0(2131753917, null) : an.cloneSpans(ca7Var.v);
                    }
                }
            }
            charSequence = null;
            if (charSequence == null) {
            }
        } else {
            if (ca7Var.h3()) {
                charSequence = ca7Var.k.media.user_id != djc.h(i3).e() ? cfb.e(new Object[0], 2131750832, true) : cfb.e(new Object[]{li7.s1(i3).X1(Long.valueOf(ca7.B0(ca7Var.k))).first_name}, 2131750831, true);
            } else {
                jm1 jm1Var = this.f1;
                if (jm1Var != null && jm1Var.c() == 0 && ca7.E4(ca7Var)) {
                    charSequence = zr4.c(li7.s1(i3).j4.f(-ca7.B0(ca7Var.k), ca7.c2(i3, ca7Var.k, true, false)), ca7Var);
                }
                charSequence = null;
            }
            if (charSequence == null) {
            }
        }
        ca7 ca7Var2 = this.P0;
        if (ca7Var2 != null && ca7Var2.j2) {
            charSequence = "";
        }
        if (ca7Var2 != null && (message = ca7Var2.k) != null && (messageAction = message.action) != null) {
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
                spannableStringBuilder2.setSpan(new wo2(i2, 0), 0, 1, 33);
                charSequence = spannableStringBuilder2;
            }
        }
        B(this.V, charSequence);
        if (this.O0 != null) {
            this.M = null;
            this.O = 0;
            this.P = null;
            this.Q = 0;
            this.S = 0;
        }
        if (ca7Var != null) {
            TLRPC.Message message3 = ca7Var.k;
            if (message3 != null) {
                TLRPC.MessageAction messageAction2 = message3.action;
                if ((messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) && ((TLRPC.TL_messageActionSuggestedPostApproval) messageAction2).balance_too_low) {
                    A(null, null, charSequence, false, !ve2.z(i3, 24, ca7.B0(message3)) ? jh6.M0(2131744727, null) : null, 11, null, this.i1, false);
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
                    A(null, null, charSequence7, false, null, 11, null, this.i1, false);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                }
            }
            int i4 = ca7Var.D;
            if (i4 == 11) {
                float M = am.M(19.0f) + this.O;
                float f = am.u;
                this.I.i0((this.V - am.u) / 2.0f, M, f, f);
            } else if (i4 == 25) {
                z();
            } else {
                long j3 = 0;
                TextPaint textPaint = this.F1;
                if (i4 == 30) {
                    TLRPC.User X1 = li7.s1(i3).X1(Long.valueOf(ca7.B0(this.P0.k)));
                    TLRPC.MessageAction messageAction4 = ca7Var.k.action;
                    if (messageAction4 instanceof TLRPC.TL_messageActionGiftStars) {
                        A(jh6.H(',', "ActionGiftStarsTitle", (int) ((TLRPC.TL_messageActionGiftStars) messageAction4).stars), null, am.V2(this.P0.P3() ? jh6.a0(null, null, 2131754624, rjc.l(X1)) : jh6.M0(2131754623, null)), false, jh6.M0(2131754619, null), 11, null, this.i1, true);
                    } else if ((messageAction4 instanceof TLRPC.TL_messageActionStarGiftUnique) && ((TLRPC.TL_messageActionStarGiftUnique) messageAction4).refunded) {
                        long e = djc.h(i3).e();
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) ca7Var.k.action;
                        if (ca7Var.P3() != (!tL_messageActionStarGiftUnique.upgrade)) {
                            e = ca7.B0(ca7Var.k);
                        }
                        TLRPC.User X12 = li7.s1(i3).X1(Long.valueOf(e));
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) jh6.M0(tL_messageActionStarGiftUnique.prepaid_upgrade ? 2131750383 : 2131750392, null)).append((CharSequence) " ");
                        if (X12 != null && X12.photo != null) {
                            spannableStringBuilder3.append((CharSequence) "a ");
                            od0 od0Var = new od0(18.0f, i3, this);
                            od0Var.e(X12);
                            spannableStringBuilder3.setSpan(od0Var, spannableStringBuilder3.length() - 2, spannableStringBuilder3.length() - 1, 33);
                        }
                        spannableStringBuilder3.append((CharSequence) rjc.l(X12));
                        A(spannableStringBuilder3, null, jh6.M0(2131750384, null), false, jh6.M0(2131754619, null), 12, jh6.M0(2131749835, null), this.i1, true);
                    } else if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction4;
                        long j4 = tL_messageActionStarGift.convert_stars;
                        long e2 = djc.h(i3).e();
                        TLRPC.Peer peer2 = tL_messageActionStarGift.peer;
                        boolean z4 = peer2 != null && (!tL_messageActionStarGift.prepaid_upgrade || (peer2 instanceof TLRPC.TL_peerChannel));
                        boolean z5 = ca7.B0(ca7Var.k) == e2 && !z4;
                        long a1 = ca7Var.a1();
                        if (!tL_messageActionStarGift.prepaid_upgrade && (peer = tL_messageActionStarGift.from_id) != null) {
                            a1 = fi3.n(peer);
                        }
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        TLObject b2 = li7.s1(i3).b2(a1);
                        long n = fi3.n(tL_messageActionStarGift.to_id);
                        TLObject b22 = li7.s1(i3).b2(n);
                        if (!tL_messageActionStarGift.can_upgrade || tL_messageActionStarGift.converted) {
                            z2 = z4;
                            j = n;
                        } else {
                            z2 = z4;
                            j = n;
                            if (tL_messageActionStarGift.upgrade_stars > 0 && !tL_messageActionStarGift.upgraded) {
                                z3 = true;
                                if (j == 0 && tL_messageActionStarGift.auction_acquired && b22 != null) {
                                    spannableStringBuilder4.append((CharSequence) jh6.M0(2131750389, null)).append((CharSequence) " ");
                                    if (!(b22 instanceof TLRPC.User) ? !(!(b22 instanceof TLRPC.Chat) || ((TLRPC.Chat) b22).photo == null) : ((TLRPC.User) b22).photo != null) {
                                        spannableStringBuilder4.append((CharSequence) "a ");
                                        od0 od0Var2 = new od0(18.0f, i3, this);
                                        zc0 zc0Var = od0Var2.c;
                                        zc0Var.o(b22);
                                        od0Var2.b.U(b22, zc0Var, null);
                                        spannableStringBuilder4.setSpan(od0Var2, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                                    }
                                    spannableStringBuilder = spannableStringBuilder4;
                                    spannableStringBuilder.append((CharSequence) fi3.t(b22));
                                    j2 = j4;
                                } else {
                                    spannableStringBuilder = spannableStringBuilder4;
                                    if (z5) {
                                        j2 = j4;
                                        spannableStringBuilder.append((CharSequence) jh6.M0(tL_messageActionStarGift.prepaid_upgrade ? 2131750383 : 2131750392, null)).append((CharSequence) " ");
                                        if (!(b2 instanceof TLRPC.User) ? !(!(b2 instanceof TLRPC.Chat) || ((TLRPC.Chat) b2).photo == null) : ((TLRPC.User) b2).photo != null) {
                                            spannableStringBuilder.append((CharSequence) "a ");
                                            od0 od0Var3 = new od0(18.0f, i3, this);
                                            zc0 zc0Var2 = od0Var3.c;
                                            zc0Var2.o(b2);
                                            od0Var3.b.U(b2, zc0Var2, null);
                                            spannableStringBuilder.setSpan(od0Var3, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 33);
                                        }
                                        spannableStringBuilder.append((CharSequence) fi3.t(b2));
                                    } else if (tL_messageActionStarGift.gift_num <= 0 || (starGift = tL_messageActionStarGift.gift) == null || (str = starGift.title) == null) {
                                        j2 = j4;
                                        spannableStringBuilder.append((CharSequence) jh6.M0(2131750394, null));
                                    } else {
                                        j2 = j4;
                                        spannableStringBuilder.append((CharSequence) str).append((CharSequence) " #").append((CharSequence) jh6.E(tL_messageActionStarGift.gift_num, ','));
                                    }
                                }
                                boolean z6 = !((ca7Var.P3() || z5) && tL_messageActionStarGift.converted) && tL_messageActionStarGift.convert_stars > 0 && ((int) li7.s1(i3).n4.F3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i3).getCurrentTime() - ca7Var.k.date) > 0 && !tL_messageActionStarGift.refunded;
                                if (tL_messageActionStarGift.refunded) {
                                    TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGift.message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(tL_messageActionStarGift.message.text);
                                        textPaint.setTextSize(am.M(13.0f));
                                        ca7.a(spannableStringBuilder5, tL_messageActionStarGift.message.entities, false, true, true);
                                        V2 = ca7.B5(textPaint.getFontMetricsInt(), ay3.m(spannableStringBuilder5, textPaint.getFontMetricsInt(), false, null, 0), tL_messageActionStarGift.message.entities);
                                    } else if (tL_messageActionStarGift.auction_acquired) {
                                        V2 = jh6.Z(2131750375, jh6.E(tL_messageActionStarGift.gift.stars + tL_messageActionStarGift.upgrade_stars, ','));
                                    } else if (!z2) {
                                        long j5 = j2;
                                        if (z5) {
                                            V2 = (!tL_messageActionStarGift.converted || j5 <= 0) ? tL_messageActionStarGift.can_upgrade ? am.V2(jh6.L0(2131750397)) : am.V2(jh6.L0(2131750398)) : jh6.I((int) j5, "Gift2ActionConvertedInfo");
                                        } else if (z3) {
                                            V2 = am.V2(ca7Var.P3() ? jh6.Z(2131750385, rjc.l(X1)) : jh6.L0(2131750386));
                                        } else {
                                            V2 = ca7Var.P3() ? (!z6 || j5 <= 0) ? tL_messageActionStarGift.can_upgrade ? am.V2(jh6.Z(2131750406, rjc.l(X1))) : am.V2(jh6.Z(2131750407, rjc.l(X1))) : am.V2(jh6.J((int) j5, "Gift2ActionOutInfo", rjc.l(X1))) : tL_messageActionStarGift.converted ? jh6.I((int) j5, "Gift2ActionConvertedInfo") : tL_messageActionStarGift.saved ? !z6 ? jh6.L0(2131750421) : jh6.L0(2131750400) : !z6 ? jh6.L0(2131750422) : am.V2(jh6.I((int) j5, "Gift2ActionInfo"));
                                        }
                                    } else if (tL_messageActionStarGift.converted) {
                                        V2 = jh6.I((int) j2, "Gift2ActionConvertedInfo");
                                    } else {
                                        long j6 = j2;
                                        V2 = (!z6 || j6 <= 0) ? am.V2(jh6.L0(2131750413)) : am.V2(jh6.I((int) j6, "Gift2ActionInfoChannel"));
                                    }
                                } else {
                                    V2 = jh6.L0(2131750420);
                                }
                                CharSequence charSequence8 = V2;
                                starGift2 = tL_messageActionStarGift.gift;
                                if (starGift2 == null && starGift2.limited) {
                                    int i5 = starGift2.availability_total;
                                    str2 = jh6.Z(2131750088, i5 > 1500 ? am.p0(i5, 0) : Integer.valueOf(i5));
                                } else {
                                    str2 = null;
                                }
                                CharSequence L03 = jh6.L0(2131754619);
                                if (ca7Var.P3()) {
                                    charSequence6 = L03;
                                    if (!tL_messageActionStarGift.forceIn) {
                                    }
                                }
                                charSequence6 = L03;
                                charSequence6 = L03;
                                if (!ca7Var.P3() && z3) {
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
                                    spannableStringBuilder6.append("^  ");
                                    wo2 wo2Var = new wo2(org.telegram.messenger.beta.R.drawable.gift_unpack);
                                    wo2Var.I = 0.8f;
                                    wo2Var.J = 0.8f;
                                    spannableStringBuilder6.setSpan(wo2Var, 0, 1, 33);
                                    spannableStringBuilder6.append(jh6.L0(2131749826));
                                    charSequence6 = spannableStringBuilder6;
                                }
                                TL_stars.StarGift starGift3 = tL_messageActionStarGift.gift;
                                A(spannableStringBuilder, (starGift3 != null || starGift3.released_by == null || (q = fi3.q(li7.s1(i3).b2(fi3.n(tL_messageActionStarGift.gift.released_by)))) == null) ? null : d3b.g2(jh6.Z(2131750402, "@".concat(q))), charSequence8, false, charSequence6, 11, str2, this.i1, true);
                            }
                        }
                        z3 = false;
                        if (j == 0) {
                        }
                        spannableStringBuilder = spannableStringBuilder4;
                        if (z5) {
                        }
                        if (ca7Var.P3()) {
                        }
                        if (tL_messageActionStarGift.refunded) {
                        }
                        CharSequence charSequence82 = V2;
                        starGift2 = tL_messageActionStarGift.gift;
                        if (starGift2 == null) {
                        }
                        str2 = null;
                        CharSequence L032 = jh6.L0(2131754619);
                        if (ca7Var.P3()) {
                        }
                        charSequence6 = L032;
                        charSequence6 = L032;
                        if (!ca7Var.P3()) {
                            SpannableStringBuilder spannableStringBuilder62 = new SpannableStringBuilder();
                            spannableStringBuilder62.append("^  ");
                            wo2 wo2Var2 = new wo2(org.telegram.messenger.beta.R.drawable.gift_unpack);
                            wo2Var2.I = 0.8f;
                            wo2Var2.J = 0.8f;
                            spannableStringBuilder62.setSpan(wo2Var2, 0, 1, 33);
                            spannableStringBuilder62.append(jh6.L0(2131749826));
                            charSequence6 = spannableStringBuilder62;
                        }
                        TL_stars.StarGift starGift32 = tL_messageActionStarGift.gift;
                        A(spannableStringBuilder, (starGift32 != null || starGift32.released_by == null || (q = fi3.q(li7.s1(i3).b2(fi3.n(tL_messageActionStarGift.gift.released_by)))) == null) ? null : d3b.g2(jh6.Z(2131750402, "@".concat(q))), charSequence82, false, charSequence6, 11, str2, this.i1, true);
                    } else if (messageAction4 instanceof TLRPC.TL_messageActionGiftTon) {
                        A(jh6.L0(2131754617), null, this.P0.v, false, jh6.L0(2131754619), 11, null, this.i1, true);
                        this.M = null;
                        this.O = 0;
                        this.P = null;
                        this.Q = 0;
                        this.S = 0;
                    } else {
                        A(jh6.L0(2131754546), null, this.P0.v, false, jh6.L0(2131754619), 11, null, this.i1, true);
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
                        HashMap hashMap = b08.a;
                        this.d2 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                        boolean Z2 = Z();
                        this.e2 = Z2;
                        if (this.c2) {
                            if (Z2) {
                                L02 = jh6.L0(2131748506);
                            } else {
                                L02 = jh6.L0(tL_messageActionStarGiftOnchainOffer.buyer ? 2131749489 : 2131749515);
                            }
                            charSequence5 = L02;
                        } else {
                            charSequence5 = null;
                        }
                        A(null, null, b0(b08.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer), false, charSequence5, 11, null, this.i1, this.c2 && !tL_messageActionStarGiftOnchainOffer.buyer);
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
                            spannableStringBuilder7.append((CharSequence) am.V2(jh6.L0(2131749619)));
                        } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                            spannableStringBuilder7.append((CharSequence) am.V2(jh6.L0(2131749616)));
                        } else {
                            int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                            if (max == 0) {
                                spannableStringBuilder7.append((CharSequence) am.V2(jh6.L0(2131749618)));
                            } else {
                                int i6 = max / 60;
                                int i7 = max / 3600;
                                if (i7 > 0) {
                                    i = 0;
                                    G = jh6.G(i7, "ShortHoursAgo", new Object[0]) + " " + jh6.G(i6 % 60, "ShortMinutesAgo", new Object[0]);
                                } else {
                                    i = 0;
                                    G = jh6.G(i6, "ShortMinutesAgo", new Object[0]);
                                }
                                if (G.endsWith(".")) {
                                    G = ku2.m(1, i, G);
                                }
                                Object[] objArr = new Object[1];
                                objArr[i] = G;
                                spannableStringBuilder7.append((CharSequence) am.V2(jh6.Z(2131749617, objArr)));
                            }
                        }
                        A(null, null, spannableStringBuilder7, false, null, 11, null, this.i1, false);
                        this.M = null;
                        this.O = 0;
                        this.P = null;
                        this.Q = 0;
                        this.S = 0;
                    }
                } else if (i4 == 34) {
                    A(null, null, charSequence7, false, null, 11, null, this.i1, false);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                } else if (i4 == 35) {
                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) message3.action;
                    SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                    String t = fi3.t(li7.s1(i3).X1(Long.valueOf(ca7Var.A0())));
                    if (tL_messageActionNoForwardsRequest.new_value) {
                        spannableStringBuilder8.append(ca7Var.O3() ? jh6.L0(2131745030) : am.V2(jh6.Z(2131745033, t)));
                    } else {
                        spannableStringBuilder8.append(ca7Var.O3() ? jh6.L0(2131745019) : am.V2(jh6.Z(2131745022, t)));
                    }
                    if (tL_messageActionNoForwardsRequest.new_value) {
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) D(jh6.L0(2131745040)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) D(jh6.L0(2131745039)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) D(jh6.L0(2131745038)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) D(jh6.L0(2131745037)));
                    } else {
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) D(jh6.L0(2131745029)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) D(jh6.L0(2131745028)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) D(jh6.L0(2131745027)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) D(jh6.L0(2131745026)));
                    }
                    A(null, null, spannableStringBuilder8, false, null, 11, null, this.i1, false);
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
                    String m = xz6.m(starGift4.num, ',', sb);
                    long a12 = ca7Var.a1();
                    A(null, null, am.V2(djc.h(i3).e() == a12 ? jh6.Z(2131749344, m) : jh6.Z(2131749345, fi3.r(i3, a12), m)), false, jh6.L0(2131749346), 11, null, this.i1, true);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                } else if (i4 == 37) {
                    TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message3.action;
                    long n2 = fi3.n(message3.peer_id);
                    boolean U = ve2.U(i3, -n2);
                    boolean z7 = n2 > 0;
                    String r = fi3.r(i3, fi3.n(ca7Var.k.from_id));
                    String r2 = fi3.r(i3, -tL_messageActionChangeCommunity.community_id);
                    SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder();
                    spannableStringBuilder9.append((CharSequence) fr2.a(ca7Var, r2, r, U, z7));
                    A(null, null, spannableStringBuilder9, false, jh6.L0(2131749346), 11, null, this.i1, true);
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
                        textPaint.setTextSize(am.M(13.0f));
                        ca7.a(spannableStringBuilder10, tL_textWithEntities2.entities, false, true, true);
                        charSequence4 = ca7.B5(textPaint.getFontMetricsInt(), ay3.m(spannableStringBuilder10, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities2.entities);
                    }
                    if (charSequence4 == null) {
                        charSequence4 = jh6.L0(2131754634);
                    }
                    CharSequence charSequence9 = charSequence4;
                    ca7 ca7Var3 = this.P0;
                    CharSequence L04 = jh6.L0((ca7Var3 == null || !(ca7Var3.k.action instanceof TLRPC.TL_messageActionGiftCode) || X()) ? 2131754627 : 2131749425);
                    TLRPC.MessageAction messageAction7 = ca7Var.k.action;
                    int i8 = messageAction7.months;
                    if (i8 >= 1) {
                        A(jh6.I(i8, "ActionGiftPremiumTitle2"), null, charSequence9, true, L04, 11, null, this.i1, false);
                    } else {
                        A(jh6.I(messageAction7.days, "ActionGiftPremiumTitle2Days"), null, charSequence9, true, L04, 11, null, this.i1, false);
                    }
                } else if (i4 == 21) {
                    TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) message3.action;
                    li7 s1 = li7.s1(i3);
                    if (!ca7Var.P3()) {
                        j3 = ca7Var.A0();
                    }
                    TLRPC.User X13 = s1.X1(Long.valueOf(j3));
                    boolean z8 = tL_messageActionSuggestProfilePhoto.video || !((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
                    if (X13.id == djc.h(i3).n) {
                        TLRPC.User X14 = li7.s1(i3).X1(Long.valueOf(ca7Var.A0()));
                        Z = z8 ? jh6.Z(2131754537, X14.first_name) : jh6.Z(2131754541, X14.first_name);
                    } else {
                        String str3 = X13.first_name;
                        Z = z8 ? jh6.Z(2131754535, str3) : jh6.Z(2131754539, str3);
                    }
                    A(null, null, Z, false, (tL_messageActionSuggestProfilePhoto.video || !((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) ? jh6.L0(2131743110) : jh6.L0(2131743118), 11, null, this.i1, true);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                } else if (i4 == 22) {
                    TLRPC.User X15 = li7.s1(i3).X1(Long.valueOf(ca7Var.P3() ? 0L : ca7Var.A0()));
                    if (ca7Var.A0() < 0) {
                        charSequence3 = ca7Var.v;
                    } else if (!ca7Var.P3() && ca7Var.Y4() && ca7Var.T2()) {
                        charSequence2 = ca7Var.v;
                        L0 = jh6.L0(2131745944);
                        z = false;
                        A(null, null, charSequence2, false, L0, 11, null, this.i1, z);
                        this.M = null;
                        this.O = 0;
                        this.P = null;
                        this.Q = 0;
                        this.S = 0;
                    } else if (X15 == null || X15.id != djc.h(i3).n) {
                        charSequence2 = ca7Var.v;
                        L0 = jh6.L0(2131743109);
                        z = true;
                        A(null, null, charSequence2, false, L0, 11, null, this.i1, z);
                        this.M = null;
                        this.O = 0;
                        this.P = null;
                        this.Q = 0;
                        this.S = 0;
                    } else {
                        charSequence3 = ca7Var.v;
                    }
                    charSequence2 = charSequence3;
                    L0 = null;
                    z = true;
                    A(null, null, charSequence2, false, L0, 11, null, this.i1, z);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                } else if (ca7Var.z4()) {
                    TLRPC.User X16 = li7.s1(i3).X1(Long.valueOf(ca7Var.k.media.user_id));
                    A(null, null, X16.self ? am.V2(jh6.Z(2131744011, li7.s1(i3).X1(Long.valueOf(ca7Var.A0())).first_name)) : am.V2(jh6.Z(2131744187, X16.first_name)), false, jh6.L0(2131744188), 11, null, this.i1, true);
                    this.M = null;
                    this.O = 0;
                    this.P = null;
                    this.Q = 0;
                    this.S = 0;
                }
            }
        }
        int M2 = am.M(12.0f);
        tc9 tc9Var = this.E0;
        tc9Var.b = M2;
        tc9Var.o(this.V - am.M(24.0f), 1);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.J || drawable == this.n || super.verifyDrawable(drawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0361  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w(MotionEvent motionEvent) {
        int i;
        int i2;
        rr0 rr0Var;
        ca7 ca7Var;
        TLRPC.Message message;
        ca7 ca7Var2;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j;
        TLObject M0;
        String str;
        Context context;
        boolean z;
        SpannableStringBuilder V2;
        boolean z2;
        ArrayList arrayList = this.X1;
        if (arrayList.isEmpty()) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        float width = (getWidth() - this.i1) / 2.0f;
        float f = 4.0f;
        float M = am.M(4.0f) + am.M(4.0f) + this.S + this.O + this.e;
        float M2 = (this.i1 - am.M(4.0f)) / 2.0f;
        int action = motionEvent.getAction();
        ewb ewbVar = this.g1;
        if (action == 0) {
            this.q2 = -1;
            int i3 = 0;
            while (i3 < arrayList.size()) {
                fq0 fq0Var = (fq0) arrayList.get(i3);
                float M3 = ((am.M(f) + M2) * i3) + width;
                RectF rectF = am.P;
                rectF.set(M3, M, M3 + M2, fq0Var.f + M);
                float f2 = x;
                float f3 = y;
                if (rectF.contains(f2, f3)) {
                    this.q2 = i3;
                    T();
                    if (fq0Var.s == null) {
                        pg0 Y = jwb.Y(jwb.w0(jwb.ed, ewbVar), 6, 6);
                        fq0Var.s = Y;
                        Y.setCallback(this);
                    }
                    fq0Var.s.setHotspot(f2, f3);
                    fq0Var.s.setState(this.p2);
                    fq0Var.c(!fq0Var.m);
                    return true;
                }
                i3++;
                f = 4.0f;
            }
            return false;
        }
        byte b = 3;
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() != 3 || (i = this.q2) == -1) {
                return false;
            }
            fq0 fq0Var2 = (fq0) arrayList.get(i);
            pg0 pg0Var = fq0Var2.s;
            if (pg0Var != null) {
                pg0Var.setState(StateSet.NOTHING);
            }
            fq0Var2.c(false);
            this.q2 = -1;
            T();
            return false;
        }
        if (this.q2 == -1) {
            return false;
        }
        playSoundEffect(0);
        fq0 fq0Var3 = (fq0) arrayList.get(this.q2);
        pg0 pg0Var2 = fq0Var3.s;
        if (pg0Var2 != null) {
            pg0Var2.setState(StateSet.NOTHING);
        }
        fq0Var3.c(false);
        if (this.f1 == null || fq0Var3.m || (rr0Var = fq0Var3.j) == null) {
            i2 = -1;
        } else {
            if (getMessageObject() != null) {
                byte b2 = rr0Var.a;
                if (b2 == 5) {
                    jm1 jm1Var = this.f1;
                    e v = jm1Var != null ? jm1Var.v() : null;
                    if (v != null && this.P0 != null) {
                        ck.s0(v, jh6.M0(2131749631, null), am.V2(jh6.a0(null, null, 2131749632, fi3.s(ca7.B0(this.P0.k)))), jh6.M0(2131749633, null), true, new ek1(this, v, b));
                    }
                } else if (b2 == 6) {
                    ca7 ca7Var3 = this.P0;
                    if (ca7Var3 != null && (message3 = ca7Var3.k) != null) {
                        TLRPC.MessageAction messageAction = message3.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                            e Q = LaunchActivity.Q();
                            Context context2 = getContext();
                            long B0 = ca7.B0(this.P0.k);
                            int f1 = this.P0.f1();
                            int[] iArr = q15.C1;
                            hk n = hk.n(tL_messageActionStarGiftPurchaseOffer.price);
                            ik ikVar = n.a;
                            int i4 = this.H;
                            ik ikVar2 = ik.a;
                            hk j2 = hk.j((n.b * (ikVar == ikVar2 ? li7.s1(i4).n4.m.f() : li7.s1(i4).n4.n.f())) / 1000, ikVar);
                            TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String m = xz6.m(starGift.num, ',', sb);
                            if (B0 >= 0) {
                                j = 0;
                                M0 = li7.s1(i4).X1(Long.valueOf(B0));
                            } else {
                                j = 0;
                                M0 = li7.s1(i4).M0(Long.valueOf(-B0));
                            }
                            String d = n.d();
                            String d2 = j2.d();
                            if (ikVar == ik.b) {
                                str = m;
                                context = context2;
                                z = true;
                            } else {
                                str = m;
                                context = context2;
                                z = false;
                            }
                            LinearLayout j3 = gp9.j(context, 1);
                            j3.addView(new d2b(context, starGift, M0), b1f.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            hxb.X(textView, jwb.j5, ewbVar);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(am.V2(ikVar == ikVar2 ? jh6.a0(null, null, 2131749609, d, fi3.s(B0), str, d2) : jh6.a0(null, null, 2131749608, d, fi3.s(B0), str, d2)));
                            j3.addView(textView, b1f.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            qrb qrbVar = new qrb(context, ewbVar);
                            frameLayout.addView(qrbVar, b1f.e(-1, -1, ru7.D1));
                            d3b.U0(qrbVar, o5b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                            d3b.U0(qrbVar, o5b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                            d3b.U0(qrbVar, o5b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                            j3.addView(frameLayout, b1f.t(-1, -2, 48, 23, 16, 23, 4));
                            hk k = hk.k(starGift.value_usd_amount / Math.pow(10.0d, mj0.h().g("USD")), ikVar);
                            if (k.c() > 0.0d && starGift.value_usd_amount > j) {
                                if (k.b >= j2.b) {
                                    int round = (int) Math.round((1.0d - (j2.c() / k.c())) * 100.0d);
                                    V2 = am.V2(jh6.a0(null, null, 2131749658, kq1.p(round, "%"), starGift.title));
                                    if (round > 10) {
                                        z2 = true;
                                        TextView textView2 = new TextView(context);
                                        textView2.setTextSize(1, 13.0f);
                                        textView2.setGravity(17);
                                        textView2.setText(V2);
                                        hxb.X(textView2, !z2 ? jwb.p7 : jwb.y6, ewbVar);
                                        j3.addView(textView2, b1f.t(-1, -2, 49, 40, 12, 40, 9));
                                    }
                                } else {
                                    V2 = am.V2(jh6.a0(null, null, 2131749661, kq1.p((int) Math.round(((j2.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                }
                                z2 = false;
                                TextView textView22 = new TextView(context);
                                textView22.setTextSize(1, 13.0f);
                                textView22.setGravity(17);
                                textView22.setText(V2);
                                hxb.X(textView22, !z2 ? jwb.p7 : jwb.y6, ewbVar);
                                j3.addView(textView22, b1f.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                            alertDialog$Builder.n(j3);
                            alertDialog$Builder.j(t7b.W0(jh6.a0(null, null, 2131749626, d2), z), new gu3(f1, i4, Q));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b2 == 7) {
                        jm1 jm1Var2 = this.f1;
                        e v2 = jm1Var2 != null ? jm1Var2.v() : null;
                        if (v2 != null && (ca7Var2 = this.P0) != null && (message2 = ca7Var2.k) != null) {
                            TLRPC.MessageAction messageAction2 = message2.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                final byte b3 = 0;
                                ck.s0(v2, jh6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131745035 : 2131745024, null), jh6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131745036 : 2131745025, null), jh6.M0(2131745041, null), false, new Runnable(this) { // from class: hm1
                                    public final /* synthetic */ mm1 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                        mm1 mm1Var = this.b;
                                        switch (b4) {
                                            case 0:
                                                li7.s1(mm1Var.H).s5(ca7.B0(mm1Var.P0.k), mm1Var.P0.f1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                break;
                                            default:
                                                li7.s1(mm1Var.H).s5(ca7.B0(mm1Var.P0.k), mm1Var.P0.f1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b2 == 8) {
                        jm1 jm1Var3 = this.f1;
                        e v3 = jm1Var3 != null ? jm1Var3.v() : null;
                        if (v3 != null && (ca7Var = this.P0) != null && (message = ca7Var.k) != null) {
                            TLRPC.MessageAction messageAction3 = message.action;
                            if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                final byte b4 = 1;
                                ck.s0(v3, jh6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131745035 : 2131745024, null), jh6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131745034 : 2131745023, null), jh6.M0(2131745041, null), false, new Runnable(this) { // from class: hm1
                                    public final /* synthetic */ mm1 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                        mm1 mm1Var = this.b;
                                        switch (b42) {
                                            case 0:
                                                li7.s1(mm1Var.H).s5(ca7.B0(mm1Var.P0.k), mm1Var.P0.f1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                break;
                                            default:
                                                li7.s1(mm1Var.H).s5(ca7.B0(mm1Var.P0.k), mm1Var.P0.f1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
        T();
        return false;
    }

    public final void x() {
        float f = this.a1;
        RectF rectF = this.c1;
        this.a1 = (int) Math.min(f, rectF.left);
        this.b1 = (int) Math.max(this.b1, rectF.right);
    }

    public final boolean y(float f, int i) {
        tc9 tc9Var = this.E0;
        if (!tc9Var.H) {
            return false;
        }
        float y = getY() + tc9Var.c;
        return y > f && (y + ((float) tc9Var.m)) - ((float) am.M(16.0f)) < ((float) i);
    }

    public final void z() {
        SpannableStringBuilder spannableStringBuilder;
        int M = this.i1 - am.M(16.0f);
        float M2 = am.M(14.0f);
        TextPaint textPaint = this.E1;
        textPaint.setTextSize(M2);
        float M3 = am.M(13.0f);
        TextPaint textPaint2 = this.F1;
        textPaint2.setTextSize(M3);
        TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.P0.k.action;
        int i = tL_messageActionGiftCode.months;
        TLRPC.Chat M0 = li7.s1(this.H).M0(Long.valueOf(-fi3.n(tL_messageActionGiftCode.boost_peer)));
        String str = M0 == null ? null : M0.title;
        boolean z = tL_messageActionGiftCode.via_giveaway;
        String M02 = tL_messageActionGiftCode.unclaimed ? jh6.M0(2131753163, "BoostingUnclaimedPrize") : jh6.M0(2131753529, "BoostingCongratulations");
        String G = i == 12 ? jh6.G(1, "BoldYears", new Object[0]) : jh6.G(i, "BoldMonths", new Object[0]);
        if (!z) {
            spannableStringBuilder = new SpannableStringBuilder(am.V2(str == null ? jh6.M0(2131753297, null) : jh6.a0("BoostingReceivedGiftFrom", null, 2131753298, str)));
            spannableStringBuilder.append((CharSequence) "\n\n");
            xz6.s(null, null, 2131753299, new Object[]{G}, spannableStringBuilder);
        } else if (tL_messageActionGiftCode.unclaimed) {
            spannableStringBuilder = new SpannableStringBuilder(am.V2(jh6.a0(null, null, 2131753153, str)));
            spannableStringBuilder.append((CharSequence) "\n\n");
            xz6.s(null, null, 2131753162, new Object[]{G}, spannableStringBuilder);
        } else {
            spannableStringBuilder = new SpannableStringBuilder(am.V2(jh6.a0(null, null, 2131753294, str)));
            spannableStringBuilder.append((CharSequence) "\n\n");
            xz6.s(null, null, 2131753295, new Object[]{G}, spannableStringBuilder);
        }
        String M03 = jh6.M0(2131753296, "BoostingReceivedGiftOpenBtn");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M02);
        valueOf.setSpan(new dgc(am.o()), 0, valueOf.length(), 33);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        this.j1 = new StaticLayout(valueOf, textPaint, M, alignment, 1.1f, 0.0f, false);
        this.m1 = null;
        this.l1 = null;
        km1 km1Var = this.s1;
        if (km1Var != null) {
            an.release(km1Var.i, km1Var.h);
        }
        km1 km1Var2 = new km1(this);
        this.s1 = km1Var2;
        km1Var2.a(M, textPaint2, spannableStringBuilder);
        SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
        valueOf2.setSpan(new dgc(am.o()), 0, valueOf2.length(), 33);
        this.o1 = false;
        this.p1 = 0;
        this.w1 = null;
        StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) N("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
        this.x1 = staticLayout;
        this.y1 = true;
        this.D1 = Y(staticLayout);
    }

    @Override // ss3
    public final void C(boolean z) {
    }

    @Override // bq5
    public final void b(boolean z, boolean z2) {
    }

    @Override // ss3
    public final void h(long j, long j2) {
    }

    @Override // ss3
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

    public mm1(Context context) {
        this(null, context, false);
    }
}
