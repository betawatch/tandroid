// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import j$.util.Objects;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class bta extends nz0 implements fq7 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final nra A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public btc C2;
    public yh5 C3;
    public fva D2;
    public View D3;
    public n57 E2;
    public String F2;
    public kxc G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public osa M2;
    public boolean N2;
    public pra O2;
    public boolean P2;
    public zc9 Q2;
    public final long R1;
    public final int[] R2;
    public final qra S1;
    public xc S2;
    public final lr1 T1;
    public int T2;
    public final gk4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public vz4 W1;
    public final HashSet W2;
    public vz4 X1;
    public xd9 X2;
    public final ora Y1;
    public jm2 Y2;
    public final xsa Z1;
    public boolean Z2;
    public final nra a2;
    public v a3;
    public final x76 b2;
    public Float b3;
    public final rqe c2;
    public fsa c3;
    public final x76 d2;
    public ValueAnimator d3;
    public final e61 e2;
    public jm2 e3;
    public final e61 f2;
    public boolean f3;
    public boolean g2;
    public bvd g3;
    public mz4 h2;
    public mlf h3;
    public final FrameLayout i2;
    public u38 i3;
    public final x76 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public zsa n2;
    public View n3;
    public boolean o2;
    public kv8 o3;
    public final nra p2;
    public boolean p3;
    public final ec[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final cg2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final cg2 w2;
    public mqd w3;
    public boolean x2;
    public final jm2[] x3;
    public final nra y2;
    public final opa y3;
    public final TextView z2;
    public int z3;

    public bta(Context context, int i, long j, ave aveVar, View view) {
        super(context, (e) null, false, false, aveVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new fsa(0, 0);
        this.f3 = true;
        this.x3 = new jm2[1];
        this.y3 = new opa(this, (byte) 14);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, pm.M(82.0f) / (pm.q.y + pm.m));
        this.w = true;
        this.b = new nia((byte) 1, context, this);
        qra qraVar = new qra(this, context);
        this.S1 = qraVar;
        lr1 lr1Var = new lr1((byte) 9, context, this);
        this.T1 = lr1Var;
        lr1Var.setAdapter(new qo0((byte) 8, context, this));
        H2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = eve.b5;
        fwe.h(i2, aveVar, view2);
        FrameLayout.LayoutParams e = f2i.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(lr1Var, f2i.e(-1, -1, jq7.D1));
        G(i2);
        pm.F2(this.m1);
        qraVar.addView(this.m1, f2i.e(-1, -1, jq7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        nra nraVar = new nra(this, context, (byte) 0);
        this.a2 = nraVar;
        nraVar.setOrientation(1);
        nraVar.setPadding(pm.M(14.0f) + this.v0, pm.M(16.0f), pm.M(14.0f) + this.v0, pm.M(68.0f));
        qraVar.addView(nraVar, f2i.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        sr2.s(textView, 1, 40.0f);
        int i4 = eve.xi;
        fwe.X(textView, i4, aveVar);
        linearLayout.addView(textView, f2i.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        fwe.X(textView2, eve.t6, aveVar);
        linearLayout.addView(textView2, f2i.t(-1, 20, 1, 0, 3, 0, 0));
        nraVar.addView(linearLayout, f2i.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        x76 x76Var = new x76(context, aveVar);
        this.b2 = x76Var;
        int i5 = eve.k5;
        fwe.X(x76Var, i5, aveVar);
        x76Var.setTextSize(1, 12.0f);
        x76Var.setGravity(17);
        x76Var.setLineSpacing(pm.M(2.0f), 1.0f);
        fwe.G(x76Var, eve.Rc, aveVar);
        x76Var.setDisablePaddingsOffsetY(true);
        nraVar.addView(x76Var, f2i.t(-2, -2, 1, 4, -2, 4, 16));
        x76Var.setVisibility(8);
        rqe rqeVar = new rqe(context, aveVar);
        this.c2 = rqeVar;
        nraVar.addView(rqeVar, f2i.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        x76 x76Var2 = new x76(context, aveVar);
        this.d2 = x76Var2;
        fwe.X(x76Var2, i5, aveVar);
        x76Var2.setTextSize(1, 12.0f);
        x76Var2.setGravity(17);
        x76Var2.setLineSpacing(pm.M(2.0f), 1.0f);
        fwe.G(x76Var2, i4, aveVar);
        x76Var2.setDisablePaddingsOffsetY(true);
        x76Var2.setPadding(pm.M(5.0f), 0, pm.M(5.0f), 0);
        nraVar.addView(x76Var2, f2i.t(-2, -2, 1, 4, 2, 4, 8));
        x76Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = eve.c6;
        km9 W = eve.W(eve.u0(i6, aveVar), 21, 21);
        bwe M = fwe.M(i6);
        linearLayout2.setBackground(W);
        fwe.j(linearLayout2, W, null, M, aveVar);
        cg2 cg2Var = new cg2(24, aveVar, context);
        this.w2 = cg2Var;
        int i7 = eve.b7;
        int i8 = eve.d7;
        int i9 = eve.e7;
        cg2Var.b(i7, i8, i9);
        cg2Var.setDrawUnchecked(true);
        cg2Var.a(false, false);
        cg2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(cg2Var, f2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = eve.d5;
        fwe.X(textView3, i10, aveVar);
        s98.l(14.0f, 1, 2131750269, textView3, null);
        linearLayout2.addView(textView3, f2i.t(-2, -2, 16, 9, 0, 0, 0));
        nraVar.addView(linearLayout2, f2i.t(-2, -2, 1, 0, -4, 0, 4));
        bai.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new ppa(this, (byte) 21));
        linearLayout2.setVisibility(8);
        nra nraVar2 = new nra(this, context, (byte) 1);
        this.p2 = nraVar2;
        nraVar2.setOrientation(1);
        nraVar2.setPadding(pm.M(4.0f) + this.v0, pm.M(24.0f), pm.M(4.0f) + this.v0, pm.M(66.0f));
        qraVar.addView(nraVar2, f2i.e(-1, -1, 55));
        ec[] ecVarArr = {r9, r7, r7};
        this.q2 = ecVarArr;
        ec ecVar = new ec(aveVar, context, false);
        ecVar.a(R.drawable.menu_feature_unique, md6.M0(2131749731, null), md6.M0(2131749234, null));
        nraVar2.addView(ecVarArr[0], f2i.o(-1, -2));
        ec ecVar2 = new ec(aveVar, context, false);
        ecVar2.a(R.drawable.menu_feature_tradable, md6.M0(2131749725, null), md6.M0(2131749232, null));
        nraVar2.addView(ecVarArr[1], f2i.o(-1, -2));
        ec ecVar3 = new ec(aveVar, context, false);
        ecVar3.a(R.drawable.menu_wear, md6.M0(2131749229, null), md6.M0(2131749230, null));
        nraVar2.addView(ecVarArr[2], f2i.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = eve.X6;
        fwe.h(i11, aveVar, view3);
        nraVar2.addView(view3, f2i.n(1.0f / pm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        linearLayout3.setOrientation(0);
        km9 W2 = eve.W(eve.u0(i6, aveVar), 6, 6);
        bwe M2 = fwe.M(i6);
        linearLayout3.setBackground(W2);
        fwe.j(linearLayout3, W2, null, M2, aveVar);
        cg2 cg2Var2 = new cg2(24, aveVar, context);
        this.t2 = cg2Var2;
        cg2Var2.b(i7, i8, i9);
        cg2Var2.setDrawUnchecked(true);
        cg2Var2.a(false, false);
        cg2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(cg2Var2, f2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        fwe.X(textView4, i10, aveVar);
        s98.l(14.0f, 1, 2131750277, textView4, null);
        linearLayout3.addView(textView4, f2i.t(-2, -2, 16, 9, 0, 0, 0));
        nraVar2.addView(linearLayout3, f2i.t(-2, -2, 1, 0, 0, 0, 4));
        bai.b(linearLayout3, 0.025f, 1.5f);
        nra nraVar3 = new nra(this, context, (byte) 2);
        this.y2 = nraVar3;
        nraVar3.setOrientation(1);
        nraVar3.setPadding(pm.M(4.0f) + this.v0, pm.M(20.0f), pm.M(4.0f) + this.v0, pm.M(66.0f));
        qraVar.addView(nraVar3, f2i.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        fwe.X(textView5, i10, aveVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(pm.o());
        nraVar3.addView(textView5, f2i.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        fwe.X(textView6, i10, aveVar);
        textView6.setTextSize(1, 14.0f);
        s98.o(textView6, 17, null, 2131749700);
        nraVar3.addView(textView6, f2i.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(aveVar, context, false);
        ecVar4.a(R.drawable.menu_feature_unique, md6.M0(2131749706, null), md6.M0(2131749707, null));
        nraVar3.addView(r6[0], f2i.o(-1, -2));
        ec ecVar5 = new ec(aveVar, context, false);
        ecVar5.a(R.drawable.menu_feature_cover, md6.M0(2131749704, null), md6.M0(2131749705, null));
        nraVar3.addView(r6[1], f2i.o(-1, -2));
        ec ecVar6 = new ec(aveVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(R.drawable.menu_verification, md6.M0(2131749702, null), md6.M0(2131749703, null));
        nraVar3.addView(ecVarArr2[2], f2i.o(-1, -2));
        nra nraVar4 = new nra(this, context, (byte) 3);
        this.A2 = nraVar4;
        nraVar4.setOrientation(1);
        nraVar4.setPadding(pm.M(4.0f) + this.v0, pm.M(10.0f), pm.M(4.0f) + this.v0, pm.M(92.0f));
        qraVar.addView(nraVar4, f2i.e(-1, -1, 55));
        ec ecVar7 = new ec(aveVar, context, false);
        ecVar7.a(R.drawable.menu_feature_unique, md6.M0(2131749651, null), md6.M0(2131749652, null));
        nraVar4.addView(r7[0], f2i.o(-1, -2));
        ec ecVar8 = new ec(aveVar, context, false);
        ecVar8.a(R.drawable.menu_random, md6.M0(2131749649, null), md6.M0(2131749650, null));
        nraVar4.addView(r7[1], f2i.o(-1, -2));
        ec ecVar9 = new ec(aveVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(R.drawable.menu_feature_affect, md6.M0(2131749647, null), md6.M0(2131749648, null));
        nraVar4.addView(ecVarArr3[2], f2i.o(-1, -2));
        nraVar.setAlpha(1.0f);
        nraVar2.setAlpha(0.0f);
        nraVar3.setAlpha(0.0f);
        nraVar4.setAlpha(0.0f);
        xsa xsaVar = new xsa(context, aveVar, new opa(this, (byte) 15), new ppa(this, (byte) 22), new ppa(this, (byte) 23), new ppa(this, (byte) 24), new ppa(this, (byte) 25), new ppa(this, (byte) 26), new ppa(this, (byte) 27), new ppa(this, (byte) 28));
        this.Z1 = xsaVar;
        xsaVar.Q.c.setOnClickListener(new ppa(this, (byte) 18));
        int i12 = this.v0;
        xsaVar.setPadding(i12, 0, i12, 0);
        qraVar.addView(xsaVar, f2i.e(-1, -2, 55));
        nt ntVar = this.l1;
        this.I1 = true;
        ntVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        fwe.h(i2, aveVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        fwe.h(i11, aveVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, f2i.a(-1.0f, 1.0f / pm.p, 55));
        e61 g = dja.g(24, aveVar, context, true);
        this.e2 = g;
        g.i(md6.M0(2131747363, null), false, true);
        g.g(null, false);
        FrameLayout.LayoutParams d = f2i.d(-1, 48.0f, jq7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = pm.M(14.0f) + this.v0;
        d.rightMargin = pm.M(14.0f) + this.v0;
        frameLayout.addView(g, d);
        qraVar.addView(frameLayout, f2i.e(-1, 72, 87));
        e61 e61Var = new e61(aveVar, context, true);
        e61Var.setRoundRadius(24);
        e61Var.e();
        this.f2 = e61Var;
        e61Var.i(md6.M0(2131749601, null), false, true);
        e61Var.setVisibility(8);
        e61Var.setOnClickListener(new ppa(this, (byte) 19));
        FrameLayout.LayoutParams d2 = f2i.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(e61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        fwe.h(i2, aveVar, frameLayout2);
        x76 x76Var3 = new x76(context, null);
        this.j2 = x76Var3;
        x76Var3.setTextSize(1, 12.0f);
        fwe.X(x76Var3, i4, aveVar);
        fwe.G(x76Var3, i4, aveVar);
        x76Var3.setGravity(17);
        frameLayout2.addView(x76Var3, f2i.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        qraVar.addView(frameLayout2, f2i.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new uha(this, (byte) 4));
        linearLayout3.setOnClickListener(new ppa(this, (byte) 20));
        gk4 gk4Var = new gk4(context);
        this.U1 = gk4Var;
        qraVar.addView(gk4Var, f2i.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(pm.M(6.0f) + this.v0, 0, pm.M(6.0f) + this.v0, 0);
        qraVar.addView(frameLayout3, f2i.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        pm.F2(this.n1);
        qraVar.addView(this.n1, f2i.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        ora oraVar = new ora(context);
        this.Y1 = oraVar;
        qraVar.addView(oraVar, f2i.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        pm.o2(new tg9(oraVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean E1(int i, cwc cwcVar) {
        if (!ww7.p(cwcVar)) {
            return false;
        }
        us usVar = rd7.w1(i).r4;
        if (((kxc) cwcVar).fixed_sale) {
            return false;
        }
        return !usVar.s.f;
    }

    public static boolean G1(int i, long j) {
        return j >= 0 ? yhf.h(i).e() == j : lc2.w(5, rd7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean H1(int i, long j) {
        if (j >= 0) {
            return yhf.h(i).e() == j;
        }
        jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
        return O0 != null && O0.creator;
    }

    public static boolean J1(int i, kxc kxcVar) {
        if (kxcVar == null) {
            return false;
        }
        ylc ylcVar = kxcVar.owner_id;
        if (ylcVar == null) {
            ylcVar = kxcVar.host_id;
        }
        long n = pth.n(ylcVar);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(n));
            if (b2 != null) {
                xtb xtbVar = b2.emoji_status;
                return (xtbVar instanceof ztb) && ((ztb) xtbVar).collectible_id == kxcVar.id;
            }
        } else {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-n));
            if (O0 != null) {
                xtb xtbVar2 = O0.emoji_status;
                if ((xtbVar2 instanceof ztb) && ((ztb) xtbVar2).collectible_id == kxcVar.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(rqe rqeVar, String str, String str2, float f, float f2, ave aveVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return rqeVar.g(str, str2, null, null);
        }
        float M = pm.M(f);
        TextView kraVar = new kra(rqeVar.getContext(), M);
        kraVar.setTypeface(pm.r1("fonts/rmono.ttf"));
        int i = 0;
        kraVar.setTextSize(0, M);
        kraVar.setLineSpacing(pm.O(f2), 1.0f);
        fwe.X(kraVar, eve.A6, aveVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i2 = 0;
        while (i < str2.length()) {
            int i3 = i2 / 4;
            int i4 = i2 % 4;
            if (i2 > 0) {
                spannableStringBuilder.append((CharSequence) (i4 == 0 ? "\n" : " "));
            }
            int length = spannableStringBuilder.length();
            int i5 = i + 4;
            spannableStringBuilder.append((CharSequence) str2, i, Math.min(str2.length(), i5));
            if (((i3 + i4) & 1) == 1) {
                spannableStringBuilder.setSpan(new to4(eve.s6, aveVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        kraVar.setText(spannableStringBuilder);
        return rqeVar.d(kraVar, str);
    }

    public static void X0(rqe rqeVar, ewc ewcVar) {
        String M0;
        if (ewcVar instanceof swc) {
            M0 = md6.M0(2131750267, null);
        } else if (ewcVar instanceof wwc) {
            M0 = md6.M0(2131750260, null);
        } else if (!(ewcVar instanceof qwc)) {
            return;
        } else {
            M0 = md6.M0(2131750268, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        rqeVar.f(str, ewcVar.name, z1(ewcVar.rarity, numArr), null, numArr[0]);
    }

    public static void i2(e eVar) {
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        th0 th0Var = new th0();
        th0Var.a = true;
        T.showAsSheet(eVar, th0Var);
    }

    public static boolean l1(btc btcVar, btc btcVar2) {
        if (btcVar == btcVar2) {
            return true;
        }
        if (btcVar == null) {
            return false;
        }
        cwc cwcVar = btcVar.gift;
        cwc cwcVar2 = btcVar2.gift;
        if (cwcVar != cwcVar2) {
            return ((cwcVar instanceof kxc) && (cwcVar2 instanceof kxc)) ? cwcVar.id == cwcVar2.id : (cwcVar instanceof jxc) && (cwcVar2 instanceof jxc) && cwcVar.id == cwcVar2.id && btcVar.date == btcVar2.date;
        }
        return true;
    }

    public static SpannableStringBuilder l2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new jm2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new jm2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        pm.N2(spannableStringBuilder, spannableString, "👌");
        pm.N2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean m1(kxc kxcVar, kxc kxcVar2) {
        if (kxcVar == kxcVar2) {
            return true;
        }
        if (kxcVar != null) {
            return kxcVar.id == kxcVar2.id || TextUtils.equals(kxcVar.slug, kxcVar2.slug);
        }
        return false;
    }

    public static String o1(int i) {
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        md6 D0 = md6.D0();
        return md6.a0(null, null, 2131742030, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String t1(cwc cwcVar) {
        if (!(cwcVar instanceof kxc)) {
            return (!(cwcVar instanceof jxc) || TextUtils.isEmpty(cwcVar.title)) ? md6.M0(2131750070, null) : cwcVar.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((kxc) cwcVar).title);
        sb.append(" #");
        return tm6.n(r3.num, ',', sb);
    }

    public static String z1(kwc kwcVar, Integer[] numArr) {
        if (kwcVar instanceof pwc) {
            numArr[0] = -12539616;
            return md6.M0(2131749308, null);
        }
        if (kwcVar instanceof owc) {
            numArr[0] = -15619394;
            return md6.M0(2131749309, null);
        }
        if (kwcVar instanceof mwc) {
            numArr[0] = -6988581;
            return md6.M0(2131749311, null);
        }
        if (kwcVar instanceof nwc) {
            numArr[0] = -4229632;
            return md6.M0(2131749310, null);
        }
        if (!(kwcVar instanceof lwc)) {
            return "";
        }
        int i = ((lwc) kwcVar).permille;
        return i <= 0 ? "<0.1%" : fc.R0(i);
    }

    @Override // ny0
    public final boolean A() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return false;
        }
        return this.f0;
    }

    public final long A1() {
        if (this.G2 != null && this.H2) {
            long j = this.R1;
            if (j != 0) {
                return j;
            }
        }
        return yhf.h(this.a).e();
    }

    public final void A2(int i, Context context, boolean z) {
        LinearLayout j = s98.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pm.M(64.0f);
        int i2 = eve.xi;
        ShapeDrawable I = eve.I(M, eve.u0(i2, this.K0));
        bwe M2 = fwe.M(i2);
        ave aveVar = this.K0;
        frameLayout.setBackground(I);
        fwe.j(frameLayout, I, M2, null, aveVar);
        j.addView(frameLayout, f2i.t(64, 64, 49, 0, 6, 0, 0));
        p39 p39Var = new p39(context);
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        p39Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(p39Var, f2i.r(64, 64, 17));
        p39Var.d();
        TextView b = wdi.b(context, 20.0f, eve.A6, true, null);
        b.setGravity(17);
        b.setText(md6.M0(z ? 2131749871 : 2131749777, null));
        j.addView(b, f2i.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = wdi.b(context, 14.0f, eve.z6, false, null);
        b2.setGravity(17);
        b2.setText(md6.a0(null, null, z ? 2131749872 : 2131749778, md6.c0(Math.max(10, i))));
        j.addView(b2, f2i.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        alertDialog$Builder.o();
    }

    @Override // ny0
    public final boolean B(MotionEvent motionEvent) {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    public final kxc B1() {
        cwc r1 = r1();
        if (r1 instanceof kxc) {
            return (kxc) r1;
        }
        return null;
    }

    public final boolean B2() {
        byte b = 0;
        if (!ww7.p(B1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = md6.M0(2131749784, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131749376, null);
        if (f1()) {
            alertDialog$Builder.j(md6.M0(2131750312, null), new spa(this, b));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(md6.M0(2131747363, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        xc xcVar = new xc(this, (byte) 24);
        this.S2 = xcVar;
        return xcVar;
    }

    public final boolean C1(boolean z) {
        return (x1(z) == null && y1(z) == null) ? false : true;
    }

    public final boolean C2(kxc kxcVar) {
        if (!qm8.B(kxcVar) || TextUtils.isEmpty(kxcVar.gift_address) || TextUtils.isEmpty(kxcVar.owner_address) || ww7.p(kxcVar)) {
            return false;
        }
        c F = c.F(this.a);
        return c.b(kxcVar.owner_address, F.A()) || F.D().c(kxcVar.gift_address);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, w75 w75Var) {
        jie jieVar;
        i4c u1 = u1();
        if (u1 == null) {
            if (w75Var != null) {
                w75Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            oje ojeVar = new oje();
            ojeVar.keep_on_profile = this.B3;
            ojeVar.stargift = u1;
            ojeVar.tmp_password = bArr;
            jieVar = ojeVar;
        } else {
            jie jieVar2 = new jie();
            jieVar2.stargift = u1;
            jieVar2.tmp_password = bArr;
            jieVar = jieVar2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(jieVar, new mj1(this, w75Var, twoStepVerificationActivity, z));
    }

    public final void D2(boolean z, bf bfVar, o11 o11Var, Runnable runnable) {
        o11Var.d();
        yhf h = yhf.h(this.a);
        ofd ofdVar = h.y;
        if (ofdVar != null && ofdVar.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        ofd ofdVar2 = h.y;
        if (ofdVar2 == null) {
            a2(z, o11Var, runnable);
        } else {
            D1(ofdVar2.tmp_password, null, z, new w75(this, z, o11Var, runnable, bfVar));
        }
    }

    @Override // nz0
    public final int E0() {
        return pm.M(12.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E2(int i, boolean z, hu7 hu7Var) {
        int i2;
        yh5 yh5Var;
        osa osaVar;
        ValueAnimator valueAnimator = this.d3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d3 = null;
        }
        xsa xsaVar = this.Z1;
        if (i != 1) {
            pm.r(xsaVar.t0);
        }
        if (!this.f3) {
            this.b3 = Float.valueOf(this.S1.b());
        }
        fsa fsaVar = this.c3;
        this.c3 = new fsa(fsaVar == null ? (byte) 0 : fsaVar.b, i);
        xc xcVar = this.S2;
        int finalHeight = xsaVar.getFinalHeight();
        int p1 = p1();
        if (this.c3.d(1)) {
            FrameLayout frameLayout = this.k2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                xcVar.X(finalHeight, p1 + i2);
                if (this.c3.b == 0 && (osaVar = this.M2) != null) {
                    osaVar.c();
                }
                fsa fsaVar2 = this.c3;
                nra nraVar = this.A2;
                nra nraVar2 = this.y2;
                nra nraVar3 = this.p2;
                nra nraVar4 = this.a2;
                if (z) {
                    fsaVar2.c = 1.0f;
                    P1();
                    nraVar4.setVisibility(i == 0 ? 0 : 8);
                    nraVar3.setVisibility(i == 1 ? 0 : 8);
                    nraVar2.setVisibility(i == 2 ? 0 : 8);
                    nraVar.setVisibility(i != 3 ? 8 : 0);
                    G2();
                    if (hu7Var != null) {
                        hu7Var.run();
                    }
                } else {
                    nraVar4.setVisibility(fsaVar2.b(0) ? 0 : 8);
                    nraVar3.setVisibility(this.c3.b(1) ? 0 : 8);
                    nraVar2.setVisibility(this.c3.b(2) ? 0 : 8);
                    nraVar.setVisibility(this.c3.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.d3 = ofFloat;
                    ofFloat.addUpdateListener(new vx9(this, (byte) 16));
                    this.d3.addListener(new ira(this, i, hu7Var));
                    this.d3.setInterpolator(q33.h);
                    this.d3.setDuration(320L);
                    this.d3.start();
                    fsa fsaVar3 = this.c3;
                    vf0[] vf0VarArr = xsaVar.d;
                    byte b = fsaVar3.a;
                    byte b2 = fsaVar3.b;
                    if (b != b2) {
                        n39 x = vf0VarArr[b].getImageReceiver().x();
                        n39 x2 = vf0VarArr[b2].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                    }
                }
                yh5Var = this.C3;
                if (yh5Var == null) {
                    yh5Var.f(true);
                    this.C3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        xcVar.X(finalHeight, p1 + i2);
        if (this.c3.b == 0) {
            osaVar.c();
        }
        fsa fsaVar22 = this.c3;
        nra nraVar5 = this.A2;
        nra nraVar22 = this.y2;
        nra nraVar32 = this.p2;
        nra nraVar42 = this.a2;
        if (z) {
        }
        yh5Var = this.C3;
        if (yh5Var == null) {
        }
    }

    @Override // nz0
    public final CharSequence F0() {
        return this.U2;
    }

    public final boolean F1(kxc kxcVar) {
        if (kxcVar != null && !TextUtils.isEmpty(kxcVar.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                ylc ylcVar = kxcVar.host_id;
                return ylcVar != null && pth.n(ylcVar) == yhf.h(this.a).e();
            }
            if (c.b(kxcVar.owner_address, A) || F.D().c(kxcVar.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void F2(boolean z) {
        bta btaVar;
        int i;
        int i2;
        kxc B1 = B1();
        if (B1 == null) {
            return;
        }
        rd7.g1().edit().putInt("statusgiftpage", 3).apply();
        boolean J1 = J1(this.a, B1());
        boolean z2 = !J1;
        boolean J12 = J1(this.a, B1());
        e61 e61Var = this.e2;
        if (J12) {
            rd7.w1(this.a).z5(q1(), new aub(), null, null);
            btaVar = this;
        } else {
            long q1 = q1();
            if (q1 >= 0) {
                if (!yhf.h(this.a).p()) {
                    w31 P = j().P(R.raw.star_premium_2, pm.S2(md6.M0(2131750303, null), -1, 2, new opa(this, (byte) 6), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                rd7 w1 = rd7.w1(this.a);
                e61Var.setLoading(true);
                rd7.w1(this.a).I0().B(q1, new rbf((Object) this, (Object) w1, q1, (byte) 8));
                return;
            }
            btaVar = this;
            cub cubVar = new cub();
            cubVar.collectible_id = B1.id;
            rd7.w1(btaVar.a).z5(btaVar.q1(), cubVar, B1, null);
        }
        zz8 zz8Var = btaVar.Z1.M[1];
        if (J1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750305;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750302;
        }
        zz8Var.a(i, md6.M0(i2, null), true);
        if (btaVar.x2) {
            btaVar.dismiss();
            return;
        }
        hu7 hu7Var = new hu7((Object) btaVar, z2, (byte) 16);
        if (btaVar.c3.c(0)) {
            hu7Var.run();
        } else {
            btaVar.E2(0, true, hu7Var);
        }
        e61Var.i(md6.M0(2131747363, null), !btaVar.f3, true);
        e61Var.g(null, !btaVar.f3);
        e61Var.setOnClickListener(new ppa(btaVar, (byte) 10));
    }

    public final void G2() {
        FrameLayout frameLayout = this.k2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.m2;
        FrameLayout frameLayout3 = this.i2;
        if (visibility != 0) {
            frameLayout3.setTranslationY(0.0f);
            frameLayout.setTranslationY(0.0f);
            frameLayout2.setTranslationY(0.0f);
        } else {
            frameLayout3.setTranslationY(this.c3.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.c3.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.c3.a(1) * (-frameLayout.getMeasuredHeight()));
        }
    }

    public final void H2() {
        boolean C1 = C1(false);
        lr1 lr1Var = this.T1;
        lr1Var.setPosition(C1 ? 1 : 0);
        lr1Var.D(false);
        if (this.D2 == null || C1(true) || this.D2.e() >= this.D2.c()) {
            return;
        }
        this.D2.a();
    }

    public final boolean I1(kxc kxcVar) {
        if (!qm8.B(kxcVar) || !ww7.p(kxcVar)) {
            return false;
        }
        if (kxcVar.my_sale || this.g3 != null) {
            return true;
        }
        ylc ylcVar = kxcVar.host_id;
        if (ylcVar == null || pth.n(ylcVar) != yhf.h(this.a).e()) {
            return !TextUtils.isEmpty(kxcVar.owner_address) && c.b(kxcVar.owner_address, c.F(this.a).A());
        }
        return true;
    }

    public final void I2() {
        kxc B1 = B1();
        bvd bvdVar = this.g3;
        LinearLayout linearLayout = this.v2;
        if (bvdVar == null || B1 == null) {
            linearLayout.setVisibility(8);
            return;
        }
        this.b2.setVisibility(8);
        this.d2.setVisibility(8);
        linearLayout.setVisibility(0);
        this.w2.a(B1.host_id != null, linearLayout.isAttachedToWindow());
    }

    public final bvd J2() {
        bvd bvdVar = this.g3;
        if (bvdVar != null) {
            return bvdVar;
        }
        kxc B1 = B1();
        if (C2(B1)) {
            return c.F(this.a).g(B1);
        }
        return null;
    }

    public final void K1(csd csdVar) {
        kxc kxcVar = (kxc) csdVar.gift;
        this.G2 = kxcVar;
        o2(kxcVar, false, null, null);
        super.show();
    }

    public final void L1(bf bfVar, n57 n57Var) {
        bfVar.dismiss();
        this.J2 = true;
        m2(n57Var, null);
        super.show();
    }

    public final void M1(bf bfVar, btc btcVar) {
        if (btcVar != null) {
            bfVar.dismiss();
            this.L2 = true;
            n2(btcVar, null);
            super.show();
            return;
        }
        bfVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            w31 Q = d41.b0(T).Q(R.raw.error, 36, md6.M0(2131748158, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void N1(long j) {
        kxc B1 = B1();
        if (this.e2.U || B1 == null || E1(this.a, B1) || I1(B1)) {
            return;
        }
        if (ww7.p(B1) && !rd7.w1(this.a).r4.D0.f) {
            e T = LaunchActivity.T();
            dismiss();
            if (T != null) {
                T.presentFragment(new epe());
                return;
            }
            return;
        }
        if (ww7.p(B1)) {
            if (this.G2 == null || !this.H2 || j == yhf.h(this.a).e()) {
                a1(B1, j, null, true, null);
                return;
            }
            uy4 uy4Var = new uy4(getContext(), this.K0, B1, j);
            uy4Var.E1 = new un1((Object) this, (Object) uy4Var, (Object) B1, j, (byte) 9);
            uy4Var.show();
            return;
        }
        xk xkVar = B1.resale_ton_only ? xk.b : xk.a;
        if (this.G2 == null || !this.H2 || j == yhf.h(this.a).e()) {
            this.e2.setLoading(true);
            nva.u(this.a, xkVar).E(B1, j, null, true, new jqa(this, null, xkVar, B1, j, null, true));
        } else {
            uy4 uy4Var2 = new uy4(getContext(), this.K0, B1, j);
            uy4Var2.E1 = new cp1(this, uy4Var2, B1, j, xkVar, (byte) 2);
            uy4Var2.show();
        }
    }

    public final void O1() {
        v vVar = this.a3;
        if (vVar != null && !vVar.L) {
            vVar.dismiss();
        }
        String v1 = v1();
        v vVar2 = new v(this, getContext(), v1, v1, this.K0);
        this.a3 = vVar2;
        vVar2.m2 = new dk8(this, (byte) 22);
        vVar2.show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0088, code lost:
    
        if (org.telegram.tgnet.TLObject.hasFlag(r8.flags, 65536) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00bb, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
    
        if (((gcc) r6).can_craft_at > 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (r6.can_craft_at > 0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P1() {
        kxc B1;
        ora oraVar = this.Y1;
        qra qraVar = this.S1;
        this.a2.setAlpha(this.c3.a(0));
        this.p2.setAlpha(this.c3.a(1));
        this.y2.setAlpha(this.c3.a(2));
        this.A2.setAlpha(this.c3.a(3));
        FrameLayout frameLayout = this.i2;
        frameLayout.setAlpha(1.0f - this.c3.a(4));
        xsa xsaVar = this.Z1;
        xsaVar.d(this.c3);
        ImageView imageView = xsaVar.V;
        if (this.c3.c(0) && (B1 = B1()) != null && !B1.crafted) {
            if (rd7.w1(this.a).r4.D0.f) {
                bvd J2 = J2();
                c[] cVarArr = c.U;
                if (J2 != null) {
                    cwc cwcVar = J2.gift;
                    if (cwcVar instanceof kxc) {
                        if (!cwcVar.crafted) {
                        }
                    }
                }
            }
            if (H1(this.a, pth.n(B1.owner_id))) {
                n57 n57Var = this.E2;
                if (n57Var != null) {
                    a9c a9cVar = n57Var.k;
                    if (a9cVar != null) {
                        b9c b9cVar = a9cVar.action;
                        if (b9cVar instanceof gcc) {
                        }
                    }
                } else {
                    btc btcVar = this.C2;
                    if (btcVar != null) {
                        if (btcVar.gift instanceof kxc) {
                        }
                    }
                }
                imageView.setVisibility(r6);
                oraVar.setAlpha(this.c3.a(0) * Utilities.l(pm.B1(qraVar.b() - oraVar.getHeight(), 0.0f, pm.M(32.0f))));
                qraVar.c();
                qraVar.invalidate();
                frameLayout.setVisibility(this.c3.c(4) ? 8 : 0);
                G2();
            }
        }
        int i = 8;
        imageView.setVisibility(i);
        oraVar.setAlpha(this.c3.a(0) * Utilities.l(pm.B1(qraVar.b() - oraVar.getHeight(), 0.0f, pm.M(32.0f))));
        qraVar.c();
        qraVar.invalidate();
        frameLayout.setVisibility(this.c3.c(4) ? 8 : 0);
        G2();
    }

    @Override // nz0
    public final boolean Q0() {
        return false;
    }

    public final void Q1(bvb bvbVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        if (getContext() == null) {
            return;
        }
        if (bvbVar == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            d41.d0("NULL_ERROR");
            return;
        }
        byte b = 0;
        if (!"PASSWORD_MISSING".equals(bvbVar.text) && !bvbVar.text.startsWith("PASSWORD_TOO_FRESH_") && !bvbVar.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(bvbVar.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new ywd(), new tpa(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(bvbVar.text) || "WALLET_UNAVAILABLE".equals(bvbVar.text))) {
                ww7.w(getContext(), this.a, this.K0, null, bvbVar.text, null);
                return;
            }
            String str = bvbVar.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                d41.c0(bvbVar);
                return;
            } else {
                dja.u(null, 2131750605, d41.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = md6.M0(2131749766, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = eve.d5;
        fwe.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((md6.a0 ? 5 : 3) | 48);
        textView.setText(pm.X2(md6.M0(2131749770, null)));
        linearLayout.addView(textView, f2i.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        fwe.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((md6.a0 ? 5 : 3) | 48);
        textView2.setText(pm.X2(md6.M0(2131749769, null)));
        if (md6.a0) {
            linearLayout2.addView(textView2, f2i.o(-1, -2));
            linearLayout2.addView(imageView, f2i.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, f2i.o(-2, -2));
            linearLayout2.addView(textView2, f2i.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
        fwe.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        fwe.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((md6.a0 ? 5 : 3) | 48);
        textView3.setText(pm.X2(md6.M0(2131749768, null)));
        if (md6.a0) {
            linearLayout3.addView(textView3, f2i.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, f2i.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, f2i.o(-2, -2));
            linearLayout3.addView(textView3, f2i.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(bvbVar.text)) {
            alertDialog$Builder.j(md6.M0(2131749765, null), new d7a(this, (byte) 17));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            fwe.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            s98.o(textView4, (md6.a0 ? i : 3) | 48, null, 2131749767);
            linearLayout.addView(textView4, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(md6.M0(2131747363, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(bfVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    public final void R1() {
        kxc B1 = B1();
        if (B1 == null) {
            return;
        }
        if (!ww7.B(B1)) {
            oxa.r1(getContext(), this.a, B1, new vpa(this, B1, (byte) 0), this.K0);
        } else if (f1()) {
            W1();
        } else {
            ww7.w(getContext(), this.a, this.K0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(B1.fixed_sale));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S1() {
        int i;
        CharSequence V;
        kxc kxcVar;
        long j;
        String str;
        String str2;
        ArrayList arrayList;
        String str3;
        long j2;
        String str4;
        bvd bvdVar;
        String str5;
        mlf mlfVar = this.h3;
        if (mlfVar != null) {
            i = ((e) ((szf) mlfVar.d)).currentAccount;
            if (!u1g.G(i, ((kxc) mlfVar.b).slug)) {
                mlf mlfVar2 = this.h3;
                u1g u1gVar = ((szf) mlfVar2.d).s0;
                if (u1gVar == null || (bvdVar = (bvd) mlfVar2.c) == null || (str5 = bvdVar.address) == null || !str5.equals(u1gVar.T0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    d41 j3 = j();
                    ave aveVar = this.K0;
                    kxc B1 = B1();
                    ArrayList arrayList2 = new ArrayList((Set) rd7.w1(i2).r4.G0.g);
                    if (arrayList2.isEmpty()) {
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    boolean z = 0;
                    int i3 = 0;
                    while (i3 < size) {
                        int i4 = i3 + 1;
                        String str6 = (String) arrayList2.get(i3);
                        String str7 = "[^\\p{L}\\p{N}]";
                        String replaceAll = str6.replaceAll("[^\\p{L}\\p{N}]", "");
                        Locale locale = Locale.ROOT;
                        String lowerCase = replaceAll.toLowerCase(locale);
                        if (B1 == null || (str4 = B1.title) == null || !lowerCase.equals(str4.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase(locale))) {
                            nva v = nva.v(i2, z);
                            v.U();
                            ArrayList arrayList4 = v.H;
                            int size2 = arrayList4.size();
                            ArrayList arrayList5 = arrayList4;
                            int i5 = z;
                            while (i5 < size2) {
                                Object obj = arrayList5.get(i5);
                                int i6 = i5 + 1;
                                kxcVar = B1;
                                cwc cwcVar = (cwc) obj;
                                if (cwcVar != null) {
                                    arrayList = arrayList5;
                                    String str8 = cwcVar.title;
                                    if (str8 != null) {
                                        str2 = str7;
                                        if (lowerCase.equals(str8.replaceAll(str7, "").toLowerCase(Locale.ROOT))) {
                                            str3 = cwcVar.title;
                                            j2 = cwcVar.id;
                                        }
                                    } else {
                                        str2 = str7;
                                    }
                                } else {
                                    str2 = str7;
                                    arrayList = arrayList5;
                                }
                                arrayList5 = arrayList;
                                B1 = kxcVar;
                                str7 = str2;
                                i5 = i6;
                            }
                            kxcVar = B1;
                            j = 0;
                            str = null;
                            if (str != null) {
                                str = str6.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
                            }
                            String str9 = str;
                            SpannableString spannableString = new SpannableString(str9);
                            spannableString.setSpan(new jra(new boolean[1], i2, context, aveVar, j, str9, str6), 0, spannableString.length(), 33);
                            arrayList3.add(spannableString);
                            z = 0;
                            i3 = i4;
                            B1 = kxcVar;
                        } else {
                            str3 = B1.title;
                            j2 = B1.gift_id;
                            kxcVar = B1;
                        }
                        str = str3;
                        j = j2;
                        if (str != null) {
                        }
                        String str92 = str;
                        SpannableString spannableString2 = new SpannableString(str92);
                        spannableString2.setSpan(new jra(new boolean[1], i2, context, aveVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        B1 = kxcVar;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = md6.V(null, null, 2131742450, objArr);
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        int i8 = 0;
                        for (int i9 = 1; i8 < arrayList3.size() - i9; i9 = 1) {
                            if (i8 > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            spannableStringBuilder.append((CharSequence) arrayList3.get(i8));
                            i8++;
                        }
                        V = md6.V(null, null, 2131742451, spannableStringBuilder, b50.g(1, arrayList3));
                    }
                    w31 N = j3.N(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    c31 c31Var = N.e;
                    if (c31Var instanceof e31) {
                        TextView textView = ((e31) c31Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    N.j();
                    return;
                }
            }
            mlf mlfVar3 = this.h3;
            dismiss();
            Objects.requireNonNull(mlfVar3);
            pm.i3(new j1a(mlfVar3, (byte) 29), 250L);
        }
    }

    public final void T1() {
        if (yhf.h(this.a).p() && (J1(this.a, B1()) || this.Z2)) {
            F2(false);
            return;
        }
        kxc B1 = B1();
        if (B1 == null) {
            return;
        }
        ylc ylcVar = B1.owner_id;
        if (ylcVar == null) {
            ylcVar = B1.host_id;
        }
        long n = pth.n(ylcVar);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.z2.setText(md6.a0(null, null, 2131749699, tm6.n(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131749701, null));
        if (!yhf.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            jm2 jm2Var = this.Y2;
            if (jm2Var == null) {
                jm2Var = new jm2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = jm2Var;
            }
            spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        e61 e61Var = this.e2;
        e61Var.i(spannableStringBuilder, true, true);
        e61Var.g(null, true);
        e61Var.setOnClickListener(new ppa(this, (byte) 7));
        this.Z1.setWearPreview(rd7.w1(this.a).f2(n));
        E2(2, true, null);
    }

    public final d41 U0() {
        ey0 ey0Var = this.c;
        w31.a(ey0Var, new mra(this, ey0Var));
        return new d41(ey0Var, this.K0);
    }

    public final void U1(boolean z) {
        int i;
        n57 n57Var = this.E2;
        byte b = 0;
        if (n57Var != null) {
            a9c a9cVar = n57Var.k;
            if (a9cVar != null) {
                b9c b9cVar = a9cVar.action;
                if (b9cVar instanceof gcc) {
                    i = ((gcc) b9cVar).can_craft_at;
                }
            }
            i = 0;
        } else {
            btc btcVar = this.C2;
            if (btcVar != null) {
                i = btcVar.can_craft_at;
            }
            i = 0;
        }
        byte b2 = 1;
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder.a.V = md6.M0(2131749643, null);
            alertDialog$Builder.a.X = md6.a0(null, null, 2131749644, md6.x(i, true));
            b50.v(null, 2131747363, alertDialog$Builder, null);
            return;
        }
        kxc B1 = B1();
        if (B1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(B1.gift_address) && !rd7.w1(this.a).r4.z.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = md6.M0(2131749658, null);
            alertDialog$Builder2.a.X = md6.M0(2131749659, null);
            b50.v(null, 2131747363, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, B1.gift_id, vci.b(B1), B1.title);
            if (c1()) {
                dsa dsaVar = this.Z1.Q;
                kxc B12 = B1();
                if (B12 == null) {
                    dsaVar.getClass();
                } else {
                    int i2 = 0;
                    while (true) {
                        bsa[] bsaVarArr = dsaVar.n;
                        if (i2 >= bsaVarArr.length) {
                            break;
                        }
                        bsa bsaVar = bsaVarArr[i2];
                        cwc cwcVar = bsaVar.r;
                        if (cwcVar == null) {
                            cwcVar = null;
                        }
                        if (cwcVar == null) {
                            bsaVar.a(B12, true);
                            break;
                        }
                        i2++;
                    }
                    dsaVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new eqa(this, b2));
        if (this.X2 == null) {
            xd9 xd9Var = new xd9(this.a, B1.gift_id);
            this.X2 = xd9Var;
            xd9Var.a();
        }
        this.Z1.Q.setOnAddGift(new vpa(this, B1, (byte) 2));
        this.Z1.Q.setOnClose(new fra(this, b));
        this.Z1.Q.setOnPendingTap(new fra(this, b2));
        E2(4, true, null);
    }

    public final void V1(long j) {
        byte b = 0;
        if (j <= 0 || !hif.c(rd7.w1(this.a).c2(j))) {
            new h05(getContext(), this.a, j, null, new ypa(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, pm.X2(md6.a0(null, null, 2131743093, pth.s(j)))).k(false);
        }
    }

    public final void W0(ewc ewcVar) {
        String M0;
        char c;
        osa osaVar;
        Runnable runnable;
        Runnable mr8Var;
        byte b = 0;
        byte b2 = 1;
        if (ewcVar instanceof swc) {
            M0 = md6.M0(2131750267, null);
            c = 2;
        } else if (ewcVar instanceof wwc) {
            M0 = md6.M0(2131750260, null);
            c = 1;
        } else {
            if (!(ewcVar instanceof qwc)) {
                return;
            }
            M0 = md6.M0(2131750268, null);
            c = 0;
        }
        if (this.N2 || ((osaVar = this.M2) != null && osaVar.o)) {
            tsa tsaVar = new tsa(getContext(), this.K0, new eqa(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            rqe rqeVar = this.c2;
            tableRow.addView(new qqe(rqeVar, M0), layoutParams);
            tableRow.addView(new oqe(rqeVar, tsaVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            rqeVar.addView(tableRow);
            osa osaVar2 = this.M2;
            if (osaVar2 != null) {
                if (c == 0) {
                    osaVar2.d = tsaVar;
                }
                if (c == 1) {
                    osaVar2.c = tsaVar;
                }
                if (c == 2) {
                    osaVar2.b = tsaVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        a61[] a61VarArr = new a61[1];
        Integer[] numArr = new Integer[1];
        String z1 = z1(ewcVar.rarity, numArr);
        boolean z = this.Q2 != null && (r1() instanceof kxc);
        if (z) {
            mr8Var = new npa(this, ewcVar, b2);
        } else {
            if (!(ewcVar.rarity instanceof lwc)) {
                runnable = null;
                TableRow f = this.c2.f(M0, ewcVar.name, z1, runnable, numArr[0]);
                a61VarArr[0] = (a61) ((oqe) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof oqe) {
                    oqe oqeVar = (oqe) childAt;
                    if (oqeVar.getChildCount() > 0 && (oqeVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) oqeVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (b61 b61Var : (b61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), b61.class)) {
                                b61Var.n = pm.M(1.0f);
                                int u0 = eve.u0(eve.C6, this.K0);
                                Integer num = b61Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(u0);
                                    b61Var.f = num;
                                }
                                b61Var.h = num.intValue() == u0 ? 0.12f : 0.14f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new vqa(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), pm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    c91 c91Var = new c91(getContext(), eve.u0(eve.C6, this.K0));
                    c91Var.setContentDescription(md6.M0(2131749611, null));
                    c91Var.setOnClickListener(new baa(f, (byte) 8));
                    bai.b(c91Var, 0.15f, 1.5f);
                    viewGroup.addView(c91Var, f2i.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new ll3(runnable, (byte) 10));
                return;
            }
            mr8Var = new mr8((Object) this, (Object) zArr, (Object) ewcVar, (Object) a61VarArr, (byte) 29);
        }
        runnable = mr8Var;
        TableRow f2 = this.c2.f(M0, ewcVar.name, z1, runnable, numArr[0]);
        a61VarArr[0] = (a61) ((oqe) f2.getChildAt(1)).getChildAt(0);
        if (z) {
        }
    }

    public final void W1() {
        kxc B1 = B1();
        byte b = 1;
        if (B1 == null || !B1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = md6.M0(2131750142, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131749515, null);
            alertDialog$Builder.j(md6.M0(2131750312, null), new spa(this, b));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (f1()) {
            bx7 bx7Var = new bx7(this.a, this.K0, new hqa(this, r5, B1, b), getContext());
            bx7[] bx7VarArr = {bx7Var};
            xk xkVar = xk.b;
            long j = vci.c(B1, xkVar).b;
            bx7Var.t1 = true;
            bx7Var.u1 = j;
            bx7Var.q1.setText(md6.M0(2131750142, null));
            if (j > 0) {
                String b2 = wk.j(j, xkVar).b();
                EditTextBoldCursor editTextBoldCursor = bx7Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                bx7Var.v1 = true;
                editTextBoldCursor.setText(b2);
                bx7Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            bx7Var.z0(bx7Var.r1);
            bx7VarArr[0].show();
        }
    }

    public final void X1() {
        kxc B1 = B1();
        if (f1()) {
            bx7[] bx7VarArr = new bx7[1];
            bx7VarArr[0] = new bx7(this.a, this.K0, new hqa(this, bx7VarArr, B1, (byte) 0), getContext());
            us usVar = rd7.w1(this.a).r4;
            bx7 bx7Var = bx7VarArr[0];
            boolean z = (B1 == null || !B1.onchain_sale) ? usVar.t.f : B1.fixed_sale;
            bx7Var.w1 = z;
            if (!bx7Var.t1) {
                bx7Var.q1.setText(md6.M0(z ? 2131749390 : 2131749377, null));
            }
            bx7Var.z0(bx7Var.r1);
            bx7VarArr[0].show();
        }
    }

    public final void Y0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        ave aveVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.s(imageView, i3, aveVar, mode);
        linearLayout.addView(imageView, f2i.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = eve.l5;
        fwe.X(textView, i4, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, f2i.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            fwe.s(imageView2, i4, this.K0, mode);
            linearLayout.addView(imageView2, f2i.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1() {
        kxc B1 = B1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            ave aveVar = this.K0;
            e61 e61Var = this.e2;
            Objects.requireNonNull(e61Var);
            w57 w57Var = new w57(e61Var, (byte) 8);
            d41 j = j();
            opa opaVar = new opa(this, (byte) 7);
            HashMap hashMap = ww7.a;
            if (B1 == null || TextUtils.isEmpty(B1.slug)) {
                return;
            }
            zge zgeVar = new zge();
            zgeVar.slug = B1.slug;
            ww7.s(context, i, zgeVar, Boolean.valueOf(B1.fixed_sale), aveVar, w57Var, j, new f85(B1, context, i, aveVar, ww7.j(B1), opaVar), null);
        }
    }

    public final void Z0(i4c i4cVar, k8d k8dVar, Runnable runnable) {
        a9c a9cVar;
        cwc cwcVar;
        if (k8dVar == null) {
            nva.v(this.a, false).M(q1());
            dismiss();
            return;
        }
        e2d e2dVar = k8dVar.update;
        if (e2dVar instanceof l5d) {
            a9cVar = ((l5d) e2dVar).message;
        } else {
            if (k8dVar.updates != null) {
                for (int i = 0; i < k8dVar.updates.size(); i++) {
                    e2d e2dVar2 = k8dVar.updates.get(i);
                    if (e2dVar2 instanceof l5d) {
                        a9cVar = ((l5d) e2dVar2).message;
                        break;
                    }
                }
            }
            a9cVar = null;
        }
        if (a9cVar == null) {
            nva.v(this.a, false).M(q1());
            dismiss();
            return;
        }
        btc btcVar = this.C2;
        if (btcVar != null && (!(i4cVar instanceof l4c) ? !(!(i4cVar instanceof j4c) ? !(i4cVar instanceof k4c) || (cwcVar = btcVar.gift) == null || !TextUtils.equals(cwcVar.slug, ((k4c) i4cVar).slug) : btcVar.saved_id != ((j4c) i4cVar).saved_id) : btcVar.msg_id == ((l4c) i4cVar).msg_id)) {
            b9c b9cVar = a9cVar.action;
            if (b9cVar instanceof gcc) {
                this.N2 = true;
                gcc gccVar = (gcc) b9cVar;
                btc btcVar2 = this.C2;
                btcVar2.gift = gccVar.gift;
                int i2 = btcVar2.flags | 8;
                btcVar2.msg_id = a9cVar.id;
                btcVar2.flags = i2 & (-2049);
                btcVar2.saved_id = 0L;
                btcVar2.unsaved = !gccVar.saved;
                btcVar2.refunded = gccVar.refunded;
                btcVar2.can_upgrade = false;
                btcVar2.can_resell_at = gccVar.can_resell_at;
                btcVar2.can_transfer_at = gccVar.can_transfer_at;
                btcVar2.can_export_at = gccVar.can_export_at;
                n2(btcVar2, this.D2);
                this.s3 = null;
                this.N2 = false;
                fva fvaVar = this.D2;
                if (fvaVar != null) {
                    fvaVar.d();
                } else {
                    nva.v(this.a, false).M(this.R1);
                }
                pm.h3(runnable);
                return;
            }
        }
        if (this.D2 == null) {
            nva.v(this.a, false).M(q1());
        }
        this.N2 = true;
        this.C2 = null;
        this.B2 = false;
        n57 n57Var = new n57(this.a, a9cVar, false, false);
        n57Var.b6();
        m2(n57Var, this.D2);
        this.s3 = null;
        this.N2 = false;
        pm.h3(runnable);
    }

    public final void Z1(long j) {
        yh5 yh5Var = this.C3;
        if (yh5Var != null) {
            yh5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T == null || hif.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == yhf.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void a1(kxc kxcVar, long j, h1d h1dVar, boolean z, uy4 uy4Var) {
        d41 j2;
        fva fvaVar = this.D2;
        if (uy4Var != null) {
            ey0 ey0Var = uy4Var.c;
            pm.x1(ey0Var.findFocus());
            j2 = new d41(ey0Var, this.K0);
        } else {
            j2 = j();
        }
        byte b = 0;
        ww7.d(getContext(), this.a, kxcVar, j, h1dVar, !z, this.K0, new lqa(this, uy4Var, b), j2, new mqa(this, uy4Var, b), new nqa(fvaVar, kxcVar, b), null, null);
    }

    public final void a2(boolean z, o11 o11Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        mi miVar = new mi((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = miVar;
        twoStepVerificationActivity.d0 = s1();
        twoStepVerificationActivity.F0(new y9a(this, runnable, o11Var, twoStepVerificationActivity));
    }

    public final boolean b1() {
        ylc ylcVar;
        if (u1() == null) {
            return false;
        }
        n57 n57Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (n57Var != null) {
            b9c b9cVar = n57Var.k.action;
            if (b9cVar instanceof ccc) {
                ccc cccVar = (ccc) b9cVar;
                return ((!(cccVar.peer != null) && (!n57Var.c4() || ((n57.E0(this.E2.k) > yhf.h(this.a).e() ? 1 : (n57.E0(this.E2.k) == yhf.h(this.a).e() ? 0 : -1)) == 0))) || ((ylcVar = cccVar.peer) != null && H1(this.a, pth.n(ylcVar)))) && !cccVar.converted && cccVar.convert_stars > 0 && ((int) rd7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date) > 0;
            }
        } else {
            btc btcVar = this.C2;
            if (btcVar != null) {
                int g = ((int) rd7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - btcVar.date);
                int i = this.a;
                long j = this.R1;
                if (H1(i, j)) {
                    int i2 = this.C2.flags;
                    if (((j < 0 ? 2048 : 8) & i2) != 0 && (i2 & 16) != 0 && (i2 & 2) != 0 && g > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b2() {
        int i;
        a9c a9cVar;
        kxc kxcVar;
        int i2;
        int i3;
        a9c a9cVar2;
        a9c a9cVar3;
        yh5 yh5Var = this.C3;
        if (yh5Var != null) {
            yh5Var.f(true);
            this.C3 = null;
        }
        if (B2()) {
            return;
        }
        n57 n57Var = this.E2;
        if (n57Var != null && (a9cVar3 = n57Var.k) != null) {
            b9c b9cVar = a9cVar3.action;
            if (b9cVar instanceof gcc) {
                i = ((gcc) b9cVar).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    n57 n57Var2 = this.E2;
                    if (n57Var2 != null && (a9cVar2 = n57Var2.k) != null) {
                        b9c b9cVar2 = a9cVar2.action;
                        if (b9cVar2 instanceof gcc) {
                            i3 = ((gcc) b9cVar2).can_transfer_at;
                            A2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    btc btcVar = this.C2;
                    i3 = btcVar != null ? btcVar.can_transfer_at : 0;
                    A2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                    return;
                }
                btc btcVar2 = this.C2;
                if (btcVar2 != null) {
                    cwc cwcVar = btcVar2.gift;
                    if (cwcVar instanceof kxc) {
                        kxcVar = (kxc) cwcVar;
                        i2 = btcVar2.can_export_at;
                        kxc kxcVar2 = kxcVar;
                        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        int f = currentTime <= i2 ? 0 : dja.f(Math.max(0, i2 - currentTime), 86400.0f, 1);
                        g09 g09Var = new g09();
                        g09Var.d = md6.M0(2131749780, null);
                        g09Var.b = true;
                        g09Var.c = f;
                        g09Var.e = new ci(this, currentTime, i2, f, r8, kxcVar2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        mz4 mz4Var = new mz4(context2, i4, false, el0.a(i4).b(), null, g09Var, this.K0);
                        mz4[] mz4VarArr = {mz4Var};
                        mz4Var.show();
                        return;
                    }
                }
                n57 n57Var3 = this.E2;
                if (n57Var3 == null || (a9cVar = n57Var3.k) == null) {
                    return;
                }
                b9c b9cVar3 = a9cVar.action;
                if (b9cVar3 instanceof gcc) {
                    gcc gccVar = (gcc) b9cVar3;
                    cwc cwcVar2 = gccVar.gift;
                    if (cwcVar2 instanceof kxc) {
                        kxcVar = (kxc) cwcVar2;
                        i2 = gccVar.can_export_at;
                        kxc kxcVar22 = kxcVar;
                        int currentTime2 = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        if (currentTime2 <= i2) {
                        }
                        g09 g09Var2 = new g09();
                        g09Var2.d = md6.M0(2131749780, null);
                        g09Var2.b = true;
                        g09Var2.c = f;
                        g09Var2.e = new ci(this, currentTime2, i2, f, mz4VarArr, kxcVar22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        mz4 mz4Var2 = new mz4(context22, i42, false, el0.a(i42).b(), null, g09Var2, this.K0);
                        mz4[] mz4VarArr2 = {mz4Var2};
                        mz4Var2.show();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        btc btcVar3 = this.C2;
        i = btcVar3 != null ? btcVar3.can_transfer_at : 0;
        if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
        }
    }

    public final boolean c1() {
        int i;
        kxc B1 = B1();
        if (B1 == null || B1.crafted || ww7.p(B1)) {
            return false;
        }
        if (rd7.w1(this.a).r4.D0.f) {
            bvd J2 = J2();
            c[] cVarArr = c.U;
            if (J2 != null) {
                cwc cwcVar = J2.gift;
                if ((cwcVar instanceof kxc) && !cwcVar.crafted && TLObject.hasFlag(cwcVar.flags, 65536)) {
                    return true;
                }
            }
        }
        if (!H1(this.a, pth.n(B1.owner_id))) {
            return false;
        }
        n57 n57Var = this.E2;
        if (n57Var != null) {
            a9c a9cVar = n57Var.k;
            if (a9cVar == null) {
                return false;
            }
            b9c b9cVar = a9cVar.action;
            if (!(b9cVar instanceof gcc)) {
                return false;
            }
            i = ((gcc) b9cVar).can_craft_at;
        } else {
            btc btcVar = this.C2;
            if (btcVar == null || !(btcVar.gift instanceof kxc)) {
                return false;
            }
            i = btcVar.can_craft_at;
        }
        return i > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, xjf xjfVar) {
        String str;
        jlb jlbVar;
        SpannableStringBuilder X2;
        kxc B1 = B1();
        if (B1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
            str = hif.l(b2);
            jlbVar = b2;
        } else {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
                jlbVar = O0;
            } else {
                str = O0.title;
                jlbVar = O0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new esa(getContext(), B1, jlbVar), f2i.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        fwe.X(textView, eve.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            X2 = spannableStringBuilder;
        } else {
            X2 = pm.X2(j2 > 0 ? md6.K("Gift2TransferPriceText", (int) j2, ',', s1(), pth.s(j)) : md6.a0(null, null, 2131749779, s1(), str));
        }
        textView.setText(X2);
        linearLayout.addView(textView, f2i.t(-1, -2, 48, 24, 4, 24, 4));
        rqe rqeVar = new rqe(getContext(), this.K0);
        X0(rqeVar, nva.i(B1.attributes, swc.class));
        X0(rqeVar, nva.i(B1.attributes, qwc.class));
        X0(rqeVar, nva.i(B1.attributes, wwc.class));
        if (!TextUtils.isEmpty(B1.slug) && (B1.flags & 256) != 0) {
            vj0.h();
            rqeVar.g(md6.M0(2131749251, null), b50.i("~", vj0.f(B1.value_amount, B1.value_currency, vj0.h().g(B1.value_currency), true)), null, null);
        }
        linearLayout.addView(rqeVar, f2i.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? oxa.c1(md6.a0(null, null, 2131749786, Integer.valueOf((int) j2))) : md6.M0(2131749787, null), new b62(xjfVar, (byte) 3));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.Y0 = z;
        bfVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d1() {
        if (this.g3 == null && u1() != null) {
            n57 n57Var = this.E2;
            if (n57Var != null) {
                a9c a9cVar = n57Var.k;
                if (a9cVar != null) {
                    b9c b9cVar = a9cVar.action;
                    if (b9cVar instanceof ccc) {
                        ccc cccVar = (ccc) b9cVar;
                        cwc cwcVar = cccVar.gift;
                        if ((cwcVar instanceof jxc) && !cwcVar.limited && cwcVar.availability_total <= 0 && !cwcVar.auction && !cccVar.converted && !cccVar.upgraded && !cccVar.refunded && cccVar.convert_stars > 0) {
                            boolean c4 = n57Var.c4();
                            boolean z = n57.E0(this.E2.k) == yhf.h(this.a).e();
                            ylc ylcVar = cccVar.peer;
                            if (ylcVar != null) {
                                return H1(this.a, pth.n(ylcVar));
                            }
                            if (!c4 || z) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                btc btcVar = this.C2;
                if (btcVar != null) {
                    cwc cwcVar2 = btcVar.gift;
                    if (!(cwcVar2 instanceof jxc) || cwcVar2.limited || cwcVar2.availability_total > 0 || cwcVar2.auction || btcVar.refunded || !H1(this.a, this.R1)) {
                    }
                }
            }
        }
        return false;
    }

    public final void d2(long j, xjf xjfVar) {
        a9c a9cVar;
        long j2;
        btc btcVar = this.C2;
        if (btcVar == null || !(btcVar.gift instanceof kxc)) {
            n57 n57Var = this.E2;
            if (n57Var == null || (a9cVar = n57Var.k) == null) {
                return;
            }
            b9c b9cVar = a9cVar.action;
            if (!(b9cVar instanceof gcc)) {
                return;
            }
            gcc gccVar = (gcc) b9cVar;
            if (!(gccVar.gift instanceof kxc)) {
                return;
            } else {
                j2 = gccVar.transfer_stars;
            }
        } else {
            j2 = btcVar.transfer_stars;
        }
        c2(j, j2, null, true, xjfVar);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.M3;
        xsa xsaVar = this.Z1;
        if (i != i3) {
            if (i == jq7.i4) {
                xsaVar.setInWallet(this.j3 == null && this.g3 == null && C2(B1()));
                return;
            }
            return;
        }
        if (this.D2 == ((eva) objArr[1])) {
            dsa dsaVar = xsaVar.Q;
            if (dsaVar == null || !dsaVar.m0) {
                H2();
            }
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        xd9 xd9Var = this.X2;
        if (xd9Var != null) {
            xd9Var.b();
            this.X2 = null;
        }
        w31.h(this.c);
        osa osaVar = this.M2;
        if (osaVar != null) {
            osaVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        ArrayList<ayc> arrayList;
        String A;
        kxc B1;
        ylc ylcVar;
        if (this.j3 == null) {
            int i = this.a;
            kxc B12 = B1();
            boolean z = (this.g3 == null && !F1(B1()) && ((B1 = B1()) == null || (ylcVar = B1.host_id) == null || pth.n(ylcVar) != yhf.h(this.a).e())) ? false : true;
            HashMap hashMap = ew7.a;
            if (B12 != null && !TextUtils.isEmpty(B12.gift_address) && !TextUtils.isEmpty(B12.owner_address) && !TextUtils.isEmpty(B12.slug) && !z && B12.offer_min_amount > 0 && (((arrayList = B12.resell_amount) == null || arrayList.isEmpty()) && rd7.w1(i).r4.D0.f)) {
                long n = pth.n(B12.owner_id);
                if ((n == 0 || n != yhf.h(i).e()) && (TextUtils.isEmpty(B12.owner_address) || (A = c.F(i).A()) == null || !c.b(B12.owner_address, A))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e2() {
        i4c u1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        yh5 yh5Var = this.C3;
        if (yh5Var != null) {
            yh5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 != null || (u1 = u1()) == null) {
            return;
        }
        n57 n57Var = this.E2;
        long j4 = this.R1;
        if (n57Var != null) {
            b9c b9cVar = n57Var.k.action;
            if (!(b9cVar instanceof ccc)) {
                return;
            }
            ccc cccVar = (ccc) b9cVar;
            j2 = cccVar.gift.id;
            j3 = cccVar.upgrade_stars;
            z = cccVar.name_hidden;
            h1d h1dVar = cccVar.message;
            z2 = (h1dVar == null || TextUtils.isEmpty(h1dVar.text)) ? false : true;
            j = 0;
            z3 = cccVar.peer instanceof qmc;
            str = cccVar.prepaid_upgrade_hash;
            z4 = cccVar.prepaid_upgrade ? pth.n(cccVar.from_id) != this.E2.d1() : cccVar.upgrade_separate;
        } else {
            j = 0;
            btc btcVar = this.C2;
            if (btcVar == null) {
                return;
            }
            cwc cwcVar = btcVar.gift;
            j2 = cwcVar.id;
            j3 = btcVar.upgrade_stars;
            z = (cwcVar instanceof jxc) && btcVar.name_hidden;
            h1d h1dVar2 = btcVar.message;
            z2 = (h1dVar2 == null || TextUtils.isEmpty(h1dVar2.text)) ? false : true;
            z3 = j4 < 0;
            btc btcVar2 = this.C2;
            str = btcVar2.prepaid_upgrade_hash;
            z4 = btcVar2.upgrade_separate;
        }
        TextView textView = this.u2;
        if (z) {
            textView.setText(md6.M0(z3 ? 2131750278 : 2131750279, null));
        } else if (z2) {
            textView.setText(md6.M0(2131750276, null));
        } else {
            textView.setText(md6.M0(2131750277, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        cg2 cg2Var = this.t2;
        cg2Var.a(z5, false);
        if (this.s3 == null) {
            nva.v(this.a, false).H(j2, new ypa(this, (byte) 2));
        } else if (j3 > j || this.w3 != null) {
            f2();
            return;
        }
        if (j3 > j || this.w3 != null) {
            return;
        }
        this.v3 = true;
        whe wheVar = new whe();
        if (TextUtils.isEmpty(str)) {
            a1c a1cVar = new a1c();
            a1cVar.keep_original_details = cg2Var.a.q;
            a1cVar.stargift = u1;
            wheVar.invoice = a1cVar;
        } else {
            x0c x0cVar = new x0c();
            x0cVar.hash = str;
            x0cVar.peer = rd7.w1(this.a).n1(j4);
            wheVar.invoice = x0cVar;
        }
        JSONObject u = xx0.u(this.K0, false);
        if (u != null) {
            vpb vpbVar = new vpb();
            wheVar.theme_params = vpbVar;
            vpbVar.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(wheVar, new gra(this, (byte) 0));
    }

    public final boolean f1() {
        kxc B1 = B1();
        if (B1 == null || TextUtils.isEmpty(B1.slug)) {
            return false;
        }
        if (this.g3 == null && !I1(B1) && !F1(B1) && (!ww7.B(B1) || !G1(this.a, pth.n(B1.owner_id)))) {
            return false;
        }
        us usVar = rd7.w1(this.a).r4;
        if (usVar.D0.f) {
            return usVar.s.f || usVar.t.f || I1(B1);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0031, code lost:
    
        if (android.text.TextUtils.isEmpty(r1.prepaid_upgrade_hash) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (android.text.TextUtils.isEmpty(r1.prepaid_upgrade_hash) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        r1 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f2() {
        long j;
        boolean z;
        boolean z2;
        int i;
        String M0;
        String M02;
        ixc ixcVar;
        n57 n57Var = this.E2;
        if (n57Var != null) {
            b9c b9cVar = n57Var.k.action;
            if (!(b9cVar instanceof ccc)) {
                return;
            }
            ccc cccVar = (ccc) b9cVar;
            j = cccVar.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        } else {
            btc btcVar = this.C2;
            if (btcVar == null) {
                return;
            }
            j = btcVar.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        }
        if (this.s3 != null) {
            if (j > 0 || this.w3 != null) {
                long j2 = 0;
                if (this.w3 != null) {
                    for (int i2 = 0; i2 < this.w3.invoice.prices.size(); i2++) {
                        j2 += this.w3.invoice.prices.get(i2).amount;
                    }
                }
                osa osaVar = this.M2;
                xsa xsaVar = this.Z1;
                if (osaVar == null) {
                    osaVar = new osa(xsaVar);
                    this.M2 = osaVar;
                }
                ArrayList arrayList = this.s3;
                xsa xsaVar2 = osaVar.a;
                ArrayList arrayList2 = osaVar.g;
                ArrayList arrayList3 = osaVar.f;
                ArrayList arrayList4 = osaVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((msa) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = nva.j(arrayList, swc.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    msa msaVar = new msa(xsaVar2.c, (swc) obj2);
                    if (xsaVar2.isAttachedToWindow() && msaVar.c) {
                        msaVar.d.H();
                    }
                    arrayList4.add(msaVar);
                }
                ArrayList j4 = nva.j(arrayList, qwc.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new lsa((qwc) obj3));
                }
                ArrayList j5 = nva.j(arrayList, wwc.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new nsa((wwc) obj4));
                }
                xsaVar.setPreviewingAttributes(this.s3);
                long j6 = this.R1;
                if (z) {
                    z2 = true;
                    xsaVar.i(1, md6.M0(2131749939, null), md6.a0(null, null, 2131749940, pth.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    xsaVar.i(1, md6.M0(2131749717, null), md6.M0(2131749718, null), null);
                }
                e61 e61Var = this.e2;
                e61Var.setFilled(z2);
                e61Var.g(null, z2);
                byte b = 4;
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.u3 != null) {
                        for (int i7 = 0; i7 < this.u3.size(); i7++) {
                            ixcVar = (ixc) this.u3.get(i7);
                            if (ixcVar.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    ixcVar = null;
                    ArrayList arrayList5 = this.t3;
                    FrameLayout frameLayout = this.k2;
                    if (arrayList5 == null || ixcVar == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.j2.setText(pm.J2(pm.S2("**" + md6.M0(2131749736, null) + "**", -1, 0, new opa(this, b), null), false, pm.M(0.6666667f), pm.M(0.66f)));
                    }
                    G2();
                    jm2[] jm2VarArr = this.x3;
                    if (z) {
                        e61Var.i(oxa.d1(md6.a0(null, null, 2131749944, Long.valueOf(j2)), 1.13f, jm2VarArr), true, true);
                    } else {
                        e61Var.i(oxa.d1(md6.a0(null, null, 2131749743, Long.valueOf(j2)), 1.13f, jm2VarArr), true, true);
                    }
                } else {
                    e61Var.i(md6.M0(2131751740, null), true, true);
                }
                e61Var.setOnClickListener(new ppa(this, (byte) 9));
                View view = this.r2;
                ec[] ecVarArr = this.q2;
                LinearLayout linearLayout = this.s2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    ec ecVar = ecVarArr[0];
                    String M03 = md6.M0(2131749731, null);
                    if (z) {
                        i = 1;
                        M0 = md6.a0(null, null, 2131749943, pth.r(this.a, j6));
                    } else {
                        i = 1;
                        M0 = md6.M0(2131749733, null);
                    }
                    ecVar.a(R.drawable.menu_feature_unique, M03, M0);
                    ec ecVar2 = ecVarArr[i];
                    String M04 = md6.M0(2131749728, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = pth.r(this.a, j6);
                        M02 = md6.a0(null, null, 2131749942, objArr);
                    } else {
                        M02 = md6.M0(2131749730, null);
                    }
                    ecVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ecVarArr[2].a(R.drawable.menu_feature_tradable, md6.M0(2131749725, null), z ? md6.a0(null, null, 2131749941, pth.r(this.a, j6)) : md6.M0(2131749727, null));
                } else {
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ecVarArr[0].a(R.drawable.menu_feature_unique, md6.M0(2131749731, null), md6.M0(2131749234, null));
                    ecVarArr[1].a(R.drawable.menu_feature_tradable, md6.M0(2131749725, null), md6.M0(2131749232, null));
                    ecVarArr[2].a(R.drawable.menu_wear, md6.M0(2131749229, null), md6.M0(2131749230, null));
                }
                pm.h3(new rpa(this, j2, (byte) 4));
            }
        }
    }

    public final boolean g1() {
        kxc B1 = B1();
        return (!this.g2 || !this.H2 || this.G2 == null || B1 == null || B1.resell_amount == null || A1() != yhf.h(this.a).e() || E1(this.a, B1) || I1(B1)) ? false : true;
    }

    public final void g2() {
        kxc B1 = B1();
        if (B2() || J2() == null || B1 == null || TextUtils.isEmpty(B1.slug)) {
            return;
        }
        g09 g09Var = new g09();
        g09Var.d = md6.M0(2131749780, null);
        g09Var.a = true;
        g09Var.e = new dra(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        mz4 mz4Var = new mz4(context, i, false, el0.a(i).b(), null, g09Var, this.K0);
        mz4[] mz4VarArr = {mz4Var};
        mz4Var.show();
    }

    public final void h1() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = md6.M0(2131750144, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131750145, null);
        kxc B1 = B1();
        if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
            alertDialog$Builder.j(md6.M0(2131747337, null), new upa(this, B1, b));
        }
        qm8.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void h2(ArrayList arrayList, int i, rq6 rq6Var) {
        if (i >= arrayList.size()) {
            return;
        }
        kxc kxcVar = (kxc) arrayList.get(i);
        lo2 lo2Var = new lo2((ny0) this, (Object) arrayList, i, (Object) rq6Var, (byte) 7);
        rq6 rq6Var2 = new rq6((Object) this, (Object) kxcVar, (Object) rq6Var, (byte) 15);
        int i2 = this.a;
        c F = c.F(i2);
        long e = yhf.h(i2).e();
        npa npaVar = new npa((Object) lo2Var, (Object) rq6Var2, (byte) 9);
        mhe mheVar = new mhe();
        mheVar.peer = rd7.w1(i2).n1(e);
        mheVar.slug = kxcVar.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(mheVar, new mc((byte) 0), new u75(this, npaVar, F, i2, e, kxcVar, lo2Var, rq6Var2));
    }

    public final void i1(long j, ird irdVar, long j2, o11 o11Var, mz4 mz4Var) {
        bvd J2 = J2();
        kxc B1 = B1();
        if (J2 == null || B1 == null || TextUtils.isEmpty(B1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.g3 != null;
        String s1 = s1();
        o11Var.d();
        oqa oqaVar = new oqa(this, j2, o11Var, j, B1, J2, mz4Var, z, s1);
        if (irdVar != null) {
            oqaVar.a(irdVar);
            return;
        }
        mhe mheVar = new mhe();
        mheVar.peer = rd7.w1(this.a).n1(j);
        mheVar.slug = B1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(mheVar, new mc(b), new pv0((Object) this, (Object) o11Var, (Object) mz4Var, (Object) oqaVar, (byte) 15));
    }

    @Override // ny0, sh0
    public d41 j() {
        return new d41(this.m2, this.K0);
    }

    public final void j1(long j, xjf xjfVar) {
        a9c a9cVar;
        long n;
        long j2;
        i4c u1 = u1();
        if (u1 != null) {
            btc btcVar = this.C2;
            if (btcVar == null || !(btcVar.gift instanceof kxc)) {
                n57 n57Var = this.E2;
                if (n57Var == null || (a9cVar = n57Var.k) == null) {
                    return;
                }
                b9c b9cVar = a9cVar.action;
                if (!(b9cVar instanceof gcc)) {
                    return;
                }
                gcc gccVar = (gcc) b9cVar;
                n = pth.n(gccVar.gift.owner_id);
                j2 = gccVar.transfer_stars;
            } else {
                j2 = btcVar.transfer_stars;
                n = this.R1;
            }
            long j3 = n;
            if (j2 <= 0) {
                ije ijeVar = new ije();
                ijeVar.stargift = u1;
                ijeVar.to_id = rd7.w1(this.a).n1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(ijeVar, new sq6(this, xjfVar, j, j3, (byte) 2));
                return;
            }
            nva v = nva.v(this.a, false);
            if (!v.e) {
                v.o(new n29((Object) this, (Object) v, j, (Object) xjfVar, (byte) 3));
                return;
            }
            z0c z0cVar = new z0c();
            z0cVar.stargift = u1;
            z0cVar.to_id = rd7.w1(this.a).n1(j);
            whe wheVar = new whe();
            wheVar.invoice = z0cVar;
            JSONObject u = xx0.u(this.K0, false);
            if (u != null) {
                vpb vpbVar = new vpb();
                wheVar.theme_params = vpbVar;
                vpbVar.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(wheVar, new kc5(this, z0cVar, j, j3, xjfVar));
        }
    }

    public final SpannableStringBuilder j2(ylc ylcVar) {
        if (ylcVar != null) {
            String q = pth.q(rd7.w1(this.a).f2(pth.n(ylcVar)));
            if (!TextUtils.isEmpty(q)) {
                return pm.S2(md6.a0(null, null, 2131749920, b50.i("@", q)), -1, 0, new xpa(this, q, (byte) 2), null);
            }
        }
        return null;
    }

    public final void k1() {
        i4c u1;
        long j;
        e61 e61Var = this.e2;
        if (e61Var.U || (u1 = u1()) == null) {
            return;
        }
        n57 n57Var = this.E2;
        String str = null;
        long j2 = 0;
        if (n57Var != null) {
            b9c b9cVar = n57Var.k.action;
            if (!(b9cVar instanceof ccc)) {
                return;
            }
            ccc cccVar = (ccc) b9cVar;
            j = cccVar.upgrade_stars;
            if (j <= 0) {
                str = cccVar.prepaid_upgrade_hash;
            }
        } else {
            btc btcVar = this.C2;
            if (btcVar == null) {
                return;
            }
            j = btcVar.upgrade_stars;
            if (j <= 0) {
                str = btcVar.prepaid_upgrade_hash;
            }
        }
        if (j > 0 || this.w3 != null) {
            e61Var.setLoading(true);
            cg2 cg2Var = this.t2;
            if (j > 0) {
                mje mjeVar = new mje();
                mjeVar.keep_original_details = cg2Var.a.q;
                mjeVar.stargift = u1;
                ConnectionsManager.getInstance(this.a).sendRequest(mjeVar, new fja(this, u1, (byte) 4));
                return;
            }
            int i = 0;
            nva v = nva.v(this.a, false);
            if (!v.e) {
                v.o(new npa((Object) this, (Object) v, (byte) 5));
                return;
            }
            fje fjeVar = new fje();
            fjeVar.form_id = this.w3.form_id;
            if (TextUtils.isEmpty(str)) {
                a1c a1cVar = new a1c();
                a1cVar.keep_original_details = cg2Var.a.q;
                a1cVar.stargift = u1;
                fjeVar.invoice = a1cVar;
            } else {
                x0c x0cVar = new x0c();
                x0cVar.hash = str;
                x0cVar.peer = rd7.w1(this.a).n1(this.R1);
                fjeVar.invoice = x0cVar;
            }
            ArrayList<d8c> arrayList = this.w3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                d8c d8cVar = arrayList.get(i);
                i++;
                j2 += d8cVar.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(fjeVar, new iu0((Object) this, (Object) str, (Object) u1, j2, (byte) 6));
        }
    }

    public final SpannableStringBuilder k2(cwc cwcVar) {
        if (cwcVar == null || (cwcVar instanceof kxc)) {
            return null;
        }
        return j2(cwcVar.released_by);
    }

    @Override // ny0
    public final void l0() {
        yh5 yh5Var = this.C3;
        if (yh5Var != null) {
            yh5Var.f(true);
            this.C3 = null;
        }
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            G(eve.b5);
            xsa xsaVar = this.Z1;
            if (xsaVar != null) {
                xsaVar.l();
            }
            jm2 jm2Var = this.e3;
            if (jm2Var != null) {
                Drawable drawable = jm2Var.c;
                if (drawable instanceof ysa) {
                    ((ysa) drawable).d.setColor(eve.u0(eve.xi, this.K0));
                    e61 e61Var = this.e2;
                    if (e61Var != null) {
                        e61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:319:0x0352, code lost:
    
        if (H1(r58.a, pth.n(r2)) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0360, code lost:
    
        if (r8 > 0) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x03a8, code lost:
    
        if (r37 == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x03aa, code lost:
    
        if (r30 == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x03ae, code lost:
    
        if (r27 <= 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x03b0, code lost:
    
        r12 = null;
        r2 = md6.a0(null, null, 2131750043, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x03c1, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x03c5, code lost:
    
        if (r43 == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x03c7, code lost:
    
        if (r44 != false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x03c9, code lost:
    
        r2 = md6.a0(null, null, 2131750021, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x03d6, code lost:
    
        if (r44 == false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x03d8, code lost:
    
        r1 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x03dd, code lost:
    
        r2 = md6.K(r1, (int) r10, ',', r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x03eb, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x03db, code lost:
    
        r1 = "Gift2InfoOut";
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x03ed, code lost:
    
        if (r44 == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x03ef, code lost:
    
        if (r39 == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x03f1, code lost:
    
        r1 = "Gift2InfoChannelConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x03fe, code lost:
    
        r2 = md6.H(',', r1, (int) r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x03f4, code lost:
    
        r1 = "Gift2InfoConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x03f7, code lost:
    
        if (r39 == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x03f9, code lost:
    
        r1 = "Gift2Info3Channel";
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x03fc, code lost:
    
        r1 = "Gift2Info3";
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x03a6, code lost:
    
        if (r2 > 0) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d8, code lost:
    
        if (r11 != r10.id) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x093c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x089f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x07b6  */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31, types: [a61[], jm2[], qqe[]] */
    /* JADX WARN: Type inference failed for: r12v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2(n57 n57Var, fva fvaVar) {
        boolean z;
        boolean z2;
        ylc ylcVar;
        cwc cwcVar;
        ylc ylcVar2;
        long j;
        long j2;
        h1d h1dVar;
        int i;
        boolean z3;
        boolean z4;
        ylc ylcVar3;
        boolean z5;
        boolean z6;
        String str;
        boolean z7;
        boolean z8;
        boolean z9;
        int i2;
        String a0;
        String M0;
        h1d h1dVar2;
        String str2;
        String M02;
        char c;
        CharSequence charSequence;
        int i3;
        CharSequence concat;
        int i4;
        rqe rqeVar;
        h1d h1dVar3;
        boolean z10;
        String str3;
        int i5;
        boolean z11;
        cwc cwcVar2;
        dsb b;
        cwc cwcVar3;
        boolean z12;
        boolean z13;
        boolean z14;
        int i6;
        CharSequence charSequence2;
        String M03;
        ?? r12;
        String str4;
        String M04;
        osa osaVar;
        String str5;
        String str6;
        boolean z15;
        float f;
        float f2;
        String M05;
        x76 x76Var;
        int i7;
        TLObject f22;
        boolean z16;
        osa osaVar2;
        kxc kxcVar;
        i4c u1;
        if (n57Var == null || n57Var.k == null) {
            return;
        }
        this.B2 = false;
        ylc ylcVar4 = null;
        this.C2 = null;
        this.E2 = n57Var;
        this.D2 = fvaVar;
        this.Y1.set(n57Var);
        long e = yhf.h(this.a).e();
        boolean z17 = n57.E0(n57Var.k) == e;
        b9c b9cVar = n57Var.k.action;
        boolean z18 = b9cVar instanceof ccc;
        byte b2 = 3;
        xsa xsaVar = this.Z1;
        e61 e61Var = this.e2;
        if (!z18) {
            if (!(b9cVar instanceof gcc)) {
                return;
            }
            if (!(((gcc) b9cVar).gift instanceof jxc)) {
                gcc gccVar = (gcc) b9cVar;
                if (gccVar.gift instanceof kxc) {
                    if (gccVar.name_hidden) {
                        f22 = null;
                    } else {
                        rd7 w1 = rd7.w1(this.a);
                        ylc ylcVar5 = gccVar.from_id;
                        f22 = w1.f2(ylcVar5 != null ? pth.n(ylcVar5) : n57Var.d1());
                    }
                    kxc kxcVar2 = (kxc) gccVar.gift;
                    z12 = gccVar.refunded;
                    o2(kxcVar2, z12, f22, gccVar.message);
                    z14 = gccVar.saved;
                    cwcVar3 = gccVar.gift;
                    boolean z19 = (gccVar.upgrade ^ true) == n57Var.c4();
                    if (n57.E0(n57Var.k) == e) {
                        z19 = false;
                    }
                    if (!this.K2 && !this.L2 && this.E2 != null && (u1 = u1()) != null) {
                        this.K2 = true;
                        nva.v(this.a, false).J(u1, new ypa(this, b2));
                    }
                    if (this.N2 || (osaVar2 = this.M2) == null || !osaVar2.o || (kxcVar = osaVar2.l) == null) {
                        z16 = z19;
                    } else {
                        if (cwcVar3 != null) {
                            long j3 = kxcVar.id;
                            z16 = z19;
                        } else {
                            z16 = z19;
                        }
                        osaVar2.a();
                        this.M2 = null;
                        xsaVar.b.setAlpha(1.0f);
                        xsaVar.c.setAlpha(0.0f);
                    }
                    z4 = false;
                    z9 = false;
                    h1dVar3 = null;
                    str3 = null;
                    z13 = z16;
                    z7 = z17;
                    z10 = true;
                    if (this.p3) {
                        e61Var.setFilled(z10);
                        e61Var.i(md6.M0(2131749660, str3), false, z10);
                        e61Var.setOnClickListener(new ppa(this, (byte) 15));
                    }
                    if (cwcVar3 != null) {
                        str5 = null;
                        str6 = null;
                    } else {
                        str5 = cwcVar3.owner_address;
                        str6 = cwcVar3.gift_address;
                    }
                    z15 = cwcVar3 == null && cwcVar3.host_id != null;
                    x76 x76Var2 = this.b2;
                    if (!z12) {
                        x76Var2.setVisibility(0);
                        x76Var2.setText(md6.M0(2131749922, null));
                        fwe.X(x76Var2, eve.k7, this.K0);
                        f = 0.66f;
                        f2 = 2.6666667f;
                    } else if (!z15 || TextUtils.isEmpty(str5) || TextUtils.isEmpty(str6)) {
                        f = 0.66f;
                        f2 = 2.6666667f;
                        if (TextUtils.isEmpty(str5) && TextUtils.isEmpty(str6) && z4 && !z7) {
                            x76Var2.setVisibility(0);
                            if (z13) {
                                M05 = md6.a0(null, null, (h1dVar3 == null || TextUtils.isEmpty(h1dVar3.text)) ? 2131749965 : 2131749964, pth.s(n57.E0(n57Var.k)));
                            } else {
                                M05 = md6.M0((h1dVar3 == null || TextUtils.isEmpty(h1dVar3.text)) ? 2131750058 : 2131750057, null);
                            }
                            x76Var2.setText(M05);
                            fwe.X(x76Var2, eve.k5, this.K0);
                        } else {
                            x76Var2.setVisibility(8);
                        }
                    } else {
                        x76Var2.setVisibility(0);
                        f = 0.66f;
                        f2 = 2.6666667f;
                        x76Var2.setText(pm.J2(pm.S2(md6.M0(2131750059, null), -1, 0, new xpa(this, str6, (byte) 5), null), true, pm.M(2.6666667f), pm.M(0.66f)));
                        fwe.X(x76Var2, eve.k5, this.K0);
                    }
                    x76Var = this.d2;
                    if (z15 && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                        x76Var.setVisibility(0);
                        x76Var.setText(pm.J2(pm.S2(md6.M0(2131750059, null), -1, 0, new xpa(this, str6, (byte) 6), null), true, pm.M(f2), pm.M(f)));
                    } else if (z9 && !z12 && cwcVar3 != null && G1(this.a, q1()) && ylcVar4 == null) {
                        x76Var.setVisibility(0);
                        if (q1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z14) {
                                i7 = 2131749932;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                spannableStringBuilder.setSpan(new jm2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i7 = 2131749935;
                            }
                            spannableStringBuilder.append((CharSequence) pm.S2(md6.M0(i7, null), -1, 0, new opa(this, (byte) 12), null));
                            x76Var.setText(pm.J2(spannableStringBuilder, true, pm.M(f2), pm.M(f)));
                        } else {
                            x76Var.setText(pm.J2(pm.S2(md6.M0(z14 ? 2131750131 : 2131750132, null), -1, 0, new opa(this, (byte) 12), null), true, pm.M(f2), pm.M(f)));
                        }
                    } else {
                        x76Var.setVisibility(8);
                    }
                    if (this.f3) {
                        E2(0, false, null);
                        this.l1.m0(1);
                        this.f3 = false;
                    }
                    this.n1.setTitle(this.U2);
                    H2();
                }
                return;
            }
        }
        if (!this.N2 && (osaVar = this.M2) != null && osaVar.o && osaVar.l != null) {
            osaVar.a();
            this.M2 = null;
            xsaVar.b.setVisibility(0);
            xsaVar.c.setVisibility(4);
        }
        boolean c4 = z17 ? false : n57Var.c4();
        a9c a9cVar = n57Var.k;
        int i8 = a9cVar.date;
        b9c b9cVar2 = a9cVar.action;
        if (b9cVar2 instanceof ccc) {
            ccc cccVar = (ccc) b9cVar2;
            boolean z20 = cccVar.converted;
            z = cccVar.saved;
            boolean z21 = cccVar.refunded;
            boolean z22 = cccVar.name_hidden;
            cwc cwcVar4 = cccVar.gift;
            boolean z23 = cccVar.can_upgrade;
            long j4 = cccVar.convert_stars;
            j2 = cccVar.upgrade_stars;
            h1d h1dVar4 = cccVar.message;
            ylc ylcVar6 = cccVar.from_id;
            ylc ylcVar7 = cccVar.peer;
            z6 = cccVar.prepaid_upgrade;
            str = cccVar.prepaid_upgrade_hash;
            ylcVar3 = cccVar.auction_acquired ? cccVar.to_id : null;
            h1dVar = h1dVar4;
            ylcVar = ylcVar7;
            ylcVar2 = ylcVar6;
            i = cccVar.gift_num;
            cwcVar = cwcVar4;
            z5 = z23;
            z4 = z22;
            z2 = z21;
            z3 = z20;
            j = j4;
        } else {
            gcc gccVar2 = (gcc) b9cVar2;
            boolean z24 = gccVar2.saved;
            boolean z25 = gccVar2.refunded;
            cwc cwcVar5 = gccVar2.gift;
            ylc ylcVar8 = gccVar2.from_id;
            z = z24;
            z2 = z25;
            ylcVar = gccVar2.peer;
            cwcVar = cwcVar5;
            ylcVar2 = ylcVar8;
            j = 0;
            j2 = 0;
            h1dVar = null;
            i = 0;
            z3 = false;
            z4 = false;
            ylcVar3 = null;
            z5 = false;
            z6 = false;
            str = null;
        }
        long j5 = this.R1;
        String s = pth.s(j5);
        z7 = z17;
        boolean z26 = c4;
        boolean v = hif.v(rd7.w1(this.a).b2(Long.valueOf(j5)));
        boolean z27 = ylcVar != null && pth.n(ylcVar) < 0;
        boolean J1 = J1(this.a, B1());
        v1();
        xsaVar.f(cwcVar, false, false, J1);
        xsaVar.setShowOptions(d1());
        CharSequence charSequence3 = "";
        byte b3 = 2;
        if (z7) {
            if (i == 0 || cwcVar.title == null) {
                z8 = z;
                z9 = z3;
                str4 = null;
                M04 = md6.M0(2131749806, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z8 = z;
                sb.append(cwcVar.title);
                sb.append(" #");
                z9 = z3;
                M04 = tm6.n(i, ',', sb);
                str4 = null;
            }
            this.U2 = M04;
            CharSequence charSequence4 = str4;
            if (!z2) {
                if (z5) {
                    charSequence4 = pm.X2(md6.M0(2131749863, str4));
                } else if (j > 0) {
                    charSequence4 = pm.X2(md6.H(',', z9 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = pm.X2(md6.M0(2131749870, null));
                }
            }
            xsaVar.i(0, M04, charSequence4, k2(cwcVar));
        } else {
            z8 = z;
            z9 = z3;
            if (!z27 || this.B2) {
                if ((!z26 && !z5) || j2 <= 0) {
                    if (i == 0 || cwcVar.title == null) {
                        M0 = md6.M0(z26 ? 2131749803 : 2131749807, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(cwcVar.title);
                        sb2.append(" #");
                        M0 = tm6.n(i, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z2) {
                        h1dVar2 = h1dVar;
                        concat = null;
                        i3 = 0;
                    } else {
                        if (!v && u1() != null) {
                            n57 n57Var2 = this.E2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (n57Var2 != null) {
                                b9c b9cVar3 = n57Var2.k.action;
                                if (b9cVar3 instanceof ccc) {
                                    ccc cccVar2 = (ccc) b9cVar3;
                                    boolean z28 = cccVar2.peer != null;
                                    n57Var2.c4();
                                    n57.E0(this.E2.k);
                                    yhf.h(this.a).e();
                                    boolean z29 = z28;
                                    h1dVar2 = h1dVar;
                                    int g = ((int) rd7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
                                    if (z29) {
                                        ylc ylcVar9 = cccVar2.peer;
                                        if (ylcVar9 != null) {
                                            i4 = g;
                                        }
                                        if (z26) {
                                            str2 = null;
                                            M02 = md6.M0(!z8 ? z27 ? 2131750051 : 2131750056 : z27 ? 2131750050 : 2131750055, null);
                                        } else {
                                            str2 = null;
                                            M02 = md6.a0(null, null, (!z5 || j2 <= 0) ? 2131750044 : 2131750043, s);
                                        }
                                    } else {
                                        i4 = g;
                                    }
                                    if (!cccVar2.converted) {
                                        if (cccVar2.convert_stars > 0) {
                                        }
                                    }
                                    if (z26) {
                                    }
                                }
                            } else {
                                h1dVar2 = h1dVar;
                                btc btcVar = this.C2;
                                if (btcVar != null) {
                                    int g2 = ((int) rd7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - btcVar.date);
                                    if (H1(this.a, j5)) {
                                        int i9 = this.C2.flags;
                                        if (((j5 < 0 ? 2048 : 8) & i9) != 0) {
                                            if ((i9 & 16) != 0) {
                                                if ((i9 & 2) != 0) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (z26) {
                                }
                            }
                            SpannableStringBuilder X2 = pm.X2(M02);
                            if (v && b1()) {
                                c = 1;
                                charSequence = pm.I2(pm.U2(md6.M0(2131749988, str2).replace(' ', (char) 160), new opa(this, (byte) 10)), true);
                            } else {
                                c = 1;
                                charSequence = "";
                            }
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            i3 = 0;
                            charSequenceArr[0] = X2;
                            charSequenceArr[c] = " ";
                            charSequenceArr[2] = charSequence;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        h1dVar2 = h1dVar;
                        if (z26) {
                        }
                        SpannableStringBuilder X22 = pm.X2(M02);
                        if (v) {
                        }
                        c = 1;
                        charSequence = "";
                        CharSequence[] charSequenceArr2 = new CharSequence[3];
                        i3 = 0;
                        charSequenceArr2[0] = X22;
                        charSequenceArr2[c] = " ";
                        charSequenceArr2[2] = charSequence;
                        concat = TextUtils.concat(charSequenceArr2);
                    }
                    xsaVar.i(i3, M0, concat, k2(cwcVar));
                    rqeVar = this.c2;
                    rqeVar.removeAllViews();
                    long n = ylcVar2 == null ? pth.n(ylcVar2) : z26 ? e : j5;
                    if (ylcVar == null) {
                        j5 = pth.n(ylcVar);
                    } else if (!z26) {
                        j5 = e;
                    }
                    w8d b22 = rd7.w1(this.a).b2(Long.valueOf(n));
                    if (ylcVar3 == null) {
                        long n2 = pth.n(ylcVar3);
                        this.c2.n(md6.M0(2131749802, null), this.a, n2, new rpa(this, n2, (byte) 7), null, z27 ? null : new rpa(this, n2, (byte) 8));
                    } else {
                        if (n != e || z6 || z27) {
                            this.c2.n(md6.M0(2131750071, null), this.a, n, new rpa(this, n, (byte) 9), (n == e || n == 2666000 || hif.z(b22) || v || z27) ? null : md6.M0(2131750162, null), z27 ? null : new rpa(this, n, (byte) 10));
                        }
                        if (j5 != e || z27) {
                            this.c2.n(md6.M0(2131749802, null), this.a, j5, new rpa(this, j5, (byte) 11), null, z27 ? null : new rpa(this, j5, (byte) 12));
                        }
                    }
                    rqeVar.h(i8, md6.M0(2131744374, null));
                    byte b4 = 13;
                    if (cwcVar.stars > 0) {
                        String M06 = md6.M0(2131749713, null);
                        String concat2 = "⭐️ ".concat(md6.E(cwcVar.stars + j2, ','));
                        if (!b1() || z2) {
                            r12 = 0;
                        } else {
                            r12 = 0;
                            charSequence3 = b61.b(md6.H(',', "Gift2ButtonSell", (int) j), new opa(this, b4), this.K0, null);
                        }
                        rqeVar.g(M06, oxa.j1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r12), r12, r12);
                    }
                    if (cwcVar.limited && !z2) {
                        oxa.K0(rqeVar, this.a, cwcVar, this.K0);
                    }
                    h1dVar3 = h1dVar2;
                    if (h1dVar2 != null && !TextUtils.isEmpty(h1dVar3.text) && !z2) {
                        rqeVar.c(h1dVar3.text, h1dVar3.entities);
                    }
                    if (z26 && z5 && !z2) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                        jm2 jm2Var = this.e3;
                        if (jm2Var == null) {
                            i6 = 0;
                            jm2Var = new jm2(0, new ysa(e61Var, eve.u0(eve.xi, this.K0)));
                            this.e3 = jm2Var;
                        } else {
                            i6 = 0;
                        }
                        spannableStringBuilder2.setSpan(jm2Var, i6, 1, 33);
                        if (j2 > 0) {
                            charSequence2 = null;
                            M03 = md6.M0(2131749741, null);
                        } else {
                            charSequence2 = null;
                            M03 = md6.M0(2131749740, null);
                        }
                        spannableStringBuilder2.append((CharSequence) M03);
                        e61Var.setFilled(true);
                        e61Var.i(spannableStringBuilder2, !this.f3, true);
                        e61Var.g(charSequence2, !this.f3);
                        e61Var.setOnClickListener(new ppa(this, (byte) 17));
                    } else {
                        if (this.o2 || this.T1 == null || this.D2 == null || w1() < 0 || this.D2.b(w1()) < 0) {
                            if ((cwcVar instanceof jxc) || TextUtils.isEmpty(str)) {
                                z10 = true;
                                str3 = null;
                                e61Var.setFilled(true);
                                e61Var.i(md6.M0(2131747363, null), !this.f3, true);
                                e61Var.g(null, !this.f3);
                                e61Var.setOnClickListener(new ppa(this, (byte) 14));
                            } else {
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                                jm2 jm2Var2 = this.e3;
                                if (jm2Var2 == null) {
                                    i5 = 0;
                                    jm2Var2 = new jm2(0, new ysa(e61Var, eve.u0(eve.xi, this.K0)));
                                    this.e3 = jm2Var2;
                                } else {
                                    i5 = 0;
                                }
                                z10 = true;
                                spannableStringBuilder3.setSpan(jm2Var2, i5, 1, 33);
                                str3 = null;
                                spannableStringBuilder3.append((CharSequence) md6.M0(2131750069, null));
                                e61Var.setFilled(true);
                                e61Var.i(spannableStringBuilder3, !this.f3, true);
                                e61Var.g(null, !this.f3);
                                e61Var.setOnClickListener(new ppa(this, b4));
                            }
                            cwcVar3 = cwcVar;
                            z12 = z2;
                            ylcVar4 = ylcVar3;
                            z13 = z26;
                            z14 = z8;
                            if (this.p3) {
                            }
                            if (cwcVar3 != null) {
                            }
                            if (cwcVar3 == null) {
                            }
                            x76 x76Var22 = this.b2;
                            if (!z12) {
                            }
                            x76Var = this.d2;
                            if (z15) {
                            }
                            if (z9) {
                            }
                            x76Var.setVisibility(8);
                            if (this.f3) {
                            }
                            this.n1.setTitle(this.U2);
                            H2();
                        }
                        e61Var.setFilled(false);
                        int b5 = this.D2.b(w1());
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        spannableStringBuilder4.append((CharSequence) md6.M0(2131749721, null));
                        Object obj = this.D2.get(b5);
                        if (!(obj instanceof btc) || (cwcVar2 = ((btc) obj).gift) == null || (b = vci.b(cwcVar2)) == null) {
                            z11 = true;
                        } else {
                            spannableStringBuilder4.append((CharSequence) " e");
                            z11 = true;
                            spannableStringBuilder4.setSpan(new pn(b, e61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                        }
                        e61Var.i(spannableStringBuilder4, this.f3 ^ z11, z11);
                        e61Var.g(null, this.f3 ^ z11);
                        e61Var.setOnClickListener(new wpa(this, b5, b3));
                    }
                    z10 = true;
                    str3 = null;
                    cwcVar3 = cwcVar;
                    z12 = z2;
                    ylcVar4 = ylcVar3;
                    z13 = z26;
                    z14 = z8;
                    if (this.p3) {
                    }
                    if (cwcVar3 != null) {
                    }
                    if (cwcVar3 == null) {
                    }
                    x76 x76Var222 = this.b2;
                    if (!z12) {
                    }
                    x76Var = this.d2;
                    if (z15) {
                    }
                    if (z9) {
                    }
                    x76Var.setVisibility(8);
                    if (this.f3) {
                    }
                    this.n1.setTitle(this.U2);
                    H2();
                }
                String M07 = md6.M0(z26 ? 2131749803 : 2131749807, null);
                this.U2 = M07;
                if (z2) {
                    a0 = null;
                } else if (z26) {
                    i2 = 0;
                    a0 = md6.a0(null, null, 2131750027, s);
                    xsaVar.i(i2, M07, a0, k2(cwcVar));
                } else {
                    a0 = md6.M0(2131750026, null);
                }
                i2 = 0;
                xsaVar.i(i2, M07, a0, k2(cwcVar));
            } else {
                xsaVar.i(0, md6.M0(2131749808, null), null, k2(cwcVar));
            }
        }
        h1dVar2 = h1dVar;
        rqeVar = this.c2;
        rqeVar.removeAllViews();
        if (ylcVar2 == null) {
        }
        if (ylcVar == null) {
        }
        w8d b222 = rd7.w1(this.a).b2(Long.valueOf(n));
        if (ylcVar3 == null) {
        }
        rqeVar.h(i8, md6.M0(2131744374, null));
        byte b42 = 13;
        if (cwcVar.stars > 0) {
        }
        if (cwcVar.limited) {
            oxa.K0(rqeVar, this.a, cwcVar, this.K0);
        }
        h1dVar3 = h1dVar2;
        if (h1dVar2 != null) {
            rqeVar.c(h1dVar3.text, h1dVar3.entities);
        }
        if (z26) {
        }
        if (this.o2) {
        }
        if (cwcVar instanceof jxc) {
        }
        z10 = true;
        str3 = null;
        e61Var.setFilled(true);
        e61Var.i(md6.M0(2131747363, null), !this.f3, true);
        e61Var.g(null, !this.f3);
        e61Var.setOnClickListener(new ppa(this, (byte) 14));
        cwcVar3 = cwcVar;
        z12 = z2;
        ylcVar4 = ylcVar3;
        z13 = z26;
        z14 = z8;
        if (this.p3) {
        }
        if (cwcVar3 != null) {
        }
        if (cwcVar3 == null) {
        }
        x76 x76Var2222 = this.b2;
        if (!z12) {
        }
        x76Var = this.d2;
        if (z15) {
        }
        if (z9) {
        }
        x76Var.setVisibility(8);
        if (this.f3) {
        }
        this.n1.setTitle(this.U2);
        H2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [a61[], java.lang.String, qqe[]] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [a61[], java.lang.String, qqe[]] */
    /* JADX WARN: Type inference failed for: r10v9 */
    public final void n1() {
        ?? r10;
        rqe rqeVar;
        byte b;
        ?? r102;
        rqe rqeVar2;
        int i;
        this.n3 = null;
        rqe rqeVar3 = this.c2;
        rqeVar3.removeAllViews();
        xw7 c = xw7.c(this.j3);
        int i2 = c != null ? 0 : 8;
        LinearLayout linearLayout = this.k3;
        linearLayout.setVisibility(i2);
        if (c == null) {
            long e = yhf.h(this.a).e();
            this.c2.o(md6.M0(this.j3.incoming ? 2131742338 : 2131742363, null), this.a, e, new rpa(this, e, (byte) 5));
            long abs = Math.abs(this.j3.fee);
            if (abs > 0) {
                TextView textView = new TextView(getContext());
                textView.setGravity(16);
                textView.setIncludeFontPadding(false);
                textView.setTextSize(1, 14.0f);
                fwe.X(textView, eve.A6, this.K0);
                textView.setText(szf.x0(this.a, abs, this.K0));
                r10 = 0;
                rqeVar3.d(textView, md6.M0(2131742464, null));
            } else {
                r10 = 0;
            }
            if (this.j3.date != 0) {
                rqeVar3.g(md6.M0(2131742488, r10), md6.Q(this.j3.date), r10, r10);
                return;
            }
            return;
        }
        long j = c.e;
        int i3 = c.j;
        byte b2 = c.a;
        long j2 = c.g;
        long j3 = c.f;
        long abs2 = Math.abs(j);
        SpannableStringBuilder w = c.w(c.u(abs2, false), 0.75f);
        if (abs2 != 0) {
            w.insert(0, (CharSequence) (j > 0 ? "+" : "–"));
        }
        w.setSpan(new ForegroundColorSpan(eve.u0(j > 0 ? eve.dk : eve.A6, this.K0)), 0, w.length(), 33);
        linearLayout.setVisibility((abs2 == 0 || (b2 == 9 || b2 == 4)) ? 8 : 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c.r("GramCapital", w, 2131749178));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, w);
        int length = w.length() + indexOf;
        if (indexOf > 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
        }
        if (indexOf >= 0 && length < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), length, spannableStringBuilder.length(), 33);
        }
        this.l3.setText(spannableStringBuilder);
        this.m3.setText(c.F(this.a).s(abs2, false));
        boolean z = b2 == 0 || b2 == 1 || b2 == 2;
        if (b2 != 0 || j3 <= 0 || j2 <= 0) {
            rqe rqeVar4 = rqeVar3;
            rqeVar = rqeVar4;
            if (z) {
                rqeVar = rqeVar4;
                if (j3 > 0) {
                    rqeVar4.g(md6.M0(2131749396, null), ww7.l(j3), null, null);
                    rqeVar = rqeVar4;
                }
            }
        } else {
            rqe rqeVar5 = rqeVar3;
            rqeVar5.g(md6.M0(2131749394, null), ww7.l(j3), null, null);
            rqeVar = rqeVar5;
        }
        if (!z || j2 <= 0) {
            b = 2;
        } else {
            CharSequence l = ww7.l(j2);
            b = 2;
            if (j3 > 0) {
                double d = (j2 * 100.0d) / j3;
                SpannableString spannableString = new SpannableString(tm6.p("(", b50.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                spannableString.setSpan(new to4(eve.t6, this.K0), 0, spannableString.length(), 33);
                l = TextUtils.concat(l, " ", spannableString);
            }
            rqeVar.g(md6.M0(2131749436, null), l, null, null);
        }
        long j4 = this.j3.fee;
        if (j4 != 0) {
            long abs3 = Math.abs(j4);
            StringBuilder sb = new StringBuilder("⭐️ ");
            BigDecimal movePointLeft = new BigDecimal(abs3).movePointLeft(9);
            sb.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(oxa.j1(true, sb.toString(), 0.8f, null));
            CharSequence s = c.F(this.a).s(abs3, true);
            if (!TextUtils.isEmpty(s)) {
                int length2 = spannableStringBuilder2.length();
                spannableStringBuilder2.append((CharSequence) " ~").append(s);
                spannableStringBuilder2.setSpan(new to4(eve.t6, this.K0), length2, spannableStringBuilder2.length(), 33);
            }
            rqeVar.g(md6.M0(2131749399, null), spannableStringBuilder2, null, null);
        }
        boolean z2 = b2 == 9;
        if ((b2 == 3 || z2) && j3 > 0) {
            r102 = 0;
            rqeVar.g(md6.M0(z2 ? 2131749398 : 2131749396, null), ww7.l(j3), null, null);
        } else {
            r102 = 0;
        }
        if (z2 && c.i > 0) {
            rqeVar.g(md6.M0(2131749397, r102), ww7.m(c.i), r102, r102);
        }
        if (b2 == 5 && i3 > 0) {
            rqeVar.g(md6.M0(2131749400, r102), o1(i3), r102, r102);
        }
        if (b2 == 6 && c.k) {
            rqeVar.g(md6.M0(2131749402, r102), ww7.l(c.h), r102, r102);
        }
        String str = c.l;
        if (str == null || (i = c.m) == 0) {
            rqeVar2 = rqeVar;
        } else {
            rqeVar2 = rqeVar;
            V0(rqeVar2, md6.M0(i, r102), str, 14.0f, 2.0f, this.K0).setOnClickListener(new qpa(this, str, b));
        }
        if (this.j3.date != 0) {
            rqeVar2.g(md6.M0(2131742488, null), o1(this.j3.date), null, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02ec A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03ab A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03eb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0476 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0311  */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29, types: [a61[], jm2[], qqe[]] */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r14v49, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v50 */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, rqe] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [bta, ny0, nz0] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, e61] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n2(btc btcVar, fva fvaVar) {
        long j;
        int i;
        String M0;
        int i2;
        CharSequence charSequence;
        String str;
        String a0;
        int i3;
        byte b;
        SpannableStringBuilder spannableStringBuilder;
        cwc cwcVar;
        ?? r13;
        SpannableString spannableString;
        cwc cwcVar2;
        h1d h1dVar;
        boolean z;
        ?? r7;
        int i4;
        boolean z2;
        cwc cwcVar3;
        dsb b2;
        String str2;
        String str3;
        boolean z3;
        int i5;
        CharSequence charSequence2;
        String M02;
        String str4;
        String M03;
        cwc cwcVar4;
        float f;
        float f2;
        ?? r14;
        boolean z4;
        osa osaVar;
        if (btcVar == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.R1;
        this.B2 = G1(i6, j2);
        this.C2 = btcVar;
        this.D2 = fvaVar;
        this.E2 = null;
        boolean z5 = this.N2;
        xsa xsaVar = this.Z1;
        if (!z5 && (osaVar = this.M2) != null && osaVar.o && osaVar.l != null) {
            osaVar.a();
            this.M2 = null;
            xsaVar.b.setVisibility(0);
            xsaVar.c.setVisibility(4);
        }
        this.Y1.a(this.a, btcVar);
        String s = pth.s(j2);
        long n = pth.n(btcVar.from_id);
        boolean v = hif.v(rd7.w1(this.a).b2(Long.valueOf(n)));
        int g = ((int) rd7.w1(this.a).r4.N3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - btcVar.date);
        long e = yhf.h(this.a).e();
        byte b3 = 2;
        if ((btcVar.flags & 2) == 0) {
            n = 2666000;
        }
        int i7 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        boolean z6 = i7 < 0;
        h1d h1dVar2 = btcVar.message;
        boolean z7 = btcVar.refunded;
        cwc cwcVar5 = btcVar.gift;
        if (cwcVar5 instanceof kxc) {
            str2 = cwcVar5.owner_address;
            str3 = cwcVar5.gift_address;
            z3 = cwcVar5.host_id != null;
            o2((kxc) cwcVar5, z7, !btcVar.name_hidden ? rd7.w1(this.a).f2(pth.n(btcVar.from_id)) : null, btcVar.message);
            i = i7;
        } else {
            boolean z8 = this.B2 && e == n && i7 >= 0;
            boolean J1 = J1(this.a, B1());
            v1();
            xsaVar.f(cwcVar5, false, false, J1);
            xsaVar.setShowOptions(d1());
            ?? r2 = this.c2;
            r2.removeAllViews();
            ?? r34 = "";
            if (z8) {
                if (btcVar.gift_num == 0 || (cwcVar4 = btcVar.gift) == null || cwcVar4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = md6.M0(2131749806, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(btcVar.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = tm6.n(btcVar.gift_num, ',', sb);
                    str4 = null;
                }
                this.U2 = M03;
                CharSequence charSequence3 = str4;
                if (!z7) {
                    if (btcVar.can_upgrade) {
                        charSequence3 = pm.X2(md6.M0(2131749863, str4));
                    } else {
                        long j3 = btcVar.convert_stars;
                        charSequence3 = j3 > 0 ? pm.X2(md6.H(',', "Gift2SelfInfoConvert", (int) j3)) : pm.X2(md6.M0(2131749870, null));
                    }
                }
                xsaVar.i(0, M03, charSequence3, k2(btcVar.gift));
            } else {
                j = e;
                if (!z6 || this.B2) {
                    boolean z9 = this.B2;
                    if (!z9 || btcVar.can_upgrade) {
                        i = i7;
                        if (btcVar.upgrade_stars > 0) {
                            String M04 = md6.M0(z9 ? 2131749807 : 2131749808, null);
                            this.U2 = M04;
                            xsaVar.i(0, M04, z7 ? null : this.B2 ? md6.M0(2131750026, null) : null, k2(btcVar.gift));
                            if (j == n || z6) {
                                this.c2.n(md6.M0(2131750071, null), this.a, n, new rpa(this, n, b3), (n != j || n == 2666000 || v || hif.z(rd7.w1(this.a).b2(Long.valueOf(n))) || z6) ? null : md6.M0(2131750162, null), new rpa(this, n, (byte) 3));
                            }
                            r2.g(md6.M0(2131744374, null), md6.a0(null, null, 2131742030, md6.D0().r0().format(new Date(btcVar.date * 1000)), md6.D0().o0().format(new Date(btcVar.date * 1000))), null, null);
                            String M05 = md6.M0(2131749713, null);
                            String concat = "⭐️ ".concat(md6.E(btcVar.gift.stars + btcVar.upgrade_stars, ','));
                            if (b1() || z7) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = b61.b(md6.H(',', "Gift2ButtonSell", (int) btcVar.convert_stars), new opa(this, (byte) 13), this.K0, null);
                            }
                            r2.g(M05, oxa.j1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            cwcVar2 = btcVar.gift;
                            if (cwcVar2.limited && !z7) {
                                oxa.K0(r2, this.a, cwcVar2, this.K0);
                            }
                            h1dVar = btcVar.message;
                            if (h1dVar != null && !TextUtils.isEmpty(h1dVar.text) && !z7) {
                                h1d h1dVar3 = btcVar.message;
                                r2.c(h1dVar3.text, h1dVar3.entities);
                            }
                            z = this.B2;
                            r7 = this.e2;
                            if (!z && btcVar.can_upgrade) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                                jm2 jm2Var = this.e3;
                                if (jm2Var == null) {
                                    i5 = 0;
                                    jm2Var = new jm2(0, new ysa(r7, eve.u0(eve.xi, this.K0)));
                                    this.e3 = jm2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(jm2Var, i5, 1, 33);
                                if (btcVar.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = md6.M0(2131749741, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = md6.M0(2131749740, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.f3, true);
                                r7.g(charSequence2, !this.f3);
                                r7.setOnClickListener(new ppa(this, (byte) 4));
                            } else if (!this.o2 && z && this.T1 != null && this.D2 != null && w1() >= 0 && this.D2.b(w1()) >= 0) {
                                r7.setFilled(false);
                                int b4 = this.D2.b(w1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) md6.M0(2131749721, null));
                                Object obj = this.D2.get(b4);
                                if (!(obj instanceof btc) || (cwcVar3 = ((btc) obj).gift) == null || (b2 = vci.b(cwcVar3)) == null) {
                                    z2 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z2 = true;
                                    spannableStringBuilder3.setSpan(new pn(b2, r7.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r7.i(spannableStringBuilder3, this.f3 ^ z2, z2);
                                r7.g(null, this.f3 ^ z2);
                                r7.setOnClickListener(new wpa(this, b4, (byte) 0));
                            } else if ((btcVar.gift instanceof jxc) || TextUtils.isEmpty(btcVar.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(md6.M0(2131747363, null), !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new ppa(this, (byte) 6));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                jm2 jm2Var2 = this.e3;
                                if (jm2Var2 == null) {
                                    i4 = 0;
                                    jm2Var2 = new jm2(0, new ysa(r7, eve.u0(eve.xi, this.K0)));
                                    this.e3 = jm2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(jm2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) md6.M0(2131750069, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new ppa(this, (byte) 5));
                            }
                            str2 = null;
                            str3 = null;
                            z3 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (btcVar.gift_num == 0 || (cwcVar = btcVar.gift) == null || cwcVar.title == null) {
                        M0 = md6.M0(z9 ? 2131749807 : 2131749808, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(btcVar.gift.title);
                        sb2.append(" #");
                        M0 = tm6.n(btcVar.gift_num, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z7 || !this.B2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && b1()) {
                            if (this.B2) {
                                a0 = md6.H(',', g <= 0 ? z6 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z6 ? "Gift2Info3Channel" : "Gift2Info3", (int) btcVar.convert_stars);
                            } else {
                                a0 = md6.K("Gift2Info2Out", (int) btcVar.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.B2) {
                            if (btcVar.unsaved) {
                                i3 = z6 ? 2131750051 : 2131750056;
                                str = null;
                            } else {
                                str = null;
                                i3 = z6 ? 2131750050 : 2131750055;
                            }
                            a0 = md6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = md6.a0(null, null, (!btcVar.can_upgrade || btcVar.upgrade_stars <= 0) ? 2131750044 : 2131750043, s);
                        }
                        SpannableStringBuilder X2 = pm.X2(a0);
                        if (v || !b1()) {
                            b = 1;
                            spannableStringBuilder = r34;
                        } else {
                            b = 1;
                            spannableStringBuilder = pm.I2(pm.U2(md6.M0(2131749988, str).replace(' ', (char) 160), new opa(this, b)), true);
                        }
                        byte b5 = b;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = X2;
                        charSequenceArr[b5] = " ";
                        charSequenceArr[2] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    xsaVar.i(i2, M0, charSequence, k2(btcVar.gift));
                    if (j == n) {
                    }
                    this.c2.n(md6.M0(2131750071, null), this.a, n, new rpa(this, n, b3), (n != j || n == 2666000 || v || hif.z(rd7.w1(this.a).b2(Long.valueOf(n))) || z6) ? null : md6.M0(2131750162, null), new rpa(this, n, (byte) 3));
                    r2.g(md6.M0(2131744374, null), md6.a0(null, null, 2131742030, md6.D0().r0().format(new Date(btcVar.date * 1000)), md6.D0().o0().format(new Date(btcVar.date * 1000))), null, null);
                    String M052 = md6.M0(2131749713, null);
                    String concat2 = "⭐️ ".concat(md6.E(btcVar.gift.stars + btcVar.upgrade_stars, ','));
                    if (b1()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, oxa.j1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    cwcVar2 = btcVar.gift;
                    if (cwcVar2.limited) {
                        oxa.K0(r2, this.a, cwcVar2, this.K0);
                    }
                    h1dVar = btcVar.message;
                    if (h1dVar != null) {
                        h1d h1dVar32 = btcVar.message;
                        r2.c(h1dVar32.text, h1dVar32.entities);
                    }
                    z = this.B2;
                    r7 = this.e2;
                    if (!z) {
                    }
                    if (!this.o2) {
                    }
                    if (btcVar.gift instanceof jxc) {
                    }
                    r7.setFilled(true);
                    r7.i(md6.M0(2131747363, null), !this.f3, true);
                    r7.g(null, !this.f3);
                    r7.setOnClickListener(new ppa(this, (byte) 6));
                    str2 = null;
                    str3 = null;
                    z3 = false;
                } else {
                    String M06 = md6.M0(2131749808, null);
                    this.U2 = M06;
                    xsaVar.i(0, M06, null, j2(btcVar.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.c2.n(md6.M0(2131750071, null), this.a, n, new rpa(this, n, b3), (n != j || n == 2666000 || v || hif.z(rd7.w1(this.a).b2(Long.valueOf(n))) || z6) ? null : md6.M0(2131750162, null), new rpa(this, n, (byte) 3));
            r2.g(md6.M0(2131744374, null), md6.a0(null, null, 2131742030, md6.D0().r0().format(new Date(btcVar.date * 1000)), md6.D0().o0().format(new Date(btcVar.date * 1000))), null, null);
            String M0522 = md6.M0(2131749713, null);
            String concat22 = "⭐️ ".concat(md6.E(btcVar.gift.stars + btcVar.upgrade_stars, ','));
            if (b1()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, oxa.j1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
            cwcVar2 = btcVar.gift;
            if (cwcVar2.limited) {
            }
            h1dVar = btcVar.message;
            if (h1dVar != null) {
            }
            z = this.B2;
            r7 = this.e2;
            if (!z) {
            }
            if (!this.o2) {
            }
            if (btcVar.gift instanceof jxc) {
            }
            r7.setFilled(true);
            r7.i(md6.M0(2131747363, null), !this.f3, true);
            r7.g(null, !this.f3);
            r7.setOnClickListener(new ppa(this, (byte) 6));
            str2 = null;
            str3 = null;
            z3 = false;
        }
        boolean z10 = btcVar.refunded;
        x76 x76Var = this.b2;
        if (z10) {
            x76Var.setVisibility(0);
            x76Var.setText(md6.M0(2131749922, null));
            fwe.X(x76Var, eve.k7, this.K0);
            f = 0.66f;
            f2 = 2.6666667f;
        } else if (!z3 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            f2 = 2.6666667f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.B2 && (btcVar.gift instanceof jxc) && btcVar.name_hidden) {
                x76Var.setVisibility(0);
                x76Var.setText(md6.M0((h1dVar2 == null || TextUtils.isEmpty(h1dVar2.text)) ? 2131750058 : 2131750057, null));
                fwe.X(x76Var, eve.k5, this.K0);
            } else {
                x76Var.setVisibility(8);
            }
        } else {
            f = 0.66f;
            f2 = 2.6666667f;
            x76Var.setText(pm.J2(pm.S2(md6.M0(2131750059, null), -1, 0, new xpa(this, str3, (byte) 0), null), true, pm.M(2.6666667f), pm.M(0.66f)));
            x76Var.setVisibility(0);
            fwe.X(x76Var, eve.k5, this.K0);
        }
        x76 x76Var2 = this.d2;
        if (!z3 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r14 = 0;
            x76Var2.setText(pm.J2(pm.S2(md6.M0(2131750059, null), -1, 0, new xpa(this, str3, (byte) 1), null), true, pm.M(f2), pm.M(f)));
            x76Var2.setVisibility(0);
        } else if (this.B2 && G1(this.a, j2)) {
            byte b6 = 12;
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (btcVar.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new jm2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) pm.S2(md6.M0(!btcVar.unsaved ? 2131749932 : 2131749935, null), -1, 0, new opa(this, b6), null));
                x76Var2.setText(pm.J2(spannableStringBuilder5, true, pm.M(f2), pm.M(f)));
                z4 = false;
            } else {
                z4 = false;
                x76Var2.setText(pm.J2(pm.S2(md6.M0(!btcVar.unsaved ? 2131750131 : 2131750132, null), -1, 0, new opa(this, b6), null), true, pm.M(f2), pm.M(f)));
            }
            x76Var2.setVisibility(z4 ? 1 : 0);
            r14 = z4;
        } else {
            r14 = 0;
            x76Var2.setVisibility(8);
        }
        if (this.f3) {
            E2(r14, r14, null);
            this.l1.m0(1);
            this.f3 = r14;
        }
        this.n1.setTitle(this.U2);
        H2();
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x06a7, code lost:
    
        if (((gcc) r3).drop_original_details_stars >= 0) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0841, code lost:
    
        if (r37.owner_id != null) goto L261;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0a9b  */
    /* JADX WARN: Removed duplicated region for block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0257 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ae  */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r10v40, types: [byte] */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v2, types: [android.view.ViewGroup, rqe] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [a61[], java.lang.String, qqe[]] */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r14v45 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r4v51, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r9v53, types: [android.text.SpannableString] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o2(kxc kxcVar, boolean z, TLObject tLObject, h1d h1dVar) {
        xsa xsaVar;
        Class cls;
        int i;
        int i2;
        CharSequence charSequence;
        CharSequence charSequence2;
        String M0;
        Spannable spannable;
        rqe rqeVar;
        int i3;
        Class cls2;
        byte b;
        int i4;
        ?? r14;
        ?? r13;
        uwc uwcVar;
        osa osaVar;
        boolean z2;
        cwc cwcVar;
        dsb b2;
        osa osaVar2;
        fra fraVar;
        ArrayList arrayList;
        float f;
        boolean z3;
        SpannableString spannableString;
        int i5;
        Spannable spannable2;
        int i6;
        CharSequence V;
        a9c a9cVar;
        String str;
        String str2;
        n57 n57Var;
        rqe rqeVar2;
        rqe rqeVar3;
        byte b3;
        int i7;
        bvd bvdVar;
        String str3;
        bvd bvdVar2;
        String str4;
        t1g t1gVar;
        osa osaVar3;
        kxc kxcVar2;
        long n = pth.n(kxcVar.owner_id);
        long n2 = pth.n(kxcVar.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(kxcVar.title);
        sb.append(" #");
        this.U2 = tm6.n(kxcVar.num, ',', sb);
        boolean z4 = this.N2;
        xsa xsaVar2 = this.Z1;
        if (!z4 && (osaVar3 = this.M2) != null && osaVar3.o && (kxcVar2 = osaVar3.l) != null && kxcVar2.id != kxcVar.id) {
            osaVar3.a();
            this.M2 = null;
            xsaVar2.b.setAlpha(1.0f);
            xsaVar2.c.setAlpha(0.0f);
        } else if (z4 && this.M2 == null) {
            this.M2 = new osa(xsaVar2);
        }
        byte b4 = 0;
        byte b5 = 1;
        boolean z5 = this.j3 == null;
        xsaVar2.setInWallet(z5 && this.g3 == null && C2(kxcVar));
        TextPaint textPaint = xsaVar2.K;
        boolean z6 = z5 && H1(this.a, n);
        boolean z7 = z5 && H1(this.a, n2);
        boolean J1 = J1(this.a, B1());
        v1();
        xsaVar2.f(kxcVar, z6, z7, J1);
        xsaVar2.setShowOptions(false);
        byte b6 = 2;
        byte b7 = 3;
        if (this.g3 != null) {
            if (this.i3 != null) {
                xsaVar2.j(new hra(this, (byte) 1), this.h3 == null ? null : new hra(this, (byte) 7), new ppa(this, b4), true);
                u38 u38Var = this.i3;
                u1g u1gVar = ((szf) u38Var.c).s0;
                xsaVar2.setWalletCard((u1gVar == null || (bvdVar2 = (bvd) u38Var.b) == null || (str4 = bvdVar2.address) == null || (t1gVar = (t1g) u1gVar.f.get(str4)) == null || !t1gVar.b()) ? false : true);
            } else {
                xsaVar2.j(new ppa(this, b5), this.h3 == null ? null : new ppa(this, b6), new ppa(this, b7), kxcVar.host_id != null);
            }
            mlf mlfVar = this.h3;
            if (mlfVar != null) {
                i7 = ((e) ((szf) mlfVar.d)).currentAccount;
                boolean G = u1g.G(i7, ((kxc) mlfVar.b).slug);
                mlf mlfVar2 = this.h3;
                u1g u1gVar2 = ((szf) mlfVar2.d).s0;
                boolean z8 = (u1gVar2 == null || (bvdVar = (bvd) mlfVar2.c) == null || (str3 = bvdVar.address) == null || !str3.equals(u1gVar2.T0)) ? false : true;
                zz8 zz8Var = xsaVar2.N;
                zz8Var.a(R.drawable.filled_card_color, md6.M0(z8 ? 2131742446 : 2131742452, null), false);
                zz8Var.setAlpha((G || z8) ? 1.0f : 0.5f);
            }
        }
        swc swcVar = (swc) nva.i(kxcVar.attributes, swc.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) kxcVar.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(md6.E(kxcVar.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        qwc qwcVar = (qwc) nva.i(kxcVar.attributes, qwc.class);
        if (!xsaVar2.S || qwcVar == null) {
            xsaVar = xsaVar2;
            cls = qwc.class;
            i = 33;
            spannableStringBuilder.setSpan(new am((byte) 2, jq7.T2, false), length, spannableStringBuilder.length(), 33);
        } else {
            xsaVar = xsaVar2;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(qwcVar.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
            i = 33;
            cls = qwc.class;
        }
        TL_wallet.walletTransaction wallettransaction = this.j3;
        if (wallettransaction == null || xw7.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.j3;
            if (wallettransaction2 != null) {
                M0 = md6.M0(wallettransaction2.incoming ? 2131742418 : 2131742417, null);
            } else {
                if (tLObject != null) {
                    i2 = i;
                    charSequence2 = pm.X2(md6.a0(null, null, 2131743233, pth.t(tLObject)));
                } else {
                    i2 = i;
                    if (kxcVar.released_by != null || swcVar == null) {
                        charSequence = null;
                        if (h1dVar != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(h1dVar.text);
                            n57.b(spannableStringBuilder2, h1dVar.entities, false, false, false, false, 0);
                            spannable = n57.Q5(lw3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), h1dVar.entities, textPaint.getFontMetricsInt(), false);
                        }
                        xsa xsaVar3 = xsaVar;
                        xsaVar3.h(0, spannableStringBuilder, charSequence, j2(kxcVar.released_by), null, tLObject, spannable);
                        this.n3 = null;
                        rqe rqeVar4 = this.c2;
                        rqeVar4.removeAllViews();
                        if (z) {
                            rqeVar = rqeVar4;
                            i3 = i2;
                            cls2 = cls;
                            b = 0;
                        } else {
                            ylc ylcVar = kxcVar.host_id;
                            String str5 = kxcVar.owner_address;
                            if (ylcVar != null) {
                                if (TextUtils.isEmpty(str5)) {
                                    rqeVar3 = rqeVar4;
                                    b3 = 0;
                                } else {
                                    String str6 = kxcVar.owner_address;
                                    rqeVar3 = rqeVar4;
                                    b3 = 0;
                                    V0(rqeVar3, md6.M0(2131750060, null), str6, 14.0f, 2.0f, this.K0).setOnClickListener(new qpa(this, str6, b3));
                                }
                                if (n2 != 0) {
                                    b = b3;
                                    this.n3 = ((oqe) this.c2.p(md6.M0(2131750061, null), this.a, n2, new rpa(this, n2, b3)).getChildAt(1)).getChildAt(b);
                                    r14 = 0;
                                    i4 = 1;
                                    r13 = rqeVar3;
                                    i3 = i2;
                                    cls2 = cls;
                                } else {
                                    b = b3;
                                    i3 = i2;
                                    rqeVar = rqeVar3;
                                    cls2 = cls;
                                }
                            } else {
                                i3 = i2;
                                cls2 = cls;
                                b = 0;
                                i4 = 1;
                                i4 = 1;
                                if (TextUtils.isEmpty(str5)) {
                                    rqe rqeVar5 = rqeVar4;
                                    if (n == 0) {
                                        rqeVar2 = rqeVar5;
                                        if (kxcVar.owner_name != null) {
                                            rqeVar5.g(md6.M0(2131749963, null), kxcVar.owner_name, null, null);
                                            rqeVar2 = rqeVar5;
                                        }
                                    } else {
                                        r14 = 0;
                                        this.n3 = ((oqe) this.c2.p(md6.M0(2131749963, null), this.a, n, new rpa(this, n, i4)).getChildAt(1)).getChildAt(0);
                                        r13 = rqeVar5;
                                    }
                                } else {
                                    String str7 = kxcVar.owner_address;
                                    rqeVar2 = rqeVar4;
                                    V0(rqeVar4, md6.M0(2131749963, null), str7, 14.0f, 2.0f, this.K0).setOnClickListener(new qpa(this, str7, i4));
                                }
                                r14 = 0;
                                r13 = rqeVar2;
                            }
                            W0(nva.i(kxcVar.attributes, swc.class));
                            W0(nva.i(kxcVar.attributes, wwc.class));
                            W0(nva.i(kxcVar.attributes, cls2));
                            if (!z) {
                                if (this.E2 == null) {
                                    r13.g(md6.M0(2131749931, r14), md6.H(',', "Gift2QuantityIssued1", kxcVar.availability_issued).concat(md6.H(',', "Gift2QuantityIssued2", kxcVar.availability_total)), r14, r14);
                                } else if (this.J2) {
                                    r13.g(md6.M0(2131749931, r14), md6.H(',', "Gift2QuantityIssued1", kxcVar.availability_issued).concat(md6.H(',', "Gift2QuantityIssued2", kxcVar.availability_total)), r14, r14);
                                } else {
                                    ?? r4 = (TextView) ((oqe) r13.g(md6.M0(2131749931, r14), "", r14, r14).getChildAt(i4)).getChildAt(b);
                                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                    hc6 hc6Var = new hc6(r4, pm.M(90.0f), b, this.K0);
                                    int i8 = eve.A6;
                                    hc6Var.a(eve.q1(0.21f, eve.u0(i8, this.K0)), eve.q1(0.08f, eve.u0(i8, this.K0)));
                                    spannableStringBuilder3.setSpan(hc6Var, b, i4, i3);
                                    r4.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                    if (!this.I2 && !this.J2 && (n57Var = this.E2) != null) {
                                        this.I2 = i4;
                                        int j1 = n57Var.j1();
                                        ebe ebeVar = new ebe();
                                        ebeVar.id.add(rd7.l1(j1));
                                        ConnectionsManager.getInstance(this.a).sendRequest(ebeVar, new s12(this, j1, (byte) 5));
                                    }
                                }
                                if (!TextUtils.isEmpty(kxcVar.slug) && (kxcVar.flags & 256) != 0) {
                                    vj0.h();
                                    String f2 = vj0.f(kxcVar.value_amount, kxcVar.value_currency, vj0.h().g(kxcVar.value_currency), i4);
                                    String e = vj0.h().e(kxcVar.value_amount, kxcVar.value_currency);
                                    if (TLObject.hasFlag(kxcVar.flags, TLObject.FLAG_22)) {
                                        long j = kxcVar.value_week_ago_usd_amount;
                                        if (j > 0) {
                                            byte b8 = b;
                                            str = f2;
                                            long round = Math.round(((kxcVar.value_usd_amount - j) * 100.0d) / j);
                                            if (round != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[b8] = (round > 0 ? "+" : "-") + md6.E(Math.abs(round), ' ') + "%";
                                                ?? spannableString2 = new SpannableString(md6.a0(null, null, 2131749236, objArr));
                                                spannableString2.setSpan(new ForegroundColorSpan(eve.u0(round > 0 ? eve.dk : eve.k7, this.K0)), b8, spannableString2.length(), i3);
                                                str2 = spannableString2;
                                                String M02 = md6.M0(2131749251, null);
                                                String str8 = str2;
                                                if (str2 == null) {
                                                    str8 = b50.i("~", str);
                                                }
                                                this.c2.f(M02, str8, md6.M0(2131749250, null), new y9a((Object) this, (Object) kxcVar, (Object) e, (byte) 19), null);
                                            }
                                            str2 = null;
                                            String M022 = md6.M0(2131749251, null);
                                            String str82 = str2;
                                            if (str2 == null) {
                                            }
                                            this.c2.f(M022, str82, md6.M0(2131749250, null), new y9a((Object) this, (Object) kxcVar, (Object) e, (byte) 19), null);
                                        }
                                    }
                                    str = f2;
                                    str2 = null;
                                    String M0222 = md6.M0(2131749251, null);
                                    String str822 = str2;
                                    if (str2 == null) {
                                    }
                                    this.c2.f(M0222, str822, md6.M0(2131749250, null), new y9a((Object) this, (Object) kxcVar, (Object) e, (byte) 19), null);
                                }
                            }
                            uwcVar = (uwc) nva.i(kxcVar.attributes, uwc.class);
                            if (uwcVar != null) {
                                if ((uwcVar.flags & i4) != 0) {
                                    long n3 = pth.n(uwcVar.sender_id);
                                    spannableString = new SpannableString(pth.k(yhf.w0, n3));
                                    spannableString.setSpan(new lra(this, n3, (byte) 0), 0, spannableString.length(), i3);
                                } else {
                                    spannableString = null;
                                }
                                long n4 = pth.n(uwcVar.recipient_id);
                                SpannableString spannableString3 = new SpannableString(pth.k(yhf.w0, n4));
                                spannableString3.setSpan(new lra(this, n4, i4), 0, spannableString3.length(), i3);
                                if (uwcVar.message != null) {
                                    TextPaint textPaint2 = new TextPaint((int) i4);
                                    textPaint2.setTextSize(pm.M(14.0f));
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(uwcVar.message.text);
                                    n57.b(spannableStringBuilder4, uwcVar.message.entities, false, false, false, false, 0);
                                    i5 = i4;
                                    spannable2 = n57.Q5(lw3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), false, null, 0), uwcVar.message.entities, textPaint2.getFontMetricsInt(), false);
                                } else {
                                    i5 = i4;
                                    spannable2 = null;
                                }
                                String replaceAll = md6.D0().B0().format(uwcVar.date * 1000).replaceAll("\\.", "/");
                                if (uwcVar.sender_id != uwcVar.recipient_id) {
                                    i6 = 3;
                                    if (spannableString != null) {
                                        if (spannable2 == null) {
                                            Object[] objArr2 = new Object[3];
                                            objArr2[0] = spannableString;
                                            objArr2[i5] = spannableString3;
                                            objArr2[2] = replaceAll;
                                            V = md6.V(null, null, 2131750266, objArr2);
                                        } else {
                                            Object[] objArr3 = new Object[4];
                                            objArr3[0] = spannableString;
                                            objArr3[i5] = spannableString3;
                                            objArr3[2] = replaceAll;
                                            objArr3[3] = spannable2;
                                            V = md6.V(null, null, 2131750265, objArr3);
                                        }
                                    } else if (spannable2 == null) {
                                        Object[] objArr4 = new Object[2];
                                        objArr4[0] = spannableString3;
                                        objArr4[i5] = replaceAll;
                                        V = md6.V(null, null, 2131750264, objArr4);
                                    } else {
                                        Object[] objArr5 = new Object[3];
                                        objArr5[0] = spannableString3;
                                        objArr5[i5] = replaceAll;
                                        objArr5[2] = spannable2;
                                        V = md6.V(null, null, 2131750263, objArr5);
                                    }
                                } else if (spannable2 == null) {
                                    Object[] objArr6 = new Object[2];
                                    objArr6[0] = spannableString;
                                    objArr6[i5] = replaceAll;
                                    V = md6.V(null, null, 2131750262, objArr6);
                                    i6 = 3;
                                } else {
                                    i6 = 3;
                                    Object[] objArr7 = new Object[3];
                                    objArr7[0] = spannableString;
                                    objArr7[i5] = replaceAll;
                                    objArr7[2] = spannable2;
                                    V = md6.V(null, null, 2131750261, objArr7);
                                }
                                if (G1(this.a, pth.n(kxcVar.owner_id))) {
                                    btc btcVar = this.C2;
                                    if (btcVar == null || btcVar.drop_original_details_stars < 0) {
                                        n57 n57Var2 = this.E2;
                                        if (n57Var2 != null && (a9cVar = n57Var2.k) != null) {
                                            b9c b9cVar = a9cVar.action;
                                            if (b9cVar instanceof gcc) {
                                            }
                                        }
                                    }
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
                                    linearLayout.setOrientation(0);
                                    coa coaVar = new coa(getContext());
                                    fwe.X(coaVar, eve.A6, this.K0);
                                    fwe.G(coaVar, eve.Rc, this.K0);
                                    coaVar.setTextSize(i5, 12.0f);
                                    coaVar.setGravity(i6);
                                    coaVar.setText(V);
                                    linearLayout.addView(coaVar, f2i.p(-1, -2, 1.0f, 19));
                                    ImageView imageView = new ImageView(getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    int i9 = eve.xi;
                                    km9 W = eve.W(eve.q1(0.1f, eve.u0(i9, this.K0)), 6, 6);
                                    bwe K = fwe.K(0.1f, i9);
                                    ave aveVar = this.K0;
                                    imageView.setBackground(W);
                                    fwe.j(imageView, W, null, K, aveVar);
                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                    fwe.s(imageView, i9, this.K0, PorterDuff.Mode.SRC_IN);
                                    bai.a(imageView);
                                    imageView.setOnClickListener(new pr8(this, V, (byte) 21));
                                    linearLayout.addView(imageView, f2i.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                    TableRow tableRow = new TableRow(getContext());
                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                    layoutParams.span = 2;
                                    tableRow.addView(new pqe(r13, linearLayout, true), layoutParams);
                                    r13.addView(tableRow);
                                }
                                boolean z9 = i5;
                                pqe b9 = r13.b(V);
                                b9.setFilled(z9);
                                coa coaVar2 = (coa) b9.getChildAt(0);
                                coaVar2.setTextSize(z9 ? 1 : 0, 12.0f);
                                coaVar2.setGravity(17);
                            }
                            if (this.j3 != null) {
                                n1();
                            }
                            osaVar = this.M2;
                            e61 e61Var = this.e2;
                            if (osaVar != null || !osaVar.o) {
                                if (this.j3 == null) {
                                    e61Var.setFilled(true);
                                    e61Var.i(md6.M0(2131747363, null), !this.f3, true);
                                    e61Var.g(null, !this.f3);
                                    e61Var.setOnClickListener(new hra(this, (byte) 2));
                                } else if (I1(kxcVar) && f1()) {
                                    e61Var.setFilled(true);
                                    e61Var.i(md6.M0(2131750312, null), !this.f3, true);
                                    e61Var.g(null, !this.f3);
                                    e61Var.setOnClickListener(new hra(this, (byte) 3));
                                } else if (G1(this.a, pth.n(kxcVar.owner_id)) || kxcVar.resell_amount == null || E1(this.a, kxcVar)) {
                                    if (this.P2) {
                                        if (!e1()) {
                                            HashMap hashMap = ew7.a;
                                            if (TextUtils.isEmpty(kxcVar.owner_address)) {
                                                if (kxcVar.offer_min_stars > 0) {
                                                }
                                            }
                                        }
                                        e61Var.setFilled(true);
                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("$ ");
                                        spannableStringBuilder5.setSpan(new jm2(R.drawable.settings_dollar_circle, 0), 0, 1, 33);
                                        spannableStringBuilder5.append((CharSequence) md6.M0(2131749535, null));
                                        e61Var.i(spannableStringBuilder5, !this.f3, true);
                                        e61Var.g(null, !this.f3);
                                        e61Var.setOnClickListener(new hra(this, (byte) 5));
                                    }
                                    if (!this.o2 || this.T1 == null || this.D2 == null || w1() < 0 || this.D2.b(w1()) < 0) {
                                        e61Var.setFilled(true);
                                        e61Var.i(md6.M0(2131747363, null), !this.f3, true);
                                        e61Var.g(null, !this.f3);
                                        e61Var.setOnClickListener(new hra(this, (byte) 6));
                                    } else {
                                        e61Var.setFilled(false);
                                        int b10 = this.D2.b(w1());
                                        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
                                        spannableStringBuilder6.append((CharSequence) md6.M0(2131749721, null));
                                        Object obj = this.D2.get(b10);
                                        if (!(obj instanceof btc) || (cwcVar = ((btc) obj).gift) == null || (b2 = vci.b(cwcVar)) == null) {
                                            z2 = true;
                                        } else {
                                            spannableStringBuilder6.append((CharSequence) " e");
                                            z2 = true;
                                            spannableStringBuilder6.setSpan(new pn(b2, e61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder6.length() - 1, spannableStringBuilder6.length(), 33);
                                        }
                                        e61Var.i(spannableStringBuilder6, this.f3 ^ z2, z2);
                                        e61Var.g(null, this.f3 ^ z2);
                                        e61Var.setOnClickListener(new wpa(this, b10, (byte) 3));
                                    }
                                } else {
                                    e61Var.setFilled(true);
                                    q2(kxcVar);
                                    e61Var.setOnClickListener(new hra(this, (byte) 4));
                                }
                            }
                            this.n1.setTitle(this.U2);
                            osaVar2 = this.M2;
                            if (osaVar2 != null) {
                                return;
                            }
                            boolean z10 = this.N2;
                            fra fraVar2 = new fra(this, (byte) 3);
                            fra fraVar3 = new fra(this, (byte) 4);
                            ArrayList arrayList2 = osaVar2.f;
                            xsa xsaVar4 = osaVar2.a;
                            kxc kxcVar3 = osaVar2.l;
                            if (kxcVar3 != null) {
                                arrayList = arrayList2;
                                fraVar = fraVar2;
                                if (kxcVar3.id == kxcVar.id) {
                                    z3 = osaVar2.o;
                                    f = 0.0f;
                                    if (z3) {
                                        return;
                                    }
                                    xsaVar3.b.setAlpha(f);
                                    xsaVar3.c.setAlpha(1.0f);
                                    e61Var.i(md6.M0(2131749296, null), true, true);
                                    e61Var.setFilled(true);
                                    e61Var.setOnClickListener(new hra(this, (byte) 8));
                                    int length2 = ((bta) this.S2.d).R2.length - 1;
                                    a89 a89Var = this.m1;
                                    a89Var.B0(length2);
                                    a89Var.post(new opa(this, (byte) 0));
                                    return;
                                }
                            } else {
                                fraVar = fraVar2;
                                arrayList = arrayList2;
                            }
                            if (z10) {
                                vf0 upgradeImageView = xsaVar4.getUpgradeImageView();
                                rsa rsaVar = xsaVar4.c;
                                swc upgradeImageViewAttribute = xsaVar4.getUpgradeImageViewAttribute();
                                wwc upgradePatternAttribute = xsaVar4.getUpgradePatternAttribute();
                                qwc upgradeBackdropAttribute = xsaVar4.getUpgradeBackdropAttribute();
                                swc swcVar2 = (swc) nva.i(kxcVar.attributes, swc.class);
                                wwc wwcVar = (wwc) nva.i(kxcVar.attributes, wwc.class);
                                qwc qwcVar2 = (qwc) nva.i(kxcVar.attributes, cls2);
                                osaVar2.o = true;
                                osaVar2.l = kxcVar;
                                osaVar2.r = fraVar;
                                osaVar2.s = fraVar3;
                                osaVar2.t = (float) Math.random();
                                osaVar2.m = System.currentTimeMillis();
                                f = 0.0f;
                                osaVar2.n = 0.0f;
                                osaVar2.p = false;
                                osaVar2.q = false;
                                osaVar2.o = true;
                                ksa ksaVar = osaVar2.h;
                                if (ksaVar != null) {
                                    ksaVar.a();
                                }
                                msa msaVar = new msa(rsaVar, swcVar2);
                                if (rsaVar.isAttachedToWindow() && msaVar.c) {
                                    msaVar.d.H();
                                }
                                osaVar2.h = new ksa(new isa(osaVar2, (byte) 0), osaVar2.e, new msa(upgradeImageView, upgradeImageViewAttribute), msaVar, 0.9f, osaVar2.t > 0.5f ? 3 : 2);
                                ksa ksaVar2 = osaVar2.i;
                                if (ksaVar2 != null) {
                                    ksaVar2.a();
                                }
                                osaVar2.i = new ksa(new isa(osaVar2, (byte) 0), osaVar2.g, new nsa(upgradePatternAttribute), new nsa(wwcVar), 1.0f, osaVar2.t > 0.5f ? 2 : 1);
                                ksa ksaVar3 = osaVar2.j;
                                if (ksaVar3 != null) {
                                    ksaVar3.a();
                                }
                                osaVar2.j = new ksa(new isa(osaVar2, (byte) 0), arrayList, new lsa(upgradeBackdropAttribute), new lsa(qwcVar2), 0.5f, osaVar2.t > 0.5f ? 2 : 1);
                                ksa ksaVar4 = osaVar2.k;
                                if (ksaVar4 != null) {
                                    ksaVar4.a();
                                }
                                osaVar2.k = new ksa(new isa(osaVar2, (byte) 0), arrayList, new lsa(upgradeBackdropAttribute), new lsa(qwcVar2), 1.25f, osaVar2.t > 0.5f ? 2 : 1);
                                osaVar2.b();
                                z3 = true;
                            } else {
                                f = 0.0f;
                                z3 = false;
                            }
                            if (z3) {
                            }
                        }
                        i4 = 1;
                        r14 = 0;
                        r13 = rqeVar;
                        W0(nva.i(kxcVar.attributes, swc.class));
                        W0(nva.i(kxcVar.attributes, wwc.class));
                        W0(nva.i(kxcVar.attributes, cls2));
                        if (!z) {
                        }
                        uwcVar = (uwc) nva.i(kxcVar.attributes, uwc.class);
                        if (uwcVar != null) {
                        }
                        if (this.j3 != null) {
                        }
                        osaVar = this.M2;
                        e61 e61Var2 = this.e2;
                        if (osaVar != null) {
                        }
                        if (this.j3 == null) {
                        }
                        this.n1.setTitle(this.U2);
                        osaVar2 = this.M2;
                        if (osaVar2 != null) {
                        }
                    } else {
                        charSequence2 = swcVar.name;
                    }
                }
                charSequence = charSequence2;
                if (h1dVar != null) {
                }
                spannable = null;
                xsa xsaVar32 = xsaVar;
                xsaVar32.h(0, spannableStringBuilder, charSequence, j2(kxcVar.released_by), null, tLObject, spannable);
                this.n3 = null;
                rqe rqeVar42 = this.c2;
                rqeVar42.removeAllViews();
                if (z) {
                }
                i4 = 1;
                r14 = 0;
                r13 = rqeVar;
                W0(nva.i(kxcVar.attributes, swc.class));
                W0(nva.i(kxcVar.attributes, wwc.class));
                W0(nva.i(kxcVar.attributes, cls2));
                if (!z) {
                }
                uwcVar = (uwc) nva.i(kxcVar.attributes, uwc.class);
                if (uwcVar != null) {
                }
                if (this.j3 != null) {
                }
                osaVar = this.M2;
                e61 e61Var22 = this.e2;
                if (osaVar != null) {
                }
                if (this.j3 == null) {
                }
                this.n1.setTitle(this.U2);
                osaVar2 = this.M2;
                if (osaVar2 != null) {
                }
            }
        } else {
            M0 = xw7.c(this.j3).e();
        }
        charSequence = M0;
        i2 = i;
        if (h1dVar != null) {
        }
        spannable = null;
        xsa xsaVar322 = xsaVar;
        xsaVar322.h(0, spannableStringBuilder, charSequence, j2(kxcVar.released_by), null, tLObject, spannable);
        this.n3 = null;
        rqe rqeVar422 = this.c2;
        rqeVar422.removeAllViews();
        if (z) {
        }
        i4 = 1;
        r14 = 0;
        r13 = rqeVar;
        W0(nva.i(kxcVar.attributes, swc.class));
        W0(nva.i(kxcVar.attributes, wwc.class));
        W0(nva.i(kxcVar.attributes, cls2));
        if (!z) {
        }
        uwcVar = (uwc) nva.i(kxcVar.attributes, uwc.class);
        if (uwcVar != null) {
        }
        if (this.j3 != null) {
        }
        osaVar = this.M2;
        e61 e61Var222 = this.e2;
        if (osaVar != null) {
        }
        if (this.j3 == null) {
        }
        this.n1.setTitle(this.U2);
        osaVar2 = this.M2;
        if (osaVar2 != null) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.a).b(this, jq7.M3);
        jq7.f(this.a).b(this, jq7.i4);
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        xsa xsaVar;
        dsa dsaVar;
        if (this.c3.c(4) && (xsaVar = this.Z1) != null && (dsaVar = xsaVar.Q) != null) {
            if (dsaVar.m0) {
                return;
            }
            if (dsaVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.x2 || this.c3.b <= 0 || this.e2.U || this.r3) {
            super.onBackPressed();
            return;
        }
        n57 n57Var = this.E2;
        if (n57Var != null) {
            m2(n57Var, null);
        } else {
            btc btcVar = this.C2;
            if (btcVar != null) {
                n2(btcVar, this.D2);
            } else {
                kxc kxcVar = this.G2;
                if (kxcVar != null) {
                    p2(this.F2, kxcVar, this.D2);
                }
            }
        }
        E2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.a).n(this, jq7.M3);
        jq7.f(this.a).n(this, jq7.i4);
    }

    public final int p1() {
        if (this.c3.d(1)) {
            return this.p2.getMeasuredHeight();
        }
        if (this.c3.d(2)) {
            return this.y2.getMeasuredHeight();
        }
        if (this.c3.d(3)) {
            return this.A2.getMeasuredHeight();
        }
        if (this.c3.d(4)) {
            return 0;
        }
        return this.a2.getMeasuredHeight();
    }

    public final void p2(String str, kxc kxcVar, fva fvaVar) {
        float f;
        osa osaVar;
        kxc kxcVar2;
        this.F2 = str;
        this.G2 = kxcVar;
        this.D2 = fvaVar;
        this.H2 = (this.j3 != null || kxcVar.resell_amount == null || G1(this.a, pth.n(kxcVar.owner_id)) || E1(this.a, kxcVar) || I1(kxcVar)) ? false : true;
        if (!this.N2 && (osaVar = this.M2) != null && osaVar.o && (kxcVar2 = osaVar.l) != null && kxcVar2.id != kxcVar.id) {
            osaVar.a();
            this.M2 = null;
            xsa xsaVar = this.Z1;
            xsaVar.b.setAlpha(1.0f);
            xsaVar.c.setAlpha(0.0f);
        }
        this.Y1.a(this.a, this.C2);
        o2(kxcVar, false, null, null);
        String str2 = kxcVar.owner_address;
        String str3 = kxcVar.gift_address;
        boolean z = kxcVar.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.j3;
        x76 x76Var = this.b2;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            x76Var.setVisibility(8);
        } else {
            f = 0.66f;
            x76Var.setText(pm.J2(pm.S2(md6.M0(2131750059, null), -1, 0, new xpa(this, str3, (byte) 3), null), true, pm.M(2.6666667f), pm.M(0.66f)));
            x76Var.setVisibility(0);
            fwe.X(x76Var, eve.k5, this.K0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        x76 x76Var2 = this.d2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            x76Var2.setVisibility(8);
        } else {
            x76Var2.setText(pm.J2(pm.S2(md6.M0(2131750059, null), -1, 0, new xpa(this, str3, (byte) 4), null), true, pm.M(2.6666667f), pm.M(f)));
            x76Var2.setVisibility(0);
        }
        I2();
        if (this.H2) {
            q2(kxcVar);
            this.e2.setOnClickListener(new ppa(this, (byte) 11));
        }
        boolean g1 = g1();
        e61 e61Var = this.f2;
        if ((e61Var.getVisibility() == 0) != g1) {
            e61Var.setVisibility(g1 ? 0 : 8);
            nra nraVar = this.a2;
            nraVar.setPadding(nraVar.getPaddingLeft(), nraVar.getPaddingTop(), nraVar.getPaddingRight(), pm.M(g1 ? 124.0f : 68.0f));
        }
        if (this.f3) {
            E2(0, false, null);
            this.l1.m0(1);
            this.f3 = false;
        }
        H2();
    }

    public final long q1() {
        ylc ylcVar;
        n57 n57Var = this.E2;
        if (n57Var == null) {
            btc btcVar = this.C2;
            if (btcVar != null) {
                cwc cwcVar = btcVar.gift;
                return cwcVar instanceof kxc ? pth.n(((kxc) cwcVar).owner_id) : this.R1;
            }
            kxc kxcVar = this.G2;
            if (kxcVar != null) {
                return pth.n(kxcVar.owner_id);
            }
            return 0L;
        }
        a9c a9cVar = n57Var.k;
        if (a9cVar == null) {
            return 0L;
        }
        b9c b9cVar = a9cVar.action;
        if (b9cVar instanceof ccc) {
            ylc ylcVar2 = ((ccc) b9cVar).peer;
            return ylcVar2 != null ? pth.n(ylcVar2) : n57Var.c4() ? n57.E0(this.E2.k) : yhf.h(this.a).e();
        }
        if (!(b9cVar instanceof gcc)) {
            return 0L;
        }
        gcc gccVar = (gcc) b9cVar;
        cwc cwcVar2 = gccVar.gift;
        if ((cwcVar2 instanceof kxc) && (ylcVar = cwcVar2.owner_id) != null) {
            return pth.n(ylcVar);
        }
        ylc ylcVar3 = gccVar.peer;
        if (ylcVar3 != null) {
            return pth.n(ylcVar3);
        }
        return 0L;
    }

    public final void q2(kxc kxcVar) {
        wk c = vci.c(kxcVar, xk.a);
        boolean z = kxcVar.resale_ton_only;
        xk xkVar = xk.b;
        e61 e61Var = this.e2;
        if (z) {
            e61Var.i(oxa.B1(oxa.e1(md6.a0(null, null, 2131745674, vci.c(kxcVar, xkVar).d()), true), true), !this.f3, true);
            e61Var.g(ww7.p(kxcVar) ? null : oxa.c1(md6.H(',', "ResellGiftBuyEq", (int) c.a())), !this.f3);
            return;
        }
        e61Var.i(oxa.c1(md6.H(',', "ResellGiftBuy", (int) c.a())), !this.f3, true);
        wk c2 = vci.c(kxcVar, xkVar);
        if (c2 != null && c2.b > 0 && ww7.g(this.a, kxcVar, A1())) {
            r4 = oxa.B1(oxa.e1(md6.a0(null, null, 2131745675, c2.d()), true), true);
        }
        e61Var.g(r4, !this.f3);
    }

    public final cwc r1() {
        n57 n57Var = this.E2;
        if (n57Var != null) {
            a9c a9cVar = n57Var.k;
            if (a9cVar == null) {
                return null;
            }
            b9c b9cVar = a9cVar.action;
            if (b9cVar instanceof ccc) {
                return ((ccc) b9cVar).gift;
            }
            if (b9cVar instanceof gcc) {
                return ((gcc) b9cVar).gift;
            }
        } else {
            btc btcVar = this.C2;
            if (btcVar != null) {
                return btcVar.gift;
            }
            kxc kxcVar = this.G2;
            if (kxcVar != null) {
                return kxcVar;
            }
        }
        return null;
    }

    public final void r2() {
        xsa xsaVar = this.Z1;
        xsaVar.S = true;
        nra nraVar = this.a2;
        nraVar.setPadding(nraVar.getPaddingLeft(), pm.M(18.0f), nraVar.getPaddingRight(), nraVar.getPaddingBottom());
        rqe rqeVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rqeVar.getLayoutParams();
        marginLayoutParams.bottomMargin = pm.M(9.33f);
        rqeVar.setLayoutParams(marginLayoutParams);
        xsaVar.d[0].setOnClickListener(new ppa(this, (byte) 29));
        x76 x76Var = xsaVar.H[0];
        if (x76Var != null) {
            x76Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final String s1() {
        cwc r1 = r1();
        if (!(r1 instanceof kxc)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((kxc) r1).title);
        sb.append(" #");
        return tm6.n(r3.num, ',', sb);
    }

    public final void s2(kxc kxcVar, boolean z) {
        if (z) {
            umc umcVar = new umc();
            umcVar.user_id = yhf.h(this.a).e();
            kxcVar.host_id = umcVar;
        } else {
            kxcVar.host_id = null;
        }
        this.Z1.setWalletDisplayed(z);
        I2();
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        n57 n57Var;
        a9c a9cVar;
        String str;
        if (rd7.w1(this.a).B2()) {
            kzg.b(this.a);
            return;
        }
        bvd bvdVar = this.g3;
        if (bvdVar != null && (str = this.F2) != null && this.G2 != null) {
            vie vieVar = new vie();
            vieVar.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(vieVar, new k58((fq7) this, (Object) bvdVar, str, (byte) 21));
        }
        byte b = 3;
        if (this.F2 != null && this.G2 == null) {
            bf bfVar = new bf(3, null, getContext());
            bfVar.r(500L);
            vie vieVar2 = new vie();
            vieVar2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(vieVar2, new fja(this, bfVar, b));
        } else if (this.C2 == null && (n57Var = this.E2) != null && (a9cVar = n57Var.k) != null) {
            b9c b9cVar = a9cVar.action;
            if (b9cVar instanceof ccc) {
                ccc cccVar = (ccc) b9cVar;
                if (cccVar.upgraded) {
                    if (cccVar.upgrade_msg_id != 0) {
                        bf bfVar2 = new bf(3, null, getContext());
                        bfVar2.r(500L);
                        ebe ebeVar = new ebe();
                        ebeVar.id.add(rd7.l1(cccVar.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(ebeVar, new k58((Object) this, (Object) cccVar, (Object) bfVar2, (byte) 20));
                        return;
                    }
                    if (u1() != null) {
                        bf bfVar3 = new bf(3, null, getContext());
                        bfVar3.r(500L);
                        nva.v(this.a, false).J(u1(), new qe9(this, bfVar3, (byte) 14));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final void t2(boolean z) {
        int w1 = w1();
        if (w1 >= 0) {
            int i = (z ? 1 : -1) + w1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < w1 : i2 > w1)) {
                i = i2;
            }
            fva fvaVar = this.D2;
            Object obj = (fvaVar == null || i < 0 || i >= fvaVar.e()) ? null : this.D2.get(i);
            if (obj != null) {
                if ((z ? this.X1 : this.W1) != null) {
                    if (obj instanceof btc) {
                        if (l1((z ? this.X1 : this.W1).C2, (btc) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof kxc) {
                        if (m1((z ? this.X1 : this.W1).G2, (kxc) obj)) {
                            return;
                        }
                    }
                }
                vz4 vz4Var = new vz4(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    vz4Var.r2();
                }
                zc9 zc9Var = this.Q2;
                if (zc9Var != null) {
                    vz4Var.Q2 = zc9Var;
                }
                if (this.g2) {
                    vz4Var.g2 = true;
                }
                if (obj instanceof btc) {
                    vz4Var.n2((btc) obj, this.D2);
                } else if (obj instanceof kxc) {
                    kxc kxcVar = (kxc) obj;
                    vz4Var.p2(kxcVar.slug, kxcVar, this.D2);
                }
                pm.F2(vz4Var.b);
                if (z) {
                    this.X1 = vz4Var;
                } else {
                    this.W1 = vz4Var;
                }
            }
        }
    }

    @Override // ny0
    public final void u0(int i) {
        super.u0(i);
        pm.t3(this, 0, false, null);
    }

    public final i4c u1() {
        a9c a9cVar;
        a9c a9cVar2;
        a9c a9cVar3;
        long j = this.R1;
        if (j < 0) {
            j4c j4cVar = new j4c();
            j4cVar.peer = rd7.w1(this.a).n1(j);
            n57 n57Var = this.E2;
            if (n57Var == null || (a9cVar3 = n57Var.k) == null) {
                btc btcVar = this.C2;
                if (btcVar != null) {
                    if ((btcVar.flags & 2048) == 0) {
                        return null;
                    }
                    j4cVar.saved_id = btcVar.saved_id;
                    return j4cVar;
                }
                if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
                    return j4cVar;
                }
                k4c k4cVar = new k4c();
                k4cVar.slug = this.F2;
                return k4cVar;
            }
            b9c b9cVar = a9cVar3.action;
            if (b9cVar instanceof ccc) {
                ccc cccVar = (ccc) b9cVar;
                if ((cccVar.flags & TLObject.FLAG_12) == 0) {
                    return null;
                }
                j4cVar.saved_id = cccVar.saved_id;
                return j4cVar;
            }
            if (!(b9cVar instanceof gcc)) {
                return null;
            }
            gcc gccVar = (gcc) b9cVar;
            if ((gccVar.flags & 128) == 0) {
                return null;
            }
            j4cVar.saved_id = gccVar.saved_id;
            return j4cVar;
        }
        n57 n57Var2 = this.E2;
        if (n57Var2 != null && (a9cVar2 = n57Var2.k) != null) {
            b9c b9cVar2 = a9cVar2.action;
            if ((b9cVar2 instanceof ccc) && (b9cVar2.flags & TLObject.FLAG_12) != 0) {
                ccc cccVar2 = (ccc) b9cVar2;
                j4c j4cVar2 = new j4c();
                rd7 w1 = rd7.w1(this.a);
                ylc ylcVar = cccVar2.peer;
                j4cVar2.peer = w1.n1(ylcVar != null ? pth.n(ylcVar) : n57.E0(this.E2.k));
                j4cVar2.saved_id = cccVar2.saved_id;
                return j4cVar2;
            }
        }
        if (n57Var2 != null && (a9cVar = n57Var2.k) != null) {
            b9c b9cVar3 = a9cVar.action;
            if ((b9cVar3 instanceof gcc) && (b9cVar3.flags & 128) != 0) {
                gcc gccVar2 = (gcc) b9cVar3;
                j4c j4cVar3 = new j4c();
                rd7 w12 = rd7.w1(this.a);
                ylc ylcVar2 = gccVar2.peer;
                j4cVar3.peer = w12.n1(ylcVar2 != null ? pth.n(ylcVar2) : n57.E0(this.E2.k));
                j4cVar3.saved_id = gccVar2.saved_id;
                return j4cVar3;
            }
        }
        l4c l4cVar = new l4c();
        n57 n57Var3 = this.E2;
        if (n57Var3 != null) {
            a9c a9cVar4 = n57Var3.k;
            if (a9cVar4 != null) {
                b9c b9cVar4 = a9cVar4.action;
                if ((b9cVar4 instanceof ccc) && (b9cVar4.flags & 32768) != 0) {
                    l4cVar.msg_id = ((ccc) b9cVar4).gift_msg_id;
                    return l4cVar;
                }
            }
            l4cVar.msg_id = n57Var3.j1();
            return l4cVar;
        }
        btc btcVar2 = this.C2;
        if (btcVar2 != null) {
            l4cVar.msg_id = btcVar2.msg_id;
            return l4cVar;
        }
        if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
            return l4cVar;
        }
        k4c k4cVar2 = new k4c();
        k4cVar2.slug = this.F2;
        return k4cVar2;
    }

    public final void u2() {
        kxc B1 = B1();
        if (B1 == null) {
            return;
        }
        ylc ylcVar = B1.owner_id;
        if (ylcVar == null) {
            ylcVar = B1.host_id;
        }
        long n = pth.n(ylcVar);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.z2.setText(md6.a0(null, null, 2131749699, tm6.n(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131749701, null));
        if (n == yhf.h(this.a).e() && !yhf.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            jm2 jm2Var = this.Y2;
            if (jm2Var == null) {
                jm2Var = new jm2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = jm2Var;
            }
            spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        e61 e61Var = this.e2;
        e61Var.i(spannableStringBuilder, true, true);
        e61Var.g(null, true);
        e61Var.setOnClickListener(new ppa(this, (byte) 8));
        this.Z1.setWearPreview(rd7.w1(this.a).f2(n));
        E2(2, false, null);
        this.x2 = true;
    }

    public final String v1() {
        cwc r1 = r1();
        if (!(r1 instanceof kxc) || TextUtils.isEmpty(r1.slug)) {
            return null;
        }
        return rd7.w1(this.a).S2 + "/nft/" + r1.slug;
    }

    public final void v2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new e53(), getContext());
        String M0 = md6.M0(2131749618, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(md6.M0(2131749620, null));
        b50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public final int w1() {
        int indexOf;
        fva fvaVar = this.D2;
        if (fvaVar == null) {
            return -1;
        }
        btc btcVar = this.C2;
        if (btcVar != null) {
            indexOf = fvaVar.indexOf(btcVar);
        } else {
            kxc kxcVar = this.G2;
            if (kxcVar == null) {
                return -1;
            }
            indexOf = fvaVar.indexOf(kxcVar);
        }
        if (indexOf >= 0) {
            return indexOf;
        }
        cwc r1 = r1();
        for (int i = 0; i < this.D2.e(); i++) {
            Object obj = this.D2.get(i);
            if (obj instanceof btc) {
                btc btcVar2 = this.C2;
                if (btcVar2 != null) {
                    if (l1(btcVar2, (btc) obj)) {
                        return i;
                    }
                }
                if (r1 != null) {
                    cwc cwcVar = ((btc) obj).gift;
                    if (r1 != cwcVar) {
                        if ((r1 instanceof kxc) && (cwcVar instanceof kxc) && r1.id == cwcVar.id) {
                        }
                    }
                    return i;
                }
                continue;
            } else {
                if ((obj instanceof kxc) && m1(this.G2, (kxc) obj)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final void w2(CharSequence charSequence) {
        kxc B1 = B1();
        i4c u1 = u1();
        if (u1 == null || B1 == null) {
            return;
        }
        w0c w0cVar = new w0c();
        w0cVar.stargift = u1;
        whe wheVar = new whe();
        wheVar.invoice = w0cVar;
        JSONObject u = xx0.u(this.K0, false);
        if (u != null) {
            vpb vpbVar = new vpb();
            wheVar.theme_params = vpbVar;
            vpbVar.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(wheVar, new cv0((Object) this, (Object) charSequence, (Object) B1, (Object) w0cVar, (byte) 20));
    }

    public final btc x1(boolean z) {
        int w1 = w1();
        if (w1 >= 0) {
            int i = (z ? 1 : -1) + w1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < w1 : i2 > w1)) {
                i = i2;
            }
            fva fvaVar = this.D2;
            Object obj = (fvaVar == null || i < 0 || i >= fvaVar.e()) ? null : this.D2.get(i);
            if (obj instanceof btc) {
                return (btc) obj;
            }
        }
        return null;
    }

    public final void x2() {
        kxc B1 = B1();
        Context context = getContext();
        new bz4(this.a, pth.n(B1.owner_id), new opa(this, (byte) 5), B1, this.K0, context).show();
    }

    public final kxc y1(boolean z) {
        int w1 = w1();
        if (w1 >= 0) {
            int i = (z ? 1 : -1) + w1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < w1 : i2 > w1)) {
                i = i2;
            }
            fva fvaVar = this.D2;
            Object obj = (fvaVar == null || i < 0 || i >= fvaVar.e()) ? null : this.D2.get(i);
            if (obj instanceof kxc) {
                return (kxc) obj;
            }
        }
        return null;
    }

    public final void y2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        yh5 yh5Var = this.C3;
        if ((yh5Var != null && yh5Var.c0 && this.D3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof nka)) {
                return;
            } else {
                layout = ((nka) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            b61[] b61VarArr = (b61[]) spanned.getSpans(0, spanned.length(), b61.class);
            if (b61VarArr == null || b61VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(b61VarArr[b61VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof nka)) {
                return;
            }
            nka nkaVar = (nka) view;
            primaryHorizontal = (nkaVar.getRightDrawableWidth() / 2.0f) + nkaVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        qra qraVar = this.S1;
        qraVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        yh5 yh5Var2 = this.C3;
        if (yh5Var2 != null) {
            yh5Var2.f(true);
            this.C3 = null;
        }
        yh5 yh5Var3 = new yh5(getContext(), 3);
        yh5Var3.r(!z);
        yh5Var3.v(charSequence);
        yh5Var3.q(0.0f, (iArr[0] + primaryHorizontal) - (pm.M(16.0f) + this.v0));
        yh5Var3.setTranslationY(((iArr[1] - pm.M(100.0f)) - (view.getHeight() / 2.0f)) + pm.M((z ? 18 : 0) + 4.33f));
        yh5Var3.d = 3000L;
        yh5Var3.setPadding(pm.M(16.0f) + this.v0, 0, pm.M(16.0f) + this.v0, 0);
        yh5Var3.u0 = new qi(yh5Var3, (byte) 8);
        yh5Var3.y();
        qraVar.addView(yh5Var3, f2i.c(100.0f, -1));
        this.C3 = yh5Var3;
        this.D3 = view;
    }

    @Override // nz0, ny0
    public final boolean z() {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    public final void z2() {
        kxc B1 = B1();
        Context context = getContext();
        new ax7(this.a, pth.n(B1.owner_id), new opa(this, (byte) 3), B1, this.K0, context).show();
    }
}
