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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class meb extends k11 implements f38 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final tcb A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public TL_stars.SavedStarGift C2;
    public ws5 C3;
    public qgb D2;
    public View D3;
    public fi7 E2;
    public String F2;
    public TL_stars.TL_starGiftUnique G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public ydb M2;
    public boolean N2;
    public wcb O2;
    public boolean P2;
    public ut9 Q2;
    public final long R1;
    public final int[] R2;
    public final xcb S1;
    public j01 S2;
    public final scb T1;
    public int T2;
    public final ps4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public q85 W1;
    public final HashSet W2;
    public q85 X1;
    public xu9 X2;
    public final vcb Y1;
    public pr2 Y2;
    public final ieb Z1;
    public boolean Z2;
    public final tcb a2;
    public lcb a3;
    public final vj6 b2;
    public Float b3;
    public final r3c c2;
    public odb c3;
    public final vj6 d2;
    public ValueAnimator d3;
    public final f81 e2;
    public pr2 e3;
    public final f81 f2;
    public boolean f3;
    public boolean g2;
    public TL_wallet.nftItem g3;
    public g85 h2;
    public rdd h3;
    public final FrameLayout i2;
    public sdd i3;
    public final vj6 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public keb n2;
    public View n3;
    public boolean o2;
    public eb9 o3;
    public final tcb p2;
    public boolean p3;
    public final ec[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final fl2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final fl2 w2;
    public TLRPC.PaymentForm w3;
    public boolean x2;
    public final pr2[] x3;
    public final tcb y2;
    public final tab y3;
    public final TextView z2;
    public int z3;

    public meb(Context context, int i, long j, h8c h8cVar, View view) {
        super(context, (e) null, false, false, h8cVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new odb(0, 0);
        this.f3 = true;
        this.x3 = new pr2[1];
        this.y3 = new tab(this, (byte) 15);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, cn.M(82.0f) / (cn.q.y + cn.m));
        this.w = true;
        this.b = new if6((byte) 26, context, this);
        xcb xcbVar = new xcb(this, context);
        this.S1 = xcbVar;
        scb scbVar = new scb(this, context);
        this.T1 = scbVar;
        scbVar.setAdapter(new aq0((byte) 7, context, this));
        G2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = l8c.b5;
        n9c.h(i2, h8cVar, view2);
        FrameLayout.LayoutParams e = mgf.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(scbVar, mgf.e(-1, -1, j38.D1));
        H(i2);
        cn.F2(this.m1);
        xcbVar.addView(this.m1, mgf.e(-1, -1, j38.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        tcb tcbVar = new tcb(this, context, (byte) 0);
        this.a2 = tcbVar;
        tcbVar.setOrientation(1);
        tcbVar.setPadding(cn.M(14.0f) + this.v0, cn.M(16.0f), cn.M(14.0f) + this.v0, cn.M(68.0f));
        xcbVar.addView(tcbVar, mgf.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        ax2.t(textView, 1, 40.0f);
        int i4 = l8c.xi;
        n9c.X(textView, i4, h8cVar);
        linearLayout.addView(textView, mgf.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        n9c.X(textView2, l8c.t6, h8cVar);
        linearLayout.addView(textView2, mgf.t(-1, 20, 1, 0, 3, 0, 0));
        tcbVar.addView(linearLayout, mgf.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        vj6 vj6Var = new vj6(context, h8cVar);
        this.b2 = vj6Var;
        int i5 = l8c.k5;
        n9c.X(vj6Var, i5, h8cVar);
        vj6Var.setTextSize(1, 12.0f);
        vj6Var.setGravity(17);
        vj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        vj6Var.setDisablePaddingsOffsetY(true);
        tcbVar.addView(vj6Var, mgf.t(-2, -2, 1, 4, -2, 4, 16));
        vj6Var.setVisibility(8);
        r3c r3cVar = new r3c(context, h8cVar);
        this.c2 = r3cVar;
        tcbVar.addView(r3cVar, mgf.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        vj6 vj6Var2 = new vj6(context, h8cVar);
        this.d2 = vj6Var2;
        n9c.X(vj6Var2, i5, h8cVar);
        vj6Var2.setTextSize(1, 12.0f);
        vj6Var2.setGravity(17);
        vj6Var2.setLineSpacing(cn.M(2.0f), 1.0f);
        n9c.G(vj6Var2, i4, h8cVar);
        vj6Var2.setDisablePaddingsOffsetY(true);
        vj6Var2.setPadding(cn.M(5.0f), 0, cn.M(5.0f), 0);
        tcbVar.addView(vj6Var2, mgf.t(-2, -2, 1, 4, 2, 4, 8));
        vj6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = l8c.c6;
        l4a W = l8c.W(l8c.u0(i6, h8cVar), 21, 21);
        j9c M = n9c.M(i6);
        linearLayout2.setBackground(W);
        n9c.j(linearLayout2, W, null, M, h8cVar);
        fl2 fl2Var = new fl2(24, h8cVar, context);
        this.w2 = fl2Var;
        int i7 = l8c.b7;
        int i8 = l8c.d7;
        int i9 = l8c.e7;
        fl2Var.b(i7, i8, i9);
        fl2Var.setDrawUnchecked(true);
        fl2Var.a(false, false);
        fl2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(fl2Var, mgf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = l8c.d5;
        n9c.X(textView3, i10, h8cVar);
        ax2.q(14.0f, 1, 2131750270, textView3, null);
        linearLayout2.addView(textView3, mgf.t(-2, -2, 16, 9, 0, 0, 0));
        tcbVar.addView(linearLayout2, mgf.t(-2, -2, 1, 0, -4, 0, 4));
        anf.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new qab(this, (byte) 27));
        linearLayout2.setVisibility(8);
        tcb tcbVar2 = new tcb(this, context, (byte) 1);
        this.p2 = tcbVar2;
        tcbVar2.setOrientation(1);
        tcbVar2.setPadding(cn.M(4.0f) + this.v0, cn.M(24.0f), cn.M(4.0f) + this.v0, cn.M(66.0f));
        xcbVar.addView(tcbVar2, mgf.e(-1, -1, 55));
        ec[] ecVarArr = {r7, r7, r7};
        this.q2 = ecVarArr;
        ec ecVar = new ec(h8cVar, context, false);
        ecVar.a(R.drawable.menu_feature_unique, xo6.M0(2131749732, null), xo6.M0(2131749231, null));
        tcbVar2.addView(ecVarArr[0], mgf.o(-1, -2));
        ec ecVar2 = new ec(h8cVar, context, false);
        ecVar2.a(R.drawable.menu_feature_tradable, xo6.M0(2131749726, null), xo6.M0(2131749229, null));
        tcbVar2.addView(ecVarArr[1], mgf.o(-1, -2));
        ec ecVar3 = new ec(h8cVar, context, false);
        ecVar3.a(R.drawable.menu_wear, xo6.M0(2131749226, null), xo6.M0(2131749227, null));
        tcbVar2.addView(ecVarArr[2], mgf.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = l8c.X6;
        n9c.h(i11, h8cVar, view3);
        tcbVar2.addView(view3, mgf.n(1.0f / cn.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        linearLayout3.setOrientation(0);
        l4a W2 = l8c.W(l8c.u0(i6, h8cVar), 6, 6);
        j9c M2 = n9c.M(i6);
        linearLayout3.setBackground(W2);
        n9c.j(linearLayout3, W2, null, M2, h8cVar);
        fl2 fl2Var2 = new fl2(24, h8cVar, context);
        this.t2 = fl2Var2;
        fl2Var2.b(i7, i8, i9);
        fl2Var2.setDrawUnchecked(true);
        fl2Var2.a(false, false);
        fl2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(fl2Var2, mgf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        n9c.X(textView4, i10, h8cVar);
        ax2.q(14.0f, 1, 2131750278, textView4, null);
        linearLayout3.addView(textView4, mgf.t(-2, -2, 16, 9, 0, 0, 0));
        tcbVar2.addView(linearLayout3, mgf.t(-2, -2, 1, 0, 0, 0, 4));
        anf.b(linearLayout3, 0.025f, 1.5f);
        tcb tcbVar3 = new tcb(this, context, (byte) 2);
        this.y2 = tcbVar3;
        tcbVar3.setOrientation(1);
        tcbVar3.setPadding(cn.M(4.0f) + this.v0, cn.M(20.0f), cn.M(4.0f) + this.v0, cn.M(66.0f));
        xcbVar.addView(tcbVar3, mgf.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        n9c.X(textView5, i10, h8cVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(cn.o());
        tcbVar3.addView(textView5, mgf.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        n9c.X(textView6, i10, h8cVar);
        textView6.setTextSize(1, 14.0f);
        dg9.q(textView6, 17, null, 2131749701);
        tcbVar3.addView(textView6, mgf.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(h8cVar, context, false);
        ecVar4.a(R.drawable.menu_feature_unique, xo6.M0(2131749707, null), xo6.M0(2131749708, null));
        tcbVar3.addView(r6[0], mgf.o(-1, -2));
        ec ecVar5 = new ec(h8cVar, context, false);
        ecVar5.a(R.drawable.menu_feature_cover, xo6.M0(2131749705, null), xo6.M0(2131749706, null));
        tcbVar3.addView(r6[1], mgf.o(-1, -2));
        ec ecVar6 = new ec(h8cVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(R.drawable.menu_verification, xo6.M0(2131749703, null), xo6.M0(2131749704, null));
        tcbVar3.addView(ecVarArr2[2], mgf.o(-1, -2));
        tcb tcbVar4 = new tcb(this, context, (byte) 3);
        this.A2 = tcbVar4;
        tcbVar4.setOrientation(1);
        tcbVar4.setPadding(cn.M(4.0f) + this.v0, cn.M(10.0f), cn.M(4.0f) + this.v0, cn.M(92.0f));
        xcbVar.addView(tcbVar4, mgf.e(-1, -1, 55));
        ec ecVar7 = new ec(h8cVar, context, false);
        ecVar7.a(R.drawable.menu_feature_unique, xo6.M0(2131749652, null), xo6.M0(2131749653, null));
        tcbVar4.addView(r7[0], mgf.o(-1, -2));
        ec ecVar8 = new ec(h8cVar, context, false);
        ecVar8.a(R.drawable.menu_random, xo6.M0(2131749650, null), xo6.M0(2131749651, null));
        tcbVar4.addView(r7[1], mgf.o(-1, -2));
        ec ecVar9 = new ec(h8cVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(R.drawable.menu_feature_affect, xo6.M0(2131749648, null), xo6.M0(2131749649, null));
        tcbVar4.addView(ecVarArr3[2], mgf.o(-1, -2));
        tcbVar.setAlpha(1.0f);
        tcbVar2.setAlpha(0.0f);
        tcbVar3.setAlpha(0.0f);
        tcbVar4.setAlpha(0.0f);
        ieb iebVar = new ieb(context, h8cVar, new tab(this, (byte) 16), new qab(this, (byte) 28), new qab(this, (byte) 29), new ecb(this, (byte) 0), new ecb(this, (byte) 1), new ecb(this, (byte) 2), new ecb(this, (byte) 3), new ecb(this, (byte) 4));
        this.Z1 = iebVar;
        iebVar.Q.c.setOnClickListener(new qab(this, (byte) 24));
        int i12 = this.v0;
        iebVar.setPadding(i12, 0, i12, 0);
        xcbVar.addView(iebVar, mgf.e(-1, -2, 55));
        au auVar = this.l1;
        this.I1 = true;
        auVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        n9c.h(i2, h8cVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        n9c.h(i11, h8cVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, mgf.a(-1.0f, 1.0f / cn.p, 55));
        f81 g = xyb.g(24, h8cVar, context, true);
        this.e2 = g;
        g.i(xo6.M0(2131747393, null), false, true);
        g.g(null, false);
        FrameLayout.LayoutParams d = mgf.d(-1, 48.0f, j38.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = cn.M(14.0f) + this.v0;
        d.rightMargin = cn.M(14.0f) + this.v0;
        frameLayout.addView(g, d);
        xcbVar.addView(frameLayout, mgf.e(-1, 72, 87));
        f81 f81Var = new f81(h8cVar, context, true);
        f81Var.setRoundRadius(24);
        f81Var.e();
        this.f2 = f81Var;
        f81Var.i(xo6.M0(2131749602, null), false, true);
        f81Var.setVisibility(8);
        f81Var.setOnClickListener(new qab(this, (byte) 25));
        FrameLayout.LayoutParams d2 = mgf.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(f81Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        n9c.h(i2, h8cVar, frameLayout2);
        vj6 vj6Var3 = new vj6(context, null);
        this.j2 = vj6Var3;
        vj6Var3.setTextSize(1, 12.0f);
        n9c.X(vj6Var3, i4, h8cVar);
        n9c.G(vj6Var3, i4, h8cVar);
        vj6Var3.setGravity(17);
        frameLayout2.addView(vj6Var3, mgf.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        xcbVar.addView(frameLayout2, mgf.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new ucb(this, (byte) 0));
        linearLayout3.setOnClickListener(new qab(this, (byte) 26));
        ps4 ps4Var = new ps4(context);
        this.U1 = ps4Var;
        xcbVar.addView(ps4Var, mgf.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(cn.M(6.0f) + this.v0, 0, cn.M(6.0f) + this.v0, 0);
        xcbVar.addView(frameLayout3, mgf.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        cn.F2(this.n1);
        xcbVar.addView(this.n1, mgf.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        vcb vcbVar = new vcb(context);
        this.Y1 = vcbVar;
        xcbVar.addView(vcbVar, mgf.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        cn.o2(new fz9(vcbVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean D1(int i, TL_stars.StarGift starGift) {
        if (!z98.p(starGift)) {
            return false;
        }
        ht htVar = pq7.v1(i).r4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !htVar.s.f;
    }

    public static boolean F1(int i, long j) {
        return j >= 0 ? hwc.h(i).e() == j : hh2.w(5, pq7.v1(i).N0(Long.valueOf(-j)));
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            return hwc.h(i).e() == j;
        }
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
        return N0 != null && N0.creator;
    }

    public static boolean I1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = km3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(n));
            if (a2 != null) {
                TLRPC.EmojiStatus emojiStatus = a2.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-n));
            if (N0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = N0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(r3c r3cVar, String str, String str2, float f, float f2, h8c h8cVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return r3cVar.g(str, str2, null, null);
        }
        float M = cn.M(f);
        TextView ocbVar = new ocb(r3cVar.getContext(), M);
        ocbVar.setTypeface(cn.r1("fonts/rmono.ttf"));
        int i = 0;
        ocbVar.setTextSize(0, M);
        ocbVar.setLineSpacing(cn.O(f2), 1.0f);
        n9c.X(ocbVar, l8c.A6, h8cVar);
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
                spannableStringBuilder.setSpan(new fx4(l8c.s6, h8cVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        ocbVar.setText(spannableStringBuilder);
        return r3cVar.d(ocbVar, str);
    }

    public static void W0(r3c r3cVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = xo6.M0(2131750268, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = xo6.M0(2131750261, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = xo6.M0(2131750269, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        r3cVar.f(str, starGiftAttribute.name, y1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void h2(e eVar) {
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        wi0 wi0Var = new wi0();
        wi0Var.a = true;
        T.showAsSheet(eVar, wi0Var);
    }

    public static SpannableStringBuilder k2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new pr2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new pr2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        cn.M2(spannableStringBuilder, spannableString, "👌");
        cn.M2(spannableStringBuilder, spannableString2, "👍");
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
        xo6 D0 = xo6.D0();
        return xo6.a0(null, null, 2131742126, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String s1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? xo6.M0(2131750071, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return yz6.k(r3.num, ',', sb);
    }

    public static String y1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return xo6.M0(2131749305, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return xo6.M0(2131749306, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return xo6.M0(2131749308, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return xo6.M0(2131749307, null);
        }
        if (!(starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
            return "";
        }
        int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        return i <= 0 ? "<0.1%" : fc.R0(i);
    }

    @Override // k11, i01
    public final boolean A() {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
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
        if (!z98.p(A1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = xo6.M0(2131749785, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131749373, null);
        if (f1()) {
            alertDialog$Builder.j(xo6.M0(2131750313, null), new lbb(this, (byte) 2));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override // i01
    public final boolean B() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return false;
        }
        return this.f0;
    }

    public final boolean B1(boolean z) {
        return (w1(z) == null && x1(z) == null) ? false : true;
    }

    public final boolean B2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!j19.B(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || z98.p(tL_starGiftUnique)) {
            return false;
        }
        c F = c.F(this.a);
        return c.b(tL_starGiftUnique.owner_address, F.A()) || F.D().c(tL_starGiftUnique.gift_address);
    }

    @Override // i01
    public final boolean C(MotionEvent motionEvent) {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        j01 j01Var = new j01(this, (byte) 10);
        this.S2 = j01Var;
        return j01Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, xg5 xg5Var) {
        TLMethod_payments_getStarGiftWithdrawalUrl tLMethod_payments_getStarGiftWithdrawalUrl;
        TL_stars.InputSavedStarGift t1 = t1();
        if (t1 == null) {
            if (xg5Var != null) {
                xg5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TLMethod_payments_withdrawStarGift tLMethod_payments_withdrawStarGift = new TLMethod_payments_withdrawStarGift();
            tLMethod_payments_withdrawStarGift.keep_on_profile = this.B3;
            tLMethod_payments_withdrawStarGift.stargift = t1;
            tLMethod_payments_withdrawStarGift.tmp_password = bArr;
            tLMethod_payments_getStarGiftWithdrawalUrl = tLMethod_payments_withdrawStarGift;
        } else {
            TLMethod_payments_getStarGiftWithdrawalUrl tLMethod_payments_getStarGiftWithdrawalUrl2 = new TLMethod_payments_getStarGiftWithdrawalUrl();
            tLMethod_payments_getStarGiftWithdrawalUrl2.stargift = t1;
            tLMethod_payments_getStarGiftWithdrawalUrl2.tmp_password = bArr;
            tLMethod_payments_getStarGiftWithdrawalUrl = tLMethod_payments_getStarGiftWithdrawalUrl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarGiftWithdrawalUrl, new zl1(this, xg5Var, twoStepVerificationActivity, z));
    }

    public final void C2(boolean z, ef efVar, l31 l31Var, Runnable runnable) {
        l31Var.d();
        hwc h = hwc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            Z1(z, l31Var, runnable);
        } else {
            C1(tmppassword2.tmp_password, null, z, new xg5(this, z, l31Var, runnable, efVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D2(int i, boolean z, ad8 ad8Var) {
        int i2;
        ws5 ws5Var;
        ydb ydbVar;
        ValueAnimator valueAnimator = this.d3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d3 = null;
        }
        ieb iebVar = this.Z1;
        if (i != 1) {
            cn.r(iebVar.t0);
        }
        if (!this.f3) {
            this.b3 = Float.valueOf(this.S1.b());
        }
        odb odbVar = this.c3;
        this.c3 = new odb(odbVar == null ? (byte) 0 : odbVar.b, i);
        j01 j01Var = this.S2;
        int finalHeight = iebVar.getFinalHeight();
        int o1 = o1();
        if (this.c3.d(1)) {
            FrameLayout frameLayout = this.k2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                j01Var.H(finalHeight, o1 + i2);
                if (this.c3.b == 0 && (ydbVar = this.M2) != null) {
                    ydbVar.c();
                }
                odb odbVar2 = this.c3;
                tcb tcbVar = this.A2;
                tcb tcbVar2 = this.y2;
                tcb tcbVar3 = this.p2;
                tcb tcbVar4 = this.a2;
                if (z) {
                    odbVar2.c = 1.0f;
                    O1();
                    tcbVar4.setVisibility(i == 0 ? 0 : 8);
                    tcbVar3.setVisibility(i == 1 ? 0 : 8);
                    tcbVar2.setVisibility(i == 2 ? 0 : 8);
                    tcbVar.setVisibility(i != 3 ? 8 : 0);
                    F2();
                    if (ad8Var != null) {
                        ad8Var.run();
                    }
                } else {
                    tcbVar4.setVisibility(odbVar2.b(0) ? 0 : 8);
                    tcbVar3.setVisibility(this.c3.b(1) ? 0 : 8);
                    tcbVar2.setVisibility(this.c3.b(2) ? 0 : 8);
                    tcbVar.setVisibility(this.c3.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.d3 = ofFloat;
                    ofFloat.addUpdateListener(new mia(this, (byte) 15));
                    this.d3.addListener(new mcb(this, i, ad8Var));
                    this.d3.setInterpolator(m93.h);
                    this.d3.setDuration(320L);
                    this.d3.start();
                    odb odbVar3 = this.c3;
                    yg0[] yg0VarArr = iebVar.d;
                    byte b = odbVar3.a;
                    byte b2 = odbVar3.b;
                    if (b != b2) {
                        vj9 x = yg0VarArr[b].getImageReceiver().x();
                        vj9 x2 = yg0VarArr[b2].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                    }
                }
                ws5Var = this.C3;
                if (ws5Var == null) {
                    ws5Var.f(true);
                    this.C3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        j01Var.H(finalHeight, o1 + i2);
        if (this.c3.b == 0) {
            ydbVar.c();
        }
        odb odbVar22 = this.c3;
        tcb tcbVar5 = this.A2;
        tcb tcbVar22 = this.y2;
        tcb tcbVar32 = this.p2;
        tcb tcbVar42 = this.a2;
        if (z) {
        }
        ws5Var = this.C3;
        if (ws5Var == null) {
        }
    }

    @Override // k11
    public final int E0() {
        return cn.M(12.0f);
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                return peer != null && km3.n(peer) == hwc.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, A) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void E2(boolean z) {
        meb mebVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        pq7.f1().edit().putInt("statusgiftpage", 3).apply();
        boolean I1 = I1(this.a, A1());
        boolean z2 = !I1;
        boolean I12 = I1(this.a, A1());
        f81 f81Var = this.e2;
        if (I12) {
            pq7.v1(this.a).z5(p1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            mebVar = this;
        } else {
            long p1 = p1();
            if (p1 >= 0) {
                if (!hwc.h(this.a).p()) {
                    w51 P = j().P(R.raw.star_premium_2, cn.R2(xo6.M0(2131750304, null), -1, 2, new tab(this, (byte) 7), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                pq7 v1 = pq7.v1(this.a);
                f81Var.setLoading(true);
                pq7.v1(this.a).H0().a(p1, new vpc((Object) this, (Object) v1, p1, (byte) 8));
                return;
            }
            mebVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = A1.id;
            pq7.v1(mebVar.a).z5(mebVar.p1(), tL_inputEmojiStatusCollectible, A1, null);
        }
        bg9 bg9Var = mebVar.Z1.M[1];
        if (I1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750306;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750303;
        }
        bg9Var.a(i, xo6.M0(i2, null), true);
        if (mebVar.x2) {
            mebVar.dismiss();
            return;
        }
        ad8 ad8Var = new ad8((byte) 15, (Object) mebVar, z2);
        if (mebVar.c3.c(0)) {
            ad8Var.run();
        } else {
            mebVar.D2(0, true, ad8Var);
        }
        f81Var.i(xo6.M0(2131747393, null), !mebVar.f3, true);
        f81Var.g(null, !mebVar.f3);
        f81Var.setOnClickListener(new qab(mebVar, (byte) 16));
    }

    @Override // k11
    public final CharSequence F0() {
        return this.U2;
    }

    public final void F2() {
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

    public final void G2() {
        boolean B1 = B1(false);
        scb scbVar = this.T1;
        scbVar.setPosition(B1 ? 1 : 0);
        scbVar.D(false);
        if (this.D2 == null || B1(true) || this.D2.e() >= this.D2.c()) {
            return;
        }
        this.D2.a();
    }

    public final boolean H1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!j19.B(tL_starGiftUnique) || !z98.p(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.g3 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || km3.n(peer) != hwc.h(this.a).e()) {
            return !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.F(this.a).A());
        }
        return true;
    }

    public final void H2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        TL_wallet.nftItem nftitem = this.g3;
        LinearLayout linearLayout = this.v2;
        if (nftitem == null || A1 == null) {
            linearLayout.setVisibility(8);
            return;
        }
        this.b2.setVisibility(8);
        this.d2.setVisibility(8);
        linearLayout.setVisibility(0);
        this.w2.a(A1.host_id != null, linearLayout.isAttachedToWindow());
    }

    public final TL_wallet.nftItem I2() {
        TL_wallet.nftItem nftitem = this.g3;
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
        this.G2 = tL_starGiftUnique;
        o2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void K1(ef efVar, fi7 fi7Var) {
        efVar.dismiss();
        this.J2 = true;
        l2(fi7Var, null);
        super.show();
    }

    public final void L1(ef efVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            efVar.dismiss();
            this.L2 = true;
            n2(savedStarGift, null);
            super.show();
            return;
        }
        efVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            w51 Q = d61.b0(T).Q(R.raw.error, 36, xo6.M0(2131748188, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void M1(long j) {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (this.e2.U || A1 == null || D1(this.a, A1) || H1(A1)) {
            return;
        }
        if (z98.p(A1) && !pq7.v1(this.a).r4.B0.f) {
            e T = LaunchActivity.T();
            dismiss();
            if (T != null) {
                T.presentFragment(new d2c());
                return;
            }
            return;
        }
        if (z98.p(A1)) {
            if (this.G2 == null || !this.H2 || j == hwc.h(this.a).e()) {
                a1(A1, j, null, true, null);
                return;
            }
            m75 m75Var = new m75(getContext(), this.K0, A1, j);
            m75Var.D1 = new vq1((Object) this, (Object) m75Var, (Object) A1, j, (byte) 9);
            m75Var.show();
            return;
        }
        kl klVar = A1.resale_ton_only ? kl.b : kl.a;
        if (this.G2 == null || !this.H2 || j == hwc.h(this.a).e()) {
            this.e2.setLoading(true);
            ygb.u(this.a, klVar).E(A1, j, null, true, new dbb(this, null, klVar, A1, j, null, true));
        } else {
            m75 m75Var2 = new m75(getContext(), this.K0, A1, j);
            m75Var2.D1 = new rr1(this, m75Var2, A1, j, klVar, (byte) 3);
            m75Var2.show();
        }
    }

    public final void N1() {
        lcb lcbVar = this.a3;
        if (lcbVar != null && !lcbVar.L) {
            lcbVar.dismiss();
        }
        String u1 = u1();
        lcb lcbVar2 = new lcb(this, getContext(), u1, u1, this.K0);
        this.a3 = lcbVar2;
        lcbVar2.m2 = new dw8(this, (byte) 21);
        lcbVar2.show();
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
        vcb vcbVar = this.Y1;
        xcb xcbVar = this.S1;
        this.a2.setAlpha(this.c3.a(0));
        this.p2.setAlpha(this.c3.a(1));
        this.y2.setAlpha(this.c3.a(2));
        this.A2.setAlpha(this.c3.a(3));
        FrameLayout frameLayout = this.i2;
        frameLayout.setAlpha(1.0f - this.c3.a(4));
        ieb iebVar = this.Z1;
        iebVar.d(this.c3);
        ImageView imageView = iebVar.V;
        if (this.c3.c(0) && (A1 = A1()) != null && !A1.crafted) {
            if (pq7.v1(this.a).r4.B0.f) {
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
            if (G1(this.a, km3.n(A1.owner_id))) {
                fi7 fi7Var = this.E2;
                if (fi7Var != null) {
                    TLRPC.Message message = fi7Var.k;
                    if (message != null) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        }
                    }
                } else {
                    TL_stars.SavedStarGift savedStarGift = this.C2;
                    if (savedStarGift != null) {
                        if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        }
                    }
                }
                imageView.setVisibility(r6);
                vcbVar.setAlpha(this.c3.a(0) * Utilities.l(cn.B1(xcbVar.b() - vcbVar.getHeight(), 0.0f, cn.M(32.0f))));
                xcbVar.c();
                xcbVar.invalidate();
                frameLayout.setVisibility(this.c3.c(4) ? 8 : 0);
                F2();
            }
        }
        int i = 8;
        imageView.setVisibility(i);
        vcbVar.setAlpha(this.c3.a(0) * Utilities.l(cn.B1(xcbVar.b() - vcbVar.getHeight(), 0.0f, cn.M(32.0f))));
        xcbVar.c();
        xcbVar.invalidate();
        frameLayout.setVisibility(this.c3.c(4) ? 8 : 0);
        F2();
    }

    public final void P1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        if (getContext() == null) {
            return;
        }
        if (tL_error == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            d61.c0("NULL_ERROR");
            return;
        }
        byte b = 0;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_account_getPassword(), new rab(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                z98.v(getContext(), this.a, this.K0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                d61.e0(tL_error);
                return;
            } else {
                xyb.v(null, 2131750605, d61.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = xo6.M0(2131749767, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = l8c.d5;
        n9c.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((xo6.a0 ? 5 : 3) | 48);
        textView.setText(cn.W2(xo6.M0(2131749771, null)));
        linearLayout.addView(textView, mgf.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(xo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), xo6.a0 ? 0 : cn.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        n9c.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((xo6.a0 ? 5 : 3) | 48);
        textView2.setText(cn.W2(xo6.M0(2131749770, null)));
        if (xo6.a0) {
            linearLayout2.addView(textView2, mgf.o(-1, -2));
            linearLayout2.addView(imageView, mgf.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, mgf.o(-2, -2));
            linearLayout2.addView(textView2, mgf.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(xo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), xo6.a0 ? 0 : cn.M(11.0f), 0);
        n9c.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        n9c.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((xo6.a0 ? 5 : 3) | 48);
        textView3.setText(cn.W2(xo6.M0(2131749769, null)));
        if (xo6.a0) {
            linearLayout3.addView(textView3, mgf.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, mgf.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, mgf.o(-2, -2));
            linearLayout3.addView(textView3, mgf.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(xo6.M0(2131749766, null), new vga(this, (byte) 18));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            n9c.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            dg9.q(textView4, (xo6.a0 ? i : 3) | 48, null, 2131749768);
            linearLayout.addView(textView4, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(xo6.M0(2131747393, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(efVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // k11
    public final boolean Q0() {
        return false;
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!z98.B(A1)) {
            djb.r1(getContext(), this.a, A1, new icb(this, A1, (byte) 2), this.K0);
        } else if (f1()) {
            V1();
        } else {
            z98.v(getContext(), this.a, this.K0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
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
        rdd rddVar = this.h3;
        if (rddVar != null) {
            i = ((e) rddVar.c).currentAccount;
            if (!mgd.G(i, rddVar.a.slug)) {
                rdd rddVar2 = this.h3;
                mgd mgdVar = rddVar2.c.s0;
                if (mgdVar == null || (nftitem = rddVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(mgdVar.T0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    d61 j3 = j();
                    h8c h8cVar = this.K0;
                    TL_stars.TL_starGiftUnique A1 = A1();
                    ArrayList arrayList2 = new ArrayList(pq7.v1(i2).r4.E0.f);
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
                            ygb v = ygb.v(i2, z);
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
                            spannableString.setSpan(new ncb(new boolean[1], i2, context, h8cVar, j, str9, str6), 0, spannableString.length(), 33);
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
                        spannableString2.setSpan(new ncb(new boolean[1], i2, context, h8cVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        A1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = xo6.V(null, null, 2131742546, objArr);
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
                        V = xo6.V(null, null, 2131742547, spannableStringBuilder, y50.g(1, arrayList3));
                    }
                    w51 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    a51 a51Var = M.e;
                    if (a51Var instanceof d51) {
                        TextView textView = ((d51) a51Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            rdd rddVar3 = this.h3;
            dismiss();
            Objects.requireNonNull(rddVar3);
            cn.h3(new fka(rddVar3, (byte) 28), 250L);
        }
    }

    public final void S1() {
        if (hwc.h(this.a).p() && (I1(this.a, A1()) || this.Z2)) {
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
        long n = km3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(xo6.a0(null, null, 2131749700, yz6.k(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131749702, null));
        if (!hwc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            pr2 pr2Var = this.Y2;
            if (pr2Var == null) {
                pr2Var = new pr2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = pr2Var;
            }
            spannableStringBuilder.setSpan(pr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        f81 f81Var = this.e2;
        f81Var.i(spannableStringBuilder, true, true);
        f81Var.g(null, true);
        f81Var.setOnClickListener(new qab(this, (byte) 12));
        this.Z1.setWearPreview(pq7.v1(this.a).e2(n));
        D2(2, true, null);
    }

    public final void T1(boolean z) {
        int i;
        fi7 fi7Var = this.E2;
        int i2 = 0;
        if (fi7Var != null) {
            TLRPC.Message message = fi7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
                }
            }
            i = 0;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                i = savedStarGift.can_craft_at;
            }
            i = 0;
        }
        byte b = 1;
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder.a.V = xo6.M0(2131749644, null);
            alertDialog$Builder.a.X = xo6.a0(null, null, 2131749645, xo6.x(i, true));
            y50.v(null, 2131747393, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(A1.gift_address) && !pq7.v1(this.a).r4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = xo6.M0(2131749659, null);
            alertDialog$Builder2.a.X = xo6.M0(2131749660, null);
            y50.v(null, 2131747393, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, A1.gift_id, A1.getDocument(), A1.title);
            if (c1()) {
                ldb ldbVar = this.Z1.Q;
                TL_stars.TL_starGiftUnique A12 = A1();
                if (A12 == null) {
                    ldbVar.getClass();
                } else {
                    while (true) {
                        jdb[] jdbVarArr = ldbVar.n;
                        if (i2 >= jdbVarArr.length) {
                            break;
                        }
                        jdb jdbVar = jdbVarArr[i2];
                        TL_stars.StarGift starGift = jdbVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            jdbVar.a(A12, true);
                            break;
                        }
                        i2++;
                    }
                    ldbVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new zab(this, b));
        if (this.X2 == null) {
            xu9 xu9Var = new xu9(this.a, A1.gift_id);
            this.X2 = xu9Var;
            xu9Var.a();
        }
        this.Z1.Q.setOnAddGift(new icb(this, A1, b));
        this.Z1.Q.setOnClose(new fcb(this, b));
        this.Z1.Q.setOnPendingTap(new fcb(this, (byte) 2));
        D2(4, true, null);
    }

    public final d61 U0() {
        zz0 zz0Var = this.c;
        w51.a(zz0Var, new rcb(this, zz0Var));
        return new d61(zz0Var, this.K0);
    }

    public final void U1(long j) {
        byte b = 0;
        if (j <= 0 || !uwc.c(pq7.v1(this.a).b2(j))) {
            new c95(getContext(), this.a, j, null, new wab(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, cn.W2(xo6.a0(null, null, 2131743188, km3.s(j)))).k(false);
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        byte b = 0;
        if (A1 == null || !A1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = xo6.M0(2131750143, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131749512, null);
            alertDialog$Builder.j(xo6.M0(2131750313, null), new lbb(this, b));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (f1()) {
            fa8 fa8Var = new fa8(this.a, this.K0, new ebb(this, r5, A1, (byte) 1), getContext());
            fa8[] fa8VarArr = {fa8Var};
            kl klVar = kl.b;
            long j = A1.getResellAmount(klVar).b;
            fa8Var.t1 = true;
            fa8Var.u1 = j;
            fa8Var.q1.setText(xo6.M0(2131750143, null));
            if (j > 0) {
                String b2 = jl.j(j, klVar).b();
                EditTextBoldCursor editTextBoldCursor = fa8Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                fa8Var.v1 = true;
                editTextBoldCursor.setText(b2);
                fa8Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            fa8Var.z0(fa8Var.r1);
            fa8VarArr[0].show();
        }
    }

    public final void W1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            fa8[] fa8VarArr = new fa8[1];
            fa8VarArr[0] = new fa8(this.a, this.K0, new ebb(this, fa8VarArr, A1, (byte) 0), getContext());
            ht htVar = pq7.v1(this.a).r4;
            fa8 fa8Var = fa8VarArr[0];
            boolean z = (A1 == null || !A1.onchain_sale) ? htVar.t.f : A1.fixed_sale;
            fa8Var.w1 = z;
            if (!fa8Var.t1) {
                fa8Var.q1.setText(xo6.M0(z ? 2131749387 : 2131749374, null));
            }
            fa8Var.z0(fa8Var.r1);
            fa8VarArr[0].show();
        }
    }

    public final void X0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        ydb ydbVar;
        Runnable runnable;
        Runnable bbbVar;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = xo6.M0(2131750268, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = xo6.M0(2131750261, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = xo6.M0(2131750269, null);
            c = 0;
        }
        if (this.N2 || ((ydbVar = this.M2) != null && ydbVar.o)) {
            deb debVar = new deb(getContext(), this.K0, new zab(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            r3c r3cVar = this.c2;
            tableRow.addView(new q3c(r3cVar, M0), layoutParams);
            tableRow.addView(new o3c(r3cVar, debVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            r3cVar.addView(tableRow);
            ydb ydbVar2 = this.M2;
            if (ydbVar2 != null) {
                if (c == 0) {
                    ydbVar2.d = debVar;
                }
                if (c == 1) {
                    ydbVar2.c = debVar;
                }
                if (c == 2) {
                    ydbVar2.b = debVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        b81[] b81VarArr = new b81[1];
        Integer[] numArr = new Integer[1];
        String y1 = y1(starGiftAttribute.rarity, numArr);
        boolean z = this.Q2 != null && (q1() instanceof TL_stars.TL_starGiftUnique);
        if (z) {
            bbbVar = new abb(this, starGiftAttribute, b);
        } else {
            if (!(starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
                runnable = null;
                TableRow f = this.c2.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
                b81VarArr[0] = (b81) ((o3c) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof o3c) {
                    o3c o3cVar = (o3c) childAt;
                    if (o3cVar.getChildCount() > 0 && (o3cVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) o3cVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (c81 c81Var : (c81[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), c81.class)) {
                                c81Var.n = cn.M(1.0f);
                                int u0 = l8c.u0(l8c.C6, this.K0);
                                Integer num = c81Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(u0);
                                    c81Var.f = num;
                                }
                                c81Var.h = num.intValue() == u0 ? 0.12f : 0.14f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new vbb(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), cn.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    eb1 eb1Var = new eb1(getContext(), l8c.u0(l8c.C6, this.K0));
                    eb1Var.setContentDescription(xo6.M0(2131749612, null));
                    eb1Var.setOnClickListener(new rxa(f, (byte) 7));
                    anf.b(eb1Var, 0.15f, 1.5f);
                    viewGroup.addView(eb1Var, mgf.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new qr3(runnable, (byte) 10));
                return;
            }
            bbbVar = new bbb(this, zArr, starGiftAttribute, b81VarArr, (byte) 0);
        }
        runnable = bbbVar;
        TableRow f2 = this.c2.f(M0, starGiftAttribute.name, y1, runnable, numArr[0]);
        b81VarArr[0] = (b81) ((o3c) f2.getChildAt(1)).getChildAt(0);
        if (z) {
        }
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            h8c h8cVar = this.K0;
            f81 f81Var = this.e2;
            Objects.requireNonNull(f81Var);
            sj7 sj7Var = new sj7(f81Var, (byte) 7);
            d61 j = j();
            tab tabVar = new tab(this, (byte) 8);
            HashMap hashMap = z98.a;
            if (A1 == null || TextUtils.isEmpty(A1.slug)) {
                return;
            }
            TLMethod_payments_cancelStarGiftOnchainSale tLMethod_payments_cancelStarGiftOnchainSale = new TLMethod_payments_cancelStarGiftOnchainSale();
            tLMethod_payments_cancelStarGiftOnchainSale.slug = A1.slug;
            z98.s(context, i, tLMethod_payments_cancelStarGiftOnchainSale, Boolean.valueOf(A1.fixed_sale), h8cVar, sj7Var, j, new gh5(A1, context, i, h8cVar, z98.j(A1), tabVar), null);
        }
    }

    public final void Y0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        h8c h8cVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView, i3, h8cVar, mode);
        linearLayout.addView(imageView, mgf.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = l8c.l5;
        n9c.X(textView, i4, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, mgf.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            n9c.s(imageView2, i4, this.K0, mode);
            linearLayout.addView(imageView2, mgf.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1(long j) {
        ws5 ws5Var = this.C3;
        if (ws5Var != null) {
            ws5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T == null || uwc.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == hwc.h(this.a).e()) {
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
            ygb.v(this.a, false).M(p1());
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
            ygb.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift != null && (!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) ? !(!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) ? !(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftSlug) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((TL_stars.TL_inputSavedStarGiftSlug) inputSavedStarGift).slug) : savedStarGift.saved_id != ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id) : savedStarGift.msg_id == ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id)) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                this.N2 = true;
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                TL_stars.SavedStarGift savedStarGift2 = this.C2;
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
                n2(savedStarGift2, this.D2);
                this.s3 = null;
                this.N2 = false;
                qgb qgbVar = this.D2;
                if (qgbVar != null) {
                    qgbVar.d();
                } else {
                    ygb.v(this.a, false).M(this.R1);
                }
                cn.g3(runnable);
                return;
            }
        }
        if (this.D2 == null) {
            ygb.v(this.a, false).M(p1());
        }
        this.N2 = true;
        this.C2 = null;
        this.B2 = false;
        fi7 fi7Var = new fi7(this.a, message, false, false);
        fi7Var.Z5();
        l2(fi7Var, this.D2);
        this.s3 = null;
        this.N2 = false;
        cn.g3(runnable);
    }

    public final void Z1(boolean z, l31 l31Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        wi wiVar = new wi((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = wiVar;
        twoStepVerificationActivity.d0 = r1();
        twoStepVerificationActivity.F0(new sta(this, runnable, l31Var, twoStepVerificationActivity));
    }

    public final void a1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, m75 m75Var) {
        d61 j2;
        qgb qgbVar = this.D2;
        if (m75Var != null) {
            zz0 zz0Var = m75Var.c;
            cn.x1(zz0Var.findFocus());
            j2 = new d61(zz0Var, this.K0);
        } else {
            j2 = j();
        }
        byte b = 0;
        z98.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.K0, new ibb(this, m75Var, b), j2, new jbb(this, m75Var, b), new kbb(qgbVar, tL_starGiftUnique, (byte) 0), null, null);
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
        ws5 ws5Var = this.C3;
        if (ws5Var != null) {
            ws5Var.f(true);
            this.C3 = null;
        }
        if (A2()) {
            return;
        }
        fi7 fi7Var = this.E2;
        if (fi7Var != null && (message3 = fi7Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    fi7 fi7Var2 = this.E2;
                    if (fi7Var2 != null && (message2 = fi7Var2.k) != null) {
                        TLRPC.MessageAction messageAction2 = message2.action;
                        if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            i3 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_transfer_at;
                            z2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    TL_stars.SavedStarGift savedStarGift = this.C2;
                    i3 = savedStarGift != null ? savedStarGift.can_transfer_at : 0;
                    z2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                    return;
                }
                TL_stars.SavedStarGift savedStarGift2 = this.C2;
                if (savedStarGift2 != null) {
                    TL_stars.StarGift starGift = savedStarGift2.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        i2 = savedStarGift2.can_export_at;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        int e = currentTime <= i2 ? 0 : dg9.e(Math.max(0, i2 - currentTime), 86400.0f, 1);
                        e85 e85Var = new e85();
                        e85Var.a = xo6.M0(2131749781, null);
                        e85Var.c = true;
                        e85Var.d = e;
                        e85Var.e = new ei(this, currentTime, i2, e, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        g85 g85Var = new g85(context2, i4, false, km0.a(i4).b(), null, e85Var, this.K0);
                        g85[] g85VarArr = {g85Var};
                        g85Var.show();
                        return;
                    }
                }
                fi7 fi7Var3 = this.E2;
                if (fi7Var3 == null || (message = fi7Var3.k) == null) {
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
                        e85 e85Var2 = new e85();
                        e85Var2.a = xo6.M0(2131749781, null);
                        e85Var2.c = true;
                        e85Var2.d = e;
                        e85Var2.e = new ei(this, currentTime2, i2, e, g85VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        g85 g85Var2 = new g85(context22, i42, false, km0.a(i42).b(), null, e85Var2, this.K0);
                        g85[] g85VarArr2 = {g85Var2};
                        g85Var2.show();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        TL_stars.SavedStarGift savedStarGift3 = this.C2;
        i = savedStarGift3 != null ? savedStarGift3.can_transfer_at : 0;
        if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
        }
    }

    public final boolean b1() {
        TLRPC.Peer peer;
        if (t1() == null) {
            return false;
        }
        fi7 fi7Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (fi7Var != null) {
            TLRPC.MessageAction messageAction = fi7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!fi7Var.a4() || ((fi7.E0(this.E2.k) > hwc.h(this.a).e() ? 1 : (fi7.E0(this.E2.k) == hwc.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && G1(this.a, km3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) pq7.v1(this.a).r4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                int g = ((int) pq7.v1(this.a).r4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i = this.a;
                long j = this.R1;
                if (G1(i, j)) {
                    int i2 = this.C2.flags;
                    if (((j < 0 ? 2048 : 8) & i2) != 0 && (i2 & 16) != 0 && (i2 & 2) != 0 && g > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, kyc kycVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder W2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
            str = uwc.l(a2);
            chat = a2;
        } else {
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
            if (N0 == null) {
                str = "";
                chat = N0;
            } else {
                str = N0.title;
                chat = N0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new ndb(getContext(), A1, chat), mgf.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        n9c.X(textView, l8c.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            W2 = spannableStringBuilder;
        } else {
            W2 = cn.W2(j2 > 0 ? xo6.K("Gift2TransferPriceText", (int) j2, ',', r1(), km3.s(j)) : xo6.a0(null, null, 2131749780, r1(), str));
        }
        textView.setText(W2);
        linearLayout.addView(textView, mgf.t(-1, -2, 48, 24, 4, 24, 4));
        r3c r3cVar = new r3c(getContext(), this.K0);
        W0(r3cVar, ygb.i(A1.attributes, TL_stars.starGiftAttributeModel.class));
        W0(r3cVar, ygb.i(A1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        W0(r3cVar, ygb.i(A1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(A1.slug) && (A1.flags & 256) != 0) {
            yk0.h();
            r3cVar.g(xo6.M0(2131749248, null), y50.i("~", yk0.f(A1.value_currency, yk0.h().g(A1.value_currency), A1.value_amount, true)), null, null);
        }
        linearLayout.addView(r3cVar, mgf.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? djb.b1(xo6.a0(null, null, 2131749787, Integer.valueOf((int) j2))) : xo6.M0(2131749788, null), new z92(kycVar, (byte) 3));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        ef efVar = alertDialog$Builder.a;
        efVar.Y0 = z;
        efVar.show();
    }

    public final boolean c1() {
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || A1.crafted || z98.p(A1)) {
            return false;
        }
        if (pq7.v1(this.a).r4.B0.f) {
            TL_wallet.nftItem I2 = I2();
            c[] cVarArr = c.U;
            if (I2 != null) {
                TL_stars.StarGift starGift = I2.gift;
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                    return true;
                }
            }
        }
        if (!G1(this.a, km3.n(A1.owner_id))) {
            return false;
        }
        fi7 fi7Var = this.E2;
        if (fi7Var != null) {
            TLRPC.Message message = fi7Var.k;
            if (message == null) {
                return false;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return false;
            }
            i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                return false;
            }
            i = savedStarGift.can_craft_at;
        }
        return i > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= i;
    }

    public final void c2(long j, kyc kycVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            fi7 fi7Var = this.E2;
            if (fi7Var == null || (message = fi7Var.k) == null) {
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
        b2(j, j2, null, true, kycVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d1() {
        if (this.g3 == null && t1() != null) {
            fi7 fi7Var = this.E2;
            if (fi7Var != null) {
                TLRPC.Message message = fi7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean a4 = fi7Var.a4();
                            boolean z = fi7.E0(this.E2.k) == hwc.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return G1(this.a, km3.n(peer));
                            }
                            if (!a4 || z) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                TL_stars.SavedStarGift savedStarGift = this.C2;
                if (savedStarGift != null) {
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (!(starGift2 instanceof TL_stars.TL_starGift) || starGift2.limited || starGift2.availability_total > 0 || starGift2.auction || savedStarGift.refunded || !G1(this.a, this.R1)) {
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
        ws5 ws5Var = this.C3;
        if (ws5Var != null) {
            ws5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 != null || (t1 = t1()) == null) {
            return;
        }
        fi7 fi7Var = this.E2;
        long j4 = this.R1;
        if (fi7Var != null) {
            TLRPC.MessageAction messageAction = fi7Var.k.action;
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
            z4 = tL_messageActionStarGift.prepaid_upgrade ? km3.n(tL_messageActionStarGift.from_id) != this.E2.d1() : tL_messageActionStarGift.upgrade_separate;
        } else {
            j = 0;
            TL_stars.SavedStarGift savedStarGift = this.C2;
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
            TL_stars.SavedStarGift savedStarGift2 = this.C2;
            str = savedStarGift2.prepaid_upgrade_hash;
            z4 = savedStarGift2.upgrade_separate;
        }
        TextView textView = this.u2;
        if (z) {
            textView.setText(xo6.M0(z3 ? 2131750279 : 2131750280, null));
        } else if (z2) {
            textView.setText(xo6.M0(2131750277, null));
        } else {
            textView.setText(xo6.M0(2131750278, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        fl2 fl2Var = this.t2;
        fl2Var.a(z5, false);
        if (this.s3 == null) {
            ygb.v(this.a, false).H(j2, new wab(this, (byte) 2));
        } else if (j3 > j || this.w3 != null) {
            e2();
            return;
        }
        if (j3 > j || this.w3 != null) {
            return;
        }
        this.v3 = true;
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        if (TextUtils.isEmpty(str)) {
            TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = fl2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = t1;
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = pq7.v1(this.a).m1(j4);
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = sz0.u(this.K0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new kcb(this, (byte) 0));
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.M3;
        ieb iebVar = this.Z1;
        if (i != i3) {
            if (i == j38.i4) {
                iebVar.setInWallet(this.j3 == null && this.g3 == null && B2(A1()));
                return;
            }
            return;
        }
        if (this.D2 == ((pgb) objArr[1])) {
            ldb ldbVar = iebVar.Q;
            if (ldbVar == null || !ldbVar.m0) {
                G2();
            }
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        xu9 xu9Var = this.X2;
        if (xu9Var != null) {
            xu9Var.b();
            this.X2 = null;
        }
        w51.h(this.c);
        ydb ydbVar = this.M2;
        if (ydbVar != null) {
            ydbVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        ArrayList<TL_stars.StarsAmount> arrayList;
        String A;
        TL_stars.TL_starGiftUnique A1;
        TLRPC.Peer peer;
        if (this.j3 == null) {
            int i = this.a;
            TL_stars.TL_starGiftUnique A12 = A1();
            boolean z = (this.g3 == null && !E1(A1()) && ((A1 = A1()) == null || (peer = A1.host_id) == null || km3.n(peer) != hwc.h(this.a).e())) ? false : true;
            HashMap hashMap = g98.a;
            if (A12 != null && !TextUtils.isEmpty(A12.gift_address) && !TextUtils.isEmpty(A12.owner_address) && !TextUtils.isEmpty(A12.slug) && !z && A12.offer_min_amount > 0 && (((arrayList = A12.resell_amount) == null || arrayList.isEmpty()) && pq7.v1(i).r4.B0.f)) {
                long n = km3.n(A12.owner_id);
                if ((n == 0 || n != hwc.h(i).e()) && (TextUtils.isEmpty(A12.owner_address) || (A = c.F(i).A()) == null || !c.b(A12.owner_address, A))) {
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
        fi7 fi7Var = this.E2;
        if (fi7Var != null) {
            TLRPC.MessageAction messageAction = fi7Var.k.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                return;
            }
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
            j = tL_messageActionStarGift.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift == null) {
                return;
            }
            j = savedStarGift.upgrade_stars;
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
                ydb ydbVar = this.M2;
                ieb iebVar = this.Z1;
                if (ydbVar == null) {
                    ydbVar = new ydb(iebVar);
                    this.M2 = ydbVar;
                }
                ArrayList arrayList = this.s3;
                ieb iebVar2 = ydbVar.a;
                ArrayList arrayList2 = ydbVar.g;
                ArrayList arrayList3 = ydbVar.f;
                ArrayList arrayList4 = ydbVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((wdb) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = ygb.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    wdb wdbVar = new wdb(iebVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (iebVar2.isAttachedToWindow() && wdbVar.c) {
                        wdbVar.d.H();
                    }
                    arrayList4.add(wdbVar);
                }
                ArrayList j4 = ygb.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new vdb((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = ygb.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new xdb((TL_stars.starGiftAttributePattern) obj4));
                }
                iebVar.setPreviewingAttributes(this.s3);
                long j6 = this.R1;
                if (z) {
                    z2 = true;
                    iebVar.i(1, xo6.M0(2131749940, null), xo6.a0(null, null, 2131749941, km3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    iebVar.i(1, xo6.M0(2131749718, null), xo6.M0(2131749719, null), null);
                }
                f81 f81Var = this.e2;
                f81Var.setFilled(z2);
                f81Var.g(null, z2);
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.u3 != null) {
                        for (int i7 = 0; i7 < this.u3.size(); i7++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) this.u3.get(i7);
                            if (starGiftUpgradePrice.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    ArrayList arrayList5 = this.t3;
                    FrameLayout frameLayout = this.k2;
                    if (arrayList5 == null || starGiftUpgradePrice == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.j2.setText(cn.I2(cn.R2("**" + xo6.M0(2131749737, null) + "**", -1, 0, new tab(this, (byte) 4), null), false, cn.M(0.6666667f), cn.M(0.66f)));
                    }
                    F2();
                    pr2[] pr2VarArr = this.x3;
                    if (z) {
                        f81Var.i(djb.c1(xo6.a0(null, null, 2131749945, Long.valueOf(j2)), 1.13f, pr2VarArr), true, true);
                    } else {
                        f81Var.i(djb.c1(xo6.a0(null, null, 2131749744, Long.valueOf(j2)), 1.13f, pr2VarArr), true, true);
                    }
                } else {
                    f81Var.i(xo6.M0(2131751740, null), true, true);
                }
                f81Var.setOnClickListener(new qab(this, (byte) 14));
                View view = this.r2;
                ec[] ecVarArr = this.q2;
                LinearLayout linearLayout = this.s2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    ec ecVar = ecVarArr[0];
                    String M03 = xo6.M0(2131749732, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = xo6.a0(null, null, 2131749944, km3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = xo6.M0(2131749734, null);
                    }
                    ecVar.a(R.drawable.menu_feature_unique, M03, M0);
                    ec ecVar2 = ecVarArr[i];
                    String M04 = xo6.M0(2131749729, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = km3.r(this.a, j6);
                        M02 = xo6.a0(null, null, 2131749943, objArr);
                    } else {
                        M02 = xo6.M0(2131749731, null);
                    }
                    ecVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ecVarArr[b].a(R.drawable.menu_feature_tradable, xo6.M0(2131749726, null), z ? xo6.a0(null, null, 2131749942, km3.r(this.a, j6)) : xo6.M0(2131749728, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ecVarArr[0].a(R.drawable.menu_feature_unique, xo6.M0(2131749732, null), xo6.M0(2131749231, null));
                    ecVarArr[1].a(R.drawable.menu_feature_tradable, xo6.M0(2131749726, null), xo6.M0(2131749229, null));
                    ecVarArr[2].a(R.drawable.menu_wear, xo6.M0(2131749226, null), xo6.M0(2131749227, null));
                }
                cn.g3(new vab(this, j2, b));
            }
        }
    }

    public final boolean f1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || TextUtils.isEmpty(A1.slug)) {
            return false;
        }
        if (this.g3 == null && !H1(A1) && !E1(A1) && (!z98.B(A1) || !F1(this.a, km3.n(A1.owner_id)))) {
            return false;
        }
        ht htVar = pq7.v1(this.a).r4;
        if (htVar.B0.f) {
            return htVar.s.f || htVar.t.f || H1(A1);
        }
        return false;
    }

    public final void f2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A2() || I2() == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        e85 e85Var = new e85();
        e85Var.a = xo6.M0(2131749781, null);
        e85Var.b = true;
        e85Var.e = new gcb(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        g85 g85Var = new g85(context, i, false, km0.a(i).b(), null, e85Var, this.K0);
        g85[] g85VarArr = {g85Var};
        g85Var.show();
    }

    public final boolean g1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        return (!this.g2 || !this.H2 || this.G2 == null || A1 == null || A1.resell_amount == null || z1() != hwc.h(this.a).e() || D1(this.a, A1) || H1(A1)) ? false : true;
    }

    public final void g2(ArrayList arrayList, int i, n18 n18Var) {
        if (i >= arrayList.size()) {
            return;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i);
        st2 st2Var = new st2((i01) this, (Object) arrayList, i, (Object) n18Var, (byte) 8);
        n18 n18Var2 = new n18((Object) this, (Object) tL_starGiftUnique, (Object) n18Var, (byte) 13);
        int i2 = this.a;
        c F = c.F(i2);
        long e = hwc.h(i2).e();
        abb abbVar = new abb((Object) st2Var, (Object) n18Var2, (byte) 5);
        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
        tLMethod_payments_depositStarGift.peer = pq7.v1(i2).m1(e);
        tLMethod_payments_depositStarGift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_payments_depositStarGift, new oc((byte) 0), new vg5(this, abbVar, F, i2, e, tL_starGiftUnique, st2Var, n18Var2));
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = xo6.M0(2131750145, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131750146, null);
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            alertDialog$Builder.j(xo6.M0(2131747367, null), new hcb(this, A1, (byte) 1));
        }
        j19.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void i1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, l31 l31Var, g85 g85Var) {
        TL_wallet.nftItem I2 = I2();
        TL_stars.TL_starGiftUnique A1 = A1();
        if (I2 == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.g3 != null;
        String r1 = r1();
        l31Var.d();
        ubb ubbVar = new ubb(this, j2, l31Var, j, A1, I2, g85Var, z, r1);
        if (stargiftdepositpayload != null) {
            ubbVar.a(stargiftdepositpayload);
            return;
        }
        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
        tLMethod_payments_depositStarGift.peer = pq7.v1(this.a).m1(j);
        tLMethod_payments_depositStarGift.slug = A1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_payments_depositStarGift, new oc(b), new jx0((Object) this, (Object) l31Var, (Object) g85Var, (Object) ubbVar, (byte) 16));
    }

    public final SpannableStringBuilder i2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = km3.q(pq7.v1(this.a).e2(km3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return cn.R2(xo6.a0(null, null, 2131749921, y50.i("@", q)), -1, 0, new obb(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    @Override // i01, vi0
    public d61 j() {
        return new d61(this.m2, this.K0);
    }

    public final void j1(long j, kyc kycVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift t1 = t1();
        if (t1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                fi7 fi7Var = this.E2;
                if (fi7Var == null || (message = fi7Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = km3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.R1;
            }
            long j3 = n;
            if (j2 <= 0) {
                TLMethod_payments_transferStarGift tLMethod_payments_transferStarGift = new TLMethod_payments_transferStarGift();
                tLMethod_payments_transferStarGift.stargift = t1;
                tLMethod_payments_transferStarGift.to_id = pq7.v1(this.a).m1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_transferStarGift, new b37(this, kycVar, j, j3, (byte) 2));
                return;
            }
            ygb v = ygb.v(this.a, false);
            if (!v.e) {
                v.o(new ti9((Object) this, (Object) v, j, (Object) kycVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = t1;
            tL_inputInvoiceStarGiftTransfer.to_id = pq7.v1(this.a).m1(j);
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = sz0.u(this.K0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new om5(this, tL_inputInvoiceStarGiftTransfer, j, j3, kycVar));
        }
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return i2(starGift.released_by);
    }

    @Override // i01
    public final void k0() {
        ws5 ws5Var = this.C3;
        if (ws5Var != null) {
            ws5Var.f(true);
            this.C3 = null;
        }
    }

    public final void k1() {
        TL_stars.InputSavedStarGift t1;
        long j;
        f81 f81Var = this.e2;
        if (f81Var.U || (t1 = t1()) == null) {
            return;
        }
        fi7 fi7Var = this.E2;
        String str = null;
        long j2 = 0;
        if (fi7Var != null) {
            TLRPC.MessageAction messageAction = fi7Var.k.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                return;
            }
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
            j = tL_messageActionStarGift.upgrade_stars;
            if (j <= 0) {
                str = tL_messageActionStarGift.prepaid_upgrade_hash;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift == null) {
                return;
            }
            j = savedStarGift.upgrade_stars;
            if (j <= 0) {
                str = savedStarGift.prepaid_upgrade_hash;
            }
        }
        if (j > 0 || this.w3 != null) {
            f81Var.setLoading(true);
            fl2 fl2Var = this.t2;
            if (j > 0) {
                TLMethod_payments_upgradeStarGift tLMethod_payments_upgradeStarGift = new TLMethod_payments_upgradeStarGift();
                tLMethod_payments_upgradeStarGift.keep_original_details = fl2Var.a.q;
                tLMethod_payments_upgradeStarGift.stargift = t1;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_upgradeStarGift, new f4b(this, t1, (byte) 4));
                return;
            }
            int i = 0;
            ygb v = ygb.v(this.a, false);
            if (!v.e) {
                v.o(new abb((Object) this, (Object) v, (byte) 3));
                return;
            }
            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
            tLMethod_payments_sendStarsForm.form_id = this.w3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = fl2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = t1;
                tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = pq7.v1(this.a).m1(this.R1);
                tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = this.w3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new bw0((Object) this, (Object) str, (Object) t1, j2, (byte) 6));
        }
    }

    @Override // i01
    public final void l0() {
        super.l0();
        try {
            H(l8c.b5);
            ieb iebVar = this.Z1;
            if (iebVar != null) {
                iebVar.l();
            }
            pr2 pr2Var = this.e3;
            if (pr2Var != null) {
                Drawable drawable = pr2Var.c;
                if (drawable instanceof jeb) {
                    ((jeb) drawable).d.setColor(l8c.u0(l8c.xi, this.K0));
                    f81 f81Var = this.e2;
                    if (f81Var != null) {
                        f81Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:323:0x0360, code lost:
    
        if (G1(r53.a, km3.n(r3)) != false) goto L159;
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
        r2 = xo6.a0(null, null, 2131750044, r35);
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
    
        r2 = xo6.a0(null, null, 2131750022, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x03e4, code lost:
    
        if (r23 == false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x03e6, code lost:
    
        r2 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x03eb, code lost:
    
        r2 = xo6.K(r2, (int) r10, ',', r35);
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
    
        r2 = xo6.H(',', r2, (int) r10);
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
    /* JADX WARN: Type inference failed for: r14v5, types: [b81[], pr2[], q3c[]] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l2(fi7 fi7Var, qgb qgbVar) {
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
        r3c r3cVar;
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
        ydb ydbVar;
        boolean z14;
        String str5;
        String str6;
        boolean z15;
        float f;
        String M05;
        vj6 vj6Var;
        int i7;
        int i8;
        TLObject e2;
        boolean z16;
        boolean z17;
        ydb ydbVar2;
        TL_stars.InputSavedStarGift t1;
        if (fi7Var == null || fi7Var.k == null) {
            return;
        }
        boolean z18 = false;
        this.B2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities3 = null;
        this.C2 = null;
        this.E2 = fi7Var;
        this.D2 = qgbVar;
        this.Y1.set(fi7Var);
        long e = hwc.h(this.a).e();
        boolean z19 = fi7.E0(fi7Var.k) == e;
        TLRPC.MessageAction messageAction = fi7Var.k.action;
        boolean z20 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        ieb iebVar = this.Z1;
        f81 f81Var = this.e2;
        if (!z20) {
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return;
            }
            if (!(((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift instanceof TL_stars.TL_starGift)) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique) {
                    if (tL_messageActionStarGiftUnique.name_hidden) {
                        e2 = null;
                    } else {
                        pq7 v1 = pq7.v1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        e2 = v1.e2(peer4 != null ? km3.n(peer4) : fi7Var.d1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z21 = tL_messageActionStarGiftUnique.refunded;
                    o2(tL_starGiftUnique, z21, e2, tL_messageActionStarGiftUnique.message);
                    z12 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift4 = tL_messageActionStarGiftUnique.gift;
                    boolean z22 = (tL_messageActionStarGiftUnique.upgrade ^ true) == fi7Var.a4();
                    if (fi7.E0(fi7Var.k) == e) {
                        z22 = false;
                    }
                    if (!this.K2 && !this.L2 && this.E2 != null && (t1 = t1()) != null) {
                        this.K2 = true;
                        ygb.v(this.a, false).J(t1, new wab(this, b));
                    }
                    if (this.N2 || (ydbVar2 = this.M2) == null || !ydbVar2.o || (r5 = ydbVar2.l) == null) {
                        z16 = z22;
                        z17 = z21;
                    } else {
                        z16 = z22;
                        if (starGift4 != null) {
                            z17 = z21;
                        } else {
                            z17 = z21;
                        }
                        ydbVar2.a();
                        this.M2 = null;
                        iebVar.b.setAlpha(1.0f);
                        iebVar.c.setAlpha(0.0f);
                    }
                    z3 = false;
                    peer3 = null;
                    z14 = z19;
                    starGift2 = starGift4;
                    z13 = z16;
                    z11 = z17;
                    z9 = true;
                    str3 = null;
                    if (this.p3) {
                        f81Var.setFilled(z9);
                        f81Var.i(xo6.M0(2131749661, str3), false, z9);
                        f81Var.setOnClickListener(new qab(this, (byte) 22));
                    }
                    if (starGift2 != null) {
                        str5 = null;
                        str6 = null;
                    } else {
                        str5 = starGift2.owner_address;
                        str6 = starGift2.gift_address;
                    }
                    z15 = starGift2 == null && starGift2.host_id != null;
                    vj6 vj6Var2 = this.b2;
                    if (z11) {
                        f = 0.66f;
                        if (z15 && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                            vj6Var2.setVisibility(0);
                            vj6Var2.setText(cn.I2(cn.R2(xo6.M0(2131750060, null), -1, 0, new obb(this, str6, (byte) 2), null), true, cn.M(2.6666667f), cn.M(0.66f)));
                            n9c.X(vj6Var2, l8c.k5, this.K0);
                        } else if (TextUtils.isEmpty(str5) && TextUtils.isEmpty(str6) && z18 && !z14) {
                            vj6Var2.setVisibility(0);
                            if (z13) {
                                M05 = xo6.a0(null, null, (tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) ? 2131749966 : 2131749965, km3.s(fi7.E0(fi7Var.k)));
                            } else {
                                M05 = xo6.M0((tL_textWithEntities3 == null || TextUtils.isEmpty(tL_textWithEntities3.text)) ? 2131750059 : 2131750058, null);
                            }
                            vj6Var2.setText(M05);
                            n9c.X(vj6Var2, l8c.k5, this.K0);
                        } else {
                            vj6Var2.setVisibility(8);
                        }
                    } else {
                        f = 0.66f;
                        vj6Var2.setVisibility(0);
                        vj6Var2.setText(xo6.M0(2131749923, null));
                        n9c.X(vj6Var2, l8c.k7, this.K0);
                    }
                    vj6Var = this.d2;
                    if (z15 && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                        vj6Var.setVisibility(0);
                        vj6Var.setText(cn.I2(cn.R2(xo6.M0(2131750060, null), -1, 0, new obb(this, str6, (byte) 3), null), true, cn.M(2.6666667f), cn.M(f)));
                    } else if (z3 && !z11 && starGift2 != null && F1(this.a, p1()) && peer3 == null) {
                        vj6Var.setVisibility(0);
                        byte b2 = 13;
                        if (p1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z12) {
                                i7 = 0;
                                i8 = 2131749933;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i7 = 0;
                                spannableStringBuilder.setSpan(new pr2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i8 = 2131749936;
                            }
                            spannableStringBuilder.append((CharSequence) cn.R2(xo6.M0(i8, null), -1, i7, new tab(this, b2), null));
                            vj6Var.setText(cn.I2(spannableStringBuilder, true, cn.M(2.6666667f), cn.M(f)));
                        } else {
                            vj6Var.setText(cn.I2(cn.R2(xo6.M0(z12 ? 2131750132 : 2131750133, null), -1, 0, new tab(this, b2), null), true, cn.M(2.6666667f), cn.M(f)));
                        }
                    } else {
                        vj6Var.setVisibility(8);
                    }
                    if (this.f3) {
                        D2(0, false, null);
                        this.l1.m0(1);
                        this.f3 = false;
                    }
                    this.n1.setTitle(this.U2);
                    G2();
                }
                return;
            }
        }
        byte b3 = 2;
        if (!this.N2 && (ydbVar = this.M2) != null && ydbVar.o && ydbVar.l != null) {
            ydbVar.a();
            this.M2 = null;
            iebVar.b.setVisibility(0);
            iebVar.c.setVisibility(4);
        }
        boolean a4 = z19 ? false : fi7Var.a4();
        TLRPC.Message message = fi7Var.k;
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
        long j5 = this.R1;
        String s = km3.s(j5);
        boolean z30 = z19;
        boolean z31 = z6;
        boolean v = uwc.v(pq7.v1(this.a).a2(Long.valueOf(j5)));
        boolean z32 = peer != null && km3.n(peer) < 0;
        boolean I1 = I1(this.a, A1());
        u1();
        iebVar.f(starGift, false, false, I1);
        iebVar.setShowOptions(d1());
        if (z30) {
            if (i == 0 || starGift.title == null) {
                z7 = a4;
                tL_textWithEntities2 = tL_textWithEntities;
                str4 = null;
                M04 = xo6.M0(2131749807, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = a4;
                sb.append(starGift.title);
                sb.append(" #");
                tL_textWithEntities2 = tL_textWithEntities;
                M04 = yz6.k(i, ',', sb);
                str4 = null;
            }
            this.U2 = M04;
            CharSequence charSequence4 = str4;
            if (!z) {
                if (z4) {
                    charSequence4 = cn.W2(xo6.M0(2131749864, str4));
                } else if (j > 0) {
                    charSequence4 = cn.W2(xo6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = cn.W2(xo6.M0(2131749871, null));
                }
            }
            iebVar.i(0, M04, charSequence4, j2(starGift));
        } else {
            z7 = a4;
            tL_textWithEntities2 = tL_textWithEntities;
            if (!z32 || this.B2) {
                if ((z7 || z4) && j2 > 0) {
                    String str7 = null;
                    String M06 = xo6.M0(z7 ? 2131749804 : 2131749808, null);
                    this.U2 = M06;
                    if (z) {
                        starGift2 = starGift;
                    } else if (z7) {
                        starGift2 = starGift;
                        i2 = 0;
                        str7 = xo6.a0(null, null, 2131750028, s);
                        iebVar.i(i2, M06, str7, j2(starGift2));
                    } else {
                        starGift2 = starGift;
                        str7 = xo6.M0(2131750027, null);
                    }
                    i2 = 0;
                    iebVar.i(i2, M06, str7, j2(starGift2));
                } else {
                    starGift2 = starGift;
                    if (i == 0 || starGift2.title == null) {
                        M0 = xo6.M0(z7 ? 2131749804 : 2131749808, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift2.title);
                        sb2.append(" #");
                        M0 = yz6.k(i, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z) {
                        concat = null;
                        i3 = 0;
                    } else {
                        if (!v && t1() != null) {
                            fi7 fi7Var2 = this.E2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (fi7Var2 != null) {
                                TLRPC.MessageAction messageAction3 = fi7Var2.k.action;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z33 = tL_messageActionStarGift2.peer != null;
                                    fi7Var2.a4();
                                    fi7.E0(this.E2.k);
                                    hwc.h(this.a).e();
                                    boolean z34 = z33;
                                    int g = ((int) pq7.v1(this.a).r4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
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
                                TL_stars.SavedStarGift savedStarGift = this.C2;
                                if (savedStarGift != null) {
                                    int g2 = ((int) pq7.v1(this.a).r4.K3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                                    if (G1(this.a, j5)) {
                                        int i10 = this.C2.flags;
                                        if (((j5 < 0 ? 2048 : 8) & i10) != 0) {
                                            if ((i10 & 16) != 0) {
                                                if ((i10 & 2) != 0) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            SpannableStringBuilder W2 = cn.W2(M02);
                            if (v && b1()) {
                                z8 = true;
                                charSequence = cn.H2(cn.T2(xo6.M0(2131749989, str2).replace(' ', (char) 160), new tab(this, (byte) 10)), true);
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
                            M02 = xo6.a0(null, null, (!z4 || j2 <= 0) ? 2131750045 : 2131750044, s);
                        } else {
                            str2 = null;
                            M02 = xo6.M0(!z31 ? z32 ? 2131750052 : 2131750057 : z32 ? 2131750051 : 2131750056, null);
                        }
                        SpannableStringBuilder W22 = cn.W2(M02);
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
                    iebVar.i(i3, M0, concat, j2(starGift2));
                }
                r3cVar = this.c2;
                r3cVar.removeAllViews();
                long n = peer2 == null ? km3.n(peer2) : z7 ? e : j5;
                if (peer == null) {
                    j5 = km3.n(peer);
                } else if (!z7) {
                    j5 = e;
                }
                TLRPC.User a2 = pq7.v1(this.a).a2(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = km3.n(peer3);
                    this.c2.n(xo6.M0(2131749803, null), this.a, n2, new vab(this, n2, (byte) 5), null, z32 ? null : new vab(this, n2, (byte) 6));
                    j3 = j;
                } else {
                    if (n != e || z5 || z32) {
                        j3 = j;
                        this.c2.n(xo6.M0(2131750072, null), this.a, n, new vab(this, n, (byte) 7), (n == e || n == 2666000 || uwc.z(a2) || v || z32) ? null : xo6.M0(2131750163, null), z32 ? null : new vab(this, n, (byte) 8));
                    } else {
                        j3 = j;
                    }
                    if (j5 != e || z32) {
                        this.c2.n(xo6.M0(2131749803, null), this.a, j5, new vab(this, j5, (byte) 9), null, z32 ? null : new vab(this, j5, (byte) 10));
                    }
                }
                r3cVar.h(i9, xo6.M0(2131744410, null));
                if (starGift2.stars > 0) {
                    String M07 = xo6.M0(2131749714, null);
                    String concat2 = "⭐️ ".concat(xo6.E(starGift2.stars + j2, ','));
                    if (!b1() || z) {
                        r14 = 0;
                        charSequence3 = "";
                    } else {
                        r14 = 0;
                        charSequence3 = c81.b(xo6.H(',', "Gift2ButtonSell", (int) j3), new tab(this, (byte) 14), this.K0, null);
                    }
                    r3cVar.g(M07, djb.j1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r14), r14, r14);
                }
                if (starGift2.limited && !z) {
                    djb.K0(r3cVar, this.a, starGift2, this.K0);
                }
                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text) && !z) {
                    r3cVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
                }
                if (z7 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    pr2 pr2Var = this.e3;
                    if (pr2Var == null) {
                        i6 = 0;
                        pr2Var = new pr2(0, new jeb(f81Var, l8c.u0(l8c.xi, this.K0)));
                        this.e3 = pr2Var;
                    } else {
                        i6 = 0;
                    }
                    spannableStringBuilder2.setSpan(pr2Var, i6, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M03 = xo6.M0(2131749742, null);
                    } else {
                        charSequence2 = null;
                        M03 = xo6.M0(2131749741, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M03);
                    f81Var.setFilled(true);
                    f81Var.i(spannableStringBuilder2, !this.f3, true);
                    f81Var.g(charSequence2, !this.f3);
                    f81Var.setOnClickListener(new qab(this, (byte) 23));
                } else {
                    if (this.o2 || this.T1 == null || this.D2 == null || v1() < 0 || this.D2.b(v1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str3 = null;
                            z9 = true;
                            f81Var.setFilled(true);
                            f81Var.i(xo6.M0(2131747393, null), !this.f3, true);
                            f81Var.g(null, !this.f3);
                            f81Var.setOnClickListener(new qab(this, (byte) 20));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            pr2 pr2Var2 = this.e3;
                            if (pr2Var2 == null) {
                                i5 = 0;
                                pr2Var2 = new pr2(0, new jeb(f81Var, l8c.u0(l8c.xi, this.K0)));
                                this.e3 = pr2Var2;
                            } else {
                                i5 = 0;
                            }
                            z9 = true;
                            spannableStringBuilder3.setSpan(pr2Var2, i5, 1, 33);
                            str3 = null;
                            spannableStringBuilder3.append((CharSequence) xo6.M0(2131750070, null));
                            f81Var.setFilled(true);
                            f81Var.i(spannableStringBuilder3, !this.f3, true);
                            f81Var.g(null, !this.f3);
                            f81Var.setOnClickListener(new qab(this, (byte) 19));
                        }
                        tL_textWithEntities3 = tL_textWithEntities2;
                        z18 = z2;
                        z11 = z;
                        z12 = z31;
                        z13 = z7;
                        z14 = z30;
                        if (this.p3) {
                        }
                        if (starGift2 != null) {
                        }
                        if (starGift2 == null) {
                        }
                        vj6 vj6Var22 = this.b2;
                        if (z11) {
                        }
                        vj6Var = this.d2;
                        if (z15) {
                        }
                        if (z3) {
                        }
                        vj6Var.setVisibility(8);
                        if (this.f3) {
                        }
                        this.n1.setTitle(this.U2);
                        G2();
                    }
                    f81Var.setFilled(false);
                    int b4 = this.D2.b(v1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) xo6.M0(2131749722, null));
                    Object obj = this.D2.get(b4);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                        z10 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z10 = true;
                        spannableStringBuilder4.setSpan(new co(document, f81Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    f81Var.i(spannableStringBuilder4, this.f3 ^ z10, z10);
                    f81Var.g(null, this.f3 ^ z10);
                    f81Var.setOnClickListener(new sab(this, b4, b3));
                }
                str3 = null;
                z9 = true;
                tL_textWithEntities3 = tL_textWithEntities2;
                z18 = z2;
                z11 = z;
                z12 = z31;
                z13 = z7;
                z14 = z30;
                if (this.p3) {
                }
                if (starGift2 != null) {
                }
                if (starGift2 == null) {
                }
                vj6 vj6Var222 = this.b2;
                if (z11) {
                }
                vj6Var = this.d2;
                if (z15) {
                }
                if (z3) {
                }
                vj6Var.setVisibility(8);
                if (this.f3) {
                }
                this.n1.setTitle(this.U2);
                G2();
            }
            iebVar.i(0, xo6.M0(2131749809, null), null, j2(starGift));
        }
        starGift2 = starGift;
        r3cVar = this.c2;
        r3cVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User a22 = pq7.v1(this.a).a2(Long.valueOf(n));
        if (peer3 == null) {
        }
        r3cVar.h(i9, xo6.M0(2131744410, null));
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            djb.K0(r3cVar, this.a, starGift2, this.K0);
        }
        if (tL_textWithEntities2 != null) {
            r3cVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
        }
        if (z7) {
        }
        if (this.o2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str3 = null;
        z9 = true;
        f81Var.setFilled(true);
        f81Var.i(xo6.M0(2131747393, null), !this.f3, true);
        f81Var.g(null, !this.f3);
        f81Var.setOnClickListener(new qab(this, (byte) 20));
        tL_textWithEntities3 = tL_textWithEntities2;
        z18 = z2;
        z11 = z;
        z12 = z31;
        z13 = z7;
        z14 = z30;
        if (this.p3) {
        }
        if (starGift2 != null) {
        }
        if (starGift2 == null) {
        }
        vj6 vj6Var2222 = this.b2;
        if (z11) {
        }
        vj6Var = this.d2;
        if (z15) {
        }
        if (z3) {
        }
        vj6Var.setVisibility(8);
        if (this.f3) {
        }
        this.n1.setTitle(this.U2);
        G2();
    }

    public final void m2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, qgb qgbVar) {
        float f;
        ydb ydbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.F2 = str;
        this.G2 = tL_starGiftUnique;
        this.D2 = qgbVar;
        byte b = 1;
        byte b2 = 0;
        this.H2 = (this.j3 != null || tL_starGiftUnique.resell_amount == null || F1(this.a, km3.n(tL_starGiftUnique.owner_id)) || D1(this.a, tL_starGiftUnique) || H1(tL_starGiftUnique)) ? false : true;
        if (!this.N2 && (ydbVar = this.M2) != null && ydbVar.o && (tL_starGiftUnique2 = ydbVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            ydbVar.a();
            this.M2 = null;
            ieb iebVar = this.Z1;
            iebVar.b.setAlpha(1.0f);
            iebVar.c.setAlpha(0.0f);
        }
        this.Y1.b(this.a, this.C2);
        o2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.j3;
        vj6 vj6Var = this.b2;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            vj6Var.setVisibility(8);
        } else {
            f = 0.66f;
            vj6Var.setText(cn.I2(cn.R2(xo6.M0(2131750060, null), -1, 0, new obb(this, str3, b2), null), true, cn.M(2.6666667f), cn.M(0.66f)));
            vj6Var.setVisibility(0);
            n9c.X(vj6Var, l8c.k5, this.K0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        vj6 vj6Var2 = this.d2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            vj6Var2.setVisibility(8);
        } else {
            vj6Var2.setText(cn.I2(cn.R2(xo6.M0(2131750060, null), -1, 0, new obb(this, str3, b), null), true, cn.M(2.6666667f), cn.M(f)));
            vj6Var2.setVisibility(0);
        }
        H2();
        if (this.H2) {
            p2(tL_starGiftUnique);
            this.e2.setOnClickListener(new qab(this, (byte) 18));
        }
        boolean g1 = g1();
        f81 f81Var = this.f2;
        if ((f81Var.getVisibility() == 0) != g1) {
            f81Var.setVisibility(g1 ? 0 : 8);
            tcb tcbVar = this.a2;
            tcbVar.setPadding(tcbVar.getPaddingLeft(), tcbVar.getPaddingTop(), tcbVar.getPaddingRight(), cn.M(g1 ? 124.0f : 68.0f));
        }
        if (this.f3) {
            D2(0, false, null);
            this.l1.m0(1);
            this.f3 = false;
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
    /* JADX WARN: Type inference failed for: r13v28, types: [b81[], pr2[], q3c[]] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, r3c] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [i01, k11, meb] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, f81] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n2(TL_stars.SavedStarGift savedStarGift, qgb qgbVar) {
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
        ydb ydbVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.R1;
        this.B2 = F1(i6, j2);
        this.C2 = savedStarGift;
        this.D2 = qgbVar;
        this.E2 = null;
        boolean z6 = this.N2;
        ieb iebVar = this.Z1;
        if (!z6 && (ydbVar = this.M2) != null && ydbVar.o && ydbVar.l != null) {
            ydbVar.a();
            this.M2 = null;
            iebVar.b.setVisibility(0);
            iebVar.c.setVisibility(4);
        }
        this.Y1.b(this.a, savedStarGift);
        String s = km3.s(j2);
        long n = km3.n(savedStarGift.from_id);
        boolean v = uwc.v(pq7.v1(this.a).a2(Long.valueOf(n)));
        int g = ((int) pq7.v1(this.a).r4.K3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = hwc.h(this.a).e();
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
            o2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? pq7.v1(this.a).e2(km3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.B2 && e == n && i7 >= 0;
            boolean I1 = I1(this.a, A1());
            u1();
            iebVar.f(starGift5, false, false, I1);
            iebVar.setShowOptions(d1());
            ?? r2 = this.c2;
            r2.removeAllViews();
            ?? r34 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = xo6.M0(2131749807, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = yz6.k(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.U2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = cn.W2(xo6.M0(2131749864, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? cn.W2(xo6.H(',', "Gift2SelfInfoConvert", (int) j3)) : cn.W2(xo6.M0(2131749871, null));
                    }
                }
                iebVar.i(0, M03, charSequence3, j2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.B2) {
                    boolean z10 = this.B2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = xo6.M0(z10 ? 2131749808 : 2131749809, null);
                            this.U2 = M04;
                            iebVar.i(0, M04, z8 ? null : this.B2 ? xo6.M0(2131750027, null) : null, j2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.c2.n(xo6.M0(2131750072, null), this.a, n, new vab(this, n, (byte) 11), (n != j || n == 2666000 || v || uwc.z(pq7.v1(this.a).a2(Long.valueOf(n))) || z7) ? null : xo6.M0(2131750163, null), new vab(this, n, (byte) 12));
                            }
                            r2.g(xo6.M0(2131744410, null), xo6.a0(null, null, 2131742126, xo6.D0().r0().format(new Date(savedStarGift.date * 1000)), xo6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = xo6.M0(2131749714, null);
                            String concat = "⭐️ ".concat(xo6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (b1() || z8) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = c81.b(xo6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new tab(this, (byte) 14), this.K0, null);
                            }
                            r2.g(M05, djb.j1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                djb.K0(r2, this.a, starGift2, this.K0);
                            }
                            tL_textWithEntities = savedStarGift.message;
                            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !z8) {
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = savedStarGift.message;
                                r2.c(tL_textWithEntities3.text, tL_textWithEntities3.entities);
                            }
                            z2 = this.B2;
                            r7 = this.e2;
                            if (!z2 && savedStarGift.can_upgrade) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                                pr2 pr2Var = this.e3;
                                if (pr2Var == null) {
                                    i5 = 0;
                                    pr2Var = new pr2(0, new jeb(r7, l8c.u0(l8c.xi, this.K0)));
                                    this.e3 = pr2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(pr2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = xo6.M0(2131749742, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = xo6.M0(2131749741, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.f3, true);
                                r7.g(charSequence2, !this.f3);
                                r7.setOnClickListener(new ecb(this, (byte) 5));
                            } else if (!this.o2 && z2 && this.T1 != null && this.D2 != null && v1() >= 0 && this.D2.b(v1()) >= 0) {
                                r7.setFilled(false);
                                int b = this.D2.b(v1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) xo6.M0(2131749722, null));
                                Object obj = this.D2.get(b);
                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new co(document, r7.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r7.i(spannableStringBuilder3, this.f3 ^ z3, z3);
                                r7.g(null, this.f3 ^ z3);
                                r7.setOnClickListener(new sab(this, b, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(xo6.M0(2131747393, null), !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new ecb(this, (byte) 7));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                pr2 pr2Var2 = this.e3;
                                if (pr2Var2 == null) {
                                    i4 = 0;
                                    pr2Var2 = new pr2(0, new jeb(r7, l8c.u0(l8c.xi, this.K0)));
                                    this.e3 = pr2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(pr2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) xo6.M0(2131750070, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new ecb(this, (byte) 6));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = xo6.M0(z10 ? 2131749808 : 2131749809, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = yz6.k(savedStarGift.gift_num, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z8 || !this.B2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && b1()) {
                            if (this.B2) {
                                a0 = xo6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = xo6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.B2) {
                            if (savedStarGift.unsaved) {
                                i3 = z7 ? 2131750052 : 2131750057;
                                str = null;
                            } else {
                                str = null;
                                i3 = z7 ? 2131750051 : 2131750056;
                            }
                            a0 = xo6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = xo6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750045 : 2131750044, s);
                        }
                        SpannableStringBuilder W2 = cn.W2(a0);
                        if (v || !b1()) {
                            z = true;
                            spannableStringBuilder = r34;
                        } else {
                            z = true;
                            spannableStringBuilder = cn.H2(cn.T2(xo6.M0(2131749989, str).replace(' ', (char) 160), new fcb(this, (byte) 4)), true);
                        }
                        boolean z11 = z;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = W2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[2] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    iebVar.i(i2, M0, charSequence, j2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.c2.n(xo6.M0(2131750072, null), this.a, n, new vab(this, n, (byte) 11), (n != j || n == 2666000 || v || uwc.z(pq7.v1(this.a).a2(Long.valueOf(n))) || z7) ? null : xo6.M0(2131750163, null), new vab(this, n, (byte) 12));
                    r2.g(xo6.M0(2131744410, null), xo6.a0(null, null, 2131742126, xo6.D0().r0().format(new Date(savedStarGift.date * 1000)), xo6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = xo6.M0(2131749714, null);
                    String concat2 = "⭐️ ".concat(xo6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (b1()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, djb.j1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        djb.K0(r2, this.a, starGift2, this.K0);
                    }
                    tL_textWithEntities = savedStarGift.message;
                    if (tL_textWithEntities != null) {
                        TLRPC.TL_textWithEntities tL_textWithEntities32 = savedStarGift.message;
                        r2.c(tL_textWithEntities32.text, tL_textWithEntities32.entities);
                    }
                    z2 = this.B2;
                    r7 = this.e2;
                    if (!z2) {
                    }
                    if (!this.o2) {
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGift) {
                    }
                    r7.setFilled(true);
                    r7.i(xo6.M0(2131747393, null), !this.f3, true);
                    r7.g(null, !this.f3);
                    r7.setOnClickListener(new ecb(this, (byte) 7));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = xo6.M0(2131749809, null);
                    this.U2 = M06;
                    iebVar.i(0, M06, null, i2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.c2.n(xo6.M0(2131750072, null), this.a, n, new vab(this, n, (byte) 11), (n != j || n == 2666000 || v || uwc.z(pq7.v1(this.a).a2(Long.valueOf(n))) || z7) ? null : xo6.M0(2131750163, null), new vab(this, n, (byte) 12));
            r2.g(xo6.M0(2131744410, null), xo6.a0(null, null, 2131742126, xo6.D0().r0().format(new Date(savedStarGift.date * 1000)), xo6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = xo6.M0(2131749714, null);
            String concat22 = "⭐️ ".concat(xo6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (b1()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, djb.j1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
            starGift2 = savedStarGift.gift;
            if (starGift2.limited) {
            }
            tL_textWithEntities = savedStarGift.message;
            if (tL_textWithEntities != null) {
            }
            z2 = this.B2;
            r7 = this.e2;
            if (!z2) {
            }
            if (!this.o2) {
            }
            if (savedStarGift.gift instanceof TL_stars.TL_starGift) {
            }
            r7.setFilled(true);
            r7.i(xo6.M0(2131747393, null), !this.f3, true);
            r7.g(null, !this.f3);
            r7.setOnClickListener(new ecb(this, (byte) 7));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b2 = 8;
        vj6 vj6Var = this.b2;
        if (z12) {
            vj6Var.setVisibility(0);
            vj6Var.setText(xo6.M0(2131749923, null));
            n9c.X(vj6Var, l8c.k7, this.K0);
            f = 0.66f;
            f2 = 2.6666667f;
        } else if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            f2 = 2.6666667f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.B2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                vj6Var.setVisibility(0);
                vj6Var.setText(xo6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750059 : 2131750058, null));
                n9c.X(vj6Var, l8c.k5, this.K0);
            } else {
                vj6Var.setVisibility(8);
            }
        } else {
            f = 0.66f;
            f2 = 2.6666667f;
            vj6Var.setText(cn.I2(cn.R2(xo6.M0(2131750060, null), -1, 0, new obb(this, str3, (byte) 7), null), true, cn.M(2.6666667f), cn.M(0.66f)));
            vj6Var.setVisibility(0);
            n9c.X(vj6Var, l8c.k5, this.K0);
        }
        vj6 vj6Var2 = this.d2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r14 = 0;
            vj6Var2.setText(cn.I2(cn.R2(xo6.M0(2131750060, null), -1, 0, new obb(this, str3, b2), null), true, cn.M(f2), cn.M(f)));
            vj6Var2.setVisibility(0);
        } else if (this.B2 && F1(this.a, j2)) {
            byte b3 = 13;
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new pr2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) cn.R2(xo6.M0(!savedStarGift.unsaved ? 2131749933 : 2131749936, null), -1, 0, new tab(this, b3), null));
                vj6Var2.setText(cn.I2(spannableStringBuilder5, true, cn.M(f2), cn.M(f)));
                z5 = false;
            } else {
                z5 = false;
                vj6Var2.setText(cn.I2(cn.R2(xo6.M0(!savedStarGift.unsaved ? 2131750132 : 2131750133, null), -1, 0, new tab(this, b3), null), true, cn.M(f2), cn.M(f)));
            }
            vj6Var2.setVisibility(z5 ? 1 : 0);
            r14 = z5;
        } else {
            r14 = 0;
            vj6Var2.setVisibility(8);
        }
        if (this.f3) {
            D2(r14, r14, null);
            this.l1.m0(1);
            this.f3 = r14;
        }
        this.n1.setTitle(this.U2);
        G2();
    }

    public final int o1() {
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

    /* JADX WARN: Code restructure failed: missing block: B:318:0x0bc3, code lost:
    
        if (r4.owner_id != null) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x06c1, code lost:
    
        if (((org.telegram.tgnet.TLRPC.TL_messageActionStarGiftUnique) r7).drop_original_details_stars >= 0) goto L229;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0b20  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0cb5  */
    /* JADX WARN: Removed duplicated region for block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0b2f  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0b4d  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0b12  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0254 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03ac  */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [b81[], java.lang.String, q3c[]] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32, types: [b81[], java.lang.String, q3c[]] */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v77 */
    /* JADX WARN: Type inference failed for: r13v79 */
    /* JADX WARN: Type inference failed for: r13v81 */
    /* JADX WARN: Type inference failed for: r13v82 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [b81[], java.lang.String, q3c[]] */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r14v44 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z, TLObject tLObject, TLRPC.TL_textWithEntities tL_textWithEntities) {
        int i;
        SpannableStringBuilder spannableStringBuilder;
        int length;
        ieb iebVar;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        final byte b;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        r3c r3cVar;
        byte b2;
        byte b3;
        ?? r14;
        ?? r13;
        r3c r3cVar2;
        String str;
        TL_stars.starGiftAttributeOriginalDetails stargiftattributeoriginaldetails;
        float f;
        ieb iebVar2;
        Class cls;
        Class cls2;
        Class<TL_stars.starGiftAttributeBackdrop> cls3;
        ydb ydbVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        ydb ydbVar2;
        boolean z3;
        ?? r11;
        int i2;
        ?? r132;
        int i3;
        SpannableString spannableString;
        Spannable spannable2;
        CharSequence V;
        CharSequence V2;
        TLRPC.Message message;
        String str2;
        fi7 fi7Var;
        r3c r3cVar3;
        r3c r3cVar4;
        final byte b4;
        int i4;
        TL_wallet.nftItem nftitem;
        String str3;
        TL_wallet.nftItem nftitem2;
        String str4;
        lgd lgdVar;
        ydb ydbVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = km3.n(tL_starGiftUnique.owner_id);
        long n2 = km3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.U2 = yz6.k(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.N2;
        ieb iebVar3 = this.Z1;
        if (!z4 && (ydbVar3 = this.M2) != null && ydbVar3.o && (tL_starGiftUnique3 = ydbVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            ydbVar3.a();
            this.M2 = null;
            iebVar3.b.setAlpha(1.0f);
            iebVar3.c.setAlpha(0.0f);
        } else if (z4 && this.M2 == null) {
            this.M2 = new ydb(iebVar3);
        }
        byte b5 = 0;
        boolean z5 = this.j3 == null;
        iebVar3.setInWallet(z5 && this.g3 == null && B2(tL_starGiftUnique));
        TextPaint textPaint = iebVar3.K;
        boolean z6 = z5 && G1(this.a, n);
        boolean z7 = z5 && G1(this.a, n2);
        boolean I1 = I1(this.a, A1());
        u1();
        iebVar3.f(tL_starGiftUnique, z6, z7, I1);
        iebVar3.setShowOptions(false);
        byte b6 = 11;
        byte b7 = 9;
        byte b8 = 8;
        byte b9 = 6;
        if (this.g3 != null) {
            if (this.i3 != null) {
                iebVar3.j(new qab(this, b5), this.h3 == null ? null : new qab(this, b9), new qab(this, b8), true);
                sdd sddVar = this.i3;
                mgd mgdVar = sddVar.b.s0;
                iebVar3.setWalletCard((mgdVar == null || (nftitem2 = sddVar.a) == null || (str4 = nftitem2.address) == null || (lgdVar = (lgd) mgdVar.f.get(str4)) == null || !lgdVar.b()) ? false : true);
            } else {
                iebVar3.j(new qab(this, b7), this.h3 == null ? null : new qab(this, (byte) 10), new qab(this, b6), tL_starGiftUnique.host_id != null);
            }
            rdd rddVar = this.h3;
            if (rddVar != null) {
                i4 = ((e) rddVar.c).currentAccount;
                boolean G = mgd.G(i4, rddVar.a.slug);
                rdd rddVar2 = this.h3;
                mgd mgdVar2 = rddVar2.c.s0;
                boolean z8 = (mgdVar2 == null || (nftitem = rddVar2.b) == null || (str3 = nftitem.address) == null || !str3.equals(mgdVar2.T0)) ? false : true;
                bg9 bg9Var = iebVar3.N;
                i = 8;
                bg9Var.a(R.drawable.filled_card_color, xo6.M0(z8 ? 2131742542 : 2131742548, null), false);
                bg9Var.setAlpha((G || z8) ? 1.0f : 0.5f);
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
                spannableStringBuilder.append((CharSequence) " ");
                length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) "#".concat(xo6.E(tL_starGiftUnique.num, ',')));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                Class<TL_stars.starGiftAttributeBackdrop> cls4 = TL_stars.starGiftAttributeBackdrop.class;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ygb.i(tL_starGiftUnique.attributes, cls4);
                if (iebVar3.S || stargiftattributebackdrop == null) {
                    iebVar = iebVar3;
                    spannableStringBuilder.setSpan(new nm((byte) 2, j38.T2, false), length, spannableStringBuilder.length(), 33);
                } else {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(stargiftattributebackdrop.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
                    iebVar = iebVar3;
                }
                wallettransaction = this.j3;
                if (wallettransaction != null || aa8.c(wallettransaction) == null) {
                    wallettransaction2 = this.j3;
                    if (wallettransaction2 == null) {
                        charSequence = xo6.M0(wallettransaction2.incoming ? 2131742514 : 2131742513, null);
                    } else {
                        if (tLObject != null) {
                            b = 1;
                            charSequence2 = cn.W2(xo6.a0(null, null, 2131743328, km3.t(tLObject)));
                        } else {
                            b = 1;
                            if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                                charSequence = null;
                                if (tL_textWithEntities != null || textPaint == null) {
                                    spannable = null;
                                } else {
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                                    fi7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                                    spannable = fi7.O5(u24.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                                }
                                ieb iebVar4 = iebVar;
                                iebVar4.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                                this.n3 = null;
                                r3c r3cVar5 = this.c2;
                                r3cVar5.removeAllViews();
                                if (z) {
                                    r3cVar = r3cVar5;
                                    b2 = b;
                                    b3 = 0;
                                } else {
                                    TLRPC.Peer peer = tL_starGiftUnique.host_id;
                                    String str5 = tL_starGiftUnique.owner_address;
                                    if (peer != null) {
                                        if (TextUtils.isEmpty(str5)) {
                                            r3cVar4 = r3cVar5;
                                            b4 = 0;
                                        } else {
                                            final String str6 = tL_starGiftUnique.owner_address;
                                            r3cVar4 = r3cVar5;
                                            b4 = 0;
                                            V0(r3cVar4, xo6.M0(2131750061, null), str6, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: uab
                                                public final /* synthetic */ meb b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    byte b10 = b4;
                                                    String str7 = str6;
                                                    meb mebVar = this.b;
                                                    switch (b10) {
                                                        case 0:
                                                            cn.g(str7);
                                                            mebVar.j().Q(R.raw.copy, 36, xo6.M0(2131742643, null)).k(false);
                                                            break;
                                                        case 1:
                                                            cn.g(str7);
                                                            mebVar.j().Q(R.raw.copy, 36, xo6.M0(2131742643, null)).k(false);
                                                            break;
                                                        default:
                                                            cn.g(str7);
                                                            mebVar.j().Q(R.raw.copy, 36, xo6.M0(2131742643, null)).k(false);
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                        if (n2 != 0) {
                                            b3 = b4;
                                            this.n3 = ((o3c) this.c2.p(xo6.M0(2131750062, null), this.a, n2, new vab(this, n2, b4)).getChildAt(b)).getChildAt(b3);
                                            r14 = 0;
                                            r13 = b;
                                            cls4 = cls4;
                                            r3cVar2 = r3cVar4;
                                        } else {
                                            b3 = b4;
                                            b2 = b;
                                            r3cVar = r3cVar4;
                                        }
                                    } else {
                                        b3 = 0;
                                        if (TextUtils.isEmpty(str5)) {
                                            r3c r3cVar6 = r3cVar5;
                                            if (n == 0) {
                                                r3cVar3 = r3cVar6;
                                                if (tL_starGiftUnique.owner_name != null) {
                                                    r3cVar6.g(xo6.M0(2131749964, null), tL_starGiftUnique.owner_name, null, null);
                                                    r3cVar3 = r3cVar6;
                                                }
                                            } else {
                                                byte b10 = b;
                                                r14 = 0;
                                                this.n3 = ((o3c) this.c2.p(xo6.M0(2131749964, null), this.a, n, new vab(this, n, b)).getChildAt(b10 == true ? 1 : 0)).getChildAt(0);
                                                r3cVar2 = r3cVar6;
                                                r13 = b10;
                                            }
                                        } else {
                                            final String str7 = tL_starGiftUnique.owner_address;
                                            r3cVar3 = r3cVar5;
                                            V0(r3cVar5, xo6.M0(2131749964, null), str7, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: uab
                                                public final /* synthetic */ meb b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    byte b102 = b;
                                                    String str72 = str7;
                                                    meb mebVar = this.b;
                                                    switch (b102) {
                                                        case 0:
                                                            cn.g(str72);
                                                            mebVar.j().Q(R.raw.copy, 36, xo6.M0(2131742643, null)).k(false);
                                                            break;
                                                        case 1:
                                                            cn.g(str72);
                                                            mebVar.j().Q(R.raw.copy, 36, xo6.M0(2131742643, null)).k(false);
                                                            break;
                                                        default:
                                                            cn.g(str72);
                                                            mebVar.j().Q(R.raw.copy, 36, xo6.M0(2131742643, null)).k(false);
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                        r14 = 0;
                                        r13 = b;
                                        r3cVar2 = r3cVar3;
                                    }
                                    X0(ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                                    X0(ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                                    X0(ygb.i(tL_starGiftUnique.attributes, cls4));
                                    String str8 = "+";
                                    if (!z) {
                                        if (this.E2 == null) {
                                            r3cVar2.g(xo6.M0(2131749932, r14), xo6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(xo6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                                        } else if (this.J2) {
                                            r3cVar2.g(xo6.M0(2131749932, r14), xo6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(xo6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                                        } else {
                                            TextView textView = (TextView) ((o3c) r3cVar2.g(xo6.M0(2131749932, r14), "", r14, r14).getChildAt(r13)).getChildAt(b3);
                                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                            go6 go6Var = new go6(textView, cn.M(90.0f), b3, this.K0);
                                            int i5 = l8c.A6;
                                            go6Var.a(l8c.q1(0.21f, l8c.u0(i5, this.K0)), l8c.q1(0.08f, l8c.u0(i5, this.K0)));
                                            spannableStringBuilder3.setSpan(go6Var, 0, r13, 33);
                                            textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                            if (!this.I2 && !this.J2 && (fi7Var = this.E2) != null) {
                                                this.I2 = r13;
                                                int i1 = fi7Var.i1();
                                                TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                                                tLMethod_messages_getMessages.id.add(pq7.k1(i1));
                                                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getMessages, new n52(this, i1, (byte) 5));
                                            }
                                        }
                                        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                                            yk0.h();
                                            String f2 = yk0.f(tL_starGiftUnique.value_currency, yk0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r13);
                                            String e = yk0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency);
                                            if (TLObject.hasFlag(tL_starGiftUnique.flags, TLObject.FLAG_22)) {
                                                long j = tL_starGiftUnique.value_week_ago_usd_amount;
                                                if (j > 0) {
                                                    long round = Math.round(((tL_starGiftUnique.value_usd_amount - j) * 100.0d) / j);
                                                    if (round != 0) {
                                                        if (round > 0) {
                                                            str = "+";
                                                        } else {
                                                            str = "+";
                                                            str8 = "-";
                                                        }
                                                        SpannableString spannableString2 = new SpannableString(xo6.a0(null, null, 2131749233, str8 + xo6.E(Math.abs(round), ' ') + "%"));
                                                        spannableString2.setSpan(new ForegroundColorSpan(l8c.u0(round > 0 ? l8c.dk : l8c.k7, this.K0)), 0, spannableString2.length(), 33);
                                                        str2 = spannableString2;
                                                        String M0 = xo6.M0(2131749248, null);
                                                        if (str2 == null) {
                                                            str2 = y50.i("~", f2);
                                                        }
                                                        this.c2.f(M0, str2, xo6.M0(2131749247, null), new sta((byte) 11, (Object) this, (Object) tL_starGiftUnique, e), null);
                                                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                                        if (stargiftattributeoriginaldetails == null) {
                                                            if ((stargiftattributeoriginaldetails.flags & 1) != 0) {
                                                                long n3 = km3.n(stargiftattributeoriginaldetails.sender_id);
                                                                spannableString = new SpannableString(km3.k(hwc.w0, n3));
                                                                f = 14.0f;
                                                                spannableString.setSpan(new pcb(this, n3), 0, spannableString.length(), 33);
                                                            } else {
                                                                f = 14.0f;
                                                                spannableString = null;
                                                            }
                                                            long n4 = km3.n(stargiftattributeoriginaldetails.recipient_id);
                                                            SpannableString spannableString3 = new SpannableString(km3.k(hwc.w0, n4));
                                                            spannableString3.setSpan(new qcb(this, n4), 0, spannableString3.length(), 33);
                                                            if (stargiftattributeoriginaldetails.message != null) {
                                                                TextPaint textPaint2 = new TextPaint(1);
                                                                textPaint2.setTextSize(cn.M(f));
                                                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                                                fi7.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                                                spannable2 = fi7.O5(u24.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), false, null, 0), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), false);
                                                            } else {
                                                                spannable2 = null;
                                                            }
                                                            String replaceAll = xo6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                                                            if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                                                if (spannableString == null) {
                                                                    V = spannable2 == null ? xo6.V(null, null, 2131750265, spannableString3, replaceAll) : xo6.V(null, null, 2131750264, spannableString3, replaceAll, spannable2);
                                                                } else if (spannable2 == null) {
                                                                    V2 = xo6.V(null, null, 2131750267, spannableString, spannableString3, replaceAll);
                                                                    V = V2;
                                                                } else {
                                                                    V = xo6.V(null, null, 2131750266, spannableString, spannableString3, replaceAll, spannable2);
                                                                }
                                                                if (F1(this.a, km3.n(tL_starGiftUnique.owner_id))) {
                                                                }
                                                                p3c b11 = r3cVar2.b(V);
                                                                b11.setFilled(true);
                                                                e9b e9bVar = (e9b) b11.getChildAt(0);
                                                                e9bVar.setTextSize(1, 12.0f);
                                                                e9bVar.setGravity(17);
                                                            } else if (spannable2 == null) {
                                                                V = xo6.V(null, null, 2131750263, spannableString, replaceAll);
                                                                if (F1(this.a, km3.n(tL_starGiftUnique.owner_id))) {
                                                                    TL_stars.SavedStarGift savedStarGift = this.C2;
                                                                    if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                                                        fi7 fi7Var2 = this.E2;
                                                                        if (fi7Var2 != null && (message = fi7Var2.k) != null) {
                                                                            TLRPC.MessageAction messageAction = message.action;
                                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                            }
                                                                        }
                                                                    }
                                                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                                                    linearLayout.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
                                                                    linearLayout.setOrientation(0);
                                                                    e9b e9bVar2 = new e9b(getContext());
                                                                    n9c.X(e9bVar2, l8c.A6, this.K0);
                                                                    n9c.G(e9bVar2, l8c.Rc, this.K0);
                                                                    e9bVar2.setTextSize(1, 12.0f);
                                                                    e9bVar2.setGravity(3);
                                                                    e9bVar2.setText(V);
                                                                    linearLayout.addView(e9bVar2, mgf.p(-1, -2, 1.0f, 19));
                                                                    ImageView imageView = new ImageView(getContext());
                                                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                                                    int i6 = l8c.xi;
                                                                    l4a W = l8c.W(l8c.q1(0.1f, l8c.u0(i6, this.K0)), 6, 6);
                                                                    j9c K = n9c.K(0.1f, i6);
                                                                    h8c h8cVar = this.K0;
                                                                    imageView.setBackground(W);
                                                                    n9c.j(imageView, W, null, K, h8cVar);
                                                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                                                    n9c.s(imageView, i6, this.K0, PorterDuff.Mode.SRC_IN);
                                                                    anf.a(imageView);
                                                                    imageView.setOnClickListener(new s69(this, V, (byte) 20));
                                                                    linearLayout.addView(imageView, mgf.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                                                    TableRow tableRow = new TableRow(getContext());
                                                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                                                    layoutParams.span = 2;
                                                                    tableRow.addView(new p3c(r3cVar2, linearLayout, true), layoutParams);
                                                                    r3cVar2.addView(tableRow);
                                                                }
                                                                p3c b112 = r3cVar2.b(V);
                                                                b112.setFilled(true);
                                                                e9b e9bVar3 = (e9b) b112.getChildAt(0);
                                                                e9bVar3.setTextSize(1, 12.0f);
                                                                e9bVar3.setGravity(17);
                                                            } else {
                                                                V2 = xo6.V(null, null, 2131750262, spannableString, replaceAll, spannable2);
                                                                V = V2;
                                                                if (F1(this.a, km3.n(tL_starGiftUnique.owner_id))) {
                                                                }
                                                                p3c b1122 = r3cVar2.b(V);
                                                                b1122.setFilled(true);
                                                                e9b e9bVar32 = (e9b) b1122.getChildAt(0);
                                                                e9bVar32.setTextSize(1, 12.0f);
                                                                e9bVar32.setGravity(17);
                                                            }
                                                        } else {
                                                            f = 14.0f;
                                                        }
                                                        if (this.j3 == null) {
                                                            this.n3 = null;
                                                            r3c r3cVar7 = this.c2;
                                                            r3cVar7.removeAllViews();
                                                            aa8 c = aa8.c(this.j3);
                                                            int i7 = c != null ? 0 : i;
                                                            LinearLayout linearLayout2 = this.k3;
                                                            linearLayout2.setVisibility(i7);
                                                            if (c != null) {
                                                                long j2 = c.e;
                                                                int i8 = c.j;
                                                                byte b12 = c.a;
                                                                long j3 = c.g;
                                                                long j4 = c.f;
                                                                cls = TL_stars.starGiftAttributeModel.class;
                                                                cls2 = TL_stars.starGiftAttributePattern.class;
                                                                long abs = Math.abs(j2);
                                                                cls3 = cls4;
                                                                SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                                                                if (abs != 0) {
                                                                    if (j2 <= 0) {
                                                                        str = "–";
                                                                    }
                                                                    String str9 = str;
                                                                    iebVar2 = iebVar4;
                                                                    w.insert(0, (CharSequence) str9);
                                                                } else {
                                                                    iebVar2 = iebVar4;
                                                                }
                                                                w.setSpan(new ForegroundColorSpan(l8c.u0(j2 > 0 ? l8c.dk : l8c.A6, this.K0)), 0, w.length(), 33);
                                                                linearLayout2.setVisibility((abs == 0 || (b12 == 9 || b12 == 4)) ? i : 0);
                                                                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c.r("GramCapital", w, 2131749175));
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
                                                                this.l3.setText(spannableStringBuilder5);
                                                                this.m3.setText(c.F(this.a).s(abs, false));
                                                                boolean z9 = b12 == 0 || b12 == 1 || b12 == 2;
                                                                if (b12 == 0 && j4 > 0 && j3 > 0) {
                                                                    r3cVar7.g(xo6.M0(2131749391, null), z98.l(j4), null, null);
                                                                } else if (z9 && j4 > 0) {
                                                                    r3cVar7.g(xo6.M0(2131749393, null), z98.l(j4), null, null);
                                                                }
                                                                if (z9 && j3 > 0) {
                                                                    CharSequence l = z98.l(j3);
                                                                    if (j4 > 0) {
                                                                        double d = (j3 * 100.0d) / j4;
                                                                        SpannableString spannableString4 = new SpannableString(yz6.m("(", y50.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                                                        spannableString4.setSpan(new fx4(l8c.t6, this.K0), 0, spannableString4.length(), 33);
                                                                        l = TextUtils.concat(l, " ", spannableString4);
                                                                    }
                                                                    r3cVar7.g(xo6.M0(2131749433, null), l, null, null);
                                                                }
                                                                long j5 = this.j3.fee;
                                                                if (j5 != 0) {
                                                                    long abs2 = Math.abs(j5);
                                                                    StringBuilder sb2 = new StringBuilder("⭐️ ");
                                                                    BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                                                    sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(djb.j1(true, sb2.toString(), 0.8f, null));
                                                                    CharSequence s = c.F(this.a).s(abs2, true);
                                                                    if (!TextUtils.isEmpty(s)) {
                                                                        int length3 = spannableStringBuilder6.length();
                                                                        spannableStringBuilder6.append((CharSequence) " ~").append(s);
                                                                        spannableStringBuilder6.setSpan(new fx4(l8c.t6, this.K0), length3, spannableStringBuilder6.length(), 33);
                                                                    }
                                                                    r3cVar7.g(xo6.M0(2131749396, null), spannableStringBuilder6, null, null);
                                                                }
                                                                boolean z10 = b12 == 9;
                                                                if ((b12 == 3 || z10) && j4 > 0) {
                                                                    r132 = 0;
                                                                    r3cVar7.g(xo6.M0(z10 ? 2131749395 : 2131749393, null), z98.l(j4), null, null);
                                                                } else {
                                                                    r132 = 0;
                                                                }
                                                                if (z10 && c.i > 0) {
                                                                    r3cVar7.g(xo6.M0(2131749394, r132), z98.m(c.i), r132, r132);
                                                                }
                                                                if (b12 == 5 && i8 > 0) {
                                                                    r3cVar7.g(xo6.M0(2131749397, r132), n1(i8), r132, r132);
                                                                }
                                                                if (b12 == 6 && c.k) {
                                                                    r3cVar7.g(xo6.M0(2131749399, r132), z98.l(c.h), r132, r132);
                                                                }
                                                                final String str10 = c.l;
                                                                if (str10 != null && (i3 = c.m) != 0) {
                                                                    final byte b13 = 2;
                                                                    V0(r3cVar7, xo6.M0(i3, r132), str10, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: uab
                                                                        public final /* synthetic */ meb b;

                                                                        {
                                                                            this.b = this;
                                                                        }

                                                                        @Override // android.view.View.OnClickListener
                                                                        public final void onClick(View view) {
                                                                            byte b102 = b13;
                                                                            String str72 = str10;
                                                                            meb mebVar = this.b;
                                                                            switch (b102) {
                                                                                case 0:
                                                                                    cn.g(str72);
                                                                                    mebVar.j().Q(R.raw.copy, 36, xo6.M0(2131742643, null)).k(false);
                                                                                    break;
                                                                                case 1:
                                                                                    cn.g(str72);
                                                                                    mebVar.j().Q(R.raw.copy, 36, xo6.M0(2131742643, null)).k(false);
                                                                                    break;
                                                                                default:
                                                                                    cn.g(str72);
                                                                                    mebVar.j().Q(R.raw.copy, 36, xo6.M0(2131742643, null)).k(false);
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                }
                                                                if (this.j3.date != 0) {
                                                                    r3cVar7.g(xo6.M0(2131742584, null), n1(this.j3.date), null, null);
                                                                }
                                                            } else {
                                                                iebVar2 = iebVar4;
                                                                cls = TL_stars.starGiftAttributeModel.class;
                                                                cls2 = TL_stars.starGiftAttributePattern.class;
                                                                cls3 = cls4;
                                                                long e2 = hwc.h(this.a).e();
                                                                this.c2.o(xo6.M0(this.j3.incoming ? 2131742434 : 2131742459, null), this.a, e2, new vab(this, e2, (byte) 3));
                                                                long abs3 = Math.abs(this.j3.fee);
                                                                if (abs3 > 0) {
                                                                    TextView textView2 = new TextView(getContext());
                                                                    textView2.setGravity(16);
                                                                    textView2.setIncludeFontPadding(false);
                                                                    textView2.setTextSize(1, f);
                                                                    n9c.X(textView2, l8c.A6, this.K0);
                                                                    textView2.setText(ied.x0(this.a, abs3, this.K0));
                                                                    r11 = 0;
                                                                    r3cVar7.d(textView2, xo6.M0(2131742560, null));
                                                                } else {
                                                                    r11 = 0;
                                                                }
                                                                if (this.j3.date != 0) {
                                                                    r3cVar7.g(xo6.M0(2131742584, r11), xo6.Q(this.j3.date), r11, r11);
                                                                }
                                                            }
                                                        } else {
                                                            iebVar2 = iebVar4;
                                                            cls = TL_stars.starGiftAttributeModel.class;
                                                            cls2 = TL_stars.starGiftAttributePattern.class;
                                                            cls3 = cls4;
                                                        }
                                                        ydbVar = this.M2;
                                                        f81 f81Var = this.e2;
                                                        if (ydbVar != null || !ydbVar.o) {
                                                            if (this.j3 == null) {
                                                                f81Var.setFilled(true);
                                                                f81Var.i(xo6.M0(2131747393, null), !this.f3, true);
                                                                f81Var.g(null, !this.f3);
                                                                f81Var.setOnClickListener(new qab(this, (byte) 1));
                                                            } else {
                                                                if (!H1(tL_starGiftUnique) || !f1()) {
                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                    if (F1(this.a, km3.n(tL_starGiftUnique2.owner_id)) || tL_starGiftUnique2.resell_amount == null || D1(this.a, tL_starGiftUnique2)) {
                                                                        if (this.P2) {
                                                                            if (!e1()) {
                                                                                HashMap hashMap = g98.a;
                                                                                if (TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                                                                    if (tL_starGiftUnique2.offer_min_stars > 0) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            f81Var.setFilled(true);
                                                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder("$ ");
                                                                            spannableStringBuilder7.setSpan(new pr2(R.drawable.settings_dollar_circle, 0), 0, 1, 33);
                                                                            spannableStringBuilder7.append((CharSequence) xo6.M0(2131749532, null));
                                                                            f81Var.i(spannableStringBuilder7, !this.f3, true);
                                                                            f81Var.g(null, !this.f3);
                                                                            f81Var.setOnClickListener(new qab(this, (byte) 4));
                                                                        }
                                                                        if (!this.o2 || this.T1 == null || this.D2 == null || v1() < 0 || this.D2.b(v1()) < 0) {
                                                                            f81Var.setFilled(true);
                                                                            f81Var.i(xo6.M0(2131747393, null), !this.f3, true);
                                                                            f81Var.g(null, !this.f3);
                                                                            f81Var.setOnClickListener(new qab(this, (byte) 5));
                                                                        } else {
                                                                            f81Var.setFilled(false);
                                                                            int b14 = this.D2.b(v1());
                                                                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                                            spannableStringBuilder8.append((CharSequence) xo6.M0(2131749722, null));
                                                                            Object obj = this.D2.get(b14);
                                                                            if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                                                                                z2 = true;
                                                                            } else {
                                                                                spannableStringBuilder8.append((CharSequence) " e");
                                                                                z2 = true;
                                                                                spannableStringBuilder8.setSpan(new co(document, f81Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                                            }
                                                                            f81Var.i(spannableStringBuilder8, this.f3 ^ z2, z2);
                                                                            f81Var.g(null, this.f3 ^ z2);
                                                                            f81Var.setOnClickListener(new sab(this, b14, (byte) 0));
                                                                        }
                                                                    } else {
                                                                        f81Var.setFilled(true);
                                                                        p2(tL_starGiftUnique);
                                                                        f81Var.setOnClickListener(new qab(this, (byte) 3));
                                                                    }
                                                                    this.n1.setTitle(this.U2);
                                                                    ydbVar2 = this.M2;
                                                                    if (ydbVar2 != null) {
                                                                        boolean z11 = this.N2;
                                                                        tab tabVar = new tab(this, (byte) 0);
                                                                        tab tabVar2 = new tab(this, (byte) 1);
                                                                        ArrayList arrayList = ydbVar2.f;
                                                                        ieb iebVar5 = ydbVar2.a;
                                                                        TL_stars.TL_starGiftUnique tL_starGiftUnique4 = ydbVar2.l;
                                                                        if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                                                            z3 = ydbVar2.o;
                                                                        } else if (z11) {
                                                                            yg0 upgradeImageView = iebVar5.getUpgradeImageView();
                                                                            beb bebVar = iebVar5.c;
                                                                            TL_stars.starGiftAttributeModel upgradeImageViewAttribute = iebVar5.getUpgradeImageViewAttribute();
                                                                            TL_stars.starGiftAttributePattern upgradePatternAttribute = iebVar5.getUpgradePatternAttribute();
                                                                            TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = iebVar5.getUpgradeBackdropAttribute();
                                                                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) ygb.i(tL_starGiftUnique2.attributes, cls);
                                                                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) ygb.i(tL_starGiftUnique2.attributes, cls2);
                                                                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) ygb.i(tL_starGiftUnique2.attributes, cls3);
                                                                            ydbVar2.o = true;
                                                                            ydbVar2.l = tL_starGiftUnique2;
                                                                            ydbVar2.r = tabVar;
                                                                            ydbVar2.s = tabVar2;
                                                                            ydbVar2.t = (float) Math.random();
                                                                            ydbVar2.m = System.currentTimeMillis();
                                                                            ydbVar2.n = 0.0f;
                                                                            ydbVar2.p = false;
                                                                            ydbVar2.q = false;
                                                                            ydbVar2.o = true;
                                                                            udb udbVar = ydbVar2.h;
                                                                            if (udbVar != null) {
                                                                                udbVar.a();
                                                                            }
                                                                            wdb wdbVar = new wdb(bebVar, stargiftattributemodel2);
                                                                            if (bebVar.isAttachedToWindow() && wdbVar.c) {
                                                                                wdbVar.d.H();
                                                                            }
                                                                            ydbVar2.h = new udb(new sdb(ydbVar2, (byte) 0), ydbVar2.e, new wdb(upgradeImageView, upgradeImageViewAttribute), wdbVar, 0.9f, ydbVar2.t > 0.5f ? 3 : 2);
                                                                            udb udbVar2 = ydbVar2.i;
                                                                            if (udbVar2 != null) {
                                                                                udbVar2.a();
                                                                            }
                                                                            ydbVar2.i = new udb(new sdb(ydbVar2, (byte) 0), ydbVar2.g, new xdb(upgradePatternAttribute), new xdb(stargiftattributepattern), 1.0f, ydbVar2.t > 0.5f ? 2 : 1);
                                                                            udb udbVar3 = ydbVar2.j;
                                                                            if (udbVar3 != null) {
                                                                                udbVar3.a();
                                                                            }
                                                                            ydbVar2.j = new udb(new sdb(ydbVar2, (byte) 0), arrayList, new vdb(upgradeBackdropAttribute), new vdb(stargiftattributebackdrop2), 0.5f, ydbVar2.t > 0.5f ? 2 : 1);
                                                                            udb udbVar4 = ydbVar2.k;
                                                                            if (udbVar4 != null) {
                                                                                udbVar4.a();
                                                                            }
                                                                            ydbVar2.k = new udb(new sdb(ydbVar2, (byte) 0), arrayList, new vdb(upgradeBackdropAttribute), new vdb(stargiftattributebackdrop2), 1.25f, ydbVar2.t > 0.5f ? 2 : 1);
                                                                            ydbVar2.b();
                                                                            z3 = true;
                                                                        } else {
                                                                            z3 = false;
                                                                        }
                                                                        if (z3) {
                                                                            ieb iebVar6 = iebVar2;
                                                                            iebVar6.b.setAlpha(0.0f);
                                                                            iebVar6.c.setAlpha(1.0f);
                                                                            f81Var.i(xo6.M0(2131749293, null), true, true);
                                                                            f81Var.setFilled(true);
                                                                            f81Var.setOnClickListener(new qab(this, (byte) 7));
                                                                            int length4 = ((meb) this.S2.d).R2.length - 1;
                                                                            uo9 uo9Var = this.m1;
                                                                            uo9Var.B0(length4);
                                                                            uo9Var.post(new tab(this, (byte) 2));
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                f81Var.setFilled(true);
                                                                f81Var.i(xo6.M0(2131750313, null), !this.f3, true);
                                                                f81Var.g(null, !this.f3);
                                                                f81Var.setOnClickListener(new qab(this, (byte) 2));
                                                            }
                                                        }
                                                        tL_starGiftUnique2 = tL_starGiftUnique;
                                                        this.n1.setTitle(this.U2);
                                                        ydbVar2 = this.M2;
                                                        if (ydbVar2 != null) {
                                                        }
                                                    }
                                                }
                                            }
                                            str = "+";
                                            str2 = null;
                                            String M02 = xo6.M0(2131749248, null);
                                            if (str2 == null) {
                                            }
                                            this.c2.f(M02, str2, xo6.M0(2131749247, null), new sta((byte) 11, (Object) this, (Object) tL_starGiftUnique, e), null);
                                            stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                            if (stargiftattributeoriginaldetails == null) {
                                            }
                                            if (this.j3 == null) {
                                            }
                                            ydbVar = this.M2;
                                            f81 f81Var2 = this.e2;
                                            if (ydbVar != null) {
                                            }
                                            if (this.j3 == null) {
                                            }
                                            tL_starGiftUnique2 = tL_starGiftUnique;
                                            this.n1.setTitle(this.U2);
                                            ydbVar2 = this.M2;
                                            if (ydbVar2 != null) {
                                            }
                                        }
                                    }
                                    str = "+";
                                    stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                    if (stargiftattributeoriginaldetails == null) {
                                    }
                                    if (this.j3 == null) {
                                    }
                                    ydbVar = this.M2;
                                    f81 f81Var22 = this.e2;
                                    if (ydbVar != null) {
                                    }
                                    if (this.j3 == null) {
                                    }
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    this.n1.setTitle(this.U2);
                                    ydbVar2 = this.M2;
                                    if (ydbVar2 != null) {
                                    }
                                }
                                r14 = 0;
                                r3cVar2 = r3cVar;
                                r13 = b2;
                                X0(ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                                X0(ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                                X0(ygb.i(tL_starGiftUnique.attributes, cls4));
                                String str82 = "+";
                                if (!z) {
                                }
                                str = "+";
                                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                                if (stargiftattributeoriginaldetails == null) {
                                }
                                if (this.j3 == null) {
                                }
                                ydbVar = this.M2;
                                f81 f81Var222 = this.e2;
                                if (ydbVar != null) {
                                }
                                if (this.j3 == null) {
                                }
                                tL_starGiftUnique2 = tL_starGiftUnique;
                                this.n1.setTitle(this.U2);
                                ydbVar2 = this.M2;
                                if (ydbVar2 != null) {
                                }
                            } else {
                                charSequence2 = stargiftattributemodel.name;
                            }
                        }
                        charSequence = charSequence2;
                        if (tL_textWithEntities != null) {
                        }
                        spannable = null;
                        ieb iebVar42 = iebVar;
                        iebVar42.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.n3 = null;
                        r3c r3cVar52 = this.c2;
                        r3cVar52.removeAllViews();
                        if (z) {
                        }
                        r14 = 0;
                        r3cVar2 = r3cVar;
                        r13 = b2;
                        X0(ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        X0(ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        X0(ygb.i(tL_starGiftUnique.attributes, cls4));
                        String str822 = "+";
                        if (!z) {
                        }
                        str = "+";
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails == null) {
                        }
                        if (this.j3 == null) {
                        }
                        ydbVar = this.M2;
                        f81 f81Var2222 = this.e2;
                        if (ydbVar != null) {
                        }
                        if (this.j3 == null) {
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.n1.setTitle(this.U2);
                        ydbVar2 = this.M2;
                        if (ydbVar2 != null) {
                        }
                    }
                } else {
                    charSequence = aa8.c(this.j3).e();
                }
                b = 1;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                ieb iebVar422 = iebVar;
                iebVar422.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.n3 = null;
                r3c r3cVar522 = this.c2;
                r3cVar522.removeAllViews();
                if (z) {
                }
                r14 = 0;
                r3cVar2 = r3cVar;
                r13 = b2;
                X0(ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                X0(ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                X0(ygb.i(tL_starGiftUnique.attributes, cls4));
                String str8222 = "+";
                if (!z) {
                }
                str = "+";
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails == null) {
                }
                if (this.j3 == null) {
                }
                ydbVar = this.M2;
                f81 f81Var22222 = this.e2;
                if (ydbVar != null) {
                }
                if (this.j3 == null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.n1.setTitle(this.U2);
                ydbVar2 = this.M2;
                if (ydbVar2 != null) {
                }
            }
        }
        i = 8;
        TL_stars.starGiftAttributeModel stargiftattributemodel3 = (TL_stars.starGiftAttributeModel) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(xo6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        Class<TL_stars.starGiftAttributeBackdrop> cls42 = TL_stars.starGiftAttributeBackdrop.class;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = (TL_stars.starGiftAttributeBackdrop) ygb.i(tL_starGiftUnique.attributes, cls42);
        if (iebVar3.S) {
        }
        iebVar = iebVar3;
        spannableStringBuilder.setSpan(new nm((byte) 2, j38.T2, false), length, spannableStringBuilder.length(), 33);
        wallettransaction = this.j3;
        if (wallettransaction != null) {
        }
        wallettransaction2 = this.j3;
        if (wallettransaction2 == null) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.a).b(this, j38.M3);
        j38.f(this.a).b(this, j38.i4);
    }

    @Override // i01, android.app.Dialog
    public final void onBackPressed() {
        ieb iebVar;
        ldb ldbVar;
        if (this.c3.c(4) && (iebVar = this.Z1) != null && (ldbVar = iebVar.Q) != null) {
            if (ldbVar.m0) {
                return;
            }
            if (ldbVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.x2 || this.c3.b <= 0 || this.e2.U || this.r3) {
            super.onBackPressed();
            return;
        }
        fi7 fi7Var = this.E2;
        if (fi7Var != null) {
            l2(fi7Var, null);
        } else {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                n2(savedStarGift, this.D2);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
                if (tL_starGiftUnique != null) {
                    m2(this.F2, tL_starGiftUnique, this.D2);
                }
            }
        }
        D2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.a).n(this, j38.M3);
        j38.f(this.a).n(this, j38.i4);
    }

    public final long p1() {
        TLRPC.Peer peer;
        fi7 fi7Var = this.E2;
        if (fi7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? km3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.R1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return km3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = fi7Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? km3.n(peer2) : fi7Var.a4() ? fi7.E0(this.E2.k) : hwc.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return km3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return km3.n(peer3);
        }
        return 0L;
    }

    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        jl resellAmount = tL_starGiftUnique.getResellAmount(kl.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        kl klVar = kl.b;
        f81 f81Var = this.e2;
        if (z) {
            f81Var.i(djb.B1(djb.d1(xo6.a0(null, null, 2131745704, tL_starGiftUnique.getResellAmount(klVar).d()), true), true), !this.f3, true);
            f81Var.g(z98.p(tL_starGiftUnique) ? null : djb.b1(xo6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.f3);
            return;
        }
        f81Var.i(djb.b1(xo6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.f3, true);
        jl resellAmount2 = tL_starGiftUnique.getResellAmount(klVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && z98.g(this.a, tL_starGiftUnique, z1())) {
            r4 = djb.B1(djb.d1(xo6.a0(null, null, 2131745705, resellAmount2.d()), true), true);
        }
        f81Var.g(r4, !this.f3);
    }

    public final TL_stars.StarGift q1() {
        fi7 fi7Var = this.E2;
        if (fi7Var != null) {
            TLRPC.Message message = fi7Var.k;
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
            TL_stars.SavedStarGift savedStarGift = this.C2;
            if (savedStarGift != null) {
                return savedStarGift.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void q2() {
        ieb iebVar = this.Z1;
        iebVar.S = true;
        tcb tcbVar = this.a2;
        tcbVar.setPadding(tcbVar.getPaddingLeft(), cn.M(18.0f), tcbVar.getPaddingRight(), tcbVar.getPaddingBottom());
        r3c r3cVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r3cVar.getLayoutParams();
        marginLayoutParams.bottomMargin = cn.M(9.33f);
        r3cVar.setLayoutParams(marginLayoutParams);
        iebVar.d[0].setOnClickListener(new qab(this, (byte) 15));
        vj6 vj6Var = iebVar.H[0];
        if (vj6Var != null) {
            vj6Var.setTypeface(Typeface.DEFAULT);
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
        return yz6.k(r3.num, ',', sb);
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = hwc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= TLObject.FLAG_12;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.Z1.setWalletDisplayed(z);
        H2();
    }

    public final void s2(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            qgb qgbVar = this.D2;
            Object obj = (qgbVar == null || i < 0 || i >= qgbVar.e()) ? null : this.D2.get(i);
            if (obj != null) {
                if ((z ? this.X1 : this.W1) != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (l1((z ? this.X1 : this.W1).C2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (m1((z ? this.X1 : this.W1).G2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                q85 q85Var = new q85(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    q85Var.q2();
                }
                ut9 ut9Var = this.Q2;
                if (ut9Var != null) {
                    q85Var.Q2 = ut9Var;
                }
                if (this.g2) {
                    q85Var.g2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    q85Var.n2((TL_stars.SavedStarGift) obj, this.D2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    q85Var.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.D2);
                }
                cn.F2(q85Var.b);
                if (z) {
                    this.X1 = q85Var;
                } else {
                    this.W1 = q85Var;
                }
            }
        }
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        fi7 fi7Var;
        TLRPC.Message message;
        String str;
        if (pq7.v1(this.a).A2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.g3;
        if (nftitem != null && (str = this.F2) != null && this.G2 != null) {
            TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
            tLMethod_payments_getUniqueStarGift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getUniqueStarGift, new zi8((f38) this, (Object) nftitem, str, (byte) 22));
        }
        if (this.F2 != null && this.G2 == null) {
            ef efVar = new ef(3, null, getContext());
            efVar.r(500L);
            TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift2 = new TLMethod_payments_getUniqueStarGift();
            tLMethod_payments_getUniqueStarGift2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getUniqueStarGift2, new f4b(this, efVar, (byte) 2));
        } else if (this.C2 == null && (fi7Var = this.E2) != null && (message = fi7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        ef efVar2 = new ef(3, null, getContext());
                        efVar2.r(500L);
                        TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                        tLMethod_messages_getMessages.id.add(pq7.k1(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getMessages, new zi8((Object) this, (Object) tL_messageActionStarGift, (Object) efVar2, (byte) 21));
                        return;
                    }
                    if (t1() != null) {
                        ef efVar3 = new ef(3, null, getContext());
                        efVar3.r(500L);
                        ygb.v(this.a, false).J(t1(), new vh9(this, efVar3, (byte) 15));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    @Override // i01
    public final void t0(int i) {
        super.t0(i);
        cn.s3(this, 0, false, null);
    }

    public final TL_stars.InputSavedStarGift t1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.R1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = pq7.v1(this.a).m1(j);
            fi7 fi7Var = this.E2;
            if (fi7Var == null || (message3 = fi7Var.k) == null) {
                TL_stars.SavedStarGift savedStarGift = this.C2;
                if (savedStarGift != null) {
                    if ((savedStarGift.flags & 2048) == 0) {
                        return null;
                    }
                    tL_inputSavedStarGiftChat.saved_id = savedStarGift.saved_id;
                    return tL_inputSavedStarGiftChat;
                }
                if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
                    return tL_inputSavedStarGiftChat;
                }
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = this.F2;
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
        fi7 fi7Var2 = this.E2;
        if (fi7Var2 != null && (message2 = fi7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                pq7 v1 = pq7.v1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                tL_inputSavedStarGiftChat2.peer = v1.m1(peer != null ? km3.n(peer) : fi7.E0(this.E2.k));
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (fi7Var2 != null && (message = fi7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                pq7 v12 = pq7.v1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                tL_inputSavedStarGiftChat3.peer = v12.m1(peer2 != null ? km3.n(peer2) : fi7.E0(this.E2.k));
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        fi7 fi7Var3 = this.E2;
        if (fi7Var3 != null) {
            TLRPC.Message message4 = fi7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = fi7Var3.i1();
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.C2;
        if (savedStarGift2 != null) {
            tL_inputSavedStarGiftUser.msg_id = savedStarGift2.msg_id;
            return tL_inputSavedStarGiftUser;
        }
        if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug2 = new TL_stars.TL_inputSavedStarGiftSlug();
        tL_inputSavedStarGiftSlug2.slug = this.F2;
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
        long n = km3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(xo6.a0(null, null, 2131749700, yz6.k(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131749702, null));
        if (n == hwc.h(this.a).e() && !hwc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            pr2 pr2Var = this.Y2;
            if (pr2Var == null) {
                pr2Var = new pr2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = pr2Var;
            }
            spannableStringBuilder.setSpan(pr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        f81 f81Var = this.e2;
        f81Var.i(spannableStringBuilder, true, true);
        f81Var.g(null, true);
        f81Var.setOnClickListener(new qab(this, (byte) 13));
        this.Z1.setWearPreview(pq7.v1(this.a).e2(n));
        D2(2, false, null);
        this.x2 = true;
    }

    public final String u1() {
        TL_stars.StarGift q1 = q1();
        if (!(q1 instanceof TL_stars.TL_starGiftUnique) || q1.slug == null) {
            return null;
        }
        return pq7.v1(this.a).S2 + "/nft/" + q1.slug;
    }

    public final void u2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new cb3(), getContext());
        String M0 = xo6.M0(2131749619, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(xo6.M0(2131749621, null));
        y50.v(null, 2131747393, alertDialog$Builder, null);
    }

    public final int v1() {
        int indexOf;
        qgb qgbVar = this.D2;
        if (qgbVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.C2;
        if (savedStarGift != null) {
            indexOf = qgbVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = qgbVar.indexOf(tL_starGiftUnique);
        }
        if (indexOf >= 0) {
            return indexOf;
        }
        TL_stars.StarGift q1 = q1();
        for (int i = 0; i < this.D2.e(); i++) {
            Object obj = this.D2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift2 = this.C2;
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
                if ((obj instanceof TL_stars.TL_starGiftUnique) && m1(this.G2, (TL_stars.TL_starGiftUnique) obj)) {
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
        JSONObject u = sz0.u(this.K0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new ww0((Object) this, (Object) charSequence, (Object) A1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 21));
    }

    public final TL_stars.SavedStarGift w1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            qgb qgbVar = this.D2;
            Object obj = (qgbVar == null || i < 0 || i >= qgbVar.e()) ? null : this.D2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final void w2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new u75(this.a, km3.n(A1.owner_id), new tab(this, (byte) 6), this.K0, context, A1).show();
    }

    public final TL_stars.TL_starGiftUnique x1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            qgb qgbVar = this.D2;
            Object obj = (qgbVar == null || i < 0 || i >= qgbVar.e()) ? null : this.D2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void x2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        ws5 ws5Var = this.C3;
        if ((ws5Var != null && ws5Var.c0 && this.D3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof p5b)) {
                return;
            } else {
                layout = ((p5b) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            c81[] c81VarArr = (c81[]) spanned.getSpans(0, spanned.length(), c81.class);
            if (c81VarArr == null || c81VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(c81VarArr[c81VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof p5b)) {
                return;
            }
            p5b p5bVar = (p5b) view;
            primaryHorizontal = (p5bVar.getRightDrawableWidth() / 2.0f) + p5bVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        xcb xcbVar = this.S1;
        xcbVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        ws5 ws5Var2 = this.C3;
        if (ws5Var2 != null) {
            ws5Var2.f(true);
            this.C3 = null;
        }
        ws5 ws5Var3 = new ws5(getContext(), 3);
        ws5Var3.r(!z);
        ws5Var3.v(charSequence);
        ws5Var3.q(0.0f, (iArr[0] + primaryHorizontal) - (cn.M(16.0f) + this.v0));
        ws5Var3.setTranslationY(((iArr[1] - cn.M(100.0f)) - (view.getHeight() / 2.0f)) + cn.M((z ? 18 : 0) + 4.33f));
        ws5Var3.d = 3000L;
        ws5Var3.setPadding(cn.M(16.0f) + this.v0, 0, cn.M(16.0f) + this.v0, 0);
        ws5Var3.u0 = new pi(ws5Var3, (byte) 8);
        ws5Var3.y();
        xcbVar.addView(ws5Var3, mgf.c(100.0f, -1));
        this.C3 = ws5Var3;
        this.D3 = view;
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new ea8(this.a, km3.n(A1.owner_id), new tab(this, (byte) 3), this.K0, context, A1).show();
    }

    public final long z1() {
        if (this.G2 != null && this.H2) {
            long j = this.R1;
            if (j != 0) {
                return j;
            }
        }
        return hwc.h(this.a).e();
    }

    public final void z2(int i, Context context, boolean z) {
        LinearLayout j = dg9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cn.M(64.0f);
        int i2 = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.u0(i2, this.K0));
        j9c M2 = n9c.M(i2);
        h8c h8cVar = this.K0;
        frameLayout.setBackground(I);
        n9c.j(frameLayout, I, M2, null, h8cVar);
        j.addView(frameLayout, mgf.t(64, 64, 49, 0, 6, 0, 0));
        yj9 yj9Var = new yj9(context);
        yj9Var.setScaleType(ImageView.ScaleType.CENTER);
        yj9Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(yj9Var, mgf.r(64, 64, 17));
        yj9Var.d();
        TextView b = lpf.b(context, 20.0f, l8c.A6, true, null);
        b.setGravity(17);
        b.setText(xo6.M0(z ? 2131749872 : 2131749778, null));
        j.addView(b, mgf.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = lpf.b(context, 14.0f, l8c.z6, false, null);
        b2.setGravity(17);
        b2.setText(xo6.a0(null, null, z ? 2131749873 : 2131749779, xo6.c0(Math.max(10, i))));
        j.addView(b2, mgf.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
        alertDialog$Builder.o();
    }
}
