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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kk1 extends nqa implements ptb {
    public static kk1 t1;
    public static HashMap u1;
    public final b61 A0;
    public int B0;
    public final u1 C0;
    public TL_stars.StarsAmount D0;
    public final vn E0;
    public final vn F0;
    public final zj1 G0;
    public final no2[] H0;
    public final LinearLayout I0;
    public final b61 J0;
    public final vt0 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public final wt0 O0;
    public u31 P0;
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
    public final gk1 a1;
    public final boolean b1;
    public final boolean c1;
    public final f25 d1;
    public SpannableStringBuilder e1;
    public final qj1 f1;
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
    public final hk1 p1;
    public TL_stories.TL_premium_boostsStatus q0;
    public final hk1 q1;
    public int r0;
    public final hk1 r1;
    public final SpannableStringBuilder s0;
    public final pj1 s1;
    public final SpannableStringBuilder t0;
    public final SpannableStringBuilder u0;
    public final SpannableStringBuilder v0;
    public final u1 w0;
    public final RelativeSizeSpan x0;
    public final vn y0;
    public final vn z0;

    public kk1(Activity activity, p7b p7bVar, int i, long j, stb stbVar, f25 f25Var, boolean z, boolean z2) {
        super(activity);
        this.D0 = TL_stars.StarsAmount.ofStars(0L);
        this.H0 = new no2[1];
        this.L0 = false;
        this.M0 = true;
        this.Q0 = true;
        this.R0 = -1;
        this.j1 = false;
        this.k1 = false;
        this.o1 = false;
        String M0 = qf6.M0(2131748127, null);
        hk1 hk1Var = new hk1();
        hk1Var.a = false;
        hk1Var.b = "TON";
        hk1Var.h = "XTR";
        hk1Var.c = M0;
        this.p1 = hk1Var;
        String M02 = qf6.M0(2131748126, null);
        hk1 hk1Var2 = new hk1();
        hk1Var2.a = false;
        hk1Var2.b = "TON";
        hk1Var2.h = "XTR";
        hk1Var2.c = M02;
        this.q1 = hk1Var2;
        String M03 = qf6.M0(2131748125, null);
        hk1 hk1Var3 = new hk1();
        hk1Var3.a = false;
        hk1Var3.b = "TON";
        hk1Var3.h = "XTR";
        hk1Var3.c = M03;
        this.r1 = hk1Var3;
        this.s1 = new pj1(this, (byte) 7);
        this.d1 = f25Var;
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
        TLRPC.Chat M04 = ah7.s1(i).M0(Long.valueOf(j2));
        if (M04 != null) {
            this.r0 = M04.level;
        }
        ah7.s1(i).G0().a(j, new kg2(this, (byte) 15));
        I(false);
        if (z) {
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.dark = wtb.I.o();
            tL_payments_getStarsRevenueStats.ton = true;
            tL_payments_getStarsRevenueStats.peer = ah7.s1(i).j1(j);
            TLRPC.ChatFull N0 = ah7.s1(i).N0(j2);
            if (N0 != null) {
                boolean z3 = N0.restricted_sponsored;
                this.j1 = z3;
                this.k1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new tj1(this, (byte) 1), null, null, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        }
        TLRPC.Chat M05 = ah7.s1(i).M0(Long.valueOf(j2));
        byte b = 3;
        this.s0 = pl.F2(pl.P2(qf6.a0(null, null, 2131748142, 50), -1, 3, new sv0(p7bVar, activity, stbVar, (byte) 21), stbVar), true);
        this.t0 = pl.F2(pl.P2(qf6.M0(ah7.s1(i).n4.d3.f ? 2131748148 : 2131748146, null), -1, 3, new pj1(this, (byte) 0), null), true);
        byte b2 = 1;
        this.u0 = pl.F2(pl.P2(qf6.M0(z2 ? z ? 2131748122 : 2131748124 : 2131748120, null), -1, 3, new qj1(this, z2 ? z ? 2131748121 : 2131748123 : 2131748119, (byte) 0), stbVar), true);
        this.v0 = pl.F2(pl.P2(qf6.M0(oe2.V(M05) ? 2131748115 : 2131748114, null), -1, 0, new pj1(this, b2), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new if9(this, (byte) 16));
        this.T0 = new yv8((byte) 8, activity, this);
        gk1 gk1Var = new gk1(this, activity, i, j, p7bVar.getClassGuid(), new pj1(this, (byte) 2), stbVar);
        this.a1 = gk1Var;
        u1 u1Var = new u1(b, activity, false);
        this.w0 = u1Var;
        u1Var.setOrientation(1);
        int i2 = wtb.d6;
        uub.h(i2, stbVar, u1Var);
        u1Var.setPadding(0, 0, 0, pl.M(17.0f));
        vn vnVar = new vn(activity, false, true, true);
        this.y0 = vnVar;
        vnVar.setTypeface(pl.o());
        int i3 = wtb.G6;
        uub.U(vnVar, i3, stbVar);
        vnVar.setTextSize(pl.M(32.0f));
        vnVar.setGravity(17);
        this.x0 = new RelativeSizeSpan(0.6770833f);
        u1Var.addView(vnVar, sye.t(-1, 38, 49, 22, 15, 22, 0));
        vn vnVar2 = new vn(activity, true, true, true);
        this.z0 = vnVar2;
        vnVar2.setGravity(17);
        int i4 = wtb.y6;
        uub.U(vnVar2, i4, stbVar);
        vnVar2.setTextSize(pl.M(14.0f));
        u1Var.addView(vnVar2, sye.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        b61 b61Var = new b61(stbVar, activity, true);
        b61Var.setRoundRadius(24);
        this.A0 = b61Var;
        b61Var.setEnabled(ah7.s1(i).n4.d3.f);
        b61Var.i(qf6.M0(2131748094, null), false, true);
        b61Var.setVisibility(8);
        b61Var.setOnClickListener(new sc1((Object) this, (Object) p7bVar, (byte) 3));
        u1Var.addView(b61Var, sye.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var2 = new u1((byte) 4, activity, false);
        this.C0 = u1Var2;
        u1Var2.setOrientation(1);
        uub.h(i2, stbVar, u1Var2);
        u1Var2.setPadding(0, 0, 0, pl.M(17.0f));
        vn vnVar3 = new vn(activity, false, true, true);
        this.E0 = vnVar3;
        vnVar3.setTypeface(pl.o());
        uub.U(vnVar3, i3, stbVar);
        vnVar3.setTextSize(pl.M(32.0f));
        vnVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        u1Var2.addView(vnVar3, sye.t(-1, 38, 49, 22, 15, 22, 0));
        vn vnVar4 = new vn(activity, true, true, true);
        this.F0 = vnVar4;
        vnVar4.setGravity(17);
        uub.U(vnVar4, i4, stbVar);
        vnVar4.setTextSize(pl.M(14.0f));
        u1Var2.addView(vnVar4, sye.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        byte b3 = 1;
        vt0 vt0Var = new vt0(b3, activity, this);
        this.K0 = vt0Var;
        vt0Var.setVisibility(8);
        vt0Var.setText(qf6.M0(2131752926, null));
        vt0Var.setLeftPadding(pl.M(36.0f));
        wt0 wt0Var = new wt0(activity, b3);
        this.O0 = wt0Var;
        wt0Var.setFocusable(false);
        uub.X(wt0Var, i3, stbVar);
        wt0Var.setCursorSize(pl.M(20.0f));
        wt0Var.setCursorWidth(1.5f);
        wt0Var.setBackground(null);
        wt0Var.setTextSize(1, 18.0f);
        wt0Var.setMaxLines(1);
        int M = pl.M(16.0f);
        wt0Var.setPadding(pl.M(6.0f), M, M, M);
        wt0Var.setInputType(2);
        wt0Var.setTypeface(Typeface.DEFAULT);
        uub.C(wt0Var, wtb.lg, stbVar);
        uub.l(wt0Var, 36, wtb.mg, stbVar);
        wt0Var.setGravity(qf6.a0 ? (byte) 5 : (byte) 3);
        wt0Var.setOnFocusChangeListener(new st0(this, (byte) 1));
        wt0Var.addTextChangedListener(new yj1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, sye.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(wt0Var, sye.p(-1, -2, 1.0f, es7.D1));
        vt0Var.e(wt0Var);
        vt0Var.addView(linearLayout, sye.e(-1, -2, 48));
        u1Var2.addView(vt0Var, sye.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.I0 = linearLayout2;
        linearLayout2.setOrientation(0);
        zj1 zj1Var = new zj1(stbVar, activity, true);
        zj1Var.setRoundRadius(24);
        this.G0 = zj1Var;
        zj1Var.setEnabled(false);
        zj1Var.i(qf6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        zj1Var.setVisibility(0);
        zj1Var.setOnClickListener(new ie((Object) this, i, (Object) p7bVar, (byte) 1));
        b61 b61Var2 = new b61(stbVar, activity, true);
        b61Var2.setRoundRadius(24);
        this.J0 = b61Var2;
        b61Var2.setEnabled(false);
        b61Var2.i(qf6.M0(2131748117, null), false, true);
        b61Var2.setOnClickListener(new rh(this, i, j, activity));
        linearLayout2.addView(zj1Var, sye.p(-1, 48, 1.0f, es7.D1));
        if (oe2.V(M05)) {
            linearLayout2.addView(new Space(activity), sye.p(8, 48, 0.0f, es7.D1));
            linearLayout2.addView(b61Var2, sye.p(-1, 48, 1.0f, es7.D1));
        }
        u1Var2.addView(linearLayout2, sye.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        wt0Var.setOnEditorActionListener(new qf(this, p7bVar, (byte) 1));
        this.f1 = new qj1(this, i, (byte) 2);
        qfc qfcVar = new qfc(p7bVar, new c(this, (byte) 24), new oj1(this), new pn0(this, (byte) 22));
        this.X0 = qfcVar;
        fh2 fh2Var = new fh2((Object) this, (byte) 5);
        qfcVar.f3 = fh2Var;
        qfcVar.setLayoutManager(fh2Var);
        qfcVar.setClipToPadding(false);
        qfcVar.y1();
        qfcVar.setCaptureSectionsDecoratorAllowed(true);
        qfcVar.g3.r = false;
        v(qfcVar, new oj1(this));
        y(gk1Var, gk1Var.b, new pn0((byte) 21));
        z(gk1Var.d);
        gk1Var.d.setLayoutParams(sye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (f25Var != null) {
            f25Var.b(qfcVar);
        }
        LinearLayout l = zt2.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Y0 = frameLayout;
        uub.h(wtb.a7, stbVar, frameLayout);
        frameLayout.addView(l, sye.e(-2, -2, 17));
        o79 o79Var = new o79(activity);
        o79Var.setAutoRepeat(true);
        o79Var.f(R.raw.statistic_preload, es7.E1, es7.E1, null);
        o79Var.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        int i5 = wtb.Fj;
        uub.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(qf6.M0(2131748520, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = wtb.Gj;
        uub.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(qf6.M0(2131748519, null));
        textView2.setGravity(1);
        l.addView(o79Var, sye.t(es7.E1, es7.E1, 1, 0, 0, 0, 20));
        l.addView(textView, sye.t(-2, -2, 1, 0, 0, 0, 10));
        l.addView(textView2, sye.r(-2, -2, 1));
        addView(frameLayout, sye.e(-1, -1, es7.D1));
    }

    public static ly0 J(stb stbVar, Context context, boolean z) {
        ly0 g = ep9.g(1, stbVar, context, false);
        LinearLayout i = ep9.i(context, 1);
        i.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        o79 o79Var = new o79(context);
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        o79Var.setImageResource(R.drawable.large_monetize);
        o79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pl.M(80.0f);
        int i2 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i2, stbVar));
        qub M2 = uub.M(i2);
        o79Var.setBackground(K);
        uub.j(o79Var, K, M2, null, stbVar);
        i.addView(o79Var, sye.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        zt2.s(textView, 1, 20.0f);
        int i3 = wtb.G6;
        uub.X(textView, i3, stbVar);
        textView.setText(qf6.M0(z ? 2131753011 : 2131748132, null));
        i.addView(textView, sye.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        i.addView(new b6(context, R.drawable.msg_channel, qf6.M0(z ? 2131753020 : 2131748141, null), qf6.M0(z ? 2131753019 : 2131748140, null), stbVar), sye.t(-1, -2, 49, 8, 0, 8, 16));
        i.addView(new b6(context, R.drawable.menu_feature_split, qf6.M0(z ? 2131753018 : 2131748139, null), qf6.M0(z ? 2131753017 : 2131748138, null), stbVar), sye.t(-1, -2, 49, 8, 0, 8, 16));
        i.addView(new b6(context, R.drawable.menu_feature_withdrawals, qf6.M0(z ? 2131753016 : 2131748137, null), qf6.M0(z ? 2131753015 : 2131748136, null), stbVar), sye.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        uub.h(wtb.d7, stbVar, view);
        i.addView(view, sye.n(1.0f / pl.p, -1, 55, 12, 0, 12, 0));
        om omVar = new om(context);
        omVar.setGravity(17);
        omVar.setTextSize(1, 20.0f);
        omVar.setTypeface(pl.o());
        uub.X(omVar, i3, stbVar);
        SpannableString spannableString = new SpannableString("💎");
        no2 no2Var = new no2(R.drawable.mini_gram_72, 0);
        no2Var.d = false;
        no2Var.I = 0.9f;
        no2Var.J = 0.9f;
        no2Var.b(omVar.getPaint().getFontMetricsInt());
        no2Var.H = 0.9f;
        spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
        omVar.setText(pl.I2(qf6.M0(z ? 2131753012 : 2131748133, null), spannableString, "💎"));
        i.addView(omVar, sye.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        oa6 oa6Var = new oa6(context, stbVar);
        oa6Var.setGravity(17);
        oa6Var.setTextSize(1, 14.0f);
        uub.X(oa6Var, i3, stbVar);
        uub.G(oa6Var, wtb.Xc, stbVar);
        oa6Var.setText(pl.Z3(pl.U2(qf6.M0(z ? 2131753013 : 2131748134, null)), new xgc((byte) 8, context, z)));
        i.addView(oa6Var, sye.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        b61 i4 = zzb.i(24, stbVar, context, true);
        i4.i(qf6.M0(2131749294, null), false, true);
        i4.setOnClickListener(new zg(g, (byte) 2));
        i.addView(i4, sye.t(-1, 48, 55, 10, 25, 10, 14));
        g.N = i;
        return g;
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
                no2 no2Var = new no2(R.drawable.mini_gram_72, 0);
                no2Var.d = false;
                no2Var.I = f;
                no2Var.J = f;
                no2Var.a(wtb.o6);
                no2Var.b(textPaint.getFontMetricsInt());
                no2Var.H = 0.9f;
                spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
            } else {
                no2 no2Var2 = new no2(R.drawable.mini_gram_16, 0);
                no2Var2.d = false;
                no2Var2.I = f;
                no2Var2.J = f;
                no2Var2.s = f2;
                no2Var2.H = 0.95f;
                spannableString.setSpan(no2Var2, 0, spannableString.length(), 33);
            }
            u1.put(Integer.valueOf(i), spannableString);
        }
        return pl.K2(charSequence, spannableString, "TON");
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
        ly0 g = ep9.g(1, stbVar, context, false);
        LinearLayout i2 = ep9.i(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = qf6.M0(2131748104, null);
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
                M0 = qf6.M0(2131748106, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else {
                if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund)) {
                    return;
                }
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = qf6.M0(2131748105, null);
                j3 = tL_broadcastRevenueTransactionRefund.from_date;
                j4 = tL_broadcastRevenueTransactionRefund.amount;
                j5 = 0;
            }
            c = 1;
            z = false;
            z2 = false;
        }
        long j6 = j4;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setMaximumFractionDigits(12);
        decimalFormat.setGroupingUsed(false);
        TextView textView = new TextView(context);
        textView.setGravity(17);
        op8.v(textView, 1, 18.0f);
        uub.X(textView, c < 0 ? wtb.q7 : wtb.l8, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) (c < 0 ? "-" : "+"));
        long j7 = j3;
        spannableStringBuilder.append((CharSequence) decimalFormat.format(Math.round((Math.abs(j6) / 1.0E9d) * 100000.0d) / 100000.0d));
        spannableStringBuilder.append((CharSequence) " TON");
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.3333334f), 0, indexOf, 33);
        }
        textView.setText(spannableStringBuilder);
        i2.addView(textView, sye.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        uub.X(textView2, wtb.y6, stbVar);
        if (z) {
            textView2.setText(qf6.M0(2131748101, null));
        } else if (j7 == j2) {
            textView2.setText(qf6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(qf6.Q(j7));
        } else {
            textView2.setText(qf6.Q(j7) + " - " + qf6.Q(j5));
        }
        byte b = 3;
        if (z2) {
            uub.X(textView2, wtb.q7, stbVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", qf6.M0(2131748102, null)));
        }
        i2.addView(textView2, sye.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        op8.v(textView3, 1, 14.0f);
        uub.X(textView3, wtb.G6, stbVar);
        textView3.setText(M0);
        i2.addView(textView3, sye.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = pl.M(28.0f);
            int M2 = pl.M(28.0f);
            int i3 = wtb.Ti;
            ShapeDrawable c0 = wtb.c0(M, M2, wtb.v0(i3, stbVar));
            qub M3 = uub.M(i3);
            frameLayout.setBackground(c0);
            uub.j(frameLayout, c0, M3, null, stbVar);
            if (j < j2) {
                TLRPC.Chat M02 = ah7.s1(i).M0(Long.valueOf(-j));
                if (M02 == 0) {
                    r = "";
                    user = M02;
                } else {
                    r = M02.title;
                    user = M02;
                }
            } else {
                TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(j));
                r = mhc.r(X1);
                user = X1;
            }
            bf0 bf0Var = new bf0(context);
            bf0Var.setRoundRadius(pl.M(28.0f));
            pc0 pc0Var = new pc0((stb) null);
            pc0Var.k(user);
            bf0Var.g(user, pc0Var);
            frameLayout.addView(bf0Var, sye.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            uub.X(textView4, wtb.j5, stbVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, sye.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            i2.addView(frameLayout, sye.t(-2, 28, 1, 42, 10, 42, 0));
        }
        b61 i4 = zzb.i(24, stbVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                i4.i(qf6.M0(2131748103, null), false, true);
                i4.setOnClickListener(new sc1((Object) context, (Object) tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                i2.addView(i4, sye.t(-1, 48, 55, 18, 30, 18, 14));
                g.N = i2;
                g.show();
            }
        }
        i4.i(qf6.M0(2131747545, null), false, true);
        i4.setOnClickListener(new zg(g, b));
        i2.addView(i4, sye.t(-1, 48, 55, 18, 30, 18, 14));
        g.N = i2;
        g.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        FrameLayout frameLayout;
        ql1 ql1Var;
        ArrayList arrayList;
        boolean z = this.n1 == null;
        this.h1 = tL_payments_starsRevenueStats.usd_rate;
        b7b g0 = p7b.g0(tL_payments_starsRevenueStats.revenue_graph, qf6.M0(2131748143, null), 2, false);
        this.n1 = g0;
        if (g0 != null && (ql1Var = g0.d) != null && (arrayList = ql1Var.d) != null && !arrayList.isEmpty() && this.n1.d.d.get(0) != null) {
            ((pl1) this.n1.d.d.get(0)).g = wtb.bk;
            this.n1.d.h = (float) ((1.0d / this.h1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.b1 && (frameLayout = this.Y0) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(k63.h).withEndAction(new pj1(this, (byte) 6)).start();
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
        if (isAttachedToWindow() && this.b1 && this.o1 && ah7.e1().getBoolean("monetizationadshint", true)) {
            this.m0.showDialog(J(this.n0, getContext(), false));
            ah7.e1().edit().putBoolean("monetizationadshint", false).apply();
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
                tL_payments_getStarsRevenueWithdrawalUrl.peer = ah7.s1(i).j1(j);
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
                tL_payments_getStarsRevenueWithdrawalUrl.peer = ah7.s1(i).j1(j);
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                if (tL_inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new uj1((Object) this, (Object) twoStepVerificationActivity, (Object) parentActivity, z, (byte) 0));
        }
    }

    public final boolean H(float f, float f2) {
        return this.Y0.getVisibility() != 0 && c() && f >= 0.0f && f < ((float) getWidth()) && f2 >= getTabsTop() && f2 < ((float) getHeight());
    }

    public final void I(boolean z) {
        if (this.c1) {
            int i = this.o0;
            ju0 g = ju0.g(i);
            long j = this.p0;
            TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
            if (h != null) {
                pl.e3(new y31(this, h, (byte) 29));
                return;
            }
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.peer = ah7.s1(i).j1(j);
            tL_payments_getStarsRevenueStats.dark = wtb.I.o();
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new tj1(this, (byte) 2));
        }
    }

    public final void K() {
        gk1 gk1Var = this.a1;
        pj1 pj1Var = gk1Var.f;
        boolean[] zArr = gk1Var.w;
        boolean a = gk1Var.a();
        for (int i = 0; i < 2; i++) {
            if (zArr[i]) {
                return;
            }
            if (i == 1) {
                gk1Var.n.clear();
                gk1Var.h = "";
            } else {
                gk1Var.r.clear();
                gk1Var.s = "";
            }
            zArr[i] = false;
            gk1Var.c(i);
        }
        if (gk1Var.a() == a || pj1Var == null) {
            return;
        }
        gk1Var.e();
        pj1Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        hk1 hk1Var;
        int i;
        int i2;
        lfc lfcVar;
        hk1 hk1Var2;
        int i3;
        kk1 kk1Var = this;
        hk1 hk1Var3 = kk1Var.r1;
        hk1 hk1Var4 = kk1Var.q1;
        vn vnVar = kk1Var.z0;
        RelativeSizeSpan relativeSizeSpan = kk1Var.x0;
        vn vnVar2 = kk1Var.y0;
        hk1 hk1Var5 = kk1Var.p1;
        if (z) {
            hk1Var5.a = true;
            long j = tL_starsRevenueStatus.available_balance.amount;
            hk1Var5.d = j;
            double d = j / 1.0E9d;
            long j2 = (long) (kk1Var.g1 * d * 100.0d);
            hk1Var5.e = j2;
            if (kk1Var.Z0 == null) {
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                decimalFormatSymbols.setDecimalSeparator('.');
                hk1Var2 = hk1Var3;
                DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                kk1Var.Z0 = decimalFormat;
                decimalFormat.setMinimumFractionDigits(2);
                i3 = 6;
                kk1Var.Z0.setMaximumFractionDigits(6);
                kk1Var.Z0.setGroupingUsed(false);
            } else {
                hk1Var2 = hk1Var3;
                i3 = 6;
            }
            DecimalFormat decimalFormat2 = kk1Var.Z0;
            if (d > 1.5d) {
                i3 = 2;
            }
            decimalFormat2.setMaximumFractionDigits(i3);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + kk1Var.Z0.format(d), vnVar2.getPaint(), 0.9f, 0.0f, true));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
            }
            vnVar2.setText(spannableStringBuilder);
            vnVar.setText("≈" + bj0.h().e(j2, "USD"));
            hk1Var5.f = "USD";
            hk1Var4.a = true;
            long j3 = tL_starsRevenueStatus.current_balance.amount;
            hk1Var4.d = j3;
            kk1Var = this;
            double d2 = kk1Var.g1;
            hk1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
            hk1Var4.f = "USD";
            hk1 hk1Var6 = hk1Var2;
            hk1Var6.a = true;
            long j4 = tL_starsRevenueStatus.overall_revenue.amount;
            hk1Var6.d = j4;
            hk1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
            hk1Var6.f = "USD";
            kk1Var.o1 = true;
            kk1Var.A0.setVisibility((tL_starsRevenueStatus.available_balance.amount <= 0 || !tL_starsRevenueStatus.withdrawal_enabled) ? 8 : 0);
        } else {
            double d3 = kk1Var.h1;
            if (d3 == 0.0d) {
                return;
            }
            hk1Var5.g = true;
            TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
            hk1Var5.i = starsAmount;
            hk1Var5.j = (long) (starsAmount.amount * d3 * 100.0d);
            int i4 = tL_starsRevenueStatus.next_withdrawal_at;
            zj1 zj1Var = kk1Var.G0;
            if (vnVar2 == null || vnVar == null) {
                hk1Var = hk1Var3;
                i = 0;
            } else {
                hk1Var = hk1Var3;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(f5b.b1(false, TextUtils.concat("XTR ", f5b.H0(starsAmount, 0.8f, ' ')), 1.0f, null));
                int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf2 >= 0) {
                    spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                }
                kk1Var.D0 = starsAmount;
                kk1Var.E0.setText(spannableStringBuilder2);
                kk1Var.F0.setText("≈" + bj0.h().e((long) (kk1Var.h1 * starsAmount.amount * 100.0d), "USD"));
                kk1Var.K0.setVisibility(starsAmount.amount > 0 ? 0 : 8);
                if (kk1Var.M0) {
                    kk1Var.L0 = true;
                    long j5 = starsAmount.amount;
                    kk1Var.N0 = j5;
                    String l = Long.toString(j5);
                    wt0 wt0Var = kk1Var.O0;
                    wt0Var.setText(l);
                    wt0Var.setSelection(wt0Var.getText().length());
                    i = 0;
                    kk1Var.L0 = false;
                    zj1Var.setEnabled(kk1Var.N0 > 0);
                } else {
                    i = 0;
                }
                b61 b61Var = kk1Var.J0;
                if (b61Var != null) {
                    b61Var.setEnabled(starsAmount.amount > 0 ? 1 : i);
                }
                kk1Var.B0 = i4;
                qj1 qj1Var = kk1Var.f1;
                pl.r(qj1Var);
                qj1Var.run();
            }
            hk1Var5.f = "USD";
            hk1Var4.g = true;
            TL_stars.StarsAmount starsAmount2 = tL_starsRevenueStatus.current_balance;
            hk1Var4.i = starsAmount2;
            double d4 = starsAmount2.amount;
            double d5 = kk1Var.h1;
            hk1Var4.j = (long) (d4 * d5 * 100.0d);
            hk1Var4.f = "USD";
            hk1 hk1Var7 = hk1Var;
            hk1Var7.g = true;
            hk1Var7.i = tL_starsRevenueStatus.overall_revenue;
            hk1Var7.j = (long) (r4.amount * d5 * 100.0d);
            hk1Var7.f = "USD";
            kk1Var.o1 = true;
            LinearLayout linearLayout = kk1Var.I0;
            if (linearLayout != null) {
                linearLayout.setVisibility(tL_starsRevenueStatus.withdrawal_enabled ? i : 8);
            }
            if (zj1Var != null) {
                if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                    boolean z2 = e21.a;
                    i2 = 8;
                } else {
                    i2 = i;
                }
                zj1Var.setVisibility(i2);
            }
        }
        qfc qfcVar = kk1Var.X0;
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
            wt0 wt0Var = this.O0;
            if (wt0Var != null) {
                wt0Var.setHandlesColor(wtb.v0(wtb.mg, this.n0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
