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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class fl1 extends jf0 implements tq3, ap7, ol5 {
    public static final HashMap y2;
    public float A0;
    public TextPaint A1;
    public float B0;
    public StaticLayout B1;
    public float C0;
    public float C1;
    public boolean D0;
    public StaticLayout D1;
    public zra E;
    public boolean E0;
    public float E1;
    public boolean F;
    public final f79 F0;
    public final TextPaint F1;
    public boolean G;
    public float G0;
    public final TextPaint G1;
    public boolean H;
    public float H0;
    public final TextPaint H1;
    public final int I;
    public mxa I0;
    public TLRPC.Document I1;
    public final ImageReceiver J;
    public trc J0;
    public TLRPC.VideoSize J1;
    public Drawable K;
    public boolean K0;
    public final RadialProgress2 K1;
    private Path L;
    public float L0;
    public int L1;
    public final rb0 M;
    public float M0;
    public boolean M1;
    public StaticLayout N;
    public float N0;
    public RectF N1;
    public int O;
    public final RectF O0;
    public final td1 O1;
    public int P;
    public lhb P0;
    public boolean P1;
    public StaticLayout Q;
    public y57 Q0;
    public ColorMatrixColorFilter Q1;
    public int R;
    public int R0;
    public CornerPathEffect R1;
    public int S;
    public CharSequence S0;
    private Path S1;
    public int T;
    public my4 T0;
    public enb T1;
    public int U;
    public int U0;
    public final View U1;
    public int V;
    public int V0;
    private Path V1;
    public int W;
    public Paint W0;
    public final rxa W1;
    public TextPaint X0;
    public int X1;
    public final ArrayList Y0;
    public final ArrayList Y1;
    public final ArrayList Z0;
    public dd Z1;
    public boolean a0;
    private Path a1;
    public boolean a2;
    public boolean b0;
    public int b1;
    public int b2;
    public RadialProgressView c0;
    public int c1;
    public TLRPC.TL_messageActionStarGiftOnchainOffer c2;
    public float d0;
    public final RectF d1;
    public boolean d2;
    public final f9b e0;
    public boolean e1;
    public int e2;
    public int f;
    public boolean f0;
    public boolean f1;
    public boolean f2;
    public boolean g0;
    public cl1 g1;
    public sy4 g2;
    public int h;
    public boolean h0;
    public final kqb h1;
    public float h2;
    public boolean i0;
    public int i1;
    public final Paint i2;
    public boolean j0;
    public int j1;
    public boolean j2;
    public int k0;
    public StaticLayout k1;
    public View.OnClickListener k2;
    public boolean l0;
    public Paint l1;
    public int l2;
    public int m0;
    public enb m1;
    private final Path m2;
    public final w41 n;
    public boolean n0;
    public StaticLayout n1;
    public final float[] n2;
    public s0c o0;
    public boolean o1;
    public final float[] o2;
    public final RectF p0;
    public boolean p1;
    private final Path p2;
    public final ArrayList q0;
    public int q1;
    public final int[] q2;
    public zb6 r;
    public final Stack r0;
    public final lm r1;
    public int r2;
    public final boolean s;
    public cm s0;
    public zm3 s1;
    public SpannableStringBuilder s2;
    public TextPaint t0;
    public dl1 t1;
    public boolean t2;
    public float u0;
    public int u1;
    public Runnable u2;
    public float v0;
    public int v1;
    public PorterDuffColorFilter v2;
    public View w;
    public int w0;
    public int w1;
    public int w2;
    public final int x;
    public boolean x0;
    public enb x1;
    public final el1 x2;
    public URLSpan y;
    public io5 y0;
    public StaticLayout y1;
    public float z0;
    public boolean z1;

    static {
        HashMap hashMap = new HashMap();
        y2 = hashMap;
        b00.r(1, hashMap, "1⃣", 3, "2⃣");
        b00.r(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public fl1(kqb kqbVar, Context context, boolean z) {
        super(context);
        this.n = new w41(this);
        int i = pdc.t0;
        this.I = i;
        f9b f9bVar = new f9b(null, false);
        this.e0 = f9bVar;
        this.n0 = true;
        this.p0 = new RectF();
        this.q0 = new ArrayList();
        this.r0 = new Stack();
        this.F0 = new f79(this);
        this.O0 = new RectF();
        this.U0 = -1;
        this.V0 = -1;
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new Path();
        this.d1 = new RectF();
        this.e1 = true;
        this.f1 = false;
        this.o1 = false;
        this.p1 = false;
        this.r1 = new lm(this, 0L, 320L, t43.h);
        this.z1 = true;
        TextPaint textPaint = new TextPaint(1);
        this.F1 = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.G1 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.H1 = textPaint3;
        this.K1 = new RadialProgress2(this, null);
        this.O1 = new td1((Object) this, (byte) 4);
        this.V1 = new Path();
        this.Y1 = new ArrayList();
        this.b2 = -1;
        this.e2 = -1;
        this.i2 = new Paint(1);
        this.m2 = new Path();
        this.n2 = new float[8];
        this.o2 = new float[8];
        this.p2 = new Path();
        this.q2 = new int[]{R.attr.state_enabled, R.attr.state_pressed};
        this.x2 = new el1(this);
        f9bVar.a = false;
        this.s = z;
        this.h1 = kqbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J = imageReceiver;
        imageReceiver.q0(gl.u / 2);
        this.M = new rb0((kqb) null);
        this.x = vq3.q(i).k();
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        View view = new View(context);
        this.U1 = view;
        view.setBackground(pqb.f0(pqb.p1(0.1f, -16777216), 7, gl.M(16.0f)));
        view.setVisibility(8);
        addView(view);
        rxa rxaVar = new rxa(10);
        this.W1 = rxaVar;
        rxaVar.N = 100;
        rxaVar.I = false;
        rxaVar.L = true;
        rxaVar.G = false;
        rxaVar.J = true;
        rxaVar.H = true;
        rxaVar.r = (byte) 1;
        rxaVar.w = 0.98f;
        rxaVar.v = 0.98f;
        rxaVar.u = 0.98f;
        rxaVar.g = false;
        rxaVar.o = 0.0f;
        rxaVar.x = (short) 750;
        rxaVar.y = (short) 750;
        rxaVar.c();
    }

    public static SpannableStringBuilder H(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.G2(str, false, gl.M(6.0f), -gl.M(1.3f), 0.8f, org.telegram.messenger.beta.R.drawable.floating_check));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new vf3(gl.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            xk1.j();
            spannableStringBuilder.setSpan(xk1.g(gl.M(12.0f)), 0, spannableStringBuilder.length(), 33);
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
        return gl.M(11.0f) + this.T + this.P;
    }

    private void setStarsPaused(boolean z) {
        rxa rxaVar = this.W1;
        boolean z2 = rxaVar.g;
        ArrayList arrayList = rxaVar.n;
        if (z == z2) {
            return;
        }
        rxaVar.g = z;
        if (z) {
            rxaVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            qxa qxaVar = (qxa) arrayList.get(i);
            qxaVar.a = (System.currentTimeMillis() - rxaVar.Q) + qxaVar.a;
        }
        invalidate();
    }

    public final boolean A(MotionEvent motionEvent) {
        int i;
        int i2;
        iq0 iq0Var;
        y57 y57Var;
        TLRPC.Message message;
        y57 y57Var2;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j;
        TLObject M0;
        String str;
        Context context;
        boolean z;
        int i3;
        SpannableStringBuilder T2;
        boolean z2;
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        float width = (getWidth() - this.j1) / 2.0f;
        float f = 4.0f;
        float M = gl.M(4.0f) + gl.M(4.0f) + this.T + this.P + this.f;
        float M2 = (this.j1 - gl.M(4.0f)) / 2.0f;
        int action = motionEvent.getAction();
        kqb kqbVar = this.h1;
        if (action == 0) {
            this.r2 = -1;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                wo0 wo0Var = (wo0) arrayList.get(i4);
                float M3 = ((gl.M(f) + M2) * i4) + width;
                RectF rectF = gl.P;
                rectF.set(M3, M, M3 + M2, wo0Var.f + M);
                float f2 = x;
                float f3 = y;
                if (rectF.contains(f2, f3)) {
                    this.r2 = i4;
                    V();
                    if (wo0Var.s == null) {
                        hf0 Y = pqb.Y(pqb.v0(pqb.ed, kqbVar), 6, 6);
                        wo0Var.s = Y;
                        Y.setCallback(this);
                    }
                    wo0Var.s.setHotspot(f2, f3);
                    wo0Var.s.setState(this.q2);
                    wo0Var.c(!wo0Var.m);
                    return true;
                }
                i4++;
                f = 4.0f;
            }
            return false;
        }
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() != 3 || (i = this.r2) == -1) {
                return false;
            }
            wo0 wo0Var2 = (wo0) arrayList.get(i);
            hf0 hf0Var = wo0Var2.s;
            if (hf0Var != null) {
                hf0Var.setState(StateSet.NOTHING);
            }
            wo0Var2.c(false);
            this.r2 = -1;
            V();
            return false;
        }
        if (this.r2 == -1) {
            return false;
        }
        playSoundEffect(0);
        wo0 wo0Var3 = (wo0) arrayList.get(this.r2);
        hf0 hf0Var2 = wo0Var3.s;
        if (hf0Var2 != null) {
            hf0Var2.setState(StateSet.NOTHING);
        }
        wo0Var3.c(false);
        if (this.g1 == null || wo0Var3.m || (iq0Var = wo0Var3.j) == null) {
            i2 = -1;
        } else {
            if (getMessageObject() != null) {
                byte b = iq0Var.a;
                byte b2 = 2;
                if (b == 5) {
                    cl1 cl1Var = this.g1;
                    e w = cl1Var != null ? cl1Var.w() : null;
                    if (w != null && this.Q0 != null) {
                        ij.s0(w, sc6.M0(2131749644, null), gl.T2(sc6.a0(null, null, 2131749645, fg3.s(y57.B0(this.Q0.k)))), sc6.M0(2131749646, null), true, new lj1(this, w, b2));
                    }
                } else if (b == 6) {
                    y57 y57Var3 = this.Q0;
                    if (y57Var3 != null && (message3 = y57Var3.k) != null) {
                        TLRPC.MessageAction messageAction = message3.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                            e Q = LaunchActivity.Q();
                            Context context2 = getContext();
                            long B0 = y57.B0(this.Q0.k);
                            int e1 = this.Q0.e1();
                            int[] iArr = lx4.G1;
                            nj n = nj.n(tL_messageActionStarGiftPurchaseOffer.price);
                            oj ojVar = n.a;
                            int i5 = this.I;
                            oj ojVar2 = oj.a;
                            nj j2 = nj.j((n.b * (ojVar == ojVar2 ? ce7.s1(i5).l4.m.f() : ce7.s1(i5).l4.n.f())) / 1000, ojVar);
                            TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String m = uv6.m(starGift.num, ',', sb);
                            if (B0 >= 0) {
                                j = 0;
                                M0 = ce7.s1(i5).X1(Long.valueOf(B0));
                            } else {
                                j = 0;
                                M0 = ce7.s1(i5).M0(Long.valueOf(-B0));
                            }
                            String d = n.d();
                            String d2 = j2.d();
                            if (ojVar == oj.b) {
                                str = m;
                                context = context2;
                                z = true;
                            } else {
                                str = m;
                                context = context2;
                                z = false;
                            }
                            LinearLayout j3 = ck9.j(context, 1);
                            j3.addView(new lwa(context, starGift, M0), que.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            nrb.X(textView, pqb.j5, kqbVar);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(gl.T2(ojVar == ojVar2 ? sc6.a0(null, null, 2131749622, d, fg3.s(B0), str, d2) : sc6.a0(null, null, 2131749621, d, fg3.s(B0), str, d2)));
                            j3.addView(textView, que.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            xlb xlbVar = new xlb(context, kqbVar);
                            frameLayout.addView(xlbVar, que.e(-1, -1, ep7.D1));
                            kxa.a1(xlbVar, wza.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                            kxa.a1(xlbVar, wza.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                            kxa.a1(xlbVar, wza.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                            j3.addView(frameLayout, que.t(-1, -2, 48, 23, 16, 23, 4));
                            nj k = nj.k(starGift.value_usd_amount / Math.pow(10.0d, di0.h().g("USD")), ojVar);
                            if (k.c() > 0.0d && starGift.value_usd_amount > j) {
                                if (k.b >= j2.b) {
                                    int round = (int) Math.round((1.0d - (j2.c() / k.c())) * 100.0d);
                                    T2 = gl.T2(sc6.a0(null, null, 2131749671, dp1.n(round, "%"), starGift.title));
                                    z2 = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    T2 = gl.T2(sc6.a0(null, null, 2131749674, dp1.n((int) Math.round(((j2.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                    z2 = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(T2);
                                nrb.X(textView2, z2 ? pqb.p7 : pqb.y6, kqbVar);
                                j3.addView(textView2, que.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                            alertDialog$Builder.n(j3);
                            alertDialog$Builder.j(b2b.U0(sc6.a0(null, null, 2131749639, d2), z), new gs3(e1, i5, Q));
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        cl1 cl1Var2 = this.g1;
                        e w2 = cl1Var2 != null ? cl1Var2.w() : null;
                        if (w2 != null && (y57Var2 = this.Q0) != null && (message2 = y57Var2.k) != null) {
                            TLRPC.MessageAction messageAction2 = message2.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                final byte b3 = 0;
                                ij.s0(w2, sc6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131745105 : 2131745094, null), sc6.M0(tL_messageActionNoForwardsRequest.prev_value ? 2131745106 : 2131745095, null), sc6.M0(2131745111, null), false, new Runnable(this) { // from class: al1
                                    public final /* synthetic */ fl1 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                        fl1 fl1Var = this.b;
                                        switch (b4) {
                                            case 0:
                                                ce7.s1(fl1Var.I).r5(y57.B0(fl1Var.Q0.k), fl1Var.Q0.e1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                break;
                                            default:
                                                ce7.s1(fl1Var.I).r5(y57.B0(fl1Var.Q0.k), fl1Var.Q0.e1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        cl1 cl1Var3 = this.g1;
                        e w3 = cl1Var3 != null ? cl1Var3.w() : null;
                        if (w3 != null && (y57Var = this.Q0) != null && (message = y57Var.k) != null) {
                            TLRPC.MessageAction messageAction3 = message.action;
                            if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                final byte b4 = 1;
                                ij.s0(w3, sc6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131745105 : 2131745094, null), sc6.M0(tL_messageActionNoForwardsRequest2.new_value ? 2131745104 : 2131745093, null), sc6.M0(2131745111, null), false, new Runnable(this) { // from class: al1
                                    public final /* synthetic */ fl1 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                        fl1 fl1Var = this.b;
                                        switch (b42) {
                                            case 0:
                                                ce7.s1(fl1Var.I).r5(y57.B0(fl1Var.Q0.k), fl1Var.Q0.e1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                break;
                                            default:
                                                ce7.s1(fl1Var.I).r5(y57.B0(fl1Var.Q0.k), fl1Var.Q0.e1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
        this.r2 = i2;
        V();
        return false;
    }

    public final void C() {
        float f = this.b1;
        RectF rectF = this.d1;
        this.b1 = (int) Math.min(f, rectF.left);
        this.c1 = (int) Math.max(this.c1, rectF.right);
    }

    public final boolean D(float f, int i) {
        f79 f79Var = this.F0;
        if (!f79Var.H) {
            return false;
        }
        float y = getY() + f79Var.c;
        return y > f && (y + ((float) f79Var.m)) - ((float) gl.M(16.0f)) < ((float) i);
    }

    public final void E() {
        SpannableStringBuilder spannableStringBuilder;
        int M = this.j1 - gl.M(16.0f);
        float M2 = gl.M(14.0f);
        TextPaint textPaint = this.F1;
        textPaint.setTextSize(M2);
        float M3 = gl.M(13.0f);
        TextPaint textPaint2 = this.G1;
        textPaint2.setTextSize(M3);
        TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.Q0.k.action;
        int i = tL_messageActionGiftCode.months;
        TLRPC.Chat M0 = ce7.s1(this.I).M0(Long.valueOf(-fg3.n(tL_messageActionGiftCode.boost_peer)));
        String str = M0 == null ? null : M0.title;
        boolean z = tL_messageActionGiftCode.via_giveaway;
        String M02 = tL_messageActionGiftCode.unclaimed ? sc6.M0(2131753161, "BoostingUnclaimedPrize") : sc6.M0(2131753527, "BoostingCongratulations");
        String G = i == 12 ? sc6.G(1, "BoldYears", new Object[0]) : sc6.G(i, "BoldMonths", new Object[0]);
        if (!z) {
            spannableStringBuilder = new SpannableStringBuilder(gl.T2(str == null ? sc6.M0(2131753295, null) : sc6.a0("BoostingReceivedGiftFrom", null, 2131753296, str)));
            spannableStringBuilder.append((CharSequence) "\n\n");
            uv6.s(null, null, 2131753297, new Object[]{G}, spannableStringBuilder);
        } else if (tL_messageActionGiftCode.unclaimed) {
            spannableStringBuilder = new SpannableStringBuilder(gl.T2(sc6.a0(null, null, 2131753151, str)));
            spannableStringBuilder.append((CharSequence) "\n\n");
            uv6.s(null, null, 2131753160, new Object[]{G}, spannableStringBuilder);
        } else {
            spannableStringBuilder = new SpannableStringBuilder(gl.T2(sc6.a0(null, null, 2131753292, str)));
            spannableStringBuilder.append((CharSequence) "\n\n");
            uv6.s(null, null, 2131753293, new Object[]{G}, spannableStringBuilder);
        }
        String M03 = sc6.M0(2131753294, "BoostingReceivedGiftOpenBtn");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M02);
        valueOf.setSpan(new qac(gl.o()), 0, valueOf.length(), 33);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        this.k1 = new StaticLayout(valueOf, textPaint, M, alignment, 1.1f, 0.0f, false);
        this.n1 = null;
        this.m1 = null;
        dl1 dl1Var = this.t1;
        if (dl1Var != null) {
            gm.release(dl1Var.i, dl1Var.h);
        }
        dl1 dl1Var2 = new dl1(this);
        this.t1 = dl1Var2;
        dl1Var2.a(M, textPaint2, spannableStringBuilder);
        SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
        valueOf2.setSpan(new qac(gl.o()), 0, valueOf2.length(), 33);
        this.p1 = false;
        this.q1 = 0;
        this.x1 = null;
        StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) Q("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
        this.y1 = staticLayout;
        this.z1 = true;
        this.E1 = a0(staticLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    public final void F(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        ?? r4;
        int i3;
        int a;
        CharSequence charSequence4 = charSequence2;
        int M = i2 - gl.M(16.0f);
        y57 y57Var = this.Q0;
        if (y57Var != null && y57Var.D == 30) {
            M -= gl.M(16.0f);
        }
        int i4 = M;
        if (charSequence != null) {
            y57 y57Var2 = this.Q0;
            TextPaint textPaint = this.F1;
            if (y57Var2 == null || y57Var2.D != 30) {
                textPaint.setTextSize(gl.M(16.0f));
            } else {
                textPaint.setTextSize(gl.M(14.0f));
            }
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new qac(gl.o()), 0, valueOf.length(), 33);
            r4 = 0;
            this.k1 = new StaticLayout(valueOf, textPaint, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            r4 = 0;
            this.k1 = null;
        }
        this.n1 = null;
        if (spannableStringBuilder != null) {
            enb enbVar = new enb(spannableStringBuilder, 10.0f, null);
            this.m1 = enbVar;
            enbVar.a.linkColor = -1;
        } else {
            this.m1 = null;
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        TextPaint textPaint2 = this.G1;
        if (tL_messageActionStarGiftOnchainOffer != null) {
            textPaint2.setTextSize(Q("paintChatActionText").getTextSize());
        } else {
            y57 y57Var3 = this.Q0;
            if (y57Var3 != null) {
                if (y57Var3.D == 35) {
                    textPaint2.setTextSize(gl.M(14.3f));
                } else if (Y() || (i3 = this.Q0.D) == 30 || i3 == 18 || i3 == 31 || i3 == 37 || i3 == 33) {
                    textPaint2.setTextSize(gl.M(13.0f));
                }
            }
            textPaint2.setTextSize(gl.M(15.0f));
        }
        int M2 = i4 - gl.M(12.0f);
        y57 y57Var4 = this.Q0;
        if (y57Var4 != null && y57Var4.D == 22 && y57.B0(y57Var4.k) >= 0 && (a = jh5.a(charSequence4, textPaint2)) < M2 && a > M2 / 5.0f) {
            M2 = a;
        }
        dl1 dl1Var = this.t1;
        if (charSequence4 == 0) {
            if (dl1Var != null) {
                gm.release(dl1Var.i, dl1Var.h);
                this.t1 = null;
            }
            this.p1 = r4;
        } else {
            if (dl1Var == null) {
                this.t1 = new dl1(this);
            }
            try {
                charSequence4 = yv3.m(charSequence4, textPaint2.getFontMetricsInt(), r4, null, r4);
            } catch (Exception unused) {
            }
            this.t1.a(M2, textPaint2, charSequence4);
            if (!z || this.t1.d.getLineCount() <= 3) {
                this.p1 = r4;
                this.r1.f(true, true);
                this.q1 = r4;
            } else {
                this.p1 = !this.o1;
                this.q1 = this.t1.d.getLineBottom(2);
                this.x1 = new enb(sc6.M0(2131750216, null), textPaint2.getTextSize() / gl.p, gl.o());
                int lineBottom = this.t1.d.getLineBottom(2);
                this.v1 = lineBottom;
                this.w1 = lineBottom - this.t1.d.getLineTop(2);
                this.u1 = (int) this.t1.d.getLineRight(2);
            }
            if (this.p1) {
                int lineEnd = this.t1.d.getLineEnd(2) - 1;
                dl1 dl1Var2 = this.t1;
                CharSequence charSequence5 = charSequence4;
                if (lineEnd >= 0) {
                    charSequence5 = charSequence4.subSequence(r4, lineEnd);
                }
                dl1Var2.a(M2, textPaint2, charSequence5);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new qac(gl.o()), r4, valueOf2.length(), 33);
            boolean z3 = true;
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) Q("paintChatActionText"), i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.y1 = staticLayout;
            if (!z2 || this.p1) {
                z3 = r4;
            }
            this.z1 = z3;
            this.E1 = a0(staticLayout);
        } else {
            this.y1 = null;
            this.z1 = r4;
            this.E1 = 0.0f;
        }
        if (str == null) {
            this.S1 = null;
            this.T1 = null;
            return;
        }
        if (this.R1 == null) {
            this.R1 = new CornerPathEffect(gl.M(5.0f));
        }
        if (this.S1 == null) {
            Path path = new Path();
            this.S1 = path;
            sy4.d(path, 1.35f, r4);
        }
        enb enbVar2 = new enb(str, i, gl.o());
        this.T1 = enbVar2;
        enbVar2.p = gl.M(62.0f);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:12|(1:14)|15|(28:17|(2:19|(2:23|(21:25|26|(3:28|(3:30|(1:32)|33)|34)(1:97)|35|(1:37)(1:96)|38|39|(2:43|(2:45|(1:49)))|50|(1:95)(1:56)|57|(1:59)|60|(4:78|79|(5:81|82|(1:84)|85|86)|92)|64|(1:66)|67|(1:69)(1:77)|70|71|(2:73|74)(1:76))))|98|26|(0)(0)|35|(0)(0)|38|39|(3:41|43|(0))|50|(1:52)|95|57|(0)|60|(1:62)|78|79|(0)|92|64|(0)|67|(0)(0)|70|71|(0)(0))|99|26|(0)(0)|35|(0)(0)|38|39|(0)|50|(0)|95|57|(0)|60|(0)|78|79|(0)|92|64|(0)|67|(0)(0)|70|71|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0193, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0194, code lost:
    
        yc4.g(r0, true);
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
    public final void G(int i, CharSequence charSequence) {
        TextPaint textPaint;
        int i2;
        CharSequence charSequence2;
        CharSequence charSequence3;
        y57 y57Var;
        StaticLayout staticLayout;
        y57 y57Var2;
        int lineCount;
        cl1 cl1Var;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int M = i - gl.M(30.0f);
        if (this.j0) {
            M -= gl.M(64.0f);
        }
        if (X()) {
            M = Math.min(M - gl.M(this.j0 ? 28.0f : 82.0f), gl.M(272.0f));
        }
        if (M < 0) {
            return;
        }
        int i3 = this.l2;
        if (i3 > 0) {
            M = Math.min(i3, M);
        }
        int i4 = M;
        this.e1 = true;
        if (!X()) {
            y57 y57Var3 = this.Q0;
            if (y57Var3 != null) {
                int i5 = y57Var3.D;
                if (i5 != 34 && i5 != 35) {
                    if (y57Var3.s2) {
                        textPaint = (TextPaint) Q("paintChatActionText2");
                        textPaint.linkColor = textPaint.getColor();
                        if (X()) {
                            if (charSequence instanceof Spannable) {
                                Spannable spannable = (Spannable) charSequence;
                                for (vv3 vv3Var : (vv3[]) spannable.getSpans(0, spannable.length(), vv3.class)) {
                                    spannable.removeSpan(vv3Var);
                                }
                            }
                            charSequence2 = yv3.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
                        } else {
                            charSequence2 = charSequence;
                        }
                        TextPaint textPaint2 = textPaint;
                        charSequence3 = charSequence2;
                        this.N = new StaticLayout(charSequence2, textPaint2, i4, X() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                        this.Q = null;
                        y57Var = this.Q0;
                        if (y57Var != null && (message = y57Var.k) != null) {
                            messageAction = message.action;
                            if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                                TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction;
                                if (!tL_messageActionSuggestedPostApproval.rejected && !tL_messageActionSuggestedPostApproval.balance_too_low) {
                                    this.Q = new StaticLayout(yv3.n(gl.T2(sc6.M0(2131744011, null)), textPaint2.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint2, i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                }
                            }
                        }
                        this.s0 = gm.update(0, this, (this.s || (cl1Var = this.g1) == null || cl1Var.h()) ? false : true, this.s0, this.N);
                        this.P = 0;
                        this.O = 0;
                        this.R = 0;
                        staticLayout = this.Q;
                        if (staticLayout != null) {
                            int height = staticLayout.getHeight();
                            this.R = height;
                            this.R = gl.M(12.0f) + height;
                        }
                        y57Var2 = this.Q0;
                        if (y57Var2 != null || !y57Var2.j2) {
                            lineCount = this.N.getLineCount();
                            for (i2 = 0; i2 < lineCount; i2++) {
                                try {
                                    float lineWidth = this.N.getLineWidth(i2);
                                    float f = i4;
                                    if (lineWidth > f) {
                                        lineWidth = f;
                                    }
                                    this.P = (int) Math.max(this.P, Math.ceil(this.N.getLineBottom(i2)));
                                    this.O = (int) Math.max(this.O, Math.ceil(lineWidth));
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                    return;
                                }
                            }
                        }
                        this.S = (i - this.O) / 2;
                        int M2 = gl.M(7.0f);
                        this.T = M2;
                        if (this.Q != null) {
                            this.T = ck9.w(11.0f, this.R, M2);
                        }
                        this.U = (i - (X() ? this.O : this.N.getWidth())) / 2;
                        this.V = (i - i4) / 2;
                        Stack stack = this.r0;
                        ArrayList arrayList = this.q0;
                        stack.addAll(arrayList);
                        arrayList.clear();
                        if (charSequence3 instanceof Spannable) {
                            StaticLayout staticLayout2 = this.N;
                            int i6 = this.S;
                            zra.a(this, staticLayout2, i6, i6 + this.O, (Spannable) charSequence3, stack, arrayList, null);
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
            this.N = new StaticLayout(charSequence2, textPaint22, i4, X() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.Q = null;
            y57Var = this.Q0;
            if (y57Var != null) {
                messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                }
            }
            this.s0 = gm.update(0, this, (this.s || (cl1Var = this.g1) == null || cl1Var.h()) ? false : true, this.s0, this.N);
            this.P = 0;
            this.O = 0;
            this.R = 0;
            staticLayout = this.Q;
            if (staticLayout != null) {
            }
            y57Var2 = this.Q0;
            if (y57Var2 != null) {
            }
            lineCount = this.N.getLineCount();
            while (i2 < lineCount) {
            }
            this.S = (i - this.O) / 2;
            int M22 = gl.M(7.0f);
            this.T = M22;
            if (this.Q != null) {
            }
            this.U = (i - (X() ? this.O : this.N.getWidth())) / 2;
            this.V = (i - i4) / 2;
            Stack stack2 = this.r0;
            ArrayList arrayList2 = this.q0;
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
        this.N = new StaticLayout(charSequence2, textPaint222, i4, X() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.Q = null;
        y57Var = this.Q0;
        if (y57Var != null) {
        }
        this.s0 = gm.update(0, this, (this.s || (cl1Var = this.g1) == null || cl1Var.h()) ? false : true, this.s0, this.N);
        this.P = 0;
        this.O = 0;
        this.R = 0;
        staticLayout = this.Q;
        if (staticLayout != null) {
        }
        y57Var2 = this.Q0;
        if (y57Var2 != null) {
        }
        lineCount = this.N.getLineCount();
        while (i2 < lineCount) {
        }
        this.S = (i - this.O) / 2;
        int M222 = gl.M(7.0f);
        this.T = M222;
        if (this.Q != null) {
        }
        this.U = (i - (X() ? this.O : this.N.getWidth())) / 2;
        this.V = (i - i4) / 2;
        Stack stack22 = this.r0;
        ArrayList arrayList22 = this.q0;
        stack22.addAll(arrayList22);
        arrayList22.clear();
        if (charSequence3 instanceof Spannable) {
        }
    }

    public final void I(Canvas canvas, boolean z) {
        fl1 fl1Var;
        Paint paint;
        Paint paint2;
        kqb kqbVar;
        float f;
        float f2;
        float f3;
        float f4;
        kqb kqbVar2;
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
        dl1 dl1Var;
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
        fl1 fl1Var2 = this;
        if (fl1Var2.s) {
            if (fl1Var2.S() && !z) {
                return;
            }
            if (!fl1Var2.S() && z) {
                return;
            }
        }
        Paint Q = fl1Var2.Q("paintChatActionBackground");
        Paint Q2 = fl1Var2.Q("paintChatActionBackgroundDarken");
        fl1Var2.t0 = (TextPaint) fl1Var2.Q("paintChatActionText");
        int i11 = fl1Var2.U0;
        kqb kqbVar3 = fl1Var2.h1;
        if (i11 >= 0) {
            int v0 = pqb.v0(i11, kqbVar3);
            if (fl1Var2.W0 == null) {
                Paint paint6 = new Paint(1);
                fl1Var2.W0 = paint6;
                paint6.setColor(v0);
                TextPaint textPaint = new TextPaint(1);
                fl1Var2.X0 = textPaint;
                textPaint.setTypeface(gl.o());
                fl1Var2.X0.setTextSize(gl.M(Math.max(16, kha.S0) - 2));
                fl1Var2.X0.setColor(pqb.v0(fl1Var2.V0, kqbVar3));
            }
            Q = fl1Var2.W0;
            fl1Var2.t0 = fl1Var2.X0;
        }
        if (fl1Var2.e1) {
            fl1Var2.e1 = false;
            fl1Var2.b1 = fl1Var2.getWidth();
            fl1Var2.c1 = 0;
            Path path = fl1Var2.a1;
            StaticLayout staticLayout2 = fl1Var2.N;
            int measuredWidth = fl1Var2.getMeasuredWidth() / 2;
            int M2 = gl.M(4.0f);
            f2 = 6.0f;
            ArrayList arrayList3 = fl1Var2.Y0;
            arrayList3.clear();
            int lineCount = staticLayout2 == null ? 0 : staticLayout2.getLineCount();
            f3 = 8.0f;
            int M3 = gl.M(11.0f);
            f = 4.0f;
            int M4 = gl.M(8.0f);
            int i12 = 0;
            f4 = 2.0f;
            int i13 = 0;
            while (i12 < lineCount) {
                kqb kqbVar4 = kqbVar3;
                int ceil = (int) Math.ceil(staticLayout2.getLineWidth(i12));
                if (i12 == 0 || (i10 = i13 - ceil) <= 0) {
                    i8 = ceil;
                } else {
                    i8 = ceil;
                    if (i10 <= (M3 * 1.5f) + M4) {
                        i9 = i13;
                        i12 = me4.g(i9, i12, 1, arrayList3);
                        i13 = i9;
                        kqbVar3 = kqbVar4;
                    }
                }
                i9 = i8;
                i12 = me4.g(i9, i12, 1, arrayList3);
                i13 = i9;
                kqbVar3 = kqbVar4;
            }
            kqbVar = kqbVar3;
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
            int M5 = gl.M(3.0f);
            int M6 = gl.M(6.0f);
            int i16 = M3 - M5;
            ArrayList arrayList4 = fl1Var2.Z0;
            arrayList4.clear();
            path.reset();
            float f9 = measuredWidth;
            path.moveTo(f9, M2);
            int i17 = i13;
            int i18 = 0;
            int i19 = 0;
            while (true) {
                rectF2 = fl1Var2.d1;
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
                    i22 = gl.M(3.0f) + i22;
                }
                if (i19 == i21 || intValue2 > i6) {
                    i22 = gl.M(3.0f) + i22;
                }
                Paint paint7 = Q;
                float f10 = (intValue2 / 2.0f) + f9;
                int i23 = (i19 == i21 || intValue2 >= i6 || i19 == 0 || intValue2 >= i17) ? M4 : M6;
                if (i19 == 0 || intValue2 > i17) {
                    f8 = f10;
                    arrayList2 = arrayList3;
                    staticLayout = staticLayout2;
                    rectF2.set((f8 - M5) - M3, M2, f8 + i16, (M3 << 1) + M2);
                    C();
                    path.arcTo(rectF2, -90.0f, 90.0f);
                } else {
                    f8 = f10;
                    if (intValue2 < i17) {
                        float f11 = f8 + i16;
                        staticLayout = staticLayout2;
                        arrayList2 = arrayList3;
                        rectF2.set(f11, M2, (i23 << 1) + f11, r13 + M2);
                        C();
                        path.arcTo(rectF2, -90.0f, -90.0f);
                    } else {
                        arrayList2 = arrayList3;
                        staticLayout = staticLayout2;
                    }
                }
                M2 += i22;
                if (i19 != i21 && intValue2 < i6) {
                    M2 -= gl.M(3.0f);
                    i22 -= gl.M(3.0f);
                }
                if (i19 != 0 && intValue2 < i17) {
                    M2 -= gl.M(3.0f);
                    i22 -= gl.M(3.0f);
                }
                arrayList4.add(Integer.valueOf(i22));
                if (i19 == i21 || intValue2 > i6) {
                    rectF2.set((f8 - M5) - M3, M2 - (M3 << 1), f8 + i16, M2);
                    C();
                    path.arcTo(rectF2, 0.0f, 90.0f);
                } else if (intValue2 < i6) {
                    float f12 = f8 + i16;
                    rectF2.set(f12, M2 - r0, (i23 << 1) + f12, M2);
                    C();
                    path.arcTo(rectF2, 180.0f, -90.0f);
                }
                i19++;
                fl1Var2 = this;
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
                    C();
                    path.arcTo(rectF2, 90.0f, 90.0f);
                } else if (intValue3 < intValue4) {
                    float f14 = f13 - i16;
                    arrayList5 = arrayList;
                    i5 = i24;
                    staticLayout3 = staticLayout4;
                    rectF2.set(f14 - (i26 << 1), M2 - r2, f14, M2);
                    C();
                    path.arcTo(rectF2, 90.0f, -90.0f);
                } else {
                    arrayList5 = arrayList;
                    i5 = i24;
                    staticLayout3 = staticLayout4;
                }
                M2 -= ((Integer) arrayList4.get(i25)).intValue();
                if (i25 == 0 || intValue3 > i4) {
                    rectF2.set(f13 - i16, M2, f13 + M5 + M3, (M3 << 1) + M2);
                    C();
                    path.arcTo(rectF2, 180.0f, 90.0f);
                } else if (intValue3 < i4) {
                    float f15 = f13 - i16;
                    rectF2.set(f15 - (i26 << 1), M2, f15, r13 + M2);
                    C();
                    path.arcTo(rectF2, 0.0f, -90.0f);
                }
                i25--;
                i24 = i5;
            }
            path.close();
            int measuredWidth2 = getMeasuredWidth() / 2;
            if (!X() || Y()) {
                fl1Var = this;
            } else {
                float f16 = measuredWidth2;
                fl1Var = this;
                rectF2.left = (f16 - (fl1Var.O / 2.0f)) - gl.M(17.0f);
                rectF2.top = M2;
                rectF2.right = (fl1Var.O / 2.0f) + f16 + gl.M(17.0f);
                rectF2.bottom = gl.M(28.0f) + M2 + fl1Var.P + fl1Var.R;
                fl1Var.a1.reset();
                fl1Var.a1.addRoundRect(rectF2, gl.M(15.0f), gl.M(15.0f), Path.Direction.CW);
                fl1Var.a1.close();
            }
        } else {
            fl1Var = fl1Var2;
            paint = Q;
            paint2 = Q2;
            kqbVar = kqbVar3;
            f = 4.0f;
            f2 = 6.0f;
            f3 = 8.0f;
            f4 = 2.0f;
        }
        if (!fl1Var.x0) {
            fl1Var.w0 = ((ViewGroup) fl1Var.getParent()).getMeasuredHeight();
        }
        if (kqbVar != null) {
            kqbVar2 = kqbVar;
            kqbVar2.b(fl1Var.v0, fl1Var.u0 + gl.M(f), fl1Var.getMeasuredWidth(), fl1Var.w0);
        } else {
            kqbVar2 = kqbVar;
            pqb.q(fl1Var.v0, fl1Var.u0 + gl.M(f), fl1Var.getMeasuredWidth(), fl1Var.w0);
        }
        boolean z2 = fl1Var instanceof gr1;
        float f17 = (!z2 || pqb.g1(kqbVar2)) ? 1.0f : 0.75f;
        if (!z || (fl1Var.getAlpha() == 1.0f && !z2)) {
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
            paint4.setAlpha((int) (fl1Var.getAlpha() * i * f17));
            paint3 = paint2;
            paint3.setAlpha((int) (fl1Var.getAlpha() * i2 * f17));
        }
        y57 y57Var = fl1Var.Q0;
        Paint paint8 = fl1Var.i2;
        if (y57Var == null || !y57Var.j2) {
            canvas2 = canvas;
            canvas2.drawPath(fl1Var.a1, paint4);
            if (fl1Var.S() && paint3.getAlpha() > 0) {
                canvas2.drawPath(fl1Var.a1, paint3);
            }
            if (fl1Var.h2 > 0.0f) {
                int alpha = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (fl1Var.getAlpha() * alpha));
                }
                canvas2.drawPath(fl1Var.a1, paint8);
                paint8.setAlpha(alpha);
            }
        } else {
            canvas2 = canvas;
        }
        if (fl1Var.U()) {
            int width = fl1Var.getWidth();
            fl1Var.J0.getClass();
            float M7 = (width - gl.M(206.0f)) / f4;
            float walletActionTop = fl1Var.getWalletActionTop();
            fl1Var.J0.getClass();
            float M8 = gl.M(206.0f) + M7;
            if (fl1Var.J0.q0 == null) {
                M = gl.M(140.0f);
                f5 = 140.0f;
                f6 = 20.0f;
            } else {
                f5 = 140.0f;
                f6 = 20.0f;
                M = gl.M(150.0f) + ((int) Math.ceil(r13.q0.h()));
            }
            RectF rectF3 = fl1Var.O0;
            rectF3.set(M7, walletActionTop, M8, M + walletActionTop);
            canvas2.save();
            fl1Var.J0.c(canvas2, M7, walletActionTop);
            canvas2.drawRoundRect(rectF3, gl.M(f6), gl.M(f6), paint4);
            if (fl1Var.S() && paint3.getAlpha() > 0) {
                canvas2.drawRoundRect(rectF3, gl.M(f6), gl.M(f6), paint3);
            }
            f7 = 0.0f;
            if (fl1Var.h2 > 0.0f) {
                int alpha2 = paint8.getAlpha();
                if (z) {
                    paint8.setAlpha((int) (fl1Var.getAlpha() * alpha2));
                }
                canvas2.drawRoundRect(rectF3, gl.M(f6), gl.M(f6), paint8);
                paint8.setAlpha(alpha2);
            }
            canvas2.restore();
        } else {
            f5 = 140.0f;
            f6 = 20.0f;
            f7 = 0.0f;
        }
        y57 y57Var2 = fl1Var.Q0;
        if (fl1Var.T()) {
            float M9 = fl1Var.I0.T.f + gl.M(f3);
            float width2 = (fl1Var.getWidth() - M9) / f4;
            float M10 = fl1Var.I0.p ? f7 : gl.M(12.0f) + fl1Var.T + fl1Var.P;
            RectF rectF4 = gl.P;
            rectF4.set(width2, M10, M9 + width2, fl1Var.I0.P + M10 + gl.M(f3));
            RectF rectF5 = fl1Var.N1;
            if (rectF5 == null) {
                rectF5 = new RectF();
                fl1Var.N1 = rectF5;
            }
            rectF5.set(rectF4);
            canvas2.drawRoundRect(fl1Var.N1, gl.M(16.0f), gl.M(16.0f), paint4);
            if (fl1Var.S()) {
                canvas2.drawRoundRect(fl1Var.N1, gl.M(16.0f), gl.M(16.0f), paint3);
            }
        } else if (fl1Var.P0 != null) {
            float M11 = gl.M(174.0f);
            lhb lhbVar = fl1Var.P0;
            lhbVar.getClass();
            float M12 = gl.M(f5) + ((int) lhbVar.f.h()) + (lhbVar.i ? gl.M(40.0f) : 0);
            float width3 = (fl1Var.getWidth() - M11) / f4;
            RectF rectF6 = fl1Var.N1;
            if (rectF6 == null) {
                rectF6 = new RectF();
                fl1Var.N1 = rectF6;
            }
            rectF6.set(width3, gl.M(f), M11 + width3, gl.M(f) + M12);
            canvas2.drawRoundRect(fl1Var.N1, gl.M(16.0f), gl.M(16.0f), paint4);
            if (fl1Var.S()) {
                canvas2.drawRoundRect(fl1Var.N1, gl.M(16.0f), gl.M(16.0f), paint3);
            }
        } else if (fl1Var.W(y57Var2)) {
            float width4 = (fl1Var.getWidth() - fl1Var.j1) / f4;
            float f18 = fl1Var.T + fl1Var.P;
            if (fl1Var.Y()) {
                float M13 = f18 + gl.M(f);
                rectF = gl.P;
                rectF.set(width4, M13, fl1Var.j1 + width4, fl1Var.f + M13);
            } else {
                float M14 = f18 + gl.M(12.0f);
                rectF = gl.P;
                float f19 = fl1Var.j1;
                rectF.set(width4, M14, width4 + f19, f19 + M14 + fl1Var.L1);
            }
            if (y57Var2 != null && y57Var2.D == 18 && !fl1Var.p1 && (dl1Var = fl1Var.t1) != null && fl1Var.q1 > 0) {
                rectF.bottom = uv6.B(1.0f, fl1Var.r1.c, dl1Var.d.getHeight() - fl1Var.q1, rectF.bottom);
            }
            RectF rectF7 = fl1Var.N1;
            if (rectF7 == null) {
                rectF7 = new RectF();
                fl1Var.N1 = rectF7;
            }
            rectF7.set(rectF);
            if (y57Var2 == null || (!((i3 = y57Var2.D) == 33 || i3 == 35) || fl1Var.Z1 == null)) {
                canvas2.drawRoundRect(fl1Var.N1, gl.M(f6), gl.M(f6), paint4);
                if (fl1Var.S()) {
                    canvas2.drawRoundRect(fl1Var.N1, gl.M(f6), gl.M(f6), paint3);
                }
            } else {
                float M15 = gl.M(16.0f);
                float[] fArr = fl1Var.n2;
                Arrays.fill(fArr, M15);
                float M16 = gl.M(f2);
                fArr[7] = M16;
                fArr[6] = M16;
                fArr[5] = M16;
                fArr[4] = M16;
                fl1Var.m2.rewind();
                fl1Var.m2.addRoundRect(fl1Var.N1, fArr, Path.Direction.CW);
                canvas2.drawPath(fl1Var.m2, paint4);
                if (fl1Var.S()) {
                    canvas2.drawPath(fl1Var.m2, paint3);
                }
            }
        }
        if (i >= 0) {
            paint4.setAlpha(i);
            paint3.setAlpha(i2);
        }
    }

    public final void J(Canvas canvas) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        if (tL_messageActionStarGiftOnchainOffer == null || this.g2 == null || !(tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            return;
        }
        ImageReceiver imageReceiver = this.J;
        float M = imageReceiver.L0 + imageReceiver.N0 + gl.M(10.0f) + gl.M(1.9805f);
        int M2 = (int) ((M + gl.M(48.0f)) - gl.M(40.800003f));
        int M3 = (int) ((imageReceiver.M0 - gl.M(10.0f)) - gl.M(1.7f));
        this.g2.setBounds(M2 - gl.M(39.0f), M3, M2, gl.M(42.6f) + M3);
        this.g2.draw(canvas);
    }

    public final void K(Canvas canvas) {
        float f;
        float f2;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f3 = 2.0f;
        canvas2.translate(this.k0 / 2.0f, getPaddingTop());
        canvas2.save();
        canvas2.translate(this.U, this.T);
        StaticLayout staticLayout = this.N;
        gm.drawAnimatedEmojis(canvas2, staticLayout, this.s0, 0.0f, this.q0, 0.0f, 0.0f, 0.0f, 1.0f, staticLayout != null ? O(staticLayout.getPaint().getColor()) : null);
        canvas2.restore();
        float f4 = 4.0f;
        if (T()) {
            canvas2.save();
            float width = getWidth();
            mxa mxaVar = this.I0;
            canvas2.translate((width - mxaVar.T.f) / 2.0f, mxaVar.p ? gl.M(4.0f) : gl.M(16.0f) + this.T + this.P);
            this.I0.c(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
        s0c s0cVar = this.o0;
        kqb kqbVar = this.h1;
        if (s0cVar != null) {
            float alpha = getAlpha();
            if (kqbVar != null) {
                kqbVar.b(this.v0, this.u0 + 0.0f, getMeasuredWidth(), this.w0);
            } else {
                pqb.q(this.v0, this.u0 + 0.0f, getMeasuredWidth(), this.w0);
            }
            this.o0.c(canvas, getWidth(), this.k0, 0.0f, 1.0f, alpha, this.n0);
            canvas2 = canvas;
        }
        ArrayList arrayList = this.Y1;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (kqbVar != null) {
            kqbVar.b(this.v0, this.u0 + gl.M(4.0f), getMeasuredWidth(), this.w0);
        } else {
            pqb.q(this.v0, this.u0 + gl.M(4.0f), getMeasuredWidth(), this.w0);
        }
        float width2 = (getWidth() - this.j1) / 2.0f;
        float M = gl.M(4.0f) + gl.M(4.0f) + this.T + this.P + this.f;
        float M2 = (this.j1 - gl.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            wo0 wo0Var = (wo0) arrayList.get(i);
            float b = wo0Var.b();
            float M3 = ((gl.M(f4) + M2) * i) + width2;
            float f5 = M3 + M2;
            RectF rectF = this.d1;
            rectF.set(M3, M, f5, wo0Var.f + M);
            canvas2.save();
            if (b != 1.0f) {
                f = f4;
                canvas2.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f4;
            }
            float M4 = gl.M(Math.min(6.75f, kha.U0));
            float[] fArr = this.o2;
            Arrays.fill(fArr, M4);
            if ((wo0Var.g & 9) == 9) {
                float M5 = gl.M(kha.U0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((wo0Var.g & 10) == 10) {
                float M6 = gl.M(kha.U0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.p2.rewind();
            this.p2.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas2.drawPath(this.p2, Q("paintChatActionBackground"));
            if (S()) {
                canvas2.drawPath(this.p2, pqb.h2);
            }
            canvas2.save();
            canvas2.clipPath(this.p2);
            hf0 hf0Var = wo0Var.s;
            if (hf0Var != null) {
                int i2 = (int) M;
                hf0Var.setBounds((int) M3, i2, (int) f5, wo0Var.f + i2);
                wo0Var.s.setAlpha(ep7.d4);
                wo0Var.s.draw(canvas2);
            }
            canvas2.restore();
            canvas2.save();
            float M7 = wo0Var.t != null ? gl.M(26.0f) : 0;
            float z = dp1.z(M2 - (wo0Var.h.j() + (wo0Var.t != null ? gl.M(f) : 0)), M7, f3, M3);
            Drawable drawable = wo0Var.t;
            if (drawable != null) {
                int i3 = (int) z;
                f2 = f3;
                drawable.setBounds(i3, (int) (((wo0Var.f - gl.M(24.0f)) / f3) + M), gl.M(24.0f) + i3, gl.M(24.0f) + ((int) (((wo0Var.f - gl.M(24.0f)) / f2) + M)));
                wo0Var.t.setAlpha(wo0Var.m ? 128 : ep7.d4);
                wo0Var.t.draw(canvas2);
                z += M7;
            } else {
                f2 = f3;
            }
            wo0Var.h.p = Math.max(1, (((int) M2) - gl.M(15.0f)) - r6);
            wo0Var.h.f(canvas2, z, (gl.M(40.0f) / f2) + M, wo0Var.m ? 0.5f : 1.0f);
            canvas2.restore();
            canvas2.restore();
            i++;
            f4 = f;
            f3 = f2;
        }
    }

    public final void L(Canvas canvas, boolean z) {
        if (this.s) {
            if (S() && !z) {
                return;
            }
            if (!S() && z) {
                return;
            }
        }
        N(canvas, z, null);
    }

    @Override // tq3
    public final void M(String str) {
        TLRPC.PhotoSize photoSize;
        y57 y57Var = this.Q0;
        if (y57Var == null || y57Var.D != 11) {
            return;
        }
        int size = y57Var.p0.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                photoSize = null;
                break;
            }
            photoSize = (TLRPC.PhotoSize) y57Var.p0.get(i);
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                break;
            } else {
                i++;
            }
        }
        this.J.Z(this.y0, "g", io5.f(photoSize, y57Var.n0), "50_50_b", this.M, 0L, null, y57Var, 1);
        vq3.q(this.I).v(this);
    }

    public final void N(Canvas canvas, boolean z, Integer num) {
        Canvas canvas2;
        float alpha = z ? getAlpha() : 1.0f;
        if (alpha > 0.0f) {
            kqb kqbVar = this.h1;
            if (kqbVar != null) {
                kqbVar.b(this.v0, this.u0 + gl.M(4.0f), getMeasuredWidth(), this.w0);
            } else {
                pqb.q(this.v0, this.u0 + gl.M(4.0f), getMeasuredWidth(), this.w0);
            }
            y57 y57Var = this.Q0;
            if (y57Var == null || !y57Var.N5()) {
                return;
            }
            f79 f79Var = this.F0;
            f79Var.getClass();
            f79Var.a = 1.0f;
            if (alpha < 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            el1 el1Var = this.x2;
            f79Var.d(canvas2, el1Var.b ? el1Var.c : 1.0f, num);
            if (alpha < 1.0f) {
                canvas2.restore();
            }
        }
    }

    public final ColorFilter O(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.w2 && (porterDuffColorFilter = this.v2) != null) {
            return porterDuffColorFilter;
        }
        this.w2 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.v2 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public final int P(y57 y57Var) {
        int i;
        int i2 = this.i1;
        int i3 = y57Var.D;
        if (i3 == 37) {
            i2 = gl.M(52.0f);
        } else if (i3 == 21 || Y()) {
            i2 = gl.M(78.0f);
        }
        if (X() || (i = y57Var.D) == 34 || i == 35) {
            return 0;
        }
        return i2;
    }

    public Paint Q(String str) {
        kqb kqbVar = this.h1;
        Paint d = kqbVar != null ? kqbVar.d(str) : null;
        return d != null ? d : pqb.T0(str);
    }

    public final float R(y57 y57Var) {
        ce7 s1;
        String str;
        if (y57Var == null) {
            return 1.0f;
        }
        try {
            if (y57Var.D == 22 && (str = (s1 = ce7.s1(this.I)).J2) != null && TextUtils.equals(y57Var.k.action.wallpaper.uploadingImage, str)) {
                return s1.K2.r;
            }
            return 1.0f;
        } catch (Exception e) {
            yc4.g(e, true);
            return 1.0f;
        }
    }

    public final boolean S() {
        if (this.W0 != null) {
            return false;
        }
        kqb kqbVar = this.h1;
        return kqbVar != null ? kqbVar.g() : pqb.b1();
    }

    public final boolean T() {
        mxa mxaVar = this.I0;
        return (mxaVar == null || mxaVar.Q == null) ? false : true;
    }

    public final boolean U() {
        TLRPC.Message message;
        y57 y57Var = this.Q0;
        return (y57Var == null || (message = y57Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer)) ? false : true;
    }

    public final void V() {
        cl1 cl1Var = this.g1;
        if (cl1Var != null && cl1Var.h()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean W(y57 y57Var) {
        if (y57Var == null) {
            return false;
        }
        int i = y57Var.D;
        return i == 30 || i == 18 || i == 25 || Y();
    }

    public final boolean X() {
        TLRPC.Message message;
        y57 y57Var = this.Q0;
        return (y57Var == null || (message = y57Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? false : true;
    }

    public final boolean Y() {
        y57 y57Var;
        int i;
        if (T() || this.P0 != null || (i = (y57Var = this.Q0).D) == 31 || i == 37 || i == 33 || i == 35 || i == 34 || i == 21 || i == 22 || y57Var.y4()) {
            return true;
        }
        TLRPC.Message message = this.Q0.k;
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
        y57 y57Var = this.Q0;
        if (y57Var == null) {
            return false;
        }
        TLRPC.Message message = y57Var.k;
        TLRPC.MessageAction messageAction = message.action;
        if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
            return cec.D(ce7.s1(this.I).X1(Long.valueOf(this.Q0.k.from_id.user_id)));
        }
        return false;
    }

    @Override // ol5
    public final boolean a() {
        return false;
    }

    public final boolean b0() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        if (tL_messageActionStarGiftOnchainOffer == null || !this.d2) {
            return false;
        }
        long j = tL_messageActionStarGiftOnchainOffer.offer_id;
        Long l = (Long) qu7.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && qu7.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.I;
        return qu7.k(i, j) || qu7.m(i, j);
    }

    @Override // ol5
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        cl1 cl1Var = this.g1;
        if (cl1Var != null) {
            cl1Var.y(this, reactionCount, z, f, f2);
        }
    }

    public final CharSequence c0(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = qu7.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = sc6.M0(2131749512, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = sc6.M0(2131749511, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = sc6.M0(2131749516, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.I).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? sc6.M0(2131749514, null) : max == 0 ? sc6.M0(2131749513, null) : gl.T2(sc6.a0(null, null, 2131749550, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
        if (this.g1 == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        String url = ((URLSpan) characterStyle).getURL();
        if (url.startsWith("task")) {
            this.g1.n(this, this.Q0.N1(), Integer.parseInt(url.substring(5)));
            return;
        }
        if (url.startsWith("topic")) {
            URLSpan uRLSpan = this.y;
            if (uRLSpan instanceof xac) {
                TLObject tLObject = ((xac) uRLSpan).c;
                if (tLObject instanceof TLRPC.TL_forumTopic) {
                    pp4.n(this.g1.w(), -this.g1.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("invite")) {
            URLSpan uRLSpan2 = this.y;
            if (uRLSpan2 instanceof xac) {
                TLObject tLObject2 = ((xac) uRLSpan2).c;
                if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                    this.g1.x((TLRPC.TL_chatInviteExported) tLObject2);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("game")) {
            this.g1.B(this, this.Q0.N1());
        } else if (url.startsWith("http")) {
            n01.u(getContext(), url);
        } else {
            this.g1.I(Long.parseLong(url));
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        y57 y57Var;
        if (i == ep7.m1) {
            setSpoilersSuppressed(false);
            return;
        }
        if (i == ep7.l4 || i == ep7.L3) {
            invalidate();
            return;
        }
        if (i == ep7.l1) {
            setSpoilersSuppressed(true);
            return;
        }
        if (i == ep7.Y2 || i == ep7.H3 || i == ep7.Z2) {
            y57 y57Var2 = this.Q0;
            if (y57Var2 != null) {
                i0(y57Var2, true);
                return;
            }
            return;
        }
        if (i == ep7.y0) {
            if (!Objects.equals(objArr[0], pdc.h(this.I).c0) || (y57Var = this.Q0) == null) {
                return;
            }
            i0(y57Var, true);
            return;
        }
        if (i == ep7.d4 && U()) {
            this.s2 = null;
            this.W = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.U1) {
            return super.drawChild(canvas, view, j);
        }
        float a = this.n.a(0.02f);
        canvas.save();
        canvas.scale(a, a, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e0() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
        y57 y57Var = this.Q0;
        TLRPC.MessageAction messageAction = y57Var.k.action;
        tL_premiumGiftOption.amount = messageAction.amount;
        tL_premiumGiftOption.months = messageAction.months;
        tL_premiumGiftOption.currency = messageAction.currency;
        String str = null;
        if (y57Var != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !Z()) {
            str = ((TLRPC.TL_messageActionGiftCode) this.Q0.k.action).slug;
        }
        if (this.g1 != null) {
            gl.d3(new tu0(this, tL_premiumGiftOption, str));
        }
    }

    public final void f0() {
        TLRPC.Message message;
        y57 y57Var = this.Q0;
        if (y57Var == null || (message = y57Var.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        boolean z = messageAction instanceof TLRPC.TL_messageActionGiftStars;
        f9b f9bVar = this.e0;
        if (z) {
            Context context = getContext();
            TLRPC.Message message2 = this.Q0.k;
            int i = message2.date;
            TLRPC.Peer peer = message2.from_id;
            TLRPC.Peer peer2 = message2.peer_id;
            TLRPC.TL_messageActionGiftStars tL_messageActionGiftStars = (TLRPC.TL_messageActionGiftStars) message2.action;
            kqb kqbVar = f9bVar.J;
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
            b2b.k1(context, false, 0L, this.I, starsTransaction, kqbVar);
            return;
        }
        if (messageAction instanceof TLRPC.TL_messageActionPrizeStars) {
            Context context2 = getContext();
            TLRPC.Message message3 = this.Q0.k;
            int i2 = message3.date;
            TLRPC.Peer peer3 = message3.from_id;
            TLRPC.Peer peer4 = message3.peer_id;
            TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) message3.action;
            kqb kqbVar2 = f9bVar.J;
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
            b2b.k1(context2, false, 0L, this.I, starsTransaction2, kqbVar2);
            return;
        }
        if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
            Context context3 = getContext();
            TLRPC.Message message4 = this.Q0.k;
            int i3 = message4.date;
            TLRPC.Peer peer5 = message4.from_id;
            TLRPC.Peer peer6 = message4.peer_id;
            TLRPC.TL_messageActionGiftTon tL_messageActionGiftTon = (TLRPC.TL_messageActionGiftTon) message4.action;
            kqb kqbVar3 = f9bVar.J;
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
            b2b.k1(context3, false, 0L, this.I, starsTransaction3, kqbVar3);
            return;
        }
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            if (((TLRPC.TL_messageActionStarGift) messageAction).forceIn) {
                return;
            }
            kxa kxaVar = new kxa(getContext(), this.I, y57.B0(this.Q0.k), this.h1, null);
            kxaVar.m2(this.Q0, null);
            kxaVar.show();
            return;
        }
        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
            if (!((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift.burned) {
                kxa kxaVar2 = new kxa(getContext(), this.I, y57.B0(this.Q0.k), this.h1, null);
                kxaVar2.m2(this.Q0, null);
                kxaVar2.show();
                return;
            } else {
                e S = LaunchActivity.S();
                if (S != null) {
                    ks2.v(null, 2131743527, e31.b0(S), org.telegram.messenger.beta.R.raw.fire_on, 36);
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
                    kxa kxaVar3 = new kxa(getContext(), this.I, 0L, this.h1, null);
                    kxaVar3.n2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    kxaVar3.show();
                }
            }
        }
    }

    public final boolean g0(float f, float f2, in1 in1Var) {
        if (U() && !this.Q0.O3() && !this.Q0.k.premiumEffectWasPlayed) {
            float y = getY() + getPaddingTop() + getWalletActionTop();
            if (y >= f && y + gl.M(140.0f) <= f2) {
                trc trcVar = this.J0;
                j49 j49Var = trcVar.l;
                if (trcVar.i0 && trcVar.j0 == null) {
                    trcVar.i0 = false;
                    trcVar.k0 = in1Var;
                    trcVar.K.e(true, 0.0f);
                    trcVar.M = false;
                    trcVar.N = 0L;
                    trcVar.b();
                    trcVar.g();
                    trcVar.t = 18.0f;
                    trcVar.u.f();
                    j49Var.O(true, 0.0f);
                    j49Var.start();
                    trcVar.H = true;
                    float f3 = trcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    trcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    trcVar.j0.setInterpolator(t43.h);
                    trcVar.j0.addUpdateListener(new sm1(trcVar, f3, (byte) 8));
                    trcVar.j0.addListener(new epb(trcVar, (byte) 24));
                    trcVar.j0.start();
                    trcVar.a.invalidate();
                    this.Q0.k.premiumEffectWasPlayed = true;
                    rg7.a0(this.I).Z1(y57.B0(this.Q0.k), this.Q0.k);
                    return true;
                }
            }
        }
        return false;
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // jf0
    public int getBoundsLeft() {
        if (T()) {
            int width = ((int) (getWidth() - (this.I0.T.f + gl.M(8.0f)))) / 2;
            return this.I0.p ? width : Math.min(this.b1, width);
        }
        if (W(this.Q0)) {
            return km8.g(getWidth(), this.j1, 2, this.k0 / 2);
        }
        int i = this.b1;
        ImageReceiver imageReceiver = this.J;
        if (imageReceiver != null && imageReceiver.R0) {
            i = Math.min((int) imageReceiver.L0, i);
        }
        return (this.k0 / 2) + i;
    }

    @Override // jf0
    public int getBoundsRight() {
        if (T()) {
            int M = ((int) ((this.I0.T.f + gl.M(8.0f)) + getWidth())) / 2;
            return this.I0.p ? M : Math.max(this.c1, M);
        }
        if (W(this.Q0)) {
            return ((getWidth() + this.j1) / 2) + (this.k0 / 2);
        }
        int i = this.c1;
        ImageReceiver imageReceiver = this.J;
        if (imageReceiver != null && imageReceiver.R0) {
            i = Math.max((int) imageReceiver.w(), i);
        }
        return (this.k0 / 2) + i;
    }

    @Override // ol5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    public q57 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.R0;
    }

    public cl1 getDelegate() {
        return this.g1;
    }

    @Override // ol5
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

    @Override // ol5
    public y57 getMessageObject() {
        return this.Q0;
    }

    @Override // tq3
    public int getObserverTag() {
        return this.x;
    }

    public ImageReceiver getPhotoImage() {
        return this.J;
    }

    public f79 getReactionsLayout() {
        return this.F0;
    }

    @Override // ol5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public el1 getTransitionParams() {
        return this.x2;
    }

    public float getWalletSlidingOffset() {
        return this.N0;
    }

    public final void h0(int i, boolean z, boolean z2) {
        int i2 = this.R0;
        if (i2 == i || i2 / 3600 == i / 3600) {
            return;
        }
        String M0 = z ? i == 2147483646 ? sc6.M0(2131748238, "MessageScheduledUntilOnline") : sc6.a0("MessageScheduledOn", null, 2131748274, sc6.u(i, false)) : sc6.u(i, false);
        this.R0 = i;
        CharSequence charSequence = this.S0;
        if (charSequence == null || !TextUtils.equals(M0, charSequence)) {
            this.S0 = M0;
            this.s2 = null;
            l0(z2);
        }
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
    public final void i0(y57 y57Var, boolean z) {
        StaticLayout staticLayout;
        TLRPC.TL_messageReactions tL_messageReactions;
        kqb kqbVar;
        int i;
        ImageReceiver imageReceiver;
        int i2;
        kqb kqbVar2;
        int i3;
        String str;
        y57 y57Var2;
        String str2;
        TLRPC.Document document;
        TLRPC.Document document2;
        String str3;
        ArrayList<TLRPC.TL_stickerPack> arrayList;
        y57 y57Var3;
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
        s0c s0cVar;
        int i8;
        int paddingTop;
        int i9;
        TLRPC.Message message;
        String l;
        String str4;
        ActivityManager activityManager;
        y57 y57Var4 = y57Var;
        if (y57Var4 != null) {
            if (this.Q0 != y57Var4 && this.N0 != 0.0f) {
                setWalletSlidingOffset(0.0f);
            }
            y57 y57Var5 = this.Q0;
            if (y57Var5 != y57Var4) {
                this.r = null;
            }
            TLRPC.Message message2 = y57Var4.k;
            if ((message2 == null || !(message2.action instanceof TLRPC.TL_messageActionGramTransfer) || this.b2 == message2.send_state) && y57Var5 == y57Var4 && (((staticLayout = this.N) == null || TextUtils.equals(staticLayout.getText(), y57Var4.v)) && !((!this.E0 && y57Var4.C != null) || z || y57Var4.D == 21 || y57Var4.M1))) {
                return;
            }
            boolean z4 = g11.a;
            ArrayList arrayList2 = this.Y1;
            arrayList2.clear();
            this.Z1 = null;
            this.c2 = null;
            this.s2 = null;
            y57 y57Var6 = this.Q0;
            byte b = 1;
            boolean z5 = y57Var6 == null || y57Var6.m1 != y57Var4.m1;
            if (y57Var6 != null) {
                y57Var4.o1 = y57Var6.o1;
            }
            if (!z5 && y57Var6 != null && U()) {
                y57Var4.k.premiumEffectWasPlayed |= this.Q0.k.premiumEffectWasPlayed;
            }
            this.Q0 = y57Var4;
            boolean U = U();
            kqb kqbVar3 = this.h1;
            if (U && this.J0 == null) {
                trc trcVar = new trc(this, kqbVar3);
                this.J0 = trcVar;
                trcVar.s0 = new yk1(this, b);
                trcVar.n(this.K0);
            }
            trc trcVar2 = this.J0;
            if (trcVar2 != null) {
                boolean U2 = U();
                fl1 fl1Var = trcVar2.a;
                trcVar2.n = U2;
                if (U2 && trcVar2.m == null && !trcVar2.o && km8.A(fl1Var) && kha.o() != 0 && (activityManager = (ActivityManager) fl1Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                    src srcVar = new src(trcVar2, fl1Var.getContext(), new prc(trcVar2, (byte) 1));
                    trcVar2.m = srcVar;
                    fl1Var.addView(srcVar, new ViewGroup.LayoutParams(gl.M(42.0f), gl.M(42.0f)));
                }
                src srcVar2 = trcVar2.m;
                if (srcVar2 != null) {
                    srcVar2.setVisibility((!U2 || trcVar2.o) ? 8 : 0);
                    trcVar2.m.setPaused(!U2 || trcVar2.o);
                }
                if (!U2) {
                    trcVar2.f();
                    trcVar2.k();
                }
            }
            TLRPC.Message message3 = y57Var4.k;
            int i10 = this.I;
            if (message3 != null && (message3.action instanceof TLRPC.TL_messageActionGramTransfer)) {
                ce7 s1 = ce7.s1(i10);
                long n = fg3.n(y57Var4.k.peer_id);
                if (cec.C(n)) {
                    l = sc6.M0(2131742594, null);
                } else if (y57Var4.k.peer_id == null) {
                    str4 = null;
                    trc trcVar3 = this.J0;
                    boolean O3 = y57Var4.O3();
                    TLRPC.Message message4 = y57Var4.k;
                    trcVar3.m(O3, (TLRPC.TL_messageActionGramTransfer) message4.action, str4, message4.send_state, z5, !message4.premiumEffectWasPlayed);
                    this.b2 = y57Var4.k.send_state;
                } else {
                    l = fg3.l(s1.b2(n));
                }
                str4 = l;
                trc trcVar32 = this.J0;
                boolean O32 = y57Var4.O3();
                TLRPC.Message message42 = y57Var4.k;
                trcVar32.m(O32, (TLRPC.TL_messageActionGramTransfer) message42.action, str4, message42.send_state, z5, !message42.premiumEffectWasPlayed);
                this.b2 = y57Var4.k.send_state;
            }
            y57Var4.M1 = false;
            this.E0 = y57Var4.C != null;
            vq3.q(i10).v(this);
            this.W = 0;
            this.H = false;
            dl1 dl1Var = this.t1;
            if (dl1Var != null && z5) {
                gm.release(dl1Var.i, dl1Var.h);
                this.t1 = null;
                this.o1 = false;
            }
            if (z5 || y57Var4.H) {
                y57Var4.H = false;
                TLRPC.Message message5 = y57Var4.k;
                boolean z6 = (message5 == null || (tL_messageReactions = message5.reactions) == null || !tL_messageReactions.reactions_as_tags) ? false : true;
                boolean N5 = y57Var4.N5();
                f79 f79Var = this.F0;
                if (N5) {
                    f79Var.r(y57Var4, z6, kqbVar3);
                } else {
                    f79Var.r(null, false, kqbVar3);
                }
            }
            int i11 = y57Var4.D;
            lhb lhbVar = this.P0;
            if (i11 == 32) {
                if (lhbVar == null) {
                    lhb lhbVar2 = new lhb(i10, this, kqbVar3);
                    this.P0 = lhbVar2;
                    if (this.j2) {
                        lhbVar2.d.M(lhbVar2.b);
                    }
                }
                this.P0.c(y57Var4);
            } else if (lhbVar != null) {
                lhbVar.d.M(null);
                this.P0 = null;
            }
            if (this.I0 == null && (message = y57Var4.k) != null && (message.action instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                mxa mxaVar = new mxa(i10, kqbVar3, this);
                this.I0 = mxaVar;
                if (this.j2) {
                    mxaVar.a();
                }
            }
            mxa mxaVar2 = this.I0;
            if (mxaVar2 != null) {
                mxaVar2.f(y57Var4, !z5);
            }
            ImageReceiver imageReceiver5 = this.J;
            imageReceiver5.N(0);
            imageReceiver5.e();
            if (y57Var4.D != 22) {
                this.K = null;
            }
            if (y57Var4.J0 != -1) {
                g1f.b(this, 0.02f, 1.2f);
                this.l2 = Math.max(gl.M(250.0f), jh5.a(y57Var4.v, (TextPaint) Q("paintChatActionText")));
                mu8 O0 = yf1.O0(y57Var4.v);
                if (O0 != null) {
                    O0.g = this;
                }
            } else {
                setStateListAnimator(null);
                this.l2 = 0;
            }
            boolean y4 = y57Var4.y4();
            rb0 rb0Var = this.M;
            if (y4) {
                TLRPC.User X1 = ce7.s1(i10).X1(Long.valueOf(y57Var4.k.media.user_id));
                rb0Var.q(X1);
                TL_stories.StoryItem storyItem = y57Var4.k.media.storyItem;
                if (storyItem == null || !storyItem.noforwards) {
                    i9b.x(imageReceiver5, storyItem);
                } else {
                    imageReceiver5.V(X1, rb0Var, null, true, 0, true);
                }
                imageReceiver5.q0((int) (this.i1 / 2.0f));
            } else {
                int i12 = y57Var4.D;
                RadialProgress2 radialProgress22 = this.K1;
                if (i12 != 22) {
                    ImageReceiver imageReceiver6 = imageReceiver5;
                    if (i12 == 21) {
                        imageReceiver6.q0((int) (this.i1 / 2.0f));
                        imageReceiver6.v0 = true;
                        imageReceiver6.h1 = null;
                        TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) y57Var4.k.action;
                        TLRPC.VideoSize y = tc4.y(1000, tL_messageActionSuggestProfilePhoto.photo.video_sizes);
                        ArrayList<TLRPC.VideoSize> arrayList3 = tL_messageActionSuggestProfilePhoto.photo.video_sizes;
                        io5 j = (arrayList3 == null || arrayList3.isEmpty()) ? null : io5.j(y, tL_messageActionSuggestProfilePhoto.photo);
                        TLRPC.Photo photo = y57Var4.k.action.photo;
                        if (y57Var4.I1 == null) {
                            int size = y57Var4.p0.size();
                            for (int i13 = 0; i13 < size; i13++) {
                                photoSize2 = (TLRPC.PhotoSize) y57Var4.p0.get(i13);
                                if (photoSize2 instanceof TLRPC.TL_photoStrippedSize) {
                                    break;
                                }
                            }
                        }
                        photoSize2 = null;
                        TLRPC.PhotoSize x = tc4.x(y57Var4.p0, 1000, false, null, false);
                        if (x == null) {
                            kqbVar = kqbVar3;
                            i = i10;
                            z3 = false;
                            f = 1.0f;
                            radialProgress2 = radialProgress22;
                        } else if (y != null) {
                            i = i10;
                            z3 = false;
                            kqbVar = kqbVar3;
                            f = 1.0f;
                            radialProgress2 = radialProgress22;
                            imageReceiver6.Y(j, "g", io5.i(x, photo), "150_150", io5.f(photoSize2, y57Var4.n0), "50_50_b", y57Var4.I1, 0L, null, y57Var, 0);
                            y57Var4 = y57Var;
                            imageReceiver6 = imageReceiver6;
                        } else {
                            kqbVar = kqbVar3;
                            i = i10;
                            z3 = false;
                            f = 1.0f;
                            radialProgress2 = radialProgress22;
                            imageReceiver6.Z(io5.i(x, photo), "150_150", io5.f(photoSize2, y57Var4.n0), "50_50_b", y57Var4.I1, 0L, null, y57Var4, 0);
                        }
                        imageReceiver6.v0 = z3;
                        yo5 yo5Var = (yo5) ce7.s1(i).n4.get(y57Var4.k.local_id);
                        if (yo5Var == null || yo5Var.X == f) {
                            boolean z7 = !z5;
                            radialProgress2.o(z7, f);
                            radialProgress2.setIcon(4, z7, z7);
                        } else {
                            boolean z8 = !z5;
                            radialProgress2.setIcon(3, z8, z8);
                        }
                    } else {
                        kqbVar = kqbVar3;
                        i = i10;
                        byte b2 = 2;
                        if (i12 == 31 || i12 == 33 || i12 == 30 || i12 == 18 || i12 == 25 || i12 == 35) {
                            imageReceiver6.q0(0);
                            TLRPC.MessageAction messageAction2 = y57Var4.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                long g = ce7.s1(i).l4.O.g(TimeUnit.SECONDS);
                                if (tL_messageActionNoForwardsRequest.expired) {
                                    imageReceiver = imageReceiver6;
                                } else {
                                    imageReceiver = imageReceiver6;
                                    if (y57Var4.k.date + g >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                        z2 = false;
                                        this.a2 = z2;
                                        if (!y57Var4.N3() || tL_messageActionNoForwardsRequest.expired || this.a2) {
                                            i7 = 8;
                                        } else {
                                            ArrayList arrayList4 = new ArrayList();
                                            i7 = 8;
                                            arrayList4.add(new gq0[]{new iq0(7, 2131751371, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new iq0(8, 2131751372, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                                            this.Z1 = new dd((gq0[][]) arrayList4.toArray(new gq0[arrayList4.size()][]), 0, b2);
                                        }
                                        document = null;
                                        str2 = null;
                                        y57Var2 = null;
                                        y57Var3 = null;
                                        i2 = i7;
                                        i3 = i;
                                        kqbVar2 = kqbVar;
                                    }
                                }
                                z2 = true;
                                this.a2 = z2;
                                if (y57Var4.N3()) {
                                }
                                i7 = 8;
                                document = null;
                                str2 = null;
                                y57Var2 = null;
                                y57Var3 = null;
                                i2 = i7;
                                i3 = i;
                                kqbVar2 = kqbVar;
                            } else {
                                imageReceiver = imageReceiver6;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                    TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction2;
                                    TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                                    if (starGift != null) {
                                        document5 = svb.e(starGift);
                                        i2 = 8;
                                        my4 my4Var = this.T0;
                                        if (my4Var == null) {
                                            kqbVar2 = kqbVar;
                                            my4Var = new my4(this, kqbVar2, false);
                                            this.T0 = my4Var;
                                        } else {
                                            kqbVar2 = kqbVar;
                                        }
                                        my4Var.d((TL_stars.starGiftAttributeBackdrop) wza.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                        this.T0.e((TL_stars.starGiftAttributePattern) wza.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                                    } else {
                                        i2 = 8;
                                        kqbVar2 = kqbVar;
                                        document5 = null;
                                    }
                                    this.a2 = tL_messageActionStarGiftPurchaseOffer.expires_at < ConnectionsManager.getInstance(i).getCurrentTime();
                                    if (!y57Var4.N3() && !tL_messageActionStarGiftPurchaseOffer.accepted && !tL_messageActionStarGiftPurchaseOffer.declined && !this.a2) {
                                        ArrayList arrayList5 = new ArrayList();
                                        arrayList5.add(new gq0[]{new iq0(5, 2131749668, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new iq0(6, 2131749678, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                                        this.Z1 = new dd((gq0[][]) arrayList5.toArray(new gq0[arrayList5.size()][]), 0, b2);
                                    }
                                    document = document5;
                                    i3 = i;
                                } else {
                                    i2 = 8;
                                    kqbVar2 = kqbVar;
                                    if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                                        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction2;
                                        TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer.gift;
                                        if (starGift2 != null) {
                                            document4 = svb.e(starGift2);
                                            my4 my4Var2 = this.T0;
                                            if (my4Var2 == null) {
                                                my4Var2 = new my4(this, kqbVar2, false);
                                                this.T0 = my4Var2;
                                            }
                                            my4Var2.d((TL_stars.starGiftAttributeBackdrop) wza.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                            this.T0.e((TL_stars.starGiftAttributePattern) wza.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class));
                                        } else {
                                            document4 = null;
                                        }
                                        this.c2 = tL_messageActionStarGiftOnchainOffer;
                                        i3 = i;
                                        boolean i14 = qu7.i(i3, tL_messageActionStarGiftOnchainOffer);
                                        this.d2 = i14;
                                        this.e2 = -1;
                                        this.a2 = !i14;
                                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                            sy4 sy4Var = this.g2;
                                            if (sy4Var == null) {
                                                sy4Var = new sy4(this, 0.85f);
                                                this.g2 = sy4Var;
                                            }
                                            if (!tL_messageActionStarGiftOnchainOffer.buyer && (tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled)) {
                                                sy4Var.f(-698031);
                                                this.g2.h(10, sc6.M0(2131749530, null), false);
                                            } else {
                                                sy4Var.e((TL_stars.starGiftAttributeBackdrop) wza.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class), false, false);
                                                this.g2.h(9, "#".concat(sc6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                                            }
                                        }
                                    } else {
                                        i3 = i;
                                        if (!(messageAction2 instanceof TLRPC.TL_messageActionSetChatTheme)) {
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                                TL_stars.StarGift starGift3 = ((TLRPC.TL_messageActionStarGift) messageAction2).gift;
                                                if (starGift3 != null) {
                                                    document3 = starGift3.sticker;
                                                    y57Var3 = y57Var4;
                                                    document = document3;
                                                    str2 = null;
                                                    y57Var2 = null;
                                                }
                                                document3 = null;
                                                y57Var3 = y57Var4;
                                                document = document3;
                                                str2 = null;
                                                y57Var2 = null;
                                            } else {
                                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction2;
                                                    if (tL_messageActionStarGiftUnique.refunded) {
                                                        TL_stars.StarGift starGift4 = tL_messageActionStarGiftUnique.gift;
                                                        if (starGift4 != null) {
                                                            document3 = starGift4.getDocument();
                                                            y57Var3 = y57Var4;
                                                            document = document3;
                                                            str2 = null;
                                                            y57Var2 = null;
                                                        }
                                                        document3 = null;
                                                        y57Var3 = y57Var4;
                                                        document = document3;
                                                        str2 = null;
                                                        y57Var2 = null;
                                                    }
                                                }
                                                if (messageAction2 instanceof TLRPC.TL_messageActionGiftTon) {
                                                    str = pdc.h(i3).d0;
                                                    if (str == null) {
                                                        ot6.d0(i3).E();
                                                        return;
                                                    }
                                                } else {
                                                    str = pdc.h(i3).c0;
                                                    if (str == null) {
                                                        ot6.d0(i3).B();
                                                        return;
                                                    }
                                                }
                                                String str5 = str;
                                                TLRPC.TL_messages_stickerSet q0 = ot6.d0(i3).q0(str5);
                                                ?? r4 = q0;
                                                if (q0 == null) {
                                                    r4 = ot6.d0(i3).o0(str5);
                                                }
                                                if (r4 != 0) {
                                                    TLRPC.MessageAction messageAction3 = y57Var4.k.action;
                                                    int i15 = messageAction3.months;
                                                    if (y57Var4.D == 30) {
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
                                                        String str7 = (String) y2.get(Integer.valueOf(i15));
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
                                                        y57Var3 = r4;
                                                        document = document2;
                                                    } else {
                                                        document = r4.documents.get(0);
                                                        y57Var3 = r4;
                                                    }
                                                    str2 = str5;
                                                    y57Var2 = y57Var3;
                                                } else {
                                                    y57Var2 = r4;
                                                    str2 = str5;
                                                    document = null;
                                                    y57Var3 = null;
                                                }
                                            }
                                            if (!this.l0 && this.f0 && this.j0 && (this.g0 || this.h0 || this.i0)) {
                                                this.m0 = gl.M(33.0f);
                                                s0c s0cVar2 = this.o0;
                                                if (s0cVar2 == null) {
                                                    s0cVar2 = new s0c(i3, this, kqbVar2, true);
                                                    this.o0 = s0cVar2;
                                                    s0cVar2.s = new yk1(this, (byte) 3);
                                                }
                                                if (!s0cVar2.e(this.Q0)) {
                                                    this.o0.b();
                                                    this.o0 = null;
                                                    this.m0 = 0;
                                                } else if (this.j2) {
                                                    this.o0.a();
                                                }
                                                i8 = 0;
                                            } else {
                                                s0cVar = this.o0;
                                                if (s0cVar != null) {
                                                    s0cVar.b();
                                                    this.o0 = null;
                                                }
                                                i8 = 0;
                                                this.m0 = 0;
                                            }
                                            paddingTop = getPaddingTop();
                                            i9 = this.m0;
                                            if (paddingTop != i9) {
                                                setPadding(i8, i9, i8, i8);
                                            }
                                            this.U1.setVisibility((W(y57Var) || T()) ? i2 : i8);
                                            pp4.b(y57Var4);
                                            requestLayout();
                                        }
                                        TL_stars.StarGift starGift5 = ((TLRPC.TL_chatThemeUniqueGift) ((TLRPC.TL_messageActionSetChatTheme) messageAction2).theme).gift;
                                        if (starGift5 != null) {
                                            document4 = svb.e(starGift5);
                                            my4 my4Var3 = this.T0;
                                            if (my4Var3 == null) {
                                                my4Var3 = new my4(this, kqbVar2, false);
                                                this.T0 = my4Var3;
                                            }
                                            my4Var3.d((TL_stars.starGiftAttributeBackdrop) wza.i(starGift5.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                            this.T0.e((TL_stars.starGiftAttributePattern) wza.i(starGift5.attributes, TL_stars.starGiftAttributePattern.class));
                                        } else {
                                            document4 = null;
                                        }
                                    }
                                    document = document4;
                                }
                                str2 = null;
                                y57Var2 = null;
                                y57Var3 = null;
                            }
                            dd ddVar = this.Z1;
                            if (ddVar != null) {
                                int length = ((gq0[][]) ddVar.c).length;
                                int i22 = 0;
                                while (i22 < length) {
                                    int length2 = ((gq0[][]) this.Z1.c)[i22].length;
                                    int i23 = 0;
                                    while (i23 < length2) {
                                        gq0 gq0Var = ((gq0[][]) this.Z1.c)[i22][i23];
                                        wo0 wo0Var = new wo0(new yk1(this, (byte) 2));
                                        wo0Var.j = (iq0) gq0Var;
                                        int c = gq0Var.c();
                                        if (c != 0) {
                                            Drawable drawable = getResources().getDrawable(c);
                                            wo0Var.t = drawable;
                                            i5 = length;
                                            i6 = i22;
                                            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                                        } else {
                                            i5 = length;
                                            i6 = i22;
                                        }
                                        wo0Var.f = gl.M(40.0f);
                                        int i24 = wo0Var.g | 8;
                                        wo0Var.g = i24;
                                        int b3 = svd.b(i24, 1, i23 == 0);
                                        wo0Var.g = b3;
                                        wo0Var.g = svd.b(b3, 2, i23 == 1);
                                        wo0Var.h = new enb(gq0Var.d(), (TextPaint) Q("paintChatBotButton"));
                                        arrayList2.add(wo0Var);
                                        i23++;
                                        length = i5;
                                        i22 = i6;
                                    }
                                    i22++;
                                    length = length;
                                }
                            }
                            this.M1 = y57Var4.n1;
                            this.I1 = document;
                            if (document != null) {
                                ImageReceiver imageReceiver7 = imageReceiver;
                                imageReceiver7.v0 = true;
                                int i25 = y57Var4.D;
                                if (i25 != 31 && i25 != 37 && i25 != 33) {
                                    imageReceiver7.h1 = this.O1;
                                }
                                this.J1 = null;
                                int i26 = 0;
                                while (true) {
                                    if (i26 >= document.video_thumbs.size()) {
                                        break;
                                    }
                                    if ("f".equals(document.video_thumbs.get(i26).type)) {
                                        this.J1 = document.video_thumbs.get(i26);
                                        break;
                                    }
                                    i26++;
                                }
                                if (z5 || y57Var4.D != 18) {
                                    wib f3 = vp3.f(document, pqb.a7, 0.3f, null);
                                    imageReceiver7.M(0);
                                    io5 b4 = io5.b(document);
                                    Locale locale = Locale.US;
                                    imageReceiver7.d0(b4, ck9.k(y57Var4.m1, "160_160_nr_messageId="), f3, "tgs", y57Var3, 1);
                                }
                            } else if (str2 != null) {
                                ot6.d0(i3).e1(str2, false, y57Var2 == null);
                            }
                            if (!this.l0) {
                            }
                            s0cVar = this.o0;
                            if (s0cVar != null) {
                            }
                            i8 = 0;
                            this.m0 = 0;
                            paddingTop = getPaddingTop();
                            i9 = this.m0;
                            if (paddingTop != i9) {
                            }
                            this.U1.setVisibility((W(y57Var) || T()) ? i2 : i8);
                            pp4.b(y57Var4);
                            requestLayout();
                        }
                        if (i12 == 37) {
                            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(((TLRPC.TL_messageActionChangeCommunity) y57Var4.k.action).community_id));
                            imageReceiver6.v0 = true;
                            imageReceiver6.h1 = null;
                            imageReceiver6.q0(gl.M(14.0f));
                            imageReceiver6.N(1);
                            rb0Var.p(M0);
                            imageReceiver6.U(M0, new ge1(getContext(), gl.M(14.0f)), M0);
                        } else if (i12 == 11) {
                            imageReceiver6.v0 = true;
                            imageReceiver6.h1 = null;
                            imageReceiver6.q0(gl.u / 2);
                            imageReceiver6.N(1);
                            rb0Var.j(y57.B0(y57Var4.k), null, null, null);
                            if (y57Var4.k.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                                imageReceiver2 = imageReceiver6;
                                imageReceiver2.d0(null, null, rb0Var, null, y57Var4, 0);
                            } else {
                                imageReceiver2 = imageReceiver6;
                                if (y57Var4.I1 == null) {
                                    int size5 = y57Var4.p0.size();
                                    for (int i27 = 0; i27 < size5; i27++) {
                                        photoSize = (TLRPC.PhotoSize) y57Var4.p0.get(i27);
                                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                            break;
                                        }
                                    }
                                }
                                photoSize = null;
                                TLRPC.PhotoSize x2 = tc4.x(y57Var4.p0, 640, false, null, false);
                                if (x2 != null) {
                                    TLRPC.Photo photo2 = y57Var4.k.action.photo;
                                    if (!photo2.video_sizes.isEmpty()) {
                                        boolean z9 = kha.a;
                                        if (l96.e(2048)) {
                                            TLRPC.VideoSize y3 = tc4.y(1000, photo2.video_sizes);
                                            if (y57Var4.z0 || vq3.q(i).c(4, y3.size)) {
                                                videoSize = y3;
                                                if (videoSize == null) {
                                                    imageReceiver2.Z(io5.j(videoSize, photo2), "g", io5.f(photoSize, y57Var4.n0), "50_50_b", y57Var4.I1, 0L, null, y57Var4, 1);
                                                } else {
                                                    imageReceiver2.Z(io5.f(x2, y57Var4.n0), "150_150", io5.f(photoSize, y57Var4.n0), "50_50_b", y57Var4.I1, 0L, null, y57Var4, 1);
                                                }
                                            } else {
                                                this.y0 = io5.j(y3, photo2);
                                                vq3.q(i).a(tc4.s(null, y3), y57Var4, this);
                                            }
                                        }
                                    }
                                    videoSize = null;
                                    if (videoSize == null) {
                                    }
                                } else {
                                    imageReceiver3 = imageReceiver2;
                                    imageReceiver3.g0(rb0Var);
                                    imageReceiver3.v0(!PhotoViewer.P0(y57Var4), false);
                                }
                            }
                            imageReceiver3 = imageReceiver2;
                            imageReceiver3.v0(!PhotoViewer.P0(y57Var4), false);
                        } else {
                            imageReceiver6.v0 = true;
                            imageReceiver6.h1 = null;
                            imageReceiver6.g0(null);
                        }
                    }
                    i3 = i;
                    kqbVar2 = kqbVar;
                    i2 = 8;
                    if (!this.l0) {
                    }
                    s0cVar = this.o0;
                    if (s0cVar != null) {
                    }
                    i8 = 0;
                    this.m0 = 0;
                    paddingTop = getPaddingTop();
                    i9 = this.m0;
                    if (paddingTop != i9) {
                    }
                    this.U1.setVisibility((W(y57Var) || T()) ? i2 : i8);
                    pp4.b(y57Var4);
                    requestLayout();
                }
                if (y57Var4.I1 == null) {
                    int size6 = y57Var4.p0.size();
                    for (int i28 = 0; i28 < size6 && !(((TLRPC.PhotoSize) y57Var4.p0.get(i28)) instanceof TLRPC.TL_photoStrippedSize); i28++) {
                    }
                }
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = y57Var4.L1;
                if (tL_channelAdminLogEvent != null) {
                    TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                    if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionChangeWallpaper) {
                        wallPaper = ((TLRPC.TL_channelAdminLogEventActionChangeWallpaper) channelAdminLogEventAction).new_value;
                        if (TextUtils.isEmpty(jf2.h(wallPaper))) {
                            boolean a = kqbVar3 != null ? kqbVar3.a() : pqb.I.o();
                            imageReceiver5.f();
                            String h = jf2.h(wallPaper);
                            int i29 = ro8.C0;
                            nz3 g2 = jf2.e(i10).g(srb.d(h));
                            Drawable r0 = g2 == null ? pqb.r0() : ro8.f(i10, g2, a);
                            this.K = r0;
                            if (r0 != null) {
                                r0.setCallback(this);
                            }
                            imageReceiver4 = imageReceiver5;
                            f2 = 1.0f;
                        } else if (wallPaper != null) {
                            String str8 = wallPaper.uploadingImage;
                            if (str8 != null) {
                                io5 g3 = io5.g(str8);
                                StringBuilder sb = new StringBuilder("150_150_wallpaper");
                                f2 = 1.0f;
                                sb.append(wallPaper.id);
                                sb.append(m82.e(wallPaper.settings));
                                imageReceiver5.Z(g3, sb.toString(), null, null, m82.b(wallPaper), 0L, null, wallPaper, 1);
                                this.K = null;
                                imageReceiver4 = imageReceiver5;
                            } else {
                                TLRPC.WallPaper wallPaper2 = wallPaper;
                                f2 = 1.0f;
                                TLObject tLObject = y57Var4.n0;
                                imageReceiver5.Z(io5.b(tLObject instanceof TLRPC.Document ? (TLRPC.Document) tLObject : wallPaper2.document), "150_150_wallpaper" + wallPaper2.id + m82.e(wallPaper2.settings), null, null, m82.b(wallPaper2), 0L, null, wallPaper2, 1);
                                imageReceiver4 = imageReceiver5;
                                this.K = null;
                            }
                        } else {
                            imageReceiver4 = imageReceiver5;
                            f2 = 1.0f;
                            this.K = null;
                        }
                        imageReceiver4.q0((int) (this.i1 / 2.0f));
                        if (R(y57Var) != f2) {
                            boolean z10 = !z5;
                            radialProgress22.o(z10, f2);
                            radialProgress22.setIcon(4, z10, z10);
                        } else {
                            boolean z11 = !z5;
                            radialProgress22.setIcon(3, z11, z11);
                        }
                    }
                }
                TLRPC.Message message6 = y57Var4.k;
                wallPaper = (message6 == null || (messageAction = message6.action) == null) ? null : messageAction.wallpaper;
                if (TextUtils.isEmpty(jf2.h(wallPaper))) {
                }
                imageReceiver4.q0((int) (this.i1 / 2.0f));
                if (R(y57Var) != f2) {
                }
            }
            kqbVar2 = kqbVar3;
            i3 = i10;
            i2 = 8;
            if (!this.l0) {
            }
            s0cVar = this.o0;
            if (s0cVar != null) {
            }
            i8 = 0;
            this.m0 = 0;
            paddingTop = getPaddingTop();
            i9 = this.m0;
            if (paddingTop != i9) {
            }
            this.U1.setVisibility((W(y57Var) || T()) ? i2 : i8);
            pp4.b(y57Var4);
            requestLayout();
        }
    }

    @Override // jf0, android.view.View, xob
    public final void invalidate() {
        super.invalidate();
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        Runnable runnable = this.u2;
        if (runnable != null) {
            runnable.run();
        }
        if (!this.t2 || getParent() == null) {
            return;
        }
        View view2 = (View) getParent();
        if (view2.getParent() != null) {
            view2.invalidate();
            ((View) view2.getParent()).invalidate();
        }
    }

    @Override // ol5
    public final boolean j() {
        return false;
    }

    public final void j0(float f, int i) {
        this.x0 = true;
        this.w0 = i;
        this.u0 = f;
        this.v0 = 0.0f;
    }

    public final void k0() {
        final byte b = 1;
        final byte b2 = 0;
        if (this.c2 != null && this.d2 && this.Q0 != null) {
            boolean b0 = b0();
            boolean z = this.f2;
            if (b0 != z) {
                this.f2 = !z;
                final y57 y57Var = this.Q0;
                post(new Runnable(this) { // from class: zk1
                    public final /* synthetic */ fl1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        y57 y57Var2 = y57Var;
                        fl1 fl1Var = this.b;
                        switch (b3) {
                            case 0:
                                if (fl1Var.Q0 == y57Var2) {
                                    fl1Var.i0(y57Var2, true);
                                    fl1Var.requestLayout();
                                    break;
                                }
                                break;
                            default:
                                if (fl1Var.Q0 == y57Var2) {
                                    fl1Var.i0(y57Var2, true);
                                    fl1Var.requestLayout();
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.c2;
        if (tL_messageActionStarGiftOnchainOffer == null || !this.d2 || this.Q0 == null || this.t1 == null) {
            return;
        }
        HashMap hashMap = qu7.a;
        int i = tL_messageActionStarGiftOnchainOffer.expires_at;
        int i2 = this.I;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.e2;
        if (max <= 0) {
            if (i3 != 0) {
                this.e2 = 0;
                this.d2 = qu7.i(i2, this.c2);
                final y57 y57Var2 = this.Q0;
                post(new Runnable(this) { // from class: zk1
                    public final /* synthetic */ fl1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        y57 y57Var22 = y57Var2;
                        fl1 fl1Var = this.b;
                        switch (b3) {
                            case 0:
                                if (fl1Var.Q0 == y57Var22) {
                                    fl1Var.i0(y57Var22, true);
                                    fl1Var.requestLayout();
                                    break;
                                }
                                break;
                            default:
                                if (fl1Var.Q0 == y57Var22) {
                                    fl1Var.i0(y57Var22, true);
                                    fl1Var.requestLayout();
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
            this.e2 = max;
            this.t1.a(this.t1.c, this.G1, c0(qu7.d(this.c2), this.c2));
        }
        postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    public final void l0(boolean z) {
        if (getMeasuredWidth() != 0) {
            G(getMeasuredWidth(), this.S0);
            invalidate();
        }
        if (this.D0) {
            y();
        } else if (z) {
            gl.d3(new yk1(this, (byte) 5));
        } else {
            requestLayout();
        }
    }

    @Override // ol5
    public final boolean m() {
        return false;
    }

    @Override // ol5
    public final boolean n() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        cl1 cl1Var;
        super.onAttachedToWindow();
        this.j2 = true;
        this.J.I();
        setStarsPaused(false);
        this.s0 = gm.update(0, this, (!this.s || (cl1Var = this.g1) == null || cl1Var.h()) ? false : true, this.s0, this.N);
        dl1 dl1Var = this.t1;
        if (dl1Var != null) {
            dl1Var.h = gm.update(0, (View) dl1Var.i, false, dl1Var.h, dl1Var.d);
        }
        int i = this.I;
        ep7.f(i).b(this, ep7.Y2);
        ep7.f(i).b(this, ep7.Z2);
        ep7.f(i).b(this, ep7.H3);
        ep7.f(i).b(this, ep7.y0);
        ep7.f(i).b(this, ep7.d4);
        ep7.e().b(this, ep7.l4);
        ep7.e().b(this, ep7.L3);
        y57 y57Var = this.Q0;
        if (y57Var != null && y57Var.D == 21) {
            i0(y57Var, true);
        }
        mxa mxaVar = this.I0;
        if (mxaVar != null) {
            mxaVar.a();
        }
        f79 f79Var = this.F0;
        ArrayList arrayList = f79Var.s;
        f79Var.D = true;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((c79) arrayList.get(i2)).a();
        }
        s0c s0cVar = this.o0;
        if (s0cVar != null) {
            s0cVar.a();
        }
        lhb lhbVar = this.P0;
        if (lhbVar != null) {
            lhbVar.d.M(lhbVar.b);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j2 = false;
        int i = this.I;
        vq3.q(i).v(this);
        this.J.K();
        setStarsPaused(true);
        this.D0 = false;
        gm.release(this, this.s0);
        dl1 dl1Var = this.t1;
        if (dl1Var != null) {
            gm.release(dl1Var.i, dl1Var.h);
        }
        ep7.f(i).n(this, ep7.Y2);
        ep7.f(i).n(this, ep7.Z2);
        ep7.f(i).n(this, ep7.H3);
        ep7.f(i).n(this, ep7.y0);
        ep7.f(i).n(this, ep7.d4);
        ep7.e().n(this, ep7.l4);
        ep7.e().n(this, ep7.L3);
        this.e0.g();
        this.x2.a = false;
        mxa mxaVar = this.I0;
        if (mxaVar != null) {
            mxaVar.S = false;
            mxaVar.d.K();
            mxaVar.e.b();
            fx4 fx4Var = mxaVar.y;
            fx4Var.d.K();
            gm.release((View) null, fx4Var.q);
            fx4Var.q = null;
        }
        this.F0.p();
        s0c s0cVar = this.o0;
        if (s0cVar != null) {
            s0cVar.b();
        }
        lhb lhbVar = this.P0;
        if (lhbVar != null) {
            lhbVar.d.M(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0602, code lost:
    
        if (r3 == 33) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0de7, code lost:
    
        if (qu7.l(r37, r1.offer_id) == false) goto L395;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0549 A[LOOP:1: B:109:0x0547->B:110:0x0549, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x074f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0bca  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0bd3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0bdd  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0c23  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0d29  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0d45  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0dd7  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0e6a  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0e9c  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0ed7  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0f3c  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0f09  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0f13  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0f0b  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0edc  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0eb2  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0e12  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0d33  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0bf1  */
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
        fl1 fl1Var;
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
        enb enbVar;
        dl1 dl1Var;
        StaticLayout staticLayout2;
        kqb kqbVar;
        RectF rectF;
        boolean z;
        float i9;
        Paint Q;
        boolean a;
        ColorMatrixColorFilter colorMatrixColorFilter;
        ColorMatrix colorMatrix;
        int i10;
        float f5;
        float f6;
        fl1 fl1Var2;
        int i11;
        enb enbVar2;
        cl1 cl1Var;
        int size;
        int i12;
        Canvas canvas3 = canvas;
        canvas3.save();
        canvas3.translate(this.k0 / 2.0f, getPaddingTop());
        y57 y57Var = this.Q0;
        float d = this.r1.d(!this.p1);
        int i13 = this.i1;
        boolean T = T();
        f9b f9bVar = this.e0;
        TextPaint textPaint2 = this.G1;
        ImageReceiver imageReceiver = this.J;
        if (!T && this.P0 == null && W(y57Var)) {
            this.i1 = this.j1 - gl.M(106.0f);
            if (Y()) {
                i13 = P(y57Var);
                float f7 = (this.W - i13) / 2.0f;
                float M3 = gl.M(16.0f) + gl.M(4.0f) + this.T + this.P;
                if (y57Var.y4()) {
                    f9bVar.d = y57Var.k.media.storyItem;
                }
                float f8 = i13;
                f9bVar.F.set(f7, M3, f7 + f8, f8 + M3);
                int i14 = y57Var.D;
                if (i14 == 31 || i14 == 33 || i14 == 34 || i14 == 35) {
                    f7 += gl.M(10.0f);
                    M3 += gl.M(10.0f);
                    i13 -= gl.M(20.0f);
                }
                if (y57Var.D == 37) {
                    f7 += gl.M(2.0f);
                }
                imageReceiver.i0(f7, M3, Math.max(0, i13), Math.max(0, i13));
                int i15 = y57Var.D;
                if (i15 == 31 || i15 == 33 || i15 == 34 || i15 == 35) {
                    i13 = gl.M(20.0f) + i13;
                }
            } else {
                int i16 = y57Var.D;
                if (i16 == 11) {
                    int i17 = this.W;
                    float f9 = this.i1;
                    imageReceiver.i0((i17 - r3) / 2.0f, (this.j1 * 0.075f) + this.T + this.P, f9, f9);
                } else if (i16 == 25) {
                    i13 = (int) (this.i1 * (gl.P1() ? 1.0f : 1.2f));
                    float f10 = i13;
                    imageReceiver.i0((this.W - i13) / 2.0f, ((this.j1 * 0.075f) + (this.T + this.P)) - gl.M(22.0f), f10, f10);
                } else if (y57Var.r4()) {
                    float f11 = i13;
                    imageReceiver.i0((this.W - i13) / 2.0f, (this.j1 * 0.075f) + this.T + this.P + gl.M(2.0f), f11, f11);
                } else {
                    int i18 = y57Var.D;
                    int i19 = this.i1;
                    if (i18 == 30) {
                        i13 = (int) (i19 * 1.1f);
                        TLRPC.Message message = y57Var.k;
                        if (message == null || (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                            float f12 = i13;
                            imageReceiver.i0((this.W - i13) / 2.0f, ((this.j1 * 0.075f) + (this.T + this.P)) - gl.M(12.0f), f12, f12);
                        } else {
                            float f13 = i13;
                            imageReceiver.i0((this.W - i13) / 2.0f, ((this.j1 * 0.075f) + (this.T + this.P)) - gl.M(22.0f), f13, f13);
                        }
                    } else {
                        i13 = (int) (i19 * 1.0f);
                        float f14 = i13;
                        imageReceiver.i0((this.W - i13) / 2.0f, ((this.j1 * 0.075f) + (this.T + this.P)) - gl.M(4.0f), f14, f14);
                    }
                }
            }
            TextPaint textPaint3 = (TextPaint) Q("paintChatActionText");
            this.t0 = textPaint3;
            if (textPaint3 != null) {
                TextPaint textPaint4 = this.F1;
                if (textPaint4 != null && textPaint4.getColor() != this.t0.getColor()) {
                    textPaint4.setColor(this.t0.getColor());
                }
                TextPaint textPaint5 = this.H1;
                if (textPaint5 != null && textPaint5.getColor() != this.t0.getColor()) {
                    textPaint5.setColor(this.t0.getColor());
                    textPaint5.linkColor = this.t0.getColor();
                }
                if (textPaint2 != null && textPaint2.getColor() != this.t0.getColor()) {
                    textPaint2.setColor(this.t0.getColor());
                    textPaint2.linkColor = this.t0.getColor();
                }
            }
        }
        int i20 = i13;
        I(canvas3, false);
        if (U()) {
            canvas3.save();
            int width = getWidth();
            this.J0.getClass();
            float h = (width - trc.h()) / 2.0f;
            this.L0 = h;
            float walletActionTop = getWalletActionTop();
            this.M0 = walletActionTop;
            canvas3.translate(h, walletActionTop);
            this.J0.o((this.k0 / 2.0f) + this.L0, this.M0 + getPaddingTop());
            this.J0.d(canvas3);
            canvas3.restore();
        }
        boolean T2 = T();
        int i21 = this.I;
        RadialProgress2 radialProgress22 = this.K1;
        if (T2) {
            canvas3.save();
            float width2 = (getWidth() - this.I0.d()) / 2.0f;
            this.G0 = width2;
            float M4 = this.I0.p ? gl.M(4.0f) : gl.M(16.0f) + this.T + this.P;
            this.H0 = M4;
            canvas3.translate(width2, M4);
            this.I0.b(canvas3);
            cl1 cl1Var2 = this.g1;
            if (cl1Var2 == null || cl1Var2.h()) {
                this.I0.c(canvas3);
            }
            canvas3.restore();
        } else if (this.P0 != null) {
            canvas3.save();
            this.P0.a(canvas3);
            canvas3.restore();
        } else if (W(y57Var) || (y57Var != null && y57Var.D == 11)) {
            my4 my4Var = this.T0;
            if (my4Var != null && ((i2 = y57Var.D) == 31 || i2 == 37 || i2 == 33)) {
                my4Var.setBounds((int) (imageReceiver.L0 - gl.M(13.33f)), (int) (imageReceiver.M0 - gl.M(14.0f)), (int) (imageReceiver.L0 + imageReceiver.N0 + gl.M(13.33f)), (int) (imageReceiver.M0 + imageReceiver.O0 + gl.M(14.0f)));
                this.T0.draw(canvas3);
            }
            if (this.K != null) {
                canvas3.save();
                canvas3.translate(imageReceiver.L0, imageReceiver.M0);
                Path path = this.L;
                if (path == null) {
                    this.L = new Path();
                } else {
                    path.rewind();
                }
                Path path2 = this.L;
                float f15 = imageReceiver.N0 / 2.0f;
                path2.addCircle(f15, imageReceiver.O0 / 2.0f, f15, Path.Direction.CW);
                canvas3.clipPath(this.L);
                this.K.setBounds(0, 0, (int) imageReceiver.N0, (int) imageReceiver.O0);
                this.K.draw(canvas3);
                canvas3.restore();
            } else if (y57Var.y4()) {
                TLRPC.MessageMedia messageMedia = y57Var.k.media;
                long j = messageMedia.user_id;
                f9bVar.c = messageMedia.id;
                i9b.h(j, canvas3, imageReceiver, f9bVar);
            } else {
                imageReceiver.g(canvas3);
            }
            J(canvas);
            k0();
            if (y57Var.D == 37) {
                lr3.a(canvas3, pqb.R0, imageReceiver.L0 + gl.M(26.0f), imageReceiver.M0 + gl.M(26.0f), gl.M(52.0f));
            }
            float f16 = imageReceiver.L0;
            float f17 = imageReceiver.M0;
            radialProgress22.a.set(f16, f17, imageReceiver.N0 + f16, imageReceiver.O0 + f17);
            int i22 = y57Var.D;
            if (i22 != 21) {
                i = 22;
                if (i22 == 22) {
                    float R = R(y57Var);
                    radialProgress22.o(true, R);
                    radialProgress22.setCircleRadius(gl.M(26.0f));
                    radialProgress22.G = gl.M(24.0f);
                    radialProgress22.g(pqb.cf, pqb.df, pqb.ef, pqb.ff);
                    if (R == 1.0f) {
                        radialProgress22.setIcon(4, true, true);
                    } else {
                        radialProgress22.setIcon(3, true, true);
                    }
                    radialProgress22.draw(canvas3);
                }
                textPaint = this.t0;
                i3 = i;
                arrayList = this.q0;
                if (textPaint != null || this.N == null) {
                    i4 = i21;
                    radialProgress2 = radialProgress22;
                    i5 = i3;
                } else {
                    canvas3.save();
                    canvas3.translate(this.U, this.T);
                    if (this.N.getPaint() != this.t0) {
                        y();
                    }
                    canvas3.save();
                    zra.d(canvas3, arrayList);
                    zra.g(canvas3, this.N);
                    cl1 cl1Var3 = this.g1;
                    if (cl1Var3 == null || cl1Var3.h()) {
                        StaticLayout staticLayout3 = this.N;
                        radialProgress2 = radialProgress22;
                        i4 = i21;
                        i5 = i3;
                        gm.drawAnimatedEmojis(canvas, staticLayout3, this.s0, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, staticLayout3 == null ? null : O(staticLayout3.getPaint().getColor()));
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
                        zra zraVar = (zra) obj;
                        zraVar.i(this.N.getPaint().getColor());
                        zraVar.draw(canvas3);
                    }
                    canvas3.restore();
                }
                if (this.t0 != null && this.Q != null) {
                    canvas3.save();
                    canvas3.translate(this.V, this.T - this.R);
                    if (this.Q.getPaint() != this.t0) {
                        y();
                    }
                    canvas3.save();
                    zra.d(canvas3, arrayList);
                    zra.g(canvas3, this.Q);
                    cl1Var = this.g1;
                    if (cl1Var != null || cl1Var.h()) {
                        StaticLayout staticLayout4 = this.Q;
                        cm cmVar = this.s0;
                        StaticLayout staticLayout5 = this.N;
                        gm.drawAnimatedEmojis(canvas, staticLayout4, cmVar, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, staticLayout5 != null ? null : O(staticLayout5.getPaint().getColor()));
                        canvas3 = canvas;
                    }
                    canvas3.restore();
                    size = arrayList.size();
                    i12 = 0;
                    while (i12 < size) {
                        Object obj2 = arrayList.get(i12);
                        i12++;
                        zra zraVar2 = (zra) obj2;
                        zraVar2.i(this.Q.getPaint().getColor());
                        zraVar2.draw(canvas3);
                    }
                    canvas3.restore();
                }
                if (T() && W(y57Var)) {
                    canvas3.save();
                    float f18 = (this.W - this.j1) / 2.0f;
                    if (y57Var.D != i5) {
                        f18 += gl.M(8.0f);
                    }
                    float f19 = f18;
                    if (Y()) {
                        RectF rectF2 = this.N1;
                        f = rectF2 != null ? rectF2.top : gl.M(4.0f) + this.T + this.P;
                        M = gl.M(16.0f);
                        if (i20 > 0) {
                            M = (M << 1) + i20;
                        }
                    } else {
                        float f20 = (this.j1 * 0.075f) + this.T + this.P;
                        if (y57Var.D != 21) {
                            i20 = this.i1;
                        }
                        float M5 = f20 + i20 + gl.M(4.0f);
                        if (y57Var.D == 21) {
                            M5 += gl.M(16.0f);
                        }
                        f = M5;
                        if (y57Var.r4()) {
                            M = gl.M(12.0f);
                        } else {
                            if (y57Var.D == 30 && !y57Var.r4()) {
                                f -= gl.M(3.66f);
                            }
                            i6 = y57Var.D;
                            if (i6 != 31 || i6 == 37) {
                                i7 = 33;
                            } else {
                                i7 = 33;
                            }
                            f -= gl.M(3.66f);
                            canvas3.translate(f19, f);
                            if (this.k1 == null) {
                                canvas3.save();
                                canvas3.translate(((this.j1 - gl.M(16.0f)) - this.k1.getWidth()) / 2.0f, 0.0f);
                                this.k1.draw(canvas3);
                                canvas3.restore();
                                float height = this.k1.getHeight() + f;
                                if (this.n1 != null) {
                                    canvas3.save();
                                    canvas3.translate(((this.j1 - gl.M(16.0f)) - this.n1.getWidth()) / 2.0f, gl.M(4.0f) + this.k1.getHeight());
                                    this.n1.draw(canvas3);
                                    canvas3.restore();
                                    height += gl.M(10.0f) + this.n1.getHeight();
                                }
                                M2 = height + gl.M(y57Var.D == 25 ? 6.0f : 0.0f);
                            } else {
                                M2 = f - gl.M(4.0f);
                            }
                            float f21 = M2;
                            canvas3.restore();
                            staticLayout = this.k1;
                            int i24 = TLObject.FLAG_28;
                            if (staticLayout != null || (enbVar2 = this.m1) == null) {
                                i8 = i7;
                                canvas2 = canvas3;
                                f2 = 0.0f;
                            } else {
                                float j2 = enbVar2.j() + gl.M(12.0f);
                                float z2 = dp1.z(this.j1 - gl.M(16.0f), j2, 2.0f, f19);
                                float height2 = f + this.k1.getHeight() + gl.M(14.0f);
                                Paint paint = this.l1;
                                if (paint == null) {
                                    paint = new Paint(1);
                                    this.l1 = paint;
                                }
                                paint.setColor(pqb.h1() ? 285212671 : 268435456);
                                RectF rectF3 = gl.P;
                                rectF3.set(z2, height2 - gl.M(8.0f), j2 + z2, gl.M(8.0f) + height2);
                                canvas3.drawRoundRect(rectF3, gl.M(8.0f), gl.M(8.0f), this.l1);
                                Canvas canvas4 = canvas3;
                                f2 = 0.0f;
                                i8 = 33;
                                this.m1.c(z2 + gl.M(6.0f), height2, 1.0f, -855638017, canvas4);
                                canvas2 = canvas4;
                                f21 += gl.M(24.0f);
                            }
                            float M6 = f21 + gl.M(4.0f);
                            if (y57Var.D == 18) {
                                M6 += gl.M(2.0f);
                            }
                            float f22 = M6;
                            canvas2.save();
                            canvas2.translate(f19, f22);
                            if (y57Var.D != i5) {
                                RadialProgress2 radialProgress23 = radialProgress2;
                                if ((radialProgress23.c ? radialProgress23.j : radialProgress23.i).b() == 1.0f) {
                                    i10 = 4;
                                    if (radialProgress23.a() == 4) {
                                        if (this.t1 != null) {
                                            canvas2.save();
                                            canvas2.translate((this.j1 - this.t1.d.getWidth()) / 2.0f, f2);
                                            this.t1.a = ((this.j1 - r3.d.getWidth()) / 2.0f) + f19;
                                            this.t1.b = f22;
                                            int color = textPaint2.getColor();
                                            dl1 dl1Var2 = this.t1;
                                            f5 = f19;
                                            f3 = f2;
                                            zra.h(this, false, color, 0, dl1Var2.g, 1, dl1Var2.d, dl1Var2.f, canvas, false);
                                            dl1 dl1Var3 = this.t1;
                                            gm.drawAnimatedEmojis(canvas, dl1Var3.d, dl1Var3.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, O(textPaint2.getColor()));
                                            canvas3 = canvas;
                                            canvas3.restore();
                                            fl1Var = this;
                                            f4 = f5;
                                        } else {
                                            f3 = f2;
                                            fl1Var = this;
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
                                if (this.B1 == null) {
                                    TextPaint textPaint6 = new TextPaint();
                                    this.A1 = textPaint6;
                                    textPaint6.setTextSize(gl.M(13.0f));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.L0(2131754551));
                                    int indexOf = spannableStringBuilder.toString().indexOf("...");
                                    if (indexOf < 0) {
                                        indexOf = spannableStringBuilder.toString().indexOf("…");
                                        i11 = 1;
                                    } else {
                                        i11 = 3;
                                    }
                                    if (indexOf >= 0) {
                                        SpannableString spannableString = new SpannableString("…");
                                        hdc hdcVar = new hdc();
                                        hdcVar.r = true;
                                        hdcVar.b(this);
                                        f6 = 0.2f;
                                        spannableString.setSpan(hdcVar, 0, spannableString.length(), i25);
                                        spannableStringBuilder.replace(indexOf, indexOf + i11, (CharSequence) spannableString);
                                    } else {
                                        f6 = 0.2f;
                                    }
                                    TextPaint textPaint7 = this.A1;
                                    dl1 dl1Var4 = this.t1;
                                    this.B1 = new StaticLayout(spannableStringBuilder, textPaint7, dl1Var4 == null ? 1 : dl1Var4.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                } else {
                                    f6 = 0.2f;
                                }
                                float R2 = R(y57Var);
                                if (this.D1 == null || this.C1 != R2) {
                                    this.C1 = R2;
                                    String l = ck9.l(new StringBuilder(), (int) (R2 * 100.0f), "%");
                                    dl1 dl1Var5 = this.t1;
                                    this.D1 = new StaticLayout(l, textPaint2, dl1Var5 == null ? 1 : dl1Var5.c, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                }
                                this.A1.setColor(textPaint2.getColor());
                                if (radialProgress23.a() == i10) {
                                    float b = (radialProgress23.c ? radialProgress23.j : radialProgress23.i).b();
                                    int color2 = textPaint2.getColor();
                                    float f23 = 1.0f - b;
                                    this.A1.setAlpha((int) (Color.alpha(color2) * f23));
                                    textPaint2.setAlpha((int) (Color.alpha(color2) * b));
                                    textPaint2.linkColor = textPaint2.getColor();
                                    if (this.t1 != null) {
                                        float f24 = (b * f6) + 0.8f;
                                        canvas3.save();
                                        canvas3.scale(f24, f24, this.j1 / 2.0f, this.t1.d.getHeight() / 2.0f);
                                        canvas3.translate((this.j1 - this.t1.d.getWidth()) / 2.0f, f3);
                                        this.t1.a = ((this.j1 - r1.d.getWidth()) / 2.0f) + f5;
                                        this.t1.b = f22;
                                        int color3 = textPaint2.getColor();
                                        dl1 dl1Var6 = this.t1;
                                        zra.h(this, false, color3, 0, dl1Var6.g, 1, dl1Var6.d, dl1Var6.f, canvas3, false);
                                        dl1 dl1Var7 = this.t1;
                                        fl1Var2 = this;
                                        gm.drawAnimatedEmojis(canvas, dl1Var7.d, dl1Var7.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, O(textPaint2.getColor()));
                                        canvas3 = canvas;
                                        canvas3.restore();
                                    } else {
                                        fl1Var2 = this;
                                    }
                                    textPaint2.setAlpha((int) (Color.alpha(color2) * f23));
                                    textPaint2.linkColor = textPaint2.getColor();
                                    float f25 = (f23 * f6) + 0.8f;
                                    canvas3.save();
                                    canvas3.scale(f25, f25, fl1Var2.j1 / 2.0f, fl1Var2.B1.getHeight() / 2.0f);
                                    canvas3.translate((fl1Var2.j1 - fl1Var2.B1.getWidth()) / 2.0f, f3);
                                    zra.g(canvas3, fl1Var2.B1);
                                    canvas3.restore();
                                    canvas3.save();
                                    canvas3.translate(f3, gl.M(4.0f) + fl1Var2.B1.getHeight());
                                    canvas3.scale(f25, f25, fl1Var2.j1 / 2.0f, fl1Var2.D1.getHeight() / 2.0f);
                                    canvas3.translate((fl1Var2.j1 - fl1Var2.D1.getWidth()) / 2.0f, f3);
                                    zra.g(canvas3, fl1Var2.D1);
                                    canvas3.restore();
                                    textPaint2.setColor(color2);
                                    textPaint2.linkColor = color2;
                                } else {
                                    fl1Var2 = this;
                                    canvas3.save();
                                    canvas3.translate((fl1Var2.j1 - fl1Var2.B1.getWidth()) / 2.0f, f3);
                                    fl1Var2.B1.draw(canvas3);
                                    canvas3.restore();
                                    canvas3.save();
                                    canvas3.translate((fl1Var2.j1 - fl1Var2.D1.getWidth()) / 2.0f, gl.M(4.0f) + fl1Var2.B1.getHeight());
                                    zra.g(canvas3, fl1Var2.D1);
                                    canvas3.restore();
                                }
                                fl1Var = fl1Var2;
                                f4 = f5;
                            } else {
                                f3 = f2;
                                canvas3 = canvas2;
                                dl1 dl1Var8 = this.t1;
                                if (dl1Var8 != null) {
                                    float height3 = dl1Var8.d.getHeight();
                                    if (d < 1.0f) {
                                        height3 = gl.S1(this.q1, height3, d);
                                        RectF rectF4 = gl.P;
                                        rectF4.set(f3, -gl.M(20.0f), getWidth(), height3);
                                        canvas3.saveLayerAlpha(rectF4, ep7.d4, 31);
                                    } else {
                                        canvas3.save();
                                    }
                                    canvas3.translate(((this.j1 - gl.M(16.0f)) - this.t1.d.getWidth()) / 2.0f, f3);
                                    this.t1.a = (((this.j1 - gl.M(16.0f)) - this.t1.d.getWidth()) / 2.0f) + f19;
                                    dl1 dl1Var9 = this.t1;
                                    dl1Var9.b = f22;
                                    int color4 = dl1Var9.e.getColor();
                                    dl1 dl1Var10 = this.t1;
                                    float f26 = height3;
                                    f4 = f19;
                                    zra.h(this, false, color4, 0, dl1Var10.g, 1, dl1Var10.d, dl1Var10.f, canvas3, false);
                                    dl1 dl1Var11 = this.t1;
                                    StaticLayout staticLayout6 = dl1Var11.d;
                                    cm cmVar2 = dl1Var11.h;
                                    ColorFilter O = O(textPaint2.getColor());
                                    fl1Var = this;
                                    gm.drawAnimatedEmojis(canvas, staticLayout6, cmVar2, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, O);
                                    canvas3 = canvas;
                                    if (d < 1.0f && fl1Var.x1 != null) {
                                        canvas3.save();
                                        if (fl1Var.s1 == null) {
                                            fl1Var.s1 = new zm3((byte) 7);
                                        }
                                        canvas3.translate((-((fl1Var.j1 - gl.M(16.0f)) - fl1Var.t1.d.getWidth())) / 2.0f, f3);
                                        RectF rectF5 = gl.P;
                                        rectF5.set((fl1Var.u1 - fl1Var.x1.c) + gl.M(8.0f), (fl1Var.v1 - fl1Var.w1) - gl.M(6.0f), gl.M(6.0f) + fl1Var.u1, fl1Var.v1);
                                        float f27 = 1.0f - d;
                                        fl1Var.s1.p(canvas3, rectF5, f27);
                                        rectF5.set((fl1Var.u1 - fl1Var.x1.c) - gl.M(16.0f), (fl1Var.v1 - fl1Var.w1) - gl.M(6.0f), (fl1Var.u1 - fl1Var.x1.c) + gl.M(8.0f), fl1Var.v1);
                                        fl1Var.s1.r(canvas3, rectF5, 2, f27);
                                        rectF5.set(f3, f26 - gl.M(12.0f), fl1Var.getWidth(), f26);
                                        fl1Var.s1.r(canvas3, rectF5, 3, (1.0f - f27) * f27 * 4.0f);
                                        canvas3.restore();
                                    }
                                    canvas3.restore();
                                    if (d < 1.0f && (enbVar = fl1Var.x1) != null) {
                                        enbVar.c((fl1Var.u1 - enbVar.c) + gl.M(5.0f), (fl1Var.v1 - (fl1Var.w1 / 2.0f)) - gl.M(1.0f), 1.0f - d, fl1Var.t1.e.getColor(), canvas3);
                                    }
                                } else {
                                    fl1Var = this;
                                    f4 = f19;
                                }
                            }
                            canvas3.restore();
                            dl1Var = fl1Var.t1;
                            if (dl1Var != null) {
                                dl1Var.d.getHeight();
                            }
                            staticLayout2 = fl1Var.y1;
                            if (staticLayout2 != null) {
                                staticLayout2.getHeight();
                            }
                            fl1Var.getHeight();
                            kqbVar = fl1Var.h1;
                            if (kqbVar == null) {
                                kqbVar.b(fl1Var.v0, fl1Var.u0 + gl.M(4.0f), fl1Var.getMeasuredWidth(), fl1Var.w0);
                            } else {
                                pqb.q(fl1Var.v0, fl1Var.u0 + gl.M(4.0f), fl1Var.getMeasuredWidth(), fl1Var.w0);
                            }
                            float a2 = fl1Var.n.a(0.02f);
                            canvas3.save();
                            rectF = fl1Var.p0;
                            canvas3.scale(a2, a2, rectF.centerX(), rectF.centerY());
                            if (fl1Var.y1 != null) {
                                canvas3.drawRoundRect(rectF, gl.M(15.0f), gl.M(15.0f), fl1Var.Q("paintChatActionBackgroundSelected"));
                                if (fl1Var.S()) {
                                    canvas3.drawRoundRect(rectF, gl.M(15.0f), gl.M(15.0f), fl1Var.Q("paintChatActionBackgroundDarken"));
                                }
                                float f28 = fl1Var.h2;
                                Paint paint2 = fl1Var.i2;
                                if (f28 > f3) {
                                    canvas3.drawRoundRect(rectF, gl.M(15.0f), gl.M(15.0f), paint2);
                                }
                                if (fl1Var.getMessageObject().D == 31 || fl1Var.getMessageObject().D == 37 || fl1Var.getMessageObject().D == 33) {
                                    boolean a3 = kqbVar != null ? kqbVar.a() : pqb.h1();
                                    int color5 = paint2.getColor();
                                    if (a3) {
                                        i24 = 620756991;
                                    }
                                    paint2.setColor(i24);
                                    canvas3.drawRoundRect(rectF, gl.M(15.0f), gl.M(15.0f), paint2);
                                    paint2.setColor(color5);
                                }
                                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = fl1Var.c2;
                                if ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (fl1Var.getMessageObject().D == 31 || fl1Var.getMessageObject().D == 37 || fl1Var.getMessageObject().D == 33 || fl1Var.getMessageObject().D == 21 || fl1Var.getMessageObject().D == 22 || fl1Var.getMessageObject().D == 24)) {
                                    fl1Var.invalidate();
                                } else {
                                    fl1Var.V1.rewind();
                                    fl1Var.V1.addRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), Path.Direction.CW);
                                    canvas3.save();
                                    canvas3.clipPath(fl1Var.V1);
                                    rxa rxaVar = fl1Var.W1;
                                    rxaVar.d(canvas3);
                                    if (!rxaVar.g) {
                                        fl1Var.invalidate();
                                    }
                                    canvas3.restore();
                                }
                            }
                            z = y57Var.q;
                            float f29 = fl1Var.d0;
                            if (z) {
                                if (f29 != f3) {
                                    f29 -= 0.10666667f;
                                    fl1Var.d0 = f29;
                                }
                            } else if (f29 != 1.0f) {
                                f29 += 0.10666667f;
                                fl1Var.d0 = f29;
                            }
                            i9 = Utilities.i(f29, 1.0f, f3);
                            fl1Var.d0 = i9;
                            if (i9 != f3) {
                                if (fl1Var.c0 == null) {
                                    fl1Var.c0 = new RadialProgressView(fl1Var.getContext());
                                }
                                int M7 = gl.M(16.0f);
                                canvas3.save();
                                float f30 = fl1Var.d0;
                                canvas3.scale(f30, f30, rectF.centerX(), rectF.centerY());
                                fl1Var.c0.setSize(M7);
                                fl1Var.c0.setProgressColor(pqb.u0(pqb.Zc));
                                fl1Var.c0.a(canvas3, rectF.centerX(), rectF.centerY());
                                canvas3.restore();
                            }
                            if (fl1Var.d0 != 1.0f && fl1Var.y1 != null) {
                                canvas3.save();
                                float f31 = 1.0f - fl1Var.d0;
                                canvas3.scale(f31, f31, rectF.centerX(), rectF.centerY());
                                canvas3.translate(f4, rectF.top + gl.M(7.0f));
                                canvas3.translate(((fl1Var.j1 - gl.M(16.0f)) - fl1Var.y1.getWidth()) / 2.0f, f3);
                                fl1Var.y1.draw(canvas3);
                                canvas3.restore();
                            }
                            if (!y57Var.r) {
                                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = fl1Var.c2;
                                if (tL_messageActionStarGiftOnchainOffer2 != null && fl1Var.d2) {
                                }
                                zb6 zb6Var = fl1Var.r;
                                if (zb6Var != null) {
                                    zb6Var.e(rectF);
                                    fl1Var.r.j(16.0f);
                                    fl1Var.r.a();
                                    fl1Var.r.draw(canvas3);
                                    if (fl1Var.r.c()) {
                                        fl1Var.r.b = -1L;
                                    }
                                }
                                canvas3.restore();
                                if (fl1Var.N1 != null && fl1Var.S1 != null && fl1Var.T1 != null) {
                                    Q = fl1Var.Q("paintChatActionBackground");
                                    Paint Q2 = fl1Var.Q("paintChatActionBackgroundDarken");
                                    float M8 = (fl1Var.N1.right - gl.M(65.0f)) + gl.M(2.0f);
                                    float M9 = fl1Var.N1.top - gl.M(2.0f);
                                    if (kqbVar == null) {
                                        kqbVar.b(fl1Var.v0 + M8, fl1Var.u0 + gl.M(4.0f) + M9, fl1Var.getMeasuredWidth(), fl1Var.w0);
                                    } else {
                                        pqb.q(fl1Var.v0 + M8, fl1Var.u0 + gl.M(4.0f) + M9, fl1Var.getMeasuredWidth(), fl1Var.w0);
                                    }
                                    canvas3.save();
                                    canvas3.translate(M8, M9);
                                    ColorFilter colorFilter = Q.getColorFilter();
                                    PathEffect pathEffect = Q.getPathEffect();
                                    a = kqbVar == null ? kqbVar.a() : pqb.h1();
                                    colorMatrixColorFilter = fl1Var.Q1;
                                    if (colorMatrixColorFilter != null || fl1Var.P1 != a) {
                                        colorMatrix = new ColorMatrix();
                                        if ((Q.getColorFilter() instanceof ColorMatrixColorFilter) && Build.VERSION.SDK_INT >= 26) {
                                            ((ColorMatrixColorFilter) Q.getColorFilter()).getColorMatrix(colorMatrix);
                                        }
                                        gl.h(colorMatrix, !a ? 0.1f : -0.08f);
                                        gl.i(colorMatrix, a ? 0.15f : 0.1f);
                                        ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                                        fl1Var.Q1 = colorMatrixColorFilter2;
                                        fl1Var.P1 = a;
                                        colorMatrixColorFilter = colorMatrixColorFilter2;
                                    }
                                    Q.setColorFilter(colorMatrixColorFilter);
                                    Q.setPathEffect(fl1Var.R1);
                                    canvas3.drawPath(fl1Var.S1, Q);
                                    Q.setColorFilter(colorFilter);
                                    Q.setPathEffect(pathEffect);
                                    if (fl1Var.S()) {
                                        PathEffect pathEffect2 = Q2.getPathEffect();
                                        Q2.setPathEffect(fl1Var.R1);
                                        canvas3.drawPath(fl1Var.S1, Q2);
                                        Q2.setPathEffect(pathEffect2);
                                    }
                                    canvas3.rotate(45.0f, gl.M(40.43f), gl.M(24.56f));
                                    fl1Var.T1.c(gl.M(40.43f) - (fl1Var.T1.c / 2.0f), gl.M(26.0f), 1.0f, -1, canvas3);
                                    canvas3.restore();
                                }
                            }
                            if (fl1Var.r == null) {
                                zb6 zb6Var2 = new zb6(kqbVar);
                                fl1Var.r = zb6Var2;
                                zb6Var2.setCallback(fl1Var);
                                zb6 zb6Var3 = fl1Var.r;
                                zb6Var3.t = 2.0f;
                                zb6Var3.D = true;
                                zb6Var3.g(pqb.p1(0.08f, -1), pqb.p1(0.2f, -1), pqb.p1(0.2f, -1), pqb.p1(0.7f, -1));
                                fl1Var.r.x.setStrokeWidth(gl.M(1.0f));
                            }
                            zb6 zb6Var4 = fl1Var.r;
                            zb6Var4.c = -1L;
                            zb6Var4.e(rectF);
                            fl1Var.r.j(16.0f);
                            fl1Var.r.draw(canvas3);
                            canvas3.restore();
                            if (fl1Var.N1 != null) {
                                Q = fl1Var.Q("paintChatActionBackground");
                                Paint Q22 = fl1Var.Q("paintChatActionBackgroundDarken");
                                float M82 = (fl1Var.N1.right - gl.M(65.0f)) + gl.M(2.0f);
                                float M92 = fl1Var.N1.top - gl.M(2.0f);
                                if (kqbVar == null) {
                                }
                                canvas3.save();
                                canvas3.translate(M82, M92);
                                ColorFilter colorFilter2 = Q.getColorFilter();
                                PathEffect pathEffect3 = Q.getPathEffect();
                                if (kqbVar == null) {
                                }
                                colorMatrixColorFilter = fl1Var.Q1;
                                if (colorMatrixColorFilter != null) {
                                }
                                colorMatrix = new ColorMatrix();
                                if (Q.getColorFilter() instanceof ColorMatrixColorFilter) {
                                    ((ColorMatrixColorFilter) Q.getColorFilter()).getColorMatrix(colorMatrix);
                                }
                                gl.h(colorMatrix, !a ? 0.1f : -0.08f);
                                gl.i(colorMatrix, a ? 0.15f : 0.1f);
                                ColorMatrixColorFilter colorMatrixColorFilter22 = new ColorMatrixColorFilter(colorMatrix);
                                fl1Var.Q1 = colorMatrixColorFilter22;
                                fl1Var.P1 = a;
                                colorMatrixColorFilter = colorMatrixColorFilter22;
                                Q.setColorFilter(colorMatrixColorFilter);
                                Q.setPathEffect(fl1Var.R1);
                                canvas3.drawPath(fl1Var.S1, Q);
                                Q.setColorFilter(colorFilter2);
                                Q.setPathEffect(pathEffect3);
                                if (fl1Var.S()) {
                                }
                                canvas3.rotate(45.0f, gl.M(40.43f), gl.M(24.56f));
                                fl1Var.T1.c(gl.M(40.43f) - (fl1Var.T1.c / 2.0f), gl.M(26.0f), 1.0f, -1, canvas3);
                                canvas3.restore();
                            }
                        }
                    }
                    f += M;
                    i6 = y57Var.D;
                    if (i6 != 31) {
                    }
                    i7 = 33;
                    f -= gl.M(3.66f);
                    canvas3.translate(f19, f);
                    if (this.k1 == null) {
                    }
                    float f212 = M2;
                    canvas3.restore();
                    staticLayout = this.k1;
                    int i242 = TLObject.FLAG_28;
                    if (staticLayout != null) {
                    }
                    i8 = i7;
                    canvas2 = canvas3;
                    f2 = 0.0f;
                    float M62 = f212 + gl.M(4.0f);
                    if (y57Var.D == 18) {
                    }
                    float f222 = M62;
                    canvas2.save();
                    canvas2.translate(f19, f222);
                    if (y57Var.D != i5) {
                    }
                    canvas3.restore();
                    dl1Var = fl1Var.t1;
                    if (dl1Var != null) {
                    }
                    staticLayout2 = fl1Var.y1;
                    if (staticLayout2 != null) {
                    }
                    fl1Var.getHeight();
                    kqbVar = fl1Var.h1;
                    if (kqbVar == null) {
                    }
                    float a22 = fl1Var.n.a(0.02f);
                    canvas3.save();
                    rectF = fl1Var.p0;
                    canvas3.scale(a22, a22, rectF.centerX(), rectF.centerY());
                    if (fl1Var.y1 != null) {
                    }
                    z = y57Var.q;
                    float f292 = fl1Var.d0;
                    if (z) {
                    }
                    i9 = Utilities.i(f292, 1.0f, f3);
                    fl1Var.d0 = i9;
                    if (i9 != f3) {
                    }
                    if (fl1Var.d0 != 1.0f) {
                        canvas3.save();
                        float f312 = 1.0f - fl1Var.d0;
                        canvas3.scale(f312, f312, rectF.centerX(), rectF.centerY());
                        canvas3.translate(f4, rectF.top + gl.M(7.0f));
                        canvas3.translate(((fl1Var.j1 - gl.M(16.0f)) - fl1Var.y1.getWidth()) / 2.0f, f3);
                        fl1Var.y1.draw(canvas3);
                        canvas3.restore();
                    }
                    if (!y57Var.r) {
                    }
                    if (fl1Var.r == null) {
                    }
                    zb6 zb6Var42 = fl1Var.r;
                    zb6Var42.c = -1L;
                    zb6Var42.e(rectF);
                    fl1Var.r.j(16.0f);
                    fl1Var.r.draw(canvas3);
                    canvas3.restore();
                    if (fl1Var.N1 != null) {
                    }
                } else {
                    fl1Var = this;
                }
                fl1Var.L(canvas3, false);
                fl1Var.x2.a();
                canvas3.restore();
            }
            yo5 yo5Var = (yo5) ce7.s1(i21).n4.get(y57Var.k.local_id);
            if (yo5Var != null) {
                radialProgress22.o(true, yo5Var.X);
                radialProgress22.setCircleRadius(((int) (imageReceiver.N0 * 0.5f)) + 1);
                radialProgress22.G = gl.M(24.0f);
                radialProgress22.g(pqb.cf, pqb.df, pqb.ef, pqb.ff);
                if (yo5Var.X == 1.0f) {
                    radialProgress22.setIcon(4, true, true);
                } else {
                    radialProgress22.setIcon(3, true, true);
                }
            }
            radialProgress22.draw(canvas3);
        }
        i = 22;
        textPaint = this.t0;
        i3 = i;
        arrayList = this.q0;
        if (textPaint != null) {
        }
        i4 = i21;
        radialProgress2 = radialProgress22;
        i5 = i3;
        if (this.t0 != null) {
            canvas3.save();
            canvas3.translate(this.V, this.T - this.R);
            if (this.Q.getPaint() != this.t0) {
            }
            canvas3.save();
            zra.d(canvas3, arrayList);
            zra.g(canvas3, this.Q);
            cl1Var = this.g1;
            if (cl1Var != null) {
            }
            StaticLayout staticLayout42 = this.Q;
            cm cmVar3 = this.s0;
            StaticLayout staticLayout52 = this.N;
            gm.drawAnimatedEmojis(canvas, staticLayout42, cmVar3, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, staticLayout52 != null ? null : O(staticLayout52.getPaint().getColor()));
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
        fl1Var = this;
        fl1Var.L(canvas3, false);
        fl1Var.x2.a();
        canvas3.restore();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        y57 y57Var = this.Q0;
        if (TextUtils.isEmpty(this.S0) && y57Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.s2;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder(!TextUtils.isEmpty(this.S0) ? this.S0 : y57Var.v);
            for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(characterStyle);
                int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle);
                spannableStringBuilder.removeSpan(characterStyle);
                spannableStringBuilder.setSpan(new r1((Object) this, (Object) characterStyle, (byte) 3), spanStart, spanEnd, 33);
            }
            this.s2 = spannableStringBuilder;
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
        RectF rectF = this.p0;
        this.U1.layout((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        trc trcVar = this.J0;
        src srcVar = trcVar == null ? null : trcVar.m;
        if (srcVar != null) {
            srcVar.layout(0, 0, gl.M(42.0f), gl.M(42.0f));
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
        f79 f79Var;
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
        trc trcVar = this.J0;
        src srcVar = trcVar == null ? null : trcVar.m;
        if (srcVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), TLObject.FLAG_30);
            srcVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        y57 y57Var = this.Q0;
        if (y57Var == null && this.S0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(14.0f) + this.m0 + this.P);
            return;
        }
        if (W(y57Var)) {
            this.j1 = b00.y(64.0f, (gl.q.y - a.getCurrentActionBarHeight()) - gl.m, (int) (gl.P1() ? gl.Q0() * 0.6f : (gl.q.x * 0.62f) - gl.M(34.0f)));
            if ((!gl.P1() && ((i6 = y57Var.D) == 18 || i6 == 30 || X())) || y57Var.D == 35) {
                this.j1 = (int) (this.j1 * 1.2f);
            }
            this.i1 = this.j1 - gl.M(106.0f);
            if (y57Var.D == 31) {
                this.j1 = Math.min(this.j1, gl.M(192.0f));
                this.i1 = gl.M(78.0f);
            }
            if (y57Var.D == 33) {
                this.j1 = Math.min(this.j1, gl.M(220.0f));
                this.i1 = gl.M(78.0f);
            }
            int i7 = y57Var.D;
            ImageReceiver imageReceiver = this.J;
            if (i7 == 37) {
                this.i1 = gl.M(52.0f);
                imageReceiver.q0(gl.M(14.0f));
            } else if (Y()) {
                imageReceiver.q0(this.i1 / 2);
            } else {
                imageReceiver.q0(0);
            }
        }
        int max = Math.max(gl.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.W != max) {
            this.D0 = true;
            this.W = max;
            y();
        }
        if (y57Var != null) {
            f = 30.0f;
            if (y57Var.D == 11) {
                i5 = gl.u;
                M4 = gl.M(10.0f);
            } else if (W(y57Var)) {
                i5 = this.j1;
                M4 = gl.M(12.0f);
            } else if (U()) {
                f2 = 140.0f;
                i3 = (this.J0.q0 == null ? gl.M(140.0f) : ((int) Math.ceil(r3.q0.h())) + gl.M(150.0f)) + gl.M(8.0f);
                T = T();
                f79Var = this.F0;
                if (T) {
                    r9 = ck9.w(8.0f, this.I0.P, this.I0.p ? 0 : gl.M(16.0f) + this.T + this.P);
                    if (!f79Var.p) {
                        M3 = gl.M(8.0f) + f79Var.m;
                        f79Var.n = M3;
                        r9 += M3;
                    }
                    f4 = 8.0f;
                    f5 = 24.0f;
                } else {
                    lhb lhbVar = this.P0;
                    if (lhbVar != null) {
                        r9 = gl.M(12.0f) + gl.M(f2) + ((int) lhbVar.f.h()) + (lhbVar.i ? gl.M(40.0f) : 0);
                        if (!f79Var.p) {
                            M3 = gl.M(8.0f) + f79Var.m;
                            f79Var.n = M3;
                            r9 += M3;
                        }
                    } else if (W(y57Var)) {
                        if (y57Var != null) {
                            f3 = 16.0f;
                            if (y57Var.D == 25) {
                                z = true;
                                int P = P(y57Var);
                                Y = Y();
                                f4 = 8.0f;
                                int i8 = this.T + this.P;
                                if (Y) {
                                    M = (this.t1 == null ? 0 : gl.M(4.0f) + r13.d.getHeight()) + (this.j1 * 0.075f) + i8 + P + gl.M(4.0f);
                                } else {
                                    int M5 = gl.M(4.0f) + i8;
                                    int M6 = gl.M(f3);
                                    if (P > 0) {
                                        M6 = (M6 << 1) + P;
                                    }
                                    int i9 = M5 + M6;
                                    dl1 dl1Var = this.t1;
                                    M = i9 + (dl1Var == null ? 0 : gl.M(4.0f) + dl1Var.d.getHeight());
                                }
                                this.L1 = 0;
                                if (this.k1 == null) {
                                    float height = M + r15.getHeight();
                                    if (this.k1.getLineCount() > 1) {
                                        f5 = 24.0f;
                                        this.L1 = (this.k1.getHeight() - this.k1.getLineTop(1)) + this.L1;
                                    } else {
                                        f5 = 24.0f;
                                    }
                                    M2 = height + gl.M(z ? 6.0f : 0.0f);
                                    if (this.n1 != null) {
                                        M2 += gl.M(9.0f) + r4.getHeight();
                                    }
                                    if (this.m1 != null) {
                                        M2 += gl.M(f5);
                                    }
                                } else {
                                    f5 = 24.0f;
                                    M2 = M - gl.M(12.0f);
                                    this.L1 -= gl.M(f);
                                }
                                dl1 dl1Var2 = this.t1;
                                int height2 = dl1Var2 != null ? 0 : dl1Var2.d.getHeight();
                                if (this.t1 != null) {
                                    this.L1 = 0;
                                } else if (this.n1 != null) {
                                    this.L1 = ck9.w(10.0f, height2, this.L1);
                                } else {
                                    y57 y57Var2 = this.Q0;
                                    if (y57Var2.D == 18 || y57Var2.r4()) {
                                        this.L1 = b00.A(this.y1 == null ? 0.0f : 10.0f, height2, this.L1);
                                    } else if (this.Q0.D == 30) {
                                        this.L1 = b00.A(20.0f, height2, this.L1);
                                    } else if (this.p1) {
                                        this.L1 += height2;
                                    } else if (this.t1.d.getLineCount() > 2) {
                                        this.L1 = ((this.t1.d.getLineCount() * (this.t1.d.getLineBottom(0) - this.t1.d.getLineTop(0))) - 2) + this.L1;
                                    }
                                }
                                if (this.m1 != null) {
                                    this.L1 = gl.M(f5) + this.L1;
                                }
                                int M7 = this.L1 - gl.M(z ? 14.0f : 0.0f);
                                this.L1 = M7;
                                i3 += M7;
                                int M8 = gl.M(14.0f) + this.P + i3;
                                staticLayout = this.y1;
                                RectF rectF = this.p0;
                                if (staticLayout == null) {
                                    float z2 = dp1.z((M8 - M2) - staticLayout.getHeight(), gl.M(8.0f), 2.0f, M2);
                                    if (this.Q0.r4()) {
                                        z2 += gl.M(4.0f);
                                    }
                                    float f8 = (this.W - this.E1) / 2.0f;
                                    f6 = 2.0f;
                                    f7 = 18.0f;
                                    rectF.set(f8 - gl.M(18.0f), z2 - gl.M(8.0f), f8 + this.E1 + gl.M(18.0f), z2 + (this.y1 != null ? r8.getHeight() : 0) + gl.M(8.0f));
                                } else {
                                    f6 = 2.0f;
                                    f7 = 18.0f;
                                    i3 -= gl.M(40.0f);
                                    this.L1 -= gl.M(40.0f);
                                    y57 y57Var3 = this.Q0;
                                    if (y57Var3 != null && (message = y57Var3.k) != null && (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                                        i3 -= gl.M(8.0f);
                                        this.L1 -= gl.M(8.0f);
                                    }
                                }
                                measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
                                rxa rxaVar = this.W1;
                                rxaVar.a.set(rectF);
                                rxaVar.b.set(rectF);
                                if (this.X1 != measuredWidth) {
                                    this.X1 = measuredWidth;
                                    rxaVar.f();
                                }
                                if (Y()) {
                                    int M9 = gl.M(4.0f) + this.T + this.P;
                                    this.f = 0;
                                    int M10 = gl.M(f3);
                                    if (P > 0) {
                                        M10 = (M10 << 1) + P;
                                    }
                                    this.f = M10;
                                    StaticLayout staticLayout2 = this.n1;
                                    if (staticLayout2 != null) {
                                        M10 = ck9.w(10.0f, staticLayout2.getHeight(), M10);
                                        this.f = M10;
                                    }
                                    if (this.m1 != null) {
                                        M10 += gl.M(15.0f);
                                        this.f = M10;
                                    }
                                    int i10 = M10 + height2;
                                    this.f = i10;
                                    float f9 = (this.W - this.E1) / f6;
                                    if (this.y1 != null) {
                                        this.h = gl.M(7.0f) + i10 + M9;
                                        rectF.set(f9 - gl.M(f7), this.h, f9 + this.E1 + gl.M(f7), this.y1.getHeight() + this.h + (gl.M(8.0f) << 1));
                                        this.f = (int) (rectF.height() + gl.M(4.0f) + this.f);
                                    } else if (!X() && (i4 = y57Var.D) != 34 && i4 != 33 && i4 != 35) {
                                        rectF.set(f9 - gl.M(f7), this.h, f9 + this.E1 + gl.M(f7), gl.M(17.0f) + this.h + (gl.M(8.0f) << 1));
                                        this.f = gl.M(17.0f) + this.f;
                                    }
                                    int M11 = gl.M(15.0f) + this.f;
                                    this.f = M11;
                                    int M12 = gl.M(6.0f) + M9 + M11;
                                    if (!f79Var.p) {
                                        int M13 = gl.M(8.0f) + f79Var.m;
                                        f79Var.n = M13;
                                        M12 += M13;
                                    }
                                    r9 = M12;
                                    if (this.Z1 != null) {
                                        r9 += gl.M(44.0f);
                                    }
                                }
                                rectF.inset(gl.M(5.0f), gl.M(1.0f));
                            }
                        } else {
                            f3 = 16.0f;
                        }
                        z = false;
                        int P2 = P(y57Var);
                        Y = Y();
                        f4 = 8.0f;
                        int i82 = this.T + this.P;
                        if (Y) {
                        }
                        this.L1 = 0;
                        if (this.k1 == null) {
                        }
                        dl1 dl1Var22 = this.t1;
                        if (dl1Var22 != null) {
                        }
                        if (this.t1 != null) {
                        }
                        if (this.m1 != null) {
                        }
                        int M72 = this.L1 - gl.M(z ? 14.0f : 0.0f);
                        this.L1 = M72;
                        i3 += M72;
                        int M82 = gl.M(14.0f) + this.P + i3;
                        staticLayout = this.y1;
                        RectF rectF2 = this.p0;
                        if (staticLayout == null) {
                        }
                        measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
                        rxa rxaVar2 = this.W1;
                        rxaVar2.a.set(rectF2);
                        rxaVar2.b.set(rectF2);
                        if (this.X1 != measuredWidth) {
                        }
                        if (Y()) {
                        }
                        rectF2.inset(gl.M(5.0f), gl.M(1.0f));
                    }
                    f4 = 8.0f;
                    f5 = 24.0f;
                }
                if (this.Q0 != null && !f79Var.p) {
                    int M14 = gl.M(f4) + f79Var.m;
                    f79Var.n = M14;
                    i3 += M14;
                }
                if (X()) {
                    i3 = ck9.w(f5, this.R, i3);
                }
                if (y57Var == null && Y()) {
                    setMeasuredDimension(max, this.m0 + r9);
                } else {
                    setMeasuredDimension(max, gl.M(14.0f) + this.m0 + this.P + i3);
                }
                f79Var.c = (getMeasuredHeight() - getPaddingTop()) - f79Var.n;
            }
            i3 = M4 + i5;
            f2 = 140.0f;
            T = T();
            f79Var = this.F0;
            if (T) {
            }
            if (this.Q0 != null) {
                int M142 = gl.M(f4) + f79Var.m;
                f79Var.n = M142;
                i3 += M142;
            }
            if (X()) {
            }
            if (y57Var == null) {
            }
            setMeasuredDimension(max, gl.M(14.0f) + this.m0 + this.P + i3);
            f79Var.c = (getMeasuredHeight() - getPaddingTop()) - f79Var.n;
        }
        f = 30.0f;
        f2 = 140.0f;
        i3 = 0;
        T = T();
        f79Var = this.F0;
        if (T) {
        }
        if (this.Q0 != null) {
        }
        if (X()) {
        }
        if (y57Var == null) {
        }
        setMeasuredDimension(max, gl.M(14.0f) + this.m0 + this.P + i3);
        f79Var.c = (getMeasuredHeight() - getPaddingTop()) - f79Var.n;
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
        yo5 yo5Var;
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        dl1 dl1Var;
        i87 i87Var;
        nj njVar;
        dl1 dl1Var2;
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
        fl1 fl1Var;
        boolean z8;
        yk1 yk1Var;
        y57 y57Var = this.Q0;
        float x = motionEvent.getX() - (this.k0 / 2.0f);
        this.z0 = x;
        float y = motionEvent.getY() + getPaddingTop();
        this.A0 = y;
        boolean z9 = true;
        if (y57Var == null) {
            if (this.k2 != null) {
                if (motionEvent.getAction() == 0) {
                    if (x >= this.b1 && x <= this.c1) {
                        this.G = true;
                        return true;
                    }
                } else if (this.G) {
                    if (motionEvent.getAction() == 1) {
                        this.k2.onClick(this);
                        this.G = false;
                    } else if (motionEvent.getAction() == 3) {
                        this.G = false;
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        s0c s0cVar = this.o0;
        if (s0cVar == null || !s0cVar.d(motionEvent, false)) {
            lhb lhbVar = this.P0;
            if (lhbVar != null) {
                w41 w41Var = lhbVar.m;
                boolean contains = lhbVar.k.contains(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0) {
                    w41Var.c(contains);
                } else if (motionEvent.getAction() != 2) {
                    if (motionEvent.getAction() == 1) {
                        if (w41Var.i) {
                            lhbVar.b();
                        }
                        w41Var.c(false);
                    } else if (motionEvent.getAction() == 3) {
                        w41Var.c(false);
                    }
                }
            }
            if (!T() || !this.I0.e(this.G0, this.H0, motionEvent)) {
                if (U()) {
                    trc trcVar = this.J0;
                    float f = (this.k0 / 2.0f) + this.L0;
                    float paddingTop = this.M0 + getPaddingTop();
                    ArrayList arrayList = trcVar.c;
                    w41 w41Var2 = trcVar.Y;
                    float x2 = motionEvent.getX() - f;
                    float y3 = motionEvent.getY() - paddingTop;
                    fl1 fl1Var2 = trcVar.a;
                    if (motionEvent.getActionMasked() == 0) {
                        float x3 = motionEvent.getX() - f;
                        float y4 = motionEvent.getY() - paddingTop;
                        src srcVar = trcVar.m;
                        if (srcVar != null && srcVar.n && trcVar.w.contains((int) x3, (int) y4)) {
                            if (!trcVar.D && trcVar.C <= 1.001f) {
                                trcVar.A = trcVar.g();
                                trcVar.B = trcVar.k.F * 0.14f;
                            }
                            ValueAnimator valueAnimator = trcVar.G;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                trcVar.G = null;
                            }
                            trcVar.D = false;
                            trcVar.x = motionEvent.getPointerId(0);
                            trcVar.y = motionEvent.getX();
                            trcVar.z = motionEvent.getY();
                            trcVar.r0 = false;
                            w41Var2.c(false);
                            if (fl1Var2.getParent() != null) {
                                fl1Var2.getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            trcVar.a(3.0f);
                            if (z9) {
                                if (this.J0.x != -1) {
                                    o();
                                    return true;
                                }
                                if (motionEvent.getAction() == 0) {
                                    this.B0 = motionEvent.getX();
                                    this.C0 = motionEvent.getY();
                                    x();
                                    return true;
                                }
                                if (motionEvent.getAction() != 2) {
                                    o();
                                    return true;
                                }
                                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                                if (Math.abs(motionEvent.getX() - this.B0) > scaledTouchSlop || Math.abs(motionEvent.getY() - this.C0) > scaledTouchSlop) {
                                    o();
                                    return true;
                                }
                            }
                        }
                        float M = gl.M(4.0f);
                        boolean z10 = x2 < M && x2 <= ((float) gl.M(206.0f)) - M && y3 >= M && y3 <= ((float) gl.M(140.0f)) - M;
                        if (trcVar.q0 != null) {
                            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = trcVar.l0;
                            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !trcVar.m0) {
                                float M2 = x2 - ((gl.M(206.0f) - trcVar.q0.j()) / 2.0f);
                                float M3 = y3 - gl.M(143.0f);
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    fl1Var = fl1Var2;
                                    if (((zra) obj).getBounds().contains((int) M2, (int) M3)) {
                                        z8 = true;
                                        break;
                                    }
                                    fl1Var2 = fl1Var;
                                }
                            }
                        }
                        fl1Var = fl1Var2;
                        z8 = false;
                        boolean z11 = !z10 || z8;
                        if (motionEvent.getAction() != 0) {
                            trcVar.r0 = z11;
                            w41Var2.c(z11);
                        } else if (motionEvent.getAction() == 2) {
                            if (trcVar.r0) {
                                w41Var2.c(z11);
                            }
                        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                            z9 = trcVar.r0;
                            boolean z12 = motionEvent.getAction() == 1 && z9 && z11;
                            trcVar.r0 = false;
                            w41Var2.c(false);
                            if (z12 && z8) {
                                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = trcVar.l0;
                                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                                    trcVar.m0 = true;
                                    enb enbVar = trcVar.q0;
                                    enbVar.p(yv3.m(tL_messageActionGramTransfer2.comment, enbVar.a.getFontMetricsInt(), false, null, 0));
                                    trcVar.d.addAll(arrayList);
                                    arrayList.clear();
                                    fl1Var.requestLayout();
                                    fl1Var.invalidate();
                                    if (z9) {
                                    }
                                }
                            }
                            if (z12 && (yk1Var = trcVar.s0) != null) {
                                yk1Var.run();
                            }
                            if (z9) {
                            }
                        }
                        z9 = trcVar.r0;
                        if (z9) {
                        }
                    } else {
                        if (trcVar.x != -1) {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 1) {
                                if (actionMasked == 2) {
                                    int findPointerIndex = motionEvent.findPointerIndex(trcVar.x);
                                    if (findPointerIndex < 0) {
                                        trcVar.j();
                                    } else {
                                        float f2 = 0.013962634f / gl.p;
                                        trcVar.A = me4.A(motionEvent.getX(findPointerIndex), trcVar.y, f2, trcVar.A);
                                        trcVar.B = me4.A(motionEvent.getY(findPointerIndex), trcVar.z, f2, trcVar.B);
                                        trcVar.y = motionEvent.getX(findPointerIndex);
                                        trcVar.z = motionEvent.getY(findPointerIndex);
                                        fl1Var2.invalidate();
                                    }
                                } else if (actionMasked != 3) {
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == trcVar.x) {
                                        int i3 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                                        trcVar.x = motionEvent.getPointerId(i3);
                                        trcVar.y = motionEvent.getX(i3);
                                        trcVar.z = motionEvent.getY(i3);
                                    }
                                }
                                if (z9) {
                                }
                            }
                            trcVar.j();
                            if (z9) {
                            }
                        }
                        float M4 = gl.M(4.0f);
                        if (x2 < M4) {
                        }
                        if (trcVar.q0 != null) {
                        }
                        fl1Var = fl1Var2;
                        z8 = false;
                        if (z10) {
                        }
                        if (motionEvent.getAction() != 0) {
                        }
                        z9 = trcVar.r0;
                        if (z9) {
                        }
                    }
                    return true;
                }
                if (!this.F0.c(motionEvent)) {
                    int action = motionEvent.getAction();
                    ImageReceiver imageReceiver = this.J;
                    int i4 = this.I;
                    RectF rectF = this.p0;
                    View view = this.U1;
                    w41 w41Var3 = this.n;
                    if (action != 0) {
                        b = 4;
                        if (motionEvent.getAction() != 2) {
                            o();
                        }
                        if (this.G) {
                            if (motionEvent.getAction() == 2) {
                                if (x < this.b1 || x > this.c1) {
                                    z = false;
                                    this.G = false;
                                    z2 = z;
                                }
                            } else if (motionEvent.getAction() == 1) {
                                View.OnClickListener onClickListener = this.k2;
                                if (onClickListener != null) {
                                    onClickListener.onClick(this);
                                }
                                this.G = false;
                            } else if (motionEvent.getAction() == 3) {
                                this.G = false;
                            }
                            z2 = false;
                        } else if (this.F) {
                            int action2 = motionEvent.getAction();
                            if (action2 == 1) {
                                this.F = false;
                                view.setPressed(false);
                                w41Var3.c(false);
                                if (this.g1 != null && y57Var.C != null && (message2 = y57Var.k) != null && svb.g(message2.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                                    this.g1.B(this, this.Q0.N1());
                                } else if (this.p1 && !this.o1 && (dl1Var2 = this.t1) != null) {
                                    int height = dl1Var2.d.getHeight() - this.q1;
                                    this.o1 = true;
                                    cl1 cl1Var = this.g1;
                                    if (cl1Var != null) {
                                        cl1Var.j(this);
                                        if (getParent() instanceof l99) {
                                            ((l99) getParent()).z0(0, gl.M(24.0f) + height, null);
                                            return true;
                                        }
                                    }
                                } else if (this.P0 != null && this.N1.contains(motionEvent.getX(), motionEvent.getY())) {
                                    this.P0.b();
                                    return true;
                                }
                            } else if (action2 == 2) {
                                dl1 dl1Var3 = this.t1;
                                if (dl1Var3 == null || !this.p1) {
                                    this.F = false;
                                } else {
                                    RectF rectF2 = gl.P;
                                    float f3 = dl1Var3.a;
                                    rectF2.set(f3, dl1Var3.b, dl1Var3.d.getWidth() + f3, this.t1.b + r8.d.getHeight());
                                    if (!rectF2.contains(x, y)) {
                                        this.F = false;
                                    }
                                }
                                z = true;
                                z2 = z;
                            } else if (action2 == 3) {
                                this.F = false;
                                w41Var3.c(false);
                            }
                            z = false;
                            z2 = z;
                        } else {
                            if (this.b0) {
                                int action3 = motionEvent.getAction();
                                if (action3 == 1) {
                                    this.a0 = false;
                                    this.b0 = false;
                                    view.setPressed(false);
                                    w41Var3.c(false);
                                    if (this.c2 != null) {
                                        playSoundEffect(0);
                                        cl1 cl1Var2 = this.g1;
                                        e w = cl1Var2 != null ? cl1Var2.w() : LaunchActivity.S();
                                        if (w != null && this.c2 != null && this.Q0 != null) {
                                            final e31 b0 = e31.b0(w);
                                            if (this.c2.buyer) {
                                                final Context context = getContext();
                                                int e1 = this.Q0.e1();
                                                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.c2;
                                                HashMap hashMap = qu7.a;
                                                final long j = tL_messageActionStarGiftOnchainOffer2.offer_id;
                                                if (qu7.b(j)) {
                                                    TL_stars.cancelStarGiftOnchainOffer cancelstargiftonchainoffer = new TL_stars.cancelStarGiftOnchainOffer();
                                                    cancelstargiftonchainoffer.offer_msg_id = e1;
                                                    final int i5 = this.I;
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                                    hc hcVar = new hc((byte) 0);
                                                    final kqb kqbVar = this.h1;
                                                    connectionsManager.sendRequestTyped(cancelstargiftonchainoffer, hcVar, new zec() { // from class: ou7
                                                        @Override // zec
                                                        public final void a(Object obj2, Object obj3) {
                                                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                                            long j2 = j;
                                                            Context context2 = context;
                                                            int i6 = i5;
                                                            kqb kqbVar2 = kqbVar;
                                                            e31 e31Var = b0;
                                                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                                                qu7.g(j2);
                                                                ev7.u(context2, i6, kqbVar2, e31Var, tL_error, null);
                                                                return;
                                                            }
                                                            x35 p = qu7.p(context2, kqbVar2, e31Var, i6, tL_payments_starGiftOnchainOfferTx);
                                                            if (p == null) {
                                                                qu7.g(j2);
                                                                return;
                                                            }
                                                            ks7 ks7Var = new ks7(context2, i6, tL_messageActionStarGiftOnchainOffer2, tL_payments_starGiftOnchainOfferTx, p, kqbVar2, e31Var);
                                                            int i7 = hu7.y2;
                                                            boolean[] zArr = new boolean[1];
                                                            oe7 oe7Var = new oe7((Object) zArr, (Object) new Runnable[]{c.C(i6).k(p, new p((Object) zArr, (Object) oe7Var, (Object) ks7Var, (byte) 23))}, (Object) ks7Var, (byte) 19);
                                                            gl.e3(oe7Var, 5000L);
                                                        }
                                                    });
                                                }
                                            } else {
                                                final Context context2 = getContext();
                                                final int e12 = this.Q0.e1();
                                                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.c2;
                                                HashMap hashMap2 = qu7.a;
                                                final long j2 = tL_messageActionStarGiftOnchainOffer3.offer_id;
                                                final int i6 = this.I;
                                                if (qu7.k(i6, j2)) {
                                                    qu7.r(b0);
                                                } else if (qu7.b(j2)) {
                                                    TL_stars.acceptStarGiftOnchainOffer acceptstargiftonchainoffer = new TL_stars.acceptStarGiftOnchainOffer();
                                                    acceptstargiftonchainoffer.offer_msg_id = e12;
                                                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i6);
                                                    hc hcVar2 = new hc((byte) 0);
                                                    final kqb kqbVar2 = this.h1;
                                                    connectionsManager2.sendRequestTyped(acceptstargiftonchainoffer, hcVar2, new zec() { // from class: nu7
                                                        @Override // zec
                                                        public final void a(Object obj2, Object obj3) {
                                                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                                            long j3 = j2;
                                                            Context context3 = context2;
                                                            kqb kqbVar3 = kqbVar2;
                                                            int i7 = i6;
                                                            e31 e31Var = b0;
                                                            if (tL_payments_starGiftOnchainOfferTx == null || tL_payments_starGiftOnchainOfferTx.message == null) {
                                                                qu7.g(j3);
                                                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                                                    ev7.u(context3, i7, kqbVar3, e31Var, tL_error, null);
                                                                    return;
                                                                } else {
                                                                    ev7.s(context3, kqbVar3, sc6.M0(2131749506, null), null);
                                                                    return;
                                                                }
                                                            }
                                                            x35 p = qu7.p(context3, kqbVar3, e31Var, i7, tL_payments_starGiftOnchainOfferTx);
                                                            if (p == null) {
                                                                qu7.g(j3);
                                                                return;
                                                            }
                                                            TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                                                            if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                                                try {
                                                                    x35 b2 = x35.b(tL_payments_starGiftOnchainOfferTxMessage);
                                                                    List list = b2.g;
                                                                    if (list == null) {
                                                                        list = Collections.singletonList(b2);
                                                                    }
                                                                    Iterator it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            break;
                                                                        } else if (((x35) it.next()).e != 3) {
                                                                            b2 = null;
                                                                            break;
                                                                        }
                                                                    }
                                                                    p.f = b2;
                                                                } catch (Exception e) {
                                                                    yc4.g(e, true);
                                                                }
                                                            }
                                                            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer4 = tL_messageActionStarGiftOnchainOffer3;
                                                            TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer4.gift;
                                                            String i8 = starGift2 != null ? ev7.i(starGift2) : "";
                                                            hu7 hu7Var = new hu7(context3, i7, tL_messageActionStarGiftOnchainOffer4.gift, kqbVar3);
                                                            hu7Var.h1(gl.T2(sc6.a0(null, null, 2131749522, i8, ev7.l(tL_messageActionStarGiftOnchainOffer4.amount))), sc6.M0(2131749521, null));
                                                            String M0 = sc6.M0(2131749488, null);
                                                            SpannableStringBuilder m = ev7.m(tL_messageActionStarGiftOnchainOffer4.amount);
                                                            xlb xlbVar = hu7Var.Y1;
                                                            xlbVar.g(M0, m, null, null);
                                                            ev7.c(hu7Var, tL_messageActionStarGiftOnchainOffer4.amount, tL_messageActionStarGiftOnchainOffer4.fee_bps, kqbVar3);
                                                            TL_stars.StarGift starGift3 = tL_messageActionStarGiftOnchainOffer4.gift;
                                                            if (starGift3 != null) {
                                                                ev7.b(hu7Var, starGift3);
                                                                if (tL_messageActionStarGiftOnchainOffer4.gift.availability_total > 0) {
                                                                    xlbVar.g(sc6.M0(2131750253, null), sc6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer4.gift.availability_issued).concat(sc6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer4.gift.availability_total)), null, null);
                                                                }
                                                            }
                                                            TL_wallet.walletOnchainGiftActionOfferAccept walletonchaingiftactionofferaccept = new TL_wallet.walletOnchainGiftActionOfferAccept();
                                                            walletonchaingiftactionofferaccept.offer_address = tL_messageActionStarGiftOnchainOffer4.offer_address;
                                                            walletonchaingiftactionofferaccept.price = tL_messageActionStarGiftOnchainOffer4.amount;
                                                            TL_stars.StarGift starGift4 = tL_messageActionStarGiftOnchainOffer4.gift;
                                                            p.h = walletonchaingiftactionofferaccept;
                                                            p.i = starGift4;
                                                            long j4 = tL_messageActionStarGiftOnchainOffer4.offer_id;
                                                            boolean[] zArr = new boolean[1];
                                                            qu7.j(j4, Long.MAX_VALUE);
                                                            hu7Var.setOnDismissListener(new ku7(zArr, j4, (byte) 1));
                                                            hu7Var.u2.setVisibility(0);
                                                            String M02 = sc6.M0(2131749558, null);
                                                            jz0 jz0Var = new jz0(context3, i7, e12, tL_messageActionStarGiftOnchainOffer4, kqbVar3, hu7Var);
                                                            d51 d51Var = hu7Var.b2;
                                                            d51Var.i(M02, false, true);
                                                            d51Var.setOnClickListener(new vw5(hu7Var, jz0Var, (byte) 13));
                                                            int i9 = tL_messageActionStarGiftOnchainOffer4.expires_at - 10;
                                                            uh6 uh6Var = new uh6((byte) 9);
                                                            hu7Var.m2 = i9;
                                                            hu7Var.n2 = uh6Var;
                                                            hu7Var.c1();
                                                            hu7Var.e1(sc6.M0(2131749525, null));
                                                            hu7Var.p2 = 2131749568;
                                                            hu7Var.f1(p);
                                                            String str = i8;
                                                            hu7Var.d1(new y87((Object) zArr, j4, i7, (Object) str, (byte) 15), new qt0(str, j4, i7, tL_messageActionStarGiftOnchainOffer4), new iu7(context3, i7, kqbVar3, hu7Var, (byte) 0));
                                                            hu7Var.show();
                                                        }
                                                    });
                                                }
                                            }
                                        }
                                        invalidate();
                                    } else if (this.g1 != null) {
                                        int i7 = y57Var.D;
                                        if (i7 == 37) {
                                            playSoundEffect(0);
                                            e S = LaunchActivity.S();
                                            if (S != null) {
                                                new gp2(S, ((TLRPC.TL_messageActionChangeCommunity) y57Var.k.action).community_id, null, null).show();
                                            }
                                        } else if (i7 == 31) {
                                            playSoundEffect(0);
                                            f0();
                                        } else if (i7 == 25) {
                                            playSoundEffect(0);
                                            if (this.g1 != null) {
                                                gl.d3(new lj1(this, (TLRPC.TL_messageActionGiftCode) this.Q0.k.action, (byte) 1));
                                            }
                                        } else if (i7 == 18) {
                                            playSoundEffect(0);
                                            e0();
                                        } else if (i7 == 30) {
                                            playSoundEffect(0);
                                            f0();
                                        } else {
                                            TLRPC.Message message4 = y57Var.k;
                                            if (message4 != null) {
                                                TLRPC.MessageAction messageAction = message4.action;
                                                if ((messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) && ((TLRPC.TL_messageActionSuggestedPostApproval) messageAction).balance_too_low) {
                                                    playSoundEffect(0);
                                                    TLRPC.Message message5 = this.Q0.k;
                                                    if (message5 != null) {
                                                        TLRPC.SuggestedPost suggestedPost = message5.suggested_post;
                                                        if (suggestedPost != null) {
                                                            i87Var = i87.b(suggestedPost);
                                                        } else {
                                                            TLRPC.MessageAction messageAction2 = message5.action;
                                                            if (messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                                                                i87Var = new i87(nj.m(((TLRPC.TL_messageActionSuggestedPostApproval) messageAction2).price), r1.schedule_date);
                                                            }
                                                        }
                                                        njVar = i87Var.a;
                                                        if (njVar != null && njVar.a == oj.a) {
                                                            new r1b(getContext(), this.h1, i87Var.a.a(), 13, pp4.i(i4, y57.B0(this.Q0.k)), null, y57.B0(this.Q0.k)).show();
                                                        }
                                                    }
                                                    i87Var = null;
                                                    njVar = i87Var.a;
                                                    if (njVar != null) {
                                                        new r1b(getContext(), this.h1, i87Var.a.a(), 13, pp4.i(i4, y57.B0(this.Q0.k)), null, y57.B0(this.Q0.k)).show();
                                                    }
                                                }
                                            }
                                            if (((yo5) ce7.s1(i4).n4.get(y57Var.k.local_id)) == null) {
                                                boolean z13 = this.z1;
                                                cl1 cl1Var3 = this.g1;
                                                if (z13) {
                                                    cl1Var3.o(this);
                                                } else {
                                                    cl1Var3.J(this);
                                                }
                                            }
                                        }
                                    }
                                } else if (action3 != 2) {
                                    if (action3 == 3) {
                                        this.a0 = false;
                                        this.b0 = false;
                                        view.setPressed(false);
                                        w41Var3.c(false);
                                    }
                                } else if (!W(y57Var) || (!rectF.contains(x, y) && !this.N1.contains(x, y))) {
                                    this.b0 = false;
                                    view.setPressed(false);
                                    w41Var3.c(false);
                                }
                            } else if (this.a0) {
                                int action4 = motionEvent.getAction();
                                if (action4 == 1) {
                                    this.a0 = false;
                                    if (!this.p1 || this.o1 || (dl1Var = this.t1) == null) {
                                        int i8 = y57Var.D;
                                        if (i8 == 31) {
                                            f0();
                                        } else if (i8 == 25) {
                                            if (this.g1 != null) {
                                                gl.d3(new lj1(this, (TLRPC.TL_messageActionGiftCode) this.Q0.k.action, (byte) 1));
                                            }
                                        } else if (i8 == 18) {
                                            e0();
                                        } else if (i8 == 30) {
                                            f0();
                                        } else if (i8 == 33) {
                                            y57 y57Var2 = this.Q0;
                                            if (y57Var2 != null && (message = y57Var2.k) != null) {
                                                TLRPC.MessageAction messageAction3 = message.action;
                                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                                                    starGift = ((TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction3).gift;
                                                } else if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                                    starGift = ((TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction3).gift;
                                                }
                                                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.slug)) {
                                                    playSoundEffect(0);
                                                    kxa kxaVar = new kxa(getContext(), this.I, 0L, this.h1, null);
                                                    kxaVar.n2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                                                    kxaVar.show();
                                                }
                                            }
                                        } else if (this.g1 != null) {
                                            if (i8 != 21 || (yo5Var = (yo5) ce7.s1(i4).n4.get(y57Var.k.local_id)) == null) {
                                                this.g1.o(this);
                                                playSoundEffect(0);
                                            } else {
                                                yo5Var.a();
                                            }
                                        }
                                    } else {
                                        int height2 = dl1Var.d.getHeight() - this.q1;
                                        this.o1 = true;
                                        cl1 cl1Var4 = this.g1;
                                        if (cl1Var4 != null) {
                                            cl1Var4.j(this);
                                            if (getParent() instanceof l99) {
                                                ((l99) getParent()).z0(0, gl.M(16.0f) + height2, null);
                                                return true;
                                            }
                                        }
                                    }
                                } else if (action4 != 2) {
                                    if (action4 == 3) {
                                        this.a0 = false;
                                    }
                                } else if (Y()) {
                                    if (!this.N1.contains(x, y)) {
                                        this.a0 = false;
                                    }
                                } else if (!imageReceiver.H(x, y)) {
                                    this.a0 = false;
                                }
                            }
                            z2 = false;
                        }
                    } else if (this.g1 != null) {
                        if ((y57Var.D == 11 || W(y57Var)) && imageReceiver.H(x, y)) {
                            this.a0 = true;
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (y57Var.D == 33 && this.N1.contains(x, y) && (this.y1 == null || !rectF.contains(x, y))) {
                            this.a0 = true;
                            z5 = true;
                        }
                        if (this.K1.i.q == 4 && (((i = y57Var.D) == 21 || i == 22) && this.N1.contains(x, y))) {
                            this.a0 = true;
                            z5 = true;
                        }
                        dl1 dl1Var4 = this.t1;
                        if (dl1Var4 == null || !this.p1) {
                            z6 = z5;
                            b = 4;
                        } else {
                            RectF rectF3 = gl.P;
                            float f4 = dl1Var4.a;
                            b = 4;
                            z6 = z5;
                            rectF3.set(f4, dl1Var4.b, dl1Var4.d.getWidth() + f4, this.t1.b + r1.d.getHeight());
                            if (rectF3.contains(x, y)) {
                                this.F = true;
                                z6 = true;
                            }
                        }
                        if (!W(y57Var) || this.y1 == null || (((tL_messageActionStarGiftOnchainOffer = this.c2) != null && this.d2 && qu7.l(i4, tL_messageActionStarGiftOnchainOffer.offer_id)) || !(rectF.contains(x, y) || (this.z1 && this.N1.contains(x, y))))) {
                            z7 = true;
                        } else {
                            z7 = true;
                            this.b0 = true;
                            view.setPressed(true);
                            w41Var3.c(true);
                            z6 = true;
                        }
                        if (!z6 && X()) {
                            this.F = z7;
                            z6 = true;
                        }
                        if (!z6) {
                            y57 y57Var3 = this.Q0;
                            if (svb.g((y57Var3 == null || (message3 = y57Var3.k) == null) ? null : message3.action, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                                this.F = true;
                                z6 = true;
                            }
                        }
                        if (z6) {
                            x();
                        }
                        z2 = z6;
                    } else {
                        b = 4;
                        z2 = false;
                    }
                    if (!z2 && (motionEvent.getAction() == 0 || ((this.y != null || this.E != null) && motionEvent.getAction() == 1))) {
                        dl1 dl1Var5 = this.t1;
                        if (dl1Var5 != null && !dl1Var5.f.isEmpty() && !this.H) {
                            ArrayList arrayList2 = this.t1.f;
                            int size2 = arrayList2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = arrayList2.get(i9);
                                i9++;
                                zra zraVar = (zra) obj2;
                                Rect bounds = zraVar.getBounds();
                                dl1 dl1Var6 = this.t1;
                                if (bounds.contains((int) (x - dl1Var6.a), (int) (y - dl1Var6.b))) {
                                    this.y = null;
                                    if (motionEvent.getAction() == 0) {
                                        this.E = zraVar;
                                        z2 = true;
                                    } else {
                                        zra zraVar2 = this.E;
                                        z3 = true;
                                        if (zraVar == zraVar2) {
                                            this.H = true;
                                            zraVar2.q = new yk1(this, b);
                                            float sqrt = (float) Math.sqrt(Math.pow(this.t1.d.getHeight(), 2.0d) + Math.pow(this.t1.d.getWidth(), 2.0d));
                                            zra zraVar3 = this.E;
                                            dl1 dl1Var7 = this.t1;
                                            zraVar3.k((int) (x - dl1Var7.a), (int) (y - dl1Var7.b), sqrt, false);
                                            invalidate();
                                        }
                                        z2 = true;
                                    }
                                }
                            }
                        }
                        z3 = true;
                        if (!z2 && (staticLayout = this.N) != null) {
                            if (x >= this.S) {
                                float f5 = this.T;
                                if (y >= f5 && x <= r5 + this.O && y <= r6 + this.P) {
                                    float f6 = y - f5;
                                    float f7 = x - this.U;
                                    if (!z2) {
                                        int lineForVertical = staticLayout.getLineForVertical((int) f6);
                                        int offsetForHorizontal = this.N.getOffsetForHorizontal(lineForVertical, f7);
                                        float lineLeft = this.N.getLineLeft(lineForVertical);
                                        if (lineLeft <= f7 && this.N.getLineWidth(lineForVertical) + lineLeft >= f7) {
                                            CharSequence charSequence = y57Var.v;
                                            if (charSequence instanceof Spannable) {
                                                URLSpan[] uRLSpanArr = (URLSpan[]) ((Spannable) charSequence).getSpans(offsetForHorizontal, offsetForHorizontal, URLSpan.class);
                                                if (uRLSpanArr.length != 0) {
                                                    if (motionEvent.getAction() == 0) {
                                                        this.y = uRLSpanArr[0];
                                                    } else {
                                                        URLSpan uRLSpan = uRLSpanArr[0];
                                                        URLSpan uRLSpan2 = this.y;
                                                        if (uRLSpan == uRLSpan2) {
                                                            d0(uRLSpan2);
                                                        }
                                                    }
                                                    z4 = z3;
                                                    z2 = z4;
                                                } else {
                                                    this.y = null;
                                                }
                                                z4 = z2;
                                                z2 = z4;
                                            }
                                        }
                                        this.y = null;
                                    }
                                }
                            }
                        }
                        this.y = null;
                    }
                    if (!z2) {
                        z2 = A(motionEvent);
                    }
                    return !z2 ? super.onTouchEvent(motionEvent) : z2;
                }
                return true;
            }
        }
        return true;
    }

    @Override // jf0
    public final boolean q() {
        cl1 cl1Var = this.g1;
        if (cl1Var != null) {
            return cl1Var.i0(this, this.z0, this.A0);
        }
        return false;
    }

    public void setCustomText(CharSequence charSequence) {
        this.S0 = charSequence;
        if (charSequence != null) {
            l0(false);
        }
    }

    public void setDelegate(cl1 cl1Var) {
        this.g1 = cl1Var;
    }

    public void setInvalidateColors(boolean z) {
        if (this.f1 == z) {
            return;
        }
        this.f1 = z;
        invalidate();
    }

    public void setInvalidateListener(Runnable runnable) {
        this.u2 = runnable;
    }

    public void setInvalidateWithParent(View view) {
        this.w = view;
    }

    public void setInvalidatesParent(boolean z) {
        this.t2 = z;
    }

    public void setMessageObject(y57 y57Var) {
        i0(y57Var, false);
    }

    public void setOnActionClickListener(View.OnClickListener onClickListener) {
        this.k2 = onClickListener;
    }

    public void setOverrideTextMaxWidth(int i) {
        this.l2 = i;
    }

    public void setScrimReaction(Integer num) {
        this.F0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.n0 != z) {
            this.n0 = z;
            V();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        this.K0 = z;
        trc trcVar = this.J0;
        if (trcVar != null) {
            trcVar.n(z);
        }
        ArrayList arrayList = this.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zra) obj).invalidateSelf();
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.N0) + f);
        this.N0 = f;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.K || drawable == this.r || super.verifyDrawable(drawable);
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
    public final void y() {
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
        CharSequence T2;
        TL_stars.StarGift starGift2;
        String str2;
        CharSequence charSequence6;
        String q;
        TLRPC.Peer peer;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int i2;
        TLRPC.MessageMedia messageMedia;
        y57 y57Var = this.Q0;
        int i3 = this.I;
        if (y57Var == null) {
            charSequence = this.S0;
        } else if (U()) {
            CharSequence q2 = c.C(i3).q(((TLRPC.TL_messageActionGramTransfer) y57Var.k.action).amount, false);
            if (!TextUtils.isEmpty(q2)) {
                charSequence = sc6.V(null, null, 2131742597, gm.cloneSpans(y57Var.v), q2);
                if (charSequence == null) {
                    TLRPC.Message message2 = y57Var.k;
                    if (message2 == null || (messageMedia = message2.media) == null || messageMedia.ttl_seconds == 0) {
                        charSequence = gm.cloneSpans(y57Var.v);
                    } else if (messageMedia.photo != null) {
                        charSequence = sc6.M0(2131753932, null);
                    } else {
                        TLRPC.Document document = messageMedia.document;
                        charSequence = ((document instanceof TLRPC.TL_documentEmpty) || ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && document == null)) ? messageMedia.voice ? sc6.M0(2131753914, null) : messageMedia.round ? sc6.M0(2131753925, null) : sc6.M0(2131753917, null) : gm.cloneSpans(y57Var.v);
                    }
                }
            }
            charSequence = null;
            if (charSequence == null) {
            }
        } else {
            if (y57Var.g3()) {
                charSequence = y57Var.k.media.user_id != pdc.h(i3).e() ? i9b.e(new Object[0], 2131750830, true) : i9b.e(new Object[]{ce7.s1(i3).X1(Long.valueOf(y57.B0(y57Var.k))).first_name}, 2131750829, true);
            } else {
                cl1 cl1Var = this.g1;
                if (cl1Var != null && cl1Var.c() == 0 && y57.D4(y57Var)) {
                    charSequence = pp4.c(ce7.s1(i3).h4.f(-y57.B0(y57Var.k), y57.b2(i3, y57Var.k, true, false)), y57Var);
                }
                charSequence = null;
            }
            if (charSequence == null) {
            }
        }
        y57 y57Var2 = this.Q0;
        if (y57Var2 != null && y57Var2.j2) {
            charSequence = "";
        }
        if (y57Var2 != null && (message = y57Var2.k) != null && (messageAction = message.action) != null) {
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
                spannableStringBuilder2.setSpan(new fn2(i2, 0), 0, 1, 33);
                charSequence = spannableStringBuilder2;
            }
        }
        G(this.W, charSequence);
        if (this.P0 != null) {
            this.N = null;
            this.P = 0;
            this.Q = null;
            this.R = 0;
            this.T = 0;
        }
        if (y57Var != null) {
            TLRPC.Message message3 = y57Var.k;
            if (message3 != null) {
                TLRPC.MessageAction messageAction2 = message3.action;
                if ((messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) && ((TLRPC.TL_messageActionSuggestedPostApproval) messageAction2).balance_too_low) {
                    F(null, null, charSequence, false, !fd2.z(i3, 24, y57.B0(message3)) ? sc6.M0(2131744800, null) : null, 11, null, this.j1, false);
                    this.N = null;
                    this.P = 0;
                    this.Q = null;
                    this.R = 0;
                    this.T = 0;
                }
            }
            CharSequence charSequence7 = charSequence;
            if (message3 != null) {
                TLRPC.MessageAction messageAction3 = message3.action;
                if ((messageAction3 instanceof TLRPC.TL_messageActionSuggestedPostApproval) && ((TLRPC.TL_messageActionSuggestedPostApproval) messageAction3).rejected) {
                    F(null, null, charSequence7, false, null, 11, null, this.j1, false);
                    this.N = null;
                    this.P = 0;
                    this.Q = null;
                    this.R = 0;
                    this.T = 0;
                }
            }
            int i4 = y57Var.D;
            if (i4 == 11) {
                float M = gl.M(19.0f) + this.P;
                float f = gl.u;
                this.J.i0((this.W - gl.u) / 2.0f, M, f, f);
            } else if (i4 == 25) {
                E();
            } else {
                long j3 = 0;
                TextPaint textPaint = this.G1;
                if (i4 == 30) {
                    TLRPC.User X1 = ce7.s1(i3).X1(Long.valueOf(y57.B0(this.Q0.k)));
                    TLRPC.MessageAction messageAction4 = y57Var.k.action;
                    if (messageAction4 instanceof TLRPC.TL_messageActionGiftStars) {
                        F(sc6.H(',', "ActionGiftStarsTitle", (int) ((TLRPC.TL_messageActionGiftStars) messageAction4).stars), null, gl.T2(this.Q0.O3() ? sc6.a0(null, null, 2131754624, cec.l(X1)) : sc6.M0(2131754623, null)), false, sc6.M0(2131754619, null), 11, null, this.j1, true);
                    } else if ((messageAction4 instanceof TLRPC.TL_messageActionStarGiftUnique) && ((TLRPC.TL_messageActionStarGiftUnique) messageAction4).refunded) {
                        long e = pdc.h(i3).e();
                        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) y57Var.k.action;
                        if (y57Var.O3() != (!tL_messageActionStarGiftUnique.upgrade)) {
                            e = y57.B0(y57Var.k);
                        }
                        TLRPC.User X12 = ce7.s1(i3).X1(Long.valueOf(e));
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) sc6.M0(tL_messageActionStarGiftUnique.prepaid_upgrade ? 2131750381 : 2131750390, null)).append((CharSequence) " ");
                        if (X12 != null && X12.photo != null) {
                            spannableStringBuilder3.append((CharSequence) "a ");
                            gc0 gc0Var = new gc0(18.0f, i3, this);
                            gc0Var.e(X12);
                            spannableStringBuilder3.setSpan(gc0Var, spannableStringBuilder3.length() - 2, spannableStringBuilder3.length() - 1, 33);
                        }
                        spannableStringBuilder3.append((CharSequence) cec.l(X12));
                        F(spannableStringBuilder3, null, sc6.M0(2131750382, null), false, sc6.M0(2131754619, null), 12, sc6.M0(2131749832, null), this.j1, true);
                    } else if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction4;
                        long j4 = tL_messageActionStarGift.convert_stars;
                        long e2 = pdc.h(i3).e();
                        TLRPC.Peer peer2 = tL_messageActionStarGift.peer;
                        boolean z4 = peer2 != null && (!tL_messageActionStarGift.prepaid_upgrade || (peer2 instanceof TLRPC.TL_peerChannel));
                        boolean z5 = y57.B0(y57Var.k) == e2 && !z4;
                        long Z0 = y57Var.Z0();
                        if (!tL_messageActionStarGift.prepaid_upgrade && (peer = tL_messageActionStarGift.from_id) != null) {
                            Z0 = fg3.n(peer);
                        }
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        TLObject b2 = ce7.s1(i3).b2(Z0);
                        long n = fg3.n(tL_messageActionStarGift.to_id);
                        TLObject b22 = ce7.s1(i3).b2(n);
                        if (!tL_messageActionStarGift.can_upgrade || tL_messageActionStarGift.converted) {
                            z2 = z4;
                            j = n;
                        } else {
                            z2 = z4;
                            j = n;
                            if (tL_messageActionStarGift.upgrade_stars > 0 && !tL_messageActionStarGift.upgraded) {
                                z3 = true;
                                if (j == 0 && tL_messageActionStarGift.auction_acquired && b22 != null) {
                                    spannableStringBuilder4.append((CharSequence) sc6.M0(2131750387, null)).append((CharSequence) " ");
                                    if (!(b22 instanceof TLRPC.User) ? !(!(b22 instanceof TLRPC.Chat) || ((TLRPC.Chat) b22).photo == null) : ((TLRPC.User) b22).photo != null) {
                                        spannableStringBuilder4.append((CharSequence) "a ");
                                        gc0 gc0Var2 = new gc0(18.0f, i3, this);
                                        rb0 rb0Var = gc0Var2.c;
                                        rb0Var.o(b22);
                                        gc0Var2.b.U(b22, rb0Var, null);
                                        spannableStringBuilder4.setSpan(gc0Var2, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                                    }
                                    spannableStringBuilder = spannableStringBuilder4;
                                    spannableStringBuilder.append((CharSequence) fg3.t(b22));
                                    j2 = j4;
                                } else {
                                    spannableStringBuilder = spannableStringBuilder4;
                                    if (z5) {
                                        j2 = j4;
                                        spannableStringBuilder.append((CharSequence) sc6.M0(tL_messageActionStarGift.prepaid_upgrade ? 2131750381 : 2131750390, null)).append((CharSequence) " ");
                                        if (!(b2 instanceof TLRPC.User) ? !(!(b2 instanceof TLRPC.Chat) || ((TLRPC.Chat) b2).photo == null) : ((TLRPC.User) b2).photo != null) {
                                            spannableStringBuilder.append((CharSequence) "a ");
                                            gc0 gc0Var3 = new gc0(18.0f, i3, this);
                                            rb0 rb0Var2 = gc0Var3.c;
                                            rb0Var2.o(b2);
                                            gc0Var3.b.U(b2, rb0Var2, null);
                                            spannableStringBuilder.setSpan(gc0Var3, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 33);
                                        }
                                        spannableStringBuilder.append((CharSequence) fg3.t(b2));
                                    } else if (tL_messageActionStarGift.gift_num <= 0 || (starGift = tL_messageActionStarGift.gift) == null || (str = starGift.title) == null) {
                                        j2 = j4;
                                        spannableStringBuilder.append((CharSequence) sc6.M0(2131750392, null));
                                    } else {
                                        j2 = j4;
                                        spannableStringBuilder.append((CharSequence) str).append((CharSequence) " #").append((CharSequence) sc6.E(tL_messageActionStarGift.gift_num, ','));
                                    }
                                }
                                boolean z6 = !((y57Var.O3() || z5) && tL_messageActionStarGift.converted) && tL_messageActionStarGift.convert_stars > 0 && ((int) ce7.s1(i3).l4.D3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i3).getCurrentTime() - y57Var.k.date) > 0 && !tL_messageActionStarGift.refunded;
                                if (tL_messageActionStarGift.refunded) {
                                    TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGift.message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(tL_messageActionStarGift.message.text);
                                        textPaint.setTextSize(gl.M(13.0f));
                                        y57.a(spannableStringBuilder5, tL_messageActionStarGift.message.entities, false, true, true);
                                        T2 = y57.y5(textPaint.getFontMetricsInt(), yv3.m(spannableStringBuilder5, textPaint.getFontMetricsInt(), false, null, 0), tL_messageActionStarGift.message.entities);
                                    } else if (tL_messageActionStarGift.auction_acquired) {
                                        T2 = sc6.Z(2131750373, sc6.E(tL_messageActionStarGift.gift.stars + tL_messageActionStarGift.upgrade_stars, ','));
                                    } else if (!z2) {
                                        long j5 = j2;
                                        if (z5) {
                                            T2 = (!tL_messageActionStarGift.converted || j5 <= 0) ? tL_messageActionStarGift.can_upgrade ? gl.T2(sc6.L0(2131750395)) : gl.T2(sc6.L0(2131750396)) : sc6.I((int) j5, "Gift2ActionConvertedInfo");
                                        } else if (z3) {
                                            T2 = gl.T2(y57Var.O3() ? sc6.Z(2131750383, cec.l(X1)) : sc6.L0(2131750384));
                                        } else {
                                            T2 = y57Var.O3() ? (!z6 || j5 <= 0) ? tL_messageActionStarGift.can_upgrade ? gl.T2(sc6.Z(2131750404, cec.l(X1))) : gl.T2(sc6.Z(2131750405, cec.l(X1))) : gl.T2(sc6.J((int) j5, "Gift2ActionOutInfo", cec.l(X1))) : tL_messageActionStarGift.converted ? sc6.I((int) j5, "Gift2ActionConvertedInfo") : tL_messageActionStarGift.saved ? !z6 ? sc6.L0(2131750419) : sc6.L0(2131750398) : !z6 ? sc6.L0(2131750420) : gl.T2(sc6.I((int) j5, "Gift2ActionInfo"));
                                        }
                                    } else if (tL_messageActionStarGift.converted) {
                                        T2 = sc6.I((int) j2, "Gift2ActionConvertedInfo");
                                    } else {
                                        long j6 = j2;
                                        T2 = (!z6 || j6 <= 0) ? gl.T2(sc6.L0(2131750411)) : gl.T2(sc6.I((int) j6, "Gift2ActionInfoChannel"));
                                    }
                                } else {
                                    T2 = sc6.L0(2131750418);
                                }
                                CharSequence charSequence8 = T2;
                                starGift2 = tL_messageActionStarGift.gift;
                                if (starGift2 == null && starGift2.limited) {
                                    int i5 = starGift2.availability_total;
                                    str2 = sc6.Z(2131750086, i5 > 1500 ? gl.p0(i5, 0) : Integer.valueOf(i5));
                                } else {
                                    str2 = null;
                                }
                                CharSequence L03 = sc6.L0(2131754619);
                                if (y57Var.O3()) {
                                    charSequence6 = L03;
                                    if (!tL_messageActionStarGift.forceIn) {
                                    }
                                }
                                charSequence6 = L03;
                                charSequence6 = L03;
                                if (!y57Var.O3() && z3) {
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
                                    spannableStringBuilder6.append("^  ");
                                    fn2 fn2Var = new fn2(org.telegram.messenger.beta.R.drawable.gift_unpack);
                                    fn2Var.I = 0.8f;
                                    fn2Var.J = 0.8f;
                                    spannableStringBuilder6.setSpan(fn2Var, 0, 1, 33);
                                    spannableStringBuilder6.append(sc6.L0(2131749823));
                                    charSequence6 = spannableStringBuilder6;
                                }
                                TL_stars.StarGift starGift3 = tL_messageActionStarGift.gift;
                                F(spannableStringBuilder, (starGift3 != null || starGift3.released_by == null || (q = fg3.q(ce7.s1(i3).b2(fg3.n(tL_messageActionStarGift.gift.released_by)))) == null) ? null : kxa.k2(sc6.Z(2131750400, "@".concat(q))), charSequence8, false, charSequence6, 11, str2, this.j1, true);
                            }
                        }
                        z3 = false;
                        if (j == 0) {
                        }
                        spannableStringBuilder = spannableStringBuilder4;
                        if (z5) {
                        }
                        if (y57Var.O3()) {
                        }
                        if (tL_messageActionStarGift.refunded) {
                        }
                        CharSequence charSequence82 = T2;
                        starGift2 = tL_messageActionStarGift.gift;
                        if (starGift2 == null) {
                        }
                        str2 = null;
                        CharSequence L032 = sc6.L0(2131754619);
                        if (y57Var.O3()) {
                        }
                        charSequence6 = L032;
                        charSequence6 = L032;
                        if (!y57Var.O3()) {
                            SpannableStringBuilder spannableStringBuilder62 = new SpannableStringBuilder();
                            spannableStringBuilder62.append("^  ");
                            fn2 fn2Var2 = new fn2(org.telegram.messenger.beta.R.drawable.gift_unpack);
                            fn2Var2.I = 0.8f;
                            fn2Var2.J = 0.8f;
                            spannableStringBuilder62.setSpan(fn2Var2, 0, 1, 33);
                            spannableStringBuilder62.append(sc6.L0(2131749823));
                            charSequence6 = spannableStringBuilder62;
                        }
                        TL_stars.StarGift starGift32 = tL_messageActionStarGift.gift;
                        F(spannableStringBuilder, (starGift32 != null || starGift32.released_by == null || (q = fg3.q(ce7.s1(i3).b2(fg3.n(tL_messageActionStarGift.gift.released_by)))) == null) ? null : kxa.k2(sc6.Z(2131750400, "@".concat(q))), charSequence82, false, charSequence6, 11, str2, this.j1, true);
                    } else if (messageAction4 instanceof TLRPC.TL_messageActionGiftTon) {
                        F(sc6.L0(2131754617), null, this.Q0.v, false, sc6.L0(2131754619), 11, null, this.j1, true);
                        this.N = null;
                        this.P = 0;
                        this.Q = null;
                        this.R = 0;
                        this.T = 0;
                    } else {
                        F(sc6.L0(2131754546), null, this.Q0.v, false, sc6.L0(2131754619), 11, null, this.j1, true);
                        this.N = null;
                        this.P = 0;
                        this.Q = null;
                        this.R = 0;
                        this.T = 0;
                    }
                } else if (i4 == 33) {
                    TLRPC.MessageAction messageAction5 = message3.action;
                    if (messageAction5 instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction5;
                        HashMap hashMap = qu7.a;
                        this.e2 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                        boolean b0 = b0();
                        this.f2 = b0;
                        if (this.d2) {
                            if (b0) {
                                L02 = sc6.L0(2131748525);
                            } else {
                                L02 = sc6.L0(tL_messageActionStarGiftOnchainOffer.buyer ? 2131749505 : 2131749531);
                            }
                            charSequence5 = L02;
                        } else {
                            charSequence5 = null;
                        }
                        F(null, null, c0(qu7.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer), false, charSequence5, 11, null, this.j1, this.d2 && !tL_messageActionStarGiftOnchainOffer.buyer);
                        this.N = null;
                        this.P = 0;
                        this.Q = null;
                        this.R = 0;
                        this.T = 0;
                    } else {
                        TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction5;
                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(charSequence7);
                        spannableStringBuilder7.append((CharSequence) "\n\n");
                        if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                            spannableStringBuilder7.append((CharSequence) gl.T2(sc6.L0(2131749632)));
                        } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                            spannableStringBuilder7.append((CharSequence) gl.T2(sc6.L0(2131749629)));
                        } else {
                            int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                            if (max == 0) {
                                spannableStringBuilder7.append((CharSequence) gl.T2(sc6.L0(2131749631)));
                            } else {
                                int i6 = max / 60;
                                int i7 = max / 3600;
                                if (i7 > 0) {
                                    i = 0;
                                    G = sc6.G(i7, "ShortHoursAgo", new Object[0]) + " " + sc6.G(i6 % 60, "ShortMinutesAgo", new Object[0]);
                                } else {
                                    i = 0;
                                    G = sc6.G(i6, "ShortMinutesAgo", new Object[0]);
                                }
                                if (G.endsWith(".")) {
                                    G = ks2.n(1, i, G);
                                }
                                Object[] objArr = new Object[1];
                                objArr[i] = G;
                                spannableStringBuilder7.append((CharSequence) gl.T2(sc6.Z(2131749630, objArr)));
                            }
                        }
                        F(null, null, spannableStringBuilder7, false, null, 11, null, this.j1, false);
                        this.N = null;
                        this.P = 0;
                        this.Q = null;
                        this.R = 0;
                        this.T = 0;
                    }
                } else if (i4 == 34) {
                    F(null, null, charSequence7, false, null, 11, null, this.j1, false);
                    this.N = null;
                    this.P = 0;
                    this.Q = null;
                    this.R = 0;
                    this.T = 0;
                } else if (i4 == 35) {
                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) message3.action;
                    SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                    String t = fg3.t(ce7.s1(i3).X1(Long.valueOf(y57Var.A0())));
                    if (tL_messageActionNoForwardsRequest.new_value) {
                        spannableStringBuilder8.append(y57Var.N3() ? sc6.L0(2131745100) : gl.T2(sc6.Z(2131745103, t)));
                    } else {
                        spannableStringBuilder8.append(y57Var.N3() ? sc6.L0(2131745089) : gl.T2(sc6.Z(2131745092, t)));
                    }
                    if (tL_messageActionNoForwardsRequest.new_value) {
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) H(sc6.L0(2131745110)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) H(sc6.L0(2131745109)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) H(sc6.L0(2131745108)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) H(sc6.L0(2131745107)));
                    } else {
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) H(sc6.L0(2131745099)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) H(sc6.L0(2131745098)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) H(sc6.L0(2131745097)));
                        spannableStringBuilder8.append((CharSequence) "\n\n");
                        spannableStringBuilder8.append((CharSequence) H(sc6.L0(2131745096)));
                    }
                    F(null, null, spannableStringBuilder8, false, null, 11, null, this.j1, false);
                    this.N = null;
                    this.P = 0;
                    this.Q = null;
                    this.R = 0;
                    this.T = 0;
                } else if (i4 == 31) {
                    TL_stars.StarGift starGift4 = ((TLRPC.TL_chatThemeUniqueGift) ((TLRPC.TL_messageActionSetChatTheme) message3.action).theme).gift;
                    StringBuilder sb = new StringBuilder();
                    sb.append(starGift4.title);
                    sb.append(" #");
                    String m = uv6.m(starGift4.num, ',', sb);
                    long Z02 = y57Var.Z0();
                    F(null, null, gl.T2(pdc.h(i3).e() == Z02 ? sc6.Z(2131749360, m) : sc6.Z(2131749361, fg3.r(i3, Z02), m)), false, sc6.L0(2131749362), 11, null, this.j1, true);
                    this.N = null;
                    this.P = 0;
                    this.Q = null;
                    this.R = 0;
                    this.T = 0;
                } else if (i4 == 37) {
                    TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message3.action;
                    long n2 = fg3.n(message3.peer_id);
                    boolean U = fd2.U(i3, -n2);
                    boolean z7 = n2 > 0;
                    String r = fg3.r(i3, fg3.n(y57Var.k.from_id));
                    String r2 = fg3.r(i3, -tL_messageActionChangeCommunity.community_id);
                    SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder();
                    spannableStringBuilder9.append((CharSequence) pp2.a(y57Var, r2, r, U, z7));
                    F(null, null, spannableStringBuilder9, false, sc6.L0(2131749362), 11, null, this.j1, true);
                    this.N = null;
                    this.P = 0;
                    this.Q = null;
                    this.R = 0;
                    this.T = 0;
                } else if (i4 == 18) {
                    TLRPC.MessageAction messageAction6 = message3.action;
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = messageAction6 instanceof TLRPC.TL_messageActionGiftPremium ? ((TLRPC.TL_messageActionGiftPremium) messageAction6).message : messageAction6 instanceof TLRPC.TL_messageActionGiftCode ? ((TLRPC.TL_messageActionGiftCode) messageAction6).message : null;
                    if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                        charSequence4 = null;
                    } else {
                        SpannableStringBuilder spannableStringBuilder10 = new SpannableStringBuilder(tL_textWithEntities2.text);
                        textPaint.setTextSize(gl.M(13.0f));
                        y57.a(spannableStringBuilder10, tL_textWithEntities2.entities, false, true, true);
                        charSequence4 = y57.y5(textPaint.getFontMetricsInt(), yv3.m(spannableStringBuilder10, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities2.entities);
                    }
                    if (charSequence4 == null) {
                        charSequence4 = sc6.L0(2131754634);
                    }
                    CharSequence charSequence9 = charSequence4;
                    y57 y57Var3 = this.Q0;
                    CharSequence L04 = sc6.L0((y57Var3 == null || !(y57Var3.k.action instanceof TLRPC.TL_messageActionGiftCode) || Z()) ? 2131754627 : 2131749441);
                    TLRPC.MessageAction messageAction7 = y57Var.k.action;
                    int i8 = messageAction7.months;
                    if (i8 >= 1) {
                        F(sc6.I(i8, "ActionGiftPremiumTitle2"), null, charSequence9, true, L04, 11, null, this.j1, false);
                    } else {
                        F(sc6.I(messageAction7.days, "ActionGiftPremiumTitle2Days"), null, charSequence9, true, L04, 11, null, this.j1, false);
                    }
                } else if (i4 == 21) {
                    TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) message3.action;
                    ce7 s1 = ce7.s1(i3);
                    if (!y57Var.O3()) {
                        j3 = y57Var.A0();
                    }
                    TLRPC.User X13 = s1.X1(Long.valueOf(j3));
                    boolean z8 = tL_messageActionSuggestProfilePhoto.video || !((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty());
                    if (X13.id == pdc.h(i3).n) {
                        TLRPC.User X14 = ce7.s1(i3).X1(Long.valueOf(y57Var.A0()));
                        Z = z8 ? sc6.Z(2131754537, X14.first_name) : sc6.Z(2131754541, X14.first_name);
                    } else {
                        String str3 = X13.first_name;
                        Z = z8 ? sc6.Z(2131754535, str3) : sc6.Z(2131754539, str3);
                    }
                    F(null, null, Z, false, (tL_messageActionSuggestProfilePhoto.video || !((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) ? sc6.L0(2131743183) : sc6.L0(2131743191), 11, null, this.j1, true);
                    this.N = null;
                    this.P = 0;
                    this.Q = null;
                    this.R = 0;
                    this.T = 0;
                } else if (i4 == 22) {
                    TLRPC.User X15 = ce7.s1(i3).X1(Long.valueOf(y57Var.O3() ? 0L : y57Var.A0()));
                    if (y57Var.A0() < 0) {
                        charSequence3 = y57Var.v;
                    } else if (!y57Var.O3() && y57Var.X4() && y57Var.S2()) {
                        charSequence2 = y57Var.v;
                        L0 = sc6.L0(2131746005);
                        z = false;
                        F(null, null, charSequence2, false, L0, 11, null, this.j1, z);
                        this.N = null;
                        this.P = 0;
                        this.Q = null;
                        this.R = 0;
                        this.T = 0;
                    } else if (X15 == null || X15.id != pdc.h(i3).n) {
                        charSequence2 = y57Var.v;
                        L0 = sc6.L0(2131743182);
                        z = true;
                        F(null, null, charSequence2, false, L0, 11, null, this.j1, z);
                        this.N = null;
                        this.P = 0;
                        this.Q = null;
                        this.R = 0;
                        this.T = 0;
                    } else {
                        charSequence3 = y57Var.v;
                    }
                    charSequence2 = charSequence3;
                    L0 = null;
                    z = true;
                    F(null, null, charSequence2, false, L0, 11, null, this.j1, z);
                    this.N = null;
                    this.P = 0;
                    this.Q = null;
                    this.R = 0;
                    this.T = 0;
                } else if (y57Var.y4()) {
                    TLRPC.User X16 = ce7.s1(i3).X1(Long.valueOf(y57Var.k.media.user_id));
                    F(null, null, X16.self ? gl.T2(sc6.Z(2131744084, ce7.s1(i3).X1(Long.valueOf(y57Var.A0())).first_name)) : gl.T2(sc6.Z(2131744260, X16.first_name)), false, sc6.L0(2131744261), 11, null, this.j1, true);
                    this.N = null;
                    this.P = 0;
                    this.Q = null;
                    this.R = 0;
                    this.T = 0;
                }
            }
        }
        int M2 = gl.M(12.0f);
        f79 f79Var = this.F0;
        f79Var.b = M2;
        f79Var.o(this.W - gl.M(24.0f), 1);
    }

    @Override // tq3
    public final void B(boolean z) {
    }

    @Override // ol5
    public final void b(boolean z, boolean z2) {
    }

    @Override // tq3
    public final void i(long j, long j2) {
    }

    @Override // tq3
    public final void l(long j, long j2) {
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        if (!this.t2 || getParent() == null) {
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
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        if (!this.t2 || getParent() == null) {
            return;
        }
        View view2 = (View) getParent();
        if (view2.getParent() != null) {
            view2.invalidate();
            ((View) view2.getParent()).invalidate();
        }
    }

    public fl1(Context context) {
        this(null, context, false);
    }
}
