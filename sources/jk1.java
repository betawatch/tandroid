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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jk1 extends rna implements tqb {
    public static jk1 t1;
    public static HashMap u1;
    public final c61 A0;
    public int B0;
    public final u1 C0;
    public TL_stars.StarsAmount D0;
    public final jo E0;
    public final jo F0;
    public final yj1 G0;
    public final do2[] H0;
    public final LinearLayout I0;
    public final c61 J0;
    public final xt0 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public final wc O0;
    public v31 P0;
    public boolean Q0;
    public int R0;
    public Runnable S0;
    public final fi9 T0;
    public int U0;
    public int V0;
    public int W0;
    public final scc X0;
    public final FrameLayout Y0;
    public DecimalFormat Z0;
    public final fk1 a1;
    public final boolean b1;
    public final boolean c1;
    public final o05 d1;
    public SpannableStringBuilder e1;
    public final oj1 f1;
    public double g1;
    public double h1;
    public a i1;
    public boolean j1;
    public boolean k1;
    public c4b l1;
    public final q4b m0;
    public c4b m1;
    public final wqb n0;
    public c4b n1;
    public final int o0;
    public boolean o1;
    public final long p0;
    public final gk1 p1;
    public TL_stories.TL_premium_boostsStatus q0;
    public final gk1 q1;
    public int r0;
    public final gk1 r1;
    public final SpannableStringBuilder s0;
    public final nj1 s1;
    public final SpannableStringBuilder t0;
    public final SpannableStringBuilder u0;
    public final SpannableStringBuilder v0;
    public final u1 w0;
    public final RelativeSizeSpan x0;
    public final jo y0;
    public final jo z0;

    public jk1(Activity activity, q4b q4bVar, int i, long j, wqb wqbVar, o05 o05Var, boolean z, boolean z2) {
        super(activity);
        this.D0 = TL_stars.StarsAmount.ofStars(0L);
        this.H0 = new do2[1];
        this.L0 = false;
        this.M0 = true;
        this.Q0 = true;
        this.R0 = -1;
        this.j1 = false;
        this.k1 = false;
        this.o1 = false;
        String M0 = nd6.M0(2131748106, null);
        gk1 gk1Var = new gk1();
        gk1Var.a = false;
        gk1Var.b = "TON";
        gk1Var.h = "XTR";
        gk1Var.c = M0;
        this.p1 = gk1Var;
        String M02 = nd6.M0(2131748105, null);
        gk1 gk1Var2 = new gk1();
        gk1Var2.a = false;
        gk1Var2.b = "TON";
        gk1Var2.h = "XTR";
        gk1Var2.c = M02;
        this.q1 = gk1Var2;
        String M03 = nd6.M0(2131748104, null);
        gk1 gk1Var3 = new gk1();
        gk1Var3.a = false;
        gk1Var3.b = "TON";
        gk1Var3.h = "XTR";
        gk1Var3.c = M03;
        this.r1 = gk1Var3;
        this.s1 = new nj1(this, (byte) 7);
        this.d1 = o05Var;
        this.b1 = z;
        this.c1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.Z0 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.Z0.setMaximumFractionDigits(12);
        this.Z0.setGroupingUsed(false);
        this.m0 = q4bVar;
        this.n0 = wqbVar;
        this.o0 = i;
        this.p0 = j;
        long j2 = -j;
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(j2));
        if (N0 != null) {
            this.r0 = N0.level;
        }
        ye7.t1(i).H0().a(j, new zf2(this, (byte) 15));
        I(false);
        if (z) {
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.dark = brb.I.o();
            tL_payments_getStarsRevenueStats.ton = true;
            tL_payments_getStarsRevenueStats.peer = ye7.t1(i).k1(j);
            TLRPC.ChatFull O0 = ye7.t1(i).O0(j2);
            if (O0 != null) {
                boolean z3 = O0.restricted_sponsored;
                this.j1 = z3;
                this.k1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new rj1(this, (byte) 1), null, null, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        }
        TLRPC.Chat N02 = ye7.t1(i).N0(Long.valueOf(j2));
        byte b = 3;
        this.s0 = hm.D2(hm.N2(nd6.a0(null, null, 2131748121, 50), -1, 3, new tv0(q4bVar, activity, wqbVar, (byte) 21), wqbVar), true);
        this.t0 = hm.D2(hm.N2(nd6.M0(ye7.t1(i).m4.b3.f ? 2131748127 : 2131748125, null), -1, 3, new nj1(this, (byte) 0), null), true);
        byte b2 = 1;
        this.u0 = hm.D2(hm.N2(nd6.M0(z2 ? z ? 2131748101 : 2131748103 : 2131748099, null), -1, 3, new oj1(this, z2 ? z ? 2131748100 : 2131748102 : 2131748098, (byte) 0), wqbVar), true);
        this.v0 = hm.D2(hm.N2(nd6.M0(de2.V(N02) ? 2131748094 : 2131748093, null), -1, 0, new nj1(this, b2), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new rk6(this, (byte) 15));
        this.T0 = new fi9((byte) 7, activity, this);
        fk1 fk1Var = new fk1(this, activity, i, j, q4bVar.getClassGuid(), new nj1(this, (byte) 2), wqbVar);
        this.a1 = fk1Var;
        u1 u1Var = new u1(b, activity, false);
        this.w0 = u1Var;
        u1Var.setOrientation(1);
        int i2 = brb.d6;
        asb.h(i2, wqbVar, u1Var);
        u1Var.setPadding(0, 0, 0, hm.L(17.0f));
        jo joVar = new jo(activity, false, true, true);
        this.y0 = joVar;
        joVar.setTypeface(hm.o());
        int i3 = brb.G6;
        asb.U(joVar, i3, wqbVar);
        joVar.setTextSize(hm.L(32.0f));
        joVar.setGravity(17);
        this.x0 = new RelativeSizeSpan(0.6770833f);
        u1Var.addView(joVar, dve.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar2 = new jo(activity, true, true, true);
        this.z0 = joVar2;
        joVar2.setGravity(17);
        int i4 = brb.y6;
        asb.U(joVar2, i4, wqbVar);
        joVar2.setTextSize(hm.L(14.0f));
        u1Var.addView(joVar2, dve.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        c61 c61Var = new c61(wqbVar, activity, true);
        c61Var.setRoundRadius(24);
        this.A0 = c61Var;
        c61Var.setEnabled(ye7.t1(i).m4.b3.f);
        c61Var.i(nd6.M0(2131748073, null), false, true);
        c61Var.setVisibility(8);
        c61Var.setOnClickListener(new tc1((Object) this, (Object) q4bVar, (byte) 3));
        u1Var.addView(c61Var, dve.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var2 = new u1((byte) 4, activity, false);
        this.C0 = u1Var2;
        u1Var2.setOrientation(1);
        asb.h(i2, wqbVar, u1Var2);
        u1Var2.setPadding(0, 0, 0, hm.L(17.0f));
        jo joVar3 = new jo(activity, false, true, true);
        this.E0 = joVar3;
        joVar3.setTypeface(hm.o());
        asb.U(joVar3, i3, wqbVar);
        joVar3.setTextSize(hm.L(32.0f));
        joVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        u1Var2.addView(joVar3, dve.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar4 = new jo(activity, true, true, true);
        this.F0 = joVar4;
        joVar4.setGravity(17);
        asb.U(joVar4, i4, wqbVar);
        joVar4.setTextSize(hm.L(14.0f));
        u1Var2.addView(joVar4, dve.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        xt0 xt0Var = new xt0((byte) 1, activity, this);
        this.K0 = xt0Var;
        xt0Var.setVisibility(8);
        xt0Var.setText(nd6.M0(2131752902, null));
        xt0Var.setLeftPadding(hm.L(36.0f));
        wc wcVar = new wc((Context) activity, (byte) 2);
        this.O0 = wcVar;
        wcVar.setFocusable(false);
        asb.X(wcVar, i3, wqbVar);
        wcVar.setCursorSize(hm.L(20.0f));
        wcVar.setCursorWidth(1.5f);
        wcVar.setBackground(null);
        wcVar.setTextSize(1, 18.0f);
        wcVar.setMaxLines(1);
        int L = hm.L(16.0f);
        wcVar.setPadding(hm.L(6.0f), L, L, L);
        wcVar.setInputType(2);
        wcVar.setTypeface(Typeface.DEFAULT);
        asb.C(wcVar, brb.lg, wqbVar);
        asb.l(wcVar, 36, brb.mg, wqbVar);
        wcVar.setGravity(nd6.a0 ? (byte) 5 : (byte) 3);
        wcVar.setOnFocusChangeListener(new ut0(this, (byte) 1));
        wcVar.addTextChangedListener(new xj1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, dve.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(wcVar, dve.p(-1, -2, 1.0f, op7.D1));
        xt0Var.e(wcVar);
        xt0Var.addView(linearLayout, dve.e(-1, -2, 48));
        u1Var2.addView(xt0Var, dve.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.I0 = linearLayout2;
        linearLayout2.setOrientation(0);
        yj1 yj1Var = new yj1(wqbVar, activity, true);
        yj1Var.setRoundRadius(24);
        this.G0 = yj1Var;
        yj1Var.setEnabled(false);
        yj1Var.i(nd6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        yj1Var.setVisibility(0);
        yj1Var.setOnClickListener(new af((Object) this, i, (Object) q4bVar, (byte) 1));
        c61 c61Var2 = new c61(wqbVar, activity, true);
        c61Var2.setRoundRadius(24);
        this.J0 = c61Var2;
        c61Var2.setEnabled(false);
        c61Var2.i(nd6.M0(2131748096, null), false, true);
        c61Var2.setOnClickListener(new ji(this, i, j, activity));
        linearLayout2.addView(yj1Var, dve.p(-1, 48, 1.0f, op7.D1));
        if (de2.V(N02)) {
            linearLayout2.addView(new Space(activity), dve.p(8, 48, 0.0f, op7.D1));
            linearLayout2.addView(c61Var2, dve.p(-1, 48, 1.0f, op7.D1));
        }
        u1Var2.addView(linearLayout2, dve.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        wcVar.setOnEditorActionListener(new ig(this, q4bVar, (byte) 1));
        this.f1 = new oj1(this, i, (byte) 2);
        scc sccVar = new scc(q4bVar, new c(this, (byte) 24), new mj1(this), new rn0(this, (byte) 22));
        this.X0 = sccVar;
        ug2 ug2Var = new ug2((Object) this, (byte) 5);
        sccVar.f3 = ug2Var;
        sccVar.setLayoutManager(ug2Var);
        sccVar.setClipToPadding(false);
        sccVar.t1();
        sccVar.setCaptureSectionsDecoratorAllowed(true);
        sccVar.g3.r = false;
        v(sccVar, new mj1(this));
        y(fk1Var, fk1Var.b, new rn0((byte) 21));
        z(fk1Var.d);
        fk1Var.d.setLayoutParams(dve.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (o05Var != null) {
            o05Var.b(sccVar);
        }
        LinearLayout m = ht2.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Y0 = frameLayout;
        asb.h(brb.a7, wqbVar, frameLayout);
        frameLayout.addView(m, dve.e(-2, -2, 17));
        t49 t49Var = new t49(activity);
        t49Var.setAutoRepeat(true);
        t49Var.f(R.raw.statistic_preload, op7.E1, op7.E1, null);
        t49Var.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        int i5 = brb.Fj;
        asb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(nd6.M0(2131748499, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = brb.Gj;
        asb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(nd6.M0(2131748498, null));
        textView2.setGravity(1);
        m.addView(t49Var, dve.t(op7.E1, op7.E1, 1, 0, 0, 0, 20));
        m.addView(textView, dve.t(-2, -2, 1, 0, 0, 0, 10));
        m.addView(textView2, dve.r(-2, -2, 1));
        addView(frameLayout, dve.e(-1, -1, op7.D1));
    }

    public static my0 J(wqb wqbVar, Context context, boolean z) {
        my0 h = mk9.h(1, wqbVar, context, false);
        LinearLayout j = mk9.j(context, 1);
        j.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        t49 t49Var = new t49(context);
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        t49Var.setImageResource(R.drawable.large_monetize);
        t49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int L = hm.L(80.0f);
        int i = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        t49Var.setBackground(K);
        asb.j(t49Var, K, M, null, wqbVar);
        j.addView(t49Var, dve.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        ht2.t(textView, 1, 20.0f);
        int i2 = brb.G6;
        asb.X(textView, i2, wqbVar);
        textView.setText(nd6.M0(z ? 2131752987 : 2131748111, null));
        j.addView(textView, dve.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        j.addView(new b6(context, R.drawable.msg_channel, nd6.M0(z ? 2131752996 : 2131748120, null), nd6.M0(z ? 2131752995 : 2131748119, null), wqbVar), dve.t(-1, -2, 49, 8, 0, 8, 16));
        j.addView(new b6(context, R.drawable.menu_feature_split, nd6.M0(z ? 2131752994 : 2131748118, null), nd6.M0(z ? 2131752993 : 2131748117, null), wqbVar), dve.t(-1, -2, 49, 8, 0, 8, 16));
        j.addView(new b6(context, R.drawable.menu_feature_withdrawals, nd6.M0(z ? 2131752992 : 2131748116, null), nd6.M0(z ? 2131752991 : 2131748115, null), wqbVar), dve.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        asb.h(brb.d7, wqbVar, view);
        j.addView(view, dve.n(1.0f / hm.p, -1, 55, 12, 0, 12, 0));
        gn gnVar = new gn(context);
        gnVar.setGravity(17);
        gnVar.setTextSize(1, 20.0f);
        gnVar.setTypeface(hm.o());
        asb.X(gnVar, i2, wqbVar);
        SpannableString spannableString = new SpannableString("💎");
        do2 do2Var = new do2(R.drawable.mini_gram_72, 0);
        do2Var.d = false;
        do2Var.I = 0.9f;
        do2Var.J = 0.9f;
        do2Var.b(gnVar.getPaint().getFontMetricsInt());
        do2Var.H = 0.9f;
        spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
        gnVar.setText(hm.G2(nd6.M0(z ? 2131752988 : 2131748112, null), spannableString, "💎"));
        j.addView(gnVar, dve.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        n86 n86Var = new n86(context, wqbVar);
        n86Var.setGravity(17);
        n86Var.setTextSize(1, 14.0f);
        asb.X(n86Var, i2, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        n86Var.setText(hm.X3(hm.S2(nd6.M0(z ? 2131752989 : 2131748113, null)), new zdc((byte) 8, context, z)));
        j.addView(n86Var, dve.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        c61 i3 = yqb.i(24, wqbVar, context, true);
        i3.i(nd6.M0(2131749270, null), false, true);
        i3.setOnClickListener(new rh(h, (byte) 2));
        j.addView(i3, dve.t(-1, 48, 55, 10, 25, 10, 14));
        h.O = j;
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
                do2 do2Var = new do2(R.drawable.mini_gram_72, 0);
                do2Var.d = false;
                do2Var.I = f;
                do2Var.J = f;
                do2Var.a(brb.o6);
                do2Var.b(textPaint.getFontMetricsInt());
                do2Var.H = 0.9f;
                spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
            } else {
                do2 do2Var2 = new do2(R.drawable.mini_gram_16, 0);
                do2Var2.d = false;
                do2Var2.I = f;
                do2Var2.J = f;
                do2Var2.s = f2;
                do2Var2.H = 0.95f;
                spannableString.setSpan(do2Var2, 0, spannableString.length(), 33);
            }
            u1.put(Integer.valueOf(i), spannableString);
        }
        return hm.I2(charSequence, spannableString, "TON");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, wqb wqbVar) {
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
        my0 h = mk9.h(1, wqbVar, context, false);
        LinearLayout j6 = mk9.j(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = nd6.M0(2131748083, null);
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
                M0 = nd6.M0(2131748085, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else {
                if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund)) {
                    return;
                }
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = nd6.M0(2131748084, null);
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
        um8.v(textView, 1, 18.0f);
        asb.X(textView, c < 0 ? brb.q7 : brb.l8, null);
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
        j6.addView(textView, dve.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        asb.X(textView2, brb.y6, wqbVar);
        if (z) {
            textView2.setText(nd6.M0(2131748080, null));
        } else if (j8 == j2) {
            textView2.setText(nd6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(nd6.Q(j8));
        } else {
            textView2.setText(nd6.Q(j8) + " - " + nd6.Q(j5));
        }
        byte b = 3;
        if (z2) {
            asb.X(textView2, brb.q7, wqbVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", nd6.M0(2131748081, null)));
        }
        j6.addView(textView2, dve.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        um8.v(textView3, 1, 14.0f);
        asb.X(textView3, brb.G6, wqbVar);
        textView3.setText(M0);
        j6.addView(textView3, dve.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int L = hm.L(28.0f);
            int L2 = hm.L(28.0f);
            int i2 = brb.Ti;
            ShapeDrawable c0 = brb.c0(L, L2, brb.v0(i2, wqbVar));
            wrb M = asb.M(i2);
            frameLayout.setBackground(c0);
            asb.j(frameLayout, c0, M, null, wqbVar);
            if (j < j2) {
                TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
                if (N0 == 0) {
                    r = "";
                    user = N0;
                } else {
                    r = N0.title;
                    user = N0;
                }
            } else {
                TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
                r = nec.r(Y1);
                user = Y1;
            }
            df0 df0Var = new df0(context);
            df0Var.setRoundRadius(hm.L(28.0f));
            rc0 rc0Var = new rc0((wqb) null);
            rc0Var.k(user);
            df0Var.g(user, rc0Var);
            frameLayout.addView(df0Var, dve.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            asb.X(textView4, brb.j5, wqbVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, dve.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            j6.addView(frameLayout, dve.t(-2, 28, 1, 42, 10, 42, 0));
        }
        c61 i3 = yqb.i(24, wqbVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                i3.i(nd6.M0(2131748082, null), false, true);
                i3.setOnClickListener(new tc1((Object) context, (Object) tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                j6.addView(i3, dve.t(-1, 48, 55, 18, 30, 18, 14));
                h.O = j6;
                h.show();
            }
        }
        i3.i(nd6.M0(2131747526, null), false, true);
        i3.setOnClickListener(new rh(h, b));
        j6.addView(i3, dve.t(-1, 48, 55, 18, 30, 18, 14));
        h.O = j6;
        h.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        FrameLayout frameLayout;
        ol1 ol1Var;
        ArrayList arrayList;
        boolean z = this.n1 == null;
        this.h1 = tL_payments_starsRevenueStats.usd_rate;
        c4b g0 = q4b.g0(tL_payments_starsRevenueStats.revenue_graph, nd6.M0(2131748122, null), 2, false);
        this.n1 = g0;
        if (g0 != null && (ol1Var = g0.d) != null && (arrayList = ol1Var.d) != null && !arrayList.isEmpty() && this.n1.d.d.get(0) != null) {
            ((nl1) this.n1.d.d.get(0)).g = brb.bk;
            this.n1.d.h = (float) ((1.0d / this.h1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.b1 && (frameLayout = this.Y0) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(r53.h).withEndAction(new nj1(this, (byte) 6)).start();
        }
        scc sccVar = this.X0;
        if (sccVar != null) {
            sccVar.g3.O(!z);
            if (z) {
                sccVar.x0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.b1 && this.o1 && ye7.f1().getBoolean("monetizationadshint", true)) {
            this.m0.showDialog(J(this.n0, getContext(), false));
            ye7.f1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        q4b q4bVar = this.m0;
        if (q4bVar != null) {
            Activity parentActivity = q4bVar.getParentActivity();
            int i = this.o0;
            TLRPC.User f = aec.h(i).f();
            if (parentActivity == null || f == null) {
                return;
            }
            long j = this.p0;
            if (z) {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = ye7.t1(i).k1(j);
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
                tL_payments_getStarsRevenueWithdrawalUrl.peer = ye7.t1(i).k1(j);
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                if (tL_inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new sj1((Object) this, (Object) twoStepVerificationActivity, (Object) parentActivity, z, (byte) 0));
        }
    }

    public final boolean H(float f, float f2) {
        return this.Y0.getVisibility() != 0 && c() && f >= 0.0f && f < ((float) getWidth()) && f2 >= getTabsTop() && f2 < ((float) getHeight());
    }

    public final void I(boolean z) {
        if (this.c1) {
            int i = this.o0;
            ku0 g = ku0.g(i);
            long j = this.p0;
            TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
            if (h != null) {
                hm.c3(new vj1(this, h, (byte) 0));
                return;
            }
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.peer = ye7.t1(i).k1(j);
            tL_payments_getStarsRevenueStats.dark = brb.I.o();
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new rj1(this, (byte) 2));
        }
    }

    public final void K() {
        fk1 fk1Var = this.a1;
        nj1 nj1Var = fk1Var.f;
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
        if (fk1Var.a() == a || nj1Var == null) {
            return;
        }
        fk1Var.e();
        nj1Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        gk1 gk1Var;
        int i;
        int i2;
        ncc nccVar;
        gk1 gk1Var2;
        int i3;
        jk1 jk1Var = this;
        gk1 gk1Var3 = jk1Var.r1;
        gk1 gk1Var4 = jk1Var.q1;
        jo joVar = jk1Var.z0;
        RelativeSizeSpan relativeSizeSpan = jk1Var.x0;
        jo joVar2 = jk1Var.y0;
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
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + jk1Var.Z0.format(d), joVar2.getPaint(), 0.9f, 0.0f, true));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
            }
            joVar2.setText(spannableStringBuilder);
            joVar.setText("≈" + dj0.h().e(j2, "USD"));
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
            if (joVar2 == null || joVar == null) {
                gk1Var = gk1Var3;
                i = 0;
            } else {
                gk1Var = gk1Var3;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(h2b.b1(false, TextUtils.concat("XTR ", h2b.H0(starsAmount, 0.8f, ' ')), 1.0f, null));
                int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf2 >= 0) {
                    spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                }
                jk1Var.D0 = starsAmount;
                jk1Var.E0.setText(spannableStringBuilder2);
                jk1Var.F0.setText("≈" + dj0.h().e((long) (jk1Var.h1 * starsAmount.amount * 100.0d), "USD"));
                jk1Var.K0.setVisibility(starsAmount.amount > 0 ? 0 : 8);
                if (jk1Var.M0) {
                    jk1Var.L0 = true;
                    long j5 = starsAmount.amount;
                    jk1Var.N0 = j5;
                    String l = Long.toString(j5);
                    wc wcVar = jk1Var.O0;
                    wcVar.setText(l);
                    wcVar.setSelection(wcVar.getText().length());
                    i = 0;
                    jk1Var.L0 = false;
                    yj1Var.setEnabled(jk1Var.N0 > 0);
                } else {
                    i = 0;
                }
                c61 c61Var = jk1Var.J0;
                if (c61Var != null) {
                    c61Var.setEnabled(starsAmount.amount > 0 ? 1 : i);
                }
                jk1Var.B0 = i4;
                oj1 oj1Var = jk1Var.f1;
                hm.r(oj1Var);
                oj1Var.run();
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
                    boolean z2 = f21.a;
                    i2 = 8;
                } else {
                    i2 = i;
                }
                yj1Var.setVisibility(i2);
            }
        }
        scc sccVar = jk1Var.X0;
        if (sccVar == null || (nccVar = sccVar.g3) == null) {
            return;
        }
        nccVar.O(true);
    }

    public View getTransactionTabs() {
        return this.a1.d;
    }

    @Override // rna, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        t1 = this;
        super.onAttachedToWindow();
        F();
    }

    @Override // rna, android.view.ViewGroup, android.view.View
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

    @Override // tqb
    public final void updateColors() {
        try {
            wc wcVar = this.O0;
            if (wcVar != null) {
                wcVar.setHandlesColor(brb.v0(brb.mg, this.n0));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
