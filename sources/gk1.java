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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gk1 extends ona implements tue {
    public static gk1 w1;
    public static HashMap x1;
    public final RelativeSizeSpan A0;
    public final xo B0;
    public final xo C0;
    public final k61 D0;
    public int E0;
    public final t1 F0;
    public xxc G0;
    public final xo H0;
    public final xo I0;
    public final wj1 J0;
    public final fn2[] K0;
    public final LinearLayout L0;
    public final k61 M0;
    public final du0 N0;
    public boolean O0;
    public boolean P0;
    public long Q0;
    public final yc R0;
    public c41 S0;
    public boolean T0;
    public int U0;
    public Runnable V0;
    public final ti8 W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final pgf a1;
    public final FrameLayout b1;
    public DecimalFormat c1;
    public final dk1 d1;
    public final boolean e1;
    public final boolean f1;
    public final j35 g1;
    public SpannableStringBuilder h1;
    public final nj1 i1;
    public double j1;
    public double k1;
    public a l1;
    public boolean m1;
    public boolean n1;
    public g4b o1;
    public final t4b p0;
    public g4b p1;
    public final wue q0;
    public g4b q1;
    public final int r0;
    public boolean r1;
    public final long s0;
    public final ek1 s1;
    public osd t0;
    public final ek1 t1;
    public int u0;
    public final ek1 u1;
    public final SpannableStringBuilder v0;
    public final mj1 v1;
    public final SpannableStringBuilder w0;
    public final SpannableStringBuilder x0;
    public final SpannableStringBuilder y0;
    public final t1 z0;

    public gk1(Activity activity, t4b t4bVar, int i, long j, wue wueVar, j35 j35Var, boolean z, boolean z2) {
        super(activity);
        this.G0 = zbi.b(0L);
        this.K0 = new fn2[1];
        this.O0 = false;
        this.P0 = true;
        this.T0 = true;
        this.U0 = -1;
        this.m1 = false;
        this.n1 = false;
        this.r1 = false;
        String M0 = rf6.M0(2131747985, null);
        ek1 ek1Var = new ek1();
        ek1Var.a = false;
        ek1Var.b = "TON";
        ek1Var.h = "XTR";
        ek1Var.c = M0;
        this.s1 = ek1Var;
        String M02 = rf6.M0(2131747984, null);
        ek1 ek1Var2 = new ek1();
        ek1Var2.a = false;
        ek1Var2.b = "TON";
        ek1Var2.h = "XTR";
        ek1Var2.c = M02;
        this.t1 = ek1Var2;
        String M03 = rf6.M0(2131747983, null);
        ek1 ek1Var3 = new ek1();
        ek1Var3.a = false;
        ek1Var3.b = "TON";
        ek1Var3.h = "XTR";
        ek1Var3.c = M03;
        this.u1 = ek1Var3;
        this.v1 = new mj1(this, (byte) 3);
        this.g1 = j35Var;
        this.e1 = z;
        this.f1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.c1 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.c1.setMaximumFractionDigits(12);
        this.c1.setGroupingUsed(false);
        this.p0 = t4bVar;
        this.q0 = wueVar;
        this.r0 = i;
        this.s0 = j;
        long j2 = -j;
        iqb O0 = gg7.w1(i).O0(Long.valueOf(j2));
        if (O0 != null) {
            this.u0 = O0.level;
        }
        gg7.w1(i).I0().j(j, new af2(this, (byte) 14));
        I(false);
        if (z) {
            gie gieVar = new gie();
            gieVar.dark = ave.I.o();
            gieVar.ton = true;
            gieVar.peer = gg7.w1(i).n1(j);
            lqb P0 = gg7.w1(i).P0(j2);
            if (P0 != null) {
                boolean z3 = P0.restricted_sponsored;
                this.m1 = z3;
                this.n1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(gieVar, new qj1(this, (byte) 1), null, null, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        }
        iqb O02 = gg7.w1(i).O0(Long.valueOf(j2));
        this.v0 = pm.I2(pm.S2(rf6.a0(null, null, 2131748000, 50), -1, 3, new zv0(t4bVar, activity, wueVar, (byte) 21), wueVar), true);
        this.w0 = pm.I2(pm.S2(rf6.M0(gg7.w1(i).r4.l3.f ? 2131748006 : 2131748004, null), -1, 3, new mj1(this, (byte) 0), null), true);
        byte b = 1;
        this.x0 = pm.I2(pm.S2(rf6.M0(z2 ? z ? 2131747980 : 2131747982 : 2131747978, null), -1, 3, new nj1(this, z2 ? z ? 2131747979 : 2131747981 : 2131747977, (byte) 0), wueVar), true);
        this.y0 = pm.I2(pm.S2(rf6.M0(gd2.V(O02) ? 2131747973 : 2131747972, null), -1, 0, new mj1(this, b), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new tm6(this, (byte) 15));
        this.W0 = new ti8((byte) 12, activity, this);
        dk1 dk1Var = new dk1(this, activity, i, j, t4bVar.getClassGuid(), new mj1(this, (byte) 2), wueVar);
        this.d1 = dk1Var;
        t1 t1Var = new t1((byte) 4, activity, false);
        this.z0 = t1Var;
        t1Var.setOrientation(1);
        int i2 = ave.X5;
        bwe.h(i2, wueVar, t1Var);
        t1Var.setPadding(0, 0, 0, pm.M(17.0f));
        xo xoVar = new xo(activity, false, true, true);
        this.B0 = xoVar;
        xoVar.setTypeface(pm.o());
        int i3 = ave.A6;
        bwe.U(xoVar, i3, wueVar);
        xoVar.setTextSize(pm.M(32.0f));
        xoVar.setGravity(17);
        this.A0 = new RelativeSizeSpan(0.6770833f);
        t1Var.addView(xoVar, g2i.t(-1, 38, 49, 22, 15, 22, 0));
        xo xoVar2 = new xo(activity, true, true, true);
        this.C0 = xoVar2;
        xoVar2.setGravity(17);
        int i4 = ave.s6;
        bwe.U(xoVar2, i4, wueVar);
        xoVar2.setTextSize(pm.M(14.0f));
        t1Var.addView(xoVar2, g2i.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        k61 k61Var = new k61(wueVar, activity, true);
        k61Var.setRoundRadius(24);
        this.D0 = k61Var;
        k61Var.setEnabled(gg7.w1(i).r4.l3.f);
        k61Var.i(rf6.M0(2131747952, null), false, true);
        k61Var.setVisibility(8);
        k61Var.setOnClickListener(new sc1((Object) this, (Object) t4bVar, (byte) 3));
        t1Var.addView(k61Var, g2i.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var2 = new t1((byte) 5, activity, false);
        this.F0 = t1Var2;
        t1Var2.setOrientation(1);
        bwe.h(i2, wueVar, t1Var2);
        t1Var2.setPadding(0, 0, 0, pm.M(17.0f));
        xo xoVar3 = new xo(activity, false, true, true);
        this.H0 = xoVar3;
        xoVar3.setTypeface(pm.o());
        bwe.U(xoVar3, i3, wueVar);
        xoVar3.setTextSize(pm.M(32.0f));
        xoVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        t1Var2.addView(xoVar3, g2i.t(-1, 38, 49, 22, 15, 22, 0));
        xo xoVar4 = new xo(activity, true, true, true);
        this.I0 = xoVar4;
        xoVar4.setGravity(17);
        bwe.U(xoVar4, i4, wueVar);
        xoVar4.setTextSize(pm.M(14.0f));
        t1Var2.addView(xoVar4, g2i.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        du0 du0Var = new du0((byte) 1, activity, this);
        this.N0 = du0Var;
        du0Var.setVisibility(8);
        du0Var.setText(rf6.M0(2131752896, null));
        du0Var.setLeftPadding(pm.M(36.0f));
        yc ycVar = new yc(activity, (byte) 2);
        this.R0 = ycVar;
        ycVar.setFocusable(false);
        bwe.X(ycVar, i3, wueVar);
        ycVar.setCursorSize(pm.M(20.0f));
        ycVar.setCursorWidth(1.5f);
        ycVar.setBackground(null);
        ycVar.setTextSize(1, 18.0f);
        ycVar.setMaxLines(1);
        int M = pm.M(16.0f);
        ycVar.setPadding(pm.M(6.0f), M, M, M);
        ycVar.setInputType(2);
        ycVar.setTypeface(Typeface.DEFAULT);
        bwe.C(ycVar, ave.fg, wueVar);
        bwe.l(ycVar, 36, ave.gg, wueVar);
        ycVar.setGravity(rf6.a0 ? (byte) 5 : (byte) 3);
        ycVar.setOnFocusChangeListener(new au0(this, (byte) 1));
        ycVar.addTextChangedListener(new u(this, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, g2i.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(ycVar, g2i.p(-1, -2, 1.0f, ws7.D1));
        du0Var.e(ycVar);
        du0Var.addView(linearLayout, g2i.e(-1, -2, 48));
        t1Var2.addView(du0Var, g2i.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.L0 = linearLayout2;
        linearLayout2.setOrientation(0);
        wj1 wj1Var = new wj1(wueVar, activity, true);
        wj1Var.setRoundRadius(24);
        this.J0 = wj1Var;
        wj1Var.setEnabled(false);
        wj1Var.i(rf6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        wj1Var.setVisibility(0);
        wj1Var.setOnClickListener(new ag((Object) this, i, (Object) t4bVar, (byte) 1));
        k61 k61Var2 = new k61(wueVar, activity, true);
        k61Var2.setRoundRadius(24);
        this.M0 = k61Var2;
        k61Var2.setEnabled(false);
        k61Var2.i(rf6.M0(2131747975, null), false, true);
        k61Var2.setOnClickListener(new zi(this, i, j, activity));
        linearLayout2.addView(wj1Var, g2i.p(-1, 48, 1.0f, ws7.D1));
        if (gd2.V(O02)) {
            linearLayout2.addView(new Space(activity), g2i.p(8, 48, 0.0f, ws7.D1));
            linearLayout2.addView(k61Var2, g2i.p(-1, 48, 1.0f, ws7.D1));
        }
        t1Var2.addView(linearLayout2, g2i.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        ycVar.setOnEditorActionListener(new bh(this, t4bVar, (byte) 1));
        this.i1 = new nj1(this, i, (byte) 2);
        byte b2 = 24;
        pgf pgfVar = new pgf(t4bVar, new d(this, b2), new uj1(this), new jn0(this, (byte) 23));
        this.a1 = pgfVar;
        wf2 wf2Var = new wf2((Object) this, (byte) 5);
        pgfVar.i3 = wf2Var;
        pgfVar.setLayoutManager(wf2Var);
        pgfVar.setClipToPadding(false);
        pgfVar.z1();
        pgfVar.setCaptureSectionsDecoratorAllowed(true);
        pgfVar.j3.r = false;
        v(pgfVar, new uj1(this));
        y(dk1Var, dk1Var.b, new jn0(b2));
        z(dk1Var.d);
        dk1Var.d.setLayoutParams(g2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (j35Var != null) {
            j35Var.b(pgfVar);
        }
        LinearLayout n = of4.n(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b1 = frameLayout;
        bwe.h(ave.U6, wueVar, frameLayout);
        frameLayout.addView(n, g2i.e(-2, -2, 17));
        d79 d79Var = new d79(activity);
        d79Var.setAutoRepeat(true);
        d79Var.f(R.raw.statistic_preload, ws7.E1, ws7.E1, null);
        d79Var.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        int i5 = ave.xj;
        bwe.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(rf6.M0(2131748413, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = ave.yj;
        bwe.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(rf6.M0(2131748412, null));
        textView2.setGravity(1);
        n.addView(d79Var, g2i.t(ws7.E1, ws7.E1, 1, 0, 0, 0, 20));
        n.addView(textView, g2i.t(-2, -2, 1, 0, 0, 0, 10));
        n.addView(textView2, g2i.r(-2, -2, 1));
        addView(frameLayout, g2i.e(-1, -1, ws7.D1));
    }

    public static sy0 J(wue wueVar, Context context, boolean z) {
        sy0 g = dd8.g(1, wueVar, context, false);
        LinearLayout j = dd8.j(context, 1);
        j.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        d79 d79Var = new d79(context);
        d79Var.setScaleType(ImageView.ScaleType.CENTER);
        d79Var.setImageResource(R.drawable.large_monetize);
        d79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pm.M(80.0f);
        int i = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        d79Var.setBackground(I);
        bwe.j(d79Var, I, M2, null, wueVar);
        j.addView(d79Var, g2i.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        os2.t(textView, 1, 20.0f);
        int i2 = ave.A6;
        bwe.X(textView, i2, wueVar);
        textView.setText(rf6.M0(z ? 2131752981 : 2131747990, null));
        j.addView(textView, g2i.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        j.addView(new c6(context, R.drawable.msg_channel, rf6.M0(z ? 2131752990 : 2131747999, null), rf6.M0(z ? 2131752989 : 2131747998, null), wueVar), g2i.t(-1, -2, 49, 8, 0, 8, 16));
        j.addView(new c6(context, R.drawable.menu_feature_split, rf6.M0(z ? 2131752988 : 2131747997, null), rf6.M0(z ? 2131752987 : 2131747996, null), wueVar), g2i.t(-1, -2, 49, 8, 0, 8, 16));
        j.addView(new c6(context, R.drawable.menu_feature_withdrawals, rf6.M0(z ? 2131752986 : 2131747995, null), rf6.M0(z ? 2131752985 : 2131747994, null), wueVar), g2i.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        bwe.h(ave.X6, wueVar, view);
        j.addView(view, g2i.n(1.0f / pm.p, -1, 55, 12, 0, 12, 0));
        on onVar = new on(context);
        onVar.setGravity(17);
        onVar.setTextSize(1, 20.0f);
        onVar.setTypeface(pm.o());
        bwe.X(onVar, i2, wueVar);
        SpannableString spannableString = new SpannableString("💎");
        fn2 fn2Var = new fn2(R.drawable.mini_gram_72, 0);
        fn2Var.d = false;
        fn2Var.L = 0.9f;
        fn2Var.M = 0.9f;
        fn2Var.b(onVar.getPaint().getFontMetricsInt());
        fn2Var.K = 0.9f;
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        onVar.setText(pm.L2(rf6.M0(z ? 2131752982 : 2131747991, null), spannableString, "💎"));
        j.addView(onVar, g2i.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        aa6 aa6Var = new aa6(context, wueVar);
        aa6Var.setGravity(17);
        aa6Var.setTextSize(1, 14.0f);
        bwe.X(aa6Var, i2, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        aa6Var.setText(pm.d4(pm.X2(rf6.M0(z ? 2131752983 : 2131747992, null)), new yhf(context, z, (byte) 8)));
        j.addView(aa6Var, g2i.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        k61 i3 = loa.i(24, wueVar, context, true);
        i3.i(rf6.M0(2131749190, null), false, true);
        i3.setOnClickListener(new mi(g, (byte) 2));
        j.addView(i3, g2i.t(-1, 48, 55, 10, 25, 10, 14));
        g.Q = j;
        return g;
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
                fn2 fn2Var = new fn2(R.drawable.mini_gram_72, 0);
                fn2Var.d = false;
                fn2Var.L = f;
                fn2Var.M = f;
                fn2Var.a(ave.i6);
                fn2Var.b(textPaint.getFontMetricsInt());
                fn2Var.K = 0.9f;
                spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
            } else {
                fn2 fn2Var2 = new fn2(R.drawable.mini_gram_16, 0);
                fn2Var2.d = false;
                fn2Var2.L = f;
                fn2Var2.M = f;
                fn2Var2.s = f2;
                fn2Var2.K = 0.95f;
                spannableString.setSpan(fn2Var2, 0, spannableString.length(), 33);
            }
            x1.put(Integer.valueOf(i), spannableString);
        }
        return pm.N2(charSequence, spannableString, "TON");
    }

    public final void E(rrd rrdVar) {
        FrameLayout frameLayout;
        ll1 ll1Var;
        ArrayList arrayList;
        boolean z = this.q1 == null;
        this.k1 = rrdVar.usd_rate;
        g4b n0 = t4b.n0(rrdVar.revenue_graph, rf6.M0(2131748001, null), 2, false);
        this.q1 = n0;
        if (n0 != null && (ll1Var = n0.d) != null && (arrayList = ll1Var.d) != null && !arrayList.isEmpty() && this.q1.d.d.get(0) != null) {
            ((kl1) this.q1.d.d.get(0)).g = ave.Tj;
            this.q1.d.h = (float) ((1.0d / this.k1) / 100.0d);
        }
        M(false, rrdVar.status);
        if (!this.e1 && (frameLayout = this.b1) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(t43.h).withEndAction(new mj1(this, (byte) 5)).start();
        }
        pgf pgfVar = this.a1;
        if (pgfVar != null) {
            pgfVar.j3.O(!z);
            if (z) {
                pgfVar.B0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.e1 && this.r1 && gg7.g1().getBoolean("monetizationadshint", true)) {
            this.p0.showDialog(J(this.q0, getContext(), false));
            gg7.g1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, t0c t0cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        hie hieVar;
        t4b t4bVar = this.p0;
        if (t4bVar != null) {
            Activity parentActivity = t4bVar.getParentActivity();
            int i = this.r0;
            s8d f = zhf.h(i).f();
            if (parentActivity == null || f == null) {
                return;
            }
            long j = this.s0;
            if (z) {
                hieVar = new hie();
                hieVar.ton = false;
                hieVar.peer = gg7.w1(i).n1(j);
                r0c r0cVar = t0cVar;
                if (t0cVar == null) {
                    r0cVar = new s0c();
                }
                hieVar.password = r0cVar;
                hieVar.flags |= 2;
                hieVar.amount = this.Q0;
            } else {
                hieVar = new hie();
                hieVar.ton = true;
                hieVar.peer = gg7.w1(i).n1(j);
                r0c r0cVar2 = t0cVar;
                if (t0cVar == null) {
                    r0cVar2 = new s0c();
                }
                hieVar.password = r0cVar2;
            }
            ConnectionsManager.getInstance(i).sendRequest(hieVar, new tj1((Object) this, (Object) twoStepVerificationActivity, (Object) parentActivity, z, (byte) 0));
        }
    }

    public final boolean H(float f, float f2) {
        return this.b1.getVisibility() != 0 && c() && f >= 0.0f && f < ((float) getWidth()) && f2 >= getTabsTop() && f2 < ((float) getHeight());
    }

    public final void I(boolean z) {
        if (this.f1) {
            int i = this.r0;
            qu0 g = qu0.g(i);
            long j = this.s0;
            rrd h = g.h(j, z);
            byte b = 2;
            if (h != null) {
                pm.h3(new xi1(this, h, b));
                return;
            }
            gie gieVar = new gie();
            gieVar.peer = gg7.w1(i).n1(j);
            gieVar.dark = ave.I.o();
            ConnectionsManager.getInstance(i).sendRequest(gieVar, new qj1(this, b));
        }
    }

    public final void K() {
        dk1 dk1Var = this.d1;
        mj1 mj1Var = dk1Var.h;
        boolean[] zArr = dk1Var.x;
        boolean a = dk1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    dk1Var.r.clear();
                    dk1Var.n = "";
                } else {
                    dk1Var.s.clear();
                    dk1Var.w = "";
                }
                zArr[i] = false;
                dk1Var.c(i);
            }
        }
        if (dk1Var.a() == a || mj1Var == null) {
            return;
        }
        dk1Var.e();
        mj1Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(boolean z, eyc eycVar) {
        ek1 ek1Var;
        int i;
        int i2;
        kgf kgfVar;
        ek1 ek1Var2;
        int i3;
        gk1 gk1Var = this;
        ek1 ek1Var3 = gk1Var.u1;
        ek1 ek1Var4 = gk1Var.t1;
        xo xoVar = gk1Var.C0;
        RelativeSizeSpan relativeSizeSpan = gk1Var.A0;
        xo xoVar2 = gk1Var.B0;
        ek1 ek1Var5 = gk1Var.s1;
        if (!z) {
            double d = gk1Var.k1;
            if (d == 0.0d) {
                return;
            }
            ek1Var5.g = true;
            xxc xxcVar = eycVar.available_balance;
            ek1Var5.i = xxcVar;
            ek1Var5.j = (long) (xxcVar.amount * d * 100.0d);
            int i4 = eycVar.next_withdrawal_at;
            wj1 wj1Var = gk1Var.J0;
            if (xoVar2 == null || xoVar == null) {
                ek1Var = ek1Var3;
                i = 0;
            } else {
                ek1Var = ek1Var3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n2b.j1(false, TextUtils.concat("XTR ", n2b.P0(xxcVar, 0.8f, ' ')), 1.0f, null));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                gk1Var.G0 = xxcVar;
                gk1Var.H0.setText(spannableStringBuilder);
                gk1Var.I0.setText("≈" + wj0.h().e((long) (gk1Var.k1 * xxcVar.amount * 100.0d), "USD"));
                gk1Var.N0.setVisibility(xxcVar.amount > 0 ? 0 : 8);
                if (gk1Var.P0) {
                    gk1Var.O0 = true;
                    long j = xxcVar.amount;
                    gk1Var.Q0 = j;
                    String l = Long.toString(j);
                    yc ycVar = gk1Var.R0;
                    ycVar.setText(l);
                    ycVar.setSelection(ycVar.getText().length());
                    i = 0;
                    gk1Var.O0 = false;
                    wj1Var.setEnabled(gk1Var.Q0 > 0);
                } else {
                    i = 0;
                }
                k61 k61Var = gk1Var.M0;
                if (k61Var != null) {
                    k61Var.setEnabled(xxcVar.amount > 0 ? 1 : i);
                }
                gk1Var.E0 = i4;
                nj1 nj1Var = gk1Var.i1;
                pm.r(nj1Var);
                nj1Var.run();
            }
            ek1Var5.f = "USD";
            ek1Var4.g = true;
            xxc xxcVar2 = eycVar.current_balance;
            ek1Var4.i = xxcVar2;
            double d2 = xxcVar2.amount;
            double d3 = gk1Var.k1;
            ek1Var4.j = (long) (d2 * d3 * 100.0d);
            ek1Var4.f = "USD";
            ek1 ek1Var6 = ek1Var;
            ek1Var6.g = true;
            ek1Var6.i = eycVar.overall_revenue;
            ek1Var6.j = (long) (r4.amount * d3 * 100.0d);
            ek1Var6.f = "USD";
            gk1Var.r1 = true;
            LinearLayout linearLayout = gk1Var.L0;
            if (linearLayout != null) {
                linearLayout.setVisibility(eycVar.withdrawal_enabled ? i : 8);
            }
            if (wj1Var != null) {
                if (eycVar.available_balance.amount <= 0) {
                    boolean z2 = n21.a;
                    i2 = 8;
                } else {
                    i2 = i;
                }
                wj1Var.setVisibility(i2);
            }
        } else {
            if (!gk1Var.e1) {
                return;
            }
            ek1Var5.a = true;
            long j2 = eycVar.available_balance.amount;
            ek1Var5.d = j2;
            double d4 = j2 / 1.0E9d;
            long j3 = (long) (gk1Var.j1 * d4 * 100.0d);
            ek1Var5.e = j3;
            if (gk1Var.c1 == null) {
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                decimalFormatSymbols.setDecimalSeparator('.');
                ek1Var2 = ek1Var3;
                DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                gk1Var.c1 = decimalFormat;
                decimalFormat.setMinimumFractionDigits(2);
                i3 = 6;
                gk1Var.c1.setMaximumFractionDigits(6);
                gk1Var.c1.setGroupingUsed(false);
            } else {
                ek1Var2 = ek1Var3;
                i3 = 6;
            }
            DecimalFormat decimalFormat2 = gk1Var.c1;
            if (d4 > 1.5d) {
                i3 = 2;
            }
            decimalFormat2.setMaximumFractionDigits(i3);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L("TON " + gk1Var.c1.format(d4), xoVar2.getPaint(), 0.9f, 0.0f, true));
            int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
            if (indexOf2 >= 0) {
                spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
            }
            xoVar2.setText(spannableStringBuilder2);
            xoVar.setText("≈" + wj0.h().e(j3, "USD"));
            ek1Var5.f = "USD";
            ek1Var4.a = true;
            long j4 = eycVar.current_balance.amount;
            ek1Var4.d = j4;
            gk1Var = this;
            double d5 = gk1Var.j1;
            ek1Var4.e = (long) ((j4 / 1.0E9d) * d5 * 100.0d);
            ek1Var4.f = "USD";
            ek1 ek1Var7 = ek1Var2;
            ek1Var7.a = true;
            long j5 = eycVar.overall_revenue.amount;
            ek1Var7.d = j5;
            ek1Var7.e = (long) ((j5 / 1.0E9d) * d5 * 100.0d);
            ek1Var7.f = "USD";
            gk1Var.r1 = true;
            gk1Var.D0.setVisibility((eycVar.available_balance.amount <= 0 || !eycVar.withdrawal_enabled) ? 8 : 0);
        }
        pgf pgfVar = gk1Var.a1;
        if (pgfVar == null || (kgfVar = pgfVar.j3) == null) {
            return;
        }
        kgfVar.O(true);
    }

    public View getTransactionTabs() {
        return this.d1.d;
    }

    @Override // ona, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        w1 = this;
        super.onAttachedToWindow();
        F();
    }

    @Override // ona, android.view.ViewGroup, android.view.View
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

    @Override // tue
    public final void updateColors() {
        try {
            yc ycVar = this.R0;
            if (ycVar != null) {
                ycVar.setHandlesColor(ave.u0(ave.gg, this.q0));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
