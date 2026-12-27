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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class im1 extends l2b implements ypd {
    public static im1 w1;
    public static HashMap x1;
    public final RelativeSizeSpan A0;
    public final ip B0;
    public final ip C0;
    public final y71 D0;
    public int E0;
    public final t1 F0;
    public TL_stars.StarsAmount G0;
    public final ip H0;
    public final ip I0;
    public final xl1 J0;
    public final gr2[] K0;
    public final LinearLayout L0;
    public final y71 M0;
    public final ov0 N0;
    public boolean O0;
    public boolean P0;
    public long Q0;
    public final ad R0;
    public p51 S0;
    public boolean T0;
    public int U0;
    public Runnable V0;
    public final v69 W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final qce a1;
    public final FrameLayout b1;
    public DecimalFormat c1;
    public final em1 d1;
    public final boolean e1;
    public final boolean f1;
    public final da5 g1;
    public SpannableStringBuilder h1;
    public final ol1 i1;
    public double j1;
    public double k1;
    public a l1;
    public boolean m1;
    public boolean n1;
    public sjb o1;
    public final fkb p0;
    public sjb p1;
    public final bqd q0;
    public sjb q1;
    public final int r0;
    public boolean r1;
    public final long s0;
    public final fm1 s1;
    public goc t0;
    public final fm1 t1;
    public int u0;
    public final fm1 u1;
    public final SpannableStringBuilder v0;
    public final nl1 v1;
    public final SpannableStringBuilder w0;
    public final SpannableStringBuilder x0;
    public final SpannableStringBuilder y0;
    public final t1 z0;

    public im1(Activity activity, fkb fkbVar, int i, long j, bqd bqdVar, da5 da5Var, boolean z, boolean z2) {
        super(activity);
        this.G0 = TL_stars.StarsAmount.ofStars(0L);
        this.K0 = new gr2[1];
        this.O0 = false;
        this.P0 = true;
        this.T0 = true;
        this.U0 = -1;
        this.m1 = false;
        this.n1 = false;
        this.r1 = false;
        String M0 = oo6.M0(2131748018, null);
        fm1 fm1Var = new fm1();
        fm1Var.a = false;
        fm1Var.b = "TON";
        fm1Var.h = "XTR";
        fm1Var.c = M0;
        this.s1 = fm1Var;
        String M02 = oo6.M0(2131748017, null);
        fm1 fm1Var2 = new fm1();
        fm1Var2.a = false;
        fm1Var2.b = "TON";
        fm1Var2.h = "XTR";
        fm1Var2.c = M02;
        this.t1 = fm1Var2;
        String M03 = oo6.M0(2131748016, null);
        fm1 fm1Var3 = new fm1();
        fm1Var3.a = false;
        fm1Var3.b = "TON";
        fm1Var3.h = "XTR";
        fm1Var3.c = M03;
        this.u1 = fm1Var3;
        this.v1 = new nl1(this, (byte) 7);
        this.g1 = da5Var;
        this.e1 = z;
        this.f1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.c1 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.c1.setMaximumFractionDigits(12);
        this.c1.setGroupingUsed(false);
        this.p0 = fkbVar;
        this.q0 = bqdVar;
        this.r0 = i;
        this.s0 = j;
        long j2 = -j;
        TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(j2));
        if (O0 != null) {
            this.u0 = O0.level;
        }
        wp7.w1(i).I0().a(j, new xi2(this, (byte) 14));
        I(false);
        if (z) {
            add addVar = new add();
            addVar.dark = fqd.I.o();
            addVar.ton = true;
            addVar.peer = wp7.w1(i).n1(j);
            TLRPC.ChatFull P0 = wp7.w1(i).P0(j2);
            if (P0 != null) {
                boolean z3 = P0.restricted_sponsored;
                this.m1 = z3;
                this.n1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(addVar, new rl1(this, (byte) 1), null, null, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        }
        TLRPC.Chat O02 = wp7.w1(i).O0(Long.valueOf(j2));
        byte b = 3;
        this.v0 = an.I2(an.S2(oo6.a0(null, null, 2131748033, 50), -1, 3, new fy0(fkbVar, activity, bqdVar, (byte) 20), bqdVar), true);
        this.w0 = an.I2(an.S2(oo6.M0(wp7.w1(i).r4.j3.f ? 2131748039 : 2131748037, null), -1, 3, new nl1(this, (byte) 0), null), true);
        byte b2 = 1;
        this.x0 = an.I2(an.S2(oo6.M0(z2 ? z ? 2131748013 : 2131748015 : 2131748011, null), -1, 3, new ol1(this, z2 ? z ? 2131748012 : 2131748014 : 2131748010, (byte) 0), bqdVar), true);
        this.y0 = an.I2(an.S2(oo6.M0(xg2.V(O02) ? 2131748006 : 2131748005, null), -1, 0, new nl1(this, b2), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new vv6(this));
        this.W0 = new v69((byte) 9, activity, this);
        em1 em1Var = new em1(this, activity, i, j, fkbVar.getClassGuid(), new nl1(this, (byte) 2), bqdVar);
        this.d1 = em1Var;
        t1 t1Var = new t1(b, activity, false);
        this.z0 = t1Var;
        t1Var.setOrientation(1);
        int i2 = fqd.X5;
        hrd.h(i2, bqdVar, t1Var);
        t1Var.setPadding(0, 0, 0, an.M(17.0f));
        ip ipVar = new ip(activity, false, true, true);
        this.B0 = ipVar;
        ipVar.setTypeface(an.o());
        int i3 = fqd.A6;
        hrd.U(ipVar, i3, bqdVar);
        ipVar.setTextSize(an.M(32.0f));
        ipVar.setGravity(17);
        this.A0 = new RelativeSizeSpan(0.6770833f);
        t1Var.addView(ipVar, hyg.t(-1, 38, 49, 22, 15, 22, 0));
        ip ipVar2 = new ip(activity, true, true, true);
        this.C0 = ipVar2;
        ipVar2.setGravity(17);
        int i4 = fqd.s6;
        hrd.U(ipVar2, i4, bqdVar);
        ipVar2.setTextSize(an.M(14.0f));
        t1Var.addView(ipVar2, hyg.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        y71 y71Var = new y71(bqdVar, activity, true);
        y71Var.setRoundRadius(24);
        this.D0 = y71Var;
        y71Var.setEnabled(wp7.w1(i).r4.j3.f);
        y71Var.i(oo6.M0(2131747985, null), false, true);
        y71Var.setVisibility(8);
        y71Var.setOnClickListener(new oe1((Object) this, (Object) fkbVar, (byte) 3));
        t1Var.addView(y71Var, hyg.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var2 = new t1((byte) 4, activity, false);
        this.F0 = t1Var2;
        t1Var2.setOrientation(1);
        hrd.h(i2, bqdVar, t1Var2);
        t1Var2.setPadding(0, 0, 0, an.M(17.0f));
        ip ipVar3 = new ip(activity, false, true, true);
        this.H0 = ipVar3;
        ipVar3.setTypeface(an.o());
        hrd.U(ipVar3, i3, bqdVar);
        ipVar3.setTextSize(an.M(32.0f));
        ipVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        t1Var2.addView(ipVar3, hyg.t(-1, 38, 49, 22, 15, 22, 0));
        ip ipVar4 = new ip(activity, true, true, true);
        this.I0 = ipVar4;
        ipVar4.setGravity(17);
        hrd.U(ipVar4, i4, bqdVar);
        ipVar4.setTextSize(an.M(14.0f));
        t1Var2.addView(ipVar4, hyg.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ov0 ov0Var = new ov0((byte) 1, activity, this);
        this.N0 = ov0Var;
        ov0Var.setVisibility(8);
        ov0Var.setText(oo6.M0(2131752896, null));
        ov0Var.setLeftPadding(an.M(36.0f));
        ad adVar = new ad((Context) activity, (byte) 2);
        this.R0 = adVar;
        adVar.setFocusable(false);
        hrd.X(adVar, i3, bqdVar);
        adVar.setCursorSize(an.M(20.0f));
        adVar.setCursorWidth(1.5f);
        adVar.setBackground(null);
        adVar.setTextSize(1, 18.0f);
        adVar.setMaxLines(1);
        int M = an.M(16.0f);
        adVar.setPadding(an.M(6.0f), M, M, M);
        adVar.setInputType(2);
        adVar.setTypeface(Typeface.DEFAULT);
        hrd.C(adVar, fqd.fg, bqdVar);
        hrd.l(adVar, 36, fqd.gg, bqdVar);
        adVar.setGravity(oo6.a0 ? 5 : 3);
        adVar.setOnFocusChangeListener(new lv0(this, (byte) 1));
        adVar.addTextChangedListener(new wl1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, hyg.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(adVar, hyg.p(-1, -2, 1.0f, q28.D1));
        ov0Var.e(adVar);
        ov0Var.addView(linearLayout, hyg.e(-1, -2, 48));
        t1Var2.addView(ov0Var, hyg.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.L0 = linearLayout2;
        linearLayout2.setOrientation(0);
        xl1 xl1Var = new xl1(bqdVar, activity, true);
        xl1Var.setRoundRadius(24);
        this.J0 = xl1Var;
        xl1Var.setEnabled(false);
        xl1Var.i(oo6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        xl1Var.setVisibility(0);
        xl1Var.setOnClickListener(new vf((Object) this, i, (Object) fkbVar, (byte) 1));
        y71 y71Var2 = new y71(bqdVar, activity, true);
        y71Var2.setRoundRadius(24);
        this.M0 = y71Var2;
        y71Var2.setEnabled(false);
        y71Var2.i(oo6.M0(2131748008, null), false, true);
        y71Var2.setOnClickListener(new dj(this, i, j, activity));
        linearLayout2.addView(xl1Var, hyg.p(-1, 48, 1.0f, q28.D1));
        if (xg2.V(O02)) {
            linearLayout2.addView(new Space(activity), hyg.p(8, 48, 0.0f, q28.D1));
            linearLayout2.addView(y71Var2, hyg.p(-1, 48, 1.0f, q28.D1));
        }
        t1Var2.addView(linearLayout2, hyg.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        adVar.setOnEditorActionListener(new ch(this, fkbVar, (byte) 1));
        this.i1 = new ol1(this, i, (byte) 2);
        byte b3 = 24;
        qce qceVar = new qce(fkbVar, new d(this, b3), new ml1(this), new lo0(this, b3));
        this.a1 = qceVar;
        tj2 tj2Var = new tj2((Object) this, (byte) 5);
        qceVar.i3 = tj2Var;
        qceVar.setLayoutManager(tj2Var);
        qceVar.setClipToPadding(false);
        qceVar.z1();
        qceVar.setCaptureSectionsDecoratorAllowed(true);
        qceVar.j3.r = false;
        v(qceVar, new ml1(this));
        y(em1Var, em1Var.b, new lo0((byte) 23));
        z(em1Var.d);
        em1Var.d.setLayoutParams(hyg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (da5Var != null) {
            da5Var.b(qceVar);
        }
        LinearLayout m = jl4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b1 = frameLayout;
        hrd.h(fqd.U6, bqdVar, frameLayout);
        frameLayout.addView(m, hyg.e(-2, -2, 17));
        ti9 ti9Var = new ti9(activity);
        ti9Var.setAutoRepeat(true);
        ti9Var.f(R.raw.statistic_preload, q28.E1, q28.E1, null);
        ti9Var.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        int i5 = fqd.xj;
        hrd.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(oo6.M0(2131748416, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = fqd.yj;
        hrd.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(oo6.M0(2131748415, null));
        textView2.setGravity(1);
        m.addView(ti9Var, hyg.t(q28.E1, q28.E1, 1, 0, 0, 0, 20));
        m.addView(textView, hyg.t(-2, -2, 1, 0, 0, 0, 10));
        m.addView(textView2, hyg.r(-2, -2, 1));
        addView(frameLayout, hyg.e(-1, -1, q28.D1));
    }

    public static d01 J(bqd bqdVar, Context context, boolean z) {
        d01 h = dd9.h(1, bqdVar, context, false);
        LinearLayout j = dd9.j(context, 1);
        j.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        ti9 ti9Var = new ti9(context);
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        ti9Var.setImageResource(R.drawable.large_monetize);
        ti9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = an.M(80.0f);
        int i = fqd.xi;
        ShapeDrawable I = fqd.I(M, fqd.u0(i, bqdVar));
        drd M2 = hrd.M(i);
        ti9Var.setBackground(I);
        hrd.j(ti9Var, I, M2, null, bqdVar);
        j.addView(ti9Var, hyg.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        rw2.t(textView, 1, 20.0f);
        int i2 = fqd.A6;
        hrd.X(textView, i2, bqdVar);
        textView.setText(oo6.M0(z ? 2131752981 : 2131748023, null));
        j.addView(textView, hyg.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        j.addView(new b6(context, R.drawable.msg_channel, oo6.M0(z ? 2131752990 : 2131748032, null), oo6.M0(z ? 2131752989 : 2131748031, null), bqdVar), hyg.t(-1, -2, 49, 8, 0, 8, 16));
        j.addView(new b6(context, R.drawable.menu_feature_split, oo6.M0(z ? 2131752988 : 2131748030, null), oo6.M0(z ? 2131752987 : 2131748029, null), bqdVar), hyg.t(-1, -2, 49, 8, 0, 8, 16));
        j.addView(new b6(context, R.drawable.menu_feature_withdrawals, oo6.M0(z ? 2131752986 : 2131748028, null), oo6.M0(z ? 2131752985 : 2131748027, null), bqdVar), hyg.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        hrd.h(fqd.X6, bqdVar, view);
        j.addView(view, hyg.n(1.0f / an.p, -1, 55, 12, 0, 12, 0));
        zn znVar = new zn(context);
        znVar.setGravity(17);
        znVar.setTextSize(1, 20.0f);
        znVar.setTypeface(an.o());
        hrd.X(znVar, i2, bqdVar);
        SpannableString spannableString = new SpannableString("💎");
        gr2 gr2Var = new gr2(R.drawable.mini_gram_72, 0);
        gr2Var.d = false;
        gr2Var.L = 0.9f;
        gr2Var.M = 0.9f;
        gr2Var.b(znVar.getPaint().getFontMetricsInt());
        gr2Var.K = 0.9f;
        spannableString.setSpan(gr2Var, 0, spannableString.length(), 33);
        znVar.setText(an.L2(oo6.M0(z ? 2131752982 : 2131748024, null), spannableString, "💎"));
        j.addView(znVar, hyg.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        nj6 nj6Var = new nj6(context, bqdVar);
        nj6Var.setGravity(17);
        nj6Var.setTextSize(1, 14.0f);
        hrd.X(nj6Var, i2, bqdVar);
        hrd.G(nj6Var, fqd.Rc, bqdVar);
        nj6Var.setText(an.d4(an.X2(oo6.M0(z ? 2131752983 : 2131748025, null)), new zde((byte) 8, context, z)));
        j.addView(nj6Var, hyg.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        y71 g = uwb.g(24, bqdVar, context, true);
        g.i(oo6.M0(2131749190, null), false, true);
        g.setOnClickListener(new li(h, (byte) 2));
        j.addView(g, hyg.t(-1, 48, 55, 10, 25, 10, 14));
        h.Q = j;
        return h;
    }

    public static SpannableStringBuilder L(CharSequence charSequence, TextPaint textPaint, float f, float f2, boolean z) {
        if (x1 == null) {
            x1 = new HashMap();
        }
        int i = ((textPaint.getFontMetricsInt().bottom * (z ? 1 : -1)) * ((int) (f * 100.0f))) - ((int) (100.0f * f2));
        SpannableString spannableString = (SpannableString) x1.get(Integer.valueOf(i));
        if (spannableString == null) {
            spannableString = new SpannableString("T");
            if (z) {
                gr2 gr2Var = new gr2(R.drawable.mini_gram_72, 0);
                gr2Var.d = false;
                gr2Var.L = f;
                gr2Var.M = f;
                gr2Var.a(fqd.i6);
                gr2Var.b(textPaint.getFontMetricsInt());
                gr2Var.K = 0.9f;
                spannableString.setSpan(gr2Var, 0, spannableString.length(), 33);
            } else {
                gr2 gr2Var2 = new gr2(R.drawable.mini_gram_16, 0);
                gr2Var2.d = false;
                gr2Var2.L = f;
                gr2Var2.M = f;
                gr2Var2.s = f2;
                gr2Var2.K = 0.95f;
                spannableString.setSpan(gr2Var2, 0, spannableString.length(), 33);
            }
            x1.put(Integer.valueOf(i), spannableString);
        }
        return an.N2(charSequence, spannableString, "TON");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, bqd bqdVar) {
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
        d01 h = dd9.h(1, bqdVar, context, false);
        LinearLayout j6 = dd9.j(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = oo6.M0(2131747995, null);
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
                M0 = oo6.M0(2131747997, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else {
                if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund)) {
                    return;
                }
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = oo6.M0(2131747996, null);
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
        g09.w(textView, 1, 18.0f);
        hrd.X(textView, c < 0 ? fqd.k7 : fqd.f8, null);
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
        j6.addView(textView, hyg.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        hrd.X(textView2, fqd.s6, bqdVar);
        if (z) {
            textView2.setText(oo6.M0(2131747992, null));
        } else if (j8 == j2) {
            textView2.setText(oo6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(oo6.Q(j8));
        } else {
            textView2.setText(oo6.Q(j8) + " - " + oo6.Q(j5));
        }
        byte b = 3;
        if (z2) {
            hrd.X(textView2, fqd.k7, bqdVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", oo6.M0(2131747993, null)));
        }
        j6.addView(textView2, hyg.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        g09.w(textView3, 1, 14.0f);
        hrd.X(textView3, fqd.A6, bqdVar);
        textView3.setText(M0);
        j6.addView(textView3, hyg.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = an.M(28.0f);
            int M2 = an.M(28.0f);
            int i2 = fqd.Li;
            ShapeDrawable a0 = fqd.a0(M, M2, fqd.u0(i2, bqdVar));
            drd M3 = hrd.M(i2);
            frameLayout.setBackground(a0);
            hrd.j(frameLayout, a0, M3, null, bqdVar);
            if (j < j2) {
                TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
                if (O0 == 0) {
                    r = "";
                    user = O0;
                } else {
                    r = O0.title;
                    user = O0;
                }
            } else {
                TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
                r = nee.r(b2);
                user = b2;
            }
            vg0 vg0Var = new vg0(context);
            vg0Var.setRoundRadius(an.M(28.0f));
            je0 je0Var = new je0((bqd) null);
            je0Var.k(user);
            vg0Var.g(user, je0Var);
            frameLayout.addView(vg0Var, hyg.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            hrd.X(textView4, fqd.d5, bqdVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, hyg.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            j6.addView(frameLayout, hyg.t(-2, 28, 1, 42, 10, 42, 0));
        }
        y71 g = uwb.g(24, bqdVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                g.i(oo6.M0(2131747994, null), false, true);
                g.setOnClickListener(new oe1((Object) context, (Object) tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                j6.addView(g, hyg.t(-1, 48, 55, 18, 30, 18, 14));
                h.Q = j6;
                h.show();
            }
        }
        g.i(oo6.M0(2131747396, null), false, true);
        g.setOnClickListener(new li(h, b));
        j6.addView(g, hyg.t(-1, 48, 55, 18, 30, 18, 14));
        h.Q = j6;
        h.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        FrameLayout frameLayout;
        nn1 nn1Var;
        ArrayList arrayList;
        boolean z = this.q1 == null;
        this.k1 = tL_payments_starsRevenueStats.usd_rate;
        sjb o0 = fkb.o0(tL_payments_starsRevenueStats.revenue_graph, oo6.M0(2131748034, null), 2, false);
        this.q1 = o0;
        if (o0 != null && (nn1Var = o0.d) != null && (arrayList = nn1Var.d) != null && !arrayList.isEmpty() && this.q1.d.d.get(0) != null) {
            ((mn1) this.q1.d.d.get(0)).g = fqd.Tj;
            this.q1.d.h = (float) ((1.0d / this.k1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.e1 && (frameLayout = this.b1) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(c93.h).withEndAction(new nl1(this, (byte) 6)).start();
        }
        qce qceVar = this.a1;
        if (qceVar != null) {
            qceVar.j3.O(!z);
            if (z) {
                qceVar.B0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.e1 && this.r1 && wp7.g1().getBoolean("monetizationadshint", true)) {
            this.p0.showDialog(J(this.q0, getContext(), false));
            wp7.g1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, w2c w2cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        bdd bddVar;
        fkb fkbVar = this.p0;
        if (fkbVar != null) {
            Activity parentActivity = fkbVar.getParentActivity();
            int i = this.r0;
            TLRPC.User f = aee.h(i).f();
            if (parentActivity == null || f == null) {
                return;
            }
            long j = this.s0;
            if (z) {
                bddVar = new bdd();
                bddVar.ton = false;
                bddVar.peer = wp7.w1(i).n1(j);
                u2c u2cVar = w2cVar;
                if (w2cVar == null) {
                    u2cVar = new v2c();
                }
                bddVar.password = u2cVar;
                bddVar.flags |= 2;
                bddVar.amount = this.Q0;
            } else {
                bddVar = new bdd();
                bddVar.ton = true;
                bddVar.peer = wp7.w1(i).n1(j);
                u2c u2cVar2 = w2cVar;
                if (w2cVar == null) {
                    u2cVar2 = new v2c();
                }
                bddVar.password = u2cVar2;
            }
            ConnectionsManager.getInstance(i).sendRequest(bddVar, new sl1((Object) this, (Object) twoStepVerificationActivity, (Object) parentActivity, z, (byte) 0));
        }
    }

    public final boolean H(float f, float f2) {
        return this.b1.getVisibility() != 0 && c() && f >= 0.0f && f < ((float) getWidth()) && f2 >= getTabsTop() && f2 < ((float) getHeight());
    }

    public final void I(boolean z) {
        if (this.f1) {
            int i = this.r0;
            bw0 g = bw0.g(i);
            long j = this.s0;
            TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
            byte b = 2;
            if (h != null) {
                an.h3(new wk1(this, h, b));
                return;
            }
            add addVar = new add();
            addVar.peer = wp7.w1(i).n1(j);
            addVar.dark = fqd.I.o();
            ConnectionsManager.getInstance(i).sendRequest(addVar, new rl1(this, b));
        }
    }

    public final void K() {
        em1 em1Var = this.d1;
        nl1 nl1Var = em1Var.h;
        boolean[] zArr = em1Var.x;
        boolean a = em1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    em1Var.r.clear();
                    em1Var.n = "";
                } else {
                    em1Var.s.clear();
                    em1Var.w = "";
                }
                zArr[i] = false;
                em1Var.c(i);
            }
        }
        if (em1Var.a() == a || nl1Var == null) {
            return;
        }
        em1Var.e();
        nl1Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        fm1 fm1Var;
        int i;
        int i2;
        kce kceVar;
        fm1 fm1Var2;
        int i3;
        im1 im1Var = this;
        fm1 fm1Var3 = im1Var.u1;
        fm1 fm1Var4 = im1Var.t1;
        ip ipVar = im1Var.C0;
        RelativeSizeSpan relativeSizeSpan = im1Var.A0;
        ip ipVar2 = im1Var.B0;
        fm1 fm1Var5 = im1Var.s1;
        if (!z) {
            double d = im1Var.k1;
            if (d == 0.0d) {
                return;
            }
            fm1Var5.g = true;
            TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
            fm1Var5.i = starsAmount;
            fm1Var5.j = (long) (starsAmount.amount * d * 100.0d);
            int i4 = tL_starsRevenueStatus.next_withdrawal_at;
            xl1 xl1Var = im1Var.J0;
            if (ipVar2 == null || ipVar == null) {
                fm1Var = fm1Var3;
                i = 0;
            } else {
                fm1Var = fm1Var3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xhb.j1(false, TextUtils.concat("XTR ", xhb.P0(starsAmount, 0.8f, ' ')), 1.0f, null));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                im1Var.G0 = starsAmount;
                im1Var.H0.setText(spannableStringBuilder);
                im1Var.I0.setText("≈" + vk0.h().e((long) (im1Var.k1 * starsAmount.amount * 100.0d), "USD"));
                im1Var.N0.setVisibility(starsAmount.amount > 0 ? 0 : 8);
                if (im1Var.P0) {
                    im1Var.O0 = true;
                    long j = starsAmount.amount;
                    im1Var.Q0 = j;
                    String l = Long.toString(j);
                    ad adVar = im1Var.R0;
                    adVar.setText(l);
                    adVar.setSelection(adVar.getText().length());
                    i = 0;
                    im1Var.O0 = false;
                    xl1Var.setEnabled(im1Var.Q0 > 0);
                } else {
                    i = 0;
                }
                y71 y71Var = im1Var.M0;
                if (y71Var != null) {
                    y71Var.setEnabled(starsAmount.amount > 0 ? 1 : i);
                }
                im1Var.E0 = i4;
                ol1 ol1Var = im1Var.i1;
                an.r(ol1Var);
                ol1Var.run();
            }
            fm1Var5.f = "USD";
            fm1Var4.g = true;
            TL_stars.StarsAmount starsAmount2 = tL_starsRevenueStatus.current_balance;
            fm1Var4.i = starsAmount2;
            double d2 = starsAmount2.amount;
            double d3 = im1Var.k1;
            fm1Var4.j = (long) (d2 * d3 * 100.0d);
            fm1Var4.f = "USD";
            fm1 fm1Var6 = fm1Var;
            fm1Var6.g = true;
            fm1Var6.i = tL_starsRevenueStatus.overall_revenue;
            fm1Var6.j = (long) (r4.amount * d3 * 100.0d);
            fm1Var6.f = "USD";
            im1Var.r1 = true;
            LinearLayout linearLayout = im1Var.L0;
            if (linearLayout != null) {
                linearLayout.setVisibility(tL_starsRevenueStatus.withdrawal_enabled ? i : 8);
            }
            if (xl1Var != null) {
                if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                    boolean z2 = z31.a;
                    i2 = 8;
                } else {
                    i2 = i;
                }
                xl1Var.setVisibility(i2);
            }
        } else {
            if (!im1Var.e1) {
                return;
            }
            fm1Var5.a = true;
            long j2 = tL_starsRevenueStatus.available_balance.amount;
            fm1Var5.d = j2;
            double d4 = j2 / 1.0E9d;
            long j3 = (long) (im1Var.j1 * d4 * 100.0d);
            fm1Var5.e = j3;
            if (im1Var.c1 == null) {
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                decimalFormatSymbols.setDecimalSeparator('.');
                fm1Var2 = fm1Var3;
                DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                im1Var.c1 = decimalFormat;
                decimalFormat.setMinimumFractionDigits(2);
                i3 = 6;
                im1Var.c1.setMaximumFractionDigits(6);
                im1Var.c1.setGroupingUsed(false);
            } else {
                fm1Var2 = fm1Var3;
                i3 = 6;
            }
            DecimalFormat decimalFormat2 = im1Var.c1;
            if (d4 > 1.5d) {
                i3 = 2;
            }
            decimalFormat2.setMaximumFractionDigits(i3);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L("TON " + im1Var.c1.format(d4), ipVar2.getPaint(), 0.9f, 0.0f, true));
            int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
            if (indexOf2 >= 0) {
                spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
            }
            ipVar2.setText(spannableStringBuilder2);
            ipVar.setText("≈" + vk0.h().e(j3, "USD"));
            fm1Var5.f = "USD";
            fm1Var4.a = true;
            long j4 = tL_starsRevenueStatus.current_balance.amount;
            fm1Var4.d = j4;
            im1Var = this;
            double d5 = im1Var.j1;
            fm1Var4.e = (long) ((j4 / 1.0E9d) * d5 * 100.0d);
            fm1Var4.f = "USD";
            fm1 fm1Var7 = fm1Var2;
            fm1Var7.a = true;
            long j5 = tL_starsRevenueStatus.overall_revenue.amount;
            fm1Var7.d = j5;
            fm1Var7.e = (long) ((j5 / 1.0E9d) * d5 * 100.0d);
            fm1Var7.f = "USD";
            im1Var.r1 = true;
            im1Var.D0.setVisibility((tL_starsRevenueStatus.available_balance.amount <= 0 || !tL_starsRevenueStatus.withdrawal_enabled) ? 8 : 0);
        }
        qce qceVar = im1Var.a1;
        if (qceVar == null || (kceVar = qceVar.j3) == null) {
            return;
        }
        kceVar.O(true);
    }

    public View getTransactionTabs() {
        return this.d1.d;
    }

    @Override // l2b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        w1 = this;
        super.onAttachedToWindow();
        F();
    }

    @Override // l2b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        w1 = null;
        super.onDetachedFromWindow();
        a aVar = this.l1;
        if (aVar != null) {
            aVar.setCastShadows(true);
        }
    }

    public void setActionBar(a aVar) {
        this.l1 = aVar;
    }

    public void setTabsPinnedChangedListener(Runnable runnable) {
        this.V0 = runnable;
    }

    @Override // ypd
    public final void updateColors() {
        try {
            ad adVar = this.R0;
            if (adVar != null) {
                adVar.setHandlesColor(fqd.u0(fqd.gg, this.q0));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
