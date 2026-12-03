// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jk1 extends nqa implements ptb {
    public static jk1 t1;
    public static HashMap u1;
    public final a61 A0;
    public int B0;
    public final u1 C0;
    public TL_stars.StarsAmount D0;
    public final un E0;
    public final un F0;
    public final yj1 G0;
    public final mo2[] H0;
    public final LinearLayout I0;
    public final a61 J0;
    public final ut0 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public final vt0 O0;
    public t31 P0;
    public boolean Q0;
    public int R0;
    public Runnable S0;
    public final yv8 T0;
    public int U0;
    public int V0;
    public int W0;
    public final qfc X0;
    public final FrameLayout Y0;
    public DecimalFormat Z0;
    public final fk1 a1;
    public final boolean b1;
    public final boolean c1;
    public final e25 d1;
    public SpannableStringBuilder e1;
    public final pj1 f1;
    public double g1;
    public double h1;
    public a i1;
    public boolean j1;
    public boolean k1;
    public b7b l1;
    public final p7b m0;
    public b7b m1;
    public final stb n0;
    public b7b n1;
    public final int o0;
    public boolean o1;
    public final long p0;
    public final gk1 p1;
    public TL_stories.TL_premium_boostsStatus q0;
    public final gk1 q1;
    public int r0;
    public final gk1 r1;
    public final SpannableStringBuilder s0;
    public final oj1 s1;
    public final SpannableStringBuilder t0;
    public final SpannableStringBuilder u0;
    public final SpannableStringBuilder v0;
    public final u1 w0;
    public final RelativeSizeSpan x0;
    public final un y0;
    public final un z0;

    public jk1(Activity activity, p7b p7bVar, int i, long j, stb stbVar, e25 e25Var, boolean z, boolean z2) {
        super(activity);
        this.D0 = TL_stars.StarsAmount.ofStars(0L);
        this.H0 = new mo2[1];
        this.L0 = false;
        this.M0 = true;
        this.Q0 = true;
        this.R0 = -1;
        this.j1 = false;
        this.k1 = false;
        this.o1 = false;
        String M0 = pf6.M0(2131748127, null);
        gk1 gk1Var = new gk1();
        gk1Var.a = false;
        gk1Var.b = "TON";
        gk1Var.h = "XTR";
        gk1Var.c = M0;
        this.p1 = gk1Var;
        String M02 = pf6.M0(2131748126, null);
        gk1 gk1Var2 = new gk1();
        gk1Var2.a = false;
        gk1Var2.b = "TON";
        gk1Var2.h = "XTR";
        gk1Var2.c = M02;
        this.q1 = gk1Var2;
        String M03 = pf6.M0(2131748125, null);
        gk1 gk1Var3 = new gk1();
        gk1Var3.a = false;
        gk1Var3.b = "TON";
        gk1Var3.h = "XTR";
        gk1Var3.c = M03;
        this.r1 = gk1Var3;
        this.s1 = new oj1(this, (byte) 7);
        this.d1 = e25Var;
        this.b1 = z;
        this.c1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.Z0 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.Z0.setMaximumFractionDigits(12);
        this.Z0.setGroupingUsed(false);
        this.m0 = p7bVar;
        this.n0 = stbVar;
        this.o0 = i;
        this.p0 = j;
        long j2 = -j;
        TLRPC.Chat M04 = zg7.s1(i).M0(Long.valueOf(j2));
        if (M04 != null) {
            this.r0 = M04.level;
        }
        zg7.s1(i).G0().a(j, new jg2(this, (byte) 15));
        I(false);
        if (z) {
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.dark = xtb.I.o();
            tL_payments_getStarsRevenueStats.ton = true;
            tL_payments_getStarsRevenueStats.peer = zg7.s1(i).j1(j);
            TLRPC.ChatFull N0 = zg7.s1(i).N0(j2);
            if (N0 != null) {
                boolean z3 = N0.restricted_sponsored;
                this.j1 = z3;
                this.k1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new sj1(this, (byte) 1), null, null, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        }
        TLRPC.Chat M05 = zg7.s1(i).M0(Long.valueOf(j2));
        byte b = 3;
        this.s0 = ol.E2(ol.O2(pf6.a0(null, null, 2131748142, 50), -1, 3, new rv0(p7bVar, activity, stbVar, (byte) 21), stbVar), true);
        this.t0 = ol.E2(ol.O2(pf6.M0(zg7.s1(i).l4.c3.f ? 2131748148 : 2131748146, null), -1, 3, new oj1(this, (byte) 0), null), true);
        byte b2 = 1;
        this.u0 = ol.E2(ol.O2(pf6.M0(z2 ? z ? 2131748122 : 2131748124 : 2131748120, null), -1, 3, new pj1(this, z2 ? z ? 2131748121 : 2131748123 : 2131748119, (byte) 0), stbVar), true);
        this.v0 = ol.E2(ol.O2(pf6.M0(ne2.V(M05) ? 2131748115 : 2131748114, null), -1, 0, new oj1(this, b2), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new if9(this, (byte) 16));
        this.T0 = new yv8((byte) 8, activity, this);
        fk1 fk1Var = new fk1(this, activity, i, j, p7bVar.getClassGuid(), new oj1(this, (byte) 2), stbVar);
        this.a1 = fk1Var;
        u1 u1Var = new u1(b, activity, false);
        this.w0 = u1Var;
        u1Var.setOrientation(1);
        int i2 = xtb.d6;
        vub.h(i2, stbVar, u1Var);
        u1Var.setPadding(0, 0, 0, ol.M(17.0f));
        un unVar = new un(activity, false, true, true);
        this.y0 = unVar;
        unVar.setTypeface(ol.o());
        int i3 = xtb.G6;
        vub.U(unVar, i3, stbVar);
        unVar.setTextSize(ol.M(32.0f));
        unVar.setGravity(17);
        this.x0 = new RelativeSizeSpan(0.6770833f);
        u1Var.addView(unVar, tye.t(-1, 38, 49, 22, 15, 22, 0));
        un unVar2 = new un(activity, true, true, true);
        this.z0 = unVar2;
        unVar2.setGravity(17);
        int i4 = xtb.y6;
        vub.U(unVar2, i4, stbVar);
        unVar2.setTextSize(ol.M(14.0f));
        u1Var.addView(unVar2, tye.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        a61 a61Var = new a61(stbVar, activity, true);
        a61Var.setRoundRadius(24);
        this.A0 = a61Var;
        a61Var.setEnabled(zg7.s1(i).l4.c3.f);
        a61Var.i(pf6.M0(2131748094, null), false, true);
        a61Var.setVisibility(8);
        a61Var.setOnClickListener(new rc1((Object) this, (Object) p7bVar, (byte) 3));
        u1Var.addView(a61Var, tye.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var2 = new u1((byte) 4, activity, false);
        this.C0 = u1Var2;
        u1Var2.setOrientation(1);
        vub.h(i2, stbVar, u1Var2);
        u1Var2.setPadding(0, 0, 0, ol.M(17.0f));
        un unVar3 = new un(activity, false, true, true);
        this.E0 = unVar3;
        unVar3.setTypeface(ol.o());
        vub.U(unVar3, i3, stbVar);
        unVar3.setTextSize(ol.M(32.0f));
        unVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        u1Var2.addView(unVar3, tye.t(-1, 38, 49, 22, 15, 22, 0));
        un unVar4 = new un(activity, true, true, true);
        this.F0 = unVar4;
        unVar4.setGravity(17);
        vub.U(unVar4, i4, stbVar);
        unVar4.setTextSize(ol.M(14.0f));
        u1Var2.addView(unVar4, tye.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        byte b3 = 1;
        ut0 ut0Var = new ut0(b3, activity, this);
        this.K0 = ut0Var;
        ut0Var.setVisibility(8);
        ut0Var.setText(pf6.M0(2131752926, null));
        ut0Var.setLeftPadding(ol.M(36.0f));
        vt0 vt0Var = new vt0(activity, b3);
        this.O0 = vt0Var;
        vt0Var.setFocusable(false);
        vub.X(vt0Var, i3, stbVar);
        vt0Var.setCursorSize(ol.M(20.0f));
        vt0Var.setCursorWidth(1.5f);
        vt0Var.setBackground(null);
        vt0Var.setTextSize(1, 18.0f);
        vt0Var.setMaxLines(1);
        int M = ol.M(16.0f);
        vt0Var.setPadding(ol.M(6.0f), M, M, M);
        vt0Var.setInputType(2);
        vt0Var.setTypeface(Typeface.DEFAULT);
        vub.C(vt0Var, xtb.lg, stbVar);
        vub.l(vt0Var, 36, xtb.mg, stbVar);
        vt0Var.setGravity(pf6.a0 ? (byte) 5 : (byte) 3);
        vt0Var.setOnFocusChangeListener(new rt0(this, (byte) 1));
        vt0Var.addTextChangedListener(new xj1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, tye.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(vt0Var, tye.p(-1, -2, 1.0f, es7.D1));
        ut0Var.e(vt0Var);
        ut0Var.addView(linearLayout, tye.e(-1, -2, 48));
        u1Var2.addView(ut0Var, tye.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.I0 = linearLayout2;
        linearLayout2.setOrientation(0);
        yj1 yj1Var = new yj1(stbVar, activity, true);
        yj1Var.setRoundRadius(24);
        this.G0 = yj1Var;
        yj1Var.setEnabled(false);
        yj1Var.i(pf6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        yj1Var.setVisibility(0);
        yj1Var.setOnClickListener(new he((Object) this, i, (Object) p7bVar, (byte) 1));
        a61 a61Var2 = new a61(stbVar, activity, true);
        a61Var2.setRoundRadius(24);
        this.J0 = a61Var2;
        a61Var2.setEnabled(false);
        a61Var2.i(pf6.M0(2131748117, null), false, true);
        a61Var2.setOnClickListener(new qh(this, i, j, activity));
        linearLayout2.addView(yj1Var, tye.p(-1, 48, 1.0f, es7.D1));
        if (ne2.V(M05)) {
            linearLayout2.addView(new Space(activity), tye.p(8, 48, 0.0f, es7.D1));
            linearLayout2.addView(a61Var2, tye.p(-1, 48, 1.0f, es7.D1));
        }
        u1Var2.addView(linearLayout2, tye.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        vt0Var.setOnEditorActionListener(new pf(this, p7bVar, (byte) 1));
        this.f1 = new pj1(this, i, (byte) 2);
        qfc qfcVar = new qfc(p7bVar, new c(this, (byte) 24), new nj1(this), new on0(this, (byte) 22));
        this.X0 = qfcVar;
        eh2 eh2Var = new eh2((Object) this, (byte) 5);
        qfcVar.f3 = eh2Var;
        qfcVar.setLayoutManager(eh2Var);
        qfcVar.setClipToPadding(false);
        qfcVar.y1();
        qfcVar.setCaptureSectionsDecoratorAllowed(true);
        qfcVar.g3.r = false;
        v(qfcVar, new nj1(this));
        y(fk1Var, fk1Var.b, new on0((byte) 21));
        z(fk1Var.d);
        fk1Var.d.setLayoutParams(tye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (e25Var != null) {
            e25Var.b(qfcVar);
        }
        LinearLayout m = wt2.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Y0 = frameLayout;
        vub.h(xtb.a7, stbVar, frameLayout);
        frameLayout.addView(m, tye.e(-2, -2, 17));
        o79 o79Var = new o79(activity);
        o79Var.setAutoRepeat(true);
        o79Var.f(R.raw.statistic_preload, es7.E1, es7.E1, null);
        o79Var.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        int i5 = xtb.Fj;
        vub.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(pf6.M0(2131748520, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = xtb.Gj;
        vub.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(pf6.M0(2131748519, null));
        textView2.setGravity(1);
        m.addView(o79Var, tye.t(es7.E1, es7.E1, 1, 0, 0, 0, 20));
        m.addView(textView, tye.t(-2, -2, 1, 0, 0, 0, 10));
        m.addView(textView2, tye.r(-2, -2, 1));
        addView(frameLayout, tye.e(-1, -1, es7.D1));
    }

    public static ky0 J(stb stbVar, Context context, boolean z) {
        ky0 h = dn9.h(1, stbVar, context, false);
        LinearLayout j = dn9.j(context, 1);
        j.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        o79 o79Var = new o79(context);
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        o79Var.setImageResource(R.drawable.large_monetize);
        o79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ol.M(80.0f);
        int i = xtb.Fi;
        ShapeDrawable K = xtb.K(M, xtb.v0(i, stbVar));
        rub M2 = vub.M(i);
        o79Var.setBackground(K);
        vub.j(o79Var, K, M2, null, stbVar);
        j.addView(o79Var, tye.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        wt2.t(textView, 1, 20.0f);
        int i2 = xtb.G6;
        vub.X(textView, i2, stbVar);
        textView.setText(pf6.M0(z ? 2131753011 : 2131748132, null));
        j.addView(textView, tye.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        j.addView(new b6(context, R.drawable.msg_channel, pf6.M0(z ? 2131753020 : 2131748141, null), pf6.M0(z ? 2131753019 : 2131748140, null), stbVar), tye.t(-1, -2, 49, 8, 0, 8, 16));
        j.addView(new b6(context, R.drawable.menu_feature_split, pf6.M0(z ? 2131753018 : 2131748139, null), pf6.M0(z ? 2131753017 : 2131748138, null), stbVar), tye.t(-1, -2, 49, 8, 0, 8, 16));
        j.addView(new b6(context, R.drawable.menu_feature_withdrawals, pf6.M0(z ? 2131753016 : 2131748137, null), pf6.M0(z ? 2131753015 : 2131748136, null), stbVar), tye.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        vub.h(xtb.d7, stbVar, view);
        j.addView(view, tye.n(1.0f / ol.p, -1, 55, 12, 0, 12, 0));
        nm nmVar = new nm(context);
        nmVar.setGravity(17);
        nmVar.setTextSize(1, 20.0f);
        nmVar.setTypeface(ol.o());
        vub.X(nmVar, i2, stbVar);
        SpannableString spannableString = new SpannableString("💎");
        mo2 mo2Var = new mo2(R.drawable.mini_gram_72, 0);
        mo2Var.d = false;
        mo2Var.I = 0.9f;
        mo2Var.J = 0.9f;
        mo2Var.b(nmVar.getPaint().getFontMetricsInt());
        mo2Var.H = 0.9f;
        spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
        nmVar.setText(ol.H2(pf6.M0(z ? 2131753012 : 2131748133, null), spannableString, "💎"));
        j.addView(nmVar, tye.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        na6 na6Var = new na6(context, stbVar);
        na6Var.setGravity(17);
        na6Var.setTextSize(1, 14.0f);
        vub.X(na6Var, i2, stbVar);
        vub.G(na6Var, xtb.Xc, stbVar);
        na6Var.setText(ol.Y3(ol.T2(pf6.M0(z ? 2131753013 : 2131748134, null)), new xgc((byte) 8, context, z)));
        j.addView(na6Var, tye.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        a61 i3 = utb.i(24, stbVar, context, true);
        i3.i(pf6.M0(2131749294, null), false, true);
        i3.setOnClickListener(new yg(h, (byte) 2));
        j.addView(i3, tye.t(-1, 48, 55, 10, 25, 10, 14));
        h.N = j;
        return h;
    }

    public static SpannableStringBuilder L(CharSequence charSequence, TextPaint textPaint, float f, float f2, boolean z) {
        if (u1 == null) {
            u1 = new HashMap();
        }
        int i = ((textPaint.getFontMetricsInt().bottom * (z ? 1 : -1)) * ((int) (f * 100.0f))) - ((int) (100.0f * f2));
        SpannableString spannableString = (SpannableString) u1.get(Integer.valueOf(i));
        if (spannableString == null) {
            spannableString = new SpannableString("T");
            if (z) {
                mo2 mo2Var = new mo2(R.drawable.mini_gram_72, 0);
                mo2Var.d = false;
                mo2Var.I = f;
                mo2Var.J = f;
                mo2Var.a(xtb.o6);
                mo2Var.b(textPaint.getFontMetricsInt());
                mo2Var.H = 0.9f;
                spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
            } else {
                mo2 mo2Var2 = new mo2(R.drawable.mini_gram_16, 0);
                mo2Var2.d = false;
                mo2Var2.I = f;
                mo2Var2.J = f;
                mo2Var2.s = f2;
                mo2Var2.H = 0.95f;
                spannableString.setSpan(mo2Var2, 0, spannableString.length(), 33);
            }
            u1.put(Integer.valueOf(i), spannableString);
        }
        return ol.J2(charSequence, spannableString, "TON");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, stb stbVar) {
        long j2;
        String M0;
        long j3;
        long j4;
        long j5;
        char c;
        boolean z;
        boolean z2;
        String r;
        TLRPC.User user;
        ky0 h = dn9.h(1, stbVar, context, false);
        LinearLayout j6 = dn9.j(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = pf6.M0(2131748104, null);
            j2 = 0;
            j3 = tL_broadcastRevenueTransactionWithdrawal.date;
            j4 = tL_broadcastRevenueTransactionWithdrawal.amount;
            boolean z4 = tL_broadcastRevenueTransactionWithdrawal.pending;
            z2 = tL_broadcastRevenueTransactionWithdrawal.failed;
            z = z4;
            j5 = 0;
            c = 65535;
        } else {
            j2 = 0;
            if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
                TL_stats.TL_broadcastRevenueTransactionProceeds tL_broadcastRevenueTransactionProceeds = (TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction;
                M0 = pf6.M0(2131748106, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else {
                if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund)) {
                    return;
                }
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = pf6.M0(2131748105, null);
                j3 = tL_broadcastRevenueTransactionRefund.from_date;
                j4 = tL_broadcastRevenueTransactionRefund.amount;
                j5 = 0;
            }
            c = 1;
            z = false;
            z2 = false;
        }
        long j7 = j4;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setMaximumFractionDigits(12);
        decimalFormat.setGroupingUsed(false);
        TextView textView = new TextView(context);
        textView.setGravity(17);
        op8.v(textView, 1, 18.0f);
        vub.X(textView, c < 0 ? xtb.q7 : xtb.l8, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) (c < 0 ? "-" : "+"));
        long j8 = j3;
        spannableStringBuilder.append((CharSequence) decimalFormat.format(Math.round((Math.abs(j7) / 1.0E9d) * 100000.0d) / 100000.0d));
        spannableStringBuilder.append((CharSequence) " TON");
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.3333334f), 0, indexOf, 33);
        }
        textView.setText(spannableStringBuilder);
        j6.addView(textView, tye.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        vub.X(textView2, xtb.y6, stbVar);
        if (z) {
            textView2.setText(pf6.M0(2131748101, null));
        } else if (j8 == j2) {
            textView2.setText(pf6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(pf6.Q(j8));
        } else {
            textView2.setText(pf6.Q(j8) + " - " + pf6.Q(j5));
        }
        byte b = 3;
        if (z2) {
            vub.X(textView2, xtb.q7, stbVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", pf6.M0(2131748102, null)));
        }
        j6.addView(textView2, tye.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        op8.v(textView3, 1, 14.0f);
        vub.X(textView3, xtb.G6, stbVar);
        textView3.setText(M0);
        j6.addView(textView3, tye.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = ol.M(28.0f);
            int M2 = ol.M(28.0f);
            int i2 = xtb.Ti;
            ShapeDrawable c0 = xtb.c0(M, M2, xtb.v0(i2, stbVar));
            rub M3 = vub.M(i2);
            frameLayout.setBackground(c0);
            vub.j(frameLayout, c0, M3, null, stbVar);
            if (j < j2) {
                TLRPC.Chat M02 = zg7.s1(i).M0(Long.valueOf(-j));
                if (M02 == 0) {
                    r = "";
                    user = M02;
                } else {
                    r = M02.title;
                    user = M02;
                }
            } else {
                TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(j));
                r = mhc.r(X1);
                user = X1;
            }
            af0 af0Var = new af0(context);
            af0Var.setRoundRadius(ol.M(28.0f));
            oc0 oc0Var = new oc0((stb) null);
            oc0Var.k(user);
            af0Var.g(user, oc0Var);
            frameLayout.addView(af0Var, tye.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            vub.X(textView4, xtb.j5, stbVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, tye.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            j6.addView(frameLayout, tye.t(-2, 28, 1, 42, 10, 42, 0));
        }
        a61 i3 = utb.i(24, stbVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                i3.i(pf6.M0(2131748103, null), false, true);
                i3.setOnClickListener(new rc1((Object) context, (Object) tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                j6.addView(i3, tye.t(-1, 48, 55, 18, 30, 18, 14));
                h.N = j6;
                h.show();
            }
        }
        i3.i(pf6.M0(2131747545, null), false, true);
        i3.setOnClickListener(new yg(h, b));
        j6.addView(i3, tye.t(-1, 48, 55, 18, 30, 18, 14));
        h.N = j6;
        h.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        FrameLayout frameLayout;
        pl1 pl1Var;
        ArrayList arrayList;
        boolean z = this.n1 == null;
        this.h1 = tL_payments_starsRevenueStats.usd_rate;
        b7b g0 = p7b.g0(tL_payments_starsRevenueStats.revenue_graph, pf6.M0(2131748143, null), 2, false);
        this.n1 = g0;
        if (g0 != null && (pl1Var = g0.d) != null && (arrayList = pl1Var.d) != null && !arrayList.isEmpty() && this.n1.d.d.get(0) != null) {
            ((ol1) this.n1.d.d.get(0)).g = xtb.bk;
            this.n1.d.h = (float) ((1.0d / this.h1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.b1 && (frameLayout = this.Y0) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(j63.h).withEndAction(new oj1(this, (byte) 6)).start();
        }
        qfc qfcVar = this.X0;
        if (qfcVar != null) {
            qfcVar.g3.O(!z);
            if (z) {
                qfcVar.z0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.b1 && this.o1 && zg7.e1().getBoolean("monetizationadshint", true)) {
            this.m0.showDialog(J(this.n0, getContext(), false));
            zg7.e1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        p7b p7bVar = this.m0;
        if (p7bVar != null) {
            Activity parentActivity = p7bVar.getParentActivity();
            int i = this.o0;
            TLRPC.User f = ygc.h(i).f();
            if (parentActivity == null || f == null) {
                return;
            }
            long j = this.p0;
            if (z) {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = zg7.s1(i).j1(j);
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = tL_inputCheckPasswordSRP;
                if (tL_inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                tL_payments_getStarsRevenueWithdrawalUrl.amount = this.N0;
            } else {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = zg7.s1(i).j1(j);
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                if (tL_inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new tj1((Object) this, (Object) twoStepVerificationActivity, (Object) parentActivity, z, (byte) 0));
        }
    }

    public final boolean H(float f, float f2) {
        return this.Y0.getVisibility() != 0 && c() && f >= 0.0f && f < ((float) getWidth()) && f2 >= getTabsTop() && f2 < ((float) getHeight());
    }

    public final void I(boolean z) {
        if (this.c1) {
            int i = this.o0;
            iu0 g = iu0.g(i);
            long j = this.p0;
            TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
            if (h != null) {
                ol.d3(new x31(this, h, (byte) 29));
                return;
            }
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.peer = zg7.s1(i).j1(j);
            tL_payments_getStarsRevenueStats.dark = xtb.I.o();
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new sj1(this, (byte) 2));
        }
    }

    public final void K() {
        fk1 fk1Var = this.a1;
        oj1 oj1Var = fk1Var.f;
        boolean[] zArr = fk1Var.w;
        boolean a = fk1Var.a();
        for (int i = 0; i < 2; i++) {
            if (zArr[i]) {
                return;
            }
            if (i == 1) {
                fk1Var.n.clear();
                fk1Var.h = "";
            } else {
                fk1Var.r.clear();
                fk1Var.s = "";
            }
            zArr[i] = false;
            fk1Var.c(i);
        }
        if (fk1Var.a() == a || oj1Var == null) {
            return;
        }
        fk1Var.e();
        oj1Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        gk1 gk1Var;
        int i;
        int i2;
        lfc lfcVar;
        gk1 gk1Var2;
        int i3;
        jk1 jk1Var = this;
        gk1 gk1Var3 = jk1Var.r1;
        gk1 gk1Var4 = jk1Var.q1;
        un unVar = jk1Var.z0;
        RelativeSizeSpan relativeSizeSpan = jk1Var.x0;
        un unVar2 = jk1Var.y0;
        gk1 gk1Var5 = jk1Var.p1;
        if (z) {
            gk1Var5.a = true;
            long j = tL_starsRevenueStatus.available_balance.amount;
            gk1Var5.d = j;
            double d = j / 1.0E9d;
            long j2 = (long) (jk1Var.g1 * d * 100.0d);
            gk1Var5.e = j2;
            if (jk1Var.Z0 == null) {
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                decimalFormatSymbols.setDecimalSeparator('.');
                gk1Var2 = gk1Var3;
                DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                jk1Var.Z0 = decimalFormat;
                decimalFormat.setMinimumFractionDigits(2);
                i3 = 6;
                jk1Var.Z0.setMaximumFractionDigits(6);
                jk1Var.Z0.setGroupingUsed(false);
            } else {
                gk1Var2 = gk1Var3;
                i3 = 6;
            }
            DecimalFormat decimalFormat2 = jk1Var.Z0;
            if (d > 1.5d) {
                i3 = 2;
            }
            decimalFormat2.setMaximumFractionDigits(i3);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + jk1Var.Z0.format(d), unVar2.getPaint(), 0.9f, 0.0f, true));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
            }
            unVar2.setText(spannableStringBuilder);
            unVar.setText("≈" + aj0.h().e(j2, "USD"));
            gk1Var5.f = "USD";
            gk1Var4.a = true;
            long j3 = tL_starsRevenueStatus.current_balance.amount;
            gk1Var4.d = j3;
            jk1Var = this;
            double d2 = jk1Var.g1;
            gk1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
            gk1Var4.f = "USD";
            gk1 gk1Var6 = gk1Var2;
            gk1Var6.a = true;
            long j4 = tL_starsRevenueStatus.overall_revenue.amount;
            gk1Var6.d = j4;
            gk1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
            gk1Var6.f = "USD";
            jk1Var.o1 = true;
            jk1Var.A0.setVisibility((tL_starsRevenueStatus.available_balance.amount <= 0 || !tL_starsRevenueStatus.withdrawal_enabled) ? 8 : 0);
        } else {
            double d3 = jk1Var.h1;
            if (d3 == 0.0d) {
                return;
            }
            gk1Var5.g = true;
            TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
            gk1Var5.i = starsAmount;
            gk1Var5.j = (long) (starsAmount.amount * d3 * 100.0d);
            int i4 = tL_starsRevenueStatus.next_withdrawal_at;
            yj1 yj1Var = jk1Var.G0;
            if (unVar2 == null || unVar == null) {
                gk1Var = gk1Var3;
                i = 0;
            } else {
                gk1Var = gk1Var3;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(f5b.b1(false, TextUtils.concat("XTR ", f5b.H0(starsAmount, 0.8f, ' ')), 1.0f, null));
                int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf2 >= 0) {
                    spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                }
                jk1Var.D0 = starsAmount;
                jk1Var.E0.setText(spannableStringBuilder2);
                jk1Var.F0.setText("≈" + aj0.h().e((long) (jk1Var.h1 * starsAmount.amount * 100.0d), "USD"));
                jk1Var.K0.setVisibility(starsAmount.amount > 0 ? 0 : 8);
                if (jk1Var.M0) {
                    jk1Var.L0 = true;
                    long j5 = starsAmount.amount;
                    jk1Var.N0 = j5;
                    String l = Long.toString(j5);
                    vt0 vt0Var = jk1Var.O0;
                    vt0Var.setText(l);
                    vt0Var.setSelection(vt0Var.getText().length());
                    i = 0;
                    jk1Var.L0 = false;
                    yj1Var.setEnabled(jk1Var.N0 > 0);
                } else {
                    i = 0;
                }
                a61 a61Var = jk1Var.J0;
                if (a61Var != null) {
                    a61Var.setEnabled(starsAmount.amount > 0 ? 1 : i);
                }
                jk1Var.B0 = i4;
                pj1 pj1Var = jk1Var.f1;
                ol.r(pj1Var);
                pj1Var.run();
            }
            gk1Var5.f = "USD";
            gk1Var4.g = true;
            TL_stars.StarsAmount starsAmount2 = tL_starsRevenueStatus.current_balance;
            gk1Var4.i = starsAmount2;
            double d4 = starsAmount2.amount;
            double d5 = jk1Var.h1;
            gk1Var4.j = (long) (d4 * d5 * 100.0d);
            gk1Var4.f = "USD";
            gk1 gk1Var7 = gk1Var;
            gk1Var7.g = true;
            gk1Var7.i = tL_starsRevenueStatus.overall_revenue;
            gk1Var7.j = (long) (r4.amount * d5 * 100.0d);
            gk1Var7.f = "USD";
            jk1Var.o1 = true;
            LinearLayout linearLayout = jk1Var.I0;
            if (linearLayout != null) {
                linearLayout.setVisibility(tL_starsRevenueStatus.withdrawal_enabled ? i : 8);
            }
            if (yj1Var != null) {
                if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                    boolean z2 = d21.a;
                    i2 = 8;
                } else {
                    i2 = i;
                }
                yj1Var.setVisibility(i2);
            }
        }
        qfc qfcVar = jk1Var.X0;
        if (qfcVar == null || (lfcVar = qfcVar.g3) == null) {
            return;
        }
        lfcVar.O(true);
    }

    public View getTransactionTabs() {
        return this.a1.d;
    }

    @Override // nqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        t1 = this;
        super.onAttachedToWindow();
        F();
    }

    @Override // nqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        t1 = null;
        super.onDetachedFromWindow();
        a aVar = this.i1;
        if (aVar != null) {
            aVar.setCastShadows(true);
        }
    }

    public void setActionBar(a aVar) {
        this.i1 = aVar;
    }

    public void setTabsPinnedChangedListener(Runnable runnable) {
        this.S0 = runnable;
    }

    @Override // ptb
    public final void updateColors() {
        try {
            vt0 vt0Var = this.O0;
            if (vt0Var != null) {
                vt0Var.setHandlesColor(xtb.v0(xtb.mg, this.n0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
