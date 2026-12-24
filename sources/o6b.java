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
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_messages_getMessages;
import org.telegram.tlgen.TLMethod_payments_cancelStarGiftOnchainSale;
import org.telegram.tlgen.TLMethod_payments_depositStarGift;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_getStarGiftWithdrawalUrl;
import org.telegram.tlgen.TLMethod_payments_getUniqueStarGift;
import org.telegram.tlgen.TLMethod_payments_sendStarsForm;
import org.telegram.tlgen.TLMethod_payments_transferStarGift;
import org.telegram.tlgen.TLMethod_payments_upgradeStarGift;
import org.telegram.tlgen.TLMethod_payments_withdrawStarGift;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public class o6b extends sz0 implements tw7 {
    public static final int[] B3 = {0, 2000, 3000, 5000, 10000, 15000};
    public s8b A2;
    public View A3;
    public fc7 B2;
    public String C2;
    public TL_stars.TL_starGiftUnique D2;
    public boolean E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public a6b J2;
    public boolean K2;
    public z4b L2;
    public boolean M2;
    public an9 N2;
    public final long O1;
    public final int[] O2;
    public final a5b P1;
    public sy0 P2;
    public final w4b Q1;
    public int Q2;
    public final on4 R1;
    public String R2;
    public final View S1;
    public final HashSet S2;
    public o35 T1;
    public final HashSet T2;
    public o35 U1;
    public fo9 U2;
    public final y4b V1;
    public gp2 V2;
    public final k6b W1;
    public boolean W2;
    public final x4b X1;
    public p4b X2;
    public final ud6 Y1;
    public Float Y2;
    public final vvb Z1;
    public q5b Z2;
    public final ud6 a2;
    public ValueAnimator a3;
    public final l61 b2;
    public gp2 b3;
    public final l61 c2;
    public boolean c3;
    public boolean d2;
    public TL_wallet.nftItem d3;
    public e35 e2;
    public b4d e3;
    public final FrameLayout f2;
    public c4d f3;
    public final ud6 g2;
    public TL_wallet.walletTransaction g3;
    public final FrameLayout h2;
    public final LinearLayout h3;
    public final View i2;
    public final TextView i3;
    public final FrameLayout j2;
    public final TextView j3;
    public m6b k2;
    public View k3;
    public boolean l2;
    public n49 l3;
    public final x4b m2;
    public boolean m3;
    public final ec[] n2;
    public Boolean n3;
    public final View o2;
    public boolean o3;
    public final LinearLayout p2;
    public ArrayList p3;
    public final yi2 q2;
    public ArrayList q3;
    public final TextView r2;
    public ArrayList r3;
    public final LinearLayout s2;
    public boolean s3;
    public final yi2 t2;
    public TLRPC.PaymentForm t3;
    public boolean u2;
    public final gp2[] u3;
    public final x4b v2;
    public final y2b v3;
    public final TextView w2;
    public int w3;
    public final x4b x2;
    public Boolean x3;
    public boolean y2;
    public boolean y3;
    public TL_stars.SavedStarGift z2;
    public in5 z3;

    public o6b(Context context, int i, long j, k0c k0cVar, View view) {
        super(context, (e) null, false, false, k0cVar);
        this.l2 = false;
        this.O2 = new int[2];
        this.Q2 = -1;
        this.R2 = "";
        this.S2 = new HashSet();
        this.T2 = new HashSet();
        this.Z2 = new q5b(0, 0);
        this.c3 = true;
        this.u3 = new gp2[1];
        this.v3 = new y2b(this, (byte) 15);
        this.y3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, bm.M(82.0f) / (bm.q.y + bm.m));
        this.w = true;
        this.b = new bm6((byte) 25, context, this);
        a5b a5bVar = new a5b(this, context);
        this.P1 = a5bVar;
        w4b w4bVar = new w4b(this, context);
        this.Q1 = w4bVar;
        w4bVar.setAdapter(new io0((byte) 7, context, this));
        G2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = p0c.b5;
        r1c.h(i2, k0cVar, view2);
        FrameLayout.LayoutParams e = n6f.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(w4bVar, n6f.e(-1, -1, xw7.D1));
        H(i2);
        bm.F2(this.j1);
        a5bVar.addView(this.j1, n6f.e(-1, -1, xw7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        x4b x4bVar = new x4b(this, context, (byte) 0);
        this.X1 = x4bVar;
        x4bVar.setOrientation(1);
        x4bVar.setPadding(bm.M(14.0f) + this.s0, bm.M(16.0f), bm.M(14.0f) + this.s0, bm.M(68.0f));
        a5bVar.addView(x4bVar, n6f.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.i3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        xu2.r(textView, 1, 40.0f);
        int i4 = p0c.xi;
        r1c.X(textView, i4, k0cVar);
        linearLayout.addView(textView, n6f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.j3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        r1c.X(textView2, p0c.t6, k0cVar);
        linearLayout.addView(textView2, n6f.t(-1, 20, 1, 0, 3, 0, 0));
        x4bVar.addView(linearLayout, n6f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        ud6 ud6Var = new ud6(context, k0cVar);
        this.Y1 = ud6Var;
        int i5 = p0c.k5;
        r1c.X(ud6Var, i5, k0cVar);
        ud6Var.setTextSize(1, 12.0f);
        ud6Var.setGravity(17);
        ud6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        ud6Var.setDisablePaddingsOffsetY(true);
        x4bVar.addView(ud6Var, n6f.t(-2, -2, 1, 4, -2, 4, 16));
        ud6Var.setVisibility(8);
        vvb vvbVar = new vvb(context, k0cVar);
        this.Z1 = vvbVar;
        x4bVar.addView(vvbVar, n6f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        ud6 ud6Var2 = new ud6(context, k0cVar);
        this.a2 = ud6Var2;
        r1c.X(ud6Var2, i5, k0cVar);
        ud6Var2.setTextSize(1, 12.0f);
        ud6Var2.setGravity(17);
        ud6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        r1c.G(ud6Var2, i4, k0cVar);
        ud6Var2.setDisablePaddingsOffsetY(true);
        ud6Var2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        x4bVar.addView(ud6Var2, n6f.t(-2, -2, 1, 4, 2, 4, 8));
        ud6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.s2 = linearLayout2;
        linearLayout2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = p0c.c6;
        tx9 W = p0c.W(p0c.u0(i6, k0cVar), 21, 21);
        n1c M = r1c.M(i6);
        linearLayout2.setBackground(W);
        r1c.j(linearLayout2, W, null, M, k0cVar);
        yi2 yi2Var = new yi2(24, k0cVar, context);
        this.t2 = yi2Var;
        int i7 = p0c.b7;
        int i8 = p0c.d7;
        int i9 = p0c.e7;
        yi2Var.b(i7, i8, i9);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(yi2Var, n6f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = p0c.d5;
        r1c.X(textView3, i10, k0cVar);
        xu2.p(14.0f, 1, 2131750303, textView3, null);
        linearLayout2.addView(textView3, n6f.t(-2, -2, 16, 9, 0, 0, 0));
        x4bVar.addView(linearLayout2, n6f.t(-2, -2, 1, 0, -4, 0, 4));
        bdf.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new v2b(this, (byte) 27));
        linearLayout2.setVisibility(8);
        x4b x4bVar2 = new x4b(this, context, (byte) 1);
        this.m2 = x4bVar2;
        x4bVar2.setOrientation(1);
        x4bVar2.setPadding(bm.M(4.0f) + this.s0, bm.M(24.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        a5bVar.addView(x4bVar2, n6f.e(-1, -1, 55));
        ec[] ecVarArr = {r7, r7, r7};
        this.n2 = ecVarArr;
        ec ecVar = new ec(k0cVar, context, false);
        ecVar.a(R.drawable.menu_feature_unique, wi6.M0(2131749765, null), wi6.M0(2131749264, null));
        x4bVar2.addView(ecVarArr[0], n6f.o(-1, -2));
        ec ecVar2 = new ec(k0cVar, context, false);
        ecVar2.a(R.drawable.menu_feature_tradable, wi6.M0(2131749759, null), wi6.M0(2131749262, null));
        x4bVar2.addView(ecVarArr[1], n6f.o(-1, -2));
        ec ecVar3 = new ec(k0cVar, context, false);
        ecVar3.a(R.drawable.menu_wear, wi6.M0(2131749259, null), wi6.M0(2131749260, null));
        x4bVar2.addView(ecVarArr[2], n6f.o(-1, -2));
        View view3 = new View(context);
        this.o2 = view3;
        int i11 = p0c.X6;
        r1c.h(i11, k0cVar, view3);
        x4bVar2.addView(view3, n6f.n(1.0f / bm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.p2 = linearLayout3;
        linearLayout3.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout3.setOrientation(0);
        tx9 W2 = p0c.W(p0c.u0(i6, k0cVar), 6, 6);
        n1c M2 = r1c.M(i6);
        linearLayout3.setBackground(W2);
        r1c.j(linearLayout3, W2, null, M2, k0cVar);
        yi2 yi2Var2 = new yi2(24, k0cVar, context);
        this.q2 = yi2Var2;
        yi2Var2.b(i7, i8, i9);
        yi2Var2.setDrawUnchecked(true);
        yi2Var2.a(false, false);
        yi2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(yi2Var2, n6f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.r2 = textView4;
        r1c.X(textView4, i10, k0cVar);
        xu2.p(14.0f, 1, 2131750311, textView4, null);
        linearLayout3.addView(textView4, n6f.t(-2, -2, 16, 9, 0, 0, 0));
        x4bVar2.addView(linearLayout3, n6f.t(-2, -2, 1, 0, 0, 0, 4));
        bdf.b(linearLayout3, 0.025f, 1.5f);
        x4b x4bVar3 = new x4b(this, context, (byte) 2);
        this.v2 = x4bVar3;
        x4bVar3.setOrientation(1);
        x4bVar3.setPadding(bm.M(4.0f) + this.s0, bm.M(20.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        a5bVar.addView(x4bVar3, n6f.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.w2 = textView5;
        r1c.X(textView5, i10, k0cVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(bm.o());
        x4bVar3.addView(textView5, n6f.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        r1c.X(textView6, i10, k0cVar);
        textView6.setTextSize(1, 14.0f);
        nu9.q(textView6, 17, null, 2131749734);
        x4bVar3.addView(textView6, n6f.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(k0cVar, context, false);
        ecVar4.a(R.drawable.menu_feature_unique, wi6.M0(2131749740, null), wi6.M0(2131749741, null));
        x4bVar3.addView(r6[0], n6f.o(-1, -2));
        ec ecVar5 = new ec(k0cVar, context, false);
        ecVar5.a(R.drawable.menu_feature_cover, wi6.M0(2131749738, null), wi6.M0(2131749739, null));
        x4bVar3.addView(r6[1], n6f.o(-1, -2));
        ec ecVar6 = new ec(k0cVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(R.drawable.menu_verification, wi6.M0(2131749736, null), wi6.M0(2131749737, null));
        x4bVar3.addView(ecVarArr2[2], n6f.o(-1, -2));
        x4b x4bVar4 = new x4b(this, context, (byte) 3);
        this.x2 = x4bVar4;
        x4bVar4.setOrientation(1);
        x4bVar4.setPadding(bm.M(4.0f) + this.s0, bm.M(10.0f), bm.M(4.0f) + this.s0, bm.M(92.0f));
        a5bVar.addView(x4bVar4, n6f.e(-1, -1, 55));
        ec ecVar7 = new ec(k0cVar, context, false);
        ecVar7.a(R.drawable.menu_feature_unique, wi6.M0(2131749685, null), wi6.M0(2131749686, null));
        x4bVar4.addView(r7[0], n6f.o(-1, -2));
        ec ecVar8 = new ec(k0cVar, context, false);
        ecVar8.a(R.drawable.menu_random, wi6.M0(2131749683, null), wi6.M0(2131749684, null));
        x4bVar4.addView(r7[1], n6f.o(-1, -2));
        ec ecVar9 = new ec(k0cVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(R.drawable.menu_feature_affect, wi6.M0(2131749681, null), wi6.M0(2131749682, null));
        x4bVar4.addView(ecVarArr3[2], n6f.o(-1, -2));
        x4bVar.setAlpha(1.0f);
        x4bVar2.setAlpha(0.0f);
        x4bVar3.setAlpha(0.0f);
        x4bVar4.setAlpha(0.0f);
        k6b k6bVar = new k6b(context, k0cVar, new y2b(this, (byte) 16), new v2b(this, (byte) 28), new v2b(this, (byte) 29), new i4b(this, (byte) 0), new i4b(this, (byte) 1), new i4b(this, (byte) 2), new i4b(this, (byte) 3), new i4b(this, (byte) 4));
        this.W1 = k6bVar;
        k6bVar.N.c.setOnClickListener(new v2b(this, (byte) 24));
        int i12 = this.s0;
        k6bVar.setPadding(i12, 0, i12, 0);
        a5bVar.addView(k6bVar, n6f.e(-1, -2, 55));
        ys ysVar = this.i1;
        this.F1 = true;
        ysVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        r1c.h(i2, k0cVar, frameLayout);
        View view4 = new View(context);
        this.i2 = view4;
        r1c.h(i11, k0cVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, n6f.a(-1.0f, 1.0f / bm.p, 55));
        l61 i13 = m0c.i(24, k0cVar, context, true);
        this.b2 = i13;
        i13.i(wi6.M0(2131747424, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = n6f.d(-1, 48.0f, xw7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = bm.M(14.0f) + this.s0;
        d.rightMargin = bm.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        a5bVar.addView(frameLayout, n6f.e(-1, 72, 87));
        l61 l61Var = new l61(k0cVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        this.c2 = l61Var;
        l61Var.i(wi6.M0(2131749635, null), false, true);
        l61Var.setVisibility(8);
        l61Var.setOnClickListener(new v2b(this, (byte) 25));
        FrameLayout.LayoutParams d2 = n6f.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(l61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        r1c.h(i2, k0cVar, frameLayout2);
        ud6 ud6Var3 = new ud6(context, null);
        this.g2 = ud6Var3;
        ud6Var3.setTextSize(1, 12.0f);
        r1c.X(ud6Var3, i4, k0cVar);
        r1c.G(ud6Var3, i4, k0cVar);
        ud6Var3.setGravity(17);
        frameLayout2.addView(ud6Var3, n6f.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        a5bVar.addView(frameLayout2, n6f.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new eq7(this, (byte) 29));
        linearLayout3.setOnClickListener(new v2b(this, (byte) 26));
        on4 on4Var = new on4(context);
        this.R1 = on4Var;
        a5bVar.addView(on4Var, n6f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.j2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        a5bVar.addView(frameLayout3, n6f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        bm.F2(this.k1);
        a5bVar.addView(this.k1, n6f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        y4b y4bVar = new y4b(context);
        this.V1 = y4bVar;
        a5bVar.addView(y4bVar, n6f.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        bm.o2(new gr9(y4bVar, (byte) 13), 12.0f, 12, arrayList);
    }

    public static boolean D1(int i, TL_stars.StarGift starGift) {
        if (!l38.p(starGift)) {
            return false;
        }
        gs gsVar = pk7.u1(i).n4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !gsVar.s.f;
    }

    public static boolean F1(int i, long j) {
        return j >= 0 ? znc.h(i).e() == j : bf2.w(5, pk7.u1(i).M0(Long.valueOf(-j)));
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            return znc.h(i).e() == j;
        }
        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
        return M0 != null && M0.creator;
    }

    public static boolean I1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = qi3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(n));
            if (Z1 != null) {
                TLRPC.EmojiStatus emojiStatus = Z1.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(vvb vvbVar, String str, String str2, float f, float f2, k0c k0cVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return vvbVar.g(str, str2, null, null);
        }
        float M = bm.M(f);
        TextView s4bVar = new s4b(vvbVar.getContext(), M);
        s4bVar.setTypeface(bm.r1("fonts/rmono.ttf"));
        int i = 0;
        s4bVar.setTextSize(0, M);
        s4bVar.setLineSpacing(bm.O(f2), 1.0f);
        r1c.X(s4bVar, p0c.A6, k0cVar);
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
                spannableStringBuilder.setSpan(new fs4(p0c.s6, k0cVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        s4bVar.setText(spannableStringBuilder);
        return vvbVar.d(s4bVar, str);
    }

    public static void W0(vvb vvbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = wi6.M0(2131750301, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = wi6.M0(2131750294, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = wi6.M0(2131750302, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        vvbVar.f(str, starGiftAttribute.name, y1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void h2(e eVar) {
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        T.showAsSheet(eVar, kh0Var);
    }

    public static SpannableStringBuilder k2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new gp2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new gp2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        bm.M2(spannableStringBuilder, spannableString, "👌");
        bm.M2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean l1(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
        if (savedStarGift == savedStarGift2) {
            return true;
        }
        if (savedStarGift == null) {
            return false;
        }
        TL_stars.StarGift starGift = savedStarGift.gift;
        TL_stars.StarGift starGift2 = savedStarGift2.gift;
        if (starGift != starGift2) {
            return ((starGift instanceof TL_stars.TL_starGiftUnique) && (starGift2 instanceof TL_stars.TL_starGiftUnique)) ? starGift.id == starGift2.id : (starGift instanceof TL_stars.TL_starGift) && (starGift2 instanceof TL_stars.TL_starGift) && starGift.id == starGift2.id && savedStarGift.date == savedStarGift2.date;
        }
        return true;
    }

    public static boolean m1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
        if (tL_starGiftUnique == tL_starGiftUnique2) {
            return true;
        }
        if (tL_starGiftUnique != null) {
            return tL_starGiftUnique.id == tL_starGiftUnique2.id || TextUtils.equals(tL_starGiftUnique.slug, tL_starGiftUnique2.slug);
        }
        return false;
    }

    public static String n1(int i) {
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        wi6 D0 = wi6.D0();
        return wi6.a0(null, null, 2131742157, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String s1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? wi6.M0(2131750104, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return j47.m(r3.num, ',', sb);
    }

    public static String y1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return wi6.M0(2131749338, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return wi6.M0(2131749339, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return wi6.M0(2131749341, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return wi6.M0(2131749340, null);
        }
        if (!(starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
            return "";
        }
        int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        return i <= 0 ? "<0.1%" : fc.K0(i);
    }

    @Override // sz0, ry0
    public final boolean A() {
        if (this.Z2.c(4)) {
            boolean z = this.W1.N.j0;
        }
        return false;
    }

    public final TL_stars.TL_starGiftUnique A1() {
        TL_stars.StarGift q1 = q1();
        if (q1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) q1;
        }
        return null;
    }

    public final boolean A2() {
        if (!l38.p(A1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = wi6.M0(2131749818, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131749406, null);
        if (f1()) {
            alertDialog$Builder.j(wi6.M0(2131750346, null), new o3b(this, (byte) 2));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override // ry0
    public final boolean B() {
        if (this.Z2.c(4) && this.W1.N.j0) {
            return false;
        }
        return this.c0;
    }

    public final boolean B1(boolean z) {
        return (w1(z) == null && x1(z) == null) ? false : true;
    }

    public final boolean B2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!vu8.B(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || l38.p(tL_starGiftUnique)) {
            return false;
        }
        c F = c.F(this.a);
        return c.b(tL_starGiftUnique.owner_address, F.A()) || F.D().c(tL_starGiftUnique.gift_address);
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        sy0 sy0Var = new sy0(this, (byte) 10);
        this.P2 = sy0Var;
        return sy0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, hb5 hb5Var) {
        TLMethod_payments_getStarGiftWithdrawalUrl tLMethod_payments_getStarGiftWithdrawalUrl;
        TL_stars.InputSavedStarGift t1 = t1();
        if (t1 == null) {
            if (hb5Var != null) {
                hb5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TLMethod_payments_withdrawStarGift tLMethod_payments_withdrawStarGift = new TLMethod_payments_withdrawStarGift();
            tLMethod_payments_withdrawStarGift.keep_on_profile = this.y3;
            tLMethod_payments_withdrawStarGift.stargift = t1;
            tLMethod_payments_withdrawStarGift.tmp_password = bArr;
            tLMethod_payments_getStarGiftWithdrawalUrl = tLMethod_payments_withdrawStarGift;
        } else {
            TLMethod_payments_getStarGiftWithdrawalUrl tLMethod_payments_getStarGiftWithdrawalUrl2 = new TLMethod_payments_getStarGiftWithdrawalUrl();
            tLMethod_payments_getStarGiftWithdrawalUrl2.stargift = t1;
            tLMethod_payments_getStarGiftWithdrawalUrl2.tmp_password = bArr;
            tLMethod_payments_getStarGiftWithdrawalUrl = tLMethod_payments_getStarGiftWithdrawalUrl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarGiftWithdrawalUrl, new bk1(this, hb5Var, twoStepVerificationActivity, z));
    }

    public final void C2(boolean z, de deVar, r11 r11Var, Runnable runnable) {
        r11Var.d();
        znc h = znc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            Z1(z, r11Var, runnable);
        } else {
            C1(tmppassword2.tmp_password, null, z, new hb5(this, z, r11Var, runnable, deVar));
        }
    }

    @Override // ry0
    public final boolean D(MotionEvent motionEvent) {
        if (this.Z2.c(4)) {
            boolean z = this.W1.N.j0;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D2(int i, boolean z, n68 n68Var) {
        int i2;
        in5 in5Var;
        a6b a6bVar;
        ValueAnimator valueAnimator = this.a3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.a3 = null;
        }
        k6b k6bVar = this.W1;
        if (i != 1) {
            bm.r(k6bVar.q0);
        }
        if (!this.c3) {
            this.Y2 = Float.valueOf(this.P1.b());
        }
        q5b q5bVar = this.Z2;
        this.Z2 = new q5b(q5bVar == null ? (byte) 0 : q5bVar.b, i);
        sy0 sy0Var = this.P2;
        int finalHeight = k6bVar.getFinalHeight();
        int o1 = o1();
        if (this.Z2.d(1)) {
            FrameLayout frameLayout = this.h2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                sy0Var.H(finalHeight, o1 + i2);
                if (this.Z2.b == 0 && (a6bVar = this.J2) != null) {
                    a6bVar.c();
                }
                q5b q5bVar2 = this.Z2;
                x4b x4bVar = this.x2;
                x4b x4bVar2 = this.v2;
                x4b x4bVar3 = this.m2;
                x4b x4bVar4 = this.X1;
                if (z) {
                    q5bVar2.c = 1.0f;
                    O1();
                    x4bVar4.setVisibility(i == 0 ? 0 : 8);
                    x4bVar3.setVisibility(i == 1 ? 0 : 8);
                    x4bVar2.setVisibility(i == 2 ? 0 : 8);
                    x4bVar.setVisibility(i != 3 ? 8 : 0);
                    F2();
                    if (n68Var != null) {
                        n68Var.run();
                    }
                } else {
                    x4bVar4.setVisibility(q5bVar2.b(0) ? 0 : 8);
                    x4bVar3.setVisibility(this.Z2.b(1) ? 0 : 8);
                    x4bVar2.setVisibility(this.Z2.b(2) ? 0 : 8);
                    x4bVar.setVisibility(this.Z2.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.a3 = ofFloat;
                    ofFloat.addUpdateListener(new bca(this, (byte) 13));
                    this.a3.addListener(new q4b(this, i, n68Var));
                    this.a3.setInterpolator(a73.h);
                    this.a3.setDuration(320L);
                    this.a3.start();
                    q5b q5bVar3 = this.Z2;
                    mf0[] mf0VarArr = k6bVar.d;
                    byte b = q5bVar3.a;
                    byte b2 = q5bVar3.b;
                    if (b != b2) {
                        cd9 x = mf0VarArr[b].getImageReceiver().x();
                        cd9 x2 = mf0VarArr[b2].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                    }
                }
                in5Var = this.z3;
                if (in5Var == null) {
                    in5Var.f(true);
                    this.z3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        sy0Var.H(finalHeight, o1 + i2);
        if (this.Z2.b == 0) {
            a6bVar.c();
        }
        q5b q5bVar22 = this.Z2;
        x4b x4bVar5 = this.x2;
        x4b x4bVar22 = this.v2;
        x4b x4bVar32 = this.m2;
        x4b x4bVar42 = this.X1;
        if (z) {
        }
        in5Var = this.z3;
        if (in5Var == null) {
        }
    }

    @Override // sz0
    public final int E0() {
        return bm.M(12.0f);
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                return peer != null && qi3.n(peer) == znc.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, A) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void E2(boolean z) {
        o6b o6bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        pk7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean I1 = I1(this.a, A1());
        boolean z2 = !I1;
        boolean I12 = I1(this.a, A1());
        l61 l61Var = this.b2;
        if (I12) {
            pk7.u1(this.a).x5(p1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            o6bVar = this;
        } else {
            long p1 = p1();
            if (p1 >= 0) {
                if (!znc.h(this.a).p()) {
                    b41 P = j().P(R.raw.star_premium_2, bm.R2(wi6.M0(2131750337, null), -1, 2, new y2b(this, (byte) 7), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                pk7 u1 = pk7.u1(this.a);
                l61Var.setLoading(true);
                pk7.u1(this.a).G0().a(p1, new ohc((Object) this, (Object) u1, p1, (byte) 8));
                return;
            }
            o6bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = A1.id;
            pk7.u1(o6bVar.a).x5(o6bVar.p1(), tL_inputEmojiStatusCollectible, A1, null);
        }
        l99 l99Var = o6bVar.W1.J[1];
        if (I1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750339;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750336;
        }
        l99Var.a(i, wi6.M0(i2, null), true);
        if (o6bVar.u2) {
            o6bVar.dismiss();
            return;
        }
        byte b = 16;
        n68 n68Var = new n68(b, o6bVar, z2);
        if (o6bVar.Z2.c(0)) {
            n68Var.run();
        } else {
            o6bVar.D2(0, true, n68Var);
        }
        l61Var.i(wi6.M0(2131747424, null), !o6bVar.c3, true);
        l61Var.g(null, !o6bVar.c3);
        l61Var.setOnClickListener(new v2b(o6bVar, b));
    }

    @Override // sz0
    public final CharSequence F0() {
        return this.R2;
    }

    public final void F2() {
        FrameLayout frameLayout = this.h2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.j2;
        FrameLayout frameLayout3 = this.f2;
        if (visibility != 0) {
            frameLayout3.setTranslationY(0.0f);
            frameLayout.setTranslationY(0.0f);
            frameLayout2.setTranslationY(0.0f);
        } else {
            frameLayout3.setTranslationY(this.Z2.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.Z2.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.Z2.a(1) * (-frameLayout.getMeasuredHeight()));
        }
    }

    public final void G2() {
        boolean B1 = B1(false);
        w4b w4bVar = this.Q1;
        w4bVar.setPosition(B1 ? 1 : 0);
        w4bVar.D(false);
        if (this.A2 == null || B1(true) || this.A2.e() >= this.A2.c()) {
            return;
        }
        this.A2.a();
    }

    public final boolean H1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!vu8.B(tL_starGiftUnique) || !l38.p(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.d3 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || qi3.n(peer) != znc.h(this.a).e()) {
            return !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.F(this.a).A());
        }
        return true;
    }

    public final void H2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        TL_wallet.nftItem nftitem = this.d3;
        LinearLayout linearLayout = this.s2;
        if (nftitem == null || A1 == null) {
            linearLayout.setVisibility(8);
            return;
        }
        this.Y1.setVisibility(8);
        this.a2.setVisibility(8);
        linearLayout.setVisibility(0);
        this.t2.a(A1.host_id != null, linearLayout.isAttachedToWindow());
    }

    public final TL_wallet.nftItem I2() {
        TL_wallet.nftItem nftitem = this.d3;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (B2(A1)) {
            return c.F(this.a).g(A1);
        }
        return null;
    }

    public final void J1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.D2 = tL_starGiftUnique;
        o2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void K1(de deVar, fc7 fc7Var) {
        deVar.dismiss();
        this.G2 = true;
        l2(fc7Var, null);
        super.show();
    }

    public final void L1(de deVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            deVar.dismiss();
            this.I2 = true;
            n2(savedStarGift, null);
            super.show();
            return;
        }
        deVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            b41 Q = j41.b0(T).Q(R.raw.error, 36, wi6.M0(2131748221, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void M1(long j) {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (this.b2.R || A1 == null || D1(this.a, A1) || H1(A1)) {
            return;
        }
        if (l38.p(A1) && !pk7.u1(this.a).n4.B0.f) {
            e T = LaunchActivity.T();
            dismiss();
            if (T != null) {
                T.presentFragment(new hub());
                return;
            }
            return;
        }
        if (l38.p(A1)) {
            if (this.D2 == null || !this.E2 || j == znc.h(this.a).e()) {
                a1(A1, j, null, true, null);
                return;
            }
            k25 k25Var = new k25(getContext(), this.H0, A1, j);
            k25Var.A1 = new cp1((Object) this, (Object) k25Var, (Object) A1, j, (byte) 9);
            k25Var.show();
            return;
        }
        jk jkVar = A1.resale_ton_only ? jk.b : jk.a;
        if (this.D2 == null || !this.E2 || j == znc.h(this.a).e()) {
            this.b2.setLoading(true);
            a9b.u(this.a, jkVar).E(A1, j, null, true, new g3b(this, null, jkVar, A1, j, null, true));
        } else {
            k25 k25Var2 = new k25(getContext(), this.H0, A1, j);
            k25Var2.A1 = new up1(this, k25Var2, A1, j, jkVar, (byte) 3);
            k25Var2.show();
        }
    }

    public final void N1() {
        p4b p4bVar = this.X2;
        if (p4bVar != null && !p4bVar.I) {
            p4bVar.dismiss();
        }
        String u1 = u1();
        p4b p4bVar2 = new p4b(this, getContext(), u1, u1, this.H0);
        this.X2 = p4bVar2;
        p4bVar2.j2 = new hm8(this, (byte) 21);
        p4bVar2.show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0088, code lost:
    
        if (org.telegram.tgnet.TLObject.hasFlag(r8.flags, 65536) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00bb, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
    
        if (((org.telegram.tgnet.TLRPC.TL_messageActionStarGiftUnique) r6).can_craft_at > 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (r6.can_craft_at > 0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O1() {
        TL_stars.TL_starGiftUnique A1;
        y4b y4bVar = this.V1;
        a5b a5bVar = this.P1;
        this.X1.setAlpha(this.Z2.a(0));
        this.m2.setAlpha(this.Z2.a(1));
        this.v2.setAlpha(this.Z2.a(2));
        this.x2.setAlpha(this.Z2.a(3));
        FrameLayout frameLayout = this.f2;
        frameLayout.setAlpha(1.0f - this.Z2.a(4));
        k6b k6bVar = this.W1;
        k6bVar.d(this.Z2);
        ImageView imageView = k6bVar.S;
        if (this.Z2.c(0) && (A1 = A1()) != null && !A1.crafted) {
            if (pk7.u1(this.a).n4.B0.f) {
                TL_wallet.nftItem I2 = I2();
                c[] cVarArr = c.U;
                if (I2 != null) {
                    TL_stars.StarGift starGift = I2.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        if (!starGift.crafted) {
                        }
                    }
                }
            }
            if (G1(this.a, qi3.n(A1.owner_id))) {
                fc7 fc7Var = this.B2;
                if (fc7Var != null) {
                    TLRPC.Message message = fc7Var.k;
                    if (message != null) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        }
                    }
                } else {
                    TL_stars.SavedStarGift savedStarGift = this.z2;
                    if (savedStarGift != null) {
                        if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        }
                    }
                }
                imageView.setVisibility(r6);
                y4bVar.setAlpha(this.Z2.a(0) * Utilities.l(bm.B1(a5bVar.b() - y4bVar.getHeight(), 0.0f, bm.M(32.0f))));
                a5bVar.c();
                a5bVar.invalidate();
                frameLayout.setVisibility(this.Z2.c(4) ? 8 : 0);
                F2();
            }
        }
        int i = 8;
        imageView.setVisibility(i);
        y4bVar.setAlpha(this.Z2.a(0) * Utilities.l(bm.B1(a5bVar.b() - y4bVar.getHeight(), 0.0f, bm.M(32.0f))));
        a5bVar.c();
        a5bVar.invalidate();
        frameLayout.setVisibility(this.Z2.c(4) ? 8 : 0);
        F2();
    }

    public final void P1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        if (getContext() == null) {
            return;
        }
        if (tL_error == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
            }
            j41.c0("NULL_ERROR");
            return;
        }
        byte b = 0;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_account_getPassword(), new w2b(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                l38.v(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                j41.e0(tL_error);
                return;
            } else {
                m0c.x(null, 2131750638, j41.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.u0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = wi6.M0(2131749800, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = p0c.d5;
        r1c.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((wi6.a0 ? 5 : 3) | 48);
        textView.setText(bm.W2(wi6.M0(2131749804, null)));
        linearLayout.addView(textView, n6f.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, n6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(wi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), wi6.a0 ? 0 : bm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        r1c.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((wi6.a0 ? 5 : 3) | 48);
        textView2.setText(bm.W2(wi6.M0(2131749803, null)));
        if (wi6.a0) {
            linearLayout2.addView(textView2, n6f.o(-1, -2));
            linearLayout2.addView(imageView, n6f.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, n6f.o(-2, -2));
            linearLayout2.addView(textView2, n6f.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, n6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(wi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), wi6.a0 ? 0 : bm.M(11.0f), 0);
        r1c.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        r1c.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((wi6.a0 ? 5 : 3) | 48);
        textView3.setText(bm.W2(wi6.M0(2131749802, null)));
        if (wi6.a0) {
            linearLayout3.addView(textView3, n6f.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, n6f.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, n6f.o(-2, -2));
            linearLayout3.addView(textView3, n6f.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(wi6.M0(2131749799, null), new ila(this, (byte) 13));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            r1c.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            nu9.q(textView4, (wi6.a0 ? i : 3) | 48, null, 2131749801);
            linearLayout.addView(textView4, n6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(wi6.M0(2131747424, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(deVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // sz0
    public final boolean Q0() {
        return false;
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!l38.B(A1)) {
            fbb.k1(getContext(), this.a, A1, new m4b(this, A1, (byte) 2), this.H0);
        } else if (f1()) {
            V1();
        } else {
            l38.v(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ed A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R1() {
        int i;
        CharSequence V;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        long j;
        String str;
        String str2;
        ArrayList arrayList;
        String str3;
        long j2;
        String str4;
        TL_wallet.nftItem nftitem;
        String str5;
        b4d b4dVar = this.e3;
        if (b4dVar != null) {
            i = ((e) b4dVar.c).currentAccount;
            if (!x6d.G(i, b4dVar.a.slug)) {
                b4d b4dVar2 = this.e3;
                x6d x6dVar = b4dVar2.c.p0;
                if (x6dVar == null || (nftitem = b4dVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(x6dVar.Q0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    j41 j3 = j();
                    k0c k0cVar = this.H0;
                    TL_stars.TL_starGiftUnique A1 = A1();
                    ArrayList arrayList2 = new ArrayList(pk7.u1(i2).n4.E0.f);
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
                        if (A1 == null || (str4 = A1.title) == null || !lowerCase.equals(str4.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase(locale))) {
                            a9b v = a9b.v(i2, z);
                            v.U();
                            ArrayList arrayList4 = v.H;
                            int size2 = arrayList4.size();
                            ArrayList arrayList5 = arrayList4;
                            int i5 = z;
                            while (i5 < size2) {
                                Object obj = arrayList5.get(i5);
                                int i6 = i5 + 1;
                                tL_starGiftUnique = A1;
                                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                                if (starGift != null) {
                                    arrayList = arrayList5;
                                    String str8 = starGift.title;
                                    if (str8 != null) {
                                        str2 = str7;
                                        if (lowerCase.equals(str8.replaceAll(str7, "").toLowerCase(Locale.ROOT))) {
                                            str3 = starGift.title;
                                            j2 = starGift.id;
                                        }
                                    } else {
                                        str2 = str7;
                                    }
                                } else {
                                    str2 = str7;
                                    arrayList = arrayList5;
                                }
                                arrayList5 = arrayList;
                                A1 = tL_starGiftUnique;
                                str7 = str2;
                                i5 = i6;
                            }
                            tL_starGiftUnique = A1;
                            j = 0;
                            str = null;
                            if (str != null) {
                                str = str6.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
                            }
                            String str9 = str;
                            SpannableString spannableString = new SpannableString(str9);
                            spannableString.setSpan(new r4b(new boolean[1], i2, context, k0cVar, j, str9, str6), 0, spannableString.length(), 33);
                            arrayList3.add(spannableString);
                            z = 0;
                            i3 = i4;
                            A1 = tL_starGiftUnique;
                        } else {
                            str3 = A1.title;
                            j2 = A1.gift_id;
                            tL_starGiftUnique = A1;
                        }
                        str = str3;
                        j = j2;
                        if (str != null) {
                        }
                        String str92 = str;
                        SpannableString spannableString2 = new SpannableString(str92);
                        spannableString2.setSpan(new r4b(new boolean[1], i2, context, k0cVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        A1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = wi6.V(null, null, 2131742577, objArr);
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
                        V = wi6.V(null, null, 2131742578, spannableStringBuilder, o40.h(1, arrayList3));
                    }
                    b41 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    f31 f31Var = M.e;
                    if (f31Var instanceof i31) {
                        TextView textView = ((i31) f31Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            b4d b4dVar3 = this.e3;
            dismiss();
            Objects.requireNonNull(b4dVar3);
            bm.h3(new jha(b4dVar3, (byte) 17), 250L);
        }
    }

    public final void S1() {
        if (znc.h(this.a).p() && (I1(this.a, A1()) || this.W2)) {
            E2(false);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        TLRPC.Peer peer = A1.owner_id;
        if (peer == null) {
            peer = A1.host_id;
        }
        long n = qi3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.w2.setText(wi6.a0(null, null, 2131749733, j47.m(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131749735, null));
        if (!znc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            gp2 gp2Var = this.V2;
            if (gp2Var == null) {
                gp2Var = new gp2(R.drawable.msg_mini_lock3, 0);
                this.V2 = gp2Var;
            }
            spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        l61 l61Var = this.b2;
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new v2b(this, (byte) 12));
        this.W1.setWearPreview(pk7.u1(this.a).d2(n));
        D2(2, true, null);
    }

    public final void T1(boolean z) {
        int i;
        fc7 fc7Var = this.B2;
        int i2 = 0;
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
                }
            }
            i = 0;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                i = savedStarGift.can_craft_at;
            }
            i = 0;
        }
        byte b = 1;
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder.a.S = wi6.M0(2131749677, null);
            alertDialog$Builder.a.U = wi6.a0(null, null, 2131749678, wi6.x(i, true));
            o40.v(null, 2131747424, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(A1.gift_address) && !pk7.u1(this.a).n4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = wi6.M0(2131749692, null);
            alertDialog$Builder2.a.U = wi6.M0(2131749693, null);
            o40.v(null, 2131747424, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.b(this.a, A1.gift_id, A1.getDocument(), A1.title);
            if (c1()) {
                n5b n5bVar = this.W1.N;
                TL_stars.TL_starGiftUnique A12 = A1();
                if (A12 == null) {
                    n5bVar.getClass();
                } else {
                    while (true) {
                        l5b[] l5bVarArr = n5bVar.n;
                        if (i2 >= l5bVarArr.length) {
                            break;
                        }
                        l5b l5bVar = l5bVarArr[i2];
                        TL_stars.StarGift starGift = l5bVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            l5bVar.a(A12, true);
                            break;
                        }
                        i2++;
                    }
                    n5bVar.e(true);
                }
            }
        }
        this.W1.N.setOnCraft(new e3b(this, b));
        if (this.U2 == null) {
            fo9 fo9Var = new fo9(this.a, A1.gift_id);
            this.U2 = fo9Var;
            fo9Var.a();
        }
        this.W1.N.setOnAddGift(new m4b(this, A1, b));
        this.W1.N.setOnClose(new j4b(this, b));
        this.W1.N.setOnPendingTap(new j4b(this, (byte) 2));
        D2(4, true, null);
    }

    public final j41 U0() {
        iy0 iy0Var = this.c;
        b41.a(iy0Var, new v4b(this, iy0Var));
        return new j41(iy0Var, this.H0);
    }

    public final void U1(long j) {
        byte b = 0;
        if (j <= 0 || !moc.c(pk7.u1(this.a).a2(j))) {
            new a45(getContext(), this.a, j, null, new b3b(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, bm.W2(wi6.a0(null, null, 2131743219, qi3.s(j)))).k(false);
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        byte b = 0;
        if (A1 == null || !A1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = wi6.M0(2131750176, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131749545, null);
            alertDialog$Builder.j(wi6.M0(2131750346, null), new o3b(this, b));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (f1()) {
            r38 r38Var = new r38(this.a, this.H0, new h3b(this, r5, A1, (byte) 1), getContext());
            r38[] r38VarArr = {r38Var};
            jk jkVar = jk.b;
            long j = A1.getResellAmount(jkVar).b;
            r38Var.q1 = true;
            r38Var.r1 = j;
            r38Var.n1.setText(wi6.M0(2131750176, null));
            if (j > 0) {
                String b2 = ik.j(j, jkVar).b();
                EditTextBoldCursor editTextBoldCursor = r38Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                r38Var.s1 = true;
                editTextBoldCursor.setText(b2);
                r38Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            r38Var.z0(r38Var.o1);
            r38VarArr[0].show();
        }
    }

    public final void W1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            r38[] r38VarArr = new r38[1];
            r38VarArr[0] = new r38(this.a, this.H0, new h3b(this, r38VarArr, A1, (byte) 0), getContext());
            gs gsVar = pk7.u1(this.a).n4;
            r38 r38Var = r38VarArr[0];
            boolean z = (A1 == null || !A1.onchain_sale) ? gsVar.t.f : A1.fixed_sale;
            r38Var.t1 = z;
            if (!r38Var.q1) {
                r38Var.n1.setText(wi6.M0(z ? 2131749420 : 2131749407, null));
            }
            r38Var.z0(r38Var.o1);
            r38VarArr[0].show();
        }
    }

    public final void X0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        a6b a6bVar;
        Runnable runnable;
        Runnable zz8Var;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = wi6.M0(2131750301, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = wi6.M0(2131750294, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = wi6.M0(2131750302, null);
            c = 0;
        }
        if (this.K2 || ((a6bVar = this.J2) != null && a6bVar.o)) {
            f6b f6bVar = new f6b(getContext(), this.H0, new e3b(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            vvb vvbVar = this.Z1;
            tableRow.addView(new uvb(vvbVar, M0), layoutParams);
            tableRow.addView(new svb(vvbVar, f6bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            vvbVar.addView(tableRow);
            a6b a6bVar2 = this.J2;
            if (a6bVar2 != null) {
                if (c == 0) {
                    a6bVar2.d = f6bVar;
                }
                if (c == 1) {
                    a6bVar2.c = f6bVar;
                }
                if (c == 2) {
                    a6bVar2.b = f6bVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        h61[] h61VarArr = new h61[1];
        Integer[] numArr = new Integer[1];
        String y1 = y1(starGiftAttribute.rarity, numArr);
        boolean z = this.N2 != null && (q1() instanceof TL_stars.TL_starGiftUnique);
        if (z) {
            zz8Var = new qma((Object) this, (Object) starGiftAttribute, (byte) 16);
        } else {
            if (!(starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
                runnable = null;
                TableRow f = this.Z1.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
                h61VarArr[0] = (h61) ((svb) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof svb) {
                    svb svbVar = (svb) childAt;
                    if (svbVar.getChildCount() > 0 && (svbVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) svbVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (i61 i61Var : (i61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), i61.class)) {
                                i61Var.n = bm.M(1.0f);
                                int u0 = p0c.u0(p0c.C6, this.H0);
                                Integer num = i61Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(u0);
                                    i61Var.f = num;
                                }
                                i61Var.h = num.intValue() == u0 ? 0.12f : 0.14f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new z3b(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), bm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    k91 k91Var = new k91(getContext(), p0c.u0(p0c.C6, this.H0));
                    k91Var.setContentDescription(wi6.M0(2131749645, null));
                    k91Var.setOnClickListener(new wsa(f, (byte) 6));
                    bdf.b(k91Var, 0.15f, 1.5f);
                    viewGroup.addView(k91Var, n6f.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new xn3(runnable, (byte) 10));
                return;
            }
            zz8Var = new zz8((Object) this, (Object) zArr, (Object) starGiftAttribute, (Object) h61VarArr, (byte) 29);
        }
        runnable = zz8Var;
        TableRow f2 = this.Z1.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
        h61VarArr[0] = (h61) ((svb) f2.getChildAt(1)).getChildAt(0);
        if (z) {
        }
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            k0c k0cVar = this.H0;
            l61 l61Var = this.b2;
            Objects.requireNonNull(l61Var);
            byte b = 8;
            qc7 qc7Var = new qc7(l61Var, b);
            j41 j = j();
            y2b y2bVar = new y2b(this, b);
            HashMap hashMap = l38.a;
            if (A1 == null || TextUtils.isEmpty(A1.slug)) {
                return;
            }
            TLMethod_payments_cancelStarGiftOnchainSale tLMethod_payments_cancelStarGiftOnchainSale = new TLMethod_payments_cancelStarGiftOnchainSale();
            tLMethod_payments_cancelStarGiftOnchainSale.slug = A1.slug;
            l38.s(context, i, tLMethod_payments_cancelStarGiftOnchainSale, Boolean.valueOf(A1.fixed_sale), k0cVar, qc7Var, j, new qb5(A1, context, i, k0cVar, l38.j(A1), y2bVar), null);
        }
    }

    public final void Y0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        k0c k0cVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(imageView, i3, k0cVar, mode);
        linearLayout.addView(imageView, n6f.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = p0c.l5;
        r1c.X(textView, i4, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, n6f.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            r1c.s(imageView2, i4, this.H0, mode);
            linearLayout.addView(imageView2, n6f.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1(long j) {
        in5 in5Var = this.z3;
        if (in5Var != null) {
            in5Var.f(true);
            this.z3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T == null || moc.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == znc.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void Z0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            a9b.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        TLRPC.Update update = updates.update;
        if (update instanceof TL_update.TL_updateNewMessage) {
            message = ((TL_update.TL_updateNewMessage) update).message;
        } else {
            if (updates.updates != null) {
                for (int i = 0; i < updates.updates.size(); i++) {
                    TLRPC.Update update2 = updates.updates.get(i);
                    if (update2 instanceof TL_update.TL_updateNewMessage) {
                        message = ((TL_update.TL_updateNewMessage) update2).message;
                        break;
                    }
                }
            }
            message = null;
        }
        if (message == null) {
            a9b.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift != null && (!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) ? !(!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) ? !(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftSlug) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((TL_stars.TL_inputSavedStarGiftSlug) inputSavedStarGift).slug) : savedStarGift.saved_id != ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id) : savedStarGift.msg_id == ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id)) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                this.K2 = true;
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                TL_stars.SavedStarGift savedStarGift2 = this.z2;
                savedStarGift2.gift = tL_messageActionStarGiftUnique.gift;
                int i2 = savedStarGift2.flags | 8;
                savedStarGift2.msg_id = message.id;
                savedStarGift2.flags = i2 & (-2049);
                savedStarGift2.saved_id = 0L;
                savedStarGift2.unsaved = !tL_messageActionStarGiftUnique.saved;
                savedStarGift2.refunded = tL_messageActionStarGiftUnique.refunded;
                savedStarGift2.can_upgrade = false;
                savedStarGift2.can_resell_at = tL_messageActionStarGiftUnique.can_resell_at;
                savedStarGift2.can_transfer_at = tL_messageActionStarGiftUnique.can_transfer_at;
                savedStarGift2.can_export_at = tL_messageActionStarGiftUnique.can_export_at;
                n2(savedStarGift2, this.A2);
                this.p3 = null;
                this.K2 = false;
                s8b s8bVar = this.A2;
                if (s8bVar != null) {
                    s8bVar.d();
                } else {
                    a9b.v(this.a, false).M(this.O1);
                }
                bm.g3(runnable);
                return;
            }
        }
        if (this.A2 == null) {
            a9b.v(this.a, false).M(p1());
        }
        this.K2 = true;
        this.z2 = null;
        this.y2 = false;
        fc7 fc7Var = new fc7(this.a, message, false, false);
        fc7Var.X5();
        l2(fc7Var, this.A2);
        this.p3 = null;
        this.K2 = false;
        bm.g3(runnable);
    }

    public final void Z1(boolean z, r11 r11Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        vh vhVar = new vh((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.Z = b;
        twoStepVerificationActivity.b0 = vhVar;
        twoStepVerificationActivity.a0 = r1();
        twoStepVerificationActivity.y0(new dra(this, runnable, r11Var, twoStepVerificationActivity));
    }

    public final void a1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, k25 k25Var) {
        j41 j2;
        s8b s8bVar = this.A2;
        if (k25Var != null) {
            iy0 iy0Var = k25Var.c;
            bm.x1(iy0Var.findFocus());
            j2 = new j41(iy0Var, this.H0);
        } else {
            j2 = j();
        }
        byte b = 0;
        l38.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new l3b(this, k25Var, b), j2, new m3b(this, k25Var, b), new n3b(s8bVar, tL_starGiftUnique, (byte) 0), null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a2() {
        int i;
        TLRPC.Message message;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        int i2;
        int i3;
        TLRPC.Message message2;
        TLRPC.Message message3;
        in5 in5Var = this.z3;
        if (in5Var != null) {
            in5Var.f(true);
            this.z3 = null;
        }
        if (A2()) {
            return;
        }
        fc7 fc7Var = this.B2;
        if (fc7Var != null && (message3 = fc7Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    fc7 fc7Var2 = this.B2;
                    if (fc7Var2 != null && (message2 = fc7Var2.k) != null) {
                        TLRPC.MessageAction messageAction2 = message2.action;
                        if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            i3 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_transfer_at;
                            z2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    TL_stars.SavedStarGift savedStarGift = this.z2;
                    i3 = savedStarGift != null ? savedStarGift.can_transfer_at : 0;
                    z2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                    return;
                }
                TL_stars.SavedStarGift savedStarGift2 = this.z2;
                if (savedStarGift2 != null) {
                    TL_stars.StarGift starGift = savedStarGift2.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        i2 = savedStarGift2.can_export_at;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        int max = currentTime <= i2 ? 0 : Math.max(1, Math.round(Math.max(0, i2 - currentTime) / 86400.0f));
                        c35 c35Var = new c35();
                        c35Var.a = wi6.M0(2131749814, null);
                        c35Var.c = true;
                        c35Var.d = max;
                        c35Var.e = new dh(this, currentTime, i2, max, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        e35 e35Var = new e35(context2, i4, false, yk0.a(i4).b(), null, c35Var, this.H0);
                        e35[] e35VarArr = {e35Var};
                        e35Var.show();
                        return;
                    }
                }
                fc7 fc7Var3 = this.B2;
                if (fc7Var3 == null || (message = fc7Var3.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction3 = message.action;
                if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                    TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                        i2 = tL_messageActionStarGiftUnique.can_export_at;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique;
                        int currentTime2 = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        if (currentTime2 <= i2) {
                        }
                        c35 c35Var2 = new c35();
                        c35Var2.a = wi6.M0(2131749814, null);
                        c35Var2.c = true;
                        c35Var2.d = max;
                        c35Var2.e = new dh(this, currentTime2, i2, max, e35VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        e35 e35Var2 = new e35(context22, i42, false, yk0.a(i42).b(), null, c35Var2, this.H0);
                        e35[] e35VarArr2 = {e35Var2};
                        e35Var2.show();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        TL_stars.SavedStarGift savedStarGift3 = this.z2;
        i = savedStarGift3 != null ? savedStarGift3.can_transfer_at : 0;
        if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
        }
    }

    public final boolean b1() {
        TLRPC.Peer peer;
        if (t1() == null) {
            return false;
        }
        fc7 fc7Var = this.B2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (fc7Var != null) {
            TLRPC.MessageAction messageAction = fc7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!fc7Var.Y3() || ((fc7.E0(this.B2.k) > znc.h(this.a).e() ? 1 : (fc7.E0(this.B2.k) == znc.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && G1(this.a, qi3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) pk7.u1(this.a).n4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.B2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                int g = ((int) pk7.u1(this.a).n4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i = this.a;
                long j = this.O1;
                if (G1(i, j)) {
                    int i2 = this.z2.flags;
                    if (((j < 0 ? 2048 : 8) & i2) != 0 && (i2 & 16) != 0 && (i2 & 2) != 0 && g > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, cqc cqcVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder W2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
            str = moc.l(Z1);
            chat = Z1;
        } else {
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
                chat = M0;
            } else {
                str = M0.title;
                chat = M0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new p5b(getContext(), A1, chat), n6f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        r1c.X(textView, p0c.d5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            W2 = spannableStringBuilder;
        } else {
            W2 = bm.W2(j2 > 0 ? wi6.K("Gift2TransferPriceText", (int) j2, ',', r1(), qi3.s(j)) : wi6.a0(null, null, 2131749813, r1(), str));
        }
        textView.setText(W2);
        linearLayout.addView(textView, n6f.t(-1, -2, 48, 24, 4, 24, 4));
        vvb vvbVar = new vvb(getContext(), this.H0);
        W0(vvbVar, a9b.i(A1.attributes, TL_stars.starGiftAttributeModel.class));
        W0(vvbVar, a9b.i(A1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        W0(vvbVar, a9b.i(A1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(A1.slug) && (A1.flags & 256) != 0) {
            mj0.h();
            vvbVar.g(wi6.M0(2131749281, null), o40.j("~", mj0.f(A1.value_currency, mj0.h().g(A1.value_currency), A1.value_amount, true)), null, null);
        }
        linearLayout.addView(vvbVar, n6f.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? fbb.U0(wi6.a0(null, null, 2131749820, Integer.valueOf((int) j2))) : wi6.M0(2131749821, null), new u72(cqcVar, (byte) 3));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.V0 = z;
        deVar.show();
    }

    public final boolean c1() {
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || A1.crafted || l38.p(A1)) {
            return false;
        }
        if (pk7.u1(this.a).n4.B0.f) {
            TL_wallet.nftItem I2 = I2();
            c[] cVarArr = c.U;
            if (I2 != null) {
                TL_stars.StarGift starGift = I2.gift;
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                    return true;
                }
            }
        }
        if (!G1(this.a, qi3.n(A1.owner_id))) {
            return false;
        }
        fc7 fc7Var = this.B2;
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            if (message == null) {
                return false;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return false;
            }
            i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                return false;
            }
            i = savedStarGift.can_craft_at;
        }
        return i > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= i;
    }

    public final void c2(long j, cqc cqcVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            fc7 fc7Var = this.B2;
            if (fc7Var == null || (message = fc7Var.k) == null) {
                return;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return;
            }
            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
            if (!(tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                return;
            } else {
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            }
        } else {
            j2 = savedStarGift.transfer_stars;
        }
        b2(j, j2, null, true, cqcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d1() {
        if (this.d3 == null && t1() != null) {
            fc7 fc7Var = this.B2;
            if (fc7Var != null) {
                TLRPC.Message message = fc7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean Y3 = fc7Var.Y3();
                            boolean z = fc7.E0(this.B2.k) == znc.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return G1(this.a, qi3.n(peer));
                            }
                            if (!Y3 || z) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                TL_stars.SavedStarGift savedStarGift = this.z2;
                if (savedStarGift != null) {
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (!(starGift2 instanceof TL_stars.TL_starGift) || starGift2.limited || starGift2.availability_total > 0 || starGift2.auction || savedStarGift.refunded || !G1(this.a, this.O1)) {
                    }
                }
            }
        }
        return false;
    }

    public final void d2() {
        TL_stars.InputSavedStarGift t1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        in5 in5Var = this.z3;
        if (in5Var != null) {
            in5Var.f(true);
            this.z3 = null;
        }
        if (this.a3 != null || (t1 = t1()) == null) {
            return;
        }
        fc7 fc7Var = this.B2;
        long j4 = this.O1;
        if (fc7Var != null) {
            TLRPC.MessageAction messageAction = fc7Var.k.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                return;
            }
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
            j2 = tL_messageActionStarGift.gift.id;
            j3 = tL_messageActionStarGift.upgrade_stars;
            z = tL_messageActionStarGift.name_hidden;
            TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGift.message;
            z2 = (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) ? false : true;
            j = 0;
            z3 = tL_messageActionStarGift.peer instanceof TLRPC.TL_peerChannel;
            str = tL_messageActionStarGift.prepaid_upgrade_hash;
            z4 = tL_messageActionStarGift.prepaid_upgrade ? qi3.n(tL_messageActionStarGift.from_id) != this.B2.d1() : tL_messageActionStarGift.upgrade_separate;
        } else {
            j = 0;
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift == null) {
                return;
            }
            TL_stars.StarGift starGift = savedStarGift.gift;
            j2 = starGift.id;
            j3 = savedStarGift.upgrade_stars;
            z = (starGift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden;
            TLRPC.TL_textWithEntities tL_textWithEntities2 = savedStarGift.message;
            z2 = (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? false : true;
            z3 = j4 < 0;
            TL_stars.SavedStarGift savedStarGift2 = this.z2;
            str = savedStarGift2.prepaid_upgrade_hash;
            z4 = savedStarGift2.upgrade_separate;
        }
        TextView textView = this.r2;
        if (z) {
            textView.setText(wi6.M0(z3 ? 2131750312 : 2131750313, null));
        } else if (z2) {
            textView.setText(wi6.M0(2131750310, null));
        } else {
            textView.setText(wi6.M0(2131750311, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        yi2 yi2Var = this.q2;
        yi2Var.a(z5, false);
        if (this.p3 == null) {
            a9b.v(this.a, false).H(j2, new b3b(this, (byte) 2));
        } else if (j3 > j || this.t3 != null) {
            e2();
            return;
        }
        if (j3 > j || this.t3 != null) {
            return;
        }
        this.s3 = true;
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        if (TextUtils.isEmpty(str)) {
            TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = yi2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = t1;
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = pk7.u1(this.a).l1(j4);
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = by0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new o4b(this, (byte) 0));
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.M3;
        k6b k6bVar = this.W1;
        if (i != i3) {
            if (i == xw7.h4) {
                k6bVar.setInWallet(this.g3 == null && this.d3 == null && B2(A1()));
                return;
            }
            return;
        }
        if (this.A2 == ((r8b) objArr[1])) {
            n5b n5bVar = k6bVar.N;
            if (n5bVar == null || !n5bVar.j0) {
                G2();
            }
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        if (this.Z2.c(4) && this.W1.N.j0) {
            return;
        }
        fo9 fo9Var = this.U2;
        if (fo9Var != null) {
            fo9Var.b();
            this.U2 = null;
        }
        b41.h(this.c);
        a6b a6bVar = this.J2;
        if (a6bVar != null) {
            a6bVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        ArrayList<TL_stars.StarsAmount> arrayList;
        String A;
        TL_stars.TL_starGiftUnique A1;
        TLRPC.Peer peer;
        if (this.g3 == null) {
            int i = this.a;
            TL_stars.TL_starGiftUnique A12 = A1();
            boolean z = (this.d3 == null && !E1(A1()) && ((A1 = A1()) == null || (peer = A1.host_id) == null || qi3.n(peer) != znc.h(this.a).e())) ? false : true;
            HashMap hashMap = t28.a;
            if (A12 != null && !TextUtils.isEmpty(A12.gift_address) && !TextUtils.isEmpty(A12.owner_address) && !TextUtils.isEmpty(A12.slug) && !z && A12.offer_min_amount > 0 && (((arrayList = A12.resell_amount) == null || arrayList.isEmpty()) && pk7.u1(i).n4.B0.f)) {
                long n = qi3.n(A12.owner_id);
                if ((n == 0 || n != znc.h(i).e()) && (TextUtils.isEmpty(A12.owner_address) || (A = c.F(i).A()) == null || !c.b(A12.owner_address, A))) {
                    return true;
                }
            }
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
    public final void e2() {
        long j;
        boolean z;
        boolean z2;
        byte b;
        int i;
        String M0;
        String M02;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        fc7 fc7Var = this.B2;
        if (fc7Var != null) {
            TLRPC.MessageAction messageAction = fc7Var.k.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                return;
            }
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
            j = tL_messageActionStarGift.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift == null) {
                return;
            }
            j = savedStarGift.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        }
        if (this.p3 != null) {
            if (j > 0 || this.t3 != null) {
                long j2 = 0;
                if (this.t3 != null) {
                    for (int i2 = 0; i2 < this.t3.invoice.prices.size(); i2++) {
                        j2 += this.t3.invoice.prices.get(i2).amount;
                    }
                }
                a6b a6bVar = this.J2;
                k6b k6bVar = this.W1;
                if (a6bVar == null) {
                    a6bVar = new a6b(k6bVar);
                    this.J2 = a6bVar;
                }
                ArrayList arrayList = this.p3;
                k6b k6bVar2 = a6bVar.a;
                ArrayList arrayList2 = a6bVar.g;
                ArrayList arrayList3 = a6bVar.f;
                ArrayList arrayList4 = a6bVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((y5b) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = a9b.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    y5b y5bVar = new y5b(k6bVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (k6bVar2.isAttachedToWindow() && y5bVar.c) {
                        y5bVar.d.H();
                    }
                    arrayList4.add(y5bVar);
                }
                ArrayList j4 = a9b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new x5b((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = a9b.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new z5b((TL_stars.starGiftAttributePattern) obj4));
                }
                k6bVar.setPreviewingAttributes(this.p3);
                long j6 = this.O1;
                if (z) {
                    z2 = true;
                    k6bVar.i(1, wi6.M0(2131749973, null), wi6.a0(null, null, 2131749974, qi3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    k6bVar.i(1, wi6.M0(2131749751, null), wi6.M0(2131749752, null), null);
                }
                l61 l61Var = this.b2;
                l61Var.setFilled(z2);
                l61Var.g(null, z2);
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.r3 != null) {
                        for (int i7 = 0; i7 < this.r3.size(); i7++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) this.r3.get(i7);
                            if (starGiftUpgradePrice.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    ArrayList arrayList5 = this.q3;
                    FrameLayout frameLayout = this.h2;
                    if (arrayList5 == null || starGiftUpgradePrice == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.g2.setText(bm.I2(bm.R2("**" + wi6.M0(2131749770, null) + "**", -1, 0, new y2b(this, (byte) 4), null), false, bm.M(0.6666667f), bm.M(0.66f)));
                    }
                    F2();
                    gp2[] gp2VarArr = this.u3;
                    if (z) {
                        l61Var.i(fbb.V0(wi6.a0(null, null, 2131749978, Long.valueOf(j2)), 1.13f, gp2VarArr), true, true);
                    } else {
                        l61Var.i(fbb.V0(wi6.a0(null, null, 2131749777, Long.valueOf(j2)), 1.13f, gp2VarArr), true, true);
                    }
                } else {
                    l61Var.i(wi6.M0(2131751773, null), true, true);
                }
                l61Var.setOnClickListener(new v2b(this, (byte) 14));
                View view = this.o2;
                ec[] ecVarArr = this.n2;
                LinearLayout linearLayout = this.p2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    ec ecVar = ecVarArr[0];
                    String M03 = wi6.M0(2131749765, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = wi6.a0(null, null, 2131749977, qi3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = wi6.M0(2131749767, null);
                    }
                    ecVar.a(R.drawable.menu_feature_unique, M03, M0);
                    ec ecVar2 = ecVarArr[i];
                    String M04 = wi6.M0(2131749762, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = qi3.r(this.a, j6);
                        M02 = wi6.a0(null, null, 2131749976, objArr);
                    } else {
                        M02 = wi6.M0(2131749764, null);
                    }
                    ecVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ecVarArr[b].a(R.drawable.menu_feature_tradable, wi6.M0(2131749759, null), z ? wi6.a0(null, null, 2131749975, qi3.r(this.a, j6)) : wi6.M0(2131749761, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ecVarArr[0].a(R.drawable.menu_feature_unique, wi6.M0(2131749765, null), wi6.M0(2131749264, null));
                    ecVarArr[1].a(R.drawable.menu_feature_tradable, wi6.M0(2131749759, null), wi6.M0(2131749262, null));
                    ecVarArr[2].a(R.drawable.menu_wear, wi6.M0(2131749259, null), wi6.M0(2131749260, null));
                }
                bm.g3(new a3b(this, j2, b));
            }
        }
    }

    public final boolean f1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || TextUtils.isEmpty(A1.slug)) {
            return false;
        }
        if (this.d3 == null && !H1(A1) && !E1(A1) && (!l38.B(A1) || !F1(this.a, qi3.n(A1.owner_id)))) {
            return false;
        }
        gs gsVar = pk7.u1(this.a).n4;
        if (gsVar.B0.f) {
            return gsVar.s.f || gsVar.t.f || H1(A1);
        }
        return false;
    }

    public final void f2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A2() || I2() == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        c35 c35Var = new c35();
        c35Var.a = wi6.M0(2131749814, null);
        c35Var.b = true;
        c35Var.e = new k4b(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        e35 e35Var = new e35(context, i, false, yk0.a(i).b(), null, c35Var, this.H0);
        e35[] e35VarArr = {e35Var};
        e35Var.show();
    }

    public final boolean g1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        return (!this.d2 || !this.E2 || this.D2 == null || A1 == null || A1.resell_amount == null || z1() != znc.h(this.a).e() || D1(this.a, A1) || H1(A1)) ? false : true;
    }

    public final void g2(ArrayList arrayList, int i, dv7 dv7Var) {
        if (i >= arrayList.size()) {
            return;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i);
        ir2 ir2Var = new ir2((ry0) this, (Object) arrayList, i, (Object) dv7Var, (byte) 8);
        dv7 dv7Var2 = new dv7((Object) this, (Object) tL_starGiftUnique, (Object) dv7Var, (byte) 13);
        int i2 = this.a;
        c F = c.F(i2);
        long e = znc.h(i2).e();
        qma qmaVar = new qma((Object) ir2Var, (Object) dv7Var2, (byte) 21);
        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
        tLMethod_payments_depositStarGift.peer = pk7.u1(i2).l1(e);
        tLMethod_payments_depositStarGift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_payments_depositStarGift, new tc((byte) 0), new fb5(this, qmaVar, F, i2, e, tL_starGiftUnique, ir2Var, dv7Var2));
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = wi6.M0(2131750178, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131750179, null);
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            alertDialog$Builder.j(wi6.M0(2131747398, null), new l4b(this, A1, (byte) 1));
        }
        vu8.z(null, 2131752564, alertDialog$Builder, null);
    }

    public final void i1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, r11 r11Var, e35 e35Var) {
        TL_wallet.nftItem I2 = I2();
        TL_stars.TL_starGiftUnique A1 = A1();
        if (I2 == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.d3 != null;
        String r1 = r1();
        r11Var.d();
        y3b y3bVar = new y3b(this, j2, r11Var, j, A1, I2, e35Var, z, r1);
        if (stargiftdepositpayload != null) {
            y3bVar.a(stargiftdepositpayload);
            return;
        }
        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
        tLMethod_payments_depositStarGift.peer = pk7.u1(this.a).l1(j);
        tLMethod_payments_depositStarGift.slug = A1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_payments_depositStarGift, new tc(b), new sv0((Object) this, (Object) r11Var, (Object) e35Var, (Object) y3bVar, (byte) 16));
    }

    public final SpannableStringBuilder i2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = qi3.q(pk7.u1(this.a).d2(qi3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return bm.R2(wi6.a0(null, null, 2131749954, o40.j("@", q)), -1, 0, new r3b(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    @Override // ry0, jh0
    public j41 j() {
        return new j41(this.j2, this.H0);
    }

    public final void j1(long j, cqc cqcVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift t1 = t1();
        if (t1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                fc7 fc7Var = this.B2;
                if (fc7Var == null || (message = fc7Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = qi3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.O1;
            }
            long j3 = n;
            if (j2 <= 0) {
                TLMethod_payments_transferStarGift tLMethod_payments_transferStarGift = new TLMethod_payments_transferStarGift();
                tLMethod_payments_transferStarGift.stargift = t1;
                tLMethod_payments_transferStarGift.to_id = pk7.u1(this.a).l1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_transferStarGift, new yw6(this, cqcVar, j, j3, (byte) 2));
                return;
            }
            a9b v = a9b.v(this.a, false);
            if (!v.e) {
                v.o(new zb9((Object) this, (Object) v, j, (Object) cqcVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = t1;
            tL_inputInvoiceStarGiftTransfer.to_id = pk7.u1(this.a).l1(j);
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = by0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new zg5(this, tL_inputInvoiceStarGiftTransfer, j, j3, cqcVar));
        }
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return i2(starGift.released_by);
    }

    @Override // ry0
    public final void k0() {
        in5 in5Var = this.z3;
        if (in5Var != null) {
            in5Var.f(true);
            this.z3 = null;
        }
    }

    public final void k1() {
        TL_stars.InputSavedStarGift t1;
        long j;
        l61 l61Var = this.b2;
        if (l61Var.R || (t1 = t1()) == null) {
            return;
        }
        fc7 fc7Var = this.B2;
        String str = null;
        long j2 = 0;
        if (fc7Var != null) {
            TLRPC.MessageAction messageAction = fc7Var.k.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                return;
            }
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
            j = tL_messageActionStarGift.upgrade_stars;
            if (j <= 0) {
                str = tL_messageActionStarGift.prepaid_upgrade_hash;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift == null) {
                return;
            }
            j = savedStarGift.upgrade_stars;
            if (j <= 0) {
                str = savedStarGift.prepaid_upgrade_hash;
            }
        }
        if (j > 0 || this.t3 != null) {
            l61Var.setLoading(true);
            yi2 yi2Var = this.q2;
            if (j > 0) {
                TLMethod_payments_upgradeStarGift tLMethod_payments_upgradeStarGift = new TLMethod_payments_upgradeStarGift();
                tLMethod_payments_upgradeStarGift.keep_original_details = yi2Var.a.q;
                tLMethod_payments_upgradeStarGift.stargift = t1;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_upgradeStarGift, new nwa(this, t1, (byte) 4));
                return;
            }
            int i = 0;
            a9b v = a9b.v(this.a, false);
            if (!v.e) {
                v.o(new qma((Object) this, (Object) v, (byte) 19));
                return;
            }
            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
            tLMethod_payments_sendStarsForm.form_id = this.t3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = yi2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = t1;
                tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = pk7.u1(this.a).l1(this.O1);
                tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = this.t3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new ku0((Object) this, (Object) str, (Object) t1, j2, (byte) 6));
        }
    }

    @Override // ry0
    public final void l0() {
        super.l0();
        try {
            H(p0c.b5);
            k6b k6bVar = this.W1;
            if (k6bVar != null) {
                k6bVar.l();
            }
            gp2 gp2Var = this.b3;
            if (gp2Var != null) {
                Drawable drawable = gp2Var.c;
                if (drawable instanceof l6b) {
                    ((l6b) drawable).d.setColor(p0c.u0(p0c.xi, this.H0));
                    l61 l61Var = this.b2;
                    if (l61Var != null) {
                        l61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:323:0x0360, code lost:
    
        if (G1(r53.a, qi3.n(r3)) != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x036f, code lost:
    
        if (r44 > 0) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x03b6, code lost:
    
        if (r42 == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x03b8, code lost:
    
        if (r30 == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x03bc, code lost:
    
        if (r27 <= 0) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x03be, code lost:
    
        r6 = null;
        r2 = wi6.a0(null, null, 2131750077, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x03cf, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x03d3, code lost:
    
        if (r37 == false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x03d5, code lost:
    
        if (r23 != false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x03d7, code lost:
    
        r2 = wi6.a0(null, null, 2131750055, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x03e4, code lost:
    
        if (r23 == false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x03e6, code lost:
    
        r2 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x03eb, code lost:
    
        r2 = wi6.K(r2, (int) r10, ',', r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x03f9, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x03e9, code lost:
    
        r2 = "Gift2InfoOut";
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x03fb, code lost:
    
        if (r23 == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x03fd, code lost:
    
        if (r39 == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x03ff, code lost:
    
        r2 = "Gift2InfoChannelConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x040c, code lost:
    
        r2 = wi6.H(',', r2, (int) r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x0402, code lost:
    
        r2 = "Gift2InfoConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0405, code lost:
    
        if (r39 == false) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0407, code lost:
    
        r2 = "Gift2Info3Channel";
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x040a, code lost:
    
        r2 = "Gift2Info3";
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x03b4, code lost:
    
        if (r2 > 0) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00db, code lost:
    
        if (r5.id != r11.id) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x079d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0947  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x08aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x07ca  */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [gp2[], h61[], uvb[]] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l2(fc7 fc7Var, s8b s8bVar) {
        boolean z;
        TLRPC.Peer peer;
        TL_stars.StarGift starGift;
        TLRPC.Peer peer2;
        long j;
        long j2;
        int i;
        boolean z2;
        boolean z3;
        TLRPC.Peer peer3;
        boolean z4;
        boolean z5;
        String str;
        boolean z6;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        boolean z7;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        TL_stars.StarGift starGift2;
        int i2;
        String M0;
        String str2;
        String M02;
        boolean z8;
        CharSequence charSequence;
        int i3;
        CharSequence concat;
        int i4;
        vvb vvbVar;
        long j3;
        String str3;
        boolean z9;
        int i5;
        boolean z10;
        TL_stars.StarGift starGift3;
        TLRPC.Document document;
        boolean z11;
        boolean z12;
        boolean z13;
        int i6;
        CharSequence charSequence2;
        String M03;
        ?? r14;
        CharSequence charSequence3;
        String str4;
        String M04;
        a6b a6bVar;
        boolean z14;
        String str5;
        String str6;
        boolean z15;
        float f;
        String M05;
        ud6 ud6Var;
        int i7;
        int i8;
        TLObject d2;
        boolean z16;
        boolean z17;
        a6b a6bVar2;
        TL_stars.InputSavedStarGift t1;
        if (fc7Var == null || fc7Var.k == null) {
            return;
        }
        boolean z18 = false;
        this.y2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities3 = null;
        this.z2 = null;
        this.B2 = fc7Var;
        this.A2 = s8bVar;
        this.V1.set(fc7Var);
        long e = znc.h(this.a).e();
        boolean z19 = fc7.E0(fc7Var.k) == e;
        TLRPC.MessageAction messageAction = fc7Var.k.action;
        boolean z20 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        k6b k6bVar = this.W1;
        l61 l61Var = this.b2;
        if (!z20) {
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return;
            }
            if (!(((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift instanceof TL_stars.TL_starGift)) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique) {
                    if (tL_messageActionStarGiftUnique.name_hidden) {
                        d2 = null;
                    } else {
                        pk7 u1 = pk7.u1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        d2 = u1.d2(peer4 != null ? qi3.n(peer4) : fc7Var.d1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z21 = tL_messageActionStarGiftUnique.refunded;
                    o2(tL_starGiftUnique, z21, d2, tL_messageActionStarGiftUnique.message);
                    z12 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift4 = tL_messageActionStarGiftUnique.gift;
                    boolean z22 = (tL_messageActionStarGiftUnique.upgrade ^ true) == fc7Var.Y3();
                    if (fc7.E0(fc7Var.k) == e) {
                        z22 = false;
                    }
                    if (!this.H2 && !this.I2 && this.B2 != null && (t1 = t1()) != null) {
                        this.H2 = true;
                        a9b.v(this.a, false).J(t1, new b3b(this, b));
                    }
                    if (this.K2 || (a6bVar2 = this.J2) == null || !a6bVar2.o || (r5 = a6bVar2.l) == null) {
                        z16 = z22;
                        z17 = z21;
                    } else {
                        z16 = z22;
                        if (starGift4 != null) {
                            z17 = z21;
                        } else {
                            z17 = z21;
                        }
                        a6bVar2.a();
                        this.J2 = null;
                        k6bVar.b.setAlpha(1.0f);
                        k6bVar.c.setAlpha(0.0f);
                    }
                    z3 = false;
                    peer3 = null;
                    z14 = z19;
                    starGift2 = starGift4;
                    z13 = z16;
                    z11 = z17;
                    z9 = true;
                    str3 = null;
                    if (this.m3) {
                        l61Var.setFilled(z9);
                        l61Var.i(wi6.M0(2131749694, str3), false, z9);
                        l61Var.setOnClickListener(new v2b(this, (byte) 22));
                    }
                    if (starGift2 != null) {
                        str5 = null;
                        str6 = null;
                    } else {
                        str5 = starGift2.owner_address;
                        str6 = starGift2.gift_address;
                    }
                    z15 = starGift2 == null && starGift2.host_id != null;
                    ud6 ud6Var2 = this.Y1;
                    if (z11) {
                        f = 0.66f;
                        if (z15 && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                            ud6Var2.setVisibility(0);
                            ud6Var2.setText(bm.I2(bm.R2(wi6.M0(2131750093, null), -1, 0, new r3b(this, str6, (byte) 2), null), true, bm.M(2.6666667f), bm.M(0.66f)));
                            r1c.X(ud6Var2, p0c.k5, this.H0);
                        } else if (TextUtils.isEmpty(str5) && TextUtils.isEmpty(str6) && z18 && !z14) {
                            ud6Var2.setVisibility(0);
                            if (z13) {
                                M05 = wi6.a0(null, null, (tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) ? 2131749999 : 2131749998, qi3.s(fc7.E0(fc7Var.k)));
                            } else {
                                M05 = wi6.M0((tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) ? 2131750092 : 2131750091, null);
                            }
                            ud6Var2.setText(M05);
                            r1c.X(ud6Var2, p0c.k5, this.H0);
                        } else {
                            ud6Var2.setVisibility(8);
                        }
                    } else {
                        f = 0.66f;
                        ud6Var2.setVisibility(0);
                        ud6Var2.setText(wi6.M0(2131749956, null));
                        r1c.X(ud6Var2, p0c.k7, this.H0);
                    }
                    ud6Var = this.a2;
                    if (z15 && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                        ud6Var.setVisibility(0);
                        ud6Var.setText(bm.I2(bm.R2(wi6.M0(2131750093, null), -1, 0, new r3b(this, str6, (byte) 3), null), true, bm.M(2.6666667f), bm.M(f)));
                    } else if (z3 && !z11 && starGift2 != null && F1(this.a, p1()) && peer3 == null) {
                        ud6Var.setVisibility(0);
                        byte b2 = 13;
                        if (p1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z12) {
                                i7 = 0;
                                i8 = 2131749966;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i7 = 0;
                                spannableStringBuilder.setSpan(new gp2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i8 = 2131749969;
                            }
                            spannableStringBuilder.append((CharSequence) bm.R2(wi6.M0(i8, null), -1, i7, new y2b(this, b2), null));
                            ud6Var.setText(bm.I2(spannableStringBuilder, true, bm.M(2.6666667f), bm.M(f)));
                        } else {
                            ud6Var.setText(bm.I2(bm.R2(wi6.M0(z12 ? 2131750165 : 2131750166, null), -1, 0, new y2b(this, b2), null), true, bm.M(2.6666667f), bm.M(f)));
                        }
                    } else {
                        ud6Var.setVisibility(8);
                    }
                    if (this.c3) {
                        D2(0, false, null);
                        this.i1.m0(1);
                        this.c3 = false;
                    }
                    this.k1.setTitle(this.R2);
                    G2();
                }
                return;
            }
        }
        byte b3 = 2;
        if (!this.K2 && (a6bVar = this.J2) != null && a6bVar.o && a6bVar.l != null) {
            a6bVar.a();
            this.J2 = null;
            k6bVar.b.setVisibility(0);
            k6bVar.c.setVisibility(4);
        }
        boolean Y3 = z19 ? false : fc7Var.Y3();
        TLRPC.Message message = fc7Var.k;
        int i9 = message.date;
        TLRPC.MessageAction messageAction2 = message.action;
        if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction2;
            boolean z23 = tL_messageActionStarGift.converted;
            boolean z24 = tL_messageActionStarGift.saved;
            boolean z25 = tL_messageActionStarGift.refunded;
            boolean z26 = tL_messageActionStarGift.name_hidden;
            TL_stars.StarGift starGift5 = tL_messageActionStarGift.gift;
            boolean z27 = tL_messageActionStarGift.can_upgrade;
            long j4 = tL_messageActionStarGift.convert_stars;
            j2 = tL_messageActionStarGift.upgrade_stars;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageActionStarGift.message;
            TLRPC.Peer peer5 = tL_messageActionStarGift.from_id;
            TLRPC.Peer peer6 = tL_messageActionStarGift.peer;
            z5 = tL_messageActionStarGift.prepaid_upgrade;
            str = tL_messageActionStarGift.prepaid_upgrade_hash;
            peer3 = tL_messageActionStarGift.auction_acquired ? tL_messageActionStarGift.to_id : null;
            tL_textWithEntities = tL_textWithEntities4;
            peer = peer6;
            peer2 = peer5;
            i = tL_messageActionStarGift.gift_num;
            z6 = z24;
            starGift = starGift5;
            z4 = z27;
            z3 = z23;
            z = z25;
            z2 = z26;
            j = j4;
        } else {
            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction2;
            boolean z28 = tL_messageActionStarGiftUnique2.saved;
            boolean z29 = tL_messageActionStarGiftUnique2.refunded;
            TL_stars.StarGift starGift6 = tL_messageActionStarGiftUnique2.gift;
            TLRPC.Peer peer7 = tL_messageActionStarGiftUnique2.from_id;
            z = z29;
            peer = tL_messageActionStarGiftUnique2.peer;
            starGift = starGift6;
            peer2 = peer7;
            j = 0;
            j2 = 0;
            i = 0;
            z2 = false;
            z3 = false;
            peer3 = null;
            z4 = false;
            z5 = false;
            str = null;
            z6 = z28;
            tL_textWithEntities = null;
        }
        long j5 = this.O1;
        String s = qi3.s(j5);
        boolean z30 = z19;
        boolean z31 = z6;
        boolean v = moc.v(pk7.u1(this.a).Z1(Long.valueOf(j5)));
        boolean z32 = peer != null && qi3.n(peer) < 0;
        boolean I1 = I1(this.a, A1());
        u1();
        k6bVar.f(starGift, false, false, I1);
        k6bVar.setShowOptions(d1());
        if (z30) {
            if (i == 0 || starGift.title == null) {
                z7 = Y3;
                tL_textWithEntities2 = tL_textWithEntities;
                str4 = null;
                M04 = wi6.M0(2131749840, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = Y3;
                sb.append(starGift.title);
                sb.append(" #");
                tL_textWithEntities2 = tL_textWithEntities;
                M04 = j47.m(i, ',', sb);
                str4 = null;
            }
            this.R2 = M04;
            CharSequence charSequence4 = str4;
            if (!z) {
                if (z4) {
                    charSequence4 = bm.W2(wi6.M0(2131749897, str4));
                } else if (j > 0) {
                    charSequence4 = bm.W2(wi6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = bm.W2(wi6.M0(2131749904, null));
                }
            }
            k6bVar.i(0, M04, charSequence4, j2(starGift));
        } else {
            z7 = Y3;
            tL_textWithEntities2 = tL_textWithEntities;
            if (!z32 || this.y2) {
                if ((z7 || z4) && j2 > 0) {
                    String str7 = null;
                    String M06 = wi6.M0(z7 ? 2131749837 : 2131749841, null);
                    this.R2 = M06;
                    if (z) {
                        starGift2 = starGift;
                    } else if (z7) {
                        starGift2 = starGift;
                        i2 = 0;
                        str7 = wi6.a0(null, null, 2131750061, s);
                        k6bVar.i(i2, M06, str7, j2(starGift2));
                    } else {
                        starGift2 = starGift;
                        str7 = wi6.M0(2131750060, null);
                    }
                    i2 = 0;
                    k6bVar.i(i2, M06, str7, j2(starGift2));
                } else {
                    starGift2 = starGift;
                    if (i == 0 || starGift2.title == null) {
                        M0 = wi6.M0(z7 ? 2131749837 : 2131749841, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift2.title);
                        sb2.append(" #");
                        M0 = j47.m(i, ',', sb2);
                    }
                    this.R2 = M0;
                    if (z) {
                        concat = null;
                        i3 = 0;
                    } else {
                        if (!v && t1() != null) {
                            fc7 fc7Var2 = this.B2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (fc7Var2 != null) {
                                TLRPC.MessageAction messageAction3 = fc7Var2.k.action;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z33 = tL_messageActionStarGift2.peer != null;
                                    fc7Var2.Y3();
                                    fc7.E0(this.B2.k);
                                    znc.h(this.a).e();
                                    boolean z34 = z33;
                                    int g = ((int) pk7.u1(this.a).n4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.B2.k.date);
                                    if (z34) {
                                        TLRPC.Peer peer8 = tL_messageActionStarGift2.peer;
                                        if (peer8 != null) {
                                            i4 = g;
                                        }
                                    } else {
                                        i4 = g;
                                    }
                                    if (!tL_messageActionStarGift2.converted) {
                                        if (tL_messageActionStarGift2.convert_stars > 0) {
                                        }
                                    }
                                }
                            } else {
                                TL_stars.SavedStarGift savedStarGift = this.z2;
                                if (savedStarGift != null) {
                                    int g2 = ((int) pk7.u1(this.a).n4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                                    if (G1(this.a, j5)) {
                                        int i10 = this.z2.flags;
                                        if (((j5 < 0 ? 2048 : 8) & i10) != 0) {
                                            if ((i10 & 16) != 0) {
                                                if ((i10 & 2) != 0) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            SpannableStringBuilder W2 = bm.W2(M02);
                            if (v && b1()) {
                                z8 = true;
                                charSequence = bm.H2(bm.T2(wi6.M0(2131750022, str2).replace(' ', (char) 160), new y2b(this, (byte) 10)), true);
                            } else {
                                z8 = true;
                                charSequence = "";
                            }
                            boolean z35 = z8;
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            i3 = 0;
                            charSequenceArr[0] = W2;
                            charSequenceArr[z35 ? 1 : 0] = " ";
                            charSequenceArr[2] = charSequence;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        if (z7) {
                            str2 = null;
                            M02 = wi6.a0(null, null, (!z4 || j2 <= 0) ? 2131750078 : 2131750077, s);
                        } else {
                            str2 = null;
                            M02 = wi6.M0(!z31 ? z32 ? 2131750085 : 2131750090 : z32 ? 2131750084 : 2131750089, null);
                        }
                        SpannableStringBuilder W22 = bm.W2(M02);
                        if (v) {
                        }
                        z8 = true;
                        charSequence = "";
                        boolean z352 = z8;
                        CharSequence[] charSequenceArr2 = new CharSequence[3];
                        i3 = 0;
                        charSequenceArr2[0] = W22;
                        charSequenceArr2[z352 ? 1 : 0] = " ";
                        charSequenceArr2[2] = charSequence;
                        concat = TextUtils.concat(charSequenceArr2);
                    }
                    k6bVar.i(i3, M0, concat, j2(starGift2));
                }
                vvbVar = this.Z1;
                vvbVar.removeAllViews();
                long n = peer2 == null ? qi3.n(peer2) : z7 ? e : j5;
                if (peer == null) {
                    j5 = qi3.n(peer);
                } else if (!z7) {
                    j5 = e;
                }
                TLRPC.User Z1 = pk7.u1(this.a).Z1(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = qi3.n(peer3);
                    this.Z1.n(wi6.M0(2131749836, null), this.a, n2, new a3b(this, n2, (byte) 5), null, z32 ? null : new a3b(this, n2, (byte) 6));
                    j3 = j;
                } else {
                    if (n != e || z5 || z32) {
                        j3 = j;
                        this.Z1.n(wi6.M0(2131750105, null), this.a, n, new a3b(this, n, (byte) 7), (n == e || n == 2666000 || moc.z(Z1) || v || z32) ? null : wi6.M0(2131750196, null), z32 ? null : new a3b(this, n, (byte) 8));
                    } else {
                        j3 = j;
                    }
                    if (j5 != e || z32) {
                        this.Z1.n(wi6.M0(2131749836, null), this.a, j5, new a3b(this, j5, (byte) 9), null, z32 ? null : new a3b(this, j5, (byte) 10));
                    }
                }
                vvbVar.h(i9, wi6.M0(2131744441, null));
                if (starGift2.stars > 0) {
                    String M07 = wi6.M0(2131749747, null);
                    String concat2 = "⭐️ ".concat(wi6.E(starGift2.stars + j2, ','));
                    if (!b1() || z) {
                        r14 = 0;
                        charSequence3 = "";
                    } else {
                        r14 = 0;
                        charSequence3 = i61.b(wi6.H(',', "Gift2ButtonSell", (int) j3), new y2b(this, (byte) 14), this.H0, null);
                    }
                    vvbVar.g(M07, fbb.c1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r14), r14, r14);
                }
                if (starGift2.limited && !z) {
                    fbb.D0(vvbVar, this.a, starGift2, this.H0);
                }
                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text) && !z) {
                    vvbVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
                }
                if (z7 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    gp2 gp2Var = this.b3;
                    if (gp2Var == null) {
                        i6 = 0;
                        gp2Var = new gp2(0, new l6b(l61Var, p0c.u0(p0c.xi, this.H0)));
                        this.b3 = gp2Var;
                    } else {
                        i6 = 0;
                    }
                    spannableStringBuilder2.setSpan(gp2Var, i6, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M03 = wi6.M0(2131749775, null);
                    } else {
                        charSequence2 = null;
                        M03 = wi6.M0(2131749774, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M03);
                    l61Var.setFilled(true);
                    l61Var.i(spannableStringBuilder2, !this.c3, true);
                    l61Var.g(charSequence2, !this.c3);
                    l61Var.setOnClickListener(new v2b(this, (byte) 23));
                } else {
                    if (this.l2 || this.Q1 == null || this.A2 == null || v1() < 0 || this.A2.b(v1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str3 = null;
                            z9 = true;
                            l61Var.setFilled(true);
                            l61Var.i(wi6.M0(2131747424, null), !this.c3, true);
                            l61Var.g(null, !this.c3);
                            l61Var.setOnClickListener(new v2b(this, (byte) 20));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            gp2 gp2Var2 = this.b3;
                            if (gp2Var2 == null) {
                                i5 = 0;
                                gp2Var2 = new gp2(0, new l6b(l61Var, p0c.u0(p0c.xi, this.H0)));
                                this.b3 = gp2Var2;
                            } else {
                                i5 = 0;
                            }
                            z9 = true;
                            spannableStringBuilder3.setSpan(gp2Var2, i5, 1, 33);
                            str3 = null;
                            spannableStringBuilder3.append((CharSequence) wi6.M0(2131750103, null));
                            l61Var.setFilled(true);
                            l61Var.i(spannableStringBuilder3, !this.c3, true);
                            l61Var.g(null, !this.c3);
                            l61Var.setOnClickListener(new v2b(this, (byte) 19));
                        }
                        tL_textWithEntities3 = tL_textWithEntities2;
                        z18 = z2;
                        z11 = z;
                        z12 = z31;
                        z13 = z7;
                        z14 = z30;
                        if (this.m3) {
                        }
                        if (starGift2 != null) {
                        }
                        if (starGift2 == null) {
                        }
                        ud6 ud6Var22 = this.Y1;
                        if (z11) {
                        }
                        ud6Var = this.a2;
                        if (z15) {
                        }
                        if (z3) {
                        }
                        ud6Var.setVisibility(8);
                        if (this.c3) {
                        }
                        this.k1.setTitle(this.R2);
                        G2();
                    }
                    l61Var.setFilled(false);
                    int b4 = this.A2.b(v1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) wi6.M0(2131749755, null));
                    Object obj = this.A2.get(b4);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                        z10 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z10 = true;
                        spannableStringBuilder4.setSpan(new bn(document, l61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    l61Var.i(spannableStringBuilder4, this.c3 ^ z10, z10);
                    l61Var.g(null, this.c3 ^ z10);
                    l61Var.setOnClickListener(new x2b(this, b4, b3));
                }
                str3 = null;
                z9 = true;
                tL_textWithEntities3 = tL_textWithEntities2;
                z18 = z2;
                z11 = z;
                z12 = z31;
                z13 = z7;
                z14 = z30;
                if (this.m3) {
                }
                if (starGift2 != null) {
                }
                if (starGift2 == null) {
                }
                ud6 ud6Var222 = this.Y1;
                if (z11) {
                }
                ud6Var = this.a2;
                if (z15) {
                }
                if (z3) {
                }
                ud6Var.setVisibility(8);
                if (this.c3) {
                }
                this.k1.setTitle(this.R2);
                G2();
            }
            k6bVar.i(0, wi6.M0(2131749842, null), null, j2(starGift));
        }
        starGift2 = starGift;
        vvbVar = this.Z1;
        vvbVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User Z12 = pk7.u1(this.a).Z1(Long.valueOf(n));
        if (peer3 == null) {
        }
        vvbVar.h(i9, wi6.M0(2131744441, null));
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            fbb.D0(vvbVar, this.a, starGift2, this.H0);
        }
        if (tL_textWithEntities2 != null) {
            vvbVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
        }
        if (z7) {
        }
        if (this.l2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str3 = null;
        z9 = true;
        l61Var.setFilled(true);
        l61Var.i(wi6.M0(2131747424, null), !this.c3, true);
        l61Var.g(null, !this.c3);
        l61Var.setOnClickListener(new v2b(this, (byte) 20));
        tL_textWithEntities3 = tL_textWithEntities2;
        z18 = z2;
        z11 = z;
        z12 = z31;
        z13 = z7;
        z14 = z30;
        if (this.m3) {
        }
        if (starGift2 != null) {
        }
        if (starGift2 == null) {
        }
        ud6 ud6Var2222 = this.Y1;
        if (z11) {
        }
        ud6Var = this.a2;
        if (z15) {
        }
        if (z3) {
        }
        ud6Var.setVisibility(8);
        if (this.c3) {
        }
        this.k1.setTitle(this.R2);
        G2();
    }

    public final void m2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, s8b s8bVar) {
        float f;
        a6b a6bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.C2 = str;
        this.D2 = tL_starGiftUnique;
        this.A2 = s8bVar;
        byte b = 1;
        byte b2 = 0;
        this.E2 = (this.g3 != null || tL_starGiftUnique.resell_amount == null || F1(this.a, qi3.n(tL_starGiftUnique.owner_id)) || D1(this.a, tL_starGiftUnique) || H1(tL_starGiftUnique)) ? false : true;
        if (!this.K2 && (a6bVar = this.J2) != null && a6bVar.o && (tL_starGiftUnique2 = a6bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            a6bVar.a();
            this.J2 = null;
            k6b k6bVar = this.W1;
            k6bVar.b.setAlpha(1.0f);
            k6bVar.c.setAlpha(0.0f);
        }
        this.V1.b(this.a, this.z2);
        o2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.g3;
        ud6 ud6Var = this.Y1;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            ud6Var.setVisibility(8);
        } else {
            f = 0.66f;
            ud6Var.setText(bm.I2(bm.R2(wi6.M0(2131750093, null), -1, 0, new r3b(this, str3, b2), null), true, bm.M(2.6666667f), bm.M(0.66f)));
            ud6Var.setVisibility(0);
            r1c.X(ud6Var, p0c.k5, this.H0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.g3;
        ud6 ud6Var2 = this.a2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            ud6Var2.setVisibility(8);
        } else {
            ud6Var2.setText(bm.I2(bm.R2(wi6.M0(2131750093, null), -1, 0, new r3b(this, str3, b), null), true, bm.M(2.6666667f), bm.M(f)));
            ud6Var2.setVisibility(0);
        }
        H2();
        if (this.E2) {
            p2(tL_starGiftUnique);
            this.b2.setOnClickListener(new v2b(this, (byte) 18));
        }
        boolean g1 = g1();
        l61 l61Var = this.c2;
        if ((l61Var.getVisibility() == 0) != g1) {
            l61Var.setVisibility(g1 ? 0 : 8);
            x4b x4bVar = this.X1;
            x4bVar.setPadding(x4bVar.getPaddingLeft(), x4bVar.getPaddingTop(), x4bVar.getPaddingRight(), bm.M(g1 ? 124.0f : 68.0f));
        }
        if (this.c3) {
            D2(0, false, null);
            this.i1.m0(1);
            this.c3 = false;
        }
        G2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03ae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0479 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0312  */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28, types: [gp2[], h61[], uvb[]] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, vvb] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [o6b, ry0, sz0] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, l61] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n2(TL_stars.SavedStarGift savedStarGift, s8b s8bVar) {
        long j;
        int i;
        String M0;
        int i2;
        CharSequence charSequence;
        String str;
        String a0;
        int i3;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        TL_stars.StarGift starGift;
        ?? r13;
        SpannableString spannableString;
        TL_stars.StarGift starGift2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        boolean z2;
        ?? r7;
        int i4;
        boolean z3;
        TL_stars.StarGift starGift3;
        TLRPC.Document document;
        String str2;
        String str3;
        boolean z4;
        int i5;
        CharSequence charSequence2;
        String M02;
        String str4;
        String M03;
        TL_stars.StarGift starGift4;
        float f;
        float f2;
        ?? r14;
        boolean z5;
        a6b a6bVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.O1;
        this.y2 = F1(i6, j2);
        this.z2 = savedStarGift;
        this.A2 = s8bVar;
        this.B2 = null;
        boolean z6 = this.K2;
        k6b k6bVar = this.W1;
        if (!z6 && (a6bVar = this.J2) != null && a6bVar.o && a6bVar.l != null) {
            a6bVar.a();
            this.J2 = null;
            k6bVar.b.setVisibility(0);
            k6bVar.c.setVisibility(4);
        }
        this.V1.b(this.a, savedStarGift);
        String s = qi3.s(j2);
        long n = qi3.n(savedStarGift.from_id);
        boolean v = moc.v(pk7.u1(this.a).Z1(Long.valueOf(n)));
        int g = ((int) pk7.u1(this.a).n4.K3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = znc.h(this.a).e();
        if ((savedStarGift.flags & 2) == 0) {
            n = 2666000;
        }
        int i7 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        boolean z7 = i7 < 0;
        TLRPC.TL_textWithEntities tL_textWithEntities2 = savedStarGift.message;
        boolean z8 = savedStarGift.refunded;
        TL_stars.StarGift starGift5 = savedStarGift.gift;
        if (starGift5 instanceof TL_stars.TL_starGiftUnique) {
            str2 = starGift5.owner_address;
            str3 = starGift5.gift_address;
            z4 = starGift5.host_id != null;
            o2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? pk7.u1(this.a).d2(qi3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.y2 && e == n && i7 >= 0;
            boolean I1 = I1(this.a, A1());
            u1();
            k6bVar.f(starGift5, false, false, I1);
            k6bVar.setShowOptions(d1());
            ?? r2 = this.Z1;
            r2.removeAllViews();
            ?? r34 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = wi6.M0(2131749840, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = j47.m(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.R2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = bm.W2(wi6.M0(2131749897, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? bm.W2(wi6.H(',', "Gift2SelfInfoConvert", (int) j3)) : bm.W2(wi6.M0(2131749904, null));
                    }
                }
                k6bVar.i(0, M03, charSequence3, j2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.y2) {
                    boolean z10 = this.y2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = wi6.M0(z10 ? 2131749841 : 2131749842, null);
                            this.R2 = M04;
                            k6bVar.i(0, M04, z8 ? null : this.y2 ? wi6.M0(2131750060, null) : null, j2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.Z1.n(wi6.M0(2131750105, null), this.a, n, new a3b(this, n, (byte) 11), (n != j || n == 2666000 || v || moc.z(pk7.u1(this.a).Z1(Long.valueOf(n))) || z7) ? null : wi6.M0(2131750196, null), new a3b(this, n, (byte) 12));
                            }
                            r2.g(wi6.M0(2131744441, null), wi6.a0(null, null, 2131742157, wi6.D0().r0().format(new Date(savedStarGift.date * 1000)), wi6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = wi6.M0(2131749747, null);
                            String concat = "⭐️ ".concat(wi6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (b1() || z8) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = i61.b(wi6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new y2b(this, (byte) 14), this.H0, null);
                            }
                            r2.g(M05, fbb.c1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                fbb.D0(r2, this.a, starGift2, this.H0);
                            }
                            tL_textWithEntities = savedStarGift.message;
                            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !z8) {
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = savedStarGift.message;
                                r2.c(tL_textWithEntities3.text, tL_textWithEntities3.entities);
                            }
                            z2 = this.y2;
                            r7 = this.b2;
                            if (!z2 && savedStarGift.can_upgrade) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                                gp2 gp2Var = this.b3;
                                if (gp2Var == null) {
                                    i5 = 0;
                                    gp2Var = new gp2(0, new l6b(r7, p0c.u0(p0c.xi, this.H0)));
                                    this.b3 = gp2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(gp2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = wi6.M0(2131749775, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = wi6.M0(2131749774, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.c3, true);
                                r7.g(charSequence2, !this.c3);
                                r7.setOnClickListener(new i4b(this, (byte) 5));
                            } else if (!this.l2 && z2 && this.Q1 != null && this.A2 != null && v1() >= 0 && this.A2.b(v1()) >= 0) {
                                r7.setFilled(false);
                                int b = this.A2.b(v1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) wi6.M0(2131749755, null));
                                Object obj = this.A2.get(b);
                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new bn(document, r7.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r7.i(spannableStringBuilder3, this.c3 ^ z3, z3);
                                r7.g(null, this.c3 ^ z3);
                                r7.setOnClickListener(new x2b(this, b, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(wi6.M0(2131747424, null), !this.c3, true);
                                r7.g(null, !this.c3);
                                r7.setOnClickListener(new i4b(this, (byte) 7));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                gp2 gp2Var2 = this.b3;
                                if (gp2Var2 == null) {
                                    i4 = 0;
                                    gp2Var2 = new gp2(0, new l6b(r7, p0c.u0(p0c.xi, this.H0)));
                                    this.b3 = gp2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(gp2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) wi6.M0(2131750103, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.c3, true);
                                r7.g(null, !this.c3);
                                r7.setOnClickListener(new i4b(this, (byte) 6));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = wi6.M0(z10 ? 2131749841 : 2131749842, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = j47.m(savedStarGift.gift_num, ',', sb2);
                    }
                    this.R2 = M0;
                    if (z8 || !this.y2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && b1()) {
                            if (this.y2) {
                                a0 = wi6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = wi6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.y2) {
                            if (savedStarGift.unsaved) {
                                i3 = z7 ? 2131750085 : 2131750090;
                                str = null;
                            } else {
                                str = null;
                                i3 = z7 ? 2131750084 : 2131750089;
                            }
                            a0 = wi6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = wi6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750078 : 2131750077, s);
                        }
                        SpannableStringBuilder W2 = bm.W2(a0);
                        if (v || !b1()) {
                            z = true;
                            spannableStringBuilder = r34;
                        } else {
                            z = true;
                            spannableStringBuilder = bm.H2(bm.T2(wi6.M0(2131750022, str).replace(' ', (char) 160), new j4b(this, (byte) 4)), true);
                        }
                        boolean z11 = z;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = W2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[2] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    k6bVar.i(i2, M0, charSequence, j2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.Z1.n(wi6.M0(2131750105, null), this.a, n, new a3b(this, n, (byte) 11), (n != j || n == 2666000 || v || moc.z(pk7.u1(this.a).Z1(Long.valueOf(n))) || z7) ? null : wi6.M0(2131750196, null), new a3b(this, n, (byte) 12));
                    r2.g(wi6.M0(2131744441, null), wi6.a0(null, null, 2131742157, wi6.D0().r0().format(new Date(savedStarGift.date * 1000)), wi6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = wi6.M0(2131749747, null);
                    String concat2 = "⭐️ ".concat(wi6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (b1()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, fbb.c1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        fbb.D0(r2, this.a, starGift2, this.H0);
                    }
                    tL_textWithEntities = savedStarGift.message;
                    if (tL_textWithEntities != null) {
                        TLRPC.TL_textWithEntities tL_textWithEntities32 = savedStarGift.message;
                        r2.c(tL_textWithEntities32.text, tL_textWithEntities32.entities);
                    }
                    z2 = this.y2;
                    r7 = this.b2;
                    if (!z2) {
                    }
                    if (!this.l2) {
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGift) {
                    }
                    r7.setFilled(true);
                    r7.i(wi6.M0(2131747424, null), !this.c3, true);
                    r7.g(null, !this.c3);
                    r7.setOnClickListener(new i4b(this, (byte) 7));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = wi6.M0(2131749842, null);
                    this.R2 = M06;
                    k6bVar.i(0, M06, null, i2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.Z1.n(wi6.M0(2131750105, null), this.a, n, new a3b(this, n, (byte) 11), (n != j || n == 2666000 || v || moc.z(pk7.u1(this.a).Z1(Long.valueOf(n))) || z7) ? null : wi6.M0(2131750196, null), new a3b(this, n, (byte) 12));
            r2.g(wi6.M0(2131744441, null), wi6.a0(null, null, 2131742157, wi6.D0().r0().format(new Date(savedStarGift.date * 1000)), wi6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = wi6.M0(2131749747, null);
            String concat22 = "⭐️ ".concat(wi6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (b1()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, fbb.c1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
            starGift2 = savedStarGift.gift;
            if (starGift2.limited) {
            }
            tL_textWithEntities = savedStarGift.message;
            if (tL_textWithEntities != null) {
            }
            z2 = this.y2;
            r7 = this.b2;
            if (!z2) {
            }
            if (!this.l2) {
            }
            if (savedStarGift.gift instanceof TL_stars.TL_starGift) {
            }
            r7.setFilled(true);
            r7.i(wi6.M0(2131747424, null), !this.c3, true);
            r7.g(null, !this.c3);
            r7.setOnClickListener(new i4b(this, (byte) 7));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b2 = 8;
        ud6 ud6Var = this.Y1;
        if (z12) {
            ud6Var.setVisibility(0);
            ud6Var.setText(wi6.M0(2131749956, null));
            r1c.X(ud6Var, p0c.k7, this.H0);
            f = 0.66f;
            f2 = 2.6666667f;
        } else if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            f2 = 2.6666667f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.y2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                ud6Var.setVisibility(0);
                ud6Var.setText(wi6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750092 : 2131750091, null));
                r1c.X(ud6Var, p0c.k5, this.H0);
            } else {
                ud6Var.setVisibility(8);
            }
        } else {
            f = 0.66f;
            f2 = 2.6666667f;
            ud6Var.setText(bm.I2(bm.R2(wi6.M0(2131750093, null), -1, 0, new r3b(this, str3, (byte) 7), null), true, bm.M(2.6666667f), bm.M(0.66f)));
            ud6Var.setVisibility(0);
            r1c.X(ud6Var, p0c.k5, this.H0);
        }
        ud6 ud6Var2 = this.a2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r14 = 0;
            ud6Var2.setText(bm.I2(bm.R2(wi6.M0(2131750093, null), -1, 0, new r3b(this, str3, b2), null), true, bm.M(f2), bm.M(f)));
            ud6Var2.setVisibility(0);
        } else if (this.y2 && F1(this.a, j2)) {
            byte b3 = 13;
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new gp2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) bm.R2(wi6.M0(!savedStarGift.unsaved ? 2131749966 : 2131749969, null), -1, 0, new y2b(this, b3), null));
                ud6Var2.setText(bm.I2(spannableStringBuilder5, true, bm.M(f2), bm.M(f)));
                z5 = false;
            } else {
                z5 = false;
                ud6Var2.setText(bm.I2(bm.R2(wi6.M0(!savedStarGift.unsaved ? 2131750165 : 2131750166, null), -1, 0, new y2b(this, b3), null), true, bm.M(f2), bm.M(f)));
            }
            ud6Var2.setVisibility(z5 ? 1 : 0);
            r14 = z5;
        } else {
            r14 = 0;
            ud6Var2.setVisibility(8);
        }
        if (this.c3) {
            D2(r14, r14, null);
            this.i1.m0(1);
            this.c3 = r14;
        }
        this.k1.setTitle(this.R2);
        G2();
    }

    public final int o1() {
        if (this.Z2.d(1)) {
            return this.m2.getMeasuredHeight();
        }
        if (this.Z2.d(2)) {
            return this.v2.getMeasuredHeight();
        }
        if (this.Z2.d(3)) {
            return this.x2.getMeasuredHeight();
        }
        if (this.Z2.d(4)) {
            return 0;
        }
        return this.X1.getMeasuredHeight();
    }

    /* JADX WARN: Code restructure failed: missing block: B:329:0x0bc6, code lost:
    
        if (r4.owner_id != null) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x06c4, code lost:
    
        if (((org.telegram.tgnet.TLRPC.TL_messageActionStarGiftUnique) r7).drop_original_details_stars >= 0) goto L231;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0b23  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0cb8  */
    /* JADX WARN: Removed duplicated region for block: B:304:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0b32  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0b50  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0b15  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x024d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a3  */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.view.ViewGroup, vvb] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17, types: [h61[], java.lang.String, uvb[]] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v61 */
    /* JADX WARN: Type inference failed for: r12v62 */
    /* JADX WARN: Type inference failed for: r14v38, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20, types: [h61[], java.lang.String, uvb[]] */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v48 */
    /* JADX WARN: Type inference failed for: r15v49 */
    /* JADX WARN: Type inference failed for: r15v5, types: [h61[], java.lang.String, uvb[]] */
    /* JADX WARN: Type inference failed for: r15v50 */
    /* JADX WARN: Type inference failed for: r15v51 */
    /* JADX WARN: Type inference failed for: r15v62 */
    /* JADX WARN: Type inference failed for: r3v69, types: [android.view.ViewGroup, vvb] */
    /* JADX WARN: Type inference failed for: r8v45, types: [android.view.ViewGroup, android.widget.TableRow] */
    /* JADX WARN: Type inference failed for: r8v49, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r9v34, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z, TLObject tLObject, TLRPC.TL_textWithEntities tL_textWithEntities) {
        k6b k6bVar;
        byte b;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        vvb vvbVar;
        byte b2;
        Class cls;
        byte b3;
        boolean z2;
        int i;
        ?? r15;
        ?? r12;
        ?? r10;
        String str;
        Class cls2;
        TL_stars.starGiftAttributeOriginalDetails stargiftattributeoriginaldetails;
        float f;
        k6b k6bVar2;
        Class cls3;
        Class cls4;
        Class cls5;
        a6b a6bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z3;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        a6b a6bVar2;
        boolean z4;
        ?? r11;
        int i2;
        ?? r152;
        int i3;
        SpannableString spannableString;
        Spannable spannable2;
        CharSequence V;
        CharSequence V2;
        TLRPC.Message message;
        String str2;
        fc7 fc7Var;
        vvb vvbVar2;
        vvb vvbVar3;
        final byte b4;
        ?? r153;
        byte b5;
        int i4;
        TL_wallet.nftItem nftitem;
        String str3;
        TL_wallet.nftItem nftitem2;
        String str4;
        w6d w6dVar;
        a6b a6bVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = qi3.n(tL_starGiftUnique.owner_id);
        long n2 = qi3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.R2 = j47.m(tL_starGiftUnique.num, ',', sb);
        boolean z5 = this.K2;
        k6b k6bVar3 = this.W1;
        if (!z5 && (a6bVar3 = this.J2) != null && a6bVar3.o && (tL_starGiftUnique3 = a6bVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            a6bVar3.a();
            this.J2 = null;
            k6bVar3.b.setAlpha(1.0f);
            k6bVar3.c.setAlpha(0.0f);
        } else if (z5 && this.J2 == null) {
            this.J2 = new a6b(k6bVar3);
        }
        byte b6 = 0;
        boolean z6 = this.g3 == null;
        k6bVar3.setInWallet(z6 && this.d3 == null && B2(tL_starGiftUnique));
        TextPaint textPaint = k6bVar3.H;
        boolean z7 = z6 && G1(this.a, n);
        boolean z8 = z6 && G1(this.a, n2);
        boolean I1 = I1(this.a, A1());
        u1();
        k6bVar3.f(tL_starGiftUnique, z7, z8, I1);
        k6bVar3.setShowOptions(false);
        byte b7 = 8;
        byte b8 = 9;
        byte b9 = 6;
        if (this.d3 != null) {
            if (this.f3 != null) {
                k6bVar3.j(new v2b(this, b6), this.e3 == null ? null : new v2b(this, b9), new v2b(this, b7), true);
                c4d c4dVar = this.f3;
                x6d x6dVar = c4dVar.b.p0;
                k6bVar3.setWalletCard((x6dVar == null || (nftitem2 = c4dVar.a) == null || (str4 = nftitem2.address) == null || (w6dVar = (w6d) x6dVar.f.get(str4)) == null || !w6dVar.b()) ? false : true);
            } else {
                k6bVar3.j(new v2b(this, b8), this.e3 == null ? null : new v2b(this, (byte) 10), new v2b(this, (byte) 11), tL_starGiftUnique.host_id != null);
            }
            b4d b4dVar = this.e3;
            if (b4dVar != null) {
                i4 = ((e) b4dVar.c).currentAccount;
                boolean G = x6d.G(i4, b4dVar.a.slug);
                b4d b4dVar2 = this.e3;
                x6d x6dVar2 = b4dVar2.c.p0;
                boolean z9 = (x6dVar2 == null || (nftitem = b4dVar2.b) == null || (str3 = nftitem.address) == null || !str3.equals(x6dVar2.Q0)) ? false : true;
                l99 l99Var = k6bVar3.K;
                l99Var.a(R.drawable.filled_card_color, wi6.M0(z9 ? 2131742573 : 2131742579, null), false);
                l99Var.setAlpha((G || z9) ? 1.0f : 0.5f);
            }
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(wi6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        if (!k6bVar3.P || stargiftattributebackdrop == null) {
            k6bVar = k6bVar3;
            spannableStringBuilder.setSpan(new ml((byte) 2, xw7.T2, false), length, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(stargiftattributebackdrop.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
            k6bVar = k6bVar3;
        }
        TL_wallet.walletTransaction wallettransaction = this.g3;
        if (wallettransaction == null || m38.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.g3;
            if (wallettransaction2 != null) {
                charSequence = wi6.M0(wallettransaction2.incoming ? 2131742545 : 2131742544, null);
            } else {
                if (tLObject != null) {
                    b = 1;
                    charSequence2 = bm.W2(wi6.a0(null, null, 2131743359, qi3.t(tLObject)));
                } else {
                    b = 1;
                    if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                        charSequence = null;
                        if (tL_textWithEntities != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                            fc7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                            spannable = fc7.M5(sy3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                        }
                        k6b k6bVar4 = k6bVar;
                        k6bVar4.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.k3 = null;
                        vvb vvbVar4 = this.Z1;
                        vvbVar4.removeAllViews();
                        if (z) {
                            vvbVar = vvbVar4;
                            b2 = b;
                            cls = TL_stars.starGiftAttributeBackdrop.class;
                            b3 = 0;
                            z2 = false;
                        } else {
                            TLRPC.Peer peer = tL_starGiftUnique.host_id;
                            String str5 = tL_starGiftUnique.owner_address;
                            if (peer != null) {
                                if (TextUtils.isEmpty(str5)) {
                                    vvbVar3 = vvbVar4;
                                    b4 = 0;
                                } else {
                                    final String str6 = tL_starGiftUnique.owner_address;
                                    vvbVar3 = vvbVar4;
                                    b4 = 0;
                                    V0(vvbVar3, wi6.M0(2131750094, null), str6, 14.0f, 2.0f, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: z2b
                                        public final /* synthetic */ o6b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b10 = b4;
                                            String str7 = str6;
                                            o6b o6bVar = this.b;
                                            switch (b10) {
                                                case 0:
                                                    bm.g(str7);
                                                    o6bVar.j().Q(R.raw.copy, 36, wi6.M0(2131742674, null)).k(false);
                                                    break;
                                                case 1:
                                                    bm.g(str7);
                                                    o6bVar.j().Q(R.raw.copy, 36, wi6.M0(2131742674, null)).k(false);
                                                    break;
                                                default:
                                                    bm.g(str7);
                                                    o6bVar.j().Q(R.raw.copy, 36, wi6.M0(2131742674, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (n2 != 0) {
                                    b3 = b4;
                                    r153 = 0;
                                    byte b10 = b;
                                    this.k3 = ((svb) this.Z1.p(wi6.M0(2131750095, null), this.a, n2, new a3b(this, n2, b4)).getChildAt(b10)).getChildAt(b3);
                                    b5 = b10;
                                    cls = TL_stars.starGiftAttributeBackdrop.class;
                                } else {
                                    b3 = b4;
                                    r153 = 0;
                                    b5 = b;
                                    cls = TL_stars.starGiftAttributeBackdrop.class;
                                }
                                vvbVar = vvbVar3;
                                b2 = b5;
                                z2 = r153;
                            } else {
                                final byte b11 = b;
                                b3 = 0;
                                r15 = 0;
                                z2 = false;
                                if (TextUtils.isEmpty(str5)) {
                                    vvb vvbVar5 = vvbVar4;
                                    if (n == 0) {
                                        vvbVar2 = vvbVar5;
                                        if (tL_starGiftUnique.owner_name != null) {
                                            vvbVar5.g(wi6.M0(2131749997, null), tL_starGiftUnique.owner_name, null, null);
                                            vvbVar2 = vvbVar5;
                                        }
                                    } else {
                                        cls = TL_stars.starGiftAttributeBackdrop.class;
                                        byte b12 = b11;
                                        i = 8;
                                        this.k3 = ((svb) this.Z1.p(wi6.M0(2131749997, null), this.a, n, new a3b(this, n, b11)).getChildAt(b12 == true ? 1 : 0)).getChildAt(0);
                                        r10 = vvbVar5;
                                        r12 = b12;
                                        X0(a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                                        X0(a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                                        X0(a9b.i(tL_starGiftUnique.attributes, cls));
                                        String str7 = "+";
                                        if (!z) {
                                            if (this.B2 == null) {
                                                r10.g(wi6.M0(2131749965, r15), wi6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(wi6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r15, r15);
                                            } else if (this.G2) {
                                                r10.g(wi6.M0(2131749965, r15), wi6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(wi6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r15, r15);
                                            } else {
                                                ?? r8 = (TextView) ((svb) r10.g(wi6.M0(2131749965, r15), "", r15, r15).getChildAt(r12)).getChildAt(b3);
                                                ?? spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                                fi6 fi6Var = new fi6(r8, bm.M(90.0f), b3, this.H0);
                                                int i5 = p0c.A6;
                                                fi6Var.a(p0c.p1(0.21f, p0c.u0(i5, this.H0)), p0c.p1(0.08f, p0c.u0(i5, this.H0)));
                                                spannableStringBuilder3.setSpan(fi6Var, 0, r12, 33);
                                                r8.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                                if (!this.F2 && !this.G2 && (fc7Var = this.B2) != null) {
                                                    this.F2 = r12;
                                                    int i1 = fc7Var.i1();
                                                    TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                                                    tLMethod_messages_getMessages.id.add(pk7.j1(i1));
                                                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getMessages, new h32(this, i1, (byte) 5));
                                                }
                                            }
                                            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                                                mj0.h();
                                                String f2 = mj0.f(tL_starGiftUnique.value_currency, mj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r12);
                                                String e = mj0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency);
                                                if (TLObject.hasFlag(tL_starGiftUnique.flags, TLObject.FLAG_22)) {
                                                    long j = tL_starGiftUnique.value_week_ago_usd_amount;
                                                    if (j > 0) {
                                                        cls2 = cls;
                                                        long round = Math.round(((tL_starGiftUnique.value_usd_amount - j) * 100.0d) / j);
                                                        if (round == 0) {
                                                            str = "+";
                                                            str2 = null;
                                                            String M0 = wi6.M0(2131749281, null);
                                                            String str8 = str2;
                                                            if (str2 == null) {
                                                                str8 = o40.j("~", f2);
                                                            }
                                                            this.Z1.f(M0, str8, wi6.M0(2131749280, null), new dra((Object) this, (Object) tL_starGiftUnique, (Object) e, (byte) 9), null);
                                                            stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                                            if (stargiftattributeoriginaldetails != null) {
                                                                if ((stargiftattributeoriginaldetails.flags & 1) != 0) {
                                                                    long n3 = qi3.n(stargiftattributeoriginaldetails.sender_id);
                                                                    spannableString = new SpannableString(qi3.k(znc.t0, n3));
                                                                    f = 14.0f;
                                                                    spannableString.setSpan(new t4b(this, n3), 0, spannableString.length(), 33);
                                                                } else {
                                                                    f = 14.0f;
                                                                    spannableString = null;
                                                                }
                                                                long n4 = qi3.n(stargiftattributeoriginaldetails.recipient_id);
                                                                SpannableString spannableString2 = new SpannableString(qi3.k(znc.t0, n4));
                                                                spannableString2.setSpan(new u4b(this, n4), 0, spannableString2.length(), 33);
                                                                if (stargiftattributeoriginaldetails.message != null) {
                                                                    TextPaint textPaint2 = new TextPaint(1);
                                                                    textPaint2.setTextSize(bm.M(f));
                                                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                                                    fc7.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                                                    spannable2 = fc7.M5(sy3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), false, null, 0), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), false);
                                                                } else {
                                                                    spannable2 = null;
                                                                }
                                                                String replaceAll = wi6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                                                                if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                                                    if (spannableString == null) {
                                                                        V = spannable2 == null ? wi6.V(null, null, 2131750298, spannableString2, replaceAll) : wi6.V(null, null, 2131750297, spannableString2, replaceAll, spannable2);
                                                                    } else if (spannable2 == null) {
                                                                        V2 = wi6.V(null, null, 2131750300, spannableString, spannableString2, replaceAll);
                                                                        V = V2;
                                                                    } else {
                                                                        V = wi6.V(null, null, 2131750299, spannableString, spannableString2, replaceAll, spannable2);
                                                                    }
                                                                    if (F1(this.a, qi3.n(tL_starGiftUnique.owner_id))) {
                                                                    }
                                                                    tvb b13 = r10.b(V);
                                                                    b13.setFilled(true);
                                                                    j1b j1bVar = (j1b) b13.getChildAt(0);
                                                                    j1bVar.setTextSize(1, 12.0f);
                                                                    j1bVar.setGravity(17);
                                                                } else if (spannable2 == null) {
                                                                    V = wi6.V(null, null, 2131750296, spannableString, replaceAll);
                                                                    if (F1(this.a, qi3.n(tL_starGiftUnique.owner_id))) {
                                                                        TL_stars.SavedStarGift savedStarGift = this.z2;
                                                                        if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                                                            fc7 fc7Var2 = this.B2;
                                                                            if (fc7Var2 != null && (message = fc7Var2.k) != null) {
                                                                                TLRPC.MessageAction messageAction = message.action;
                                                                                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                                }
                                                                            }
                                                                        }
                                                                        LinearLayout linearLayout = new LinearLayout(getContext());
                                                                        linearLayout.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                                                                        linearLayout.setOrientation(0);
                                                                        j1b j1bVar2 = new j1b(getContext());
                                                                        r1c.X(j1bVar2, p0c.A6, this.H0);
                                                                        r1c.G(j1bVar2, p0c.Rc, this.H0);
                                                                        j1bVar2.setTextSize(1, 12.0f);
                                                                        j1bVar2.setGravity(3);
                                                                        j1bVar2.setText(V);
                                                                        linearLayout.addView(j1bVar2, n6f.p(-1, -2, 1.0f, 19));
                                                                        ImageView imageView = new ImageView(getContext());
                                                                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                                                                        int i6 = p0c.xi;
                                                                        tx9 W = p0c.W(p0c.p1(0.1f, p0c.u0(i6, this.H0)), 6, 6);
                                                                        n1c K = r1c.K(0.1f, i6);
                                                                        k0c k0cVar = this.H0;
                                                                        imageView.setBackground(W);
                                                                        r1c.j(imageView, W, null, K, k0cVar);
                                                                        imageView.setImageResource(R.drawable.menu_delete_old);
                                                                        r1c.s(imageView, i6, this.H0, PorterDuff.Mode.SRC_IN);
                                                                        bdf.a(imageView);
                                                                        imageView.setOnClickListener(new b09(this, V, (byte) 20));
                                                                        linearLayout.addView(imageView, n6f.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                                                        TableRow tableRow = new TableRow(getContext());
                                                                        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                                                        layoutParams.span = 2;
                                                                        tableRow.addView(new tvb(r10, linearLayout, true), layoutParams);
                                                                        r10.addView(tableRow);
                                                                    }
                                                                    tvb b132 = r10.b(V);
                                                                    b132.setFilled(true);
                                                                    j1b j1bVar3 = (j1b) b132.getChildAt(0);
                                                                    j1bVar3.setTextSize(1, 12.0f);
                                                                    j1bVar3.setGravity(17);
                                                                } else {
                                                                    V2 = wi6.V(null, null, 2131750295, spannableString, replaceAll, spannable2);
                                                                    V = V2;
                                                                    if (F1(this.a, qi3.n(tL_starGiftUnique.owner_id))) {
                                                                    }
                                                                    tvb b1322 = r10.b(V);
                                                                    b1322.setFilled(true);
                                                                    j1b j1bVar32 = (j1b) b1322.getChildAt(0);
                                                                    j1bVar32.setTextSize(1, 12.0f);
                                                                    j1bVar32.setGravity(17);
                                                                }
                                                            } else {
                                                                f = 14.0f;
                                                            }
                                                            if (this.g3 != null) {
                                                                this.k3 = null;
                                                                ?? r3 = this.Z1;
                                                                r3.removeAllViews();
                                                                m38 c = m38.c(this.g3);
                                                                int i7 = c != null ? 0 : i;
                                                                LinearLayout linearLayout2 = this.h3;
                                                                linearLayout2.setVisibility(i7);
                                                                if (c != null) {
                                                                    long j2 = c.e;
                                                                    int i8 = c.j;
                                                                    byte b14 = c.a;
                                                                    long j3 = c.g;
                                                                    long j4 = c.f;
                                                                    cls3 = TL_stars.starGiftAttributeModel.class;
                                                                    cls4 = TL_stars.starGiftAttributePattern.class;
                                                                    long abs = Math.abs(j2);
                                                                    cls5 = cls2;
                                                                    SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                                                                    if (abs != 0) {
                                                                        if (j2 <= 0) {
                                                                            str = "–";
                                                                        }
                                                                        String str9 = str;
                                                                        k6bVar2 = k6bVar4;
                                                                        w.insert(0, (CharSequence) str9);
                                                                    } else {
                                                                        k6bVar2 = k6bVar4;
                                                                    }
                                                                    w.setSpan(new ForegroundColorSpan(p0c.u0(j2 > 0 ? p0c.dk : p0c.A6, this.H0)), 0, w.length(), 33);
                                                                    linearLayout2.setVisibility((abs == 0 || (b14 == 9 || b14 == 4)) ? i : 0);
                                                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c.r("GramCapital", w, 2131749208));
                                                                    int indexOf = TextUtils.indexOf(spannableStringBuilder5, w);
                                                                    int length2 = w.length() + indexOf;
                                                                    if (indexOf > 0) {
                                                                        i2 = 33;
                                                                        spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                                                                    } else {
                                                                        i2 = 33;
                                                                    }
                                                                    if (indexOf >= 0 && length2 < spannableStringBuilder5.length()) {
                                                                        spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), length2, spannableStringBuilder5.length(), i2);
                                                                    }
                                                                    this.i3.setText(spannableStringBuilder5);
                                                                    this.j3.setText(c.F(this.a).s(abs, false));
                                                                    boolean z10 = b14 == 0 || b14 == 1 || b14 == 2;
                                                                    if (b14 == 0 && j4 > 0 && j3 > 0) {
                                                                        r3.g(wi6.M0(2131749424, null), l38.l(j4), null, null);
                                                                    } else if (z10 && j4 > 0) {
                                                                        r3.g(wi6.M0(2131749426, null), l38.l(j4), null, null);
                                                                    }
                                                                    if (z10 && j3 > 0) {
                                                                        CharSequence l = l38.l(j3);
                                                                        if (j4 > 0) {
                                                                            double d = (j3 * 100.0d) / j4;
                                                                            SpannableString spannableString3 = new SpannableString(ho4.x("(", o40.l(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                                                            spannableString3.setSpan(new fs4(p0c.t6, this.H0), 0, spannableString3.length(), 33);
                                                                            l = TextUtils.concat(l, " ", spannableString3);
                                                                        }
                                                                        r3.g(wi6.M0(2131749466, null), l, null, null);
                                                                    }
                                                                    long j5 = this.g3.fee;
                                                                    if (j5 != 0) {
                                                                        long abs2 = Math.abs(j5);
                                                                        StringBuilder sb2 = new StringBuilder("⭐️ ");
                                                                        BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                                                        sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                                                        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(fbb.c1(true, sb2.toString(), 0.8f, null));
                                                                        CharSequence s = c.F(this.a).s(abs2, true);
                                                                        if (!TextUtils.isEmpty(s)) {
                                                                            int length3 = spannableStringBuilder6.length();
                                                                            spannableStringBuilder6.append((CharSequence) " ~").append(s);
                                                                            spannableStringBuilder6.setSpan(new fs4(p0c.t6, this.H0), length3, spannableStringBuilder6.length(), 33);
                                                                        }
                                                                        r3.g(wi6.M0(2131749429, null), spannableStringBuilder6, null, null);
                                                                    }
                                                                    boolean z11 = b14 == 9;
                                                                    if ((b14 == 3 || z11) && j4 > 0) {
                                                                        r152 = 0;
                                                                        r3.g(wi6.M0(z11 ? 2131749428 : 2131749426, null), l38.l(j4), null, null);
                                                                    } else {
                                                                        r152 = 0;
                                                                    }
                                                                    if (z11 && c.i > 0) {
                                                                        r3.g(wi6.M0(2131749427, r152), l38.m(c.i), r152, r152);
                                                                    }
                                                                    if (b14 == 5 && i8 > 0) {
                                                                        r3.g(wi6.M0(2131749430, r152), n1(i8), r152, r152);
                                                                    }
                                                                    if (b14 == 6 && c.k) {
                                                                        r3.g(wi6.M0(2131749432, r152), l38.l(c.h), r152, r152);
                                                                    }
                                                                    final String str10 = c.l;
                                                                    if (str10 != null && (i3 = c.m) != 0) {
                                                                        TableRow V0 = V0(r3, wi6.M0(i3, r152), str10, 14.0f, 2.0f, this.H0);
                                                                        final byte b15 = 2;
                                                                        V0.setOnClickListener(new View.OnClickListener(this) { // from class: z2b
                                                                            public final /* synthetic */ o6b b;

                                                                            {
                                                                                this.b = this;
                                                                            }

                                                                            @Override // android.view.View.OnClickListener
                                                                            public final void onClick(View view) {
                                                                                byte b102 = b15;
                                                                                String str72 = str10;
                                                                                o6b o6bVar = this.b;
                                                                                switch (b102) {
                                                                                    case 0:
                                                                                        bm.g(str72);
                                                                                        o6bVar.j().Q(R.raw.copy, 36, wi6.M0(2131742674, null)).k(false);
                                                                                        break;
                                                                                    case 1:
                                                                                        bm.g(str72);
                                                                                        o6bVar.j().Q(R.raw.copy, 36, wi6.M0(2131742674, null)).k(false);
                                                                                        break;
                                                                                    default:
                                                                                        bm.g(str72);
                                                                                        o6bVar.j().Q(R.raw.copy, 36, wi6.M0(2131742674, null)).k(false);
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                    }
                                                                    if (this.g3.date != 0) {
                                                                        r3.g(wi6.M0(2131742615, null), n1(this.g3.date), null, null);
                                                                    }
                                                                } else {
                                                                    k6bVar2 = k6bVar4;
                                                                    cls3 = TL_stars.starGiftAttributeModel.class;
                                                                    cls4 = TL_stars.starGiftAttributePattern.class;
                                                                    cls5 = cls2;
                                                                    long e2 = znc.h(this.a).e();
                                                                    this.Z1.o(wi6.M0(this.g3.incoming ? 2131742465 : 2131742490, null), this.a, e2, new a3b(this, e2, (byte) 3));
                                                                    long abs3 = Math.abs(this.g3.fee);
                                                                    if (abs3 > 0) {
                                                                        TextView textView = new TextView(getContext());
                                                                        textView.setGravity(16);
                                                                        textView.setIncludeFontPadding(false);
                                                                        textView.setTextSize(1, f);
                                                                        r1c.X(textView, p0c.A6, this.H0);
                                                                        textView.setText(s4d.q0(this.a, abs3, this.H0));
                                                                        r11 = 0;
                                                                        r3.d(textView, wi6.M0(2131742591, null));
                                                                    } else {
                                                                        r11 = 0;
                                                                    }
                                                                    if (this.g3.date != 0) {
                                                                        r3.g(wi6.M0(2131742615, r11), wi6.Q(this.g3.date), r11, r11);
                                                                    }
                                                                }
                                                            } else {
                                                                k6bVar2 = k6bVar4;
                                                                cls3 = TL_stars.starGiftAttributeModel.class;
                                                                cls4 = TL_stars.starGiftAttributePattern.class;
                                                                cls5 = cls2;
                                                            }
                                                            a6bVar = this.J2;
                                                            l61 l61Var = this.b2;
                                                            if (a6bVar != null || !a6bVar.o) {
                                                                if (this.g3 != null) {
                                                                    l61Var.setFilled(true);
                                                                    l61Var.i(wi6.M0(2131747424, null), !this.c3, true);
                                                                    l61Var.g(null, !this.c3);
                                                                    l61Var.setOnClickListener(new v2b(this, (byte) 1));
                                                                } else {
                                                                    if (!H1(tL_starGiftUnique) || !f1()) {
                                                                        tL_starGiftUnique2 = tL_starGiftUnique;
                                                                        if (F1(this.a, qi3.n(tL_starGiftUnique2.owner_id)) || tL_starGiftUnique2.resell_amount == null || D1(this.a, tL_starGiftUnique2)) {
                                                                            if (this.M2) {
                                                                                if (!e1()) {
                                                                                    HashMap hashMap = t28.a;
                                                                                    if (TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                                                                        if (tL_starGiftUnique2.offer_min_stars > 0) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                l61Var.setFilled(true);
                                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder("$ ");
                                                                                spannableStringBuilder7.setSpan(new gp2(R.drawable.settings_dollar_circle, 0), 0, 1, 33);
                                                                                spannableStringBuilder7.append((CharSequence) wi6.M0(2131749565, null));
                                                                                l61Var.i(spannableStringBuilder7, !this.c3, true);
                                                                                l61Var.g(null, !this.c3);
                                                                                l61Var.setOnClickListener(new v2b(this, (byte) 4));
                                                                            }
                                                                            if (!this.l2 || this.Q1 == null || this.A2 == null || v1() < 0 || this.A2.b(v1()) < 0) {
                                                                                l61Var.setFilled(true);
                                                                                l61Var.i(wi6.M0(2131747424, null), !this.c3, true);
                                                                                l61Var.g(null, !this.c3);
                                                                                l61Var.setOnClickListener(new v2b(this, (byte) 5));
                                                                            } else {
                                                                                l61Var.setFilled(false);
                                                                                int b16 = this.A2.b(v1());
                                                                                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                                                spannableStringBuilder8.append((CharSequence) wi6.M0(2131749755, null));
                                                                                Object obj = this.A2.get(b16);
                                                                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                                                                                    z3 = true;
                                                                                } else {
                                                                                    spannableStringBuilder8.append((CharSequence) " e");
                                                                                    z3 = true;
                                                                                    spannableStringBuilder8.setSpan(new bn(document, l61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                                                }
                                                                                l61Var.i(spannableStringBuilder8, this.c3 ^ z3, z3);
                                                                                l61Var.g(null, this.c3 ^ z3);
                                                                                l61Var.setOnClickListener(new x2b(this, b16, (byte) 0));
                                                                            }
                                                                        } else {
                                                                            l61Var.setFilled(true);
                                                                            p2(tL_starGiftUnique);
                                                                            l61Var.setOnClickListener(new v2b(this, (byte) 3));
                                                                        }
                                                                        this.k1.setTitle(this.R2);
                                                                        a6bVar2 = this.J2;
                                                                        if (a6bVar2 == null) {
                                                                            boolean z12 = this.K2;
                                                                            y2b y2bVar = new y2b(this, (byte) 0);
                                                                            y2b y2bVar2 = new y2b(this, (byte) 1);
                                                                            ArrayList arrayList = a6bVar2.f;
                                                                            k6b k6bVar5 = a6bVar2.a;
                                                                            TL_stars.TL_starGiftUnique tL_starGiftUnique4 = a6bVar2.l;
                                                                            if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                                                                z4 = a6bVar2.o;
                                                                            } else if (z12) {
                                                                                mf0 upgradeImageView = k6bVar5.getUpgradeImageView();
                                                                                d6b d6bVar = k6bVar5.c;
                                                                                TL_stars.starGiftAttributeModel upgradeImageViewAttribute = k6bVar5.getUpgradeImageViewAttribute();
                                                                                TL_stars.starGiftAttributePattern upgradePatternAttribute = k6bVar5.getUpgradePatternAttribute();
                                                                                TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = k6bVar5.getUpgradeBackdropAttribute();
                                                                                TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) a9b.i(tL_starGiftUnique2.attributes, cls3);
                                                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) a9b.i(tL_starGiftUnique2.attributes, cls4);
                                                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) a9b.i(tL_starGiftUnique2.attributes, cls5);
                                                                                a6bVar2.o = true;
                                                                                a6bVar2.l = tL_starGiftUnique2;
                                                                                a6bVar2.r = y2bVar;
                                                                                a6bVar2.s = y2bVar2;
                                                                                a6bVar2.t = (float) Math.random();
                                                                                a6bVar2.m = System.currentTimeMillis();
                                                                                a6bVar2.n = 0.0f;
                                                                                a6bVar2.p = false;
                                                                                a6bVar2.q = false;
                                                                                a6bVar2.o = true;
                                                                                w5b w5bVar = a6bVar2.h;
                                                                                if (w5bVar != null) {
                                                                                    w5bVar.a();
                                                                                }
                                                                                y5b y5bVar = new y5b(d6bVar, stargiftattributemodel2);
                                                                                if (d6bVar.isAttachedToWindow() && y5bVar.c) {
                                                                                    y5bVar.d.H();
                                                                                }
                                                                                a6bVar2.h = new w5b(new u5b(a6bVar2, (byte) 0), a6bVar2.e, new y5b(upgradeImageView, upgradeImageViewAttribute), y5bVar, 0.9f, a6bVar2.t > 0.5f ? 3 : 2);
                                                                                w5b w5bVar2 = a6bVar2.i;
                                                                                if (w5bVar2 != null) {
                                                                                    w5bVar2.a();
                                                                                }
                                                                                a6bVar2.i = new w5b(new u5b(a6bVar2, (byte) 0), a6bVar2.g, new z5b(upgradePatternAttribute), new z5b(stargiftattributepattern), 1.0f, a6bVar2.t > 0.5f ? 2 : 1);
                                                                                w5b w5bVar3 = a6bVar2.j;
                                                                                if (w5bVar3 != null) {
                                                                                    w5bVar3.a();
                                                                                }
                                                                                a6bVar2.j = new w5b(new u5b(a6bVar2, (byte) 0), arrayList, new x5b(upgradeBackdropAttribute), new x5b(stargiftattributebackdrop2), 0.5f, a6bVar2.t > 0.5f ? 2 : 1);
                                                                                w5b w5bVar4 = a6bVar2.k;
                                                                                if (w5bVar4 != null) {
                                                                                    w5bVar4.a();
                                                                                }
                                                                                a6bVar2.k = new w5b(new u5b(a6bVar2, (byte) 0), arrayList, new x5b(upgradeBackdropAttribute), new x5b(stargiftattributebackdrop2), 1.25f, a6bVar2.t > 0.5f ? 2 : 1);
                                                                                a6bVar2.b();
                                                                                z4 = true;
                                                                            } else {
                                                                                z4 = false;
                                                                            }
                                                                            if (z4) {
                                                                                k6b k6bVar6 = k6bVar2;
                                                                                k6bVar6.b.setAlpha(0.0f);
                                                                                k6bVar6.c.setAlpha(1.0f);
                                                                                l61Var.i(wi6.M0(2131749326, null), true, true);
                                                                                l61Var.setFilled(true);
                                                                                l61Var.setOnClickListener(new v2b(this, (byte) 7));
                                                                                int length4 = ((o6b) this.P2.d).O2.length - 1;
                                                                                bi9 bi9Var = this.j1;
                                                                                bi9Var.B0(length4);
                                                                                bi9Var.post(new y2b(this, (byte) 2));
                                                                                return;
                                                                            }
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                    l61Var.setFilled(true);
                                                                    l61Var.i(wi6.M0(2131750346, null), !this.c3, true);
                                                                    l61Var.g(null, !this.c3);
                                                                    l61Var.setOnClickListener(new v2b(this, (byte) 2));
                                                                }
                                                            }
                                                            tL_starGiftUnique2 = tL_starGiftUnique;
                                                            this.k1.setTitle(this.R2);
                                                            a6bVar2 = this.J2;
                                                            if (a6bVar2 == null) {
                                                            }
                                                        } else {
                                                            if (round > 0) {
                                                                str = "+";
                                                            } else {
                                                                str = "+";
                                                                str7 = "-";
                                                            }
                                                            ?? spannableString4 = new SpannableString(wi6.a0(null, null, 2131749266, str7 + wi6.E(Math.abs(round), ' ') + "%"));
                                                            spannableString4.setSpan(new ForegroundColorSpan(p0c.u0(round > 0 ? p0c.dk : p0c.k7, this.H0)), 0, spannableString4.length(), 33);
                                                            str2 = spannableString4;
                                                            String M02 = wi6.M0(2131749281, null);
                                                            String str82 = str2;
                                                            if (str2 == null) {
                                                            }
                                                            this.Z1.f(M02, str82, wi6.M0(2131749280, null), new dra((Object) this, (Object) tL_starGiftUnique, (Object) e, (byte) 9), null);
                                                            stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                                            if (stargiftattributeoriginaldetails != null) {
                                                            }
                                                            if (this.g3 != null) {
                                                            }
                                                            a6bVar = this.J2;
                                                            l61 l61Var2 = this.b2;
                                                            if (a6bVar != null) {
                                                            }
                                                            if (this.g3 != null) {
                                                            }
                                                            tL_starGiftUnique2 = tL_starGiftUnique;
                                                            this.k1.setTitle(this.R2);
                                                            a6bVar2 = this.J2;
                                                            if (a6bVar2 == null) {
                                                            }
                                                        }
                                                    }
                                                }
                                                str = "+";
                                                cls2 = cls;
                                                str2 = null;
                                                String M022 = wi6.M0(2131749281, null);
                                                String str822 = str2;
                                                if (str2 == null) {
                                                }
                                                this.Z1.f(M022, str822, wi6.M0(2131749280, null), new dra((Object) this, (Object) tL_starGiftUnique, (Object) e, (byte) 9), null);
                                                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                                if (stargiftattributeoriginaldetails != null) {
                                                }
                                                if (this.g3 != null) {
                                                }
                                                a6bVar = this.J2;
                                                l61 l61Var22 = this.b2;
                                                if (a6bVar != null) {
                                                }
                                                if (this.g3 != null) {
                                                }
                                                tL_starGiftUnique2 = tL_starGiftUnique;
                                                this.k1.setTitle(this.R2);
                                                a6bVar2 = this.J2;
                                                if (a6bVar2 == null) {
                                                }
                                            }
                                        }
                                        str = "+";
                                        cls2 = cls;
                                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                        if (stargiftattributeoriginaldetails != null) {
                                        }
                                        if (this.g3 != null) {
                                        }
                                        a6bVar = this.J2;
                                        l61 l61Var222 = this.b2;
                                        if (a6bVar != null) {
                                        }
                                        if (this.g3 != null) {
                                        }
                                        tL_starGiftUnique2 = tL_starGiftUnique;
                                        this.k1.setTitle(this.R2);
                                        a6bVar2 = this.J2;
                                        if (a6bVar2 == null) {
                                        }
                                    }
                                } else {
                                    final String str11 = tL_starGiftUnique.owner_address;
                                    vvbVar2 = vvbVar4;
                                    V0(vvbVar4, wi6.M0(2131749997, null), str11, 14.0f, 2.0f, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: z2b
                                        public final /* synthetic */ o6b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b102 = b11;
                                            String str72 = str11;
                                            o6b o6bVar = this.b;
                                            switch (b102) {
                                                case 0:
                                                    bm.g(str72);
                                                    o6bVar.j().Q(R.raw.copy, 36, wi6.M0(2131742674, null)).k(false);
                                                    break;
                                                case 1:
                                                    bm.g(str72);
                                                    o6bVar.j().Q(R.raw.copy, 36, wi6.M0(2131742674, null)).k(false);
                                                    break;
                                                default:
                                                    bm.g(str72);
                                                    o6bVar.j().Q(R.raw.copy, 36, wi6.M0(2131742674, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                b2 = b11;
                                cls = TL_stars.starGiftAttributeBackdrop.class;
                                vvbVar = vvbVar2;
                            }
                        }
                        i = 8;
                        r10 = vvbVar;
                        r12 = b2;
                        r15 = z2;
                        X0(a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        X0(a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        X0(a9b.i(tL_starGiftUnique.attributes, cls));
                        String str72 = "+";
                        if (!z) {
                        }
                        str = "+";
                        cls2 = cls;
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails != null) {
                        }
                        if (this.g3 != null) {
                        }
                        a6bVar = this.J2;
                        l61 l61Var2222 = this.b2;
                        if (a6bVar != null) {
                        }
                        if (this.g3 != null) {
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.k1.setTitle(this.R2);
                        a6bVar2 = this.J2;
                        if (a6bVar2 == null) {
                        }
                    } else {
                        charSequence2 = stargiftattributemodel.name;
                    }
                }
                charSequence = charSequence2;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                k6b k6bVar42 = k6bVar;
                k6bVar42.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.k3 = null;
                vvb vvbVar42 = this.Z1;
                vvbVar42.removeAllViews();
                if (z) {
                }
                i = 8;
                r10 = vvbVar;
                r12 = b2;
                r15 = z2;
                X0(a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                X0(a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                X0(a9b.i(tL_starGiftUnique.attributes, cls));
                String str722 = "+";
                if (!z) {
                }
                str = "+";
                cls2 = cls;
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails != null) {
                }
                if (this.g3 != null) {
                }
                a6bVar = this.J2;
                l61 l61Var22222 = this.b2;
                if (a6bVar != null) {
                }
                if (this.g3 != null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.k1.setTitle(this.R2);
                a6bVar2 = this.J2;
                if (a6bVar2 == null) {
                }
            }
        } else {
            charSequence = m38.c(this.g3).e();
        }
        b = 1;
        if (tL_textWithEntities != null) {
        }
        spannable = null;
        k6b k6bVar422 = k6bVar;
        k6bVar422.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
        this.k3 = null;
        vvb vvbVar422 = this.Z1;
        vvbVar422.removeAllViews();
        if (z) {
        }
        i = 8;
        r10 = vvbVar;
        r12 = b2;
        r15 = z2;
        X0(a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
        X0(a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
        X0(a9b.i(tL_starGiftUnique.attributes, cls));
        String str7222 = "+";
        if (!z) {
        }
        str = "+";
        cls2 = cls;
        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
        if (stargiftattributeoriginaldetails != null) {
        }
        if (this.g3 != null) {
        }
        a6bVar = this.J2;
        l61 l61Var222222 = this.b2;
        if (a6bVar != null) {
        }
        if (this.g3 != null) {
        }
        tL_starGiftUnique2 = tL_starGiftUnique;
        this.k1.setTitle(this.R2);
        a6bVar2 = this.J2;
        if (a6bVar2 == null) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.a).b(this, xw7.M3);
        xw7.f(this.a).b(this, xw7.h4);
    }

    @Override // ry0, android.app.Dialog
    public final void onBackPressed() {
        k6b k6bVar;
        n5b n5bVar;
        if (this.Z2.c(4) && (k6bVar = this.W1) != null && (n5bVar = k6bVar.N) != null) {
            if (n5bVar.j0) {
                return;
            }
            if (n5bVar.k0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.u2 || this.Z2.b <= 0 || this.b2.R || this.o3) {
            super.onBackPressed();
            return;
        }
        fc7 fc7Var = this.B2;
        if (fc7Var != null) {
            l2(fc7Var, null);
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                n2(savedStarGift, this.A2);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
                if (tL_starGiftUnique != null) {
                    m2(this.C2, tL_starGiftUnique, this.A2);
                }
            }
        }
        D2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.a).n(this, xw7.M3);
        xw7.f(this.a).n(this, xw7.h4);
    }

    public final long p1() {
        TLRPC.Peer peer;
        fc7 fc7Var = this.B2;
        if (fc7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? qi3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.O1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
            if (tL_starGiftUnique != null) {
                return qi3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = fc7Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? qi3.n(peer2) : fc7Var.Y3() ? fc7.E0(this.B2.k) : znc.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return qi3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return qi3.n(peer3);
        }
        return 0L;
    }

    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        jk jkVar = jk.b;
        l61 l61Var = this.b2;
        if (z) {
            l61Var.i(fbb.u1(fbb.W0(wi6.a0(null, null, 2131745735, tL_starGiftUnique.getResellAmount(jkVar).d()), true), true), !this.c3, true);
            l61Var.g(l38.p(tL_starGiftUnique) ? null : fbb.U0(wi6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.c3);
            return;
        }
        l61Var.i(fbb.U0(wi6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.c3, true);
        ik resellAmount2 = tL_starGiftUnique.getResellAmount(jkVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && l38.g(this.a, tL_starGiftUnique, z1())) {
            r4 = fbb.u1(fbb.W0(wi6.a0(null, null, 2131745736, resellAmount2.d()), true), true);
        }
        l61Var.g(r4, !this.c3);
    }

    public final TL_stars.StarGift q1() {
        fc7 fc7Var = this.B2;
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            if (message == null) {
                return null;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                return ((TLRPC.TL_messageActionStarGift) messageAction).gift;
            }
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                return ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                return savedStarGift.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void q2() {
        k6b k6bVar = this.W1;
        k6bVar.P = true;
        x4b x4bVar = this.X1;
        x4bVar.setPadding(x4bVar.getPaddingLeft(), bm.M(18.0f), x4bVar.getPaddingRight(), x4bVar.getPaddingBottom());
        vvb vvbVar = this.Z1;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vvbVar.getLayoutParams();
        marginLayoutParams.bottomMargin = bm.M(9.33f);
        vvbVar.setLayoutParams(marginLayoutParams);
        k6bVar.d[0].setOnClickListener(new v2b(this, (byte) 15));
        ud6 ud6Var = k6bVar.E[0];
        if (ud6Var != null) {
            ud6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final String r1() {
        TL_stars.StarGift q1 = q1();
        if (!(q1 instanceof TL_stars.TL_starGiftUnique)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) q1).title);
        sb.append(" #");
        return j47.m(r3.num, ',', sb);
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = znc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= TLObject.FLAG_12;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.W1.setWalletDisplayed(z);
        H2();
    }

    public final void s2(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.Q2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            s8b s8bVar = this.A2;
            Object obj = (s8bVar == null || i < 0 || i >= s8bVar.e()) ? null : this.A2.get(i);
            if (obj != null) {
                if ((z ? this.U1 : this.T1) != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (l1((z ? this.U1 : this.T1).z2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (m1((z ? this.U1 : this.T1).D2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                o35 o35Var = new o35(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (this.W1.P) {
                    o35Var.q2();
                }
                an9 an9Var = this.N2;
                if (an9Var != null) {
                    o35Var.N2 = an9Var;
                }
                if (this.d2) {
                    o35Var.d2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    o35Var.n2((TL_stars.SavedStarGift) obj, this.A2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    o35Var.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.A2);
                }
                bm.F2(o35Var.b);
                if (z) {
                    this.U1 = o35Var;
                } else {
                    this.T1 = o35Var;
                }
            }
        }
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        fc7 fc7Var;
        TLRPC.Message message;
        String str;
        if (pk7.u1(this.a).y2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.d3;
        if (nftitem != null && (str = this.C2) != null && this.D2 != null) {
            TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
            tLMethod_payments_getUniqueStarGift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getUniqueStarGift, new lc8((tw7) this, (Object) nftitem, str, (byte) 22));
        }
        if (this.C2 != null && this.D2 == null) {
            de deVar = new de(3, null, getContext());
            deVar.r(500L);
            TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift2 = new TLMethod_payments_getUniqueStarGift();
            tLMethod_payments_getUniqueStarGift2.slug = this.C2;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getUniqueStarGift2, new nwa(this, deVar, (byte) 2));
        } else if (this.z2 == null && (fc7Var = this.B2) != null && (message = fc7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        de deVar2 = new de(3, null, getContext());
                        deVar2.r(500L);
                        TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                        tLMethod_messages_getMessages.id.add(pk7.j1(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getMessages, new lc8((Object) this, (Object) tL_messageActionStarGift, (Object) deVar2, (byte) 21));
                        return;
                    }
                    if (t1() != null) {
                        de deVar3 = new de(3, null, getContext());
                        deVar3.r(500L);
                        a9b.v(this.a, false).J(t1(), new co9(this, deVar3, (byte) 14));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final TL_stars.InputSavedStarGift t1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.O1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = pk7.u1(this.a).l1(j);
            fc7 fc7Var = this.B2;
            if (fc7Var == null || (message3 = fc7Var.k) == null) {
                TL_stars.SavedStarGift savedStarGift = this.z2;
                if (savedStarGift != null) {
                    if ((savedStarGift.flags & 2048) == 0) {
                        return null;
                    }
                    tL_inputSavedStarGiftChat.saved_id = savedStarGift.saved_id;
                    return tL_inputSavedStarGiftChat;
                }
                if (this.D2 == null || TextUtils.isEmpty(this.C2)) {
                    return tL_inputSavedStarGiftChat;
                }
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = this.C2;
                return tL_inputSavedStarGiftSlug;
            }
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if ((tL_messageActionStarGift.flags & TLObject.FLAG_12) == 0) {
                    return null;
                }
                tL_inputSavedStarGiftChat.saved_id = tL_messageActionStarGift.saved_id;
                return tL_inputSavedStarGiftChat;
            }
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return null;
            }
            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
            if ((tL_messageActionStarGiftUnique.flags & 128) == 0) {
                return null;
            }
            tL_inputSavedStarGiftChat.saved_id = tL_messageActionStarGiftUnique.saved_id;
            return tL_inputSavedStarGiftChat;
        }
        fc7 fc7Var2 = this.B2;
        if (fc7Var2 != null && (message2 = fc7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                pk7 u1 = pk7.u1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                tL_inputSavedStarGiftChat2.peer = u1.l1(peer != null ? qi3.n(peer) : fc7.E0(this.B2.k));
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (fc7Var2 != null && (message = fc7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                pk7 u12 = pk7.u1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                tL_inputSavedStarGiftChat3.peer = u12.l1(peer2 != null ? qi3.n(peer2) : fc7.E0(this.B2.k));
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        fc7 fc7Var3 = this.B2;
        if (fc7Var3 != null) {
            TLRPC.Message message4 = fc7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = fc7Var3.i1();
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.z2;
        if (savedStarGift2 != null) {
            tL_inputSavedStarGiftUser.msg_id = savedStarGift2.msg_id;
            return tL_inputSavedStarGiftUser;
        }
        if (this.D2 == null || TextUtils.isEmpty(this.C2)) {
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug2 = new TL_stars.TL_inputSavedStarGiftSlug();
        tL_inputSavedStarGiftSlug2.slug = this.C2;
        return tL_inputSavedStarGiftSlug2;
    }

    public final void t2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        TLRPC.Peer peer = A1.owner_id;
        if (peer == null) {
            peer = A1.host_id;
        }
        long n = qi3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.w2.setText(wi6.a0(null, null, 2131749733, j47.m(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131749735, null));
        if (n == znc.h(this.a).e() && !znc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            gp2 gp2Var = this.V2;
            if (gp2Var == null) {
                gp2Var = new gp2(R.drawable.msg_mini_lock3, 0);
                this.V2 = gp2Var;
            }
            spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        l61 l61Var = this.b2;
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new v2b(this, (byte) 13));
        this.W1.setWearPreview(pk7.u1(this.a).d2(n));
        D2(2, false, null);
        this.u2 = true;
    }

    @Override // ry0
    public final void u0(int i) {
        super.u0(i);
        bm.s3(this, 0, false, null);
    }

    public final String u1() {
        TL_stars.StarGift q1 = q1();
        if (!(q1 instanceof TL_stars.TL_starGiftUnique) || q1.slug == null) {
            return null;
        }
        return pk7.u1(this.a).P2 + "/nft/" + q1.slug;
    }

    public final void u2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new n83(), getContext());
        String M0 = wi6.M0(2131749652, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.W2(wi6.M0(2131749654, null));
        o40.v(null, 2131747424, alertDialog$Builder, null);
    }

    public final int v1() {
        int indexOf;
        s8b s8bVar = this.A2;
        if (s8bVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift != null) {
            indexOf = s8bVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = s8bVar.indexOf(tL_starGiftUnique);
        }
        if (indexOf >= 0) {
            return indexOf;
        }
        TL_stars.StarGift q1 = q1();
        for (int i = 0; i < this.A2.e(); i++) {
            Object obj = this.A2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift2 = this.z2;
                if (savedStarGift2 != null) {
                    if (l1(savedStarGift2, (TL_stars.SavedStarGift) obj)) {
                        return i;
                    }
                }
                if (q1 != null) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj).gift;
                    if (q1 != starGift) {
                        if ((q1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && q1.id == starGift.id) {
                        }
                    }
                    return i;
                }
                continue;
            } else {
                if ((obj instanceof TL_stars.TL_starGiftUnique) && m1(this.D2, (TL_stars.TL_starGiftUnique) obj)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final void v2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique A1 = A1();
        TL_stars.InputSavedStarGift t1 = t1();
        if (t1 == null || A1 == null) {
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
        tL_inputInvoiceStarGiftDropOriginalDetails.stargift = t1;
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
        JSONObject u = by0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new fv0((Object) this, (Object) charSequence, (Object) A1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 21));
    }

    public final TL_stars.SavedStarGift w1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.Q2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            s8b s8bVar = this.A2;
            Object obj = (s8bVar == null || i < 0 || i >= s8bVar.e()) ? null : this.A2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final void w2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new s25(this.a, qi3.n(A1.owner_id), new y2b(this, (byte) 6), this.H0, context, A1).show();
    }

    public final TL_stars.TL_starGiftUnique x1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.Q2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            s8b s8bVar = this.A2;
            Object obj = (s8bVar == null || i < 0 || i >= s8bVar.e()) ? null : this.A2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void x2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        in5 in5Var = this.z3;
        if ((in5Var != null && in5Var.W && this.A3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof xxa)) {
                return;
            } else {
                layout = ((xxa) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            i61[] i61VarArr = (i61[]) spanned.getSpans(0, spanned.length(), i61.class);
            if (i61VarArr == null || i61VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(i61VarArr[i61VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof xxa)) {
                return;
            }
            xxa xxaVar = (xxa) view;
            primaryHorizontal = (xxaVar.getRightDrawableWidth() / 2.0f) + xxaVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        a5b a5bVar = this.P1;
        a5bVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        in5 in5Var2 = this.z3;
        if (in5Var2 != null) {
            in5Var2.f(true);
            this.z3 = null;
        }
        in5 in5Var3 = new in5(getContext(), 3);
        in5Var3.q(!z);
        in5Var3.u(charSequence);
        in5Var3.p(0.0f, (iArr[0] + primaryHorizontal) - (bm.M(16.0f) + this.s0));
        in5Var3.setTranslationY(((iArr[1] - bm.M(100.0f)) - (view.getHeight() / 2.0f)) + bm.M((z ? 18 : 0) + 4.33f));
        in5Var3.d = 3000L;
        in5Var3.setPadding(bm.M(16.0f) + this.s0, 0, bm.M(16.0f) + this.s0, 0);
        in5Var3.r0 = new oh(in5Var3, (byte) 8);
        in5Var3.x();
        a5bVar.addView(in5Var3, n6f.c(100.0f, -1));
        this.z3 = in5Var3;
        this.A3 = view;
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new q38(this.a, qi3.n(A1.owner_id), new y2b(this, (byte) 3), this.H0, context, A1).show();
    }

    public final long z1() {
        if (this.D2 != null && this.E2) {
            long j = this.O1;
            if (j != 0) {
                return j;
            }
        }
        return znc.h(this.a).e();
    }

    public final void z2(int i, Context context, boolean z) {
        LinearLayout i2 = nu9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(64.0f);
        int i3 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.u0(i3, this.H0));
        n1c M2 = r1c.M(i3);
        k0c k0cVar = this.H0;
        frameLayout.setBackground(I);
        r1c.j(frameLayout, I, M2, null, k0cVar);
        i2.addView(frameLayout, n6f.t(64, 64, 49, 0, 6, 0, 0));
        fd9 fd9Var = new fd9(context);
        fd9Var.setScaleType(ImageView.ScaleType.CENTER);
        fd9Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(fd9Var, n6f.r(64, 64, 17));
        fd9Var.d();
        TextView b = sef.b(context, 20.0f, p0c.A6, true, null);
        b.setGravity(17);
        b.setText(wi6.M0(z ? 2131749905 : 2131749811, null));
        i2.addView(b, n6f.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = sef.b(context, 14.0f, p0c.z6, false, null);
        b2.setGravity(17);
        b2.setText(wi6.a0(null, null, z ? 2131749906 : 2131749812, wi6.c0(Math.max(10, i))));
        i2.addView(b2, n6f.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
        alertDialog$Builder.o();
    }
}
